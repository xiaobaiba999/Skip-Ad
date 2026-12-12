<!-- skip-ad-record:{"schema":2,"type":"engine-log","device":"facc6e0c","model":"Redmi 23078RKD5C","android":"16","sdk":36,"ver":"2.1.17","code":91200,"ch":"72小时自动","at":"2026-12-12T01:25:31Z"} -->

## 0. 批次历史（本设备上传事务日志，最近 2 次）
| 时间 | 版本 | 动作 | 确认消失 | 未命中 | 失败 |
|---|---|---|---|---|---|
| 2026-12-12 09:25 | v2.1.17 | 2 | 1 | 19 | 0 |
| 2026-12-09 09:16 | v2.1.17 | 2 | 2 | 32 | 0 |

## 1. 基本环境
- 应用: 开屏卫士 v2.1.17 (91200) · 通道 gkd
- 设备: Redmi 23078RKD5C (corot), Android 16 (SDK 36)
- 上传设备号: facc6e0c（安装内稳定随机标识，用于日志归并关联，非硬件标识）
- 引擎状态: 无障碍服务运行中
- 上传时前台应用: 
- 进程本次启动: 无障碍事件 39537 · 规则扫描 3285 · 拦截总数(累计) 16
- 上传通道: 72小时自动
- 能耗估算: 11063 µWh（事件 39537×0.22 + 扫描 3285×0.72，系数估算非实测）

