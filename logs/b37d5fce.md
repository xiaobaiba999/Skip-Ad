<!-- skip-ad-record:{"schema":2,"type":"engine-log","device":"b37d5fce","model":"Xiaomi 23127PN0CC","android":"16","sdk":36,"ver":"2.1.21","code":91600,"ch":"72小时自动","at":"2026-12-11T02:25:19Z"} -->

## 0. 批次历史（本设备上传事务日志，最近 1 次）
| 时间 | 版本 | 动作 | 确认消失 | 未命中 | 失败 |
|---|---|---|---|---|---|
| 2026-12-11 10:25 | v2.1.21 | 1 | 0 | 27 | 0 |

## 1. 基本环境
- 应用: 开屏卫士 v2.1.21 (91600) · 通道 gkd
- 设备: Xiaomi 23127PN0CC (houji), Android 16 (SDK 36)
- 上传设备号: b37d5fce（安装内稳定随机标识，用于日志归并关联，非硬件标识）
- 引擎状态: 无障碍服务运行中
- 上传时前台应用: 
- 进程本次启动: 无障碍事件 2002 · 规则扫描 573 · 拦截总数(累计) 1
- 上传通道: 72小时自动
- 能耗估算: 852 µWh（事件 2002×0.22 + 扫描 573×0.72，系数估算非实测）

