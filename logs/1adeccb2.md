<!-- skip-ad-record:{"schema":2,"type":"engine-log","device":"1adeccb2","model":"Redmi 25053RT47C","android":"17","sdk":37,"ver":"2.1.20","code":91500,"ch":"72小时自动","at":"2026-12-13T02:55:01Z"} -->

## 0. 批次历史（本设备上传事务日志，最近 1 次）
| 时间 | 版本 | 动作 | 确认消失 | 未命中 | 失败 |
|---|---|---|---|---|---|
| 2026-12-13 10:55 | v2.1.20 | 2 | 1 | 24 | 0 |

## 1. 基本环境
- 应用: 开屏卫士 v2.1.20 (91500) · 通道 gkd
- 设备: Redmi 25053RT47C (onyx), Android 17 (SDK 37)
- 上传设备号: 1adeccb2（安装内稳定随机标识，用于日志归并关联，非硬件标识）
- 引擎状态: 无障碍服务运行中
- 上传时前台应用: 
- 进程本次启动: 无障碍事件 6678 · 规则扫描 2665 · 拦截总数(累计) 2
- 上传通道: 72小时自动
- 能耗估算: 3387 µWh（事件 6678×0.22 + 扫描 2665×0.72，系数估算非实测）

## 2. 最新触发记录（最多 30 条）
- [12-13 10:36:31] ⚡ 执行动作（迅雷 · 开屏广告 · 规则）：clickNode · 成功 {"kind":"action_performed","message":"⚡ 执行动作（迅雷 · 开屏广告 · 规则）：clickNode · 成功","actionType":"clickNode","result":true,"durationMs":6,"subsId":667,"subsVersion":65… · ✅已确认广告消失
- [12-13 10:29:06] ⚡ 执行动作（迅雷 · 开屏广告 · 规则）：clickNode · 成功 {"kind":"action_performed","message":"⚡ 执行动作（迅雷 · 开屏广告 · 规则）：clickNode · 成功","actionType":"clickNode","result":true,"durationMs":33,"subsId":667,"subsVersion":6… · ❔结果未确认

## 3. 详细执行记录（引擎日志最近 120 条，时间正序；表内保留最近 1200 条）
- [12-13 10:25:01]ℹ️ 🧩 内嵌订阅已启用：id667的GKD订阅🚀（id=667 · 1014 款应用）
- [12-13 10:25:01]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-13 10:25:02]ℹ️ 📦 厂商预装应用补充规则已合入本地订阅（批次 v6）：新增 9 款：com.hihonor.cloudmusic、com.hihonor.youku.video、com.hihonor.health、cn.longniu.pages、com.chuange.youjia、com.yxl.medicinemanager、com.zhaopin.social、com.douban.frodo、com
- [12-13 10:25:02]ℹ️ 🛡️ 豆瓣开屏误触治理（#2237）：上游订阅坐标点击组已默认停用，官方安全规则（文本/控件面，无坐标）已合入本地订阅——需要坐标兜底可在订阅页按应用重开
- [12-13 10:25:02]ℹ️ 🛡️ 微信朋友圈误触治理（#2302）：上游订阅朋友圈规则组已默认停用（头像启发式坐标 + 任意页返回键 = 误触源），官方精准版已合入本地订阅（默认关：文字/结构点击 + 隐藏广告标记坐标限 3 次 + 返回键只救广告落地页）——需要朋友圈广告跳过的请在订阅页开启官方组
- [12-13 10:25:03]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-13 10:25:06]ℹ️ 🔔 发现新版本 v2.1.33（顶部横幅已提示，下载见「版本」页）
- [12-13 10:27:03]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-13 10:27:03]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-13 10:27:03]ℹ️ 🧱 规则未参与评估（com.tencent.mm）：已停用组[分段广告-朋友圈广告/分段广告-朋友圈广告/功能类-微信设备快捷登录 等46组] · 当前页面(ChattingMainUI)不适用规则 2 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-朋友圈广告","分段广告-朋友圈广告","功能类-微信设备快捷登录","功能类-自动授权登录","功能类-微信读书网页版扫码登录自动授权","功能类-自动领取红包","功能类-自动[关闭]已抢完的红包","功能类-自动[选…
- [12-13 10:27:14]ℹ️ ❓ 规则未命中（com.vmos.plus）：144 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×134 · query_child_unavailable×2 · node_unavailable×8 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.vmos.plus.MainActivity","windowStartMs":1797128826349,"scans":144,"statuses":{"not_matched":134,"query_child_unavailable":2,"node_unavailable…
- [12-13 10:27:33]ℹ️ 🧭 应用暂无规则（li.songe.gkd）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-13 10:27:38]ℹ️ 🧭 应用暂无规则（com.miui.securitycenter）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-13 10:27:38]ℹ️ 🧱 规则未参与评估（com.miui.securitycenter）：已停用组[功能类-USB安装应用,自动点击[继续安装]/功能类-禁止获取定位/功能类-使用返回退出时直接点击[退出] 等10组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-USB安装应用,自动点击[继续安装]","功能类-禁止获取定位","功能类-使用返回退出时直接点击[退出]","功能类-电量已低于20%","功能类-高敏感权限自动确定","功能类-应用信息页-自启动提示","功能类-自动允…
- [12-13 10:28:43]ℹ️ ⚙️ 弹窗广告屏蔽 → 关
- [12-13 10:28:44]ℹ️ ⏸️ 扫描未执行（matching_disabled）——引擎闸门拦截，广告不会被处理
- [12-13 10:28:44]ℹ️ ⚙️ 弹窗广告屏蔽 → 开
- [12-13 10:28:49]ℹ️ 🧭 应用暂无规则（com.android.quicksearchbox）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-13 10:28:49]ℹ️ 🧭 应用暂无规则（com.miui.personalassistant）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-13 10:28:50]ℹ️ 🧭 应用暂无规则（com.omarea.vtools）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-13 10:28:58]ℹ️ 🧱 规则未参与评估（com.wifi.masterkey.lite）：已停用组[分段广告-首页卡片广告] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-首页卡片广告"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-13 10:29:03]ℹ️ 🧱 规则未参与评估（com.xunlei.downloadprovider）：已停用组[分段广告/全屏广告/更新提示 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告","全屏广告","更新提示","局部广告-卡片广告","权限提示-通知权限"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-13 10:29:06]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.xunlei.downloadprovider）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-13 10:29:06]ℹ️ ⚡ 执行动作（迅雷 · 开屏广告 · 规则）：clickNode · 成功 {"kind":"action_performed","message":"⚡ 执行动作（迅雷 · 开屏广告 · 规则）：clickNode · 成功","actionType":"clickNode","result":true,"durationMs":33,"subsId":667,"subsVersion":6…
- [12-13 10:29:17]ℹ️ 🧱 规则未参与评估（li.songe.gkd）：已停用组[功能类-删除快照二次提示] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-删除快照二次提示"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-13 10:29:33]ℹ️ ❓ 规则未命中（com.vmos.plus）：36 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×32 · MatchTimeout×4 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.vmos.plus.MainActivity","windowStartMs":1797128834541,"scans":36,"statuses":{"not_matched":32,"MatchTimeout":4},"groups":["订阅667·开屏广告-全局","订阅…
- [12-13 10:29:33]ℹ️ ❔ 跳过结果未确认（com.xunlei.downloadprovider · 开屏广告 · 规则）：观察窗内无后续评估证据（页面可能已切换但无规则活动）· E1-2bliz {"eventId":"E1-2bliz","appId":"com.xunlei.downloadprovider","activityId":"com.xunlei.downloadprovider.launch.LaunchActivity","groupName":"开屏广告","ruleName":"","e…
- [12-13 10:29:41]ℹ️ ❓ 规则未命中（com.vmos.plus）：115 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×94 · node_unavailable×12 · query_child_unavailable×9 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.vmos.plus.MainActivity","windowStartMs":1797128973727,"scans":115,"statuses":{"not_matched":94,"node_unavailable":12,"query_child_unavailable…
- [12-13 10:29:54]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.vmos.plus）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-13 10:30:59]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.vmos.plus）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-13 10:32:10]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.vmos.plus）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-13 10:33:12]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.vmos.plus）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-13 10:34:13]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.vmos.plus）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-13 10:35:25]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.vmos.plus）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-13 10:36:18]ℹ️ 🧭 应用暂无规则（bin.mt.plus）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-13 10:36:18]ℹ️ 🧱 规则未参与评估（bin.mt.plus）：已停用组[更新提示/通知提示-优惠活动弹窗] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["更新提示","通知提示-优惠活动弹窗"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-13 10:36:31]ℹ️ ⚡ 执行动作（迅雷 · 开屏广告 · 规则）：clickNode · 成功 {"kind":"action_performed","message":"⚡ 执行动作（迅雷 · 开屏广告 · 规则）：clickNode · 成功","actionType":"clickNode","result":true,"durationMs":6,"subsId":667,"subsVersion":65…
- [12-13 10:36:31]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.xunlei.downloadprovider）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-13 10:36:40]ℹ️ ✅ 跳过结果确认（com.xunlei.downloadprovider · 开屏广告 · 规则）：目标消失+页面切换 · 9000ms 内取得证据 · E2-2l4ge {"eventId":"E2-2l4ge","appId":"com.xunlei.downloadprovider","activityId":"com.xunlei.downloadprovider.ad.revive.ReviveAdActivity","groupName":"开屏广告","ruleName":…
- [12-13 10:37:11]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.vmos.plus）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-13 10:38:16]ℹ️ 🧭 应用暂无规则（li.songe.gkd）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-13 10:38:16]ℹ️ 🧱 规则未参与评估（com.ss.android.ugc.aweme）：已停用组[局部广告/更新提示-关闭更新弹窗/功能类-自动[查看原图] 等30组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["局部广告","更新提示-关闭更新弹窗","功能类-自动[查看原图]","权限提示-通知权限","功能类-自动勾选原图","其他-休息提醒","全屏广告-小组件弹窗","全屏广告","权限提示-录音权限","权限提示-通讯录权限","…
- [12-13 10:38:24]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme）：94 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×93 · node_unavailable×1 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.im.business.setting.feature.announcement.ui.GroupAnnouncementActivity","windowStartMs":1797129496373,"scans":94,"statuse…
- [12-13 10:38:33]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-13 10:39:34]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-13 10:39:35]ℹ️ 🧭 应用暂无规则（com.omarea.vtools）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-13 10:39:45]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-13 10:39:47]ℹ️ ❓ 规则未命中（com.vmos.plus）：1008 轮评估未命中（节流汇总：12 窗口同款 · 自 1797128981794） · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×874 · query_child_unavailable×46 · MatchTimeout×35 · node_unavailab {"activityId":"com.vmos.plus.MainActivity","windowStartMs":1797128981794,"scans":1008,"statuses":{"not_matched":874,"query_child_unavailable":46,"MatchTimeout":…
- [12-13 10:39:54]ℹ️ 🧭 应用暂无规则（com.android.quicksearchbox）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-13 10:39:54]ℹ️ 🧭 应用暂无规则（com.miui.personalassistant）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-13 10:39:56]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme）：7 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×7 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.main.MainActivity","windowStartMs":1797129504593,"scans":7,"statuses":{"not_matched":7},"groups":["订阅667·开屏广告"],"sampleR…
- [12-13 10:40:04]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme）：112 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×112 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.main.MainActivity","windowStartMs":1797129596319,"scans":112,"statuses":{"not_matched":112},"groups":["订阅667·开屏广告"],"sam…
- [12-13 10:40:09]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-13 10:40:34]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.vmos.plus）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-13 10:41:10]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-13 10:42:11]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-13 10:43:14]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-13 10:43:31]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.vmos.plus）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-13 10:44:19]ℹ️ 🧭 应用暂无规则（miui.systemui.plugin）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-13 10:44:33]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.vmos.plus）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-13 10:45:33]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.vmos.plus）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-13 10:46:08]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-13 10:46:58]ℹ️ 🧭 应用暂无规则（com.miui.misound）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-13 10:47:09]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-13 10:48:12]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.vmos.plus）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-13 10:48:46]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-13 10:49:13]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.vmos.plus）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-13 10:49:37]ℹ️ 🧭 应用暂无规则（com.omarea.vtools）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-13 10:50:14]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.vmos.plus）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-13 10:50:57]ℹ️ 🧭 应用暂无规则（com.android.quicksearchbox）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-13 10:51:06]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme）：792 轮评估未命中（节流汇总：15 窗口同款 · 自 1797129604435） · 组[订阅667·开屏广告] · not_matched×791 · node_unavailable×1 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.main.MainActivity","windowStartMs":1797129604435,"scans":792,"statuses":{"not_matched":791,"node_unavailable":1},"groups…
- [12-13 10:51:08]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-13 10:51:19]ℹ️ 🧭 应用暂无规则（com.miui.personalassistant）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-13 10:51:25]ℹ️ 🧱 规则未参与评估（com.taobao.taobao）：已停用组[全屏广告-弹窗广告/局部广告-横幅广告/局部广告-悬浮广告 等17组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告-弹窗广告","局部广告-横幅广告","局部广告-悬浮广告","权限提示-通知权限","功能类-各级页面添加到首页弹窗","更新提示","功能类-关闭小额免密支付","功能类-将小组件添加到手机桌面","权限提示-悬浮窗权限…
- [12-13 10:51:33]ℹ️ ❓ 规则未命中（com.taobao.taobao）：78 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×78 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.taobao.tao.welcome.Welcome","windowStartMs":1797130285318,"scans":78,"statuses":{"not_matched":78},"groups":["订阅667·开屏广告"],"sampleRule":"规则0"…
- [12-13 10:51:35]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.taobao.taobao）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-13 10:51:52]ℹ️ ❓ 规则未命中（com.taobao.taobao）：6 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×5 · node_unavailable×1 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.taobao.android.detail2.core.framework.NewDetailActivity","windowStartMs":1797130293818,"scans":6,"statuses":{"not_matched":5,"node_unavailabl…
- [12-13 10:52:00]ℹ️ ❓ 规则未命中（com.taobao.taobao）：61 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×61 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.taobao.tao.welcome.Welcome","windowStartMs":1797130312391,"scans":61,"statuses":{"not_matched":61},"groups":["订阅667·开屏广告"],"sampleRule":"规则0"…
- [12-13 10:52:20]ℹ️ ❓ 规则未命中（com.vmos.plus）：1851 轮评估未命中（节流汇总：18 窗口同款 · 自 1797129587647） · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×1724 · query_child_unavailable×56 · node_unavailable×40 · MatchTime {"activityId":"com.vmos.plus.MainActivity","windowStartMs":1797129587647,"scans":1851,"statuses":{"not_matched":1724,"query_child_unavailable":56,"node_unavaila…
- [12-13 10:52:39]ℹ️ ❓ 规则未命中（com.vmos.plus）：24 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · node_unavailable×4 · not_matched×16 · MatchTimeout×4 ——上传日志可帮我们补规则 {"activityId":"com.vmos.plus.feature.vmscreen.VmScreenActivity","windowStartMs":1797130349031,"scans":24,"statuses":{"node_unavailable":4,"not_matched":16,"Matc…
- [12-13 10:52:47]ℹ️ ❓ 规则未命中（com.vmos.plus）：153 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×145 · node_unavailable×8 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.vmos.plus.MainActivity","windowStartMs":1797130359494,"scans":153,"statuses":{"not_matched":145,"node_unavailable":8},"groups":["订阅667·开屏广告-全…
- [12-13 10:52:49]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.vmos.plus）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-13 10:53:28]ℹ️ 🧱 规则未参与评估（com.ss.android.ugc.aweme）：已停用组[局部广告/更新提示-关闭更新弹窗/功能类-自动[查看原图] 等30组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["局部广告","更新提示-关闭更新弹窗","功能类-自动[查看原图]","权限提示-通知权限","功能类-自动勾选原图","其他-休息提醒","全屏广告-小组件弹窗","全屏广告","权限提示-录音权限","权限提示-通讯录权限","…
- [12-13 10:53:37]ℹ️ 🧭 应用暂无规则（com.tencent.wetype）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-13 10:53:50]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.taobao.taobao）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-13 10:54:06]ℹ️ ❓ 规则未命中（com.vmos.plus）：27 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×19 · node_unavailable×4 · MatchTimeout×4 · 样本[规则1] ——上传日志可帮我们补规则 {"activityId":"com.vmos.plus.feature.vmscreen.VmScreenActivity","windowStartMs":1797130367496,"scans":27,"statuses":{"not_matched":19,"node_unavailable":4,"Matc…
- [12-13 10:54:36]ℹ️ ❓ 规则未命中（com.vmos.plus）：133 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×133 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.vmos.plus.feature.vmscreen.VmScreenActivity","windowStartMs":1797130446732,"scans":133,"statuses":{"not_matched":133},"groups":["订阅667·开屏广告-全…
- [12-13 10:54:45]ℹ️ ❓ 规则未命中（com.vmos.plus）：160 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×146 · node_unavailable×12 · query_child_unavailable×2 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.vmos.plus.feature.vmscreen.VmScreenActivity","windowStartMs":1797130476068,"scans":160,"statuses":{"not_matched":146,"node_unavailable":12,"q…
- [12-13 10:54:53]ℹ️ ❓ 规则未命中（com.vmos.plus）：150 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×138 · node_unavailable×12 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.vmos.plus.MainActivity","windowStartMs":1797130485382,"scans":150,"statuses":{"not_matched":138,"node_unavailable":12},"groups":["订阅667·开屏广告-…
- [12-13 10:55:01]ℹ️ ❓ 规则未命中（com.vmos.plus）：126 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · node_unavailable×12 · not_matched×114 ——上传日志可帮我们补规则 {"activityId":"com.vmos.plus.feature.vmscreen.VmScreenActivity","windowStartMs":1797130493728,"scans":126,"statuses":{"node_unavailable":12,"not_matched":114},"…
- [12-13 10:55:01]ℹ️ ❓ 规则未命中（com.wifi.masterkey.lite）：36 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×29 · node_unavailable×7 · 样本[规则0] ——上传日志可帮我们补规则 {"windowStartMs":1797128938201,"scans":36,"statuses":{"not_matched":29,"node_unavailable":7},"groups":["订阅667·开屏广告-全局","订阅667·更新提示-全局","订阅667·青少年模式-全局"],"sample…
- [12-13 10:55:01]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme）：43 轮评估未命中（节流汇总：2 窗口同款 · 自 1797130266460） · 组[订阅667·开屏广告] · not_matched×43 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.main.MainActivity","windowStartMs":1797130266460,"scans":43,"statuses":{"not_matched":43},"groups":["订阅667·开屏广告"],"sampl…
- [12-13 10:55:01]ℹ️ ❓ 规则未命中（com.xiaomi.bluetooth）：198 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×195 · query_child_unavailable×3 · 样本[规则0] ——上传日志可帮我们补规则 {"windowStartMs":1797130046286,"scans":198,"statuses":{"not_matched":195,"query_child_unavailable":3},"groups":["订阅667·开屏广告-全局","订阅667·更新提示-全局","订阅667·青少年模式-全局"…
- [12-13 10:55:01]ℹ️ ❓ 规则未命中（com.taobao.taobao）：229 轮评估未命中（节流汇总：6 窗口同款 · 自 1797130320450） · 组[订阅667·开屏广告] · not_matched×228 · node_unavailable×1 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.taobao.tao.welcome.Welcome","windowStartMs":1797130320450,"scans":229,"statuses":{"not_matched":228,"node_unavailable":1},"groups":["订阅667·开屏…
- [12-13 10:55:01]ℹ️ ❓ 规则未命中（com.android.permissioncontroller）：67 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×62 · node_unavailable×4 · query_child_unavailable×1 · 样本[规则0] ——上传日志可帮我们补规则 {"windowStartMs":1797130495591,"scans":67,"statuses":{"not_matched":62,"node_unavailable":4,"query_child_unavailable":1},"groups":["订阅667·开屏广告-全局","订阅667·更新提示-全…

## 4. 异常与失败
（窗口内无警告/错误级记录）
- 上次崩溃堆栈: 无

## 5. 统计摘要
- 详细窗口(120 条内): 执行动作 2 · 动作失败 0 · 匹配未命中汇总 24 · 记录共 95 条
- 失败原因链: 规则未参与评估 13 · 点击后广告疑似仍在 0 · 引擎闸门拦截 29
- 跳过结果链: 已确认广告消失 1 · 结果未确认 1（eventId 关联动作行）
- 匹配性能窗口(最近样本): 事件→动作 20/20(n=2) · 动作API耗时 6/6(n=2)（p50/p95, ms）
- 应用触发榜: 迅雷(com.xunlei.downloadprovider) 2 次（动作执行口径，非确认跳过）

## 6. 日志说明
- 采集范围: 详细引擎日志表(上限 1200 条,本次取最近 120 条) + 触发记录表(上限 500 条,本次取 30 条) + 崩溃存档(≤20 份,非删除式读取)
- 统计口径: 「进程本次启动」计数为本次进程生命周期累计;「窗口」指本次上传所取日志条数范围;能耗口径与 7.15.14 一致(系数估算,非实测)
- 失败诊断链: 规则未参与评估(停用/不兼容/版本门槛/页面不适用) · 规则未命中(含首个未命中样本) · 动作失败(细分节点不可见/拒绝点击/手势缺失) · 点击后广告疑似仍在(代理信号) · 引擎闸门拦截
- 跳过结果状态机(v8.1.1): 动作成功后 8s 观察窗内——同规则不再命中或页面切换 → splash_dismissed；无后续证据 → result_unknown；同规则再次命中 → action_no_effect 链。同一 eventId 贯穿动作行与结果行
- 性能口径: p50/p95 为最近 64 个样本的分布，事件→动作为「事件到达→动作完成」粗口径（含排队），扫描→命中为单轮扫描内首个命中耗时
- 口径说明(v8.1.8): 「执行动作/触发/累计触发」= 动作执行成功，不等于广告确认消失；只有「已确认广告消失」才是确认口径（动作行与结果行经 eventId 关联）
- 脱敏说明: 手机号/身份证/邮箱/IPv4 在提交前后双层脱敏;屏幕内容不会上传;订阅与规则数据仅含包名/类名/选择器文本
