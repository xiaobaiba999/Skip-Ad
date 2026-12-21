# Skip-Ad Rust 优化可行性专项审计

> 审计日期：2026-12-18（Asia/Shanghai）
> 审计对象：`/home/z/my-project/Skip-Ad`
> 审计性质：**纯审计，不实施**。本轮未安装 Rust/NDK/Cargo，未执行 Rust 编译，未修改业务源码、Gradle、Manifest、版本号、订阅规则、签名、发布配置，未切换分支、未提交、未推送、未触碰 GitHub/Gitee/Release/CDN/Issue。
> 结论口径：PASS / FAIL / BLOCKED / NOT_RUN / NEED_MORE_EVIDENCE 五词严格区分；无实测数据处明确标注“估算”或 NEED_MORE_EVIDENCE。

---

## 0. 审计基线与结论摘要

### 0.1 发布代码判定（先纠正一个关键前提）

仓库内存在两套 Android 源码，必须先分清哪套在发布：

| 目录 | 语言/构建 | 是否发布 | 证据 |
|---|---|---|---|
| `skip-ad-v8/` | Kotlin 2.4.21 + Gradle 9.8.2 + Compose + GKD 引擎分叉 | **是，当前发布线** | `scripts/release-build.sh` 唯一发布入口 `cd "$ROOT/skip-ad-v8"` 后执行 `./gradlew :gkd-android:assembleGkdRelease`；`gkd-android/build.gradle.kts:25` `applicationId = "com.zai.adshield"`；`dist/adshield-v2.1.45.apk` 内含 `assets/composeResources/li.gkd.app.resources/...`、`li.gkd.android` 命名空间产物 |
| `android-app/` | Java 8 + `aapt2/javac/ECJ + d8 + apksigner`，无 Gradle | **否，7.x 遗留线** | `android-app/README.md` 自述“纯 Java、零第三方依赖、约 61KB”；`scripts/release-build.sh:33` 仅把它当 keystore 来源（`android-app/keystore/adshield.keystore`）；`dist/` 最新正式包是 v2.1.45（4,314,873 字节），与 `android-app` 的 KB 级产物不是同一体系 |

因此：

- 用户点名的 `tryScan`、`RuleEngine.matchAll`、`AdDecisionCore.walk` 位于 **遗留 Java 线**，不是当前发布包的运行路径；它们仍是有效的“引擎历史参照”和基准测试模型（`scripts/bench-language` 的 `Bench.java` 正是按这套规则写的）。
- 当前发布包的真实热路径是 **`skip-ad-v8` 的 `A11yService → AndroidMatchHost → A11yQueryContext → gkd-selector`**。本报告以 v8 为主、Java 线为对照，两者都给出源码位置与调用频率证据。

### 0.2 仓库与发布状态（实测，未改动）

| 项 | 实测值 |
|---|---|
| 分支 / HEAD | `main` / `445585383b75e9cf87240ea58760315de6be7fe2` |
| 与远程关系 | `main 44558538 [origin/main: ahead 3]` |
| 工作树 | **不干净（预先存在，本轮未触碰）**：`2,700` 个 `M` + `13` 个 `D`；`git diff --summary` 中 `2,700` 条为 `mode change 100644 => 100755`（集中在 `.agents/skills/`），`191` 个文件有非零行变化，`13` 个文件被删除 |
| tag | 本地 tag 最高到 `v2.1.45`；`git describe` = `v2.1.45-5-g44558538`；**未发现 `v2.1.46` tag** |
| dist | `dist/adshield-v2.1.45.apk` 4,314,873 字节；`dist/latest.json` 仍写 `versionName: 2.1.43`（与 dist 内 v2.1.45 包不一致，属预先存在的清单滞后，本轮未修改） |
| 发布状态 | 本轮未执行任何推送/Release/CDN/Issue 操作；上述状态仅记录，不修正、不清理 |

> 说明：当前工作区未发现 `v2.1.46` tag，也不存在 `v2.1.46` APK；`dist/` 最新正式包为 v2.1.45。本报告只记录当前可观测事实，不推断原因，也不补建 tag 或产物。

### 0.3 结论摘要（先给答案）

1. **现在不建议为“性能”引入 Rust。** 当前发布包的热路径成本主体是 **AccessibilityNodeInfo 的 Binder 读取与事件调度**，不是 CPU 规则匹配；规则匹配本身是微秒级，而事件面节流是 80~800ms 级，二者相差 4~5 个数量级。Rust 无法跨越 Binder 边界，若要把匹配搬进 Rust，必须先在 Java 侧把整棵树快照成数组，而快照构建本身就是原有 Binder 成本，Rust 只能优化其中的 CPU 部分，净收益很可能为负。
2. **第一个 PoC 只应做 host 侧算法对照**：`gkd-selector` 匹配内核 + 扁平节点快照，跑在 x86_64 Linux JVM 上，不接 Android、不碰 `AccessibilityNodeInfo`。Json5、`RuleEngine` 遗留匹配器、逐节点文本处理都不值得迁移。
3. **当前沙箱能做 host-only PoC，但不能做 Android PoC。** host-only 需要用户批准安装 rustup minimal（估算 1~1.5GB）+ 约 1~2GB `target`，并以 `-j1` 串行编译；Android PoC 需要 NDK（r30 Linux zip 实测 738,633,529 字节，安装后更大）+ Android Rust target + 更多磁盘与内存，当前 7.4GB 可用磁盘 / 4GB cgroup 内存没有安全余量。
4. **应先做 Kotlin/调度层优化**：用仓库已有的 `AndroidMatchBenchmark` 实测每次扫描的 Binder 事务数与节点读取数，继续压缩节点读取（v8 的 fused DFS 已把 child 调用减半），用真机遥测校准缓存 TTL/地板，而不是先换语言。

---

## 1. 当前沙箱资源实测

### 1.1 实测命令与输出

全部为只读命令，未安装、未编译、未改配置。

| 项 | 命令 | 实测输出 |
|---|---|---|
| CPU 核数 | `nproc` / `lscpu` | `2`；Intel Xeon（KVM），2 核 2 线程，L2 2MiB，L3 504MiB |
| 物理内存 | `free -h` / `/proc/meminfo` | 总 `3.9Gi`；已用 `459Mi`；可用 `3.5Gi`；`MemTotal=4,138,560 kB`，`MemAvailable=3,664,488 kB` |
| Swap | `swapon --show` / `/proc/meminfo` | **无 Swap**；`SwapTotal=0 kB`，`SwapFree=0 kB` |
| cgroup 内存限制 | `/sys/fs/cgroup/memory/memory.limit_in_bytes` | `4,294,967,296` 字节 = **4 GiB**（cgroup v1；v2 的 `memory.max` 同值） |
| cgroup 当前用量 | `/sys/fs/cgroup/memory/memory.usage_in_bytes` | `1,659,539,456` 字节 ≈ 1.54 GiB（审计时刻，含系统进程） |
| 磁盘 | `df -h /` | 总 `9.9G`；已用 `2.0G`；可用 `7.4G`；使用率 21% |
| inode | `df -i /` | `655,360` 总数，`11,470` 已用，使用率 2% |
| 仓库占用 | `du -sh Skip-Ad` | `599M` |
| `.git` 占用 | `du -sh .git` | `350M` |
| Gradle 缓存 | `du -sh ~/.gradle` | **不存在**（`no ~/.gradle`） |
| Maven 缓存 | `du -sh ~/.m2` | 不存在 |
| Rust 缓存 | `du -sh ~/.cargo ~/.rustup` | 不存在 |
| v8 项目构建缓存 | `du -sh skip-ad-v8/.gradle skip-ad-v8/build` | `6.4M` / `820K` |
| JDK | `java -version` | OpenJDK `21.0.13.1`（2026-11-17），64-Bit Server VM |
| javac | `javac -version` | **不存在**（当前是 JRE 形态；`/usr/lib/jvm` 下无 `bin/javac`） |
| ECJ 回退 | `ls /home/z/android-tools/ecj.jar` | **不存在**（`build.sh` 的 ECJ 回退路径在本沙箱也不可用） |
| 历史工具链 | `ls /home/z/android-sdk /home/z/android-tools /home/z/bench-tools` | **三个目录均不存在**（项目 Skill/脚本引用的路径在本沙箱已失效） |
| Gradle | `gradle --version` | **不存在**；项目内也没有 `gradlew` |
| Android SDK | `ANDROID_HOME` / 常见目录 | **未设置、未安装**（`/opt/android-sdk`、`~/Android/Sdk` 等均不存在） |
| NDK | `/opt/android-sdk/ndk` | **不存在** |
| Rust | `rustc/cargo/rustup --version` | **三者均不存在** |
| C 编译器 | `gcc --version` | `gcc 14.2.0`（Debian） |
| clang | `clang --version` | **不存在** |
| overcommit | `/proc/sys/vm/overcommit_memory` | `0`（启发式） |
| 打开文件上限 | `ulimit -n` | `1024`（偏低，但本轮不调整） |

