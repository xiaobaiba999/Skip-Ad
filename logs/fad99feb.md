<!-- skip-ad-record:{"schema":2,"type":"engine-log","device":"fad99feb","model":"OPPO PKH110","android":"16","sdk":36,"ver":"2.1.17","code":91200,"ch":"72小时自动","at":"2026-12-20T23:47:32Z"} -->

## 0. 批次历史（本设备上传事务日志，最近 1 次）
| 时间 | 版本 | 动作 | 确认消失 | 未命中 | 失败 |
|---|---|---|---|---|---|
| 2026-12-21 07:47 | v2.1.17 | 1 | 1 | 6 | 0 |

## 1. 基本环境
- 应用: 开屏卫士 v2.1.17 (91200) · 通道 gkd
- 设备: OPPO PKH110 (OP5DC1L1), Android 16 (SDK 36)
- 上传设备号: fad99feb（安装内稳定随机标识，用于日志归并关联，非硬件标识）
- 引擎状态: 无障碍服务运行中
- 上传时前台应用: 
- 进程本次启动: 无障碍事件 3363 · 规则扫描 234 · 拦截总数(累计) 1
- 上传通道: 72小时自动
- 能耗估算: 907 µWh（事件 3363×0.22 + 扫描 234×0.72，系数估算非实测）

## 2. 最新触发记录（最多 30 条）
- [12-20 23:25:14] ⚡ 执行动作（酷狗概念版 · 开屏广告 · 规则）：clickCenter · 成功 {"kind":"action_performed","message":"⚡ 执行动作（酷狗概念版 · 开屏广告 · 规则）：clickCenter · 成功","actionType":"clickCenter","result":true,"durationMs":105,"subsId":667,"subsVe… · ✅已确认广告消失

## 3. 详细执行记录（引擎日志最近 120 条，时间正序；表内保留最近 1200 条）
- [12-20 23:23:33]ℹ️ 🧩 内嵌订阅已启用：id667的GKD订阅🚀（id=667 · 1014 款应用）
- [12-20 23:23:33]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-20 23:23:33]ℹ️ 📦 厂商预装应用补充规则已合入本地订阅（批次 v3）：新增 7 款：com.hihonor.cloudmusic、com.hihonor.youku.video、com.hihonor.health、cn.longniu.pages、com.chuange.youjia、com.yxl.medicinemanager、com.zhaopin.social——可在订阅页查看或删除
- [12-20 23:23:33]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-20 23:24:11]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-20 23:24:11]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-20 23:24:29]ℹ️ 🧭 应用暂无规则（com.oplus.securitypermission）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-20 23:24:36]ℹ️ 🧭 应用暂无规则（com.oplus.notificationmanager）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-20 23:24:41]ℹ️ 🧭 应用暂无规则（com.oplus.safecenter）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-20 23:25:02]⚠️ ⚠️ 订阅更新失败（id=667）：SubscriptionUpdateUrlRequestFailed
- [12-20 23:25:06]ℹ️ 🧱 规则未参与评估（com.autonavi.minimap）：已停用组[更新提示/功能类-截屏分享/局部广告-首页上方消息提醒 等8组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["更新提示","功能类-截屏分享","局部广告-首页上方消息提醒","局部广告-首页签到卡片","局部广告-卡片广告","全屏广告","功能类-一键点亮角落","权限提示-授权蓝牙"],"versionFilteredRules":0…
- [12-20 23:25:13]ℹ️ 🧱 规则未参与评估（com.kugou.android.lite）：已停用组[全屏广告/分段广告-我的页面-右侧悬浮反馈图标/更新提示 等7组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告","分段广告-我的页面-右侧悬浮反馈图标","更新提示","功能类-播放页听歌领VIP","评价提示","分段广告-评论区广告","局部广告"],"versionFilteredRules":0,"activityFilt…
- [12-20 23:25:14]ℹ️ ⚡ 执行动作（酷狗概念版 · 开屏广告 · 规则）：clickCenter · 成功 {"kind":"action_performed","message":"⚡ 执行动作（酷狗概念版 · 开屏广告 · 规则）：clickCenter · 成功","actionType":"clickCenter","result":true,"durationMs":105,"subsId":667,"subsVe…
- [12-20 23:25:26]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-20 23:27:00]ℹ️ ✅ 跳过结果确认（com.kugou.android.lite · 开屏广告 · 规则）：目标消失+页面切换 · 105391ms 内取得证据 · E1-kihk {"eventId":"E1-kihk","appId":"com.kugou.android.lite","activityId":"com.kugou.android.app.splash.adcontainer.AdContainerActivity","groupName":"开屏广告","ruleName":…
- [12-20 23:27:03]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-20 23:32:10]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-20 23:32:12]ℹ️ 🧱 规则未参与评估（com.ss.android.ugc.aweme）：已停用组[局部广告/更新提示-关闭更新弹窗/功能类-自动[查看原图] 等30组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["局部广告","更新提示-关闭更新弹窗","功能类-自动[查看原图]","权限提示-通知权限","功能类-自动勾选原图","其他-休息提醒","全屏广告-小组件弹窗","全屏广告","权限提示-录音权限","权限提示-通讯录权限","…
- [12-20 23:32:20]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme）：70 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×70 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.main.MainActivity","windowStartMs":1797780732960,"scans":70,"statuses":{"not_matched":70},"groups":["订阅667·开屏广告"],"sampl…
- [12-20 23:32:29]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme）：38 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×38 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.detail.ui.DetailActivity","windowStartMs":1797780740964,"scans":38,"statuses":{"not_matched":38},"groups":["订阅667·开屏广告"]…
- [12-20 23:32:35]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-20 23:34:00]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-20 23:35:10]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-20 23:35:44]ℹ️ 🧭 应用暂无规则（com.sohu.inputmethod.sogouoem）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-20 23:36:10]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-20 23:37:10]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-20 23:38:20]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-20 23:39:23]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-20 23:40:30]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-20 23:41:37]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-20 23:41:58]ℹ️ 🧱 规则未参与评估（com.dragon.read）：已停用组[更新提示/局部广告-首页右侧悬浮广告/全屏广告 等15组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["更新提示","局部广告-首页右侧悬浮广告","全屏广告","全屏广告-阅读页面关注作者弹窗","分段广告-阅读页面广告","评价提示-请求好评弹窗","权限提示-通知权限","功能类-误入直播后自动[退出]","功能类-看广告自动领…
- [12-20 23:42:09]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-20 23:42:09]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-21 07:47:32]ℹ️ ❓ 规则未命中（com.autonavi.minimap）：35 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×35 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.autonavi.map.activity.NewMapActivity","windowStartMs":1797780306093,"scans":35,"statuses":{"not_matched":35},"groups":["订阅667·开屏广告"],"sampleR…
- [12-21 07:47:32]ℹ️ ❓ 规则未命中（com.oplus.consumerIRApp）：52 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×52 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.oplus.consumerIRApp.navigation.HomeActivity","windowStartMs":1797780420167,"scans":52,"statuses":{"not_matched":52},"groups":["订阅667·开屏广告-全局"…
- [12-21 07:47:32]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme）：6 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×6 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.detail.ui.DetailActivity","windowStartMs":1797780749233,"scans":6,"statuses":{"not_matched":6},"groups":["订阅667·开屏广告"],"…
- [12-21 07:47:32]ℹ️ ❓ 规则未命中（com.dragon.read）：38 轮评估未命中 · 组[订阅667·开屏广告 / 订阅667·青少年模式-全局] · not_matched×38 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.pages.main.MainFragmentActivity","windowStartMs":1797781318229,"scans":38,"statuses":{"not_matched":38},"groups":["订阅667·开屏广告","订…

