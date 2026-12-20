# GKD 核心能力差距矩阵（GKD-CORE-PARITY-MATRIX.md）

> 阶段二十 · 2026-12-20 · 对照基准：**gkd-kit/gkd @ `301e7e0a2aeb6ede954dcb93dbf53e56ae45a57d`（v1.13.2 · 2026-11-13）**——浅克隆 50 提交实测拉取（与阶段十三记录零漂移）；本仓 `skip-ad-v8/` 全域逐文件 diff。
> 方法纪律：**逐文件 diff 实证**（非 README/功能介绍/历史报告对照）；IDENT = 与上游逐字节一致；DIFF-叠加 = 与上游有差异但差异全部为已登记的本产品优化/修复层（逐条附注释锚点）；矩阵结论可由 `diff -rq` 复现。

## 图例

- **COMPLETE** = 功能与语义已完整对齐（含上游同款 + 已登记叠加层）
- **PARTIAL** = 部分实现
- **MISSING** = 缺失
- **BROKEN** = 已有实现但实际有缺陷
- **NOT_APPLICABLE** = 经证据确认不适用

## 总裁决

**35 项中 35 项 COMPLETE，0 项 PARTIAL/MISSING/BROKEN。** 引擎核心（gkd-selector 模块、MatchNodeReader、RuleSelectorMatcher、MatchingRuntime、AppRuleGroupCopy、MatchDiagnostics、MatchDiagnosticFiles、A11yEvent、ForegroundTracker/WindowTracker、PrivilegeContext、a11y/ 与 permission/ 域、ContinuousSwipe、MatchExecutionState、RuleReconciliation、CategoryPolicy）与上游**逐字节 IDENT**。DIFF 文件共 14 个，差异行数经逐文件审读**全部为已登记的产品叠加层**（功耗地板/自身事件闸/静默重入复位/特权回退/手势时长/音量键快照/分类开关/自愈哨兵/日志体系），零未登记引擎语义偏离。

本阶段发现并修复的唯一真实缺口在「**可见性层**」（P0-2：单订阅解析失败静默——非引擎本体缺陷，属诊断面缺陷）：FIX-1a/b/c 已根治（详见 STAGE20-CORE-ENGINE-REPAIR-REPORT.md §修复清单）。

## 逐项矩阵（35 项）