### 1.2 五个重点问题的直接回答

**Q1：目前最多可以安全使用多少编译内存？**

- 实测硬上限是 cgroup 的 **4 GiB**，且 **无 Swap**；超过即 OOM kill，没有换页缓冲。
- 单个小型 Rust crate 以 `-j1` 编译，估算峰值 **0.8~1.5 GiB**（未实测，Rust 未安装，标注估算）。
- 但 Gradle 侧已有硬证据：`scripts/release-build.sh` 明确记录 **1500m 在 4GB 沙箱 OOM 实测**，因此发布配方压到 `-Xmx1300m -XX:MaxMetaspaceSize=640m`，并 `pkill -9 GradleDaemon|KotlinCompileDaemon` 后再构建；`skip-ad-v8/gradle.properties` 还配置了 Kotlin daemon `-Xmx800m -XX:MaxMetaspaceSize=384m`。四项配置相加约 **3.1GB**（1300+640+800+384MB），已经接近 4GB cgroup 的边界。
- 结论：**安全可用编译内存应按 1.5~2GB 规划单个 Rust 任务；绝不能与 Gradle/Kotlin daemon 同时运行。** 这不是“建议”，是当前 4GB 无 Swap 环境下的 OOM 边界。

**Q2：是否有足够磁盘空间容纳 Rust target？**

- 当前可用 `7.4G`。
- host-only PoC（仅 `x86_64-unknown-linux-gnu`、单 crate、`debug=0`、无 LTO）估算 `target` 1~2GB，rustup minimal 估算 1~1.5GB，合计 2~3.5GB，**可行但余量一般**。
- Android PoC 还需要 NDK（官方 r30 Linux zip 实测 738,633,529 字节，解压安装后通常数 GB）+ Android Rust target（估算 ~1GB）+ Gradle 缓存，合计很可能超过 7.4GB，**不可行**。
- 结论：**磁盘只够 host-only PoC；Android PoC 需要先扩容。**

**Q3：Gradle 和 Rust 同时运行是否存在 OOM 风险？**

- **存在，且是高风险。** 4GB cgroup + 0 Swap；Gradle daemon 配置 1300m heap + 640m metaspace，Kotlin daemon 800m heap + 384m metaspace；Rust 编译再占 0.8~1.5GB。三者叠加超过 4GB 是确定性事件，不是概率事件。
- 必须串行：先 `pkill` Gradle/Kotlin daemon，再单独跑 Cargo；或先跑 Cargo，再跑 Gradle。禁止并行。

**Q4：是否适合单任务、单 ABI 编译？**

- **适合，而且是唯一可行方式。** 2 核 CPU 本身也不适合高并行；Rust 侧应 `CARGO_BUILD_JOBS=1`（或 `cargo build -j1`），只编译一个目标三元组（host PoC 选 `x86_64-unknown-linux-gnu`；Android PoC 只选 `aarch64-linux-android`）。
- 单 ABI 会牺牲最终 APK 的覆盖面，但 PoC 阶段的目标是验证算法收益，不是发布；正式发布阶段再补 ABI（见 §7 的 C 方案）。

**Q5：当前环境是否需要先增加 Swap 或调整并行度？**

- **需要调整并行度（必须），Swap 本轮不允许增加。** 当前无 Swap，任何内存尖峰都直接 OOM；在不能加 Swap 的前提下，只能用 `-j1`、限制 codegen 并行、关闭 LTO、`debug=0`、`strip` 来压峰值。
- 若未来允许加 Swap，建议至少 4GB，并保持 `vm.swappiness` 低值；但 Swap 会拖慢编译，不能替代内存规划。
- 本轮未执行 `swapon`、未改 `ulimit`、未改 cgroup，符合审计限制。

---

## 2. Skip-Ad 性能热点清单

### 2.1 先给结论：瓶颈在 Binder，不在 CPU 匹配

三条独立证据指向同一结论：

1. **项目自己的基准结论**：`docs/OPTIMIZATION-v7.8.0.md` 记录五语言同构基准，Java 稳态 optimized `1,070.9 ns/树`，C `261.8 ns/树`（快 4.1×），但明确写道：“均为 µs 级——事件面节流 80ms 级，5 个数量级余量下语言性能差异对命中率零贡献”；并强调 `AccessibilityNodeInfo` 是 Java API，C 必须经 JNI 回 Java 才能摸到无障碍树。
2. **v8 的 fused DFS 优化证据**：`docs/CHANGELOG.md` 记录 ScanBenchmark（宽簇/深链/混合 × 150/400/600 节点），child 调用（≈生产 `getChild` Binder IPC）从 `298→149`、`798→399`、`1198→599` 精确减半；属性读总次从 `2117→1351`、`5642→3601`、`8462→5401`；JVM 计时仅 `88~166µs` vs `116~172µs`，并诚实标注“JVM 无 binder 成本，计时仅供参考，真机性能/电量改善 = NOT_RUN”。这说明**优化方向是减少节点读取次数，而不是加快匹配循环**。
3. **v8 的调度参数**：`MatchTimingPolicy` 的 `contentMergeMillis=100`、`settledContentFloorMillis=800`、`settledFollowUpMillis=500`、`followUpMillis=300`；事件面最小粒度是 100ms 合并、稳态页 800ms 地板。规则匹配的 µs 级耗时在这个时间尺度下不可见。

### 2.2 候选模块逐项分析

下表按“发布路径优先、遗留路径对照”排列。每行都给出源码位置、上游调用者、频率证据、数据规模、Android/无障碍依赖、纯计算边界、已有优化、真实性能数据、是否值得继续测量。

