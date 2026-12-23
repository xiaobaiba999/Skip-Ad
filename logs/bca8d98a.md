<!-- skip-ad-record:{"schema":2,"type":"engine-log","device":"bca8d98a","model":"OPPO PLG110","android":"17","sdk":37,"ver":"2.1.49","code":98100,"ch":"72小时自动","at":"2026-12-23T18:06:42Z"} -->

## 0. 批次历史（本设备上传事务日志，最近 1 次）
| 时间 | 版本 | 动作 | 确认消失 | 未命中 | 失败 |
|---|---|---|---|---|---|
| 2026-12-24 02:06 | v2.1.49 | 1 | 1 | 18 | 0 |

## 1. 基本环境
- 应用: 开屏卫士 v2.1.49 (98100) · 通道 gkd
- 设备: OPPO PLG110 (OP5E11L1), Android 17 (SDK 37)
- 上传设备号: bca8d98a（安装内稳定随机标识，用于日志归并关联，非硬件标识）
- 引擎状态: 无障碍服务运行中
- 上传时前台应用: 
- 进程本次启动: 无障碍事件 4402 · 规则扫描 1602 · 拦截总数(累计) 1
- 上传通道: 72小时自动
- 能耗估算: 2121 µWh（事件 4402×0.22 + 扫描 1602×0.72，系数估算非实测）

