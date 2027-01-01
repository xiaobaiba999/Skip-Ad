<!-- skip-ad-record:{"schema":2,"type":"engine-log","device":"7fdd7d2f","model":"HONOR REA-AN00","android":"15","sdk":35,"ver":"2.1.47","code":97900,"ch":"72小时自动","at":"2027-01-01T03:11:18Z"} -->

## 0. 批次历史（本设备上传事务日志，最近 1 次）
| 时间 | 版本 | 动作 | 确认消失 | 未命中 | 失败 |
|---|---|---|---|---|---|
| 2027-01-01 11:11 | v2.1.47 | 1 | 0 | 5 | 1 |

## 1. 基本环境
- 应用: 开屏卫士 v2.1.47 (97900) · 通道 gkd
- 设备: HONOR REA-AN00 (HNREA), Android 15 (SDK 35)
- 上传设备号: 7fdd7d2f（安装内稳定随机标识，用于日志归并关联，非硬件标识）
- 引擎状态: 无障碍服务运行中
- 上传时前台应用: 
- 进程本次启动: 无障碍事件 749 · 规则扫描 27 · 拦截总数(累计) 1
- 上传通道: 72小时自动
- 能耗估算: 183 µWh（事件 749×0.22 + 扫描 27×0.72，系数估算非实测）

