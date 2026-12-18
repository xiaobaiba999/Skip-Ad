<!-- skip-ad-record:{"schema":2,"type":"engine-log","device":"a7ed7e8c","model":"HONOR OXF-AN10","android":"12","sdk":31,"ver":"2.1.46","code":97800,"ch":"72小时自动","at":"2026-12-18T14:18:23Z"} -->

## 0. 批次历史（本设备上传事务日志，最近 1 次）
| 时间 | 版本 | 动作 | 确认消失 | 未命中 | 失败 |
|---|---|---|---|---|---|
| 2026-12-18 22:18 | v2.1.46 | 2 | 0 | 35 | 0 |

## 1. 基本环境
- 应用: 开屏卫士 v2.1.46 (97800) · 通道 gkd
- 设备: HONOR OXF-AN10 (HWOXF), Android 12 (SDK 31)
- 上传设备号: a7ed7e8c（安装内稳定随机标识，用于日志归并关联，非硬件标识）
- 引擎状态: 无障碍服务运行中
- 上传时前台应用: com.bilibili.app.blue
- 进程本次启动: 无障碍事件 4732 · 规则扫描 693 · 拦截总数(累计) 2
- 上传通道: 72小时自动
- 能耗估算: 1539 µWh（事件 4732×0.22 + 扫描 693×0.72，系数估算非实测）

