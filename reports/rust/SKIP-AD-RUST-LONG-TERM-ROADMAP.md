# Skip-Ad Rust 长期技术路线（SKIP-AD-RUST-LONG-TERM-ROADMAP）

> 生成日期：2026-12-18（Asia/Shanghai）
> 项目路径：`/home/z/my-project/Skip-Ad`
> 性质：**纯只读研究产物，未实施任何迁移**。本轮未修改源码/配置/规则/签名/发布状态，未安装任何工具，未执行任何构建或 Git 写操作。
> 证据等级标签（全文统一）：`VERIFIED`（当前环境直接检查确认）/ `CODE_EVIDENCE`（源码可支持，未运行验证）/ `ESTIMATED`（估算）/ `HYPOTHESIS`（待验证假设）/ `NOT_MEASURED`（无测量数据）/ `BLOCKED`（环境或权限受限）。
> 报告保护：写入前已确认 `SKIP-AD-RUST-LONG-TERM-ROADMAP.md` 不存在；未覆盖 `rust-feasibility-audit.md` 与 `RUST-WHOLE-PROJECT-OPTIMIZATION-ROADMAP.md`。**修订记录**：2026-12-18 第二轮文档质量审查完成问题1~5 修复（JNI 两方法上限 / 0A-0B 拆分与 1a 免真机 / 超时·内存·Panic 边界 / A-B-C 演进框架 / 减少拷贝表述），修订仅涉及本报告与两份配套交接文档。

---

## 0. 执行摘要

### 0.1 一句话结论

**Skip-Ad 的 Rust 长期路线以“A 方案：Rust 核心 + Kotlin 平台层”为当前默认架构**，以“模块级可选实现 + 默认关闭 + 随时可回退”的方式渐进推进；中期目标是经阶段 2~4 持续把纯计算与低耦合业务逻辑收进 Rust Core、逐步减少 Kotlin/Java 业务代码；远期继续研究 B 方案（极薄平台适配层）、长期探索 C 方案（全 Rust 重构）——B/C 当前均不推荐实施，但**每年重评一次 Rust Android 生态，不提前永久放弃**。在阶段 0B 真机基线完成之前，任何“Rust 带来端到端收益”的说法都是 `HYPOTHESIS`；阶段 1a host-only PoC 不依赖真机、批准 rustup 即可先行，但其结论只覆盖功能等价性与同输入相对性能，**不得作为 Android 迁移依据**（HOST_ONLY 纪律，见 §3 阶段 1 与 §7）。

### 0.2 六阶段路线总览

| 阶段 | 名称 | 是否引入 Rust | 核心产出 | 当前状态 |
|---|---|---|---|---|
| 阶段 0 | 性能基线建立（0A host 可选 / 0B 真机决策级） | 否 | 0B 真机数据集（Binder/节点/CPU/内存/p50~p99）；0A 仅同输入相对对照（HOST_ONLY） | 0B `NOT_MEASURED` 需真机；0A `BLOCKED`（无 Gradle/javac，语料设计可先行） |
| 阶段 1 | 局部 Rust PoC | 1a host-only（**不依赖真机**）→ 1b 单 ABI | 1a 证功能等价 + 同输入相对性能；1b 才做 Android Go/No-Go | 1a `BLOCKED`（需批准安装 Rust）；1b 另需 0B 基线 + NDK + 真机 |
| 阶段 2 | 核心计算模块迁移 | 是（默认关） | 选择器编译/规则预过滤/订阅 diff 等逐模块 gate | 依赖阶段 1 通过 |
| 阶段 3 | 业务逻辑逐步 Rust 化 | 是（默认关） | 规则管理/配置/数据转换等低耦合业务模块 | 依赖阶段 2 |
| 阶段 4 | 核心架构 Rust 化 | 是 | Rust Core 承担核心决策，Kotlin 收缩为平台适配 | 远期，依赖阶段 3 稳定 2 个版本 |
| 阶段 5 | 全 Rust 重构可行性评估 | 评估本身不改码 | A/B/C 三方案裁决与重评机制 | 远期评估任务 |

### 0.3 最终可实现程度判断（详见 §9）

| 方案 | 内容 | 可行性判断 |
|---|---|---|
| A | Rust 核心 + Kotlin 平台层（UI/无障碍服务/动作执行/生命周期留 Kotlin） | **当前默认架构**（阶段 1~4 的实施形态）：可行（CODE_EVIDENCE 级支撑）——**不是永久上限** |
| B | Rust 核心 + 极薄 Kotlin/Java 适配层 | **远期研究目标**：当前“极薄”前提不成立（无障碍服务与 UI 仍需 Java/Kotlin 宿主），`HYPOTHESIS`；年度重评通过后立项 |
| C | 整个 Android 应用完全 Rust 化 | **长期探索方向，不提前永久放弃**：当前不可行不推荐（Compose 无 Rust 等价物、AccessibilityService 必须是 Java 子类、生态未成熟）；按 §9 五重验证闸门持续年度重评 |

---

## 1. 当前环境核实（2026-12-18 重新实测，全部 VERIFIED）

### 1.1 仓库与 Git

| 项 | 实测值 |
|---|---|
| 仓库路径 | `/home/z/my-project/Skip-Ad` |
| 分支 / HEAD | `main` / `445585383b75e9cf87240ea58760315de6be7fe2` |
| origin/main | `9344131154e35a9a9642066cefe42d19889efc10`（本地领先 3 提交） |
| remote | `https://github.com/xiaobaiba999/Skip-Ad.git` |
| 工作区 | `2,700 M` + `13 D` + `1 ??`（`??` 为 `reports/rust/` 研究报告目录）；2,700 条为 100644→100755 模式位变化，191 个文件有非零行变化，13 个删除集中在 v8 upload 相关——**均为预先存在，本轮未触碰** |
| tag 最高 | `v2.1.45`；**无 v2.1.46 tag** |
| dist 最新 | `dist/adshield-v2.1.45.apk`（4,314,873 字节）；**无 v2.1.46 APK** |
| 历史争议提交 | `321a83f6` / `599b961b` / `6a9ae5f4` 在本仓库与父仓库均不存在（`git cat-file -t` → MISSING） |

### 1.2 资源与工具链

| 项 | 实测值 |
|---|---|
| CPU | 2 核（Intel Xeon，KVM） |
| 内存 | 总 3.9GiB，可用 3.5GiB；cgroup 限制 4,294,967,296 字节 |
| Swap | **0（无 Swap）** |
| 磁盘 | 9.9G 总 / 已用 2.0G / 可用 7.4G |
| JDK | OpenJDK 21.0.13.1（仅 JRE，无 javac） |
| Gradle/SDK/NDK/Rust/clang/adb | **均不存在**；`/home/z/android-sdk`、`/home/z/android-tools`、`~/.gradle`、`~/.cargo` 均不存在 |

### 1.3 发布线与版本事实

| 项 | 实测值 | 等级 |
|---|---|---|
| 当前发布线 | `skip-ad-v8`（`scripts/release-build.sh:26` `cd "$ROOT/skip-ad-v8"` → `./gradlew :gkd-android:assembleGkdRelease`） | VERIFIED |
| applicationId | `com.zai.adshield`（`gkd-android/build.gradle.kts:25`） | VERIFIED |
| ABI | `arm64-v8a` + `x86_64`（`:33` abiFilters） | VERIFIED |
| 版本 | versionName 2.1.45 / versionCode 97700（`build.gradle.kts:375,377`）；compileSdk 37、minSdk 26、targetSdk 37 | VERIFIED |
| v7 旧线 | `android-app/AndroidManifest.xml:3-5`：同包名 `com.zai.adshield`、versionCode 86400、versionName 7.15.14；不参与当前构建（settings.gradle.kts 未 include），但提供官方 keystore 并承载 v7→v8 覆盖升级兼容 | VERIFIED |
| jniLibs 打包 | `packaging.jniLibs.useLegacyPackaging = true`（压缩打包）——与 16KB 页未压缩对齐要求存在冲突点，未来引入 `.so` 时必须处理 | VERIFIED |
| 仓库内 Rust 代码 | 无任何 `.rs`/`Cargo.toml` | VERIFIED |

