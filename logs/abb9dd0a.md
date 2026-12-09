<!-- skip-ad-record:{"schema":2,"type":"engine-log","device":"abb9dd0a","model":"Redmi 22041211AC","android":"14","sdk":34,"ver":"2.1.20","code":91500,"ch":"72小时自动","at":"2026-12-09T13:18:12Z"} -->

## 0. 批次历史（本设备上传事务日志，最近 1 次）
| 时间 | 版本 | 动作 | 确认消失 | 未命中 | 失败 |
|---|---|---|---|---|---|
| 2026-12-09 21:18 | v2.1.20 | 2 | 0 | 18 | 0 |

## 1. 基本环境
- 应用: 开屏卫士 v2.1.20 (91500) · 通道 gkd
- 设备: Redmi 22041211AC (rubens), Android 14 (SDK 34)
- 上传设备号: abb9dd0a（安装内稳定随机标识，用于日志归并关联，非硬件标识）
- 引擎状态: 无障碍服务运行中
- 上传时前台应用: 
- 进程本次启动: 无障碍事件 1272 · 规则扫描 109 · 拦截总数(累计) 3
- 上传通道: 72小时自动
- 能耗估算: 357 µWh（事件 1272×0.22 + 扫描 109×0.72，系数估算非实测）

## 2. 最新触发记录（最多 30 条）
- [12-09 20:51:49] ⚡ 执行动作（systemAdSolution · 开屏广告-全局 · 规则）：clickNode · 成功 {"kind":"action_performed","message":"⚡ 执行动作（systemAdSolution · 开屏广告-全局 · 规则）：clickNode · 成功","actionType":"clickNode","result":true,"durationMs":31,"subsId":66… · ❔结果未确认
- [12-09 19:22:34] ⚡ 执行动作（迅雷 · 开屏广告 · 规则）：clickNode · 成功 {"kind":"action_performed","message":"⚡ 执行动作（迅雷 · 开屏广告 · 规则）：clickNode · 成功","actionType":"clickNode","result":true,"durationMs":149,"subsId":667,"subsVersion":… · ❔结果未确认
- [12-09 07:54:38] andvm(com.lerist.andvm) · 订阅#667 · 组[更新提示-全局] · 规则0 · 结果未记录(旧版数据)

## 3. 详细执行记录（引擎日志最近 120 条，时间正序；表内保留最近 1200 条）
- [12-09 18:54:57]ℹ️ 🧭 应用暂无规则（miui.systemui.plugin）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-09 18:55:04]ℹ️ ⏸️ 扫描未执行（rules_not_alive · org.immomo.tcn.info）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-09 18:56:29]ℹ️ ⏸️ 扫描未执行（rules_not_alive · org.immomo.tcn.info）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-09 18:57:33]ℹ️ ⏸️ 扫描未执行（rules_not_alive · org.immomo.tcn.info）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-09 18:58:40]ℹ️ ⏸️ 扫描未执行（rules_not_alive · org.immomo.tcn.info）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-09 18:58:40]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-09 18:58:44]ℹ️ ❓ 规则未命中（org.immomo.tcn.info）：43 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · query_child_unavailable×4 · not_matched×25 · MatchTimeout×14 · 样本[规则2] ——上传日志可帮我们补规则 {"activityId":"org.telegram.ui.LaunchActivity","windowStartMs":1796813537540,"scans":43,"statuses":{"query_child_unavailable":4,"not_matched":25,"MatchTimeout":…
- [12-09 18:58:52]ℹ️ ❓ 规则未命中（org.immomo.tcn.info）：124 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · query_child_unavailable×27 · not_matched×73 · node_unavailable×24 · 样本[规则2] ——上传日志可帮我们补规则 {"activityId":"org.telegram.ui.LaunchActivity","windowStartMs":1796813924822,"scans":124,"statuses":{"query_child_unavailable":27,"not_matched":73,"node_unavail…
- [12-09 18:59:41]ℹ️ ⏸️ 扫描未执行（rules_not_alive · org.immomo.tcn.info）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-09 19:00:41]ℹ️ ⏸️ 扫描未执行（rules_not_alive · org.immomo.tcn.info）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-09 19:01:59]ℹ️ ⏸️ 扫描未执行（rules_not_alive · org.immomo.tcn.info）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-09 19:03:00]ℹ️ ⏸️ 扫描未执行（rules_not_alive · org.immomo.tcn.info）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-09 19:04:04]ℹ️ ⏸️ 扫描未执行（rules_not_alive · org.immomo.tcn.info）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-09 19:05:04]ℹ️ ⏸️ 扫描未执行（rules_not_alive · org.immomo.tcn.info）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-09 19:06:04]ℹ️ ⏸️ 扫描未执行（rules_not_alive · org.immomo.tcn.info）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-09 19:07:04]ℹ️ ⏸️ 扫描未执行（rules_not_alive · org.immomo.tcn.info）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-09 19:08:44]ℹ️ ⏸️ 扫描未执行（rules_not_alive · org.immomo.tcn.info）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-09 19:10:01]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-09 19:10:02]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-09 19:10:03]⚠️ ⚠️ 订阅更新失败（id=667）：SubscriptionUpdateUrlRequestFailed
- [12-09 19:10:16]ℹ️ ❓ 规则未命中（org.immomo.tcn.info）：120 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×113 · query_child_unavailable×2 · node_unavailable×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"org.telegram.ui.LaunchActivity","windowStartMs":1796814607980,"scans":120,"statuses":{"not_matched":113,"query_child_unavailable":2,"node_unavail…
- [12-09 19:10:21]ℹ️ ⏸️ 扫描未执行（rules_not_alive · org.immomo.tcn.info）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-09 19:10:27]ℹ️ 🧭 应用暂无规则（miui.systemui.plugin）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-09 19:10:29]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-09 19:10:30]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-09 19:11:03]ℹ️ 🧭 应用暂无规则（com.miui.personalassistant）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-09 19:11:03]ℹ️ ❓ 规则未命中（org.immomo.tcn.info）：30 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · node_unavailable×5 · not_matched×20 · MatchTimeout×5 ——上传日志可帮我们补规则 {"activityId":"org.telegram.ui.LaunchActivity","windowStartMs":1796814616257,"scans":30,"statuses":{"node_unavailable":5,"not_matched":20,"MatchTimeout":5},"gro…
- [12-09 19:11:12]ℹ️ ❓ 规则未命中（org.immomo.tcn.info）：63 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×63 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"org.telegram.ui.LaunchActivity","windowStartMs":1796814663999,"scans":63,"statuses":{"not_matched":63},"groups":["订阅667·开屏广告-全局","订阅667·更新提示-全局",…
- [12-09 19:11:20]ℹ️ ❓ 规则未命中（org.immomo.tcn.info）：89 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×64 · query_child_unavailable×20 · node_unavailable×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"org.telegram.ui.LaunchActivity","windowStartMs":1796814672021,"scans":89,"statuses":{"not_matched":64,"query_child_unavailable":20,"node_unavaila…
- [12-09 19:11:31]ℹ️ ❓ 规则未命中（org.immomo.tcn.info）：15 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×10 · MatchTimeout×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"org.telegram.ui.LaunchActivity","windowStartMs":1796814680106,"scans":15,"statuses":{"not_matched":10,"MatchTimeout":5},"groups":["订阅667·开屏广告-全局"…
- [12-09 19:11:39]ℹ️ ❓ 规则未命中（org.immomo.tcn.info）：121 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · query_child_unavailable×11 · not_matched×110 · 样本[规则2] ——上传日志可帮我们补规则 {"activityId":"org.telegram.ui.LaunchActivity","windowStartMs":1796814691626,"scans":121,"statuses":{"query_child_unavailable":11,"not_matched":110},"groups":["…
- [12-09 19:11:55]ℹ️ ⏸️ 扫描未执行（rules_not_alive · org.immomo.tcn.info）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-09 19:12:55]ℹ️ ⏸️ 扫描未执行（rules_not_alive · org.immomo.tcn.info）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-09 19:13:58]ℹ️ ⏸️ 扫描未执行（rules_not_alive · org.immomo.tcn.info）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-09 19:14:58]ℹ️ ⏸️ 扫描未执行（rules_not_alive · org.immomo.tcn.info）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-09 19:15:55]ℹ️ ❓ 规则未命中（org.immomo.tcn.info）：33 轮评估未命中 · 组[订阅667·青少年模式-全局 / 订阅667·开屏广告-全局 / 订阅667·更新提示-全局] · not_matched×19 · query_child_unavailable×4 · MatchTimeout×10 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"org.telegram.ui.LaunchActivity","windowStartMs":1796814699640,"scans":33,"statuses":{"not_matched":19,"query_child_unavailable":4,"MatchTimeout":…
- [12-09 19:16:03]ℹ️ ❓ 规则未命中（org.immomo.tcn.info）：158 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · query_child_unavailable×54 · not_matched×79 · node_unavailable×25 · 样本[规则2] ——上传日志可帮我们补规则 {"activityId":"org.telegram.ui.LaunchActivity","windowStartMs":1796814955849,"scans":158,"statuses":{"query_child_unavailable":54,"not_matched":79,"node_unavail…
- [12-09 19:16:09]ℹ️ ⏸️ 扫描未执行（rules_not_alive · org.immomo.tcn.info）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-09 19:17:20]ℹ️ ⏸️ 扫描未执行（rules_not_alive · org.immomo.tcn.info）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-09 19:17:37]ℹ️ 🧭 应用暂无规则（com.android.browser）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-09 19:17:38]ℹ️ 🧱 规则未参与评估（com.android.browser）：已停用组[局部广告-关闭[个性推荐开启提示]/分段广告-主页信息流广告/局部广告-搜索结果页底部必应推荐卡片 等4组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["局部广告-关闭[个性推荐开启提示]","分段广告-主页信息流广告","局部广告-搜索结果页底部必应推荐卡片","分段广告-小说阅读页面广告"],"versionFilteredRules":0,"activityFilteredRu…
- [12-09 19:17:39]ℹ️ 🧭 应用暂无规则（com.sohu.inputmethod.sogou.xiaomi）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-09 19:18:18]ℹ️ 🧭 应用暂无规则（com.miui.securitycenter）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-09 19:18:18]ℹ️ 🧱 规则未参与评估（com.miui.securitycenter）：已停用组[功能类-USB安装应用,自动点击[继续安装]/功能类-禁止获取定位/功能类-使用返回退出时直接点击[退出] 等10组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-USB安装应用,自动点击[继续安装]","功能类-禁止获取定位","功能类-使用返回退出时直接点击[退出]","功能类-电量已低于20%","功能类-高敏感权限自动确定","功能类-应用信息页-自启动提示","功能类-自动允…
- [12-09 19:22:01]ℹ️ 🧭 应用暂无规则（com.miui.personalassistant）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-09 19:22:22]ℹ️ 🧱 规则未参与评估（com.chinamobile.mcloud）：已停用组[更新提示/全屏广告-弹窗广告/局部广告-悬浮广告 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["更新提示","全屏广告-弹窗广告","局部广告-悬浮广告","全屏广告-请求开启自动备份弹窗","权限提示-通知权限"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-09 19:22:25]ℹ️ 🧭 应用暂无规则（com.quark.browser）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-09 19:22:26]ℹ️ 🧱 规则未参与评估（com.quark.browser）：已停用组[其他-设置默认浏览器提示/更新提示/全屏广告-弹窗广告 等4组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["其他-设置默认浏览器提示","更新提示","全屏广告-弹窗广告","局部广告"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-09 19:22:31]ℹ️ 🧱 规则未参与评估（com.xunlei.downloadprovider）：已停用组[分段广告/全屏广告/更新提示 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告","全屏广告","更新提示","局部广告-卡片广告","权限提示-通知权限"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-09 19:22:34]ℹ️ ⚡ 执行动作（迅雷 · 开屏广告 · 规则）：clickNode · 成功 {"kind":"action_performed","message":"⚡ 执行动作（迅雷 · 开屏广告 · 规则）：clickNode · 成功","actionType":"clickNode","result":true,"durationMs":149,"subsId":667,"subsVersion":…
- [12-09 19:22:35]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.xunlei.downloadprovider）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-09 19:22:47]ℹ️ ❓ 规则未命中（org.immomo.tcn.info）：25 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · query_child_unavailable×6 · not_matched×9 · node_unavailable×5 · MatchTimeout×5 · 样本[规则2] ——上传日志可帮我们补规则 {"activityId":"org.telegram.ui.LaunchActivity","windowStartMs":1796814963869,"scans":25,"statuses":{"query_child_unavailable":6,"not_matched":9,"node_unavailabl…
- [12-09 19:22:47]ℹ️ ❔ 跳过结果未确认（com.xunlei.downloadprovider · 开屏广告 · 规则）：观察窗内无后续评估证据（页面可能已切换但无规则活动）· E1-5eivq {"eventId":"E1-5eivq","appId":"com.xunlei.downloadprovider","activityId":"com.xunlei.downloadprovider.launch.LaunchActivity","groupName":"开屏广告","ruleName":"","e…
- [12-09 19:22:55]ℹ️ ❓ 规则未命中（org.immomo.tcn.info）：94 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · query_child_unavailable×22 · not_matched×59 · node_unavailable×13 · 样本[规则2] ——上传日志可帮我们补规则 {"activityId":"org.telegram.ui.LaunchActivity","windowStartMs":1796815367538,"scans":94,"statuses":{"query_child_unavailable":22,"not_matched":59,"node_unavaila…
- [12-09 19:22:58]ℹ️ ⏸️ 扫描未执行（rules_not_alive · org.immomo.tcn.info）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-09 19:23:58]ℹ️ ⏸️ 扫描未执行（rules_not_alive · org.immomo.tcn.info）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-09 19:24:59]ℹ️ ⏸️ 扫描未执行（rules_not_alive · org.immomo.tcn.info）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-09 19:26:00]ℹ️ ⏸️ 扫描未执行（rules_not_alive · org.immomo.tcn.info）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-09 19:26:47]ℹ️ ❓ 规则未命中（org.immomo.tcn.info）：32 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×27 · query_child_unavailable×5 · 样本[规则1] ——上传日志可帮我们补规则 {"activityId":"org.telegram.ui.LaunchActivity","windowStartMs":1796815588474,"scans":32,"statuses":{"not_matched":27,"query_child_unavailable":5},"groups":["订阅6…
- [12-09 19:26:55]ℹ️ ❓ 规则未命中（org.immomo.tcn.info）：89 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · query_child_unavailable×35 · not_matched×51 · node_unavailable×3 · 样本[规则2] ——上传日志可帮我们补规则 {"activityId":"org.telegram.ui.LaunchActivity","windowStartMs":1796815607653,"scans":89,"statuses":{"query_child_unavailable":35,"not_matched":51,"node_unavaila…
- [12-09 19:27:00]ℹ️ ⏸️ 扫描未执行（rules_not_alive · org.immomo.tcn.info）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-09 19:46:40]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-09 19:46:40]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-09 19:46:43]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-09 19:48:49]ℹ️ 🧭 应用暂无规则（bin.mt.plus）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-09 19:48:50]ℹ️ 🧱 规则未参与评估（bin.mt.plus）：已停用组[更新提示/通知提示-优惠活动弹窗] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["更新提示","通知提示-优惠活动弹窗"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-09 19:48:53]ℹ️ 🧭 应用暂无规则（com.sohu.inputmethod.sogou.xiaomi）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-09 19:50:45]ℹ️ 🧭 应用暂无规则（com.android.browser）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-09 19:50:45]ℹ️ 🧱 规则未参与评估（com.android.browser）：已停用组[局部广告-关闭[个性推荐开启提示]/分段广告-主页信息流广告/局部广告-搜索结果页底部必应推荐卡片 等4组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["局部广告-关闭[个性推荐开启提示]","分段广告-主页信息流广告","局部广告-搜索结果页底部必应推荐卡片","分段广告-小说阅读页面广告"],"versionFilteredRules":0,"activityFilteredRu…
- [12-09 20:16:14]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-09 20:16:14]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-09 20:16:16]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-09 20:23:55]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-09 20:23:55]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-09 20:23:56]⚠️ ⚠️ 订阅更新失败（id=667）：SubscriptionUpdateUrlRequestFailed
- [12-09 20:24:00]ℹ️ 🧭 应用暂无规则（com.android.browser）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-09 20:24:00]ℹ️ 🧱 规则未参与评估（com.android.browser）：已停用组[局部广告-关闭[个性推荐开启提示]/分段广告-主页信息流广告/局部广告-搜索结果页底部必应推荐卡片 等4组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["局部广告-关闭[个性推荐开启提示]","分段广告-主页信息流广告","局部广告-搜索结果页底部必应推荐卡片","分段广告-小说阅读页面广告"],"versionFilteredRules":0,"activityFilteredRu…
- [12-09 20:40:04]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-09 20:48:12]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-09 20:48:13]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-09 20:48:15]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-09 20:48:55]ℹ️ 🧭 应用暂无规则（com.android.browser）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-09 20:48:56]ℹ️ 🧱 规则未参与评估（com.android.browser）：已停用组[局部广告-关闭[个性推荐开启提示]/分段广告-主页信息流广告/局部广告-搜索结果页底部必应推荐卡片 等4组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["局部广告-关闭[个性推荐开启提示]","分段广告-主页信息流广告","局部广告-搜索结果页底部必应推荐卡片","分段广告-小说阅读页面广告"],"versionFilteredRules":0,"activityFilteredRu…
- [12-09 20:49:02]ℹ️ 🧭 应用暂无规则（com.sohu.inputmethod.sogou.xiaomi）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-09 20:50:09]ℹ️ 🧭 应用暂无规则（com.miui.personalassistant）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-09 20:51:33]ℹ️ 🧭 应用暂无规则（bin.mt.plus）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-09 20:51:33]ℹ️ 🧱 规则未参与评估（bin.mt.plus）：已停用组[更新提示/通知提示-优惠活动弹窗] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["更新提示","通知提示-优惠活动弹窗"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-09 20:51:49]ℹ️ ⚡ 执行动作（systemAdSolution · 开屏广告-全局 · 规则）：clickNode · 成功 {"kind":"action_performed","message":"⚡ 执行动作（systemAdSolution · 开屏广告-全局 · 规则）：clickNode · 成功","actionType":"clickNode","result":true,"durationMs":31,"subsId":66…
- [12-09 20:51:52]ℹ️ 🧭 应用暂无规则（com.miui.securitycenter）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-09 20:51:57]ℹ️ ❔ 跳过结果未确认（com.miui.systemAdSolution · 开屏广告-全局 · 规则）：观察窗内无后续评估证据（页面可能已切换但无规则活动）· E1-8la7n {"eventId":"E1-8la7n","appId":"com.miui.systemAdSolution","groupName":"开屏广告-全局","ruleName":"","evidence":"none","successAt":1796820709107,"settleAt":179****7171…
- [12-09 20:52:03]ℹ️ 🧭 应用暂无规则（miui.systemui.plugin）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-09 20:52:30]ℹ️ ❓ 规则未命中（com.tencent.tmgp.dfm）：205 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×205 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.epicgames.ue4.GameActivity","windowStartMs":1796820712670,"scans":205,"statuses":{"not_matched":205},"groups":["订阅667·开屏广告-全局","订阅667·更新提示-全局…
- [12-09 20:52:51]ℹ️ ❓ 规则未命中（com.tencent.tmgp.dfm）：51 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×46 · node_unavailable×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.epicgames.ue4.GameActivity","windowStartMs":1796820750268,"scans":51,"statuses":{"not_matched":46,"node_unavailable":5},"groups":["订阅667·开屏广告…
- [12-09 20:53:20]ℹ️ ❓ 规则未命中（com.tencent.tmgp.dfm）：62 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×57 · node_unavailable×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.epicgames.ue4.GameActivity","windowStartMs":1796820771488,"scans":62,"statuses":{"not_matched":57,"node_unavailable":5},"groups":["订阅667·开屏广告…
- [12-09 20:53:47]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.tmgp.dfm）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-09 20:54:54]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.tmgp.dfm）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-09 20:55:54]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.tmgp.dfm）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-09 20:57:00]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.tmgp.dfm）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-09 20:58:24]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.tmgp.dfm）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-09 20:59:15]ℹ️ 🧭 应用暂无规则（com.sohu.inputmethod.sogou.xiaomi）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-09 20:59:24]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.tmgp.dfm）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-09 21:00:25]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.tmgp.dfm）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-09 21:01:26]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.tmgp.dfm）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-09 21:02:04]ℹ️ 🧭 应用暂无规则（miui.systemui.plugin）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-09 21:02:26]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.tmgp.dfm）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-09 21:03:26]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.tmgp.dfm）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-09 21:04:26]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.tmgp.dfm）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-09 21:05:54]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.tmgp.dfm）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-09 21:07:00]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.tmgp.dfm）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-09 21:08:00]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.tmgp.dfm）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-09 21:08:15]ℹ️ 🧭 应用暂无规则（com.miui.securitycenter）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-09 21:09:14]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.tmgp.dfm）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-09 21:10:27]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.tmgp.dfm）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-09 21:11:27]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.tmgp.dfm）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-09 21:12:33]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.tmgp.dfm）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-09 21:14:00]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.tmgp.dfm）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-09 21:15:18]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.tmgp.dfm）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-09 21:16:22]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.tmgp.dfm）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-09 21:17:25]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.tmgp.dfm）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-09 21:18:12]ℹ️ ❓ 规则未命中（com.tencent.tmgp.dfm）：35 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · node_unavailable×10 · not_matched×20 · MatchTimeout×5 ——上传日志可帮我们补规则 {"activityId":"com.epicgames.ue4.GameActivity","windowStartMs":1796820808793,"scans":35,"statuses":{"node_unavailable":10,"not_matched":20,"MatchTimeout":5},"gr…

## 4. 异常与失败
- [12-09 19:10:03] ⚠️ 订阅更新失败（id=667）：SubscriptionUpdateUrlRequestFailed
- [12-09 20:23:56] ⚠️ 订阅更新失败（id=667）：SubscriptionUpdateUrlRequestFailed
- 上次崩溃堆栈: 无

## 5. 统计摘要
- 详细窗口(120 条内): 执行动作 2 · 动作失败 0 · 匹配未命中汇总 18 · 记录共 120 条
- 失败原因链: 规则未参与评估 17 · 点击后广告疑似仍在 0 · 引擎闸门拦截 48
- 跳过结果链: 已确认广告消失 0 · 结果未确认 2（eventId 关联动作行）
- 匹配性能窗口(最近样本): 事件→动作 16/16(n=1) · 动作API耗时 31/31(n=1)（p50/p95, ms）
- 应用触发榜: systemAdSolution(com.miui.systemAdSolution) 1 次（动作执行口径，非确认跳过）
- 应用触发榜: 迅雷(com.xunlei.downloadprovider) 1 次（动作执行口径，非确认跳过）
- 应用触发榜: andvm(com.lerist.andvm) 1 次（动作执行口径，非确认跳过）

## 6. 日志说明
- 采集范围: 详细引擎日志表(上限 1200 条,本次取最近 120 条) + 触发记录表(上限 500 条,本次取 30 条) + 崩溃存档(≤20 份,非删除式读取)
- 统计口径: 「进程本次启动」计数为本次进程生命周期累计;「窗口」指本次上传所取日志条数范围;能耗口径与 7.15.14 一致(系数估算,非实测)
- 失败诊断链: 规则未参与评估(停用/不兼容/版本门槛/页面不适用) · 规则未命中(含首个未命中样本) · 动作失败(细分节点不可见/拒绝点击/手势缺失) · 点击后广告疑似仍在(代理信号) · 引擎闸门拦截
- 跳过结果状态机(v8.1.1): 动作成功后 8s 观察窗内——同规则不再命中或页面切换 → splash_dismissed；无后续证据 → result_unknown；同规则再次命中 → action_no_effect 链。同一 eventId 贯穿动作行与结果行
- 性能口径: p50/p95 为最近 64 个样本的分布，事件→动作为「事件到达→动作完成」粗口径（含排队），扫描→命中为单轮扫描内首个命中耗时
- 口径说明(v8.1.8): 「执行动作/触发/累计触发」= 动作执行成功，不等于广告确认消失；只有「已确认广告消失」才是确认口径（动作行与结果行经 eventId 关联）
- 脱敏说明: 手机号/身份证/邮箱/IPv4 在提交前后双层脱敏;屏幕内容不会上传;订阅与规则数据仅含包名/类名/选择器文本
