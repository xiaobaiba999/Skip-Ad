<!-- skip-ad-record:{"schema":2,"type":"engine-log","device":"db8fb2e1","model":"HONOR ANN-AN00","android":"15","sdk":35,"ver":"2.1.49","code":98100,"ch":"72小时自动","at":"2026-12-24T14:06:14Z"} -->

## 0. 批次历史（本设备上传事务日志，最近 1 次）
| 时间 | 版本 | 动作 | 确认消失 | 未命中 | 失败 |
|---|---|---|---|---|---|
| 2026-12-24 22:06 | v2.1.49 | 0 | 0 | 14 | 0 |

## 1. 基本环境
- 应用: 开屏卫士 v2.1.49 (98100) · 通道 gkd
- 设备: HONOR ANN-AN00 (HNANN), Android 15 (SDK 35)
- 上传设备号: db8fb2e1（安装内稳定随机标识，用于日志归并关联，非硬件标识）
- 引擎状态: 无障碍服务运行中
- 上传时前台应用: 
- 进程本次启动: 无障碍事件 8121 · 规则扫描 391 · 拦截总数(累计) 0
- 上传通道: 72小时自动
- 能耗估算: 2067 µWh（事件 8121×0.22 + 扫描 391×0.72，系数估算非实测）

## 2. 最新触发记录（最多 30 条）
（暂无触发记录：引擎尚未成功执行任何规则——结合第 3 节匹配未命中汇总可定位原因）

