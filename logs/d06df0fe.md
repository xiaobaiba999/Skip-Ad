<!-- skip-ad-record:{"schema":2,"type":"engine-log","device":"d06df0fe","model":"Xiaomi 24129PN74C","android":"17","sdk":37,"ver":"2.1.19","code":91400,"ch":"72小时自动","at":"2026-12-07T14:50:36Z"} -->

## 0. 批次历史（本设备上传事务日志，最近 1 次）
| 时间 | 版本 | 动作 | 确认消失 | 未命中 | 失败 |
|---|---|---|---|---|---|
| 2026-12-07 22:50 | v2.1.19 | 3 | 1 | 8 | 0 |

## 1. 基本环境
- 应用: 开屏卫士 v2.1.19 (91400) · 通道 gkd
- 设备: Xiaomi 24129PN74C (dada), Android 17 (SDK 37)
- 上传设备号: d06df0fe（安装内稳定随机标识，用于日志归并关联，非硬件标识）
- 引擎状态: 无障碍服务运行中
- 上传时前台应用: 
- 进程本次启动: 无障碍事件 1332 · 规则扫描 308 · 拦截总数(累计) 3
- 上传通道: 72小时自动
- 能耗估算: 514 µWh（事件 1332×0.22 + 扫描 308×0.72，系数估算非实测）