### 1.4 既有 Rust 研究报告与一致性

| 报告 | 状态 | 与当前仓库一致性 |
|---|---|---|
| `reports/rust/rust-feasibility-audit.md`（2026-12-18） | 存在 | HEAD/领先数/tag/dist 与 §1.1 完全一致 → 可信 |
| `reports/rust/RUST-WHOLE-PROJECT-OPTIMIZATION-ROADMAP.md`（2026-12-18） | 存在 | 同上，可信 |
| `download/v2.1.46-final-release-report.md` + `release-evidence-v2146.md` | 存在于仓库外 `download/` | 声称的提交/tag/APK/remote（`xiaobaisha999`）/SDK 路径在当前环境全部不存在 → **UNVERIFIED_HISTORICAL**（不得当作当前状态，也不判定真伪） |

> 纪律：不因报告差异擅自修复 Git 状态；远程地址以当前 `git remote -v` 为准（`xiaobaiba999/Skip-Ad`）；v2.1.46 状态 `BLOCKED`（禁止 fetch/pull，无法核对远程）。

### 1.5 关键未测量声明（防伪证）

**Binder/节点读取成本目前是 `HYPOTHESIS`，不是已确认瓶颈。** 支持性代码证据（CODE_EVIDENCE）：`A11yQueryContext.kt:190-226` 每个节点属性/父子访问都是 Binder 调用；`docs/CHANGELOG.md` 记录 fused DFS 曾把 child 调用从 298→149 精确减半并被接受为优化。但这些只是"调用次数"硬计数，**每笔事务的耗时、占端到端比例、对电量贡献在当前环境均 NOT_MEASURED**，必须由阶段 0B 在真机上用 `AndroidMatchBenchmark`（`AndroidMatchBenchmark.kt`，含 `ProcessCounters` 事务计数与 `MatchNodeMetrics` 读计数）实测后才能定级。

---

## 2. 全项目模块地图与 Rust 化可行性矩阵

### 2.1 模块清单总览

| 分区 | 规模（本会话实测） | 语言 | 是否进 APK 运行时 |
|---|---|---|---|
| v8 Android 主线 | `gkd-app` 957 个 Kotlin 文件（约 11.4 万行，含测试）；`gkd-selector` 56 个文件约 4,473 行；`gkd-db` 31；`gkd-hidden-api` 41；`gkd-android` 仅 manifest/res；`gkd-aidl` AIDL；`gkd-a11y-fixture` 1 | Kotlin | 是 |
| v7 Java 旧线 | 31 个类约 18,247 行（`AdSkipService.java` 6,253 行最大）；26 个测试文件 | Java 8 | 否（升级兼容 + keystore 来源） |
| Python | 41 个脚本（发布清单/图标生成/反馈答复/基准聚合） | Python | 否（开发/发布工具） |
| Node/TS | 171 个 `.mjs/.js/.ts`（发布/Issue/CDN/基准/VLM）+ Web（Next.js 16.1.1、Prisma 6.11.1） | JS/TS | 否（工具 + Web 规则台） |
| Shell/CI/Gradle | 16 个 shell 脚本；`buildSrc` 9 个 Kotlin 构建插件；3 个 GitHub Actions 工作流 | Bash/Kotlin/YAML | 构建期 |

### 2.2 v8 Kotlin 模块矩阵（A 区）

耦合度：`extreme`=Android Framework 无法剥离；`high`=大量平台 API；`mid`=部分可抽象；`low`=纯计算或仅 I/O。收益未标注处均为 `NOT_MEASURED`。

| # | 模块 | 职责 | 代码位置 | 耦合 | Rust 可行性 | 预期收益（ESTIMATED） | 内存 | 跨语言成本 | 开发/测试/回滚/维护 | 建议 | 阶段 |
|---|---|---|---|---|---|---|---|---|---|---|---|
| A1 | 无障碍服务 | `AccessibilityService` 子类、事件入口、按键拦截 | `gkd-app/src/androidMain/.../service/A11yService.kt:102-115` | extreme | 不可行（Java API 子类） | 无 | — | 极高 | 高/高/高/高 | **不迁移** | — |
| A2 | AccessibilityNodeInfo 获取与遍历 | root/child/parent/findText/findId/refresh | `.../matching/query/A11yQueryContext.kt:183-313` | extreme | **禁止**（Rust 仍须回 Java Binder） | 负 | — | 极高 | 不可行 | **不迁移** | — |
| A3 | 节点查询上下文 | LRU 缓存（TTL 1s/2s）、中断守卫、快照读取 | `A11yQueryContext.kt:63-156,492-510` | high | 不可行（缓存对象即节点引用） | 无 | — | 高 | 高/高/高 | **不迁移** | — |
| A4 | gkd-selector 匹配内核 | 选择器 DFS/关系算子/FastQuery/属性比较 | `gkd-selector/src/commonMain/.../Selector.kt`、`engine/SelectorProgram.kt`（350 行）、`property/*` | **low** | **可行**（纯计算，`NodeAdapter` 已抽象） | CPU µs 级；端到端 `NOT_MEASURED`，估算 <1% | 快照缓冲 +数十 KB~MB 级 | 2 次 JNI/扫描（批处理） | 中/中/低（开关）/中 | **P0：仅 PoC** | 1 |
| A5 | 规则匹配编排 | `queryRules` 顺序遍历、每规则 refresh、调度回调 | `.../matching/query/RuleQuery.kt:26-80` | mid | 部分可行但回调桥复杂（refresh/schedule/observed 均回调 Kotlin） | 编排本身极薄 | 低 | 高（回调桥） | 高/高/中/高 | **暂不迁移**（Rust 只做 A4 匹配，编排留 Kotlin） | — |
| A6 | 规则预处理 | 包名/作用域/matchTime/activityIds 过滤、状态门 | `RuleQuery.kt:26-80` 内过滤逻辑、`rule/ResolvedRule` 等 | low | 可行（纯计算） | 数据量小（每应用规则通常 <100），收益不可见 | 低 | 可并入快照调用 | 低/中/低/低 | 条件迁移 | 2 |
| A7 | 订阅解析 | JSON5 → RawSubscription | `.../subscription/RawSubscriptionParser.kt`（543 行）+ `li.songe.json5` 库 | low | 可行 | 冷路径（订阅加载/更新各一次；内置 667.json5 1.4MB）无运行时收益 | 低 | 1 次批量 | 中/中/低/中 | 条件迁移（低优先） | 2-3 |
| A8 | 订阅合并/diff | 组编辑、分类策略、v6→v13 升级链 | `.../subscription/AppRuleGroupCopy.kt`、`CategoryPolicy.kt` 等 | low | 可行 | 冷路径，收益不可见 | 低 | 批量 | 中/中/低/中 | 条件迁移（低优先） | 3 |
| A9 | 规则管理 | ResolvedRule 状态机、组配置服务、限制与作用域 | `.../rule/*`（约 5,047 行，含测试） | mid | 状态与 DB 交织，需平台适配层 | 低 | 低 | 高 | 高/高/高/高 | **暂不迁移**（阶段 3 再评估） | 3（研究） |
| A10 | 数据存储 | Room DAO、迁移、快照/日志表 | `gkd-db/src/commonMain/.../db/*.kt`（31 文件） | high（Room/SQLite） | 不可行收益（I/O 主导） | 无 | — | 高 | 高/高/高 | **不迁移** | — |
| A11 | 网络请求 | Ktor/OkHttp 客户端、镜像路由 | `.../network/NetworkClients.kt` 等 | high | I/O 主导，Rust 无优势 | 无 | — | 高 | 高/高/高 | **不迁移** | — |
| A12 | 更新系统 | 多源清单、并行下载、SHA-256 校验、安装 | `.../network/UpdateClient.kt`（517 行）、`UpdateDownloader.kt` | high | **安全链禁区** | 无 | — | — | — | **不迁移**（更新链红线） | — |
| A13 | 日志与诊断 | 双通道日志、MatchDiagnostics、延迟统计 | `.../record/EngineEventLogWriter.kt`、`record/MatchLatencyStats.kt`、`matching/diagnostics/*` | mid | I/O + 可观测性，Rust 化反而降透明度 | 无 | — | 高 | 中/高/高/高 | **不迁移**（诊断必须能读） | — |
| A14 | UI 与 Compose | 346 个 UI 文件约 42,935 行 | `.../ui/**` | extreme | 不可行（Compose 无 Rust 等价） | 无 | — | — | — | **不迁移** | — |
| A15 | 后台任务/调度 | 事件队列、补偿扫描、follow-up/forced 节拍 | `AndroidMatchHost.kt:234-371,982+`、`MatchScheduleMachine.kt` | high | 调度须留在平台层（生命周期/协程） | 无 | — | 高 | 高/高/高/高 | **不迁移** | — |
| A16 | 动作执行 | dispatchGesture/performAction/特权注入三态回退 | `.../matching/action/ActionPerformer.kt:44-70` | extreme | Binder/手势 API 禁区 | 无 | — | — | — | **不迁移** | — |
| A17 | 权限/特权 | Shizuku/ROOT、隐藏 API | `priv/*`、`gkd-hidden-api`、`gkd-aidl` | extreme | **安全边界** | 无 | — | — | — | **不迁移** | — |
| A18 | 开发/基准工具 | Desktop 基准、模拟节点、诊断路由 | `development/matching/*` | low | 可作 host PoC 的 Kotlin 对照侧 | 工具价值 | 低 | 低 | 低/低/低/低 | 保留（作为对照 oracle） | 1 |

