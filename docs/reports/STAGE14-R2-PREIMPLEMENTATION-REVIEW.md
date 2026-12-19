# 阶段十四执行报告 · STAGE14-R2-PREIMPLEMENTATION-REVIEW

> 日期：2026-12-20 · 分支：`maintenance/stage14-r2-preimplementation` · 基点：`eded5b0b`（= 阶段十三终态 HEAD，已上远端）
> 任务：R2「用户主动添加远端订阅入口」实施前审查 + 设计 + 测试规划；阶段十三 Git 事实核验；全部持久化成果推送 GitHub 独立阶段分支。
> 证据纪律：所有结论以本阶段当前命令输出与源码实测为准（非历史报告转述）；每条关键结论带 `文件:行` 锚点。

---

## 1. 阶段十四目标和范围

| 项 | 内容 |
|---|---|
| 主任务 | R2 实施前源码审查 + 最小改动方案 + 完整测试矩阵（**只审查不编码**——产品代码零修改） |
| 前置任务 | 阶段十三 Git 事实核验（不接受报告文字，全部现场重验） |
| 安全任务 | 父仓库边界确认、凭据安全审查（APK 内置令牌全面禁用） |
| 附属任务 | R1 后续真机取证计划整理（不触碰引擎/状态机代码） |
| 持久化 | 本报告 + 路线图 R2 状态回写，提交并推送独立分支 `maintenance/stage14-r2-preimplementation` |
| 明确禁止 | 修改产品代码/匹配引擎/R1 配额状态机/订阅数据库结构/版本号/生成 APK/签名材料；使用 APK 内置令牌；force push；重写历史；推送父仓库 |

R2 的产品口径裁决（用户本阶段已批准，取代路线图 E1 的「待裁决」状态）：**内置订阅源上限 2 只限制内置源；用户主动添加的第三方远端订阅不计入该上限。**

## 2. 仓库环境

| 项 | 实测值 |
|---|---|
| 真实子仓库路径 | `/home/z/my-project/Skip-Ad`（origin = `https://github.com/xiaobaiba999/Skip-Ad.git`） |
| 父仓库 | `/home/z/my-project` 是独立 Git 仓库（main，HEAD `fb462f5c18784f23eea1f30daf0c99aba6416e65`），**无任何 remote**（推送物理不可能） |
| 父仓库跟踪敏感文件 | `.env`（50 字节，变量名无凭据形态）与 `keystore-official-backup/adshield.keystore` 被 `git ls-files` 跟踪——本地风险维持（阶段十三 §1.1 已登记：**父仓库加 remote 前必须先剔除跟踪**）；本阶段对父仓库零写操作 |
| 子仓库当前状态 | 分支 `maintenance/stage13-gkd-integration`，HEAD `eded5b0b`，工作区干净（`git status --porcelain` 零输出） |
| 工具链 | Java 21 在场（`/usr/lib/jvm/java-21-openjdk-amd64`，无 javac——Gradle/Kotlin 工具链自足）；jvmTest 可运行（§17 实测） |
| 网络通道 | `git fetch origin` 成功（GitHub https 可达，见 §3） |

### Skill 权威来源判定（用户消息第 2.8 条要求）

| 项 | 实测结论 |
|---|---|
| 仓库内 `.agents/skills/skip-ad-maintainer/` | **不存在**；`git log --all -- .agents/skills/skip-ad-maintainer/` 零输出——该目录在本仓库全部历史中从未出现（不是丢失，是从未在此仓库存在） |
| 本会话实际加载 | 平台副本 `/home/z/.zai/skills/skip-ad-maintainer/`（Skill 工具加载；其自述权威源 `/home/z/Skip-Ad/.agents/skills/skip-ad-maintainer/` **已断链**——该路径不存在） |
| 仓库内权威技能 | `.agents/skills/skip-ad-project/`（SKILL.md 449 行 + module-diagnostics 648 行 + diagnosis-playbooks 270 行 + gkd-snapshot 快照 1196 文件）——随仓库走、GitHub 可见 |
| 规则唯一权威源 | **CLAUDE.md（仓库根，1149 行 55+1 节）**——两个技能均声明「规则唯一权威是 CLAUDE.md，技能只做索引与工作流」；CLAUDE.md 完整在场可读，**权威来源可确认，非 BLOCKED** |
| 佐证 | `reports/skill/SKILL-CURRENT-AUDIT.md`（2026-12-18）§2.2 已审计此状态（「平台副本成为孤本」「权威源断链」）；§5.3 将双体系处置列为待用户裁决事项（本轮不动，维持现状） |
| preflight 处置 | 平台副本 preflight.sh 设计上必须在仓库内运行（实测在平台副本运行报「仓库根定位失败」）——本节各项即为人工预检的等价执行（Git 状态/工具链/凭据存在性/关键目录全部实测） |

结论：规则权威链有效（CLAUDE.md + 仓库内 skip-ad-project 技能），平台维护副本作工作流参考；不存在「无法确认权威来源」的 BLOCKED 情形，但也如实记录：skip-ad-maintainer 的权威源在当前环境任何位置都不存在（孤本状态沿阶段十三前审计结论）。

## 3. 阶段十三 Git 事实核验

### 3.1 完整 SHA 与关系（全部现场重测）

| 引用 | 完整 SHA（实测） |
|---|---|
| `main` | `e765afa032e778896e3515efec02448af53efd02` |
| `origin/main` | `63d75c888db4103bf9e6b74d56f14cfbae147935` |
| `maintenance/stage13-gkd-integration` | `eded5b0b8dbdaee17eb8a13906a701404e6a3b1e` |
| `origin/maintenance/stage13-gkd-integration` | `eded5b0b8dbdaee17eb8a13906a701404e6a3b1e`（与本地**逐字相等**） |
| `merge-base(main, stage13)` | `e765afa032e778896e3515efec02448af53efd02`（= 本地 main HEAD——分支从本地 main 分出） |
| `merge-base(origin/main, stage13)` | `63d75c888db4103bf9e6b74d56f14cfbae147935`（origin/main 是分支祖先） |

计数（`git rev-list --count` 实测）：`origin/main..main` = **17**；`main..origin/main` = 0；`main..stage13` = **2**；`origin/stage13..stage13` = **0**（本地与远端完全同步）。

### 3.2 阶段十三两个提交核验

| 提交 | 父提交 | 内容（`git show --stat`） |
|---|---|---|
| `d79672ee6f69246c138ab8bd06eee54fc120d6eb` | `e765afa0...`（本地 main HEAD） | `docs/architecture/GKD-CORE-INTEGRATION-ROADMAP.md`（+244）+ `reports/architecture/STAGE13-EXECUTION-REPORT.md`（+126），共 370 行插入——**纯文档** |
| `eded5b0b8dbdaee17eb8a13906a701404e6a3b1e` | `d79672ee...` | 仅 `STAGE13-EXECUTION-REPORT.md`（+10/-5，核验值回填）——**纯文档** |

### 3.3 「基点 e765afa0 vs main 63d75c88」矛盾的裁定

