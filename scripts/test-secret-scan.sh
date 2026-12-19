#!/usr/bin/env bash
# test-secret-scan.sh —— secret-scan v3.1 自测（阶段九 15 断言 + 阶段十 6 组新断言）
# ══════════════════════════════════════════════════════════════════
# 在临时 git 仓库中植入【纯模拟凭据】（绝不使用真实凭据作样本），断言：
#   T1 干净树 → exit 0
#   T2 植入模拟秘密（Token/PW 三形态/XOR 混淆/KS keystore/私钥 PEM/CERT）
#      → exit 1 且各族全部检出
#   T3 基线登记后 → exit 0（WARN 可见；无指纹基线 = 文件粒度旧行为不变）
#   T4 移除秘密并提交 → 当前树 exit 0；--history 5 仍能在历史提交中检出 → exit 1
#   T5 基线陈旧项提示
#   T6 同文件第二个秘密（基线带值指纹）→ 检出 exit 1；无指纹基线时保持 WARN（旧行为）
#   T7 修改已有秘密值（指纹变化）→ 检出 exit 1
#   T8 秘密移动/改名/复制到新文件 → 检出 exit 1（文件粒度基线不豁免新路径）
#   T9 二进制后缀伪装（.apk 后缀的纯文本秘密）→ 检出 exit 1
#   T10 浅克隆环境 → 历史扫描明确输出「扫描范围受浅化边界限制」警告
#   T11 --history all 覆盖旁支提交（--history N 漏检的分支历史）
# 全部断言通过 exit 0；任一失败 exit 1。
set -uo pipefail
SRC_REPO=/home/z/my-project/Skip-Ad
TMP=$(mktemp -d /tmp/secsan.XXXXXX)
PASS=0; FAILED=0
ok()   { PASS=$((PASS+1)); echo "  PASS: $1"; }
bad()  { FAILED=$((FAILED+1)); echo "  FAIL: $1"; }

cleanup() { rm -rf "$TMP"; }
trap cleanup EXIT
cd "$TMP"   # 一切文件操作严格限定在临时仓库内（曾因缺此行误写真实仓库，已修复）

# ── 搭建临时仓库（含扫描器副本）──
mkdir -p "$TMP/scripts"
cp "$SRC_REPO/scripts/secret_scan.py" "$TMP/scripts/"
git -C "$TMP" init -q
git -C "$TMP" config user.email t@example.invalid
git -C "$TMP" config user.name "ScanSelfTest"
echo "# clean" > README.md
git -C "$TMP" add README.md && git -C "$TMP" commit -qm "init clean"
SCAN="python3 $TMP/scripts/secret_scan.py"
FP() { python3 -c "import hashlib;print(hashlib.sha256(b'$1').hexdigest()[:8])"; }

# ── T1: 干净树 ──
echo "T1 干净树（期望 exit 0）"
$SCAN >/dev/null 2>&1 && ok "T1 干净树 exit 0" || bad "T1 干净树应 exit 0"

