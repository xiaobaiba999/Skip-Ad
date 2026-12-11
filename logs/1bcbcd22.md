<!-- skip-ad-record:{"schema":2,"type":"engine-log","device":"1bcbcd22","model":"Xiaomi 24031PN0DC","android":"14","sdk":34,"ver":"2.1.32","code":96300,"ch":"72小时自动","at":"2026-12-11T22:09:12Z"} -->

## 0. 批次历史（本设备上传事务日志，最近 1 次）
| 时间 | 版本 | 动作 | 确认消失 | 未命中 | 失败 |
|---|---|---|---|---|---|
| 2026-12-12 06:09 | v2.1.32 | 6 | 4 | 15 | 0 |

## 1. 基本环境
- 应用: 开屏卫士 v2.1.32 (96300) · 通道 gkd
- 设备: Xiaomi 24031PN0DC (aurora), Android 14 (SDK 34)
- 上传设备号: 1bcbcd22（安装内稳定随机标识，用于日志归并关联，非硬件标识）
- 引擎状态: 无障碍服务运行中
- 上传时前台应用: 
- 进程本次启动: 无障碍事件 3109 · 规则扫描 414 · 拦截总数(累计) 6
- 上传通道: 72小时自动
- 能耗估算: 981 µWh（事件 3109×0.22 + 扫描 414×0.72，系数估算非实测）