## 3. 详细执行记录（引擎日志最近 120 条，时间正序；表内保留最近 1200 条）
- [12-24 19:35:08]⚠️ 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := false，与首页「暂停防护」按钮语义一致）
- [12-24 19:35:08]ℹ️ ⏸ 防护已暂停（暂停期间不匹配不点击）
- [12-24 19:35:09]ℹ️ 🧩 内嵌订阅已启用：id667的GKD订阅🚀（id=667 · 1014 款应用）
- [12-24 19:35:09]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-24 19:35:09]ℹ️ 📦 厂商预装应用补充规则已合入本地订阅（批次 v13）：新增 14 款：com.hihonor.cloudmusic、com.hihonor.youku.video、com.hihonor.health、cn.longniu.pages、com.chuange.youjia、com.yxl.medicinemanager、com.zhaopin.social、com.douban.frodo、c
- [12-24 19:35:09]ℹ️ 🛡️ 豆瓣开屏误触治理（#2237）：上游订阅坐标点击组已默认停用，官方安全规则（文本/控件面，无坐标）已合入本地订阅——需要坐标兜底可在订阅页按应用重开
- [12-24 19:35:09]ℹ️ 🛡️ 微信朋友圈误触治理（#2302）：上游订阅朋友圈规则组已默认停用（头像启发式坐标 + 任意页返回键 = 误触源），官方精准版已合入本地订阅（默认关：文字/结构点击 + 隐藏广告标记坐标限 3 次 + 返回键只救广告落地页）——需要朋友圈广告跳过的请在订阅页开启官方组
- [12-24 19:35:09]ℹ️ 🛡️ 拼多多 back 误触治理（#2804）：上游订阅弹窗广告规则组已默认停用（返回键动作挂在首页主框架上——点个人中心被弹回首页的误触源），官方安全版已合入本地订阅（只点结构关闭钮，绝不按返回键）——需要弹窗跳过的请在订阅页开启安全版组
- [12-24 19:35:11]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-24 19:36:11]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-24 19:36:11]ℹ️ ✅ 全局规则组审计：3 组启用、全局规则 4 条——开屏广告-全局链路健康（普通应用由全局组兜底命中）
- [12-24 19:36:12]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-24 19:36:12]ℹ️ ⏸️ 扫描未执行（matching_disabled）——引擎闸门拦截，广告不会被处理
- [12-24 19:36:17]⚠️ 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := true，与首页「暂停防护」按钮语义一致）
- [12-24 19:36:45]ℹ️ 🧭 应用暂无规则（com.hihonor.systemmanager）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-24 19:36:45]ℹ️ 🧱 规则未参与评估（com.hihonor.systemmanager）：已停用组[功能类-自动禁止应用跳转] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动禁止应用跳转"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-24 19:37:39]ℹ️ 🧱 规则未参与评估（com.hihonor.android.launcher）：已停用组[功能类-[不]添加小部件到桌面] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-[不]添加小部件到桌面"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-24 19:37:40]ℹ️ 🧭 应用暂无规则（com.hihonor.hiboard）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-24 19:40:23]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.twdt.maze.honor）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 19:40:23]ℹ️ 🧱 规则未参与评估（com.hihonor.appmarket）：已停用组[全屏广告-弹窗广告/局部广告-悬浮窗小广告/权限提示-通知权限 等6组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告-弹窗广告","局部广告-悬浮窗小广告","权限提示-通知权限","通知提示-个性化内容推荐提示","功能类-自动[查看更多]应用更新","功能类-安装应用时自动[忽略]安全检测"],"versionFilteredRule…
- [12-24 19:41:56]ℹ️ ❓ 规则未命中（com.hihonor.appmarket）：5 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.hihonor.appmarket.app.manage.uninstall.AppUninstallActivity","windowStartMs":1798112423895,"scans":5,"statuses":{"not_matched":5},"groups":["…
- [12-24 20:00:22]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-24 20:00:23]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-24 20:00:33]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-24 20:00:33]ℹ️ ✅ 全局规则组审计：3 组启用、全局规则 5 条——开屏广告-全局链路健康（普通应用由全局组兜底命中）
- [12-24 20:00:34]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-24 20:00:36]ℹ️ 🧱 规则未参与评估（com.hihonor.android.launcher）：已停用组[功能类-[不]添加小部件到桌面] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-[不]添加小部件到桌面"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-24 20:01:00]ℹ️ ❓ 规则未命中（com.ivyiot.IvySmart）：10 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×10 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.foscam.foscam.LoadActivity","windowStartMs":1798113641557,"scans":10,"statuses":{"not_matched":10},"groups":["订阅667·开屏广告-全局","订阅667·更新提示-全局",…
- [12-24 20:01:00]ℹ️ 🧭 应用暂无规则（com.hihonor.hiboard）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-24 20:05:08]ℹ️ 🧱 规则未参与评估（com.tencent.mm）：已停用组[分段广告-朋友圈广告/功能类-微信设备快捷登录/功能类-自动授权登录 等45组] · 当前页面(VideoActivity)不适用规则 17 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-朋友圈广告","功能类-微信设备快捷登录","功能类-自动授权登录","功能类-微信读书网页版扫码登录自动授权","功能类-自动领取红包","功能类-自动[关闭]已抢完的红包","功能类-自动[选中]发送原图","功能类-…
- [12-24 20:29:04]ℹ️ 🧱 规则未参与评估（com.hihonor.android.launcher）：已停用组[功能类-[不]添加小部件到桌面] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-[不]添加小部件到桌面"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-24 20:29:04]ℹ️ 🧭 应用暂无规则（com.hihonor.aod）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-24 20:32:52]ℹ️ ❓ 规则未命中（com.ivyiot.IvySmart）：5 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · MatchTimeout×5 ——上传日志可帮我们补规则 {"activityId":"com.foscam.foscam.LoadActivity","windowStartMs":1798113660888,"scans":5,"statuses":{"MatchTimeout":5},"groups":["订阅667·开屏广告-全局","订阅667·更新提示-全局","…
- [12-24 20:32:52]ℹ️ 🧱 规则未参与评估（com.phoenix.read）：已停用组[功能类-[上滑]继续看短剧/权限提示-通知权限] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-[上滑]继续看短剧","权限提示-通知权限"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-24 20:46:48]ℹ️ ❓ 规则未命中（com.phoenix.read）：1 轮评估未命中 · 组[订阅667·开屏广告-全局] · not_matched×1 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.component.shortvideo.impl.ShortSeriesActivity","windowStartMs":1798115573413,"scans":1,"statuses":{"not_matched":1},"groups":["订阅…
- [12-24 20:46:48]ℹ️ 🧭 应用暂无规则（com.hihonor.aod）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-24 20:46:48]ℹ️ 🧭 应用暂无规则（com.hihonor.android.totemweather）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-24 20:46:48]ℹ️ 🧱 规则未参与评估（com.hihonor.android.totemweather）：已停用组[局部广告-底部卡片广告/分段广告-卡片广告] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["局部广告-底部卡片广告","分段广告-卡片广告"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-24 21:23:45]ℹ️ 🧭 应用暂无规则（com.hihonor.android.totemweather）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-24 21:23:45]ℹ️ 🧭 应用暂无规则（com.hihonor.aod）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-24 21:23:45]ℹ️ 🧱 规则未参与评估（com.ss.android.ugc.aweme）：已停用组[局部广告/更新提示-关闭更新弹窗/功能类-自动[查看原图] 等30组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["局部广告","更新提示-关闭更新弹窗","功能类-自动[查看原图]","权限提示-通知权限","功能类-自动勾选原图","其他-休息提醒","全屏广告-小组件弹窗","全屏广告","权限提示-录音权限","权限提示-通讯录权限","…
- [12-24 21:26:32]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme）：15 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×15 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.main.MainActivity","windowStartMs":1798118625640,"scans":15,"statuses":{"not_matched":15},"groups":["订阅667·开屏广告"],"sampl…
- [12-24 21:26:32]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 21:31:18]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme）：1 轮评估未命中 · 组[订阅667·开屏广告] · MatchTimeout×1 ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.main.MainActivity","windowStartMs":1798118792282,"scans":1,"statuses":{"MatchTimeout":1},"groups":["订阅667·开屏广告"]}
- [12-24 21:33:53]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme）：14 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×14 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.playlet.videodetail.PlayletVideoPlayActivity","windowStartMs":1798119078647,"scans":14,"statuses":{"not_matched":14},"gr…
- [12-24 21:36:39]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme）：62 轮评估未命中 · 组[订阅667·开屏广告] · MatchTimeout×1 · not_matched×61 ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.playlet.videodetail.PlayletVideoPlayActivity","windowStartMs":1798119233384,"scans":62,"statuses":{"MatchTimeout":1,"not…
- [12-24 21:39:24]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme）：64 轮评估未命中 · 组[订阅667·开屏广告] · MatchTimeout×1 · not_matched×63 ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.playlet.videodetail.PlayletVideoPlayActivity","windowStartMs":1798119399866,"scans":64,"statuses":{"MatchTimeout":1,"not…
- [12-24 21:42:18]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme）：28 轮评估未命中 · 组[订阅667·开屏广告] · MatchTimeout×1 · not_matched×27 ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.playlet.videodetail.PlayletVideoPlayActivity","windowStartMs":1798119564580,"scans":28,"statuses":{"MatchTimeout":1,"not…
- [12-24 21:56:58]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme）：10 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×10 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.playlet.videodetail.PlayletVideoPlayActivity","windowStartMs":1798120322781,"scans":10,"statuses":{"not_matched":10},"gr…
- [12-24 22:01:42]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme）：33 轮评估未命中 · 组[订阅667·开屏广告] · MatchTimeout×1 · not_matched×32 ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.playlet.videodetail.PlayletVideoPlayActivity","windowStartMs":1798120618762,"scans":33,"statuses":{"MatchTimeout":1,"not…
- [12-24 22:01:42]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 22:06:14]ℹ️ ❓ 规则未命中（com.phoenix.read）：10 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · MatchTimeout×5 · node_unavailable×5 ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.component.shortvideo.impl.ShortSeriesActivity","windowStartMs":1798116408761,"scans":10,"statuses":{"MatchTimeout":5,"node_unavai…
- [12-24 22:06:14]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme）：1 轮评估未命中 · 组[订阅667·开屏广告] · MatchTimeout×1 ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.playlet.videodetail.PlayletVideoPlayActivity","windowStartMs":1798120902839,"scans":1,"statuses":{"MatchTimeout":1},"gro…

