# 阶段二十报告：GKD 核心引擎专项修复（STAGE20-CORE-ENGINE-REPAIR-REPORT.md）

> 2026-12-20 · 分支 `maintenance/stage20-gkd-core-engine-repair`（基点 = 阶段十九最终提交 `0d9e08f5`，远端已核实逐字一致）· 版本 2.1.48（98000）
> 用户指令核心：「订阅规则已经开启，但实际广告没有被识别、匹配和跳过」——先审计、再定位、再修复、再测试、最后构建正式签名 APK，本地真机覆盖安装测试，不发版。

## 一、基线与分支

| 项 | 值 | 证据 |
|---|---|---|
| 阶段十九终态 | `0d9e08f5`（本地==远端 `maintenance/stage19-r4-snapshot-inspector` HEAD，git ls-remote 实测逐字相等） | 本会话现场核实（非历史报告认定） |
| main | `63d75c88` 恒未动、父仓库零推送 | git ls-remote 实测 |
| 阶段十九报告/路线图在远端 | STAGE19-R4-SNAPSHOT-INSPECTOR-REPORT.md + GKD-CORE-INTEGRATION-ROADMAP.md 均在 origin 分支树 | git ls-tree 实测 |
| 基线版本 | applicationId `com.zai.adshield` · versionName 2.1.47 · versionCode 97900 | build.gradle.kts + aapt dump 实测 |
| 2.1.47 签名 | 证书 SHA-256 `05ada6e3…86f79`（与历史全部正式版一致）；APK 4,322,537 B / SHA-256 `f0c54eca…c1b387` | latest.json + apksigner 复测 |
| 本阶段分支 | `maintenance/stage20-gkd-core-engine-repair` @ `0d9e08f5` 创建 | git 事务 |

## 二、600 条证据检索（超额完成：1023 条）

- `FEEDBACK-LOG-INDEX.jsonl`（1023 行结构化索引）+ `FEEDBACK-LOG-REVIEW.md`（检索复盘）+ `CORE-ISSUE-CLUSTERING.md`（9 簇聚类）。
- 数据源：Skip-Ad Issues 最新 800 条（#3247→#2443 邻域）+ device-logs 近 7 天活跃 80 台设备信号聚合 + GKD 上游 Issue 85 条 + GKD 上游提交 52 条 + 本仓引擎域提交 2 条 + 已知测试基线 4 条。
- 核心信号总量（80 台/7 天）：**not_matched 4,959 · 已停用组 1,263 · 结果未记录(旧版) 1,582 · clickNode 612 · clickCenter 337 · 已确认广告消失 199 · 结果未确认 71 · 订阅更新失败 4**。

## 三、GKD 核心能力差距矩阵（35 项）

`GKD-CORE-PARITY-MATRIX.md`：**35/35 COMPLETE，0 PARTIAL/MISSING/BROKEN**。引擎核心（gkd-selector 全模块、MatchNodeReader、RuleSelectorMatcher、MatchingRuntime、AppRuleGroupCopy、诊断双文件、A11yEvent、ForegroundTracker、PrivilegeContext、a11y/permission 域、MatchExecutionState、RuleReconciliation、CategoryPolicy）与上游 @`301e7e0a` **逐字节 IDENT**；14 个 DIFF 文件的差异行全部为已登记产品叠加层（功耗地板/自身事件闸/静默重入/特权回退/手势时长/音量键/自愈哨兵）。用户点名六个上游修复全部在场（见矩阵表）。

## 四、七段运行链逐段审计（P0-1 … P0-7）