## 2. 最新触发记录（最多 30 条）
- [12-24 01:39:36] ⚡ 执行动作（移动金螳螂 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/root/fresh/7ms {"kind":"action_performed","message":"⚡ 执行动作（移动金螳螂 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/root/fresh/7ms","actionType":"clickNode","result":true,"durationMs":48,"… · ✅已确认广告消失

## 3. 详细执行记录（引擎日志最近 120 条，时间正序；表内保留最近 1200 条）
- [12-24 01:35:29]ℹ️ 🧩 内嵌订阅已启用：id667的GKD订阅🚀（id=667 · 1014 款应用）
- [12-24 01:35:29]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-24 01:35:29]ℹ️ 📦 厂商预装应用补充规则已合入本地订阅（批次 v3）：新增 7 款：com.hihonor.cloudmusic、com.hihonor.youku.video、com.hihonor.health、cn.longniu.pages、com.chuange.youjia、com.yxl.medicinemanager、com.zhaopin.social——可在订阅页查看或删除
- [12-24 01:35:32]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-24 01:35:32]ℹ️ 🔔 发现新版本 v2.1.49（顶部横幅已提示，下载见「版本」页）
- [12-24 01:36:42]⚠️ 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := false，与首页「暂停防护」按钮语义一致）
- [12-24 01:36:42]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-24 01:36:43]ℹ️ ⏸ 防护已暂停（暂停期间不匹配不点击）
- [12-24 01:36:43]ℹ️ 📦 厂商预装应用补充规则已合入本地订阅（批次 v13）：新增 7 款：com.douban.frodo、com.tencent.mm、com.tencent.mm、com.eg.android.AlipayGphone、cn.com.yunma.school.app、com.xunmeng.pinduoduo、com.ximalaya.ting.android；跳过 7 款（已有同名规则组，不覆
- [12-24 01:36:43]ℹ️ 🛡️ 豆瓣开屏误触治理（#2237）：上游订阅坐标点击组已默认停用，官方安全规则（文本/控件面，无坐标）已合入本地订阅——需要坐标兜底可在订阅页按应用重开
- [12-24 01:36:43]ℹ️ 🛡️ 微信朋友圈误触治理（#2302）：上游订阅朋友圈规则组已默认停用（头像启发式坐标 + 任意页返回键 = 误触源），官方精准版已合入本地订阅（默认关：文字/结构点击 + 隐藏广告标记坐标限 3 次 + 返回键只救广告落地页）——需要朋友圈广告跳过的请在订阅页开启官方组
- [12-24 01:36:43]ℹ️ 🛡️ 拼多多 back 误触治理（#2804）：上游订阅弹窗广告规则组已默认停用（返回键动作挂在首页主框架上——点个人中心被弹回首页的误触源），官方安全版已合入本地订阅（只点结构关闭钮，绝不按返回键）——需要弹窗跳过的请在订阅页开启安全版组
- [12-24 01:36:44]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-24 01:37:13]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-24 01:37:13]ℹ️ ✅ 全局规则组审计：3 组启用、全局规则 4 条——开屏广告-全局链路健康（普通应用由全局组兜底命中）
- [12-24 01:37:13]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-24 01:37:13]ℹ️ ⏸️ 扫描未执行（matching_disabled）——引擎闸门拦截，广告不会被处理
- [12-24 01:37:18]⚠️ 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := true，与首页「暂停防护」按钮语义一致）
- [12-24 01:37:42]ℹ️ 🧭 应用暂无规则（com.oplus.notificationmanager）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-24 01:37:57]ℹ️ 🧭 应用暂无规则（com.oplus.battery）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-24 01:38:03]ℹ️ 🧭 应用暂无规则（com.oplus.securitypermission）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-24 01:38:28]ℹ️ ⚙️ 后台隐藏 → 开
- [12-24 01:39:36]ℹ️ ⚡ 执行动作（移动金螳螂 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/root/fresh/7ms {"kind":"action_performed","message":"⚡ 执行动作（移动金螳螂 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/root/fresh/7ms","actionType":"clickNode","result":true,"durationMs":48,"…
- [12-24 01:39:46]ℹ️ 🧱 规则未参与评估（com.qidian.QDReader）：已停用组[更新提示/青少年模式/全屏广告-弹窗广告 等17组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["更新提示","青少年模式","全屏广告-弹窗广告","权限提示-通知权限","局部广告-悬浮广告","评价提示","功能类-自动[展开]书籍简介","功能类-自动[收起]书架上方推广","功能类-扫描自动确认[登录]","局部广告-…
- [12-24 01:39:46]ℹ️ ✅ 跳过结果确认（com.glodmantis.erp · 开屏广告-全局 · 规则）：目标消失+页面切换 · 9334ms 内取得证据 · E1-9uye0 {"eventId":"E1-9uye0","appId":"com.glodmantis.erp","activityId":"com.glodmantis.erp.main.activity.SplashActivity","groupName":"开屏广告-全局","ruleName":"","evidence"…
- [12-24 01:39:51]ℹ️ 🧱 规则未参与评估（com.jingdong.app.mall）：已停用组[局部广告-购物车页面砸金蛋/局部广告-悬浮广告/权限提示-通知权限 等14组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["局部广告-购物车页面砸金蛋","局部广告-悬浮广告","权限提示-通知权限","全屏广告-弹窗广告","局部广告-横幅广告","功能类-京东账号登录授权","局部广告-支付页面产品推荐","全屏广告-购物车页面支付成功弹窗广告","…
- [12-24 01:39:55]ℹ️ 🧱 规则未参与评估（com.taobao.taobao）：已停用组[全屏广告-弹窗广告/局部广告-横幅广告/局部广告-悬浮广告 等17组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告-弹窗广告","局部广告-横幅广告","局部广告-悬浮广告","权限提示-通知权限","功能类-各级页面添加到首页弹窗","更新提示","功能类-关闭小额免密支付","功能类-将小组件添加到手机桌面","权限提示-悬浮窗权限…
- [12-24 01:40:03]ℹ️ 🧱 规则未参与评估（com.xunmeng.pinduoduo）：已停用组[更新提示/全屏广告-弹窗广告/局部广告-悬浮广告 等26组] · 当前页面(MainFrameActivity)不适用规则 2 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["更新提示","全屏广告-弹窗广告","局部广告-悬浮广告","局部广告-商品详情页视频讲解窗口","功能类-多多视频每日自动签到","功能类-[上滑]继续看视频","功能类-发送图片时自动勾选原图","全屏广告-下单后出现的弹窗",…
- [12-24 01:40:11]ℹ️ ❓ 规则未命中（com.xunmeng.pinduoduo）：120 轮评估未命中 · 组[订阅667·开屏广告 / 本地·全屏广告-弹窗广告（安全版）] · not_matched×119 · query_root_unavailable×1 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.xunmeng.pinduoduo.ui.activity.MainFrameActivity","windowStartMs":1798047603263,"scans":120,"statuses":{"not_matched":119,"query_root_unavaila…
- [12-24 01:40:20]ℹ️ ❓ 规则未命中（com.xunmeng.pinduoduo）：56 轮评估未命中 · 组[订阅667·开屏广告 / 本地·全屏广告-弹窗广告（安全版）] · not_matched×55 · query_child_unavailable×1 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.xunmeng.pinduoduo.ui.activity.MainFrameActivity","windowStartMs":1798047611340,"scans":56,"statuses":{"not_matched":55,"query_child_unavailab…
- [12-24 01:40:48]ℹ️ 🧱 规则未参与评估（tv.danmaku.bili）：已停用组[局部广告-评论区顶部公告横幅/分段广告-动态推荐卡片广告/功能类-自动[展开]视频简介 等35组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["局部广告-评论区顶部公告横幅","分段广告-动态推荐卡片广告","功能类-自动[展开]视频简介","功能类-自动[关闭]弹幕","更新提示","局部广告-视频页广告","局部广告-直播间悬浮窗广告","权限提示-通知权限","分段广…
- [12-24 01:41:04]ℹ️ 🧱 规则未参与评估（com.ss.android.ugc.aweme）：已停用组[局部广告/更新提示-关闭更新弹窗/功能类-自动[查看原图] 等30组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["局部广告","更新提示-关闭更新弹窗","功能类-自动[查看原图]","权限提示-通知权限","功能类-自动勾选原图","其他-休息提醒","全屏广告-小组件弹窗","全屏广告","权限提示-录音权限","权限提示-通讯录权限","…
- [12-24 01:41:13]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme）：134 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×133 · node_unavailable×1 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.main.MainActivity","windowStartMs":1798047664799,"scans":134,"statuses":{"not_matched":133,"node_unavailable":1},"groups…
- [12-24 01:41:14]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 01:42:14]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 01:42:16]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme）：5 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.main.MainActivity","windowStartMs":1798047673121,"scans":5,"statuses":{"not_matched":5},"groups":["订阅667·开屏广告"],"sampleR…
- [12-24 01:42:26]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme）：223 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×223 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.main.MainActivity","windowStartMs":1798047736313,"scans":223,"statuses":{"not_matched":223},"groups":["订阅667·开屏广告"],"sam…
- [12-24 01:43:15]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 01:44:15]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 01:45:16]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 01:46:16]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 01:47:17]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 01:47:22]ℹ️ 🧱 规则未参与评估（com.coolapk.market）：已停用组[分段广告-信息流广告/更新提示/权限提示-通知权限 等7组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-信息流广告","更新提示","权限提示-通知权限","局部广告-[大家还下载了]应用推荐","局部广告-信息流广告","功能类-自动保存原图","功能类-消息已读自动[确定]"],"versionFilteredRules…
- [12-24 01:47:31]ℹ️ ❓ 规则未命中（com.coolapk.market）：184 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×184 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.coolapk.market.view.main.MainActivity","windowStartMs":1798048042879,"scans":184,"statuses":{"not_matched":184},"groups":["订阅667·开屏广告"],"samp…
- [12-24 01:47:32]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.coolapk.market）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 01:47:41]ℹ️ ❓ 规则未命中（com.coolapk.market）：12 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×12 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.coolapk.market.view.search.SuperSearchActivity","windowStartMs":1798048051048,"scans":12,"statuses":{"not_matched":12},"groups":["订阅667·开屏广告"…
- [12-24 01:47:50]ℹ️ ❓ 规则未命中（com.coolapk.market）：31 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×31 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.coolapk.market.view.search.SuperSearchActivity","windowStartMs":1798048061657,"scans":31,"statuses":{"not_matched":31},"groups":["订阅667·开屏广告"…
- [12-24 01:48:00]ℹ️ 🧭 应用暂无规则（mark.via）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-24 01:48:00]ℹ️ 🧱 规则未参与评估（mark.via）：已停用组[功能类-自动[确认]下载/功能类-长按图片后自动[下载]] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动[确认]下载","功能类-长按图片后自动[下载]"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-24 01:49:17]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 01:50:24]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 01:51:25]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 01:52:16]ℹ️ 🧱 规则未参与评估（com.tencent.mm）：已停用组[分段广告-朋友圈广告/功能类-微信设备快捷登录/功能类-自动授权登录 等45组] · 当前页面(LauncherUI)不适用规则 17 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-朋友圈广告","功能类-微信设备快捷登录","功能类-自动授权登录","功能类-微信读书网页版扫码登录自动授权","功能类-自动领取红包","功能类-自动[关闭]已抢完的红包","功能类-自动[选中]发送原图","功能类-…
- [12-24 01:52:24]ℹ️ 🧱 规则未参与评估（com.ss.android.ugc.aweme）：已停用组[局部广告/更新提示-关闭更新弹窗/功能类-自动[查看原图] 等30组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["局部广告","更新提示-关闭更新弹窗","功能类-自动[查看原图]","权限提示-通知权限","功能类-自动勾选原图","其他-休息提醒","全屏广告-小组件弹窗","全屏广告","权限提示-录音权限","权限提示-通讯录权限","…
- [12-24 02:03:02]ℹ️ 🧱 规则未参与评估（com.ss.android.ugc.aweme）：已停用组[局部广告/更新提示-关闭更新弹窗/功能类-自动[查看原图] 等30组] · 当前页面(SearchResultActivity)不适用规则 1 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["局部广告","更新提示-关闭更新弹窗","功能类-自动[查看原图]","权限提示-通知权限","功能类-自动勾选原图","其他-休息提醒","全屏广告-小组件弹窗","全屏广告","权限提示-录音权限","权限提示-通讯录权限","…
- [12-24 02:03:34]ℹ️ 🧱 规则未参与评估（com.coolapk.market）：已停用组[分段广告-信息流广告/更新提示/权限提示-通知权限 等7组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-信息流广告","更新提示","权限提示-通知权限","局部广告-[大家还下载了]应用推荐","局部广告-信息流广告","功能类-自动保存原图","功能类-消息已读自动[确定]"],"versionFilteredRules…
- [12-24 02:03:42]ℹ️ ❓ 规则未命中（com.coolapk.market）：252 轮评估未命中（节流汇总：2 窗口同款 · 自 1798048070346） · 组[订阅667·开屏广告] · not_matched×248 · node_unavailable×4 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.coolapk.market.view.search.SuperSearchResultActivity","windowStartMs":1798048070346,"scans":252,"statuses":{"not_matched":248,"node_unavailab…
- [12-24 02:03:44]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.coolapk.market）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 02:04:27]ℹ️ 🧭 应用暂无规则（mark.via）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-24 02:04:27]ℹ️ 🧱 规则未参与评估（mark.via）：已停用组[功能类-自动[确认]下载/功能类-长按图片后自动[下载]] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动[确认]下载","功能类-长按图片后自动[下载]"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-24 02:06:00]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 02:06:21]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme）：586 轮评估未命中（节流汇总：11 窗口同款 · 自 1798047746017） · 组[订阅667·开屏广告] · not_matched×586 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.main.MainActivity","windowStartMs":1798047746017,"scans":586,"statuses":{"not_matched":586},"groups":["订阅667·开屏广告"],"sam…
- [12-24 02:06:30]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme）：151 轮评估未命中（节流汇总：1 窗口同款 · 自 1798049181716） · 组[订阅667·开屏广告] · not_matched×150 · node_unavailable×1 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.detail.ultra.ui.UltraDetailActivity","windowStartMs":1798049181716,"scans":151,"statuses":{"not_matched":150,"node_unava…
- [12-24 02:06:42]ℹ️ ❓ 规则未命中（com.qidian.QDReader）：54 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×54 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.qidian.QDReader.ui.activity.SplashActivity","windowStartMs":1798047586062,"scans":54,"statuses":{"not_matched":54},"groups":["订阅667·开屏广告"],"s…
- [12-24 02:06:42]ℹ️ ❓ 规则未命中（com.jingdong.app.mall）：11 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×11 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.jingdong.app.mall.MainFrameActivity","windowStartMs":1798047591308,"scans":11,"statuses":{"not_matched":11},"groups":["订阅667·开屏广告"],"sampleRu…
- [12-24 02:06:42]ℹ️ ❓ 规则未命中（com.taobao.taobao）：78 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×78 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.taobao.tao.welcome.Welcome","windowStartMs":1798047595834,"scans":78,"statuses":{"not_matched":78},"groups":["订阅667·开屏广告"],"sampleRule":"规则0"…
- [12-24 02:06:42]ℹ️ ❓ 规则未命中（com.xunmeng.pinduoduo）：34 轮评估未命中 · 组[订阅667·开屏广告 / 本地·全屏广告-弹窗广告（安全版）] · MatchTimeout×17 · query_root_unavailable×1 · node_unavailable×1 · not_matched×15 ——上传日志可帮我们补规则 {"activityId":"com.xunmeng.pinduoduo.ui.activity.MainFrameActivity","windowStartMs":1798047620354,"scans":34,"statuses":{"MatchTimeout":17,"query_root_unavailab…
- [12-24 02:06:42]ℹ️ ❓ 规则未命中（tv.danmaku.bili）：100 轮评估未命中 · 组[订阅667·开屏广告 / 订阅667·青少年模式-全局] · not_matched×100 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"tv.danmaku.bili.MainActivityV2","windowStartMs":1798047648865,"scans":100,"statuses":{"not_matched":100},"groups":["订阅667·开屏广告","订阅667·青少年模式-全局"]…
- [12-24 02:06:42]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme）：7 轮评估未命中（节流汇总：1 窗口同款 · 自 1798049190171） · 组[订阅667·开屏广告] · not_matched×7 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.detail.ultra.ui.UltraDetailActivity","windowStartMs":1798049190171,"scans":7,"statuses":{"not_matched":7},"groups":["订阅6…
- [12-24 02:06:42]ℹ️ ❓ 规则未命中（com.coolapk.market）：260 轮评估未命中（节流汇总：4 窗口同款 · 自 1798049022854） · 组[订阅667·开屏广告] · not_matched×260 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.coolapk.market.view.search.SuperSearchActivity","windowStartMs":1798049022854,"scans":260,"statuses":{"not_matched":260},"groups":["订阅667·开屏广…

## 4. 异常与失败
- [12-24 01:36:42] 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := false，与首页「暂停防护」按钮语义一致）
- [12-24 01:37:18] 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := true，与首页「暂停防护」按钮语义一致）
- 上次崩溃堆栈: 无

## 5. 统计摘要
- 详细窗口(120 条内): 执行动作 1 · 动作失败 0 · 匹配未命中汇总 18 · 记录共 70 条
- 失败原因链: 规则未参与评估 16 · 点击后广告疑似仍在 0 · 引擎闸门拦截 14
- 跳过结果链: 已确认广告消失 1 · 结果未确认 0（eventId 关联动作行）
- 匹配性能窗口(最近样本): 事件→动作 7/7(n=1) · 事件→首扫 14/801(n=64) · 动作API耗时 48/48(n=1)（p50/p95, ms）
- 检出通道窗口: 命中 n=1〔root 1〕｜地板补偿派发 1609 次
- 应用触发榜: 移动金螳螂(com.glodmantis.erp) 1 次（动作执行口径，非确认跳过）

## 6. 日志说明
- 采集范围: 详细引擎日志表(上限 1200 条,本次取最近 120 条) + 触发记录表(上限 500 条,本次取 30 条) + 崩溃存档(≤20 份,非删除式读取)
- 统计口径: 「进程本次启动」计数为本次进程生命周期累计;「窗口」指本次上传所取日志条数范围;能耗口径与 7.15.14 一致(系数估算,非实测)
- 失败诊断链: 规则未参与评估(停用/不兼容/版本门槛/页面不适用) · 规则未命中(含首个未命中样本) · 动作失败(细分节点不可见/拒绝点击/手势缺失) · 点击后广告疑似仍在(代理信号) · 引擎闸门拦截
- 跳过结果状态机(v8.1.1): 动作成功后 8s 观察窗内——同规则不再命中或页面切换 → splash_dismissed；无后续证据 → result_unknown；同规则再次命中 → action_no_effect 链。同一 eventId 贯穿动作行与结果行
- 性能口径: p50/p95 为最近 64 个样本的分布，事件→动作为「事件到达→动作完成」粗口径（含排队），扫描→命中为单轮扫描内首个命中耗时
- 口径说明(v8.1.8): 「执行动作/触发/累计触发」= 动作执行成功，不等于广告确认消失；只有「已确认广告消失」才是确认口径（动作行与结果行经 eventId 关联）
- 脱敏说明: 手机号/身份证/邮箱/IPv4 在提交前后双层脱敏;屏幕内容不会上传;订阅与规则数据仅含包名/类名/选择器文本