| # | 模块与源码位置 | 上游调用者 | 调用频率证据 | 单次数据规模 | 依赖 Android API | 依赖 AccessibilityNodeInfo | 可独立测试的纯计算边界 | 已做过优化 | 真实性能数据 | 是否值得进一步测量 |
|---|---|---|---|---|---|---|---|---|---|---|
| H1 | **v8 事件接收**：`skip-ad-v8/gkd-app/src/androidMain/kotlin/li/gkd/app/service/A11yService.kt:102-104` `onAccessibilityEvent` → `matchHost.onA11yEvent(event)` | 系统无障碍框架回调 | 事件驱动；项目遥测注释记录 #2250 OPPO 5h 内 `34,454 事件/16,000 扫描`（46% 扫描比，19.1mWh），#2714 小米 `86,936 事件/24h` vs #2732 Samsung `8,811 事件/24h`（10 倍差） | 单事件元数据（包名/类名/类型/时间） | 是 | 否（只读 `AccessibilityEvent`） | 否，事件对象不可脱离 Android | 前置过滤、前台门、包名比较 | 有事件量遥测，无单次耗时 | 否，不是 Rust 候选 |
| H2 | **v8 事件准入/节流**：`AndroidMatchHost.kt:283-299` `MatchingRuntime.inputs.acceptAccessibility(...)`；`MatchTimingPolicy.kt` 全文 | H1 | 每个有效事件一次 | 十余个标量 | 否（纯计算） | 否 | 是，可用录制事件序列回放 | 100ms 合并、800ms 稳态地板、500ms forced 节拍、补偿扫描 | 无单次耗时 | 否，计算量太小 |
| H3 | **v8 节点读取与缓存**：`A11yQueryContext.kt:87-91`（三个 `LruCache`）、`:190-194` `getA11Child`、`:196-200` `getA11Parent`、`:202-213` `getA11ByText`、`:215-226` `getA11ById`、`:228-284` `getFastQueryNodes` | 规则匹配的每次节点访问 | 每次扫描每个被访问节点至少一次；fused DFS 后 150/400/600 节点树分别约 `149/399/599` 次 child 调用 | 单次 `getChild`/`getParent`/`findAccessibilityNodeInfosByText` 返回节点或列表 | **是** | **是（核心）** | 否，必须经 Binder | TTL 1s（有 text）/2s（无 text）、LRU、fused DFS 减半、FastQuery 直查 | 有“调用次数”硬计数；Binder 事务数可用 `AndroidMatchBenchmark` 测，但仓库未存结果 | **是，最值得测；但不是 Rust 候选** |
| H4 | **v8 规则匹配内核**：`gkd-selector/src/commonMain/kotlin/li/gkd/selector/**`（约 4,473 行）；`A11yQueryContext.kt:698-793` `querySelfOrSelector`/`queryRule`；`RuleQuery.kt:26+` `queryRules` | H3 之后，按规则逐条执行 | 每次扫描对每个候选规则执行；规则数取决于订阅（内置 667 订阅约 1.4MB JSON5） | 单次匹配 150~600 节点 × 每应用少量规则 | **否（纯 Kotlin）** | **否（通过 `NodeAdapter` 抽象）** | **是，最强的纯计算边界** | FastQuery 先直查再遍历、选择器预编译、简单正则快路径 | 无 Rust 对照；Java 合成基准 48 节点/71 规则 `1,070.9ns`（非 v8 引擎） | **是，唯一值得做 PoC 的模块；但收益预期低** |
| H5 | **v8 规则预过滤**：`RuleQuery.kt:26-80`（`activity.currentRules`、`rule.status`、`matchTime`、`activityAllowed`） | 每次查询每条规则 | 每规则一次 | 每应用规则列表（通常 <100） | 否 | 否 | 是 | 包名精确匹配、全局组排除、matchTime 窗口 | 无 | 否 |
| H6 | **v8 每规则 refresh**：`RuleQuery.kt` 中 `sourceNode?.let { if (sourceUsed) sourceNode = nodes.refresh(it) }` | 每条规则（从第二条起） | 每规则一次 Binder `refresh()` | 单节点 | 是 | 是 | 否 | 缓存吸收、仅 source 节点 | 无 | **是，但应优化调度而非换语言** |
| H7 | **v8 订阅 JSON5 解析**：`gkd-app/.../subscription/SubscriptionJson.kt` 使用 `li.songe.json5`；`RawSubscriptionParser.kt` | 订阅加载/更新 | 冷路径（启动、拉取、切换订阅），非每事件 | v8 内置 `667.json5` 1,408,565 字节；遗留线另有 596K/1.4M/584K 三个快照 | 否 | 否 | 是 | kotlinx.serialization + JSON5 库 | 无 | 否，冷路径且网络/IO 主导 |
| H8 | **v8 选择器解析/编译**：`Selector.kt:18` `SelectorProgram.compile`；`RegexCompiler.kt` | 订阅加载 | 冷路径 | 每条规则 1~20 个选择器，选择器长度上限 256 | 否 | 否 | 是 | 预编译、简单正则快路径 | `bench-language` 记录 Java 编译 `219µs/套`（24 条选择器） | 否，冷路径 |
| L1 | **遗留 Java `tryScan`**：`android-app/src/com/zai/adshield/AdSkipService.java:3549-3878` | 事件/定时扫描链 | 80ms nudge 节流；每窗最多 3 根；预算 340/600/360 节点 | 单次 1~3 棵树，每棵 8~600 节点 | 是 | 是 | 部分（决策核心纯 Java，但树读取不行） | 探针前置（成本≈DFS 的 1/14）、规则预筛、预算分级 | 无真机单次耗时；有事件量遥测 | 否，且非发布路径 |
| L2 | **遗留 `RuleEngine.matchAll`**：`RuleEngine.java:328-344`；`collect` `:356-382`；`visit` `:399-435`；`matchText` `:438-479`；`matchVid` `:482-550` | L1 | 每次扫描一次，最多收 4 个候选 | 单树 48 节点基准 / 真机 8~600 节点 | 否（`NodeView` 抽象） | 否（`NodeAdapter` 包装） | 是 | 预编译正则、HashSet、零分配 `lowerAscii`、分应用预筛 | 合成基准 `1,070.9ns`（48 节点/71 规则） | 否，遗留且已被 v8 取代 |
| L3 | **遗留 `AdDecisionCore.walk`**：`AdDecisionCore.java:457-487`；`visit` `:510-710` | L1 兜底路径 | 每次扫描一次 | 单树，预算 340~600 节点 | 否（`NodeView`） | 否（`NodeAdapter`） | 是 | 候选排序、形状门、倒计时合并 | 无 | 否，遗留 |
| L4 | **遗留 `NodeAdapter`**：`AdSkipService.java:2480-2566`（`text/desc/bounds/childCount/child/parent`） | L1/L2/L3 每次属性访问 | 每节点 4~8 次 Binder 读取 | 单节点 | 是 | 是 | 否 | 无（就是 Binder 包装） | 无 | **禁止迁移到 Rust** |
| L5 | **遗留 `Json5`**：`android-app/src/com/zai/adshield/core/Json5.java`（315 行） | `Subscription.parse` | 订阅加载（冷） | 最大 1.4MB 文本 | 否 | 否 | 是 | 深度上限 64、尾逗号/注释 | 无 | 否，冷路径 |
| L6 | **遗留 `RuleMerge`/`SubPrune`**：`RuleMerge.java`、`SubPrune.java` | 订阅维护心跳 | 30 分钟一次 | 规则列表 | 否 | 否 | 是 | 三源合并、零命中停用 | 无 | 否，冷路径 |

### 2.3 关键量化推演（标注估算）

- v8 fused DFS 后，600 节点树每次扫描仍有约 `599` 次 child 调用 + 约 `5,401` 次属性读（`docs/CHANGELOG.md` 的硬计数）。这些读取大多对应 Binder 事务。
- 若单次 Binder 读取按 **10~50µs** 估算（**无官方数值，属估算**），仅节点读取就是 **13.5~67.5ms/扫描**；若按更保守的 5µs，也还有 **6.75ms**。这与真机遥测的事件→动作 p50 52~383ms、p95 365~2028ms（#2864/#2898/#2889 三台设备）在同一量级；v2.1.45 仿真 p95 为 715ms（`reports/latency-v2145-fix/REPORT.md`）。
- 规则匹配的 CPU 成本：Java 合成基准 `1,070.9ns/48 节点`；线性外推到 600 节点约 **13µs**（估算，实际受规则数与剪枝影响）。即使 Rust 快 4 倍，也只省约 **10µs/扫描**，占端到端 **<0.1%**。
- 因此，**Rust 可优化的部分不是瓶颈**；把匹配搬进 Rust 还要先付“整树快照”的 Java 侧构建成本，净收益大概率为负。

---

## 3. Rust 候选模块排序

### 3.1 排序表

评分口径：性能收益预期 = 对端到端时延/能耗的可观测改善；JNI 成本 = 跨语言调用次数与数据编组成本；迁移难度 = 语义对齐与回归风险；编译成本 = 工具链/产物/构建时间；兼容风险 = ABI/16KB/旧设备/加载失败；推荐等级 = 值得优先 PoC / 需要先取得性能数据 / 不应该迁移。

| 模块 | 性能收益预期 | JNI 成本 | 迁移难度 | 编译成本 | 兼容风险 | 推荐等级 |
|---|---|---|---|---|---|---|
| **gkd-selector 匹配内核（扁平快照批处理）** | 低（估算 10~20µs/扫描，端到端 <0.1%） | 中高（每扫描 2 次 JNI；但 Java 侧仍需构建快照，Binder 成本不变） | 高（Java 正则语义、关系算子、选择器语义、结果顺序） | 中（单 crate + jni + regex） | 中（ABI、16KB、加载失败、内存） | **仅 host PoC / NEED_MORE_EVIDENCE** |
| gkd-selector 解析/编译 | 极低（订阅加载一次，冷路径） | 低（一次性批量） | 中（语法兼容） | 低 | 中（语法差异） | 不应该迁移 |
| JSON5 订阅解析（`li.songe.json5`） | 极低（冷路径，1.4MB 一次） | 低（字符串进出） | 低 | 低 | 低 | 不应该迁移 |
| 规则预过滤/索引 | 极低（数据量小） | 低 | 低 | 低 | 低 | 不应该迁移 |
| 遗留 `RuleEngine.matchAll`/`visit` | 低（1µs/48 节点） | 中（逐节点或快照） | 中 | 低 | 中（非发布路径） | 不应该迁移 |
| 文本归一化/倒计时解析 | 极低（零分配已优化） | 高（逐节点 JNI 会更慢） | 低 | 低 | 低 | 不应该迁移 |
| `AccessibilityNodeInfo` 读取/遍历 | 负（必须回 Java） | 极高（每节点多次） | 不可行 | — | 高 | **禁止迁移** |
| 订阅合并/瘦身（`RuleMerge`/`SubPrune`） | 极低（30 分钟一次） | 低 | 中 | 低 | 低 | 不应该迁移 |
| 更新清单解析 | 极低（网络主导） | 低 | 低 | 低 | 低 | 不应该迁移 |

### 3.2 三种情况归类

**值得优先做 PoC（仅 1 项）**

- `gkd-selector` 匹配内核的**扁平快照批处理**版本。理由：唯一同时满足“纯计算、无 Android API、无 `AccessibilityNodeInfo`、可批量处理大量数据、可减少 JNI 调用次数”的模块。即使如此，收益预期仍应标记为低，PoC 的目标是**证伪**，不是证明。

**需要先取得性能数据（2 项）**

