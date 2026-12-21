# Skip-Ad Rust 研究跨账号交接档案（SKIP-AD-RUST-ACCOUNT-HANDOFF）

> 生成日期：2026-12-18（Asia/Shanghai）
> 用途：供另一个 ChatGPT/Z.ai 账号（或任何接手者）脱离原聊天记录独立续接 Skip-Ad 的 Rust 长期技术路线研究。
> 证据标签：`VERIFIED`（当前环境直接检查）/ `CODE_EVIDENCE`（源码支持，未运行验证）/ `ESTIMATED`（估算）/ `HYPOTHESIS`（待验证假设）/ `NOT_MEASURED`（无测量数据）/ `BLOCKED`（环境或权限受限）/ `UNVERIFIED_HISTORICAL`（历史报告声称，当前环境无法证实或证伪）。
> 修订：2026-12-18 第二轮文档质量审查（五项修复：JNI 两方法上限 / 0A-0B 拆分与 1a 免真机 / 超时·内存·Panic 边界 / A-B-C 演进框架 / “减少拷贝”口径）。本文档与路线图、上手卡同步修订。

---

## 1. 项目简介

Skip-Ad（开屏卫士 / adshield）是一个 Android 开屏/弹窗/信息流广告自动跳过应用：通过 AccessibilityService 监听无障碍事件，在节点树中匹配 GKD 风格订阅规则，定位"跳过/关闭"控件并自动点击。项目同时含 Web 规则台、发布脚本体系和多通道更新链。仓库 `github.com/xiaobaiba999/Skip-Ad`（以当前 `git remote -v` 实测为准）。项目为 GPL-3.0-only（`skip-ad-v8/LICENSE`）。

## 2. 当前仓库结构（VERIFIED，2026-12-18 实测）

```text
/home/z/my-project/Skip-Ad/
├─ skip-ad-v8/          # 当前发布线：Kotlin 2.4.21 + Gradle 9.8.2 + Compose + GKD 分叉
│  ├─ gkd-app/          # 主逻辑（957 个 .kt；ui 4.3万行 / matching 1.9万行 / subscription 1.3万行）
│  ├─ gkd-selector/     # 选择器引擎（56 个 .kt 约 4,473 行，KMP: JVM+JS，NodeAdapter 平台抽象）
│  ├─ gkd-db/           # Room 存储（31 个 .kt）
│  ├─ gkd-android/      # APK 壳：applicationId/ABI/签名铁闸/jniLibs 打包配置
│  ├─ gkd-hidden-api/ gkd-aidl/ gkd-a11y-fixture/
│  └─ buildSrc/         # 9 个 Kotlin 构建插件
├─ android-app/         # v7 Java 旧线（31 类 1.8万行，不参与构建；提供官方 keystore）
├─ scripts/             # 发布/运维：41 Python + 171 Node + 16 Shell（含 release-build.sh 唯一发布入口）
├─ src/ prisma/ db/     # Web 规则台（Next.js 16.1.1 + Prisma）
├─ docs/ reports/       # 文档与研究报告（reports/rust/ 为 Rust 研究专区）
├─ dist/                # 发布 APK 归档（最新 adshield-v2.1.45.apk）
└─ .github/workflows/   # 3 个 CI（issue-gardener / jsdelivr-purge / update-manifest）
```

仓库内**无任何 Rust 代码**（`.rs`/`Cargo.toml` 为零）。

## 3. 当前实际技术栈（VERIFIED）

| 层 | 技术 |
|---|---|
| Android 主线 | Kotlin 2.4.21、Gradle 9.8.2、AGP 9.5.0、Compose、Ktor 3.6.1、Room 3.0.3、kotlinx-coroutines/serialization；minSdk 26 / compileSdk=targetSdk 37；ABI arm64-v8a + x86_64；`useLegacyPackaging=true` |
| Android 旧线 | Java 8 + aapt2/javac(或 ECJ)/d8/apksigner，零依赖 |
| 构建/发布 | `scripts/release-build.sh` 四闸（干净树/精确tag/官方签名/产物三验证） |
| 其他 | Next.js 16.1.1、Python 3、Bun/Node、GitHub Actions |

