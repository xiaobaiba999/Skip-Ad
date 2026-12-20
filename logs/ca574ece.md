<!-- skip-ad-record:{"schema":2,"type":"engine-log","device":"ca574ece","model":"Xiaomi 2410DPN6CC","android":"17","sdk":37,"ver":"2.1.47","code":97900,"ch":"72小时自动","at":"2026-12-20T16:12:57Z"} -->

## 0. 批次历史（本设备上传事务日志，最近 1 次）
| 时间 | 版本 | 动作 | 确认消失 | 未命中 | 失败 |
|---|---|---|---|---|---|
| 2026-12-21 00:12 | v2.1.47 | 2 | 0 | 2 | 0 |

## 1. 基本环境
- 应用: 开屏卫士 v2.1.47 (97900) · 通道 gkd
- 设备: Xiaomi 2410DPN6CC (haotian), Android 17 (SDK 37)
- 上传设备号: ca574ece（安装内稳定随机标识，用于日志归并关联，非硬件标识）
- 引擎状态: 无障碍服务运行中
- 上传时前台应用: com.zai.adshield
- 进程本次启动: 无障碍事件 1104 · 规则扫描 75 · 拦截总数(累计) 2
- 上传通道: 72小时自动
- 能耗估算: 296 µWh（事件 1104×0.22 + 扫描 75×0.72，系数估算非实测）