- v8 每次扫描的 Binder 事务数与节点读取数：`AndroidMatchBenchmark` 已支持 `ProcessCounters`（sent/received transactions）与 `MatchNodeMetrics`，但仓库没有保存任何真机结果；应先跑一次 150/400/600 节点 × Cold/Warm/RefreshRoot 的基线。
- v8 规则匹配 CPU 占扫描总时间的比例：用 Perfetto + `android-profiler` skill 的 CPU 采样，确认匹配是否 ≥30%。达不到就不值得做 Rust。

**不应该迁移（其余全部）**

- 冷路径（JSON5、选择器编译、订阅合并、更新清单）：频率低，收益不可见。
- 逐节点路径（`NodeAdapter`、文本归一化、倒计时解析）：JNI 逐节点调用会把成本放大一个数量级。
- 遗留 Java 线：不在发布路径，迁移它不会改善发布包。

---

## 4. fast-anything 与 rust-anything 适用性

### 4.1 fast-anything

**它做什么**：对一条真实命令做 profile，按函数耗时占比和可移植性排序，在私有副本里尝试优化/移植，用录制调用 + 生成边界用例 + 交错计时验证，最后 `undo` 恢复原文件。官方站点与仓库 README 的关键事实：

- 支持 **15 种语言**的函数级 profile；其中 **只有 Python、JavaScript、TypeScript 支持“调用回放 + 生成测试用例”**；其他语言（含 Java、Kotlin/JVM）只能用 `--whole` 做整程序确定性输出对比。
- Kotlin/JVM 的运行方式是 `gradle run`；Java 是 `java Main.java`；没有提到 Android 运行时支持。
- 构建自身需要 **Node 24.14+、Git，以及从源码构建时的 Rust 1.100+ 与本地链接器**；预编译 worker 覆盖 Windows x64、Linux x64/arm64、macOS。
- 验证机制值得借鉴：录制调用 + 合成边界（NaN、±Inf、-0.0、空输入、非 ASCII、最大 16 倍输入、缩减切片）+ 留出 20% 样本 + 95% 置信区间 + 峰值内存 + 交错端到端计时；不通过就不 apply。
- 性能示例（官方站点）：Zod 4.6.7 数值枚举 676.5ms→396.1ms（1.71×）；TypeScript 发票 demo 1,299ms→277ms（4.69×）；Python 去重 724ms→88ms（8.21×）。这些是**可移植的纯计算热点**，不是 Android 无障碍树。

**对 Skip-Ad 的适用性判断**：

- **不能直接分析当前发布包的 Android 热路径。** fast-anything 需要一条可运行的命令；Skip-Ad 的发布形态是 APK，热路径依赖 `AccessibilityService` 与 Binder，桌面 JVM 上不存在等价工作负载。唯一能跑的是 `scripts/bench-language/bench-src/Bench.java`（合成树）或 v8 的 Desktop `--test` 调试模式（模拟节点），两者都**排除了 Binder**，测出来的结论不能代表真机。
- **Kotlin 支持是“profile 级”，不是“replay 级”**；对 Kotlin/JVM 只能用 `--whole`，而 Skip-Ad 没有可重复的整程序输出。
- **JDK 版本**：README 未给出 JDK 要求；当前沙箱是 JDK 21（JRE，无 javac，且 `build.sh` 的 ECJ 回退也不存在），即便装了 fast-anything 也无法编译/运行项目的 Android 热路径；能跑的只有已有 `.class` 的合成基准。不要假设“JDK 17 项目能完整使用其 Kotlin 支持”——本项目实际是 JDK 21 + Kotlin 2.4.21 + Gradle 9.8.2，且没有 `gradlew`。
- **值得借鉴的机制**：①“移植最外层可移植循环，跨 FFI 一次而不是百万次”（官方基准：内层 levenshtein 35×/1.9× vs 外层循环 116×/20×）；②录制调用 + 边界用例 + 留出样本作为 oracle；③峰值内存与交错计时；④`enable/disable/undo` 的字节级回滚。这些直接适用于 §6 的 PoC 设计。
- **不适合的部分**：它的自动改写/移植流程面向“可运行、可重放”的桌面程序；Skip-Ad 的 Android 运行时没有稳定 front door，不能照搬。

### 4.2 rust-anything

**它做什么**：把应用逐函数改写成 Rust，每一步用原实现做 oracle。关键机制与官方 README 事实：

- 支持语言表：TypeScript/JavaScript、Python、Go、Ruby、Java、C、C#、PHP 为 Verified；**Kotlin 为 Tested**（“this repository's fixtures；Android on one TV，279/291 cases matched，12 not investigated”）；Swift/PowerShell 为 Tested。
- `record`：在生成/给定输入上运行原实现，保存每次调用的返回值、抛出异常和打印输出。
- `replay`：用录制用例对比 Rust 实现。
- `gate`：完成标准——所有录制用例匹配（异常必须类型一致，消息文本不比较）、`fmt`、`clippy`、`cargo test`、`unsafe` 检查、stub 检查、录制答案粘贴检查全部通过。
- `app record --effects http,smtp`、`--db-dump`：把副作用（Webhook、邮件、数据库）接到本地替身，replay 检查 Rust 是否做同样的事。
- `rust-anything enable/disable <crate>`：在原实现与 Rust 之间切换；`app lift` 最终留下纯 Rust 应用。
- 限制：参数含函数、符号、循环、RegExp 或 Error 的调用会被 `--from-tests` 排除；macOS 无内存限制，Linux 路径尚未跑过；Kotlin 的 12/291 未调查。

**对 Skip-Ad 的适用性判断**：

- **Kotlin/Android 支持不成熟**：只有“一台电视”上的 279/291，且 12 个未调查；不能作为 Skip-Ad 这种无障碍服务的迁移依据。
- **record/replay/gate 的思想值得借鉴**：把 Kotlin 原实现当 oracle，录制真实（脱敏）节点树 + 规则，Rust 必须逐位一致；异常类型一致；副作用（点击、手势、日志）单独记账。这比“跑几个单元测试”强得多。
- **模块级 `go` 不适合直接套用**：Skip-Ad 的“模块”不是可独立运行的库函数，而是“Binder 读取 + 调度 + 副作用”的混合体；`go` 的自动 profile/bridge/record 流程没有稳定的运行入口。
- **Rust fallback 与 enable/disable 值得借鉴**：保留 Kotlin 原实现，Rust 只是可切换实现；`app replay` 100% 通过、fallback rate 降到 0 才算完成。这应成为 §6 的硬门。
- **编译/依赖开销**：生成代码在 `<repo>/rust/`，每个迁移单元一个 crate，依赖图由 Cargo 管理；对 Skip-Ad 意味着新增 `Cargo.toml`、`Cargo.lock`、NDK 构建、JNI 胶水，构建链从“Gradle 一条命令”变成“Gradle + Cargo + NDK”三件套。

### 4.3 借鉴清单

| 机制 | 来源 | 是否借鉴 | 在 Skip-Ad 的落地方式 |
|---|---|---|---|
| 最外层可移植循环批处理 | fast-anything | 是 | 一次 JNI 传入整棵扁平树 + 整套规则，一次传回命中数组；禁止逐节点 JNI |
| 录制调用 + 边界用例 + 留出样本 | 两者 | 是 | 录制脱敏节点快照与规则；20% 留出；NaN/空/深树/Unicode/重复节点等边界 |
| 峰值内存 + 交错端到端计时 | fast-anything | 是 | 比较“快照构建 + JNI + 匹配 + 结果解码”整链，不只测 Rust 函数 |
| gate 作为完成标准 | rust-anything | 是 | 结果逐位一致 + 异常类型一致 + clippy/test + 无 unsafe + 无录制答案硬编码 |
| enable/disable/undo | 两者 | 是 | `RustMatcher` 开关，默认关；加载失败/结果不一致/性能退化自动回 Kotlin |
| 副作用记账 | rust-anything | 是 | 点击/手势/日志作为独立副作用，PoC 阶段禁止执行 |
| 自动改写/自动移植全流程 | 两者 | 否 | Android 无障碍服务没有稳定 front door，自动迁移不可控 |

---

## 5. JNI 成本分析

### 5.1 官方约束（Android 官方文档）

`https://developer.android.com/training/articles/perf-jni` 的关键指导：

- “Marshalling across the JNI layer has non-trivial costs. Try to design an interface that minimizes the amount of data you need to marshall and the frequency with which you must marshall data.”
- “Avoid asynchronous communication between code written in a managed programming language and code written in C++ when possible.”
- “Minimize the number of threads that need to touch or be touched by JNI.”
- 局部引用只保证 16 个槽位；长期持有必须 `NewGlobalRef`；比较引用用 `IsSameObject`。
- 字符串/数组：优先 `GetStringRegion`/`Get<Type>ArrayRegion`，避免不必要的拷贝；每次 `Get` 都必须 `Release`。
- 缓存类引用：一个进程只有一个 `JavaVM`，可以把 `jclass`/方法 ID 缓存在 native 静态结构里。

