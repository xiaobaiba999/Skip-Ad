<!-- skip-ad-record:{"schema":2,"type":"engine-log","device":"3b3fab7e","model":"Xiaomi 25098PN5AC","android":"17","sdk":37,"ver":"2.1.16","code":91100,"ch":"72小时自动","at":"2026-12-07T00:50:45Z"} -->

## 0. 批次历史（本设备上传事务日志，最近 1 次）
| 时间 | 版本 | 动作 | 确认消失 | 未命中 | 失败 |
|---|---|---|---|---|---|
| 2026-12-07 08:50 | v2.1.16 | 0 | 0 | 11 | 0 |

## 1. 基本环境
- 应用: 开屏卫士 v2.1.16 (91100) · 通道 gkd
- 设备: Xiaomi 25098PN5AC (pandora), Android 17 (SDK 37)
- 上传设备号: 3b3fab7e（安装内稳定随机标识，用于日志归并关联，非硬件标识）
- 引擎状态: 无障碍服务运行中
- 上传时前台应用: 
- 进程本次启动: 无障碍事件 1786 · 规则扫描 583 · 拦截总数(累计) 0
- 上传通道: 72小时自动
- 能耗估算: 811 µWh（事件 1786×0.22 + 扫描 583×0.72，系数估算非实测）

## 2. 最新触发记录（最多 30 条）
（暂无触发记录：引擎尚未成功执行任何规则——结合第 3 节匹配未命中汇总可定位原因）

