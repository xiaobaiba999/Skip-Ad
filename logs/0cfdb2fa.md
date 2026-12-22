<!-- skip-ad-record:{"schema":2,"type":"engine-log","device":"0cfdb2fa","model":"realme RMX3370","android":"13","sdk":33,"ver":"2.1.48","code":98000,"ch":"72小时自动","at":"2026-12-22T08:22:15Z"} -->

## 0. 批次历史（本设备上传事务日志，最近 1 次）
| 时间 | 版本 | 动作 | 确认消失 | 未命中 | 失败 |
|---|---|---|---|---|---|
| 2026-12-22 16:22 | v2.1.48 | 2 | 2 | 23 | 0 |

## 1. 基本环境
- 应用: 开屏卫士 v2.1.48 (98000) · 通道 gkd
- 设备: realme RMX3370 (RE5473), Android 13 (SDK 33)
- 上传设备号: 0cfdb2fa（安装内稳定随机标识，用于日志归并关联，非硬件标识）
- 引擎状态: 无障碍服务运行中
- 上传时前台应用: 
- 进程本次启动: 无障碍事件 3261 · 规则扫描 574 · 拦截总数(累计) 2
- 上传通道: 72小时自动
- 能耗估算: 1130 µWh（事件 3261×0.22 + 扫描 574×0.72，系数估算非实测）

