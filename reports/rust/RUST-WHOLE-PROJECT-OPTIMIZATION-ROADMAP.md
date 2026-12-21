# Skip-Ad Rust 整体性能优化与渐进式迁移可行性研究报告

> 报告日期：2026-12-18（Asia/Shanghai）
> 项目路径：`/home/z/my-project/Skip-Ad`
> 研究性质：**只读研究，不实施**。本轮未修改任何源码、构建配置、订阅规则、签名、发布状态；未安装 Rust/Cargo/NDK；未执行 Git commit/push/pull/checkout/reset/clean/rebase；未触碰 GitHub/Gitee/Release/Tag/Issue。
> 证据标签：`[A]` 实测（命令输出/真实数据）；`[B]` 代码证据（源码位置明确，但缺性能测量）；`[C]` 理论推测（无直接证据）。无法确认的标记 `UNKNOWN` / `NOT_MEASURED` / `BLOCKED`。
> 旧报告保护：本报告写入前已确认 `reports/rust/RUST-WHOLE-PROJECT-OPTIMIZATION-ROADMAP.md` 不存在；未覆盖 `reports/rust/rust-feasibility-audit.md`。

---

## 0. 执行摘要

### 0.1 一句话结论

**Skip-Ad 不值得为了“整体性能”引入 Rust；只值得在完成真机基线后，对 `gkd-selector` 的纯匹配内核做一个 host-only 的批处理 PoC，用来证伪“Rust 能带来端到端收益”这个假设。** 当前发布包的运行时瓶颈在 `AccessibilityNodeInfo` 的 Binder 读取、事件调度与节点缓存，不在 CPU 规则匹配；规则匹配是微秒级，事件节流是 80~800ms 级。Rust 不能跨越 Binder 边界，若要把匹配搬进 Rust，Java 侧必须先构建整树快照，而快照构建的成本与现状树遍历高度重合。

### 0.2 十一个最终问题的简答（详细论证见 §19）

| 问题 | 简答 |
|---|---|
| 是否值得长期引入 Rust？ | **有条件、有限度地值得**：只作为“纯计算 core”的可选实现，不作为项目主语言；默认关闭，Kotlin 永远是主路径。 |
| 是否值得把规则引擎迁移到 Rust？ | **不值得整体迁移**；只值得迁移 `gkd-selector` 中可批处理、无 Android 依赖的匹配内核，且必须先用 host PoC 证明端到端收益。 |
| 哪些模块最值得迁移？ | `gkd-selector` 匹配内核（P0，仅 PoC）；选择器编译、规则预过滤、订阅 diff（P1，条件迁移）。 |
| 哪些模块绝对不应该为了 Rust 重写？ | `AccessibilityNodeInfo` 读取/遍历、事件分发、服务生命周期、动作执行、Compose UI、更新下载、签名发布脚本、权限/特权模块。 |
| fast-anything 和 rust-anything 是否应该同时使用？ | **不应该作为一条联合流水线使用**。fast-anything 用于 host 侧基准方法与回放思想；rust-anything 用于 record/replay/gate 的迁移纪律。两者都不能分析 Android 真机热路径。 |
| 当前沙箱能完成哪些工作？ | 只读审计、模块地图、性能证据整理、host 侧基准设计；若用户批准安装 Rust，可做 host-only PoC。不能做 Android JNI/NDK 集成。 |
| 完整 Android Rust 集成需要什么资源？ | NDK r28/r30、Android Rust target、8~12GB 可用磁盘、6~8GB RAM 或 4GB+Swap、4 核、API 26+ 且支持 16KB 页大小的测试设备。 |
| 预计可以优化哪些性能指标？ | 目前**没有证据**能优化端到端时延/能耗；理论上只能优化纯匹配 CPU（µs 级），对 p50/p95 的影响 <0.1%（估算）。 |
| 哪些性能收益目前没有证据？ | Rust 对命中率、事件→动作时延、能耗、启动时间、内存、APK 体积的全部收益均 `NOT_MEASURED`；现有数据只支持“Binder 是瓶颈”。 |
| 第一个真正值得实施的 Rust 模块是什么？ | `gkd-selector` 匹配内核 + 扁平节点快照，host-only，结构/文本/vid/关系算子范围，不含 lookaround/backreference 正则。 |
| 需要先完成哪些准备工作？ | 真机基线（Binder 事务数、节点读取数、p50/p95、CPU/内存）、Kotlin 原生优化、host PoC、16KB/API 26 验证、回滚演练。 |

### 0.3 本轮最重要的三个发现

1. **发布代码判定**：当前发布包来自 `skip-ad-v8`（Kotlin 2.4.21 + Gradle 9.8.2 + Compose + GKD 引擎分叉，applicationId `com.zai.adshield`，minSdk 26，compile/target 37），不是 `android-app` 的 Java 7.x 旧线。`android-app` 仍提供官方 keystore，并承担 v7 用户升级到 v8 的兼容历史，但不参与当前发布构建。
2. **历史报告冲突已定位**：v2.1.46 报告声称的 `321a83f6`、`599b961b`、`6a9ae5f4` 在当前仓库与父仓库均不存在；该报告声称的 remote（`xiaobaisha999/Skip-Ad`）、SDK 路径（`/home/z/android-sdk`）、dist APK（`adshield-v2.1.46.apk`）在当前环境均不存在。当前仓库实测 HEAD=`44558538`，领先 origin/main 3 个提交，最高 tag=`v2.1.45`，dist 最新=`v2.1.45`。两份报告**确实来自不同环境或不同沙箱实例**；v2.1.46 报告不能作为当前状态依据，也不应擅自修复。
3. **性能瓶颈的真相**：项目自己的基准（`docs/OPTIMIZATION-v7.8.0.md`、`scripts/bench-language/results/bench_results.json`）显示 Java 稳态匹配 `1,070.9ns/48 节点`，C `261.8ns`；但 v8 的 fused DFS 优化把 child 调用从 `298→149`、`798→399`、`1198→599` 精确减半，说明真正的成本在节点读取（Binder），不在匹配循环。Rust 只能优化后者。

---

## 1. 项目现状

### 1.1 仓库与发布线判定 `[A]`

| 项 | 实测 |
|---|---|
| 仓库根 | `/home/z/my-project/Skip-Ad` |
| 当前分支 / HEAD | `main` / `445585383b75e9cf87240ea58760315de6be7fe2` |
| origin/main | `9344131154e35a9a9642066cefe42d19889efc10` |
| 领先/落后 | `origin/main...HEAD` = `0 3`（本地领先 3） |
| remote | `https://github.com/xiaobaiba999/Skip-Ad.git` |
| 工作树 | `2,700 M` + `13 D` + `1 ??`（`reports/rust/`）；`2,700` 条为 mode change，`191` 个文件有非零行变化，`13` 个文件删除（v8 upload 相关 + upload 图片） |
| tag 最高 | `v2.1.45`；无 `v2.1.46` |
| dist 最新 | `dist/adshield-v2.1.45.apk` 4,314,873 字节；无 v2.1.46 APK |
| 发布报告 | `reports/release/` 目录不存在；`download/v2.1.46-final-release-report.md` 与 `download/release-evidence-v2146.md` 是仓库外历史产物，不对应本仓库当前历史 |

**发布线判定证据**：

- `scripts/release-build.sh` 是唯一官方签名发布入口，执行 `cd "$ROOT/skip-ad-v8"` 后运行 `./gradlew :gkd-android:assembleGkdRelease`；`android-app/` 只作为 `keystore/adshield.keystore` 的来源（`release-build.sh:33,69`）。
- `skip-ad-v8/gkd-android/build.gradle.kts:25` `applicationId = "com.zai.adshield"`；`:32-34` `abiFilters += listOf("arm64-v8a", "x86_64")`；`:120` `packaging.jniLibs.useLegacyPackaging = true`。
- `skip-ad-v8/build.gradle.kts:377-390` `versionName=2.1.45`、`versionCode=97700`、`compileSdk=37`、`minSdk=26`、`targetSdk=37`。
- `dist/adshield-v2.1.45.apk` 内含 `assets/composeResources/li.gkd.app.resources/...`、`li.gkd.android` 命名空间产物、`classes.dex` 6,541,648 字节；与 `android-app` 的 KB 级纯 Java 包不是同一体系。

### 1.2 技术栈 `[A]`

| 层 | 技术 |
|---|---|
| Android 主线 | Kotlin 2.4.21、Gradle 9.8.2、AGP 9.5.0、Compose 1.12.1、Ktor 3.6.1、Room 3.0.3、kotlinx.serialization 1.12.0、kotlinx.coroutines 1.11.0 |
| Android 旧线 | Java 8、`aapt2/javac/ECJ + d8 + zipalign + apksigner`，零第三方依赖 |
| Web/后台 | Next.js 16.1.1、React 19、Prisma 6.11.1、Tailwind/shadcn、Bun/Node |
| 脚本 | Python 41 个、Node/MJS 171 个、Shell 16 个 |
| 构建 | Gradle Kotlin DSL + `buildSrc` 9 个 Kotlin 插件类 |
| CI | GitHub Actions 3 个工作流：issue-gardener、jsdelivr-purge、update-manifest |
| Rust | **仓库内无任何 `.rs`、`Cargo.toml`、`Cargo.lock`** |

### 1.3 规模 `[A]`

- v8 `gkd-app`：957 个 Kotlin 文件；按包统计约 11.4 万行（含测试，近似值）。最大包：`ui` 约 42,935 行、`matching` 约 19,286 行、`subscription` 约 13,266 行、`network` 约 9,220 行、`rule` 约 5,047 行。
- v8 `gkd-selector`：56 个 Kotlin 文件，commonMain 38 个，约 4,473 行；KMP 目标为 JVM + JS（`gkd-selector/build.gradle.kts`）。
- v8 `gkd-db`：31 个 Kotlin 文件；`gkd-hidden-api` 41 个；`gkd-aidl` AIDL；`gkd-a11y-fixture` 1 个；`gkd-android` 只有 manifest/resources。
- v7 `android-app`：31 个 Java 类，约 18,247 行；`AdSkipService.java` 6,253 行、`AdDecisionCore.java` 1,791 行、`MainActivity.java` 1,089 行、`Subscription.java` 921 行、`GkdSelector.java` 868 行、`RuleEngine.java` 697 行、`Json5.java` 315 行；26 个 JVM 测试文件。
- 测试：v8 约 155 个 `*Test.kt`；v7 26 个 Java 测试文件。

---

## 2. Git 工作区状态核对（历史报告冲突）

### 2.1 当前仓库真实状态（只读实测） `[A]`

| 检查项 | 结果 | 证据 |
|---|---|---|
| 仓库真实路径 | `/home/z/my-project/Skip-Ad` | `git rev-parse --show-toplevel` |
| 分支 | `main` | `git rev-parse --abbrev-ref HEAD` |
| HEAD | `445585383b75e9cf87240ea58760315de6be7fe2` | `git rev-parse HEAD` |
| 完整提交历史 | clone 于 2026-12-17 09:57:42 +0000；之后 4 次本地提交：`93441311`（13:36）、`518696a1`（14:31）、`43bd62a2`（15:32）、`44558538`（15:34） | `git reflog --date=iso`、`.git/logs/HEAD` |
| 工作区是否干净 | **否**：`2,700 M` + `13 D` + `1 ??` | `git status --porcelain=v1` |
| 本地 vs 远程 main | 本地领先 3：`origin/main=93441311`，HEAD=`44558538` | `git rev-list --left-right --count origin/main...HEAD` = `0 3` |
| v2.1.46 Tag | **不存在** | `git rev-parse -q --verify refs/tags/v2.1.46` → 空 |
| v2.1.46 APK | **不存在** | `ls dist/*2.1.46*` → 无 |
| v2.1.46 报告所述提交 | `321a83f6`、`599b961b`、`6a9ae5f4` **均不存在** | `git cat-file -t` → MISSING；`git fsck --no-reflogs --unreachable` 无输出 |
| remote URL | `https://github.com/xiaobaiba999/Skip-Ad.git` | `git remote -v` |
| 是否有 reset/checkout/回退 | reflog 只有 clone + 4 次 commit，**无 reset/checkout/rebase** | `git reflog --all` |
| 工作区数量 | 仅 1 个 worktree | `git worktree list` |
| 其他仓库 | `/home/z/my-project/.git`（父项目）存在；其历史为 UUID 提交，不含上述三个 commit | `git -C /home/z/my-project cat-file -t` |
| 沙箱运行时长 | `up 31 min` | `uptime` |

