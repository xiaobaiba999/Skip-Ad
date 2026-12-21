<!-- skip-ad-record:{"schema":2,"type":"engine-log","device":"efdd80d1","model":"Redmi 25060RK16C","android":"15","sdk":35,"ver":"2.1.47","code":97900,"ch":"72小时自动","at":"2026-12-21T08:01:14Z"} -->

## 0. 批次历史（本设备上传事务日志，最近 1 次）
| 时间 | 版本 | 动作 | 确认消失 | 未命中 | 失败 |
|---|---|---|---|---|---|
| 2026-12-21 16:01 | v2.1.47 | 2 | 1 | 21 | 0 |

## 1. 基本环境
- 应用: 开屏卫士 v2.1.47 (97900) · 通道 gkd
- 设备: Redmi 25060RK16C (dali), Android 15 (SDK 35)
- 上传设备号: efdd80d1（安装内稳定随机标识，用于日志归并关联，非硬件标识）
- 引擎状态: 无障碍服务运行中
- 上传时前台应用: 
- 进程本次启动: 无障碍事件 1547 · 规则扫描 460 · 拦截总数(累计) 2
- 上传通道: 72小时自动
- 能耗估算: 671 µWh（事件 1547×0.22 + 扫描 460×0.72，系数估算非实测）

