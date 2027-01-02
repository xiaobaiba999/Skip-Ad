# 上游对照与优化落地（2027-01-02）

> 检查对象：GKD 上游、参考实现（私有对照源码，仅内部记录，不写入外部材料）
> 基线：`test/v2.1.78-iteration`（基于 main v2.1.77 正式版 + v2.1.78 安装拦截整改两批改动）

## 一、上游新版本检查结果

### 1. GKD 上游（gkd-kit/gkd）
- 最新 Release：**v1.13.2**（2026-11-13 07:44 UTC），main 最新提交 `301e7e0a2a`（2026-11-13 `chore: prepare v1.13.2 release`）。
- 本仓库基线即 **1.13.2**（见 README「GKD 内核 × 开屏卫士产品层」），**没有新的上游版本或修复需要合入**。
- 结论：GKD 侧零新增变更；本轮优化全部来自参考实现近三次更新与自查。

### 2. 参考实现
- 本地对照源码停留在 **2.6.192**（2026-12-24）。
- 上游最新 **v2.6.226**（2027-01-01），期间三次发版：

| 版本 | 发布（UTC） | 更新说明要点 |
| --- | --- | --- |
| v2.6.204 | 2026-12-27 | 重构节点读取/缓存，减少无效查询与超时取消堵塞；规则精细化；快照学习支持 Android 11 以下；导入支持 txt；检查更新加下载进度与多更新源；取消音量键快捷绑定 |
| v2.6.219 | 2026-12-31 | 开屏全局/内置规则分层，同一控件多条相同规则只执行 1 次避免抢点；检查更新新增网盘地址；无线 ADB/Shizuku/root 断开自动恢复；修复规则页闪退、常驻通知划走后异常、进程恢复后崩溃 |
| v2.6.226 | 2027-01-01 | 屏幕几何按 Android API 分流（API 30+ `currentWindowMetrics`、24–29 `getRealSize`），动作前共享同次尺寸快照兼容智能分辨率；无线 ADB 关闭后本地特权服务继续接管；Shizuku 身份读取改用公开 SDK，小米 WSS 授权增加结果回读；无障碍悬浮窗不可用时申请普通悬浮窗权限；红果横屏/播放器误滑保护 |

## 二、对比本仓库最新版并落地的优化

### 1. 屏幕几何分流 + 单动作尺寸快照（对照 2.6.226）
- 文件：`skip-ad-v8/gkd-app/src/androidMain/kotlin/li/gkd/app/util/ScreenUtils.kt`
- 改动：
  - 新增 `ScreenUtils.selectSize(api, current, legacy, resources)` 纯分流逻辑：API 30+ 只用 `currentWindowMetrics.bounds`；低版本或窗口度量无效（0/负数）回退 `getRealSize`，再回退 `Resources.displayMetrics`；**不取最大值、不缩放节点**。
  - 新增 `ScreenUtils.Snapshot`（协程上下文元素，含 `size` 与来源 `source`）与 `snapshot()`；`contains` 增加 `isFinite` 校验并改为严格边界 `x < width && y < height`。
- 文件：`skip-ad-v8/gkd-app/src/androidMain/kotlin/li/gkd/app/matching/action/ActionPerformer.kt`
- 改动：`perform()` 为一次动作冻结一份快照（嵌套动作复用已有快照，不重复采样）；`ClickCenter` / `LongClickCenter` / `Swipe` 的坐标计算、越界校验共用该快照，避免智能分辨率/旋转/折叠屏在动作中途改变尺寸导致坐标错位或误判越界。
- 测试：`skip-ad-v8/gkd-app/src/androidHostTest/kotlin/li/gkd/app/util/ScreenGeometryTest.kt`（API 分流、回退、边界/非有限坐标、协程上下文隔离 6 项）。

### 2. 查询内节点固定（对照 2.6.204 节点读取/缓存重构）
- 文件：`skip-ad-v8/gkd-app/src/androidMain/kotlin/li/gkd/app/matching/query/A11yQueryContext.kt`
- 改动：新增 `QueryNodePins`（本次查询内固定已成功读取/校验的节点，嵌套查询共享，最外层退出即释放）；根/父/子缓存命中统一走 `freshCached`——查询内已固定节点不再走到龄判断与 Binder 回源，查询外仍保持原有 TTL（有文本 1s / 无文本 2s）；`clearNodeCache` 照常清空缓存，不改变新窗口/开屏清缓存语义。
- 目的：长查询（多选择器 + 排除链 + 关系遍历）中降低重复节点读取与超时取消概率，同时避免查询中途根节点漂移。
- 测试：`skip-ad-v8/gkd-app/src/androidHostTest/kotlin/li/gkd/app/matching/query/QueryNodePinsTest.kt`（固定复用、嵌套共享、退出释放、非法退出 3 项）。

