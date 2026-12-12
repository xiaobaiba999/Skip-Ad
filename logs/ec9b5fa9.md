<!-- skip-ad-record:{"schema":2,"type":"engine-log","device":"ec9b5fa9","model":"OPPO PMG110","android":"17","sdk":37,"ver":"2.1.32","code":96300,"ch":"72小时自动","at":"2026-12-12T10:22:40Z"} -->

## 0. 批次历史（本设备上传事务日志，最近 1 次）
| 时间 | 版本 | 动作 | 确认消失 | 未命中 | 失败 |
|---|---|---|---|---|---|
| 2026-12-12 18:22 | v2.1.32 | 5 | 1 | 17 | 0 |

## 1. 基本环境
- 应用: 开屏卫士 v2.1.32 (96300) · 通道 gkd
- 设备: OPPO PMG110 (OP61E5L1), Android 17 (SDK 37)
- 上传设备号: ec9b5fa9（安装内稳定随机标识，用于日志归并关联，非硬件标识）
- 引擎状态: 无障碍服务运行中
- 上传时前台应用: 
- 进程本次启动: 无障碍事件 3171 · 规则扫描 262 · 拦截总数(累计) 6
- 上传通道: 72小时自动
- 能耗估算: 885 µWh（事件 3171×0.22 + 扫描 262×0.72，系数估算非实测）

