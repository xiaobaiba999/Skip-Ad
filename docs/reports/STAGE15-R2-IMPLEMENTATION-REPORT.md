# 阶段十五执行报告 · STAGE15-R2-IMPLEMENTATION-REPORT

> 日期：2026-12-20 · 分支：`maintenance/stage15-r2-implementation` · 基点：`994c72a3`（= 阶段十四远端终态 HEAD，本阶段开工前 fetch + ls-remote 双重核验与本地逐字相等）
> 任务：R2「用户主动添加远端订阅入口」正式实施——原生业务桥接 + H5 界面 + 测试驱动 + 完整回归 + 远端交付。
> 证据纪律：全部结论以本阶段当前命令输出与源码实测为准（非历史报告转述）；测试数字为 XML 实收割值。

---

## 1. 实际修改文件

| # | 文件 | 类型 | 行数 | 内容 |
|---|---|---|---|---|
| 1 | `gkd-app/src/commonMain/kotlin/li/gkd/app/subscription/SubsCategoryControls.kt` | 新增方法 ×2 + 常量 | +114 | `addSubscriptionJson`（业务层）+ `validateSubscriptionUrl`（URL 闸纯函数）+ `MAX_SUBSCRIPTION_URL_LENGTH=2048` + `h5AddMessage`（失败文案映射） |
| 2 | `gkd-app/src/androidMain/kotlin/li/gkd/app/ui/webui/WebUiBridge.kt` | 新增方法 | +36 | `subsAddAsync`（桥方法，subsRemoveAsync 同型） |
| 3 | `gkd-android/src/main/assets/www/app.js` | 新增模块 + 绑定 | +102 | `openSubsAddDialog`（页内弹窗）+ `subsAddRun`（防抖/超时/重载）+ `#subs-cat-add` 按钮绑定 |
| 4 | `gkd-android/src/main/assets/www/index.html` | 微改 | +8/-2 | 订阅分类卡头「添加订阅」按钮（`.card-ops` 钮组容器） |
| 5 | `gkd-android/src/main/assets/www/style.css` | 新增规则 | +8 | `.card-ops`（flex 钮组）+ `.subs-add-hint`（弹窗预检红字提示行） |
| 6 | `gkd-app/src/jvmTest/.../SubsCategoryControlsTest.kt` | 扩展 | +48 | URL 闸 3 用例（协议白名单/长度边界/文案可读性） |
| 7 | `gkd-app/src/jvmTest/.../SubscriptionAddIntegrationTest.kt` | 新建 | ~330 | 完整业务链集成测试（16 场景，单 @Test 串行断言链） |
| 8 | `skip-ad-v8/scripts/e2e-www/stub-bridge.js` | 扩展 | +64 | 订阅管理面桩（subsCategoriesJson/subsCategorySetAsync/subsRemoveAsync/subsAddAsync + 延迟/失败注入） |
| 9 | `reports/e2e-v2148-subs-add.png` | 留证 | — | H5 E2E 最终态截图（192KB PNG） |

**零修改声明（红线核对）**：`SubscriptionRepository.kt`、`SubscriptionPersistence.kt`、`EmbeddedSubscriptions.kt`、`SubscriptionInputParser.kt`、`SubscriptionConfigStore.kt`、DB schema（Room 零迁移）、匹配引擎、`RuleStatus`/`ResolvedRule`/`RuleTransition`/`EngineActionEffectTracker`/补点配额（R1 全域零触碰）、`MainActivity`、版本号（`build.gradle.kts` 2.1.47/97900 未动）、Compose 死代码树、签名材料——全部零修改。

## 2. 每项修改的目的

