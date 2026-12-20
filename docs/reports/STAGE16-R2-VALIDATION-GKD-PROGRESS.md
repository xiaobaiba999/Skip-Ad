# 阶段十六执行报告 · STAGE16-R2-VALIDATION-GKD-PROGRESS

> 日期：2026-12-20 · 分支：`maintenance/stage16-r2-validation-gkd-progress` · 基点：`f805f89746ff4bd10f94e459cf94d9829529abab`（阶段十五远端终态——本阶段开工重新 fetch 核验逐字相等后建立分支）
> 任务：R2 独立验收准备（P12 启用确认链独立审查）+ R2 真机验收准备 + R1 真机取证方案 + GKD 核心能力推进（R3 实施）+ 上游月检 + 完整回归 + 远端交付。
> 证据纪律：全部结论以本阶段当前命令输出与源码实测为准（非历史报告转述）；测试数字为 XML 实收割值。状态口径严格区分 IMPLEMENTED / AUTOMATED_TESTED / REAL_DEVICE_TESTED / BLOCKED / COMMITTED / PUSHED / REMOTE_VERIFIED。

---

## 1. 仓库与阶段十五核验结果（第九部分·1）

| 项 | 实测结果 |
|---|---|
| 仓库根 | `/home/z/my-project/Skip-Ad`（子仓库；父仓库 `/home/z/my-project` 无 remote——推送物理不可能，零写操作） |
| 开工分支 | `maintenance/stage15-r2-implementation` @ `f805f897`（工作区有 15 个未暂存删除——见 §12 异常记录，恢复后干净） |
| 远端 fetch | 单引用 fetch 成功；`origin/maintenance/stage15-r2-implementation` = `f805f89746ff4bd10f94e459cf94d9829529abab`——与用户给定 SHA 及本地 HEAD **逐字相等** |
| 树一致性 | `git diff HEAD f805f897` 零输出（树逐字节一致）；远端 main 恒 `63d75c88`（未动） |
| 阶段十五提交 | `6021c879`（feat 5 文件 +268）/ `f9f8bc81`（test 4 文件 +441）/ `f7d1c6b1`+`f805f897`（docs）——全部真实在树（git show --stat 实查） |
| 报告与代码一致性 | `STAGE15-R2-IMPLEMENTATION-REPORT.md` 声称的 9 文件全部在场且内容与声称相符（addSubscriptionJson/subsAddAsync/openSubsAddDialog/stub-bridge/测试/截图逐一打开核对） |
| 阶段十六分支 | `maintenance/stage16-r2-validation-gkd-progress`（自核验过的 f805f897 创建；ls-remote 确认远端不存在该分支——不覆盖任何工作） |

**结论：阶段十五交付真实存在且与远端一致，报告可信。**

## 2. P12 启用确认链独立审查（第九部分·2 · 最高优先级）

### 2.1 完整调用链追踪（逐层实读源码，非函数名比对）

```
H5 弹窗（app.js openSubsAddDialog L2895——URL 输入 + 披露文案 + 单一「添加」钮）
→ netCall("subsAddAsync", {url})                    ← 只传 URL，无确认状态
→ WebUiBridge.subsAddAsync（L1341 解析 url；无 confirmed 字段）
→ SubsCategoryControls.addSubscriptionJson(url)     ← 无确认参数
→ addOrModifyRemote（SubsItem 默认 enable=false）
→ requestEnabled(id, true, confirmed = true)        ← ★硬编码（L639）
→ updateEnable(id, true) → 引擎 usedSubscriptions = enable && hasRule → 规则生效
```

### 2.2 十项审查结论（阶段十六 2.2 逐条）

