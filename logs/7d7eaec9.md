<!-- skip-ad-record:{"schema":2,"type":"engine-log","device":"7d7eaec9","model":"Redmi 23117RK66C","android":"16","sdk":36,"ver":"2.1.49","code":98100,"ch":"72小时自动","at":"2026-12-26T08:02:56Z"} -->

## 0. 批次历史（本设备上传事务日志，最近 1 次）
| 时间 | 版本 | 动作 | 确认消失 | 未命中 | 失败 |
|---|---|---|---|---|---|
| 2026-12-26 16:02 | v2.1.49 | 3 | 1 | 20 | 0 |

## 1. 基本环境
- 应用: 开屏卫士 v2.1.49 (98100) · 通道 gkd
- 设备: Redmi 23117RK66C (manet), Android 16 (SDK 36)
- 上传设备号: 7d7eaec9（安装内稳定随机标识，用于日志归并关联，非硬件标识）
- 引擎状态: 无障碍服务运行中
- 上传时前台应用: 
- 进程本次启动: 无障碍事件 1712 · 规则扫描 527 · 拦截总数(累计) 3
- 上传通道: 72小时自动
- 能耗估算: 755 µWh（事件 1712×0.22 + 扫描 527×0.72，系数估算非实测）

## 2. 最新触发记录（最多 30 条）
- [12-26 15:54:53] ⚡ 执行动作（闲鱼 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/root/fresh/344ms {"kind":"action_performed","message":"⚡ 执行动作（闲鱼 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/root/fresh/344ms","actionType":"clickNode","result":true,"durationMs":12,"d… · ❔结果未确认
- [12-26 15:25:14] ⚡ 执行动作（拍机堂 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/event/fresh/296ms {"kind":"action_performed","message":"⚡ 执行动作（拍机堂 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/event/fresh/296ms","actionType":"clickNode","result":true,"durationMs":26,… · ✅已确认广告消失
- [12-26 15:24:37] ⚡ 执行动作（高德地图 · 开屏广告 · 规则）：clickCenter · 成功 · 检出:/event/fresh/89ms {"kind":"action_performed","message":"⚡ 执行动作（高德地图 · 开屏广告 · 规则）：clickCenter · 成功 · 检出:/event/fresh/89ms","actionType":"clickCenter","result":true,"durationMs":17… · 🔁点击后广告疑似仍在

## 3. 详细执行记录（引擎日志最近 120 条，时间正序；表内保留最近 1200 条）
- [12-26 15:11:20]⚠️ 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := false，与首页「暂停防护」按钮语义一致）
- [12-26 15:11:21]ℹ️ 🧩 内嵌订阅已启用：id667的GKD订阅🚀（id=667 · 1014 款应用）
- [12-26 15:11:21]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-26 15:11:21]ℹ️ 📦 厂商预装应用补充规则已合入本地订阅（批次 v13）：新增 14 款：com.hihonor.cloudmusic、com.hihonor.youku.video、com.hihonor.health、cn.longniu.pages、com.chuange.youjia、com.yxl.medicinemanager、com.zhaopin.social、com.douban.frodo、c
- [12-26 15:11:21]ℹ️ 🛡️ 豆瓣开屏误触治理（#2237）：上游订阅坐标点击组已默认停用，官方安全规则（文本/控件面，无坐标）已合入本地订阅——需要坐标兜底可在订阅页按应用重开
- [12-26 15:11:21]ℹ️ 🛡️ 微信朋友圈误触治理（#2302）：上游订阅朋友圈规则组已默认停用（头像启发式坐标 + 任意页返回键 = 误触源），官方精准版已合入本地订阅（默认关：文字/结构点击 + 隐藏广告标记坐标限 3 次 + 返回键只救广告落地页）——需要朋友圈广告跳过的请在订阅页开启官方组
- [12-26 15:11:21]ℹ️ 🛡️ 拼多多 back 误触治理（#2804）：上游订阅弹窗广告规则组已默认停用（返回键动作挂在首页主框架上——点个人中心被弹回首页的误触源），官方安全版已合入本地订阅（只点结构关闭钮，绝不按返回键）——需要弹窗跳过的请在订阅页开启安全版组
- [12-26 15:11:22]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-26 15:11:38]ℹ️ 🔔 发现新版本 v2.1.76（顶部横幅已提示，下载见「版本」页）
- [12-26 15:16:48]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-26 15:16:50]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-26 15:17:46]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-26 15:17:46]ℹ️ ✅ 全局规则组审计：3 组启用、全局规则 4 条——开屏广告-全局链路健康（普通应用由全局组兜底命中）
- [12-26 15:17:47]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-26 15:17:47]ℹ️ ⏸️ 扫描未执行（matching_disabled）——引擎闸门拦截，广告不会被处理
- [12-26 15:17:49]ℹ️ 🧭 应用暂无规则（com.android.quicksearchbox）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-26 15:17:49]ℹ️ 🧭 应用暂无规则（com.miui.personalassistant）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-26 15:17:51]⚠️ 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := true，与首页「暂停防护」按钮语义一致）
- [12-26 15:17:53]ℹ️ 🧭 应用暂无规则（com.miui.securitycenter）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-26 15:17:53]ℹ️ 🧱 规则未参与评估（com.miui.securitycenter）：已停用组[功能类-USB安装应用,自动点击[继续安装]/功能类-禁止获取定位/功能类-使用返回退出时直接点击[退出] 等10组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-USB安装应用,自动点击[继续安装]","功能类-禁止获取定位","功能类-使用返回退出时直接点击[退出]","功能类-电量已低于20%","功能类-高敏感权限自动确定","功能类-应用信息页-自启动提示","功能类-自动允…
- [12-26 15:18:29]⚠️ ⚠️ 无障碍服务已断开（系统回收/手动关闭）
- [12-26 15:18:31]⚠️ 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := false，与首页「暂停防护」按钮语义一致）
- [12-26 15:19:24]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-26 15:19:24]ℹ️ ⏸️ 扫描未执行（matching_disabled）——引擎闸门拦截，广告不会被处理
- [12-26 15:19:26]⚠️ 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := true，与首页「暂停防护」按钮语义一致）
- [12-26 15:19:30]ℹ️ 🧭 应用暂无规则（com.android.permissioncontroller）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-26 15:19:30]ℹ️ 🧱 规则未参与评估（com.android.permissioncontroller）：已停用组[权限提示-定位权限/权限提示-vivo-指定媒体内容] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["权限提示-定位权限","权限提示-vivo-指定媒体内容"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-26 15:19:35]ℹ️ 🧱 规则未参与评估（com.tencent.mm）：已停用组[分段广告-朋友圈广告/功能类-微信设备快捷登录/功能类-自动授权登录 等45组] · 当前页面(UIEntryStub)不适用规则 17 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-朋友圈广告","功能类-微信设备快捷登录","功能类-自动授权登录","功能类-微信读书网页版扫码登录自动授权","功能类-自动领取红包","功能类-自动[关闭]已抢完的红包","功能类-自动[选中]发送原图","功能类-…
- [12-26 15:19:41]ℹ️ ❓ 规则未命中（com.hnsy.hgyz）：99 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×94 · node_unavailable×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.zygote.app.MainActivity","windowStartMs":1798269568265,"scans":99,"statuses":{"not_matched":94,"node_unavailable":5},"groups":["订阅667·开屏广告-全局…
- [12-26 15:19:49]ℹ️ ❓ 规则未命中（com.hnsy.hgyz）：188 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×172 · node_unavailable×16 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.zygote.base.business.enter.after.login.LoginActivity","windowStartMs":1798269581273,"scans":188,"statuses":{"not_matched":172,"node_unavailab…
- [12-26 15:19:51]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.hnsy.hgyz）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-26 15:20:07]ℹ️ ❓ 规则未命中（com.hnsy.hgyz）：40 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · node_unavailable×10 · not_matched×25 · MatchTimeout×5 ——上传日志可帮我们补规则 {"activityId":"org.cocos2dx.javascript.AppActivity","windowStartMs":1798269589310,"scans":40,"statuses":{"node_unavailable":10,"not_matched":25,"MatchTimeout":5…
- [12-26 15:21:02]ℹ️ ❓ 规则未命中（com.hnsy.hgyz）：57 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×49 · node_unavailable×8 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"org.cocos2dx.javascript.AppActivity","windowStartMs":1798269606999,"scans":57,"statuses":{"not_matched":49,"node_unavailable":8},"groups":["订阅667…
- [12-26 15:22:30]ℹ️ ❓ 规则未命中（com.hnsy.hgyz）：20 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×20 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"org.cocos2dx.javascript.AppActivity","windowStartMs":1798269662557,"scans":20,"statuses":{"not_matched":20},"groups":["订阅667·开屏广告-全局","订阅667·更新提示…
- [12-26 15:22:38]ℹ️ ❓ 规则未命中（com.hnsy.hgyz）：225 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×215 · node_unavailable×10 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.qq.e.ads.PortraitADActivity","windowStartMs":1798269750054,"scans":225,"statuses":{"not_matched":215,"node_unavailable":10},"groups":["订阅667·…
- [12-26 15:22:48]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.hnsy.hgyz）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-26 15:24:37]ℹ️ 🧱 规则未参与评估（com.autonavi.minimap）：已停用组[更新提示/功能类-截屏分享/功能类-一键点亮角落 等4组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["更新提示","功能类-截屏分享","功能类-一键点亮角落","权限提示-授权蓝牙"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-26 15:24:37]ℹ️ ⚡ 执行动作（高德地图 · 开屏广告 · 规则）：clickCenter · 成功 · 检出:/event/fresh/89ms {"kind":"action_performed","message":"⚡ 执行动作（高德地图 · 开屏广告 · 规则）：clickCenter · 成功 · 检出:/event/fresh/89ms","actionType":"clickCenter","result":true,"durationMs":17…
- [12-26 15:24:39]⚠️ 🔁 点击后广告疑似仍在（com.autonavi.minimap · 开屏广告 · 规则）：成功点击后 1s 内规则仍持续命中评估 3 轮 · E1-2dbmk ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-26 15:24:45]ℹ️ 🧱 规则未参与评估（com.ss.android.ugc.aweme.lite）：已停用组[更新提示/功能类-功能体验邀请弹窗/权限提示-通知权限 等7组] · 当前页面(MainActivity)不适用规则 3 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["更新提示","功能类-功能体验邀请弹窗","权限提示-通知权限","功能类-选择图片时自动勾选原图","功能类-刷到推广视频时[上滑]","功能类-自动切换到[作品]列表","功能类-自动开启[自动连播]"],"versionFil…
- [12-26 15:24:46]ℹ️ ❔ 跳过结果未确认（com.autonavi.minimap · 开屏广告 · 规则）：观察窗内无后续评估证据（页面可能已切换但无规则活动）· E1-2dbmk {"eventId":"E1-2dbmk","appId":"com.autonavi.minimap","activityId":"com.autonavi.map.activity.NewMapActivity","groupName":"开屏广告","ruleName":"","evidence":"none",…
- [12-26 15:24:49]ℹ️ 🧱 规则未参与评估（com.kmxs.reader）：当前页面(LoadingActivity)不适用规则 11 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":[],"versionFilteredRules":0,"activityFilteredRules":11}
- [12-26 15:25:14]ℹ️ ⚡ 执行动作（拍机堂 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/event/fresh/296ms {"kind":"action_performed","message":"⚡ 执行动作（拍机堂 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/event/fresh/296ms","actionType":"clickNode","result":true,"durationMs":26,…
- [12-26 15:39:43]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-26 15:47:36]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-26 15:54:52]ℹ️ 🧱 规则未参与评估（com.taobao.idlefish）：已停用组[权限提示-通知权限/权限提示-手机信息权限/更新提示 等7组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["权限提示-通知权限","权限提示-手机信息权限","更新提示","功能类-自动点击[查看原图]","功能类-关闭小额免密支付","功能类-Web登录自动授权","功能类-自动[勾选]原图"],"versionFilteredRule…
- [12-26 15:54:52]ℹ️ ✅ 跳过结果确认（com.aihuishou.opt · 开屏广告-全局 · 规则）：页面切换 · 1777725ms 内取得证据 · E2-2e3x8 {"eventId":"E2-2e3x8","appId":"com.aihuishou.opt","activityId":"com.aihuishou.opt.ui.splash.SplashActivity","groupName":"开屏广告-全局","ruleName":"","evidence":"页面切换…
- [12-26 15:54:53]ℹ️ ⚡ 执行动作（闲鱼 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/root/fresh/344ms {"kind":"action_performed","message":"⚡ 执行动作（闲鱼 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/root/fresh/344ms","actionType":"clickNode","result":true,"durationMs":12,"d…
- [12-26 15:54:57]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-26 15:54:57]ℹ️ 🧭 应用暂无规则（miui.systemui.plugin）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-26 15:54:59]ℹ️ 🧭 应用暂无规则（com.miui.securitycenter）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-26 15:54:59]ℹ️ 🧱 规则未参与评估（com.miui.securitycenter）：已停用组[功能类-USB安装应用,自动点击[继续安装]/功能类-禁止获取定位/功能类-使用返回退出时直接点击[退出] 等10组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-USB安装应用,自动点击[继续安装]","功能类-禁止获取定位","功能类-使用返回退出时直接点击[退出]","功能类-电量已低于20%","功能类-高敏感权限自动确定","功能类-应用信息页-自启动提示","功能类-自动允…
- [12-26 15:55:01]ℹ️ ❔ 跳过结果未确认（com.taobao.idlefish · 开屏广告-全局 · 规则）：观察窗内无后续评估证据（页面可能已切换但无规则活动）· E3-3g8fc {"eventId":"E3-3g8fc","appId":"com.taobao.idlefish","groupName":"开屏广告-全局","ruleName":"","evidence":"none","successAt":1798271693224,"settleAt":1798271701496}
- [12-26 15:55:46]ℹ️ ❓ 规则未命中（com.azure.authenticatorvideo）：126 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×111 · node_unavailable×15 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.tencent.a.SetupInfoActivity","windowStartMs":1798271700742,"scans":126,"statuses":{"not_matched":111,"node_unavailable":15},"groups":["订阅667·…
- [12-26 15:55:54]ℹ️ ❓ 规则未命中（com.azure.authenticatorvideo）：143 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×123 · node_unavailable×20 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.kodet.host.MainActivity","windowStartMs":1798271746278,"scans":143,"statuses":{"not_matched":123,"node_unavailable":20},"groups":["订阅667·开屏广告…
- [12-26 15:55:58]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.azure.authenticatorvideo）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-26 15:56:58]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.azure.authenticatorvideo）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-26 15:57:58]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.azure.authenticatorvideo）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-26 15:58:31]ℹ️ ❓ 规则未命中（com.azure.authenticatorvideo）：55 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×40 · node_unavailable×10 · MatchTimeout×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.kodet.host.native.NativeHostActivity","windowStartMs":1798271754501,"scans":55,"statuses":{"not_matched":40,"node_unavailable":10,"MatchTimeo…
- [12-26 15:58:58]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.azure.authenticatorvideo）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-26 15:59:18]ℹ️ 🧱 规则未参与评估（com.tencent.mm）：已停用组[分段广告-朋友圈广告/功能类-微信设备快捷登录/功能类-自动授权登录 等39组] · 当前页面(LauncherUI)不适用规则 30 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-朋友圈广告","功能类-微信设备快捷登录","功能类-自动授权登录","功能类-微信读书网页版扫码登录自动授权","功能类-自动领取红包","功能类-自动[关闭]已抢完的红包","功能类-自动[选中]发送原图","功能类-…
- [12-26 15:59:45]ℹ️ ❓ 规则未命中（com.tencent.mm）：100 轮评估未命中 · 组[订阅667·全屏广告-文档页面-腾讯文档APP弹窗 / 订阅667·分段广告-公众号文章内广告] · not_matched×36 · PrerequisitePending×60 · query_child_unavailable×4 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.tencent.mm.plugin.webview.ui.tools.MMWebViewUI","windowStartMs":1798271976585,"scans":100,"statuses":{"not_matched":36,"PrerequisitePending":…
- [12-26 15:59:54]ℹ️ ❓ 规则未命中（com.tencent.mm）：65 轮评估未命中 · 组[订阅667·全屏广告-文档页面-腾讯文档APP弹窗 / 订阅667·分段广告-公众号文章内广告] · not_matched×17 · PrerequisitePending×48 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.tencent.mm.plugin.webview.ui.tools.MMWebViewUI","windowStartMs":1798271985199,"scans":65,"statuses":{"not_matched":17,"PrerequisitePending":4…
- [12-26 16:00:03]ℹ️ ❓ 规则未命中（com.tencent.mm）：40 轮评估未命中 · 组[订阅667·分段广告-公众号文章内广告] · not_matched×9 · PrerequisitePending×30 · node_unavailable×1 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.tencent.mm.plugin.brandservice.ui.timeline.preload.ui.TmplWebViewMMUI","windowStartMs":1798271994087,"scans":40,"statuses":{"not_matched":9,"…
- [12-26 16:01:56]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.azure.authenticatorvideo）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-26 16:02:23]ℹ️ ❓ 规则未命中（com.azure.authenticatorvideo）：30 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · node_unavailable×5 · not_matched×17 · query_child_unavailable×2 · MatchTimeout×6 ——上传日志可帮我们补规则 {"activityId":"com.kodet.host.native.NativeHostActivity","windowStartMs":1798272114127,"scans":30,"statuses":{"node_unavailable":5,"not_matched":17,"query_child…
- [12-26 16:02:31]ℹ️ ❓ 规则未命中（com.azure.authenticatorvideo）：150 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×132 · node_unavailable×14 · query_child_unavailable×4 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.kodet.host.native.NativeHostActivity","windowStartMs":1798272143683,"scans":150,"statuses":{"not_matched":132,"node_unavailable":14,"query_ch…
- [12-26 16:02:56]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.azure.authenticatorvideo）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-26 16:02:56]ℹ️ ❓ 规则未命中（com.hnsy.hgyz）：265 轮评估未命中（节流汇总：2 窗口同款 · 自 1798269758129） · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×214 · node_unavailable×46 · MatchTimeout×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"org.cocos2dx.javascript.AppActivity","windowStartMs":1798269758129,"scans":265,"statuses":{"not_matched":214,"node_unavailable":46,"MatchTimeout"…
- [12-26 16:02:56]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme.lite）：12 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·青少年模式-全局 / 订阅667·局部广告-打招呼表情 / 订阅667·全屏广告-朋友推荐弹窗 / 订阅667·全屏广告 / 订阅667·全屏广告-添加桌面小组件] · not_matched×12 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.main.MainActivity","windowStartMs":1798269886158,"scans":12,"statuses":{"not_matched":12},"groups":["订阅667·开屏广告-全局","订阅6…
- [12-26 16:02:56]ℹ️ ❓ 规则未命中（com.kmxs.reader）：83 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局 / 订阅667·分段广告-阅读页面广告 / 订阅667·全屏广告-阅读结束后显示的广告 / 订阅667·全屏广告-签到弹窗 / 订阅667·局部广告-卡片广告 / 订阅667·全屏广告-今日专属推荐弹窗] · query_chi {"activityId":"com.km.app.home.view.LoadingActivity","windowStartMs":1798269890147,"scans":83,"statuses":{"query_child_unavailable":2,"not_matched":75,"Prerequi…
- [12-26 16:02:56]ℹ️ ❓ 规则未命中（com.tudou.tool）：187 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×177 · node_unavailable×10 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.tencent.a.SetupInfoActivity","windowStartMs":1798269899819,"scans":187,"statuses":{"not_matched":177,"node_unavailable":10},"groups":["订阅667·…
- [12-26 16:02:56]ℹ️ ❓ 规则未命中（com.azure.authenticatorvideo）：42 轮评估未命中 · 组[订阅667·更新提示-全局 / 订阅667·青少年模式-全局 / 订阅667·开屏广告-全局] · not_matched×31 · node_unavailable×5 · MatchTimeout×6 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.kodet.host.native.NativeHostActivity","windowStartMs":1798272151711,"scans":42,"statuses":{"not_matched":31,"node_unavailable":5,"MatchTimeou…
- [12-26 16:02:56]ℹ️ ❓ 规则未命中（com.tencent.mm）：16 轮评估未命中 · 组[订阅667·分段广告-公众号文章内广告] · not_matched×4 · PrerequisitePending×12 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.tencent.mm.plugin.brandservice.ui.timeline.preload.ui.TmplWebViewMMUI","windowStartMs":1798272003339,"scans":16,"statuses":{"not_matched":4,"…

## 4. 异常与失败
- [12-26 15:11:20] 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := false，与首页「暂停防护」按钮语义一致）
- [12-26 15:17:51] 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := true，与首页「暂停防护」按钮语义一致）
- [12-26 15:18:29] ⚠️ 无障碍服务已断开（系统回收/手动关闭）
- [12-26 15:18:31] 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := false，与首页「暂停防护」按钮语义一致）
- [12-26 15:19:26] 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := true，与首页「暂停防护」按钮语义一致）
- [12-26 15:24:39] 🔁 点击后广告疑似仍在（com.autonavi.minimap · 开屏广告 · 规则）：成功点击后 1s 内规则仍持续命中评估 3 轮 · E1-2dbmk ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- 上次崩溃堆栈: 无

## 5. 统计摘要
- 详细窗口(120 条内): 执行动作 3 · 动作失败 0 · 匹配未命中汇总 20 · 记录共 74 条
- 失败原因链: 规则未参与评估 13 · 点击后广告疑似仍在 1 · 引擎闸门拦截 12
- 跳过结果链: 已确认广告消失 1 · 结果未确认 2（eventId 关联动作行）
- 匹配性能窗口(最近样本): 事件→动作 296/296(n=3) · 事件→首扫 406/1588(n=64) · 动作API耗时 26/26(n=3)（p50/p95, ms）
- 检出通道窗口: 命中 n=3〔event 2 · root 1〕｜地板补偿派发 309 次
- 应用触发榜: 闲鱼(com.taobao.idlefish) 1 次（动作执行口径，非确认跳过）
- 应用触发榜: 拍机堂(com.aihuishou.opt) 1 次（动作执行口径，非确认跳过）
- 应用触发榜: 高德地图(com.autonavi.minimap) 1 次（动作执行口径，非确认跳过）

## 6. 日志说明
- 采集范围: 详细引擎日志表(上限 1200 条,本次取最近 120 条) + 触发记录表(上限 500 条,本次取 30 条) + 崩溃存档(≤20 份,非删除式读取)
- 统计口径: 「进程本次启动」计数为本次进程生命周期累计;「窗口」指本次上传所取日志条数范围;能耗口径与 7.15.14 一致(系数估算,非实测)
- 失败诊断链: 规则未参与评估(停用/不兼容/版本门槛/页面不适用) · 规则未命中(含首个未命中样本) · 动作失败(细分节点不可见/拒绝点击/手势缺失) · 点击后广告疑似仍在(代理信号) · 引擎闸门拦截
- 跳过结果状态机(v8.1.1): 动作成功后 8s 观察窗内——同规则不再命中或页面切换 → splash_dismissed；无后续证据 → result_unknown；同规则再次命中 → action_no_effect 链。同一 eventId 贯穿动作行与结果行
- 性能口径: p50/p95 为最近 64 个样本的分布，事件→动作为「事件到达→动作完成」粗口径（含排队），扫描→命中为单轮扫描内首个命中耗时
- 口径说明(v8.1.8): 「执行动作/触发/累计触发」= 动作执行成功，不等于广告确认消失；只有「已确认广告消失」才是确认口径（动作行与结果行经 eventId 关联）
- 脱敏说明: 手机号/身份证/邮箱/IPv4 在提交前后双层脱敏;屏幕内容不会上传;订阅与规则数据仅含包名/类名/选择器文本