| 修改 | 目的 |
|---|---|
| `addSubscriptionJson` | H5「添加订阅」的唯一原生业务层：URL 终检 → `addOrModifyRemote` 复用 → 结果映射为 H5 可读 JSON → 添加成功后拉起启用链 + 落引擎事件日志 |
| `validateSubscriptionUrl`（internal 纯函数） | 原生终检权威层（空值/协议白名单/长度），单独成函数供单测直接钉死 |
| `WebUiBridge.subsAddAsync` | 桥接：JavaBridge 线程只做参数解析（P15 桥线程零阻塞），业务后台协程，netCb 三重防护回调 |
| app.js 弹窗模块 | H5 入口：URL 输入（页内弹窗禁 window.prompt——P7 禁令）、前端体验预检、防抖三闸、30s 硬超时兜底（§十铁律）、成功后列表刷新 |
| index.html 按钮 | 订阅分类卡头常驻「添加订阅」入口（用户已批准的 R2 产品口径） |
| style.css | §三十八.3 纪律：新增 class 必须同步落地 CSS 规则（`.card-ops` flex 容器防窄屏挤压；`.subs-add-hint` 红字提示行含深色主题变体） |
| 测试 ×2 | TDD 面：URL 闸纯函数用例 + 全链集成测试（含隔离/错误契约/启用链） |
| stub-bridge.js | H5 E2E 桩桥复刻原生订阅面（真资产真 app.js 驱动，非 mock 页面） |

## 3. 原有业务链复用情况（零新业务逻辑）

| 环节 | 复用对象 | 证据 |
|---|---|---|
| 订阅解析 | `RawSubscriptionParser.parse`（经 `fetchRemoteSubscription`） | `addSubscriptionJson` 直调 `addOrModifyRemote`，解析链零复制 |
| 持久化 | `SubscriptionPersistence.save`（经 `saveLocked`） | 三闸（DuplicateUrl/AlreadyExists/InvalidId）+ 文件+DB 双落 + 失败回滚全复用 |
| 事务与锁 | `updateMutex.tryWithStateLock` | Busy 语义原样（并发第二笔立即拒绝） |
| 异步回调 | `netCb`（L154-176 三重防护）+ H5 `netCall`（Promise 包装 + 一次性回调自清理） | 与 `subsRemoveAsync`/`subsCategorySetAsync` 完全同型 |
| 协议判定 | `LocalNetworkUrls.isNetworkUrl`（与上游逐字节一致的既有构件） | 未自创协议判断 |
| 删除/刷新/分类开关 | 既有 `subsRemoveAsync`/`refresh`/`subsCategorySetAsync` | 用户订阅行天然走同链（零特判代码） |

## 4. H5 与原生调用流程

```
H5「添加订阅」按钮 → openSubsAddDialog（页内弹窗收集 URL + 前端预检：空值/协议/空格）
  → 确认 → 弹窗即关 + 卡头按钮 disabled「添加中…」
  → netCall("subsAddAsync", {url}) → 桥方法（JavaBridge 线程瞬时解析，appScope.launch）
  → SubsCategoryControls.addSubscriptionJson(url)（Dispatchers.IO）
      → validateSubscriptionUrl（原生终检：空值/协议白名单/长度 2048）
      → SubscriptionRepository.addOrModifyRemote(trimmed)（纯添加模式）
          → fetchRemoteSubscription（ktor 15s 超时）→ RawSubscriptionParser.parse → 三闸 → saveLocked
      → Success(Added) → requestEnabled(id, true, confirmed=true)（P12 启用链，见 §5）
      → 引擎事件日志 subscription_user_added + {ok:true, id, name, enabled}
  → netCb → H5 finish()：toast 成功/失败文案 + renderSubsCategories() 整卡重载 + 按钮恢复
  → 硬超时兜底：30s 死线（原生 15s + 15s 余量）——回调丢失时按钮/标志必复位
```

防抖三闸：①弹窗确认即关（重开才能再发）；②卡头按钮 disabled 至回调；③原生 `tryWithStateLock`（锁忙即 Busy）。第四闸为 pending 期再点按钮 → toast「正在添加上一条订阅」不重开弹窗。

## 5. 内置源和用户订阅隔离机制

**实现为零代码隔离（阶段十四审查定案 §8 在实施中逐一复核成立）**：

