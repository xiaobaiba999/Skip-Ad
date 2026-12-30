<!-- skip-ad-record:{"schema":2,"type":"engine-log","device":"aef8db2b","model":"samsung SM-X710","android":"17","sdk":37,"ver":"2.1.16","code":91100,"ch":"72小时自动","at":"2026-12-30T13:40:49Z"} -->

## 0. 批次历史（本设备上传事务日志，最近 5 次）
| 时间 | 版本 | 动作 | 确认消失 | 未命中 | 失败 |
|---|---|---|---|---|---|
| 2026-12-30 21:40 | v2.1.16 | 0 | 0 | 14 | 0 |
| 2026-12-27 18:25 | v2.1.16 | 0 | 0 | 10 | 0 |
| 2026-12-22 18:29 | v2.1.16 | 2 | 2 | 29 | 0 |
| 2026-12-18 17:41 | v2.1.16 | 0 | 0 | 4 | 0 |
| 2026-12-12 09:29 | v2.1.16 | 0 | 0 | 2 | 0 |

## 1. 基本环境
- 应用: 开屏卫士 v2.1.16 (91100) · 通道 gkd
- 设备: samsung SM-X710 (gts9wifi), Android 17 (SDK 37)
- 上传设备号: aef8db2b（安装内稳定随机标识，用于日志归并关联，非硬件标识）
- 引擎状态: 无障碍服务运行中
- 上传时前台应用: 
- 进程本次启动: 无障碍事件 8519 · 规则扫描 327 · 拦截总数(累计) 6
- 上传通道: 72小时自动
- 能耗估算: 2109 µWh（事件 8519×0.22 + 扫描 327×0.72，系数估算非实测）

## 2. 最新触发记录（最多 30 条）
- [12-23 19:37:29] 优酷视频(com.youku.phone) · 订阅#667 · 组[开屏广告-全局] · 规则0 · 结果未记录(旧版数据)
- [12-23 19:34:25] 优酷视频(com.youku.phone) · 订阅#667 · 组[开屏广告-全局] · 规则0 · 结果未记录(旧版数据)
- [12-22 19:26:44] 优酷视频(com.youku.phone) · 订阅#667 · 组[开屏广告-全局] · 规则0 · 结果未记录(旧版数据)
- [12-21 18:34:11] 优酷视频(com.youku.phone) · 订阅#667 · 组[开屏广告-全局] · 规则0 · 结果未记录(旧版数据)
- [12-20 21:29:15] 优酷视频(com.youku.phone) · 订阅#667 · 组[开屏广告-全局] · 规则0 · 结果未记录(旧版数据)
- [12-19 20:18:05] 创意世界(com.joltrix.bingoworld) · 订阅#667 · 组[更新提示-全局] · 规则0 · 结果未记录(旧版数据)
- [12-19 17:55:41] 创意世界(com.joltrix.bingoworld) · 订阅#667 · 组[更新提示-全局] · 规则0 · 结果未记录(旧版数据)
- [12-13 20:55:37] 酷安(com.coolapk.market) · 订阅#667 · 组[开屏广告] · 规则2 · 结果未记录(旧版数据)
- [12-13 20:55:37] 酷安(com.coolapk.market) · 订阅#667 · 组[开屏广告] · 规则2 · 结果未记录(旧版数据)
- [12-12 09:34:18] Moonlight V+(com.limelight.qiin) · 订阅#667 · 组[更新提示-全局] · 规则0 · 结果未记录(旧版数据)

