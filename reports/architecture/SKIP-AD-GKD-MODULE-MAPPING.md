# Skip-Ad ↔ GKD 模块映射与上游同步台账

> 用途：`GKD-CORE-ADOPTION-AND-COORDINATE-ENGINE-ROADMAP.md` 的配套操作文档。任何一轮"同步 GKD 上游"或"触碰引擎层"的工作，开工前必读本台账，完工后更新台账。
> 生成：2026-12-19 · 方法：v8 工作区与上游 v1.13.2 官方 tag 源码全量文件清单比对 + 关键文件 diff 采样（973 vs 907 源文件）。

## 0. 上游基线记录（同步时更新此节）

| 项 | 值 |
|---|---|
| 上游仓库 | https://github.com/gkd-kit/gkd |
| 当前基线版本 | **v1.13.2**（versionCode 102，tag 对应 main HEAD `301e7e0a`，2026-11-13） |
| 基线引入日 | 2026-12-19（本研究轮） |
| 下次审计触发条件 | 上游发布新 tag，或上游 main 出现涉及 gkd-selector / matching / subscription / snapshot / gkd-db 的提交 |
| 审计方法 | 见 §6 命令模板 |

## 1. 全局分叉画像（CODE_EVIDENCE）

| 指标 | 值 |
|---|---|
| 共有源文件 | 904（v8 973 个 vs 上游 907 个） |
| 字节级一致 | **808**（A 类，随上游零成本升级） |
| 有行数差异 | 96（B 类，三方合并热点） |
| 仅 v8 有 | 71（C 类，其中生产代码约 32 + 测试约 39） |
| 仅上游有 | 3（D 类：SubsLinkDialogState / GithubUploadState / SnapshotUploadItem——v8 已删除；其中后两个建议在 P2 阶段搬回，见主报告 §5.3） |
| gkd-selector 模块 | 与上游 src **全部文件 0 内容差异**（含 scripts/ 一致） |

## 2. 逐模块映射表（A/B/C/D 分类）

> 分类定义：A=直接继承（字节/语义一致，直接随上游升级） · B=适配继承（上游文件 + v8 修改，同步需三方合并） · C=Skip-Ad 独有（上游无此文件，同步无冲突） · D=不采用（v8 已删除/替代）。

### 2.1 核心引擎层（上游同步面）

