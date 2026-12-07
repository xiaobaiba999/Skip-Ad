<!-- skip-ad-record:{"schema":2,"type":"engine-log","device":"06f2fccb","model":"HONOR MTN-AN80","android":"17","sdk":37,"ver":"2.1.16","code":91100,"ch":"72小时自动","at":"2026-12-07T01:04:10Z"} -->

## 0. 批次历史（本设备上传事务日志，最近 1 次）
| 时间 | 版本 | 动作 | 确认消失 | 未命中 | 失败 |
|---|---|---|---|---|---|
| 2026-12-07 09:04 | v2.1.16 | 1 | 0 | 10 | 0 |

## 1. 基本环境
- 应用: 开屏卫士 v2.1.16 (91100) · 通道 gkd
- 设备: HONOR MTN-AN80 (HNMTN-Q), Android 17 (SDK 37)
- 上传设备号: 06f2fccb（安装内稳定随机标识，用于日志归并关联，非硬件标识）
- 引擎状态: 无障碍服务运行中
- 上传时前台应用: 
- 进程本次启动: 无障碍事件 4236 · 规则扫描 197 · 拦截总数(累计) 1
- 上传通道: 72小时自动
- 能耗估算: 1072 µWh（事件 4236×0.22 + 扫描 197×0.72，系数估算非实测）

