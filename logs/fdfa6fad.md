<!-- skip-ad-record:{"schema":2,"type":"engine-log","device":"fdfa6fad","model":"Redmi 25060RK16C","android":"17","sdk":37,"ver":"2.1.13","code":90800,"ch":"72小时自动","at":"2026-12-06T05:13:54Z"} -->

## 0. 批次历史（本设备上传事务日志，最近 1 次）
| 时间 | 版本 | 动作 | 确认消失 | 未命中 | 失败 |
|---|---|---|---|---|---|
| 2026-12-06 13:13 | v2.1.13 | 4 | 3 | 10 | 0 |

## 1. 基本环境
- 应用: 开屏卫士 v2.1.13 (90800) · 通道 gkd
- 设备: Redmi 25060RK16C (dali), Android 17 (SDK 37)
- 上传设备号: fdfa6fad（安装内稳定随机标识，用于日志归并关联，非硬件标识）
- 引擎状态: 无障碍服务运行中
- 上传时前台应用: 
- 进程本次启动: 无障碍事件 2351 · 规则扫描 422 · 拦截总数(累计) 4
- 上传通道: 72小时自动

## 2. 最新触发记录（最多 30 条）
- [12-06 12:50:13] ⚡ 执行动作（哔哩哔哩 · 开屏广告 · 规则）：clickNode · 成功 {"kind":"action_performed","message":"⚡ 执行动作（哔哩哔哩 · 开屏广告 · 规则）：clickNode · 成功","actionType":"clickNode","result":true,"durationMs":14,"subsId":667,"subsVersion"… · ✅已确认广告消失
- [12-06 12:44:11] ⚡ 执行动作（systemAdSolution · 开屏广告-全局 · 规则）：clickNode · 成功 {"kind":"action_performed","message":"⚡ 执行动作（systemAdSolution · 开屏广告-全局 · 规则）：clickNode · 成功","actionType":"clickNode","result":true,"durationMs":10,"subsId":66… · ❔结果未确认
- [12-06 12:44:01] ⚡ 执行动作（超鹿运动 · 开屏广告 · 快速查询）：clickCenter · 成功 {"kind":"action_performed","message":"⚡ 执行动作（超鹿运动 · 开屏广告 · 快速查询）：clickCenter · 成功","actionType":"clickCenter","result":true,"durationMs":444,"subsId":86,"subsVe… · ✅已确认广告消失
- [12-06 12:44:01] ⚡ 执行动作（超鹿运动 · 开屏广告-全局 · 规则）：clickCenter · 成功 {"kind":"action_performed","message":"⚡ 执行动作（超鹿运动 · 开屏广告-全局 · 规则）：clickCenter · 成功","actionType":"clickCenter","result":true,"durationMs":104,"subsId":667,"subs… · ✅已确认广告消失

## 3. 详细执行记录（引擎日志最近 120 条，时间正序；表内保留最近 1200 条）
- [12-06 12:41:17]ℹ️ 🧩 内嵌订阅已启用：id667的GKD订阅🚀（id=667 · 1014 款应用）
- [12-06 12:41:17]ℹ️ 🧩 内嵌订阅已启用：奥怪的GKD订阅（id=86 · 72 款应用）
- [12-06 12:41:17]ℹ️ 🧩 规则源就绪：2 个内嵌订阅已启用，规则引擎进入监听
- [12-06 12:41:17]ℹ️ 📦 厂商预装应用补充规则已合入本地订阅（批次 v1）：新增 4 款：com.hihonor.cloudmusic、com.hihonor.youku.video、com.hihonor.health、cn.longniu.pages——可在订阅页查看或删除
- [12-06 12:41:20]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-06 12:41:23]ℹ️ 🔔 发现新版本 v2.1.13（顶部横幅已提示，下载见「版本」页）
- [12-06 12:41:49]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-06 12:41:50]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-06 12:42:02]ℹ️ 🧭 应用暂无规则（com.miui.securitycenter）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-06 12:42:02]ℹ️ 🧱 规则未参与评估（com.miui.securitycenter）：已停用组[功能类-USB安装应用,自动点击[继续安装]/功能类-禁止获取定位/功能类-使用返回退出时直接点击[退出] 等14组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-USB安装应用,自动点击[继续安装]","功能类-禁止获取定位","功能类-使用返回退出时直接点击[退出]","功能类-电量已低于20%","功能类-高敏感权限自动确定","功能类-应用信息页-自启动提示","功能类-自动允…
- [12-06 12:42:18]ℹ️ 🧭 应用暂无规则（com.miui.personalassistant）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-06 12:42:21]ℹ️ ⚙️ 后台隐藏 → 开
- [12-06 12:42:23]ℹ️ ⚙️ 后台隐藏 → 开
- [12-06 12:43:38]ℹ️ 🧭 应用暂无规则（com.miui.packageinstaller）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-06 12:43:38]ℹ️ 🧱 规则未参与评估（com.miui.packageinstaller）：已停用组[功能类-放弃开启安全守护/功能类-自动安装/更新应用/功能类-自动允许应用安装软件 等15组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-放弃开启安全守护","功能类-自动安装/更新应用","功能类-自动允许应用安装软件","功能类-安装来源不可信","功能类-关闭备案信息弹窗","功能类-无视风险继续安装","功能类-自动勾选[已了解此应用存在风险]","功…
- [12-06 12:43:48]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-06 12:43:48]ℹ️ 🧩 规则源就绪：2 个内嵌订阅已启用，规则引擎进入监听
- [12-06 12:43:48]ℹ️ 📦 厂商预装应用补充规则已合入本地订阅（批次 v2）：新增 2 款：com.chuange.youjia、com.yxl.medicinemanager；跳过 4 款（已有同名规则组，不覆盖）——可在订阅页查看或删除
- [12-06 12:43:55]ℹ️ 🧭 应用暂无规则（com.miui.personalassistant）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-06 12:44:01]ℹ️ ⚡ 执行动作（超鹿运动 · 开屏广告-全局 · 规则）：clickCenter · 成功 {"kind":"action_performed","message":"⚡ 执行动作（超鹿运动 · 开屏广告-全局 · 规则）：clickCenter · 成功","actionType":"clickCenter","result":true,"durationMs":104,"subsId":667,"subs…
- [12-06 12:44:01]ℹ️ ⚡ 执行动作（超鹿运动 · 开屏广告 · 快速查询）：clickCenter · 成功 {"kind":"action_performed","message":"⚡ 执行动作（超鹿运动 · 开屏广告 · 快速查询）：clickCenter · 成功","actionType":"clickCenter","result":true,"durationMs":444,"subsId":86,"subsVe…
- [12-06 12:44:09]ℹ️ 🧭 应用暂无规则（com.xiaomi.market）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-06 12:44:10]ℹ️ 🧱 规则未参与评估（com.xiaomi.market）：已停用组[全屏广告-弹窗广告/局部广告-卡片广告/功能类-忽略升级 等13组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告-弹窗广告","局部广告-卡片广告","功能类-忽略升级","权限提示-通知权限","局部广告-个性化推荐卡片","功能类-自动点击[查看全部升级]","功能类-移动数据更新弹窗点击继续","功能类-[安装新版本需要关闭应用…
- [12-06 12:44:11]ℹ️ ✅ 跳过结果确认（com.chaolu.app · 开屏广告-全局 · 规则）：目标消失(同页规则不再命中) · 9996ms 内取得证据 · E1-6nigq {"eventId":"E1-6nigq","appId":"com.chaolu.app","groupName":"开屏广告-全局","ruleName":"","evidence":"目标消失(同页规则不再命中)","successAt":1796532241210,"settleAt":179653225120…
- [12-06 12:44:11]ℹ️ ✅ 跳过结果确认（com.chaolu.app · 开屏广告 · 快速查询）：目标消失(同页规则不再命中) · 9534ms 内取得证据 · E2-6nitk {"eventId":"E2-6nitk","appId":"com.chaolu.app","groupName":"开屏广告","ruleName":"快速查询","evidence":"目标消失(同页规则不再命中)","successAt":1796532241672,"settleAt":179****2512…
- [12-06 12:44:11]ℹ️ ⚡ 执行动作（systemAdSolution · 开屏广告-全局 · 规则）：clickNode · 成功 {"kind":"action_performed","message":"⚡ 执行动作（systemAdSolution · 开屏广告-全局 · 规则）：clickNode · 成功","actionType":"clickNode","result":true,"durationMs":10,"subsId":66…
- [12-06 12:44:20]ℹ️ 🧱 规则未参与评估（com.xunmeng.pinduoduo）：已停用组[更新提示/全屏广告-弹窗广告/局部广告-悬浮广告 等36组] · 当前页面(NewPageActivity)不适用规则 1 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["更新提示","全屏广告-弹窗广告","局部广告-悬浮广告","局部广告-商品详情页视频讲解窗口","功能类-多多视频每日自动签到","功能类-[上滑]继续看视频","功能类-发送图片时自动勾选原图","全屏广告-下单后出现的弹窗",…
- [12-06 12:44:20]ℹ️ ❔ 跳过结果未确认（com.miui.systemAdSolution · 开屏广告-全局 · 规则）：观察窗内无后续评估证据（页面可能已切换但无规则活动）· E3-6nq6e {"eventId":"E3-6nq6e","appId":"com.miui.systemAdSolution","groupName":"开屏广告-全局","ruleName":"","evidence":"none","successAt":1796532251206,"settleAt":179****2608…
- [12-06 12:44:28]ℹ️ ❓ 规则未命中（com.xunmeng.pinduoduo）：145 轮评估未命中 · 组[订阅86·开屏广告] · not_matched×139 · MatchDelay×1 · node_unavailable×4 · query_child_unavailable×1 · 样本[快速查询] ——上传日志可帮我们补规则 {"activityId":"com.xunmeng.pinduoduo.activity.NewPageActivity","windowStartMs":1796532260824,"scans":145,"statuses":{"not_matched":139,"MatchDelay":1,"node_unav…
- [12-06 12:44:31]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.xunmeng.pinduoduo）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-06 12:45:33]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.xunmeng.pinduoduo）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-06 12:46:39]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.xunmeng.pinduoduo）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-06 12:47:39]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.xunmeng.pinduoduo）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-06 12:48:36]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-06 12:48:38]ℹ️ ❓ 规则未命中（com.xunmeng.pinduoduo）：28 轮评估未命中 · 组[订阅86·开屏广告] · not_matched×9 · MatchTimeout×19 · 样本[快速查询] ——上传日志可帮我们补规则 {"activityId":"com.xunmeng.pinduoduo.activity.NewPageActivity","windowStartMs":1796532268880,"scans":28,"statuses":{"not_matched":9,"MatchTimeout":19},"groups":…
- [12-06 12:48:46]ℹ️ ❓ 规则未命中（com.xunmeng.pinduoduo）：109 轮评估未命中 · 组[订阅86·开屏广告 / 订阅667·开屏广告] · not_matched×72 · MatchDelay×9 · query_child_unavailable×26 · query_root_unavailable×2 · 样本[快速查询] ——上传日志可帮我们补规则 {"activityId":"com.xunmeng.pinduoduo.activity.NewPageActivity","windowStartMs":1796532518363,"scans":109,"statuses":{"not_matched":72,"MatchDelay":9,"query_chil…
- [12-06 12:48:48]ℹ️ 🧭 应用暂无规则（com.miui.securitycenter）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-06 12:50:12]ℹ️ 🧱 规则未参与评估（tv.danmaku.bili）：已停用组[局部广告-评论区顶部公告横幅/分段广告-动态推荐卡片广告/功能类-自动[展开]视频简介 等46组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["局部广告-评论区顶部公告横幅","分段广告-动态推荐卡片广告","功能类-自动[展开]视频简介","功能类-自动[关闭]弹幕","更新提示","局部广告-视频页广告","局部广告-直播间悬浮窗广告","权限提示-通知权限","分段广…
- [12-06 12:50:13]ℹ️ ⚡ 执行动作（哔哩哔哩 · 开屏广告 · 规则）：clickNode · 成功 {"kind":"action_performed","message":"⚡ 执行动作（哔哩哔哩 · 开屏广告 · 规则）：clickNode · 成功","actionType":"clickNode","result":true,"durationMs":14,"subsId":667,"subsVersion"…
- [12-06 12:50:21]ℹ️ ✅ 跳过结果确认（tv.danmaku.bili · 开屏广告 · 规则）：目标消失+页面切换 · 8040ms 内取得证据 · E4-6vhhh {"eventId":"E4-6vhhh","appId":"tv.danmaku.bili","activityId":"tv.danmaku.bili.MainActivityV2","groupName":"开屏广告","ruleName":"","evidence":"目标消失+页面切换","successAt…
- [12-06 12:50:33]ℹ️ ❓ 规则未命中（tv.danmaku.bili）：564 轮评估未命中 · 组[订阅667·开屏广告 / 订阅86·开屏广告 / 订阅667·青少年模式-全局] · not_matched×94 · MatchTimeout×470 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.bilibili.playset.MultiTypeListDetailActivityV2","windowStartMs":1796532625289,"scans":564,"statuses":{"not_matched":94,"MatchTimeout":470},"g…
- [12-06 12:50:41]ℹ️ ❓ 规则未命中（tv.danmaku.bili）：468 轮评估未命中 · 组[订阅667·开屏广告 / 订阅86·开屏广告 / 订阅667·青少年模式-全局] · not_matched×78 · MatchTimeout×390 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.bilibili.ship.theseus.playlist.UnitedPlaylistActivity","windowStartMs":1796532633363,"scans":468,"statuses":{"not_matched":78,"MatchTimeout":…
- [12-06 12:51:00]ℹ️ ❓ 规则未命中（tv.danmaku.bili）：36 轮评估未命中 · 组[订阅667·开屏广告 / 订阅86·开屏广告 / 订阅667·青少年模式-全局] · not_matched×6 · MatchTimeout×30 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.bilibili.ship.theseus.playlist.UnitedPlaylistActivity","windowStartMs":1796532641740,"scans":36,"statuses":{"not_matched":6,"MatchTimeout":30…
- [12-06 13:01:00]ℹ️ ❓ 规则未命中（tv.danmaku.bili）：168 轮评估未命中（节流汇总：21 窗口同款 · 自 1796532660018） · 组[订阅667·开屏广告 / 订阅86·开屏广告 / 订阅667·青少年模式-全局] · not_matched×28 · MatchTimeout×140 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.bilibili.ship.theseus.playlist.UnitedPlaylistActivity","windowStartMs":1796532660018,"scans":168,"statuses":{"not_matched":28,"MatchTimeout":…
- [12-06 13:11:28]ℹ️ ❓ 规则未命中（tv.danmaku.bili）：282 轮评估未命中（节流汇总：23 窗口同款 · 自 1796533260040） · 组[订阅667·开屏广告 / 订阅86·开屏广告 / 订阅667·青少年模式-全局] · not_matched×47 · MatchTimeout×235 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.bilibili.ship.theseus.playlist.UnitedPlaylistActivity","windowStartMs":1796533260040,"scans":282,"statuses":{"not_matched":47,"MatchTimeout":…
- [12-06 13:13:54]ℹ️ ❓ 规则未命中（com.xunmeng.pinduoduo）：5 轮评估未命中 · 组[订阅86·开屏广告] · not_matched×4 · query_child_unavailable×1 · 样本[快速查询] ——上传日志可帮我们补规则 {"activityId":"com.xunmeng.pinduoduo.activity.NewPageActivity","windowStartMs":1796532526790,"scans":5,"statuses":{"not_matched":4,"query_child_unavailable":1},…
- [12-06 13:13:54]ℹ️ ❓ 规则未命中（tv.danmaku.bili）：30 轮评估未命中（节流汇总：5 窗口同款 · 自 1796533888107） · 组[订阅667·开屏广告 / 订阅86·开屏广告 / 订阅667·青少年模式-全局] · not_matched×5 · MatchTimeout×25 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.bilibili.ship.theseus.playlist.UnitedPlaylistActivity","windowStartMs":1796533888107,"scans":30,"statuses":{"not_matched":5,"MatchTimeout":25…

## 4. 异常与失败
（窗口内无警告/错误级记录）
- 上次崩溃堆栈: 无

## 5. 统计摘要
- 详细窗口(120 条内): 执行动作 4 · 动作失败 0 · 匹配未命中汇总 10 · 记录共 47 条
- 失败原因链: 规则未参与评估 8 · 点击后广告疑似仍在 0 · 引擎闸门拦截 4
- 跳过结果链: 已确认广告消失 3 · 结果未确认 1（eventId 关联动作行）
- 匹配性能窗口(最近样本): 事件→动作 56/115(n=4) · 动作API耗时 14/104(n=4)（p50/p95, ms）
- 应用触发榜: 超鹿运动(com.chaolu.app) 2 次（动作执行口径，非确认跳过）
- 应用触发榜: 哔哩哔哩(tv.danmaku.bili) 1 次（动作执行口径，非确认跳过）
- 应用触发榜: systemAdSolution(com.miui.systemAdSolution) 1 次（动作执行口径，非确认跳过）

## 6. 日志说明
- 采集范围: 详细引擎日志表(上限 1200 条,本次取最近 120 条) + 触发记录表(上限 500 条,本次取 30 条) + 崩溃存档(≤20 份,非删除式读取)
- 统计口径: 「进程本次启动」计数为本次进程生命周期累计;「窗口」指本次上传所取日志条数范围;能耗口径与 7.15.14 一致(系数估算,非实测)
- 失败诊断链: 规则未参与评估(停用/不兼容/版本门槛/页面不适用) · 规则未命中(含首个未命中样本) · 动作失败(细分节点不可见/拒绝点击/手势缺失) · 点击后广告疑似仍在(代理信号) · 引擎闸门拦截
- 跳过结果状态机(v8.1.1): 动作成功后 8s 观察窗内——同规则不再命中或页面切换 → splash_dismissed；无后续证据 → result_unknown；同规则再次命中 → action_no_effect 链。同一 eventId 贯穿动作行与结果行
- 性能口径: p50/p95 为最近 64 个样本的分布，事件→动作为「事件到达→动作完成」粗口径（含排队），扫描→命中为单轮扫描内首个命中耗时
- 口径说明(v8.1.8): 「执行动作/触发/累计触发」= 动作执行成功，不等于广告确认消失；只有「已确认广告消失」才是确认口径（动作行与结果行经 eventId 关联）
- 脱敏说明: 手机号/身份证/邮箱/IPv4 在提交前后双层脱敏;屏幕内容不会上传;订阅与规则数据仅含包名/类名/选择器文本
