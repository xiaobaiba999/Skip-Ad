<!-- skip-ad-record:{"schema":2,"type":"engine-log","device":"ae5eb8a4","model":"BiDeZhi CD_Watch_A","android":"9","sdk":28,"ver":"2.1.46","code":97800,"ch":"72小时自动","at":"2026-12-19T00:25:45Z"} -->

## 0. 批次历史（本设备上传事务日志，最近 1 次）
| 时间 | 版本 | 动作 | 确认消失 | 未命中 | 失败 |
|---|---|---|---|---|---|
| 2026-12-19 08:25 | v2.1.46 | 0 | 0 | 14 | 0 |

## 1. 基本环境
- 应用: 开屏卫士 v2.1.46 (97800) · 通道 gkd
- 设备: BiDeZhi CD_Watch_A (uws6152_1h10_go), Android 9 (SDK 28)
- 上传设备号: ae5eb8a4（安装内稳定随机标识，用于日志归并关联，非硬件标识）
- 引擎状态: 无障碍服务运行中
- 上传时前台应用: 
- 进程本次启动: 无障碍事件 1174 · 规则扫描 1200 · 拦截总数(累计) 0
- 上传通道: 72小时自动
- 能耗估算: 1122 µWh（事件 1174×0.22 + 扫描 1200×0.72，系数估算非实测）

## 2. 最新触发记录（最多 30 条）
（暂无触发记录：引擎尚未成功执行任何规则——结合第 3 节匹配未命中汇总可定位原因）

