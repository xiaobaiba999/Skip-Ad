<!-- skip-ad-record:{"schema":2,"type":"engine-log","device":"d4fb8aff","model":"Redmi 23113RKC6C","android":"16","sdk":36,"ver":"2.1.19","code":91400,"ch":"72小时自动","at":"2026-12-07T13:52:17Z"} -->

## 0. 批次历史（本设备上传事务日志，最近 1 次）
| 时间 | 版本 | 动作 | 确认消失 | 未命中 | 失败 |
|---|---|---|---|---|---|
| 2026-12-07 21:52 | v2.1.19 | 4 | 3 | 17 | 0 |

## 1. 基本环境
- 应用: 开屏卫士 v2.1.19 (91400) · 通道 gkd
- 设备: Redmi 23113RKC6C (vermeer), Android 16 (SDK 36)
- 上传设备号: d4fb8aff（安装内稳定随机标识，用于日志归并关联，非硬件标识）
- 引擎状态: 无障碍服务运行中
- 上传时前台应用: 
- 进程本次启动: 无障碍事件 2914 · 规则扫描 451 · 拦截总数(累计) 4
- 上传通道: 72小时自动
- 能耗估算: 965 µWh（事件 2914×0.22 + 扫描 451×0.72，系数估算非实测）

## 2. 最新触发记录（最多 30 条）
- [12-07 21:44:33] ⚡ 执行动作（最右 · 开屏广告 · 规则）：clickNode · 成功 {"kind":"action_performed","message":"⚡ 执行动作（最右 · 开屏广告 · 规则）：clickNode · 成功","actionType":"clickNode","result":true,"durationMs":265,"subsId":667,"subsVersion":… · 🔁点击后广告疑似仍在
- [12-07 20:07:06] ⚡ 执行动作（最右 · 开屏广告 · 规则）：clickNode · 成功 {"kind":"action_performed","message":"⚡ 执行动作（最右 · 开屏广告 · 规则）：clickNode · 成功","actionType":"clickNode","result":true,"durationMs":37,"subsId":667,"subsVersion":6… · ✅已确认广告消失
- [12-07 20:07:02] ⚡ 执行动作（最右 · 开屏广告 · 规则）：clickNode · 成功 {"kind":"action_performed","message":"⚡ 执行动作（最右 · 开屏广告 · 规则）：clickNode · 成功","actionType":"clickNode","result":true,"durationMs":94,"subsId":667,"subsVersion":6… · 🔁点击后广告疑似仍在
- [12-07 19:58:59] ⚡ 执行动作（最右 · 开屏广告 · 规则）：clickNode · 成功 {"kind":"action_performed","message":"⚡ 执行动作（最右 · 开屏广告 · 规则）：clickNode · 成功","actionType":"clickNode","result":true,"durationMs":78,"subsId":667,"subsVersion":6… · 🔁点击后广告疑似仍在

## 3. 详细执行记录（引擎日志最近 120 条，时间正序；表内保留最近 1200 条）
- [12-07 19:55:40]ℹ️ 🧱 规则未参与评估（tv.danmaku.bili）：已停用组[局部广告-评论区顶部公告横幅/分段广告-动态推荐卡片广告/功能类-自动[展开]视频简介 等34组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["局部广告-评论区顶部公告横幅","分段广告-动态推荐卡片广告","功能类-自动[展开]视频简介","功能类-自动[关闭]弹幕","更新提示","局部广告-视频页广告","局部广告-直播间悬浮窗广告","权限提示-通知权限","分段广…
- [12-07 19:55:43]ℹ️ 🧭 应用暂无规则（com.miui.securitycenter）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-07 19:56:02]ℹ️ 🧱 规则未参与评估（com.miui.securitycenter）：已停用组[功能类-USB安装应用,自动点击[继续安装]/功能类-禁止获取定位/功能类-使用返回退出时直接点击[退出] 等10组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-USB安装应用,自动点击[继续安装]","功能类-禁止获取定位","功能类-使用返回退出时直接点击[退出]","功能类-电量已低于20%","功能类-高敏感权限自动确定","功能类-应用信息页-自启动提示","功能类-自动允…
- [12-07 19:56:35]ℹ️ ⚙️ 订阅自动同步 → 关
- [12-07 19:56:38]ℹ️ ⚙️ 订阅自动同步 → 关
- [12-07 19:56:41]ℹ️ ⚙️ 后台隐藏 → 开
- [12-07 19:58:51]ℹ️ ❓ 规则未命中（tv.danmaku.bili）：87 轮评估未命中 · 组[订阅667·开屏广告 / 订阅667·青少年模式-全局] · query_root_unavailable×1 · not_matched×86 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"tv.danmaku.bili.MainActivityV2","windowStartMs":1796644540369,"scans":87,"statuses":{"query_root_unavailable":1,"not_matched":86},"groups":["订阅66…
- [12-07 19:58:56]ℹ️ ❓ 规则未命中（cn.xiaochuankeji.tieba）：4 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×2 · query_child_unavailable×2 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"cn.xiaochuankeji.tieba.ui.home.page.PageMainActivity","windowStartMs":1796644536620,"scans":4,"statuses":{"not_matched":2,"query_child_unavailabl…
- [12-07 19:58:59]ℹ️ ⚡ 执行动作（最右 · 开屏广告 · 规则）：clickNode · 成功 {"kind":"action_performed","message":"⚡ 执行动作（最右 · 开屏广告 · 规则）：clickNode · 成功","actionType":"clickNode","result":true,"durationMs":78,"subsId":667,"subsVersion":6…
- [12-07 19:58:59]⚠️ 🔁 点击后广告疑似仍在（cn.xiaochuankeji.tieba · 开屏广告 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E1-3pkun ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-07 19:59:07]ℹ️ 🧱 规则未参与评估（com.ss.android.ugc.aweme）：已停用组[局部广告/更新提示-关闭更新弹窗/功能类-自动[查看原图] 等30组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["局部广告","更新提示-关闭更新弹窗","功能类-自动[查看原图]","权限提示-通知权限","功能类-自动勾选原图","其他-休息提醒","全屏广告-小组件弹窗","全屏广告","权限提示-录音权限","权限提示-通讯录权限","…
- [12-07 19:59:07]ℹ️ ✅ 跳过结果确认（cn.xiaochuankeji.tieba · 开屏广告 · 规则）：页面切换 · 8211ms 内取得证据 · E1-3pkun {"eventId":"E1-3pkun","appId":"cn.xiaochuankeji.tieba","activityId":"cn.xiaochuankeji.tieba.ui.base.SplashActivity","groupName":"开屏广告","ruleName":"","evidence":…
- [12-07 19:59:26]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-07 20:00:26]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-07 20:01:26]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-07 20:02:34]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-07 20:02:44]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme）：46 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×46 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.main.MainActivity","windowStartMs":1796644747144,"scans":46,"statuses":{"not_matched":46},"groups":["订阅667·开屏广告"],"sampl…
- [12-07 20:02:52]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme）：66 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×65 · node_unavailable×1 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.main.MainActivity","windowStartMs":1796644964358,"scans":66,"statuses":{"not_matched":65,"node_unavailable":1},"groups":…
- [12-07 20:03:34]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-07 20:04:34]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-07 20:05:41]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-07 20:05:55]ℹ️ 🧭 应用暂无规则（com.miui.securitycenter）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-07 20:06:43]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-07 20:06:46]ℹ️ 🧭 应用暂无规则（com.miui.personalassistant）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-07 20:06:46]ℹ️ 🧭 应用暂无规则（com.android.quicksearchbox）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-07 20:06:48]ℹ️ 🧱 规则未参与评估（com.tencent.mobileqq）：已停用组[局部广告/分段广告/功能类-设备登录授权 等21组] · 当前页面(ChatActivity)不适用规则 2 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["局部广告","分段广告","功能类-设备登录授权","功能类-自动[勾选]同意协议","功能类-自动[勾选]原图","功能类-自动点击查看原图","更新提示","更新提示-消息页面-顶部","局部广告-聊天页面广告","局部广告-可…
- [12-07 20:06:58]ℹ️ 🧱 规则未参与评估（cn.xiaochuankeji.tieba）：已停用组[更新提示/分段广告-评论区卡片广告/权限提示-通知权限] · 当前页面(SplashActivity)不适用规则 1 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["更新提示","分段广告-评论区卡片广告","权限提示-通知权限"],"versionFilteredRules":0,"activityFilteredRules":1}
- [12-07 20:06:59]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-07 20:07:01]ℹ️ 🧭 应用暂无规则（miui.systemui.plugin）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-07 20:07:02]ℹ️ ⚡ 执行动作（最右 · 开屏广告 · 规则）：clickNode · 成功 {"kind":"action_performed","message":"⚡ 执行动作（最右 · 开屏广告 · 规则）：clickNode · 成功","actionType":"clickNode","result":true,"durationMs":94,"subsId":667,"subsVersion":6…
- [12-07 20:07:03]⚠️ 🔁 点击后广告疑似仍在（cn.xiaochuankeji.tieba · 开屏广告 · 规则）：成功点击后 1s 内规则仍持续命中评估 3 轮 · E2-3zxqz ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-07 20:07:03]ℹ️ 🧱 规则未参与评估（com.miui.securitycenter）：已停用组[功能类-USB安装应用,自动点击[继续安装]/功能类-禁止获取定位/功能类-使用返回退出时直接点击[退出] 等10组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-USB安装应用,自动点击[继续安装]","功能类-禁止获取定位","功能类-使用返回退出时直接点击[退出]","功能类-电量已低于20%","功能类-高敏感权限自动确定","功能类-应用信息页-自启动提示","功能类-自动允…
- [12-07 20:07:06]ℹ️ ⚡ 执行动作（最右 · 开屏广告 · 规则）：clickNode · 成功 {"kind":"action_performed","message":"⚡ 执行动作（最右 · 开屏广告 · 规则）：clickNode · 成功","actionType":"clickNode","result":true,"durationMs":37,"subsId":667,"subsVersion":6…
- [12-07 20:07:14]ℹ️ ✅ 跳过结果确认（cn.xiaochuankeji.tieba · 开屏广告 · 规则）：页面切换 · 8037ms 内取得证据 · E3-400qp {"eventId":"E3-400qp","appId":"cn.xiaochuankeji.tieba","activityId":"cn.xiaochuankeji.tieba.ui.base.SplashActivity","groupName":"开屏广告","ruleName":"","evidence":…
- [12-07 20:07:15]ℹ️ ⏸️ 扫描未执行（rules_not_alive · cn.xiaochuankeji.tieba）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-07 20:07:21]ℹ️ ❓ 规则未命中（com.tencent.mobileqq）：42 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×41 · node_unavailable×1 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.tencent.mobileqq.activity.SplashActivity","windowStartMs":1796645211730,"scans":42,"statuses":{"not_matched":41,"node_unavailable":1},"groups…
- [12-07 20:07:32]ℹ️ ❓ 规则未命中（cn.xiaochuankeji.tieba）：104 轮评估未命中 · 组[订阅667·开屏广告 / 订阅667·青少年模式-全局] · not_matched×103 · query_child_unavailable×1 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"cn.xiaochuankeji.tieba.ui.member.rewrite.UserProfileMomentActivity","windowStartMs":1796645244765,"scans":104,"statuses":{"not_matched":103,"quer…
- [12-07 20:08:16]ℹ️ ⏸️ 扫描未执行（rules_not_alive · cn.xiaochuankeji.tieba）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-07 20:08:56]ℹ️ ❓ 规则未命中（cn.xiaochuankeji.tieba）：14 轮评估未命中 · 组[订阅667·青少年模式-全局 / 订阅667·开屏广告] · not_matched×9 · node_unavailable×1 · MatchTimeout×4 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"cn.xiaochuankeji.tieba.ui.my.account.PrivacySettingActivity","windowStartMs":1796645252776,"scans":14,"statuses":{"not_matched":9,"node_unavailab…
- [12-07 20:09:04]ℹ️ ❓ 规则未命中（cn.xiaochuankeji.tieba）：99 轮评估未命中 · 组[订阅667·开屏广告 / 订阅667·青少年模式-全局] · not_matched×91 · query_child_unavailable×2 · node_unavailable×6 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"cn.xiaochuankeji.tieba.ui.home.page.second_page.friends.FriendsVisitorsActivity","windowStartMs":1796645336478,"scans":99,"statuses":{"not_matche…
- [12-07 20:09:19]ℹ️ ⏸️ 扫描未执行（rules_not_alive · cn.xiaochuankeji.tieba）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-07 20:10:01]ℹ️ ❓ 规则未命中（com.tencent.mobileqq）：17 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×16 · node_unavailable×1 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.tencent.mobileqq.activity.QPublicFragmentActivity","windowStartMs":1796645241037,"scans":17,"statuses":{"not_matched":16,"node_unavailable":1…
- [12-07 20:10:04]ℹ️ 🧱 规则未参与评估（com.tencent.mm）：已停用组[分段广告-朋友圈广告/功能类-微信设备快捷登录/功能类-自动授权登录 等45组] · 当前页面(LauncherUI)不适用规则 2 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-朋友圈广告","功能类-微信设备快捷登录","功能类-自动授权登录","功能类-微信读书网页版扫码登录自动授权","功能类-自动领取红包","功能类-自动[关闭]已抢完的红包","功能类-自动[选中]发送原图","功能类-…
- [12-07 20:10:08]ℹ️ 🧱 规则未参与评估（com.ss.android.ugc.aweme）：已停用组[局部广告/更新提示-关闭更新弹窗/功能类-自动[查看原图] 等30组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["局部广告","更新提示-关闭更新弹窗","功能类-自动[查看原图]","权限提示-通知权限","功能类-自动勾选原图","其他-休息提醒","全屏广告-小组件弹窗","全屏广告","权限提示-录音权限","权限提示-通讯录权限","…
- [12-07 20:10:08]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme）：8 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×8 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.live.LivePlayActivity","windowStartMs":1796644972381,"scans":8,"statuses":{"not_matched":8},"groups":["订阅667·开屏广告"],"sam…
- [12-07 20:10:19]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-07 20:11:36]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-07 20:12:28]ℹ️ 🧭 应用暂无规则（com.tencent.wetype）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-07 20:12:40]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-07 20:13:48]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-07 20:15:00]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-07 20:15:24]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme）：197 轮评估未命中（节流汇总：3 窗口同款 · 自 1796645408785） · 组[订阅667·开屏广告] · not_matched×197 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.live.LivePlayActivity","windowStartMs":1796645408785,"scans":197,"statuses":{"not_matched":197},"groups":["订阅667·开屏广告"],…
- [12-07 20:16:01]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-07 20:17:01]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-07 20:19:14]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-07 20:20:14]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-07 20:20:48]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-07 20:20:48]ℹ️ 🧭 应用暂无规则（com.miui.securitycenter）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-07 20:20:48]ℹ️ 🧱 规则未参与评估（com.ss.android.ugc.aweme）：已停用组[局部广告/更新提示-关闭更新弹窗/功能类-自动[查看原图] 等30组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["局部广告","更新提示-关闭更新弹窗","功能类-自动[查看原图]","权限提示-通知权限","功能类-自动勾选原图","其他-休息提醒","全屏广告-小组件弹窗","全屏广告","权限提示-录音权限","权限提示-通讯录权限","…
- [12-07 20:21:14]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-07 20:21:59]ℹ️ 🧭 应用暂无规则（miui.systemui.plugin）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-07 20:21:59]ℹ️ 🧭 应用暂无规则（com.miui.misound）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-07 20:22:22]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-07 21:22:17]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-07 21:22:20]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-07 21:22:41]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-07 21:22:41]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-07 21:22:47]ℹ️ 🧭 应用暂无规则（com.miui.securitycenter）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-07 21:22:47]ℹ️ 🧱 规则未参与评估（com.miui.securitycenter）：已停用组[功能类-USB安装应用,自动点击[继续安装]/功能类-禁止获取定位/功能类-使用返回退出时直接点击[退出] 等10组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-USB安装应用,自动点击[继续安装]","功能类-禁止获取定位","功能类-使用返回退出时直接点击[退出]","功能类-电量已低于20%","功能类-高敏感权限自动确定","功能类-应用信息页-自启动提示","功能类-自动允…
- [12-07 21:23:27]ℹ️ 🧭 应用暂无规则（com.android.browser）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-07 21:23:29]ℹ️ 🧭 应用暂无规则（com.android.quicksearchbox）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-07 21:23:29]ℹ️ 🧭 应用暂无规则（com.miui.personalassistant）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-07 21:23:32]ℹ️ 🧱 规则未参与评估（cn.xiaochuankeji.tieba）：已停用组[更新提示/分段广告-评论区卡片广告/权限提示-通知权限] · 当前页面(PageMainActivity)不适用规则 1 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["更新提示","分段广告-评论区卡片广告","权限提示-通知权限"],"versionFilteredRules":0,"activityFilteredRules":1}
- [12-07 21:23:36]ℹ️ 🧱 规则未参与评估（com.ss.android.ugc.aweme）：已停用组[局部广告/更新提示-关闭更新弹窗/功能类-自动[查看原图] 等30组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["局部广告","更新提示-关闭更新弹窗","功能类-自动[查看原图]","权限提示-通知权限","功能类-自动勾选原图","其他-休息提醒","全屏广告-小组件弹窗","全屏广告","权限提示-录音权限","权限提示-通讯录权限","…
- [12-07 21:23:45]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme）：96 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×96 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.live.LivePlayActivity","windowStartMs":1796649816913,"scans":96,"statuses":{"not_matched":96},"groups":["订阅667·开屏广告"],"s…
- [12-07 21:23:51]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-07 21:24:50]ℹ️ 🧱 规则未参与评估（com.tencent.mm）：已停用组[分段广告-朋友圈广告/功能类-微信设备快捷登录/功能类-自动授权登录 等45组] · 当前页面(LauncherUI)不适用规则 2 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-朋友圈广告","功能类-微信设备快捷登录","功能类-自动授权登录","功能类-微信读书网页版扫码登录自动授权","功能类-自动领取红包","功能类-自动[关闭]已抢完的红包","功能类-自动[选中]发送原图","功能类-…
- [12-07 21:24:52]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme）：8 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×8 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.live.LivePlayActivity","windowStartMs":1796649825186,"scans":8,"statuses":{"not_matched":8},"groups":["订阅667·开屏广告"],"sam…
- [12-07 21:25:00]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme）：51 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×51 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.live.LivePlayActivity","windowStartMs":1796649892519,"scans":51,"statuses":{"not_matched":51},"groups":["订阅667·开屏广告"],"s…
- [12-07 21:25:07]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-07 21:26:15]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-07 21:27:27]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-07 21:28:31]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-07 21:29:32]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-07 21:30:34]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-07 21:31:35]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-07 21:32:44]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-07 21:33:57]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-07 21:34:57]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-07 21:36:01]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-07 21:37:02]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-07 21:38:00]ℹ️ 🧱 规则未参与评估（com.ss.android.ugc.aweme）：已停用组[局部广告/更新提示-关闭更新弹窗/功能类-自动[查看原图] 等30组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["局部广告","更新提示-关闭更新弹窗","功能类-自动[查看原图]","权限提示-通知权限","功能类-自动勾选原图","其他-休息提醒","全屏广告-小组件弹窗","全屏广告","权限提示-录音权限","权限提示-通讯录权限","…
- [12-07 21:38:06]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-07 21:39:06]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-07 21:40:07]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-07 21:41:11]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-07 21:42:11]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-07 21:43:11]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-07 21:44:17]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-07 21:44:28]ℹ️ 🧭 应用暂无规则（com.miui.securitycenter）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-07 21:44:28]ℹ️ 🧭 应用暂无规则（com.miui.personalassistant）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-07 21:44:31]ℹ️ 🧱 规则未参与评估（cn.xiaochuankeji.tieba）：已停用组[更新提示/分段广告-评论区卡片广告/权限提示-通知权限] · 当前页面(SplashActivity)不适用规则 1 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["更新提示","分段广告-评论区卡片广告","权限提示-通知权限"],"versionFilteredRules":0,"activityFilteredRules":1}
- [12-07 21:44:31]ℹ️ ❓ 规则未命中（cn.xiaochuankeji.tieba）：12 轮评估未命中 · 组[订阅667·开屏广告 / 订阅667·青少年模式-全局] · not_matched×10 · query_child_unavailable×2 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"cn.xiaochuankeji.tieba.ui.home.page.PageMainActivity","windowStartMs":1796649812106,"scans":12,"statuses":{"not_matched":10,"query_child_unavaila…
- [12-07 21:44:33]ℹ️ ⚡ 执行动作（最右 · 开屏广告 · 规则）：clickNode · 成功 {"kind":"action_performed","message":"⚡ 执行动作（最右 · 开屏广告 · 规则）：clickNode · 成功","actionType":"clickNode","result":true,"durationMs":265,"subsId":667,"subsVersion":…
- [12-07 21:44:33]⚠️ 🔁 点击后广告疑似仍在（cn.xiaochuankeji.tieba · 开屏广告 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E1-7hcdz ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-07 21:44:41]ℹ️ ✅ 跳过结果确认（cn.xiaochuankeji.tieba · 开屏广告 · 规则）：页面切换 · 8250ms 内取得证据 · E1-7hcdz {"eventId":"E1-7hcdz","appId":"cn.xiaochuankeji.tieba","activityId":"cn.xiaochuankeji.tieba.ui.base.SplashActivity","groupName":"开屏广告","ruleName":"","evidence":…
- [12-07 21:44:42]ℹ️ ⏸️ 扫描未执行（rules_not_alive · cn.xiaochuankeji.tieba）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-07 21:44:44]ℹ️ 🧭 应用暂无规则（com.android.quicksearchbox）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-07 21:44:53]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme）：172 轮评估未命中（节流汇总：4 窗口同款 · 自 1796649900735） · 组[订阅667·开屏广告] · not_matched×169 · node_unavailable×3 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.live.LivePlayActivity","windowStartMs":1796649900735,"scans":172,"statuses":{"not_matched":169,"node_unavailable":3},"gr…
- [12-07 21:45:20]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-07 21:46:28]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-07 21:47:28]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-07 21:48:33]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-07 21:48:59]ℹ️ 🧱 规则未参与评估（com.ss.android.ugc.aweme）：已停用组[局部广告/更新提示-关闭更新弹窗/功能类-自动[查看原图] 等30组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["局部广告","更新提示-关闭更新弹窗","功能类-自动[查看原图]","权限提示-通知权限","功能类-自动勾选原图","其他-休息提醒","全屏广告-小组件弹窗","全屏广告","权限提示-录音权限","权限提示-通讯录权限","…
- [12-07 21:49:45]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-07 21:50:47]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-07 21:51:16]ℹ️ 🧱 规则未参与评估（com.tencent.mm）：已停用组[分段广告-朋友圈广告/功能类-微信设备快捷登录/功能类-自动授权登录 等45组] · 当前页面(VideoActivity)不适用规则 2 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-朋友圈广告","功能类-微信设备快捷登录","功能类-自动授权登录","功能类-微信读书网页版扫码登录自动授权","功能类-自动领取红包","功能类-自动[关闭]已抢完的红包","功能类-自动[选中]发送原图","功能类-…
- [12-07 21:51:24]ℹ️ 🧭 应用暂无规则（com.tencent.wetype）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-07 21:51:49]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-07 21:52:17]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme）：70 轮评估未命中（节流汇总：3 窗口同款 · 自 1796651093622） · 组[订阅667·开屏广告] · not_matched×70 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.live.LivePlayActivity","windowStartMs":1796651093622,"scans":70,"statuses":{"not_matched":70},"groups":["订阅667·开屏广告"],"s…

