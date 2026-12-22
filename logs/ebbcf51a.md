<!-- skip-ad-record:{"schema":2,"type":"engine-log","device":"ebbcf51a","model":"SMARTISAN DT1901A","android":"10","sdk":29,"ver":"2.1.48","code":98000,"ch":"72小时自动","at":"2026-12-22T12:07:37Z"} -->

## 0. 批次历史（本设备上传事务日志，最近 1 次）
| 时间 | 版本 | 动作 | 确认消失 | 未命中 | 失败 |
|---|---|---|---|---|---|
| 2026-12-22 20:07 | v2.1.48 | 0 | 0 | 15 | 0 |

## 1. 基本环境
- 应用: 开屏卫士 v2.1.48 (98000) · 通道 gkd
- 设备: SMARTISAN DT1901A (delta), Android 10 (SDK 29)
- 上传设备号: ebbcf51a（安装内稳定随机标识，用于日志归并关联，非硬件标识）
- 引擎状态: 无障碍服务运行中
- 上传时前台应用: 
- 进程本次启动: 无障碍事件 3252 · 规则扫描 387 · 拦截总数(累计) 0
- 上传通道: 72小时自动
- 能耗估算: 993 µWh（事件 3252×0.22 + 扫描 387×0.72，系数估算非实测）

## 2. 最新触发记录（最多 30 条）
（暂无触发记录：引擎尚未成功执行任何规则——结合第 3 节匹配未命中汇总可定位原因）

