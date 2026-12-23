<!-- skip-ad-record:{"schema":2,"type":"engine-log","device":"917eacdc","model":"meizu MEIZU 21","android":"16","sdk":36,"ver":"2.1.47","code":97900,"ch":"72小时自动","at":"2026-12-23T06:59:12Z"} -->

## 0. 批次历史（本设备上传事务日志，最近 3 次）
| 时间 | 版本 | 动作 | 确认消失 | 未命中 | 失败 |
|---|---|---|---|---|---|
| 2026-12-23 14:59 | v2.1.47 | 0 | 0 | 23 | 0 |
| 2026-12-20 14:09 | v2.1.45 | 1 | 0 | 16 | 0 |
| 2026-12-17 09:15 | v2.1.44 | 0 | 0 | 6 | 0 |

## 1. 基本环境
- 应用: 开屏卫士 v2.1.47 (97900) · 通道 gkd
- 设备: meizu MEIZU 21 (meizu21), Android 16 (SDK 36)
- 上传设备号: 917eacdc（安装内稳定随机标识，用于日志归并关联，非硬件标识）
- 引擎状态: 无障碍服务运行中
- 上传时前台应用: 
- 进程本次启动: 无障碍事件 78749 · 规则扫描 30432 · 拦截总数(累计) 11
- 上传通道: 72小时自动
- 能耗估算: 39235 µWh（事件 78749×0.22 + 扫描 30432×0.72，系数估算非实测）

## 2. 最新触发记录（最多 30 条）
- [12-22 04:32:48] 淘宝(com.taobao.taobao) · 订阅#667 · 组[开屏广告] · 规则0 · 结果未记录(旧版数据)
- [12-20 22:31:55] 小米运动健康(com.mi.health) · 订阅#667 · 组[开屏广告-全局] · 规则0 · 结果未记录(旧版数据)
- [12-20 22:31:50] 小米运动健康(com.mi.health) · 订阅#667 · 组[开屏广告-全局] · 规则0 · 结果未记录(旧版数据)
- [12-20 21:48:15] 哔哩哔哩(tv.danmaku.bili) · 订阅#667 · 组[开屏广告] · 规则0 · 结果未记录(旧版数据)
- [12-20 12:18:57] 中国电信(com.ct.client) · 订阅#667 · 组[开屏广告] · 规则0 · 结果未记录(旧版数据)
- [12-19 18:46:16] 微信(com.tencent.mm) · 订阅#667 · 组[功能类-[保存]图片帖子] · 规则0 · 结果未记录(旧版数据)
- [12-19 12:14:14] 中国移动(com.greenpoint.android.mc10086.activity) · 订阅#667 · 组[开屏广告] · 规则1 · 结果未记录(旧版数据)
- [12-19 06:17:33] 抖音(com.ss.android.ugc.aweme) · 订阅#667 · 组[开屏广告] · 规则0 · 结果未记录(旧版数据)
- [12-17 22:16:15] 哔哩哔哩(tv.danmaku.bili) · 订阅#667 · 组[开屏广告] · 规则0 · 结果未记录(旧版数据)
- [12-17 21:17:56] Alook浏览器(alook.browser) · 订阅#667 · 组[开屏广告-全局] · 规则0 · 结果未记录(旧版数据)
- [12-17 14:43:20] android(com.kugou.android) · 订阅#667 · 组[开屏广告] · 规则0 · 结果未记录(旧版数据)

