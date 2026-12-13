<!-- skip-ad-record:{"schema":2,"type":"engine-log","device":"cca1c1fe","model":"OPPO PMH110","android":"17","sdk":37,"ver":"2.1.33","code":96400,"ch":"72小时自动","at":"2026-12-13T02:23:41Z"} -->

## 0. 批次历史（本设备上传事务日志，最近 1 次）
| 时间 | 版本 | 动作 | 确认消失 | 未命中 | 失败 |
|---|---|---|---|---|---|
| 2026-12-13 10:23 | v2.1.33 | 1 | 1 | 13 | 0 |

## 1. 基本环境
- 应用: 开屏卫士 v2.1.33 (96400) · 通道 gkd
- 设备: OPPO PMH110 (OP61E9L1), Android 17 (SDK 37)
- 上传设备号: cca1c1fe（安装内稳定随机标识，用于日志归并关联，非硬件标识）
- 引擎状态: 无障碍服务运行中
- 上传时前台应用: 
- 进程本次启动: 无障碍事件 2785 · 规则扫描 354 · 拦截总数(累计) 1
- 上传通道: 72小时自动
- 能耗估算: 866 µWh（事件 2785×0.22 + 扫描 354×0.72，系数估算非实测）

## 2. 最新触发记录（最多 30 条）
- [12-13 09:56:12] ⚡ 执行动作（233乐园 · 开屏广告-全局 · 规则）：clickNode · 成功 {"kind":"action_performed","message":"⚡ 执行动作（233乐园 · 开屏广告-全局 · 规则）：clickNode · 成功","actionType":"clickNode","result":true,"durationMs":261,"subsId":667,"subsVer… · ✅已确认广告消失

## 3. 详细执行记录（引擎日志最近 120 条，时间正序；表内保留最近 1200 条）
- [12-13 09:52:13]ℹ️ 🧩 内嵌订阅已启用：id667的GKD订阅🚀（id=667 · 1014 款应用）
- [12-13 09:52:13]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-13 09:52:13]ℹ️ 📦 厂商预装应用补充规则已合入本地订阅（批次 v6）：新增 9 款：com.hihonor.cloudmusic、com.hihonor.youku.video、com.hihonor.health、cn.longniu.pages、com.chuange.youjia、com.yxl.medicinemanager、com.zhaopin.social、com.douban.frodo、com
- [12-13 09:52:13]ℹ️ 🛡️ 豆瓣开屏误触治理（#2237）：上游订阅坐标点击组已默认停用，官方安全规则（文本/控件面，无坐标）已合入本地订阅——需要坐标兜底可在订阅页按应用重开
- [12-13 09:52:13]ℹ️ 🛡️ 微信朋友圈误触治理（#2302）：上游订阅朋友圈规则组已默认停用（头像启发式坐标 + 任意页返回键 = 误触源），官方精准版已合入本地订阅（默认关：文字/结构点击 + 隐藏广告标记坐标限 3 次 + 返回键只救广告落地页）——需要朋友圈广告跳过的请在订阅页开启官方组
- [12-13 09:52:21]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-13 09:52:25]ℹ️ 🔔 发现新版本 v2.1.33（顶部横幅已提示，下载见「版本」页）
- [12-13 09:53:42]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-13 09:53:46]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-13 09:55:02]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-13 09:55:02]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-13 09:55:31]ℹ️ 🧭 应用暂无规则（com.android.permissioncontroller）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-13 09:55:31]ℹ️ 🧱 规则未参与评估（com.android.permissioncontroller）：已停用组[权限提示-定位权限/权限提示-vivo-指定媒体内容] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["权限提示-定位权限","权限提示-vivo-指定媒体内容"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-13 09:55:32]ℹ️ 🧭 应用暂无规则（com.oplus.safecenter）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-13 09:56:07]ℹ️ 🧭 应用暂无规则（com.coloros.assistantscreen）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-13 09:56:12]ℹ️ ⚡ 执行动作（233乐园 · 开屏广告-全局 · 规则）：clickNode · 成功 {"kind":"action_performed","message":"⚡ 执行动作（233乐园 · 开屏广告-全局 · 规则）：clickNode · 成功","actionType":"clickNode","result":true,"durationMs":261,"subsId":667,"subsVer…
- [12-13 09:56:12]ℹ️ 🧭 应用暂无规则（com.oplus.games）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-13 09:56:44]ℹ️ 🧱 规则未参与评估（com.xunlei.downloadprovider）：已停用组[分段广告/全屏广告/更新提示 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告","全屏广告","更新提示","局部广告-卡片广告","权限提示-通知权限"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-13 09:56:44]ℹ️ ✅ 跳过结果确认（com.meta.box · 开屏广告-全局 · 规则）：目标消失(同页规则不再命中) · 32612ms 内取得证据 · E1-15a0z {"eventId":"E1-15a0z","appId":"com.meta.box","activityId":"com.meta.box.ui.main.MainActivity","groupName":"开屏广告-全局","ruleName":"","evidence":"目标消失(同页规则不再命中)","s…
- [12-13 09:56:52]ℹ️ ❓ 规则未命中（com.xunlei.downloadprovider）：101 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×100 · query_child_unavailable×1 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.xunlei.web.XLWebViewActivity$XLWebViewActivityImpl","windowStartMs":1797127004774,"scans":101,"statuses":{"not_matched":100,"query_child_unav…
- [12-13 09:57:00]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.xunlei.downloadprovider）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-13 09:57:16]ℹ️ 🧭 应用暂无规则（com.baidu.input_oppo）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-13 09:58:02]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.xunlei.downloadprovider）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-13 09:58:41]ℹ️ 🧭 应用暂无规则（com.android.documentsui）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-13 09:58:41]ℹ️ 🧱 规则未参与评估（com.android.documentsui）：已停用组[功能类-允许第三方应用访问文件夹/功能类-使用此文件夹/功能类-自动选择排序方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-允许第三方应用访问文件夹","功能类-使用此文件夹","功能类-自动选择排序方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-13 09:58:48]ℹ️ ❓ 规则未命中（com.xunlei.downloadprovider）：18 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×15 · query_child_unavailable×3 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.xunlei.downloadprovider.xpan.share.activity.XPanShareLocationActivity","windowStartMs":1797127012860,"scans":18,"statuses":{"not_matched":15,…
- [12-13 09:58:57]ℹ️ ❓ 规则未命中（com.xunlei.downloadprovider）：94 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×89 · node_unavailable×3 · query_child_unavailable×2 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.xunlei.downloadprovider.download.center.DownloadCenterActivity","windowStartMs":1797127128751,"scans":94,"statuses":{"not_matched":89,"node_u…
- [12-13 09:59:03]ℹ️ 🧭 应用暂无规则（bin.mt.plus）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-13 09:59:03]ℹ️ 🧱 规则未参与评估（bin.mt.plus）：已停用组[更新提示/通知提示-优惠活动弹窗] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["更新提示","通知提示-优惠活动弹窗"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-13 09:59:48]ℹ️ ❓ 规则未命中（com.taocrypt.micmask）：67 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×54 · node_unavailable×13 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.taocrypt.micmask.MainActivity","windowStartMs":1797127115802,"scans":67,"statuses":{"not_matched":54,"node_unavailable":13},"groups":["订阅667·…
- [12-13 09:59:56]ℹ️ ❓ 规则未命中（com.taocrypt.micmask）：126 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×103 · node_unavailable×23 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.taocrypt.micmask.MainActivity","windowStartMs":1797127188751,"scans":126,"statuses":{"not_matched":103,"node_unavailable":23},"groups":["订阅66…
- [12-13 10:00:22]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.taocrypt.micmask）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-13 10:01:22]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.taocrypt.micmask）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-13 10:01:36]ℹ️ 🧱 规则未参与评估（com.tencent.mobileqq）：已停用组[局部广告/分段广告/功能类-设备登录授权 等21组] · 当前页面(SplashActivity)不适用规则 1 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["局部广告","分段广告","功能类-设备登录授权","功能类-自动[勾选]同意协议","功能类-自动[勾选]原图","功能类-自动点击查看原图","更新提示","更新提示-消息页面-顶部","局部广告-聊天页面广告","局部广告-可…
- [12-13 10:01:45]ℹ️ ❓ 规则未命中（com.tencent.mobileqq）：65 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×65 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.tencent.mobileqq.activity.SplashActivity","windowStartMs":1797127296895,"scans":65,"statuses":{"not_matched":65},"groups":["订阅667·开屏广告"],"sam…
- [12-13 10:01:49]ℹ️ ❓ 规则未命中（com.taocrypt.micmask）：95 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×64 · node_unavailable×18 · MatchTimeout×13 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.taocrypt.micmask.MainActivity","windowStartMs":1797127196822,"scans":95,"statuses":{"not_matched":64,"node_unavailable":18,"MatchTimeout":13}…
- [12-13 10:03:00]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.xunlei.downloadprovider）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-13 10:04:01]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.xunlei.downloadprovider）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-13 10:04:43]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-13 10:04:51]ℹ️ 🧭 应用暂无规则（com.android.packageinstaller）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-13 10:04:51]ℹ️ 🧱 规则未参与评估（com.android.packageinstaller）：已停用组[功能类-自动安装应用/功能类-授权本次安装/功能类-继续安装高风险应用 等8组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动安装应用","功能类-授权本次安装","功能类-继续安装高风险应用","功能类-勾选[已了解应用风险检测结果]","功能类-InstallerX自动安装","功能类-确认[未查询到此应用的 ICP 核准信息]","功能类…
- [12-13 10:05:05]ℹ️ ❓ 规则未命中（com.xbq.awhddtjj）：115 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×100 · node_unavailable×15 · 样本[规则0] ——上传日志可帮我们补规则 {"windowStartMs":1797127497695,"scans":115,"statuses":{"not_matched":100,"node_unavailable":15},"groups":["订阅667·开屏广告-全局","订阅667·更新提示-全局","订阅667·青少年模式-全局"],"sam…
- [12-13 10:05:22]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.xbq.awhddtjj）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-13 10:06:22]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.xbq.awhddtjj）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-13 10:07:22]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.xbq.awhddtjj）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-13 10:08:05]ℹ️ 🧭 应用暂无规则（com.baidu.input_oppo）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-13 10:08:22]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.xbq.awhddtjj）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-13 10:10:00]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.xbq.awhddtjj）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-13 10:11:00]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.xbq.awhddtjj）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-13 10:12:00]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.xbq.awhddtjj）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-13 10:13:23]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.xbq.awhddtjj）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-13 10:14:23]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.xbq.awhddtjj）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-13 10:15:25]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.xbq.awhddtjj）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-13 10:16:37]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.xbq.awhddtjj）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-13 10:16:38]ℹ️ 🧭 应用暂无规则（com.coloros.assistantscreen）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-13 10:16:47]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-13 10:16:50]ℹ️ 🧱 规则未参与评估（com.smile.gifmaker）：已停用组[全屏广告-红包弹窗/局部广告-首页左侧红包悬浮控件/功能类-推荐关注 等6组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告-红包弹窗","局部广告-首页左侧红包悬浮控件","功能类-推荐关注","评价提示","全屏广告-直播间广告","分段广告-信息流广告"],"versionFilteredRules":0,"activityFiltered…
- [12-13 10:18:19]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-13 10:19:23]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-13 10:20:23]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-13 10:21:23]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-13 10:22:58]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-13 10:23:41]ℹ️ ❓ 规则未命中（com.xunlei.downloadprovider）：217 轮评估未命中（节流汇总：5 窗口同款 · 自 1797127137875） · 组[订阅667·开屏广告] · not_matched×209 · query_child_unavailable×8 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.xunlei.downloadprovider.download.center.DownloadCenterActivity","windowStartMs":1797127137875,"scans":217,"statuses":{"not_matched":209,"quer…
- [12-13 10:23:41]ℹ️ ❓ 规则未命中（com.taocrypt.micmask）：52 轮评估未命中（节流汇总：2 窗口同款 · 自 1797127309081） · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×52 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.taocrypt.micmask.MainActivity","windowStartMs":1797127309081,"scans":52,"statuses":{"not_matched":52},"groups":["订阅667·开屏广告-全局","订阅667·更新提示-全…
- [12-13 10:23:41]ℹ️ ❓ 规则未命中（com.tencent.mobileqq）：18 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×18 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.tencent.mobileqq.activity.SplashActivity","windowStartMs":1797127305332,"scans":18,"statuses":{"not_matched":18},"groups":["订阅667·开屏广告"],"sam…
- [12-13 10:23:41]ℹ️ ❓ 规则未命中（com.xbq.awhddtjj）：25 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×15 · node_unavailable×5 · MatchTimeout×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.xbq.awhddtjj.ui.MainActivity","windowStartMs":1797127505825,"scans":25,"statuses":{"not_matched":15,"node_unavailable":5,"MatchTimeout":5},"g…
- [12-13 10:23:41]ℹ️ ❓ 规则未命中（com.smile.gifmaker）：53 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×43 · node_unavailable×5 · MatchTimeout×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1797128215860,"scans":53,"statuses":{"not_matched":43,"node_unavailable":5,"MatchTimeout":5},"gr…

