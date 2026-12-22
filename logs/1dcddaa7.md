<!-- skip-ad-record:{"schema":2,"type":"engine-log","device":"1dcddaa7","model":"realme RMX3461","android":"12","sdk":31,"ver":"2.1.47","code":97900,"ch":"72小时自动","at":"2026-12-22T07:19:10Z"} -->

## 0. 批次历史（本设备上传事务日志，最近 1 次）
| 时间 | 版本 | 动作 | 确认消失 | 未命中 | 失败 |
|---|---|---|---|---|---|
| 2026-12-22 15:19 | v2.1.47 | 1 | 0 | 12 | 0 |

## 1. 基本环境
- 应用: 开屏卫士 v2.1.47 (97900) · 通道 gkd
- 设备: realme RMX3461 (RE548B), Android 12 (SDK 31)
- 上传设备号: 1dcddaa7（安装内稳定随机标识，用于日志归并关联，非硬件标识）
- 引擎状态: 无障碍服务运行中
- 上传时前台应用: 
- 进程本次启动: 无障碍事件 2642 · 规则扫描 353 · 拦截总数(累计) 1
- 上传通道: 72小时自动
- 能耗估算: 835 µWh（事件 2642×0.22 + 扫描 353×0.72，系数估算非实测）

## 2. 最新触发记录（最多 30 条）
- [12-22 14:19:57] ⚡ 执行动作（浏览器 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/event/fresh/246ms {"kind":"action_performed","message":"⚡ 执行动作（浏览器 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/event/fresh/246ms","actionType":"clickNode","result":true,"durationMs":199… · 🔁点击后广告疑似仍在

## 3. 详细执行记录（引擎日志最近 120 条，时间正序；表内保留最近 1200 条）
- [12-22 14:18:04]ℹ️ 🧩 内嵌订阅已启用：id667的GKD订阅🚀（id=667 · 1014 款应用）
- [12-22 14:18:04]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-22 14:18:04]ℹ️ 📦 厂商预装应用补充规则已合入本地订阅（批次 v6）：新增 9 款：com.hihonor.cloudmusic、com.hihonor.youku.video、com.hihonor.health、cn.longniu.pages、com.chuange.youjia、com.yxl.medicinemanager、com.zhaopin.social、com.douban.frodo、com
- [12-22 14:18:04]ℹ️ 🛡️ 豆瓣开屏误触治理（#2237）：上游订阅坐标点击组已默认停用，官方安全规则（文本/控件面，无坐标）已合入本地订阅——需要坐标兜底可在订阅页按应用重开
- [12-22 14:18:04]ℹ️ 🛡️ 微信朋友圈误触治理（#2302）：上游订阅朋友圈规则组已默认停用（头像启发式坐标 + 任意页返回键 = 误触源），官方精准版已合入本地订阅（默认关：文字/结构点击 + 隐藏广告标记坐标限 3 次 + 返回键只救广告落地页）——需要朋友圈广告跳过的请在订阅页开启官方组
- [12-22 14:18:09]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-22 14:18:13]ℹ️ 🔔 发现新版本 v2.1.47（顶部横幅已提示，下载见「版本」页）
- [12-22 14:18:14]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-22 14:19:11]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-22 14:19:11]ℹ️ 📦 厂商预装应用补充规则已合入本地订阅（批次 v13）：新增 5 款：com.tencent.mm、com.eg.android.AlipayGphone、cn.com.yunma.school.app、com.xunmeng.pinduoduo、com.ximalaya.ting.android；跳过 9 款（已有同名规则组，不覆盖）——可在订阅页查看或删除
- [12-22 14:19:11]⚠️ 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := false，与首页「暂停防护」按钮语义一致）
- [12-22 14:19:11]ℹ️ 🛡️ 豆瓣开屏误触治理（#2237）：上游订阅坐标点击组已默认停用，官方安全规则（文本/控件面，无坐标）已合入本地订阅——需要坐标兜底可在订阅页按应用重开
- [12-22 14:19:11]ℹ️ 📦 豆瓣开屏规则已升级至 v6（#2921 跳不过根治）：合入 667 结构化跳过钮 + 坐标级联自愈（首点不中按 0.125/0.135/0.17/0.20 链式补点，宽屏剔除 0.10 误触档）+ 点击时长加固（≥150ms 防短手势不注册），安全文本/控件面原样保留——可在订阅页查看或停用
- [12-22 14:19:11]ℹ️ 📦 豆瓣开屏规则已升级至 v7（#3018/#2986 误触根治）：盲坐标级联已全量剪除（点进广告根治——宁可不跳绝不点进广告），保留安全点击/结构化跳过钮/互动广告标记三层——可在订阅页查看或停用
- [12-22 14:19:11]ℹ️ 🛡️ 微信朋友圈误触治理（#2302）：上游订阅朋友圈规则组已默认停用（头像启发式坐标 + 任意页返回键 = 误触源），官方精准版已合入本地订阅（默认关：文字/结构点击 + 隐藏广告标记坐标限 3 次 + 返回键只救广告落地页）——需要朋友圈广告跳过的请在订阅页开启官方组
- [12-22 14:19:11]ℹ️ 🛡️ 拼多多 back 误触治理（#2804）：上游订阅弹窗广告规则组已默认停用（返回键动作挂在首页主框架上——点个人中心被弹回首页的误触源），官方安全版已合入本地订阅（只点结构关闭钮，绝不按返回键）——需要弹窗跳过的请在订阅页开启安全版组
- [12-22 14:19:11]ℹ️ 📦 微信朋友圈广告规则已默认开启（v13 批次，#3030/#2969/#2967 修复）：精准点击 + 隐藏广告标记坐标限 3 次 + 返回键只救广告落地页（误触红线原样）——不想跳朋友圈广告可在订阅规则页停用本组
- [12-22 14:19:11]ℹ️ ⏸ 防护已暂停（暂停期间不匹配不点击）
- [12-22 14:19:14]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-22 14:19:26]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-22 14:19:26]ℹ️ ✅ 全局规则组审计：3 组启用、全局规则 4 条——开屏广告-全局链路健康（普通应用由全局组兜底命中）
- [12-22 14:19:27]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-22 14:19:27]ℹ️ ⏸️ 扫描未执行（matching_disabled）——引擎闸门拦截，广告不会被处理
- [12-22 14:19:31]⚠️ 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := true，与首页「暂停防护」按钮语义一致）
- [12-22 14:19:39]ℹ️ 🧭 应用暂无规则（com.oplus.securitypermission）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-22 14:19:42]ℹ️ 🧭 应用暂无规则（com.oplus.battery）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-22 14:19:50]ℹ️ ⚙️ 后台隐藏 → 开
- [12-22 14:19:55]ℹ️ 🧭 应用暂无规则（com.coloros.smartsidebar）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-22 14:19:57]ℹ️ ⚡ 执行动作（浏览器 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/event/fresh/246ms {"kind":"action_performed","message":"⚡ 执行动作（浏览器 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/event/fresh/246ms","actionType":"clickNode","result":true,"durationMs":199…
- [12-22 14:19:57]⚠️ 🔁 点击后广告疑似仍在（com.heytap.browser · 开屏广告-全局 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E1-427pu ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-22 14:20:06]ℹ️ 🧱 规则未参与评估（com.heytap.market）：已停用组[更新提示/局部广告-右下角广告悬浮卡片] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["更新提示","局部广告-右下角广告悬浮卡片"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-22 14:20:06]ℹ️ ❔ 跳过结果未确认（com.heytap.browser · 开屏广告-全局 · 规则）：观察窗内无后续评估证据（页面可能已切换但无规则活动）· E1-427pu {"eventId":"E1-427pu","appId":"com.heytap.browser","activityId":"com.android.browser.BrowserActivity","groupName":"开屏广告-全局","ruleName":"","evidence":"none","suc…
- [12-22 14:20:19]ℹ️ ❓ 规则未命中（com.heytap.browser）：44 轮评估未命中 · 组[订阅667·开屏广告-全局] · query_child_unavailable×5 · not_matched×39 · 样本[规则2] ——上传日志可帮我们补规则 {"activityId":"com.android.browser.BrowserActivity","windowStartMs":1797920411560,"scans":44,"statuses":{"query_child_unavailable":5,"not_matched":39},"groups":…
- [12-22 14:20:31]ℹ️ ❓ 规则未命中（com.heytap.browser）：8 轮评估未命中 · 组[订阅667·开屏广告-全局] · not_matched×8 · 样本[规则1] ——上传日志可帮我们补规则 {"activityId":"com.android.browser.BrowserActivity","windowStartMs":1797920419568,"scans":8,"statuses":{"not_matched":8},"groups":["订阅667·开屏广告-全局"],"sampleRule"…
- [12-22 14:20:48]ℹ️ 🧱 规则未参与评估（com.kuaishou.nebula）：已停用组[全屏广告-朋友推荐弹窗/全屏广告/全屏广告-个人主页弹窗 等10组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告-朋友推荐弹窗","全屏广告","全屏广告-个人主页弹窗","分段广告-悬浮广告","评价提示","功能类-刷到推广视频时[上滑]","局部广告-用户资料页广告","功能类-刷到直播时[上滑]","权限提示-通讯录权限","…
- [12-22 14:20:52]ℹ️ 🧭 应用暂无规则（com.sohu.inputmethod.sogouoem）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-22 14:20:56]ℹ️ ❓ 规则未命中（com.kuaishou.nebula）：49 轮评估未命中 · 组[订阅667·开屏广告 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×34 · node_unavailable×15 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1797920448719,"scans":49,"statuses":{"not_matched":34,"node_unavailable":15},"groups":["订阅667·开屏…
- [12-22 14:20:58]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.kuaishou.nebula）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 14:22:11]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.kuaishou.nebula）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 14:22:34]ℹ️ 🧱 规则未参与评估（com.xunmeng.pinduoduo）：已停用组[更新提示/全屏广告-弹窗广告/局部广告-悬浮广告 等26组] · 当前页面(MainFrameActivity)不适用规则 2 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["更新提示","全屏广告-弹窗广告","局部广告-悬浮广告","局部广告-商品详情页视频讲解窗口","功能类-多多视频每日自动签到","功能类-[上滑]继续看视频","功能类-发送图片时自动勾选原图","全屏广告-下单后出现的弹窗",…
- [12-22 14:22:41]ℹ️ ❓ 规则未命中（com.heytap.browser）：29 轮评估未命中 · 组[订阅667·开屏广告-全局] · not_matched×28 · query_child_unavailable×1 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.android.browser.BrowserActivity","windowStartMs":1797920431156,"scans":29,"statuses":{"not_matched":28,"query_child_unavailable":1},"groups":…
- [12-22 14:24:21]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-22 14:46:38]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-22 14:46:38]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-22 14:48:39]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-22 15:11:14]ℹ️ 🧭 应用暂无规则（com.coloros.smartsidebar）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-22 15:11:16]ℹ️ 🧱 规则未参与评估（com.ss.android.ugc.aweme）：已停用组[局部广告/更新提示-关闭更新弹窗/功能类-自动[查看原图] 等30组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["局部广告","更新提示-关闭更新弹窗","功能类-自动[查看原图]","权限提示-通知权限","功能类-自动勾选原图","其他-休息提醒","全屏广告-小组件弹窗","全屏广告","权限提示-录音权限","权限提示-通讯录权限","…
- [12-22 15:11:24]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme）：54 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×54 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.main.MainActivity","windowStartMs":1797923476542,"scans":54,"statuses":{"not_matched":54},"groups":["订阅667·开屏广告"],"sampl…
- [12-22 15:11:26]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 15:11:39]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-22 15:11:41]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme）：7 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×7 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.main.MainActivity","windowStartMs":1797923484847,"scans":7,"statuses":{"not_matched":7},"groups":["订阅667·开屏广告"],"sampleR…
- [12-22 15:11:49]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme）：46 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×46 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.main.MainActivity","windowStartMs":1797923501232,"scans":46,"statuses":{"not_matched":46},"groups":["订阅667·开屏广告"],"sampl…
- [12-22 15:12:27]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 15:13:27]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 15:14:21]ℹ️ 🧭 应用暂无规则（com.sohu.inputmethod.sogouoem）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-22 15:14:27]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 15:15:28]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 15:16:28]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 15:17:28]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 15:18:29]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 15:19:10]ℹ️ ❓ 规则未命中（com.heytap.market）：4 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×4 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.heytap.market.activity.MainActivity","windowStartMs":1797920406032,"scans":4,"statuses":{"not_matched":4},"groups":["订阅667·开屏广告"],"sampleRule…
- [12-22 15:19:10]ℹ️ ❓ 规则未命中（com.heytap.browser）：6 轮评估未命中 · 组[订阅667·开屏广告-全局] · node_unavailable×6 ——上传日志可帮我们补规则 {"activityId":"com.android.browser.BrowserActivity","windowStartMs":1797920561314,"scans":6,"statuses":{"node_unavailable":6},"groups":["订阅667·开屏广告-全局"]}
- [12-22 15:19:10]ℹ️ ❓ 规则未命中（com.kuaishou.nebula）：21 轮评估未命中 · 组[订阅667·更新提示-全局 / 订阅667·青少年模式-全局 / 订阅667·开屏广告] · not_matched×18 · MatchTimeout×3 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.plugin.search.SearchActivity","windowStartMs":1797920456795,"scans":21,"statuses":{"not_matched":18,"MatchTimeout":3},"groups":["订阅667…
- [12-22 15:19:10]ℹ️ ❓ 规则未命中（com.xunmeng.pinduoduo）：24 轮评估未命中 · 组[订阅667·开屏广告 / 本地·全屏广告-弹窗广告（安全版）] · not_matched×24 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.xunmeng.pinduoduo.ui.activity.MainFrameActivity","windowStartMs":1797920554879,"scans":24,"statuses":{"not_matched":24},"groups":["订阅667·开屏广告…
- [12-22 15:19:10]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme）：143 轮评估未命中（节流汇总：3 窗口同款 · 自 1797923509820） · 组[订阅667·开屏广告] · not_matched×143 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.main.MainActivity","windowStartMs":1797923509820,"scans":143,"statuses":{"not_matched":143},"groups":["订阅667·开屏广告"],"sam…