## 2. 最新触发记录（最多 30 条）
- [12-12 09:01:06] ⚡ 执行动作（JavDB · 开屏广告-全局 · 规则）：clickNode · 成功 {"kind":"action_performed","message":"⚡ 执行动作（JavDB · 开屏广告-全局 · 规则）：clickNode · 成功","actionType":"clickNode","result":true,"durationMs":5,"subsId":667,"subsVersi… · 🔁点击后广告疑似仍在
- [12-12 01:02:24] ⚡ 执行动作（systemAdSolution · 开屏广告-全局 · 规则）：clickNode · 成功 {"kind":"action_performed","message":"⚡ 执行动作（systemAdSolution · 开屏广告-全局 · 规则）：clickNode · 成功","actionType":"clickNode","result":true,"durationMs":23,"subsId":66… · ❔结果未确认
- [12-12 00:35:53] systemAdSolution(com.miui.systemAdSolution) · 订阅#667 · 组[开屏广告-全局] · 规则0 · 结果未记录(旧版数据)
- [12-11 22:44:27] JavDB(xxx.pornhub.fuck) · 订阅#667 · 组[开屏广告-全局] · 规则0 · 结果未记录(旧版数据)
- [12-11 18:53:18] JavDB(xxx.pornhub.fuck) · 订阅#667 · 组[开屏广告-全局] · 规则0 · 结果未记录(旧版数据)
- [12-11 18:53:16] JavDB(xxx.pornhub.fuck) · 订阅#667 · 组[开屏广告-全局] · 规则0 · 结果未记录(旧版数据)
- [12-11 18:50:49] systemAdSolution(com.miui.systemAdSolution) · 订阅#667 · 组[开屏广告-全局] · 规则0 · 结果未记录(旧版数据)
- [12-11 18:44:19] systemAdSolution(com.miui.systemAdSolution) · 订阅#667 · 组[开屏广告-全局] · 规则0 · 结果未记录(旧版数据)
- [12-10 22:28:42] 网易云音乐(com.netease.cloudmusic) · 订阅#667 · 组[开屏广告] · 规则0 · 结果未记录(旧版数据)
- [12-10 22:03:55] systemAdSolution(com.miui.systemAdSolution) · 订阅#667 · 组[开屏广告-全局] · 规则0 · 结果未记录(旧版数据)
- [12-10 19:40:57] systemAdSolution(com.miui.systemAdSolution) · 订阅#667 · 组[开屏广告-全局] · 规则0 · 结果未记录(旧版数据)
- [12-10 18:45:29] Insta ⚡(com.instathunder.android) · 订阅#667 · 组[开屏广告-全局] · 规则0 · 结果未记录(旧版数据)
- [12-10 18:45:24] Insta ⚡(com.instathunder.android) · 订阅#667 · 组[开屏广告-全局] · 规则0 · 结果未记录(旧版数据)
- [12-09 18:14:27] JavDB(xxx.pornhub.fuck) · 订阅#667 · 组[开屏广告-全局] · 规则0 · 结果未记录(旧版数据)
- [12-09 18:14:25] JavDB(xxx.pornhub.fuck) · 订阅#667 · 组[开屏广告-全局] · 规则0 · 结果未记录(旧版数据)
- [12-09 09:09:09] JavDB(xxx.pornhub.fuck) · 订阅#667 · 组[开屏广告-全局] · 规则0 · 结果未记录(旧版数据)
- [12-07 23:11:16] 大树记单词(com.remembershu.app) · 订阅#667 · 组[开屏广告-全局] · 规则0 · 结果未记录(旧版数据)

## 3. 详细执行记录（引擎日志最近 120 条，时间正序；表内保留最近 1200 条）
- [12-12 01:01:58]ℹ️ ❓ 规则未命中（com.ylmf.androidclient）：340 轮评估未命中（节流汇总：4 窗口同款 · 自 1797007028599） · 组[订阅667·开屏广告-全局 / 订阅667·青少年模式-全局] · not_matched×313 · node_unavailable×18 · query_child_unavailable×4 · MatchTimeout×5 · 样本[ {"activityId":"com.main.disk.file.uidisk.FileListActivity","windowStartMs":1797007028599,"scans":340,"statuses":{"not_matched":313,"node_unavailable":18,"query_…
- [12-12 01:02:21]ℹ️ 🧭 应用暂无规则（com.android.browser）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-12 01:02:22]ℹ️ 🧱 规则未参与评估（com.android.browser）：已停用组[局部广告-关闭[个性推荐开启提示]/分段广告-主页信息流广告/局部广告-搜索结果页底部必应推荐卡片 等4组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["局部广告-关闭[个性推荐开启提示]","分段广告-主页信息流广告","局部广告-搜索结果页底部必应推荐卡片","分段广告-小说阅读页面广告"],"versionFilteredRules":0,"activityFilteredRu…
- [12-12 01:02:24]ℹ️ ⚡ 执行动作（systemAdSolution · 开屏广告-全局 · 规则）：clickNode · 成功 {"kind":"action_performed","message":"⚡ 执行动作（systemAdSolution · 开屏广告-全局 · 规则）：clickNode · 成功","actionType":"clickNode","result":true,"durationMs":23,"subsId":66…
- [12-12 01:02:26]ℹ️ ❓ 规则未命中（com.aaab.aace）：166 轮评估未命中（节流汇总：4 窗口同款 · 自 1797007324327） · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×136 · node_unavailable×16 · MatchTimeout×14 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.pichillilorenzo.flutter_inappwebview_android.in_app_browser.InAppBrowserActivity","windowStartMs":1797007324327,"scans":166,"statuses":{"not_…
- [12-12 01:02:41]ℹ️ 🧱 规则未参与评估（com.ss.android.ugc.aweme）：已停用组[局部广告/更新提示-关闭更新弹窗/功能类-自动[查看原图] 等30组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["局部广告","更新提示-关闭更新弹窗","功能类-自动[查看原图]","权限提示-通知权限","功能类-自动勾选原图","其他-休息提醒","全屏广告-小组件弹窗","全屏广告","权限提示-录音权限","权限提示-通讯录权限","…
- [12-12 01:02:41]ℹ️ ❔ 跳过结果未确认（com.miui.systemAdSolution · 开屏广告-全局 · 规则）：观察窗内无后续评估证据（页面可能已切换但无规则活动）· E7-k4im {"eventId":"E7-k4im","appId":"com.miui.systemAdSolution","groupName":"开屏广告-全局","ruleName":"","evidence":"none","successAt":1797008544734,"settleAt":179700856186…
- [12-12 01:02:42]ℹ️ 🧭 应用暂无规则（miui.systemui.plugin）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-12 01:02:42]ℹ️ 🧭 应用暂无规则（com.miui.misound）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-12 01:02:50]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme）：125 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×125 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.main.MainActivity","windowStartMs":1797008561860,"scans":125,"statuses":{"not_matched":125},"groups":["订阅667·开屏广告"],"sam…
- [12-12 01:02:53]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 01:03:55]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 01:04:59]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 01:06:03]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 01:07:03]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 01:08:24]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 01:09:19]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-12 01:09:21]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme）：14 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×14 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.main.MainActivity","windowStartMs":1797008570383,"scans":14,"statuses":{"not_matched":14},"groups":["订阅667·开屏广告"],"sampl…
- [12-12 01:09:29]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme）：115 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×115 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.main.MainActivity","windowStartMs":1797008961864,"scans":115,"statuses":{"not_matched":115},"groups":["订阅667·开屏广告"],"sam…
- [12-12 01:09:31]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 01:10:32]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 01:11:33]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 01:12:33]ℹ️ 🧭 应用暂无规则（com.miui.securitycenter）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-12 01:12:56]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 01:14:05]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 01:15:08]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 01:16:09]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 01:17:09]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 01:18:10]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 01:19:10]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 01:20:10]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 01:21:10]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 01:22:11]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 01:23:11]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 01:24:11]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 01:25:11]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 01:26:12]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 01:27:12]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 01:28:12]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 01:29:12]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 01:30:13]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 01:31:15]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 01:32:15]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 01:33:16]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 01:34:22]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 01:35:22]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 01:36:23]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 01:37:23]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 01:38:23]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 01:39:23]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 01:40:24]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 01:41:08]ℹ️ 🧭 应用暂无规则（miui.systemui.plugin）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-12 01:41:08]ℹ️ 🧭 应用暂无规则（com.miui.misound）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-12 01:41:12]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-12 01:41:14]ℹ️ 🧭 应用暂无规则（com.miui.securitycenter）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-12 08:44:23]ℹ️ 🧭 应用暂无规则（com.miui.securitycenter）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-12 08:44:23]ℹ️ 🧭 应用暂无规则（miui.systemui.plugin）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-12 08:44:40]ℹ️ ❓ 规则未命中（com.aaab.aace）：175 轮评估未命中（节流汇总：2 窗口同款 · 自 1797008546683） · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · query_child_unavailable×8 · not_matched×159 · node_unavailable×8 · 样本[规则0] ——上传日志 {"activityId":"com.pichillilorenzo.flutter_inappwebview_android.in_app_browser.InAppBrowserActivity","windowStartMs":1797008546683,"scans":175,"statuses":{"quer…
- [12-12 08:44:44]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.aaab.aace）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 08:45:44]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.aaab.aace）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 08:46:17]ℹ️ 🧭 应用暂无规则（com.android.browser）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-12 08:46:17]ℹ️ 🧱 规则未参与评估（com.android.browser）：已停用组[局部广告-关闭[个性推荐开启提示]/分段广告-主页信息流广告/局部广告-搜索结果页底部必应推荐卡片 等4组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["局部广告-关闭[个性推荐开启提示]","分段广告-主页信息流广告","局部广告-搜索结果页底部必应推荐卡片","分段广告-小说阅读页面广告"],"versionFilteredRules":0,"activityFilteredRu…
- [12-12 08:46:20]ℹ️ 🧭 应用暂无规则（com.android.quicksearchbox）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-12 08:46:44]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.aaab.aace）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 08:46:54]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-12 08:46:56]ℹ️ 🧱 规则未参与评估（com.ylmf.androidclient）：已停用组[功能类-自动签到/更新提示] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动签到","更新提示"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-12 08:47:04]ℹ️ ❓ 规则未命中（com.ylmf.androidclient）：119 轮评估未命中（节流汇总：2 窗口同款 · 自 1797008518907） · 组[订阅667·开屏广告-全局 / 订阅667·青少年模式-全局] · not_matched×113 · query_child_unavailable×3 · node_unavailable×3 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.main.disk.file.transfer.activity.CloudDownloadActivity","windowStartMs":1797008518907,"scans":119,"statuses":{"not_matched":113,"query_child_…
- [12-12 08:47:06]ℹ️ 🧭 应用暂无规则（com.sohu.inputmethod.sogou.xiaomi）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-12 08:47:08]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ylmf.androidclient）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 08:47:19]ℹ️ 🧭 应用暂无规则（com.miui.personalassistant）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-12 08:47:51]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.aaab.aace）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 08:48:53]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.aaab.aace）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 08:49:53]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.aaab.aace）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 08:51:43]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.aaab.aace）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 08:52:45]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.aaab.aace）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 08:58:54]ℹ️ 🧱 规则未参与评估（com.ylmf.androidclient）：已停用组[功能类-自动签到/更新提示] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动签到","更新提示"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-12 08:59:01]ℹ️ 🧭 应用暂无规则（com.sohu.inputmethod.sogou.xiaomi）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-12 08:59:03]ℹ️ ❓ 规则未命中（com.ylmf.androidclient）：576 轮评估未命中（节流汇总：7 窗口同款 · 自 1797036424941） · 组[订阅667·开屏广告-全局 / 订阅667·青少年模式-全局] · not_matched×547 · node_unavailable×16 · MatchTimeout×8 · query_child_unavailable×5 · 样本[ {"activityId":"com.main.disk.file.lixian.DiskOfflineTaskAddActivity","windowStartMs":1797036424941,"scans":576,"statuses":{"not_matched":547,"node_unavailable":…
- [12-12 08:59:04]ℹ️ 🧭 应用暂无规则（com.miui.securitycenter）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-12 08:59:06]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ylmf.androidclient）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 09:01:03]ℹ️ ❓ 规则未命中（com.ylmf.androidclient）：38 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·青少年模式-全局] · node_unavailable×3 · not_matched×32 · MatchTimeout×3 ——上传日志可帮我们补规则 {"activityId":"com.main.disk.file.lixian.DiskOfflineTaskAddActivity","windowStartMs":1797037143260,"scans":38,"statuses":{"node_unavailable":3,"not_matched":32,…
- [12-12 09:01:05]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-12 09:01:06]ℹ️ 🧱 规则未参与评估（xxx.pornhub.fuck）：已停用组[通知提示-公告弹窗/更新提示] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["通知提示-公告弹窗","更新提示"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-12 09:01:06]ℹ️ ⚡ 执行动作（JavDB · 开屏广告-全局 · 规则）：clickNode · 成功 {"kind":"action_performed","message":"⚡ 执行动作（JavDB · 开屏广告-全局 · 规则）：clickNode · 成功","actionType":"clickNode","result":true,"durationMs":5,"subsId":667,"subsVersi…
- [12-12 09:01:06]⚠️ 🔁 点击后广告疑似仍在（xxx.pornhub.fuck · 开屏广告-全局 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E8-7o53t ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-12 09:01:14]ℹ️ ✅ 跳过结果确认（xxx.pornhub.fuck · 开屏广告-全局 · 规则）：目标消失(同页规则不再命中) · 8216ms 内取得证据 · E8-7o53t {"eventId":"E8-7o53t","appId":"xxx.pornhub.fuck","activityId":"xxx.pornhub.fuck.AppActivity","groupName":"开屏广告-全局","ruleName":"","evidence":"目标消失(同页规则不再命中)","su…
- [12-12 09:01:17]ℹ️ ⏸️ 扫描未执行（rules_not_alive · xxx.pornhub.fuck）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 09:02:20]ℹ️ ⏸️ 扫描未执行（rules_not_alive · xxx.pornhub.fuck）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 09:03:20]ℹ️ ⏸️ 扫描未执行（rules_not_alive · xxx.pornhub.fuck）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 09:04:09]ℹ️ ❓ 规则未命中（com.ylmf.androidclient）：9 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·青少年模式-全局] · not_matched×9 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.main.disk.file.uidisk.FileListActivity","windowStartMs":1797037263993,"scans":9,"statuses":{"not_matched":9},"groups":["订阅667·开屏广告-全局","订阅667…
- [12-12 09:04:17]ℹ️ ❓ 规则未命中（com.ylmf.androidclient）：113 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·青少年模式-全局] · not_matched×105 · query_child_unavailable×2 · node_unavailable×6 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.main.disk.file.uidisk.FileListActivity","windowStartMs":1797037449466,"scans":113,"statuses":{"not_matched":105,"query_child_unavailable":2,"…
- [12-12 09:04:20]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ylmf.androidclient）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 09:05:20]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ylmf.androidclient）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 09:06:10]ℹ️ 🧭 应用暂无规则（com.android.quicksearchbox）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-12 09:06:10]ℹ️ 🧭 应用暂无规则（com.miui.personalassistant）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-12 09:06:11]ℹ️ ❓ 规则未命中（com.aaab.aace）：242 轮评估未命中（节流汇总：10 窗口同款 · 自 1797036280227） · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×217 · MatchTimeout×15 · node_unavailable×10 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.pichillilorenzo.flutter_inappwebview_android.in_app_browser.InAppBrowserActivity","windowStartMs":1797036280227,"scans":242,"statuses":{"not_…
- [12-12 09:09:50]ℹ️ ❓ 规则未命中（com.ylmf.androidclient）：21 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·青少年模式-全局] · not_matched×15 · node_unavailable×3 · MatchTimeout×3 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.main.disk.file.lixian.DiskOfflineTaskAddActivity","windowStartMs":1797037457581,"scans":21,"statuses":{"not_matched":15,"node_unavailable":3,…
- [12-12 09:09:51]ℹ️ 🧱 规则未参与评估（com.ylmf.androidclient）：已停用组[功能类-自动签到/更新提示] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动签到","更新提示"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-12 09:11:18]ℹ️ ❓ 规则未命中（com.aaab.aace）：32 轮评估未命中（节流汇总：2 窗口同款 · 自 1797037571026） · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×32 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.pichillilorenzo.flutter_inappwebview_android.in_app_browser.InAppBrowserActivity","windowStartMs":1797037571026,"scans":32,"statuses":{"not_m…
- [12-12 09:13:13]ℹ️ 🧭 应用暂无规则（com.sohu.inputmethod.sogou.xiaomi）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-12 09:13:17]ℹ️ 🧭 应用暂无规则（com.miui.securitycenter）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-12 09:13:35]ℹ️ 🧭 应用暂无规则（com.android.browser）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-12 09:13:35]ℹ️ 🧱 规则未参与评估（com.android.browser）：已停用组[局部广告-关闭[个性推荐开启提示]/分段广告-主页信息流广告/局部广告-搜索结果页底部必应推荐卡片 等4组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["局部广告-关闭[个性推荐开启提示]","分段广告-主页信息流广告","局部广告-搜索结果页底部必应推荐卡片","分段广告-小说阅读页面广告"],"versionFilteredRules":0,"activityFilteredRu…
- [12-12 09:13:50]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.aaab.aace）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 09:14:50]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.aaab.aace）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 09:15:50]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.aaab.aace）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 09:16:51]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.aaab.aace）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 09:17:52]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.aaab.aace）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 09:18:54]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.aaab.aace）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 09:19:55]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.aaab.aace）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 09:20:56]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.aaab.aace）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 09:21:57]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.aaab.aace）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 09:23:00]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.aaab.aace）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 09:24:00]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.aaab.aace）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 09:25:00]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.aaab.aace）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 09:25:31]ℹ️ ❓ 规则未命中（com.ylmf.androidclient）：313 轮评估未命中（节流汇总：4 窗口同款 · 自 1797037790424） · 组[订阅667·开屏广告-全局 / 订阅667·青少年模式-全局] · not_matched×292 · query_child_unavailable×9 · node_unavailable×12 · 样本[规则0] ——上传日志可帮我们补规 {"activityId":"com.ylmf.androidclient.UI.MainBossActivity","windowStartMs":1797037790424,"scans":313,"statuses":{"not_matched":292,"query_child_unavailable":9,"…
- [12-12 09:25:31]ℹ️ ❓ 规则未命中（com.aaab.aace）：105 轮评估未命中（节流汇总：4 窗口同款 · 自 1797037878114） · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×92 · query_child_unavailable×2 · node_unavailable×4 · MatchTimeout×7  {"activityId":"com.pichillilorenzo.flutter_inappwebview_android.in_app_browser.InAppBrowserActivity","windowStartMs":1797037878114,"scans":105,"statuses":{"not_…
- [12-12 09:25:31]ℹ️ ❓ 规则未命中（com.wingsmix.android）：32 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×32 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.wingsmix.android.MainActivity","windowStartMs":1797005421660,"scans":32,"statuses":{"not_matched":32},"groups":["订阅667·开屏广告-全局","订阅667·更新提示-全…
- [12-12 09:25:31]ℹ️ ❓ 规则未命中（com.android.permissioncontroller）：2 轮评估未命中 · 组[订阅667·开屏广告-全局] · not_matched×2 · 样本[规则0] ——上传日志可帮我们补规则 {"windowStartMs":1797005422377,"scans":2,"statuses":{"not_matched":2},"groups":["订阅667·开屏广告-全局"],"sampleRule":"规则0","sampleSelector":"[text*=\"跳过\"][text.length…
- [12-12 09:25:31]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme）：258 轮评估未命中（节流汇总：4 窗口同款 · 自 1797008969875） · 组[订阅667·开屏广告] · not_matched×258 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.main.MainActivity","windowStartMs":1797008969875,"scans":258,"statuses":{"not_matched":258},"groups":["订阅667·开屏广告"],"sam…

## 4. 异常与失败
- [12-12 09:01:06] 🔁 点击后广告疑似仍在（xxx.pornhub.fuck · 开屏广告-全局 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E8-7o53t ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- 上次崩溃堆栈: 无

## 5. 统计摘要
- 详细窗口(120 条内): 执行动作 2 · 动作失败 0 · 匹配未命中汇总 19 · 记录共 120 条
- 失败原因链: 规则未参与评估 12 · 点击后广告疑似仍在 1 · 引擎闸门拦截 64
- 跳过结果链: 已确认广告消失 1 · 结果未确认 1（eventId 关联动作行）
- 匹配性能窗口(最近样本): 事件→动作 37/165(n=8) · 动作API耗时 16/32(n=8)（p50/p95, ms）
- 应用触发榜: JavDB(xxx.pornhub.fuck) 7 次（动作执行口径，非确认跳过）
- 应用触发榜: systemAdSolution(com.miui.systemAdSolution) 6 次（动作执行口径，非确认跳过）
- 应用触发榜: Insta ⚡(com.instathunder.android) 2 次（动作执行口径，非确认跳过）
- 应用触发榜: 网易云音乐(com.netease.cloudmusic) 1 次（动作执行口径，非确认跳过）
- 应用触发榜: 大树记单词(com.remembershu.app) 1 次（动作执行口径，非确认跳过）

## 6. 日志说明
- 采集范围: 详细引擎日志表(上限 1200 条,本次取最近 120 条) + 触发记录表(上限 500 条,本次取 30 条) + 崩溃存档(≤20 份,非删除式读取)
- 统计口径: 「进程本次启动」计数为本次进程生命周期累计;「窗口」指本次上传所取日志条数范围;能耗口径与 7.15.14 一致(系数估算,非实测)
- 失败诊断链: 规则未参与评估(停用/不兼容/版本门槛/页面不适用) · 规则未命中(含首个未命中样本) · 动作失败(细分节点不可见/拒绝点击/手势缺失) · 点击后广告疑似仍在(代理信号) · 引擎闸门拦截
- 跳过结果状态机(v8.1.1): 动作成功后 8s 观察窗内——同规则不再命中或页面切换 → splash_dismissed；无后续证据 → result_unknown；同规则再次命中 → action_no_effect 链。同一 eventId 贯穿动作行与结果行
- 性能口径: p50/p95 为最近 64 个样本的分布，事件→动作为「事件到达→动作完成」粗口径（含排队），扫描→命中为单轮扫描内首个命中耗时
- 口径说明(v8.1.8): 「执行动作/触发/累计触发」= 动作执行成功，不等于广告确认消失；只有「已确认广告消失」才是确认口径（动作行与结果行经 eventId 关联）
- 脱敏说明: 手机号/身份证/邮箱/IPv4 在提交前后双层脱敏;屏幕内容不会上传;订阅与规则数据仅含包名/类名/选择器文本
