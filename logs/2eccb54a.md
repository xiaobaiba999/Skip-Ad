<!-- skip-ad-record:{"schema":2,"type":"engine-log","device":"2eccb54a","model":"OnePlus PJA110","android":"16","sdk":36,"ver":"2.1.20","code":91500,"ch":"72小时自动","at":"2026-12-23T02:40:04Z"} -->

## 0. 批次历史（本设备上传事务日志，最近 1 次）
| 时间 | 版本 | 动作 | 确认消失 | 未命中 | 失败 |
|---|---|---|---|---|---|
| 2026-12-23 10:40 | v2.1.20 | 3 | 0 | 22 | 0 |

## 1. 基本环境
- 应用: 开屏卫士 v2.1.20 (91500) · 通道 gkd
- 设备: OnePlus PJA110 (OP5943L1), Android 16 (SDK 36)
- 上传设备号: 2eccb54a（安装内稳定随机标识，用于日志归并关联，非硬件标识）
- 引擎状态: 无障碍服务运行中
- 上传时前台应用: 
- 进程本次启动: 无障碍事件 2255 · 规则扫描 545 · 拦截总数(累计) 3
- 上传通道: 72小时自动
- 能耗估算: 888 µWh（事件 2255×0.22 + 扫描 545×0.72，系数估算非实测）