## 4. v7 与 v8 的关系（VERIFIED）

- v7（`android-app`，7.15.14/versionCode 86400）**不参与当前构建**（`skip-ad-v8/settings.gradle.kts` 未 include）。
- 但 v7 承载两件事，**绝不能动**：①官方签名 keystore 位于 `android-app/keystore/adshield.keystore`（v8 发布仍引用）；②v7→v8 覆盖升级兼容：同包名 `com.zai.adshield`、同签名、versionCode 单调（86400<97700）。
- v7 代码应视为**冻结遗产**：迁移它无运行时收益，只会给存量 v7 用户增加风险。

## 5. 当前发布状态及证据等级（VERIFIED）

- 当前发布线 = `skip-ad-v8`，versionName 2.1.45 / versionCode 97700，产物 `dist/adshield-v2.1.45.apk`（4,314,873 字节）。
- 证书公网指纹 SHA-256 `05ada6e3f7a4fc6bf77449611c24f51e1ef4caa0a91a5cdd02c4d877738e6f79`（历史全部正式版一致；**密钥口令属敏感信息，任何文档不得输出**）。
- **v2.1.46 状态：`UNVERIFIED_HISTORICAL`**。历史上一份发布报告（现仅存于 `/home/z/my-project/download/v2.1.46-final-release-report.md` 与 `release-evidence-v2146.md`）声称已完成 v2.1.46 发布（提交 `321a83f6`、tag、APK、远程 `xiaobaisha999/Skip-Ad`、SDK `/home/z/android-sdk`）；**这些提交/tag/APK/目录在当前环境全部不存在，remote 实测为 `xiaobaiba999`**。无法证实也无法证伪（禁止 fetch），一律不得当作当前状态引用。

## 6. 当前 Git 状态（VERIFIED，2026-12-18 实测）

| 项 | 值 |
|---|---|
| 分支/HEAD | `main` @ `445585383b75e9cf87240ea58760315de6be7fe2` |
| origin/main | `9344131154e35a9a9642066cefe42d19889efc10`，本地领先 3 提交（`518696a1`/`43bd62a2`/`44558538`） |
| 工作区 | **不干净**：2,700 M（100644→100755 模式位变化为主，集中在 `.agents/skills/`）+ 13 D（v8 upload 相关）+ 1 ??（`reports/rust/`）——**均为预先存在，历次研究只读未清理** |
| tag | 最高 `v2.1.45`；无 `v2.1.46` |
| reflog | clone + 4 次 commit，无 reset/checkout/rebase |

## 7. Rust 研究历史（三份既有报告 + 本轮三份新报告）

| 报告（均在 `reports/rust/`） | 时间 | 结论要点 |
|---|---|---|
| `rust-feasibility-audit.md` | 2026-12-18 | 专项审计：环境实测、热点清单、fast/rust-anything 评估、host PoC 设计、三档编译方案、判定"现在不引入，先做 Kotlin 优化与基线" |
| `RUST-WHOLE-PROJECT-OPTIMIZATION-ROADMAP.md` | 2026-12-18 | 全项目研究：模块地图、瓶颈证据分级（A/B/C）、P0-P3 排序、混合架构、六阶段路线雏形、Git 冲突裁决 |
| `SKIP-AD-RUST-LONG-TERM-ROADMAP.md` | 2026-12-18（本轮，二轮审查修订） | 六阶段长期路线（0A/0B 拆分、1a 免真机）、模块矩阵、统一 Rust Core 架构（**两方法上限：冻结探针 + nativeDispatch**）、A/B/C 演进终裁与 C 立项五重验证 |
| `SKIP-AD-RUST-ACCOUNT-HANDOFF.md` | 2026-12-18（本轮，二轮审查修订） | 本档案 |
| `SKIP-AD-RUST-NEXT-SESSION.md` | 2026-12-18（本轮，二轮审查修订） | 新会话快速上手 |

