#!/bin/sh
# ─────────────────────────────────────────────────────────────
# 密钥泄露扫描硬门（v7.9.4 新增 → 阶段九 v3 整改）
# ─────────────────────────────────────────────────────────────
# 目的：任何令牌/私钥/签名材料/口令再次进入被 git 跟踪的文件时，
#       在测试与构建两道闸口直接拒绝（退出非零）。
# 用法: ./scripts/secret-scan.sh                 # 当前树（硬闸，接 run-tests.sh / build.sh）
#       ./scripts/secret-scan.sh --history 30   # 历史提交审计（默认 30 个）
#       ./scripts/secret-scan.sh --repo <path>  # 自测用临时仓库
#
# v3（阶段九）整改要点——修复阶段八 P0 审计实证的五个缺陷：
#   ① keystore 目录不再被排除（KS 检查族正面覆盖全部 keystore 材料）；
#   ② 新增口令变量全形态扫描（-P*_PASSWORD= / storePassword="literal" /
#      ks-pass pass: / KS_PASS= / 中文「密码|口令」+字面量）；
#   ③ 新增 XOR 混淆凭据结构检测（高熵字面量 + 同文件 XOR 解码器）；
#   ④ 新增 --history 历史提交扫描能力；
#   ②号红线（v7 credentials.ts）保留但 v8 树不再误探。
# 基线机制：scripts/secret-scan-baseline.txt 登记已知暴露（R2 等所有者
#   知情的在案暴露）→ 扫描输出 WARN 持续可见不阻断；基线外任何新命中 →
#   硬失败。基线收窄到文件粒度，禁止宽泛排除规则替代登记。
# 内核：scripts/secret_scan.py（凭据纪律：输出永不包含真实凭据值）。
# 退出码：0 = 干净或仅基线 WARN；1 = 新命中/历史命中；2 = 用法错误。
set -e
DIR="$(cd "$(dirname "$0")" && pwd)"
exec python3 "$DIR/secret_scan.py" "$@"
