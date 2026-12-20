<!-- skip-ad-record:{"schema":2,"type":"engine-log","device":"d25dcbba","model":"Redmi 2511FRT34C","android":"17","sdk":37,"ver":"2.1.20","code":91500,"ch":"72小时自动","at":"2026-12-20T07:19:34Z"} -->

## 0. 批次历史（本设备上传事务日志，最近 1 次）
| 时间 | 版本 | 动作 | 确认消失 | 未命中 | 失败 |
|---|---|---|---|---|---|
| 2026-12-20 15:19 | v2.1.20 | 1 | 0 | 25 | 0 |

## 1. 基本环境
- 应用: 开屏卫士 v2.1.20 (91500) · 通道 gkd
- 设备: Redmi 2511FRT34C (klee), Android 17 (SDK 37)
- 上传设备号: d25dcbba（安装内稳定随机标识，用于日志归并关联，非硬件标识）
- 引擎状态: 无障碍服务运行中
- 上传时前台应用: 
- 进程本次启动: 无障碍事件 4408 · 规则扫描 1084 · 拦截总数(累计) 1
- 上传通道: 72小时自动
- 能耗估算: 1749 µWh（事件 4408×0.22 + 扫描 1084×0.72，系数估算非实测）

## 2. 最新触发记录（最多 30 条）
- [12-20 14:51:52] ⚡ 执行动作（迅雷 · 开屏广告 · 规则）：clickNode · 成功 {"kind":"action_performed","message":"⚡ 执行动作（迅雷 · 开屏广告 · 规则）：clickNode · 成功","actionType":"clickNode","result":true,"durationMs":25,"subsId":667,"subsVersion":6… · ❔结果未确认

## 3. 详细执行记录（引擎日志最近 120 条，时间正序；表内保留最近 1200 条）
- [12-20 14:49:34]ℹ️ 🧩 内嵌订阅已启用：id667的GKD订阅🚀（id=667 · 1014 款应用）
- [12-20 14:49:34]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-20 14:49:35]ℹ️ 📦 厂商预装应用补充规则已合入本地订阅（批次 v6）：新增 9 款：com.hihonor.cloudmusic、com.hihonor.youku.video、com.hihonor.health、cn.longniu.pages、com.chuange.youjia、com.yxl.medicinemanager、com.zhaopin.social、com.douban.frodo、com
- [12-20 14:49:35]ℹ️ 🛡️ 豆瓣开屏误触治理（#2237）：上游订阅坐标点击组已默认停用，官方安全规则（文本/控件面，无坐标）已合入本地订阅——需要坐标兜底可在订阅页按应用重开
- [12-20 14:49:35]ℹ️ 🛡️ 微信朋友圈误触治理（#2302）：上游订阅朋友圈规则组已默认停用（头像启发式坐标 + 任意页返回键 = 误触源），官方精准版已合入本地订阅（默认关：文字/结构点击 + 隐藏广告标记坐标限 3 次 + 返回键只救广告落地页）——需要朋友圈广告跳过的请在订阅页开启官方组
- [12-20 14:49:36]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-20 14:50:54]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-20 14:50:54]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-20 14:51:02]ℹ️ 🧭 应用暂无规则（com.miui.securitycenter）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-20 14:51:02]ℹ️ 🧱 规则未参与评估（com.miui.securitycenter）：已停用组[功能类-USB安装应用,自动点击[继续安装]/功能类-禁止获取定位/功能类-使用返回退出时直接点击[退出] 等10组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-USB安装应用,自动点击[继续安装]","功能类-禁止获取定位","功能类-使用返回退出时直接点击[退出]","功能类-电量已低于20%","功能类-高敏感权限自动确定","功能类-应用信息页-自启动提示","功能类-自动允…
- [12-20 14:51:14]ℹ️ ⚙️ 后台隐藏 → 开
- [12-20 14:51:41]ℹ️ 🧭 应用暂无规则（com.miui.personalassistant）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-20 14:51:49]ℹ️ 🧱 规则未参与评估（com.xunlei.downloadprovider）：已停用组[分段广告/全屏广告/更新提示 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告","全屏广告","更新提示","局部广告-卡片广告","权限提示-通知权限"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-20 14:51:52]ℹ️ ⚡ 执行动作（迅雷 · 开屏广告 · 规则）：clickNode · 成功 {"kind":"action_performed","message":"⚡ 执行动作（迅雷 · 开屏广告 · 规则）：clickNode · 成功","actionType":"clickNode","result":true,"durationMs":25,"subsId":667,"subsVersion":6…
- [12-20 14:51:52]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.xunlei.downloadprovider）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-20 14:52:04]ℹ️ ⚙️ 跳过触发提示 → 关
- [12-20 14:52:14]ℹ️ ❔ 跳过结果未确认（com.xunlei.downloadprovider · 开屏广告 · 规则）：观察窗内无后续评估证据（页面可能已切换但无规则活动）· E1-27i57 {"eventId":"E1-27i57","appId":"com.xunlei.downloadprovider","activityId":"com.xunlei.downloadprovider.launch.LaunchActivity","groupName":"开屏广告","ruleName":"","e…
- [12-20 14:52:27]ℹ️ ⚙️ 后台隐藏 → 关
- [12-20 14:52:31]ℹ️ ⚙️ 后台隐藏 → 开
- [12-20 14:52:35]ℹ️ 🔔 发现新版本 v2.1.47（顶部横幅已提示，下载见「版本」页）
- [12-20 14:52:38]ℹ️ 🧱 规则未参与评估（com.smile.gifmaker）：已停用组[全屏广告-红包弹窗/局部广告-首页左侧红包悬浮控件/功能类-推荐关注 等6组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告-红包弹窗","局部广告-首页左侧红包悬浮控件","功能类-推荐关注","评价提示","全屏广告-直播间广告","分段广告-信息流广告"],"versionFilteredRules":0,"activityFiltered…
- [12-20 14:52:47]ℹ️ ❓ 规则未命中（com.smile.gifmaker）：98 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×88 · query_child_unavailable×6 · node_unavailable×4 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.detail.PhotoDetailActivity","windowStartMs":1797749558729,"scans":98,"statuses":{"not_matched":88,"query_child_unavailable":6,…
- [12-20 14:52:48]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-20 14:53:04]ℹ️ 🧭 应用暂无规则（com.miui.notification）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-20 14:54:17]ℹ️ 🧭 应用暂无规则（org.telegram.messenger）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-20 14:54:17]ℹ️ 🧱 规则未参与评估（org.telegram.messenger）：已停用组[权限提示-通知权限/局部广告-顶部横幅提示/权限提示-通讯录权限 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["权限提示-通知权限","局部广告-顶部横幅提示","权限提示-通讯录权限","功能类-更多-保存到相册","功能类-只保存单个媒体"],"versionFilteredRules":0,"activityFilteredRules"…
- [12-20 14:54:24]ℹ️ 🧭 应用暂无规则（com.android.browser）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-20 14:54:25]ℹ️ 🧱 规则未参与评估（com.android.browser）：已停用组[局部广告-关闭[个性推荐开启提示]/分段广告-主页信息流广告/局部广告-搜索结果页底部必应推荐卡片 等4组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["局部广告-关闭[个性推荐开启提示]","分段广告-主页信息流广告","局部广告-搜索结果页底部必应推荐卡片","分段广告-小说阅读页面广告"],"versionFilteredRules":0,"activityFilteredRu…
- [12-20 14:54:57]ℹ️ ❓ 规则未命中（com.smile.gifmaker）：12 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×4 · query_child_unavailable×1 · MatchTimeout×7 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.profile.activity.UserProfileActivity","windowStartMs":1797749567507,"scans":12,"statuses":{"not_matched":4,"query_child_unavai…
- [12-20 14:55:05]ℹ️ ❓ 规则未命中（com.smile.gifmaker）：103 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×89 · query_child_unavailable×2 · node_unavailable×12 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.detail.PhotoDetailActivity","windowStartMs":1797749697777,"scans":103,"statuses":{"not_matched":89,"query_child_unavailable":2…
- [12-20 14:55:09]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-20 14:56:09]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-20 14:57:09]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-20 14:58:09]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-20 14:59:00]ℹ️ 🧭 应用暂无规则（miui.systemui.plugin）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-20 14:59:52]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-20 15:02:22]ℹ️ 🧭 应用暂无规则（com.miui.securitycenter）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-20 15:02:22]ℹ️ 🧭 应用暂无规则（com.miui.personalassistant）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-20 15:02:45]ℹ️ ❓ 规则未命中（com.tencent.hunyuan.app.chat）：120 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×115 · query_child_unavailable×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.tencent.hunyuan.app.chat.home.v2.YBHomeActivityV2","windowStartMs":1797750156835,"scans":120,"statuses":{"not_matched":115,"query_child_unava…
- [12-20 15:02:50]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.hunyuan.app.chat）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-20 15:03:54]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.hunyuan.app.chat）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-20 15:04:18]ℹ️ 🧱 规则未参与评估（com.smile.gifmaker）：已停用组[全屏广告-红包弹窗/局部广告-首页左侧红包悬浮控件/功能类-推荐关注 等6组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告-红包弹窗","局部广告-首页左侧红包悬浮控件","功能类-推荐关注","评价提示","全屏广告-直播间广告","分段广告-信息流广告"],"versionFilteredRules":0,"activityFiltered…
- [12-20 15:04:31]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-20 15:05:32]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-20 15:06:32]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-20 15:07:32]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-20 15:08:14]ℹ️ ❓ 规则未命中（com.tencent.tmgp.codev）：128 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×104 · node_unavailable×24 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.epicgames.ue4.GameActivity","windowStartMs":1797750486098,"scans":128,"statuses":{"not_matched":104,"node_unavailable":24},"groups":["订阅667·开…
- [12-20 15:08:25]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.tmgp.codev）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-20 15:09:31]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.tmgp.codev）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-20 15:09:41]ℹ️ 🧱 规则未参与评估（com.tencent.mm）：已停用组[分段广告-朋友圈广告/分段广告-朋友圈广告/功能类-微信设备快捷登录 等46组] · 当前页面(WXBizEntryActivity)不适用规则 2 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-朋友圈广告","分段广告-朋友圈广告","功能类-微信设备快捷登录","功能类-自动授权登录","功能类-微信读书网页版扫码登录自动授权","功能类-自动领取红包","功能类-自动[关闭]已抢完的红包","功能类-自动[选…
- [12-20 15:09:53]ℹ️ ❓ 规则未命中（com.tencent.mm）：36 轮评估未命中 · 组[订阅667·开屏广告-微信小程序] · not_matched×36 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.tencent.mm.plugin.appbrand.launching.AppBrandLaunchProxyUI","windowStartMs":1797750583045,"scans":36,"statuses":{"not_matched":36},"groups":[…
- [12-20 15:10:00]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-20 15:10:02]ℹ️ ❓ 规则未命中（com.tencent.mm）：58 轮评估未命中 · 组[订阅667·开屏广告-微信小程序] · not_matched×52 · node_unavailable×6 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.tencent.mm.plugin.appbrand.ui.AppBrandUI00","windowStartMs":1797750593193,"scans":58,"statuses":{"not_matched":52,"node_unavailable":6},"grou…
- [12-20 15:10:10]ℹ️ ❓ 规则未命中（com.tencent.mm）：136 轮评估未命中 · 组[订阅667·开屏广告-微信小程序] · not_matched×130 · node_unavailable×6 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.tencent.mm.plugin.appbrand.ui.AppBrandUI00","windowStartMs":1797750602182,"scans":136,"statuses":{"not_matched":130,"node_unavailable":6},"gr…
- [12-20 15:10:13]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.mm）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-20 15:10:15]ℹ️ 🧭 应用暂无规则（miui.systemui.plugin）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-20 15:10:38]ℹ️ 🧱 规则未参与评估（com.tencent.mobileqq）：已停用组[局部广告/分段广告/功能类-设备登录授权 等21组] · 当前页面(LoginActivity)不适用规则 1 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["局部广告","分段广告","功能类-设备登录授权","功能类-自动[勾选]同意协议","功能类-自动[勾选]原图","功能类-自动点击查看原图","更新提示","更新提示-消息页面-顶部","局部广告-聊天页面广告","局部广告-可…
- [12-20 15:10:54]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.mobileqq）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-20 15:11:56]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.mobileqq）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-20 15:12:48]ℹ️ ❓ 规则未命中（com.tencent.mobileqq）：57 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×56 · node_unavailable×1 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.tencent.mobileqq.activity.NotificationActivity","windowStartMs":1797750638990,"scans":57,"statuses":{"not_matched":56,"node_unavailable":1},"…
- [12-20 15:12:50]ℹ️ 🧭 应用暂无规则（com.miui.securitycenter）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-20 15:12:55]ℹ️ ❓ 规则未命中（com.android.permissioncontroller）：105 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×105 · 样本[规则0] ——上传日志可帮我们补规则 {"windowStartMs":1797750767653,"scans":105,"statuses":{"not_matched":105},"groups":["订阅667·开屏广告-全局","订阅667·更新提示-全局","订阅667·青少年模式-全局"],"sampleRule":"规则0","sample…
- [12-20 15:12:56]ℹ️ ❓ 规则未命中（com.tencent.mobileqq）：35 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×35 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.tencent.av.ui.VideoInviteActivity","windowStartMs":1797750768859,"scans":35,"statuses":{"not_matched":35},"groups":["订阅667·开屏广告"],"sampleRule…
- [12-20 15:13:04]ℹ️ ❓ 规则未命中（com.tencent.mobileqq）：32 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×29 · node_unavailable×3 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.tencent.av.ui.VideoInviteActivity","windowStartMs":1797750776894,"scans":32,"statuses":{"not_matched":29,"node_unavailable":3},"groups":["订阅6…
- [12-20 15:13:16]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.mobileqq）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-20 15:13:24]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-20 15:14:17]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.mobileqq）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-20 15:14:52]ℹ️ 🧭 应用暂无规则（com.miui.personalassistant）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-20 15:15:22]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.mobileqq）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-20 15:16:24]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.mobileqq）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-20 15:17:24]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.mobileqq）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-20 15:18:09]ℹ️ ❓ 规则未命中（com.taocrypt.micmask）：121 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×113 · query_child_unavailable×4 · node_unavailable×4 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.taocrypt.micmask.MainActivity","windowStartMs":1797751081066,"scans":121,"statuses":{"not_matched":113,"query_child_unavailable":4,"node_unav…
- [12-20 15:18:11]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.taocrypt.micmask）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-20 15:18:30]ℹ️ ❓ 规则未命中（com.taocrypt.micmask）：24 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×10 · query_child_unavailable×6 · node_unavailable×4 · MatchTimeout×4 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.taocrypt.micmask.MainActivity","windowStartMs":1797751089156,"scans":24,"statuses":{"not_matched":10,"query_child_unavailable":6,"node_unavai…
- [12-20 15:18:38]ℹ️ ❓ 规则未命中（com.taocrypt.micmask）：83 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×80 · query_child_unavailable×3 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.taocrypt.micmask.MainActivity","windowStartMs":1797751110136,"scans":83,"statuses":{"not_matched":80,"query_child_unavailable":3},"groups":["…
- [12-20 15:18:48]ℹ️ 🧱 规则未参与评估（com.miui.securitycenter）：已停用组[功能类-USB安装应用,自动点击[继续安装]/功能类-禁止获取定位/功能类-使用返回退出时直接点击[退出] 等10组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-USB安装应用,自动点击[继续安装]","功能类-禁止获取定位","功能类-使用返回退出时直接点击[退出]","功能类-电量已低于20%","功能类-高敏感权限自动确定","功能类-应用信息页-自启动提示","功能类-自动允…
- [12-20 15:19:34]ℹ️ ❓ 规则未命中（com.parallel.odyssey）：14 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×10 · node_unavailable×4 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.story.ai.biz.home.ui.HomeActivity","windowStartMs":1797749534170,"scans":14,"statuses":{"not_matched":10,"node_unavailable":4},"groups":["订阅6…
- [12-20 15:19:34]ℹ️ ❓ 规则未命中（com.smile.gifmaker）：121 轮评估未命中（节流汇总：3 窗口同款 · 自 1797749705895） · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×96 · MatchTimeout×14 · node_unavailable×8 · query_child_unavaila {"activityId":"com.yxcorp.plugin.search.SearchActivity","windowStartMs":1797749705895,"scans":121,"statuses":{"not_matched":96,"MatchTimeout":14,"node_unavailab…
- [12-20 15:19:34]ℹ️ ❓ 规则未命中（com.wingsmix.android）：114 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×110 · node_unavailable×4 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.workspace.GuardActivity","windowStartMs":1797749661761,"scans":114,"statuses":{"not_matched":110,"node_unavailable":4},"groups":["订阅667·开屏广告-…
- [12-20 15:19:34]ℹ️ ❓ 规则未命中（com.miui.screenshot）：42 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×42 · 样本[规则0] ——上传日志可帮我们补规则 {"windowStartMs":1797750151563,"scans":42,"statuses":{"not_matched":42},"groups":["订阅667·开屏广告-全局","订阅667·更新提示-全局","订阅667·青少年模式-全局"],"sampleRule":"规则0","sampleSe…
- [12-20 15:19:34]ℹ️ ❓ 规则未命中（com.tencent.hunyuan.app.chat）：19 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×13 · MatchTimeout×6 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.tencent.hunyuan.app.chat.home.v2.YBHomeActivityV2","windowStartMs":1797750165227,"scans":19,"statuses":{"not_matched":13,"MatchTimeout":6},"g…
- [12-20 15:19:34]ℹ️ ❓ 规则未命中（com.tencent.tmgp.codev）：28 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×16 · node_unavailable×8 · MatchTimeout×4 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.epicgames.ue4.GameActivity","windowStartMs":1797750494198,"scans":28,"statuses":{"not_matched":16,"node_unavailable":8,"MatchTimeout":4},"gro…
- [12-20 15:19:34]ℹ️ ❓ 规则未命中（com.tencent.mm）：56 轮评估未命中（节流汇总：1 窗口同款 · 自 1797750610412） · 组[订阅667·开屏广告-微信小程序] · not_matched×52 · node_unavailable×2 · MatchTimeout×2 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.tencent.mm.plugin.appbrand.ui.AppBrandUI00","windowStartMs":1797750610412,"scans":56,"statuses":{"not_matched":52,"node_unavailable":2,"Match…
- [12-20 15:19:34]ℹ️ ❓ 规则未命中（com.tencent.mobileqq）：439 轮评估未命中（节流汇总：15 窗口同款 · 自 1797750784898） · 组[订阅667·开屏广告] · not_matched×436 · node_unavailable×3 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.tencent.mobileqq.activity.QPublicTransFragmentActivity","windowStartMs":1797750784898,"scans":439,"statuses":{"not_matched":436,"node_unavail…
- [12-20 15:19:34]ℹ️ ❓ 规则未命中（com.android.permissioncontroller）：32 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×28 · node_unavailable×4 · 样本[规则0] ——上传日志可帮我们补规则 {"windowStartMs":1797750775884,"scans":32,"statuses":{"not_matched":28,"node_unavailable":4},"groups":["订阅667·开屏广告-全局","订阅667·更新提示-全局","订阅667·青少年模式-全局"],"sample…
- [12-20 15:19:34]ℹ️ ❓ 规则未命中（com.taocrypt.micmask）：104 轮评估未命中（节流汇总：1 窗口同款 · 自 1797751118159） · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×88 · node_unavailable×12 · MatchTimeout×4 · 样本[规则0] ——上传日志可帮我们 {"activityId":"com.taocrypt.micmask.MainActivity","windowStartMs":1797751118159,"scans":104,"statuses":{"not_matched":88,"node_unavailable":12,"MatchTimeout":4}…

## 4. 异常与失败
（窗口内无警告/错误级记录）
- 上次崩溃堆栈: 无

## 5. 统计摘要
- 详细窗口(120 条内): 执行动作 1 · 动作失败 0 · 匹配未命中汇总 25 · 记录共 86 条
- 失败原因链: 规则未参与评估 14 · 点击后广告疑似仍在 0 · 引擎闸门拦截 23
- 跳过结果链: 已确认广告消失 0 · 结果未确认 1（eventId 关联动作行）
- 匹配性能窗口(最近样本): 事件→动作 65/65(n=1) · 动作API耗时 25/25(n=1)（p50/p95, ms）
- 应用触发榜: 迅雷(com.xunlei.downloadprovider) 1 次（动作执行口径，非确认跳过）

## 6. 日志说明
- 采集范围: 详细引擎日志表(上限 1200 条,本次取最近 120 条) + 触发记录表(上限 500 条,本次取 30 条) + 崩溃存档(≤20 份,非删除式读取)
- 统计口径: 「进程本次启动」计数为本次进程生命周期累计;「窗口」指本次上传所取日志条数范围;能耗口径与 7.15.14 一致(系数估算,非实测)
- 失败诊断链: 规则未参与评估(停用/不兼容/版本门槛/页面不适用) · 规则未命中(含首个未命中样本) · 动作失败(细分节点不可见/拒绝点击/手势缺失) · 点击后广告疑似仍在(代理信号) · 引擎闸门拦截
- 跳过结果状态机(v8.1.1): 动作成功后 8s 观察窗内——同规则不再命中或页面切换 → splash_dismissed；无后续证据 → result_unknown；同规则再次命中 → action_no_effect 链。同一 eventId 贯穿动作行与结果行
- 性能口径: p50/p95 为最近 64 个样本的分布，事件→动作为「事件到达→动作完成」粗口径（含排队），扫描→命中为单轮扫描内首个命中耗时
- 口径说明(v8.1.8): 「执行动作/触发/累计触发」= 动作执行成功，不等于广告确认消失；只有「已确认广告消失」才是确认口径（动作行与结果行经 eventId 关联）
- 脱敏说明: 手机号/身份证/邮箱/IPv4 在提交前后双层脱敏;屏幕内容不会上传;订阅与规则数据仅含包名/类名/选择器文本
