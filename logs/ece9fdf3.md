<!-- skip-ad-record:{"schema":2,"type":"engine-log","device":"ece9fdf3","model":"Xiaomi 2512BPNDAC","android":"17","sdk":37,"ver":"2.1.47","code":97900,"ch":"72小时自动","at":"2026-12-20T14:55:00Z"} -->

## 0. 批次历史（本设备上传事务日志，最近 1 次）
| 时间 | 版本 | 动作 | 确认消失 | 未命中 | 失败 |
|---|---|---|---|---|---|
| 2026-12-20 22:55 | v2.1.47 | 5 | 3 | 14 | 0 |

## 1. 基本环境
- 应用: 开屏卫士 v2.1.47 (97900) · 通道 gkd
- 设备: Xiaomi 2512BPNDAC (nezha), Android 17 (SDK 37)
- 上传设备号: ece9fdf3（安装内稳定随机标识，用于日志归并关联，非硬件标识）
- 引擎状态: 无障碍服务运行中
- 上传时前台应用: com.tencent.mm
- 进程本次启动: 无障碍事件 2164 · 规则扫描 661 · 拦截总数(累计) 5
- 上传通道: 72小时自动
- 能耗估算: 951 µWh（事件 2164×0.22 + 扫描 661×0.72，系数估算非实测）

