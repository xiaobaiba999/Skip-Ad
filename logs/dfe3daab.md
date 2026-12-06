<!-- skip-ad-record:{"schema":2,"type":"engine-log","device":"dfe3daab","model":"Xiaomi 23127PN0CC","android":"17","sdk":37,"ver":"2.1.14","code":90900,"ch":"72小时自动","at":"2026-12-06T14:23:03Z"} -->

## 0. 批次历史（本设备上传事务日志，最近 1 次）
| 时间 | 版本 | 动作 | 确认消失 | 未命中 | 失败 |
|---|---|---|---|---|---|
| 2026-12-06 22:23 | v2.1.14 | 8 | 7 | 15 | 0 |

## 1. 基本环境
- 应用: 开屏卫士 v2.1.14 (90900) · 通道 gkd
- 设备: Xiaomi 23127PN0CC (houji), Android 17 (SDK 37)
- 上传设备号: dfe3daab（安装内稳定随机标识，用于日志归并关联，非硬件标识）
- 引擎状态: 无障碍服务运行中
- 上传时前台应用: 
- 进程本次启动: 无障碍事件 5784 · 规则扫描 1283 · 拦截总数(累计) 8
- 上传通道: 72小时自动

## 2. 最新触发记录（最多 30 条）
- [12-06 22:12:48] ⚡ 执行动作（微信 · 开屏广告-微信小程序 · 规则）：clickCenter · 成功 {"kind":"action_performed","message":"⚡ 执行动作（微信 · 开屏广告-微信小程序 · 规则）：clickCenter · 成功","actionType":"clickCenter","result":true,"durationMs":112,"subsId":667,"sub… · ✅已确认广告消失
- [12-06 22:12:23] ⚡ 执行动作（微信 · 开屏广告-微信小程序 · 规则）：clickCenter · 成功 {"kind":"action_performed","message":"⚡ 执行动作（微信 · 开屏广告-微信小程序 · 规则）：clickCenter · 成功","actionType":"clickCenter","result":true,"durationMs":108,"subsId":667,"sub… · 🔁点击后广告疑似仍在
- [12-06 22:11:12] ⚡ 执行动作（微信 · 开屏广告-微信小程序 · 规则）：clickCenter · 成功 {"kind":"action_performed","message":"⚡ 执行动作（微信 · 开屏广告-微信小程序 · 规则）：clickCenter · 成功","actionType":"clickCenter","result":true,"durationMs":104,"subsId":667,"sub… · 🔁点击后广告疑似仍在
- [12-06 21:57:41] ⚡ 执行动作（微信 · 开屏广告-微信小程序 · 规则）：clickCenter · 成功 {"kind":"action_performed","message":"⚡ 执行动作（微信 · 开屏广告-微信小程序 · 规则）：clickCenter · 成功","actionType":"clickCenter","result":true,"durationMs":109,"subsId":667,"sub… · 🔁点击后广告疑似仍在
- [12-06 21:57:09] ⚡ 执行动作（网易云音乐 · 开屏广告 · 规则）：clickNode · 成功 {"kind":"action_performed","message":"⚡ 执行动作（网易云音乐 · 开屏广告 · 规则）：clickNode · 成功","actionType":"clickNode","result":true,"durationMs":37,"subsId":667,"subsVersion… · ❔结果未确认
- [12-06 21:56:44] ⚡ 执行动作（微信 · 开屏广告-微信小程序 · 规则）：clickCenter · 成功 {"kind":"action_performed","message":"⚡ 执行动作（微信 · 开屏广告-微信小程序 · 规则）：clickCenter · 成功","actionType":"clickCenter","result":true,"durationMs":114,"subsId":667,"sub… · ✅已确认广告消失
- [12-06 21:56:32] ⚡ 执行动作（菜鸟 · 开屏广告-全局 · 规则）：clickNode · 成功 {"kind":"action_performed","message":"⚡ 执行动作（菜鸟 · 开屏广告-全局 · 规则）：clickNode · 成功","actionType":"clickNode","result":true,"durationMs":6,"subsId":667,"subsVersion"… · ✅已确认广告消失
- [12-06 21:56:12] ⚡ 执行动作（微信 · 开屏广告-微信小程序 · 规则）：clickCenter · 成功 {"kind":"action_performed","message":"⚡ 执行动作（微信 · 开屏广告-微信小程序 · 规则）：clickCenter · 成功","actionType":"clickCenter","result":true,"durationMs":104,"subsId":667,"sub… · 🔁点击后广告疑似仍在

## 3. 详细执行记录（引擎日志最近 120 条，时间正序；表内保留最近 1200 条）
- [12-06 21:50:31]ℹ️ 🧩 内嵌订阅已启用：id667的GKD订阅🚀（id=667 · 1014 款应用）
- [12-06 21:50:31]ℹ️ 🧩 内嵌订阅已启用：奥怪的GKD订阅（id=86 · 72 款应用）
- [12-06 21:50:31]ℹ️ 🧩 规则源就绪：2 个内嵌订阅已启用，规则引擎进入监听
- [12-06 21:50:31]ℹ️ 📦 厂商预装应用补充规则已合入本地订阅（批次 v1）：新增 4 款：com.hihonor.cloudmusic、com.hihonor.youku.video、com.hihonor.health、cn.longniu.pages——可在订阅页查看或删除
- [12-06 21:50:32]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-06 21:50:34]ℹ️ 🔔 发现新版本 v2.1.14（顶部横幅已提示，下载见「版本」页）
- [12-06 21:53:03]ℹ️ 🧹 已自动移除内嵌订阅 #86（订阅择优收敛：该源约两个月未更新且日志实证评估负载最高、跳过产出最低，v8.1.8 起卫士最多保留两个订阅源。如仍需要可在订阅页手动重新添加）
- [12-06 21:53:03]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-06 21:53:04]ℹ️ 📦 厂商预装应用补充规则已合入本地订阅（批次 v3）：新增 3 款：com.chuange.youjia、com.yxl.medicinemanager、com.zhaopin.social；跳过 4 款（已有同名规则组，不覆盖）——可在订阅页查看或删除
- [12-06 21:53:05]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-06 21:54:28]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-06 21:54:28]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-06 21:54:29]ℹ️ 🧭 应用暂无规则（miui.systemui.plugin）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-06 21:56:07]ℹ️ 🧭 应用暂无规则（com.miui.personalassistant）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-06 21:56:08]ℹ️ 🧱 规则未参与评估（com.tencent.mm）：已停用组[分段广告-朋友圈广告/功能类-微信设备快捷登录/功能类-自动授权登录 等45组] · 当前页面(LauncherUI)不适用规则 2 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-朋友圈广告","功能类-微信设备快捷登录","功能类-自动授权登录","功能类-微信读书网页版扫码登录自动授权","功能类-自动领取红包","功能类-自动[关闭]已抢完的红包","功能类-自动[选中]发送原图","功能类-…
- [12-06 21:56:12]ℹ️ ⚡ 执行动作（微信 · 开屏广告-微信小程序 · 规则）：clickCenter · 成功 {"kind":"action_performed","message":"⚡ 执行动作（微信 · 开屏广告-微信小程序 · 规则）：clickCenter · 成功","actionType":"clickCenter","result":true,"durationMs":104,"subsId":667,"sub…
- [12-06 21:56:12]⚠️ 🔁 点击后广告疑似仍在（com.tencent.mm · 开屏广告-微信小程序 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E1-6efrf ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-06 21:56:23]ℹ️ 🧭 应用暂无规则（li.songe.gkd）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-06 21:56:23]ℹ️ 🧱 规则未参与评估（li.songe.gkd）：已停用组[功能类-删除快照二次提示] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-删除快照二次提示"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-06 21:56:31]ℹ️ 🧱 规则未参与评估（com.cainiao.wireless）：已停用组[全屏广告-弹窗广告/局部广告-卡片广告/更新提示 等9组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告-弹窗广告","局部广告-卡片广告","更新提示","权限提示-通知权限","评价提示","功能类-询问[是否要查询包裹]弹窗","功能类-包裹页面-自动展开更多物流信息","其他-好友代取功能提示","局部广告-超时享服务…
- [12-06 21:56:31]ℹ️ ✅ 跳过结果确认（com.tencent.mm · 开屏广告-微信小程序 · 规则）：目标消失(同页规则不再命中) · 19558ms 内取得证据 · E1-6efrf {"eventId":"E1-6efrf","appId":"com.tencent.mm","activityId":"com.tencent.mm.plugin.appbrand.ui.AppBrandUI00","groupName":"开屏广告-微信小程序","ruleName":"","evidence":"…
- [12-06 21:56:32]ℹ️ ⚡ 执行动作（菜鸟 · 开屏广告-全局 · 规则）：clickNode · 成功 {"kind":"action_performed","message":"⚡ 执行动作（菜鸟 · 开屏广告-全局 · 规则）：clickNode · 成功","actionType":"clickNode","result":true,"durationMs":6,"subsId":667,"subsVersion"…
- [12-06 21:56:41]ℹ️ ✅ 跳过结果确认（com.cainiao.wireless · 开屏广告-全局 · 规则）：目标消失+页面切换 · 9572ms 内取得证据 · E2-6evaq {"eventId":"E2-6evaq","appId":"com.cainiao.wireless","activityId":"com.cainiao.wireless.homepage.view.activity.AdsActivity","groupName":"开屏广告-全局","ruleName":"",…
- [12-06 21:56:44]ℹ️ ⚡ 执行动作（微信 · 开屏广告-微信小程序 · 规则）：clickCenter · 成功 {"kind":"action_performed","message":"⚡ 执行动作（微信 · 开屏广告-微信小程序 · 规则）：clickCenter · 成功","actionType":"clickCenter","result":true,"durationMs":114,"subsId":667,"sub…
- [12-06 21:57:09]ℹ️ 🧱 规则未参与评估（com.netease.cloudmusic）：已停用组[分段广告-卡片广告/局部广告-卡片广告/全屏广告-弹窗广告 等10组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-卡片广告","局部广告-卡片广告","全屏广告-弹窗广告","全屏广告-VIP弹窗","更新提示","功能类-扫码后自动点击[授权登录]","分段广告-搜索页广告","其他-分享时[取消勾选]得现金","功能类-自动领取V…
- [12-06 21:57:09]ℹ️ ✅ 跳过结果确认（com.tencent.mm · 开屏广告-微信小程序 · 规则）：目标消失(同页规则不再命中) · 25174ms 内取得证据 · E3-6f4ka {"eventId":"E3-6f4ka","appId":"com.tencent.mm","activityId":"com.tencent.mm.plugin.appbrand.ui.AppBrandUI01","groupName":"开屏广告-微信小程序","ruleName":"","evidence":"…
- [12-06 21:57:09]ℹ️ ⚡ 执行动作（网易云音乐 · 开屏广告 · 规则）：clickNode · 成功 {"kind":"action_performed","message":"⚡ 执行动作（网易云音乐 · 开屏广告 · 规则）：clickNode · 成功","actionType":"clickNode","result":true,"durationMs":37,"subsId":667,"subsVersion…
- [12-06 21:57:10]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.netease.cloudmusic）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-06 21:57:27]ℹ️ 🧱 规则未参与评估（com.ss.android.ugc.aweme.lite）：已停用组[更新提示/功能类-功能体验邀请弹窗/局部广告-打招呼表情 等13组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["更新提示","功能类-功能体验邀请弹窗","局部广告-打招呼表情","全屏广告-朋友推荐弹窗","权限提示-通知权限","功能类-选择图片时自动勾选原图","全屏广告","全屏广告-添加桌面小组件","功能类-刷到推广视频时[上滑]…
- [12-06 21:57:27]ℹ️ ❔ 跳过结果未确认（com.netease.cloudmusic · 开屏广告 · 规则）：观察窗内无后续评估证据（页面可能已切换但无规则活动）· E4-6foao {"eventId":"E4-6foao","appId":"com.netease.cloudmusic","activityId":"com.netease.cloudmusic.activity.MainActivity","groupName":"开屏广告","ruleName":"","evidence":"…
- [12-06 21:57:29]ℹ️ 🧭 应用暂无规则（com.miui.securitycenter）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-06 21:57:36]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme.lite）：70 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·青少年模式-全局] · not_matched×64 · query_child_unavailable×6 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.detail.ui.DetailActivity","windowStartMs":1796565447851,"scans":70,"statuses":{"not_matched":64,"query_child_unavailable…
- [12-06 21:57:41]ℹ️ ⚡ 执行动作（微信 · 开屏广告-微信小程序 · 规则）：clickCenter · 成功 {"kind":"action_performed","message":"⚡ 执行动作（微信 · 开屏广告-微信小程序 · 规则）：clickCenter · 成功","actionType":"clickCenter","result":true,"durationMs":109,"subsId":667,"sub…
- [12-06 21:57:41]⚠️ 🔁 点击后广告疑似仍在（com.tencent.mm · 开屏广告-微信小程序 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E5-6gckw ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-06 21:57:49]ℹ️ ✅ 跳过结果确认（com.tencent.mm · 开屏广告-微信小程序 · 规则）：目标消失(同页规则不再命中) · 8171ms 内取得证据 · E5-6gckw {"eventId":"E5-6gckw","appId":"com.tencent.mm","activityId":"com.tencent.mm.plugin.appbrand.ui.AppBrandUI01","groupName":"开屏广告-微信小程序","ruleName":"","evidence":"…
- [12-06 21:57:50]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.mm）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-06 21:59:17]ℹ️ ❓ 规则未命中（com.tencent.mm）：90 轮评估未命中 · 组[订阅667·开屏广告-微信小程序] · not_matched×90 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.tencent.mm.plugin.appbrand.ui.AppBrandUI01","windowStartMs":1796565549077,"scans":90,"statuses":{"not_matched":90},"groups":["订阅667·开屏广告-微信小程…
- [12-06 21:59:19]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.mm）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-06 22:00:05]ℹ️ ❓ 规则未命中（com.tencent.mm）：32 轮评估未命中 · 组[订阅667·开屏广告-微信小程序] · not_matched×30 · MatchTimeout×2 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.tencent.mm.plugin.appbrand.ui.AppBrandUI01","windowStartMs":1796565557207,"scans":32,"statuses":{"not_matched":30,"MatchTimeout":2},"groups":…
- [12-06 22:00:13]ℹ️ ❓ 规则未命中（com.tencent.mm）：204 轮评估未命中 · 组[订阅667·开屏广告-微信小程序] · not_matched×204 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.tencent.mm.plugin.appbrand.ui.AppBrandUI01","windowStartMs":1796565605008,"scans":204,"statuses":{"not_matched":204},"groups":["订阅667·开屏广告-微信…
- [12-06 22:00:21]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.mm）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-06 22:01:22]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.mm）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-06 22:02:22]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.mm）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-06 22:04:30]ℹ️ 🧭 应用暂无规则（miui.systemui.plugin）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-06 22:07:01]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-06 22:07:05]ℹ️ 🧱 规则未参与评估（com.miui.securitycenter）：已停用组[功能类-USB安装应用,自动点击[继续安装]/功能类-禁止获取定位/功能类-使用返回退出时直接点击[退出] 等10组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-USB安装应用,自动点击[继续安装]","功能类-禁止获取定位","功能类-使用返回退出时直接点击[退出]","功能类-电量已低于20%","功能类-高敏感权限自动确定","功能类-应用信息页-自启动提示","功能类-自动允…
- [12-06 22:07:42]ℹ️ 🧭 应用暂无规则（com.miui.securitycenter）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-06 22:08:22]ℹ️ 🧭 应用暂无规则（com.miui.personalassistant）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-06 22:08:27]ℹ️ ⚙️ 后台隐藏 → 开
- [12-06 22:08:41]ℹ️ ⚙️ 跳过触发提示 → 关
- [12-06 22:08:46]ℹ️ ⚙️ 跳过触发提示 → 关
- [12-06 22:09:14]ℹ️ 🧭 应用暂无规则（com.tencent.mm）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-06 22:09:14]ℹ️ 🧱 规则未参与评估（com.tencent.mm）：已停用组[分段广告-朋友圈广告/功能类-微信设备快捷登录/功能类-自动授权登录 等46组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-朋友圈广告","功能类-微信设备快捷登录","功能类-自动授权登录","功能类-微信读书网页版扫码登录自动授权","功能类-自动领取红包","功能类-自动[关闭]已抢完的红包","功能类-自动[选中]发送原图","功能类-…
- [12-06 22:11:12]ℹ️ ⚡ 执行动作（微信 · 开屏广告-微信小程序 · 规则）：clickCenter · 成功 {"kind":"action_performed","message":"⚡ 执行动作（微信 · 开屏广告-微信小程序 · 规则）：clickCenter · 成功","actionType":"clickCenter","result":true,"durationMs":104,"subsId":667,"sub…
- [12-06 22:11:12]⚠️ 🔁 点击后广告疑似仍在（com.tencent.mm · 开屏广告-微信小程序 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E6-6xqqp ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-06 22:11:58]ℹ️ ⚙️ 跳过触发提示 → 开
- [12-06 22:12:17]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.mm）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-06 22:12:22]ℹ️ ✅ 跳过结果确认（com.tencent.mm · 开屏广告-微信小程序 · 规则）：目标消失(同页规则不再命中) · 69151ms 内取得证据 · E6-6xqqp {"eventId":"E6-6xqqp","appId":"com.tencent.mm","activityId":"com.tencent.mm.plugin.appbrand.ui.AppBrandUI01","groupName":"开屏广告-微信小程序","ruleName":"","evidence":"…
- [12-06 22:12:23]ℹ️ ⚡ 执行动作（微信 · 开屏广告-微信小程序 · 规则）：clickCenter · 成功 {"kind":"action_performed","message":"⚡ 执行动作（微信 · 开屏广告-微信小程序 · 规则）：clickCenter · 成功","actionType":"clickCenter","result":true,"durationMs":108,"subsId":667,"sub…
- [12-06 22:12:24]⚠️ 🔁 点击后广告疑似仍在（com.tencent.mm · 开屏广告-微信小程序 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E7-6z9it ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-06 22:12:31]ℹ️ ✅ 跳过结果确认（com.tencent.mm · 开屏广告-微信小程序 · 规则）：目标消失(同页规则不再命中) · 8006ms 内取得证据 · E7-6z9it {"eventId":"E7-6z9it","appId":"com.tencent.mm","activityId":"com.tencent.mm.plugin.appbrand.ui.AppBrandUI00","groupName":"开屏广告-微信小程序","ruleName":"","evidence":"…
- [12-06 22:12:47]ℹ️ ❓ 规则未命中（com.tencent.mm）：72 轮评估未命中 · 组[订阅667·开屏广告-微信小程序 / 订阅667·分段广告-朋友圈广告 / 订阅667·全屏广告-小程序弹窗广告] · not_matched×49 · PrerequisitePending×20 · ActionDelay×3 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.tencent.mm.plugin.appbrand.ui.AppBrandUI00","windowStartMs":1796566359739,"scans":72,"statuses":{"not_matched":49,"PrerequisitePending":20,"A…
- [12-06 22:12:48]ℹ️ ⚡ 执行动作（微信 · 开屏广告-微信小程序 · 规则）：clickCenter · 成功 {"kind":"action_performed","message":"⚡ 执行动作（微信 · 开屏广告-微信小程序 · 规则）：clickCenter · 成功","actionType":"clickCenter","result":true,"durationMs":112,"subsId":667,"sub…
- [12-06 22:12:57]ℹ️ 🧭 应用暂无规则（com.miui.weather2）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-06 22:13:17]ℹ️ 🧱 规则未参与评估（com.ss.android.ugc.aweme.lite）：已停用组[更新提示/功能类-功能体验邀请弹窗/权限提示-通知权限 等7组] · 当前页面(MainActivity)不适用规则 3 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["更新提示","功能类-功能体验邀请弹窗","权限提示-通知权限","功能类-选择图片时自动勾选原图","功能类-刷到推广视频时[上滑]","功能类-自动切换到[作品]列表","功能类-自动开启[自动连播]"],"versionFil…
- [12-06 22:13:17]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme.lite）：3 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·青少年模式-全局] · not_matched×3 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.main.MainActivity","windowStartMs":1796565456263,"scans":3,"statuses":{"not_matched":3},"groups":["订阅667·开屏广告-全局","订阅667…
- [12-06 22:13:17]ℹ️ ✅ 跳过结果确认（com.tencent.mm · 开屏广告-微信小程序 · 规则）：目标消失(同页规则不再命中) · 29522ms 内取得证据 · E8-6zsbr {"eventId":"E8-6zsbr","appId":"com.tencent.mm","activityId":"com.tencent.mm.plugin.appbrand.ui.AppBrandUI01","groupName":"开屏广告-微信小程序","ruleName":"","evidence":"…
- [12-06 22:13:26]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme.lite）：191 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·青少年模式-全局 / 订阅667·局部广告-打招呼表情 / 订阅667·全屏广告-朋友推荐弹窗 / 订阅667·全屏广告 / 订阅667·全屏广告-添加桌面小组件 / 订阅667·局部广告-商品卡片] · not_matched×189 · que {"activityId":"com.ss.android.ugc.aweme.main.MainActivity","windowStartMs":1796566397817,"scans":191,"statuses":{"not_matched":189,"query_child_unavailable":2},…
- [12-06 22:13:34]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme.lite）：696 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·青少年模式-全局 / 订阅667·局部广告-打招呼表情 / 订阅667·全屏广告-朋友推荐弹窗 / 订阅667·全屏广告 / 订阅667·全屏广告-添加桌面小组件 / 订阅667·局部广告-商品卡片] · not_matched×502 · Mat {"activityId":"com.ss.android.ugc.aweme.main.MainActivity","windowStartMs":1796566406044,"scans":696,"statuses":{"not_matched":502,"MatchTimeout":194},"groups":…
- [12-06 22:13:38]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-06 22:17:25]ℹ️ 🧭 应用暂无规则（miui.systemui.plugin）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-06 22:17:26]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme.lite）：138 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·青少年模式-全局 / 订阅667·局部广告-打招呼表情 / 订阅667·全屏广告-朋友推荐弹窗 / 订阅667·全屏广告 / 订阅667·全屏广告-添加桌面小组件 / 订阅667·局部广告-商品卡片] · MatchTimeout×48 · not {"activityId":"com.ss.android.ugc.aweme.main.MainActivity","windowStartMs":1796566414053,"scans":138,"statuses":{"MatchTimeout":48,"not_matched":90},"groups":["…
- [12-06 22:17:44]ℹ️ 🧭 应用暂无规则（com.miui.securitycenter）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-06 22:17:50]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme.lite）：84 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·青少年模式-全局 / 订阅667·局部广告-打招呼表情 / 订阅667·全屏广告-朋友推荐弹窗 / 订阅667·全屏广告 / 订阅667·全屏广告-添加桌面小组件 / 订阅667·局部广告-商品卡片 / 订阅667·分段广告-搜索结果页广告] · n {"activityId":"com.ss.android.ugc.aweme.main.MainActivity","windowStartMs":1796566662557,"scans":84,"statuses":{"not_matched":72,"MatchTimeout":8,"query_child_u…
- [12-06 22:18:00]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme.lite）：150 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·青少年模式-全局 / 订阅667·分段广告-搜索结果页广告] · not_matched×100 · PrerequisitePending×32 · node_unavailable×6 · query_child_unavailable×9 · {"activityId":"com.ss.android.ugc.aweme.search.activity.SearchResultActivity","windowStartMs":1796566670684,"scans":150,"statuses":{"not_matched":100,"Prerequis…
- [12-06 22:18:08]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme.lite）：533 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·青少年模式-全局 / 订阅667·分段广告-搜索结果页广告] · MatchTimeout×321 · not_matched×106 · PrerequisitePending×106 · 样本[①点击[反馈]] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.search.activity.SearchResultActivity","windowStartMs":1796566680026,"scans":533,"statuses":{"MatchTimeout":321,"not_matc…
- [12-06 22:18:17]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme.lite）：387 轮评估未命中 · 组[订阅667·分段广告-搜索结果页广告 / 订阅667·开屏广告-全局 / 订阅667·青少年模式-全局] · not_matched×78 · PrerequisitePending×78 · MatchTimeout×231 · 样本[①点击[反馈]] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.search.activity.SearchResultActivity","windowStartMs":1796566688030,"scans":387,"statuses":{"not_matched":78,"Prerequisi…
- [12-06 22:18:25]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme.lite）：100 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·青少年模式-全局 / 订阅667·分段广告-搜索结果页广告] · MatchTimeout×60 · not_matched×20 · PrerequisitePending×20 · 样本[①点击[反馈]] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.search.activity.SearchResultActivity","windowStartMs":1796566697672,"scans":100,"statuses":{"MatchTimeout":60,"not_match…
- [12-06 22:18:36]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme.lite）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-06 22:19:37]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme.lite）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-06 22:20:38]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme.lite）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-06 22:21:38]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme.lite）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-06 22:22:36]ℹ️ 🧭 应用暂无规则（com.miui.personalassistant）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-06 22:22:51]ℹ️ 🔔 发现新版本 v2.1.16（顶部横幅已提示，下载见「版本」页）
- [12-06 22:23:03]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme.lite）：3 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·青少年模式-全局] · not_matched×3 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.bytedance.ies.ugc.aweme.photos.detail.flow.page.FlowPageActivity","windowStartMs":1796566955374,"scans":3,"statuses":{"not_matched":3},"group…