### 3. 快照悬浮球悬浮层回退（对照 2.6.226）
- 文件：`skip-ad-v8/gkd-app/src/androidMain/kotlin/li/gkd/app/learning/LearningOverlay.kt`
- 改动：`TYPE_ACCESSIBILITY_OVERLAY` 挂载遇到 `BadTokenException` / `SecurityException` / `InvalidDisplayException` 时，回退 `TYPE_APPLICATION_OVERLAY`（需「显示在其他应用上层」权限，未授权时抛出明确指引文案）；记录实际挂载的 `WindowManager`，拖动更新与移除走同一实例，避免跨 WindowManager 操作失败。
- 目的：部分 ROM 上无障碍悬浮层不可用时，快照学习不再直接失败。

### 4. 已具备、不再重复移植的项（自查确认）
| 参考实现能力 | 本仓库现状 |
| --- | --- |
| 同一控件多条相同规则只执行 1 次 | `RuleQuery.kt` 一轮评估成功提交一个动作后即返回（v2.1.75 已落地并注释对照） |
| 节点缓存降低 Binder 读取 | `A11yQueryContext` LRU 缓存 child/parent/index + TTL 1s/2s（v2.1.45 对照 GKD 1.13.2 校准）+ 本日新增查询内固定 |
| 检查更新多源/进度/容错 | `MirrorRoutePlanner` 记分卡 + Gitee/GitHub/JSProxy/jsDelivr 等 6 镜像 + 官方兜底 + 断点续传/进度（v2.1.44 已固化） |
| 崩溃记录与重启上限 | `CrashRecorder` / `CrashRestartGuard` / `FileCrashStorage`（App.kt 已接入） |
| 悬浮提示无障碍层失败回退应用层 | `AndroidToastUtils.attachOverlay` 已实现 a11y→app overlay→系统 Toast 三级回退 |
| 无线 ADB / Shizuku 特权、保活恢复 | 现有 `priv` 模块 + `BootReceiver`（v2.1.78 已补 `USER_UNLOCKED` / `QUICKBOOT_POWERON`） |
| 音量键快捷绑定问题 | 本仓库无音量键快捷绑定，无需处理 |

### 5. 明确不移植的项
- 红果/公众号等特定 App 规则与反误滑保护：属参考实现自有订阅数据/业务规则，本仓库由内置订阅与 `VendorSplashRules` 治理，不引入外部私有规则。
- 网盘更新源（蓝奏等）：与 CLAUDE.md 通道定序（Gitee 首道 + 记分卡）冲突，且外链存在失效/中断与合规不可控问题，不引入。
- 参考实现私有特权服务接管/设备通知面板等架构专有实现：与本仓库 `priv` 模块及 H5 UI 结构不同，按需另评估。

## 三、验证记录

- `:gkd-app:compileAndroidMain`：**编译通过**（任务 `:gkd-app:compileAndroidMain` 执行成功，`:gkd-app:compileAndroidHostTest` 同步编译通过；无本次改动相关编译错误）。
- `:gkd-app:testAndroidHostTest`（筛选 `ScreenGeometryTest`、`QueryNodePinsTest`、`A11yNodeTimeTest`、`A11yGesturesTest`）：
  - `ScreenGeometryTest`：**6/6 通过**（API 分流、回退、边界/非有限坐标、协程上下文隔离）；
  - `QueryNodePinsTest`：**3/3 通过**（查询内固定复用、嵌套共享、退出释放）；
  - 既有的 Robolectric 用例 `A11yGesturesTest` / `A11yNodeTimeTest` 在类初始化阶段失败：`MavenDependencyResolver.java:111` → `FileNotFoundException`（本机构建环境缺少 Robolectric `android-all` 缓存且离线解析失败），**与本次改动无关**；两者在本日改动前即依赖该环境缓存。
- 说明：本机构建环境 `Temp/android-sdk` 缺失的平台元数据/占位文件（`platforms/android-37.0/build.prop`、`framework.aidl` 等）已在环境侧补齐以让 Gradle 可解析 SDK；**均位于临时目录，未进入仓库**。
- `check-appjs.sh` / secret-scan：本日改动不涉及 H5 与凭据。

