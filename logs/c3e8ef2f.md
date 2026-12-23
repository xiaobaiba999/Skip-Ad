<!-- skip-ad-record:{"schema":2,"type":"engine-log","device":"c3e8ef2f","model":"Xiaomi Mi 10","android":"13","sdk":33,"ver":"2.1.49","code":98100,"ch":"72小时自动","at":"2026-12-23T16:27:21Z"} -->

## 0. 批次历史（本设备上传事务日志，最近 1 次）
| 时间 | 版本 | 动作 | 确认消失 | 未命中 | 失败 |
|---|---|---|---|---|---|
| 2026-12-24 00:27 | v2.1.49 | 2 | 0 | 9 | 0 |

## 1. 基本环境
- 应用: 开屏卫士 v2.1.49 (98100) · 通道 gkd
- 设备: Xiaomi Mi 10 (umi), Android 13 (SDK 33)
- 上传设备号: c3e8ef2f（安装内稳定随机标识，用于日志归并关联，非硬件标识）
- 引擎状态: 无障碍服务运行中
- 上传时前台应用: 
- 进程本次启动: 无障碍事件 1095 · 规则扫描 151 · 拦截总数(累计) 2
- 上传通道: 72小时自动
- 能耗估算: 348 µWh（事件 1095×0.22 + 扫描 151×0.72，系数估算非实测）

