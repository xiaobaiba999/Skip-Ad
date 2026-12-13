<!-- skip-ad-record:{"schema":2,"type":"engine-log","device":"d5eb7e4a","model":"OPPO PHY110","android":"17","sdk":37,"ver":"2.1.34","code":96600,"ch":"72小时自动","at":"2026-12-13T11:12:06Z"} -->

## 0. 批次历史（本设备上传事务日志，最近 1 次）
| 时间 | 版本 | 动作 | 确认消失 | 未命中 | 失败 |
|---|---|---|---|---|---|
| 2026-12-13 19:12 | v2.1.34 | 0 | 0 | 29 | 0 |

## 1. 基本环境
- 应用: 开屏卫士 v2.1.34 (96600) · 通道 gkd
- 设备: OPPO PHY110 (OP565FL1), Android 17 (SDK 37)
- 上传设备号: d5eb7e4a（安装内稳定随机标识，用于日志归并关联，非硬件标识）
- 引擎状态: 无障碍服务运行中
- 上传时前台应用: 
- 进程本次启动: 无障碍事件 3885 · 规则扫描 525 · 拦截总数(累计) 0
- 上传通道: 72小时自动
- 能耗估算: 1232 µWh（事件 3885×0.22 + 扫描 525×0.72，系数估算非实测）

## 2. 最新触发记录（最多 30 条）
（暂无触发记录：引擎尚未成功执行任何规则——结合第 3 节匹配未命中汇总可定位原因）