外部副本同步于 `/home/z/my-project/download/`。

## 8. 已完成的研究

1. 环境与资源实测（两轮，`VERIFIED`）：2 核 / 3.9GiB / cgroup 4GiB / **Swap 0** / 盘 7.4G 可用；JDK 21 仅 JRE（无 javac）；**无 Gradle/SDK/NDK/Rust/clang/adb**。
2. 发布线判定（`VERIFIED`）：v8 Kotlin 为发布主线，v7 为冻结遗产。
3. 全项目模块地图（`VERIFIED` 结构 + `CODE_EVIDENCE` 行为）：见路线图 §2 矩阵。
4. 热路径定位（`CODE_EVIDENCE`）：`A11yService.onAccessibilityEvent:102` → `AndroidMatchHost.onA11yEvent:234`（准入/合并/地板）→ `queryAction:1130+` → `A11yQueryContext`（节点 Binder 读 + LRU，TTL 1s/2s）→ `RuleQuery.queryRules:26` → `gkd-selector` 匹配 → `ActionPerformer` 执行。
5. 参考项目调研（`VERIFIED` 官方文档）：**fast-anything v3.1.0**（15 语言 profile；replay 仅 Python/JS/TS；**v3.x 已移除 `scan --android`**；Kotlin 只能 `--whole`）；**rust-anything v6.1.0**（Kotlin=Tested、无真实项目运行、需 kotlinc/NDK、一台电视 279/291、Linux 沙箱路径未跑通）。结论：两者都不能分析 Android 真机热路径，只借鉴方法（批处理外层循环、record/replay/gate、enable/disable）。
6. Git 历史冲突裁决（`VERIFIED`）：v2.1.46 报告与当前仓库不可复现 → `UNVERIFIED_HISTORICAL`。
7. 架构与路线设计：六阶段路线（二轮修订：0A/0B 拆分、1a 免真机）、统一 Rust Core（**两方法上限：冻结探针 + nativeDispatch**、IDL 生成、快照批处理、合作式超时 + 输入上限、panic=unwind 边界、熔断回退）、A/B/C 演进终裁。
8. 第二轮文档质量审查（2026-12-18）：修复 JNI 入口自相矛盾、阶段 0/1 依赖冲突（1a 不再要求真机）、超时/内存/拷贝表述（合作式超时、DirectByteBuffer≠零拷贝、受控状态口径）、A/B/C 改为演进框架（A=当前默认而非永久上限）、新增 HOST_ONLY 证据纪律与 R18 风险。

## 9. 尚未完成的研究（全部 `NOT_MEASURED` 或 `BLOCKED`）

| 项 | 状态 | 缺什么 |
|---|---|---|
| 真机性能基线（阶段 0B，决策级；Binder 事务数/耗时、节点读取计数与 ns、匹配 CPU 占比、GC、电量、p50/p95/p99） | `NOT_MEASURED` | 真机 + `AndroidMatchBenchmark`（工具已在仓库：`development/matching/AndroidMatchBenchmark.kt` + `docs/matching-engine-debugging.md` 协议）；另有 0A host 基线可选——当前沙箱无 Gradle/javac `BLOCKED`，语料设计可先行 |
| Rust host PoC（阶段 1a，**不依赖真机**，批准 rustup 即可启动） | `BLOCKED` | 用户批准安装 rustup（估算磁盘 2~3.5GB、内存峰值 0.8~1.5GB、`-j1`）；产出仅功能等价 + 同输入相对性能（HOST_ONLY） |
| Android JNI/NDK PoC（阶段 1b；进入 = 0B 基线在场 + 1a 全通过） | `BLOCKED` | NDK/SDK + 真机 |
| 16KB 页对齐实测 | `BLOCKED` | NDK + Android 15+ 设备；注意 `useLegacyPackaging=true` 冲突点 |
| R8 release 构建下 JNI keep 规则验证 | `BLOCKED` | 完整构建环境 |
| 全 Rust 化（C 方案）生态年度重评 | 远期 | android-activity/AccessKit/Dioxus/Slint 成熟度跟踪 |