## 2. 最新触发记录（最多 30 条）
- [12-12 17:13:23] ⚡ 执行动作（游戏中心 · 开屏广告-全局 · 规则）：clickCenter · 成功 {"kind":"action_performed","message":"⚡ 执行动作（游戏中心 · 开屏广告-全局 · 规则）：clickCenter · 成功","actionType":"clickCenter","result":true,"durationMs":106,"subsId":667,"subs… · ❔结果未确认
- [12-12 17:13:22] ⚡ 执行动作（游戏中心 · 开屏广告-全局 · 规则）：clickCenter · 成功 {"kind":"action_performed","message":"⚡ 执行动作（游戏中心 · 开屏广告-全局 · 规则）：clickCenter · 成功","actionType":"clickCenter","result":true,"durationMs":103,"subsId":667,"subs… · ❔结果未确认
- [12-12 17:13:17] ⚡ 执行动作（游戏中心 · 开屏广告-全局 · 规则）：clickCenter · 成功 {"kind":"action_performed","message":"⚡ 执行动作（游戏中心 · 开屏广告-全局 · 规则）：clickCenter · 成功","actionType":"clickCenter","result":true,"durationMs":116,"subsId":667,"subs… · 🔁点击后广告疑似仍在
- [12-12 16:33:29] ⚡ 执行动作（优酷视频 · 青少年模式-全局 · 规则）：clickNode · 成功 {"kind":"action_performed","message":"⚡ 执行动作（优酷视频 · 青少年模式-全局 · 规则）：clickNode · 成功","actionType":"clickNode","result":true,"durationMs":22,"subsId":667,"subsVers… · 🔁点击后广告疑似仍在
- [12-12 16:32:50] ⚡ 执行动作（哔哩哔哩 · 开屏广告 · 规则）：clickNode · 成功 {"kind":"action_performed","message":"⚡ 执行动作（哔哩哔哩 · 开屏广告 · 规则）：clickNode · 成功","actionType":"clickNode","result":true,"durationMs":10,"subsId":667,"subsVersion"… · 🔁点击后广告疑似仍在

## 3. 详细执行记录（引擎日志最近 120 条，时间正序；表内保留最近 1200 条）
- [12-12 16:27:37]ℹ️ 🧱 规则未参与评估（com.oplus.appdetail）：已停用组[功能类-自动安装应用/功能类-安装中高风险应用/功能类-自动安装应用] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动安装应用","功能类-安装中高风险应用","功能类-自动安装应用"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-12 16:28:13]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-12 16:28:13]ℹ️ 🧩 本地订阅已自动启用（官方补充规则与自定义规则的载体——修复 v2.1.1 起默认关闭从未生效的缺陷）
- [12-12 16:28:13]ℹ️ 🧹 已自动移除内嵌订阅 #233（订阅择优收敛：该源约两个月未更新且日志实证评估负载最高、跳过产出最低，v8.1.8 起卫士最多保留两个订阅源。如仍需要可在订阅页手动重新添加）
- [12-12 16:28:13]ℹ️ 🧹 已自动移除内嵌订阅 #86（订阅择优收敛：该源约两个月未更新且日志实证评估负载最高、跳过产出最低，v8.1.8 起卫士最多保留两个订阅源。如仍需要可在订阅页手动重新添加）
- [12-12 16:28:13]ℹ️ 🧭 内嵌订阅更新通道迁移（id=667）：历史通道在大陆部分运营商网络不可达（订阅更新失败多设备实测），已切换至大陆可达通道——下次订阅更新生效
- [12-12 16:28:13]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-12 16:28:13]ℹ️ 📦 厂商预装应用补充规则已合入本地订阅（批次 v6）：新增 9 款：com.hihonor.cloudmusic、com.hihonor.youku.video、com.hihonor.health、cn.longniu.pages、com.chuange.youjia、com.yxl.medicinemanager、com.zhaopin.social、com.douban.frodo、com
- [12-12 16:28:13]ℹ️ 🛡️ 豆瓣开屏误触治理（#2237）：上游订阅坐标点击组已默认停用，官方安全规则（文本/控件面，无坐标）已合入本地订阅——需要坐标兜底可在订阅页按应用重开
- [12-12 16:28:13]ℹ️ 🛡️ 微信朋友圈误触治理（#2302）：上游订阅朋友圈规则组已默认停用（头像启发式坐标 + 任意页返回键 = 误触源），官方精准版已合入本地订阅（默认关：文字/结构点击 + 隐藏广告标记坐标限 3 次 + 返回键只救广告落地页）——需要朋友圈广告跳过的请在订阅页开启官方组
- [12-12 16:28:23]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-12 16:28:25]ℹ️ 🧭 应用暂无规则（com.oplus.battery）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-12 16:28:28]ℹ️ 🧭 应用暂无规则（com.coloros.assistantscreen）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-12 16:28:32]ℹ️ 🧱 规则未参与评估（com.netease.cloudmusic）：已停用组[分段广告-卡片广告/局部广告-卡片广告/全屏广告-弹窗广告 等10组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-卡片广告","局部广告-卡片广告","全屏广告-弹窗广告","全屏广告-VIP弹窗","更新提示","功能类-扫码后自动点击[授权登录]","分段广告-搜索页广告","其他-分享时[取消勾选]得现金","功能类-自动领取V…
- [12-12 16:28:33]⚠️ ⚠️ 订阅更新失败（id=667）：SubscriptionUpdateUrlRequestFailed
- [12-12 16:29:38]ℹ️ 🧱 规则未参与评估（com.xunmeng.pinduoduo）：已停用组[更新提示/全屏广告-弹窗广告/局部广告-悬浮广告 等26组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["更新提示","全屏广告-弹窗广告","局部广告-悬浮广告","局部广告-商品详情页视频讲解窗口","功能类-多多视频每日自动签到","功能类-[上滑]继续看视频","功能类-发送图片时自动勾选原图","全屏广告-下单后出现的弹窗",…
- [12-12 16:29:42]ℹ️ 🧱 规则未参与评估（com.taobao.taobao）：已停用组[全屏广告-弹窗广告/局部广告-横幅广告/局部广告-悬浮广告 等17组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告-弹窗广告","局部广告-横幅广告","局部广告-悬浮广告","权限提示-通知权限","功能类-各级页面添加到首页弹窗","更新提示","功能类-关闭小额免密支付","功能类-将小组件添加到手机桌面","权限提示-悬浮窗权限…
- [12-12 16:29:45]ℹ️ 🧱 规则未参与评估（com.jingdong.app.mall）：已停用组[局部广告-购物车页面砸金蛋/局部广告-悬浮广告/权限提示-通知权限 等14组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["局部广告-购物车页面砸金蛋","局部广告-悬浮广告","权限提示-通知权限","全屏广告-弹窗广告","局部广告-横幅广告","功能类-京东账号登录授权","局部广告-支付页面产品推荐","全屏广告-购物车页面支付成功弹窗广告","…
- [12-12 16:30:13]ℹ️ ❓ 规则未命中（com.oplus.member）：134 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×120 · node_unavailable×14 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.platform.usercenter.vip.ui.splash.VipMainActivity","windowStartMs":1797064205149,"scans":134,"statuses":{"not_matched":120,"node_unavailable"…
- [12-12 16:30:45]ℹ️ 🧭 应用暂无规则（com.oplus.securitypermission）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-12 16:31:56]⚠️ ⚠️ 订阅更新失败（id=667）：SubscriptionUpdateUrlRequestFailed
- [12-12 16:31:58]ℹ️ ⚙️ 后台隐藏 → 开
- [12-12 16:32:27]ℹ️ ⚙️ 触发提示小气泡 → 开
- [12-12 16:32:44]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-12 16:32:50]ℹ️ 🧱 规则未参与评估（tv.danmaku.bili）：已停用组[局部广告-评论区顶部公告横幅/分段广告-动态推荐卡片广告/功能类-自动[展开]视频简介 等35组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["局部广告-评论区顶部公告横幅","分段广告-动态推荐卡片广告","功能类-自动[展开]视频简介","功能类-自动[关闭]弹幕","更新提示","局部广告-视频页广告","局部广告-直播间悬浮窗广告","权限提示-通知权限","分段广…
- [12-12 16:32:50]ℹ️ ⚡ 执行动作（哔哩哔哩 · 开屏广告 · 规则）：clickNode · 成功 {"kind":"action_performed","message":"⚡ 执行动作（哔哩哔哩 · 开屏广告 · 规则）：clickNode · 成功","actionType":"clickNode","result":true,"durationMs":10,"subsId":667,"subsVersion"…
- [12-12 16:32:50]⚠️ 🔁 点击后广告疑似仍在（tv.danmaku.bili · 开屏广告 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E1-3tvxb ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-12 16:32:55]ℹ️ ❓ 规则未命中（com.netease.cloudmusic）：4 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×4 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.netease.cloudmusic.activity.MainActivity","windowStartMs":1797064113008,"scans":4,"statuses":{"not_matched":4},"groups":["订阅667·开屏广告"],"sampl…
- [12-12 16:33:00]ℹ️ ✅ 跳过结果确认（tv.danmaku.bili · 开屏广告 · 规则）：目标消失(同页规则不再命中) · 9363ms 内取得证据 · E1-3tvxb {"eventId":"E1-3tvxb","appId":"tv.danmaku.bili","activityId":"tv.danmaku.bili.MainActivityV2","groupName":"开屏广告","ruleName":"","evidence":"目标消失(同页规则不再命中)","succ…
- [12-12 16:33:10]ℹ️ ❓ 规则未命中（com.taobao.taobao）：22 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×22 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.taobao.tao.welcome.Welcome","windowStartMs":1797064182025,"scans":22,"statuses":{"not_matched":22},"groups":["订阅667·开屏广告"],"sampleRule":"规则0"…
- [12-12 16:33:14]ℹ️ 🧱 规则未参与评估（cn.TuHu.android）：已停用组[全屏广告-弹窗广告/权限提示-通知权限] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告-弹窗广告","权限提示-通知权限"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-12 16:33:24]ℹ️ 🧱 规则未参与评估（com.youku.phone）：已停用组[全屏广告-视频推荐弹窗/全屏广告-视频播放时的广告/局部广告-卡片广告 等4组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告-视频推荐弹窗","全屏广告-视频播放时的广告","局部广告-卡片广告","分段广告-首页卡片广告"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-12 16:33:29]ℹ️ ⚡ 执行动作（优酷视频 · 青少年模式-全局 · 规则）：clickNode · 成功 {"kind":"action_performed","message":"⚡ 执行动作（优酷视频 · 青少年模式-全局 · 规则）：clickNode · 成功","actionType":"clickNode","result":true,"durationMs":22,"subsId":667,"subsVers…
- [12-12 16:33:29]⚠️ 🔁 点击后广告疑似仍在（com.youku.phone · 青少年模式-全局 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E2-3uplz ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-12 16:33:37]ℹ️ 🧱 规则未参与评估（com.phoenix.read）：已停用组[功能类-[上滑]继续看短剧/权限提示-通知权限] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-[上滑]继续看短剧","权限提示-通知权限"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-12 16:33:37]ℹ️ ❔ 跳过结果未确认（com.youku.phone · 青少年模式-全局 · 规则）：观察窗内无后续评估证据（页面可能已切换但无规则活动）· E2-3uplz {"eventId":"E2-3uplz","appId":"com.youku.phone","activityId":"com.youku.kuflix.RootPageActivity","groupName":"青少年模式-全局","ruleName":"","evidence":"none","success…
- [12-12 16:33:43]ℹ️ ❓ 规则未命中（cn.TuHu.android）：53 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · query_child_unavailable×4 · not_matched×49 · 样本[规则2] ——上传日志可帮我们补规则 {"activityId":"cn.TuHu.Activity.tuhutab.TuHuTabActivity","windowStartMs":1797064395428,"scans":53,"statuses":{"query_child_unavailable":4,"not_matched":49},"gro…
- [12-12 16:34:08]ℹ️ ⚙️ 跳过触发提示 → 关
- [12-12 16:34:19]ℹ️ ⚙️ 触发提示小气泡 → 关
- [12-12 16:34:24]ℹ️ ⚙️ 触发提示文案 → 开屏卫士
- [12-12 16:41:23]ℹ️ 🧭 应用暂无规则（com.heytap.speechassist）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-12 16:43:00]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-12 16:43:18]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-12 16:45:50]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-12 16:45:50]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-12 16:45:56]⚠️ ⚠️ 无障碍服务已断开（系统回收/手动关闭）
- [12-12 16:45:57]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-12 16:46:30]ℹ️ 🧱 规则未参与评估（tv.danmaku.bili）：已停用组[局部广告-评论区顶部公告横幅/分段广告-动态推荐卡片广告/功能类-自动[展开]视频简介 等35组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["局部广告-评论区顶部公告横幅","分段广告-动态推荐卡片广告","功能类-自动[展开]视频简介","功能类-自动[关闭]弹幕","更新提示","局部广告-视频页广告","局部广告-直播间悬浮窗广告","权限提示-通知权限","分段广…
- [12-12 16:46:39]ℹ️ 🧭 应用暂无规则（com.heytap.speechassist）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-12 16:47:32]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-12 16:47:59]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-12 16:48:03]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-12 16:49:44]ℹ️ 🧭 应用暂无规则（com.heytap.speechassist）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-12 16:50:24]ℹ️ 🧭 应用暂无规则（com.coloros.assistantscreen）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-12 16:50:29]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-12 17:12:36]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-12 17:12:42]ℹ️ 🧱 规则未参与评估（com.taobao.taobao）：已停用组[全屏广告-弹窗广告/局部广告-横幅广告/局部广告-悬浮广告 等17组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告-弹窗广告","局部广告-横幅广告","局部广告-悬浮广告","权限提示-通知权限","功能类-各级页面添加到首页弹窗","更新提示","功能类-关闭小额免密支付","功能类-将小组件添加到手机桌面","权限提示-悬浮窗权限…
- [12-12 17:12:51]ℹ️ ❓ 规则未命中（com.taobao.taobao）：22 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×20 · node_unavailable×2 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.alibaba.android.ultron.vfw.weex2.highPerformance.widget.UltronTradeHybridActivity","windowStartMs":1797066762663,"scans":22,"statuses":{"not_…
- [12-12 17:12:54]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.taobao.taobao）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 17:13:07]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-12 17:13:17]ℹ️ ⚡ 执行动作（游戏中心 · 开屏广告-全局 · 规则）：clickCenter · 成功 {"kind":"action_performed","message":"⚡ 执行动作（游戏中心 · 开屏广告-全局 · 规则）：clickCenter · 成功","actionType":"clickCenter","result":true,"durationMs":116,"subsId":667,"subs…
- [12-12 17:13:17]⚠️ 🔁 点击后广告疑似仍在（com.nearme.gamecenter · 开屏广告-全局 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E1-59wf7 ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-12 17:13:22]ℹ️ ⚡ 执行动作（游戏中心 · 开屏广告-全局 · 规则）：clickCenter · 成功 {"kind":"action_performed","message":"⚡ 执行动作（游戏中心 · 开屏广告-全局 · 规则）：clickCenter · 成功","actionType":"clickCenter","result":true,"durationMs":103,"subsId":667,"subs…
- [12-12 17:13:23]ℹ️ ⚡ 执行动作（游戏中心 · 开屏广告-全局 · 规则）：clickCenter · 成功 {"kind":"action_performed","message":"⚡ 执行动作（游戏中心 · 开屏广告-全局 · 规则）：clickCenter · 成功","actionType":"clickCenter","result":true,"durationMs":106,"subsId":667,"subs…
- [12-12 17:14:18]ℹ️ 🧭 应用暂无规则（com.coloros.assistantscreen）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-12 17:15:28]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-12 17:21:06]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-12 17:21:42]ℹ️ 🧭 应用暂无规则（com.heytap.opluscarlink）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-12 17:23:06]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-12 17:23:33]ℹ️ 🧭 应用暂无规则（com.google.android.youtube）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-12 17:23:33]ℹ️ 🧱 规则未参与评估（com.google.android.youtube）：已停用组[全屏广告-视频播放-跳过广告/全屏广告-视频播放-赞助商广告/全屏广告-会员广告 等16组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告-视频播放-跳过广告","全屏广告-视频播放-赞助商广告","全屏广告-会员广告","权限提示-通知权限","功能类-自动翻译评论","其他-关闭播放器无障碍辅助弹窗","功能类-关闭视频播放结束后的推荐视频","局部广告"…
- [12-12 17:23:42]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-12 17:23:59]ℹ️ ❔ 跳过结果未确认（com.nearme.gamecenter · 开屏广告-全局 · 规则）：观察窗内无后续评估证据（页面可能已切换但无规则活动）· E3-5a12v {"eventId":"E3-5a12v","appId":"com.nearme.gamecenter","activityId":"com.heytap.cdo.client.ui.activity.MainTabPageActivity","groupName":"开屏广告-全局","ruleName":"","…
- [12-12 17:24:08]ℹ️ ❓ 规则未命中（app.hiddify.com）：145 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×125 · node_unavailable×20 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.hiddify.hiddify.MainActivity","windowStartMs":1797067439996,"scans":145,"statuses":{"not_matched":125,"node_unavailable":20},"groups":["订阅667…
- [12-12 17:24:17]ℹ️ 🧱 规则未参与评估（com.follow.clash）：已停用组[功能类-节点自动测延迟] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-节点自动测延迟"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-12 17:24:19]ℹ️ 🧭 应用暂无规则（com.coloros.assistantscreen）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-12 17:26:03]⚠️ ⚠️ 无障碍服务已断开（系统回收/手动关闭）
- [12-12 17:27:03]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-12 17:27:11]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-12 17:27:27]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-12 17:27:29]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-12 17:29:55]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-12 17:29:55]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-12 17:30:08]ℹ️ 🧭 应用暂无规则（com.oplus.securitypermission）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-12 17:30:50]ℹ️ 🧭 应用暂无规则（com.coloros.assistantscreen）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-12 17:31:34]ℹ️ 🧭 应用暂无规则（com.oplus.battery）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-12 17:32:05]ℹ️ 🧭 应用暂无规则（com.nearme.instant.platform）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-12 17:32:08]ℹ️ 🧭 应用暂无规则（com.oplus.multiapp）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-12 17:35:00]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-12 17:35:49]ℹ️ ❓ 规则未命中（com.jscz.pure）：239 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×232 · query_child_unavailable×2 · node_unavailable×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.jscz.pure.MainActivity","windowStartMs":1797068141787,"scans":239,"statuses":{"not_matched":232,"query_child_unavailable":2,"node_unavailable…
- [12-12 17:35:51]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.jscz.pure）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 17:36:51]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.jscz.pure）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 17:38:32]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.jscz.pure）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 17:40:22]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.jscz.pure）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 17:40:48]ℹ️ ❓ 规则未命中（com.heytap.browser）：151 轮评估未命中 · 组[订阅667·开屏广告-全局] · not_matched×148 · node_unavailable×3 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.heytap.browser.webdetails.third.light.WeatherDetailsActivity","windowStartMs":1797068125522,"scans":151,"statuses":{"not_matched":148,"node_u…
- [12-12 17:40:56]ℹ️ ❓ 规则未命中（com.heytap.browser）：111 轮评估未命中 · 组[订阅667·开屏广告-全局] · not_matched×104 · node_unavailable×6 · query_child_unavailable×1 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.android.browser.BrowserActivity","windowStartMs":1797068448471,"scans":111,"statuses":{"not_matched":104,"node_unavailable":6,"query_child_un…
- [12-12 17:40:57]ℹ️ 🧭 应用暂无规则（com.coloros.assistantscreen）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-12 17:41:00]ℹ️ ❓ 规则未命中（com.jscz.pure）：43 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×38 · MatchTimeout×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.jscz.pure.MainActivity","windowStartMs":1797068149811,"scans":43,"statuses":{"not_matched":38,"MatchTimeout":5},"groups":["订阅667·开屏广告-全局","订阅…
- [12-12 17:46:22]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-12 17:46:23]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-12 17:50:04]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-12 18:01:29]ℹ️ 🧭 应用暂无规则（com.coloros.assistantscreen）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-12 18:01:42]ℹ️ 🧱 规则未参与评估（com.byd.aeri.caranywhere）：已停用组[更新提示] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["更新提示"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-12 18:01:50]ℹ️ ❓ 规则未命中（com.byd.aeri.caranywhere）：87 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·青少年模式-全局] · not_matched×74 · node_unavailable×13 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.byd.aeri.splash.module_splash.activity.LaunchActivity","windowStartMs":1797069702628,"scans":87,"statuses":{"not_matched":74,"node_unavailabl…
- [12-12 18:01:52]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.byd.aeri.caranywhere）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 18:02:23]ℹ️ 🧱 规则未参与评估（com.tencent.mm）：已停用组[分段广告-朋友圈广告/分段广告-朋友圈广告/功能类-微信设备快捷登录 等46组] · 当前页面(LauncherUI)不适用规则 2 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-朋友圈广告","分段广告-朋友圈广告","功能类-微信设备快捷登录","功能类-自动授权登录","功能类-微信读书网页版扫码登录自动授权","功能类-自动领取红包","功能类-自动[关闭]已抢完的红包","功能类-自动[选…
- [12-12 18:02:31]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-12 18:02:41]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-12 18:03:48]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-12 18:18:01]ℹ️ 🧭 应用暂无规则（com.coloros.assistantscreen）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-12 18:18:10]ℹ️ 🧭 应用暂无规则（com.coloros.phonemanager）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-12 18:18:11]ℹ️ 🧱 规则未参与评估（com.coloros.phonemanager）：已停用组[更新提示/局部广告-卡片广告/其他-风险应用提示] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["更新提示","局部广告-卡片广告","其他-风险应用提示"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-12 18:18:45]ℹ️ 🧭 应用暂无规则（com.oplus.games）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-12 18:18:55]ℹ️ ❓ 规则未命中（com.tencent.tmgp.pubgmhd）：225 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×210 · node_unavailable×15 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.epicgames.ue4.SplashActivity","windowStartMs":1797070727159,"scans":225,"statuses":{"not_matched":210,"node_unavailable":15},"groups":["订阅667…
- [12-12 18:20:45]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.tmgp.pubgmhd）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 18:22:40]ℹ️ ❓ 规则未命中（com.heytap.browser）：4 轮评估未命中 · 组[订阅667·开屏广告-全局] · not_matched×4 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.android.browser.BrowserActivity","windowStartMs":1797068456584,"scans":4,"statuses":{"not_matched":4},"groups":["订阅667·开屏广告-全局"],"sampleRule"…
- [12-12 18:22:40]ℹ️ ❓ 规则未命中（com.jscz.pure）：25 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×25 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.jscz.pure.ShareHubActivity","windowStartMs":1797068460130,"scans":25,"statuses":{"not_matched":25},"groups":["订阅667·开屏广告-全局","订阅667·更新提示-全局",…
- [12-12 18:22:40]ℹ️ ❓ 规则未命中（com.byd.aeri.caranywhere）：24 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·青少年模式-全局] · query_child_unavailable×2 · not_matched×18 · MatchTimeout×4 · 样本[规则2] ——上传日志可帮我们补规则 {"activityId":"com.byd.aeri.splash.module_splash.activity.TabManager","windowStartMs":1797069710932,"scans":24,"statuses":{"query_child_unavailable":2,"not_matc…
- [12-12 18:22:40]ℹ️ ❓ 规则未命中（cn.ninebot.ninebot）：68 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · query_child_unavailable×2 · not_matched×61 · node_unavailable×5 · 样本[规则2] ——上传日志可帮我们补规则 {"activityId":"cn.ninebot.ninebot.mainshell.SplashActivity","windowStartMs":1797069773367,"scans":68,"statuses":{"query_child_unavailable":2,"not_matched":61,"n…
- [12-12 18:22:40]ℹ️ ❓ 规则未命中（com.tencent.tmgp.pubgmhd）：30 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×20 · node_unavailable×5 · MatchTimeout×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.epicgames.ue4.GameActivity","windowStartMs":1797070735463,"scans":30,"statuses":{"not_matched":20,"node_unavailable":5,"MatchTimeout":5},"gro…

## 4. 异常与失败
- [12-12 16:28:33] ⚠️ 订阅更新失败（id=667）：SubscriptionUpdateUrlRequestFailed
- [12-12 16:31:56] ⚠️ 订阅更新失败（id=667）：SubscriptionUpdateUrlRequestFailed
- [12-12 16:32:50] 🔁 点击后广告疑似仍在（tv.danmaku.bili · 开屏广告 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E1-3tvxb ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-12 16:33:29] 🔁 点击后广告疑似仍在（com.youku.phone · 青少年模式-全局 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E2-3uplz ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-12 16:45:56] ⚠️ 无障碍服务已断开（系统回收/手动关闭）
- [12-12 17:13:17] 🔁 点击后广告疑似仍在（com.nearme.gamecenter · 开屏广告-全局 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E1-59wf7 ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-12 17:26:03] ⚠️ 无障碍服务已断开（系统回收/手动关闭）
- 上次崩溃堆栈: 无

## 5. 统计摘要
- 详细窗口(120 条内): 执行动作 5 · 动作失败 0 · 匹配未命中汇总 17 · 记录共 120 条
- 失败原因链: 规则未参与评估 29 · 点击后广告疑似仍在 3 · 引擎闸门拦截 16
- 跳过结果链: 已确认广告消失 1 · 结果未确认 2（eventId 关联动作行）
- 应用触发榜: 游戏中心(com.nearme.gamecenter) 3 次（动作执行口径，非确认跳过）
- 应用触发榜: 优酷视频(com.youku.phone) 1 次（动作执行口径，非确认跳过）
- 应用触发榜: 哔哩哔哩(tv.danmaku.bili) 1 次（动作执行口径，非确认跳过）

## 6. 日志说明
- 采集范围: 详细引擎日志表(上限 1200 条,本次取最近 120 条) + 触发记录表(上限 500 条,本次取 30 条) + 崩溃存档(≤20 份,非删除式读取)
- 统计口径: 「进程本次启动」计数为本次进程生命周期累计;「窗口」指本次上传所取日志条数范围;能耗口径与 7.15.14 一致(系数估算,非实测)
- 失败诊断链: 规则未参与评估(停用/不兼容/版本门槛/页面不适用) · 规则未命中(含首个未命中样本) · 动作失败(细分节点不可见/拒绝点击/手势缺失) · 点击后广告疑似仍在(代理信号) · 引擎闸门拦截
- 跳过结果状态机(v8.1.1): 动作成功后 8s