## 3. 详细执行记录（引擎日志最近 120 条，时间正序；表内保留最近 1200 条）
- [12-18 16:10:33]ℹ️ 🧩 内嵌订阅已启用：id667的GKD订阅🚀（id=667 · 1014 款应用）
- [12-18 16:10:33]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-18 16:10:33]ℹ️ 📦 厂商预装应用补充规则已合入本地订阅（批次 v6）：新增 9 款：com.hihonor.cloudmusic、com.hihonor.youku.video、com.hihonor.health、cn.longniu.pages、com.chuange.youjia、com.yxl.medicinemanager、com.zhaopin.social、com.douban.frodo、com
- [12-18 16:10:33]ℹ️ 🛡️ 豆瓣开屏误触治理（#2237）：上游订阅坐标点击组已默认停用，官方安全规则（文本/控件面，无坐标）已合入本地订阅——需要坐标兜底可在订阅页按应用重开
- [12-18 16:10:33]ℹ️ 🛡️ 微信朋友圈误触治理（#2302）：上游订阅朋友圈规则组已默认停用（头像启发式坐标 + 任意页返回键 = 误触源），官方精准版已合入本地订阅（默认关：文字/结构点击 + 隐藏广告标记坐标限 3 次 + 返回键只救广告落地页）——需要朋友圈广告跳过的请在订阅页开启官方组
- [12-18 16:10:34]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-18 16:10:36]ℹ️ 🔔 发现新版本 v2.1.46（顶部横幅已提示，下载见「版本」页）
- [12-18 16:10:41]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-18 16:10:41]ℹ️ 🧭 应用暂无规则（com.android.settings）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-18 16:10:41]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-18 16:11:09]ℹ️ ⚙️ 后台隐藏 → 开
- [12-18 16:11:11]ℹ️ ⚙️ 订阅自动同步 → 关
- [12-18 16:11:12]ℹ️ ⚙️ 订阅自动同步 → 开
- [12-18 16:11:16]ℹ️ ⚙️ 弹窗广告屏蔽 → 关
- [12-18 16:11:16]ℹ️ ⏸️ 扫描未执行（matching_disabled）——引擎闸门拦截，广告不会被处理
- [12-18 16:11:17]ℹ️ ⚙️ 弹窗广告屏蔽 → 开
- [12-18 16:12:34]ℹ️ 🧭 应用暂无规则（com.android.packageinstaller）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-18 16:12:34]ℹ️ 🧱 规则未参与评估（com.android.packageinstaller）：已停用组[功能类-自动安装应用/功能类-授权本次安装/功能类-继续安装高风险应用 等7组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动安装应用","功能类-授权本次安装","功能类-继续安装高风险应用","功能类-勾选[已了解应用风险检测结果]","功能类-InstallerX自动安装","功能类-确认[未查询到此应用的 ICP 核准信息]","功能类…
- [12-18 16:12:44]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-18 16:12:45]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-18 16:12:45]ℹ️ 📦 厂商预装应用补充规则已合入本地订阅（批次 v13）：新增 5 款：com.tencent.mm、com.eg.android.AlipayGphone、cn.com.yunma.school.app、com.xunmeng.pinduoduo、com.ximalaya.ting.android；跳过 9 款（已有同名规则组，不覆盖）——可在订阅页查看或删除
- [12-18 16:12:45]ℹ️ 🛡️ 豆瓣开屏误触治理（#2237）：上游订阅坐标点击组已默认停用，官方安全规则（文本/控件面，无坐标）已合入本地订阅——需要坐标兜底可在订阅页按应用重开
- [12-18 16:12:46]ℹ️ 📦 豆瓣开屏规则已升级至 v6（#2921 跳不过根治）：合入 667 结构化跳过钮 + 坐标级联自愈（首点不中按 0.125/0.135/0.17/0.20 链式补点，宽屏剔除 0.10 误触档）+ 点击时长加固（≥150ms 防短手势不注册），安全文本/控件面原样保留——可在订阅页查看或停用
- [12-18 16:12:46]ℹ️ 📦 豆瓣开屏规则已升级至 v7（#3018/#2986 误触根治）：盲坐标级联已全量剪除（点进广告根治——宁可不跳绝不点进广告），保留安全点击/结构化跳过钮/互动广告标记三层——可在订阅页查看或停用
- [12-18 16:12:46]ℹ️ 🛡️ 微信朋友圈误触治理（#2302）：上游订阅朋友圈规则组已默认停用（头像启发式坐标 + 任意页返回键 = 误触源），官方精准版已合入本地订阅（默认关：文字/结构点击 + 隐藏广告标记坐标限 3 次 + 返回键只救广告落地页）——需要朋友圈广告跳过的请在订阅页开启官方组
- [12-18 16:12:46]ℹ️ 🛡️ 拼多多 back 误触治理（#2804）：上游订阅弹窗广告规则组已默认停用（返回键动作挂在首页主框架上——点个人中心被弹回首页的误触源），官方安全版已合入本地订阅（只点结构关闭钮，绝不按返回键）——需要弹窗跳过的请在订阅页开启安全版组
- [12-18 16:12:46]ℹ️ 📦 微信朋友圈广告规则已默认开启（v13 批次，#3030/#2969/#2967 修复）：精准点击 + 隐藏广告标记坐标限 3 次 + 返回键只救广告落地页（误触红线原样）——不想跳朋友圈广告可在订阅规则页停用本组
- [12-18 16:12:46]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-18 16:12:46]ℹ️ ✅ 全局规则组审计：3 组启用、全局规则 4 条——开屏广告-全局链路健康（普通应用由全局组兜底命中）
- [12-18 16:13:26]ℹ️ 🧭 应用暂无规则（com.dw.downmenu）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-18 16:14:06]ℹ️ 🧱 规则未参与评估（com.luna.music）：已停用组[更新提示/全屏广告-VIP弹窗/功能类-全自动看广告领VIP 等10组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["更新提示","全屏广告-VIP弹窗","功能类-全自动看广告领VIP","功能类-看广告自动[静音]","评价提示-评分弹窗","局部广告-悬浮窗广告","其他-关闭[更多直播]推荐","功能类-全自动看广告领VIP_单日","局部…
- [12-18 16:14:17]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.luna.music）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-18 16:15:18]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.luna.music）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-18 16:15:35]ℹ️ 🧭 应用暂无规则（com.dw.smartisland）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-18 16:15:38]ℹ️ 🧭 应用暂无规则（com.dw.recents）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-18 16:16:08]ℹ️ 🧱 规则未参与评估（com.kuaishou.nebula）：已停用组[全屏广告-朋友推荐弹窗/全屏广告/全屏广告-个人主页弹窗 等10组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告-朋友推荐弹窗","全屏广告","全屏广告-个人主页弹窗","分段广告-悬浮广告","评价提示","功能类-刷到推广视频时[上滑]","局部广告-用户资料页广告","功能类-刷到直播时[上滑]","权限提示-通讯录权限","…
- [12-18 16:16:17]ℹ️ ❓ 规则未命中（com.kuaishou.nebula）：48 轮评估未命中 · 组[订阅667·开屏广告 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×2 · node_unavailable×46 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1797581768761,"scans":48,"statuses":{"not_matched":2,"node_unavailable":46},"groups":["订阅667·开屏广…
- [12-18 16:16:34]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.kuaishou.nebula）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-18 16:16:47]ℹ️ 🧭 应用暂无规则（com.watch.iotime）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-18 16:17:06]ℹ️ 🧱 规则未参与评估（android）：已停用组[功能类-app无响应-关闭/功能类-VIVO-继续使用VPN] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-app无响应-关闭","功能类-VIVO-继续使用VPN"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-18 16:17:21]ℹ️ ❓ 规则未命中（com.sohu.inputmethod.sogou）：31 轮评估未命中 · 组[订阅667·开屏广告 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×31 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.sogou.userguide.SettingGuideActivity","windowStartMs":1797581824471,"scans":31,"statuses":{"not_matched":31},"groups":["订阅667·开屏广告","订阅667·更新…
- [12-18 16:17:29]ℹ️ ❓ 规则未命中（com.sohu.inputmethod.sogou）：70 轮评估未命中 · 组[订阅667·开屏广告 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×16 · node_unavailable×54 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.sohu.inputmethod.sogou.SogouIMEHomeActivity","windowStartMs":1797581841144,"scans":70,"statuses":{"not_matched":16,"node_unavailable":54},"gr…
- [12-18 16:17:35]ℹ️ ❓ 规则未命中（com.kuaishou.nebula）：11 轮评估未命中 · 组[订阅667·更新提示-全局 / 订阅667·青少年模式-全局 / 订阅667·开屏广告] · node_unavailable×8 · MatchTimeout×3 ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1797581777076,"scans":11,"statuses":{"node_unavailable":8,"MatchTimeout":3},"groups":["订阅667·更新提…
- [12-18 16:17:43]ℹ️ ❓ 规则未命中（com.kuaishou.nebula）：3 轮评估未命中 · 组[订阅667·开屏广告 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · node_unavailable×3 ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1797581855092,"scans":3,"statuses":{"node_unavailable":3},"groups":["订阅667·开屏广告","订阅667·更新提示-全局"…
- [12-18 16:17:45]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.kuaishou.nebula）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-18 16:17:51]ℹ️ ❓ 规则未命中（com.kuaishou.nebula）：32 轮评估未命中 · 组[订阅667·开屏广告 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · node_unavailable×26 · MatchTimeout×3 · not_matched×3 ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1797581863666,"scans":32,"statuses":{"node_unavailable":26,"MatchTimeout":3,"not_matched":3},"gr…
- [12-18 16:18:08]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-18 17:33:56]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-19 07:55:45]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-19 07:55:48]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-19 07:55:51]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-19 07:55:51]ℹ️ ✅ 全局规则组审计：3 组启用、全局规则 5 条——开屏广告-全局链路健康（普通应用由全局组兜底命中）
- [12-19 07:56:09]ℹ️ 🧱 规则未参与评估（com.kuaishou.nebula）：已停用组[全屏广告-朋友推荐弹窗/全屏广告/全屏广告-个人主页弹窗 等10组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告-朋友推荐弹窗","全屏广告","全屏广告-个人主页弹窗","分段广告-悬浮广告","评价提示","功能类-刷到推广视频时[上滑]","局部广告-用户资料页广告","功能类-刷到直播时[上滑]","权限提示-通讯录权限","…
- [12-19 07:56:18]ℹ️ ❓ 规则未命中（com.kuaishou.nebula）：57 轮评估未命中 · 组[订阅667·开屏广告 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×6 · node_unavailable×51 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1797638169902,"scans":57,"statuses":{"not_matched":6,"node_unavailable":51},"groups":["订阅667·开屏广…
- [12-19 07:56:21]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.kuaishou.nebula）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-19 07:56:51]ℹ️ ❓ 规则未命中（com.kuaishou.nebula）：11 轮评估未命中 · 组[订阅667·更新提示-全局 / 订阅667·青少年模式-全局 / 订阅667·开屏广告] · node_unavailable×8 · MatchTimeout×3 ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1797638178274,"scans":11,"statuses":{"node_unavailable":8,"MatchTimeout":3},"groups":["订阅667·更新提…
- [12-19 07:56:59]ℹ️ ❓ 规则未命中（com.kuaishou.nebula）：54 轮评估未命中 · 组[订阅667·开屏广告 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×46 · node_unavailable×8 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1797638211053,"scans":54,"statuses":{"not_matched":46,"node_unavailable":8},"groups":["订阅667·开屏广…
- [12-19 07:57:23]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.kuaishou.nebula）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-19 07:57:50]ℹ️ ❓ 规则未命中（com.kuaishou.nebula）：15 轮评估未命中 · 组[订阅667·青少年模式-全局 / 订阅667·开屏广告 / 订阅667·更新提示-全局] · not_matched×9 · node_unavailable×2 · MatchTimeout×4 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1797638219431,"scans":15,"statuses":{"not_matched":9,"node_unavailable":2,"MatchTimeout":4},"gro…
- [12-19 07:57:59]ℹ️ ❓ 规则未命中（com.kuaishou.nebula）：51 轮评估未命中 · 组[订阅667·开屏广告 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×46 · node_unavailable×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1797638270628,"scans":51,"statuses":{"not_matched":46,"node_unavailable":5},"groups":["订阅667·开屏广…
- [12-19 07:58:23]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.kuaishou.nebula）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-19 07:59:25]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.kuaishou.nebula）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-19 08:00:47]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.kuaishou.nebula）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-19 08:01:57]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.kuaishou.nebula）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-19 08:02:58]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.kuaishou.nebula）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-19 08:04:09]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.kuaishou.nebula）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-19 08:05:10]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.kuaishou.nebula）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-19 08:06:11]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.kuaishou.nebula）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-19 08:07:12]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.kuaishou.nebula）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-19 08:08:08]ℹ️ ❓ 规则未命中（com.kuaishou.nebula）：988 轮评估未命中（节流汇总：24 窗口同款 · 自 1797638279455） · 组[订阅667·更新提示-全局 / 订阅667·青少年模式-全局 / 订阅667·开屏广告] · not_matched×832 · node_unavailable×116 · MatchTimeout×40 · 样本[规则0] ——上传日志可帮我们 {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1797638279455,"scans":988,"statuses":{"not_matched":832,"node_unavailable":116,"MatchTimeout":40…
- [12-19 08:08:13]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.kuaishou.nebula）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-19 08:09:14]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.kuaishou.nebula）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-19 08:10:16]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.kuaishou.nebula）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-19 08:11:17]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.kuaishou.nebula）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-19 08:12:18]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.kuaishou.nebula）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-19 08:13:19]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.kuaishou.nebula）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-19 08:14:19]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.kuaishou.nebula）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-19 08:15:20]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.kuaishou.nebula）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-19 08:16:20]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.kuaishou.nebula）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-19 08:17:23]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.kuaishou.nebula）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-19 08:18:24]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.kuaishou.nebula）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-19 08:19:00]ℹ️ ❓ 规则未命中（com.kuaishou.nebula）：1070 轮评估未命中（节流汇总：23 窗口同款 · 自 1797638888106） · 组[订阅667·青少年模式-全局 / 订阅667·更新提示-全局 / 订阅667·开屏广告] · not_matched×916 · node_unavailable×113 · MatchTimeout×41 · 样本[规则0] ——上传日志可帮我 {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1797638888106,"scans":1070,"statuses":{"not_matched":916,"node_unavailable":113,"MatchTimeout":4…
- [12-19 08:19:25]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.kuaishou.nebula）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-19 08:20:26]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.kuaishou.nebula）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-19 08:21:27]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.kuaishou.nebula）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-19 08:22:28]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.kuaishou.nebula）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-19 08:23:29]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.kuaishou.nebula）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-19 08:24:30]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.kuaishou.nebula）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-19 08:25:31]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.kuaishou.nebula）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-19 08:25:45]ℹ️ ❓ 规则未命中（com.kuaishou.nebula）：534 轮评估未命中（节流汇总：12 窗口同款 · 自 1797639540088） · 组[订阅667·开屏广告 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×457 · node_unavailable×59 · MatchTimeout×18 · 样本[规则0] ——上传日志可帮我们补 {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1797639540088,"scans":534,"statuses":{"not_matched":457,"node_unavailable":59,"MatchTimeout":18}…

## 4. 异常与失败
（窗口内无警告/错误级记录）
- 上次崩溃堆栈: 无

## 5. 统计摘要
- 详细窗口(120 条内): 执行动作 0 · 动作失败 0 · 匹配未命中汇总 14 · 记录共 90 条
- 失败原因链: 规则未参与评估 9 · 点击后广告疑似仍在 0 · 引擎闸门拦截 36
- 检出通道窗口: 地板补偿派发 573 次
- 应用触发榜: 暂无触发

## 6. 日志说明
- 采集范围: 详细引擎日志表(上限 1200 条,本次取最近 120 条) + 触发记录表(上限 500 条,本次取 30 条) + 崩溃存档(≤20 份,非删除式读取)
- 统计口径: 「进程本次启动」计数为本次进程生命周期累计;「窗口」指本次上传所取日志条数范围;能耗口径与 7.15.14 一致(系数估算,非实测)
- 失败诊断链: 规则未参与评估(停用/不兼容/版本门槛/页面不适用) · 规则未命中(含首个未命中样本) · 动作失败(细分节点不可见/拒绝点击/手势缺失) · 点击后广告疑似仍在(代理信号) · 引擎闸门拦截
- 跳过结果状态机(v8.1.1): 动作成功后 8s 观察窗内——同规则不再命中或页面切换 → splash_dismissed；无后续证据 → result_unknown；同规则再次命中 → action_no_effect 链。同一 eventId 贯穿动作行与结果行
- 性能口径: p50/p95 为最近 64 个样本的分布，事件→动作为「事件到达→动作完成」粗口径（含排队），扫描→命中为单轮扫描内首个命中耗时
- 口径说明(v8.1.8): 「执行动作/触发/累计触发」= 动作执行成功，不等于广告确认消失；只有「已确认广告消失」才是确认口径（动作行与结果行经 eventId 关联）
- 脱敏说明: 手机号/身份证/邮箱/IPv4 在提交前后双层脱敏;屏幕内容不会上传;订阅与规则数据仅含包名/类名/选择器文本
