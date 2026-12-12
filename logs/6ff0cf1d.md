<!-- skip-ad-record:{"schema":2,"type":"engine-log","device":"6ff0cf1d","model":"vivo V2536A","android":"17","sdk":37,"ver":"2.1.20","code":91500,"ch":"72小时自动","at":"2026-12-12T14:30:53Z"} -->

## 0. 批次历史（本设备上传事务日志，最近 1 次）
| 时间 | 版本 | 动作 | 确认消失 | 未命中 | 失败 |
|---|---|---|---|---|---|
| 2026-12-12 22:30 | v2.1.20 | 2 | 0 | 26 | 0 |

## 1. 基本环境
- 应用: 开屏卫士 v2.1.20 (91500) · 通道 gkd
- 设备: vivo V2536A (PD2536), Android 17 (SDK 37)
- 上传设备号: 6ff0cf1d（安装内稳定随机标识，用于日志归并关联，非硬件标识）
- 引擎状态: 无障碍服务运行中
- 上传时前台应用: 
- 进程本次启动: 无障碍事件 2891 · 规则扫描 861 · 拦截总数(累计) 2
- 上传通道: 72小时自动
- 能耗估算: 1255 µWh（事件 2891×0.22 + 扫描 861×0.72，系数估算非实测）

## 2. 最新触发记录（最多 30 条）
- [12-12 21:34:05] ⚡ 执行动作（迅雷 · 开屏广告 · 规则）：clickNode · 成功 {"kind":"action_performed","message":"⚡ 执行动作（迅雷 · 开屏广告 · 规则）：clickNode · 成功","actionType":"clickNode","result":true,"durationMs":57,"subsId":667,"subsVersion":6… · 🔁点击后广告疑似仍在
- [12-12 21:33:29] ⚡ 执行动作（迅雷 · 开屏广告 · 规则）：clickNode · 成功 {"kind":"action_performed","message":"⚡ 执行动作（迅雷 · 开屏广告 · 规则）：clickNode · 成功","actionType":"clickNode","result":true,"durationMs":33,"subsId":667,"subsVersion":6… · ❔结果未确认

## 3. 详细执行记录（引擎日志最近 120 条，时间正序；表内保留最近 1200 条）
- [12-12 21:30:53]ℹ️ 🧩 内嵌订阅已启用：id667的GKD订阅🚀（id=667 · 1014 款应用）
- [12-12 21:30:53]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-12 21:30:53]ℹ️ 📦 厂商预装应用补充规则已合入本地订阅（批次 v6）：新增 9 款：com.hihonor.cloudmusic、com.hihonor.youku.video、com.hihonor.health、cn.longniu.pages、com.chuange.youjia、com.yxl.medicinemanager、com.zhaopin.social、com.douban.frodo、com
- [12-12 21:30:53]ℹ️ 🛡️ 豆瓣开屏误触治理（#2237）：上游订阅坐标点击组已默认停用，官方安全规则（文本/控件面，无坐标）已合入本地订阅——需要坐标兜底可在订阅页按应用重开
- [12-12 21:30:53]ℹ️ 🛡️ 微信朋友圈误触治理（#2302）：上游订阅朋友圈规则组已默认停用（头像启发式坐标 + 任意页返回键 = 误触源），官方精准版已合入本地订阅（默认关：文字/结构点击 + 隐藏广告标记坐标限 3 次 + 返回键只救广告落地页）——需要朋友圈广告跳过的请在订阅页开启官方组
- [12-12 21:30:54]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-12 21:31:01]ℹ️ 🔔 发现新版本 v2.1.33（顶部横幅已提示，下载见「版本」页）
- [12-12 21:32:33]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-12 21:32:33]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-12 21:32:35]ℹ️ 🧭 应用暂无规则（com.vivo.upslide）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-12 21:32:38]ℹ️ 🧭 应用暂无规则（com.vivo.systemuiplugin）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-12 21:32:49]ℹ️ ⚙️ 后台隐藏 → 开
- [12-12 21:33:27]ℹ️ 🧱 规则未参与评估（com.xunlei.downloadprovider）：已停用组[分段广告/全屏广告/更新提示 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告","全屏广告","更新提示","局部广告-卡片广告","权限提示-通知权限"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-12 21:33:29]ℹ️ ⚡ 执行动作（迅雷 · 开屏广告 · 规则）：clickNode · 成功 {"kind":"action_performed","message":"⚡ 执行动作（迅雷 · 开屏广告 · 规则）：clickNode · 成功","actionType":"clickNode","result":true,"durationMs":33,"subsId":667,"subsVersion":6…
- [12-12 21:33:29]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.xunlei.downloadprovider）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 21:33:56]ℹ️ ❔ 跳过结果未确认（com.xunlei.downloadprovider · 开屏广告 · 规则）：观察窗内无后续评估证据（页面可能已切换但无规则活动）· E1-4kx5g {"eventId":"E1-4kx5g","appId":"com.xunlei.downloadprovider","activityId":"com.xunlei.downloadprovider.launch.LaunchActivity","groupName":"开屏广告","ruleName":"","e…
- [12-12 21:34:04]ℹ️ ❓ 规则未命中（com.xunlei.downloadprovider）：51 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×48 · node_unavailable×3 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.xunlei.downloadprovider.frame.MainTabActivity","windowStartMs":1797082436190,"scans":51,"statuses":{"not_matched":48,"node_unavailable":3},"g…
- [12-12 21:34:05]ℹ️ ⚡ 执行动作（迅雷 · 开屏广告 · 规则）：clickNode · 成功 {"kind":"action_performed","message":"⚡ 执行动作（迅雷 · 开屏广告 · 规则）：clickNode · 成功","actionType":"clickNode","result":true,"durationMs":57,"subsId":667,"subsVersion":6…
- [12-12 21:34:06]⚠️ 🔁 点击后广告疑似仍在（com.xunlei.downloadprovider · 开屏广告 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E2-4lpd1 ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-12 21:34:43]ℹ️ ❔ 跳过结果未确认（com.xunlei.downloadprovider · 开屏广告 · 规则）：观察窗内无后续评估证据（页面可能已切换但无规则活动）· E2-4lpd1 {"eventId":"E2-4lpd1","appId":"com.xunlei.downloadprovider","activityId":"com.xunlei.downloadprovider.launch.LaunchActivity","groupName":"开屏广告","ruleName":"","e…
- [12-12 21:34:48]ℹ️ 🧭 应用暂无规则（com.android.packageinstaller）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-12 21:34:48]ℹ️ 🧱 规则未参与评估（com.android.packageinstaller）：已停用组[功能类-自动安装应用/功能类-授权本次安装/功能类-继续安装高风险应用 等8组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动安装应用","功能类-授权本次安装","功能类-继续安装高风险应用","功能类-勾选[已了解应用风险检测结果]","功能类-InstallerX自动安装","功能类-确认[未查询到此应用的 ICP 核准信息]","功能类…
- [12-12 21:34:51]ℹ️ ❓ 规则未命中（com.xunlei.downloadprovider）：210 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×208 · query_child_unavailable×2 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.xunlei.downloadprovider.frame.MainTabActivity","windowStartMs":1797082483250,"scans":210,"statuses":{"not_matched":208,"query_child_unavailab…
- [12-12 21:34:59]ℹ️ ❓ 规则未命中（com.xunlei.downloadprovider）：162 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×162 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.xunlei.downloadprovider.frame.MainTabActivity","windowStartMs":1797082491337,"scans":162,"statuses":{"not_matched":162},"groups":["订阅667·开屏广告…
- [12-12 21:35:09]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.xunlei.downloadprovider）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 21:35:13]ℹ️ 🧱 规则未参与评估（com.bbk.appstore）：已停用组[权限提示-通知权限/全屏广告-热门应用推荐] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["权限提示-通知权限","全屏广告-热门应用推荐"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-12 21:35:17]ℹ️ ❓ 规则未命中（com.xunlei.downloadprovider）：12 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×12 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.xunlei.downloadprovider.frame.MainTabActivity","windowStartMs":1797082499690,"scans":12,"statuses":{"not_matched":12},"groups":["订阅667·开屏广告"]…
- [12-12 21:35:31]ℹ️ 🧭 应用暂无规则（com.android.filemanager）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-12 21:35:41]ℹ️ 🧭 应用暂无规则（com.sohu.inputmethod.sogou.vivo）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-12 21:36:48]ℹ️ ❓ 规则未命中（com.bbk.appstore）：42 轮评估未命中 · 组[订阅667·开屏广告-全局] · not_matched×40 · query_child_unavailable×2 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.bbk.appstore.ui.details.AppDetailActivity","windowStartMs":1797082513342,"scans":42,"statuses":{"not_matched":40,"query_child_unavailable":2}…
- [12-12 21:37:22]ℹ️ ❓ 规则未命中（com.xunlei.downloadprovider）：138 轮评估未命中 · 组[订阅667·青少年模式-全局 / 订阅667·开屏广告] · not_matched×138 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.xunlei.downloadprovider.launch.LaunchActivity","windowStartMs":1797082634829,"scans":138,"statuses":{"not_matched":138},"groups":["订阅667·青少年模…
- [12-12 21:37:30]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.xunlei.downloadprovider）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 21:37:48]ℹ️ ❓ 规则未命中（com.xunlei.downloadprovider）：41 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×39 · query_child_unavailable×2 · 样本[规则2] ——上传日志可帮我们补规则 {"windowStartMs":1797082642923,"scans":41,"statuses":{"not_matched":39,"query_child_unavailable":2},"groups":["订阅667·开屏广告"],"sampleRule":"规则2","sampleSelector":…
- [12-12 21:37:56]ℹ️ ❓ 规则未命中（com.vivo.safecenter）：170 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×150 · node_unavailable×20 · 样本[规则0] ——上传日志可帮我们补规则 {"windowStartMs":1797082668302,"scans":170,"statuses":{"not_matched":150,"node_unavailable":20},"groups":["订阅667·开屏广告-全局","订阅667·更新提示-全局","订阅667·青少年模式-全局"],"sam…
- [12-12 21:37:57]ℹ️ ❓ 规则未命中（com.xunlei.downloadprovider）：6 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×6 · 样本[规则1] ——上传日志可帮我们补规则 {"activityId":"com.xunlei.downloadprovider.search.ui.search.SearchOperateActivity","windowStartMs":1797082668014,"scans":6,"statuses":{"not_matched":6},"groups"…
- [12-12 21:38:05]ℹ️ ❓ 规则未命中（com.xunlei.downloadprovider）：93 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×93 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.xunlei.downloadprovider.frame.MainTabActivity","windowStartMs":1797082677450,"scans":93,"statuses":{"not_matched":93},"groups":["订阅667·开屏广告"]…
- [12-12 21:38:08]ℹ️ 🧭 应用暂无规则（com.vivo.browser）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-12 21:38:09]ℹ️ 🧱 规则未参与评估（com.vivo.browser）：已停用组[功能类-免流提示/局部广告-天气详情页面] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-免流提示","局部广告-天气详情页面"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-12 21:38:38]ℹ️ ❓ 规则未命中（com.xunlei.downloadprovider）：30 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×30 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.xunlei.downloadprovider.frame.MainTabActivity","windowStartMs":1797082685548,"scans":30,"statuses":{"not_matched":30},"groups":["订阅667·开屏广告"]…
- [12-12 21:38:46]ℹ️ ❓ 规则未命中（com.xunlei.downloadprovider）：110 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×107 · node_unavailable×3 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.xunlei.downloadprovider.frame.MainTabActivity","windowStartMs":1797082718531,"scans":110,"statuses":{"not_matched":107,"node_unavailable":3},…
- [12-12 21:38:47]ℹ️ 🧱 规则未参与评估（com.tencent.mobileqq）：已停用组[局部广告/分段广告/功能类-设备登录授权 等21组] · 当前页面(AgentActivity)不适用规则 1 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["局部广告","分段广告","功能类-设备登录授权","功能类-自动[勾选]同意协议","功能类-自动[勾选]原图","功能类-自动点击查看原图","更新提示","更新提示-消息页面-顶部","局部广告-聊天页面广告","局部广告-可…
- [12-12 21:38:55]ℹ️ ❓ 规则未命中（com.tencent.mobileqq）：55 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×54 · node_unavailable×1 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.tencent.open.agent.AgentActivity","windowStartMs":1797082727051,"scans":55,"statuses":{"not_matched":54,"node_unavailable":1},"groups":["订阅66…
- [12-12 21:39:05]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.xunlei.downloadprovider）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 21:39:17]ℹ️ ❓ 规则未命中（com.xbq.awhddtjj）：288 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×268 · node_unavailable×20 · 样本[规则0] ——上传日志可帮我们补规则 {"windowStartMs":1797082749010,"scans":288,"statuses":{"not_matched":268,"node_unavailable":20},"groups":["订阅667·开屏广告-全局","订阅667·更新提示-全局","订阅667·青少年模式-全局"],"sam…
- [12-12 21:39:38]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.xbq.awhddtjj）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 21:40:08]ℹ️ ❓ 规则未命中（com.android.permissioncontroller）：45 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×45 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.android.permissioncontroller.permission.ui.GrantPermissionsActivity","windowStartMs":1797082636660,"scans":45,"statuses":{"not_matched":45},"…
- [12-12 21:40:09]ℹ️ ❓ 规则未命中（com.xbq.awhddtjj）：30 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · node_unavailable×10 · not_matched×15 · MatchTimeout×5 ——上传日志可帮我们补规则 {"activityId":"com.xbq.awhddtjj.ui.MainActivity","windowStartMs":1797082757476,"scans":30,"statuses":{"node_unavailable":10,"not_matched":15,"MatchTimeout":5},"…
- [12-12 21:40:17]ℹ️ ❓ 规则未命中（com.xbq.awhddtjj）：122 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×101 · node_unavailable×21 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.xbq.awhddtjj.ui.MainActivity","windowStartMs":1797082809407,"scans":122,"statuses":{"not_matched":101,"node_unavailable":21},"groups":["订阅667…
- [12-12 21:41:00]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.xbq.awhddtjj）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 21:43:00]ℹ️ 🧭 应用暂无规则（com.vivo.upslide）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-12 21:43:00]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.xbq.awhddtjj）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 21:45:00]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.xbq.awhddtjj）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 21:47:00]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.xbq.awhddtjj）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 21:47:25]ℹ️ 🧭 应用暂无规则（com.vivo.systemuiplugin）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-12 21:47:25]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-12 21:47:30]ℹ️ 🧱 规则未参与评估（com.xunlei.downloadprovider）：已停用组[分段广告/全屏广告/更新提示 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告","全屏广告","更新提示","局部广告-卡片广告","权限提示-通知权限"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-12 21:47:46]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.xunlei.downloadprovider）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 21:47:58]ℹ️ 🧱 规则未参与评估（com.bbk.appstore）：已停用组[权限提示-通知权限/全屏广告-热门应用推荐] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["权限提示-通知权限","全屏广告-热门应用推荐"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-12 21:47:59]ℹ️ ❓ 规则未命中（com.bbk.appstore）：50 轮评估未命中 · 组[订阅667·开屏广告-全局] · not_matched×47 · query_child_unavailable×3 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.bbk.appstore.ui.details.AppDetailActivity","windowStartMs":1797082608790,"scans":50,"statuses":{"not_matched":47,"query_child_unavailable":3}…
- [12-12 21:48:00]ℹ️ 🧭 应用暂无规则（com.sohu.inputmethod.sogou.vivo）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-12 21:48:07]ℹ️ ❓ 规则未命中（com.bbk.appstore）：133 轮评估未命中 · 组[订阅667·开屏广告-全局] · not_matched×130 · node_unavailable×3 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.bbk.appstore.ui.AppStoreTabActivity","windowStartMs":1797083279274,"scans":133,"statuses":{"not_matched":130,"node_unavailable":3},"groups":[…
- [12-12 21:48:11]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.bbk.appstore）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 21:48:38]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-12 21:48:45]ℹ️ 🧭 应用暂无规则（com.vivo.nightpearl）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-12 21:53:41]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-12 21:53:43]ℹ️ 🧭 应用暂无规则（com.vivo.daemonService）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-12 22:21:25]ℹ️ 🧭 应用暂无规则（com.vivo.systemuiplugin）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-12 22:21:26]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-12 22:21:26]ℹ️ 🧭 应用暂无规则（com.vivo.nightpearl）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-12 22:25:07]ℹ️ 🧭 应用暂无规则（com.vivo.upslide）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-12 22:25:11]ℹ️ 🧭 应用暂无规则（com.vivo.globalsearch）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-12 22:25:11]ℹ️ 🧭 应用暂无规则（com.sohu.inputmethod.sogou.vivo）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-12 22:25:21]ℹ️ 🧭 应用暂无规则（com.taptap）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-12 22:25:21]ℹ️ 🧱 规则未参与评估（com.taptap）：已停用组[分段广告-游戏浏览页面推荐广告/更新提示/青少年模式-首页顶部横幅提示] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-游戏浏览页面推荐广告","更新提示","青少年模式-首页顶部横幅提示"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-12 22:26:14]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-12 22:26:17]ℹ️ 🧭 应用暂无规则（com.android.packageinstaller）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-12 22:26:17]ℹ️ 🧱 规则未参与评估（com.android.packageinstaller）：已停用组[功能类-自动安装应用/功能类-授权本次安装/功能类-继续安装高风险应用 等8组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动安装应用","功能类-授权本次安装","功能类-继续安装高风险应用","功能类-勾选[已了解应用风险检测结果]","功能类-InstallerX自动安装","功能类-确认[未查询到此应用的 ICP 核准信息]","功能类…
- [12-12 22:30:53]ℹ️ ❓ 规则未命中（com.xunlei.downloadprovider）：10 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×9 · query_child_unavailable×1 · 样本[规则2] ——上传日志可帮我们补规则 {"activityId":"com.xunlei.downloadprovider.frame.MainTabActivity","windowStartMs":1797083258255,"scans":10,"statuses":{"not_matched":9,"query_child_unavailable"…
- [12-12 22:30:53]ℹ️ ❓ 规则未命中（com.bbk.appstore）：12 轮评估未命中 · 组[订阅667·开屏广告-全局] · node_unavailable×3 · not_matched×6 · MatchTimeout×3 ——上传日志可帮我们补规则 {"activityId":"com.bbk.appstore.ui.search.SearchActivity","windowStartMs":1797083287723,"scans":12,"statuses":{"node_unavailable":3,"not_matched":6,"MatchTimeou…
- [12-12 22:30:53]ℹ️ ❓ 规则未命中（com.android.intentresolver）：46 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×45 · query_child_unavailable×1 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.android.intentresolver.ResolverActivity","windowStartMs":1797082544865,"scans":46,"statuses":{"not_matched":45,"query_child_unavailable":1},"…
- [12-12 22:30:53]ℹ️ ❓ 规则未命中（com.android.permissioncontroller）：75 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×70 · node_unavailable×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.android.permissioncontroller.permission.ui.GrantPermissionsActivity","windowStartMs":1797082808130,"scans":75,"statuses":{"not_matched":70,"n…
- [12-12 22:30:53]ℹ️ ❓ 规则未命中（com.vivo.safecenter）：5 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×5 · 样本[规则0] ——上传日志可帮我们补规则 {"windowStartMs":1797082676572,"scans":5,"statuses":{"not_matched":5},"groups":["订阅667·开屏广告-全局","订阅667·更新提示-全局","订阅667·青少年模式-全局"],"sampleRule":"规则0","sampleSele…
- [12-12 22:30:53]ℹ️ ❓ 规则未命中（com.tencent.mobileqq）：3 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×3 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.tencent.open.agent.PublicFragmentActivityForOpenSDK","windowStartMs":1797082735059,"scans":3,"statuses":{"not_matched":3},"groups":["订阅667·开屏…
- [12-12 22:30:53]ℹ️ ❓ 规则未命中（com.xbq.awhddtjj）：55 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×35 · node_unavailable×15 · MatchTimeout×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.xbq.awhddtjj.ui.MainActivity","windowStartMs":1797082817596,"scans":55,"statuses":{"not_matched":35,"node_unavailable":15,"MatchTimeout":5},"…

## 4. 异常与失败
- [12-12 21:34:06] 🔁 点击后广告疑似仍在（com.xunlei.downloadprovider · 开屏广告 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E2-4lpd1 ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- 上次崩溃堆栈: 无

## 5. 统计摘要
- 详细窗口(120 条内): 执行动作 2 · 动作失败 0 · 匹配未命中汇总 26 · 记录共 84 条
- 失败原因链: 规则未参与评估 13 · 点击后广告疑似仍在 1 · 引擎闸门拦截 14
- 跳过结果链: 已确认广告消失 0 · 结果未确认 2（eventId 关联动作行）
- 匹配性能窗口(最近样本): 事件→动作 0/0(n=2) · 动作API耗时 33/33(n=2)（p50/p95, ms）
- 应用触发榜: 迅雷(com.xunlei.downloadprovider) 2 次（动作执行口径，非确认跳过）

## 6. 日志说明
- 采集范围: 详细引擎日志表(上限 1200 条,本次取最近 120 条) + 触发记录表(上限 500 条,本次取 30 条) + 崩溃存档(≤20 份,非删除式读取)
- 统计口径: 「进程本次启动」计数为本次进程生命周期累计;「窗口」指本次上传所取日志条数范围;能耗口径与 7.15.14 一致(系数估算,非实测)
- 失败诊断链: 规则未参与评估(停用/不兼容/版本门槛/页面不适用) · 规则未命中(含首个未命中样本) · 动作失败(细分节点不可见/拒绝点击/手势缺失) · 点击后广告疑似仍在(代理信号) · 引擎闸门拦截
- 跳过结果状态机(v8.1.1): 动作成功后 8s 观察窗内——同规则不再命中或页面切换 → splash_dismissed；无后续证据 → result_unknown；同规则再次命中 → action_no_effect 链。同一 eventId 贯穿动作行与结果行
- 性能口径: p50/p95 为最近 64 个样本的分布，事件→动作为「事件到达→动作完成」粗口径（含排队），扫描→命中为单轮扫描内首个命中耗时
- 口径说明(v8.1.8): 「执行动作/触发/累计触发」= 动作执行成功，不等于广告确认消失；只有「已确认广告消失」才是确认口径（动作行与结果行经 eventId 关联）
- 脱敏说明: 手机号/身份证/邮箱/IPv4 在提交前后双层脱敏;屏幕内容不会上传;订阅与规则数据仅含包名/类名/选择器文本
