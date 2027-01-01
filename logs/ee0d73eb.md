<!-- skip-ad-record:{"schema":2,"type":"engine-log","device":"ee0d73eb","model":"HONOR TNY-AL00","android":"10","sdk":29,"ver":"2.1.49","code":98100,"ch":"72小时自动","at":"2027-01-01T11:36:35Z"} -->

## 0. 批次历史（本设备上传事务日志，最近 1 次）
| 时间 | 版本 | 动作 | 确认消失 | 未命中 | 失败 |
|---|---|---|---|---|---|
| 2027-01-01 19:36 | v2.1.49 | 1 | 1 | 10 | 0 |

## 1. 基本环境
- 应用: 开屏卫士 v2.1.49 (98100) · 通道 gkd
- 设备: HONOR TNY-AL00 (HWTNY), Android 10 (SDK 29)
- 上传设备号: ee0d73eb（安装内稳定随机标识，用于日志归并关联，非硬件标识）
- 引擎状态: 无障碍服务运行中
- 上传时前台应用: com.geekwon.moyuplayer
- 进程本次启动: 无障碍事件 1039 · 规则扫描 343 · 拦截总数(累计) 1
- 上传通道: 72小时自动
- 能耗估算: 474 µWh（事件 1039×0.22 + 扫描 343×0.72，系数估算非实测）

