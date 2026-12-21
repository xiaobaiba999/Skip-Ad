<!-- skip-ad-record:{"schema":2,"type":"engine-log","device":"1fb7aafd","model":"OnePlus PMS110","android":"17","sdk":37,"ver":"2.1.47","code":97900,"ch":"72小时自动","at":"2026-12-21T12:03:11Z"} -->

## 0. 批次历史（本设备上传事务日志，最近 1 次）
| 时间 | 版本 | 动作 | 确认消失 | 未命中 | 失败 |
|---|---|---|---|---|---|
| 2026-12-21 20:03 | v2.1.47 | 2 | 2 | 28 | 0 |

## 1. 基本环境
- 应用: 开屏卫士 v2.1.47 (97900) · 通道 gkd
- 设备: OnePlus PMS110 (OP64F1L1), Android 17 (SDK 37)
- 上传设备号: 1fb7aafd（安装内稳定随机标识，用于日志归并关联，非硬件标识）
- 引擎状态: 无障碍服务运行中
- 上传时前台应用: 
- 进程本次启动: 无障碍事件 2373 · 规则扫描 1038 · 拦截总数(累计) 2
- 上传通道: 72小时自动
- 能耗估算: 1269 µWh（事件 2373×0.22 + 扫描 1038×0.72，系数估算非实测）