| # | 审查项 | 阶段十五实现的真实状态 |
|---|---|---|
| 1 | 弹窗功耗披露 | ✅ 在场（「功耗与开启的订阅挂钩」加粗文案） |
| 2 | 必须主动勾选/明确确认 | ❌ 单一「添加」钮——add+enable 一体，无独立确认动作（隐式同意模式） |
| 3 | confirmed=true 仅在明确确认后传递 | ❌ **原生层硬编码，链路不传递任何确认信号** |
| 4 | 默认勾选/自动确认 | ⚠️ 无默认勾选但整体为隐式同意（点击添加即视为同意启用） |
| 5 | 绕过 H5 直接调桥自动启用 | ⚠️ subsAddAsync 公开 @JavascriptInterface——任意 JS 调用即触发自动启用（无条件 confirmed=true） |
| 6 | 原生层确认状态二次校验 | ❌ **无确认参数可校验** |
| 7 | 未启用清晰反馈 | ⚠️ 响应含 enabled 字段但 toast 文案不分态 |
| 8 | 未确认时被自动启用 | ⚠️ 每笔成功添加都自动启用（含绕过 H5 的调用） |
| 9 | 异步/重复/超时一致性 | ✅（阶段十五防抖三闸 + netCb 三重防护 + 30s 死线——实测复验通过） |
| 10 | 失败/取消/重复/已有订阅 | ✅（阶段十五覆盖，本阶段回归全绿） |

**上游对照（决定性证据）**：上游 GKD 添加远端订阅（SubsLinkDialogState.submit → addOrModifyRemote）**enable=false（不自动启用）**；用户在订阅列表拨开关时走 `requestEnabled(confirmed=false)` → 门闸（存在其他启用带规则的远端订阅时——667 恒在，故对用户添加恒触发）→ 弹功耗警告 → 用户确认 → `requestEnabled(confirmed=true)`。**上游的 confirmed=true 恒为用户明确确认交互的下游；阶段十五将其硬编码于原生层 = 跳过整条确认链**（且因 667 恒启用带规则，该门闸在上游语义下对本入口恒会触发——非理论差异）。

**裁定**：违反阶段十六明令「不能把用户点击『添加订阅』直接等同于用户已经同意启用订阅及其功耗影响」→ **真实漏洞，授权最小修复**。

### 2.3 修复内容（v2.1.49 · 不改整体架构的最小修复）

| 层 | 修改 | 文件 |
|---|---|---|
| H5 | 弹窗显式勾选框（**默认不勾**——无默认勾选/自动确认/隐式同意）：「已了解功耗与开启的订阅挂钩…确认添加并启用本订阅」；未勾选点「添加并启用」→ 红字提示 + 弹窗不关 + **零 netCall**；按钮文案「添加」→「添加并启用」；toast 分态（enabled=false 时「启用未完成」） | `app.js` |
| 桥 | payload 增 `confirmed`（optBoolean 缺省 false——**缺失即未确认**，不默认放行） | `WebUiBridge.subsAddAsync` |
| 原生 | `addSubscriptionJson(url, confirmed)`：**入口确认闸**——未确认 → 拒绝（零行写入、零网络请求——不制造 enable=false 死态行即 P12 陷阱另一形态）；URL 闸先于确认闸（先纠输入再纠确认） | `SubsCategoryControls.kt` |
| 样式 | `.subs-add-consent`（§三十八.3 纪律：新 class 同步落地 CSS + 深色主题变体） | `style.css` |

修复后信任边界与上游等效：确认 = 用户显式动作 → 参数化传递 → 原生层校验（上游 = Compose 弹窗 → 参数；本产品 = H5 勾选 → payload）。**未确认请求在原生层入口拒绝——绕过 H5 直接调桥也无法自动启用。**

**记录不实施的替代方案**（涉及产品语义变化，留用户裁决）：「仅添加不启用」+ listJson 放开 enable=false 行 + H5 行级订阅开关（上游 SubsManagePage 完整等价物）——改动面大（含订阅列表 UI 重构），待真机面板与用户裁决后评估。

### 2.4 测试（2.3 任务矩阵覆盖）

- jvmTest：`SubsCategoryControlsTest.addSubscriptionRequiresExplicitConfirmation`（未确认拒绝/文案可操作性/URL 闸优先序）+ `SubscriptionAddIntegrationTest` ⓪（未确认零行写入）+ ①-⑯ 全部改传 confirmed=true 回归。
- H5 E2E（真资产 + agent-browser 驱动，9 组）：未确认（红字+不关+零调用）/ 确认后（payload {url,confirmed:true} 单次调用）/ 桥直调（无 confirmed → 桩层拒绝、行不变）/ 取消（关+零调用）/ 重复（已存在文案）/ 解析失败（文案+按钮复位）/ 成功后（列表刷新）/ 按钮态（disabled+恢复）/ 截图证据 `reports/e2e-v2149-subs-add-confirm.png`。
- **全部真实断言（状态/payload/存储比对——非方法被调用）**。