## 2. 最新触发记录（最多 30 条）
- [12-07 08:03:18] ⚡ 执行动作（百度贴吧 · 开屏广告 · 规则）：clickNode · 成功 {"kind":"action_performed","message":"⚡ 执行动作（百度贴吧 · 开屏广告 · 规则）：clickNode · 成功","actionType":"clickNode","result":true,"durationMs":25,"subsId":667,"subsVersion"… · ❔结果未确认

## 3. 详细执行记录（引擎日志最近 120 条，时间正序；表内保留最近 1200 条）
- [12-07 07:59:01]ℹ️ 🧩 内嵌订阅已启用：id667的GKD订阅🚀（id=667 · 1014 款应用）
- [12-07 07:59:01]ℹ️ 🧩 内嵌订阅已启用：奥怪的GKD订阅（id=86 · 72 款应用）
- [12-07 07:59:01]ℹ️ 🧩 规则源就绪：2 个内嵌订阅已启用，规则引擎进入监听
- [12-07 07:59:01]ℹ️ 📦 厂商预装应用补充规则已合入本地订阅（批次 v1）：新增 4 款：com.hihonor.cloudmusic、com.hihonor.youku.video、com.hihonor.health、cn.longniu.pages——可在订阅页查看或删除
- [12-07 07:59:06]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-07 07:59:06]ℹ️ 🔔 发现新版本 v2.1.13（顶部横幅已提示，下载见「版本」页）
- [12-07 07:59:18]ℹ️ 🔔 发现新版本 v2.1.16（顶部横幅已提示，下载见「版本」页）
- [12-07 08:00:23]ℹ️ 🧹 已自动移除内嵌订阅 #86（订阅择优收敛：该源约两个月未更新且日志实证评估负载最高、跳过产出最低，v8.1.8 起卫士最多保留两个订阅源。如仍需要可在订阅页手动重新添加）
- [12-07 08:00:23]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-07 08:00:23]ℹ️ 📦 厂商预装应用补充规则已合入本地订阅（批次 v3）：新增 3 款：com.chuange.youjia、com.yxl.medicinemanager、com.zhaopin.social；跳过 4 款（已有同名规则组，不覆盖）——可在订阅页查看或删除
- [12-07 08:01:05]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-07 08:01:14]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-07 08:01:18]ℹ️ 🧭 应用暂无规则（com.hihonor.systemmanager）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-07 08:01:18]ℹ️ 🧱 规则未参与评估（com.hihonor.systemmanager）：已停用组[功能类-自动禁止应用跳转] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动禁止应用跳转"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-07 08:01:22]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-07 08:01:26]ℹ️ 🧭 应用暂无规则（com.baidu.input_hihonor）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-07 08:01:37]ℹ️ ⚙️ 后台隐藏 → 开
- [12-07 08:02:49]ℹ️ ⚙️ 跳过触发提示 → 关
- [12-07 08:02:53]ℹ️ ⚙️ 触发提示小气泡 → 开
- [12-07 08:03:07]ℹ️ 🧱 规则未参与评估（com.hihonor.android.launcher）：已停用组[功能类-[不]添加小部件到桌面] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-[不]添加小部件到桌面"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-07 08:03:18]ℹ️ 🧱 规则未参与评估（com.baidu.tieba）：已停用组[权限提示-通知权限/分段广告-信息流广告/局部广告-首页、推荐列表顶部卡片广告 等12组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["权限提示-通知权限","分段广告-信息流广告","局部广告-首页、推荐列表顶部卡片广告","局部广告-游戏类推广","更新提示","全屏广告-弹窗广告","局部广告-悬浮小广告","局部广告-[帖子内/吧内]底部悬浮窗","功能类-…
- [12-07 08:03:18]ℹ️ ⚡ 执行动作（百度贴吧 · 开屏广告 · 规则）：clickNode · 成功 {"kind":"action_performed","message":"⚡ 执行动作（百度贴吧 · 开屏广告 · 规则）：clickNode · 成功","actionType":"clickNode","result":true,"durationMs":25,"subsId":667,"subsVersion"…
- [12-07 08:03:19]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.baidu.tieba）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-07 08:04:22]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.baidu.tieba）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-07 08:05:22]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.baidu.tieba）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-07 08:06:24]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.baidu.tieba）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-07 08:07:25]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.baidu.tieba）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-07 08:07:59]ℹ️ 🧱 规则未参与评估（com.ss.android.article.news）：已停用组[更新提示/局部广告-浮窗广告/权限提示-通知权限 等11组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["更新提示","局部广告-浮窗广告","权限提示-通知权限","全屏广告-竖屏视频广告","分段广告-信息流广告","局部广告-底部话题推荐弹窗","功能类-自动观看广告视频","局部广告-底部热榜弹窗","功能类-[关联抖音账号]弹…
- [12-07 08:08:02]ℹ️ ❔ 跳过结果未确认（com.baidu.tieba · 开屏广告 · 规则）：观察窗内无后续评估证据（页面可能已切换但无规则活动）· E1-83zyd {"eventId":"E1-83zyd","appId":"com.baidu.tieba","activityId":"com.baidu.tieba.LogoActivity","groupName":"开屏广告","ruleName":"","evidence":"none","successAt":17966…
- [12-07 08:08:10]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.article.news）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-07 08:09:10]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.article.news）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-07 08:10:13]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.article.news）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-07 08:11:13]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.article.news）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-07 08:12:15]ℹ️ 🧱 规则未参与评估（com.doudoubird.weather）：已停用组[局部广告-卡片广告] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["局部广告-卡片广告"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-07 08:12:23]ℹ️ ❓ 规则未命中（com.doudoubird.weather）：39 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×28 · node_unavailable×10 · query_child_unavailable×1 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.doudoubird.weather.StartActivity","windowStartMs":1796602335826,"scans":39,"statuses":{"not_matched":28,"node_unavailable":10,"query_child_un…
- [12-07 08:12:29]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-07 08:12:54]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-07 08:12:55]ℹ️ ❓ 规则未命中（com.doudoubird.weather）：24 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×15 · MatchTimeout×9 · 样本[规则1] ——上传日志可帮我们补规则 {"activityId":"com.doudoubird.weather.MainActivity","windowStartMs":1796602343888,"scans":24,"statuses":{"not_matched":15,"MatchTimeout":9},"groups":["订阅667·开屏广…
- [12-07 08:19:57]ℹ️ 🧱 规则未参与评估（com.hihonor.android.launcher）：已停用组[功能类-[不]添加小部件到桌面] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-[不]添加小部件到桌面"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-07 08:19:57]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-07 08:20:19]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-07 08:30:00]ℹ️ 🧱 规则未参与评估（com.hihonor.android.launcher）：已停用组[功能类-[不]添加小部件到桌面] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-[不]添加小部件到桌面"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-07 08:30:01]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-07 08:30:05]ℹ️ 🧱 规则未参与评估（com.tencent.mm）：已停用组[分段广告-朋友圈广告/功能类-微信设备快捷登录/功能类-自动授权登录 等45组] · 当前页面(LauncherUI)不适用规则 2 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-朋友圈广告","功能类-微信设备快捷登录","功能类-自动授权登录","功能类-微信读书网页版扫码登录自动授权","功能类-自动领取红包","功能类-自动[关闭]已抢完的红包","功能类-自动[选中]发送原图","功能类-…
- [12-07 08:32:50]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-07 08:33:09]ℹ️ 🧭 应用暂无规则（com.hihonor.mirror）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-07 08:38:03]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-07 08:38:09]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-07 08:38:10]ℹ️ 🧭 应用暂无规则（com.hihonor.systemmanager）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-07 08:38:10]ℹ️ 🧱 规则未参与评估（com.hihonor.systemmanager）：已停用组[功能类-自动禁止应用跳转] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动禁止应用跳转"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-07 08:42:12]ℹ️ 🧱 规则未参与评估（com.hihonor.android.launcher）：已停用组[功能类-[不]添加小部件到桌面] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-[不]添加小部件到桌面"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-07 08:42:12]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-07 08:42:14]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-07 08:42:24]ℹ️ ❓ 规则未命中（com.nsfocus.ida.sdpclient.android）：201 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×197 · query_child_unavailable×4 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.nsfocus.app.proxy.android.ui.activity.AuthActivity","windowStartMs":1796604136465,"scans":201,"statuses":{"not_matched":197,"query_child_unav…
- [12-07 08:57:36]ℹ️ 🧱 规则未参与评估（com.hihonor.android.launcher）：已停用组[功能类-[不]添加小部件到桌面] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-[不]添加小部件到桌面"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-07 08:57:37]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-07 08:57:51]ℹ️ ❓ 规则未命中（com.alibaba.taurus.zhejiang）：155 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · query_child_unavailable×4 · not_matched×131 · node_unavailable×20 · 样本[规则2] ——上传日志可帮我们补规则 {"activityId":"com.alibaba.taurus.activity.HomeActivity","windowStartMs":1796605063201,"scans":155,"statuses":{"query_child_unavailable":4,"not_matched":131,"no…
- [12-07 08:57:52]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.alibaba.taurus.zhejiang）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-07 08:58:03]ℹ️ ❓ 规则未命中（com.alibaba.taurus.zhejiang）：36 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×23 · query_child_unavailable×5 · MatchTimeout×8 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.alibaba.taurus.activity.HomeActivity","windowStartMs":1796605071445,"scans":36,"statuses":{"not_matched":23,"query_child_unavailable":5,"Matc…
- [12-07 08:58:11]ℹ️ ❓ 规则未命中（com.alibaba.taurus.zhejiang）：193 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×183 · node_unavailable×10 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.alibaba.taurus.cdocuments.ui.activity.CDocumentsPreviewActivity","windowStartMs":1796605083198,"scans":193,"statuses":{"not_matched":183,"nod…
- [12-07 08:58:55]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.alibaba.taurus.zhejiang）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-07 08:59:55]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.alibaba.taurus.zhejiang）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-07 09:00:55]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.alibaba.taurus.zhejiang）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-07 09:01:55]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.alibaba.taurus.zhejiang）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-07 09:02:36]ℹ️ 🧱 规则未参与评估（com.tencent.mm）：已停用组[分段广告-朋友圈广告/功能类-微信设备快捷登录/功能类-自动授权登录 等45组] · 当前页面(LauncherUI)不适用规则 2 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-朋友圈广告","功能类-微信设备快捷登录","功能类-自动授权登录","功能类-微信读书网页版扫码登录自动授权","功能类-自动领取红包","功能类-自动[关闭]已抢完的红包","功能类-自动[选中]发送原图","功能类-…
- [12-07 09:02:40]ℹ️ 🧭 应用暂无规则（com.baidu.input_hihonor）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-07 09:04:10]ℹ️ ❓ 规则未命中（com.ss.android.article.news）：79 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·青少年模式-全局] · not_matched×49 · node_unavailable×18 · query_child_unavailable×2 · MatchTimeout×10 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.article.news.activity.MainActivity","windowStartMs":1796602082535,"scans":79,"statuses":{"not_matched":49,"node_unavailable":18,"q…
- [12-07 09:04:10]ℹ️ ❓ 规则未命中（com.doudoubird.weather）：12 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局] · not_matched×8 · query_child_unavailable×4 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.doudoubird.weather.StartActivity","windowStartMs":1796602375408,"scans":12,"statuses":{"not_matched":8,"query_child_unavailable":4},"groups":…
- [12-07 09:04:10]ℹ️ ❓ 规则未命中（com.nsfocus.ida.sdpclient.android）：20 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×15 · node_unavailable×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.nsfocus.app.proxy.android.ui.activity.MainActivity","windowStartMs":1796604144665,"scans":20,"statuses":{"not_matched":15,"node_unavailable":…
- [12-07 09:04:10]ℹ️ ❓ 规则未命中（com.alibaba.taurus.zhejiang）：32 轮评估未命中 · 组[订阅667·更新提示-全局 / 订阅667·青少年模式-全局 / 订阅667·开屏广告-全局] · not_matched×27 · MatchTimeout×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.alibaba.taurus.cdocuments.ui.activity.CDocumentsPreviewActivity","windowStartMs":1796605091203,"scans":32,"statuses":{"not_matched":27,"Match…

