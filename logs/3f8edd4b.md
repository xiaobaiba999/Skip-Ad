<!-- skip-ad-record:{"schema":2,"type":"engine-log","device":"3f8edd4b","model":"HONOR AAK-AN00","android":"17","sdk":37,"ver":"2.1.47","code":97900,"ch":"72小时自动","at":"2026-12-20T07:18:01Z"} -->

## 0. 批次历史（本设备上传事务日志，最近 1 次）
| 时间 | 版本 | 动作 | 确认消失 | 未命中 | 失败 |
|---|---|---|---|---|---|
| 2026-12-20 15:18 | v2.1.47 | 4 | 1 | 7 | 2 |

## 1. 基本环境
- 应用: 开屏卫士 v2.1.47 (97900) · 通道 gkd
- 设备: HONOR AAK-AN00 (HNAAK), Android 17 (SDK 37)
- 上传设备号: 3f8edd4b（安装内稳定随机标识，用于日志归并关联，非硬件标识）
- 引擎状态: 无障碍服务运行中
- 上传时前台应用: 
- 进程本次启动: 无障碍事件 4949 · 规则扫描 584 · 拦截总数(累计) 4
- 上传通道: 72小时自动
- 能耗估算: 1508 µWh（事件 4949×0.22 + 扫描 584×0.72，系数估算非实测）

