<!-- skip-ad-record:{"schema":2,"type":"engine-log","device":"09ade1cd","model":"HUAWEI VOG-AL10","android":"10","sdk":29,"ver":"2.1.47","code":97900,"ch":"72小时自动","at":"2026-12-20T05:43:58Z"} -->

## 0. 批次历史（本设备上传事务日志，最近 1 次）
| 时间 | 版本 | 动作 | 确认消失 | 未命中 | 失败 |
|---|---|---|---|---|---|
| 2026-12-20 13:43 | v2.1.47 | 4 | 4 | 20 | 0 |

## 1. 基本环境
- 应用: 开屏卫士 v2.1.47 (97900) · 通道 gkd
- 设备: HUAWEI VOG-AL10 (HWVOG), Android 10 (SDK 29)
- 上传设备号: 09ade1cd（安装内稳定随机标识，用于日志归并关联，非硬件标识）
- 引擎状态: 无障碍服务运行中
- 上传时前台应用: 
- 进程本次启动: 无障碍事件 2336 · 规则扫描 493 · 拦截总数(累计) 4
- 上传通道: 72小时自动
- 能耗估算: 867 µWh（事件 2336×0.22 + 扫描 493×0.72，系数估算非实测）

## 2. 最新触发记录（最多 30 条）
- [12-20 12:43:03] ⚡ 执行动作（拼多多 · 全屏广告-弹窗广告（安全版） · ③首页图标钮结构）：clickNode · 成功 · 检出:/event/fresh/136ms {"kind":"action_performed","message":"⚡ 执行动作（拼多多 · 全屏广告-弹窗广告（安全版） · ③首页图标钮结构）：clickNode · 成功 · 检出:/event/fresh/136ms","actionType":"clickNode","result":true,"du… · 🔁点击后广告疑似仍在
- [12-20 10:22:48] ⚡ 执行动作（携程旅行 · 开屏广告-全局 · 规则）：clickCenter · 成功 · 检出:/event/fresh/42ms {"kind":"action_performed","message":"⚡ 执行动作（携程旅行 · 开屏广告-全局 · 规则）：clickCenter · 成功 · 检出:/event/fresh/42ms","actionType":"clickCenter","result":true,"durationMs"… · 🔁点击后广告疑似仍在
- [12-20 10:20:50] ⚡ 执行动作（腾讯新闻 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/verify/fresh/83ms {"kind":"action_performed","message":"⚡ 执行动作（腾讯新闻 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/verify/fresh/83ms","actionType":"clickNode","result":true,"durationMs":22… · ✅已确认广告消失
- [12-20 10:20:38] ⚡ 执行动作（腾讯新闻 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/verify/fresh/192ms {"kind":"action_performed","message":"⚡ 执行动作（腾讯新闻 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/verify/fresh/192ms","actionType":"clickNode","result":true,"durationMs":3… · 🔁点击后广告疑似仍在

## 3. 详细执行记录（引擎日志最近 120 条，时间正序；表内保留最近 1200 条）
- [12-20 10:16:06]⚠️ 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := false，与首页「暂停防护」按钮语义一致）
- [12-20 10:16:06]ℹ️ 🧩 内嵌订阅已启用：id667的GKD订阅🚀（id=667 · 1014 款应用）
- [12-20 10:16:06]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-20 10:16:07]ℹ️ 📦 厂商预装应用补充规则已合入本地订阅（批次 v11）：新增 14 款：com.hihonor.cloudmusic、com.hihonor.youku.video、com.hihonor.health、cn.longniu.pages、com.chuange.youjia、com.yxl.medicinemanager、com.zhaopin.social、com.douban.frodo、c
- [12-20 10:16:07]ℹ️ 🛡️ 豆瓣开屏误触治理（#2237）：上游订阅坐标点击组已默认停用，官方安全规则（文本/控件面，无坐标）已合入本地订阅——需要坐标兜底可在订阅页按应用重开
- [12-20 10:16:07]ℹ️ 🛡️ 微信朋友圈误触治理（#2302）：上游订阅朋友圈规则组已默认停用（头像启发式坐标 + 任意页返回键 = 误触源），官方精准版已合入本地订阅（默认关：文字/结构点击 + 隐藏广告标记坐标限 3 次 + 返回键只救广告落地页）——需要朋友圈广告跳过的请在订阅页开启官方组
- [12-20 10:16:07]ℹ️ 🛡️ 拼多多 back 误触治理（#2804）：上游订阅弹窗广告规则组已默认停用（返回键动作挂在首页主框架上——点个人中心被弹回首页的误触源），官方安全版已合入本地订阅（只点结构关闭钮，绝不按返回键）——需要弹窗跳过的请在订阅页开启安全版组
- [12-20 10:16:07]ℹ️ ⏸ 防护已暂停（暂停期间不匹配不点击）
- [12-20 10:16:10]ℹ️ 🔔 发现新版本 v2.1.47（顶部横幅已提示，下载见「版本」页）
- [12-20 10:17:07]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-20 10:18:32]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-20 10:18:32]ℹ️ ✅ 全局规则组审计：3 组启用、全局规则 4 条——开屏广告-全局链路健康（普通应用由全局组兜底命中）
- [12-20 10:18:33]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-20 10:18:33]ℹ️ ⏸️ 扫描未执行（matching_disabled）——引擎闸门拦截，广告不会被处理
- [12-20 10:18:34]ℹ️ 🧭 应用暂无规则（com.huawei.intelligent）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-20 10:18:37]⚠️ 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := true，与首页「暂停防护」按钮语义一致）
- [12-20 10:18:58]ℹ️ 🧭 应用暂无规则（com.android.packageinstaller）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-20 10:18:58]ℹ️ 🧱 规则未参与评估（com.android.packageinstaller）：已停用组[功能类-自动安装应用/功能类-授权本次安装/功能类-继续安装高风险应用 等9组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动安装应用","功能类-授权本次安装","功能类-继续安装高风险应用","功能类-勾选[已了解应用风险检测结果]","功能类-InstallerX自动安装","功能类-确认[未查询到此应用的 ICP 核准信息]","功能类…
- [12-20 10:18:59]ℹ️ 🧱 规则未参与评估（com.huawei.appmarket）：已停用组[更新提示/功能类-应用更新页面-点击[查看更多]/全屏广告-热门应用推荐弹窗 等7组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["更新提示","功能类-应用更新页面-点击[查看更多]","全屏广告-热门应用推荐弹窗","局部广告-卡片广告","权限提示-通知权限","功能类-自动安装应用","功能类-关闭自动更新提示"],"versionFilteredRul…
- [12-20 10:19:02]ℹ️ 🧭 应用暂无规则（com.huawei.coauthservice）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-20 10:19:03]ℹ️ 🧭 应用暂无规则（com.huawei.secime）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-20 10:19:07]ℹ️ ❓ 规则未命中（com.huawei.appmarket）：37 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×37 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.huawei.appgallery.systeminstalldistservice.riskcheck.ui.activity.InstallDistActivity","windowStartMs":1797733139436,"scans":37,"statuses":{"n…
- [12-20 10:19:14]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-20 10:19:14]ℹ️ 📦 厂商预装应用补充规则已合入本地订阅（批次 v13）：跳过 14 款（已有同名规则组，不覆盖）——可在订阅页查看或删除
- [12-20 10:19:14]ℹ️ 🛡️ 豆瓣开屏误触治理（#2237）：上游订阅坐标点击组已默认停用，官方安全规则（文本/控件面，无坐标）已合入本地订阅——需要坐标兜底可在订阅页按应用重开
- [12-20 10:19:14]ℹ️ 📦 豆瓣开屏规则已升级至 v7（#3018/#2986 误触根治）：盲坐标级联已全量剪除（点进广告根治——宁可不跳绝不点进广告），保留安全点击/结构化跳过钮/互动广告标记三层——可在订阅页查看或停用
- [12-20 10:19:14]ℹ️ 🛡️ 微信朋友圈误触治理（#2302）：上游订阅朋友圈规则组已默认停用（头像启发式坐标 + 任意页返回键 = 误触源），官方精准版已合入本地订阅（默认关：文字/结构点击 + 隐藏广告标记坐标限 3 次 + 返回键只救广告落地页）——需要朋友圈广告跳过的请在订阅页开启官方组
- [12-20 10:19:14]ℹ️ 🛡️ 拼多多 back 误触治理（#2804）：上游订阅弹窗广告规则组已默认停用（返回键动作挂在首页主框架上——点个人中心被弹回首页的误触源），官方安全版已合入本地订阅（只点结构关闭钮，绝不按返回键）——需要弹窗跳过的请在订阅页开启安全版组
- [12-20 10:19:14]ℹ️ 📦 微信朋友圈广告规则已默认开启（v13 批次，#3030/#2969/#2967 修复）：精准点击 + 隐藏广告标记坐标限 3 次 + 返回键只救广告落地页（误触红线原样）——不想跳朋友圈广告可在订阅规则页停用本组
- [12-20 10:19:15]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-20 10:19:18]ℹ️ ✅ 全局规则组审计：3 组启用、全局规则 5 条——开屏广告-全局链路健康（普通应用由全局组兜底命中）
- [12-20 10:19:42]ℹ️ 🧭 应用暂无规则（com.huawei.intelligent）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-20 10:19:44]ℹ️ ⏸ 防护已暂停（暂停期间不匹配不点击）
- [12-20 10:19:46]ℹ️ ⏸️ 扫描未执行（matching_disabled）——引擎闸门拦截，广告不会被处理
- [12-20 10:19:50]ℹ️ ▶ 防护已恢复（匹配+点击全开）
- [12-20 10:19:58]ℹ️ ⚙️ 后台隐藏 → 开
- [12-20 10:20:04]ℹ️ ⚙️ 后台隐藏 → 关
- [12-20 10:20:06]ℹ️ ⚙️ 后台隐藏 → 开
- [12-20 10:20:26]ℹ️ 🧱 规则未参与评估（com.qiyi.video）：已停用组[局部广告-顶部卡片广告/权限提示-通知权限/更新提示 等4组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["局部广告-顶部卡片广告","权限提示-通知权限","更新提示","全屏广告-播放页-插入广告"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-20 10:20:35]ℹ️ 🧱 规则未参与评估（com.tencent.news）：已停用组[分段广告-信息流广告/全屏广告-广告、活动弹窗/权限提示-通知权限] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-信息流广告","全屏广告-广告、活动弹窗","权限提示-通知权限"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-20 10:20:38]ℹ️ ⚡ 执行动作（腾讯新闻 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/verify/fresh/192ms {"kind":"action_performed","message":"⚡ 执行动作（腾讯新闻 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/verify/fresh/192ms","actionType":"clickNode","result":true,"durationMs":3…
- [12-20 10:20:38]⚠️ 🔁 点击后广告疑似仍在（com.tencent.news · 开屏广告-全局 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E1-2ia4w ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-20 10:20:48]ℹ️ ✅ 跳过结果确认（com.tencent.news · 开屏广告-全局 · 规则）：目标消失(同页规则不再命中) · 10009ms 内取得证据 · E1-2ia4w {"eventId":"E1-2ia4w","appId":"com.tencent.news","activityId":"com.tencent.news.activity.SplashActivity","groupName":"开屏广告-全局","ruleName":"","evidence":"目标消失(同页…
- [12-20 10:20:50]ℹ️ ⚡ 执行动作（腾讯新闻 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/verify/fresh/83ms {"kind":"action_performed","message":"⚡ 执行动作（腾讯新闻 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/verify/fresh/83ms","actionType":"clickNode","result":true,"durationMs":22…
- [12-20 10:21:06]ℹ️ ✅ 跳过结果确认（com.tencent.news · 开屏广告-全局 · 规则）：目标消失(同页规则不再命中) · 16216ms 内取得证据 · E2-2ijks {"eventId":"E2-2ijks","appId":"com.tencent.news","activityId":"com.tencent.news.activity.SplashActivity","groupName":"开屏广告-全局","ruleName":"","evidence":"目标消失(同页…
- [12-20 10:21:14]ℹ️ ❓ 规则未命中（com.anjuke.android.app）：140 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×105 · node_unavailable×35 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.anjuke.android.app.mainmodule.WelcomeActivity","windowStartMs":1797733266676,"scans":140,"statuses":{"not_matched":105,"node_unavailable":35}…
- [12-20 10:21:16]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.anjuke.android.app）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-20 10:21:24]ℹ️ 🧱 规则未参与评估（com.ss.android.auto）：已停用组[分段广告-首页推荐卡片广告/更新提示/局部广告-右下角悬浮窗 等9组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-首页推荐卡片广告","更新提示","局部广告-右下角悬浮窗","局部广告-文章底部卡片广告","局部广告-评论区信息流广告","权限提示-通知权限","局部广告-选车页卡片广告","局部广告-车型页面右下角直播悬浮窗","…
- [12-20 10:21:52]ℹ️ 🧱 规则未参与评估（com.tencent.mtt）：已停用组[分段广告-文件界面-卡片广告/分段广告-小说阅读页面-卡片广告/分段广告-小说阅读页面-视频广告] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-文件界面-卡片广告","分段广告-小说阅读页面-卡片广告","分段广告-小说阅读页面-视频广告"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-20 10:22:03]ℹ️ 🧱 规则未参与评估（com.ss.android.ugc.aweme）：已停用组[局部广告/更新提示-关闭更新弹窗/功能类-自动[查看原图] 等30组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["局部广告","更新提示-关闭更新弹窗","功能类-自动[查看原图]","权限提示-通知权限","功能类-自动勾选原图","其他-休息提醒","全屏广告-小组件弹窗","全屏广告","权限提示-录音权限","权限提示-通讯录权限","…
- [12-20 10:22:10]ℹ️ 🧱 规则未参与评估（com.ss.android.article.lite）：已停用组[功能类-全自动续听书时长] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-全自动续听书时长"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-20 10:22:45]ℹ️ 🧱 规则未参与评估（ctrip.android.view）：已停用组[更新提示/全屏广告-弹窗广告] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["更新提示","全屏广告-弹窗广告"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-20 10:22:48]ℹ️ ⚡ 执行动作（携程旅行 · 开屏广告-全局 · 规则）：clickCenter · 成功 · 检出:/event/fresh/42ms {"kind":"action_performed","message":"⚡ 执行动作（携程旅行 · 开屏广告-全局 · 规则）：clickCenter · 成功 · 检出:/event/fresh/42ms","actionType":"clickCenter","result":true,"durationMs"…
- [12-20 10:22:49]⚠️ 🔁 点击后广告疑似仍在（ctrip.android.view · 开屏广告-全局 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E3-2l2eq ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-20 10:22:52]ℹ️ 🧱 规则未参与评估（com.tencent.mm）：已停用组[分段广告-朋友圈广告/功能类-微信设备快捷登录/功能类-自动授权登录 等45组] · 当前页面(LauncherUI)不适用规则 17 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-朋友圈广告","功能类-微信设备快捷登录","功能类-自动授权登录","功能类-微信读书网页版扫码登录自动授权","功能类-自动领取红包","功能类-自动[关闭]已抢完的红包","功能类-自动[选中]发送原图","功能类-…
- [12-20 10:22:54]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-20 11:48:28]ℹ️ 🧱 规则未参与评估（com.tencent.mm）：已停用组[分段广告-朋友圈广告/功能类-微信设备快捷登录/功能类-自动授权登录 等45组] · 当前页面(LauncherUI)不适用规则 17 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-朋友圈广告","功能类-微信设备快捷登录","功能类-自动授权登录","功能类-微信读书网页版扫码登录自动授权","功能类-自动领取红包","功能类-自动[关闭]已抢完的红包","功能类-自动[选中]发送原图","功能类-…
- [12-20 11:48:58]ℹ️ 🧭 应用暂无规则（com.huawei.intelligent）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-20 11:49:00]ℹ️ 🧱 规则未参与评估（com.android.contacts）：已停用组[全屏广告-弹窗广告/更新提示] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告-弹窗广告","更新提示"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-20 11:49:03]ℹ️ 🧱 规则未参与评估（com.android.incallui）：已停用组[功能类-接通话时自动[录音]/功能类-通话时自动开[免提]] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-接通话时自动[录音]","功能类-通话时自动开[免提]"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-20 11:49:05]ℹ️ 🧭 应用暂无规则（com.huawei.vassistant）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-20 11:49:50]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-20 12:42:47]ℹ️ 🧱 规则未参与评估（com.android.contacts）：已停用组[全屏广告-弹窗广告/更新提示] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告-弹窗广告","更新提示"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-20 12:42:51]ℹ️ 🧭 应用暂无规则（com.huawei.intelligent）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-20 12:43:00]ℹ️ 🧱 规则未参与评估（com.xunmeng.pinduoduo）：已停用组[更新提示/全屏广告-弹窗广告/局部广告-悬浮广告 等26组] · 当前页面(MainFrameActivity)不适用规则 2 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["更新提示","全屏广告-弹窗广告","局部广告-悬浮广告","局部广告-商品详情页视频讲解窗口","功能类-多多视频每日自动签到","功能类-[上滑]继续看视频","功能类-发送图片时自动勾选原图","全屏广告-下单后出现的弹窗",…
- [12-20 12:43:00]ℹ️ ✅ 跳过结果确认（ctrip.android.view · 开屏广告-全局 · 规则）：目标消失(同页规则不再命中) · 8411906ms 内取得证据 · E3-2l2eq {"eventId":"E3-2l2eq","appId":"ctrip.android.view","activityId":"ctrip.android.publicproduct.home.business.activity.CtripHomeActivity","groupName":"开屏广告-全局","ru…
- [12-20 12:43:03]ℹ️ ⚡ 执行动作（拼多多 · 全屏广告-弹窗广告（安全版） · ③首页图标钮结构）：clickNode · 成功 · 检出:/event/fresh/136ms {"kind":"action_performed","message":"⚡ 执行动作（拼多多 · 全屏广告-弹窗广告（安全版） · ③首页图标钮结构）：clickNode · 成功 · 检出:/event/fresh/136ms","actionType":"clickNode","result":true,"du…
- [12-20 12:43:03]⚠️ 🔁 点击后广告疑似仍在（com.xunmeng.pinduoduo · 全屏广告-弹窗广告（安全版） · ③首页图标钮结构）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E4-7lfrk ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-20 12:43:10]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.xunmeng.pinduoduo）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-20 12:43:26]ℹ️ ✅ 跳过结果确认（com.xunmeng.pinduoduo · 全屏广告-弹窗广告（安全版） · ③首页图标钮结构）：目标消失(同页规则不再命中) · 22774ms 内取得证据 · E4-7lfrk {"eventId":"E4-7lfrk","appId":"com.xunmeng.pinduoduo","activityId":"com.xunmeng.pinduoduo.ui.activity.MainFrameActivity","groupName":"全屏广告-弹窗广告（安全版）","ruleName"…
- [12-20 12:43:47]ℹ️ 🧱 规则未参与评估（com.huawei.android.totemweather）：已停用组[分段广告-卡片广告] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-卡片广告"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-20 12:43:55]ℹ️ ❓ 规则未命中（com.huawei.android.totemweather）：23 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×22 · node_unavailable×1 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.huawei.android.totemweather.WeatherHome","windowStartMs":1797741827669,"scans":23,"statuses":{"not_matched":22,"node_unavailable":1},"groups"…
- [12-20 12:43:58]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.huawei.android.totemweather）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-20 12:44:11]ℹ️ ❓ 规则未命中（com.huawei.android.totemweather）：4 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×4 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.huawei.android.totemweather.WeatherMainActivity","windowStartMs":1797741835778,"scans":4,"statuses":{"not_matched":4},"groups":["订阅667·开屏广告"]…
- [12-20 12:44:19]ℹ️ ❓ 规则未命中（com.huawei.android.totemweather）：38 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×37 · node_unavailable×1 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.huawei.android.totemweather.WeatherMainActivity","windowStartMs":1797741851112,"scans":38,"statuses":{"not_matched":37,"node_unavailable":1},…
- [12-20 12:44:58]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.huawei.android.totemweather）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-20 12:45:09]ℹ️ ❓ 规则未命中（com.xunmeng.pinduoduo）：40 轮评估未命中 · 组[订阅667·开屏广告 / 本地·全屏广告-弹窗广告（安全版）] · not_matched×34 · query_root_unavailable×1 · MatchTimeout×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.xunmeng.pinduoduo.ui.activity.MainFrameActivity","windowStartMs":1797741806356,"scans":40,"statuses":{"not_matched":34,"query_root_unavailabl…
- [12-20 12:46:21]ℹ️ ❓ 规则未命中（com.xunmeng.pinduoduo）：93 轮评估未命中 · 组[订阅667·开屏广告 / 本地·全屏广告-弹窗广告（安全版）] · not_matched×93 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.xunmeng.pinduoduo.ui.activity.MainFrameActivity","windowStartMs":1797741909185,"scans":93,"statuses":{"not_matched":93},"groups":["订阅667·开屏广告…
- [12-20 12:46:43]ℹ️ ❓ 规则未命中（com.xunmeng.pinduoduo）：24 轮评估未命中 · 组[订阅667·开屏广告 / 本地·全屏广告-弹窗广告（安全版）] · not_matched×24 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.xunmeng.pinduoduo.ui.activity.MainFrameActivity","windowStartMs":1797741981771,"scans":24,"statuses":{"not_matched":24},"groups":["订阅667·开屏广告…
- [12-20 12:46:58]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-20 12:47:47]ℹ️ ❓ 规则未命中（com.xunmeng.pinduoduo）：56 轮评估未命中 · 组[订阅667·开屏广告 / 本地·全屏广告-弹窗广告（安全版）] · MatchTimeout×28 · not_matched×28 · 样本[③首页图标钮结构] ——上传日志可帮我们补规则 {"activityId":"com.xunmeng.pinduoduo.ui.activity.MainFrameActivity","windowStartMs":1797742003247,"scans":56,"statuses":{"MatchTimeout":28,"not_matched":28},"gr…
- [12-20 12:51:07]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-20 13:43:58]ℹ️ ❓ 规则未命中（com.qiyi.video）：23 轮评估未命中 · 组[订阅667·开屏广告 / 订阅667·青少年模式-全局] · not_matched×21 · node_unavailable×2 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"org.qiyi.android.video.MainActivity","windowStartMs":1797733226964,"scans":23,"statuses":{"not_matched":21,"node_unavailable":2},"groups":["订阅667…
- [12-20 13:43:58]ℹ️ ❓ 规则未命中（com.anjuke.android.app）：25 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · node_unavailable×10 · not_matched×15 ——上传日志可帮我们补规则 {"activityId":"com.anjuke.android.app.mainmodule.WelcomeActivity","windowStartMs":1797733274974,"scans":25,"statuses":{"node_unavailable":10,"not_matched":15},"…
- [12-20 13:43:58]ℹ️ ❓ 规则未命中（com.ss.android.auto）：28 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·青少年模式-全局] · not_matched×24 · node_unavailable×4 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.auto.policy.AutoPrivacyActivity","windowStartMs":1797733284417,"scans":28,"statuses":{"not_matched":24,"node_unavailable":4},"grou…
- [12-20 13:43:58]ℹ️ ❓ 规则未命中（com.mobilesecurity.lite）：75 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×64 · node_unavailable×11 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.mobilesafe.lite.activity.AppEnterActivity","windowStartMs":1797733290418,"scans":75,"statuses":{"not_matched":64,"node_unavailable":11},"grou…
- [12-20 13:43:58]ℹ️ ❓ 规则未命中（com.tencent.mtt）：24 轮评估未命中 · 组[订阅667·开屏广告 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×16 · node_unavailable×8 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.tencent.mtt.MainActivity","windowStartMs":1797733312712,"scans":24,"statuses":{"not_matched":16,"node_unavailable":8},"groups":["订阅667·开屏广告",…
- [12-20 13:43:58]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme）：13 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×12 · node_unavailable×1 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.main.MainActivity","windowStartMs":1797733323456,"scans":13,"statuses":{"not_matched":12,"node_unavailable":1},"groups":…
- [12-20 13:43:58]ℹ️ ❓ 规则未命中（com.ss.android.article.lite）：26 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · node_unavailable×5 · not_matched×21 ——上传日志可帮我们补规则 {"activityId":"com.ss.android.article.lite.activity.SplashActivity","windowStartMs":1797733330055,"scans":26,"statuses":{"node_unavailable":5,"not_matched":21},…
- [12-20 13:43:58]ℹ️ ❓ 规则未命中（com.baidu.haokan）：28 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×28 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.baidu.haokan.app.activity.HomeActivity","windowStartMs":1797733340158,"scans":28,"statuses":{"not_matched":28},"groups":["订阅667·开屏广告-全局","订阅6…
- [12-20 13:43:58]ℹ️ ❓ 规则未命中（com.appshare.android.ilisten）：18 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×13 · node_unavailable×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.idaddy.ilisten.SplashActivity","windowStartMs":1797733350592,"scans":18,"statuses":{"not_matched":13,"node_unavailable":5},"groups":["订阅667·开…
- [12-20 13:43:58]ℹ️ ❓ 规则未命中（com.xunmeng.pinduoduo）：88 轮评估未命中 · 组[订阅667·开屏广告 / 本地·全屏广告-弹窗广告（安全版）] · not_matched×88 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.xunmeng.pinduoduo.ui.activity.MainFrameActivity","windowStartMs":1797742067323,"scans":88,"statuses":{"not_matched":88},"groups":["订阅667·开屏广告…
- [12-20 13:43:58]ℹ️ ❓ 规则未命中（com.huawei.android.totemweather）：6 轮评估未命中（节流汇总：1 窗口同款 · 自 1797741859376） · 组[订阅667·开屏广告] · not_matched×3 · query_child_unavailable×2 · MatchTimeout×1 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.huawei.android.totemweather.news.main.content.ModulesActivity","windowStartMs":1797741859376,"scans":6,"statuses":{"not_matched":3,"query_chi…

## 4. 异常与失败
- [12-20 10:16:06] 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := false，与首页「暂停防护」按钮语义一致）
- [12-20 10:18:37] 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := true，与首页「暂停防护」按钮语义一致）
- [12-20 10:20:38] 🔁 点击后广告疑似仍在（com.tencent.news · 开屏广告-全局 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E1-2ia4w ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-20 10:22:49] 🔁 点击后广告疑似仍在（ctrip.android.view · 开屏广告-全局 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E3-2l2eq ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-20 12:43:03] 🔁 点击后广告疑似仍在（com.xunmeng.pinduoduo · 全屏广告-弹窗广告（安全版） · ③首页图标钮结构）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E4-7lfrk ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- 上次崩溃堆栈: 无

## 5. 统计摘要
- 详细窗口(120 条内): 执行动作 4 · 动作失败 0 · 匹配未命中汇总 20 · 记录共 93 条
- 失败原因链: 规则未参与评估 22 · 点击后广告疑似仍在 3 · 引擎闸门拦截 6
- 跳过结果链: 已确认广告消失 4 · 结果未确认 0（eventId 关联动作行）
- 匹配性能窗口(最近样本): 事件→动作 83/136(n=4) · 事件→首扫 22/553(n=64) · 动作API耗时 31/38(n=4)（p50/p95, ms）
- 检出通道窗口: 命中 n=4〔verify 2 · event 2〕｜地板补偿派发 423 次
- 应用触发榜: 腾讯新闻(com.tencent.news) 2 次（动作执行口径，非确认跳过）
- 应用触发榜: 拼多多(com.xunmeng.pinduoduo) 1 次（动作执行口径，非确认跳过）
- 应用触发榜: 携程旅行(ctrip.android.view) 1 次（动作执行口径，非确认跳过）

## 6. 日志说明
- 采集范围: 详细引擎日志表(上限 1200 条,本次取最近 120 条) + 触发记录表(上限 500 条,本次取 30 条) + 崩溃存档(≤20 份,非删除式读取)
- 统计口径: 「进程本次启动」计数为本次进程生命周期累计;「窗口」指本次上传所取日志条数范围;能耗口径与 7.15.14 一致(系数估算,非实测)
- 失败诊断链: 规则未参与评估(停用/不兼容/版本门槛/页面不适用) · 规则未命中(含首个未命中样本) · 动作失败(细分节点不可见/拒绝点击/手势缺失) · 点击后广告疑似仍在(代理信号) · 引擎闸门拦截
- 跳过结果状态机(v8.1.1): 动作成功后 8s 观察窗内——同规则不再命中或页面切换 → splash_dismissed；无后续证据 → result_unknown；同规则再次命中 → action_no_effect 链。同一 eventId 贯穿动作行与结果行
- 性能口径: p50/p95 为最近 64 个样本的分布，事件→动作为「事件到达→动作完成」粗口径（含排队），扫描→命中为单轮扫描内首个命中耗时
- 口径说明(v8.1.8): 「执行动作/触发/累计触发」= 动作执行成功，不等于广告确认消失；只有「已确认广告消失」才是确认口径（动作行与结果行经 eventId 关联）
- 脱敏说明: 手机号/身份证/邮箱/IPv4 在提交前后双层脱敏;屏幕内容不会上传;订阅与规则数据仅含包名/类名/选择器文本