### 2.3 v7 Java 旧线矩阵（B 区）

| # | 模块 | 现状 | Rust 化判断 | 依据 |
|---|---|---|---|---|
| B1 | 旧版核心逻辑（AdSkipService/RuleEngine/GkdSelector/Json5 等 31 类） | 不参与当前构建；最后一版 7.15.14（versionCode 86400） | **冻结，不迁移** | 迁移无运行时收益；改动只增加 v7 存量用户风险 |
| B2 | 升级兼容（v7→v8 覆盖安装） | 同包名 `com.zai.adshield` + 同签名 + versionCode 单调（86400<97700） | **保持现状**（VERIFIED：manifest 与 release-build.sh 实测） | 任何 Rust 化不得触碰包名/签名/versionCode 规则 |
| B3 | 签名与包名兼容 | 官方 keystore 位于 `android-app/keystore/adshield.keystore`；证书指纹 `05ada6e3…86f79`（公网可见指纹） | **禁区**：不为 Rust 换证书/改包名 | v2.1.31 召回事故档案（release-build.sh 头注释） |
| B4 | 旧版本数据迁移 | v7 数据全在 SharedPreferences 本地，覆盖安装即保留；Rust 无状态、不碰数据 | **保持现状** | CODE_EVIDENCE：README 与 Net/UpdateManifest 源码 |

### 2.4 Python / Node / Shell 矩阵（C/D/E 区）

| # | 模块 | 内容 | Rust 化判断 | 依据 |
|---|---|---|---|---|
| C1 | Python 脚本（41 个） | `update_manifest.py`/`apk_meta.py`（发布清单生成）、`gen-*.py`（图标）、`reply_feedback_*`（答复）、`aggregate.py`（基准聚合）、`test_update_manifest.py` | **不迁移** | 开发/发布期工具，不进 APK；Python 在此场景的生产率优势远大于 Rust 性能 |
| D1 | Node 发布/运维脚本（171 个 .mjs 等） | create-release、reply-issues、verify-update-sources、push-cdn、VLM 扫描 | **不迁移** | 同上；重写 = 纯成本 |
| D2 | Web 规则台（Next.js 16.1.1 + Prisma） | `src/`、`prisma/`、`db/` | **不迁移** | 独立 Web 系统，与 Android 运行时无关 |
| E1 | Shell/构建（16 个 .sh、release-build.sh 四闸） | 发布唯一入口 | **不迁移**；阶段 1b/2 起需**扩展**（追加 Cargo/NDK 构建步骤与 `.so` 校验闸），不是重写 | VERIFIED：release-build.sh 实测 |
| E2 | buildSrc（9 个 Kotlin 插件类） | 签名/资源校验/Git 信息 | **不迁移**；未来可加 Rust 构建编排任务 | — |
| E3 | CI（3 个工作流） | issue-gardener、jsdelivr-purge、update-manifest | **不迁移**；未来可加 cargo-audit/deny/SBOM 步骤 | — |

### 2.5 四类划分清单（用户要求的显式分类）

1. **可直接迁移的纯计算模块**：gkd-selector 匹配内核（A4）、选择器编译、规则预过滤（A6）、订阅 diff/合并的纯计算部分（A8）、批量文本处理（大小写归一/倒计时解析类纯函数）。
2. **可 Rust 重写但需保留平台适配层的模块**：订阅解析（A7，输入输出均需 Kotlin 编组）、规则管理（A9，状态在 Room）、development 基准工具的共享部分（A18）。
3. **暂时不适合 Rust 化的模块**：数据存储（A10）、网络（A11）、日志诊断（A13）、后台调度（A15）、快照/图形、备份、设置。
4. **需要进一步研究的模块**：规则匹配编排（A5，回调桥成本未测）、事件准入策略（`MatchInputs.acceptAccessibility`，纯函数但极小且与调度强耦合——迁移收益 `HYPOTHESIS`）。

---

## 3. 六阶段长期路线

> 每阶段统一给出：进入条件 / 任务 / 资源 / 测试 / 性能门槛 / 兼容门槛 / 安全门槛 / 回滚 / 退出条件 / 不通过处理。

### 阶段 0：性能基线建立（不引入 Rust；0A 可选 / 0B 决策级）

**修订（第二轮审查问题2）**：0A 与 0B 解耦——host 侧语料与对照工作不依赖真机；真机数据仅用于 Android 端决策，二者证据效力不同。

**0A. Host 基线（可选，不依赖真机）**

| 项 | 内容 |
|---|---|
| 目的 | 为 1a 提供输入语料与“同输入相对对照”口径；校准快照构建的 JVM 侧成本 |
| 任务 | 用 `SimulatedNodeAdapter`/既有 bench 语料在 JVM 上建立 Kotlin 对照口径；设计并脱敏快照金语料（宽簇/深链/混合 × 150/400/600 节点 + 边界用例） |
| 资源 | 仅需 JVM（JDK 21）；**当前沙箱 `BLOCKED`：无 Gradle/javac，jvmTest 不可运行**；语料与协议设计可先行 |
| 证据边界 | 一切 0A 数据标 **HOST_ONLY**：只可用于两实现在相同输入上的相对比较，**不得用于任何 Android 端性能结论** |

**0B. 真机基线（决策级：Android Go/No-Go 的唯一依据）**

| 项 | 内容 |
|---|---|
| 进入条件 | 用户授权使用真机/模拟器；v8 APK 可安装；`AndroidMatchBenchmark` 可运行 |
| 任务 | 1) `AndroidMatchBenchmark` 跑 150/400/600 节点 × Cold/Warm/RefreshRoot（`docs/matching-engine-debugging.md` 既有协议），采集 `ProcessCounters`（Binder 事务 sent/received）与 `MatchNodeMetrics`（Root/Child/Parent/FindText/FindId/Refresh 的次数与 ns）；2) Perfetto CPU/内存/GC/Binder 采样（`android-profiler` skill）；3) 导出 `MatchLatencyStats`（事件→动作/扫描→命中 p50/p95/p99）与电量口径；4) 汇总为 `reports/perf/baseline-v*.md` 数据集 |
| 资源 | 一台 API 26+ 真机（理想再加 Android 15+ 16KB 设备）；主机 4GB RAM；**不需要 Rust/NDK** |
| 测试 | 重复性验证（同场景 ≥3 轮取中位）；不同事件密度 ROM 各采样 |
| 性能门槛 | 产出数据本身即门槛：给出“匹配 CPU / 节点读取 / 调度等待”三者占端到端的比例与置信区间；**不预设 Binder 是瓶颈** |
| 兼容门槛 | 无（只读测量） |
| 安全门槛 | 快照/日志脱敏（不含用户数据）后方可入库 |
| 回滚 | 只读，无回滚 |
| 退出条件 | 0B 数据集完成，能对阶段 1b 做出 Go/No-Go |
| 不通过处理 | 无真机 → 1b 保持 `BLOCKED`；**禁止以 0A/合成数据替代 0B 做任何 Android Go 决策** |

