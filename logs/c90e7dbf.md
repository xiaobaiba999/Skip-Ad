<!-- skip-ad-record:{"schema":2,"type":"engine-log","device":"c90e7dbf","model":"OPPO PLG110","android":"17","sdk":37,"ver":"2.1.49","code":98100,"ch":"72小时自动","at":"2026-12-22T13:45:20Z"} -->

## 0. 批次历史（本设备上传事务日志，最近 1 次）
| 时间 | 版本 | 动作 | 确认消失 | 未命中 | 失败 |
|---|---|---|---|---|---|
| 2026-12-22 21:45 | v2.1.49 | 3 | 2 | 25 | 0 |

## 1. 基本环境
- 应用: 开屏卫士 v2.1.49 (98100) · 通道 gkd
- 设备: OPPO PLG110 (OP5E11L1), Android 17 (SDK 37)
- 上传设备号: c90e7dbf（安装内稳定随机标识，用于日志归并关联，非硬件标识）
- 引擎状态: 无障碍服务运行中
- 上传时前台应用: com.ss.android.ugc.aweme
- 进程本次启动: 无障碍事件 2958 · 规则扫描 1206 · 拦截总数(累计) 3
- 上传通道: 72小时自动
- 能耗估算: 1518 µWh（事件 2958×0.22 + 扫描 1206×0.72，系数估算非实测）

