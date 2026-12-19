<!-- skip-ad-record:{"schema":2,"type":"engine-log","device":"cabfe6fa","model":"Redmi M098FE","android":"17","sdk":37,"ver":"2.1.47","code":97900,"ch":"72小时自动","at":"2026-12-19T23:31:16Z"} -->

## 0. 批次历史（本设备上传事务日志，最近 1 次）
| 时间 | 版本 | 动作 | 确认消失 | 未命中 | 失败 |
|---|---|---|---|---|---|
| 2026-12-20 07:31 | v2.1.47 | 0 | 0 | 22 | 0 |

## 1. 基本环境
- 应用: 开屏卫士 v2.1.47 (97900) · 通道 gkd
- 设备: Redmi M098FE (songyuan), Android 17 (SDK 37)
- 上传设备号: cabfe6fa（安装内稳定随机标识，用于日志归并关联，非硬件标识）
- 引擎状态: 无障碍服务运行中
- 上传时前台应用: 
- 进程本次启动: 无障碍事件 1575 · 规则扫描 908 · 拦截总数(累计) 0
- 上传通道: 72小时自动
- 能耗估算: 999 µWh（事件 1575×0.22 + 扫描 908×0.72，系数估算非实测）

## 2. 最新触发记录（最多 30 条）
（暂无触发记录：引擎尚未成功执行任何规则——结合第 3 节匹配未命中汇总可定位原因）

