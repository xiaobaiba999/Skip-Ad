#!/bin/sh
# ─────────────────────────────────────────────────────────────
# 密钥泄露扫描硬门（v7.9.4 新增 → 阶段九 v3 整改）
# ─────────────────────────────────────────────────────────────
# 目的：任何令牌/私钥/签名材料/口令再次进入被 git 跟踪的文件时，
#       在测试与构建两道闸口直接拒绝（退出非零）。
#
# v3.1（阶段十强化）在 v3 基础上修复四个新缺口：
#   ⑥ 文件粒度基线的同文件盲区——基线第 4 字段 = 值指纹（SHA-256 前 8 位），
#      同文件新增第二个秘密或篡改已有秘密值 → 硬失败（--add-fingerprints
#      只为既有条目补指纹，绝不新增豁免）；
#   ⑦ 二进制后缀伪装（.apk 后缀纯文本秘密）→ 以 \x00 判定真二进制，纯文本照扫；
#   ⑧ 历史扫描范围——--history all 全引用 pickaxe（git log --all -G），
#      覆盖本地分支/Tag/已删除文件历史（3784 提交实测 9s）；
#   ⑨ 浅克隆环境显式警告（.git/shallow 检测）。
# 用法: ./scripts/secret-scan.sh                    # 当前树（硬闸，接 run-tests.sh / build.sh）
#       ./scripts/secret-scan.sh --history 30      # HEAD 线性最近 30 提交
#       ./scripts/secret-scan.sh --history all    # 全引用（分支+Tag+删除文件）
#       ./scripts/secret-scan.sh --repo <path>    # 自测用临时仓库
# 基线机制：scripts/secret-scan-baseline.txt 登记已知暴露（R2 等所有者
#   知情的在案暴露）→ 扫描输出 WARN 持续可见不阻断；基线外任何新命中 →
#   硬失败。基线收窄到文件粒度，禁止宽泛排除规则替代登记。
# 内核：scripts/secret_scan.py（凭据纪律：输出永不包含真实凭据值——
#   只含检查族 ID + 文件路径 + 提交哈希 + 值单向指纹）。
# 退出码：0 = 干净或仅基线 WARN；1 = 新命中/历史命中/指纹外新值；2 = 用法错误。
set -e
DIR="$(cd "$(dirname "$0")" && pwd)"
exec python3 "$DIR/secret_scan.py" "$@"
