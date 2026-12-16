<!-- skip-ad-record:{"schema":2,"type":"engine-log","device":"cc588cba","model":"Redmi M2004J19C","android":"12","sdk":31,"ver":"2.1.20","code":91500,"ch":"72小时自动","at":"2026-12-16T10:04:17Z"} -->

## 0. 批次历史（本设备上传事务日志，最近 2 次）
| 时间 | 版本 | 动作 | 确认消失 | 未命中 | 失败 |
|---|---|---|---|---|---|
| 2026-12-16 18:04 | v2.1.20 | 0 | 0 | 18 | 0 |
| 2026-12-13 17:55 | v2.1.20 | 3 | 0 | 21 | 0 |

## 1. 基本环境
- 应用: 开屏卫士 v2.1.20 (91500) · 通道 gkd
- 设备: Redmi M2004J19C (lancelot), Android 12 (SDK 31)
- 上传设备号: cc588cba（安装内稳定随机标识，用于日志归并关联，非硬件标识）
- 引擎状态: 无障碍服务运行中
- 上传时前台应用: 
- 进程本次启动: 无障碍事件 6982 · 规则扫描 225 · 拦截总数(累计) 13
- 上传通道: 72小时自动
- 能耗估算: 1698 µWh（事件 6982×0.22 + 扫描 225×0.72，系数估算非实测）

## 2. 最新触发记录（最多 30 条）
- [12-16 07:47:30] 快手(com.smile.gifmaker) · 订阅#667 · 组[开屏广告-全局] · 规则0 · 结果未记录(旧版数据)
- [12-14 20:17:26] 迅雷(com.xunlei.downloadprovider) · 订阅#667 · 组[开屏广告] · 规则0 · 结果未记录(旧版数据)
- [12-14 19:54:50] 通知档案(net.difer.notiarch) · 订阅#667 · 组[更新提示-全局] · 规则0 · 结果未记录(旧版数据)
- [12-14 19:21:18] 智能服务(com.miui.systemAdSolution) · 订阅#667 · 组[开屏广告-全局] · 规则0 · 结果未记录(旧版数据)
- [12-14 19:19:20] 智能服务(com.miui.systemAdSolution) · 订阅#667 · 组[开屏广告-全局] · 规则0 · 结果未记录(旧版数据)
- [12-14 18:55:35] 智能服务(com.miui.systemAdSolution) · 订阅#667 · 组[开屏广告-全局] · 规则0 · 结果未记录(旧版数据)
- [12-14 18:48:17] 百度(com.baidu.searchbox) · 订阅#667 · 组[开屏广告-全局] · 规则0 · 结果未记录(旧版数据)
- [12-14 00:24:14] 快手(com.smile.gifmaker) · 订阅#667 · 组[开屏广告-全局] · 规则0 · 结果未记录(旧版数据)
- [12-13 18:14:23] 智能服务(com.miui.systemAdSolution) · 订阅#667 · 组[开屏广告-全局] · 规则0 · 结果未记录(旧版数据)
- [12-13 18:11:52] 智能服务(com.miui.systemAdSolution) · 订阅#667 · 组[开屏广告-全局] · 规则0 · 结果未记录(旧版数据)
- [12-13 17:45:53] 智能服务(com.miui.systemAdSolution) · 订阅#667 · 组[开屏广告-全局] · 规则0 · 结果未记录(旧版数据)
- [12-13 17:28:21] 智能服务(com.miui.systemAdSolution) · 订阅#667 · 组[开屏广告-全局] · 规则0 · 结果未记录(旧版数据)
- [12-13 17:26:20] 智能服务(com.miui.systemAdSolution) · 订阅#667 · 组[开屏广告-全局] · 规则0 · 结果未记录(旧版数据)