## 2. 最新触发记录（最多 30 条）
- [12-21 17:03:00] ⚡ 执行动作（钉钉 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/root/fresh/47ms {"kind":"action_performed","message":"⚡ 执行动作（钉钉 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/root/fresh/47ms","actionType":"clickNode","result":true,"durationMs":10,"de… · 🔁点击后广告疑似仍在
- [12-21 16:29:25] ⚡ 执行动作（葫芦侠 · 开屏广告-全局 · 规则）：clickCenter · 成功 · 检出:/root/fresh/15ms {"kind":"action_performed","message":"⚡ 执行动作（葫芦侠 · 开屏广告-全局 · 规则）：clickCenter · 成功 · 检出:/root/fresh/15ms","actionType":"clickCenter","result":true,"durationMs":1… · ✅已确认广告消失

## 3. 详细执行记录（引擎日志最近 120 条，时间正序；表内保留最近 1200 条）
- [12-21 16:27:44]⚠️ 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := false，与首页「暂停防护」按钮语义一致）
- [12-21 16:27:44]ℹ️ 🧩 内嵌订阅已启用：id667的GKD订阅🚀（id=667 · 1014 款应用）
- [12-21 16:27:44]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-21 16:27:44]ℹ️ 📦 厂商预装应用补充规则已合入本地订阅（批次 v13）：新增 14 款：com.hihonor.cloudmusic、com.hihonor.youku.video、com.hihonor.health、cn.longniu.pages、com.chuange.youjia、com.yxl.medicinemanager、com.zhaopin.social、com.douban.frodo、c
- [12-21 16:27:44]ℹ️ 🛡️ 豆瓣开屏误触治理（#2237）：上游订阅坐标点击组已默认停用，官方安全规则（文本/控件面，无坐标）已合入本地订阅——需要坐标兜底可在订阅页按应用重开
- [12-21 16:27:44]ℹ️ 🛡️ 微信朋友圈误触治理（#2302）：上游订阅朋友圈规则组已默认停用（头像启发式坐标 + 任意页返回键 = 误触源），官方精准版已合入本地订阅（默认关：文字/结构点击 + 隐藏广告标记坐标限 3 次 + 返回键只救广告落地页）——需要朋友圈广告跳过的请在订阅页开启官方组
- [12-21 16:27:44]ℹ️ 🛡️ 拼多多 back 误触治理（#2804）：上游订阅弹窗广告规则组已默认停用（返回键动作挂在首页主框架上——点个人中心被弹回首页的误触源），官方安全版已合入本地订阅（只点结构关闭钮，绝不按返回键）——需要弹窗跳过的请在订阅页开启安全版组
- [12-21 16:27:44]ℹ️ ⏸ 防护已暂停（暂停期间不匹配不点击）
- [12-21 16:27:45]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-21 16:28:57]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-21 16:28:57]ℹ️ ✅ 全局规则组审计：3 组启用、全局规则 4 条——开屏广告-全局链路健康（普通应用由全局组兜底命中）
- [12-21 16:28:57]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-21 16:28:57]ℹ️ ⏸️ 扫描未执行（matching_disabled）——引擎闸门拦截，广告不会被处理
- [12-21 16:29:02]⚠️ 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := true，与首页「暂停防护」按钮语义一致）
- [12-21 16:29:25]ℹ️ ⚡ 执行动作（葫芦侠 · 开屏广告-全局 · 规则）：clickCenter · 成功 · 检出:/root/fresh/15ms {"kind":"action_performed","message":"⚡ 执行动作（葫芦侠 · 开屏广告-全局 · 规则）：clickCenter · 成功 · 检出:/root/fresh/15ms","actionType":"clickCenter","result":true,"durationMs":1…
- [12-21 16:29:59]ℹ️ ⚙️ 跳过触发提示 → 关
- [12-21 16:30:14]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-21 16:33:50]ℹ️ 🧭 应用暂无规则（hello.litiaotiao.app）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-21 16:34:36]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-21 17:01:09]ℹ️ 🧱 规则未参与评估（com.tencent.mm）：已停用组[分段广告-朋友圈广告/功能类-微信设备快捷登录/功能类-自动授权登录 等45组] · 当前页面(ChattingUI)不适用规则 17 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-朋友圈广告","功能类-微信设备快捷登录","功能类-自动授权登录","功能类-微信读书网页版扫码登录自动授权","功能类-自动领取红包","功能类-自动[关闭]已抢完的红包","功能类-自动[选中]发送原图","功能类-…
- [12-21 17:01:09]ℹ️ 🧭 应用暂无规则（com.baidu.input_oppo）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-21 17:01:28]ℹ️ 🧱 规则未参与评估（com.tencent.wework）：已停用组[功能类-自动领红包/分段广告-顶部卡片广告/权限提示-悬浮窗] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动领红包","分段广告-顶部卡片广告","权限提示-悬浮窗"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-21 17:01:28]ℹ️ ✅ 跳过结果确认（com.huluxia.gametools · 开屏广告-全局 · 规则）：目标消失+页面切换 · 1922297ms 内取得证据 · E1-76udr {"eventId":"E1-76udr","appId":"com.huluxia.gametools","activityId":"com.huluxia.gametools.ui.ToolSplashActivity","groupName":"开屏广告-全局","ruleName":"","evidence":…
- [12-21 17:02:17]ℹ️ ❓ 规则未命中（com.tencent.wework）：209 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×204 · node_unavailable×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.tencent.wework.launch.WwMainActivity","windowStartMs":1797843688264,"scans":209,"statuses":{"not_matched":204,"node_unavailable":5},"groups":…
- [12-21 17:02:59]ℹ️ 🧱 规则未参与评估（com.kugou.android.lite）：已停用组[全屏广告/分段广告-我的页面-右侧悬浮反馈图标/更新提示 等7组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告","分段广告-我的页面-右侧悬浮反馈图标","更新提示","功能类-播放页听歌领VIP","评价提示","分段广告-评论区广告","局部广告"],"versionFilteredRules":0,"activityFilt…
- [12-21 17:03:00]ℹ️ 🧱 规则未参与评估（com.alibaba.android.rimet）：已停用组[局部广告-消息列表上方广告/功能类-文件即将过期提示/功能类-自动点击原图 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["局部广告-消息列表上方广告","功能类-文件即将过期提示","功能类-自动点击原图","更新提示","功能类-扫码自动登录桌面版"],"versionFilteredRules":0,"activityFilteredRules":…
- [12-21 17:03:00]ℹ️ ⚡ 执行动作（钉钉 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/root/fresh/47ms {"kind":"action_performed","message":"⚡ 执行动作（钉钉 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/root/fresh/47ms","actionType":"clickNode","result":true,"durationMs":10,"de…
- [12-21 17:03:00]⚠️ 🔁 点击后广告疑似仍在（com.alibaba.android.rimet · 开屏广告-全局 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E2-8e109 ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-21 17:03:08]ℹ️ 🧱 规则未参与评估（com.android.contacts）：已停用组[全屏广告-弹窗广告/更新提示] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告-弹窗广告","更新提示"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-21 17:03:10]ℹ️ ❓ 规则未命中（com.tencent.wework）：186 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×186 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.tencent.wework.msg.controller.DepartmentGropMessageListActivity","windowStartMs":1797843737421,"scans":186,"statuses":{"not_matched":186},"gr…
- [12-21 17:03:10]ℹ️ ✅ 跳过结果确认（com.alibaba.android.rimet · 开屏广告-全局 · 规则）：目标消失+页面切换 · 9746ms 内取得证据 · E2-8e109 {"eventId":"E2-8e109","appId":"com.alibaba.android.rimet","activityId":"com.alibaba.android.rimet.biz.SplashActivity","groupName":"开屏广告-全局","ruleName":"","evide…
- [12-21 17:03:18]ℹ️ ❓ 规则未命中（com.tencent.wework）：283 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×267 · query_child_unavailable×6 · node_unavailable×10 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.tencent.wework.launch.WwMainActivity","windowStartMs":1797843790506,"scans":283,"statuses":{"not_matched":267,"query_child_unavailable":6,"no…
- [12-21 17:03:21]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.wework）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-21 17:04:54]ℹ️ ❓ 规则未命中（com.alibaba.android.rimet）：108 轮评估未命中 · 组[订阅667·开屏广告-全局] · not_matched×95 · node_unavailable×13 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.alibaba.android.search.activity.GlobalSearchActivity","windowStartMs":1797843886891,"scans":108,"statuses":{"not_matched":95,"node_unavailabl…
- [12-21 17:04:56]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.alibaba.android.rimet）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-21 17:05:18]ℹ️ ❓ 规则未命中（com.android.incallui）：193 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×184 · node_unavailable×9 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.android.incallui.OplusInCallActivity","windowStartMs":1797843910469,"scans":193,"statuses":{"not_matched":184,"node_unavailable":9},"groups":…
- [12-21 17:05:27]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.android.incallui）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-21 17:05:28]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-21 17:05:52]ℹ️ ❓ 规则未命中（com.android.incallui）：35 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · node_unavailable×10 · not_matched×20 · MatchTimeout×5 ——上传日志可帮我们补规则 {"activityId":"com.android.incallui.OplusInCallActivity","windowStartMs":1797843918474,"scans":35,"statuses":{"node_unavailable":10,"not_matched":20,"MatchTimeo…
- [12-21 17:06:27]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-21 17:10:13]⚠️ ⚠️ 无障碍服务已断开（系统回收/手动关闭）
- [12-21 17:10:17]⚠️ 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := false，与首页「暂停防护」按钮语义一致）
- [12-21 17:49:49]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-21 17:49:49]ℹ️ ⏸️ 扫描未执行（matching_disabled）——引擎闸门拦截，广告不会被处理
- [12-21 17:49:50]⚠️ ⚠️ 无障碍服务已断开（系统回收/手动关闭）
- [12-21 19:33:11]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-21 19:33:11]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-21 19:33:11]ℹ️ ⏸️ 扫描未执行（matching_disabled）——引擎闸门拦截，广告不会被处理
- [12-21 19:33:13]⚠️ ⚠️ 无障碍服务已断开（系统回收/手动关闭）
- [12-21 19:33:13]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-21 19:33:13]ℹ️ ✅ 全局规则组审计：3 组启用、全局规则 5 条——开屏广告-全局链路健康（普通应用由全局组兜底命中）
- [12-21 19:33:16]⚠️ 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := true，与首页「暂停防护」按钮语义一致）
- [12-21 19:44:28]ℹ️ 🧱 规则未参与评估（com.tencent.wework）：已停用组[功能类-自动领红包/分段广告-顶部卡片广告/权限提示-悬浮窗] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动领红包","分段广告-顶部卡片广告","权限提示-悬浮窗"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-21 19:44:37]ℹ️ ❓ 规则未命中（com.tencent.wework）：338 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×327 · query_child_unavailable×6 · node_unavailable×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.tencent.wework.launch.WwMainActivity","windowStartMs":1797853468785,"scans":338,"statuses":{"not_matched":327,"query_child_unavailable":6,"no…
- [12-21 19:44:38]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.wework）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-21 19:44:56]ℹ️ 🧱 规则未参与评估（com.ss.android.ugc.aweme.lite）：已停用组[更新提示/功能类-功能体验邀请弹窗/局部广告-打招呼表情 等13组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["更新提示","功能类-功能体验邀请弹窗","局部广告-打招呼表情","全屏广告-朋友推荐弹窗","权限提示-通知权限","功能类-选择图片时自动勾选原图","全屏广告","全屏广告-添加桌面小组件","功能类-刷到推广视频时[上滑]…
- [12-21 19:45:05]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme.lite）：192 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·青少年模式-全局] · not_matched×185 · node_unavailable×7 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.main.MainActivity","windowStartMs":1797853496975,"scans":192,"statuses":{"not_matched":185,"node_unavailable":7},"groups…
- [12-21 19:45:07]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme.lite）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-21 19:45:35]ℹ️ 🧭 应用暂无规则（com.baidu.input_oppo）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-21 19:46:08]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme.lite）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-21 19:46:23]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme.lite）：24 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·青少年模式-全局] · node_unavailable×5 · not_matched×15 · MatchTimeout×4 · 样本[规则1] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.main.MainActivity","windowStartMs":1797853505472,"scans":24,"statuses":{"node_unavailable":5,"not_matched":15,"MatchTime…
- [12-21 19:46:31]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme.lite）：50 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·青少年模式-全局] · not_matched×50 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.main.MainActivity","windowStartMs":1797853583607,"scans":50,"statuses":{"not_matched":50},"groups":["订阅667·开屏广告-全局","订阅6…
- [12-21 19:47:08]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme.lite）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-21 19:48:04]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme.lite）：14 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·青少年模式-全局] · not_matched×10 · query_child_unavailable×1 · MatchTimeout×3 · 样本[规则2] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.main.MainActivity","windowStartMs":1797853591610,"scans":14,"statuses":{"not_matched":10,"query_child_unavailable":1,"Ma…
- [12-21 19:48:12]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme.lite）：124 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·青少年模式-全局] · not_matched×116 · node_unavailable×8 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.main.MainActivity","windowStartMs":1797853684341,"scans":124,"statuses":{"not_matched":116,"node_unavailable":8},"groups…
- [12-21 19:48:14]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme.lite）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-21 19:48:25]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme.lite）：28 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·青少年模式-全局] · not_matched×24 · MatchTimeout×4 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.search.activity.SearchResultActivity","windowStartMs":1797853692411,"scans":28,"statuses":{"not_matched":24,"MatchTimeou…
- [12-21 19:48:33]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme.lite）：163 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·青少年模式-全局] · not_matched×146 · query_child_unavailable×9 · node_unavailable×8 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.detail.ui.DetailActivity","windowStartMs":1797853705373,"scans":163,"statuses":{"not_matched":146,"query_child_unavailab…
- [12-21 19:49:14]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme.lite）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-21 19:50:15]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme.lite）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-21 19:51:15]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme.lite）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-21 19:52:15]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme.lite）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-21 19:53:20]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme.lite）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-21 19:54:20]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme.lite）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-21 19:55:21]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme.lite）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-21 19:56:21]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme.lite）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-21 19:56:34]ℹ️ 🧱 规则未参与评估（com.tencent.mm）：已停用组[分段广告-朋友圈广告/功能类-微信设备快捷登录/功能类-自动授权登录 等45组] · 当前页面(LauncherUI)不适用规则 17 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-朋友圈广告","功能类-微信设备快捷登录","功能类-自动授权登录","功能类-微信读书网页版扫码登录自动授权","功能类-自动领取红包","功能类-自动[关闭]已抢完的红包","功能类-自动[选中]发送原图","功能类-…
- [12-21 19:56:53]ℹ️ 🧱 规则未参与评估（com.eg.android.AlipayGphone）：已停用组[全屏广告-关闭花呗升级弹窗/权限提示-定位权限/权限提示-通知权限 等26组] · 当前页面(AlipayLogin)不适用规则 2 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告-关闭花呗升级弹窗","权限提示-定位权限","权限提示-通知权限","更新提示-版本更新弹窗","全屏广告-小组件弹窗","全屏广告-借呗消费信贷协议","功能类-支付后自动点击完成","全屏广告-弹窗广告","全屏广告-…
- [12-21 19:56:57]ℹ️ ❓ 规则未命中（com.tencent.mm）：161 轮评估未命中 · 组[本地·分段广告-朋友圈广告] · not_matched×68 · PrerequisitePending×92 · query_child_unavailable×1 · 样本[①点击[广告]] ——上传日志可帮我们补规则 {"activityId":"com.tencent.mm.plugin.sns.ui.improve.ImproveSnsTimelineUI","windowStartMs":1797854195729,"scans":161,"statuses":{"not_matched":68,"PrerequisitePe…
- [12-21 19:57:02]ℹ️ 🧭 应用暂无规则（com.baidu.input_oppo）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-21 19:57:09]ℹ️ ❓ 规则未命中（com.tencent.mm）：65 轮评估未命中 · 组[订阅667·开屏广告-微信小程序 / 本地·分段广告-朋友圈广告 / 本地·全屏广告-小程序插屏广告 / 本地·全屏广告-小程序激励视频] · not_matched×40 · PrerequisitePending×23 · query_child_unavailable×2 · 样本[规则0] ——上传日志可帮我们补规 {"windowStartMs":1797854217879,"scans":65,"statuses":{"not_matched":40,"PrerequisitePending":23,"query_child_unavailable":2},"groups":["订阅667·开屏广告-微信小程序","本地·分段…
- [12-21 19:57:14]ℹ️ 🧱 规则未参与评估（com.ss.android.ugc.aweme.lite）：已停用组[更新提示/功能类-功能体验邀请弹窗/局部广告-打招呼表情 等13组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["更新提示","功能类-功能体验邀请弹窗","局部广告-打招呼表情","全屏广告-朋友推荐弹窗","权限提示-通知权限","功能类-选择图片时自动勾选原图","全屏广告","全屏广告-添加桌面小组件","功能类-刷到推广视频时[上滑]…
- [12-21 19:57:25]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme.lite）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-21 19:58:21]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme.lite）：23 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·青少年模式-全局] · not_matched×19 · MatchTimeout×4 · 样本[规则1] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.main.MainActivity","windowStartMs":1797854276766,"scans":23,"statuses":{"not_matched":19,"MatchTimeout":4},"groups":["订阅…
- [12-21 19:58:29]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme.lite）：128 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·青少年模式-全局] · not_matched×113 · query_child_unavailable×7 · node_unavailable×8 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.main.MainActivity","windowStartMs":1797854301141,"scans":128,"statuses":{"not_matched":113,"query_child_unavailable":7,"…
- [12-21 19:58:31]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme.lite）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-21 19:59:28]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme.lite）：32 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·青少年模式-全局] · query_child_unavailable×6 · not_matched×22 · MatchTimeout×4 · 样本[规则2] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.main.MainActivity","windowStartMs":1797854309148,"scans":32,"statuses":{"query_child_unavailable":6,"not_matched":22,"Ma…
- [12-21 19:59:36]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme.lite）：148 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·青少年模式-全局] · not_matched×129 · node_unavailable×14 · query_child_unavailable×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.main.MainActivity","windowStartMs":1797854368704,"scans":148,"statuses":{"not_matched":129,"node_unavailable":14,"query_…
- [12-21 19:59:39]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme.lite）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-21 20:00:40]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme.lite）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-21 20:01:40]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme.lite）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-21 20:01:46]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme.lite）：24 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·青少年模式-全局] · query_child_unavailable×12 · not_matched×10 · MatchTimeout×2 · 样本[规则2] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.main.MainActivity","windowStartMs":1797854376762,"scans":24,"statuses":{"query_child_unavailable":12,"not_matched":10,"M…
- [12-21 20:01:55]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme.lite）：103 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·青少年模式-全局] · not_matched×96 · node_unavailable×4 · query_child_unavailable×3 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.main.MainActivity","windowStartMs":1797854506788,"scans":103,"statuses":{"not_matched":96,"node_unavailable":4,"query_ch…
- [12-21 20:02:12]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme.lite）：12 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·青少年模式-全局] · not_matched×5 · MatchTimeout×7 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.main.MainActivity","windowStartMs":1797854515402,"scans":12,"statuses":{"not_matched":5,"MatchTimeout":7},"groups":["订阅6…
- [12-21 20:02:20]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme.lite）：112 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·青少年模式-全局] · not_matched×101 · node_unavailable×11 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.main.MainActivity","windowStartMs":1797854532743,"scans":112,"statuses":{"not_matched":101,"node_unavailable":11},"group…
- [12-21 20:02:40]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme.lite）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-21 20:03:11]ℹ️ ❓ 规则未命中（com.tencent.wework）：44 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×32 · node_unavailable×5 · query_child_unavailable×2 · MatchTimeout×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.tencent.wework.msg.controller.MediaPreviewerActivity","windowStartMs":1797853477182,"scans":44,"statuses":{"not_matched":32,"node_unavailable…
- [12-21 20:03:11]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme.lite）：228 轮评估未命中（节流汇总：3 窗口同款 · 自 1797854540915） · 组[订阅667·开屏广告-全局 / 订阅667·青少年模式-全局] · not_matched×189 · node_unavailable×20 · MatchTimeout×11 · query_child_unavailable {"activityId":"com.ss.android.ugc.aweme.main.MainActivity","windowStartMs":1797854540915,"scans":228,"statuses":{"not_matched":189,"node_unavailable":20,"MatchT…
- [12-21 20:03:11]ℹ️ ❓ 规则未命中（com.tencent.mm）：28 轮评估未命中 · 组[本地·分段广告-朋友圈广告] · not_matched×12 · PrerequisitePending×16 · 样本[①点击[广告]] ——上传日志可帮我们补规则 {"activityId":"com.tencent.mm.plugin.sns.ui.improve.ImproveSnsTimelineUI","windowStartMs":1797854229493,"scans":28,"statuses":{"not_matched":12,"PrerequisitePen…
- [12-21 20:03:11]ℹ️ ❓ 规则未命中（com.eg.android.AlipayGphone）：48 轮评估未命中 · 组[本地·开屏广告] · not_matched×48 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.eg.android.AlipayGphone.AlipayLogin","windowStartMs":1797854213081,"scans":48,"statuses":{"not_matched":48},"groups":["本地·开屏广告"],"sampleRule"…

## 4. 异常与失败
- [12-21 16:27:44] 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := false，与首页「暂停防护」按钮语义一致）
- [12-21 16:29:02] 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := true，与首页「暂停防护」按钮语义一致）
- [12-21 17:03:00] 🔁 点击后广告疑似仍在（com.alibaba.android.rimet · 开屏广告-全局 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E2-8e109 ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-21 17:10:13] ⚠️ 无障碍服务已断开（系统回收/手动关闭）
- [12-21 17:10:17] 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := false，与首页「暂停防护」按钮语义一致）
- [12-21 17:49:50] ⚠️ 无障碍服务已断开（系统回收/手动关闭）
- [12-21 19:33:13] ⚠️ 无障碍服务已断开（系统回收/手动关闭）
- [12-21 19:33:16] 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := true，与首页「暂停防护」按钮语义一致）
- 上次崩溃堆栈: 无

## 5. 统计摘要
- 详细窗口(120 条内): 执行动作 2 · 动作失败 0 · 匹配未命中汇总 28 · 记录共 100 条
- 失败原因链: 规则未参与评估 13 · 点击后广告疑似仍在 1 · 引擎闸门拦截 28
- 跳过结果链: 已确认广告消失 2 · 结果未确认 0（eventId 关联动作行）
- 检出通道窗口: 地板补偿派发 891 次
- 应用触发榜: 钉钉(com.alibaba.android.rimet) 1 次（动作执行口径，非确认跳过）
- 应用触发榜: 葫芦侠(com.huluxia.gametools) 1 次（动作执行口径，非确认跳过）

## 6. 日志说明
- 采集范围: 详细引擎日志表(上限 1200 条,本次取最近 120 条) + 触发记录表(上限 500 条,本次取 30 条) + 崩溃存档(≤20 份,非删除式读取)
- 统计口径: 「进程本次启动」计数为本次进程生命周期累计;「窗口」指本次上传所取日志条数范围;能耗口径与 7.15.14 一致(系数估算,非实测)
- 失败诊断链: 规则未参与评估(停用/不兼容/版本门槛/页面不适用) · 规则未命中(含首个未命中样本) · 动作失败(细分节点不可见/拒绝点击/手势缺失) · 点击后广告疑似仍在(代理信号) · 引擎闸门拦截
- 跳过结果状态机(v8.1.1): 动作成功后 8s 观察窗内——同规则不再命中或页面切换 → splash_dismissed；无后续证据 → result_unknown；同规则再次命中 → action_no_effect 链。同一 eventId 贯穿动作行与结果行
- 性能口径: p50/p95 为最近 64 个样本的分布，事件→动作为「事件到达→动作完成」粗口径（含排队），扫描→命中为单轮扫描内首个命中耗时
- 口径说明(v8.1.8): 「执行动作/触发/累计触发」= 动作执行成功，不等于广告确认消失；只有「已确认广告消失」才是确认口径（动作行与结果行经 eventId 关联）
- 脱敏说明: 手机号/身份证/邮箱/IPv4 在提交前后双层脱敏;屏幕内容不会上传;订阅与规则数据仅含包名/类名/选择器文本
