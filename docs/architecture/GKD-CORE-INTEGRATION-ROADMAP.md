# GKD 核心能力迁移整合路线图（GKD-CORE-INTEGRATION-ROADMAP.md）

> 阶段十三（2026-12-19）产出 · 任务 B：GKD 上游核心能力 ↔ Skip-Ad 当前实现差距审查与迁移路线图。
> 本文件是长期迁移计划的**唯一作业基线**：每完成一项按「完成标准」验收并回写状态；上游基线变化时按 §F 机制重审。
> 证据纪律：本表所有「Skip-Ad 现状」均以 2026-12-19 当前工作树（分支 `maintenance/stage13-gkd-integration`，基点 `e765afa0` = main）实测为准；「上游现状」以仓库内固定快照实测为准（非记忆）。

## A. 上游基线

| 项 | 值 | 证据 |
|---|---|---|
| 上游仓库 | https://github.com/gkd-kit/gkd | — |
| 上游分支 | `main` | — |
| 上游版本 | **v1.13.2**（上游最后 release） | tag v1.13.2 |
| 上游 commit | `301e7e0a2aeb6ede954dcb93dbf53e56ae45a57d`（commit message "chore: prepare v1.13.2 release"，2026-11-13T07:35:36Z） | `GET /repos/gkd-kit/gkd/commits/main` 实查 |
| **今日复查（2026-12-19）** | HEAD 仍 = `301e7e0a`，**零新提交**（基线后 36 天） | 本阶段实测：api.github.com 返回 sha 与基准逐字相等 |
| **月检（2026-12-20 · 阶段十六）** | HEAD 仍 = `301e7e0a`，**零新提交**（基线后 37 天）；快照 SHA256SUMS 全量校验 **1196 文件 0 失败**（现场重跑） | `GET /repos/gkd-kit/gkd/commits/main` 现场实查 + `sha256sum -c` 现场 |
| **交叉复验（2026-12-20 · 阶段十七）** | HEAD 仍 = `301e7e0a`，**零新提交**（同日第二查）；快照 SHA256SUMS 重跑 **1196 文件 0 失败**（基点 = gkd-snapshot 目录内执行——从仓库根执行会全量 `FAILED open or read`，属校验基点错误非快照损坏） | `GET /repos/gkd-kit/gkd/commits/main` 现场实查 + `sha256sum -c` 现场 |
| **月检（2026-12-20 · 阶段十八）** | HEAD 仍 = `301e7e0a`，**零新提交**（同日第三查）；快照 SHA256SUMS 复跑 **0 失败**（目录基点执行） | `GET /repos/gkd-kit/gkd/commits/main` 现场实查 + `sha256sum -c` 现场 |
| **阶段二十专项（2026-12-20 · 核心引擎审计）** | HEAD 仍 = `301e7e0a`，**零新提交**（同日第四查，浅克隆 50 提交实测拉取对照）；用户点名六个上游修复（837a4b9/145ba62/2aa8859/8fb7ed0/8c2b385/37e1b2a+07e18d2）逐一 diff 实证**全部在本仓 IDENT 在场** | 本阶段实测：git clone --depth 50 + 逐文件 diff（证据见 `docs/reports/stage20/GKD-CORE-PARITY-MATRIX.md`） |
| 本次对照源码范围 | 仓库内固定快照 `.agents/skills/skip-ad-project/references/gkd-snapshot/`（1196 文件，`SHA256SUMS.txt` 全量校验 **0 失败**，本阶段实测）；Skip-Ad 侧 = `skip-ad-v8/` 全工程 | 快照完整性校验本阶段重跑 |
| 对照方法 | `diff -rq`（目录级）+ `diff`（文件级）+ 桥方法/Manifest/可达性 grep 实测 | 见各域表「证据」列 |
| 既有对照资产（继续有效） | `upstream-comparison/module-mapping.md`（文件级五源分类 A/B/C/D/E）、`behavior-differences.md`（20 项行为差异）、`GKD-UPSTREAM-INDEX.md`（15 问题域入口）、`UPSTREAM-METADATA.md`（版本权威） | 2026-12-18 二轮复核版 |

> **结论（对照基线）**：D 类差异（上游已改未同步）当前**恒为零**——本路线图全部差距均为「Skip-Ad 未整合/未接入」型，不存在「上游新修复未跟进」型。

---

## B. 五大领域差距表

> 差距类型：`COMPLETE`（完整，含等价物）/ `PARTIAL`（部分实现）/ `MISSING`（无实现）/ `NOT_INTEGRATED`（代码在场但运行时不可达/无入口）/ `BLOCKED`（依赖外部条件）。每行附验收测试与优先级（P0–P3，判据见 §D）。

### B1. Matching（规则匹配引擎）