## 3. 详细执行记录（引擎日志最近 120 条，时间正序；表内保留最近 1200 条）
- [12-13 12:34:53]ℹ️ ⏸ 防护已暂停（暂停期间不匹配不点击）
- [12-13 12:34:53]ℹ️ 🧩 内嵌订阅已启用：id667的GKD订阅🚀（id=667 · 1014 款应用）
- [12-13 12:34:53]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-13 12:34:53]ℹ️ 📦 厂商预装应用补充规则已合入本地订阅（批次 v6）：新增 9 款：com.hihonor.cloudmusic、com.hihonor.youku.video、com.hihonor.health、cn.longniu.pages、com.chuange.youjia、com.yxl.medicinemanager、com.zhaopin.social、com.douban.frodo、com
- [12-13 12:34:53]ℹ️ 🛡️ 豆瓣开屏误触治理（#2237）：上游订阅坐标点击组已默认停用，官方安全规则（文本/控件面，无坐标）已合入本地订阅——需要坐标兜底可在订阅页按应用重开
- [12-13 12:34:53]ℹ️ 🛡️ 微信朋友圈误触治理（#2302）：上游订阅朋友圈规则组已默认停用（头像启发式坐标 + 任意页返回键 = 误触源），官方精准版已合入本地订阅（默认关：文字/结构点击 + 隐藏广告标记坐标限 3 次 + 返回键只救广告落地页）——需要朋友圈广告跳过的请在订阅页开启官方组
- [12-13 12:34:54]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-13 12:35:16]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-13 12:35:17]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-13 12:35:17]ℹ️ ⏸️ 扫描未执行（matching_disabled）——引擎闸门拦截，广告不会被处理
- [12-13 12:35:34]ℹ️ 🧭 应用暂无规则（com.oplus.notificationmanager）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-13 12:35:44]ℹ️ 🧭 应用暂无规则（com.oplus.securitypermission）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-13 12:35:49]ℹ️ 🧭 应用暂无规则（com.oplus.battery）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-13 12:36:16]ℹ️ 🧱 规则未参与评估（com.coolapk.market）：已停用组[分段广告-信息流广告/功能类-自动保存原图/功能类-消息已读自动[确定]] · 当前页面(FeedDetailActivityV8)不适用规则 9 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-信息流广告","功能类-自动保存原图","功能类-消息已读自动[确定]"],"versionFilteredRules":0,"activityFilteredRules":9}
- [12-13 12:36:17]ℹ️ ⏸️ 扫描未执行（matching_disabled）——引擎闸门拦截，广告不会被处理
- [12-13 12:36:20]ℹ️ 🧭 应用暂无规则（com.coloros.assistantscreen）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-13 12:36:40]ℹ️ 🧱 规则未参与评估（com.heytap.themestore）：当前页面(ThemeActivity)不适用规则 1 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":[],"versionFilteredRules":0,"activityFilteredRules":1}
- [12-13 12:37:26]ℹ️ ⏸️ 扫描未执行（matching_disabled）——引擎闸门拦截，广告不会被处理
- [12-13 12:38:26]ℹ️ ⏸️ 扫描未执行（matching_disabled）——引擎闸门拦截，广告不会被处理
- [12-13 12:39:09]ℹ️ 🧭 应用暂无规则（com.oplus.ota）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-13 12:39:30]ℹ️ ⏸️ 扫描未执行（matching_disabled）——引擎闸门拦截，广告不会被处理
- [12-13 12:40:42]ℹ️ ⏸️ 扫描未执行（matching_disabled）——引擎闸门拦截，广告不会被处理
- [12-13 12:40:47]ℹ️ 🧱 规则未参与评估（com.coloros.phonemanager）：已停用组[其他-风险应用提示] · 当前页面(SuperComputingFromVActivity)不适用规则 1 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["其他-风险应用提示"],"versionFilteredRules":0,"activityFilteredRules":1}
- [12-13 12:41:07]ℹ️ 🧱 规则未参与评估（com.heytap.market）：当前页面(MainActivity)不适用规则 2 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":[],"versionFilteredRules":0,"activityFilteredRules":2}
- [12-13 12:41:45]ℹ️ ⏸️ 扫描未执行（matching_disabled）——引擎闸门拦截，广告不会被处理
- [12-13 12:42:22]ℹ️ ▶ 防护已恢复（匹配+点击全开）
- [12-13 12:42:37]ℹ️ ❓ 规则未命中（com.app.zhust36ad1zy）：14 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×14 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.app.zhust36ad1zy.MainActivity","windowStartMs":1797136947388,"scans":14,"statuses":{"not_matched":14},"groups":["订阅667·开屏广告-全局","订阅667·更新提示-全…
- [12-13 12:42:45]ℹ️ ❓ 规则未命中（com.app.zhust36ad1zy）：86 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×77 · node_unavailable×8 · query_child_unavailable×1 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.app.zhust36ad1zy.DownActivity","windowStartMs":1797136957307,"scans":86,"statuses":{"not_matched":77,"node_unavailable":8,"query_child_unavai…
- [12-13 12:42:49]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.app.zhust36ad1zy）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-13 12:42:56]ℹ️ ❓ 规则未命中（com.app.zhust36ad1zy）：38 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×25 · MatchTimeout×13 · 样本[规则2] ——上传日志可帮我们补规则 {"activityId":"com.app.zhust36ad1zy.Web","windowStartMs":1797136965327,"scans":38,"statuses":{"not_matched":25,"MatchTimeout":13},"groups":["订阅667·开屏广告-全局","订阅6…
- [12-13 12:43:04]ℹ️ ❓ 规则未命中（com.app.zhust36ad1zy）：140 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×133 · node_unavailable×5 · query_child_unavailable×2 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.app.zhust36ad1zy.DownActivity","windowStartMs":1797136976347,"scans":140,"statuses":{"not_matched":133,"node_unavailable":5,"query_child_unav…
- [12-13 12:43:12]ℹ️ ❓ 规则未命中（com.app.zhust36ad1zy）：30 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · node_unavailable×5 · not_matched×20 · MatchTimeout×5 ——上传日志可帮我们补规则 {"activityId":"com.app.zhust36ad1zy.DownActivity","windowStartMs":1797136984600,"scans":30,"statuses":{"node_unavailable":5,"not_matched":20,"MatchTimeout":5},"…
- [12-13 12:43:13]ℹ️ 🧭 应用暂无规则（com.oplus.appdetail）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-13 12:43:13]ℹ️ 🧱 规则未参与评估（com.oplus.appdetail）：已停用组[功能类-自动安装应用/功能类-安装中高风险应用] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动安装应用","功能类-安装中高风险应用"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-13 12:43:26]ℹ️ ❓ 规则未命中（com.app.zhust36ad1zy）：20 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×20 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.app.zhust36ad1zy.DownActivity","windowStartMs":1797136992776,"scans":20,"statuses":{"not_matched":20},"groups":["订阅667·开屏广告-全局","订阅667·更新提示-全…
- [12-13 12:43:45]ℹ️ ❓ 规则未命中（com.sevenspace.jjxs）：88 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×68 · node_unavailable×20 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"org.jjxs.MainActivity","windowStartMs":1797137017545,"scans":88,"statuses":{"not_matched":68,"node_unavailable":20},"groups":["订阅667·开屏广告-全局","订阅…
- [12-13 12:44:04]ℹ️ ❓ 规则未命中（com.sevenspace.jjxs）：95 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×65 · node_unavailable×25 · MatchTimeout×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"org.jjxs.MainActivity","windowStartMs":1797137025555,"scans":95,"statuses":{"not_matched":65,"node_unavailable":25,"MatchTimeout":5},"groups":["订…
- [12-13 12:44:12]ℹ️ ❓ 规则未命中（com.sevenspace.jjxs）：58 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×53 · node_unavailable×5 · 样本[规则0] ——上传日志可帮我们补规则 {"windowStartMs":1797137044391,"scans":58,"statuses":{"not_matched":53,"node_unavailable":5},"groups":["订阅667·开屏广告-全局","订阅667·更新提示-全局","订阅667·青少年模式-全局"],"sample…
- [12-13 12:44:23]ℹ️ ❓ 规则未命中（net.yyssr.flclash）：133 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×107 · node_unavailable×24 · query_child_unavailable×2 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"net.yyssr.flclash.MainActivity","windowStartMs":1797137055416,"scans":133,"statuses":{"not_matched":107,"node_unavailable":24,"query_child_unavai…
- [12-13 12:44:51]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.sevenspace.jjxs）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-13 12:44:54]ℹ️ ❓ 规则未命中（com.sevenspace.jjxs）：30 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · node_unavailable×5 · not_matched×20 · MatchTimeout×5 ——上传日志可帮我们补规则 {"activityId":"org.jjxs.MainActivity","windowStartMs":1797137086384,"scans":30,"statuses":{"node_unavailable":5,"not_matched":20,"MatchTimeout":5},"groups":["订阅…
- [12-13 12:45:02]ℹ️ ❓ 规则未命中（com.sevenspace.jjxs）：100 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×90 · node_unavailable×10 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"org.jjxs.MainActivity","windowStartMs":1797137094473,"scans":100,"statuses":{"not_matched":90,"node_unavailable":10},"groups":["订阅667·开屏广告-全局","订…
- [12-13 12:45:08]ℹ️ ❓ 规则未命中（com.app.zhust36ad1zy）：51 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×46 · node_unavailable×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.app.zhust36ad1zy.DownActivity","windowStartMs":1797137006710,"scans":51,"statuses":{"not_matched":46,"node_unavailable":5},"groups":["订阅667·开…
- [12-13 12:45:17]ℹ️ ❓ 规则未命中（com.app.zhust36ad1zy）：80 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×70 · node_unavailable×10 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.app.zhust36ad1zy.DownActivity","windowStartMs":1797137108636,"scans":80,"statuses":{"not_matched":70,"node_unavailable":10},"groups":["订阅667·…
- [12-13 12:45:30]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.app.zhust36ad1zy）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-13 12:45:59]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-13 12:46:11]ℹ️ ❓ 规则未命中（com.emberpulse.voidstrider）：109 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×87 · node_unavailable×22 · 样本[规则0] ——上传日志可帮我们补规则 {"windowStartMs":1797137162907,"scans":109,"statuses":{"not_matched":87,"node_unavailable":22},"groups":["订阅667·开屏广告-全局","订阅667·更新提示-全局","订阅667·青少年模式-全局"],"samp…
- [12-13 12:46:19]ℹ️ ❓ 规则未命中（com.emberpulse.voidstrider）：106 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×86 · node_unavailable×20 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.videoshub.videos_hub_flutter.MainActivity","windowStartMs":1797137171126,"scans":106,"statuses":{"not_matched":86,"node_unavailable":20},"gro…
- [12-13 12:46:28]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.emberpulse.voidstrider）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-13 12:47:18]ℹ️ ❓ 规则未命中（com.emberpulse.voidstrider）：40 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×23 · node_unavailable×12 · MatchTimeout×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.videoshub.videos_hub_flutter.MainActivity","windowStartMs":1797137179316,"scans":40,"statuses":{"not_matched":23,"node_unavailable":12,"Match…
- [12-13 12:47:31]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.emberpulse.voidstrider）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-13 12:48:40]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.emberpulse.voidstrider）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-13 12:48:51]ℹ️ ❓ 规则未命中（com.sevenspace.jjxs）：55 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×40 · node_unavailable×15 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"org.jjxs.MainActivity","windowStartMs":1797137102628,"scans":55,"statuses":{"not_matched":40,"node_unavailable":15},"groups":["订阅667·开屏广告-全局","订阅…
- [12-13 12:48:59]ℹ️ ❓ 规则未命中（com.sevenspace.jjxs）：130 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×95 · node_unavailable×35 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"org.jjxs.MainActivity","windowStartMs":1797137331148,"scans":130,"statuses":{"not_matched":95,"node_unavailable":35},"groups":["订阅667·开屏广告-全局","订…
- [12-13 12:49:19]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.app.zhust36ad1zy）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-13 12:50:10]ℹ️ ❓ 规则未命中（com.bulnlucukq.nqmwtxfbdivjknz.snu.bju.nhw.rxhhhwi.sdvbaez）：191 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×176 · node_unavailable×15 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.x9m.xm.MainActivity","windowStartMs":1797137402248,"scans":191,"statuses":{"not_matched":176,"node_unavailable":15},"groups":["订阅667·开屏广告-全局"…
- [12-13 12:53:24]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.bulnlucukq.nqmwtxfbdivjknz.snu.bju.nhw.rxhhhwi.sdvbaez）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-13 12:58:00]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.bulnlucukq.nqmwtxfbdivjknz.snu.bju.nhw.rxhhhwi.sdvbaez）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-13 12:58:23]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-13 19:09:24]ℹ️ ❓ 规则未命中（com.bulnlucukq.nqmwtxfbdivjknz.snu.bju.nhw.rxhhhwi.sdvbaez）：25 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · node_unavailable×5 · not_matched×15 · MatchTimeout×5 ——上传日志可帮我们补规则 {"activityId":"com.x9m.xm.MainActivity","windowStartMs":1797137410794,"scans":25,"statuses":{"node_unavailable":5,"not_matched":15,"MatchTimeout":5},"groups":["…
- [12-13 19:09:36]ℹ️ ❓ 规则未命中（com.bulnlucukq.nqmwtxfbdivjknz.snu.bju.nhw.rxhhhwi.sdvbaez）：133 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×128 · node_unavailable×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.x9m.xm.MainActivity","windowStartMs":1797160164958,"scans":133,"statuses":{"not_matched":128,"node_unavailable":5},"groups":["订阅667·开屏广告-全局",…
- [12-13 19:09:45]ℹ️ ❓ 规则未命中（com.bulnlucukq.nqmwtxfbdivjknz.snu.bju.nhw.rxhhhwi.sdvbaez）：95 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×80 · node_unavailable×15 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.x9m.xm.MainActivity","windowStartMs":1797160176936,"scans":95,"statuses":{"not_matched":80,"node_unavailable":15},"groups":["订阅667·开屏广告-全局","…
- [12-13 19:10:00]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.bulnlucukq.nqmwtxfbdivjknz.snu.bju.nhw.rxhhhwi.sdvbaez）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-13 19:11:06]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.bulnlucukq.nqmwtxfbdivjknz.snu.bju.nhw.rxhhhwi.sdvbaez）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-13 19:12:06]ℹ️ ❓ 规则未命中（com.app.zhust36ad1zy）：174 轮评估未命中（节流汇总：7 窗口同款 · 自 1797137117272） · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×147 · MatchTimeout×18 · node_unavailable×5 · query_child_unava {"activityId":"com.app.zhust36ad1zy.MainActivity","windowStartMs":1797137117272,"scans":174,"statuses":{"not_matched":147,"MatchTimeout":18,"node_unavailable":5…
- [12-13 19:12:06]ℹ️ ❓ 规则未命中（com.android.packageinstaller）：5 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×5 · 样本[规则0] ——上传日志可帮我们补规则 {"windowStartMs":1797136993245,"scans":5,"statuses":{"not_matched":5},"groups":["订阅667·开屏广告-全局","订阅667·更新提示-全局","订阅667·青少年模式-全局"],"sampleRule":"规则0","sampleSele…
- [12-13 19:12:06]ℹ️ ❓ 规则未命中（com.sevenspace.jjxs）：20 轮评估未命中（节流汇总：1 窗口同款 · 自 1797137339708） · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×15 · MatchTimeout×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"org.jjxs.MainActivity","windowStartMs":1797137339708,"scans":20,"statuses":{"not_matched":15,"MatchTimeout":5},"groups":["订阅667·开屏广告-全局","订阅667·更…
- [12-13 19:12:06]ℹ️ ❓ 规则未命中（net.yyssr.flclash）：21 轮评估未命中 · 组[订阅667·青少年模式-全局 / 订阅667·开屏广告-全局 / 订阅667·更新提示-全局] · not_matched×11 · node_unavailable×5 · MatchTimeout×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"net.yyssr.flclash.MainActivity","windowStartMs":1797137063422,"scans":21,"statuses":{"not_matched":11,"node_unavailable":5,"MatchTimeout":5},"gro…
- [12-13 19:12:06]ℹ️ ❓ 规则未命中（com.emberpulse.voidstrider）：150 轮评估未命中（节流汇总：2 窗口同款 · 自 1797137238531） · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×113 · node_unavailable×32 · MatchTimeout×5 · 样本[规则0] ——上 {"activityId":"com.videoshub.videos_hub_flutter.MainActivity","windowStartMs":1797137238531,"scans":150,"statuses":{"not_matched":113,"node_unavailable":32,"Mat…
- [12-13 19:12:06]ℹ️ ❓ 规则未命中（com.bulnlucukq.nqmwtxfbdivjknz.snu.bju.nhw.rxhhhwi.sdvbaez）：18 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×9 · node_unavailable×4 · MatchTimeout×5 · 样本[规则0] ——上传日志 {"activityId":"com.x9m.xm.MainActivity","windowStartMs":1797160185648,"scans":18,"statuses":{"not_matched":9,"node_unavailable":4,"MatchTimeout":5},"groups":["订…

## 4. 异常与失败
（窗口内无警告/错误级记录）
- 上次崩溃堆栈: 无

## 5. 统计摘要
- 详细窗口(120 条内): 执行动作 0 · 动作失败 0 · 匹配未命中汇总 29 · 记录共 70 条
- 失败原因链: 规则未参与评估 9 · 点击后广告疑似仍在 0 · 引擎闸门拦截 18
- 应用触发榜: 暂无触发

## 6. 日志说明
- 采集范围: 详细引擎日志表(上限 1200 条,本次取最近 120 条) + 触发记录表(上限 500 条,本次取 30 条) + 崩溃存档(≤20 份,非删除式读取)
- 统计口径: 「进程本次启动」计数为本次进程生命周期累计;「窗口」指本次上传所取日志条数范围;能耗口径与 7.15.14 一致(系数估算,非实测)
- 失败诊断链: 规则未参与评估(停用/不兼容/版本门槛/页面不适用) · 规则未命中(含首个未命中样本) · 动作失败(细分节点不可见/拒绝点击/手势缺失) · 点击后广告疑似仍在(代理信号) · 引擎闸门拦截
- 跳过结果状态机(v8.1.1): 动作成功后 8s 观察窗内——同规则不再命中或页面切换 → splash_dismissed；无后续证据 → result_unknown；同规则再次命中 → action_no_effect 链。同一 eventId 贯穿动作行与结果行
- 性能口径: p50/p95 为最近 64 个样本的分布，事件→动作为「事件到达→动作完成」粗口径（含排队），扫描→命中为单轮扫描内首个命中耗时
- 口径说明(v8.1.8): 「执行动作/触发/累计触发」= 动作执行成功，不等于广告确认消失；只有「已确认广告消失」才是确认口径（动作行与结果行经 eventId 关联）
- 脱敏说明: 手机号/身份证/邮箱/IPv4 在提交前后双层脱敏;屏幕内容不会上传;订阅与规则数据仅含包名/类名/选择器文本
