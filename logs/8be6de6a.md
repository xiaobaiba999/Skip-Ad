<!-- skip-ad-record:{"schema":2,"type":"engine-log","device":"8be6de6a","model":"HUAWEI NOH-AN01","android":"12","sdk":31,"ver":"2.1.49","code":98100,"ch":"72小时自动","at":"2026-12-23T02:57:04Z"} -->

## 0. 批次历史（本设备上传事务日志，最近 1 次）
| 时间 | 版本 | 动作 | 确认消失 | 未命中 | 失败 |
|---|---|---|---|---|---|
| 2026-12-23 10:57 | v2.1.49 | 10 | 4 | 9 | 0 |

## 1. 基本环境
- 应用: 开屏卫士 v2.1.49 (98100) · 通道 gkd
- 设备: HUAWEI NOH-AN01 (HWNOH), Android 12 (SDK 31)
- 上传设备号: 8be6de6a（安装内稳定随机标识，用于日志归并关联，非硬件标识）
- 引擎状态: 无障碍服务运行中
- 上传时前台应用: 
- 进程本次启动: 无障碍事件 2783 · 规则扫描 992 · 拦截总数(累计) 10
- 上传通道: 72小时自动
- 能耗估算: 1326 µWh（事件 2783×0.22 + 扫描 992×0.72，系数估算非实测）