## 10. 已确认的技术决策（均有报告依据）

1. **当前不为性能引入 Rust 做整体迁移**；唯一 P0 候选是 `gkd-selector` 匹配内核 + 扁平快照的 host PoC，且目标定位为"证伪"。
2. **禁止迁移清单**：`AccessibilityNodeInfo` 读取/遍历、事件分发、服务生命周期、动作执行（ActionPerformer）、Compose UI、更新下载链、签名/Token/权限/特权模块。
3. **JNI 纪律（二轮修订）**：JNI 方法数量上限 2——冻结探针 `nativeAbiVersion()` + 统一数据入口 `nativeDispatch(moduleId,opId,version,input,output)`；自检与 handle 建删经 `MODULE_META` 走分发；每扫描 ≤2 次跨语言调用；禁止逐节点 JNI；新增模块只扩 IDL 零新增 JNI 方法。
4. **回退是一等公民**：加载失败/ABI 不匹配/结果不一致/超时/性能退化 → 自动回退 Kotlin；Kotlin 实现保留 ≥2 个大版本；Rust 开关默认全关。
5. **验收门槛**：结果一致性 100%；完整调用链 p95 ≥30%；峰值内存 ≤+20%；行为/电量不退化；任一不过 → 保留 Kotlin，禁止强行替换。
6. **环境策略**：Gradle 与 Cargo 串行、`-j1`、分层环境（host 沙箱 → 8GB 构建 → SDK/NDK → 真机）。
7. **v7 遗产冻结**；升级链/签名/包名/versionCode 是不可触碰红线。
8. **历史报告不作为当前事实**：以每轮实测为准。
9. **Host/真机证据分域（二轮新增）**：0A/1a 数据一律标 HOST_ONLY，只证明功能等价与同输入相对性能；Android 端到端结论、1b Go/No-Go、Binder 瓶颈定级必须以 0B 真机基线为依据；1b 进入 = 0B+1a 双门槛。
10. **A/B/C 是演进框架，不是永久封顶（二轮修订）**：A=当前默认架构；中期经阶段 2~4 扩大 Rust Core、减少 Kotlin/Java 业务码；远期研究 B；长期探索 C（须过五重验证）；每年重评一次生态——既不强行推进，也不提前永久放弃。

## 11. 尚未验证的假设（`HYPOTHESIS`，不得写成结论）

| 假设 | 待验方式 |
|---|---|
| H1：节点读取的 Binder 成本是端到端时延的主要构成（当前只有“调用次数”硬计数，**无耗时测量**） | 阶段 0B：`ProcessCounters` + `MatchNodeMetrics` + Perfetto |
| H2：Rust 匹配内核能带来端到端 p95 ≥30% 改善 | 阶段 1a/1b 端到端对比（含快照构建成本） |
| H3：快照构建成本不会吃掉全部收益 | 阶段 1a 单独计时快照构建 |
| H4：Rust `regex/fancy-regex` 能与 `java.util.regex` 语义逐位一致（lookaround/backreference 是风险点） | 选择器分类 + 金语料回放 |
| H5：冷路径模块（订阅解析/diff/合并）值得迁移 | 大概率否（`ESTIMATED` 无运行时收益），阶段 2 按墙钟判 |
| H6：业务模块（规则管理/配置）值得迁移 | 阶段 3 逐模块 gate |
| H7：B 方案（极薄适配层）未来可行 | 每年生态重评 |
| H8：v8 首个含 Rust 版本可保持零升级回归 | 影子模式 + 回归矩阵 |
| H9：host（0A/1a）相对性能可外推为 Android 收益 | 不可外推——1b 以 0B 真机基线复核（已定为 HOST_ONLY 纪律） |

