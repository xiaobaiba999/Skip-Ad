<!-- skip-ad-record:{"schema":2,"type":"engine-log","device":"4cabcc2c","model":"Redmi 2312DRAABC","android":"15","sdk":35,"ver":"2.1.49","code":98100,"ch":"72小时自动","at":"2026-12-31T16:29:11Z"} -->

## 0. 批次历史（本设备上传事务日志，最近 1 次）
| 时间 | 版本 | 动作 | 确认消失 | 未命中 | 失败 |
|---|---|---|---|---|---|
| 2027-01-01 00:29 | v2.1.49 | 2 | 1 | 28 | 0 |

## 1. 基本环境
- 应用: 开屏卫士 v2.1.49 (98100) · 通道 gkd
- 设备: Redmi 2312DRAABC (gold), Android 15 (SDK 35)
- 上传设备号: 4cabcc2c（安装内稳定随机标识，用于日志归并关联，非硬件标识）
- 引擎状态: 无障碍服务运行中
- 上传时前台应用: 
- 进程本次启动: 无障碍事件 4413 · 规则扫描 765 · 拦截总数(累计) 2
- 上传通道: 72小时自动
- 能耗估算: 1520 µWh（事件 4413×0.22 + 扫描 765×0.72，系数估算非实测）

## 2. 最新触发记录（最多 30 条）
- [01-01 00:15:47] ⚡ 执行动作（软件口袋 · 开屏广告-全局 · 规则）：clickCenter · 成功 · 检出:/event/fresh/93ms {"kind":"action_performed","message":"⚡ 执行动作（软件口袋 · 开屏广告-全局 · 规则）：clickCenter · 成功 · 检出:/event/fresh/93ms","actionType":"clickCenter","result":true,"durationMs"… · ✅已确认广告消失
- [01-01 00:15:46] ⚡ 执行动作（软件口袋 · 开屏广告-全局 · 规则）：clickCenter · 成功 · 检出:/root/fresh/236ms {"kind":"action_performed","message":"⚡ 执行动作（软件口袋 · 开屏广告-全局 · 规则）：clickCenter · 成功 · 检出:/root/fresh/236ms","actionType":"clickCenter","result":true,"durationMs"… · 🔁点击后广告疑似仍在

## 3. 详细执行记录（引擎日志最近 120 条，时间正序；表内保留最近 1200 条）
- [12-31 23:59:11]⚠️ 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := false，与首页「暂停防护」按钮语义一致）
- [12-31 23:59:13]ℹ️ 🧩 内嵌订阅已启用：id667的GKD订阅🚀（id=667 · 1014 款应用）
- [12-31 23:59:13]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-31 23:59:13]ℹ️ 📦 厂商预装应用补充规则已合入本地订阅（批次 v13）：新增 14 款：com.hihonor.cloudmusic、com.hihonor.youku.video、com.hihonor.health、cn.longniu.pages、com.chuange.youjia、com.yxl.medicinemanager、com.zhaopin.social、com.douban.frodo、c
- [12-31 23:59:13]ℹ️ 🛡️ 豆瓣开屏误触治理（#2237）：上游订阅坐标点击组已默认停用，官方安全规则（文本/控件面，无坐标）已合入本地订阅——需要坐标兜底可在订阅页按应用重开
- [12-31 23:59:13]ℹ️ 🛡️ 微信朋友圈误触治理（#2302）：上游订阅朋友圈规则组已默认停用（头像启发式坐标 + 任意页返回键 = 误触源），官方精准版已合入本地订阅（默认关：文字/结构点击 + 隐藏广告标记坐标限 3 次 + 返回键只救广告落地页）——需要朋友圈广告跳过的请在订阅页开启官方组
- [12-31 23:59:13]ℹ️ 🛡️ 拼多多 back 误触治理（#2804）：上游订阅弹窗广告规则组已默认停用（返回键动作挂在首页主框架上——点个人中心被弹回首页的误触源），官方安全版已合入本地订阅（只点结构关闭钮，绝不按返回键）——需要弹窗跳过的请在订阅页开启安全版组
- [12-31 23:59:15]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-31 23:59:23]ℹ️ ⏸ 防护已暂停（暂停期间不匹配不点击）
- [12-31 23:59:32]ℹ️ 🔔 发现新版本 v2.1.77（顶部横幅已提示，下载见「版本」页）
- [12-31 23:59:55]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-31 23:59:55]ℹ️ ✅ 全局规则组审计：3 组启用、全局规则 4 条——开屏广告-全局链路健康（普通应用由全局组兜底命中）
- [12-31 23:59:55]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-31 23:59:55]ℹ️ ⏸️ 扫描未执行（matching_disabled）——引擎闸门拦截，广告不会被处理
- [12-31 23:59:56]⚠️ ⚠️ 无障碍服务已断开（系统回收/手动关闭）
- [01-01 00:01:09]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [01-01 00:01:09]ℹ️ ⏸️ 扫描未执行（matching_disabled）——引擎闸门拦截，广告不会被处理
- [01-01 00:01:10]⚠️ ⚠️ 无障碍服务已断开（系统回收/手动关闭）
- [01-01 00:01:25]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [01-01 00:01:25]⚠️ 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := true，与首页「暂停防护」按钮语义一致）
- [01-01 00:01:25]⚠️ ⚠️ 无障碍服务已断开（系统回收/手动关闭）
- [01-01 00:01:30]⚠️ 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := false，与首页「暂停防护」按钮语义一致）
- [01-01 00:02:29]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [01-01 00:02:29]ℹ️ ⏸️ 扫描未执行（matching_disabled）——引擎闸门拦截，广告不会被处理
- [01-01 00:02:30]⚠️ 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := true，与首页「暂停防护」按钮语义一致）
- [01-01 00:02:32]ℹ️ 🧭 应用暂无规则（com.miui.securitycenter）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [01-01 00:02:48]ℹ️ 🧱 规则未参与评估（com.tencent.mobileqq）：已停用组[局部广告/分段广告/功能类-设备登录授权 等21组] · 当前页面(SplashActivity)不适用规则 1 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["局部广告","分段广告","功能类-设备登录授权","功能类-自动[勾选]同意协议","功能类-自动[勾选]原图","功能类-自动点击查看原图","更新提示","更新提示-消息页面-顶部","局部广告-聊天页面广告","局部广告-可…
- [01-01 00:02:58]ℹ️ ❓ 规则未命中（com.tencent.mobileqq）：61 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×61 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.tencent.mobileqq.activity.SplashActivity","windowStartMs":1798732969692,"scans":61,"statuses":{"not_matched":61},"groups":["订阅667·开屏广告"],"sam…
- [01-01 00:02:58]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.mobileqq）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [01-01 00:03:30]ℹ️ ❓ 规则未命中（com.tencent.mobileqq）：1 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×1 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.tencent.mobileqq.activity.QPublicTransFragmentActivity","windowStartMs":1798732978200,"scans":1,"statuses":{"not_matched":1},"groups":["订阅667…
- [01-01 00:03:38]ℹ️ ❓ 规则未命中（com.tencent.mobileqq）：100 轮评估未命中 · 组[订阅667·开屏广告 / 订阅667·开屏广告-QQ小程序开屏广告] · not_matched×99 · node_unavailable×1 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.tencent.mobileqq.activity.SplashActivity","windowStartMs":1798733010174,"scans":100,"statuses":{"not_matched":99,"node_unavailable":1},"group…
- [01-01 00:03:46]ℹ️ ❓ 规则未命中（com.tencent.mobileqq）：38 轮评估未命中 · 组[订阅667·开屏广告 / 订阅667·开屏广告-QQ小程序开屏广告] · not_matched×35 · MatchTimeout×3 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.tencent.mobileqq.mini.appbrand.ui.AppBrandUI","windowStartMs":1798733018499,"scans":38,"statuses":{"not_matched":35,"MatchTimeout":3},"groups…
- [01-01 00:03:59]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.mobileqq）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [01-01 00:05:00]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.mobileqq）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [01-01 00:05:33]ℹ️ 🧭 应用暂无规则（miui.systemui.plugin）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [01-01 00:05:36]ℹ️ 🧭 应用暂无规则（com.miui.personalassistant）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [01-01 00:05:52]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.quark.clouddrive）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [01-01 00:05:52]ℹ️ ❓ 规则未命中（com.quark.clouddrive）：76 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · query_child_unavailable×2 · not_matched×59 · node_unavailable×15 · 样本[规则2] ——上传日志可帮我们补规则 {"activityId":"com.ucpro.BrowserActivity","windowStartMs":1798733143816,"scans":76,"statuses":{"query_child_unavailable":2,"not_matched":59,"node_unavailable":1…
- [01-01 00:06:21]ℹ️ ❓ 规则未命中（com.tencent.mobileqq）：26 轮评估未命中 · 组[订阅667·开屏广告-QQ小程序开屏广告 / 订阅667·开屏广告] · not_matched×13 · MatchTimeout×13 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.tencent.mobileqq.mini.appbrand.ui.AppBrandUI","windowStartMs":1798733026865,"scans":26,"statuses":{"not_matched":13,"MatchTimeout":13},"group…
- [01-01 00:06:30]ℹ️ ❓ 规则未命中（com.tencent.mobileqq）：69 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×69 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.tencent.mobileqq.activity.MultiForwardActivity","windowStartMs":1798733181671,"scans":69,"statuses":{"not_matched":69},"groups":["订阅667·开屏广告"…
- [01-01 00:06:31]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.mobileqq）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [01-01 00:07:20]ℹ️ ❓ 规则未命中（com.tencent.mobileqq）：5 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.tencent.mobileqq.activity.MultiForwardActivity","windowStartMs":1798733190075,"scans":5,"statuses":{"not_matched":5},"groups":["订阅667·开屏广告"],…
- [01-01 00:07:28]ℹ️ ❓ 规则未命中（com.tencent.mobileqq）：75 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×75 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.tencent.mobileqq.activity.SplashActivity","windowStartMs":1798733240110,"scans":75,"statuses":{"not_matched":75},"groups":["订阅667·开屏广告"],"sam…
- [01-01 00:07:31]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.mobileqq）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [01-01 00:08:00]ℹ️ ❓ 规则未命中（com.tencent.mobileqq）：74 轮评估未命中 · 组[订阅667·开屏广告] · node_unavailable×1 · not_matched×73 ——上传日志可帮我们补规则 {"activityId":"com.tencent.mobileqq.activity.MultiForwardActivity","windowStartMs":1798733271361,"scans":74,"statuses":{"node_unavailable":1,"not_matched":73},"…
- [01-01 00:08:32]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.mobileqq）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [01-01 00:09:33]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.mobileqq）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [01-01 00:10:13]ℹ️ ❓ 规则未命中（com.tencent.mobileqq）：3 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×3 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.tencent.richframework.gallery.QQGalleryActivity","windowStartMs":1798733280015,"scans":3,"statuses":{"not_matched":3},"groups":["订阅667·开屏广告"]…
- [01-01 00:10:22]ℹ️ ❓ 规则未命中（com.tencent.mobileqq）：70 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×69 · node_unavailable×1 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.tencent.mobileqq.activity.SplashActivity","windowStartMs":1798733413669,"scans":70,"statuses":{"not_matched":69,"node_unavailable":1},"groups…
- [01-01 00:10:33]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.mobileqq）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [01-01 00:10:44]ℹ️ 🧭 应用暂无规则（com.miui.misound）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [01-01 00:11:21]ℹ️ ❓ 规则未命中（com.tencent.mobileqq）：3 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×3 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.tencent.mobileqq.activity.SplashActivity","windowStartMs":1798733422399,"scans":3,"statuses":{"not_matched":3},"groups":["订阅667·开屏广告"],"sampl…
- [01-01 00:11:23]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [01-01 00:11:29]ℹ️ ❓ 规则未命中（com.tencent.mobileqq）：73 轮评估未命中 · 组[订阅667·开屏广告 / 订阅667·开屏广告-QQ小程序开屏广告] · not_matched×73 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.tencent.mobileqq.activity.SplashActivity","windowStartMs":1798733481892,"scans":73,"statuses":{"not_matched":73},"groups":["订阅667·开屏广告","订阅66…
- [01-01 00:11:34]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.mobileqq）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [01-01 00:12:33]ℹ️ ❓ 规则未命中（com.tencent.mobileqq）：26 轮评估未命中 · 组[订阅667·开屏广告 / 订阅667·开屏广告-QQ小程序开屏广告] · not_matched×26 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.tencent.mobileqq.mini.appbrand.ui.AppBrandUI","windowStartMs":1798733489963,"scans":26,"statuses":{"not_matched":26},"groups":["订阅667·开屏广告","…
- [01-01 00:12:33]ℹ️ 🧭 应用暂无规则（com.miui.securitycenter）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [01-01 00:12:35]ℹ️ ❓ 规则未命中（com.quark.clouddrive）：10 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×1 · MatchTimeout×9 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ucpro.BrowserActivity","windowStartMs":1798733152329,"scans":10,"statuses":{"not_matched":1,"MatchTimeout":9},"groups":["订阅667·开屏广告-全局","订阅66…
- [01-01 00:12:43]ℹ️ ❓ 规则未命中（com.quark.clouddrive）：113 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×101 · node_unavailable×12 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ucpro.BrowserActivity","windowStartMs":1798733555693,"scans":113,"statuses":{"not_matched":101,"node_unavailable":12},"groups":["订阅667·开屏广告-全…
- [01-01 00:12:45]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.quark.clouddrive）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [01-01 00:12:51]ℹ️ ❓ 规则未命中（com.quark.clouddrive）：156 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×146 · node_unavailable×5 · MatchTimeout×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ucpro.BrowserActivity","windowStartMs":1798733563816,"scans":156,"statuses":{"not_matched":146,"node_unavailable":5,"MatchTimeout":5},"groups…
- [01-01 00:13:08]ℹ️ ❓ 规则未命中（com.quark.clouddrive）：87 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×79 · query_child_unavailable×4 · node_unavailable×4 · 样本[规则2] ——上传日志可帮我们补规则 {"activityId":"com.ucpro.BrowserActivity","windowStartMs":1798733579997,"scans":87,"statuses":{"not_matched":79,"query_child_unavailable":4,"node_unavailable":4…
- [01-01 00:13:34]ℹ️ 🧱 规则未参与评估（com.xunlei.downloadprovider）：已停用组[分段广告/全屏广告/更新提示 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告","全屏广告","更新提示","局部广告-卡片广告","权限提示-通知权限"],"versionFilteredRules":0,"activityFilteredRules":0}
- [01-01 00:13:40]ℹ️ 🧱 规则未参与评估（com.tencent.mobileqq）：已停用组[局部广告/分段广告/功能类-设备登录授权 等21组] · 当前页面(SplashActivity)不适用规则 1 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["局部广告","分段广告","功能类-设备登录授权","功能类-自动[勾选]同意协议","功能类-自动[勾选]原图","功能类-自动点击查看原图","更新提示","更新提示-消息页面-顶部","局部广告-聊天页面广告","局部广告-可…
- [01-01 00:13:40]ℹ️ ❓ 规则未命中（com.tencent.mobileqq）：6 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×4 · node_unavailable×2 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.tencent.mobileqq.activity.SplashActivity","windowStartMs":1798733553569,"scans":6,"statuses":{"not_matched":4,"node_unavailable":2},"groups":…
- [01-01 00:13:49]ℹ️ ❓ 规则未命中（com.tencent.mobileqq）：54 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×52 · node_unavailable×2 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.tencent.mobileqq.activity.SplashActivity","windowStartMs":1798733620971,"scans":54,"statuses":{"not_matched":52,"node_unavailable":2},"groups…
- [01-01 00:13:51]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.mobileqq）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [01-01 00:14:10]ℹ️ ❓ 规则未命中（com.tencent.mobileqq）：7 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×7 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.tencent.richframework.gallery.QQGalleryActivity","windowStartMs":1798733629009,"scans":7,"statuses":{"not_matched":7},"groups":["订阅667·开屏广告"]…
- [01-01 00:14:18]ℹ️ ❓ 规则未命中（com.tencent.mobileqq）：46 轮评估未命中 · 组[订阅667·开屏广告-QQ小程序开屏广告 / 订阅667·开屏广告] · not_matched×23 · MatchTimeout×23 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.tencent.mobileqq.mini.appbrand.ui.AppBrandUI","windowStartMs":1798733650412,"scans":46,"statuses":{"not_matched":23,"MatchTimeout":23},"group…
- [01-01 00:14:52]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.mobileqq）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [01-01 00:15:46]ℹ️ ⚡ 执行动作（软件口袋 · 开屏广告-全局 · 规则）：clickCenter · 成功 · 检出:/root/fresh/236ms {"kind":"action_performed","message":"⚡ 执行动作（软件口袋 · 开屏广告-全局 · 规则）：clickCenter · 成功 · 检出:/root/fresh/236ms","actionType":"clickCenter","result":true,"durationMs"…
- [01-01 00:15:46]⚠️ 🔁 点击后广告疑似仍在（com.rjkd.ruanku1222 · 开屏广告-全局 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E1-8ulnq ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [01-01 00:15:47]ℹ️ ⚡ 执行动作（软件口袋 · 开屏广告-全局 · 规则）：clickCenter · 成功 · 检出:/event/fresh/93ms {"kind":"action_performed","message":"⚡ 执行动作（软件口袋 · 开屏广告-全局 · 规则）：clickCenter · 成功 · 检出:/event/fresh/93ms","actionType":"clickCenter","result":true,"durationMs"…
- [01-01 00:15:54]ℹ️ 🧭 应用暂无规则（com.miui.packageinstaller）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [01-01 00:15:57]ℹ️ 🧭 应用暂无规则（com.android.browser）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [01-01 00:15:58]ℹ️ ✅ 跳过结果确认（com.rjkd.ruanku1222 · 开屏广告-全局 · 规则）：页面切换 · 10820ms 内取得证据 · E2-8umm8 {"eventId":"E2-8umm8","appId":"com.rjkd.ruanku1222","activityId":"com.simple.activity.StartActivity","groupName":"开屏广告-全局","ruleName":"","evidence":"页面切换","succ…
- [01-01 00:16:01]ℹ️ 🧱 规则未参与评估（com.android.browser）：已停用组[局部广告-关闭[个性推荐开启提示]/分段广告-主页信息流广告/局部广告-搜索结果页底部必应推荐卡片 等4组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["局部广告-关闭[个性推荐开启提示]","分段广告-主页信息流广告","局部广告-搜索结果页底部必应推荐卡片","分段广告-小说阅读页面广告"],"versionFilteredRules":0,"activityFilteredRu…
- [01-01 00:16:02]ℹ️ 🧭 应用暂无规则（miui.systemui.plugin）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [01-01 00:16:26]ℹ️ ⏸ 防护已暂停（暂停期间不匹配不点击）
- [01-01 00:16:26]ℹ️ ⏸️ 扫描未执行（matching_disabled）——引擎闸门拦截，广告不会被处理
- [01-01 00:16:34]ℹ️ 🧱 规则未参与评估（com.miui.gallery）：已停用组[功能类-删除时勾选[同时从云端删除]/功能类-流量同步自动点击[继续同步]/其他-图片保存成功弹窗] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-删除时勾选[同时从云端删除]","功能类-流量同步自动点击[继续同步]","其他-图片保存成功弹窗"],"versionFilteredRules":0,"activityFilteredRules":0}
- [01-01 00:16:38]ℹ️ 🧭 应用暂无规则（com.miui.personalassistant）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [01-01 00:16:47]ℹ️ 🧭 应用暂无规则（com.android.fileexplorer）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [01-01 00:17:10]ℹ️ 🧱 规则未参与评估（android）：已停用组[功能类-app无响应-关闭/功能类-VIVO-继续使用VPN] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-app无响应-关闭","功能类-VIVO-继续使用VPN"],"versionFilteredRules":0,"activityFilteredRules":0}
- [01-01 00:17:27]ℹ️ ⏸️ 扫描未执行（matching_disabled）——引擎闸门拦截，广告不会被处理
- [01-01 00:18:28]ℹ️ ⏸️ 扫描未执行（matching_disabled）——引擎闸门拦截，广告不会被处理
- [01-01 00:19:30]ℹ️ ⏸️ 扫描未执行（matching_disabled）——引擎闸门拦截，广告不会被处理
- [01-01 00:20:31]ℹ️ ⏸️ 扫描未执行（matching_disabled）——引擎闸门拦截，广告不会被处理
- [01-01 00:21:31]ℹ️ ⏸️ 扫描未执行（matching_disabled）——引擎闸门拦截，广告不会被处理
- [01-01 00:22:31]ℹ️ ⏸️ 扫描未执行（matching_disabled）——引擎闸门拦截，广告不会被处理
- [01-01 00:22:44]ℹ️ 🧭 应用暂无规则（com.miui.securitycenter）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [01-01 00:23:15]ℹ️ 🧭 应用暂无规则（com.miui.securitymanager）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [01-01 00:23:15]ℹ️ 🧱 规则未参与评估（com.miui.securitycenter）：已停用组[功能类-USB安装应用,自动点击[继续安装]/功能类-禁止获取定位/功能类-使用返回退出时直接点击[退出] 等10组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-USB安装应用,自动点击[继续安装]","功能类-禁止获取定位","功能类-使用返回退出时直接点击[退出]","功能类-电量已低于20%","功能类-高敏感权限自动确定","功能类-应用信息页-自启动提示","功能类-自动允…
- [01-01 00:23:26]ℹ️ 🧭 应用暂无规则（com.miui.cleanmaster）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [01-01 00:23:26]ℹ️ 🧱 规则未参与评估（com.miui.cleanmaster）：已停用组[全屏广告-添加桌面图标提示] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告-添加桌面图标提示"],"versionFilteredRules":0,"activityFilteredRules":0}
- [01-01 00:23:27]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [01-01 00:23:32]ℹ️ ⏸️ 扫描未执行（matching_disabled）——引擎闸门拦截，广告不会被处理
- [01-01 00:24:32]ℹ️ ⏸️ 扫描未执行（matching_disabled）——引擎闸门拦截，广告不会被处理
- [01-01 00:24:54]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [01-01 00:25:02]ℹ️ 🧱 规则未参与评估（com.miui.packageinstaller）：已停用组[功能类-放弃开启安全守护/功能类-自动安装/更新应用/功能类-自动允许应用安装软件 等9组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-放弃开启安全守护","功能类-自动安装/更新应用","功能类-自动允许应用安装软件","功能类-安装来源不可信","功能类-关闭备案信息弹窗","功能类-无视风险继续安装","功能类-自动勾选[已了解此应用存在风险]","功…
- [01-01 00:25:33]ℹ️ ⏸️ 扫描未执行（matching_disabled）——引擎闸门拦截，广告不会被处理
- [01-01 00:26:21]ℹ️ 🧭 应用暂无规则（miui.systemui.plugin）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [01-01 00:26:33]ℹ️ ⏸️ 扫描未执行（matching_disabled）——引擎闸门拦截，广告不会被处理
- [01-01 00:26:59]ℹ️ 🧭 应用暂无规则（com.miui.packageinstaller）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [01-01 00:27:25]ℹ️ 🧭 应用暂无规则（com.xiaomi.account）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [01-01 00:27:34]ℹ️ ⏸️ 扫描未执行（matching_disabled）——引擎闸门拦截，广告不会被处理
- [01-01 00:28:38]ℹ️ ⏸️ 扫描未执行（matching_disabled）——引擎闸门拦截，广告不会被处理
- [01-01 00:29:11]ℹ️ ❓ 规则未命中（com.tencent.mobileqq）：6 轮评估未命中 · 组[订阅667·开屏广告-QQ小程序开屏广告 / 订阅667·开屏广告] · not_matched×3 · MatchTimeout×3 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.tencent.mobileqq.mini.appbrand.ui.AppBrandUI","windowStartMs":1798733658729,"scans":6,"statuses":{"not_matched":3,"MatchTimeout":3},"groups":…
- [01-01 00:29:11]ℹ️ ❓ 规则未命中（com.quark.clouddrive）：19 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · query_child_unavailable×3 · not_matched×7 · MatchTimeout×9 · 样本[规则2] ——上传日志可帮我们补规则 {"activityId":"com.ucpro.BrowserActivity","windowStartMs":1798733588060,"scans":19,"statuses":{"query_child_unavailable":3,"not_matched":7,"MatchTimeout":9},"gr…
- [01-01 00:29:11]ℹ️ ❓ 规则未命中（com.lbe.security.miui）：20 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×20 · 样本[规则0] ——上传日志可帮我们补规则 {"windowStartMs":1798733578432,"scans":20,"statuses":{"not_matched":20},"groups":["订阅667·开屏广告-全局","订阅667·更新提示-全局","订阅667·青少年模式-全局"],"sampleRule":"规则0","sampleSe…
- [01-01 00:29:11]ℹ️ ❓ 规则未命中（com.xunlei.downloadprovider）：17 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×11 · node_unavailable×6 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.xunlei.downloadprovider.launch.LaunchActivity","windowStartMs":1798733615330,"scans":17,"statuses":{"not_matched":11,"node_unavailable":6},"g…
- [01-01 00:29:11]ℹ️ ❓ 规则未命中（com.miui.systemAdSolution）：23 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×23 · 样本[规则0] ——上传日志可帮我们补规则 {"windowStartMs":1798733758532,"scans":23,"statuses":{"not_matched":23},"groups":["订阅667·开屏广告-全局","订阅667·更新提示-全局","订阅667·青少年模式-全局"],"sampleRule":"规则0","sampleSe…

## 4. 异常与失败
- [12-31 23:59:11] 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := false，与首页「暂停防护」按钮语义一致）
- [12-31 23:59:56] ⚠️ 无障碍服务已断开（系统回收/手动关闭）
- [01-01 00:01:10] ⚠️ 无障碍服务已断开（系统回收/手动关闭）
- [01-01 00:01:25] 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := true，与首页「暂停防护」按钮语义一致）
- [01-01 00:01:25] ⚠️ 无障碍服务已断开（系统回收/手动关闭）
- [01-01 00:01:30] 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := false，与首页「暂停防护」按钮语义一致）
- [01-01 00:02:30] 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := true，与首页「暂停防护」按钮语义一致）
- [01-01 00:15:46] 🔁 点击后广告疑似仍在（com.rjkd.ruanku1222 · 开屏广告-全局 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E1-8ulnq ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- 上次崩溃堆栈: 无

## 5. 统计摘要
- 详细窗口(120 条内): 执行动作 2 · 动作失败 0 · 匹配未命中汇总 28 · 记录共 112 条
- 失败原因链: 规则未参与评估 13 · 点击后广告疑似仍在 1 · 引擎闸门拦截 30
- 跳过结果链: 已确认广告消失 1 · 结果未确认 0（eventId 关联动作行）
- 匹配性能窗口(最近样本): 事件→动作 93/93(n=2) · 事件→首扫 57/802(n=64) · 动作API耗时 154/154(n=2)（p50/p95, ms）
- 检出通道窗口: 命中 n=2〔root 1 · event 1〕｜地板补偿派发 918 次
- 应用触发榜: 软件口袋(com.rjkd.ruanku1222) 2 次（动作执行口径，非确认跳过）

## 6. 日志说明
- 采集范围: 详细引擎日志表(上限 1200 条,本次取最近 120 条) + 触发记录表(上限 500 条,本次取 30 条) + 崩溃存档(≤20 份,非删除式读取)
- 统计口径: 「进程本次启动」计数为本次进程生命周期累计;「窗口」指本次上传所取日志条数范围;能耗口径与 7.15.14 一致(系数估算,非实测)
- 失败诊断链: 规则未参与评估(停用/不兼容/版本门槛/页面不适用) · 规则未命中(含首个未命中样本) · 动作失败(细分节点不可见/拒绝点击/手势缺失) · 点击后广告疑似仍在(代理信号) · 引擎闸门拦截
- 跳过结果状态机(v8.1.1): 动作成功后 8s 观察窗内——同规则不再命中或页面切换 → splash_dismissed；无后续证据 → result_unknown；同规则再次命中 → action_no_effect 链。同一 eventId 贯穿动作行与结果行
- 性能口径: p50/p95 为最近 64 个样本的分布，事件→动作为「事件到达→动作完成」粗口径（含排队），扫描→命中为单轮扫描内首个命中耗时
- 口径说明(v8.1.8): 「执行动作/触发/累计触发」= 动作执行成功，不等于广告确认消失；只有「已确认广告消失」才是确认口径（动作行与结果行经 eventId 关联）
- 脱敏说明: 手机号/身份证/邮箱/IPv4 在提交前后双层脱敏;屏幕内容不会上传;订阅与规则数据仅含包名/类名/选择器文本