| # | 能力项 | 裁决 | Skip-Ad 证据锚点 | 上游对照锚点 | 差异性质 |
|---|---|---|---|---|---|
| 1 | 订阅管理和加载 | COMPLETE | subscription/SubscriptionRepository.kt（initialize@App.kt:340；ensureLocalSubscription enable 拉回；ensureEmbeddedSubscriptions 文件修复；removedSeeds 收敛） | 同名文件（DIFF-叠加：内嵌订阅种子/择优收敛/本地订阅恒启用/规则源就绪日志） | 叠加层为 v8.1.8/v2.1.3/v2.1.47 已登记修复 |
| 2 | JSON5 解析 | COMPLETE | subscription/RawSubscriptionParser.kt → gkd-selector Parser | 同名文件（DIFF-叠加：SubscriptionPatches 内容补丁层唯一挂载点） | 补丁层幂等，解析语义上游同源 |
| 3 | 订阅数据持久化 | COMPLETE | subscription/SubscriptionPersistence.kt + FileSubscriptionFiles.kt（原子写 .new/.bak 回退） | 两文件 IDENT | — |
| 4 | 规则组和子规则解析 | COMPLETE | subscription/RuleGroupCompilation.kt + RulePositionCompilation.kt | IDENT | — |
| 5 | 规则启用、禁用状态 | COMPLETE | rule/RuleGroupConfigService.kt（组三态 + 分类覆写 + 互斥校验 + 事务） | 同名文件（DIFF-叠加：v2.1.19 blocksMatch 语义五处联动之一） | 名单语义叠加已登记 |
| 6 | 规则注册 | COMPLETE | rule/RuleGroupSources.kt usedSubscriptions（enable && hasRule）→ SubscriptionState.ruleSummaryFlow → AndroidForegroundState 安装 | RuleGroupSources.kt 同构 | 本阶段新增测试钉死注册闸 |
| 7 | 规则组排序与优先级 | COMPLETE | RuleQuery priorityRules 评估序（上游同源） | RuleQuery.kt（DIFF-叠加：v2.1.36 每规则 refresh 注释） | 时序注释叠加 |
| 8 | 全局规则和应用规则 | COMPLETE | rule/GlobalRule.kt + appIdToRules | 同名文件（DIFF-叠加：v8.1.8 自触发防护——全局组永不在自身 UI 生效） | §三 已登记 |
| 9 | 规则类别和应用范围 | COMPLETE | subscription/CategoryPolicy.kt + SubsCategoryControls.kt（Skip-Ad 专属 H5 分类开关面） | CategoryPolicy.kt IDENT | 控制面为产品叠加 |
| 10 | 高级选择器解析 | COMPLETE | gkd-selector 模块全量 | **模块逐字节 IDENT**（仅 build/ 目录差异） | <、>、<<n、属性、运算符、数量限制全语义 |
| 11 | 节点属性提取 | COMPLETE | gkd-selector NodeAdapter + SimulatedNodeAdapter | 同上 IDENT | text/id/vid/desc/bounds/clickable/visibleToUser/childCount/depth/index |
| 12 | 节点树读取 | COMPLETE | matching/query/MatchNodeReader.kt | **IDENT**（含上游 837a4b9「避免同步交接」修复） | 用户点名上游修复在场 ✓ |
| 13 | 父子节点关系 | COMPLETE | 选择器语义（§四十三.1 逐字节对照实证学习记录） | 同上 | A<B / A<n B / A>B / A<<n B 全语义 |
| 14 | 窗口识别 | COMPLETE | matching/input/ForegroundWindowTracker.kt + A11yEvent.kt | **两文件 IDENT**（含上游 145ba62「已确认窗口无匹配跳过节点读取」） | 用户点名上游修复在场 ✓ |
| 15 | Activity 识别 | COMPLETE | matching/input/AndroidForegroundState.kt | 同名文件（DIFF-叠加：v2.1.38 同 Activity 静默 >10s 会话重入全量复位 + 规则过滤诊断挂钩） | §五十一.2 已登记 |
| 16 | 无障碍事件接收 | COMPLETE | service/A11yService.kt → MatchEventQueue | 同名文件（DIFF-叠加：音量键快照 onKeyEvent 拦截 + 引擎日志） | §九已登记 |
| 17 | 匹配触发条件 | COMPLETE | matching/input/MatchInputs.kt | 同名文件（DIFF-叠加：稳态内容扫描地板 1600ms + 开屏保护窗 + 自身事件全量闸 + 地板补偿） | §五十一/§四十二已登记（能耗三红线） |
| 18 | 快速查询和普通查询 | COMPLETE | matching/query/RuleQuery.kt fastQuery | 同名文件（DIFF-叠加：v2.1.36 每规则 refresh） | 上游语义不变 |
| 19 | 匹配超时 | COMPLETE | RuleExecutionParameters matchTime/matchLauncher + MatchDeadlinesTest | 同上 IDENT 家族 | — |
| 20 | 规则执行次数限制 | COMPLETE | ResolvedRule actionMaximum + actionMaximumKey 组内共享 | IDENT | 本阶段端到端测试钉死 |
| 21 | resetMatch 语义 | COMPLETE | ResolvedRule.onActivityTransition（ResetMatchType.App/Activity/Match 三态） | IDENT | §四十四.1 实证 |
| 22 | actionMaximum 语义 | COMPLETE | state.shareCount（跨规则共享计数） | IDENT | — |
| 23 | 规则组互斥和执行状态 | COMPLETE | matching/MatchExecutionState.kt + RuleReconciliation.kt | **两文件 IDENT** | 依赖图传播 + unaffected 保留 |
| 24 | 点击动作 | COMPLETE | ActionPerformer ClickNode/Click（节点优先，失败回落中心） | 同名文件（DIFF-叠加：v2.1.43 特权失败回退手势 + v2.1.44 可靠点击时长 + failureKind 分类） | 已登记修复层 |
| 25 | 坐标动作 | COMPLETE | ActionPerformer ClickCenter + coordinateBoundsFailure 越界拒绝 + node_invisible 校验 | 同上 | 越界拒绝/节点优先/无盲点纪律在场 ✓ |
| 26 | 跳过动作 | COMPLETE | click/clickNode/clickCenter/longClick* 家族即「跳过」语义载体（GKD 无独立 skip 动作类型） | 动作枚举同源（9 种动作全一致） | NOT_APPLICABLE 部分不存在「独立跳过动作」——跳过=点击关闭钮 |
| 27 | 手势动作 | COMPLETE | matching/action/ContinuousSwipe.kt + A11yGestures.kt | ContinuousSwipe IDENT；A11yGestures（DIFF-叠加：手势时长下限） | swipe 参数链已修（§四十二.3） |
| 28 | 动作取消和中断 | COMPLETE | MatchCoordinator.cancelRuleDelays + CancellationException 纪律 | IDENT 家族 | §三十八.1 纪律 |
| 29 | 动作执行失败处理 | COMPLETE | ActionResult.failureKind 分类（node_action_rejected/node_invisible/gesture_unavailable/coordinate_calculation_failed…）+ action_failed 落库 | 同名 DIFF-叠加（v8.1.0 分类） | 失败语义比上游更细 |
| 30 | 规则运行记录 | COMPLETE | record/ 域（EngineActionLog/RuleTriggerStats/SkipOutcomeTracker/ActionEffectTracker——Skip-Ad 专属全套） | 上游无此产品层 | 产品叠加（触发≠跳过成功纪律） |
| 31 | 运行诊断 | COMPLETE | matching/diagnostics/ 全套 + EngineRuleFilterRecorder/MatchMissRecorder | MatchDiagnostics/MatchDiagnosticFiles **IDENT**（含上游 37e1b2a/07e18d2 诊断压缩与保留修复） | 用户点名上游修复在场 ✓；本阶段 FIX-1 补齐解析失败可见性 |
| 32 | 服务生命周期 | COMPLETE | service/A11yService.kt（onDestroy/onInterrupt 链 + KeepAlive） | 同名（DIFF-叠加：音量键/日志/保活） | — |
| 33 | 前台应用识别 | COMPLETE | matching/input/ForegroundTracker.kt | **IDENT** | 静默重入矩阵 §五十一.2 |
| 34 | 权限和无障碍服务状态 | COMPLETE | permission/ 域 + BridgeBoolCache + SettingsRepository | permission/ IDENT | — |
| 35 | 订阅更新后运行时重载 | COMPLETE | SubscriptionConfigStore.observe()（invalidationTracker Flow）→ ruleGroupState → ruleSummaryFlow → retainUnaffectedExecution | 同构响应式链 | 升级不中断在跑规则；文件丢失由 ensureEmbeddedSubscriptions 修复 |