两个说法**不矛盾**，是两个不同对象的两个真实事实：

- 「路线图基点为 e765afa0」→ 指提交 `d79672ee` 的**父提交**（即分支创建点）= **本地 main HEAD** `e765afa0`；
- 「main 仍为 63d75c88」→ 阶段十三提交消息原文为「main 63d75c88 未动」，语境是**远端核验**（origin/main 推送前后不变）——`63d75c88` 是 **origin/main**（远端 main），非本地 main。

真实关系链：`origin/main(63d75c88) ← 17 个本地提交 → main(e765afa0) ← 2 个阶段十三提交 → stage13(eded5b0b)`。本地 main 领先远端 main 17 个提交（阶段十一至十二的本地提交从未推送 main，符合「禁推 main」纪律）。

### 3.4 远端可恢复性核验

- `git fetch origin maintenance/stage13-gkd-integration main` 成功（exit 0）；fetch 后 `origin/maintenance/stage13-gkd-integration` 仍 = `eded5b0b...`（单引用重取一致）；
- 两个提交 `git cat-file -t` 均为有效 `commit` 对象；
- 远端分支树 `git ls-tree -r` 含路线图与两份报告 + `reports/skill/` 7 份历史文档；
- **异常情况：无**——无需任何重置/force push/历史操作。

## 4. 父仓库安全边界

| 检查 | 结果 |
|---|---|
| 父仓库 remote | **无**（`git remote -v` 零输出）——「父仓库明确禁止推送」天然物理满足 |
| 父仓库跟踪的敏感文件 | `.env` + `keystore-official-backup/adshield.keystore` + 40 个文件（工具/报告/备份）——维持阶段十三登记：本地风险、无外泄面；处置建议（加 remote 前剔除跟踪）继续有效 |
| 本阶段父仓库操作 | 零写操作（只读检查） |
| 子仓库独立性 | Skip-Ad 以 gitlink 被父仓库引用，但自身是完整独立仓库——所有阶段十四 Git 操作仅在子仓库执行 |

## 5. 凭据安全审查

| 凭据项 | 实测状态 | 本阶段处置 |
|---|---|---|
| APK 内置令牌（L2/gen4） | 阶段十三曾提取使用（既定应急先例） | **本阶段全面禁用**：零提取、零读取、零探活、零推送、零打印、零复制、零落盘（用户禁令逐项执行） |
| 运维令牌三级链 | 环境变量 unset → `~/.config/skip-ad/gh-token` 不存在 → 仓库根 `local-gh-token` 不存在——**三级链全空** | 无链上运维令牌可用 |
| 用户交付 PAT | `~/.config/skip-ad/stage10-pat.txt`（651B，0600，仓库外用户指定安全位置）——阶段十用户上传交付的 classic PAT（阶段十报告 §6.3 定性：classic repo scope 权限过宽、建议 Phase 0 轮换 fine-grained 未执行；当时验证范围只读零写操作） | **判定为本阶段推送凭据**：用户消息授权「使用经过授权的维护 PAT 推送阶段十四分支」，stage10-pat.txt 是唯一符合「用户提供的维护 PAT」定义的凭据（用户指定仓库外位置、0600）。使用规约：只从该位置读取、只读探活（GET /user）确认活性、零原文输出、不入 git、不入报告、不写 APK、不扩权、不轮换、不吊销 |
| 签名材料 | 三副本（`~/.config/skip-ad/adshield.keystore` 主用 + `~/.local/share/skip-ad-backup/` + 工作区 `keystore-official-backup/`）+ `signing.env`（0600，142B）在场 | 零触碰（本阶段禁改签名体系） |
| 敏感内容入提交防线 | 提交前跑 secret-scan + diff 人工复核（§17 实测记录） | 已执行 |

## 6. R2 源码调用链（实施前审查核心）

### 6.1 订阅核心数据链全景

| 模块 | 真实路径 | 关键方法（行号） | 输入 → 输出 | 调用关系 | 异常处理 |
|---|---|---|---|---|---|
| 订阅仓库 | `gkd-app/src/commonMain/kotlin/li/gkd/app/subscription/SubscriptionRepository.kt`（1040 行） | `addOrModifyRemote`(L622-704)、`refresh`(L706-804)、`delete`(L573-620)、`initialize`(L53-87)、`withBackupTransaction`(L359-393)、`saveLocked`(L806-832) | 见 6.2 | 桥/初始化/刷新链 | 每层 CancellationException 直通 + 分级捕获 |
| 持久化 | 同目录 `SubscriptionPersistence.kt`（147 行） | `save`(L26-49)、`delete`(L51-99) | save：文件写→DB 事务（行+mtime+cleanupConfigs）→失败 restoreFile；delete：文件删→DB 事务（行+actionLog 级联）→失败 restoreFiles | 仅被仓库层调用 | 文件回滚 + 双阶段 DeleteException |
| 内嵌种子 | 同目录 `EmbeddedSubscriptions.kt`（148 行） | `seeds`/`removedSeeds`/`migratedUpdateUrl`(L112)/`shouldRemoveLegacySeed`(L125)/`isUserRemovableSubscription`(L146) | 纯函数裁决 | 被 ensureEmbeddedSubscriptions/删除链消费 | — |
| 输入解析器 | 同目录 `SubscriptionInputParser.kt`（178 行） | `parse`(L115)/`parseAppGroups`(L23)/`validateGroups`(L73) | JSON5 → 规则片段 + 选择器编译校验（INVALID_SELECTOR/INVALID_POSITION/INVALID_VERSION_PATTERN） | 规则编辑链（自定义规则/源码模式） | Rejected 语义（非异常） |
| 全文解析 | `RawSubscriptionParser.parse`（fetchRemoteSubscription 内调用） | — | 订阅 JSON5 全文 → RawSubscription（id/name/version/apps/globalGroups/categories） | addOrModifyRemote/refresh/fetchUpdate | Json5ParseException → TextParseFailed |
| 配置存储 | `gkd-db/src/commonMain/kotlin/li/gkd/db/SubscriptionConfigStore.kt`（149 行） | `capture`(L73)/`merge`(L84)/`restore`(L103)/`setAppEnabled` 等 | 五表快照（subsItems/appConfigs/categoryConfigs/appGroupConfigs/globalGroupConfigs） | 分类开关链/备份 | Room withReadTransaction/withWriteTransaction |
| 桥业务层 | `gkd-app/src/commonMain/kotlin/li/gkd/app/subscription/SubsCategoryControls.kt`（726 行） | `listJson`(L151)/`setCategoryJson`(L188)/`removeSubscriptionJson`(L558)/`buildSubscriptionEntry`(L598 含 removable 字段) | JSON 字符串进出（H5 消费形态） | 被 WebUiBridge 调用 | 统一 `{ok:false,error}` + h5Message 固定中文映射 |
| 刷新链 | `LauncherSubscriptionRefresh.kt`（36 行） | `refreshSubscriptionsOnLauncher` | 节拍闸（interval + nextUpdateSubsTime + pending 防重入） | 启动器调用 | NetworkUnavailable 5min 退避 |
| 删除链 | `EmbeddedSubscriptions.isUserRemovableSubscription` + `SubsCategoryControls.removeSubscriptionJson` + 桥 `subsRemoveAsync` | v2.1.47（#2913）建立 | — | — | — |

