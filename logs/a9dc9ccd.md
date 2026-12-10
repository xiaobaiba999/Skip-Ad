<!-- skip-ad-record:{"schema":2,"type":"engine-log","device":"a9dc9ccd","model":"Xiaomi 2509FPN0BC","android":"17","sdk":37,"ver":"2.1.32","code":96300,"ch":"72小时自动","at":"2026-12-10T13:34:59Z"} -->

## 0. 批次历史（本设备上传事务日志，最近 1 次）
| 时间 | 版本 | 动作 | 确认消失 | 未命中 | 失败 |
|---|---|---|---|---|---|
| 2026-12-10 21:34 | v2.1.32 | 0 | 0 | 17 | 0 |

## 1. 基本环境
- 应用: 开屏卫士 v2.1.32 (96300) · 通道 gkd
- 设备: Xiaomi 2509FPN0BC (popsicle), Android 17 (SDK 37)
- 上传设备号: a9dc9ccd（安装内稳定随机标识，用于日志归并关联，非硬件标识）
- 引擎状态: 无障碍服务运行中
- 上传时前台应用: 
- 进程本次启动: 无障碍事件 1607 · 规则扫描 475 · 拦截总数(累计) 0
- 上传通道: 72小时自动
- 能耗估算: 695 µWh（事件 1607×0.22 + 扫描 475×0.72，系数估算非实测）

## 2. 最新触发记录（最多 30 条）
（暂无触发记录：引擎尚未成功执行任何规则——结合第 3 节匹配未命中汇总可定位原因）