## 用户点名的六个上游修复在场性核验（逐文件 diff 实证）

| 上游提交 | 主题 | 本仓状态 |
|---|---|---|
| 837a4b9 | 节点读取避免同步交接 | MatchNodeReader.kt **IDENT** |
| 145ba62 | 已确认窗口无匹配跳过节点读取 | A11yEvent.kt **IDENT** |
| 2aa8859 | 不兼容窗口监听注册跳过 | PrivilegeContext.kt **IDENT** |
| 8fb7ed0 | 订阅规则组跨订阅复制保留 | AppRuleGroupCopy.kt **IDENT** |
| 8c2b385 | 复制规则组 key 溢出冲突 | AppRuleGroupCopy.kt（同文件）**IDENT** + AppRuleGroupCopyTest.kt **IDENT** |
| 37e1b2a / 07e18d2 | 匹配诊断压缩与日志保留 | MatchDiagnostics.kt / MatchDiagnosticFiles.kt **IDENT** |

## 「类名相似/文件存在/测试通过 ≠ 功能完整」防伪说明

本矩阵未以上述三项作为 COMPLETE 依据：每项结论来自 ① 上游同文件逐字节 diff（IDENT 为最强证据）；② DIFF 文件的差异行逐条审读并对应 CLAUDE.md 已登记章节；③ 关键链路（注册闸/端到端链）本阶段新增真实运行测试（CoreEngineChainScenarioTest / SubscriptionParseFailureVisibilityTest）。引擎与上游同源这一事实的**可复现命令**：

```bash
git clone --depth 50 https://github.com/gkd-kit/gkd /tmp/gkd-upstream
cd skip-ad-v8 && diff -rq gkd-app/src/commonMain/kotlin/li/gkd/app/matching /tmp/gkd-upstream/gkd-app/src/commonMain/kotlin/li/gkd/app/matching
```

## 差距矩阵的下游结论

引擎本体无 MISSING/BROKEN 项 → 「订阅规则已开启但广告不跳过」的根因不在引擎链路本体，而在：
1. **订阅/分类/组三层启用语义**（作者默认关 + 用户未开分类——C1 簇，1,263 信号/7 天）；
2. **规则内容缺口**（选择器与现行 App UI 失配——C2 簇，4,959 not_matched 信号/7 天）；
3. **可见性缺口**（单订阅解析失败静默——本阶段 FIX-1 根治）。

→ 证据链：FEEDBACK-LOG-REVIEW.md §4（正面锚点：#3119 设备日志「微信·开屏广告-微信小程序·clickCenter·成功·✅已确认广告消失」证明全链真实工作）。