## 3. 详细执行记录（引擎日志最近 120 条，时间正序；表内保留最近 1200 条）
- [12-20 06:59:50]⚠️ 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := false，与首页「暂停防护」按钮语义一致）
- [12-20 06:59:50]ℹ️ 🧩 内嵌订阅已启用：id667的GKD订阅🚀（id=667 · 1014 款应用）
- [12-20 06:59:50]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-20 06:59:50]ℹ️ 📦 厂商预装应用补充规则已合入本地订阅（批次 v13）：新增 14 款：com.hihonor.cloudmusic、com.hihonor.youku.video、com.hihonor.health、cn.longniu.pages、com.chuange.youjia、com.yxl.medicinemanager、com.zhaopin.social、com.douban.frodo、c
- [12-20 06:59:50]ℹ️ 🛡️ 豆瓣开屏误触治理（#2237）：上游订阅坐标点击组已默认停用，官方安全规则（文本/控件面，无坐标）已合入本地订阅——需要坐标兜底可在订阅页按应用重开
- [12-20 06:59:50]ℹ️ 🛡️ 微信朋友圈误触治理（#2302）：上游订阅朋友圈规则组已默认停用（头像启发式坐标 + 任意页返回键 = 误触源），官方精准版已合入本地订阅（默认关：文字/结构点击 + 隐藏广告标记坐标限 3 次 + 返回键只救广告落地页）——需要朋友圈广告跳过的请在订阅页开启官方组
- [12-20 06:59:50]ℹ️ 🛡️ 拼多多 back 误触治理（#2804）：上游订阅弹窗广告规则组已默认停用（返回键动作挂在首页主框架上——点个人中心被弹回首页的误触源），官方安全版已合入本地订阅（只点结构关闭钮，绝不按返回键）——需要弹窗跳过的请在订阅页开启安全版组
- [12-20 06:59:52]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-20 07:14:00]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-20 07:14:00]ℹ️ ✅ 全局规则组审计：3 组启用、全局规则 4 条——开屏广告-全局链路健康（普通应用由全局组兜底命中）
- [12-20 07:14:00]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-20 07:14:00]ℹ️ ⏸️ 扫描未执行（matching_disabled）——引擎闸门拦截，广告不会被处理
- [12-20 07:14:00]⚠️ 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := true，与首页「暂停防护」按钮语义一致）
- [12-20 07:14:08]ℹ️ 🧭 应用暂无规则（com.miui.personalassistant）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-20 07:14:27]⚠️ ⚠️ 订阅更新失败（id=667）：SubscriptionUpdateUrlRequestFailed · 源：https://gcore.jsdelivr.net/gh/Lin-arm/GKD_subscription@main/dist/gkd.json5
- [12-20 07:14:39]ℹ️ 🧱 规则未参与评估（com.tencent.mm）：已停用组[分段广告-朋友圈广告/功能类-微信设备快捷登录/功能类-自动授权登录 等45组] · 当前页面(LauncherUI)不适用规则 17 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-朋友圈广告","功能类-微信设备快捷登录","功能类-自动授权登录","功能类-微信读书网页版扫码登录自动授权","功能类-自动领取红包","功能类-自动[关闭]已抢完的红包","功能类-自动[选中]发送原图","功能类-…
- [12-20 07:14:44]ℹ️ 🧱 规则未参与评估（com.jingdong.app.mall）：已停用组[局部广告-购物车页面砸金蛋/局部广告-悬浮广告/权限提示-通知权限 等14组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["局部广告-购物车页面砸金蛋","局部广告-悬浮广告","权限提示-通知权限","全屏广告-弹窗广告","局部广告-横幅广告","功能类-京东账号登录授权","局部广告-支付页面产品推荐","全屏广告-购物车页面支付成功弹窗广告","…
- [12-20 07:14:53]ℹ️ ❓ 规则未命中（com.jingdong.app.mall）：60 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×56 · query_child_unavailable×4 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.jingdong.app.mall.MainFrameActivity","windowStartMs":1797722084756,"scans":60,"statuses":{"not_matched":56,"query_child_unavailable":4},"grou…
- [12-20 07:14:54]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.jingdong.app.mall）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-20 07:15:02]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-20 07:15:02]ℹ️ 🧭 应用暂无规则（miui.systemui.plugin）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-20 07:15:26]ℹ️ 🧭 应用暂无规则（com.milink.service）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-20 07:15:32]ℹ️ 🧭 应用暂无规则（com.miui.securitycenter）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-20 07:15:32]ℹ️ 🧱 规则未参与评估（com.miui.securitycenter）：已停用组[功能类-USB安装应用,自动点击[继续安装]/功能类-禁止获取定位/功能类-使用返回退出时直接点击[退出] 等10组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-USB安装应用,自动点击[继续安装]","功能类-禁止获取定位","功能类-使用返回退出时直接点击[退出]","功能类-电量已低于20%","功能类-高敏感权限自动确定","功能类-应用信息页-自启动提示","功能类-自动允…
- [12-20 07:15:46]ℹ️ 🧱 规则未参与评估（com.sankuai.meituan）：已停用组[更新提示/全屏广告-弹窗广告/评价提示-订单调查弹窗 等11组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["更新提示","全屏广告-弹窗广告","评价提示-订单调查弹窗","局部广告-悬浮广告","权限提示-定位权限","权限提示-通知权限","全屏广告-新人返场特惠","全屏广告-视频页弹窗广告","功能类-付款后自动点击完成","局部…
- [12-20 07:15:52]ℹ️ 🧱 规则未参与评估（com.taobao.taobao）：已停用组[全屏广告-弹窗广告/局部广告-横幅广告/局部广告-悬浮广告 等17组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告-弹窗广告","局部广告-横幅广告","局部广告-悬浮广告","权限提示-通知权限","功能类-各级页面添加到首页弹窗","更新提示","功能类-关闭小额免密支付","功能类-将小组件添加到手机桌面","权限提示-悬浮窗权限…
- [12-20 07:16:01]ℹ️ ❓ 规则未命中（com.taobao.taobao）：75 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×75 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.taobao.tao.welcome.Welcome","windowStartMs":1797722152498,"scans":75,"statuses":{"not_matched":75},"groups":["订阅667·开屏广告"],"sampleRule":"规则0"…
- [12-20 07:16:02]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.taobao.taobao）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-20 07:16:18]ℹ️ ❓ 规则未命中（com.taobao.taobao）：5 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.taobao.tao.welcome.Welcome","windowStartMs":1797722161781,"scans":5,"statuses":{"not_matched":5},"groups":["订阅667·开屏广告"],"sampleRule":"规则0","…
- [12-20 07:16:52]ℹ️ ❓ 规则未命中（com.tencent.mm）：283 轮评估未命中 · 组[订阅667·开屏广告-微信小程序 / 本地·分段广告-朋友圈广告 / 本地·全屏广告-小程序插屏广告 / 本地·全屏广告-小程序激励视频] · not_matched×245 · PrerequisitePending×29 · node_unavailable×9 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.tencent.mm.plugin.appbrand.ui.AppBrandUI00","windowStartMs":1797722204738,"scans":283,"statuses":{"not_matched":245,"PrerequisitePending":29,…
- [12-20 07:17:00]ℹ️ ❓ 规则未命中（com.tencent.mm）：280 轮评估未命中 · 组[订阅667·开屏广告-微信小程序 / 本地·分段广告-朋友圈广告 / 本地·全屏广告-小程序插屏广告 / 本地·全屏广告-小程序激励视频] · not_matched×198 · PrerequisitePending×28 · MatchTimeout×40 · node_unavailable×14 · 样本[规则0 {"activityId":"com.tencent.mm.plugin.appbrand.ui.AppBrandUI00","windowStartMs":1797722212797,"scans":280,"statuses":{"not_matched":198,"PrerequisitePending":28,…
- [12-20 07:17:09]ℹ️ ❓ 规则未命中（com.tencent.mm）：240 轮评估未命中 · 组[订阅667·开屏广告-微信小程序 / 本地·分段广告-朋友圈广告 / 本地·全屏广告-小程序插屏广告 / 本地·全屏广告-小程序激励视频] · MatchTimeout×48 · PrerequisitePending×24 · not_matched×133 · node_unavailable×35 · 样本[①点击 {"activityId":"com.tencent.mm.plugin.appbrand.ui.AppBrandUI00","windowStartMs":1797722220810,"scans":240,"statuses":{"MatchTimeout":48,"PrerequisitePending":24,…
- [12-20 07:17:17]ℹ️ ❓ 规则未命中（com.tencent.mm）：217 轮评估未命中 · 组[订阅667·开屏广告-微信小程序 / 本地·分段广告-朋友圈广告 / 本地·全屏广告-小程序插屏广告 / 本地·全屏广告-小程序激励视频] · MatchTimeout×64 · PrerequisitePending×22 · node_unavailable×14 · not_matched×117 ——上传日志可帮 {"activityId":"com.tencent.mm.plugin.appbrand.ui.AppBrandUI00","windowStartMs":1797722229146,"scans":217,"statuses":{"MatchTimeout":64,"PrerequisitePending":22,…
- [12-20 07:17:26]ℹ️ ❓ 规则未命中（com.tencent.mm）：140 轮评估未命中 · 组[订阅667·开屏广告-微信小程序 / 本地·分段广告-朋友圈广告 / 本地·全屏广告-小程序插屏广告 / 本地·全屏广告-小程序激励视频] · MatchTimeout×84 · PrerequisitePending×14 · not_matched×42 · 样本[①点击[关闭广告]] ——上传日志可帮我们补规则 {"activityId":"com.tencent.mm.plugin.appbrand.ui.AppBrandUI00","windowStartMs":1797722237855,"scans":140,"statuses":{"MatchTimeout":84,"PrerequisitePending":14,…
- [12-20 07:17:34]ℹ️ ❓ 规则未命中（com.tencent.mm）：80 轮评估未命中 · 组[订阅667·开屏广告-微信小程序 / 本地·分段广告-朋友圈广告 / 本地·全屏广告-小程序插屏广告 / 本地·全屏广告-小程序激励视频] · MatchTimeout×48 · PrerequisitePending×8 · not_matched×24 · 样本[①点击[关闭广告]] ——上传日志可帮我们补规则 {"activityId":"com.tencent.mm.plugin.appbrand.ui.AppBrandUI00","windowStartMs":1797722246804,"scans":80,"statuses":{"MatchTimeout":48,"PrerequisitePending":8,"n…
- [12-20 07:17:42]ℹ️ ❓ 规则未命中（com.tencent.mm）：50 轮评估未命中 · 组[订阅667·开屏广告-微信小程序 / 本地·分段广告-朋友圈广告 / 本地·全屏广告-小程序插屏广告 / 本地·全屏广告-小程序激励视频] · MatchTimeout×30 · PrerequisitePending×5 · not_matched×15 · 样本[①点击[关闭广告]] ——上传日志可帮我们补规则 {"activityId":"com.tencent.mm.plugin.appbrand.ui.AppBrandUI00","windowStartMs":1797722254831,"scans":50,"statuses":{"MatchTimeout":30,"PrerequisitePending":5,"n…
- [12-20 07:17:47]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.mm）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-20 07:18:27]ℹ️ ❓ 规则未命中（com.tencent.mm）：252 轮评估未命中 · 组[订阅667·开屏广告-微信小程序 / 本地·分段广告-朋友圈广告 / 本地·全屏广告-小程序插屏广告 / 本地·全屏广告-小程序激励视频] · not_matched×204 · PrerequisitePending×30 · node_unavailable×18 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.tencent.mm.plugin.appbrand.ui.AppBrandUI00","windowStartMs":1797722298943,"scans":252,"statuses":{"not_matched":204,"PrerequisitePending":30,…
- [12-20 07:18:36]ℹ️ ❓ 规则未命中（com.tencent.mm）：256 轮评估未命中 · 组[订阅667·开屏广告-微信小程序 / 本地·分段广告-朋友圈广告 / 本地·全屏广告-小程序插屏广告 / 本地·全屏广告-小程序激励视频] · not_matched×175 · PrerequisitePending×26 · MatchTimeout×48 · node_unavailable×7 · 样本[规则0] {"activityId":"com.tencent.mm.plugin.appbrand.ui.AppBrandUI00","windowStartMs":1797722307959,"scans":256,"statuses":{"not_matched":175,"PrerequisitePending":26,…
- [12-20 07:18:44]ℹ️ ❓ 规则未命中（com.tencent.mm）：170 轮评估未命中 · 组[订阅667·开屏广告-微信小程序 / 本地·分段广告-朋友圈广告 / 本地·全屏广告-小程序插屏广告 / 本地·全屏广告-小程序激励视频] · MatchTimeout×34 · PrerequisitePending×17 · node_unavailable×28 · not_matched×91 ——上传日志可帮我 {"activityId":"com.tencent.mm.plugin.appbrand.ui.AppBrandUI00","windowStartMs":1797722316276,"scans":170,"statuses":{"MatchTimeout":34,"PrerequisitePending":17,…
- [12-20 07:18:54]ℹ️ 🧱 规则未参与评估（com.phoenix.read）：已停用组[功能类-[上滑]继续看短剧/权限提示-通知权限] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-[上滑]继续看短剧","权限提示-通知权限"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-20 07:19:03]ℹ️ ❓ 规则未命中（com.phoenix.read）：163 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · query_child_unavailable×1 · not_matched×162 · 样本[规则1] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.pages.main.MainFragmentActivity","windowStartMs":1797722335001,"scans":163,"statuses":{"query_child_unavailable":1,"not_matched":…
- [12-20 07:19:05]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-20 07:20:05]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-20 07:21:05]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-20 07:21:11]ℹ️ ❓ 规则未命中（com.phoenix.read）：40 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×35 · MatchTimeout×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.pages.main.MainFragmentActivity","windowStartMs":1797722343309,"scans":40,"statuses":{"not_matched":35,"MatchTimeout":5},"groups"…
- [12-20 07:21:20]ℹ️ ❓ 规则未命中（com.phoenix.read）：156 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×156 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.component.shortvideo.impl.ShortSeriesActivity","windowStartMs":1797722471753,"scans":156,"statuses":{"not_matched":156},"groups":…
- [12-20 07:21:39]ℹ️ ❓ 规则未命中（com.phoenix.read）：30 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×21 · MatchTimeout×9 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.component.shortvideo.impl.ShortSeriesActivity","windowStartMs":1797722480235,"scans":30,"statuses":{"not_matched":21,"MatchTimeou…
- [12-20 07:22:06]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-20 07:23:07]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-20 07:24:08]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-20 07:25:08]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-20 07:26:19]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-20 07:27:19]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-20 07:28:20]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-20 07:29:23]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-20 07:30:29]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-20 07:31:16]ℹ️ ❓ 规则未命中（com.jingdong.app.mall）：8 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×8 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.jd.lib.ordercenter.taro.OrderListActivityTaro","windowStartMs":1797722093353,"scans":8,"statuses":{"not_matched":8},"groups":["订阅667·开屏广告"],"…
- [12-20 07:31:16]ℹ️ ❓ 规则未命中（com.sankuai.meituan）：24 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×24 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.meituan.android.pt.homepage.activity.MainActivity","windowStartMs":1797722146463,"scans":24,"statuses":{"not_matched":24},"groups":["订阅667·开屏…
- [12-20 07:31:16]ℹ️ ❓ 规则未命中（com.taobao.taobao）：123 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×123 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.taobao.tao.welcome.Welcome","windowStartMs":1797722178801,"scans":123,"statuses":{"not_matched":123},"groups":["订阅667·开屏广告"],"sampleRule":"规则…
- [12-20 07:31:16]ℹ️ ❓ 规则未命中（com.tencent.mm）：77 轮评估未命中 · 组[订阅667·开屏广告-微信小程序 / 本地·分段广告-朋友圈广告 / 本地·全屏广告-小程序插屏广告 / 本地·全屏广告-小程序激励视频] · not_matched×59 · query_root_unavailable×1 · PrerequisitePending×8 · node_unavailable×9 · 样 {"activityId":"com.tencent.mm.plugin.appbrand.ui.AppBrandUI00","windowStartMs":1797722324763,"scans":77,"statuses":{"not_matched":59,"query_root_unavailable":1,…
- [12-20 07:31:16]ℹ️ ❓ 规则未命中（com.phoenix.read）：1760 轮评估未命中（节流汇总：16 窗口同款 · 自 1797722499534） · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×1708 · query_child_unavailable×2 · MatchTimeout×48 · node_unavai {"activityId":"com.dragon.read.component.shortvideo.impl.ShortSeriesActivity","windowStartMs":1797722499534,"scans":1760,"statuses":{"not_matched":1708,"query_c…

## 4. 异常与失败
- [12-20 06:59:50] 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := false，与首页「暂停防护」按钮语义一致）
- [12-20 07:14:00] 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := true，与首页「暂停防护」按钮语义一致）
- [12-20 07:14:27] ⚠️ 订阅更新失败（id=667）：SubscriptionUpdateUrlRequestFailed · 源：https://gcore.jsdelivr.net/gh/Lin-arm/GKD_subscription@main/dist/gkd.json5
- 上次崩溃堆栈: 无

## 5. 统计摘要
- 详细窗口(120 条内): 执行动作 0 · 动作失败 0 · 匹配未命中汇总 22 · 记录共 62 条
- 失败原因链: 规则未参与评估 9 · 点击后广告疑似仍在 0 · 引擎闸门拦截 16
- 检出通道窗口: 地板补偿派发 805 次
- 应用触发榜: 暂无触发

## 6. 日志说明
- 采集范围: 详细引擎日志表(上限 1200 条,本次取最近 120 条) + 触发记录表(上限 500 条,本次取 30 条) + 崩溃存档(≤20 份,非删除式读取)
- 统计口径: 「进程本次启动」计数为本次进程生命周期累计;「窗口」指本次上传所取日志条数范围;能耗口径与 7.15.14 一致(系数估算,非实测)
- 失败诊断链: 规则未参与评估(停用/不兼容/版本门槛/页面不适用) · 规则未命中(含首个未命中样本) · 动作失败(细分节点不可见/拒绝点击/手势缺失) · 点击后广告疑似仍在(代理信号) · 引擎闸门拦截
- 跳过结果状态机(v8.1.1): 动作成功后 8s 观察窗内——同规则不再命中或页面切换 → splash_dismissed；无后续证据 → result_unknown；同规则再次命中 → action_no_effect 链。同一 eventId 贯穿动作行与结果行
- 性能口径: p50/p95 为最近 64 个样本的分布，事件→动作为「事件到达→动作完成」粗口径（含排队），扫描→命中为单轮扫描内首个命中耗时
- 口径说明(v8.1.8): 「执行动作/触发/累计触发」= 动作执行成功，不等于广告确认消失；只有「已确认广告消失」才是确认口径（动作行与结果行经 eventId 关联）
- 脱敏说明: 手机号/身份证/邮箱/IPv4 在提交前后双层脱敏;屏幕内容不会上传;订阅与规则数据仅含包名/类名/选择器文本
