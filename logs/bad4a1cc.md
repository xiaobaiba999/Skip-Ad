<!-- skip-ad-record:{"schema":2,"type":"engine-log","device":"bad4a1cc","model":"vivo V2531A","android":"16","sdk":36,"ver":"2.1.47","code":97900,"ch":"72小时自动","at":"2026-12-22T21:36:49Z"} -->

## 0. 批次历史（本设备上传事务日志，最近 2 次）
| 时间 | 版本 | 动作 | 确认消失 | 未命中 | 失败 |
|---|---|---|---|---|---|
| 2026-12-23 05:36 | v2.1.47 | 1 | 1 | 33 | 0 |
| 2026-12-19 23:53 | v2.1.47 | 2 | 2 | 37 | 0 |

## 1. 基本环境
- 应用: 开屏卫士 v2.1.47 (97900) · 通道 gkd
- 设备: vivo V2531A (PD2531), Android 16 (SDK 36)
- 上传设备号: bad4a1cc（安装内稳定随机标识，用于日志归并关联，非硬件标识）
- 引擎状态: 无障碍服务运行中
- 上传时前台应用: 
- 进程本次启动: 无障碍事件 45781 · 规则扫描 10125 · 拦截总数(累计) 4
- 上传通道: 72小时自动
- 能耗估算: 17361 µWh（事件 45781×0.22 + 扫描 10125×0.72，系数估算非实测）