## 2. 最新触发记录（最多 30 条）
- [01-01 19:14:20] ⚡ 执行动作（墨鱼游戏助手 · 开屏广告-全局 · 规则）：clickCenter · 成功 · 检出:/event/fresh/236ms {"kind":"action_performed","message":"⚡ 执行动作（墨鱼游戏助手 · 开屏广告-全局 · 规则）：clickCenter · 成功 · 检出:/event/fresh/236ms","actionType":"clickCenter","result":true,"duration… · ✅已确认广告消失

## 3. 详细执行记录（引擎日志最近 120 条，时间正序；表内保留最近 1200 条）
- [01-01 19:06:06]⚠️ 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := false，与首页「暂停防护」按钮语义一致）
- [01-01 19:06:06]ℹ️ 🧩 内嵌订阅已启用：id667的GKD订阅🚀（id=667 · 1014 款应用）
- [01-01 19:06:06]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [01-01 19:06:06]ℹ️ 📦 厂商预装应用补充规则已合入本地订阅（批次 v13）：新增 14 款：com.hihonor.cloudmusic、com.hihonor.youku.video、com.hihonor.health、cn.longniu.pages、com.chuange.youjia、com.yxl.medicinemanager、com.zhaopin.social、com.douban.frodo、c
- [01-01 19:06:06]ℹ️ 🛡️ 豆瓣开屏误触治理（#2237）：上游订阅坐标点击组已默认停用，官方安全规则（文本/控件面，无坐标）已合入本地订阅——需要坐标兜底可在订阅页按应用重开
- [01-01 19:06:07]ℹ️ 🛡️ 微信朋友圈误触治理（#2302）：上游订阅朋友圈规则组已默认停用（头像启发式坐标 + 任意页返回键 = 误触源），官方精准版已合入本地订阅（默认关：文字/结构点击 + 隐藏广告标记坐标限 3 次 + 返回键只救广告落地页）——需要朋友圈广告跳过的请在订阅页开启官方组
- [01-01 19:06:07]ℹ️ 🛡️ 拼多多 back 误触治理（#2804）：上游订阅弹窗广告规则组已默认停用（返回键动作挂在首页主框架上——点个人中心被弹回首页的误触源），官方安全版已合入本地订阅（只点结构关闭钮，绝不按返回键）——需要弹窗跳过的请在订阅页开启安全版组
- [01-01 19:06:11]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [01-01 19:06:35]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [01-01 19:06:38]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [01-01 19:06:48]ℹ️ 🔔 发现新版本 v2.1.77（顶部横幅已提示，下载见「版本」页）
- [01-01 19:07:07]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [01-01 19:07:07]ℹ️ ✅ 全局规则组审计：3 组启用、全局规则 4 条——开屏广告-全局链路健康（普通应用由全局组兜底命中）
- [01-01 19:07:08]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [01-01 19:07:08]ℹ️ ⏸️ 扫描未执行（matching_disabled）——引擎闸门拦截，广告不会被处理
- [01-01 19:07:10]⚠️ 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := true，与首页「暂停防护」按钮语义一致）
- [01-01 19:07:30]ℹ️ ⚙️ 后台隐藏 → 开
- [01-01 19:07:32]ℹ️ ⚙️ 后台隐藏 → 关
- [01-01 19:07:46]ℹ️ 🧭 应用暂无规则（com.huawei.intelligent）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [01-01 19:07:59]ℹ️ ❓ 规则未命中（roro.stellar.manager）：135 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×110 · node_unavailable×25 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"roro.stellar.manager.MainActivity","windowStartMs":1798801671120,"scans":135,"statuses":{"not_matched":110,"node_unavailable":25},"groups":["订阅66…
- [01-01 19:08:07]ℹ️ ❓ 规则未命中（roro.stellar.manager）：45 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×40 · node_unavailable×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"roro.stellar.manager.MainActivity","windowStartMs":1798801679168,"scans":45,"statuses":{"not_matched":40,"node_unavailable":5},"groups":["订阅667·开…
- [01-01 19:08:55]ℹ️ 🧭 应用暂无规则（com.huawei.systemmanager）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [01-01 19:09:14]ℹ️ 🧭 应用暂无规则（com.huawei.HwMultiScreenShot）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [01-01 19:13:27]⚠️ ⚠️ 无障碍服务已断开（切换自动化模式）
- [01-01 19:13:27]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakServicePrivileged）· 引擎开始监听 
- [01-01 19:14:20]ℹ️ ⚡ 执行动作（墨鱼游戏助手 · 开屏广告-全局 · 规则）：clickCenter · 成功 · 检出:/event/fresh/236ms {"kind":"action_performed","message":"⚡ 执行动作（墨鱼游戏助手 · 开屏广告-全局 · 规则）：clickCenter · 成功 · 检出:/event/fresh/236ms","actionType":"clickCenter","result":true,"duration…
- [01-01 19:14:39]⚠️ ⚠️ 无障碍服务已断开（切换自动化模式）
- [01-01 19:14:39]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [01-01 19:14:39]ℹ️ ✅ 跳过结果确认（com.geekwon.moyuplayer · 开屏广告-全局 · 规则）：目标消失+页面切换 · 19047ms 内取得证据 · E1-9kftv {"eventId":"E1-9kftv","appId":"com.geekwon.moyuplayer","activityId":"com.padtool.geekgamer.activity.StartActivity","groupName":"开屏广告-全局","ruleName":"","evidence…
- [01-01 19:14:41]⚠️ ⚠️ 无障碍服务已断开（切换自动化模式）
- [01-01 19:14:41]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakServicePrivileged）· 引擎开始监听 
- [01-01 19:14:47]ℹ️ ❓ 规则未命中（com.geekwon.moyuplayer）：148 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×138 · node_unavailable×10 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.padtool.geekgamer.xnew.MainActivity","windowStartMs":1798802079888,"scans":148,"statuses":{"not_matched":138,"node_unavailable":10},"groups":…
- [01-01 19:14:52]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.geekwon.moyuplayer）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [01-01 19:15:37]ℹ️ ❓ 规则未命中（com.geekwon.moyuplayer）：35 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · node_unavailable×10 · not_matched×20 · MatchTimeout×5 ——上传日志可帮我们补规则 {"activityId":"com.padtool.geekgamer.activity.ActivatorGuildActivity","windowStartMs":1798802087922,"scans":35,"statuses":{"node_unavailable":10,"not_matched":2…
- [01-01 19:15:45]ℹ️ ❓ 规则未命中（com.geekwon.moyuplayer）：135 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×100 · node_unavailable×35 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.padtool.geekgamer.activity.ActivatorGuildActivity","windowStartMs":1798802137014,"scans":135,"statuses":{"not_matched":100,"node_unavailable"…
- [01-01 19:16:00]ℹ️ ❓ 规则未命中（com.geekwon.moyuplayer）：25 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×15 · node_unavailable×5 · MatchTimeout×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.padtool.geekgamer.activity.ActivatorGuildActivity","windowStartMs":1798802145484,"scans":25,"statuses":{"not_matched":15,"node_unavailable":5…
- [01-01 19:16:08]ℹ️ ❓ 规则未命中（com.geekwon.moyuplayer）：135 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×100 · node_unavailable×35 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.padtool.geekgamer.activity.ActivatorGuildActivity","windowStartMs":1798802160130,"scans":135,"statuses":{"not_matched":100,"node_unavailable"…
- [01-01 19:18:44]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [01-01 19:18:46]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [01-01 19:19:04]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.geekwon.moyuplayer）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [01-01 19:20:05]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.geekwon.moyuplayer）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [01-01 19:20:11]ℹ️ 🧭 应用暂无规则（com.huawei.intelligent）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [01-01 19:20:12]ℹ️ ❓ 规则未命中（com.geekwon.moyuplayer）：142 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · node_unavailable×25 · not_matched×112 · MatchTimeout×5 ——上传日志可帮我们补规则 {"activityId":"com.padtool.geekgamer.activity.ActivatorGuildActivity","windowStartMs":1798802385642,"scans":142,"statuses":{"node_unavailable":25,"not_matched":…
- [01-01 19:20:19]ℹ️ ⏸ 防护已暂停（暂停期间不匹配不点击）
- [01-01 19:20:19]ℹ️ ⏸️ 扫描未执行（matching_disabled）——引擎闸门拦截，广告不会被处理
- [01-01 19:21:21]ℹ️ ⏸️ 扫描未执行（matching_disabled）——引擎闸门拦截，广告不会被处理
- [01-01 19:22:28]ℹ️ ⏸️ 扫描未执行（matching_disabled）——引擎闸门拦截，广告不会被处理
- [01-01 19:23:48]ℹ️ ⏸️ 扫描未执行（matching_disabled）——引擎闸门拦截，广告不会被处理
- [01-01 19:25:00]ℹ️ ⏸️ 扫描未执行（matching_disabled）——引擎闸门拦截，广告不会被处理
- [01-01 19:26:00]ℹ️ ⏸️ 扫描未执行（matching_disabled）——引擎闸门拦截，广告不会被处理
- [01-01 19:27:00]ℹ️ ⏸️ 扫描未执行（matching_disabled）——引擎闸门拦截，广告不会被处理
- [01-01 19:28:45]ℹ️ ⏸️ 扫描未执行（matching_disabled）——引擎闸门拦截，广告不会被处理
- [01-01 19:29:40]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [01-01 19:29:42]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [01-01 19:30:00]ℹ️ ⏸️ 扫描未执行（matching_disabled）——引擎闸门拦截，广告不会被处理
- [01-01 19:31:00]ℹ️ ⏸️ 扫描未执行（matching_disabled）——引擎闸门拦截，广告不会被处理
- [01-01 19:32:03]ℹ️ ⏸️ 扫描未执行（matching_disabled）——引擎闸门拦截，广告不会被处理
- [01-01 19:33:20]ℹ️ ⏸️ 扫描未执行（matching_disabled）——引擎闸门拦截，广告不会被处理
- [01-01 19:34:25]ℹ️ ⏸️ 扫描未执行（matching_disabled）——引擎闸门拦截，广告不会被处理
- [01-01 19:35:25]ℹ️ ⏸️ 扫描未执行（matching_disabled）——引擎闸门拦截，广告不会被处理
- [01-01 19:36:25]ℹ️ ⏸️ 扫描未执行（matching_disabled）——引擎闸门拦截，广告不会被处理
- [01-01 19:36:35]ℹ️ ❓ 规则未命中（roro.stellar.manager）：45 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×40 · node_unavailable×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"roro.stellar.manager.authorization.RequestPermissionActivity","windowStartMs":1798801687226,"scans":45,"statuses":{"not_matched":40,"node_unavail…
- [01-01 19:36:35]ℹ️ ❓ 规则未命中（com.geekwon.moyuplayer）：61 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×61 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.padtool.geekgamer.xnew.MainActivity","windowStartMs":1798802412878,"scans":61,"statuses":{"not_matched":61},"groups":["订阅667·开屏广告-全局","订阅667·…

## 4. 异常与失败
- [01-01 19:06:06] 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := false，与首页「暂停防护」按钮语义一致）
- [01-01 19:07:10] 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := true，与首页「暂停防护」按钮语义一致）
- [01-01 19:13:27] ⚠️ 无障碍服务已断开（切换自动化模式）
- [01-01 19:14:39] ⚠️ 无障碍服务已断开（切换自动化模式）
- [01-01 19:14:41] ⚠️ 无障碍服务已断开（切换自动化模式）
- 上次崩溃堆栈: 无

## 5. 统计摘要
- 详细窗口(120 条内): 执行动作 1 · 动作失败 0 · 匹配未命中汇总 10 · 记录共 63 条
- 失败原因链: 规则未参与评估 7 · 点击后广告疑似仍在 0 · 引擎闸门拦截 19
- 跳过结果链: 已确认广告消失 1 · 结果未确认 0（eventId 关联动作行）
- 匹配性能窗口(最近样本): 事件→动作 236/236(n=1) · 事件→首扫 367/5471(n=64) · 动作API耗时 206/206(n=1)（p50/p95, ms）
- 检出通道窗口: 命中 n=1〔event 1〕｜地板补偿派发 136 次
- 应用触发榜: 墨鱼游戏助手(com.geekwon.moyuplayer) 1 次（动作执行口径，非确认跳过）

## 6. 日志说明
- 采集范围: 详细引擎日志表(上限 1200 条,本次取最近 120 条) + 触发记录表(上限 500 条,本次取 30 条) + 崩溃存档(≤20 份,非删除式读取)
- 统计口径: 「进程本次启动」计数为本次进程生命周期累计;「窗口」指本次上传所取日志条数范围;能耗口径与 7.15.14 一致(系数估算,非实测)
- 失败诊断链: 规则未参与评估(停用/不兼容/版本门槛/页面不适用) · 规则未命中(含首个未命中样本) · 动作失败(细分节点不可见/拒绝点击/手势缺失) · 点击后广告疑似仍在(代理信号) · 引擎闸门拦截
- 跳过结果状态机(v8.1.1): 动作成功后 8s 观察窗内——同规则不再命中或页面切换 → splash_dismissed；无后续证据 → result_unknown；同规则再次命中 → action_no_effect 链。同一 eventId 贯穿动作行与结果行
- 性能口径: p50/p95 为最近 64 个样本的分布，事件→动作为「事件到达→动作完成」粗口径（含排队），扫描→命中为单轮扫描内首个命中耗时
- 口径说明(v8.1.8): 「执行动作/触发/累计触发」= 动作执行成功，不等于广告确认消失；只有「已确认广告消失」才是确认口径（动作行与结果行经 eventId 关联）
- 脱敏说明: 手机号/身份证/邮箱/IPv4 在提交前后双层脱敏;屏幕内容不会上传;订阅与规则数据仅含包名/类名/选择器文本
