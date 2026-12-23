<!-- skip-ad-record:{"schema":2,"type":"engine-log","device":"aecdcedf","model":"Redmi M098FE","android":"17","sdk":37,"ver":"2.1.49","code":98100,"ch":"72小时自动","at":"2026-12-23T19:22:42Z"} -->

## 0. 批次历史（本设备上传事务日志，最近 1 次）
| 时间 | 版本 | 动作 | 确认消失 | 未命中 | 失败 |
|---|---|---|---|---|---|
| 2026-12-24 03:22 | v2.1.49 | 2 | 0 | 16 | 0 |

## 1. 基本环境
- 应用: 开屏卫士 v2.1.49 (98100) · 通道 gkd
- 设备: Redmi M098FE (songyuan), Android 17 (SDK 37)
- 上传设备号: aecdcedf（安装内稳定随机标识，用于日志归并关联，非硬件标识）
- 引擎状态: 无障碍服务运行中
- 上传时前台应用: 
- 进程本次启动: 无障碍事件 2217 · 规则扫描 667 · 拦截总数(累计) 2
- 上传通道: 72小时自动
- 能耗估算: 967 µWh（事件 2217×0.22 + 扫描 667×0.72，系数估算非实测）

## 2. 最新触发记录（最多 30 条）
- [12-24 02:58:07] ⚡ 执行动作（酷安 · 开屏广告 · 规则）：clickNode · 成功 · 检出:/event/fresh/53ms {"kind":"action_performed","message":"⚡ 执行动作（酷安 · 开屏广告 · 规则）：clickNode · 成功 · 检出:/event/fresh/53ms","actionType":"clickNode","result":true,"durationMs":9,"detec… · 🔁点击后广告疑似仍在
- [12-24 02:58:07] ⚡ 执行动作（酷安 · 开屏广告 · 规则）：clickNode · 成功 · 检出:/event/fresh/0ms {"kind":"action_performed","message":"⚡ 执行动作（酷安 · 开屏广告 · 规则）：clickNode · 成功 · 检出:/event/fresh/0ms","actionType":"clickNode","result":true,"durationMs":3,"detect… · 🔁点击后广告疑似仍在

## 3. 详细执行记录（引擎日志最近 120 条，时间正序；表内保留最近 1200 条）
- [12-24 02:52:01]⚠️ 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := false，与首页「暂停防护」按钮语义一致）
- [12-24 02:52:02]ℹ️ 🧩 内嵌订阅已启用：id667的GKD订阅🚀（id=667 · 1014 款应用）
- [12-24 02:52:02]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-24 02:52:02]ℹ️ 📦 厂商预装应用补充规则已合入本地订阅（批次 v13）：新增 14 款：com.hihonor.cloudmusic、com.hihonor.youku.video、com.hihonor.health、cn.longniu.pages、com.chuange.youjia、com.yxl.medicinemanager、com.zhaopin.social、com.douban.frodo、c
- [12-24 02:52:02]ℹ️ 🛡️ 豆瓣开屏误触治理（#2237）：上游订阅坐标点击组已默认停用，官方安全规则（文本/控件面，无坐标）已合入本地订阅——需要坐标兜底可在订阅页按应用重开
- [12-24 02:52:02]ℹ️ 🛡️ 微信朋友圈误触治理（#2302）：上游订阅朋友圈规则组已默认停用（头像启发式坐标 + 任意页返回键 = 误触源），官方精准版已合入本地订阅（默认关：文字/结构点击 + 隐藏广告标记坐标限 3 次 + 返回键只救广告落地页）——需要朋友圈广告跳过的请在订阅页开启官方组
- [12-24 02:52:02]ℹ️ 🛡️ 拼多多 back 误触治理（#2804）：上游订阅弹窗广告规则组已默认停用（返回键动作挂在首页主框架上——点个人中心被弹回首页的误触源），官方安全版已合入本地订阅（只点结构关闭钮，绝不按返回键）——需要弹窗跳过的请在订阅页开启安全版组
- [12-24 02:52:03]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-24 02:52:05]ℹ️ 🔔 发现新版本 v2.1.49（顶部横幅已提示，下载见「版本」页）
- [12-24 02:52:42]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-24 02:52:43]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-24 02:53:55]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-24 02:53:55]ℹ️ ✅ 全局规则组审计：3 组启用、全局规则 4 条——开屏广告-全局链路健康（普通应用由全局组兜底命中）
- [12-24 02:53:56]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-24 02:53:56]ℹ️ ⏸️ 扫描未执行（matching_disabled）——引擎闸门拦截，广告不会被处理
- [12-24 02:54:00]ℹ️ 🧭 应用暂无规则（com.miui.personalassistant）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-24 02:54:00]ℹ️ 🧭 应用暂无规则（com.android.quicksearchbox）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-24 02:54:00]⚠️ 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := true，与首页「暂停防护」按钮语义一致）
- [12-24 02:54:21]ℹ️ 🧭 应用暂无规则（com.miui.securitycenter）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-24 02:54:21]ℹ️ 🧱 规则未参与评估（com.miui.securitycenter）：已停用组[功能类-USB安装应用,自动点击[继续安装]/功能类-禁止获取定位/功能类-使用返回退出时直接点击[退出] 等10组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-USB安装应用,自动点击[继续安装]","功能类-禁止获取定位","功能类-使用返回退出时直接点击[退出]","功能类-电量已低于20%","功能类-高敏感权限自动确定","功能类-应用信息页-自启动提示","功能类-自动允…
- [12-24 02:55:07]ℹ️ ⚙️ 后台隐藏 → 开
- [12-24 02:55:15]ℹ️ 🧱 规则未参与评估（com.coolapk.market）：已停用组[分段广告-信息流广告/更新提示/权限提示-通知权限 等7组] · 当前页面(DynamicNodePageActivity)不适用规则 4 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-信息流广告","更新提示","权限提示-通知权限","局部广告-[大家还下载了]应用推荐","局部广告-信息流广告","功能类-自动保存原图","功能类-消息已读自动[确定]"],"versionFilteredRules…
- [12-24 02:55:32]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.coolapk.market）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 02:56:32]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.coolapk.market）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 02:58:07]ℹ️ ⚡ 执行动作（酷安 · 开屏广告 · 规则）：clickNode · 成功 · 检出:/event/fresh/0ms {"kind":"action_performed","message":"⚡ 执行动作（酷安 · 开屏广告 · 规则）：clickNode · 成功 · 检出:/event/fresh/0ms","actionType":"clickNode","result":true,"durationMs":3,"detect…
- [12-24 02:58:07]ℹ️ ⚡ 执行动作（酷安 · 开屏广告 · 规则）：clickNode · 成功 · 检出:/event/fresh/53ms {"kind":"action_performed","message":"⚡ 执行动作（酷安 · 开屏广告 · 规则）：clickNode · 成功 · 检出:/event/fresh/53ms","actionType":"clickNode","result":true,"durationMs":9,"detec…
- [12-24 02:58:07]⚠️ 🔁 点击后广告疑似仍在（com.coolapk.market · 开屏广告 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E1-2obo8 ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-24 02:58:07]⚠️ 🔁 点击后广告疑似仍在（com.coolapk.market · 开屏广告 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E2-2obpq ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-24 02:58:21]ℹ️ 🧱 规则未参与评估（com.tencent.mm）：已停用组[分段广告-朋友圈广告/功能类-微信设备快捷登录/功能类-自动授权登录 等45组] · 当前页面(LauncherUI)不适用规则 17 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-朋友圈广告","功能类-微信设备快捷登录","功能类-自动授权登录","功能类-微信读书网页版扫码登录自动授权","功能类-自动领取红包","功能类-自动[关闭]已抢完的红包","功能类-自动[选中]发送原图","功能类-…
- [12-24 02:59:07]ℹ️ ❔ 跳过结果未确认（com.coolapk.market · 开屏广告 · 规则）：观察窗内无后续评估证据（页面可能已切换但无规则活动）· E1-2obo8 {"eventId":"E1-2obo8","appId":"com.coolapk.market","activityId":"com.coolapk.market.view.main.MainActivity","groupName":"开屏广告","ruleName":"","evidence":"none","…
- [12-24 02:59:07]ℹ️ ❔ 跳过结果未确认（com.coolapk.market · 开屏广告 · 规则）：观察窗内无后续评估证据（页面可能已切换但无规则活动）· E2-2obpq {"eventId":"E2-2obpq","appId":"com.coolapk.market","activityId":"com.coolapk.market.view.main.MainActivity","groupName":"开屏广告","ruleName":"","evidence":"none","…
- [12-24 02:59:15]ℹ️ 🧭 应用暂无规则（com.quark.browser）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-24 02:59:15]ℹ️ 🧱 规则未参与评估（com.quark.browser）：已停用组[其他-设置默认浏览器提示/更新提示/全屏广告-弹窗广告 等4组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["其他-设置默认浏览器提示","更新提示","全屏广告-弹窗广告","局部广告"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-24 03:02:14]ℹ️ ❓ 规则未命中（com.drealab.themekit）：230 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×220 · node_unavailable×10 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.drealab.thememanager.MainActivity","windowStartMs":1798052516313,"scans":230,"statuses":{"not_matched":220,"node_unavailable":10},"groups":["…
- [12-24 03:02:22]ℹ️ ❓ 规则未命中（com.drealab.themekit）：228 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×223 · node_unavailable×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.drealab.thememanager.MainActivity","windowStartMs":1798052534600,"scans":228,"statuses":{"not_matched":223,"node_unavailable":5},"groups":["订…
- [12-24 03:02:25]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.drealab.themekit）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 03:02:30]ℹ️ 🧭 应用暂无规则（com.android.fileexplorer）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-24 03:02:34]ℹ️ ❓ 规则未命中（com.drealab.themekit）：45 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×39 · MatchTimeout×6 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.drealab.thememanager.MainActivity","windowStartMs":1798052542919,"scans":45,"statuses":{"not_matched":39,"MatchTimeout":6},"groups":["订阅667·开…
- [12-24 03:03:42]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.drealab.themekit）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 03:04:11]ℹ️ ❓ 规则未命中（com.drealab.themekit）：40 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · query_child_unavailable×2 · not_matched×33 · MatchTimeout×5 · 样本[规则2] ——上传日志可帮我们补规则 {"activityId":"com.drealab.thememanager.MainActivity","windowStartMs":1798052619780,"scans":40,"statuses":{"query_child_unavailable":2,"not_matched":33,"MatchTi…
- [12-24 03:04:19]ℹ️ ❓ 规则未命中（com.drealab.themekit）：197 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×183 · node_unavailable×4 · query_child_unavailable×10 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.drealab.thememanager.MainActivity","windowStartMs":1798052651750,"scans":197,"statuses":{"not_matched":183,"node_unavailable":4,"query_child_…
- [12-24 03:04:42]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.drealab.themekit）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 03:04:49]ℹ️ 🧭 应用暂无规则（com.miui.personalassistant）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-24 03:04:49]ℹ️ 🧭 应用暂无规则（com.android.quicksearchbox）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-24 03:04:51]ℹ️ 🧭 应用暂无规则（com.android.thememanager）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-24 03:04:51]ℹ️ 🧱 规则未参与评估（com.android.thememanager）：已停用组[分段广告-信息流广告/全屏广告-弹窗广告/局部广告-右下角悬浮窗广告] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-信息流广告","全屏广告-弹窗广告","局部广告-右下角悬浮窗广告"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-24 03:05:50]ℹ️ ❓ 规则未命中（com.drealab.themekit）：32 轮评估未命中 · 组[订阅667·更新提示-全局 / 订阅667·青少年模式-全局 / 订阅667·开屏广告-全局] · not_matched×18 · node_unavailable×5 · query_child_unavailable×4 · MatchTimeout×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.drealab.thememanager.MainActivity","windowStartMs":1798052659750,"scans":32,"statuses":{"not_matched":18,"node_unavailable":5,"query_child_un…
- [12-24 03:05:58]ℹ️ ❓ 规则未命中（com.drealab.themekit）：209 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×181 · query_child_unavailable×23 · node_unavailable×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.drealab.thememanager.MainActivity","windowStartMs":1798052750655,"scans":209,"statuses":{"not_matched":181,"query_child_unavailable":23,"node…
- [12-24 03:06:00]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.drealab.themekit）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 03:06:52]ℹ️ 🧱 规则未参与评估（com.larus.nova）：已停用组[功能类-自动创建新对话/全屏广告] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动创建新对话","全屏广告"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-24 03:07:01]ℹ️ ❓ 规则未命中（com.larus.nova）：157 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×147 · node_unavailable×10 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.larus.home.impl.MainActivity","windowStartMs":1798052812867,"scans":157,"statuses":{"not_matched":147,"node_unavailable":10},"groups":["订阅667…
- [12-24 03:07:04]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.larus.nova）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 03:07:20]ℹ️ ❓ 规则未命中（com.larus.nova）：30 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · node_unavailable×10 · not_matched×15 · MatchTimeout×5 ——上传日志可帮我们补规则 {"activityId":"com.larus.home.impl.MainActivity","windowStartMs":1798052821298,"scans":30,"statuses":{"node_unavailable":10,"not_matched":15,"MatchTimeout":5},"…
- [12-24 03:07:28]ℹ️ ❓ 规则未命中（com.larus.nova）：290 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×283 · node_unavailable×7 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.larus.home.impl.MainActivity","windowStartMs":1798052840172,"scans":290,"statuses":{"not_matched":283,"node_unavailable":7},"groups":["订阅667·…
- [12-24 03:08:04]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.larus.nova）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 03:08:48]ℹ️ ❓ 规则未命中（com.larus.nova）：30 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×20 · node_unavailable×5 · MatchTimeout×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.larus.home.impl.MainActivity","windowStartMs":1798052848547,"scans":30,"statuses":{"not_matched":20,"node_unavailable":5,"MatchTimeout":5},"g…
- [12-24 03:08:56]ℹ️ ❓ 规则未命中（com.larus.nova）：150 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×128 · node_unavailable×22 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.larus.home.impl.MainActivity","windowStartMs":1798052928025,"scans":150,"statuses":{"not_matched":128,"node_unavailable":22},"groups":["订阅667…
- [12-24 03:09:04]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.larus.nova）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 03:10:04]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.larus.nova）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 03:11:04]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.larus.nova）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 03:12:04]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.larus.nova）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 03:13:05]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.larus.nova）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 03:14:08]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.larus.nova）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 03:15:08]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.larus.nova）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 03:16:08]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.larus.nova）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 03:17:08]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.larus.nova）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 03:18:08]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.larus.nova）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 03:22:42]ℹ️ ❓ 规则未命中（dev.idroid.panel）：35 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×35 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"dev.idroid.panel.MainActivity","windowStartMs":1798052290191,"scans":35,"statuses":{"not_matched":35},"groups":["订阅667·开屏广告-全局","订阅667·更新提示-全局","…
- [12-24 03:22:42]ℹ️ ❓ 规则未命中（com.coolapk.market）：128 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×128 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.coolapk.market.view.main.MainActivity","windowStartMs":1798052347599,"scans":128,"statuses":{"not_matched":128},"groups":["订阅667·开屏广告"],"samp…
- [12-24 03:22:42]ℹ️ ❓ 规则未命中（com.drealab.themekit）：39 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · query_child_unavailable×7 · not_matched×27 · MatchTimeout×5 · 样本[规则2] ——上传日志可帮我们补规则 {"activityId":"com.drealab.thememanager.MainActivity","windowStartMs":1798052778403,"scans":39,"statuses":{"query_child_unavailable":7,"not_matched":27,"MatchTi…
- [12-24 03:22:42]ℹ️ ❓ 规则未命中（com.larus.nova）：728 轮评估未命中（节流汇总：7 窗口同款 · 自 1798052936541） · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×650 · node_unavailable×58 · MatchTimeout×20 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.larus.home.impl.MainActivity","windowStartMs":1798052936541,"scans":728,"statuses":{"not_matched":650,"node_unavailable":58,"MatchTimeout":20…

## 4. 异常与失败
- [12-24 02:52:01] 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := false，与首页「暂停防护」按钮语义一致）
- [12-24 02:54:00] 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := true，与首页「暂停防护」按钮语义一致）
- [12-24 02:58:07] 🔁 点击后广告疑似仍在（com.coolapk.market · 开屏广告 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E1-2obo8 ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-24 02:58:07] 🔁 点击后广告疑似仍在（com.coolapk.market · 开屏广告 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E2-2obpq ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- 上次崩溃堆栈: 无

## 5. 统计摘要
- 详细窗口(120 条内): 执行动作 2 · 动作失败 0 · 匹配未命中汇总 16 · 记录共 71 条
- 失败原因链: 规则未参与评估 9 · 点击后广告疑似仍在 2 · 引擎闸门拦截 19
- 跳过结果链: 已确认广告消失 0 · 结果未确认 2（eventId 关联动作行）
- 匹配性能窗口(最近样本): 事件→动作 0/0(n=2) · 事件→首扫 14/801(n=64) · 动作API耗时 3/3(n=2)（p50/p95, ms）
- 检出通道窗口: 命中 n=2〔event 2〕｜地板补偿派发 681 次
- 应用触发榜: 酷安(com.coolapk.market) 2 次（动作执行口径，非确认跳过）

## 6. 日志说明
- 采集范围: 详细引擎日志表(上限 1200 条,本次取最近 120 条) + 触发记录表(上限 500 条,本次取 30 条) + 崩溃存档(≤20 份,非删除式读取)
- 统计口径: 「进程本次启动」计数为本次进程生命周期累计;「窗口」指本次上传所取日志条数范围;能耗口径与 7.15.14 一致(系数估算,非实测)
- 失败诊断链: 规则未参与评估(停用/不兼容/版本门槛/页面不适用) · 规则未命中(含首个未命中样本) · 动作失败(细分节点不可见/拒绝点击/手势缺失) · 点击后广告疑似仍在(代理信号) · 引擎闸门拦截
- 跳过结果状态机(v8.1.1): 动作成功后 8s 观察窗内——同规则不再命中或页面切换 → splash_dismissed；无后续证据 → result_unknown；同规则再次命中 → action_no_effect 链。同一 eventId 贯穿动作行与结果行
- 性能口径: p50/p95 为最近 64 个样本的分布，事件→动作为「事件到达→动作完成」粗口径（含排队），扫描→命中为单轮扫描内首个命中耗时
- 口径说明(v8.1.8): 「执行动作/触发/累计触发」= 动作执行成功，不等于广告确认消失；只有「已确认广告消失」才是确认口径（动作行与结果行经 eventId 关联）
- 脱敏说明: 手机号/身份证/邮箱/IPv4 在提交前后双层脱敏;屏幕内容不会上传;订阅与规则数据仅含包名/类名/选择器文本
