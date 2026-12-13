<!-- skip-ad-record:{"schema":2,"type":"engine-log","device":"fb7fa9e3","model":"OPPO PKT110","android":"16","sdk":36,"ver":"2.1.34","code":96600,"ch":"72小时自动","at":"2026-12-13T11:08:38Z"} -->

## 0. 批次历史（本设备上传事务日志，最近 1 次）
| 时间 | 版本 | 动作 | 确认消失 | 未命中 | 失败 |
|---|---|---|---|---|---|
| 2026-12-13 19:08 | v2.1.34 | 5 | 3 | 7 | 0 |

## 1. 基本环境
- 应用: 开屏卫士 v2.1.34 (96600) · 通道 gkd
- 设备: OPPO PKT110 (OP5DCBL1), Android 16 (SDK 36)
- 上传设备号: fb7fa9e3（安装内稳定随机标识，用于日志归并关联，非硬件标识）
- 引擎状态: 无障碍服务运行中
- 上传时前台应用: 
- 进程本次启动: 无障碍事件 2679 · 规则扫描 265 · 拦截总数(累计) 5
- 上传通道: 72小时自动
- 能耗估算: 779 µWh（事件 2679×0.22 + 扫描 265×0.72，系数估算非实测）

## 2. 最新触发记录（最多 30 条）
- [12-13 18:54:40] ⚡ 执行动作（车来了 · 开屏广告-全局 · 规则）：clickCenter · 成功 {"kind":"action_performed","message":"⚡ 执行动作（车来了 · 开屏广告-全局 · 规则）：clickCenter · 成功","actionType":"clickCenter","result":true,"durationMs":101,"subsId":667,"subsV… · ✅已确认广告消失
- [12-13 18:50:12] ⚡ 执行动作（车来了 · 开屏广告-全局 · 规则）：clickCenter · 成功 {"kind":"action_performed","message":"⚡ 执行动作（车来了 · 开屏广告-全局 · 规则）：clickCenter · 成功","actionType":"clickCenter","result":true,"durationMs":104,"subsId":667,"subsV… · 🔁点击后广告疑似仍在
- [12-13 18:49:43] ⚡ 执行动作（车来了 · 更新提示 · 规则）：clickNode · 成功 {"kind":"action_performed","message":"⚡ 执行动作（车来了 · 更新提示 · 规则）：clickNode · 成功","actionType":"clickNode","result":true,"durationMs":12,"subsId":667,"subsVersion":… · 🔁点击后广告疑似仍在
- [12-13 18:49:34] ⚡ 执行动作（车来了 · 局部广告-卡片广告 · 规则）：clickCenter · 成功 {"kind":"action_performed","message":"⚡ 执行动作（车来了 · 局部广告-卡片广告 · 规则）：clickCenter · 成功","actionType":"clickCenter","result":true,"durationMs":102,"subsId":667,"sub… · ✅已确认广告消失
- [12-13 18:49:33] ⚡ 执行动作（车来了 · 局部广告-卡片广告 · 规则）：clickCenter · 成功 {"kind":"action_performed","message":"⚡ 执行动作（车来了 · 局部广告-卡片广告 · 规则）：clickCenter · 成功","actionType":"clickCenter","result":true,"durationMs":104,"subsId":667,"sub… · 🔁点击后广告疑似仍在

## 3. 详细执行记录（引擎日志最近 120 条，时间正序；表内保留最近 1200 条）
- [12-13 18:38:38]ℹ️ ⏸ 防护已暂停（暂停期间不匹配不点击）
- [12-13 18:38:39]ℹ️ 🧩 内嵌订阅已启用：id667的GKD订阅🚀（id=667 · 1014 款应用）
- [12-13 18:38:39]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-13 18:38:39]ℹ️ 📦 厂商预装应用补充规则已合入本地订阅（批次 v6）：新增 9 款：com.hihonor.cloudmusic、com.hihonor.youku.video、com.hihonor.health、cn.longniu.pages、com.chuange.youjia、com.yxl.medicinemanager、com.zhaopin.social、com.douban.frodo、com
- [12-13 18:38:39]ℹ️ 🛡️ 豆瓣开屏误触治理（#2237）：上游订阅坐标点击组已默认停用，官方安全规则（文本/控件面，无坐标）已合入本地订阅——需要坐标兜底可在订阅页按应用重开
- [12-13 18:38:39]ℹ️ 🛡️ 微信朋友圈误触治理（#2302）：上游订阅朋友圈规则组已默认停用（头像启发式坐标 + 任意页返回键 = 误触源），官方精准版已合入本地订阅（默认关：文字/结构点击 + 隐藏广告标记坐标限 3 次 + 返回键只救广告落地页）——需要朋友圈广告跳过的请在订阅页开启官方组
- [12-13 18:38:40]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-13 18:45:02]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-13 18:45:02]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-13 18:45:02]ℹ️ ⏸️ 扫描未执行（matching_disabled）——引擎闸门拦截，广告不会被处理
- [12-13 18:45:16]ℹ️ 🧱 规则未参与评估（com.android.permissioncontroller）：当前页面(UnknownSourceAppIntroActivity)不适用规则 5 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":[],"versionFilteredRules":0,"activityFilteredRules":5}
- [12-13 18:45:32]ℹ️ 🧭 应用暂无规则（com.oplus.safecenter）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-13 18:45:49]ℹ️ 🧭 应用暂无规则（com.oplus.securitypermission）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-13 18:45:54]ℹ️ 🧭 应用暂无规则（com.oplus.battery）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-13 18:46:03]ℹ️ ⏸️ 扫描未执行（matching_disabled）——引擎闸门拦截，广告不会被处理
- [12-13 18:47:04]ℹ️ ⏸️ 扫描未执行（matching_disabled）——引擎闸门拦截，广告不会被处理
- [12-13 18:48:05]ℹ️ ⏸️ 扫描未执行（matching_disabled）——引擎闸门拦截，广告不会被处理
- [12-13 18:48:46]ℹ️ ⚙️ 后台隐藏 → 开
- [12-13 18:49:00]ℹ️ 🧱 规则未参与评估（com.ygkj.chelaile.standard）：已停用组[功能类-自动选第1个车🚗/功能类-自动选第1个车🚗后打开地图🗺️/功能类-网络错误自动重试] · 当前页面(SplashActivity)不适用规则 8 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动选第1个车🚗","功能类-自动选第1个车🚗后打开地图🗺️","功能类-网络错误自动重试"],"versionFilteredRules":0,"activityFilteredRules":8}
- [12-13 18:49:06]ℹ️ ⏸️ 扫描未执行（matching_disabled）——引擎闸门拦截，广告不会被处理
- [12-13 18:49:11]ℹ️ ▶ 防护已恢复（匹配+点击全开）
- [12-13 18:49:33]ℹ️ ⚡ 执行动作（车来了 · 局部广告-卡片广告 · 规则）：clickCenter · 成功 {"kind":"action_performed","message":"⚡ 执行动作（车来了 · 局部广告-卡片广告 · 规则）：clickCenter · 成功","actionType":"clickCenter","result":true,"durationMs":104,"subsId":667,"sub…
- [12-13 18:49:34]⚠️ 🔁 点击后广告疑似仍在（com.ygkj.chelaile.standard · 局部广告-卡片广告 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E1-7zwv ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-13 18:49:34]ℹ️ ⚡ 执行动作（车来了 · 局部广告-卡片广告 · 规则）：clickCenter · 成功 {"kind":"action_performed","message":"⚡ 执行动作（车来了 · 局部广告-卡片广告 · 规则）：clickCenter · 成功","actionType":"clickCenter","result":true,"durationMs":102,"subsId":667,"sub…
- [12-13 18:49:43]ℹ️ ✅ 跳过结果确认（com.ygkj.chelaile.standard · 局部广告-卡片广告 · 规则）：目标消失(同页规则不再命中) · 8904ms 内取得证据 · E2-80ry {"eventId":"E2-80ry","appId":"com.ygkj.chelaile.standard","activityId":"dev.xesam.chelaile.app.module.PanelHostActivity","groupName":"局部广告-卡片广告","ruleName":"","…
- [12-13 18:49:43]ℹ️ ⚡ 执行动作（车来了 · 更新提示 · 规则）：clickNode · 成功 {"kind":"action_performed","message":"⚡ 执行动作（车来了 · 更新提示 · 规则）：clickNode · 成功","actionType":"clickNode","result":true,"durationMs":12,"subsId":667,"subsVersion":…
- [12-13 18:49:44]⚠️ 🔁 点击后广告疑似仍在（com.ygkj.chelaile.standard · 更新提示 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E3-87o4 ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-13 18:49:57]ℹ️ 🧱 规则未参与评估（com.xunmeng.pinduoduo）：已停用组[功能类-多多视频每日自动签到/功能类-[上滑]继续看视频/功能类-发送图片时自动勾选原图 等17组] · 当前页面(MainFrameActivity)不适用规则 17 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-多多视频每日自动签到","功能类-[上滑]继续看视频","功能类-发送图片时自动勾选原图","其他-登录提现页面点击[跳过]","功能类-关闭截图后的弹窗","功能类-自动处方流程","功能类-展开更多","功能类-仅看此规…
- [12-13 18:49:57]ℹ️ ❔ 跳过结果未确认（com.ygkj.chelaile.standard · 更新提示 · 规则）：观察窗内无后续评估证据（页面可能已切换但无规则活动）· E3-87o4 {"eventId":"E3-87o4","appId":"com.ygkj.chelaile.standard","activityId":"dev.xesam.chelaile.app.module.PanelHostActivity","groupName":"更新提示","ruleName":"","evide…
- [12-13 18:50:12]ℹ️ ⚡ 执行动作（车来了 · 开屏广告-全局 · 规则）：clickCenter · 成功 {"kind":"action_performed","message":"⚡ 执行动作（车来了 · 开屏广告-全局 · 规则）：clickCenter · 成功","actionType":"clickCenter","result":true,"durationMs":104,"subsId":667,"subsV…
- [12-13 18:50:13]⚠️ 🔁 点击后广告疑似仍在（com.ygkj.chelaile.standard · 开屏广告-全局 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E4-8tw9 ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-13 18:50:27]ℹ️ ✅ 跳过结果确认（com.ygkj.chelaile.standard · 开屏广告-全局 · 规则）：目标消失+页面切换 · 15232ms 内取得证据 · E4-8tw9 {"eventId":"E4-8tw9","appId":"com.ygkj.chelaile.standard","activityId":"dev.xesam.chelaile.app.module.func.SplashActivity","groupName":"开屏广告-全局","ruleName":"","…
- [12-13 18:50:37]ℹ️ ❓ 规则未命中（com.ygkj.chelaile.standard）：189 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·青少年模式-全局 / 订阅667·局部广告-卡片广告 / 订阅667·更新提示 / 订阅667·全屏广告-弹窗广告] · not_matched×167 · query_child_unavailable×12 · node_unavailable×10 {"activityId":"dev.xesam.chelaile.app.module.func.SplashActivity","windowStartMs":1797159027929,"scans":189,"statuses":{"not_matched":167,"query_child_unavailab…
- [12-13 18:54:07]ℹ️ 🧱 规则未参与评估（com.phoenix.read）：已停用组[功能类-[上滑]继续看短剧] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-[上滑]继续看短剧"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-13 18:54:15]ℹ️ ❓ 规则未命中（com.phoenix.read）：158 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局 / 订阅667·权限提示-通知权限] · not_matched×158 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.pages.main.MainFragmentActivity","windowStartMs":1797159247787,"scans":158,"statuses":{"not_matched":158},"groups":["订阅667·开屏广告-全…
- [12-13 18:54:17]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-13 18:54:37]ℹ️ ❓ 规则未命中（com.ygkj.chelaile.standard）：148 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·青少年模式-全局 / 订阅667·局部广告-卡片广告 / 订阅667·更新提示 / 订阅667·全屏广告-弹窗广告] · not_matched×138 · node_unavailable×4 · query_child_unavailable×6 · {"activityId":"dev.xesam.chelaile.app.module.func.SplashActivity","windowStartMs":1797159037265,"scans":148,"statuses":{"not_matched":138,"node_unavailable":4,"…
- [12-13 18:54:40]ℹ️ ⚡ 执行动作（车来了 · 开屏广告-全局 · 规则）：clickCenter · 成功 {"kind":"action_performed","message":"⚡ 执行动作（车来了 · 开屏广告-全局 · 规则）：clickCenter · 成功","actionType":"clickCenter","result":true,"durationMs":101,"subsId":667,"subsV…
- [12-13 18:54:49]ℹ️ ❓ 规则未命中（com.phoenix.read）：26 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局 / 订阅667·权限提示-通知权限] · not_matched×19 · MatchTimeout×7 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.pages.main.MainFragmentActivity","windowStartMs":1797159255807,"scans":26,"statuses":{"not_matched":19,"MatchTimeout":7},"groups"…
- [12-13 18:54:49]ℹ️ ✅ 跳过结果确认（com.ygkj.chelaile.standard · 开屏广告-全局 · 规则）：目标消失+页面切换 · 9070ms 内取得证据 · E5-ekey {"eventId":"E5-ekey","appId":"com.ygkj.chelaile.standard","activityId":"dev.xesam.chelaile.app.module.func.SplashActivity","groupName":"开屏广告-全局","ruleName":"","…
- [12-13 18:55:31]ℹ️ ❓ 规则未命中（com.phoenix.read）：14 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局 / 订阅667·权限提示-通知权限] · not_matched×14 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.pages.main.MainFragmentActivity","windowStartMs":1797159289416,"scans":14,"statuses":{"not_matched":14},"groups":["订阅667·开屏广告-全局"…
- [12-13 18:55:41]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-13 18:56:41]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-13 18:57:18]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-13 18:57:26]ℹ️ 🧭 应用暂无规则（com.oplus.notificationmanager）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-13 19:08:38]ℹ️ ❓ 规则未命中（com.xunmeng.pinduoduo）：54 轮评估未命中 · 组[订阅667·开屏广告 / 订阅667·更新提示 / 订阅667·全屏广告-弹窗广告 / 订阅667·权限提示-通知权限] · not_matched×52 · query_child_unavailable×2 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.xunmeng.pinduoduo.ui.activity.MainFrameActivity","windowStartMs":1797158997864,"scans":54,"statuses":{"not_matched":52,"query_child_unavailab…
- [12-13 19:08:38]ℹ️ ❓ 规则未命中（com.phoenix.read）：138 轮评估未命中（节流汇总：3 窗口同款 · 自 1797159331165） · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局 / 订阅667·权限提示-通知权限] · not_matched×132 · MatchTimeout×6 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.component.shortvideo.impl.ShortSeriesActivity","windowStartMs":1797159331165,"scans":138,"statuses":{"not_matched":132,"MatchTime…

## 4. 异常与失败
- [12-13 18:49:34] 🔁 点击后广告疑似仍在（com.ygkj.chelaile.standard · 局部广告-卡片广告 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E1-7zwv ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-13 18:49:44] 🔁 点击后广告疑似仍在（com.ygkj.chelaile.standard · 更新提示 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E3-87o4 ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-13 18:50:13] 🔁 点击后广告疑似仍在（com.ygkj.chelaile.standard · 开屏广告-全局 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E4-8tw9 ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- 上次崩溃堆栈: 无

