<!-- skip-ad-record:{"schema":2,"type":"engine-log","device":"ce7bec87","model":"vivo V2502A","android":"17","sdk":37,"ver":"2.1.19","code":91400,"ch":"72小时自动","at":"2026-12-08T09:37:58Z"} -->

## 0. 批次历史（本设备上传事务日志，最近 2 次）
| 时间 | 版本 | 动作 | 确认消失 | 未命中 | 失败 |
|---|---|---|---|---|---|
| 2026-12-08 17:37 | v2.1.19 | 1 | 1 | 24 | 0 |
| 2026-12-05 14:10 | v2.1.10 | 0 | 0 | 32 | 0 |

## 1. 基本环境
- 应用: 开屏卫士 v2.1.19 (91400) · 通道 gkd
- 设备: vivo V2502A (PD2502), Android 17 (SDK 37)
- 上传设备号: ce7bec87（安装内稳定随机标识，用于日志归并关联，非硬件标识）
- 引擎状态: 无障碍服务运行中
- 上传时前台应用: 
- 进程本次启动: 无障碍事件 7563 · 规则扫描 731 · 拦截总数(累计) 36
- 上传通道: 72小时自动
- 能耗估算: 2189 µWh（事件 7563×0.22 + 扫描 731×0.72，系数估算非实测）

