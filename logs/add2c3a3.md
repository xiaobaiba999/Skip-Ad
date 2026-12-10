<!-- skip-ad-record:{"schema":2,"type":"engine-log","device":"add2c3a3","model":"OnePlus OPD2508","android":"17","sdk":37,"ver":"2.1.30","code":96100,"ch":"72小时自动","at":"2026-12-10T07:49:09Z"} -->

## 0. 批次历史（本设备上传事务日志，最近 1 次）
| 时间 | 版本 | 动作 | 确认消失 | 未命中 | 失败 |
|---|---|---|---|---|---|
| 2026-12-10 15:49 | v2.1.30 | 0 | 0 | 25 | 0 |

## 1. 基本环境
- 应用: 开屏卫士 v2.1.30 (96100) · 通道 gkd
- 设备: OnePlus OPD2508 (OP6543L1), Android 17 (SDK 37)
- 上传设备号: add2c3a3（安装内稳定随机标识，用于日志归并关联，非硬件标识）
- 引擎状态: 无障碍服务运行中
- 上传时前台应用: 
- 进程本次启动: 无障碍事件 2780 · 规则扫描 701 · 拦截总数(累计) 0
- 上传通道: 72小时自动
- 能耗估算: 1115 µWh（事件 2780×0.22 + 扫描 701×0.72，系数估算非实测）

## 2. 最新触发记录（最多 30 条）
（暂无触发记录：引擎尚未成功执行任何规则——结合第 3 节匹配未命中汇总可定位原因）