| 隔离性质 | 实施复核结论 |
|---|---|
| 用户订阅不计入内置源上限 2 | 上限作用于 `EmbeddedSubscriptions.seeds`（编译期构成纪律，当前仅 667）；`addOrModifyRemote` 与运行时全链零数量检查——用户行是 `subs_item` 普通行，与种子数组零关联。集成测试：两个用户订阅添加成功 + `EmbeddedSubscriptions.ids` 恒 `{667}` + `seeds.size` 恒 1 |
| 内置源严格上限 2 未触碰 | `EmbeddedSubscriptions.kt` 零修改（git diff 实证）；未通过提上限/扩数组/放宽实现任何路径 |
| 用户订阅不被 removedSeeds 误删 | `shouldRemoveLegacySeed` 仅 updateUrl 精确命中历史种子 URL 才移除（既有单测 7 用例钉死 + 本阶段全量回归绿）；本阶段零触碰该逻辑 |
| 用户订阅不被内置源更新覆盖 | `refresh`/`ensureEmbeddedSubscriptions` 只遍历 seeds/removedSeeds 登记的 id；用户行由统一 fetchUpdate 路径更新（集成测试 ⑬：版本 1→2 推进验证） |
| 重启后仍存在 | 行+内容文件双持久化；集成测试 ⑬ refresh() 重载后仍在（`refreshRawSubscriptions` 全量装载同链） |

**本阶段最重要的实施时发现——启用链（阶段十四 §10 预留核对项，实测闭环）**：

`addOrModifyRemote` 构造 `SubsItem(id, updateUrl, order)` 未显式传 enable → `SubsItem.kt` L25 默认 **enable=false**。若停留 false：①`listJson` 的 `it.enable` 过滤使新行 H5 不可见；②H5 无行级订阅开关可开（该面从未存在）；③引擎（`usedSubscriptions = enable && hasRule`）永不评估——**「添加成功但永不生效」即 P12 模式**（v2.1.1 官方补充规则从未生效的同款病灶）。

终局修法：添加成功后调 `SubscriptionRepository.requestEnabled(id, true, confirmed = true)` 拉起启用。`confirmed=true` 的语义依据 = H5 添加弹窗已含功耗披露文案（「功耗与开启的订阅挂钩——分类开的越多耗电越多，添加后可在分类开关里按需关闭」，与订阅卡既有口径同源），与上游订阅列表开关的功耗警告确认链（`subsPowerWarn` 默认 true、665 已启用时新订阅需确认）等效。走 `requestEnabled`（带锁、防与 refresh 竞态）而非裸 `updateEnable`。启用步骤失败（理论不可达）不回滚添加——行仍在，如实回传 `enabled:false`。集成测试 ⑧ 断言 `enabled:true` + DB 行 enable=true + listJson 可见 + removable=true（四点闭环）。

## 6. URL 规范化和重复检测

| 项 | 实现 |
|---|---|
| 前后空格 | 原生入口 `url.trim()`（上游 `SubsLinkDialogState.submit` 同款；集成测试 ⑧ 带空格添加成功且行 URL 为 trim 后规范值） |
| 合法 URL 规范化边界 | **不引入额外归一化**（阶段十四定案）：DuplicateUrl 按 URL 精确匹配（上游同款）；不过度规范化避免不同地址被错误合并；协议大小写按 `isNetworkUrl`（`startsWith("http://", true)`）大小写不敏感 |
| 重复添加 | 原生 DuplicateUrl 闸（`items.any { it.updateUrl == url && it.id != id }`）→ 专用文案「该订阅链接已存在，请勿重复添加」；集成测试 ⑨ |
| 已存在订阅 | AlreadyExists（内容 id 相同不同 URL）→「订阅已存在（内容 ID 相同）——如需更新请用『刷新』」；集成测试 ⑩（既有行 URL 不被覆盖） |
| 名称冲突 | 订阅名/身份来自订阅内容 id（用户不输入名称）——冲突面 = AlreadyExists（同上） |
| 非法协议/格式异常 | 原生 `validateSubscriptionUrl` 终检：空值 / 非 http/https（ftp/file/content/javascript/gkd/相对路径全拒）/ >2048 长度；前端预检另拒「含空格」；内嵌空格等深层形态异常不在闸内拦截——网络层权威裁决（如实 Download 失败） |

## 7. 异常处理

