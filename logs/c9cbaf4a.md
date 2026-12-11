<!-- skip-ad-record:{"schema":2,"type":"engine-log","device":"c9cbaf4a","model":"Xiaomi 24129PN74C","android":"17","sdk":37,"ver":"2.1.28","code":95000,"ch":"72小时自动","at":"2026-12-11T08:37:26Z"} -->

## 0. 批次历史（本设备上传事务日志，最近 1 次）
| 时间 | 版本 | 动作 | 确认消失 | 未命中 | 失败 |
|---|---|---|---|---|---|
| 2026-12-11 16:37 | v2.1.28 | 3 | 1 | 15 | 0 |

## 1. 基本环境
- 应用: 开屏卫士 v2.1.28 (95000) · 通道 gkd
- 设备: Xiaomi 24129PN74C (dada), Android 17 (SDK 37)
- 上传设备号: c9cbaf4a（安装内稳定随机标识，用于日志归并关联，非硬件标识）
- 引擎状态: 无障碍服务运行中
- 上传时前台应用: 
- 进程本次启动: 无障碍事件 2515 · 规则扫描 450 · 拦截总数(累计) 3
- 上传通道: 72小时自动
- 能耗估算: 877 µWh（事件 2515×0.22 + 扫描 450×0.72，系数估算非实测）

