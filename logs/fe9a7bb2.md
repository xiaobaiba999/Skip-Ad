<!-- skip-ad-record:{"schema":2,"type":"engine-log","device":"fe9a7bb2","model":"vivo V2603A","android":"16","sdk":36,"ver":"2.1.20","code":91500,"ch":"72小时自动","at":"2026-12-17T11:34:03Z"} -->

## 0. 批次历史（本设备上传事务日志，最近 1 次）
| 时间 | 版本 | 动作 | 确认消失 | 未命中 | 失败 |
|---|---|---|---|---|---|
| 2026-12-17 19:34 | v2.1.20 | 2 | 1 | 25 | 0 |

## 1. 基本环境
- 应用: 开屏卫士 v2.1.20 (91500) · 通道 gkd
- 设备: vivo V2603A (PD2603), Android 16 (SDK 36)
- 上传设备号: fe9a7bb2（安装内稳定随机标识，用于日志归并关联，非硬件标识）
- 引擎状态: 无障碍服务运行中
- 上传时前台应用: 
- 进程本次启动: 无障碍事件 3631 · 规则扫描 89 · 拦截总数(累计) 2
- 上传通道: 72小时自动
- 能耗估算: 862 µWh（事件 3631×0.22 + 扫描 89×0.72，系数估算非实测）

