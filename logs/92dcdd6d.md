<!-- skip-ad-record:{"schema":2,"type":"engine-log","device":"92dcdd6d","model":"Xiaomi MI 6","android":"9","sdk":28,"ver":"2.1.47","code":97900,"ch":"72小时自动","at":"2026-12-23T14:37:34Z"} -->

## 0. 批次历史（本设备上传事务日志，最近 1 次）
| 时间 | 版本 | 动作 | 确认消失 | 未命中 | 失败 |
|---|---|---|---|---|---|
| 2026-12-23 22:37 | v2.1.47 | 2 | 0 | 13 | 0 |

## 1. 基本环境
- 应用: 开屏卫士 v2.1.47 (97900) · 通道 gkd
- 设备: Xiaomi MI 6 (sagit), Android 9 (SDK 28)
- 上传设备号: 92dcdd6d（安装内稳定随机标识，用于日志归并关联，非硬件标识）
- 引擎状态: 无障碍服务运行中
- 上传时前台应用: 
- 进程本次启动: 无障碍事件 1314 · 规则扫描 304 · 拦截总数(累计) 2
- 上传通道: 72小时自动
- 能耗估算: 507 µWh（事件 1314×0.22 + 扫描 304×0.72，系数估算非实测）

## 2. 最新触发记录（最多 30 条）
- [12-23 17:47:46] ⚡ 执行动作（msa · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/event/fresh/456ms {"kind":"action_performed","message":"⚡ 执行动作（msa · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/event/fresh/456ms","actionType":"clickNode","result":true,"durationMs":37,… · ❔结果未确认
- [12-23 16:19:07] ⚡ 执行动作（msa · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/root/fresh/253ms {"kind":"action_performed","message":"⚡ 执行动作（msa · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/root/fresh/253ms","actionType":"clickNode","result":true,"durationMs":37,"… · ❔结果未确认

## 3. 详细执行记录（引擎日志最近 120 条，时间正序；表内保留最近 1200 条）
- [12-23 16:01:45]⚠️ 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := false，与首页「暂停防护」按钮语义一致）
- [12-23 16:01:46]ℹ️ ⏸ 防护已暂停（暂停期间不匹配不点击）
- [12-23 16:01:46]ℹ️ 🧩 内嵌订阅已启用：id667的GKD订阅🚀（id=667 · 1014 款应用）
- [12-23 16:01:46]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-23 16:01:47]ℹ️ 📦 厂商预装应用补充规则已合入本地订阅（批次 v13）：新增 14 款：com.hihonor.cloudmusic、com.hihonor.youku.video、com.hihonor.health、cn.longniu.pages、com.chuange.youjia、com.yxl.medicinemanager、com.zhaopin.social、com.douban.frodo、c
- [12-23 16:01:47]ℹ️ 🛡️ 豆瓣开屏误触治理（#2237）：上游订阅坐标点击组已默认停用，官方安全规则（文本/控件面，无坐标）已合入本地订阅——需要坐标兜底可在订阅页按应用重开
- [12-23 16:01:47]ℹ️ 🛡️ 微信朋友圈误触治理（#2302）：上游订阅朋友圈规则组已默认停用（头像启发式坐标 + 任意页返回键 = 误触源），官方精准版已合入本地订阅（默认关：文字/结构点击 + 隐藏广告标记坐标限 3 次 + 返回键只救广告落地页）——需要朋友圈广告跳过的请在订阅页开启官方组
- [12-23 16:01:47]ℹ️ 🛡️ 拼多多 back 误触治理（#2804）：上游订阅弹窗广告规则组已默认停用（返回键动作挂在首页主框架上——点个人中心被弹回首页的误触源），官方安全版已合入本地订阅（只点结构关闭钮，绝不按返回键）——需要弹窗跳过的请在订阅页开启安全版组
- [12-23 16:01:48]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-23 16:01:49]ℹ️ 🔔 发现新版本 v2.1.49（顶部横幅已提示，下载见「版本」页）
- [12-23 16:05:28]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-23 16:05:28]ℹ️ ✅ 全局规则组审计：3 组启用、全局规则 4 条——开屏广告-全局链路健康（普通应用由全局组兜底命中）
- [12-23 16:05:28]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-23 16:05:28]ℹ️ ⏸️ 扫描未执行（matching_disabled）——引擎闸门拦截，广告不会被处理
- [12-23 16:05:31]⚠️ 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := true，与首页「暂停防护」按钮语义一致）
- [12-23 16:05:50]ℹ️ 🧱 规则未参与评估（com.coolapk.market）：已停用组[分段广告-信息流广告/更新提示/权限提示-通知权限 等7组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-信息流广告","更新提示","权限提示-通知权限","局部广告-[大家还下载了]应用推荐","局部广告-信息流广告","功能类-自动保存原图","功能类-消息已读自动[确定]"],"versionFilteredRules…
- [12-23 16:05:54]ℹ️ 🧱 规则未参与评估（com.eg.android.AlipayGphone）：已停用组[全屏广告-关闭花呗升级弹窗/权限提示-定位权限/权限提示-通知权限 等26组] · 当前页面(AlipayLogin)不适用规则 2 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告-关闭花呗升级弹窗","权限提示-定位权限","权限提示-通知权限","更新提示-版本更新弹窗","全屏广告-小组件弹窗","全屏广告-借呗消费信贷协议","功能类-支付后自动点击完成","全屏广告-弹窗广告","全屏广告-…
- [12-23 16:06:15]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.eg.android.AlipayGphone）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 16:06:36]ℹ️ 🧭 应用暂无规则（com.sohu.inputmethod.sogou.xiaomi）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-23 16:06:39]ℹ️ ❓ 规则未命中（com.coolapk.market）：85 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×77 · node_unavailable×8 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.coolapk.market.view.main.MainActivity","windowStartMs":1798013190635,"scans":85,"statuses":{"not_matched":77,"node_unavailable":8},"groups":[…
- [12-23 16:06:40]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.coolapk.market）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 16:08:30]ℹ️ 🧭 应用暂无规则（com.miui.securitycenter）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-23 16:08:30]ℹ️ 🧱 规则未参与评估（com.miui.securitycenter）：已停用组[功能类-USB安装应用,自动点击[继续安装]/功能类-禁止获取定位/功能类-使用返回退出时直接点击[退出] 等10组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-USB安装应用,自动点击[继续安装]","功能类-禁止获取定位","功能类-使用返回退出时直接点击[退出]","功能类-电量已低于20%","功能类-高敏感权限自动确定","功能类-应用信息页-自启动提示","功能类-自动允…
- [12-23 16:08:42]ℹ️ 🧭 应用暂无规则（com.miui.powerkeeper）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-23 16:18:52]ℹ️ 🧱 规则未参与评估（android）：已停用组[功能类-app无响应-关闭/功能类-VIVO-继续使用VPN] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-app无响应-关闭","功能类-VIVO-继续使用VPN"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-23 16:19:05]ℹ️ 🧭 应用暂无规则（com.xiaomi.market）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-23 16:19:06]ℹ️ 🧱 规则未参与评估（com.miui.systemAdSolution）：已停用组[分段广告-为什么不希望看到这条推广] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-为什么不希望看到这条推广"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-23 16:19:07]ℹ️ ⚡ 执行动作（msa · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/root/fresh/253ms {"kind":"action_performed","message":"⚡ 执行动作（msa · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/root/fresh/253ms","actionType":"clickNode","result":true,"durationMs":37,"…
- [12-23 16:19:07]ℹ️ 🧱 规则未参与评估（com.xiaomi.market）：已停用组[全屏广告-弹窗广告/局部广告-卡片广告/功能类-忽略升级 等10组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告-弹窗广告","局部广告-卡片广告","功能类-忽略升级","权限提示-通知权限","局部广告-个性化推荐卡片","功能类-自动点击[查看全部升级]","功能类-移动数据更新弹窗点击继续","功能类-[安装新版本需要关闭应用…
- [12-23 16:20:35]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-23 16:20:47]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-23 17:06:42]ℹ️ 🧱 规则未参与评估（android）：已停用组[功能类-app无响应-关闭/功能类-VIVO-继续使用VPN] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-app无响应-关闭","功能类-VIVO-继续使用VPN"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-23 17:06:42]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-23 17:39:36]ℹ️ 🧱 规则未参与评估（android）：已停用组[功能类-app无响应-关闭/功能类-VIVO-继续使用VPN] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-app无响应-关闭","功能类-VIVO-继续使用VPN"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-23 17:39:37]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-23 17:47:44]ℹ️ 🧭 应用暂无规则（com.xiaomi.market）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-23 17:47:45]ℹ️ 🧱 规则未参与评估（com.miui.systemAdSolution）：已停用组[分段广告-为什么不希望看到这条推广] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-为什么不希望看到这条推广"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-23 17:47:45]ℹ️ ❔ 跳过结果未确认（com.miui.systemAdSolution · 开屏广告-全局 · 规则）：观察窗内无后续评估证据（页面可能已切换但无规则活动）· E1-9tciq {"eventId":"E1-9tciq","appId":"com.miui.systemAdSolution","groupName":"开屏广告-全局","ruleName":"","evidence":"none","successAt":1798013947298,"settleAt":179****2651…
- [12-23 17:47:46]ℹ️ ⚡ 执行动作（msa · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/event/fresh/456ms {"kind":"action_performed","message":"⚡ 执行动作（msa · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/event/fresh/456ms","actionType":"clickNode","result":true,"durationMs":37,…
- [12-23 17:47:46]ℹ️ 🧱 规则未参与评估（com.xiaomi.market）：已停用组[全屏广告-弹窗广告/局部广告-卡片广告/功能类-忽略升级 等10组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告-弹窗广告","局部广告-卡片广告","功能类-忽略升级","权限提示-通知权限","局部广告-个性化推荐卡片","功能类-自动点击[查看全部升级]","功能类-移动数据更新弹窗点击继续","功能类-[安装新版本需要关闭应用…
- [12-23 17:48:09]ℹ️ 🧱 规则未参与评估（com.coolapk.market）：已停用组[分段广告-信息流广告/更新提示/权限提示-通知权限 等7组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-信息流广告","更新提示","权限提示-通知权限","局部广告-[大家还下载了]应用推荐","局部广告-信息流广告","功能类-自动保存原图","功能类-消息已读自动[确定]"],"versionFilteredRules…
- [12-23 17:48:09]ℹ️ ❓ 规则未命中（com.coolapk.market）：12 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×12 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.coolapk.market.view.search.SuperSearchActivity","windowStartMs":1798013199023,"scans":12,"statuses":{"not_matched":12},"groups":["订阅667·开屏广告"…
- [12-23 17:48:09]ℹ️ ❔ 跳过结果未确认（com.miui.systemAdSolution · 开屏广告-全局 · 规则）：观察窗内无后续评估证据（页面可能已切换但无规则活动）· E2-2zr2r {"eventId":"E2-2zr2r","appId":"com.miui.systemAdSolution","groupName":"开屏广告-全局","ruleName":"","evidence":"none","successAt":1798019266003,"settleAt":179****2898…
- [12-23 17:48:18]ℹ️ ❓ 规则未命中（com.coolapk.market）：60 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×56 · node_unavailable×4 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.coolapk.market.view.main.MainActivity","windowStartMs":1798019289898,"scans":60,"statuses":{"not_matched":56,"node_unavailable":4},"groups":[…
- [12-23 17:48:20]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.coolapk.market）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 17:49:56]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.coolapk.market）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 17:50:33]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-23 18:27:44]ℹ️ 🧱 规则未参与评估（android）：已停用组[功能类-app无响应-关闭/功能类-VIVO-继续使用VPN] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-app无响应-关闭","功能类-VIVO-继续使用VPN"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-23 18:27:44]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-23 18:28:03]ℹ️ ❓ 规则未命中（com.huluxia.gametools）：125 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×107 · node_unavailable×16 · query_child_unavailable×2 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.huluxia.gametools.ui.ToolSplashActivity","windowStartMs":1798021675817,"scans":125,"statuses":{"not_matched":107,"node_unavailable":16,"query…
- [12-23 18:28:05]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.huluxia.gametools）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 22:24:23]ℹ️ 🧱 规则未参与评估（android）：已停用组[功能类-app无响应-关闭/功能类-VIVO-继续使用VPN] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-app无响应-关闭","功能类-VIVO-继续使用VPN"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-23 22:24:23]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-23 22:24:27]ℹ️ 🧱 规则未参与评估（com.eg.android.AlipayGphone）：已停用组[全屏广告-关闭花呗升级弹窗/权限提示-定位权限/权限提示-通知权限 等26组] · 当前页面(AlipayLogin)不适用规则 2 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告-关闭花呗升级弹窗","权限提示-定位权限","权限提示-通知权限","更新提示-版本更新弹窗","全屏广告-小组件弹窗","全屏广告-借呗消费信贷协议","功能类-支付后自动点击完成","全屏广告-弹窗广告","全屏广告-…
- [12-23 22:24:27]ℹ️ ❓ 规则未命中（com.eg.android.AlipayGphone）：11 轮评估未命中 · 组[本地·开屏广告] · not_matched×9 · node_unavailable×2 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.eg.android.AlipayGphone.AlipayLogin","windowStartMs":1798013154857,"scans":11,"statuses":{"not_matched":9,"node_unavailable":2},"groups":["本地…
- [12-23 22:24:35]ℹ️ ❓ 规则未命中（com.eg.android.AlipayGphone）：11 轮评估未命中 · 组[本地·开屏广告] · not_matched×3 · node_unavailable×8 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.eg.android.AlipayGphone.AlipayLogin","windowStartMs":1798035867621,"scans":11,"statuses":{"not_matched":3,"node_unavailable":8},"groups":["本地…
- [12-23 22:24:37]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.eg.android.AlipayGphone）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 22:32:28]ℹ️ ❓ 规则未命中（com.eg.android.AlipayGphone）：4 轮评估未命中 · 组[本地·开屏广告] · not_matched×4 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.eg.android.AlipayGphone.AlipayLogin","windowStartMs":1798035875716,"scans":4,"statuses":{"not_matched":4},"groups":["本地·开屏广告"],"sampleRule":"…
- [12-23 22:32:44]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.eg.android.AlipayGphone）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 22:33:44]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.eg.android.AlipayGphone）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 22:34:44]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.eg.android.AlipayGphone）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 22:35:07]ℹ️ 🧱 规则未参与评估（com.eg.android.AlipayGphone）：已停用组[全屏广告-关闭花呗升级弹窗/权限提示-定位权限/权限提示-通知权限 等26组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告-关闭花呗升级弹窗","权限提示-定位权限","权限提示-通知权限","更新提示-版本更新弹窗","全屏广告-小组件弹窗","全屏广告-借呗消费信贷协议","功能类-支付后自动点击完成","全屏广告-弹窗广告","全屏广告-…
- [12-23 22:35:16]ℹ️ ❓ 规则未命中（com.eg.android.AlipayGphone）：84 轮评估未命中 · 组[订阅667·开屏广告-小程序开屏广告 / 本地·开屏广告] · not_matched×55 · MatchTimeout×28 · node_unavailable×1 · 样本[①点击[跳过]] ——上传日志可帮我们补规则 {"activityId":"com.alipay.mobile.nebulax.xriver.activity.XRiverActivity$App01","windowStartMs":1798036507803,"scans":84,"statuses":{"not_matched":55,"MatchTimeo…
- [12-23 22:35:43]ℹ️ ❓ 规则未命中（com.eg.android.AlipayGphone）：15 轮评估未命中 · 组[订阅667·开屏广告-小程序开屏广告 / 本地·开屏广告] · not_matched×10 · MatchTimeout×5 · 样本[①点击[跳过]] ——上传日志可帮我们补规则 {"activityId":"com.alipay.mobile.nebulax.xriver.activity.XRiverActivity$App01","windowStartMs":1798036516143,"scans":15,"statuses":{"not_matched":10,"MatchTimeo…
- [12-23 22:35:51]ℹ️ ❓ 规则未命中（com.eg.android.AlipayGphone）：39 轮评估未命中 · 组[本地·开屏广告] · not_matched×39 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.alipay.mobile.nebulax.xriver.activity.XRiverActivity","windowStartMs":1798036543001,"scans":39,"statuses":{"not_matched":39},"groups":["本地·开屏…
- [12-23 22:35:53]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.eg.android.AlipayGphone）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 22:36:53]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.eg.android.AlipayGphone）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 22:37:34]ℹ️ ❓ 规则未命中（com.eg.android.AlipayGphone）：10 轮评估未命中 · 组[本地·开屏广告] · not_matched×10 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.alipay.mobile.nebulax.xriver.activity.XRiverActivity","windowStartMs":1798036551371,"scans":10,"statuses":{"not_matched":10},"groups":["本地·开屏…
- [12-23 22:37:34]ℹ️ ❓ 规则未命中（com.coolapk.market）：168 轮评估未命中（节流汇总：3 窗口同款 · 自 1798019298056） · 组[订阅667·开屏广告] · not_matched×164 · node_unavailable×4 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.coolapk.market.view.main.MainActivity","windowStartMs":1798019298056,"scans":168,"statuses":{"not_matched":164,"node_unavailable":4},"groups"…
- [12-23 22:37:34]ℹ️ ❓ 规则未命中（com.huluxia.gametools）：40 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×37 · query_child_unavailable×2 · MatchTimeout×1 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.huluxia.ui.game.ResourceGameLabelActivity","windowStartMs":1798021683880,"scans":40,"statuses":{"not_matched":37,"query_child_unavailable":2,…

## 4. 异常与失败
- [12-23 16:01:45] 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := false，与首页「暂停防护」按钮语义一致）
- [12-23 16:05:31] 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := true，与首页「暂停防护」按钮语义一致）
- 上次崩溃堆栈: 无

## 5. 统计摘要
- 详细窗口(120 条内): 执行动作 2 · 动作失败 0 · 匹配未命中汇总 13 · 记录共 70 条
- 失败原因链: 规则未参与评估 23 · 点击后广告疑似仍在 0 · 引擎闸门拦截 13
- 跳过结果链: 已确认广告消失 0 · 结果未确认 2（eventId 关联动作行）
- 匹配性能窗口(最近样本): 事件→动作 253/253(n=2) · 事件→首扫 33/801(n=64) · 动作API耗时 37/37(n=2)（p50/p95, ms）
- 检出通道窗口: 命中 n=2〔root 1 · event 1〕｜地板补偿派发 245 次
- 应用触发榜: msa(com.miui.systemAdSolution) 2 次（动作执行口径，非确认跳过）

## 6. 日志说明
- 采集范围: 详细引擎日志表(上限 1200 条,本次取最近 120 条) + 触发记录表(上限 500 条,本次取 30 条) + 崩溃存档(≤20 份,非删除式读取)
- 统计口径: 「进程本次启动」计数为本次进程生命周期累计;「窗口」指本次上传所取日志条数范围;能耗口径与 7.15.14 一致(系数估算,非实测)
- 失败诊断链: 规则未参与评估(停用/不兼容/版本门槛/页面不适用) · 规则未命中(含首个未命中样本) · 动作失败(细分节点不可见/拒绝点击/手势缺失) · 点击后广告疑似仍在(代理信号) · 引擎闸门拦截
- 跳过结果状态机(v8.1.1): 动作成功后 8s 观察窗内——同规则不再命中或页面切换 → splash_dismissed；无后续证据 → result_unknown；同规则再次命中 → action_no_effect 链。同一 eventId 贯穿动作行与结果行
- 性能口径: p50/p95 为最近 64 个样本的分布，事件→动作为「事件到达→动作完成」粗口径（含排队），扫描→命中为单轮扫描内首个命中耗时
- 口径说明(v8.1.8): 「执行动作/触发/累计触发」= 动作执行成功，不等于广告确认消失；只有「已确认广告消失」才是确认口径（动作行与结果行经 eventId 关联）
- 脱敏说明: 手机号/身份证/邮箱/IPv4 在提交前后双层脱敏;屏幕内容不会上传;订阅与规则数据仅含包名/类名/选择器文本
