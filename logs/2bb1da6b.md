<!-- skip-ad-record:{"schema":2,"type":"engine-log","device":"2bb1da6b","model":"HUAWEI CLS-AL00","android":"12","sdk":31,"ver":"2.1.48","code":98000,"ch":"72小时自动","at":"2026-12-22T08:15:05Z"} -->

## 0. 批次历史（本设备上传事务日志，最近 1 次）
| 时间 | 版本 | 动作 | 确认消失 | 未命中 | 失败 |
|---|---|---|---|---|---|
| 2026-12-22 16:15 | v2.1.48 | 4 | 4 | 29 | 0 |

## 1. 基本环境
- 应用: 开屏卫士 v2.1.48 (98000) · 通道 gkd
- 设备: HUAWEI CLS-AL00 (HWCLS), Android 12 (SDK 31)
- 上传设备号: 2bb1da6b（安装内稳定随机标识，用于日志归并关联，非硬件标识）
- 引擎状态: 无障碍服务运行中
- 上传时前台应用: 
- 进程本次启动: 无障碍事件 3621 · 规则扫描 798 · 拦截总数(累计) 4
- 上传通道: 72小时自动
- 能耗估算: 1370 µWh（事件 3621×0.22 + 扫描 798×0.72，系数估算非实测）

## 2. 最新触发记录（最多 30 条）
- [12-22 15:39:09] ⚡ 执行动作（葫芦侠3楼 · 开屏广告-全局 · 规则）：clickCenter · 成功 · 检出:/root/fresh/22ms {"kind":"action_performed","message":"⚡ 执行动作（葫芦侠3楼 · 开屏广告-全局 · 规则）：clickCenter · 成功 · 检出:/root/fresh/22ms","actionType":"clickCenter","result":true,"durationMs"… · ✅已确认广告消失
- [12-22 15:36:51] ⚡ 执行动作（葫芦侠3楼 · 开屏广告-全局 · 规则）：clickCenter · 成功 · 检出:/root/fresh/36ms {"kind":"action_performed","message":"⚡ 执行动作（葫芦侠3楼 · 开屏广告-全局 · 规则）：clickCenter · 成功 · 检出:/root/fresh/36ms","actionType":"clickCenter","result":true,"durationMs"… · ✅已确认广告消失
- [12-22 15:29:11] ⚡ 执行动作（全球购骑士特权 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/forced/fresh/318ms {"kind":"action_performed","message":"⚡ 执行动作（全球购骑士特权 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/forced/fresh/318ms","actionType":"clickNode","result":true,"durationMs… · 🔁点击后广告疑似仍在
- [12-22 15:24:44] ⚡ 执行动作（葫芦侠3楼 · 开屏广告-全局 · 规则）：clickCenter · 成功 · 检出:/root/fresh/95ms {"kind":"action_performed","message":"⚡ 执行动作（葫芦侠3楼 · 开屏广告-全局 · 规则）：clickCenter · 成功 · 检出:/root/fresh/95ms","actionType":"clickCenter","result":true,"durationMs"… · ✅已确认广告消失

## 3. 详细执行记录（引擎日志最近 120 条，时间正序；表内保留最近 1200 条）
- [12-22 15:16:45]⚠️ 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := false，与首页「暂停防护」按钮语义一致）
- [12-22 15:16:45]ℹ️ ⏸ 防护已暂停（暂停期间不匹配不点击）
- [12-22 15:16:45]ℹ️ 🧩 内嵌订阅已启用：id667的GKD订阅🚀（id=667 · 1014 款应用）
- [12-22 15:16:45]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-22 15:16:46]ℹ️ 📦 厂商预装应用补充规则已合入本地订阅（批次 v13）：新增 14 款：com.hihonor.cloudmusic、com.hihonor.youku.video、com.hihonor.health、cn.longniu.pages、com.chuange.youjia、com.yxl.medicinemanager、com.zhaopin.social、com.douban.frodo、c
- [12-22 15:16:46]ℹ️ 🛡️ 豆瓣开屏误触治理（#2237）：上游订阅坐标点击组已默认停用，官方安全规则（文本/控件面，无坐标）已合入本地订阅——需要坐标兜底可在订阅页按应用重开
- [12-22 15:16:46]ℹ️ 🛡️ 微信朋友圈误触治理（#2302）：上游订阅朋友圈规则组已默认停用（头像启发式坐标 + 任意页返回键 = 误触源），官方精准版已合入本地订阅（默认关：文字/结构点击 + 隐藏广告标记坐标限 3 次 + 返回键只救广告落地页）——需要朋友圈广告跳过的请在订阅页开启官方组
- [12-22 15:16:46]ℹ️ 🛡️ 拼多多 back 误触治理（#2804）：上游订阅弹窗广告规则组已默认停用（返回键动作挂在首页主框架上——点个人中心被弹回首页的误触源），官方安全版已合入本地订阅（只点结构关闭钮，绝不按返回键）——需要弹窗跳过的请在订阅页开启安全版组
- [12-22 15:16:50]ℹ️ 🔔 发现新版本 v2.1.48（顶部横幅已提示，下载见「版本」页）
- [12-22 15:16:50]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-22 15:21:17]ℹ️ ⚙️ statusService → 开
- [12-22 15:22:04]ℹ️ ⚙️ 跳过触发提示 → 关
- [12-22 15:22:05]ℹ️ ⚙️ 跳过触发提示 → 开
- [12-22 15:22:06]ℹ️ ⚙️ 跳过触发提示 → 关
- [12-22 15:22:07]ℹ️ ⚙️ 跳过触发提示 → 开
- [12-22 15:22:11]ℹ️ ⚙️ 触发提示小气泡 → 开
- [12-22 15:22:12]ℹ️ ⚙️ 触发提示小气泡 → 关
- [12-22 15:22:14]ℹ️ ⚙️ 经典提示样式 → 开
- [12-22 15:22:15]ℹ️ ⚙️ 经典提示样式 → 关
- [12-22 15:22:33]ℹ️ ⚙️ 触发提示文案 → 开屏卫士
- [12-22 15:22:40]ℹ️ ⚙️ 触发提示小气泡 → 开
- [12-22 15:22:43]ℹ️ ⚙️ 经典提示样式 → 开
- [12-22 15:22:47]ℹ️ ⚙️ 触发提示小气泡 → 关
- [12-22 15:22:47]ℹ️ ⚙️ 经典提示样式 → 关
- [12-22 15:23:52]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-22 15:23:56]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-22 15:24:30]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-22 15:24:30]ℹ️ ✅ 全局规则组审计：3 组启用、全局规则 4 条——开屏广告-全局链路健康（普通应用由全局组兜底命中）
- [12-22 15:24:31]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-22 15:24:31]ℹ️ ⏸️ 扫描未执行（matching_disabled）——引擎闸门拦截，广告不会被处理
- [12-22 15:24:35]⚠️ 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := true，与首页「暂停防护」按钮语义一致）
- [12-22 15:24:41]ℹ️ 🧭 应用暂无规则（com.huawei.intelligent）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-22 15:24:44]ℹ️ ⚡ 执行动作（葫芦侠3楼 · 开屏广告-全局 · 规则）：clickCenter · 成功 · 检出:/root/fresh/95ms {"kind":"action_performed","message":"⚡ 执行动作（葫芦侠3楼 · 开屏广告-全局 · 规则）：clickCenter · 成功 · 检出:/root/fresh/95ms","actionType":"clickCenter","result":true,"durationMs"…
- [12-22 15:25:03]ℹ️ 🧭 应用暂无规则（com.huawei.systemmanager）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-22 15:26:42]ℹ️ ⚙️ 后台隐藏 → 开
- [12-22 15:28:27]ℹ️ 🧱 规则未参与评估（com.tencent.mobileqq）：已停用组[局部广告/分段广告/功能类-设备登录授权 等21组] · 当前页面(SplashActivity)不适用规则 1 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["局部广告","分段广告","功能类-设备登录授权","功能类-自动[勾选]同意协议","功能类-自动[勾选]原图","功能类-自动点击查看原图","更新提示","更新提示-消息页面-顶部","局部广告-聊天页面广告","局部广告-可…
- [12-22 15:28:43]ℹ️ ✅ 跳过结果确认（com.huati · 开屏广告-全局 · 规则）：目标消失+页面切换 · 238957ms 内取得证据 · E1-6dizm {"eventId":"E1-6dizm","appId":"com.huati","activityId":"com.huluxia.ui.splash.FloorSplashActivity","groupName":"开屏广告-全局","ruleName":"","evidence":"目标消失+页面切换","s…
- [12-22 15:28:47]ℹ️ 🧭 应用暂无规则（com.huawei.android.hwouc）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-22 15:29:06]ℹ️ 🧱 规则未参与评估（com.black.unique）：已停用组[全屏广告-弹窗广告] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告-弹窗广告"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-22 15:29:11]ℹ️ ⚡ 执行动作（全球购骑士特权 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/forced/fresh/318ms {"kind":"action_performed","message":"⚡ 执行动作（全球购骑士特权 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/forced/fresh/318ms","actionType":"clickNode","result":true,"durationMs…
- [12-22 15:29:11]⚠️ 🔁 点击后广告疑似仍在（com.black.unique · 开屏广告-全局 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E2-6j8wm ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-22 15:32:38]ℹ️ ⚙️ 触发提示文案 → 开屏卫士
- [12-22 15:33:01]ℹ️ 🧭 应用暂无规则（com.huawei.smartshot）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-22 15:33:40]ℹ️ 🧱 规则未参与评估（com.larus.nova）：已停用组[功能类-自动创建新对话/全屏广告] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动创建新对话","全屏广告"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-22 15:33:41]ℹ️ ✅ 跳过结果确认（com.black.unique · 开屏广告-全局 · 规则）：目标消失(同页规则不再命中) · 270166ms 内取得证据 · E2-6j8wm {"eventId":"E2-6j8wm","appId":"com.black.unique","activityId":"com.black.unique.feature.home.HomeActivity","groupName":"开屏广告-全局","ruleName":"","evidence":"目标消失(…
- [12-22 15:33:49]ℹ️ ❓ 规则未命中（com.larus.nova）：71 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×71 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.larus.home.impl.MainActivity","windowStartMs":1797924821292,"scans":71,"statuses":{"not_matched":71},"groups":["订阅667·开屏广告-全局","订阅667·更新提示-全局…
- [12-22 15:33:52]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.larus.nova）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 15:34:20]ℹ️ ❓ 规则未命中（com.larus.nova）：40 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×23 · node_unavailable×5 · MatchTimeout×12 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.larus.camera.impl.ui.activity.CameraResultActivity","windowStartMs":1797924829293,"scans":40,"statuses":{"not_matched":23,"node_unavailable":…
- [12-22 15:34:27]ℹ️ 🧱 规则未参与评估（com.tencent.mm）：已停用组[分段广告-朋友圈广告/功能类-微信设备快捷登录/功能类-自动授权登录 等45组] · 当前页面(LauncherUI)不适用规则 17 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-朋友圈广告","功能类-微信设备快捷登录","功能类-自动授权登录","功能类-微信读书网页版扫码登录自动授权","功能类-自动领取红包","功能类-自动[关闭]已抢完的红包","功能类-自动[选中]发送原图","功能类-…
- [12-22 15:34:45]ℹ️ 🧭 应用暂无规则（com.huawei.intelligent）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-22 15:34:48]ℹ️ ❓ 规则未命中（com.larus.nova）：137 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×130 · query_child_unavailable×2 · node_unavailable×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.larus.home.impl.MainActivity","windowStartMs":1797924860150,"scans":137,"statuses":{"not_matched":130,"query_child_unavailable":2,"node_unava…
- [12-22 15:34:59]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.larus.nova）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 15:36:22]ℹ️ ⚙️ 触发提示文案 → 烦恼退散，快乐加载完毕✨
​今日份好运，正在向你跑来
​别卷啦，先开心再说
​生活很苦，记得给自己加糖
​摸鱼片刻，快乐超标
​万事可期，今天也要元气满满
​拒绝内耗，做快乐小神仙
​日子普通，但我要闪闪发光
​好运正在派送，请保持好心情
​少点纠结，多点吃喝玩乐
- [12-22 15:36:22]ℹ️ ⚙️ 触发提示小气泡 → 开
- [12-22 15:36:49]ℹ️ ❓ 规则未命中（com.huati）：25 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×25 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.huluxia.ui.home.HomeActivity","windowStartMs":1797924536102,"scans":25,"statuses":{"not_matched":25},"groups":["订阅667·开屏广告-全局","订阅667·更新提示-全局…
- [12-22 15:36:51]ℹ️ ⚡ 执行动作（葫芦侠3楼 · 开屏广告-全局 · 规则）：clickCenter · 成功 · 检出:/root/fresh/36ms {"kind":"action_performed","message":"⚡ 执行动作（葫芦侠3楼 · 开屏广告-全局 · 规则）：clickCenter · 成功 · 检出:/root/fresh/36ms","actionType":"clickCenter","result":true,"durationMs"…
- [12-22 15:36:57]ℹ️ ❓ 规则未命中（com.larus.nova）：30 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · node_unavailable×5 · not_matched×20 · MatchTimeout×5 ——上传日志可帮我们补规则 {"activityId":"com.larus.home.impl.MainActivity","windowStartMs":1797924896553,"scans":30,"statuses":{"node_unavailable":5,"not_matched":20,"MatchTimeout":5},"g…
- [12-22 15:36:59]ℹ️ ✅ 跳过结果确认（com.huati · 开屏广告-全局 · 规则）：目标消失+页面切换 · 8299ms 内取得证据 · E3-6t415 {"eventId":"E3-6t415","appId":"com.huati","activityId":"com.huluxia.ui.splash.FloorSplashActivity","groupName":"开屏广告-全局","ruleName":"","evidence":"目标消失+页面切换","s…
- [12-22 15:37:06]ℹ️ ❓ 规则未命中（com.larus.nova）：150 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×136 · node_unavailable×14 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.larus.home.impl.MainActivity","windowStartMs":1797925017891,"scans":150,"statuses":{"not_matched":136,"node_unavailable":14},"groups":["订阅667…
- [12-22 15:37:09]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.larus.nova）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 15:38:54]ℹ️ ⚙️ 触发提示文案 → 快乐打卡成功🥳
​今日份可爱已上线😆
​烦恼统统走开🚀
​好运正在朝你飞奔💫
​偷偷攒一口好心情🍬
​小小世界，快乐最大🌈
​接住这份小惊喜✨
​元气满满，快乐加倍🥰
​生活可爱，万事可期🌷
​带上笑容出发啦😜
- [12-22 15:39:09]ℹ️ ⚡ 执行动作（葫芦侠3楼 · 开屏广告-全局 · 规则）：clickCenter · 成功 · 检出:/root/fresh/22ms {"kind":"action_performed","message":"⚡ 执行动作（葫芦侠3楼 · 开屏广告-全局 · 规则）：clickCenter · 成功 · 检出:/root/fresh/22ms","actionType":"clickCenter","result":true,"durationMs"…
- [12-22 15:39:17]ℹ️ 🧱 规则未参与评估（com.ss.android.ugc.aweme）：已停用组[局部广告/更新提示-关闭更新弹窗/功能类-自动[查看原图] 等30组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["局部广告","更新提示-关闭更新弹窗","功能类-自动[查看原图]","权限提示-通知权限","功能类-自动勾选原图","其他-休息提醒","全屏广告-小组件弹窗","全屏广告","权限提示-录音权限","权限提示-通讯录权限","…
- [12-22 15:39:17]ℹ️ ✅ 跳过结果确认（com.huati · 开屏广告-全局 · 规则）：目标消失+页面切换 · 8774ms 内取得证据 · E4-6w2bj {"eventId":"E4-6w2bj","appId":"com.huati","activityId":"com.huluxia.ui.splash.FloorSplashActivity","groupName":"开屏广告-全局","ruleName":"","evidence":"目标消失+页面切换","s…
- [12-22 15:39:25]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme）：73 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×73 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.main.MainActivity","windowStartMs":1797925157893,"scans":73,"statuses":{"not_matched":73},"groups":["订阅667·开屏广告"],"sampl…
- [12-22 15:39:28]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 15:40:28]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 15:41:28]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 15:42:31]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 15:43:23]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme）：3 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×3 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.main.MainActivity","windowStartMs":1797925165942,"scans":3,"statuses":{"not_matched":3},"groups":["订阅667·开屏广告"],"sampleR…
- [12-22 15:43:31]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme）：43 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×43 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.main.MainActivity","windowStartMs":1797925403102,"scans":43,"statuses":{"not_matched":43},"groups":["订阅667·开屏广告"],"sampl…
- [12-22 15:43:35]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 15:44:05]ℹ️ ❓ 规则未命中（com.huawei.wear.guard）：91 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×87 · MatchTimeout×4 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.huawei.ui.home.HomeActivity","windowStartMs":1797925437519,"scans":91,"statuses":{"not_matched":87,"MatchTimeout":4},"groups":["订阅667·开屏广告-全局…
- [12-22 15:44:08]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.huawei.wear.guard）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 15:44:17]ℹ️ ❓ 规则未命中（com.huawei.wear.guard）：5 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · MatchTimeout×5 ——上传日志可帮我们补规则 {"activityId":"com.huawei.ui.home.HomeActivity","windowStartMs":1797925445762,"scans":5,"statuses":{"MatchTimeout":5},"groups":["订阅667·开屏广告-全局","订阅667·更新提示-全局",…
- [12-22 15:44:25]ℹ️ ❓ 规则未命中（com.huawei.wear.guard）：143 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×133 · node_unavailable×10 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.huawei.ui.home.HomeActivity","windowStartMs":1797925457838,"scans":143,"statuses":{"not_matched":133,"node_unavailable":10},"groups":["订阅667·…
- [12-22 15:44:44]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-22 15:44:44]ℹ️ 🧭 应用暂无规则（com.huawei.aod）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-22 15:44:46]ℹ️ ❓ 规则未命中（com.huawei.wear.guard）：30 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×25 · MatchTimeout×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.huawei.ui.home.HomeActivity","windowStartMs":1797925465939,"scans":30,"statuses":{"not_matched":25,"MatchTimeout":5},"groups":["订阅667·开屏广告-全局…
- [12-22 15:50:41]ℹ️ ❓ 规则未命中（com.huawei.wear.guard）：76 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · node_unavailable×5 · not_matched×70 · query_child_unavailable×1 ——上传日志可帮我们补规则 {"activityId":"com.huawei.ui.home.HomeActivity","windowStartMs":1797925486728,"scans":76,"statuses":{"node_unavailable":5,"not_matched":70,"query_child_unavaila…
- [12-22 15:50:49]ℹ️ ❓ 规则未命中（com.huawei.wear.guard）：71 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · node_unavailable×5 · not_matched×66 ——上传日志可帮我们补规则 {"activityId":"com.huawei.ui.home.HomeActivity","windowStartMs":1797925841499,"scans":71,"statuses":{"node_unavailable":5,"not_matched":66},"groups":["订阅667·开屏广…
- [12-22 15:50:52]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.huawei.wear.guard）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 15:51:06]ℹ️ ❓ 规则未命中（com.huawei.wear.guard）：25 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×16 · MatchTimeout×9 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.huawei.ui.home.HomeActivity","windowStartMs":1797925849629,"scans":25,"statuses":{"not_matched":16,"MatchTimeout":9},"groups":["订阅667·开屏广告-全局…
- [12-22 15:51:15]ℹ️ ❓ 规则未命中（com.huawei.wear.guard）：142 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×136 · node_unavailable×6 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.huawei.ui.home.HomeActivity","windowStartMs":1797925866654,"scans":142,"statuses":{"not_matched":136,"node_unavailable":6},"groups":["订阅667·开…
- [12-22 15:51:35]ℹ️ ❓ 规则未命中（com.huawei.wear.guard）：25 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×20 · MatchTimeout×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.huawei.ui.home.HomeActivity","windowStartMs":1797925875262,"scans":25,"statuses":{"not_matched":20,"MatchTimeout":5},"groups":["订阅667·开屏广告-全局…
- [12-22 15:51:53]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.huawei.wear.guard）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 15:52:54]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.huawei.wear.guard）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 15:53:08]ℹ️ ❓ 规则未命中（com.huawei.wear.guard）：16 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×7 · MatchTimeout×9 · 样本[规则2] ——上传日志可帮我们补规则 {"activityId":"com.huawei.ui.home.HomeActivity","windowStartMs":1797925903855,"scans":16,"statuses":{"not_matched":7,"MatchTimeout":9},"groups":["订阅667·开屏广告-全局"…
- [12-22 15:53:16]ℹ️ ❓ 规则未命中（com.huawei.wear.guard）：164 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×160 · node_unavailable×4 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.huawei.ui.home.HomeActivity","windowStartMs":1797925988299,"scans":164,"statuses":{"not_matched":160,"node_unavailable":4},"groups":["订阅667·开…
- [12-22 15:53:35]ℹ️ ❓ 规则未命中（com.huawei.wear.guard）：20 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×11 · MatchTimeout×9 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.huawei.ui.home.HomeActivity","windowStartMs":1797925996535,"scans":20,"statuses":{"not_matched":11,"MatchTimeout":9},"groups":["订阅667·开屏广告-全局…
- [12-22 15:53:43]ℹ️ ❓ 规则未命中（com.huawei.wear.guard）：130 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×101 · node_unavailable×29 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.huawei.ui.home.HomeActivity","windowStartMs":1797926015339,"scans":130,"statuses":{"not_matched":101,"node_unavailable":29},"groups":["订阅667·…
- [12-22 15:53:55]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.huawei.wear.guard）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 15:53:59]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-22 15:56:44]ℹ️ 🧭 应用暂无规则（com.huawei.aod）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-22 16:04:22]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-22 16:04:23]ℹ️ ❓ 规则未命中（com.huawei.wear.guard）：116 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · node_unavailable×5 · not_matched×111 ——上传日志可帮我们补规则 {"activityId":"com.huawei.ui.home.HomeActivity","windowStartMs":1797926200214,"scans":116,"statuses":{"node_unavailable":5,"not_matched":111},"groups":["订阅667·开…
- [12-22 16:11:09]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-22 16:11:10]ℹ️ ❓ 规则未命中（com.huawei.wear.guard）：95 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · node_unavailable×5 · not_matched×90 ——上传日志可帮我们补规则 {"activityId":"com.huawei.ui.home.HomeActivity","windowStartMs":1797926663367,"scans":95,"statuses":{"node_unavailable":5,"not_matched":90},"groups":["订阅667·开屏广…
- [12-22 16:11:15]ℹ️ 🧭 应用暂无规则（com.huawei.aod）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-22 16:11:18]ℹ️ ❓ 规则未命中（com.huawei.wear.guard）：98 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · node_unavailable×15 · not_matched×83 ——上传日志可帮我们补规则 {"activityId":"com.huawei.ui.home.HomeActivity","windowStartMs":1797927070298,"scans":98,"statuses":{"node_unavailable":15,"not_matched":83},"groups":["订阅667·开屏…
- [12-22 16:15:01]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-22 16:15:02]ℹ️ 🧱 规则未参与评估（android）：已停用组[功能类-app无响应-关闭/功能类-VIVO-继续使用VPN] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-app无响应-关闭","功能类-VIVO-继续使用VPN"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-22 16:15:05]ℹ️ ❓ 规则未命中（com.tencent.mobileqq）：10 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×9 · node_unavailable×1 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.tencent.mobileqq.activity.SplashActivity","windowStartMs":1797924523216,"scans":10,"statuses":{"not_matched":9,"node_unavailable":1},"groups"…
- [12-22 16:15:05]ℹ️ ❓ 规则未命中（com.larus.nova）：35 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · node_unavailable×5 · not_matched×25 · MatchTimeout×5 ——上传日志可帮我们补规则 {"activityId":"com.larus.home.impl.MainActivity","windowStartMs":1797925026229,"scans":35,"statuses":{"node_unavailable":5,"not_matched":25,"MatchTimeout":5},"g…
- [12-22 16:15:05]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme）：3 轮评估未命中（节流汇总：1 窗口同款 · 自 1797925411851） · 组[订阅667·开屏广告] · not_matched×3 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.main.MainActivity","windowStartMs":1797925411851,"scans":3,"statuses":{"not_matched":3},"groups":["订阅667·开屏广告"],"sampleR…
- [12-22 16:15:05]ℹ️ ❓ 规则未命中（com.huawei.wear.guard）：155 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×155 · 样本[规则1] ——上传日志可帮我们补规则 {"activityId":"com.huawei.ui.home.HomeActivity","windowStartMs":1797927078302,"scans":155,"statuses":{"not_matched":155},"groups":["订阅667·开屏广告-全局","订阅667·更新提示-全…

## 4. 异常与失败
- [12-22 15:16:45] 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := false，与首页「暂停防护」按钮语义一致）
- [12-22 15:24:35] 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := true，与首页「暂停防护」按钮语义一致）
- [12-22 15:29:11] 🔁 点击后广告疑似仍在（com.black.unique · 开屏广告-全局 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E2-6j8wm ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- 上次崩溃堆栈: 无

## 5. 统计摘要
- 详细窗口(120 条内): 执行动作 4 · 动作失败 0 · 匹配未命中汇总 29 · 记录共 106 条
- 失败原因链: 规则未参与评估 10 · 点击后广告疑似仍在 1 · 引擎闸门拦截 18
- 跳过结果链: 已确认广告消失 4 · 结果未确认 0（eventId 关联动作行）
- 匹配性能窗口(最近样本): 事件→动作 36/95(n=4) · 事件→首扫 15/100(n=64) · 动作API耗时 153/154(n=4)（p50/p95, ms）
- 检出通道窗口: 命中 n=4〔root 3 · forced 1〕｜地板补偿派发 504 次
- 应用触发榜: 葫芦侠3楼(com.huati) 3 次（动作执行口径，非确认跳过）
- 应用触发榜: 全球购骑士特权(com.black.unique) 1 次（动作执行口径，非确认跳过）

## 6. 日志说明
- 采集范围: 详细引擎日志表(上限 1200 条,本次取最近 120 条) + 触发记录表(上限 500 条,本次取 30 条) + 崩溃存档(≤20 份,非删除式读取)
- 统计口径: 「进程本次启动」计数为本次进程生命周期累计;「窗口」指本次上传所取日志条数范围;能耗口径与 7.15.14 一致(系数估算,非实测)
- 失败诊断链: 规则未参与评估(停用/不兼容/版本门槛/页面不适用) · 规则未命中(含首个未命中样本) · 动作失败(细分节点不可见/拒绝点击/手势缺失) · 点击后广告疑似仍在(代理信号) · 引擎闸门拦截
- 跳过结果状态机(v8.1.1): 动作成功后 8s 观察窗内——同规则不再命中或页面切换 → splash_dismissed；无后续证据 → result_unknown；同规则再次命中 → action_no_effect 链。同一 eventId 贯穿动作行与结果行
- 性能口径: p50/p95 为最近 64 个样本的分布，事件→动作为「事件到达→动作完成」粗口径（含排队），扫描→命中为单轮扫描内首个命中耗时
- 口径说明(v8.1.8): 「执行动作/触发/累计触发」= 动作执行成功，不等于广告确认消失；只有「已确认广告消失」才是确认口径（动作行与结果行经 eventId 关联）
- 脱敏说明: 手机号/身份证/邮箱/IPv4 在提交前后双层脱敏;屏幕内容不会上传;订阅与规则数据仅含包名/类名/选择器文本
