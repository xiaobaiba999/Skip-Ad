<!-- skip-ad-record:{"schema":2,"type":"engine-log","device":"4bcaea07","model":"HONOR PTP-AN00","android":"17","sdk":37,"ver":"2.1.19","code":91400,"ch":"72小时自动","at":"2026-12-07T15:02:42Z"} -->

## 0. 批次历史（本设备上传事务日志，最近 1 次）
| 时间 | 版本 | 动作 | 确认消失 | 未命中 | 失败 |
|---|---|---|---|---|---|
| 2026-12-07 23:02 | v2.1.19 | 3 | 3 | 21 | 0 |

## 1. 基本环境
- 应用: 开屏卫士 v2.1.19 (91400) · 通道 gkd
- 设备: HONOR PTP-AN00 (HNPLP), Android 17 (SDK 37)
- 上传设备号: 4bcaea07（安装内稳定随机标识，用于日志归并关联，非硬件标识）
- 引擎状态: 无障碍服务运行中
- 上传时前台应用: 
- 进程本次启动: 无障碍事件 3339 · 规则扫描 1014 · 拦截总数(累计) 3
- 上传通道: 72小时自动
- 能耗估算: 1464 µWh（事件 3339×0.22 + 扫描 1014×0.72，系数估算非实测）

## 2. 最新触发记录（最多 30 条）
- [12-07 22:54:35] ⚡ 执行动作（酷安 · 开屏广告 · 规则）：clickNode · 成功 {"kind":"action_performed","message":"⚡ 执行动作（酷安 · 开屏广告 · 规则）：clickNode · 成功","actionType":"clickNode","result":true,"durationMs":9,"subsId":667,"subsVersion":65… · 🔁点击后广告疑似仍在
- [12-07 22:54:35] ⚡ 执行动作（酷安 · 开屏广告 · 规则）：clickNode · 成功 {"kind":"action_performed","message":"⚡ 执行动作（酷安 · 开屏广告 · 规则）：clickNode · 成功","actionType":"clickNode","result":true,"durationMs":10,"subsId":667,"subsVersion":6… · 🔁点击后广告疑似仍在
- [12-07 22:36:51] ⚡ 执行动作（酷安 · 开屏广告 · 规则）：clickNode · 成功 {"kind":"action_performed","message":"⚡ 执行动作（酷安 · 开屏广告 · 规则）：clickNode · 成功","actionType":"clickNode","result":true,"durationMs":11,"subsId":667,"subsVersion":6… · 🔁点击后广告疑似仍在

## 3. 详细执行记录（引擎日志最近 120 条，时间正序；表内保留最近 1200 条）
- [12-07 22:32:42]ℹ️ 🧩 内嵌订阅已启用：id667的GKD订阅🚀（id=667 · 1014 款应用）
- [12-07 22:32:42]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-07 22:32:42]ℹ️ 📦 厂商预装应用补充规则已合入本地订阅（批次 v4）：新增 8 款：com.hihonor.cloudmusic、com.hihonor.youku.video、com.hihonor.health、cn.longniu.pages、com.chuange.youjia、com.yxl.medicinemanager、com.zhaopin.social、com.douban.frodo——可在
- [12-07 22:32:42]ℹ️ 🛡️ 豆瓣开屏误触治理（#2237）：上游订阅坐标点击组已默认停用，官方安全规则（文本/控件面，无坐标）已合入本地订阅——需要坐标兜底可在订阅页按应用重开
- [12-07 22:32:47]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-07 22:34:18]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-07 22:34:18]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-07 22:34:31]ℹ️ 🧭 应用暂无规则（com.hihonor.systemmanager）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-07 22:34:31]ℹ️ 🧱 规则未参与评估（com.hihonor.systemmanager）：已停用组[功能类-自动禁止应用跳转] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动禁止应用跳转"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-07 22:34:35]ℹ️ 🧭 应用暂无规则（com.baidu.input_hihonor）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-07 22:35:12]ℹ️ 🧱 规则未参与评估（com.hihonor.android.launcher）：已停用组[功能类-[不]添加小部件到桌面] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-[不]添加小部件到桌面"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-07 22:35:16]ℹ️ 🧭 应用暂无规则（com.hihonor.android.totemweather）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-07 22:35:22]ℹ️ 🧱 规则未参与评估（com.coolapk.market）：已停用组[分段广告-信息流广告/更新提示/权限提示-通知权限 等7组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-信息流广告","更新提示","权限提示-通知权限","局部广告-[大家还下载了]应用推荐","局部广告-信息流广告","功能类-自动保存原图","功能类-消息已读自动[确定]"],"versionFilteredRules…
- [12-07 22:35:34]ℹ️ ❓ 规则未命中（com.coolapk.market）：124 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×124 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.coolapk.market.view.webview.WebViewActivity","windowStartMs":1796654122087,"scans":124,"statuses":{"not_matched":124},"groups":["订阅667·开屏广告"]…
- [12-07 22:35:42]ℹ️ 🧱 规则未参与评估（com.tencent.mm）：已停用组[分段广告-朋友圈广告/功能类-微信设备快捷登录/功能类-自动授权登录 等45组] · 当前页面(LauncherUI)不适用规则 2 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-朋友圈广告","功能类-微信设备快捷登录","功能类-自动授权登录","功能类-微信读书网页版扫码登录自动授权","功能类-自动领取红包","功能类-自动[关闭]已抢完的红包","功能类-自动[选中]发送原图","功能类-…
- [12-07 22:36:17]ℹ️ 🧱 规则未参与评估（com.hihonor.cloudmusic）：已停用组[分段广告-推荐页卡片广告/全屏广告-弹窗广告] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-推荐页卡片广告","全屏广告-弹窗广告"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-07 22:36:27]ℹ️ 🧱 规则未参与评估（com.xiaomi.smarthome）：已停用组[局部广告-卡片广告/更新提示-设备固件升级提示弹窗/局部广告-顶部横幅] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["局部广告-卡片广告","更新提示-设备固件升级提示弹窗","局部广告-顶部横幅"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-07 22:36:35]ℹ️ ❓ 规则未命中（com.xiaomi.smarthome）：106 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·青少年模式-全局] · not_matched×104 · query_child_unavailable×2 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.xiaomi.smarthome.SmartHomeMainActivity","windowStartMs":1796654187838,"scans":106,"statuses":{"not_matched":104,"query_child_unavailable":2},…
- [12-07 22:36:38]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.xiaomi.smarthome）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-07 22:36:46]ℹ️ ❓ 规则未命中（com.xiaomi.smarthome）：32 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·青少年模式-全局] · node_unavailable×4 · not_matched×24 · MatchTimeout×4 ——上传日志可帮我们补规则 {"activityId":"com.xiaomi.smarthome.framework.plugin.rn.PluginRNActivity","windowStartMs":1796654195871,"scans":32,"statuses":{"node_unavailable":4,"not_matched…
- [12-07 22:36:49]ℹ️ ❓ 规则未命中（com.coolapk.market）：40 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×40 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.coolapk.market.view.main.MainActivity","windowStartMs":1796654134016,"scans":40,"statuses":{"not_matched":40},"groups":["订阅667·开屏广告"],"sample…
- [12-07 22:36:51]ℹ️ ⚡ 执行动作（酷安 · 开屏广告 · 规则）：clickNode · 成功 {"kind":"action_performed","message":"⚡ 执行动作（酷安 · 开屏广告 · 规则）：clickNode · 成功","actionType":"clickNode","result":true,"durationMs":11,"subsId":667,"subsVersion":6…
- [12-07 22:36:51]⚠️ 🔁 点击后广告疑似仍在（com.coolapk.market · 开屏广告 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E1-9clnj ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-07 22:37:03]ℹ️ ✅ 跳过结果确认（com.coolapk.market · 开屏广告 · 规则）：页面切换 · 12057ms 内取得证据 · E1-9clnj {"eventId":"E1-9clnj","appId":"com.coolapk.market","activityId":"com.coolapk.market.view.main.MainActivity","groupName":"开屏广告","ruleName":"","evidence":"页面切换","…
- [12-07 22:37:51]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.coolapk.market）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-07 22:38:55]ℹ️ ❓ 规则未命中（com.xiaomi.smarthome）：12 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·青少年模式-全局] · not_matched×12 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.xiaomi.mico.tool.embedded.activity.CommonWebActivity","windowStartMs":1796654206769,"scans":12,"statuses":{"not_matched":12},"groups":["订阅667…
- [12-07 22:39:03]ℹ️ ❓ 规则未命中（com.xiaomi.smarthome）：204 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·青少年模式-全局] · not_matched×192 · node_unavailable×12 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.xiaomi.mico.tool.embedded.activity.CommonWebActivity","windowStartMs":1796654335727,"scans":204,"statuses":{"not_matched":192,"node_unavailab…
- [12-07 22:39:21]ℹ️ ❓ 规则未命中（com.coolapk.market）：172 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×168 · node_unavailable×4 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.coolapk.market.view.search.SuperSearchActivity","windowStartMs":1796654223544,"scans":172,"statuses":{"not_matched":168,"node_unavailable":4}…
- [12-07 22:39:32]ℹ️ ❓ 规则未命中（com.hihonor.cloudmusic）：5 轮评估未命中 · 组[本地·开屏广告] · not_matched×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.netease.cloudmusic.activity.MainActivity","windowStartMs":1796654177535,"scans":5,"statuses":{"not_matched":5},"groups":["本地·开屏广告"],"sampleRu…
- [12-07 22:39:45]ℹ️ 🧱 规则未参与评估（com.hihonor.android.totemweather）：已停用组[局部广告-底部卡片广告/分段广告-卡片广告] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["局部广告-底部卡片广告","分段广告-卡片广告"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-07 22:39:59]ℹ️ ❓ 规则未命中（com.hihonor.baidu.browser）：24 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×23 · node_unavailable×1 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.baidu.browser.search.LightSearchActivity","windowStartMs":1796654202463,"scans":24,"statuses":{"not_matched":23,"node_unavailable":1},"groups…
- [12-07 22:40:09]ℹ️ ❓ 规则未命中（com.hihonor.baidu.browser）：27 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×25 · node_unavailable×2 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.baidu.browser.search.LightSearchActivity","windowStartMs":1796654399932,"scans":27,"statuses":{"not_matched":25,"node_unavailable":2},"groups…
- [12-07 22:40:18]ℹ️ ❓ 规则未命中（com.hihonor.baidu.browser）：27 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×25 · node_unavailable×2 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.baidu.browser.search.LightSearchActivity","windowStartMs":1796654409215,"scans":27,"statuses":{"not_matched":25,"node_unavailable":2},"groups…
- [12-07 22:40:27]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.hihonor.baidu.browser）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-07 22:41:30]ℹ️ ❓ 规则未命中（com.xiaomi.smarthome）：36 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·青少年模式-全局] · not_matched×24 · node_unavailable×8 · MatchTimeout×4 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.xiaomi.mico.tool.embedded.activity.CommonWebActivity","windowStartMs":1796654343903,"scans":36,"statuses":{"not_matched":24,"node_unavailable…
- [12-07 22:41:56]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.hihonor.baidu.browser）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-07 22:42:58]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.hihonor.baidu.browser）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-07 22:43:26]ℹ️ ❓ 规则未命中（com.hihonor.cloudmusic）：41 轮评估未命中 · 组[本地·开屏广告] · not_matched×40 · node_unavailable×1 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.netease.cloudmusic.activity.MainActivity","windowStartMs":1796654372353,"scans":41,"statuses":{"not_matched":40,"node_unavailable":1},"groups…
- [12-07 22:44:00]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.hihonor.baidu.browser）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-07 22:44:43]ℹ️ 🧭 应用暂无规则（com.baidu.input_hihonor）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-07 22:45:12]ℹ️ ❓ 规则未命中（com.hihonor.cloudmusic）：16 轮评估未命中 · 组[本地·开屏广告] · not_matched×16 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.netease.cloudmusic.activity.MainActivity","windowStartMs":1796654606290,"scans":16,"statuses":{"not_matched":16},"groups":["本地·开屏广告"],"sample…
- [12-07 22:45:14]ℹ️ 🧱 规则未参与评估（com.hihonor.android.launcher）：已停用组[功能类-[不]添加小部件到桌面] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-[不]添加小部件到桌面"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-07 22:45:22]ℹ️ 🧭 应用暂无规则（com.hihonor.hiboard）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-07 22:46:21]ℹ️ 🧱 规则未参与评估（com.hihonor.cloudmusic）：已停用组[分段广告-推荐页卡片广告/全屏广告-弹窗广告] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-推荐页卡片广告","全屏广告-弹窗广告"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-07 22:47:04]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.hihonor.cloudmusic）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-07 22:48:11]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.hihonor.cloudmusic）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-07 22:49:18]ℹ️ 🧱 规则未参与评估（com.ss.android.ugc.aweme.lite）：已停用组[更新提示/功能类-功能体验邀请弹窗/局部广告-打招呼表情 等13组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["更新提示","功能类-功能体验邀请弹窗","局部广告-打招呼表情","全屏广告-朋友推荐弹窗","权限提示-通知权限","功能类-选择图片时自动勾选原图","全屏广告","全屏广告-添加桌面小组件","功能类-刷到推广视频时[上滑]…
- [12-07 22:49:27]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme.lite）：138 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·青少年模式-全局] · not_matched×123 · node_unavailable×7 · query_child_unavailable×8 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.main.MainActivity","windowStartMs":1796654958749,"scans":138,"statuses":{"not_matched":123,"node_unavailable":7,"query_c…
- [12-07 22:49:31]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme.lite）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-07 22:50:36]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme.lite）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-07 22:51:37]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme.lite）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-07 22:52:39]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme.lite）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-07 22:53:42]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme.lite）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-07 22:54:35]ℹ️ 🧱 规则未参与评估（com.coolapk.market）：已停用组[分段广告-信息流广告/更新提示/权限提示-通知权限 等7组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-信息流广告","更新提示","权限提示-通知权限","局部广告-[大家还下载了]应用推荐","局部广告-信息流广告","功能类-自动保存原图","功能类-消息已读自动[确定]"],"versionFilteredRules…
- [12-07 22:54:35]ℹ️ ⚡ 执行动作（酷安 · 开屏广告 · 规则）：clickNode · 成功 {"kind":"action_performed","message":"⚡ 执行动作（酷安 · 开屏广告 · 规则）：clickNode · 成功","actionType":"clickNode","result":true,"durationMs":10,"subsId":667,"subsVersion":6…
- [12-07 22:54:35]ℹ️ ⚡ 执行动作（酷安 · 开屏广告 · 规则）：clickNode · 成功 {"kind":"action_performed","message":"⚡ 执行动作（酷安 · 开屏广告 · 规则）：clickNode · 成功","actionType":"clickNode","result":true,"durationMs":9,"subsId":667,"subsVersion":65…
- [12-07 22:54:36]⚠️ 🔁 点击后广告疑似仍在（com.coolapk.market · 开屏广告 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E2-9zew1 ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-07 22:54:36]⚠️ 🔁 点击后广告疑似仍在（com.coolapk.market · 开屏广告 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E3-9zexu ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-07 22:54:44]ℹ️ ✅ 跳过结果确认（com.coolapk.market · 开屏广告 · 规则）：页面切换 · 8961ms 内取得证据 · E2-9zew1 {"eventId":"E2-9zew1","appId":"com.coolapk.market","activityId":"com.coolapk.market.view.main.MainActivity","groupName":"开屏广告","ruleName":"","evidence":"页面切换","…
- [12-07 22:54:44]ℹ️ ✅ 跳过结果确认（com.coolapk.market · 开屏广告 · 规则）：页面切换 · 8896ms 内取得证据 · E3-9zexu {"eventId":"E3-9zexu","appId":"com.coolapk.market","activityId":"com.coolapk.market.view.main.MainActivity","groupName":"开屏广告","ruleName":"","evidence":"页面切换","…
- [12-07 22:54:55]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.coolapk.market）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-07 22:56:17]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.coolapk.market）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-07 22:57:29]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.coolapk.market）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-07 22:58:53]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.coolapk.market）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-07 23:00:00]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.coolapk.market）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-07 23:00:35]ℹ️ 🧭 应用暂无规则（com.hihonor.assistant）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-07 23:00:35]ℹ️ 🧱 规则未参与评估（com.hihonor.android.launcher）：已停用组[功能类-[不]添加小部件到桌面] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-[不]添加小部件到桌面"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-07 23:01:35]ℹ️ 🧭 应用暂无规则（com.baidu.input_hihonor）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-07 23:02:35]ℹ️ ❓ 规则未命中（com.coolapk.market）：112 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×108 · node_unavailable×4 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.coolapk.market.view.webview.WebViewActivity","windowStartMs":1796655747572,"scans":112,"statuses":{"not_matched":108,"node_unavailable":4},"g…
- [12-07 23:02:39]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.coolapk.market）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-07 23:02:42]ℹ️ ❓ 规则未命中（com.hihonor.cloudmusic）：246 轮评估未命中（节流汇总：5 窗口同款 · 自 1796654712393） · 组[本地·开屏广告] · not_matched×246 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.netease.cloudmusic.activity.MainActivity","windowStartMs":1796654712393,"scans":246,"statuses":{"not_matched":246},"groups":["本地·开屏广告"],"samp…
- [12-07 23:02:42]ℹ️ ❓ 规则未命中（com.xiaomi.smarthome）：505 轮评估未命中（节流汇总：6 窗口同款 · 自 1796654490309） · 组[订阅667·开屏广告-全局 / 订阅667·青少年模式-全局] · not_matched×437 · node_unavailable×56 · MatchTimeout×12 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.xiaomi.mico.tool.embedded.activity.CommonWebActivity","windowStartMs":1796654490309,"scans":505,"statuses":{"not_matched":437,"node_unavailab…
- [12-07 23:02:42]ℹ️ ❓ 规则未命中（com.hihonor.baidu.browser）：160 轮评估未命中（节流汇总：9 窗口同款 · 自 1796654418273） · 组[订阅667·开屏广告] · not_matched×156 · node_unavailable×4 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.baidu.browser.search.LightSearchActivity","windowStartMs":1796654418273,"scans":160,"statuses":{"not_matched":156,"node_unavailable":4},"grou…
- [12-07 23:02:42]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme.lite）：40 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·青少年模式-全局] · query_child_unavailable×2 · not_matched×31 · MatchTimeout×7 · 样本[规则2] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.main.MainActivity","windowStartMs":1796654967080,"scans":40,"statuses":{"query_child_unavailable":2,"not_matched":31,"Ma…
- [12-07 23:02:42]ℹ️ ❓ 规则未命中（com.coolapk.market）：24 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×24 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.coolapk.market.view.search.SuperSearchResultActivity","windowStartMs":1796655755963,"scans":24,"statuses":{"not_matched":24},"groups":["订阅667…