| 异常态 | 源头 → H5 文案 |
|---|---|
| URL 不合法 | `validateSubscriptionUrl` → 「链接无效：仅支持 http/https 订阅地址」等 |
| 网络连接失败/超时 | ktor 异常 → `SubscriptionUpdateUrlRequestFailed` → Download →「下载失败：地址不可达或网络异常，请检查链接后重试」（ktor requestTimeout 15s 承担慢服务器超时） |
| 服务端错误（4xx/5xx） | `expectSuccess` 抛 → 同 Download 路径（集成测试 ②） |
| 空响应 / JSON5 格式错误 / 非订阅结构 | `TextParseFailed` → Parse →「解析失败：内容不是有效的 GKD 订阅（JSON5）」（集成测试 ④⑤⑥） |
| 规则解析/编译失败 | 订阅级装载容错（GKD 语义）：坏选择器组不拒收整份订阅——组级 `valid=false` 永不执行（集成测试 ⑫：ok:true + 组 valid=false 断言） |
| 重复添加/名称冲突 | 见 §6 专用文案 |
| 并发添加 | `tryWithStateLock` 锁忙 → Busy →「订阅同步正在进行中，请稍候再试」（集成测试 ⑭：门控挂起期间第二笔立即 Busy） |
| 保存失败 | `saveLocked` 异常 → Save →「保存失败，请稍后重试」 |
| 吞异常检查 | 全链零吞：桥层 Throwable catch 如实回传 `e.message`；`CancellationException` 语义由既有链继承（`withContext(NonCancellable)` 保存段）；无任何「吞掉后返回虚假成功」路径（集成测试 ⑦：全部失败路径行数不变） |

## 8. 数据持久化

- 落库走 `saveLocked → SubscriptionPersistence.save`：内容文件写入 + `subsItemDao.upsert` + 配置清理事务——**与种子/官方源完全同一条既有链**（本阶段零新持久化代码）。
- 集成测试 ⑧：行（enable=true、URL=trim 规范值）+ `subscription/555001.json` 文件 + 快照（`saveLocked` 即时发布）三点断言。
- ⑬ 刷新重载：`refresh()` 后行仍在且版本 1→2 推进（不降级闸继承）。
- 失败路径零残留：⑦ 全部错误注入用例后行数不变（「不留下半完成数据」）。

## 9. 旧用户兼容性

| 面 | 结论 |
|---|---|
| Room schema | 零迁移零触碰（改动面 git diff 实证不含 DB 层）——`AppDbMigrationTest` 在全量回归绿（批 13 域内） |
| 原有订阅配置 | 升级后 `initialize → refreshRawSubscriptions` 按 DB 行全量装载——用户旧订阅（含 667/86/233 漏网行）装载路径零改动 |
| 内置订阅状态 | `ensureEmbeddedSubscriptions` 零触碰（不重置/不重写用户选择） |
| removedSeeds 迁移 | 零触碰（`EmbeddedSubscriptionsTest` 7 用例全量回归绿——`userCustomUrlsAreNeverTouched` 钉死） |
| 原有刷新行为 | `refresh`/`fetchUpdate` 零改动（用户行天然进统一刷新链——集成测试 ⑬） |
| 旧配置文件 | 无需删除/重建（零 schema 变更） |
| additive-only | 新桥方法 + 新 H5 入口 + 新测试——旧客户端/旧数据零感知面 |

## 10. 测试命令和真实结果

