<!-- skip-ad-record:{"schema":2,"type":"engine-log","device":"d7daa05a","model":"vivo V2405A","android":"17","sdk":37,"ver":"2.1.49","code":98100,"ch":"72小时自动","at":"2026-12-23T15:56:23Z"} -->

## 0. 批次历史（本设备上传事务日志，最近 1 次）
| 时间 | 版本 | 动作 | 确认消失 | 未命中 | 失败 |
|---|---|---|---|---|---|
| 2026-12-23 23:56 | v2.1.49 | 1 | 1 | 15 | 0 |

## 1. 基本环境
- 应用: 开屏卫士 v2.1.49 (98100) · 通道 gkd
- 设备: vivo V2405A (PD2405), Android 17 (SDK 37)
- 上传设备号: d7daa05a（安装内稳定随机标识，用于日志归并关联，非硬件标识）
- 引擎状态: 无障碍服务运行中
- 上传时前台应用: com.example.piliplus
- 进程本次启动: 无障碍事件 4036 · 规则扫描 632 · 拦截总数(累计) 1
- 上传通道: 72小时自动
- 能耗估算: 1342 µWh（事件 4036×0.22 + 扫描 632×0.72，系数估算非实测）

## 2. 最新触发记录（最多 30 条）
- [12-23 23:49:59] ⚡ 执行动作（葫芦侠 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/verify/fresh/105ms {"kind":"action_performed","message":"⚡ 执行动作（葫芦侠 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/verify/fresh/105ms","actionType":"clickNode","result":true,"durationMs":10… · ✅已确认广告消失

## 3. 详细执行记录（引擎日志最近 120 条，时间正序；表内保留最近 1200 条）
- [12-23 22:59:24]⚠️ 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := false，与首页「暂停防护」按钮语义一致）
- [12-23 22:59:24]ℹ️ ⏸ 防护已暂停（暂停期间不匹配不点击）
- [12-23 22:59:24]ℹ️ 🧩 内嵌订阅已启用：id667的GKD订阅🚀（id=667 · 1014 款应用）
- [12-23 22:59:24]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-23 22:59:24]ℹ️ 📦 厂商预装应用补充规则已合入本地订阅（批次 v13）：新增 14 款：com.hihonor.cloudmusic、com.hihonor.youku.video、com.hihonor.health、cn.longniu.pages、com.chuange.youjia、com.yxl.medicinemanager、com.zhaopin.social、com.douban.frodo、c
- [12-23 22:59:24]ℹ️ 🛡️ 豆瓣开屏误触治理（#2237）：上游订阅坐标点击组已默认停用，官方安全规则（文本/控件面，无坐标）已合入本地订阅——需要坐标兜底可在订阅页按应用重开
- [12-23 22:59:24]ℹ️ 🛡️ 微信朋友圈误触治理（#2302）：上游订阅朋友圈规则组已默认停用（头像启发式坐标 + 任意页返回键 = 误触源），官方精准版已合入本地订阅（默认关：文字/结构点击 + 隐藏广告标记坐标限 3 次 + 返回键只救广告落地页）——需要朋友圈广告跳过的请在订阅页开启官方组
- [12-23 22:59:24]ℹ️ 🛡️ 拼多多 back 误触治理（#2804）：上游订阅弹窗广告规则组已默认停用（返回键动作挂在首页主框架上——点个人中心被弹回首页的误触源），官方安全版已合入本地订阅（只点结构关闭钮，绝不按返回键）——需要弹窗跳过的请在订阅页开启安全版组
- [12-23 22:59:26]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-23 22:59:36]ℹ️ 🔔 发现新版本 v2.1.49（顶部横幅已提示，下载见「版本」页）
- [12-23 23:17:57]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-23 23:17:58]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-23 23:18:25]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-23 23:18:25]ℹ️ ✅ 全局规则组审计：3 组启用、全局规则 4 条——开屏广告-全局链路健康（普通应用由全局组兜底命中）
- [12-23 23:18:25]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-23 23:18:25]ℹ️ ⏸️ 扫描未执行（matching_disabled）——引擎闸门拦截，广告不会被处理
- [12-23 23:18:30]⚠️ 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := true，与首页「暂停防护」按钮语义一致）
- [12-23 23:19:00]ℹ️ 🧭 应用暂无规则（com.vivo.upslide）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-23 23:19:22]ℹ️ 🧭 应用暂无规则（com.vivo.systemuiplugin）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-23 23:19:31]ℹ️ 🧭 应用暂无规则（com.vivo.permissionmanager）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-23 23:20:17]ℹ️ 🧭 应用暂无规则（com.iqoo.powersaving）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-23 23:21:15]ℹ️ ⚙️ 后台隐藏 → 开
- [12-23 23:21:56]ℹ️ 🧱 规则未参与评估（com.tencent.mm）：已停用组[分段广告-朋友圈广告/功能类-微信设备快捷登录/功能类-自动授权登录 等45组] · 当前页面(LauncherUI)不适用规则 17 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-朋友圈广告","功能类-微信设备快捷登录","功能类-自动授权登录","功能类-微信读书网页版扫码登录自动授权","功能类-自动领取红包","功能类-自动[关闭]已抢完的红包","功能类-自动[选中]发送原图","功能类-…
- [12-23 23:22:03]ℹ️ 🧱 规则未参与评估（com.ss.android.ugc.aweme）：已停用组[局部广告/更新提示-关闭更新弹窗/功能类-自动[查看原图] 等30组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["局部广告","更新提示-关闭更新弹窗","功能类-自动[查看原图]","权限提示-通知权限","功能类-自动勾选原图","其他-休息提醒","全屏广告-小组件弹窗","全屏广告","权限提示-录音权限","权限提示-通讯录权限","…
- [12-23 23:22:12]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme）：104 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×104 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomActivity","windowStartMs":1798039323434,"scans":104,"statuses":{"not_matched":104},"groups…
- [12-23 23:22:13]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 23:22:36]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme）：3 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×3 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.detail.ui.DetailActivity","windowStartMs":1798039332086,"scans":3,"statuses":{"not_matched":3},"groups":["订阅667·开屏广告"],"…
- [12-23 23:22:44]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme）：113 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×113 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.detail.ui.DetailActivity","windowStartMs":1798039356463,"scans":113,"statuses":{"not_matched":113},"groups":["订阅667·开屏广告…
- [12-23 23:23:13]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 23:24:13]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 23:25:14]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 23:26:14]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 23:27:15]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 23:28:15]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 23:29:15]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 23:30:15]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 23:31:16]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 23:32:16]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 23:33:16]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 23:34:16]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 23:34:58]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-23 23:34:58]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-23 23:44:29]ℹ️ 🧱 规则未参与评估（com.ss.android.ugc.aweme）：已停用组[局部广告/更新提示-关闭更新弹窗/功能类-自动[查看原图] 等30组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["局部广告","更新提示-关闭更新弹窗","功能类-自动[查看原图]","权限提示-通知权限","功能类-自动勾选原图","其他-休息提醒","全屏广告-小组件弹窗","全屏广告","权限提示-录音权限","权限提示-通讯录权限","…
- [12-23 23:44:30]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-23 23:44:46]ℹ️ 🧭 应用暂无规则（com.vivo.permissionmanager）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-23 23:44:51]ℹ️ 🧭 应用暂无规则（com.vivo.upslide）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-23 23:45:06]ℹ️ 🧭 应用暂无规则（moe.shizuku.privileged.api）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-23 23:45:07]⚠️ ⚠️ 无障碍服务已断开（切换自动化模式）
- [12-23 23:45:07]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakServicePrivileged）· 引擎开始监听 
- [12-23 23:45:14]⚠️ ⚠️ 无障碍服务已断开（切换自动化模式）
- [12-23 23:45:14]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-23 23:45:14]⚠️ ⚠️ 无障碍服务已断开（切换自动化模式）
- [12-23 23:45:14]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakServicePrivileged）· 引擎开始监听 
- [12-23 23:45:18]⚠️ ⚠️ 无障碍服务已断开（切换自动化模式）
- [12-23 23:45:18]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-23 23:45:18]⚠️ ⚠️ 无障碍服务已断开（切换自动化模式）
- [12-23 23:45:18]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakServicePrivileged）· 引擎开始监听 
- [12-23 23:45:20]⚠️ ⚠️ 无障碍服务已断开（切换自动化模式）
- [12-23 23:45:20]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-23 23:45:20]⚠️ ⚠️ 无障碍服务已断开（切换自动化模式）
- [12-23 23:45:20]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakServicePrivileged）· 引擎开始监听 
- [12-23 23:45:38]ℹ️ ⚙️ statusService → 开
- [12-23 23:45:39]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-23 23:45:44]ℹ️ 🧭 应用暂无规则（com.vivo.systemuiplugin）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-23 23:47:09]ℹ️ 🧱 规则未参与评估（com.tencent.mm）：已停用组[分段广告-朋友圈广告/功能类-微信设备快捷登录/功能类-自动授权登录 等45组] · 当前页面(ChattingMainUI)不适用规则 17 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-朋友圈广告","功能类-微信设备快捷登录","功能类-自动授权登录","功能类-微信读书网页版扫码登录自动授权","功能类-自动领取红包","功能类-自动[关闭]已抢完的红包","功能类-自动[选中]发送原图","功能类-…
- [12-23 23:49:00]ℹ️ 🧭 应用暂无规则（com.vivo.timerwidget）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-23 23:49:01]ℹ️ 🧱 规则未参与评估（com.xingin.xhs）：已停用组[权限提示-通知权限/更新提示/分段广告-信息流广告 等22组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["权限提示-通知权限","更新提示","分段广告-信息流广告","全屏广告-优惠券弹窗","评价提示-评分弹窗","功能类-评论区-自动展开回复","局部广告-你可能感兴趣的人","局部广告-首页信息流中推荐博主","局部广告-直播间…
- [12-23 23:49:09]ℹ️ ❓ 规则未命中（com.xingin.xhs）：116 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×116 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.xingin.xhs.index.v2.IndexActivityV2","windowStartMs":1798040941378,"scans":116,"statuses":{"not_matched":116},"groups":["订阅667·开屏广告"],"sample…
- [12-23 23:49:14]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.xingin.xhs）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 23:49:52]ℹ️ 🧭 应用暂无规则（com.vivo.hiboard）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-23 23:49:53]ℹ️ ❓ 规则未命中（com.xingin.xhs）：18 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×18 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.xingin.im.ui.message.notificationV2.MsgNotificationV2Activity","windowStartMs":1798040949536,"scans":18,"statuses":{"not_matched":18},"groups…
- [12-23 23:49:59]ℹ️ ⚡ 执行动作（葫芦侠 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/verify/fresh/105ms {"kind":"action_performed","message":"⚡ 执行动作（葫芦侠 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/verify/fresh/105ms","actionType":"clickNode","result":true,"durationMs":10…
- [12-23 23:50:01]ℹ️ 🧭 应用暂无规则（com.vivo.gamecube）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-23 23:50:07]ℹ️ ✅ 跳过结果确认（com.huluxia.gametools · 开屏广告-全局 · 规则）：目标消失+页面切换 · 8023ms 内取得证据 · E1-5xzph {"eventId":"E1-5xzph","appId":"com.huluxia.gametools","activityId":"com.huluxia.gametools.ui.ToolSplashActivity","groupName":"开屏广告-全局","ruleName":"","evidence":…
- [12-23 23:50:09]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.huluxia.gametools）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 23:51:09]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.huluxia.gametools）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 23:54:03]ℹ️ 🧭 应用暂无规则（com.android.intentresolver）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-23 23:54:04]ℹ️ 🧭 应用暂无规则（bin.mt.plus）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-23 23:54:04]ℹ️ 🧱 规则未参与评估（bin.mt.plus）：已停用组[更新提示/通知提示-优惠活动弹窗] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["更新提示","通知提示-优惠活动弹窗"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-23 23:54:09]ℹ️ 🧭 应用暂无规则（com.android.packageinstaller）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-23 23:54:09]ℹ️ 🧱 规则未参与评估（com.android.packageinstaller）：已停用组[功能类-自动安装应用/功能类-授权本次安装/功能类-继续安装高风险应用 等9组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动安装应用","功能类-授权本次安装","功能类-继续安装高风险应用","功能类-勾选[已了解应用风险检测结果]","功能类-InstallerX自动安装","功能类-确认[未查询到此应用的 ICP 核准信息]","功能类…
- [12-23 23:54:13]ℹ️ 🧭 应用暂无规则（com.vivo.appfilter）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-23 23:54:14]ℹ️ 🧭 应用暂无规则（com.android.permissioncontroller）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-23 23:54:14]ℹ️ 🧱 规则未参与评估（com.android.permissioncontroller）：已停用组[权限提示-定位权限/权限提示-vivo-指定媒体内容] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["权限提示-定位权限","权限提示-vivo-指定媒体内容"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-23 23:54:22]ℹ️ ❓ 规则未命中（com.deepseek.web）：19 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×19 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.deepseek.web.MainActivity","windowStartMs":1798041254362,"scans":19,"statuses":{"not_matched":19},"groups":["订阅667·开屏广告-全局","订阅667·更新提示-全局","…
- [12-23 23:55:00]ℹ️ 🧭 应用暂无规则（com.vivo.upslide）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-23 23:55:12]ℹ️ ❓ 规则未命中（com.mediaeditor.video）：165 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×155 · node_unavailable×10 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.mediaeditor.video.ui.SplashActivity","windowStartMs":1798041303719,"scans":165,"statuses":{"not_matched":155,"node_unavailable":10},"groups":…
- [12-23 23:55:14]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.mediaeditor.video）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 23:55:21]ℹ️ ❓ 规则未命中（com.mediaeditor.video）：58 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×48 · node_unavailable×5 · MatchTimeout×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.mediaeditor.video.ui.MainV3Activity","windowStartMs":1798041312151,"scans":58,"statuses":{"not_matched":48,"node_unavailable":5,"MatchTimeout…
- [12-23 23:55:30]ℹ️ ❓ 规则未命中（com.mediaeditor.video）：188 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×181 · node_unavailable×7 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.mediaeditor.video.ui.picselect.MyCustomPic2SelectActivity","windowStartMs":1798041321930,"scans":188,"statuses":{"not_matched":181,"node_unav…
- [12-23 23:55:53]ℹ️ 🧱 规则未参与评估（com.example.piliplus）：已停用组[功能类-分P视频跳转] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-分P视频跳转"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-23 23:55:53]ℹ️ 🧭 应用暂无规则（com.example.piliplus）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-23 23:56:23]ℹ️ ❓ 规则未命中（com.android.permissioncontroller）：40 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×38 · query_child_unavailable×2 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.android.permissioncontroller.permission.ui.GrantPermissionsActivity","windowStartMs":1798039310342,"scans":40,"statuses":{"not_matched":38,"q…
- [12-23 23:56:23]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme）：96 轮评估未命中（节流汇总：5 窗口同款 · 自 1798039364998） · 组[订阅667·开屏广告] · not_matched×96 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.detail.ui.DetailActivity","windowStartMs":1798039364998,"scans":96,"statuses":{"not_matched":96},"groups":["订阅667·开屏广告"]…
- [12-23 23:56:23]ℹ️ ❓ 规则未命中（com.xingin.xhs）：6 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×6 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.xingin.xhs.index.v2.IndexActivityV2","windowStartMs":1798040993032,"scans":6,"statuses":{"not_matched":6},"groups":["订阅667·开屏广告"],"sampleRule…
- [12-23 23:56:23]ℹ️ ❓ 规则未命中（com.xingchen.assistant）：179 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×162 · query_child_unavailable×17 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.xingchen.assistant.MainActivity","windowStartMs":1798041236215,"scans":179,"statuses":{"not_matched":162,"query_child_unavailable":17},"group…
- [12-23 23:56:23]ℹ️ ❓ 规则未命中（com.deepseek.web）：173 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×173 · 样本[规则2] ——上传日志可帮我们补规则 {"activityId":"com.deepseek.web.MainActivity","windowStartMs":1798041262363,"scans":173,"statuses":{"not_matched":173},"groups":["订阅667·开屏广告-全局","订阅667·更新提示-全局"…
- [12-23 23:56:23]ℹ️ ❓ 规则未命中（com.mediaeditor.video）：214 轮评估未命中（节流汇总：2 窗口同款 · 自 1798041330347） · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×198 · node_unavailable×11 · MatchTimeout×5 · 样本[规则0] ——上传日志可帮 {"activityId":"com.mediaeditor.video.ui.MainV3Activity","windowStartMs":1798041330347,"scans":214,"statuses":{"not_matched":198,"node_unavailable":11,"MatchTime…

## 4. 异常与失败
- [12-23 22:59:24] 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := false，与首页「暂停防护」按钮语义一致）
- [12-23 23:18:30] 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := true，与首页「暂停防护」按钮语义一致）
- [12-23 23:45:07] ⚠️ 无障碍服务已断开（切换自动化模式）
- [12-23 23:45:14] ⚠️ 无障碍服务已断开（切换自动化模式）
- [12-23 23:45:14] ⚠️ 无障碍服务已断开（切换自动化模式）
- [12-23 23:45:18] ⚠️ 无障碍服务已断开（切换自动化模式）
- [12-23 23:45:18] ⚠️ 无障碍服务已断开（切换自动化模式）
- [12-23 23:45:20] ⚠️ 无障碍服务已断开（切换自动化模式）
- [12-23 23:45:20] ⚠️ 无障碍服务已断开（切换自动化模式）
- 上次崩溃堆栈: 无

## 5. 统计摘要
- 详细窗口(120 条内): 执行动作 1 · 动作失败 0 · 匹配未命中汇总 15 · 记录共 98 条
- 失败原因链: 规则未参与评估 14 · 点击后广告疑似仍在 0 · 引擎闸门拦截 20
- 跳过结果链: 已确认广告消失 1 · 结果未确认 0（eventId 关联动作行）
- 匹配性能窗口(最近样本): 事件→动作 105/105(n=1) · 事件→首扫 46/839(n=64) · 动作API耗时 104/104(n=1)（p50/p95, ms）
- 检出通道窗口: 命中 n=1〔verify 1〕｜地板补偿派发 1302 次
- 应用触发榜: 葫芦侠(com.huluxia.gametools) 1 次（动作执行口径，非确认跳过）

## 6. 日志说明
- 采集范围: 详细引擎日志表(上限 1200 条,本次取最近 120 条) + 触发记录表(上限 500 条,本次取 30 条) + 崩溃存档(≤20 份,非删除式读取)
- 统计口径: 「进程本次启动」计数为本次进程生命周期累计;「窗口」指本次上传所取日志条数范围;能耗口径与 7.15.14 一致(系数估算,非实测)
- 失败诊断链: 规则未参与评估(停用/不兼容/版本门槛/页面不适用) · 规则未命中(含首个未命中样本) · 动作失败(细分节点不可见/拒绝点击/手势缺失) · 点击后广告疑似仍在(代理信号) · 引擎闸门拦截
- 跳过结果状态机(v8.1.1): 动作成功后 8s 观察窗内——同规则不再命中或页面切换 → splash_dismissed；无后续证据 → result_unknown；同规则再次命中 → action_no_effect 链。同一 eventId 贯穿动作行与结果行
- 性能口径: p50/p95 为最近 64 个样本的分布，事件→动作为「事件到达→动作完成」粗口径（含排队），扫描→命中为单轮扫描内首个命中耗时
- 口径说明(v8.1.8): 「执行动作/触发/累计触发」= 动作执行成功，不等于广告确认消失；只有「已确认广告消失」才是确认口径（动作行与结果行经 eventId 关联）
- 脱敏说明: 手机号/身份证/邮箱/IPv4 在提交前后双层脱敏;屏幕内容不会上传;订阅与规则数据仅含包名/类名/选择器文本