### 2.2 v2.1.46 报告声称 vs 当前实测

| 声称 | 当前实测 | 差异 |
|---|---|---|
| remote `https://github.com/xiaobaisha999/Skip-Ad.git` | `https://github.com/xiaobaiba999/Skip-Ad.git` | 用户名不同（`xiaobaisha999` vs `xiaobaiba999`） |
| HEAD=`6a9ae5f4`，领先 4 | HEAD=`44558538`，领先 3 | `6a9ae5f4` 不存在 |
| 发布提交 `321a83f6`，tag `v2.1.46`@`321a83f6` | 无该提交、无该 tag | 对象不存在 |
| dist `adshield-v2.1.46.apk` 4,318,513 字节 | 无该文件 | 产物不存在 |
| SDK `/home/z/android-sdk` 已安装 | `/home/z/android-sdk` 不存在 | 环境不同 |
| 工作树 clean（`core.fileMode=false` 消噪） | `2,700` 个 mode change 可见，`core.filemode=true` | 配置/环境不同 |
| `~/.gradle` 2GB 缓存保留 | `~/.gradle` 不存在 | 环境不同 |
| v2.1.46 发布报告在 `reports/release/` | `reports/release/` 目录不存在；报告在仓库外 `download/` | 路径不同 |

### 2.3 差异来源分析

**结论：两份报告确实来自不同环境或不同沙箱实例；v2.1.46 报告不能由当前仓库状态复现。** 证据链：

1. **对象缺失是硬证据**：`321a83f6`、`599b961b`、`6a9ae5f4` 在当前仓库和父仓库都不存在，`git fsck` 也没有不可达对象。如果这些提交曾在当前克隆中创建，至少会留下对象或 reflog；现在两者都没有。
2. **remote 不同**：v2.1.46 报告写 `xiaobaisha999`，当前 origin 是 `xiaobaiba999`。这不是同一个远程配置。
3. **环境不同**：v2.1.46 报告写 SDK 在 `/home/z/android-sdk`、`~/.gradle` 有 2GB 缓存；当前两者都不存在。当前沙箱 `up 31 min`，说明近期重启过；只有 `/home/z/my-project` 下的部分文件持久化，SDK/Gradle 缓存等环境目录没有保留。
4. **产物只在 `download/`**：v2.1.46 报告与证据档位于 `/home/z/my-project/download/`，不在 Skip-Ad 仓库内；它们是上一轮会话的交付物，不是当前仓库的提交历史。
5. **旧 Rust 审计报告与当前状态一致**：`reports/rust/rust-feasibility-audit.md` 记录 HEAD=`44558538`、领先 3、最高 tag=`v2.1.45`、dist 只有 v2.1.45，与当前实测完全吻合。这说明旧 Rust 审计是在当前环境完成的；v2.1.46 报告是在另一个环境完成的。

**处理裁决**：

- 不 fetch、不 pull、不 checkout、不 reset、不补建 tag、不复制 APK、不修改 remote。
- v2.1.46 报告与证据档标记为 **UNVERIFIED_HISTORICAL**：可作为“曾经计划/声称的发布内容”参考，不能作为当前发布状态、Git 状态或产物状态的依据。
- 当前 Rust 研究一律以 §2.1 的实测为准。
- 若用户需要确认 v2.1.46 的真实发布状态，必须由用户在原环境或远程 GitHub 上核对；本轮无凭据、无网络写权限，且禁止 fetch/pull，因此标记 `BLOCKED`。

---

## 3. 完整项目模块地图

### 3.1 v8 Gradle 模块 `[A]`

| 模块 | 路径 | 语言 | 主要职责 | 是否在正式运行路径 |
|---|---|---|---|---|
| `:gkd-android` | `skip-ad-v8/gkd-android` | 资源/Manifest + Gradle | 应用壳、签名、ABI、Manifest、图标 | 是（APK 壳） |
| `:gkd-app` | `skip-ad-v8/gkd-app` | Kotlin | 无障碍服务、匹配、订阅、网络、存储、UI、诊断 | 是（主逻辑） |
| `:gkd-selector` | `skip-ad-v8/gkd-selector` | Kotlin KMP | GKD 选择器解析、编译、匹配、FastQuery | 是（匹配内核） |
| `:gkd-db` | `skip-ad-v8/gkd-db` | Kotlin + Room | 订阅、配置、日志、快照持久化 | 是（存储） |
| `:gkd-hidden-api` | `skip-ad-v8/gkd-hidden-api` | Kotlin/AIDL | 隐藏 API 反射/特权调用 | 是（特权路径） |
| `:gkd-aidl` | `skip-ad-v8/gkd-aidl` | AIDL | 特权服务 IPC 接口 | 是（Shizuku/特权） |
| `:gkd-a11y-fixture` | `skip-ad-v8/gkd-a11y-fixture` | Kotlin | 无障碍测试 fixture | 否（测试） |

### 3.2 v8 `gkd-app` 包地图 `[A]`（行数为近似值，含测试）

| 包 | 约行数 | 主要职责 | Rust 适配性 |
|---|---:|---|---|
| `ui` | 42,935 | Compose 页面、组件、主题、导航、设置、订阅编辑、日志、快照 | 不适合（Android/Compose） |
| `matching` | 19,286 | 事件消费、节点查询、规则执行、动作、诊断、调度 | 仅 `query` 的纯匹配部分适合 |
| `subscription` | 13,266 | 订阅解析、规则编译、分类、编辑、内置订阅 | 仅解析/diff 的纯计算部分条件适合 |
| `network` | 9,220 | Ktor/OkHttp、更新检查、下载、反馈上传、镜像路由 | 不适合（I/O 主导） |
| `rule` | 5,047 | 规则模型、状态、分组、作用域、限制 | 仅预过滤索引适合（数据量小） |
| `snapshot` | 3,282 | 截图、快照、分享、规则快照 | 不适合（Android 图形/IPC） |
| `record` | 2,593 | 引擎日志、延迟统计、触发统计、运行记录 | 不适合（I/O/DB） |
| `storage` | 2,592 | 文件存储、导出、迁移、日志归档 | 不适合（文件 I/O） |
| `priv` | 2,315 | Shizuku/ROOT 特权、输入注入 | 禁止（安全/Android IPC） |
| `development` | 2,031 | 调试服务、基准、模拟节点、诊断路由 | 仅基准工具可借鉴 |
| `settings` | 1,866 | 设置仓库、开关、配置 | 不适合 |
| `util` | 1,838 | 工具、屏幕、时间、日志 | 部分纯函数适合，但收益极低 |
| `permission` | 1,398 | 权限检查、引导 | 不适合 |
| `platform` | 1,294 | 平台抽象、Android/JVM 差异 | 不适合 |
| `logging` | 1,154 | 日志门面、文件日志 | 不适合 |
| `backup` | 839 | 备份/恢复 | 不适合 |
| `data` | 830 | 数据计算、坐标、尺寸 | 部分纯函数适合，但数据量小 |
| `font` | 785 | 字体加载 | 不适合 |
| `notif` | 763 | 通知、前台服务 | 不适合 |
| `model` | 565 | 数据模型 | 不适合 |
| `app` | 555 | 应用入口、生命周期 | 不适合 |
| `crash` | 293 | 崩溃捕获 | 不适合 |
| `a11y` | 188 | 无障碍工具 | 不适合 |
| `state` | 143 | 运行时计数 | 不适合 |
| `external` | 118 | 外部链接 | 不适合 |
| `error` | 84 | 错误模型 | 不适合 |
| `time` | 63 | 时间工具 | 不适合 |
| `inspection` | 41 | 检查接口 | 不适合 |

### 3.3 v7 Java 旧线 `[A]`

| 类 | 约行数 | 职责 | 是否仍在发布路径 |
|---|---:|---|---|
| `AdSkipService` | 6,253 | 7.x 无障碍服务、事件、扫描、点击、学习 | 否（7.x 旧线） |
| `AdDecisionCore` | 1,791 | 决策核心、树遍历、候选、倒计时 | 否 |
| `MainActivity` | 1,089 | WebView 壳、JSBridge、设置 | 否 |
| `Subscription` | 921 | 订阅解析、规则编译 | 否 |
| `GkdSelector` | 868 | 选择器解析/匹配 | 否 |
| `RuleEngine` | 697 | 规则匹配、文本/vid、倒计时 | 否 |
| `SubscriptionManager` | 674 | 订阅缓存、瘦身、匹配 | 否 |
| `Net` | 454 | GitHub API、更新检查、反馈 | 否 |
| `UpdateManifest` | 400 | 多源更新清单 | 否 |
| `RestoreGuard` | 378 | 恢复/自愈 | 否 |
| `ComplianceGuard` | 373 | 合规守卫 | 否 |
| `Downloader` | 358 | 系统下载器 | 否 |
| `KeepAliveReceiver` | 340 | 保活/心跳 | 否 |
| `Json5` | 315 | JSON5 解析 | 否 |
| `HumanTap` | 273 | 人手点击模拟 | 否 |
| `RuleMerge` | 230 | 规则合并 | 否 |
| `PowerGovernor` | 211 | 功耗治理 | 否 |
| `LearnGovernor` | 201 | 学习治理 | 否 |
| 其他 | — | 崩溃、广播、更新、规则路由等 | 否 |

**v7 的真实价值**：

- **签名身份**：`android-app/keystore/adshield.keystore` 是官方签名来源（`scripts/release-build.sh:33,69`），v8 发布仍依赖它。
- **升级兼容**：v7 manifest `package="com.zai.adshield"`、`versionCode=86400`、`versionName=7.15.14`；v8 同包名、`versionCode=97700`，同签名，理论上 v7 用户可直接覆盖升级到 v8。v7 仍影响旧用户升级链。
- **不在当前构建**：`skip-ad-v8/settings.gradle.kts` 不 include `android-app`；`release-build.sh` 只把它当 keystore 来源。v7 不参与当前 APK 编译。
- **结论**：v7 不是“死代码”，但也不是当前发布主路径；Rust 迁移不应以 v7 为目标，也不能破坏 v7→v8 的升级兼容（包名、签名、versionCode 单调递增）。

### 3.4 Web、脚本、CI、构建 `[A]`

| 类别 | 路径/数量 | 语言 | 职责 | 是否在 Android 运行路径 |
|---|---|---|---|---|
| Web 前端/后台 | `src/`（Next.js 16.1.1） | TypeScript/React | 规则台、订阅管理、展示 | 否 |
| 数据库 | `prisma/schema.prisma`、`db/custom.db` | Prisma/SQLite | Web 数据 | 否 |
| Python 脚本 | `scripts/*.py` 41 个 | Python | 发布清单、APK 元数据、图标生成、反馈答复、版本补丁 | 否（发布工具） |
| Node 脚本 | `scripts/*.mjs` 171 个 | JavaScript/TypeScript | 发布、Issue、CDN、基准、VLM 扫描 | 否（发布/运维） |
| Shell 脚本 | `scripts/*.sh` 16 个 | Bash | 构建、推送、镜像、测试 | 部分（`release-build.sh` 是发布入口） |
| Gradle 插件 | `skip-ad-v8/buildSrc` 9 个 Kotlin 类 | Kotlin | 签名、资源校验、构建资产、Git 信息 | 是（构建期） |
| CI | `.github/workflows` 3 个 | YAML | Issue 归并、jsDelivr 清理、更新清单 | 否（运维） |
| 测试 | v8 155 个 `*Test.kt`；v7 26 个 Java 测试 | Kotlin/Java | 单元/回归/矩阵 | 是（质量门） |