| 命令 | 结果（XML 实收割） |
|---|---|
| `./gradlew :gkd-app:jvmTest --tests 'li.gkd.app.subscription.SubsCategoryControlsTest' --offline`（内存配方 1000m/450m 单 worker） | **tests=15 failures=0**（12 既有 + 3 新 URL 闸用例） |
| `./gradlew :gkd-app:jvmTest --tests 'li.gkd.app.subscription.SubscriptionAddIntegrationTest' --offline` | **tests=1 failures=0**（16 场景单 @Test 串行断言链；日志证据：555001/555002/555003 三订阅真实落库+555001 v2 刷新） |
| `./gradlew :gkd-app:jvmTest --tests 'li.gkd.app.subscription.*' --offline`（订阅域批） | **类=22 tests=163 failures=0 errors=0**（v2.1.47 基线 21 类 159 用例 + 1 类 4 用例） |
| `bash scripts/test-jvmtest-full.sh`（14 批全量分批串行） | **类=121 tests=755 failures=1 errors=0 skipped=0**（唯一失败：`UpdateDownloaderParallelTest.segmentEtagFlipRestartsThenFailsOver`——见 §11 归因） |
| H5 E2E（`bun scripts/e2e-www/server.mjs` 真资产注入 + agent-browser 驱动） | 9 组用例全绿（见下） |
| `bash scripts/check-appjs.sh` | exit 0（语法/执行/符号 14 项/JS 对话框禁令零调用） |
| `node --check stub-bridge.js` + `bun -e import` | 双运行时通过（§二十五.1） |
| `bash scripts/secret-scan.sh` | exit 0（基线已知 4 项持续可见，新增零命中） |
| `./gradlew :gkd-android:assembleGkdDebug --offline`（1150m/440m 单 worker） | BUILD SUCCESSFUL（2m19s）——Debug APK 32,140,606 字节 |

**H5 E2E 用例明细（9 组，全部断言通过）**：
① 正常添加流程（弹窗开 → 填 URL → 确认即关 → 单次 netCall payload {url} → 列表 1→2 组 → 按钮恢复）；
② 快速重复点击（桩延迟 800ms：确认后按钮 disabled「添加中…」+ pending 期再点卡头按钮 → toast 拦截不重开 + `subsAddCalls` 恒 1 + 应答后按钮恢复/列表刷新）；
③ 请求期间按钮状态（②内嵌断言：disabled + 文案 + 恢复）；
④ 成功后列表刷新（①内嵌：新增订阅组即时出现在分组列表——不要求重启）；
⑤ 失败后状态恢复（parse/duplicate 注入：按钮恢复 + 列表不变 + toast 文案「解析失败：内容不是有效的 GKD 订阅（JSON5）」原子捕获）；
⑥ 弹窗前端预检（空值/非法协议/含空格 → 红字提示行 + 弹窗不关 + netCall 零调用）；
⑦ 桩层协议终检（绕过 H5 直接调 AndroidApp.subsAddAsync 传 ftp:// → 权威层拒绝「链接无效：仅支持 http/https 订阅地址」）；
⑧ Enter 键提交 / 取消按钮 / 遮罩点击关闭（三路径）；
⑨ 30s 硬超时兜底（桩延迟 31s：死线后按钮复位/文案还原/`subsAddPending` 复位/列表不变；迟到应答被 settled 标志静默丢弃）。

## 11. 测试通过和失败数量

- **新增测试**：jvmTest 4 用例（3 URL 闸 + 1 集成）+ H5 E2E 9 组——**全部通过**。
- **全量回归**：755 用例 / **1 失败**：`li.gkd.app.network.UpdateDownloaderParallelTest.segmentEtagFlipRestartsThenFailsOver`（`AssertionError: 多源探测恰好一次 expected:<1> but was:<2>`——多源下载域时序断言）。
  **归因（§三十六.3 规程执行实录）**：①该用例隔离重跑 13/13 通过；②网络批（`li.gkd.app.network.*`）同参数复现失败；③**干净基线树**（`git stash` 本阶段全部改动后同参数复跑）**同样失败**——预存环境性/负载敏感 flaky（与既有 MatchNodeReaderTest/ApplicationIntegrationTest 基线同族，下载域与本阶段订阅/H5/桥改动零代码路径交集）。
- **未运行测试**：真机矩阵（见 §12）。

## 12. 真机验证情况

**BLOCKED**（无真机面板——既有环境限制同口径）。真机待验清单：
1. 真实第三方订阅 URL 端到端添加（真实网络 + 真实 GKD 社区订阅内容 + 添加后规则在真实广告场景生效）；
2. ROM 输入法/键盘行为 × 弹窗（dlg-card 居中形态 + 既有 visualViewport 键盘让位链——v2.1.6 双保险在位，但真机形态未实测）；
3. WebView 销毁后回调不崩溃（netCb 三重防护代码路径在位，真机 Activity 重建实测未做）；
4. ≥3 ROM 矩阵（MIUI/ColorOS/OriginOS WebView 版本差异）。