## 2. 最新触发记录（最多 30 条）
- [12-12 05:58:02] ⚡ 执行动作（快手极速版 · 开屏广告 · 规则）：clickNode · 成功 {"kind":"action_performed","message":"⚡ 执行动作（快手极速版 · 开屏广告 · 规则）：clickNode · 成功","actionType":"clickNode","result":true,"durationMs":61,"subsId":667,"subsVersion… · ✅已确认广告消失
- [12-12 05:44:02] ⚡ 执行动作（拼多多 · 开屏广告 · 规则）：clickNode · 成功 {"kind":"action_performed","message":"⚡ 执行动作（拼多多 · 开屏广告 · 规则）：clickNode · 成功","actionType":"clickNode","result":true,"durationMs":11,"subsId":667,"subsVersion":… · ❔结果未确认
- [12-12 05:41:54] ⚡ 执行动作（十六番旅行 · 开屏广告-全局 · 规则）：clickNode · 成功 {"kind":"action_performed","message":"⚡ 执行动作（十六番旅行 · 开屏广告-全局 · 规则）：clickNode · 成功","actionType":"clickNode","result":true,"durationMs":8,"subsId":667,"subsVersi… · 🔁点击后广告疑似仍在
- [12-12 05:41:13] ⚡ 执行动作（酷安 · 开屏广告 · 规则）：clickCenter · 成功 {"kind":"action_performed","message":"⚡ 执行动作（酷安 · 开屏广告 · 规则）：clickCenter · 成功","actionType":"clickCenter","result":true,"durationMs":106,"subsId":667,"subsVersi… · ✅已确认广告消失
- [12-12 05:40:38] ⚡ 执行动作（哔哩哔哩 · 开屏广告 · 规则）：clickNode · 成功 {"kind":"action_performed","message":"⚡ 执行动作（哔哩哔哩 · 开屏广告 · 规则）：clickNode · 成功","actionType":"clickNode","result":true,"durationMs":39,"subsId":667,"subsVersion"… · 🔁点击后广告疑似仍在
- [12-12 05:39:57] ⚡ 执行动作（systemAdSolution · 开屏广告-全局 · 规则）：clickNode · 成功 {"kind":"action_performed","message":"⚡ 执行动作（systemAdSolution · 开屏广告-全局 · 规则）：clickNode · 成功","actionType":"clickNode","result":true,"durationMs":15,"subsId":66… · ❔结果未确认

## 3. 详细执行记录（引擎日志最近 120 条，时间正序；表内保留最近 1200 条）
- [12-12 05:30:19]ℹ️ 🧩 内嵌订阅已启用：id667的GKD订阅🚀（id=667 · 1013 款应用）
- [12-12 05:30:19]ℹ️ 🧩 内嵌订阅已启用：奥怪的GKD订阅（id=86 · 72 款应用）
- [12-12 05:30:19]ℹ️ 🧩 内嵌订阅已启用：甘霖的GKD订阅（id=233 · 610 款应用）
- [12-12 05:30:19]ℹ️ 🧩 规则源就绪：3 个内嵌订阅已启用，规则引擎进入监听
- [12-12 05:30:20]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-12 05:31:20]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-12 05:31:20]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-12 05:31:21]ℹ️ 🧭 应用暂无规则（android）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-12 05:32:17]ℹ️ 🧭 应用暂无规则（com.miui.powerkeeper）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-12 05:32:29]ℹ️ 🧭 应用暂无规则（com.miui.securitycenter）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-12 05:32:29]ℹ️ 🧱 规则未参与评估（com.miui.securitycenter）：已停用组[功能类-USB安装应用,自动点击[继续安装]/功能类-禁止获取定位/功能类-使用返回退出时直接点击[退出] 等17组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-USB安装应用,自动点击[继续安装]","功能类-禁止获取定位","功能类-使用返回退出时直接点击[退出]","功能类-电量已低于20%","功能类-高敏感权限自动确定","功能类-应用信息页-自启动提示","功能类-自动允…
- [12-12 05:36:34]ℹ️ 🧭 应用暂无规则（com.android.browser）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-12 05:36:34]ℹ️ 🧱 规则未参与评估（com.android.browser）：已停用组[局部广告-关闭[个性推荐开启提示]/分段广告-主页信息流广告/局部广告-搜索结果页底部必应推荐卡片 等6组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["局部广告-关闭[个性推荐开启提示]","分段广告-主页信息流广告","局部广告-搜索结果页底部必应推荐卡片","分段广告-小说阅读页面广告","全屏广告-关闭[个性推荐开启提示]","局部广告-主页信息流广告"],"versionF…
- [12-12 05:38:04]ℹ️ 🧭 应用暂无规则（com.xiaomi.market）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-12 05:38:04]ℹ️ 🧱 规则未参与评估（com.xiaomi.market）：已停用组[全屏广告-弹窗广告/局部广告-卡片广告/功能类-忽略升级 等18组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告-弹窗广告","局部广告-卡片广告","功能类-忽略升级","权限提示-通知权限","局部广告-个性化推荐卡片","功能类-自动点击[查看全部升级]","功能类-移动数据更新弹窗点击继续","功能类-[安装新版本需要关闭应用…
- [12-12 05:38:19]ℹ️ ❓ 规则未命中（com.miui.packageinstaller）：267 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅86·开屏广告 / 订阅233·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅233·青少年模式-全局 / 订阅667·青少年模式-全局 / 订阅233·更新提示-全局] · not_matched×264 · MatchDelay×3 · 样本[规则0 {"windowStartMs":1797025091151,"scans":267,"statuses":{"not_matched":264,"MatchDelay":3},"groups":["订阅667·开屏广告-全局","订阅86·开屏广告","订阅233·开屏广告-全局","订阅667·更新提示-全局","…
- [12-12 05:38:28]ℹ️ ❓ 规则未命中（com.miui.packageinstaller）：169 轮评估未命中 · 组[订阅86·开屏广告 / 订阅233·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅233·青少年模式-全局 / 订阅667·青少年模式-全局 / 订阅233·更新提示-全局 / 订阅667·开屏广告-全局] · not_matched×75 · MatchTimeout×94 · 样本[兜 {"windowStartMs":1797025099154,"scans":169,"statuses":{"not_matched":75,"MatchTimeout":94},"groups":["订阅86·开屏广告","订阅233·开屏广告-全局","订阅667·更新提示-全局","订阅233·青少年模式-全局…
- [12-12 05:38:36]ℹ️ ❓ 规则未命中（com.miui.packageinstaller）：96 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅86·开屏广告 / 订阅233·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅233·青少年模式-全局 / 订阅667·青少年模式-全局 / 订阅233·更新提示-全局] · MatchTimeout×80 · not_matched×16 · 样本[规则 {"windowStartMs":1797025108016,"scans":96,"statuses":{"MatchTimeout":80,"not_matched":16},"groups":["订阅667·开屏广告-全局","订阅86·开屏广告","订阅233·开屏广告-全局","订阅667·更新提示-全局",…
- [12-12 05:38:55]ℹ️ 🧱 规则未参与评估（com.android.providers.downloads.ui）：已停用组[更新提示/更新提示] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["更新提示","更新提示"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-12 05:39:04]ℹ️ ❓ 规则未命中（com.miui.packageinstaller）：36 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅86·开屏广告 / 订阅233·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅233·青少年模式-全局 / 订阅667·青少年模式-全局 / 订阅233·更新提示-全局] · MatchTimeout×30 · not_matched×6 · 样本[规则0 {"windowStartMs":1797025116026,"scans":36,"statuses":{"MatchTimeout":30,"not_matched":6},"groups":["订阅667·开屏广告-全局","订阅86·开屏广告","订阅233·开屏广告-全局","订阅667·更新提示-全局","…
- [12-12 05:39:12]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-12 05:39:12]ℹ️ 🧩 本地订阅已自动启用（官方补充规则与自定义规则的载体——修复 v2.1.1 起默认关闭从未生效的缺陷）
- [12-12 05:39:12]ℹ️ 🧹 已自动移除内嵌订阅 #233（订阅择优收敛：该源约两个月未更新且日志实证评估负载最高、跳过产出最低，v8.1.8 起卫士最多保留两个订阅源。如仍需要可在订阅页手动重新添加）
- [12-12 05:39:12]ℹ️ 🧹 已自动移除内嵌订阅 #86（订阅择优收敛：该源约两个月未更新且日志实证评估负载最高、跳过产出最低，v8.1.8 起卫士最多保留两个订阅源。如仍需要可在订阅页手动重新添加）
- [12-12 05:39:12]ℹ️ 🧭 内嵌订阅更新通道迁移（id=667）：历史通道在大陆部分运营商网络不可达（订阅更新失败多设备实测），已切换至大陆可达通道——下次订阅更新生效
- [12-12 05:39:12]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-12 05:39:13]ℹ️ 📦 厂商预装应用补充规则已合入本地订阅（批次 v6）：新增 9 款：com.hihonor.cloudmusic、com.hihonor.youku.video、com.hihonor.health、cn.longniu.pages、com.chuange.youjia、com.yxl.medicinemanager、com.zhaopin.social、com.douban.frodo、com
- [12-12 05:39:13]ℹ️ 🛡️ 豆瓣开屏误触治理（#2237）：上游订阅坐标点击组已默认停用，官方安全规则（文本/控件面，无坐标）已合入本地订阅——需要坐标兜底可在订阅页按应用重开
- [12-12 05:39:13]ℹ️ 🛡️ 微信朋友圈误触治理（#2302）：上游订阅朋友圈规则组已默认停用（头像启发式坐标 + 任意页返回键 = 误触源），官方精准版已合入本地订阅（默认关：文字/结构点击 + 隐藏广告标记坐标限 3 次 + 返回键只救广告落地页）——需要朋友圈广告跳过的请在订阅页开启官方组
- [12-12 05:39:47]ℹ️ 🧱 规则未参与评估（com.android.providers.downloads.ui）：已停用组[更新提示] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["更新提示"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-12 05:39:48]ℹ️ 🧭 应用暂无规则（com.android.browser）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-12 05:39:48]ℹ️ 🧱 规则未参与评估（com.android.browser）：已停用组[局部广告-关闭[个性推荐开启提示]/分段广告-主页信息流广告/局部广告-搜索结果页底部必应推荐卡片 等4组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["局部广告-关闭[个性推荐开启提示]","分段广告-主页信息流广告","局部广告-搜索结果页底部必应推荐卡片","分段广告-小说阅读页面广告"],"versionFilteredRules":0,"activityFilteredRu…
- [12-12 05:39:57]ℹ️ ⚡ 执行动作（systemAdSolution · 开屏广告-全局 · 规则）：clickNode · 成功 {"kind":"action_performed","message":"⚡ 执行动作（systemAdSolution · 开屏广告-全局 · 规则）：clickNode · 成功","actionType":"clickNode","result":true,"durationMs":15,"subsId":66…
- [12-12 05:40:27]ℹ️ 🧱 规则未参与评估（com.dianping.v1）：已停用组[全屏广告-主页推荐关注弹窗/权限提示-通知权限/局部广告-关闭[签到开红包] 等6组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告-主页推荐关注弹窗","权限提示-通知权限","局部广告-关闭[签到开红包]","全屏广告-弹窗广告","分段广告-推荐页卡片广告","功能类-选择地图时自动点击[更多]"],"versionFilteredRules":0…
- [12-12 05:40:28]ℹ️ ❔ 跳过结果未确认（com.miui.systemAdSolution · 开屏广告-全局 · 规则）：观察窗内无后续评估证据（页面可能已切换但无规则活动）· E1-hgb0 {"eventId":"E1-hgb0","appId":"com.miui.systemAdSolution","groupName":"开屏广告-全局","ruleName":"","evidence":"none","successAt":1797025197260,"settleAt":179702522829…
- [12-12 05:40:37]ℹ️ 🧱 规则未参与评估（tv.danmaku.bili）：已停用组[局部广告-评论区顶部公告横幅/分段广告-动态推荐卡片广告/功能类-自动[展开]视频简介 等35组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["局部广告-评论区顶部公告横幅","分段广告-动态推荐卡片广告","功能类-自动[展开]视频简介","功能类-自动[关闭]弹幕","更新提示","局部广告-视频页广告","局部广告-直播间悬浮窗广告","权限提示-通知权限","分段广…
- [12-12 05:40:38]ℹ️ ⚡ 执行动作（哔哩哔哩 · 开屏广告 · 规则）：clickNode · 成功 {"kind":"action_performed","message":"⚡ 执行动作（哔哩哔哩 · 开屏广告 · 规则）：clickNode · 成功","actionType":"clickNode","result":true,"durationMs":39,"subsId":667,"subsVersion"…
- [12-12 05:40:38]⚠️ 🔁 点击后广告疑似仍在（tv.danmaku.bili · 开屏广告 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E2-ibzl ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-12 05:40:57]ℹ️ 🧱 规则未参与评估（com.autonavi.minimap）：已停用组[更新提示/功能类-截屏分享/局部广告-首页上方消息提醒 等8组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["更新提示","功能类-截屏分享","局部广告-首页上方消息提醒","局部广告-首页签到卡片","局部广告-卡片广告","全屏广告","功能类-一键点亮角落","权限提示-授权蓝牙"],"versionFilteredRules":0…
- [12-12 05:40:57]ℹ️ ✅ 跳过结果确认（tv.danmaku.bili · 开屏广告 · 规则）：目标消失(同页规则不再命中) · 19534ms 内取得证据 · E2-ibzl {"eventId":"E2-ibzl","appId":"tv.danmaku.bili","activityId":"tv.danmaku.bili.MainActivityV2","groupName":"开屏广告","ruleName":"","evidence":"目标消失(同页规则不再命中)","succe…
- [12-12 05:41:10]ℹ️ 🧱 规则未参与评估（com.coolapk.market）：已停用组[分段广告-信息流广告/更新提示/权限提示-通知权限 等7组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-信息流广告","更新提示","权限提示-通知权限","局部广告-[大家还下载了]应用推荐","局部广告-信息流广告","功能类-自动保存原图","功能类-消息已读自动[确定]"],"versionFilteredRules…
- [12-12 05:41:13]ℹ️ ⚡ 执行动作（酷安 · 开屏广告 · 规则）：clickCenter · 成功 {"kind":"action_performed","message":"⚡ 执行动作（酷安 · 开屏广告 · 规则）：clickCenter · 成功","actionType":"clickCenter","result":true,"durationMs":106,"subsId":667,"subsVersi…
- [12-12 05:41:27]ℹ️ 🧱 规则未参与评估（com.cubic.autohome）：已停用组[全屏广告-弹窗广告/局部广告] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告-弹窗广告","局部广告"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-12 05:41:28]ℹ️ ✅ 跳过结果确认（com.coolapk.market · 开屏广告 · 规则）：目标消失(同页规则不再命中) · 14651ms 内取得证据 · E3-j39c {"eventId":"E3-j39c","appId":"com.coolapk.market","activityId":"com.coolapk.market.view.main.MainActivity","groupName":"开屏广告","ruleName":"","evidence":"目标消失(同页规…
- [12-12 05:41:36]ℹ️ ❓ 规则未命中（com.cubic.autohome）：95 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×95 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.cubic.autohome.MainActivity","windowStartMs":1797025288315,"scans":95,"statuses":{"not_matched":95},"groups":["订阅667·开屏广告-全局","订阅667·更新提示-全局"…
- [12-12 05:41:37]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.cubic.autohome）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 05:41:53]ℹ️ 🧱 规则未参与评估（com.fan.app）：已停用组[分段广告-卡片广告/权限提示-通知权限] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-卡片广告","权限提示-通知权限"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-12 05:41:54]ℹ️ ⚡ 执行动作（十六番旅行 · 开屏广告-全局 · 规则）：clickNode · 成功 {"kind":"action_performed","message":"⚡ 执行动作（十六番旅行 · 开屏广告-全局 · 规则）：clickNode · 成功","actionType":"clickNode","result":true,"durationMs":8,"subsId":667,"subsVersi…
- [12-12 05:41:55]⚠️ 🔁 点击后广告疑似仍在（com.fan.app · 开屏广告-全局 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E4-jyoq ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-12 05:42:02]ℹ️ ✅ 跳过结果确认（com.fan.app · 开屏广告-全局 · 规则）：目标消失+页面切换 · 8183ms 内取得证据 · E4-jyoq {"eventId":"E4-jyoq","appId":"com.fan.app","activityId":"com.mvc.activity.SplashActivity","groupName":"开屏广告-全局","ruleName":"","evidence":"目标消失+页面切换","successAt"…
- [12-12 05:42:03]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.fan.app）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 05:42:17]ℹ️ 🧱 规则未参与评估（android）：已停用组[功能类-app无响应-关闭/功能类-VIVO-继续使用VPN] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-app无响应-关闭","功能类-VIVO-继续使用VPN"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-12 05:42:23]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-12 05:42:36]ℹ️ ❓ 规则未命中（com.fan.app）：134 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×134 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.mvc.account.LoginActivity","windowStartMs":1797025348662,"scans":134,"statuses":{"not_matched":134},"groups":["订阅667·开屏广告-全局","订阅667·更新提示-全局"…
- [12-12 05:43:03]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.fan.app）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 05:44:02]ℹ️ 🧱 规则未参与评估（com.xunmeng.pinduoduo）：已停用组[更新提示/全屏广告-弹窗广告/局部广告-悬浮广告 等26组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["更新提示","全屏广告-弹窗广告","局部广告-悬浮广告","局部广告-商品详情页视频讲解窗口","功能类-多多视频每日自动签到","功能类-[上滑]继续看视频","功能类-发送图片时自动勾选原图","全屏广告-下单后出现的弹窗",…
- [12-12 05:44:02]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.xunmeng.pinduoduo）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 05:44:02]ℹ️ ⚡ 执行动作（拼多多 · 开屏广告 · 规则）：clickNode · 成功 {"kind":"action_performed","message":"⚡ 执行动作（拼多多 · 开屏广告 · 规则）：clickNode · 成功","actionType":"clickNode","result":true,"durationMs":11,"subsId":667,"subsVersion":…
- [12-12 05:45:16]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.xunmeng.pinduoduo）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 05:45:41]ℹ️ 🧱 规则未参与评估（com.eg.android.AlipayGphone）：已停用组[全屏广告-关闭花呗升级弹窗/权限提示-定位权限/权限提示-通知权限 等25组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告-关闭花呗升级弹窗","权限提示-定位权限","权限提示-通知权限","更新提示-版本更新弹窗","全屏广告-小组件弹窗","全屏广告-借呗消费信贷协议","功能类-支付后自动点击完成","全屏广告-弹窗广告","全屏广告-…
- [12-12 05:45:41]ℹ️ ❔ 跳过结果未确认（com.xunmeng.pinduoduo · 开屏广告 · 规则）：观察窗内无后续评估证据（页面可能已切换但无规则活动）· E5-mpel {"eventId":"E5-mpel","appId":"com.xunmeng.pinduoduo","activityId":"com.xunmeng.pinduoduo.ui.activity.MainFrameActivity","groupName":"开屏广告","ruleName":"","eviden…
- [12-12 05:45:45]ℹ️ 🧭 应用暂无规则（com.miui.securitycenter）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-12 05:45:46]ℹ️ 🧱 规则未参与评估（com.miui.securitycenter）：已停用组[功能类-USB安装应用,自动点击[继续安装]/功能类-禁止获取定位/功能类-使用返回退出时直接点击[退出] 等10组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-USB安装应用,自动点击[继续安装]","功能类-禁止获取定位","功能类-使用返回退出时直接点击[退出]","功能类-电量已低于20%","功能类-高敏感权限自动确定","功能类-应用信息页-自启动提示","功能类-自动允…
- [12-12 05:47:58]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.xunmeng.pinduoduo）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 05:51:57]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.xunmeng.pinduoduo）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 05:55:00]ℹ️ 🧱 规则未参与评估（com.xunmeng.pinduoduo）：已停用组[更新提示/全屏广告-弹窗广告/局部广告-悬浮广告 等26组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["更新提示","全屏广告-弹窗广告","局部广告-悬浮广告","局部广告-商品详情页视频讲解窗口","功能类-多多视频每日自动签到","功能类-[上滑]继续看视频","功能类-发送图片时自动勾选原图","全屏广告-下单后出现的弹窗",…
- [12-12 05:55:00]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.xunmeng.pinduoduo）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 05:56:14]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.xunmeng.pinduoduo）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 05:57:15]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.xunmeng.pinduoduo）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 05:58:02]ℹ️ 🧱 规则未参与评估（com.kuaishou.nebula）：已停用组[全屏广告-朋友推荐弹窗/全屏广告/全屏广告-个人主页弹窗 等10组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告-朋友推荐弹窗","全屏广告","全屏广告-个人主页弹窗","分段广告-悬浮广告","评价提示","功能类-刷到推广视频时[上滑]","局部广告-用户资料页广告","功能类-刷到直播时[上滑]","权限提示-通讯录权限","…
- [12-12 05:58:02]ℹ️ ⚡ 执行动作（快手极速版 · 开屏广告 · 规则）：clickNode · 成功 {"kind":"action_performed","message":"⚡ 执行动作（快手极速版 · 开屏广告 · 规则）：clickNode · 成功","actionType":"clickNode","result":true,"durationMs":61,"subsId":667,"subsVersion…
- [12-12 05:58:10]ℹ️ ✅ 跳过结果确认（com.kuaishou.nebula · 开屏广告 · 规则）：页面切换 · 8007ms 内取得证据 · E6-14ppy {"eventId":"E6-14ppy","appId":"com.kuaishou.nebula","activityId":"com.kuaishou.commercial.splash.v3.view.SplashV3Activity","groupName":"开屏广告","ruleName":"","evi…
- [12-12 05:58:13]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.kuaishou.nebula）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 05:59:14]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.kuaishou.nebula）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 06:00:15]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.kuaishou.nebula）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 06:01:16]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.kuaishou.nebula）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 06:02:16]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.kuaishou.nebula）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 06:03:17]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.kuaishou.nebula）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 06:04:17]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.kuaishou.nebula）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 06:05:18]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.kuaishou.nebula）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 06:06:18]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.kuaishou.nebula）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 06:07:19]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.kuaishou.nebula）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 06:08:20]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.kuaishou.nebula）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 06:09:12]ℹ️ ❓ 规则未命中（com.miui.packageinstaller）：26 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×26 · 样本[规则0] ——上传日志可帮我们补规则 {"windowStartMs":1797025153618,"scans":26,"statuses":{"not_matched":26},"groups":["订阅667·开屏广告-全局","订阅667·更新提示-全局","订阅667·青少年模式-全局"],"sampleRule":"规则0","sampleSe…
- [12-12 06:09:12]ℹ️ ❓ 规则未命中（com.android.providers.downloads.ui）：20 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·青少年模式-全局] · not_matched×20 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.android.providers.downloads.ui.activity.DownloadFilterListActivity","windowStartMs":1797025187290,"scans":20,"statuses":{"not_matched":20},"g…
- [12-12 06:09:12]ℹ️ ❓ 规则未命中（com.dianping.v1）：50 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×50 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.dianping.v1.NovaMainActivity","windowStartMs":1797025228291,"scans":50,"statuses":{"not_matched":50},"groups":["订阅667·开屏广告-全局","订阅667·更新提示-全局…
- [12-12 06:09:12]ℹ️ ❓ 规则未命中（com.autonavi.minimap）：46 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×46 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.autonavi.map.activity.NewMapActivity","windowStartMs":1797025257855,"scans":46,"statuses":{"not_matched":46},"groups":["订阅667·开屏广告"],"sampleR…
- [12-12 06:09:12]ℹ️ ❓ 规则未命中（com.cubic.autohome）：14 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×6 · MatchTimeout×8 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.cubic.autohome.MainActivity","windowStartMs":1797025296329,"scans":14,"statuses":{"not_matched":6,"MatchTimeout":8},"groups":["订阅667·开屏广告-全局"…
- [12-12 06:09:12]ℹ️ ❓ 规则未命中（com.digitalmall.chery）：55 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×55 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.digitalmall.chery.MainActivity","windowStartMs":1797025303902,"scans":55,"statuses":{"not_matched":55},"groups":["订阅667·开屏广告-全局","订阅667·更新提示-…
- [12-12 06:09:12]ℹ️ ❓ 规则未命中（com.fan.app）：23 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×18 · MatchTimeout×5 · 样本[规则2] ——上传日志可帮我们补规则 {"activityId":"com.mvc.activity.HomepageActivity2","windowStartMs":1797025356664,"scans":23,"statuses":{"not_matched":18,"MatchTimeout":5},"groups":["订阅667·开屏广告…
- [12-12 06:09:12]ℹ️ ❓ 规则未命中（com.eg.android.AlipayGphone）：12 轮评估未命中 · 组[订阅667·开屏广告-小程序开屏广告] · not_matched×12 · 样本[①点击[跳过]] ——上传日志可帮我们补规则 {"windowStartMs":1797025541235,"scans":12,"statuses":{"not_matched":12},"groups":["订阅667·开屏广告-小程序开屏广告"],"sampleRule":"①点击[跳过]","sampleSelector":"@View[id=null][…
- [12-12 06:09:12]ℹ️ ❓ 规则未命中（com.xunmeng.pinduoduo）：105 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×104 · node_unavailable×1 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.xunmeng.pinduoduo.activity.NewPageMaskActivity","windowStartMs":1797025564540,"scans":105,"statuses":{"not_matched":104,"node_unavailable":1}…

## 4. 异常与失败
- [12-12 05:40:38] 🔁 点击后广告疑似仍在（tv.danmaku.bili · 开屏广告 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E2-ibzl ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-12 05:41:55] 🔁 点击后广告疑似仍在（com.fan.app · 开屏广告-全局 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E4-jyoq ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- 上次崩溃堆栈: 无

## 5. 统计摘要
- 详细窗口(120 条内): 执行动作 6 · 动作失败 0 · 匹配未命中汇总 15 · 记录共 92 条
- 失败原因链: 规则未参与评估 21 · 点击后广告疑似仍在 2 · 引擎闸门拦截 21
- 跳过结果链: 已确认广告消失 4 · 结果未确认 2（eventId 关联动作行）
- 匹配性能窗口(最近样本): 事件→动作 32/106(n=6) · 动作API耗时 15/61(n=6)（p50/p95, ms）
- 应用触发榜: 快手极速版(com.kuaishou.nebula) 1 次（动作执行口径，非确认跳过）
- 应用触发榜: 拼多多(com.xunmeng.pinduoduo) 1 次（动作执行口径，非确认跳过）
- 应用触发榜: 十六番旅行(com.fan.app) 1 次（动作执行口径，非确认跳过）
- 应用触发榜: 酷安(com.coolapk.market) 1 次（动作执行口径，非确认跳过）
- 应用触发榜: 哔哩哔哩(tv.danmaku.bili) 1 次（动作执行口径，非确认跳过）

## 6. 日志说明
- 采集范围: 详细引擎日志表(上限 1200 条,本次取最近 120 条) + 触发记录表(上限 500 条,本次取 30 条) + 崩溃存档(≤20 份,非删除式读取)
- 统计口径: 「进程本次启动」计数为本次进程生命周期累计;「窗口」指本次上传所取日志条数范围;能耗口径与 7.15.14 一致(系数估算,非实测)
- 失败诊断链: 规则未参与评估(停用/不兼容/版本门槛/页面不适用) · 规则未命中(含首个未命中样本) · 动作失败(细分节点不可见/拒绝点击/手势缺失) · 点击后广告疑似仍在(代理信号) · 引擎闸门拦截
- 跳过结果状态机(v8.1.1): 动作成功后 8s 观察窗内——同规则不再命中或页面切换 → splash_dismissed；无后续证据 → result_unknown；同规则再次命中 → action_no_effect 链。同一 eventId 贯穿动作行与结果行
- 性能口径: p50/p95 为最近 64 个样本的分布，事件→动作为「事件到达→动作完成」粗口径（含排队），扫描→命中为单轮扫描内首个命中耗时
- 口径说明(v8.1.8): 「执行动作/触发/累计触发」= 动作执行成功，不等于广告确认消失；只有「已确认广告消失」才是确认口径（动作行与结果行经 eventId 关联）
- 脱敏说明: 手机号/身份证/邮箱/IPv4 在提交前后双层脱敏;屏幕内容不会上传;订阅与规则数据仅含包名/类名/选择器文本