## 2. 最新触发记录（最多 30 条）
- [12-07 22:25:29] ⚡ 执行动作（NGA玩家社区 · 开屏广告 · 规则）：clickNode · 成功 {"kind":"action_performed","message":"⚡ 执行动作（NGA玩家社区 · 开屏广告 · 规则）：clickNode · 成功","actionType":"clickNode","result":true,"durationMs":7,"subsId":667,"subsVersio… · ✅已确认广告消失
- [12-07 22:25:10] ⚡ 执行动作（知乎 · 开屏广告 · 规则）：clickNode · 成功 {"kind":"action_performed","message":"⚡ 执行动作（知乎 · 开屏广告 · 规则）：clickNode · 成功","actionType":"clickNode","result":true,"durationMs":39,"subsId":667,"subsVersion":6… · ❔结果未确认
- [12-07 22:24:29] ⚡ 执行动作（知乎 · 开屏广告 · 规则）：clickNode · 成功 {"kind":"action_performed","message":"⚡ 执行动作（知乎 · 开屏广告 · 规则）：clickNode · 成功","actionType":"clickNode","result":true,"durationMs":47,"subsId":667,"subsVersion":6… · ❔结果未确认

## 3. 详细执行记录（引擎日志最近 120 条，时间正序；表内保留最近 1200 条）
- [12-07 22:20:36]ℹ️ 🧩 内嵌订阅已启用：id667的GKD订阅🚀（id=667 · 1014 款应用）
- [12-07 22:20:36]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-07 22:20:37]ℹ️ 📦 厂商预装应用补充规则已合入本地订阅（批次 v4）：新增 8 款：com.hihonor.cloudmusic、com.hihonor.youku.video、com.hihonor.health、cn.longniu.pages、com.chuange.youjia、com.yxl.medicinemanager、com.zhaopin.social、com.douban.frodo——可在
- [12-07 22:20:37]ℹ️ 🛡️ 豆瓣开屏误触治理（#2237）：上游订阅坐标点击组已默认停用，官方安全规则（文本/控件面，无坐标）已合入本地订阅——需要坐标兜底可在订阅页按应用重开
- [12-07 22:20:38]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-07 22:21:32]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-07 22:21:32]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-07 22:21:37]ℹ️ 🧭 应用暂无规则（com.miui.securitycenter）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-07 22:21:37]ℹ️ 🧱 规则未参与评估（com.miui.securitycenter）：已停用组[功能类-USB安装应用,自动点击[继续安装]/功能类-禁止获取定位/功能类-使用返回退出时直接点击[退出] 等10组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-USB安装应用,自动点击[继续安装]","功能类-禁止获取定位","功能类-使用返回退出时直接点击[退出]","功能类-电量已低于20%","功能类-高敏感权限自动确定","功能类-应用信息页-自启动提示","功能类-自动允…
- [12-07 22:22:03]ℹ️ 🧭 应用暂无规则（com.android.browser）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-07 22:22:04]ℹ️ 🧱 规则未参与评估（com.android.browser）：已停用组[局部广告-关闭[个性推荐开启提示]/分段广告-主页信息流广告/局部广告-搜索结果页底部必应推荐卡片 等4组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["局部广告-关闭[个性推荐开启提示]","分段广告-主页信息流广告","局部广告-搜索结果页底部必应推荐卡片","分段广告-小说阅读页面广告"],"versionFilteredRules":0,"activityFilteredRu…
- [12-07 22:22:07]ℹ️ 🧭 应用暂无规则（com.android.quicksearchbox）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-07 22:22:07]ℹ️ 🧭 应用暂无规则（com.miui.personalassistant）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-07 22:22:17]ℹ️ ⚙️ 订阅自动同步 → 关
- [12-07 22:22:18]ℹ️ ⚙️ 订阅自动同步 → 开
- [12-07 22:23:28]ℹ️ 🧱 规则未参与评估（com.coolapk.market）：已停用组[分段广告-信息流广告/更新提示/权限提示-通知权限 等7组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-信息流广告","更新提示","权限提示-通知权限","局部广告-[大家还下载了]应用推荐","局部广告-信息流广告","功能类-自动保存原图","功能类-消息已读自动[确定]"],"versionFilteredRules…
- [12-07 22:23:51]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.coolapk.market）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-07 22:24:26]ℹ️ 🧱 规则未参与评估（com.zhihu.android）：已停用组[分段广告-信息流广告/权限提示-通知权限/全屏广告-弹窗广告 等10组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-信息流广告","权限提示-通知权限","全屏广告-弹窗广告","局部广告-卡片广告","局部广告-信息流广告","局部广告-悬浮广告","更新提示","功能类-热榜页自动点击[展开更多]","功能类-自动展开回答","评价…
- [12-07 22:24:29]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.zhihu.android）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-07 22:24:29]ℹ️ ⚡ 执行动作（知乎 · 开屏广告 · 规则）：clickNode · 成功 {"kind":"action_performed","message":"⚡ 执行动作（知乎 · 开屏广告 · 规则）：clickNode · 成功","actionType":"clickNode","result":true,"durationMs":47,"subsId":667,"subsVersion":6…
- [12-07 22:24:46]ℹ️ ⚙️ 后台隐藏 → 开
- [12-07 22:24:47]ℹ️ ⚙️ 后台隐藏 → 关
- [12-07 22:24:47]ℹ️ ⚙️ 后台隐藏 → 开
- [12-07 22:24:58]ℹ️ ⚙️ 跳过触发提示 → 关
- [12-07 22:25:01]ℹ️ ⚙️ 跳过触发提示 → 开
- [12-07 22:25:02]ℹ️ ⚙️ 触发提示小气泡 → 开
- [12-07 22:25:07]ℹ️ ❔ 跳过结果未确认（com.zhihu.android · 开屏广告 · 规则）：观察窗内无后续评估证据（页面可能已切换但无规则活动）· E1-8wp60 {"eventId":"E1-8wp60","appId":"com.zhihu.android","activityId":"com.zhihu.android.app.ui.activity.LauncherActivity","groupName":"开屏广告","ruleName":"","evidence":…
- [12-07 22:25:10]ℹ️ ⚡ 执行动作（知乎 · 开屏广告 · 规则）：clickNode · 成功 {"kind":"action_performed","message":"⚡ 执行动作（知乎 · 开屏广告 · 规则）：clickNode · 成功","actionType":"clickNode","result":true,"durationMs":39,"subsId":667,"subsVersion":6…
- [12-07 22:25:17]ℹ️ ⚙️ 触发提示小气泡 → 关
- [12-07 22:25:19]ℹ️ ⚙️ 跳过触发提示 → 关
- [12-07 22:25:20]ℹ️ ⚙️ 触发提示小气泡 → 开
- [12-07 22:25:21]ℹ️ ⚙️ 触发提示小气泡 → 关
- [12-07 22:25:25]ℹ️ ❔ 跳过结果未确认（com.zhihu.android · 开屏广告 · 规则）：观察窗内无后续评估证据（页面可能已切换但无规则活动）· E2-8xkna {"eventId":"E2-8xkna","appId":"com.zhihu.android","activityId":"com.zhihu.android.app.ui.activity.LauncherActivity","groupName":"开屏广告","ruleName":"","evidence":…
- [12-07 22:25:29]ℹ️ 🧱 规则未参与评估（gov.pianzong.androidnga）：已停用组[局部广告-首页-推荐-卡片广告/局部广告-话题-帖子列表广告/局部广告-社区-顶部广告 等6组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["局部广告-首页-推荐-卡片广告","局部广告-话题-帖子列表广告","局部广告-社区-顶部广告","全屏广告-弹窗广告","局部广告-评论区底部广告","权限提示-通知权限"],"versionFilteredRules":0,"a…
- [12-07 22:25:29]ℹ️ ⚡ 执行动作（NGA玩家社区 · 开屏广告 · 规则）：clickNode · 成功 {"kind":"action_performed","message":"⚡ 执行动作（NGA玩家社区 · 开屏广告 · 规则）：clickNode · 成功","actionType":"clickNode","result":true,"durationMs":7,"subsId":667,"subsVersio…
- [12-07 22:25:37]ℹ️ ✅ 跳过结果确认（gov.pianzong.androidnga · 开屏广告 · 规则）：页面切换 · 8000ms 内取得证据 · E3-8xzle {"eventId":"E3-8xzle","appId":"gov.pianzong.androidnga","activityId":"gov.pianzong.androidnga.activity.LoadingActivity","groupName":"开屏广告","ruleName":"","eviden…
- [12-07 22:25:46]ℹ️ ⏸️ 扫描未执行（rules_not_alive · gov.pianzong.androidnga）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-07 22:26:47]ℹ️ ⏸️ 扫描未执行（rules_not_alive · gov.pianzong.androidnga）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-07 22:27:52]ℹ️ ⏸️ 扫描未执行（rules_not_alive · gov.pianzong.androidnga）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-07 22:29:00]ℹ️ ⏸️ 扫描未执行（rules_not_alive · gov.pianzong.androidnga）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-07 22:30:14]ℹ️ ⏸️ 扫描未执行（rules_not_alive · gov.pianzong.androidnga）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-07 22:31:05]ℹ️ 🧭 应用暂无规则（miui.systemui.plugin）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-07 22:31:09]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-07 22:31:14]ℹ️ 🧱 规则未参与评估（com.netease.gl）：已停用组[更新提示/全屏广告-弹窗广告/权限提示-通知权限] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["更新提示","全屏广告-弹窗广告","权限提示-通知权限"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-07 22:31:27]ℹ️ 🧭 应用暂无规则（com.xiaomi.market）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-07 22:31:27]ℹ️ 🧱 规则未参与评估（com.xiaomi.market）：已停用组[全屏广告-弹窗广告/局部广告-卡片广告/功能类-忽略升级 等9组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告-弹窗广告","局部广告-卡片广告","功能类-忽略升级","权限提示-通知权限","局部广告-个性化推荐卡片","功能类-自动点击[查看全部升级]","功能类-移动数据更新弹窗点击继续","功能类-[安装新版本需要关闭应用…
- [12-07 22:31:43]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-07 22:45:11]ℹ️ 🧭 应用暂无规则（com.xiaomi.market）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-07 22:45:11]ℹ️ 🧱 规则未参与评估（com.xiaomi.market）：已停用组[全屏广告-弹窗广告/局部广告-卡片广告/功能类-忽略升级 等9组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告-弹窗广告","局部广告-卡片广告","功能类-忽略升级","权限提示-通知权限","局部广告-个性化推荐卡片","功能类-自动点击[查看全部升级]","功能类-移动数据更新弹窗点击继续","功能类-[安装新版本需要关闭应用…
- [12-07 22:45:11]ℹ️ 🧭 应用暂无规则（com.miui.securitycenter）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-07 22:45:13]ℹ️ 🧭 应用暂无规则（com.android.quicksearchbox）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-07 22:45:13]ℹ️ 🧭 应用暂无规则（com.miui.personalassistant）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-07 22:45:25]ℹ️ 🧱 规则未参与评估（tv.danmaku.bili）：已停用组[局部广告-评论区顶部公告横幅/分段广告-动态推荐卡片广告/功能类-自动[展开]视频简介 等33组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["局部广告-评论区顶部公告横幅","分段广告-动态推荐卡片广告","功能类-自动[展开]视频简介","功能类-自动[关闭]弹幕","更新提示","局部广告-视频页广告","局部广告-直播间悬浮窗广告","权限提示-通知权限","分段广…
- [12-07 22:45:29]ℹ️ 🧭 应用暂无规则（miui.systemui.plugin）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-07 22:45:29]ℹ️ 🧭 应用暂无规则（com.miui.misound）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-07 22:45:33]ℹ️ ❓ 规则未命中（tv.danmaku.bili）：119 轮评估未命中 · 组[订阅667·开屏广告 / 订阅667·青少年模式-全局] · query_root_unavailable×1 · not_matched×117 · node_unavailable×1 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"tv.danmaku.bili.MainActivityV2","windowStartMs":1796654725203,"scans":119,"statuses":{"query_root_unavailable":1,"not_matched":117,"node_unavaila…
- [12-07 22:45:48]ℹ️ ❓ 规则未命中（tv.danmaku.bili）：11 轮评估未命中 · 组[订阅667·青少年模式-全局 / 订阅667·开屏广告] · node_unavailable×2 · not_matched×8 · MatchTimeout×1 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.bilibili.ship.theseus.detail.UnitedBizDetailsActivity","windowStartMs":1796654733401,"scans":11,"statuses":{"node_unavailable":2,"not_matched…
- [12-07 22:45:59]ℹ️ ❓ 规则未命中（tv.danmaku.bili）：12 轮评估未命中 · 组[订阅667·开屏广告 / 订阅667·青少年模式-全局] · not_matched×6 · MatchTimeout×6 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.bilibili.ship.theseus.detail.UnitedBizDetailsActivity","windowStartMs":1796654748692,"scans":12,"statuses":{"not_matched":6,"MatchTimeout":6}…
- [12-07 22:50:36]ℹ️ ❓ 规则未命中（com.coolapk.market）：20 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×20 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.coolapk.market.view.webview.WebViewActivity","windowStartMs":1796653408703,"scans":20,"statuses":{"not_matched":20},"groups":["订阅667·开屏广告"],"…
- [12-07 22:50:36]ℹ️ ❓ 规则未命中（com.ss.android.ugc.livelite）：36 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×36 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.main.MainActivity","windowStartMs":1796653525815,"scans":36,"statuses":{"not_matched":36},"groups":["订阅667·开屏广告-全局","订阅6…
- [12-07 22:50:36]ℹ️ ❓ 规则未命中（gov.pianzong.androidnga）：71 轮评估未命中 · 组[订阅667·开屏广告 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×71 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"gov.pianzong.androidnga.activity.forumdetail.ArticleDetailActivity","windowStartMs":1796653869448,"scans":71,"statuses":{"not_matched":71},"group…
- [12-07 22:50:36]ℹ️ ❓ 规则未命中（com.netease.gl）：90 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·青少年模式-全局] · not_matched×85 · node_unavailable×3 · query_child_unavailable×2 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.netease.gl.ui.activity.welcome.WelcomeActivity","windowStartMs":1796653876346,"scans":90,"statuses":{"not_matched":85,"node_unavailable":3,"q…
- [12-07 22:50:36]ℹ️ ❓ 规则未命中（tv.danmaku.bili）：108 轮评估未命中（节流汇总：18 窗口同款 · 自 1796654759289） · 组[订阅667·开屏广告 / 订阅667·青少年模式-全局] · not_matched×54 · MatchTimeout×54 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.bilibili.ship.theseus.detail.UnitedBizDetailsActivity","windowStartMs":1796654759289,"scans":108,"statuses":{"not_matched":54,"MatchTimeout":…

## 4. 异常与失败
（窗口内无警告/错误级记录）
- 上次崩溃堆栈: 无

## 5. 统计摘要
- 详细窗口(120 条内): 执行动作 3 · 动作失败 0 · 匹配未命中汇总 8 · 记录共 63 条
- 失败原因链: 规则未参与评估 12 · 点击后广告疑似仍在 0 · 引擎闸门拦截 8
- 跳过结果链: 已确认广告消失 1 · 结果未确认 2（eventId 关联动作行）
- 匹配性能窗口(最近样本): 事件→动作 7/7(n=3) · 动作API耗时 39/39(n=3)（p50/p95, ms）
- 应用触发榜: 知乎(com.zhihu.android) 2 次（动作执行口径，非确认跳过）
- 应用触发榜: NGA玩家社区(gov.pianzong.androidnga) 1 次（动作执行口径，非确认跳过）

## 6. 日志说明
- 采集范围: 详细引擎日志表(上限 1200 条,本次取最近 120 条) + 触发记录表(上限 500 条,本次取 30 条) + 崩溃存档(≤20 份,非删除式读取)
- 统计口径: 「进程本次启动」计数为本次进程生命周期累计;「窗口」指本次上传所取日志条数范围;能耗口径与 7.15.14 一致(系数估算,非实测)
- 失败诊断链: 规则未参与评估(停用/不兼容/版本门槛/页面不适用) · 规则未命中(含首个未命中样本) · 动作失败(细分节点不可见/拒绝点击/手势缺失) · 点击后广告疑似仍在(代理信号) · 引擎闸门拦截
- 跳过结果状态机(v8.1.1): 动作成功后 8s 观察窗内——同规则不再命中或页面切换 → splash_dismissed；无后续证据 → result_unknown；同规则再次命中 → action_no_effect 链。同一 eventId 贯穿动作行与结果行
- 性能口径: p50/p95 为最近 64 个样本的分布，事件→动作为「事件到达→动作完成」粗口径（含排队），扫描→命中为单轮扫描内首个命中耗时
- 口径说明(v8.1.8): 「执行动作/触发/累计触发」= 动作执行成功，不等于广告确认消失；只有「已确认广告消失」才是确认口径（动作行与结果行经 eventId 关联）
- 脱敏说明: 手机号/身份证/邮箱/IPv4 在提交前后双层脱敏;屏幕内容不会上传;订阅与规则数据仅含包名/类名/选择器文本