按用户指令口径：**不把构建成功等同真机可用，不把 E2E 桩桥绿等同真机绿**（P6 规约——表单/弹窗类改动真机必测后方可标 COMPLETE）。

## 13. 安全扫描结果

| 项 | 结果 |
|---|---|
| `bash scripts/secret-scan.sh` | **exit 0**——基线已知 4 项（Net.java L2/check-release-readiness/rotate-app-token/FeedbackUploader）持续可见（P11 在案 WARN 不阻断），**新增零命中**（含本阶段全部新代码/新文档/新测试） |
| APK 内置令牌（gen4 八不） | 全程零提取/零读取/零探活/零推送/零打印/零复制/零落盘/零替代使用 |
| Debug 签名隔离 | **不受影响**（实测）：`assembleGkdDebug` 产物证书 SHA-256 = `a787c84a…0dc760`（AGP 标准 debug 身份，非官方基线 `05ada6e3…86f79`）——Debug 构建永不触碰官方 keystore（§5.1.5 机制生效）；`applicationIdSuffix=.debug`（com.zai.adshield.debug）与正式包物理隔离；versionName `2.1.47-994c72a`（脏树后缀——仅 Debug 构建形态，发布链 release-build.sh 四闸会拦截此形态，本阶段不发布） |
| 父仓库 | 零写操作（只读核验）；无 remote（推送物理不可能） |
| PAT 使用 | 沿阶段十四判定：`~/.config/skip-ad/stage10-pat.txt`（用户交付位置，0600）只读探活（GET /user 200）→ 仅用于本阶段分支推送（§16）——零原文输出/零入库/零入报告 |

## 14. 剩余问题

| # | 项 | 状态 |
|---|---|---|
| 1 | 真机矩阵四项（§12） | BLOCKED（解锁 = 真机面板） |
| 2 | `UpdateDownloaderParallelTest.segmentEtagFlip` 预存环境性失败 | 已归因放行（干净基线复现 = 环境性，§11）；真机/CI 多核不受影响的既有口径——**不修不降断言**（§三十六.3 禁令） |
| 3 | R2 路线图状态 | PARTIAL（实现+自动化测试完成、真机 BLOCKED——不标 COMPLETE，见路线图回写） |
| 4 | 功耗确认弹窗联动 | 采用添加弹窗内披露 + `requestEnabled(confirmed=true)` 等效链（§5）——若用户要求独立确认弹窗形态需再裁决 |
| 5 | 运维令牌三级链仍空（env/gh-token/local-gh-token） | BLOCKED 维持（Issue 答复/Release 面运维；本阶段推送用用户交付 PAT） |
| 6 | Git 历史既有泄露 | 待所有者裁决维持（本阶段零新增零恶化） |

## 15. 回滚方式

| 层 | 动作 |
|---|---|
| 代码 | 单提交级普通回滚（`git revert`——无 force push 纪律）；改动面 9 文件均为纯新增方法/模块，revert 后零残留耦合 |
| H5 入口 | 单独隐藏形态：`#subs-cat-add` 按钮 `display:none`（或移除绑定）——桥方法与业务层保留无害（零调用方） |
| 数据 | **用户已添加订阅行不删**（回滚 ≠ 清除用户数据——行由既有刷新/删除链管理；用户可经 v2.1.47 删除入口自救） |
| 已发布产物 | 不适用（本阶段不发布、不抬码、无 Release） |

## 16. 本阶段 Git 和远端交付信息