## 4. 异常与失败
- [12-22 14:19:11] 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := false，与首页「暂停防护」按钮语义一致）
- [12-22 14:19:31] 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := true，与首页「暂停防护」按钮语义一致）
- [12-22 14:19:57] 🔁 点击后广告疑似仍在（com.heytap.browser · 开屏广告-全局 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E1-427pu ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- 上次崩溃堆栈: 无

## 5. 统计摘要
- 详细窗口(120 条内): 执行动作 1 · 动作失败 0 · 匹配未命中汇总 12 · 记录共 65 条
- 失败原因链: 规则未参与评估 9 · 点击后广告疑似仍在 1 · 引擎闸门拦截 14
- 跳过结果链: 已确认广告消失 0 · 结果未确认 1（eventId 关联动作行）
- 匹配性能窗口(最近样本): 事件→动作 246/246(n=1) · 事件→首扫 18/801(n=64) · 动作API耗时 199/199(n=1)（p50/p95, ms）
- 检出通道窗口: 命中 n=1〔event 1〕｜地板补偿派发 633 次
- 应用触发榜: 浏览器(com.heytap.browser) 1 次（动作执行口径，非确认跳过）

## 6. 日志说明
- 采集范围: 详细引擎日志表(上限 1200 条,本次取最近 120 条) + 触发记录表(上限 500 条,本次取 30 条) + 崩溃存档(≤20 份,非删除式读取)
- 统计口径: 「进程本次启动」计数为本次进程生命周期累计;「窗口」指本次上传所取日志条数范围;能耗口径与 7.15.14 一致(系数估算,非实测)
- 失败诊断链: 规则未参与评估(停用/不兼容/版本门槛/页面不适用) · 规则未命中(含首个未命中样本) · 动作失败(细分节点不可见/拒绝点击/手势缺失) · 点击后广告疑似仍在(代理信号) · 引擎闸门拦截
- 跳过结果状态机(v8.1.1): 动作成功后 8s 观察窗内——同规则不再命中或页面切换 → splash_dismissed；无后续证据 → result_unknown；同规则再次命中 → action_no_effect 链。同一 eventId 贯穿动作行与结果行
- 性能口径: p50/p95 为最近 64 个样本的分布，事件→动作为「事件到达→动作完成」粗口径（含排队），扫描→命中为单轮扫描内首个命中耗时
- 口径说明(v8.1.8): 「执行动作/触发/累计触发」= 动作执行成功，不等于广告确认消失；只有「已确认广告消失」才是确认口径（动作行与结果行经 eventId 关联）
- 脱敏说明: 手机号/身份证/邮箱/IPv4 在提交前后双层脱敏;屏幕内容不会上传;订阅与规则数据仅含包名/类名/选择器文本