**当前状态：0B `NOT_MEASURED` / `BLOCKED`（无设备）；0A `BLOCKED`（无 Gradle/javac），语料与协议设计可先行。**

### 阶段 1：局部 Rust PoC（gkd-selector 匹配内核）

分两个子阶段，**1a host-only 通过不等于 1b Android 通过**。**修订（第二轮审查问题2）：1a 不再要求阶段 0 完成**——host 功能验证与同输入性能对照不依赖真机；真机数据只在 1b 使用。

| 项 | 1a Host-only | 1b Android 单 ABI |
|---|---|---|
| 进入条件 | **不依赖真机**：仅要求用户批准安装 rustup minimal（0A host 基线可选并行，缺失不阻塞 1a） | 1a 全部门槛通过 **且阶段 0B 真机基线已建立**；用户批准安装 NDK/使用真机 |
| 任务 | 独立 crate `skipad-selector-poc`；扁平快照协议（§4.3）；Kotlin 对照侧吃同一快照（复用 `SimulatedNodeAdapter`）；录制/回放/边界语料；交错计时 | cargo-ndk 出 `aarch64-linux-android` `.so`；`jniLibs/arm64-v8a` 手工放置；加载/自检/回退验证；真机回放 |
| 资源 | 估算：峰值内存 0.8~1.5GB、磁盘 2~3.5GB、`-j1`、无 LTO | 估算：内存 1.5~2.5GB、磁盘 4~6GB、Gradle 与 Cargo 串行 |
| 测试 | 结果逐位一致（节点索引/规则索引/匹配偏移/顺序/异常类型）；预热 ≥20 轮、测量 ≥50 轮交错 | API 26/28/34/35 加载；16KB 对齐检查；人为制造加载失败/不一致 |
| 性能门槛 | 600 节点 × ≥50 规则场景：完整调用链（快照构建+JNI+匹配+解码）p95 较 Kotlin 同输入对照 ≥30%（**HOST_ONLY 口径**）；峰值内存增量 ≤20%；JNI ≤2 次/扫描 | 真机端到端 p95 ≥30%（对照 0B 基线）；电量不退化；其余按 1a 口径在真机复测 |
| 兼容门槛 | — | 16KB 对齐（`llvm-objdump`）；`useLegacyPackaging` 切换评估完成 |
| 安全门槛 | 语料脱敏；`unsafe` 逐处审查 | 同左 |
| 回滚 | 删除 PoC；Kotlin 路径未动 | 移除 `.so`；开关默认关 |
| 退出条件 | 功能等价全绿；同输入对照达标/不达标均有明确记录 | Android 集成 Go/No-Go（**Go 需 0B+1a 双通过**） |
| 不通过处理 | **记录负结果**：1b 与阶段 2~5 冻结；保留 Kotlin 实现 | 同左 |

**1a 与真机依赖关系（第二轮审查问题2 的五问五答）**：

1. **没有真机，能否提前建立 host PoC？——能。** 1a 只需用户批准安装 rustup；无需真机、无需 NDK、无需阶段 0。
2. **1a 能证明什么？** ① 功能等价：金语料结果逐位一致（含异常类型）；② 同输入相对性能：Kotlin 与 Rust 消费同一份扁平快照的端到端对照（含快照构建+JNI+匹配+解码）；③ 快照协议与 IDL 的工程可行性；④ host 侧 JNI 编组成本量级（host FFI ≠ ART JNI，仅 ESTIMATED 参考）。
3. **1a 不能证明什么？** Android 端到端收益、Binder 成本占比、电量、ART/JIT 差异、真实设备树形、16KB/ABI 兼容、真机加载失败率——**全部 `NOT_MEASURED`，一律标 HOST_ONLY**。
4. **哪些决策必须等真机（0B）数据？** Binder 是否主要瓶颈的定级；Android 端到端 p95/电量结论；1b Go/No-Go；阶段 2~5 的任何 Android 侧推进。
5. **如何避免合成数据当 Android 依据？** 0A/1a 数据只允许出现在标注 HOST_ONLY 的章节；报告与评审不得把 host 数字外推为 Android 收益；1b 进入条件硬性要求 0B 在场（双门槛）。

**当前状态：1a `BLOCKED`（未安装 Rust，未获批准）；1b 另需 0B 真机基线 + NDK。快照布局沿用 `RUST-WHOLE-PROJECT-OPTIMIZATION-ROADMAP.md` §6-7 设计（64 字节节点记录）；该旧报告的 `skipad_*` 多函数 C ABI 已被本报告 §4.2“冻结探针 + nativeDispatch 两方法上限”取代（旧报告只读，以本报告为准）。**

### 阶段 2：核心计算模块迁移（默认关）

| 项 | 内容 |
|---|---|
| 进入条件 | 阶段 1b 通过；统一分发架构（§4）落地（`skipad-jni` 两方法面：冻结探针 + `nativeDispatch`） |
| 任务 | 逐模块（一次一个）：选择器编译 → 规则预过滤/索引 → 订阅 diff/合并 → 批量文本。每模块：录制语料 → Rust 实现 → gate → 开关（默认关） |
| 资源 | 同阶段 1b；增量构建复用缓存 |
| 测试 | 每模块结果一致性 100% + 现有 155 个 v8 测试全绿 + 回放语料 |
| 性能门槛 | 热路径模块：端到端 p95 ≥30%；冷路径模块（编译/diff）：订阅更新墙钟时间有可测改善（否则该模块保留 Kotlin——**允许不迁移**） |
| 兼容门槛 | 不改订阅格式/规则语义/升级逻辑；R8 keep 规则覆盖 JNI 类 |
| 安全门槛 | `Cargo.lock` 提交；`cargo audit/deny` 进 CI；License 逐项核对（项目 GPL-3.0-only，仅引入 MIT/Apache-2.0/BSD 等兼容依赖） |
| 回滚 | 模块级开关关闭 + 下一版移除；Kotlin 实现保留 ≥2 个大版本 |
| 退出条件 | 全部候选模块均有 gate 结论（通过迁移 / 不通过保留） |
| 不通过处理 | 该模块永久保留 Kotlin，记录原因，不视为失败 |

### 阶段 3：业务逻辑逐步 Rust 化

| 项 | 内容 |
|---|---|
| 进入条件 | 阶段 2 至少 2 个模块稳定运行 2 个正式版本（默认关状态下零回归） |
| 任务 | 低耦合业务模块：规则管理（A9）、配置处理、数据转换、部分只读存储逻辑（仅计算/校验部分，非 Room 本身） |
| 资源 | 同阶段 2；每模块独立 PoC+gate |
| 测试 | 每模块必须有可录制回放语料 + 异常路径覆盖；回归矩阵 |
| 性能门槛 | 该模块所属链路 p95 ≥30% 或明确资源收益（内存/CPU），否则保留 |
| 兼容门槛 | 用户数据结构零变更；设置/订阅/开关兼容 |
| 安全门槛 | Rust 不接触 Token/签名/更新链 |
| 回滚 | 模块开关 + 版本回退；发布版默认全关 |
| 退出条件 | 产出"哪些业务模块值得 Rust 化"的最终清单 |
| 不通过处理 | 保留 Kotlin（预计多数业务模块到此为止——业务逻辑迁移收益普遍 `HYPOTHESIS`） |

### 阶段 4：核心架构 Rust 化

| 项 | 内容 |
|---|---|
| 进入条件 | 阶段 3 完成；阶段 0B 基线显示匹配/规则决策确为可测瓶颈（重跑 0B 复核） |
| 任务 | Rust Core 承担"匹配+规则决策+调度决策"主链；Kotlin 收缩为：A11yService 入口、AccessibilityNodeInfo I/O、ActionPerformer、Compose UI、生命周期 |
| 资源 | 8GB+ RAM 构建机；完整测试矩阵（API 26~37、arm64/x86_64、16KB） |
| 测试 | 全量回归 + 长稳（24h 事件压测）+ 回退演练 |
| 性能门槛 | 端到端 p95/电量相对阶段 3 基线仍有可测改善；无内存泄漏（native heap 差值为零） |
| 兼容门槛 | 升级链/签名/包名/versionCode/用户数据全部不变 |
| 安全门槛 | 供应链审计 + SBOM 随 Release 发布 |
| 回滚 | 总开关一键回 Kotlin 全链（Rust 保留但旁路） |
| 退出条件 | Rust Core 在默认开启下稳定 ≥2 个正式版本 |
| 不通过处理 | 回退到阶段 3 形态（模块级 Rust），**这是可接受的稳定形态（仍在 A 方案演进范围内）** |

