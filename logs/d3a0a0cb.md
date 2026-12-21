<!-- skip-ad-record:{"schema":2,"type":"engine-log","device":"d3a0a0cb","model":"HUAWEI FIN-AL60","android":"12","sdk":31,"ver":"2.1.47","code":97900,"ch":"72小时自动","at":"2026-12-21T13:24:39Z"} -->

## 0. 批次历史（本设备上传事务日志，最近 1 次）
| 时间 | 版本 | 动作 | 确认消失 | 未命中 | 失败 |
|---|---|---|---|---|---|
| 2026-12-21 21:24 | v2.1.47 | 5 | 4 | 18 | 0 |

## 1. 基本环境
- 应用: 开屏卫士 v2.1.47 (97900) · 通道 gkd
- 设备: HUAWEI FIN-AL60 (HWFOA-Q), Android 12 (SDK 31)
- 上传设备号: d3a0a0cb（安装内稳定随机标识，用于日志归并关联，非硬件标识）
- 引擎状态: 无障碍服务运行中
- 上传时前台应用: 
- 进程本次启动: 无障碍事件 2082 · 规则扫描 1088 · 拦截总数(累计) 5
- 上传通道: 72小时自动
- 能耗估算: 1241 µWh（事件 2082×0.22 + 扫描 1088×0.72，系数估算非实测）

