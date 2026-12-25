<!-- skip-ad-record:{"schema":2,"type":"engine-log","device":"d1bdfac1","model":"HONOR NLA-AN00","android":"15","sdk":35,"ver":"2.1.75","code":100700,"ch":"72小时自动","at":"2026-12-25T12:02:45Z"} -->

## 0. 批次历史（本设备上传事务日志，最近 1 次）
| 时间 | 版本 | 动作 | 确认消失 | 未命中 | 失败 |
|---|---|---|---|---|---|
| 2026-12-25 20:02 | v2.1.75 | 0 | 0 | 35 | 0 |

## 1. 基本环境
- 应用: 开屏卫士 v2.1.75 (100700) · 通道 gkd
- 设备: HONOR NLA-AN00 (HNNLA-M1), Android 15 (SDK 35)
- 上传设备号: d1bdfac1（安装内稳定随机标识，用于日志归并关联，非硬件标识）
- 引擎状态: 无障碍服务运行中
- 上传时前台应用: mark.via.gp
- 进程本次启动: 无障碍事件 8050 · 规则扫描 470 · 拦截总数(累计) 0
- 上传通道: 72小时自动
- 能耗估算: 2109 µWh（事件 8050×0.22 + 扫描 470×0.72，系数估算非实测）

## 2. 最新触发记录（最多 30 条）
（暂无触发记录：引擎尚未成功执行任何规则——结合第 3 节匹配未命中汇总可定位原因）

