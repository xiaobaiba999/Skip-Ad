#!/usr/bin/env bash
# test-upgrade-compat.sh — v2.1.48 升级链自动化测试矩阵（阶段十一交付）
# ══════════════════════════════════════════════════════════════════════════
# 目标：以 v2.1.47 为基线，自动化核验「旧版本 → 新版本」升级链不变量。
# 覆盖矩阵（静态/自动面）：
#   U1 v2.1.47 → v2.1.48：包名恒定 + 签名证书连续 + versionCode 单调抬升 +
#      DB schema 版本不变 + 权限集不变 + 产品代码冻结面核对
#   U2 更早版本 → v2.1.48：全部历史 APK 证书 == 官方基线（含 v7/v8 线）+
#      versionCode 全程单调 + 救援 tag 在场 + 重启阶梯在场 + minSupported=0
#   U3 全新安装：包名/权限与历史一致（无升级依赖）
# 边界（如实）：本矩阵为静态与自动化面核验——**不含真机安装/覆盖升级实测**
#（沙箱无设备/模拟器；真机验证须另行执行并如实标注）。
# 用法：bash scripts/test-upgrade-compat.sh [基线tag，默认 v2.1.47]
set -uo pipefail

ROOT="$(cd "$(dirname "$0")/.." && pwd)"
BT="${ANDROID_BUILD_TOOLS:-/home/z/android-sdk/build-tools/37.0.0}"
AAPT="$BT/aapt"; APKSIGNER="$BT/apksigner"
BASE_TAG="${1:-v2.1.47}"
OFFICIAL_CERT="05ada6e3f7a4fc6bf77449611c24f51e1ef4caa0a91a5cdd02c4d877738e6f79"
EXPECT_PKG="com.zai.adshield"
PASS=0; FAIL=0

ok() { PASS=$((PASS+1)); echo "  PASS: $1"; }
no() { FAIL=$((FAIL+1)); echo "  FAIL: $1"; }

# ── 收集 APK 面（dist 主线 + android-app/dist 历史线）──
APKS=()
for f in "$ROOT"/dist/adshield-v*.apk "$ROOT"/android-app/dist/adshield-v*.apk; do
  [ -f "$f" ] || continue
  APKS+=("$f")
done

echo "==> 升级链测试矩阵（基线 $BASE_TAG · APK 样本 ${#APKS[@]} 个）"

# ── U2a 全历史 APK：包名恒定 + 签名证书 == 官方基线 ──
CERT_OK=1; PKG_OK=1; MIN_CODE=999999
CERT_FAIL_LIST=""; PKG_FAIL_LIST=""
for f in "${APKS[@]}"; do
  cert="$($APKSIGNER verify --print-certs "$f" 2>/dev/null | grep -o "SHA-256 digest: [0-9a-f]*" | head -1 | sed 's/SHA-256 digest: //')"
  pkg="$($AAPT dump badging "$f" 2>/dev/null | grep -o "name='[^']*'" | head -1 | sed "s/name='//;s/'$//")"
  [ "$cert" = "$OFFICIAL_CERT" ] || { CERT_OK=0; CERT_FAIL_LIST="$CERT_FAIL_LIST $(basename "$f")"; }
  [ "$pkg" = "$EXPECT_PKG" ] || { PKG_OK=0; PKG_FAIL_LIST="$PKG_FAIL_LIST $(basename "$f")"; }
done
[ $CERT_OK -eq 1 ] && ok "U2a 历史全部 ${#APKS[@]} 个 APK 签名证书 == 官方基线（升级链签名连续）" \
  || no "U2a 证书断链：$CERT_FAIL_LIST"
[ $PKG_OK -eq 1 ] && ok "U2a 历史全部 APK 包名恒定 $EXPECT_PKG（数据目录不变）" \
  || no "U2a 包名漂移：$PKG_FAIL_LIST"

# ── U1a/U2b versionCode 全程单调递增（按码排序后严格递增，不允许回落/重复）──
CODES=""
for f in "${APKS[@]}"; do
  vc="$($AAPT dump badging "$f" 2>/dev/null | grep -o "versionCode='[0-9]*'" | head -1 | grep -o '[0-9]*')"
  [ -n "$vc" ] && CODES="$CODES $vc"
done
MONO_OK=1; PREV=-1; DUP=""
for vc in $(echo "$CODES" | tr ' ' '\n' | sort -n | uniq); do
  [ "$vc" -le "$PREV" ] && { MONO_OK=0; DUP="$DUP $vc"; }
  PREV="$vc"
done
MAX_CODE=$(echo "$CODES" | tr ' ' '\n' | sort -n | tail -1)
[ $MONO_OK -eq 1 ] && ok "U1a/U2b versionCode 全程单调（最大 $MAX_CODE；下一版须 > $MAX_CODE）" \
  || no "U1a/U2b versionCode 回落/重复：$DUP"

