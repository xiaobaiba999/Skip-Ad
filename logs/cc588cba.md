<!-- skip-ad-record:{"schema":2,"type":"engine-log","device":"cc588cba","model":"Redmi M2004J19C","android":"12","sdk":31,"ver":"2.1.20","code":91500,"ch":"72小时自动","at":"2026-12-13T09:55:58Z"} -->

## 0. 批次历史（本设备上传事务日志，最近 1 次）
| 时间 | 版本 | 动作 | 确认消失 | 未命中 | 失败 |
|---|---|---|---|---|---|
| 2026-12-13 17:55 | v2.1.20 | 3 | 0 | 21 | 0 |

## 1. 基本环境
- 应用: 开屏卫士 v2.1.20 (91500) · 通道 gkd
- 设备: Redmi M2004J19C (lancelot), Android 12 (SDK 31)
- 上传设备号: cc588cba（安装内稳定随机标识，用于日志归并关联，非硬件标识）
- 引擎状态: 无障碍服务运行中
- 上传时前台应用: 
- 进程本次启动: 无障碍事件 3027 · 规则扫描 394 · 拦截总数(累计) 3
- 上传通道: 72小时自动
- 能耗估算: 948 µWh（事件 3027×0.22 + 扫描 394×0.72，系数估算非实测）