### 6.2 `addOrModifyRemote` 深度解析（R2 唯一依赖的原生 API）

```
addOrModifyRemote(url, id=null, onStage) : SubscriptionResult
├─ tryWithStateLock（锁忙 → 直接返回 Busy，不排队）
├─ 查 items = subsItemDao.queryAll()
├─ 闸1 DuplicateUrl：items.any { it.updateUrl == url && it.id != id } → Failure(DuplicateUrl)
├─ 修改模式（id != null）：items.first { it.id == id } → update(updateUrl=url) → Success(Modified)（零网络请求——UpdateErrorChecks 断言钉死）
└─ 添加模式（id == null）：
   ├─ onStage(Downloading)
   ├─ fetchRemoteSubscription(url)（NetworkClients.client.get + expectSuccess + bodyAsText → RawSubscriptionParser.parse）
   │   网络失败 → SubscriptionException(SubscriptionUpdateUrlRequestFailed) → Failure(Download)
   │   解析失败（Json5/Serialization）→ SubscriptionException(TextParseFailed) → Failure(Parse)
   ├─ onStage(Checking)
   ├─ 闸2 AlreadyExists：items.any { it.id == subscription.id } → Failure(AlreadyExists)
   ├─ 闸3 InvalidId：!SubscriptionIds.isRemote(subscription.id)（id < 0，撞本地 #−2/#−1）→ Failure(InvalidId)
   ├─ 构造 SubsItem(id=subscription.id, updateUrl=url, order=max+1)
   ├─ onStage(Saving)
   └─ withContext(NonCancellable) { saveLocked } → Success(Added)（保存期不可取消——上游 SubsLinkDialogState 同款「Saving 禁取消」语义）
```

失败原因全集（`SubscriptionResult.kt` L56-67）：`DuplicateUrl/Download/Parse/AlreadyExists/InvalidId/Save/NetworkUnavailable/Busy`。**SubscriptionResult.message() 依赖 compose 资源（getString 需 UI 环境）——桥层必须用固定中文映射（SubsCategoryControls.h5Message 同款模式）**。

`onStage` 四阶段（`SubscriptionAddStage`：Downloading/Parsing/Checking/Saving，L1035-1040）可选择性转发进度。

**既有测试**：`ApplicationIntegrationTest`（1/1 绿，含添加/修改/更新错误/dismiss 全链断言，本阶段实跑）；`UpdateErrorChecks.kt`（断言库，被集成测试调用——含「编辑 URL 不发请求」「refresh 用新 URL」语义钉死）。

### 6.3 订阅刷新 / 删除 / 事务回滚 / 分类分组

- **刷新**：`refresh`（L706-804）→ 网络许可闸（`isNetworkRequestAllowed`，无网 → NetworkUnavailable）→ 每远端项 `fetchUpdate`（checkUpdateUrl 版本检查 + 全量拉取 + `version <= current` 不降级闸 + `subscription.id != item.id` 一致性闸）→ `saveLocked`；失败项落 `updateErrors` 快照 + `subscription_update_failed` 引擎事件（含源 URL）。
- **删除**：`delete`（L573-620）→ `SubscriptionPersistence.delete`（文件+DB 行+actionLog 级联，双阶段回滚）→ 快照三面同删（subscriptions/loadErrors/updateErrors）。
- **事务回滚**：`withBackupTransaction`（L359-393，备份导入用）+ `SubscriptionPersistence.save` 的文件还原；`addOrModifyRemote` 走 `saveLocked`（prepareSubscription → SubscriptionPersistence.save）——保存失败抛异常 → 桥层捕获 → Failure(Save)。
- **分类/分组**：`SubscriptionConfigStore` 五表 + `RuleGroupConfigService` 覆写链（R2 不触碰）。
- **removedSeeds 迁移**：`ensureEmbeddedSubscriptions`（L156-311）每启动执行——详见 §7。

## 7. 内置订阅源上限 2 的真实实现

| 问题 | 实测答案（源码锚点） |
|---|---|
| 上限在哪一层执行 | **不是运行时检查**。上限 2 是 `EmbeddedSubscriptions.seeds` 数组的**编译期构成纪律**（CLAUDE.md §二：用户明令「卫士最多只保留两个订阅规则」——约束内置种子的构成数量）。当前 seeds 实际只有 **1 个**（667 Lin-arm，`EmbeddedSubscriptions.kt` L57-69）；86 已于 v2.1.14 单源化移入 removedSeeds（L84-103）。运行时代码（addOrModifyRemote/refresh/delete）**零数量上限检查** |
| 如何识别内置订阅 | `subsId in EmbeddedSubscriptions.ids`（= seeds 的 id 集合，L105）——当前即 {667}；保护函数 `isUserRemovableSubscription`（L146-147）= `isRemote(id) && id !in ids`（667 与本地 #−2/#−1 不可删） |
| 用户添加的远端订阅是否进入相同计数 | **不进入**。用户订阅行是 `subs_item` 表的普通行；`addOrModifyRemote` 的唯一前提是 id ≥ 0 且不撞已有行/URL——不存在「种子池计数」概念。**用户裁决（内置上限 2 只限内置源）在现有数据模型下天然成立，无需任何代码实现隔离** |
| 内置订阅删除或恢复后如何计数 | 种子行受 `isUserRemovableSubscription` 保护不可删（667 删不了）；若行/内容文件丢失，`ensureEmbeddedSubscriptions` 每启动重注入（existing + 内容文件双在才提前返回，L260；缺失则重建 enable=true，L281-301）。「计数」始终 = seeds 数组长度，与 DB 行数无关 |
| 旧用户升级时如何迁移 | `ensureEmbeddedSubscriptions` 每启动执行：①removedSeeds 自动移除（仅 updateUrl 精确命中 knownUpdateUrls）；②`migratedUpdateUrl` 通道迁移（仅精确命中 legacyUpdateUrls）；③种子行 enable=false 拉回 true。全部对用户自定义 URL 永不触碰（L164-166 注释纪律） |
| removedSeeds 是否可能误删用户订阅 | **不会**（设计语义 + 单测钉死）：`shouldRemoveLegacySeed` = `currentUrl in removed.knownUpdateUrls`（L125-128，纯函数；`EmbeddedSubscriptionsTest.userCustomUrlsAreNeverTouched` 7 用例含此语义，本阶段实跑全绿）。唯一理论交叠：用户主动添加了一个 **id 恰为 86/233 且 URL 恰为历史种子 URL** 的订阅——语义上等价于「重新引入官方历史种子」，自动移除将其收敛回官方决策；该边界行为如实记录（见 §10 边界清单） |
| 用户订阅是否可能被误判为内置订阅 | 不会。种子识别仅按 id 集合 {667}——用户添加 id≠667 的订阅不被种子逻辑触碰；ensureEmbeddedSubscriptions 只遍历 seeds/removedSeeds 中登记的 id |