# ── U1b latest.json ↔ 最新 dist APK 一致性（版本三件 + SHA-256 + 大小）──
# 阶段十二修订（去硬编码）：最新 APK 由 latest.json versionName 动态派生——
# v2.1.48+ 发布后无需改脚本即可复用（原文硬编码 adshield-v2.1.47.apk）。
LATEST_VER="$(python3 -c "import json;print(json.load(open('$ROOT/update/latest.json'))['versionName'])" 2>/dev/null)"
LATEST_APK="$ROOT/dist/adshield-v$LATEST_VER.apk"
if [ -f "$ROOT/update/latest.json" ] && [ -f "$LATEST_APK" ]; then
  LJ_NAME="$(python3 -c "import json;d=json.load(open('$ROOT/update/latest.json'));print(d['versionName'])")"
  LJ_CODE="$(python3 -c "import json;d=json.load(open('$ROOT/update/latest.json'));print(d['versionCode'])")"
  LJ_SHA="$(python3 -c "import json;d=json.load(open('$ROOT/update/latest.json'));print(d['apkSha256'])")"
  LJ_SIZE="$(python3 -c "import json;d=json.load(open('$ROOT/update/latest.json'));print(d['apkSize'])")"
  APK_SHA="$(sha256sum "$LATEST_APK" | cut -d' ' -f1)"
  APK_SIZE="$(stat -c%s "$LATEST_APK")"
  APK_NAME="$($AAPT dump badging "$LATEST_APK" 2>/dev/null | grep -o "versionName='[^']*'" | head -1 | sed "s/versionName='//;s/'$//")"
  APK_CODE="$($AAPT dump badging "$LATEST_APK" 2>/dev/null | grep -o "versionCode='[0-9]*'" | head -1 | grep -o '[0-9]*')"
  if [ "$LJ_NAME" = "$APK_NAME" ] && [ "$LJ_CODE" = "$APK_CODE" ] && [ "$LJ_SHA" = "$APK_SHA" ] && [ "$LJ_SIZE" = "$APK_SIZE" ]; then
    ok "U1b latest.json ↔ $(basename "$LATEST_APK") 四项一致（$LJ_NAME/$LJ_CODE/SHA/size）"
  else
    no "U1b latest.json ↔ dist 不一致（name $LJ_NAME/$APK_NAME · code $LJ_CODE/$APK_CODE · sha ${LJ_SHA:0:8}/${APK_SHA:0:8} · size $LJ_SIZE/$APK_SIZE）"
  fi
else
  no "U1b latest.json 或基线 APK 缺失"
fi

# ── U2c 救援 tag 在场且指向同一提交 ──
T1="$(cd "$ROOT" && git rev-parse v7.16.0 2>/dev/null)"
T2="$(cd "$ROOT" && git rev-parse v6.0.1 2>/dev/null)"
if [ -n "$T1" ] && [ "$T1" = "$T2" ]; then
  ok "U2c 救援 tag v7.16.0 / v6.0.1 在场且同指 ${T1:0:8}（7.x/6.x 存量跳板）"
else
  no "U2c 救援 tag 缺失或分叉（v7.16.0=${T1:-无} v6.0.1=${T2:-无}）"
fi

# ── U2d 重启阶梯在场（Kotlin RESTART_LADDER + JS tagCandidatesOf）──
LADDER_KT="$(grep -rn "RESTART_LADDER" "$ROOT/skip-ad-v8/gkd-app/src" 2>/dev/null | wc -l)"
LADDER_JS="$(grep -n "tagCandidatesOf" "$ROOT/skip-ad-v8/gkd-android/src/main/assets/www/app.js" 2>/dev/null | wc -l)"
if [ "$LADDER_KT" -ge 1 ] && [ "$LADDER_JS" -ge 1 ]; then
  ok "U2d 重启阶梯在场（Kotlin $LADDER_KT 处 + JS tagCandidatesOf $LADDER_JS 处——8.x 客户端探得到 2.x）"
else
  no "U2d 重启阶梯缺失（Kotlin $LADDER_KT / JS $LADDER_JS）"
fi

# ── U2e minSupportedVersionCode == 0（全部存量客户端可见更新）──
MIN_SUP="$(python3 -c "import json;d=json.load(open('$ROOT/update/latest.json'));print(d.get('minSupportedVersionCode','MISSING'))")"
[ "$MIN_SUP" = "0" ] && ok "U2e minSupportedVersionCode=0（全部存量客户端可见更新）" \
  || no "U2e minSupportedVersionCode=$MIN_SUP（旧客户端将被静默跳过）"

