<!-- skip-ad-record:{"schema":2,"type":"engine-log","device":"dc7ebeca","model":"OnePlus PLK110","android":"17","sdk":37,"ver":"2.1.39","code":97100,"ch":"72小时自动","at":"2026-12-18T13:07:26Z"} -->

## 0. 批次历史（本设备上传事务日志，最近 1 次）
| 时间 | 版本 | 动作 | 确认消失 | 未命中 | 失败 |
|---|---|---|---|---|---|
| 2026-12-18 21:07 | v2.1.39 | 2 | 0 | 14 | 0 |

## 1. 基本环境
- 应用: 开屏卫士 v2.1.39 (97100) · 通道 gkd
- 设备: OnePlus PLK110 (OP60FFL1), Android 17 (SDK 37)
- 上传设备号: dc7ebeca（安装内稳定随机标识，用于日志归并关联，非硬件标识）
- 引擎状态: 无障碍服务运行中
- 上传时前台应用: 
- 进程本次启动: 无障碍事件 2048 · 规则扫描 747 · 拦截总数(累计) 2
- 上传通道: 72小时自动
- 能耗估算: 987 µWh（事件 2048×0.22 + 扫描 747×0.72，系数估算非实测）

## 2. 最新触发记录（最多 30 条）
- [12-18 20:38:07] ⚡ 执行动作（中国电信 · 开屏广告 · 规则）：clickNode · 成功 {"kind":"action_performed","message":"⚡ 执行动作（中国电信 · 开屏广告 · 规则）：clickNode · 成功","actionType":"clickNode","result":true,"durationMs":13,"subsId":667,"subsVersion"… · ❔结果未确认
- [12-18 20:34:58] ⚡ 执行动作（AppShare · 开屏广告 · 规则）：clickNode · 成功 {"kind":"action_performed","message":"⚡ 执行动作（AppShare · 开屏广告 · 规则）：clickNode · 成功","actionType":"clickNode","result":true,"durationMs":2,"subsId":667,"subsVersi… · 🔁点击后广告疑似仍在

## 3. 详细执行记录（引擎日志最近 120 条，时间正序；表内保留最近 1200 条）
- [12-18 20:30:26]⚠️ 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := false，与首页「暂停防护」按钮语义一致）
- [12-18 20:30:26]ℹ️ 🧩 内嵌订阅已启用：id667的GKD订阅🚀（id=667 · 1014 款应用）
- [12-18 20:30:26]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-18 20:30:26]ℹ️ ⏸ 防护已暂停（暂停期间不匹配不点击）
- [12-18 20:30:26]ℹ️ 📦 厂商预装应用补充规则已合入本地订阅（批次 v7）：新增 10 款：com.hihonor.cloudmusic、com.hihonor.youku.video、com.hihonor.health、cn.longniu.pages、com.chuange.youjia、com.yxl.medicinemanager、com.zhaopin.social、com.douban.frodo、co
- [12-18 20:30:26]ℹ️ 🛡️ 豆瓣开屏误触治理（#2237）：上游订阅坐标点击组已默认停用，官方安全规则（文本/控件面，无坐标）已合入本地订阅——需要坐标兜底可在订阅页按应用重开
- [12-18 20:30:26]ℹ️ 🛡️ 微信朋友圈误触治理（#2302）：上游订阅朋友圈规则组已默认停用（头像启发式坐标 + 任意页返回键 = 误触源），官方精准版已合入本地订阅（默认关：文字/结构点击 + 隐藏广告标记坐标限 3 次 + 返回键只救广告落地页）——需要朋友圈广告跳过的请在订阅页开启官方组
- [12-18 20:30:29]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-18 20:30:32]ℹ️ 🔔 发现新版本 v2.1.46（顶部横幅已提示，下载见「版本」页）
- [12-18 20:31:07]ℹ️ ⚙️ 后台隐藏 → 开
- [12-18 20:31:09]ℹ️ ⚙️ 后台隐藏 → 关
- [12-18 20:31:09]ℹ️ ⚙️ 后台隐藏 → 开
- [12-18 20:31:11]ℹ️ ⚙️ 后台隐藏 → 关
- [12-18 20:31:11]ℹ️ ⚙️ 后台隐藏 → 开
- [12-18 20:32:26]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-18 20:32:27]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-18 20:33:14]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-18 20:33:14]ℹ️ ✅ 全局规则组审计：3 组启用、全局规则 4 条——开屏广告-全局链路健康（普通应用由全局组兜底命中）
- [12-18 20:33:14]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-18 20:33:14]ℹ️ ⏸️ 扫描未执行（matching_disabled）——引擎闸门拦截，广告不会被处理
- [12-18 20:33:19]⚠️ 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := true，与首页「暂停防护」按钮语义一致）
- [12-18 20:33:35]ℹ️ 🧭 应用暂无规则（com.oplus.securitypermission）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-18 20:33:37]ℹ️ 🧭 应用暂无规则（com.oplus.battery）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-18 20:34:00]ℹ️ 🧭 应用暂无规则（com.tencent.wetype）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-18 20:34:15]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-18 20:34:15]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-18 20:34:16]ℹ️ ✅ 全局规则组审计：3 组启用、全局规则 5 条——开屏广告-全局链路健康（普通应用由全局组兜底命中）
- [12-18 20:34:18]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-18 20:34:20]ℹ️ 🧭 应用暂无规则（com.oplus.trafficmonitor）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-18 20:34:22]ℹ️ 🧭 应用暂无规则（com.oplus.battery）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-18 20:34:52]ℹ️ 🧭 应用暂无规则（com.tencent.wetype）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-18 20:34:54]ℹ️ 🧱 规则未参与评估（info.muge.appshare）：已停用组[局部广告-卡片广告/功能类-自动签到/分段广告 等8组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["局部广告-卡片广告","功能类-自动签到","分段广告","全屏广告-弹窗广告","通知提示-公告弹窗","功能类-自动点击[使用浏览器打开]","更新提示","功能类-自动进入应用更新界面"],"versionFilteredRu…
- [12-18 20:34:58]ℹ️ ⚡ 执行动作（AppShare · 开屏广告 · 规则）：clickNode · 成功 {"kind":"action_performed","message":"⚡ 执行动作（AppShare · 开屏广告 · 规则）：clickNode · 成功","actionType":"clickNode","result":true,"durationMs":2,"subsId":667,"subsVersi…
- [12-18 20:34:58]⚠️ 🔁 点击后广告疑似仍在（info.muge.appshare · 开屏广告 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E1-1hd41 ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-18 20:35:27]ℹ️ ❔ 跳过结果未确认（info.muge.appshare · 开屏广告 · 规则）：观察窗内无后续评估证据（页面可能已切换但无规则活动）· E1-1hd41 {"eventId":"E1-1hd41","appId":"info.muge.appshare","activityId":"info.muge.appshare.MainActivity","groupName":"开屏广告","ruleName":"","evidence":"none","successAt"…
- [12-18 20:35:35]ℹ️ 🧱 规则未参与评估（com.taobao.taobao）：已停用组[全屏广告-弹窗广告/局部广告-横幅广告/局部广告-悬浮广告 等17组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告-弹窗广告","局部广告-横幅广告","局部广告-悬浮广告","权限提示-通知权限","功能类-各级页面添加到首页弹窗","更新提示","功能类-关闭小额免密支付","功能类-将小组件添加到手机桌面","权限提示-悬浮窗权限…
- [12-18 20:35:39]ℹ️ 🧱 规则未参与评估（com.sankuai.meituan）：已停用组[更新提示/全屏广告-弹窗广告/评价提示-订单调查弹窗 等11组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["更新提示","全屏广告-弹窗广告","评价提示-订单调查弹窗","局部广告-悬浮广告","权限提示-定位权限","权限提示-通知权限","全屏广告-新人返场特惠","全屏广告-视频页弹窗广告","功能类-付款后自动点击完成","局部…
- [12-18 20:35:43]ℹ️ 🧱 规则未参与评估（com.baidu.tieba）：已停用组[权限提示-通知权限/分段广告-信息流广告/局部广告-首页、推荐列表顶部卡片广告 等12组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["权限提示-通知权限","分段广告-信息流广告","局部广告-首页、推荐列表顶部卡片广告","局部广告-游戏类推广","更新提示","全屏广告-弹窗广告","局部广告-悬浮小广告","局部广告-[帖子内/吧内]底部悬浮窗","功能类-…
- [12-18 20:35:48]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-18 20:36:40]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-18 20:36:44]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-18 20:37:11]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-18 20:37:11]ℹ️ ✅ 全局规则组审计：3 组启用、全局规则 5 条——开屏广告-全局链路健康（普通应用由全局组兜底命中）
- [12-18 20:37:11]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-18 20:38:07]ℹ️ 🧱 规则未参与评估（com.ct.client）：已停用组[功能类-软件更新/安装后的用户引导/更新提示/全屏广告-浮窗广告 等8组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-软件更新/安装后的用户引导","更新提示","全屏广告-浮窗广告","全屏广告-弹窗广告","权限提示-通知权限","功能类-右下角客服悬浮窗","局部广告-悬浮广告","功能类-英文版未登录时自动一键登录"],"versi…
- [12-18 20:38:07]ℹ️ ⚡ 执行动作（中国电信 · 开屏广告 · 规则）：clickNode · 成功 {"kind":"action_performed","message":"⚡ 执行动作（中国电信 · 开屏广告 · 规则）：clickNode · 成功","actionType":"clickNode","result":true,"durationMs":13,"subsId":667,"subsVersion"…
- [12-18 20:38:07]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ct.client）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-18 20:38:12]ℹ️ 🧱 规则未参与评估（com.alibaba.wireless）：已停用组[更新提示/全屏广告-首页弹窗广告] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["更新提示","全屏广告-首页弹窗广告"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-18 20:38:16]ℹ️ 🧱 规则未参与评估（com.cainiao.wireless）：已停用组[全屏广告-弹窗广告/局部广告-卡片广告/更新提示 等9组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告-弹窗广告","局部广告-卡片广告","更新提示","权限提示-通知权限","评价提示","功能类-询问[是否要查询包裹]弹窗","功能类-包裹页面-自动展开更多物流信息","其他-好友代取功能提示","局部广告-超时享服务…
- [12-18 20:38:16]ℹ️ ❔ 跳过结果未确认（com.ct.client · 开屏广告 · 规则）：观察窗内无后续评估证据（页面可能已切换但无规则活动）· E1-1lfll {"eventId":"E1-1lfll","appId":"com.ct.client","activityId":"com.ct.client.activity.SplashActivity","groupName":"开屏广告","ruleName":"","evidence":"none","successAt…
- [12-18 20:38:26]ℹ️ 🧱 规则未参与评估（com.tencent.mm）：已停用组[分段广告-朋友圈广告/分段广告-朋友圈广告/功能类-微信设备快捷登录 等46组] · 当前页面(LauncherUI)不适用规则 7 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-朋友圈广告","分段广告-朋友圈广告","功能类-微信设备快捷登录","功能类-自动授权登录","功能类-微信读书网页版扫码登录自动授权","功能类-自动领取红包","功能类-自动[关闭]已抢完的红包","功能类-自动[选…
- [12-18 20:38:43]ℹ️ 🧱 规则未参与评估（com.ss.android.ugc.aweme）：已停用组[局部广告/更新提示-关闭更新弹窗/功能类-自动[查看原图] 等30组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["局部广告","更新提示-关闭更新弹窗","功能类-自动[查看原图]","权限提示-通知权限","功能类-自动勾选原图","其他-休息提醒","全屏广告-小组件弹窗","全屏广告","权限提示-录音权限","权限提示-通讯录权限","…
- [12-18 20:39:13]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme）：54 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×54 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.main.MainActivity","windowStartMs":1797597523259,"scans":54,"statuses":{"not_matched":54},"groups":["订阅667·开屏广告"],"sampl…
- [12-18 20:39:22]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme）：47 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×46 · node_unavailable×1 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.main.MainActivity","windowStartMs":1797597553581,"scans":47,"statuses":{"not_matched":46,"node_unavailable":1},"groups":…
- [12-18 20:39:23]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-18 20:39:58]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme）：2 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×2 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.main.MainActivity","windowStartMs":1797597562798,"scans":2,"statuses":{"not_matched":2},"groups":["订阅667·开屏广告"],"sampleR…
- [12-18 20:40:37]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-18 20:41:25]ℹ️ 🧭 应用暂无规则（com.tencent.wetype）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-18 20:43:28]ℹ️ 🧱 规则未参与评估（com.coloros.gallery3d）：已停用组[更新提示/功能类-开启相册同步弹窗] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["更新提示","功能类-开启相册同步弹窗"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-18 20:46:51]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-18 20:47:08]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-18 20:47:10]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-18 20:48:27]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-18 20:48:58]ℹ️ 🧱 规则未参与评估（com.ss.android.ugc.aweme）：已停用组[局部广告/更新提示-关闭更新弹窗/功能类-自动[查看原图] 等30组] · 当前页面(SearchResultActivity)不适用规则 1 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["局部广告","更新提示-关闭更新弹窗","功能类-自动[查看原图]","权限提示-通知权限","功能类-自动勾选原图","其他-休息提醒","全屏广告-小组件弹窗","全屏广告","权限提示-录音权限","权限提示-通讯录权限","…
- [12-18 20:49:46]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-18 20:50:47]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-18 20:51:19]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme）：396 轮评估未命中（节流汇总：12 窗口同款 · 自 1797597598403） · 组[订阅667·开屏广告] · not_matched×391 · node_unavailable×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.main.MainActivity","windowStartMs":1797597598403,"scans":396,"statuses":{"not_matched":391,"node_unavailable":5},"groups…
- [12-18 20:52:29]ℹ️ 🧭 应用暂无规则（com.tencent.wetype）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-18 20:52:41]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-18 20:53:29]ℹ️ 🧭 应用暂无规则（com.tencent.tmgp.sgame）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-18 20:53:30]ℹ️ 🧭 应用暂无规则（com.oplus.games）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-18 20:54:02]ℹ️ 🧭 应用暂无规则（com.oplus.multiapp）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-18 20:54:03]ℹ️ 🧱 规则未参与评估（com.tencent.mm）：已停用组[分段广告-朋友圈广告/分段广告-朋友圈广告/功能类-微信设备快捷登录 等46组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-朋友圈广告","分段广告-朋友圈广告","功能类-微信设备快捷登录","功能类-自动授权登录","功能类-微信读书网页版扫码登录自动授权","功能类-自动领取红包","功能类-自动[关闭]已抢完的红包","功能类-自动[选…
- [12-18 20:55:18]ℹ️ 🧱 规则未参与评估（com.tencent.mobileqq）：已停用组[局部广告/分段广告/功能类-设备登录授权 等21组] · 当前页面(AgentActivity)不适用规则 1 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["局部广告","分段广告","功能类-设备登录授权","功能类-自动[勾选]同意协议","功能类-自动[勾选]原图","功能类-自动点击查看原图","更新提示","更新提示-消息页面-顶部","局部广告-聊天页面广告","局部广告-可…
- [12-18 20:56:01]ℹ️ 🧱 规则未参与评估（com.sankuai.meituan）：已停用组[更新提示/全屏广告-弹窗广告/评价提示-订单调查弹窗 等11组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["更新提示","全屏广告-弹窗广告","评价提示-订单调查弹窗","局部广告-悬浮广告","权限提示-定位权限","权限提示-通知权限","全屏广告-新人返场特惠","全屏广告-视频页弹窗广告","功能类-付款后自动点击完成","局部…
- [12-18 20:56:03]ℹ️ 🧱 规则未参与评估（com.taobao.idlefish）：已停用组[权限提示-通知权限/权限提示-手机信息权限/更新提示 等11组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["权限提示-通知权限","权限提示-手机信息权限","更新提示","全屏广告","分段广告-信息流广告","功能类-自动点击[查看原图]","功能类-关闭小额免密支付","功能类-Web登录自动授权","局部广告","局部广告-悬浮广…
- [12-18 20:56:12]ℹ️ ❓ 规则未命中（com.taobao.idlefish）：74 轮评估未命中 · 组[订阅667·开屏广告-全局] · query_child_unavailable×1 · node_unavailable×11 · not_matched×62 ——上传日志可帮我们补规则 {"activityId":"com.taobao.fleamarket.home.activity.InitActivity","windowStartMs":1797598563859,"scans":74,"statuses":{"query_child_unavailable":1,"node_unavaila…
- [12-18 20:56:14]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.taobao.idlefish）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-18 20:58:43]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-18 21:02:39]ℹ️ 🧱 规则未参与评估（com.ss.android.ugc.aweme）：已停用组[局部广告/更新提示-关闭更新弹窗/功能类-自动[查看原图] 等30组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["局部广告","更新提示-关闭更新弹窗","功能类-自动[查看原图]","权限提示-通知权限","功能类-自动勾选原图","其他-休息提醒","全屏广告-小组件弹窗","全屏广告","权限提示-录音权限","权限提示-通讯录权限","…
- [12-18 21:02:40]ℹ️ 🧭 应用暂无规则（com.tencent.wetype）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-18 21:03:14]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme）：22 轮评估未命中（节流汇总：3 窗口同款 · 自 1797598279025） · 组[订阅667·开屏广告] · not_matched×22 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.main.MainActivity","windowStartMs":1797598279025,"scans":22,"statuses":{"not_matched":22},"groups":["订阅667·开屏广告"],"sampl…
- [12-18 21:03:29]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-18 21:03:31]ℹ️ 🧭 应用暂无规则（com.tencent.tmgp.sgame）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-18 21:07:22]ℹ️ 🧭 应用暂无规则（com.oplus.games）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-18 21:07:26]ℹ️ ❓ 规则未命中（com.alibaba.wireless）：38 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·青少年模式-全局] · not_matched×38 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.alibaba.wireless.launch.home.V5HomeActivity","windowStartMs":1797597492600,"scans":38,"statuses":{"not_matched":38},"groups":["订阅667·开屏广告-全局"…
- [12-18 21:07:26]ℹ️ ❓ 规则未命中（com.cainiao.wireless）：104 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·青少年模式-全局] · not_matched×92 · node_unavailable×12 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.cainiao.wireless.homepage.view.activity.HomePageActivity","windowStartMs":1797597496770,"scans":104,"statuses":{"not_matched":92,"node_unavai…
- [12-18 21:07:26]ℹ️ ❓ 规则未命中（com.oplus.screenshot）：56 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×56 · 样本[规则0] ——上传日志可帮我们补规则 {"windowStartMs":1797597518224,"scans":56,"statuses":{"not_matched":56},"groups":["订阅667·开屏广告-全局","订阅667·更新提示-全局","订阅667·青少年模式-全局"],"sampleRule":"规则0","sampleSe…
- [12-18 21:07:26]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme）：78 轮评估未命中（节流汇总：4 窗口同款 · 自 1797598994477） · 组[订阅667·开屏广告] · not_matched×78 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.bytedance.ies.ugc.aweme.photos.detail.flow.page.FlowPageActivity","windowStartMs":1797598994477,"scans":78,"statuses":{"not_matched":78},"gro…
- [12-18 21:07:26]ℹ️ ❓ 规则未命中（com.tencent.mm）：1 轮评估未命中 · 组[订阅667·开屏广告-微信小程序] · not_matched×1 · 样本[规则0] ——上传日志可帮我们补规则 {"windowStartMs":1797598443358,"scans":1,"statuses":{"not_matched":1},"groups":["订阅667·开屏广告-微信小程序"],"sampleRule":"规则0","sampleSelector":"[text=\"广告\" || text=\"…
- [12-18 21:07:26]ℹ️ ❓ 规则未命中（com.tencent.mobileqq）：54 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×53 · node_unavailable×1 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.tencent.open.agent.AgentActivity","windowStartMs":1797598518259,"scans":54,"statuses":{"not_matched":53,"node_unavailable":1},"groups":["订阅66…
- [12-18 21:07:26]ℹ️ ❓ 规则未命中（com.sankuai.meituan）：10 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×10 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.meituan.android.pt.homepage.activity.MainActivity","windowStartMs":1797598561791,"scans":10,"statuses":{"not_matched":10},"groups":["订阅667·开屏…
- [12-18 21:07:26]ℹ️ ❓ 规则未命中（com.taobao.idlefish）：15 轮评估未命中 · 组[订阅667·开屏广告-全局] · not_matched×12 · MatchTimeout×3 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.taobao.idlefish.search_implement.SearchResultActivity","windowStartMs":1797598572542,"scans":15,"statuses":{"not_matched":12,"MatchTimeout":3…

## 4. 异常与失败
- [12-18 20:30:26] 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := false，与首页「暂停防护」按钮语义一致）
- [12-18 20:33:19] 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := true，与首页「暂停防护」按钮语义一致）
- [12-18 20:34:58] 🔁 点击后广告疑似仍在（info.muge.appshare · 开屏广告 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E1-1hd41 ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- 上次崩溃堆栈: 无

## 5. 统计摘要
- 详细窗口(120 条内): 执行动作 2 · 动作失败 0 · 匹配未命中汇总 14 · 记录共 93 条
- 失败原因链: 规则未参与评估 25 · 点击后广告疑似仍在 1 · 引擎闸门拦截 12
- 跳过结果链: 已确认广告消失 0 · 结果未确认 2（eventId 关联动作行）
- 匹配性能窗口(最近样本): 事件→动作 33/33(n=1) · 动作API耗时 13/13(n=1)（p50/p95, ms）
- 应用触发榜: 中国电信(com.ct.client) 1 次（动作执行口径，非确认跳过）
- 应用触发榜: AppShare(info.muge.appshare) 1 次（动作执行口径，非确认跳过）

## 6. 日志说明
- 采集范围: 详细引擎日志表(上限 1200 条,本次取最近 120 条) + 触发记录表(上限 500 条,本次取 30 条) + 崩溃存档(≤20 份,非删除式读取)
- 统计口径: 「进程本次启动」计数为本次进程生命周期累计;「窗口」指本次上传所取日志条数范围;能耗口径与 7.15.14 一致(系数估算,非实测)
- 失败诊断链: 规则未参与评估(停用/不兼容/版本门槛/页面不适用) · 规则未命中(含首个未命中样本) · 动作失败(细分节点不可见/拒绝点击/手势缺失) · 点击后广告疑似仍在(代理信号) · 引擎闸门拦截
- 跳过结果状态机(v8.1.1): 动作成功后 8s 观察窗内——同规则不再命中或页面切换 → splash_dismissed；无后续证据 → result_unknown；同规则再次命中 → action_no_effect 链。同一 eventId 贯穿动作行与结果行
- 性能口径: p50/p95 为最近 64 个样本的分布，事件→动作为「事件到达→动作完成」粗口径（含排队），扫描→命中为单轮扫描内首个命中耗时
- 口径说明(v8.1.8): 「执行动作/触发/累计触发」= 动作执行成功，不等于广告确认消失；只有「已确认广告消失」才是确认口径（动作行与结果行经 eventId 关联）
- 脱敏说明: 手机号/身份证/邮箱/IPv4 在提交前后双层脱敏;屏幕内容不会上传;订阅与规则数据仅含包名/类名/选择器文本
