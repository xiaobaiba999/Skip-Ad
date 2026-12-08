<!-- skip-ad-record:{"schema":2,"type":"engine-log","device":"2bcfb81e","model":"Xiaomi 2211133C","android":"16","sdk":36,"ver":"2.1.19","code":91400,"ch":"72小时自动","at":"2026-12-08T04:24:23Z"} -->

## 0. 批次历史（本设备上传事务日志，最近 1 次）
| 时间 | 版本 | 动作 | 确认消失 | 未命中 | 失败 |
|---|---|---|---|---|---|
| 2026-12-08 12:24 | v2.1.19 | 5 | 2 | 15 | 0 |

## 1. 基本环境
- 应用: 开屏卫士 v2.1.19 (91400) · 通道 gkd
- 设备: Xiaomi 2211133C (fuxi), Android 16 (SDK 36)
- 上传设备号: 2bcfb81e（安装内稳定随机标识，用于日志归并关联，非硬件标识）
- 引擎状态: 无障碍服务运行中
- 上传时前台应用: 
- 进程本次启动: 无障碍事件 2620 · 规则扫描 359 · 拦截总数(累计) 5
- 上传通道: 72小时自动
- 能耗估算: 834 µWh（事件 2620×0.22 + 扫描 359×0.72，系数估算非实测）