| 段 | 裁决 | 关键证据（全部本会话现场代码审计） |
|---|---|---|
| P0-1 订阅加载 | **无断点** | App.kt:340 initialize；ensureLocalSubscription enable 拉回（v2.1.3）；ensureEmbeddedSubscriptions 文件修复/择优收敛；subscription_state 引擎日志（空源可见）；订阅更新失败带源地址（v2.1.47）；响应式注册链（invalidationTracker Flow）。 |
| P0-2 规则解析 | **无断点，但发现可见性缺口→FIX-1 根治** | RawSubscriptionParser（上游同源 + SubscriptionPatches 幂等补丁层）；loadErrors 按 id 聚合不静默返回空——但 H5 error 恒空串 + 引擎日志零输出（**唯一实证缺口**，见 §五）。 |
| P0-3 规则注册 | **无断点** | RuleGroupSources.usedSubscriptions（`enable && hasRule` 双闸）→ RuleGroupSummaryBuilder（三层覆写链）→ ruleSummaryFlow → AndroidForegroundState 安装 + retainUnaffectedExecution（升级不中断在跑规则）+ RuleStateSelfHeal（零规则自愈）+ GlobalRuleAudit（全局组缺席哨兵）。本阶段新增注册闸负路径测试。 |
| P0-4 节点匹配 | **无断点** | gkd-selector 模块与上游逐字节 IDENT（全部运算符/属性/数量限制语义）；MatchNodeReader IDENT（含 837a4b9 同步交接修复）；fastQuery 语义上游同源。 |
| P0-5 规则调度 | **无断点** | MatchScheduleMachine/MatchCoordinator（上游+叠加）；A11yEvent IDENT（含 145ba62 确认窗口跳读）；MatchInputs 叠加（稳态地板 1600ms/开屏保护窗/自身事件闸——§五十一红线）；AndroidForegroundState（idChanged/appReentered/ScreenOn/静默>10s 会话重入全量复位矩阵——§五十一.2）。 |
| P0-6 动作执行 | **无断点** | 9 种动作全在（click/clickNode/clickCenter/longClick*/back/none/swipe）；**坐标安全链**：coordinateBoundsFailure 越界拒绝 + node_invisible 派发前校验 + 节点动作优先（Click 先 ClickNode 成功即返）+ 特权失败回退手势（v2.1.43）+ 可靠点击时长 ≥150ms（v2.1.44）；failureKind 分类 taxonomy（node_action_rejected/gesture_unavailable/…）；**无 not_matched 后盲点**——坐标必来自规则配置。 |
| P0-7 状态管理 | **无断点** | actionMaximum/actionCdKey 组内共享（shareCount/shareCooldown）；resetMatch 三态（App/Activity/Match——onActivityTransition）；规则状态经 DB 持久化；服务重启恢复（RuleStateSelfHeal normalize + 保活）；设置归一（enableMatch:=enableAutomator）。 |

**「规则不生效」的实测根因分布**（证据面结论，非代码缺陷）：
1. **作者默认关（C1）**：已停用组信号 1,263 次/80 台/7 天——667 订阅作者默认只开「开屏广告」分类；微信应用级 enable:false（44 组停用实锤）。
2. **规则内容缺口（C2）**：not_matched 4,959 次/80 台/7 天——选择器与现行 App UI 失配（微信朋友圈簇最集中，#3119 日志「订阅规则开启了没用，日志也是未命中」）+ 无规则应用（大麦/read/netdisk/oopz/xiachufang/货拉拉）。
3. **正面锚点（链路真实工作）**：#3119 同设备日志「微信 · 开屏广告-微信小程序 · clickCenter · 成功 · ✅已确认广告消失」——七段链对该场景真实打通；80 台/7 天 199 次已确认广告消失。

## 五、本阶段修复清单（全部带根因→证据→影响→方案→回归五件套）

### FIX-1（P0-2 根治）：单订阅解析失败静默 → 三面可见
- **根因**：`refreshRawSubscriptions` 把解析失败放进 snapshot.loadErrors 后，H5 `subState` 的 error 字段恒空串、引擎日志零输出——仅当**全部**订阅归零时 RuleStateSelfHeal 才可见化；主订阅单独损坏时规则静默缺席。
- **证据**：WebUiState.buildSubJson `sb.append(",\"error\":\"\"")` 硬编码（修复前源码）；#3024（v2.1.45「越更新越拉…微信用不了」设备日志其余应用正常而微信零评估）+ 1023 条证据审计定位。
- **影响范围**：诊断可见性层（不触碰引擎热路径）；H5 首页 + subState 契约 + 引擎日志。
- **方案**：FIX-1a 引擎日志（EngineRateGate 限频 24h/订阅，kind=subscription_parse_failed，带 id/名称/错误摘要/自愈指引；恢复翻转落 subscription_parse 恢复播报）+ FIX-1b subState 新增 parseFailed 数组（仅非空下发——旧客户端零影响）+ FIX-1c H5 首页订阅行 ⚠️ 提示。
- **回归**：SubscriptionParseFailureVisibilityTest（解析失败→日志行→注册闸排除→修复→恢复播报全链断言）+ E2E mock 桥 DOM 断言（⚠️订阅#667 解析失败渲染，截图 `reports/e2e-v2148-parse-failed.png`）。