## 2. 最新触发记录（最多 30 条）
- [12-22 16:03:23] ⚡ 执行动作（百度网盘 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/root/fresh/24ms {"kind":"action_performed","message":"⚡ 执行动作（百度网盘 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/root/fresh/24ms","actionType":"clickNode","result":true,"durationMs":32,"… · 🔁点击后广告疑似仍在
- [12-22 15:55:05] ⚡ 执行动作（百度网盘 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/event/fresh/59ms {"kind":"action_performed","message":"⚡ 执行动作（百度网盘 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/event/fresh/59ms","actionType":"clickNode","result":true,"durationMs":7,"… · 🔁点击后广告疑似仍在

## 3. 详细执行记录（引擎日志最近 120 条，时间正序；表内保留最近 1200 条）
- [12-22 15:52:15]⚠️ 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := false，与首页「暂停防护」按钮语义一致）
- [12-22 15:52:16]ℹ️ 🧩 内嵌订阅已启用：id667的GKD订阅🚀（id=667 · 1014 款应用）
- [12-22 15:52:16]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-22 15:52:16]ℹ️ 📦 厂商预装应用补充规则已合入本地订阅（批次 v13）：新增 14 款：com.hihonor.cloudmusic、com.hihonor.youku.video、com.hihonor.health、cn.longniu.pages、com.chuange.youjia、com.yxl.medicinemanager、com.zhaopin.social、com.douban.frodo、c
- [12-22 15:52:16]ℹ️ 🛡️ 豆瓣开屏误触治理（#2237）：上游订阅坐标点击组已默认停用，官方安全规则（文本/控件面，无坐标）已合入本地订阅——需要坐标兜底可在订阅页按应用重开
- [12-22 15:52:16]ℹ️ 🛡️ 微信朋友圈误触治理（#2302）：上游订阅朋友圈规则组已默认停用（头像启发式坐标 + 任意页返回键 = 误触源），官方精准版已合入本地订阅（默认关：文字/结构点击 + 隐藏广告标记坐标限 3 次 + 返回键只救广告落地页）——需要朋友圈广告跳过的请在订阅页开启官方组
- [12-22 15:52:16]ℹ️ 🛡️ 拼多多 back 误触治理（#2804）：上游订阅弹窗广告规则组已默认停用（返回键动作挂在首页主框架上——点个人中心被弹回首页的误触源），官方安全版已合入本地订阅（只点结构关闭钮，绝不按返回键）——需要弹窗跳过的请在订阅页开启安全版组
- [12-22 15:52:17]ℹ️ ⏸ 防护已暂停（暂停期间不匹配不点击）
- [12-22 15:52:20]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-22 15:52:38]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-22 15:52:38]ℹ️ ✅ 全局规则组审计：3 组启用、全局规则 4 条——开屏广告-全局链路健康（普通应用由全局组兜底命中）
- [12-22 15:52:38]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-22 15:52:38]ℹ️ ⏸️ 扫描未执行（matching_disabled）——引擎闸门拦截，广告不会被处理
- [12-22 15:52:40]⚠️ 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := true，与首页「暂停防护」按钮语义一致）
- [12-22 15:53:31]ℹ️ 🧱 规则未参与评估（com.dragon.read）：已停用组[更新提示/局部广告-首页右侧悬浮广告/全屏广告 等15组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["更新提示","局部广告-首页右侧悬浮广告","全屏广告","全屏广告-阅读页面关注作者弹窗","分段广告-阅读页面广告","评价提示-请求好评弹窗","权限提示-通知权限","功能类-误入直播后自动[退出]","功能类-看广告自动领…
- [12-22 15:53:33]⚠️ ⚠️ 无障碍服务已断开（系统回收/手动关闭）
- [12-22 15:53:34]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-22 15:53:35]⚠️ ⚠️ 无障碍服务已断开（系统回收/手动关闭）
- [12-22 15:53:35]⚠️ 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := false，与首页「暂停防护」按钮语义一致）
- [12-22 15:53:36]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-22 15:53:36]⚠️ ⚠️ 无障碍服务已断开（系统回收/手动关闭）
- [12-22 15:54:13]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-22 15:54:14]ℹ️ ⏸️ 扫描未执行（matching_disabled）——引擎闸门拦截，广告不会被处理
- [12-22 15:54:17]⚠️ 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := true，与首页「暂停防护」按钮语义一致）
- [12-22 15:54:38]ℹ️ 🧱 规则未参与评估（com.taobao.taobao）：已停用组[全屏广告-弹窗广告/局部广告-横幅广告/局部广告-悬浮广告 等17组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告-弹窗广告","局部广告-横幅广告","局部广告-悬浮广告","权限提示-通知权限","功能类-各级页面添加到首页弹窗","更新提示","功能类-关闭小额免密支付","功能类-将小组件添加到手机桌面","权限提示-悬浮窗权限…
- [12-22 15:55:04]ℹ️ 🧱 规则未参与评估（com.baidu.netdisk）：已停用组[全屏广告-弹窗广告/局部广告-卡片广告/更新提示 等7组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告-弹窗广告","局部广告-卡片广告","更新提示","权限提示-通知权限","评价提示","局部广告-悬浮广告","分段广告-暂不开启自动备份"],"versionFilteredRules":0,"activityFilt…
- [12-22 15:55:05]ℹ️ ⚡ 执行动作（百度网盘 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/event/fresh/59ms {"kind":"action_performed","message":"⚡ 执行动作（百度网盘 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/event/fresh/59ms","actionType":"clickNode","result":true,"durationMs":7,"…
- [12-22 15:55:05]⚠️ 🔁 点击后广告疑似仍在（com.baidu.netdisk · 开屏广告-全局 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E1-7gkb1 ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-22 15:55:14]ℹ️ ✅ 跳过结果确认（com.baidu.netdisk · 开屏广告-全局 · 规则）：目标消失+页面切换 · 8665ms 内取得证据 · E1-7gkb1 {"eventId":"E1-7gkb1","appId":"com.baidu.netdisk","activityId":"com.baidu.netdisk.advertise.ui.SplashAdActivity","groupName":"开屏广告-全局","ruleName":"","evidence":…
- [12-22 15:55:14]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.baidu.netdisk）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 15:55:18]ℹ️ ❓ 规则未命中（com.lexun.clientlexun）：30 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×28 · query_child_unavailable×2 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.lexun.clientlexun.ui.ClientMainActivity","windowStartMs":1797926101455,"scans":30,"statuses":{"not_matched":28,"query_child_unavailable":2},"…
- [12-22 15:55:26]ℹ️ ❓ 规则未命中（com.lexun.clientlexun）：94 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×88 · query_child_unavailable×6 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.lexun.clientlexun.ui.ClientMainActivity","windowStartMs":1797926118519,"scans":94,"statuses":{"not_matched":88,"query_child_unavailable":6},"…
- [12-22 15:55:29]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.lexun.clientlexun）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 15:56:29]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.lexun.clientlexun）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 15:56:38]ℹ️ ❓ 规则未命中（com.lexun.clientlexun）：40 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×31 · MatchTimeout×9 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.lexun.clientlexun.ui.ClientMainActivity","windowStartMs":1797926126918,"scans":40,"statuses":{"not_matched":31,"MatchTimeout":9},"groups":["订…
- [12-22 15:56:51]ℹ️ ❓ 规则未命中（com.baidu.netdisk）：154 轮评估未命中 · 组[订阅667·开屏广告-全局] · not_matched×152 · query_child_unavailable×2 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.baidu.netdisk.module.sharelink.ChainVerifyActivity","windowStartMs":1797926203730,"scans":154,"statuses":{"not_matched":152,"query_child_unav…
- [12-22 15:56:53]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.baidu.netdisk）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 15:56:56]ℹ️ 🧭 应用暂无规则（com.quark.browser）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-22 15:56:56]ℹ️ 🧱 规则未参与评估（com.quark.browser）：已停用组[其他-设置默认浏览器提示/更新提示/全屏广告-弹窗广告 等4组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["其他-设置默认浏览器提示","更新提示","全屏广告-弹窗广告","局部广告"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-22 15:56:59]ℹ️ 🧭 应用暂无规则（com.oplus.appdetail）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-22 15:56:59]ℹ️ 🧱 规则未参与评估（com.oplus.appdetail）：已停用组[功能类-自动安装应用/功能类-安装中高风险应用] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动安装应用","功能类-安装中高风险应用"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-22 16:01:44]ℹ️ ❓ 规则未命中（com.lexun.clientlexun）：120 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · node_unavailable×5 · not_matched×115 ——上传日志可帮我们补规则 {"activityId":"com.lexun.clientlexun.ui.ClientMainActivity","windowStartMs":1797926495986,"scans":120,"statuses":{"node_unavailable":5,"not_matched":115},"group…
- [12-22 16:01:46]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.lexun.clientlexun）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 16:02:46]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.lexun.clientlexun）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 16:03:22]ℹ️ ❓ 规则未命中（com.baidu.netdisk）：27 轮评估未命中 · 组[订阅667·开屏广告-全局] · not_matched×24 · MatchTimeout×3 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.baidu.netdisk.ui.preview.OpenFileDialog","windowStartMs":1797926211827,"scans":27,"statuses":{"not_matched":24,"MatchTimeout":3},"groups":["订…
- [12-22 16:03:23]ℹ️ ⚡ 执行动作（百度网盘 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/root/fresh/24ms {"kind":"action_performed","message":"⚡ 执行动作（百度网盘 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/root/fresh/24ms","actionType":"clickNode","result":true,"durationMs":32,"…
- [12-22 16:03:23]⚠️ 🔁 点击后广告疑似仍在（com.baidu.netdisk · 开屏广告-全局 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E2-7r8k7 ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-22 16:03:31]ℹ️ ✅ 跳过结果确认（com.baidu.netdisk · 开屏广告-全局 · 规则）：目标消失+页面切换 · 8075ms 内取得证据 · E2-7r8k7 {"eventId":"E2-7r8k7","appId":"com.baidu.netdisk","activityId":"com.baidu.netdisk.advertise.ui.SplashAdActivity","groupName":"开屏广告-全局","ruleName":"","evidence":…
- [12-22 16:03:33]ℹ️ ❓ 规则未命中（com.lexun.clientlexun）：33 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×12 · query_child_unavailable×6 · node_unavailable×6 · MatchTimeout×9 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.lexun.clientlexun.ui.ClientMainActivity","windowStartMs":1797926504284,"scans":33,"statuses":{"not_matched":12,"query_child_unavailable":6,"n…
- [12-22 16:03:45]ℹ️ ❓ 规则未命中（com.baidu.netdisk）：150 轮评估未命中 · 组[订阅667·开屏广告-全局] · not_matched×148 · query_child_unavailable×2 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.baidu.netdisk.module.sharelink.ChainVerifyActivity","windowStartMs":1797926616841,"scans":150,"statuses":{"not_matched":148,"query_child_unav…
- [12-22 16:03:46]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.baidu.netdisk）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 16:04:20]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-22 16:04:36]ℹ️ 🧭 应用暂无规则（com.android.permissioncontroller）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-22 16:04:36]ℹ️ 🧱 规则未参与评估（com.android.permissioncontroller）：已停用组[权限提示-定位权限/权限提示-vivo-指定媒体内容] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["权限提示-定位权限","权限提示-vivo-指定媒体内容"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-22 16:04:43]ℹ️ ❓ 规则未命中（com.wmdz.qwyc）：159 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×159 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.github.tvbox.osc.ui.activity.HomeActivity","windowStartMs":1797926675210,"scans":159,"statuses":{"not_matched":159},"groups":["订阅667·开屏广告-全局"…
- [12-22 16:04:51]ℹ️ ❓ 规则未命中（com.wmdz.qwyc）：166 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×166 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.github.tvbox.osc.ui.activity.HomeActivity","windowStartMs":1797926683322,"scans":166,"statuses":{"not_matched":166},"groups":["订阅667·开屏广告-全局"…
- [12-22 16:04:56]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.wmdz.qwyc）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 16:05:34]ℹ️ ❓ 规则未命中（com.wmdz.qwyc）：60 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · node_unavailable×15 · not_matched×40 · MatchTimeout×5 ——上传日志可帮我们补规则 {"activityId":"com.github.tvbox.osc.ui.activity.SearchActivity","windowStartMs":1797926691482,"scans":60,"statuses":{"node_unavailable":15,"not_matched":40,"Mat…
- [12-22 16:05:42]ℹ️ ❓ 规则未命中（com.wmdz.qwyc）：196 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×186 · node_unavailable×10 · 样本[规则0] ——上传日志可帮我们补规则 {"windowStartMs":1797926734259,"scans":196,"statuses":{"not_matched":186,"node_unavailable":10},"groups":["订阅667·开屏广告-全局","订阅667·更新提示-全局","订阅667·青少年模式-全局"],"sam…
- [12-22 16:05:58]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-22 16:06:11]ℹ️ 🧱 规则未参与评估（com.ss.android.ugc.aweme.lite）：已停用组[更新提示/功能类-功能体验邀请弹窗/局部广告-打招呼表情 等13组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["更新提示","功能类-功能体验邀请弹窗","局部广告-打招呼表情","全屏广告-朋友推荐弹窗","权限提示-通知权限","功能类-选择图片时自动勾选原图","全屏广告","全屏广告-添加桌面小组件","功能类-刷到推广视频时[上滑]…
- [12-22 16:06:40]ℹ️ ⚙️ 后台隐藏 → 开
- [12-22 16:07:11]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme.lite）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 16:07:12]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme.lite）：60 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·青少年模式-全局] · not_matched×48 · node_unavailable×12 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.main.MainActivity","windowStartMs":1797926771369,"scans":60,"statuses":{"not_matched":48,"node_unavailable":12},"groups"…
- [12-22 16:08:12]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme.lite）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 16:09:12]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme.lite）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 16:10:12]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme.lite）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 16:10:39]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme.lite）：8 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·青少年模式-全局] · query_child_unavailable×1 · MatchTimeout×7 ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.main.MainActivity","windowStartMs":1797926832076,"scans":8,"statuses":{"query_child_unavailable":1,"MatchTimeout":7},"gr…
- [12-22 16:11:13]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme.lite）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 16:12:13]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme.lite）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 16:13:13]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme.lite）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 16:14:13]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme.lite）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 16:15:13]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme.lite）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 16:16:14]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme.lite）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 16:17:14]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme.lite）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 16:18:14]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme.lite）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 16:19:14]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme.lite）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 16:20:15]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme.lite）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 16:21:15]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme.lite）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 16:21:37]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-22 16:21:48]ℹ️ ❓ 规则未命中（com.box.art）：160 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×160 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ibox.art.MainActivity","windowStartMs":1797927700761,"scans":160,"statuses":{"not_matched":160},"groups":["订阅667·开屏广告-全局","订阅667·更新提示-全局","订阅…
- [12-22 16:21:50]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.box.art）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 16:22:10]ℹ️ 🧱 规则未参与评估（com.ss.android.ugc.aweme.lite）：已停用组[更新提示/功能类-功能体验邀请弹窗/局部广告-打招呼表情 等13组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["更新提示","功能类-功能体验邀请弹窗","局部广告-打招呼表情","全屏广告-朋友推荐弹窗","权限提示-通知权限","功能类-选择图片时自动勾选原图","全屏广告","全屏广告-添加桌面小组件","功能类-刷到推广视频时[上滑]…
- [12-22 16:22:12]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme.lite）：8 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·青少年模式-全局] · not_matched×2 · MatchTimeout×6 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.main.MainActivity","windowStartMs":1797927039659,"scans":8,"statuses":{"not_matched":2,"MatchTimeout":6},"groups":["订阅66…
- [12-22 16:22:15]ℹ️ ❓ 规则未命中（com.dragon.read）：20 轮评估未命中 · 组[订阅667·开屏广告 / 订阅667·青少年模式-全局] · not_matched×20 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.pages.main.MainFragmentActivity","windowStartMs":1797926011222,"scans":20,"statuses":{"not_matched":20},"groups":["订阅667·开屏广告","订…
- [12-22 16:22:15]ℹ️ ❓ 规则未命中（com.taobao.taobao）：45 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×45 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.taobao.tao.welcome.Welcome","windowStartMs":1797926078172,"scans":45,"statuses":{"not_matched":45},"groups":["订阅667·开屏广告"],"sampleRule":"规则0"…
- [12-22 16:22:15]ℹ️ ❓ 规则未命中（com.lexun.clientlexun）：18 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×18 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.lexun.clientlexun.ui.ClientMainActivity","windowStartMs":1797926613407,"scans":18,"statuses":{"not_matched":18},"groups":["订阅667·开屏广告-全局","订阅…
- [12-22 16:22:15]ℹ️ ❓ 规则未命中（com.baidu.netdisk）：18 轮评估未命中 · 组[订阅667·开屏广告-全局] · not_matched×15 · MatchTimeout×3 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.baidu.netdisk.ui.preview.apprecommend.ui.AppRecommendDialog","windowStartMs":1797926625065,"scans":18,"statuses":{"not_matched":15,"MatchTime…
- [12-22 16:22:15]ℹ️ ❓ 规则未命中（com.wmdz.qwyc）：35 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×30 · MatchTimeout×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.github.tvbox.osc.ui.activity.HomeActivity","windowStartMs":1797926742897,"scans":35,"statuses":{"not_matched":30,"MatchTimeout":5},"groups":[…
- [12-22 16:22:15]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme.lite）：60 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·青少年模式-全局] · not_matched×60 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.main.MainActivity","windowStartMs":1797927732894,"scans":60,"statuses":{"not_matched":60},"groups":["订阅667·开屏广告-全局","订阅6…
- [12-22 16:22:15]ℹ️ ❓ 规则未命中（com.box.art）：30 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×25 · MatchTimeout×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ibox.art.MainActivity","windowStartMs":1797927708825,"scans":30,"statuses":{"not_matched":25,"MatchTimeout":5},"groups":["订阅667·开屏广告-全局","订阅6…