### 阶段 5：全 Rust 重构可行性评估（纯评估，不改码）

| 项 | 内容 |
|---|---|
| 进入条件 | 阶段 4 稳定运行；Android Rust 生态年度重评触发 |
| 任务 | 评估 §9 的 A/B/C 三方案：Rust Android UI（Compose 替代候选）、AccessibilityService Rust 绑定、生命周期、生态成熟度、维护成本 |
| 资源 | 调研为主；原型验证需独立沙箱 |
| 产出 | 评估报告 + 裁决（维持 A / B 立项 / C 原型启动——任一结论须附当期证据） |
| 退出条件 | 明确结论并归档 |
| 不通过处理 | 维持 A 方案为当前默认（预期默认结论；不等于永久放弃 B/C） |

---

## 4. 统一 Rust Core 架构设计

### 4.1 Crate 划分（一次设计，模块扩展不再改通信系统）

```text
skip-ad-v8/rust/                 # Cargo workspace（未来阶段 1b 引入）
├─ skipad-abi/       # IDL/错误码/版本常量（两侧生成源，无逻辑）
├─ skipad-ffi/       # 统一 dispatcher 实现（host 测试可直接调用，不经过 JNI）
├─ skipad-jni/       # 唯一 cdylib：JNI 胶水，仅编组，无业务
├─ skipad-selector/  # 阶段1：匹配内核
├─ skipad-rules/     # 阶段2：编译/预过滤/索引
├─ skipad-subs/      # 阶段2-3：diff/合并
├─ skipad-text/      # 阶段2：批量文本
└─ skipad-testkit/   # 回放/金语料/一致性工具（Kotlin 与 Rust 共用语料）
```

### 4.2 JNI 通信层：冻结探针 + 统一分发（两方法上限）

**修订（第二轮审查问题1）**：初稿“只暴露一个 native 方法”与随后列出的 5 个示例方法自相矛盾。本节统一为——**JNI 方法数量上限为 2**：一个语义永久冻结的 ABI 探针 + 一个统一数据分发入口；自检与 handle 创建/销毁全部作为保留元模块（`MODULE_META`）的操作走分发入口。真正的不变量是“**每扫描 ≤2 次跨语言调用、禁止逐节点 JNI、新增模块零新增 JNI 方法**”，而非字面“方法数=1”。

**探针为何必须独立于 dispatch（保留第二个方法的必要性论证）**：

1. **自举问题**：dispatch 的错误码/参数语义会随 ABI 版本演进；旧 `.so` 遇到新 Kotlin 时，若探针也走 dispatch，则无法安全判定“该 `.so` 是否可用”。冻结探针让加载期判定永远可靠。
2. **符号面收敛**：JNI 符号签名不匹配在部分 ART 版本上可能表现为 `UnsatisfiedLinkError` 之外的未定义行为；探针签名永不变化，把演进风险收敛到 `nativeDispatch` 一个符号上。
3. **成本**：探针仅在加载时调用一次，不在热路径，不违反跨语言调用纪律。

**Kotlin 侧（最终接口）**：

```kotlin
object RustNative {
    /** 冻结探针：签名与语义永不改变；加载后第一个调用，决定 nativeDispatch 是否可安全使用 */
    external fun nativeAbiVersion(): Int

    /** 唯一数据入口：所有模块的所有操作（含自检、handle 建删）一律经此分发 */
    external fun nativeDispatch(
        moduleId: Int, opId: Int, version: Int,
        input: ByteBuffer, output: ByteBuffer,
    ): Int  // 返回 SKIPAD_* 错误码；handle 等 OUT 值写入 output 缓冲区
}

// moduleId 0 = MODULE_META（保留元模块）：OP_SELF_TEST / OP_HANDLE_CREATE / OP_HANDLE_DESTROY
// 业务模块 ID/opId 由 IDL 单源生成（Kotlin object 常量 ↔ Rust const），禁止手写
```

**Rust 侧（伪代码，与 Kotlin 接口严格对应）**：

```rust
// skipad-jni —— 仅导出两个 #[no_mangle] 符号
const MODULE_META: u32 = 0;
const OP_SELF_TEST: u32 = 1;
const OP_HANDLE_CREATE: u32 = 2;
const OP_HANDLE_DESTROY: u32 = 3;

#[no_mangle]
pub extern "system" fn Java_..._nativeAbiVersion(_env: JNIEnv, _class: JClass) -> jint {
    SKIPAD_ABI_VERSION as jint            // 冻结常量；本函数行为永不改变
}

#[no_mangle]
pub extern "system" fn Java_..._nativeDispatch(
    env: JNIEnv, _class: JClass,
    module: jint, op: jint, version: jint,
    input: JByteBuffer, output: JByteBuffer,
) -> jint {
    // (1) Panic 边界：仅 panic=unwind 下有效（panic=abort 无法捕获，见 §4.4）
    let result = std::panic::catch_unwind(AssertUnwindSafe(|| {
        // (2) 全局 ABI 校验；唯一例外：HANDLE_DESTROY 幂等尽力执行（防泄漏）
        if version as u32 != SKIPAD_ABI_VERSION
            && !(module as u32 == MODULE_META && op as u32 == OP_HANDLE_DESTROY)
        { return SKIPAD_ERR_ABI; }
        // (3) 借用式访问：指针仅在本次调用内有效，禁止存储跨越调用（§4.5）
        let in_buf = unsafe { direct_buffer_as_slice(&env, &input)? };
        let out_buf = unsafe { direct_buffer_as_mut(&env, &output)? };
        // (4) 统一分发：元模块与业务模块共用一个入口
        match module as u32 {
            MODULE_META         => meta::dispatch(op, in_buf, out_buf), // 自检/handle 生命周期
            MODULE_SELECTOR     => selector::dispatch(op, in_buf, out_buf),
            MODULE_RULES | MODULE_SUBS | MODULE_TEXT => rules::dispatch(op, in_buf, out_buf),
            _ => SKIPAD_ERR_INVALID_MODULE,
        }
    }));
    match result {
        Ok(code) => code,
        Err(_) => SKIPAD_ERR_PANIC, // panic 原因由 panic hook 写线程本地 + 落日志
    }
    // (5) 返回后：Rust 不保留任何指向 Kotlin 缓冲区的指针（§4.5 “返回即无残留”）
}
```

- 每模块另有 `moduleVersion`（随 op 参数包传入），与全局 ABI 校验叠加，双保险。
- handle 创建：`MODULE_META/OP_HANDLE_CREATE`，handle 值（u64）写入 `output`；销毁：`OP_HANDLE_DESTROY`，幂等。
- Kotlin 侧 `RustBridge` 统一实现：加载→探针→自检→分发→错误映射→熔断计数；handle 句柄用 `AutoCloseable` 持有。

### 4.3 数据序列化与传输

沿用既有设计（`RUST-WHOLE-PROJECT-OPTIMIZATION-ROADMAP.md` §7-8）：扁平快照（`GKDS` 头 + 64 字节节点记录 + UTF-8 字符串池 + 子索引数组），经**直接 `ByteBuffer`（DirectByteBuffer）传递以避免 JNI 层二次拷贝**——这是“减少拷贝”，不是全链路零拷贝（不可避免拷贝点清单见 §4.5）；命中结果三元组数组容量协商。**统一约束：一次调用一批数据，禁止逐节点跨语言。**

### 4.4 错误码、Panic 边界与超时边界