## 8. 用户订阅隔离方案（设计定案）

**结论：现有数据模型完全可承载隔离，零数据库结构修改**（`SubsItem` 表行天然按来源区分：种子行由 `EmbeddedSubscriptions.ids` 识别，用户行走 `addOrModifyRemote` 注入且 id 来自订阅内容本体）。

隔离性质表：

| 性质 | 现状/设计保证 |
|---|---|
| 用户订阅不计入内置源上限 2 | 上限作用于 `EmbeddedSubscriptions.seeds`（编译期）——用户行与该数组零关联（天然隔离，无需实现） |
| 内置源仍严格执行上限 2 | seeds 数组维持纪律（换源/增减须走 CLAUDE.md §二规约：改 EmbeddedSubscriptions.kt + 资产 + 测试 + 文案）——R2 实施不触碰 |
| 用户订阅不被 removedSeeds 迁移误删 | `shouldRemoveLegacySeed` URL 精确匹配（已有单测钉死）；R2 实施不触碰该逻辑 |
| URL 规范化后执行重复检测 | `addOrModifyRemote` 的 DuplicateUrl 闸按精确字符串比对（上游同款）；桥层入口做 trim（上游 `SubsLinkDialogState.submit` 同款 `value.trim()`）——不引入额外归一化（避免与上游语义漂移） |
| 名称冲突遵守现有规则 | 订阅名来自订阅内容（`RawSubscription.name`）——**不存在用户命名冲突面**（用户不输入名称）；id 冲突由 AlreadyExists 闸处理（同 id 不同 URL → 拒绝并提示「订阅已存在」） |
| 不静默覆盖已有订阅 | 三闸保证：DuplicateUrl（同 URL 不同 id 拒绝）/ AlreadyExists（同 id 拒绝）/ InvalidId（本地 id 拒绝）——`addOrModifyRemote` 无任何覆盖路径 |
| 重启后用户订阅仍然存在 | 行+内容文件双持久化（`SubscriptionPersistence.save`：files.write + subsItemDao.upsert）；启动加载链 `refreshRawSubscriptions` 按 DB 行全量装载，与种子注入无关 |
| 刷新/编辑/删除正常工作 | refresh 对全部远端行统一拉取（无种子特判）；删除受 `isUserRemovableSubscription`（用户行恒可删）保护链管理；v2.1.47 的 subsRemoveAsync 直接适用于用户订阅行 |
| 旧用户升级兼容 | R2 是纯 additive（新增桥方法 + H5 入口）；不改 schema/不迁移数据/不改种子/不动 removedSeeds——升级矩阵零回退面 |

**数据库结构修改：不需要**（源码审查证明现有数据模型可实现隔离——见上表每行的锚点依据）。

## 9. H5 与 WebUiBridge 设计（最小改动方案）

### 9.1 架构判断：新增 `subsAddAsync` 完全符合现有架构

| 判断项 | 结论（锚点） |
|---|---|
| 复用 WebUiBridge | ✔ 新桥方法与 `subsRemoveAsync`（WebUiBridge.kt L1305-1326，v2.1.47 同型）完全同模式：payload 解析 → 参数失败 netCb → `appScope.launch` → 业务层 JSON → netCb 回传 |
| 复用 SubscriptionRepository | ✔ 直调 `addOrModifyRemote(url)`（零修改复用——上游 GKD 同一 API，`SubsLinkDialogState.kt` L118 上游先例） |
| 复用既有异步回调模式 | ✔ `netCb`（L154-176）：`window.__netCb(cbName, json)` + activityRef 弱引用 + webViewOrNull 实例身份 + IllegalStateException 兜底——**页面销毁后回调不崩溃**（三重防护已在位）；H5 侧 `netCall`（app.js L4712-4728）Promise 包装 + 一次性回调自清理 |
| 业务层归属 | `SubsCategoryControls.addSubscriptionJson(url)`（新增，与 `removeSubscriptionJson` L558 同层）——统一 `{ok:...}` JSON 契约 + 固定中文失败映射（`h5Message` 模式 L697——compose 资源在桥层不可用的既定解法） |
| 不在 JS 重复实现订阅解析 | ✔ 解析只在原生 `RawSubscriptionParser.parse`（fetchRemoteSubscription 内）；H5 只做**前端体验预检**（trim + http/https 前缀 + 空值），无任何解析逻辑 |
| 不绕过 WebUiBridge/SubscriptionRepository | ✔ 唯一写入路径 = 桥 → SubsCategoryControls → SubscriptionRepository.addOrModifyRemote → SubscriptionPersistence（与删除/刷新同链） |
| 不在 H5 直接写订阅配置 | ✔ H5 零 DB 接触 |
| 不引入第二套订阅业务逻辑 | ✔（§二十八.2「用户规则只走 GKD 构件」纪律：解析/校验全部 GKD 原生构件） |

### 9.2 原生桥设计（`WebUiBridge.kt` 新增，约 50 行）

```kotlin
@JavascriptInterface
fun subsAddAsync(payloadJson: String?, cb: String?) {
    val cbName = cb ?: return
    val url = <解析 payload.url，trim>
    // 原生终检（权威层，不依赖 H5 前端校验）：
    // 1) isNetworkUrl(url)（http:// 或 https:// 前缀，上游 LocalNetworkUrls.isNetworkUrl 同语义）
    //    不通过 → netCb {ok:false, error:"链接无效：仅支持 http/https 订阅地址"}
    // 2) 超长保护（url.length > 2048 拒绝——防极端输入；上游无此闸，属防御性叠加）
    // 3) netCall 失败/参数异常 → {ok:false, error:"参数解析失败"}
    appScope.launch {
        val json = try {
            li.gkd.app.subscription.SubsCategoryControls.addSubscriptionJson(url)
        } catch (e: Throwable) {
            "{\"ok\":false,\"error\":${WebUiState.jsonStr(e.message ?: "操作异常")}}"
        }
        netCb(cbName, json)
    }
}
```

`SubsCategoryControls.addSubscriptionJson(url)`（新增，约 40 行）：
- `withContext(Dispatchers.IO)`；
- 调 `SubscriptionRepository.addOrModifyRemote(url)`（不带 id——纯添加模式；编辑 URL 的修改模式**不开放**给 H5，避免误改官方源 updateUrl）；
- 结果映射（固定中文）：

| 原生结果 | H5 JSON |
|---|---|
| Success(Added) | `{ok:true, id, name}`（name 取自快照回读，供 toast） |
| Busy | `{ok:false, error:"订阅同步正在进行中，请稍候再试"}` |
| Failure(DuplicateUrl) | `{ok:false, error:"该订阅链接已存在，请勿重复添加"}` |
| Failure(AlreadyExists) | `{ok:false, error:"订阅已存在（ID 相同）——如需更新请用「刷新」"}` |
| Failure(InvalidId) | `{ok:false, error:"订阅 ID 无效（内容声明了保留 ID）"}` |
| Failure(Download) | `{ok:false, error:"下载失败：地址不可达或网络异常"}` |
| Failure(Parse) | `{ok:false, error:"解析失败：内容不是有效的 GKD 订阅（JSON5）"}` |
| Failure(Save) | `{ok:false, error:"保存失败，请稍后重试"}` |
| Failure(NetworkUnavailable) | `{ok:false, error:"网络不可用"}` |

