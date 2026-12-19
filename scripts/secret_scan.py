#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
secret-scan v3.1（阶段十强化）——密钥泄露扫描内核
════════════════════════════════════════════════════════════════════
v3（阶段九整改）修复的五个缺陷：keystore 目录排除 / 无口令形态 / 无 XOR
检测 / 不扫历史 / 红线只查 v7 遗留文件。

v3.1（阶段十独立复核后强化）修复的四个新缺口：
  ⑥ 文件粒度基线的同文件盲区——基线 key = (检查族, 文件路径)，同一文件内
     新增第二个秘密（或修改已有秘密值）时仍命中同一 key → WARN 豁免，无法
     发现。修复：基线第 4 字段 = 值指纹集合（SHA-256 前 8 位，永不回显值）；
     当前命中值的指纹出现基线集合外的 → 硬失败（新增秘密/篡改均可检出）；
  ⑦ 二进制后缀伪装绕过——秘密改名为 .apk/.png 等后缀的纯文本文件时被
     BINARY_SUFFIXES 直接跳过。修复：以内容是否含 \x00 判定真二进制（前 8KB
     探测，大文件不全读），纯文本内容无论后缀一律扫描；
  ⑧ 历史扫描范围缺口——只扫 HEAD 线性最近 N 提交，不覆盖其他分支/Tag 引用
     可达历史。修复：--history all 走 rev-list --all（全引用含分支与 Tag）；
  ⑨ 浅克隆无提示——.git/shallow 在场时历史不完整但从未警示。修复：浅克隆
     检测 + 明确打印「扫描范围受浅化边界限制」警告。

v3.1 保留不变量：
  - 基线机制语义不变：基线外新命中（文件级）→ 硬失败；已知暴露 WARN 可见；
  - --add-fingerprints 只为【已有】基线条目补充值指纹，绝不新增条目——
    自动豁免新泄漏是绝对禁区；
  - 凭据纪律：任何输出不含凭据值——只输出检查族 ID + 文件路径 + 提交哈希
    + 值指纹（单向哈希前 8 位十六进制）。