## 12. 已发现的风险（Top 10，完整 18 项见路线图 §8）

1. R1 Binder 才是真瓶颈、Rust 收益为零或为负（`HYPOTHESIS`，高）——阶段 0B 先测。
2. R2 快照构建成本吃掉收益（`ESTIMATED`，高）。
3. R3 Java 正则语义不可复刻（`CODE_EVIDENCE`，高）——整体回退策略。
4. R4 16KB 对齐 vs `useLegacyPackaging=true`（`VERIFIED` 配置，中）。
5. R5 R8 混淆破坏 JNI 符号（`CODE_EVIDENCE`，中）。
6. R6 4GB 无 Swap 构建机 OOM（`VERIFIED` 历史事故，高）。
7. R9 双语言长期维护成本（`ESTIMATED`，高）——默认止于 A 方案形态，扩大须逐模块证明收益。
8. R11 历史报告误导（`VERIFIED` 已发生，中）——`UNVERIFIED_HISTORICAL` 纪律。
9. R10 升级链被破坏（高影响/低概率）——红线清单。
10. R16/R18 把估算当实测、host 数据误作 Android 结论（流程风险，高）——证据标签纪律 + HOST_ONLY 标注 + 1b 双门槛。

## 13. 长期 Rust 化目标（二轮修订：演进框架）

- **当前默认架构 = A 方案（Rust 核心 + Kotlin 平台层）**——这是实施形态，**不是永久上限**。
- **中期目标**：经阶段 2~4 逐步把纯计算与低耦合业务逻辑收进 Rust Core，持续减少 Kotlin/Java 业务代码（每次扩大须过 §7 验收门槛）。
- **远期目标**：研究 B 方案（极薄 Kotlin/Java 平台适配层）——当前前提不成立（`HYPOTHESIS`），年度重评通过后立项。
- **长期探索**：继续研究 C 方案（全 Rust 重构）——当前不可行不推荐，但**不提前永久放弃**；须通过五重验证（生态 / Android API / UI 等价重建 / 无障碍三通道一致 / 独立原型），见路线图 §9。
- **年度重评机制**：每年一次重评 Rust Android 生态并更新路线图 §9；结论必须附当期证据——同时防两个极端（强行推进、提前放弃）。
- Rust Core 不持有用户数据状态（受控派生状态仅 handle 内、可重建）、可批处理、可回放、默认全关；A 形态下 Kotlin 保留：无障碍服务、节点 I/O、动作执行、UI、生命周期、更新链、安全边界。

## 14. 六阶段迁移路线（摘要，详见路线图 §3）

| 阶段 | 要点 | 门槛核心 |
|---|---|---|
| 0 基线（0A host 可选 / 0B 真机决策级） | 0B 实测 Binder/节点/CPU/内存/电量/p50~p99；0A 仅同输入对照（HOST_ONLY） | 决策级结论只出自 0B，不预设瓶颈 |
| 1 局部 PoC | 1a host（**免真机**，批准 rustup 即启动）→ 1b 单 ABI（需 0B+1a 双通过） | 1a：功能等价+同输入对照；1b：真机端到端 p95≥30%、内存≤+20%、一致 100%、JNI≤2/scan |
| 2 核心计算 | 编译/预过滤/订阅diff/批量文本，逐模块 gate | 冷路径允许"不迁移" |
| 3 业务逻辑 | 规则管理/配置/数据转换（多数预计不值得） | 每模块独立 Go/No-Go |
| 4 核心架构 | Rust Core 主链 + Kotlin 收缩为平台适配 | 稳定 2 版 + 一键全回退 |
| 5 全 Rust 评估 | A/B/C 年度重评 + C 五重验证 | 默认维持 A 为当前默认；不提前放弃 B/C |