## 3. 详细执行记录（引擎日志最近 120 条，时间正序；表内保留最近 1200 条）
- [12-07 07:48:02]ℹ️ 🧩 内嵌订阅已启用：id667的GKD订阅🚀（id=667 · 1014 款应用）
- [12-07 07:48:02]ℹ️ 🧩 内嵌订阅已启用：奥怪的GKD订阅（id=86 · 72 款应用）
- [12-07 07:48:02]ℹ️ 🧩 规则源就绪：2 个内嵌订阅已启用，规则引擎进入监听
- [12-07 07:48:02]ℹ️ 📦 厂商预装应用补充规则已合入本地订阅（批次 v1）：新增 4 款：com.hihonor.cloudmusic、com.hihonor.youku.video、com.hihonor.health、cn.longniu.pages——可在订阅页查看或删除
- [12-07 07:48:08]ℹ️ 🔔 发现新版本 v2.1.16（顶部横幅已提示，下载见「版本」页）
- [12-07 07:48:10]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-07 07:48:56]ℹ️ 🧹 已自动移除内嵌订阅 #86（订阅择优收敛：该源约两个月未更新且日志实证评估负载最高、跳过产出最低，v8.1.8 起卫士最多保留两个订阅源。如仍需要可在订阅页手动重新添加）
- [12-07 07:48:56]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-07 07:48:56]ℹ️ 📦 厂商预装应用补充规则已合入本地订阅（批次 v3）：新增 3 款：com.chuange.youjia、com.yxl.medicinemanager、com.zhaopin.social；跳过 4 款（已有同名规则组，不覆盖）——可在订阅页查看或删除
- [12-07 07:49:56]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-07 07:50:09]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-07 07:50:09]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-07 07:50:10]ℹ️ 🧭 应用暂无规则（miui.systemui.plugin）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-07 07:50:35]ℹ️ 🧭 应用暂无规则（com.miui.securitycenter）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-07 07:50:36]ℹ️ 🧱 规则未参与评估（com.miui.securitycenter）：已停用组[功能类-USB安装应用,自动点击[继续安装]/功能类-禁止获取定位/功能类-使用返回退出时直接点击[退出] 等10组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-USB安装应用,自动点击[继续安装]","功能类-禁止获取定位","功能类-使用返回退出时直接点击[退出]","功能类-电量已低于20%","功能类-高敏感权限自动确定","功能类-应用信息页-自启动提示","功能类-自动允…
- [12-07 07:50:46]ℹ️ 🧭 应用暂无规则（com.miui.personalassistant）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-07 07:50:55]ℹ️ ⚙️ 后台隐藏 → 开
- [12-07 07:54:18]ℹ️ 🧭 应用暂无规则（com.duokan.phone.remotecontroller）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-07 07:54:18]ℹ️ 🧱 规则未参与评估（com.duokan.phone.remotecontroller）：已停用组[权限提示-定位权限/局部广告] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["权限提示-定位权限","局部广告"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-07 07:56:58]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-07 08:46:19]ℹ️ 🧭 应用暂无规则（miui.systemui.plugin）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-07 08:46:19]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-07 08:46:20]ℹ️ 🧭 应用暂无规则（com.miui.securitycenter）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-07 08:46:32]ℹ️ ❓ 规则未命中（uni.UNI2FFF0BF）：83 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×83 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"io.dcloud.PandoraEntryActivity","windowStartMs":1796604381015,"scans":83,"statuses":{"not_matched":83},"groups":["订阅667·开屏广告-全局","订阅667·更新提示-全局",…
- [12-07 08:46:40]ℹ️ ❓ 规则未命中（uni.UNI2FFF0BF）：90 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×90 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"io.dcloud.PandoraEntryActivity","windowStartMs":1796604392368,"scans":90,"statuses":{"not_matched":90},"groups":["订阅667·开屏广告-全局","订阅667·更新提示-全局",…
- [12-07 08:46:50]ℹ️ ❓ 规则未命中（uni.UNI2FFF0BF）：107 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×98 · node_unavailable×9 · 样本[规则2] ——上传日志可帮我们补规则 {"activityId":"io.dcloud.PandoraEntryActivity","windowStartMs":1796604400369,"scans":107,"statuses":{"not_matched":98,"node_unavailable":9},"groups":["订阅667·开屏广…
- [12-07 08:46:58]ℹ️ ❓ 规则未命中（uni.UNI2FFF0BF）：183 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×161 · node_unavailable×22 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"io.dcloud.PandoraEntryActivity","windowStartMs":1796604410483,"scans":183,"statuses":{"not_matched":161,"node_unavailable":22},"groups":["订阅667·开…
- [12-07 08:47:21]ℹ️ ⏸️ 扫描未执行（rules_not_alive · uni.UNI2FFF0BF）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-07 08:47:23]ℹ️ ❓ 规则未命中（uni.UNI2FFF0BF）：40 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×30 · node_unavailable×5 · MatchTimeout×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"io.dcloud.PandoraEntryActivity","windowStartMs":1796604418486,"scans":40,"statuses":{"not_matched":30,"node_unavailable":5,"MatchTimeout":5},"gro…
- [12-07 08:47:31]ℹ️ ❓ 规则未命中（uni.UNI2FFF0BF）：144 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×134 · node_unavailable×10 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"io.dcloud.PandoraEntryActivity","windowStartMs":1796604443624,"scans":144,"statuses":{"not_matched":134,"node_unavailable":10},"groups":["订阅667·开…
- [12-07 08:49:32]ℹ️ ⏸️ 扫描未执行（rules_not_alive · uni.UNI2FFF0BF）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-07 08:49:52]ℹ️ ❓ 规则未命中（uni.UNI2FFF0BF）：76 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · node_unavailable×14 · not_matched×62 ——上传日志可帮我们补规则 {"activityId":"io.dcloud.PandoraEntryActivity","windowStartMs":1796604582759,"scans":76,"statuses":{"node_unavailable":14,"not_matched":62},"groups":["订阅667·开屏广…
- [12-07 08:50:00]ℹ️ ❓ 规则未命中（uni.UNI2FFF0BF）：175 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×146 · node_unavailable×29 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"io.dcloud.PandoraEntryActivity","windowStartMs":1796604592613,"scans":175,"statuses":{"not_matched":146,"node_unavailable":29},"groups":["订阅667·开…
- [12-07 08:50:17]ℹ️ ❓ 规则未命中（uni.UNI2FFF0BF）：50 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×39 · node_unavailable×6 · MatchTimeout×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"io.dcloud.PandoraEntryActivity","windowStartMs":1796604600666,"scans":50,"statuses":{"not_matched":39,"node_unavailable":6,"MatchTimeout":5},"gro…
- [12-07 08:50:26]ℹ️ ❓ 规则未命中（uni.UNI2FFF0BF）：175 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×162 · query_child_unavailable×2 · node_unavailable×11 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"io.dcloud.PandoraEntryActivity","windowStartMs":1796604617938,"scans":175,"statuses":{"not_matched":162,"query_child_unavailable":2,"node_unavail…
- [12-07 08:50:43]ℹ️ ⏸️ 扫描未执行（rules_not_alive · uni.UNI2FFF0BF）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-07 08:50:45]ℹ️ ❓ 规则未命中（uni.UNI2FFF0BF）：100 轮评估未命中（节流汇总：1 窗口同款 · 自 1796604626038） · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×79 · node_unavailable×16 · MatchTimeout×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"io.dcloud.PandoraEntryActivity","windowStartMs":1796604626038,"scans":100,"statuses":{"not_matched":79,"node_unavailable":16,"MatchTimeout":5},"g…

## 4. 异常与失败
（窗口内无警告/错误级记录）
- 上次崩溃堆栈: 无

## 5. 统计摘要
- 详细窗口(120 条内): 执行动作 0 · 动作失败 0 · 匹配未命中汇总 11 · 记录共 37 条
- 失败原因链: 规则未参与评估 5 · 点击后广告疑似仍在 0 · 引擎闸门拦截 5
- 应用触发榜: 暂无触发

## 6. 日志说明
- 采集范围: 详细引擎日志表(上限 1200 条,本次取最近 120 条) + 触发记录表(上限 500 条,本次取 30 条) + 崩溃存档(≤20 份,非删除式读取)
- 统计口径: 「进程本次启动」计数为本次进程生命周期累计;「窗口」指本次上传所取日志条数范围;能耗口径与 7.15.14 一致(系数估算,非实测)
- 失败诊断链: 规则未参与评估(停用/不兼容/版本门槛/页面不适用) · 规则未命中(含首个未命中样本) · 动作失败(细分节点不可见/拒绝点击/手势缺失) · 点击后广告疑似仍在(代理信号) · 引擎闸门拦截
- 跳过结果状态机(v8.1.1): 动作成功后 8s 观察窗内——同规则不再命中或页面切换 → splash_dismissed；无后续证据 → result_unknown；同规则再次命中 → action_no_effect 链。同一 eventId 贯穿动作行与结果行
- 性能口径: p50/p95 为最近 64 个样本的分布，事件→动作为「事件到达→动作完成」粗口径（含排队），扫描→命中为单轮扫描内首个命中耗时
- 口径说明(v8.1.8): 「执行动作/触发/累计触发」= 动作执行成功，不等于广告确认消失；只有「已确认广告消失」才是确认口径（动作行与结果行经 eventId 关联）
- 脱敏说明: 手机号/身份证/邮箱/IPv4 在提交前后双层脱敏;屏幕内容不会上传;订阅与规则数据仅含包名/类名/选择器文本
