#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
secret-scan v3（阶段九整改）——密钥泄露扫描内核
════════════════════════════════════════════════════════════════════
整改背景（阶段八 P0 审计实证的五个缺陷）：
  ① 扫描面排除了 android-app/keystore/ 目录——官方 keystore 被跟踪从未被
     扫描面覆盖；
  ② 无任何口令变量形态扫描——GKD_*_PASSWORD / ks-pass pass: / 中文「密码」
     等形态全部漏过（release-build.sh 明文口令在眼皮底下全绿）；
  ③ 无 XOR 等简单混淆检测——FeedbackUploader.kt 双层 XOR+Base64 令牌（公开
     源码可还原）从未命中；
  ④ 只扫当前跟踪文件，不扫历史提交；
  ⑤ ②号红线只查 v7 遗留 src/lib/credentials.ts（v8 树不存在）。

v3 设计：
  A. 扫描面 = 全部 git 跟踪文本文件（含 keystore 目录与 .agents 参考快照，
     无目录级排除；keystore 二进制以 KS 检查族正面覆盖）；
  B. 检查族：TOKEN / CERT / PW / XOR / KS + 策略不变量 LOCAL/VAULT/VAULTREF/
     CREDTS（后者无基线语义，直接失败）；
  C. 基线机制（scripts/secret-scan-baseline.txt）：已知暴露逐文件登记 →
     WARN 持续可见不阻断；基线外任何新命中 → 硬失败 exit 1。基线收窄到
     文件粒度——语义是「已知暴露持续可见 + 新增零容忍」，非排除规则；
  D. --history [N]：对最近 N 个提交 git grep 粗粒度检测（默认 30）。历史
     命中 exit 1——修复工作树 ≠ 清除历史，处置须所有者批准；
  E. --repo PATH 供自测（临时仓库）。

