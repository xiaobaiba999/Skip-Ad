<!-- skip-ad-record:{"schema":2,"type":"engine-log","device":"e7cbeb8b","model":"vivo V2166BA","android":"13","sdk":33,"ver":"2.1.49","code":98100,"ch":"72小时自动","at":"2026-12-24T06:56:16Z"} -->

## 0. 批次历史（本设备上传事务日志，最近 1 次）
| 时间 | 版本 | 动作 | 确认消失 | 未命中 | 失败 |
|---|---|---|---|---|---|
| 2026-12-24 14:56 | v2.1.49 | 0 | 0 | 14 | 0 |

## 1. 基本环境
- 应用: 开屏卫士 v2.1.49 (98100) · 通道 gkd
- 设备: vivo V2166BA (PD2224), Android 13 (SDK 33)
- 上传设备号: e7cbeb8b（安装内稳定随机标识，用于日志归并关联，非硬件标识）
- 引擎状态: 无障碍服务运行中
- 上传时前台应用: 
- 进程本次启动: 无障碍事件 2085 · 规则扫描 458 · 拦截总数(累计) 0
- 上传通道: 72小时自动
- 能耗估算: 787 µWh（事件 2085×0.22 + 扫描 458×0.72，系数估算非实测）

## 2. 最新触发记录（最多 30 条）
（暂无触发记录：引擎尚未成功执行任何规则——结合第 3 节匹配未命中汇总可定位原因）