## 5. 统计摘要
- 详细窗口(120 条内): 执行动作 5 · 动作失败 0 · 匹配未命中汇总 7 · 记录共 47 条
- 失败原因链: 规则未参与评估 7 · 点击后广告疑似仍在 3 · 引擎闸门拦截 8
- 跳过结果链: 已确认广告消失 3 · 结果未确认 1（eventId 关联动作行）
- 匹配性能窗口(最近样本): 事件→动作 52/60(n=5) · 动作API耗时 102/104(n=5)（p50/p95, ms）
- 应用触发榜: 车来了(com.ygkj.chelaile.standard) 5 次（动作执行口径，非确认跳过）

## 6. 日志说明
- 采集范围: 详细引擎日志表(上限 1200 条,本次取最近 120 条) + 触发记录表(上限 500 条,本次取 30 条) + 崩溃存档(≤20 份,非删除式读取)
- 统计口径: 「进程本次启动」计数为本次进程生命周期累计;「窗口」指本次上传所取日志条数范围;能耗口径与 7.15.14 一致(系数估算,非实测)
- 失败诊断链: 规则未参与评估(停用/不兼容/版本门槛/页面不适用) · 规则未命中(含首个未命中样本) · 动作失败(细分节点不可见/拒绝点击/手势缺失) · 点击后广告疑似仍在(代理信号) · 引擎闸门拦截
- 跳过结果状态机(v8.1.1): 动作成功后 8s 观察窗内——同规则不再命中或页面切换 → splash_dismissed；无后续证据 → result_unknown；同规则再次命中 → action_no_effect 链。同一 eventId 贯穿动作行与结果行
- 性能口径: p50/p95 为最近 64 个样本的分布，事件→动作为「事件到达→动作完成」粗口径（含排队），扫描→命中为单轮扫描内首个命中耗时
- 口径说明(v8.1.8): 「执行动作/触发/累计触发」= 动作执行成功，不等于广告确认消失；只有「已确认广告消失」才是确认口径（动作行与结果行经 eventId 关联）
- 脱敏说明: 手机号/身份证/邮箱/IPv4 在提交前后双层脱敏;屏幕内容不会上传;订阅与规则数据仅含包名/类名/选择器文本