## 2. 最新触发记录（最多 30 条）
- [12-21 15:54:35] ⚡ 执行动作（知乎 · 开屏广告 · 规则）：clickNode · 成功 · 检出:/event/fresh/104ms {"kind":"action_performed","message":"⚡ 执行动作（知乎 · 开屏广告 · 规则）：clickNode · 成功 · 检出:/event/fresh/104ms","actionType":"clickNode","result":true,"durationMs":12,"det… · ❔结果未确认
- [12-21 15:53:07] ⚡ 执行动作（QQ浏览器 · 开屏广告 · 规则）：clickNode · 成功 · 检出:/root/fresh/1ms {"kind":"action_performed","message":"⚡ 执行动作（QQ浏览器 · 开屏广告 · 规则）：clickNode · 成功 · 检出:/root/fresh/1ms","actionType":"clickNode","result":true,"durationMs":6,"dete… · ✅已确认广告消失

## 3. 详细执行记录（引擎日志最近 120 条，时间正序；表内保留最近 1200 条）
- [12-21 15:31:14]⚠️ 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := false，与首页「暂停防护」按钮语义一致）
- [12-21 15:31:14]ℹ️ 🧩 内嵌订阅已启用：id667的GKD订阅🚀（id=667 · 1014 款应用）
- [12-21 15:31:14]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-21 15:31:14]ℹ️ ⏸ 防护已暂停（暂停期间不匹配不点击）
- [12-21 15:31:14]ℹ️ 📦 厂商预装应用补充规则已合入本地订阅（批次 v13）：新增 14 款：com.hihonor.cloudmusic、com.hihonor.youku.video、com.hihonor.health、cn.longniu.pages、com.chuange.youjia、com.yxl.medicinemanager、com.zhaopin.social、com.douban.frodo、c
- [12-21 15:31:14]ℹ️ 🛡️ 豆瓣开屏误触治理（#2237）：上游订阅坐标点击组已默认停用，官方安全规则（文本/控件面，无坐标）已合入本地订阅——需要坐标兜底可在订阅页按应用重开
- [12-21 15:31:14]ℹ️ 🛡️ 微信朋友圈误触治理（#2302）：上游订阅朋友圈规则组已默认停用（头像启发式坐标 + 任意页返回键 = 误触源），官方精准版已合入本地订阅（默认关：文字/结构点击 + 隐藏广告标记坐标限 3 次 + 返回键只救广告落地页）——需要朋友圈广告跳过的请在订阅页开启官方组
- [12-21 15:31:14]ℹ️ 🛡️ 拼多多 back 误触治理（#2804）：上游订阅弹窗广告规则组已默认停用（返回键动作挂在首页主框架上——点个人中心被弹回首页的误触源），官方安全版已合入本地订阅（只点结构关闭钮，绝不按返回键）——需要弹窗跳过的请在订阅页开启安全版组
- [12-21 15:31:16]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-21 15:35:20]ℹ️ ⚙️ statusService → 开
- [12-21 15:43:13]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-21 15:43:13]ℹ️ ✅ 全局规则组审计：3 组启用、全局规则 5 条——开屏广告-全局链路健康（普通应用由全局组兜底命中）
- [12-21 15:43:13]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-21 15:43:13]ℹ️ ⏸️ 扫描未执行（matching_disabled）——引擎闸门拦截，广告不会被处理
- [12-21 15:43:17]⚠️ 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := true，与首页「暂停防护」按钮语义一致）
- [12-21 15:44:11]ℹ️ 🧭 应用暂无规则（com.miui.securitycenter）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-21 15:45:00]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-21 15:45:08]ℹ️ 🧱 规则未参与评估（com.zhihu.android）：已停用组[分段广告-信息流广告/权限提示-通知权限/全屏广告-弹窗广告 等10组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-信息流广告","权限提示-通知权限","全屏广告-弹窗广告","局部广告-卡片广告","局部广告-信息流广告","局部广告-悬浮广告","更新提示","功能类-热榜页自动点击[展开更多]","功能类-自动展开回答","评价…
- [12-21 15:45:16]ℹ️ ❓ 规则未命中（com.zhihu.android）：89 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×86 · node_unavailable×3 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.zhihu.android.app.ui.activity.LauncherActivity","windowStartMs":1797839108373,"scans":89,"statuses":{"not_matched":86,"node_unavailable":3},"…
- [12-21 15:45:18]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.zhihu.android）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-21 15:45:24]ℹ️ 🧭 应用暂无规则（miui.systemui.plugin）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-21 15:45:30]ℹ️ ❓ 规则未命中（com.zhihu.android）：22 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×22 · 样本[规则2] ——上传日志可帮我们补规则 {"activityId":"com.zhihu.android.app.ui.activity.MainActivity","windowStartMs":1797839116377,"scans":22,"statuses":{"not_matched":22},"groups":["订阅667·开屏广告"],"s…
- [12-21 15:45:41]ℹ️ 🧱 规则未参与评估（com.miui.securitycenter）：已停用组[功能类-USB安装应用,自动点击[继续安装]/功能类-禁止获取定位/功能类-使用返回退出时直接点击[退出] 等10组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-USB安装应用,自动点击[继续安装]","功能类-禁止获取定位","功能类-使用返回退出时直接点击[退出]","功能类-电量已低于20%","功能类-高敏感权限自动确定","功能类-应用信息页-自启动提示","功能类-自动允…
- [12-21 15:45:45]ℹ️ 🧭 应用暂无规则（com.miui.personalassistant）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-21 15:45:57]ℹ️ 🧭 应用暂无规则（com.xiaomi.misettings）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-21 15:46:20]ℹ️ 🧱 规则未参与评估（com.baidu.netdisk）：已停用组[全屏广告-弹窗广告/局部广告-卡片广告/更新提示 等7组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告-弹窗广告","局部广告-卡片广告","更新提示","权限提示-通知权限","评价提示","局部广告-悬浮广告","分段广告-暂不开启自动备份"],"versionFilteredRules":0,"activityFilt…
- [12-21 15:46:29]ℹ️ ❓ 规则未命中（com.baidu.netdisk）：91 轮评估未命中 · 组[订阅667·开屏广告-全局] · not_matched×80 · node_unavailable×11 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.baidu.netdisk.advertise.ui.SplashAdActivity","windowStartMs":1797839180788,"scans":91,"statuses":{"not_matched":80,"node_unavailable":11},"gr…
- [12-21 15:46:30]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.baidu.netdisk）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-21 15:47:31]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.baidu.netdisk）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-21 15:48:32]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.baidu.netdisk）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-21 15:49:28]ℹ️ 🧭 应用暂无规则（com.android.fileexplorer）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-21 15:49:37]ℹ️ ❓ 规则未命中（com.baidu.netdisk）：21 轮评估未命中 · 组[订阅667·开屏广告-全局] · not_matched×18 · MatchTimeout×3 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.baidu.netdisk.ui.transfer.TransferListTabActivity","windowStartMs":1797839189147,"scans":21,"statuses":{"not_matched":18,"MatchTimeout":3},"g…
- [12-21 15:49:45]ℹ️ ❓ 规则未命中（com.baidu.netdisk）：90 轮评估未命中 · 组[订阅667·开屏广告-全局] · not_matched×79 · node_unavailable×9 · query_child_unavailable×2 · 样本[规则0] ——上传日志可帮我们补规则 {"windowStartMs":1797839377129,"scans":90,"statuses":{"not_matched":79,"node_unavailable":9,"query_child_unavailable":2},"groups":["订阅667·开屏广告-全局"],"sampleRule"…
- [12-21 15:49:49]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.baidu.netdisk）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-21 15:50:49]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.baidu.netdisk）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-21 15:51:50]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.baidu.netdisk）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-21 15:52:50]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.baidu.netdisk）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-21 15:53:06]ℹ️ 🧱 规则未参与评估（com.tencent.mtt）：已停用组[分段广告-文件界面-卡片广告/分段广告-小说阅读页面-卡片广告/分段广告-小说阅读页面-视频广告] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-文件界面-卡片广告","分段广告-小说阅读页面-卡片广告","分段广告-小说阅读页面-视频广告"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-21 15:53:07]ℹ️ ⚡ 执行动作（QQ浏览器 · 开屏广告 · 规则）：clickNode · 成功 · 检出:/root/fresh/1ms {"kind":"action_performed","message":"⚡ 执行动作（QQ浏览器 · 开屏广告 · 规则）：clickNode · 成功 · 检出:/root/fresh/1ms","actionType":"clickNode","result":true,"durationMs":6,"dete…
- [12-21 15:53:15]ℹ️ ✅ 跳过结果确认（com.tencent.mtt · 开屏广告 · 规则）：页面切换 · 8167ms 内取得证据 · E1-5w5l7 {"eventId":"E1-5w5l7","appId":"com.tencent.mtt","activityId":"com.tencent.mtt.external.reader.thirdcall.ThirdCallAllFileReaderActivity","groupName":"开屏广告","rule…
- [12-21 15:53:17]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.mtt）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-21 15:53:43]ℹ️ 🧭 应用暂无规则（com.miui.packageinstaller）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-21 15:53:43]ℹ️ 🧱 规则未参与评估（com.miui.packageinstaller）：已停用组[功能类-放弃开启安全守护/功能类-自动安装/更新应用/功能类-自动允许应用安装软件 等9组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-放弃开启安全守护","功能类-自动安装/更新应用","功能类-自动允许应用安装软件","功能类-安装来源不可信","功能类-关闭备案信息弹窗","功能类-无视风险继续安装","功能类-自动勾选[已了解此应用存在风险]","功…
- [12-21 15:54:15]ℹ️ ❓ 规则未命中（com.tencent.mtt）：205 轮评估未命中 · 组[订阅667·开屏广告 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×201 · node_unavailable×4 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.tencent.mtt.MainActivity","windowStartMs":1797839646915,"scans":205,"statuses":{"not_matched":201,"node_unavailable":4},"groups":["订阅667·开屏广告…
- [12-21 15:54:34]ℹ️ ❓ 规则未命中（com.zhihu.android）：9 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×9 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.zhihu.android.app.ui.activity.MainActivity","windowStartMs":1797839130601,"scans":9,"statuses":{"not_matched":9},"groups":["订阅667·开屏广告"],"sam…
- [12-21 15:54:35]ℹ️ ⚡ 执行动作（知乎 · 开屏广告 · 规则）：clickNode · 成功 · 检出:/event/fresh/104ms {"kind":"action_performed","message":"⚡ 执行动作（知乎 · 开屏广告 · 规则）：clickNode · 成功 · 检出:/event/fresh/104ms","actionType":"clickNode","result":true,"durationMs":12,"det…
- [12-21 15:54:35]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.zhihu.android）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-21 15:55:05]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-21 15:55:06]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-21 15:55:07]ℹ️ ❔ 跳过结果未确认（com.zhihu.android · 开屏广告 · 规则）：观察窗内无后续评估证据（页面可能已切换但无规则活动）· E2-5y13h {"eventId":"E2-5y13h","appId":"com.zhihu.android","activityId":"com.zhihu.android.app.ui.activity.LaunchAdActivity","groupName":"开屏广告","ruleName":"","evidence":…
- [12-21 15:55:07]ℹ️ 🧭 应用暂无规则（com.miui.securitycenter）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-21 15:55:15]ℹ️ ❓ 规则未命中（com.zhihu.android）：63 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×58 · node_unavailable×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.zhihu.android.app.ui.activity.MainActivity","windowStartMs":1797839707411,"scans":63,"statuses":{"not_matched":58,"node_unavailable":5},"grou…
- [12-21 15:55:29]ℹ️ 🧱 规则未参与评估（com.zhihu.android）：已停用组[分段广告-信息流广告/权限提示-通知权限/全屏广告-弹窗广告 等10组] · 当前页面(ShortContainerHostActivity)不适用规则 1 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-信息流广告","权限提示-通知权限","全屏广告-弹窗广告","局部广告-卡片广告","局部广告-信息流广告","局部广告-悬浮广告","更新提示","功能类-热榜页自动点击[展开更多]","功能类-自动展开回答","评价…
- [12-21 15:55:35]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.zhihu.android）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-21 15:56:31]ℹ️ ❓ 规则未命中（com.zhihu.android）：3 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×3 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.zhihu.android.app.ui.activity.MainActivity","windowStartMs":1797839715609,"scans":3,"statuses":{"not_matched":3},"groups":["订阅667·开屏广告"],"sam…
- [12-21 15:56:39]ℹ️ ❓ 规则未命中（com.zhihu.android）：85 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×85 · 样本[规则1] ——上传日志可帮我们补规则 {"activityId":"com.zhihu.android.feature.short_container_feature.ui.ShortContainerHostActivity","windowStartMs":1797839791284,"scans":85,"statuses":{"not_matche…
- [12-21 15:56:41]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.zhihu.android）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-21 15:56:51]ℹ️ ❓ 规则未命中（com.zhihu.android）：9 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×9 · 样本[规则2] ——上传日志可帮我们补规则 {"activityId":"com.zhihu.android.feature.short_container_feature.ui.ShortContainerHostActivity","windowStartMs":1797839799318,"scans":9,"statuses":{"not_matched…
- [12-21 15:56:59]ℹ️ ❓ 规则未命中（com.zhihu.android）：59 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×55 · node_unavailable×4 · 样本[规则1] ——上传日志可帮我们补规则 {"activityId":"com.zhihu.android.feature.short_container_feature.ui.ShortContainerHostActivity","windowStartMs":1797839811453,"scans":59,"statuses":{"not_matche…
- [12-21 15:57:43]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.zhihu.android）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-21 15:58:06]ℹ️ ❓ 规则未命中（com.zhihu.android）：5 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×5 · 样本[规则2] ——上传日志可帮我们补规则 {"activityId":"com.zhihu.android.feature.short_container_feature.ui.ShortContainerHostActivity","windowStartMs":1797839819468,"scans":5,"statuses":{"not_matched…
- [12-21 15:58:14]ℹ️ ❓ 规则未命中（com.zhihu.android）：57 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×55 · node_unavailable×2 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.zhihu.android.app.ui.activity.MainActivity","windowStartMs":1797839886517,"scans":57,"statuses":{"not_matched":55,"node_unavailable":2},"grou…
- [12-21 15:58:43]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.zhihu.android）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-21 15:59:24]ℹ️ ❓ 规则未命中（com.zhihu.android）：12 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×10 · MatchTimeout×2 · 样本[规则1] ——上传日志可帮我们补规则 {"activityId":"com.zhihu.android.feature.short_container_feature.ui.ShortContainerHostActivity","windowStartMs":1797839894865,"scans":12,"statuses":{"not_matche…
- [12-21 15:59:32]ℹ️ ❓ 规则未命中（com.zhihu.android）：52 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×50 · node_unavailable×2 · 样本[规则1] ——上传日志可帮我们补规则 {"activityId":"com.zhihu.android.feature.short_container_feature.ui.ShortContainerHostActivity","windowStartMs":1797839964459,"scans":52,"statuses":{"not_matche…
- [12-21 15:59:43]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.zhihu.android）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-21 15:59:48]ℹ️ ❓ 规则未命中（com.zhihu.android）：4 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×4 · 样本[规则1] ——上传日志可帮我们补规则 {"activityId":"com.zhihu.android.feature.short_container_feature.ui.ShortContainerHostActivity","windowStartMs":1797839972523,"scans":4,"statuses":{"not_matched…
- [12-21 16:00:44]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.zhihu.android）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-21 16:01:09]ℹ️ ❓ 规则未命中（com.zhihu.android）：99 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×94 · node_unavailable×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.zhihu.android.comment.ui.activity.EdgeToEdgeCommentListActivity","windowStartMs":1797840060035,"scans":99,"statuses":{"not_matched":94,"node_…
- [12-21 16:01:14]ℹ️ ❓ 规则未命中（com.baidu.netdisk）：36 轮评估未命中（节流汇总：1 窗口同款 · 自 1797839385285） · 组[订阅667·开屏广告-全局] · not_matched×30 · node_unavailable×3 · MatchTimeout×3 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.baidu.netdisk.permission.NewPermissionDialogActivity","windowStartMs":1797839385285,"scans":36,"statuses":{"not_matched":30,"node_unavailable…
- [12-21 16:01:14]ℹ️ ❓ 规则未命中（com.tencent.mtt）：2 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×2 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.tencent.mtt.MainActivity","windowStartMs":1797839655218,"scans":2,"statuses":{"not_matched":2},"groups":["订阅667·开屏广告"],"sampleRule":"规则0","sa…
- [12-21 16:01:14]ℹ️ ❓ 规则未命中（com.zhihu.android）：6 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×6 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.zhihu.android.comment.ui.activity.EdgeToEdgeCommentListActivity","windowStartMs":1797840069116,"scans":6,"statuses":{"not_matched":6},"groups…

## 4. 异常与失败
- [12-21 15:31:14] 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := false，与首页「暂停防护」按钮语义一致）
- [12-21 15:43:17] 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := true，与首页「暂停防护」按钮语义一致）
- 上次崩溃堆栈: 无

## 5. 统计摘要
- 详细窗口(120 条内): 执行动作 2 · 动作失败 0 · 匹配未命中汇总 21 · 记录共 72 条
- 失败原因链: 规则未参与评估 10 · 点击后广告疑似仍在 0 · 引擎闸门拦截 18
- 跳过结果链: 已确认广告消失 1 · 结果未确认 1（eventId 关联动作行）
- 匹配性能窗口(最近样本): 事件→动作 1/1(n=2) · 事件→首扫 82/2028(n=64) · 动作API耗时 6/6(n=2)（p50/p95, ms）
- 检出通道窗口: 命中 n=2〔root 1 · event 1〕｜地板补偿派发 497 次
- 应用触发榜: 知乎(com.zhihu.android) 1 次（动作执行口径，非确认跳过）
- 应用触发榜: QQ浏览器(com.tencent.mtt) 1 次（动作执行口径，非确认跳过）

## 6. 日志说明
- 采集范围: 详细引擎日志表(上限 1200 条,本次取最近 120 条) + 触发记录表(上限 500 条,本次取 30 条) + 崩溃存档(≤20 份,非删除式读取)
- 统计口径: 「进程本次启动」计数为本次进程生命周期累计;「窗口」指本次上传所取日志条数范围;能耗口径与 7.15.14 一致(系数估算,非实测)
- 失败诊断链: 规则未参与评估(停用/不兼容/版本门槛/页面不适用) · 规则未命中(含首个未命中样本) · 动作失败(细分节点不可见/拒绝点击/手势缺失) · 点击后广告疑似仍在(代理信号) · 引擎闸门拦截
- 跳过结果状态机(v8.1.1): 动作成功后 8s 观察窗内——同规则不再命中或页面切换 → splash_dismissed；无后续证据 → result_unknown；同规则再次命中 → action_no_effect 链。同一 eventId 贯穿动作行与结果行
- 性能口径: p50/p95 为最近 64 个样本的分布，事件→动作为「事件到达→动作完成」粗口径（含排队），扫描→命中为单轮扫描内首个命中耗时
- 口径说明(v8.1.8): 「执行动作/触发/累计触发」= 动作执行成功，不等于广告确认消失；只有「已确认广告消失」才是确认口径（动作行与结果行经 eventId 关联）
- 脱敏说明: 手机号/身份证/邮箱/IPv4 在提交前后双层脱敏;屏幕内容不会上传;订阅与规则数据仅含包名/类名/选择器文本