## 4. 异常与失败
- [12-06 21:56:12] 🔁 点击后广告疑似仍在（com.tencent.mm · 开屏广告-微信小程序 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E1-6efrf ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-06 21:57:41] 🔁 点击后广告疑似仍在（com.tencent.mm · 开屏广告-微信小程序 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E5-6gckw ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-06 22:11:12] 🔁 点击后广告疑似仍在（com.tencent.mm · 开屏广告-微信小程序 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E6-6xqqp ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-06 22:12:24] 🔁 点击后广告疑似仍在（com.tencent.mm · 开屏广告-微信小程序 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E7-6z9it ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- 上次崩溃堆栈: 无

## 5. 统计摘要
- 详细窗口(120 条内): 执行动作 8 · 动作失败 0 · 匹配未命中汇总 15 · 记录共 85 条
- 失败原因链: 规则未参与评估 13 · 点击后广告疑似仍在 4 · 引擎闸门拦截 11
- 跳过结果链: 已确认广告消失 7 · 结果未确认 1（eventId 关联动作行）
- 匹配性能窗口(最近样本): 事件→动作 48/176(n=8) · 动作API耗时 104/112(n=8)（p50/p95, ms）
- 应用触发榜: 微信(com.tencent.mm) 6 次（动作执行口径，非确认跳过）
- 应用触发榜: 网易云音乐(com.netease.cloudmusic) 1 次（动作执行口径，非确认跳过）
- 应用触发榜: 菜鸟(com.cainiao.wireless) 1 次（动作执行口径，非确认跳过）