### FIX-2（构建面）：签名铁闸 `--tests` 过滤值泄漏
- **根因**：Gradle 9.8 的 `startParameter.taskNames` 把 `--tests` 与其值混入任务名列表——含 `bundle/release/build` 子串的测试类名（如 `BundledSubscriptionAssetsTest`）被误判 release-producing，任何带该类过滤的批次整批硬失败（实测复现）。
- **方案**：requestedTasks 三规则清洗（非 '-' 开头 / 不含 '.' / 不含 '*'——真任务名永不被清洗掉）。
- **回归（双向）**：`jvmTest --tests BundledSubscriptionAssetsTest` 恢复 BUILD SUCCESSFUL；`assembleGkdRelease -m` 干跑仍被铁闸拦截（防线未收窄）。

## 六、自动化测试（真实结果）

| 类别 | 结果 |
|---|---|
| 新增 jvmTest | `SubscriptionParseFailureVisibilityTest`（1 用例）+ `CoreEngineChainScenarioTest`（2 用例：七段链端到端 + 未命中负路径）**全绿** |
| 全量 jvmTest（§四十三.3 分批串行纪律） | **122 类分 6 批，6/6 批 PASS**（合计 778 用例含新增 3 用例） |
| 全量单进程口径 | 778 用例 1 失败 = `SubscriptionAddIntegrationTest` "Database is closed"——**既有顺序依赖污染**（jvmTest 单 JVM 复用：ApplicationIntegrationTest ↔ SubscriptionAddIntegrationTest 两类单独连跑同样互踩，实测归因为历史形态，非本版引入；新增类已带反射自愈）。按 §三十六.3 归因记录放行 |
| selector 模块 | `:gkd-selector:jvmTest` BUILD SUCCESSFUL |
| H5 语义闸 | check-appjs.sh 全绿（含 window.confirm 零出现断言） |
| 版本闸 | check-version-record.py 三方一致性通过（「发布中」警告为预期态——本阶段不发版） |
| 敏感扫描 | secret-scan 基线 4 项已知、**新增零命中** |
| E2E | mock 桥 DOM 断言 ⚠️ 解析失败提示渲染（test-mock.html 验证后已删除——纪律） |
| 端到端链分层边界 | JVM 已验：订阅→解析→注册→调度→节点读取→选择器→动作接口（模拟）→状态持久化语义；**Android 平台动作接口（真实无障碍 API/gesture 派发）与 ROM 行为 = 真机面**，见 §九真机清单 |

## 七、正式 Release APK 2.1.48（强制交付项）

| 项 | 值 | 验证方式 |
|---|---|---|
| 构建入口 | `scripts/release-build.sh 2.1.48`（唯一发布构建入口——四闸全过：干净树/HEAD==tag v2.1.48-build/官方凭据链/产物验证） | 脚本输出 |
| 产物路径 | **`/home/z/my-project/download/skip-ad-2.1.48-release.apk`** | 本地交付目录 |
| 大小 | 4,343,061 B（4.34 MB） | stat |
| SHA-256 | `19b116d2bdbfc5d6d36750c3545bc62e24b175082b261f06b654f13bc01801cc` | sha256sum |
| applicationId | `com.zai.adshield`（==2.1.47） | aapt dump badging |
| versionName/Code | 2.1.48（无后缀）/ 98000（>97900） | aapt dump badging |
| minSdk/targetSdk | 26 / 37 | aapt dump badging |
| 签名证书 | V2 Signer SHA-256 `05ada6e3f7a4fc6bf77449611c24f51e1ef4caa0a91a5cdd02c4d877738e6f79`（==官方基线==2.1.47 同证书） | apksigner verify --print-certs 双包对照 |
| 覆盖升级条件 | 同 applicationId + 同签名证书 + 更高 versionCode ✓ | 上述三项交叉 |
| 新代码入包 | classes.dex 含 `subscription_parse_failed` 字符串；assets/www/app.js 含 parseFailed×3 + 2.1.48 + 98000 | strings/unzip -p 实测 |
| 不发布 | 无 tag 推送、无 GitHub Release、无 latest.json 轮换（**update/latest.json 维持 2.1.47**）、不上传任何公开渠道 | 本阶段操作记录 |
| 构建标签 | `v2.1.48-build` 本地 tag（不推送）——APK 溯源锚点 | git tag |