## 2. 最新触发记录（最多 30 条）
- [12-23 10:09:35] ⚡ 执行动作（天气 · 开屏广告 · 规则）：clickCenter · 成功 · 检出:/event/fresh/209ms {"kind":"action_performed","message":"⚡ 执行动作（天气 · 开屏广告 · 规则）：clickCenter · 成功 · 检出:/event/fresh/209ms","actionType":"clickCenter","result":true,"durationMs":156… · ❔结果未确认
- [12-23 09:52:37] ⚡ 执行动作（百度网盘 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/foreground/fresh/426ms {"kind":"action_performed","message":"⚡ 执行动作（百度网盘 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/foreground/fresh/426ms","actionType":"clickNode","result":true,"durationM… · ❔结果未确认
- [12-23 09:52:23] ⚡ 执行动作（LX-X Music · 开屏广告-全局 · 规则）：clickCenter · 成功 · 检出:/event/fresh/115ms {"kind":"action_performed","message":"⚡ 执行动作（LX-X Music · 开屏广告-全局 · 规则）：clickCenter · 成功 · 检出:/event/fresh/115ms","actionType":"clickCenter","result":true,"dura… · ✅已确认广告消失
- [12-23 09:51:58] ⚡ 执行动作（LX-X Music · 开屏广告-全局 · 规则）：clickCenter · 成功 · 检出:/root/settled/95ms {"kind":"action_performed","message":"⚡ 执行动作（LX-X Music · 开屏广告-全局 · 规则）：clickCenter · 成功 · 检出:/root/settled/95ms","actionType":"clickCenter","result":true,"dura… · ❔结果未确认
- [12-23 09:51:55] ⚡ 执行动作（LX-X Music · 开屏广告-全局 · 规则）：clickCenter · 成功 · 检出:/root/settled/411ms {"kind":"action_performed","message":"⚡ 执行动作（LX-X Music · 开屏广告-全局 · 规则）：clickCenter · 成功 · 检出:/root/settled/411ms","actionType":"clickCenter","result":true,"dur… · 🔁点击后广告疑似仍在
- [12-23 09:51:07] ⚡ 执行动作（LX-X Music · 开屏广告-全局 · 规则）：clickCenter · 成功 · 检出:/root/fresh/58ms {"kind":"action_performed","message":"⚡ 执行动作（LX-X Music · 开屏广告-全局 · 规则）：clickCenter · 成功 · 检出:/root/fresh/58ms","actionType":"clickCenter","result":true,"durati… · ❔结果未确认
- [12-23 09:51:06] ⚡ 执行动作（LX-X Music · 开屏广告-全局 · 规则）：clickCenter · 成功 · 检出:/root/fresh/98ms {"kind":"action_performed","message":"⚡ 执行动作（LX-X Music · 开屏广告-全局 · 规则）：clickCenter · 成功 · 检出:/root/fresh/98ms","actionType":"clickCenter","result":true,"durati… · ❔结果未确认
- [12-23 09:50:55] ⚡ 执行动作（LX-X Music · 开屏广告-全局 · 规则）：clickCenter · 成功 · 检出:/root/fresh/867ms {"kind":"action_performed","message":"⚡ 执行动作（LX-X Music · 开屏广告-全局 · 规则）：clickCenter · 成功 · 检出:/root/fresh/867ms","actionType":"clickCenter","result":true,"durat… · 🔁点击后广告疑似仍在
- [12-23 09:49:33] ⚡ 执行动作（百度网盘 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/event/fresh/322ms {"kind":"action_performed","message":"⚡ 执行动作（百度网盘 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/event/fresh/322ms","actionType":"clickNode","result":true,"durationMs":32… · 🔁点击后广告疑似仍在
- [12-23 09:45:00] ⚡ 执行动作（葫芦侠 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/root/fresh/0ms {"kind":"action_performed","message":"⚡ 执行动作（葫芦侠 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/root/fresh/0ms","actionType":"clickNode","result":true,"durationMs":10,"de… · ✅已确认广告消失

## 3. 详细执行记录（引擎日志最近 120 条，时间正序；表内保留最近 1200 条）
- [12-23 09:42:05]⚠️ 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := false，与首页「暂停防护」按钮语义一致）
- [12-23 09:42:06]ℹ️ 🧩 内嵌订阅已启用：id667的GKD订阅🚀（id=667 · 1014 款应用）
- [12-23 09:42:06]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-23 09:42:06]ℹ️ 📦 厂商预装应用补充规则已合入本地订阅（批次 v13）：新增 14 款：com.hihonor.cloudmusic、com.hihonor.youku.video、com.hihonor.health、cn.longniu.pages、com.chuange.youjia、com.yxl.medicinemanager、com.zhaopin.social、com.douban.frodo、c
- [12-23 09:42:06]ℹ️ 🛡️ 豆瓣开屏误触治理（#2237）：上游订阅坐标点击组已默认停用，官方安全规则（文本/控件面，无坐标）已合入本地订阅——需要坐标兜底可在订阅页按应用重开
- [12-23 09:42:06]ℹ️ ⏸ 防护已暂停（暂停期间不匹配不点击）
- [12-23 09:42:06]ℹ️ 🛡️ 微信朋友圈误触治理（#2302）：上游订阅朋友圈规则组已默认停用（头像启发式坐标 + 任意页返回键 = 误触源），官方精准版已合入本地订阅（默认关：文字/结构点击 + 隐藏广告标记坐标限 3 次 + 返回键只救广告落地页）——需要朋友圈广告跳过的请在订阅页开启官方组
- [12-23 09:42:06]ℹ️ 🛡️ 拼多多 back 误触治理（#2804）：上游订阅弹窗广告规则组已默认停用（返回键动作挂在首页主框架上——点个人中心被弹回首页的误触源），官方安全版已合入本地订阅（只点结构关闭钮，绝不按返回键）——需要弹窗跳过的请在订阅页开启安全版组
- [12-23 09:42:10]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-23 09:42:10]ℹ️ 🔔 发现新版本 v2.1.49（顶部横幅已提示，下载见「版本」页）
- [12-23 09:43:08]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-23 09:43:09]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-23 09:43:45]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-23 09:43:45]ℹ️ ✅ 全局规则组审计：3 组启用、全局规则 4 条——开屏广告-全局链路健康（普通应用由全局组兜底命中）
- [12-23 09:43:46]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-23 09:43:46]ℹ️ ⏸️ 扫描未执行（matching_disabled）——引擎闸门拦截，广告不会被处理
- [12-23 09:43:50]⚠️ 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := true，与首页「暂停防护」按钮语义一致）
- [12-23 09:44:37]ℹ️ ⚙️ 后台隐藏 → 开
- [12-23 09:44:46]ℹ️ 🧭 应用暂无规则（com.huawei.intelligent）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-23 09:45:00]ℹ️ ⚡ 执行动作（葫芦侠 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/root/fresh/0ms {"kind":"action_performed","message":"⚡ 执行动作（葫芦侠 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/root/fresh/0ms","actionType":"clickNode","result":true,"durationMs":10,"de…
- [12-23 09:45:08]ℹ️ ✅ 跳过结果确认（com.huluxia.gametools · 开屏广告-全局 · 规则）：目标消失+页面切换 · 8304ms 内取得证据 · E1-5q406 {"eventId":"E1-5q406","appId":"com.huluxia.gametools","activityId":"com.huluxia.cooperationproducer.yfanads.SplashHotActivity","groupName":"开屏广告-全局","ruleName":…
- [12-23 09:45:09]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.huluxia.gametools）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 09:46:10]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.huluxia.gametools）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 09:47:12]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.huluxia.gametools）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 09:48:12]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.huluxia.gametools）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 09:49:12]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.huluxia.gametools）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 09:49:28]ℹ️ 🧱 规则未参与评估（com.baidu.netdisk）：已停用组[全屏广告-弹窗广告/局部广告-卡片广告/更新提示 等7组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告-弹窗广告","局部广告-卡片广告","更新提示","权限提示-通知权限","评价提示","局部广告-悬浮广告","分段广告-暂不开启自动备份"],"versionFilteredRules":0,"activityFilt…
- [12-23 09:49:33]ℹ️ ⚡ 执行动作（百度网盘 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/event/fresh/322ms {"kind":"action_performed","message":"⚡ 执行动作（百度网盘 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/event/fresh/322ms","actionType":"clickNode","result":true,"durationMs":32…
- [12-23 09:49:33]⚠️ 🔁 点击后广告疑似仍在（com.baidu.netdisk · 开屏广告-全局 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E2-5vydp ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-23 09:49:39]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.baidu.netdisk）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 09:49:49]ℹ️ 🧭 应用暂无规则（com.android.packageinstaller）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-23 09:49:50]ℹ️ 🧱 规则未参与评估（com.android.packageinstaller）：已停用组[功能类-自动安装应用/功能类-授权本次安装/功能类-继续安装高风险应用 等9组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动安装应用","功能类-授权本次安装","功能类-继续安装高风险应用","功能类-勾选[已了解应用风险检测结果]","功能类-InstallerX自动安装","功能类-确认[未查询到此应用的 ICP 核准信息]","功能类…
- [12-23 09:49:57]ℹ️ 🧱 规则未参与评估（com.huawei.appmarket）：已停用组[更新提示/功能类-应用更新页面-点击[查看更多]/全屏广告-热门应用推荐弹窗 等7组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["更新提示","功能类-应用更新页面-点击[查看更多]","全屏广告-热门应用推荐弹窗","局部广告-卡片广告","权限提示-通知权限","功能类-自动安装应用","功能类-关闭自动更新提示"],"versionFilteredRul…
- [12-23 09:49:57]ℹ️ ✅ 跳过结果确认（com.baidu.netdisk · 开屏广告-全局 · 规则）：目标消失+页面切换 · 23949ms 内取得证据 · E2-5vydp {"eventId":"E2-5vydp","appId":"com.baidu.netdisk","activityId":"com.baidu.netdisk.ui.MainActivity","groupName":"开屏广告-全局","ruleName":"","evidence":"目标消失+页面切换","s…
- [12-23 09:50:00]ℹ️ 🧭 应用暂无规则（com.huawei.coauthservice）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-23 09:50:00]ℹ️ 🧭 应用暂无规则（com.huawei.secime）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-23 09:50:05]ℹ️ ❓ 规则未命中（com.huawei.appmarket）：39 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×38 · node_unavailable×1 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.huawei.appgallery.systeminstalldistservice.riskcheck.ui.activity.InstallDistActivity","windowStartMs":1797990597210,"scans":39,"statuses":{"n…
- [12-23 09:50:22]ℹ️ ❓ 规则未命中（com.lxwalnut.music.mobile）：135 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×125 · node_unavailable×4 · query_child_unavailable×6 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.lxwalnut.music.mobile.MainActivity","windowStartMs":1797990613542,"scans":135,"statuses":{"not_matched":125,"node_unavailable":4,"query_child…
- [12-23 09:50:24]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.lxwalnut.music.mobile）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 09:50:55]ℹ️ ⚡ 执行动作（LX-X Music · 开屏广告-全局 · 规则）：clickCenter · 成功 · 检出:/root/fresh/867ms {"kind":"action_performed","message":"⚡ 执行动作（LX-X Music · 开屏广告-全局 · 规则）：clickCenter · 成功 · 检出:/root/fresh/867ms","actionType":"clickCenter","result":true,"durat…
- [12-23 09:50:55]⚠️ 🔁 点击后广告疑似仍在（com.lxwalnut.music.mobile · 开屏广告-全局 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E3-5xphg ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-23 09:50:58]ℹ️ 🧭 应用暂无规则（com.android.permissioncontroller）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-23 09:50:58]ℹ️ 🧱 规则未参与评估（com.android.permissioncontroller）：已停用组[权限提示-定位权限/权限提示-vivo-指定媒体内容] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["权限提示-定位权限","权限提示-vivo-指定媒体内容"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-23 09:51:03]ℹ️ ✅ 跳过结果确认（com.lxwalnut.music.mobile · 开屏广告-全局 · 规则）：目标消失(同页规则不再命中) · 8266ms 内取得证据 · E3-5xphg {"eventId":"E3-5xphg","appId":"com.lxwalnut.music.mobile","activityId":"com.lxwalnut.music.mobile.MainActivity","groupName":"开屏广告-全局","ruleName":"","evidence":"…
- [12-23 09:51:06]ℹ️ ⚡ 执行动作（LX-X Music · 开屏广告-全局 · 规则）：clickCenter · 成功 · 检出:/root/fresh/98ms {"kind":"action_performed","message":"⚡ 执行动作（LX-X Music · 开屏广告-全局 · 规则）：clickCenter · 成功 · 检出:/root/fresh/98ms","actionType":"clickCenter","result":true,"durati…
- [12-23 09:51:07]ℹ️ ⚡ 执行动作（LX-X Music · 开屏广告-全局 · 规则）：clickCenter · 成功 · 检出:/root/fresh/58ms {"kind":"action_performed","message":"⚡ 执行动作（LX-X Music · 开屏广告-全局 · 规则）：clickCenter · 成功 · 检出:/root/fresh/58ms","actionType":"clickCenter","result":true,"durati…
- [12-23 09:51:24]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.lxwalnut.music.mobile）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 09:51:54]ℹ️ ❔ 跳过结果未确认（com.lxwalnut.music.mobile · 开屏广告-全局 · 规则）：观察窗内无后续评估证据（页面可能已切换但无规则活动）· E5-5xzdt {"eventId":"E5-5xzdt","appId":"com.lxwalnut.music.mobile","activityId":"com.lxwalnut.music.mobile.MainActivity","groupName":"开屏广告-全局","ruleName":"","evidence":"…
- [12-23 09:51:55]ℹ️ ⚡ 执行动作（LX-X Music · 开屏广告-全局 · 规则）：clickCenter · 成功 · 检出:/root/settled/411ms {"kind":"action_performed","message":"⚡ 执行动作（LX-X Music · 开屏广告-全局 · 规则）：clickCenter · 成功 · 检出:/root/settled/411ms","actionType":"clickCenter","result":true,"dur…
- [12-23 09:51:55]⚠️ 🔁 点击后广告疑似仍在（com.lxwalnut.music.mobile · 开屏广告-全局 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E6-5yzyf ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-23 09:51:58]ℹ️ ⚡ 执行动作（LX-X Music · 开屏广告-全局 · 规则）：clickCenter · 成功 · 检出:/root/settled/95ms {"kind":"action_performed","message":"⚡ 执行动作（LX-X Music · 开屏广告-全局 · 规则）：clickCenter · 成功 · 检出:/root/settled/95ms","actionType":"clickCenter","result":true,"dura…
- [12-23 09:52:21]ℹ️ ❔ 跳过结果未确认（com.lxwalnut.music.mobile · 开屏广告-全局 · 规则）：观察窗内无后续评估证据（页面可能已切换但无规则活动）· E7-5z2ct {"eventId":"E7-5z2ct","appId":"com.lxwalnut.music.mobile","activityId":"com.lxwalnut.music.mobile.MainActivity","groupName":"开屏广告-全局","ruleName":"","evidence":"…
- [12-23 09:52:23]ℹ️ ⚡ 执行动作（LX-X Music · 开屏广告-全局 · 规则）：clickCenter · 成功 · 检出:/event/fresh/115ms {"kind":"action_performed","message":"⚡ 执行动作（LX-X Music · 开屏广告-全局 · 规则）：clickCenter · 成功 · 检出:/event/fresh/115ms","actionType":"clickCenter","result":true,"dura…
- [12-23 09:52:37]ℹ️ ✅ 跳过结果确认（com.lxwalnut.music.mobile · 开屏广告-全局 · 规则）：目标消失(同页规则不再命中) · 14482ms 内取得证据 · E8-5zlm1 {"eventId":"E8-5zlm1","appId":"com.lxwalnut.music.mobile","activityId":"com.lxwalnut.music.mobile.MainActivity","groupName":"开屏广告-全局","ruleName":"","evidence":"…
- [12-23 09:52:37]ℹ️ ⚡ 执行动作（百度网盘 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/foreground/fresh/426ms {"kind":"action_performed","message":"⚡ 执行动作（百度网盘 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/foreground/fresh/426ms","actionType":"clickNode","result":true,"durationM…
- [12-23 09:52:44]ℹ️ 🧱 规则未参与评估（com.ss.android.ugc.aweme）：已停用组[局部广告/更新提示-关闭更新弹窗/功能类-自动[查看原图] 等30组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["局部广告","更新提示-关闭更新弹窗","功能类-自动[查看原图]","权限提示-通知权限","功能类-自动勾选原图","其他-休息提醒","全屏广告-小组件弹窗","全屏广告","权限提示-录音权限","权限提示-通讯录权限","…
- [12-23 09:52:45]ℹ️ ❔ 跳过结果未确认（com.baidu.netdisk · 开屏广告-全局 · 规则）：观察窗内无后续评估证据（页面可能已切换但无规则活动）· E9-5zwsb {"eventId":"E9-5zwsb","appId":"com.baidu.netdisk","activityId":"com.baidu.netdisk.ui.MainActivity","groupName":"开屏广告-全局","ruleName":"","evidence":"none","succes…
- [12-23 09:52:54]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme）：70 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×70 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.main.MainActivity","windowStartMs":1797990764861,"scans":70,"statuses":{"not_matched":70},"groups":["订阅667·开屏广告"],"sampl…
- [12-23 09:52:56]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 09:53:04]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme）：1 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×1 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.main.MainActivity","windowStartMs":1797990774242,"scans":1,"statuses":{"not_matched":1},"groups":["订阅667·开屏广告"],"sampleR…
- [12-23 09:53:12]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme）：56 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×56 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.main.MainActivity","windowStartMs":1797990784701,"scans":56,"statuses":{"not_matched":56},"groups":["订阅667·开屏广告"],"sampl…
- [12-23 09:53:56]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 09:54:56]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 09:55:13]ℹ️ 🧱 规则未参与评估（com.tencent.mm）：已停用组[分段广告-朋友圈广告/功能类-微信设备快捷登录/功能类-自动授权登录 等45组] · 当前页面(LauncherUI)不适用规则 17 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-朋友圈广告","功能类-微信设备快捷登录","功能类-自动授权登录","功能类-微信读书网页版扫码登录自动授权","功能类-自动领取红包","功能类-自动[关闭]已抢完的红包","功能类-自动[选中]发送原图","功能类-…
- [12-23 09:55:19]ℹ️ 🧭 应用暂无规则（com.huawei.intelligent）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-23 09:55:57]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 09:56:58]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 09:58:08]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 09:59:19]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 10:00:19]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 10:01:21]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 10:02:22]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 10:06:09]ℹ️ 🧱 规则未参与评估（com.tencent.mm）：已停用组[分段广告-朋友圈广告/功能类-微信设备快捷登录/功能类-自动授权登录 等45组] · 当前页面(LauncherUI)不适用规则 17 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-朋友圈广告","功能类-微信设备快捷登录","功能类-自动授权登录","功能类-微信读书网页版扫码登录自动授权","功能类-自动领取红包","功能类-自动[关闭]已抢完的红包","功能类-自动[选中]发送原图","功能类-…
- [12-23 10:06:27]ℹ️ 🧭 应用暂无规则（com.huawei.secime）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-23 10:09:18]ℹ️ ❓ 规则未命中（com.tencent.mm）：56 轮评估未命中 · 组[本地·分段广告-朋友圈广告] · not_matched×24 · PrerequisitePending×32 · 样本[①点击[广告]] ——上传日志可帮我们补规则 {"activityId":"com.tencent.mm.plugin.profile.ui.ContactInfoUI","windowStartMs":1797991688995,"scans":56,"statuses":{"not_matched":24,"PrerequisitePending":32},"…
- [12-23 10:09:30]ℹ️ 🧭 应用暂无规则（com.huawei.intelligent）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-23 10:09:34]ℹ️ 🧱 规则未参与评估（com.huawei.android.totemweather）：已停用组[分段广告-卡片广告] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-卡片广告"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-23 10:09:35]ℹ️ ⚡ 执行动作（天气 · 开屏广告 · 规则）：clickCenter · 成功 · 检出:/event/fresh/209ms {"kind":"action_performed","message":"⚡ 执行动作（天气 · 开屏广告 · 规则）：clickCenter · 成功 · 检出:/event/fresh/209ms","actionType":"clickCenter","result":true,"durationMs":156…
- [12-23 10:09:35]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.huawei.android.totemweather）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 10:10:06]ℹ️ 🧭 应用暂无规则（com.huawei.aod）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-23 10:10:06]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-23 10:57:04]ℹ️ ❓ 规则未命中（com.huawei.appmarket）：23 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×22 · node_unavailable×1 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.huawei.appgallery.systeminstalldistservice.riskcheck.ui.activity.InstallDistActivity","windowStartMs":1797990605309,"scans":23,"statuses":{"n…
- [12-23 10:57:04]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme）：523 轮评估未命中（节流汇总：19 窗口同款 · 自 1797990792995） · 组[订阅667·开屏广告] · not_matched×516 · node_unavailable×7 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.main.MainActivity","windowStartMs":1797990792995,"scans":523,"statuses":{"not_matched":516,"node_unavailable":7},"groups…
- [12-23 10:57:04]ℹ️ ❓ 规则未命中（com.tencent.mm）：28 轮评估未命中 · 组[本地·分段广告-朋友圈广告] · not_matched×12 · PrerequisitePending×16 · 样本[①点击[广告]] ——上传日志可帮我们补规则 {"activityId":"com.tencent.mm.plugin.profile.ui.ContactInfoUI","windowStartMs":1797991758840,"scans":28,"statuses":{"not_matched":12,"PrerequisitePending":16},"…
- [12-23 10:57:04]ℹ️ ❔ 跳过结果未确认（com.huawei.android.totemweather · 开屏广告 · 规则）：观察窗内无后续评估证据（页面可能已切换但无规则活动）· Ea-6lq4g {"eventId":"Ea-6lq4g","appId":"com.huawei.android.totemweather","activityId":"com.huawei.android.totemweather.WeatherHome","groupName":"开屏广告","ruleName":"","evi…

## 4. 异常与失败
- [12-23 09:42:05] 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := false，与首页「暂停防护」按钮语义一致）
- [12-23 09:43:50] 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := true，与首页「暂停防护」按钮语义一致）
- [12-23 09:49:33] 🔁 点击后广告疑似仍在（com.baidu.netdisk · 开屏广告-全局 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E2-5vydp ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-23 09:50:55] 🔁 点击后广告疑似仍在（com.lxwalnut.music.mobile · 开屏广告-全局 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E3-5xphg ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-23 09:51:55] 🔁 点击后广告疑似仍在（com.lxwalnut.music.mobile · 开屏广告-全局 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E6-5yzyf ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- 上次崩溃堆栈: 无