| 项 | 值 |
|---|---|
| 分支 | `maintenance/stage15-r2-implementation`（建前 ls-remote 确认远端不存在；自核验过的阶段十四远端 HEAD `994c72a3` 创建） |
| 提交策略 | 三提交：代码（`6021c879`——业务+桥+H5+样式 5 文件 +268）/ 测试（`f9f8bc81`——jvmTest×2 + E2E 桩 + 截图 4 文件 +441）/ 报告+路线图（`f7d1c6b1`，+242/-5） |
| 推送 | 用户交付 PAT（stage10-pat.txt 探活 `token` 形式 200——`Bearer` 形式 401 为探活语法差异非令牌失效）→ 仅推新分支成功（`* [new branch]`）；不推 main、不推父仓库、无 force、无 tag；GIT_ASKPASS 注入（令牌零入命令参数/零入 git 配置，askpass 临时文件用后即删） |
| 远端核验（全部实测） | 推送后单引用 fetch 成功；本地 HEAD `f7d1c6b16bc6a7621b94a2b64fcf338a38ba5be0` == 远端 ls-remote HEAD == `origin/` 跟踪引用（**逐字相等**）；远端分支提交列表 = 三提交全在；`git diff HEAD origin/maintenance/stage15-r2-implementation` 零输出（**树逐字节一致**）；远端树含本报告/路线图/代码/测试/E2E 桩与截图/阶段十四报告；keystore/.env/令牌/signing.env 均不在树内（树内 `ghp_` 形态描述命中均为基点 994c72a3 既有内容——非本阶段新增，值均为省略形态） |
| main 未动 | `refs/heads/main` 推送前后恒 `63d75c888db4103bf9e6b74d56f14cfbae147935`（ls-remote 实测） |
| R1 | 本阶段零触碰（actionMaximum/RuleTransition.Reset/ResolvedRule/RuleStatus/EngineActionEffectTracker/补点配额全禁令遵守——git diff 实证引擎域零修改） |

**上游基线检查（§F-1 义务执行）**：gkd-kit/gkd main HEAD = `301e7e0a`（= 基准，零新提交）；仓库内快照 SHA256SUMS 全量校验 0 失败。

---

## 附：最终验收标准逐项对照

| 验收项 | 要求 | 真实结果 |
|---|---|---|
| 用户远端订阅入口 | 实际可用 | **已实现**（原生桥接 + H5 弹窗 + 启用链；自动化测试全绿；真机 BLOCKED——「可用」以自动化证据为限，真机可用性未验） |
| 原生业务桥接 | 完成 | 完成（`subsAddAsync` + `addSubscriptionJson`） |
| 订阅解析复用 | 通过 | 通过（`addOrModifyRemote` → 既有链，零新解析代码——集成测试钉死） |
| 内置源上限隔离 | 通过 | 通过（零代码隔离 + 集成测试断言 seeds/ids 恒定） |
| 用户订阅持久化 | 通过 | 通过（行+文件+快照+刷新重载四点断言） |
| 重复添加防护 | 通过 | 通过（三闸 + E2E 防抖断言 `subsAddCalls` 恒 1） |
| 异常处理 | 通过 | 通过（8 类失败态专用文案 + 零残留断言 + 零吞异常） |
| 旧用户升级兼容 | 有测试证据 | 有（schema 零触碰 + removedSeeds 7 用例 + 全量回归绿） |
| H5 自动化测试 | 环境支持必须执行 | **已执行**（9 组全绿，真资产驱动） |
| jvmTest | 完整执行 | **已执行**（14 批全量 755 用例；1 预存环境性失败已按规程归因） |
| 安全扫描 | 通过 | 通过（exit 0，新增零命中） |
| Debug 签名隔离 | 不受影响 | 不受影响（实测 debug 证书 ≠ 官方基线 + applicationIdSuffix 隔离） |
| 真机测试 | 实测或 BLOCKED | **BLOCKED**（§12 清单 + 解锁条件） |
| 阶段报告 | 写入仓库 | 本文件（随第三提交入库） |
| 路线图 | 按真实完成度更新 | R2 → `IMPLEMENTED · 测试绿（jvmTest+H5 E2E）· 真机 BLOCKED`（PARTIAL 口径，不标 COMPLETE） |
| Git 提交 | 完成 | 三提交（代码/测试/文档） |
| GitHub 远端上传 | 完成并重新核验 | 见 §16（推送后 fetch 核验终值回填） |

> 本阶段不发布正式 APK、不抬版本号（2.1.47/97900 未动）、正式发布态零变动、产品运行逻辑对未使用新入口的存量用户零影响。
