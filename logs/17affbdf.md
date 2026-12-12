<!-- skip-ad-record:{"schema":2,"type":"engine-log","device":"17affbdf","model":"vivo V2417A","android":"16","sdk":36,"ver":"2.1.17","code":91200,"ch":"72小时自动","at":"2026-12-12T17:40:19Z"} -->

## 0. 批次历史（本设备上传事务日志，最近 1 次）
| 时间 | 版本 | 动作 | 确认消失 | 未命中 | 失败 |
|---|---|---|---|---|---|
| 2026-12-13 01:40 | v2.1.17 | 1 | 1 | 18 | 0 |

## 1. 基本环境
- 应用: 开屏卫士 v2.1.17 (91200) · 通道 gkd
- 设备: vivo V2417A (PD2417), Android 16 (SDK 36)
- 上传设备号: 17affbdf（安装内稳定随机标识，用于日志归并关联，非硬件标识）
- 引擎状态: 无障碍服务运行中
- 上传时前台应用: 
- 进程本次启动: 无障碍事件 7128 · 规则扫描 716 · 拦截总数(累计) 1
- 上传通道: 72小时自动
- 能耗估算: 2083 µWh（事件 7128×0.22 + 扫描 716×0.72，系数估算非实测）

## 2. 最新触发记录（最多 30 条）
- [12-13 01:22:33] ⚡ 执行动作（搜狗输入法 · 更新提示-全局 · 规则）：clickNode · 成功 {"kind":"action_performed","message":"⚡ 执行动作（搜狗输入法 · 更新提示-全局 · 规则）：clickNode · 成功","actionType":"clickNode","result":true,"durationMs":29,"subsId":667,"subsVers… · ✅已确认广告消失

## 3. 详细执行记录（引擎日志最近 120 条，时间正序；表内保留最近 1200 条）
- [12-13 01:10:20]ℹ️ 🧩 内嵌订阅已启用：id667的GKD订阅🚀（id=667 · 1014 款应用）
- [12-13 01:10:20]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-13 01:10:20]ℹ️ 📦 厂商预装应用补充规则已合入本地订阅（批次 v3）：新增 7 款：com.hihonor.cloudmusic、com.hihonor.youku.video、com.hihonor.health、cn.longniu.pages、com.chuange.youjia、com.yxl.medicinemanager、com.zhaopin.social——可在订阅页查看或删除
- [12-13 01:10:23]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-13 01:10:30]ℹ️ 🔔 发现新版本 v2.1.33（顶部横幅已提示，下载见「版本」页）
- [12-13 01:11:47]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-13 01:11:47]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-13 01:11:48]ℹ️ 🧭 应用暂无规则（com.vivo.upslide）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-13 01:12:08]ℹ️ 🧭 应用暂无规则（com.vivo.systemuiplugin）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-13 01:12:29]ℹ️ 🧭 应用暂无规则（com.vivo.permissionmanager）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-13 01:12:50]ℹ️ ⚙️ 后台隐藏 → 开
- [12-13 01:13:22]ℹ️ 🧱 规则未参与评估（com.fileunzip.zxwknight）：已停用组[全屏广告-弹窗广告/全屏广告-升级专业版弹窗/全屏广告-软件推广 等4组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告-弹窗广告","全屏广告-升级专业版弹窗","全屏广告-软件推广","更新提示"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-13 01:14:00]ℹ️ ❓ 规则未命中（com.fileunzip.zxwknight）：112 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·青少年模式-全局] · not_matched×89 · node_unavailable×23 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.fileunzip.zxwknight.activity.MainActivity","windowStartMs":1797095603514,"scans":112,"statuses":{"not_matched":89,"node_unavailable":23},"gro…
- [12-13 01:15:04]ℹ️ 🧱 规则未参与评估（com.bbk.theme）：已停用组[全屏广告-推广弹窗/功能类-[添加主题卡片至桌面]弹窗] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告-推广弹窗","功能类-[添加主题卡片至桌面]弹窗"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-13 01:15:43]ℹ️ 🧭 应用暂无规则（com.iqoo.secure）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-13 01:19:45]ℹ️ 🧭 应用暂无规则（com.android.packageinstaller）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-13 01:19:45]ℹ️ 🧱 规则未参与评估（com.android.packageinstaller）：已停用组[功能类-自动安装应用/功能类-授权本次安装/功能类-继续安装高风险应用 等8组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动安装应用","功能类-授权本次安装","功能类-继续安装高风险应用","功能类-勾选[已了解应用风险检测结果]","功能类-InstallerX自动安装","功能类-确认[未查询到此应用的 ICP 核准信息]","功能类…
- [12-13 01:21:50]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-13 01:22:33]ℹ️ ❓ 规则未命中（com.sohu.inputmethod.sogou）：114 轮评估未命中 · 组[订阅667·开屏广告 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×106 · node_unavailable×8 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.sogou.userguide.SettingGuideActivity","windowStartMs":1797095646919,"scans":114,"statuses":{"not_matched":106,"node_unavailable":8},"groups":…
- [12-13 01:22:33]ℹ️ ⚡ 执行动作（搜狗输入法 · 更新提示-全局 · 规则）：clickNode · 成功 {"kind":"action_performed","message":"⚡ 执行动作（搜狗输入法 · 更新提示-全局 · 规则）：clickNode · 成功","actionType":"clickNode","result":true,"durationMs":29,"subsId":667,"subsVers…
- [12-13 01:22:42]ℹ️ ✅ 跳过结果确认（com.sohu.inputmethod.sogou · 更新提示-全局 · 规则）：页面切换 · 8290ms 内取得证据 · E1-2rx6l {"eventId":"E1-2rx6l","appId":"com.sohu.inputmethod.sogou","activityId":"com.sogou.userguide.UserGuideActivity","groupName":"更新提示-全局","ruleName":"","evidence":"…
- [12-13 01:22:45]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.sohu.inputmethod.sogou）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-13 01:23:37]ℹ️ 🧭 应用暂无规则（com.vivo.upslide）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-13 01:23:49]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.sohu.inputmethod.sogou）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-13 01:24:49]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.sohu.inputmethod.sogou）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-13 01:25:07]ℹ️ ❓ 规则未命中（com.sohu.inputmethod.sogou）：136 轮评估未命中 · 组[订阅667·开屏广告 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×134 · node_unavailable×2 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.sohu.inputmethod.sogou.SogouIMEHomeActivity","windowStartMs":1797096298995,"scans":136,"statuses":{"not_matched":134,"node_unavailable":2},"g…
- [12-13 01:25:19]ℹ️ 🧭 应用暂无规则（com.vivo.systemuiplugin）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-13 01:25:49]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.sohu.inputmethod.sogou）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-13 01:26:54]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.sohu.inputmethod.sogou）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-13 01:27:56]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.sohu.inputmethod.sogou）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-13 01:28:49]ℹ️ ❓ 规则未命中（com.sohu.inputmethod.sogou）：80 轮评估未命中 · 组[订阅667·更新提示-全局 / 订阅667·青少年模式-全局 / 订阅667·开屏广告] · not_matched×80 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.sogou.inputmethod.passport.account.AccountLoginActivity","windowStartMs":1797096307035,"scans":80,"statuses":{"not_matched":80},"groups":["订阅…
- [12-13 01:28:57]ℹ️ ❓ 规则未命中（com.sohu.inputmethod.sogou）：131 轮评估未命中 · 组[订阅667·开屏广告 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×122 · node_unavailable×9 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.sohu.inputmethod.splashscreen.AppSplashActivity","windowStartMs":1797096529298,"scans":131,"statuses":{"not_matched":122,"node_unavailable":9…
- [12-13 01:29:00]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.sohu.inputmethod.sogou）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-13 01:30:01]ℹ️ ❓ 规则未命中（com.sohu.inputmethod.sogou）：31 轮评估未命中 · 组[订阅667·开屏广告 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×24 · node_unavailable×2 · MatchTimeout×5 · 样本[规则1] ——上传日志可帮我们补规则 {"activityId":"com.sohu.inputmethod.sogou.SogouIMEHomeActivity","windowStartMs":1797096537314,"scans":31,"statuses":{"not_matched":24,"node_unavailable":2,"Matc…
- [12-13 01:30:09]ℹ️ ❓ 规则未命中（com.sohu.inputmethod.sogou）：144 轮评估未命中 · 组[订阅667·开屏广告 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×133 · node_unavailable×11 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.tencent.midas.proxyactivity.APMidasPayProxyActivity","windowStartMs":1797096601394,"scans":144,"statuses":{"not_matched":133,"node_unavailabl…
- [12-13 01:30:17]ℹ️ ❓ 规则未命中（com.sohu.inputmethod.sogou）：142 轮评估未命中 · 组[订阅667·开屏广告 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×134 · node_unavailable×8 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.tencent.midas.proxyactivity.APMidasPayProxyActivity","windowStartMs":1797096609394,"scans":142,"statuses":{"not_matched":134,"node_unavailabl…
- [12-13 01:30:28]ℹ️ ❓ 规则未命中（com.sohu.inputmethod.sogou）：14 轮评估未命中 · 组[订阅667·更新提示-全局 / 订阅667·青少年模式-全局 / 订阅667·开屏广告] · not_matched×14 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.sohu.inputmethod.sogou.SogouIMEHomeActivity","windowStartMs":1797096617721,"scans":14,"statuses":{"not_matched":14},"groups":["订阅667·更新提示-全局"…
- [12-13 01:30:39]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.sohu.inputmethod.sogou）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-13 01:31:42]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.sohu.inputmethod.sogou）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-13 01:32:17]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-13 01:32:36]ℹ️ 🧱 规则未参与评估（com.tencent.mm）：已停用组[分段广告-朋友圈广告/功能类-微信设备快捷登录/功能类-自动授权登录 等45组] · 当前页面(LauncherUI)不适用规则 2 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-朋友圈广告","功能类-微信设备快捷登录","功能类-自动授权登录","功能类-微信读书网页版扫码登录自动授权","功能类-自动领取红包","功能类-自动[关闭]已抢完的红包","功能类-自动[选中]发送原图","功能类-…
- [12-13 01:36:39]ℹ️ 🧭 应用暂无规则（com.vivo.upslide）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-13 01:37:18]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.sohu.inputmethod.sogou）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-13 01:37:43]ℹ️ 🧱 规则未参与评估（com.phoenix.read.oversea.gp）：已停用组[权限提示-通知权限/全屏广告] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["权限提示-通知权限","全屏广告"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-13 01:37:48]ℹ️ 🧭 应用暂无规则（com.vivo.systemuiplugin）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-13 01:37:51]ℹ️ ❓ 规则未命中（com.phoenix.read.oversea.gp）：77 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×76 · query_child_unavailable×1 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.pages.main.MainFragmentActivity","windowStartMs":1797097063449,"scans":77,"statuses":{"not_matched":76,"query_child_unavailable":…
- [12-13 01:37:56]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read.oversea.gp）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-13 01:38:56]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read.oversea.gp）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-13 01:39:56]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read.oversea.gp）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-13 01:40:19]ℹ️ ❓ 规则未命中（com.fileunzip.zxwknight）：28 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·青少年模式-全局] · not_matched×28 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.fileunzip.zxwknight.activity.MainActivity","windowStartMs":1797095640703,"scans":28,"statuses":{"not_matched":28},"groups":["订阅667·开屏广告-全局","…
- [12-13 01:40:19]ℹ️ ❓ 规则未命中（com.vivo.frameworkui）：45 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×39 · node_unavailable×6 · 样本[规则0] ——上传日志可帮我们补规则 {"windowStartMs":1797095669697,"scans":45,"statuses":{"not_matched":39,"node_unavailable":6},"groups":["订阅667·开屏广告-全局","订阅667·更新提示-全局","订阅667·青少年模式-全局"],"sample…
- [12-13 01:40:19]ℹ️ ❓ 规则未命中（com.vivo.safecenter）：102 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×82 · node_unavailable×20 · 样本[规则0] ——上传日志可帮我们补规则 {"windowStartMs":1797095672055,"scans":102,"statuses":{"not_matched":82,"node_unavailable":20},"groups":["订阅667·开屏广告-全局","订阅667·更新提示-全局","订阅667·青少年模式-全局"],"samp…
- [12-13 01:40:19]ℹ️ ❓ 规则未命中（com.vivo.hiboard）：25 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×24 · query_child_unavailable×1 · 样本[规则0] ——上传日志可帮我们补规则 {"windowStartMs":1797095698923,"scans":25,"statuses":{"not_matched":24,"query_child_unavailable":1},"groups":["订阅667·开屏广告-全局","订阅667·更新提示-全局","订阅667·青少年模式-全局"],…
- [12-13 01:40:19]ℹ️ ❓ 规则未命中（com.bbk.theme）：28 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×28 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.bbk.theme.Theme","windowStartMs":1797095705063,"scans":28,"statuses":{"not_matched":28},"groups":["订阅667·开屏广告"],"sampleRule":"规则0","sampleSel…
- [12-13 01:40:19]ℹ️ ❓ 规则未命中（com.sohu.inputmethod.sogou）：958 轮评估未命中（节流汇总：8 窗口同款 · 自 1797096628105） · 组[订阅667·开屏广告 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×905 · node_unavailable×27 · MatchTimeout×26 · 样本[规则0] ——上传日 {"activityId":"com.sogou.theme.MainSkinActivity","windowStartMs":1797096628105,"scans":958,"statuses":{"not_matched":905,"node_unavailable":27,"MatchTimeout":26…
- [12-13 01:40:19]ℹ️ ❓ 规则未命中（com.android.permissioncontroller）：53 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×47 · node_unavailable×4 · query_child_unavailable×2 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.android.permissioncontroller.permission.ui.GrantPermissionsActivity","windowStartMs":1797096299063,"scans":53,"statuses":{"not_matched":47,"n…
- [12-13 01:40:19]ℹ️ ❓ 规则未命中（com.phoenix.read.oversea.gp）：25 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×17 · MatchTimeout×8 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.pages.main.MainFragmentActivity","windowStartMs":1797097071650,"scans":25,"statuses":{"not_matched":17,"MatchTimeout":8},"groups"…

## 4. 异常与失败
（窗口内无警告/错误级记录）
- 上次崩溃堆栈: 无

## 5. 统计摘要
- 详细窗口(120 条内): 执行动作 1 · 动作失败 0 · 匹配未命中汇总 18 · 记录共 57 条
- 失败原因链: 规则未参与评估 9 · 点击后广告疑似仍在 0 · 引擎闸门拦截 13
- 跳过结果链: 已确认广告消失 1 · 结果未确认 0（eventId 关联动作行）
- 匹配性能窗口(最近样本): 事件→动作 56/56(n=1) · 动作API耗时 29/29(n=1)（p50/p95, ms）
- 应用触发榜: 搜狗输入法(com.sohu.inputmethod.sogou) 1 次（动作执行口径，非确认跳过）

## 6. 日志说明
- 采集范围: 详细引擎日志表(上限 1200 条,本次取最近 120 条) + 触发记录表(上限 500 条,本次取 30 条) + 崩溃存档(≤20 份,非删除式读取)
- 统计口径: 「进程本次启动」计数为本次进程生命周期累计;「窗口」指本次上传所取日志条数范围;能耗口径与 7.15.14 一致(系数估算,非实测)
- 失败诊断链: 规则未参与评估(停用/不兼容/版本门槛/页面不适用) · 规则未命中(含首个未命中样本) · 动作失败(细分节点不可见/拒绝点击/手势缺失) · 点击后广告疑似仍在(代理信号) · 引擎闸门拦截
- 跳过结果状态机(v8.1.1): 动作成功后 8s 观察窗内——同规则不再命中或页面切换 → splash_dismissed；无后续证据 → result_unknown；同规则再次命中 → action_no_effect 链。同一 eventId 贯穿动作行与结果行
- 性能口径: p50/p95 为最近 64 个样本的分布，事件→动作为「事件到达→动作完成」粗口径（含排队），扫描→命中为单轮扫描内首个命中耗时
- 口径说明(v8.1.8): 「执行动作/触发/累计触发」= 动作执行成功，不等于广告确认消失；只有「已确认广告消失」才是确认口径（动作行与结果行经 eventId 关联）
- 脱敏说明: 手机号/身份证/邮箱/IPv4 在提交前后双层脱敏;屏幕内容不会上传;订阅与规则数据仅含包名/类名/选择器文本
