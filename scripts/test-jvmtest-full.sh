#!/usr/bin/env bash
# test-jvmtest-full.sh — v8 线全量 jvmTest 分批串行跑器（§四十三.3 纪律固化）
# ══════════════════════════════════════════════════════════════════════════
# 纪律依据（CLAUDE.md §四十三.3 · 用户永久记录指令 2026-12-08）：
#   4GB 内存容器里全量单进程 JVM 测试曾与常驻进程争内存被系统击杀——
#   类分批、每批独立 gradle 调用、挂批只重跑该批。
# 工程事实（阶段十一实测踩坑，永久记录）：
#   Gradle 测试任务每批重跑时会【清空并重写】test-results 目录——上一批
#   XML 不会保留。因此必须「每批执行后立即收割 XML 到侧目录」再跨批聚合，
#   否则只剩最后一批的结果（本坑曾导致聚合仅见 8 类/26 用例的假账）。
# 已知环境性 flaky 基线（§五十五.5）：MatchNodeReaderTest 并发时序 +
# ApplicationIntegrationTest 导入——2 核沙箱负载敏感，分批串行下多数通过；
# 失败时按 §三十六.3 归因（干净基线树复现 = 环境性，如实记录放行）。
# 用法：bash scripts/test-jvmtest-full.sh   （在仓库根执行）
set -uo pipefail
ROOT="$(cd "$(dirname "$0")/.." && pwd)"
cd "$ROOT/skip-ad-v8"
HARVEST="${TMPDIR:-/tmp}/jvmtest-full-xml.$$"
mkdir -p "$HARVEST"

declare -a BATCHES=(
  "li.gkd.app.subscription.*"
  "li.gkd.app.upload.*"
  "li.gkd.app.rule.*"
  "li.gkd.app.record.*"
  "li.gkd.app.network.*"
  "li.gkd.app.network.inspection.*"
  "li.gkd.app.storage.*"
  "li.gkd.app.backup.*"
  "li.gkd.app.logging.*"
  "li.gkd.app.matching.*"
  "li.gkd.app.snapshot.*"
  "li.gkd.app.ui.*"
  "li.gkd.app.time.*|li.gkd.app.state.*|li.gkd.app.settings.*|li.gkd.app.font.*|li.gkd.app.development.*|li.gkd.app.app.*"
  "li.gkd.app.ApplicationIntegrationTest|li.gkd.app.PrivilegeRestrictionTest|li.gkd.app.SimulatorPersistenceTest|li.gkd.app.DesktopServiceSimulationTest|li.gkd.app.DesktopAppCatalogTest|li.gkd.app.DesktopSimulatorStorageTest|li.gkd.app.SimulatorStoreTest|li.gkd.app.ImageCacheTest"
)

i=0
for batch in "${BATCHES[@]}"; do
  i=$((i+1))
  args=()
  IFS='|' read -ra parts <<< "$batch"
  for p in "${parts[@]}"; do
    [ -n "$p" ] && args+=(--tests "$p")
  done
  echo "── 批 $i/${#BATCHES[@]}: ${batch:0:58}"
  ./gradlew :gkd-app:jvmTest "${args[@]}" --console=plain \
      "-Dorg.gradle.jvmargs=-Xmx1000m -XX:MaxMetaspaceSize=450m" 2>&1 \
      | grep -E "BUILD (SUCCESSFUL|FAILED)|tests completed" | head -2
  mkdir -p "$HARVEST/$i"
  cp gkd-app/build/test-results/jvmTest/TEST-*.xml "$HARVEST/$i/" 2>/dev/null || true
done

echo "════════════════════════════════"
python3 - "$HARVEST" <<'EOF'
import glob, sys
import xml.etree.ElementTree as ET
classes = tests = failures = errors = skipped = 0
failed_names = []
for f in glob.glob(sys.argv[1] + "/*/TEST-*.xml"):
    try:
        root = ET.parse(f).getroot()
    except Exception:
        continue
    classes += 1
    tests += int(root.get("tests", 0))
    failures += int(root.get("failures", 0))
    errors += int(root.get("errors", 0))
    skipped += int(root.get("skipped", 0))
    for tc in root.iter("testcase"):
        for bad in ("failure", "error"):
            for _x in tc.iter(bad):
                failed_names.append(f"{tc.get('classname','?')}.{tc.get('name','?')} [{bad}]")
print(f"XML 聚合（{len(glob.glob(sys.argv[1] + '/*/'))} 批收割合计）: 类 {classes} · 测试 {tests} · 失败 {failures} · 错误 {errors} · 跳过 {skipped}")
for n in sorted(set(failed_names)):
    print("  FAIL:", n)
EOF
rm -rf "$HARVEST"