## 2. 最新触发记录（最多 30 条）
- [12-17 19:05:17] ⚡ 执行动作（主题 · 开屏广告 · 规则）：clickNode · 成功 {"kind":"action_performed","message":"⚡ 执行动作（主题 · 开屏广告 · 规则）：clickNode · 成功","actionType":"clickNode","result":true,"durationMs":117,"subsId":667,"subsVersion":… · 🔁点击后广告疑似仍在
- [12-14 17:19:28] ⚡ 执行动作（MicMask · 开屏广告-全局 · 规则）：clickCenter · 成功 {"kind":"action_performed","message":"⚡ 执行动作（MicMask · 开屏广告-全局 · 规则）：clickCenter · 成功","actionType":"clickCenter","result":true,"durationMs":107,"subsId":667,"s… · 🔁点击后广告疑似仍在

## 3. 详细执行记录（引擎日志最近 120 条，时间正序；表内保留最近 1200 条）
- [12-14 17:14:58]ℹ️ 🧩 内嵌订阅已启用：id667的GKD订阅🚀（id=667 · 1014 款应用）
- [12-14 17:14:58]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-14 17:14:58]ℹ️ 📦 厂商预装应用补充规则已合入本地订阅（批次 v6）：新增 9 款：com.hihonor.cloudmusic、com.hihonor.youku.video、com.hihonor.health、cn.longniu.pages、com.chuange.youjia、com.yxl.medicinemanager、com.zhaopin.social、com.douban.frodo、com
- [12-14 17:14:58]ℹ️ 🛡️ 豆瓣开屏误触治理（#2237）：上游订阅坐标点击组已默认停用，官方安全规则（文本/控件面，无坐标）已合入本地订阅——需要坐标兜底可在订阅页按应用重开
- [12-14 17:14:58]ℹ️ 🛡️ 微信朋友圈误触治理（#2302）：上游订阅朋友圈规则组已默认停用（头像启发式坐标 + 任意页返回键 = 误触源），官方精准版已合入本地订阅（默认关：文字/结构点击 + 隐藏广告标记坐标限 3 次 + 返回键只救广告落地页）——需要朋友圈广告跳过的请在订阅页开启官方组
- [12-14 17:15:03]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-14 17:15:04]ℹ️ 🔔 发现新版本 v2.1.39（顶部横幅已提示，下载见「版本」页）
- [12-14 17:15:44]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-14 17:15:44]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-14 17:15:58]ℹ️ 🧭 应用暂无规则（com.vivo.systemuiplugin）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-14 17:16:00]ℹ️ 🧭 应用暂无规则（com.vivo.upslide）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-14 17:16:06]ℹ️ 🧭 应用暂无规则（com.vivo.permissionmanager）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-14 17:16:32]ℹ️ ⚙️ 后台隐藏 → 开
- [12-14 17:16:43]ℹ️ 🧭 应用暂无规则（com.vivo.globalsearch）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-14 17:18:33]ℹ️ ⚙️ 触发提示小气泡 → 开
- [12-14 17:18:35]ℹ️ ⚙️ 触发提示文案 → 开屏卫士
- [12-14 17:18:35]ℹ️ ⚙️ 触发提示小气泡 → 关
- [12-14 17:18:40]ℹ️ ⚙️ 触发提示小气泡 → 开
- [12-14 17:18:54]ℹ️ 🧭 应用暂无规则（com.vivo.browser）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-14 17:19:00]ℹ️ 🧱 规则未参与评估（com.xunlei.downloadprovider）：已停用组[分段广告/全屏广告/更新提示 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告","全屏广告","更新提示","局部广告-卡片广告","权限提示-通知权限"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-14 17:19:06]ℹ️ 🧭 应用暂无规则（com.android.packageinstaller）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-14 17:19:06]ℹ️ 🧱 规则未参与评估（com.android.packageinstaller）：已停用组[功能类-自动安装应用/功能类-授权本次安装/功能类-继续安装高风险应用 等8组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动安装应用","功能类-授权本次安装","功能类-继续安装高风险应用","功能类-勾选[已了解应用风险检测结果]","功能类-InstallerX自动安装","功能类-确认[未查询到此应用的 ICP 核准信息]","功能类…
- [12-14 17:19:28]ℹ️ ⚡ 执行动作（MicMask · 开屏广告-全局 · 规则）：clickCenter · 成功 {"kind":"action_performed","message":"⚡ 执行动作（MicMask · 开屏广告-全局 · 规则）：clickCenter · 成功","actionType":"clickCenter","result":true,"durationMs":107,"subsId":667,"s…
- [12-14 17:19:28]⚠️ 🔁 点击后广告疑似仍在（com.taocrypt.micmask · 开屏广告-全局 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E1-8hmc1 ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-14 17:19:36]ℹ️ ✅ 跳过结果确认（com.taocrypt.micmask · 开屏广告-全局 · 规则）：目标消失(同页规则不再命中) · 8071ms 内取得证据 · E1-8hmc1 {"eventId":"E1-8hmc1","appId":"com.taocrypt.micmask","activityId":"com.taocrypt.micmask.MainActivity","groupName":"开屏广告-全局","ruleName":"","evidence":"目标消失(同页规则不…
- [12-14 17:19:37]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.taocrypt.micmask）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-14 17:20:39]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.taocrypt.micmask）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-14 17:20:48]ℹ️ 🧭 应用暂无规则（com.android.filemanager）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-14 17:21:14]ℹ️ ❓ 规则未命中（com.taocrypt.micmask）：129 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×123 · query_child_unavailable×6 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.taocrypt.micmask.MainActivity","windowStartMs":1797240066298,"scans":129,"statuses":{"not_matched":123,"query_child_unavailable":6},"groups":…
- [12-14 17:21:23]ℹ️ ❓ 规则未命中（com.taocrypt.micmask）：42 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×33 · node_unavailable×4 · MatchTimeout×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.taocrypt.micmask.MainActivity","windowStartMs":1797240074375,"scans":42,"statuses":{"not_matched":33,"node_unavailable":4,"MatchTimeout":5},"…
- [12-14 17:21:31]ℹ️ ❓ 规则未命中（com.taocrypt.micmask）：152 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×142 · query_child_unavailable×10 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.taocrypt.micmask.MainActivity","windowStartMs":1797240083733,"scans":152,"statuses":{"not_matched":142,"query_child_unavailable":10},"groups"…
- [12-14 17:21:39]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.taocrypt.micmask）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-14 17:21:58]ℹ️ ❓ 规则未命中（com.xunlei.downloadprovider）：93 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×91 · query_child_unavailable×2 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.xunlei.downloadprovider.download.taskdetails.newui.DownloadDetailsActivity","windowStartMs":1797239940344,"scans":93,"statuses":{"not_matched…
- [12-14 17:22:10]ℹ️ ❓ 规则未命中（dev.idroid.panel）：190 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×185 · node_unavailable×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"dev.idroid.panel.SetupActivity","windowStartMs":1797240122031,"scans":190,"statuses":{"not_matched":185,"node_unavailable":5},"groups":["订阅667·开屏…
- [12-14 17:22:12]ℹ️ ⏸️ 扫描未执行（rules_not_alive · dev.idroid.panel）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-14 17:24:00]ℹ️ ⏸️ 扫描未执行（rules_not_alive · dev.idroid.panel）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-14 17:24:03]ℹ️ ❓ 规则未命中（dev.idroid.panel）：35 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×25 · node_unavailable×5 · MatchTimeout×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"dev.idroid.panel.SetupActivity","windowStartMs":1797240130053,"scans":35,"statuses":{"not_matched":25,"node_unavailable":5,"MatchTimeout":5},"gro…
- [12-14 17:24:11]ℹ️ ❓ 规则未命中（dev.idroid.panel）：90 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×71 · node_unavailable×19 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"dev.idroid.panel.MainActivity","windowStartMs":1797240243421,"scans":90,"statuses":{"not_matched":71,"node_unavailable":19},"groups":["订阅667·开屏广告…
- [12-14 17:24:26]ℹ️ ❓ 规则未命中（dev.idroid.panel）：30 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · node_unavailable×10 · not_matched×15 · MatchTimeout×5 ——上传日志可帮我们补规则 {"activityId":"dev.idroid.panel.MainActivity","windowStartMs":1797240251511,"scans":30,"statuses":{"node_unavailable":10,"not_matched":15,"MatchTimeout":5},"gro…
- [12-14 17:24:35]ℹ️ ❓ 规则未命中（dev.idroid.panel）：85 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×59 · node_unavailable×26 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"dev.idroid.panel.MainActivity","windowStartMs":1797240266444,"scans":85,"statuses":{"not_matched":59,"node_unavailable":26},"groups":["订阅667·开屏广告…
- [12-14 17:24:57]ℹ️ 🧱 规则未参与评估（com.vivo.upslide）：已停用组[功能类-交互池-微信扫码] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-交互池-微信扫码"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-14 17:24:57]ℹ️ 🧭 应用暂无规则（com.vivo.card）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-14 17:25:00]ℹ️ ❓ 规则未命中（dev.idroid.panel）：15 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×10 · node_unavailable×4 · MatchTimeout×1 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"dev.idroid.panel.MainActivity","windowStartMs":1797240275068,"scans":15,"statuses":{"not_matched":10,"node_unavailable":4,"MatchTimeout":1},"grou…
- [12-14 17:25:07]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-14 17:25:08]ℹ️ ❓ 规则未命中（dev.idroid.panel）：92 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×77 · node_unavailable×15 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"dev.idroid.panel.MainActivity","windowStartMs":1797240300108,"scans":92,"statuses":{"not_matched":77,"node_unavailable":15},"groups":["订阅667·开屏广告…
- [12-14 17:25:48]ℹ️ ❓ 规则未命中（dev.idroid.panel）：91 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×71 · node_unavailable×20 · 样本[规则2] ——上传日志可帮我们补规则 {"activityId":"dev.idroid.panel.MainActivity","windowStartMs":1797240340737,"scans":91,"statuses":{"not_matched":71,"node_unavailable":20},"groups":["订阅667·开屏广告…
- [12-14 17:26:01]ℹ️ 🧭 应用暂无规则（com.vivo.systemuiplugin）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-14 17:26:01]ℹ️ ⏸️ 扫描未执行（rules_not_alive · dev.idroid.panel）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-14 17:26:07]ℹ️ ❓ 规则未命中（dev.idroid.panel）：69 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×44 · node_unavailable×20 · MatchTimeout×5 · 样本[规则1] ——上传日志可帮我们补规则 {"activityId":"dev.idroid.panel.MainActivity","windowStartMs":1797240348883,"scans":69,"statuses":{"not_matched":44,"node_unavailable":20,"MatchTimeout":5},"gro…
- [12-14 17:26:10]ℹ️ 🧭 应用暂无规则（com.iqoo.powersaving）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-14 17:26:11]ℹ️ 🧭 应用暂无规则（com.vivo.upslide）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-14 17:26:20]ℹ️ ❓ 规则未命中（dev.idroid.panel）：18 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×13 · node_unavailable×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"dev.idroid.panel.MainActivity","windowStartMs":1797240367864,"scans":18,"statuses":{"not_matched":13,"node_unavailable":5},"groups":["订阅667·开屏广告-…
- [12-14 17:26:29]ℹ️ ❓ 规则未命中（dev.idroid.panel）：28 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×17 · node_unavailable×11 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"dev.idroid.panel.MainActivity","windowStartMs":1797240380788,"scans":28,"statuses":{"not_matched":17,"node_unavailable":11},"groups":["订阅667·开屏广告…
- [12-14 17:27:06]ℹ️ ⏸️ 扫描未执行（rules_not_alive · dev.idroid.panel）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-14 17:28:10]ℹ️ ⏸️ 扫描未执行（rules_not_alive · dev.idroid.panel）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-14 17:29:21]ℹ️ ❓ 规则未命中（dev.idroid.panel）：48 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · node_unavailable×12 · not_matched×27 · MatchTimeout×9 ——上传日志可帮我们补规则 {"activityId":"dev.idroid.panel.MainActivity","windowStartMs":1797240389171,"scans":48,"statuses":{"node_unavailable":12,"not_matched":27,"MatchTimeout":9},"gro…
- [12-14 17:29:26]ℹ️ 🧭 应用暂无规则（com.vivo.daemonService）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-14 17:29:29]ℹ️ ❓ 规则未命中（dev.idroid.panel）：46 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×18 · node_unavailable×28 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"dev.idroid.panel.MainActivity","windowStartMs":1797240561136,"scans":46,"statuses":{"not_matched":18,"node_unavailable":28},"groups":["订阅667·开屏广告…
- [12-14 17:29:39]ℹ️ ⏸️ 扫描未执行（rules_not_alive · dev.idroid.panel）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-14 17:32:49]ℹ️ ⏸️ 扫描未执行（rules_not_alive · dev.idroid.panel）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-14 17:33:01]ℹ️ ❓ 规则未命中（dev.idroid.panel）：24 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×13 · node_unavailable×6 · MatchTimeout×5 · 样本[规则1] ——上传日志可帮我们补规则 {"activityId":"dev.idroid.panel.MainActivity","windowStartMs":1797240569229,"scans":24,"statuses":{"not_matched":13,"node_unavailable":6,"MatchTimeout":5},"grou…
- [12-14 17:33:09]ℹ️ ❓ 规则未命中（dev.idroid.panel）：110 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×82 · node_unavailable×28 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"dev.idroid.panel.MainActivity","windowStartMs":1797240781490,"scans":110,"statuses":{"not_matched":82,"node_unavailable":28},"groups":["订阅667·开屏广…
- [12-14 17:33:55]ℹ️ ⏸️ 扫描未执行（rules_not_alive · dev.idroid.panel）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-14 17:35:52]ℹ️ ⏸️ 扫描未执行（rules_not_alive · dev.idroid.panel）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-14 17:36:01]ℹ️ 🧭 应用暂无规则（com.vivo.globalsearch）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-14 17:42:16]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-14 17:42:27]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-16 11:02:57]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-16 11:03:02]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-16 11:03:22]ℹ️ ⚙️ 订阅自动同步 → 关
- [12-16 11:03:24]ℹ️ ⚙️ 订阅自动同步 → 开
- [12-16 11:04:09]ℹ️ 🔔 发现新版本 v2.1.42（顶部横幅已提示，下载见「版本」页）
- [12-16 11:05:12]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-16 11:05:15]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-17 19:04:04]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-17 19:04:04]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-17 19:04:19]⚠️ ⚠️ 无障碍服务已断开（系统回收/手动关闭）
- [12-17 19:04:42]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-17 19:04:55]ℹ️ ❓ 规则未命中（com.vivo.moodcube）：106 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×106 · 样本[规则0] ——上传日志可帮我们补规则 {"windowStartMs":1797505487300,"scans":106,"statuses":{"not_matched":106},"groups":["订阅667·开屏广告-全局","订阅667·更新提示-全局","订阅667·青少年模式-全局"],"sampleRule":"规则0","sample…
- [12-17 19:04:57]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.vivo.moodcube）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-17 19:05:06]ℹ️ ❓ 规则未命中（com.vivo.moodcube）：20 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×14 · MatchTimeout×6 · 样本[规则0] ——上传日志可帮我们补规则 {"windowStartMs":1797505495672,"scans":20,"statuses":{"not_matched":14,"MatchTimeout":6},"groups":["订阅667·开屏广告-全局","订阅667·更新提示-全局","订阅667·青少年模式-全局"],"sampleRule…
- [12-17 19:05:15]ℹ️ 🧱 规则未参与评估（com.bbk.theme）：已停用组[全屏广告-推广弹窗/功能类-[添加主题卡片至桌面]弹窗] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告-推广弹窗","功能类-[添加主题卡片至桌面]弹窗"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-17 19:05:17]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.bbk.theme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-17 19:05:17]ℹ️ ⚡ 执行动作（主题 · 开屏广告 · 规则）：clickNode · 成功 {"kind":"action_performed","message":"⚡ 执行动作（主题 · 开屏广告 · 规则）：clickNode · 成功","actionType":"clickNode","result":true,"durationMs":117,"subsId":667,"subsVersion":…
- [12-17 19:05:18]⚠️ 🔁 点击后广告疑似仍在（com.bbk.theme · 开屏广告 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E1-6rqpu ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-17 19:05:29]ℹ️ 🧭 应用暂无规则（com.vivo.upslide）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-17 19:05:39]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-17 19:05:46]ℹ️ 🧭 应用暂无规则（com.vivo.magazine）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-17 19:05:54]ℹ️ 🧭 应用暂无规则（com.vivo.systemuiplugin）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-17 19:06:09]ℹ️ 🧱 规则未参与评估（com.smile.gifmaker）：已停用组[全屏广告-红包弹窗/局部广告-首页左侧红包悬浮控件/功能类-推荐关注 等6组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告-红包弹窗","局部广告-首页左侧红包悬浮控件","功能类-推荐关注","评价提示","全屏广告-直播间广告","分段广告-信息流广告"],"versionFilteredRules":0,"activityFiltered…
- [12-17 19:06:10]ℹ️ ❔ 跳过结果未确认（com.bbk.theme · 开屏广告 · 规则）：观察窗内无后续评估证据（页面可能已切换但无规则活动）· E1-6rqpu {"eventId":"E1-6rqpu","appId":"com.bbk.theme","activityId":"com.bbk.theme.Theme","groupName":"开屏广告","ruleName":"","evidence":"none","successAt":1797505517058,"s…
- [12-17 19:06:19]ℹ️ ❓ 规则未命中（com.smile.gifmaker）：6 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×1 · node_unavailable×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.profile.activity.UserProfileActivity","windowStartMs":1797505570475,"scans":6,"statuses":{"not_matched":1,"node_unavailable":5…
- [12-17 19:06:20]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-17 19:06:22]ℹ️ 🧭 应用暂无规则（com.vivo.gamecube）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-17 19:07:20]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-17 19:08:23]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-17 19:09:24]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-17 19:10:24]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-17 19:11:25]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-17 19:12:26]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-17 19:13:26]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-17 19:13:50]ℹ️ 🧭 应用暂无规则（com.vivo.smartshot）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-17 19:14:28]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-17 19:15:14]ℹ️ 🧱 规则未参与评估（com.tencent.mm）：已停用组[分段广告-朋友圈广告/分段广告-朋友圈广告/功能类-微信设备快捷登录 等46组] · 当前页面(WeChatSplashActivity)不适用规则 2 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-朋友圈广告","分段广告-朋友圈广告","功能类-微信设备快捷登录","功能类-自动授权登录","功能类-微信读书网页版扫码登录自动授权","功能类-自动领取红包","功能类-自动[关闭]已抢完的红包","功能类-自动[选…
- [12-17 19:15:45]ℹ️ 🧭 应用暂无规则（com.vivo.upslide）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-17 19:19:34]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-17 19:23:08]ℹ️ 🧱 规则未参与评估（com.smile.gifmaker）：已停用组[全屏广告-红包弹窗/局部广告-首页左侧红包悬浮控件/功能类-推荐关注 等6组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告-红包弹窗","局部广告-首页左侧红包悬浮控件","功能类-推荐关注","评价提示","全屏广告-直播间广告","分段广告-信息流广告"],"versionFilteredRules":0,"activityFiltered…
- [12-17 19:23:11]ℹ️ ❓ 规则未命中（com.smile.gifmaker）：1 轮评估未命中 · 组[订阅667·开屏广告-全局] · query_child_unavailable×1 ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.profile.activity.UserProfileActivity","windowStartMs":1797505579770,"scans":1,"statuses":{"query_child_unavailable":1},"groups…
- [12-17 19:23:12]ℹ️ 🧭 应用暂无规则（com.vivo.gamecube）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-17 19:23:22]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-17 19:24:23]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-17 19:25:15]ℹ️ 🧭 应用暂无规则（com.vivo.systemuiplugin）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-17 19:25:26]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-17 19:26:27]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-17 19:27:27]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-17 19:28:27]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-17 19:30:06]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-17 19:31:13]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-17 19:34:03]ℹ️ ❓ 规则未命中（com.vivo.moodcube）：45 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×45 · 样本[规则0] ——上传日志可帮我们补规则 {"windowStartMs":1797505506213,"scans":45,"statuses":{"not_matched":45},"groups":["订阅667·开屏广告-全局","订阅667·更新提示-全局","订阅667·青少年模式-全局"],"sampleRule":"规则0","sampleSe…
- [12-17 19:34:03]ℹ️ ❓ 规则未命中（com.smile.gifmaker）：51 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×42 · MatchTimeout×9 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.kwai.kds.krn.api.page.KwaiRnActivity","windowStartMs":1797506591239,"scans":51,"statuses":{"not_matched":42,"MatchTimeout":9},"groups":["订阅66…

## 4. 异常与失败
- [12-14 17:19:28] 🔁 点击后广告疑似仍在（com.taocrypt.micmask · 开屏广告-全局 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E1-8hmc1 ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-17 19:04:19] ⚠️ 无障碍服务已断开（系统回收/手动关闭）
- [12-17 19:05:18] 🔁 点击后广告疑似仍在（com.bbk.theme · 开屏广告 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E1-6rqpu ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- 上次崩溃堆栈: 无