### 5.2 单次 JNI 调用的量级（第三方实测，非官方）

一篇针对 Android JNI marshalling 的实测文章（Connor Haskins）给出：

- 普通 JNI 往返：现代设备约 **0~104ns**；2016 年 Android 开发者文档记录的参考值是 **115ns**。
- `@FastNative` 可省约 100ns；`@CriticalNative` 再省约 60ns。
- 整数数组：基础成本约 **300ns** 起；1,000~10,000 元素之间存在“拷贝 vs 直接访问”的阈值，小于 1 万元素可能拿到拷贝。
- 测试设备：Moto Z Play（Android 8）、Galaxy S10+（Android 12）、Galaxy A23 5G（Android 14）。

**结论**：JNI 调用本身（~100ns）不是问题；问题是**数据编组**和**调用次数**。如果每节点一次 JNI，600 节点就是 600 次编组 + 600 次字符串转换，必然比 Java 直接遍历更慢。唯一可行的是**每扫描 2 次 JNI**（进：扁平快照；出：命中数组），并且快照用 `ByteBuffer`/原始数组，不走 Java 对象。

### 5.3 Skip-Ad 的 JNI 成本模型（估算 + 已知硬计数）

设一次扫描为 `N` 个节点、`R` 条候选规则：

| 方案 | JNI 次数 | Java 侧 Binder 读取 | Rust 侧 CPU | 结论 |
|---|---|---|---|---|
| 逐节点 JNI（错误设计） | `O(N)` 次调用 + 每节点字符串/边界编组 | 不变 | 低 | 比 Java 更慢，禁止 |
| 快照批处理（唯一可行） | 2 次/扫描（进/出）+ 规则集加载 1 次 | **不变**（仍需 `N` 次 child + 属性读） | 匹配 CPU | 只省 CPU，不省 Binder |
| 纯 Java（现状） | 0 | 同上 | 匹配 CPU | 基准 |

已知硬计数（`docs/CHANGELOG.md`，fused DFS 后）：

- 150 节点：child `149`，属性读 `1,351`。
- 400 节点：child `399`，属性读 `3,601`。
- 600 节点：child `599`，属性读 `5,401`。

若单次 Binder 读取为 5~50µs（**估算，无官方值**），仅读取就是 **6.75~270ms/扫描**（按 1,351~5,401 次计算），与真机 p50/p95 同量级。匹配 CPU 即使从 13µs 降到 3µs，也只占 **0.01%~0.2%**。

**因此 JNI 成本分析的结论是：Rust 的 JNI 成本不是“100ns × 次数”，而是“为了喂饱 Rust，Java 侧必须先做一次完整的树快照”；这次快照的成本与现状的树遍历高度重合，Rust 无法消除它。**

### 5.4 如果仍要做，协议必须满足的约束

1. **每扫描最多 2 次 JNI**：`nativeMatch(ruleSetHandle, snapshotBuffer, outBuffer)`；规则集加载是冷路径，单独一次。
2. **快照扁平化**：节点记录定长（建议 64 字节：parentIdx、childStart、childCount、textOff/Len、descOff/Len、vidOff/Len、clsOff/Len、bounds[4]、flags）；字符串池 UTF-8；子节点索引数组；全部放在一个 `ByteBuffer`。
3. **不做 Java 对象跨 JNI**：不传 `AccessibilityNodeInfo`、`String`、`List`；只用原始类型和 `ByteBuffer`。
4. **复用缓冲区**：直接 `ByteBuffer` 在加载时分配，按最大树规模扩容；避免每扫描分配。
5. **异常与错误**：Rust 侧用返回码 + 错误槽，不抛 Java 异常；Java 侧统一转成现有异常类型。
6. **线程**：Rust 匹配在调用线程同步执行，不新建线程、不异步回调；JNI env 只在当前线程使用。
7. **ABI 版本**：`nativeAbiVersion()` 必须先校验；不匹配立即回退 Kotlin，绝不“试着用”。

---

## 6. 第一个 Rust PoC 设计（只提方案，不执行）

### 6.1 选型

**模块**：`gkd-selector` 的匹配内核，跑在**扁平节点快照**上。

**为什么是它**：

- 纯 Kotlin、无 Android API、无 `AccessibilityNodeInfo`（`gkd-selector` 通过 `NodeAdapter` 抽象节点）。
- 有 11 个选择器测试文件 + 内置 667 订阅（1.4MB）作为真实语料。
- 可以一次处理整棵树 + 整套规则，天然适合批处理，能把 JNI 次数压到 2 次/扫描。
- 结果可逐位比较（命中节点集合 + 规则索引 + 匹配偏移），适合做 oracle。

**不选什么**：

- 不选 Json5（冷路径）。
- 不选 `RuleEngine` 遗留匹配器（非发布路径）。
- 不选任何 `AccessibilityNodeInfo` 读取（必须回 Java）。
- 不选“整个 selector 引擎含 Java 正则”作为第一版（语义风险过高，见 6.3）。

### 6.2 不变量（PoC 绝不能改）

1. 不改变 Kotlin 业务逻辑；Kotlin 原实现保留并继续作为默认路径。
2. 不改变无障碍服务生命周期；PoC 不接 Android，不碰 `A11yService`。
3. 不改变规则执行顺序；Rust 返回的命中顺序必须与 Kotlin 完全一致。
4. 不改变用户规则与订阅数据；PoC 只读录制快照，不写任何持久化。
5. 不改变签名、版本号、Manifest、Gradle 发布配置。
6. 不执行真实点击/手势；PoC 只做匹配，不做 action。

### 6.3 范围裁剪（关键）

第一版 **只覆盖结构选择器、文本/vid 精确与包含匹配、关系算子（`<`、`>`、`+`、`-`、`<<`）**，**不覆盖 Java 正则的 lookaround/backreference**。原因：

- JVM 侧 `RegexCompiler.jvm.kt:6` 直接用 Kotlin `Regex`（底层 `java.util.regex`），支持 lookaround、backreference 等完整语义。
- Rust 的 `regex` crate 不支持 lookaround/backreference；`fancy-regex` 支持但更慢且语义细节多。
- 第一版若强行对齐全部正则，等于同时做“正则引擎移植 + 选择器移植”，风险不可控。正确做法是：**先用不含这些特性的规则证明批处理收益**；若收益为负，连全量正则都不必做。

### 6.4 输入/输出协议（建议）

```text
// 冷路径：加载规则集（每个订阅版本一次）
long nativeCreateRuleSet(
    byte[] selectorSourcesUtf8,   // 所有选择器源码拼接，UTF-8
    int[] offsets,               // 每条选择器的起止偏移
    int[] ruleToSelectorIndex    // 规则 -> 选择器索引
);
void nativeDestroyRuleSet(long handle);

// 热路径：每扫描一次
int nativeMatch(
    long ruleSetHandle,
    ByteBuffer snapshot,         // 扁平节点快照（见 6.5）
    int nodeCount,
    IntBuffer outHits,           // [nodeIndex, ruleIndex, matchOffset] * capacity
    int outCapacity
);
// 返回值：命中数；负数 = 错误码（ABI 不匹配/快照非法/规则集失效）
int nativeAbiVersion();
```

约束：

- `nativeMatch` 必须是同步调用，不新建线程、不回调 Java。
- `outHits` 复用；容量不足时返回所需容量，Java 侧扩容后重试一次。
- 所有字符串在 Java 侧转 UTF-8 一次，Rust 侧只读偏移，不做 `String` 转换。
- `nativeAbiVersion()` 是加载后的第一道校验；不等于期望值立即禁用 Rust。

### 6.5 快照布局（建议）

```text
SnapshotHeader:
  u32 magic            // 'GKDS'
  u32 abiVersion
  u32 nodeCount
  u32 stringBytes
  u32 childIndexCount
  u32 flags

NodeRecord (64 bytes each):
  i32 parentIdx        // -1 = root
  i32 childStart       // childIndex 数组偏移
  i32 childCount
  i32 textOff, textLen
  i32 descOff, descLen
  i32 vidOff, vidLen
  i32 clsOff, clsLen
  i16 bounds[4]        // left/top/right/bottom；未知用 INT16_MIN 标记
  u16 flags            // visible/clickable/scrollable/editable/leaf

StringPool: UTF-8 bytes
ChildIndexArray: u32[]
```

- 节点顺序必须与 Kotlin 的 DFS 前序一致；`parentIdx`/`childStart` 用于关系算子。
- `bounds` 用 `i16` 足够（屏幕坐标 < 32768）；未知用哨兵，避免引入 Option 的序列化成本。
- 字符串池按节点顺序追加；空字符串长度 0。
- 快照构建在 Java 侧完成，构建过程本身要计入端到端耗时（不能只测 Rust 函数）。