## 4. 异常与失败
- [12-24 19:35:08] 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := false，与首页「暂停防护」按钮语义一致）
- [12-24 19:36:17] 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := true，与首页「暂停防护」按钮语义一致）
- 上次崩溃堆栈: 无

## 5. 统计摘要
- 详细窗口(120 条内): 执行动作 0 · 动作失败 0 · 匹配未命中汇总 14 · 记录共 53 条
- 失败原因链: 规则未参与评估 13 · 点击后广告疑似仍在 0 · 引擎闸门拦截 4
- 检出通道窗口: 地板补偿派发 19 次
- 应用触发榜: 暂无触发

## 6. 日志说明
- 采集范围: 详细引擎日志表(上限 1200 条,本次取最近 120 条) + 触发记录表(上限 500 条,本次取 30 条) + 崩溃存档(≤20 份,非删除式读取)
- 统计口径: 「进程本次启动」计数为本次进程生命周期累计;「窗口」指本次上传所取日志条数范围;能耗口径与 7.15.14 一致(系数估算,非实测)
- 失败诊断链: 规则未参与评估(停用/不兼容/版本门槛/页面不适用) · 规则未命中(含首个未命中样本) · 动作失败(细分节点不可见/拒绝点击/手势缺失) · 点击后广告疑似仍在(代理信号) · 引擎闸门拦截
- 跳过结果状态机(v8.1.1): 动作成功后 8s 观察窗内——同规则不再命中或页面切换 → splash_dismissed；无后续证据 → result_unknown；同规则再次命中 → action_no_effect 链。同一 eventId 贯穿动作行与结果行
- 性能口径: p50/p95 为最近 64 个样本的分布，事件→动作为「事件到达→动作完成」粗口径（含排队），扫描→命中为单轮扫描内首个命中耗时
- 口径说明(v8.1.8): 「执行动作/触发/累计触发」= 动作执行成功，不等于广告确认消失；只有「已确认广告消失」才是确认口径（动作行与结果行经 eventId 关联）
- 脱敏说明: 手机号/身份证/邮箱/IPv4 在提交前后双层脱敏;屏幕内容不会上传;订阅与规则数据仅含包名/类名/选择器文本
