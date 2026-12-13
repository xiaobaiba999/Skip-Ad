<!-- skip-ad-record:{"schema":2,"type":"engine-log","device":"5bae1aa0","model":"vivo V2618A","android":"17","sdk":37,"ver":"2.1.35","code":96700,"ch":"72小时自动","at":"2026-12-13T14:57:46Z"} -->

## 0. 批次历史（本设备上传事务日志，最近 1 次）
| 时间 | 版本 | 动作 | 确认消失 | 未命中 | 失败 |
|---|---|---|---|---|---|
| 2026-12-13 22:57 | v2.1.35 | 1 | 0 | 10 | 0 |

## 1. 基本环境
- 应用: 开屏卫士 v2.1.35 (96700) · 通道 gkd
- 设备: vivo V2618A (PD2618), Android 17 (SDK 37)
- 上传设备号: 5bae1aa0（安装内稳定随机标识，用于日志归并关联，非硬件标识）
- 引擎状态: 无障碍服务运行中
- 上传时前台应用: 
- 进程本次启动: 无障碍事件 2115 · 规则扫描 218 · 拦截总数(累计) 1
- 上传通道: 72小时自动
- 能耗估算: 621 µWh（事件 2115×0.22 + 扫描 218×0.72，系数估算非实测）

## 2. 最新触发记录（最多 30 条）
- [12-13 22:32:14] ⚡ 执行动作（vivo 官网 · 开屏广告 · 规则）：clickCenter · 成功 {"kind":"action_performed","message":"⚡ 执行动作（vivo 官网 · 开屏广告 · 规则）：clickCenter · 成功","actionType":"clickCenter","result":true,"durationMs":103,"subsId":667,"subs… · 🔁点击后广告疑似仍在

## 3. 详细执行记录（引擎日志最近 120 条，时间正序；表内保留最近 1200 条）
- [12-13 21:55:22]ℹ️ ⏸ 防护已暂停（暂停期间不匹配不点击）
- [12-13 21:55:22]ℹ️ 🧩 内嵌订阅已启用：id667的GKD订阅🚀（id=667 · 1014 款应用）
- [12-13 21:55:22]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-13 21:55:22]ℹ️ 📦 厂商预装应用补充规则已合入本地订阅（批次 v6）：新增 9 款：com.hihonor.cloudmusic、com.hihonor.youku.video、com.hihonor.health、cn.longniu.pages、com.chuange.youjia、com.yxl.medicinemanager、com.zhaopin.social、com.douban.frodo、com
- [12-13 21:55:22]ℹ️ 🛡️ 豆瓣开屏误触治理（#2237）：上游订阅坐标点击组已默认停用，官方安全规则（文本/控件面，无坐标）已合入本地订阅——需要坐标兜底可在订阅页按应用重开
- [12-13 21:55:22]ℹ️ 🛡️ 微信朋友圈误触治理（#2302）：上游订阅朋友圈规则组已默认停用（头像启发式坐标 + 任意页返回键 = 误触源），官方精准版已合入本地订阅（默认关：文字/结构点击 + 隐藏广告标记坐标限 3 次 + 返回键只救广告落地页）——需要朋友圈广告跳过的请在订阅页开启官方组
- [12-13 21:55:23]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-13 22:22:31]ℹ️ 🔔 发现新版本 v2.1.35（顶部横幅已提示，下载见「版本」页）
- [12-13 22:23:30]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-13 22:23:30]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-13 22:23:57]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-13 22:23:57]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-13 22:23:57]ℹ️ ⏸️ 扫描未执行（matching_disabled）——引擎闸门拦截，广告不会被处理
- [12-13 22:23:58]ℹ️ 🧭 应用暂无规则（com.vivo.upslide）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-13 22:24:16]ℹ️ 🧭 应用暂无规则（com.vivo.permissionmanager）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-13 22:24:25]ℹ️ 🧭 应用暂无规则（com.iqoo.secure）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-13 22:24:26]ℹ️ 🧱 规则未参与评估（com.bbk.appstore）：当前页面(AppManageActivity)不适用规则 3 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":[],"versionFilteredRules":0,"activityFilteredRules":3}
- [12-13 22:24:32]ℹ️ 🧭 应用暂无规则（com.vivo.systemuiplugin）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-13 22:24:34]ℹ️ 🧭 应用暂无规则（com.iqoo.powersaving）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-13 22:24:46]ℹ️ ⚙️ 后台隐藏 → 开
- [12-13 22:24:56]ℹ️ ⚙️ 无障碍也让路（局部关闭） → 开
- [12-13 22:25:22]ℹ️ ⏸️ 扫描未执行（matching_disabled）——引擎闸门拦截，广告不会被处理
- [12-13 22:31:40]ℹ️ ⏸️ 扫描未执行（matching_disabled）——引擎闸门拦截，广告不会被处理
- [12-13 22:31:59]ℹ️ ▶ 防护已恢复（匹配+点击全开）
- [12-13 22:32:05]ℹ️ 🧭 应用暂无规则（hello.litiaotiao.app）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-13 22:32:08]ℹ️ 🧱 规则未参与评估（li.songe.gkd）：当前页面(MainActivity)不适用规则 1 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":[],"versionFilteredRules":0,"activityFilteredRules":1}
- [12-13 22:32:14]ℹ️ ⚡ 执行动作（vivo 官网 · 开屏广告 · 规则）：clickCenter · 成功 {"kind":"action_performed","message":"⚡ 执行动作（vivo 官网 · 开屏广告 · 规则）：clickCenter · 成功","actionType":"clickCenter","result":true,"durationMs":103,"subsId":667,"subs…
- [12-13 22:32:14]⚠️ 🔁 点击后广告疑似仍在（com.vivo.space · 开屏广告 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E1-86d7m ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-13 22:32:19]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.vivo.space）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-13 22:32:50]ℹ️ 🧭 应用暂无规则（com.vivo.gamecube）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-13 22:32:50]ℹ️ ❔ 跳过结果未确认（com.vivo.space · 开屏广告 · 规则）：观察窗内无后续评估证据（页面可能已切换但无规则活动）· E1-86d7m {"eventId":"E1-86d7m","appId":"com.vivo.space","activityId":"com.vivo.space.ui.VivoSpaceTabActivity","groupName":"开屏广告","ruleName":"","evidence":"none","success…
- [12-13 22:32:59]ℹ️ ❓ 规则未命中（com.kurogame.mingchao）：139 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · query_child_unavailable×2 · not_matched×112 · node_unavailable×25 · 样本[规则2] ——上传日志可帮我们补规则 {"windowStartMs":1797172370912,"scans":139,"statuses":{"query_child_unavailable":2,"not_matched":112,"node_unavailable":25},"groups":["订阅667·开屏广告-全局","订阅667·更新提…
- [12-13 22:33:04]ℹ️ 🧭 应用暂无规则（com.vivo.sdkplugin）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-13 22:33:04]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.kurogame.mingchao）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-13 22:33:07]ℹ️ ❓ 规则未命中（com.kurogame.mingchao）：70 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×55 · node_unavailable×10 · MatchTimeout×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.epicgames.ue4.GameActivity","windowStartMs":1797172379323,"scans":70,"statuses":{"not_matched":55,"node_unavailable":10,"MatchTimeout":5},"gr…
- [12-13 22:33:16]ℹ️ ❓ 规则未命中（com.kurogame.mingchao）：143 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×118 · node_unavailable×25 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.epicgames.ue4.GameActivity","windowStartMs":1797172387397,"scans":143,"statuses":{"not_matched":118,"node_unavailable":25},"groups":["订阅667·开…
- [12-13 22:33:26]ℹ️ ❓ 规则未命中（com.kurogame.mingchao）：5 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · MatchTimeout×5 ——上传日志可帮我们补规则 {"activityId":"com.epicgames.ue4.GameActivity","windowStartMs":1797172396157,"scans":5,"statuses":{"MatchTimeout":5},"groups":["订阅667·开屏广告-全局","订阅667·更新提示-全局","…
- [12-13 22:33:34]ℹ️ ❓ 规则未命中（com.kurogame.mingchao）：80 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×66 · node_unavailable×14 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.epicgames.ue4.GameActivity","windowStartMs":1797172406290,"scans":80,"statuses":{"not_matched":66,"node_unavailable":14},"groups":["订阅667·开屏广…
- [12-13 22:37:12]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-13 22:39:31]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-13 22:39:32]ℹ️ ❓ 规则未命中（com.kurogame.mingchao）：105 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · node_unavailable×25 · not_matched×80 ——上传日志可帮我们补规则 {"activityId":"com.epicgames.ue4.GameActivity","windowStartMs":1797172414462,"scans":105,"statuses":{"node_unavailable":25,"not_matched":80},"groups":["订阅667·开屏…
- [12-13 22:39:34]ℹ️ 🧭 应用暂无规则（com.vivo.systemuiplugin）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-13 22:42:30]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-13 22:44:17]ℹ️ ❓ 规则未命中（com.kurogame.mingchao）：20 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×15 · node_unavailable×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.epicgames.ue4.GameActivity","windowStartMs":1797172772706,"scans":20,"statuses":{"not_matched":15,"node_unavailable":5},"groups":["订阅667·开屏广告…
- [12-13 22:44:18]ℹ️ 🧭 应用暂无规则（com.vivo.gamecube）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-13 22:44:20]ℹ️ 🧭 应用暂无规则（com.vivo.nightpearl）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-13 22:47:14]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-13 22:50:25]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-13 22:51:16]ℹ️ ❓ 规则未命中（com.kurogame.mingchao）：75 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×75 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.epicgames.ue4.GameActivity","windowStartMs":1797173057862,"scans":75,"statuses":{"not_matched":75},"groups":["订阅667·开屏广告-全局","订阅667·更新提示-全局",…
- [12-13 22:51:25]ℹ️ ❓ 规则未命中（com.kurogame.mingchao）：130 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×100 · node_unavailable×30 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.epicgames.ue4.GameActivity","windowStartMs":1797173476863,"scans":130,"statuses":{"not_matched":100,"node_unavailable":30},"groups":["订阅667·开…
- [12-13 22:57:20]ℹ️ 🧭 应用暂无规则（com.vivo.gamecube）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-13 22:57:21]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.kurogame.mingchao）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-13 22:57:46]ℹ️ ❓ 规则未命中（com.kurogame.mingchao）：15 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · node_unavailable×5 · not_matched×5 · MatchTimeout×5 ——上传日志可帮我们补规则 {"activityId":"com.epicgames.ue4.GameActivity","windowStartMs":1797173485330,"scans":15,"statuses":{"node_unavailable":5,"not_matched":5,"MatchTimeout":5},"grou…

## 4. 异常与失败
- [12-13 22:32:14] 🔁 点击后广告疑似仍在（com.vivo.space · 开屏广告 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E1-86d7m ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- 上次崩溃堆栈: 无

## 5. 统计摘要
- 详细窗口(120 条内): 执行动作 1 · 动作失败 0 · 匹配未命中汇总 10 · 记录共 53 条
- 失败原因链: 规则未参与评估 5 · 点击后广告疑似仍在 1 · 引擎闸门拦截 11
- 跳过结果链: 已确认广告消失 0 · 结果未确认 1（eventId 关联动作行）
- 匹配性能窗口(最近样本): 事件→动作 84/84(n=1) · 动作API耗时 103/103(n=1)（p50/p95, ms）
- 应用触发榜: vivo 官网(com.vivo.space) 1 次（动作执行口径，非确认跳过）

## 6. 日志说明
- 采集范围: 详细引擎日志表(上限 1200 条,本次取最近 120 条) + 触发记录表(上限 500 条,本次取 30 条) + 崩溃存档(≤20 份,非删除式读取)
- 统计口径: 「进程本次启动」计数为本次进程生命周期累计;「窗口」指本次上传所取日志条数范围;能耗口径与 7.15.14 一致(系数估算,非实测)
- 失败诊断链: 规则未参与评估(停用/不兼容/版本门槛/页面不适用) · 规则未命中(含首个未命中样本) · 动作失败(细分节点不可见/拒绝点击/手势缺失) · 点击后广告疑似仍在(代理信号) · 引擎闸门拦截
- 跳过结果状态机(v8.1.1): 动作成功后 8s 观察窗内——同规则不再命中或页面切换 → splash_dismissed；无后续证据 → result_unknown；同规则再次命中 → action_no_effect 链。同一 eventId 贯穿动作行与结果行
- 性能口径: p50/p95 为最近 64 个样本的分布，事件→动作为「事件到达→动作完成」粗口径（含排队），扫描→命中为单轮扫描内首个命中耗时
- 口径说明(v8.1.8): 「执行动作/触发/累计触发」= 动作执行成功，不等于广告确认消失；只有「已确认广告消失」才是确认口径（动作行与结果行经 eventId 关联）
- 脱敏说明: 手机号/身份证/邮箱/IPv4 在提交前后双层脱敏;屏幕内容不会上传;订阅与规则数据仅含包名/类名/选择器文本