## 4. 异常与失败
- [12-07 19:58:59] 🔁 点击后广告疑似仍在（cn.xiaochuankeji.tieba · 开屏广告 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E1-3pkun ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-07 20:07:03] 🔁 点击后广告疑似仍在（cn.xiaochuankeji.tieba · 开屏广告 · 规则）：成功点击后 1s 内规则仍持续命中评估 3 轮 · E2-3zxqz ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-07 21:44:33] 🔁 点击后广告疑似仍在（cn.xiaochuankeji.tieba · 开屏广告 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E1-7hcdz ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- 上次崩溃堆栈: 无

## 5. 统计摘要
- 详细窗口(120 条内): 执行动作 4 · 动作失败 0 · 匹配未命中汇总 17 · 记录共 120 条
- 失败原因链: 规则未参与评估 21 · 点击后广告疑似仍在 3 · 引擎闸门拦截 50
- 跳过结果链: 已确认广告消失 3 · 结果未确认 0（eventId 关联动作行）
- 匹配性能窗口(最近样本): 事件→动作 12/12(n=1) · 动作API耗时 265/265(n=1)（p50/p95, ms）
- 应用触发榜: 最右(cn.xiaochuankeji.tieba) 4 次（动作执行口径，非确认跳过）

## 6. 日志说明
- 采集范围: 详细引擎日志表(上限 1200 条,本次取最近 120 条) + 触发记录表(上限 500 条,本次取 30 条) + 崩溃存档(≤20 份,非删除式读取)
- 统计口径: 「进程本次启动」计数为本次进程生命周期累计;「窗口」指本次上传所取日志条数范围;能耗口径与 7.15.14 一致(系数估算,非实测)
- 失败诊断链: 规则未参与评估(停用/不兼容/版本门槛/页面不适用) · 规则未命中(含首个未命中样本) · 动作失败(细分节点不可见/拒绝点击/手势缺失) · 点击后广告疑似仍在(代理信号) · 引擎闸门拦截
- 跳过结果状态机(v8.1.1): 动作成功后 8s 观察窗内——同规则不再命中或页面切换 → splash_dismissed；无后续证据 → result_unknown；同规则再次命中 → action_no_effect 链。同一 eventId 贯穿动作行与结果行
- 性能口径: p50/p95 为最近 64 个样本的分布，事件→动作为「事件到达→动作完成」粗口径（含排队），扫描→命中为单轮扫描内首个命中耗时
- 口径说明(v8.1.8): 「执行动作/触发/累计触发」= 动作执行成功，不等于广告确认消失；只有「已确认广告消失」才是确认口径（动作行与结果行经 eventId 关联）
- 脱敏说明: 手机号/身份证/邮箱/IPv4 在提交前后双层脱敏;屏幕内容不会上传;订阅与规则数据仅含包名/类名/选择器文本