## 2. 最新触发记录（最多 30 条）
- [12-23 23:59:11] ⚡ 执行动作（酷狗音乐 · 开屏广告 · 规则）：clickNode · 成功 · 检出:/root/fresh/5ms {"kind":"action_performed","message":"⚡ 执行动作（酷狗音乐 · 开屏广告 · 规则）：clickNode · 成功 · 检出:/root/fresh/5ms","actionType":"clickNode","result":true,"durationMs":10,"dete… · ❔结果未确认
- [12-23 23:58:33] ⚡ 执行动作（酷狗音乐 · 开屏广告 · 规则）：clickNode · 成功 · 检出:/root/fresh/38ms {"kind":"action_performed","message":"⚡ 执行动作（酷狗音乐 · 开屏广告 · 规则）：clickNode · 成功 · 检出:/root/fresh/38ms","actionType":"clickNode","result":true,"durationMs":14,"det… · 🔁点击后广告疑似仍在

## 3. 详细执行记录（引擎日志最近 120 条，时间正序；表内保留最近 1200 条）
- [12-23 23:57:21]⚠️ 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := false，与首页「暂停防护」按钮语义一致）
- [12-23 23:57:21]ℹ️ 🧩 内嵌订阅已启用：id667的GKD订阅🚀（id=667 · 1014 款应用）
- [12-23 23:57:21]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-23 23:57:21]ℹ️ 📦 厂商预装应用补充规则已合入本地订阅（批次 v13）：新增 14 款：com.hihonor.cloudmusic、com.hihonor.youku.video、com.hihonor.health、cn.longniu.pages、com.chuange.youjia、com.yxl.medicinemanager、com.zhaopin.social、com.douban.frodo、c
- [12-23 23:57:21]ℹ️ 🛡️ 豆瓣开屏误触治理（#2237）：上游订阅坐标点击组已默认停用，官方安全规则（文本/控件面，无坐标）已合入本地订阅——需要坐标兜底可在订阅页按应用重开
- [12-23 23:57:21]ℹ️ 🛡️ 微信朋友圈误触治理（#2302）：上游订阅朋友圈规则组已默认停用（头像启发式坐标 + 任意页返回键 = 误触源），官方精准版已合入本地订阅（默认关：文字/结构点击 + 隐藏广告标记坐标限 3 次 + 返回键只救广告落地页）——需要朋友圈广告跳过的请在订阅页开启官方组
- [12-23 23:57:21]ℹ️ 🛡️ 拼多多 back 误触治理（#2804）：上游订阅弹窗广告规则组已默认停用（返回键动作挂在首页主框架上——点个人中心被弹回首页的误触源），官方安全版已合入本地订阅（只点结构关闭钮，绝不按返回键）——需要弹窗跳过的请在订阅页开启安全版组
- [12-23 23:57:24]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-23 23:57:25]ℹ️ ⏸ 防护已暂停（暂停期间不匹配不点击）
- [12-23 23:57:51]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-23 23:57:51]ℹ️ ✅ 全局规则组审计：3 组启用、全局规则 4 条——开屏广告-全局链路健康（普通应用由全局组兜底命中）
- [12-23 23:57:51]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-23 23:57:51]ℹ️ ⏸️ 扫描未执行（matching_disabled）——引擎闸门拦截，广告不会被处理
- [12-23 23:57:51]⚠️ 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := true，与首页「暂停防护」按钮语义一致）
- [12-23 23:58:04]ℹ️ 🧭 应用暂无规则（com.miui.personalassistant）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-23 23:58:07]ℹ️ 🧱 规则未参与评估（com.baidu.searchbox）：已停用组[全屏广告-红包弹窗/更新提示] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告-红包弹窗","更新提示"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-23 23:58:19]ℹ️ 🧱 规则未参与评估（com.ss.android.ugc.aweme.lite）：已停用组[更新提示/功能类-功能体验邀请弹窗/局部广告-打招呼表情 等13组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["更新提示","功能类-功能体验邀请弹窗","局部广告-打招呼表情","全屏广告-朋友推荐弹窗","权限提示-通知权限","功能类-选择图片时自动勾选原图","全屏广告","全屏广告-添加桌面小组件","功能类-刷到推广视频时[上滑]…
- [12-23 23:58:21]ℹ️ 🧭 应用暂无规则（com.miui.securitycenter）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-23 23:58:32]ℹ️ 🧱 规则未参与评估（com.kugou.android）：已停用组[局部广告-卡片广告/全屏广告-VIP弹窗/全屏广告-[看广告免费听歌]弹窗 等7组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["局部广告-卡片广告","全屏广告-VIP弹窗","全屏广告-[看广告免费听歌]弹窗","全屏广告-[开启音乐DJ]弹窗","局部广告-悬浮广告","全屏广告-签到弹窗","功能类-自动关闭速听模式"],"versionFiltere…
- [12-23 23:58:33]ℹ️ ⚡ 执行动作（酷狗音乐 · 开屏广告 · 规则）：clickNode · 成功 · 检出:/root/fresh/38ms {"kind":"action_performed","message":"⚡ 执行动作（酷狗音乐 · 开屏广告 · 规则）：clickNode · 成功 · 检出:/root/fresh/38ms","actionType":"clickNode","result":true,"durationMs":14,"det…
- [12-23 23:58:35]⚠️ 🔁 点击后广告疑似仍在（com.kugou.android · 开屏广告 · 规则）：成功点击后 1s 内规则仍持续命中评估 3 轮 · E1-6904g ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-23 23:59:05]ℹ️ 🧱 规则未参与评估（com.taobao.taobao）：已停用组[全屏广告-弹窗广告/局部广告-横幅广告/局部广告-悬浮广告 等17组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告-弹窗广告","局部广告-横幅广告","局部广告-悬浮广告","权限提示-通知权限","功能类-各级页面添加到首页弹窗","更新提示","功能类-关闭小额免密支付","功能类-将小组件添加到手机桌面","权限提示-悬浮窗权限…
- [12-23 23:59:06]ℹ️ ❔ 跳过结果未确认（com.kugou.android · 开屏广告 · 规则）：观察窗内无后续评估证据（页面可能已切换但无规则活动）· E1-6904g {"eventId":"E1-6904g","appId":"com.kugou.android","activityId":"com.kugou.android.app.MediaActivity","groupName":"开屏广告","ruleName":"","evidence":"none","success…
- [12-23 23:59:11]ℹ️ ⚡ 执行动作（酷狗音乐 · 开屏广告 · 规则）：clickNode · 成功 · 检出:/root/fresh/5ms {"kind":"action_performed","message":"⚡ 执行动作（酷狗音乐 · 开屏广告 · 规则）：clickNode · 成功 · 检出:/root/fresh/5ms","actionType":"clickNode","result":true,"durationMs":10,"dete…
- [12-23 23:59:18]ℹ️ 🧱 规则未参与评估（com.sankuai.meituan）：已停用组[更新提示/全屏广告-弹窗广告/评价提示-订单调查弹窗 等11组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["更新提示","全屏广告-弹窗广告","评价提示-订单调查弹窗","局部广告-悬浮广告","权限提示-定位权限","权限提示-通知权限","全屏广告-新人返场特惠","全屏广告-视频页弹窗广告","功能类-付款后自动点击完成","局部…
- [12-23 23:59:19]ℹ️ ❔ 跳过结果未确认（com.kugou.android · 开屏广告 · 规则）：观察窗内无后续评估证据（页面可能已切换但无规则活动）· E2-69tge {"eventId":"E2-69tge","appId":"com.kugou.android","activityId":"com.kugou.android.app.MediaActivity","groupName":"开屏广告","ruleName":"","evidence":"none","success…
- [12-23 23:59:27]ℹ️ 🧱 规则未参与评估（com.jingdong.app.mall）：已停用组[局部广告-购物车页面砸金蛋/局部广告-悬浮广告/权限提示-通知权限 等14组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["局部广告-购物车页面砸金蛋","局部广告-悬浮广告","权限提示-通知权限","全屏广告-弹窗广告","局部广告-横幅广告","功能类-京东账号登录授权","局部广告-支付页面产品推荐","全屏广告-购物车页面支付成功弹窗广告","…
- [12-23 23:59:32]ℹ️ 🧱 规则未参与评估（com.xingin.xhs）：已停用组[权限提示-通知权限/更新提示/分段广告-信息流广告 等22组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["权限提示-通知权限","更新提示","分段广告-信息流广告","全屏广告-优惠券弹窗","评价提示-评分弹窗","功能类-评论区-自动展开回复","局部广告-你可能感兴趣的人","局部广告-首页信息流中推荐博主","局部广告-直播间…
- [12-23 23:59:41]ℹ️ ❓ 规则未命中（com.xingin.xhs）：57 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×54 · node_unavailable×3 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.xingin.xhs.index.v2.IndexActivityV2","windowStartMs":1798041572579,"scans":57,"statuses":{"not_matched":54,"node_unavailable":3},"groups":["订…
- [12-23 23:59:42]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.xingin.xhs）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 00:00:47]ℹ️ 🧭 应用暂无规则（miui.systemui.plugin）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-24 00:01:03]ℹ️ ❓ 规则未命中（zkjv.hqrew.fpuyn）：138 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×119 · node_unavailable×19 · 样本[规则0] ——上传日志可帮我们补规则 {"windowStartMs":1798041655446,"scans":138,"statuses":{"not_matched":119,"node_unavailable":19},"groups":["订阅667·开屏广告-全局","订阅667·更新提示-全局","订阅667·青少年模式-全局"],"sam…
- [12-24 00:01:06]ℹ️ ⏸️ 扫描未执行（rules_not_alive · zkjv.hqrew.fpuyn）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 00:02:06]ℹ️ ⏸️ 扫描未执行（rules_not_alive · zkjv.hqrew.fpuyn）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 00:03:06]ℹ️ ⏸️ 扫描未执行（rules_not_alive · zkjv.hqrew.fpuyn）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 00:04:06]ℹ️ ⏸️ 扫描未执行（rules_not_alive · zkjv.hqrew.fpuyn）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 00:05:07]ℹ️ ⏸️ 扫描未执行（rules_not_alive · zkjv.hqrew.fpuyn）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 00:06:07]ℹ️ ⏸️ 扫描未执行（rules_not_alive · zkjv.hqrew.fpuyn）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 00:07:07]ℹ️ ⏸️ 扫描未执行（rules_not_alive · zkjv.hqrew.fpuyn）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 00:08:07]ℹ️ ⏸️ 扫描未执行（rules_not_alive · zkjv.hqrew.fpuyn）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 00:09:07]ℹ️ ⏸️ 扫描未执行（rules_not_alive · zkjv.hqrew.fpuyn）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 00:10:08]ℹ️ ⏸️ 扫描未执行（rules_not_alive · zkjv.hqrew.fpuyn）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 00:11:08]ℹ️ ⏸️ 扫描未执行（rules_not_alive · zkjv.hqrew.fpuyn）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 00:12:08]ℹ️ ⏸️ 扫描未执行（rules_not_alive · zkjv.hqrew.fpuyn）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 00:13:09]ℹ️ ⏸️ 扫描未执行（rules_not_alive · zkjv.hqrew.fpuyn）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 00:14:09]ℹ️ ⏸️ 扫描未执行（rules_not_alive · zkjv.hqrew.fpuyn）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 00:15:09]ℹ️ ⏸️ 扫描未执行（rules_not_alive · zkjv.hqrew.fpuyn）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 00:16:09]ℹ️ ⏸️ 扫描未执行（rules_not_alive · zkjv.hqrew.fpuyn）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 00:17:09]ℹ️ ⏸️ 扫描未执行（rules_not_alive · zkjv.hqrew.fpuyn）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 00:18:10]ℹ️ ⏸️ 扫描未执行（rules_not_alive · zkjv.hqrew.fpuyn）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 00:19:10]ℹ️ ⏸️ 扫描未执行（rules_not_alive · zkjv.hqrew.fpuyn）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 00:20:10]ℹ️ ⏸️ 扫描未执行（rules_not_alive · zkjv.hqrew.fpuyn）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 00:21:10]ℹ️ ⏸️ 扫描未执行（rules_not_alive · zkjv.hqrew.fpuyn）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 00:22:11]ℹ️ ⏸️ 扫描未执行（rules_not_alive · zkjv.hqrew.fpuyn）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 00:23:11]ℹ️ ⏸️ 扫描未执行（rules_not_alive · zkjv.hqrew.fpuyn）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 00:24:11]ℹ️ ⏸️ 扫描未执行（rules_not_alive · zkjv.hqrew.fpuyn）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 00:25:11]ℹ️ ⏸️ 扫描未执行（rules_not_alive · zkjv.hqrew.fpuyn）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 00:26:11]ℹ️ ⏸️ 扫描未执行（rules_not_alive · zkjv.hqrew.fpuyn）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 00:27:12]ℹ️ ⏸️ 扫描未执行（rules_not_alive · zkjv.hqrew.fpuyn）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 00:27:21]ℹ️ ❓ 规则未命中（com.baidu.searchbox）：2 轮评估未命中 · 组[订阅667·开屏广告-全局] · not_matched×2 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.baidu.searchbox.MainActivity","windowStartMs":1798041488646,"scans":2,"statuses":{"not_matched":2},"groups":["订阅667·开屏广告-全局"],"sampleRule":"规…
- [12-24 00:27:21]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme.lite）：24 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·青少年模式-全局] · not_matched×24 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.main.MainActivity","windowStartMs":1798041500011,"scans":24,"statuses":{"not_matched":24},"groups":["订阅667·开屏广告-全局","订阅6…
- [12-24 00:27:21]ℹ️ ❓ 规则未命中（com.taobao.taobao）：13 轮评估未命中 · 组[订阅667·开屏广告] · node_unavailable×2 · not_matched×11 ——上传日志可帮我们补规则 {"activityId":"com.taobao.tao.welcome.Welcome","windowStartMs":1798041546041,"scans":13,"statuses":{"node_unavailable":2,"not_matched":11},"groups":["订阅667·开屏广告…
- [12-24 00:27:21]ℹ️ ❓ 规则未命中（com.sankuai.meituan）：15 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×15 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.meituan.android.pt.homepage.activity.MainActivity","windowStartMs":1798041558869,"scans":15,"statuses":{"not_matched":15},"groups":["订阅667·开屏…
- [12-24 00:27:21]ℹ️ ❓ 规则未命中（com.jingdong.app.mall）：1 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×1 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.jingdong.app.mall.MainFrameActivity","windowStartMs":1798041567568,"scans":1,"statuses":{"not_matched":1},"groups":["订阅667·开屏广告"],"sampleRule…
- [12-24 00:27:21]ℹ️ ❓ 规则未命中（com.xingin.xhs）：11 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×11 · 样本[规则1] ——上传日志可帮我们补规则 {"activityId":"com.xingin.matrix.notedetail.NoteDetailActivity","windowStartMs":1798041580980,"scans":11,"statuses":{"not_matched":11},"groups":["订阅667·开屏广告"],"…
- [12-24 00:27:21]ℹ️ ❓ 规则未命中（zkjv.hqrew.fpuyn）：30 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · node_unavailable×10 · not_matched×15 · MatchTimeout×5 ——上传日志可帮我们补规则 {"windowStartMs":1798041663670,"scans":30,"statuses":{"node_unavailable":10,"not_matched":15,"MatchTimeout":5},"groups":["订阅667·开屏广告-全局","订阅667·更新提示-全局","订阅667·…

## 4. 异常与失败
- [12-23 23:57:21] 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := false，与首页「暂停防护」按钮语义一致）
- [12-23 23:57:51] 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := true，与首页「暂停防护」按钮语义一致）
- [12-23 23:58:35] 🔁 点击后广告疑似仍在（com.kugou.android · 开屏广告 · 规则）：成功点击后 1s 内规则仍持续命中评估 3 轮 · E1-6904g ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- 上次崩溃堆栈: 无

## 5. 统计摘要
- 详细窗口(120 条内): 执行动作 2 · 动作失败 0 · 匹配未命中汇总 9 · 记录共 66 条
- 失败原因链: 规则未参与评估 9 · 点击后广告疑似仍在 1 · 引擎闸门拦截 29
- 跳过结果链: 已确认广告消失 0 · 结果未确认 2（eventId 关联动作行）
- 匹配性能窗口(最近样本): 事件→动作 5/5(n=2) · 事件→首扫 160/2191(n=64) · 动作API耗时 10/10(n=2)（p50/p95, ms）
- 检出通道窗口: 命中 n=2〔root 2〕｜地板补偿派发 416 次
- 应用触发榜: 酷狗音乐(com.kugou.android) 2 次（动作执行口径，非确认跳过）

## 6. 日志说明
- 采集范围: 详细引擎日志表(上限 1200 条,本次取最近 120 条) + 触发记录表(上限 500 条,本次取 30 条) + 崩溃存档(≤20 份,非删除式读取)
- 统计口径: 「进程本次启动」计数为本次进程生命周期累计;「窗口」指本次上传所取日志条数范围;能耗口径与 7.15.14 一致(系数估算,非实测)
- 失败诊断链: 规则未参与评估(停用/不兼容/版本门槛/页面不适用) · 规则未命中(含首个未命中样本) · 动作失败(细分节点不可见/拒绝点击/手势缺失) · 点击后广告疑似仍在(代理信号) · 引擎闸门拦截
- 跳过结果状态机(v8.1.1): 动作成功后 8s 观察窗内——同规则不再命中或页面切换 → splash_dismissed；无后续证据 → result_unknown；同规则再次命中 → action_no_effect 链。同一 eventId 贯穿动作行与结果行
- 性能口径: p50/p95 为最近 64 个样本的分布，事件→动作为「事件到达→动作完成」粗口径（含排队），扫描→命中为单轮扫描内首个命中耗时
- 口径说明(v8.1.8): 「执行动作/触发/累计触发」= 动作执行成功，不等于广告确认消失；只有「已确认广告消失」才是确认口径（动作行与结果行经 eventId 关联）
- 脱敏说明: 手机号/身份证/邮箱/IPv4 在提交前后双层脱敏;屏幕内容不会上传;订阅与规则数据仅含包名/类名/选择器文本