## 3. R2 真机验收（第九部分·5）

**REAL_DEVICE_BLOCKED**（2026-12-20 实测：`which adb`/`which fastboot` 零命中、`/home/z/android-sdk` 不存在、`lsusb` 零设备）。不得用模拟器结果冒充。已交付可重复执行的验收矩阵：**`docs/testing/R2-REAL-DEVICE-ACCEPTANCE-MATRIX.md`**（前置条件 A1-A5 + 场景 B1-B9 含 v2.1.49 确认链三态 + 证据登记表 C + ≥3 ROM 目标矩阵 D + 解锁条件 E）。矩阵全项通过前 R2 恒不得标 COMPLETE。

## 4. R1 真机取证方案（第九部分·6 · 严禁修改状态机——全程零触碰）

已交付 **`docs/testing/R1-REAL-DEVICE-FORENSIC-PLAN.md`**：
- **A 区机制基线**（逐文件实核 2026-12-20）：ActionLimitReached 判定（RuleStatus.kt:37）/ actionMaximum 解析链 / **状态门静默性**（EngineSkipOutcomeTracker.kt:117——配额耗尽无专用日志行，选择器未跑不落 match_miss）/ 无效点击判定（EngineActionEffectTracker 8s/3 轮/eventId 关联）/ 复位三型生命周期（ResolvedRule:199/:205-210）/ 补点 verify 通道（AndroidMatchHost:506-533）。
- **B 区五问**：①匹配失败（match_miss/rule_filtered）vs 动作无效（action_no_effect）vs 配额耗尽（**间接证据组合**——现状可观测性缺口如实登记，不擅自补行）的判别表；②「无效点击→配额耗尽」复现步骤（大麦开屏 actionMaximum:1 案例 + 对照组经订阅内容副本）；③配额复位生命周期验证（ResetMatchType 三型各一次取证）；④普通节点优先于坐标兜底的证据链；⑤智慧岛节点树/点击效果记录法（拍屏+树导出+录屏）。
- **C 区采集清单**（6 通道）+ **D 区禁改清单**（actionMaximum/RuleTransition.Reset/ResolvedRule/RuleStatus/EngineActionEffectTracker/配额补点全域——git diff 实证本阶段零触碰）+ E 区遗留（3 项如实登记）。

## 5. GKD 核心能力实际完成（第九部分·7 · R3 实施——非文档）

**选定 R3（全局组按应用精确排除，路线图 U6 · P1）**——依据：数据层全部复用既有 GKD 构件（ExcludeData 通道零新引擎面）、不依赖真机、jvmTest+E2E 全自动化可测。

### 5.1 实施（v2.1.49 · 6 文件 +323 行原生）

| 层 | 内容 | 复用的 GKD 既有链 |
|---|---|---|
| 原生读 | `globalGroupsJson()`（组清单）+ `globalGroupAppsJson(subsId,groupKey,query,installedApps)`（行宇宙 = 组声明 ∪ ExcludeData 覆写 ∪ 安装目录命中；override 三态 + authorDisabled/nameDisabled 标记）+ 纯函数核心 `buildGlobalGroupAppsJson`（jvmTest 直测） | RawSubscription/RawGlobalGroup/ExcludeData.parse/SubscriptionConfigStore.capture |
| 原生写 | `setGlobalGroupAppJson(subsId,groupKey,appId,action,confirmed)`——**上游 prepare→apply 链**（RuleGroupConfigService.prepare + apply，expected 冲突校验全继承） | RuleSwitchTarget.GlobalApp → exclude 字段（pkg=排除 / !pkg=强制启用 / 键移除=follow——RuleGroupPolicy.getGlobalGroupChecked `.not()` 消费，上游逐字节同源） |
| 桥 | `subsGlobalGroupsJson`（同步 runBridge）+ `subsGlobalGroupAppsJson`（安装目录注入 = AppInfoRepository canonical 快照 v2.1.35 源，零 binder IPC）+ `subsGlobalGroupAppSetAsync`（netCb 异步 + P15 桥线程零阻塞） | 与 subsAppListJson/subsGroupSetAsync 同型 |
| H5 | 「按应用精确开关」卡第三页签「全局组排除」：组列表 → 单组按应用排除编辑面（搜索行 + 三态开关 + 恢复默认 + 作者停用徽标） | sg-row/sc-badge/uiConfirm 既有视觉体系（P7 页内弹窗纪律） |

