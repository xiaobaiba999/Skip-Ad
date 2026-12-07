<!-- skip-ad-record:{"schema":2,"type":"engine-log","device":"dd8b0ecc","model":"Xiaomi 2106118C","android":"17","sdk":37,"ver":"2.1.19","code":91400,"ch":"72小时自动","at":"2026-12-07T22:46:00Z"} -->

## 0. 批次历史（本设备上传事务日志，最近 1 次）
| 时间 | 版本 | 动作 | 确认消失 | 未命中 | 失败 |
|---|---|---|---|---|---|
| 2026-12-08 06:46 | v2.1.19 | 0 | 0 | 21 | 0 |

## 1. 基本环境
- 应用: 开屏卫士 v2.1.19 (91400) · 通道 gkd
- 设备: Xiaomi 2106118C (odin), Android 17 (SDK 37)
- 上传设备号: dd8b0ecc（安装内稳定随机标识，用于日志归并关联，非硬件标识）
- 引擎状态: 无障碍服务运行中
- 上传时前台应用: 
- 进程本次启动: 无障碍事件 3962 · 规则扫描 570 · 拦截总数(累计) 0
- 上传通道: 72小时自动
- 能耗估算: 1281 µWh（事件 3962×0.22 + 扫描 570×0.72，系数估算非实测）

## 2. 最新触发记录（最多 30 条）
（暂无触发记录：引擎尚未成功执行任何规则——结合第 3 节匹配未命中汇总可定位原因）

