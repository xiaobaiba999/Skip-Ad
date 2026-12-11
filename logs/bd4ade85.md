<!-- skip-ad-record:{"schema":2,"type":"engine-log","device":"bd4ade85","model":"OnePlus PHB110","android":"16","sdk":36,"ver":"2.1.32","code":96300,"ch":"72小时自动","at":"2026-12-11T03:54:20Z"} -->

## 0. 批次历史（本设备上传事务日志，最近 1 次）
| 时间 | 版本 | 动作 | 确认消失 | 未命中 | 失败 |
|---|---|---|---|---|---|
| 2026-12-11 11:54 | v2.1.32 | 2 | 2 | 14 | 0 |

## 1. 基本环境
- 应用: 开屏卫士 v2.1.32 (96300) · 通道 gkd
- 设备: OnePlus PHB110 (OP591BL1), Android 16 (SDK 36)
- 上传设备号: bd4ade85（安装内稳定随机标识，用于日志归并关联，非硬件标识）
- 引擎状态: 无障碍服务运行中
- 上传时前台应用: 
- 进程本次启动: 无障碍事件 826 · 规则扫描 247 · 拦截总数(累计) 2
- 上传通道: 72小时自动
- 能耗估算: 358 µWh（事件 826×0.22 + 扫描 247×0.72，系数估算非实测）