## 2. 最新触发记录（最多 30 条）
- [12-20 23:59:14] ⚡ 执行动作（酷安 · 开屏广告 · 规则）：clickNode · 成功 · 检出:/verify/fresh/5ms {"kind":"action_performed","message":"⚡ 执行动作（酷安 · 开屏广告 · 规则）：clickNode · 成功 · 检出:/verify/fresh/5ms","actionType":"clickNode","result":true,"durationMs":9,"detec… · 🔁点击后广告疑似仍在
- [12-20 23:59:07] ⚡ 执行动作（systemAdSolution · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/root/fresh/226ms {"kind":"action_performed","message":"⚡ 执行动作（systemAdSolution · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/root/fresh/226ms","actionType":"clickNode","result":true,"dur… · ❔结果未确认

## 3. 详细执行记录（引擎日志最近 120 条，时间正序；表内保留最近 1200 条）
- [12-20 23:42:57]⚠️ 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := false，与首页「暂停防护」按钮语义一致）
- [12-20 23:42:58]ℹ️ 🧩 内嵌订阅已启用：id667的GKD订阅🚀（id=667 · 1014 款应用）
- [12-20 23:42:58]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-20 23:42:58]ℹ️ 📦 厂商预装应用补充规则已合入本地订阅（批次 v13）：新增 14 款：com.hihonor.cloudmusic、com.hihonor.youku.video、com.hihonor.health、cn.longniu.pages、com.chuange.youjia、com.yxl.medicinemanager、com.zhaopin.social、com.douban.frodo、c
- [12-20 23:42:58]ℹ️ 🛡️ 豆瓣开屏误触治理（#2237）：上游订阅坐标点击组已默认停用，官方安全规则（文本/控件面，无坐标）已合入本地订阅——需要坐标兜底可在订阅页按应用重开
- [12-20 23:42:58]ℹ️ 🛡️ 微信朋友圈误触治理（#2302）：上游订阅朋友圈规则组已默认停用（头像启发式坐标 + 任意页返回键 = 误触源），官方精准版已合入本地订阅（默认关：文字/结构点击 + 隐藏广告标记坐标限 3 次 + 返回键只救广告落地页）——需要朋友圈广告跳过的请在订阅页开启官方组
- [12-20 23:42:58]ℹ️ 🛡️ 拼多多 back 误触治理（#2804）：上游订阅弹窗广告规则组已默认停用（返回键动作挂在首页主框架上——点个人中心被弹回首页的误触源），官方安全版已合入本地订阅（只点结构关闭钮，绝不按返回键）——需要弹窗跳过的请在订阅页开启安全版组
- [12-20 23:42:59]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-20 23:43:49]⚠️ ⚠️ 订阅更新失败（id=667）：SubscriptionUpdateUrlRequestFailed · 源：https://gcore.jsdelivr.net/gh/Lin-arm/GKD_subscription@main/dist/gkd.json5
- [12-20 23:53:59]⚠️ ⚠️ 订阅更新失败（id=667）：SubscriptionUpdateUrlRequestFailed · 源：https://gcore.jsdelivr.net/gh/Lin-arm/GKD_subscription@main/dist/gkd.json5
- [12-20 23:53:59]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-20 23:57:35]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-20 23:57:35]ℹ️ ✅ 全局规则组审计：3 组启用、全局规则 4 条——开屏广告-全局链路健康（普通应用由全局组兜底命中）
- [12-20 23:57:35]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-20 23:57:35]ℹ️ ⏸️ 扫描未执行（matching_disabled）——引擎闸门拦截，广告不会被处理
- [12-20 23:57:39]⚠️ 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := true，与首页「暂停防护」按钮语义一致）
- [12-20 23:57:44]ℹ️ 🧭 应用暂无规则（com.miui.securitycenter）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-20 23:57:44]ℹ️ 🧱 规则未参与评估（com.miui.securitycenter）：已停用组[功能类-USB安装应用,自动点击[继续安装]/功能类-禁止获取定位/功能类-使用返回退出时直接点击[退出] 等10组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-USB安装应用,自动点击[继续安装]","功能类-禁止获取定位","功能类-使用返回退出时直接点击[退出]","功能类-电量已低于20%","功能类-高敏感权限自动确定","功能类-应用信息页-自启动提示","功能类-自动允…
- [12-20 23:58:38]ℹ️ 🧭 应用暂无规则（com.miui.personalassistant）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-20 23:58:40]ℹ️ 🧱 规则未参与评估（com.tencent.mm）：已停用组[分段广告-朋友圈广告/功能类-微信设备快捷登录/功能类-自动授权登录 等45组] · 当前页面(ChattingMainUI)不适用规则 17 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-朋友圈广告","功能类-微信设备快捷登录","功能类-自动授权登录","功能类-微信读书网页版扫码登录自动授权","功能类-自动领取红包","功能类-自动[关闭]已抢完的红包","功能类-自动[选中]发送原图","功能类-…
- [12-20 23:59:06]ℹ️ 🧭 应用暂无规则（com.xiaomi.market）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-20 23:59:06]ℹ️ 🧱 规则未参与评估（com.xiaomi.market）：已停用组[全屏广告-弹窗广告/局部广告-卡片广告/功能类-忽略升级 等9组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告-弹窗广告","局部广告-卡片广告","功能类-忽略升级","权限提示-通知权限","局部广告-个性化推荐卡片","功能类-自动点击[查看全部升级]","功能类-移动数据更新弹窗点击继续","功能类-[安装新版本需要关闭应用…
- [12-20 23:59:07]ℹ️ ⚡ 执行动作（systemAdSolution · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/root/fresh/226ms {"kind":"action_performed","message":"⚡ 执行动作（systemAdSolution · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/root/fresh/226ms","actionType":"clickNode","result":true,"dur…
- [12-20 23:59:12]ℹ️ 🧱 规则未参与评估（com.coolapk.market）：已停用组[分段广告-信息流广告/更新提示/权限提示-通知权限 等7组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-信息流广告","更新提示","权限提示-通知权限","局部广告-[大家还下载了]应用推荐","局部广告-信息流广告","功能类-自动保存原图","功能类-消息已读自动[确定]"],"versionFilteredRules…
- [12-20 23:59:14]ℹ️ ⚡ 执行动作（酷安 · 开屏广告 · 规则）：clickNode · 成功 · 检出:/verify/fresh/5ms {"kind":"action_performed","message":"⚡ 执行动作（酷安 · 开屏广告 · 规则）：clickNode · 成功 · 检出:/verify/fresh/5ms","actionType":"clickNode","result":true,"durationMs":9,"detec…
- [12-20 23:59:15]⚠️ 🔁 点击后广告疑似仍在（com.coolapk.market · 开屏广告 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E2-1s8pf ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-20 23:59:15]ℹ️ ❔ 跳过结果未确认（com.miui.systemAdSolution · 开屏广告-全局 · 规则）：观察窗内无后续评估证据（页面可能已切换但无规则活动）· E1-1s2u4 {"eventId":"E1-1s2u4","appId":"com.miui.systemAdSolution","groupName":"开屏广告-全局","ruleName":"","evidence":"none","successAt":1797782347356,"settleAt":179****3556…
- [12-20 23:59:53]ℹ️ ⚙️ 跳过触发提示 → 关
- [12-21 00:00:17]ℹ️ 🧭 应用暂无规则（com.microsoft.emmx）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-21 00:00:17]ℹ️ 🧱 规则未参与评估（com.microsoft.emmx）：已停用组[权限提示-通知权限/功能类-[关闭所有标签？]弹窗/功能类-关闭标签页 等7组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["权限提示-通知权限","功能类-[关闭所有标签？]弹窗","功能类-关闭标签页","功能类-[前往CSDN APP阅读全文]弹窗","功能类-自动打开外部应用","功能类-分享预览页选择在 Edge 中打开","功能类-自动确认下载…
- [12-21 00:03:34]ℹ️ 🧭 应用暂无规则（com.miui.passwords）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-21 00:10:59]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-21 00:11:00]ℹ️ 🧭 应用暂无规则（com.microsoft.emmx）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-21 00:11:00]ℹ️ 🧭 应用暂无规则（com.github.metacubex.clash.meta）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-21 00:11:00]ℹ️ 🧱 规则未参与评估（com.github.metacubex.clash.meta）：已停用组[功能类-代理页面自动点击延迟测试/功能类-自动[启动]后返回] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-代理页面自动点击延迟测试","功能类-自动[启动]后返回"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-21 00:11:03]ℹ️ 🧱 规则未参与评估（com.microsoft.emmx）：已停用组[权限提示-通知权限/功能类-[关闭所有标签？]弹窗/功能类-关闭标签页 等7组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["权限提示-通知权限","功能类-[关闭所有标签？]弹窗","功能类-关闭标签页","功能类-[前往CSDN APP阅读全文]弹窗","功能类-自动打开外部应用","功能类-分享预览页选择在 Edge 中打开","功能类-自动确认下载…
- [12-21 00:11:26]ℹ️ 🧭 应用暂无规则（com.android.fileexplorer）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-21 00:12:50]ℹ️ 🧭 应用暂无规则（com.miui.personalassistant）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-21 00:12:52]ℹ️ ❔ 跳过结果未确认（com.coolapk.market · 开屏广告 · 规则）：观察窗内无后续评估证据（页面可能已切换但无规则活动）· E2-1s8pf {"eventId":"E2-1s8pf","appId":"com.coolapk.market","activityId":"com.coolapk.market.view.main.MainActivity","groupName":"开屏广告","ruleName":"","evidence":"none","…
- [12-21 00:12:57]ℹ️ ❓ 规则未命中（com.tencent.mm）：254 轮评估未命中 · 组[订阅667·开屏广告-微信小程序 / 本地·分段广告-朋友圈广告 / 本地·全屏广告-小程序插屏广告 / 本地·全屏广告-小程序激励视频] · not_matched×202 · PrerequisitePending×26 · node_unavailable×26 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.tencent.mm.plugin.appbrand.ui.AppBrandUI00","windowStartMs":1797782331530,"scans":254,"statuses":{"not_matched":202,"PrerequisitePending":26,…
- [12-21 00:12:57]ℹ️ ❓ 规则未命中（com.trim.app）：92 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×79 · node_unavailable×13 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.trim.app.MainActivity","windowStartMs":1797783172637,"scans":92,"statuses":{"not_matched":79,"node_unavailable":13},"groups":["订阅667·开屏广告-全局"…

## 4. 异常与失败
- [12-20 23:42:57] 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := false，与首页「暂停防护」按钮语义一致）
- [12-20 23:43:49] ⚠️ 订阅更新失败（id=667）：SubscriptionUpdateUrlRequestFailed · 源：https://gcore.jsdelivr.net/gh/Lin-arm/GKD_subscription@main/dist/gkd.json5
- [12-20 23:53:59] ⚠️ 订阅更新失败（id=667）：SubscriptionUpdateUrlRequestFailed · 源：https://gcore.jsdelivr.net/gh/Lin-arm/GKD_subscription@main/dist/gkd.json5
- [12-20 23:57:39] 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := true，与首页「暂停防护」按钮语义一致）
- [12-20 23:59:15] 🔁 点击后广告疑似仍在（com.coolapk.market · 开屏广告 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E2-1s8pf ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- 上次崩溃堆栈: 无

## 5. 统计摘要
- 详细窗口(120 条内): 执行动作 2 · 动作失败 0 · 匹配未命中汇总 2 · 记录共 41 条
- 失败原因链: 规则未参与评估 11 · 点击后广告疑似仍在 1 · 引擎闸门拦截 1
- 跳过结果链: 已确认广告消失 0 · 结果未确认 2（eventId 关联动作行）
- 匹配性能窗口(最近样本): 事件→动作 5/5(n=2) · 事件→首扫 534/2159(n=64) · 动作API耗时 8/8(n=2)（p50/p95, ms）
- 检出通道窗口: 命中 n=2〔root 1 · verify 1〕｜地板补偿派发 371 次
- 应用触发榜: 酷安(com.coolapk.market) 1 次（动作执行口径，非确认跳过）
- 应用触发榜: systemAdSolution(com.miui.systemAdSolution) 1 次（动作执行口径，非确认跳过）

## 6. 日志说明
- 采集范围: 详细引擎日志表(上限 1200 条,本次取最近 120 条) + 触发记录表(上限 500 条,本次取 30 条) + 崩溃存档(≤20 份,非删除式读取)
- 统计口径: 「进程本次启动」计数为本次进程生命周期累计;「窗口」指本次上传所取日志条数范围;能耗口径与 7.15.14 一致(系数估算,非实测)
- 失败诊断链: 规则未参与评估(停用/不兼容/版本门槛/页面不适用) · 规则未命中(含首个未命中样本) · 动作失败(细分节点不可见/拒绝点击/手势缺失) · 点击后广告疑似仍在(代理信号) · 引擎闸门拦截
- 跳过结果状态机(v8.1.1): 动作成功后 8s 观察窗内——同规则不再命中或页面切换 → splash_dismissed；无后续证据 → result_unknown；同规则再次命中 → action_no_effect 链。同一 eventId 贯穿动作行与结果行
- 性能口径: p50/p95 为最近 64 个样本的分布，事件→动作为「事件到达→动作完成」粗口径（含排队），扫描→命中为单轮扫描内首个命中耗时
- 口径说明(v8.1.8): 「执行动作/触发/累计触发」= 动作执行成功，不等于广告确认消失；只有「已确认广告消失」才是确认口径（动作行与结果行经 eventId 关联）
- 脱敏说明: 手机号/身份证/邮箱/IPv4 在提交前后双层脱敏;屏幕内容不会上传;订阅与规则数据仅含包名/类名/选择器文本