| 模块/文件 | v8 行数 | 上游行数 | 分类 | 同步注意 |
|---|---|---|---|---|
| gkd-selector/src/**（37 文件） | = | = | A | 零成本；上游若改选择器语义直接升级 + matchingRegression 回归 |
| matching/MatchScheduleMachine.kt | 385 | 385 | A | 纯状态机未动 |
| matching/MatchCoordinator.kt | 739 | 731 | B | v8 +8 行（followUp 节拍参数） |
| matching/AndroidMatchHost.kt（androidMain） | 1353 | 1035 | **B（最大热点）** | v8 +318 行：事件消费兜底/能耗延迟埋点/全死闸/稳态地板补偿扫描/调度归因/record 回调接线/补点注册。上游 hunk 交错风险最高，合并时逐 hunk 裁决 |
| matching/input/MatchInputs.kt | 414 | 345 | B | +69 行稳态地板 ContentFloorDeferred（功耗红线，**不得被上游语义回滚**） |
| matching/input/MatchTimingPolicy.kt | 63 | 26 | B | +settledContentFloorMillis=800/settledFollowUpMillis=500——CLAUDE.md §5.9：改时序常数前先 diff 上游 |
| matching/input/ForegroundTracker.kt | 287 | 287 | A | 四证据源仲裁一致 |
| matching/input/AndroidForegroundState.kt | 441 | 386 | B | +55 行静默重入复位（v2.1.38） |
| matching/query/RuleQuery.kt | 150 | 142 | B | +refresh source 注释回源；queryRules 语义与上游一致（真机/模拟树共用） |
| matching/query/RuleSelectorMatcher.kt | = | = | A | 逐字节一致（matches AND 语义经上游对照确认） |
| matching/query/A11yQueryContext.kt | 794 | 769 | B | 节点缓存 TTL 保持上游值（1s/2s）+ bounds 单 Rect 优化 |
| matching/query/MatchNodeReader.kt | 257 | 257 | A | 4 线程限时读 Binder |
| matching/action/ActionPerformer.kt | 426 | 339 | B | +87 行：≥150ms 可靠点击/特权回退手势/node_invisible/failureKind；坐标计算链（calculateActionPosition/position.calc）与上游一致 |
| matching/action/A11yGestures.kt / ContinuousSwipe.kt | 92/97 | 82/97 | B/A | 手势注入一致 |
| matching/GlobalRuleAudit.kt / RuleStateSelfHeal.kt | 77/203 | — | C | 自愈域，不进热路径 |
| rule/ResolvedRule.kt / RuleExecutionState / RuleExecutionParameters / RuleStatus | = | = | A | 状态机/冷却/配额全一致 |
| service/A11yService.kt | 294 | 268 | B | +音量键 onKeyEvent/服务事件落库/审计启动 |
| service/AutomatorServiceSwitching.kt | 253 | 252 | B | 近似一致 |
| priv/（特权体系） | — | — | A/B | UiAutomation/特权 tap 通道结构一致 |

### 2.2 订阅层

| 模块/文件 | v8 | 上游 | 分类 | 同步注意 |
|---|---|---|---|---|
| subscription/RawSubscription.kt / SubscriptionInputParser.kt / SubscriptionEditor.kt / RulePositionCompilation.kt / PositionError.kt | 464/178/311/111/49 | 同 | **A** | 规则编辑四件套零改动——坐标 position 表达式语义随上游 |
| subscription/RawSubscriptionParser.kt | 543 | 541 | B | +SubscriptionPatches 统一出口挂点 |
| subscription/SubscriptionRepository.kt | 984 | 808 | B | +embeddedContents/removedSeeds/种子迁移；更新语义（checkUpdateUrl/id 校验/失败保留）与上游一致 |
| subscription/VendorSplashRules.kt | 1631 | — | C | 官方批次合入（RULES_VERSION=12）；坐标批次 v5→v7 升级链 |
| subscription/EmbeddedSubscriptions.kt | 127 | — | C | 种子 667 + removedSeeds（233/86） |
| subscription/SubscriptionPatches.kt | 172 | — | C | 跨远程更新幂等补丁 |
| subscription/CustomRules.kt / CustomRuleTester.kt | 583/341 | — | C | 自定义规则 + 试一试（引擎同 API） |
| subscription/SubsCategoryControls.kt / SnapshotRulePicks.kt | 634/146 | — | C | H5 分类开关 / 快照点选四档 |
| subscription/SubscriptionDefaults.kt | 20 | 15 | B | v8 内嵌默认 |

### 2.3 快照层

| 模块/文件 | v8 | 上游 | 分类 | 同步注意 |
|---|---|---|---|---|
| snapshot/SnapshotCaptureHost.kt（androidMain） | 380 | 380（265+采集逻辑） | **A** | 字节级一致——快照格式 = GKD 格式的保证 |
| snapshot/SnapshotNodeTree.kt / SnapshotCaptureRepository.kt / SnapshotDirectoryTransaction.kt / SnapshotFileLayout.kt / SnapshotDisplayMode.kt | 115/135/59/66/21 | 同 | A | 一致 |
| snapshot/SnapshotStore.kt | 380 | 341 | B | +MAX_SNAPSHOTS=12 自动限量 + getComplexSnapshot() |
| snapshot/A11ySnapshotTriggers.kt | 422 | 126 | B（重） | +音量下键消费式拍屏 + 拍后回流/常开模式（超越上游；上游广播方案已知双缺陷） |
| snapshot/SnapshotPickSupport.kt / SnapshotTreeRender.kt | 215/103 | — | C | H5 点选与树渲染 |
| ui/upload/GithubUploadState.kt / SnapshotUploadItem.kt | （删除） | 存在 | **D→建议搬回（P2）** | 快照生态互认关键件 |
| network/GithubUploader.kt | （删除/或并入 v8 network） | 207 行量级 | D→建议搬回（P2） | i.gkd.li 上传链 |
| network/inspection/InspectionServer.kt + SubscriptionRoutes.kt | （已移除） | 存在 | D | 桌面 WebTool 联调，维持移除（主报告 §5.3 决策） |

### 2.4 数据与诊断层

| 模块/文件 | v8 | 上游 | 分类 | 同步注意 |
|---|---|---|---|---|
| gkd-db/AppDb.kt | 112（version 20） | 108（19） | B | +EngineEventLog 表；AutoMigration 链延续（新表走 v21） |
| gkd-db/EngineEventLog.kt | 68 | — | C | 引擎事件日志（1200 条保留） |
| gkd-db/其余实体/DAO/RuntimeRecordStore | ≈上游 | — | A/B | 与上游一致或近一致 |
| record/（10 文件） | 170+108+293+129+335+123+37+53+171+179 | 上游仅 2 文件（116+30） | **C** | v8 结果追踪家族——上游无此体系；completed/observed 回调挂接点是唯一耦合面 |
| matching/diagnostics/ | = | = | A | 诊断子系统一致 |
| gkd-a11y-fixture | = | = | A | 测试夹具 |

### 2.5 产品层（不入上游同步面）

| 模块 | v8 文件 | 上游 | 分类 | 说明 |
|---|---|---|---|---|
| H5 桥 | webui/ 6 文件（WebUiBridge ~2541 行） | — | C | 唯一产品面；桥签名变更需同步 E2E 桩 |
| H5 资产 | gkd-android/assets/www/app.js ~7093 行 | — | C | 产品 UI |
| 更新链 | network/UpdateClient 517 / UpdateDownloader ~1377 / MirrorRoutePlanner / NewVersion / UpdateCheckFailures | 27/~—/—/— | C（上游 UpdateClient 仅 27 行被扩展） | v8 多源竞速/记分卡 |
| 反馈链 | FeedbackUploader 507 / FeedbackReplies 417 / upload 包（**工作区 13 个 D 之一，待 P1 恢复**） | — | C | device-logs/extras 生态 |
| Compose 残留 | ui/update/UpdateStatus.kt 等 | 上游同源 | B | 更新弹窗仍 Compose |
| Android 壳 | gkd-android（applicationId com.zai.adshield / a11y_info xml 三件 / REQUEST_INSTALL_PACKAGES 永久保留） | 上游 li.songe.gkd | B | 包名/签名/升级链 v8 专属红线 |

## 3. B 类文件同步操作规程（每次上游合并执行）

1. 台账核对：先查本表 §2.1–§2.5 中该文件的"同步注意"栏，明确 v8 自有修改点。
2. 逐 hunk 裁决：`diff -u upstream/<file> v8/<file>`，每个 hunk 标注 [v8-keep] / [upstream-take] / [conflict-裁决]。
3. 红线检查：功耗三红线（MatchInputs/MatchTimingPolicy 的稳态地板/合并窗口）**不得被上游默认值覆盖**；补点/观测回调**不得丢失**。
4. 回归：`:gkd-app:matchingRegression`（强制 --rerun-tasks）+ subscription 域分批串行。
5. 更新台账：hunk 裁决结果回写本表（文件行数/同步注意）。

## 4. C 类文件"上游修复不丢失"核对单

C 类文件与上游无同名冲突，但**上游可能新增同能力文件**（例：上游未来实现"点击无效补点"）。每次上游审计时对 v8 C 类能力清单做一次"上游是否已有等价物"检查：

| v8 自有能力 | 上游等价物 | 若上游实现的处置 |
|---|---|---|
| record/ 结果追踪（splash_dismissed/action_no_effect） | 无 | 评估是否采纳上游方案；保留则登记差异 |
| 无效点击补点（4012fc9） | 无 | 同上 |
| 音量下键消费式拍屏 | 无（上游仍是广播） | v8 领先，不回退 |
| 快照点选建规则四档 | 无（上游走 WebTool） | v8 领先；若上游 App 内补齐则对齐上游 |
| VendorSplashRules 批次治理 | 无 | v8 独有生态位（上游无内置订阅） |
| removedSeeds | 无 | 同上 |
| 引擎自愈（审计/哨兵） | 无 | 同上 |

## 5. 上游基线更新记录（追加式）

| 日期 | 上游版本 | 审计结论 | 执行人/轮次 |
|---|---|---|---|
| 2026-12-19 | v1.13.2 / 301e7e0a | 首次建档：A 808 / B 96 / C 71 / D 3；gkd-selector 零差异；分叉距离小，同步收益高 | 本研究轮 |

## 6. 差异扫描命令模板（审计用）

```bash
# 1. 获取上游最新 tag 源码（浅 tarball，不克隆历史）
curl -sL -o /tmp/gkd.tar.gz "https://codeload.github.com/gkd-kit/gkd/tar.gz/refs/tags/<TAG>"
mkdir -p /tmp/gkd-upstream && tar -xzf /tmp/gkd.tar.gz -C /tmp/gkd-upstream --strip-components=1

# 2. 结构级差异清单（-q 只列文件）
diff -rq /tmp/gkd-upstream/gkd-app/src /home/z/my-project/Skip-Ad/skip-ad-v8/gkd-app/src | sort > /tmp/upstream-diff-rq.txt
diff -rq /tmp/gkd-upstream/gkd-selector/src /home/z/my-project/Skip-Ad/skip-ad-v8/gkd-selector/src
diff -rq /tmp/gkd-upstream/gkd-db/src /home/z/my-project/Skip-Ad/skip-ad-v8/gkd-db/src

# 3. B 类热点文件逐 hunk 审查（每次同步必查五个热点）
for f in matching/AndroidMatchHost.kt matching/input/MatchTimingPolicy.kt \
         matching/input/MatchInputs.kt matching/action/ActionPerformer.kt \
         snapshot/A11ySnapshotTriggers.kt; do
  diff -u "/tmp/gkd-upstream/gkd-app/src/androidMain/kotlin/li/gkd/app/$f" \
          "/home/z/my-project/Skip-Ad/skip-ad-v8/gkd-app/src/androidMain/kotlin/li/gkd/app/$f"
done

# 4. 台账更新：行数采样对照
#    （对照表见本文件 §2，逐项 wc -l 复核）
```

> 本台账是本轮唯一新增配套文档（与主报告 `GKD-CORE-ADOPTION-AND-COORDINATE-ENGINE-ROADMAP.md` 同批交付）。台账中"v8 行数"基于 2026-12-19 本地工作区实测；上游行数基于 v1.13.2 官方 tag 源码实测。
