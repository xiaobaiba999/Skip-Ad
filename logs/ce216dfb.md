<!-- skip-ad-record:{"schema":2,"type":"engine-log","device":"ce216dfb","model":"Redmi 23117RK66C","android":"16","sdk":36,"ver":"2.1.45","code":97700,"ch":"72小时自动","at":"2026-12-26T08:26:52Z"} -->

## 0. 批次历史（本设备上传事务日志，最近 1 次）
| 时间 | 版本 | 动作 | 确认消失 | 未命中 | 失败 |
|---|---|---|---|---|---|
| 2026-12-26 16:26 | v2.1.45 | 4 | 2 | 23 | 0 |

## 1. 基本环境
- 应用: 开屏卫士 v2.1.45 (97700) · 通道 gkd
- 设备: Redmi 23117RK66C (manet), Android 16 (SDK 36)
- 上传设备号: ce216dfb（安装内稳定随机标识，用于日志归并关联，非硬件标识）
- 引擎状态: 无障碍服务运行中
- 上传时前台应用: 
- 进程本次启动: 无障碍事件 2592 · 规则扫描 1077 · 拦截总数(累计) 4
- 上传通道: 72小时自动
- 能耗估算: 1345 µWh（事件 2592×0.22 + 扫描 1077×0.72，系数估算非实测）