**P12 同族确认链**（一致性设计）：对「作者已停用/被组名覆盖」应用做**强制启用**时，原生层 prepare 出 GlobalAppEnableWarning → 未确认 → `needConfirm:true` + 警告文案回传 → H5 uiConfirm 弹窗 → confirmed=true 重发才落库（上游 applyRuleSwitchWithConfirmation 的 H5 等价链）。**off/follow 无确认要求**（收敛方向，不越权作者意图）。

### 5.2 实施中发现的两个真实行为（测试驱动发现，非编造）

1. `updateGlobalGroupConfig` 的 **delete-on-default 语义**：配置回到全默认（enable=null+exclude 空+matchAnyApp=null）时配置行删除——follow 断言须接受「行删除」合法终态（GKD 规范语义，保留不动）。
2. **Db 关闭实例跨测试类复用陷阱**：Skip-Ad 的 Db 实例缓存（v8.0.8 B 类）close 后不清 instance；同批两个 DesktopRuntime 测试类在同一 worker JVM 互作时第二个命中「Database is closed」。上游（lazy 同陷阱）同构——非本阶段引入。**处置**：测试结构修正（R3 集成场景并入 SubscriptionAddIntegrationTest 单夹具；新类只留纯函数面）——**零生产代码改动**；生产修复（close 清 instance）属 gkd-db 核心域变更，须五件套另案，不入本阶段。

### 5.3 R3 测试

- jvmTest：`GlobalGroupExcludeTest`（纯函数 7 组断言）+ `SubscriptionAddIntegrationTest` ⑰a-⑰i（组清单/声明面/off 写入=「pkg」/**未确认 needConfirm+零写入**/确认后「!pkg」落库/回读三态/follow 键移除/查询过滤+目录命中/守卫）——全部真断言（exclude 字段逐值比对）。
- H5 E2E：页签切换→组清单→详情声明行+作者停用徽标→off 写入→已排除徽标+恢复默认钮→**作者停用应用 on → 确认弹窗（含警告文案）→ 未确认零写入 → 确认后落库+已强制启用徽标**→follow 清除→返回列表。截图证据：`reports/e2e-v2149-gg-exclude.png` + `e2e-v2149-gg-exclude-detail.png`。

### 5.4 剩余差距（如实）

- R3 真机验证（排除生效于真机广告场景——路线图 E2 真机项）：BLOCKED（真机面板）。
- 上游 RuleExcludeEditorPage 的**源码文本编辑**形态（直接编辑 exclude 原文）：未实施（按需评估——三态 UI 已覆盖主用例，文本编辑为高级面）。
- 路线图其余项（R4/R5/M4/N5/U5/U7/U8）：未在本阶段实施（不为凑数量并行多任务）。

## 6. 自动化测试结果（第九部分·4）

| 命令 | 结果（XML 实收割值） |
|---|---|
| 订阅域批 `li.gkd.app.subscription.*`（内存配方单 worker） | **类=23 tests=165 failures=0 errors=0 skipped=0**（163 基线 + P12 确认闸 1 + R3 纯函数 1） |
| `bash scripts/test-jvmtest-full.sh`（14 批全量分批串行） | **类=122 tests=757 failures=0 errors=0 skipped=0**（755 基线 + 新增 2） |
| H5 E2E（bun server.mjs 真资产注入 + agent-browser） | P12 确认链 9 组 + R3 全局组排除 4 组——**全部断言通过** |
| `bash scripts/check-appjs.sh` | exit 0（语法/执行/符号 14 项/JS 对话框禁令零调用） |
| `node --check` app.js / stub-bridge.js | 双文件通过（bun import 无 DOM 失败为**预存环境条件**——基线 f9f8bc81 同参数同样失败，非本阶段引入；真实执行路径经 bun 服务器+浏览器验证通过） |