| # | 上游能力 | GKD 源码位置（快照内） | Skip-Ad 当前实现 | 差距类型 | 迁移方案 | 验收测试 | 优先级 |
|---|---|---|---|---|---|---|---|
| M1 | 调度状态机/命令分发/规则查询链 | `matching/MatchScheduleMachine.kt`(385行) / `MatchCoordinator.kt`(731行) / `matching/query/RuleQuery.kt`(142行) | 同路径，B 类微改（392/739/150 行）；决策语义与上游一致 | COMPLETE（继承+微适配） | 无需迁移；上游更新时走 §四暂不合并清单三方评审 | diff 逐行 + matchingRegression 全绿 | — |
| M2 | 事件裁决与时序（8 常数） | `matching/input/MatchInputs.kt` / `MatchTimingPolicy.kt`（26 行 8 常数） | 同路径 B 类叠加：8 常数全继承同值 + 3 自有时序面（settledContentFloor 800 / settledFollowUp 500 / splashFastWindow 1500——上游无对应物，有 CLAUDE.md §五十一/§五十四.3 定案） | COMPLETE（叠加优化） | 功耗三红线不回退；上游新时序改进按 §F 跟进 | MatchInputsTest / matchingRegression（虚拟时钟场景） | — |
| M3 | 规则状态机（actionMaximum/冷却/MatchTimeout/resetMatch 三型） | `rule/RuleStatus.kt` / `rule/ResolvedRule.kt`(:199 resetState / :207 onActivityTransition) | **逐字节一致**（本阶段 diff 实证） | COMPLETE | 无需迁移 | RuleRuntimeTest 等 jvmTest（继承） | — |
| M4 | 匹配诊断体系 | `service/MatchDiagnosticService.kt` + `matching/diagnostics/`(22 文件) + `development/matching/MatchDebugRuns.kt`（Compose 调试页） | 服务与 diagnostics 数据层 A 类继承；**Compose 调试页 NOT_INTEGRATED**（不可达，见 §C-死代码树）；H5 等价物 = 触发记录页（`record/` 8 文件 C 类 + EngineEventLog 表 schema 20） | PARTIAL（诊断入口 H5 化不完整——MatchQueryRecording 导出等深诊断无用户入口） | P2：触发记录页增加「诊断导出」入口（消费既有 diagnostics 数据，不新造引擎面） | H5 E2E + jvmTest diagnostics 域 | P2 |
| M5 | 无效点击后自愈补点（上游无此能力） | — | `AndroidMatchHost.kt`(:506-533) C 类：EngineActionEffectTracker 8s/3 轮判定 → Ready+点击系动作 → verify 通道补点（每 (规则,Activity) 至多一次；走正常评估链不强制）。**已知边界（阶段十二定案）：actionMaximum:1 规则无效点击烧完配额后，ActionLimitReached 使同次开屏内补点不可用**——此为继承上游语义（M3 一致），非实现缺陷 | PARTIAL（补点覆盖度边界如实登记） | **P0 研究项（R1）**：对照上游找 GKD 兼容通道——候选①规则内容层：开屏类规则提高 actionMaximum（生态惯例，如 667 多数组 ≥2）；候选② B 类叠加：action_no_effect 判定时经标准 `RuleTransition.Reset` 复位配额（偏离上游，须真机验证 + 不对作者刻意 actionMaximum:1 防误触规则放宽）；**禁止绕过动作配额/安全状态** | jvmTest 补点专项（既有）+ 新增「actionMaximum:1 无效点击」用例 + 真机取证 | **P0** |
| M6 | 场景回归（虚拟时钟） | `src/jvmTest/resources/matching-scenarios/` + `docs/matching-regression.md` | 同路径继承；`:gkd-app:matchingRegression` 任务在场（build.gradle.kts:150 实证） | COMPLETE | 上游场景更新随 §F 跟进 | matchingRegression 全绿 | — |

### B2. Selector（选择器与节点系统）

| # | 上游能力 | GKD 源码位置 | Skip-Ad 当前实现 | 差距类型 | 迁移方案 | 验收测试 | 优先级 |
|---|---|---|---|---|---|---|---|
| S1 | 选择器引擎（语法/属性/关系算子/执行程序/FastQuery） | `gkd-selector/src/commonMain/kotlin/li/gkd/selector/`（38 文件） | **逐字节一致**（`diff -r` 零输出，2026-12-18 实测 + 本阶段沿用） | COMPLETE | 无需迁移；上游更新优先级最高（规则兼容根基） | gkd-selector jvmTest 全量 + 极端文字用例 | — |
| S2 | 节点获取与遍历（读取器工作池/节点封装） | `matching/query/A11yNodes.kt` / `MatchNodeReader.kt` | A 类继承（已知沙箱 flaky 基线位于双方共同实现——真机/CI 不受影响） | COMPLETE | — | MatchNodeReaderTest（沙箱基线 §三十六.3 归因口径） | — |
| S3 | 节点查询上下文（root/缓存/快路径） | `matching/query/A11yQueryContext.kt`（769 行） | B 类（794 行，diff 39）：缓存 TTL 三轮治理回稳 1s/2s（v2.1.45，与上游语义一致）；`getFastQueryNodes`（findAccessibilityNodeInfosByText 调用点）继承 | COMPLETE（叠加） | 缓存 TTL 常数改动前 diff 上游（§五十四.3） | 既有缓存域测试 | — |
| S4 | 选择器语义官方文档 | `docs/rule-expressions.md`（快照内离线） | 可用（快照随仓库分发） | COMPLETE | — | — | — |

> B2 域结论：**无差距**。选择器语义仲裁时本地 `gkd-selector` 源码即上游真身（CLAUDE.md §四十三.1 实证语义继续有效）。

### B3. Snapshot（快照体系）