## 2. 最新触发记录（最多 30 条）
- [12-26 16:01:40] ⚡ 执行动作（中国电信 · 开屏广告 · 规则）：clickNode · 成功 · 检出:/root/fresh/20ms {"kind":"action_performed","message":"⚡ 执行动作（中国电信 · 开屏广告 · 规则）：clickNode · 成功 · 检出:/root/fresh/20ms","actionType":"clickNode","result":true,"durationMs":27,"det… · 🔁点击后广告疑似仍在
- [12-26 16:01:27] ⚡ 执行动作（中国移动 · 开屏广告 · 规则）：clickCenter · 成功 · 检出:/event/fresh/71ms {"kind":"action_performed","message":"⚡ 执行动作（中国移动 · 开屏广告 · 规则）：clickCenter · 成功 · 检出:/event/fresh/71ms","actionType":"clickCenter","result":true,"durationMs":15… · 🔁点击后广告疑似仍在
- [12-26 16:00:49] ⚡ 执行动作（网上国网 · 开屏广告-全局 · 规则）：clickCenter · 成功 · 检出:/root/settled/244ms {"kind":"action_performed","message":"⚡ 执行动作（网上国网 · 开屏广告-全局 · 规则）：clickCenter · 成功 · 检出:/root/settled/244ms","actionType":"clickCenter","result":true,"durationM… · 🔁点击后广告疑似仍在
- [12-26 15:58:19] ⚡ 执行动作（哔哩哔哩 · 开屏广告 · 规则）：clickNode · 成功 · 检出:/event/fresh/0ms {"kind":"action_performed","message":"⚡ 执行动作（哔哩哔哩 · 开屏广告 · 规则）：clickNode · 成功 · 检出:/event/fresh/0ms","actionType":"clickNode","result":true,"durationMs":27,"det… · 🔁点击后广告疑似仍在

## 3. 详细执行记录（引擎日志最近 120 条，时间正序；表内保留最近 1200 条）
- [12-26 15:55:40]⚠️ 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := false，与首页「暂停防护」按钮语义一致）
- [12-26 15:55:40]ℹ️ 🧩 内嵌订阅已启用：id667的GKD订阅🚀（id=667 · 1014 款应用）
- [12-26 15:55:40]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-26 15:55:40]ℹ️ 📦 厂商预装应用补充规则已合入本地订阅（批次 v11）：新增 14 款：com.hihonor.cloudmusic、com.hihonor.youku.video、com.hihonor.health、cn.longniu.pages、com.chuange.youjia、com.yxl.medicinemanager、com.zhaopin.social、com.douban.frodo、c
- [12-26 15:55:40]ℹ️ ⏸ 防护已暂停（暂停期间不匹配不点击）
- [12-26 15:55:40]ℹ️ 🛡️ 豆瓣开屏误触治理（#2237）：上游订阅坐标点击组已默认停用，官方安全规则（文本/控件面，无坐标）已合入本地订阅——需要坐标兜底可在订阅页按应用重开
- [12-26 15:55:40]ℹ️ 🛡️ 微信朋友圈误触治理（#2302）：上游订阅朋友圈规则组已默认停用（头像启发式坐标 + 任意页返回键 = 误触源），官方精准版已合入本地订阅（默认关：文字/结构点击 + 隐藏广告标记坐标限 3 次 + 返回键只救广告落地页）——需要朋友圈广告跳过的请在订阅页开启官方组
- [12-26 15:55:40]ℹ️ 🛡️ 拼多多 back 误触治理（#2804）：上游订阅弹窗广告规则组已默认停用（返回键动作挂在首页主框架上——点个人中心被弹回首页的误触源），官方安全版已合入本地订阅（只点结构关闭钮，绝不按返回键）——需要弹窗跳过的请在订阅页开启安全版组
- [12-26 15:55:41]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-26 15:55:44]ℹ️ 🔔 发现新版本 v2.1.76（顶部横幅已提示，下载见「版本」页）
- [12-26 15:56:00]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-26 15:56:00]ℹ️ ✅ 全局规则组审计：3 组启用、全局规则 4 条——开屏广告-全局链路健康（普通应用由全局组兜底命中）
- [12-26 15:56:03]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-26 15:56:03]ℹ️ ⏸️ 扫描未执行（matching_disabled）——引擎闸门拦截，广告不会被处理
- [12-26 15:56:05]⚠️ 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := true，与首页「暂停防护」按钮语义一致）
- [12-26 15:56:10]ℹ️ 🧭 应用暂无规则（com.android.quicksearchbox）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-26 15:56:10]ℹ️ 🧭 应用暂无规则（com.miui.personalassistant）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-26 15:56:42]ℹ️ 🧭 应用暂无规则（com.miui.securitycenter）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-26 15:56:42]ℹ️ 🧱 规则未参与评估（com.miui.securitycenter）：已停用组[功能类-USB安装应用,自动点击[继续安装]/功能类-禁止获取定位/功能类-使用返回退出时直接点击[退出] 等10组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-USB安装应用,自动点击[继续安装]","功能类-禁止获取定位","功能类-使用返回退出时直接点击[退出]","功能类-电量已低于20%","功能类-高敏感权限自动确定","功能类-应用信息页-自启动提示","功能类-自动允…
- [12-26 15:58:18]ℹ️ 🧱 规则未参与评估（tv.danmaku.bili）：已停用组[局部广告-评论区顶部公告横幅/分段广告-动态推荐卡片广告/功能类-自动[展开]视频简介 等35组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["局部广告-评论区顶部公告横幅","分段广告-动态推荐卡片广告","功能类-自动[展开]视频简介","功能类-自动[关闭]弹幕","更新提示","局部广告-视频页广告","局部广告-直播间悬浮窗广告","权限提示-通知权限","分段广…
- [12-26 15:58:19]ℹ️ ⚡ 执行动作（哔哩哔哩 · 开屏广告 · 规则）：clickNode · 成功 · 检出:/event/fresh/0ms {"kind":"action_performed","message":"⚡ 执行动作（哔哩哔哩 · 开屏广告 · 规则）：clickNode · 成功 · 检出:/event/fresh/0ms","actionType":"clickNode","result":true,"durationMs":27,"det…
- [12-26 15:58:20]⚠️ 🔁 点击后广告疑似仍在（tv.danmaku.bili · 开屏广告 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E1-3knwt ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-26 15:58:28]ℹ️ ✅ 跳过结果确认（tv.danmaku.bili · 开屏广告 · 规则）：目标消失(同页规则不再命中) · 8137ms 内取得证据 · E1-3knwt {"eventId":"E1-3knwt","appId":"tv.danmaku.bili","activityId":"tv.danmaku.bili.MainActivityV2","groupName":"开屏广告","ruleName":"","evidence":"目标消失(同页规则不再命中)","succ…
- [12-26 15:58:40]ℹ️ ❓ 规则未命中（tv.danmaku.bili）：34 轮评估未命中 · 组[订阅667·开屏广告 / 订阅667·青少年模式-全局] · not_matched×17 · MatchTimeout×17 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"tv.danmaku.bili.MainActivityV2","windowStartMs":1798271912332,"scans":34,"statuses":{"not_matched":17,"MatchTimeout":17},"groups":["订阅667·开屏广告","…
- [12-26 16:00:18]ℹ️ 🧱 规则未参与评估（com.ss.android.ugc.aweme）：已停用组[局部广告/更新提示-关闭更新弹窗/功能类-自动[查看原图] 等30组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["局部广告","更新提示-关闭更新弹窗","功能类-自动[查看原图]","权限提示-通知权限","功能类-自动勾选原图","其他-休息提醒","全屏广告-小组件弹窗","全屏广告","权限提示-录音权限","权限提示-通讯录权限","…
- [12-26 16:00:27]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme）：109 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×109 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.main.MainActivity","windowStartMs":1798272018960,"scans":109,"statuses":{"not_matched":109},"groups":["订阅667·开屏广告"],"sam…
- [12-26 16:00:29]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-26 16:00:39]ℹ️ 🧱 规则未参与评估（com.sgcc.wsgw.cn）：已停用组[分段广告-首页弹窗广告/更新提示] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-首页弹窗广告","更新提示"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-26 16:00:48]ℹ️ ❓ 规则未命中（com.sgcc.wsgw.cn）：126 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·青少年模式-全局] · not_matched×119 · node_unavailable×7 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.sgcc.wsgw.cn.SplashActivity","windowStartMs":1798272040018,"scans":126,"statuses":{"not_matched":119,"node_unavailable":7},"groups":["订阅667·开…
- [12-26 16:00:49]ℹ️ ⚡ 执行动作（网上国网 · 开屏广告-全局 · 规则）：clickCenter · 成功 · 检出:/root/settled/244ms {"kind":"action_performed","message":"⚡ 执行动作（网上国网 · 开屏广告-全局 · 规则）：clickCenter · 成功 · 检出:/root/settled/244ms","actionType":"clickCenter","result":true,"durationM…
- [12-26 16:00:49]⚠️ 🔁 点击后广告疑似仍在（com.sgcc.wsgw.cn · 开屏广告-全局 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E2-3nv9s ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-26 16:00:50]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.sgcc.wsgw.cn）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-26 16:01:03]ℹ️ 🧱 规则未参与评估（com.smzdm.client.android）：已停用组[全屏广告-弹窗广告/更新提示/权限提示-请求读取剪贴板权限弹窗 等4组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告-弹窗广告","更新提示","权限提示-请求读取剪贴板权限弹窗","权限提示-通知权限"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-26 16:01:03]ℹ️ ❔ 跳过结果未确认（com.sgcc.wsgw.cn · 开屏广告-全局 · 规则）：观察窗内无后续评估证据（页面可能已切换但无规则活动）· E2-3nv9s {"eventId":"E2-3nv9s","appId":"com.sgcc.wsgw.cn","activityId":"com.sgcc.wsgw.rnbundle.activity.MyReactActivity","groupName":"开屏广告-全局","ruleName":"","evidence":"…
- [12-26 16:01:04]ℹ️ 🧭 应用暂无规则（miui.systemui.plugin）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-26 16:01:12]ℹ️ ❓ 规则未命中（com.smzdm.client.android）：140 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·青少年模式-全局] · not_matched×132 · node_unavailable×8 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.smzdm.client.android.app.home.newstyle.MainActivity","windowStartMs":1798272063641,"scans":140,"statuses":{"not_matched":132,"node_unavailabl…
- [12-26 16:01:15]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smzdm.client.android）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-26 16:01:26]ℹ️ 🧱 规则未参与评估（com.greenpoint.android.mc10086.activity）：已停用组[更新提示/全屏广告-首页弹窗广告/全屏广告-卡券兑换成功弹窗 等10组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["更新提示","全屏广告-首页弹窗广告","全屏广告-卡券兑换成功弹窗","其他-已订业弹窗提醒","权限提示-通知权限","权限提示-请求获取剪贴板权限弹窗","局部广告-右侧悬浮小图标","评价提示-请求好评弹窗","权限提示-通…
- [12-26 16:01:27]ℹ️ ⚡ 执行动作（中国移动 · 开屏广告 · 规则）：clickCenter · 成功 · 检出:/event/fresh/71ms {"kind":"action_performed","message":"⚡ 执行动作（中国移动 · 开屏广告 · 规则）：clickCenter · 成功 · 检出:/event/fresh/71ms","actionType":"clickCenter","result":true,"durationMs":15…
- [12-26 16:01:28]⚠️ 🔁 点击后广告疑似仍在（com.greenpoint.android.mc10086.activity · 开屏广告 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E3-3op0k ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-26 16:01:35]ℹ️ ✅ 跳过结果确认（com.greenpoint.android.mc10086.activity · 开屏广告 · 规则）：目标消失+页面切换 · 8003ms 内取得证据 · E3-3op0k {"eventId":"E3-3op0k","appId":"com.greenpoint.android.mc10086.activity","activityId":"com.mc10086.cmcc.view.tabs.AppTabFragment","groupName":"开屏广告","ruleName":"…
- [12-26 16:01:37]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.greenpoint.android.mc10086.activity）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-26 16:01:40]ℹ️ 🧱 规则未参与评估（com.ct.client）：已停用组[功能类-软件更新/安装后的用户引导/更新提示/全屏广告-浮窗广告 等8组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-软件更新/安装后的用户引导","更新提示","全屏广告-浮窗广告","全屏广告-弹窗广告","权限提示-通知权限","功能类-右下角客服悬浮窗","局部广告-悬浮广告","功能类-英文版未登录时自动一键登录"],"versi…
- [12-26 16:01:40]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ct.client）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-26 16:01:40]ℹ️ ⚡ 执行动作（中国电信 · 开屏广告 · 规则）：clickNode · 成功 · 检出:/root/fresh/20ms {"kind":"action_performed","message":"⚡ 执行动作（中国电信 · 开屏广告 · 规则）：clickNode · 成功 · 检出:/root/fresh/20ms","actionType":"clickNode","result":true,"durationMs":27,"det…
- [12-26 16:01:41]⚠️ 🔁 点击后广告疑似仍在（com.ct.client · 开屏广告 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E4-3oyod ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-26 16:02:40]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ct.client）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-26 16:03:41]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ct.client）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-26 16:04:30]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-26 16:07:16]ℹ️ 🧱 规则未参与评估（com.kylin.read）：已停用组[功能类-[上滑]继续观看剧集] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-[上滑]继续观看剧集"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-26 16:07:16]ℹ️ ❔ 跳过结果未确认（com.ct.client · 开屏广告 · 规则）：观察窗内无后续评估证据（页面可能已切换但无规则活动）· E4-3oyod {"eventId":"E4-3oyod","appId":"com.ct.client","activityId":"com.ct.client.activity.SplashActivity","groupName":"开屏广告","ruleName":"","evidence":"none","successAt…
- [12-26 16:07:25]ℹ️ ❓ 规则未命中（com.kylin.read）：135 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×122 · node_unavailable×11 · query_child_unavailable×2 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.pages.main.MainFragmentActivity","windowStartMs":1798272436622,"scans":135,"statuses":{"not_matched":122,"node_unavailable":11,"q…
- [12-26 16:07:27]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.kylin.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-26 16:08:18]ℹ️ ❓ 规则未命中（com.kylin.read）：30 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×25 · MatchTimeout×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.pages.main.MainFragmentActivity","windowStartMs":1798272445060,"scans":30,"statuses":{"not_matched":25,"MatchTimeout":5},"groups"…
- [12-26 16:08:26]ℹ️ ❓ 规则未命中（com.kylin.read）：83 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×83 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.component.shortvideo.impl.fullscreen.ShortSeriesLandActivity","windowStartMs":1798272498294,"scans":83,"statuses":{"not_matched":…
- [12-26 16:08:27]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.kylin.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-26 16:09:28]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.kylin.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-26 16:10:00]ℹ️ ❓ 规则未命中（com.kylin.read）：29 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×15 · node_unavailable×6 · query_child_unavailable×3 · MatchTimeout×5 · 样本[规则1] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.component.shortvideo.impl.fullscreen.ShortSeriesLandActivity","windowStartMs":1798272506314,"scans":29,"statuses":{"not_matched":…
- [12-26 16:10:08]ℹ️ ❓ 规则未命中（com.kylin.read）：170 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×164 · query_child_unavailable×6 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.component.shortvideo.impl.fullscreen.ShortSeriesLandActivity","windowStartMs":1798272600228,"scans":170,"statuses":{"not_matched"…
- [12-26 16:10:28]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.kylin.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-26 16:11:29]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.kylin.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-26 16:12:11]ℹ️ ❓ 规则未命中（com.kylin.read）：40 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×35 · MatchTimeout×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.component.shortvideo.impl.fullscreen.ShortSeriesLandActivity","windowStartMs":1798272608302,"scans":40,"statuses":{"not_matched":…
- [12-26 16:12:19]ℹ️ ❓ 规则未命中（com.kylin.read）：158 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×155 · node_unavailable×3 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.component.shortvideo.impl.fullscreen.ShortSeriesLandActivity","windowStartMs":1798272731387,"scans":158,"statuses":{"not_matched"…
- [12-26 16:12:30]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.kylin.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-26 16:13:30]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.kylin.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-26 16:14:30]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.kylin.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-26 16:15:07]ℹ️ 🧭 应用暂无规则（miui.systemui.plugin）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-26 16:15:07]ℹ️ ❓ 规则未命中（com.kylin.read）：33 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×28 · MatchTimeout×5 · 样本[规则2] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.component.shortvideo.impl.fullscreen.ShortSeriesLandActivity","windowStartMs":1798272779049,"scans":33,"statuses":{"not_matched":…
- [12-26 16:15:15]ℹ️ ❓ 规则未命中（com.kylin.read）：225 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×225 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.component.shortvideo.impl.fullscreen.ShortSeriesLandActivity","windowStartMs":1798272907182,"scans":225,"statuses":{"not_matched"…
- [12-26 16:15:31]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.kylin.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-26 16:15:43]ℹ️ ❓ 规则未命中（com.kylin.read）：40 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×35 · MatchTimeout×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.component.shortvideo.impl.fullscreen.ShortSeriesLandActivity","windowStartMs":1798272915276,"scans":40,"statuses":{"not_matched":…
- [12-26 16:15:51]ℹ️ ❓ 规则未命中（com.kylin.read）：139 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×135 · node_unavailable×4 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.component.shortvideo.impl.fullscreen.ShortSeriesLandActivity","windowStartMs":1798272943814,"scans":139,"statuses":{"not_matched"…
- [12-26 16:16:32]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.kylin.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-26 16:17:32]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.kylin.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-26 16:18:32]ℹ️ ❓ 规则未命中（com.kylin.read）：34 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×29 · MatchTimeout×5 · 样本[规则1] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.component.shortvideo.impl.fullscreen.ShortSeriesLandActivity","windowStartMs":1798273088112,"scans":34,"statuses":{"not_matched":…
- [12-26 16:18:41]ℹ️ ❓ 规则未命中（com.kylin.read）：171 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×171 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.component.shortvideo.impl.fullscreen.ShortSeriesLandActivity","windowStartMs":1798273112492,"scans":171,"statuses":{"not_matched"…
- [12-26 16:18:43]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.kylin.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-26 16:19:44]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.kylin.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-26 16:19:45]ℹ️ ❓ 规则未命中（com.kylin.read）：35 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×30 · MatchTimeout×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.component.shortvideo.impl.fullscreen.ShortSeriesLandActivity","windowStartMs":1798273121021,"scans":35,"statuses":{"not_matched":…
- [12-26 16:19:53]ℹ️ ❓ 规则未命中（com.kylin.read）：139 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×129 · node_unavailable×10 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.component.shortvideo.impl.fullscreen.ShortSeriesLandActivity","windowStartMs":1798273185449,"scans":139,"statuses":{"not_matched"…
- [12-26 16:20:44]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.kylin.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-26 16:21:44]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.kylin.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-26 16:22:46]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.kylin.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-26 16:23:46]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.kylin.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-26 16:24:47]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.kylin.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-26 16:25:48]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.kylin.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-26 16:26:52]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.kylin.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-26 16:26:52]ℹ️ ❓ 规则未命中（tv.danmaku.bili）：6 轮评估未命中 · 组[订阅667·开屏广告 / 订阅667·青少年模式-全局] · not_matched×3 · MatchTimeout×3 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"tv.danmaku.bili.MainActivityV2","windowStartMs":1798271920413,"scans":6,"statuses":{"not_matched":3,"MatchTimeout":3},"groups":["订阅667·开屏广告","订阅6…
- [12-26 16:26:52]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme）：6 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×6 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.main.MainActivity","windowStartMs":1798272027387,"scans":6,"statuses":{"not_matched":6},"groups":["订阅667·开屏广告"],"sampleR…
- [12-26 16:26:52]ℹ️ ❓ 规则未命中（com.smzdm.client.android）：20 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·青少年模式-全局] · not_matched×16 · MatchTimeout×4 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.smzdm.client.android.app.home.newstyle.MainActivity","windowStartMs":1798272072306,"scans":20,"statuses":{"not_matched":16,"MatchTimeout":4},…
- [12-26 16:26:52]ℹ️ ❓ 规则未命中（com.kylin.read）：1475 轮评估未命中（节流汇总：15 窗口同款 · 自 1798273193609） · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×1429 · MatchTimeout×46 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.component.shortvideo.impl.fullscreen.ShortSeriesLandActivity","windowStartMs":1798273193609,"scans":1475,"statuses":{"not_matched…