```text
0    SKIPAD_OK
1    SKIPAD_ERR_ABI             # 全局 ABI 不匹配 → 永久禁用（HANDLE_DESTROY 例外：尽力销毁防泄漏）
2    SKIPAD_ERR_INVALID_MODULE  # 未知模块/操作或模块版本不符 → 本次回退
3    SKIPAD_ERR_INVALID_ARG     # 快照/参数非法或输入超上限 → 本次回退
4    SKIPAD_ERR_CAPACITY        # 输出容量不足 → 扩容重试一次
5    SKIPAD_ERR_TIMEOUT         # 步数预算超限（合作式）→ 本次回退 + 计入熔断
6    SKIPAD_ERR_PANIC           # catch_unwind 捕获 → 熔断（连续 3 次永久禁用）
7    SKIPAD_ERR_INTERNAL
```

**Panic 边界（修订：第二轮审查问题3）**：

- 组合约束：**`panic = "unwind"`（含 release profile）+ FFI 边界 `std::panic::catch_unwind`**；panic hook 把原因写入线程本地并落日志，不跨 FFI 传字符串。
- **不可承诺项（如实声明）**：`catch_unwind` 对 `panic=abort` **无效**——abort 直接终止进程，任何机制都无法捕获。因此 Cargo profile 强制 unwind，且 CI 增加断言（校验构建配置与产物 panic 策略），防配置漂移悄悄切到 abort。
- 体积代价：unwind 相对 abort 略增 `.so` 体积（ESTIMATED ~几十 KB）——为“优雅回退”支付的固定成本。
- Core 内部约定不显式 panic（一律返回错误码）；panic 即实现缺陷，走熔断。

**超时边界（修订：第二轮审查问题3）**：

- 机制为**合作式（cooperative）步数预算**：每处理 N 个节点/字符检查一次 `Instant::now()`，超预算返回 `ERR_TIMEOUT`。
- **不是强制抢占**：单次长时间运行的操作（一次大正则匹配、一段超长字符串处理）在两个检查点之间**无法被打断**，实际耗时可能超出预算。
- 因此超时不是唯一防线，**输入上限是一级防线**：节点数/字符串池/子索引数硬上限（快照头携带、Rust 校验、超限 `ERR_INVALID_ARG`）。
- **正则与复杂计算的独立限制**：模式长度上限（沿用产品既有选择器 ≤256 约束）、编译后复杂度上限、单次匹配输入长度上限；关系算子全树展开同样按“输入上限 + 步数预算”双层设防。
- **不采用**看门狗线程/SIGALRM 式强制抢占：跨线程取消进行中的 JNI 调用不可行且危险；超时语义止于“合作式 + 上限拒绝”，文档不得承诺硬实时。

### 4.5 线程、内存所有权与生命周期（修订：第二轮审查问题3/问题5）

**线程安全**：`nativeDispatch` 同步执行于调用线程；Core 内部默认单线程；禁止缓存 `JNIEnv*` 或跨线程使用；后续如需并行（rayon）仅限 Core 内部且不触碰 JNI。

**内存所有权表**：

| 资源 | 归属 | 说明 |
|---|---|---|
| 输入快照/输出 `ByteBuffer` | Kotlin（DirectByteBuffer 池） | Rust 仅在调用期间**借用**；返回后不持有任何指向它的指针 |
| 规则集 handle 表 | Rust（opaque u64 → 内部结构） | 创建/销毁经 `MODULE_META`；Kotlin 持句柄值，不解释内容 |
| 调用内临时内存 | Rust arena | 调用结束整体释放；除 handle 内容外无跨调用 Rust 堆残留 |
| 节点缓存/用户数据/Android 对象 | Kotlin | Rust 一律不持有 |

**“返回即无残留”规则**：`nativeDispatch` 返回前必须保证——① 无任何 Rust 结构存储指向 Kotlin 缓冲区的指针/引用（借用作用域=调用期；列入代码审查清单）；② arena 已释放（panic 路径经 `catch_unwind` 后同样清理）；③ handle 计数与 `Debug.getNativeHeapAllocatedSize` 差值进 CI 泄漏断言。

**拷贝点清单（诚实口径：设计目标是“减少拷贝”而非全链路零拷贝；下表“不拷贝”项在实测验证前均为设计目标，标注 NOT_MEASURED）**：

| 环节 | 是否拷贝 | 说明 |
|---|---|---|
| Binder 读属性 → Java String → UTF-8 编码入池 | **拷贝（不可避免）** | 快照构建期固有成本，计入 1a/1b 端到端计时 |
| DirectByteBuffer → Rust `&[u8]` | 不拷贝（前提：Direct；NOT_MEASURED） | 误用堆 ByteBuffer 时 JNI 会整块复制——桥接层强制 `isDirect` 断言 |
| Rust 内部按偏移访问字符串 | 不拷贝（NOT_MEASURED） | 借用 UTF-8 切片，按字节语义处理（见正则兼容策略） |
| 命中写入 output | 不拷贝（NOT_MEASURED） | 直接写 int 三元组 |
| 命中解码 → Kotlin 对象（ResolvedRule 等） | **拷贝（不可避免）** | 少量对象构造 |

**handle 生命周期**：订阅更新/进程退出时销毁；先建新后销毁旧（避免在用释放）；destroy 幂等；handle 表容量上限 + 泄漏审计进测试断言。

**状态口径（修订问题5）**：“Core 无状态”指**不持有用户数据状态与 Android 对象**；受控派生状态（已编译规则集等）仅存在于 Rust 拥有的 handle 内、可随时由 Kotlin 输入完整重建、不落盘——文档不得再表述为绝对“无状态”。

**熔断与回退**：错误计数与自动禁用规则见 §4.6。

### 4.6 回退 / 一致性 / 开关 / 回滚 / 自动禁用

| 机制 | 设计 |
|---|---|
| 加载失败回退 | `try/catch UnsatisfiedLinkError` → 本次进程内永久禁用，延迟到首次匹配时加载（不进启动路径） |
| 自检 | 加载后先调 `nativeAbiVersion()` 探针，再走 `MODULE_META/OP_SELF_TEST` 固定向量；任一失败禁用 |
| 结果一致性 | 影子模式（shadow）：开关开启后前 N 个版本可双跑对比（仅日志，不改行为）；金语料 = 真机录制快照 + 现有 155 个测试派生 |
| 模块级开关 | 每模块独立持久化开关，**默认全关**；仅诊断页可开 |
| 模块级回滚 | 关开关即回 Kotlin；Kotlin 实现保留 ≥2 个大版本 |
| 模块级独立回退 | 每模块的开关/熔断/回退**彼此独立**（同一 dispatch 入口按 moduleId 隔离状态与熔断计数）；禁用 A 模块不影响 B 模块 |
| 性能退化自动禁用 | 熔断器：连续 M 次 `ERR_TIMEOUT`/`ERR_PANIC`/结果不一致，或 p95 超基线 120% → 自动禁用并写诊断 |

### 4.7 架构图

```mermaid
flowchart TB
  subgraph KL["Kotlin 平台层（保留）"]
    S["A11yService"]
    H["AndroidMatchHost 调度"]
    Q["A11yQueryContext 节点I/O+快照"]
    X["ActionPerformer"]
    U["Compose UI"]
  end
  subgraph JB["RustBridge（唯一 JNI 面）"]
    L["加载/探针/自检/熔断"]
    D["nativeDispatch 统一分发"]
    T["handle 表/缓冲池"]
  end
  subgraph RC["Rust Core workspace"]
    M1["skipad-selector"]
    M2["skipad-rules"]
    M3["skipad-subs"]
    M4["skipad-text"]
    F["skipad-ffi 预算/panic 隔离"]
  end
  S-->H-->Q
  Q -->|"GKDS 快照"| L --> D --> F
  F --> M1 & M2 & M3 & M4
  D -->|"hits/错误码"| T --> Q --> X
  L -.->|"失败/不一致/退化 → 回退 Kotlin"| Q
```

### 4.8 反模式清单（每模块扩展时逐条核对）