## 2. 最新触发记录（最多 30 条）
- [12-13 17:45:53] ⚡ 执行动作（智能服务 · 开屏广告-全局 · 规则）：clickNode · 成功 {"kind":"action_performed","message":"⚡ 执行动作（智能服务 · 开屏广告-全局 · 规则）：clickNode · 成功","actionType":"clickNode","result":true,"durationMs":21,"subsId":667,"subsVersi… · ❔结果未确认
- [12-13 17:28:21] ⚡ 执行动作（智能服务 · 开屏广告-全局 · 规则）：clickNode · 成功 {"kind":"action_performed","message":"⚡ 执行动作（智能服务 · 开屏广告-全局 · 规则）：clickNode · 成功","actionType":"clickNode","result":true,"durationMs":38,"subsId":667,"subsVersi… · ❔结果未确认
- [12-13 17:26:20] ⚡ 执行动作（智能服务 · 开屏广告-全局 · 规则）：clickNode · 成功 {"kind":"action_performed","message":"⚡ 执行动作（智能服务 · 开屏广告-全局 · 规则）：clickNode · 成功","actionType":"clickNode","result":true,"durationMs":18,"subsId":667,"subsVersi… · ❔结果未确认

## 3. 详细执行记录（引擎日志最近 120 条，时间正序；表内保留最近 1200 条）
- [12-13 17:24:02]ℹ️ 🧩 内嵌订阅已启用：id667的GKD订阅🚀（id=667 · 1014 款应用）
- [12-13 17:24:02]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-13 17:24:04]ℹ️ 📦 厂商预装应用补充规则已合入本地订阅（批次 v6）：新增 9 款：com.hihonor.cloudmusic、com.hihonor.youku.video、com.hihonor.health、cn.longniu.pages、com.chuange.youjia、com.yxl.medicinemanager、com.zhaopin.social、com.douban.frodo、com
- [12-13 17:24:04]ℹ️ 🛡️ 豆瓣开屏误触治理（#2237）：上游订阅坐标点击组已默认停用，官方安全规则（文本/控件面，无坐标）已合入本地订阅——需要坐标兜底可在订阅页按应用重开
- [12-13 17:24:04]ℹ️ 🛡️ 微信朋友圈误触治理（#2302）：上游订阅朋友圈规则组已默认停用（头像启发式坐标 + 任意页返回键 = 误触源），官方精准版已合入本地订阅（默认关：文字/结构点击 + 隐藏广告标记坐标限 3 次 + 返回键只救广告落地页）——需要朋友圈广告跳过的请在订阅页开启官方组
- [12-13 17:24:12]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-13 17:24:16]ℹ️ 🔔 发现新版本 v2.1.34（顶部横幅已提示，下载见「版本」页）
- [12-13 17:25:58]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-13 17:25:58]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-13 17:26:02]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-13 17:26:14]ℹ️ 🧭 应用暂无规则（com.xiaomi.market）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-13 17:26:20]ℹ️ 🧱 规则未参与评估（com.miui.systemAdSolution）：已停用组[分段广告-为什么不希望看到这条推广] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-为什么不希望看到这条推广"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-13 17:26:20]ℹ️ ⚡ 执行动作（智能服务 · 开屏广告-全局 · 规则）：clickNode · 成功 {"kind":"action_performed","message":"⚡ 执行动作（智能服务 · 开屏广告-全局 · 规则）：clickNode · 成功","actionType":"clickNode","result":true,"durationMs":18,"subsId":667,"subsVersi…
- [12-13 17:26:20]ℹ️ 🧱 规则未参与评估（com.xiaomi.market）：已停用组[全屏广告-弹窗广告/局部广告-卡片广告/功能类-忽略升级 等9组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告-弹窗广告","局部广告-卡片广告","功能类-忽略升级","权限提示-通知权限","局部广告-个性化推荐卡片","功能类-自动点击[查看全部升级]","功能类-移动数据更新弹窗点击继续","功能类-[安装新版本需要关闭应用…
- [12-13 17:26:52]ℹ️ 🧭 应用暂无规则（com.miui.hybrid）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-13 17:28:07]ℹ️ ⏸ 防护已暂停（暂停期间不执行点击）
- [12-13 17:28:11]ℹ️ ▶ 防护已恢复（App 内一键）
- [12-13 17:28:17]ℹ️ 🧭 应用暂无规则（com.xiaomi.barrage）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-13 17:28:19]ℹ️ 🧭 应用暂无规则（com.miui.securitycenter）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-13 17:28:20]ℹ️ ❔ 跳过结果未确认（com.miui.systemAdSolution · 开屏广告-全局 · 规则）：观察窗内无后续评估证据（页面可能已切换但无规则活动）· E1-78k7p {"eventId":"E1-78k7p","appId":"com.miui.systemAdSolution","groupName":"开屏广告-全局","ruleName":"","evidence":"none","successAt":1797153980245,"settleAt":179****1001…
- [12-13 17:28:21]ℹ️ ⚡ 执行动作（智能服务 · 开屏广告-全局 · 规则）：clickNode · 成功 {"kind":"action_performed","message":"⚡ 执行动作（智能服务 · 开屏广告-全局 · 规则）：clickNode · 成功","actionType":"clickNode","result":true,"durationMs":38,"subsId":667,"subsVersi…
- [12-13 17:29:44]ℹ️ ❔ 跳过结果未确认（com.miui.systemAdSolution · 开屏广告-全局 · 规则）：观察窗内无后续评估证据（页面可能已切换但无规则活动）· E2-7b5jb {"eventId":"E2-7b5jb","appId":"com.miui.systemAdSolution","groupName":"开屏广告-全局","ruleName":"","evidence":"none","successAt":1797154101197,"settleAt":179****1847…
- [12-13 17:29:52]ℹ️ ❓ 规则未命中（com.gzss.xqhmmnt.mi）：156 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×146 · node_unavailable×10 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.gusdk.StartActivity","windowStartMs":1797154184795,"scans":156,"statuses":{"not_matched":146,"node_unavailable":10},"groups":["订阅667·开屏广告-全局"…
- [12-13 17:30:00]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.gzss.xqhmmnt.mi）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-13 17:31:00]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.gzss.xqhmmnt.mi）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-13 17:32:11]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.gzss.xqhmmnt.mi）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-13 17:32:52]ℹ️ 🧭 应用暂无规则（com.xiaomi.gamecenter.sdk.service）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-13 17:32:53]ℹ️ 🧱 规则未参与评估（com.xiaomi.gamecenter.sdk.service）：已停用组[更新提示] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["更新提示"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-13 17:33:59]ℹ️ 🧱 规则未参与评估（com.tencent.mobileqq）：已停用组[局部广告/分段广告/功能类-设备登录授权 等21组] · 当前页面(SplashActivity)不适用规则 1 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["局部广告","分段广告","功能类-设备登录授权","功能类-自动[勾选]同意协议","功能类-自动[勾选]原图","功能类-自动点击查看原图","更新提示","更新提示-消息页面-顶部","局部广告-聊天页面广告","局部广告-可…
- [12-13 17:34:04]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-13 17:34:10]ℹ️ ❓ 规则未命中（com.tencent.mobileqq）：59 轮评估未命中 · 组[订阅667·开屏广告] · node_unavailable×7 · not_matched×52 ——上传日志可帮我们补规则 {"activityId":"com.tencent.mobileqq.activity.SplashActivity","windowStartMs":1797154441214,"scans":59,"statuses":{"node_unavailable":7,"not_matched":52},"groups…
- [12-13 17:34:14]ℹ️ 🧭 应用暂无规则（com.sohu.inputmethod.sogou.xiaomi）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-13 17:34:28]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.mobileqq）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-13 17:35:43]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.mobileqq）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-13 17:36:18]ℹ️ ❓ 规则未命中（com.mili.erdzyx.mi）：176 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×166 · node_unavailable×10 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.gusdk.StartActivity","windowStartMs":1797154570371,"scans":176,"statuses":{"not_matched":166,"node_unavailable":10},"groups":["订阅667·开屏广告-全局"…
- [12-13 17:36:21]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.mili.erdzyx.mi）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-13 17:36:39]ℹ️ ⏸ 防护已暂停（暂停期间不执行点击）
- [12-13 17:36:43]ℹ️ ❓ 规则未命中（com.mili.erdzyx.mi）：25 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×15 · node_unavailable×5 · MatchTimeout×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.unity3d.player.GameActivity","windowStartMs":1797154578768,"scans":25,"statuses":{"not_matched":15,"node_unavailable":5,"MatchTimeout":5},"gr…
- [12-13 17:36:52]ℹ️ ❓ 规则未命中（com.mili.erdzyx.mi）：159 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×154 · node_unavailable×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.unity3d.player.SplashActivity","windowStartMs":1797154603966,"scans":159,"statuses":{"not_matched":154,"node_unavailable":5},"groups":["订阅667…
- [12-13 17:37:41]ℹ️ ❓ 规则未命中（com.xbq.awhddtjj）：62 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×48 · node_unavailable×14 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.xbq.awhddtjj.WelcomeActivity","windowStartMs":1797154653988,"scans":62,"statuses":{"not_matched":48,"node_unavailable":14},"groups":["订阅667·开…
- [12-13 17:38:09]ℹ️ ❓ 规则未命中（com.xbq.awhddtjj）：25 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×15 · node_unavailable×5 · MatchTimeout×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.xbq.awhddtjj.ui.MainActivity","windowStartMs":1797154661999,"scans":25,"statuses":{"not_matched":15,"node_unavailable":5,"MatchTimeout":5},"g…
- [12-13 17:38:17]ℹ️ ❓ 规则未命中（com.xbq.awhddtjj）：72 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×57 · node_unavailable×15 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.xbq.awhddtjj.WelcomeActivity","windowStartMs":1797154689156,"scans":72,"statuses":{"not_matched":57,"node_unavailable":15},"groups":["订阅667·开…
- [12-13 17:38:37]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.xbq.awhddtjj）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-13 17:39:43]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.xbq.awhddtjj）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-13 17:40:48]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.xbq.awhddtjj）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-13 17:41:48]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.xbq.awhddtjj）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-13 17:42:49]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.xbq.awhddtjj）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-13 17:43:51]ℹ️ ▶ 防护已恢复（App 内一键）
- [12-13 17:44:00]ℹ️ 🧭 应用暂无规则（com.miui.securitycenter）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-13 17:44:01]ℹ️ 🧱 规则未参与评估（com.smile.gifmaker）：已停用组[全屏广告-红包弹窗/局部广告-首页左侧红包悬浮控件/功能类-推荐关注 等6组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告-红包弹窗","局部广告-首页左侧红包悬浮控件","功能类-推荐关注","评价提示","全屏广告-直播间广告","分段广告-信息流广告"],"versionFilteredRules":0,"activityFiltered…
- [12-13 17:44:10]ℹ️ ❓ 规则未命中（com.smile.gifmaker）：33 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×17 · node_unavailable×15 · query_child_unavailable×1 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1797155041432,"scans":33,"statuses":{"not_matched":17,"node_unavailable":15,"query_child_unavail…
- [12-13 17:44:19]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-13 17:45:49]ℹ️ 🧭 应用暂无规则（com.xiaomi.market）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-13 17:45:53]ℹ️ 🧱 规则未参与评估（com.miui.systemAdSolution）：已停用组[分段广告-为什么不希望看到这条推广] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-为什么不希望看到这条推广"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-13 17:45:53]ℹ️ ⚡ 执行动作（智能服务 · 开屏广告-全局 · 规则）：clickNode · 成功 {"kind":"action_performed","message":"⚡ 执行动作（智能服务 · 开屏广告-全局 · 规则）：clickNode · 成功","actionType":"clickNode","result":true,"durationMs":21,"subsId":667,"subsVersi…
- [12-13 17:45:53]ℹ️ 🧱 规则未参与评估（com.xiaomi.market）：已停用组[全屏广告-弹窗广告/局部广告-卡片广告/功能类-忽略升级 等9组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告-弹窗广告","局部广告-卡片广告","功能类-忽略升级","权限提示-通知权限","局部广告-个性化推荐卡片","功能类-自动点击[查看全部升级]","功能类-移动数据更新弹窗点击继续","功能类-[安装新版本需要关闭应用…
- [12-13 17:46:14]ℹ️ ❓ 规则未命中（com.smile.gifmaker）：18 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×5 · node_unavailable×8 · MatchTimeout×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1797155050613,"scans":18,"statuses":{"not_matched":5,"node_unavailable":8,"MatchTimeout":5},"gro…
- [12-13 17:46:14]ℹ️ ❔ 跳过结果未确认（com.miui.systemAdSolution · 开屏广告-全局 · 规则）：观察窗内无后续评估证据（页面可能已切换但无规则活动）· E3-7xpkx {"eventId":"E3-7xpkx","appId":"com.miui.systemAdSolution","groupName":"开屏广告-全局","ruleName":"","evidence":"none","successAt":1797155153613,"settleAt":179****1747…
- [12-13 17:46:29]ℹ️ 🧭 应用暂无规则（miui.systemui.plugin）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-13 17:46:29]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-13 17:48:08]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-13 17:49:40]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-13 17:50:48]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-13 17:51:00]ℹ️ ❓ 规则未命中（com.smile.gifmaker）：15 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · query_child_unavailable×1 · not_matched×5 · MatchTimeout×9 · 样本[规则1] ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1797155174695,"scans":15,"statuses":{"query_child_unavailable":1,"not_matched":5,"MatchTimeout":…
- [12-13 17:51:55]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-13 17:51:57]ℹ️ ❓ 规则未命中（com.smile.gifmaker）：48 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×31 · query_child_unavailable×3 · node_unavailable×9 · MatchTimeout×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1797155460202,"scans":48,"statuses":{"not_matched":31,"query_child_unavailable":3,"node_unavaila…
- [12-13 17:52:05]ℹ️ ❓ 规则未命中（com.smile.gifmaker）：100 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×77 · node_unavailable×23 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1797155517314,"scans":100,"statuses":{"not_matched":77,"node_unavailable":23},"groups":["订阅667·开…
- [12-13 17:52:14]ℹ️ ❓ 规则未命中（com.smile.gifmaker）：25 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×18 · node_unavailable×5 · MatchTimeout×2 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1797155525425,"scans":25,"statuses":{"not_matched":18,"node_unavailable":5,"MatchTimeout":2},"gr…
- [12-13 17:52:23]ℹ️ ❓ 规则未命中（com.smile.gifmaker）：57 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · query_child_unavailable×4 · not_matched×53 · 样本[规则2] ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1797155534669,"scans":57,"statuses":{"query_child_unavailable":4,"not_matched":53},"groups":["订阅…
- [12-13 17:53:00]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-13 17:54:00]ℹ️ 🧭 应用暂无规则（com.sohu.inputmethod.sogou.xiaomi）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-13 17:54:00]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-13 17:54:33]ℹ️ 🧱 规则未参与评估（com.smile.gifmaker）：已停用组[全屏广告-红包弹窗/局部广告-首页左侧红包悬浮控件/功能类-推荐关注 等6组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告-红包弹窗","局部广告-首页左侧红包悬浮控件","功能类-推荐关注","评价提示","全屏广告-直播间广告","分段广告-信息流广告"],"versionFilteredRules":0,"activityFiltered…
- [12-13 17:55:04]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-13 17:55:58]ℹ️ ❓ 规则未命中（com.game.kongbulnn.mi）：61 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×46 · node_unavailable×15 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.crazy.craft.StartActivity","windowStartMs":1797154100145,"scans":61,"statuses":{"not_matched":46,"node_unavailable":15},"groups":["订阅667·开屏广告…
- [12-13 17:55:58]ℹ️ ❓ 规则未命中（com.gzss.xqhmmnt.mi）：13 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×4 · node_unavailable×4 · MatchTimeout×5 · 样本[规则2] ——上传日志可帮我们补规则 {"activityId":"com.mili.sdk.ImplBasePluginMainActivity","windowStartMs":1797154192813,"scans":13,"statuses":{"not_matched":4,"node_unavailable":4,"MatchTimeout"…
- [12-13 17:55:58]ℹ️ ❓ 规则未命中（com.tencent.mobileqq）：18 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×18 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.tencent.mobileqq.activity.SplashActivity","windowStartMs":1797154450024,"scans":18,"statuses":{"not_matched":18},"groups":["订阅667·开屏广告"],"sam…
- [12-13 17:55:58]ℹ️ ❓ 规则未命中（com.mili.erdzyx.mi）：23 轮评估未命中（节流汇总：1 窗口同款 · 自 1797154612347） · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×18 · MatchTimeout×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.unity3d.player.GameActivity","windowStartMs":1797154612347,"scans":23,"statuses":{"not_matched":18,"MatchTimeout":5},"groups":["订阅667·开屏广告-全局…
- [12-13 17:55:58]ℹ️ ❓ 规则未命中（com.xbq.awhddtjj）：282 轮评估未命中（节流汇总：4 窗口同款 · 自 1797154697178） · 组[订阅667·更新提示-全局 / 订阅667·青少年模式-全局 / 订阅667·开屏广告-全局] · not_matched×220 · node_unavailable×47 · MatchTimeout×15 · 样本[规则0] ——上传日志可帮我们补规 {"activityId":"com.xbq.awhddtjj.ui.MainActivity","windowStartMs":1797154697178,"scans":282,"statuses":{"not_matched":220,"node_unavailable":47,"MatchTimeout":15…
- [12-13 17:55:58]ℹ️ ❓ 规则未命中（com.smile.gifmaker）：10 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×1 · MatchTimeout×9 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1797155543148,"scans":10,"statuses":{"not_matched":1,"MatchTimeout":9},"groups":["订阅667·开屏广告-全局"…

## 4. 异常与失败
（窗口内无警告/错误级记录）
- 上次崩溃堆栈: 无

## 5. 统计摘要
- 详细窗口(120 条内): 执行动作 3 · 动作失败 0 · 匹配未命中汇总 21 · 记录共 80 条
- 失败原因链: 规则未参与评估 12 · 点击后广告疑似仍在 0 · 引擎闸门拦截 19
- 跳过结果链: 已确认广告消失 0 · 结果未确认 3（eventId 关联动作行）
- 匹配性能窗口(最近样本): 事件→动作 277/277(n=3) · 动作API耗时 21/21(n=3)（p50/p95, ms）
- 应用触发榜: 智能服务(com.miui.systemAdSolution) 3 次（动作执行口径，非确认跳过）

## 6. 日志说明
- 采集范围: 详细引擎日志表(上限 1200 条,本次取最近 120 条) + 触发记录表(上限 500 条,本次取 30 条) + 崩溃存档(≤20 份,非删除式读取)
- 统计口径: 「进程本次启动」计数为本次进程生命周期累计;「窗口」指本次上传所取日志条数范围;能耗口径与 7.15.14 一致(系数估算,非实测)
- 失败诊断链: 规则未参与评估(停用/不兼容/版本门槛/页面不适用) · 规则未命中(含首个未命中样本) · 动作失败(细分节点不可见/拒绝点击/手势缺失) · 点击后广告疑似仍在(代理信号) · 引擎闸门拦截
- 跳过结果状态机(v8.1.1): 动作成功后 8s 观察窗内——同规则不再命中或页面切换 → splash_dismissed；无后续证据 → result_unknown；同规则再次命中 → action_no_effect 链。同一 eventId 贯穿动作行与结果行
- 性能口径: p50/p95 为最近 64 个样本的分布，事件→动作为「事件到达→动作完成」粗口径（含排队），扫描→命中为单轮扫描内首个命中耗时
- 口径说明(v8.1.8): 「执行动作/触发/累计触发」= 动作执行成功，不等于广告确认消失；只有「已确认广告消失」才是确认口径（动作行与结果行经 eventId 关联）
- 脱敏说明: 手机号/身份证/邮箱/IPv4 在提交前后双层脱敏;屏幕内容不会上传;订阅与规则数据仅含包名/类名/选择器文本