**UpdateDownloaderParallelTest 口径**（任务第七部分专项）：本阶段修改**零触及下载域**（git diff 实证——改动面为订阅/桥/H5/测试/文档）。阶段十五的干净基线复现证据（环境性 flaky 归因）保留在案不删不改不降断言；本次全量该用例**通过**（757 全绿含它）——负载敏感环境性口径下的单次通过如实记录，不宣称「已修复」。

## 7. 上游月检结果（第九部分·8 · §F-1 现场执行）

| 项 | 实测（2026-12-20） |
|---|---|
| 上游 HEAD | `301e7e0a2aeb6ede954dcb93dbf53e56ae45a57d`（GET /repos/gkd-kit/gkd/commits/main 现场实查）——与基准**逐字相等，零新提交**（基线后 37 天） |
| 快照完整性 | `.agents/skills/skip-ad-project/references/gkd-snapshot/SHA256SUMS.txt` 全量校验 **1196 文件 0 失败**（现场重跑） |
| 迁移影响 | 上游零变化 → 路线图无新增对照项（非复制历史报告——本日实测） |

## 8. 敏感信息扫描（第九部分·9）

`bash scripts/secret-scan.sh` → **exit 0**：基线已知 4 项（Net.java L2 / check-release-readiness / rotate-app-token / FeedbackUploader——P11/P0-3 在案 WARN 不阻断）持续可见，**新增零命中**（含本阶段全部新代码/新测试/新文档）。APK 内置令牌（gen4 八不）全程零提取/零读取/零探活/零打印/零复制/零落盘/零替代使用；维护 PAT 不写入代码/Git/日志/报告/Issue。

## 9. Debug 签名隔离

**本会话 BLOCKED**（环境）：`assembleGkdDebug` 失败于 `sdk.dir 目录不存在`（沙箱回收后 Android SDK 丢失——与 jvmTest 可跑不冲突，jvmTest 走 JVM 工具链）。androidMain（WebUiBridge）本会话无 SDK 编译验证——已做逐引用人工核（runBridge/netCb/appScope/AppInfoRepository/WebUiState.jsonStr/局部 data class 均为文件内既有模式；发现并修正一处 Array&lt;Any&gt; 类型陷阱）。**签名隔离不受影响的证据**：本阶段 git diff 零触碰 build.gradle.kts/keystore/signing（§§12 前实查）；阶段十五实测的 debug 证书 ≠ 官方基线机制未被任何本阶段改动触及。解锁条件：SDK 重注入后跑 assembleGkdDebug 核验证书 SHA-256。

## 10. Git 提交与远端（第九部分·10/11 · 第八部分）

| 项 | 值 |
|---|---|
| 分支 | `maintenance/stage16-r2-validation-gkd-progress`（自核验 f805f897 创建） |
| 提交策略 | 三提交：代码（P12+R3 原生/桥/H5/样式）/ 测试（jvmTest×3 + E2E 桩 + 截图）/ 报告+矩阵+方案+路线图 |
| 凭据 | **PUSH_BLOCKED（阶段十六当时）→ 阶段十七补推完成（2026-12-20 终值回填）**：阶段十六终态时 `~/.config/skip-ad/gh-token` 不存在、仓库根 `local-gh-token` 不存在、环境变量零命中（三级链全空）。**阶段十七（2026-12-20）用户重注入维护 PAT 后补推**：分支 `maintenance/stage16-r2-validation-gkd-progress` 已推送远端（本地三提交 5dfdaced/ea419111/793fcede 原样在远端，无重做无重写）；推送后重新 fetch——本地 HEAD `793fcede51dd9cd7a453341afbbc1cf2bb2e627d` 与远端 HEAD **逐字相等**；报告/路线图/R2 矩阵/R1 方案/代码/测试/截图经 GitHub contents API 逐文件核验在场（200）；敏感文件（local-gh-token/local-app-token/keystore/adshield.keystore）不在远端树（404）。详见 `STAGE17-DELIVERY-HARDENING-REPORT.md` §2。APK 内置 token 全程零提取/零使用；维护 PAT 不写入代码/Git/日志/报告/Issue |
| 红线 | 无 force push / 无历史重写 / 无签名材料改动 / 不发布 APK / 不抬版本号（2.1.47/97900 未动） |

## 11. BLOCKED / PARTIAL 项汇总（第九部分·12）