## 3. 详细执行记录（引擎日志最近 120 条，时间正序；表内保留最近 1200 条）
- [12-24 14:18:07]⚠️ 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := false，与首页「暂停防护」按钮语义一致）
- [12-24 14:18:10]ℹ️ 🧩 内嵌订阅已启用：id667的GKD订阅🚀（id=667 · 1014 款应用）
- [12-24 14:18:10]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-24 14:18:10]ℹ️ 📦 厂商预装应用补充规则已合入本地订阅（批次 v13）：新增 14 款：com.hihonor.cloudmusic、com.hihonor.youku.video、com.hihonor.health、cn.longniu.pages、com.chuange.youjia、com.yxl.medicinemanager、com.zhaopin.social、com.douban.frodo、c
- [12-24 14:18:10]ℹ️ 🛡️ 豆瓣开屏误触治理（#2237）：上游订阅坐标点击组已默认停用，官方安全规则（文本/控件面，无坐标）已合入本地订阅——需要坐标兜底可在订阅页按应用重开
- [12-24 14:18:10]ℹ️ 🛡️ 微信朋友圈误触治理（#2302）：上游订阅朋友圈规则组已默认停用（头像启发式坐标 + 任意页返回键 = 误触源），官方精准版已合入本地订阅（默认关：文字/结构点击 + 隐藏广告标记坐标限 3 次 + 返回键只救广告落地页）——需要朋友圈广告跳过的请在订阅页开启官方组
- [12-24 14:18:10]ℹ️ 🛡️ 拼多多 back 误触治理（#2804）：上游订阅弹窗广告规则组已默认停用（返回键动作挂在首页主框架上——点个人中心被弹回首页的误触源），官方安全版已合入本地订阅（只点结构关闭钮，绝不按返回键）——需要弹窗跳过的请在订阅页开启安全版组
- [12-24 14:18:14]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-24 14:22:09]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-24 14:22:09]ℹ️ ✅ 全局规则组审计：3 组启用、全局规则 4 条——开屏广告-全局链路健康（普通应用由全局组兜底命中）
- [12-24 14:22:09]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-24 14:22:09]ℹ️ ⏸️ 扫描未执行（matching_disabled）——引擎闸门拦截，广告不会被处理
- [12-24 14:22:14]⚠️ 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := true，与首页「暂停防护」按钮语义一致）
- [12-24 14:22:32]ℹ️ 🧭 应用暂无规则（com.vivo.systemuiplugin）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-24 14:22:45]ℹ️ 🧭 应用暂无规则（com.vivo.permissionmanager）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-24 14:22:55]ℹ️ 🧱 规则未参与评估（com.tencent.mm）：已停用组[分段广告-朋友圈广告/功能类-微信设备快捷登录/功能类-自动授权登录 等45组] · 当前页面(LauncherUI)不适用规则 17 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-朋友圈广告","功能类-微信设备快捷登录","功能类-自动授权登录","功能类-微信读书网页版扫码登录自动授权","功能类-自动领取红包","功能类-自动[关闭]已抢完的红包","功能类-自动[选中]发送原图","功能类-…
- [12-24 14:26:06]ℹ️ ❓ 规则未命中（com.Kingdee.Express）：73 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · node_unavailable×33 · not_matched×40 ——上传日志可帮我们补规则 {"activityId":"com.Kingdee.Express.module.splash.SplashActivity","windowStartMs":1798093558653,"scans":73,"statuses":{"node_unavailable":33,"not_matched":40},"g…
- [12-24 14:26:08]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.Kingdee.Express）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 14:26:16]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-24 14:26:16]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-24 14:26:22]ℹ️ ✅ 全局规则组审计：3 组启用、全局规则 5 条——开屏广告-全局链路健康（普通应用由全局组兜底命中）
- [12-24 14:26:43]ℹ️ ❓ 规则未命中（com.app.rhrjk）：20 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×20 · 样本[规则0] ——上传日志可帮我们补规则 {"windowStartMs":1798093594897,"scans":20,"statuses":{"not_matched":20},"groups":["订阅667·开屏广告-全局","订阅667·更新提示-全局","订阅667·青少年模式-全局"],"sampleRule":"规则0","sampleSe…
- [12-24 14:26:44]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.app.rhrjk）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 14:27:02]ℹ️ ❓ 规则未命中（com.app.rhrjk）：10 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×1 · query_child_unavailable×1 · MatchTimeout×8 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.app.rhrjk.MainActivity","windowStartMs":1798093603839,"scans":10,"statuses":{"not_matched":1,"query_child_unavailable":1,"MatchTimeout":8},"g…
- [12-24 14:27:45]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.app.rhrjk）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 14:27:57]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-24 14:27:59]ℹ️ 🧭 应用暂无规则（com.vivo.upslide）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-24 14:27:59]ℹ️ ❓ 规则未命中（com.app.rhrjk）：114 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×109 · node_unavailable×1 · query_child_unavailable×4 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.app.rhrjk.LanzouFolderActivity","windowStartMs":1798093622085,"scans":114,"statuses":{"not_matched":109,"node_unavailable":1,"query_child_una…
- [12-24 14:28:04]ℹ️ 🧭 应用暂无规则（com.vivo.hiboard）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-24 14:28:05]ℹ️ 🧱 规则未参与评估（com.tencent.mm）：已停用组[分段广告-朋友圈广告/功能类-微信设备快捷登录/功能类-自动授权登录 等45组] · 当前页面(LauncherUI)不适用规则 17 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-朋友圈广告","功能类-微信设备快捷登录","功能类-自动授权登录","功能类-微信读书网页版扫码登录自动授权","功能类-自动领取红包","功能类-自动[关闭]已抢完的红包","功能类-自动[选中]发送原图","功能类-…
- [12-24 14:31:39]ℹ️ ❓ 规则未命中（com.tencent.mm）：42 轮评估未命中 · 组[本地·分段广告-朋友圈广告] · not_matched×15 · PrerequisitePending×24 · node_unavailable×3 · 样本[①点击[广告]] ——上传日志可帮我们补规则 {"activityId":"com.tencent.mm.plugin.profile.ui.ContactInfoUI","windowStartMs":1798093692177,"scans":42,"statuses":{"not_matched":15,"PrerequisitePending":24,"n…
- [12-24 14:33:37]ℹ️ 🧭 应用暂无规则（com.vivo.systemuiplugin）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-24 14:34:00]ℹ️ ❓ 规则未命中（com.tencent.mm）：49 轮评估未命中 · 组[本地·分段广告-朋友圈广告] · not_matched×21 · PrerequisitePending×28 · 样本[①点击[广告]] ——上传日志可帮我们补规则 {"activityId":"com.tencent.mm.plugin.profile.ui.ContactInfoUI","windowStartMs":1798093899061,"scans":49,"statuses":{"not_matched":21,"PrerequisitePending":28},"…
- [12-24 14:34:24]ℹ️ ❓ 规则未命中（com.tencent.mm）：21 轮评估未命中 · 组[本地·分段广告-朋友圈广告] · not_matched×9 · PrerequisitePending×12 · 样本[①点击[广告]] ——上传日志可帮我们补规则 {"activityId":"com.tencent.mm.plugin.profile.ui.ContactInfoUI","windowStartMs":1798094040550,"scans":21,"statuses":{"not_matched":9,"PrerequisitePending":12},"g…
- [12-24 14:37:15]ℹ️ ❓ 规则未命中（com.app.rhrjk）：228 轮评估未命中（节流汇总：2 窗口同款 · 自 1798093679366） · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×196 · node_unavailable×20 · query_child_unavailable×12 · 样本[规则0] ——上传 {"activityId":"com.app.rhrjk.BuyerWelfareActivity","windowStartMs":1798093679366,"scans":228,"statuses":{"not_matched":196,"node_unavailable":20,"query_child_un…
- [12-24 14:37:18]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.app.rhrjk）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 14:37:23]ℹ️ ❓ 规则未命中（com.app.rhrjk）：33 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×23 · query_child_unavailable×1 · MatchTimeout×9 · 样本[规则2] ——上传日志可帮我们补规则 {"activityId":"com.app.rhrjk.BuyerWelfareActivity","windowStartMs":1798094235213,"scans":33,"statuses":{"not_matched":23,"query_child_unavailable":1,"MatchTimeo…
- [12-24 14:37:31]ℹ️ ❓ 规则未命中（com.app.rhrjk）：149 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · query_child_unavailable×2 · not_matched×147 · 样本[规则2] ——上传日志可帮我们补规则 {"activityId":"com.app.rhrjk.MainActivity","windowStartMs":1798094243238,"scans":149,"statuses":{"query_child_unavailable":2,"not_matched":147},"groups":["订阅667…
- [12-24 14:38:30]ℹ️ 🧱 规则未参与评估（com.tencent.mm）：已停用组[分段广告-朋友圈广告/功能类-微信设备快捷登录/功能类-自动授权登录 等45组] · 当前页面(LauncherUI)不适用规则 17 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-朋友圈广告","功能类-微信设备快捷登录","功能类-自动授权登录","功能类-微信读书网页版扫码登录自动授权","功能类-自动领取红包","功能类-自动[关闭]已抢完的红包","功能类-自动[选中]发送原图","功能类-…
- [12-24 14:38:41]ℹ️ ❓ 规则未命中（com.app.rhrjk）：32 轮评估未命中 · 组[订阅667·更新提示-全局 / 订阅667·青少年模式-全局 / 订阅667·开屏广告-全局] · not_matched×24 · node_unavailable×3 · MatchTimeout×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.app.rhrjk.MainActivity","windowStartMs":1798094251411,"scans":32,"statuses":{"not_matched":24,"node_unavailable":3,"MatchTimeout":5},"groups"…
- [12-24 14:38:44]ℹ️ 🧭 应用暂无规则（com.vivo.hiboard）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-24 14:51:36]ℹ️ 🧱 规则未参与评估（com.tencent.mm）：已停用组[分段广告-朋友圈广告/功能类-微信设备快捷登录/功能类-自动授权登录 等45组] · 当前页面(FTSAddFriendUI)不适用规则 17 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-朋友圈广告","功能类-微信设备快捷登录","功能类-自动授权登录","功能类-微信读书网页版扫码登录自动授权","功能类-自动领取红包","功能类-自动[关闭]已抢完的红包","功能类-自动[选中]发送原图","功能类-…
- [12-24 14:51:49]ℹ️ ❓ 规则未命中（com.tencent.mm）：735 轮评估未命中（节流汇总：16 窗口同款 · 自 1798094064230） · 组[本地·分段广告-朋友圈广告] · not_matched×314 · PrerequisitePending×420 · query_child_unavailable×1 · 样本[①点击[广告]] ——上传日志可帮我们补规则 {"activityId":"com.tencent.mm.plugin.profile.ui.ContactInfoUI","windowStartMs":1798094064230,"scans":735,"statuses":{"not_matched":314,"PrerequisitePending":420…
- [12-24 14:56:15]ℹ️ ❓ 规则未命中（com.app.rhrjk）：35 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×35 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.app.rhrjk.QqBindingActivity","windowStartMs":1798094321977,"scans":35,"statuses":{"not_matched":35},"groups":["订阅667·开屏广告-全局","订阅667·更新提示-全局"…
- [12-24 14:56:15]ℹ️ ❓ 规则未命中（com.tencent.mm）：1316 轮评估未命中（节流汇总：23 窗口同款 · 自 1798095109782） · 组[本地·分段广告-朋友圈广告] · not_matched×539 · PrerequisitePending×752 · node_unavailable×17 · query_child_unavailable×8 · 样本[①点击[广告]] ——上传日 {"activityId":"com.tencent.mm.plugin.profile.ui.ContactInfoUI","windowStartMs":1798095109782,"scans":1316,"statuses":{"not_matched":539,"PrerequisitePending":75…

## 4. 异常与失败
- [12-24 14:18:07] 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := false，与首页「暂停防护」按钮语义一致）
- [12-24 14:22:14] 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := true，与首页「暂停防护」按钮语义一致）
- 上次崩溃堆栈: 无

## 5. 统计摘要
- 详细窗口(120 条内): 执行动作 0 · 动作失败 0 · 匹配未命中汇总 14 · 记录共 45 条
- 失败原因链: 规则未参与评估 7 · 点击后广告疑似仍在 0 · 引擎闸门拦截 5
- 检出通道窗口: 地板补偿派发 989 次
- 应用触发榜: 暂无触发

## 6. 日志说明
- 采集范围: 详细引擎日志表(上限 1200 条,本次取最近 120 条) + 触发记录表(上限 500 条,本次取 30 条) + 崩溃存档(≤20 份,非删除式读取)
- 统计口径: 「进程本次启动」计数为本次进程生命周期累计;「窗口」指本次上传所取日志条数范围;能耗口径与 7.15.14 一致(系数估算,非实测)
- 失败诊断链: 规则未参与评估(停用/不兼容/版本门槛/页面不适用) · 规则未命中(含首个未命中样本) · 动作失败(细分节点不可见/拒绝点击/手势缺失) · 点击后广告疑似仍在(代理信号) · 引擎闸门拦截
- 跳过结果状态机(v8.1.1): 动作成功后 8s 观察窗内——同规则不再命中或页面切换 → splash_dismissed；无后续证据 → result_unknown；同规则再次命中 → action_no_effect 链。同一 eventId 贯穿动作行与结果行
- 性能口径: p50/p95 为最近 64 个样本的分布，事件→动作为「事件到达→动作完成」粗口径（含排队），扫描→命中为单轮扫描内首个命中耗时
- 口径说明(v8.1.8): 「执行动作/触发/累计触发」= 动作执行成功，不等于广告确认消失；只有「已确认广告消失」才是确认口径（动作行与结果行经 eventId 关联）
- 脱敏说明: 手机号/身份证/邮箱/IPv4 在提交前后双层脱敏;屏幕内容不会上传;订阅与规则数据仅含包名/类名/选择器文本