## 4. 异常与失败
- [12-22 15:52:15] 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := false，与首页「暂停防护」按钮语义一致）
- [12-22 15:52:40] 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := true，与首页「暂停防护」按钮语义一致）
- [12-22 15:53:33] ⚠️ 无障碍服务已断开（系统回收/手动关闭）
- [12-22 15:53:35] ⚠️ 无障碍服务已断开（系统回收/手动关闭）
- [12-22 15:53:35] 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := false，与首页「暂停防护」按钮语义一致）
- [12-22 15:53:36] ⚠️ 无障碍服务已断开（系统回收/手动关闭）
- [12-22 15:54:17] 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := true，与首页「暂停防护」按钮语义一致）
- [12-22 15:55:05] 🔁 点击后广告疑似仍在（com.baidu.netdisk · 开屏广告-全局 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E1-7gkb1 ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-22 16:03:23] 🔁 点击后广告疑似仍在（com.baidu.netdisk · 开屏广告-全局 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E2-7r8k7 ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- 上次崩溃堆栈: 无

## 5. 统计摘要
- 详细窗口(120 条内): 执行动作 2 · 动作失败 0 · 匹配未命中汇总 23 · 记录共 91 条
- 失败原因链: 规则未参与评估 13 · 点击后广告疑似仍在 2 · 引擎闸门拦截 26
- 跳过结果链: 已确认广告消失 2 · 结果未确认 0（eventId 关联动作行）
- 匹配性能窗口(最近样本): 事件→动作 24/24(n=2) · 事件→首扫 49/801(n=64) · 动作API耗时 7/7(n=2)（p50/p95, ms）
- 检出通道窗口: 命中 n=2〔event 1 · root 1〕｜地板补偿派发 1345 次
- 应用触发榜: 百度网盘(com.baidu.netdisk) 2 次（动作执行口径，非确认跳过）