体积专项分析：`APK-SIZE-ANALYSIS.md`（Debug 32.17MB vs Release 4.34MB 的构成拆解——R8 裁剪差 7.4 倍；本轮无新增优化项，全部构成为功能载荷）。

## 八、未解决问题与风险

1. **真机验证 BLOCKED**（无 Android 真机/模拟器在本沙箱）——2.1.48 Release APK 待用户本地覆盖安装测试（§九清单）。
2. **规则内容缺口（C2 簇）非代码可修**：微信朋友圈/大麦/read/netdisk/oopz/xiachufang/货拉拉等需要用户音量下键拍快照反馈（P13 纪律：无快照不猜结构），已随交付说明引导。
3. **作者默认关（C1 簇）**：上游 667 分类默认关语义保留（尊重作者与用户选择）；用户侧已可在「订阅规则分类」开启——v2.1.47 已加订阅删除入口，残余为用户认知面。
4. **JVM 单进程全量的顺序依赖污染**（ApplicationIntegrationTest↔SubscriptionAddIntegrationTest 互踩）：既有历史形态，分批口径全绿；后续可选改造（forkEvery 或统一测试会话管理）非本阶段范围。
5. **GKD 上游零漂移**（@301e7e0a 四查一致）——无可合入的上游新修复。

## 九、真机测试清单（11 项 · 供用户在 2.1.48 上执行；预期结果已给，实测结果留白）

> 安装方式：本地直接安装 `skip-ad-2.1.48-release.apk`（覆盖升级，2.1.47→2.1.48，数据全保留）。安装前建议记录当前版本；安装后首启允许 10s 初始化。

| # | 测试项 | 操作 | 预期结果 |
|---|---|---|---|
| 1 | 覆盖升级 | 直接安装 2.1.48 APK | 安装成功无 -7 报错；版本页显示 v2.1.48（98000）；自定义规则/白名单/订阅数据全保留 |
| 2 | 服务恢复与守护态 | 开无障碍→进卫士首页 | 首页「守护中」；引擎日志显示无障碍服务运行中 |
| 3 | 订阅加载链 | 功能→规则→订阅规则分类 | 667 订阅卡片在场、版本 v667+；本地订阅在场 |
| 4 | 解析失败可见性（本版核心修复） | 无需人为制造（若天然发生即验） | 首页订阅行出现 ⚠️订阅#N 解析失败 + 引擎日志 subscription_parse_failed 行（正常设备应**不出现**——出现即代表该订阅损坏需反馈） |
| 5 | 解析恢复播报 | 若 #4 出现过：等每日订阅更新自愈后复查 | 引擎日志出现「✅ 订阅 #N 解析恢复——规则重新参与评估」 |
| 6 | 开屏跳过（开屏广告分类） | 打开任一常用 App（微博/优酷/酷安） | 开屏广告 1s 内自动跳过；触发记录出现「✅已确认广告消失」 |
| 7 | 已停用组诊断 | 打开微信→看引擎日志 | 「规则未参与评估（com.tencent.mm）：已停用组[44 组]」诊断行在场（这是**预期**——上游作者默认关） |
| 8 | 分类开关生效 | 订阅规则分类→开启「局部广告/分段广告」等分类→回到对应 App | 新开分类的规则组参与评估（停用组清单缩短） |
| 9 | 自定义规则全链 | 功能→规则→自定义规则→新增规则（拍屏选点） | 拍屏→选按钮→保存→目标 App 打开广告被点击跳过 |
| 10 | 动作安全边界 | 观察 7 天误触情况 | 无「点进广告本体」误触（坐标安全链 v2.1.48 无改动，回归观察） |
| 11 | 稳态/功耗回归 | 使用 72h 后看「我的」页能耗估算 | 事件/扫描计数与 2.1.47 同量级（本版未触碰功耗红线代码） |