## 2. 最新触发记录（最多 30 条）
- [12-20 15:03:08] ⚡ 执行动作（我的荣耀 · 开屏广告 · 规则）：clickNode · 成功 · 检出:/root/fresh/20ms {"kind":"action_performed","message":"⚡ 执行动作（我的荣耀 · 开屏广告 · 规则）：clickNode · 成功 · 检出:/root/fresh/20ms","actionType":"clickNode","result":true,"durationMs":9,"dete… · ✅已确认广告消失
- [12-20 14:37:55] ⚡ 执行动作（羊跳跳 · 开屏广告-全局 · 规则）：clickCenter · 成功 · 检出:/compensation/fresh/143ms {"kind":"action_performed","message":"⚡ 执行动作（羊跳跳 · 开屏广告-全局 · 规则）：clickCenter · 成功 · 检出:/compensation/fresh/143ms","actionType":"clickCenter","result":true,"dura… · ❔结果未确认
- [12-20 14:37:45] ⚡ 执行动作（羊跳跳 · 开屏广告-全局 · 规则）：clickCenter · 成功 · 检出:/verify/fresh/107ms {"kind":"action_performed","message":"⚡ 执行动作（羊跳跳 · 开屏广告-全局 · 规则）：clickCenter · 成功 · 检出:/verify/fresh/107ms","actionType":"clickCenter","result":true,"durationMs… · ❔结果未确认
- [12-20 14:37:43] ⚡ 执行动作（羊跳跳 · 开屏广告-全局 · 规则）：clickCenter · 成功 · 检出:/root/fresh/6ms {"kind":"action_performed","message":"⚡ 执行动作（羊跳跳 · 开屏广告-全局 · 规则）：clickCenter · 成功 · 检出:/root/fresh/6ms","actionType":"clickCenter","result":true,"durationMs":15… · 🔁点击后广告疑似仍在

## 3. 详细执行记录（引擎日志最近 120 条，时间正序；表内保留最近 1200 条）
- [12-20 14:37:33]⚠️ 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := false，与首页「暂停防护」按钮语义一致）
- [12-20 14:37:33]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-20 14:37:33]ℹ️ 🧩 内嵌订阅已启用：id667的GKD订阅🚀（id=667 · 1014 款应用）
- [12-20 14:37:33]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-20 14:37:33]ℹ️ 📦 厂商预装应用补充规则已合入本地订阅（批次 v13）：新增 14 款：com.hihonor.cloudmusic、com.hihonor.youku.video、com.hihonor.health、cn.longniu.pages、com.chuange.youjia、com.yxl.medicinemanager、com.zhaopin.social、com.douban.frodo、c
- [12-20 14:37:33]ℹ️ 🛡️ 豆瓣开屏误触治理（#2237）：上游订阅坐标点击组已默认停用，官方安全规则（文本/控件面，无坐标）已合入本地订阅——需要坐标兜底可在订阅页按应用重开
- [12-20 14:37:33]ℹ️ 🛡️ 微信朋友圈误触治理（#2302）：上游订阅朋友圈规则组已默认停用（头像启发式坐标 + 任意页返回键 = 误触源），官方精准版已合入本地订阅（默认关：文字/结构点击 + 隐藏广告标记坐标限 3 次 + 返回键只救广告落地页）——需要朋友圈广告跳过的请在订阅页开启官方组
- [12-20 14:37:33]ℹ️ 🛡️ 拼多多 back 误触治理（#2804）：上游订阅弹窗广告规则组已默认停用（返回键动作挂在首页主框架上——点个人中心被弹回首页的误触源），官方安全版已合入本地订阅（只点结构关闭钮，绝不按返回键）——需要弹窗跳过的请在订阅页开启安全版组
- [12-20 14:37:33]ℹ️ ⏸️ 扫描未执行（matching_disabled）——引擎闸门拦截，广告不会被处理
- [12-20 14:37:36]ℹ️ ✅ 全局规则组审计：3 组启用、全局规则 4 条——开屏广告-全局链路健康（普通应用由全局组兜底命中）
- [12-20 14:37:39]⚠️ 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := true，与首页「暂停防护」按钮语义一致）
- [12-20 14:37:39]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-20 14:37:43]ℹ️ ⚡ 执行动作（羊跳跳 · 开屏广告-全局 · 规则）：clickCenter · 成功 · 检出:/root/fresh/6ms {"kind":"action_performed","message":"⚡ 执行动作（羊跳跳 · 开屏广告-全局 · 规则）：clickCenter · 成功 · 检出:/root/fresh/6ms","actionType":"clickCenter","result":true,"durationMs":15…
- [12-20 14:37:43]⚠️ 🔁 点击后广告疑似仍在（com.sheepskip.app · 开屏广告-全局 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E1-1pb7d ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-20 14:37:45]ℹ️ ⚡ 执行动作（羊跳跳 · 开屏广告-全局 · 规则）：clickCenter · 成功 · 检出:/verify/fresh/107ms {"kind":"action_performed","message":"⚡ 执行动作（羊跳跳 · 开屏广告-全局 · 规则）：clickCenter · 成功 · 检出:/verify/fresh/107ms","actionType":"clickCenter","result":true,"durationMs…
- [12-20 14:37:48]ℹ️ 🧱 规则未参与评估（com.hihonor.android.launcher）：已停用组[功能类-[不]添加小部件到桌面] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-[不]添加小部件到桌面"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-20 14:37:54]ℹ️ ❔ 跳过结果未确认（com.sheepskip.app · 开屏广告-全局 · 规则）：观察窗内无后续评估证据（页面可能已切换但无规则活动）· E2-1pc80 {"eventId":"E2-1pc80","appId":"com.sheepskip.app","activityId":"com.sheepskip.app.MainActivity","groupName":"开屏广告-全局","ruleName":"","evidence":"none","successAt…
- [12-20 14:37:55]ℹ️ ⚡ 执行动作（羊跳跳 · 开屏广告-全局 · 规则）：clickCenter · 成功 · 检出:/compensation/fresh/143ms {"kind":"action_performed","message":"⚡ 执行动作（羊跳跳 · 开屏广告-全局 · 规则）：clickCenter · 成功 · 检出:/compensation/fresh/143ms","actionType":"clickCenter","result":true,"dura…
- [12-20 14:38:04]❌ ❌ 动作失败（羊跳跳 · 开屏广告-全局 · 规则）：clickCenter · coordinate_calculation_failed {"kind":"action_failed","level":2,"message":"❌ 动作失败（羊跳跳 · 开屏广告-全局 · 规则）：clickCenter · coordinate_calculation_failed","actionType":"clickCenter","result":false,"…
- [12-20 14:38:05]ℹ️ ❔ 跳过结果未确认（com.sheepskip.app · 开屏广告-全局 · 规则）：观察窗内无后续评估证据（页面可能已切换但无规则活动）· E3-1pjyo {"eventId":"E3-1pjyo","appId":"com.sheepskip.app","activityId":"com.sheepskip.app.MainActivity","groupName":"开屏广告-全局","ruleName":"","evidence":"none","successAt…
- [12-20 14:38:18]❌ ❌ 动作失败（羊跳跳 · 开屏广告-全局 · 规则）：clickCenter · coordinate_calculation_failed {"kind":"action_failed","level":2,"message":"❌ 动作失败（羊跳跳 · 开屏广告-全局 · 规则）：clickCenter · coordinate_calculation_failed","actionType":"clickCenter","result":false,"…
- [12-20 14:39:07]ℹ️ 🧭 应用暂无规则（com.hihonor.systemmanager）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-20 14:39:07]ℹ️ 🧱 规则未参与评估（com.hihonor.systemmanager）：已停用组[功能类-自动禁止应用跳转] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动禁止应用跳转"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-20 14:41:07]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-20 14:41:08]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-20 14:43:21]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-20 14:44:20]ℹ️ 🧭 应用暂无规则（com.hihonor.android.totemweather）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-20 14:44:23]ℹ️ 🧭 应用暂无规则（com.microsoft.emmx）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-20 14:44:23]ℹ️ 🧱 规则未参与评估（com.microsoft.emmx）：已停用组[权限提示-通知权限/功能类-[关闭所有标签？]弹窗/功能类-关闭标签页 等7组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["权限提示-通知权限","功能类-[关闭所有标签？]弹窗","功能类-关闭标签页","功能类-[前往CSDN APP阅读全文]弹窗","功能类-自动打开外部应用","功能类-分享预览页选择在 Edge 中打开","功能类-自动确认下载…
- [12-20 14:44:53]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-20 14:46:28]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-20 14:47:45]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-20 14:50:06]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-20 14:51:34]ℹ️ 🧱 规则未参与评估（com.hihonor.android.launcher）：已停用组[功能类-[不]添加小部件到桌面] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-[不]添加小部件到桌面"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-20 14:51:36]ℹ️ 🧱 规则未参与评估（com.ss.android.ugc.aweme）：已停用组[局部广告/更新提示-关闭更新弹窗/功能类-自动[查看原图] 等30组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["局部广告","更新提示-关闭更新弹窗","功能类-自动[查看原图]","权限提示-通知权限","功能类-自动勾选原图","其他-休息提醒","全屏广告-小组件弹窗","全屏广告","权限提示-录音权限","权限提示-通讯录权限","…
- [12-20 14:51:38]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-20 14:51:42]ℹ️ 🧭 应用暂无规则（com.hihonor.ouc）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-20 14:52:02]ℹ️ 🧱 规则未参与评估（com.tencent.mm）：已停用组[分段广告-朋友圈广告/功能类-微信设备快捷登录/功能类-自动授权登录 等45组] · 当前页面(LauncherUI)不适用规则 17 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-朋友圈广告","功能类-微信设备快捷登录","功能类-自动授权登录","功能类-微信读书网页版扫码登录自动授权","功能类-自动领取红包","功能类-自动[关闭]已抢完的红包","功能类-自动[选中]发送原图","功能类-…
- [12-20 14:53:38]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-20 14:53:38]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-20 14:55:32]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-20 14:56:47]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-20 15:01:42]ℹ️ 🧭 应用暂无规则（com.hihonor.ouc）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-20 15:01:46]ℹ️ 🧭 应用暂无规则（com.hihonor.systemmanager）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-20 15:01:47]ℹ️ 🧱 规则未参与评估（com.hihonor.systemmanager）：已停用组[功能类-自动禁止应用跳转] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动禁止应用跳转"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-20 15:02:23]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-20 15:03:00]ℹ️ 🧱 规则未参与评估（com.hihonor.android.launcher）：已停用组[功能类-[不]添加小部件到桌面] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-[不]添加小部件到桌面"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-20 15:03:01]ℹ️ 🧭 应用暂无规则（com.hihonor.android.totemweather）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-20 15:03:07]ℹ️ 🧱 规则未参与评估（com.hihonor.phoneservice）：已停用组[全屏广告-弹窗广告/权限提示-定位权限] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告-弹窗广告","权限提示-定位权限"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-20 15:03:08]ℹ️ ⚡ 执行动作（我的荣耀 · 开屏广告 · 规则）：clickNode · 成功 · 检出:/root/fresh/20ms {"kind":"action_performed","message":"⚡ 执行动作（我的荣耀 · 开屏广告 · 规则）：clickNode · 成功 · 检出:/root/fresh/20ms","actionType":"clickNode","result":true,"durationMs":9,"dete…
- [12-20 15:03:16]ℹ️ ✅ 跳过结果确认（com.hihonor.phoneservice · 开屏广告 · 规则）：页面切换 · 8378ms 内取得证据 · E8-2lzqx {"eventId":"E8-2lzqx","appId":"com.hihonor.phoneservice","activityId":"com.hihonor.phoneservice.HelpCenterActivity","groupName":"开屏广告","ruleName":"","evidence":…
- [12-20 15:03:17]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.hihonor.phoneservice）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-20 15:03:39]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-20 15:03:39]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-20 15:04:19]ℹ️ ❓ 规则未命中（com.hihonor.phoneservice）：107 轮评估未命中 · 组[订阅667·开屏广告 / 订阅667·更新提示-全局] · not_matched×107 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.hihonor.phoneservice.main.MainActivity","windowStartMs":1797750251201,"scans":107,"statuses":{"not_matched":107},"groups":["订阅667·开屏广告","订阅66…
- [12-20 15:04:21]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.hihonor.phoneservice）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-20 15:04:24]ℹ️ 🧱 规则未参与评估（com.tencent.mm）：已停用组[分段广告-朋友圈广告/功能类-微信设备快捷登录/功能类-自动授权登录 等45组] · 当前页面(LauncherUI)不适用规则 17 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-朋友圈广告","功能类-微信设备快捷登录","功能类-自动授权登录","功能类-微信读书网页版扫码登录自动授权","功能类-自动领取红包","功能类-自动[关闭]已抢完的红包","功能类-自动[选中]发送原图","功能类-…
- [12-20 15:05:01]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-20 15:07:51]ℹ️ 🧭 应用暂无规则（com.hihonor.hiboard）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-20 15:07:52]ℹ️ 🧱 规则未参与评估（com.ss.android.ugc.aweme）：已停用组[局部广告/更新提示-关闭更新弹窗/功能类-自动[查看原图] 等30组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["局部广告","更新提示-关闭更新弹窗","功能类-自动[查看原图]","权限提示-通知权限","功能类-自动勾选原图","其他-休息提醒","全屏广告-小组件弹窗","全屏广告","权限提示-录音权限","权限提示-通讯录权限","…
- [12-20 15:07:52]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme）：18 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×18 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.main.MainActivity","windowStartMs":1797749496192,"scans":18,"statuses":{"not_matched":18},"groups":["订阅667·开屏广告"],"sampl…
- [12-20 15:08:00]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme）：110 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×110 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.main.MainActivity","windowStartMs":1797750472180,"scans":110,"statuses":{"not_matched":110},"groups":["订阅667·开屏广告"],"sam…
- [12-20 15:08:02]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-20 15:09:02]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-20 15:10:03]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-20 15:11:03]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-20 15:12:03]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-20 15:13:03]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-20 15:14:03]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-20 15:14:43]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme）：4 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×4 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.main.MainActivity","windowStartMs":1797750480821,"scans":4,"statuses":{"not_matched":4},"groups":["订阅667·开屏广告"],"sampleR…
- [12-20 15:15:04]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-20 15:16:04]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-20 15:16:25]ℹ️ 🧭 应用暂无规则（com.sohu.inputmethod.sogou.honor）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-20 15:17:05]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-20 15:18:01]ℹ️ ❓ 规则未命中（com.sheepskip.app）：50 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×45 · node_unavailable×5 · 样本[规则1] ——上传日志可帮我们补规则 {"activityId":"com.sheepskip.app.MainActivity","windowStartMs":1797748698578,"scans":50,"statuses":{"not_matched":45,"node_unavailable":5},"groups":["订阅667·开屏广告…
- [12-20 15:18:01]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme）：261 轮评估未命中（节流汇总：4 窗口同款 · 自 1797750883146） · 组[订阅667·开屏广告] · not_matched×261 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.main.MainActivity","windowStartMs":1797750883146,"scans":261,"statuses":{"not_matched":261},"groups":["订阅667·开屏广告"],"sam…
- [12-20 15:18:01]ℹ️ ❓ 规则未命中（com.hihonor.phoneservice）：10 轮评估未命中 · 组[订阅667·更新提示-全局 / 订阅667·开屏广告] · not_matched×8 · MatchTimeout×2 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.hihonor.fans.page.circle.circledetail.CircleDetailUi","windowStartMs":1797750259491,"scans":10,"statuses":{"not_matched":8,"MatchTimeout":2},…

## 4. 异常与失败
- [12-20 14:37:33] 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := false，与首页「暂停防护」按钮语义一致）
- [12-20 14:37:39] 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := true，与首页「暂停防护」按钮语义一致）
- [12-20 14:37:43] 🔁 点击后广告疑似仍在（com.sheepskip.app · 开屏广告-全局 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E1-1pb7d ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-20 14:38:04] ❌ 动作失败（羊跳跳 · 开屏广告-全局 · 规则）：clickCenter · coordinate_calculation_failed
- [12-20 14:38:18] ❌ 动作失败（羊跳跳 · 开屏广告-全局 · 规则）：clickCenter · coordinate_calculation_failed
- 上次崩溃堆栈: 无

## 5. 统计摘要
- 详细窗口(120 条内): 执行动作 4 · 动作失败 2 · 匹配未命中汇总 7 · 记录共 77 条
- 失败原因链: 规则未参与评估 16 · 点击后广告疑似仍在 1 · 引擎闸门拦截 25
- 跳过结果链: 已确认广告消失 1 · 结果未确认 2（eventId 关联动作行）
- 匹配性能窗口(最近样本): 事件→动作 20/107(n=4) · 事件→首扫 4/28(n=64) · 动作API耗时 153/153(n=4)（p50/p95, ms）
- 检出通道窗口: 命中 n=4〔root 2 · verify 1 · compensation 1〕｜地板补偿派发 1087 次
- 应用触发榜: app(com.sheepskip.app) 3 次（动作执行口径，非确认跳过）
- 应用触发榜: 我的荣耀(com.hihonor.phoneservice) 1 次（动作执行口径，非确认跳过）

## 6. 日志说明
- 采集范围: 详细引擎日志表(上限 1200 条,本次取最近 120 条) + 触发记录表(上限 500 条,本次取 30 条) + 崩溃存档(≤20 份,非删除式读取)
- 统计口径: 「进程本次启动」计数为本次进程生命周期累计;「窗口」指本次上传所取日志条数范围;能耗口径与 7.15.14 一致(系数估算,非实测)
- 失败诊断链: 规则未参与评估(停用/不兼容/版本门槛/页面不适用) · 规则未命中(含首个未命中样本) · 动作失败(细分节点不可见/拒绝点击/手势缺失) · 点击后广告疑似仍在(代理信号) · 引擎闸门拦截
- 跳过结果状态机(v8.1.1): 动作成功后 8s 观察窗内——同规则不再命中或页面切换 → splash_dismissed；无后续证据 → result_unknown；同规则再次命中 → action_no_effect 链。同一 eventId 贯穿动作行与结果行
- 性能口径: p50/p95 为最近 64 个样本的分布，事件→动作为「事件到达→动作完成」粗口径（含排队），扫描→命中为单轮扫描内首个命中耗时
- 口径说明(v8.1.8): 「执行动作/触发/累计触发」= 动作执行成功，不等于广告确认消失；只有「已确认广告消失」才是确认口径（动作行与结果行经 eventId 关联）
- 脱敏说明: 手机号/身份证/邮箱/IPv4 在提交前后双层脱敏;屏幕内容不会上传;订阅与规则数据仅含包名/类名/选择器文本
