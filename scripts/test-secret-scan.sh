#!/usr/bin/env bash
# test-secret-scan.sh —— secret-scan v3 自测（阶段九 · 任务 B 验收）
# ══════════════════════════════════════════════════════════════════
# 在临时 git 仓库中植入【纯模拟凭据】（绝不使用真实凭据作样本），断言：
#   T1 干净树 → exit 0
#   T2 植入模拟秘密（Token/PW 三形态/XOR 混淆/KS keystore/私钥 PEM/CERT）
#      → exit 1 且各族全部检出
#   T3 基线登记后 → exit 0（WARN 可见）
#   T4 移除秘密并提交 → 当前树 exit 0；--history 5 仍能在历史提交中检出 → exit 1
#   T5 基线陈旧项提示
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
printf -- '-----BEGIN RSA PRIVATE KEY-----\nFAKEKEYMATERIALNOTREAL==\n-----END RSA PRIVATE KEY-----\n' > app/fake_key.pem
printf -- '-----BEGIN CERTIFICATE-----\nFAKECERTNOTREAL==\n-----END CERTIFICATE-----\n' > app/fake_cert.pem
git -C "$TMP" add -A && git -C "$TMP" commit -qm "plant fake secrets"
OUT=$($SCAN 2>&1); RC=$?
echo "$OUT" | sed 's/^/    | /' | head -12
[ $RC -eq 1 ] && ok "T2 植入后 exit 1" || bad "T2 应 exit 1（实际 $RC）"
for fam in TOKEN PW XOR KS CERT; do
  echo "$OUT" | grep -q "\[$fam\]" && ok "T2 检出 $fam" || bad "T2 未检出 $fam"
done

# ── T3: 基线登记 → WARN 不阻断 ──
echo "T3 基线登记（期望 exit 0 + WARN 可见）"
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

echo "══════════════════════════════════"
echo "自测汇总: PASS=$PASS FAIL=$FAILED"
[ $FAILED -eq 0 ] && echo "ALL-PASS" || echo "HAS-FAILURES"
exit $([ $FAILED -eq 0 ] && echo 0 || echo 1)