## 3. 详细执行记录（引擎日志最近 120 条，时间正序；表内保留最近 1200 条）
- [12-16 08:04:59]ℹ️ ❔ 跳过结果未确认（com.smile.gifmaker · 开屏广告-全局 · 规则）：观察窗内无后续评估证据（页面可能已切换但无规则活动）· E1-11f83 {"eventId":"E1-11f83","appId":"com.smile.gifmaker","activityId":"com.yxcorp.gifshow.HomeActivity","groupName":"开屏广告-全局","ruleName":"","evidence":"none","success…
- [12-16 08:05:12]ℹ️ ❓ 规则未命中（com.maxgames.stick）：108 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×43 · node_unavailable×65 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.unity3d.player.UnityPlayerActivity","windowStartMs":1797379499667,"scans":108,"statuses":{"not_matched":43,"node_unavailable":65},"groups":["…
- [12-16 08:05:20]ℹ️ ❓ 规则未命中（com.maxgames.stick）：125 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×56 · node_unavailable×69 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.unity3d.player.UnityPlayerActivity","windowStartMs":1797379512009,"scans":125,"statuses":{"not_matched":56,"node_unavailable":69},"groups":["…
- [12-16 08:05:28]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.maxgames.stick）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-16 08:06:29]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.maxgames.stick）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-16 08:07:30]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.maxgames.stick）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-16 08:08:32]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.maxgames.stick）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-16 08:09:33]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.maxgames.stick）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-16 08:11:00]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.maxgames.stick）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-16 08:12:00]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.maxgames.stick）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-16 08:13:00]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.maxgames.stick）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-16 08:14:02]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.maxgames.stick）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-16 08:15:06]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.maxgames.stick）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-16 08:15:25]ℹ️ 🧭 应用暂无规则（miui.systemui.plugin）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-16 08:16:14]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.maxgames.stick）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-16 08:17:15]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.maxgames.stick）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-16 08:18:28]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.maxgames.stick）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-16 08:19:38]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.maxgames.stick）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-16 08:20:41]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.maxgames.stick）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-16 08:22:00]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.maxgames.stick）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-16 08:23:07]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.maxgames.stick）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-16 08:23:32]ℹ️ 🧭 应用暂无规则（com.miui.securitycenter）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-16 08:23:33]ℹ️ 🧱 规则未参与评估（com.smile.gifmaker）：已停用组[全屏广告-红包弹窗/局部广告-首页左侧红包悬浮控件/功能类-推荐关注 等6组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告-红包弹窗","局部广告-首页左侧红包悬浮控件","功能类-推荐关注","评价提示","全屏广告-直播间广告","分段广告-信息流广告"],"versionFilteredRules":0,"activityFiltered…
- [12-16 08:23:44]ℹ️ ❓ 规则未命中（com.smile.gifmaker）：23 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×8 · node_unavailable×15 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1797380614015,"scans":23,"statuses":{"not_matched":8,"node_unavailable":15},"groups":["订阅667·开屏广…
- [12-16 08:23:50]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-16 08:25:00]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-16 08:25:19]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-16 09:01:27]ℹ️ 🧭 应用暂无规则（com.android.phone）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-16 09:02:12]ℹ️ 🧱 规则未参与评估（com.miui.gallery）：已停用组[功能类-删除时勾选[同时从云端删除]/功能类-流量同步自动点击[继续同步]/其他-图片保存成功弹窗] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-删除时勾选[同时从云端删除]","功能类-流量同步自动点击[继续同步]","其他-图片保存成功弹窗"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-16 09:02:32]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-16 16:42:10]ℹ️ 🧭 应用暂无规则（com.miui.securitycenter）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-16 16:42:11]ℹ️ 🧱 规则未参与评估（com.smile.gifmaker）：已停用组[全屏广告-红包弹窗/局部广告-首页左侧红包悬浮控件/功能类-推荐关注 等6组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告-红包弹窗","局部广告-首页左侧红包悬浮控件","功能类-推荐关注","评价提示","全屏广告-直播间广告","分段广告-信息流广告"],"versionFilteredRules":0,"activityFiltered…
- [12-16 16:42:11]ℹ️ ❓ 规则未命中（com.smile.gifmaker）：10 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · query_child_unavailable×1 · MatchTimeout×9 ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1797380624768,"scans":10,"statuses":{"query_child_unavailable":1,"MatchTimeout":9},"groups":["订阅…
- [12-16 16:42:20]ℹ️ ❓ 规则未命中（com.smile.gifmaker）：24 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×9 · node_unavailable×15 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1797410531839,"scans":24,"statuses":{"not_matched":9,"node_unavailable":15},"groups":["订阅667·开屏广…
- [12-16 16:42:21]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-16 16:46:46]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-16 16:48:00]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-16 16:48:15]ℹ️ 🧭 应用暂无规则（com.sohu.inputmethod.sogou.xiaomi）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-16 16:48:15]ℹ️ ❓ 规则未命中（com.smile.gifmaker）：29 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×9 · node_unavailable×13 · MatchTimeout×7 · 样本[规则1] ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1797410540015,"scans":29,"statuses":{"not_matched":9,"node_unavailable":13,"MatchTimeout":7},"gr…
- [12-16 16:48:24]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-16 16:48:26]ℹ️ ❓ 规则未命中（com.maxgames.stick）：35 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · node_unavailable×10 · not_matched×20 · MatchTimeout×5 ——上传日志可帮我们补规则 {"activityId":"com.unity3d.player.UnityPlayerActivity","windowStartMs":1797379520010,"scans":35,"statuses":{"node_unavailable":10,"not_matched":20,"MatchTimeout…
- [12-16 16:48:34]ℹ️ ❓ 规则未命中（com.maxgames.stick）：122 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×95 · node_unavailable×27 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.unity3d.player.UnityPlayerActivity","windowStartMs":1797410906222,"scans":122,"statuses":{"not_matched":95,"node_unavailable":27},"groups":["…
- [12-16 16:48:37]ℹ️ 🧭 应用暂无规则（miui.systemui.plugin）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-16 16:48:37]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.maxgames.stick）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-16 16:49:38]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.maxgames.stick）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-16 16:50:38]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.maxgames.stick）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-16 16:51:40]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.maxgames.stick）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-16 16:52:53]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.maxgames.stick）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-16 16:53:53]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.maxgames.stick）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-16 16:54:56]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.maxgames.stick）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-16 16:56:00]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.maxgames.stick）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-16 16:57:00]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.maxgames.stick）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-16 16:58:00]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.maxgames.stick）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-16 16:58:40]ℹ️ 🧭 应用暂无规则（miui.systemui.plugin）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-16 16:59:00]ℹ️ ❓ 规则未命中（com.maxgames.stick）：25 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · node_unavailable×5 · not_matched×17 · MatchTimeout×3 ——上传日志可帮我们补规则 {"activityId":"com.unity3d.player.UnityPlayerActivity","windowStartMs":1797410914624,"scans":25,"statuses":{"node_unavailable":5,"not_matched":17,"MatchTimeout"…
- [12-16 16:59:08]ℹ️ ❓ 规则未命中（com.maxgames.stick）：105 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×81 · node_unavailable×24 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.unity3d.player.UnityPlayerActivity","windowStartMs":1797411540064,"scans":105,"statuses":{"not_matched":81,"node_unavailable":24},"groups":["…
- [12-16 16:59:18]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.maxgames.stick）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-16 17:00:18]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.maxgames.stick）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-16 17:01:26]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.maxgames.stick）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-16 17:02:27]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.maxgames.stick）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-16 17:04:00]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.maxgames.stick）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-16 17:05:00]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.maxgames.stick）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-16 17:06:00]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.maxgames.stick）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-16 17:07:19]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.maxgames.stick）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-16 17:08:29]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.maxgames.stick）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-16 17:09:34]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.maxgames.stick）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-16 17:10:40]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.maxgames.stick）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-16 17:11:59]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.maxgames.stick）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-16 17:13:00]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.maxgames.stick）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-16 17:15:00]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.maxgames.stick）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-16 17:16:03]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.maxgames.stick）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-16 17:17:04]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.maxgames.stick）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-16 17:18:31]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.maxgames.stick）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-16 17:19:31]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.maxgames.stick）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-16 17:20:32]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.maxgames.stick）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-16 17:21:36]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.maxgames.stick）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-16 17:21:58]ℹ️ 🧭 应用暂无规则（com.miui.securitycenter）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-16 17:21:59]ℹ️ 🧱 规则未参与评估（com.smile.gifmaker）：已停用组[全屏广告-红包弹窗/局部广告-首页左侧红包悬浮控件/功能类-推荐关注 等6组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告-红包弹窗","局部广告-首页左侧红包悬浮控件","功能类-推荐关注","评价提示","全屏广告-直播间广告","分段广告-信息流广告"],"versionFilteredRules":0,"activityFiltered…
- [12-16 17:21:59]ℹ️ ❓ 规则未命中（com.smile.gifmaker）：18 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×18 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.plugin.search.SearchActivity","windowStartMs":1797410895408,"scans":18,"statuses":{"not_matched":18},"groups":["订阅667·开屏广告-全局","订阅667·…
- [12-16 17:22:01]ℹ️ 🧭 应用暂无规则（miui.systemui.plugin）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-16 17:22:08]ℹ️ ❓ 规则未命中（com.smile.gifmaker）：12 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×6 · node_unavailable×5 · query_child_unavailable×1 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1797412919669,"scans":12,"statuses":{"not_matched":6,"node_unavailable":5,"query_child_unavailab…
- [12-16 17:22:16]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-16 17:24:00]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-16 17:24:33]ℹ️ 🧭 应用暂无规则（com.sohu.inputmethod.sogou.xiaomi）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-16 17:26:18]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-16 17:30:18]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-16 17:31:44]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-16 17:31:59]ℹ️ 🧱 规则未参与评估（com.smile.gifmaker）：已停用组[全屏广告-红包弹窗/局部广告-首页左侧红包悬浮控件/功能类-推荐关注 等6组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告-红包弹窗","局部广告-首页左侧红包悬浮控件","功能类-推荐关注","评价提示","全屏广告-直播间广告","分段广告-信息流广告"],"versionFilteredRules":0,"activityFiltered…
- [12-16 17:33:31]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-16 17:34:34]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-16 17:38:57]ℹ️ 🧭 应用暂无规则（com.sohu.inputmethod.sogou.xiaomi）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-16 17:38:57]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-16 17:40:00]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-16 17:42:53]ℹ️ 🧱 规则未参与评估（com.smile.gifmaker）：已停用组[全屏广告-红包弹窗/局部广告-首页左侧红包悬浮控件/功能类-推荐关注 等6组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告-红包弹窗","局部广告-首页左侧红包悬浮控件","功能类-推荐关注","评价提示","全屏广告-直播间广告","分段广告-信息流广告"],"versionFilteredRules":0,"activityFiltered…
- [12-16 17:42:53]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-16 17:42:54]ℹ️ 🧭 应用暂无规则（com.miui.securitycenter）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-16 17:43:55]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-16 17:45:00]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-16 17:46:00]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-16 17:47:41]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-16 17:49:06]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-16 17:51:10]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-16 17:53:09]ℹ️ 🧱 规则未参与评估（com.smile.gifmaker）：已停用组[全屏广告-红包弹窗/局部广告-首页左侧红包悬浮控件/功能类-推荐关注 等6组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告-红包弹窗","局部广告-首页左侧红包悬浮控件","功能类-推荐关注","评价提示","全屏广告-直播间广告","分段广告-信息流广告"],"versionFilteredRules":0,"activityFiltered…
- [12-16 17:53:09]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-16 17:54:12]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-16 17:55:16]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-16 17:55:36]ℹ️ 🧭 应用暂无规则（com.miui.securitycenter）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-16 17:55:37]ℹ️ ❓ 规则未命中（com.smile.gifmaker）：36 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×22 · node_unavailable×5 · MatchTimeout×9 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1797412928627,"scans":36,"statuses":{"not_matched":22,"node_unavailable":5,"MatchTimeout":9},"gr…
- [12-16 17:55:50]ℹ️ ❓ 规则未命中（com.smile.gifmaker）：29 轮评估未命中（节流汇总：1 窗口同款 · 自 1797414937556） · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×14 · node_unavailable×15 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1797414937556,"scans":29,"statuses":{"not_matched":14,"node_unavailable":15},"groups":["订阅667·开屏…
- [12-16 17:56:44]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-16 17:57:04]ℹ️ 🧭 应用暂无规则（com.miui.weather2）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-16 17:58:21]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-16 18:00:29]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-16 18:00:29]ℹ️ 🧭 应用暂无规则（com.sohu.inputmethod.sogou.xiaomi）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-16 18:01:30]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-16 18:02:41]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-16 18:03:56]ℹ️ ❓ 规则未命中（com.smile.gifmaker）：15 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · node_unavailable×10 · MatchTimeout×5 ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1797415094964,"scans":15,"statuses":{"node_unavailable":10,"MatchTimeout":5},"groups":["订阅667·开屏…
- [12-16 18:04:04]ℹ️ ❓ 规则未命中（com.smile.gifmaker）：61 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×59 · query_child_unavailable×2 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.detail.PhotoDetailActivity","windowStartMs":1797415436120,"scans":61,"statuses":{"not_matched":59,"query_child_unavailable":2}…
- [12-16 18:04:17]ℹ️ ❓ 规则未命中（com.maxgames.stick）：30 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · node_unavailable×10 · not_matched×15 · MatchTimeout×5 ——上传日志可帮我们补规则 {"activityId":"com.unity3d.player.UnityPlayerActivity","windowStartMs":1797411548123,"scans":30,"statuses":{"node_unavailable":10,"not_matched":15,"MatchTimeout…
- [12-16 18:04:17]ℹ️ ❓ 规则未命中（com.smile.gifmaker）：16 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×9 · MatchTimeout×7 · 样本[规则2] ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.detail.PhotoDetailActivity","windowStartMs":1797415444130,"scans":16,"statuses":{"not_matched":9,"MatchTimeout":7},"groups":["…

## 4. 异常与失败
（窗口内无警告/错误级记录）
- 上次崩溃堆栈: 无

## 5. 统计摘要
- 详细窗口(120 条内): 执行动作 0 · 动作失败 0 · 匹配未命中汇总 18 · 记录共 120 条
- 失败原因链: 规则未参与评估 10 · 点击后广告疑似仍在 0 · 引擎闸门拦截 76
- 跳过结果链: 已确认广告消失 0 · 结果未确认 1（eventId 关联动作行）
- 匹配性能窗口(最近样本): 事件→动作 1/1(n=1) · 动作API耗时 40/40(n=1)（p50/p95, ms）
- 应用触发榜: 智能服务(com.miui.systemAdSolution) 8 次（动作执行口径，非确认跳过）
- 应用触发榜: 快手(com.smile.gifmaker) 2 次（动作执行口径，非确认跳过）
- 应用触发榜: 迅雷(com.xunlei.downloadprovider) 1 次（动作执行口径，非确认跳过）
- 应用触发榜: 通知档案(net.difer.notiarch) 1 次（动作执行口径，非确认跳过）
- 应用触发榜: 百度(com.baidu.searchbox) 1 次（动作执行口径，非确认跳过）

## 6. 日志说明
- 采集范围: 详细引擎日志表(上限 1200 条,本次取最近 120 条) + 触发记录表(上限 500 条,本次取 30 条) + 崩溃存档(≤20 份,非删除式读取)
- 统计口径: 「进程本次启动」计数为本次进程生命周期累计;「窗口」指本次上传所取日志条数范围;能耗口径与 7.15.14 一致(系数估算,非实测)
- 失败诊断链: 规则未参与评估(停用/不兼容/版本门槛/页面不适用) · 规则未命中(含首个未命中样本) · 动作失败(细分节点不可见/拒绝点击/手势缺失) · 点击后广告疑似仍在(代理信号) · 引擎闸门拦截
- 跳过结果状态机(v8.1.1): 动作成功后 8s 观察窗内——同规则不再命中或页面切换 → splash_dismissed；无后续证据 → result_unknown；同规则再次命中 → action_no_effect 链。同一 eventId 贯穿动作行与结果行
- 性能口径: p50/p95 为最近 64 个样本的分布，事件→动作为「事件到达→动作完成」粗口径（含排队），扫描→命中为单轮扫描内首个命中耗时
- 口径说明(v8.1.8): 「执行动作/触发/累计触发」= 动作执行成功，不等于广告确认消失；只有「已确认广告消失」才是确认口径（动作行与结果行经 eventId 关联）
- 脱敏说明: 手机号/身份证/邮箱/IPv4 在提交前后双层脱敏;屏幕内容不会上传;订阅与规则数据仅含包名/类名/选择器文本