## 3. 详细执行记录（引擎日志最近 120 条，时间正序；表内保留最近 1200 条）
- [12-25 19:31:56]⚠️ 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := false，与首页「暂停防护」按钮语义一致）
- [12-25 19:31:57]ℹ️ ⏸ 防护已暂停（暂停期间不匹配不点击）
- [12-25 19:31:58]ℹ️ 🧩 内嵌订阅已启用：id667的GKD订阅🚀（id=667 · 1014 款应用）
- [12-25 19:31:59]ℹ️ 🧩 内嵌订阅已启用：火山虾的GKD订阅（id=557 · 793 款应用）
- [12-25 19:31:59]ℹ️ 🧩 内嵌订阅已启用：少年阿鲲的GKD订阅🐔（id=777 · 33 款应用）
- [12-25 19:31:59]ℹ️ 🧩 内嵌订阅已启用：梦念逍遥のGKD订阅（id=1 · 285 款应用）
- [12-25 19:31:59]ℹ️ 🧩 内嵌订阅已启用：甘霖的GKD订阅（id=233 · 610 款应用）
- [12-25 19:31:59]ℹ️ 🧩 内嵌订阅已启用：AdproのGKD订阅 - 维护终止（id=825 · 678 款应用）
- [12-25 19:32:00]ℹ️ 🧩 内嵌订阅已启用：AIsouler的GKD订阅-已停止维护（id=666 · 886 款应用）
- [12-25 19:32:00]ℹ️ 🧩 内嵌订阅已启用：CKy 额外规则（id=5506 · 30 款应用）
- [12-25 19:32:00]ℹ️ 🧩 规则源就绪：8 个内嵌订阅已启用，规则引擎进入监听
- [12-25 19:32:00]ℹ️ 📦 厂商预装应用补充规则已合入本地订阅（批次 v13）：新增 14 款：com.hihonor.cloudmusic、com.hihonor.youku.video、com.hihonor.health、cn.longniu.pages、com.chuange.youjia、com.yxl.medicinemanager、com.zhaopin.social、com.douban.frodo、c
- [12-25 19:32:00]ℹ️ 🛡️ 豆瓣开屏误触治理（#2237）：上游订阅坐标点击组已默认停用，官方安全规则（文本/控件面，无坐标）已合入本地订阅——需要坐标兜底可在订阅页按应用重开
- [12-25 19:32:00]ℹ️ 🛡️ 微信朋友圈误触治理（#2302）：上游订阅朋友圈规则组已默认停用（头像启发式坐标 + 任意页返回键 = 误触源），官方精准版已合入本地订阅（默认关：文字/结构点击 + 隐藏广告标记坐标限 3 次 + 返回键只救广告落地页）——需要朋友圈广告跳过的请在订阅页开启官方组
- [12-25 19:32:00]ℹ️ 🛡️ 拼多多 back 误触治理（#2804）：上游订阅弹窗广告规则组已默认停用（返回键动作挂在首页主框架上——点个人中心被弹回首页的误触源），官方安全版已合入本地订阅（只点结构关闭钮，绝不按返回键）——需要弹窗跳过的请在订阅页开启安全版组
- [12-25 19:32:01]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等12组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)","功能类-插USB后用于xxx-返回…
- [12-25 19:32:02]ℹ️ 🔔 发现新版本 v2.1.75（顶部横幅已提示，下载见「版本」页）
- [12-25 19:32:41]ℹ️ 🧩 规则源就绪：8 个内嵌订阅已启用，规则引擎进入监听
- [12-25 19:32:41]ℹ️ 📦 厂商预装应用补充规则已合入本地订阅（批次 v14）：跳过 14 款（已有同名规则组，不覆盖）——可在订阅页查看或删除
- [12-25 19:32:41]ℹ️ 🛡️ 豆瓣开屏误触治理（#2237）：上游订阅坐标点击组已默认停用，官方安全规则（文本/控件面，无坐标）已合入本地订阅——需要坐标兜底可在订阅页按应用重开
- [12-25 19:32:41]ℹ️ 📦 开屏补充规则已迁移为 anyMatches（10 款：com.hihonor.cloudmusic、com.hihonor.youku.video、com.hihonor.health、cn.longniu.pages、com.chuange.youjia、com.yxl.medicinemanager、com.douban.frodo、com.eg.android.AlipayGphone
- [12-25 19:32:41]ℹ️ 🛡️ 微信朋友圈误触治理（#2302）：上游订阅朋友圈规则组已默认停用（头像启发式坐标 + 任意页返回键 = 误触源），官方精准版已合入本地订阅（默认开启：文案直点 + 关闭菜单/直接关闭 + 关闭原因弹窗，最多 6 次）——不想跳朋友圈广告可在订阅规则页停用官方组
- [12-25 19:32:41]ℹ️ 🛡️ 拼多多 back 误触治理（#2804）：上游订阅弹窗广告规则组已默认停用（返回键动作挂在首页主框架上——点个人中心被弹回首页的误触源），官方安全版已合入本地订阅（只点结构关闭钮，绝不按返回键）——需要弹窗跳过的请在订阅页开启安全版组
- [12-25 19:32:42]ℹ️ 📦 微信朋友圈广告规则已升级至 v15（8.0.81 广告⌄ 修复）：关闭该广告/关闭原因弹窗不再限定 Activity（PopupWindow 可执行）+ 广告标记兜底——不想跳朋友圈广告可在订阅规则页停用本组
- [12-25 19:32:42]ℹ️ 📦 微信小程序广告规则已升级至 v10（#3636/#3637 修复）：跳过/关闭广告档由 matches(AND) 改为 anyMatches(OR 任一命中即点)并补 desc/vid skip 变体——本地跳过规则恢复生效，重复上游组治理仅停用 667 系「开屏广告-微信小程序」，保留订阅777 兜底
- [12-25 19:32:42]ℹ️ 🛡️ 微信小程序重复规则治理（#3637）：订阅667「开屏广告-微信小程序」组已默认停用（多订阅同名组并发抢点导致误点/连点），本地官方 v10 修复版继续承担跳过/关闭/X 钮，订阅777 的「🧩小程序-开屏广告-跳过」保留兜底——如需原版行为可在「按应用搜索」显式开启该组
- [12-25 19:32:42]ℹ️ 🛡️ 微信小程序重复规则治理（#3637）：订阅557「开屏广告-微信小程序」组已默认停用（多订阅同名组并发抢点导致误点/连点），本地官方 v10 修复版继续承担跳过/关闭/X 钮，订阅777 的「🧩小程序-开屏广告-跳过」保留兜底——如需原版行为可在「按应用搜索」显式开启该组
- [12-25 19:32:42]ℹ️ 🛡️ 微信小程序重复规则治理（#3637）：订阅825「开屏广告-微信小程序」组已默认停用（多订阅同名组并发抢点导致误点/连点），本地官方 v10 修复版继续承担跳过/关闭/X 钮，订阅777 的「🧩小程序-开屏广告-跳过」保留兜底——如需原版行为可在「按应用搜索」显式开启该组
- [12-25 19:32:42]ℹ️ 🛡️ 微信小程序重复规则治理（#3637）：订阅666「开屏广告-微信小程序」组已默认停用（多订阅同名组并发抢点导致误点/连点），本地官方 v10 修复版继续承担跳过/关闭/X 钮，订阅777 的「🧩小程序-开屏广告-跳过」保留兜底——如需原版行为可在「按应用搜索」显式开启该组
- [12-25 19:32:45]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等12组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)","功能类-插USB后用于xxx-返回…
- [12-25 19:33:13]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-25 19:33:13]ℹ️ ✅ 全局规则组审计：17 组启用、全局规则 26 条——开屏广告-全局链路健康（普通应用由全局组兜底命中）
- [12-25 19:33:13]ℹ️ ⏸️ 扫描未执行（matching_disabled）——引擎闸门拦截，广告不会被处理
- [12-25 19:33:16]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式/功能类-插USB后选默认连接方式/功能类-[允许]自动精灵获取无障碍 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式","功能类-插USB后选默认连接方式","功能类-[允许]自动精灵获取无障碍","功能类-自动允许USB调试","功能类-[允许]台铃智能打开蓝牙"],"versionFilteredRules":0,…
- [12-25 19:33:18]⚠️ 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := true，与首页「暂停防护」按钮语义一致）
- [12-25 19:33:23]ℹ️ 🧱 规则未参与评估（com.hihonor.android.launcher）：已停用组[功能类-[不]添加小部件到桌面] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-[不]添加小部件到桌面"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-25 19:33:43]ℹ️ 🧭 应用暂无规则（com.hihonor.systemmanager）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-25 19:33:44]ℹ️ 🧱 规则未参与评估（com.hihonor.systemmanager）：已停用组[功能类-自动禁止应用跳转] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动禁止应用跳转"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-25 19:34:12]ℹ️ 🧭 应用暂无规则（li.songe.gkd）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-25 19:34:17]ℹ️ ⚙️ 后台隐藏 → 开
- [12-25 19:34:40]ℹ️ 🧱 规则未参与评估（moe.shizuku.privileged.api）：已停用组[功能类-直接以root方式[启动]] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-直接以root方式[启动]"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-25 19:34:43]⚠️ ⚠️ 无障碍服务已断开（切换自动化模式）
- [12-25 19:34:43]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakServicePrivileged）· 引擎开始监听 
- [12-25 19:35:20]ℹ️ ⚙️ 经典提示样式 → 开
- [12-25 19:35:22]ℹ️ ⚙️ 经典提示样式 → 关
- [12-25 19:35:34]ℹ️ ⚙️ statusService → 开
- [12-25 19:37:24]ℹ️ 🧱 规则未参与评估（com.android.chrome）：已停用组[功能类-文件可能有害-点击[仍然下载]/功能类-文件可能有害-点击[仍然下载]] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-文件可能有害-点击[仍然下载]","功能类-文件可能有害-点击[仍然下载]"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-25 19:37:37]ℹ️ ❓ 规则未命中（com.android.chrome）：166 轮评估未命中 · 组[订阅1·开屏广告 / 订阅233·开屏广告-全局 / 订阅233·青少年模式-全局 / 订阅233·更新提示-全局] · query_root_unavailable×3 · not_matched×139 · MatchDelay×5 · node_unavailable×9 · query_child_una {"activityId":"org.chromium.chrome.browser.app.download.home.DownloadActivity","windowStartMs":1798198644974,"scans":166,"statuses":{"query_root_unavailable":3,…
- [12-25 19:37:42]ℹ️ 🧭 应用暂无规则（com.sohu.inputmethod.sogou.honor）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-25 19:37:45]ℹ️ ❓ 规则未命中（com.android.chrome）：175 轮评估未命中 · 组[订阅1·开屏广告 / 订阅233·开屏广告-全局 / 订阅233·青少年模式-全局 / 订阅233·更新提示-全局] · query_child_unavailable×1 · MatchTimeout×124 · not_matched×50 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"org.chromium.chrome.browser.ChromeTabbedActivity","windowStartMs":1798198657476,"scans":175,"statuses":{"query_child_unavailable":1,"MatchTimeout…
- [12-25 19:37:53]ℹ️ ❓ 规则未命中（com.android.chrome）：174 轮评估未命中 · 组[订阅1·开屏广告 / 订阅233·开屏广告-全局 / 订阅233·青少年模式-全局 / 订阅233·更新提示-全局] · MatchTimeout×125 · not_matched×49 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"org.chromium.chrome.browser.ChromeTabbedActivity","windowStartMs":1798198665594,"scans":174,"statuses":{"MatchTimeout":125,"not_matched":49},"gro…
- [12-25 19:38:49]ℹ️ 🧭 应用暂无规则（mark.via.gp）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-25 19:38:49]ℹ️ 🧱 规则未参与评估（mark.via.gp）：已停用组[功能类-自动[确认]下载] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动[确认]下载"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-25 19:39:38]ℹ️ 🧱 规则未参与评估（com.tencent.mm）：已停用组[分段广告-朋友圈广告/功能类-微信设备快捷登录/功能类-自动授权登录 等162组] · 当前页面(LauncherUI)不适用规则 30 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-朋友圈广告","功能类-微信设备快捷登录","功能类-自动授权登录","功能类-微信读书网页版扫码登录自动授权","功能类-自动领取红包","功能类-自动[关闭]已抢完的红包","功能类-自动[选中]发送原图","功能类-…
- [12-25 19:39:48]ℹ️ ❓ 规则未命中（com.tencent.mm）：18 轮评估未命中 · 组[订阅777·功能类-自动抢红包🧧 / 本地·分段广告-朋友圈广告] · not_matched×16 · query_child_unavailable×2 · 样本[①点击[红包]] ——上传日志可帮我们补规则 {"activityId":"com.tencent.mm.ui.LauncherUI","windowStartMs":1798198778941,"scans":18,"statuses":{"not_matched":16,"query_child_unavailable":2},"groups":["订阅777…
- [12-25 19:39:56]ℹ️ ❓ 规则未命中（com.tencent.mm）：40 轮评估未命中 · 组[本地·分段广告-朋友圈广告 / 订阅777·功能类-自动抢红包🧧] · node_unavailable×4 · query_child_unavailable×4 · not_matched×32 · 样本[②关闭原因弹窗[直接关闭]] ——上传日志可帮我们补规则 {"activityId":"com.tencent.mm.plugin.mall.ui.MallIndexUIv2","windowStartMs":1798198788360,"scans":40,"statuses":{"node_unavailable":4,"query_child_unavailable":…
- [12-25 19:40:03]ℹ️ 🧱 规则未参与评估（li.songe.gkd）：已停用组[功能类-删除快照二次提示] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-删除快照二次提示"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-25 19:40:21]ℹ️ ❓ 规则未命中（com.tencent.mm）：27 轮评估未命中 · 组[本地·分段广告-朋友圈广告 / 订阅777·功能类-自动抢红包🧧] · not_matched×27 · 样本[①点击[关闭该广告]] ——上传日志可帮我们补规则 {"activityId":"com.tencent.mm.ui.LauncherUI","windowStartMs":1798198796374,"scans":27,"statuses":{"not_matched":27},"groups":["本地·分段广告-朋友圈广告","订阅777·功能类-自动抢红包🧧…
- [12-25 19:40:29]ℹ️ ❓ 规则未命中（com.tencent.mm）：28 轮评估未命中 · 组[订阅777·功能类-自动抢红包🧧 / 本地·分段广告-朋友圈广告] · not_matched×26 · query_child_unavailable×2 · 样本[①点击[红包]] ——上传日志可帮我们补规则 {"activityId":"com.tencent.mm.ui.LauncherUI","windowStartMs":1798198821090,"scans":28,"statuses":{"not_matched":26,"query_child_unavailable":2},"groups":["订阅777…
- [12-25 19:40:37]ℹ️ ❓ 规则未命中（com.tencent.mm）：32 轮评估未命中 · 组[本地·分段广告-朋友圈广告 / 订阅777·功能类-自动抢红包🧧] · not_matched×32 · 样本[①点击[关闭该广告]] ——上传日志可帮我们补规则 {"activityId":"com.tencent.mm.ui.AlbumUI","windowStartMs":1798198829111,"scans":32,"statuses":{"not_matched":32},"groups":["本地·分段广告-朋友圈广告","订阅777·功能类-自动抢红包🧧"],…
- [12-25 19:40:46]ℹ️ ❓ 规则未命中（com.tencent.mm）：60 轮评估未命中 · 组[本地·分段广告-朋友圈广告 / 订阅777·功能类-自动抢红包🧧] · node_unavailable×5 · not_matched×51 · query_child_unavailable×4 · 样本[②关闭原因弹窗[直接关闭]] ——上传日志可帮我们补规则 {"activityId":"com.tencent.mm.plugin.sns.ui.SnsUserUI","windowStartMs":1798198837976,"scans":60,"statuses":{"node_unavailable":5,"not_matched":51,"query_child_u…
- [12-25 19:40:54]ℹ️ ❓ 规则未命中（com.tencent.mm）：91 轮评估未命中 · 组[本地·分段广告-朋友圈广告] · not_matched×84 · node_unavailable×7 · 样本[①点击[关闭该广告]] ——上传日志可帮我们补规则 {"activityId":"com.tencent.mm.plugin.clean.ui.fileindexui.CleanNewUI","windowStartMs":1798198846128,"scans":91,"statuses":{"not_matched":84,"node_unavailable":7…
- [12-25 19:41:00]ℹ️ 🧱 规则未参与评估（com.adguard.android）：已停用组[功能类-自动开启保护] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动开启保护"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-25 19:41:20]ℹ️ 🧱 规则未参与评估（bin.mt.plus）：已停用组[更新提示/通知提示-优惠活动弹窗/更新提示 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["更新提示","通知提示-优惠活动弹窗","更新提示","更新提示","更新提示"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-25 19:41:33]ℹ️ ❓ 规则未命中（com.tencent.mm）：18 轮评估未命中 · 组[本地·分段广告-朋友圈广告] · not_matched×18 · 样本[①点击[关闭该广告]] ——上传日志可帮我们补规则 {"activityId":"com.tencent.mm.plugin.clean.ui.fileindexui.CleanNewUI","windowStartMs":1798198854256,"scans":18,"statuses":{"not_matched":18},"groups":["本地·分段广告-…
- [12-25 19:41:41]ℹ️ ❓ 规则未命中（bin.mt.plus）：48 轮评估未命中 · 组[订阅1·开屏广告] · not_matched×44 · MatchDelay×4 · 样本[快速查询] ——上传日志可帮我们补规则 {"activityId":"l.᩷᩸᩶","windowStartMs":1798198880816,"scans":48,"statuses":{"not_matched":44,"MatchDelay":4},"groups":["订阅1·开屏广告"],"sampleRule":"快速查询","sampleSel…
- [12-25 19:42:39]ℹ️ ❓ 规则未命中（bin.mt.plus）：20 轮评估未命中 · 组[订阅1·开屏广告] · not_matched×17 · MatchDelay×1 · query_child_unavailable×1 · query_root_unavailable×1 · 样本[快速查询] ——上传日志可帮我们补规则 {"activityId":"l.᩷᩸᩶","windowStartMs":1798198901068,"scans":20,"statuses":{"not_matched":17,"MatchDelay":1,"query_child_unavailable":1,"query_root_unavailable":…
- [12-25 19:43:39]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等12组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)","功能类-插USB后用于xxx-返回…
- [12-25 19:43:40]ℹ️ 🧱 规则未参与评估（com.hihonor.android.launcher）：已停用组[功能类-[不]添加小部件到桌面] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-[不]添加小部件到桌面"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-25 19:46:40]ℹ️ 🧱 规则未参与评估（com.follow.clash）：已停用组[功能类-节点自动测延迟] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-节点自动测延迟"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-25 19:46:48]ℹ️ ❓ 规则未命中（com.follow.clash）：399 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅1·开屏广告 / 订阅825·开屏广告-全局 / 订阅666·开屏广告-全局 / 订阅557·开屏广告 / 订阅667·更新提示-全局 / 订阅557·更新提示 / 订阅825·更新提示-全局 / 订阅666·更新提示-全局 / 订阅667·青少年模式-全局 / 订阅557·青少年 {"activityId":"com.follow.clash.MainActivity","windowStartMs":1798199200425,"scans":399,"statuses":{"not_matched":323,"MatchDelay":3,"node_unavailable":73},"gro…
- [12-25 19:46:51]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.follow.clash）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-25 19:47:26]ℹ️ 🧱 规则未参与评估（com.rosan.installer.x.revived）：已停用组[其他-⚠️请移步软件包安装程序/功能类-自动[确认]安装] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["其他-⚠️请移步软件包安装程序","功能类-自动[确认]安装"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-25 19:47:39]ℹ️ ❓ 规则未命中（com.farplace.qingzhuo）：247 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅1·开屏广告 / 订阅233·开屏广告-全局 / 订阅825·开屏广告-全局 / 订阅666·开屏广告-全局 / 订阅557·开屏广告 / 订阅667·更新提示-全局 / 订阅557·更新提示 / 订阅233·青少年模式-全局 / 订阅825·更新提示-全局 / 订阅66 {"activityId":"com.farplace.qingzhuo.views.WelcomeActivity","windowStartMs":1798199251422,"scans":247,"statuses":{"not_matched":245,"node_unavailable":2},"group…
- [12-25 19:47:46]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式/功能类-插USB后选默认连接方式/功能类-[允许]自动精灵获取无障碍 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式","功能类-插USB后选默认连接方式","功能类-[允许]自动精灵获取无障碍","功能类-自动允许USB调试","功能类-[允许]台铃智能打开蓝牙"],"versionFilteredRules":0,…
- [12-25 19:47:51]ℹ️ ❓ 规则未命中（com.farplace.qingzhuo）：279 轮评估未命中 · 组[订阅666·青少年模式-全局 / 订阅667·开屏广告-全局 / 订阅1·开屏广告 / 订阅666·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局 / 订阅233·开屏广告-全局 / 订阅825·开屏广告-全局 / 订阅557·开屏广告 / 订阅557·更新提示 / 订阅2 {"activityId":"com.farplace.qingzhuo.views.WelcomeActivity","windowStartMs":1798199259448,"scans":279,"statuses":{"not_matched":86,"node_unavailable":37,"MatchT…
- [12-25 19:47:59]ℹ️ ❓ 规则未命中（com.farplace.qingzhuo）：156 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅1·开屏广告 / 订阅233·开屏广告-全局 / 订阅825·开屏广告-全局 / 订阅666·开屏广告-全局 / 订阅557·开屏广告 / 订阅667·更新提示-全局 / 订阅557·更新提示 / 订阅233·青少年模式-全局 / 订阅825·更新提示-全局 / 订阅66 {"activityId":"com.farplace.qingzhuo.views.MainActivity","windowStartMs":1798199271367,"scans":156,"statuses":{"not_matched":145,"MatchDelay":1,"query_child_una…
- [12-25 19:48:07]ℹ️ ❓ 规则未命中（com.farplace.qingzhuo）：389 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅1·开屏广告 / 订阅233·开屏广告-全局 / 订阅825·开屏广告-全局 / 订阅666·开屏广告-全局 / 订阅557·开屏广告 / 订阅667·更新提示-全局 / 订阅557·更新提示 / 订阅233·青少年模式-全局 / 订阅825·更新提示-全局 / 订阅66 {"activityId":"com.farplace.qingzhuo.views.MainActivity","windowStartMs":1798199279405,"scans":389,"statuses":{"not_matched":88,"query_child_unavailable":11,"Ma…
- [12-25 19:48:15]ℹ️ ❓ 规则未命中（com.farplace.qingzhuo）：385 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅557·开屏广告 / 订阅1·开屏广告 / 订阅233·开屏广告-全局 / 订阅825·开屏广告-全局 / 订阅666·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅557·更新提示 / 订阅233·青少年模式-全局 / 订阅825·更新提示-全局 / 订阅66 {"activityId":"com.farplace.qingzhuo.views.MainActivity","windowStartMs":1798199287680,"scans":385,"statuses":{"MatchTimeout":24,"not_matched":305,"MatchDelay":…
- [12-25 19:48:24]ℹ️ ❓ 规则未命中（com.farplace.qingzhuo）：183 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅1·开屏广告 / 订阅666·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局 / 订阅233·开屏广告-全局 / 订阅825·开屏广告-全局 / 订阅557·开屏广告 / 订阅557·更新提示 / 订阅233·青少年模式-全局 / 订阅8 {"activityId":"com.farplace.qingzhuo.views.MainActivity","windowStartMs":1798199295960,"scans":183,"statuses":{"not_matched":140,"query_child_unavailable":29,"n…
- [12-25 19:48:32]ℹ️ ❓ 规则未命中（com.farplace.qingzhuo）：263 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅1·开屏广告 / 订阅233·开屏广告-全局 / 订阅825·开屏广告-全局 / 订阅666·开屏广告-全局 / 订阅557·开屏广告 / 订阅667·更新提示-全局 / 订阅557·更新提示 / 订阅233·青少年模式-全局 / 订阅825·更新提示-全局 / 订阅66 {"activityId":"com.farplace.qingzhuo.views.MainActivity","windowStartMs":1798199304226,"scans":263,"statuses":{"not_matched":215,"node_unavailable":42,"MatchTim…
- [12-25 19:50:14]ℹ️ ❓ 规则未命中（com.farplace.qingzhuo）：105 轮评估未命中 · 组[订阅1·开屏广告 / 订阅233·开屏广告-全局 / 订阅825·开屏广告-全局 / 订阅666·开屏广告-全局 / 订阅557·开屏广告 / 订阅667·更新提示-全局 / 订阅557·更新提示 / 订阅233·青少年模式-全局 / 订阅825·更新提示-全局 / 订阅666·更新提示-全局 / 订阅66 {"activityId":"com.farplace.qingzhuo.views.MainActivity","windowStartMs":1798199339071,"scans":105,"statuses":{"not_matched":32,"query_child_unavailable":22,"no…
- [12-25 19:50:22]ℹ️ ❓ 规则未命中（com.farplace.qingzhuo）：87 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅557·开屏广告 / 订阅1·开屏广告 / 订阅233·开屏广告-全局 / 订阅825·开屏广告-全局 / 订阅666·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅557·更新提示 / 订阅233·青少年模式-全局 / 订阅825·更新提示-全局 / 订阅666 {"activityId":"com.farplace.qingzhuo.views.MainActivity","windowStartMs":1798199414462,"scans":87,"statuses":{"MatchTimeout":1,"node_unavailable":24,"MatchDelay…
- [12-25 19:50:30]ℹ️ ❓ 规则未命中（com.farplace.qingzhuo）：319 轮评估未命中 · 组[订阅1·开屏广告 / 订阅233·开屏广告-全局 / 订阅825·开屏广告-全局 / 订阅666·开屏广告-全局 / 订阅667·开屏广告-全局 / 订阅557·开屏广告 / 订阅667·更新提示-全局 / 订阅557·更新提示 / 订阅233·青少年模式-全局 / 订阅825·更新提示-全局 / 订阅66 {"activityId":"com.farplace.qingzhuo.views.MainActivity","windowStartMs":1798199422695,"scans":319,"statuses":{"not_matched":185,"query_child_unavailable":24,"n…
- [12-25 19:50:34]ℹ️ 🧭 应用暂无规则（mark.via.gp）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-25 19:50:34]ℹ️ 🧱 规则未参与评估（mark.via.gp）：已停用组[功能类-自动[确认]下载] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动[确认]下载"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-25 19:51:08]ℹ️ 🧭 应用暂无规则（com.sohu.inputmethod.sogou.honor）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-25 19:58:17]ℹ️ 🧱 规则未参与评估（com.follow.clash）：已停用组[功能类-节点自动测延迟] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-节点自动测延迟"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-25 19:58:17]ℹ️ ❓ 规则未命中（com.follow.clash）：68 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅1·开屏广告 / 订阅666·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局 / 订阅825·开屏广告-全局 / 订阅557·开屏广告 / 订阅557·更新提示 / 订阅825·更新提示-全局 / 订阅666·更新提示-全局 / 订阅557·青少年模 {"activityId":"com.follow.clash.MainActivity","windowStartMs":1798199208928,"scans":68,"statuses":{"not_matched":31,"node_unavailable":8,"MatchTimeout":29},"gro…
- [12-25 19:58:20]ℹ️ 🧱 规则未参与评估（com.hihonor.android.launcher）：已停用组[功能类-[不]添加小部件到桌面] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-[不]添加小部件到桌面"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-25 19:58:31]ℹ️ ❓ 规则未命中（com.follow.clash）：186 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅1·开屏广告 / 订阅825·开屏广告-全局 / 订阅666·开屏广告-全局 / 订阅557·开屏广告 / 订阅667·更新提示-全局 / 订阅557·更新提示 / 订阅825·更新提示-全局 / 订阅666·更新提示-全局 / 订阅667·青少年模式-全局 / 订阅557·青少年 {"activityId":"com.follow.clash.MainActivity","windowStartMs":1798199897893,"scans":186,"statuses":{"not_matched":137,"MatchDelay":3,"node_unavailable":46},"gro…
- [12-25 20:02:44]ℹ️ 🧭 应用暂无规则（mark.via.gp）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-25 20:02:45]ℹ️ ❓ 规则未命中（moe.shizuku.privileged.api）：20 轮评估未命中 · 组[订阅1·开屏广告] · not_matched×12 · MatchDelay×4 · node_unavailable×4 · 样本[快速查询] ——上传日志可帮我们补规则 {"windowStartMs":1798198480706,"scans":20,"statuses":{"not_matched":12,"MatchDelay":4,"node_unavailable":4},"groups":["订阅1·开屏广告"],"sampleRule":"快速查询","sampleSel…
- [12-25 20:02:45]ℹ️ ❓ 规则未命中（com.android.chrome）：8 轮评估未命中（节流汇总：1 窗口同款 · 自 1798198673594） · 组[订阅233·更新提示-全局 / 订阅1·开屏广告 / 订阅233·开屏广告-全局 / 订阅233·青少年模式-全局] · not_matched×3 · MatchTimeout×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"org.chromium.chrome.browser.ChromeTabbedActivity","windowStartMs":1798198673594,"scans":8,"statuses":{"not_matched":3,"MatchTimeout":5},"groups":…
- [12-25 20:02:45]ℹ️ ❓ 规则未命中（com.tencent.mm）：22 轮评估未命中 · 组[订阅777·功能类-自动抢红包🧧 / 本地·分段广告-朋友圈广告] · not_matched×16 · query_child_unavailable×3 · node_unavailable×3 · 样本[①点击[红包]] ——上传日志可帮我们补规则 {"activityId":"com.tencent.mm.ui.LauncherUI","windowStartMs":1798198893329,"scans":22,"statuses":{"not_matched":16,"query_child_unavailable":3,"node_unavailable…
- [12-25 20:02:45]ℹ️ ❓ 规则未命中（com.adguard.android）：165 轮评估未命中 · 组[订阅1·开屏广告 / 订阅233·开屏广告-全局 / 订阅825·开屏广告-全局 / 订阅557·开屏广告 / 订阅557·更新提示 / 订阅233·青少年模式-全局 / 订阅825·更新提示-全局 / 订阅557·青少年模式 / 订阅233·更新提示-全局 / 订阅825·青少年模式-全局] · not_ma {"activityId":"com.adguard.android.ui.activity.MainActivity","windowStartMs":1798198860805,"scans":165,"statuses":{"not_matched":152,"MatchDelay":3,"query_root_…
- [12-25 20:02:45]ℹ️ ❓ 规则未命中（bin.mt.plus）：32 轮评估未命中 · 组[订阅1·开屏广告] · query_root_unavailable×3 · MatchDelay×8 · node_unavailable×3 · not_matched×18 ——上传日志可帮我们补规则 {"activityId":"l.᩷᩸᩶","windowStartMs":1798198959448,"scans":32,"statuses":{"query_root_unavailable":3,"MatchDelay":8,"node_unavailable":3,"not_matched":18},"gro…
- [12-25 20:02:45]ℹ️ ❓ 规则未命中（com.follow.clash）：365 轮评估未命中（节流汇总：2 窗口同款 · 自 1798199911143） · 组[订阅667·开屏广告-全局 / 订阅1·开屏广告 / 订阅825·开屏广告-全局 / 订阅666·开屏广告-全局 / 订阅557·开屏广告 / 订阅667·更新提示-全局 / 订阅557·更新提示 / 订阅825·更新提示-全局 / 订阅666·更新提示- {"activityId":"com.follow.clash.MainActivity","windowStartMs":1798199911143,"scans":365,"statuses":{"not_matched":300,"MatchDelay":3,"node_unavailable":62},"gro…
- [12-25 20:02:45]ℹ️ ❓ 规则未命中（com.rosan.installer.x.revived）：24 轮评估未命中 · 组[订阅1·开屏广告 / 订阅233·开屏广告-全局 / 订阅825·开屏广告-全局 / 订阅557·开屏广告 / 订阅557·更新提示 / 订阅233·青少年模式-全局] · not_matched×22 · MatchDelay×2 · 样本[快速查询] ——上传日志可帮我们补规则 {"activityId":"com.rosan.installer.ui.activity.InstallerActivity","windowStartMs":1798199246690,"scans":24,"statuses":{"not_matched":22,"MatchDelay":2},"groups"…
- [12-25 20:02:45]ℹ️ ❓ 规则未命中（com.farplace.qingzhuo）：179 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅557·开屏广告 / 订阅1·开屏广告 / 订阅233·开屏广告-全局 / 订阅825·开屏广告-全局 / 订阅666·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅557·更新提示 / 订阅233·青少年模式-全局 / 订阅825·更新提示-全局 / 订阅66 {"activityId":"com.farplace.qingzhuo.views.MainActivity","windowStartMs":1798199430703,"scans":179,"statuses":{"MatchTimeout":166,"not_matched":13},"groups":["订…
- [12-25 20:02:45]ℹ️ ❓ 规则未命中（com.android.permissioncontroller）：1 轮评估未命中 · 组[订阅667·开屏广告-全局] · not_matched×1 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.android.permissioncontroller.permission.ui.GrantPermissionsActivity","windowStartMs":1798199262558,"scans":1,"statuses":{"not_matched":1},"gr…

## 4. 异常与失败
- [12-25 19:31:56] 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := false，与首页「暂停防护」按钮语义一致）
- [12-25 19:33:18] 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := true，与首页「暂停防护」按钮语义一致）
- [12-25 19:34:43] ⚠️ 无障碍服务已断开（切换自动化模式）
- 上次崩溃堆栈: 无

## 5. 统计摘要
- 详细窗口(120 条内): 执行动作 0 · 动作失败 0 · 匹配未命中汇总 35 · 记录共 101 条
- 失败原因链: 规则未参与评估 20 · 点击后广告疑似仍在 0 · 引擎闸门拦截 2
- 检出通道窗口: 地板补偿派发 324 次
- 应用触发榜: 暂无触发

## 6. 日志说明
- 采集范围: 详细引擎日志表(上限 1200 条,本次取最近 120 条) + 触发记录表(上限 500 条,本次取 30 条) + 崩溃存档(≤20 份,非删除式读取)
- 统计口径: 「进程本次启动」计数为本次进程生命周期累计;「窗口」指本次上传所取日志条数范围;能耗口径与 7.15.14 一致(系数估算,非实测)
- 失败诊断链: 规则未参与评估(停用/不兼容/版本门槛/页面不适用) · 规则未命中(含首个未命中样本) · 动作失败(细分节点不可见/拒绝点击/手势缺失) · 点击后广告疑似仍在(代理信号) · 引擎闸门拦截
- 跳过结果状态机(v8.1.1): 动作成功后 8s 观察窗内——同规则不再命中或页面切换 → splash_dismissed；无后续证据 → result_unknown；同规则再次命中 → action_no_effect 链。同一 eventId 贯穿动作行与结果行
- 性能口径: p50/p95 为最近 64 个样本的分布，事件→动作为「事件到达→动作完成」粗口径（含排队），扫描→命中为单轮扫描内首个命中耗时
- 口径说明(v8.1.8): 「执行动作/触发/累计触发」= 动作执行成功，不等于广告确认消失；只有「已确认广告消失」才是确认口径（动作行与结果行经 eventId 关联）
- 脱敏说明: 手机号/身份证/邮箱/IPv4 在提交前后双层脱敏;屏幕内容不会上传;订阅与规则数据仅含包名/类名/选择器文本
