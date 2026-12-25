<!-- skip-ad-record:{"schema":2,"type":"engine-log","device":"1bbbcfe1","model":"Xiaomi 24129PN74C","android":"16","sdk":36,"ver":"2.1.49","code":98100,"ch":"72小时自动","at":"2026-12-25T11:26:03Z"} -->

## 0. 批次历史（本设备上传事务日志，最近 1 次）
| 时间 | 版本 | 动作 | 确认消失 | 未命中 | 失败 |
|---|---|---|---|---|---|
| 2026-12-25 19:26 | v2.1.49 | 3 | 3 | 20 | 0 |

## 1. 基本环境
- 应用: 开屏卫士 v2.1.49 (98100) · 通道 gkd
- 设备: Xiaomi 24129PN74C (dada), Android 16 (SDK 36)
- 上传设备号: 1bbbcfe1（安装内稳定随机标识，用于日志归并关联，非硬件标识）
- 引擎状态: 无障碍服务运行中
- 上传时前台应用: 
- 进程本次启动: 无障碍事件 2155 · 规则扫描 801 · 拦截总数(累计) 3
- 上传通道: 72小时自动
- 能耗估算: 1050 µWh（事件 2155×0.22 + 扫描 801×0.72，系数估算非实测）

## 2. 最新触发记录（最多 30 条）
- [12-25 19:25:49] ⚡ 执行动作（全球购骑士特权 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/root/fresh/25ms {"kind":"action_performed","message":"⚡ 执行动作（全球购骑士特权 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/root/fresh/25ms","actionType":"clickNode","result":true,"durationMs":1… · ✅已确认广告消失
- [12-25 19:05:27] ⚡ 执行动作（掌上道聚城 · 开屏广告 · 规则）：clickCenter · 成功 · 检出:/root/fresh/66ms {"kind":"action_performed","message":"⚡ 执行动作（掌上道聚城 · 开屏广告 · 规则）：clickCenter · 成功 · 检出:/root/fresh/66ms","actionType":"clickCenter","result":true,"durationMs":15… · ✅已确认广告消失
- [12-25 19:04:23] ⚡ 执行动作（今日水印相机 · 开屏广告-全局 · 规则）：clickCenter · 成功 · 检出:/event/fresh/81ms {"kind":"action_performed","message":"⚡ 执行动作（今日水印相机 · 开屏广告-全局 · 规则）：clickCenter · 成功 · 检出:/event/fresh/81ms","actionType":"clickCenter","result":true,"durationM… · ✅已确认广告消失

## 3. 详细执行记录（引擎日志最近 120 条，时间正序；表内保留最近 1200 条）
- [12-25 18:53:45]⚠️ 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := false，与首页「暂停防护」按钮语义一致）
- [12-25 18:53:45]ℹ️ 🧩 内嵌订阅已启用：id667的GKD订阅🚀（id=667 · 1014 款应用）
- [12-25 18:53:45]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-25 18:53:45]ℹ️ 📦 厂商预装应用补充规则已合入本地订阅（批次 v13）：新增 14 款：com.hihonor.cloudmusic、com.hihonor.youku.video、com.hihonor.health、cn.longniu.pages、com.chuange.youjia、com.yxl.medicinemanager、com.zhaopin.social、com.douban.frodo、c
- [12-25 18:53:45]ℹ️ 🛡️ 豆瓣开屏误触治理（#2237）：上游订阅坐标点击组已默认停用，官方安全规则（文本/控件面，无坐标）已合入本地订阅——需要坐标兜底可在订阅页按应用重开
- [12-25 18:53:45]ℹ️ 🛡️ 微信朋友圈误触治理（#2302）：上游订阅朋友圈规则组已默认停用（头像启发式坐标 + 任意页返回键 = 误触源），官方精准版已合入本地订阅（默认关：文字/结构点击 + 隐藏广告标记坐标限 3 次 + 返回键只救广告落地页）——需要朋友圈广告跳过的请在订阅页开启官方组
- [12-25 18:53:45]ℹ️ 🛡️ 拼多多 back 误触治理（#2804）：上游订阅弹窗广告规则组已默认停用（返回键动作挂在首页主框架上——点个人中心被弹回首页的误触源），官方安全版已合入本地订阅（只点结构关闭钮，绝不按返回键）——需要弹窗跳过的请在订阅页开启安全版组
- [12-25 18:53:46]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-25 18:53:46]ℹ️ ⏸ 防护已暂停（暂停期间不匹配不点击）
- [12-25 18:54:35]ℹ️ ⚙️ 后台隐藏 → 开
- [12-25 19:02:21]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-25 19:02:21]ℹ️ ✅ 全局规则组审计：3 组启用、全局规则 5 条——开屏广告-全局链路健康（普通应用由全局组兜底命中）
- [12-25 19:02:21]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-25 19:02:21]ℹ️ ⏸️ 扫描未执行（matching_disabled）——引擎闸门拦截，广告不会被处理
- [12-25 19:02:26]⚠️ 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := true，与首页「暂停防护」按钮语义一致）
- [12-25 19:02:32]ℹ️ 🧭 应用暂无规则（com.miui.securitycenter）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-25 19:02:32]ℹ️ 🧱 规则未参与评估（com.miui.securitycenter）：已停用组[功能类-USB安装应用,自动点击[继续安装]/功能类-禁止获取定位/功能类-使用返回退出时直接点击[退出] 等10组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-USB安装应用,自动点击[继续安装]","功能类-禁止获取定位","功能类-使用返回退出时直接点击[退出]","功能类-电量已低于20%","功能类-高敏感权限自动确定","功能类-应用信息页-自启动提示","功能类-自动允…
- [12-25 19:02:41]ℹ️ 🧭 应用暂无规则（com.android.quicksearchbox）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-25 19:02:41]ℹ️ 🧭 应用暂无规则（com.miui.personalassistant）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-25 19:04:23]ℹ️ ⚡ 执行动作（今日水印相机 · 开屏广告-全局 · 规则）：clickCenter · 成功 · 检出:/event/fresh/81ms {"kind":"action_performed","message":"⚡ 执行动作（今日水印相机 · 开屏广告-全局 · 规则）：clickCenter · 成功 · 检出:/event/fresh/81ms","actionType":"clickCenter","result":true,"durationM…
- [12-25 19:04:43]ℹ️ ⚙️ 跳过触发提示 → 关
- [12-25 19:04:48]ℹ️ ⚙️ 触发提示小气泡 → 开
- [12-25 19:05:15]ℹ️ ✅ 跳过结果确认（com.xhey.xcamera · 开屏广告-全局 · 规则）：目标消失+页面切换 · 52546ms 内取得证据 · E1-8q1pa {"eventId":"E1-8q1pa","appId":"com.xhey.xcamera","activityId":"com.xhey.xcamera.ui.camera.SplashActivity","groupName":"开屏广告-全局","ruleName":"","evidence":"目标消失+页…
- [12-25 19:05:24]ℹ️ 🧱 规则未参与评估（com.tencent.djcity）：已停用组[全屏广告-弹窗广告/功能类-[签到成功]弹窗] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告-弹窗广告","功能类-[签到成功]弹窗"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-25 19:05:27]ℹ️ ⚡ 执行动作（掌上道聚城 · 开屏广告 · 规则）：clickCenter · 成功 · 检出:/root/fresh/66ms {"kind":"action_performed","message":"⚡ 执行动作（掌上道聚城 · 开屏广告 · 规则）：clickCenter · 成功 · 检出:/root/fresh/66ms","actionType":"clickCenter","result":true,"durationMs":15…
- [12-25 19:06:20]ℹ️ ✅ 跳过结果确认（com.tencent.djcity · 开屏广告 · 规则）：页面切换 · 53289ms 内取得证据 · E2-8rfea {"eventId":"E2-8rfea","appId":"com.tencent.djcity","activityId":"com.tencent.djcity.activities.homepage.PortalActivity","groupName":"开屏广告","ruleName":"","eviden…
- [12-25 19:06:28]ℹ️ ❓ 规则未命中（com.hz.xqapp）：150 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×129 · node_unavailable×21 · 样本[规则0] ——上传日志可帮我们补规则 {"windowStartMs":1798196780763,"scans":150,"statuses":{"not_matched":129,"node_unavailable":21},"groups":["订阅667·开屏广告-全局","订阅667·更新提示-全局","订阅667·青少年模式-全局"],"sam…
- [12-25 19:06:48]ℹ️ ❓ 规则未命中（com.xayydy.newyear）：202 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×195 · node_unavailable×5 · query_child_unavailable×2 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.tencent.a.SetupInfoActivity","windowStartMs":1798196799763,"scans":202,"statuses":{"not_matched":195,"node_unavailable":5,"query_child_unavai…
- [12-25 19:06:50]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.xayydy.newyear）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-25 19:07:18]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-25 19:09:49]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-25 19:16:20]ℹ️ 🧱 规则未参与评估（com.tencent.wework）：已停用组[功能类-自动领红包/分段广告-顶部卡片广告/权限提示-悬浮窗] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动领红包","分段广告-顶部卡片广告","权限提示-悬浮窗"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-25 19:16:28]ℹ️ ❓ 规则未命中（com.tencent.wework）：249 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×236 · node_unavailable×9 · query_child_unavailable×4 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.tencent.wework.launch.LaunchSplashActivity","windowStartMs":1798197380947,"scans":249,"statuses":{"not_matched":236,"node_unavailable":9,"que…
- [12-25 19:16:30]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.wework）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-25 19:16:45]ℹ️ 🧭 应用暂无规则（com.android.quicksearchbox）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-25 19:16:45]ℹ️ 🧭 应用暂无规则（com.miui.personalassistant）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-25 19:18:45]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-25 19:18:45]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-25 19:21:24]ℹ️ 🧱 规则未参与评估（com.larus.nova）：已停用组[功能类-自动创建新对话/全屏广告] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动创建新对话","全屏广告"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-25 19:21:26]ℹ️ 🧭 应用暂无规则（com.sohu.inputmethod.sogou.xiaomi）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-25 19:21:33]ℹ️ ❓ 规则未命中（com.larus.nova）：277 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×265 · query_child_unavailable×2 · node_unavailable×10 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.larus.home.impl.MainActivity","windowStartMs":1798197685037,"scans":277,"statuses":{"not_matched":265,"query_child_unavailable":2,"node_unava…
- [12-25 19:21:35]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.larus.nova）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-25 19:22:35]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.larus.nova）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-25 19:23:22]ℹ️ 🧱 规则未参与评估（com.instagram.android）：已停用组[分段广告-信息流广告/功能类-自动点击[查看翻译]] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-信息流广告","功能类-自动点击[查看翻译]"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-25 19:23:24]ℹ️ 🧭 应用暂无规则（miui.systemui.plugin）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-25 19:23:31]ℹ️ ❓ 规则未命中（com.instagram.android）：178 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×166 · node_unavailable×12 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.instagram.mainactivity.InstagramMainActivity","windowStartMs":1798197803161,"scans":178,"statuses":{"not_matched":166,"node_unavailable":12},…
- [12-25 19:23:35]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.instagram.android）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-25 19:23:45]ℹ️ ❓ 规则未命中（com.instagram.android）：35 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · node_unavailable×5 · not_matched×25 · MatchTimeout×5 ——上传日志可帮我们补规则 {"activityId":"com.instagram.mainactivity.InstagramMainActivity","windowStartMs":1798197811245,"scans":35,"statuses":{"node_unavailable":5,"not_matched":25,"Mat…
- [12-25 19:23:53]ℹ️ ❓ 规则未命中（com.instagram.android）：560 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×560 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.instagram.mainactivity.InstagramMainActivity","windowStartMs":1798197825151,"scans":560,"statuses":{"not_matched":560},"groups":["订阅667·开屏广告-…
- [12-25 19:24:02]ℹ️ ❓ 规则未命中（com.instagram.android）：40 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×35 · MatchTimeout×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.instagram.mainactivity.InstagramMainActivity","windowStartMs":1798197833449,"scans":40,"statuses":{"not_matched":35,"MatchTimeout":5},"groups…
- [12-25 19:24:07]ℹ️ 🧭 应用暂无规则（com.google.android.youtube）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-25 19:24:07]ℹ️ 🧱 规则未参与评估（com.google.android.youtube）：已停用组[全屏广告-视频播放-跳过广告/全屏广告-视频播放-赞助商广告/全屏广告-会员广告 等16组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告-视频播放-跳过广告","全屏广告-视频播放-赞助商广告","全屏广告-会员广告","权限提示-通知权限","功能类-自动翻译评论","其他-关闭播放器无障碍辅助弹窗","功能类-关闭视频播放结束后的推荐视频","局部广告"…
- [12-25 19:24:50]ℹ️ 🧱 规则未参与评估（com.sankuai.meituan）：已停用组[更新提示/全屏广告-弹窗广告/评价提示-订单调查弹窗 等11组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["更新提示","全屏广告-弹窗广告","评价提示-订单调查弹窗","局部广告-悬浮广告","权限提示-定位权限","权限提示-通知权限","全屏广告-新人返场特惠","全屏广告-视频页弹窗广告","功能类-付款后自动点击完成","局部…
- [12-25 19:24:58]ℹ️ ❓ 规则未命中（com.sankuai.meituan）：91 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×91 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.meituan.android.pt.homepage.activity.MainActivity","windowStartMs":1798197890100,"scans":91,"statuses":{"not_matched":91},"groups":["订阅667·开屏…
- [12-25 19:25:00]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.sankuai.meituan）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-25 19:25:39]ℹ️ ❓ 规则未命中（com.sankuai.meituan）：5 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.sankuai.meituan.search.result.SearchResultActivity","windowStartMs":1798197898657,"scans":5,"statuses":{"not_matched":5},"groups":["订阅667·开屏广…
- [12-25 19:25:48]ℹ️ 🧱 规则未参与评估（com.black.unique）：已停用组[全屏广告-弹窗广告] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告-弹窗广告"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-25 19:25:49]ℹ️ ⚡ 执行动作（全球购骑士特权 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/root/fresh/25ms {"kind":"action_performed","message":"⚡ 执行动作（全球购骑士特权 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/root/fresh/25ms","actionType":"clickNode","result":true,"durationMs":1…
- [12-25 19:25:54]ℹ️ ❓ 规则未命中（com.work.naiyou）：197 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×182 · node_unavailable×15 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.network.naiyou.ui.activity.WelcomeActivity","windowStartMs":1798197792948,"scans":197,"statuses":{"not_matched":182,"node_unavailable":15},"g…
- [12-25 19:25:57]ℹ️ ✅ 跳过结果确认（com.black.unique · 开屏广告-全局 · 规则）：目标消失(同页规则不再命中) · 8013ms 内取得证据 · E3-9hmeq {"eventId":"E3-9hmeq","appId":"com.black.unique","groupName":"开屏广告-全局","ruleName":"","evidence":"目标消失(同页规则不再命中)","successAt":1798197949618,"settleAt":1798197957…
- [12-25 19:26:03]ℹ️ ❓ 规则未命中（com.xhey.xcamera）：70 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×70 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.xhey.xcamera.ui.camera.picNew.PreviewActivity","windowStartMs":1798196715616,"scans":70,"statuses":{"not_matched":70},"groups":["订阅667·开屏广告-全…
- [12-25 19:26:03]ℹ️ ❓ 规则未命中（com.hz.xqapp）：95 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · node_unavailable×20 · not_matched×70 · MatchTimeout×5 ——上传日志可帮我们补规则 {"windowStartMs":1798196788827,"scans":95,"statuses":{"node_unavailable":20,"not_matched":70,"MatchTimeout":5},"groups":["订阅667·开屏广告-全局","订阅667·更新提示-全局","订阅667·…
- [12-25 19:26:03]ℹ️ ❓ 规则未命中（com.xayydy.newyear）：47 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×40 · query_child_unavailable×2 · MatchTimeout×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.xayydy.appnest.MainActivity","windowStartMs":1798196808046,"scans":47,"statuses":{"not_matched":40,"query_child_unavailable":2,"MatchTimeout"…
- [12-25 19:26:03]ℹ️ ❓ 规则未命中（com.tencent.wework）：34 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×24 · node_unavailable×5 · MatchTimeout×5 · 样本[规则1] ——上传日志可帮我们补规则 {"activityId":"com.tencent.wework.msg.controller.MediaPreviewerActivity","windowStartMs":1798197388958,"scans":34,"statuses":{"not_matched":24,"node_unavailable…
- [12-25 19:26:03]ℹ️ ❓ 规则未命中（com.larus.nova）：40 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×30 · node_unavailable×5 · MatchTimeout×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.larus.home.impl.MainActivity","windowStartMs":1798197693225,"scans":40,"statuses":{"not_matched":30,"node_unavailable":5,"MatchTimeout":5},"g…
- [12-25 19:26:03]ℹ️ ❓ 规则未命中（com.work.naiyou）：10 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×10 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.network.naiyou.ui.activity.MainActivity","windowStartMs":1798197954252,"scans":10,"statuses":{"not_matched":10},"groups":["订阅667·开屏广告-全局","订阅…
- [12-25 19:26:03]ℹ️ ❓ 规则未命中（com.instagram.android）：442 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×442 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.instagram.mainactivity.InstagramMainActivity","windowStartMs":1798197842340,"scans":442,"statuses":{"not_matched":442},"groups":["订阅667·开屏广告-…
- [12-25 19:26:03]ℹ️ ❓ 规则未命中（com.sankuai.meituan）：29 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×29 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.sankuai.meituan.search.home.SearchActivity","windowStartMs":1798197939029,"scans":29,"statuses":{"not_matched":29},"groups":["订阅667·开屏广告"],"s…
- [12-25 19:26:03]ℹ️ ❓ 规则未命中（com.black.unique）：43 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · query_child_unavailable×1 · not_matched×37 · node_unavailable×5 · 样本[规则1] ——上传日志可帮我们补规则 {"activityId":"com.black.unique.feature.home.HomeActivity","windowStartMs":1798197961752,"scans":43,"statuses":{"query_child_unavailable":1,"not_matched":37,"no…

## 4. 异常与失败
- [12-25 18:53:45] 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := false，与首页「暂停防护」按钮语义一致）
- [12-25 19:02:26] 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := true，与首页「暂停防护」按钮语义一致）
- 上次崩溃堆栈: 无

## 5. 统计摘要
- 详细窗口(120 条内): 执行动作 3 · 动作失败 0 · 匹配未命中汇总 20 · 记录共 69 条
- 失败原因链: 规则未参与评估 12 · 点击后广告疑似仍在 0 · 引擎闸门拦截 9
- 跳过结果链: 已确认广告消失 3 · 结果未确认 0（eventId 关联动作行）
- 匹配性能窗口(最近样本): 事件→动作 66/66(n=3) · 事件→首扫 38/1298(n=64) · 动作API耗时 153/153(n=3)（p50/p95, ms）
- 检出通道窗口: 命中 n=3〔root 2 · event 1〕｜地板补偿派发 299 次
- 应用触发榜: 全球购骑士特权(com.black.unique) 1 次（动作执行口径，非确认跳过）
- 应用触发榜: 掌上道聚城(com.tencent.djcity) 1 次（动作执行口径，非确认跳过）
- 应用触发榜: 今日水印相机(com.xhey.xcamera) 1 次（动作执行口径，非确认跳过）

## 6. 日志说明
- 采集范围: 详细引擎日志表(上限 1200 条,本次取最近 120 条) + 触发记录表(上限 500 条,本次取 30 条) + 崩溃存档(≤20 份,非删除式读取)
- 统计口径: 「进程本次启动」计数为本次进程生命周期累计;「窗口」指本次上传所取日志条数范围;能耗口径与 7.15.14 一致(系数估算,非实测)
- 失败诊断链: 规则未参与评估(停用/不兼容/版本门槛/页面不适用) · 规则未命中(含首个未命中样本) · 动作失败(细分节点不可见/拒绝点击/手势缺失) · 点击后广告疑似仍在(代理信号) · 引擎闸门拦截
- 跳过结果状态机(v8.1.1): 动作成功后 8s 观察窗内——同规则不再命中或页面切换 → splash_dismissed；无后续证据 → result_unknown；同规则再次命中 → action_no_effect 链。同一 eventId 贯穿动作行与结果行
- 性能口径: p50/p95 为最近 64 个样本的分布，事件→动作为「事件到达→动作完成」粗口径（含排队），扫描→命中为单轮扫描内首个命中耗时
- 口径说明(v8.1.8): 「执行动作/触发/累计触发」= 动作执行成功，不等于广告确认消失；只有「已确认广告消失」才是确认口径（动作行与结果行经 eventId 关联）
- 脱敏说明: 手机号/身份证/邮箱/IPv4 在提交前后双层脱敏;屏幕内容不会上传;订阅与规则数据仅含包名/类名/选择器文本
