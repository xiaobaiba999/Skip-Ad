<!-- skip-ad-record:{"schema":2,"type":"engine-log","device":"fcdf5bc4","model":"Redmi 2407FRK8EC","android":"14","sdk":34,"ver":"2.1.47","code":97900,"ch":"72小时自动","at":"2026-12-21T10:12:31Z"} -->

## 0. 批次历史（本设备上传事务日志，最近 1 次）
| 时间 | 版本 | 动作 | 确认消失 | 未命中 | 失败 |
|---|---|---|---|---|---|
| 2026-12-21 18:12 | v2.1.47 | 0 | 0 | 14 | 0 |

## 1. 基本环境
- 应用: 开屏卫士 v2.1.47 (97900) · 通道 gkd
- 设备: Redmi 2407FRK8EC (rothko), Android 14 (SDK 34)
- 上传设备号: fcdf5bc4（安装内稳定随机标识，用于日志归并关联，非硬件标识）
- 引擎状态: 无障碍服务运行中
- 上传时前台应用: 
- 进程本次启动: 无障碍事件 1230 · 规则扫描 385 · 拦截总数(累计) 0
- 上传通道: 72小时自动
- 能耗估算: 547 µWh（事件 1230×0.22 + 扫描 385×0.72，系数估算非实测）

## 2. 最新触发记录（最多 30 条）
（暂无触发记录：引擎尚未成功执行任何规则——结合第 3 节匹配未命中汇总可定位原因）