## 3. 详细执行记录（引擎日志最近 120 条，时间正序；表内保留最近 1200 条）
- [12-08 06:06:34]ℹ️ 🧩 内嵌订阅已启用：id667的GKD订阅🚀（id=667 · 1014 款应用）
- [12-08 06:06:34]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-08 06:06:34]ℹ️ 📦 厂商预装应用补充规则已合入本地订阅（批次 v4）：新增 8 款：com.hihonor.cloudmusic、com.hihonor.youku.video、com.hihonor.health、cn.longniu.pages、com.chuange.youjia、com.yxl.medicinemanager、com.zhaopin.social、com.douban.frodo——可在
- [12-08 06:06:35]ℹ️ 🛡️ 豆瓣开屏误触治理（#2237）：上游订阅坐标点击组已默认停用，官方安全规则（文本/控件面，无坐标）已合入本地订阅——需要坐标兜底可在订阅页按应用重开
- [12-08 06:06:38]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-08 06:15:28]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-08 06:15:31]ℹ️ 🧭 应用暂无规则（miui.systemui.plugin）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-08 06:15:33]ℹ️ 🧭 应用暂无规则（com.miui.personalassistant）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-08 06:15:37]ℹ️ 🧭 应用暂无规则（com.byyoung.setting）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-08 06:15:38]ℹ️ 🧱 规则未参与评估（com.byyoung.setting）：已停用组[功能类-忽略授权提示/功能类-每日自动签到] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-忽略授权提示","功能类-每日自动签到"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-08 06:16:00]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-08 06:16:01]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-08 06:16:18]ℹ️ 🧭 应用暂无规则（com.miui.securitycenter）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-08 06:16:21]ℹ️ 🧱 规则未参与评估（com.miui.securitycenter）：已停用组[功能类-USB安装应用,自动点击[继续安装]/功能类-禁止获取定位/功能类-使用返回退出时直接点击[退出] 等10组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-USB安装应用,自动点击[继续安装]","功能类-禁止获取定位","功能类-使用返回退出时直接点击[退出]","功能类-电量已低于20%","功能类-高敏感权限自动确定","功能类-应用信息页-自启动提示","功能类-自动允…
- [12-08 06:16:34]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-08 06:17:05]ℹ️ ⚙️ 后台隐藏 → 开
- [12-08 06:17:51]ℹ️ 🧭 应用暂无规则（com.android.quicksearchbox）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-08 06:17:51]ℹ️ 🧭 应用暂无规则（com.miui.personalassistant）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-08 06:18:20]ℹ️ ⚙️ 触发提示小气泡 → 开
- [12-08 06:29:11]ℹ️ 🧭 应用暂无规则（com.miui.personalassistant）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-08 06:38:37]ℹ️ 🧱 规则未参与评估（com.tencent.mm）：已停用组[功能类-自动领取红包/功能类-付款后自动点击完成/返回商家/功能类-收款后自动[返回] 等8组] · 当前页面(LauncherUI)不适用规则 50 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动领取红包","功能类-付款后自动点击完成/返回商家","功能类-收款后自动[返回]","功能类-付款时自动点击[支付]","功能类-语音/视频通话呼入10秒后自动点击接听","功能类-自动接龙","功能类-语音通话时自动…
- [12-08 06:38:46]ℹ️ ❓ 规则未命中（com.tencent.mm）：5 轮评估未命中 · 组[订阅667·分段广告-朋友圈广告 / 订阅667·功能类-微信设备快捷登录 / 订阅667·功能类-自动授权登录] · PrerequisitePending×3 · not_matched×2 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.tencent.mm.ui.LauncherUI","windowStartMs":1796683117267,"scans":5,"statuses":{"PrerequisitePending":3,"not_matched":2},"groups":["订阅667·分段广告-…
- [12-08 06:38:49]ℹ️ 🧱 规则未参与评估（com.tencent.mobileqq）：已停用组[功能类-自动领取群聊红包] · 当前页面(SplashActivity)不适用规则 24 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动领取群聊红包"],"versionFilteredRules":0,"activityFilteredRules":24}
- [12-08 06:38:57]ℹ️ ❓ 规则未命中（com.tencent.mobileqq）：376 轮评估未命中 · 组[订阅667·开屏广告 / 订阅667·局部广告 / 订阅667·分段广告 / 订阅667·功能类-自动[勾选]原图 / 订阅667·更新提示 / 订阅667·更新提示-消息页面-顶部 / 订阅667·局部广告-聊天页面广告 / 订阅667·局部广告-可能想认识的人 / 订阅667·其他-联系人页面-顶部可能认 {"activityId":"com.tencent.mobileqq.activity.SplashActivity","windowStartMs":1796683129562,"scans":376,"statuses":{"not_matched":278,"PrerequisitePending":88,"n…
- [12-08 06:39:05]ℹ️ ❓ 规则未命中（com.tencent.mobileqq）：288 轮评估未命中 · 组[订阅667·开屏广告 / 订阅667·局部广告 / 订阅667·分段广告 / 订阅667·功能类-自动[勾选]原图 / 订阅667·更新提示 / 订阅667·更新提示-消息页面-顶部 / 订阅667·局部广告-聊天页面广告 / 订阅667·局部广告-可能想认识的人 / 订阅667·其他-联系人页面-顶部可能认 {"activityId":"com.tencent.mobileqq.activity.SplashActivity","windowStartMs":1796683137729,"scans":288,"statuses":{"not_matched":188,"PrerequisitePending":72,"M…
- [12-08 06:39:16]ℹ️ 🧭 应用暂无规则（miui.systemui.plugin）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-08 06:41:05]ℹ️ 🧭 应用暂无规则（com.miui.personalassistant）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-08 06:41:22]ℹ️ 🧱 规则未参与评估（com.miui.securitycenter）：当前页面(AutoStartManagementActivity)不适用规则 11 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":[],"versionFilteredRules":0,"activityFilteredRules":11}
- [12-08 06:41:32]ℹ️ ❓ 规则未命中（com.miui.securitycenter）：52 轮评估未命中 · 组[订阅667·功能类-电量已低于20%] · not_matched×51 · node_unavailable×1 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.miui.permcenter.autostart.AutoStartManagementActivity","windowStartMs":1796683282432,"scans":52,"statuses":{"not_matched":51,"node_unavailabl…
- [12-08 06:41:38]ℹ️ 🧭 应用暂无规则（com.miui.securitymanager）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-08 06:41:40]ℹ️ ❓ 规则未命中（com.miui.securitycenter）：134 轮评估未命中 · 组[订阅667·功能类-电量已低于20% / 订阅667·功能类-应用信息页-自启动提示 / 订阅667·功能类-禁止后台运行弹窗] · not_matched×134 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.miui.permcenter.autostart.AutoStartManagementActivity","windowStartMs":1796683292796,"scans":134,"statuses":{"not_matched":134},"groups":["订阅…
- [12-08 06:41:49]ℹ️ ❓ 规则未命中（com.miui.securitycenter）：82 轮评估未命中 · 组[订阅667·功能类-电量已低于20%] · not_matched×82 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.miui.securityscan.MainEntryActivity","windowStartMs":1796683300967,"scans":82,"statuses":{"not_matched":82},"groups":["订阅667·功能类-电量已低于20%"],"…
- [12-08 06:41:57]ℹ️ ❓ 规则未命中（com.miui.securitycenter）：30 轮评估未命中 · 组[订阅667·功能类-电量已低于20%] · not_matched×30 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.miui.optimizemanage.memoryclean.LockAppManageActivity","windowStartMs":1796683309243,"scans":30,"statuses":{"not_matched":30},"groups":["订阅66…
- [12-08 06:42:05]ℹ️ ❓ 规则未命中（com.miui.securitycenter）：29 轮评估未命中 · 组[订阅667·功能类-电量已低于20%] · not_matched×29 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.miui.optimizemanage.memoryclean.LockAppManageActivity","windowStartMs":1796683317408,"scans":29,"statuses":{"not_matched":29},"groups":["订阅66…
- [12-08 06:42:31]ℹ️ ❓ 规则未命中（com.tencent.mobileqq）：80 轮评估未命中 · 组[订阅667·开屏广告 / 订阅667·局部广告 / 订阅667·分段广告 / 订阅667·功能类-自动[勾选]原图 / 订阅667·更新提示 / 订阅667·更新提示-消息页面-顶部 / 订阅667·局部广告-聊天页面广告 / 订阅667·局部广告-可能想认识的人 / 订阅667·其他-联系人页面-顶部可能认识 {"activityId":"com.tencent.mobileqq.activity.SplashActivity","windowStartMs":1796683145730,"scans":80,"statuses":{"MatchTimeout":10,"not_matched":50,"Prerequisi…
- [12-08 06:42:39]ℹ️ ❓ 规则未命中（com.tencent.mobileqq）：480 轮评估未命中 · 组[订阅667·开屏广告 / 订阅667·局部广告 / 订阅667·分段广告 / 订阅667·功能类-自动[勾选]原图 / 订阅667·更新提示 / 订阅667·更新提示-消息页面-顶部 / 订阅667·局部广告-聊天页面广告 / 订阅667·局部广告-可能想认识的人 / 订阅667·其他-联系人页面-顶部可能认 {"activityId":"com.tencent.mobileqq.activity.SplashActivity","windowStartMs":1796683351637,"scans":480,"statuses":{"not_matched":356,"PrerequisitePending":112,"…
- [12-08 06:42:47]ℹ️ ❓ 规则未命中（com.tencent.mobileqq）：277 轮评估未命中 · 组[订阅667·功能类-自动[勾选]原图 / 订阅667·更新提示 / 订阅667·更新提示-消息页面-顶部 / 订阅667·局部广告-聊天页面广告 / 订阅667·局部广告-可能想认识的人 / 订阅667·其他-联系人页面-顶部可能认识的人推荐 / 订阅667·功能类-不看或隐藏[官方Qzone]的动态 / 订 {"activityId":"com.tencent.mobileqq.activity.SplashActivity","windowStartMs":1796683359638,"scans":277,"statuses":{"not_matched":175,"PrerequisitePending":66,"M…
- [12-08 06:42:55]ℹ️ ❓ 规则未命中（com.tencent.mobileqq）：255 轮评估未命中 · 组[订阅667·局部广告 / 订阅667·分段广告 / 订阅667·功能类-自动[勾选]原图 / 订阅667·更新提示 / 订阅667·更新提示-消息页面-顶部 / 订阅667·局部广告-聊天页面广告 / 订阅667·局部广告-可能想认识的人 / 订阅667·其他-联系人页面-顶部可能认识的人推荐 / 订阅667 {"activityId":"com.tencent.mobileqq.activity.SplashActivity","windowStartMs":1796683367641,"scans":255,"statuses":{"not_matched":159,"PrerequisitePending":64,"M…
- [12-08 06:43:03]ℹ️ ❓ 规则未命中（com.tencent.mobileqq）：272 轮评估未命中 · 组[订阅667·开屏广告 / 订阅667·局部广告 / 订阅667·分段广告 / 订阅667·功能类-自动[勾选]原图 / 订阅667·更新提示 / 订阅667·更新提示-消息页面-顶部 / 订阅667·局部广告-聊天页面广告 / 订阅667·局部广告-可能想认识的人 / 订阅667·其他-联系人页面-顶部可能认 {"activityId":"com.tencent.mobileqq.activity.SplashActivity","windowStartMs":1796683375815,"scans":272,"statuses":{"MatchTimeout":34,"not_matched":170,"Prerequi…
- [12-08 06:43:08]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.mobileqq）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-08 06:44:02]ℹ️ ❓ 规则未命中（com.tencent.mobileqq）：95 轮评估未命中 · 组[订阅667·开屏广告 / 订阅667·局部广告 / 订阅667·分段广告 / 订阅667·功能类-自动[勾选]原图 / 订阅667·更新提示 / 订阅667·更新提示-消息页面-顶部 / 订阅667·局部广告-聊天页面广告 / 订阅667·局部广告-可能想认识的人 / 订阅667·其他-联系人页面-顶部可能认识 {"activityId":"com.tencent.mobileqq.activity.SplashActivity","windowStartMs":1796683383963,"scans":95,"statuses":{"MatchTimeout":13,"not_matched":54,"Prerequisi…
- [12-08 06:44:43]ℹ️ 🧱 规则未参与评估（com.coolapk.market）：当前页面(MainActivity)不适用规则 5 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":[],"versionFilteredRules":0,"activityFilteredRules":5}
- [12-08 06:44:52]ℹ️ ❓ 规则未命中（com.coolapk.market）：97 轮评估未命中 · 组[订阅667·开屏广告 / 订阅667·分段广告-信息流广告 / 订阅667·更新提示 / 订阅667·权限提示-通知权限 / 订阅667·局部广告-[大家还下载了]应用推荐] · not_matched×70 · PrerequisitePending×26 · query_child_unavailable×1  {"activityId":"com.coolapk.market.view.main.MainActivity","windowStartMs":1796683483741,"scans":97,"statuses":{"not_matched":70,"PrerequisitePending":26,"query_…
- [12-08 06:45:00]ℹ️ ❓ 规则未命中（com.coolapk.market）：60 轮评估未命中 · 组[订阅667·分段广告-信息流广告 / 订阅667·局部广告-[大家还下载了]应用推荐] · not_matched×30 · PrerequisitePending×30 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.coolapk.market.view.node.DynamicNodePageActivity","windowStartMs":1796683492144,"scans":60,"statuses":{"not_matched":30,"PrerequisitePending"…
- [12-08 06:46:00]ℹ️ ❓ 规则未命中（me.yuki.folk）：41 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×41 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"me.bmax.apatch.ui.MainActivity","windowStartMs":1796683114164,"scans":41,"statuses":{"not_matched":41},"groups":["订阅667·开屏广告-全局","订阅667·更新提示-全局",…
- [12-08 06:46:00]ℹ️ ❓ 规则未命中（com.tencent.mm）：7 轮评估未命中 · 组[订阅667·分段广告-朋友圈广告 / 订阅667·功能类-订阅号-展开更早的消息 / 订阅667·功能类-微信设备快捷登录 / 订阅667·功能类-自动授权登录] · PrerequisitePending×3 · query_child_unavailable×2 · not_matched×2 · 样本[规则0] ——上 {"activityId":"com.tencent.mm.ui.conversation.ConvBoxServiceConversationUI","windowStartMs":1796683126008,"scans":7,"statuses":{"PrerequisitePending":3,"query_c…
- [12-08 06:46:00]ℹ️ ❓ 规则未命中（com.tencent.mobileqq）：96 轮评估未命中 · 组[订阅667·开屏广告 / 订阅667·局部广告 / 订阅667·分段广告 / 订阅667·功能类-自动[勾选]原图 / 订阅667·更新提示 / 订阅667·更新提示-消息页面-顶部 / 订阅667·局部广告-聊天页面广告 / 订阅667·局部广告-可能想认识的人 / 订阅667·其他-联系人页面-顶部可能认识 {"activityId":"com.tencent.mobileqq.activity.SplashActivity","windowStartMs":1796683442947,"scans":96,"statuses":{"MatchTimeout":12,"not_matched":50,"Prerequisi…
- [12-08 06:46:00]ℹ️ ❓ 规则未命中（com.miui.securitycenter）：70 轮评估未命中（节流汇总：3 窗口同款 · 自 1796683325665） · 组[订阅667·功能类-电量已低于20%] · not_matched×69 · node_unavailable×1 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.miui.optimizemanage.memoryclean.LockAppManageActivity","windowStartMs":1796683325665,"scans":70,"statuses":{"not_matched":69,"node_unavailabl…
- [12-08 06:46:00]ℹ️ ❓ 规则未命中（com.coolapk.market）：166 轮评估未命中 · 组[订阅667·分段广告-信息流广告 / 订阅667·局部广告-[大家还下载了]应用推荐 / 订阅667·开屏广告 / 订阅667·更新提示 / 订阅667·权限提示-通知权限] · not_matched×107 · PrerequisitePending×56 · node_unavailable×2 · que {"activityId":"com.coolapk.market.view.node.DynamicNodePageActivity","windowStartMs":1796683500232,"scans":166,"statuses":{"not_matched":107,"PrerequisitePendin…

## 4. 异常与失败
（窗口内无警告/错误级记录）
- 上次崩溃堆栈: 无

## 5. 统计摘要
- 详细窗口(120 条内): 执行动作 0 · 动作失败 0 · 匹配未命中汇总 21 · 记录共 49 条
- 失败原因链: 规则未参与评估 8 · 点击后广告疑似仍在 0 · 引擎闸门拦截 1
- 应用触发榜: 暂无触发

## 6. 日志说明
- 采集范围: 详细引擎日志表(上限 1200 条,本次取最近 120 条) + 触发记录表(上限 500 条,本次取 30 条) + 崩溃存档(≤20 份,非删除式读取)
- 统计口径: 「进程本次启动」计数为本次进程生命周期累计;「窗口」指本次上传所取日志条数范围;能耗口径与 7.15.14 一致(系数估算,非实测)
- 失败诊断链: 规则未参与评估(停用/不兼容/版本门槛/页面不适用) · 规则未命中(含首个未命中样本) · 动作失败(细分节点不可见/拒绝点击/手势缺失) · 点击后广告疑似仍在(代理信号) · 引擎闸门拦截
- 跳过结果状态机(v8.1.1): 动作成功后 8s 观察窗内——同规则不再命中或页面切换 → splash_dismissed；无后续证据 → result_unknown；同规则再次命中 → action_no_effect 链。同一 eventId 贯穿动作行与结果行
- 性能口径: p50/p95 为最近 64 个样本的分布，事件→动作为「事件到达→动作完成」粗口径（含排队），扫描→命中为单轮扫描内首个命中耗时
- 口径说明(v8.1.8): 「执行动作/触发/累计触发」= 动作执行成功，不等于广告确认消失；只有「已确认广告消失」才是确认口径（动作行与结果行经 eventId 关联）
- 脱敏说明: 手机号/身份证/邮箱/IPv4 在提交前后双层脱敏;屏幕内容不会上传;订阅与规则数据仅含包名/类名/选择器文本