## 十、Git 持久化与远端核验

- 提交链：`fix(engine)`（代码+测试+版本三元组+gitignore）→ `docs(stage20)`（六报告+路线图回写+CHANGELOG）。
- 敏感信息扫描（提交前）：基线 4 项已知暴露、新增零命中（secret-scan.sh 实测）。
- APK 二进制保留本地交付目录（download/ + artifacts 建议留档），不入 git。
- 推送：`git push origin maintenance/stage20-gkd-core-engine-repair`（凭据 `~/.config/skip-ad/gh-token`）——**已完成并核验**。

**REMOTE_VERIFIED（2026-12-20 推送后回填）**：
- 远端分支名 = `maintenance/stage20-gkd-core-engine-repair` ✓
- 远端 HEAD = `cad222d684b34a200f1bf9800bf2a7d92c85b741` == 本地 HEAD **逐字相等** ✓
- 树哈希 `10161b2241ca4b7ea74a6875b6f3391dfeba7779` 两侧一致 ✓
- 六份报告 + 真机清单均在远端树（git ls-tree 实测）✓
- main = `63d75c88` 恒未动 ✓ · 父仓库零推送 ✓
- 推送后 fetch 复核完成（单引用 fetch 成功、ls-remote 双通道对照）✓

## 十一、完成标准对照表

| 项目 | 状态 |
|---|---|
| 600 条记录检索 | **完成（超额 1023 条：Issues 800+设备日志 80+上游 137+提交 54+测试基线 4；范围与去重如实记录）** |
| GKD 核心差距审计 | **完成（35/35 项逐文件 diff 实证）** |
| 订阅加载 | 审计无断点（FIX 无需） |
| 规则解析 | **修复（FIX-1a/b/c：解析失败可见性三面）** |
| 规则注册 | 审计无断点（新增注册闸负路径测试钉死） |
| 节点匹配 | 审计无断点（selector 引擎与上游逐字节同源） |
| 规则调度 | 审计无断点（含上游确认窗口跳读修复在场） |
| 动作执行 | 审计无断点（坐标安全链/节点优先/失败分类全在） |
| 状态一致性 | 审计无断点（actionMaximum/resetMatch/自愈/归一全在） |
| 自动化测试 | jvmTest 新增 3 用例全绿；全量分批 6/6（778 用例）；单进程口径 1 历史顺序性失败已归因在案 |
| Android 平台测试 | Release 构建四闸全过 + dex/清单/签名/升级链交叉核验；**真机动作接口面待真机清单** |
| 正式 Release APK | **成功（4.34MB · 官方证书 · 98000 · 本地交付 download/skip-ad-2.1.48-release.apk）** |
| 官方签名一致性 | **通过（05ada6e3… == 基线 == 2.1.47）** |
| 覆盖升级兼容性 | **通过（applicationId/证书/versionCode 三条件交叉验证）** |
| APK 体积分析 | **完成（APK-SIZE-ANALYSIS.md：Debug 32.17 vs Release 4.34 构成拆解）** |
| Git 远端持久化 | **REMOTE_VERIFIED**（远端 HEAD == 本地 `cad222d6` 逐字相等 · 树 `10161b22` 两侧一致 · 六报告在远端 · main 未动 · 父仓库零推送） |
| 真机验证 | **BLOCKED（无真机——2.1.48 Release APK 已就绪待用户执行 §九清单）** |

## 十二、诚实边界声明

本阶段证明：**引擎七段链本体与 GKD 上游同源且真实工作**（证据锚点：#3119 设备日志的已确认广告消失记录）。「订阅已开启但广告没跳过」的主量根因是**订阅作者默认关 + 规则内容缺口**（用户侧可开分类/拍屏反馈推动补规则），本阶段把第三个静默面（单订阅解析失败）根治为可见可行动。**不宣称**「规则不生效问题已全部解决」——C1/C2 簇的收敛依赖用户分类开启与快照反馈回流，属于规则内容运营面而非引擎代码面。