## 5. 统计摘要
- 详细窗口(120 条内): 执行动作 10 · 动作失败 0 · 匹配未命中汇总 9 · 记录共 85 条
- 失败原因链: 规则未参与评估 12 · 点击后广告疑似仍在 3 · 引擎闸门拦截 20
- 跳过结果链: 已确认广告消失 4 · 结果未确认 4（eventId 关联动作行）
- 匹配性能窗口(最近样本): 事件→动作 115/426(n=10) · 事件→首扫 28/801(n=64) · 动作API耗时 156/320(n=10)（p50/p95, ms）
- 检出通道窗口: 命中 n=10〔root 6 · event 3 · foreground 1〕｜稳态命中 2（20%）｜地板补偿派发 966 次
- 应用触发榜: LX-X Music(com.lxwalnut.music.mobile) 6 次（动作执行口径，非确认跳过）
- 应用触发榜: 百度网盘(com.baidu.netdisk) 2 次（动作执行口径，非确认跳过）
- 应用触发榜: 天气(com.huawei.android.totemweather) 1 次（动作执行口径，非确认跳过）
- 应用触发榜: 葫芦侠(com.huluxia.gametools) 1 次（动作执行口径，非确认跳过）

## 6. 日志说明
- 采集范围: 详细引擎日志表(上限 1200 条,本次取最近 120 条) + 触发记录表(上限 500 条,本次取 30 条) + 崩溃存档(≤20 份,非删除式读取)
- 统计口径: 「进程本次启动」计数为本次进程生命周期累计;「窗口」指本次上传所取日志条数范围;能耗口径与 7.15.14 一致(系数估算,非实测)
- 失败诊断链: 规则未参与评估(停用/不兼容/版本门槛/页面不适用) · 规则未命中(含首个未命中样本) · 动作失败(细分节点不可见/拒绝点击/手势缺失) · 点击后广告疑似仍在(代理信号) · 引擎闸门拦截
- 跳过结果状态机(v8.1.1): 动作成功后 8s 观察窗内——同规则不再命中或页面切换 → splash_dismissed；无后续证据 → result_unknown；同规则再次命中 → action_no_effect 链。同一 eventId 贯穿动作行与结果行
- 性能口径: p50/p95 为最近 64 个样本的分布，事件→动作为「事件到达→动作完成」粗口径（含排队），扫描→命中为单轮扫描内首个命中耗时
- 口径说明(v8.1.8): 「执行动作/触发/累计触发」= 动作执行成功，不等于广告确认消失；只有「已确认广告消失」才是确认口径（动作行与结果行经 eventId 关联）
- 脱敏说明: 手机号/身份证/邮箱/IPv4 在提交前后双层脱敏;屏幕内容不会上传;订阅与规则数据仅含包名/类名/选择器文本