## 2. 最新触发记录（最多 30 条）
- [12-21 21:12:04] ⚡ 执行动作（中国移动 · 开屏广告 · 规则）：clickCenter · 成功 · 检出:/verify/fresh/70ms {"kind":"action_performed","message":"⚡ 执行动作（中国移动 · 开屏广告 · 规则）：clickCenter · 成功 · 检出:/verify/fresh/70ms","actionType":"clickCenter","result":true,"durationMs":1… · ✅已确认广告消失
- [12-21 21:11:53] ⚡ 执行动作（中国移动 · 开屏广告 · 规则）：clickCenter · 成功 · 检出:/event/fresh/120ms {"kind":"action_performed","message":"⚡ 执行动作（中国移动 · 开屏广告 · 规则）：clickCenter · 成功 · 检出:/event/fresh/120ms","actionType":"clickCenter","result":true,"durationMs":1… · 🔁点击后广告疑似仍在
- [12-21 21:11:38] ⚡ 执行动作（中国移动云盘 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/root/fresh/78ms {"kind":"action_performed","message":"⚡ 执行动作（中国移动云盘 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/root/fresh/78ms","actionType":"clickNode","result":true,"durationMs":34… · ✅已确认广告消失
- [12-21 20:57:06] ⚡ 执行动作（手机电脑互传 · 开屏广告-全局 · 规则）：clickCenter · 成功 · 检出:/verify/fresh/141ms {"kind":"action_performed","message":"⚡ 执行动作（手机电脑互传 · 开屏广告-全局 · 规则）：clickCenter · 成功 · 检出:/verify/fresh/141ms","actionType":"clickCenter","result":true,"duratio… · ✅已确认广告消失
- [12-21 20:57:00] ⚡ 执行动作（手机电脑互传 · 开屏广告-全局 · 规则）：clickCenter · 成功 · 检出:/event/fresh/279ms {"kind":"action_performed","message":"⚡ 执行动作（手机电脑互传 · 开屏广告-全局 · 规则）：clickCenter · 成功 · 检出:/event/fresh/279ms","actionType":"clickCenter","result":true,"duration… · ❔结果未确认

## 3. 详细执行记录（引擎日志最近 120 条，时间正序；表内保留最近 1200 条）
- [12-21 20:54:39]⚠️ 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := false，与首页「暂停防护」按钮语义一致）
- [12-21 20:54:39]ℹ️ 🧩 内嵌订阅已启用：id667的GKD订阅🚀（id=667 · 1014 款应用）
- [12-21 20:54:39]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-21 20:54:40]ℹ️ 📦 厂商预装应用补充规则已合入本地订阅（批次 v13）：新增 14 款：com.hihonor.cloudmusic、com.hihonor.youku.video、com.hihonor.health、cn.longniu.pages、com.chuange.youjia、com.yxl.medicinemanager、com.zhaopin.social、com.douban.frodo、c
- [12-21 20:54:40]ℹ️ 🛡️ 豆瓣开屏误触治理（#2237）：上游订阅坐标点击组已默认停用，官方安全规则（文本/控件面，无坐标）已合入本地订阅——需要坐标兜底可在订阅页按应用重开
- [12-21 20:54:40]ℹ️ 🛡️ 微信朋友圈误触治理（#2302）：上游订阅朋友圈规则组已默认停用（头像启发式坐标 + 任意页返回键 = 误触源），官方精准版已合入本地订阅（默认关：文字/结构点击 + 隐藏广告标记坐标限 3 次 + 返回键只救广告落地页）——需要朋友圈广告跳过的请在订阅页开启官方组
- [12-21 20:54:40]ℹ️ 🛡️ 拼多多 back 误触治理（#2804）：上游订阅弹窗广告规则组已默认停用（返回键动作挂在首页主框架上——点个人中心被弹回首页的误触源），官方安全版已合入本地订阅（只点结构关闭钮，绝不按返回键）——需要弹窗跳过的请在订阅页开启安全版组
- [12-21 20:54:41]ℹ️ ⏸ 防护已暂停（暂停期间不匹配不点击）
- [12-21 20:54:47]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-21 20:56:02]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-21 20:56:02]ℹ️ ✅ 全局规则组审计：3 组启用、全局规则 4 条——开屏广告-全局链路健康（普通应用由全局组兜底命中）
- [12-21 20:56:03]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-21 20:56:03]ℹ️ ⏸️ 扫描未执行（matching_disabled）——引擎闸门拦截，广告不会被处理
- [12-21 20:56:07]⚠️ 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := true，与首页「暂停防护」按钮语义一致）
- [12-21 20:56:45]ℹ️ ⚙️ 订阅自动同步 → 关
- [12-21 20:56:49]ℹ️ 🧭 应用暂无规则（com.huawei.filemanager）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-21 20:56:51]ℹ️ 🧭 应用暂无规则（com.huawei.intelligent）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-21 20:57:00]ℹ️ ⚡ 执行动作（手机电脑互传 · 开屏广告-全局 · 规则）：clickCenter · 成功 · 检出:/event/fresh/279ms {"kind":"action_performed","message":"⚡ 执行动作（手机电脑互传 · 开屏广告-全局 · 规则）：clickCenter · 成功 · 检出:/event/fresh/279ms","actionType":"clickCenter","result":true,"duration…
- [12-21 20:57:06]ℹ️ ⚡ 执行动作（手机电脑互传 · 开屏广告-全局 · 规则）：clickCenter · 成功 · 检出:/verify/fresh/141ms {"kind":"action_performed","message":"⚡ 执行动作（手机电脑互传 · 开屏广告-全局 · 规则）：clickCenter · 成功 · 检出:/verify/fresh/141ms","actionType":"clickCenter","result":true,"duratio…
- [12-21 20:57:21]ℹ️ 🧱 规则未参与评估（com.luna.music）：已停用组[更新提示/全屏广告-VIP弹窗/功能类-全自动看广告领VIP 等10组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["更新提示","全屏广告-VIP弹窗","功能类-全自动看广告领VIP","功能类-看广告自动[静音]","评价提示-评分弹窗","局部广告-悬浮窗广告","其他-关闭[更多直播]推荐","功能类-全自动看广告领VIP_单日","局部…
- [12-21 20:57:22]ℹ️ ✅ 跳过结果确认（com.yuchuang.xycfiletransfer · 开屏广告-全局 · 规则）：目标消失+页面切换 · 15182ms 内取得证据 · E2-6rhp7 {"eventId":"E2-6rhp7","appId":"com.yuchuang.xycfiletransfer","activityId":"com.yuchuang.xycfiletransfer.AD.TouTiao.TTSplashActivity","groupName":"开屏广告-全局","rule…
- [12-21 20:57:30]ℹ️ ❓ 规则未命中（com.luna.music）：36 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×34 · query_child_unavailable×2 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.luna.biz.main.main.MainActivity","windowStartMs":1797857842090,"scans":36,"statuses":{"not_matched":34,"query_child_unavailable":2},"groups":…
- [12-21 20:57:32]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.luna.music）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-21 20:58:33]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.luna.music）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-21 21:00:32]ℹ️ 🧭 应用暂无规则（com.huawei.aod）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-21 21:00:36]ℹ️ ❓ 规则未命中（com.luna.music）：10 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×10 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.luna.biz.main.main.MainActivity","windowStartMs":1797857850158,"scans":10,"statuses":{"not_matched":10},"groups":["订阅667·开屏广告"],"sampleRule":…
- [12-21 21:01:23]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.luna.music）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-21 21:02:23]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.luna.music）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-21 21:03:20]ℹ️ ❓ 规则未命中（com.luna.music）：32 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×24 · node_unavailable×8 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.excitingvideo.ExcitingVideoActivity","windowStartMs":1797858036077,"scans":32,"statuses":{"not_matched":24,"node_unavailable":8},"…
- [12-21 21:03:31]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.luna.music）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-21 21:04:31]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.luna.music）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-21 21:05:42]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.luna.music）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-21 21:06:42]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.luna.music）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-21 21:07:39]ℹ️ 🧱 规则未参与评估（com.luna.music）：已停用组[更新提示/全屏广告-VIP弹窗/功能类-全自动看广告领VIP 等10组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["更新提示","全屏广告-VIP弹窗","功能类-全自动看广告领VIP","功能类-看广告自动[静音]","评价提示-评分弹窗","局部广告-悬浮窗广告","其他-关闭[更多直播]推荐","功能类-全自动看广告领VIP_单日","局部…
- [12-21 21:07:49]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.luna.music）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-21 21:08:49]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.luna.music）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-21 21:09:50]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.luna.music）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-21 21:10:50]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.luna.music）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-21 21:11:30]ℹ️ 🧭 应用暂无规则（com.huawei.intelligent）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-21 21:11:38]ℹ️ 🧱 规则未参与评估（com.chinamobile.mcloud）：已停用组[更新提示/全屏广告-弹窗广告/局部广告-悬浮广告 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["更新提示","全屏广告-弹窗广告","局部广告-悬浮广告","全屏广告-请求开启自动备份弹窗","权限提示-通知权限"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-21 21:11:38]ℹ️ ⚡ 执行动作（中国移动云盘 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/root/fresh/78ms {"kind":"action_performed","message":"⚡ 执行动作（中国移动云盘 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/root/fresh/78ms","actionType":"clickNode","result":true,"durationMs":34…
- [12-21 21:11:50]ℹ️ 🧱 规则未参与评估（com.greenpoint.android.mc10086.activity）：已停用组[更新提示/全屏广告-首页弹窗广告/全屏广告-卡券兑换成功弹窗 等9组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["更新提示","全屏广告-首页弹窗广告","全屏广告-卡券兑换成功弹窗","权限提示-通知权限","权限提示-请求获取剪贴板权限弹窗","局部广告-右侧悬浮小图标","评价提示-请求好评弹窗","权限提示-通讯录权限申请弹窗","权限…
- [12-21 21:11:50]ℹ️ ✅ 跳过结果确认（com.chinamobile.mcloud · 开屏广告-全局 · 规则）：页面切换 · 11600ms 内取得证据 · E3-7a6l2 {"eventId":"E3-7a6l2","appId":"com.chinamobile.mcloud","activityId":"com.chinamobile.mcloud.client.logo.LogoActivity","groupName":"开屏广告-全局","ruleName":"","evide…
- [12-21 21:11:53]ℹ️ ⚡ 执行动作（中国移动 · 开屏广告 · 规则）：clickCenter · 成功 · 检出:/event/fresh/120ms {"kind":"action_performed","message":"⚡ 执行动作（中国移动 · 开屏广告 · 规则）：clickCenter · 成功 · 检出:/event/fresh/120ms","actionType":"clickCenter","result":true,"durationMs":1…
- [12-21 21:11:53]⚠️ 🔁 点击后广告疑似仍在（com.greenpoint.android.mc10086.activity · 开屏广告 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E4-7ahoo ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-21 21:12:02]ℹ️ ✅ 跳过结果确认（com.greenpoint.android.mc10086.activity · 开屏广告 · 规则）：目标消失(同页规则不再命中) · 9213ms 内取得证据 · E4-7ahoo {"eventId":"E4-7ahoo","appId":"com.greenpoint.android.mc10086.activity","activityId":"com.mc10086.cmcc.view.tabs.AppTabFragment","groupName":"开屏广告","ruleName":"…
- [12-21 21:12:04]ℹ️ ⚡ 执行动作（中国移动 · 开屏广告 · 规则）：clickCenter · 成功 · 检出:/verify/fresh/70ms {"kind":"action_performed","message":"⚡ 执行动作（中国移动 · 开屏广告 · 规则）：clickCenter · 成功 · 检出:/verify/fresh/70ms","actionType":"clickCenter","result":true,"durationMs":1…
- [12-21 21:12:12]ℹ️ 🧭 应用暂无规则（com.huawei.ohos.inputmethod）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-21 21:12:19]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-21 21:12:40]ℹ️ 🧭 应用暂无规则（com.huawei.systemmanager）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-21 21:12:45]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-21 21:13:49]ℹ️ ✅ 跳过结果确认（com.greenpoint.android.mc10086.activity · 开屏广告 · 规则）：目标消失(同页规则不再命中) · 104640ms 内取得证据 · E5-7aqcb {"eventId":"E5-7aqcb","appId":"com.greenpoint.android.mc10086.activity","activityId":"com.mc10086.cmcc.view.tabs.AppTabFragment","groupName":"开屏广告","ruleName":"…
- [12-21 21:13:57]ℹ️ ❓ 规则未命中（com.tafayor.hibernator）：143 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×128 · node_unavailable×10 · query_child_unavailable×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.tafayor.hibernator.MainActivity","windowStartMs":1797858829211,"scans":143,"statuses":{"not_matched":128,"node_unavailable":10,"query_child_u…
- [12-21 21:13:59]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tafayor.hibernator）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-21 21:14:17]ℹ️ ❓ 规则未命中（com.tafayor.hibernator）：43 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×27 · node_unavailable×5 · query_child_unavailable×2 · MatchTimeout×9 · 样本[规则2] ——上传日志可帮我们补规则 {"activityId":"com.tafayor.hibernator.MainActivity","windowStartMs":1797858837223,"scans":43,"statuses":{"not_matched":27,"node_unavailable":5,"query_child_unav…
- [12-21 21:14:25]ℹ️ ❓ 规则未命中（com.tafayor.hibernator）：183 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×174 · query_child_unavailable×4 · node_unavailable×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.tafayor.hibernator.MainActivity","windowStartMs":1797858857638,"scans":183,"statuses":{"not_matched":174,"query_child_unavailable":4,"node_un…
- [12-21 21:14:38]ℹ️ ❓ 规则未命中（com.tafayor.hibernator）：42 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×28 · query_child_unavailable×7 · MatchTimeout×7 · 样本[规则1] ——上传日志可帮我们补规则 {"activityId":"com.tafayor.hibernator.MainActivity","windowStartMs":1797858865648,"scans":42,"statuses":{"not_matched":28,"query_child_unavailable":7,"MatchTime…
- [12-21 21:14:56]ℹ️ ❓ 规则未命中（com.tafayor.hibernator）：114 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×114 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.tafayor.hibernator.MainActivity","windowStartMs":1797858878371,"scans":114,"statuses":{"not_matched":114},"groups":["订阅667·开屏广告-全局","订阅667·更新…
- [12-21 21:15:04]ℹ️ ❓ 规则未命中（com.tafayor.hibernator）：146 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×136 · node_unavailable×5 · query_child_unavailable×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.tafayor.hibernator.MainActivity","windowStartMs":1797858896091,"scans":146,"statuses":{"not_matched":136,"node_unavailable":5,"query_child_un…
- [12-21 21:15:34]ℹ️ ❓ 规则未命中（jp.ne.hardyinfinity.bluelightfilter.free）：40 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×35 · node_unavailable×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"jp.ne.hardyinfinity.bluelightfilter.free.ui.activity.AccessibilityPermissionActivity","windowStartMs":1797858912384,"scans":40,"statuses":{"not_m…
- [12-21 21:15:46]ℹ️ 🧱 规则未参与评估（com.kuaishou.nebula）：已停用组[全屏广告-朋友推荐弹窗/全屏广告/全屏广告-个人主页弹窗 等10组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告-朋友推荐弹窗","全屏广告","全屏广告-个人主页弹窗","分段广告-悬浮广告","评价提示","功能类-刷到推广视频时[上滑]","局部广告-用户资料页广告","功能类-刷到直播时[上滑]","权限提示-通讯录权限","…
- [12-21 21:15:54]ℹ️ ❓ 规则未命中（com.kuaishou.nebula）：52 轮评估未命中 · 组[订阅667·开屏广告 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×42 · node_unavailable×10 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1797858946580,"scans":52,"statuses":{"not_matched":42,"node_unavailable":10},"groups":["订阅667·开屏…
- [12-21 21:16:00]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.kuaishou.nebula）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-21 21:16:35]ℹ️ ❓ 规则未命中（com.kuaishou.nebula）：10 轮评估未命中 · 组[订阅667·更新提示-全局 / 订阅667·青少年模式-全局 / 订阅667·开屏广告] · not_matched×5 · node_unavailable×1 · MatchTimeout×4 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1797858954742,"scans":10,"statuses":{"not_matched":5,"node_unavailable":1,"MatchTimeout":4},"gro…
- [12-21 21:16:43]ℹ️ ❓ 规则未命中（com.kuaishou.nebula）：81 轮评估未命中 · 组[订阅667·开屏广告 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×70 · node_unavailable×11 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1797858995174,"scans":81,"statuses":{"not_matched":70,"node_unavailable":11},"groups":["订阅667·开屏…
- [12-21 21:17:29]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.kuaishou.nebula）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-21 21:19:42]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.kuaishou.nebula）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-21 21:21:42]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.kuaishou.nebula）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-21 21:24:39]ℹ️ ❓ 规则未命中（com.luna.music）：822 轮评估未命中（节流汇总：12 窗口同款 · 自 1797858200689） · 组[订阅667·开屏广告] · not_matched×815 · query_child_unavailable×6 · MatchTimeout×1 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.excitingvideo.ExcitingVideoActivity","windowStartMs":1797858200689,"scans":822,"statuses":{"not_matched":815,"query_child_unavaila…
- [12-21 21:24:39]ℹ️ ❓ 规则未命中（com.yuchuang.xycfiletransfer）：10 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×10 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.yuchuang.xycfiletransfer.Activity.FileMainBackActivity","windowStartMs":1797858689827,"scans":10,"statuses":{"not_matched":10},"groups":["订阅6…
- [12-21 21:24:39]ℹ️ ❓ 规则未命中（com.tafayor.hibernator）：10 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×10 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.tafayor.hibernator.MainActivity","windowStartMs":1797858904107,"scans":10,"statuses":{"not_matched":10},"groups":["订阅667·开屏广告-全局","订阅667·更新提示…
- [12-21 21:24:39]ℹ️ ❓ 规则未命中（jp.ne.hardyinfinity.bluelightfilter.free）：28 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×25 · node_unavailable×3 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"jp.ne.hardyinfinity.bluelightfilter.free.ui.activity.FilterSettingLiteActivity","windowStartMs":1797858934817,"scans":28,"statuses":{"not_matched…
- [12-21 21:24:39]ℹ️ ❓ 规则未命中（com.kuaishou.nebula）：814 轮评估未命中（节流汇总：19 窗口同款 · 自 1797859003265） · 组[订阅667·更新提示-全局 / 订阅667·青少年模式-全局 / 订阅667·开屏广告] · node_unavailable×158 · not_matched×626 · MatchTimeout×30 · 样本[规则0] ——上传日志可帮我们 {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1797859003265,"scans":814,"statuses":{"node_unavailable":158,"not_matched":626,"MatchTimeout":30…

## 4. 异常与失败
- [12-21 20:54:39] 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := false，与首页「暂停防护」按钮语义一致）
- [12-21 20:56:07] 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := true，与首页「暂停防护」按钮语义一致）
- [12-21 21:11:53] 🔁 点击后广告疑似仍在（com.greenpoint.android.mc10086.activity · 开屏广告 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E4-7ahoo ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- 上次崩溃堆栈: 无

## 5. 统计摘要
- 详细窗口(120 条内): 执行动作 5 · 动作失败 0 · 匹配未命中汇总 18 · 记录共 73 条
- 失败原因链: 规则未参与评估 9 · 点击后广告疑似仍在 1 · 引擎闸门拦截 18
- 跳过结果链: 已确认广告消失 4 · 结果未确认 0（eventId 关联动作行）
- 匹配性能窗口(最近样本): 事件→动作 120/141(n=5) · 事件→首扫 3340/8371(n=64) · 动作API耗时 158/158(n=5)（p50/p95, ms）
- 检出通道窗口: 命中 n=5〔event 2 · verify 2 · root 1〕｜地板补偿派发 785 次
- 应用触发榜: 中国移动(com.greenpoint.android.mc10086.activity) 2 次（动作执行口径，非确认跳过）
- 应用触发榜: 手机电脑互传(com.yuchuang.xycfiletransfer) 2 次（动作执行口径，非确认跳过）
- 应用触发榜: 中国移动云盘(com.chinamobile.mcloud) 1 次（动作执行口径，非确认跳过）

## 6. 日志说明
- 采集范围: 详细引擎日志表(上限 1200 条,本次取最近 120 条) + 触发记录表(上限 500 条,本次取 30 条) + 崩溃存档(≤20 份,非删除式读取)
- 统计口径: 「进程本次启动」计数为本次进程生命周期累计;「窗口」指本次上传所取日志条数范围;能耗口径与 7.15.14 一致(系数估算,非实测)
- 失败诊断链: 规则未参与评估(停用/不兼容/版本门槛/页面不适用) · 规则未命中(含首个未命中样本) · 动作失败(细分节点不可见/拒绝点击/手势缺失) · 点击后广告疑似仍在(代理信号) · 引擎闸门拦截
- 跳过结果状态机(v8.1.1): 动作成功后 8s 观察窗内——同规则不再命中或页面切换 → splash_dismissed；无后续证据 → result_unknown；同规则再次命中 → action_no_effect 链。同一 eventId 贯穿动作行与结果行
- 性能口径: p50/p95 为最近 64 个样本的分布，事件→动作为「事件到达→动作完成」粗口径（含排队），扫描→命中为单轮扫描内首个命中耗时
- 口径说明(v8.1.8): 「执行动作/触发/累计触发」= 动作执行成功，不等于广告确认消失；只有「已确认广告消失」才是确认口径（动作行与结果行经 eventId 关联）
- 脱敏说明: 手机号/身份证/邮箱/IPv4 在提交前后双层脱敏;屏幕内容不会上传;订阅与规则数据仅含包名/类名/选择器文本