## 2. 最新触发记录（最多 30 条）
- [12-11 11:14:09] ⚡ 执行动作（掌上公交 · 开屏广告-全局 · 规则）：clickCenter · 成功 {"kind":"action_performed","message":"⚡ 执行动作（掌上公交 · 开屏广告-全局 · 规则）：clickCenter · 成功","actionType":"clickCenter","result":true,"durationMs":113,"subsId":667,"subs… · ✅已确认广告消失
- [12-11 11:00:04] ⚡ 执行动作（日历 · 开屏广告-全局 · 规则）：clickNode · 成功 {"kind":"action_performed","message":"⚡ 执行动作（日历 · 开屏广告-全局 · 规则）：clickNode · 成功","actionType":"clickNode","result":true,"durationMs":15,"subsId":667,"subsVersion… · ✅已确认广告消失

## 3. 详细执行记录（引擎日志最近 120 条，时间正序；表内保留最近 1200 条）
- [12-11 10:57:35]ℹ️ 🧩 内嵌订阅已启用：id667的GKD订阅🚀（id=667 · 1014 款应用）
- [12-11 10:57:35]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-11 10:57:35]ℹ️ 📦 厂商预装应用补充规则已合入本地订阅（批次 v6）：新增 9 款：com.hihonor.cloudmusic、com.hihonor.youku.video、com.hihonor.health、cn.longniu.pages、com.chuange.youjia、com.yxl.medicinemanager、com.zhaopin.social、com.douban.frodo、com
- [12-11 10:57:35]ℹ️ 🛡️ 豆瓣开屏误触治理（#2237）：上游订阅坐标点击组已默认停用，官方安全规则（文本/控件面，无坐标）已合入本地订阅——需要坐标兜底可在订阅页按应用重开
- [12-11 10:57:35]ℹ️ 🛡️ 微信朋友圈误触治理（#2302）：上游订阅朋友圈规则组已默认停用（头像启发式坐标 + 任意页返回键 = 误触源），官方精准版已合入本地订阅（默认关：文字/结构点击 + 隐藏广告标记坐标限 3 次 + 返回键只救广告落地页）——需要朋友圈广告跳过的请在订阅页开启官方组
- [12-11 10:57:36]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-11 10:58:50]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-11 10:58:50]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-11 10:58:52]ℹ️ 🧭 应用暂无规则（com.oplus.battery）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-11 11:00:04]ℹ️ ⚡ 执行动作（日历 · 开屏广告-全局 · 规则）：clickNode · 成功 {"kind":"action_performed","message":"⚡ 执行动作（日历 · 开屏广告-全局 · 规则）：clickNode · 成功","actionType":"clickNode","result":true,"durationMs":15,"subsId":667,"subsVersion…
- [12-11 11:00:12]ℹ️ ✅ 跳过结果确认（com.yueshi.calendartools · 开屏广告-全局 · 规则）：目标消失+页面切换 · 8234ms 内取得证据 · E1-fnm6 {"eventId":"E1-fnm6","appId":"com.yueshi.calendartools","activityId":"com.yueshi.calendartools.SplashActivity","groupName":"开屏广告-全局","ruleName":"","evidence":"目…
- [12-11 11:00:25]ℹ️ 🧱 规则未参与评估（com.tencent.mm）：已停用组[分段广告-朋友圈广告/分段广告-朋友圈广告/功能类-微信设备快捷登录 等46组] · 当前页面(ImproveSnsTimelineUI)不适用规则 2 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-朋友圈广告","分段广告-朋友圈广告","功能类-微信设备快捷登录","功能类-自动授权登录","功能类-微信读书网页版扫码登录自动授权","功能类-自动领取红包","功能类-自动[关闭]已抢完的红包","功能类-自动[选…
- [12-11 11:00:28]ℹ️ 🧱 规则未参与评估（com.heytap.market）：已停用组[更新提示/局部广告-右下角广告悬浮卡片] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["更新提示","局部广告-右下角广告悬浮卡片"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-11 11:00:36]ℹ️ ❓ 规则未命中（com.heytap.market）：56 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×55 · node_unavailable×1 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.heytap.market.activity.MainActivity","windowStartMs":1796958028414,"scans":56,"statuses":{"not_matched":55,"node_unavailable":1},"groups":["订…
- [12-11 11:00:41]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.heytap.market）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-11 11:01:14]ℹ️ 🧭 应用暂无规则（com.android.documentsui）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-11 11:01:14]ℹ️ 🧱 规则未参与评估（com.android.documentsui）：已停用组[功能类-允许第三方应用访问文件夹/功能类-使用此文件夹/功能类-自动选择排序方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-允许第三方应用访问文件夹","功能类-使用此文件夹","功能类-自动选择排序方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-11 11:01:19]ℹ️ 🧭 应用暂无规则（com.oplus.appdetail）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-11 11:01:19]ℹ️ 🧱 规则未参与评估（com.oplus.appdetail）：已停用组[功能类-自动安装应用/功能类-安装中高风险应用] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动安装应用","功能类-安装中高风险应用"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-11 11:01:48]ℹ️ 🧭 应用暂无规则（com.android.permissioncontroller）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-11 11:01:48]ℹ️ 🧱 规则未参与评估（com.android.permissioncontroller）：已停用组[权限提示-定位权限/权限提示-vivo-指定媒体内容] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["权限提示-定位权限","权限提示-vivo-指定媒体内容"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-11 11:01:54]ℹ️ ❓ 规则未命中（com.coloros.calendar）：154 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×153 · query_child_unavailable×1 · 样本[规则0] ——上传日志可帮我们补规则 {"windowStartMs":1796958106934,"scans":154,"statuses":{"not_matched":153,"query_child_unavailable":1},"groups":["订阅667·开屏广告-全局","订阅667·更新提示-全局","订阅667·青少年模式-全局"…
- [12-11 11:02:05]ℹ️ ❓ 规则未命中（com.heytap.market）：6 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×6 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.heytap.market.appmanage.core.uninstall.ui.StorageCleanUninstallAppsActivity","windowStartMs":1796958036674,"scans":6,"statuses":{"not_matched…
- [12-11 11:02:14]ℹ️ 🧭 应用暂无规则（com.coloros.phonemanager）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-11 11:02:14]ℹ️ 🧱 规则未参与评估（com.coloros.phonemanager）：已停用组[更新提示/局部广告-卡片广告/其他-风险应用提示] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["更新提示","局部广告-卡片广告","其他-风险应用提示"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-11 11:02:24]ℹ️ ❓ 规则未命中（com.heytap.market）：42 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×41 · node_unavailable×1 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.heytap.market.activity.MainActivity","windowStartMs":1796958125356,"scans":42,"statuses":{"not_matched":41,"node_unavailable":1},"groups":["订…
- [12-11 11:03:45]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.heytap.market）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-11 11:05:10]ℹ️ 🧱 规则未参与评估（android）：已停用组[功能类-app无响应-关闭/功能类-VIVO-继续使用VPN] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-app无响应-关闭","功能类-VIVO-继续使用VPN"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-11 11:05:49]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.heytap.market）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-11 11:06:01]ℹ️ 🧭 应用暂无规则（com.coloros.calculator）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-11 11:06:08]ℹ️ ❓ 规则未命中（com.coloros.calendar）：93 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×78 · node_unavailable×10 · MatchTimeout×5 · 样本[规则1] ——上传日志可帮我们补规则 {"activityId":"com.android.calendar.AllInOneActivity","windowStartMs":1796958114953,"scans":93,"statuses":{"not_matched":78,"node_unavailable":10,"MatchTimeout"…
- [12-11 11:06:26]ℹ️ ❓ 规则未命中（com.coloros.calendar）：198 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×198 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.android.calendar.AllInOneActivity","windowStartMs":1796958368174,"scans":198,"statuses":{"not_matched":198},"groups":["订阅667·开屏广告-全局","订阅667·…
- [12-11 11:06:58]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.heytap.market）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-11 11:13:27]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-11 11:13:27]ℹ️ 🧱 规则未参与评估（com.heytap.market）：已停用组[更新提示/局部广告-右下角广告悬浮卡片] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["更新提示","局部广告-右下角广告悬浮卡片"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-11 11:13:36]ℹ️ ❓ 规则未命中（com.heytap.market）：381 轮评估未命中（节流汇总：13 窗口同款 · 自 1796958144520） · 组[订阅667·开屏广告] · not_matched×377 · node_unavailable×3 · MatchTimeout×1 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.heytap.market.trash.clean.core.ui.TrashCleanActivity","windowStartMs":1796958144520,"scans":381,"statuses":{"not_matched":377,"node_unavailab…
- [12-11 11:13:36]ℹ️ 🧭 应用暂无规则（com.coloros.phonemanager）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-11 11:13:36]ℹ️ 🧱 规则未参与评估（com.coloros.phonemanager）：已停用组[更新提示/局部广告-卡片广告/其他-风险应用提示] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["更新提示","局部广告-卡片广告","其他-风险应用提示"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-11 11:13:58]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-11 11:13:58]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-11 11:13:59]ℹ️ 🧱 规则未参与评估（com.tencent.mm）：已停用组[分段广告-朋友圈广告/分段广告-朋友圈广告/功能类-微信设备快捷登录 等46组] · 当前页面(LauncherUI)不适用规则 2 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-朋友圈广告","分段广告-朋友圈广告","功能类-微信设备快捷登录","功能类-自动授权登录","功能类-微信读书网页版扫码登录自动授权","功能类-自动领取红包","功能类-自动[关闭]已抢完的红包","功能类-自动[选…
- [12-11 11:14:04]ℹ️ 🧱 规则未参与评估（com.mygolbs.mybus）：已停用组[分段广告-卡片广告/全屏广告-弹窗广告/局部广告-顶栏小广告 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-卡片广告","全屏广告-弹窗广告","局部广告-顶栏小广告","权限提示-通知权限","功能类-签到成功弹窗"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-11 11:14:09]ℹ️ ⚡ 执行动作（掌上公交 · 开屏广告-全局 · 规则）：clickCenter · 成功 {"kind":"action_performed","message":"⚡ 执行动作（掌上公交 · 开屏广告-全局 · 规则）：clickCenter · 成功","actionType":"clickCenter","result":true,"durationMs":113,"subsId":667,"subs…
- [12-11 11:14:16]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.mygolbs.mybus）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-11 11:14:30]ℹ️ 🧱 规则未参与评估（com.ss.android.ugc.aweme）：已停用组[局部广告/更新提示-关闭更新弹窗/功能类-自动[查看原图] 等30组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["局部广告","更新提示-关闭更新弹窗","功能类-自动[查看原图]","权限提示-通知权限","功能类-自动勾选原图","其他-休息提醒","全屏广告-小组件弹窗","全屏广告","权限提示-录音权限","权限提示-通讯录权限","…
- [12-11 11:14:30]ℹ️ ✅ 跳过结果确认（com.mygolbs.mybus · 开屏广告-全局 · 规则）：目标消失+页面切换 · 21354ms 内取得证据 · E1-xrnd {"eventId":"E1-xrnd","appId":"com.mygolbs.mybus","activityId":"com.mygolbs.mybus.LoginActivity","groupName":"开屏广告-全局","ruleName":"","evidence":"目标消失+页面切换","succ…
- [12-11 11:14:39]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme）：70 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×70 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.main.MainActivity","windowStartMs":1796958870947,"scans":70,"statuses":{"not_matched":70},"groups":["订阅667·开屏广告"],"sampl…
- [12-11 11:14:41]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-11 11:15:49]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-11 11:16:03]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-11 11:27:18]ℹ️ 🧱 规则未参与评估（com.tencent.mm）：已停用组[分段广告-朋友圈广告/分段广告-朋友圈广告/功能类-微信设备快捷登录 等46组] · 当前页面(ImproveSnsTimelineUI)不适用规则 2 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-朋友圈广告","分段广告-朋友圈广告","功能类-微信设备快捷登录","功能类-自动授权登录","功能类-微信读书网页版扫码登录自动授权","功能类-自动领取红包","功能类-自动[关闭]已抢完的红包","功能类-自动[选…
- [12-11 11:27:33]ℹ️ 🧱 规则未参与评估（com.ss.android.ugc.aweme）：已停用组[局部广告/更新提示-关闭更新弹窗/功能类-自动[查看原图] 等30组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["局部广告","更新提示-关闭更新弹窗","功能类-自动[查看原图]","权限提示-通知权限","功能类-自动勾选原图","其他-休息提醒","全屏广告-小组件弹窗","全屏广告","权限提示-录音权限","权限提示-通讯录权限","…
- [12-11 11:27:34]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme）：8 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×8 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.main.MainActivity","windowStartMs":1796958879286,"scans":8,"statuses":{"not_matched":8},"groups":["订阅667·开屏广告"],"sampleR…
- [12-11 11:27:42]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme）：81 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×81 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.main.MainActivity","windowStartMs":1796959654066,"scans":81,"statuses":{"not_matched":81},"groups":["订阅667·开屏广告"],"sampl…
- [12-11 11:27:48]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-11 11:28:52]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-11 11:29:17]ℹ️ 🧭 应用暂无规则（com.oplus.games）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-11 11:29:24]ℹ️ 🧭 应用暂无规则（com.heytap.htms）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-11 11:29:28]ℹ️ ❓ 规则未命中（com.guandan.nearme.gamecenter）：108 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×93 · node_unavailable×15 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.bianfeng.addpermission.ui.AddPermissionActivity","windowStartMs":1796959758534,"scans":108,"statuses":{"not_matched":93,"node_unavailable":15…
- [12-11 11:29:36]ℹ️ ❓ 规则未命中（com.guandan.nearme.gamecenter）：130 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×100 · node_unavailable×30 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"org.cocos2dx.javascript.AppActivity","windowStartMs":1796959768053,"scans":130,"statuses":{"not_matched":100,"node_unavailable":30},"groups":["订阅…
- [12-11 11:54:20]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme）：8 轮评估未命中（节流汇总：1 窗口同款 · 自 1796959662208） · 组[订阅667·开屏广告] · not_matched×8 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.bullet.ui.BulletContainerActivity","windowStartMs":1796959662208,"scans":8,"statuses":{"not_matched":8},"groups":["订阅667…
- [12-11 11:54:20]ℹ️ ❓ 规则未命中（com.guandan.nearme.gamecenter）：25 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×15 · node_unavailable×5 · MatchTimeout×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"org.cocos2dx.javascript.AppActivity","windowStartMs":1796959776545,"scans":25,"statuses":{"not_matched":15,"node_unavailable":5,"MatchTimeout":5}…

## 4. 异常与失败
（窗口内无警告/错误级记录）
- 上次崩溃堆栈: 无

## 5. 统计摘要
- 详细窗口(120 条内): 执行动作 2 · 动作失败 0 · 匹配未命中汇总 14 · 记录共 62 条
- 失败原因链: 规则未参与评估 18 · 点击后广告疑似仍在 0 · 引擎闸门拦截 9
- 跳过结果链: 已确认广告消失 2 · 结果未确认 0（eventId 关联动作行）
- 匹配性能窗口(最近样本): 事件→动作 260/260(n=1) · 动作API耗时 113/113(n=1)（p50/p95, ms）
- 应用触发榜: 掌上公交(com.mygolbs.mybus) 1 次（动作执行口径，非确认跳过）
- 应用触发榜: calendartools(com.yueshi.calendartools) 1 次（动作执行口径，非确认跳过）

## 6. 日志说明
- 采集范围: 详细引擎日志表(上限 1200 条,本次取最近 120 条) + 触发记录表(上限 500 条,本次取 30 条) + 崩溃存档(≤20 份,非删除式读取)
- 统计口径: 「进程本次启动」计数为本次进程生命周期累计;「窗口」指本次上传所取日志条数范围;能耗口径与 7.15.14 一致(系数估算,非实测)
- 失败诊断链: 规则未参与评估(停用/不兼容/版本门槛/页面不适用) · 规则未命中(含首个未命中样本) · 动作失败(细分节点不可见/拒绝点击/手势缺失) · 点击后广告疑似仍在(代理信号) · 引擎闸门拦截
- 跳过结果状态机(v8.1.1): 动作成功后 8s 观察窗内——同规则不再命中或页面切换 → splash_dismissed；无后续证据 → result_unknown；同规则再次命中 → action_no_effect 链。同一 eventId 贯穿动作行与结果行
- 性能口径: p50/p95 为最近 64 个样本的分布，事件→动作为「事件到达→动作完成」粗口径（含排队），扫描→命中为单轮扫描内首个命中耗时
- 口径说明(v8.1.8): 「执行动作/触发/累计触发」= 动作执行成功，不等于广告确认消失；只有「已确认广告消失」才是确认口径（动作行与结果行经 eventId 关联）
- 脱敏说明: 手机号/身份证/邮箱/IPv4 在提交前后双层脱敏;屏幕内容不会上传;订阅与规则数据仅含包名/类名/选择器文本