# ── T2: 植入模拟秘密（全部为假造值）──
echo "T2 植入模拟秘密（期望各族全部检出，exit 1）"
mkdir -p app
# 假 GitHub PAT（40+ 位，纯 A 填充——无真实凭据语义）
printf 'const TOKEN = "ghp_%s";\n' "$(printf 'A%.0s' $(seq 1 36))" > app/fake_token.js
# 假口令三形态
printf '#!/bin/sh\n./gradlew a -PGKD_STORE_PASSWORD=FakePw123Stage9\n' > app/fake_cli.sh
printf 'storePassword = "FakePw456X"\n' > app/fake_literal.kts
printf -- '--ks-pass pass:FakePw789z --key-pass pass:FakePw789z\n' > app/fake_apksigner.sh
printf '签名密码 FakePw321q（假造）\n' > app/fake_prose.md
# 假 XOR 混淆凭据结构（高熵字面量 + XOR 解码器）
FAKEBLOB=$(printf 'FAKE%sTOKEN%sBLOB' "$(printf 'X%.0s' $(seq 1 12))" "$(printf 'Y%.0s' $(seq 1 12))" | base64 | tr -d '\n')
cat > app/FakeUploader.kt <<EOF
private const val L2 = "$FAKEBLOB"
internal fun builtInToken(): String {
    val layer1 = xorWith(b64Decode(L2), keyB)
    return xorWith(b64Decode(layer1), "Fake::key")
}
private fun xorWith(input: String, key: String): String = input
EOF
# 假 keystore 材料（随机字节——非任何真实密钥材料）
head -c 64 /dev/urandom > app/fake.keystore
# 假私钥 PEM / 假证书
printf -- '[REDACTED:ssh_private_key]\nFAKEKEYMATERIALNOTREAL==\n-----END RSA PRIVATE KEY-----\n' > app/fake_key.pem
printf -- '-----BEGIN CERTIFICATE-----\nFAKECERTNOTREAL==\n-----END CERTIFICATE-----\n' > app/fake_cert.pem
git -C "$TMP" add -A && git -C "$TMP" commit -qm "plant fake secrets"
OUT=$($SCAN 2>&1); RC=$?
echo "$OUT" | sed 's/^/    | /' | head -12
[ $RC -eq 1 ] && ok "T2 植入后 exit 1" || bad "T2 应 exit 1（实际 $RC）"
for fam in TOKEN PW XOR KS CERT; do
  echo "$OUT" | grep -q "\[$fam\]" && ok "T2 检出 $fam" || bad "T2 未检出 $fam"
done

# ── T3: 基线登记（无指纹，旧行为不变）→ WARN 不阻断 ──
echo "T3 基线登记（无指纹；期望 exit 0 + WARN 可见）"
{
  echo "TOKEN|app/fake_token.js|T3 登记项"
  echo "PW|app/fake_cli.sh|T3 登记项"
  echo "PW|app/fake_literal.kts|T3 登记项"
  echo "PW|app/fake_apksigner.sh|T3 登记项"
  echo "PW|app/fake_prose.md|T3 登记项"
  echo "XOR|app/FakeUploader.kt|T3 登记项"
  echo "KS|app/fake.keystore|T3 登记项"
  echo "TOKEN|app/fake_key.pem|T3 登记项"
  echo "CERT|app/fake_cert.pem|T3 登记项"
} > "$TMP/scripts/secret-scan-baseline.txt"
OUT=$($SCAN 2>&1); RC=$?
[ $RC -eq 0 ] && ok "T3 基线后 exit 0" || bad "T3 应 exit 0（实际 $RC）"
echo "$OUT" | grep -q "已知暴露" && ok "T3 WARN 可见" || bad "T3 WARN 未输出"
echo "$OUT" | grep -q "新增零命中" && ok "T3 汇总正确" || bad "T3 汇总缺失"

# ── T4: 清除秘密 + 历史检出 ──
echo "T4 历史扫描（秘密已从当前树删除，但历史提交必须检出）"
rm "$TMP"/scripts/secret-scan-baseline.txt   # 历史模式不读基线
git -C "$TMP" rm -q app/fake_token.js app/fake_cli.sh app/fake_literal.kts \
  app/fake_apksigner.sh app/fake_prose.md app/FakeUploader.kt \
  app/fake.keystore app/fake_key.pem app/fake_cert.pem
git -C "$TMP" commit -qm "remove fake secrets"
$SCAN >/dev/null 2>&1 && ok "T4a 当前树恢复 exit 0" || bad "T4a 当前树应 exit 0"
OUT=$($SCAN --history 5 2>&1); RC=$?
echo "$OUT" | sed 's/^/    | /' | head -8
[ $RC -eq 1 ] && ok "T4b 历史命中 exit 1" || bad "T4b 历史应 exit 1（实际 $RC）"
echo "$OUT" | grep -q "app/fake_token.js" && ok "T4c 历史定位到文件" || bad "T4c 未定位文件"