## 2. 最新触发记录（最多 30 条）
- [12-08 17:08:22] ⚡ 执行动作（抖音商城 · 开屏广告-全局 · 规则）：clickCenter · 成功 {"kind":"action_performed","message":"⚡ 执行动作（抖音商城 · 开屏广告-全局 · 规则）：clickCenter · 成功","actionType":"clickCenter","result":true,"durationMs":109,"subsId":667,"subs… · 🔁点击后广告疑似仍在
- [12-08 08:01:17] 携程旅行(ctrip.android.view) · 订阅#667 · 组[开屏广告-全局] · 规则0 · 结果未记录(旧版数据)
- [12-07 14:38:32] 携程旅行(ctrip.android.view) · 订阅#667 · 组[开屏广告-全局] · 规则0 · 结果未记录(旧版数据)
- [12-07 11:20:06] 中信证券(com.zxscnew) · 订阅#667 · 组[开屏广告-全局] · 规则0 · 结果未记录(旧版数据)
- [12-06 09:46:18] 淘宝(com.taobao.taobao) · 订阅#667 · 组[开屏广告] · 规则0 · 结果未记录(旧版数据)
- [12-05 06:48:34] 漫画人(com.ilike.cartoon) · 订阅#667 · 组[开屏广告-全局] · 规则0 · 结果未记录(旧版数据)
- [12-04 23:24:26] 淘宝(com.taobao.taobao) · 订阅#667 · 组[开屏广告] · 规则0 · 结果未记录(旧版数据)
- [12-04 23:21:28] 拼多多(com.xunmeng.pinduoduo) · 订阅#667 · 组[开屏广告] · 规则0 · 结果未记录(旧版数据)
- [12-04 18:45:17] 漫画人(com.ilike.cartoon) · 订阅#667 · 组[更新提示-全局] · 规则0 · 结果未记录(旧版数据)
- [12-04 09:31:27] 中信证券(com.zxscnew) · 订阅#667 · 组[开屏广告-全局] · 规则0 · 结果未记录(旧版数据)
- [12-04 06:53:21] 漫画人(com.ilike.cartoon) · 订阅#667 · 组[开屏广告-全局] · 规则0 · 结果未记录(旧版数据)
- [12-04 06:51:59] 漫画人(com.ilike.cartoon) · 订阅#667 · 组[开屏广告-全局] · 规则0 · 结果未记录(旧版数据)
- [12-04 06:30:15] 應用程式商店(com.bbk.appstore) · 订阅#667 · 组[开屏广告-全局] · 规则0 · 结果未记录(旧版数据)
- [12-04 06:30:10] 應用程式商店(com.bbk.appstore) · 订阅#667 · 组[开屏广告-全局] · 规则0 · 结果未记录(旧版数据)
- [12-03 10:15:47] 中信证券(com.zxscnew) · 订阅#667 · 组[开屏广告-全局] · 规则0 · 结果未记录(旧版数据)
- [12-02 09:37:50] 中信证券(com.zxscnew) · 订阅#667 · 组[开屏广告-全局] · 规则0 · 结果未记录(旧版数据)
- [12-02 06:28:02] 漫画人(com.ilike.cartoon) · 订阅#667 · 组[开屏广告-全局] · 规则0 · 结果未记录(旧版数据)
- [11-30 09:23:09] 中信证券(com.zxscnew) · 订阅#667 · 组[开屏广告-全局] · 规则0 · 结果未记录(旧版数据)
- [11-30 07:34:00] 漫画人(com.ilike.cartoon) · 订阅#667 · 组[开屏广告-全局] · 规则0 · 结果未记录(旧版数据)

## 3. 详细执行记录（引擎日志最近 120 条，时间正序；表内保留最近 1200 条）
- [12-08 10:34:55]ℹ️ ❓ 规则未命中（com.forest.client）：71 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×71 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.forest.client.MainActivity","windowStartMs":1796697259441,"scans":71,"statuses":{"not_matched":71},"groups":["订阅667·开屏广告-全局","订阅667·更新提示-全局",…
- [12-08 10:37:00]ℹ️ 🧭 应用暂无规则（com.vivo.timerwidget）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-08 10:40:46]ℹ️ 🧭 应用暂无规则（com.vivo.systemuiplugin）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-08 10:40:47]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-08 11:11:17]ℹ️ 🧭 应用暂无规则（com.vivo.upslide）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-08 11:11:23]ℹ️ ❓ 规则未命中（com.zxscnew）：144 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×139 · query_child_unavailable×1 · node_unavailable×4 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.zztzt.android.simple.activity.tztRootLayoutActivity","windowStartMs":1796696228882,"scans":144,"statuses":{"not_matched":139,"query_child_una…
- [12-08 11:11:37]ℹ️ 🧭 应用暂无规则（com.vivo.systemuiplugin）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-08 11:11:38]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-08 11:24:19]ℹ️ 🧭 应用暂无规则（com.vivo.systemuiplugin）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-08 11:24:23]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-08 11:40:14]ℹ️ 🧭 应用暂无规则（com.vivo.systemuiplugin）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-08 11:40:15]ℹ️ 🧭 应用暂无规则（com.vivo.hybrid）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-08 11:40:34]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-08 12:04:29]ℹ️ 🧭 应用暂无规则（com.vivo.systemuiplugin）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-08 12:04:31]ℹ️ 🧭 应用暂无规则（com.vivo.upslide）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-08 12:04:32]ℹ️ 🧱 规则未参与评估（com.tencent.mm）：已停用组[分段广告-朋友圈广告/功能类-微信设备快捷登录/功能类-自动授权登录 等45组] · 当前页面(LauncherUI)不适用规则 2 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-朋友圈广告","功能类-微信设备快捷登录","功能类-自动授权登录","功能类-微信读书网页版扫码登录自动授权","功能类-自动领取红包","功能类-自动[关闭]已抢完的红包","功能类-自动[选中]发送原图","功能类-…
- [12-08 12:05:12]ℹ️ 🧭 应用暂无规则（com.vivo.timerwidget）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-08 12:05:12]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-08 12:05:15]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-08 12:13:04]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-08 12:20:29]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-08 12:20:32]ℹ️ ❓ 规则未命中（com.zxscnew）：152 轮评估未命中（节流汇总：1 窗口同款 · 自 1796699483212） · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×137 · query_child_unavailable×5 · node_unavailable×10 · 样本[规则0] ——上传日志可 {"activityId":"com.zztzt.android.simple.activity.tztRootLayoutActivity","windowStartMs":1796699483212,"scans":152,"statuses":{"not_matched":137,"query_child_una…
- [12-08 12:20:40]ℹ️ ❓ 规则未命中（com.zxscnew）：123 轮评估未命中（节流汇总：1 窗口同款 · 自 1796703632292） · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×108 · node_unavailable×15 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"hq.stock.activity.CSStockActivity","windowStartMs":1796703632292,"scans":123,"statuses":{"not_matched":108,"node_unavailable":15},"groups":["订阅66…
- [12-08 12:20:42]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.zxscnew）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-08 12:20:49]ℹ️ 🧭 应用暂无规则（com.vivo.timerwidget）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-08 12:20:50]ℹ️ 🧭 应用暂无规则（com.vivo.systemuiplugin）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-08 12:50:15]ℹ️ 🧭 应用暂无规则（com.vivo.weather）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-08 12:50:16]ℹ️ 🧭 应用暂无规则（com.vivo.timerwidget）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-08 12:50:22]ℹ️ 🧭 应用暂无规则（com.vivo.upslide）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-08 12:50:26]ℹ️ 🧭 应用暂无规则（com.vivo.systemuiplugin）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-08 12:50:27]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-08 13:26:03]ℹ️ 🧭 应用暂无规则（com.vivo.upslide）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-08 13:26:15]ℹ️ 🧭 应用暂无规则（com.vivo.systemuiplugin）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-08 13:26:21]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-08 13:58:15]ℹ️ 🧭 应用暂无规则（com.vivo.systemuiplugin）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-08 13:58:16]ℹ️ 🧭 应用暂无规则（com.vivo.upslide）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-08 13:58:17]ℹ️ ❓ 规则未命中（com.forest.client）：88 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×88 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.forest.client.MainActivity","windowStartMs":1796697295076,"scans":88,"statuses":{"not_matched":88},"groups":["订阅667·开屏广告-全局","订阅667·更新提示-全局",…
- [12-08 13:58:25]ℹ️ ❓ 规则未命中（com.gamma.scan）：108 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×100 · node_unavailable×4 · query_child_unavailable×4 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.gamma.barcodeapp.ui.BarcodeCaptureActivity","windowStartMs":1796695552832,"scans":108,"statuses":{"not_matched":100,"node_unavailable":4,"que…
- [12-08 13:58:29]ℹ️ 🧭 应用暂无规则（com.vivo.browser）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-08 13:58:30]ℹ️ 🧱 规则未参与评估（com.vivo.browser）：已停用组[功能类-免流提示/局部广告-天气详情页面] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-免流提示","局部广告-天气详情页面"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-08 13:59:54]ℹ️ 🧭 应用暂无规则（com.vivo.hiboard）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-08 14:02:24]ℹ️ 🧭 应用暂无规则（com.vivo.gallery）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-08 14:03:38]ℹ️ 🧭 应用暂无规则（com.vivo.smartshot）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-08 14:03:41]ℹ️ 🧱 规则未参与评估（com.tencent.mm）：已停用组[分段广告-朋友圈广告/功能类-微信设备快捷登录/功能类-自动授权登录 等45组] · 当前页面(LauncherUI)不适用规则 2 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-朋友圈广告","功能类-微信设备快捷登录","功能类-自动授权登录","功能类-微信读书网页版扫码登录自动授权","功能类-自动领取红包","功能类-自动[关闭]已抢完的红包","功能类-自动[选中]发送原图","功能类-…
- [12-08 14:04:00]ℹ️ ❓ 规则未命中（com.forest.client）：142 轮评估未命中（节流汇总：1 窗口同款 · 自 1796709497798） · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×140 · query_child_unavailable×2 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.forest.client.MainActivity","windowStartMs":1796709497798,"scans":142,"statuses":{"not_matched":140,"query_child_unavailable":2},"groups":["订…
- [12-08 14:04:04]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-08 14:05:00]ℹ️ 🧭 应用暂无规则（com.vivo.timerwidget）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-08 14:09:07]ℹ️ 🧭 应用暂无规则（com.vivo.systemuiplugin）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-08 14:09:08]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-08 14:19:32]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-08 14:19:32]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-08 14:21:24]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-08 14:23:12]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-08 14:29:09]ℹ️ 🧭 应用暂无规则（com.vivo.systemuiplugin）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-08 14:29:10]ℹ️ 🧭 应用暂无规则（com.vivo.upslide）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-08 14:29:18]ℹ️ ❓ 规则未命中（com.zxscnew）：130 轮评估未命中（节流汇总：2 窗口同款 · 自 1796703640622） · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×119 · MatchTimeout×8 · query_child_unavailable×3 · 样本[规则0] ——上传日志可帮我们补规 {"activityId":"hq.stock.activity.CSStockActivity","windowStartMs":1796703640622,"scans":130,"statuses":{"not_matched":119,"MatchTimeout":8,"query_child_unavaila…
- [12-08 14:29:30]ℹ️ 🧱 规则未参与评估（com.tencent.mm）：已停用组[分段广告-朋友圈广告/功能类-微信设备快捷登录/功能类-自动授权登录 等45组] · 当前页面(LauncherUI)不适用规则 2 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-朋友圈广告","功能类-微信设备快捷登录","功能类-自动授权登录","功能类-微信读书网页版扫码登录自动授权","功能类-自动领取红包","功能类-自动[关闭]已抢完的红包","功能类-自动[选中]发送原图","功能类-…
- [12-08 14:29:41]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-08 14:29:43]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-08 15:05:25]ℹ️ 🧭 应用暂无规则（com.vivo.systemuiplugin）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-08 15:05:26]ℹ️ 🧭 应用暂无规则（com.vivo.upslide）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-08 15:05:34]ℹ️ ❓ 规则未命中（com.gamma.scan）：104 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×94 · node_unavailable×10 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.gamma.barcodeapp.ui.BarcodeCaptureActivity","windowStartMs":1796709505242,"scans":104,"statuses":{"not_matched":94,"node_unavailable":10},"gr…
- [12-08 15:05:38]ℹ️ 🧭 应用暂无规则（com.vivo.browser）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-08 15:05:38]ℹ️ 🧱 规则未参与评估（com.vivo.browser）：已停用组[功能类-免流提示/局部广告-天气详情页面] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-免流提示","局部广告-天气详情页面"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-08 15:05:56]ℹ️ 🧭 应用暂无规则（com.vivo.secime.service）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-08 15:10:30]ℹ️ 🧭 应用暂无规则（com.vivo.hiboard）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-08 15:10:32]ℹ️ ❓ 规则未命中（com.forest.client）：221 轮评估未命中（节流汇总：2 窗口同款 · 自 1796709840812） · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×219 · query_child_unavailable×2 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.forest.client.MainActivity","windowStartMs":1796709840812,"scans":221,"statuses":{"not_matched":219,"query_child_unavailable":2},"groups":["订…
- [12-08 15:10:35]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-08 15:10:37]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-08 15:33:05]ℹ️ 🧭 应用暂无规则（com.vivo.systemuiplugin）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-08 15:33:05]ℹ️ 🧭 应用暂无规则（com.vivo.upslide）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-08 15:33:08]ℹ️ ❓ 规则未命中（com.zxscnew）：47 轮评估未命中（节流汇总：1 窗口同款 · 自 1796711358073） · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×43 · query_child_unavailable×2 · node_unavailable×2 · 样本[规则0] ——上传日志可帮我们 {"activityId":"com.zztzt.android.simple.activity.tztRootLayoutActivity","windowStartMs":1796711358073,"scans":47,"statuses":{"not_matched":43,"query_child_unava…
- [12-08 15:33:16]ℹ️ ❓ 规则未命中（com.zxscnew）：133 轮评估未命中（节流汇总：1 窗口同款 · 自 1796715188002） · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×132 · query_child_unavailable×1 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.zztzt.android.simple.activity.tztRootLayoutActivity","windowStartMs":1796715188002,"scans":133,"statuses":{"not_matched":132,"query_child_una…
- [12-08 15:33:25]ℹ️ 🧭 应用暂无规则（com.vivo.timerwidget）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-08 15:33:31]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-08 16:18:31]ℹ️ 🧱 规则未参与评估（com.android.incallui）：已停用组[功能类-接通话时自动[录音]/功能类-通话时自动开[免提]] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-接通话时自动[录音]","功能类-通话时自动开[免提]"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-08 16:18:32]ℹ️ 🧭 应用暂无规则（com.vivo.systemuiplugin）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-08 16:18:43]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-08 16:18:54]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-08 17:00:27]ℹ️ 🧭 应用暂无规则（com.vivo.systemuiplugin）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-08 17:00:28]ℹ️ 🧭 应用暂无规则（com.vivo.daemonService）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-08 17:00:30]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-08 17:02:08]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-08 17:02:09]ℹ️ 🧭 应用暂无规则（com.vivo.timerwidget）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-08 17:02:12]ℹ️ 🧱 规则未参与评估（com.fcbox.hiveconsumer）：已停用组[全屏广告/局部广告] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告","局部广告"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-08 17:02:21]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-08 17:07:06]ℹ️ 🧭 应用暂无规则（com.vivo.hybrid）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-08 17:07:17]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-08 17:08:13]ℹ️ 🧭 应用暂无规则（com.vivo.upslide）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-08 17:08:22]ℹ️ ⚡ 执行动作（抖音商城 · 开屏广告-全局 · 规则）：clickCenter · 成功 {"kind":"action_performed","message":"⚡ 执行动作（抖音商城 · 开屏广告-全局 · 规则）：clickCenter · 成功","actionType":"clickCenter","result":true,"durationMs":109,"subsId":667,"subs…
- [12-08 17:08:22]⚠️ 🔁 点击后广告疑似仍在（com.ss.android.ugc.livelite · 开屏广告-全局 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E1-93mww ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-08 17:08:30]ℹ️ ✅ 跳过结果确认（com.ss.android.ugc.livelite · 开屏广告-全局 · 规则）：目标消失(同页规则不再命中) · 8034ms 内取得证据 · E1-93mww {"eventId":"E1-93mww","appId":"com.ss.android.ugc.livelite","activityId":"com.ss.android.ugc.aweme.main.MainActivity","groupName":"开屏广告-全局","ruleName":"","evide…
- [12-08 17:08:33]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.livelite）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-08 17:08:42]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-08 17:10:21]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-08 17:29:50]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-08 17:30:09]ℹ️ 🧱 规则未参与评估（com.google.android.gm）：已停用组[分段广告-信息流广告/局部广告-首页卡片] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-信息流广告","局部广告-首页卡片"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-08 17:30:17]ℹ️ ❓ 规则未命中（com.google.android.gm）：221 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×215 · query_child_unavailable×6 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.google.android.apps.gmail.libraries.mailactivity.MailActivityGmail","windowStartMs":1796722209917,"scans":221,"statuses":{"not_matched":215,"…
- [12-08 17:30:23]ℹ️ 🧱 规则未参与评估（com.facebook.katana）：已停用组[功能类-自动点击[查看翻译]] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动点击[查看翻译]"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-08 17:30:31]ℹ️ ❓ 规则未命中（com.facebook.katana）：227 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×211 · query_child_unavailable×1 · node_unavailable×15 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.facebook.katana.activity.FbMainTabActivity","windowStartMs":1796722223440,"scans":227,"statuses":{"not_matched":211,"query_child_unavailable"…
- [12-08 17:30:34]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.facebook.katana）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-08 17:31:35]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.facebook.katana）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-08 17:32:35]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.facebook.katana）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-08 17:33:37]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.facebook.katana）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-08 17:34:37]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.facebook.katana）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-08 17:35:37]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.facebook.katana）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-08 17:36:08]ℹ️ 🧭 应用暂无规则（com.vivo.timerwidget）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-08 17:36:12]ℹ️ 🧭 应用暂无规则（com.vivo.systemuiplugin）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-08 17:36:17]ℹ️ ❓ 规则未命中（com.kylin.read）：88 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×86 · query_child_unavailable×2 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.pages.main.MainFragmentActivity","windowStartMs":1796722569378,"scans":88,"statuses":{"not_matched":86,"query_child_unavailable":…
- [12-08 17:36:19]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.kylin.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-08 17:37:24]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.kylin.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-08 17:37:58]ℹ️ ❓ 规则未命中（jp.naver.line.android）：46 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · query_child_unavailable×1 · not_matched×40 · MatchTimeout×5 · 样本[规则1] ——上传日志可帮我们补规则 {"activityId":"jp.naver.line.android.activity.main.MainActivity","windowStartMs":1796696308497,"scans":46,"statuses":{"query_child_unavailable":1,"not_matched":…
- [12-08 17:37:58]ℹ️ ❓ 规则未命中（com.zxscnew）：23 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · query_child_unavailable×5 · not_matched×13 · MatchTimeout×5 · 样本[规则2] ——上传日志可帮我们补规则 {"activityId":"com.zztzt.android.simple.activity.tztRootLayoutActivity","windowStartMs":1796715196333,"scans":23,"statuses":{"query_child_unavailable":5,"not_ma…
- [12-08 17:37:58]ℹ️ ❓ 规则未命中（com.forest.client）：70 轮评估未命中（节流汇总：1 窗口同款 · 自 1796713832687） · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×70 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.forest.client.MainActivity","windowStartMs":1796713832687,"scans":70,"statuses":{"not_matched":70},"groups":["订阅667·开屏广告-全局","订阅667·更新提示-全局",…
- [12-08 17:37:58]ℹ️ ❓ 规则未命中（com.gamma.scan）：125 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×111 · node_unavailable×10 · query_child_unavailable×4 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.gamma.barcodeapp.ui.BarcodeCaptureActivity","windowStartMs":1796713534115,"scans":125,"statuses":{"not_matched":111,"node_unavailable":10,"qu…
- [12-08 17:37:58]ℹ️ ❓ 规则未命中（tw.gov.moi.tfido）：127 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×120 · query_child_unavailable×2 · node_unavailable×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"tw.gov.moi.tfido.ui.splash.SplashActivity","windowStartMs":1796709588769,"scans":127,"statuses":{"not_matched":120,"query_child_unavailable":2,"n…
- [12-08 17:37:58]ℹ️ ❓ 规则未命中（com.fcbox.hiveconsumer）：172 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×165 · query_child_unavailable×7 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"kt.com.fcbox.hiveconsumer.app.business.entrance.EntranceDelegateActivity","windowStartMs":1796720532309,"scans":172,"statuses":{"not_matched":165…
- [12-08 17:37:58]ℹ️ ❓ 规则未命中（com.google.android.gm）：40 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · query_child_unavailable×6 · not_matched×29 · MatchTimeout×5 · 样本[规则2] ——上传日志可帮我们补规则 {"activityId":"com.google.android.apps.gmail.libraries.mailactivity.MailActivityGmail","windowStartMs":1796722217944,"scans":40,"statuses":{"query_child_unavail…
- [12-08 17:37:58]ℹ️ ❓ 规则未命中（com.facebook.katana）：40 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×30 · node_unavailable×5 · MatchTimeout×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.facebook.katana.activity.FbMainTabActivity","windowStartMs":1796722231662,"scans":40,"statuses":{"not_matched":30,"node_unavailable":5,"Match…
- [12-08 17:37:58]ℹ️ ❓ 规则未命中（com.kylin.read）：29 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×20 · MatchTimeout×9 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.pages.main.MainFragmentActivity","windowStartMs":1796722577382,"scans":29,"statuses":{"not_matched":20,"MatchTimeout":9},"groups"…

## 4. 异常与失败
- [12-08 17:08:22] 🔁 点击后广告疑似仍在（com.ss.android.ugc.livelite · 开屏广告-全局 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E1-93mww ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- 上次崩溃堆栈: 无

## 5. 统计摘要
- 详细窗口(120 条内): 执行动作 1 · 动作失败 0 · 匹配未命中汇总 24 · 记录共 120 条
- 失败原因链: 规则未参与评估 16 · 点击后广告疑似仍在 1 · 引擎闸门拦截 33
- 跳过结果链: 已确认广告消失 1 · 结果未确认 0（eventId 关联动作行）
- 匹配性能窗口(最近样本): 事件→动作 51/51(n=1) · 动作API耗时 109/109(n=1)（p50/p95, ms）
- 应用触发榜: 漫画人(com.ilike.cartoon) 6 次（动作执行口径，非确认跳过）
- 应用触发榜: 中信证券(com.zxscnew) 5 次（动作执行口径，非确认跳过）
- 应用触发榜: 携程旅行(ctrip.android.view) 2 次（动作执行口径，非确认跳过）
- 应用触发榜: 淘宝(com.taobao.taobao) 2 次（动作执行口径，非确认跳过）
- 应用触发榜: 應用程式商店(com.bbk.appstore) 2 次（动作执行口径，非确认跳过）

## 6. 日志说明
- 采集范围: 详细引擎日志表(上限 1200 条,本次取最近 120 条) + 触发记录表(上限 500 条,本次取 30 条) + 崩溃存档(≤20 份,非删除式读取)
- 统计口径: 「进程本次启动」计数为本次进程生命周期累计;「窗口」指本次上传所取日志条数范围;能耗口径与 7.15.14 一致(系数估算,非实测)
- 失败诊断链: 规则未参与评估(停用/不兼容/版本门槛/页面不适用) · 规则未命中(含首个未命中样本) · 动作失败(细分节点不可见/拒绝点击/手势缺失) · 点击后广告疑似仍在(代理信号) · 引擎闸门拦截
- 跳过结果状态机(v8.1.1): 动作成功后 8s 观察窗内——同规则不再命中或页面切换 → splash_dismissed；无后续证据 → result_unknown；同规则再次命中 → action_no_effect 链。同一 eventId 贯穿动作行与结果行
- 性能口径: p50/p95 为最近 64 个样本的分布，事件→动作为「事件到达→动作完成」粗口径（含排队），扫描→命中为单轮扫描内首个命中耗时
- 口径说明(v8.1.8): 「执行动作/触发/累计触发」= 动作执行成功，不等于广告确认消失；只有「已确认广告消失」才是确认口径（动作行与结果行经 eventId 关联）
- 脱敏说明: 手机号/身份证/邮箱/IPv4 在提交前后双层脱敏;屏幕内容不会上传;订阅与规则数据仅含包名/类名/选择器文本
