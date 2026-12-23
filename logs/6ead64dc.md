<!-- skip-ad-record:{"schema":2,"type":"engine-log","device":"6ead64dc","model":"Tianyi1Hao2022 TYH212U","android":"11","sdk":30,"ver":"2.1.49","code":98100,"ch":"72小时自动","at":"2026-12-23T02:27:03Z"} -->

## 0. 批次历史（本设备上传事务日志，最近 1 次）
| 时间 | 版本 | 动作 | 确认消失 | 未命中 | 失败 |
|---|---|---|---|---|---|
| 2026-12-23 10:27 | v2.1.49 | 0 | 0 | 12 | 0 |

## 1. 基本环境
- 应用: 开屏卫士 v2.1.49 (98100) · 通道 gkd
- 设备: Tianyi1Hao2022 TYH212U (ARES), Android 11 (SDK 30)
- 上传设备号: 6ead64dc（安装内稳定随机标识，用于日志归并关联，非硬件标识）
- 引擎状态: 无障碍服务运行中
- 上传时前台应用: 
- 进程本次启动: 无障碍事件 2065 · 规则扫描 118 · 拦截总数(累计) 0
- 上传通道: 72小时自动
- 能耗估算: 538 µWh（事件 2065×0.22 + 扫描 118×0.72，系数估算非实测）

## 2. 最新触发记录（最多 30 条）
（暂无触发记录：引擎尚未成功执行任何规则——结合第 3 节匹配未命中汇总可定位原因）