### 3.5 模块调用关系（当前 v8 运行时）

```text
Android 系统
  │ AccessibilityEvent
  ▼
A11yService.onAccessibilityEvent()            [androidMain/service/A11yService.kt:102]
  ▼
AndroidMatchHost.onA11yEvent()                [androidMain/matching/AndroidMatchHost.kt:234]
  ├─ 事件准入/节流  MatchInputs.acceptAccessibility() + MatchTimingPolicy
  ├─ 事件队列      eventDeque + consumeEvent()
  ▼
AndroidMatchHost.queryAction()                [androidMain/matching/AndroidMatchHost.kt:~1130]
  ├─ 根节点/节点缓存  A11yQueryContext
  ├─ 规则遍历       RuleQuery.queryRules()
  │    ├─ 规则状态/作用域  ResolvedRule / RuleStatus
  │    ├─ 选择器匹配     A11yQueryContext.queryRule()
  │    │    └─ gkd-selector  Selector.match()/FastQuery/RegexCompiler
  │    └─ 每规则 refresh  nodes.refresh()
  ├─ 动作执行       ActionPerformer（手势/performAction/特权）
  ├─ 记录/诊断      MatchLatencyStats / MatchNodeMetrics / EngineEventLogWriter
  └─ 存储           Db（Room）/ AppStorage
  ▼
动作结果 → 日志/统计 → 下一轮调度
```

---

## 4. 性能瓶颈分析

### 4.1 方法与证据分级

- `[A] 实测`：有命令输出、真实设备遥测或已提交的基准数据。
- `[B] 代码证据`：源码位置明确，能证明“存在某种成本”，但没有该成本的测量值。
- `[C] 理论推测`：基于架构/语言的推断，没有项目内数据。
- 任何 `[B]`/`[C]` 不得直接写成“瓶颈”；必须写成“候选瓶颈，需要测量”。

### 4.2 Android 运行时

| 候选瓶颈 | 证据级别 | 证据 | 结论 |
|---|---|---|---|
| `AccessibilityNodeInfo` 读取 / Binder | `[A]` 间接 + `[B]` | `A11yQueryContext.kt:190-226` 每个节点属性/子节点/父节点都是 Binder 调用；`docs/CHANGELOG.md` ScanBenchmark 记录 fused DFS 后 child 调用 `149/399/599`、属性读 `1,351/3,601/5,401`（150/400/600 节点）；`reports/latency-v2145-fix/REPORT.md` 真机事件→动作 p50 52~383ms、p95 365~2028ms | **首要候选瓶颈**；但单次 Binder 成本 `NOT_MEASURED`，需要真机 `AndroidMatchBenchmark` |
| 节点树遍历 | `[B]` | `A11yQueryContext.getDescendants/traverseChildren`、`RuleQuery.queryRules` 的 DFS；预算 150~600 节点 | 与 Binder 读取同源；遍历本身是 CPU，成本远小于 Binder |
| 节点属性获取 | `[B]` | `getA11Child/getA11Parent/getA11ByText/getA11ById`；`MatchNodeMetrics` 可按 Root/Child/Parent/FindText/FindId/Refresh 计数 | 需要真机计数；当前仓库无存储结果 |
| 节点缓存 | `[A]` 设计 + `[B]` 成本 | `A11yQueryContext.kt:63-70` TTL 1s（有 text）/2s（无 text）；三个 `LruCache`；`clearNodeCache` 全清 | 缓存命中降低 Binder，但陈旧子树会遮蔽新广告节点；需用遥测校准 TTL |
| 事件处理/调度 | `[A]` 参数 + `[B]` 成本 | `MatchTimingPolicy`：100ms 合并、800ms 稳态地板、500ms forced 节拍、300ms follow-up；`AndroidMatchHost.eventDeque` 串行消费 | 调度延迟是用户感知时延的主要来源；不是 CPU 瓶颈 |
| 规则匹配 | `[A]` 合成基准 + `[B]` 真实路径 | Java 合成基准 `1,070.9ns/48 节点`；v8 真实路径 `A11yQueryContext.queryRule` + `gkd-selector` | 匹配 CPU 是 µs 级；在端到端中占比 `NOT_MEASURED`，估算 <1% |
| 正则匹配 | `[B]` | `RegexCompiler.jvm.kt:6` 使用 Kotlin `Regex`（`java.util.regex`）；简单正则快路径；选择器长度上限 256 | 正则编译/匹配成本 `NOT_MEASURED`；语义兼容是 Rust 的主要风险 |
| 字符串处理 | `[B]` | v7 `lowerAscii` 零分配、预编译 Pattern；v8 Kotlin 字符串/序列化 | 已优化；不是首要瓶颈 |
| 内存分配/GC | `[C]` | `A11yQueryContext` 的 `LruCache`、`Sequence`、`ArrayList`；`RuleQuery` 每规则 `Cand`；Compose UI | 无 GC/分配测量；需要 Perfetto/Allocation Tracker |
| CPU 使用率 | `[C]` | 无真机 CPU 采样 | `NOT_MEASURED` |
| 线程调度/锁竞争 | `[B]` | `AndroidMatchHost.eventDeque` 的 `synchronized`、`sourceLock`、`floorCompensationLock`；`MatchCoordinator` 多处 `synchronized`；`EngineEventLogWriter` 单协程 Channel | 锁竞争 `NOT_MEASURED`；事件串行是设计选择，不是明显瓶颈 |

### 4.3 规则引擎

| 候选瓶颈 | 证据级别 | 证据 | 结论 |
|---|---|---|---|
| 规则解析 | `[B]` | `RawSubscriptionParser.kt`（543 行）+ `li.songe.json5`；订阅加载/更新时执行 | 冷路径；不是运行时瓶颈 |
| 选择器解析/编译 | `[A]` 合成基准 + `[B]` | `SelectorProgram.compile`；`bench-language` Java 编译 `219µs/套`（24 条选择器） | 冷路径；Rust 收益不可见 |
| 条件计算/节点匹配 | `[A]` 合成基准 + `[B]` | `ExpressionEvaluator.kt`（159 行）、`SelectorProgram.kt`（350 行）、`FastQuery.kt` | 匹配 CPU µs 级；唯一可批处理的 Rust 候选 |
| 多规则批量匹配 | `[B]` | `RuleQuery.queryRules` 按规则顺序遍历；每规则可能 refresh source；`A11yQueryContext.queryRule` | 批处理可减少 JNI，但不能减少 Binder 节点读取 |
| 重复计算 | `[B]` | 规则预过滤（包名/全局组/activityIds/matchTime）已存在；选择器预编译；FastQuery 直查 | 已有优化；剩余重复计算 `NOT_MEASURED` |
| 规则缓存 | `[B]` | 规则在订阅加载时编译为 `ResolvedRule`；`RuleRuntime`/`RuleExecutionState` 管理状态 | 冷路径缓存已存在；运行时状态查询不是瓶颈 |

### 4.4 其他模块

| 模块 | 证据级别 | 证据 | 结论 |
|---|---|---|---|
| JSON/JSON5 | `[B]` | v8 `SubscriptionJson` 用 `li.songe.json5`；v7 `Json5.java` 315 行；内置 `667.json5` 1,408,565 字节 | 冷路径；Rust 收益不可见 |
| 网络请求 | `[B]` | `UpdateClient.kt`（517 行）Ktor/OkHttp；多源更新、下载、镜像 | I/O 主导；Rust 不能改善网络 |
| 数据存储 | `[B]` | `gkd-db` Room；`EngineEventLogWriter` 批量写库、保留 800 条 | I/O 主导；Rust 收益不可见 |
| 日志处理 | `[B]` | `EngineEventLogWriter` Channel 256、批 16 条、单协程；`LogUtils` | 已异步/批量；不是匹配瓶颈 |
| 大集合操作 | `[C]` | 订阅/规则列表、UI 列表、Compose 状态 | 无测量；UI 不在 Rust 范围 |
| 图片/快照 | `[B]` | `snapshot` 包、Compose Coil、Android Bitmap | Android API；禁止 Rust |
| 动作执行 | `[B]` | `ActionPerformer`（426 行）手势/performAction/特权 | Android API/Binder；禁止 Rust |

### 4.5 结论：真正的瓶颈与测量缺口

**有证据支持的瓶颈**：

1. **节点读取的 Binder 成本**（`[A]` 间接：调用次数硬计数；`[B]`：每节点 Binder）。这是 v8 运行时最大的成本项，也是 fused DFS 优化的目标。
2. **事件调度延迟**（`[A]` 参数 + 真机 p50/p95）。稳态页 800ms 地板、100ms 合并、500ms forced 节拍直接决定用户感知的“跳过速度”。
3. **规则匹配 CPU**（`[A]` 合成基准 1,070.9ns/48 节点）。它是真实成本，但量级远小于 Binder 和调度。

**没有证据的“伪瓶颈”**：

- “循环多所以慢”：不能由循环次数推断；必须有 CPU 采样或端到端计时。
- “JSON 解析慢”：冷路径，且数据量 1.4MB 只在订阅加载时解析一次。
- “正则慢”：选择器数量有限，且已有简单正则快路径；没有测量就不能判定。
- “Kotlin 比 Rust 慢所以整体慢”：语言差异只影响 CPU 匹配，不影响 Binder/调度。

**测量缺口（必须补）**：

| 缺口 | 如何测量 | 当前状态 |
|---|---|---|
| 单次 Binder 读取成本 | `AndroidMatchBenchmark` 的 `ProcessCounters`（sent/received transactions）+ `MatchNodeMetrics` | `NOT_MEASURED`（仓库无存储结果） |
| 每扫描节点读取数 | `MatchNodeMetrics` 的 Root/Child/Parent/FindText/FindId/Refresh 计数 | `NOT_MEASURED` |
| 规则匹配 CPU 占比 | Perfetto CPU 采样 + `android-profiler` skill | `NOT_MEASURED` |
| 事件→动作 p50/p95 | `MatchLatencyStats` 真机导出 | 有 3 台设备历史数据，当前版本无新数据 |
| GC/分配 | Perfetto/Allocation Tracker | `NOT_MEASURED` |
| 能耗 | 电池/电流采样 | 仅有项目注释中的 19.1mWh/5h，非本轮实测 |
| 16KB 页大小兼容 | `llvm-objdump`/`check_elf_alignment.sh` + Android 15+ 设备 | `NOT_MEASURED`（无 NDK/设备） |

---

## 5. Rust 迁移价值排序

### 5.1 评估维度

对每个模块评估：是否适合 Rust、能否带来实际提升、JNI 成本、跨语言复制、可批处理、可直接用 Rust 库、是否需要重写算法、内存增量、APK 增量、Android API 兼容、旧设备、维护成本、是否可保留 Kotlin/Java 回退。

### 5.2 排序表