## 2. 最新触发记录（最多 30 条）
- [12-22 21:26:31] ⚡ 执行动作（iDroid · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/root/fresh/30ms {"kind":"action_performed","message":"⚡ 执行动作（iDroid · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/root/fresh/30ms","actionType":"clickNode","result":true,"durationMs":4,… · 🔁点击后广告疑似仍在
- [12-22 21:19:54] ⚡ 执行动作（葫芦侠 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/root/fresh/10ms {"kind":"action_performed","message":"⚡ 执行动作（葫芦侠 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/root/fresh/10ms","actionType":"clickNode","result":true,"durationMs":12,"d… · ✅已确认广告消失
- [12-22 21:17:48] ⚡ 执行动作（快递100 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/root/fresh/1ms {"kind":"action_performed","message":"⚡ 执行动作（快递100 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/root/fresh/1ms","actionType":"clickNode","result":true,"durationMs":26,"… · 🔁点击后广告疑似仍在

## 3. 详细执行记录（引擎日志最近 120 条，时间正序；表内保留最近 1200 条）
- [12-22 21:05:29]⚠️ 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := false，与首页「暂停防护」按钮语义一致）
- [12-22 21:05:29]ℹ️ 🧩 内嵌订阅已启用：id667的GKD订阅🚀（id=667 · 1014 款应用）
- [12-22 21:05:29]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-22 21:05:29]ℹ️ ⏸ 防护已暂停（暂停期间不匹配不点击）
- [12-22 21:05:29]ℹ️ 📦 厂商预装应用补充规则已合入本地订阅（批次 v13）：新增 14 款：com.hihonor.cloudmusic、com.hihonor.youku.video、com.hihonor.health、cn.longniu.pages、com.chuange.youjia、com.yxl.medicinemanager、com.zhaopin.social、com.douban.frodo、c
- [12-22 21:05:29]ℹ️ 🛡️ 豆瓣开屏误触治理（#2237）：上游订阅坐标点击组已默认停用，官方安全规则（文本/控件面，无坐标）已合入本地订阅——需要坐标兜底可在订阅页按应用重开
- [12-22 21:05:29]ℹ️ 🛡️ 微信朋友圈误触治理（#2302）：上游订阅朋友圈规则组已默认停用（头像启发式坐标 + 任意页返回键 = 误触源），官方精准版已合入本地订阅（默认关：文字/结构点击 + 隐藏广告标记坐标限 3 次 + 返回键只救广告落地页）——需要朋友圈广告跳过的请在订阅页开启官方组
- [12-22 21:05:29]ℹ️ 🛡️ 拼多多 back 误触治理（#2804）：上游订阅弹窗广告规则组已默认停用（返回键动作挂在首页主框架上——点个人中心被弹回首页的误触源），官方安全版已合入本地订阅（只点结构关闭钮，绝不按返回键）——需要弹窗跳过的请在订阅页开启安全版组
- [12-22 21:05:32]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-22 21:05:41]ℹ️ 🔔 发现新版本 v2.1.49（顶部横幅已提示，下载见「版本」页）
- [12-22 21:07:55]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-22 21:07:57]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-22 21:08:20]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-22 21:08:20]ℹ️ ✅ 全局规则组审计：3 组启用、全局规则 4 条——开屏广告-全局链路健康（普通应用由全局组兜底命中）
- [12-22 21:08:22]ℹ️ ⏸️ 扫描未执行（matching_disabled）——引擎闸门拦截，广告不会被处理
- [12-22 21:08:24]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-22 21:08:25]⚠️ 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := true，与首页「暂停防护」按钮语义一致）
- [12-22 21:08:51]ℹ️ 🧭 应用暂无规则（com.oplus.safecenter）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-22 21:09:33]ℹ️ 🧭 应用暂无规则（com.oplus.notificationmanager）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-22 21:09:51]ℹ️ 🧭 应用暂无规则（com.oplus.securitypermission）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-22 21:10:14]ℹ️ 🧭 应用暂无规则（com.oplus.battery）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-22 21:11:20]ℹ️ ⚙️ 后台隐藏 → 开
- [12-22 21:11:48]ℹ️ 🧭 应用暂无规则（com.android.permissioncontroller）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-22 21:11:48]ℹ️ 🧱 规则未参与评估（com.android.permissioncontroller）：已停用组[权限提示-定位权限/权限提示-vivo-指定媒体内容] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["权限提示-定位权限","权限提示-vivo-指定媒体内容"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-22 21:12:22]ℹ️ 🧭 应用暂无规则（com.oplus.securitykeyboard）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-22 21:14:51]ℹ️ ⚙️ statusService → 开
- [12-22 21:15:20]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-22 21:15:20]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-22 21:15:27]ℹ️ ✅ 全局规则组审计：3 组启用、全局规则 5 条——开屏广告-全局链路健康（普通应用由全局组兜底命中）
- [12-22 21:15:27]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-22 21:16:12]ℹ️ ❓ 规则未命中（com.heytap.browser）：87 轮评估未命中 · 组[订阅667·开屏广告-全局] · not_matched×82 · query_child_unavailable×2 · node_unavailable×3 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.android.browser.BrowserActivity","windowStartMs":1797945363620,"scans":87,"statuses":{"not_matched":82,"query_child_unavailable":2,"node_unav…
- [12-22 21:16:15]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-22 21:16:42]ℹ️ ⚙️ 触发提示小气泡 → 开
- [12-22 21:16:51]ℹ️ 🧭 应用暂无规则（com.coloros.assistantscreen）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-22 21:17:48]ℹ️ ⚡ 执行动作（快递100 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/root/fresh/1ms {"kind":"action_performed","message":"⚡ 执行动作（快递100 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/root/fresh/1ms","actionType":"clickNode","result":true,"durationMs":26,"…
- [12-22 21:17:48]⚠️ 🔁 点击后广告疑似仍在（com.Kingdee.Express · 开屏广告-全局 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E1-8zza9 ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-22 21:18:03]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.Kingdee.Express）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 21:18:21]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-22 21:19:40]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-22 21:19:47]ℹ️ 🧱 规则未参与评估（com.tencent.mm）：已停用组[分段广告-朋友圈广告/功能类-微信设备快捷登录/功能类-自动授权登录 等45组] · 当前页面(LauncherUI)不适用规则 17 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-朋友圈广告","功能类-微信设备快捷登录","功能类-自动授权登录","功能类-微信读书网页版扫码登录自动授权","功能类-自动领取红包","功能类-自动[关闭]已抢完的红包","功能类-自动[选中]发送原图","功能类-…
- [12-22 21:19:53]ℹ️ ❔ 跳过结果未确认（com.Kingdee.Express · 开屏广告-全局 · 规则）：观察窗内无后续评估证据（页面可能已切换但无规则活动）· E1-8zza9 {"eventId":"E1-8zza9","appId":"com.Kingdee.Express","activityId":"com.Kingdee.Express.module.splash.SplashForBack2FrontActivity","groupName":"开屏广告-全局","ruleName…
- [12-22 21:19:54]ℹ️ ⚡ 执行动作（葫芦侠 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/root/fresh/10ms {"kind":"action_performed","message":"⚡ 执行动作（葫芦侠 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/root/fresh/10ms","actionType":"clickNode","result":true,"durationMs":12,"d…
- [12-22 21:20:03]ℹ️ ✅ 跳过结果确认（com.huluxia.gametools · 开屏广告-全局 · 规则）：目标消失+页面切换 · 8676ms 内取得证据 · E2-92opg {"eventId":"E2-92opg","appId":"com.huluxia.gametools","activityId":"com.huluxia.cooperationproducer.yfanads.SplashHotActivity","groupName":"开屏广告-全局","ruleName":…
- [12-22 21:20:03]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.huluxia.gametools）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 21:20:45]ℹ️ ❓ 规则未命中（com.huluxia.gametools）：77 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · query_child_unavailable×4 · not_matched×53 · node_unavailable×20 · 样本[规则2] ——上传日志可帮我们补规则 {"activityId":"com.huluxia.ui.bbs.SoftwareCategoryActivity","windowStartMs":1797945637600,"scans":77,"statuses":{"query_child_unavailable":4,"not_matched":53,"n…
- [12-22 21:21:04]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.huluxia.gametools）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 21:22:06]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.huluxia.gametools）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 21:23:06]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.huluxia.gametools）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 21:23:21]ℹ️ 🧱 规则未参与评估（com.quark.browser）：已停用组[其他-设置默认浏览器提示/更新提示/全屏广告-弹窗广告 等4组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["其他-设置默认浏览器提示","更新提示","全屏广告-弹窗广告","局部广告"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-22 21:23:21]ℹ️ 🧭 应用暂无规则（com.quark.browser）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-22 21:23:27]ℹ️ 🧭 应用暂无规则（com.coloros.smartsidebar）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-22 21:23:39]ℹ️ 🧭 应用暂无规则（com.oplus.appdetail）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-22 21:23:39]ℹ️ 🧱 规则未参与评估（com.oplus.appdetail）：已停用组[功能类-自动安装应用/功能类-安装中高风险应用] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动安装应用","功能类-安装中高风险应用"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-22 21:24:00]ℹ️ 🧱 规则未参与评估（com.smile.gifmaker）：已停用组[全屏广告-红包弹窗/局部广告-首页左侧红包悬浮控件/功能类-推荐关注 等6组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告-红包弹窗","局部广告-首页左侧红包悬浮控件","功能类-推荐关注","评价提示","全屏广告-直播间广告","分段广告-信息流广告"],"versionFilteredRules":0,"activityFiltered…
- [12-22 21:24:10]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 21:24:11]ℹ️ ❓ 规则未命中（com.smile.gifmaker）：5 轮评估未命中 · 组[订阅667·开屏广告-全局] · query_child_unavailable×4 · not_matched×1 · 样本[规则2] ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1797945840668,"scans":5,"statuses":{"query_child_unavailable":4,"not_matched":1},"groups":["订阅66…
- [12-22 21:24:46]ℹ️ ❓ 规则未命中（com.smile.gifmaker）：10 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×1 · MatchTimeout×9 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1797945851750,"scans":10,"statuses":{"not_matched":1,"MatchTimeout":9},"groups":["订阅667·开屏广告-全局"…
- [12-22 21:24:57]ℹ️ ❓ 规则未命中（com.smile.gifmaker）：116 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×114 · query_child_unavailable×2 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1797945886921,"scans":116,"statuses":{"not_matched":114,"query_child_unavailable":2},"groups":["…
- [12-22 21:25:11]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 21:26:12]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 21:26:14]ℹ️ ❓ 规则未命中（com.smile.gifmaker）：162 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×157 · MatchTimeout×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1797945897418,"scans":162,"statuses":{"not_matched":157,"MatchTimeout":5},"groups":["订阅667·开屏广告-…
- [12-22 21:26:31]ℹ️ ⚡ 执行动作（iDroid · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/root/fresh/30ms {"kind":"action_performed","message":"⚡ 执行动作（iDroid · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/root/fresh/30ms","actionType":"clickNode","result":true,"durationMs":4,…
- [12-22 21:26:31]⚠️ 🔁 点击后广告疑似仍在（dev.idroid.panel · 开屏广告-全局 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E3-9b7c8 ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-22 21:26:39]ℹ️ ⏸️ 扫描未执行（rules_not_alive · dev.idroid.panel）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 21:26:47]ℹ️ 🧭 应用暂无规则（com.heytap.speechassist）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-22 21:27:08]ℹ️ ✅ 跳过结果确认（dev.idroid.panel · 开屏广告-全局 · 规则）：目标消失(同页规则不再命中) · 36435ms 内取得证据 · E3-9b7c8 {"eventId":"E3-9b7c8","appId":"dev.idroid.panel","activityId":"dev.idroid.panel.SetupActivity","groupName":"开屏广告-全局","ruleName":"","evidence":"目标消失(同页规则不再命中)","…
- [12-22 21:27:22]ℹ️ ❓ 规则未命中（dev.idroid.panel）：127 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×124 · node_unavailable×3 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"dev.idroid.panel.SetupActivity","windowStartMs":1797946028348,"scans":127,"statuses":{"not_matched":124,"node_unavailable":3},"groups":["订阅667·开屏…
- [12-22 21:27:24]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-22 21:27:33]ℹ️ ❓ 规则未命中（dev.idroid.panel）：90 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×84 · node_unavailable×6 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"dev.idroid.panel.SetupActivity","windowStartMs":1797946042944,"scans":90,"statuses":{"not_matched":84,"node_unavailable":6},"groups":["订阅667·开屏广告…
- [12-22 21:27:41]ℹ️ ❓ 规则未命中（dev.idroid.panel）：124 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×116 · node_unavailable×4 · query_child_unavailable×4 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"dev.idroid.panel.SetupActivity","windowStartMs":1797946053428,"scans":124,"statuses":{"not_matched":116,"node_unavailable":4,"query_child_unavail…
- [12-22 21:27:44]ℹ️ 🧱 规则未参与评估（com.ss.android.ugc.aweme）：已停用组[局部广告/更新提示-关闭更新弹窗/功能类-自动[查看原图] 等30组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["局部广告","更新提示-关闭更新弹窗","功能类-自动[查看原图]","权限提示-通知权限","功能类-自动勾选原图","其他-休息提醒","全屏广告-小组件弹窗","全屏广告","权限提示-录音权限","权限提示-通讯录权限","…
- [12-22 21:27:55]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-22 21:27:57]ℹ️ ❓ 规则未命中（dev.idroid.panel）：115 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×102 · node_unavailable×13 · 样本[规则1] ——上传日志可帮我们补规则 {"activityId":"dev.idroid.panel.SetupActivity","windowStartMs":1797946069600,"scans":115,"statuses":{"not_matched":102,"node_unavailable":13},"groups":["订阅667·开…
- [12-22 21:28:05]ℹ️ ❓ 规则未命中（dev.idroid.panel）：110 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×92 · node_unavailable×18 · 样本[规则1] ——上传日志可帮我们补规则 {"activityId":"dev.idroid.panel.SetupActivity","windowStartMs":1797946077615,"scans":110,"statuses":{"not_matched":92,"node_unavailable":18},"groups":["订阅667·开屏…
- [12-22 21:28:07]ℹ️ ⏸️ 扫描未执行（rules_not_alive · dev.idroid.panel）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 21:28:08]ℹ️ 🧱 规则未参与评估（com.android.permissioncontroller）：已停用组[权限提示-定位权限/权限提示-vivo-指定媒体内容] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["权限提示-定位权限","权限提示-vivo-指定媒体内容"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-22 21:28:08]ℹ️ 🧭 应用暂无规则（com.android.permissioncontroller）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-22 21:28:13]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme）：40 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×39 · node_unavailable×1 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.main.MainActivity","windowStartMs":1797946064316,"scans":40,"statuses":{"not_matched":39,"node_unavailable":1},"groups":…
- [12-22 21:28:21]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme）：61 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×61 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.main.MainActivity","windowStartMs":1797946093747,"scans":61,"statuses":{"not_matched":61},"groups":["订阅667·开屏广告"],"sampl…
- [12-22 21:28:23]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 21:29:23]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 21:30:18]ℹ️ ❓ 规则未命中（dev.idroid.panel）：88 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×78 · node_unavailable×5 · MatchTimeout×5 · 样本[规则1] ——上传日志可帮我们补规则 {"activityId":"dev.idroid.panel.SetupActivity","windowStartMs":1797946085615,"scans":88,"statuses":{"not_matched":78,"node_unavailable":5,"MatchTimeout":5},"gro…
- [12-22 21:30:27]ℹ️ ❓ 规则未命中（dev.idroid.panel）：169 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×154 · node_unavailable×15 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"dev.idroid.panel.SetupActivity","windowStartMs":1797946218998,"scans":169,"statuses":{"not_matched":154,"node_unavailable":15},"groups":["订阅667·开…
- [12-22 21:30:30]ℹ️ ⏸️ 扫描未执行（rules_not_alive · dev.idroid.panel）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 21:30:31]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme）：7 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×7 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.main.MainActivity","windowStartMs":1797946101926,"scans":7,"statuses":{"not_matched":7},"groups":["订阅667·开屏广告"],"sampleR…
- [12-22 21:30:35]ℹ️ ❓ 规则未命中（dev.idroid.panel）：88 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×83 · MatchTimeout×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"dev.idroid.panel.SetupActivity","windowStartMs":1797946227001,"scans":88,"statuses":{"not_matched":83,"MatchTimeout":5},"groups":["订阅667·开屏广告-全局"…
- [12-22 21:30:57]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 21:30:58]ℹ️ ❓ 规则未命中（dev.idroid.panel）：130 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×122 · node_unavailable×3 · MatchTimeout×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"dev.idroid.panel.SetupActivity","windowStartMs":1797946235069,"scans":130,"statuses":{"not_matched":122,"node_unavailable":3,"MatchTimeout":5},"g…
- [12-22 21:31:30]ℹ️ ⏸️ 扫描未执行（rules_not_alive · dev.idroid.panel）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 21:31:58]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 21:32:58]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 21:33:59]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 21:34:59]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 21:35:59]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 21:37:00]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 21:38:00]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 21:39:00]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 21:39:13]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme）：242 轮评估未命中（节流汇总：6 窗口同款 · 自 1797946231879） · 组[订阅667·开屏广告] · not_matched×241 · node_unavailable×1 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.main.MainActivity","windowStartMs":1797946231879,"scans":242,"statuses":{"not_matched":241,"node_unavailable":1},"groups…
- [12-22 21:40:01]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 21:41:01]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 21:42:02]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 21:43:02]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 21:43:37]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-22 21:43:38]ℹ️ 🧱 规则未参与评估（com.ss.android.ugc.aweme）：已停用组[局部广告/更新提示-关闭更新弹窗/功能类-自动[查看原图] 等30组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["局部广告","更新提示-关闭更新弹窗","功能类-自动[查看原图]","权限提示-通知权限","功能类-自动勾选原图","其他-休息提醒","全屏广告-小组件弹窗","全屏广告","权限提示-录音权限","权限提示-通讯录权限","…
- [12-22 21:44:10]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 21:44:29]ℹ️ ❓ 规则未命中（dev.idroid.panel）：572 轮评估未命中（节流汇总：4 窗口同款 · 自 1797946258974） · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×562 · MatchTimeout×5 · node_unavailable×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"dev.idroid.panel.SetupActivity","windowStartMs":1797946258974,"scans":572,"statuses":{"not_matched":562,"MatchTimeout":5,"node_unavailable":5},"g…
- [12-22 21:44:31]ℹ️ ⏸️ 扫描未执行（rules_not_alive · dev.idroid.panel）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 21:45:15]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 21:45:20]ℹ️ ❓ 规则未命中（com.heytap.browser）：9 轮评估未命中 · 组[订阅667·开屏广告-全局] · node_unavailable×3 · not_matched×6 ——上传日志可帮我们补规则 {"activityId":"com.android.browser.BrowserActivity","windowStartMs":1797945372026,"scans":9,"statuses":{"node_unavailable":3,"not_matched":6},"groups":["订阅667·开…
- [12-22 21:45:20]ℹ️ ❓ 规则未命中（com.huluxia.gametools）：25 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · query_child_unavailable×8 · not_matched×10 · node_unavailable×4 · MatchTimeout×3 · 样本[规则2] ——上传日志可帮我们补规则 {"activityId":"com.huluxia.ui.bbs.SoftwareCategoryActivity","windowStartMs":1797945645674,"scans":25,"statuses":{"query_child_unavailable":8,"not_matched":10,"n…
- [12-22 21:45:20]ℹ️ ❓ 规则未命中（com.smile.gifmaker）：65 轮评估未命中（节流汇总：2 窗口同款 · 自 1797945974517） · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×55 · MatchTimeout×10 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1797945974517,"scans":65,"statuses":{"not_matched":55,"MatchTimeout":10},"groups":["订阅667·开屏广告-全…
- [12-22 21:45:20]ℹ️ ❓ 规则未命中（dev.idroid.panel）：58 轮评估未命中（节流汇总：2 窗口同款 · 自 1797947069794） · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×53 · MatchTimeout×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"dev.idroid.panel.SetupActivity","windowStartMs":1797947069794,"scans":58,"statuses":{"not_matched":53,"MatchTimeout":5},"groups":["订阅667·开屏广告-全局"…
- [12-22 21:45:20]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme）：244 轮评估未命中（节流汇总：7 窗口同款 · 自 1797946753015） · 组[订阅667·开屏广告] · not_matched×244 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.minigame.merge.miniapphost.placeholder.MiniGameTransparentInHostStackActivity0","windowStartMs":1797946753015,"scans":244,"statuses":{"not_ma…

## 4. 异常与失败
- [12-22 21:05:29] 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := false，与首页「暂停防护」按钮语义一致）
- [12-22 21:08:25] 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := true，与首页「暂停防护」按钮语义一致）
- [12-22 21:17:48] 🔁 点击后广告疑似仍在（com.Kingdee.Express · 开屏广告-全局 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E1-8zza9 ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-22 21:26:31] 🔁 点击后广告疑似仍在（dev.idroid.panel · 开屏广告-全局 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E3-9b7c8 ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- 上次崩溃堆栈: 无

## 5. 统计摘要
- 详细窗口(120 条内): 执行动作 3 · 动作失败 0 · 匹配未命中汇总 25 · 记录共 113 条
- 失败原因链: 规则未参与评估 16 · 点击后广告疑似仍在 2 · 引擎闸门拦截 33
- 跳过结果链: 已确认广告消失 2 · 结果未确认 1（eventId 关联动作行）
- 匹配性能窗口(最近样本): 事件→动作 10/10(n=3) · 事件→首扫 16/38(n=64) · 动作API耗时 12/12(n=3)（p50/p95, ms）
- 检出通道窗口: 命中 n=3〔root 3〕｜地板补偿派发 1083 次
- 应用触发榜: iDroid(dev.idroid.panel) 1 次（动作执行口径，非确认跳过）
- 应用触发榜: 葫芦侠(com.huluxia.gametools) 1 次（动作执行口径，非确认跳过）
- 应用触发榜: 快递100(com.Kingdee.Express) 1 次（动作执行口径，非确认跳过）

## 6. 日志说明
- 采集范围: 详细引擎日志表(上限 1200 条,本次取最近 120 条) + 触发记录表(上限 500 条,本次取 30 条) + 崩溃存档(≤20 份,非删除式读取)
- 统计口径: 「进程本次启动」计数为本次进程生命周期累计;「窗口」指本次上传所取日志条数范围;能耗口径与 7.15.14 一致(系数估算,非实测)
- 失败诊断链: 规则未参与评估(停用/不兼容/版本门槛/页面不适用) · 规则未命中(含首个未命中样本) · 动作失败(细分节点不可见/拒绝点击/手势缺失) · 点击后广告疑似仍在(代理信号) · 引擎闸门拦截
- 跳过结果状态机(v8.1.1): 动作成功后 8s 观察窗内——同规则不再命中或页面切换 → splash_dismissed；无后续证据 → result_unknown；同规则再次命中 → action_no_effect 链。同一 eventId 贯穿动作行与结果行
- 性能口径: p50/p95 为最近 64 个样本的分布，事件→动作为「事件到达→动作完成」粗口径（含排队），扫描→命中为单轮扫描内首个命中耗时
- 口径说明(v8.1.8): 「执行动作/触发/累计触发」= 动作执行成功，不等于广告确认消失；只有「已确认广告消失」才是确认口径（动作行与结果行经 eventId 关联）
- 脱敏说明: 手机号/身份证/邮箱/IPv4 在提交前后双层脱敏;屏幕内容不会上传;订阅与规则数据仅含包名/类名/选择器文本