| # | 上游能力 | GKD 源码位置 | Skip-Ad 当前实现 | 差距类型 | 迁移方案 | 验收测试 | 优先级 |
|---|---|---|---|---|---|---|---|
| N1 | 快照数据层（存储/文件布局/节点树/目录事务） | `snapshot/SnapshotStore.kt` 等 6 文件 + `platform/` | A 类继承 + C 类新增 `SnapshotPickSupport.kt`（截图点选命中链）`SnapshotTreeRender.kt`（纯函数树渲染） | COMPLETE | — | 既有 jvmTest | — |
| N2 | 快照采集（media projection 截屏服务） | `service/ScreenshotService.kt` + Manifest `FOREGROUND_SERVICE_MEDIA_PROJECTION` | A 类继承；触发三通道：音量下键消费制（**E 类超越上游**，v2.1.7 定案）→ 广播兜底 → 快设磁贴（`SnapshotTileService` A 类保留）；拍屏回流 60s 直达（v2.1.46） | COMPLETE | — | 触发链 jvmTest + 真机（ROM 行为面） | — |
| N3 | 快照浏览 UI（列表/预览/节点树/属性检查器/分组） | `ui/snapshot/`（14 文件：SnapshotPage/ViewModel、GkSnapshotNodeInspector、SnapshotGrouping…） | Compose 页代码在场但 **NOT_INTEGRATED**（§C 死代码树——`SnapshotPage` 唯一引用者 `GkAppNavigation` 自身不可达）；H5 等价物：快照列表/删除/清空（桥 5 方法）+ 截图点选（`snapshotHitAsync`，v2.1.41 正统路线）+ 树浏览（`snapshotTreeAsync`，深度≤4/子≤12/总≤200/仅可见节点）+ 试金石（`customRuleTestAsync` 对最近快照逐规则求值）+ **节点检查器（阶段十九 R4）**：`snapshotInspectAsync` → `SnapshotNodeInspectRender`（commonMain 纯函数，AttrInfo 全 21 字段 + idQf/textQf）→ H5 检查器折叠区（点行展开属性面板 5 分组/点箭头折叠子树；quickFind ⚡ 标记；null→「—」；毒载荷 esc 零注入） | **IMPLEMENTED（AUTOMATED_TESTED · DEBUG_APK_BUILT · 真机 BLOCKED）**（检查器已实施；**批量分组操作仍无 H5 等价**——低频面，按需评估） | R4 已实施（阶段十九，`docs/reports/STAGE19-R4-SNAPSHOT-INSPECTOR-REPORT.md`）；上游对话框 12 分组同源对齐；真机清单 `docs/testing/R4-REAL-DEVICE-TEST-CHECKLIST.md` | jvmTest 10 用例 + E2E 9 组（I3：面板 DOM vs 桥数据 21 字段零 mismatch） | P1 |
| N4 | 快照分享（图片分享带边距标注 / 上传 GitHub 资产取链接） | `ui/snapshot/SnapshotShareInsets.kt` / `GkSnapshotShareProgress.kt`；SnapshotPage `showLinks`（链接复制） | **B 类修改移除了 GitHub 资产链接面**（SnapshotPage diff 实证：showLinks/showCurrentLinks 整段删除——Skip-Ad 不用上游资产托管）；SnapshotViewModel 保留取消闸修复；**H5 分享入口已实施（阶段十八 R5）**：`WebUiBridge.snapshotShareAsync`（单张归档 ZIP=节点 json+截图，上游 `createArchive` 原链路原格式）→ ACTION_SEND + FileProvider content URI（authority `${applicationId}.provider` 运行时形态——Debug 后缀/Release 自动匹配）+ FLAG_GRANT_READ_URI_PERMISSION + createChooser；体量闸 50MB（`SnapshotShareLimits` 纯函数）；未移交归档当场 deleteArchive、移交后 cache 过期（1h 启动清理）收尾；反馈报告不携带快照图片（FeedbackReport 实测，维持不变） | **IMPLEMENTED（AUTOMATED_TESTED · Android 编译已验 · 真机 BLOCKED）**（用户侧「把快照证据给维护者」的通路补齐——P8「带快照的反馈才能转化为规则」的取证质量通道打通） | **P1（R5）已实施（阶段十八）**：快照分享（FileProvider + ACTION_SEND 分享截图与节点信息——GKD 同款能力、Skip-Ad 化为 H5 按钮）；不上传 GitHub 资产（维持删除决策） | H5 E2E 17 断言全绿（入口可发现/happy path/忙闸/失败×3/单删清空回归/安全面零 file:// 零本地路径）+ SnapshotShareLimitsTest 3/3 + 既有 SnapshotShareChecks 回归绿；**真机分享链（ROM 分享面板行为）待验——真机解锁后过真机矩阵才 COMPLETE** | **P1（实施完成·Android 编译已验·真机待验）** |
| N5 | 快照设置（截图服务/按钮/音量触发/截图触发/隐藏状态栏） | `ui/snapshot/SnapshotSettingsPage.kt` | H5 自有三键：`setSnapshotCaptureEnabled/AutoReturn/KeepOn`（桥实测在场）+ 音量键开关；上游「隐藏状态栏」等采集细节设置未对齐 | PARTIAL | P2：评估补齐剩余设置项（先列用户反馈频率证据，无需求不搬——避免功能堆叠） | H5 E2E | P2 |
| N6 | 智慧岛式手动坐标兜底（#2982 用户建议：规则识别不到时手动指定坐标点掉） | 上游无此能力（GKD 无坐标兜底交互） | **需求池未实现**；已定约束（#2982 答复 + P13 红线）：①普通节点匹配优先；②坐标只作明确兜底；③用户明确选择确认；④not_matched 禁止自动盲点；⑤越界坐标拒绝；⑥形态=「快照锚定 + 相对坐标」非裸坐标 | **BLOCKED**（须真机取证 + 用户裁决后才立项） | 立项前置条件：快照取证数据证明「三无钮且 hitPicks 三兜底失败」的高频场景真实存在；实现绑定快照结构门控（P13 形态） | 真机矩阵 + 误触红线断言 | P3（前置 BLOCKED） |

### B4. Subscription Editor（订阅与规则管理）

