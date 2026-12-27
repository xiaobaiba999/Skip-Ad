<!-- skip-ad-record:{"schema":2,"type":"engine-log","device":"b45b6bca","model":"HONOR BRT-AN00","android":"17","sdk":37,"ver":"2.1.49","code":98100,"ch":"72小时自动","at":"2026-12-27T06:00:09Z"} -->

## 0. 批次历史（本设备上传事务日志，最近 1 次）
| 时间 | 版本 | 动作 | 确认消失 | 未命中 | 失败 |
|---|---|---|---|---|---|
| 2026-12-27 14:00 | v2.1.49 | 1 | 1 | 21 | 0 |

## 1. 基本环境
- 应用: 开屏卫士 v2.1.49 (98100) · 通道 gkd
- 设备: HONOR BRT-AN00 (HNBRT), Android 17 (SDK 37)
- 上传设备号: b45b6bca（安装内稳定随机标识，用于日志归并关联，非硬件标识）
- 引擎状态: 无障碍服务运行中
- 上传时前台应用: 
- 进程本次启动: 无障碍事件 5745 · 规则扫描 1602 · 拦截总数(累计) 1
- 上传通道: 72小时自动
- 能耗估算: 2416 µWh（事件 5745×0.22 + 扫描 1602×0.72，系数估算非实测）