## 4. 异常与失败
- [12-20 23:25:02] ⚠️ 订阅更新失败（id=667）：SubscriptionUpdateUrlRequestFailed
- 上次崩溃堆栈: 无

## 5. 统计摘要
- 详细窗口(120 条内): 执行动作 1 · 动作失败 0 · 匹配未命中汇总 6 · 记录共 37 条
- 失败原因链: 规则未参与评估 7 · 点击后广告疑似仍在 0 · 引擎闸门拦截 13
- 跳过结果链: 已确认广告消失 1 · 结果未确认 0（eventId 关联动作行）
- 匹配性能窗口(最近样本): 事件→动作 8/8(n=1) · 动作API耗时 105/105(n=1)（p50/p95, ms）
- 应用触发榜: 酷狗概念版(com.kugou.android.lite) 1 次（动作执行口径，非确认跳过）

## 6. 日志说明
- 采集范围: 详细引擎日志表(上限 1200 条,本次取最近 120 条) + 触发记录表(上限 500 条,本次取 30 条) + 崩溃存档(≤20 份,非删除式读取)
- 统计口径: 「进程本次启动」计数为本次进程生命周期累计;「窗口」指本次上传所取日志条数范围;能耗口径与 7.15.14 一致(系数估算,非实测)
- 失败诊断链: 规则未参与评估(停用/不兼容/版本门槛/页面不适用) · 规则未命中(含首个未命中样本) · 动作失败(细分节点不可见/拒绝点击/手势缺失) · 点击后广告疑似仍在(代理信号) · 引擎闸门拦截
- 跳过结果状态机(v8.1.1): 动作成功后 8s 观察窗内——同规则不再命中或页面切换 → splash_dismissed；无后续证据 → result_unknown；同规则再次命中 → action_no_effect 链。同一 eventId 贯穿动作行与结果行
- 性能口径: p50/p95 为最近 64 个样本的分布，事件→动作为「事件到达→动作完成」粗口径（含排队），扫描→命中为单轮扫描内首个命中耗时
- 口径说明(v8.1.8): 「执行动作/触发/累计触发」= 动作执行成功，不等于广告确认消失；只有「已确认广告消失」才是确认口径（动作行与结果行经 eventId 关联）
- 脱敏说明: 手机号/身份证/邮箱/IPv4 在提交前后双层脱敏;屏幕内容不会上传;订阅与规则数据仅含包名/类名/选择器文本