| # | 上游能力 | GKD 源码位置 | Skip-Ad 当前实现 | 差距类型 | 迁移方案 | 验收测试 | 优先级 |
|---|---|---|---|---|---|---|---|
| U1 | 订阅解析/编辑构件（JSON5 解析 + merge DSL + 组名校验） | `subscription/SubscriptionInputParser.kt`(178行) / `SubscriptionEditor.kt`(311行) | **逐字节一致**（md5 两侧相同，2026-12-18 实证） | COMPLETE（「用户规则只走 GKD 构件」纪律的物理基础） | — | subscription 域 24 测试类 | — |
| U2 | 订阅仓库（更新/刷新/合并/删除/备份事务回滚/URL 规范化） | `subscription/SubscriptionRepository.kt`(808行：captureBackup/withBackupTransaction/addOrModifyRemote/refresh) | B 类（984 行，diff 178）：内嵌种子 667 + removedSeeds 迁移 + 本地订阅 #−2 保障 + VendorSplashRules 批次挂载；核心 API（事务回滚/refresh/delete）继承 | COMPLETE（叠加） | — | UpdateErrorChecks / 迁移测试 | — |
| U3 | 订阅分类/组两层控制（三态开关/覆写链） | `rule/RuleGroupConfigService.kt` / `RuleGroupPolicy.kt` / `ui/subscription/`（SubsCategoryPage 等 Compose 管理页） | 引擎层 A 类继承；H5 等价物完整在场（v2.1.12 两层控制面：`subsCategoriesJson/subsCategorySetAsync/subsGroupSetAsync/subsAppSetAsync` 桥 + 覆写语义与引擎同源） | COMPLETE | — | 覆写语义 jvmTest（继承）+ H5 E2E | — |
| U4 | **用户添加远端订阅**（URL 导入/分享拉起/`addOrModifyRemote`） | `SubscriptionRepository.kt:403 addOrModifyRemote` + `entry/OpenSchemeActivity`（gkd:// 深链）→ `AndroidMainState.handleGkdUri` | 数据层 API 在场（:622）；深链入口活/Compose 出口死（阶段十四 §9.5 修正）；H5 入口已实施（阶段十五）+ **P12 确认链硬化（阶段十六 v2.1.49）** | **PARTIAL（IMPLEMENTED · 确认链硬化 · AUTOMATED_TESTED · 真机 BLOCKED）** | **P0（R2）已实施（阶段十五）+ 确认链修正（阶段十六）**：H5「添加订阅」入口（页内弹窗+前端预检+防抖三闸+30s 硬超时+**显式功耗确认勾选框**——默认不勾、未勾选零 netCall）→ `WebUiBridge.subsAddAsync`（payload {url, confirmed}——缺省 false）→ `SubsCategoryControls.addSubscriptionJson(url, confirmed)`（URL 终检 + **确认闸入口拒绝**——未确认零行写入零联网，不制造 enable=false 死态行）→ `addOrModifyRemote` 零新解析链复用 → 确认后 `requestEnabled(confirmed=true)` 启用链。用户订阅不计入内置源上限（零代码隔离）。测试：订阅域 165/165 + 全量 757（含 P12 确认闸用例）+ H5 E2E 9 组全绿。**真机矩阵四项 BLOCKED（`docs/testing/R2-REAL-DEVICE-ACCEPTANCE-MATRIX.md` B1-B9 全过后才 COMPLETE）**。证据：`docs/reports/STAGE15-R2-IMPLEMENTATION-REPORT.md` + `docs/reports/STAGE16-R2-VALIDATION-GKD-PROGRESS.md` + `docs/reports/STAGE17-DELIVERY-HARDENING-REPORT.md`（阶段十七：Android 平台编译验证 assembleGkdDebug BUILD SUCCESSFUL + P12 独立复核 8 检查点无漏洞 + E2E 复测 10 场景全绿） | jvmTest + H5 E2E 全绿；Android 平台编译验证通过；真机待验 | **P0（实施完成·androidMain 编译已验·真机待验）** |
| U5 | 备份导入/导出（zip 全量设置+订阅迁移） | `backup/BackupManager.kt` / `BackupArchiveReader.kt`；`OpenFileActivity`（content zip）→ `importBackupArchive` | Manifest 声明 OpenFileActivity（zip mimeType）但 `MainActivity` **不消费**（实测无 importBackupArchive/zip 处理）；H5 无导出/导入桥与方法；换机迁移能力缺失 | **MISSING**（数据可移植性整条断链） | **P2（R6）**：H5「我的」页新增「备份导出/导入」（导出 FileProvider 写 zip + 分享；导入走既有 OpenFileActivity → 恢复 MainActivity 消费链；备份内容=设置+订阅配置——不动签名/凭据） | BackupManager jvmTest + 真机导入导出往返 + 旧数据兼容 | P2 |
| U6 | 排除规则编辑（全局组排除应用/组内排除——ExcludeData） | `ui/subscription/RuleExcludeEditing.kt` + `RuleExcludeEditorPage/ViewModel` + `SubsGlobalGroupExcludePage`（写入 SubscriptionConfigStore；引擎 `rule/RuleLimitations.kt` 消费） | 引擎消费链 A 类继承（订阅声明 exclusions 生效）；**H5 等价物已实施（阶段十六 v2.1.49 R3）**：「按应用精确开关」第三页签「全局组排除」（组清单 → 单组按应用三态：开=!pkg 强制启用/关=pkg 排除/恢复默认=清键——ExcludeData 通道，桥三方法 subsGlobalGroupsJson/subsGlobalGroupAppsJson/subsGlobalGroupAppSetAsync → RuleGroupConfigService prepare→apply 原生链）+ **作者停用应用强制启用的确认链**（GlobalAppEnableWarning → needConfirm → H5 确认 → confirmed=true 落库）；exclude 源码文本编辑形态未实施（按需评估） | **IMPLEMENTED（AUTOMATED_TESTED · 真机待验）** | R3 已实施（阶段十六）；真机验证 = 排除生效于真机广告场景（真机面板解锁后执行）；文本编辑形态按需评估 | 排除链 jvmTest（集成 ⑰a-i + 纯函数 7 组）+ H5 E2E 4 组全绿（阶段十七复测 7 场景全绿 + Android 平台编译验证通过——`STAGE17-DELIVERY-HARDENING-REPORT.md`）；真机待验 | **P1（实施完成·androidMain 编译已验·真机待验）** |
| U7 | 订阅组源码编辑（UpsertRuleGroupPage 编辑任意组 JSON5） | `ui/subscription/UpsertRuleGroupPage.kt` + `EditorSaveSession.kt` | Compose 不可达；H5 等价物仅覆盖**本地订阅**（自定义规则源码模式 + CustomRules），远端订阅组不可编辑（与「不覆盖三方订阅」纪律自洽——远端更新会覆盖本地改动，GKD 同样如此） | PARTIAL（本地面 COMPLETE，远端面按产品纪律有意不开放） | 维持现状（纪律依据 CLAUDE.md §二十七/§5.2）；若用户反馈驱动再评估 | — | — |
| U8 | 分类元编辑（分类改名/排序/删除） | `ui/subscription/CategoryEditorPage.kt` | H5 分类开关面 COMPLETE；分类改名/重排无入口（低价值面） | PARTIAL | 按需（用户反馈驱动） | H5 E2E | P3 |
| U9 | 触发/动作记录页 | `ui/subscription/ActionLogPage.kt` | H5 触发记录页等价（结果徽标体系超越上游，§三 日志真实性） | COMPLETE | — | EngineEventLog 查询链测试 | — |