## 2. 最新触发记录（最多 30 条）
- [12-27 12:36:24] ⚡ 执行动作（中国移动 · 开屏广告 · 规则）：clickCenter · 成功 · 检出:/root/fresh/115ms {"kind":"action_performed","message":"⚡ 执行动作（中国移动 · 开屏广告 · 规则）：clickCenter · 成功 · 检出:/root/fresh/115ms","actionType":"clickCenter","result":true,"durationMs":15… · 🔁点击后广告疑似仍在

## 3. 详细执行记录（引擎日志最近 120 条，时间正序；表内保留最近 1200 条）
- [12-27 12:03:50]ℹ️ 🧩 内嵌订阅已启用：id667的GKD订阅🚀（id=667 · 1014 款应用）
- [12-27 12:03:50]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-27 12:03:50]ℹ️ 📦 厂商预装应用补充规则已合入本地订阅（批次 v13）：新增 14 款：com.hihonor.cloudmusic、com.hihonor.youku.video、com.hihonor.health、cn.longniu.pages、com.chuange.youjia、com.yxl.medicinemanager、com.zhaopin.social、com.douban.frodo、c
- [12-27 12:03:50]ℹ️ 🛡️ 豆瓣开屏误触治理（#2237）：上游订阅坐标点击组已默认停用，官方安全规则（文本/控件面，无坐标）已合入本地订阅——需要坐标兜底可在订阅页按应用重开
- [12-27 12:03:50]ℹ️ 🛡️ 微信朋友圈误触治理（#2302）：上游订阅朋友圈规则组已默认停用（头像启发式坐标 + 任意页返回键 = 误触源），官方精准版已合入本地订阅（默认关：文字/结构点击 + 隐藏广告标记坐标限 3 次 + 返回键只救广告落地页）——需要朋友圈广告跳过的请在订阅页开启官方组
- [12-27 12:03:50]ℹ️ 🛡️ 拼多多 back 误触治理（#2804）：上游订阅弹窗广告规则组已默认停用（返回键动作挂在首页主框架上——点个人中心被弹回首页的误触源），官方安全版已合入本地订阅（只点结构关闭钮，绝不按返回键）——需要弹窗跳过的请在订阅页开启安全版组
- [12-27 12:03:52]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-27 12:03:57]ℹ️ 🔔 发现新版本 v2.1.77（顶部横幅已提示，下载见「版本」页）
- [12-27 12:05:07]ℹ️ ⚙️ 后台隐藏 → 开
- [12-27 12:05:28]ℹ️ ⚙️ 仅名单内生效 → 开
- [12-27 12:05:42]ℹ️ ⚙️ 无障碍也让路（局部关闭） → 开
- [12-27 12:11:33]ℹ️ ⏸️ 扫描未执行（matching_disabled）——引擎闸门拦截，广告不会被处理
- [12-27 12:11:33]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-27 12:11:33]ℹ️ ✅ 全局规则组审计：3 组启用、全局规则 4 条——开屏广告-全局链路健康（普通应用由全局组兜底命中）
- [12-27 12:11:33]ℹ️ 🧭 应用暂无规则（com.android.settings）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-27 12:11:33]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-27 12:11:34]ℹ️ ▶ 防护已恢复（匹配+点击全开）
- [12-27 12:11:36]ℹ️ 🧭 应用暂无规则（com.hihonor.android.launcher）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-27 12:11:36]ℹ️ 🧱 规则未参与评估（com.hihonor.android.launcher）：已停用组[功能类-[不]添加小部件到桌面] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-[不]添加小部件到桌面"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-27 12:11:59]ℹ️ 🧱 规则未参与评估（com.hihonor.systemmanager）：已停用组[功能类-自动禁止应用跳转] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动禁止应用跳转"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-27 12:12:37]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-27 12:23:33]ℹ️ 🧭 应用暂无规则（com.android.settings）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-27 12:23:33]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-27 12:23:33]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-27 12:23:55]ℹ️ 🧱 规则未参与评估（com.hihonor.systemmanager）：已停用组[功能类-自动禁止应用跳转] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动禁止应用跳转"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-27 12:24:39]ℹ️ 🧭 应用暂无规则（com.hihonor.android.launcher）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-27 12:24:39]ℹ️ 🧱 规则未参与评估（com.hihonor.android.launcher）：已停用组[功能类-[不]添加小部件到桌面] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-[不]添加小部件到桌面"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-27 12:25:57]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-27 12:25:57]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-27 12:32:31]ℹ️ 🧱 规则未参与评估（com.eg.android.AlipayGphone）：已停用组[全屏广告-关闭花呗升级弹窗/权限提示-定位权限/权限提示-通知权限 等26组] · 当前页面(AlipayLogin)不适用规则 2 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告-关闭花呗升级弹窗","权限提示-定位权限","权限提示-通知权限","更新提示-版本更新弹窗","全屏广告-小组件弹窗","全屏广告-借呗消费信贷协议","功能类-支付后自动点击完成","全屏广告-弹窗广告","全屏广告-…
- [12-27 12:32:34]ℹ️ 🧱 规则未参与评估（com.ss.android.ugc.aweme）：已停用组[局部广告/更新提示-关闭更新弹窗/功能类-自动[查看原图] 等30组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["局部广告","更新提示-关闭更新弹窗","功能类-自动[查看原图]","权限提示-通知权限","功能类-自动勾选原图","其他-休息提醒","全屏广告-小组件弹窗","全屏广告","权限提示-录音权限","权限提示-通讯录权限","…
- [12-27 12:33:49]ℹ️ 🧱 规则未参与评估（com.taptap）：已停用组[分段广告-游戏浏览页面推荐广告/更新提示/青少年模式-首页顶部横幅提示] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-游戏浏览页面推荐广告","更新提示","青少年模式-首页顶部横幅提示"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-27 12:34:52]ℹ️ 🧭 应用暂无规则（com.hihonor.android.launcher）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-27 12:34:52]ℹ️ 🧱 规则未参与评估（com.hihonor.android.launcher）：已停用组[功能类-[不]添加小部件到桌面] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-[不]添加小部件到桌面"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-27 12:35:00]ℹ️ 🧱 规则未参与评估（com.greenpoint.android.mc10086.activity）：已停用组[更新提示/全屏广告-首页弹窗广告/全屏广告-卡券兑换成功弹窗 等10组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["更新提示","全屏广告-首页弹窗广告","全屏广告-卡券兑换成功弹窗","其他-已订业弹窗提醒","权限提示-通知权限","权限提示-请求获取剪贴板权限弹窗","局部广告-右侧悬浮小图标","评价提示-请求好评弹窗","权限提示-通…
- [12-27 12:35:04]ℹ️ 🧱 规则未参与评估（com.hihonor.hiboard）：已停用组[分段广告-卡片广告] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-卡片广告"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-27 12:35:42]ℹ️ ⚙️ 仅名单内生效 → 关
- [12-27 12:36:11]ℹ️ ⚙️ 无障碍也让路（局部关闭） → 关
- [12-27 12:36:24]ℹ️ ⚡ 执行动作（中国移动 · 开屏广告 · 规则）：clickCenter · 成功 · 检出:/root/fresh/115ms {"kind":"action_performed","message":"⚡ 执行动作（中国移动 · 开屏广告 · 规则）：clickCenter · 成功 · 检出:/root/fresh/115ms","actionType":"clickCenter","result":true,"durationMs":15…
- [12-27 12:36:24]⚠️ 🔁 点击后广告疑似仍在（com.greenpoint.android.mc10086.activity · 开屏广告 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E1-7ugl3 ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-27 12:36:36]ℹ️ 🧭 应用暂无规则（com.hihonor.systemmanager）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-27 12:36:36]ℹ️ 🧱 规则未参与评估（com.hihonor.systemmanager）：已停用组[功能类-自动禁止应用跳转] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动禁止应用跳转"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-27 12:36:45]ℹ️ ✅ 跳过结果确认（com.greenpoint.android.mc10086.activity · 开屏广告 · 规则）：目标消失(同页规则不再命中) · 20906ms 内取得证据 · E1-7ugl3 {"eventId":"E1-7ugl3","appId":"com.greenpoint.android.mc10086.activity","activityId":"com.mc10086.cmcc.view.tabs.AppTabFragment","groupName":"开屏广告","ruleName":"…
- [12-27 12:36:53]ℹ️ ❓ 规则未命中（com.dskiow.cjsq.p1）：190 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×161 · node_unavailable×13 · query_child_unavailable×16 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.yy.myuko.app.MainActivityTinker","windowStartMs":1798346205216,"scans":190,"statuses":{"not_matched":161,"node_unavailable":13,"query_child_u…
- [12-27 12:36:55]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.dskiow.cjsq.p1）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 12:37:43]ℹ️ ❓ 规则未命中（com.dskiow.cjsq.p1）：35 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · query_child_unavailable×2 · not_matched×28 · MatchTimeout×5 · 样本[规则2] ——上传日志可帮我们补规则 {"activityId":"com.yy.myuko.app.MainActivityTinker","windowStartMs":1798346213258,"scans":35,"statuses":{"query_child_unavailable":2,"not_matched":28,"MatchTime…
- [12-27 12:37:51]ℹ️ ❓ 规则未命中（com.dskiow.cjsq.p1）：230 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×220 · query_child_unavailable×10 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.yy.myuko.app.MainActivityTinker","windowStartMs":1798346263407,"scans":230,"statuses":{"not_matched":220,"query_child_unavailable":10},"group…
- [12-27 12:38:00]ℹ️ ❓ 规则未命中（com.dskiow.cjsq.p1）：255 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×250 · node_unavailable×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.yy.myuko.app.MainActivityTinker","windowStartMs":1798346271958,"scans":255,"statuses":{"not_matched":250,"node_unavailable":5},"groups":["订阅6…
- [12-27 12:38:08]ℹ️ ❓ 规则未命中（com.dskiow.cjsq.p1）：265 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×251 · node_unavailable×10 · query_child_unavailable×4 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.yy.myuko.app.MainActivityTinker","windowStartMs":1798346280217,"scans":265,"statuses":{"not_matched":251,"node_unavailable":10,"query_child_u…
- [12-27 12:38:14]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.dskiow.cjsq.p1）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 12:39:14]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.dskiow.cjsq.p1）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 12:41:38]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.dskiow.cjsq.p1）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 12:42:38]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.dskiow.cjsq.p1）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 12:43:45]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-27 12:46:35]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-27 12:46:46]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.dskiow.cjsq.p1）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 12:47:33]ℹ️ 🧱 规则未参与评估（com.hihonor.android.launcher）：已停用组[功能类-[不]添加小部件到桌面] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-[不]添加小部件到桌面"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-27 12:47:49]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.dskiow.cjsq.p1）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 12:49:58]ℹ️ 🧱 规则未参与评估（com.phoenix.read）：已停用组[功能类-[上滑]继续看短剧/权限提示-通知权限] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-[上滑]继续看短剧","权限提示-通知权限"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-27 12:50:06]ℹ️ ❓ 规则未命中（com.phoenix.read）：201 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×196 · node_unavailable×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.pages.main.MainFragmentActivity","windowStartMs":1798346998852,"scans":201,"statuses":{"not_matched":196,"node_unavailable":5},"g…
- [12-27 12:50:08]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 12:50:54]ℹ️ ❓ 规则未命中（com.phoenix.read）：40 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×35 · MatchTimeout×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.component.shortvideo.impl.ShortSeriesActivity","windowStartMs":1798347006978,"scans":40,"statuses":{"not_matched":35,"MatchTimeou…
- [12-27 12:51:02]ℹ️ ❓ 规则未命中（com.phoenix.read）：256 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×251 · node_unavailable×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.component.shortvideo.impl.ShortSeriesActivity","windowStartMs":1798347054214,"scans":256,"statuses":{"not_matched":251,"node_unav…
- [12-27 12:51:09]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 12:51:55]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-27 12:55:55]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 12:56:39]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-27 12:56:40]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-27 12:59:54]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 13:00:55]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 13:01:55]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 13:02:55]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 13:03:55]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 13:04:56]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 13:05:39]ℹ️ ❓ 规则未命中（com.phoenix.read）：1724 轮评估未命中（节流汇总：12 窗口同款 · 自 1798347062222） · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×1683 · MatchTimeout×39 · query_child_unavailable×2 · 样本[规则0] ——上 {"activityId":"com.dragon.read.component.shortvideo.impl.ShortSeriesActivity","windowStartMs":1798347062222,"scans":1724,"statuses":{"not_matched":1683,"MatchTi…
- [12-27 13:05:57]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 13:06:57]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 13:07:58]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 13:08:59]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 13:10:00]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 13:11:00]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 13:12:02]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 13:13:03]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 13:14:04]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 13:15:05]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 13:15:10]ℹ️ ❓ 规则未命中（com.phoenix.read）：33 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×28 · MatchTimeout×5 · 样本[规则2] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.component.shortvideo.impl.ShortSeriesActivity","windowStartMs":1798348350507,"scans":33,"statuses":{"not_matched":28,"MatchTimeou…
- [12-27 13:15:18]ℹ️ ❓ 规则未命中（com.phoenix.read）：208 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×206 · query_child_unavailable×2 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.component.shortvideo.impl.ShortSeriesActivity","windowStartMs":1798348510387,"scans":208,"statuses":{"not_matched":206,"query_chi…
- [12-27 13:16:01]ℹ️ ❓ 规则未命中（com.phoenix.read）：45 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×40 · MatchTimeout×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.component.shortvideo.impl.ShortSeriesActivity","windowStartMs":1798348518424,"scans":45,"statuses":{"not_matched":40,"MatchTimeou…
- [12-27 13:16:09]ℹ️ ❓ 规则未命中（com.phoenix.read）：161 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×145 · node_unavailable×14 · query_child_unavailable×2 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.component.shortvideo.impl.ShortSeriesActivity","windowStartMs":1798348561095,"scans":161,"statuses":{"not_matched":145,"node_unav…
- [12-27 13:16:11]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 13:17:02]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-27 13:17:02]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-27 13:29:48]ℹ️ 🧱 规则未参与评估（com.phoenix.read）：已停用组[功能类-[上滑]继续看短剧/权限提示-通知权限] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-[上滑]继续看短剧","权限提示-通知权限"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-27 13:29:56]ℹ️ ❓ 规则未命中（com.phoenix.read）：494 轮评估未命中（节流汇总：4 窗口同款 · 自 1798348569107） · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×471 · query_child_unavailable×2 · node_unavailable×5 · MatchTimeou {"activityId":"com.dragon.read.component.shortvideo.impl.ShortSeriesActivity","windowStartMs":1798348569107,"scans":494,"statuses":{"not_matched":471,"query_chi…
- [12-27 13:29:59]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 13:30:59]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 13:32:00]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 13:32:44]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-27 13:32:45]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-27 13:45:29]ℹ️ 🧱 规则未参与评估（com.phoenix.read）：已停用组[功能类-[上滑]继续看短剧/权限提示-通知权限] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-[上滑]继续看短剧","权限提示-通知权限"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-27 13:45:29]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-27 13:45:37]ℹ️ ❓ 规则未命中（com.phoenix.read）：820 轮评估未命中（节流汇总：6 窗口同款 · 自 1798349396858） · 组[订阅667·更新提示-全局 / 订阅667·青少年模式-全局 / 订阅667·开屏广告-全局] · not_matched×797 · node_unavailable×3 · MatchTimeout×20 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.component.shortvideo.impl.ShortSeriesActivity","windowStartMs":1798349396858,"scans":820,"statuses":{"not_matched":797,"node_unav…
- [12-27 13:45:39]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 13:46:13]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-27 13:46:14]ℹ️ 🧱 规则未参与评估（android）：已停用组[功能类-app无响应-关闭/功能类-VIVO-继续使用VPN] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-app无响应-关闭","功能类-VIVO-继续使用VPN"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-27 13:48:45]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-27 13:54:43]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-27 13:55:53]ℹ️ 🧱 规则未参与评估（com.phoenix.read）：已停用组[功能类-[上滑]继续看短剧/权限提示-通知权限] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-[上滑]继续看短剧","权限提示-通知权限"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-27 13:55:53]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-27 13:56:02]ℹ️ ❓ 规则未命中（com.phoenix.read）：238 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · node_unavailable×5 · not_matched×233 ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.component.shortvideo.impl.ShortSeriesActivity","windowStartMs":1798350954516,"scans":238,"statuses":{"node_unavailable":5,"not_ma…
- [12-27 13:56:04]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 13:57:04]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 13:58:04]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 13:59:03]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-27 13:59:05]ℹ️ ❓ 规则未命中（com.phoenix.read）：45 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×40 · MatchTimeout×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.component.shortvideo.impl.ShortSeriesActivity","windowStartMs":1798350962538,"scans":45,"statuses":{"not_matched":40,"MatchTimeou…
- [12-27 13:59:13]ℹ️ ❓ 规则未命中（com.phoenix.read）：203 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×203 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.component.shortvideo.impl.ShortSeriesActivity","windowStartMs":1798351145135,"scans":203,"statuses":{"not_matched":203},"groups":…
- [12-27 13:59:15]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 13:59:21]ℹ️ ❓ 规则未命中（com.phoenix.read）：157 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×152 · MatchTimeout×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.component.shortvideo.impl.ShortSeriesActivity","windowStartMs":1798351153230,"scans":157,"statuses":{"not_matched":152,"MatchTime…
- [12-27 14:00:09]ℹ️ ❓ 规则未命中（com.dskiow.cjsq.p1）：947 轮评估未命中（节流汇总：7 窗口同款 · 自 1798346288427） · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×858 · node_unavailable×50 · MatchTimeout×24 · query_child_unavai {"activityId":"com.yy.myuko.app.MainActivityTinker","windowStartMs":1798346288427,"scans":947,"statuses":{"not_matched":858,"node_unavailable":50,"MatchTimeout"…
- [12-27 14:00:09]ℹ️ ❓ 规则未命中（com.phoenix.read）：138 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · query_child_unavailable×2 · not_matched×131 · MatchTimeout×5 · 样本[规则2] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.component.shortvideo.impl.ShortSeriesActivity","windowStartMs":1798351161282,"scans":138,"statuses":{"query_child_unavailable":2,…

## 4. 异常与失败
- [12-27 12:36:24] 🔁 点击后广告疑似仍在（com.greenpoint.android.mc10086.activity · 开屏广告 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E1-7ugl3 ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- 上次崩溃堆栈: 无

## 5. 统计摘要
- 详细窗口(120 条内): 执行动作 1 · 动作失败 0 · 匹配未命中汇总 21 · 记录共 120 条
- 失败原因链: 规则未参与评估 27 · 点击后广告疑似仍在 1 · 引擎闸门拦截 48
- 跳过结果链: 已确认广告消失 1 · 结果未确认 0（eventId 关联动作行）
- 匹配性能窗口(最近样本): 事件→动作 115/115(n=1) · 事件→首扫 65/800(n=64) · 动作API耗时 153/153(n=1)（p50/p95, ms）
- 检出通道窗口: 命中 n=1〔root 1〕｜地板补偿派发 1983 次
- 应用触发榜: 中国移动(com.greenpoint.android.mc10086.activity) 1 次（动作执行口径，非确认跳过）

## 6. 日志说明
- 采集范围: 详细引擎日志表(上限 1200 条,本次取最近 120 条) + 触发记录表(上限 500 条,本次取 30 条) + 崩溃存档(≤20 份,非删除式读取)
- 统计口径: 「进程本次启动」计数为本次进程生命周期累计;「窗口」指本次上传所取日志条数范围;能耗口径与 7.15.14 一致(系数估算,非实测)
- 失败诊断链: 规则未参与评估(停用/不兼容/版本门槛/页面不适用) · 规则未命中(含首个未命中样本) · 动作失败(细分节点不可见/拒绝点击/手势缺失) · 点击后广告疑似仍在(代理信号) · 引擎闸门拦截
- 跳过结果状态机(v8.1.1): 动作成功后 8s 观察窗内——同规则不再命中或页面切换 → splash_dismissed；无后续证据 → result_unknown；同规则再次命中 → action_no_effect 链。同一 eventId 贯穿动作行与结果行
- 性能口径: p50/p95 为最近 64 个样本的分布，事件→动作为「事件到达→动作完成」粗口径（含排队），扫描→命中为单轮扫描内首个命中耗时
- 口径说明(v8.1.8): 「执行动作/触发/累计触发」= 动作执行成功，不等于广告确认消失；只有「已确认广告消失」才是确认口径（动作行与结果行经 eventId 关联）
- 脱敏说明: 手机号/身份证/邮箱/IPv4 在提交前后双层脱敏;屏幕内容不会上传;订阅与规则数据仅含包名/类名/选择器文本