| # | 项 | 状态 | 原因/解锁条件 |
|---|---|---|---|
| 1 | R2 真机矩阵 B1-B9 | BLOCKED | 无 adb/SDK/USB 设备——真机面板解锁 |
| 2 | R1 取证执行 | BLOCKED | 同上（方案已交付待执行） |
| 3 | R3 真机验证（排除生效实机场景） | BLOCKED | 同上 |
| 4 | Debug APK 构建+证书核验 | BLOCKED | 沙箱 SDK 丢失——SDK 重注入 |
| 5 | 远端推送 | PUSH_BLOCKED | 三级凭据链全空——用户重注入 `~/.config/skip-ad/gh-token`（或授权 PAT） |
| 6 | R2 路线图状态 | PARTIAL（IMPLEMENTED+AUTOMATED_TESTED，真机待验） | 依 §3 矩阵全过才 COMPLETE |
| 7 | R3 路线图状态 | IMPLEMENTED+AUTOMATED_TESTED，真机待验 | 排除生效真机面待验 |
| 8 | exclude 文本编辑（上游 RuleExcludeEditor 形态） | 未实施 | 低频高级面——按需评估 |
| 9 | Db close-instance 生产修复 | 未实施（登记） | gkd-db 核心域——五件套另案 |
| 10 | ActionLimitReached 专用日志行 | 未实施（登记） | 引擎域变更——五件套另案 |

## 12. 工作区异常记录（开工核验发现）

开工时工作区存在 15 个未暂存删除（upload/反馈上传域 9 个 gkd-app 源文件 + 2 张上传图片 + 4 个 gkd-snapshot 引用文件）——非任何已提交状态（阶段十五以 f805f897 干净收尾），无对应提交、非本阶段任务 → 判定为遗留工作区噪声，`git restore .` 恢复后建分支。**零内容丢失**（全部为被删跟踪文件的恢复，无新增内容被覆盖）。

## 13. 下一阶段建议（第九部分·13）

1. **凭据重注入**（最高优先——当前三级链全空，推送/Issue 答复双 BLOCKED）；重注入后先补推本阶段分支并完成 fetch 六项核验。
2. 真机面板到位后执行：R2 真机矩阵（`docs/testing/R2-REAL-DEVICE-ACCEPTANCE-MATRIX.md` A→B→C）→ 全过才将 U4 标 COMPLETE；R1 取证（`R1-REAL-DEVICE-FORENSIC-PLAN.md`）→ 证据齐后进五件套审批 R1 兼容通道。
3. 下一能力项建议 R5（快照分享——P1，反馈取证闭环）或 M4（深诊断入口——P2），均不依赖真机可先行；R4 检查器面板同批评估。
4. 两项登记的生产改进（Db close-instance、ActionLimitReached 专用行）按五件套流程另案裁决，不入任何「顺手」提交。
5. 上游月检下次会话继续（当前 37 天零漂移；SHA 变化即触发 §F-2 差异报告流程）。

---

## 附：验收 13 问对照

| 验收项 | 真实结果 |
|---|---|
| 阶段十五代码独立核验 | ✅ 完成（§1——远端/树/提交/文件四层核验） |
| P12 确认与启用链审查 | ✅ 完成——发现真实漏洞（硬编码 confirmed 绕过上游确认链） |
| 本阶段实际修复内容 | ✅ v2.1.49 确认链硬化（H5 勾选→桥参数→原生入口闸）+ R3 全局组排除实施 |
| 自动化测试 | ✅ jvmTest 757/757 + H5 E2E 13 组全绿（含预存 flaky 本次通过——如实记录） |
| R2 真机测试 | BLOCKED（矩阵文档交付待执行） |
| R1 真机取证方案 | ✅ 交付（禁改清单全程零触碰） |
| GKD 实际完成+剩余差距 | ✅ R3 IMPLEMENTED+AUTOMATED_TESTED（§5.4 差距如实） |
| 上游月检 | ✅ 现场实测（HEAD 相等/快照 0 失败） |
| 敏感扫描 | ✅ exit 0 新增零命中 |
| Git 提交 | COMMITTED（本地三提交） |
| 远端推送+重新 fetch 核验 | **PUSH_BLOCKED**（凭据三级链全空——不假称已上传） |
| BLOCKED/PARTIAL 项 | §11 十项如实登记 |
| 下一阶段建议 | §13 五条 |