### B5. Privileged Service（特权服务与动作执行）

| # | 上游能力 | GKD 源码位置 | Skip-Ad 当前实现 | 差距类型 | 迁移方案 | 验收测试 | 优先级 |
|---|---|---|---|---|---|---|---|
| P1 | 特权核心（Shizuku/ADB 无线配对/ROOT/外部启动 + UiAutomation 代理 + hidden API 面） | `priv/`（androidMain + commonMain 全模块，含 shizuku/ 子包） | **逐字节一致**（本阶段 diff -rq 双目录零输出实测） | COMPLETE | — | priv 域 jvmTest（继承）+ 真机四通道 | — |
| P2 | 特权服务页（四通道分类 UI） | `ui/PrivilegeServicePage.kt` + `PrivilegeServiceViewModel.kt` + `priv-kit` PrivilegeScaffold | **原生页 `PrivilegeServiceActivity`（121 行）承载 priv-kit `PrivilegeScaffold` 四通道 + 品牌色板**（v2.1.42 定案形态——「像 GKD 那样分类」的唯一正解）；H5 行直达 + 三态状态卡（`privilegeStatusAsync/Open/StopAsync` 桥实测在场）；常驻通知页同批（`notifInfoAsync/setNotifCustomAsync`） | COMPLETE | — | 真机四通道连接矩阵（ROOT/ADB/Shizuku/外部）——**沙箱不可验，真机待验** | — |
| P3 | 动作执行（click/clickNode/clickCenter/longClick/back/swipe + 手势回调） | `matching/action/ActionPerformer.kt`(339行) / `A11yGestures.kt` | B 类（426 行，diff 145）：特权 tap 三态降级（IOException 不判负→a11y 手势补发，v2.1.43 #2870）+ 短手势 ≥150ms 注册下限（#2921）+ outcomeReason 细化；**动作限制/冷却/生命周期/IPC 全继承** | COMPLETE（叠加优化） | — | 动作域 jvmTest + 真机（降级链） | — |
| P4 | 无障碍服务与特权服务职责分离 | `service/A11yService.kt`(268行) + priv AutomationSession | B 类（294 行，diff 26）：连接编排细化 + EngineEventLogWriter 钩子 + **本地独有 `onKeyEvent` 按键消费制（E 类——上游无此方法，v2.1.7 定案，不得对齐上游删除）** | COMPLETE | — | 触发链 jvmTest + 真机（按键消费 ROM 行为） | — |

> B5 域结论：**无功能性差距**（全量一致 + 两处有意叠加/设计差异）。唯一待办=真机四通道验证（环境 BLOCKED，非代码缺口）。

---

## C. 功能完整性矩阵（第四部分十问逐项）

状态记号：`COMPLETE` / `PARTIAL` / `MISSING` / `NOT_INTEGRATED`（有代码没接入）/ `BLOCKED`（环境/裁决待解）。

| 能力 | 状态 | 一句话依据 |
|---|---|---|
| 选择器引擎（语法/执行/快路径） | COMPLETE | 38 文件逐字节一致 |
| 规则匹配引擎核心（调度/状态机/查询） | COMPLETE | B 类叠加保留上游语义；ResolvedRule 逐字节一致 |
| 匹配时序 8 常数 | COMPLETE | 全继承同值 |
| 功耗叠加面（稳态地板/合并窗/缓存 TTL） | COMPLETE（自有，上游无对应物） | 三红线定案在案 |
| 无效点击自愈补点 | **PARTIAL** | actionMaximum:1 边界（M5/R1） |
| 匹配深诊断入口 | PARTIAL | 数据层在场、用户入口缺（M4） |
| 场景回归 matchingRegression | COMPLETE | 任务与场景文件继承 |
| 节点获取/遍历/缓存 | COMPLETE | A 类 + TTL 治理回稳 |
| 快照数据层/采集链 | COMPLETE | A 类 + 音量键 E 类 |
| 快照选点（截图点选 + 三无钮兜底） | COMPLETE | v2.1.41 正统路线 |
| 快照树浏览 + 属性检查器 | **IMPLEMENTATED（AUTOMATED_TESTED · DEBUG_APK_BUILT · 真机 BLOCKED）** | 树浏览在（v2.1.40）；检查器面板已实施（阶段十九 R4，N3）——真机帧率待验 |
| 快照分享 | **IMPLEMENTED（AUTOMATED_TESTED · Android 编译已验 · 真机 BLOCKED）** | H5 入口+桥+归档链已实施（阶段十八 R5，`STAGE18-R5-SNAPSHOT-SHARING-REPORT.md`）；上游资产链接面维持删除（N4）；ROM 分享面板真机待验 |
| 快照设置 | PARTIAL | H5 三键 vs 上游全设置页（N5） |
| 智慧岛手动坐标兜底 | **BLOCKED** | 真机取证 + 用户裁决前置（N6） |
| 订阅解析/编辑构件 | COMPLETE | md5 相同 |
| 订阅更新/回滚事务 | COMPLETE（叠加） | B 类仓库保留全 API |
| 分类/组两层开关 | COMPLETE | H5 等价 + 引擎同源 |
| 用户添加远端订阅 | **PARTIAL（IMPLEMENTED · 确认链硬化 · AUTOMATED_TESTED · Android 编译已验 · 真机 BLOCKED）** | H5 入口+桥+确认链（阶段十五实施+阶段十六 P12 硬化）；androidMain 已随 Debug 构建编译验证（阶段十七）；真机矩阵 B1-B9 待验（U4） |
| 备份导入/导出 | **MISSING** | 桥/链双断（U5） |
| 排除规则编辑 | **IMPLEMENTED（AUTOMATED_TESTED · Android 编译已验 · 真机待验）** | H5 全局组排除页签已实施（阶段十六 R3）；androidMain 已随 Debug 构建编译验证（阶段十七）；排除生效真机面待验（U6） |
| 订阅组源码编辑 | PARTIAL（本地 COMPLETE/远端有意不开放） | 产品纪律自洽（U7） |
| 分类元编辑（改名/排序） | PARTIAL | 低价值面（U8） |
| 特权服务全模块 + 原生页 + 降级链 | COMPLETE | 逐字节 + v2.1.42 形态 |
| 动作执行（全动作族） | COMPLETE（叠加） | B 类三处增强 |
| 常驻通知 + 自定义文案 | COMPLETE | v2.1.41 定案 |
| **Compose UI 全树（上游 AppRoot/GkAppNavigation + home 26/subscription 36/snapshot 14/settings 24 页）** | **NOT_INTEGRATED（死代码）** | `AppRoot.kt` 零引用者；`GkAppNavigation` 仅 DesktopLauncher（jvmMain 桌面宿主）引用；Manifest 无对应 Activity（本阶段 grep 实证） |
| gkd:// 深链路由 | **NOT_INTEGRATED** | scheme 已声明、MainActivity 不消费 GkdLink |
| 上游近期新增未跟进 | 无 | 上游零新提交（2026-12-19/12-20 两日实查） |

