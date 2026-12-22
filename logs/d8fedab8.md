<!-- skip-ad-record:{"schema":2,"type":"engine-log","device":"d8fedab8","model":"nubia NX712J","android":"14","sdk":34,"ver":"2.1.48","code":98000,"ch":"72小时自动","at":"2026-12-22T21:59:06Z"} -->

## 0. 批次历史（本设备上传事务日志，最近 1 次）
| 时间 | 版本 | 动作 | 确认消失 | 未命中 | 失败 |
|---|---|---|---|---|---|
| 2026-12-23 05:59 | v2.1.48 | 5 | 3 | 21 | 0 |

## 1. 基本环境
- 应用: 开屏卫士 v2.1.48 (98000) · 通道 gkd
- 设备: nubia NX712J (PQ82A11), Android 14 (SDK 34)
- 上传设备号: d8fedab8（安装内稳定随机标识，用于日志归并关联，非硬件标识）
- 引擎状态: 无障碍服务运行中
- 上传时前台应用: 
- 进程本次启动: 无障碍事件 1386 · 规则扫描 431 · 拦截总数(累计) 5
- 上传通道: 72小时自动
- 能耗估算: 614 µWh（事件 1386×0.22 + 扫描 431×0.72，系数估算非实测）

## 2. 最新触发记录（最多 30 条）
- [12-22 21:53:39] ⚡ 执行动作（百度网盘 · 开屏广告-全局 · 规则）：clickCenter · 成功 · 检出:/event/fresh/176ms {"kind":"action_performed","message":"⚡ 执行动作（百度网盘 · 开屏广告-全局 · 规则）：clickCenter · 成功 · 检出:/event/fresh/176ms","actionType":"clickCenter","result":true,"durationMs… · 🔁点击后广告疑似仍在
- [12-22 20:47:22] ⚡ 执行动作（百度网盘 · 开屏广告-全局 · 规则）：clickCenter · 成功 · 检出:/event/fresh/54ms {"kind":"action_performed","message":"⚡ 执行动作（百度网盘 · 开屏广告-全局 · 规则）：clickCenter · 成功 · 检出:/event/fresh/54ms","actionType":"clickCenter","result":true,"durationMs"… · ✅已确认广告消失
- [12-22 20:46:48] ⚡ 执行动作（百度网盘 · 开屏广告-全局 · 规则）：clickCenter · 成功 · 检出:/event/fresh/33ms {"kind":"action_performed","message":"⚡ 执行动作（百度网盘 · 开屏广告-全局 · 规则）：clickCenter · 成功 · 检出:/event/fresh/33ms","actionType":"clickCenter","result":true,"durationMs"… · 🔁点击后广告疑似仍在
- [12-22 20:45:30] ⚡ 执行动作（百度网盘 · 开屏广告-全局 · 规则）：clickCenter · 成功 · 检出:/root/fresh/40ms {"kind":"action_performed","message":"⚡ 执行动作（百度网盘 · 开屏广告-全局 · 规则）：clickCenter · 成功 · 检出:/root/fresh/40ms","actionType":"clickCenter","result":true,"durationMs":… · ✅已确认广告消失
- [12-22 20:45:29] ⚡ 执行动作（百度网盘 · 开屏广告-全局 · 规则）：clickCenter · 成功 · 检出:/root/fresh/60ms {"kind":"action_performed","message":"⚡ 执行动作（百度网盘 · 开屏广告-全局 · 规则）：clickCenter · 成功 · 检出:/root/fresh/60ms","actionType":"clickCenter","result":true,"durationMs":… · 🔁点击后广告疑似仍在

## 3. 详细执行记录（引擎日志最近 120 条，时间正序；表内保留最近 1200 条）
- [12-22 20:43:24]ℹ️ 🧩 内嵌订阅已启用：id667的GKD订阅🚀（id=667 · 1014 款应用）
- [12-22 20:43:24]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-22 20:43:24]ℹ️ 📦 厂商预装应用补充规则已合入本地订阅（批次 v13）：新增 14 款：com.hihonor.cloudmusic、com.hihonor.youku.video、com.hihonor.health、cn.longniu.pages、com.chuange.youjia、com.yxl.medicinemanager、com.zhaopin.social、com.douban.frodo、c
- [12-22 20:43:24]ℹ️ 🛡️ 豆瓣开屏误触治理（#2237）：上游订阅坐标点击组已默认停用，官方安全规则（文本/控件面，无坐标）已合入本地订阅——需要坐标兜底可在订阅页按应用重开
- [12-22 20:43:24]ℹ️ 🛡️ 微信朋友圈误触治理（#2302）：上游订阅朋友圈规则组已默认停用（头像启发式坐标 + 任意页返回键 = 误触源），官方精准版已合入本地订阅（默认关：文字/结构点击 + 隐藏广告标记坐标限 3 次 + 返回键只救广告落地页）——需要朋友圈广告跳过的请在订阅页开启官方组
- [12-22 20:43:24]ℹ️ 🛡️ 拼多多 back 误触治理（#2804）：上游订阅弹窗广告规则组已默认停用（返回键动作挂在首页主框架上——点个人中心被弹回首页的误触源），官方安全版已合入本地订阅（只点结构关闭钮，绝不按返回键）——需要弹窗跳过的请在订阅页开启安全版组
- [12-22 20:43:24]⚠️ 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := false，与首页「暂停防护」按钮语义一致）
- [12-22 20:43:24]ℹ️ ⏸ 防护已暂停（暂停期间不匹配不点击）
- [12-22 20:43:30]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-22 20:43:34]ℹ️ 🔔 发现新版本 v2.1.49（顶部横幅已提示，下载见「版本」页）
- [12-22 20:44:49]ℹ️ ⚙️ 后台隐藏 → 开
- [12-22 20:45:20]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-22 20:45:20]ℹ️ ✅ 全局规则组审计：3 组启用、全局规则 4 条——开屏广告-全局链路健康（普通应用由全局组兜底命中）
- [12-22 20:45:20]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-22 20:45:20]ℹ️ ⏸️ 扫描未执行（matching_disabled）——引擎闸门拦截，广告不会被处理
- [12-22 20:45:25]⚠️ 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := true，与首页「暂停防护」按钮语义一致）
- [12-22 20:45:28]ℹ️ 🧱 规则未参与评估（com.baidu.netdisk）：已停用组[全屏广告-弹窗广告/局部广告-卡片广告/更新提示 等7组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告-弹窗广告","局部广告-卡片广告","更新提示","权限提示-通知权限","评价提示","局部广告-悬浮广告","分段广告-暂不开启自动备份"],"versionFilteredRules":0,"activityFilt…
- [12-22 20:45:29]ℹ️ ⚡ 执行动作（百度网盘 · 开屏广告-全局 · 规则）：clickCenter · 成功 · 检出:/root/fresh/60ms {"kind":"action_performed","message":"⚡ 执行动作（百度网盘 · 开屏广告-全局 · 规则）：clickCenter · 成功 · 检出:/root/fresh/60ms","actionType":"clickCenter","result":true,"durationMs":…
- [12-22 20:45:29]⚠️ 🔁 点击后广告疑似仍在（com.baidu.netdisk · 开屏广告-全局 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E1-7uf2y ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-22 20:45:30]ℹ️ ⚡ 执行动作（百度网盘 · 开屏广告-全局 · 规则）：clickCenter · 成功 · 检出:/root/fresh/40ms {"kind":"action_performed","message":"⚡ 执行动作（百度网盘 · 开屏广告-全局 · 规则）：clickCenter · 成功 · 检出:/root/fresh/40ms","actionType":"clickCenter","result":true,"durationMs":…
- [12-22 20:45:30]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.baidu.netdisk）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 20:45:51]ℹ️ 🧱 规则未参与评估（com.smile.gifmaker）：已停用组[全屏广告-红包弹窗/局部广告-首页左侧红包悬浮控件/功能类-推荐关注 等6组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告-红包弹窗","局部广告-首页左侧红包悬浮控件","功能类-推荐关注","评价提示","全屏广告-直播间广告","分段广告-信息流广告"],"versionFilteredRules":0,"activityFiltered…
- [12-22 20:45:51]ℹ️ ✅ 跳过结果确认（com.baidu.netdisk · 开屏广告-全局 · 规则）：目标消失(同页规则不再命中) · 21104ms 内取得证据 · E2-7ug24 {"eventId":"E2-7ug24","appId":"com.baidu.netdisk","activityId":"com.baidu.netdisk.advertise.ui.SplashAdActivity","groupName":"开屏广告-全局","ruleName":"","evidence":…
- [12-22 20:46:06]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-22 20:46:13]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-22 20:46:13]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-22 20:46:13]ℹ️ ✅ 全局规则组审计：3 组启用、全局规则 5 条——开屏广告-全局链路健康（普通应用由全局组兜底命中）
- [12-22 20:46:26]ℹ️ ⚙️ 后台隐藏 → 关
- [12-22 20:46:27]ℹ️ ⚙️ 后台隐藏 → 开
- [12-22 20:46:45]ℹ️ 🧱 规则未参与评估（com.baidu.netdisk）：已停用组[全屏广告-弹窗广告/局部广告-卡片广告/更新提示 等7组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告-弹窗广告","局部广告-卡片广告","更新提示","权限提示-通知权限","评价提示","局部广告-悬浮广告","分段广告-暂不开启自动备份"],"versionFilteredRules":0,"activityFilt…
- [12-22 20:46:48]ℹ️ ⚡ 执行动作（百度网盘 · 开屏广告-全局 · 规则）：clickCenter · 成功 · 检出:/event/fresh/33ms {"kind":"action_performed","message":"⚡ 执行动作（百度网盘 · 开屏广告-全局 · 规则）：clickCenter · 成功 · 检出:/event/fresh/33ms","actionType":"clickCenter","result":true,"durationMs"…
- [12-22 20:46:48]⚠️ 🔁 点击后广告疑似仍在（com.baidu.netdisk · 开屏广告-全局 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E1-7w44r ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-22 20:46:55]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.baidu.netdisk）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 20:47:14]ℹ️ ✅ 跳过结果确认（com.baidu.netdisk · 开屏广告-全局 · 规则）：目标消失(同页规则不再命中) · 26529ms 内取得证据 · E1-7w44r {"eventId":"E1-7w44r","appId":"com.baidu.netdisk","activityId":"com.baidu.netdisk.ui.MainActivity","groupName":"开屏广告-全局","ruleName":"","evidence":"目标消失(同页规则不再命中…
- [12-22 20:47:22]ℹ️ ⚡ 执行动作（百度网盘 · 开屏广告-全局 · 规则）：clickCenter · 成功 · 检出:/event/fresh/54ms {"kind":"action_performed","message":"⚡ 执行动作（百度网盘 · 开屏广告-全局 · 规则）：clickCenter · 成功 · 检出:/event/fresh/54ms","actionType":"clickCenter","result":true,"durationMs"…
- [12-22 20:47:26]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-22 20:47:35]ℹ️ 🧭 应用暂无规则（com.zte.zgesture）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-22 20:47:46]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-22 21:53:36]ℹ️ 🧱 规则未参与评估（com.baidu.netdisk）：已停用组[全屏广告-弹窗广告/局部广告-卡片广告/更新提示 等7组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告-弹窗广告","局部广告-卡片广告","更新提示","权限提示-通知权限","评价提示","局部广告-悬浮广告","分段广告-暂不开启自动备份"],"versionFilteredRules":0,"activityFilt…
- [12-22 21:53:37]ℹ️ ✅ 跳过结果确认（com.baidu.netdisk · 开屏广告-全局 · 规则）：目标消失(同页规则不再命中) · 3975483ms 内取得证据 · E2-7wu5i {"eventId":"E2-7wu5i","appId":"com.baidu.netdisk","activityId":"com.baidu.netdisk.ui.MainActivity","groupName":"开屏广告-全局","ruleName":"","evidence":"目标消失(同页规则不再命中…
- [12-22 21:53:39]ℹ️ ⚡ 执行动作（百度网盘 · 开屏广告-全局 · 规则）：clickCenter · 成功 · 检出:/event/fresh/176ms {"kind":"action_performed","message":"⚡ 执行动作（百度网盘 · 开屏广告-全局 · 规则）：clickCenter · 成功 · 检出:/event/fresh/176ms","actionType":"clickCenter","result":true,"durationMs…
- [12-22 21:53:39]⚠️ 🔁 点击后广告疑似仍在（com.baidu.netdisk · 开屏广告-全局 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E3-ahnz ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-22 21:53:41]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-22 23:50:14]ℹ️ 🧭 应用暂无规则（com.zte.floatassist）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-22 23:50:47]ℹ️ 🧭 应用暂无规则（com.zte.zgesture）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-23 00:02:26]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-23 01:19:40]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-23 01:19:47]ℹ️ ❔ 跳过结果未确认（com.baidu.netdisk · 开屏广告-全局 · 规则）：观察窗内无后续评估证据（页面可能已切换但无规则活动）· E3-ahnz {"eventId":"E3-ahnz","appId":"com.baidu.netdisk","activityId":"com.baidu.netdisk.ui.MainActivity","groupName":"开屏广告-全局","ruleName":"","evidence":"none","success…
- [12-23 01:19:55]ℹ️ ❓ 规则未命中（video.downloader.tiktok.instagram.file.saver.vault）：84 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×78 · query_child_unavailable×1 · node_unavailable×5 · 样本[规则0] —— {"activityId":"com.videodownloader.main.ui.activity.MainActivity","windowStartMs":1797959987505,"scans":84,"statuses":{"not_matched":78,"query_child_unavailable…
- [12-23 01:20:03]ℹ️ ⏸️ 扫描未执行（rules_not_alive · video.downloader.tiktok.instagram.file.saver.vault）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 01:20:13]ℹ️ 🧭 应用暂无规则（com.zte.floatassist）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-23 01:20:13]ℹ️ ❓ 规则未命中（video.downloader.tiktok.instagram.file.saver.vault）：86 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×64 · node_unavailable×15 · query_child_unavailable×1 · MatchTime {"activityId":"com.videodownloader.main.ui.activity.MainActivity","windowStartMs":1797959995512,"scans":86,"statuses":{"not_matched":64,"node_unavailable":15,"q…
- [12-23 01:20:21]ℹ️ ❓ 规则未命中（video.downloader.tiktok.instagram.file.saver.vault）：134 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×114 · node_unavailable×20 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.videodownloader.main.ui.activity.video.DownloadTaskVideoPlayerActivity","windowStartMs":1797960013588,"scans":134,"statuses":{"not_matched":1…
- [12-23 05:51:06]ℹ️ 🧭 应用暂无规则（com.zte.zgesture）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-23 05:51:34]ℹ️ 🧱 规则未参与评估（com.smile.gifmaker）：已停用组[全屏广告-红包弹窗/局部广告-首页左侧红包悬浮控件/功能类-推荐关注 等6组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告-红包弹窗","局部广告-首页左侧红包悬浮控件","功能类-推荐关注","评价提示","全屏广告-直播间广告","分段广告-信息流广告"],"versionFilteredRules":0,"activityFiltered…
- [12-23 05:51:42]ℹ️ ❓ 规则未命中（com.smile.gifmaker）：78 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×73 · node_unavailable×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1797976294337,"scans":78,"statuses":{"not_matched":73,"node_unavailable":5},"groups":["订阅667·开屏广…
- [12-23 05:51:47]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 05:52:40]ℹ️ ❓ 规则未命中（com.smile.gifmaker）：18 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×7 · query_child_unavailable×2 · MatchTimeout×9 · 样本[规则2] ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1797976302644,"scans":18,"statuses":{"not_matched":7,"query_child_unavailable":2,"MatchTimeout":…
- [12-23 05:52:48]ℹ️ ❓ 规则未命中（com.smile.gifmaker）：83 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · query_child_unavailable×2 · not_matched×59 · node_unavailable×22 · 样本[规则2] ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1797976360387,"scans":83,"statuses":{"query_child_unavailable":2,"not_matched":59,"node_unavaila…
- [12-23 05:52:49]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 05:53:00]ℹ️ ❓ 规则未命中（com.smile.gifmaker）：17 轮评估未命中 · 组[订阅667·更新提示-全局 / 订阅667·青少年模式-全局 / 订阅667·开屏广告-全局] · not_matched×5 · MatchTimeout×12 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1797976368419,"scans":17,"statuses":{"not_matched":5,"MatchTimeout":12},"groups":["订阅667·更新提示-全局…
- [12-23 05:53:08]ℹ️ ❓ 规则未命中（com.smile.gifmaker）：105 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×88 · node_unavailable×15 · query_child_unavailable×2 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1797976380493,"scans":105,"statuses":{"not_matched":88,"node_unavailable":15,"query_child_unavai…
- [12-23 05:53:28]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-23 05:53:30]ℹ️ ❓ 规则未命中（com.smile.gifmaker）：25 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×14 · node_unavailable×7 · MatchTimeout×4 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1797976388549,"scans":25,"statuses":{"not_matched":14,"node_unavailable":7,"MatchTimeout":4},"gr…
- [12-23 05:53:52]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 05:54:37]ℹ️ ❓ 规则未命中（com.smile.gifmaker）：30 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · node_unavailable×5 · not_matched×16 · MatchTimeout×9 ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1797976461076,"scans":30,"statuses":{"node_unavailable":5,"not_matched":16,"MatchTimeout":9},"gr…
- [12-23 05:54:45]ℹ️ ❓ 规则未命中（com.smile.gifmaker）：110 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×85 · node_unavailable×25 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1797976477317,"scans":110,"statuses":{"not_matched":85,"node_unavailable":25},"groups":["订阅667·开…
- [12-23 05:54:52]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 05:55:52]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 05:56:00]ℹ️ ❓ 规则未命中（com.smile.gifmaker）：15 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · node_unavailable×5 · not_matched×10 ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1797976485704,"scans":15,"statuses":{"node_unavailable":5,"not_matched":10},"groups":["订阅667·开屏广…
- [12-23 05:56:09]ℹ️ ❓ 规则未命中（com.smile.gifmaker）：110 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×91 · node_unavailable×15 · query_child_unavailable×4 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1797976560981,"scans":110,"statuses":{"not_matched":91,"node_unavailable":15,"query_child_unavai…
- [12-23 05:56:34]ℹ️ ❓ 规则未命中（com.smile.gifmaker）：15 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · node_unavailable×5 · not_matched×5 · MatchTimeout×5 ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1797976569281,"scans":15,"statuses":{"node_unavailable":5,"not_matched":5,"MatchTimeout":5},"gro…
- [12-23 05:56:42]ℹ️ ❓ 规则未命中（com.smile.gifmaker）：101 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · query_child_unavailable×5 · not_matched×87 · node_unavailable×9 · 样本[规则2] ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1797976594119,"scans":101,"statuses":{"query_child_unavailable":5,"not_matched":87,"node_unavail…
- [12-23 05:56:53]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 05:56:56]ℹ️ ❓ 规则未命中（com.smile.gifmaker）：20 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×10 · node_unavailable×5 · MatchTimeout×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1797976602637,"scans":20,"statuses":{"not_matched":10,"node_unavailable":5,"MatchTimeout":5},"gr…
- [12-23 05:57:04]ℹ️ ❓ 规则未命中（com.smile.gifmaker）：120 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×120 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1797976616024,"scans":120,"statuses":{"not_matched":120},"groups":["订阅667·开屏广告-全局","订阅667·更新提示-全…
- [12-23 05:57:50]ℹ️ ❓ 规则未命中（com.smile.gifmaker）：35 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×26 · MatchTimeout×9 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1797976624122,"scans":35,"statuses":{"not_matched":26,"MatchTimeout":9},"groups":["订阅667·开屏广告-全局…
- [12-23 05:58:00]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 05:58:34]ℹ️ 🧭 应用暂无规则（com.zte.floatassist）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-23 05:58:41]ℹ️ ❓ 规则未命中（com.smile.gifmaker）：88 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · query_child_unavailable×2 · not_matched×73 · node_unavailable×13 · 样本[规则2] ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1797976712818,"scans":88,"statuses":{"query_child_unavailable":2,"not_matched":73,"node_unavaila…
- [12-23 05:59:00]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 05:59:06]ℹ️ ❓ 规则未命中（video.downloader.tiktok.instagram.file.saver.vault）：5 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.videodownloader.main.ui.activity.MainActivity","windowStartMs":1797960021957,"scans":5,"statuses":{"not_matched":5},"groups":["订阅667·开屏广告-全局"…
- [12-23 05:59:06]ℹ️ ❓ 规则未命中（com.smile.gifmaker）：20 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · node_unavailable×5 · not_matched×10 · MatchTimeout×5 ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1797976721096,"scans":20,"statuses":{"node_unavailable":5,"not_matched":10,"MatchTimeout":5},"gr…

## 4. 异常与失败
- [12-22 20:43:24] 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := false，与首页「暂停防护」按钮语义一致）
- [12-22 20:45:25] 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := true，与首页「暂停防护」按钮语义一致）
- [12-22 20:45:29] 🔁 点击后广告疑似仍在（com.baidu.netdisk · 开屏广告-全局 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E1-7uf2y ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-22 20:46:48] 🔁 点击后广告疑似仍在（com.baidu.netdisk · 开屏广告-全局 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E1-7w44r ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-22 21:53:39] 🔁 点击后广告疑似仍在（com.baidu.netdisk · 开屏广告-全局 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E3-ahnz ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- 上次崩溃堆栈: 无

## 5. 统计摘要
- 详细窗口(120 条内): 执行动作 5 · 动作失败 0 · 匹配未命中汇总 21 · 记录共 83 条
- 失败原因链: 规则未参与评估 11 · 点击后广告疑似仍在 3 · 引擎闸门拦截 15
- 跳过结果链: 已确认广告消失 3 · 结果未确认 1（eventId 关联动作行）
- 匹配性能窗口(最近样本): 事件→动作 54/54(n=3) · 事件→首扫 836/3767(n=64) · 动作API耗时 158/158(n=3)（p50/p95, ms）
- 检出通道窗口: 命中 n=3〔event 3〕｜地板补偿派发 185 次
- 应用触发榜: 百度网盘(com.baidu.netdisk) 5 次（动作执行口径，非确认跳过）

## 6. 日志说明
- 采集范围: 详细引擎日志表(上限 1200 条,本次取最近 120 条) + 触发记录表(上限 500 条,本次取 30 条) + 崩溃存档(≤20 份,非删除式读取)
- 统计口径: 「进程本次启动」计数为本次进程生命周期累计;「窗口」指本次上传所取日志条数范围;能耗口径与 7.15.14 一致(系数估算,非实测)
- 失败诊断链: 规则未参与评估(停用/不兼容/版本门槛/页面不适用) · 规则未命中(含首个未命中样本) · 动作失败(细分节点不可见/拒绝点击/手势缺失) · 点击后广告疑似仍在(代理信号) · 引擎闸门拦截
- 跳过结果状态机(v8.1.1): 动作成功后 8s 观察窗内——同规则不再命中或页面切换 → splash_dismissed；无后续证据 → result_unknown；同规则再次命中 → action_no_effect 链。同一 eventId 贯穿动作行与结果行
- 性能口径: p50/p95 为最近 64 个样本的分布，事件→动作为「事件到达→动作完成」粗口径（含排队），扫描→命中为单轮扫描内首个命中耗时
- 口径说明(v8.1.8): 「执行动作/触发/累计触发」= 动作执行成功，不等于广告确认消失；只有「已确认广告消失」才是确认口径（动作行与结果行经 eventId 关联）
- 脱敏说明: 手机号/身份证/邮箱/IPv4 在提交前后双层脱敏;屏幕内容不会上传;订阅与规则数据仅含包名/类名/选择器文本