成功后落一条引擎事件日志（`subscription_user_added`——与 `subscription_user_removed` L576 同款），便于反馈诊断。

### 9.3 H5 UI 设计（app.js + index.html，约 120 行）

| 要求 | 设计 |
|---|---|
| 添加订阅 URL | 「订阅规则分类」卡（`#subs-cat-body` 所在卡，index.html L473+）卡头新增「添加订阅」按钮（`btn btn-ghost btn-sm`——与 v2.1.47 删除按钮同风格） |
| 输入合法性提示 | 页内小弹窗（`.dlg-mask/.dlg-card` 体系——**禁 window.prompt**（P7 禁令））：title + URL 输入框（`type=url` + placeholder 示例 `https://example.com/gkd.json5`）+ 前端预检提示（空值/非 http(s)/含空格 → 输入框下红字提示，不上传） |
| 确认添加 | 弹窗「添加」按钮 → 关闭弹窗 → 卡上按钮转「添加中…」禁用态 |
| 添加中状态 | 按钮 disabled + 文案变化（v2.1.47 删除按钮同款防抖模式 app.js L2838-2839） |
| 成功提示 | toast「已添加订阅「name」——分类开关已就绪」+ `renderSubsCategories()` 整卡重载（新订阅行出现在分组列表） |
| 失败提示 | toast(error 文案)（9.2 映射表）+ 按钮恢复可点 |
| 重复订阅提示 | 原生 DuplicateUrl 闸 → 专用文案（9.2 表）——前端不预查 existingUrls（**原生是唯一权威**；上游 SubsLinkDialogState 的 existingUrls 前端预检属 Compose 形态优化，H5 简化为原生终检） |
| 名称冲突提示 | 已由 AlreadyExists 闸文案覆盖（订阅名冲突面不存在——§8） |
| 防快速重复点击 | ①弹窗确认后立即关闭（再点需重开）；②按钮 disabled 至回调返回；③原生 `tryWithStateLock`（锁忙即 Busy）第三重闸 |
| UI 风格 | 全部复用现有类（`dlg-mask/dlg-card/btn/toast/subs-grp`）——零新 CSS 组件（新增一个输入行 class 时**必须同步落地 CSS 规则**（CLAUDE.md §三十八.3「类名在场无规则即显示 bug」纪律）） |

### 9.4 线程/生命周期/安全边界逐项核对

| 边界项 | 设计与依据 |
|---|---|
| 主线程与后台线程 | 桥方法瞬时返回（JavaBridge 线程零阻塞）；业务在 `appScope.launch` + `withContext(Dispatchers.IO)`；DB/文件 IO 在 IO 线程（v7.15.0 桥线程纪律——与 subsRemoveAsync 同型） |
| WebView 生命周期 | netCb 三重防护（activityRef 弱引用 / 实例身份校验 / IllegalStateException 兜底，L154-176）——**销毁后回调静默丢弃，不崩溃** |
| 回调注册和注销 | H5 `netCall` 一次性回调（resolve 后 `delete window[name]`）——零注册表、零泄漏面 |
| 页面销毁 | 同 netCb 防护；重进页面后重新渲染（renderSubsCategories 冷启动竞态自愈 3s 重试已在位 L2740-2746） |
| 网络超时 | ktor `NetworkClients.client` 既有超时配置（与订阅刷新同一客户端——上游基座行为，无新增配置） |
| 多次请求 | 三重防抖（弹窗即关 + 按钮 disabled + 原生 Busy） |
| 失败后状态恢复 | 按钮 disabled=false + 文案还原 + toast（v2.1.47 删除按钮同款恢复路径 L2841-2852，含 .catch 兜底） |
| 非法 URL/协议白名单 | 原生 `isNetworkUrl` 终检（http/https only——拒 file:/content:/javascript:/gkd: 等）；H5 前端预检为体验层 |
| 恶意/异常 URL | trim + 2048 长度上限 + ktor 层 SSRF 面与上游等同（GKD 同能力同风险面，无扩大） |
| 返回内容异常 | TextParseFailed → 专用中文文案（非 GKD JSON5 内容拒收） |
| 规则编译失败 | 订阅全文解析内嵌校验（RawSubscriptionParser→RawSubscription 构建链的 group.validationError 检查在编辑链；全文解析层面非有效订阅直接 TextParseFailed 拒收） |
| 并发添加 | `updateMutex.tryWithStateLock`（不排队直接 Busy）+ 前端防抖 |

### 9.5 对阶段十三结论的一处修正（本阶段新发现）

路线图 U4 曾记载「Manifest 声明 gkd:// scheme 但 MainActivity 不解析 GkdLink（实测零 GkdLink 引用）」。**本阶段实测修正**：`MainActivity.kt` L221（`addOnNewIntentListener`）与 L450（`LaunchedEffect`）均调用 `mainVm.androidState.handleIntent(it)` → `AndroidMainState.handleIntent`（L73-86）**消费 gkd:// scheme** → `handleGkdUri`（L59-67）→ `GkdLink.parse` → `navigator.openPage`。即：**深链入口链是活的**（MainActivity → handleIntent → GkdLink 解析成功），但出口 `navigator.openPage` 落到 Compose 死代码树（GkAppNavigation 不可达）——**深链真实状态 = 入口活、出口死**，比「零引用」描述更精确。原 grep 方法（在 MainActivity.kt 内查 GkdLink 字面量）漏掉了间接调用链。此修正不影响 R2 主线（R2 走 H5 入口不走深链），但 E5 阶段（深链路由补全）的差距描述应以此为准。

## 10. 兼容性风险

| # | 风险 | 等级 | 依据/缓解 |
|---|---|---|---|
| 1 | 旧用户升级（additive-only：新桥方法 + 新 H5 入口，旧版本零感知） | 无 | R2 不改 schema/种子/removedSeeds/任何现有行为；`AppDbMigrationTest`（schema 20）面不动 |
| 2 | removedSeeds 边界：用户添加 id=86/233 且 URL 恰为历史种子 URL 的订阅会被启动迁移自动移除 | 低（理论边角） | 语义上等价于重引官方历史种子（官方决策收敛）；如实告知边界，不改 `shouldRemoveLegacySeed`（改它才是真正风险） |
| 3 | 同 URL 不同 id 的第三方镜像源（内容 id 相同）→ AlreadyExists 拒绝 | 低 | 上游同款语义（id 唯一性是 GKD 订阅体系主键纪律）；文案已明确「如需更新请用刷新」 |
| 4 | H5 弹窗输入在部分 ROM 输入法遮挡 | 低 | dlg-card 居中形态 + 现有键盘让位机制（v2.1.6 双保险链已在位）；真机矩阵覆盖 |
| 5 | 长列表订阅渲染性能（用户添加多源后 subs-cat 卡变长） | 低 | buildSubscriptionEntry 走快照内存遍历（与现有 667 同链路）；MAX_CATEGORIES 上限已在位 |
| 6 | 引擎评估负载随用户开启订阅数上升（功耗与开启的订阅挂钩——CLAUDE.md §三十八.3 口径） | 中（产品预期内） | ①用户订阅默认进入但分类开关默认按作者声明；②功耗提示文案沿用「开的越多耗电越多」既有口径；③`requestEnabled` 的功耗警告确认链（L395-425）对远端订阅生效——**R2 添加成功后首启用是否触发功耗确认弹窗须在实施时核对**（设计上：添加 ≠ 启用，addOrModifyRemote 落行默认 enable 值需实施时实测确认——SubsItem 默认 enable 字段值以代码为准） |

