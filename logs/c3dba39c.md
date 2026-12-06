<!-- skip-ad-record:{"schema":2,"type":"engine-log","device":"c3dba39c","model":"HONOR RMO-AN00","android":"13","sdk":33,"ver":"2.1.13","code":90800,"ch":"72小时自动","at":"2026-12-06T02:15:36Z"} -->

## 0. 批次历史（本设备上传事务日志，最近 1 次）
| 时间 | 版本 | 动作 | 确认消失 | 未命中 | 失败 |
|---|---|---|---|---|---|
| 2026-12-06 10:15 | v2.1.13 | 0 | 0 | 17 | 0 |

## 1. 基本环境
- 应用: 开屏卫士 v2.1.13 (90800) · 通道 gkd
- 设备: HONOR RMO-AN00 (HNRMO-Q), Android 13 (SDK 33)
- 上传设备号: c3dba39c（安装内稳定随机标识，用于日志归并关联，非硬件标识）
- 引擎状态: 无障碍服务运行中
- 上传时前台应用: 
- 进程本次启动: 无障碍事件 56 · 规则扫描 19 · 拦截总数(累计) 0
- 上传通道: 72小时自动

## 2. 最新触发记录（最多 30 条）
（暂无触发记录：引擎尚未成功执行任何规则——结合第 3 节匹配未命中汇总可定位原因）

