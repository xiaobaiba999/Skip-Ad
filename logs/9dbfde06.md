<!-- skip-ad-record:{"schema":2,"type":"engine-log","device":"9dbfde06","model":"HONOR NTN-AN20","android":"12","sdk":31,"ver":"2.1.33","code":96400,"ch":"72小时自动","at":"2026-12-12T13:43:30Z"} -->

## 0. 批次历史（本设备上传事务日志，最近 1 次）
| 时间 | 版本 | 动作 | 确认消失 | 未命中 | 失败 |
|---|---|---|---|---|---|
| 2026-12-12 21:43 | v2.1.33 | 0 | 0 | 9 | 0 |

## 1. 基本环境
- 应用: 开屏卫士 v2.1.33 (96400) · 通道 gkd
- 设备: HONOR NTN-AN20 (HNNTN-MX), Android 12 (SDK 31)
- 上传设备号: 9dbfde06（安装内稳定随机标识，用于日志归并关联，非硬件标识）
- 引擎状态: 无障碍服务运行中
- 上传时前台应用: 
- 进程本次启动: 无障碍事件 492 · 规则扫描 191 · 拦截总数(累计) 0
- 上传通道: 72小时自动
- 能耗估算: 245 µWh（事件 492×0.22 + 扫描 191×0.72，系数估算非实测）

## 2. 最新触发记录（最多 30 条）
（暂无触发记录：引擎尚未成功执行任何规则——结合第 3 节匹配未命中汇总可定位原因）