## 15. 资源限制（VERIFIED，2026-12-18）

- 当前沙箱：2 核 / 3.9GiB（cgroup 4GiB）/ **Swap 0** / 盘 7.4G 可用；JDK 21 仅 JRE；无 Gradle/SDK/NDK/Rust。
- 分层：A=当前沙箱（研究 + 批准后 host PoC）；B=8GB 环境（Android 单 ABI 构建）；C=需 SDK/NDK；D=必须真机（基线/兼容/回归）；E=其他计算机（完整发布/CI）。
- 既有硬证据：Gradle 1500m 配方在 4GB 沙箱实测 OOM（`release-build.sh` 注释），发布配方 `-Xmx1300m` + workers=1 + 构建前杀 daemon。

## 16. 用户的长期项目要求（从历次指令提炼）

1. 证据链纪律：结论必须标注证据等级；没有数据就写 `NOT_MEASURED`/`BLOCKED`，**严禁伪造**；状态词 PASS/FAIL/BLOCKED/NOT_RUN/NEED_MORE_EVIDENCE 不互替。
2. 兼容优先：绝不为技术升级破坏旧用户升级链（v7→v8、v2.1.x、签名、包名、用户数据、订阅规则）。
3. 发布安全：签名密钥/Token/Release/Rulesets/权限是红线，改动必须用户明示批准。
4. 资源诚实：低内存沙箱下不硬跑全量构建；OOM 风险如实报告。
5. 增量推进：不做一次性重写；每步可回滚；host 通过≠Android 通过（host 数据一律标 HOST_ONLY）；编译成功≠性能提升。
6. 历史与现状分离：历史报告先核实再引用；不同沙箱实例状态可能不同。
7. 审计即审计：研究轮次不得顺手实施迁移。

## 17. 不能擅自执行的操作（红线清单）

1. 不修改任何源码/配置/Gradle/Manifest/订阅规则/CI/脚本/版本号/签名/Token。
2. 不安装 Rust/Cargo/NDK/SDK 或任何大型依赖（须用户批准）。
3. 不执行构建/测试/清理缓存等改变环境的操作（研究轮次）。
4. 不执行 `git reset/checkout/clean/rebase/merge/commit/push/pull`（研究轮次）；**永不 force push、永不移动已发布 tag**。
5. 不触碰 GitHub/Gitee/Release/Issue/CDN/签名密钥。
6. 不覆盖既有研究报告（写入前必须检查目标文件不存在）。
7. 不清理工作区未提交修改（2,700 M + 13 D 为用户工作，只记录）。
8. 不把 `UNVERIFIED_HISTORICAL` 当事实；不把估算/假设写成实测/结论。
9. 不输出 Token/密码/密钥口令（keystore 口令在脚本中出现，属敏感信息，禁止复述）。
10. 不牺牲旧用户兼容性换取 Rust 化进度。

## 18. 下一步任务（新账号接手后的顺序）

1. **核验环境**（§20 引导命令），确认与 §6 一致或重新记录。
2. **通读三份既有报告**（§7 表）——尤其本档案与路线图。
3. **向用户确认两件事**：① 是否批准安装 rustup——批准即可启动阶段 1a host PoC（**无需真机**）；② 是否有真机可用——决定阶段 0B 与后续 1b。
4. **批准 rustup 后**：先做阶段 1a（独立 crate `skipad-selector-poc`，复用 `SimulatedNodeAdapter` 作 Kotlin 对照 oracle；产出功能等价 + 同输入相对性能，标 HOST_ONLY）；同步推进 0B 基线采集协议文档。
5. **真机到位后**：按 `docs/matching-engine-debugging.md` 协议跑阶段 0B 基线，产出 `reports/perf/baseline-*.md`；**0B+1a 双通过才允许进入 1b Android 集成**（1b 还需 NDK 批准）。
6. 每轮结束向用户报告：完成项/受阻项/证据等级/下一步。