## 3. 详细执行记录（引擎日志最近 120 条，时间正序；表内保留最近 1200 条）
- [12-23 09:53:41]ℹ️ 🧩 内嵌订阅已启用：id667的GKD订阅🚀（id=667 · 1014 款应用）
- [12-23 09:53:41]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-23 09:53:41]⚠️ 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := false，与首页「暂停防护」按钮语义一致）
- [12-23 09:53:41]ℹ️ 📦 厂商预装应用补充规则已合入本地订阅（批次 v13）：新增 14 款：com.hihonor.cloudmusic、com.hihonor.youku.video、com.hihonor.health、cn.longniu.pages、com.chuange.youjia、com.yxl.medicinemanager、com.zhaopin.social、com.douban.frodo、c
- [12-23 09:53:41]ℹ️ 🛡️ 豆瓣开屏误触治理（#2237）：上游订阅坐标点击组已默认停用，官方安全规则（文本/控件面，无坐标）已合入本地订阅——需要坐标兜底可在订阅页按应用重开
- [12-23 09:53:41]ℹ️ 🛡️ 微信朋友圈误触治理（#2302）：上游订阅朋友圈规则组已默认停用（头像启发式坐标 + 任意页返回键 = 误触源），官方精准版已合入本地订阅（默认关：文字/结构点击 + 隐藏广告标记坐标限 3 次 + 返回键只救广告落地页）——需要朋友圈广告跳过的请在订阅页开启官方组
- [12-23 09:53:41]ℹ️ 🛡️ 拼多多 back 误触治理（#2804）：上游订阅弹窗广告规则组已默认停用（返回键动作挂在首页主框架上——点个人中心被弹回首页的误触源），官方安全版已合入本地订阅（只点结构关闭钮，绝不按返回键）——需要弹窗跳过的请在订阅页开启安全版组
- [12-23 09:53:42]ℹ️ ⏸ 防护已暂停（暂停期间不匹配不点击）
- [12-23 09:53:48]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-23 09:53:49]ℹ️ 🔔 发现新版本 v2.1.49（顶部横幅已提示，下载见「版本」页）
- [12-23 09:55:15]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-23 09:55:18]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-23 09:55:36]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-23 09:55:36]ℹ️ ✅ 全局规则组审计：3 组启用、全局规则 4 条——开屏广告-全局链路健康（普通应用由全局组兜底命中）
- [12-23 09:55:40]⚠️ 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := true，与首页「暂停防护」按钮语义一致）
- [12-23 09:55:41]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-23 09:55:43]ℹ️ 🧭 应用暂无规则（com.rv.systemuitools）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-23 09:56:11]ℹ️ ⚙️ 后台隐藏 → 开
- [12-23 09:56:51]ℹ️ 🧱 规则未参与评估（android）：已停用组[功能类-app无响应-关闭/功能类-VIVO-继续使用VPN] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-app无响应-关闭","功能类-VIVO-继续使用VPN"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-23 09:56:52]ℹ️ 🧭 应用暂无规则（com.android.packageinstaller）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-23 09:56:52]ℹ️ 🧱 规则未参与评估（com.android.packageinstaller）：已停用组[功能类-自动安装应用/功能类-授权本次安装/功能类-继续安装高风险应用 等9组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动安装应用","功能类-授权本次安装","功能类-继续安装高风险应用","功能类-勾选[已了解应用风险检测结果]","功能类-InstallerX自动安装","功能类-确认[未查询到此应用的 ICP 核准信息]","功能类…
- [12-23 09:57:03]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-23 09:57:03]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-23 09:57:07]ℹ️ 🧱 规则未参与评估（com.android.packageinstaller）：已停用组[功能类-自动安装应用/功能类-授权本次安装/功能类-继续安装高风险应用 等9组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动安装应用","功能类-授权本次安装","功能类-继续安装高风险应用","功能类-勾选[已了解应用风险检测结果]","功能类-InstallerX自动安装","功能类-确认[未查询到此应用的 ICP 核准信息]","功能类…
- [12-23 09:57:07]ℹ️ ✅ 全局规则组审计：3 组启用、全局规则 5 条——开屏广告-全局链路健康（普通应用由全局组兜底命中）
- [12-23 09:58:19]ℹ️ 🧱 规则未参与评估（com.phoenix.read）：已停用组[功能类-[上滑]继续看短剧/权限提示-通知权限] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-[上滑]继续看短剧","权限提示-通知权限"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-23 09:58:22]ℹ️ 🧭 应用暂无规则（com.rv.systemuitools）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-23 09:58:34]ℹ️ ❓ 规则未命中（com.ovital.ovitalMap）：127 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×110 · node_unavailable×17 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ovital.ovitalMap.ovitalMapActivity","windowStartMs":1797991106105,"scans":127,"statuses":{"not_matched":110,"node_unavailable":17},"groups":[…
- [12-23 09:58:36]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ovital.ovitalMap）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 09:59:49]ℹ️ ❓ 规则未命中（com.phoenix.read）：9 轮评估未命中 · 组[订阅667·开屏广告-全局] · not_matched×9 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.component.shortvideo.impl.fullscreen.ShortSeriesLandActivity","windowStartMs":1797991100344,"scans":9,"statuses":{"not_matched":9…
- [12-23 09:59:58]ℹ️ ❓ 规则未命中（com.phoenix.read）：1 轮评估未命中 · 组[订阅667·开屏广告-全局] · query_child_unavailable×1 ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.component.shortvideo.impl.fullscreen.ShortSeriesLandActivity","windowStartMs":1797991189534,"scans":1,"statuses":{"query_child_un…
- [12-23 10:00:05]ℹ️ 🧱 规则未参与评估（com.ygkj.chelaile.standard）：已停用组[更新提示/功能类-自动选第1个车🚗/功能类-自动选第1个车🚗后打开地图🗺️ 等4组] · 当前页面(PanelHostActivity)不适用规则 3 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["更新提示","功能类-自动选第1个车🚗","功能类-自动选第1个车🚗后打开地图🗺️","功能类-网络错误自动重试"],"versionFilteredRules":0,"activityFilteredRules":3}
- [12-23 10:00:14]ℹ️ ❓ 规则未命中（com.ygkj.chelaile.standard）：202 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·青少年模式-全局 / 订阅667·局部广告-卡片广告 / 订阅667·全屏广告-弹窗广告] · not_matched×181 · node_unavailable×21 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"dev.xesam.chelaile.app.module.PanelHostActivity","windowStartMs":1797991205782,"scans":202,"statuses":{"not_matched":181,"node_unavailable":21},"…
- [12-23 10:00:24]ℹ️ ❓ 规则未命中（com.ygkj.chelaile.standard）：25 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·青少年模式-全局 / 订阅667·局部广告-卡片广告 / 订阅667·全屏广告-弹窗广告] · not_matched×17 · node_unavailable×4 · MatchTimeout×4 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"dev.xesam.chelaile.app.module.PanelHostActivity","windowStartMs":1797991214134,"scans":25,"statuses":{"not_matched":17,"node_unavailable":4,"Matc…
- [12-23 10:00:32]ℹ️ ❓ 规则未命中（com.ygkj.chelaile.standard）：126 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·青少年模式-全局 / 订阅667·局部广告-卡片广告 / 订阅667·全屏广告-弹窗广告] · MatchTimeout×56 · not_matched×65 · node_unavailable×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"dev.xesam.chelaile.app.module.PanelHostActivity","windowStartMs":1797991224032,"scans":126,"statuses":{"MatchTimeout":56,"not_matched":65,"node_u…
- [12-23 10:00:33]ℹ️ ❓ 规则未命中（com.phoenix.read）：3 轮评估未命中 · 组[订阅667·开屏广告-全局] · not_matched×3 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.component.shortvideo.impl.fullscreen.ShortSeriesLandActivity","windowStartMs":1797991198625,"scans":3,"statuses":{"not_matched":3…
- [12-23 10:00:41]ℹ️ ❓ 规则未命中（com.phoenix.read）：35 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×35 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.component.shortvideo.impl.fullscreen.ShortSeriesLandActivity","windowStartMs":1797991233673,"scans":35,"statuses":{"not_matched":…
- [12-23 10:00:43]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 10:01:43]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 10:02:44]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 10:03:45]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 10:04:45]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 10:05:46]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 10:06:46]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 10:07:46]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 10:08:47]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 10:09:47]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 10:10:48]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 10:11:48]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 10:12:49]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 10:13:49]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 10:14:50]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 10:15:50]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 10:16:51]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 10:17:51]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 10:18:52]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 10:19:52]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 10:20:52]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 10:21:53]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 10:22:53]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 10:23:54]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 10:24:54]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 10:25:54]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 10:26:55]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 10:27:03]ℹ️ ❓ 规则未命中（com.phoenix.read）：14 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×8 · MatchTimeout×6 · 样本[规则1] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.component.shortvideo.impl.fullscreen.ShortSeriesLandActivity","windowStartMs":1797991241753,"scans":14,"statuses":{"not_matched":…
- [12-23 10:27:03]ℹ️ ❓ 规则未命中（com.ovital.ovitalMap）：26 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×14 · MatchTimeout×12 · 样本[规则2] ——上传日志可帮我们补规则 {"activityId":"com.ovital.ovitalMap.ovitalMapActivity","windowStartMs":1797991114386,"scans":26,"statuses":{"not_matched":14,"MatchTimeout":12},"groups":["订阅667…
- [12-23 10:27:03]ℹ️ ❓ 规则未命中（com.globaltide）：67 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×62 · node_unavailable×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.slt.act.HomeActivity","windowStartMs":1797991195269,"scans":67,"statuses":{"not_matched":62,"node_unavailable":5},"groups":["订阅667·开屏广告-全局","…
- [12-23 10:27:03]ℹ️ ❓ 规则未命中（com.ygkj.chelaile.standard）：22 轮评估未命中（节流汇总：1 窗口同款 · 自 1797991232035） · 组[订阅667·开屏广告-全局 / 订阅667·青少年模式-全局 / 订阅667·局部广告-卡片广告 / 订阅667·全屏广告-弹窗广告] · MatchTimeout×12 · not_matched×10 · 样本[规则0] ——上传日志 {"activityId":"dev.xesam.chelaile.app.module.PanelHostActivity","windowStartMs":1797991232035,"scans":22,"statuses":{"MatchTimeout":12,"not_matched":10},"groups…

## 4. 异常与失败
- [12-23 09:53:41] 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := false，与首页「暂停防护」按钮语义一致）
- [12-23 09:55:40] 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := true，与首页「暂停防护」按钮语义一致）
- 上次崩溃堆栈: 无

## 5. 统计摘要
- 详细窗口(120 条内): 执行动作 0 · 动作失败 0 · 匹配未命中汇总 12 · 记录共 68 条
- 失败原因链: 规则未参与评估 8 · 点击后广告疑似仍在 0 · 引擎闸门拦截 28
- 检出通道窗口: 地板补偿派发 1851 次
- 应用触发榜: 暂无触发

## 6. 日志说明
- 采集范围: 详细引擎日志表(上限 1200 条,本次取最近 120 条) + 触发记录表(上限 500 条,本次取 30 条) + 崩溃存档(≤20 份,非删除式读取)
- 统计口径: 「进程本次启动」计数为本次进程生命周期累计;「窗口」指本次上传所取日志条数范围;能耗口径与 7.15.14 一致(系数估算,非实测)
- 失败诊断链: 规则未参与评估(停用/不兼容/版本门槛/页面不适用) · 规则未命中(含首个未命中样本) · 动作失败(细分节点不可见/拒绝点击/手势缺失) · 点击后广告疑似仍在(代理信号) · 引擎闸门拦截
- 跳过结果状态机(v8.1.1): 动作成功后 8s 观察窗内——同规则不再命中或页面切换 → splash_dismissed；无后续证据 → result_unknown；同规则再次命中 → action_no_effect 链。同一 eventId 贯穿动作行与结果行
- 性能口径: p50/p95 为最近 64 个样本的分布，事件→动作为「事件到达→动作完成」粗口径（含排队），扫描→命中为单轮扫描内首个命中耗时
- 口径说明(v8.1.8): 「执行动作/触发/累计触发」= 动作执行成功，不等于广告确认消失；只有「已确认广告消失」才是确认口径（动作行与结果行经 eventId 关联）
- 脱敏说明: 手机号/身份证/邮箱/IPv4 在提交前后双层脱敏;屏幕内容不会上传;订阅与规则数据仅含包名/类名/选择器文本