## 3. 详细执行记录（引擎日志最近 120 条，时间正序；表内保留最近 1200 条）
- [12-28 07:20:08]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-28 08:16:35]ℹ️ 🧭 应用暂无规则（com.samsung.android.biometrics.app.setting）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-28 08:16:36]ℹ️ 🧭 应用暂无规则（com.samsung.android.app.clockpack）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-28 08:16:55]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-28 10:34:49]ℹ️ 🧭 应用暂无规则（com.samsung.android.biometrics.app.setting）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-28 10:35:00]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-28 11:54:12]ℹ️ 🧭 应用暂无规则（com.samsung.android.biometrics.app.setting）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-28 11:54:13]ℹ️ 🧱 规则未参与评估（com.tencent.mm）：已停用组[分段广告-朋友圈广告/功能类-微信设备快捷登录/功能类-自动授权登录 等45组] · 当前页面(VideoActivity)不适用规则 2 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-朋友圈广告","功能类-微信设备快捷登录","功能类-自动授权登录","功能类-微信读书网页版扫码登录自动授权","功能类-自动领取红包","功能类-自动[关闭]已抢完的红包","功能类-自动[选中]发送原图","功能类-…
- [12-28 11:54:34]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-28 11:54:39]ℹ️ 🧭 应用暂无规则（com.samsung.android.app.clockpack）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-28 11:54:42]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-28 14:56:05]ℹ️ 🧭 应用暂无规则（com.samsung.android.biometrics.app.setting）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-28 14:56:09]ℹ️ 🧱 规则未参与评估（com.tencent.mm）：已停用组[分段广告-朋友圈广告/功能类-微信设备快捷登录/功能类-自动授权登录 等45组] · 当前页面(LauncherUI)不适用规则 2 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-朋友圈广告","功能类-微信设备快捷登录","功能类-自动授权登录","功能类-微信读书网页版扫码登录自动授权","功能类-自动领取红包","功能类-自动[关闭]已抢完的红包","功能类-自动[选中]发送原图","功能类-…
- [12-28 14:58:02]ℹ️ ❓ 规则未命中（com.sinyee.babybus.amusement）：55 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×49 · node_unavailable×1 · MatchTimeout×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.sinyee.babybus.Main","windowStartMs":1798367434401,"scans":55,"statuses":{"not_matched":49,"node_unavailable":1,"MatchTimeout":5},"groups":["…
- [12-28 14:58:02]ℹ️ 🧭 应用暂无规则（com.samsung.android.game.gametools）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-28 14:58:04]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-28 15:14:07]ℹ️ 🧭 应用暂无规则（com.samsung.android.biometrics.app.setting）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-28 15:14:09]ℹ️ ❓ 规则未命中（com.sinyee.babybus.amusement）：38 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×38 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.babybus.plugin.startupview.ui.LandscapeStartupActivity","windowStartMs":1798441082515,"scans":38,"statuses":{"not_matched":38},"groups":["订阅6…
- [12-28 15:14:10]ℹ️ 🧭 应用暂无规则（com.samsung.android.game.gametools）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-28 15:18:11]ℹ️ 🧭 应用暂无规则（com.samsung.android.vdc）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-28 15:19:03]ℹ️ 🧭 应用暂无规则（com.samsung.android.app.sharelive）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-28 15:19:08]ℹ️ 🧭 应用暂无规则（com.sec.android.gallery3d）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-28 21:23:45]ℹ️ 🧭 应用暂无规则（com.samsung.android.biometrics.app.setting）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-28 21:23:49]ℹ️ 🧭 应用暂无规则（com.sec.android.gallery3d）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-28 21:23:53]ℹ️ 🧱 规则未参与评估（com.tencent.mm）：已停用组[分段广告-朋友圈广告/功能类-微信设备快捷登录/功能类-自动授权登录 等45组] · 当前页面(LauncherUI)不适用规则 2 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-朋友圈广告","功能类-微信设备快捷登录","功能类-自动授权登录","功能类-微信读书网页版扫码登录自动授权","功能类-自动领取红包","功能类-自动[关闭]已抢完的红包","功能类-自动[选中]发送原图","功能类-…
- [12-28 21:24:40]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-28 21:24:41]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-28 21:26:24]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-28 21:26:39]ℹ️ 🧭 应用暂无规则（com.samsung.android.game.gametools）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-28 21:26:47]ℹ️ ❓ 规则未命中（com.limelight.qiin）：229 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×223 · node_unavailable×6 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.limelight.PcView","windowStartMs":1798464399460,"scans":229,"statuses":{"not_matched":223,"node_unavailable":6},"groups":["订阅667·开屏广告-全局","订阅…
- [12-28 21:26:51]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.limelight.qiin）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-28 21:27:51]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.limelight.qiin）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-28 21:28:51]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.limelight.qiin）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-28 21:31:45]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.limelight.qiin）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-28 21:48:29]ℹ️ 🧭 应用暂无规则（com.samsung.android.biometrics.app.setting）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-28 22:14:31]ℹ️ 🧭 应用暂无规则（com.samsung.android.app.clockpack）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-28 22:14:40]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-28 22:44:48]ℹ️ 🧭 应用暂无规则（com.samsung.android.biometrics.app.setting）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-29 01:14:25]ℹ️ 🧭 应用暂无规则（com.samsung.android.vdc）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-29 01:14:25]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-29 07:00:05]ℹ️ 🧭 应用暂无规则（com.samsung.android.vdc）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-29 07:00:05]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-29 11:16:26]ℹ️ 🧭 应用暂无规则（com.samsung.android.vdc）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-29 11:16:26]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-29 11:19:13]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-29 13:23:50]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-29 13:23:50]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-29 13:26:53]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-29 13:28:09]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-29 13:29:18]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-29 13:31:39]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-29 15:14:57]ℹ️ 🧭 应用暂无规则（com.samsung.android.biometrics.app.setting）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-29 15:15:13]ℹ️ 🧭 应用暂无规则（com.sec.android.gallery3d）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-29 15:15:41]ℹ️ 🧭 应用暂无规则（com.samsung.android.service.aircommand）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-29 15:27:22]ℹ️ 🧭 应用暂无规则（com.samsung.android.service.aircommand）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-29 15:27:25]ℹ️ 🧭 应用暂无规则（com.sec.android.gallery3d）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-29 15:49:43]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-29 18:43:05]ℹ️ 🧭 应用暂无规则（com.samsung.android.biometrics.app.setting）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-29 18:43:08]ℹ️ 🧭 应用暂无规则（com.sec.android.gallery3d）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-29 18:44:51]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-29 19:04:14]ℹ️ 🧭 应用暂无规则（com.samsung.android.biometrics.app.setting）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-29 19:04:14]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-29 21:12:47]ℹ️ 🧭 应用暂无规则（com.samsung.android.biometrics.app.setting）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-29 21:12:47]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-30 07:00:07]ℹ️ 🧭 应用暂无规则（com.samsung.android.vdc）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-30 07:00:07]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-30 15:17:16]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-30 15:17:16]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-30 15:18:27]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-30 15:19:30]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-30 21:01:33]ℹ️ 🧭 应用暂无规则（com.samsung.android.biometrics.app.setting）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-30 21:01:36]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-30 21:01:55]ℹ️ 🧭 应用暂无规则（com.sec.android.gallery3d）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-30 21:02:00]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-30 21:02:11]ℹ️ 🧭 应用暂无规则（com.wssyncmldm）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-30 21:03:57]ℹ️ 🧱 规则未参与评估（android）：已停用组[功能类-app无响应-关闭/功能类-VIVO-继续使用VPN] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-app无响应-关闭","功能类-VIVO-继续使用VPN"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-30 21:10:49]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-30 21:10:53]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-30 21:11:07]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-30 21:11:11]ℹ️ 🧭 应用暂无规则（com.osp.app.signin）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-30 21:11:26]ℹ️ ❓ 规则未命中（com.samsung.android.app.tips）：204 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×191 · node_unavailable×13 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.samsung.android.app.tips.TipsCategoryListActivity","windowStartMs":1798636277976,"scans":204,"statuses":{"not_matched":191,"node_unavailable"…
- [12-30 21:11:28]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.samsung.android.app.tips）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-30 21:11:29]ℹ️ 🧭 应用暂无规则（com.samsung.android.vdc）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-30 21:11:42]ℹ️ 🧭 应用暂无规则（com.samsung.android.mcfds）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-30 21:11:43]ℹ️ 🧭 应用暂无规则（com.sec.android.app.launcher）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-30 21:12:37]ℹ️ 🧱 规则未参与评估（com.coolapk.market）：已停用组[分段广告-信息流广告/更新提示/权限提示-通知权限 等7组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-信息流广告","更新提示","权限提示-通知权限","局部广告-[大家还下载了]应用推荐","局部广告-信息流广告","功能类-自动保存原图","功能类-消息已读自动[确定]"],"versionFilteredRules…
- [12-30 21:12:46]ℹ️ ❓ 规则未命中（com.coolapk.market）：116 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×116 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.coolapk.market.view.main.MainActivity","windowStartMs":1798636358350,"scans":116,"statuses":{"not_matched":116},"groups":["订阅667·开屏广告"],"samp…
- [12-30 21:12:47]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.coolapk.market）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-30 21:13:50]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.coolapk.market）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-30 21:14:51]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.coolapk.market）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-30 21:16:21]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.coolapk.market）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-30 21:16:34]ℹ️ 🧭 应用暂无规则（com.sec.android.gallery3d）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-30 21:17:16]ℹ️ 🧭 应用暂无规则（com.samsung.android.app.dressroom）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-30 21:21:10]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-30 21:21:46]ℹ️ 🧭 应用暂无规则（com.sec.android.app.launcher）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-30 21:23:32]ℹ️ 🧭 应用暂无规则（com.samsung.android.app.spage）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-30 21:26:47]ℹ️ 🧭 应用暂无规则（com.samsung.android.packageinstaller）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-30 21:26:47]ℹ️ 🧱 规则未参与评估（com.samsung.android.packageinstaller）：已停用组[局部广告/功能类-跳过安全使用协议] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["局部广告","功能类-跳过安全使用协议"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-30 21:28:40]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-30 21:28:51]ℹ️ 🧭 应用暂无规则（com.google.android.marvin.talkback）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-30 21:29:45]ℹ️ 🧭 应用暂无规则（com.samsung.android.app.sharelive）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-30 21:30:58]ℹ️ 🧭 应用暂无规则（com.samsung.android.sm_cn）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-30 21:31:05]ℹ️ 🧭 应用暂无规则（com.sec.android.app.myfiles）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-30 21:31:06]ℹ️ 🧭 应用暂无规则（com.samsung.android.app.sreminder）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-30 21:31:19]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-30 21:31:46]ℹ️ 🧭 应用暂无规则（com.sec.android.app.launcher）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-30 21:32:39]ℹ️ 🧭 应用暂无规则（com.samsung.android.permissioncontroller）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-30 21:32:40]ℹ️ 🧭 应用暂无规则（moe.shizuku.privileged.api）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-30 21:36:20]ℹ️ ❓ 规则未命中（io.github.oneuicontrol.app）：269 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×255 · node_unavailable×14 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"io.github.oneuicontrol.app.MainActivity","windowStartMs":1798637548726,"scans":269,"statuses":{"not_matched":255,"node_unavailable":14},"groups":…
- [12-30 21:36:31]ℹ️ ❓ 规则未命中（com.galaxy.batteryhealth）：187 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×170 · query_child_unavailable×2 · node_unavailable×15 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.galaxy.batteryhealth.MainActivity","windowStartMs":1798637782823,"scans":187,"statuses":{"not_matched":170,"query_child_unavailable":2,"node_…
- [12-30 21:36:35]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.galaxy.batteryhealth）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-30 21:37:35]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.galaxy.batteryhealth）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-30 21:38:08]ℹ️ ❓ 规则未命中（io.github.oneuicontrol.app）：45 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×45 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"io.github.oneuicontrol.app.MainActivity","windowStartMs":1798637780774,"scans":45,"statuses":{"not_matched":45},"groups":["订阅667·开屏广告-全局","订阅667·…
- [12-30 21:39:58]ℹ️ ❓ 规则未命中（io.github.oneuicontrol.app）：174 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×159 · node_unavailable×15 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"io.github.oneuicontrol.app.MainActivity","windowStartMs":1798637888020,"scans":174,"statuses":{"not_matched":159,"node_unavailable":15},"groups":…
- [12-30 21:40:11]ℹ️ ⏸️ 扫描未执行（rules_not_alive · io.github.oneuicontrol.app）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-30 21:40:49]ℹ️ ❓ 规则未命中（com.samsung.android.app.tips）：45 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×35 · node_unavailable×5 · MatchTimeout×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.samsung.android.app.tips.TipsCategoryListActivity","windowStartMs":1798636286117,"scans":45,"statuses":{"not_matched":35,"node_unavailable":5…
- [12-30 21:40:49]ℹ️ ❓ 规则未命中（com.coolapk.market）：28 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×24 · MatchTimeout×4 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.coolapk.market.view.search.SuperSearchActivity","windowStartMs":1798636366851,"scans":28,"statuses":{"not_matched":24,"MatchTimeout":4},"grou…
- [12-30 21:40:49]ℹ️ ❓ 规则未命中（com.sec.android.daemonapp）：145 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×127 · node_unavailable×18 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.sec.android.daemonapp.setting.WidgetEditorActivity","windowStartMs":1798636807677,"scans":145,"statuses":{"not_matched":127,"node_unavailable…
- [12-30 21:40:49]ℹ️ ❓ 规则未命中（io.github.oneuicontrol.app）：40 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · node_unavailable×10 · not_matched×25 · MatchTimeout×5 ——上传日志可帮我们补规则 {"activityId":"io.github.oneuicontrol.app.MainActivity","windowStartMs":1798638006790,"scans":40,"statuses":{"node_unavailable":10,"not_matched":25,"MatchTimeou…
- [12-30 21:40:49]ℹ️ ❓ 规则未命中（com.galaxy.batteryhealth）：55 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×45 · node_unavailable×5 · MatchTimeout×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.galaxy.batteryhealth.MainActivity","windowStartMs":1798637791113,"scans":55,"statuses":{"not_matched":45,"node_unavailable":5,"MatchTimeout":…

## 4. 异常与失败
（窗口内无警告/错误级记录）
- 上次崩溃堆栈: 无

## 5. 统计摘要
- 详细窗口(120 条内): 执行动作 0 · 动作失败 0 · 匹配未命中汇总 14 · 记录共 120 条
- 失败原因链: 规则未参与评估 18 · 点击后广告疑似仍在 0 · 引擎闸门拦截 35
- 应用触发榜: 优酷视频(com.youku.phone) 5 次（动作执行口径，非确认跳过）
- 应用触发榜: 创意世界(com.joltrix.bingoworld) 2 次（动作执行口径，非确认跳过）
- 应用触发榜: 酷安(com.coolapk.market) 2 次（动作执行口径，非确认跳过）
- 应用触发榜: Moonlight V+(com.limelight.qiin) 1 次（动作执行口径，非确认跳过）

## 6. 日志说明
- 采集范围: 详细引擎日志表(上限 1200 条,本次取最近 120 条) + 触发记录表(上限 500 条,本次取 30 条) + 崩溃存档(≤20 份,非删除式读取)
- 统计口径: 「进程本次启动」计数为本次进程生命周期累计;「窗口」指本次上传所取日志条数范围;能耗口径与 7.15.14 一致(系数估算,非实测)
- 失败诊断链: 规则未参与评估(停用/不兼容/版本门槛/页面不适用) · 规则未命中(含首个未命中样本) · 动作失败(细分节点不可见/拒绝点击/手势缺失) · 点击后广告疑似仍在(代理信号) · 引擎闸门拦截
- 跳过结果状态机(v8.1.1): 动作成功后 8s 观察窗内——同规则不再命中或页面切换 → splash_dismissed；无后续证据 → result_unknown；同规则再次命中 → action_no_effect 链。同一 eventId 贯穿动作行与结果行
- 性能口径: p50/p95 为最近 64 个样本的分布，事件→动作为「事件到达→动作完成」粗口径（含排队），扫描→命中为单轮扫描内首个命中耗时
- 口径说明(v8.1.8): 「执行动作/触发/累计触发」= 动作执行成功，不等于广告确认消失；只有「已确认广告消失」才是确认口径（动作行与结果行经 eventId 关联）
- 脱敏说明: 手机号/身份证/邮箱/IPv4 在提交前后双层脱敏;屏幕内容不会上传;订阅与规则数据仅含包名/类名/选择器文本