## 3. 详细执行记录（引擎日志最近 120 条，时间正序；表内保留最近 1200 条）
- [12-22 19:32:35]⚠️ 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := false，与首页「暂停防护」按钮语义一致）
- [12-22 19:32:35]ℹ️ ⏸ 防护已暂停（暂停期间不匹配不点击）
- [12-22 19:32:35]ℹ️ 🧩 内嵌订阅已启用：id667的GKD订阅🚀（id=667 · 1014 款应用）
- [12-22 19:32:35]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-22 19:32:35]ℹ️ 📦 厂商预装应用补充规则已合入本地订阅（批次 v7）：新增 10 款：com.hihonor.cloudmusic、com.hihonor.youku.video、com.hihonor.health、cn.longniu.pages、com.chuange.youjia、com.yxl.medicinemanager、com.zhaopin.social、com.douban.frodo、co
- [12-22 19:32:35]ℹ️ 🛡️ 豆瓣开屏误触治理（#2237）：上游订阅坐标点击组已默认停用，官方安全规则（文本/控件面，无坐标）已合入本地订阅——需要坐标兜底可在订阅页按应用重开
- [12-22 19:32:35]ℹ️ 🛡️ 微信朋友圈误触治理（#2302）：上游订阅朋友圈规则组已默认停用（头像启发式坐标 + 任意页返回键 = 误触源），官方精准版已合入本地订阅（默认关：文字/结构点击 + 隐藏广告标记坐标限 3 次 + 返回键只救广告落地页）——需要朋友圈广告跳过的请在订阅页开启官方组
- [12-22 19:32:36]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-22 19:32:38]ℹ️ 🔔 发现新版本 v2.1.48（顶部横幅已提示，下载见「版本」页）
- [12-22 19:32:56]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-22 19:32:56]ℹ️ ✅ 全局规则组审计：3 组启用、全局规则 4 条——开屏广告-全局链路健康（普通应用由全局组兜底命中）
- [12-22 19:32:56]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-22 19:32:56]ℹ️ ⏸️ 扫描未执行（matching_disabled）——引擎闸门拦截，广告不会被处理
- [12-22 19:33:00]⚠️ 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := true，与首页「暂停防护」按钮语义一致）
- [12-22 19:33:20]ℹ️ ⚙️ 后台隐藏 → 开
- [12-22 19:33:32]ℹ️ 🧭 应用暂无规则（com.android.recentspsp）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-22 19:33:45]ℹ️ 🧭 应用暂无规则（com.smartisanos.security）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-22 19:33:48]ℹ️ 🧭 应用暂无规则（com.android.packageinstaller）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-22 19:33:48]ℹ️ 🧱 规则未参与评估（com.android.packageinstaller）：已停用组[功能类-自动安装应用/功能类-授权本次安装/功能类-继续安装高风险应用 等9组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动安装应用","功能类-授权本次安装","功能类-继续安装高风险应用","功能类-勾选[已了解应用风险检测结果]","功能类-InstallerX自动安装","功能类-确认[未查询到此应用的 ICP 核准信息]","功能类…
- [12-22 19:33:51]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-22 19:33:51]ℹ️ 📦 厂商预装应用补充规则已合入本地订阅（批次 v13）：新增 4 款：com.eg.android.AlipayGphone、cn.com.yunma.school.app、com.xunmeng.pinduoduo、com.ximalaya.ting.android；跳过 10 款（已有同名规则组，不覆盖）——可在订阅页查看或删除
- [12-22 19:33:51]ℹ️ 🛡️ 豆瓣开屏误触治理（#2237）：上游订阅坐标点击组已默认停用，官方安全规则（文本/控件面，无坐标）已合入本地订阅——需要坐标兜底可在订阅页按应用重开
- [12-22 19:33:51]ℹ️ 📦 豆瓣开屏规则已升级至 v6（#2921 跳不过根治）：合入 667 结构化跳过钮 + 坐标级联自愈（首点不中按 0.125/0.135/0.17/0.20 链式补点，宽屏剔除 0.10 误触档）+ 点击时长加固（≥150ms 防短手势不注册），安全文本/控件面原样保留——可在订阅页查看或停用
- [12-22 19:33:51]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-22 19:33:51]ℹ️ 📦 豆瓣开屏规则已升级至 v7（#3018/#2986 误触根治）：盲坐标级联已全量剪除（点进广告根治——宁可不跳绝不点进广告），保留安全点击/结构化跳过钮/互动广告标记三层——可在订阅页查看或停用
- [12-22 19:33:51]ℹ️ 🛡️ 微信朋友圈误触治理（#2302）：上游订阅朋友圈规则组已默认停用（头像启发式坐标 + 任意页返回键 = 误触源），官方精准版已合入本地订阅（默认关：文字/结构点击 + 隐藏广告标记坐标限 3 次 + 返回键只救广告落地页）——需要朋友圈广告跳过的请在订阅页开启官方组
- [12-22 19:33:51]ℹ️ 🛡️ 拼多多 back 误触治理（#2804）：上游订阅弹窗广告规则组已默认停用（返回键动作挂在首页主框架上——点个人中心被弹回首页的误触源），官方安全版已合入本地订阅（只点结构关闭钮，绝不按返回键）——需要弹窗跳过的请在订阅页开启安全版组
- [12-22 19:33:51]ℹ️ 📦 微信小程序广告规则已升级至 v9（#2816 提速 + #2817 变体）：插屏广告命中即点（不再等 0.8 秒——恢复「开屏就跳」）+ 激励视频新增 vid 关闭钮变体——可在订阅页查看或停用
- [12-22 19:33:51]ℹ️ 📦 微信朋友圈广告规则已默认开启（v13 批次，#3030/#2969/#2967 修复）：精准点击 + 隐藏广告标记坐标限 3 次 + 返回键只救广告落地页（误触红线原样）——不想跳朋友圈广告可在订阅规则页停用本组
- [12-22 19:33:52]ℹ️ ✅ 全局规则组审计：3 组启用、全局规则 5 条——开屏广告-全局链路健康（普通应用由全局组兜底命中）
- [12-22 19:34:08]ℹ️ 🧭 应用暂无规则（com.android.recentspsp）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-22 19:34:25]ℹ️ 🧱 规则未参与评估（com.coolapk.market）：已停用组[分段广告-信息流广告/更新提示/权限提示-通知权限 等7组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-信息流广告","更新提示","权限提示-通知权限","局部广告-[大家还下载了]应用推荐","局部广告-信息流广告","功能类-自动保存原图","功能类-消息已读自动[确定]"],"versionFilteredRules…
- [12-22 19:35:43]ℹ️ 🧭 应用暂无规则（com.smartisanos.keyguard）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-22 19:35:43]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-22 19:36:50]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-22 19:38:18]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.coolapk.market）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 19:38:33]ℹ️ 🧭 应用暂无规则（com.android.browser）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-22 19:38:33]ℹ️ 🧱 规则未参与评估（com.android.browser）：已停用组[局部广告-关闭[个性推荐开启提示]/分段广告-主页信息流广告/局部广告-搜索结果页底部必应推荐卡片 等4组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["局部广告-关闭[个性推荐开启提示]","分段广告-主页信息流广告","局部广告-搜索结果页底部必应推荐卡片","分段广告-小说阅读页面广告"],"versionFilteredRules":0,"activityFilteredRu…
- [12-22 19:38:42]ℹ️ 🧭 应用暂无规则（com.android.packageinstaller）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-22 19:38:42]ℹ️ 🧱 规则未参与评估（com.android.packageinstaller）：已停用组[功能类-自动安装应用/功能类-授权本次安装/功能类-继续安装高风险应用 等9组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动安装应用","功能类-授权本次安装","功能类-继续安装高风险应用","功能类-勾选[已了解应用风险检测结果]","功能类-InstallerX自动安装","功能类-确认[未查询到此应用的 ICP 核准信息]","功能类…
- [12-22 19:39:15]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-22 19:40:22]ℹ️ 🧭 应用暂无规则（com.android.permissioncontroller）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-22 19:40:22]ℹ️ 🧱 规则未参与评估（com.android.permissioncontroller）：已停用组[权限提示-定位权限/权限提示-vivo-指定媒体内容] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["权限提示-定位权限","权限提示-vivo-指定媒体内容"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-22 19:40:35]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.waruan123.app）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 19:41:35]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.waruan123.app）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 19:42:25]ℹ️ ❓ 规则未命中（com.coolapk.market）：24 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×24 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.coolapk.market.view.webview.WebViewActivity","windowStartMs":1797939265821,"scans":24,"statuses":{"not_matched":24},"groups":["订阅667·开屏广告"],"…
- [12-22 19:42:48]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.coolapk.market）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 19:43:38]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-22 19:44:01]ℹ️ ❓ 规则未命中（com.coolapk.market）：81 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×77 · node_unavailable×4 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.coolapk.market.view.splash.SplashAdActivity","windowStartMs":1797939745600,"scans":81,"statuses":{"not_matched":77,"node_unavailable":4},"gro…
- [12-22 19:44:12]ℹ️ 🧭 应用暂无规则（com.android.recentspsp）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-22 19:44:27]ℹ️ 🧱 规则未参与评估（com.coolapk.market）：已停用组[分段广告-信息流广告/更新提示/权限提示-通知权限 等7组] · 当前页面(FeedDetailActivityV8)不适用规则 4 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-信息流广告","更新提示","权限提示-通知权限","局部广告-[大家还下载了]应用推荐","局部广告-信息流广告","功能类-自动保存原图","功能类-消息已读自动[确定]"],"versionFilteredRules…
- [12-22 19:45:36]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.coolapk.market）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 19:45:48]ℹ️ ❓ 规则未命中（com.coolapk.market）：24 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×24 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.coolapk.market.view.webview.WebViewActivity","windowStartMs":1797939841184,"scans":24,"statuses":{"not_matched":24},"groups":["订阅667·开屏广告"],"…
- [12-22 19:46:08]ℹ️ 🧭 应用暂无规则（com.smartisanos.ideapills）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-22 19:48:49]ℹ️ 🧭 应用暂无规则（com.smartisanos.keyguard）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-22 19:48:49]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-22 19:51:21]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.coolapk.market）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 19:54:59]ℹ️ 🧱 规则未参与评估（com.coolapk.market）：已停用组[分段广告-信息流广告/更新提示/权限提示-通知权限 等7组] · 当前页面(FeedDetailActivityV8)不适用规则 4 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-信息流广告","更新提示","权限提示-通知权限","局部广告-[大家还下载了]应用推荐","局部广告-信息流广告","功能类-自动保存原图","功能类-消息已读自动[确定]"],"versionFilteredRules…
- [12-22 19:55:16]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.coolapk.market）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 19:55:19]ℹ️ 🧭 应用暂无规则（com.android.browser）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-22 19:55:19]ℹ️ 🧱 规则未参与评估（com.android.browser）：已停用组[局部广告-关闭[个性推荐开启提示]/分段广告-主页信息流广告/局部广告-搜索结果页底部必应推荐卡片 等4组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["局部广告-关闭[个性推荐开启提示]","分段广告-主页信息流广告","局部广告-搜索结果页底部必应推荐卡片","分段广告-小说阅读页面广告"],"versionFilteredRules":0,"activityFilteredRu…
- [12-22 19:55:28]ℹ️ 🧭 应用暂无规则（com.android.recentspsp）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-22 19:55:50]ℹ️ ❓ 规则未命中（com.coolapk.market）：159 轮评估未命中（节流汇总：2 窗口同款 · 自 1797939948590） · 组[订阅667·开屏广告] · not_matched×155 · node_unavailable×4 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.coolapk.market.view.photo.PhotoViewV16Activity","windowStartMs":1797939948590,"scans":159,"statuses":{"not_matched":155,"node_unavailable":4}…
- [12-22 19:58:26]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-22 19:58:56]ℹ️ 🧭 应用暂无规则（com.smartisanos.keyguard）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-22 20:00:05]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.coolapk.market）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 20:01:15]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-22 20:01:23]ℹ️ 🧭 应用暂无规则（com.android.packageinstaller）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-22 20:01:24]ℹ️ 🧱 规则未参与评估（com.android.packageinstaller）：已停用组[功能类-自动安装应用/功能类-授权本次安装/功能类-继续安装高风险应用 等9组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动安装应用","功能类-授权本次安装","功能类-继续安装高风险应用","功能类-勾选[已了解应用风险检测结果]","功能类-InstallerX自动安装","功能类-确认[未查询到此应用的 ICP 核准信息]","功能类…
- [12-22 20:01:58]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-22 20:02:15]ℹ️ 🧱 规则未参与评估（com.baidu.netdisk）：已停用组[全屏广告-弹窗广告/局部广告-卡片广告/更新提示 等7组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告-弹窗广告","局部广告-卡片广告","更新提示","权限提示-通知权限","评价提示","局部广告-悬浮广告","分段广告-暂不开启自动备份"],"versionFilteredRules":0,"activityFilt…
- [12-22 20:02:23]ℹ️ ❓ 规则未命中（com.baidu.netdisk）：57 轮评估未命中 · 组[订阅667·开屏广告-全局] · not_matched×45 · node_unavailable×12 · 样本[规则0] ——上传日志可帮我们补规则 {"windowStartMs":1797940935298,"scans":57,"statuses":{"not_matched":45,"node_unavailable":12},"groups":["订阅667·开屏广告-全局"],"sampleRule":"规则0","sampleSelector":"[t…
- [12-22 20:02:25]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.baidu.netdisk）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 20:03:20]ℹ️ ❓ 规则未命中（com.baidu.netdisk）：18 轮评估未命中 · 组[订阅667·开屏广告-全局] · not_matched×11 · node_unavailable×3 · MatchTimeout×4 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.baidu.sapi2.newlogin.activity.NewLoginHalfActivity","windowStartMs":1797940943772,"scans":18,"statuses":{"not_matched":11,"node_unavailable":…
- [12-22 20:03:28]ℹ️ ❓ 规则未命中（com.baidu.netdisk）：71 轮评估未命中 · 组[订阅667·开屏广告-全局] · not_matched×69 · node_unavailable×1 · query_child_unavailable×1 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.baidu.netdisk.module.sharelink.ChainInfoActivity","windowStartMs":1797941000170,"scans":71,"statuses":{"not_matched":69,"node_unavailable":1,…
- [12-22 20:03:28]ℹ️ 🧭 应用暂无规则（com.android.permissioncontroller）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-22 20:03:28]ℹ️ 🧱 规则未参与评估（com.android.permissioncontroller）：已停用组[权限提示-定位权限/权限提示-vivo-指定媒体内容] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["权限提示-定位权限","权限提示-vivo-指定媒体内容"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-22 20:03:36]ℹ️ ❓ 规则未命中（com.baidu.netdisk）：46 轮评估未命中 · 组[订阅667·开屏广告-全局] · not_matched×40 · query_child_unavailable×1 · node_unavailable×5 · 样本[规则2] ——上传日志可帮我们补规则 {"activityId":"com.baidu.netdisk.TransferFileActivity","windowStartMs":1797941008178,"scans":46,"statuses":{"not_matched":40,"query_child_unavailable":1,"node_u…
- [12-22 20:03:40]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.baidu.netdisk）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 20:05:01]ℹ️ 🧭 应用暂无规则（top.hookvip.pro）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-22 20:05:37]ℹ️ 🧭 应用暂无规则（com.android.recentspsp）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-22 20:05:47]ℹ️ ❓ 规则未命中（com.baidu.netdisk）：30 轮评估未命中 · 组[订阅667·开屏广告-全局] · not_matched×14 · node_unavailable×10 · query_child_unavailable×1 · MatchTimeout×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.baidu.netdisk.TransferFileActivity","windowStartMs":1797941016725,"scans":30,"statuses":{"not_matched":14,"node_unavailable":10,"query_child_…
- [12-22 20:06:22]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-22 20:06:39]ℹ️ ❓ 规则未命中（com.quyuan.app）：129 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×127 · query_child_unavailable×2 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.quyuan.app.MainActivity","windowStartMs":1797939830810,"scans":129,"statuses":{"not_matched":127,"query_child_unavailable":2},"groups":["订阅66…
- [12-22 20:06:44]ℹ️ 🧱 规则未参与评估（com.coolapk.market）：已停用组[分段广告-信息流广告/更新提示/权限提示-通知权限 等7组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-信息流广告","更新提示","权限提示-通知权限","局部广告-[大家还下载了]应用推荐","局部广告-信息流广告","功能类-自动保存原图","功能类-消息已读自动[确定]"],"versionFilteredRules…
- [12-22 20:07:37]ℹ️ ❓ 规则未命中（com.coolapk.market）：528 轮评估未命中（节流汇总：9 窗口同款 · 自 1797940550710） · 组[订阅667·开屏广告] · not_matched×512 · node_unavailable×16 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.coolapk.market.view.webview.WebViewActivity","windowStartMs":1797940550710,"scans":528,"statuses":{"not_matched":512,"node_unavailable":16},"…
- [12-22 20:07:37]ℹ️ ❓ 规则未命中（com.waruan123.app）：35 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×30 · node_unavailable×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.waruan123.app.main","windowStartMs":1797939623694,"scans":35,"statuses":{"not_matched":30,"node_unavailable":5},"groups":["订阅667·开屏广告-全局","订阅…
- [12-22 20:07:37]ℹ️ ❓ 规则未命中（com.quyuan.app）：60 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×55 · node_unavailable×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.quyuan.app.MainActivity","windowStartMs":1797941199996,"scans":60,"statuses":{"not_matched":55,"node_unavailable":5},"groups":["订阅667·开屏广告-全局…
- [12-22 20:07:37]ℹ️ ❓ 规则未命中（com.baidu.netdisk）：24 轮评估未命中 · 组[订阅667·开屏广告-全局] · not_matched×24 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.baidu.netdisk.ui.preview.OpenFileDialog","windowStartMs":1797941147997,"scans":24,"statuses":{"not_matched":24},"groups":["订阅667·开屏广告-全局"],"s…
- [12-22 20:07:37]ℹ️ ❓ 规则未命中（top.hookvip.pro）：70 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×65 · node_unavailable×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"top.hookvip.pro.app.activity.SplashActivity","windowStartMs":1797941058688,"scans":70,"statuses":{"not_matched":65,"node_unavailable":5},"groups"…

## 4. 异常与失败
- [12-22 19:32:35] 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := false，与首页「暂停防护」按钮语义一致）
- [12-22 19:33:00] 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := true，与首页「暂停防护」按钮语义一致）
- 上次崩溃堆栈: 无

## 5. 统计摘要
- 详细窗口(120 条内): 执行动作 0 · 动作失败 0 · 匹配未命中汇总 15 · 记录共 90 条
- 失败原因链: 规则未参与评估 15 · 点击后广告疑似仍在 0 · 引擎闸门拦截 19
- 检出通道窗口: 地板补偿派发 1088 次
- 应用触发榜: 暂无触发

## 6. 日志说明
- 采集范围: 详细引擎日志表(上限 1200 条,本次取最近 120 条) + 触发记录表(上限 500 条,本次取 30 条) + 崩溃存档(≤20 份,非删除式读取)
- 统计口径: 「进程本次启动」计数为本次进程生命周期累计;「窗口」指本次上传所取日志条数范围;能耗口径与 7.15.14 一致(系数估算,非实测)
- 失败诊断链: 规则未参与评估(停用/不兼容/版本门槛/页面不适用) · 规则未命中(含首个未命中样本) · 动作失败(细分节点不可见/拒绝点击/手势缺失) · 点击后广告疑似仍在(代理信号) · 引擎闸门拦截
- 跳过结果状态机(v8.1.1): 动作成功后 8s 观察窗内——同规则不再命中或页面切换 → splash_dismissed；无后续证据 → result_unknown；同规则再次命中 → action_no_effect 链。同一 eventId 贯穿动作行与结果行
- 性能口径: p50/p95 为最近 64 个样本的分布，事件→动作为「事件到达→动作完成」粗口径（含排队），扫描→命中为单轮扫描内首个命中耗时
- 口径说明(v8.1.8): 「执行动作/触发/累计触发」= 动作执行成功，不等于广告确认消失；只有「已确认广告消失」才是确认口径（动作行与结果行经 eventId 关联）
- 脱敏说明: 手机号/身份证/邮箱/IPv4 在提交前后双层脱敏;屏幕内容不会上传;订阅与规则数据仅含包名/类名/选择器文本