## 3. 详细执行记录（引擎日志最近 120 条，时间正序；表内保留最近 1200 条）
- [12-10 21:04:39]ℹ️ 🧩 内嵌订阅已启用：id667的GKD订阅🚀（id=667 · 1014 款应用）
- [12-10 21:04:39]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-10 21:04:39]ℹ️ 📦 厂商预装应用补充规则已合入本地订阅（批次 v6）：新增 9 款：com.hihonor.cloudmusic、com.hihonor.youku.video、com.hihonor.health、cn.longniu.pages、com.chuange.youjia、com.yxl.medicinemanager、com.zhaopin.social、com.douban.frodo、com
- [12-10 21:04:39]ℹ️ 🛡️ 豆瓣开屏误触治理（#2237）：上游订阅坐标点击组已默认停用，官方安全规则（文本/控件面，无坐标）已合入本地订阅——需要坐标兜底可在订阅页按应用重开
- [12-10 21:04:39]ℹ️ 🛡️ 微信朋友圈误触治理（#2302）：上游订阅朋友圈规则组已默认停用（头像启发式坐标 + 任意页返回键 = 误触源），官方精准版已合入本地订阅（默认关：文字/结构点击 + 隐藏广告标记坐标限 3 次 + 返回键只救广告落地页）——需要朋友圈广告跳过的请在订阅页开启官方组
- [12-10 21:04:41]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-10 21:06:52]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-10 21:06:53]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-10 21:07:00]ℹ️ 🧭 应用暂无规则（com.miui.securitycenter）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-10 21:07:00]ℹ️ 🧱 规则未参与评估（com.miui.securitycenter）：已停用组[功能类-USB安装应用,自动点击[继续安装]/功能类-禁止获取定位/功能类-使用返回退出时直接点击[退出] 等10组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-USB安装应用,自动点击[继续安装]","功能类-禁止获取定位","功能类-使用返回退出时直接点击[退出]","功能类-电量已低于20%","功能类-高敏感权限自动确定","功能类-应用信息页-自启动提示","功能类-自动允…
- [12-10 21:07:13]ℹ️ 🧭 应用暂无规则（li.songe.gkd）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-10 21:07:40]ℹ️ ⚙️ 后台隐藏 → 开
- [12-10 21:07:49]ℹ️ ⚙️ 触发提示小气泡 → 开
- [12-10 21:07:50]ℹ️ ⚙️ 触发提示小气泡 → 关
- [12-10 21:07:51]ℹ️ ⚙️ 触发提示小气泡 → 开
- [12-10 21:08:20]ℹ️ 🧭 应用暂无规则（com.tencent.wetype）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-10 21:09:55]ℹ️ 🧭 应用暂无规则（com.miui.personalassistant）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-10 21:09:55]ℹ️ 🧭 应用暂无规则（com.android.quicksearchbox）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-10 21:10:10]ℹ️ 🧱 规则未参与评估（li.songe.gkd）：已停用组[功能类-删除快照二次提示] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-删除快照二次提示"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-10 21:11:17]ℹ️ 🧭 应用暂无规则（com.android.browser）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-10 21:11:17]ℹ️ 🧱 规则未参与评估（com.android.browser）：已停用组[局部广告-关闭[个性推荐开启提示]/分段广告-主页信息流广告/局部广告-搜索结果页底部必应推荐卡片 等4组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["局部广告-关闭[个性推荐开启提示]","分段广告-主页信息流广告","局部广告-搜索结果页底部必应推荐卡片","分段广告-小说阅读页面广告"],"versionFilteredRules":0,"activityFilteredRu…
- [12-10 21:11:47]ℹ️ 🧭 应用暂无规则（com.github.metacubex.clash.meta）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-10 21:11:47]ℹ️ 🧱 规则未参与评估（com.github.metacubex.clash.meta）：已停用组[功能类-代理页面自动点击延迟测试/功能类-自动[启动]后返回] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-代理页面自动点击延迟测试","功能类-自动[启动]后返回"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-10 21:12:46]ℹ️ ⏸ 防护已暂停（暂停期间不执行点击）
- [12-10 21:12:47]ℹ️ ▶ 防护已恢复（App 内一键）
- [12-10 21:12:50]ℹ️ 🧱 规则未参与评估（com.tencent.mm）：已停用组[分段广告-朋友圈广告/分段广告-朋友圈广告/功能类-微信设备快捷登录 等44组] · 当前页面(LauncherUI)不适用规则 5 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-朋友圈广告","分段广告-朋友圈广告","功能类-微信设备快捷登录","功能类-自动授权登录","功能类-微信读书网页版扫码登录自动授权","功能类-自动领取红包","功能类-自动[关闭]已抢完的红包","功能类-自动查看…
- [12-10 21:12:54]ℹ️ 🧱 规则未参与评估（com.xiaomi.shop）：已停用组[全屏广告-弹窗广告/局部广告-悬浮广告/更新提示 等4组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告-弹窗广告","局部广告-悬浮广告","更新提示","评价提示-客服"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-10 21:13:02]ℹ️ ❓ 规则未命中（com.xiaomi.shop）：126 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·青少年模式-全局] · not_matched×110 · node_unavailable×16 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.xiaomi.shop.activity.MainTabActivity","windowStartMs":1796908374265,"scans":126,"statuses":{"not_matched":110,"node_unavailable":16},"groups"…
- [12-10 21:13:04]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.xiaomi.shop）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-10 21:13:38]ℹ️ ❓ 规则未命中（com.xiaomi.shop）：26 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·青少年模式-全局] · not_matched×22 · MatchTimeout×4 · 样本[规则2] ——上传日志可帮我们补规则 {"activityId":"com.xiaomi.shop2.activity.MainActivity","windowStartMs":1796908382297,"scans":26,"statuses":{"not_matched":22,"MatchTimeout":4},"groups":["订阅667·…
- [12-10 21:13:46]ℹ️ ❓ 规则未命中（com.xiaomi.shop）：170 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·青少年模式-全局] · not_matched×167 · query_child_unavailable×3 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.xiaomi.shop2.activity.MainActivity","windowStartMs":1796908418542,"scans":170,"statuses":{"not_matched":167,"query_child_unavailable":3},"gro…
- [12-10 21:14:05]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.xiaomi.shop）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-10 21:14:12]ℹ️ 🧭 应用暂无规则（com.miui.voiceassist）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-10 21:16:28]ℹ️ ❓ 规则未命中（com.tencent.mm）：20 轮评估未命中 · 组[订阅667·功能类-自动语音转文字] · not_matched×20 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.tencent.mm.ui.LauncherUI","windowStartMs":1796908371274,"scans":20,"statuses":{"not_matched":20},"groups":["订阅667·功能类-自动语音转文字"],"sampleRule":…
- [12-10 21:16:31]ℹ️ 🧱 规则未参与评估（com.tencent.mobileqq）：已停用组[局部广告/分段广告/功能类-设备登录授权 等21组] · 当前页面(SplashActivity)不适用规则 1 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["局部广告","分段广告","功能类-设备登录授权","功能类-自动[勾选]同意协议","功能类-自动[勾选]原图","功能类-自动点击查看原图","更新提示","更新提示-消息页面-顶部","局部广告-聊天页面广告","局部广告-可…
- [12-10 21:16:41]ℹ️ ❓ 规则未命中（com.NewNewGame.PvZ_TaoistVersion）：161 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×126 · node_unavailable×35 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.unity3d.player.UnityPlayerActivity","windowStartMs":1796908593269,"scans":161,"statuses":{"not_matched":126,"node_unavailable":35},"groups":[…
- [12-10 21:17:35]ℹ️ 🧭 应用暂无规则（com.miui.securitycenter）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-10 21:17:35]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.NewNewGame.PvZ_TaoistVersion）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-10 21:17:36]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-10 21:17:36]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-10 21:18:03]ℹ️ ❓ 规则未命中（com.NewNewGame.PvZ_TaoistVersion）：35 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×20 · node_unavailable×10 · MatchTimeout×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.unity3d.player.UnityPlayerActivity","windowStartMs":1796908601510,"scans":35,"statuses":{"not_matched":20,"node_unavailable":10,"MatchTimeout…
- [12-10 21:18:11]ℹ️ ❓ 规则未命中（com.NewNewGame.PvZ_TaoistVersion）：155 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×125 · node_unavailable×30 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.unity3d.player.UnityPlayerActivity","windowStartMs":1796908683595,"scans":155,"statuses":{"not_matched":125,"node_unavailable":30},"groups":[…
- [12-10 21:19:00]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.NewNewGame.PvZ_TaoistVersion）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-10 21:19:04]ℹ️ 🧱 规则未参与评估（com.xunmeng.pinduoduo）：已停用组[更新提示/全屏广告-弹窗广告/局部广告-悬浮广告 等26组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["更新提示","全屏广告-弹窗广告","局部广告-悬浮广告","局部广告-商品详情页视频讲解窗口","功能类-多多视频每日自动签到","功能类-[上滑]继续看视频","功能类-发送图片时自动勾选原图","全屏广告-下单后出现的弹窗",…
- [12-10 21:19:08]ℹ️ 🧱 规则未参与评估（com.alibaba.wireless）：已停用组[更新提示/全屏广告-首页弹窗广告] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["更新提示","全屏广告-首页弹窗广告"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-10 21:19:09]ℹ️ 🧭 应用暂无规则（com.tencent.wetype）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-10 21:19:16]ℹ️ ❓ 规则未命中（com.alibaba.wireless）：268 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·青少年模式-全局] · not_matched×257 · query_child_unavailable×3 · node_unavailable×8 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.alibaba.wireless.launch.home.V5HomeActivity","windowStartMs":1796908748506,"scans":268,"statuses":{"not_matched":257,"query_child_unavailable…
- [12-10 21:19:19]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.alibaba.wireless）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-10 21:19:22]ℹ️ 🧭 应用暂无规则（miui.systemui.plugin）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-10 21:19:25]ℹ️ ❓ 规则未命中（com.alibaba.wireless）：44 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·青少年模式-全局] · not_matched×40 · MatchTimeout×4 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.alibaba.wireless.detail_ng.DetailActivity","windowStartMs":1796908756654,"scans":44,"statuses":{"not_matched":40,"MatchTimeout":4},"groups":[…
- [12-10 21:19:33]ℹ️ ❓ 规则未命中（com.alibaba.wireless）：232 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·青少年模式-全局] · not_matched×232 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.alibaba.wireless.detail_ng.DetailActivity","windowStartMs":1796908765217,"scans":232,"statuses":{"not_matched":232},"groups":["订阅667·开屏广告-全局"…
- [12-10 21:20:19]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.alibaba.wireless）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-10 21:20:28]ℹ️ 🧭 应用暂无规则（com.miui.personalassistant）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-10 21:20:28]ℹ️ 🧭 应用暂无规则（com.android.quicksearchbox）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-10 21:20:30]ℹ️ ❓ 规则未命中（com.xunmeng.pinduoduo）：17 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×17 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.xunmeng.pinduoduo.ui.activity.MainFrameActivity","windowStartMs":1796908744759,"scans":17,"statuses":{"not_matched":17},"groups":["订阅667·开屏广告…
- [12-10 21:20:56]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.xunmeng.pinduoduo）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-10 21:23:43]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.NewNewGame.PvZ_TaoistVersion）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-10 21:24:29]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-10 21:28:55]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.NewNewGame.PvZ_TaoistVersion）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-10 21:28:56]ℹ️ 🧭 应用暂无规则（com.miui.securitycenter）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-10 21:34:59]ℹ️ ❓ 规则未命中（com.tencent.mm）：15 轮评估未命中 · 组[订阅667·功能类-自动语音转文字] · not_matched×14 · node_unavailable×1 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.tencent.mm.ui.LauncherUI","windowStartMs":1796908588109,"scans":15,"statuses":{"not_matched":14,"node_unavailable":1},"groups":["订阅667·功能类-自动…
- [12-10 21:34:59]ℹ️ ❓ 规则未命中（com.xiaomi.shop）：36 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·青少年模式-全局] · not_matched×32 · MatchTimeout×4 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.xiaomi.miot.store.mirn.RNMainActivity","windowStartMs":1796908426807,"scans":36,"statuses":{"not_matched":32,"MatchTimeout":4},"groups":["订阅6…
- [12-10 21:34:59]ℹ️ ❓ 规则未命中（com.tencent.mobileqq）：12 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×12 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.tencent.mobileqq.activity.SplashActivity","windowStartMs":1796908591028,"scans":12,"statuses":{"not_matched":12},"groups":["订阅667·开屏广告"],"sam…
- [12-10 21:34:59]ℹ️ ❓ 规则未命中（com.NewNewGame.PvZ_TaoistVersion）：445 轮评估未命中（节流汇总：5 窗口同款 · 自 1796908691695） · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×340 · node_unavailable×90 · MatchTimeout×15 · 样本[规 {"activityId":"com.unity3d.player.UnityPlayerActivity","windowStartMs":1796908691695,"scans":445,"statuses":{"not_matched":340,"node_unavailable":90,"MatchTimeo…
- [12-10 21:34:59]ℹ️ ❓ 规则未命中（com.xunmeng.pinduoduo）：13 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×13 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.xunmeng.pinduoduo.ui.activity.MainFrameActivity","windowStartMs":1796908830247,"scans":13,"statuses":{"not_matched":13},"groups":["订阅667·开屏广告…
- [12-10 21:34:59]ℹ️ ❓ 规则未命中（com.alibaba.wireless）：12 轮评估未命中（节流汇总：1 窗口同款 · 自 1796908773566） · 组[订阅667·开屏广告-全局 / 订阅667·青少年模式-全局] · not_matched×5 · MatchTimeout×7 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.alibaba.wireless.detail_ng.DetailActivity","windowStartMs":1796908773566,"scans":12,"statuses":{"not_matched":5,"MatchTimeout":7},"groups":["…

## 4. 异常与失败
（窗口内无警告/错误级记录）
- 上次崩溃堆栈: 无

## 5. 统计摘要
- 详细窗口(120 条内): 执行动作 0 · 动作失败 0 · 匹配未命中汇总 17 · 记录共 66 条
- 失败原因链: 规则未参与评估 12 · 点击后广告疑似仍在 0 · 引擎闸门拦截 11
- 应用触发榜: 暂无触发

## 6. 日志说明
- 采集范围: 详细引擎日志表(上限 1200 条,本次取最近 120 条) + 触发记录表(上限 500 条,本次取 30 条) + 崩溃存档(≤20 份,非删除式读取)
- 统计口径: 「进程本次启动」计数为本次进程生命周期累计;「窗口」指本次上传所取日志条数范围;能耗口径与 7.15.14 一致(系数估算,非实测)
- 失败诊断链: 规则未参与评估(停用/不兼容/版本门槛/页面不适用) · 规则未命中(含首个未命中样本) · 动作失败(细分节点不可见/拒绝点击/手势缺失) · 点击后广告疑似仍在(代理信号) · 引擎闸门拦截
- 跳过结果状态机(v8.1.1): 动作成功后 8s 观察窗内——同规则不再命中或页面切换 → splash_dismissed；无后续证据 → result_unknown；同规则再次命中 → action_no_effect 链。同一 eventId 贯穿动作行与结果行
- 性能口径: p50/p95 为最近 64 个样本的分布，事件→动作为「事件到达→动作完成」粗口径（含排队），扫描→命中为单轮扫描内首个命中耗时
- 口径说明(v8.1.8): 「执行动作/触发/累计触发」= 动作执行成功，不等于广告确认消失；只有「已确认广告消失」才是确认口径（动作行与结果行经 eventId 关联）
- 脱敏说明: 手机号/身份证/邮箱/IPv4 在提交前后双层脱敏;屏幕内容不会上传;订阅与规则数据仅含包名/类名/选择器文本
