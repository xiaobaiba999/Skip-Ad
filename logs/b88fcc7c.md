<!-- skip-ad-record:{"schema":2,"type":"engine-log","device":"b88fcc7c","model":"vivo V2338A","android":"16","sdk":36,"ver":"2.1.49","code":98100,"ch":"72小时自动","at":"2026-12-27T02:16:20Z"} -->

## 0. 批次历史（本设备上传事务日志，最近 1 次）
| 时间 | 版本 | 动作 | 确认消失 | 未命中 | 失败 |
|---|---|---|---|---|---|
| 2026-12-27 10:16 | v2.1.49 | 4 | 1 | 24 | 0 |

## 1. 基本环境
- 应用: 开屏卫士 v2.1.49 (98100) · 通道 gkd
- 设备: vivo V2338A (PD2338), Android 16 (SDK 36)
- 上传设备号: b88fcc7c（安装内稳定随机标识，用于日志归并关联，非硬件标识）
- 引擎状态: 无障碍服务运行中
- 上传时前台应用: 
- 进程本次启动: 无障碍事件 1600 · 规则扫描 1103 · 拦截总数(累计) 4
- 上传通道: 72小时自动
- 能耗估算: 1146 µWh（事件 1600×0.22 + 扫描 1103×0.72，系数估算非实测）

