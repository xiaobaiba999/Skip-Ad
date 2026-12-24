<!-- skip-ad-record:{"schema":2,"type":"engine-log","device":"effba6fd","model":"HUAWEI JKM-AL00b","android":"9","sdk":28,"ver":"2.1.49","code":98100,"ch":"72小时自动","at":"2026-12-24T21:06:03Z"} -->

## 0. 批次历史（本设备上传事务日志，最近 1 次）
| 时间 | 版本 | 动作 | 确认消失 | 未命中 | 失败 |
|---|---|---|---|---|---|
| 2026-12-25 05:06 | v2.1.49 | 4 | 0 | 16 | 0 |

## 1. 基本环境
- 应用: 开屏卫士 v2.1.49 (98100) · 通道 gkd
- 设备: HUAWEI JKM-AL00b (HWJKM-HM), Android 9 (SDK 28)
- 上传设备号: effba6fd（安装内稳定随机标识，用于日志归并关联，非硬件标识）
- 引擎状态: 无障碍服务运行中
- 上传时前台应用: com.huawei.android.launcher
- 进程本次启动: 无障碍事件 725 · 规则扫描 0 · 拦截总数(累计) 6
- 上传通道: 72小时自动
- 能耗估算: 159 µWh（事件 725×0.22 + 扫描 0×0.72，系数估算非实测）