退出码：0 = 干净或仅基线 WARN；1 = 基线外命中（或历史命中/指纹外新值）；
2 = 用法错误。
"""
import argparse
import hashlib
import re
import subprocess
import sys
from pathlib import Path

KEYSTORE_SUFFIXES = {".jks", ".keystore", ".p12", ".pfx"}

TOKEN_PATTERNS = [
    r"ghp_[A-Za-z0-9]{30,}",
    r"github_pat_[A-Za-z0-9_]{60,}",
    r"gho_[A-Za-z0-9]{30,}",
    r"ghu_[A-Za-z0-9]{30,}",
    r"ghs_[A-Za-z0-9]{30,}",
    r"ghr_[A-Za-z0-9]{30,}",
    r"AKIA[0-9A-Z]{16}",
    r"x-access-token:[A-Za-z0-9_]{20,}",
    r"sk-[A-Za-z0-9]{20,}",
    r"-----BEGIN (RSA |EC |OPENSSH |DSA |ENCRYPTED )?PRIVATE KEY-----",
    r"(?i)\b(github[_-]?)?token\b\s*[:=]\s*[\"'][A-Za-z0-9_\-]{20,}[\"']",
    r"(?i)\bapi[_-]?key\b\s*[:=]\s*[\"'][A-Za-z0-9_\-]{20,}[\"']",
    r"(?i)\b(secret|client[_-]?secret)\b\s*[:=]\s*[\"'][A-Za-z0-9_\-]{20,}[\"']",
]
CERT_PATTERNS = [
    r"-----BEGIN CERTIFICATE-----",
    r"-----BEGIN TRUSTED CERTIFICATE-----",
]
PW_PATTERNS = [
    r"-P[A-Z]+_(STORE|KEY)_PASSWORD=[^\s\"']+",
    # 引号字面量（下划线与驼峰两种命名：store_password / storePassword）
    r"(?i)\b(store|key)[_-]?password\b\s*[:=]\s*[\"'][^\"']{4,}[\"']",
    r"(?i)\bpass:(?:pass:)?[A-Za-z0-9@#$%^&+=!._-]{6,}",
    r"(?i)\b(KS|KEY|STORE)_PASS(WORD)?\b\s*=\s*[A-Za-z0-9@#$%^&+=!._-]{4,}",
    r"(?i)\b(密码|口令|password)\b[\s:=：`\(\[]+[A-Za-z0-9@#$%^&+=!._-]{4,}",
]
# PW 命中保留条件：值含数字（滤掉 password reset flow / buildProperty 引用
# 等散文与代码引用形态——真实口令均含数字成分）。
PW_LINE_EXCLUDES = [
    r"buildProperty", r"findProperty", r"\borNull\b", r"System\.getenv",
    r"project\.properties", r"<[A-Za-z_]+>", r"\$\{?[A-Za-z_]",
]
XOR_HIGH_ENTROPY = r"[A-Za-z0-9+/=]{40,}"
XOR_DECODER_MARKERS = [
    r"xorWith", r"\bcodes?\s*\^", r"\^\s*key\[", r"charCodeAt",
    r"\.code\s*\^", r"\bxorWith\b",
]
LOCAL_PREFIX = "local-"
VAULT_FILE = "scripts/release-token-vault.mjs"
VAULT_IMPORT_RE = r"(from\s+|require\(\s*)[\"'][^\"']*release-token-vault"
CRED_TS = "src/lib/credentials.ts"
CRED_TS_PATTERNS = [r"\"[A-Za-z0-9+/]{40,}={0,2}\"", r"KEY_[A-Z]\s*=\s*\[", r"xorWith"]
# 自我排除（收窄到 3 个固定文件，非宽泛规则）：扫描器源码必然携带检测模式
# 字符串（自匹配无意义）；入口包装与自测夹具同理携带形态示例/假秘密——
# 假秘密由构造保证（test-secret-scan.sh 内全部为 printf 假造值）。
SELF_EXCLUDE = {
    "scripts/secret_scan.py",
    "scripts/secret-scan.sh",
    "scripts/test-secret-scan.sh",
}
# 值指纹机制覆盖的检查族（文件粒度无值语义的 XOR/KS/CERT 不参与）。
FINGERPRINT_CHECKS = {"TOKEN", "PW"}


def git(repo, *args, check=True):
    r = subprocess.run(["git", "-C", str(repo), *args], capture_output=True, text=True)
    if check and r.returncode != 0:
        raise RuntimeError(f"git {args[:2]} 失败: {r.stderr.strip()[:200]}")
    return r


def value_fp(value: str) -> str:
    """值的单向指纹（SHA-256 前 8 位十六进制）——输出安全，不可还原。"""
    return hashlib.sha256(value.encode("utf-8")).hexdigest()[:8]


def extract_secret_value(matched: str) -> str:
    """从匹配串中提取「值」段：优先取 =/:/：/空白 分隔符后的值 token；
    引号包裹形态回退到「最后一个长 token」（引号与中文关键词不在值字符类，
    天然分隔）。指纹对纯值计算，稳定且不受行内上下文漂移影响。"""
    m = re.search(r"[=：:\s]([A-Za-z0-9@#$%^&+=!._-]{4,})\s*$", matched)
    if m:
        return m.group(1)
    frags = re.findall(r"[A-Za-z0-9@#$%^&+=!._-]{4,}", matched)
    return frags[-1] if frags else matched


def load_baseline(path: Path):
    """条目 = {(check, path): (reason, fingerprints set)}；第 4 字段可选。"""
    entries = {}
    if not path.is_file():
        return entries
    for raw in path.read_text(encoding="utf-8").splitlines():
        line = raw.strip()
        if not line or line.startswith("#"):
            continue
        parts = line.split("|", 3)
        if len(parts) < 2:
            print(f"  ⚠ 基线格式错误（忽略）: {line[:60]}")
            continue
        check, path_ = parts[0].strip(), parts[1].strip()
        reason = parts[2].strip() if len(parts) > 2 else "已登记暴露（未注原因）"
        fps = set()
        if len(parts) > 3 and parts[3].strip():
            fps = {t.strip() for t in parts[3].split(",") if t.strip()}
        entries[(check, path_)] = (reason, fps)
    return entries


def read_text(path: Path):
    """返回 (text, is_binary)。真二进制（前 8KB 含 \\x00）不参与文本扫描；
    纯文本内容即使带 .apk/.png 等二进制后缀也照常扫描（阶段十：防后缀伪装）。"""
    try:
        with open(path, "rb") as f:
            head = f.read(8192)
        if b"\x00" in head:
            return None, True
        data = path.read_bytes()
    except OSError:
        return None, True
    return data.decode("utf-8", errors="replace"), False


def pw_hits(text: str):
    """返回 [(行号, 值)]（模式 + 值含数字 + 行无安全引用形态）。"""
    out = []
    for lineno, line in enumerate(text.splitlines(), 1):
        for pat in PW_PATTERNS:
            m = re.search(pat, line)
            if not m:
                continue
            if not re.search(r"[0-9]", m.group(0)):
                break  # 值不含数字 → 散文/代码引用，非凭据字面量
            if any(re.search(ex, line) for ex in PW_LINE_EXCLUDES):
                break  # 属性引用/占位符/变量引用形态
            out.append((lineno, extract_secret_value(m.group(0))))
            break
    return out


def xor_is_obfuscated(text: str):
    """同文件同时含高熵字面量(≥40) 与 XOR 解码器痕迹 → 疑似混淆凭据。"""
    has_blob = re.search(XOR_HIGH_ENTROPY, text) is not None
    has_decoder = any(re.search(mk, text) for mk in XOR_DECODER_MARKERS)
    return has_blob and has_decoder


def scan_tree(repo: Path):
    """返回 (per_check 命中文件集, per_file_values 值指纹集, local/vault/ref 杂项)。"""
    tracked = [f for f in git(repo, "ls-files").stdout.splitlines() if f]
    per_check = {k: set() for k in ("TOKEN", "CERT", "PW", "XOR", "KS")}
    per_file_values = {}  # (check, file) -> {值指纹}
    local_tracked = [f for f in tracked if f.startswith(LOCAL_PREFIX)]
    vault_refs = []
    for rel in tracked:
        if rel in SELF_EXCLUDE:
            continue
        p = repo / rel
        if not p.is_file():
            continue
        if p.suffix.lower() in KEYSTORE_SUFFIXES:
            per_check["KS"].add(rel)
            continue
        text, is_binary = read_text(p)
        if is_binary or text is None:
            continue
        token_fps = set()
        for pat in TOKEN_PATTERNS:
            for m in re.finditer(pat, text):
                token_fps.add(value_fp(m.group(0)))
        if token_fps:
            per_check["TOKEN"].add(rel)
            per_file_values[("TOKEN", rel)] = token_fps
        if any(re.search(pat, text) for pat in CERT_PATTERNS):
            per_check["CERT"].add(rel)
        pw = pw_hits(text)
        if pw:
            per_check["PW"].add(rel)
            per_file_values[("PW", rel)] = {value_fp(v) for _, v in pw}
        if xor_is_obfuscated(text):
            per_check["XOR"].add(rel)
        if re.search(r"\.(mjs|cjs|js|ts|tsx|sh|py)$", rel) and re.search(VAULT_IMPORT_RE, text):
            vault_refs.append(rel)
    return per_check, per_file_values, local_tracked, vault_refs, tracked


HIST_PICKAXE = "|".join([
    r"ghp_[A-Za-z0-9]{30,}", r"github_pat_[A-Za-z0-9_]{60,}",
    r"gho_[A-Za-z0-9]{30,}", r"ghu_[A-Za-z0-9]{30,}",
    r"ghs_[A-Za-z0-9]{30,}", r"ghr_[A-Za-z0-9]{30,}",
    r"AKIA[0-9A-Z]{16}",
    r"-P[A-Z]+_(STORE|KEY)_PASSWORD=[^[:space:]\"']+",
    r"pass:[A-Za-z0-9@#$%^&+=!._-]{6,}",
    r"(密码|口令)[[:space:]:=：`\[]+[A-Za-z0-9@#$%^&+=!._-]{4,}",
    r"-----BEGIN (RSA |EC |OPENSSH |DSA |ENCRYPTED )?PRIVATE KEY",
])


def scan_history(repo: Path, mode):
    """mode = int N（HEAD 线性最近 N，逐提交 git grep）或 'all'（全引用 pickaxe）。
    all 模式：git log --all -G（内容级 diff 搜索）一次进程覆盖全部本地分支/
    Tag 可达历史与已删除文件——实测 3784 提交 8.5s，远快于逐提交树遍历
    （>300s 超时）；语义 = 秘密的引入/移除/变更点（含旁支与删除文件）。"""
    if mode == "all":
        rev_count = git(repo, "rev-list", "--all", "--count").stdout.strip()
        out = git(repo, "log", "--all", "--format=COMMIT:%H", "--name-only",
                  f"-G{HIST_PICKAXE}").stdout.splitlines()
        hits = {}
        cur_rev = None
        for line in out:
            if line.startswith("COMMIT:"):
                cur_rev = line[7:]
            elif line.strip() and cur_rev:
                f = line.strip()
                if f in SELF_EXCLUDE:
                    continue  # 扫描器自身/夹具携带形态示例，历史命中无意义
                hits.setdefault(f, []).append(cur_rev[:8])
        return rev_count, hits
    revs = git(repo, "rev-list", f"-{int(mode)}", "HEAD").stdout.split()
    hist_pat = HIST_PICKAXE
    hits = {}
    for rev in revs:
        r = git(repo, "grep", "-I", "-i", "-l", "-E", hist_pat, rev, check=False)
        if r.returncode == 0 and r.stdout.strip():
            for line in r.stdout.splitlines():
                f = line.split(":", 1)[1] if ":" in line else line
                if f in SELF_EXCLUDE:
                    continue  # 扫描器自身/夹具携带形态示例，历史命中无意义
                hits.setdefault(f, []).append(rev[:8])
    return revs, hits


def warn_shallow(repo: Path):
    if (repo / ".git" / "shallow").is_file():
        print("  ⚠ 浅克隆仓库（.git/shallow 在场）：git 历史不完整——")
        print("     历史扫描范围仅覆盖浅化边界内可见提交，浅化边界之前的泄露不可见。")
        return True
    return False


def add_fingerprints(repo: Path, baseline_path: Path, baseline, per_check, per_file_values):
    """只为【已在基线】的 TOKEN/PW 条目补充当前命中值的指纹——绝不新增条目。"""
    if not baseline_path.is_file():
        print("  ✗ 基线文件不存在，无条目可补充指纹")
        return 1
    lines = baseline_path.read_text(encoding="utf-8").splitlines()
    out, changed = [], 0
    for raw in lines:
        line = raw.strip()
        if not line or line.startswith("#"):
            out.append(raw)
            continue
        parts = line.split("|", 3)
        if len(parts) < 2:
            out.append(raw)
            continue
        check, path_ = parts[0].strip(), parts[1].strip()
        key = (check, path_)
        reason = parts[2].strip() if len(parts) > 2 and parts[2].strip() else "已登记暴露（未注原因）"
        old_fps = ({t.strip() for t in parts[3].split(",") if t.strip()}
                   if len(parts) > 3 else set())
        if (check in FINGERPRINT_CHECKS and key in baseline and not old_fps
                and path_ in per_check.get(check, set())):
            fps = sorted(per_file_values.get(key, old_fps))
            if fps:
                out.append(f"{check}|{path_}|{reason}|{','.join(fps)}")
                changed += 1
                continue
        out.append(raw)
    if changed:
        baseline_path.write_text("\n".join(out) + "\n", encoding="utf-8")
        print(f"  ✓ 已为 {changed} 条既有基线条目补充值指纹（值不回显；只补既有条目，未新增任何豁免）")
    else:
        print("  ℹ 无需补充：无「已在基线且缺指纹且当前命中」的 TOKEN/PW 条目")
    return 0


def main():
    ap = argparse.ArgumentParser(description="secret-scan v3.1（阶段十强化版）")
    ap.add_argument("--repo", default=None, help="目标仓库（默认=脚本所在仓库根）")
    ap.add_argument("--history", nargs="?", const="30", default=None, metavar="N|all",
                    help="历史扫描：N=HEAD 线性最近 N 个提交；all=全引用（分支+Tag）")
    ap.add_argument("--baseline", default=None)
    ap.add_argument("--add-fingerprints", action="store_true",
                    help="为既有基线 TOKEN/PW 条目补充当前命中值指纹（不新增条目）")
    args = ap.parse_args()

    repo = Path(args.repo).resolve() if args.repo else Path(__file__).resolve().parent.parent
    baseline_path = (Path(args.baseline).resolve() if args.baseline
                     else repo / "scripts" / "secret-scan-baseline.txt")
    if not (repo / ".git").exists():
        print(f"✗ 目标不是 git 仓库: {repo}")
        return 2
    baseline = load_baseline(baseline_path)
    print("==> 密钥泄露扫描（secret-scan v3.1 · 阶段十强化版）")
    print(f"    仓库: {repo}")

    # ── 基线指纹补充模式（只补既有条目）──
    if args.add_fingerprints:
        per_check, per_file_values, _, _, _ = scan_tree(repo)
        return add_fingerprints(repo, baseline_path, baseline, per_check, per_file_values)

    # ── 历史模式 ──
    if args.history is not None:
        hist_arg = str(args.history).strip().lower()
        try:
            mode = int(hist_arg)
        except ValueError:
            if hist_arg == "all":
                mode = "all"
            else:
                print(f"✗ --history 参数无效（{args.history}）：应为整数 N 或 all")
                return 2
        warn_shallow(repo)
        revs, hits = scan_history(repo, mode)
        scope = (f"全引用 pickaxe（git log --all -G：本地分支 + Tag 可达全部 {revs} 个提交，含已删除文件与旁支）"
                 if mode == "all" else f"HEAD 线性最近 {len(revs)} 个提交")
        print(f"    历史扫描：{scope}")
        if hits:
            print("  ❌ 历史提交中存在泄露形态（修复工作树 ≠ 清除历史；处置须所有者批准的重写）:")
            for f, rev_list in sorted(hits.items()):
                shown = ", ".join(rev_list[:3]) + ("…" if len(rev_list) > 3 else "")
                print(f"     {f}  (提交: {shown}，共 {len(rev_list)} 个)")
            return 1
        print("  ✓ 历史扫描无命中")
        return 0

    # ── 当前树模式 ──
    per_check, per_file_values, local_tracked, vault_refs, tracked = scan_tree(repo)
    vault_present = (repo / VAULT_FILE).exists() or VAULT_FILE in tracked
    cred_ts_hits = []
    if (repo / CRED_TS).is_file():
        t, _ = read_text(repo / CRED_TS)
        if t and any(re.search(p, t) for p in CRED_TS_PATTERNS):
            cred_ts_hits.append(CRED_TS)

    findings, warns, seen, new_values = [], [], set(), []
    for check in ("TOKEN", "CERT", "PW", "XOR", "KS"):
        for f in sorted(per_check[check]):
            key = (check, f)
            if key in baseline:
                reason, baseline_fps = baseline[key]
                warns.append((check, f, reason))
                seen.add(key)
                if baseline_fps:  # 值指纹比对（阶段十：同文件新秘密/篡改检出）
                    cur = per_file_values.get(key, set())
                    extra = cur - baseline_fps
                    if extra:
                        new_values.append((check, f, sorted(extra)))
            else:
                findings.append((check, f))
    for f in local_tracked:
        findings.append(("LOCAL", f))
    if vault_present:
        findings.append(("VAULT", VAULT_FILE))
    for f in vault_refs:
        findings.append(("VAULTREF", f))
    for f in cred_ts_hits:
        findings.append(("CREDTS", f))

    for check, f, reason in warns:
        print(f"  ⚠ 已知暴露（基线登记 · 处置待批）: [{check}] {f} — {reason}")
    for check, f in findings:
        print(f"  ❌ 新命中（基线外，硬失败）: [{check}] {f}")
    for check, f, fps in new_values:
        print(f"  ❌ 新秘密值（基线指纹外，硬失败）: [{check}] {f} — {len(fps)} 个未登记值指纹 {fps}")
    for key in baseline:
        if key not in seen and key not in findings:
            print(f"  ℹ 基线条目已无命中（可清理）: {key[0]}|{key[1]}")

    if findings or new_values:
        total = len(findings) + len(new_values)
        print(f"密钥泄露扫描未通过：{total} 个基线外新命中/新值（阻断测试/构建）")
        return 1
    print(f"  ✓ 密钥泄露扫描通过（基线已知暴露 {len(warns)} 项持续可见 · 新增零命中）")
    return 0


if __name__ == "__main__":
    sys.exit(main())
