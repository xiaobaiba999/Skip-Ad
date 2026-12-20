<!-- skip-ad-record:{"schema":2,"type":"engine-log","device":"df2d8ba9","model":"Redmi M2012K10C","android":"13","sdk":33,"ver":"2.1.47","code":97900,"ch":"72小时自动","at":"2026-12-20T08:08:25Z"} -->

## 0. 批次历史（本设备上传事务日志，最近 1 次）
| 时间 | 版本 | 动作 | 确认消失 | 未命中 | 失败 |
|---|---|---|---|---|---|
| 2026-12-20 16:08 | v2.1.47 | 1 | 1 | 12 | 0 |

## 1. 基本环境
- 应用: 开屏卫士 v2.1.47 (97900) · 通道 gkd
- 设备: Redmi M2012K10C (ares), Android 13 (SDK 33)
- 上传设备号: df2d8ba9（安装内稳定随机标识，用于日志归并关联，非硬件标识）
- 引擎状态: 无障碍服务运行中
- 上传时前台应用: 
- 进程本次启动: 无障碍事件 3141 · 规则扫描 387 · 拦截总数(累计) 1
- 上传通道: 72小时自动
- 能耗估算: 969 µWh（事件 3141×0.22 + 扫描 387×0.72，系数估算非实测）