## 2. 最新触发记录（最多 30 条）
- [12-25 04:21:25] ⚡ 执行动作（掌上道聚城 · 开屏广告 · 规则）：clickCenter · 成功 · 检出:/root/fresh/37ms {"kind":"action_performed","message":"⚡ 执行动作（掌上道聚城 · 开屏广告 · 规则）：clickCenter · 成功 · 检出:/root/fresh/37ms","actionType":"clickCenter","result":true,"durationMs":22… · 🔁点击后广告疑似仍在
- [12-25 04:19:41] ⚡ 执行动作（心悦俱乐部 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/root/fresh/96ms {"kind":"action_performed","message":"⚡ 执行动作（心悦俱乐部 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/root/fresh/96ms","actionType":"clickNode","result":true,"durationMs":33,… · ❔结果未确认
- [12-25 00:42:53] ⚡ 执行动作（极光浏览器 · 开屏广告-全局 · 规则）：clickCenter · 成功 · 检出:/verify/fresh/1692ms {"kind":"action_performed","message":"⚡ 执行动作（极光浏览器 · 开屏广告-全局 · 规则）：clickCenter · 成功 · 检出:/verify/fresh/1692ms","actionType":"clickCenter","result":true,"duratio… · ❔结果未确认
- [12-25 00:42:52] ⚡ 执行动作（极光浏览器 · 开屏广告-全局 · 规则）：clickCenter · 成功 · 检出:/root/fresh/260ms {"kind":"action_performed","message":"⚡ 执行动作（极光浏览器 · 开屏广告-全局 · 规则）：clickCenter · 成功 · 检出:/root/fresh/260ms","actionType":"clickCenter","result":true,"durationMs… · 🔁点击后广告疑似仍在
- [12-25 00:40:14] 极光浏览器(com.auroraether.browser) · 订阅#667 · 组[开屏广告-全局] · 规则0 · 结果未记录(旧版数据)
- [12-25 00:27:24] 心悦俱乐部(com.tencent.tgclub) · 订阅#667 · 组[开屏广告-全局] · 规则0 · 结果未记录(旧版数据)

## 3. 详细执行记录（引擎日志最近 120 条，时间正序；表内保留最近 1200 条）
- [12-25 00:42:12]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakServicePrivileged）· 引擎开始监听 
- [12-25 00:42:12]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-25 00:42:13]ℹ️ ✅ 全局规则组审计：3 组启用、全局规则 5 条——开屏广告-全局链路健康（普通应用由全局组兜底命中）
- [12-25 00:42:21]ℹ️ ❓ 规则未命中（com.auroraether.browser）：123 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×111 · node_unavailable×12 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.auroraether.browser.MainActivity","windowStartMs":1798130533930,"scans":123,"statuses":{"not_matched":111,"node_unavailable":12},"groups":["订…
- [12-25 00:42:24]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.auroraether.browser）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-25 00:42:46]ℹ️ 🧭 应用暂无规则（com.huawei.android.internal.app）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-25 00:42:50]ℹ️ ❓ 规则未命中（com.auroraether.browser）：22 轮评估未命中 · 组[订阅667·更新提示-全局 / 订阅667·青少年模式-全局 / 订阅667·开屏广告-全局] · not_matched×17 · MatchTimeout×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.auroraether.browser.MainActivity","windowStartMs":1798130541935,"scans":22,"statuses":{"not_matched":17,"MatchTimeout":5},"groups":["订阅667·更新…
- [12-25 00:42:52]ℹ️ ⚡ 执行动作（极光浏览器 · 开屏广告-全局 · 规则）：clickCenter · 成功 · 检出:/root/fresh/260ms {"kind":"action_performed","message":"⚡ 执行动作（极光浏览器 · 开屏广告-全局 · 规则）：clickCenter · 成功 · 检出:/root/fresh/260ms","actionType":"clickCenter","result":true,"durationMs…
- [12-25 00:42:53]⚠️ 🔁 点击后广告疑似仍在（com.auroraether.browser · 开屏广告-全局 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E1-9bveh ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-25 00:42:53]ℹ️ ⚡ 执行动作（极光浏览器 · 开屏广告-全局 · 规则）：clickCenter · 成功 · 检出:/verify/fresh/1692ms {"kind":"action_performed","message":"⚡ 执行动作（极光浏览器 · 开屏广告-全局 · 规则）：clickCenter · 成功 · 检出:/verify/fresh/1692ms","actionType":"clickCenter","result":true,"duratio…
- [12-25 00:43:24]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.auroraether.browser）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-25 00:43:41]ℹ️ 🧭 应用暂无规则（com.taptap）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-25 00:43:43]ℹ️ 🧱 规则未参与评估（com.taptap）：已停用组[分段广告-游戏浏览页面推荐广告/更新提示/青少年模式-首页顶部横幅提示] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-游戏浏览页面推荐广告","更新提示","青少年模式-首页顶部横幅提示"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-25 00:44:13]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakServicePrivileged）· 引擎开始监听 
- [12-25 00:44:14]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-25 00:44:20]ℹ️ 🧱 规则未参与评估（com.taptap）：已停用组[分段广告-游戏浏览页面推荐广告/更新提示/青少年模式-首页顶部横幅提示] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-游戏浏览页面推荐广告","更新提示","青少年模式-首页顶部横幅提示"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-25 00:44:20]ℹ️ ✅ 全局规则组审计：3 组启用、全局规则 5 条——开屏广告-全局链路健康（普通应用由全局组兜底命中）
- [12-25 00:44:23]ℹ️ 🧭 应用暂无规则（com.taptap）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-25 00:45:01]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-25 00:46:12]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakServicePrivileged）· 引擎开始监听 
- [12-25 00:46:13]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-25 00:46:14]ℹ️ 🧱 规则未参与评估（com.taptap）：已停用组[分段广告-游戏浏览页面推荐广告/更新提示/青少年模式-首页顶部横幅提示] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-游戏浏览页面推荐广告","更新提示","青少年模式-首页顶部横幅提示"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-25 00:46:14]ℹ️ ✅ 全局规则组审计：3 组启用、全局规则 5 条——开屏广告-全局链路健康（普通应用由全局组兜底命中）
- [12-25 00:46:24]ℹ️ 🧭 应用暂无规则（com.taptap）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-25 00:48:12]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakServicePrivileged）· 引擎开始监听 
- [12-25 00:48:13]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-25 00:48:14]ℹ️ 🧱 规则未参与评估（com.taptap）：已停用组[分段广告-游戏浏览页面推荐广告/更新提示/青少年模式-首页顶部横幅提示] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-游戏浏览页面推荐广告","更新提示","青少年模式-首页顶部横幅提示"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-25 00:48:14]ℹ️ ✅ 全局规则组审计：3 组启用、全局规则 5 条——开屏广告-全局链路健康（普通应用由全局组兜底命中）
- [12-25 00:48:31]ℹ️ 🧭 应用暂无规则（com.taptap）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-25 00:50:13]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakServicePrivileged）· 引擎开始监听 
- [12-25 00:50:13]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-25 00:50:15]ℹ️ 🧱 规则未参与评估（com.taptap）：已停用组[分段广告-游戏浏览页面推荐广告/更新提示/青少年模式-首页顶部横幅提示] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-游戏浏览页面推荐广告","更新提示","青少年模式-首页顶部横幅提示"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-25 00:50:15]ℹ️ ✅ 全局规则组审计：3 组启用、全局规则 5 条——开屏广告-全局链路健康（普通应用由全局组兜底命中）
- [12-25 00:50:22]ℹ️ 🧭 应用暂无规则（com.taptap）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-25 00:51:07]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-25 00:52:13]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakServicePrivileged）· 引擎开始监听 
- [12-25 00:52:14]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-25 00:52:16]ℹ️ 🧱 规则未参与评估（com.taptap）：已停用组[分段广告-游戏浏览页面推荐广告/更新提示/青少年模式-首页顶部横幅提示] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-游戏浏览页面推荐广告","更新提示","青少年模式-首页顶部横幅提示"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-25 00:52:16]ℹ️ ✅ 全局规则组审计：3 组启用、全局规则 5 条——开屏广告-全局链路健康（普通应用由全局组兜底命中）
- [12-25 00:52:45]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-25 00:55:11]ℹ️ 🧭 应用暂无规则（com.taptap）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-25 00:55:11]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-25 01:36:23]ℹ️ 🧭 应用暂无规则（com.taptap）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-25 01:36:24]ℹ️ 🧱 规则未参与评估（com.taptap）：已停用组[分段广告-游戏浏览页面推荐广告/更新提示/青少年模式-首页顶部横幅提示] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-游戏浏览页面推荐广告","更新提示","青少年模式-首页顶部横幅提示"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-25 01:43:06]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-25 01:43:11]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-25 03:25:52]ℹ️ 🧭 应用暂无规则（com.taptap）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-25 03:25:54]ℹ️ 🧱 规则未参与评估（com.taptap）：已停用组[分段广告-游戏浏览页面推荐广告/更新提示/青少年模式-首页顶部横幅提示] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-游戏浏览页面推荐广告","更新提示","青少年模式-首页顶部横幅提示"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-25 03:28:41]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-25 03:28:56]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-25 04:15:38]ℹ️ ❓ 规则未命中（com.farplace.qingzhuo）：117 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×107 · node_unavailable×10 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.farplace.qingzhuo.views.SplashActivity","windowStartMs":1798143330839,"scans":117,"statuses":{"not_matched":107,"node_unavailable":10},"group…
- [12-25 04:15:42]ℹ️ 🧭 应用暂无规则（moe.shizuku.privileged.api）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-25 04:16:10]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-25 04:17:00]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-25 04:17:59]ℹ️ ❓ 规则未命中（com.farplace.qingzhuo）：26 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×26 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.farplace.qingzhuo.views.MainActivity","windowStartMs":1798143338872,"scans":26,"statuses":{"not_matched":26},"groups":["订阅667·开屏广告-全局","订阅667…
- [12-25 04:18:07]ℹ️ ❓ 规则未命中（com.farplace.qingzhuo）：134 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×124 · node_unavailable×10 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.farplace.qingzhuo.views.SplashActivity","windowStartMs":1798143479589,"scans":134,"statuses":{"not_matched":124,"node_unavailable":10},"group…
- [12-25 04:18:09]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.farplace.qingzhuo）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-25 04:19:10]ℹ️ ❓ 规则未命中（com.truedevelopersstudio.automatictap.autoclicker）：141 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×114 · node_unavailable×27 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.truedevelopersstudio.autoclicker.activities.MainActivity","windowStartMs":1798143542321,"scans":141,"statuses":{"not_matched":114,"node_unava…
- [12-25 04:19:12]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.truedevelopersstudio.automatictap.autoclicker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-25 04:19:27]ℹ️ ❓ 规则未命中（com.truedevelopersstudio.automatictap.autoclicker）：34 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×22 · node_unavailable×5 · MatchTimeout×7 · 样本[规则1] ——上传日志可帮我们补规则 {"activityId":"com.truedevelopersstudio.autoclicker.activities.MainActivity","windowStartMs":1798143550338,"scans":34,"statuses":{"not_matched":22,"node_unavail…
- [12-25 04:19:41]ℹ️ ⚡ 执行动作（心悦俱乐部 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/root/fresh/96ms {"kind":"action_performed","message":"⚡ 执行动作（心悦俱乐部 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/root/fresh/96ms","actionType":"clickNode","result":true,"durationMs":33,…
- [12-25 04:19:47]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.tgclub）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-25 04:20:03]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakServicePrivileged）· 引擎开始监听 
- [12-25 04:20:03]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-25 04:20:08]ℹ️ ✅ 全局规则组审计：3 组启用、全局规则 5 条——开屏广告-全局链路健康（普通应用由全局组兜底命中）
- [12-25 04:20:16]ℹ️ ❓ 规则未命中（com.tencent.tgclub）：103 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · node_unavailable×24 · not_matched×77 · query_child_unavailable×2 ——上传日志可帮我们补规则 {"activityId":"com.tencent.tgclub.function.flutter.TGFlutterActivity","windowStartMs":1798143608499,"scans":103,"statuses":{"node_unavailable":24,"not_matched":…
- [12-25 04:20:19]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.tgclub）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-25 04:21:22]ℹ️ 🧱 规则未参与评估（com.tencent.djcity）：已停用组[全屏广告-弹窗广告/功能类-[签到成功]弹窗] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告-弹窗广告","功能类-[签到成功]弹窗"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-25 04:21:25]ℹ️ ⚡ 执行动作（掌上道聚城 · 开屏广告 · 规则）：clickCenter · 成功 · 检出:/root/fresh/37ms {"kind":"action_performed","message":"⚡ 执行动作（掌上道聚城 · 开屏广告 · 规则）：clickCenter · 成功 · 检出:/root/fresh/37ms","actionType":"clickCenter","result":true,"durationMs":22…
- [12-25 04:21:26]⚠️ 🔁 点击后广告疑似仍在（com.tencent.djcity · 开屏广告 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E1-75c9q ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-25 04:21:32]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.djcity）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-25 04:22:03]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakServicePrivileged）· 引擎开始监听 
- [12-25 04:22:03]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-25 04:22:10]ℹ️ ✅ 全局规则组审计：3 组启用、全局规则 5 条——开屏广告-全局链路健康（普通应用由全局组兜底命中）
- [12-25 04:22:20]ℹ️ 🧱 规则未参与评估（com.dragon.read）：已停用组[更新提示/局部广告-首页右侧悬浮广告/全屏广告 等15组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["更新提示","局部广告-首页右侧悬浮广告","全屏广告","全屏广告-阅读页面关注作者弹窗","分段广告-阅读页面广告","评价提示-请求好评弹窗","权限提示-通知权限","功能类-误入直播后自动[退出]","功能类-看广告自动领…
- [12-25 04:22:28]ℹ️ ❓ 规则未命中（com.dragon.read）：50 轮评估未命中 · 组[订阅667·开屏广告 / 订阅667·青少年模式-全局] · not_matched×44 · node_unavailable×6 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.pages.main.MainFragmentActivity","windowStartMs":1798143740481,"scans":50,"statuses":{"not_matched":44,"node_unavailable":6},"gro…
- [12-25 04:22:31]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.dragon.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-25 04:23:33]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.dragon.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-25 04:24:03]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakServicePrivileged）· 引擎开始监听 
- [12-25 04:24:03]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-25 04:24:05]ℹ️ 🧱 规则未参与评估（com.dragon.read）：已停用组[更新提示/局部广告-首页右侧悬浮广告/全屏广告 等15组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["更新提示","局部广告-首页右侧悬浮广告","全屏广告","全屏广告-阅读页面关注作者弹窗","分段广告-阅读页面广告","评价提示-请求好评弹窗","权限提示-通知权限","功能类-误入直播后自动[退出]","功能类-看广告自动领…
- [12-25 04:24:05]ℹ️ ✅ 全局规则组审计：3 组启用、全局规则 5 条——开屏广告-全局链路健康（普通应用由全局组兜底命中）
- [12-25 04:24:14]ℹ️ ❓ 规则未命中（com.dragon.read）：45 轮评估未命中 · 组[订阅667·开屏广告 / 订阅667·青少年模式-全局] · node_unavailable×7 · not_matched×38 ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.pages.main.MainFragmentActivity","windowStartMs":1798143845785,"scans":45,"statuses":{"node_unavailable":7,"not_matched":38},"gro…
- [12-25 04:24:16]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.dragon.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-25 04:25:18]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.dragon.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-25 04:26:03]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakServicePrivileged）· 引擎开始监听 
- [12-25 04:26:03]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-25 04:26:05]ℹ️ 🧱 规则未参与评估（com.dragon.read）：已停用组[更新提示/局部广告-首页右侧悬浮广告/全屏广告 等15组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["更新提示","局部广告-首页右侧悬浮广告","全屏广告","全屏广告-阅读页面关注作者弹窗","分段广告-阅读页面广告","评价提示-请求好评弹窗","权限提示-通知权限","功能类-误入直播后自动[退出]","功能类-看广告自动领…
- [12-25 04:26:05]ℹ️ ✅ 全局规则组审计：3 组启用、全局规则 5 条——开屏广告-全局链路健康（普通应用由全局组兜底命中）
- [12-25 04:26:13]ℹ️ ❓ 规则未命中（com.dragon.read）：47 轮评估未命中 · 组[订阅667·开屏广告 / 订阅667·青少年模式-全局] · not_matched×41 · node_unavailable×6 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.pages.main.MainFragmentActivity","windowStartMs":1798143965185,"scans":47,"statuses":{"not_matched":41,"node_unavailable":6},"gro…
- [12-25 04:26:15]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.dragon.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-25 04:27:16]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.dragon.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-25 04:27:27]ℹ️ ❓ 规则未命中（com.dragon.read）：12 轮评估未命中 · 组[订阅667·青少年模式-全局 / 订阅667·开屏广告] · not_matched×8 · node_unavailable×2 · MatchTimeout×2 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.pages.main.MainFragmentActivity","windowStartMs":1798143973251,"scans":12,"statuses":{"not_matched":8,"node_unavailable":2,"Match…
- [12-25 04:27:35]ℹ️ ❓ 规则未命中（com.dragon.read）：50 轮评估未命中 · 组[订阅667·开屏广告 / 订阅667·青少年模式-全局] · not_matched×45 · node_unavailable×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.pages.interest.PreferenceActivity","windowStartMs":1798144047853,"scans":50,"statuses":{"not_matched":45,"node_unavailable":5},"g…
- [12-25 04:28:03]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakServicePrivileged）· 引擎开始监听 
- [12-25 04:28:03]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-25 04:28:05]ℹ️ 🧱 规则未参与评估（com.dragon.read）：已停用组[更新提示/局部广告-首页右侧悬浮广告/全屏广告 等15组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["更新提示","局部广告-首页右侧悬浮广告","全屏广告","全屏广告-阅读页面关注作者弹窗","分段广告-阅读页面广告","评价提示-请求好评弹窗","权限提示-通知权限","功能类-误入直播后自动[退出]","功能类-看广告自动领…
- [12-25 04:28:05]ℹ️ ✅ 全局规则组审计：3 组启用、全局规则 5 条——开屏广告-全局链路健康（普通应用由全局组兜底命中）
- [12-25 04:28:13]ℹ️ ❓ 规则未命中（com.dragon.read）：50 轮评估未命中 · 组[订阅667·开屏广告 / 订阅667·青少年模式-全局] · not_matched×44 · node_unavailable×6 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.pages.interest.PreferenceActivity","windowStartMs":1798144085156,"scans":50,"statuses":{"not_matched":44,"node_unavailable":6},"g…
- [12-25 04:28:15]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.dragon.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-25 04:28:43]ℹ️ ❓ 规则未命中（com.dragon.read）：16 轮评估未命中 · 组[订阅667·青少年模式-全局 / 订阅667·开屏广告] · not_matched×13 · node_unavailable×1 · MatchTimeout×2 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.pages.interest.PreferenceActivity","windowStartMs":1798144093349,"scans":16,"statuses":{"not_matched":13,"node_unavailable":1,"Ma…
- [12-25 04:28:51]ℹ️ ❓ 规则未命中（com.dragon.read）：57 轮评估未命中 · 组[订阅667·开屏广告 / 订阅667·青少年模式-全局] · not_matched×54 · node_unavailable×3 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.pages.interest.PreferenceActivity","windowStartMs":1798144123968,"scans":57,"statuses":{"not_matched":54,"node_unavailable":3},"g…
- [12-25 04:30:03]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakServicePrivileged）· 引擎开始监听 
- [12-25 04:30:04]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-25 04:30:05]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-25 04:30:05]ℹ️ ✅ 全局规则组审计：3 组启用、全局规则 5 条——开屏广告-全局链路健康（普通应用由全局组兜底命中）
- [12-25 04:32:03]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakServicePrivileged）· 引擎开始监听 
- [12-25 04:32:04]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-25 04:32:05]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-25 04:32:05]ℹ️ ✅ 全局规则组审计：3 组启用、全局规则 5 条——开屏广告-全局链路健康（普通应用由全局组兜底命中）
- [12-25 04:34:03]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakServicePrivileged）· 引擎开始监听 
- [12-25 04:34:04]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-25 04:34:05]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-25 04:34:05]ℹ️ ✅ 全局规则组审计：3 组启用、全局规则 5 条——开屏广告-全局链路健康（普通应用由全局组兜底命中）
- [12-25 04:36:03]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-25 04:36:05]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-25 04:36:05]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakServicePrivileged）· 引擎开始监听 
- [12-25 04:36:05]ℹ️ ✅ 全局规则组审计：3 组启用、全局规则 5 条——开屏广告-全局链路健康（普通应用由全局组兜底命中）
- [12-25 04:36:56]⚠️ ⚠️ 无障碍服务已断开（切换自动化模式）
- [12-25 04:36:56]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 