## 2. 最新触发记录（最多 30 条）
- [12-27 09:49:26] ⚡ 执行动作（解压专家 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/forced/fresh/72ms {"kind":"action_performed","message":"⚡ 执行动作（解压专家 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/forced/fresh/72ms","actionType":"clickNode","result":true,"durationMs":6,… · 🔁点击后广告疑似仍在
- [12-27 09:49:15] ⚡ 执行动作（酷狗音乐 · 开屏广告 · 规则）：clickCenter · 成功 · 检出:/root/fresh/0ms {"kind":"action_performed","message":"⚡ 执行动作（酷狗音乐 · 开屏广告 · 规则）：clickCenter · 成功 · 检出:/root/fresh/0ms","actionType":"clickCenter","result":true,"durationMs":154,… · ❔结果未确认
- [12-27 09:49:02] ⚡ 执行动作（酷狗音乐 · 开屏广告 · 规则）：clickCenter · 成功 · 检出:/root/fresh/112ms {"kind":"action_performed","message":"⚡ 执行动作（酷狗音乐 · 开屏广告 · 规则）：clickCenter · 成功 · 检出:/root/fresh/112ms","actionType":"clickCenter","result":true,"durationMs":15… · 🔁点击后广告疑似仍在
- [12-27 09:45:56] ⚡ 执行动作（酷狗音乐 · 开屏广告 · 规则）：clickCenter · 成功 · 检出:/event/fresh/114ms {"kind":"action_performed","message":"⚡ 执行动作（酷狗音乐 · 开屏广告 · 规则）：clickCenter · 成功 · 检出:/event/fresh/114ms","actionType":"clickCenter","result":true,"durationMs":1… · 🔁点击后广告疑似仍在

## 3. 详细执行记录（引擎日志最近 120 条，时间正序；表内保留最近 1200 条）
- [12-27 09:42:08]⚠️ 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := false，与首页「暂停防护」按钮语义一致）
- [12-27 09:42:09]ℹ️ 🧩 内嵌订阅已启用：id667的GKD订阅🚀（id=667 · 1014 款应用）
- [12-27 09:42:09]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-27 09:42:09]ℹ️ 📦 厂商预装应用补充规则已合入本地订阅（批次 v13）：新增 14 款：com.hihonor.cloudmusic、com.hihonor.youku.video、com.hihonor.health、cn.longniu.pages、com.chuange.youjia、com.yxl.medicinemanager、com.zhaopin.social、com.douban.frodo、c
- [12-27 09:42:09]ℹ️ 🛡️ 豆瓣开屏误触治理（#2237）：上游订阅坐标点击组已默认停用，官方安全规则（文本/控件面，无坐标）已合入本地订阅——需要坐标兜底可在订阅页按应用重开
- [12-27 09:42:09]ℹ️ 🛡️ 微信朋友圈误触治理（#2302）：上游订阅朋友圈规则组已默认停用（头像启发式坐标 + 任意页返回键 = 误触源），官方精准版已合入本地订阅（默认关：文字/结构点击 + 隐藏广告标记坐标限 3 次 + 返回键只救广告落地页）——需要朋友圈广告跳过的请在订阅页开启官方组
- [12-27 09:42:09]ℹ️ 🛡️ 拼多多 back 误触治理（#2804）：上游订阅弹窗广告规则组已默认停用（返回键动作挂在首页主框架上——点个人中心被弹回首页的误触源），官方安全版已合入本地订阅（只点结构关闭钮，绝不按返回键）——需要弹窗跳过的请在订阅页开启安全版组
- [12-27 09:42:10]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-27 09:42:38]ℹ️ 🔔 发现新版本 v2.1.77（顶部横幅已提示，下载见「版本」页）
- [12-27 09:44:34]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-27 09:44:34]ℹ️ ✅ 全局规则组审计：3 组启用、全局规则 4 条——开屏广告-全局链路健康（普通应用由全局组兜底命中）
- [12-27 09:44:37]ℹ️ ⏸️ 扫描未执行（matching_disabled）——引擎闸门拦截，广告不会被处理
- [12-27 09:44:39]⚠️ 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := true，与首页「暂停防护」按钮语义一致）
- [12-27 09:45:00]ℹ️ ⚙️ 后台隐藏 → 开
- [12-27 09:45:05]ℹ️ 🧭 应用暂无规则（com.vivo.systemuiplugin）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-27 09:45:06]ℹ️ 🧭 应用暂无规则（com.vivo.upslide）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-27 09:45:07]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-27 09:45:19]ℹ️ 🧭 应用暂无规则（com.vivo.permissionmanager）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-27 09:45:51]ℹ️ 🧭 应用暂无规则（com.vivo.globalsearch）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-27 09:45:55]ℹ️ 🧱 规则未参与评估（com.kugou.android）：已停用组[局部广告-卡片广告/全屏广告-VIP弹窗/全屏广告-[看广告免费听歌]弹窗 等7组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["局部广告-卡片广告","全屏广告-VIP弹窗","全屏广告-[看广告免费听歌]弹窗","全屏广告-[开启音乐DJ]弹窗","局部广告-悬浮广告","全屏广告-签到弹窗","功能类-自动关闭速听模式"],"versionFiltere…
- [12-27 09:45:56]ℹ️ ⚡ 执行动作（酷狗音乐 · 开屏广告 · 规则）：clickCenter · 成功 · 检出:/event/fresh/114ms {"kind":"action_performed","message":"⚡ 执行动作（酷狗音乐 · 开屏广告 · 规则）：clickCenter · 成功 · 检出:/event/fresh/114ms","actionType":"clickCenter","result":true,"durationMs":1…
- [12-27 09:45:57]⚠️ 🔁 点击后广告疑似仍在（com.kugou.android · 开屏广告 · 规则）：成功点击后 1s 内规则仍持续命中评估 3 轮 · E1-1r8ot ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-27 09:46:20]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-27 09:46:22]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-27 09:48:14]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-27 09:48:14]ℹ️ ✅ 全局规则组审计：3 组启用、全局规则 5 条——开屏广告-全局链路健康（普通应用由全局组兜底命中）
- [12-27 09:48:14]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-27 09:48:16]ℹ️ 🧭 应用暂无规则（com.vivo.upslide）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-27 09:48:29]ℹ️ 🧭 应用暂无规则（com.vivo.globalsearch）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-27 09:48:45]ℹ️ ⚙️ 后台隐藏 → 关
- [12-27 09:48:54]ℹ️ ⚙️ 后台隐藏 → 开
- [12-27 09:49:00]ℹ️ 🧱 规则未参与评估（com.kugou.android）：已停用组[局部广告-卡片广告/全屏广告-VIP弹窗/全屏广告-[看广告免费听歌]弹窗 等7组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["局部广告-卡片广告","全屏广告-VIP弹窗","全屏广告-[看广告免费听歌]弹窗","全屏广告-[开启音乐DJ]弹窗","局部广告-悬浮广告","全屏广告-签到弹窗","功能类-自动关闭速听模式"],"versionFiltere…
- [12-27 09:49:02]ℹ️ ⚡ 执行动作（酷狗音乐 · 开屏广告 · 规则）：clickCenter · 成功 · 检出:/root/fresh/112ms {"kind":"action_performed","message":"⚡ 执行动作（酷狗音乐 · 开屏广告 · 规则）：clickCenter · 成功 · 检出:/root/fresh/112ms","actionType":"clickCenter","result":true,"durationMs":15…
- [12-27 09:49:04]⚠️ 🔁 点击后广告疑似仍在（com.kugou.android · 开屏广告 · 规则）：成功点击后 1s 内规则仍持续命中评估 3 轮 · E1-1v8bp ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-27 09:49:14]ℹ️ ❔ 跳过结果未确认（com.kugou.android · 开屏广告 · 规则）：观察窗内无后续评估证据（页面可能已切换但无规则活动）· E1-1v8bp {"eventId":"E1-1v8bp","appId":"com.kugou.android","activityId":"com.kugou.android.app.MediaActivity","groupName":"开屏广告","ruleName":"","evidence":"none","success…
- [12-27 09:49:15]ℹ️ ⚡ 执行动作（酷狗音乐 · 开屏广告 · 规则）：clickCenter · 成功 · 检出:/root/fresh/0ms {"kind":"action_performed","message":"⚡ 执行动作（酷狗音乐 · 开屏广告 · 规则）：clickCenter · 成功 · 检出:/root/fresh/0ms","actionType":"clickCenter","result":true,"durationMs":154,…
- [12-27 09:49:22]ℹ️ 🧱 规则未参与评估（com.fileunzip.zxwknight）：已停用组[全屏广告-弹窗广告/全屏广告-升级专业版弹窗/全屏广告-软件推广 等4组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告-弹窗广告","全屏广告-升级专业版弹窗","全屏广告-软件推广","更新提示"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-27 09:49:23]ℹ️ ❔ 跳过结果未确认（com.kugou.android · 开屏广告 · 规则）：观察窗内无后续评估证据（页面可能已切换但无规则活动）· E2-1vi61 {"eventId":"E2-1vi61","appId":"com.kugou.android","activityId":"com.kugou.android.app.MediaActivity","groupName":"开屏广告","ruleName":"","evidence":"none","success…
- [12-27 09:49:26]ℹ️ ⚡ 执行动作（解压专家 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/forced/fresh/72ms {"kind":"action_performed","message":"⚡ 执行动作（解压专家 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/forced/fresh/72ms","actionType":"clickNode","result":true,"durationMs":6,…
- [12-27 09:49:26]⚠️ 🔁 点击后广告疑似仍在（com.fileunzip.zxwknight · 开屏广告-全局 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E3-1vqep ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-27 09:49:32]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.fileunzip.zxwknight）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 09:49:41]ℹ️ ✅ 跳过结果确认（com.fileunzip.zxwknight · 开屏广告-全局 · 规则）：目标消失(同页规则不再命中) · 15425ms 内取得证据 · E3-1vqep {"eventId":"E3-1vqep","appId":"com.fileunzip.zxwknight","activityId":"com.fileunzip.zxwknight.activity.MainActivity","groupName":"开屏广告-全局","ruleName":"","eviden…
- [12-27 09:49:49]ℹ️ ❓ 规则未命中（com.azure.authenticatorvideo）：161 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×139 · node_unavailable×20 · query_child_unavailable×2 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.tencent.a.SetupInfoActivity","windowStartMs":1798336181426,"scans":161,"statuses":{"not_matched":139,"node_unavailable":20,"query_child_unava…
- [12-27 09:49:51]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.azure.authenticatorvideo）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 09:50:17]ℹ️ 🧭 应用暂无规则（com.vivo.systemuiplugin）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-27 09:50:18]ℹ️ ❓ 规则未命中（com.azure.authenticatorvideo）：40 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×35 · MatchTimeout×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.kodet.host.MainActivity","windowStartMs":1798336189544,"scans":40,"statuses":{"not_matched":35,"MatchTimeout":5},"groups":["订阅667·开屏广告-全局","订…
- [12-27 09:50:26]ℹ️ ❓ 规则未命中（com.azure.authenticatorvideo）：156 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×146 · node_unavailable×10 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.kodet.host.native.NativeHostActivity","windowStartMs":1798336218458,"scans":156,"statuses":{"not_matched":146,"node_unavailable":10},"groups"…
- [12-27 09:50:51]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.azure.authenticatorvideo）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 09:51:34]ℹ️ ❓ 规则未命中（com.azure.authenticatorvideo）：43 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×33 · node_unavailable×5 · MatchTimeout×5 · 样本[规则2] ——上传日志可帮我们补规则 {"activityId":"com.kodet.host.native.NativeHostActivity","windowStartMs":1798336226475,"scans":43,"statuses":{"not_matched":33,"node_unavailable":5,"MatchTimeou…
- [12-27 09:51:42]ℹ️ ❓ 规则未命中（com.azure.authenticatorvideo）：210 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×205 · node_unavailable×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.kodet.host.native.NativeHostActivity","windowStartMs":1798336294365,"scans":210,"statuses":{"not_matched":205,"node_unavailable":5},"groups":…
- [12-27 09:51:51]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.azure.authenticatorvideo）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 09:51:58]ℹ️ ❓ 规则未命中（com.azure.authenticatorvideo）：35 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×28 · query_child_unavailable×2 · MatchTimeout×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.kodet.host.native.NativeHostActivity","windowStartMs":1798336302481,"scans":35,"statuses":{"not_matched":28,"query_child_unavailable":2,"Matc…
- [12-27 09:52:06]ℹ️ ❓ 规则未命中（com.azure.authenticatorvideo）：220 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×220 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.kodet.host.native.NativeHostActivity","windowStartMs":1798336318396,"scans":220,"statuses":{"not_matched":220},"groups":["订阅667·开屏广告-全局","订阅6…
- [12-27 09:52:52]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.azure.authenticatorvideo）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 09:53:27]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-27 09:53:28]ℹ️ 🧭 应用暂无规则（com.vivo.daemonService）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-27 09:54:00]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.azure.authenticatorvideo）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 09:57:14]ℹ️ ❓ 规则未命中（com.azure.authenticatorvideo）：40 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · node_unavailable×5 · not_matched×30 · MatchTimeout×5 ——上传日志可帮我们补规则 {"activityId":"com.kodet.host.PlayerActivity","windowStartMs":1798336453490,"scans":40,"statuses":{"node_unavailable":5,"not_matched":30,"MatchTimeout":5},"grou…
- [12-27 09:57:22]ℹ️ ❓ 规则未命中（com.azure.authenticatorvideo）：180 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×169 · node_unavailable×11 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.kodet.host.PlayerActivity","windowStartMs":1798336634260,"scans":180,"statuses":{"not_matched":169,"node_unavailable":11},"groups":["订阅667·开屏…
- [12-27 09:57:31]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.azure.authenticatorvideo）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 09:58:08]ℹ️ ❓ 规则未命中（com.azure.authenticatorvideo）：35 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · node_unavailable×10 · not_matched×20 · MatchTimeout×5 ——上传日志可帮我们补规则 {"activityId":"com.kodet.host.PlayerActivity","windowStartMs":1798336642354,"scans":35,"statuses":{"node_unavailable":10,"not_matched":20,"MatchTimeout":5},"gro…
- [12-27 09:58:16]ℹ️ ❓ 规则未命中（com.azure.authenticatorvideo）：202 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×197 · node_unavailable×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.kodet.host.PlayerActivity","windowStartMs":1798336688418,"scans":202,"statuses":{"not_matched":197,"node_unavailable":5},"groups":["订阅667·开屏广…
- [12-27 09:59:10]ℹ️ 🧭 应用暂无规则（com.vivo.upslide）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-27 09:59:10]ℹ️ ❓ 规则未命中（com.azure.authenticatorvideo）：48 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×42 · MatchTimeout×6 · 样本[规则2] ——上传日志可帮我们补规则 {"activityId":"com.kodet.host.PlayerActivity","windowStartMs":1798336696418,"scans":48,"statuses":{"not_matched":42,"MatchTimeout":6},"groups":["订阅667·开屏广告-全局",…
- [12-27 09:59:19]ℹ️ ❓ 规则未命中（com.azure.authenticatorvideo）：196 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×177 · node_unavailable×19 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.kodet.host.PlayerActivity","windowStartMs":1798336750985,"scans":196,"statuses":{"not_matched":177,"node_unavailable":19},"groups":["订阅667·开屏…
- [12-27 09:59:24]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.azure.authenticatorvideo）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 10:01:32]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.azure.authenticatorvideo）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 10:02:11]ℹ️ ❓ 规则未命中（com.azure.authenticatorvideo）：40 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×25 · node_unavailable×5 · query_child_unavailable×2 · MatchTimeout×8 · 样本[规则0] ——上传日志可 {"activityId":"com.kodet.host.native.NativeHostActivity","windowStartMs":1798336759350,"scans":40,"statuses":{"not_matched":25,"node_unavailable":5,"query_child…
- [12-27 10:02:19]ℹ️ ❓ 规则未命中（com.azure.authenticatorvideo）：198 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×195 · node_unavailable×3 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.kodet.host.PlayerActivity","windowStartMs":1798336931801,"scans":198,"statuses":{"not_matched":195,"node_unavailable":3},"groups":["订阅667·开屏广…
- [12-27 10:03:50]ℹ️ 🧭 应用暂无规则（com.vivo.systemuiplugin）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-27 10:03:50]ℹ️ ❓ 规则未命中（com.azure.authenticatorvideo）：65 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · node_unavailable×20 · not_matched×40 · MatchTimeout×5 ——上传日志可帮我们补规则 {"activityId":"com.kodet.host.PlayerActivity","windowStartMs":1798337002948,"scans":65,"statuses":{"node_unavailable":20,"not_matched":40,"MatchTimeout":5},"gro…
- [12-27 10:03:58]ℹ️ ❓ 规则未命中（com.azure.authenticatorvideo）：185 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×165 · node_unavailable×20 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.kodet.host.PlayerActivity","windowStartMs":1798337030277,"scans":185,"statuses":{"not_matched":165,"node_unavailable":20},"groups":["订阅667·开屏…
- [12-27 10:05:13]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.azure.authenticatorvideo）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 10:05:16]ℹ️ ❓ 规则未命中（com.azure.authenticatorvideo）：35 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×20 · node_unavailable×10 · MatchTimeout×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.kodet.host.PlayerActivity","windowStartMs":1798337038371,"scans":35,"statuses":{"not_matched":20,"node_unavailable":10,"MatchTimeout":5},"gro…
- [12-27 10:05:24]ℹ️ ❓ 规则未命中（com.azure.authenticatorvideo）：201 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×196 · node_unavailable×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.kodet.host.PlayerActivity","windowStartMs":1798337116490,"scans":201,"statuses":{"not_matched":196,"node_unavailable":5},"groups":["订阅667·开屏广…
- [12-27 10:07:18]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.azure.authenticatorvideo）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 10:08:18]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.azure.authenticatorvideo）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 10:09:19]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.azure.authenticatorvideo）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 10:09:53]ℹ️ 🧭 应用暂无规则（com.vivo.upslide）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-27 10:10:19]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.azure.authenticatorvideo）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 10:10:38]ℹ️ 🧭 应用暂无规则（com.vivo.globalsearch）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-27 10:10:39]ℹ️ ❓ 规则未命中（com.azure.authenticatorvideo）：45 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · node_unavailable×10 · not_matched×30 · MatchTimeout×5 ——上传日志可帮我们补规则 {"activityId":"com.kodet.host.native.NativeHostActivity","windowStartMs":1798337350915,"scans":45,"statuses":{"node_unavailable":10,"not_matched":30,"MatchTimeo…
- [12-27 10:10:47]ℹ️ ❓ 规则未命中（com.azure.authenticatorvideo）：137 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×126 · node_unavailable×10 · query_child_unavailable×1 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.kodet.host.MainActivity","windowStartMs":1798337439072,"scans":137,"statuses":{"not_matched":126,"node_unavailable":10,"query_child_unavailab…
- [12-27 10:11:20]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.azure.authenticatorvideo）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 10:12:15]ℹ️ 🧱 规则未参与评估（com.vivo.upslide）：已停用组[功能类-交互池-微信扫码] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-交互池-微信扫码"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-27 10:12:15]ℹ️ 🧭 应用暂无规则（com.vivo.card）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-27 10:12:16]ℹ️ ❓ 规则未命中（com.azure.authenticatorvideo）：40 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×34 · MatchTimeout×6 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.kodet.host.MainActivity","windowStartMs":1798337447111,"scans":40,"statuses":{"not_matched":34,"MatchTimeout":6},"groups":["订阅667·开屏广告-全局","订…
- [12-27 10:12:24]ℹ️ ❓ 规则未命中（com.azure.authenticatorvideo）：148 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×133 · node_unavailable×15 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.kodet.host.native.NativeHostActivity","windowStartMs":1798337536272,"scans":148,"statuses":{"not_matched":133,"node_unavailable":15},"groups"…
- [12-27 10:12:26]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.azure.authenticatorvideo）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 10:13:27]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.azure.authenticatorvideo）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 10:14:28]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.azure.authenticatorvideo）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 10:15:28]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.azure.authenticatorvideo）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 10:16:20]ℹ️ ❓ 规则未命中（com.azure.authenticatorvideo）：1108 轮评估未命中（节流汇总：11 窗口同款 · 自 1798337544478） · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×1033 · node_unavailable×32 · query_child_unavailable {"activityId":"com.kodet.host.native.NativeHostActivity","windowStartMs":1798337544478,"scans":1108,"statuses":{"not_matched":1033,"node_unavailable":32,"query_…

## 4. 异常与失败
- [12-27 09:42:08] 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := false，与首页「暂停防护」按钮语义一致）
- [12-27 09:44:39] 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := true，与首页「暂停防护」按钮语义一致）
- [12-27 09:45:57] 🔁 点击后广告疑似仍在（com.kugou.android · 开屏广告 · 规则）：成功点击后 1s 内规则仍持续命中评估 3 轮 · E1-1r8ot ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-27 09:49:04] 🔁 点击后广告疑似仍在（com.kugou.android · 开屏广告 · 规则）：成功点击后 1s 内规则仍持续命中评估 3 轮 · E1-1v8bp ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-27 09:49:26] 🔁 点击后广告疑似仍在（com.fileunzip.zxwknight · 开屏广告-全局 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E3-1vqep ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- 上次崩溃堆栈: 无

