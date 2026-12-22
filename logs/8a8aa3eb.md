<!-- skip-ad-record:{"schema":2,"type":"engine-log","device":"8a8aa3eb","model":"OPPO PLD110","android":"15","sdk":35,"ver":"2.1.47","code":97900,"ch":"72小时自动","at":"2026-12-22T08:28:39Z"} -->

## 0. 批次历史（本设备上传事务日志，最近 1 次）
| 时间 | 版本 | 动作 | 确认消失 | 未命中 | 失败 |
|---|---|---|---|---|---|
| 2026-12-22 16:28 | v2.1.47 | 1 | 1 | 25 | 0 |

## 1. 基本环境
- 应用: 开屏卫士 v2.1.47 (97900) · 通道 gkd
- 设备: OPPO PLD110 (OP5E01L1), Android 15 (SDK 35)
- 上传设备号: 8a8aa3eb（安装内稳定随机标识，用于日志归并关联，非硬件标识）
- 引擎状态: 无障碍服务运行中
- 上传时前台应用: 
- 进程本次启动: 无障碍事件 2577 · 规则扫描 403 · 拦截总数(累计) 1
- 上传通道: 72小时自动
- 能耗估算: 856 µWh（事件 2577×0.22 + 扫描 403×0.72，系数估算非实测）

