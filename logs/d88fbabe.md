<!-- skip-ad-record:{"schema":2,"type":"engine-log","device":"d88fbabe","model":"vivo V2312A","android":"13","sdk":33,"ver":"2.1.20","code":91500,"ch":"72小时自动","at":"2026-12-11T22:47:08Z"} -->

## 0. 批次历史（本设备上传事务日志，最近 1 次）
| 时间 | 版本 | 动作 | 确认消失 | 未命中 | 失败 |
|---|---|---|---|---|---|
| 2026-12-12 06:47 | v2.1.20 | 4 | 1 | 26 | 0 |

## 1. 基本环境
- 应用: 开屏卫士 v2.1.20 (91500) · 通道 gkd
- 设备: vivo V2312A (PD2312), Android 13 (SDK 33)
- 上传设备号: d88fbabe（安装内稳定随机标识，用于日志归并关联，非硬件标识）
- 引擎状态: 无障碍服务运行中
- 上传时前台应用: 
- 进程本次启动: 无障碍事件 1996 · 规则扫描 526 · 拦截总数(累计) 4
- 上传通道: 72小时自动
- 能耗估算: 817 µWh（事件 1996×0.22 + 扫描 526×0.72，系数估算非实测）

## 2. 最新触发记录（最多 30 条）
- [12-12 06:17:15] ⚡ 执行动作（迅雷 · 开屏广告 · 规则）：clickNode · 成功 {"kind":"action_performed","message":"⚡ 执行动作（迅雷 · 开屏广告 · 规则）：clickNode · 成功","actionType":"clickNode","result":true,"durationMs":26,"subsId":667,"subsVersion":6… · ❔结果未确认
- [12-12 06:16:49] ⚡ 执行动作（云宝宝星耀强化版 · 开屏广告-全局 · 规则）：clickCenter · 成功 {"kind":"action_performed","message":"⚡ 执行动作（云宝宝星耀强化版 · 开屏广告-全局 · 规则）：clickCenter · 成功","actionType":"clickCenter","result":true,"durationMs":103,"subsId":667,"… · ❔结果未确认
- [12-12 06:16:43] ⚡ 执行动作（云宝宝星耀强化版 · 开屏广告-全局 · 规则）：clickCenter · 成功 {"kind":"action_performed","message":"⚡ 执行动作（云宝宝星耀强化版 · 开屏广告-全局 · 规则）：clickCenter · 成功","actionType":"clickCenter","result":true,"durationMs":104,"subsId":667,"… · ❔结果未确认
- [12-12 06:16:21] ⚡ 执行动作（云宝宝星耀强化版 · 开屏广告-全局 · 规则）：clickCenter · 成功 {"kind":"action_performed","message":"⚡ 执行动作（云宝宝星耀强化版 · 开屏广告-全局 · 规则）：clickCenter · 成功","actionType":"clickCenter","result":true,"durationMs":110,"subsId":667,"… · 🔁点击后广告疑似仍在

## 3. 详细执行记录（引擎日志最近 120 条，时间正序；表内保留最近 1200 条）
- [12-12 06:12:16]ℹ️ 🧩 内嵌订阅已启用：id667的GKD订阅🚀（id=667 · 1014 款应用）
- [12-12 06:12:16]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-12 06:12:16]ℹ️ 📦 厂商预装应用补充规则已合入本地订阅（批次 v6）：新增 9 款：com.hihonor.cloudmusic、com.hihonor.youku.video、com.hihonor.health、cn.longniu.pages、com.chuange.youjia、com.yxl.medicinemanager、com.zhaopin.social、com.douban.frodo、com
- [12-12 06:12:16]ℹ️ 🛡️ 豆瓣开屏误触治理（#2237）：上游订阅坐标点击组已默认停用，官方安全规则（文本/控件面，无坐标）已合入本地订阅——需要坐标兜底可在订阅页按应用重开
- [12-12 06:12:16]ℹ️ 🛡️ 微信朋友圈误触治理（#2302）：上游订阅朋友圈规则组已默认停用（头像启发式坐标 + 任意页返回键 = 误触源），官方精准版已合入本地订阅（默认关：文字/结构点击 + 隐藏广告标记坐标限 3 次 + 返回键只救广告落地页）——需要朋友圈广告跳过的请在订阅页开启官方组
- [12-12 06:12:20]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-12 06:12:27]ℹ️ 🔔 发现新版本 v2.1.32（顶部横幅已提示，下载见「版本」页）
- [12-12 06:13:06]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-12 06:13:06]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-12 06:13:07]ℹ️ 🧭 应用暂无规则（com.vivo.upslide）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-12 06:13:21]ℹ️ 🧭 应用暂无规则（com.vivo.floatingball）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-12 06:13:27]ℹ️ ❓ 规则未命中（com.babystar.enhanced）：59 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×38 · node_unavailable×20 · query_child_unavailable×1 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.xygame.cloudphone.ui.activity.splash.SplashActivity","windowStartMs":1797027199921,"scans":59,"statuses":{"not_matched":38,"node_unavailable"…
- [12-12 06:13:33]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.babystar.enhanced）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 06:14:09]ℹ️ 🧭 应用暂无规则（com.vivo.systemuiplugin）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-12 06:14:22]ℹ️ 🧭 应用暂无规则（com.vivo.permissionmanager）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-12 06:14:34]ℹ️ ❓ 规则未命中（com.babystar.enhanced）：26 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×21 · MatchTimeout×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.xygame.cloudphone.ui.activity.home.MainActivity","windowStartMs":1797027207977,"scans":26,"statuses":{"not_matched":21,"MatchTimeout":5},"gro…
- [12-12 06:14:43]ℹ️ ❓ 规则未命中（com.babystar.enhanced）：148 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×139 · query_child_unavailable×3 · node_unavailable×6 · 样本[规则0] ——上传日志可帮我们补规则 {"windowStartMs":1797027274822,"scans":148,"statuses":{"not_matched":139,"query_child_unavailable":3,"node_unavailable":6},"groups":["订阅667·开屏广告-全局","订阅667·更新提示…
- [12-12 06:14:44]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.babystar.enhanced）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 06:15:32]ℹ️ ⚙️ 后台隐藏 → 开
- [12-12 06:15:36]ℹ️ ⏸ 防护已暂停（暂停期间不执行点击）
- [12-12 06:15:36]ℹ️ ▶ 防护已恢复（App 内一键）
- [12-12 06:15:53]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.babystar.enhanced）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 06:16:02]ℹ️ ❓ 规则未命中（com.babystar.enhanced）：40 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · node_unavailable×10 · not_matched×19 · MatchTimeout×11 ——上传日志可帮我们补规则 {"activityId":"com.qq.e.ads.PortraitADActivity","windowStartMs":1797027348778,"scans":40,"statuses":{"node_unavailable":10,"not_matched":19,"MatchTimeout":11},"…
- [12-12 06:16:15]ℹ️ ❓ 规则未命中（com.babystar.enhanced）：150 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×150 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.qq.e.ads.PortraitADActivity","windowStartMs":1797027362967,"scans":150,"statuses":{"not_matched":150},"groups":["订阅667·开屏广告-全局","订阅667·更新提示-全…
- [12-12 06:16:21]ℹ️ ⚡ 执行动作（云宝宝星耀强化版 · 开屏广告-全局 · 规则）：clickCenter · 成功 {"kind":"action_performed","message":"⚡ 执行动作（云宝宝星耀强化版 · 开屏广告-全局 · 规则）：clickCenter · 成功","actionType":"clickCenter","result":true,"durationMs":110,"subsId":667,"…
- [12-12 06:16:22]⚠️ 🔁 点击后广告疑似仍在（com.babystar.enhanced · 开屏广告-全局 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E1-1s9vt ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-12 06:16:43]ℹ️ ✅ 跳过结果确认（com.babystar.enhanced · 开屏广告-全局 · 规则）：目标消失(同页规则不再命中) · 21641ms 内取得证据 · E1-1s9vt {"eventId":"E1-1s9vt","appId":"com.babystar.enhanced","activityId":"com.byazt.ox.Stub_Standard_Portrait_Activity","groupName":"开屏广告-全局","ruleName":"","evidence"…
- [12-12 06:16:43]ℹ️ ⚡ 执行动作（云宝宝星耀强化版 · 开屏广告-全局 · 规则）：clickCenter · 成功 {"kind":"action_performed","message":"⚡ 执行动作（云宝宝星耀强化版 · 开屏广告-全局 · 规则）：clickCenter · 成功","actionType":"clickCenter","result":true,"durationMs":104,"subsId":667,"…
- [12-12 06:16:49]ℹ️ ⚡ 执行动作（云宝宝星耀强化版 · 开屏广告-全局 · 规则）：clickCenter · 成功 {"kind":"action_performed","message":"⚡ 执行动作（云宝宝星耀强化版 · 开屏广告-全局 · 规则）：clickCenter · 成功","actionType":"clickCenter","result":true,"durationMs":103,"subsId":667,"…
- [12-12 06:16:54]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.babystar.enhanced）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 06:17:02]ℹ️ ⏸ 防护已暂停（暂停期间不执行点击）
- [12-12 06:17:03]ℹ️ ⚙️ 后台隐藏 → 关
- [12-12 06:17:08]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-12 06:17:08]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-12 06:17:13]ℹ️ 🧱 规则未参与评估（com.xunlei.downloadprovider）：已停用组[分段广告/全屏广告/更新提示 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告","全屏广告","更新提示","局部广告-卡片广告","权限提示-通知权限"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-12 06:17:15]ℹ️ ⚡ 执行动作（迅雷 · 开屏广告 · 规则）：clickNode · 成功 {"kind":"action_performed","message":"⚡ 执行动作（迅雷 · 开屏广告 · 规则）：clickNode · 成功","actionType":"clickNode","result":true,"durationMs":26,"subsId":667,"subsVersion":6…
- [12-12 06:17:15]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.xunlei.downloadprovider）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 06:17:15]ℹ️ 🧭 应用暂无规则（com.vivo.floatingball）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-12 06:17:18]ℹ️ 🧭 应用暂无规则（com.android.packageinstaller）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-12 06:17:19]ℹ️ 🧱 规则未参与评估（com.android.packageinstaller）：已停用组[功能类-自动安装应用/功能类-授权本次安装/功能类-继续安装高风险应用 等8组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动安装应用","功能类-授权本次安装","功能类-继续安装高风险应用","功能类-勾选[已了解应用风险检测结果]","功能类-InstallerX自动安装","功能类-确认[未查询到此应用的 ICP 核准信息]","功能类…
- [12-12 06:17:30]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-12 06:17:30]ℹ️ 🧭 应用暂无规则（com.vivo.upslide）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-12 06:17:40]ℹ️ 🧭 应用暂无规则（com.bbk.account）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-12 06:17:50]ℹ️ ❔ 跳过结果未确认（com.xunlei.downloadprovider · 开屏广告 · 规则）：观察窗内无后续评估证据（页面可能已切换但无规则活动）· E1-1tf0t {"eventId":"E1-1tf0t","appId":"com.xunlei.downloadprovider","activityId":"com.xunlei.downloadprovider.ad.revive.ReviveAdActivity","groupName":"开屏广告","ruleName":…
- [12-12 06:17:59]ℹ️ ❓ 规则未命中（com.helproot.app）：142 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · query_child_unavailable×5 · not_matched×113 · node_unavailable×24 · 样本[规则2] ——上传日志可帮我们补规则 {"activityId":"roro.stellar.helproot.activities.MainActivity","windowStartMs":1797027470645,"scans":142,"statuses":{"query_child_unavailable":5,"not_matched":11…
- [12-12 06:18:00]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.helproot.app）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 06:18:34]ℹ️ ❓ 规则未命中（com.helproot.app）：20 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×15 · MatchTimeout×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.xionggao.xroot.support.SupportRequestActivity","windowStartMs":1797027479078,"scans":20,"statuses":{"not_matched":15,"MatchTimeout":5},"group…
- [12-12 06:18:43]ℹ️ 🧱 规则未参与评估（com.kuaishou.nebula）：已停用组[全屏广告-朋友推荐弹窗/全屏广告/全屏广告-个人主页弹窗 等10组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告-朋友推荐弹窗","全屏广告","全屏广告-个人主页弹窗","分段广告-悬浮广告","评价提示","功能类-刷到推广视频时[上滑]","局部广告-用户资料页广告","功能类-刷到直播时[上滑]","权限提示-通讯录权限","…
- [12-12 06:18:52]ℹ️ ❓ 规则未命中（com.kuaishou.nebula）：33 轮评估未命中 · 组[订阅667·开屏广告 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×24 · node_unavailable×9 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1797027523704,"scans":33,"statuses":{"not_matched":24,"node_unavailable":9},"groups":["订阅667·开屏广…
- [12-12 06:18:53]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.kuaishou.nebula）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 06:19:55]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.kuaishou.nebula）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 06:20:55]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.kuaishou.nebula）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 06:21:56]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.kuaishou.nebula）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 06:22:57]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.kuaishou.nebula）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 06:23:59]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.kuaishou.nebula）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 06:25:00]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.kuaishou.nebula）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 06:26:00]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.kuaishou.nebula）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 06:27:03]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.kuaishou.nebula）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 06:28:04]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.kuaishou.nebula）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 06:29:04]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.kuaishou.nebula）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 06:29:30]ℹ️ 🧭 应用暂无规则（com.vivo.smartmultiwindow）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-12 06:29:39]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-12 06:29:44]ℹ️ 🧱 规则未参与评估（com.kuaishou.nebula）：已停用组[全屏广告-朋友推荐弹窗/全屏广告/全屏广告-个人主页弹窗 等10组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告-朋友推荐弹窗","全屏广告","全屏广告-个人主页弹窗","分段广告-悬浮广告","评价提示","功能类-刷到推广视频时[上滑]","局部广告-用户资料页广告","功能类-刷到直播时[上滑]","权限提示-通讯录权限","…
- [12-12 06:29:44]ℹ️ ❓ 规则未命中（com.kuaishou.nebula）：8 轮评估未命中 · 组[订阅667·更新提示-全局 / 订阅667·青少年模式-全局 / 订阅667·开屏广告] · not_matched×4 · MatchTimeout×4 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1797027532689,"scans":8,"statuses":{"not_matched":4,"MatchTimeout":4},"groups":["订阅667·更新提示-全局",…
- [12-12 06:29:44]ℹ️ 🧭 应用暂无规则（com.vivo.upslide）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-12 06:29:52]ℹ️ ❓ 规则未命中（com.kuaishou.nebula）：72 轮评估未命中 · 组[订阅667·开屏广告 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×61 · node_unavailable×11 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1797028184345,"scans":72,"statuses":{"not_matched":61,"node_unavailable":11},"groups":["订阅667·开屏…
- [12-12 06:30:04]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.kuaishou.nebula）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 06:31:05]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.kuaishou.nebula）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 06:32:05]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.kuaishou.nebula）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 06:33:05]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.kuaishou.nebula）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 06:34:06]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.kuaishou.nebula）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 06:35:06]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.kuaishou.nebula）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 06:35:24]ℹ️ 🧭 应用暂无规则（com.vivo.floatingball）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-12 06:35:28]ℹ️ ❓ 规则未命中（com.helproot.app）：82 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×66 · node_unavailable×15 · query_child_unavailable×1 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"roro.stellar.manager.ui.features.manager.ManagerActivity","windowStartMs":1797027514195,"scans":82,"statuses":{"not_matched":66,"node_unavailable…
- [12-12 06:35:37]ℹ️ ❓ 规则未命中（com.helproot.app）：133 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×115 · node_unavailable×18 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.xionggao.xroot.support.SupportRequestActivity","windowStartMs":1797028528926,"scans":133,"statuses":{"not_matched":115,"node_unavailable":18}…
- [12-12 06:35:39]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.helproot.app）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 06:35:58]ℹ️ ❓ 规则未命中（com.kuaishou.nebula）：2 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×2 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1797028547233,"scans":2,"statuses":{"not_matched":2},"groups":["订阅667·开屏广告"],"sampleRule":"规则0",…
- [12-12 06:36:06]ℹ️ ❓ 规则未命中（com.kuaishou.nebula）：59 轮评估未命中 · 组[订阅667·开屏广告 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×49 · node_unavailable×10 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1797028558280,"scans":59,"statuses":{"not_matched":49,"node_unavailable":10},"groups":["订阅667·开屏…
- [12-12 06:36:09]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.kuaishou.nebula）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 06:37:10]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.kuaishou.nebula）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 06:38:19]ℹ️ ❓ 规则未命中（com.aurora.cloudphone）：74 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×72 · query_child_unavailable×2 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.xygame.cloudphone.ui.fragment.cloudphone.ererything.AriaCloudPhoneActivity","windowStartMs":1797028691304,"scans":74,"statuses":{"not_matched…
- [12-12 06:38:22]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.aurora.cloudphone）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 06:38:37]ℹ️ ❓ 规则未命中（com.aurora.cloudphone）：25 轮评估未命中 · 组[订阅667·更新提示-全局 / 订阅667·青少年模式-全局 / 订阅667·开屏广告-全局] · not_matched×19 · MatchTimeout×6 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.xygame.cloudphone.ui.fragment.cloudphone.ererything.AriaCloudPhoneActivity","windowStartMs":1797028699357,"scans":25,"statuses":{"not_matched…
- [12-12 06:38:45]ℹ️ ❓ 规则未命中（com.aurora.cloudphone）：155 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×145 · node_unavailable×10 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.xygame.cloudphone.ui.fragment.cloudphone.ererything.AriaCloudPhoneActivity","windowStartMs":1797028717092,"scans":155,"statuses":{"not_matche…
- [12-12 06:38:56]ℹ️ ❓ 规则未命中（com.kuaishou.nebula）：15 轮评估未命中 · 组[订阅667·更新提示-全局 / 订阅667·青少年模式-全局 / 订阅667·开屏广告] · not_matched×10 · node_unavailable×2 · MatchTimeout×3 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1797028566713,"scans":15,"statuses":{"not_matched":10,"node_unavailable":2,"MatchTimeout":3},"gr…
- [12-12 06:39:04]ℹ️ ❓ 规则未命中（com.kuaishou.nebula）：57 轮评估未命中 · 组[订阅667·开屏广告 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×47 · node_unavailable×10 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1797028736936,"scans":57,"statuses":{"not_matched":47,"node_unavailable":10},"groups":["订阅667·开屏…
- [12-12 06:39:07]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.kuaishou.nebula）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 06:40:08]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.kuaishou.nebula）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 06:40:26]ℹ️ ❓ 规则未命中（com.aurora.cloudphone）：185 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · query_child_unavailable×1 · node_unavailable×20 · not_matched×164 ——上传日志可帮我们补规则 {"activityId":"com.xygame.cloudphone.ui.activity.home.MainActivity","windowStartMs":1797028817982,"scans":185,"statuses":{"query_child_unavailable":1,"node_unav…
- [12-12 06:40:29]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.aurora.cloudphone）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 06:41:08]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.kuaishou.nebula）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 06:42:07]ℹ️ ❓ 规则未命中（com.aurora.cloudphone）：20 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×15 · MatchTimeout×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.xygame.cloudphone.ui.fragment.cloudphone.ererything.AriaCloudPhoneActivity","windowStartMs":1797028826179,"scans":20,"statuses":{"not_matched…
- [12-12 06:42:08]ℹ️ 🧭 应用暂无规则（com.vivo.upslide）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-12 06:42:15]ℹ️ ❓ 规则未命中（com.aurora.cloudphone）：147 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×138 · query_child_unavailable×1 · node_unavailable×8 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.xygame.cloudphone.ui.fragment.cloudphone.ererything.AriaCloudPhoneActivity","windowStartMs":1797028927282,"scans":147,"statuses":{"not_matche…
- [12-12 06:42:18]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.aurora.cloudphone）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 06:42:39]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.kuaishou.nebula）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 06:43:24]ℹ️ ❓ 规则未命中（com.aurora.cloudphone）：25 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×15 · node_unavailable×5 · MatchTimeout×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.xygame.cloudphone.ui.fragment.cloudphone.ererything.AriaCloudPhoneActivity","windowStartMs":1797028935530,"scans":25,"statuses":{"not_matched…
- [12-12 06:43:36]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.aurora.cloudphone）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 06:44:36]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.aurora.cloudphone）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 06:44:58]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.kuaishou.nebula）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 06:45:58]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.kuaishou.nebula）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 06:46:58]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.kuaishou.nebula）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 06:47:08]ℹ️ ❓ 规则未命中（com.helproot.app）：136 轮评估未命中（节流汇总：2 窗口同款 · 自 1797028537254） · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×121 · MatchTimeout×5 · node_unavailable×10 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.xionggao.xroot.support.SupportRequestActivity","windowStartMs":1797028537254,"scans":136,"statuses":{"not_matched":121,"MatchTimeout":5,"node…
- [12-12 06:47:08]ℹ️ ❓ 规则未命中（com.kuaishou.nebula）：257 轮评估未命中（节流汇总：7 窗口同款 · 自 1797028744966） · 组[订阅667·更新提示-全局 / 订阅667·青少年模式-全局 / 订阅667·开屏广告] · not_matched×212 · node_unavailable×32 · MatchTimeout×13 · 样本[规则0] ——上传日志可帮我们补规 {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1797028744966,"scans":257,"statuses":{"not_matched":212,"node_unavailable":32,"MatchTimeout":13}…
- [12-12 06:47:08]ℹ️ ❓ 规则未命中（com.aurora.cloudphone）：200 轮评估未命中（节流汇总：2 窗口同款 · 自 1797029004264） · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×185 · node_unavailable×10 · MatchTimeout×5 · 样本[规则0] ——上传日志可帮 {"activityId":"com.xygame.cloudphone.ui.fragment.cloudphone.ererything.AriaCloudPhoneActivity","windowStartMs":1797029004264,"scans":200,"statuses":{"not_matche…

## 4. 异常与失败
- [12-12 06:16:22] 🔁 点击后广告疑似仍在（com.babystar.enhanced · 开屏广告-全局 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E1-1s9vt ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- 上次崩溃堆栈: 无

## 5. 统计摘要
- 详细窗口(120 条内): 执行动作 4 · 动作失败 0 · 匹配未命中汇总 26 · 记录共 105 条
- 失败原因链: 规则未参与评估 8 · 点击后广告疑似仍在 1 · 引擎闸门拦截 38
- 跳过结果链: 已确认广告消失 1 · 结果未确认 1（eventId 关联动作行）
- 匹配性能窗口(最近样本): 事件→动作 15/15(n=1) · 动作API耗时 26/26(n=1)（p50/p95, ms）
- 应用触发榜: 云宝宝星耀强化版(com.babystar.enhanced) 3 次（动作执行口径，非确认跳过）
- 应用触发榜: 迅雷(com.xunlei.downloadprovider) 1 次（动作执行口径，非确认跳过）

## 6. 日志说明
- 采集范围: 详细引擎日志表(上限 1200 条,本次取最近 120 条) + 触发记录表(上限 500 条,本次取 30 条) + 崩溃存档(≤20 份,非删除式读取)
- 统计口径: 「进程本次启动」计数为本次进程生命周期累计;「窗口」指本次上传所取日志条数范围;能耗口径与 7.15.14 一致(系数估算,非实测)
- 失败诊断链: 规则未参与评估(停用/不兼容/版本门槛/页面不适用) · 规则未命中(含首个未命中样本) · 动作失败(细分节点不可见/拒绝点击/手势缺失) · 点击后广告疑似仍在(代理信号) · 引擎闸门拦截
- 跳过结果状态机(v8.1.1): 动作成功后 8s 观察窗内——同规则不再命中或页面切换 → splash_dismissed；无后续证据 → result_unknown；同规则再次命中 → action_no_effect 链。同一 eventId 贯穿动作行与结果行
- 性能口径: p50/p95 为最近 64 个样本的分布，事件→动作为「事件到达→动作完成」粗口径（含排队），扫描→命中为单轮扫描内首个命中耗时
- 口径说明(v8.1.8): 「执行动作/触发/累计触发」= 动作执行成功，不等于广告确认消失；只有「已确认广告消失」才是确认口径（动作行与结果行经 eventId 关联）
- 脱敏说明: 手机号/身份证/邮箱/IPv4 在提交前后双层脱敏;屏幕内容不会上传;订阅与规则数据仅含包名/类名/选择器文本