### 6.6 行为回放与对比方法

**数据来源**：

1. `gkd-selector` 现有 11 个测试文件的选择器用例。
2. 内置 `667.json5`（1,408,565 字节）中真实规则，按应用/组/规则抽样；包名做哈希脱敏。
3. 合成树：宽簇、深链（≤30 层）、混合，150/400/600 节点；与 `ScanBenchmark` 同口径。
4. 边界：空文本、空 desc、空 vid、null bounds、重复节点、同坐标节点、Unicode 文本、超长文本（>256）、深树、单节点树、空树、规则集为空。

**对比口径**：

- **结果**：命中节点索引集合、规则索引、匹配偏移、顺序，逐位一致；异常类型一致（选择器解析失败、快照非法等）。
- **性能**：端到端 p50/p95（快照构建 + JNI + 匹配 + 结果解码），预热 ≥20 轮、测量 ≥50 轮、交错执行（Kotlin/Rust 交替），报告噪声区间。
- **资源**：峰值 RSS、CPU 时间、JNI 调用次数（目标 ≤2/扫描）、快照字节数。
- **对照**：Kotlin 基线必须使用同一份快照数据（不能让 Kotlin 直接读 `AccessibilityNodeInfo`，否则比较不公平；两边都吃扁平快照）。

**通过标准（建议）**：

1. 所有用例结果逐位一致；异常类型一致。
2. 600 节点 × ≥50 条规则的场景，端到端 p95 改善 ≥30%（低于此值不值得引入）。
3. 峰值内存增加 ≤20%。
4. JNI 调用 ≤2 次/扫描；快照构建耗时单独报告。
5. 在 API 26/28/31/34/35/36/37 的模拟器或真机上加载成功（若进入 Android 阶段；按设备可用性覆盖）。

### 6.7 开关与回滚（必须）

- `RustMatcher` 接口，两个实现：`KotlinMatcher`（默认）、`RustMatcher`（实验）。
- 加载：`System.loadLibrary("skipad_selector")` 包在 `try/catch (UnsatisfiedLinkError)`；失败 → 记录诊断 → 永久回退 Kotlin（本次进程内不再重试）。
- 加载后自检：`nativeAbiVersion()` + 固定向量（已知输入/输出）；任一失败 → 回退。
- 运行时熔断：连续 N 次结果与 Kotlin 不一致，或连续 N 次 p95 超过阈值 → 自动禁用 Rust，回退 Kotlin，并写诊断日志。
- 开关默认 **关**；只通过诊断/设置页显式开启；开关状态持久化，但升级后默认重置为关。
- Kotlin 原实现永不删除；至少保留两个正式版本。
- 不改变规则顺序、不改变用户数据、不改变服务生命周期。

### 6.8 进入 Android 集成阶段的前置门

只有 host PoC 全部通过后，才允许进入：

1. arm64 真机/模拟器加载与 16KB 对齐检查。
2. `AndroidMatchBenchmark` 实测 Binder 事务数、节点读取数、端到端 p50/p95。
3. API 26 最低版本加载测试。
4. 与 Kotlin 结果逐位一致的真机回放。
5. 性能与内存回归不低于基线。
6. 失败自动回退验证（人为制造 `UnsatisfiedLinkError`、ABI 不匹配、结果不一致）。

---

## 7. 低内存分阶段编译策略

> 说明：以下资源数字除特别标注“实测”外，均为**估算**；本轮未安装 Rust、未编译，不能冒充实测。

### 7.1 方案 A：最低资源（host-only PoC）

- 独立 Rust crate（不进 Android 工程，不改 Gradle）。
- 单目标：`x86_64-unknown-linux-gnu`（host）。
- 单任务：`CARGO_BUILD_JOBS=1` / `cargo build -j1`。
- `Cargo.toml`：`opt-level=1`、`lto=false`、`debug=0`、`strip=true`、`panic="abort"`（PoC 不做 unwind）、`codegen-units=16`（降低单 CGU 内存，牺牲一点优化）。
- 依赖最小化：只加 `jni`（若走 JNI）与 `regex`/`fancy-regex`（按 6.3 裁剪）；不引入 `tokio`、`serde` 等大依赖。
- 资源估算：峰值 RAM **0.8~1.5GB**；磁盘 **1~2GB**（`target`）+ rustup minimal **1~1.5GB**；编译时间 **1~3 分钟**（2 核）。
- 风险：`codegen-units=16` 会略增产物体积；PoC 不关心。
- 适用：验证算法收益；**不产出 APK**。

### 7.2 方案 B：中等资源（Android 单 ABI PoC）

- Rust 单独构建，Gradle 与 Cargo **分开运行**（先 Cargo，后 Gradle，或反之；禁止并行）。
- 只编 `aarch64-linux-android`（arm64-v8a）；`cargo-ndk` 固定版本；NDK 固定 r28 或 r30。
- 利用缓存：`target/` 与 `~/.cargo/registry` 复用；CI 用缓存卷。
- 分阶段验证 ABI：先 `cargo build --release` 产出 `.so`，再用 `llvm-objdump`/`readelf` 检查 16KB 对齐；再手动塞进 `jniLibs/arm64-v8a/` 做一次加载测试。
- 资源估算：峰值 RAM **1.5~2.5GB**；磁盘 **4~6GB**（NDK + target + Gradle 缓存）；编译时间 **5~15 分钟**。
- 约束：Gradle daemon（1300m heap + 640m metaspace）与 Kotlin daemon（800m + 384m）不得同时运行；构建前 `pkill`。
- 适用：验证 Android 加载与 JNI；**不是正式发布**。

### 7.3 方案 C：正式发布（完整 ABI + Gradle 集成）

- ABI：与现状一致优先 `arm64-v8a` + `x86_64`；若要加 `armeabi-v7a`，必须单独评估体积、16KB 对齐与测试矩阵（当前 APK 未发 32 位，不能默认加）。
- Gradle 集成：`externalNativeBuild` 或预编译 `.so` + `jniLibs`；`packaging.jniLibs.useLegacyPackaging` 当前为 `true`（压缩），16KB 兼容要求未压缩 + 对齐，需评估切换对 APK 体积/安装行为的影响。
- 正式 APK：R8、签名铁闸、`versionCode` 递增、`apksigner verify`、16KB 对齐检查、旧设备兼容矩阵。
- 性能与内存回归：`AndroidMatchBenchmark` + Perfetto + 真机 p50/p95；与 Kotlin 基线对比。
- 资源估算：峰值 RAM **3~4GB**；磁盘 **8~12GB**；构建时间 **20~40 分钟**（2 核会显著更慢）。
- 当前沙箱：7.4GB 可用磁盘 / 4GB cgroup / 0 Swap，**不满足**；需扩容后再做。

### 7.4 实测 vs 估算对照

| 项 | 实测 | 估算 |
|---|---|---|
| CPU/内存/Swap/磁盘 | 见 §1.1 | — |
| Gradle 1500m 在 4GB 沙箱 OOM | 是（`scripts/release-build.sh` 注释） | — |
| 发布构建 19m9s（android-cli，全链） | 是（`reports/latency-v2145-fix/REPORT.md`） | — |
| Rust 编译峰值内存 | **NOT_RUN** | 0.8~1.5GB（A）/1.5~2.5GB（B）/3~4GB（C） |
| Rust `target` 大小 | **NOT_RUN** | 1~2GB（A）/4~6GB（B，含 NDK） |
| Rust `.so` 大小 | **NOT_RUN** | 0.5~3MB/ABI（取决于依赖与 LTO） |
| JNI 单次往返 | 第三方 0~104ns；官方历史参考 115ns | — |
| 单次 Binder 读取 | **NEED_MORE_EVIDENCE** | 5~50µs |

---

## 8. 长期兼容要求与回滚方案

### 8.1 Android 版本兼容

- 当前发布配置：`minSdk=26`、`compileSdk=37`、`targetSdk=37`（`skip-ad-v8/build.gradle.kts:377-390`）。
- Rust `.so` 必须用支持 API 26 的 NDK 构建；不能用更新的仅支持更高 API 的 libc 符号。
- 在 API 26/28/31/34/35/36/37 上做加载与匹配回归（按设备可用性覆盖）；API 26 是最低线，不能只测新机；Android 15+ 还要验证 16KB 页大小。

### 8.2 ARM 32/64 位兼容

- 当前 APK 只发 `arm64-v8a` 与 `x86_64`（`abiFilters`，`gkd-android/build.gradle.kts:32-34`）；**没有 `armeabi-v7a`**。
- 引入 Rust 时，优先只做 arm64-v8a；若未来加 32 位，需要单独的 `.so`、单独的 16KB 对齐检查、单独的测试矩阵。
- 不能因为 Rust 而悄悄放弃现有 ABI；兼容性优先于体积。