# ── T5: 基线陈旧提示 ──
echo "T5 基线陈旧项提示（期望 ℹ 提示 + exit 0）"
echo "PW|app/gone_file.md|陈旧项" > "$TMP/scripts/secret-scan-baseline.txt"
OUT=$($SCAN 2>&1); RC=$?
echo "$OUT" | grep -q "可清理" && ok "T5 陈旧提示" || bad "T5 未提示陈旧"
[ $RC -eq 0 ] && ok "T5 exit 0" || bad "T5 应 exit 0（实际 $RC）"

# ═══ 阶段十新断言（T6–T11）═══

# ── T6: 同文件第二个秘密（值指纹机制）──
echo "T6 同文件第二个秘密（基线带值指纹 → 必须检出）"
rm "$TMP"/scripts/secret-scan-baseline.txt
mkdir -p app   # T4 的 git rm 已清空 app 目录（git 不跟踪空目录）——重建
printf '#!/bin/sh\n./gradlew a -PGKD_STORE_PASSWORD=FakePw123Stage9\n' > app/fake_cli.sh
git -C "$TMP" add -A && git -C "$TMP" commit -qm "replant one fake pw"
FP1=$(FP 'FakePw123Stage9')
echo "PW|app/fake_cli.sh|T6 登记项（带指纹）|$FP1" > "$TMP/scripts/secret-scan-baseline.txt"
OUT=$($SCAN 2>&1); RC=$?
[ $RC -eq 0 ] && ok "T6a 指纹吻合 exit 0" || bad "T6a 应 exit 0（实际 $RC，OUT: $OUT）"
# T6b：同文件追加第二个秘密 → 新值指纹 → 硬失败
printf 'KS_PASS=FakePw999Stage10\n' >> app/fake_cli.sh
OUT=$($SCAN 2>&1); RC=$?
[ $RC -eq 1 ] && ok "T6b 同文件第二个秘密检出 exit 1" || bad "T6b 应 exit 1（实际 $RC）"
echo "$OUT" | grep -q "新秘密值" && ok "T6c 输出标注「新秘密值」" || bad "T6c 未标注新秘密值"
# T6d：无指纹基线的旧行为（文件粒度豁免盲区，如实断言其存在）
printf 'PW|app/fake_cli.sh|T6 登记项（无指纹）\n' > "$TMP/scripts/secret-scan-baseline.txt"
OUT=$($SCAN 2>&1); RC=$?
[ $RC -eq 0 ] && ok "T6d 无指纹基线保持旧行为 exit 0（盲区在案，指纹机制必要性证明）" \
  || bad "T6d 无指纹基线应 exit 0（实际 $RC）"

# ── T7: 修改已有秘密值 ──
echo "T7 修改已有秘密值（指纹变化 → 必须检出）"
printf '#!/bin/sh\n./gradlew a -PGKD_STORE_PASSWORD=FakePw777Stage10\n' > app/fake_cli.sh
git -C "$TMP" add -A && git -C "$TMP" commit -qm "modify fake pw value"
echo "PW|app/fake_cli.sh|T7 登记项|$FP1" > "$TMP/scripts/secret-scan-baseline.txt"
OUT=$($SCAN 2>&1); RC=$?
[ $RC -eq 1 ] && ok "T7 篡改值检出 exit 1" || bad "T7 应 exit 1（实际 $RC）"
echo "$OUT" | grep -q "新秘密值" && ok "T7 输出标注「新秘密值」" || bad "T7 未标注"