退出码：0 = 干净或仅基线 WARN；1 = 基线外命中（或历史命中）；2 = 用法错误。
凭据纪律：任何输出不含凭据值——只输出检查族 ID + 文件路径 + 提交哈希。
"""
import argparse
import re
import subprocess
import sys
from pathlib import Path

BINARY_SUFFIXES = {
    ".apk", ".jar", ".png", ".webp", ".jpg", ".jpeg", ".gif", ".zip", ".gz",
    ".so", ".ttf", ".otf", ".bin", ".exe", ".dll", ".dylib", ".ipa", ".dex",
    ".class", ".wasm", ".pdf", ".mp4", ".webm", ".psd", ".ico",
}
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


def git(repo, *args, check=True):
    r = subprocess.run(["git", "-C", str(repo), *args], capture_output=True, text=True)
    if check and r.returncode != 0:
        raise RuntimeError(f"git {args[:2]} 失败: {r.stderr.strip()[:200]}")
    return r


def load_baseline(path: Path):
    entries = {}
    if not path.is_file():
        return entries
    for raw in path.read_text(encoding="utf-8").splitlines():
        line = raw.strip()
        if not line or line.startswith("#"):
            continue
        parts = line.split("|", 2)
        if len(parts) < 2:
            print(f"  ⚠ 基线格式错误（忽略）: {line[:60]}")
            continue
        entries[(parts[0].strip(), parts[1].strip())] = (
            parts[2].strip() if len(parts) > 2 else "已登记暴露（未注原因）")
    return entries


def read_text(path: Path):
    """返回 (text, is_binary)。二进制不参与文本扫描。"""
    try:
        data = path.read_bytes()
    except OSError:
        return None, True
    if b"\x00" in data[:8192]:
        return None, True
    return data.decode("utf-8", errors="replace"), False


def pw_hit_lines(text: str):
    """返回命中行号列表（模式 + 值含数字 + 行无安全引用形态）。"""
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
            out.append(lineno)
            break
    return out


def xor_is_obfuscated(text: str):
    """同文件同时含高熵字面量(≥40) 与 XOR 解码器痕迹 → 疑似混淆凭据。"""
    has_blob = re.search(XOR_HIGH_ENTROPY, text) is not None
    has_decoder = any(re.search(mk, text) for mk in XOR_DECODER_MARKERS)
    return has_blob and has_decoder


def scan_tree(repo: Path):
    tracked = [f for f in git(repo, "ls-files").stdout.splitlines() if f]
    per_check = {k: set() for k in ("TOKEN", "CERT", "PW", "XOR", "KS")}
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
        if p.suffix.lower() in BINARY_SUFFIXES:
            continue
        text, is_binary = read_text(p)
        if is_binary or text is None:
            continue
        if any(re.search(pat, text) for pat in TOKEN_PATTERNS):
            per_check["TOKEN"].add(rel)
        if any(re.search(pat, text) for pat in CERT_PATTERNS):
            per_check["CERT"].add(rel)
        if pw_hit_lines(text):
            per_check["PW"].add(rel)
        if xor_is_obfuscated(text):
            per_check["XOR"].add(rel)
        if re.search(r"\.(mjs|cjs|js|ts|tsx|sh|py)$", rel) and re.search(VAULT_IMPORT_RE, text):
            vault_refs.append(rel)
    return per_check, local_tracked, vault_refs, tracked


def scan_history(repo: Path, n: int):
    revs = git(repo, "rev-list", f"-{n}", "HEAD").stdout.split()
    hist_pat = "|".join([
        r"ghp_[A-Za-z0-9]{30,}", r"github_pat_[A-Za-z0-9_]{60,}",
        r"gho_[A-Za-z0-9]{30,}", r"ghu_[A-Za-z0-9]{30,}",
        r"ghs_[A-Za-z0-9]{30,}", r"ghr_[A-Za-z0-9]{30,}",
        r"AKIA[0-9A-Z]{16}",
        r"-P[A-Z]+_(STORE|KEY)_PASSWORD=[^[:space:]\"']+",
        r"pass:[A-Za-z0-9@#$%^&+=!._-]{6,}",
        r"(密码|口令)[[:space:]:=：`\[]+[A-Za-z0-9@#$%^&+=!._-]{4,}",
        r"-----BEGIN (RSA |EC |OPENSSH |DSA |ENCRYPTED )?PRIVATE KEY",
    ])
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


def main():
    ap = argparse.ArgumentParser(description="secret-scan v3（阶段九整改版）")
    ap.add_argument("--repo", default=None, help="目标仓库（默认=脚本所在仓库根）")
    ap.add_argument("--history", nargs="?", type=int, const=30, default=None, metavar="N")
    ap.add_argument("--baseline", default=None)
    args = ap.parse_args()

    repo = Path(args.repo).resolve() if args.repo else Path(__file__).resolve().parent.parent
    baseline_path = (Path(args.baseline).resolve() if args.baseline
                     else repo / "scripts" / "secret-scan-baseline.txt")
    if not (repo / ".git").exists():
        print(f"✗ 目标不是 git 仓库: {repo}")
        return 2
    baseline = load_baseline(baseline_path)
    print("==> 密钥泄露扫描（secret-scan v3 · 阶段九整改版）")
    print(f"    仓库: {repo}")

    # ── 历史模式 ──
    if args.history is not None:
        revs, hits = scan_history(repo, args.history)
        print(f"    历史扫描：最近 {len(revs)} 个提交（粗粒度形态）")
        if hits:
            print("  ❌ 历史提交中存在泄露形态（修复工作树 ≠ 清除历史；处置须所有者批准的重写）:")
            for f, rev_list in sorted(hits.items()):
                shown = ", ".join(rev_list[:3]) + ("…" if len(rev_list) > 3 else "")
                print(f"     {f}  (提交: {shown}，共 {len(rev_list)} 个)")
            return 1
        print("  ✓ 历史扫描无命中")
        return 0

    # ── 当前树模式 ──
    per_check, local_tracked, vault_refs, tracked = scan_tree(repo)
    vault_present = (repo / VAULT_FILE).exists() or VAULT_FILE in tracked
    cred_ts_hits = []
    if (repo / CRED_TS).is_file():
        t, _ = read_text(repo / CRED_TS)
        if t and any(re.search(p, t) for p in CRED_TS_PATTERNS):
            cred_ts_hits.append(CRED_TS)

    findings, warns, seen = [], [], set()
    for check in ("TOKEN", "CERT", "PW", "XOR", "KS"):
        for f in sorted(per_check[check]):
            key = (check, f)
            if key in baseline:
                warns.append((check, f, baseline[key]))
                seen.add(key)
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
    for key in baseline:
        if key not in seen and key not in findings:
            print(f"  ℹ 基线条目已无命中（可清理）: {key[0]}|{key[1]}")

    if findings:
        print(f"密钥泄露扫描未通过：{len(findings)} 个基线外新命中（阻断测试/构建）")
        return 1
    print(f"  ✓ 密钥泄露扫描通过（基线已知暴露 {len(warns)} 项持续可见 · 新增零命中）")
    return 0


if __name__ == "__main__":
    sys.exit(main())
