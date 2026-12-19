#!/usr/bin/env bash
# release-build.sh — 官方签名发布构建唯一入口（v2.1.31 召回事故根治层）
# ══════════════════════════════════════════════════════════════════════════
# 事故档案（永久记录 · 2026-12-10 v2.1.31 召回）：
#   GKD_STORE_FILE 构建属性缺失时 GkdSigning.resolveSigningConfig 静默回退
#   debug keystore → v2.1.31 以 CN=Android Debug 签名发布（versionName 还带
#   脏树后缀 2.1.31-7b632e7）→ 全体用户覆盖安装
#   INSTALL_FAILED_UPDATE_INCOMPATIBLE(-7) 被迫召回。v8.1.8 同型事故第 2 次
#   复发——人工纪律不可靠，本脚本 + gkd-android 签名铁闸双层硬化。
#
# 本脚本四道闸（缺一构建失败）：
#   闸1 干净树：git 工作树必须 clean——脏树构建 versionName 会带 -hash 后缀；
#   闸2 精确tag：HEAD 必须 exact-match 一个 tag（versionNameSuffix=null 消后缀）；
#   闸3 官方签名（阶段十一出仓版）：凭据链 = 环境变量 GKD_* 四键 →
#        仓库外配置 ~/.config/skip-ad/signing.env（0600）——脚本与仓库任何文件
#        不再持有口令/keystore 位置绑定；构建前 keytool 证书身份预验（== 基线）；
#   闸4 产物验证：编译后 apksigner 证书 SHA-256 必须等于官方证书基线
#        05ada6e3f7a4fc6bf77449611c24f51e1ef4caa0a91a5cdd02c4d877738e6f79
#        + versionName 无 '-' 后缀 + versionCode 大于 dist 历史最大。
#
# 阶段十一签名材料出仓（2026-12-19）：官方 keystore 自本阶段起不再随仓库
# 分发（git rm --cached + 工作树移除；git 历史中的既有暴露面处置须所有者
# 单独授权，见 docs/SECURITY.md R2 与阶段十一报告）。凭据交付形态：
#   ~/.config/skip-ad/signing.env（0600）四键：GKD_STORE_FILE / GKD_STORE_PASSWORD /
#   GKD_KEY_ALIAS / GKD_KEY_PASSWORD（KEY=VALUE）；或每次构建前导出同名环境
#   变量（环境变量优先级高于 signing.env）。
#
# 用法：scripts/release-build.sh <期望versionName> [输出路径.apk]
#   例：scripts/release-build.sh 2.1.32 dist/adshield-v2.1.32.apk
# 流程铁律：先 commit 发布树（清单/dist/README 全就位）→ 打 tag 在该提交 →
#   本脚本构建 → GitHub Release 上传 → cdn/extras 推送。顺序不可倒置。
set -euo pipefail