## 3. 详细执行记录（引擎日志最近 120 条，时间正序；表内保留最近 1200 条）
- [12-23 07:10:00]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 07:11:01]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 07:12:02]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 07:13:03]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 07:14:03]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 07:14:53]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme）：956 轮评估未命中（节流汇总：24 窗口同款 · 自 1797980679284） · 组[订阅667·开屏广告] · not_matched×950 · node_unavailable×6 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.main.MainActivity","windowStartMs":1797980679284,"scans":956,"statuses":{"not_matched":950,"node_unavailable":6},"groups…
- [12-23 07:15:04]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 07:16:04]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 07:17:04]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 07:18:05]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 07:19:05]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 07:20:05]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 07:21:06]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 07:22:10]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 07:25:56]ℹ️ 🧱 规则未参与评估（com.luna.music）：已停用组[更新提示/全屏广告-VIP弹窗/功能类-全自动看广告领VIP 等10组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["更新提示","全屏广告-VIP弹窗","功能类-全自动看广告领VIP","功能类-看广告自动[静音]","评价提示-评分弹窗","局部广告-悬浮窗广告","其他-关闭[更多直播]推荐","功能类-全自动看广告领VIP_单日","局部…
- [12-23 07:25:56]ℹ️ ❓ 规则未命中（com.luna.music）：330 轮评估未命中（节流汇总：4 窗口同款 · 自 1797978367774） · 组[订阅667·开屏广告] · not_matched×319 · query_child_unavailable×11 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.luna.biz.main.main.MainActivity","windowStartMs":1797978367774,"scans":330,"statuses":{"not_matched":319,"query_child_unavailable":11},"group…
- [12-23 07:25:59]ℹ️ 🧭 应用暂无规则（com.meizu.assistant）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-23 07:26:04]ℹ️ ❓ 规则未命中（com.luna.music）：94 轮评估未命中（节流汇总：1 窗口同款 · 自 1797981956348） · 组[订阅667·开屏广告] · not_matched×80 · query_child_unavailable×12 · node_unavailable×2 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.luna.biz.main.main.MainActivity","windowStartMs":1797981956348,"scans":94,"statuses":{"not_matched":80,"query_child_unavailable":12,"node_una…
- [12-23 07:26:04]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-23 07:26:13]ℹ️ 🧭 应用暂无规则（com.meizu.net.pedometer）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-23 07:35:15]ℹ️ 🧱 规则未参与评估（com.ss.android.ugc.aweme）：已停用组[局部广告/更新提示-关闭更新弹窗/功能类-自动[查看原图] 等30组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["局部广告","更新提示-关闭更新弹窗","功能类-自动[查看原图]","权限提示-通知权限","功能类-自动勾选原图","其他-休息提醒","全屏广告-小组件弹窗","全屏广告","权限提示-录音权限","权限提示-通讯录权限","…
- [12-23 07:35:15]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme）：589 轮评估未命中（节流汇总：23 窗口同款 · 自 1797981293019） · 组[订阅667·开屏广告] · not_matched×572 · node_unavailable×16 · MatchTimeout×1 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.main.MainActivity","windowStartMs":1797981293019,"scans":589,"statuses":{"not_matched":572,"node_unavailable":16,"MatchT…
- [12-23 07:35:23]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme）：89 轮评估未命中（节流汇总：1 窗口同款 · 自 1797982515146） · 组[订阅667·开屏广告] · not_matched×89 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.main.MainActivity","windowStartMs":1797982515146,"scans":89,"statuses":{"not_matched":89},"groups":["订阅667·开屏广告"],"sampl…
- [12-23 07:35:25]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 07:36:17]ℹ️ 🧭 应用暂无规则（com.meizu.voiceassistant）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-23 07:36:27]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 07:37:33]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 07:38:38]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 07:39:48]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 07:40:49]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 07:41:49]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 07:42:50]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 07:43:51]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 07:44:52]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 07:45:52]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 07:46:40]ℹ️ 🧭 应用暂无规则（com.meizu.voiceassistant）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-23 07:46:47]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme）：786 轮评估未命中（节流汇总：24 窗口同款 · 自 1797982523751） · 组[订阅667·开屏广告] · not_matched×782 · node_unavailable×4 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.main.MainActivity","windowStartMs":1797982523751,"scans":786,"statuses":{"not_matched":782,"node_unavailable":4},"groups…
- [12-23 07:46:52]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 07:47:53]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 07:48:06]ℹ️ 🧱 规则未参与评估（com.ss.android.ugc.aweme）：已停用组[局部广告/更新提示-关闭更新弹窗/功能类-自动[查看原图] 等30组] · 当前页面(SearchResultActivity)不适用规则 1 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["局部广告","更新提示-关闭更新弹窗","功能类-自动[查看原图]","权限提示-通知权限","功能类-自动勾选原图","其他-休息提醒","全屏广告-小组件弹窗","全屏广告","权限提示-录音权限","权限提示-通讯录权限","…
- [12-23 07:48:54]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 07:49:54]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 07:50:55]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 07:51:56]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 07:52:56]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 07:54:07]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 07:55:25]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 07:56:25]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 07:57:07]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme）：832 轮评估未命中（节流汇总：28 窗口同款 · 自 1797983207651） · 组[订阅667·开屏广告] · not_matched×822 · node_unavailable×10 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.main.MainActivity","windowStartMs":1797983207651,"scans":832,"statuses":{"not_matched":822,"node_unavailable":10},"group…
- [12-23 07:57:33]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 07:57:58]ℹ️ 🧭 应用暂无规则（com.meizu.voiceassistant）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-23 07:58:42]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 07:59:46]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 08:00:55]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 08:01:26]ℹ️ 🧱 规则未参与评估（com.ss.android.ugc.aweme）：已停用组[局部广告/更新提示-关闭更新弹窗/功能类-自动[查看原图] 等30组] · 当前页面(SearchResultActivity)不适用规则 1 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["局部广告","更新提示-关闭更新弹窗","功能类-自动[查看原图]","权限提示-通知权限","功能类-自动勾选原图","其他-休息提醒","全屏广告-小组件弹窗","全屏广告","权限提示-录音权限","权限提示-通讯录权限","…
- [12-23 08:02:09]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 08:03:09]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 08:04:18]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 08:05:18]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 08:06:25]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 08:06:56]ℹ️ 🧱 规则未参与评估（com.luna.music）：已停用组[更新提示/全屏广告-VIP弹窗/功能类-全自动看广告领VIP 等10组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["更新提示","全屏广告-VIP弹窗","功能类-全自动看广告领VIP","功能类-看广告自动[静音]","评价提示-评分弹窗","局部广告-悬浮窗广告","其他-关闭[更多直播]推荐","功能类-全自动看广告领VIP_单日","局部…
- [12-23 08:06:56]ℹ️ 🧭 应用暂无规则（com.meizu.assistant）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-23 08:06:59]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-23 08:10:12]ℹ️ 🧭 应用暂无规则（com.meizu.net.pedometer）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-23 08:18:30]ℹ️ 🧭 应用暂无规则（com.meizu.assistant）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-23 08:20:13]ℹ️ 🧭 应用暂无规则（com.meizu.net.pedometer）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-23 08:21:16]ℹ️ 🧱 规则未参与评估（com.luna.music）：已停用组[更新提示/全屏广告-VIP弹窗/功能类-全自动看广告领VIP 等10组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["更新提示","全屏广告-VIP弹窗","功能类-全自动看广告领VIP","功能类-看广告自动[静音]","评价提示-评分弹窗","局部广告-悬浮窗广告","其他-关闭[更多直播]推荐","功能类-全自动看广告领VIP_单日","局部…
- [12-23 08:21:16]ℹ️ ❓ 规则未命中（com.luna.music）：109 轮评估未命中（节流汇总：3 窗口同款 · 自 1797981964691） · 组[订阅667·开屏广告] · not_matched×100 · query_child_unavailable×9 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.luna.biz.main.main.MainActivity","windowStartMs":1797981964691,"scans":109,"statuses":{"not_matched":100,"query_child_unavailable":9},"groups…
- [12-23 08:21:19]ℹ️ 🧱 规则未参与评估（com.ss.android.ugc.aweme）：已停用组[局部广告/更新提示-关闭更新弹窗/功能类-自动[查看原图] 等30组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["局部广告","更新提示-关闭更新弹窗","功能类-自动[查看原图]","权限提示-通知权限","功能类-自动勾选原图","其他-休息提醒","全屏广告-小组件弹窗","全屏广告","权限提示-录音权限","权限提示-通讯录权限","…
- [12-23 08:21:27]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme）：1215 轮评估未命中（节流汇总：31 窗口同款 · 自 1797983827198） · 组[订阅667·开屏广告] · not_matched×1202 · node_unavailable×13 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.detail.ultra.ui.UltraDetailActivity","windowStartMs":1797983827198,"scans":1215,"statuses":{"not_matched":1202,"node_una…
- [12-23 08:21:29]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 08:22:30]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 08:23:18]ℹ️ 🧭 应用暂无规则（com.meizu.voiceassistant）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-23 08:23:30]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 08:24:26]ℹ️ 🧱 规则未参与评估（com.follow.clash）：已停用组[功能类-节点自动测延迟] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-节点自动测延迟"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-23 08:24:26]ℹ️ ❓ 规则未命中（com.follow.clash）：40 轮评估未命中（节流汇总：1 窗口同款 · 自 1797931367883） · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×40 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.follow.clash.MainActivity","windowStartMs":1797931367883,"scans":40,"statuses":{"not_matched":40},"groups":["订阅667·开屏广告-全局","订阅667·更新提示-全局","…
- [12-23 08:24:31]ℹ️ 🧭 应用暂无规则（com.openai.chatgpt）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-23 08:24:31]ℹ️ 🧱 规则未参与评估（com.openai.chatgpt）：已停用组[通知提示-充值Plus提示/功能类-ban话题提前阻断屏蔽/局部广告 等7组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["通知提示-充值Plus提示","功能类-ban话题提前阻断屏蔽","局部广告","通知提示-聊天记忆容量警告","功能类-自动打开联网查询","功能类-上传/发送错误自动重试","功能类-自动保存图片"],"versionFilte…
- [12-23 08:28:35]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 08:31:07]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 08:34:11]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-23 08:34:12]ℹ️ 🧭 应用暂无规则（com.meizu.assistant）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-23 08:35:07]ℹ️ 🧭 应用暂无规则（com.meizu.net.pedometer）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-23 08:44:31]ℹ️ 🧭 应用暂无规则（com.openai.chatgpt）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-23 08:44:31]ℹ️ 🧭 应用暂无规则（com.meizu.assistant）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-23 08:44:31]ℹ️ 🧱 规则未参与评估（com.openai.chatgpt）：已停用组[通知提示-充值Plus提示/功能类-ban话题提前阻断屏蔽/局部广告 等7组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["通知提示-充值Plus提示","功能类-ban话题提前阻断屏蔽","局部广告","通知提示-聊天记忆容量警告","功能类-自动打开联网查询","功能类-上传/发送错误自动重试","功能类-自动保存图片"],"versionFilte…
- [12-23 08:44:34]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-23 08:45:17]ℹ️ 🧱 规则未参与评估（com.tencent.mm）：已停用组[分段广告-朋友圈广告/功能类-微信设备快捷登录/功能类-自动授权登录 等45组] · 当前页面(LauncherUI)不适用规则 17 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-朋友圈广告","功能类-微信设备快捷登录","功能类-自动授权登录","功能类-微信读书网页版扫码登录自动授权","功能类-自动领取红包","功能类-自动[关闭]已抢完的红包","功能类-自动[选中]发送原图","功能类-…
- [12-23 08:45:35]ℹ️ 🧭 应用暂无规则（org.telegram.plus）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-23 08:45:36]ℹ️ 🧱 规则未参与评估（org.telegram.plus）：已停用组[功能类-更多-保存到相册/功能类-更多-只保存单个媒体/权限提示-通讯录权限 等4组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-更多-保存到相册","功能类-更多-只保存单个媒体","权限提示-通讯录权限","权限提示-安装未知应用"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-23 08:45:36]ℹ️ 🧭 应用暂无规则（com.android.vending）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-23 08:45:36]ℹ️ 🧱 规则未参与评估（com.android.vending）：已停用组[功能类-Play保护机制弹窗/全屏广告-弹窗广告/功能类-不开启生物识别支付 等8组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-Play保护机制弹窗","全屏广告-弹窗广告","功能类-不开启生物识别支付","通知提示-隐私政策更新","评价提示-应用评分","更新提示-某应用有更新","更新提示-继续前往Google Play","功能类-[仍要安…
- [12-23 08:48:08]ℹ️ 🧱 规则未参与评估（com.ss.android.ugc.aweme）：已停用组[局部广告/更新提示-关闭更新弹窗/功能类-自动[查看原图] 等30组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["局部广告","更新提示-关闭更新弹窗","功能类-自动[查看原图]","权限提示-通知权限","功能类-自动勾选原图","其他-休息提醒","全屏广告-小组件弹窗","全屏广告","权限提示-录音权限","权限提示-通讯录权限","…
- [12-23 08:48:21]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 08:49:06]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme）：397 轮评估未命中（节流汇总：12 窗口同款 · 自 1797985287907） · 组[订阅667·开屏广告] · not_matched×395 · node_unavailable×2 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.main.MainActivity","windowStartMs":1797985287907,"scans":397,"statuses":{"not_matched":395,"node_unavailable":2},"groups…
- [12-23 08:49:22]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 08:51:02]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-23 08:51:04]ℹ️ 🧭 应用暂无规则（com.meizu.connectivitysettings）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-23 08:52:21]ℹ️ 🧱 规则未参与评估（com.follow.clash）：已停用组[功能类-节点自动测延迟] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-节点自动测延迟"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-23 08:52:21]ℹ️ ❓ 规则未命中（com.follow.clash）：80 轮评估未命中（节流汇总：1 窗口同款 · 自 1797985466496） · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×66 · node_unavailable×14 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.follow.clash.MainActivity","windowStartMs":1797985466496,"scans":80,"statuses":{"not_matched":66,"node_unavailable":14},"groups":["订阅667·开屏广告…
- [12-23 08:52:33]ℹ️ 🧱 规则未参与评估（tv.danmaku.bili）：已停用组[局部广告-评论区顶部公告横幅/分段广告-动态推荐卡片广告/功能类-自动[展开]视频简介 等35组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["局部广告-评论区顶部公告横幅","分段广告-动态推荐卡片广告","功能类-自动[展开]视频简介","功能类-自动[关闭]弹幕","更新提示","局部广告-视频页广告","局部广告-直播间悬浮窗广告","权限提示-通知权限","分段广…
- [12-23 08:52:33]ℹ️ ❓ 规则未命中（tv.danmaku.bili）：273 轮评估未命中（节流汇总：9 窗口同款 · 自 1797858940816） · 组[订阅667·开屏广告 / 订阅667·青少年模式-全局] · not_matched×159 · MatchTimeout×100 · query_root_unavailable×4 · node_unavailable×10 · 样本[规则0] ——上传 {"activityId":"com.bilibili.bililive.room.ui.roomv3.LiveRoomActivityV3","windowStartMs":1797858940816,"scans":273,"statuses":{"not_matched":159,"MatchTimeout":1…
- [12-23 08:52:41]ℹ️ ❓ 规则未命中（tv.danmaku.bili）：92 轮评估未命中（节流汇总：1 窗口同款 · 自 1797987153381） · 组[订阅667·开屏广告 / 订阅667·青少年模式-全局] · query_root_unavailable×1 · not_matched×90 · node_unavailable×1 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"tv.danmaku.bili.MainActivityV2","windowStartMs":1797987153381,"scans":92,"statuses":{"query_root_unavailable":1,"not_matched":90,"node_unavailabl…
- [12-23 08:54:31]ℹ️ 🧭 应用暂无规则（com.meizu.assistant）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-23 10:51:26]ℹ️ 🧭 应用暂无规则（com.meizu.assistant）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-23 11:51:35]ℹ️ 🧭 应用暂无规则（com.meizu.assistant）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-23 12:49:03]ℹ️ 🧭 应用暂无规则（com.meizu.assistant）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-23 13:40:17]ℹ️ 🧭 应用暂无规则（com.meizu.voiceassistant）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-23 13:51:17]ℹ️ 🧭 应用暂无规则（com.meizu.voiceassistant）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-23 13:51:41]ℹ️ 🧭 应用暂无规则（com.meizu.assistant）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-23 14:52:15]ℹ️ 🧭 应用暂无规则（com.meizu.assistant）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-23 14:59:12]ℹ️ ❓ 规则未命中（com.follow.clash）：85 轮评估未命中（节流汇总：1 窗口同款 · 自 1797987141614） · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×75 · node_unavailable×10 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.follow.clash.MainActivity","windowStartMs":1797987141614,"scans":85,"statuses":{"not_matched":75,"node_unavailable":10},"groups":["订阅667·开屏广告…
- [12-23 14:59:12]ℹ️ ❓ 规则未命中（tv.danmaku.bili）：195 轮评估未命中（节流汇总：8 窗口同款 · 自 1797987161445） · 组[订阅667·青少年模式-全局 / 订阅667·开屏广告] · not_matched×125 · node_unavailable×16 · MatchTimeout×51 · query_root_unavailable×3 · 样本[规则0] ——上传日 {"activityId":"tv.danmaku.bili.ui.offline.DownloadedPageActivity","windowStartMs":1797987161445,"scans":195,"statuses":{"not_matched":125,"node_unavailable":16,…
- [12-23 14:59:12]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme）：97 轮评估未命中（节流汇总：5 窗口同款 · 自 1797986946208） · 组[订阅667·开屏广告] · not_matched×90 · node_unavailable×7 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.detail.ui.DetailActivity","windowStartMs":1797986946208,"scans":97,"statuses":{"not_matched":90,"node_unavailable":7},"g…
- [12-23 14:59:12]ℹ️ ❓ 规则未命中（com.tencent.mm）：161 轮评估未命中（节流汇总：2 窗口同款 · 自 1797933640713） · 组[本地·分段广告-朋友圈广告] · not_matched×67 · PrerequisitePending×92 · query_child_unavailable×2 · 样本[①点击[广告]] ——上传日志可帮我们补规则 {"activityId":"com.tencent.mm.plugin.sns.ui.improve.ImproveSnsTimelineUI","windowStartMs":1797933640713,"scans":161,"statuses":{"not_matched":67,"PrerequisitePe…
- [12-23 14:59:12]ℹ️ ❓ 规则未命中（com.mi.health）：113 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·青少年模式-全局] · not_matched×111 · query_child_unavailable×2 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.xiaomi.wearable.yrn.views.WearableRNActivity","windowStartMs":1797777212830,"scans":113,"statuses":{"not_matched":111,"query_child_unavailabl…
- [12-23 14:59:12]ℹ️ ❓ 规则未命中（com.luna.music）：18 轮评估未命中（节流汇总：1 窗口同款 · 自 1797985276975） · 组[订阅667·开屏广告] · not_matched×18 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.luna.biz.main.main.MainActivity","windowStartMs":1797985276975,"scans":18,"statuses":{"not_matched":18},"groups":["订阅667·开屏广告"],"sampleRule":…
- [12-23 14:59:12]ℹ️ ❓ 规则未命中（com.eg.android.AlipayGphone）：1 轮评估未命中（节流汇总：1 窗口同款 · 自 1797857634437） · 组[本地·开屏广告] · not_matched×1 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.alipay.mobile.nebulax.xriver.activity.XRiverActivity","windowStartMs":1797857634437,"scans":1,"statuses":{"not_matched":1},"groups":["本地·开屏广告…
- [12-23 14:59:12]ℹ️ ❓ 规则未命中（com.taobao.taobao）：111 轮评估未命中（节流汇总：7 窗口同款 · 自 1797891899214） · 组[订阅667·开屏广告] · not_matched×106 · node_unavailable×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.etao.feimagesearch.capture.CaptureActivity","windowStartMs":1797891899214,"scans":111,"statuses":{"not_matched":106,"node_unavailable":5},"gr…
- [12-23 14:59:12]ℹ️ ❓ 规则未命中（alook.browser）：154 轮评估未命中（节流汇总：2 窗口同款 · 自 1797901028636） · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×131 · node_unavailable×10 · MatchTimeout×5 · query_child_unavailable× {"activityId":"alook.browser.BrowserActivity","windowStartMs":1797901028636,"scans":154,"statuses":{"not_matched":131,"node_unavailable":10,"MatchTimeout":5,"qu…

## 4. 异常与失败
（窗口内无警告/错误级记录）
- 上次崩溃堆栈: 无

## 5. 统计摘要
- 详细窗口(120 条内): 执行动作 0 · 动作失败 0 · 匹配未命中汇总 23 · 记录共 120 条
- 失败原因链: 规则未参与评估 21 · 点击后广告疑似仍在 0 · 引擎闸门拦截 50
- 匹配性能窗口(最近样本): 事件→动作 26/26(n=3) · 事件→首扫 1917/4565(n=64) · 动作API耗时 16/16(n=3)（p50/p95, ms）
- 检出通道窗口: 命中 n=3〔root 2 · event 1〕｜地板补偿派发 25228 次
- 应用触发榜: 小米运动健康(com.mi.health) 2 次（动作执行口径，非确认跳过）
- 应用触发榜: 哔哩哔哩(tv.danmaku.bili) 2 次（动作执行口径，非确认跳过）
- 应用触发榜: 淘宝(com.taobao.taobao) 1 次（动作执行口径，非确认跳过）
- 应用触发榜: 中国电信(com.ct.client) 1 次（动作执行口径，非确认跳过）
- 应用触发榜: 微信(com.tencent.mm) 1 次（动作执行口径，非确认跳过）

## 6. 日志说明
- 采集范围: 详细引擎日志表(上限 1200 条,本次取最近 120 条) + 触发记录表(上限 500 条,本次取 30 条) + 崩溃存档(≤20 份,非删除式读取)
- 统计口径: 「进程本次启动」计数为本次进程生命周期累计;「窗口」指本次上传所取日志条数范围;能耗口径与 7.15.14 一致(系数估算,非实测)
- 失败诊断链: 规则未参与评估(停用/不兼容/版本门槛/页面不适用) · 规则未命中(含首个未命中样本) · 动作失败(细分节点不可见/拒绝点击/手势缺失) · 点击后广告疑似仍在(代理信