## 4. 异常与失败
（窗口内无警告/错误级记录）
- 上次崩溃堆栈: 无

## 5. 统计摘要
- 详细窗口(120 条内): 执行动作 1 · 动作失败 0 · 匹配未命中汇总 13 · 记录共 67 条
- 失败原因链: 规则未参与评估 12 · 点击后广告疑似仍在 0 · 引擎闸门拦截 22
- 跳过结果链: 已确认广告消失 1 · 结果未确认 0（eventId 关联动作行）
- 匹配性能窗口(最近样本): 事件→动作 286/286(n=1) · 动作API耗时 261/261(n=1)（p50/p95, ms）
- 应用触发榜: 233乐园(com.meta.box) 1 次（动作执行口径，非确认跳过）

## 6. 日志说明
- 采集范围: 详细引擎日志表(上限 1200 条,本次取最近 120 条) + 触发记录表(上限 500 条,本次取 30 条) + 崩溃存档(≤20 份,非删除式读取)
- 统计口径: 「进程本次启动」计数为本次进程生命周期累计;「窗口」指本次上传所取日志条数范围;能耗口径与 7.15.14 一致(系数估算,非实测)
- 失败诊断链: 规则未参与评估(停用/不兼容/版本门槛/页面不适用) · 规则未命中(含首个未命中样本) · 动作失败(细分节点不可见/拒绝点击/手势缺失) · 点击后广告疑似仍在(代理信号) · 引擎闸门拦截
- 跳过结果状态机(v8.1.1): 动作成功后 8s 观察窗内——同规则不再命中或页面切换 → splash_dismissed；无后续证据 → result_unknown；同规则再次命中 → action_no_effect 链。同一 eventId 贯穿动作行与结果行
- 性能口径: p50/p95 为最近 64 个样本的分布，事件→动作为「事件到达→动作完成」粗口径（含排队），扫描→命中为单轮扫描内首个命中耗时
- 口径说明(v8.1.8): 「执行动作/触发/累计触发」= 动作执行成功，不等于广告确认消失；只有「已确认广告消失」才是确认口径（动作行与结果行经 eventId 关联）
- 脱敏说明: 手机号/身份证/邮箱/IPv4 在提交前后双层脱敏;屏幕内容不会上传;订阅与规则数据仅含包名/类名/选择器文本