## 2. 最新触发记录（最多 30 条）
- [12-08 11:57:02] ⚡ 执行动作（滴滴 · 开屏广告-全局 · 规则）：clickCenter · 成功 {"kind":"action_performed","message":"⚡ 执行动作（滴滴 · 开屏广告-全局 · 规则）：clickCenter · 成功","actionType":"clickCenter","result":true,"durationMs":107,"subsId":667,"subsVe… · ✅已确认广告消失
- [12-08 11:56:20] ⚡ 执行动作（中国联通 · 开屏广告-全局 · 规则）：clickNode · 成功 {"kind":"action_performed","message":"⚡ 执行动作（中国联通 · 开屏广告-全局 · 规则）：clickNode · 成功","actionType":"clickNode","result":true,"durationMs":28,"subsId":667,"subsVersi… · 🔁点击后广告疑似仍在
- [12-08 11:56:10] ⚡ 执行动作（中国电信 · 开屏广告 · 规则）：clickNode · 成功 {"kind":"action_performed","message":"⚡ 执行动作（中国电信 · 开屏广告 · 规则）：clickNode · 成功","actionType":"clickNode","result":true,"durationMs":36,"subsId":667,"subsVersion"… · ❔结果未确认
- [12-08 11:55:00] ⚡ 执行动作（QQ音乐 · 开屏广告 · 规则）：clickCenter · 成功 {"kind":"action_performed","message":"⚡ 执行动作（QQ音乐 · 开屏广告 · 规则）：clickCenter · 成功","actionType":"clickCenter","result":true,"durationMs":111,"subsId":667,"subsVer… · ❔结果未确认
- [12-08 11:53:11] ⚡ 执行动作（QQ音乐 · 开屏广告 · 规则）：clickCenter · 成功 {"kind":"action_performed","message":"⚡ 执行动作（QQ音乐 · 开屏广告 · 规则）：clickCenter · 成功","actionType":"clickCenter","result":true,"durationMs":117,"subsId":667,"subsVer… · ❔结果未确认

## 3. 详细执行记录（引擎日志最近 120 条，时间正序；表内保留最近 1200 条）
- [12-08 11:49:50]ℹ️ 🧩 内嵌订阅已启用：id667的GKD订阅🚀（id=667 · 1014 款应用）
- [12-08 11:49:50]ℹ️ 🧩 内嵌订阅已启用：奥怪的GKD订阅（id=86 · 72 款应用）
- [12-08 11:49:50]ℹ️ 🧩 规则源就绪：2 个内嵌订阅已启用，规则引擎进入监听
- [12-08 11:49:50]ℹ️ 📦 厂商预装应用补充规则已合入本地订阅（批次 v1）：新增 4 款：com.hihonor.cloudmusic、com.hihonor.youku.video、com.hihonor.health、cn.longniu.pages——可在订阅页查看或删除
- [12-08 11:49:52]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-08 11:49:56]ℹ️ 🔔 发现新版本 v2.1.19（顶部横幅已提示，下载见「版本」页）
- [12-08 11:50:39]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-08 11:50:40]ℹ️ 🧭 应用暂无规则（miui.systemui.plugin）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-08 11:50:40]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-08 11:50:47]ℹ️ 🧭 应用暂无规则（com.miui.securitycenter）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-08 11:50:47]ℹ️ 🧱 规则未参与评估（com.miui.securitycenter）：已停用组[功能类-USB安装应用,自动点击[继续安装]/功能类-禁止获取定位/功能类-使用返回退出时直接点击[退出] 等14组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-USB安装应用,自动点击[继续安装]","功能类-禁止获取定位","功能类-使用返回退出时直接点击[退出]","功能类-电量已低于20%","功能类-高敏感权限自动确定","功能类-应用信息页-自启动提示","功能类-自动允…
- [12-08 11:52:22]ℹ️ ⚙️ 后台隐藏 → 开
- [12-08 11:52:32]ℹ️ 🧭 应用暂无规则（com.miui.personalassistant）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-08 11:52:32]ℹ️ 🧭 应用暂无规则（com.android.quicksearchbox）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-08 11:53:09]ℹ️ 🧱 规则未参与评估（com.tencent.qqmusic）：已停用组[局部广告-卡片广告/全屏广告-弹窗广告/更新提示-内测体验弹窗 等9组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["局部广告-卡片广告","全屏广告-弹窗广告","更新提示-内测体验弹窗","评价提示-好评弹窗","分段广告-评论区广告","其他-播放页[猜你也会喜欢]推荐","局部广告-卡片广告","全屏广告","分段广告-评论区广告"],"v…
- [12-08 11:53:11]ℹ️ ⚡ 执行动作（QQ音乐 · 开屏广告 · 规则）：clickCenter · 成功 {"kind":"action_performed","message":"⚡ 执行动作（QQ音乐 · 开屏广告 · 规则）：clickCenter · 成功","actionType":"clickCenter","result":true,"durationMs":117,"subsId":667,"subsVer…
- [12-08 11:53:25]ℹ️ 🔔 发现新版本 v2.1.17（顶部横幅已提示，下载见「版本」页）
- [12-08 11:53:37]ℹ️ 🔔 发现新版本 v2.1.19（顶部横幅已提示，下载见「版本」页）
- [12-08 11:54:08]ℹ️ 🧭 应用暂无规则（com.miui.packageinstaller）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-08 11:54:08]ℹ️ 🧱 规则未参与评估（com.miui.packageinstaller）：已停用组[功能类-放弃开启安全守护/功能类-自动安装/更新应用/功能类-自动允许应用安装软件 等15组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-放弃开启安全守护","功能类-自动安装/更新应用","功能类-自动允许应用安装软件","功能类-安装来源不可信","功能类-关闭备案信息弹窗","功能类-无视风险继续安装","功能类-自动勾选[已了解此应用存在风险]","功…
- [12-08 11:54:23]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-08 11:54:24]ℹ️ 🧹 已自动移除内嵌订阅 #86（订阅择优收敛：该源约两个月未更新且日志实证评估负载最高、跳过产出最低，v8.1.8 起卫士最多保留两个订阅源。如仍需要可在订阅页手动重新添加）
- [12-08 11:54:24]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-08 11:54:24]ℹ️ 📦 厂商预装应用补充规则已合入本地订阅（批次 v4）：新增 4 款：com.chuange.youjia、com.yxl.medicinemanager、com.zhaopin.social、com.douban.frodo；跳过 4 款（已有同名规则组，不覆盖）——可在订阅页查看或删除
- [12-08 11:54:24]ℹ️ 🛡️ 豆瓣开屏误触治理（#2237）：上游订阅坐标点击组已默认停用，官方安全规则（文本/控件面，无坐标）已合入本地订阅——需要坐标兜底可在订阅页按应用重开
- [12-08 11:54:25]ℹ️ 🧭 应用暂无规则（miui.systemui.plugin）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-08 11:54:34]ℹ️ 🧭 应用暂无规则（com.android.quicksearchbox）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-08 11:54:54]ℹ️ 🧭 应用暂无规则（com.miui.personalassistant）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-08 11:54:58]ℹ️ 🧱 规则未参与评估（com.tencent.qqmusic）：已停用组[局部广告-卡片广告/全屏广告-弹窗广告/更新提示-内测体验弹窗 等6组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["局部广告-卡片广告","全屏广告-弹窗广告","更新提示-内测体验弹窗","评价提示-好评弹窗","分段广告-评论区广告","其他-播放页[猜你也会喜欢]推荐"],"versionFilteredRules":0,"activity…
- [12-08 11:55:00]ℹ️ ⚡ 执行动作（QQ音乐 · 开屏广告 · 规则）：clickCenter · 成功 {"kind":"action_performed","message":"⚡ 执行动作（QQ音乐 · 开屏广告 · 规则）：clickCenter · 成功","actionType":"clickCenter","result":true,"durationMs":111,"subsId":667,"subsVer…
- [12-08 11:55:01]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.qqmusic）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-08 11:55:35]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-08 11:55:54]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-08 11:56:10]ℹ️ 🧱 规则未参与评估（com.ct.client）：已停用组[功能类-软件更新/安装后的用户引导/更新提示/全屏广告-浮窗广告 等8组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-软件更新/安装后的用户引导","更新提示","全屏广告-浮窗广告","全屏广告-弹窗广告","权限提示-通知权限","功能类-右下角客服悬浮窗","局部广告-悬浮广告","功能类-英文版未登录时自动一键登录"],"versi…
- [12-08 11:56:10]ℹ️ ❔ 跳过结果未确认（com.tencent.qqmusic · 开屏广告 · 规则）：观察窗内无后续评估证据（页面可能已切换但无规则活动）· E1-7w8xz {"eventId":"E1-7w8xz","appId":"com.tencent.qqmusic","activityId":"com.tencent.qqmusic.activity.AppStarterActivity","groupName":"开屏广告","ruleName":"","evidence":"…
- [12-08 11:56:10]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ct.client）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-08 11:56:10]ℹ️ ⚡ 执行动作（中国电信 · 开屏广告 · 规则）：clickNode · 成功 {"kind":"action_performed","message":"⚡ 执行动作（中国电信 · 开屏广告 · 规则）：clickNode · 成功","actionType":"clickNode","result":true,"durationMs":36,"subsId":667,"subsVersion"…
- [12-08 11:56:19]ℹ️ 🧱 规则未参与评估（com.sinovatech.unicom.ui）：已停用组[权限提示/更新提示/全屏广告-首页弹窗广告 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["权限提示","更新提示","全屏广告-首页弹窗广告","局部广告-首页右下角卡片悬浮窗","全屏广告-剩余话费弹窗广告"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-08 11:56:19]ℹ️ ❔ 跳过结果未确认（com.ct.client · 开屏广告 · 规则）：观察窗内无后续评估证据（页面可能已切换但无规则活动）· E2-7xqqc {"eventId":"E2-7xqqc","appId":"com.ct.client","activityId":"com.ct.client.activity.SplashActivity","groupName":"开屏广告","ruleName":"","evidence":"none","successAt…
- [12-08 11:56:20]ℹ️ ⚡ 执行动作（中国联通 · 开屏广告-全局 · 规则）：clickNode · 成功 {"kind":"action_performed","message":"⚡ 执行动作（中国联通 · 开屏广告-全局 · 规则）：clickNode · 成功","actionType":"clickNode","result":true,"durationMs":28,"subsId":667,"subsVersi…
- [12-08 11:56:21]⚠️ 🔁 点击后广告疑似仍在（com.sinovatech.unicom.ui · 开屏广告-全局 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E3-7xz09 ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-08 11:56:39]ℹ️ 🧱 规则未参与评估（com.jingyao.easybike）：已停用组[更新提示/权限提示-悬浮窗权限/权限提示-通知权限 等8组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["更新提示","权限提示-悬浮窗权限","权限提示-通知权限","权限提示-定位权限","全屏广告-弹窗广告","全屏广告-关闭公众号提醒","局部广告-右侧悬浮广告","其他-新人教学弹窗"],"versionFilteredRul…
- [12-08 11:56:41]ℹ️ ✅ 跳过结果确认（com.sinovatech.unicom.ui · 开屏广告-全局 · 规则）：页面切换 · 20258ms 内取得证据 · E3-7xz09 {"eventId":"E3-7xz09","appId":"com.sinovatech.unicom.ui","activityId":"com.sinovatech.unicom.basic.ui.activity.WelcomeClient","groupName":"开屏广告-全局","ruleName":"…
- [12-08 11:57:01]ℹ️ 🧱 规则未参与评估（com.sdu.didi.psnger）：已停用组[局部广告-悬浮窗/更新提示/全屏广告-弹窗广告 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["局部广告-悬浮窗","更新提示","全屏广告-弹窗广告","全屏广告-[升级一键付款]弹窗","其他-追加车型提示"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-08 11:57:02]ℹ️ ⚡ 执行动作（滴滴 · 开屏广告-全局 · 规则）：clickCenter · 成功 {"kind":"action_performed","message":"⚡ 执行动作（滴滴 · 开屏广告-全局 · 规则）：clickCenter · 成功","actionType":"clickCenter","result":true,"durationMs":107,"subsId":667,"subsVe…
- [12-08 12:02:20]ℹ️ 🧭 应用暂无规则（com.miui.misound）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-08 12:02:27]ℹ️ 🧱 规则未参与评估（com.tencent.mm）：已停用组[分段广告-朋友圈广告/功能类-微信设备快捷登录/功能类-自动授权登录 等45组] · 当前页面(LauncherUI)不适用规则 2 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-朋友圈广告","功能类-微信设备快捷登录","功能类-自动授权登录","功能类-微信读书网页版扫码登录自动授权","功能类-自动领取红包","功能类-自动[关闭]已抢完的红包","功能类-自动[选中]发送原图","功能类-…
- [12-08 12:04:27]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-08 12:04:28]ℹ️ 🧭 应用暂无规则（miui.systemui.plugin）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-08 12:04:30]ℹ️ 🧱 规则未参与评估（com.eg.android.AlipayGphone）：已停用组[全屏广告-关闭花呗升级弹窗/权限提示-定位权限/权限提示-通知权限 等25组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告-关闭花呗升级弹窗","权限提示-定位权限","权限提示-通知权限","更新提示-版本更新弹窗","全屏广告-小组件弹窗","全屏广告-借呗消费信贷协议","功能类-支付后自动点击完成","全屏广告-弹窗广告","全屏广告-…
- [12-08 12:04:30]ℹ️ ✅ 跳过结果确认（com.sdu.didi.psnger · 开屏广告-全局 · 规则）：目标消失(同页规则不再命中) · 448750ms 内取得证据 · E4-7yuq0 {"eventId":"E4-7yuq0","appId":"com.sdu.didi.psnger","groupName":"开屏广告-全局","ruleName":"","evidence":"目标消失(同页规则不再命中)","successAt":1796702222088,"settleAt":1796702…
- [12-08 12:18:33]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-08 12:18:33]ℹ️ 🧭 应用暂无规则（miui.systemui.plugin）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-08 12:18:47]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.antfortune.wealth）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-08 12:18:49]ℹ️ 🧭 应用暂无规则（com.miui.personalassistant）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-08 12:21:14]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-08 12:21:19]ℹ️ 🧱 规则未参与评估（com.ss.android.ugc.lifeservices）：已停用组[功能类-自动[放弃支付]] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动[放弃支付]"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-08 12:21:28]ℹ️ ❓ 规则未命中（com.ss.android.ugc.lifeservices）：93 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×93 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.main.MainActivity","windowStartMs":1796703680304,"scans":93,"statuses":{"not_matched":93},"groups":["订阅667·开屏广告-全局","订阅6…
- [12-08 12:21:30]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.lifeservices）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-08 12:22:27]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-08 12:22:29]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-08 12:22:30]ℹ️ ❓ 规则未命中（com.ss.android.ugc.lifeservices）：27 轮评估未命中 · 组[订阅667·更新提示-全局 / 订阅667·青少年模式-全局 / 订阅667·开屏广告-全局] · not_matched×22 · MatchTimeout×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.main.MainActivity","windowStartMs":1796703688328,"scans":27,"statuses":{"not_matched":22,"MatchTimeout":5},"groups":["订阅…
- [12-08 12:22:38]ℹ️ ❓ 规则未命中（com.ss.android.ugc.lifeservices）：119 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×119 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.main.MainActivity","windowStartMs":1796703750106,"scans":119,"statuses":{"not_matched":119},"groups":["订阅667·开屏广告-全局","订…
- [12-08 12:22:41]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.lifeservices）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-08 12:23:06]ℹ️ 🧭 应用暂无规则（com.android.quicksearchbox）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-08 12:23:18]ℹ️ ❓ 规则未命中（com.ss.android.ugc.lifeservices）：104 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · query_child_unavailable×2 · not_matched×96 · node_unavailable×6 · 样本[规则2] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.main.MainActivity","windowStartMs":1796703787894,"scans":104,"statuses":{"query_child_unavailable":2,"not_matched":96,"n…
- [12-08 12:23:26]ℹ️ ❓ 规则未命中（com.ss.android.ugc.lifeservices）：175 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×161 · node_unavailable×14 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.main.MainActivity","windowStartMs":1796703798089,"scans":175,"statuses":{"not_matched":161,"node_unavailable":14},"group…
- [12-08 12:23:34]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-08 12:23:35]ℹ️ ❓ 规则未命中（com.ss.android.ugc.lifeservices）：10 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · node_unavailable×5 · not_matched×5 ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.bullet.ui.BulletContainerActivity","windowStartMs":1796703806296,"scans":10,"statuses":{"node_unavailable":5,"not_matche…
- [12-08 12:23:43]ℹ️ ❓ 规则未命中（com.ss.android.ugc.lifeservices）：135 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×125 · node_unavailable×10 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.bullet.ui.BulletContainerActivity","windowStartMs":1796703815093,"scans":135,"statuses":{"not_matched":125,"node_unavail…
- [12-08 12:23:45]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.lifeservices）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-08 12:24:11]ℹ️ ❓ 规则未命中（com.ss.android.ugc.lifeservices）：36 轮评估未命中 · 组[订阅667·青少年模式-全局 / 订阅667·开屏广告-全局 / 订阅667·更新提示-全局] · not_matched×26 · node_unavailable×4 · MatchTimeout×6 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.bullet.ui.BulletContainerActivity","windowStartMs":1796703823112,"scans":36,"statuses":{"not_matched":26,"node_unavailab…
- [12-08 12:24:19]ℹ️ ❓ 规则未命中（com.ss.android.ugc.lifeservices）：211 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×211 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.bytedance.locallife.page.pdp.LifePdpActivity","windowStartMs":1796703851348,"scans":211,"statuses":{"not_matched":211},"groups":["订阅667·开屏广告-…
- [12-08 12:24:23]ℹ️ ❓ 规则未命中（com.jingyao.easybike）：4 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·青少年模式-全局] · node_unavailable×4 ——上传日志可帮我们补规则 {"activityId":"com.hellobike.atlas.business.portal.PortalActivity","windowStartMs":1796702201243,"scans":4,"statuses":{"node_unavailable":4},"groups":["订阅667·开屏…
- [12-08 12:24:23]ℹ️ ❓ 规则未命中（com.banyac.midrive.app）：85 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×80 · node_unavailable×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.banyac.midrive.app.start.splash.SplashActivity","windowStartMs":1796702208405,"scans":85,"statuses":{"not_matched":80,"node_unavailable":5},"…
- [12-08 12:24:23]ℹ️ ❓ 规则未命中（com.eg.android.AlipayGphone）：2 轮评估未命中 · 组[订阅667·开屏广告-小程序开屏广告] · not_matched×2 · 样本[①点击[跳过]] ——上传日志可帮我们补规则 {"windowStartMs":1796702670838,"scans":2,"statuses":{"not_matched":2},"groups":["订阅667·开屏广告-小程序开屏广告"],"sampleRule":"①点击[跳过]","sampleSelector":"@View[id=null][te…
- [12-08 12:24:23]ℹ️ ❓ 规则未命中（com.mutangtech.qianji）：118 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×118 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.mutangtech.qianji.bill.add.AddBillActivity","windowStartMs":1796702682029,"scans":118,"statuses":{"not_matched":118},"groups":["订阅667·开屏广告-全局…
- [12-08 12:24:23]ℹ️ ❓ 规则未命中（com.antfortune.wealth）：159 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · query_child_unavailable×2 · not_matched×152 · MatchTimeout×5 · 样本[规则2] ——上传日志可帮我们补规则 {"activityId":"com.alipay.mobile.quinox.LauncherActivity","windowStartMs":1796703520000,"scans":159,"statuses":{"query_child_unavailable":2,"not_matched":152,"M…
- [12-08 12:24:23]ℹ️ ❓ 规则未命中（com.ss.android.ugc.lifeservices）：37 轮评估未命中（节流汇总：1 窗口同款 · 自 1796703859362） · 组[订阅667·更新提示-全局 / 订阅667·青少年模式-全局 / 订阅667·开屏广告-全局] · not_matched×35 · MatchTimeout×2 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.bytedance.locallife.page.pdp.LifePdpActivity","windowStartMs":1796703859362,"scans":37,"statuses":{"not_matched":35,"MatchTimeout":2},"groups…

## 4. 异常与失败
- [12-08 11:56:21] 🔁 点击后广告疑似仍在（com.sinovatech.unicom.ui · 开屏广告-全局 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E3-7xz09 ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- 上次崩溃堆栈: 无

## 5. 统计摘要
- 详细窗口(120 条内): 执行动作 5 · 动作失败 0 · 匹配未命中汇总 15 · 记录共 79 条
- 失败原因链: 规则未参与评估 15 · 点击后广告疑似仍在 1 · 引擎闸门拦截 12
- 跳过结果链: 已确认广告消失 2 · 结果未确认 2（eventId 关联动作行）
- 匹配性能窗口(最近样本): 事件→动作 76/78(n=4) · 动作API耗时 36/107(n=4)（p50/p95, ms）
- 应用触发榜: QQ音乐(com.tencent.qqmusic) 2 次（动作执行口径，非确认跳过）
- 应用触发榜: 滴滴(com.sdu.didi.psnger) 1 次（动作执行口径，非确认跳过）
- 应用触发榜: 中国联通(com.sinovatech.unicom.ui) 1 次（动作执行口径，非确认跳过）
- 应用触发榜: 中国电信(com.ct.client) 1 次（动作执行口径，非确认跳过）

## 6. 日志说明
- 采集范围: 详细引擎日志表(上限 1200 条,本次取最近 120 条) + 触发记录表(上限 500 条,本次取 30 条) + 崩溃存档(≤20 份,非删除式读取)
- 统计口径: 「进程本次启动」计数为本次进程生命周期累计;「窗口」指本次上传所取日志条数范围;能耗口径与 7.15.14 一致(系数估算,非实测)
- 失败诊断链: 规则未参与评估(停用/不兼容/版本门槛/页面不适用) · 规则未命中(含首个未命中样本) · 动作失败(细分节点不可见/拒绝点击/手势缺失) · 点击后广告疑似仍在(代理信号) · 引擎闸门拦截
- 跳过结果状态机(v8.1.1): 动作成功后 8s 观察窗内——同规则不再命中或页面切换 → splash_dismissed；无后续证据 → result_unknown；同规则再次命中 → action_no_effect 链。同一 eventId 贯穿动作行与结果行
- 性能口径: p50/p95 为最近 64 个样本的分布，事件→动作为「事件到达→动作完成」粗口径（含排队），扫描→命中为单轮扫描内首个命中耗时
- 口径说明(v8.1.8): 「执行动作/触发/累计触发」= 动作执行成功，不等于广告确认消失；只有「已确认广告消失」才是确认口径（动作行与结果行经 eventId 关联）
- 脱敏说明: 手机号/身份证/邮箱/IPv4 在提交前后双层脱敏;屏幕内容不会上传;订阅与规则数据仅含包名/类名/选择器文本