**十问对照要点**（对应第四部分）：
1. 完整存在：见上表 COMPLETE 行（引擎/选择器/特权/解析编辑器/两层开关/选点链）。
2. 部分实现：补点、深诊断、树检查器、快照设置、分类元编辑。
3. 有代码没接入：**Compose UI 全树（~100 文件死代码）**、gkd:// 深链（Compose 出口）、排除规则编辑、备份导入 OpenFileActivity（远端订阅 API 已于阶段十五接入 H5）。
4. 完全缺失：H5 备份导出/导入（远端订阅添加 UI 已于阶段十五实施、快照分享已于阶段十八实施——均真机待验）。
5. 与现有设计冲突：~~远端订阅添加 ×「内置源 ≤2」上限纪律~~（已裁决：上限仅限内置源，用户自添加不计入——阶段十五实施采用零代码隔离）；Compose 树保留 × 维护负担（处置策略见 R7）。
6. 依赖 GKD 原生 UI 的能力：排除规则编辑、订阅组编辑、快照检查器/分享、分类元编辑（均须 H5 重新设计入口，数据层全部复用既有构件——**不复制第二条组装链**，§二十八.2 纪律）。
7. 需要 Skip-Ad 自有 UI 重新设计：R2（添加订阅，已实施）、R3（排除应用，已实施）、R5（快照分享，已实施——阶段十八）、R6（备份）、R4（检查器面板）。
8. 数据格式/升级兼容：R2/R3 走 `addOrModifyRemote`/`SubscriptionConfigStore` 既有 additive-only 通道；R6 备份 zip 格式沿用上游 BackupManager（版本字段兼容旧导出——无存量导出，风险为零起步）；R5 不动 DB。**全部不触碰 Room schema 20 既有表**。
9. Android 特定权限/真机验证：N6 智慧岛（坐标取证）、P2 特权四通道连接矩阵、N4 分享链 ROM 行为、快照设置 ROM 兼容——沙箱全部 BLOCKED，真机面板解锁后执行。
10. 上游近期新增：无（零新提交）。

---

## D. 迁移优先级（判据声明）

| 级 | 判据（用户定义） | 落入项 |
|---|---|---|
| **P0** | 影响规则实际匹配和广告跳过效果的核心能力 | R1 补点 × actionMaximum:1 兼容通道（无效点击后同窗不再点 = 用户看到「点了广告还在」）；R2 用户远端订阅入口（规则覆盖广度 = 三方生态接入能力，跳过效果直接变量） |
| **P1** | 影响引擎完整性、稳定性和兼容性 | R3 排除规则编辑（误触止损粒度）；R4 快照检查器（建规则质量）；R5 快照分享（反馈取证质量 → 规则迭代闭环）；R7 Compose 死代码树处置策略（回归风险与维护成本治理） |
| **P2** | 订阅管理、快照治理和用户交互 | R6 备份导入导出（换机迁移）；M4 深诊断入口；N5 快照设置补齐 |
| **P3** | 性能优化、体验增强和非关键能力 | N6 智慧岛坐标兜底（BLOCKED 前置）；U8 分类元编辑；gkd:// 深链路由补全 |

优先级依据均为上表证据行，非主观排序。

---

## E. 分阶段实施计划

> 总纪律（全程适用）：① 每阶段只动该阶段清单内文件（最小 diff）；② 涉引擎/订阅/桥/H5 的改动先过 `references/v7-v8-compat.md` 保护清单 + CLAUDE.md 对应节；③ 全部走「数据层复用既有 GKD 构件、UI 层 H5 自有」路线（§二十八.2 禁止自创第二条规则组装链）；④ 每阶段完成后 `docs/recurring-problems.md` §0 防复发清单过一遍。

### E1（P0）：补点兼容通道 + 远端订阅入口