# ── T8: 秘密移动 / 复制到新文件 ──
echo "T8 秘密移动与复制（新路径 → 文件粒度基线不豁免 → 检出）"
printf '#!/bin/sh\n./gradlew a -PGKD_STORE_PASSWORD=FakePw123Stage9\n' > app/fake_cli.sh
git -C "$TMP" add -A && git -C "$TMP" commit -qm "restore first fake pw"
echo "PW|app/fake_cli.sh|T8 登记项|$FP1" > "$TMP/scripts/secret-scan-baseline.txt"
# 移动（改名）：基线登记的旧路径不再命中 → 新路径命中 → 硬失败
git -C "$TMP" mv app/fake_cli.sh app/fake_moved.sh
OUT=$($SCAN 2>&1); RC=$?
[ $RC -eq 1 ] && ok "T8a 移动到新路径检出 exit 1" || bad "T8a 应 exit 1（实际 $RC）"
echo "$OUT" | grep -q "app/fake_moved.sh" && ok "T8b 定位到新路径" || bad "T8b 未定位新路径"
# 复制：新副本路径命中 → 硬失败
git -C "$TMP" mv app/fake_moved.sh app/fake_cli.sh
cp app/fake_cli.sh app/fake_copy.sh
git -C "$TMP" add -A && git -C "$TMP" commit -qm "copy fake pw file"
OUT=$($SCAN 2>&1); RC=$?
[ $RC -eq 1 ] && ok "T8c 复制副本检出 exit 1" || bad "T8c 应 exit 1（实际 $RC）"
echo "$OUT" | grep -q "app/fake_copy.sh" && ok "T8d 定位到副本路径" || bad "T8d 未定位副本"
rm app/fake_copy.sh

# ── T9: 二进制后缀伪装（.apk 后缀的纯文本秘密）──
echo "T9 二进制后缀伪装（纯文本 .apk → 必须扫描，不得按后缀跳过）"
cp app/fake_cli.sh app/fake_disguised.apk
git -C "$TMP" add -A && git -C "$TMP" commit -qm "disguise fake pw as apk"
OUT=$($SCAN 2>&1); RC=$?
[ $RC -eq 1 ] && ok "T9a .apk 伪装检出 exit 1" || bad "T9a 应 exit 1（实际 $RC）"
echo "$OUT" | grep -q "app/fake_disguised.apk" && ok "T9b 定位伪装文件" || bad "T9b 未定位伪装文件"
git -C "$TMP" rm -q app/fake_disguised.apk

# ── T10: 浅克隆警告 ──
echo "T10 浅克隆环境提示（历史扫描范围不完整必须显式警告）"
touch "$TMP/.git/shallow"
OUT=$($SCAN --history 5 2>&1); RC=$?
echo "$OUT" | grep -q "浅克隆" && ok "T10a 浅克隆警告输出" || bad "T10a 未输出浅克隆警告"
echo "$OUT" | grep -q "浅化边界" && ok "T10b 警告含范围限制说明" || bad "T10b 警告缺范围说明"
rm -f "$TMP/.git/shallow"
[ $RC -eq 1 ] && ok "T10c 历史命中语义不变" || bad "T10c 历史 exit 语义异常（$RC）"

# ── T11: --history all 覆盖旁支提交 ──
echo "T11 --history all 全引用覆盖（旁支提交秘密必须可见）"
mkdir -p app
git -C "$TMP" checkout -q -b side-branch
printf 'const TOKEN = "ghp_%s";\n' "$(printf 'B%.0s' $(seq 1 36))" > app/side_secret.js
git -C "$TMP" add -A && git -C "$TMP" commit -qm "side branch secret"
git -C "$TMP" checkout -q -   # 回主分支（side 提交不在 HEAD 祖先线）
rm "$TMP"/scripts/secret-scan-baseline.txt
OUT=$($SCAN --history 10 2>&1); RC=$?
echo "$OUT" | grep -q "app/side_secret.js" && bad "T11a HEAD 线性扫描不应含旁支（基线对照）" \
  || ok "T11a --history 10 不含旁支（预期差异基线）"
OUT=$($SCAN --history all 2>&1); RC=$?
[ $RC -eq 1 ] && ok "T11b --history all 检出 exit 1" || bad "T11b 应 exit 1（实际 $RC）"
echo "$OUT" | grep -q "app/side_secret.js" && ok "T11c 旁支秘密被全引用扫描定位" \
  || bad "T11c 全引用扫描未定位旁支秘密"
echo "$OUT" | grep -q "全引用" && ok "T11d 输出标注全引用范围" || bad "T11d 未标注扫描范围"

echo "══════════════════════════════════"
echo "自测汇总: PASS=$PASS FAIL=$FAILED"
[ $FAILED -eq 0 ] && echo "ALL-PASS" || echo "HAS-FAILURES"
exit $([ $FAILED -eq 0 ] && echo 0 || echo 1)
