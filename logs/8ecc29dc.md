<!-- skip-ad-record:{"schema":2,"type":"engine-log","device":"8ecc29dc","model":"OPPO PKM110","android":"16","sdk":36,"ver":"2.1.49","code":98100,"ch":"72小时自动","at":"2026-12-26T12:53:55Z"} -->

## 0. 批次历史（本设备上传事务日志，最近 1 次）
| 时间 | 版本 | 动作 | 确认消失 | 未命中 | 失败 |
|---|---|---|---|---|---|
| 2026-12-26 20:53 | v2.1.49 | 2 | 1 | 14 | 0 |

## 1. 基本环境
- 应用: 开屏卫士 v2.1.49 (98100) · 通道 gkd
- 设备: OPPO PKM110 (OP5DD7L1), Android 16 (SDK 36)
- 上传设备号: 8ecc29dc（安装内稳定随机标识，用于日志归并关联，非硬件标识）
- 引擎状态: 无障碍服务运行中
- 上传时前台应用: 
- 进程本次启动: 无障碍事件 861 · 规则扫描 95 · 拦截总数(累计) 2
- 上传通道: 72小时自动
- 能耗估算: 257 µWh（事件 861×0.22 + 扫描 95×0.72，系数估算非实测）

## 2. 最新触发记录（最多 30 条）
- [12-26 19:21:26] ⚡ 执行动作（太极工具箱 · 更新提示-全局 · 规则）：clickNode · 成功 · 检出:/root/fresh/125ms {"kind":"action_performed","message":"⚡ 执行动作（太极工具箱 · 更新提示-全局 · 规则）：clickNode · 成功 · 检出:/root/fresh/125ms","actionType":"clickNode","result":true,"durationMs":77… · 🔁点击后广告疑似仍在
- [12-26 19:17:54] ⚡ 执行动作（享听 · 更新提示-全局 · 规则）：clickNode · 成功 · 检出:/event/fresh/52ms {"kind":"action_performed","message":"⚡ 执行动作（享听 · 更新提示-全局 · 规则）：clickNode · 成功 · 检出:/event/fresh/52ms","actionType":"clickNode","result":true,"durationMs":10,"d… · 🔁点击后广告疑似仍在

## 3. 详细执行记录（引擎日志最近 120 条，时间正序；表内保留最近 1200 条）
- [12-26 19:15:41]⚠️ 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := false，与首页「暂停防护」按钮语义一致）
- [12-26 19:15:42]ℹ️ 🧩 内嵌订阅已启用：id667的GKD订阅🚀（id=667 · 1014 款应用）
- [12-26 19:15:42]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-26 19:15:42]ℹ️ 📦 厂商预装应用补充规则已合入本地订阅（批次 v13）：新增 14 款：com.hihonor.cloudmusic、com.hihonor.youku.video、com.hihonor.health、cn.longniu.pages、com.chuange.youjia、com.yxl.medicinemanager、com.zhaopin.social、com.douban.frodo、c
- [12-26 19:15:42]ℹ️ 🛡️ 豆瓣开屏误触治理（#2237）：上游订阅坐标点击组已默认停用，官方安全规则（文本/控件面，无坐标）已合入本地订阅——需要坐标兜底可在订阅页按应用重开
- [12-26 19:15:42]ℹ️ 🛡️ 微信朋友圈误触治理（#2302）：上游订阅朋友圈规则组已默认停用（头像启发式坐标 + 任意页返回键 = 误触源），官方精准版已合入本地订阅（默认关：文字/结构点击 + 隐藏广告标记坐标限 3 次 + 返回键只救广告落地页）——需要朋友圈广告跳过的请在订阅页开启官方组
- [12-26 19:15:42]ℹ️ 🛡️ 拼多多 back 误触治理（#2804）：上游订阅弹窗广告规则组已默认停用（返回键动作挂在首页主框架上——点个人中心被弹回首页的误触源），官方安全版已合入本地订阅（只点结构关闭钮，绝不按返回键）——需要弹窗跳过的请在订阅页开启安全版组
- [12-26 19:15:43]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-26 19:15:47]ℹ️ 🔔 发现新版本 v2.1.76（顶部横幅已提示，下载见「版本」页）
- [12-26 19:17:15]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-26 19:17:15]ℹ️ ✅ 全局规则组审计：3 组启用、全局规则 4 条——开屏广告-全局链路健康（普通应用由全局组兜底命中）
- [12-26 19:17:16]ℹ️ ⏸️ 扫描未执行（matching_disabled）——引擎闸门拦截，广告不会被处理
- [12-26 19:17:20]⚠️ 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := true，与首页「暂停防护」按钮语义一致）
- [12-26 19:17:26]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-26 19:17:35]ℹ️ 🧭 应用暂无规则（com.heytap.quicksearchbox）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-26 19:17:39]ℹ️ 🧭 应用暂无规则（com.android.permissioncontroller）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-26 19:17:39]ℹ️ 🧱 规则未参与评估（com.android.permissioncontroller）：已停用组[权限提示-定位权限/权限提示-vivo-指定媒体内容] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["权限提示-定位权限","权限提示-vivo-指定媒体内容"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-26 19:17:45]ℹ️ 🧭 应用暂无规则（com.oplus.safecenter）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-26 19:17:51]ℹ️ ❓ 规则未命中（com.yf.lelian.hhts）：166 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · node_unavailable×15 · not_matched×150 · query_child_unavailable×1 ——上传日志可帮我们补规则 {"activityId":"com.yf.lelian.hhts.SplashActivity","windowStartMs":1798283857423,"scans":166,"statuses":{"node_unavailable":15,"not_matched":150,"query_child_una…
- [12-26 19:17:54]ℹ️ ⚡ 执行动作（享听 · 更新提示-全局 · 规则）：clickNode · 成功 · 检出:/event/fresh/52ms {"kind":"action_performed","message":"⚡ 执行动作（享听 · 更新提示-全局 · 规则）：clickNode · 成功 · 检出:/event/fresh/52ms","actionType":"clickNode","result":true,"durationMs":10,"d…
- [12-26 19:17:55]⚠️ 🔁 点击后广告疑似仍在（com.yf.lelian.hhts · 更新提示-全局 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E1-pqby ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-26 19:18:02]ℹ️ 🧭 应用暂无规则（com.oplus.notificationmanager）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-26 19:18:07]ℹ️ ❔ 跳过结果未确认（com.yf.lelian.hhts · 更新提示-全局 · 规则）：观察窗内无后续评估证据（页面可能已切换但无规则活动）· E1-pqby {"eventId":"E1-pqby","appId":"com.yf.lelian.hhts","activityId":"com.yf.lelian.hhts.BrowserActivity","groupName":"更新提示-全局","ruleName":"","evidence":"none","succe…
- [12-26 19:18:23]ℹ️ ❓ 规则未命中（com.heytap.browser）：63 轮评估未命中 · 组[订阅667·开屏广告-全局] · not_matched×59 · node_unavailable×4 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.android.browser.BrowserActivity","windowStartMs":1798283895291,"scans":63,"statuses":{"not_matched":59,"node_unavailable":4},"groups":["订阅667…
- [12-26 19:18:25]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.heytap.browser）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-26 19:18:31]ℹ️ ❓ 规则未命中（com.yf.lelian.hhts）：23 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×23 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.yf.lelian.hhts.BrowserActivity","windowStartMs":1798283887292,"scans":23,"statuses":{"not_matched":23},"groups":["订阅667·开屏广告-全局","订阅667·更新提示-…
- [12-26 19:18:33]ℹ️ ❓ 规则未命中（com.heytap.browser）：28 轮评估未命中 · 组[订阅667·开屏广告-全局] · not_matched×19 · query_child_unavailable×4 · MatchTimeout×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.android.browser.BrowserActivity","windowStartMs":1798283903401,"scans":28,"statuses":{"not_matched":19,"query_child_unavailable":4,"MatchTime…
- [12-26 19:18:41]ℹ️ ❓ 规则未命中（com.heytap.browser）：86 轮评估未命中 · 组[订阅667·开屏广告-全局] · query_child_unavailable×6 · not_matched×77 · node_unavailable×3 · 样本[规则2] ——上传日志可帮我们补规则 {"windowStartMs":1798283913701,"scans":86,"statuses":{"query_child_unavailable":6,"not_matched":77,"node_unavailable":3},"groups":["订阅667·开屏广告-全局"],"sampleRule"…
- [12-26 19:18:49]ℹ️ 🧭 应用暂无规则（com.oplus.appdetail）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-26 19:18:49]ℹ️ 🧱 规则未参与评估（com.oplus.appdetail）：已停用组[功能类-自动安装应用/功能类-安装中高风险应用] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动安装应用","功能类-安装中高风险应用"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-26 19:19:30]ℹ️ ❓ 规则未命中（com.heytap.browser）：18 轮评估未命中 · 组[订阅667·开屏广告-全局] · not_matched×16 · node_unavailable×1 · MatchTimeout×1 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.android.browser.BrowserActivity","windowStartMs":1798283921757,"scans":18,"statuses":{"not_matched":16,"node_unavailable":1,"MatchTimeout":1}…
- [12-26 19:19:32]ℹ️ ❓ 规则未命中（com.yf.lelian.hhts）：27 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×22 · node_unavailable×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.yf.lelian.hhts.BrowserActivity","windowStartMs":1798283911063,"scans":27,"statuses":{"not_matched":22,"node_unavailable":5},"groups":["订阅667·…
- [12-26 19:19:40]ℹ️ ❓ 规则未命中（com.yf.lelian.hhts）：220 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×215 · node_unavailable×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.yf.lelian.hhts.SplashActivity","windowStartMs":1798283972418,"scans":220,"statuses":{"not_matched":215,"node_unavailable":5},"groups":["订阅667…
- [12-26 19:19:44]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.yf.lelian.hhts）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-26 19:20:03]ℹ️ ❓ 规则未命中（com.yf.lelian.hhts）：40 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · node_unavailable×5 · not_matched×30 · MatchTimeout×5 ——上传日志可帮我们补规则 {"activityId":"com.qq.e.ads.PortraitADActivity","windowStartMs":1798283980601,"scans":40,"statuses":{"node_unavailable":5,"not_matched":30,"MatchTimeout":5},"gr…
- [12-26 19:20:11]ℹ️ ❓ 规则未命中（com.yf.lelian.hhts）：101 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×90 · node_unavailable×11 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.qq.e.ads.PortraitADActivity","windowStartMs":1798284003229,"scans":101,"statuses":{"not_matched":90,"node_unavailable":11},"groups":["订阅667·开…
- [12-26 19:20:29]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-26 19:20:30]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-26 19:20:42]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-26 19:20:42]ℹ️ ✅ 全局规则组审计：3 组启用、全局规则 5 条——开屏广告-全局链路健康（普通应用由全局组兜底命中）
- [12-26 19:20:42]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-26 19:20:56]ℹ️ 🧭 应用暂无规则（com.heytap.quicksearchbox）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-26 19:21:12]ℹ️ 🧭 应用暂无规则（com.oplus.safecenter）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-26 19:21:21]ℹ️ 🧭 应用暂无规则（com.oplus.securitypermission）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-26 19:21:26]ℹ️ ⚡ 执行动作（太极工具箱 · 更新提示-全局 · 规则）：clickNode · 成功 · 检出:/root/fresh/125ms {"kind":"action_performed","message":"⚡ 执行动作（太极工具箱 · 更新提示-全局 · 规则）：clickNode · 成功 · 检出:/root/fresh/125ms","actionType":"clickNode","result":true,"durationMs":77…
- [12-26 19:21:27]⚠️ 🔁 点击后广告疑似仍在（com.atomcloud.sensor · 更新提示-全局 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E1-u9py ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-26 19:21:34]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.atomcloud.sensor）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-26 19:21:37]ℹ️ 🧱 规则未参与评估（com.tencent.mobileqq）：已停用组[局部广告/分段广告/功能类-设备登录授权 等21组] · 当前页面(LoginActivity)不适用规则 1 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["局部广告","分段广告","功能类-设备登录授权","功能类-自动[勾选]同意协议","功能类-自动[勾选]原图","功能类-自动点击查看原图","更新提示","更新提示-消息页面-顶部","局部广告-聊天页面广告","局部广告-可…
- [12-26 19:21:37]ℹ️ ✅ 跳过结果确认（com.atomcloud.sensor · 更新提示-全局 · 规则）：页面切换 · 10762ms 内取得证据 · E1-u9py {"eventId":"E1-u9py","appId":"com.atomcloud.sensor","activityId":"com.atomcloud.sensor.MainActivity","groupName":"更新提示-全局","ruleName":"","evidence":"页面切换","succ…
- [12-26 19:21:43]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-26 19:52:24]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-26 20:14:21]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-26 20:26:07]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-26 20:29:08]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-26 20:31:39]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-26 20:31:51]ℹ️ ❓ 规则未命中（com.oplus.wallpapers）：116 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×91 · node_unavailable×25 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.oplus.wallpapers.personal.PersonalActivity","windowStartMs":1798288303035,"scans":116,"statuses":{"not_matched":91,"node_unavailable":25},"gr…
- [12-26 20:31:56]ℹ️ 🧭 应用暂无规则（com.oplus.notificationmanager）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-26 20:35:26]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-26 20:35:27]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-26 20:48:05]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-26 20:53:55]ℹ️ ❓ 规则未命中（com.google.android.music）：37 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×32 · node_unavailable×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.google.android.music.tombstone.TombstoneWebViewActivity","windowStartMs":1798284062040,"scans":37,"statuses":{"not_matched":32,"node_unavaila…
- [12-26 20:53:55]ℹ️ ❓ 规则未命中（com.tencent.mobileqq）：13 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×11 · node_unavailable×2 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.tencent.mobileqq.activity.LoginActivity","windowStartMs":1798284097216,"scans":13,"statuses":{"not_matched":11,"node_unavailable":2},"groups"…
- [12-26 20:53:55]ℹ️ ❓ 规则未命中（com.oplus.wallpapers）：77 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×71 · node_unavailable×5 · query_child_unavailable×1 · 样本[规则1] ——上传日志可帮我们补规则 {"activityId":"com.oplus.wallpapers.personal.PersonalActivity","windowStartMs":1798288311038,"scans":77,"statuses":{"not_matched":71,"node_unavailable":5,"query…

## 4. 异常与失败
- [12-26 19:15:41] 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := false，与首页「暂停防护」按钮语义一致）
- [12-26 19:17:20] 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := true，与首页「暂停防护」按钮语义一致）
- [12-26 19:17:55] 🔁 点击后广告疑似仍在（com.yf.lelian.hhts · 更新提示-全局 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E1-pqby ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-26 19:21:27] 🔁 点击后广告疑似仍在（com.atomcloud.sensor · 更新提示-全局 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E1-u9py ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- 上次崩溃堆栈: 无

## 5. 统计摘要
- 详细窗口(120 条内): 执行动作 2 · 动作失败 0 · 匹配未命中汇总 14 · 记录共 63 条
- 失败原因链: 规则未参与评估 9 · 点击后广告疑似仍在 2 · 引擎闸门拦截 11
- 跳过结果链: 已确认广告消失 1 · 结果未确认 1（eventId 关联动作行）
- 匹配性能窗口(最近样本): 事件→动作 125/125(n=1) · 事件→首扫 129/2272(n=64) · 动作API耗时 77/77(n=1)（p50/p95, ms）
- 检出通道窗口: 命中 n=1〔root 1〕｜地板补偿派发 112 次
- 应用触发榜: 太极工具箱(com.atomcloud.sensor) 1 次（动作执行口径，非确认跳过）
- 应用触发榜: 享听(com.yf.lelian.hhts) 1 次（动作执行口径，非确认跳过）

## 6. 日志说明
- 采集范围: 详细引擎日志表(上限 1200 条,本次取最近 120 条) + 触发记录表(上限 500 条,本次取 30 条) + 崩溃存档(≤20 份,非删除式读取)
- 统计口径: 「进程本次启动」计数为本次进程生命周期累计;「窗口」指本次上传所取日志条数范围;能耗口径与 7.15.14 一致(系数估算,非实测)
- 失败诊断链: 规则未参与评估(停用/不兼容/版本门槛/页面不适用) · 规则未命中(含首个未命中样本) · 动作失败(细分节点不可见/拒绝点击/手势缺失) · 点击后广告疑似仍在(代理信号) · 引擎闸门拦截
- 跳过结果状态机(v8.1.1): 动作成功后 8s 观察窗内——同规则不再命中或页面切换 → splash_dismissed；无后续证据 → result_unknown；同规则再次命中 → action_no_effect 链。同一 eventId 贯穿动作行与结果行
- 性能口径: p50/p95 为最近 64 个样本的分布，事件→动作为「事件到达→动作完成」粗口径（含排队），扫描→命中为单轮扫描内首个命中耗时
- 口径说明(v8.1.8): 「执行动作/触发/累计触发」= 动作执行成功，不等于广告确认消失；只有「已确认广告消失」才是确认口径（动作行与结果行经 eventId 关联）
- 脱敏说明: 手机号/身份证/邮箱/IPv4 在提交前后双层脱敏;屏幕内容不会上传;订阅与规则数据仅含包名/类名/选择器文本