## 4. 异常与失败
- [12-26 15:55:40] 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := false，与首页「暂停防护」按钮语义一致）
- [12-26 15:56:05] 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := true，与首页「暂停防护」按钮语义一致）
- [12-26 15:58:20] 🔁 点击后广告疑似仍在（tv.danmaku.bili · 开屏广告 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E1-3knwt ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-26 16:00:49] 🔁 点击后广告疑似仍在（com.sgcc.wsgw.cn · 开屏广告-全局 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E2-3nv9s ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-26 16:01:28] 🔁 点击后广告疑似仍在（com.greenpoint.android.mc10086.activity · 开屏广告 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E3-3op0k ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-26 16:01:41] 🔁 点击后广告疑似仍在（com.ct.client · 开屏广告 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E4-3oyod ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- 上次崩溃堆栈: 无

## 5. 统计摘要
- 详细窗口(120 条内): 执行动作 4 · 动作失败 0 · 匹配未命中汇总 23 · 记录共 91 条
- 失败原因链: 规则未参与评估 10 · 点击后广告疑似仍在 4 · 引擎闸门拦截 29
- 跳过结果链: 已确认广告消失 2 · 结果未确认 2（eventId 关联动作行）
- 匹配性能窗口(最近样本): 事件→动作 20/71(n=4) · 事件→首扫 86/805(n=64) · 动作API耗时 27/157(n=4)（p50/p95, ms）
- 检出通道窗口: 命中 n=4〔event 2 · root 2〕｜稳态命中 1（25%）｜地板补偿派发 1260 次
- 应用触发榜: 中国电信(com.ct.client) 1 次（动作执行口径，非确认跳过）
- 应用触发榜: 中国移动(com.greenpoint.android.mc10086.activity) 1 次（动作执行口径，非确认跳过）
- 应用触发榜: 网上国网(com.sgcc.wsgw.cn) 1 次（动作执行口径，非确认跳过）
- 应用触发榜: 哔哩哔哩(tv.danmaku.bili) 1 次（动作执行口径，非确认跳过）