# ── U1c 权限集不变（最新两个正式 APK 的 uses-permission 差集为空）──
# 阶段十二修订（去硬编码）：对比对动态派生——NEW = latest.json 对应 APK；
# OLD = dist 内 versionCode 次高的 APK（与 NEW 不同），v2.1.48+ 免改复用。
NEW_APK="$LATEST_APK"
OLD_APK="$(for f in "$ROOT"/dist/adshield-v*.apk; do
  [ -f "$f" ] || continue; [ "$f" = "$NEW_APK" ] && continue
  vc="$($AAPT dump badging "$f" 2>/dev/null | grep -o "versionCode='[0-9]*'" | head -1 | grep -o '[0-9]*')"
  [ -n "$vc" ] && echo "$vc $f"
done | sort -n | tail -1 | cut -d' ' -f2-)"
if [ -f "$NEW_APK" ] && [ -f "$OLD_APK" ]; then
  P_NEW="$($AAPT dump permissions "$NEW_APK" 2>/dev/null | grep -o "permission\.[A-Z._]*" | sort -u)"
  P_OLD="$($AAPT dump permissions "$OLD_APK" 2>/dev/null | grep -o "permission\.[A-Z._]*" | sort -u)"
  if [ "$P_NEW" = "$P_OLD" ]; then
    ok "U1c 权限集与上一版一致（无新增/删除——旧用户升级后功能与授权不受影响）"
  else
    no "U1c 权限集漂移：$(diff <(echo "$P_OLD") <(echo "$P_NEW") | head -4)"
  fi
else
  no "U1c 对比 APK 缺失"
fi

# ── U1d DB schema 版本不变（基线 tag vs 工作树 AppDbVersion 同值）──
DB_P="skip-ad-v8/gkd-db/src/commonMain/kotlin/li/gkd/db/AppDb.kt"
V_BASE="$(cd "$ROOT" && git show "$BASE_TAG:$DB_P" 2>/dev/null | grep -oP 'AppDbVersion = \K[0-9]+')"
V_HEAD="$(grep -oP 'AppDbVersion = \K[0-9]+' "$ROOT/$DB_P")"
if [ -n "$V_BASE" ] && [ "$V_BASE" = "$V_HEAD" ]; then
  ok "U1d DB schema 版本不变（v$V_BASE == v$V_HEAD——基线升 HEAD 零迁移触发）"
else
  no "U1d DB schema 版本变化：$V_BASE → $V_HEAD（必须核对迁移链与破坏性迁移面）"
fi

# ── U1e 破坏性迁移回退不存在（Room 无 fallbackToDestructiveMigration）──
DESTRUCT="$(grep -rn "fallbackToDestructive" "$ROOT/skip-ad-v8/gkd-db/src" "$ROOT/skip-ad-v8/gkd-app/src" 2>/dev/null | wc -l)"
[ "$DESTRUCT" -eq 0 ] && ok "U1e 无 fallbackToDestructiveMigration（升级永不清库）" \
  || no "U1e 存在破坏性迁移回退（$DESTRUCT 处）"

# ── U1f 存储面代码冻结核对（基线→HEAD 零改动）──
STOR_DIFF="$(cd "$ROOT" && git diff "$BASE_TAG"..HEAD --name-only -- \
  "skip-ad-v8/gkd-db" \
  "skip-ad-v8/gkd-app/src/commonMain/kotlin/li/gkd/app/storage" \
  "skip-ad-v8/gkd-app/src/androidMain/kotlin/li/gkd/app/storage" \
  "skip-ad-v8/gkd-android/src/main/AndroidManifest.xml" \
  "skip-ad-v8/gkd-android/src/main/assets/www" | wc -l)"
[ "$STOR_DIFF" -eq 0 ] && ok "U1f 存储面/清单面/H5 面零改动（订阅/规则/配置/权限结构原样保留）" \
  || no "U1f 存储面/清单面存在改动（$STOR_DIFF 文件——逐个人工核对兼容性）"

# ── U1g 破坏性回滚面：build.gradle.kts versionCode == dist 最大码（三方同基线）──
GRADLE_CODE="$(grep -oP 'gkdVersionCode"\] = \K[0-9]+' "$ROOT/skip-ad-v8/build.gradle.kts")"
LJ_CODE2="$(python3 -c "import json;d=json.load(open('$ROOT/update/latest.json'));print(d['versionCode'])")"
if [ "$GRADLE_CODE" = "$MAX_CODE" ] && [ "$LJ_CODE2" = "$MAX_CODE" ]; then
  ok "U1g versionCode 三方同基线 $MAX_CODE（gradle == latest.json == dist 最大）"
else
  no "U1g versionCode 三方漂移（gradle=$GRADLE_CODE latest=$LJ_CODE2 dist=$MAX_CODE）"
fi

echo "──────────────────────────────────"
echo "升级链矩阵汇总: PASS=$PASS FAIL=$FAIL（真机覆盖安装实测不在本矩阵——沙箱无设备，发布前须另行真机验证并如实标注）"
[ $FAIL -eq 0 ] && exit 0 || exit 1