## 4. 异常与失败
- [12-25 00:42:53] 🔁 点击后广告疑似仍在（com.auroraether.browser · 开屏广告-全局 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E1-9bveh ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-25 04:21:26] 🔁 点击后广告疑似仍在（com.tencent.djcity · 开屏广告 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E1-75c9q ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-25 04:36:56] ⚠️ 无障碍服务已断开（切换自动化模式）
- 上次崩溃堆栈: 无

## 5. 统计摘要
- 详细窗口(120 条内): 执行动作 4 · 动作失败 0 · 匹配未命中汇总 16 · 记录共 120 条
- 失败原因链: 规则未参与评估 25 · 点击后广告疑似仍在 2 · 引擎闸门拦截 16
- 检出通道窗口: 地板补偿派发 606 次
- 应用触发榜: 极光浏览器(com.auroraether.browser) 3 次（动作执行口径，非确认跳过）
- 应用触发榜: 心悦俱乐部(com.tencent.tgclub) 2 次（动作执行口径，非确认跳过）
- 应用触发榜: 掌上道聚城(com.tencent.djcity) 1 次（动作执行口径，非确认跳过）

## 6. 日志说明
- 采集范围: 详细引擎日志表(上限 1200 条,本次取最近 120 条) + 触发记录表(上限 500 条,本次取 30 条) + 崩溃存档(≤20 份,非删除式读取)
- 统计口径: 「进程本次启动」计数为本次进程生命周期累计;「窗口」指本次上传所取日志条数范围;能耗口径与 7.15.14 一致(系数估算,非实测)
- 失败诊断链: 规则未参与评估(停用/不兼容/版本门槛/页面不适用) · 规则未命中(含首个未命中样本) · 动作失败(细分节点不可见/拒绝点击/手势缺失) · 点击后广告疑似仍在(代理信号) · 引擎闸门拦截
- 跳过结果状态机(v8.1.1): 动作成功后 8s 观察窗内——同规则不再命中或页面切换 → splash_dismissed；无后续证据 → result_unknown；同规则再次命中 → action_no_effect 链。同一 eventId 贯穿动作行与结果行
- 性能口径: p50/p95 为最近 64 个样本的分布，事件→动作为「事件到达→动作完成」粗口径（含排队），扫描→命中为单轮扫描内首个命中耗时
- 口径说明(v8.1.8): 「执行动作/触发/累计触发」= 动作执行成功，不等于广告确认消失；只有「已确认广告消失」才是确认口径（动作行与结果行经 eventId 关联）
- 脱敏说明: 手机号/身份证/邮箱/IPv4 在提交前后双层脱敏;屏幕内容不会上传;订阅与规则数据仅含包名/类名/选择器文本