### 8.3 Rust 动态库加载失败

- `System.loadLibrary` 必须 `try/catch (UnsatisfiedLinkError)`；失败不是崩溃，而是**永久回退 Kotlin**（本次进程内）。
- 加载后校验 `nativeAbiVersion()` 与自检向量；失败同样回退。
- 记录诊断：失败类型、ABI 版本、设备型号、API 级别；不上传用户数据。
- 禁止在 `Application.onCreate` 里同步加载；延迟到第一次匹配或诊断页，避免拖慢启动。

### 8.4 APK 升级兼容

- 同一 keystore 签名、`versionCode` 单调递增（现有发布铁闸已强制）。
- Rust `.so` 随 APK 一起升级；不依赖外部下载；不写用户数据。
- 旧版本覆盖安装后，Rust 开关默认关；Kotlin 路径始终可用。
- 不允许“Rust 失败则功能不可用”；Rust 不是单点。

### 8.5 Kotlin/Rust 接口版本管理

- `nativeAbiVersion()` 显式版本号；每次接口变更递增。
- 只传原始类型/`ByteBuffer`，不传 Kotlin 对象；opaque handle 用 `long`。
- 接口文档化：每个字段的字节序、单位、哨兵值、错误码。
- ABI 变更必须 Kotlin/Rust 同步重建；禁止只升级一边。

### 8.6 ABI 变化

- 节点快照布局变更 → `abiVersion` 递增；旧 Rust 库加载后校验失败 → 回退。
- 选择器语义变更（新增算子/属性）→ 先在 Kotlin 实现，Rust 跟进；Rust 未支持的选择器必须回退 Kotlin，不能“部分支持”。
- 不做“Rust 支持一半规则、Kotlin 支持另一半”的静默混用；按规则集整体切换。

### 8.7 用户旧版本数据

- Rust 无状态、不持久化；规则、订阅、白名单、学习数据全部留在 Kotlin/JSON。
- 不迁移用户数据；不改 SharedPreferences 结构。
- 回滚到 Kotlin 后，用户数据与规则完全不变。

### 8.8 Rust 模块升级与回滚

- 本地开关 + 诊断页开关；默认关。
- 分阶段：host PoC → 内部测试 → 小范围 → 全量；每阶段都有回滚开关。
- Android 不允许降级 APK，因此“回滚”指**在下一个版本中禁用 Rust**或通过远程配置关闭，而不是让用户降级安装。
- 保留 Kotlin 原实现至少两个正式版本；删除 Kotlin 路径前必须有完整的 Rust 回归与回滚演练。

### 8.9 Release 构建可重复性

- `rust-toolchain.toml` 锁定 rustc 版本；`Cargo.lock` 提交并 `--locked` 构建。
- NDK 版本、`cargo-ndk` 版本、Gradle 版本、Kotlin 版本全部锁定。
- `SOURCE_DATE_EPOCH` 固定；`strip=true`；`debug=0`；记录 `.so` 的 SHA-256。
- CI 容器镜像 digest 固定；构建日志记录所有工具版本。
- 产物验证：`apksigner verify`、`aapt dump badging`、16KB 对齐检查、`.so` SHA-256。

### 8.10 Rust 工具链版本锁定

- `rust-toolchain.toml`：固定 `channel`、`profile=minimal`、`components=[]`。
- 升级工具链必须单独提交、单独回归；不能和业务改动混在一起。
- 依赖审计：`cargo audit`/`cargo deny`（若引入）；许可证兼容（GPL-3.0-only 项目，Rust 依赖需逐个核对）。

### 8.11 “Rust 不能成为单点故障”的硬规则

1. 任何功能都不能只存在于 Rust；Kotlin 路径必须完整保留。
2. 加载失败、ABI 不匹配、自检失败、结果不一致、性能退化 → 自动回退 Kotlin。
3. 不允许因为 Rust 编译失败而阻塞 Kotlin 版本发布；Rust 是可选增强，不是发布前置。
4. 不允许 Rust 持有用户数据或规则状态；它必须是无状态纯计算。
5. 不允许 Rust 直接执行点击/手势；动作仍由 Kotlin 侧现有执行链完成。

---

## 9. 风险清单

| # | 风险 | 可能性 | 影响 | 缓解 |
|---|---|---|---|---|
| R1 | 快照构建成本 > Rust 匹配节省，净收益为负 | 高 | 高 | host PoC 先证伪；端到端计时必须含快照构建；不达标就停止 |
| R2 | Java 正则语义无法在 Rust 完整复刻（lookaround/backreference） | 高 | 高 | 第一版裁剪掉这些特性；未支持的选择器回退 Kotlin；不做部分支持 |
| R3 | 逐节点 JNI 设计导致比 Java 更慢 | 中 | 高 | 强制快照批处理；JNI ≤2 次/扫描；代码审查清单 |
| R4 | 4GB 无 Swap 下 Gradle + Rust 并行 OOM | 高 | 高 | 串行构建；`-j1`；构建前 kill daemon；CI 内存监控 |
| R5 | 16KB 页大小对齐失败，Android 15+ 无法加载 | 中 | 高 | NDK r28+；`llvm-objdump` 检查；真机验证；未压缩/对齐打包 |
| R6 | `.so` 体积增加（每 ABI 0.5~3MB，估算） | 中 | 中 | `opt-level="z"`、`panic="abort"`、`strip`、LTO 权衡；只保留必要 ABI |
| R7 | 旧设备 API 26 加载失败 | 中 | 高 | 最低版本真机测试；`try/catch` 回退；不在启动路径同步加载 |
| R8 | ABI 漂移导致 Kotlin/Rust 不一致 | 中 | 高 | 显式 `abiVersion`；自检向量；接口变更同步重建 |
| R9 | Rust 内存安全但 JNI 边界 `unsafe` 引入缺陷 | 低 | 高 | 最小化 `unsafe`；`clippy`/`miri`（可行时）；边界测试；代码审查 |
| R10 | 订阅输入不可信，Rust 解析器被恶意规则 DoS | 中 | 中 | 长度/深度上限；超时；模糊测试；与 Kotlin 相同的上限 |
| R11 | 许可证不兼容（GPL-3.0-only + Rust 依赖） | 低 | 中 | 逐依赖审计；避免 copyleft 冲突 |
| R12 | 团队无 Rust 经验，维护成本上升 | 高 | 中 | 只保留最小 PoC；文档化；不把 Rust 设为发布前置 |
| R13 | 性能数据缺失导致错误决策 | 高 | 高 | 先跑 `AndroidMatchBenchmark` 真机基线；NEED_MORE_EVIDENCE 不落地 |
| R14 | 构建时间/CI 成本上升 | 中 | 中 | 缓存；单 ABI；串行；只在发布分支构建 |
| R15 | 回滚不彻底，Rust 路径残留 | 低 | 高 | 默认关；熔断；保留 Kotlin；回滚演练 |

---

## 10. 推荐结论

### 10.1 五个必须回答的问题

**Q1：Skip-Ad 现在是否值得引入 Rust？**

**不值得（NOT_NOW）。** 理由：

1. 热路径成本主体是 `AccessibilityNodeInfo` 的 Binder 读取与事件调度，不是 CPU 规则匹配；Rust 无法消除 Binder 成本。
2. 规则匹配是 µs 级（Java 合成基准 1,070.9ns/48 节点），事件面节流是 80~800ms 级；即使 Rust 快 4 倍，端到端收益 <0.1%（估算）。
3. 要让 Rust 工作，Java 侧必须先构建整树快照；快照成本与现状树遍历高度重合，净收益大概率为负。
4. 选择器正则依赖 Java 完整语义，Rust `regex` 不支持 lookaround/backreference，完整移植风险高。
5. 引入 Rust 会新增 NDK、JNI、16KB 对齐、ABI 版本、`.so` 体积、加载失败等一整类兼容风险；当前 4GB/0 Swap 沙箱也不适合 Android 集成。
6. 目前没有任何 Rust 版 Skip-Ad 的真机性能数据；在缺数据的情况下换语言属于用架构复杂度换不可见收益。

**Q2：第一个 PoC 应该选哪个模块？**

**`gkd-selector` 匹配内核 + 扁平节点快照，host-only。** 只覆盖结构/文本/vid/关系算子，暂不覆盖 lookaround/backreference 正则。不选 Json5、不选 `RuleEngine` 遗留匹配器、不碰 `AccessibilityNodeInfo`。

**Q3：当前沙箱是否能完成该 PoC？**

**能完成 host-only PoC，但需要用户批准安装 Rust；不能完成 Android PoC。**

- host-only：安装 rustup minimal（估算 1~1.5GB）+ 单 crate `target`（估算 1~2GB），`-j1`，磁盘 7.4GB 可用，RAM 4GB cgroup 可承受单个 Rust 任务（估算 0.8~1.5GB 峰值）。**本轮未安装、未编译。**
- Android PoC：当前无 Android SDK、无 NDK、无 Gradle、7.4GB 可用磁盘、4GB cgroup/0 Swap，**不满足**。