| 优先级 | 模块 | 适合 Rust？ | 实际收益 | JNI/复制 | 批处理 | 重写量 | 内存/APK | 兼容/维护 | 结论 |
|---|---|---|---|---|---|---|---|---|---|
| **P0** | `gkd-selector` 匹配内核（扁平快照） | 是（纯计算） | 低（估算 10~20µs/扫描，端到端 <0.1%） | 2 次 JNI/扫描；快照构建在 Java 侧 | 是 | 中（选择器语义/关系算子） | 内存 +（快照缓冲）；APK +0.5~3MB/ABI（估算） | 中（ABI/16KB/正则语义） | **仅 host PoC，目标是证伪** |
| **P1** | 选择器解析/编译 | 是（纯计算） | 极低（冷路径） | 1 次批量 | 是 | 中（语法兼容） | 低 | 中（语法差异） | 条件迁移：仅当编译成为可测量瓶颈 |
| **P1** | 规则预过滤索引 | 是（纯计算） | 极低（数据量小） | 低 | 是 | 低 | 低 | 低 | 条件迁移：收益不足则保留 Kotlin |
| **P1** | 订阅 diff/合并 | 是（纯计算） | 低（冷路径） | 1 次批量 | 是 | 中 | 低 | 中（语义） | 条件迁移：仅当订阅更新成为瓶颈 |
| **P2** | JSON5 订阅解析 | 是（纯计算） | 极低（冷路径） | 低 | 是 | 低~中 | 低 | 低 | 暂时保留 Kotlin（`li.songe.json5` 已够用） |
| **P2** | 网络客户端 | 否（I/O 主导） | 无 | 高 | 否 | 高 | 高 | 高 | 保留 Kotlin/Ktor |
| **P2** | 存储层 | 否（I/O/DB） | 无 | 高 | 否 | 高 | 高 | 高 | 保留 Room/AppStorage |
| **P2** | 日志 | 否（I/O） | 无 | 高 | 否 | 中 | 高 | 高 | 保留 Kotlin |
| **P2** | 快照/图片 | 否（Android API） | 无 | 极高 | 否 | 高 | 高 | 高 | 保留 Kotlin |
| **P2** | 动作执行 | 否（Binder/手势） | 负 | 极高 | 否 | 高 | 高 | 高 | 保留 Kotlin |
| **P3** | `AccessibilityNodeInfo` 读取/遍历 | **禁止** | 负 | 极高（每节点） | 否 | 不可行 | — | 高 | **绝不迁移** |
| **P3** | 事件分发/服务生命周期 | **禁止** | 负 | 极高 | 否 | 不可行 | — | 高 | **绝不迁移** |
| **P3** | Compose UI | **禁止** | 无 | 极高 | 否 | 不可行 | — | 高 | **绝不迁移** |
| **P3** | 更新/下载 | **禁止** | 无 | 高 | 否 | 高 | 高 | 高（安全） | **绝不迁移** |
| **P3** | 签名/发布/权限/特权 | **禁止** | 无 | — | 否 | 不可行 | — | 高 | **绝不迁移** |

### 5.3 P0/P1/P2/P3 说明

- **P0（优先研究，但只做 PoC）**：`gkd-selector` 匹配内核。它是唯一同时满足“纯计算、无 Android API、无 `AccessibilityNodeInfo`、可批处理、可减少 JNI 次数”的模块。即使如此，收益预期仍应标记为低；PoC 的目标是**证伪**，不是证明。
- **P1（有条件迁移）**：选择器编译、规则预过滤、订阅 diff。只有在真机基线证明它们是可测量瓶颈时才迁移；否则保留 Kotlin。
- **P2（暂时保留原语言）**：JSON5、网络、存储、日志、快照、动作执行。它们要么冷路径，要么 I/O/Android API 主导，Rust 收益不可见。
- **P3（明确不建议）**：`AccessibilityNodeInfo`、事件分发、服务生命周期、Compose UI、更新下载、签名/权限/特权。它们是 Android 平台边界或安全边界，Rust 化只会增加风险。

---

## 6. 混合架构设计

### 6.1 职责划分

**Kotlin/Java 保留**：

- `AccessibilityService` 生命周期、事件接收、前台追踪、权限/特权。
- `AccessibilityNodeInfo` 读取、节点缓存、Binder 交互。
- 事件准入、节流、调度、补偿扫描。
- 规则执行顺序、动作执行（手势/performAction/特权）、结果校验。
- 订阅管理、网络、更新、下载、存储、日志、诊断。
- Compose UI、设置、订阅编辑、快照/分享。
- 签名、发布、CI、安全边界。

**Rust 负责**：

- 纯计算：选择器匹配、选择器编译（可选）、规则预过滤（可选）、文本归一化（可选）、正则子集（可选）、订阅 diff（可选）。
- 不持有 Android 对象、不持有用户数据、不执行动作、不直接访问网络/文件。
- 通过扁平快照输入，通过命中数组输出；无状态、可重放、可测试。

**JNI 桥**：

- 只做数据编组、版本校验、错误码转换、缓冲区管理。
- 不包含业务逻辑；不回调 Kotlin；不异步；不新建线程。

### 6.2 架构图

```mermaid
flowchart TB
  subgraph Android["Android 平台层（Kotlin/Java）"]
    A11y["AccessibilityService<br/>事件接收/前台追踪"]
    Host["AndroidMatchHost<br/>准入/节流/调度/补偿"]
    Query["A11yQueryContext<br/>节点读取/缓存/快照构建"]
    Action["ActionPerformer<br/>手势/performAction/特权"]
    Subs["SubscriptionManager<br/>订阅/规则编译"]
    UI["Compose UI / 设置 / 日志"]
    Net["Network / Update / Storage"]
  end

  subgraph Bridge["JNI 桥（薄）"]
    ABI["ABI 版本/自检"]
    Snap["快照编组"]
    Hits["命中解码"]
    Err["错误码/回退"]
  end

  subgraph Rust["Rust Core（纯计算，无 Android）"]
    Sel["selector-match<br/>选择器匹配"]
    Compile["selector-compile<br/>可选"]
    Pre["rule-prefilter<br/>可选"]
    Diff["subscription-diff<br/>可选"]
  end

  A11y --> Host --> Query
  Query -->|扁平快照| ABI --> Snap --> Sel
  Sel --> Hits --> Query
  Query --> Action
  Subs -->|规则集| ABI
  Err -->|加载失败/不一致/退化| Query
  UI --> Host
  Net --> Subs
```

**ASCII 版（关键路径）**：

```text
AccessibilityEvent
  -> A11yService.onAccessibilityEvent
  -> AndroidMatchHost.onA11yEvent
       -> MatchInputs.acceptAccessibility (100ms merge / 800ms floor)
       -> eventDeque -> consumeEvent -> queryAction
            -> A11yQueryContext (Binder reads + LruCache)
            -> build flat snapshot (Java)
            -> JNI: nativeMatch(ruleSet, snapshot, outHits)
                 -> Rust selector-match (pure compute)
            -> decode hits
            -> ActionPerformer (gesture/performAction/privileged)
            -> logs/stats
```

### 6.3 调用流程（正常路径）

1. 系统回调 `AccessibilityEvent`。
2. `A11yService` 转发 `matchHost.onA11yEvent`。
3. `AndroidMatchHost` 做事件准入、节流、队列串行化。
4. `queryAction` 获取根节点、清缓存、准备查询上下文。
5. `A11yQueryContext` 按需读取节点（Binder），构建扁平快照。
6. JNI 桥校验 ABI/自检，调用 `nativeMatch`。
7. Rust 匹配器在快照上执行规则，返回命中数组。
8. Kotlin 解码命中，按原规则顺序执行动作。
9. 记录延迟/诊断/日志。
10. 调度下一轮（follow-up/forced/补偿）。

### 6.4 Rust Core 与平台层解耦

- Rust Core 只依赖 `core`/`alloc` 与少量纯 Rust crate（如 `regex`/`fancy-regex`），不依赖 JNI、Android、Kotlin。
- 桥接层单独一个 crate（`skipad-jni`），只包含 `#[no_mangle] extern "C"` 函数和 JNI 胶水；Core 可以在 host 上用纯 Rust 测试。
- 输入输出是普通字节数组/结构体，不包含任何平台类型。
- 规则集、快照、命中结果都有版本化布局；Core 不解析 JSON/JSON5（订阅解析仍在 Kotlin），只接收已编译的选择器 IR 或源码（按阶段）。

### 6.5 统一规则执行接口

```kotlin
interface RuleMatcher {
    val name: String
    fun supports(ruleSet: RuleSetDescriptor): Boolean
    fun match(snapshot: NodeSnapshot, ruleSet: RuleSetHandle): MatchResult
}

class KotlinRuleMatcher : RuleMatcher { /* 现有 gkd-selector 路径 */ }
class RustRuleMatcher(private val bridge: RustBridge) : RuleMatcher { /* JNI 路径 */ }

class FallbackRuleMatcher(
    private val primary: RuleMatcher,
    private val fallback: RuleMatcher,
) : RuleMatcher {
    // 加载失败/ABI 不匹配/结果不一致/性能退化 -> fallback
}
```

- 两个实现必须使用**同一份快照**，否则比较不公平。
- `RuleSetDescriptor` 声明选择器特性（是否含 lookaround/backreference、是否含自定义属性），Rust 不支持时整体回退 Kotlin，不做“部分支持”。
- 结果必须逐位一致（节点索引、规则索引、匹配偏移、顺序）。

### 6.6 正则兼容策略

**问题**：JVM 侧 `RegexCompiler.jvm.kt:6` 使用 Kotlin `Regex`（底层 `java.util.regex`），支持 lookaround、backreference 等完整语义；Rust `regex` crate 不支持这些特性。

**策略**：

1. **分类选择器**：在规则编译阶段扫描选择器源码，标记 `RUST_SAFE`（纯文本/结构/vid/简单正则）与 `KOTLIN_ONLY`（lookaround/backreference/不支持的语法）。
2. **整体回退**：一个规则集只要包含 `KOTLIN_ONLY` 选择器，整个规则集走 Kotlin；Rust 不做“部分匹配”。
3. **Rust 侧使用 `fancy-regex`**（如需要 lookaround/backreference），但必须用同一语料做逐位一致性测试；`fancy-regex` 比 `regex` 慢，性能收益可能消失。
4. **测试语料**：`gkd-selector` 的 11 个测试文件 + 内置 667 订阅 + 边界用例（空文本、Unicode、超长、深树、重复节点、同坐标）。
5. **失败即回退**：任何不一致、超时、异常 → Kotlin；记录诊断；不静默改变语义。

---

## 7. JNI 接口设计

### 7.1 原则

1. **每扫描最多 2 次 JNI**：进（快照）、出（命中）；规则集加载是冷路径，单独一次。
2. **只传原始类型与 `ByteBuffer`**：不传 `AccessibilityNodeInfo`、`String`、`List`、Kotlin 对象。
3. **同步调用**：Rust 不新建线程、不回调 Java、不异步。
4. **错误码优先**：Rust 不抛 Java 异常；Java 侧映射为现有异常类型。
5. **版本先行**：`nativeAbiVersion()` + 自检向量；不匹配立即回退。
6. **缓冲区复用**：直接 `ByteBuffer` 加载时分配，按最大树规模扩容；避免每扫描分配。
7. **无状态 Core**：Rust 不持有用户数据/规则状态；规则集用 opaque handle 管理。

### 7.2 C ABI（建议）

```c
// 版本与自检
int32_t skipad_abi_version(void);
int32_t skipad_self_test(void);

// 规则集（冷路径）
int64_t skipad_rule_set_create(
    const uint8_t* selector_sources_utf8,
    int32_t selector_sources_len,
    const int32_t* selector_offsets,   // len = selector_count + 1
    int32_t selector_count,
    const int32_t* rule_to_selector,   // len = rule_count
    int32_t rule_count
);
void skipad_rule_set_destroy(int64_t handle);

// 匹配（热路径）
int32_t skipad_match(
    int64_t rule_set_handle,
    const uint8_t* snapshot,
    int32_t snapshot_len,
    int32_t* out_hits,                 // [nodeIndex, ruleIndex, matchOffset] * capacity
    int32_t out_capacity,
    int32_t* out_hit_count
);

// 错误信息（可选）
int32_t skipad_last_error(char* buffer, int32_t buffer_len);
```

- `out_hits` 容量不足时返回 `SKIPAD_ERR_CAPACITY`，并写入所需容量；Java 扩容后重试一次。
- 所有指针只在调用期间有效；Rust 不保留。
- `snapshot` 是只读；Rust 不修改。
- `rule_set_handle` 由 Rust 分配/释放；Java 不解释其内容。

### 7.3 数据布局