## 2. 最新触发记录（最多 30 条）
- [12-22 20:52:41] ⚡ 执行动作（盼之账号 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/root/fresh/361ms {"kind":"action_performed","message":"⚡ 执行动作（盼之账号 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/root/fresh/361ms","actionType":"clickNode","result":true,"durationMs":95,… · ✅已确认广告消失
- [12-22 17:34:10] 替身计时器(com.script.ujczfl) · 订阅#667 · 组[开屏广告-全局] · 规则0 · 结果未记录(旧版数据)
- [12-19 23:24:07] 软天空(com.rtk.app) · 订阅#667 · 组[开屏广告-全局] · 规则0 · 结果未记录(旧版数据)
- [12-19 23:21:18] 软天空(com.rtk.app) · 订阅#667 · 组[开屏广告-全局] · 规则0 · 结果未记录(旧版数据)

## 3. 详细执行记录（引擎日志最近 120 条，时间正序；表内保留最近 1200 条）
- [12-22 20:22:08]ℹ️ 🧭 应用暂无规则（com.vivo.upslide）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-22 20:22:11]ℹ️ ❓ 规则未命中（com.smile.gifmaker）：15 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×7 · MatchTimeout×8 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1797942120981,"scans":15,"statuses":{"not_matched":7,"MatchTimeout":8},"groups":["订阅667·开屏广告-全局"…
- [12-22 20:22:19]ℹ️ ❓ 规则未命中（com.smile.gifmaker）：128 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×128 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1797942131306,"scans":128,"statuses":{"not_matched":128},"groups":["订阅667·开屏广告-全局","订阅667·更新提示-全…
- [12-22 20:23:02]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 20:23:53]ℹ️ 🧭 应用暂无规则（com.vivo.ai.ime）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-22 20:24:03]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 20:25:03]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 20:26:03]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 20:27:04]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 20:28:04]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 20:28:29]ℹ️ ❓ 规则未命中（com.smile.gifmaker）：24 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×13 · query_child_unavailable×2 · MatchTimeout×9 · 样本[规则1] ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1797942455996,"scans":24,"statuses":{"not_matched":13,"query_child_unavailable":2,"MatchTimeout"…
- [12-22 20:28:36]ℹ️ 🧱 规则未参与评估（com.smile.gifmaker）：已停用组[全屏广告-红包弹窗/局部广告-首页左侧红包悬浮控件/功能类-推荐关注 等6组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告-红包弹窗","局部广告-首页左侧红包悬浮控件","功能类-推荐关注","评价提示","全屏广告-直播间广告","分段广告-信息流广告"],"versionFilteredRules":0,"activityFiltered…
- [12-22 20:28:40]ℹ️ 🧱 规则未参与评估（com.tencent.mm）：已停用组[分段广告-朋友圈广告/功能类-微信设备快捷登录/功能类-自动授权登录 等45组] · 当前页面(ChattingMainUI)不适用规则 17 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-朋友圈广告","功能类-微信设备快捷登录","功能类-自动授权登录","功能类-微信读书网页版扫码登录自动授权","功能类-自动领取红包","功能类-自动[关闭]已抢完的红包","功能类-自动[选中]发送原图","功能类-…
- [12-22 20:29:03]ℹ️ 🧭 应用暂无规则（com.vivo.systemuiplugin）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-22 20:29:25]ℹ️ 🧭 应用暂无规则（com.vivo.hiboard）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-22 20:29:33]ℹ️ ❓ 规则未命中（com.smile.gifmaker）：86 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×86 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1797942509265,"scans":86,"statuses":{"not_matched":86},"groups":["订阅667·开屏广告-全局","订阅667·更新提示-全局"…
- [12-22 20:29:39]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 20:30:40]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 20:31:02]ℹ️ ❓ 规则未命中（com.smile.gifmaker）：85 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×80 · MatchTimeout×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1797942573559,"scans":85,"statuses":{"not_matched":80,"MatchTimeout":5},"groups":["订阅667·开屏广告-全局…
- [12-22 20:31:10]ℹ️ ❓ 规则未命中（com.smile.gifmaker）：110 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×108 · query_child_unavailable×2 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1797942662909,"scans":110,"statuses":{"not_matched":108,"query_child_unavailable":2},"groups":["…
- [12-22 20:31:41]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 20:32:21]ℹ️ 🧭 应用暂无规则（com.vivo.upslide）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-22 20:32:41]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 20:33:41]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 20:34:32]ℹ️ ❓ 规则未命中（com.smile.gifmaker）：29 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · query_child_unavailable×4 · not_matched×25 · 样本[规则2] ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1797942830732,"scans":29,"statuses":{"query_child_unavailable":4,"not_matched":25},"groups":["订阅…
- [12-22 20:34:40]ℹ️ ❓ 规则未命中（com.smile.gifmaker）：138 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×138 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1797942872270,"scans":138,"statuses":{"not_matched":138},"groups":["订阅667·开屏广告-全局","订阅667·更新提示-全…
- [12-22 20:34:41]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 20:35:34]ℹ️ ❓ 规则未命中（com.smile.gifmaker）：5 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · MatchTimeout×5 ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1797942880771,"scans":5,"statuses":{"MatchTimeout":5},"groups":["订阅667·开屏广告-全局","订阅667·更新提示-全局",…
- [12-22 20:35:42]ℹ️ ❓ 规则未命中（com.smile.gifmaker）：84 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×84 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1797942934010,"scans":84,"statuses":{"not_matched":84},"groups":["订阅667·开屏广告-全局","订阅667·更新提示-全局"…
- [12-22 20:35:43]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 20:36:44]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 20:37:44]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 20:38:45]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 20:39:45]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 20:40:45]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 20:41:45]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 20:42:02]ℹ️ 🧱 规则未参与评估（com.smile.gifmaker）：已停用组[全屏广告-红包弹窗/局部广告-首页左侧红包悬浮控件/功能类-推荐关注 等6组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告-红包弹窗","局部广告-首页左侧红包悬浮控件","功能类-推荐关注","评价提示","全屏广告-直播间广告","分段广告-信息流广告"],"versionFilteredRules":0,"activityFiltered…
- [12-22 20:42:40]ℹ️ 🧭 应用暂无规则（com.vivo.upslide）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-22 20:42:46]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 20:43:42]ℹ️ ❓ 规则未命中（com.smile.gifmaker）：20 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×11 · MatchTimeout×9 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1797942942272,"scans":20,"statuses":{"not_matched":11,"MatchTimeout":9},"groups":["订阅667·开屏广告-全局…
- [12-22 20:43:50]ℹ️ ❓ 规则未命中（com.smile.gifmaker）：123 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×123 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1797943422003,"scans":123,"statuses":{"not_matched":123},"groups":["订阅667·开屏广告-全局","订阅667·更新提示-全…
- [12-22 20:43:51]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 20:44:38]ℹ️ ❓ 规则未命中（com.smile.gifmaker）：10 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · query_child_unavailable×1 · MatchTimeout×9 ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1797943454681,"scans":10,"statuses":{"query_child_unavailable":1,"MatchTimeout":9},"groups":["订阅…
- [12-22 20:44:46]ℹ️ ❓ 规则未命中（com.smile.gifmaker）：133 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×133 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1797943478288,"scans":133,"statuses":{"not_matched":133},"groups":["订阅667·开屏广告-全局","订阅667·更新提示-全…
- [12-22 20:44:51]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 20:45:52]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 20:46:41]ℹ️ 🧭 应用暂无规则（com.vivo.systemuiplugin）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-22 20:46:53]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 20:47:15]ℹ️ ❓ 规则未命中（com.smile.gifmaker）：22 轮评估未命中 · 组[订阅667·更新提示-全局 / 订阅667·青少年模式-全局 / 订阅667·开屏广告-全局] · not_matched×17 · MatchTimeout×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1797943486314,"scans":22,"statuses":{"not_matched":17,"MatchTimeout":5},"groups":["订阅667·更新提示-全局…
- [12-22 20:47:24]ℹ️ ❓ 规则未命中（com.smile.gifmaker）：146 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×146 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1797943635998,"scans":146,"statuses":{"not_matched":146},"groups":["订阅667·开屏广告-全局","订阅667·更新提示-全…
- [12-22 20:47:53]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 20:48:53]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 20:49:53]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 20:51:04]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 20:51:45]ℹ️ ❓ 规则未命中（com.smile.gifmaker）：41 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · query_child_unavailable×7 · not_matched×34 · 样本[规则2] ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1797943897733,"scans":41,"statuses":{"query_child_unavailable":7,"not_matched":34},"groups":["订阅…
- [12-22 20:52:04]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 20:52:28]ℹ️ 🧱 规则未参与评估（com.smile.gifmaker）：已停用组[全屏广告-红包弹窗/局部广告-首页左侧红包悬浮控件/功能类-推荐关注 等6组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告-红包弹窗","局部广告-首页左侧红包悬浮控件","功能类-推荐关注","评价提示","全屏广告-直播间广告","分段广告-信息流广告"],"versionFilteredRules":0,"activityFiltered…
- [12-22 20:52:33]ℹ️ 🧭 应用暂无规则（com.vivo.puresearch）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-22 20:52:41]ℹ️ 🧭 应用暂无规则（com.vivo.upslide）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-22 20:52:41]ℹ️ ⚡ 执行动作（盼之账号 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/root/fresh/361ms {"kind":"action_performed","message":"⚡ 执行动作（盼之账号 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/root/fresh/361ms","actionType":"clickNode","result":true,"durationMs":95,…
- [12-22 20:52:50]ℹ️ ✅ 跳过结果确认（com.pzds.pzds · 开屏广告-全局 · 规则）：目标消失+页面切换 · 8401ms 内取得证据 · E2-83osc {"eventId":"E2-83osc","appId":"com.pzds.pzds","activityId":"com.pzds.launch.ui.launch.LaunchActivity","groupName":"开屏广告-全局","ruleName":"","evidence":"目标消失+页面切换"…
- [12-22 20:52:51]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.pzds.pzds）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 20:52:53]ℹ️ 🧭 应用暂无规则（com.vivo.hiboard）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-22 20:53:03]ℹ️ ❓ 规则未命中（com.pzds.pzds）：101 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×93 · query_child_unavailable×2 · node_unavailable×6 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.pzds.other.ui.activity.web.PZH5Activity","windowStartMs":1797943975758,"scans":101,"statuses":{"not_matched":93,"query_child_unavailable":2,"…
- [12-22 20:53:51]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.pzds.pzds）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 20:54:11]ℹ️ ❓ 规则未命中（com.smile.gifmaker）：19 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×14 · MatchTimeout×5 · 样本[规则1] ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1797943905743,"scans":19,"statuses":{"not_matched":14,"MatchTimeout":5},"groups":["订阅667·开屏广告-全局…
- [12-22 20:54:19]ℹ️ ❓ 规则未命中（com.smile.gifmaker）：7 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×7 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1797944051030,"scans":7,"statuses":{"not_matched":7},"groups":["订阅667·开屏广告-全局","订阅667·更新提示-全局","…
- [12-22 20:54:22]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 20:55:08]ℹ️ ❓ 规则未命中（com.smile.gifmaker）：20 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · node_unavailable×15 · MatchTimeout×5 ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1797944059580,"scans":20,"statuses":{"node_unavailable":15,"MatchTimeout":5},"groups":["订阅667·开屏…
- [12-22 20:55:16]ℹ️ ❓ 规则未命中（com.smile.gifmaker）：76 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×76 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1797944108567,"scans":76,"statuses":{"not_matched":76},"groups":["订阅667·开屏广告-全局","订阅667·更新提示-全局"…
- [12-22 20:55:22]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 20:55:59]ℹ️ ❓ 规则未命中（com.smile.gifmaker）：20 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×6 · node_unavailable×9 · MatchTimeout×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1797944116958,"scans":20,"statuses":{"not_matched":6,"node_unavailable":9,"MatchTimeout":5},"gro…
- [12-22 20:56:08]ℹ️ ❓ 规则未命中（com.smile.gifmaker）：115 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×110 · node_unavailable×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1797944159867,"scans":115,"statuses":{"not_matched":110,"node_unavailable":5},"groups":["订阅667·开…
- [12-22 20:56:23]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 20:56:49]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-22 20:56:52]ℹ️ 🧭 应用暂无规则（com.vivo.nightpearl）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-22 20:56:52]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-22 21:01:58]ℹ️ 🧭 应用暂无规则（com.vivo.systemuiplugin）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-22 21:01:59]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-22 21:32:34]ℹ️ 🧭 应用暂无规则（com.vivo.systemuiplugin）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-22 21:32:35]ℹ️ 🧭 应用暂无规则（com.vivo.upslide）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-22 21:32:37]ℹ️ 🧭 应用暂无规则（com.vivo.daemonService）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-22 21:32:41]ℹ️ 🧭 应用暂无规则（com.vivo.weather）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-22 21:32:43]ℹ️ 🧭 应用暂无规则（com.vivo.musicmixcard）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-22 21:32:55]ℹ️ 🧱 规则未参与评估（com.tencent.mm）：已停用组[分段广告-朋友圈广告/功能类-微信设备快捷登录/功能类-自动授权登录 等45组] · 当前页面(LauncherUI)不适用规则 17 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-朋友圈广告","功能类-微信设备快捷登录","功能类-自动授权登录","功能类-微信读书网页版扫码登录自动授权","功能类-自动领取红包","功能类-自动[关闭]已抢完的红包","功能类-自动[选中]发送原图","功能类-…
- [12-22 21:33:06]ℹ️ 🧭 应用暂无规则（com.vivo.ai.ime）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-22 21:34:38]ℹ️ 🧭 应用暂无规则（com.vivo.hiboard）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-22 21:34:41]ℹ️ 🧱 规则未参与评估（com.tencent.mobileqq）：已停用组[局部广告/分段广告/功能类-设备登录授权 等21组] · 当前页面(SplashActivity)不适用规则 1 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["局部广告","分段广告","功能类-设备登录授权","功能类-自动[勾选]同意协议","功能类-自动[勾选]原图","功能类-自动点击查看原图","更新提示","更新提示-消息页面-顶部","局部广告-聊天页面广告","局部广告-可…
- [12-22 21:34:49]ℹ️ ❓ 规则未命中（com.tencent.mobileqq）：139 轮评估未命中（节流汇总：4 窗口同款 · 自 1797938019112） · 组[订阅667·开屏广告] · not_matched×138 · node_unavailable×1 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.tencent.mobileqq.activity.SplashActivity","windowStartMs":1797938019112,"scans":139,"statuses":{"not_matched":138,"node_unavailable":1},"grou…
- [12-22 21:34:51]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.mobileqq）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 21:35:51]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.mobileqq）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 21:36:52]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.mobileqq）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 21:37:01]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-22 21:37:53]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.mobileqq）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 21:38:53]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.mobileqq）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 21:39:02]ℹ️ 🧱 规则未参与评估（com.android.BBKClock）：已停用组[功能类-自动关闭闹钟提示] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动关闭闹钟提示"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-22 21:39:53]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.mobileqq）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 21:40:06]ℹ️ 🧭 应用暂无规则（com.vivo.nightpearl）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-22 21:40:06]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-22 21:44:57]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-23 05:20:03]ℹ️ 🧱 规则未参与评估（com.android.BBKClock）：已停用组[功能类-自动关闭闹钟提示] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动关闭闹钟提示"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-23 05:20:03]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-23 05:20:04]ℹ️ 🧭 应用暂无规则（com.vivo.daemonService）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-23 05:23:02]ℹ️ 🧭 应用暂无规则（com.vivo.upslide）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-23 05:23:02]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-23 05:23:04]ℹ️ 🧭 应用暂无规则（com.vivo.systemuiplugin）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-23 05:23:10]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-23 05:23:11]ℹ️ 🧭 应用暂无规则（com.vivo.nightpearl）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-23 05:28:03]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-23 05:31:11]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-23 05:36:03]ℹ️ 🧱 规则未参与评估（com.android.BBKClock）：已停用组[功能类-自动关闭闹钟提示] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动关闭闹钟提示"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-23 05:36:03]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-23 05:36:49]ℹ️ ❓ 规则未命中（com.smile.gifmaker）：128 轮评估未命中（节流汇总：3 窗口同款 · 自 1797944168091） · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×114 · MatchTimeout×14 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1797944168091,"scans":128,"statuses":{"not_matched":114,"MatchTimeout":14},"groups":["订阅667·开屏广告…
- [12-23 05:36:49]ℹ️ ❓ 规则未命中（com.tencent.KiHan）：5 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · node_unavailable×4 · not_matched×1 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.tencent.KiHan.MainActivity","windowStartMs":1797933211730,"scans":5,"statuses":{"node_unavailable":4,"not_matched":1},"groups":["订阅667·开屏广告-全…
- [12-23 05:36:49]ℹ️ ❓ 规则未命中（com.tencent.mobileqq）：122 轮评估未命中（节流汇总：5 窗口同款 · 自 1797946489853） · 组[订阅667·开屏广告] · not_matched×122 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.tencent.mobileqq.activity.SplashActivity","windowStartMs":1797946489853,"scans":122,"statuses":{"not_matched":122},"groups":["订阅667·开屏广告"],"s…
- [12-23 05:36:49]ℹ️ ❓ 规则未命中（com.tencent.hunyuan.app.chat）：24 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×8 · query_child_unavailable×2 · MatchTimeout×14 · 样本[规则1] ——上传日志可帮我们补规则 {"activityId":"com.tencent.hunyuan.app.chat.home.v2.YBHomeActivityV2","windowStartMs":1797906075791,"scans":24,"statuses":{"not_matched":8,"query_child_unavaila…
- [12-23 05:36:49]ℹ️ ❓ 规则未命中（com.tencent.wework）：91 轮评估未命中（节流汇总：2 窗口同款 · 自 1797927551974） · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×86 · MatchTimeout×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.tencent.wework.launch.WwMainActivity","windowStartMs":1797927551974,"scans":91,"statuses":{"not_matched":86,"MatchTimeout":5},"groups":["订阅66…
- [12-23 05:36:49]ℹ️ ❓ 规则未命中（com.tencent.mm）：21 轮评估未命中 · 组[本地·分段广告-朋友圈广告] · not_matched×9 · PrerequisitePending×12 · 样本[①点击[广告]] ——上传日志可帮我们补规则 {"activityId":"com.tencent.mm.plugin.profile.ui.ContactInfoUI","windowStartMs":1797922704579,"scans":21,"statuses":{"not_matched":9,"PrerequisitePending":12},"g…
- [12-23 05:36:49]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme）：80 轮评估未命中（节流汇总：3 窗口同款 · 自 1797938060955） · 组[订阅667·开屏广告] · not_matched×80 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.main.MainActivity","windowStartMs":1797938060955,"scans":80,"statuses":{"not_matched":80},"groups":["订阅667·开屏广告"],"sampl…
- [12-23 05:36:49]ℹ️ ❓ 规则未命中（com.pzds.pzds）：23 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×18 · MatchTimeout×5 · 样本[规则2] ——上传日志可帮我们补规则 {"activityId":"com.pzds.other.ui.activity.web.PZH5Activity","windowStartMs":1797943983765,"scans":23,"statuses":{"not_matched":18,"MatchTimeout":5},"groups":["订…

## 4. 异常与失败
（窗口内无警告/错误级记录）
- 上次崩溃堆栈: 无

## 5. 统计摘要
- 详细窗口(120 条内): 执行动作 1 · 动作失败 0 · 匹配未命中汇总 33 · 记录共 120 条
- 失败原因链: 规则未参与评估 12 · 点击后广告疑似仍在 0 · 引擎闸门拦截 49
- 跳过结果链: 已确认广告消失 1 · 结果未确认 0（eventId 关联动作行）
- 匹配性能窗口(最近样本): 事件→动作 36/36(n=2) · 事件→首扫 9/800(n=64) · 动作API耗时 95/95(n=2)（p50/p95, ms）
- 检出通道窗口: 命中 n=2〔event 1 · root 1〕｜地板补偿派发 19220 次
- 应用触发榜: 软天空(com.rtk.app) 2 次（动作执行口径，非确认跳过）
- 应用触发榜: 盼之账号(com.pzds.pzds) 1 次（动作执行口径，非确认跳过）
- 应用触发榜: 替身计时器(com.script.ujczfl) 1 次（动作执行口径，非确认跳过）

## 6. 日志说明
- 采集范围: 详细引擎日志表(上限 1200 条,本次取最近 120 条) + 触发记录表(上限 500 条,本次取 30 条) + 崩溃存档(≤20 份,非删除式读取)
- 统计口径: 「进程本次启动」计数为本次进程生命周期累计;「窗口」指本次上传所取日志条数范围;能耗口径与 7.15.14 一致(系数估算,非实测)
- 失败诊断链: 规则未参与评估(停用/不兼容/版本门槛/页面不适用) · 规则未命中(含首个未命中样本) · 动作失败(细分节点不可见/拒绝点击/手势缺失) · 点击后广告疑似仍在(代理信号) · 引擎闸门拦截
- 跳过结果状态机(v8.1.1): 动作成功后 8s 观察窗内——同规则不再命中或页面切换 → splash_dismissed；无后续证据 → result_unknown；同规则再次命中 → action_no_effect 链。同一 eventId 贯穿动作行与结果行
- 性能口径: p50/p95 为最近 64 个样本的分布，事件→动作为「事件到达→动作完成」粗口径（含排队），扫描→命中为单轮扫描内首个命中耗时
- 口径说明(v8.1.8): 「执行动作/触发/累计触发」= 动作执行成功，不等于广告确认消失；只有「已确认广告消失」才是确认口径（动作行与结果行经 eventId 关联）
- 脱敏说明: 手机号/身份证/邮箱/IPv4 在提交前后双层脱敏;屏幕内容不会上传;订阅与规则数据仅含包名/类名/选择器文本