ROOT="$(cd "$(dirname "$0")/.." && pwd)"
cd "$ROOT/skip-ad-v8"
BT="${ANDROID_BUILD_TOOLS:-/home/z/android-sdk/build-tools/37.0.0}"
AAPT="$BT/aapt"; APKSIGNER="$BT/apksigner"; KEYTOOL="${KEYTOOL:-keytool}"
EXPECT_VER="${1:?用法: release-build.sh <期望versionName> [输出.apk]}"
OUT="${2:-$ROOT/dist/adshield-v$EXPECT_VER.apk}"
case "$OUT" in /*) ;; *) OUT="$ROOT/$OUT";; esac  # v2.1.32 修复：OUT 一律锚定仓库根（相对路径曾被解析进 skip-ad-v8/dist/）
OFFICIAL_CERT="05ada6e3f7a4fc6bf77449611c24f51e1ef4caa0a91a5cdd02c4d877738e6f79"
SIGNING_ENV="${GKD_SIGNING_ENV:-$HOME/.config/skip-ad/signing.env}"

# ── 闸1：干净树 ──
if [ -n "$(git status --porcelain)" ]; then
  echo "✗ 闸1（干净树）：工作树有未提交内容——脏树构建 versionName 会带 -hash 后缀"
  echo "  （v2.1.31 事故形态之二：2.1.31-7b632e7）。先提交或暂存全部改动再构建。"
  git status --short | head -10; exit 1
fi
echo "✓ 闸1：工作树干净"

# ── 闸2：HEAD 精确命中 tag（Git.kt versionNameSuffix 仅在 exact-match 时为 null）──
TAG="$(git describe --tags --exact-match 2>/dev/null || true)"
if [ -z "$TAG" ]; then
  echo "✗ 闸2（精确tag）：HEAD 未命中任何 tag——versionName 将带 -hash 后缀"
  echo "  （v2.1.31 事故形态之二）。先 commit 发布树并打 tag 在该提交："
  echo "  git tag -f v$EXPECT_VER && git push origin v$EXPECT_VER --force"
  exit 1
fi
echo "✓ 闸2：HEAD == tag $TAG（versionNameSuffix=null）"

# ── 闸3：官方签名凭据链（阶段十一出仓版：环境变量 > 仓库外 signing.env）──
# 环境变量已提供的键优先；signing.env 只补空缺键（0600 仓库外文件，非跟踪）。
_ENV_SF="${GKD_STORE_FILE:-}"; _ENV_SP="${GKD_STORE_PASSWORD:-}"
_ENV_KA="${GKD_KEY_ALIAS:-}"; _ENV_KP="${GKD_KEY_PASSWORD:-}"
if [ -f "$SIGNING_ENV" ]; then
  # shellcheck disable=SC1090  # 0600 属主文件，仅定义四键
  . "$SIGNING_ENV"
fi
[ -n "$_ENV_SF" ] && GKD_STORE_FILE="$_ENV_SF"
[ -n "$_ENV_SP" ] && GKD_STORE_PASSWORD="$_ENV_SP"
[ -n "$_ENV_KA" ] && GKD_KEY_ALIAS="$_ENV_KA"
[ -n "$_ENV_KP" ] && GKD_KEY_PASSWORD="$_ENV_KP"
unset _ENV_SF _ENV_SP _ENV_KA _ENV_KP

_MISSING=""
for _k in GKD_STORE_FILE GKD_STORE_PASSWORD GKD_KEY_ALIAS GKD_KEY_PASSWORD; do
  [ -n "${!_k:-}" ] || _MISSING="$_MISSING $_k"
done
if [ -n "$_MISSING" ]; then
  echo "✗ 闸3（凭据链）：官方签名凭据缺失：$_MISSING"
  echo "  凭据链：环境变量 GKD_STORE_FILE/GKD_STORE_PASSWORD/GKD_KEY_ALIAS/GKD_KEY_PASSWORD"
  echo "          → 仓库外配置 $SIGNING_ENV（0600，KEY=VALUE 四键）"
  echo "  示例：printf 'GKD_STORE_FILE=%s\\nGKD_STORE_PASSWORD=<口令>\\nGKD_KEY_ALIAS=adshield\\nGKD_KEY_PASSWORD=<口令>\\n' > $SIGNING_ENV && chmod 600 $SIGNING_ENV"
  echo "  （阶段十一起官方 keystore/口令不再入仓库任何文件——出仓治理见 docs/SECURITY.md）"
  exit 1
fi
KS="${GKD_STORE_FILE/#\~/$HOME}"
[ -f "$KS" ] || { echo "✗ 闸3：官方 keystore 文件不存在：$KS"; exit 1; }
# 3a 别名在场
"$KEYTOOL" -list -keystore "$KS" -storepass "$GKD_STORE_PASSWORD" 2>/dev/null \
  | grep -q "^$GKD_KEY_ALIAS, " \
  || { echo "✗ 闸3a：keystore 中不存在别名 $GKD_KEY_ALIAS（$KS）"; exit 1; }
# 3b 构建前证书身份预验（省掉错钥的整轮构建；闸4 的构建后验签仍为最终权威）
KSCERT="$("$KEYTOOL" -list -v -keystore "$KS" -storepass "$GKD_STORE_PASSWORD" 2>/dev/null \
  | grep -oP '(?<=SHA256: )[0-9A-F:]+' | head -1 | tr -d ':' | tr 'A-F' 'a-f')"
if [ "$KSCERT" != "$OFFICIAL_CERT" ]; then
  echo "✗ 闸3b（keystore 身份预验）：证书 SHA-256 ≠ 官方基线（构建前拦截错钥）"
  echo "  （基线 $OFFICIAL_CERT）——请确认 signing.env 指向官方 keystore"
  exit 1
fi
echo "✓ 闸3：凭据链就绪（出仓配置 $SIGNING_ENV）· keystore 证书身份 == 官方基线 ✓"

# ── 构建（低内存配方 · v2.1.40 Metaspace 640m 沿用）──
pkill -9 -f "GradleDaemon|KotlinCompileDaemon" 2>/dev/null || true
sleep 2
mkdir -p "$(dirname "$OUT")"
./gradlew :gkd-android:assembleGkdRelease -Dorg.gradle.workers.max=1 \
  "-Dkotlin.compiler.execution.strategy=in-process" \
  "-Dorg.gradle.jvmargs=-Xmx1300m -XX:MaxMetaspaceSize=640m" \
  "-PGKD_STORE_FILE=$KS" \
  "-PGKD_STORE_PASSWORD=$GKD_STORE_PASSWORD" \
  "-PGKD_KEY_ALIAS=$GKD_KEY_ALIAS" \
  "-PGKD_KEY_PASSWORD=$GKD_KEY_PASSWORD" \
  --console=plain | tail -3
cp gkd-android/build/outputs/apk/gkd/release/gkd-android-gkd-release.apk "$OUT"

# ── 闸4：产物三验证 ──
BADGE="$($AAPT dump badging "$OUT" 2>/dev/null)"
GOT_VER="$(echo "$BADGE" | grep -o "versionName='[^']*'" | head -1 | sed "s/versionName='//;s/'$//")"
GOT_CODE="$(echo "$BADGE" | grep -o "versionCode='[0-9]*'" | head -1 | grep -o '[0-9]*')"
CERT="$($APKSIGNER verify --print-certs "$OUT" 2>/dev/null | grep -o "SHA-256 digest: [0-9a-f]*" | head -1 | sed 's/SHA-256 digest: //')"

# 4a versionName 无后缀且等于期望
if [ "$GOT_VER" != "$EXPECT_VER" ]; then
  echo "✗ 闸4a：versionName='$GOT_VER' ≠ 期望 '$EXPECT_VER'（脏树后缀或版本错配）"; exit 1
fi
# 4b 官方证书
if [ "$CERT" != "$OFFICIAL_CERT" ]; then
  echo "✗ 闸4b：证书 SHA-256=$CERT ≠ 官方基线 $OFFICIAL_CERT（debug 签名/错 keystore）"; exit 1
fi
# 4c versionCode 严格大于 dist 历史
LAST_CODE=0; LAST_REF=""
for prev in "$ROOT"/dist/*.apk; do
  [ -f "$prev" ] || continue
  [ "$prev" = "$OUT" ] && continue
  pc="$($AAPT dump badging "$prev" 2>/dev/null | grep -o "versionCode='[0-9]*'" | head -1 | grep -o '[0-9]*')"
  [ -n "$pc" ] || continue
  if [ "$pc" -gt "$LAST_CODE" ]; then LAST_CODE="$pc"; LAST_REF="$(basename "$prev")"; fi
done
if [ -n "$LAST_CODE" ] && [ "$GOT_CODE" -le "$LAST_CODE" ]; then
  echo "✗ 闸4c：versionCode=$GOT_CODE ≤ dist 历史最大 $LAST_CODE（$LAST_REF）"; exit 1
fi

SHA256="$(sha256sum "$OUT" | cut -d' ' -f1)"
SIZE="$(stat -c%s "$OUT")"
echo "✓ 闸4：versionName=$GOT_VER（无后缀）· versionCode=$GOT_CODE（>$LAST_CODE）· 官方证书 ✓"
echo "✓ 产物：$OUT · $SIZE bytes"
echo "✓ SHA-256：$SHA256"
echo "DONE —— 记得随后：GitHub Release 上传 → cdn 孤儿分支 → extras（如本轮有新答复）→ README/清单提交"