## 3. 详细执行记录（引擎日志最近 120 条，时间正序；表内保留最近 1200 条）
- [12-12 21:13:31]ℹ️ 🧩 内嵌订阅已启用：id667的GKD订阅🚀（id=667 · 1014 款应用）
- [12-12 21:13:31]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-12 21:13:31]ℹ️ 📦 厂商预装应用补充规则已合入本地订阅（批次 v6）：新增 9 款：com.hihonor.cloudmusic、com.hihonor.youku.video、com.hihonor.health、cn.longniu.pages、com.chuange.youjia、com.yxl.medicinemanager、com.zhaopin.social、com.douban.frodo、com
- [12-12 21:13:31]ℹ️ 🛡️ 豆瓣开屏误触治理（#2237）：上游订阅坐标点击组已默认停用，官方安全规则（文本/控件面，无坐标）已合入本地订阅——需要坐标兜底可在订阅页按应用重开
- [12-12 21:13:31]ℹ️ 🛡️ 微信朋友圈误触治理（#2302）：上游订阅朋友圈规则组已默认停用（头像启发式坐标 + 任意页返回键 = 误触源），官方精准版已合入本地订阅（默认关：文字/结构点击 + 隐藏广告标记坐标限 3 次 + 返回键只救广告落地页）——需要朋友圈广告跳过的请在订阅页开启官方组
- [12-12 21:13:35]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-12 21:17:14]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-12 21:17:14]ℹ️ 🧭 应用暂无规则（com.hihonor.android.FloatTasks）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-12 21:17:14]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-12 21:17:34]ℹ️ 🧭 应用暂无规则（com.hihonor.hiboard）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-12 21:17:34]ℹ️ 🧱 规则未参与评估（com.hihonor.android.launcher）：已停用组[功能类-[不]添加小部件到桌面] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-[不]添加小部件到桌面"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-12 21:22:19]ℹ️ 🧱 规则未参与评估（com.zhihu.android）：已停用组[分段广告-信息流广告/权限提示-通知权限/全屏广告-弹窗广告 等10组] · 当前页面(ShortContainerHostActivity)不适用规则 1 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-信息流广告","权限提示-通知权限","全屏广告-弹窗广告","局部广告-卡片广告","局部广告-信息流广告","局部广告-悬浮广告","更新提示","功能类-热榜页自动点击[展开更多]","功能类-自动展开回答","评价…
- [12-12 21:22:23]ℹ️ 🧭 应用暂无规则（com.baidu.input_hihonor）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-12 21:22:27]ℹ️ ❓ 规则未命中（com.zhihu.android）：78 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×78 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.zhihu.android.app.ui.activity.LaunchAdActivity","windowStartMs":1797081739487,"scans":78,"statuses":{"not_matched":78},"groups":["订阅667·开屏广告"…
- [12-12 21:22:40]ℹ️ ❓ 规则未命中（io.github.ccch1mneyyy.dsh_app）：132 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×107 · node_unavailable×25 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"io.github.ccch1mneyyy.dsh_app.MainActivity","windowStartMs":1797081752418,"scans":132,"statuses":{"not_matched":107,"node_unavailable":25},"group…
- [12-12 21:22:53]ℹ️ ⏸️ 扫描未执行（rules_not_alive · io.github.ccch1mneyyy.dsh_app）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 21:25:04]ℹ️ ❓ 规则未命中（io.github.ccch1mneyyy.dsh_app）：25 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×15 · node_unavailable×5 · MatchTimeout×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"io.github.ccch1mneyyy.dsh_app.MainActivity","windowStartMs":1797081760741,"scans":25,"statuses":{"not_matched":15,"node_unavailable":5,"MatchTime…
- [12-12 21:25:13]ℹ️ ❓ 规则未命中（io.github.ccch1mneyyy.dsh_app）：130 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×93 · query_child_unavailable×12 · node_unavailable×25 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"io.github.ccch1mneyyy.dsh_app.MainActivity","windowStartMs":1797081904684,"scans":130,"statuses":{"not_matched":93,"query_child_unavailable":12,"…
- [12-12 21:25:30]ℹ️ ⏸️ 扫描未执行（rules_not_alive · io.github.ccch1mneyyy.dsh_app）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 21:27:00]ℹ️ ⏸️ 扫描未执行（rules_not_alive · io.github.ccch1mneyyy.dsh_app）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 21:29:00]ℹ️ ⏸️ 扫描未执行（rules_not_alive · io.github.ccch1mneyyy.dsh_app）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 21:30:00]ℹ️ ⏸️ 扫描未执行（rules_not_alive · io.github.ccch1mneyyy.dsh_app）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 21:31:43]ℹ️ ⏸️ 扫描未执行（rules_not_alive · io.github.ccch1mneyyy.dsh_app）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 21:33:00]ℹ️ ⏸️ 扫描未执行（rules_not_alive · io.github.ccch1mneyyy.dsh_app）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 21:34:14]ℹ️ ⏸️ 扫描未执行（rules_not_alive · io.github.ccch1mneyyy.dsh_app）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 21:35:09]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-12 21:42:16]ℹ️ 🧭 应用暂无规则（com.hihonor.android.FloatTasks）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-12 21:42:24]ℹ️ ❓ 规则未命中（io.github.ccch1mneyyy.dsh_app）：154 轮评估未命中（节流汇总：2 窗口同款 · 自 1797081913114） · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×114 · node_unavailable×35 · MatchTimeout×5 · 样本[规则0]  {"activityId":"io.github.ccch1mneyyy.dsh_app.MainActivity","windowStartMs":1797081913114,"scans":154,"statuses":{"not_matched":114,"node_unavailable":35,"MatchT…
- [12-12 21:42:34]ℹ️ ⏸️ 扫描未执行（rules_not_alive · io.github.ccch1mneyyy.dsh_app）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 21:42:52]ℹ️ 🧭 应用暂无规则（com.hihonor.hiboard）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-12 21:42:52]ℹ️ 🧱 规则未参与评估（com.hihonor.android.launcher）：已停用组[功能类-[不]添加小部件到桌面] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-[不]添加小部件到桌面"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-12 21:42:57]ℹ️ 🧱 规则未参与评估（com.zhihu.android）：已停用组[分段广告-信息流广告/权限提示-通知权限/全屏广告-弹窗广告 等10组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-信息流广告","权限提示-通知权限","全屏广告-弹窗广告","局部广告-卡片广告","局部广告-信息流广告","局部广告-悬浮广告","更新提示","功能类-热榜页自动点击[展开更多]","功能类-自动展开回答","评价…
- [12-12 21:42:57]ℹ️ ❓ 规则未命中（com.zhihu.android）：36 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×33 · node_unavailable×3 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.zhihu.android.app.ui.activity.MainActivity","windowStartMs":1797081747539,"scans":36,"statuses":{"not_matched":33,"node_unavailable":3},"grou…
- [12-12 21:43:05]ℹ️ ❓ 规则未命中（com.zhihu.android）：105 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×99 · node_unavailable×6 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.zhihu.android.app.ui.activity.LaunchAdActivity","windowStartMs":1797082977661,"scans":105,"statuses":{"not_matched":99,"node_unavailable":6},…
- [12-12 21:43:13]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.zhihu.android）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 21:43:30]ℹ️ ❓ 规则未命中（com.zhihu.android）：24 轮评估未命中（节流汇总：1 窗口同款 · 自 1797082985827） · 组[订阅667·开屏广告] · not_matched×24 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.zhihu.android.app.ui.activity.MainActivity","windowStartMs":1797082985827,"scans":24,"statuses":{"not_matched":24},"groups":["订阅667·开屏广告"],"s…
- [12-12 21:43:30]ℹ️ ❓ 规则未命中（io.github.ccch1mneyyy.dsh_app）：30 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · node_unavailable×6 · not_matched×22 · MatchTimeout×2 · 样本[规则1] ——上传日志可帮我们补规则 {"activityId":"io.github.ccch1mneyyy.dsh_app.MainActivity","windowStartMs":1797082944950,"scans":30,"statuses":{"node_unavailable":6,"not_matched":22,"MatchTime…

## 4. 异常与失败
（窗口内无警告/错误级记录）
- 上次崩溃堆栈: 无

## 5. 统计摘要
- 详细窗口(120 条内): 执行动作 0 · 动作失败 0 · 匹配未命中汇总 9 · 记录共 37 条
- 失败原因链: 规则未参与评估 7 · 点击后广告疑似仍在 0 · 引擎闸门拦截 10
- 应用触发榜: 暂无触发

## 6. 日志说明
- 采集范围: 详细引擎日志表(上限 1200 条,本次取最近 120 条) + 触发记录表(上限 500 条,本次取 30 条) + 崩溃存档(≤20 份,非删除式读取)
- 统计口径: 「进程本次启动」计数为本次进程生命周期累计;「窗口」指本次上传所取日志条数范围;能耗口径与 7.15.14 一致(系数估算,非实测)
- 失败诊断链: 规则未参与评估(停用/不兼容/版本门槛/页面不适用) · 规则未命中(含首个未命中样本) · 动作失败(细分节点不可见/拒绝点击/手势缺失) · 点击后广告疑似仍在(代理信号) · 引擎闸门拦截
- 跳过结果状态机(v8.1.1): 动作成功后 8s 观察窗内——同规则不再命中或页面切换 → splash_dismissed；无后续证据 → result_unknown；同规则再次命中 → action_no_effect 链。同一 eventId 贯穿动作行与结果行
- 性能口径: p50/p95 为最近 64 个样本的分布，事件→动作为「事件到达→动作完成」粗口径（含排队），扫描→命中为单轮扫描内首个命中耗时
- 口径说明(v8.1.8): 「执行动作/触发/累计触发」= 动作执行成功，不等于广告确认消失；只有「已确认广告消失」才是确认口径（动作行与结果行经 eventId 关联）
- 脱敏说明: 手机号/身份证/邮箱/IPv4 在提交前后双层脱敏;屏幕内容不会上传;订阅与规则数据仅含包名/类名/选择器文本