## 4. 异常与失败
- [12-07 22:36:51] 🔁 点击后广告疑似仍在（com.coolapk.market · 开屏广告 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E1-9clnj ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-07 22:54:36] 🔁 点击后广告疑似仍在（com.coolapk.market · 开屏广告 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E2-9zew1 ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-07 22:54:36] 🔁 点击后广告疑似仍在（com.coolapk.market · 开屏广告 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E3-9zexu ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- 上次崩溃堆栈: 无

## 5. 统计摘要
- 详细窗口(120 条内): 执行动作 3 · 动作失败 0 · 匹配未命中汇总 21 · 记录共 75 条
- 失败原因链: 规则未参与评估 14 · 点击后广告疑似仍在 3 · 引擎闸门拦截 19
- 跳过结果链: 已确认广告消失 3 · 结果未确认 0（eventId 关联动作行）
- 匹配性能窗口(最近样本): 事件→动作 0/0(n=3) · 动作API耗时 10/10(n=3)（p50/p95, ms）
- 应用触发榜: 酷安(com.coolapk.market) 3 次（动作执行口径，非确认跳过）

## 6. 日志说明
- 采集范围: 详细引擎日志表(上限 1200 条,本次取最近 120 条) + 触发记录表(上限 500 条,本次取 30 条) + 崩溃存档(≤20 份,非删除式读取)
- 统计口径: 「进程本次启动」计数为本次进程生命周期累计;「窗口」指本次上传所取日志条数范围;能耗口径与 7.15.14 一致(系数估算,非实测)
- 失败诊断链: 规则未参与评估(停用/不兼容/版本门槛/页面不适用) · 规则未命中(含首个未命中样本) · 动作失败(细分节点不可见/拒绝点击/手势缺失) · 点击后广告疑似仍在(代理信号) · 引擎闸门拦截
- 跳过结果状态机(v8.1.1): 动作成功后 8s 观察窗内——同规则不再命中或页面切换 → splash_dismissed；无后续证据 → result_unknown；同规则再次命中 → action_no_effect 链。同一 eventId 贯穿动作行与结果行
- 性能口径: p50/p95 为最近 64 个样本的分布，事件→动作为「事件到达→动作完成」粗口径（含排队），扫描→命中为单轮扫描内首个命中耗时
- 口径说明(v8.1.8): 「执行动作/触发/累计触发」= 动作执行成功，不等于广告确认消失；只有「已确认广告消失」才是确认口径（动作行与结果行经 eventId 关联）
- 脱敏说明: 手机号/身份证/邮箱/IPv4 在提交前后双层脱敏;屏幕内容不会上传;订阅与规则数据仅含包名/类名/选择器文本