```text
SnapshotHeader (24 bytes):
  u32 magic            // 'GKDS'
  u32 abi_version
  u32 node_count
  u32 string_bytes
  u32 child_index_count
  u32 flags

NodeRecord (64 bytes each):
  i32 parent_idx       // -1 = root
  i32 child_start
  i32 child_count
  i32 text_off, text_len
  i32 desc_off, desc_len
  i32 vid_off, vid_len
  i32 cls_off, cls_len
  i16 bounds[4]        // left/top/right/bottom; INT16_MIN = unknown
  u16 flags            // visible/clickable/scrollable/editable/leaf
  u16 reserved

StringPool: UTF-8 bytes
ChildIndexArray: u32[]
```

- 节点顺序与 Kotlin DFS 前序一致；`parent_idx`/`child_start` 支持关系算子。
- `bounds` 用 `i16`（屏幕坐标 < 32768）；未知用哨兵。
- 字符串池按节点顺序追加；空字符串长度 0。
- 快照构建在 Java 侧完成，构建耗时必须计入端到端。

### 7.4 内存与生命周期

- Java 拥有快照/命中缓冲区；Rust 只借用。
- 规则集 handle 由 Rust 拥有；Java 在订阅更新/进程退出时 `destroy`。
- 不缓存 `jclass`/`jmethodID` 到 Rust 静态变量，除非桥接层明确管理 `global ref`；第一版不需要回调，避免这类复杂性。
- JNI 局部引用只在当前调用内有效；不在 Rust 侧长期持有。
- 缓冲区扩容策略：初始 64KB，按最大节点数/字符串量增长；上限可配置；超过上限回退 Kotlin。
- 内存泄漏防护：`destroy` 幂等；进程退出前清理；诊断记录 handle 数量。

### 7.5 异常与错误

- Rust 侧 `catch_unwind` 或 `panic=abort`：推荐 `panic=abort`（cdylib），避免跨 JNI unwind 的未定义行为；Java 侧只看到错误码/加载失败。
- 错误码：`OK`、`ERR_ABI`、`ERR_SNAPSHOT`、`ERR_RULE_SET`、`ERR_CAPACITY`、`ERR_TIMEOUT`、`ERR_INTERNAL`。
- Java 侧将错误码映射为现有异常/日志；不把 Rust 错误暴露给用户。
- 任何错误 → 该次匹配回退 Kotlin；连续错误 → 熔断。

### 7.6 线程与调度

- `nativeMatch` 在调用线程同步执行；不新建线程、不使用 `tokio`。
- 不在 Rust 侧调用 JNI 回调；不需要 `AttachCurrentThread`。
- 匹配耗时应有时长上限（例如 5ms），超时返回 `ERR_TIMEOUT` 并回退；避免恶意规则/超大树卡住事件线程。
- 与 Kotlin 的串行匹配器一致：同一时刻只有一个匹配调用。

### 7.7 版本管理

- `skipad_abi_version()` 每次接口/布局变更递增。
- `SnapshotHeader.abi_version` 与 `RuleSet` 版本必须匹配。
- 只允许向后兼容的字段追加（保留 reserved）；破坏性变更必须升主版本。
- Kotlin/Rust 必须同版本发布；不允许只升级一边。
- 加载时校验：ABI 版本、结构大小、自检向量；任一失败 → 回退。

---

## 8. 数据传输设计

### 8.1 快照协议

- **一次构建、一次传递**：Java 侧遍历一次树，按 DFS 前序写入节点记录/字符串池/子索引；Rust 侧零拷贝读取。
- **批量**：一次 `nativeMatch` 传入整棵树 + 整套规则；不是每节点一次。
- **压缩可选**：第一版不压缩；如果快照过大，评估字典/偏移压缩，但解压成本可能抵消收益。
- **上限**：节点数、字符串字节、子索引数都有上限；超限回退 Kotlin。

### 8.2 规则集协议

- 冷路径：订阅加载/更新时，Kotlin 把选择器源码/编译结果传给 Rust，Rust 编译成自己的 IR，返回 handle。
- 规则集包含：选择器源码/IR、规则→选择器映射、规则顺序、元数据（是否含不支持特性）。
- 规则集更新：旧 handle 在新规则集生效后销毁；避免使用中的 handle 被释放。
- 规则集大小上限；超限回退 Kotlin。

### 8.3 命中结果

- `out_hits`：`[nodeIndex, ruleIndex, matchOffset]` 三元组；按 Kotlin 期望的顺序返回。
- 容量协商：先给固定容量，不足时返回所需容量，扩容重试一次。
- 不返回节点对象/字符串；Java 侧按索引回查快照。
- 结果必须与 Kotlin 逐位一致；包括空结果、异常类型、顺序。

### 8.4 复制成本与批量策略

| 方案 | JNI 次数 | Java 侧 Binder | Rust 侧 CPU | 结论 |
|---|---|---|---|---|
| 逐节点 JNI | `O(N)` | 不变 | 低 | 比 Java 更慢，禁止 |
| 快照批处理 | 2/扫描 | 不变 | 匹配 CPU | 唯一可行 |
| 纯 Kotlin | 0 | 不变 | 匹配 CPU | 基准 |

- 快照构建的 Binder 成本与现状树遍历高度重合；Rust 不能消除。
- Rust 的收益上限 = 匹配 CPU 的差值；估算 10~20µs/扫描（600 节点），端到端 <0.1%。
- 如果快照构建本身比 Kotlin 直接遍历更贵（额外数组写入/字符串编码），净收益为负。

### 8.5 反模式（禁止）

- 每个节点一次 JNI。
- 传递 `AccessibilityNodeInfo`/`String`/`List`/Kotlin 对象。
- Rust 回调 Kotlin 获取子节点。
- Rust 异步线程池。
- Rust 直接执行点击/手势。
- Rust 持有用户规则/订阅数据。
- 静默降级语义（例如不支持的正则直接跳过）。

---

## 9. fast-anything 研究

### 9.1 当前版本与事实 `[A]`

| 项 | 事实 |
|---|---|
| 最新版本 | **v3.1.0**（2026-12-18） |
| 运行要求 | Node 24.14+；Git；从源码构建需要 Rust 1.100+ 与本地链接器 |
| 支持语言 | 函数级 profile 15 种；Python/JavaScript/TypeScript 支持调用回放 + 生成测试用例 |
| Kotlin/JVM | `gradle run` 可 profile；**不支持 Kotlin 调用回放**；Kotlin 只能用 `--whole` |
| Android | **v3.x 已移除 `scan --android`**；设备 profiling 只保留在 1.x |
| 验证 | 录制调用 + 合成边界（NaN/±Inf/-0.0/空/非 ASCII/最大 16 倍/缩减）+ 留出 20% + 95% 区间 + 峰值内存 + 交错计时 |
| 回滚 | `undo` 恢复原文件；v3 的 `enable/disable` 被 `apply/undo` 取代 |
| 性能示例 | Zod 1.71×、TypeScript demo 4.69×、Python demo 8.21×（官方站点） |
| JDK | README 未给出 JDK 要求；本项目实际是 JDK 21（JRE，无 javac） |

### 9.2 对 Skip-Ad 的适用性

**适合的部分**：

- **host 侧基准方法**：对 `scripts/bench-language/bench-src/Bench.java` 这类可运行、可重放的合成基准，fast-anything 可以做 profile、边界用例、交错计时、峰值内存。
- **“最外层可移植循环”原则**：跨 FFI 一次，而不是每节点一次；直接适用于快照批处理设计。
- **录制调用 + 留出样本 + 峰值内存 + undo**：可作为 PoC 的验证模板。

**不适合的部分**：

- **不能分析 Android 真机热路径**：v3.x 移除了 Android profiling；Skip-Ad 的热路径依赖 `AccessibilityService`/Binder，桌面 JVM 没有等价负载。
- **不能回放 Kotlin**：Kotlin 只能用 `--whole`，而 Skip-Ad 没有可重复的整程序输出。
- **不能替代真机 Binder/CPU/能耗测量**。

### 9.3 结论

fast-anything 可以作为 **host 侧基准与验证方法论的参考**，但不能作为 Skip-Ad Android 性能分析工具；不应把它纳入 Android 发布链。

---

## 10. rust-anything 研究

### 10.1 当前版本与事实 `[A]`

| 项 | 事实 |
|---|---|
| 最新版本 | **v6.1.0**（2026-12-14） |
| Kotlin | 状态 **Tested**；`docs/STATUS.md` 写“Last real run: none”；需要 `kotlinc` 在 PATH，CI 仅 macOS |
| Kotlin for Android | 状态 **Tested**；`record --profile android` 在一台电视上回放 291 例，`diff --profile android` 匹配 **279/291**；需要 NDK/设备，不在 CI |
| 工作流 | `record`（录制返回/异常/输出）→ `replay`/`diff` → `gate`（全部用例匹配 + fmt/clippy/test/unsafe/stub/录制答案检查）→ `enable/disable` |
| 模块级迁移 | `go`：profile → bridge 最热函数 → record → agent 移植 → gate → 开启；一次一个单元 |
| 副作用 | `app record --effects http,smtp`、`--db-dump`；replay 检查副作用 |
| 回退 | `enable`/`disable` 切换；`app replay` 100% 通过、fallback rate 降到 0 才算完成 |
| 限制 | 参数含函数/符号/循环/RegExp/Error 的调用会被 `--from-tests` 排除；macOS 无内存限制，Linux 路径尚未跑过；Kotlin 的 12/291 未调查 |
| Android 无障碍服务 | 文档**没有**声明支持“无确定命令行入口的 Android 应用”；Android 支持主要是单元级 record/diff，不是无障碍服务整体 |

### 10.2 对 Skip-Ad 的适用性

**适合的部分**：

- **record/replay/gate 的纪律**：把 Kotlin 原实现当 oracle，录制脱敏节点快照 + 规则，Rust 必须逐位一致；异常类型一致；副作用单独记账。
- **模块级迁移**：一次一个纯计算单元，gate 通过才开启；失败回退。
- **enable/disable/fallback**：与 §6 的 `FallbackRuleMatcher` 思路一致。

**不适合的部分**：

- **不能直接迁移整个 Skip-Ad**：Android 无障碍服务没有稳定 front door；`go` 的自动 profile/bridge/record 没有可靠入口。
- **Kotlin/Android 支持不成熟**：无真实项目运行、一台电视、279/291、需要 NDK/设备、不在 CI。
- **不能替代真机性能验证**：record/diff 证明行为一致，不证明 Binder/CPU/能耗收益。

### 10.3 结论

rust-anything 可以作为 **迁移纪律与测试模板**，但不能作为 Skip-Ad 的自动迁移工具；不建议把它接入发布链。

### 10.4 两个项目是否同时使用？

**不建议作为一条联合流水线使用。** 正确分工：

- **fast-anything**：host 侧基准方法（外层循环批处理、录制调用、边界用例、交错计时、峰值内存、undo）。
- **rust-anything**：如果真的移植某个纯计算模块，用它的 record/replay/gate 思路做行为对齐与回退。
- **两者都不能**：分析 Android 真机热路径、替代 Binder/CPU/能耗测量、证明端到端收益。

---

## 11. 六阶段迁移路线

> 原则：一次只推进一个阶段；每阶段都有明确的输入、操作、工具、资源、测试、验收、失败处理、回滚、用户批准。Host PoC 通过不等于 Android 集成通过；Android 单 ABI 成功不等于全设备兼容；编译成功不等于性能提升。

### 第一阶段：全项目性能基线