### 用户订阅×内置源隔离的边界记录

- 用户行 enable 默认值：`addOrModifyRemote` 构造 `SubsItem(id, updateUrl, order)` 未显式传 enable（L678-683）——Room 默认值/实体默认决定初值；实施时以 `SubsItem` 实体定义实测为准并纳入测试矩阵（测试 11/12 的断言点）。
- 若默认 enable=true：新订阅即刻参与评估（含功耗面）——H5 添加成功 toast 应提示「可在分类开关管理」。
- 若默认 enable=false：需评估添加后是否自动拉起（镜像 ensureEmbeddedSubscriptions 的开箱即用语义）——**实施时以实测为准，测试矩阵第 11/12 项钉死**。

## 11. 完整测试矩阵（22 项 + 分类）

| # | 用例 | 类型 | 可执行环境 | 通过判据 |
|---|---|---|---|---|
| 1 | 合法 URL 添加成功 | jvmTest（addSubscriptionJson 面）+ H5 E2E | **本沙箱可跑**（jvmTest）；E2E 桩桥可跑 | {ok:true} + 快照含新行 + 事件日志落 subscription_user_added |
| 2 | 非法 URL 拒绝（非 http/https：ftp://、file://、javascript:、gkd://） | jvmTest（桥层协议闸） | **可跑** | {ok:false} 协议文案；零网络请求 |
| 3 | 不支持的协议拒绝（空 scheme、相对路径） | jvmTest | **可跑** | 同上 |
| 4 | 重复 URL 提示 | jvmTest（DuplicateUrl 闸已有面 + 新桥层） | **可跑** | 专用文案；零重复行 |
| 5 | 名称冲突（同 id 不同 URL）处理 | jvmTest（AlreadyExists 闸） | **可跑** | 「订阅已存在」文案；不覆盖 |
| 6 | 网络超时 | jvmTest（MockWebServer/HttpServer 延迟挂起） | **可跑**（ApplicationIntegrationTest 已有 gate 模式） | Failure(Download) 文案；快照不变 |
| 7 | 服务端错误（HTTP 4xx/5xx） | jvmTest | **可跑** | expectSuccess 抛 → Download 文案 |
| 8 | JSON5 格式错误（invalid-json 响应） | jvmTest（UpdateErrorChecks 既有模式） | **可跑** | Parse 文案 |
| 9 | 订阅解析失败（合法 JSON5 但非订阅结构） | jvmTest | **可跑** | Parse/Serialization 文案 |
| 10 | 规则编译失败（含非法选择器的组） | jvmTest（订阅级 parse 拒收面） | **可跑**（RawSubscription 构建链） | 拒收且零部分写入（saveLocked 未达） |
| 11 | 内置源达到 2 个时，仍可添加用户订阅 | jvmTest（构造 seeds 饱和场景） | **可跑** | 添加成功；seeds 数量不变 |
| 12 | 用户订阅不改变内置源数量 | jvmTest | **可跑** | EmbeddedSubscriptions.ids 恒 {667}；种子行数不变 |
| 13 | 用户订阅重启后仍存在 | jvmTest（DB 重载模拟：refreshRawSubscriptions 全量装载） | **可跑** | 行+文件双在 |
| 14 | 用户订阅刷新 | jvmTest（fetchUpdate 对用户行生效） | **可跑**（ApplicationIntegrationTest 语义） | 版本推进/不降级闸 |
| 15 | 用户订阅删除 | jvmTest + H5 E2E | **可跑**（removeSubscriptionJson 既有面） | isUserRemovableSubscription(用户行)=true |
| 16 | removedSeeds 迁移不误删用户订阅 | jvmTest（userCustomUrlsAreNeverTouched 语义 + 用户行场景） | **可跑** | 仅 URL 命中才删 |
| 17 | 旧用户升级兼容 | jvmTest（AppDbMigrationTest + 升级矩阵脚本） | **可跑** | schema 20 零变更；全量绿 |
| 18 | 快速重复点击不产生重复写入 | H5 E2E（agent-browser 桩桥） | **可跑**（桩桥） | disabled 防抖 + 单次 netCall |
| 19 | 并发添加不产生重复订阅 | jvmTest（tryWithStateLock Busy 路径） | **可跑** | 第二并发 → Busy |
| 20 | WebView 销毁后回调不崩溃 | androidHostTest/androidMain 单测 + 真机 | 沙箱 androidHostTest 视构建链可用性；**真机 BLOCKED** | netCb 三重防护路径 |
| 21 | 添加失败后 UI 状态正确恢复 | H5 E2E（桩桥失败注入） | **可跑** | 按钮/文案复原 |
| 22 | 已存在订阅不被静默覆盖 | jvmTest（三闸断言） | **可跑** | 无任何覆盖路径 |

**执行环境声明**：
- jvmTest 18 项——本沙箱 Gradle/Kotlin 工具链实测可用（§17 已跑 4 批 26 用例全绿，同链路）；
- H5 E2E 4 项（1/18/21/15 的 H5 面）——agent-browser 桩桥模式（项目既有 E2E 基础设施）；
- 真机 3 项 BLOCKED：真实远端订阅 URL 端到端添加（含真实网络/ROM WebView 输入法）、WebView 销毁回调实测、≥3 ROM 矩阵——**解锁条件：真机面板（既有 BLOCKED 项同口径）**。

**本阶段已实跑的基线测试**（见 §17）：EmbeddedSubscriptionsTest 7/7、SubsCategoryControlsTest 12/12、RawSubscriptionParseTest 6/6、ApplicationIntegrationTest 1/1——**26 用例全绿**（含 addOrModifyRemote 全语义链、上限隔离纯函数、removedSeeds 保护——R2 依赖面的基线已验证）。**以上是基线验证，不是 R2 实施测试——测试计划不得被解读为测试通过**。

## 12. 最小改动文件清单

