<!-- skip-ad-record:{"schema":2,"type":"engine-log","device":"ab4bc0d8","model":"vivo V2338A","android":"14","sdk":34,"ver":"2.1.49","code":98100,"ch":"72小时自动","at":"2026-12-23T16:41:12Z"} -->

## 0. 批次历史（本设备上传事务日志，最近 1 次）
| 时间 | 版本 | 动作 | 确认消失 | 未命中 | 失败 |
|---|---|---|---|---|---|
| 2026-12-24 00:41 | v2.1.49 | 1 | 1 | 22 | 0 |

## 1. 基本环境
- 应用: 开屏卫士 v2.1.49 (98100) · 通道 gkd
- 设备: vivo V2338A (PD2338), Android 14 (SDK 34)
- 上传设备号: ab4bc0d8（安装内稳定随机标识，用于日志归并关联，非硬件标识）
- 引擎状态: 无障碍服务运行中
- 上传时前台应用: 
- 进程本次启动: 无障碍事件 1038 · 规则扫描 435 · 拦截总数(累计) 1
- 上传通道: 72小时自动
- 能耗估算: 541 µWh（事件 1038×0.22 + 扫描 435×0.72，系数估算非实测）

## 2. 最新触发记录（最多 30 条）
- [12-24 00:13:36] ⚡ 执行动作（百度网盘 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/verify/fresh/7ms {"kind":"action_performed","message":"⚡ 执行动作（百度网盘 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/verify/fresh/7ms","actionType":"clickNode","result":true,"durationMs":4,"… · ✅已确认广告消失

## 3. 详细执行记录（引擎日志最近 120 条，时间正序；表内保留最近 1200 条）
- [12-24 00:10:17]ℹ️ 🧩 内嵌订阅已启用：id667的GKD订阅🚀（id=667 · 1014 款应用）
- [12-24 00:10:17]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-24 00:10:17]⚠️ 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := false，与首页「暂停防护」按钮语义一致）
- [12-24 00:10:17]ℹ️ 📦 厂商预装应用补充规则已合入本地订阅（批次 v13）：新增 14 款：com.hihonor.cloudmusic、com.hihonor.youku.video、com.hihonor.health、cn.longniu.pages、com.chuange.youjia、com.yxl.medicinemanager、com.zhaopin.social、com.douban.frodo、c
- [12-24 00:10:17]ℹ️ 🛡️ 豆瓣开屏误触治理（#2237）：上游订阅坐标点击组已默认停用，官方安全规则（文本/控件面，无坐标）已合入本地订阅——需要坐标兜底可在订阅页按应用重开
- [12-24 00:10:17]ℹ️ 🛡️ 微信朋友圈误触治理（#2302）：上游订阅朋友圈规则组已默认停用（头像启发式坐标 + 任意页返回键 = 误触源），官方精准版已合入本地订阅（默认关：文字/结构点击 + 隐藏广告标记坐标限 3 次 + 返回键只救广告落地页）——需要朋友圈广告跳过的请在订阅页开启官方组
- [12-24 00:10:17]ℹ️ 🛡️ 拼多多 back 误触治理（#2804）：上游订阅弹窗广告规则组已默认停用（返回键动作挂在首页主框架上——点个人中心被弹回首页的误触源），官方安全版已合入本地订阅（只点结构关闭钮，绝不按返回键）——需要弹窗跳过的请在订阅页开启安全版组
- [12-24 00:10:17]ℹ️ ⏸ 防护已暂停（暂停期间不匹配不点击）
- [12-24 00:10:20]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-24 00:10:29]ℹ️ 🔔 发现新版本 v2.1.49（顶部横幅已提示，下载见「版本」页）
- [12-24 00:11:12]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-24 00:11:14]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-24 00:11:43]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-24 00:11:43]ℹ️ ✅ 全局规则组审计：3 组启用、全局规则 4 条——开屏广告-全局链路健康（普通应用由全局组兜底命中）
- [12-24 00:11:43]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-24 00:11:43]ℹ️ ⏸️ 扫描未执行（matching_disabled）——引擎闸门拦截，广告不会被处理
- [12-24 00:11:45]ℹ️ 🧭 应用暂无规则（com.vivo.upslide）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-24 00:11:48]⚠️ 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := true，与首页「暂停防护」按钮语义一致）
- [12-24 00:12:56]ℹ️ 🧭 应用暂无规则（com.vivo.permissionmanager）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-24 00:13:35]ℹ️ 🧱 规则未参与评估（com.baidu.netdisk）：已停用组[全屏广告-弹窗广告/局部广告-卡片广告/更新提示 等7组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告-弹窗广告","局部广告-卡片广告","更新提示","权限提示-通知权限","评价提示","局部广告-悬浮广告","分段广告-暂不开启自动备份"],"versionFilteredRules":0,"activityFilt…
- [12-24 00:13:36]ℹ️ ⚡ 执行动作（百度网盘 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/verify/fresh/7ms {"kind":"action_performed","message":"⚡ 执行动作（百度网盘 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/verify/fresh/7ms","actionType":"clickNode","result":true,"durationMs":4,"…
- [12-24 00:13:50]ℹ️ ✅ 跳过结果确认（com.baidu.netdisk · 开屏广告-全局 · 规则）：目标消失+页面切换 · 13999ms 内取得证据 · E1-6scnx {"eventId":"E1-6scnx","appId":"com.baidu.netdisk","activityId":"com.baidu.netdisk.advertise.ui.SplashAdActivity","groupName":"开屏广告-全局","ruleName":"","evidence":…
- [12-24 00:13:51]ℹ️ 🧭 应用暂无规则（com.vivo.gamecube）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-24 00:13:59]ℹ️ ❓ 规则未命中（com.huluxia.gametools）：163 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×145 · node_unavailable×10 · query_child_unavailable×8 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.huluxia.ui.bbs.SoftwareCategoryActivity","windowStartMs":1798042430412,"scans":163,"statuses":{"not_matched":145,"node_unavailable":10,"query…
- [12-24 00:14:00]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.huluxia.gametools）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 00:15:11]ℹ️ ❓ 规则未命中（com.huluxia.gametools）：25 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×15 · node_unavailable×5 · MatchTimeout×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.huluxia.ui.bbs.SoftwareCategoryActivity","windowStartMs":1798042439022,"scans":25,"statuses":{"not_matched":15,"node_unavailable":5,"MatchTim…
- [12-24 00:15:20]ℹ️ ❓ 规则未命中（com.huluxia.gametools）：117 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×106 · node_unavailable×10 · query_child_unavailable×1 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.huluxia.ui.bbs.SoftwareCategoryActivity","windowStartMs":1798042511951,"scans":117,"statuses":{"not_matched":106,"node_unavailable":10,"query…
- [12-24 00:15:21]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.huluxia.gametools）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 00:16:21]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.huluxia.gametools）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 00:17:24]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.huluxia.gametools）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 00:17:30]ℹ️ ❓ 规则未命中（com.huluxia.gametools）：29 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×18 · node_unavailable×4 · query_child_unavailable×2 · MatchTimeout×5 · 样本[规则1] ——上传日志可帮我们补规则 {"activityId":"com.huluxia.ui.bbs.SoftwareCategoryActivity","windowStartMs":1798042520007,"scans":29,"statuses":{"not_matched":18,"node_unavailable":4,"query_ch…
- [12-24 00:17:38]ℹ️ ❓ 规则未命中（com.huluxia.gametools）：115 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×92 · node_unavailable×23 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.huluxia.ui.bbs.SoftwareCategoryActivity","windowStartMs":1798042650622,"scans":115,"statuses":{"not_matched":92,"node_unavailable":23},"group…
- [12-24 00:18:24]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.huluxia.gametools）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 00:19:25]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.huluxia.gametools）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 00:20:26]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.huluxia.gametools）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 00:21:29]ℹ️ ❓ 规则未命中（com.huluxia.gametools）：25 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×16 · MatchTimeout×9 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.huluxia.ui.bbs.SoftwareCategoryActivity","windowStartMs":1798042658868,"scans":25,"statuses":{"not_matched":16,"MatchTimeout":9},"groups":["订…
- [12-24 00:21:38]ℹ️ ❓ 规则未命中（com.huluxia.gametools）：135 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×110 · node_unavailable×25 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.huluxia.ui.bbs.TopicDetailActivity","windowStartMs":1798042889846,"scans":135,"statuses":{"not_matched":110,"node_unavailable":25},"groups":[…
- [12-24 00:21:41]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.huluxia.gametools）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 00:22:42]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.huluxia.gametools）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 00:23:43]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.huluxia.gametools）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 00:24:44]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.huluxia.gametools）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 00:25:50]ℹ️ ❓ 规则未命中（com.huluxia.gametools）：30 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · node_unavailable×5 · not_matched×20 · MatchTimeout×5 ——上传日志可帮我们补规则 {"activityId":"com.huluxia.ui.bbs.TopicDetailActivity","windowStartMs":1798042898214,"scans":30,"statuses":{"node_unavailable":5,"not_matched":20,"MatchTimeout"…
- [12-24 00:25:58]ℹ️ ❓ 规则未命中（com.huluxia.gametools）：137 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×112 · node_unavailable×25 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.huluxia.ui.bbs.TopicDetailActivity","windowStartMs":1798043150796,"scans":137,"statuses":{"not_matched":112,"node_unavailable":25},"groups":[…
- [12-24 00:26:00]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.huluxia.gametools）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 00:27:00]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.huluxia.gametools）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 00:27:46]ℹ️ ❓ 规则未命中（com.huluxia.gametools）：33 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×23 · node_unavailable×5 · MatchTimeout×5 · 样本[规则2] ——上传日志可帮我们补规则 {"activityId":"com.huluxia.ui.bbs.TopicDetailActivity","windowStartMs":1798043158808,"scans":33,"statuses":{"not_matched":23,"node_unavailable":5,"MatchTimeout"…
- [12-24 00:27:54]ℹ️ ❓ 规则未命中（com.huluxia.gametools）：140 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×115 · node_unavailable×25 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.huluxia.ui.bbs.TopicDetailActivity","windowStartMs":1798043266110,"scans":140,"statuses":{"not_matched":115,"node_unavailable":25},"groups":[…
- [12-24 00:28:00]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.huluxia.gametools）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 00:28:31]ℹ️ ❓ 规则未命中（com.huluxia.gametools）：30 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · node_unavailable×5 · not_matched×20 · MatchTimeout×5 ——上传日志可帮我们补规则 {"activityId":"com.huluxia.ui.bbs.TopicDetailActivity","windowStartMs":1798043274525,"scans":30,"statuses":{"node_unavailable":5,"not_matched":20,"MatchTimeout"…
- [12-24 00:28:39]ℹ️ ❓ 规则未命中（com.huluxia.gametools）：132 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×117 · node_unavailable×15 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.huluxia.ui.bbs.TopicDetailActivity","windowStartMs":1798043311575,"scans":132,"statuses":{"not_matched":117,"node_unavailable":15},"groups":[…
- [12-24 00:29:03]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.huluxia.gametools）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 00:30:04]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.huluxia.gametools）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 00:31:04]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.huluxia.gametools）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 00:32:05]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.huluxia.gametools）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 00:33:05]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.huluxia.gametools）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 00:33:47]ℹ️ ❓ 规则未命中（com.huluxia.gametools）：33 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×23 · node_unavailable×5 · MatchTimeout×5 · 样本[规则2] ——上传日志可帮我们补规则 {"activityId":"com.huluxia.ui.bbs.TopicDetailActivity","windowStartMs":1798043319575,"scans":33,"statuses":{"not_matched":23,"node_unavailable":5,"MatchTimeout"…
- [12-24 00:33:55]ℹ️ ❓ 规则未命中（com.huluxia.gametools）：140 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×115 · node_unavailable×25 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.huluxia.ui.bbs.TopicDetailActivity","windowStartMs":1798043627115,"scans":140,"statuses":{"not_matched":115,"node_unavailable":25},"groups":[…
- [12-24 00:34:08]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.huluxia.gametools）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 00:35:12]ℹ️ ❓ 规则未命中（com.huluxia.gametools）：30 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · node_unavailable×1 · not_matched×24 · MatchTimeout×5 · 样本[规则1] ——上传日志可帮我们补规则 {"activityId":"com.huluxia.ui.bbs.TopicDetailActivity","windowStartMs":1798043635602,"scans":30,"statuses":{"node_unavailable":1,"not_matched":24,"MatchTimeout"…
- [12-24 00:35:20]ℹ️ ❓ 规则未命中（com.huluxia.gametools）：130 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×105 · node_unavailable×25 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.huluxia.ui.bbs.TopicDetailActivity","windowStartMs":1798043712063,"scans":130,"statuses":{"not_matched":105,"node_unavailable":25},"groups":[…
- [12-24 00:35:22]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.huluxia.gametools）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 00:36:23]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.huluxia.gametools）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 00:36:55]ℹ️ ❓ 规则未命中（com.huluxia.gametools）：30 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · node_unavailable×5 · not_matched×20 · MatchTimeout×5 ——上传日志可帮我们补规则 {"activityId":"com.huluxia.ui.bbs.TopicDetailActivity","windowStartMs":1798043720408,"scans":30,"statuses":{"node_unavailable":5,"not_matched":20,"MatchTimeout"…
- [12-24 00:37:03]ℹ️ ❓ 规则未命中（com.huluxia.gametools）：135 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×115 · node_unavailable×20 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.huluxia.ui.bbs.TopicDetailActivity","windowStartMs":1798043815170,"scans":135,"statuses":{"not_matched":115,"node_unavailable":20},"groups":[…
- [12-24 00:37:25]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.huluxia.gametools）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 00:38:30]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.huluxia.gametools）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 00:39:34]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.huluxia.gametools）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 00:40:12]ℹ️ ❓ 规则未命中（com.huluxia.gametools）：35 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×25 · node_unavailable×5 · MatchTimeout×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.huluxia.ui.bbs.TopicDetailActivity","windowStartMs":1798043823332,"scans":35,"statuses":{"not_matched":25,"node_unavailable":5,"MatchTimeout"…
- [12-24 00:40:20]ℹ️ ❓ 规则未命中（com.huluxia.gametools）：135 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×105 · node_unavailable×30 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.huluxia.ui.bbs.TopicDetailActivity","windowStartMs":1798044012361,"scans":135,"statuses":{"not_matched":105,"node_unavailable":30},"groups":[…
- [12-24 00:40:51]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.huluxia.gametools）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 00:41:12]ℹ️ ❓ 规则未命中（com.huluxia.gametools）：30 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · node_unavailable×5 · not_matched×20 · MatchTimeout×5 ——上传日志可帮我们补规则 {"activityId":"com.huluxia.ui.bbs.TopicDetailActivity","windowStartMs":1798044049865,"scans":30,"statuses":{"node_unavailable":5,"not_matched":20,"MatchTimeout"…

## 4. 异常与失败
- [12-24 00:10:17] 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := false，与首页「暂停防护」按钮语义一致）
- [12-24 00:11:48] 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := true，与首页「暂停防护」按钮语义一致）
- 上次崩溃堆栈: 无

## 5. 统计摘要
- 详细窗口(120 条内): 执行动作 1 · 动作失败 0 · 匹配未命中汇总 22 · 记录共 71 条
- 失败原因链: 规则未参与评估 4 · 点击后广告疑似仍在 0 · 引擎闸门拦截 27
- 跳过结果链: 已确认广告消失 1 · 结果未确认 0（eventId 关联动作行）
- 匹配性能窗口(最近样本): 事件→动作 7/7(n=1) · 事件→首扫 1098/3385(n=64) · 动作API耗时 4/4(n=1)（p50/p95, ms）
- 检出通道窗口: 命中 n=1〔verify 1〕｜地板补偿派发 323 次
- 应用触发榜: 百度网盘(com.baidu.netdisk) 1 次（动作执行口径，非确认跳过）

## 6. 日志说明
- 采集范围: 详细引擎日志表(上限 1200 条,本次取最近 120 条) + 触发记录表(上限 500 条,本次取 30 条) + 崩溃存档(≤20 份,非删除式读取)
- 统计口径: 「进程本次启动」计数为本次进程生命周期累计;「窗口」指本次上传所取日志条数范围;能耗口径与 7.15.14 一致(系数估算,非实测)
- 失败诊断链: 规则未参与评估(停用/不兼容/版本门槛/页面不适用) · 规则未命中(含首个未命中样本) · 动作失败(细分节点不可见/拒绝点击/手势缺失) · 点击后广告疑似仍在(代理信号) · 引擎闸门拦截
- 跳过结果状态机(v8.1.1): 动作成功后 8s 观察窗内——同规则不再命中或页面切换 → splash_dismissed；无后续证据 → result_unknown；同规则再次命中 → action_no_effect 链。同一 eventId 贯穿动作行与结果行
- 性能口径: p50/p95 为最近 64 个样本的分布，事件→动作为「事件到达→动作完成」粗口径（含排队），扫描→命中为单轮扫描内首个命中耗时
- 口径说明(v8.1.8): 「执行动作/触发/累计触发」= 动作执行成功，不等于广告确认消失；只有「已确认广告消失」才是确认口径（动作行与结果行经 eventId 关联）
- 脱敏说明: 手机号/身份证/邮箱/IPv4 在提交前后双层脱敏;屏幕内容不会上传;订阅与规则数据仅含包名/类名/选择器文本