## 5. 统计摘要
- 详细窗口(120 条内): 执行动作 2 · 动作失败 0 · 匹配未命中汇总 25 · 记录共 120 条
- 失败原因链: 规则未参与评估 15 · 点击后广告疑似仍在 2 · 引擎闸门拦截 31
- 跳过结果链: 已确认广告消失 1 · 结果未确认 1（eventId 关联动作行）
- 匹配性能窗口(最近样本): 事件→动作 23/23(n=1) · 动作API耗时 117/117(n=1)（p50/p95, ms）
- 应用触发榜: 主题(com.bbk.theme) 1 次（动作执行口径，非确认跳过）
- 应用触发榜: micmask(com.taocrypt.micmask) 1 次（动作执行口径，非确认跳过）

## 6. 日志说明
- 采集范围: 详细引擎日志表(上限 1200 条,本次取最近 120 条) + 触发记录表(上限 500 条,本次取 30 条) + 崩溃存档(≤20 份,非删除式读取)
- 统计口径: 「进程本次启动」计数为本次进程生命周期累计;「窗口」指本次上传所取日志条数范围;能耗口径与 7.15.14 一致(系数估算,非实测)
- 失败诊断链: 规则未参与评估(停用/不兼容/版本门槛/页面不适用) · 规则未命中(含首个未命中样本) · 动作失败(细分节点不可见/拒绝点击/手势缺失) · 点击后广告疑似仍在(代理信号) · 引擎闸门拦截
- 跳过结果状态机(v8.1.1): 动作成功后 8s 观察窗内——同规则不再命中或页面切换 → splash_dismissed；无后续证据 → result_unknown；同规则再次命中 → action_no_effect 链。同一 eventId 贯穿动作行与结果行
- 性能口径: p50/p95 为最近 64 个样本的分布，事件→动作为「事件到达→动作完成」粗口径（含排队），扫描→命中为单轮扫描内首个命中耗时
- 口径说明(v8.1.8): 「执行动作/触发/累计触发」= 动作执行成功，不等于广告确认消失；只有「已确认广告消失」才是确认口径（动作行与结果行经 eventId 关联）
- 脱敏说明: 手机号/身份证/邮箱/IPv4 在提交前后双层脱敏;屏幕内容不会上传;订阅与规则数据仅含包名/类名/选择器文本