## 2. 最新触发记录（最多 30 条）
- [12-23 10:22:51] ⚡ 执行动作（WorkBuddy · 开屏广告-全局 · 规则）：clickCenter · 成功 {"kind":"action_performed","message":"⚡ 执行动作（WorkBuddy · 开屏广告-全局 · 规则）：clickCenter · 成功","actionType":"clickCenter","result":true,"durationMs":112,"subsId":667,… · ❔结果未确认
- [12-23 10:22:50] ⚡ 执行动作（WorkBuddy · 开屏广告-全局 · 规则）：clickNode · 成功 {"kind":"action_performed","message":"⚡ 执行动作（WorkBuddy · 开屏广告-全局 · 规则）：clickNode · 成功","actionType":"clickNode","result":true,"durationMs":4,"subsId":667,"subsV… · 🔁点击后广告疑似仍在
- [12-23 10:15:51] ⚡ 执行动作（迅雷 · 开屏广告 · 规则）：clickNode · 成功 {"kind":"action_performed","message":"⚡ 执行动作（迅雷 · 开屏广告 · 规则）：clickNode · 成功","actionType":"clickNode","result":true,"durationMs":51,"subsId":667,"subsVersion":6… · ❔结果未确认

## 3. 详细执行记录（引擎日志最近 120 条，时间正序；表内保留最近 1200 条）
- [12-23 10:10:05]ℹ️ 🧩 内嵌订阅已启用：id667的GKD订阅🚀（id=667 · 1014 款应用）
- [12-23 10:10:05]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-23 10:10:05]ℹ️ 📦 厂商预装应用补充规则已合入本地订阅（批次 v6）：新增 9 款：com.hihonor.cloudmusic、com.hihonor.youku.video、com.hihonor.health、cn.longniu.pages、com.chuange.youjia、com.yxl.medicinemanager、com.zhaopin.social、com.douban.frodo、com
- [12-23 10:10:05]ℹ️ 🛡️ 豆瓣开屏误触治理（#2237）：上游订阅坐标点击组已默认停用，官方安全规则（文本/控件面，无坐标）已合入本地订阅——需要坐标兜底可在订阅页按应用重开
- [12-23 10:10:05]ℹ️ 🛡️ 微信朋友圈误触治理（#2302）：上游订阅朋友圈规则组已默认停用（头像启发式坐标 + 任意页返回键 = 误触源），官方精准版已合入本地订阅（默认关：文字/结构点击 + 隐藏广告标记坐标限 3 次 + 返回键只救广告落地页）——需要朋友圈广告跳过的请在订阅页开启官方组
- [12-23 10:10:09]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-23 10:10:17]ℹ️ 🔔 发现新版本 v2.1.49（顶部横幅已提示，下载见「版本」页）
- [12-23 10:15:01]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-23 10:15:01]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-23 10:15:43]ℹ️ 🧱 规则未参与评估（com.xunlei.downloadprovider）：已停用组[分段广告/全屏广告/更新提示 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告","全屏广告","更新提示","局部广告-卡片广告","权限提示-通知权限"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-23 10:15:51]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.xunlei.downloadprovider）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 10:15:51]ℹ️ ⚡ 执行动作（迅雷 · 开屏广告 · 规则）：clickNode · 成功 {"kind":"action_performed","message":"⚡ 执行动作（迅雷 · 开屏广告 · 规则）：clickNode · 成功","actionType":"clickNode","result":true,"durationMs":51,"subsId":667,"subsVersion":6…
- [12-23 10:16:14]ℹ️ ❔ 跳过结果未确认（com.xunlei.downloadprovider · 开屏广告 · 规则）：观察窗内无后续评估证据（页面可能已切换但无规则活动）· E1-6ts31 {"eventId":"E1-6ts31","appId":"com.xunlei.downloadprovider","activityId":"com.xunlei.downloadprovider.launch.LaunchActivity","groupName":"开屏广告","ruleName":"","e…
- [12-23 10:16:14]ℹ️ 🧭 应用暂无规则（com.android.permissioncontroller）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-23 10:16:14]ℹ️ 🧱 规则未参与评估（com.android.permissioncontroller）：已停用组[权限提示-定位权限/权限提示-vivo-指定媒体内容] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["权限提示-定位权限","权限提示-vivo-指定媒体内容"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-23 10:16:22]ℹ️ ❓ 规则未命中（com.tencent.workbuddy.app）：120 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×101 · node_unavailable×19 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.tencent.workbuddy.app.MainActivity","windowStartMs":1797992174140,"scans":120,"statuses":{"not_matched":101,"node_unavailable":19},"groups":[…
- [12-23 10:16:28]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.workbuddy.app）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 10:17:15]ℹ️ ❓ 规则未命中（com.tencent.workbuddy.app）：60 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×40 · node_unavailable×15 · MatchTimeout×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.tencent.workbuddy.app.MainActivity","windowStartMs":1797992182648,"scans":60,"statuses":{"not_matched":40,"node_unavailable":15,"MatchTimeout…
- [12-23 10:17:23]ℹ️ ❓ 规则未命中（com.tencent.workbuddy.app）：130 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×108 · node_unavailable×22 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.tencent.workbuddy.app.MainActivity","windowStartMs":1797992235022,"scans":130,"statuses":{"not_matched":108,"node_unavailable":22},"groups":[…
- [12-23 10:17:29]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.workbuddy.app）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 10:18:12]ℹ️ 🧱 规则未参与评估（com.kuaishou.nebula）：已停用组[全屏广告-朋友推荐弹窗/全屏广告/全屏广告-个人主页弹窗 等10组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告-朋友推荐弹窗","全屏广告","全屏广告-个人主页弹窗","分段广告-悬浮广告","评价提示","功能类-刷到推广视频时[上滑]","局部广告-用户资料页广告","功能类-刷到直播时[上滑]","权限提示-通讯录权限","…
- [12-23 10:18:21]ℹ️ ❓ 规则未命中（com.kuaishou.nebula）：97 轮评估未命中 · 组[订阅667·开屏广告 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×97 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.plugin.search.SearchActivity","windowStartMs":1797992292504,"scans":97,"statuses":{"not_matched":97},"groups":["订阅667·开屏广告","订阅667·更新提…
- [12-23 10:18:25]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.kuaishou.nebula）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 10:19:33]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.workbuddy.app）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 10:20:33]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.workbuddy.app）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 10:21:33]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.workbuddy.app）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 10:22:20]ℹ️ ❓ 规则未命中（com.kuaishou.nebula）：16 轮评估未命中 · 组[订阅667·更新提示-全局 / 订阅667·青少年模式-全局 / 订阅667·开屏广告] · not_matched×11 · node_unavailable×2 · MatchTimeout×3 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1797992301001,"scans":16,"statuses":{"not_matched":11,"node_unavailable":2,"MatchTimeout":3},"gr…
- [12-23 10:22:28]ℹ️ ❓ 规则未命中（com.kuaishou.nebula）：101 轮评估未命中 · 组[订阅667·开屏广告 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×96 · node_unavailable×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1797992540432,"scans":101,"statuses":{"not_matched":96,"node_unavailable":5},"groups":["订阅667·开屏…
- [12-23 10:22:30]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.kuaishou.nebula）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 10:22:50]ℹ️ ⚡ 执行动作（WorkBuddy · 开屏广告-全局 · 规则）：clickNode · 成功 {"kind":"action_performed","message":"⚡ 执行动作（WorkBuddy · 开屏广告-全局 · 规则）：clickNode · 成功","actionType":"clickNode","result":true,"durationMs":4,"subsId":667,"subsV…
- [12-23 10:22:50]⚠️ 🔁 点击后广告疑似仍在（com.tencent.workbuddy.app · 开屏广告-全局 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E2-72r3w ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-23 10:22:51]ℹ️ ⚡ 执行动作（WorkBuddy · 开屏广告-全局 · 规则）：clickCenter · 成功 {"kind":"action_performed","message":"⚡ 执行动作（WorkBuddy · 开屏广告-全局 · 规则）：clickCenter · 成功","actionType":"clickCenter","result":true,"durationMs":112,"subsId":667,…
- [12-23 10:22:59]ℹ️ ❔ 跳过结果未确认（com.tencent.workbuddy.app · 开屏广告-全局 · 规则）：观察窗内无后续评估证据（页面可能已切换但无规则活动）· E3-72s1j {"eventId":"E3-72s1j","appId":"com.tencent.workbuddy.app","activityId":"com.tencent.workbuddy.app.MainActivity","groupName":"开屏广告-全局","ruleName":"","evidence":"…
- [12-23 10:23:00]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.workbuddy.app）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 10:23:33]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.kuaishou.nebula）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 10:23:59]ℹ️ ❓ 规则未命中（com.tencent.workbuddy.app）：134 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×104 · node_unavailable×30 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.tencent.workbuddy.app.MainActivity","windowStartMs":1797992631293,"scans":134,"statuses":{"not_matched":104,"node_unavailable":30},"groups":[…
- [12-23 10:24:01]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.workbuddy.app）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 10:25:02]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.workbuddy.app）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 10:26:02]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.workbuddy.app）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 10:26:53]ℹ️ ❓ 规则未命中（com.heytap.browser）：78 轮评估未命中 · 组[订阅667·开屏广告-全局] · not_matched×75 · node_unavailable×3 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.android.browser.BrowserActivity","windowStartMs":1797992805085,"scans":78,"statuses":{"not_matched":75,"node_unavailable":3},"groups":["订阅667…
- [12-23 10:26:58]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.heytap.browser）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 10:27:00]ℹ️ ❓ 规则未命中（com.dsmod.deepseek）：88 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×83 · node_unavailable×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.deepseek.chat.MainActivity","windowStartMs":1797992799451,"scans":88,"statuses":{"not_matched":83,"node_unavailable":5},"groups":["订阅667·开屏广告…
- [12-23 10:27:09]ℹ️ ❓ 规则未命中（com.dsmod.deepseek）：147 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×138 · node_unavailable×9 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.deepseek.chat.MainActivity","windowStartMs":1797992820839,"scans":147,"statuses":{"not_matched":138,"node_unavailable":9},"groups":["订阅667·开屏…
- [12-23 10:27:14]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.dsmod.deepseek）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 10:28:15]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.dsmod.deepseek）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 10:29:15]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.dsmod.deepseek）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 10:30:15]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.dsmod.deepseek）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 10:31:22]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.dsmod.deepseek）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 10:32:26]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.dsmod.deepseek）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 10:33:27]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.dsmod.deepseek）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 10:34:26]ℹ️ ❓ 规则未命中（com.heytap.browser）：12 轮评估未命中 · 组[订阅667·开屏广告-全局] · not_matched×9 · MatchTimeout×3 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.android.browser.BrowserActivity","windowStartMs":1797992813730,"scans":12,"statuses":{"not_matched":9,"MatchTimeout":3},"groups":["订阅667·开屏广告…
- [12-23 10:34:35]ℹ️ ❓ 规则未命中（com.heytap.browser）：78 轮评估未命中 · 组[订阅667·开屏广告-全局] · query_child_unavailable×4 · not_matched×71 · node_unavailable×3 · 样本[规则2] ——上传日志可帮我们补规则 {"activityId":"com.android.browser.BrowserActivity","windowStartMs":1797993266846,"scans":78,"statuses":{"query_child_unavailable":4,"not_matched":71,"node_unav…
- [12-23 10:34:39]ℹ️ ❓ 规则未命中（com.dsmod.deepseek）：50 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×33 · node_unavailable×5 · MatchTimeout×12 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.deepseek.chat.MainActivity","windowStartMs":1797992829250,"scans":50,"statuses":{"not_matched":33,"node_unavailable":5,"MatchTimeout":12},"gr…
- [12-23 10:35:01]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.dsmod.deepseek）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 10:35:17]ℹ️ ❓ 规则未命中（com.heytap.browser）：9 轮评估未命中 · 组[订阅667·开屏广告-全局] · not_matched×7 · MatchTimeout×2 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.android.browser.BrowserActivity","windowStartMs":1797993275176,"scans":9,"statuses":{"not_matched":7,"MatchTimeout":2},"groups":["订阅667·开屏广告-…
- [12-23 10:36:04]ℹ️ 🧱 规则未参与评估（com.tencent.mm）：已停用组[分段广告-朋友圈广告/分段广告-朋友圈广告/功能类-微信设备快捷登录 等46组] · 当前页面(LauncherUI)不适用规则 2 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-朋友圈广告","分段广告-朋友圈广告","功能类-微信设备快捷登录","功能类-自动授权登录","功能类-微信读书网页版扫码登录自动授权","功能类-自动领取红包","功能类-自动[关闭]已抢完的红包","功能类-自动[选…
- [12-23 10:38:53]ℹ️ ❓ 规则未命中（com.heytap.browser）：3 轮评估未命中 · 组[订阅667·开屏广告-全局] · not_matched×3 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.android.browser.BrowserActivity","windowStartMs":1797993317028,"scans":3,"statuses":{"not_matched":3},"groups":["订阅667·开屏广告-全局"],"sampleRule"…
- [12-23 10:39:01]ℹ️ ❓ 规则未命中（com.heytap.browser）：71 轮评估未命中 · 组[订阅667·开屏广告-全局] · not_matched×51 · query_child_unavailable×20 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.android.browser.BrowserActivity","windowStartMs":1797993533621,"scans":71,"statuses":{"not_matched":51,"query_child_unavailable":20},"groups"…
- [12-23 10:39:07]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.heytap.browser）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 10:40:04]ℹ️ ❓ 规则未命中（com.coloros.smartsidebar）：14 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×14 · 样本[规则0] ——上传日志可帮我们补规则 {"windowStartMs":1797992290469,"scans":14,"statuses":{"not_matched":14},"groups":["订阅667·开屏广告-全局","订阅667·更新提示-全局","订阅667·青少年模式-全局"],"sampleRule":"规则0","sampleSe…
- [12-23 10:40:04]ℹ️ ❓ 规则未命中（com.kuaishou.nebula）：126 轮评估未命中（节流汇总：3 窗口同款 · 自 1797992548893） · 组[订阅667·更新提示-全局 / 订阅667·青少年模式-全局 / 订阅667·开屏广告] · node_unavailable×10 · not_matched×112 · MatchTimeout×4 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1797992548893,"scans":126,"statuses":{"node_unavailable":10,"not_matched":112,"MatchTimeout":4},…
- [12-23 10:40:04]ℹ️ ❓ 规则未命中（com.tencent.workbuddy.app）：21 轮评估未命中 · 组[订阅667·青少年模式-全局 / 订阅667·开屏广告-全局 / 订阅667·更新提示-全局] · not_matched×16 · MatchTimeout×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.tencent.workbuddy.app.MainActivity","windowStartMs":1797992639337,"scans":21,"statuses":{"not_matched":16,"MatchTimeout":5},"groups":["订阅667·…
- [12-23 10:40:04]ℹ️ ❓ 规则未命中（com.vmos.plus）：65 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×60 · node_unavailable×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.vmos.plus.MainActivity","windowStartMs":1797992784521,"scans":65,"statuses":{"not_matched":60,"node_unavailable":5},"groups":["订阅667·开屏广告-全局"…
- [12-23 10:40:04]ℹ️ ❓ 规则未命中（com.dsmod.deepseek）：88 轮评估未命中（节流汇总：3 窗口同款 · 自 1797993279953） · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×83 · node_unavailable×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.deepseek.chat.MainActivity","windowStartMs":1797993279953,"scans":88,"statuses":{"not_matched":83,"node_unavailable":5},"groups":["订阅667·开屏广告…
- [12-23 10:40:04]ℹ️ ❓ 规则未命中（com.heytap.browser）：15 轮评估未命中（节流汇总：1 窗口同款 · 自 1797993541769） · 组[订阅667·开屏广告-全局] · not_matched×8 · query_child_unavailable×2 · MatchTimeout×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.android.browser.BrowserActivity","windowStartMs":1797993541769,"scans":15,"statuses":{"not_matched":8,"query_child_unavailable":2,"MatchTimeo…

## 4. 异常与失败
- [12-23 10:22:50] 🔁 点击后广告疑似仍在（com.tencent.workbuddy.app · 开屏广告-全局 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E2-72r3w ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- 上次崩溃堆栈: 无

## 5. 统计摘要
- 详细窗口(120 条内): 执行动作 3 · 动作失败 0 · 匹配未命中汇总 22 · 记录共 65 条
- 失败原因链: 规则未参与评估 6 · 点击后广告疑似仍在 1 · 引擎闸门拦截 23
- 跳过结果链: 已确认广告消失 0 · 结果未确认 2（eventId 关联动作行）
- 匹配性能窗口(最近样本): 事件→动作 39/39(n=3) · 动作API耗时 51/51(n=3)（p50/p95, ms）
- 应用触发榜: WorkBuddy(com.tencent.workbuddy.app) 2 次（动作执行口径，非确认跳过）
- 应用触发榜: 迅雷(com.xunlei.downloadprovider) 1 次（动作执行口径，非确认跳过）

## 6. 日志说明
- 采集范围: 详细引擎日志表(上限 1200 条,本次取最近 120 条) + 触发记录表(上限 500 条,本次取 30 条) + 崩溃存档(≤20 份,非删除式读取)
- 统计口径: 「进程本次启动」计数为本次进程生命周期累计;「窗口」指本次上传所取日志条数范围;能耗口径与 7.15.14 一致(系数估算,非实测)
- 失败诊断链: 规则未参与评估(停用/不兼容/版本门槛/页面不适用) · 规则未命中(含首个未命中样本) · 动作失败(细分节点不可见/拒绝点击/手势缺失) · 点击后广告疑似仍在(代理信号) · 引擎闸门拦截
- 跳过结果状态机(v8.1.1): 动作成功后 8s 观察窗内——同规则不再命中或页面切换 → splash_dismissed；无后续证据 → result_unknown；同规则再次命中 → action_no_effect 链。同一 eventId 贯穿动作行与结果行
- 性能口径: p50/p95 为最近 64 个样本的分布，事件→动作为「事件到达→动作完成」粗口径（含排队），扫描→命中为单轮扫描内首个命中耗时
- 口径说明(v8.1.8): 「执行动作/触发/累计触发」= 动作执行成功，不等于广告确认消失；只有「已确认广告消失」才是确认口径（动作行与结果行经 eventId 关联）
- 脱敏说明: 手机号/身份证/邮箱/IPv4 在提交前后双层脱敏;屏幕内容不会上传;订阅与规则数据仅含包名/类名/选择器文本