| 项 | 内容 |
|---|---|
| 工作范围 | 只读测量：v8 真机/模拟器基线、Binder 事务数、节点读取数、p50/p95、CPU/内存、GC、启动时间；v7 仅做升级兼容核对 |
| 输入条件 | 可用 Android 设备（API 26/28/31/34/35/36/37）、v8 APK、典型订阅与规则、Perfetto/android-profiler |
| 具体操作 | 运行 `AndroidMatchBenchmark`（150/400/600 节点 × Cold/Warm/RefreshRoot）；采集 `MatchNodeMetrics`/`ProcessCounters`；Perfetto CPU/Binder/内存；导出 `MatchLatencyStats` |
| 需要工具 | adb、Perfetto、`android-profiler` skill、`AndroidMatchBenchmark`、`apkanalyzer`/`aapt` |
| 资源要求 | 一台设备 + 主机 4GB RAM；无需 Rust/NDK |
| 测试内容 | 结果一致性、重复性、噪声区间；不同设备/ROM 的事件密度差异 |
| 验收标准 | 形成基线表：每扫描 Binder 事务数、节点读取数、p50/p95、CPU、峰值内存、GC、启动时间；明确“匹配 CPU 占比” |
| 失败处理 | 无设备/无权限 → `BLOCKED`，不编造数据；设备差异大 → 分设备记录，不合并 |
| 回滚方式 | 只读，无回滚 |
| 是否需要用户批准 | 需要用户提供设备/授权；不涉及代码修改 |

### 第二阶段：Kotlin/Java 原生优化

| 项 | 内容 |
|---|---|
| 工作范围 | 在不引入 Rust 的前提下，优化 Binder 读取、缓存、调度、规则预过滤、分配/诊断开销 |
| 输入条件 | 第一阶段基线；明确瓶颈是 Binder/调度而非 CPU 匹配 |
| 具体操作 | 减少每规则 refresh；合并属性读；调整缓存 TTL（用遥测校准，不凭历史）；规则预过滤索引；生产关闭 detailed 诊断；减少热路径分配；评估 fused DFS 的进一步合并 |
| 需要工具 | Gradle、现有测试、`AndroidMatchBenchmark`、Perfetto |
| 资源要求 | 4GB RAM；无 Rust/NDK；构建串行 |
| 测试内容 | 现有 155 个 v8 测试 + 真机回归；结果一致性；p50/p95 不退化 |
| 验收标准 | 目标场景 p95 改善 ≥10~20%（以基线为准）；无规则回归；无内存退化 |
| 失败处理 | 任一回归 → 回滚该优化；保留基线 |
| 回滚方式 | Git revert（未来实施时）；功能开关 |
| 是否需要用户批准 | 需要用户批准代码修改 |

### 第三阶段：Rust Host-only PoC

| 项 | 内容 |
|---|---|
| 工作范围 | `gkd-selector` 匹配内核 + 扁平快照，host JVM + Rust cdylib；不接 Android |
| 输入条件 | 第一/二阶段证明匹配 CPU 是可测量瓶颈；用户批准安装 Rust |
| 具体操作 | 安装 rustup minimal；创建独立 crate；实现快照协议；Kotlin 基线与 Rust 实现同一快照；录制/回放/边界测试；交错计时；峰值内存 |
| 需要工具 | rustup/cargo、JDK 21、gcc、现有 `gkd-selector` 测试、基准脚本 |
| 资源要求 | RAM 0.8~1.5GB（估算）；磁盘 2~3.5GB（估算）；`-j1`；无 LTO |
| 测试内容 | 结果逐位一致；异常类型一致；p50/p95；峰值内存；JNI 调用次数；快照构建耗时 |
| 验收标准 | 100% 一致；600 节点 × ≥50 规则端到端 p95 改善 ≥30%；峰值内存 +≤20%；JNI ≤2/扫描 |
| 失败处理 | 不达标 → 停止，保留 Kotlin；记录负结果 |
| 回滚方式 | 删除 PoC；Kotlin 路径不变 |
| 是否需要用户批准 | 需要批准安装 Rust 与磁盘/内存使用 |

### 第四阶段：Android JNI/NDK 集成

| 项 | 内容 |
|---|---|
| 工作范围 | 单 ABI（arm64-v8a）Android 集成；JNI 桥；`.so` 加载；16KB 对齐；API 26 加载 |
| 输入条件 | 第三阶段全部通过；NDK/设备可用 |
| 具体操作 | 安装 NDK r28/r30；cargo-ndk；构建 `aarch64-linux-android`；放入 `jniLibs/arm64-v8a`；`System.loadLibrary` + ABI 自检；真机回放 |
| 需要工具 | NDK、cargo-ndk、adb、`llvm-objdump`、`check_elf_alignment.sh`、`apksigner` |
| 资源要求 | RAM 1.5~2.5GB（估算）；磁盘 4~6GB（估算）；Gradle/Cargo 串行 |
| 测试内容 | API 26/28/31/34/35 加载；结果一致性；Binder 事务数；p50/p95；16KB 对齐；加载失败回退 |
| 验收标准 | 所有目标 API 加载成功；结果一致；p95 改善 ≥30%；峰值内存 +≤20%；16KB 通过；回退可用 |
| 失败处理 | 加载失败/不一致/退化 → 禁用 Rust，保留 Kotlin；不发布 |
| 回滚方式 | 功能开关默认关；移除 `.so`/JNI 调用；Kotlin 路径不变 |
| 是否需要用户批准 | 需要批准 NDK 安装、设备测试、APK 修改 |

### 第五阶段：逐模块 Rust 迁移

| 项 | 内容 |
|---|---|
| 工作范围 | 只迁移通过 gate 的纯计算模块：选择器匹配 → 选择器编译（可选）→ 规则预过滤（可选）→ 订阅 diff（可选） |
| 输入条件 | 第四阶段通过；每个模块有独立基线与回放语料 |
| 具体操作 | 一次一个模块；Kotlin 原实现保留；record/diff/gate；enable/disable；性能回归 |
| 需要工具 | Rust/NDK、现有测试、rust-anything 方法论（可选） |
| 资源要求 | 同第四阶段；每模块增量构建 |
| 测试内容 | 结果一致、异常一致、性能、内存、回退 |
| 验收标准 | 每模块 gate 通过；端到端 p95 改善 ≥30%；无回归 |
| 失败处理 | 该模块禁用 Rust；保留 Kotlin；记录原因 |
| 回滚方式 | 模块级开关；Kotlin 路径 |
| 是否需要用户批准 | 每次模块迁移都需要批准 |

### 第六阶段：长期兼容、性能回归和正式发布

| 项 | 内容 |
|---|---|
| 工作范围 | 完整 ABI（arm64-v8a + x86_64，是否加 armeabi-v7a 需单独决策）、Gradle 集成、R8、签名、16KB、设备矩阵、CI |
| 输入条件 | 第五阶段模块稳定；发布门禁通过 |
| 具体操作 | 完整 ABI 构建；`useLegacyPackaging` 评估；16KB 对齐；API 26~37 矩阵；性能/内存回归；签名/版本校验；CI 固定工具链 |
| 需要工具 | Gradle、NDK、cargo-ndk、apksigner、aapt、CI、设备农场 |
| 资源要求 | RAM 3~4GB（估算）；磁盘 8~12GB（估算）；构建时间 20~40 分钟（估算） |
| 测试内容 | 全部既有测试 + 真机矩阵 + 16KB + 升级兼容 + 回退演练 |
| 验收标准 | 发布门禁全绿；无性能/内存回归；Rust 可禁用；旧设备可加载 |
| 失败处理 | 阻止发布；禁用 Rust；修复后重跑 |
| 回滚方式 | 发布不含 Rust 的版本；或下一版本禁用 Rust；Kotlin 路径 |
| 是否需要用户批准 | 需要用户批准发布 |

---

## 12. 低内存构建方案 A/B/C

> 当前沙箱实测：2 核、`MemTotal=4,138,560 kB`、`MemAvailable=3,664,488 kB`、`SwapTotal=0`、cgroup 限制 `4,294,967,296` 字节、磁盘 `9.9G` 总/`2.0G` 已用/`7.4G` 可用、JDK 21（JRE，无 javac）、无 Gradle/SDK/NDK/Rust。以下除标注“实测”外均为估算。

### 12.1 方案 A：最低资源（Host-only）

| 项 | 值 | 类型 |
|---|---|---|
| 内存 | 0.8~1.5GB 峰值 | 估算 |
| 磁盘 | rustup 1~1.5GB + target 1~2GB = 2~3.5GB | 估算 |
| CPU | 2 核，`-j1` | 实测/建议 |
| Rust 工具链 | rustup minimal（rustc/rust-std/cargo） | 官方 profile |
| NDK | 不需要 | — |
| Gradle | 不需要 | — |
| 构建缓存 | `target/` + `~/.cargo/registry` | — |
| APK 增量 | 0（不产出 APK） | — |
| 构建时间 | 1~3 分钟 | 估算 |

**关键设置**：`CARGO_BUILD_JOBS=1`、`opt-level=1`、`lto=false`、`debug=0`、`strip=true`、`panic="abort"`、`codegen-units=16`；依赖最小化（`jni` + `regex`/`fancy-regex`）。

### 12.2 方案 B：中等资源（Android 单 ABI）

| 项 | 值 | 类型 |
|---|---|---|
| 内存 | 1.5~2.5GB 峰值 | 估算 |
| 磁盘 | NDK + target + Gradle 缓存 4~6GB | 估算 |
| CPU | 2~4 核，`-j1` | 建议 |
| Rust 工具链 | rustup minimal + `aarch64-linux-android` target | 估算 |
| NDK | r28 或 r30（r30 Linux zip 实测 738,633,529 字节） | 实测 zip 大小 |
| Gradle | 9.8.2，daemon `-Xmx1300m -XX:MaxMetaspaceSize=640m`；Kotlin daemon `-Xmx800m -XX:MaxMetaspaceSize=384m` | 实测配置 |
| 构建缓存 | `target/`、`~/.cargo/registry`、`~/.gradle` | — |
| APK 增量 | 0.5~3MB/ABI | 估算 |
| 构建时间 | 5~15 分钟 | 估算 |

**关键**：Gradle 与 Cargo **分开运行**；构建前 `pkill -9 GradleDaemon|KotlinCompileDaemon`；只编 `aarch64-linux-android`。

### 12.3 方案 C：正式发布（完整 ABI）

| 项 | 值 | 类型 |
|---|---|---|
| 内存 | 3~4GB 峰值 | 估算 |
| 磁盘 | 8~12GB | 估算 |
| CPU | 4 核+ | 建议 |
| Rust 工具链 | rustup minimal + arm64-v8a + x86_64 | 估算 |
| NDK | r28/r30 | 实测 zip 大小 |
| Gradle | 完整集成、R8、签名、16KB | 实测配置 |
| 构建缓存 | 同上 + CI 缓存 | — |
| APK 增量 | 1~6MB（取决于 ABI 数与依赖） | 估算 |
| 构建时间 | 20~40 分钟 | 估算 |

### 12.4 实测 vs 估算对照

| 项 | 实测 | 估算 |
|---|---|---|
| CPU/内存/Swap/磁盘 | 见 §1 | — |
| Gradle 1500m 在 4GB 沙箱 OOM | 是（`scripts/release-build.sh` 注释） | — |
| 发布构建 19m9s（android-cli 全链） | 是（`reports/latency-v2145-fix/REPORT.md`） | — |
| Rust 编译峰值内存 | `NOT_MEASURED` | 0.8~1.5GB（A）/1.5~2.5GB（B）/3~4GB（C） |
| Rust `target` 大小 | `NOT_MEASURED` | 1~2GB（A）/4~6GB（B，含 NDK） |
| Rust `.so` 大小 | `NOT_MEASURED` | 0.5~3MB/ABI |
| 单次 Binder 读取 | `NOT_MEASURED` | 5~50µs（无官方值） |

### 12.5 避免 OOM 与恢复中断