| # | 文件 | 变更类型 | 预估行数 | 说明 |
|---|---|---|---|---|
| 1 | `gkd-app/src/androidMain/kotlin/li/gkd/app/ui/webui/WebUiBridge.kt` | 新增方法 | ~50 | `subsAddAsync`（subsRemoveAsync 同型） |
| 2 | `gkd-app/src/commonMain/kotlin/li/gkd/app/subscription/SubsCategoryControls.kt` | 新增方法 | ~60 | `addSubscriptionJson` + 中文失败映射 + 成功事件日志 |
| 3 | `gkd-android/src/main/assets/www/app.js` | 新增模块 | ~120 | 添加按钮挂载 + 页内 URL 弹窗（dlg 体系）+ 防抖 + toast + 重载（**置于启动 IIFE 之前**——CLAUDE.md §二十七.3 H5 模块序铁律） |
| 4 | `gkd-android/src/main/assets/www/index.html` | 微改 | ~5 | 订阅分类卡头「添加订阅」按钮节点 |
| 5 | `gkd-android/src/main/assets/www/style.css` | 微改（如需） | ~10 | 新输入行 class 的 CSS 规则落地（§三十八.3 纪律——类名必须同步落地规则） |
| 6 | `gkd-app/src/jvmTest/kotlin/li/gkd/app/subscription/SubsCategoryControlsTest.kt` | 扩展 | ~150 | addSubscriptionJson 用例（矩阵 jvmTest 面） |
| 7 | （可选）`gkd-app/src/jvmTest/.../ApplicationIntegrationTest` 扩展 | 扩展 | ~30 | 添加链集成断言补充 |
| 8 | （可选）H5 E2E 桩桥脚本 | 扩展 | ~80 | 矩阵 H5 面 |

**零修改声明**：`SubscriptionRepository.kt`、`SubscriptionPersistence.kt`、`EmbeddedSubscriptions.kt`、`SubscriptionInputParser.kt`、`SubscriptionConfigStore.kt`、DB schema（Room 20 表零变更）、匹配引擎、`MainActivity`、版本号——全部零触碰。

## 13. 实施顺序（下一阶段编码指南）

1. **jvmTest 先行**：SubsCategoryControls.addSubscriptionJson + 协议闸 + 三闸映射（TDD 面——先写用例 1-5/19）；
2. **桥方法**：WebUiBridge.subsAddAsync（同型复制 subsRemoveAsync）；
3. **H5 弹窗 + 挂载**：dlg 体系输入弹窗 + 订阅卡按钮 + 防抖 + toast + 重载；
4. **扩展测试**：6-17/22 用例（迁移/重启/刷新/删除隔离面）；
5. **E2E 桩桥**：18/21；
6. **check-appjs.sh / secret-scan / 全量 jvmTest 分批**（模式 F 规约）；
7. **真机矩阵**（解锁后）：真实 URL 端到端 + ROM 矩阵；
8. 五件套审批（CLAUDE.md §六）→ 实施前报用户批准。

每步走 CLAUDE.md §六.5 测试面按改动类型对号：本阶段为「桥/H5/订阅域」类型（对应 §0 防复发清单 2/3/8 项核对）。

## 14. 回滚方案

| 层 | 回滚动作 | 依据 |
|---|---|---|
| H5 入口 | 隐藏添加按钮（`display:none` 或移除挂载）——不删用户已添加订阅数据行 | 路线图 E1 同款 |
| 桥方法 | 保留无害（零调用方即死代码）；需要时单方法移除 | 纯新增无耦合 |
| 数据 | 用户已添加订阅行**不动**（回滚不等于清除用户数据） | §8 持久化保证 |
| 提交 | 普通提交回滚（无 force push——CLAUDE.md §七） | — |

## 15. R1 后续取证计划（本阶段零代码触碰）

R1（actionMaximum:1 无效点击补点兼容通道）维持「不进入实际编码」——禁改 actionMaximum/RuleTransition.Reset/ResolvedRule/RuleStatus/规则状态机/补点配额计算。**本阶段产出取证计划**：

| 取证项 | 方法 | 产出物 |
|---|---|---|
| actionMaximum:1 无效点击实证 | 大麦/微信小程序开屏 ≥3 ROM 矩阵（大麦 + 微信小程序历史病灶 App 各 1 台 + 常规机型 1 台）：录制「点击执行成功但广告仍在」序列 | 触发记录（eventId 关联 action_no_effect 链）——`EngineActionEffectTracker` 8s/3 轮判定输出的原始日志 |
| action_no_effect 判定条件核验 | 拉取 EngineEventLog 的 action_no_effect 事件 + 关联 ActionLog 详情（eventId 链）——确认「点击后节点仍在原状」判据链 | 判定链证据包（每条含规则 id/动作时间戳/判定轮次） |
| 无效点击率证据 | 每台 ≥10 次开屏样本：统计 actionMaximum:1 规则（对照 667 订阅内该类规则清单）的 无效点击/总点击 比 | 无效点击率报告——门控设计的量化输入（是否 ≥3 轮才复位） |
| 一次性复位防无限补点 | 候选方案②的行为边界设计（不编码）：每 (规则,Activity) 至多一次 Reset 的门控草图（对齐 AndroidMatchHost 补点「每 (规则,Activity) 至多一次」既有口径 L506-533） | 门控参数提案（供用户裁决：复位轮次阈值/防误触语义保持承诺） |
| 防误触语义不回退 | 对照 667 内刻意 actionMaximum:1 防误触规则清单（作者显式设 1 的组）——确认方案②不会对这些组放宽 | 清单 + 影响声明 |
| 其他动作类型不受影响 | 方案②只涉点击系动作（Ready+点击系才补点）——longClick/swipe/back 零触达声明 | 设计文档声明项 |

**不宣称大麦问题已解决**（用户指令遵守）：R1 在真机取证 + 用户对门控参数裁决 + 五件套批准前，一律保持「研究中」状态。上述证据链就绪后按 CLAUDE.md §五十四.3 上游对照纪律先 diff 上游 `RuleStatus`/`ResolvedRule.resetState` 调用链再定稿方案。

## 16. BLOCKED / PARTIAL 项

| # | 项 | 状态 | 阻塞原因 / 解锁条件 |
|---|---|---|---|
| 1 | 真机矩阵（R2 三项 + R1 取证） | BLOCKED | 无真机面板（既有环境限制同口径）；解锁 = 真机可用 |
| 2 | 运维令牌三级链 | BLOCKED（链空） | 推送按 §5 判定改用用户交付 stage10-pat.txt（探活后使用）；若探活失败 → PUSH_BLOCKED |
| 3 | jvmTest 全量 751 分批 | 未执行（本阶段只跑 R2 依赖面 26 用例） | 本阶段零代码改动——全量回归在实施阶段（§13.6）执行 |
| 4 | skip-ad-maintainer 双副本一致性 | BLOCKED（沿既有登记） | 权威源目录不存在（断链）；待用户裁决双体系处置（SKILL-CURRENT-AUDIT §5.3） |
| 5 | Git 历史既有泄露（keystore/口令/L2） | 待所有者裁决（维持） | 历史重写须用户明示；本阶段零新增零恶化 |
| 6 | Issue 答复 / Release 面运维 | BLOCKED | 需运维令牌重注入（用户交付 PAT 范围待确认后按需申请） |
| 7 | 零凭据反馈中转方案 | 设计态维持 | 未实施不算完成（既有口径） |