## 3. 详细执行记录（引擎日志最近 120 条，时间正序；表内保留最近 1200 条）
- [12-10 15:11:00]ℹ️ 🧩 内嵌订阅已启用：id667的GKD订阅🚀（id=667 · 1014 款应用）
- [12-10 15:11:00]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-10 15:11:00]ℹ️ 📦 厂商预装应用补充规则已合入本地订阅（批次 v6）：新增 9 款：com.hihonor.cloudmusic、com.hihonor.youku.video、com.hihonor.health、cn.longniu.pages、com.chuange.youjia、com.yxl.medicinemanager、com.zhaopin.social、com.douban.frodo、com
- [12-10 15:11:00]ℹ️ 🛡️ 豆瓣开屏误触治理（#2237）：上游订阅坐标点击组已默认停用，官方安全规则（文本/控件面，无坐标）已合入本地订阅——需要坐标兜底可在订阅页按应用重开
- [12-10 15:11:00]ℹ️ 🛡️ 微信朋友圈误触治理（#2302）：上游订阅朋友圈规则组已默认停用（头像启发式坐标 + 任意页返回键 = 误触源），官方精准版已合入本地订阅（默认关：文字/结构点击 + 隐藏广告标记坐标限 3 次 + 返回键只救广告落地页）——需要朋友圈广告跳过的请在订阅页开启官方组
- [12-10 15:11:01]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-10 15:11:12]ℹ️ 🔔 发现新版本 v2.1.30（顶部横幅已提示，下载见「版本」页）
- [12-10 15:12:00]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-10 15:12:02]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-10 15:12:20]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-10 15:12:20]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-10 15:12:23]ℹ️ 🧱 规则未参与评估（tv.danmaku.bilibilihd）：已停用组[分段广告-首页、视频播放页广告] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-首页、视频播放页广告"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-10 15:12:27]ℹ️ 🧭 应用暂无规则（com.oplus.notificationmanager）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-10 15:12:39]ℹ️ 🧭 应用暂无规则（com.oplus.securitypermission）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-10 15:12:50]ℹ️ 🧭 应用暂无规则（com.oplus.safecenter）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-10 15:13:12]ℹ️ ⚙️ 触发提示小气泡 → 开
- [12-10 15:13:18]ℹ️ ❓ 规则未命中（tv.danmaku.bilibilihd）：15 轮评估未命中 · 组[订阅667·开屏广告 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×15 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.bilibili.ship.theseus.hd.detail.HDUnitedBizDetailsActivity","windowStartMs":1796886743238,"scans":15,"statuses":{"not_matched":15},"groups":[…
- [12-10 15:13:26]ℹ️ ❓ 规则未命中（tv.danmaku.bilibilihd）：64 轮评估未命中 · 组[订阅667·开屏广告 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×57 · node_unavailable×7 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.bilibili.ship.theseus.hd.detail.HDUnitedBizDetailsActivity","windowStartMs":1796886798242,"scans":64,"statuses":{"not_matched":57,"node_unava…
- [12-10 15:13:30]ℹ️ ⏸️ 扫描未执行（rules_not_alive · tv.danmaku.bilibilihd）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-10 15:13:42]ℹ️ ❓ 规则未命中（tv.danmaku.bilibilihd）：19 轮评估未命中 · 组[订阅667·开屏广告 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×16 · MatchTimeout×3 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.bilibili.ship.theseus.hd.detail.HDUnitedBizDetailsActivity","windowStartMs":1796886806458,"scans":19,"statuses":{"not_matched":16,"MatchTimeo…
- [12-10 15:13:43]ℹ️ ❓ 规则未命中（com.quark.clouddrive）：10 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×10 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ucpro.BrowserActivity","windowStartMs":1796886797283,"scans":10,"statuses":{"not_matched":10},"groups":["订阅667·开屏广告-全局","订阅667·更新提示-全局","订阅66…
- [12-10 15:13:51]ℹ️ ❓ 规则未命中（com.quark.clouddrive）：119 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · query_child_unavailable×3 · not_matched×101 · node_unavailable×15 · 样本[规则1] ——上传日志可帮我们补规则 {"activityId":"com.ucpro.BrowserActivity","windowStartMs":1796886823241,"scans":119,"statuses":{"query_child_unavailable":3,"not_matched":101,"node_unavailable"…
- [12-10 15:13:56]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.quark.clouddrive）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-10 15:14:05]ℹ️ ❓ 规则未命中（com.quark.clouddrive）：28 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×18 · node_unavailable×5 · MatchTimeout×5 · 样本[规则2] ——上传日志可帮我们补规则 {"activityId":"com.ucpro.BrowserActivity","windowStartMs":1796886831289,"scans":28,"statuses":{"not_matched":18,"node_unavailable":5,"MatchTimeout":5},"groups":…
- [12-10 15:14:13]ℹ️ ❓ 规则未命中（com.quark.clouddrive）：155 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · query_child_unavailable×1 · not_matched×132 · node_unavailable×22 · 样本[规则1] ——上传日志可帮我们补规则 {"activityId":"com.ucpro.BrowserActivity","windowStartMs":1796886845094,"scans":155,"statuses":{"query_child_unavailable":1,"not_matched":132,"node_unavailable"…
- [12-10 15:14:46]ℹ️ ❓ 规则未命中（com.quark.clouddrive）：29 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×24 · MatchTimeout×5 · 样本[规则2] ——上传日志可帮我们补规则 {"activityId":"com.ucpro.BrowserActivity","windowStartMs":1796886853094,"scans":29,"statuses":{"not_matched":24,"MatchTimeout":5},"groups":["订阅667·开屏广告-全局","订阅6…
- [12-10 15:14:54]ℹ️ ❓ 规则未命中（com.quark.clouddrive）：104 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×92 · node_unavailable×12 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ucpro.BrowserActivity","windowStartMs":1796886886973,"scans":104,"statuses":{"not_matched":92,"node_unavailable":12},"groups":["订阅667·开屏广告-全局…
- [12-10 15:15:03]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.quark.clouddrive）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-10 15:15:07]ℹ️ 🧭 应用暂无规则（com.oplus.appdetail）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-10 15:15:07]ℹ️ 🧱 规则未参与评估（com.oplus.appdetail）：已停用组[功能类-自动安装应用/功能类-安装中高风险应用] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动安装应用","功能类-安装中高风险应用"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-10 15:15:24]ℹ️ ❓ 规则未命中（com.quark.clouddrive）：88 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×72 · node_unavailable×11 · MatchTimeout×5 · 样本[规则2] ——上传日志可帮我们补规则 {"activityId":"com.ucpro.BrowserActivity","windowStartMs":1796886894983,"scans":88,"statuses":{"not_matched":72,"node_unavailable":11,"MatchTimeout":5},"groups"…
- [12-10 15:15:30]ℹ️ 🧭 应用暂无规则（com.android.permissioncontroller）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-10 15:15:30]ℹ️ 🧱 规则未参与评估（com.android.permissioncontroller）：已停用组[权限提示-定位权限/权限提示-vivo-指定媒体内容] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["权限提示-定位权限","权限提示-vivo-指定媒体内容"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-10 15:15:40]ℹ️ ❓ 规则未命中（com.asterlink.app）：148 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×128 · node_unavailable×20 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.asterlink.app.MainActivity","windowStartMs":1796886932111,"scans":148,"statuses":{"not_matched":128,"node_unavailable":20},"groups":["订阅667·开…
- [12-10 15:15:43]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.asterlink.app）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-10 15:16:07]ℹ️ ❓ 规则未命中（com.coloros.filemanager）：164 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · query_child_unavailable×6 · not_matched×158 · 样本[规则2] ——上传日志可帮我们补规则 {"activityId":"com.oplus.filemanager.main.ui.MainActivity","windowStartMs":1796886959370,"scans":164,"statuses":{"query_child_unavailable":6,"not_matched":158},…
- [12-10 15:16:09]ℹ️ 🧱 规则未参与评估（com.coloros.gallery3d）：已停用组[更新提示/功能类-开启相册同步弹窗] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["更新提示","功能类-开启相册同步弹窗"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-10 15:16:19]ℹ️ 🧱 规则未参与评估（com.coloros.weather2）：已停用组[分段广告-卡片广告] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-卡片广告"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-10 15:16:29]ℹ️ ❓ 规则未命中（com.asterlink.app）：30 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · node_unavailable×10 · not_matched×15 · MatchTimeout×5 ——上传日志可帮我们补规则 {"activityId":"com.asterlink.app.MainActivity","windowStartMs":1796886940367,"scans":30,"statuses":{"node_unavailable":10,"not_matched":15,"MatchTimeout":5},"gr…
- [12-10 15:16:37]ℹ️ ❓ 规则未命中（com.asterlink.app）：140 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×125 · node_unavailable×15 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.asterlink.app.MainActivity","windowStartMs":1796886989419,"scans":140,"statuses":{"not_matched":125,"node_unavailable":15},"groups":["订阅667·开…
- [12-10 15:16:43]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.asterlink.app）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-10 15:17:02]ℹ️ ❓ 规则未命中（com.asterlink.app）：35 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · node_unavailable×10 · not_matched×16 · MatchTimeout×9 ——上传日志可帮我们补规则 {"activityId":"com.asterlink.app.MainActivity","windowStartMs":1796886997797,"scans":35,"statuses":{"node_unavailable":10,"not_matched":16,"MatchTimeout":9},"gr…
- [12-10 15:17:22]ℹ️ ⏸️ 扫描未执行（rules_not_alive · tv.danmaku.bilibilihd）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-10 15:18:23]ℹ️ ⏸️ 扫描未执行（rules_not_alive · tv.danmaku.bilibilihd）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-10 15:19:23]ℹ️ ⏸️ 扫描未执行（rules_not_alive · tv.danmaku.bilibilihd）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-10 15:20:23]ℹ️ ⏸️ 扫描未执行（rules_not_alive · tv.danmaku.bilibilihd）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-10 15:21:23]ℹ️ ⏸️ 扫描未执行（rules_not_alive · tv.danmaku.bilibilihd）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-10 15:22:24]ℹ️ ⏸️ 扫描未执行（rules_not_alive · tv.danmaku.bilibilihd）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-10 15:22:31]ℹ️ 🧱 规则未参与评估（tv.danmaku.bilibilihd）：已停用组[分段广告-首页、视频播放页广告] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-首页、视频播放页广告"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-10 15:23:27]ℹ️ ⏸️ 扫描未执行（rules_not_alive · tv.danmaku.bilibilihd）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-10 15:23:43]ℹ️ ❓ 规则未命中（tv.danmaku.bilibilihd）：345 轮评估未命中（节流汇总：6 窗口同款 · 自 1796886822782） · 组[订阅667·开屏广告 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×320 · node_unavailable×22 · MatchTimeout×3 · 样本[规则0] ——上传日志可帮我们补 {"activityId":"com.bilibili.ship.theseus.hd.detail.HDUnitedBizDetailsActivity","windowStartMs":1796886822782,"scans":345,"statuses":{"not_matched":320,"node_una…
- [12-10 15:23:48]ℹ️ ❓ 规则未命中（com.asterlink.app）：65 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×60 · node_unavailable×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.asterlink.app.MainActivity","windowStartMs":1796887022073,"scans":65,"statuses":{"not_matched":60,"node_unavailable":5},"groups":["订阅667·开屏广告…
- [12-10 15:23:56]ℹ️ ❓ 规则未命中（com.asterlink.app）：128 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×103 · node_unavailable×25 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.asterlink.app.MainActivity","windowStartMs":1796887428404,"scans":128,"statuses":{"not_matched":103,"node_unavailable":25},"groups":["订阅667·开…
- [12-10 15:23:59]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.asterlink.app）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-10 15:24:11]ℹ️ 🧱 规则未参与评估（com.tencent.mm）：已停用组[分段广告-朋友圈广告/分段广告-朋友圈广告/功能类-微信设备快捷登录 等46组] · 当前页面(BizFlutterTLFlutterViewActivity)不适用规则 2 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-朋友圈广告","分段广告-朋友圈广告","功能类-微信设备快捷登录","功能类-自动授权登录","功能类-微信读书网页版扫码登录自动授权","功能类-自动领取红包","功能类-自动[关闭]已抢完的红包","功能类-自动[选…
- [12-10 15:24:31]ℹ️ ⏸️ 扫描未执行（rules_not_alive · tv.danmaku.bilibilihd）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-10 15:25:32]ℹ️ ⏸️ 扫描未执行（rules_not_alive · tv.danmaku.bilibilihd）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-10 15:26:37]ℹ️ ⏸️ 扫描未执行（rules_not_alive · tv.danmaku.bilibilihd）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-10 15:27:38]ℹ️ ⏸️ 扫描未执行（rules_not_alive · tv.danmaku.bilibilihd）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-10 15:28:07]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-10 15:28:07]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-10 15:28:49]ℹ️ 🧭 应用暂无规则（com.deepseek.chat）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-10 15:28:49]ℹ️ 🧱 规则未参与评估（com.deepseek.chat）：已停用组[功能类-自动折叠思考过程/功能类-思考完成后自动折叠思考过程/功能类-选中快速模式时自动切换至专家模式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动折叠思考过程","功能类-思考完成后自动折叠思考过程","功能类-选中快速模式时自动切换至专家模式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-10 15:30:57]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-10 15:38:46]ℹ️ 🧱 规则未参与评估（tv.danmaku.bilibilihd）：已停用组[分段广告-首页、视频播放页广告] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-首页、视频播放页广告"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-10 15:38:50]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-10 15:38:54]ℹ️ ❓ 规则未命中（tv.danmaku.bilibilihd）：202 轮评估未命中（节流汇总：5 窗口同款 · 自 1796887423418） · 组[订阅667·更新提示-全局 / 订阅667·青少年模式-全局 / 订阅667·开屏广告] · node_unavailable×19 · not_matched×177 · MatchTimeout×6 · 样本[规则0] ——上传日志可帮我们补 {"activityId":"tv.danmaku.bili.MainActivityV2","windowStartMs":1796887423418,"scans":202,"statuses":{"node_unavailable":19,"not_matched":177,"MatchTimeout":6},"…
- [12-10 15:39:03]ℹ️ ⏸️ 扫描未执行（rules_not_alive · tv.danmaku.bilibilihd）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-10 15:40:03]ℹ️ ⏸️ 扫描未执行（rules_not_alive · tv.danmaku.bilibilihd）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-10 15:41:04]ℹ️ ⏸️ 扫描未执行（rules_not_alive · tv.danmaku.bilibilihd）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-10 15:42:04]ℹ️ ⏸️ 扫描未执行（rules_not_alive · tv.danmaku.bilibilihd）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-10 15:42:14]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-10 15:42:47]ℹ️ 🧱 规则未参与评估（com.deepseek.chat）：已停用组[功能类-自动折叠思考过程/功能类-思考完成后自动折叠思考过程/功能类-选中快速模式时自动切换至专家模式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动折叠思考过程","功能类-思考完成后自动折叠思考过程","功能类-选中快速模式时自动切换至专家模式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-10 15:42:47]ℹ️ 🧭 应用暂无规则（com.deepseek.chat）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-10 15:49:08]ℹ️ ❓ 规则未命中（tv.danmaku.bilibilihd）：151 轮评估未命中（节流汇总：2 窗口同款 · 自 1796888334559） · 组[订阅667·开屏广告 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×141 · node_unavailable×7 · MatchTimeout×3 · 样本[规则0] ——上传日志可帮我们补规 {"activityId":"com.bilibili.ship.theseus.hd.detail.HDUnitedBizDetailsActivity","windowStartMs":1796888334559,"scans":151,"statuses":{"not_matched":141,"node_una…
- [12-10 15:49:08]ℹ️ ❓ 规则未命中（com.quark.clouddrive）：108 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×98 · node_unavailable×10 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ucpro.BrowserActivity","windowStartMs":1796886924766,"scans":108,"statuses":{"not_matched":98,"node_unavailable":10},"groups":["订阅667·开屏广告-全局…
- [12-10 15:49:08]ℹ️ ❓ 规则未命中（com.asterlink.app）：35 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×20 · node_unavailable×10 · MatchTimeout×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.asterlink.app.MainActivity","windowStartMs":1796887436499,"scans":35,"statuses":{"not_matched":20,"node_unavailable":10,"MatchTimeout":5},"gr…
- [12-10 15:49:08]ℹ️ ❓ 规则未命中（com.coloros.filemanager）：38 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×38 · 样本[规则2] ——上传日志可帮我们补规则 {"activityId":"com.oplus.filemanager.main.ui.MainActivity","windowStartMs":1796886967379,"scans":38,"statuses":{"not_matched":38},"groups":["订阅667·开屏广告-全局","订阅6…
- [12-10 15:49:08]ℹ️ ❓ 规则未命中（com.coloros.weather2）：43 轮评估未命中 · 组[订阅667·更新提示-全局] · not_matched×43 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.oplus.weather.main.view.WeatherMainActivity","windowStartMs":1796886979943,"scans":43,"statuses":{"not_matched":43},"groups":["订阅667·更新提示-全局"…
- [12-10 15:49:08]ℹ️ ❓ 规则未命中（com.oplus.melody）：62 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×61 · query_child_unavailable×1 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.oplus.melody.app.discovery.DiscoveryDialogActivity","windowStartMs":1796887413077,"scans":62,"statuses":{"not_matched":61,"query_child_unavai…

## 4. 异常与失败
（窗口内无警告/错误级记录）
- 上次崩溃堆栈: 无

## 5. 统计摘要
- 详细窗口(120 条内): 执行动作 0 · 动作失败 0 · 匹配未命中汇总 25 · 记录共 80 条
- 失败原因链: 规则未参与评估 15 · 点击后广告疑似仍在 0 · 引擎闸门拦截 24
- 应用触发榜: 暂无触发

## 6. 日志说明
- 采集范围: 详细引擎日志表(上限 1200 条,本次取最近 120 条) + 触发记录表(上限 500 条,本次取 30 条) + 崩溃存档(≤20 份,非删除式读取)
- 统计口径: 「进程本次启动」计数为本次进程生命周期累计;「窗口」指本次上传所取日志条数范围;能耗口径与 7.15.14 一致(系数估算,非实测)
- 失败诊断链: 规则未参与评估(停用/不兼容/版本门槛/页面不适用) · 规则未命中(含首个未命中样本) · 动作失败(细分节点不可见/拒绝点击/手势缺失) · 点击后广告疑似仍在(代理信号) · 引擎闸门拦截
- 跳过结果状态机(v8.1.1): 动作成功后 8s 观察窗内——同规则不再命中或页面切换 → splash_dismissed；无后续证据 → result_unknown；同规则再次命中 → action_no_effect 链。同一 eventId 贯穿动作行与结果行
- 性能口径: p50/p95 为最近 64 个样本的分布，事件→动作为「事件到达→动作完成」粗口径（含排队），扫描→命中为单轮扫描内首个命中耗时
- 口径说明(v8.1.8): 「执行动作/触发/累计触发」= 动作执行成功，不等于广告确认消失；只有「已确认广告消失」才是确认口径（动作行与结果行经 eventId 关联）
- 脱敏说明: 手机号/身份证/邮箱/IPv4 在提交前后双层脱敏;屏幕内容不会上传;订阅与规则数据仅含包名/类名/选择器文本