**Q4：如果不能，最小需要什么资源？**

- Android PoC 最小：NDK r28/r30（r30 Linux zip 实测 738,633,529 字节，安装后数 GB）、Rust Android target（估算 ~1GB）、**8~12GB 可用磁盘**、**6~8GB RAM 或 4GB+Swap**、4 核、一台 API 26+ 且支持 16KB 页大小的测试设备。
- 正式发布：**8~12GB 磁盘**、**8GB RAM**、固定工具链的 CI、arm64-v8a + x86_64 构建矩阵。

**Q5：是否应该先使用 Kotlin 优化而不是 Rust？**

**应该，而且这是当前唯一有数据支撑的方向。** 具体动作：

1. 用仓库已有的 `AndroidMatchBenchmark` 跑 150/400/600 节点 × Cold/Warm/RefreshRoot，记录 Binder 事务数、节点读取数、p50/p95、分配字节；把结果存进 `reports/`。
2. 继续压缩节点读取：v8 fused DFS 已把 child 调用减半，下一步看属性读（text/desc/bounds）是否还能合并/缓存/延迟。
3. 用真机遥测校准 `settledContentFloorMillis=800`、`contentMergeMillis=100`、缓存 TTL 1s/2s；不要凭历史报告猜。
4. 评估每规则 `refresh()` 的 Binder 成本，能否改为按窗口/按代际刷新。
5. 规则预过滤建立包名→规则索引，减少每扫描的规则遍历。
6. 生产环境关闭 detailed 诊断，减少诊断开销。
7. 用 `android-profiler` skill + Perfetto 做一次真机 CPU/Binder 画像，确认匹配 CPU 占比；≥30% 才重新评估 Rust。

### 10.2 什么情况下应当重新评估 Rust

- 真机 Perfetto 显示：在 600+ 节点、50+ 规则的场景下，纯匹配 CPU 占扫描总时间 **≥30%**。
- Kotlin 侧优化已把节点读取压到极限，Binder 成本仍不可接受，且匹配成为新的可测量瓶颈。
- Rust `.so` 能控制在 **<500KB/ABI** 且通过 16KB 对齐与 API 26 加载。
- 能用 `fancy-regex` 或其他方式完整复刻 Java 正则语义，并有逐位一致的测试。
- host PoC 端到端 p95 改善 **≥30%**，峰值内存增加 **≤20%**。

以上五条**全部满足**才建议进入 Android 集成；任一不满足，保持 Kotlin。

### 10.3 最终裁决

| 项目 | 裁决 |
|---|---|
| 现在引入 Rust 做性能优化 | **NO（NOT_NOW）** |
| 第一个 PoC 模块 | **gkd-selector 扁平快照匹配（host-only）** |
| 当前沙箱做 host PoC | **YES（需批准安装 Rust；本轮未装）** |
| 当前沙箱做 Android PoC | **NO（缺 NDK/SDK/磁盘/内存）** |
| 先做 Kotlin 优化 | **YES（首选）** |
| Rust 成为单点故障 | **禁止（强制回退）** |

---

## 附录 A：证据索引

### A.1 环境命令

```bash
nproc; lscpu
free -h; swapon --show; rg 'MemTotal|MemAvailable|SwapTotal|SwapFree' /proc/meminfo
cat /sys/fs/cgroup/memory/memory.limit_in_bytes
cat /sys/fs/cgroup/memory/memory.usage_in_bytes
df -h /; df -i /
du -sh /home/z/my-project/Skip-Ad /home/z/my-project/Skip-Ad/.git
du -sh ~/.gradle ~/.m2 ~/.cargo ~/.rustup 2>/dev/null
java -version; javac -version; gradle --version
rustc --version; cargo --version; rustup --version
gcc --version; clang --version
```

### A.2 仓库状态命令

```bash
git rev-parse --abbrev-ref HEAD
git rev-parse HEAD
git status --porcelain=v1 | awk '{print $1}' | sort | uniq -c
git status --porcelain=v1 | rg '^ D' | wc -l
git diff --summary | rg -c 'mode change'
git diff --numstat | awk '$1!="0" || $2!="0"' | wc -l
git log --oneline -8
git tag --list 'v2.1.4*'
git describe --tags --always
git remote -v
git branch -vv
```

### A.3 关键源码位置

- v8 事件入口：`skip-ad-v8/gkd-app/src/androidMain/kotlin/li/gkd/app/service/A11yService.kt:102-104`
- v8 事件消费：`skip-ad-v8/gkd-app/src/androidMain/kotlin/li/gkd/app/matching/AndroidMatchHost.kt:234-371`
- v8 节点缓存：`skip-ad-v8/gkd-app/src/androidMain/kotlin/li/gkd/app/matching/query/A11yQueryContext.kt:63-70,87-91,190-284`
- v8 规则遍历：`skip-ad-v8/gkd-app/src/commonMain/kotlin/li/gkd/app/matching/query/RuleQuery.kt:26-80`
- v8 选择器：`skip-ad-v8/gkd-selector/src/commonMain/kotlin/li/gkd/selector/**`（约 4,473 行）
- v8 正则：`skip-ad-v8/gkd-selector/src/jvmMain/kotlin/li/gkd/selector/property/RegexCompiler.jvm.kt:3-13`
- v8 调度参数：`skip-ad-v8/gkd-app/src/commonMain/kotlin/li/gkd/app/matching/input/MatchTimingPolicy.kt`
- 遗留扫描：`android-app/src/com/zai/adshield/AdSkipService.java:3549-3878`
- 遗留探针：`android-app/src/com/zai/adshield/AdSkipService.java:3119-3146`
- 遗留规则：`android-app/src/com/zai/adshield/core/RuleEngine.java:328-550`
- 遗留决策：`android-app/src/com/zai/adshield/core/AdDecisionCore.java:457-710`
- 遗留节点：`android-app/src/com/zai/adshield/AdSkipService.java:2480-2566`
- 发布脚本：`scripts/release-build.sh`
- 语言基准：`scripts/bench-language/bench-src/Bench.java`、`scripts/bench-language/results/bench_results.json`
- 基准结论：`docs/OPTIMIZATION-v7.8.0.md`、`docs/LANGUAGE-STRATEGY.md`
- v8 优化证据：`docs/CHANGELOG.md`（ScanBenchmark / fused DFS 段）
- 真机延迟：`reports/latency-v2145-fix/REPORT.md`
- v8 基准工具文档：`docs/matching-engine-debugging.md`（`/debug/benchmark`、`/debug/android/benchmark`）

### A.4 外部资料

- Android JNI 官方指南：https://developer.android.com/training/articles/perf-jni
- Android 16KB 页大小：https://developer.android.com/guide/practices/page-sizes
- NDK 下载（r30 Linux zip 738,633,529 字节）：https://developer.android.com/ndk/downloads
- rustup profiles：https://rust-lang.github.io/rustup/concepts/profiles.html
- fast-anything：https://github.com/EL4CTEO/fast-anything 、https://fastanything.com
- rust-anything：https://github.com/erkamyaman/rust-anything
- JNI marshalling 实测（第三方）：https://connorahaskins.substack.com/p/jni-marshalling-performance-single

---

## 附录 B：本轮明确未执行的事项

| 事项 | 状态 | 原因 |
|---|---|---|
| 安装 Rust/rustup/cargo | **NOT_RUN** | 审计限制：不安装大型工具 |
| 安装 Android NDK/SDK | **NOT_RUN** | 审计限制：不安装大型工具 |
| 执行 Rust 编译 | **NOT_RUN** | 审计限制：不编译、不下载大型依赖 |
| 执行 Gradle 构建 | **NOT_RUN** | 审计限制：不跑可能导致 OOM 的全量构建 |
| 修改业务源码/Gradle/Manifest/版本号 | **NOT_RUN** | 审计限制：纯审计 |
| 修改订阅规则/签名/发布配置 | **NOT_RUN** | 审计限制 |
| 推送/创建 Release/修改 Issue/CDN | **NOT_RUN** | 审计限制 |
| 清理工作树或 Gradle 缓存 | **NOT_RUN** | 审计限制：不覆盖/不清理用户工作 |
| 增加 Swap/调整 cgroup/ulimit | **NOT_RUN** | 审计限制：不改系统资源 |
| 真机 Rust 性能测量 | **NOT_RUN** | 无 Rust 实现、无设备 |
| Android PoC | **NOT_RUN** | 缺 NDK/SDK/资源 |

> 本报告是本轮唯一新增文件。除本报告外，未修改任何已跟踪文件；`git status` 仅因新增本报告而多出一个未跟踪文件。
