# R1 真机取证方案（actionMaximum 配额与状态机 · 禁改清单在案）

> 建立：2026-12-20（阶段十六）· 状态：**取证准备完成，待真机执行**（REAL_DEVICE_BLOCKED 同口径——沙箱无 adb/无设备）
> 目标：为 R1（「actionMaximum:1 规则无效点击烧完配额后同次开屏内补点不可用」）收集真机证据，**只做调查、实验设计与取证准备，不做任何代码修复**。
> 关联：路线图 §B1-M5 / §E1-R1；本方案不修改 `actionMaximum`、`RuleTransition.Reset`、`ResolvedRule`、`RuleStatus`、`EngineActionEffectTracker`、配额计算与补点核心逻辑（阶段十六明令禁止清单）。

---

## A. 机制基线（2026-12-20 逐文件实核，非记忆转述）

| # | 机制 | 代码锚点（实测） | 语义 |
|---|---|---|---|
| A1 | 配额判定 | `rule/RuleStatus.kt:37` — `maximum != null && count >= maximum → RuleStatus.ActionLimitReached` | 配额耗尽 = 状态门，在**选择器执行前**拦截 |
| A2 | actionMaximum 解析链 | `rule/RuleExecutionParameters.kt:39-74` — rule.actionMaximum ?: actionMaximumKey 所指规则 ?: group.actionMaximum | 键继承可跨规则取值 |
| A3 | 状态门静默性 | `record/EngineSkipOutcomeTracker.kt:117` — 「Cooldown/ActionLimitReached → 状态门拦截（选择器未跑）→ **不是任何证据**」；`record/EngineMatchMissRecorder.kt:182` — match_miss 只在选择器真实跑过（status=="not_matched"）才落 | **ActionLimitReached 当前无专用日志行**——配额耗尽的直接可观测行为零，取证须用间接证据组合（见 C3） |
| A4 | 无效点击判定 | `record/EngineActionEffectTracker.kt:41/102/137` — 点击后 8s 窗 / ≥3 轮命中不消失 → 落 `action_no_effect`（functional 变体 `action_no_effect_fn`）；行携带 eventId 与 `action_performed` 精确关联 | 「动作无效」有专用日志行 |
| A5 | 配额生命周期复位 | `rule/ResolvedRule.kt:199 resetState / :205-210 onActivityTransition` — ResetMatchType.App（isFirstMatchApp）/ Activity / Match（!previouslyMatched）三型 | 复位正确性 = 取证验证点 B3 |
| A6 | 补点链（禁改） | `matching/AndroidMatchHost.kt:506-533` — EngineActionEffectTracker 判定 → Ready+点击系动作 → verify 通道补点（每 (规则,Activity) 至多一次）；`:521` 诊断 entry `retry_no_effect`「scheduled」 | M5 已知边界：actionMaximum:1 规则无效点击烧完配额后 ActionLimitReached 使同次开屏内补点不可用（继承上游语义，非实现缺陷） |
| A7 | 可用日志 kind 全集 | `match_miss`（EngineMatchMissRecorder:254/282）、`rule_filtered`（EngineRuleFilterRecorder:100）、`action_performed`、`action_no_effect`/`action_no_effect_fn`、`splash_dismissed`（EngineSkipOutcomeTracker:229）、`result_unknown`（:251）、`retry_no_effect`（AndroidMatchHost:521）、`subscription_user_added/removed` | H5 触发记录页（简洁）与详细日志页（`WebUiBridge.engineLogDetailJson`）双面可导 |

## B. 五个取证问题（对应任务第四部分四问 + 快照锚定）

### B1. 日志如何区分「规则匹配失败 / 动作无效 / 配额耗尽」

| 状态 | 直接证据 | 证据 kind | 边界说明 |
|---|---|---|---|
| 规则匹配失败 | 选择器真实跑过且未命中 | `match_miss`（status=="not_matched"）+ `rule_filtered`（组级不兼容/停用） | 状态门拦截的评估**不产生** match_miss——两行同现可区分「没跑」vs「跑了没中」 |
| 动作无效 | 点击后 ≥3 轮命中不消失 | `action_no_effect`（eventId 关联到 `action_performed`） | 与「配额耗尽」互斥于同一时间轴：no_effect 先发生、其后评估被门拦截 |
| 配额耗尽 | **无专用行（A3 实核）** | 间接组合：同规则 `action_performed` 计数 == actionMaximum 且后续同开屏窗内评估**既无新 action_performed 也无 match_miss**（选择器没跑=被门拦截）+ 广告仍在（录屏） | 取证结论必须声明「推断链」而非单行日志——这是现状可观测性缺口，是否补专用行属代码变更，**本阶段不做**（记入 E 区遗留） |

### B2. 如何复现「一次动作无效后配额耗尽」