## 19. 相关报告路径

| 路径 | 内容 |
|---|---|
| `reports/rust/SKIP-AD-RUST-LONG-TERM-ROADMAP.md` | 六阶段路线 + 模块矩阵 + 架构 + A/B/C 终裁（主文档） |
| `reports/rust/SKIP-AD-RUST-ACCOUNT-HANDOFF.md` | 本档案 |
| `reports/rust/SKIP-AD-RUST-NEXT-SESSION.md` | 快速上手卡 |
| `reports/rust/rust-feasibility-audit.md` | 第一轮专项审计 |
| `reports/rust/RUST-WHOLE-PROJECT-OPTIMIZATION-ROADMAP.md` | 第二轮全项目研究 |
| `reports/latency-v2145-fix/REPORT.md` | 历史延迟修复报告（引用其数据时标 `UNVERIFIED_HISTORICAL`） |
| `docs/matching-engine-debugging.md` | 基准协议（阶段 0 操作手册） |
| `scripts/release-build.sh` | 发布唯一入口与四闸（只读参考） |
| `/home/z/my-project/download/` | 上述文档外部副本 |

## 20. 如何在新账号中继续工作（引导清单）

**启动自检（全部只读）：**

```bash
cd /home/z/my-project/Skip-Ad
git rev-parse --show-toplevel && git rev-parse --abbrev-ref HEAD && git rev-parse HEAD
git rev-parse refs/remotes/origin/main && git remote -v
git status --porcelain=v1 | awk '{print $1}' | sort | uniq -c
git tag --list 'v2.1.4*' | sort -V        # 预期最高 v2.1.45，无 v2.1.46
ls dist/*2.1.46* 2>/dev/null || echo 'no v2.1.46 apk'   # 预期无
git cat-file -t 321a83f6 2>/dev/null || echo 'MISSING 321a83f6'  # 预期 MISSING
free -h; swapon --show; df -h / | tail -1; nproc
java -version 2>&1 | head -1; command -v rustc cargo gradle adb 2>/dev/null || echo 'no rust/gradle/adb'
ls reports/rust/                            # 预期 5 份文档
```

**判定规则：**

- 若输出与 §6/§15 一致 → 直接按 §18 顺序工作。
- 若不一致（沙箱重置/新实例常见）→ 以新实测为准，在产出文档中记录差异；**不要尝试"修复"成历史状态**；v2.1.46 相关差异照旧标 `UNVERIFIED_HISTORICAL`。
- 环境缺 Rust/SDK/NDK 属正常（从未安装过），标 `BLOCKED` 并向用户申请，不要自行安装。
- 无真机时仍可推进 1a（批准 rustup 后）；0B/1b 相关结论一律保持 `BLOCKED`/`NOT_MEASURED`，不得用 0A/1a 数据顶替。

---

## 特别声明（用户要求逐条落实）

1. **不能把旧报告中的历史状态当成当前状态**：所有 Git/发布/环境事实接手后必须重新实测；v2.1.46 发布报告为 `UNVERIFIED_HISTORICAL`。
2. **接手后必须先核对 Git 和工作区**（§20 引导命令），再继续研究。
3. **不得擅自安装依赖或开始迁移**：安装 rustup/NDK、创建 crate、写任何业务代码均需用户明示批准。
4. **不得擅自清理未提交修改**：工作区 2,700 M + 13 D 属用户工作，只记录不处理。
5. **不得擅自修改签名、Token、发布流程**：相关脚本只读；口令/令牌不得复述。
6. **不得牺牲旧用户兼容性**：包名/签名/versionCode/升级链/用户数据/订阅规则是硬红线，任何 Rust 化方案不得触碰。