| 项 | 内容 |
|---|---|
| 目标 | ① actionMaximum:1 规则的无效点击不再锁死同次开屏；② 用户可添加自选远端订阅 |
| 模块/文件 | R1：`AndroidMatchHost.kt`（补点挂点区）、`EngineActionEffectTracker.kt`（判定侧）、新增 jvmTest 用例；候选方案②涉 `ResolvedRule.resetState` 调用链（经 `RuleTransition.Reset`——**不改 RuleStatus/ResolvedRule 本体**）。R2：`WebUiBridge.kt`（新增 subsAddAsync 桥——异步 netCb 模式）、`assets/www/app.js`（订阅管理页添加入口 + URL 校验前端）、`addOrModifyRemote` 消费（零改动复用） |
| 依赖 | R1 无外部依赖（方案①纯规则内容=零代码）；R2 依赖「上限 2 源」口径的用户裁决（内置 vs 用户自添加是否同池计数） |
| 预计修改范围 | R1 方案②约 60-120 行含测试；R2 约 200-300 行（H5 表单 + 桥 + E2E） |
| 兼容性风险 | R1：对刻意设 actionMaximum:1 防误触的规则放宽 = 误触风险上升——**必须先真机取证「无效点击率」证据再定门控**（如仅 action_no_effect 判定 ≥3 轮才复位、复位仅一次）；R2：旧用户升级 additive-only（新订阅行追加，removedSeeds 语义不动）；H5 表单校验走 SubscriptionInputParser 既有链（选择器编译失败即拒收） |
| 自动化测试 | R1：jvmTest 新增「actionMaximum:1 无效点击 → 复位 → 补点成功」+「复位不无限（每 (规则,Activity) 一次）」+「actionMaximum:2 不触发复位」；matchingRegression 全量；R2：subscription 域批跑 + H5 桩桥 E2E（URL 校验/名称冲突/超上限拒绝） |
| 真机测试 | R1：开屏广告无效点击场景（≥3 ROM 矩阵——大麦/微信小程序历史病灶 App 各 1 台）；R2：真实远端订阅 URL 添加 → 刷新 → 规则生效 |
| 回滚方案 | R1：补点复位门控独立常量开关（kv 键，默认关）——单键回滚；R2：桥方法纯新增，回滚 = H5 入口隐藏（不删数据行，用户已添加订阅不动） |
| 完成标准 | R1：真机取证报告（无效点击率证据）+ 用户批准 + 新用例全绿 + 上游语义对照记录（Reset transition 使用依据）；R2：E2E 全绿 + 旧用户升级链测试（12 项兼容矩阵）+ 用户对上限口径的裁决记录 |

### E2（P1）：误触止损 + 快照证据链

> **进度（阶段十九回写）**：E2 三项 R3（阶段十六）、R5（阶段十八）、R4（阶段十九）均已实施。R5 详情见 `docs/reports/STAGE18-R5-SNAPSHOT-SHARING-REPORT.md`；R4 详情见 `docs/reports/STAGE19-R4-SNAPSHOT-INSPECTOR-REPORT.md`（含 Debug APK 交付与真机清单）。

| 项 | 内容 |
|---|---|
| 目标 | 全局组精确排除应用；快照属性检查器；快照图片分享 |
| 模块/文件 | R3：`WebUiBridge.kt` + `app.js`（全局组卡「排除应用」入口）+ `SubscriptionConfigStore`/`ExcludeData` 消费（零改动复用）；R4：`app.js`（检查器面板）+ `snapshotNodesAsync`（复用）；R5：`WebUiBridge.kt`（snapshotShareAsync）+ FileProvider（MainActivity 已有 authority） |
| 依赖 | R3 无；R4/R5 无 |
| 预计修改范围 | 各 150-250 行 |
| 兼容性风险 | R3：排除数据走既有 config 表（additive）；R5：FileProvider authority 复用（字体链已在用——共享声明，无新增 provider） |
| 自动化测试 | R3：排除链 jvmTest（引擎侧既有测试扩 H5 入口断言）+ E2E；R4/R5：桩桥 E2E |
| 真机测试 | R5 分享链（ROM 分享面板行为）；R3 真机验证排除生效（全局组在该应用不再触发） |
| 回滚方案 | 三项均为纯新增入口，回滚 = 入口隐藏 |
| 完成标准 | 白名单与排除语义区分文案经用户确认；分享链真机通过；检查器属性全列与 `snapshotNodesAsync` 数据一致断言 |

### E3（P1 治理项 → 单独成段）：Compose 死代码树处置

| 项 | 内容 |
|---|---|
| 目标 | 上游 Compose UI 全树（~100 文件）从「隐性死代码」转为「显性登记资产」，不删不删减功能面 |
| 方案 | **保留 + 登记**（建议默认）：module-mapping.md 已分类（A/B）；新增 `docs/GKD-COMPAT.md` 附「不可达 Compose 树清单」段（本路线图 §C 为准绳）；编译链不动（R8/proguard 既有 keep 规则不变）。**禁止**：直接删除（对照价值 + 上游同步 diff 基准 + potential 突发启用成本 > 维护成本——本阶段判断，删除需用户明令） |
| 依赖 | 无 |
| 兼容性风险 | 零（纯文档登记） |
| 完成标准 | 清单入档 + 下一轮上游同步 diff 时以该清单核对零漂移 |

### E4（P2）：备份导入导出 + 深诊断入口

| 项 | 内容 |
|---|---|
| 目标 | 换机迁移（设置+订阅配置 zip）；触发记录页诊断导出 |
| 模块/文件 | R6：`WebUiBridge.kt`（backupExport/ImportAsync）+ `app.js`（我的页入口）+ `MainActivity` 恢复 `OpenFileActivity` 消费链（对齐上游 `AndroidMainState.handleIntent` 语义）+ `backup/BackupManager.kt`（A 类复用）；M4：`app.js`（诊断导出按钮）+ `matching/diagnostics` 数据消费（复用） |
| 依赖 | 无（M4 依赖 R4 完成后的快照页 UI 惯例） |
| 预计修改范围 | R6 约 300-400 行；M4 约 100 行 |
| 兼容性风险 | R6：导入走确认弹窗 + 校验（上游同款 confirm 链）；备份 zip 版本字段兼容（BackupManager 既有 reader） |
| 自动化测试 | R6：BackupManager jvmTest（导出→导入往返）；M4：E2E |
| 真机测试 | R6：真实换机流（导出→ADB 拉取→导入）；M4：诊断文件可读性 |
| 回滚方案 | 纯新增入口 |
| 完成标准 | 往返测试全绿 + 导入冲突（同名订阅）按上游语义处理并断言 |