1. 选取 `actionMaximum:1` 的开屏规则（历史实证案例：大麦开屏组——`GlobalRule.kt:48` 注释「『跳过』文案按钮并执行点击（action_no_effect ×14）」）；
2. 真机打开该应用开屏广告，让规则命中并点击但广告未消失（动作无效形态：按钮点中但点击落在不可点区域/广告热区）；
3. 采集：`action_performed`(×1) → 后续评估轮次无 match_miss（门拦截）→ 8s/3 轮后 `action_no_effect` 落库 → 补点 verify 通道评估是否可用（A6 边界：配额已耗尽 → 补点不可用 → 录屏证明广告残留时长）；
4. 对照组：同场景 `actionMaximum≥2` 规则（或手动改订阅测试副本的规则内容——改**订阅内容**不属禁改引擎状态机）验证第二轮点击后成功消失。

### B3. 如何验证配额在正确生命周期复位

- 对 ResetMatchType 三型各取证一次（ResolvedRule:205-210）：
  - `app` 型：杀进程重开同一应用 → 开屏再来 → 首轮评估应可执行动作（配额已随 App 转移复位——isFirstMatchApp）；
  - `activity` 型：同应用切换 Activity（开屏→主页）→ 再触发目标 Activity → 配额复位；
  - `match` 型：目标消失后再现（!previouslyMatched）→ 复位。
- 判据：复位后的第一轮出现新 `action_performed`（eventId 新序号）而非门拦截静默；录屏时间轴与日志时间戳对齐。

### B4. 如何确认「普通节点优先于坐标兜底」

- 取证对象：截图点选三无钮兜底链（SnapshotPickSupport/hitPicks——快照锚定相对坐标，非盲坐标，P13 红线在案）；
- 判据链：①同一广告场景先出现选择器命中的 `action_performed`（普通节点路径）；②仅当三无钮（无文本/无 id/无可选属性）时才出现快照兜底来源的点击记录（触发记录行 detail 区分来源）；③若两者同场，普通节点点击时间戳恒先于兜底；④禁改项核对：无任何 `not_matched` 自动盲点（日志检索 `not_matched` 后无自动点击行尾随）。

### B5. 如何记录智慧岛等特殊场景的实际节点树与点击效果

1. 音量下键拍屏（消费制触发）→ 快照落库；
2. H5 快照树浏览（`snapshotTreeAsync`：深度≤4/子≤12/总≤200/仅可见节点）导出智慧岛区域节点树结构；
3. 同屏录屏（点击前 1s~点击后 3s）记录实际点击坐标与 UI 反应（智慧岛动画/展开/误触形态）；
4. 若发现「三无钮且 hitPicks 三兜底失败」真实高频场景 → 依 N6 前置条件立项（须用户裁决，非本阶段动作）。

## C. 采集清单（真机执行时的证据包）

| # | 通道 | 内容 | 频次 |
|---|---|---|---|
| C1 | H5 触发记录页导出 | 全部 kind 行（A7 全集）含 eventId/detail | 每场景结束即导 |
| C2 | H5 详细引擎日志 | `engineLogDetailJson`（引擎全链路含 `retry_no_effect` 诊断行） | 同上 |
| C3 | adb logcat | 应用进程日志（LogUtils 面——EngineEventLogWriter 失败路径等）+ 诊断 entry | 持续抓取，按场景分段 |
| C4 | 录屏 | B2/B3/B4/B5 全程（含时间戳条）——触发≠跳过成功严格区分（§三 日志真实性） | 全程 |
| C5 | 快照导出 | 每个目标场景拍屏快照（B5 智慧岛必做） | 每场景 ≥1 |
| C6 | 设备信息 | 型号/系统版本/WebView 版本/APK SHA256 | 每台设备一次 |

## D. 禁改清单（本阶段与后续取证期间的硬边界）

`actionMaximum` 语义与默认值、`RuleTransition.Reset`、`ResolvedRule`（含 resetState/onActivityTransition 本体）、`RuleStatus`（含 ActionLimitReached 判定）、`EngineActionEffectTracker`（8s/3 轮判定与 verify 通道）、配额计算与补点核心逻辑——**全部零修改**；复位配额、改变防误触语义、增加自动盲点一律禁止。取证期间如需对照组实验，只能通过**订阅内容副本**（本地自定义规则）构造对照，不触碰引擎。

## E. 遗留（如实登记，不擅自补行）

1. ActionLimitReached 无专用日志行（A3）——取证依赖间接证据组合；是否新增专用事件行属引擎域代码变更，须按五件套审批另案处理。
2. 真机执行本身 REAL_DEVICE_BLOCKED——解锁条件同 R2 矩阵 §E。
3. B2 复现所需「点击落在不可点区域」的形态依赖真实广告素材（大麦开屏历史案例），沙箱不可造。
