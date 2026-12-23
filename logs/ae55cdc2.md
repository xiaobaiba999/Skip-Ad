<!-- skip-ad-record:{"schema":2,"type":"engine-log","device":"ae55cdc2","model":"realme RMX5010","android":"17","sdk":37,"ver":"2.1.49","code":98100,"ch":"72小时自动","at":"2026-12-23T08:36:30Z"} -->

## 0. 批次历史（本设备上传事务日志，最近 1 次）
| 时间 | 版本 | 动作 | 确认消失 | 未命中 | 失败 |
|---|---|---|---|---|---|
| 2026-12-23 16:36 | v2.1.49 | 3 | 2 | 12 | 0 |

## 1. 基本环境
- 应用: 开屏卫士 v2.1.49 (98100) · 通道 gkd
- 设备: realme RMX5010 (RE6018L1), Android 17 (SDK 37)
- 上传设备号: ae55cdc2（安装内稳定随机标识，用于日志归并关联，非硬件标识）
- 引擎状态: 无障碍服务运行中
- 上传时前台应用: 
- 进程本次启动: 无障碍事件 3696 · 规则扫描 542 · 拦截总数(累计) 3
- 上传通道: 72小时自动
- 能耗估算: 1203 µWh（事件 3696×0.22 + 扫描 542×0.72，系数估算非实测）