### E5（P3 / BLOCKED 待解）：智慧岛坐标兜底 + 深链路由

| 项 | 内容 |
|---|---|
| 前置 | N6：真机取证 + 用户裁决（§B3-N6 六条约束为验收红线）；深链：与 R2 远端订阅生态配套评估 |
| 完成标准 | 前置解冻后按 §E1 同模板细化 |

---

## F. 长期上游同步机制

> 基础：既有机制（`upstream-change-history.md` + `UPSTREAM-METADATA.md` §五）已覆盖大部分；本节把「GKD 后续更新持续跟进」固化为六件套：

1. **上游版本跟踪**：每维护会话执行一次 SHA 检查（≥每月一次；CLAUDE.md §七禁止定时任务——**仅会话内手动**）：`GET /repos/gkd-kit/gkd/commits/main` 对照 `301e7e0a`。本阶段（2026-12-19）已执行并记录于本文件 §A。
2. **变更检测与差异报告**：SHA 变化 → 浅克隆新版 → `diff -r 旧快照 新克隆` → `reports/upstream-diff-<日期>.md`（每文件变更摘要）。
3. **核心模块 diff 定序**（判据序）：matching 引擎修复 > 订阅解析兼容 > selector > 其他（selector 变更对规则兼容性影响最烈——即使量小也优先评审）。
4. **API/规则格式兼容检查**：涉 `gkd-selector`/`RawSubscriptionParser`/schema 的变更 → 先跑 gkd-selector jvmTest + subscription 批 + `AppDbMigrationTest`，再评估引入；规则格式兼容以 `SubscriptionInputParser` 逐字节对齐为验收线。
5. **回归与回滚**：引入前 `matchingRegression`（涉时序/调度）+ 全量分批 jvmTest；引入后「本地/远端树等价」为唯一准绳（§五十.3）；快照更新（全量替换 + SHA256SUMS 重生成 + UPSTREAM-METADATA §一/二回写）+ `upstream-change-history.md` 追加条目 + `module-mapping.md` 重跑各域 diff 更新分类。**回滚能力**：快照为整体替换（旧版可从 git 历史恢复）；源码引入按普通提交回滚（无 force push——CLAUDE.md §七）。
6. **迁移记录**：每完成本路线图一项 → 回写 §C 矩阵状态 + `git log` 留提交 + 真机验证证据入 `docs/release-evidence-*`。

---

## G. 阶段二十 · GKD 核心引擎专项审计（2026-12-20）

> 用户指令（2026-12-20）：以「订阅规则已经开启，但实际广告没有被识别、匹配和跳过」为最高优先级专项——七段运行链逐段审计 + GKD 能力差距矩阵 + 证据检索 + 修复 + 正式签名 2.1.48 APK 本地真机交付。
> 证据链：`docs/reports/stage20/`（FEEDBACK-LOG-INDEX.jsonl 1023 条 · FEEDBACK-LOG-REVIEW.md · CORE-ISSUE-CLUSTERING.md · GKD-CORE-PARITY-MATRIX.md · STAGE20-CORE-ENGINE-REPAIR-REPORT.md · APK-SIZE-ANALYSIS.md）。

**结论**：
1. **引擎本体与 GKD 上游 @301e7e0a 同源**（35 项能力矩阵全 COMPLETE，用户点名六个上游修复全部在场）——七段运行链（订阅加载→解析→注册→匹配→调度→动作→状态）逐段代码审计 + 端到端测试实证无断点。
2. 「规则不生效」的实测根因分布：①作者默认关（已停用组信号 1,263/7 天·80 台）②规则内容缺口（not_matched 4,959/7 天）③**单订阅解析失败静默（本阶段实证缺口，FIX-1a/b/c 已根治：引擎日志 + H5 首页 ⚠️ + 恢复播报）**。
3. 附带修复：签名铁闸 `--tests` 过滤值泄漏误触发（FIX-2，jvmTest --tests 含 bundle/release 子串类名被误判 release-producing）。
4. 正式签名 2.1.48 APK（98000，官方证书）本地交付（不发版——update/latest.json 维持 2.1.47）。

## 附：本阶段审查的可复验命令

```bash
# 上游基线（每次会话）
curl -s https://api.github.com/repos/gkd-kit/gkd/commits/main | grep -m1 '"sha"'
# 快照完整性
(cd .agents/skills/skip-ad-project/references/gkd-snapshot && sha256sum -c SHA256SUMS.txt | grep -cv ': OK$')  # 期望 0
# 域级 diff（示例：priv 应恒零输出）
diff -rq .agents/skills/skip-ad-project/references/gkd-snapshot/gkd-app/src/androidMain/kotlin/li/gkd/app/priv \
        skip-ad-v8/gkd-app/src/androidMain/kotlin/li/gkd/app/priv
# Compose 树可达性（期望零引用者输出为死代码证据）
grep -rln 'GkAppNavigation' skip-ad-v8/gkd-app/src/androidMain/ --include='*.kt' | grep -v navigation/  # 仅 AppRoot（其自身零引用者）
# 桥方法面
grep -A1 '@JavascriptInterface' skip-ad-v8/gkd-app/src/androidMain/kotlin/li/gkd/app/ui/webui/WebUiBridge.kt | grep -oE 'fun [a-zA-Z]+'
```

> 本路线图不授权任何代码修改——每个 R 项进入实施前仍须按 CLAUDE.md §六/五件套审批 + §五十四.3 上游对照纪律执行。