## 6. 日志说明
- 采集范围: 详细引擎日志表(上限 1200 条,本次取最近 120 条) + 触发记录表(上限 500 条,本次取 30 条) + 崩溃存档(≤20 份,非删除式读取)
- 统计口径: 「进程本次启动」计数为本次进程生命周期累计;「窗口」指本次上传所取日志条数范围;能耗口径与 7.15.14 一致(系数估算,非实测)
- 失败诊断链: 规则未参与评估(停用/不兼容/版本门槛/页面不适用) · 规则未命中(含首个未命中样本) · 动作失败(细分节点不可见/拒绝点击/手势缺失) · 点击后广告疑似仍在(代理信号) · 引擎闸门拦截
- 跳过结果状态机(v8.1.1): 动作成功后 8s 观察窗内——同规则不再命中或页面切换 → splash_dismissed；无后续证据 → result_unknown；同规则再次命中 → action_no_effect 链。同一 eventId 贯穿动作行与结果行
- 性能口径: p50/p95 为最近 64 个样本的分布，事件→动作为「事件到达→动作完成」粗口径（含排队），扫描→命中为单轮扫描内首个命中耗时
- 口径说明(v8.1.8): 「执行动作/触发/累计触发」= 动作执行成功，不等于广告确认消失；只有「已确认广告消失」才是确认口径（动作行与结果行经 eventId 关联）
- 脱敏说明: 手机号/身份证/邮箱/IPv4 在提交前后双层脱敏;屏幕内容不会上传;订阅与规则数据仅含包名/类名/选择器文本