PARTIAL：R2 本阶段 = **PREIMPLEMENTATION_REVIEW_COMPLETE**（非 IMPLEMENTED/非 COMPLETE——按用户指令口径）；阶段十三深链结论已修正（§9.5）但路线图正文未随本报告改写（属实施阶段动作，避免本阶段文档越权改历史结论——修正记录在本报告入档）。

## 17. 本阶段实际执行结果

### 17.1 实跑测试（基线验证，非 R2 实施测试）

| 批次 | 命令 | 结果（XML 实测） |
|---|---|---|
| EmbeddedSubscriptionsTest | `./gradlew :gkd-app:jvmTest --tests 'li.gkd.app.subscription.EmbeddedSubscriptionsTest' --offline` | tests=7 failures=0 errors=0 **全绿**（含 removedSeeds 不动用户 URL、可删裁决） |
| SubsCategoryControlsTest | 同上 --tests SubsCategoryControlsTest | tests=12 failures=0 errors=0 **全绿**（listJson/setCategory/remove 面） |
| RawSubscriptionParseTest | 同上 | tests=6 failures=0 errors=0 **全绿**（解析链） |
| ApplicationIntegrationTest | 同上 | tests=1 failures=0 errors=0 **全绿**（**含 addOrModifyRemote 添加/修改/更新错误全语义断言**——UpdateErrorChecks 断言库驱动） |

合计 **26/26 全绿**（Gradle 离线模式，工具链 JDK 21）。未跑：全量 751 分批（零代码改动不触发全量，§16.3）。

### 17.2 敏感信息扫描（提交前执行）

- `bash scripts/secret-scan.sh` → **exit 0**（基线已知 4 项暴露可见，新增零命中——提交前实跑复验）；
- **本阶段新发现并处置**：首跑曾出现 1 个基线外新命中 `[PW] reports/architecture/STAGE13-EXECUTION-REPORT.md`（L25 引用了历史 diff 中的口令字面量原文 `adshield2026`——该值随阶段十三首提交 d79672ee **已上远端**；阶段十三报告自称的「exit 0」与当前实测矛盾（real-exit=1），推断阶段十三当时未复跑全量扫描或基线口径不同）。处置：**本阶段新提交对阶段十三报告该行做脱敏修正**（字面量替换为「值省略」表述 + 标注阶段十四脱敏修正——普通提交修正文件内容，**非重写历史、非 force push**）；修正后复跑 secret-scan → **exit 0**。该值本身属 origin/main 公开历史的已移除口令（16beed22 出仓治理对象），修正只消除「报告引用原文」的二次暴露面；
- 本报告自身内容自检：零令牌值、零密码、零 keystore 路径内容、零签名材料内容、PAT 仅记存在性+阶段十已记录的单向指纹引用（既有公开档案值，非本阶段新增泄露）。

### 17.3 Git 动作与推送（见下节终值）

| 步骤 | 结果 |
|---|---|
| 分支创建 | `maintenance/stage14-r2-preimplementation` 自 `maintenance/stage13-gkd-integration`(eded5b0b) 创建（建前确认不存在） |
| 提交内容 | 本报告 + 路线图 R2 状态回写（PREIMPLEMENTATION_REVIEW_COMPLETE）——仅文档 |
| 推送 | 使用 stage10-pat.txt（§5 判定 + 只读探活）推送新分支；**结果以 §17.4 终值为准** |

### 17.4 推送终值核验（推送后回填 · 全部实测）

| 检查项 | 终值 |
|---|---|
| PAT 探活（GET /user，只读） | **HTTP 200**，login = `xiaobaiba999`（仓库属主，classic repo scope，40 字符 ghp_ 形态——零值输出） |
| 本地分支 HEAD | `85daa0a230857cd1906406b4f26e8ea7f130ad02`（首提交，3 文件 446 插入 2 删除） |
| 远端分支 HEAD（fetch 后） | `git ls-remote` → `85daa0a230857cd1906406b4f26e8ea7f130ad02`；fetch 单引用重取成功后 `origin/maintenance/stage14-r2-preimplementation` 同值 |
| 本地与远端一致性 | **逐字相等**（85daa0a2 两侧实测比对） |
| 远端树内含本报告 | `git ls-tree -r origin/maintenance/stage14-r2-preimplementation` 含 `docs/reports/STAGE14-R2-PREIMPLEMENTATION-REVIEW.md` + 路线图（含 R2 状态行）+ 阶段十三报告（含脱敏修正） |
| 敏感文件不在远端树 | keystore/`.env`/local-gh-token/signing.env 均不在分支树内（命中的 `GkdSigning.kt` 为口令间接化构建脚本——实测零口令字面量） |
| main 未动 | `refs/heads/main` 推送前后恒 `63d75c888db4103bf9e6b74d56f14cfbae147935` |
| 推送方式 | git https + GIT_ASKPASS 环境注入（令牌零入命令参数/零入 git 配置持久层），推送目标仅新分支，无 force、无 tag |
| 终值回填提交 | 本表回填的第二次提交（哈希以推送后 `git log -1` 实测为准——见 §17.5） |

### 17.5 终值回填提交与终局核验

| 项 | 终值（实测） |
|---|---|
| 回填提交 | `git log -1` 实测哈希回填处：**见下表提交行** |
| 回填推送 | 同分支二次推送；远端 HEAD 与本地回填后 HEAD 逐字比对 |

（本节由第二次提交自身携带的说明闭合——回填提交哈希以远端 `ls-remote` 终值为准，不产生第三层自指。）

## 18. 最终结论（对应最终汇报格式 §E）

1. **R2 是否完成实施前审查**：是——核心数据链/上限实现/隔离方案/桥接设计/兼容风险/测试矩阵全部完成（§6-§11），源码逐项实测非报告转述。
2. **是否可以进入实际编码**：可以——设计定案 + 26 用例基线绿 + 最小改动清单（8 文件，零核心触碰）就绪；**进入编码前仍须五件套审批（CLAUDE.md §六）——本报告即审批材料**。
3. **是否存在订阅隔离风险**：低——数据模型天然承载（§8 逐项锚点）；唯一理论边角（id=86/233 + 种子 URL 交叠）已记录（§10.2）。
4. **是否存在旧用户升级风险**：无——纯 additive 零 schema 触碰（§10.1）。
5. **是否需要用户额外裁决**：无需新裁决（上限口径已批准；实施门控细节如「添加后 enable 默认值与功耗确认弹窗联动」属实施时实测核对项，非裁决项——除非实测发现与设计预期冲突再上报）。
6. **阶段报告是否已经成功上传 GitHub**：**是**——远端分支 `maintenance/stage14-r2-preimplementation` 存在（ls-remote 实测），远端 HEAD 与本地逐字相等，远端树含本报告与路线图更新；主分支未动；推送凭据为用户交付 PAT（探活 200）。
7. **如未上传，阻塞原因**：不适用（已上传成功）。

> 本阶段产品代码零修改、版本零变更、正式发布态零变动。