- **并行度**：`CARGO_BUILD_JOBS=1`；Gradle `-Dorg.gradle.workers.max=1`；Kotlin `in-process`。
- **分离构建**：先 Cargo 后 Gradle，或反之；禁止同时运行。
- **关闭 LTO**：PoC 阶段 `lto=false`；正式发布再评估 LTO 的体积/内存权衡。
- **减少 debug 信息**：`debug=0`、`strip=true`。
- **增量编译**：Cargo 增量默认开启；Gradle 增量/缓存复用；CI 缓存 `target/` 与 `~/.gradle`。
- **监控**：构建前记录 `free -m`/cgroup usage；构建中监控；接近上限时中止。
- **恢复中断**：Cargo 增量可续；Gradle daemon 可重启；不要删除 `target/` 除非磁盘不足；保留 `Cargo.lock`。
- **Swap**：本轮不允许增加；未来至少 4GB，低 `swappiness`。

---

## 13. 长期兼容与安全要求

### 13.1 不能破坏的既有面

| 项 | 要求 | 证据/现状 |
|---|---|---|
| Android API 26+ | Rust `.so` 必须支持 API 26；不能引入更高 API 符号 | `minSdk=26`（`build.gradle.kts:389`） |
| ARM32/ARM64 | 当前只发 `arm64-v8a` + `x86_64`；不得因 Rust 悄悄放弃现有 ABI；加 32 位需单独评估 | `abiFilters`（`gkd-android/build.gradle.kts:32-34`） |
| v7 Java 旧线 | 不参与当前构建，但保留 keystore 与 v7→v8 升级兼容；不得改包名/签名/versionCode 规则 | v7 `package=com.zai.adshield`、`versionCode=86400`；v8 `97700` |
| v8 Kotlin 主线 | Kotlin 是默认路径；Rust 只是可选实现；任何失败回退 Kotlin | §6 |
| 包名 | `com.zai.adshield` 不变 | `gkd-android/build.gradle.kts:25` |
| 签名证书 | 官方证书 `05ada6e3f7a4fc6bf77449611c24f51e1ef4caa0a91a5cdd02c4d877738e6f79` 不变 | `scripts/release-build.sh` 闸4 |
| v2.1.x 发布线 | 不改变 versionCode 单调递增、签名铁闸、Release/CDN/清单流程 | `release-build.sh` |
| 用户订阅/规则/手动修改 | Rust 无状态；不迁移用户数据；不改 JSON 结构 | §6/§8 |
| 规则升级 | 升级逻辑仍在 Kotlin；Rust 只匹配，不决定升级 | §6 |
| 无障碍服务 | 生命周期/事件/权限仍在 Kotlin；Rust 不接触 `AccessibilityService` | §6 |
| 更新链 | 仍在 Kotlin/Ktor；Rust 不参与下载/安装 | §6 |
| 反馈系统 | 仍在 Kotlin；Rust 不参与上传 | §6 |

### 13.2 16KB 内存页

- Android 15+（target 35+）要求 64 位设备支持 16KB 页大小；官方要求 AGP 8.5.1+、NDK r28+、未压缩且对齐的 `.so`。
- 当前 `packaging.jniLibs.useLegacyPackaging = true`（压缩）；引入 Rust 前必须评估切换为未压缩/对齐，并验证 APK 体积/安装行为。
- 验证：`llvm-objdump -p` / `check_elf_alignment.sh` / Android Studio APK Analyzer；真机 Android 15+ 加载。
- 当前状态：`NOT_MEASURED`（无 NDK/设备）。

### 13.3 JNI 生命周期

- `System.loadLibrary` 延迟到首次匹配/诊断页，避免拖慢启动。
- `try/catch (UnsatisfiedLinkError)`；失败不是崩溃，而是回退 Kotlin。
- 规则集 handle 生命周期：订阅更新/进程退出时销毁；避免泄漏。
- 缓冲区生命周期：Java 拥有；Rust 只借用；不跨调用保留。
- 线程：只在调用线程使用 JNI env；不缓存 `JNIEnv*`。

### 13.4 原生库加载失败 / Rust panic / 内存泄漏 / ABI 不匹配

| 风险 | 要求 |
|---|---|
| 加载失败 | 回退 Kotlin；记录诊断；不在启动路径同步加载 |
| Rust panic | `panic=abort` 或 `catch_unwind`；Java 只看到错误码；回退 |
| 内存泄漏 | `destroy` 幂等；handle 计数；长期运行监控；快照缓冲区复用 |
| ABI 不匹配 | `abiVersion` + 结构大小 + 自检；不匹配回退；Kotlin/Rust 同版本发布 |
| 原生库版本管理 | `Cargo.lock`、`rust-toolchain.toml`、NDK 版本、`.so` SHA-256 记录 |
| 旧 APK 升级 | 同签名、versionCode 递增；Rust 开关默认关；Kotlin 路径可用 |
| 数据迁移 | Rust 无状态；无数据迁移；回滚后状态一致 |
| 回滚一致性 | 禁用 Rust 后，Kotlin 使用同一规则/订阅/用户数据；无残留状态 |

### 13.5 许可证与供应链

- 项目许可证：GPL-3.0-only（`skip-ad-v8/LICENSE`）。
- Rust 依赖：逐个核对 MIT/Apache-2.0/BSD 等；避免与 GPL 冲突的依赖；记录许可证清单。
- 供应链：`Cargo.lock` 提交；`cargo audit`/`cargo deny`；固定工具链；CI 校验哈希；不引入来源不明的 crate。
- 安全：JNI 边界 `unsafe` 最小化；输入上限（节点数/字符串长度/规则数）；超时；模糊测试；不解析不可信二进制。

---

## 14. 安全风险清单

| # | 风险 | 可能性 | 影响 | 缓解 |
|---|---|---|---|---|
| S1 | Rust 快照构建成本 > 匹配节省，净收益为负 | 高 | 高 | host PoC 先证伪；端到端计时含快照；不达标停止 |
| S2 | Java 正则语义无法在 Rust 完整复刻 | 高 | 高 | 分类选择器；整体回退；`fancy-regex` 评估；逐位测试 |
| S3 | 逐节点 JNI 设计导致更慢 | 中 | 高 | 强制快照批处理；JNI ≤2/扫描；代码审查 |
| S4 | 4GB 无 Swap 下 Gradle + Rust 并行 OOM | 高 | 高 | 串行；`-j1`；kill daemon；监控 |
| S5 | 16KB 对齐失败，Android 15+ 无法加载 | 中 | 高 | NDK r28+；对齐检查；真机验证 |
| S6 | `.so` 体积增加 | 中 | 中 | `opt-level=z`、`panic=abort`、`strip`、LTO 权衡 |
| S7 | 旧设备 API 26 加载失败 | 中 | 高 | 最低版本真机测试；延迟加载；回退 |
| S8 | ABI 漂移导致 Kotlin/Rust 不一致 | 中 | 高 | 显式版本；自检；同版本发布 |
| S9 | JNI `unsafe` 引入内存安全缺陷 | 低 | 高 | 最小化 `unsafe`；`clippy`/`miri`（可行时）；边界测试 |
| S10 | 恶意订阅/超大树导致 Rust DoS | 中 | 中 | 节点/字符串/规则上限；超时；模糊测试 |
| S11 | 许可证不兼容 | 低 | 中 | 依赖审计；许可证清单 |
| S12 | 团队无 Rust 经验，维护成本上升 | 高 | 中 | 最小 PoC；文档化；不把 Rust 设为发布前置 |
| S13 | 性能数据缺失导致错误决策 | 高 | 高 | 先跑真机基线；`NEED_MORE_EVIDENCE` 不落地 |
| S14 | 构建时间/CI 成本上升 | 中 | 中 | 缓存；单 ABI；串行；只在发布分支构建 |
| S15 | 回滚不彻底，Rust 路径残留 | 低 | 高 | 默认关；熔断；保留 Kotlin；回滚演练 |
| S16 | 历史报告/Git 状态误判导致错误基线 | 高 | 中 | 以 §2 实测为准；不修复 Git；不引用未验证报告 |

---

## 15. 性能验收标准

### 15.1 统一基准

所有对比必须使用**同一份输入**（同一快照、同一规则集、同一设备/配置），并测量**完整调用链**：

```text
输入构建（Java）→ 快照编码 → JNI → Rust 匹配 → 结果解码 → 规则执行（可选）
```

不能只测 Rust 函数内部耗时。

### 15.2 必测指标

| 指标 | 说明 |
|---|---|
| 单次执行耗时 | 单次匹配的端到端耗时 |
| 批量执行耗时 | 连续 N 次匹配（含缓存/冷启动） |
| p50 / p95 | 端到端分布；预热 ≥20 轮、测量 ≥50 轮、交错执行 |
| CPU | 进程/线程 CPU 时间；Perfetto 采样 |
| 峰值内存 | RSS/Java heap/native heap；`Debug.getNativeHeapAllocatedSize()` 或 `/proc` |
| 分配次数 | Java 分配（Allocation Tracker）/Rust 分配（自定义计数） |
| GC | GC 次数/暂停；Perfetto |
| JNI 调用次数 | 目标 ≤2/扫描 |
| 数据复制成本 | 快照构建耗时/字节数 |
| APK 增量 | 加入 `.so` 后的 APK 大小差 |
| 启动时间 | 冷启动/热启动；`reportFullyDrawn`/Perfetto |

### 15.3 默认门槛

1. **结果一致性 100%**：节点索引、规则索引、匹配偏移、顺序、异常类型全部一致。
2. **完整调用链 p95 提升至少 30%**：低于此值不值得引入。
3. **峰值内存增量不超过 20%**。
4. **不得出现明显启动时间退化**：建议 ≤5%（可按基线调整）。
5. **不得破坏任何既有规则**：现有测试 + 真机回放 + 订阅矩阵。
6. **Rust 失败时必须回退原实现**：加载失败/ABI 不匹配/结果不一致/超时/性能退化。

任一门槛不达标 → 保留原实现；不为了“用上 Rust”而降低门槛。

---

## 16. 测试与回滚机制

### 16.1 测试层次

| 层 | 内容 | 工具 |
|---|---|---|
| 单元 | 选择器语义、关系算子、正则、边界 | Kotlin 测试 + Rust `cargo test` |
| 快照回放 | 录制脱敏节点快照 + 规则；Kotlin/Rust 逐位对比 | 自定义回放器 |
| 差分测试 | 同一输入，Kotlin vs Rust；随机/模糊输入 | 模糊测试 |
| 集成 | Android JNI/NDK；加载/ABI/16KB/API 26 | adb/Gradle/NDK |
| 性能 | p50/p95/CPU/内存/GC/JNI/APK/启动 | `AndroidMatchBenchmark`、Perfetto |
| 回归 | 现有 155 个 v8 测试 + 真机矩阵 | Gradle/设备 |
| 回退 | 人为制造加载失败/ABI 不匹配/结果不一致/超时 | 诊断页/测试钩子 |

### 16.2 回滚机制

- **开关默认关**：Rust 只通过诊断/设置页显式开启。
- **加载回退**：`UnsatisfiedLinkError` → Kotlin；本次进程不再重试。
- **自检回退**：ABI/结构/自检向量失败 → Kotlin。
- **运行时熔断**：连续 N 次结果不一致或 p95 超阈值 → 禁用 Rust，回退 Kotlin，写诊断。
- **版本回滚**：Android 不允许降级 APK；回滚指下一版本禁用 Rust/移除 `.so`，或远程配置关闭（若未来有）。
- **数据一致**：Rust 无状态；回滚后用户规则/订阅/设置不变。
- **演练**：每个阶段至少一次“人为失败→回退”演练，记录证据。

---

## 17. 当前不能解决的问题