## 6. 日志说明
- 采集范围: 详细引擎日志表(上限 1200 条,本次取最近 120 条) + 触发记录表(上限 500 条,本次取 30 条) + 崩溃存档(≤20 份,非删除式读取)
- 统计口径: 「进程本次启动」计数为本次进程生命周期累计;「窗口」指本次上传所取日志条数范围;能耗口径与 7.15.14 一致(系数估算,非实测)
- 失败诊断链: 规则未参与评估(停用/不兼容/版本门槛/页面不适用) · 规则未命中(含首个未命中样本) · 动作失败(细分节点不可见/拒绝点击/手势缺失) · 点击后广告疑似仍在(代理信号) · 引擎闸门拦截
- 跳过结果状态机(v8.1.1): 动作成功后 8s 观察窗内——同规则不再命中或页面切换 → splash_dismissed；无后续证据 → result_unknown；同规则再次命中 → action_no_effect 链。同一 eventId 贯穿动作行与结果行
- 性能口径: p50/p95 为最近 64 个样本的分布，事件→动作为「事件到达→动作完成」粗口径（含排队），扫描→命中为单轮扫描内首个命中耗时
- 口径说明(v8.1.8): 「执行动作/触发/累计触发」= 动作执行成功，不等于广告确认消失；只有「已确认广告消失」才是确认口径（动作行与结果行经 eventId 关联）
- 脱敏说明: 手机号/身份证/邮箱/IPv4 在提交前后双层脱敏;屏幕内容不会上传;订阅与规则数据仅含包名/类名/选择器文本