## 2. 最新触发记录（最多 30 条）
- [12-20 15:42:30] ⚡ 执行动作（中国联通 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/root/fresh/45ms {"kind":"action_performed","message":"⚡ 执行动作（中国联通 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/root/fresh/45ms","actionType":"clickNode","result":true,"durationMs":16,"… · 🔁点击后广告疑似仍在

## 3. 详细执行记录（引擎日志最近 120 条，时间正序；表内保留最近 1200 条）
- [12-20 15:37:50]⚠️ 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := false，与首页「暂停防护」按钮语义一致）
- [12-20 15:37:50]ℹ️ 🧩 内嵌订阅已启用：id667的GKD订阅🚀（id=667 · 1014 款应用）
- [12-20 15:37:50]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-20 15:37:50]ℹ️ 📦 厂商预装应用补充规则已合入本地订阅（批次 v13）：新增 14 款：com.hihonor.cloudmusic、com.hihonor.youku.video、com.hihonor.health、cn.longniu.pages、com.chuange.youjia、com.yxl.medicinemanager、com.zhaopin.social、com.douban.frodo、c
- [12-20 15:37:50]ℹ️ 🛡️ 豆瓣开屏误触治理（#2237）：上游订阅坐标点击组已默认停用，官方安全规则（文本/控件面，无坐标）已合入本地订阅——需要坐标兜底可在订阅页按应用重开
- [12-20 15:37:50]ℹ️ 🛡️ 微信朋友圈误触治理（#2302）：上游订阅朋友圈规则组已默认停用（头像启发式坐标 + 任意页返回键 = 误触源），官方精准版已合入本地订阅（默认关：文字/结构点击 + 隐藏广告标记坐标限 3 次 + 返回键只救广告落地页）——需要朋友圈广告跳过的请在订阅页开启官方组
- [12-20 15:37:50]ℹ️ 🛡️ 拼多多 back 误触治理（#2804）：上游订阅弹窗广告规则组已默认停用（返回键动作挂在首页主框架上——点个人中心被弹回首页的误触源），官方安全版已合入本地订阅（只点结构关闭钮，绝不按返回键）——需要弹窗跳过的请在订阅页开启安全版组
- [12-20 15:37:50]ℹ️ ⏸ 防护已暂停（暂停期间不匹配不点击）
- [12-20 15:37:52]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-20 15:38:21]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-20 15:38:21]ℹ️ ✅ 全局规则组审计：3 组启用、全局规则 4 条——开屏广告-全局链路健康（普通应用由全局组兜底命中）
- [12-20 15:38:23]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-20 15:38:23]ℹ️ ⏸️ 扫描未执行（matching_disabled）——引擎闸门拦截，广告不会被处理
- [12-20 15:38:26]⚠️ 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := true，与首页「暂停防护」按钮语义一致）
- [12-20 15:38:53]ℹ️ 🧭 应用暂无规则（com.miui.securitycenter）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-20 15:38:53]ℹ️ 🧱 规则未参与评估（com.miui.securitycenter）：已停用组[功能类-USB安装应用,自动点击[继续安装]/功能类-禁止获取定位/功能类-使用返回退出时直接点击[退出] 等10组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-USB安装应用,自动点击[继续安装]","功能类-禁止获取定位","功能类-使用返回退出时直接点击[退出]","功能类-电量已低于20%","功能类-高敏感权限自动确定","功能类-应用信息页-自启动提示","功能类-自动允…
- [12-20 15:39:24]ℹ️ 🧭 应用暂无规则（com.miui.powerkeeper）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-20 15:39:28]ℹ️ 🧱 规则未参与评估（android）：已停用组[功能类-app无响应-关闭/功能类-VIVO-继续使用VPN] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-app无响应-关闭","功能类-VIVO-继续使用VPN"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-20 15:40:30]ℹ️ 🧱 规则未参与评估（com.ss.android.ugc.aweme.lite）：已停用组[更新提示/功能类-功能体验邀请弹窗/局部广告-打招呼表情 等13组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["更新提示","功能类-功能体验邀请弹窗","局部广告-打招呼表情","全屏广告-朋友推荐弹窗","权限提示-通知权限","功能类-选择图片时自动勾选原图","全屏广告","全屏广告-添加桌面小组件","功能类-刷到推广视频时[上滑]…
- [12-20 15:40:52]ℹ️ ❓ 规则未命中（com.xhey.xcamera）：71 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×69 · query_child_unavailable×2 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.xhey.xcamera.ui.camera.picNew.PreviewActivity","windowStartMs":1797752438301,"scans":71,"statuses":{"not_matched":69,"query_child_unavailable…
- [12-20 15:41:04]ℹ️ ❓ 规则未命中（com.xhey.xcamera）：139 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×137 · query_child_unavailable×2 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.xhey.xcamera.ui.camera.picNew.PreviewActivity","windowStartMs":1797752452560,"scans":139,"statuses":{"not_matched":137,"query_child_unavailab…
- [12-20 15:41:20]ℹ️ 🧱 规则未参与评估（com.tencent.mm）：已停用组[分段广告-朋友圈广告/功能类-微信设备快捷登录/功能类-自动授权登录 等45组] · 当前页面(LauncherUI)不适用规则 17 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-朋友圈广告","功能类-微信设备快捷登录","功能类-自动授权登录","功能类-微信读书网页版扫码登录自动授权","功能类-自动领取红包","功能类-自动[关闭]已抢完的红包","功能类-自动[选中]发送原图","功能类-…
- [12-20 15:42:06]ℹ️ ❓ 规则未命中（com.xhey.xcamera）：109 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×108 · node_unavailable×1 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.xhey.xcamera.ui.camera.picNew.PreviewActivity","windowStartMs":1797752464619,"scans":109,"statuses":{"not_matched":108,"node_unavailable":1},…
- [12-20 15:42:29]ℹ️ 🧱 规则未参与评估（com.sinovatech.unicom.ui）：已停用组[权限提示/更新提示/全屏广告-首页弹窗广告 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["权限提示","更新提示","全屏广告-首页弹窗广告","局部广告-首页右下角卡片悬浮窗","全屏广告-剩余话费弹窗广告"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-20 15:42:30]ℹ️ ⚡ 执行动作（中国联通 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/root/fresh/45ms {"kind":"action_performed","message":"⚡ 执行动作（中国联通 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/root/fresh/45ms","actionType":"clickNode","result":true,"durationMs":16,"…
- [12-20 15:42:31]⚠️ 🔁 点击后广告疑似仍在（com.sinovatech.unicom.ui · 开屏广告-全局 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E1-40m8w ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-20 15:42:38]ℹ️ 🧭 应用暂无规则（miui.systemui.plugin）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-20 15:42:41]ℹ️ ✅ 跳过结果确认（com.sinovatech.unicom.ui · 开屏广告-全局 · 规则）：目标消失+页面切换 · 11401ms 内取得证据 · E1-40m8w {"eventId":"E1-40m8w","appId":"com.sinovatech.unicom.ui","activityId":"com.sinovatech.unicom.basic.ui.activity.WelcomeClient","groupName":"开屏广告-全局","ruleName":"…
- [12-20 15:42:51]ℹ️ ❓ 规则未命中（com.sinovatech.unicom.ui）：42 轮评估未命中 · 组[订阅667·开屏广告-全局] · not_matched×28 · node_unavailable×10 · query_child_unavailable×4 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.sinovatech.unicom.basic.ui.activity.MainActivity","windowStartMs":1797752562637,"scans":42,"statuses":{"not_matched":28,"node_unavailable":10…
- [12-20 15:42:59]ℹ️ ❓ 规则未命中（com.sinovatech.unicom.ui）：124 轮评估未命中 · 组[订阅667·开屏广告-全局] · not_matched×120 · query_child_unavailable×1 · node_unavailable×3 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.sinovatech.unicom.basic.ui.activity.MainActivity","windowStartMs":1797752571165,"scans":124,"statuses":{"not_matched":120,"query_child_unavai…
- [12-20 15:43:03]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.sinovatech.unicom.ui）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-20 15:43:13]ℹ️ 🧭 应用暂无规则（com.lbe.security.miui）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-20 15:43:14]ℹ️ 🧱 规则未参与评估（com.lbe.security.miui）：已停用组[功能类-权限授予弹窗/权限提示-通知权限] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-权限授予弹窗","权限提示-通知权限"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-20 15:43:15]ℹ️ ❓ 规则未命中（com.sinovatech.unicom.ui）：29 轮评估未命中 · 组[订阅667·开屏广告-全局] · not_matched×22 · query_child_unavailable×3 · MatchTimeout×4 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.sinovatech.unicom.basic.ui.activity.WebDetailActivity","windowStartMs":1797752579379,"scans":29,"statuses":{"not_matched":22,"query_child_una…
- [12-20 15:44:06]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.sinovatech.unicom.ui）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-20 15:45:53]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-20 15:47:05]ℹ️ 🧭 应用暂无规则（com.miui.voiceassist）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-20 15:47:20]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme.lite）：24 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·青少年模式-全局] · not_matched×24 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.main.MainActivity","windowStartMs":1797752431066,"scans":24,"statuses":{"not_matched":24},"groups":["订阅667·开屏广告-全局","订阅6…
- [12-20 15:47:28]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme.lite）：112 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·青少年模式-全局] · not_matched×102 · node_unavailable×10 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.main.MainActivity","windowStartMs":1797752840426,"scans":112,"statuses":{"not_matched":102,"node_unavailable":10},"group…
- [12-20 15:47:30]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme.lite）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-20 15:48:30]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme.lite）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-20 15:49:31]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme.lite）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-20 15:50:31]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme.lite）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-20 15:51:32]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme.lite）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-20 15:52:32]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme.lite）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-20 15:53:33]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme.lite）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-20 15:54:27]ℹ️ 🧱 规则未参与评估（com.android.contacts）：已停用组[全屏广告-弹窗广告/更新提示] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告-弹窗广告","更新提示"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-20 15:54:49]ℹ️ 🧱 规则未参与评估（com.android.incallui）：已停用组[功能类-接通话时自动[录音]/功能类-通话时自动开[免提]] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-接通话时自动[录音]","功能类-通话时自动开[免提]"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-20 16:08:25]ℹ️ ❓ 规则未命中（com.baidu.searchbox.lite）：43 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×43 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.baidu.searchbox.MainActivity","windowStartMs":1797752421471,"scans":43,"statuses":{"not_matched":43},"groups":["订阅667·开屏广告-全局","订阅667·更新提示-全局…
- [12-20 16:08:25]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme.lite）：24 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·青少年模式-全局] · not_matched×21 · MatchTimeout×3 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.main.MainActivity","windowStartMs":1797752848655,"scans":24,"statuses":{"not_matched":21,"MatchTimeout":3},"groups":["订阅…
- [12-20 16:08:25]ℹ️ ❓ 规则未命中（com.xhey.xcamera）：181 轮评估未命中（节流汇总：2 窗口同款 · 自 1797752526403） · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×177 · node_unavailable×2 · query_child_unavailable×2 · 样本[规则0] ——上 {"activityId":"com.xhey.xcamera.ui.camera.picNew.PreviewActivity","windowStartMs":1797752526403,"scans":181,"statuses":{"not_matched":177,"node_unavailable":2,"…
- [12-20 16:08:25]ℹ️ ❓ 规则未命中（com.sinovatech.unicom.ui）：293 轮评估未命中（节流汇总：6 窗口同款 · 自 1797752595673） · 组[订阅667·开屏广告-全局] · not_matched×247 · node_unavailable×27 · query_child_unavailable×8 · MatchTimeout×11 · 样本[规则0] ——上传日志可帮我 {"activityId":"com.sinovatech.unicom.basic.ui.activity.MainActivity","windowStartMs":1797752595673,"scans":293,"statuses":{"not_matched":247,"node_unavailable":…

## 4. 异常与失败
- [12-20 15:37:50] 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := false，与首页「暂停防护」按钮语义一致）
- [12-20 15:38:26] 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := true，与首页「暂停防护」按钮语义一致）
- [12-20 15:42:31] 🔁 点击后广告疑似仍在（com.sinovatech.unicom.ui · 开屏广告-全局 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E1-40m8w ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- 上次崩溃堆栈: 无

## 5. 统计摘要
- 详细窗口(120 条内): 执行动作 1 · 动作失败 0 · 匹配未命中汇总 12 · 记录共 52 条
- 失败原因链: 规则未参与评估 10 · 点击后广告疑似仍在 1 · 引擎闸门拦截 11
- 跳过结果链: 已确认广告消失 1 · 结果未确认 0（eventId 关联动作行）
- 匹配性能窗口(最近样本): 事件→动作 45/45(n=1) · 事件→首扫 526/2187(n=64) · 动作API耗时 16/16(n=1)（p50/p95, ms）
- 检出通道窗口: 命中 n=1〔root 1〕｜地板补偿派发 1377 次
- 应用触发榜: 中国联通(com.sinovatech.unicom.ui) 1 次（动作执行口径，非确认跳过）

## 6. 日志说明
- 采集范围: 详细引擎日志表(上限 1200 条,本次取最近 120 条) + 触发记录表(上限 500 条,本次取 30 条) + 崩溃存档(≤20 份,非删除式读取)
- 统计口径: 「进程本次启动」计数为本次进程生命周期累计;「窗口」指本次上传所取日志条数范围;能耗口径与 7.15.14 一致(系数估算,非实测)
- 失败诊断链: 规则未参与评估(停用/不兼容/版本门槛/页面不适用) · 规则未命中(含首个未命中样本) · 动作失败(细分节点不可见/拒绝点击/手势缺失) · 点击后广告疑似仍在(代理信号) · 引擎闸门拦截
- 跳过结果状态机(v8.1.1): 动作成功后 8s 观察窗内——同规则不再命中或页面切换 → splash_dismissed；无后续证据 → result_unknown；同规则再次命中 → action_no_effect 链。同一 eventId 贯穿动作行与结果行
- 性能口径: p50/p95 为最近 64 个样本的分布，事件→动作为「事件到达→动作完成」粗口径（含排队），扫描→命中为单轮扫描内首个命中耗时
- 口径说明(v8.1.8): 「执行动作/触发/累计触发」= 动作执行成功，不等于广告确认消失；只有「已确认广告消失」才是确认口径（动作行与结果行经 eventId 关联）
- 脱敏说明: 手机号/身份证/邮箱/IPv4 在提交前后双层脱敏;屏幕内容不会上传;订阅与规则数据仅含包名/类名/选择器文本
