<!-- skip-ad-record:{"schema":2,"type":"engine-log","device":"c08f8eba","model":"vivo V2244A","android":"14","sdk":34,"ver":"2.1.49","code":98100,"ch":"72小时自动","at":"2026-12-26T17:23:10Z"} -->

## 0. 批次历史（本设备上传事务日志，最近 1 次）
| 时间 | 版本 | 动作 | 确认消失 | 未命中 | 失败 |
|---|---|---|---|---|---|
| 2026-12-27 01:23 | v2.1.49 | 1 | 0 | 12 | 0 |

## 1. 基本环境
- 应用: 开屏卫士 v2.1.49 (98100) · 通道 gkd
- 设备: vivo V2244A (PD2244), Android 14 (SDK 34)
- 上传设备号: c08f8eba（安装内稳定随机标识，用于日志归并关联，非硬件标识）
- 引擎状态: 无障碍服务运行中
- 上传时前台应用: 
- 进程本次启动: 无障碍事件 991 · 规则扫描 821 · 拦截总数(累计) 1
- 上传通道: 72小时自动
- 能耗估算: 809 µWh（事件 991×0.22 + 扫描 821×0.72，系数估算非实测）

## 2. 最新触发记录（最多 30 条）
- [12-27 00:54:51] ⚡ 执行动作（腾讯视频 · 开屏广告 · 规则）：clickCenter · 成功 · 检出:/verify/fresh/265ms {"kind":"action_performed","message":"⚡ 执行动作（腾讯视频 · 开屏广告 · 规则）：clickCenter · 成功 · 检出:/verify/fresh/265ms","actionType":"clickCenter","result":true,"durationMs":… · 🔁点击后广告疑似仍在

## 3. 详细执行记录（引擎日志最近 120 条，时间正序；表内保留最近 1200 条）
- [12-27 00:53:10]⚠️ 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := false，与首页「暂停防护」按钮语义一致）
- [12-27 00:53:10]ℹ️ 🧩 内嵌订阅已启用：id667的GKD订阅🚀（id=667 · 1014 款应用）
- [12-27 00:53:10]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-27 00:53:10]ℹ️ 📦 厂商预装应用补充规则已合入本地订阅（批次 v13）：新增 14 款：com.hihonor.cloudmusic、com.hihonor.youku.video、com.hihonor.health、cn.longniu.pages、com.chuange.youjia、com.yxl.medicinemanager、com.zhaopin.social、com.douban.frodo、c
- [12-27 00:53:10]ℹ️ 🛡️ 豆瓣开屏误触治理（#2237）：上游订阅坐标点击组已默认停用，官方安全规则（文本/控件面，无坐标）已合入本地订阅——需要坐标兜底可在订阅页按应用重开
- [12-27 00:53:10]ℹ️ 🛡️ 微信朋友圈误触治理（#2302）：上游订阅朋友圈规则组已默认停用（头像启发式坐标 + 任意页返回键 = 误触源），官方精准版已合入本地订阅（默认关：文字/结构点击 + 隐藏广告标记坐标限 3 次 + 返回键只救广告落地页）——需要朋友圈广告跳过的请在订阅页开启官方组
- [12-27 00:53:10]ℹ️ 🛡️ 拼多多 back 误触治理（#2804）：上游订阅弹窗广告规则组已默认停用（返回键动作挂在首页主框架上——点个人中心被弹回首页的误触源），官方安全版已合入本地订阅（只点结构关闭钮，绝不按返回键）——需要弹窗跳过的请在订阅页开启安全版组
- [12-27 00:53:14]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-27 00:53:23]ℹ️ ⏸ 防护已暂停（暂停期间不匹配不点击）
- [12-27 00:53:27]ℹ️ 🔔 发现新版本 v2.1.77（顶部横幅已提示，下载见「版本」页）
- [12-27 00:54:08]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-27 00:54:08]ℹ️ ✅ 全局规则组审计：3 组启用、全局规则 4 条——开屏广告-全局链路健康（普通应用由全局组兜底命中）
- [12-27 00:54:08]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-27 00:54:08]ℹ️ ⏸️ 扫描未执行（matching_disabled）——引擎闸门拦截，广告不会被处理
- [12-27 00:54:13]⚠️ 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := true，与首页「暂停防护」按钮语义一致）
- [12-27 00:54:49]ℹ️ 🧱 规则未参与评估（com.tencent.qqlive）：已停用组[更新提示/分段广告-卡片广告/全屏广告-视频播放时的广告 等8组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["更新提示","分段广告-卡片广告","全屏广告-视频播放时的广告","全屏广告-弹窗广告","权限提示-通知权限","局部广告-卡片广告","局部广告-悬浮广告","评价提示-视频播放界面的评价悬浮窗"],"versionFilte…
- [12-27 00:54:51]ℹ️ ⚡ 执行动作（腾讯视频 · 开屏广告 · 规则）：clickCenter · 成功 · 检出:/verify/fresh/265ms {"kind":"action_performed","message":"⚡ 执行动作（腾讯视频 · 开屏广告 · 规则）：clickCenter · 成功 · 检出:/verify/fresh/265ms","actionType":"clickCenter","result":true,"durationMs":…
- [12-27 00:54:52]⚠️ 🔁 点击后广告疑似仍在（com.tencent.qqlive · 开屏广告 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E1-2rgcf ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-27 00:54:59]ℹ️ ❔ 跳过结果未确认（com.tencent.qqlive · 开屏广告 · 规则）：观察窗内无后续评估证据（页面可能已切换但无规则活动）· E1-2rgcf {"eventId":"E1-2rgcf","appId":"com.tencent.qqlive","activityId":"com.tencent.qqlive.ona.activity.SplashHomeActivity","groupName":"开屏广告","ruleName":"","evidence"…
- [12-27 00:55:00]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.qqlive）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 00:55:19]ℹ️ ❓ 规则未命中（com.tencent.qqlive）：68 轮评估未命中 · 组[订阅667·开屏广告 / 订阅667·青少年模式-全局] · not_matched×68 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.tencent.qqlive.kmm.reward.activity.QAdNewRewardPortraitActivity","windowStartMs":1798304110994,"scans":68,"statuses":{"not_matched":68},"grou…
- [12-27 00:55:43]ℹ️ ❓ 规则未命中（com.tencent.qqlive）：11 轮评估未命中 · 组[订阅667·开屏广告 / 订阅667·青少年模式-全局] · not_matched×9 · MatchTimeout×2 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.tencent.qqlive.kmm.reward.activity.QAdNewRewardPortraitActivity","windowStartMs":1798304119444,"scans":11,"statuses":{"not_matched":9,"MatchT…
- [12-27 00:55:51]ℹ️ ❓ 规则未命中（com.tencent.qqlive）：63 轮评估未命中 · 组[订阅667·开屏广告 / 订阅667·青少年模式-全局] · not_matched×63 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.tencent.qqlive.kmm.reward.activity.QAdNewRewardPortraitActivity","windowStartMs":1798304143577,"scans":63,"statuses":{"not_matched":63},"grou…
- [12-27 00:55:59]ℹ️ 🧱 规则未参与评估（com.sankuai.meituan）：已停用组[更新提示/全屏广告-弹窗广告/评价提示-订单调查弹窗 等11组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["更新提示","全屏广告-弹窗广告","评价提示-订单调查弹窗","局部广告-悬浮广告","权限提示-定位权限","权限提示-通知权限","全屏广告-新人返场特惠","全屏广告-视频页弹窗广告","功能类-付款后自动点击完成","局部…
- [12-27 00:56:10]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.sankuai.meituan）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 00:56:20]ℹ️ 🧭 应用暂无规则（com.vivo.upslide）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-27 00:56:26]ℹ️ ❓ 规则未命中（com.sankuai.meituan）：32 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×32 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.sankuai.meituan.mbc.dsp.DspActivity","windowStartMs":1798304159041,"scans":32,"statuses":{"not_matched":32},"groups":["订阅667·开屏广告"],"sampleRu…
- [12-27 00:56:34]ℹ️ 🧭 应用暂无规则（com.vivo.hybrid）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-27 00:56:34]ℹ️ ❓ 规则未命中（com.sankuai.meituan）：114 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×114 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.meituan.android.growth.activity.GrowthWebActivity","windowStartMs":1798304186122,"scans":114,"statuses":{"not_matched":114},"groups":["订阅667·…
- [12-27 00:57:12]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.qqlive）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 00:58:13]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.qqlive）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 01:00:13]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.qqlive）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 01:03:27]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.qqlive）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 01:04:27]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.qqlive）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 01:09:17]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.qqlive）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 01:12:37]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.qqlive）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 01:12:56]ℹ️ 🧭 应用暂无规则（com.vivo.upslide）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-27 01:12:56]ℹ️ 🧭 应用暂无规则（com.vivo.card）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-27 01:12:56]ℹ️ 🧱 规则未参与评估（com.vivo.upslide）：已停用组[功能类-交互池-微信扫码] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-交互池-微信扫码"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-27 01:13:03]ℹ️ 🧱 规则未参与评估（com.ss.android.ugc.aweme）：已停用组[局部广告/更新提示-关闭更新弹窗/功能类-自动[查看原图] 等30组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["局部广告","更新提示-关闭更新弹窗","功能类-自动[查看原图]","权限提示-通知权限","功能类-自动勾选原图","其他-休息提醒","全屏广告-小组件弹窗","全屏广告","权限提示-录音权限","权限提示-通讯录权限","…
- [12-27 01:13:11]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme）：88 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×88 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.main.MainActivity","windowStartMs":1798305183307,"scans":88,"statuses":{"not_matched":88},"groups":["订阅667·开屏广告"],"sampl…
- [12-27 01:13:13]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 01:14:12]ℹ️ 🧱 规则未参与评估（com.tencent.qqlive）：已停用组[更新提示/分段广告-卡片广告/全屏广告-视频播放时的广告 等8组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["更新提示","分段广告-卡片广告","全屏广告-视频播放时的广告","全屏广告-弹窗广告","权限提示-通知权限","局部广告-卡片广告","局部广告-悬浮广告","评价提示-视频播放界面的评价悬浮窗"],"versionFilte…
- [12-27 01:14:12]ℹ️ ❓ 规则未命中（com.tencent.qqlive）：491 轮评估未命中（节流汇总：10 窗口同款 · 自 1798304151869） · 组[订阅667·青少年模式-全局 / 订阅667·开屏广告] · not_matched×479 · MatchTimeout×6 · node_unavailable×6 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.tencent.qqlive.ona.browser.AdFullPageH5Activity","windowStartMs":1798304151869,"scans":491,"statuses":{"not_matched":479,"MatchTimeout":6,"no…
- [12-27 01:14:24]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.qqlive）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 01:15:51]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.qqlive）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 01:19:40]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.qqlive）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 01:20:51]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.qqlive）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 01:22:53]ℹ️ 🧭 应用暂无规则（com.vivo.systemuiplugin）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-27 01:23:01]ℹ️ ❓ 规则未命中（com.tencent.qqlive）：258 轮评估未命中（节流汇总：5 窗口同款 · 自 1798305252884） · 组[订阅667·开屏广告 / 订阅667·青少年模式-全局] · not_matched×239 · node_unavailable×15 · MatchTimeout×4 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.tencent.qqlive.kmm.VideoDetailKmmActivityBk","windowStartMs":1798305252884,"scans":258,"statuses":{"not_matched":239,"node_unavailable":15,"M…
- [12-27 01:23:09]ℹ️ ❓ 规则未命中（com.tencent.qqlive）：10 轮评估未命中（节流汇总：1 窗口同款 · 自 1798305781425） · 组[订阅667·青少年模式-全局 / 订阅667·开屏广告] · node_unavailable×2 · not_matched×6 · MatchTimeout×2 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.tencent.qqlive.kmm.VideoDetailKmmActivityBk","windowStartMs":1798305781425,"scans":10,"statuses":{"node_unavailable":2,"not_matched":6,"Match…
- [12-27 01:23:09]ℹ️ ❓ 规则未命中（com.vivo.appfilter）：100 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×80 · node_unavailable×20 · 样本[规则0] ——上传日志可帮我们补规则 {"windowStartMs":1798304138444,"scans":100,"statuses":{"not_matched":80,"node_unavailable":20},"groups":["订阅667·开屏广告-全局","订阅667·更新提示-全局","订阅667·青少年模式-全局"],"samp…
- [12-27 01:23:09]ℹ️ ❓ 规则未命中（com.sankuai.meituan）：1 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×1 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.meituan.android.growth.activity.GrowthWebActivity","windowStartMs":1798304194573,"scans":1,"statuses":{"not_matched":1},"groups":["订阅667·开屏广告…
- [12-27 01:23:09]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme）：5 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.main.MainActivity","windowStartMs":1798305191940,"scans":5,"statuses":{"not_matched":5},"groups":["订阅667·开屏广告"],"sampleR…

## 4. 异常与失败
- [12-27 00:53:10] 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := false，与首页「暂停防护」按钮语义一致）
- [12-27 00:54:13] 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := true，与首页「暂停防护」按钮语义一致）
- [12-27 00:54:52] 🔁 点击后广告疑似仍在（com.tencent.qqlive · 开屏广告 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E1-2rgcf ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- 上次崩溃堆栈: 无

## 5. 统计摘要
- 详细窗口(120 条内): 执行动作 1 · 动作失败 0 · 匹配未命中汇总 12 · 记录共 54 条
- 失败原因链: 规则未参与评估 7 · 点击后广告疑似仍在 1 · 引擎闸门拦截 15
- 跳过结果链: 已确认广告消失 0 · 结果未确认 1（eventId 关联动作行）
- 匹配性能窗口(最近样本): 事件→动作 265/265(n=1) · 事件→首扫 2186/8693(n=64) · 动作API耗时 171/171(n=1)（p50/p95, ms）
- 检出通道窗口: 命中 n=1〔verify 1〕｜地板补偿派发 288 次
- 应用触发榜: 腾讯视频(com.tencent.qqlive) 1 次（动作执行口径，非确认跳过）

## 6. 日志说明
- 采集范围: 详细引擎日志表(上限 1200 条,本次取最近 120 条) + 触发记录表(上限 500 条,本次取 30 条) + 崩溃存档(≤20 份,非删除式读取)
- 统计口径: 「进程本次启动」计数为本次进程生命周期累计;「窗口」指本次上传所取日志条数范围;能耗口径与 7.15.14 一致(系数估算,非实测)
- 失败诊断链: 规则未参与评估(停用/不兼容/版本门槛/页面不适用) · 规则未命中(含首个未命中样本) · 动作失败(细分节点不可见/拒绝点击/手势缺失) · 点击后广告疑似仍在(代理信号) · 引擎闸门拦截
- 跳过结果状态机(v8.1.1): 动作成功后 8s 观察窗内——同规则不再命中或页面切换 → splash_dismissed；无后续证据 → result_unknown；同规则再次命中 → action_no_effect 链。同一 eventId 贯穿动作行与结果行
- 性能口径: p50/p95 为最近 64 个样本的分布，事件→动作为「事件到达→动作完成」粗口径（含排队），扫描→命中为单轮扫描内首个命中耗时
- 口径说明(v8.1.8): 「执行动作/触发/累计触发」= 动作执行成功，不等于广告确认消失；只有「已确认广告消失」才是确认口径（动作行与结果行经 eventId 关联）
- 脱敏说明: 手机号/身份证/邮箱/IPv4 在提交前后双层脱敏;屏幕内容不会上传;订阅与规则数据仅含包名/类名/选择器文本