| 反模式 | 对策 |
|---|---|
| JNI 过频 | 两方法上限（冻结探针 + `nativeDispatch`）；每扫描 ≤2 次跨语言调用；新增模块只扩 IDL，禁止私开 native 方法 |
| 大量复制 | 直接 ByteBuffer + 偏移量访问减少 JNI 层拷贝（快照构建/UTF-8 编码/命中解码是不可避免拷贝点，见 §4.5 清单）；禁止每节点 String 跨界转换 |
| Rust 内存泄漏 | arena + “返回即无残留”规则 + handle 上限 + CI 泄漏断言 |
| 生命周期不一致 | Core 不持有用户数据状态（受控派生状态仅 handle 内、可重建）；handle Kotlin 侧独占 |
| Panic 杀进程 | 强制 panic=unwind + `catch_unwind` + `ERR_PANIC` + 熔断；CI 断言 panic 策略（abort 下 catch_unwind 无效） |
| ABI 行为不一致 | 版本矩阵 + 自检向量 + 影子比对 |
| 新旧接口不兼容 | IDL 单源 + semver + 双侧同版本发布 |

---

## 5. 长期兼容与安全要求

| 项 | 要求 | 等级 |
|---|---|---|
| Android API 26+ | `.so` 不得引入 >26 的 libc 符号；26/28/34/35 全测 | VERIFIED 基线（minSdk=26） |
| arm64-v8a / x86_64 | 与现 abiFilters 一致，不因 Rust 减少现有 ABI | VERIFIED |
| ARM32 | **建议不新增**：现发布线从未含 armeabi-v7a；新增即双倍 `.so` 体积与测试矩阵；仅当用户明确要求 | VERIFIED 现状 + 建议 |
| 16KB Memory Page | NDK r28+ 编译；未压缩 + 16KB 对齐（`llvm-objdump`/`check_elf_alignment.sh`）；**冲突点：现 `useLegacyPackaging=true` 须改 false 或论证兼容**；本项目走旁加载（非 Play），但 Android 15+ 16KB 内核设备仍要求运行时对齐 | VERIFIED 配置 + 官方要求（developer.android.com/guide/practices/page-sizes） |
| JNI/NDK 版本兼容 | NDK r28/r30 固定、cargo-ndk 固定、rust-toolchain.toml 固定；升级单独走版本 | CODE_EVIDENCE |
| v7→v8 升级链 | 包名/签名/versionCode 单调全不变；Rust 不触碰任何升级语义 | VERIFIED |
| applicationId | `com.zai.adshield` 永不改 | VERIFIED |
| 签名证书 | 官方 keystore 不动（指纹 `05ada6e3…86f79` 为公网可见基线）；**禁止在任何文档/提交输出密钥口令** | VERIFIED |
| versionCode | 沿用递增守卫（release-build.sh 闸4c） | VERIFIED |
| v2.1.x 旧版本 | 更新链（latest.json 多镜像）、六通道 SHA、自动更新全部不动 | VERIFIED |
| 用户数据迁移 | Rust 无状态零迁移；回滚后状态一致 | 设计约束 |
| GitHub Release / APK 校验 | 发布流程仅**追加** `.so` SHA-256 与 SBOM 步骤，不重构 | 建议 |
| 回滚 | 开关默认关；下一版可整体禁用；Kotlin 永久保留 | 设计约束 |
| R8/ProGuard | JNI 桥类 + native 方法名 keep 规则；**release 混淆构建必须实测**（R8 重命名会断 JNI） | CODE_EVIDENCE |
| 供应链安全 | `Cargo.lock` 提交 + `--locked`；`cargo audit`/`cargo deny` 进 CI；依赖最小化（regex 族 + jni 起步）；可复现构建（SOURCE_DATE_EPOCH） | 建议 |
| Rust crate 依赖审计 | 每版本 release 前跑审计并归档；新依赖逐个批准 | 建议 |
| License 合规 | 项目 GPL-3.0-only；仅引入 MIT/Apache-2.0/BSD 等 GPL 兼容 crate；逐项登记 | CODE_EVIDENCE（LICENSE 实测） |
| SBOM | `cargo cyclonedx`/`cargo auditable`，随 Release 证据档发布 | 建议 |

---

## 6. 资源与构建策略

### 6.1 任务分层（A~E）

| 层 | 任务 | 环境要求 | 当前可做？ |
|---|---|---|---|
| A：当前免费沙箱 | 只读研究、host PoC（若用户批准装 Rust；估算磁盘 2~3.5GB、内存 0.8~1.5GB、`-j1`） | 2 核/4GB/7.4G 盘 | 研究已做；PoC `BLOCKED` 待批准 |
| B：更高内存环境（≥8GB RAM 或 4GB+Swap） | Android 单 ABI cargo-ndk 构建、Gradle+Cargo 串行全链 | 8GB RAM | 否 |
| C：需 SDK/NDK | 任何 Android `.so`、16KB 检查、APK 集成、R8 release 实测 | NDK r28/r30 + cmdline-tools | 否（未安装） |
| D：必须真机 | 阶段 0 基线、API 26/28/34/35 加载、16KB 设备、性能/电量回归、长稳 | 真机 + adb | 否（无设备） |
| E：其他计算机 | 完整发布构建（多 ABI）、CI、SBOM/审计流水线 | 独立构建机 | 否 |

### 6.2 构建措施

| 措施 | 内容 | 等级 |
|---|---|---|
| Cargo jobs=1 | `CARGO_BUILD_JOBS=1`；`codegen-units=16` 降单 CGU 内存 | 建议（ESTIMATED 收益） |
| Gradle/Cargo 串行 | 同机禁并行；切换前后杀掉 Gradle 与 Kotlin 编译 daemon（`pkill -9`，见 `release-build.sh:60-67` 既有低内存配方）；Gradle `-Dorg.gradle.workers.max=1`、Kotlin in-process | VERIFIED 既有配方 |
| 增量编译/缓存 | Cargo 增量默认开；`target/`、`~/.cargo/registry`、`~/.gradle` 缓存卷；**注意：Rust 依赖变更会使 Gradle 缓存链失效，需在 CI 显式分层** | 建议 |
| 磁盘预算 | A 层 ~3.5GB / B 层 ~6GB / C 层 8~12GB（ESTIMATED，NDK r30 Linux zip 实测 738,633,529 字节为唯一硬数） | 混合 |
| 峰值内存 | A 0.8~1.5GB / B 1.5~2.5GB / 完整发布 3~4GB（ESTIMATED；既有硬证据：Gradle 1500m 配方在 4GB 沙箱实测 OOM） | 混合 |
| Swap | 环境允许时 ≥4GB + 低 swappiness；当前沙箱禁改 | 建议 |
| 单 ABI 验证 → 多 ABI | 先 aarch64，再 x86_64，ARM32 仅按需 | 建议 |
| Debug/Release | Debug（快速迭代、溢出检查开）**禁止用于性能结论**；Release（opt-level、strip；LTO 视体积/内存权衡）用于一切测量与发布 | 纪律 |

---

## 7. 阶段验收门槛汇总

| 门槛 | 阶段0 | 阶段1 | 阶段2 | 阶段3 | 阶段4 |
|---|---|---|---|---|---|
| 端到端 p95 ≥30% | 0B 建立基线（0A 仅 HOST_ONLY 对照） | 1a：同输入端到端（快照构建+JNI+匹配+解码，HOST_ONLY）；1b：真机端到端（对照 0B） | 热路径模块必须；冷路径按墙钟 | 必须或明确资源收益 | 相对阶段3 基线仍可测 |
| 峰值内存 ≤+20% | 测量 | 必须 | 必须 | 必须 | 必须 + 零泄漏断言 |
| 结果一致性 100% | — | 必须（含异常类型） | 必须 | 必须 | 必须 + 影子双跑 |
| JNI ≤2 次/扫描 | — | 必须 | 必须 | 必须 | 必须 |
| 16KB 对齐 | 测量现状 | 1b 必须 | 必须 | 必须 | 必须 |
| API 26 加载 | — | 1b 必须 | 必须 | 必须 | 全矩阵 |
| 行为/电量不退化 | 0B 基线 | 1a 无法测电量（如实标 HOST_ONLY）；1b 真机必须 | 必须 | 必须 | 必须 + 24h 长稳 |
| 回退演练 | — | 必须人为触发 | 必须 | 必须 | 总开关一键回退 |
| 供应链/License/SBOM | — | 依赖清单 | 审计进 CI | 审计 | SBOM 随 Release |

**裁决纪律：任一门槛不通过即保留 Kotlin 实现；禁止为完成迁移目标而强行替换或降门槛。**