## 6. 日志说明
- 采集范围: 详细引擎日志表(上限 1200 条,本次取最近 120 条) + 触发记录表(上限 500 条,本次取 30 条) + 崩溃存档(≤20 份,非删除式读取)
- 统计口径: 「进程本次启动」计数为本次进程生命周期累计;「窗口」指本次上传所取日志条数范围;能耗口径与 7.15.14 一致(系数估算,非实测)
- 失败诊断链: 规则未参与评估(停用/不兼容/版本门槛/页面不适用) · 规则未命中(含首个未命中样本) · 动作失败(细分节点不可见/拒绝点击/手势缺失) · 点击后广告疑似仍在(代理信号) · 引擎闸门拦截
- 跳过结果状态机(v8.1.1): 动作成功后 8s 观察窗内——同规则不再命中或页面切换 → splash_dismissed；无后续证据 → result_unknown；同规则再次命中 → action_no_effect 链。同一 eventId 贯穿动作行与结果行
- 性能口径: p50/p95 为最近 64 个样本的分布，事件→动作为「事件到达→动作完成」粗口径（含排队），扫描→命中为单轮扫描内首个命中耗时
- 口径说明(v8.1.8): 「执行动作/触发/累计触发」= 动作执行成功，不等于广告确认消失；只有「已确认广告消失」才是确认口径（动作行与结果行经 eventId 关联）
- 脱敏说明: 手机号/身份证/邮箱/IPv4 在提交前后双层脱敏;屏幕内容不会上传;订阅与规则数据仅含包名/类名/选择器文本