## 2. 最新触发记录（最多 30 条）
- [12-22 15:15:46] ⚡ 执行动作（小黑记账 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/event/fresh/153ms {"kind":"action_performed","message":"⚡ 执行动作（小黑记账 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/event/fresh/153ms","actionType":"clickNode","result":true,"durationMs":92… · ✅已确认广告消失

## 3. 详细执行记录（引擎日志最近 120 条，时间正序；表内保留最近 1200 条）
- [12-22 12:58:46]ℹ️ 🧩 内嵌订阅已启用：id667的GKD订阅🚀（id=667 · 1014 款应用）
- [12-22 12:58:46]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-22 12:58:46]⚠️ 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := false，与首页「暂停防护」按钮语义一致）
- [12-22 12:58:46]ℹ️ 📦 厂商预装应用补充规则已合入本地订阅（批次 v7）：新增 10 款：com.hihonor.cloudmusic、com.hihonor.youku.video、com.hihonor.health、cn.longniu.pages、com.chuange.youjia、com.yxl.medicinemanager、com.zhaopin.social、com.douban.frodo、co
- [12-22 12:58:46]ℹ️ 🛡️ 豆瓣开屏误触治理（#2237）：上游订阅坐标点击组已默认停用，官方安全规则（文本/控件面，无坐标）已合入本地订阅——需要坐标兜底可在订阅页按应用重开
- [12-22 12:58:46]ℹ️ 🛡️ 微信朋友圈误触治理（#2302）：上游订阅朋友圈规则组已默认停用（头像启发式坐标 + 任意页返回键 = 误触源），官方精准版已合入本地订阅（默认关：文字/结构点击 + 隐藏广告标记坐标限 3 次 + 返回键只救广告落地页）——需要朋友圈广告跳过的请在订阅页开启官方组
- [12-22 12:58:46]ℹ️ ⏸ 防护已暂停（暂停期间不匹配不点击）
- [12-22 12:58:49]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-22 12:58:57]ℹ️ 🔔 发现新版本 v2.1.47（顶部横幅已提示，下载见「版本」页）
- [12-22 12:59:05]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-22 12:59:05]ℹ️ ✅ 全局规则组审计：3 组启用、全局规则 4 条——开屏广告-全局链路健康（普通应用由全局组兜底命中）
- [12-22 12:59:06]⚠️ 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := true，与首页「暂停防护」按钮语义一致）
- [12-22 12:59:06]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-22 12:59:32]ℹ️ 🧭 应用暂无规则（com.oplus.appdetail）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-22 12:59:33]ℹ️ 🧱 规则未参与评估（com.oplus.appdetail）：已停用组[功能类-自动安装应用/功能类-安装中高风险应用] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动安装应用","功能类-安装中高风险应用"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-22 12:59:58]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-22 12:59:59]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-22 12:59:59]ℹ️ 📦 厂商预装应用补充规则已合入本地订阅（批次 v13）：新增 4 款：com.eg.android.AlipayGphone、cn.com.yunma.school.app、com.xunmeng.pinduoduo、com.ximalaya.ting.android；跳过 10 款（已有同名规则组，不覆盖）——可在订阅页查看或删除
- [12-22 12:59:59]ℹ️ 🛡️ 豆瓣开屏误触治理（#2237）：上游订阅坐标点击组已默认停用，官方安全规则（文本/控件面，无坐标）已合入本地订阅——需要坐标兜底可在订阅页按应用重开
- [12-22 12:59:59]ℹ️ 📦 豆瓣开屏规则已升级至 v6（#2921 跳不过根治）：合入 667 结构化跳过钮 + 坐标级联自愈（首点不中按 0.125/0.135/0.17/0.20 链式补点，宽屏剔除 0.10 误触档）+ 点击时长加固（≥150ms 防短手势不注册），安全文本/控件面原样保留——可在订阅页查看或停用
- [12-22 12:59:59]ℹ️ 📦 豆瓣开屏规则已升级至 v7（#3018/#2986 误触根治）：盲坐标级联已全量剪除（点进广告根治——宁可不跳绝不点进广告），保留安全点击/结构化跳过钮/互动广告标记三层——可在订阅页查看或停用
- [12-22 12:59:59]ℹ️ 🛡️ 微信朋友圈误触治理（#2302）：上游订阅朋友圈规则组已默认停用（头像启发式坐标 + 任意页返回键 = 误触源），官方精准版已合入本地订阅（默认关：文字/结构点击 + 隐藏广告标记坐标限 3 次 + 返回键只救广告落地页）——需要朋友圈广告跳过的请在订阅页开启官方组
- [12-22 12:59:59]ℹ️ 🛡️ 拼多多 back 误触治理（#2804）：上游订阅弹窗广告规则组已默认停用（返回键动作挂在首页主框架上——点个人中心被弹回首页的误触源），官方安全版已合入本地订阅（只点结构关闭钮，绝不按返回键）——需要弹窗跳过的请在订阅页开启安全版组
- [12-22 12:59:59]ℹ️ 📦 微信小程序广告规则已升级至 v9（#2816 提速 + #2817 变体）：插屏广告命中即点（不再等 0.8 秒——恢复「开屏就跳」）+ 激励视频新增 vid 关闭钮变体——可在订阅页查看或停用
- [12-22 12:59:59]ℹ️ 📦 微信朋友圈广告规则已默认开启（v13 批次，#3030/#2969/#2967 修复）：精准点击 + 隐藏广告标记坐标限 3 次 + 返回键只救广告落地页（误触红线原样）——不想跳朋友圈广告可在订阅规则页停用本组
- [12-22 12:59:59]ℹ️ 🧱 规则未参与评估（com.oplus.appdetail）：已停用组[功能类-自动安装应用/功能类-安装中高风险应用] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动安装应用","功能类-安装中高风险应用"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-22 12:59:59]ℹ️ ✅ 全局规则组审计：3 组启用、全局规则 4 条——开屏广告-全局链路健康（普通应用由全局组兜底命中）
- [12-22 13:00:10]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-22 15:15:46]ℹ️ ⚡ 执行动作（小黑记账 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/event/fresh/153ms {"kind":"action_performed","message":"⚡ 执行动作（小黑记账 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/event/fresh/153ms","actionType":"clickNode","result":true,"durationMs":92…
- [12-22 15:15:53]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.xhs.xiaohei）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 15:16:00]ℹ️ ✅ 跳过结果确认（com.xhs.xiaohei · 开屏广告-全局 · 规则）：目标消失+页面切换 · 14164ms 内取得证据 · E1-61zt4 {"eventId":"E1-61zt4","appId":"com.xhs.xiaohei","activityId":"org.example.kotlin.android.ro.ios.ui.SplashActivity","groupName":"开屏广告-全局","ruleName":"","evidence…
- [12-22 15:16:08]ℹ️ ❓ 规则未命中（com.xhs.xiaohei）：145 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · query_child_unavailable×16 · not_matched×121 · node_unavailable×8 · 样本[规则2] ——上传日志可帮我们补规则 {"activityId":"org.example.kotlin.android.ro.ios.ui.MainActivity","windowStartMs":1797923760347,"scans":145,"statuses":{"query_child_unavailable":16,"not_matche…
- [12-22 15:16:26]ℹ️ ❓ 规则未命中（com.xhs.xiaohei）：25 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×15 · node_unavailable×5 · MatchTimeout×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"org.example.kotlin.android.ro.ios.ui.MainActivity","windowStartMs":1797923768483,"scans":25,"statuses":{"not_matched":15,"node_unavailable":5,"Ma…
- [12-22 15:16:35]ℹ️ ❓ 规则未命中（com.xhs.xiaohei）：133 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · query_child_unavailable×7 · not_matched×102 · node_unavailable×24 · 样本[规则2] ——上传日志可帮我们补规则 {"activityId":"org.example.kotlin.android.ro.ios.ui.MainActivity","windowStartMs":1797923786655,"scans":133,"statuses":{"query_child_unavailable":7,"not_matched…
- [12-22 15:16:48]ℹ️ ❓ 规则未命中（com.xhs.xiaohei）：20 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×10 · node_unavailable×5 · MatchTimeout×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"org.example.kotlin.android.ro.ios.ui.MainActivity","windowStartMs":1797923795157,"scans":20,"statuses":{"not_matched":10,"node_unavailable":5,"Ma…
- [12-22 15:16:56]ℹ️ ❓ 规则未命中（com.xhs.xiaohei）：148 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · query_child_unavailable×6 · not_matched×131 · node_unavailable×11 · 样本[规则2] ——上传日志可帮我们补规则 {"activityId":"org.example.kotlin.android.ro.ios.ui.MainActivity","windowStartMs":1797923808473,"scans":148,"statuses":{"query_child_unavailable":6,"not_matched…
- [12-22 15:16:59]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.xhs.xiaohei）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 15:27:41]ℹ️ ❓ 规则未命中（com.taobao.live）：91 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×89 · query_child_unavailable×2 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.taobao.live.h5.BrowserUpperActivity","windowStartMs":1797924452950,"scans":91,"statuses":{"not_matched":89,"query_child_unavailable":2},"grou…
- [12-22 15:27:43]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.taobao.live）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 16:09:19]ℹ️ 🧱 规则未参与评估（com.paget96.batteryguru）：已停用组[局部广告-卡片广告/全屏广告] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["局部广告-卡片广告","全屏广告"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-22 16:09:27]ℹ️ ❓ 规则未命中（com.paget96.batteryguru）：151 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · query_child_unavailable×1 · not_matched×150 · 样本[规则1] ——上传日志可帮我们补规则 {"activityId":"com.paget96.batteryguru.activities.SplashScreen","windowStartMs":1797926959341,"scans":151,"statuses":{"query_child_unavailable":1,"not_matched":…
- [12-22 16:09:29]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.paget96.batteryguru）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 16:09:35]ℹ️ ❓ 规则未命中（com.taobao.live）：20 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · query_child_unavailable×2 · not_matched×9 · MatchTimeout×9 · 样本[规则2] ——上传日志可帮我们补规则 {"activityId":"com.taobao.live.h5.BrowserUpperActivity","windowStartMs":1797924461391,"scans":20,"statuses":{"query_child_unavailable":2,"not_matched":9,"MatchT…
- [12-22 16:09:39]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-22 16:09:44]ℹ️ ❓ 规则未命中（com.taobao.live）：4 轮评估未命中 · 组[订阅667·开屏广告-全局] · not_matched×4 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.taobao.live.h5.BrowserUpperActivity","windowStartMs":1797926975318,"scans":4,"statuses":{"not_matched":4},"groups":["订阅667·开屏广告-全局"],"sampleR…
- [12-22 16:09:52]ℹ️ ❓ 规则未命中（com.taobao.live）：101 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×98 · query_child_unavailable×3 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.taobao.live.h5.BrowserUpperActivity","windowStartMs":1797926984589,"scans":101,"statuses":{"not_matched":98,"query_child_unavailable":3},"gro…
- [12-22 16:09:53]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.taobao.live）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 16:10:01]ℹ️ ❓ 规则未命中（com.taobao.live）：13 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · query_child_unavailable×2 · not_matched×2 · MatchTimeout×9 · 样本[规则2] ——上传日志可帮我们补规则 {"activityId":"com.taobao.live.h5.BrowserUpperActivity","windowStartMs":1797926992864,"scans":13,"statuses":{"query_child_unavailable":2,"not_matched":2,"MatchT…
- [12-22 16:10:09]ℹ️ ❓ 规则未命中（com.taobao.live）：87 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×85 · query_child_unavailable×2 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.taobao.live.h5.BrowserUpperActivity","windowStartMs":1797927001381,"scans":87,"statuses":{"not_matched":85,"query_child_unavailable":2},"grou…
- [12-22 16:10:53]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.taobao.live）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 16:11:54]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.taobao.live）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 16:12:55]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.taobao.live）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 16:14:00]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.taobao.live）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 16:14:12]ℹ️ ❓ 规则未命中（com.taobao.live）：24 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×19 · MatchTimeout×5 · 样本[规则1] ——上传日志可帮我们补规则 {"activityId":"com.taobao.live.TaoLiveVideoActivity","windowStartMs":1797927009432,"scans":24,"statuses":{"not_matched":19,"MatchTimeout":5},"groups":["订阅667·开屏…
- [12-22 16:14:20]ℹ️ ❓ 规则未命中（com.taobao.live）：123 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×109 · node_unavailable×12 · query_child_unavailable×2 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.taobao.live.TaoLiveVideoActivity","windowStartMs":1797927252354,"scans":123,"statuses":{"not_matched":109,"node_unavailable":12,"query_child_…
- [12-22 16:15:00]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.taobao.live）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 16:16:05]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.taobao.live）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 16:16:12]ℹ️ ❓ 规则未命中（com.taobao.live）：30 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×24 · node_unavailable×1 · MatchTimeout×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.taobao.live.TaoLiveVideoActivity","windowStartMs":1797927260660,"scans":30,"statuses":{"not_matched":24,"node_unavailable":1,"MatchTimeout":5…
- [12-22 16:16:20]ℹ️ ❓ 规则未命中（com.taobao.live）：115 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×96 · node_unavailable×19 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.taobao.live.TaoLiveVideoActivity","windowStartMs":1797927372422,"scans":115,"statuses":{"not_matched":96,"node_unavailable":19},"groups":["订阅…
- [12-22 16:17:08]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.taobao.live）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 16:18:08]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.taobao.live）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 16:19:08]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.taobao.live）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 16:20:08]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.taobao.live）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 16:21:09]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.taobao.live）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 16:22:10]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.taobao.live）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 16:23:11]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.taobao.live）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 16:23:12]ℹ️ ❓ 规则未命中（com.taobao.live）：24 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×14 · node_unavailable×5 · MatchTimeout×5 · 样本[规则1] ——上传日志可帮我们补规则 {"activityId":"com.taobao.live.TaoLiveVideoActivity","windowStartMs":1797927380426,"scans":24,"statuses":{"not_matched":14,"node_unavailable":5,"MatchTimeout":5…
- [12-22 16:23:20]ℹ️ ❓ 规则未命中（com.taobao.live）：118 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×104 · node_unavailable×14 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.taobao.live.TaoLiveVideoActivity","windowStartMs":1797927792447,"scans":118,"statuses":{"not_matched":104,"node_unavailable":14},"groups":["订…
- [12-22 16:24:12]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.taobao.live）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 16:25:12]ℹ️ ❓ 规则未命中（com.taobao.live）：25 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×15 · node_unavailable×5 · MatchTimeout×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.taobao.live.TaoLiveVideoActivity","windowStartMs":1797927800483,"scans":25,"statuses":{"not_matched":15,"node_unavailable":5,"MatchTimeout":5…
- [12-22 16:25:20]ℹ️ ❓ 规则未命中（com.taobao.live）：112 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×96 · node_unavailable×16 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.taobao.live.TaoLiveVideoActivity","windowStartMs":1797927912425,"scans":112,"statuses":{"not_matched":96,"node_unavailable":16},"groups":["订阅…
- [12-22 16:25:23]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.taobao.live）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 16:26:28]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.taobao.live）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 16:27:12]ℹ️ ❓ 规则未命中（com.taobao.live）：30 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · node_unavailable×10 · not_matched×15 · MatchTimeout×5 ——上传日志可帮我们补规则 {"activityId":"com.taobao.live.TaoLiveVideoActivity","windowStartMs":1797927920611,"scans":30,"statuses":{"node_unavailable":10,"not_matched":15,"MatchTimeout":…
- [12-22 16:27:20]ℹ️ ❓ 规则未命中（com.taobao.live）：116 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×96 · node_unavailable×20 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.taobao.live.TaoLiveVideoActivity","windowStartMs":1797928032431,"scans":116,"statuses":{"not_matched":96,"node_unavailable":20},"groups":["订阅…
- [12-22 16:27:33]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.taobao.live）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 16:28:38]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.taobao.live）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 16:28:39]ℹ️ ❓ 规则未命中（com.xhs.xiaohei）：20 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · node_unavailable×5 · not_matched×10 · MatchTimeout×5 ——上传日志可帮我们补规则 {"activityId":"org.example.kotlin.android.ro.ios.ui.MainActivity","windowStartMs":1797923816832,"scans":20,"statuses":{"node_unavailable":5,"not_matched":10,"Ma…
- [12-22 16:28:39]ℹ️ ❓ 规则未命中（com.taobao.live）：35 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×23 · node_unavailable×7 · MatchTimeout×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.taobao.live.TaoLiveVideoActivity","windowStartMs":1797928040640,"scans":35,"statuses":{"not_matched":23,"node_unavailable":7,"MatchTimeout":5…
- [12-22 16:28:39]ℹ️ ❓ 规则未命中（com.paget96.batteryguru）：25 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×20 · MatchTimeout×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"activities.MainActivity","windowStartMs":1797926967588,"scans":25,"statuses":{"not_matched":20,"MatchTimeout":5},"groups":["订阅667·开屏广告-全局","订阅667…

## 4. 异常与失败
- [12-22 12:58:46] 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := false，与首页「暂停防护」按钮语义一致）
- [12-22 12:59:06] 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := true，与首页「暂停防护」按钮语义一致）
- 上次崩溃堆栈: 无

## 5. 统计摘要
- 详细窗口(120 条内): 执行动作 1 · 动作失败 0 · 匹配未命中汇总 25 · 记录共 80 条
- 失败原因链: 规则未参与评估 7 · 点击后广告疑似仍在 0 · 引擎闸门拦截 23
- 跳过结果链: 已确认广告消失 1 · 结果未确认 0（eventId 关联动作行）
- 匹配性能窗口(最近样本): 事件→动作 153/153(n=1) · 事件→首扫 1171/4299(n=64) · 动作API耗时 92/92(n=1)（p50/p95, ms）
- 检出通道窗口: 命中 n=1〔event 1〕｜地板补偿派发 729 次
- 应用触发榜: 小黑记账(com.xhs.xiaohei) 1 次（动作执行口径，非确认跳过）

## 6. 日志说明
- 采集范围: 详细引擎日志表(上限 1200 条,本次取最近 120 条) + 触发记录表(上限 500 条,本次取 30 条) + 崩溃存档(≤20 份,非删除式读取)
- 统计口径: 「进程本次启动」计数为本次进程生命周期累计;「窗口」指本次上传所取日志条数范围;能耗口径与 7.15.14 一致(系数估算,非实测)
- 失败诊断链: 规则未参与评估(停用/不兼容/版本门槛/页面不适用) · 规则未命中(含首个未命中样本) · 动作失败(细分节点不可见/拒绝点击/手势缺失) · 点击后广告疑似仍在(代理信号) · 引擎闸门拦截
- 跳过结果状态机(v8.1.1): 动作成功后 8s 观察窗内——同规则不再命中或页面切换 → splash_dismissed；无后续证据 → result_unknown；同规则再次命中 → action_no_effect 链。同一 eventId 贯穿动作行与结果行
- 性能口径: p50/p95 为最近 64 个样本的分布，事件→动作为「事件到达→动作完成」粗口径（含排队），扫描→命中为单轮扫描内首个命中耗时
- 口径说明(v8.1.8): 「执行动作/触发/累计触发」= 动作执行成功，不等于广告确认消失；只有「已确认广告消失」才是确认口径（动作行与结果行经 eventId 关联）
- 脱敏说明: 手机号/身份证/邮箱/IPv4 在提交前后双层脱敏;屏幕内容不会上传;订阅与规则数据仅含包名/类名/选择器文本