## 2. 最新触发记录（最多 30 条）
- [12-20 21:25:52] ⚡ 执行动作（音乐 · 开屏广告 · 规则）：clickCenter · 成功 · 检出:/root/fresh/79ms {"kind":"action_performed","message":"⚡ 执行动作（音乐 · 开屏广告 · 规则）：clickCenter · 成功 · 检出:/root/fresh/79ms","actionType":"clickCenter","result":true,"durationMs":155,"… · ✅已确认广告消失
- [12-20 21:24:27] ⚡ 执行动作（音乐 · 开屏广告 · 规则）：clickCenter · 成功 · 检出:/verify/fresh/2ms {"kind":"action_performed","message":"⚡ 执行动作（音乐 · 开屏广告 · 规则）：clickCenter · 成功 · 检出:/verify/fresh/2ms","actionType":"clickCenter","result":true,"durationMs":162,… · 🔁点击后广告疑似仍在
- [12-20 21:24:18] ⚡ 执行动作（智能服务 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/root/fresh/118ms {"kind":"action_performed","message":"⚡ 执行动作（智能服务 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/root/fresh/118ms","actionType":"clickNode","result":true,"durationMs":10,… · ❔结果未确认
- [12-20 20:54:25] ⚡ 执行动作（小米运动健康 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/foreground/fresh/0ms {"kind":"action_performed","message":"⚡ 执行动作（小米运动健康 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/foreground/fresh/0ms","actionType":"clickNode","result":true,"durationM… · ✅已确认广告消失
- [12-20 20:53:49] ⚡ 执行动作（智能服务 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/root/fresh/110ms {"kind":"action_performed","message":"⚡ 执行动作（智能服务 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/root/fresh/110ms","actionType":"clickNode","result":true,"durationMs":10,… · ❔结果未确认

## 3. 详细执行记录（引擎日志最近 120 条，时间正序；表内保留最近 1200 条）
- [12-20 20:46:16]⚠️ 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := false，与首页「暂停防护」按钮语义一致）
- [12-20 20:46:16]ℹ️ 🧩 内嵌订阅已启用：id667的GKD订阅🚀（id=667 · 1014 款应用）
- [12-20 20:46:16]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-20 20:46:16]ℹ️ 📦 厂商预装应用补充规则已合入本地订阅（批次 v13）：新增 14 款：com.hihonor.cloudmusic、com.hihonor.youku.video、com.hihonor.health、cn.longniu.pages、com.chuange.youjia、com.yxl.medicinemanager、com.zhaopin.social、com.douban.frodo、c
- [12-20 20:46:16]ℹ️ 🛡️ 豆瓣开屏误触治理（#2237）：上游订阅坐标点击组已默认停用，官方安全规则（文本/控件面，无坐标）已合入本地订阅——需要坐标兜底可在订阅页按应用重开
- [12-20 20:46:16]ℹ️ 🛡️ 微信朋友圈误触治理（#2302）：上游订阅朋友圈规则组已默认停用（头像启发式坐标 + 任意页返回键 = 误触源），官方精准版已合入本地订阅（默认关：文字/结构点击 + 隐藏广告标记坐标限 3 次 + 返回键只救广告落地页）——需要朋友圈广告跳过的请在订阅页开启官方组
- [12-20 20:46:16]ℹ️ 🛡️ 拼多多 back 误触治理（#2804）：上游订阅弹窗广告规则组已默认停用（返回键动作挂在首页主框架上——点个人中心被弹回首页的误触源），官方安全版已合入本地订阅（只点结构关闭钮，绝不按返回键）——需要弹窗跳过的请在订阅页开启安全版组
- [12-20 20:46:17]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-20 20:47:15]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-20 20:47:15]ℹ️ ✅ 全局规则组审计：3 组启用、全局规则 4 条——开屏广告-全局链路健康（普通应用由全局组兜底命中）
- [12-20 20:47:17]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-20 20:47:17]ℹ️ ⏸️ 扫描未执行（matching_disabled）——引擎闸门拦截，广告不会被处理
- [12-20 20:47:20]⚠️ 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := true，与首页「暂停防护」按钮语义一致）
- [12-20 20:47:39]ℹ️ 🧭 应用暂无规则（com.miui.securitycenter）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-20 20:47:39]ℹ️ 🧱 规则未参与评估（com.miui.securitycenter）：已停用组[功能类-USB安装应用,自动点击[继续安装]/功能类-禁止获取定位/功能类-使用返回退出时直接点击[退出] 等10组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-USB安装应用,自动点击[继续安装]","功能类-禁止获取定位","功能类-使用返回退出时直接点击[退出]","功能类-电量已低于20%","功能类-高敏感权限自动确定","功能类-应用信息页-自启动提示","功能类-自动允…
- [12-20 20:48:12]ℹ️ 🧭 应用暂无规则（com.android.permissioncontroller）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-20 20:48:12]ℹ️ 🧱 规则未参与评估（com.android.permissioncontroller）：已停用组[权限提示-定位权限/权限提示-vivo-指定媒体内容] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["权限提示-定位权限","权限提示-vivo-指定媒体内容"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-20 20:48:29]ℹ️ 🧭 应用暂无规则（com.miui.personalassistant）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-20 20:48:54]ℹ️ 🧭 应用暂无规则（com.miui.securityinputmethod）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-20 20:49:11]ℹ️ 🧭 应用暂无规则（com.miui.notes）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-20 20:49:50]⚠️ ⚠️ 无障碍服务已断开（切换自动化模式）
- [12-20 20:49:50]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakServicePrivileged）· 引擎开始监听 
- [12-20 20:50:51]ℹ️ ❓ 规则未命中（com.huluxia.gametools）：176 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · node_unavailable×20 · not_matched×152 · query_child_unavailable×4 ——上传日志可帮我们补规则 {"activityId":"com.huluxia.widget.x5web.BrowserActivity","windowStartMs":1797771043444,"scans":176,"statuses":{"node_unavailable":20,"not_matched":152,"query_ch…
- [12-20 20:50:54]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.huluxia.gametools）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-20 20:51:34]ℹ️ ❓ 规则未命中（my.maya.android）：282 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · node_unavailable×8 · not_matched×274 ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomActivity","windowStartMs":1797771086212,"scans":282,"statuses":{"node_unavailable":8,"not_…
- [12-20 20:51:36]ℹ️ ⏸️ 扫描未执行（rules_not_alive · my.maya.android）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-20 20:51:46]ℹ️ 🧱 规则未参与评估（com.tencent.mm）：已停用组[分段广告-朋友圈广告/功能类-微信设备快捷登录/功能类-自动授权登录 等45组] · 当前页面(ImproveSnsTimelineUI)不适用规则 10 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-朋友圈广告","功能类-微信设备快捷登录","功能类-自动授权登录","功能类-微信读书网页版扫码登录自动授权","功能类-自动领取红包","功能类-自动[关闭]已抢完的红包","功能类-自动[选中]发送原图","功能类-…
- [12-20 20:51:51]ℹ️ 🧭 应用暂无规则（com.tencent.wetype）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-20 20:53:12]ℹ️ ❓ 规则未命中（com.huluxia.gametools）：32 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×24 · node_unavailable×4 · MatchTimeout×4 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.huluxia.ui.bbs.SoftwareCategoryActivity","windowStartMs":1797771051540,"scans":32,"statuses":{"not_matched":24,"node_unavailable":4,"MatchTim…
- [12-20 20:53:20]ℹ️ ❓ 规则未命中（com.huluxia.gametools）：254 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×248 · query_child_unavailable×6 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.huluxia.ui.bbs.TopicDetailActivity","windowStartMs":1797771192718,"scans":254,"statuses":{"not_matched":248,"query_child_unavailable":6},"gro…
- [12-20 20:53:23]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.huluxia.gametools）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-20 20:53:48]ℹ️ 🧭 应用暂无规则（com.xiaomi.market）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-20 20:53:48]ℹ️ 🧱 规则未参与评估（com.xiaomi.market）：已停用组[全屏广告-弹窗广告/局部广告-卡片广告/功能类-忽略升级 等9组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告-弹窗广告","局部广告-卡片广告","功能类-忽略升级","权限提示-通知权限","局部广告-个性化推荐卡片","功能类-自动点击[查看全部升级]","功能类-移动数据更新弹窗点击继续","功能类-[安装新版本需要关闭应用…
- [12-20 20:53:49]ℹ️ 🧱 规则未参与评估（com.miui.systemAdSolution）：已停用组[分段广告-为什么不希望看到这条推广] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-为什么不希望看到这条推广"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-20 20:53:49]ℹ️ ⚡ 执行动作（智能服务 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/root/fresh/110ms {"kind":"action_performed","message":"⚡ 执行动作（智能服务 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/root/fresh/110ms","actionType":"clickNode","result":true,"durationMs":10,…
- [12-20 20:53:56]ℹ️ 🧭 应用暂无规则（miui.systemui.plugin）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-20 20:53:58]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-20 20:54:25]ℹ️ 🧱 规则未参与评估（com.mi.health）：已停用组[评价提示/权限提示-后台运行/全屏广告 等6组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["评价提示","权限提示-后台运行","全屏广告","更新提示","通知提示-公告栏","权限提示-麦克风"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-20 20:54:25]ℹ️ ❔ 跳过结果未确认（com.miui.systemAdSolution · 开屏广告-全局 · 规则）：观察窗内无后续评估证据（页面可能已切换但无规则活动）· E1-55ddr {"eventId":"E1-55ddr","appId":"com.miui.systemAdSolution","groupName":"开屏广告-全局","ruleName":"","evidence":"none","successAt":1797771229183,"settleAt":179****2656…
- [12-20 20:54:25]ℹ️ ⚡ 执行动作（小米运动健康 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/foreground/fresh/0ms {"kind":"action_performed","message":"⚡ 执行动作（小米运动健康 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/foreground/fresh/0ms","actionType":"clickNode","result":true,"durationM…
- [12-20 20:55:14]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-20 20:56:37]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-20 20:56:37]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-20 21:04:31]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-20 21:05:43]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-20 21:07:40]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-20 21:09:12]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-20 21:10:47]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-20 21:14:38]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-20 21:16:07]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-20 21:17:56]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-20 21:20:23]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-20 21:20:30]ℹ️ 🧭 应用暂无规则（com.miui.personalassistant）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-20 21:20:30]ℹ️ 🧭 应用暂无规则（com.miui.notes）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-20 21:20:30]ℹ️ 🧭 应用暂无规则（com.miui.securitycenter）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-20 21:20:32]ℹ️ 🧱 规则未参与评估（com.tencent.mm）：已停用组[分段广告-朋友圈广告/功能类-微信设备快捷登录/功能类-自动授权登录 等45组] · 当前页面(LauncherUI)不适用规则 17 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-朋友圈广告","功能类-微信设备快捷登录","功能类-自动授权登录","功能类-微信读书网页版扫码登录自动授权","功能类-自动领取红包","功能类-自动[关闭]已抢完的红包","功能类-自动[选中]发送原图","功能类-…
- [12-20 21:20:35]ℹ️ ❓ 规则未命中（com.tencent.mm）：28 轮评估未命中 · 组[本地·分段广告-朋友圈广告] · not_matched×12 · PrerequisitePending×16 · 样本[①点击[广告]] ——上传日志可帮我们补规则 {"activityId":"com.tencent.mm.plugin.sns.ui.improve.ImproveSnsTimelineUI","windowStartMs":1797771106607,"scans":28,"statuses":{"not_matched":12,"PrerequisitePen…
- [12-20 21:20:35]ℹ️ ✅ 跳过结果确认（com.mi.health · 开屏广告-全局 · 规则）：目标消失+页面切换 · 1570069ms 内取得证据 · E2-565k5 {"eventId":"E2-565k5","appId":"com.mi.health","activityId":"com.xiaomi.fitness.login.ad.SplashAdActivity","groupName":"开屏广告-全局","ruleName":"","evidence":"目标消失+页…
- [12-20 21:20:44]ℹ️ ❓ 规则未命中（com.tencent.mm）：308 轮评估未命中 · 组[本地·分段广告-朋友圈广告] · not_matched×132 · PrerequisitePending×176 · 样本[①点击[广告]] ——上传日志可帮我们补规则 {"activityId":"com.tencent.mm.plugin.sns.ui.improve.ImproveSnsTimelineUI","windowStartMs":1797772835770,"scans":308,"statuses":{"not_matched":132,"PrerequisiteP…
- [12-20 21:20:50]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-20 21:22:30]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-20 21:23:08]ℹ️ ❓ 规则未命中（com.tencent.mm）：119 轮评估未命中 · 组[本地·分段广告-朋友圈广告] · not_matched×48 · PrerequisitePending×68 · node_unavailable×3 · 样本[①点击[广告]] ——上传日志可帮我们补规则 {"activityId":"com.tencent.mm.plugin.sns.ui.improve.ImproveSnsTimelineUI","windowStartMs":1797772844111,"scans":119,"statuses":{"not_matched":48,"PrerequisitePe…
- [12-20 21:24:04]ℹ️ 🧱 规则未参与评估（com.autonavi.minimap）：已停用组[更新提示/功能类-截屏分享/局部广告-首页上方消息提醒 等8组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["更新提示","功能类-截屏分享","局部广告-首页上方消息提醒","局部广告-首页签到卡片","局部广告-卡片广告","全屏广告","功能类-一键点亮角落","权限提示-授权蓝牙"],"versionFilteredRules":0…
- [12-20 21:24:17]ℹ️ 🧭 应用暂无规则（com.xiaomi.market）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-20 21:24:17]ℹ️ 🧱 规则未参与评估（com.xiaomi.market）：已停用组[全屏广告-弹窗广告/局部广告-卡片广告/功能类-忽略升级 等9组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告-弹窗广告","局部广告-卡片广告","功能类-忽略升级","权限提示-通知权限","局部广告-个性化推荐卡片","功能类-自动点击[查看全部升级]","功能类-移动数据更新弹窗点击继续","功能类-[安装新版本需要关闭应用…
- [12-20 21:24:18]ℹ️ 🧱 规则未参与评估（com.miui.systemAdSolution）：已停用组[分段广告-为什么不希望看到这条推广] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-为什么不希望看到这条推广"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-20 21:24:18]ℹ️ ⚡ 执行动作（智能服务 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/root/fresh/118ms {"kind":"action_performed","message":"⚡ 执行动作（智能服务 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/root/fresh/118ms","actionType":"clickNode","result":true,"durationMs":10,…
- [12-20 21:24:27]ℹ️ 🧱 规则未参与评估（com.miui.player）：已停用组[局部广告-悬浮广告/局部广告-横幅广告/全屏广告-弹窗广告 等8组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["局部广告-悬浮广告","局部广告-横幅广告","全屏广告-弹窗广告","全屏广告-弹窗广告（部分误触）","功能类-看广告视频领VIP","局部广告-主界面卡片广告","分段广告-首页卡片广告","全屏广告-体验臻品音质"],"ve…
- [12-20 21:24:27]ℹ️ ❔ 跳过结果未确认（com.miui.systemAdSolution · 开屏广告-全局 · 规则）：观察窗内无后续评估证据（页面可能已切换但无规则活动）· E3-68ku8 {"eventId":"E3-68ku8","appId":"com.miui.systemAdSolution","groupName":"开屏广告-全局","ruleName":"","evidence":"none","successAt":1797773058433,"settleAt":179****0674…
- [12-20 21:24:27]ℹ️ ⚡ 执行动作（音乐 · 开屏广告 · 规则）：clickCenter · 成功 · 检出:/verify/fresh/2ms {"kind":"action_performed","message":"⚡ 执行动作（音乐 · 开屏广告 · 规则）：clickCenter · 成功 · 检出:/verify/fresh/2ms","actionType":"clickCenter","result":true,"durationMs":162,…
- [12-20 21:24:28]⚠️ 🔁 点击后广告疑似仍在（com.miui.player · 开屏广告 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E4-68s7n ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-20 21:24:36]ℹ️ ✅ 跳过结果确认（com.miui.player · 开屏广告 · 规则）：页面切换 · 8162ms 内取得证据 · E4-68s7n {"eventId":"E4-68s7n","appId":"com.miui.player","activityId":"com.tencent.qqmusiclite.activity.SplashAdActivity","groupName":"开屏广告","ruleName":"","evidence":"页面…
- [12-20 21:24:37]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.miui.player）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-20 21:25:42]ℹ️ ❓ 规则未命中（com.huluxia.gametools）：36 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×28 · node_unavailable×4 · MatchTimeout×4 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.huluxia.ui.bbs.TopicDetailActivity","windowStartMs":1797771200755,"scans":36,"statuses":{"not_matched":28,"node_unavailable":4,"MatchTimeout"…
- [12-20 21:25:42]ℹ️ ❓ 规则未命中（my.maya.android）：30 轮评估未命中 · 组[订阅667·更新提示-全局 / 订阅667·青少年模式-全局 / 订阅667·开屏广告-全局] · not_matched×22 · node_unavailable×4 · MatchTimeout×4 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.im.business.setting.ui.GroupChatProfileActivity2","windowStartMs":1797771094221,"scans":30,"statuses":{"not_matched":22,…
- [12-20 21:25:42]ℹ️ ❓ 规则未命中（com.tencent.mm）：268 轮评估未命中（节流汇总：2 窗口同款 · 自 1797772988613） · 组[本地·分段广告-朋友圈广告] · not_matched×116 · PrerequisitePending×152 · 样本[①点击[广告]] ——上传日志可帮我们补规则 {"activityId":"com.tencent.mm.plugin.sns.ui.improve.ImproveSnsTimelineUI","windowStartMs":1797772988613,"scans":268,"statuses":{"not_matched":116,"PrerequisiteP…
- [12-20 21:25:42]ℹ️ ❓ 规则未命中（com.autonavi.minimap）：60 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×60 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.autonavi.map.activity.NewMapActivity","windowStartMs":1797773044243,"scans":60,"statuses":{"not_matched":60},"groups":["订阅667·开屏广告"],"sampleR…
- [12-20 21:25:52]ℹ️ ⚡ 执行动作（音乐 · 开屏广告 · 规则）：clickCenter · 成功 · 检出:/root/fresh/79ms {"kind":"action_performed","message":"⚡ 执行动作（音乐 · 开屏广告 · 规则）：clickCenter · 成功 · 检出:/root/fresh/79ms","actionType":"clickCenter","result":true,"durationMs":155,"…
- [12-20 21:26:00]ℹ️ ✅ 跳过结果确认（com.miui.player · 开屏广告 · 规则）：页面切换 · 8058ms 内取得证据 · E5-6allt {"eventId":"E5-6allt","appId":"com.miui.player","activityId":"com.tencent.qqmusiclite.activity.SplashAdActivity","groupName":"开屏广告","ruleName":"","evidence":"页面…
- [12-20 21:26:07]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-20 21:31:33]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-20 21:32:43]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-20 21:34:15]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-20 21:36:15]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-20 21:37:18]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-20 21:55:18]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-20 22:19:31]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-20 22:37:29]ℹ️ 🧱 规则未参与评估（com.tencent.mm）：已停用组[分段广告-朋友圈广告/功能类-微信设备快捷登录/功能类-自动授权登录 等45组] · 当前页面(LauncherUI)不适用规则 17 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-朋友圈广告","功能类-微信设备快捷登录","功能类-自动授权登录","功能类-微信读书网页版扫码登录自动授权","功能类-自动领取红包","功能类-自动[关闭]已抢完的红包","功能类-自动[选中]发送原图","功能类-…
- [12-20 22:37:29]ℹ️ 🧭 应用暂无规则（com.miui.securitycenter）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-20 22:37:31]ℹ️ 🧭 应用暂无规则（com.tencent.wetype）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-20 22:38:35]ℹ️ 🧭 应用暂无规则（com.miui.contentextension）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-20 22:38:53]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-20 22:38:53]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-20 22:40:15]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-20 22:41:17]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-20 22:43:22]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-20 22:45:58]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-20 22:46:52]ℹ️ ❓ 规则未命中（com.tencent.mm）：134 轮评估未命中（节流汇总：1 窗口同款 · 自 1797778002126） · 组[本地·分段广告-朋友圈广告] · not_matched×55 · PrerequisitePending×76 · node_unavailable×3 · 样本[①点击[广告]] ——上传日志可帮我们补规则 {"activityId":"com.tencent.mm.plugin.profile.ui.ContactInfoUI","windowStartMs":1797778002126,"scans":134,"statuses":{"not_matched":55,"PrerequisitePending":76,"…
- [12-20 22:47:31]ℹ️ 🧱 规则未参与评估（com.tencent.mm）：已停用组[分段广告-朋友圈广告/功能类-微信设备快捷登录/功能类-自动授权登录 等45组] · 当前页面(ContactInfoUI)不适用规则 10 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-朋友圈广告","功能类-微信设备快捷登录","功能类-自动授权登录","功能类-微信读书网页版扫码登录自动授权","功能类-自动领取红包","功能类-自动[关闭]已抢完的红包","功能类-自动[选中]发送原图","功能类-…
- [12-20 22:48:05]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-20 22:49:06]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-20 22:51:01]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-20 22:52:58]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-20 22:53:32]ℹ️ 🧭 应用暂无规则（com.miui.securitycenter）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-20 22:55:00]ℹ️ ❓ 规则未命中（com.yifeng.tools）：108 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×102 · node_unavailable×4 · query_child_unavailable×2 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.yifeng.tools.activity.MainActivityUseGesture","windowStartMs":1797773159390,"scans":108,"statuses":{"not_matched":102,"node_unavailable":4,"q…
- [12-20 22:55:00]ℹ️ ❓ 规则未命中（com.tencent.mm）：504 轮评估未命中（节流汇总：5 窗口同款 · 自 1797778012625） · 组[本地·分段广告-朋友圈广告] · not_matched×213 · PrerequisitePending×288 · node_unavailable×3 · 样本[①点击[广告]] ——上传日志可帮我们补规则 {"activityId":"com.tencent.mm.plugin.profile.ui.ContactInfoUI","windowStartMs":1797778012625,"scans":504,"statuses":{"not_matched":213,"PrerequisitePending":288…

## 4. 异常与失败
- [12-20 20:46:16] 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := false，与首页「暂停防护」按钮语义一致）
- [12-20 20:47:20] 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := true，与首页「暂停防护」按钮语义一致）
- [12-20 20:49:50] ⚠️ 无障碍服务已断开（切换自动化模式）
- [12-20 21:24:28] 🔁 点击后广告疑似仍在（com.miui.player · 开屏广告 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E4-68s7n ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- 上次崩溃堆栈: 无

## 5. 统计摘要
- 详细窗口(120 条内): 执行动作 5 · 动作失败 0 · 匹配未命中汇总 14 · 记录共 106 条
- 失败原因链: 规则未参与评估 18 · 点击后广告疑似仍在 1 · 引擎闸门拦截 35
- 跳过结果链: 已确认广告消失 3 · 结果未确认 2（eventId 关联动作行）
- 匹配性能窗口(最近样本): 事件→动作 79/110(n=5) · 事件→首扫 16/801(n=64) · 动作API耗时 10/155(n=5)（p50/p95, ms）
- 检出通道窗口: 命中 n=5〔root 3 · foreground 1 · verify 1〕｜地板补偿派发 359 次
- 应用触发榜: 音乐(com.miui.player) 2 次（动作执行口径，非确认跳过）
- 应用触发榜: 智能服务(com.miui.systemAdSolution) 2 次（动作执行口径，非确认跳过）
- 应用触发榜: 小米运动健康(com.mi.health) 1 次（动作执行口径，非确认跳过）

## 6. 日志说明
- 采集范围: 详细引擎日志表(上限 1200 条,本次取最近 120 条) + 触发记录表(上限 500 条,本次取 30 条) + 崩溃存档(≤20 份,非删除式读取)
- 统计口径: 「进程本次启动」计数为本次进程生命周期累计;「窗口」指本次上传所取日志条数范围;能耗口径与 7.15.14 一致(系数估算,非实测)
- 失败诊断链: 规则未参与评估(停用/不兼容/版本门槛/页面不适用) · 规则未命中(含首个未命中样本) · 动作失败(细分节点不可见/拒绝点击/手势缺失) · 点击后广告疑似仍在(代理信号) · 引擎闸门拦截
- 跳过结果状态机(v8.1.1): 动作成功后 8s 观察窗内——同规则不再命中或页面切换 → splash_dismissed；无后续证据 → result_unknown；同规则再次命中 → action_no_effect 链。同一 eventId 贯穿动作行与结果行
- 性能口径: p50/p95 为最近 64 个样本的分布，事件→动作为「事件到达→动作完成」粗口径（含排队），扫描→命中为单轮扫描内首个命中耗时
- 口径说明(v8.1.8): 「执行动作/触发/累计触发」= 动作执行成功，不等于广告确认消失；只有「已确认广告消失」才是确认口径（动作行与结果行经 eventId 关联）
- 脱敏说明: 手机号/身份证/邮箱/IPv4 在提交前后双层脱敏;屏幕内容不会上传;订阅与规则数据仅含包名/类名/选择器文本