## 5. 统计摘要
- 详细窗口(120 条内): 执行动作 4 · 动作失败 0 · 匹配未命中汇总 24 · 记录共 93 条
- 失败原因链: 规则未参与评估 8 · 点击后广告疑似仍在 3 · 引擎闸门拦截 21
- 跳过结果链: 已确认广告消失 1 · 结果未确认 2（eventId 关联动作行）
- 匹配性能窗口(最近样本): 事件→动作 72/72(n=3) · 事件→首扫 390/1755(n=64) · 动作API耗时 153/153(n=3)（p50/p95, ms）
- 检出通道窗口: 命中 n=3〔root 2 · forced 1〕｜地板补偿派发 547 次
- 应用触发榜: 酷狗音乐(com.kugou.android) 3 次（动作执行口径，非确认跳过）
- 应用触发榜: 解压专家(com.fileunzip.zxwknight) 1 次（动作执行口径，非确认跳过）

## 6. 日志说明
- 采集范围: 详细引擎日志表(上限 1200 条,本次取最近 120 条) + 触发记录表(上限 500 条,本次取 30 条) + 崩溃存档(≤20 份,非删除式读取)
- 统计口径: 「进程本次启动」计数为本次进程生命周期累计;「窗口」指本次上传所取日志条数范围;能耗口径与 7.15.14 一致(系数估算,非实测)
- 失败诊断链: 规则未参与评估(停用/不兼容/版本门槛/页面不适用) · 规则未命中(含首个未命中样本) · 动作失败(细分节点不可见/拒绝点击/手势缺失) · 点击后广告疑似仍在(代理信号) · 引擎闸门拦截
- 跳过结果状态机(v8.1.1): 动作成功后 8s 观察窗内——同规则不再命中或页面切换 → splash_dismissed；无后续证据 → result_unknown；同规则再次命中 → action_no_effect 链。同一 eventId 贯穿动作行与结果行
- 性能口径: p50/p95 为最近 64 个样本的分布，事件→动作为「事件到达→动作完成」粗口径（含排队），扫描→命中为单轮扫描内首个命中耗时
- 口径说明(v8.1.8): 「执行动作/触发/累计触发」= 动作执行成功，不等于广告确认消失；只有「已确认广告消失」才是确认口径（动作行与结果行经 eventId 关联）
- 脱敏说明: 手机号/身份证/邮箱/IPv4 在提交前后双层脱敏;屏幕内容不会上传;订阅与规则数据仅含包名/类名/选择器文本