## 2. 最新触发记录（最多 30 条）
- [12-18 22:03:28] ⚡ 执行动作（华为应用市场 · 功能类-应用更新页面-点击[查看更多] · 规则）：clickNode · 成功 · 检出:/root/fresh/1ms {"kind":"action_performed","message":"⚡ 执行动作（华为应用市场 · 功能类-应用更新页面-点击[查看更多] · 规则）：clickNode · 成功 · 检出:/root/fresh/1ms","actionType":"clickNode","result":true,"dur… · 🔁点击后广告疑似仍在
- [12-18 21:57:13] ⚡ 执行动作（哔哩哔哩概念 · 更新提示-全局 · 规则）：clickNode · 成功 · 检出:/event/fresh/78ms {"kind":"action_performed","message":"⚡ 执行动作（哔哩哔哩概念 · 更新提示-全局 · 规则）：clickNode · 成功 · 检出:/event/fresh/78ms","actionType":"clickNode","result":true,"durationMs":1… · 🔁点击后广告疑似仍在

## 3. 详细执行记录（引擎日志最近 120 条，时间正序；表内保留最近 1200 条）
- [12-18 21:45:29]ℹ️ 🧩 内嵌订阅已启用：id667的GKD订阅🚀（id=667 · 1014 款应用）
- [12-18 21:45:29]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-18 21:45:29]ℹ️ 📦 厂商预装应用补充规则已合入本地订阅（批次 v6）：新增 9 款：com.hihonor.cloudmusic、com.hihonor.youku.video、com.hihonor.health、cn.longniu.pages、com.chuange.youjia、com.yxl.medicinemanager、com.zhaopin.social、com.douban.frodo、com
- [12-18 21:45:29]ℹ️ 🛡️ 豆瓣开屏误触治理（#2237）：上游订阅坐标点击组已默认停用，官方安全规则（文本/控件面，无坐标）已合入本地订阅——需要坐标兜底可在订阅页按应用重开
- [12-18 21:45:29]ℹ️ 🛡️ 微信朋友圈误触治理（#2302）：上游订阅朋友圈规则组已默认停用（头像启发式坐标 + 任意页返回键 = 误触源），官方精准版已合入本地订阅（默认关：文字/结构点击 + 隐藏广告标记坐标限 3 次 + 返回键只救广告落地页）——需要朋友圈广告跳过的请在订阅页开启官方组
- [12-18 21:45:34]ℹ️ 🔔 发现新版本 v2.1.46（顶部横幅已提示，下载见「版本」页）
- [12-18 21:45:41]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-18 21:46:19]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-18 21:46:22]ℹ️ 🧭 应用暂无规则（com.huawei.intelligent）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-18 21:46:28]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-18 21:47:32]ℹ️ 🧭 应用暂无规则（com.huawei.systemmanager）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-18 21:47:53]ℹ️ 🧭 应用暂无规则（com.tencent.wetype）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-18 21:48:16]ℹ️ 🧭 应用暂无规则（com.omarea.vtools）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-18 21:48:19]ℹ️ 🧭 应用暂无规则（com.rosan.installer.x.revived）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-18 21:48:19]ℹ️ 🧱 规则未参与评估（com.rosan.installer.x.revived）：已停用组[其他-⚠️请移步软件包安装程序/功能类-自动[确认]安装] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["其他-⚠️请移步软件包安装程序","功能类-自动[确认]安装"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-18 21:48:24]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-18 21:48:24]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-18 21:48:24]ℹ️ 📦 厂商预装应用补充规则已合入本地订阅（批次 v13）：新增 5 款：com.tencent.mm、com.eg.android.AlipayGphone、cn.com.yunma.school.app、com.xunmeng.pinduoduo、com.ximalaya.ting.android；跳过 9 款（已有同名规则组，不覆盖）——可在订阅页查看或删除
- [12-18 21:48:24]ℹ️ 🛡️ 豆瓣开屏误触治理（#2237）：上游订阅坐标点击组已默认停用，官方安全规则（文本/控件面，无坐标）已合入本地订阅——需要坐标兜底可在订阅页按应用重开
- [12-18 21:48:24]ℹ️ 📦 豆瓣开屏规则已升级至 v6（#2921 跳不过根治）：合入 667 结构化跳过钮 + 坐标级联自愈（首点不中按 0.125/0.135/0.17/0.20 链式补点，宽屏剔除 0.10 误触档）+ 点击时长加固（≥150ms 防短手势不注册），安全文本/控件面原样保留——可在订阅页查看或停用
- [12-18 21:48:24]ℹ️ 📦 豆瓣开屏规则已升级至 v7（#3018/#2986 误触根治）：盲坐标级联已全量剪除（点进广告根治——宁可不跳绝不点进广告），保留安全点击/结构化跳过钮/互动广告标记三层——可在订阅页查看或停用
- [12-18 21:48:24]ℹ️ 🛡️ 微信朋友圈误触治理（#2302）：上游订阅朋友圈规则组已默认停用（头像启发式坐标 + 任意页返回键 = 误触源），官方精准版已合入本地订阅（默认关：文字/结构点击 + 隐藏广告标记坐标限 3 次 + 返回键只救广告落地页）——需要朋友圈广告跳过的请在订阅页开启官方组
- [12-18 21:48:24]ℹ️ 🛡️ 拼多多 back 误触治理（#2804）：上游订阅弹窗广告规则组已默认停用（返回键动作挂在首页主框架上——点个人中心被弹回首页的误触源），官方安全版已合入本地订阅（只点结构关闭钮，绝不按返回键）——需要弹窗跳过的请在订阅页开启安全版组
- [12-18 21:48:24]ℹ️ 📦 微信朋友圈广告规则已默认开启（v13 批次，#3030/#2969/#2967 修复）：精准点击 + 隐藏广告标记坐标限 3 次 + 返回键只救广告落地页（误触红线原样）——不想跳朋友圈广告可在订阅规则页停用本组
- [12-18 21:48:34]ℹ️ ✅ 全局规则组审计：3 组启用、全局规则 5 条——开屏广告-全局链路健康（普通应用由全局组兜底命中）
- [12-18 21:48:35]ℹ️ ⚙️ 触发提示小气泡 → 开
- [12-18 21:48:36]ℹ️ ⚙️ 触发提示小气泡 → 关
- [12-18 21:48:45]ℹ️ ⚙️ 触发提示小气泡 → 开
- [12-18 21:48:49]ℹ️ ⚙️ 经典提示样式 → 开
- [12-18 21:49:02]ℹ️ 🧭 应用暂无规则（com.huawei.intelligent）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-18 21:49:07]ℹ️ 🧭 应用暂无规则（com.huawei.systemmanager）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-18 21:49:25]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-18 21:50:05]ℹ️ ❓ 规则未命中（com.example.shizukukeypad）：71 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×60 · node_unavailable×10 · query_child_unavailable×1 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.example.shizukukeypad.MainActivity","windowStartMs":1797601796337,"scans":71,"statuses":{"not_matched":60,"node_unavailable":10,"query_child_…
- [12-18 21:50:13]ℹ️ ❓ 规则未命中（com.example.shizukukeypad）：175 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×170 · node_unavailable×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.example.shizukukeypad.MainActivity","windowStartMs":1797601805883,"scans":175,"statuses":{"not_matched":170,"node_unavailable":5},"groups":["…
- [12-18 21:50:16]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.example.shizukukeypad）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-18 21:51:03]ℹ️ 🧭 应用暂无规则（com.android.permissioncontroller）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-18 21:51:03]ℹ️ 🧱 规则未参与评估（com.android.permissioncontroller）：已停用组[权限提示-定位权限/权限提示-vivo-指定媒体内容] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["权限提示-定位权限","权限提示-vivo-指定媒体内容"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-18 21:51:16]ℹ️ 🧭 应用暂无规则（hello.litiaotiao.app）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-18 21:51:48]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-18 21:51:51]⚠️ ⚠️ 无障碍服务已断开（切换自动化模式）
- [12-18 21:51:51]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakServicePrivileged）· 引擎开始监听 
- [12-18 21:52:11]⚠️ ⚠️ 无障碍服务已断开（切换自动化模式）
- [12-18 21:52:11]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-18 21:52:11]⚠️ ⚠️ 无障碍服务已断开（切换自动化模式）
- [12-18 21:52:11]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakServicePrivileged）· 引擎开始监听 
- [12-18 21:52:30]ℹ️ ⚙️ statusService → 开
- [12-18 21:52:55]ℹ️ 🧭 应用暂无规则（com.tencent.wetype）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-18 21:56:11]ℹ️ 🧱 规则未参与评估（com.tencent.android.qqdownloader）：当前页面(KRCommonActivity)不适用规则 1 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":[],"versionFilteredRules":0,"activityFilteredRules":1}
- [12-18 21:56:32]ℹ️ 🧭 应用暂无规则（com.huawei.gameassistant）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-18 21:56:41]ℹ️ ❓ 规则未命中（com.meta.box）：9 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×9 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.meta.box.ui.main.MainActivity","windowStartMs":1797602193437,"scans":9,"statuses":{"not_matched":9},"groups":["订阅667·开屏广告-全局","订阅667·更新提示-全局"…
- [12-18 21:56:49]ℹ️ ❓ 规则未命中（com.meta.box）：34 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×28 · query_child_unavailable×3 · node_unavailable×3 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.meta.box.ui.main.MainActivity","windowStartMs":1797602201820,"scans":34,"statuses":{"not_matched":28,"query_child_unavailable":3,"node_unavai…
- [12-18 21:56:52]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.meta.box）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-18 21:57:13]ℹ️ ⚡ 执行动作（哔哩哔哩概念 · 更新提示-全局 · 规则）：clickNode · 成功 · 检出:/event/fresh/78ms {"kind":"action_performed","message":"⚡ 执行动作（哔哩哔哩概念 · 更新提示-全局 · 规则）：clickNode · 成功 · 检出:/event/fresh/78ms","actionType":"clickNode","result":true,"durationMs":1…
- [12-18 21:57:14]⚠️ 🔁 点击后广告疑似仍在（com.bilibili.app.blue · 更新提示-全局 · 规则）：成功点击后 1s 内规则仍持续命中评估 3 轮 · E1-4f5b8 ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-18 21:57:19]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.bilibili.app.blue）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-18 21:58:38]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.bilibili.app.blue）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-18 21:58:39]ℹ️ ❔ 跳过结果未确认（com.bilibili.app.blue · 更新提示-全局 · 规则）：观察窗内无后续评估证据（页面可能已切换但无规则活动）· E1-4f5b8 {"eventId":"E1-4f5b8","appId":"com.bilibili.app.blue","activityId":"tv.danmaku.bili.MainActivityV2","groupName":"更新提示-全局","ruleName":"","evidence":"none","succe…
- [12-18 21:58:48]ℹ️ ❓ 规则未命中（com.bilibili.app.blue）：126 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×116 · node_unavailable×10 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.bilibili.ship.theseus.detail.UnitedBizDetailsActivity","windowStartMs":1797602319818,"scans":126,"statuses":{"not_matched":116,"node_unavaila…
- [12-18 21:59:02]ℹ️ ⏸ 防护已暂停（暂停期间不匹配不点击）
- [12-18 21:59:04]ℹ️ 🧭 应用暂无规则（com.huawei.intelligent）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-18 21:59:04]ℹ️ ⏸️ 扫描未执行（matching_disabled）——引擎闸门拦截，广告不会被处理
- [12-18 22:00:05]ℹ️ ⏸️ 扫描未执行（matching_disabled）——引擎闸门拦截，广告不会被处理
- [12-18 22:01:10]ℹ️ ⏸️ 扫描未执行（matching_disabled）——引擎闸门拦截，广告不会被处理
- [12-18 22:01:17]ℹ️ 🧭 应用暂无规则（com.huawei.systemmanager）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-18 22:01:24]ℹ️ 🧱 规则未参与评估（com.rosan.installer.x.revived）：当前页面(SettingsActivity)不适用规则 1 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":[],"versionFilteredRules":0,"activityFilteredRules":1}
- [12-18 22:02:12]ℹ️ ⏸️ 扫描未执行（matching_disabled）——引擎闸门拦截，广告不会被处理
- [12-18 22:02:25]ℹ️ ▶ 防护已恢复（匹配+点击全开）
- [12-18 22:02:47]ℹ️ 🧭 应用暂无规则（com.android.permissioncontroller）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-18 22:02:47]ℹ️ 🧱 规则未参与评估（com.android.permissioncontroller）：已停用组[权限提示-定位权限/权限提示-vivo-指定媒体内容] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["权限提示-定位权限","权限提示-vivo-指定媒体内容"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-18 22:02:58]ℹ️ ❓ 规则未命中（com.farplace.qingzhuo）：96 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×90 · node_unavailable×4 · query_child_unavailable×2 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.farplace.qingzhuo.views.SplashActivity","windowStartMs":1797602569807,"scans":96,"statuses":{"not_matched":90,"node_unavailable":4,"query_chi…
- [12-18 22:02:59]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.farplace.qingzhuo）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-18 22:03:11]ℹ️ ❓ 规则未命中（com.farplace.qingzhuo）：20 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×10 · node_unavailable×5 · MatchTimeout×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.farplace.qingzhuo.views.MainActivity","windowStartMs":1797602578213,"scans":20,"statuses":{"not_matched":10,"node_unavailable":5,"MatchTimeou…
- [12-18 22:03:19]ℹ️ ❓ 规则未命中（com.farplace.qingzhuo）：15 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×15 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.farplace.qingzhuo.views.MainActivity","windowStartMs":1797602591490,"scans":15,"statuses":{"not_matched":15},"groups":["订阅667·开屏广告-全局","订阅667…
- [12-18 22:03:26]ℹ️ 🧱 规则未参与评估（com.huawei.appmarket）：已停用组[更新提示/权限提示-通知权限] · 当前页面(AppUpdateActivity)不适用规则 5 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["更新提示","权限提示-通知权限"],"versionFilteredRules":0,"activityFilteredRules":5}
- [12-18 22:03:28]ℹ️ ⚡ 执行动作（华为应用市场 · 功能类-应用更新页面-点击[查看更多] · 规则）：clickNode · 成功 · 检出:/root/fresh/1ms {"kind":"action_performed","message":"⚡ 执行动作（华为应用市场 · 功能类-应用更新页面-点击[查看更多] · 规则）：clickNode · 成功 · 检出:/root/fresh/1ms","actionType":"clickNode","result":true,"dur…
- [12-18 22:03:28]⚠️ 🔁 点击后广告疑似仍在（com.huawei.appmarket · 功能类-应用更新页面-点击[查看更多] · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E2-4n6n6 ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-18 22:03:37]ℹ️ ❔ 跳过结果未确认（com.huawei.appmarket · 功能类-应用更新页面-点击[查看更多] · 规则）：观察窗内无后续评估证据（页面可能已切换但无规则活动）· E2-4n6n6 {"eventId":"E2-4n6n6","appId":"com.huawei.appmarket","activityId":"com.huawei.appmarket.service.appmgr.view.activity.AppUpdateActivity","groupName":"功能类-应用更新页面-…
- [12-18 22:04:00]ℹ️ ❓ 规则未命中（com.farplace.qingzhuo）：95 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×82 · node_unavailable×13 · 样本[规则1] ——上传日志可帮我们补规则 {"activityId":"com.farplace.qingzhuo.views.MainActivity","windowStartMs":1797602632277,"scans":95,"statuses":{"not_matched":82,"node_unavailable":13},"groups":[…
- [12-18 22:04:01]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.farplace.qingzhuo）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-18 22:05:11]ℹ️ ❓ 规则未命中（com.farplace.qingzhuo）：15 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×10 · MatchTimeout×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.farplace.qingzhuo.views.MainActivity","windowStartMs":1797602640292,"scans":15,"statuses":{"not_matched":10,"MatchTimeout":5},"groups":["订阅66…
- [12-18 22:05:32]ℹ️ ❓ 规则未命中（com.farplace.qingzhuo）：37 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×37 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.farplace.qingzhuo.views.MainActivity","windowStartMs":1797602711697,"scans":37,"statuses":{"not_matched":37},"groups":["订阅667·开屏广告-全局","订阅667…
- [12-18 22:06:48]ℹ️ ❓ 规则未命中（com.farplace.qingzhuo）：27 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×27 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.farplace.qingzhuo.views.MainActivity","windowStartMs":1797602732915,"scans":27,"statuses":{"not_matched":27},"groups":["订阅667·开屏广告-全局","订阅667…
- [12-18 22:07:04]ℹ️ ❓ 规则未命中（com.farplace.qingzhuo）：90 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×76 · query_child_unavailable×2 · node_unavailable×12 · 样本[规则1] ——上传日志可帮我们补规则 {"activityId":"com.farplace.qingzhuo.views.SplashActivity","windowStartMs":1797602816423,"scans":90,"statuses":{"not_matched":76,"query_child_unavailable":2,"no…
- [12-18 22:07:05]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.farplace.qingzhuo）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-18 22:07:58]ℹ️ ❓ 规则未命中（com.farplace.qingzhuo）：14 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×8 · MatchTimeout×6 · 样本[规则1] ——上传日志可帮我们补规则 {"activityId":"com.farplace.qingzhuo.views.MainActivity","windowStartMs":1797602824459,"scans":14,"statuses":{"not_matched":8,"MatchTimeout":6},"groups":["订阅667…
- [12-18 22:08:06]ℹ️ ❓ 规则未命中（com.farplace.qingzhuo）：136 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×122 · node_unavailable×14 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.farplace.qingzhuo.views.MainActivity","windowStartMs":1797602878072,"scans":136,"statuses":{"not_matched":122,"node_unavailable":14},"groups"…
- [12-18 22:08:09]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.farplace.qingzhuo）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-18 22:08:27]ℹ️ ❓ 规则未命中（com.huawei.appmarket）：3 轮评估未命中 · 组[订阅667·开屏广告 / 订阅667·功能类-应用更新页面-点击[查看更多] / 订阅667·功能类-关闭自动更新提示] · MatchTimeout×1 · ActionLimitReached×1 · not_matched×1 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.huawei.appmarket.service.appmgr.view.activity.AppUpdateActivity","windowStartMs":1797602620587,"scans":3,"statuses":{"MatchTimeout":1,"Action…
- [12-18 22:08:41]ℹ️ ⚙️ 后台隐藏 → 开
- [12-18 22:08:53]ℹ️ ❓ 规则未命中（com.hamondev.shevery）：33 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×33 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"moe.shizuku.manager.authorization.RequestPermissionActivity","windowStartMs":1797601929110,"scans":33,"statuses":{"not_matched":33},"groups":["订阅…
- [12-18 22:09:02]ℹ️ ❓ 规则未命中（com.hamondev.shevery）：163 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · node_unavailable×5 · query_child_unavailable×10 · not_matched×148 ——上传日志可帮我们补规则 {"activityId":"moe.shizuku.manager.accessibility.AccessibilityManagerActivity","windowStartMs":1797602933909,"scans":163,"statuses":{"node_unavailable":5,"query…
- [12-18 22:09:04]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.hamondev.shevery）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-18 22:09:05]ℹ️ 🧭 应用暂无规则（com.huawei.intelligent）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-18 22:09:24]ℹ️ ❓ 规则未命中（com.yunpan.appmanage）：62 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×62 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.yunpan.appmanage.ui.ActivityHome","windowStartMs":1797602956285,"scans":62,"statuses":{"not_matched":62},"groups":["订阅667·开屏广告-全局","订阅667·更新提…
- [12-18 22:09:32]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.yunpan.appmanage）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-18 22:09:37]ℹ️ 🧭 应用暂无规则（com.tencent.wetype）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-18 22:10:04]ℹ️ ❓ 规则未命中（com.hamondev.shevery）：30 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · node_unavailable×5 · not_matched×20 · MatchTimeout×5 ——上传日志可帮我们补规则 {"activityId":"moe.shizuku.manager.management.ApplicationManagementActivity","windowStartMs":1797602942126,"scans":30,"statuses":{"node_unavailable":5,"not_matc…
- [12-18 22:10:07]ℹ️ 🧭 应用暂无规则（moe.shizuku.privileged.api）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-18 22:10:46]ℹ️ ❓ 规则未命中（com.bilibili.app.blue）：25 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · node_unavailable×5 · not_matched×15 · MatchTimeout×5 ——上传日志可帮我们补规则 {"activityId":"tv.danmaku.bili.MainActivityV2","windowStartMs":1797602328013,"scans":25,"statuses":{"node_unavailable":5,"not_matched":15,"MatchTimeout":5},"gro…
- [12-18 22:10:52]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.bilibili.app.blue）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-18 22:11:18]ℹ️ ❓ 规则未命中（com.bilibili.app.blue）：50 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×32 · node_unavailable×9 · MatchTimeout×9 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"tv.danmaku.bili.MainActivityV2","windowStartMs":1797603046271,"scans":50,"statuses":{"not_matched":32,"node_unavailable":9,"MatchTimeout":9},"gro…
- [12-18 22:11:26]ℹ️ ❓ 规则未命中（com.bilibili.app.blue）：133 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×133 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.bilibili.video.story.StoryVideoActivity","windowStartMs":1797603078890,"scans":133,"statuses":{"not_matched":133},"groups":["订阅667·开屏广告-全局","…
- [12-18 22:12:10]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.bilibili.app.blue）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-18 22:13:22]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.bilibili.app.blue）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-18 22:13:42]ℹ️ ❓ 规则未命中（com.bilibili.app.blue）：32 轮评估未命中 · 组[订阅667·更新提示-全局 / 订阅667·青少年模式-全局 / 订阅667·开屏广告-全局] · not_matched×23 · MatchTimeout×9 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"tv.danmaku.bili.MainActivityV2","windowStartMs":1797603086906,"scans":32,"statuses":{"not_matched":23,"MatchTimeout":9},"groups":["订阅667·更新提示-全局"…
- [12-18 22:14:22]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.bilibili.app.blue）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-18 22:15:24]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.bilibili.app.blue）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-18 22:16:20]ℹ️ ❓ 规则未命中（com.bilibili.app.blue）：25 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · query_child_unavailable×3 · not_matched×17 · MatchTimeout×5 · 样本[规则2] ——上传日志可帮我们补规则 {"activityId":"com.bilibili.video.story.StoryVideoActivity","windowStartMs":1797603230757,"scans":25,"statuses":{"query_child_unavailable":3,"not_matched":17,"M…
- [12-18 22:16:28]ℹ️ ❓ 规则未命中（com.bilibili.app.blue）：157 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×142 · node_unavailable×15 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.bilibili.video.story.StoryVideoActivity","windowStartMs":1797603380431,"scans":157,"statuses":{"not_matched":142,"node_unavailable":15},"grou…
- [12-18 22:16:30]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.bilibili.app.blue）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-18 22:17:33]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.bilibili.app.blue）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-18 22:18:23]ℹ️ ❓ 规则未命中（com.example.shizukukeypad）：28 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×18 · node_unavailable×5 · MatchTimeout×5 · 样本[规则2] ——上传日志可帮我们补规则 {"activityId":"com.example.shizukukeypad.MainActivity","windowStartMs":1797601813884,"scans":28,"statuses":{"not_matched":18,"node_unavailable":5,"MatchTimeout"…
- [12-18 22:18:23]ℹ️ ❓ 规则未命中（cn.litiaotiao.app）：55 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×50 · node_unavailable×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.litiaotiao.app.MainActivity","windowStartMs":1797601872990,"scans":55,"statuses":{"not_matched":50,"node_unavailable":5},"groups":["订阅667·开屏广…
- [12-18 22:18:23]ℹ️ ❓ 规则未命中（com.hamondev.shevery）：101 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×101 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"moe.shizuku.manager.MainActivity","windowStartMs":1797603004789,"scans":101,"statuses":{"not_matched":101},"groups":["订阅667·开屏广告-全局","订阅667·更新提示-…
- [12-18 22:18:23]ℹ️ ❓ 规则未命中（com.tencent.android.qqdownloader）：17 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局 / 订阅667·全屏广告-签到弹窗] · query_child_unavailable×5 · not_matched×12 · 样本[规则2] ——上传日志可帮我们补规则 {"activityId":"com.tencent.assistantv2.kuikly.activity.KRCommonActivity","windowStartMs":1797602173200,"scans":17,"statuses":{"query_child_unavailable":5,"not_m…
- [12-18 22:18:23]ℹ️ ❓ 规则未命中（com.meta.box）：19 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×3 · node_unavailable×6 · query_child_unavailable×1 · MatchTimeout×9 · 样本[规则1] ——上传日志可帮我们补规则 {"activityId":"com.meta.box.ui.main.MainActivity","windowStartMs":1797602209971,"scans":19,"statuses":{"not_matched":3,"node_unavailable":6,"query_child_unavail…
- [12-18 22:18:23]ℹ️ ❓ 规则未命中（com.bilibili.app.blue）：40 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×33 · query_child_unavailable×2 · MatchTimeout×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.bilibili.video.story.StoryVideoActivity","windowStartMs":1797603388510,"scans":40,"statuses":{"not_matched":33,"query_child_unavailable":2,"M…
- [12-18 22:18:23]ℹ️ ❓ 规则未命中（com.farplace.qingzhuo）：30 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · node_unavailable×5 · not_matched×20 · MatchTimeout×5 ——上传日志可帮我们补规则 {"activityId":"com.farplace.qingzhuo.views.MainActivity","windowStartMs":1797602886263,"scans":30,"statuses":{"node_unavailable":5,"not_matched":20,"MatchTimeou…
- [12-18 22:18:23]ℹ️ ❓ 规则未命中（com.huawei.appmarket）：96 轮评估未命中 · 组[订阅667·开屏广告 / 订阅667·功能类-应用更新页面-点击[查看更多] / 订阅667·功能类-关闭自动更新提示] · not_matched×93 · node_unavailable×3 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.huawei.appmarket.service.appmgr.view.activity.AppUpdateActivity","windowStartMs":1797602907922,"scans":96,"statuses":{"not_matched":93,"node_…
- [12-18 22:18:23]ℹ️ ❓ 规则未命中（com.yunpan.appmanage）：117 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×93 · node_unavailable×13 · MatchTimeout×11 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.yunpan.appmanage.ui.ActivityHome","windowStartMs":1797602964581,"scans":117,"statuses":{"not_matched":93,"node_unavailable":13,"MatchTimeout"…

## 4. 异常与失败
- [12-18 21:51:51] ⚠️ 无障碍服务已断开（切换自动化模式）
- [12-18 21:52:11] ⚠️ 无障碍服务已断开（切换自动化模式）
- [12-18 21:52:11] ⚠️ 无障碍服务已断开（切换自动化模式）
- [12-18 21:57:14] 🔁 点击后广告疑似仍在（com.bilibili.app.blue · 更新提示-全局 · 规则）：成功点击后 1s 内规则仍持续命中评估 3 轮 · E1-4f5b8 ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-18 22:03:28] 🔁 点击后广告疑似仍在（com.huawei.appmarket · 功能类-应用更新页面-点击[查看更多] · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E2-4n6n6 ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- 上次崩溃堆栈: 无

## 5. 统计摘要
- 详细窗口(120 条内): 执行动作 2 · 动作失败 0 · 匹配未命中汇总 35 · 记录共 120 条
- 失败原因链: 规则未参与评估 10 · 点击后广告疑似仍在 2 · 引擎闸门拦截 21
- 跳过结果链: 已确认广告消失 0 · 结果未确认 2（eventId 关联动作行）
- 匹配性能窗口(最近样本): 事件→动作 1/1(n=2) · 事件→首扫 214/1784(n=64) · 动作API耗时 147/147(n=2)（p50/p95, ms）
- 检出通道窗口: 命中 n=2〔event 1 · root 1〕｜地板补偿派发 518 次
- 应用触发榜: 华为应用市场(com.huawei.appmarket) 1 次（动作执行口径，非确认跳过）
- 应用触发榜: 哔哩哔哩概念(com.bilibili.a