## 3. 详细执行记录（引擎日志最近 120 条，时间正序；表内保留最近 1200 条）
- [12-05 09:20:59]ℹ️ 🧩 内嵌订阅已启用：id667的GKD订阅🚀（id=667 · 1014 款应用）
- [12-05 09:20:59]ℹ️ 🧩 内嵌订阅已启用：奥怪的GKD订阅（id=86 · 72 款应用）
- [12-05 09:20:59]ℹ️ 🧩 规则源就绪：2 个内嵌订阅已启用，规则引擎进入监听
- [12-05 09:20:59]ℹ️ 📦 厂商预装应用补充规则已合入本地订阅（批次 v1）：新增 4 款：com.hihonor.cloudmusic、com.hihonor.youku.video、com.hihonor.health、cn.longniu.pages——可在订阅页查看或删除
- [12-05 09:20:59]ℹ️ 🔔 发现新版本 v2.1.4（顶部横幅已提示，下载见「版本」页）
- [12-05 09:21:04]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-05 09:21:20]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-05 09:21:21]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-05 09:21:40]ℹ️ 🧭 应用暂无规则（com.hihonor.systemmanager）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-05 09:21:40]ℹ️ 🧱 规则未参与评估（com.hihonor.systemmanager）：已停用组[功能类-自动禁止应用跳转] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动禁止应用跳转"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-05 09:22:51]ℹ️ ❓ 规则未命中（com.android.packageinstaller）：157 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅86·开屏广告 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×119 · MatchDelay×2 · node_unavailable×36 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.android.packageinstaller.InstallStaging","windowStartMs":1796433763890,"scans":157,"statuses":{"not_matched":119,"MatchDelay":2,"node_unavail…
- [12-05 09:22:54]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-05 09:22:54]ℹ️ 🧩 规则源就绪：2 个内嵌订阅已启用，规则引擎进入监听
- [12-05 09:22:56]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-05 09:22:56]ℹ️ 🧱 规则未参与评估（com.hihonor.android.launcher）：已停用组[功能类-[不]添加小部件到桌面] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-[不]添加小部件到桌面"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-05 09:22:57]ℹ️ 🧭 应用暂无规则（com.hihonor.hiboard）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-05 09:23:07]ℹ️ 🔔 发现新版本 v2.1.5（顶部横幅已提示，下载见「版本」页）
- [12-05 09:23:31]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-05 09:24:04]ℹ️ 🧭 应用暂无规则（com.hihonor.android.totemweather）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-05 09:24:06]ℹ️ 🧭 应用暂无规则（com.honor.browser）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-05 09:24:33]ℹ️ ⚙️ 后台隐藏 → 开
- [12-05 09:26:04]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-05 09:26:04]ℹ️ 🧩 规则源就绪：2 个内嵌订阅已启用，规则引擎进入监听
- [12-05 09:26:10]ℹ️ 🔔 发现新版本 v2.1.8（顶部横幅已提示，下载见「版本」页）
- [12-05 09:26:32]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-05 09:26:32]ℹ️ 🧩 规则源就绪：2 个内嵌订阅已启用，规则引擎进入监听
- [12-05 09:27:15]ℹ️ 🧱 规则未参与评估（com.hihonor.android.launcher）：已停用组[功能类-[不]添加小部件到桌面] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-[不]添加小部件到桌面"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-05 09:27:17]ℹ️ 🧭 应用暂无规则（com.hihonor.android.totemweather）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-05 09:27:17]ℹ️ 🧭 应用暂无规则（com.honor.browser）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-05 09:29:24]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-05 09:33:11]ℹ️ 🧭 应用暂无规则（com.baidu.input_hihonor）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-05 09:37:39]ℹ️ ❓ 规则未命中（com.luna.music）：9 轮评估未命中 · 组[订阅86·开屏广告 / 订阅667·青少年模式-全局] · not_matched×8 · MatchDelay×1 · 样本[快速查询] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.excitingvideo.ExcitingVideoActivity","windowStartMs":1796434392417,"scans":9,"statuses":{"not_matched":8,"MatchDelay":1},"groups":…
- [12-05 09:37:39]ℹ️ 🧱 规则未参与评估（com.luna.music）：已停用组[更新提示/全屏广告-VIP弹窗/功能类-全自动看广告领VIP 等10组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["更新提示","全屏广告-VIP弹窗","功能类-全自动看广告领VIP","功能类-看广告自动[静音]","评价提示-评分弹窗","局部广告-悬浮窗广告","其他-关闭[更多直播]推荐","功能类-全自动看广告领VIP_单日","局部…
- [12-05 09:40:59]ℹ️ 🧭 应用暂无规则（com.hihonor.aod）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-05 09:40:59]ℹ️ 🧱 规则未参与评估（com.hihonor.android.launcher）：已停用组[功能类-[不]添加小部件到桌面] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-[不]添加小部件到桌面"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-05 09:43:52]ℹ️ ❓ 规则未命中（ansheng.wodiandiandian）：63 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅86·开屏广告 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×47 · MatchDelay×2 · node_unavailable×14 · 样本[规则0] ——上传日志可帮我们补规则 {"windowStartMs":1796434860188,"scans":63,"statuses":{"not_matched":47,"MatchDelay":2,"node_unavailable":14},"groups":["订阅667·开屏广告-全局","订阅86·开屏广告","订阅667·更新提示-全…
- [12-05 09:43:52]ℹ️ 🧭 应用暂无规则（com.hihonor.magicvoice）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-05 09:43:52]ℹ️ 🧭 应用暂无规则（com.hihonor.hiboard）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-05 09:44:00]ℹ️ ❓ 规则未命中（ansheng.wodiandiandian）：212 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅86·开屏广告 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · MatchTimeout×9 · not_matched×173 · MatchDelay×2 · node_unavailable×25 · query_child_unavail {"windowStartMs":1796435032038,"scans":212,"statuses":{"MatchTimeout":9,"not_matched":173,"MatchDelay":2,"node_unavailable":25,"query_child_unavailable":3},"gro…
- [12-05 09:45:13]ℹ️ ❓ 规则未命中（ansheng.wodiandiandian）：29 轮评估未命中 · 组[订阅667·更新提示-全局 / 订阅667·青少年模式-全局 / 订阅667·开屏广告-全局 / 订阅86·开屏广告] · not_matched×29 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"ansheng.wodiandiandian.MainActivity","windowStartMs":1796435040052,"scans":29,"statuses":{"not_matched":29},"groups":["订阅667·更新提示-全局","订阅667·青少年模…
- [12-05 09:45:13]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-05 09:45:18]ℹ️ ❓ 规则未命中（com.luna.music）：48 轮评估未命中 · 组[订阅86·开屏广告 / 订阅667·青少年模式-全局 / 订阅667·开屏广告] · MatchTimeout×1 · Ready×3 · MatchDelay×2 · node_unavailable×4 · not_matched×35 · query_child_unavailable×3 · 样本[规则0] ——上 {"activityId":"com.ss.android.excitingvideo.ExcitingVideoActivity","windowStartMs":1796434659010,"scans":48,"statuses":{"MatchTimeout":1,"Ready":3,"MatchDelay":…
- [12-05 09:45:21]ℹ️ 🧭 应用暂无规则（com.hihonor.android.totemweather）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-05 09:47:19]ℹ️ ❓ 规则未命中（com.luna.music）：1 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×1 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.excitingvideo.ExcitingVideoActivity","windowStartMs":1796435118431,"scans":1,"statuses":{"not_matched":1},"groups":["订阅667·开屏广告"],…
- [12-05 09:52:59]ℹ️ ❓ 规则未命中（com.luna.music）：19 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×19 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.excitingvideo.ExcitingVideoActivity","windowStartMs":1796435239387,"scans":19,"statuses":{"not_matched":19},"groups":["订阅667·开屏广告"…
- [12-05 09:52:59]ℹ️ 🧭 应用暂无规则（com.hihonor.aod）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-05 10:00:12]ℹ️ ❓ 规则未命中（com.luna.music）：6 轮评估未命中 · 组[订阅667·开屏广告] · query_child_unavailable×1 · MatchTimeout×2 · not_matched×3 ——上传日志可帮我们补规则 {"activityId":"com.ss.android.excitingvideo.ExcitingVideoActivity","windowStartMs":1796435579559,"scans":6,"statuses":{"query_child_unavailable":1,"MatchTimeout…
- [12-05 10:00:12]ℹ️ ❓ 规则未命中（com.luna.music）：2 轮评估未命中 · 组[订阅667·开屏广告] · MatchTimeout×2 ——上传日志可帮我们补规则 {"activityId":"com.ss.android.excitingvideo.ExcitingVideoActivity","windowStartMs":1796436012045,"scans":2,"statuses":{"MatchTimeout":2},"groups":["订阅667·开屏广告"]…
- [12-05 10:00:12]ℹ️ ❓ 规则未命中（ansheng.wodiandiandian）：9 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅86·开屏广告 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · MatchTimeout×9 ——上传日志可帮我们补规则 {"activityId":"ansheng.wodiandiandian.MainActivity","windowStartMs":1796435113389,"scans":9,"statuses":{"MatchTimeout":9},"groups":["订阅667·开屏广告-全局","订阅86·开屏广告",…
- [12-05 10:00:12]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.luna.music）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-05 10:04:13]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.luna.music）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-05 10:08:44]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.luna.music）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-05 10:14:58]ℹ️ 🧱 规则未参与评估（com.luna.music）：已停用组[更新提示/全屏广告-VIP弹窗/功能类-全自动看广告领VIP 等10组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["更新提示","全屏广告-VIP弹窗","功能类-全自动看广告领VIP","功能类-看广告自动[静音]","评价提示-评分弹窗","局部广告-悬浮窗广告","其他-关闭[更多直播]推荐","功能类-全自动看广告领VIP_单日","局部…
- [12-05 10:14:58]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.luna.music）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-05 10:18:20]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.luna.music）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-05 14:27:35]ℹ️ 🧭 应用暂无规则（com.hihonor.hiboard）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-05 14:27:43]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.luna.music）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-05 14:27:45]ℹ️ 🧱 规则未参与评估（com.luna.music）：已停用组[更新提示/全屏广告-VIP弹窗/功能类-全自动看广告领VIP 等10组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["更新提示","全屏广告-VIP弹窗","功能类-全自动看广告领VIP","功能类-看广告自动[静音]","评价提示-评分弹窗","局部广告-悬浮窗广告","其他-关闭[更多直播]推荐","功能类-全自动看广告领VIP_单日","局部…
- [12-05 14:27:56]ℹ️ 🧭 应用暂无规则（com.baidu.input_hihonor）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-05 14:28:01]ℹ️ ❓ 规则未命中（com.luna.music）：10 轮评估未命中 · 组[订阅667·开屏广告] · node_unavailable×8 · not_matched×2 ——上传日志可帮我们补规则 {"activityId":"com.luna.biz.main.main.MainActivity","windowStartMs":1796452053003,"scans":10,"statuses":{"node_unavailable":8,"not_matched":2},"groups":["订阅667·…
- [12-05 14:32:39]ℹ️ ❓ 规则未命中（com.luna.music）：22 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×19 · node_unavailable×3 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.excitingvideo.ExcitingVideoActivity","windowStartMs":1796452081822,"scans":22,"statuses":{"not_matched":19,"node_unavailable":3},"…
- [12-05 14:32:39]ℹ️ ❓ 规则未命中（ansheng.wodiandiandian）：114 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅86·开屏广告 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×73 · MatchDelay×2 · node_unavailable×39 · 样本[规则0] ——上传日志可帮我们补规则 {"windowStartMs":1796452074177,"scans":114,"statuses":{"not_matched":73,"MatchDelay":2,"node_unavailable":39},"groups":["订阅667·开屏广告-全局","订阅86·开屏广告","订阅667·更新提示-…
- [12-05 14:40:36]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.luna.music）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-05 14:46:16]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.luna.music）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-05 14:54:12]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.luna.music）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-05 15:23:56]ℹ️ 🧩 规则源就绪：2 个内嵌订阅已启用，规则引擎进入监听
- [12-05 15:24:01]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-05 15:24:02]ℹ️ 🔔 发现新版本 v2.1.10（顶部横幅已提示，下载见「版本」页）
- [12-05 15:24:10]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-05 15:24:11]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-05 15:24:11]ℹ️ 🧭 应用暂无规则（com.hihonor.hiboard）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-05 15:24:45]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-05 15:24:45]ℹ️ 🧩 规则源就绪：2 个内嵌订阅已启用，规则引擎进入监听
- [12-05 15:24:46]ℹ️ 🧱 规则未参与评估（com.hihonor.android.launcher）：已停用组[功能类-[不]添加小部件到桌面] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-[不]添加小部件到桌面"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-05 15:25:04]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-05 15:25:04]ℹ️ 🧭 应用暂无规则（com.hihonor.aod）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-06 08:59:42]ℹ️ 🧭 应用暂无规则（com.hihonor.aod）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-06 08:59:42]ℹ️ 🧭 应用暂无规则（com.hihonor.hiboard）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-06 08:59:42]ℹ️ 🧭 应用暂无规则（com.hihonor.android.totemweather）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-06 08:59:42]ℹ️ 🧱 规则未参与评估（com.hihonor.appmarket）：已停用组[全屏广告-弹窗广告/局部广告-悬浮窗小广告/权限提示-通知权限 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告-弹窗广告","局部广告-悬浮窗小广告","权限提示-通知权限","通知提示-个性化内容推荐提示","功能类-自动[查看更多]应用更新"],"versionFilteredRules":0,"activityFiltered…
- [12-06 08:59:42]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-06 09:00:17]ℹ️ 🔔 发现新版本 v2.1.13（顶部横幅已提示，下载见「版本」页）
- [12-06 09:00:44]ℹ️ ❓ 规则未命中（com.android.packageinstaller）：155 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅86·开屏广告 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×122 · MatchDelay×2 · node_unavailable×31 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.android.packageinstaller.InstallStaging","windowStartMs":1796518836562,"scans":155,"statuses":{"not_matched":122,"MatchDelay":2,"node_unavail…
- [12-06 09:00:49]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-06 09:00:49]ℹ️ 🧩 规则源就绪：2 个内嵌订阅已启用，规则引擎进入监听
- [12-06 09:00:49]ℹ️ 📦 厂商预装应用补充规则已合入本地订阅（批次 v2）：新增 2 款：com.chuange.youjia、com.yxl.medicinemanager；跳过 4 款（已有同名规则组，不覆盖）——可在订阅页查看或删除
- [12-06 09:00:52]ℹ️ 🧱 规则未参与评估（com.hihonor.android.launcher）：已停用组[功能类-[不]添加小部件到桌面] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-[不]添加小部件到桌面"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-06 09:00:55]ℹ️ 🧭 应用暂无规则（com.hihonor.hiboard）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-06 09:01:01]ℹ️ 🧱 规则未参与评估（com.dragon.read）：已停用组[更新提示/局部广告-首页右侧悬浮广告/全屏广告 等15组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["更新提示","局部广告-首页右侧悬浮广告","全屏广告","全屏广告-阅读页面关注作者弹窗","分段广告-阅读页面广告","评价提示-请求好评弹窗","权限提示-通知权限","功能类-误入直播后自动[退出]","功能类-看广告自动领…
- [12-06 09:24:54]ℹ️ ❓ 规则未命中（com.dragon.read）：94 轮评估未命中 · 组[订阅667·开屏广告 / 订阅86·开屏广告 / 订阅667·青少年模式-全局] · not_matched×74 · MatchDelay×3 · node_unavailable×17 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.pages.main.MainFragmentActivity","windowStartMs":1796518861547,"scans":94,"statuses":{"not_matched":74,"MatchDelay":3,"node_unava…
- [12-06 09:24:54]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.dragon.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-06 09:24:54]ℹ️ 🧱 规则未参与评估（com.dragon.read）：已停用组[更新提示/局部广告-首页右侧悬浮广告/全屏广告 等15组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["更新提示","局部广告-首页右侧悬浮广告","全屏广告","全屏广告-阅读页面关注作者弹窗","分段广告-阅读页面广告","评价提示-请求好评弹窗","权限提示-通知权限","功能类-误入直播后自动[退出]","功能类-看广告自动领…
- [12-06 10:15:36]ℹ️ ❓ 规则未命中（com.dragon.read）：6 轮评估未命中 · 组[订阅667·开屏广告 / 订阅86·开屏广告 / 订阅667·青少年模式-全局] · MatchTimeout×6 ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.pages.main.MainFragmentActivity","windowStartMs":1796520294708,"scans":6,"statuses":{"MatchTimeout":6},"groups":["订阅667·开屏广告","订阅…

## 4. 异常与失败
（窗口内无警告/错误级记录）
- 上次崩溃堆栈: 无

## 5. 统计摘要
- 详细窗口(120 条内): 执行动作 0 · 动作失败 0 · 匹配未命中汇总 17 · 记录共 93 条
- 失败原因链: 规则未参与评估 22 · 点击后广告疑似仍在 0 · 引擎闸门拦截 10
- 应用触发榜: 暂无触发

## 6. 日志说明
- 采集范围: 详细引擎日志表(上限 1200 条,本次取最近 120 条) + 触发记录表(上限 500 条,本次取 30 条) + 崩溃存档(≤20 份,非删除式读取)
- 统计口径: 「进程本次启动」计数为本次进程生命周期累计;「窗口」指本次上传所取日志条数范围;能耗口径与 7.15.14 一致(系数估算,非实测)
- 失败诊断链: 规则未参与评估(停用/不兼容/版本门槛/页面不适用) · 规则未命中(含首个未命中样本) · 动作失败(细分节点不可见/拒绝点击/手势缺失) · 点击后广告疑似仍在(代理信号) · 引擎闸门拦截
- 跳过结果状态机(v8.1.1): 动作成功后 8s 观察窗内——同规则不再命中或页面切换 → splash_dismissed；无后续证据 → result_unknown；同规则再次命中 → action_no_effect 链。同一 eventId 贯穿动作行与结果行
- 性能口径: p50/p95 为最近 64 个样本的分布，事件→动作为「事件到达→动作完成」粗口径（含排队），扫描→命中为单轮扫描内首个命中耗时
- 口径说明(v8.1.8): 「执行动作/触发/累计触发」= 动作执行成功，不等于广告确认消失；只有「已确认广告消失」才是确认口径（动作行与结果行经 eventId 关联）
- 脱敏说明: 手机号/身份证/邮箱/IPv4 在提交前后双层脱敏;屏幕内容不会上传;订阅与规则数据仅含包名/类名/选择器文本