> **HOST_ONLY 纪律（第二轮审查新增）**：0A/1a 的一切数据必须标注 HOST_ONLY；Android 端到端结论、1b Go/No-Go、Binder 瓶颈定级只能以 0B 真机数据为依据——禁止用合成/host 数据外推 Android 收益。

---

## 8. 风险表

| # | 风险 | 级别 | 缓解 |
|---|---|---|---|
| R1 | Binder/节点读取才是真瓶颈，匹配 Rust 化收益为零或为负 | 高（`HYPOTHESIS`） | 阶段 0B 先测；阶段 1a 以证伪为目标；负结果即停 |
| R2 | 快照构建成本吃掉全部收益 | 高（ESTIMATED） | 端到端计时含快照构建；门槛 30% 兜底 |
| R3 | Java 正则语义（lookaround/backreference）无法在 Rust 复刻 | 高（CODE_EVIDENCE：`RegexCompiler.jvm.kt:6` 用 `java.util.regex`） | 选择器分类 + 整体回退，不做部分支持 |
| R4 | 16KB 对齐与 `useLegacyPackaging=true` 冲突 | 中（VERIFIED 配置事实） | 切未压缩前不集成；APK 体积影响评估 |
| R5 | R8 混淆破坏 JNI 符号 | 中（CODE_EVIDENCE 通用风险） | keep 规则 + release 构建实测 |
| R6 | 4GB 无 Swap 构建机 OOM | 高（VERIFIED 历史事故：1500m 配方 OOM） | 串行 + jobs=1 + 分层环境 |
| R7 | Rust panic 杀进程 / 内存泄漏 | 低~中 | catch_unwind + 熔断 + arena + 泄漏断言 |
| R8 | 恶意订阅构造超大树/超长选择器 DoS | 中（CODE_EVIDENCE：选择器 256 上限、Json5 深度 64 已有防线） | 快照上限 + 步数预算 + 模糊测试 |
| R9 | 双语言维护成本长期上升 | 高（ESTIMATED） | 默认止于 A 方案形态（扩大须逐模块证明收益）；每模块“必须证明收益”纪律 |
| R10 | v7/v8 升级链被破坏 | 高影响低概率 | 红线清单 + 发布闸不改 |
| R11 | 历史报告误导决策（v2.1.46 冲突） | 中（VERIFIED 已发生） | UNVERIFIED_HISTORICAL 标记；一切以实测为准 |
| R12 | 团队无 Rust 经验 | 高（UNKNOWN） | PoC 规模最小化；文档化；不设为发布前置 |
| R13 | 依赖供应链（crate 漏洞/License） | 中 | `Cargo.lock`+audit+deny+SBOM+最小依赖 |
| R14 | ABI 漂移 | 中 | IDL 单源 + 版本矩阵 + 双侧同发 |
| R15 | 阶段 4 大改引入行为回归 | 高 | 默认关 + 影子 + 可回退到阶段 3 形态 |
| R16 | 把估算当实测（决策失真） | 高（流程风险） | 证据标签纪律；评审检查 |
| R17 | 两个极端：强行推进全 Rust 化 / 提前永久放弃 B·C | 中（流程风险） | §9 演进框架 + 年度重评 + C 立项五重验证闸门 |
| R18 | Host/合成数据被误用作 Android 结论（第二轮审查新增） | 高（流程风险） | HOST_ONLY 标注纪律 + 1b 双门槛（0B+1a）+ 评审检查 |

---

## 9. 全 Rust 重构可行性判断（A/B/C 演进终裁；修订：第二轮审查问题4）

**演进框架**：A 不是永久上限，而是**当前默认架构**。完整路线：当前 A →（阶段 2~4）中期逐步扩大 Rust Core、减少 Kotlin/Java 业务代码 →（阶段 5 立项候选）远期研究 B → 长期探索 C。**“当前不推荐实施 B/C” ≠ “未来永远不允许评估”**；也不能因存在长期目标就强行迁移——任何扩大都必须通过对应阶段门槛与 §7 验收。

| 方案 | 定位 | 判断与依据 |
|---|---|---|
| **A：Rust 核心 + Kotlin 平台层** | **当前默认架构**（阶段 1~4 实施形态） | 可行（CODE_EVIDENCE：gkd-selector 经 `NodeAdapter` 已平台解耦；平台层是 Java API 无法替代——官方 JNI 文档明确跨语言编组非平凡） |
| **B：Rust 核心 + 极薄 Kotlin/Java 适配层** | **远期研究目标**（阶段 5 立项候选） | 当前前提不成立：AccessibilityService 必须是 Java/Kotlin 子类、Compose 无成熟 Rust 等价，“极薄”名不副实（HYPOTHESIS）；年度重评确认无障碍绑定 + UI 生态成熟后才立项 |
| **C：整个 Android 应用完全 Rust 化** | **长期探索方向（不提前永久放弃）** | 当前不可行不推荐（CODE_EVIDENCE/HYPOTHESIS：Compose 42,935 行无等价迁移路径；Rust Android UI 候选未见生产级“无障碍驱动后台应用”先例）。持续年度重评，**须过五重验证才允许立项** |

**C 方案立项五重验证（缺一不可）**：

1. **生态**：Rust Android UI（android-activity + egui/iced/Dioxus/Slint 等）出现生产级“无障碍驱动后台应用”先例；
2. **Android API**：AccessibilityService 的 Rust 宿主/绑定可在 API 26+ 稳定运行并经受系统级行为验证；
3. **UI**：能以可接受成本等价重建 42,935 行 Compose UI（或用户明确接受功能降级）；
4. **无障碍服务**：事件/手势/特权三通道在 Rust 宿主下与 Kotlin 版行为一致（真机矩阵）；
5. **实际原型**：先做**独立原型**（不侵入 Skip-Ad 主线）验证 1~4，通过后才允许讨论主线重构。

**年度重评机制**：每年一次（或 Rust Android 生态重大事件触发）重评上表三项并更新本节；结论可为“维持 A / B 立项 / C 原型启动”，但**必须附当期证据，不得沿用上一年判断**——同时防两个极端：强行推进与提前放弃。

---

## 附录 A：证据索引（关键命令与源码位置）

- 环境与 Git：§1.1-1.2 全部命令为只读实测（`git rev-parse/status/tag/cat-file/rev-list`、`free`/`df`/`nproc`/`cgroup`、`java -version` 等）
- 发布线：`scripts/release-build.sh:26,33,60-67`；`skip-ad-v8/gkd-android/build.gradle.kts:25,33,120`；`skip-ad-v8/build.gradle.kts:375-390`；`android-app/AndroidManifest.xml:3-5`
- 热路径：`A11yService.kt:102-115`；`AndroidMatchHost.kt:234-371,1130-1235`；`A11yQueryContext.kt:63-156,183-313`（TTL `:69`）；`RuleQuery.kt:26-80`；`MatchTimingPolicy.kt:7,30,41`；`MatchLatencyStats.kt`；`MatchNodeMetrics.kt`；`AndroidMatchBenchmark.kt`
- 基准与优化档案：`scripts/bench-language/results/bench_results.json`（合成基准，遗留引擎口径）；`docs/CHANGELOG.md`（fused DFS 计数）；`docs/OPTIMIZATION-v7.8.0.md`；`reports/latency-v2145-fix/REPORT.md`（**UNVERIFIED_HISTORICAL 遥测引用**）
- 外部：developer.android.com（perf-jni、page-sizes、NDK 下载 r30 zip 738,633,529 字节）；fast-anything v3.1.0（Android profile 已移除）；rust-anything v6.1.0（Kotlin=Tested，无真实项目运行）；rustup profiles（minimal=rustc+rust-std+cargo）

## 附录 B：本轮未执行事项

未修改任何源码/配置/规则/签名；未安装任何软件；未执行构建/测试/清理；未执行任何 Git 写操作；未触碰 GitHub/Gitee/Release/Issue/CDN；未覆盖既有报告（写入前三文件均确认不存在）。本轮新增产物仅本报告及配套交接两文档；**同日第二轮质量审查修订仅改动本报告与两份配套交接文档（含外部副本），未触碰其他任何文件**。