## 2. 最新触发记录（最多 30 条）
- [12-11 09:58:35] ⚡ 执行动作（QQ音乐 · 开屏广告 · 规则）：clickCenter · 成功 {"kind":"action_performed","message":"⚡ 执行动作（QQ音乐 · 开屏广告 · 规则）：clickCenter · 成功","actionType":"clickCenter","result":true,"durationMs":108,"subsId":667,"subsVer… · 🔁点击后广告疑似仍在

## 3. 详细执行记录（引擎日志最近 120 条，时间正序；表内保留最近 1200 条）
- [12-11 09:55:14]ℹ️ 🧩 内嵌订阅已启用：id667的GKD订阅🚀（id=667 · 1014 款应用）
- [12-11 09:55:14]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-11 09:55:14]ℹ️ 📦 厂商预装应用补充规则已合入本地订阅（批次 v6）：新增 9 款：com.hihonor.cloudmusic、com.hihonor.youku.video、com.hihonor.health、cn.longniu.pages、com.chuange.youjia、com.yxl.medicinemanager、com.zhaopin.social、com.douban.frodo、com
- [12-11 09:55:14]ℹ️ 🛡️ 豆瓣开屏误触治理（#2237）：上游订阅坐标点击组已默认停用，官方安全规则（文本/控件面，无坐标）已合入本地订阅——需要坐标兜底可在订阅页按应用重开
- [12-11 09:55:14]ℹ️ 🛡️ 微信朋友圈误触治理（#2302）：上游订阅朋友圈规则组已默认停用（头像启发式坐标 + 任意页返回键 = 误触源），官方精准版已合入本地订阅（默认关：文字/结构点击 + 隐藏广告标记坐标限 3 次 + 返回键只救广告落地页）——需要朋友圈广告跳过的请在订阅页开启官方组
- [12-11 09:55:15]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-11 09:55:18]ℹ️ 🔔 发现新版本 v2.1.32（顶部横幅已提示，下载见「版本」页）
- [12-11 09:56:00]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-11 09:56:01]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-11 09:56:10]ℹ️ 🧭 应用暂无规则（com.miui.securitycenter）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-11 09:56:10]ℹ️ 🧱 规则未参与评估（com.miui.securitycenter）：已停用组[功能类-USB安装应用,自动点击[继续安装]/功能类-禁止获取定位/功能类-使用返回退出时直接点击[退出] 等10组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-USB安装应用,自动点击[继续安装]","功能类-禁止获取定位","功能类-使用返回退出时直接点击[退出]","功能类-电量已低于20%","功能类-高敏感权限自动确定","功能类-应用信息页-自启动提示","功能类-自动允…
- [12-11 09:56:13]ℹ️ 🧭 应用暂无规则（com.miui.personalassistant）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-11 09:56:51]ℹ️ 🧱 规则未参与评估（com.coolapk.market）：已停用组[分段广告-信息流广告/更新提示/权限提示-通知权限 等7组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-信息流广告","更新提示","权限提示-通知权限","局部广告-[大家还下载了]应用推荐","局部广告-信息流广告","功能类-自动保存原图","功能类-消息已读自动[确定]"],"versionFilteredRules…
- [12-11 09:56:55]ℹ️ 🧭 应用暂无规则（com.sohu.inputmethod.sogou.xiaomi）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-11 09:56:59]ℹ️ ❓ 规则未命中（com.coolapk.market）：154 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×150 · node_unavailable×4 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.coolapk.market.view.main.MainActivity","windowStartMs":1796954211875,"scans":154,"statuses":{"not_matched":150,"node_unavailable":4},"groups"…
- [12-11 09:57:02]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.coolapk.market）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-11 09:57:50]ℹ️ ❓ 规则未命中（com.coolapk.market）：24 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×24 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.coolapk.market.view.search.SuperSearchResultActivity","windowStartMs":1796954219887,"scans":24,"statuses":{"not_matched":24},"groups":["订阅667…
- [12-11 09:57:58]ℹ️ ❓ 规则未命中（com.coolapk.market）：228 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×228 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.coolapk.market.view.search.SuperSearchResultActivity","windowStartMs":1796954270186,"scans":228,"statuses":{"not_matched":228},"groups":["订阅6…
- [12-11 09:58:02]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.coolapk.market）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-11 09:58:08]ℹ️ 🧭 应用暂无规则（miui.systemui.plugin）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-11 09:58:28]ℹ️ 🧱 规则未参与评估（com.taobao.idlefish）：已停用组[权限提示-通知权限/权限提示-手机信息权限/更新提示 等11组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["权限提示-通知权限","权限提示-手机信息权限","更新提示","全屏广告","分段广告-信息流广告","功能类-自动点击[查看原图]","功能类-关闭小额免密支付","功能类-Web登录自动授权","局部广告","局部广告-悬浮广…
- [12-11 09:58:33]ℹ️ 🧱 规则未参与评估（com.tencent.qqmusic）：已停用组[局部广告-卡片广告/全屏广告-弹窗广告/更新提示-内测体验弹窗 等6组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["局部广告-卡片广告","全屏广告-弹窗广告","更新提示-内测体验弹窗","评价提示-好评弹窗","分段广告-评论区广告","其他-播放页[猜你也会喜欢]推荐"],"versionFilteredRules":0,"activity…
- [12-11 09:58:35]ℹ️ ⚡ 执行动作（QQ音乐 · 开屏广告 · 规则）：clickCenter · 成功 {"kind":"action_performed","message":"⚡ 执行动作（QQ音乐 · 开屏广告 · 规则）：clickCenter · 成功","actionType":"clickCenter","result":true,"durationMs":108,"subsId":667,"subsVer…
- [12-11 09:58:36]⚠️ 🔁 点击后广告疑似仍在（com.tencent.qqmusic · 开屏广告 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E1-886uk ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-11 09:58:37]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.qqmusic）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-11 09:59:24]ℹ️ 🧱 规则未参与评估（com.tencent.wework）：已停用组[功能类-自动领红包/分段广告-顶部卡片广告/权限提示-悬浮窗] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动领红包","分段广告-顶部卡片广告","权限提示-悬浮窗"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-11 09:59:24]ℹ️ ❔ 跳过结果未确认（com.tencent.qqmusic · 开屏广告 · 规则）：观察窗内无后续评估证据（页面可能已切换但无规则活动）· E1-886uk {"eventId":"E1-886uk","appId":"com.tencent.qqmusic","activityId":"com.tencent.qqmusic.activity.AppStarterActivity","groupName":"开屏广告","ruleName":"","evidence":"…
- [12-11 09:59:32]ℹ️ 🧱 规则未参与评估（com.miui.gallery）：已停用组[功能类-删除时勾选[同时从云端删除]/功能类-流量同步自动点击[继续同步]/其他-图片保存成功弹窗] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-删除时勾选[同时从云端删除]","功能类-流量同步自动点击[继续同步]","其他-图片保存成功弹窗"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-11 09:59:38]ℹ️ 🧱 规则未参与评估（com.mi.health）：已停用组[评价提示/权限提示-后台运行/全屏广告 等6组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["评价提示","权限提示-后台运行","全屏广告","更新提示","通知提示-公告栏","权限提示-麦克风"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-11 10:03:55]ℹ️ ❓ 规则未命中（com.tencent.tmgp.dfm）：215 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×205 · node_unavailable×10 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.epicgames.ue4.GameActivity","windowStartMs":1796954627052,"scans":215,"statuses":{"not_matched":205,"node_unavailable":10},"groups":["订阅667·开…
- [12-11 10:04:00]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.tmgp.dfm）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-11 10:04:06]ℹ️ ❓ 规则未命中（com.tencent.tmgp.dfm）：25 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×20 · MatchTimeout×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.epicgames.ue4.GameActivity","windowStartMs":1796954635437,"scans":25,"statuses":{"not_matched":20,"MatchTimeout":5},"groups":["订阅667·开屏广告-全局"…
- [12-11 10:04:14]ℹ️ ❓ 规则未命中（com.tencent.tmgp.dfm）：147 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×122 · node_unavailable×25 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.epicgames.ue4.GameActivity","windowStartMs":1796954646361,"scans":147,"statuses":{"not_matched":122,"node_unavailable":25},"groups":["订阅667·开…
- [12-11 10:05:00]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.tmgp.dfm）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-11 10:05:39]ℹ️ ❓ 规则未命中（com.tencent.tmgp.dfm）：40 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · node_unavailable×10 · not_matched×25 · MatchTimeout×5 ——上传日志可帮我们补规则 {"activityId":"com.epicgames.ue4.GameActivity","windowStartMs":1796954654826,"scans":40,"statuses":{"node_unavailable":10,"not_matched":25,"MatchTimeout":5},"gr…
- [12-11 10:05:48]ℹ️ ❓ 规则未命中（com.tencent.tmgp.dfm）：146 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×125 · node_unavailable×21 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.epicgames.ue4.GameActivity","windowStartMs":1796954739860,"scans":146,"statuses":{"not_matched":125,"node_unavailable":21},"groups":["订阅667·开…
- [12-11 10:05:56]ℹ️ ❓ 规则未命中（com.tencent.tmgp.dfm）：105 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · node_unavailable×15 · not_matched×90 ——上传日志可帮我们补规则 {"activityId":"com.epicgames.ue4.GameActivity","windowStartMs":1796954748053,"scans":105,"statuses":{"node_unavailable":15,"not_matched":90},"groups":["订阅667·开屏…
- [12-11 10:06:02]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.tmgp.dfm）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-11 10:07:04]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.tmgp.dfm）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-11 10:08:05]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.tmgp.dfm）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-11 10:08:20]ℹ️ 🧭 应用暂无规则（miui.systemui.plugin）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-11 10:08:23]ℹ️ 🧭 应用暂无规则（com.miui.securitycenter）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-11 10:08:23]ℹ️ ❓ 规则未命中（com.tencent.tmgp.dfm）：100 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · node_unavailable×16 · not_matched×79 · MatchTimeout×5 ——上传日志可帮我们补规则 {"activityId":"com.epicgames.ue4.GameActivity","windowStartMs":1796954756175,"scans":100,"statuses":{"node_unavailable":16,"not_matched":79,"MatchTimeout":5},"g…
- [12-11 10:08:31]ℹ️ ❓ 规则未命中（com.tencent.tmgp.dfm）：135 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×115 · node_unavailable×20 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.epicgames.ue4.GameActivity","windowStartMs":1796954903418,"scans":135,"statuses":{"not_matched":115,"node_unavailable":20},"groups":["订阅667·开…
- [12-11 10:09:05]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.tmgp.dfm）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-11 10:10:05]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.tmgp.dfm）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-11 10:11:05]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.tmgp.dfm）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-11 10:12:06]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.tmgp.dfm）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-11 10:12:25]ℹ️ ❓ 规则未命中（com.tencent.tmgp.dfm）：35 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · node_unavailable×10 · not_matched×20 · MatchTimeout×5 ——上传日志可帮我们补规则 {"activityId":"com.epicgames.ue4.GameActivity","windowStartMs":1796954911738,"scans":35,"statuses":{"node_unavailable":10,"not_matched":20,"MatchTimeout":5},"gr…
- [12-11 10:12:27]ℹ️ 🧱 规则未参与评估（com.tencent.wework）：已停用组[功能类-自动领红包/分段广告-顶部卡片广告/权限提示-悬浮窗] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动领红包","分段广告-顶部卡片广告","权限提示-悬浮窗"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-11 10:12:27]ℹ️ ❓ 规则未命中（com.tencent.wework）：92 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×87 · query_child_unavailable×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.tencent.wework.launch.LaunchSplashActivity","windowStartMs":1796954364488,"scans":92,"statuses":{"not_matched":87,"query_child_unavailable":5…
- [12-11 10:12:35]ℹ️ ❓ 规则未命中（com.tencent.wework）：85 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×83 · query_child_unavailable×2 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.tencent.wework.launch.LaunchSplashActivity","windowStartMs":1796955147181,"scans":85,"statuses":{"not_matched":83,"query_child_unavailable":2…
- [12-11 10:12:38]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.wework）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-11 10:12:41]ℹ️ ❓ 规则未命中（com.tencent.tmgp.dfm）：16 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×16 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.epicgames.ue4.GameActivity","windowStartMs":1796955145962,"scans":16,"statuses":{"not_matched":16},"groups":["订阅667·开屏广告-全局","订阅667·更新提示-全局",…
- [12-11 10:12:49]ℹ️ ❓ 规则未命中（com.tencent.tmgp.dfm）：166 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×146 · node_unavailable×20 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.epicgames.ue4.GameActivity","windowStartMs":1796955161310,"scans":166,"statuses":{"not_matched":146,"node_unavailable":20},"groups":["订阅667·开…
- [12-11 10:12:50]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-11 10:12:57]ℹ️ ❓ 规则未命中（com.tencent.tmgp.dfm）：131 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · node_unavailable×25 · not_matched×106 ——上传日志可帮我们补规则 {"activityId":"com.epicgames.ue4.GameActivity","windowStartMs":1796955169748,"scans":131,"statuses":{"node_unavailable":25,"not_matched":106},"groups":["订阅667·开…
- [12-11 10:13:06]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.tmgp.dfm）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-11 10:14:06]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.tmgp.dfm）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-11 10:15:06]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.tmgp.dfm）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-11 10:15:15]ℹ️ ❓ 规则未命中（com.tencent.tmgp.dfm）：78 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×58 · node_unavailable×15 · MatchTimeout×5 · 样本[规则2] ——上传日志可帮我们补规则 {"activityId":"com.epicgames.ue4.GameActivity","windowStartMs":1796955177757,"scans":78,"statuses":{"not_matched":58,"node_unavailable":15,"MatchTimeout":5},"gr…
- [12-11 10:15:23]ℹ️ ❓ 规则未命中（com.tencent.tmgp.dfm）：161 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×136 · node_unavailable×25 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.epicgames.ue4.GameActivity","windowStartMs":1796955315524,"scans":161,"statuses":{"not_matched":136,"node_unavailable":25},"groups":["订阅667·开…
- [12-11 10:16:07]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.tmgp.dfm）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-11 10:17:07]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.tmgp.dfm）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-11 10:18:07]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.tmgp.dfm）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-11 10:19:07]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.tmgp.dfm）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-11 10:20:08]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.tmgp.dfm）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-11 10:21:08]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.tmgp.dfm）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-11 10:22:08]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.tmgp.dfm）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-11 10:23:08]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.tmgp.dfm）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-11 10:23:47]ℹ️ 🧭 应用暂无规则（com.miui.securitycenter）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-11 10:23:47]ℹ️ ❓ 规则未命中（com.tencent.tmgp.dfm）：40 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×25 · node_unavailable×10 · MatchTimeout×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.epicgames.ue4.GameActivity","windowStartMs":1796955323529,"scans":40,"statuses":{"not_matched":25,"node_unavailable":10,"MatchTimeout":5},"gr…
- [12-11 10:23:56]ℹ️ ❓ 规则未命中（com.tencent.tmgp.dfm）：150 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×125 · node_unavailable×25 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.epicgames.ue4.GameActivity","windowStartMs":1796955827921,"scans":150,"statuses":{"not_matched":125,"node_unavailable":25},"groups":["订阅667·开…
- [12-11 10:24:08]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.tmgp.dfm）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-11 10:25:09]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.tmgp.dfm）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-11 10:25:19]ℹ️ ❓ 规则未命中（com.coolapk.market）：16 轮评估未命中（节流汇总：1 窗口同款 · 自 1796954278425） · 组[订阅667·开屏广告] · not_matched×16 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.coolapk.market.view.webview.LoginActivity","windowStartMs":1796954278425,"scans":16,"statuses":{"not_matched":16},"groups":["订阅667·开屏广告"],"sa…
- [12-11 10:25:19]ℹ️ ❓ 规则未命中（com.android.permissioncontroller）：43 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×43 · 样本[规则0] ——上传日志可帮我们补规则 {"windowStartMs":1796954269170,"scans":43,"statuses":{"not_matched":43},"groups":["订阅667·开屏广告-全局","订阅667·更新提示-全局","订阅667·青少年模式-全局"],"sampleRule":"规则0","sampleSe…
- [12-11 10:25:19]ℹ️ ❓ 规则未命中（com.taobao.idlefish）：27 轮评估未命中 · 组[订阅667·开屏广告-全局] · query_child_unavailable×3 · node_unavailable×5 · not_matched×19 ——上传日志可帮我们补规则 {"activityId":"com.taobao.fleamarket.home.activity.InitActivity","windowStartMs":1796954308770,"scans":27,"statuses":{"query_child_unavailable":3,"node_unavaila…
- [12-11 10:25:19]ℹ️ ❓ 规则未命中（com.tencent.wework）：46 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×37 · MatchTimeout×9 · 样本[规则2] ——上传日志可帮我们补规则 {"activityId":"com.tencent.wework.msg.controller.MessageListActivity","windowStartMs":1796955155181,"scans":46,"statuses":{"not_matched":37,"MatchTimeout":9},"g…
- [12-11 10:25:19]ℹ️ ❓ 规则未命中（com.mi.health）：75 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·青少年模式-全局] · not_matched×67 · node_unavailable×4 · query_child_unavailable×4 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.xiaomi.fitness.main.MainActivity","windowStartMs":1796954378309,"scans":75,"statuses":{"not_matched":67,"node_unavailable":4,"query_child_una…
- [12-11 10:25:19]ℹ️ ❓ 规则未命中（com.tencent.tmgp.dfm）：20 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · node_unavailable×5 · not_matched×15 ——上传日志可帮我们补规则 {"activityId":"com.epicgames.ue4.GameActivity","windowStartMs":1796955836330,"scans":20,"statuses":{"node_unavailable":5,"not_matched":15},"groups":["订阅667·开屏广告…

## 4. 异常与失败
- [12-11 09:58:36] 🔁 点击后广告疑似仍在（com.tencent.qqmusic · 开屏广告 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E1-886uk ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- 上次崩溃堆栈: 无

## 5. 统计摘要
- 详细窗口(120 条内): 执行动作 1 · 动作失败 0 · 匹配未命中汇总 27 · 记录共 81 条
- 失败原因链: 规则未参与评估 11 · 点击后广告疑似仍在 1 · 引擎闸门拦截 26
- 跳过结果链: 已确认广告消失 0 · 结果未确认 1（eventId 关联动作行）
- 匹配性能窗口(最近样本): 事件→动作 130/130(n=1) · 动作API耗时 108/108(n=1)（p50/p95, ms）
- 应用触发榜: QQ音乐(com.tencent.qqmusic) 1 次（动作执行口径，非确认跳过）

## 6. 日志说明
- 采集范围: 详细引擎日志表(上限 1200 条,本次取最近 120 条) + 触发记录表(上限 500 条,本次取 30 条) + 崩溃存档(≤20 份,非删除式读取)
- 统计口径: 「进程本次启动」计数为本次进程生命周期累计;「窗口」指本次上传所取日志条数范围;能耗口径与 7.15.14 一致(系数估算,非实测)
- 失败诊断链: 规则未参与评估(停用/不兼容/版本门槛/页面不适用) · 规则未命中(含首个未命中样本) · 动作失败(细分节点不可见/拒绝点击/手势缺失) · 点击后广告疑似仍在(代理信号) · 引擎闸门拦截
- 跳过结果状态机(v8.1.1): 动作成功后 8s 观察窗内——同规则不再命中或页面切换 → splash_dismissed；无后续证据 → result_unknown；同规则再次命中 → action_no_effect 链。同一 eventId 贯穿动作行与结果行
- 性能口径: p50/p95 为最近 64 个样本的分布，事件→动作为「事件到达→动作完成」粗口径（含排队），扫描→命中为单轮扫描内首个命中耗时
- 口径说明(v8.1.8): 「执行动作/触发/累计触发」= 动作执行成功，不等于广告确认消失；只有「已确认广告消失」才是确认口径（动作行与结果行经 eventId 关联）
- 脱敏说明: 手机号/身份证/邮箱/IPv4 在提交前后双层脱敏;屏幕内容不会上传;订阅与规则数据仅含包名/类名/选择器文本