## 2. 最新触发记录（最多 30 条）
- [12-11 16:29:31] ⚡ 执行动作（羊跳跳 · 开屏广告-全局 · 规则）：clickCenter · 成功 {"kind":"action_performed","message":"⚡ 执行动作（羊跳跳 · 开屏广告-全局 · 规则）：clickCenter · 成功","actionType":"clickCenter","result":true,"durationMs":105,"subsId":667,"subsV… · ❔结果未确认
- [12-11 16:29:29] ⚡ 执行动作（羊跳跳 · 开屏广告-全局 · 规则）：clickCenter · 成功 {"kind":"action_performed","message":"⚡ 执行动作（羊跳跳 · 开屏广告-全局 · 规则）：clickCenter · 成功","actionType":"clickCenter","result":true,"durationMs":105,"subsId":667,"subsV… · 🔁点击后广告疑似仍在
- [12-11 16:28:27] ⚡ 执行动作（彩虹多多 · 开屏广告-全局 · 规则）：clickCenter · 成功 {"kind":"action_performed","message":"⚡ 执行动作（彩虹多多 · 开屏广告-全局 · 规则）：clickCenter · 成功","actionType":"clickCenter","result":true,"durationMs":109,"subsId":667,"subs… · 🔁点击后广告疑似仍在

## 3. 详细执行记录（引擎日志最近 120 条，时间正序；表内保留最近 1200 条）
- [12-11 16:07:26]ℹ️ 🧩 内嵌订阅已启用：id667的GKD订阅🚀（id=667 · 1014 款应用）
- [12-11 16:07:26]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-11 16:07:26]ℹ️ 📦 厂商预装应用补充规则已合入本地订阅（批次 v6）：新增 9 款：com.hihonor.cloudmusic、com.hihonor.youku.video、com.hihonor.health、cn.longniu.pages、com.chuange.youjia、com.yxl.medicinemanager、com.zhaopin.social、com.douban.frodo、com
- [12-11 16:07:26]ℹ️ 🛡️ 豆瓣开屏误触治理（#2237）：上游订阅坐标点击组已默认停用，官方安全规则（文本/控件面，无坐标）已合入本地订阅——需要坐标兜底可在订阅页按应用重开
- [12-11 16:07:26]ℹ️ 🛡️ 微信朋友圈误触治理（#2302）：上游订阅朋友圈规则组已默认停用（头像启发式坐标 + 任意页返回键 = 误触源），官方精准版已合入本地订阅（默认关：文字/结构点击 + 隐藏广告标记坐标限 3 次 + 返回键只救广告落地页）——需要朋友圈广告跳过的请在订阅页开启官方组
- [12-11 16:07:30]ℹ️ 🔔 发现新版本 v2.1.32（顶部横幅已提示，下载见「版本」页）
- [12-11 16:07:32]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-11 16:25:20]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-11 16:25:24]ℹ️ ⚙️ 后台隐藏 → 开
- [12-11 16:27:35]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-11 16:27:35]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-11 16:27:38]ℹ️ 🧭 应用暂无规则（com.miui.securitycenter）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-11 16:27:38]ℹ️ 🧱 规则未参与评估（com.miui.securitycenter）：已停用组[功能类-USB安装应用,自动点击[继续安装]/功能类-禁止获取定位/功能类-使用返回退出时直接点击[退出] 等10组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-USB安装应用,自动点击[继续安装]","功能类-禁止获取定位","功能类-使用返回退出时直接点击[退出]","功能类-电量已低于20%","功能类-高敏感权限自动确定","功能类-应用信息页-自启动提示","功能类-自动允…
- [12-11 16:27:58]ℹ️ 🧭 应用暂无规则（li.songe.gkd）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-11 16:28:14]ℹ️ ⚙️ 触发提示小气泡 → 开
- [12-11 16:28:15]ℹ️ ⚙️ 经典提示样式 → 开
- [12-11 16:28:23]ℹ️ 🧭 应用暂无规则（com.miui.personalassistant）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-11 16:28:23]ℹ️ 🧭 应用暂无规则（com.android.quicksearchbox）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-11 16:28:26]ℹ️ 🧱 规则未参与评估（com.ddyc.lotterytool）：已停用组[全屏广告-弹窗广告/权限提示-通知权限] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告-弹窗广告","权限提示-通知权限"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-11 16:28:27]ℹ️ ⚡ 执行动作（彩虹多多 · 开屏广告-全局 · 规则）：clickCenter · 成功 {"kind":"action_performed","message":"⚡ 执行动作（彩虹多多 · 开屏广告-全局 · 规则）：clickCenter · 成功","actionType":"clickCenter","result":true,"durationMs":109,"subsId":667,"subs…
- [12-11 16:28:28]⚠️ 🔁 点击后广告疑似仍在（com.ddyc.lotterytool · 开屏广告-全局 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E1-26dew ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-11 16:28:36]ℹ️ ✅ 跳过结果确认（com.ddyc.lotterytool · 开屏广告-全局 · 规则）：目标消失(同页规则不再命中) · 8246ms 内取得证据 · E1-26dew {"eventId":"E1-26dew","appId":"com.ddyc.lotterytool","activityId":"com.ddyc.lotterytool.module.startup.StartupActivity","groupName":"开屏广告-全局","ruleName":"","evi…
- [12-11 16:28:36]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ddyc.lotterytool）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-11 16:28:49]ℹ️ 🧱 规则未参与评估（com.tencent.mm）：已停用组[分段广告-朋友圈广告/分段广告-朋友圈广告/功能类-微信设备快捷登录 等46组] · 当前页面(LauncherUI)不适用规则 2 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-朋友圈广告","分段广告-朋友圈广告","功能类-微信设备快捷登录","功能类-自动授权登录","功能类-微信读书网页版扫码登录自动授权","功能类-自动领取红包","功能类-自动[关闭]已抢完的红包","功能类-自动[选…
- [12-11 16:29:29]ℹ️ ⚡ 执行动作（羊跳跳 · 开屏广告-全局 · 规则）：clickCenter · 成功 {"kind":"action_performed","message":"⚡ 执行动作（羊跳跳 · 开屏广告-全局 · 规则）：clickCenter · 成功","actionType":"clickCenter","result":true,"durationMs":105,"subsId":667,"subsV…
- [12-11 16:29:30]⚠️ 🔁 点击后广告疑似仍在（com.sheepskip.app · 开屏广告-全局 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E2-27p9n ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-11 16:29:31]ℹ️ ⚡ 执行动作（羊跳跳 · 开屏广告-全局 · 规则）：clickCenter · 成功 {"kind":"action_performed","message":"⚡ 执行动作（羊跳跳 · 开屏广告-全局 · 规则）：clickCenter · 成功","actionType":"clickCenter","result":true,"durationMs":105,"subsId":667,"subsV…
- [12-11 16:30:23]ℹ️ ❔ 跳过结果未确认（com.sheepskip.app · 开屏广告-全局 · 规则）：观察窗内无后续评估证据（页面可能已切换但无规则活动）· E3-27qbs {"eventId":"E3-27qbs","appId":"com.sheepskip.app","activityId":"com.sheepskip.app.MainActivity","groupName":"开屏广告-全局","ruleName":"","evidence":"none","successAt…
- [12-11 16:31:05]ℹ️ 🧭 应用暂无规则（miui.systemui.plugin）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-11 16:32:02]ℹ️ 🧱 规则未参与评估（com.android.contacts）：已停用组[全屏广告-弹窗广告/更新提示] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告-弹窗广告","更新提示"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-11 16:33:00]ℹ️ ❓ 规则未命中（io.github.wlmosv_png.wpaforge）：255 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×250 · node_unavailable×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"io.github.wlmosv_png.wpaforge.MainActivity","windowStartMs":1796977972737,"scans":255,"statuses":{"not_matched":250,"node_unavailable":5},"groups…
- [12-11 16:33:05]ℹ️ ⏸️ 扫描未执行（rules_not_alive · io.github.wlmosv_png.wpaforge）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-11 16:33:09]ℹ️ ❓ 规则未命中（io.github.wlmosv_png.wpaforge）：105 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×98 · MatchTimeout×5 · query_child_unavailable×2 · 样本[规则1] ——上传日志可帮我们补规则 {"activityId":"io.github.wlmosv_png.wpaforge.MainActivity","windowStartMs":1796977980738,"scans":105,"statuses":{"not_matched":98,"MatchTimeout":5,"query_child_…
- [12-11 16:33:17]ℹ️ ❓ 规则未命中（io.github.wlmosv_png.wpaforge）：214 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×205 · query_child_unavailable×4 · node_unavailable×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"io.github.wlmosv_png.wpaforge.MainActivity","windowStartMs":1796977989003,"scans":214,"statuses":{"not_matched":205,"query_child_unavailable":4,"…
- [12-11 16:34:06]ℹ️ ⏸️ 扫描未执行（rules_not_alive · io.github.wlmosv_png.wpaforge）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-11 16:35:51]ℹ️ ❓ 规则未命中（com.xhey.xcamera）：163 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · query_child_unavailable×5 · node_unavailable×14 · not_matched×144 ——上传日志可帮我们补规则 {"activityId":"com.xhey.xcamera.ui.camera.SplashActivity","windowStartMs":1796978143202,"scans":163,"statuses":{"query_child_unavailable":5,"node_unavailable":1…
- [12-11 16:35:59]ℹ️ 🧱 规则未参与评估（com.UCMobile）：已停用组[权限提示-通知权限] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["权限提示-通知权限"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-11 16:36:08]ℹ️ ❓ 规则未命中（com.UCMobile）：98 轮评估未命中 · 组[订阅667·开屏广告 / 订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局 / 订阅667·分段广告-信息流广告 / 订阅667·其他-请求添加桌面快捷方式弹窗] · node_unavailable×74 · PrerequisitePending×11 · not_matched {"activityId":"com.uc.browser.InnerUCMobile","windowStartMs":1796978159759,"scans":98,"statuses":{"node_unavailable":74,"PrerequisitePending":11,"not_matched":1…
- [12-11 16:36:16]ℹ️ ❓ 规则未命中（com.UCMobile）：102 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局 / 订阅667·分段广告-信息流广告 / 订阅667·开屏广告 / 订阅667·其他-请求添加桌面快捷方式弹窗] · node_unavailable×12 · PrerequisitePending×11 · not_matche {"activityId":"com.uc.browser.InnerUCMobile","windowStartMs":1796978168151,"scans":102,"statuses":{"node_unavailable":12,"PrerequisitePending":11,"not_matched":…
- [12-11 16:36:25]ℹ️ ❓ 规则未命中（com.UCMobile）：120 轮评估未命中 · 组[订阅667·开屏广告 / 订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局 / 订阅667·分段广告-信息流广告 / 订阅667·其他-请求添加桌面快捷方式弹窗] · MatchTimeout×84 · not_matched×20 · PrerequisitePending×12 {"activityId":"com.uc.browser.InnerUCMobile","windowStartMs":1796978176715,"scans":120,"statuses":{"MatchTimeout":84,"not_matched":20,"PrerequisitePending":12,"…
- [12-11 16:36:33]ℹ️ ❓ 规则未命中（com.UCMobile）：120 轮评估未命中 · 组[订阅667·开屏广告 / 订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局 / 订阅667·分段广告-信息流广告 / 订阅667·其他-请求添加桌面快捷方式弹窗] · MatchTimeout×84 · not_matched×24 · PrerequisitePending×12 {"activityId":"com.uc.browser.InnerUCMobile","windowStartMs":1796978185055,"scans":120,"statuses":{"MatchTimeout":84,"not_matched":24,"PrerequisitePending":12},…
- [12-11 16:37:26]ℹ️ ❓ 规则未命中（li.songe.gkd.plus）：145 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×139 · query_child_unavailable×6 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"li.gkd.app.MainActivity","windowStartMs":1796977758998,"scans":145,"statuses":{"not_matched":139,"query_child_unavailable":6},"groups":["订阅667·开屏…
- [12-11 16:37:26]ℹ️ ❓ 规则未命中（io.github.wumisc.antiburn）：30 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×30 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"io.github.wumisc.antiburn.MainActivity","windowStartMs":1796977823757,"scans":30,"statuses":{"not_matched":30},"groups":["订阅667·开屏广告-全局","订阅667·更…
- [12-11 16:37:26]ℹ️ ❓ 规则未命中（com.tencent.mm）：2 轮评估未命中 · 组[订阅667·开屏广告-微信小程序] · not_matched×2 · 样本[规则0] ——上传日志可帮我们补规则 {"windowStartMs":1796977861794,"scans":2,"statuses":{"not_matched":2},"groups":["订阅667·开屏广告-微信小程序"],"sampleRule":"规则0","sampleSelector":"[text=\"广告\" || text=\"…
- [12-11 16:37:26]ℹ️ ❓ 规则未命中（dev.idroid.panel）：135 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×135 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"dev.idroid.panel.MainActivity","windowStartMs":1796977939239,"scans":135,"statuses":{"not_matched":135},"groups":["订阅667·开屏广告-全局","订阅667·更新提示-全局"…
- [12-11 16:37:26]ℹ️ ❓ 规则未命中（io.github.wlmosv_png.wpaforge）：5 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · MatchTimeout×5 ——上传日志可帮我们补规则 {"activityId":"io.github.wlmosv_png.wpaforge.MainActivity","windowStartMs":1796977997174,"scans":5,"statuses":{"MatchTimeout":5},"groups":["订阅667·开屏广告-全局","订阅66…
- [12-11 16:37:26]ℹ️ ❓ 规则未命中（com.xhey.xcamera）：109 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×109 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.xhey.xcamera.ui.camera.picNew.PreviewActivity","windowStartMs":1796978151389,"scans":109,"statuses":{"not_matched":109},"groups":["订阅667·开屏广告…
- [12-11 16:37:26]ℹ️ ❓ 规则未命中（com.UCMobile）：804 轮评估未命中（节流汇总：7 窗口同款 · 自 1796978193783） · 组[订阅667·开屏广告 / 订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局 / 订阅667·分段广告-信息流广告 / 订阅667·其他-请求添加桌面快捷方式弹窗] · MatchTimeout×567 · not_mat {"activityId":"com.uc.browser.InnerUCMobile","windowStartMs":1796978193783,"scans":804,"statuses":{"MatchTimeout":567,"not_matched":152,"PrerequisitePending":79…

## 4. 异常与失败
- [12-11 16:28:28] 🔁 点击后广告疑似仍在（com.ddyc.lotterytool · 开屏广告-全局 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E1-26dew ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-11 16:29:30] 🔁 点击后广告疑似仍在（com.sheepskip.app · 开屏广告-全局 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E2-27p9n ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- 上次崩溃堆栈: 无

## 5. 统计摘要
- 详细窗口(120 条内): 执行动作 3 · 动作失败 0 · 匹配未命中汇总 15 · 记录共 48 条
- 失败原因链: 规则未参与评估 8 · 点击后广告疑似仍在 2 · 引擎闸门拦截 3
- 跳过结果链: 已确认广告消失 1 · 结果未确认 1（eventId 关联动作行）
- 匹配性能窗口(最近样本): 事件→动作 133/133(n=3) · 动作API耗时 105/105(n=3)（p50/p95, ms）
- 应用触发榜: 羊跳跳(com.sheepskip.app) 2 次（动作执行口径，非确认跳过）
- 应用触发榜: 彩虹多多(com.ddyc.lotterytool) 1 次（动作执行口径，非确认跳过）

## 6. 日志说明
- 采集范围: 详细引擎日志表(上限 1200 条,本次取最近 120 条) + 触发记录表(上限 500 条,本次取 30 条) + 崩溃存档(≤20 份,非删除式读取)
- 统计口径: 「进程本次启动」计数为本次进程生命周期累计;「窗口」指本次上传所取日志条数范围;能耗口径与 7.15.14 一致(系数估算,非实测)
- 失败诊断链: 规则未参与评估(停用/不兼容/版本门槛/页面不适用) · 规则未命中(含首个未命中样本) · 动作失败(细分节点不可见/拒绝点击/手势缺失) · 点击后广告疑似仍在(代理信号) · 引擎闸门拦截
- 跳过结果状态机(v8.1.1): 动作成功后 8s 观察窗内——同规则不再命中或页面切换 → splash_dismissed；无后续证据 → result_unknown；同规则再次命中 → action_no_effect 链。同一 eventId 贯穿动作行与结果行
- 性能口径: p50/p95 为最近 64 个样本的分布，事件→动作为「事件到达→动作完成」粗口径（含排队），扫描→命中为单轮扫描内首个命中耗时
- 口径说明(v8.1.8): 「执行动作/触发/累计触发」= 动作执行成功，不等于广告确认消失；只有「已确认广告消失」才是确认口径（动作行与结果行经 eventId 关联）
- 脱敏说明: 手机号/身份证/邮箱/IPv4 在提交前后双层脱敏;屏幕内容不会上传;订阅与规则数据仅含包名/类名/选择器文本