| 问题 | 状态 | 原因 |
|---|---|---|
| 真机 Binder 事务数/节点读取数 | `NOT_MEASURED` | 仓库无存储结果；当前无设备 |
| 真机 CPU/内存/GC/能耗 | `NOT_MEASURED` | 无设备/Perfetto/电流采样 |
| Rust 对端到端的收益 | `NOT_MEASURED` | 无 Rust 实现、无 NDK/设备 |
| 16KB 页大小兼容 | `NOT_MEASURED` | 无 NDK/设备 |
| Android API 26 加载 | `NOT_MEASURED` | 无 NDK/设备 |
| v2.1.46 发布状态 | `BLOCKED` | 提交/tag/APK 在当前仓库不存在；禁止 fetch/pull；无凭据 |
| 历史报告真实性 | `UNVERIFIED` | 不同环境；对象缺失；无法复现 |
| Rust 工具链/NDK 安装 | `BLOCKED`（本轮禁止） | 审计限制 |
| 完整 Android 集成 | `BLOCKED` | 资源/工具/设备不足 |

---

## 18. 下一步建议

1. **先做第一阶段基线**：用现有 `AndroidMatchBenchmark` 在真机采集 Binder/节点读取/p50/p95/CPU/内存；把结果存入 `reports/`。没有基线，不做 Rust 决策。
2. **第二阶段 Kotlin 优化**：优先减少 Binder 读取（每规则 refresh、属性读合并、缓存 TTL 校准、规则预过滤、诊断降级）。这些是低风险、直接命中瓶颈的动作。
3. **第三阶段 host PoC**：只有基线证明匹配 CPU 是可测量瓶颈，且用户批准安装 Rust，才做 `gkd-selector` 快照 PoC。
4. **第四阶段 Android 集成**：host PoC 全部通过后，单 ABI、16KB、API 26 验证；失败即停。
5. **第五/六阶段**：逐模块 gate；完整 ABI/发布门禁；默认关闭 Rust，保留 Kotlin 回退。
6. **不要做的事**：不要整体重写规则引擎；不要把 `AccessibilityNodeInfo`/事件/动作/UI 迁到 Rust；不要在缺少真机数据时扩大 Rust 范围；不要修改签名/包名/用户数据/更新链。

---

## 19. 最终裁决（十一问）

**Q1：Skip-Ad 是否值得长期引入 Rust？**

**有条件、有限度地值得，但不是现在。** 只在“纯计算 core、可批处理、可回退、真机基线证明收益”的前提下引入；Rust 不是项目主语言，Kotlin 永远是默认路径。当前没有真机 Rust 收益数据，因此裁决是 **NOT_NOW / NEED_MORE_EVIDENCE**。

**Q2：是否值得把规则引擎迁移到 Rust？**

**不值得整体迁移。** 只值得迁移 `gkd-selector` 中可批处理、无 Android 依赖的匹配内核；选择器编译、规则预过滤、订阅 diff 属于条件迁移。整体迁移会把 Binder/Android API/调度一起拖进来，风险远大于收益。

**Q3：哪些模块最值得迁移？**

- **P0**：`gkd-selector` 匹配内核（扁平快照，host PoC）。
- **P1**：选择器编译、规则预过滤、订阅 diff（仅在基线证明是瓶颈时）。
- 其他模块保留 Kotlin。

**Q4：哪些模块绝对不应该为了 Rust 而重写？**

`AccessibilityNodeInfo` 读取/遍历、事件分发、服务生命周期、动作执行、Compose UI、更新/下载、签名/发布、权限/特权。这些是 Android 平台边界或安全边界，Rust 化只会增加风险。

**Q5：fast-anything 和 rust-anything 是否应该同时使用？**

**不应该作为一条联合流水线。** fast-anything 用于 host 侧基准方法；rust-anything 用于 record/replay/gate 的迁移纪律。两者都不能分析 Android 真机热路径，也不能替代设备测量。

**Q6：当前沙箱能完成哪些工作？**

只读审计、模块地图、性能证据整理、host 侧基准设计、报告撰写。若用户批准安装 Rust，可做 host-only PoC（需 2~3.5GB 磁盘、0.8~1.5GB 内存估算）。不能做 Android JNI/NDK 集成（无 SDK/NDK/设备，磁盘/内存不足）。

**Q7：完整 Android Rust 集成需要什么资源？**

NDK r28/r30（r30 Linux zip 实测 738,633,529 字节）、Android Rust target（估算 ~1GB）、8~12GB 可用磁盘、6~8GB RAM 或 4GB+Swap、4 核、API 26+ 且支持 16KB 页大小的测试设备；正式发布还需 8GB RAM、固定工具链 CI、arm64-v8a + x86_64 矩阵。

**Q8：预计可以优化哪些性能指标？**

目前**没有证据**能优化端到端时延/能耗。理论上只能优化纯匹配 CPU（µs 级），对 p50/p95 的影响 <0.1%（估算）。真正的优化空间在 Binder 读取与调度，应该用 Kotlin 优化。

**Q9：哪些性能收益目前没有证据？**

Rust 对命中率、事件→动作时延、能耗、启动时间、内存、APK 体积的收益全部 `NOT_MEASURED`。现有数据只支持“Binder 是瓶颈”，不支持“Rust 能改善整体性能”。

**Q10：第一个真正值得实施的 Rust 模块是什么？**

`gkd-selector` 匹配内核 + 扁平节点快照，host-only，范围限定为结构/文本/vid/关系算子，不含 lookaround/backreference 正则。目标是证伪，不是证明。

**Q11：需要先完成哪些准备工作？**

1. 真机基线（Binder 事务数、节点读取数、p50/p95、CPU/内存）。
2. Kotlin 原生优化（Binder/缓存/调度/预过滤/诊断）。
3. host PoC（结果一致性、p95、内存、JNI 次数）。
4. Android 单 ABI 集成（16KB、API 26、加载失败回退）。
5. 回滚演练与发布门禁。
6. 用户对 Rust/NDK 安装、设备测试、代码修改、发布的逐项批准。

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
uptime
```

### A.2 Git 核对命令

```bash
git rev-parse --show-toplevel
git rev-parse --abbrev-ref HEAD
git rev-parse HEAD
git rev-parse refs/remotes/origin/main
git rev-list --left-right --count origin/main...HEAD
git log --oneline -12
git status --porcelain=v1 | awk '{print $1}' | sort | uniq -c
git diff --summary | rg -c 'mode change'
git diff --numstat | awk '$1!="0" || $2!="0"' | wc -l
git tag --list 'v2.1.*' | sort -V
git rev-parse -q --verify refs/tags/v2.1.46
git cat-file -t 321a83f6; git cat-file -t 599b961b; git cat-file -t 6a9ae5f4
git reflog --date=iso -12
git reflog --all --date=iso | head -20
git worktree list
git remote -v
git fsck --no-reflogs --unreachable
```

### A.3 关键源码位置

- v8 服务入口：`skip-ad-v8/gkd-app/src/androidMain/kotlin/li/gkd/app/service/A11yService.kt:102-104`
- v8 事件消费：`skip-ad-v8/gkd-app/src/androidMain/kotlin/li/gkd/app/matching/AndroidMatchHost.kt:234-371`
- v8 扫描入口：`skip-ad-v8/gkd-app/src/androidMain/kotlin/li/gkd/app/matching/AndroidMatchHost.kt:1130-1235`
- v8 节点缓存/读取：`skip-ad-v8/gkd-app/src/androidMain/kotlin/li/gkd/app/matching/query/A11yQueryContext.kt:63-70,87-91,190-284`
- v8 规则遍历：`skip-ad-v8/gkd-app/src/commonMain/kotlin/li/gkd/app/matching/query/RuleQuery.kt:26-80`
- v8 选择器：`skip-ad-v8/gkd-selector/src/commonMain/kotlin/li/gkd/selector/**`（约 4,473 行）
- v8 正则：`skip-ad-v8/gkd-selector/src/jvmMain/kotlin/li/gkd/selector/property/RegexCompiler.jvm.kt:3-13`
- v8 调度参数：`skip-ad-v8/gkd-app/src/commonMain/kotlin/li/gkd/app/matching/input/MatchTimingPolicy.kt`
- v8 延迟统计：`skip-ad-v8/gkd-app/src/commonMain/kotlin/li/gkd/app/record/MatchLatencyStats.kt`
- v8 节点指标：`skip-ad-v8/gkd-app/src/commonMain/kotlin/li/gkd/app/matching/diagnostics/MatchNodeMetrics.kt`
- v8 动作：`skip-ad-v8/gkd-app/src/androidMain/kotlin/li/gkd/app/matching/action/ActionPerformer.kt`
- v8 更新：`skip-ad-v8/gkd-app/src/commonMain/kotlin/li/gkd/app/network/UpdateClient.kt`
- v8 存储：`skip-ad-v8/gkd-db/src/commonMain/kotlin/li/gkd/db/Db.kt`
- v8 日志：`skip-ad-v8/gkd-app/src/commonMain/kotlin/li/gkd/app/record/EngineEventLogWriter.kt`
- v7 服务：`android-app/src/com/zai/adshield/AdSkipService.java:3549-3878`
- v7 探针：`android-app/src/com/zai/adshield/AdSkipService.java:3119-3146`
- v7 规则：`android-app/src/com/zai/adshield/core/RuleEngine.java:328-550`
- v7 决策：`android-app/src/com/zai/adshield/core/AdDecisionCore.java:457-710`
- v7 节点：`android-app/src/com/zai/adshield/AdSkipService.java:2480-2566`
- v7 网络：`android-app/src/com/zai/adshield/Net.java`
- v7 更新：`android-app/src/com/zai/adshield/UpdateManifest.java`
- 发布脚本：`scripts/release-build.sh`
- 语言基准：`scripts/bench-language/bench-src/Bench.java`、`scripts/bench-language/results/bench_results.json`
- 基准结论：`docs/OPTIMIZATION-v7.8.0.md`、`docs/LANGUAGE-STRATEGY.md`
- v8 优化证据：`docs/CHANGELOG.md`（ScanBenchmark / fused DFS 段）
- 真机延迟：`reports/latency-v2145-fix/REPORT.md`
- v8 基准文档：`docs/matching-engine-debugging.md`

### A.4 外部资料

- Android JNI 官方指南：https://developer.android.com/training/articles/perf-jni
- Android 16KB 页大小：https://developer.android.com/guide/practices/page-sizes
- NDK 下载（r30 Linux zip 738,633,529 字节）：https://developer.android.com/ndk/downloads
- rustup profiles：https://rust-lang.github.io/rustup/concepts/profiles.html
- fast-anything：https://github.com/EL4CTEO/fast-anything 、https://fastanything.com
- fast-anything v3.1.0 releases：https://github.com/EL4CTEO/fast-anything/releases
- rust-anything：https://github.com/erkamyaman/rust-anything
- rust-anything STATUS：https://github.com/erkamyaman/rust-anything/blob/main/docs/STATUS.md
- JNI marshalling 实测（第三方）：https://connorahaskins.substack.com/p/jni-marshalling-performance-single

---

## 附录 B：本轮明确未执行的事项

| 事项 | 状态 | 原因 |
|---|---|---|
| 修改任何源码/配置/规则/签名 | **NOT_RUN** | 审计限制 |
| 安装 Rust/Cargo/NDK/SDK | **NOT_RUN** | 审计限制 |
| 执行 Rust/Gradle 构建 | **NOT_RUN** | 审计限制 |
| Git commit/push/pull/checkout/reset/clean/rebase | **NOT_RUN** | 审计限制 |
| 修改 GitHub/Gitee/Release/Tag/Issue | **NOT_RUN** | 审计限制 |
| fetch 远程以核对 v2.1.46 | **NOT_RUN** | 禁止 fetch/pull；无凭据 |
| 真机 Binder/CPU/内存/能耗测量 | **NOT_RUN** | 无设备 |
| 16KB/API 26 加载验证 | **NOT_RUN** | 无 NDK/设备 |
| host-only Rust PoC | **NOT_RUN** | 需用户批准安装 Rust |
| 覆盖旧 Rust 审计报告 | **NOT_RUN** | 目标文件不同；旧报告保留 |

> 本报告是本轮唯一新增文件。除本报告外，未修改任何已跟踪文件；`git status` 仅因新增本报告而多出一个未跟踪文件。