## 2. 最新触发记录（最多 30 条）
- [12-23 16:05:14] ⚡ 执行动作（滴滴车主 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/event/fresh/55ms {"kind":"action_performed","message":"⚡ 执行动作（滴滴车主 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/event/fresh/55ms","actionType":"clickNode","result":true,"durationMs":23,… · 🔁点击后广告疑似仍在
- [12-23 16:04:51] ⚡ 执行动作（葫芦侠 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/verify/fresh/106ms {"kind":"action_performed","message":"⚡ 执行动作（葫芦侠 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/verify/fresh/106ms","actionType":"clickNode","result":true,"durationMs":22… · ✅已确认广告消失
- [12-23 15:54:40] ⚡ 执行动作（Oplus Root · 更新提示-全局 · 规则）：clickNode · 成功 · 检出:/root/fresh/23ms {"kind":"action_performed","message":"⚡ 执行动作（Oplus Root · 更新提示-全局 · 规则）：clickNode · 成功 · 检出:/root/fresh/23ms","actionType":"clickNode","result":true,"durationMs… · 🔁点击后广告疑似仍在

## 3. 详细执行记录（引擎日志最近 120 条，时间正序；表内保留最近 1200 条）
- [12-23 15:43:56]⚠️ 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := false，与首页「暂停防护」按钮语义一致）
- [12-23 15:43:56]ℹ️ 🧩 内嵌订阅已启用：id667的GKD订阅🚀（id=667 · 1014 款应用）
- [12-23 15:43:56]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-23 15:43:56]ℹ️ ⏸ 防护已暂停（暂停期间不匹配不点击）
- [12-23 15:43:56]ℹ️ 📦 厂商预装应用补充规则已合入本地订阅（批次 v13）：新增 14 款：com.hihonor.cloudmusic、com.hihonor.youku.video、com.hihonor.health、cn.longniu.pages、com.chuange.youjia、com.yxl.medicinemanager、com.zhaopin.social、com.douban.frodo、c
- [12-23 15:43:56]ℹ️ 🛡️ 豆瓣开屏误触治理（#2237）：上游订阅坐标点击组已默认停用，官方安全规则（文本/控件面，无坐标）已合入本地订阅——需要坐标兜底可在订阅页按应用重开
- [12-23 15:43:56]ℹ️ 🛡️ 微信朋友圈误触治理（#2302）：上游订阅朋友圈规则组已默认停用（头像启发式坐标 + 任意页返回键 = 误触源），官方精准版已合入本地订阅（默认关：文字/结构点击 + 隐藏广告标记坐标限 3 次 + 返回键只救广告落地页）——需要朋友圈广告跳过的请在订阅页开启官方组
- [12-23 15:43:56]ℹ️ 🛡️ 拼多多 back 误触治理（#2804）：上游订阅弹窗广告规则组已默认停用（返回键动作挂在首页主框架上——点个人中心被弹回首页的误触源），官方安全版已合入本地订阅（只点结构关闭钮，绝不按返回键）——需要弹窗跳过的请在订阅页开启安全版组
- [12-23 15:43:59]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-23 15:51:08]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-23 15:51:23]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-23 15:51:26]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-23 15:51:26]ℹ️ ✅ 全局规则组审计：3 组启用、全局规则 4 条——开屏广告-全局链路健康（普通应用由全局组兜底命中）
- [12-23 15:51:26]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-23 15:51:26]ℹ️ ⏸️ 扫描未执行（matching_disabled）——引擎闸门拦截，广告不会被处理
- [12-23 15:51:28]⚠️ 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := true，与首页「暂停防护」按钮语义一致）
- [12-23 15:51:51]ℹ️ 🧭 应用暂无规则（com.oplus.securitypermission）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-23 15:51:53]ℹ️ 🧭 应用暂无规则（com.android.permissioncontroller）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-23 15:51:53]ℹ️ 🧱 规则未参与评估（com.android.permissioncontroller）：已停用组[权限提示-定位权限/权限提示-vivo-指定媒体内容] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["权限提示-定位权限","权限提示-vivo-指定媒体内容"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-23 15:52:28]ℹ️ 🧭 应用暂无规则（com.oplus.battery）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-23 15:54:29]ℹ️ 🧭 应用暂无规则（me.weishu.kernelsu）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-23 15:54:40]ℹ️ ⚡ 执行动作（Oplus Root · 更新提示-全局 · 规则）：clickNode · 成功 · 检出:/root/fresh/23ms {"kind":"action_performed","message":"⚡ 执行动作（Oplus Root · 更新提示-全局 · 规则）：clickNode · 成功 · 检出:/root/fresh/23ms","actionType":"clickNode","result":true,"durationMs…
- [12-23 15:54:40]⚠️ 🔁 点击后广告疑似仍在（com.littlecodesauce.oplusroot · 更新提示-全局 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E1-8xwfw ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-23 15:54:50]ℹ️ ❔ 跳过结果未确认（com.littlecodesauce.oplusroot · 更新提示-全局 · 规则）：观察窗内无后续评估证据（页面可能已切换但无规则活动）· E1-8xwfw {"eventId":"E1-8xwfw","appId":"com.littlecodesauce.oplusroot","activityId":"com.littlecodesauce.oplusroot.MainActivity","groupName":"更新提示-全局","ruleName":"","evi…
- [12-23 15:54:58]ℹ️ ❓ 规则未命中（af.shizuku.plus.api）：208 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×183 · node_unavailable×25 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"af.shizuku.manager.MainActivity","windowStartMs":1798012490328,"scans":208,"statuses":{"not_matched":183,"node_unavailable":25},"groups":["订阅667·…
- [12-23 15:55:00]ℹ️ ⏸️ 扫描未执行（rules_not_alive · af.shizuku.plus.api）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 15:55:15]ℹ️ 🧭 应用暂无规则（moe.shizuku.privileged.api）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-23 15:55:48]ℹ️ ❓ 规则未命中（com.littlecodesauce.oplusroot）：30 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×30 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.littlecodesauce.oplusroot.MainActivity","windowStartMs":1798012539833,"scans":30,"statuses":{"not_matched":30},"groups":["订阅667·开屏广告-全局","订阅6…
- [12-23 15:56:18]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-23 15:56:18]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-23 15:56:30]ℹ️ ✅ 全局规则组审计：3 组启用、全局规则 5 条——开屏广告-全局链路健康（普通应用由全局组兜底命中）
- [12-23 15:56:32]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-23 15:56:39]ℹ️ 🧭 应用暂无规则（me.weishu.kernelsu）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-23 15:57:48]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-23 15:57:49]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-23 15:58:04]ℹ️ ✅ 全局规则组审计：3 组启用、全局规则 5 条——开屏广告-全局链路健康（普通应用由全局组兜底命中）
- [12-23 15:59:08]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-23 15:59:31]ℹ️ 🧭 应用暂无规则（moe.shizuku.privileged.api）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-23 15:59:52]⚠️ ⚠️ 无障碍服务已断开（切换自动化模式）
- [12-23 15:59:52]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakServicePrivileged）· 引擎开始监听 
- [12-23 16:00:15]ℹ️ 🧭 应用暂无规则（me.weishu.kernelsu）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-23 16:00:43]⚠️ ⚠️ 无障碍服务已断开（切换自动化模式）
- [12-23 16:00:43]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-23 16:00:43]⚠️ ⚠️ 无障碍服务已断开（切换自动化模式）
- [12-23 16:00:43]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakServicePrivileged）· 引擎开始监听 
- [12-23 16:01:09]⚠️ ⚠️ 无障碍服务已断开（切换自动化模式）
- [12-23 16:01:09]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-23 16:01:09]⚠️ ⚠️ 无障碍服务已断开（切换自动化模式）
- [12-23 16:01:09]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakServicePrivileged）· 引擎开始监听 
- [12-23 16:02:00]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-23 16:02:01]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakServicePrivileged）· 引擎开始监听 
- [12-23 16:02:17]ℹ️ ✅ 全局规则组审计：3 组启用、全局规则 5 条——开屏广告-全局链路健康（普通应用由全局组兜底命中）
- [12-23 16:02:53]ℹ️ ❓ 规则未命中（com.microsoft.emmx.canary）：347 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×347 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"org.chromium.chrome.browser.ChromeTabbedActivity","windowStartMs":1798012965695,"scans":347,"statuses":{"not_matched":347},"groups":["订阅667·开屏广告-…
- [12-23 16:02:55]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.microsoft.emmx.canary）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 16:03:06]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-23 16:04:49]ℹ️ 🧭 应用暂无规则（com.heytap.openid）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-23 16:04:51]ℹ️ ⚡ 执行动作（葫芦侠 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/verify/fresh/106ms {"kind":"action_performed","message":"⚡ 执行动作（葫芦侠 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/verify/fresh/106ms","actionType":"clickNode","result":true,"durationMs":22…
- [12-23 16:05:00]ℹ️ 🧱 规则未参与评估（com.coolapk.market）：已停用组[分段广告-信息流广告/更新提示/权限提示-通知权限 等7组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-信息流广告","更新提示","权限提示-通知权限","局部广告-[大家还下载了]应用推荐","局部广告-信息流广告","功能类-自动保存原图","功能类-消息已读自动[确定]"],"versionFilteredRules…
- [12-23 16:05:00]ℹ️ ✅ 跳过结果确认（com.huluxia.gametools · 开屏广告-全局 · 规则）：目标消失+页面切换 · 8950ms 内取得证据 · E1-9azvm {"eventId":"E1-9azvm","appId":"com.huluxia.gametools","activityId":"com.huluxia.gametools.ui.ToolSplashActivity","groupName":"开屏广告-全局","ruleName":"","evidence":…
- [12-23 16:05:14]ℹ️ 🧱 规则未参与评估（com.sdu.didi.gsui）：已停用组[全屏广告-弹窗广告] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告-弹窗广告"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-23 16:05:14]ℹ️ ⚡ 执行动作（滴滴车主 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/event/fresh/55ms {"kind":"action_performed","message":"⚡ 执行动作（滴滴车主 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/event/fresh/55ms","actionType":"clickNode","result":true,"durationMs":23,…
- [12-23 16:05:14]⚠️ 🔁 点击后广告疑似仍在（com.sdu.didi.gsui · 开屏广告-全局 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E2-9bhxl ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-23 16:06:13]ℹ️ 🧱 规则未参与评估（com.android.contacts）：已停用组[全屏广告-弹窗广告/更新提示] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告-弹窗广告","更新提示"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-23 16:06:17]ℹ️ 🧭 应用暂无规则（com.oplus.engineermode）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-23 16:06:41]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-23 16:06:41]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-23 16:09:15]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-23 16:13:09]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-23 16:20:30]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-23 16:20:35]ℹ️ 🧭 应用暂无规则（com.coloros.findmyphone）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-23 16:21:46]ℹ️ ✅ 跳过结果确认（com.sdu.didi.gsui · 开屏广告-全局 · 规则）：目标消失(同页规则不再命中) · 991953ms 内取得证据 · E2-9bhxl {"eventId":"E2-9bhxl","appId":"com.sdu.didi.gsui","activityId":"com.sdu.didi.gsui.splash.SplashActivity","groupName":"开屏广告-全局","ruleName":"","evidence":"目标消失(同页…
- [12-23 16:22:03]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-23 16:25:50]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-23 16:27:04]ℹ️ ❓ 规则未命中（com.tengfeiyc.driver）：553 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×553 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.bailongma.activity.NewMapActivity","windowStartMs":1798014416209,"scans":553,"statuses":{"not_matched":553},"groups":["订阅667·开屏广告-全局","订阅667·…
- [12-23 16:27:06]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tengfeiyc.driver）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 16:28:06]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tengfeiyc.driver）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 16:29:07]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tengfeiyc.driver）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 16:29:26]ℹ️ ❓ 规则未命中（com.tengfeiyc.driver）：35 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×33 · MatchTimeout×2 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.bailongma.activity.NewMapActivity","windowStartMs":1798014424405,"scans":35,"statuses":{"not_matched":33,"MatchTimeout":2},"groups":["订阅667·开…
- [12-23 16:29:34]ℹ️ ❓ 规则未命中（com.tengfeiyc.driver）：295 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×295 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.bailongma.activity.NewMapActivity","windowStartMs":1798014566264,"scans":295,"statuses":{"not_matched":295},"groups":["订阅667·开屏广告-全局","订阅667·…
- [12-23 16:30:07]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tengfeiyc.driver）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 16:31:07]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tengfeiyc.driver）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 16:31:51]ℹ️ 🧱 规则未参与评估（com.autonavi.minimap）：已停用组[更新提示/功能类-截屏分享/局部广告-首页上方消息提醒 等8组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["更新提示","功能类-截屏分享","局部广告-首页上方消息提醒","局部广告-首页签到卡片","局部广告-卡片广告","全屏广告","功能类-一键点亮角落","权限提示-授权蓝牙"],"versionFilteredRules":0…
- [12-23 16:31:59]ℹ️ ❓ 规则未命中（com.autonavi.minimap）：29 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×29 · 样本[规则0] ——上传日志可帮我们补规则 {"windowStartMs":1798014711729,"scans":29,"statuses":{"not_matched":29},"groups":["订阅667·开屏广告"],"sampleRule":"规则0","sampleSelector":"[text*=\"跳过\"][text.length<…
- [12-23 16:32:01]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.autonavi.minimap）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 16:32:43]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tengfeiyc.driver）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 16:33:43]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tengfeiyc.driver）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 16:34:43]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tengfeiyc.driver）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 16:35:43]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tengfeiyc.driver）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 16:36:30]ℹ️ ❓ 规则未命中（com.microsoft.emmx.canary）：40 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×35 · MatchTimeout×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"org.chromium.chrome.browser.ChromeTabbedActivity","windowStartMs":1798012973858,"scans":40,"statuses":{"not_matched":35,"MatchTimeout":5},"groups…
- [12-23 16:36:30]ℹ️ ❓ 规则未命中（com.coolapk.market）：228 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×228 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.coolapk.market.view.main.MainActivity","windowStartMs":1798013100056,"scans":228,"statuses":{"not_matched":228},"groups":["订阅667·开屏广告"],"samp…
- [12-23 16:36:30]ℹ️ ❓ 规则未命中（com.sunboxsoft.charge.institute）：293 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×291 · query_child_unavailable×2 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"vue.activity.Activity_WebJS","windowStartMs":1798014106458,"scans":293,"statuses":{"not_matched":291,"query_child_unavailable":2},"groups":["订阅66…
- [12-23 16:36:30]ℹ️ ❓ 规则未命中（com.tengfeiyc.driver）：310 轮评估未命中（节流汇总：3 窗口同款 · 自 1798014574476） · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×300 · MatchTimeout×10 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.bailongma.activity.NewMapActivity","windowStartMs":1798014574476,"scans":310,"statuses":{"not_matched":300,"MatchTimeout":10},"groups":["订阅66…
- [12-23 16:36:30]ℹ️ ❓ 规则未命中（com.autonavi.minimap）：4 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×4 · 样本[规则0] ——上传日志可帮我们补规则 {"windowStartMs":1798014719755,"scans":4,"statuses":{"not_matched":4},"groups":["订阅667·开屏广告"],"sampleRule":"规则0","sampleSelector":"[text*=\"跳过\"][text.length<10…

## 4. 异常与失败
- [12-23 15:43:56] 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := false，与首页「暂停防护」按钮语义一致）
- [12-23 15:51:28] 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := true，与首页「暂停防护」按钮语义一致）
- [12-23 15:54:40] 🔁 点击后广告疑似仍在（com.littlecodesauce.oplusroot · 更新提示-全局 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E1-8xwfw ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-23 15:59:52] ⚠️ 无障碍服务已断开（切换自动化模式）
- [12-23 16:00:43] ⚠️ 无障碍服务已断开（切换自动化模式）
- [12-23 16:00:43] ⚠️ 无障碍服务已断开（切换自动化模式）
- [12-23 16:01:09] ⚠️ 无障碍服务已断开（切换自动化模式）
- [12-23 16:01:09] ⚠️ 无障碍服务已断开（切换自动化模式）
- [12-23 16:05:14] 🔁 点击后广告疑似仍在（com.sdu.didi.gsui · 开屏广告-全局 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E2-9bhxl ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- 上次崩溃堆栈: 无

## 5. 统计摘要
- 详细窗口(120 条内): 执行动作 3 · 动作失败 0 · 匹配未命中汇总 12 · 记录共 93 条
- 失败原因链: 规则未参与评估 12 · 点击后广告疑似仍在 2 · 引擎闸门拦截 19
- 跳过结果链: 已确认广告消失 2 · 结果未确认 1（eventId 关联动作行）
- 匹配性能窗口(最近样本): 事件→动作 55/55(n=2) · 事件→首扫 3/801(n=64) · 动作API耗时 22/22(n=2)（p50/p95, ms）
- 检出通道窗口: 命中 n=2〔verify 1 · event 1〕｜地板补偿派发 1058 次
- 应用触发榜: 滴滴车主(com.sdu.didi.gsui) 1 次（动作执行口径，非确认跳过）
- 应用触发榜: 葫芦侠(com.huluxia.gametools) 1 次（动作执行口径，非确认跳过）
- 应用触发榜: Oplus Root(com.littlecodesauce.oplusroot) 1 次（动作执行口径，非确认跳过）

## 6. 日志说明
- 采集范围: 详细引擎日志表(上限 1200 条,本次取最近 120 条) + 触发记录表(上限 500 条,本次取 30 条) + 崩溃存档(≤20 份,非删除式读取)
- 统计口径: 「进程本次启动」计数为本次进程生命周期累计;「窗口」指本次上传所取日志条数范围;能耗口径与 7.15.14 一致(系数估算,非实测)
- 失败诊断链: 规则未参与评估(停用/不兼容/版本门槛/页面不适用) · 规则未命中(含首个未命中样本) · 动作失败(细分节点不可见/拒绝点击/手势缺失) · 点击后广告疑似仍在(代理信号) · 引擎闸门拦截
- 跳过结果状态机(v8.1.1): 动作成功后 8s 观察窗内——同规则不再命中或页面切换 → splash_dismissed；无后续证据 → result_unknown；同规则再次命中 → action_no_effect 链。同一 eventId 贯穿动作行与结果行
- 性能口径: p50/p95 为最近 64 个样本的分布，事件→动作为「事件到达→动作完成」粗口径（含排队），扫描→命中为单轮扫描内首个命中耗时
- 口径说明(v8.1.8): 「执行动作/触发/累计触发」= 动作执行成功，不等于广告确认消失；只有「已确认广告消失」才是确认口径（动作行与结果行经 eventId 关联）
- 脱敏说明: 手机号/身份证/邮箱/IPv4 在提交前后双层脱敏;屏幕内容不会上传;订阅与规则数据仅含包名/类名/选择器文本
