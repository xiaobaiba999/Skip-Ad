<!-- skip-ad-record:{"schema":2,"type":"engine-log","device":"cef896bb","model":"vivo V2527A","android":"16","sdk":36,"ver":"2.1.32","code":96300,"ch":"72小时自动","at":"2026-12-10T13:43:30Z"} -->

## 0. 批次历史（本设备上传事务日志，最近 1 次）
| 时间 | 版本 | 动作 | 确认消失 | 未命中 | 失败 |
|---|---|---|---|---|---|
| 2026-12-10 21:43 | v2.1.32 | 2 | 1 | 22 | 0 |

## 1. 基本环境
- 应用: 开屏卫士 v2.1.32 (96300) · 通道 gkd
- 设备: vivo V2527A (PD2527), Android 16 (SDK 36)
- 上传设备号: cef896bb（安装内稳定随机标识，用于日志归并关联，非硬件标识）
- 引擎状态: 无障碍服务运行中
- 上传时前台应用: 
- 进程本次启动: 无障碍事件 4215 · 规则扫描 969 · 拦截总数(累计) 2
- 上传通道: 72小时自动
- 能耗估算: 1624 µWh（事件 4215×0.22 + 扫描 969×0.72，系数估算非实测）

## 2. 最新触发记录（最多 30 条）
- [12-10 21:17:13] ⚡ 执行动作（芝麻粒-Lovesky · 更新提示-全局 · 规则）：clickNode · 成功 {"kind":"action_performed","message":"⚡ 执行动作（芝麻粒-Lovesky · 更新提示-全局 · 规则）：clickNode · 成功","actionType":"clickNode","result":true,"durationMs":1,"subsId":667,"sub… · 🔁点击后广告疑似仍在
- [12-10 21:15:39] ⚡ 执行动作（小熊油耗 · 开屏广告-全局 · 规则）：clickCenter · 成功 {"kind":"action_performed","message":"⚡ 执行动作（小熊油耗 · 开屏广告-全局 · 规则）：clickCenter · 成功","actionType":"clickCenter","result":true,"durationMs":103,"subsId":667,"subs… · ✅已确认广告消失

## 3. 详细执行记录（引擎日志最近 120 条，时间正序；表内保留最近 1200 条）
- [12-10 21:13:30]ℹ️ 🧩 内嵌订阅已启用：id667的GKD订阅🚀（id=667 · 1014 款应用）
- [12-10 21:13:30]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-10 21:13:30]ℹ️ 📦 厂商预装应用补充规则已合入本地订阅（批次 v6）：新增 9 款：com.hihonor.cloudmusic、com.hihonor.youku.video、com.hihonor.health、cn.longniu.pages、com.chuange.youjia、com.yxl.medicinemanager、com.zhaopin.social、com.douban.frodo、com
- [12-10 21:13:30]ℹ️ 🛡️ 豆瓣开屏误触治理（#2237）：上游订阅坐标点击组已默认停用，官方安全规则（文本/控件面，无坐标）已合入本地订阅——需要坐标兜底可在订阅页按应用重开
- [12-10 21:13:30]ℹ️ 🛡️ 微信朋友圈误触治理（#2302）：上游订阅朋友圈规则组已默认停用（头像启发式坐标 + 任意页返回键 = 误触源），官方精准版已合入本地订阅（默认关：文字/结构点击 + 隐藏广告标记坐标限 3 次 + 返回键只救广告落地页）——需要朋友圈广告跳过的请在订阅页开启官方组
- [12-10 21:13:31]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-10 21:14:46]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-10 21:14:47]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-10 21:14:56]ℹ️ 🧭 应用暂无规则（com.vivo.systemuiplugin）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-10 21:14:57]ℹ️ 🧭 应用暂无规则（com.vivo.upslide）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-10 21:15:08]ℹ️ 🧭 应用暂无规则（com.vivo.permissionmanager）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-10 21:15:29]ℹ️ 🧱 规则未参与评估（com.ss.android.ugc.aweme）：已停用组[局部广告/更新提示-关闭更新弹窗/功能类-自动[查看原图] 等30组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["局部广告","更新提示-关闭更新弹窗","功能类-自动[查看原图]","权限提示-通知权限","功能类-自动勾选原图","其他-休息提醒","全屏广告-小组件弹窗","全屏广告","权限提示-录音权限","权限提示-通讯录权限","…
- [12-10 21:15:33]ℹ️ 🧱 规则未参与评估（com.autonavi.minimap）：已停用组[更新提示/功能类-截屏分享/局部广告-首页上方消息提醒 等8组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["更新提示","功能类-截屏分享","局部广告-首页上方消息提醒","局部广告-首页签到卡片","局部广告-卡片广告","全屏广告","功能类-一键点亮角落","权限提示-授权蓝牙"],"versionFilteredRules":0…
- [12-10 21:15:36]ℹ️ 🧱 规则未参与评估（com.firebear.androil）：已停用组[全屏广告/更新提示] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告","更新提示"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-10 21:15:39]ℹ️ ⚡ 执行动作（小熊油耗 · 开屏广告-全局 · 规则）：clickCenter · 成功 {"kind":"action_performed","message":"⚡ 执行动作（小熊油耗 · 开屏广告-全局 · 规则）：clickCenter · 成功","actionType":"clickCenter","result":true,"durationMs":103,"subsId":667,"subs…
- [12-10 21:15:52]ℹ️ 🧭 应用暂无规则（com.vivo.recents）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-10 21:16:38]ℹ️ 🧱 规则未参与评估（com.tencent.mobileqq）：已停用组[局部广告/分段广告/功能类-设备登录授权 等21组] · 当前页面(SplashActivity)不适用规则 1 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["局部广告","分段广告","功能类-设备登录授权","功能类-自动[勾选]同意协议","功能类-自动[勾选]原图","功能类-自动点击查看原图","更新提示","更新提示-消息页面-顶部","局部广告-聊天页面广告","局部广告-可…
- [12-10 21:16:38]ℹ️ ✅ 跳过结果确认（com.firebear.androil · 开屏广告-全局 · 规则）：目标消失+页面切换 · 58361ms 内取得证据 · E1-y8jj {"eventId":"E1-y8jj","appId":"com.firebear.androil","activityId":"com.firebear.androil.app.splash.SplashActivity","groupName":"开屏广告-全局","ruleName":"","evidence"…
- [12-10 21:16:46]ℹ️ ❓ 规则未命中（com.tencent.mobileqq）：102 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×101 · node_unavailable×1 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.tencent.mobileqq.activity.SplashActivity","windowStartMs":1796908598200,"scans":102,"statuses":{"not_matched":101,"node_unavailable":1},"grou…
- [12-10 21:16:49]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.mobileqq）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-10 21:16:56]ℹ️ 🧱 规则未参与评估（com.eg.android.AlipayGphone）：已停用组[全屏广告-关闭花呗升级弹窗/权限提示-定位权限/权限提示-通知权限 等25组] · 当前页面(AlipayLogin)不适用规则 2 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告-关闭花呗升级弹窗","权限提示-定位权限","权限提示-通知权限","更新提示-版本更新弹窗","全屏广告-小组件弹窗","全屏广告-借呗消费信贷协议","功能类-支付后自动点击完成","全屏广告-弹窗广告","全屏广告-…
- [12-10 21:17:13]ℹ️ ⚡ 执行动作（芝麻粒-Lovesky · 更新提示-全局 · 规则）：clickNode · 成功 {"kind":"action_performed","message":"⚡ 执行动作（芝麻粒-Lovesky · 更新提示-全局 · 规则）：clickNode · 成功","actionType":"clickNode","result":true,"durationMs":1,"subsId":667,"sub…
- [12-10 21:17:13]⚠️ 🔁 点击后广告疑似仍在（io.github.lovesky.sesame · 更新提示-全局 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E2-108t6 ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-10 21:17:19]ℹ️ ⏸️ 扫描未执行（rules_not_alive · io.github.lovesky.sesame）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-10 21:17:33]ℹ️ ❔ 跳过结果未确认（io.github.lovesky.sesame · 更新提示-全局 · 规则）：观察窗内无后续评估证据（页面可能已切换但无规则活动）· E2-108t6 {"eventId":"E2-108t6","appId":"io.github.lovesky.sesame","activityId":"io.github.aw1y2z.sesame.ui.miuix.MiuixMainActivity","groupName":"更新提示-全局","ruleName":"","…
- [12-10 21:17:42]ℹ️ ❓ 规则未命中（com.tencent.mobileqq）：8 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×8 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.tencent.mobileqq.activity.SplashActivity","windowStartMs":1796908606460,"scans":8,"statuses":{"not_matched":8},"groups":["订阅667·开屏广告"],"sampl…
- [12-10 21:17:50]ℹ️ ❓ 规则未命中（com.tencent.mobileqq）：74 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×74 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.tencent.mobileqq.activity.SplashActivity","windowStartMs":1796908662168,"scans":74,"statuses":{"not_matched":74},"groups":["订阅667·开屏广告"],"sam…
- [12-10 21:17:52]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.mobileqq）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-10 21:18:09]ℹ️ 🧭 应用暂无规则（com.vivo.smartoffice）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-10 21:18:53]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.mobileqq）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-10 21:19:55]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.mobileqq）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-10 21:21:08]ℹ️ ❓ 规则未命中（com.eg.android.AlipayGphone）：6 轮评估未命中 · 组[订阅667·开屏广告-小程序开屏广告] · not_matched×6 · 样本[①点击[跳过]] ——上传日志可帮我们补规则 {"windowStartMs":1796908661534,"scans":6,"statuses":{"not_matched":6},"groups":["订阅667·开屏广告-小程序开屏广告"],"sampleRule":"①点击[跳过]","sampleSelector":"@View[id=null][te…
- [12-10 21:21:10]ℹ️ ❓ 规则未命中（io.github.lovesky.sesame）：85 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×85 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"io.github.aw1y2z.sesame.ui.miuix.MiuixMainActivity","windowStartMs":1796908653468,"scans":85,"statuses":{"not_matched":85},"groups":["订阅667·开屏广告-…
- [12-10 21:21:18]ℹ️ ❓ 规则未命中（io.github.lovesky.sesame）：249 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×237 · query_child_unavailable×12 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"io.github.aw1y2z.sesame.ui.miuix.MiuixMainActivity","windowStartMs":1796908870703,"scans":249,"statuses":{"not_matched":237,"query_child_unavaila…
- [12-10 21:21:21]ℹ️ ⏸️ 扫描未执行（rules_not_alive · io.github.lovesky.sesame）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-10 21:25:38]ℹ️ 🧭 应用暂无规则（com.vivo.upslide）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-10 21:26:07]ℹ️ 🧭 应用暂无规则（fun.fpa）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-10 21:26:34]ℹ️ 🧱 规则未参与评估（com.xunmeng.pinduoduo）：已停用组[更新提示/全屏广告-弹窗广告/局部广告-悬浮广告 等26组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["更新提示","全屏广告-弹窗广告","局部广告-悬浮广告","局部广告-商品详情页视频讲解窗口","功能类-多多视频每日自动签到","功能类-[上滑]继续看视频","功能类-发送图片时自动勾选原图","全屏广告-下单后出现的弹窗",…
- [12-10 21:26:43]ℹ️ ❓ 规则未命中（com.xunmeng.pinduoduo）：47 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×47 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.xunmeng.pinduoduo.ui.activity.MainFrameActivity","windowStartMs":1796909194923,"scans":47,"statuses":{"not_matched":47},"groups":["订阅667·开屏广告…
- [12-10 21:26:47]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.xunmeng.pinduoduo）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-10 21:26:57]ℹ️ 🧱 规则未参与评估（com.jingdong.app.mall）：已停用组[局部广告-购物车页面砸金蛋/局部广告-悬浮广告/权限提示-通知权限 等14组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["局部广告-购物车页面砸金蛋","局部广告-悬浮广告","权限提示-通知权限","全屏广告-弹窗广告","局部广告-横幅广告","功能类-京东账号登录授权","局部广告-支付页面产品推荐","全屏广告-购物车页面支付成功弹窗广告","…
- [12-10 21:27:06]ℹ️ ❓ 规则未命中（com.jingdong.app.mall）：69 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×67 · query_child_unavailable×2 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.jingdong.app.mall.MainFrameActivity","windowStartMs":1796909217868,"scans":69,"statuses":{"not_matched":67,"query_child_unavailable":2},"grou…
- [12-10 21:27:08]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.jingdong.app.mall）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-10 21:27:10]ℹ️ 🧭 应用暂无规则（com.vivo.ai.ime.nex）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-10 21:28:08]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.jingdong.app.mall）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-10 21:29:08]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.jingdong.app.mall）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-10 21:29:32]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-10 21:30:09]ℹ️ ❓ 规则未命中（com.jingdong.app.mall）：7 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×7 · 样本[规则1] ——上传日志可帮我们补规则 {"activityId":"com.jingdong.app.mall.MainFrameActivity","windowStartMs":1796909226238,"scans":7,"statuses":{"not_matched":7},"groups":["订阅667·开屏广告"],"sampleRule…
- [12-10 21:30:17]ℹ️ ❓ 规则未命中（com.jingdong.app.mall）：85 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×47 · query_child_unavailable×38 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.jd.lib.search.view.Activity.ProductListActivity","windowStartMs":1796909409831,"scans":85,"statuses":{"not_matched":47,"query_child_unavailab…
- [12-10 21:30:20]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.jingdong.app.mall）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-10 21:30:26]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-10 21:30:30]ℹ️ 🧭 应用暂无规则（com.iqoo.secure）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-10 21:31:49]ℹ️ 🧱 规则未参与评估（com.ss.android.ugc.aweme）：已停用组[局部广告/更新提示-关闭更新弹窗/功能类-自动[查看原图] 等30组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["局部广告","更新提示-关闭更新弹窗","功能类-自动[查看原图]","权限提示-通知权限","功能类-自动勾选原图","其他-休息提醒","全屏广告-小组件弹窗","全屏广告","权限提示-录音权限","权限提示-通讯录权限","…
- [12-10 21:31:49]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme）：17 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×17 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.main.MainActivity","windowStartMs":1796908529927,"scans":17,"statuses":{"not_matched":17},"groups":["订阅667·开屏广告"],"sampl…
- [12-10 21:31:50]ℹ️ 🧭 应用暂无规则（com.vivo.systemuiplugin）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-10 21:31:57]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme）：120 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×120 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.main.MainActivity","windowStartMs":1796909509410,"scans":120,"statuses":{"not_matched":120},"groups":["订阅667·开屏广告"],"sam…
- [12-10 21:32:00]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-10 21:33:02]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-10 21:34:02]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-10 21:35:05]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-10 21:36:06]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-10 21:37:37]ℹ️ 🧭 应用暂无规则（com.vivo.upslide）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-10 21:39:11]ℹ️ 🧱 规则未参与评估（com.jingdong.app.mall）：已停用组[局部广告-购物车页面砸金蛋/局部广告-悬浮广告/权限提示-通知权限 等14组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["局部广告-购物车页面砸金蛋","局部广告-悬浮广告","权限提示-通知权限","全屏广告-弹窗广告","局部广告-横幅广告","功能类-京东账号登录授权","局部广告-支付页面产品推荐","全屏广告-购物车页面支付成功弹窗广告","…
- [12-10 21:39:11]ℹ️ ❓ 规则未命中（com.jingdong.app.mall）：14 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×9 · query_child_unavailable×3 · MatchTimeout×2 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.jd.lib.productdetail.ProductDetailActivity","windowStartMs":1796909417976,"scans":14,"statuses":{"not_matched":9,"query_child_unavailable":3,…
- [12-10 21:39:20]ℹ️ ❓ 规则未命中（com.jingdong.app.mall）：88 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×86 · query_child_unavailable×2 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.jd.lib.productdetail.ProductDetailActivity","windowStartMs":1796909951919,"scans":88,"statuses":{"not_matched":86,"query_child_unavailable":2…
- [12-10 21:39:22]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.jingdong.app.mall）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-10 21:40:31]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.jingdong.app.mall）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-10 21:41:32]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.jingdong.app.mall）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-10 21:42:32]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.jingdong.app.mall）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-10 21:43:30]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme）：5 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.main.MainActivity","windowStartMs":1796909517686,"scans":5,"statuses":{"not_matched":5},"groups":["订阅667·开屏广告"],"sampleR…
- [12-10 21:43:30]ℹ️ ❓ 规则未命中（com.autonavi.minimap）：21 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×21 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.autonavi.map.activity.NewMapActivity","windowStartMs":1796908533339,"scans":21,"statuses":{"not_matched":21},"groups":["订阅667·开屏广告"],"sampleR…
- [12-10 21:43:30]ℹ️ ❓ 规则未命中（com.tencent.mobileqq）：228 轮评估未命中（节流汇总：6 窗口同款 · 自 1796908670658） · 组[订阅667·开屏广告] · not_matched×227 · node_unavailable×1 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.tencent.mobileqq.activity.SplashActivity","windowStartMs":1796908670658,"scans":228,"statuses":{"not_matched":227,"node_unavailable":1},"grou…
- [12-10 21:43:30]ℹ️ ❓ 规则未命中（io.github.lovesky.sesame）：50 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×45 · MatchTimeout×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"io.github.aw1y2z.sesame.ui.miuix.MiuixSettingsActivity","windowStartMs":1796908878744,"scans":50,"statuses":{"not_matched":45,"MatchTimeout":5},"…
- [12-10 21:43:30]ℹ️ ❓ 规则未命中（com.eg.android.AlipayGphone）：16 轮评估未命中 · 组[订阅667·开屏广告-小程序开屏广告] · not_matched×16 · 样本[①点击[跳过]] ——上传日志可帮我们补规则 {"windowStartMs":1796908868546,"scans":16,"statuses":{"not_matched":16},"groups":["订阅667·开屏广告-小程序开屏广告"],"sampleRule":"①点击[跳过]","sampleSelector":"@View[id=null][…
- [12-10 21:43:30]ℹ️ ❓ 规则未命中（io.github.Dragon813.sesame）：48 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×48 · 样本[规则0] ——上传日志可帮我们补规则 {"windowStartMs":1796909181810,"scans":48,"statuses":{"not_matched":48},"groups":["订阅667·开屏广告-全局","订阅667·更新提示-全局","订阅667·青少年模式-全局"],"sampleRule":"规则0","sampleSe…
- [12-10 21:43:30]ℹ️ ❓ 规则未命中（com.xunmeng.pinduoduo）：9 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×9 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.xunmeng.pinduoduo.activity.NewPageMaskActivity","windowStartMs":1796909203113,"scans":9,"statuses":{"not_matched":9},"groups":["订阅667·开屏广告"],…
- [12-10 21:43:30]ℹ️ ❓ 规则未命中（com.jingdong.app.mall）：6 轮评估未命中（节流汇总：1 窗口同款 · 自 1796909960011） · 组[订阅667·开屏广告] · not_matched×3 · query_child_unavailable×3 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.jd.lib.productdetail.ProductDetailActivity","windowStartMs":1796909960011,"scans":6,"statuses":{"not_matched":3,"query_child_unavailable":3},…

## 4. 异常与失败
- [12-10 21:17:13] 🔁 点击后广告疑似仍在（io.github.lovesky.sesame · 更新提示-全局 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E2-108t6 ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- 上次崩溃堆栈: 无

## 5. 统计摘要
- 详细窗口(120 条内): 执行动作 2 · 动作失败 0 · 匹配未命中汇总 22 · 记录共 77 条
- 失败原因链: 规则未参与评估 13 · 点击后广告疑似仍在 1 · 引擎闸门拦截 20
- 跳过结果链: 已确认广告消失 1 · 结果未确认 1（eventId 关联动作行）
- 匹配性能窗口(最近样本): 事件→动作 12/12(n=2) · 动作API耗时 1/1(n=2)（p50/p95, ms）
- 应用触发榜: sesame(io.github.lovesky.sesame) 1 次（动作执行口径，非确认跳过）
- 应用触发榜: 小熊油耗(com.firebear.androil) 1 次（动作执行口径，非确认跳过）

## 6. 日志说明
- 采集范围: 详细引擎日志表(上限 1200 条,本次取最近 120 条) + 触发记录表(上限 500 条,本次取 30 条) + 崩溃存档(≤20 份,非删除式读取)
- 统计口径: 「进程本次启动」计数为本次进程生命周期累计;「窗口」指本次上传所取日志条数范围;能耗口径与 7.15.14 一致(系数估算,非实测)
- 失败诊断链: 规则未参与评估(停用/不兼容/版本门槛/页面不适用) · 规则未命中(含首个未命中样本) · 动作失败(细分节点不可见/拒绝点击/手势缺失) · 点击后广告疑似仍在(代理信号) · 引擎闸门拦截
- 跳过结果状态机(v8.1.1): 动作成功后 8s 观察窗内——同规则不再命中或页面切换 → splash_dismissed；无后续证据 → result_unknown；同规则再次命中 → action_no_effect 链。同一 eventId 贯穿动作行与结果行
- 性能口径: p50/p95 为最近 64 个样本的分布，事件→动作为「事件到达→动作完成」粗口径（含排队），扫描→命中为单轮扫描内首个命中耗时
- 口径说明(v8.1.8): 「执行动作/触发/累计触发」= 动作执行成功，不等于广告确认消失；只有「已确认广告消失」才是确认口径（动作行与结果行经 eventId 关联）
- 脱敏说明: 手机号/身份证/邮箱/IPv4 在提交前后双层脱敏;屏幕内容不会上传;订阅与规则数据仅含包名/类名/选择器文本
