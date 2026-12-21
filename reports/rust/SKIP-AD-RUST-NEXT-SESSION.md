# Skip-Ad Rust 研究·新会话快速上手卡（SKIP-AD-RUST-NEXT-SESSION.md）

> 生成：2026-12-18（同日完成第二轮质量审查修订）· 用途：让新账号/新会话在几分钟内接手。细节见 `SKIP-AD-RUST-ACCOUNT-HANDOFF.md`（交接档案）与 `SKIP-AD-RUST-LONG-TERM-ROADMAP.md`（主路线图），两者与本卡同在 `reports/rust/`。

## 1. 项目要做什么

Skip-Ad（开屏卫士，`com.zai.adshield`）是 Android 广告自动跳过应用（AccessibilityService + GKD 选择器规则）。当前研究任务：**Rust 长期技术路线——从局部 PoC 到评估全 Rust 重构的可行性研究**。纯只读研究，不实施迁移。

## 2. 已经研究到哪里

- 五份文档已在 `reports/rust/`：两轮旧审计/全项目研究 + 本轮三份（路线图 / 交接档案 / 本卡）。
- 环境已实测：2 核 / 3.9GiB / Swap 0 / 盘 7.4G 可用；JDK 21 仅 JRE；**无 Gradle/SDK/NDK/Rust**。
- Git 已实测：main @ `44558538`，领先 origin/main 3 提交，最高 tag `v2.1.45`，无 v2.1.46（相关历史提交 `321a83f6` 等不存在 → 历史报告标 `UNVERIFIED_HISTORICAL`）。
- 发布线已判定：`skip-ad-v8`（Kotlin）是唯一发布线；`android-app` 是 v7 冻结遗产（只提供 keystore 与升级兼容）。
- 模块矩阵已建：唯一 P0 候选 = `gkd-selector` 匹配内核 + 扁平快照；禁止迁移清单（节点 I/O、事件分发、动作执行、Compose UI、更新链、签名/权限）已定。
- 阶段门槛已修订（二轮）：阶段 0 拆为 0A（host 可选，HOST_ONLY）/0B（真机决策级）；**1a host PoC 不依赖真机**；1b 进入 = 0B+1a 双通过。

## 3. 当前结论是什么

1. **当前默认 A 方案**（Rust 核心 + Kotlin 平台层），**非永久上限**：中期经阶段 2~4 扩大 Rust Core、减少 Kotlin 业务码；远期研究 B（极薄适配层）、长期探索 C（全 Rust 重构，须过五重验证）——B/C 当前不推荐实施但**每年重评生态，不提前永久放弃**。
2. **Binder 是否主瓶颈是 `HYPOTHESIS` 不是结论**——只有调用次数硬计数，无真机耗时测量；阶段 0B 必须先测（工具：仓库内 `AndroidMatchBenchmark` + `docs/matching-engine-debugging.md`）。
3. 六阶段：0A host 基线（可选）+0B 真机基线（决策级）→ 1a host PoC（免真机、证伪定位）→ 1b 单 ABI → 2 核心计算 → 3 业务逻辑 → 4 核心架构 → 5 A/B/C 年度重评。
4. 硬门槛：结果一致性 100%；完整调用链 p95 ≥30%；内存 ≤+20%；不过即保留 Kotlin，禁止强行替换。
5. fast-anything（v3.1.0，已移除 Android profile）与 rust-anything（v6.1.0，Kotlin 仅 Tested）都只能借鉴方法，不能分析真机热路径。
6. host（0A/1a）数据一律标 **HOST_ONLY**：只证明功能等价与同输入相对性能，禁止外推为 Android 收益。

## 4. 下一步应该做什么

1. 跑交接档案 §20 引导命令核验环境（沙箱可能已重置，以新实测为准）。
2. 问用户两件事：① **是否批准安装 rustup**（批准即可启动阶段 1a host PoC——**无需真机**；估算磁盘 2~3.5GB）？② **有无真机**（启动阶段 0B 与后续 1b）？
3. 批准 rustup → 做 1a：独立 crate + 扁平快照，复用 `SimulatedNodeAdapter` 作 Kotlin 对照；产出功能等价 + 同输入相对性能（标 HOST_ONLY）。
4. 有真机 → 按 `docs/matching-engine-debugging.md` 采 0B 基线（`reports/perf/baseline-*.md`）；无真机 → 写 0B 采集协议文档等待资源。**0B+1a 双通过才能进 1b**（Android 集成另需 NDK 批准）。

## 5. 哪些事情禁止擅自执行

- 不修改源码/配置/订阅规则/签名/Token/发布流程/CI。
- 不安装 Rust/Cargo/NDK/SDK（须用户批准）。
- 不执行构建/测试/清缓存等改变环境的操作。
- 不执行 git reset/checkout/clean/rebase/merge/commit/push/pull；永不 force push、永不移动已发布 tag。
- 不清理工作区未提交修改（2,700 M + 13 D，只记录）。
- 不覆盖既有报告（写入前查目标文件不存在）。
- 不把估算/假设写成实测；历史报告一律 `UNVERIFIED_HISTORICAL` 待核。
- 不输出密钥口令/Token；不为 Rust 破坏 v7→v8 升级链与旧用户兼容。
