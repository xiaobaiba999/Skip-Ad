<!-- skip-ad-record:{"schema":2,"type":"engine-log","device":"7b6de8df","model":"OnePlus PJZ110","android":"17","sdk":37,"ver":"2.1.42","code":97400,"ch":"72小时自动","at":"2026-12-16T07:15:56Z"} -->

## 0. 批次历史（本设备上传事务日志，最近 1 次）
| 时间 | 版本 | 动作 | 确认消失 | 未命中 | 失败 |
|---|---|---|---|---|---|
| 2026-12-16 15:15 | v2.1.42 | 1 | 1 | 17 | 0 |

## 1. 基本环境
- 应用: 开屏卫士 v2.1.42 (97400) · 通道 gkd
- 设备: OnePlus PJZ110 (OP5D0DL1), Android 17 (SDK 37)
- 上传设备号: 7b6de8df（安装内稳定随机标识，用于日志归并关联，非硬件标识）
- 引擎状态: 无障碍服务运行中
- 上传时前台应用: 
- 进程本次启动: 无障碍事件 2386 · 规则扫描 354 · 拦截总数(累计) 1
- 上传通道: 72小时自动
- 能耗估算: 778 µWh（事件 2386×0.22 + 扫描 354×0.72，系数估算非实测）

## 2. 最新触发记录（最多 30 条）
- [12-16 14:48:07] ⚡ 执行动作（中国移动云盘 · 开屏广告-全局 · 规则）：clickNode · 成功 {"kind":"action_performed","message":"⚡ 执行动作（中国移动云盘 · 开屏广告-全局 · 规则）：clickNode · 成功","actionType":"clickNode","result":true,"durationMs":6,"subsId":667,"subsVers… · ✅已确认广告消失

## 3. 详细执行记录（引擎日志最近 120 条，时间正序；表内保留最近 1200 条）
- [12-16 14:41:02]ℹ️ 🧩 内嵌订阅已启用：id667的GKD订阅🚀（id=667 · 1014 款应用）
- [12-16 14:41:02]ℹ️ 🧩 内嵌订阅已启用：奥怪的GKD订阅（id=86 · 72 款应用）
- [12-16 14:41:02]ℹ️ 🧩 规则源就绪：2 个内嵌订阅已启用，规则引擎进入监听
- [12-16 14:41:02]ℹ️ 📦 厂商预装应用补充规则已合入本地订阅（批次 v1）：新增 4 款：com.hihonor.cloudmusic、com.hihonor.youku.video、com.hihonor.health、cn.longniu.pages——可在订阅页查看或删除
- [12-16 14:41:04]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-16 14:41:05]ℹ️ 🔔 发现新版本 v2.1.42（顶部横幅已提示，下载见「版本」页）
- [12-16 14:42:05]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-16 14:42:05]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-16 14:42:28]ℹ️ 🧭 应用暂无规则（com.oplus.securitypermission）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-16 14:42:30]ℹ️ 🧭 应用暂无规则（com.oplus.battery）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-16 14:42:32]ℹ️ 🧭 应用暂无规则（com.oplus.trafficmonitor）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-16 14:42:36]ℹ️ 🧭 应用暂无规则（com.oplus.safecenter）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-16 14:42:48]ℹ️ ⚙️ 后台隐藏 → 开
- [12-16 14:42:50]ℹ️ ⚙️ 后台隐藏 → 关
- [12-16 14:43:45]ℹ️ 🧭 应用暂无规则（com.oplus.appdetail）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-16 14:43:45]ℹ️ 🧱 规则未参与评估（com.oplus.appdetail）：已停用组[功能类-自动安装应用/功能类-安装中高风险应用] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动安装应用","功能类-安装中高风险应用"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-16 14:44:00]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-16 14:44:01]ℹ️ 🧹 已自动移除内嵌订阅 #86（订阅择优收敛：该源约两个月未更新且日志实证评估负载最高、跳过产出最低，v8.1.8 起卫士最多保留两个订阅源。如仍需要可在订阅页手动重新添加）
- [12-16 14:44:01]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-16 14:44:01]ℹ️ 📦 厂商预装应用补充规则已合入本地订阅（批次 v9）：新增 9 款：com.chuange.youjia、com.yxl.medicinemanager、com.zhaopin.social、com.douban.frodo、com.tencent.mm、com.tencent.mm、com.eg.android.AlipayGphone、cn.com.yunma.school.app、com.
- [12-16 14:44:01]ℹ️ 🛡️ 豆瓣开屏误触治理（#2237）：上游订阅坐标点击组已默认停用，官方安全规则（文本/控件面，无坐标）已合入本地订阅——需要坐标兜底可在订阅页按应用重开
- [12-16 14:44:01]ℹ️ 🛡️ 微信朋友圈误触治理（#2302）：上游订阅朋友圈规则组已默认停用（头像启发式坐标 + 任意页返回键 = 误触源），官方精准版已合入本地订阅（默认关：文字/结构点击 + 隐藏广告标记坐标限 3 次 + 返回键只救广告落地页）——需要朋友圈广告跳过的请在订阅页开启官方组
- [12-16 14:44:01]ℹ️ 🛡️ 拼多多 back 误触治理（#2804）：上游订阅弹窗广告规则组已默认停用（返回键动作挂在首页主框架上——点个人中心被弹回首页的误触源），官方安全版已合入本地订阅（只点结构关闭钮，绝不按返回键）——需要弹窗跳过的请在订阅页开启安全版组
- [12-16 14:44:02]ℹ️ ✅ 全局规则组审计：3 组启用、全局规则 4 条——开屏广告-全局链路健康（普通应用由全局组兜底命中）
- [12-16 14:44:16]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-16 14:45:14]ℹ️ ⚙️ 后台隐藏 → 开
- [12-16 14:45:49]ℹ️ 🧭 应用暂无规则（com.coloros.assistantscreen）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-16 14:45:56]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-16 14:45:58]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-16 14:46:10]ℹ️ ⚙️ 后台隐藏 → 关
- [12-16 14:47:01]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-16 14:47:01]ℹ️ ✅ 全局规则组审计：3 组启用、全局规则 5 条——开屏广告-全局链路健康（普通应用由全局组兜底命中）
- [12-16 14:47:01]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-16 14:47:14]ℹ️ 🧭 应用暂无规则（com.coloros.assistantscreen）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-16 14:47:22]ℹ️ 🧱 规则未参与评估（com.coolapk.market）：已停用组[分段广告-信息流广告/更新提示/权限提示-通知权限 等7组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-信息流广告","更新提示","权限提示-通知权限","局部广告-[大家还下载了]应用推荐","局部广告-信息流广告","功能类-自动保存原图","功能类-消息已读自动[确定]"],"versionFilteredRules…
- [12-16 14:48:07]ℹ️ 🧱 规则未参与评估（com.chinamobile.mcloud）：已停用组[更新提示/全屏广告-弹窗广告/局部广告-悬浮广告 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["更新提示","全屏广告-弹窗广告","局部广告-悬浮广告","全屏广告-请求开启自动备份弹窗","权限提示-通知权限"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-16 14:48:07]ℹ️ ⚡ 执行动作（中国移动云盘 · 开屏广告-全局 · 规则）：clickNode · 成功 {"kind":"action_performed","message":"⚡ 执行动作（中国移动云盘 · 开屏广告-全局 · 规则）：clickNode · 成功","actionType":"clickNode","result":true,"durationMs":6,"subsId":667,"subsVers…
- [12-16 14:49:28]ℹ️ 🧭 应用暂无规则（com.oplus.ota）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-16 14:49:47]ℹ️ 🧱 规则未参与评估（com.tencent.mm）：已停用组[分段广告-朋友圈广告/分段广告-朋友圈广告/功能类-微信设备快捷登录 等46组] · 当前页面(LauncherUI)不适用规则 9 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-朋友圈广告","分段广告-朋友圈广告","功能类-微信设备快捷登录","功能类-自动授权登录","功能类-微信读书网页版扫码登录自动授权","功能类-自动领取红包","功能类-自动[关闭]已抢完的红包","功能类-自动[选…
- [12-16 14:53:41]ℹ️ ✅ 跳过结果确认（com.chinamobile.mcloud · 开屏广告-全局 · 规则）：目标消失+页面切换 · 333927ms 内取得证据 · E1-62qtq {"eventId":"E1-62qtq","appId":"com.chinamobile.mcloud","activityId":"com.chinamobile.mcloud.client.logo.LogoActivity","groupName":"开屏广告-全局","ruleName":"","evide…
- [12-16 14:53:53]ℹ️ ❓ 规则未命中（com.oneplus.member）：176 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×171 · node_unavailable×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.platform.usercenter.vip.ui.splash.VipMainActivity","windowStartMs":1797404025144,"scans":176,"statuses":{"not_matched":171,"node_unavailable"…
- [12-16 14:53:55]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.oneplus.member）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-16 14:54:41]ℹ️ ❓ 规则未命中（com.oneplus.bbs）：78 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×68 · node_unavailable×10 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.oplus.community.activity.MainActivity","windowStartMs":1797404021429,"scans":78,"statuses":{"not_matched":68,"node_unavailable":10},"groups":…
- [12-16 14:54:50]ℹ️ ❓ 规则未命中（com.oneplus.bbs）：78 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×78 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.oplus.community.activity.MainActivity","windowStartMs":1797404081730,"scans":78,"statuses":{"not_matched":78},"groups":["订阅667·开屏广告-全局","订阅66…
- [12-16 14:54:52]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.oneplus.bbs）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-16 14:55:17]ℹ️ 🧱 规则未参与评估（com.coloros.gallery3d）：已停用组[更新提示/功能类-开启相册同步弹窗] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["更新提示","功能类-开启相册同步弹窗"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-16 14:56:01]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-16 14:56:01]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-16 14:59:37]ℹ️ 🧭 应用暂无规则（com.coloros.assistantscreen）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-16 15:00:02]ℹ️ 🧱 规则未参与评估（com.sinovatech.unicom.ui）：已停用组[权限提示/更新提示/全屏广告-首页弹窗广告 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["权限提示","更新提示","全屏广告-首页弹窗广告","局部广告-首页右下角卡片悬浮窗","全屏广告-剩余话费弹窗广告"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-16 15:00:11]ℹ️ ❓ 规则未命中（com.sinovatech.unicom.ui）：112 轮评估未命中 · 组[订阅667·开屏广告-全局] · not_matched×108 · query_child_unavailable×1 · node_unavailable×3 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.sinovatech.unicom.basic.ui.activity.WelcomeClient","windowStartMs":1797404402994,"scans":112,"statuses":{"not_matched":108,"query_child_unava…
- [12-16 15:00:13]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.sinovatech.unicom.ui）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-16 15:00:33]ℹ️ ❓ 规则未命中（com.sinovatech.unicom.ui）：15 轮评估未命中 · 组[订阅667·开屏广告-全局] · node_unavailable×3 · not_matched×9 · MatchTimeout×3 ——上传日志可帮我们补规则 {"activityId":"com.sinovatech.unicom.basic.ui.activity.WebDetailActivity","windowStartMs":1797404411443,"scans":15,"statuses":{"node_unavailable":3,"not_matched…
- [12-16 15:00:41]ℹ️ ❓ 规则未命中（com.sinovatech.unicom.ui）：75 轮评估未命中 · 组[订阅667·开屏广告-全局] · not_matched×63 · node_unavailable×12 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.sinovatech.unicom.basic.ui.activity.WebDetailActivity","windowStartMs":1797404433701,"scans":75,"statuses":{"not_matched":63,"node_unavailabl…
- [12-16 15:00:53]ℹ️ ❓ 规则未命中（com.sinovatech.unicom.ui）：18 轮评估未命中 · 组[订阅667·开屏广告-全局] · not_matched×12 · node_unavailable×3 · MatchTimeout×3 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.sinovatech.unicom.basic.ui.activity.WebDetailActivity","windowStartMs":1797404441731,"scans":18,"statuses":{"not_matched":12,"node_unavailabl…
- [12-16 15:01:01]ℹ️ ❓ 规则未命中（com.sinovatech.unicom.ui）：130 轮评估未命中 · 组[订阅667·开屏广告-全局] · not_matched×127 · node_unavailable×3 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.sinovatech.unicom.basic.ui.activity.WebDetailActivity","windowStartMs":1797404453748,"scans":130,"statuses":{"not_matched":127,"node_unavaila…
- [12-16 15:01:17]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.sinovatech.unicom.ui）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-16 15:01:35]ℹ️ ❓ 规则未命中（com.sinovatech.unicom.ui）：17 轮评估未命中 · 组[订阅667·开屏广告-全局] · not_matched×11 · node_unavailable×3 · MatchTimeout×3 · 样本[规则1] ——上传日志可帮我们补规则 {"activityId":"com.sinovatech.unicom.basic.ui.activity.WebDetailActivity","windowStartMs":1797404461752,"scans":17,"statuses":{"not_matched":11,"node_unavailabl…
- [12-16 15:01:44]ℹ️ ❓ 规则未命中（com.sinovatech.unicom.ui）：120 轮评估未命中 · 组[订阅667·开屏广告-全局] · not_matched×110 · node_unavailable×8 · query_child_unavailable×2 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.sinovatech.unicom.basic.ui.activity.WebDetailActivity","windowStartMs":1797404495297,"scans":120,"statuses":{"not_matched":110,"node_unavaila…
- [12-16 15:01:49]ℹ️ 🧱 规则未参与评估（com.tencent.mm）：已停用组[分段广告-朋友圈广告/分段广告-朋友圈广告/功能类-微信设备快捷登录 等46组] · 当前页面(LauncherUI)不适用规则 9 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-朋友圈广告","分段广告-朋友圈广告","功能类-微信设备快捷登录","功能类-自动授权登录","功能类-微信读书网页版扫码登录自动授权","功能类-自动领取红包","功能类-自动[关闭]已抢完的红包","功能类-自动[选…
- [12-16 15:03:32]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-16 15:03:34]ℹ️ 🧭 应用暂无规则（com.oplus.ota）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-16 15:03:43]ℹ️ ❓ 规则未命中（com.oneplus.bbs）：20 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · node_unavailable×5 · not_matched×15 ——上传日志可帮我们补规则 {"activityId":"com.oplus.community.circle.CirclePlazaActivity","windowStartMs":1797404090519,"scans":20,"statuses":{"node_unavailable":5,"not_matched":15},"grou…
- [12-16 15:03:52]ℹ️ ❓ 规则未命中（com.oneplus.bbs）：160 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×146 · query_child_unavailable×4 · node_unavailable×10 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.oplus.community.activity.MainActivity","windowStartMs":1797404623740,"scans":160,"statuses":{"not_matched":146,"query_child_unavailable":4,"n…
- [12-16 15:03:54]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.oneplus.bbs）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-16 15:04:59]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.oneplus.bbs）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-16 15:06:04]ℹ️ 🧭 应用暂无规则（com.coloros.phonemanager）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-16 15:06:04]ℹ️ 🧱 规则未参与评估（com.coloros.phonemanager）：已停用组[更新提示/局部广告-卡片广告/其他-风险应用提示] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["更新提示","局部广告-卡片广告","其他-风险应用提示"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-16 15:15:56]ℹ️ ❓ 规则未命中（com.coolapk.market）：120 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×120 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.coolapk.market.view.main.MainActivity","windowStartMs":1797403642572,"scans":120,"statuses":{"not_matched":120},"groups":["订阅667·开屏广告"],"samp…
- [12-16 15:15:56]ℹ️ ❓ 规则未命中（com.oneplus.bbs）：20 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · node_unavailable×5 · not_matched×15 ——上传日志可帮我们补规则 {"activityId":"com.oplus.community.activity.MainActivity","windowStartMs":1797404632530,"scans":20,"statuses":{"node_unavailable":5,"not_matched":15},"groups":[…
- [12-16 15:15:56]ℹ️ ❓ 规则未命中（com.oneplus.member）：15 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×10 · MatchTimeout×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.platform.usercenter.vip.ui.splash.VipMainActivity","windowStartMs":1797404033644,"scans":15,"statuses":{"not_matched":10,"MatchTimeout":5},"g…
- [12-16 15:15:56]ℹ️ ❓ 规则未命中（com.sinovatech.unicom.ui）：9 轮评估未命中 · 组[订阅667·开屏广告-全局] · not_matched×6 · MatchTimeout×3 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.sinovatech.unicom.basic.ui.activity.WebDetailActivity","windowStartMs":1797404504013,"scans":9,"statuses":{"not_matched":6,"MatchTimeout":3},…
- [12-16 15:15:56]ℹ️ ❓ 规则未命中（com.x.browser.x5）：85 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×80 · node_unavailable×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.mmbox.xbrowser.BrowserActivity","windowStartMs":1797404789703,"scans":85,"statuses":{"not_matched":80,"node_unavailable":5},"groups":["订阅667·…

## 4. 异常与失败
（窗口内无警告/错误级记录）
- 上次崩溃堆栈: 无

## 5. 统计摘要
- 详细窗口(120 条内): 执行动作 1 · 动作失败 0 · 匹配未命中汇总 17 · 记录共 73 条
- 失败原因链: 规则未参与评估 15 · 点击后广告疑似仍在 0 · 引擎闸门拦截 7
- 跳过结果链: 已确认广告消失 1 · 结果未确认 0（eventId 关联动作行）
- 匹配性能窗口(最近样本): 事件→动作 1/1(n=1) · 动作API耗时 6/6(n=1)（p50/p95, ms）
- 应用触发榜: 中国移动云盘(com.chinamobile.mcloud) 1 次（动作执行口径，非确认跳过）

## 6. 日志说明
- 采集范围: 详细引擎日志表(上限 1200 条,本次取最近 120 条) + 触发记录表(上限 500 条,本次取 30 条) + 崩溃存档(≤20 份,非删除式读取)
- 统计口径: 「进程本次启动」计数为本次进程生命周期累计;「窗口」指本次上传所取日志条数范围;能耗口径与 7.15.14 一致(系数估算,非实测)
- 失败诊断链: 规则未参与评估(停用/不兼容/版本门槛/页面不适用) · 规则未命中(含首个未命中样本) · 动作失败(细分节点不可见/拒绝点击/手势缺失) · 点击后广告疑似仍在(代理信号) · 引擎闸门拦截
- 跳过结果状态机(v8.1.1): 动作成功后 8s 观察窗内——同规则不再命中或页面切换 → splash_dismissed；无后续证据 → result_unknown；同规则再次命中 → action_no_effect 链。同一 eventId 贯穿动作行与结果行
- 性能口径: p50/p95 为最近 64 个样本的分布，事件→动作为「事件到达→动作完成」粗口径（含排队），扫描→命中为单轮扫描内首个命中耗时
- 口径说明(v8.1.8): 「执行动作/触发/累计触发」= 动作执行成功，不等于广告确认消失；只有「已确认广告消失」才是确认口径（动作行与结果行经 eventId 关联）
- 脱敏说明: 手机号/身份证/邮箱/IPv4 在提交前后双层脱敏;屏幕内容不会上传;订阅与规则数据仅含包名/类名/选择器文本
