<!-- skip-ad-record:{"schema":2,"type":"engine-log","device":"deb1dfe0","model":"vivo V2506A","android":"16","sdk":36,"ver":"2.1.25","code":92000,"ch":"72小时自动","at":"2026-12-09T12:51:47Z"} -->

## 0. 批次历史（本设备上传事务日志，最近 1 次）
| 时间 | 版本 | 动作 | 确认消失 | 未命中 | 失败 |
|---|---|---|---|---|---|
| 2026-12-09 20:51 | v2.1.25 | 3 | 0 | 7 | 0 |

## 1. 基本环境
- 应用: 开屏卫士 v2.1.25 (92000) · 通道 gkd
- 设备: vivo V2506A (PD2506), Android 16 (SDK 36)
- 上传设备号: deb1dfe0（安装内稳定随机标识，用于日志归并关联，非硬件标识）
- 引擎状态: 无障碍服务运行中
- 上传时前台应用: 
- 进程本次启动: 无障碍事件 2860 · 规则扫描 248 · 拦截总数(累计) 3
- 上传通道: 72小时自动
- 能耗估算: 807 µWh（事件 2860×0.22 + 扫描 248×0.72，系数估算非实测）

## 2. 最新触发记录（最多 30 条）
- [12-09 20:29:50] ⚡ 执行动作（AppShare · 开屏广告 · 规则）：clickNode · 成功 {"kind":"action_performed","message":"⚡ 执行动作（AppShare · 开屏广告 · 规则）：clickNode · 成功","actionType":"clickNode","result":true,"durationMs":48,"subsId":667,"subsVers… · 🔁点击后广告疑似仍在
- [12-09 20:28:42] ⚡ 执行动作（AppShare · 开屏广告 · 规则）：clickNode · 成功 {"kind":"action_performed","message":"⚡ 执行动作（AppShare · 开屏广告 · 规则）：clickNode · 成功","actionType":"clickNode","result":true,"durationMs":50,"subsId":667,"subsVers… · ❔结果未确认
- [12-09 20:28:05] ⚡ 执行动作（AppShare · 开屏广告 · 规则）：clickNode · 成功 {"kind":"action_performed","message":"⚡ 执行动作（AppShare · 开屏广告 · 规则）：clickNode · 成功","actionType":"clickNode","result":true,"durationMs":36,"subsId":667,"subsVers… · 🔁点击后广告疑似仍在

## 3. 详细执行记录（引擎日志最近 120 条，时间正序；表内保留最近 1200 条）
- [12-09 20:19:00]ℹ️ 🧩 内嵌订阅已启用：id667的GKD订阅🚀（id=667 · 1014 款应用）
- [12-09 20:19:00]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-09 20:19:00]ℹ️ 📦 厂商预装应用补充规则已合入本地订阅（批次 v6）：新增 9 款：com.hihonor.cloudmusic、com.hihonor.youku.video、com.hihonor.health、cn.longniu.pages、com.chuange.youjia、com.yxl.medicinemanager、com.zhaopin.social、com.douban.frodo、com
- [12-09 20:19:00]ℹ️ 🛡️ 豆瓣开屏误触治理（#2237）：上游订阅坐标点击组已默认停用，官方安全规则（文本/控件面，无坐标）已合入本地订阅——需要坐标兜底可在订阅页按应用重开
- [12-09 20:19:00]ℹ️ 🛡️ 微信朋友圈误触治理（#2302）：上游订阅朋友圈规则组已默认停用（头像启发式坐标 + 任意页返回键 = 误触源），官方精准版已合入本地订阅（默认关：文字/结构点击 + 隐藏广告标记坐标限 3 次 + 返回键只救广告落地页）——需要朋友圈广告跳过的请在订阅页开启官方组
- [12-09 20:19:04]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-09 20:19:14]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-09 20:19:14]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-09 20:19:19]ℹ️ 🧭 应用暂无规则（com.vivo.systemuiplugin）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-09 20:19:27]ℹ️ 🧭 应用暂无规则（com.vivo.permissionmanager）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-09 20:19:37]ℹ️ ⚙️ 订阅自动同步 → 关
- [12-09 20:19:42]ℹ️ ⚙️ 后台隐藏 → 开
- [12-09 20:19:56]ℹ️ 🧭 应用暂无规则（com.vivo.upslide）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-09 20:19:58]ℹ️ ⚙️ 仅名单内生效 → 开
- [12-09 20:20:40]ℹ️ ⚙️ 经典提示样式 → 开
- [12-09 20:20:41]ℹ️ ⚙️ 经典提示样式 → 关
- [12-09 20:20:42]ℹ️ ⚙️ 经典提示样式 → 开
- [12-09 20:20:51]ℹ️ ⚙️ 触发提示文案 → 开屏卫士
- [12-09 20:21:40]ℹ️ ⚙️ 触发提示文案 → ✅  ＋${3}
- [12-09 20:21:40]ℹ️ ⚙️ 触发提示小气泡 → 开
- [12-09 20:21:47]ℹ️ ⚙️ 触发提示小气泡 → 关
- [12-09 20:21:52]ℹ️ ⚙️ 触发提示文案 → ✅  ＋${3}
- [12-09 20:21:52]ℹ️ ⚙️ 触发提示小气泡 → 开
- [12-09 20:21:57]ℹ️ ⚙️ 触发提示小气泡 → 关
- [12-09 20:21:58]ℹ️ ⚙️ 触发提示文案 → ✅  ＋${3}
- [12-09 20:21:58]ℹ️ ⚙️ 触发提示小气泡 → 开
- [12-09 20:22:01]ℹ️ ⚙️ 经典提示样式 → 关
- [12-09 20:22:02]ℹ️ ⚙️ 触发提示小气泡 → 关
- [12-09 20:22:08]ℹ️ ⚙️ 触发提示文案 → ✅  ＋${3}
- [12-09 20:22:08]ℹ️ ⚙️ 触发提示小气泡 → 开
- [12-09 20:22:09]ℹ️ ⚙️ 经典提示样式 → 开
- [12-09 20:22:10]ℹ️ ⚙️ 触发提示小气泡 → 关
- [12-09 20:22:16]ℹ️ ⚙️ 触发提示文案 → ✅  ＋${3}
- [12-09 20:22:16]ℹ️ ⚙️ 触发提示小气泡 → 开
- [12-09 20:22:22]ℹ️ ⚙️ 触发提示小气泡 → 关
- [12-09 20:22:40]ℹ️ ⚙️ 仅名单内生效 → 关
- [12-09 20:27:56]ℹ️ 🧱 规则未参与评估（info.muge.appshare）：已停用组[局部广告-卡片广告/功能类-自动签到/分段广告 等8组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["局部广告-卡片广告","功能类-自动签到","分段广告","全屏广告-弹窗广告","通知提示-公告弹窗","功能类-自动点击[使用浏览器打开]","更新提示","功能类-自动进入应用更新界面"],"versionFilteredRu…
- [12-09 20:28:04]ℹ️ ❓ 规则未命中（info.muge.appshare）：125 轮评估未命中 · 组[订阅667·开屏广告 / 订阅667·青少年模式-全局] · not_matched×115 · node_unavailable×10 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"info.muge.appshare.MainActivity","windowStartMs":1796819276233,"scans":125,"statuses":{"not_matched":115,"node_unavailable":10},"groups":["订阅667·…
- [12-09 20:28:05]ℹ️ ⚡ 执行动作（AppShare · 开屏广告 · 规则）：clickNode · 成功 {"kind":"action_performed","message":"⚡ 执行动作（AppShare · 开屏广告 · 规则）：clickNode · 成功","actionType":"clickNode","result":true,"durationMs":36,"subsId":667,"subsVers…
- [12-09 20:28:06]⚠️ 🔁 点击后广告疑似仍在（info.muge.appshare · 开屏广告 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E1-7qrwc ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-09 20:28:19]ℹ️ ⚙️ 跳过触发提示 → 关
- [12-09 20:28:23]ℹ️ ⚙️ 跳过触发提示 → 开
- [12-09 20:28:24]ℹ️ ⚙️ 经典提示样式 → 关
- [12-09 20:28:31]ℹ️ ⚙️ 触发提示小气泡 → 开
- [12-09 20:28:36]ℹ️ ❔ 跳过结果未确认（info.muge.appshare · 开屏广告 · 规则）：观察窗内无后续评估证据（页面可能已切换但无规则活动）· E1-7qrwc {"eventId":"E1-7qrwc","appId":"info.muge.appshare","activityId":"info.muge.appshare.MainActivity","groupName":"开屏广告","ruleName":"","evidence":"none","successAt"…
- [12-09 20:28:42]ℹ️ ⚡ 执行动作（AppShare · 开屏广告 · 规则）：clickNode · 成功 {"kind":"action_performed","message":"⚡ 执行动作（AppShare · 开屏广告 · 规则）：clickNode · 成功","actionType":"clickNode","result":true,"durationMs":50,"subsId":667,"subsVers…
- [12-09 20:29:26]ℹ️ ⚙️ 经典提示样式 → 开
- [12-09 20:29:31]ℹ️ ❔ 跳过结果未确认（info.muge.appshare · 开屏广告 · 规则）：观察窗内无后续评估证据（页面可能已切换但无规则活动）· E2-7rkad {"eventId":"E2-7rkad","appId":"info.muge.appshare","activityId":"info.muge.appshare.MainActivity","groupName":"开屏广告","ruleName":"","evidence":"none","successAt"…
- [12-09 20:29:39]ℹ️ ❓ 规则未命中（info.muge.appshare）：111 轮评估未命中 · 组[订阅667·开屏广告 / 订阅667·青少年模式-全局] · not_matched×102 · node_unavailable×9 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"info.muge.appshare.MainActivity","windowStartMs":1796819371468,"scans":111,"statuses":{"not_matched":102,"node_unavailable":9},"groups":["订阅667·开…
- [12-09 20:29:47]ℹ️ ❓ 规则未命中（info.muge.appshare）：56 轮评估未命中 · 组[订阅667·开屏广告 / 订阅667·青少年模式-全局] · not_matched×51 · MatchTimeout×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"info.muge.appshare.MainActivity","windowStartMs":1796819379752,"scans":56,"statuses":{"not_matched":51,"MatchTimeout":5},"groups":["订阅667·开屏广告","…
- [12-09 20:29:50]ℹ️ ⚡ 执行动作（AppShare · 开屏广告 · 规则）：clickNode · 成功 {"kind":"action_performed","message":"⚡ 执行动作（AppShare · 开屏广告 · 规则）：clickNode · 成功","actionType":"clickNode","result":true,"durationMs":48,"subsId":667,"subsVers…
- [12-09 20:29:51]⚠️ 🔁 点击后广告疑似仍在（info.muge.appshare · 开屏广告 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E3-7t0u6 ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-09 20:29:55]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-09 20:29:55]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-09 20:33:16]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-09 20:33:29]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-09 20:34:33]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-09 20:36:31]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-09 20:39:57]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-09 20:44:46]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-09 20:46:38]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-09 20:47:23]ℹ️ 🧱 规则未参与评估（com.tencent.mobileqq）：已停用组[局部广告/分段广告/功能类-设备登录授权 等21组] · 当前页面(SplashActivity)不适用规则 1 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["局部广告","分段广告","功能类-设备登录授权","功能类-自动[勾选]同意协议","功能类-自动[勾选]原图","功能类-自动点击查看原图","更新提示","更新提示-消息页面-顶部","局部广告-聊天页面广告","局部广告-可…
- [12-09 20:47:23]ℹ️ ❔ 跳过结果未确认（info.muge.appshare · 开屏广告 · 规则）：观察窗内无后续评估证据（页面可能已切换但无规则活动）· E3-7t0u6 {"eventId":"E3-7t0u6","appId":"info.muge.appshare","activityId":"info.muge.appshare.MainActivity","groupName":"开屏广告","ruleName":"","evidence":"none","successAt"…
- [12-09 20:47:31]ℹ️ ❓ 规则未命中（com.tencent.mobileqq）：51 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×51 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.tencent.mobileqq.activity.SplashActivity","windowStartMs":1796820443363,"scans":51,"statuses":{"not_matched":51},"groups":["订阅667·开屏广告"],"sam…
- [12-09 20:47:51]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.mobileqq）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-09 20:48:03]ℹ️ 🧱 规则未参与评估（com.tencent.mm）：已停用组[分段广告-朋友圈广告/分段广告-朋友圈广告/功能类-微信设备快捷登录 等46组] · 当前页面(LauncherUI)不适用规则 2 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-朋友圈广告","分段广告-朋友圈广告","功能类-微信设备快捷登录","功能类-自动授权登录","功能类-微信读书网页版扫码登录自动授权","功能类-自动领取红包","功能类-自动[关闭]已抢完的红包","功能类-自动[选…
- [12-09 20:48:09]ℹ️ 🧱 规则未参与评估（com.ss.android.ugc.aweme）：已停用组[局部广告/更新提示-关闭更新弹窗/功能类-自动[查看原图] 等30组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["局部广告","更新提示-关闭更新弹窗","功能类-自动[查看原图]","权限提示-通知权限","功能类-自动勾选原图","其他-休息提醒","全屏广告-小组件弹窗","全屏广告","权限提示-录音权限","权限提示-通讯录权限","…
- [12-09 20:48:19]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme）：42 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×42 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.main.MainActivity","windowStartMs":1796820489584,"scans":42,"statuses":{"not_matched":42},"groups":["订阅667·开屏广告"],"sampl…
- [12-09 20:48:46]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-09 20:50:19]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-09 20:51:47]ℹ️ ❓ 规则未命中（com.tencent.mobileqq）：4 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×4 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.tencent.mobileqq.activity.SplashActivity","windowStartMs":1796820451938,"scans":4,"statuses":{"not_matched":4},"groups":["订阅667·开屏广告"],"sampl…
- [12-09 20:51:47]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme）：2 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×2 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.main.MainActivity","windowStartMs":1796820499094,"scans":2,"statuses":{"not_matched":2},"groups":["订阅667·开屏广告"],"sampleR…

## 4. 异常与失败
- [12-09 20:28:06] 🔁 点击后广告疑似仍在（info.muge.appshare · 开屏广告 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E1-7qrwc ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-09 20:29:51] 🔁 点击后广告疑似仍在（info.muge.appshare · 开屏广告 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E3-7t0u6 ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- 上次崩溃堆栈: 无

## 5. 统计摘要
- 详细窗口(120 条内): 执行动作 3 · 动作失败 0 · 匹配未命中汇总 7 · 记录共 72 条
- 失败原因链: 规则未参与评估 10 · 点击后广告疑似仍在 2 · 引擎闸门拦截 8
- 跳过结果链: 已确认广告消失 0 · 结果未确认 3（eventId 关联动作行）
- 匹配性能窗口(最近样本): 事件→动作 109/109(n=3) · 动作API耗时 48/48(n=3)（p50/p95, ms）
- 应用触发榜: AppShare(info.muge.appshare) 3 次（动作执行口径，非确认跳过）

## 6. 日志说明
- 采集范围: 详细引擎日志表(上限 1200 条,本次取最近 120 条) + 触发记录表(上限 500 条,本次取 30 条) + 崩溃存档(≤20 份,非删除式读取)
- 统计口径: 「进程本次启动」计数为本次进程生命周期累计;「窗口」指本次上传所取日志条数范围;能耗口径与 7.15.14 一致(系数估算,非实测)
- 失败诊断链: 规则未参与评估(停用/不兼容/版本门槛/页面不适用) · 规则未命中(含首个未命中样本) · 动作失败(细分节点不可见/拒绝点击/手势缺失) · 点击后广告疑似仍在(代理信号) · 引擎闸门拦截
- 跳过结果状态机(v8.1.1): 动作成功后 8s 观察窗内——同规则不再命中或页面切换 → splash_dismissed；无后续证据 → result_unknown；同规则再次命中 → action_no_effect 链。同一 eventId 贯穿动作行与结果行
- 性能口径: p50/p95 为最近 64 个样本的分布，事件→动作为「事件到达→动作完成」粗口径（含排队），扫描→命中为单轮扫描内首个命中耗时
- 口径说明(v8.1.8): 「执行动作/触发/累计触发」= 动作执行成功，不等于广告确认消失；只有「已确认广告消失」才是确认口径（动作行与结果行经 eventId 关联）
- 脱敏说明: 手机号/身份证/邮箱/IPv4 在提交前后双层脱敏;屏幕内容不会上传;订阅与规则数据仅含包名/类名/选择器文本