## 4. 异常与失败
（窗口内无警告/错误级记录）
- 上次崩溃堆栈: 无

## 5. 统计摘要
- 详细窗口(120 条内): 执行动作 1 · 动作失败 0 · 匹配未命中汇总 10 · 记录共 70 条
- 失败原因链: 规则未参与评估 21 · 点击后广告疑似仍在 0 · 引擎闸门拦截 19
- 跳过结果链: 已确认广告消失 0 · 结果未确认 1（eventId 关联动作行）
- 匹配性能窗口(最近样本): 事件→动作 3/3(n=1) · 动作API耗时 25/25(n=1)（p50/p95, ms）
- 应用触发榜: 百度贴吧(com.baidu.tieba) 1 次（动作执行口径，非确认跳过）

## 6. 日志说明
- 采集范围: 详细引擎日志表(上限 1200 条,本次取最近 120 条) + 触发记录表(上限 500 条,本次取 30 条) + 崩溃存档(≤20 份,非删除式读取)
- 统计口径: 「进程本次启动」计数为本次进程生命周期累计;「窗口」指本次上传所取日志条数范围;能耗口径与 7.15.14 一致(系数估算,非实测)
- 失败诊断链: 规则未参与评估(停用/不兼容/版本门槛/页面不适用) · 规则未命中(含首个未命中样本) · 动作失败(细分节点不可见/拒绝点击/手势缺失) · 点击后广告疑似仍在(代理信号) · 引擎闸门拦截
- 跳过结果状态机(v8.1.1): 动作成功后 8s 观察窗内——同规则不再命中或页面切换 → splash_dismissed；无后续证据 → result_unknown；同规则再次命中 → action_no_effect 链。同一 eventId 贯穿动作行与结果行
- 性能口径: p50/p95 为最近 64 个样本的分布，事件→动作为「事件到达→动作完成」粗口径（含排队），扫描→命中为单轮扫描内首个命中耗时
- 口径说明(v8.1.8): 「执行动作/触发/累计触发」= 动作执行成功，不等于广告确认消失；只有「已确认广告消失」才是确认口径（动作行与结果行经 eventId 关联）
- 脱敏说明: 手机号/身份证/邮箱/IPv4 在提交前后双层脱敏;屏幕内容不会上传;订阅与规则数据仅含包名/类名/选择器文本