## 2. 最新触发记录（最多 30 条）
- [01-01 10:37:30] ⚡ 执行动作（驾校一点通极速版 · 开屏广告-全局 · 规则）：clickCenter · 成功 · 检出:/event/fresh/269ms {"kind":"action_performed","message":"⚡ 执行动作（驾校一点通极速版 · 开屏广告-全局 · 规则）：clickCenter · 成功 · 检出:/event/fresh/269ms","actionType":"clickCenter","result":true,"durati… · 🔁点击后广告疑似仍在

## 3. 详细执行记录（引擎日志最近 120 条，时间正序；表内保留最近 1200 条）
- [01-01 10:36:20]⚠️ 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := false，与首页「暂停防护」按钮语义一致）
- [01-01 10:36:20]ℹ️ 🧩 内嵌订阅已启用：id667的GKD订阅🚀（id=667 · 1014 款应用）
- [01-01 10:36:20]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [01-01 10:36:21]ℹ️ 📦 厂商预装应用补充规则已合入本地订阅（批次 v13）：新增 14 款：com.hihonor.cloudmusic、com.hihonor.youku.video、com.hihonor.health、cn.longniu.pages、com.chuange.youjia、com.yxl.medicinemanager、com.zhaopin.social、com.douban.frodo、c
- [01-01 10:36:21]ℹ️ 🛡️ 豆瓣开屏误触治理（#2237）：上游订阅坐标点击组已默认停用，官方安全规则（文本/控件面，无坐标）已合入本地订阅——需要坐标兜底可在订阅页按应用重开
- [01-01 10:36:21]ℹ️ 🛡️ 微信朋友圈误触治理（#2302）：上游订阅朋友圈规则组已默认停用（头像启发式坐标 + 任意页返回键 = 误触源），官方精准版已合入本地订阅（默认关：文字/结构点击 + 隐藏广告标记坐标限 3 次 + 返回键只救广告落地页）——需要朋友圈广告跳过的请在订阅页开启官方组
- [01-01 10:36:21]ℹ️ 🛡️ 拼多多 back 误触治理（#2804）：上游订阅弹窗广告规则组已默认停用（返回键动作挂在首页主框架上——点个人中心被弹回首页的误触源），官方安全版已合入本地订阅（只点结构关闭钮，绝不按返回键）——需要弹窗跳过的请在订阅页开启安全版组
- [01-01 10:36:21]ℹ️ ⏸ 防护已暂停（暂停期间不匹配不点击）
- [01-01 10:36:25]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [01-01 10:36:26]ℹ️ 🔔 发现新版本 v2.1.77（顶部横幅已提示，下载见「版本」页）
- [01-01 10:37:11]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [01-01 10:37:11]ℹ️ ✅ 全局规则组审计：3 组启用、全局规则 4 条——开屏广告-全局链路健康（普通应用由全局组兜底命中）
- [01-01 10:37:12]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [01-01 10:37:12]ℹ️ ⏸️ 扫描未执行（matching_disabled）——引擎闸门拦截，广告不会被处理
- [01-01 10:37:16]⚠️ 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := true，与首页「暂停防护」按钮语义一致）
- [01-01 10:37:26]ℹ️ 🧱 规则未参与评估（com.hihonor.android.launcher）：已停用组[功能类-[不]添加小部件到桌面] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-[不]添加小部件到桌面"],"versionFilteredRules":0,"activityFilteredRules":0}
- [01-01 10:37:30]ℹ️ ⚡ 执行动作（驾校一点通极速版 · 开屏广告-全局 · 规则）：clickCenter · 成功 · 检出:/event/fresh/269ms {"kind":"action_performed","message":"⚡ 执行动作（驾校一点通极速版 · 开屏广告-全局 · 规则）：clickCenter · 成功 · 检出:/event/fresh/269ms","actionType":"clickCenter","result":true,"durati…
- [01-01 10:37:30]⚠️ 🔁 点击后广告疑似仍在（com.jxedt.kms · 开屏广告-全局 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E1-13db9 ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [01-01 10:41:11]❌ ❌ 动作失败（驾校一点通极速版 · 开屏广告-全局 · 规则）：clickCenter · action_failed {"kind":"action_failed","level":2,"message":"❌ 动作失败（驾校一点通极速版 · 开屏广告-全局 · 规则）：clickCenter · action_failed","actionType":"clickCenter","result":false,"durationMs"…
- [01-01 10:41:11]ℹ️ ❔ 跳过结果未确认（com.jxedt.kms · 开屏广告-全局 · 规则）：观察窗内无后续评估证据（页面可能已切换但无规则活动）· E1-13db9 {"eventId":"E1-13db9","appId":"com.jxedt.kms","activityId":"com.jxedt.ui.activitys.GuideActivity","groupName":"开屏广告-全局","ruleName":"","evidence":"none","success…
- [01-01 10:41:11]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.jxedt.kms）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [01-01 10:45:05]ℹ️ ❓ 规则未命中（com.jxedt.kms）：14 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · MatchTimeout×14 ——上传日志可帮我们补规则 {"activityId":"com.jxedt.ui.activitys.GuideActivity","windowStartMs":1798771271466,"scans":14,"statuses":{"MatchTimeout":14},"groups":["订阅667·开屏广告-全局","订阅667·更新…
- [01-01 10:49:15]ℹ️ ❓ 规则未命中（com.jxedt.kms）：19 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×19 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.jxedt.jkfunction.ui.exercise.activity.OrderExerciseActivity","windowStartMs":1798771505162,"scans":19,"statuses":{"not_matched":19},"groups":…
- [01-01 10:49:16]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.jxedt.kms）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [01-01 10:52:30]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.jxedt.kms）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [01-01 10:56:27]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.jxedt.kms）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [01-01 11:00:34]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.jxedt.kms）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [01-01 11:11:18]ℹ️ ❓ 规则未命中（com.tuyoo.ninestudio.csdyapp.bytedance.minigame）：25 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×20 · node_unavailable×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.cocos.game.AppActivity","windowStartMs":1798772699997,"scans":25,"statuses":{"not_matched":20,"node_unavailable":5},"groups":["订阅667·开屏广告-全局"…
- [01-01 11:11:18]ℹ️ ❓ 规则未命中（com.jxedt.kms）：5 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · MatchTimeout×5 ——上传日志可帮我们补规则 {"activityId":"com.jxedt.jkfunction.ui.exercise.activity.OrderExerciseActivity","windowStartMs":1798771755219,"scans":5,"statuses":{"MatchTimeout":5},"groups":[…
- [01-01 11:11:18]ℹ️ ❓ 规则未命中（com.tuyoo.ninestudio.csdyapp.bytedance.minigame）：5 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · MatchTimeout×5 ——上传日志可帮我们补规则 {"activityId":"com.cocos.game.AppActivity","windowStartMs":1798773078392,"scans":5,"statuses":{"MatchTimeout":5},"groups":["订阅667·开屏广告-全局","订阅667·更新提示-全局","订阅66…

## 4. 异常与失败
- [01-01 10:36:20] 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := false，与首页「暂停防护」按钮语义一致）
- [01-01 10:37:16] 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := true，与首页「暂停防护」按钮语义一致）
- [01-01 10:37:30] 🔁 点击后广告疑似仍在（com.jxedt.kms · 开屏广告-全局 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E1-13db9 ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [01-01 10:41:11] ❌ 动作失败（驾校一点通极速版 · 开屏广告-全局 · 规则）：clickCenter · action_failed
- 上次崩溃堆栈: 无

## 5. 统计摘要
- 详细窗口(120 条内): 执行动作 1 · 动作失败 1 · 匹配未命中汇总 5 · 记录共 30 条
- 失败原因链: 规则未参与评估 3 · 点击后广告疑似仍在 1 · 引擎闸门拦截 6
- 跳过结果链: 已确认广告消失 0 · 结果未确认 1（eventId 关联动作行）
- 匹配性能窗口(最近样本): 事件→动作 269/269(n=1) · 事件→首扫 69/1208(n=24) · 动作API耗时 175/175(n=1)（p50/p95, ms）
- 检出通道窗口: 命中 n=1〔event 1〕｜地板补偿派发 10 次
- 应用触发榜: 驾校一点通极速版(com.jxedt.kms) 1 次（动作执行口径，非确认跳过）

## 6. 日志说明
- 采集范围: 详细引擎日志表(上限 1200 条,本次取最近 120 条) + 触发记录表(上限 500 条,本次取 30 条) + 崩溃存档(≤20 份,非删除式读取)
- 统计口径: 「进程本次启动」计数为本次进程生命周期累计;「窗口」指本次上传所取日志条数范围;能耗口径与 7.15.14 一致(系数估算,非实测)
- 失败诊断链: 规则未参与评估(停用/不兼容/版本门槛/页面不适用) · 规则未命中(含首个未命中样本) · 动作失败(细分节点不可见/拒绝点击/手势缺失) · 点击后广告疑似仍在(代理信号) · 引擎闸门拦截
- 跳过结果状态机(v8.1.1): 动作成功后 8s 观察窗内——同规则不再命中或页面切换 → splash_dismissed；无后续证据 → result_unknown；同规则再次命中 → action_no_effect 链。同一 eventId 贯穿动作行与结果行
- 性能口径: p50/p95 为最近 64 个样本的分布，事件→动作为「事件到达→动作完成」粗口径（含排队），扫描→命中为单轮扫描内首个命中耗时
- 口径说明(v8.1.8): 「执行动作/触发/累计触发」= 动作执行成功，不等于广告确认消失；只有「已确认广告消失」才是确认口径（动作行与结果行经 eventId 关联）
- 脱敏说明: 手机号/身份证/邮箱/IPv4 在提交前后双层脱敏;屏幕内容不会上传;订阅与规则数据仅含包名/类名/选择器文本