## 3. 详细执行记录（引擎日志最近 120 条，时间正序；表内保留最近 1200 条）
- [12-21 16:42:31]ℹ️ 🧩 内嵌订阅已启用：id667的GKD订阅🚀（id=667 · 1014 款应用）
- [12-21 16:42:31]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-21 16:42:31]ℹ️ 📦 厂商预装应用补充规则已合入本地订阅（批次 v13）：新增 14 款：com.hihonor.cloudmusic、com.hihonor.youku.video、com.hihonor.health、cn.longniu.pages、com.chuange.youjia、com.yxl.medicinemanager、com.zhaopin.social、com.douban.frodo、c
- [12-21 16:42:31]ℹ️ 🛡️ 豆瓣开屏误触治理（#2237）：上游订阅坐标点击组已默认停用，官方安全规则（文本/控件面，无坐标）已合入本地订阅——需要坐标兜底可在订阅页按应用重开
- [12-21 16:42:31]ℹ️ 🛡️ 微信朋友圈误触治理（#2302）：上游订阅朋友圈规则组已默认停用（头像启发式坐标 + 任意页返回键 = 误触源），官方精准版已合入本地订阅（默认关：文字/结构点击 + 隐藏广告标记坐标限 3 次 + 返回键只救广告落地页）——需要朋友圈广告跳过的请在订阅页开启官方组
- [12-21 16:42:31]ℹ️ 🛡️ 拼多多 back 误触治理（#2804）：上游订阅弹窗广告规则组已默认停用（返回键动作挂在首页主框架上——点个人中心被弹回首页的误触源），官方安全版已合入本地订阅（只点结构关闭钮，绝不按返回键）——需要弹窗跳过的请在订阅页开启安全版组
- [12-21 16:42:31]⚠️ 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := false，与首页「暂停防护」按钮语义一致）
- [12-21 16:42:31]ℹ️ ⏸ 防护已暂停（暂停期间不匹配不点击）
- [12-21 16:42:35]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-21 16:42:54]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-21 16:42:54]ℹ️ ✅ 全局规则组审计：3 组启用、全局规则 4 条——开屏广告-全局链路健康（普通应用由全局组兜底命中）
- [12-21 16:42:54]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-21 16:42:54]ℹ️ ⏸️ 扫描未执行（matching_disabled）——引擎闸门拦截，广告不会被处理
- [12-21 16:42:56]⚠️ 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := true，与首页「暂停防护」按钮语义一致）
- [12-21 16:43:02]ℹ️ 🧭 应用暂无规则（miui.systemui.plugin）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-21 16:43:22]ℹ️ 🧱 规则未参与评估（com.dragon.read）：已停用组[更新提示/局部广告-首页右侧悬浮广告/全屏广告 等15组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["更新提示","局部广告-首页右侧悬浮广告","全屏广告","全屏广告-阅读页面关注作者弹窗","分段广告-阅读页面广告","评价提示-请求好评弹窗","权限提示-通知权限","功能类-误入直播后自动[退出]","功能类-看广告自动领…
- [12-21 16:43:30]ℹ️ ❓ 规则未命中（com.dragon.read）：90 轮评估未命中 · 组[订阅667·开屏广告 / 订阅667·青少年模式-全局] · not_matched×88 · node_unavailable×2 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.component.audio.impl.ui.page.AudioPlayActivity","windowStartMs":1797842602389,"scans":90,"statuses":{"not_matched":88,"node_unava…
- [12-21 16:43:43]ℹ️ 🧭 应用暂无规则（com.quark.browser）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-21 16:43:44]ℹ️ 🧱 规则未参与评估（com.quark.browser）：已停用组[其他-设置默认浏览器提示/更新提示/全屏广告-弹窗广告 等4组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["其他-设置默认浏览器提示","更新提示","全屏广告-弹窗广告","局部广告"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-21 16:44:09]ℹ️ ❓ 规则未命中（com.miui.packageinstaller）：199 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×197 · query_child_unavailable×2 · 样本[规则0] ——上传日志可帮我们补规则 {"windowStartMs":1797842641151,"scans":199,"statuses":{"not_matched":197,"query_child_unavailable":2},"groups":["订阅667·开屏广告-全局","订阅667·更新提示-全局","订阅667·青少年模式-全局"…
- [12-21 16:44:12]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.miui.packageinstaller）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-21 16:44:15]ℹ️ 🧱 规则未参与评估（com.miui.securitycenter）：已停用组[功能类-USB安装应用,自动点击[继续安装]/功能类-禁止获取定位/功能类-使用返回退出时直接点击[退出] 等10组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-USB安装应用,自动点击[继续安装]","功能类-禁止获取定位","功能类-使用返回退出时直接点击[退出]","功能类-电量已低于20%","功能类-高敏感权限自动确定","功能类-应用信息页-自启动提示","功能类-自动允…
- [12-21 16:44:15]ℹ️ 🧭 应用暂无规则（com.miui.securitycenter）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-21 16:44:24]ℹ️ ❓ 规则未命中（com.wengui.hook）：128 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×112 · node_unavailable×16 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.wengui.hook.activity.MainActivity","windowStartMs":1797842656402,"scans":128,"statuses":{"not_matched":112,"node_unavailable":16},"groups":["…
- [12-21 16:44:26]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.wengui.hook）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-21 16:44:50]ℹ️ ❓ 规则未命中（com.dragon.read）：43 轮评估未命中 · 组[订阅667·开屏广告 / 订阅667·青少年模式-全局] · not_matched×42 · node_unavailable×1 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.pages.main.MainFragmentActivity","windowStartMs":1797842610668,"scans":43,"statuses":{"not_matched":42,"node_unavailable":1},"gro…
- [12-21 16:44:58]ℹ️ ❓ 规则未命中（com.wengui.hook）：25 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×18 · MatchTimeout×7 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.wengui.hook.activity.MainActivity","windowStartMs":1797842664776,"scans":25,"statuses":{"not_matched":18,"MatchTimeout":7},"groups":["订阅667·开…
- [12-21 16:45:06]ℹ️ ❓ 规则未命中（com.wengui.hook）：96 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×85 · query_child_unavailable×11 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.wengui.hook.activity.MainActivity","windowStartMs":1797842698581,"scans":96,"statuses":{"not_matched":85,"query_child_unavailable":11},"group…
- [12-21 16:45:10]ℹ️ ❓ 规则未命中（com.lbe.security.miui）：30 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×25 · node_unavailable×5 · 样本[规则0] ——上传日志可帮我们补规则 {"windowStartMs":1797842623422,"scans":30,"statuses":{"not_matched":25,"node_unavailable":5},"groups":["订阅667·开屏广告-全局","订阅667·更新提示-全局","订阅667·青少年模式-全局"],"sample…
- [12-21 16:45:18]ℹ️ ❓ 规则未命中（com.miui.packageinstaller）：70 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×64 · node_unavailable×1 · MatchTimeout×5 · 样本[规则1] ——上传日志可帮我们补规则 {"activityId":"com.miui.packageInstaller.ui.InstallPrepareAlertActivity","windowStartMs":1797842649163,"scans":70,"statuses":{"not_matched":64,"node_unavailable…
- [12-21 16:45:29]ℹ️ 🧭 应用暂无规则（com.android.vpndialogs）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-21 16:45:30]ℹ️ 🧭 应用暂无规则（com.adguard.android）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-21 16:45:58]ℹ️ ❓ 规则未命中（com.dragon.read）：87 轮评估未命中 · 组[订阅667·开屏广告 / 订阅667·青少年模式-全局] · not_matched×85 · node_unavailable×2 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.pages.main.MainFragmentActivity","windowStartMs":1797842690112,"scans":87,"statuses":{"not_matched":85,"node_unavailable":2},"gro…
- [12-21 16:46:08]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.dragon.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-21 18:05:18]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-21 18:05:25]ℹ️ 🧱 规则未参与评估（com.tencent.mm）：已停用组[分段广告-朋友圈广告/功能类-微信设备快捷登录/功能类-自动授权登录 等45组] · 当前页面(LauncherUI)不适用规则 17 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-朋友圈广告","功能类-微信设备快捷登录","功能类-自动授权登录","功能类-微信读书网页版扫码登录自动授权","功能类-自动领取红包","功能类-自动[关闭]已抢完的红包","功能类-自动[选中]发送原图","功能类-…
- [12-21 18:05:32]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-21 18:12:29]ℹ️ 🧱 规则未参与评估（com.dragon.read）：已停用组[更新提示/局部广告-首页右侧悬浮广告/全屏广告 等15组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["更新提示","局部广告-首页右侧悬浮广告","全屏广告","全屏广告-阅读页面关注作者弹窗","分段广告-阅读页面广告","评价提示-请求好评弹窗","权限提示-通知权限","功能类-误入直播后自动[退出]","功能类-看广告自动领…
- [12-21 18:12:31]ℹ️ ❓ 规则未命中（com.dragon.read）：162 轮评估未命中（节流汇总：4 窗口同款 · 自 1797842758005） · 组[订阅667·开屏广告 / 订阅667·青少年模式-全局] · not_matched×158 · MatchTimeout×2 · node_unavailable×2 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.pages.main.MainFragmentActivity","windowStartMs":1797842758005,"scans":162,"statuses":{"not_matched":158,"MatchTimeout":2,"node_u…
- [12-21 18:12:31]ℹ️ ❓ 规则未命中（com.lbe.security.miui）：25 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×24 · node_unavailable×1 · 样本[规则0] ——上传日志可帮我们补规则 {"windowStartMs":1797842710311,"scans":25,"statuses":{"not_matched":24,"node_unavailable":1},"groups":["订阅667·开屏广告-全局","订阅667·更新提示-全局","订阅667·青少年模式-全局"],"sample…
- [12-21 18:12:31]ℹ️ ❓ 规则未命中（com.miui.packageinstaller）：107 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×91 · node_unavailable×10 · query_child_unavailable×6 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.miui.packageInstaller.NewInstallerPrepareActivity","windowStartMs":1797842718335,"scans":107,"statuses":{"not_matched":91,"node_unavailable":…
- [12-21 18:12:31]ℹ️ ❓ 规则未命中（com.wengui.hook）：14 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · query_child_unavailable×6 · not_matched×8 · 样本[规则2] ——上传日志可帮我们补规则 {"activityId":"com.wengui.hook.activity.MainActivity","windowStartMs":1797842706641,"scans":14,"statuses":{"query_child_unavailable":6,"not_matched":8},"groups"…
- [12-21 18:12:31]ℹ️ ❓ 规则未命中（com.adguard.android）：57 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×52 · node_unavailable×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.adguard.android.ui.activity.SplashActivity","windowStartMs":1797842723344,"scans":57,"statuses":{"not_matched":52,"node_unavailable":5},"grou…

## 4. 异常与失败
- [12-21 16:42:31] 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := false，与首页「暂停防护」按钮语义一致）
- [12-21 16:42:56] 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := true，与首页「暂停防护」按钮语义一致）
- 上次崩溃堆栈: 无

## 5. 统计摘要
- 详细窗口(120 条内): 执行动作 0 · 动作失败 0 · 匹配未命中汇总 14 · 记录共 43 条
- 失败原因链: 规则未参与评估 8 · 点击后广告疑似仍在 0 · 引擎闸门拦截 5
- 检出通道窗口: 地板补偿派发 116 次
- 应用触发榜: 暂无触发

## 6. 日志说明
- 采集范围: 详细引擎日志表(上限 1200 条,本次取最近 120 条) + 触发记录表(上限 500 条,本次取 30 条) + 崩溃存档(≤20 份,非删除式读取)
- 统计口径: 「进程本次启动」计数为本次进程生命周期累计;「窗口」指本次上传所取日志条数范围;能耗口径与 7.15.14 一致(系数估算,非实测)
- 失败诊断链: 规则未参与评估(停用/不兼容/版本门槛/页面不适用) · 规则未命中(含首个未命中样本) · 动作失败(细分节点不可见/拒绝点击/手势缺失) · 点击后广告疑似仍在(代理信号) · 引擎闸门拦截
- 跳过结果状态机(v8.1.1): 动作成功后 8s 观察窗内——同规则不再命中或页面切换 → splash_dismissed；无后续证据 → result_unknown；同规则再次命中 → action_no_effect 链。同一 eventId 贯穿动作行与结果行
- 性能口径: p50/p95 为最近 64 个样本的分布，事件→动作为「事件到达→动作完成」粗口径（含排队），扫描→命中为单轮扫描内首个命中耗时
- 口径说明(v8.1.8): 「执行动作/触发/累计触发」= 动作执行成功，不等于广告确认消失；只有「已确认广告消失」才是确认口径（动作行与结果行经 eventId 关联）
- 脱敏说明: 手机号/身份证/邮箱/IPv4 在提交前后双层脱敏;屏幕内容不会上传;订阅与规则数据仅含包名/类名/选择器文本
