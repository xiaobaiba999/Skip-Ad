<!-- skip-ad-record:{"schema":2,"type":"engine-log","device":"cea6bece","model":"WIKO BAL-AN20","android":"11","sdk":30,"ver":"2.1.20","code":91500,"ch":"72小时自动","at":"2026-12-20T16:47:37Z"} -->

## 0. 批次历史（本设备上传事务日志，最近 1 次）
| 时间 | 版本 | 动作 | 确认消失 | 未命中 | 失败 |
|---|---|---|---|---|---|
| 2026-12-21 00:47 | v2.1.20 | 3 | 0 | 23 | 0 |

## 1. 基本环境
- 应用: 开屏卫士 v2.1.20 (91500) · 通道 gkd
- 设备: WIKO BAL-AN20 (LQ-BALAN20-M), Android 11 (SDK 30)
- 上传设备号: cea6bece（安装内稳定随机标识，用于日志归并关联，非硬件标识）
- 引擎状态: 无障碍服务运行中
- 上传时前台应用: 
- 进程本次启动: 无障碍事件 3254 · 规则扫描 485 · 拦截总数(累计) 3
- 上传通道: 72小时自动
- 能耗估算: 1064 µWh（事件 3254×0.22 + 扫描 485×0.72，系数估算非实测）

## 2. 最新触发记录（最多 30 条）
- [12-21 00:20:33] ⚡ 执行动作（QQ音乐 · 开屏广告 · 规则）：clickCenter · 成功 {"kind":"action_performed","message":"⚡ 执行动作（QQ音乐 · 开屏广告 · 规则）：clickCenter · 成功","actionType":"clickCenter","result":true,"durationMs":122,"subsId":667,"subsVer… · 🔁点击后广告疑似仍在
- [12-21 00:20:13] ⚡ 执行动作（QQ音乐 · 开屏广告 · 规则）：clickCenter · 成功 {"kind":"action_performed","message":"⚡ 执行动作（QQ音乐 · 开屏广告 · 规则）：clickCenter · 成功","actionType":"clickCenter","result":true,"durationMs":113,"subsId":667,"subsVer… · 🔁点击后广告疑似仍在
- [12-21 00:19:37] ⚡ 执行动作（QQ音乐 · 开屏广告 · 规则）：clickCenter · 成功 {"kind":"action_performed","message":"⚡ 执行动作（QQ音乐 · 开屏广告 · 规则）：clickCenter · 成功","actionType":"clickCenter","result":true,"durationMs":109,"subsId":667,"subsVer… · 🔁点击后广告疑似仍在

## 3. 详细执行记录（引擎日志最近 120 条，时间正序；表内保留最近 1200 条）
- [12-21 00:17:39]ℹ️ 🧩 内嵌订阅已启用：id667的GKD订阅🚀（id=667 · 1014 款应用）
- [12-21 00:17:39]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-21 00:17:39]ℹ️ 📦 厂商预装应用补充规则已合入本地订阅（批次 v6）：新增 9 款：com.hihonor.cloudmusic、com.hihonor.youku.video、com.hihonor.health、cn.longniu.pages、com.chuange.youjia、com.yxl.medicinemanager、com.zhaopin.social、com.douban.frodo、com
- [12-21 00:17:39]ℹ️ 🛡️ 豆瓣开屏误触治理（#2237）：上游订阅坐标点击组已默认停用，官方安全规则（文本/控件面，无坐标）已合入本地订阅——需要坐标兜底可在订阅页按应用重开
- [12-21 00:17:39]ℹ️ 🛡️ 微信朋友圈误触治理（#2302）：上游订阅朋友圈规则组已默认停用（头像启发式坐标 + 任意页返回键 = 误触源），官方精准版已合入本地订阅（默认关：文字/结构点击 + 隐藏广告标记坐标限 3 次 + 返回键只救广告落地页）——需要朋友圈广告跳过的请在订阅页开启官方组
- [12-21 00:17:43]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-21 00:17:45]ℹ️ 🔔 发现新版本 v2.1.47（顶部横幅已提示，下载见「版本」页）
- [12-21 00:18:11]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-21 00:18:12]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-21 00:18:18]ℹ️ 🧭 应用暂无规则（com.huawei.intelligent）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-21 00:18:37]ℹ️ ⚙️ 后台隐藏 → 开
- [12-21 00:19:34]ℹ️ 🧱 规则未参与评估（com.tencent.qqmusic）：已停用组[局部广告-卡片广告/全屏广告-弹窗广告/更新提示-内测体验弹窗 等6组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["局部广告-卡片广告","全屏广告-弹窗广告","更新提示-内测体验弹窗","评价提示-好评弹窗","分段广告-评论区广告","其他-播放页[猜你也会喜欢]推荐"],"versionFilteredRules":0,"activity…
- [12-21 00:19:37]ℹ️ ⚡ 执行动作（QQ音乐 · 开屏广告 · 规则）：clickCenter · 成功 {"kind":"action_performed","message":"⚡ 执行动作（QQ音乐 · 开屏广告 · 规则）：clickCenter · 成功","actionType":"clickCenter","result":true,"durationMs":109,"subsId":667,"subsVer…
- [12-21 00:19:37]⚠️ 🔁 点击后广告疑似仍在（com.tencent.qqmusic · 开屏广告 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E1-2ifwr ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-21 00:19:40]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.qqmusic）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-21 00:19:44]ℹ️ 🧱 规则未参与评估（com.tencent.mobileqq）：已停用组[局部广告/分段广告/功能类-设备登录授权 等21组] · 当前页面(AgentActivity)不适用规则 1 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["局部广告","分段广告","功能类-设备登录授权","功能类-自动[勾选]同意协议","功能类-自动[勾选]原图","功能类-自动点击查看原图","更新提示","更新提示-消息页面-顶部","局部广告-聊天页面广告","局部广告-可…
- [12-21 00:19:45]ℹ️ ❔ 跳过结果未确认（com.tencent.qqmusic · 开屏广告 · 规则）：观察窗内无后续评估证据（页面可能已切换但无规则活动）· E1-2ifwr {"eventId":"E1-2ifwr","appId":"com.tencent.qqmusic","activityId":"com.tencent.qqmusic.activity.AppStarterActivity","groupName":"开屏广告","ruleName":"","evidence":"…
- [12-21 00:20:11]ℹ️ ❓ 规则未命中（com.tencent.qqmusic）：60 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×60 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.tencent.qqmusic.activity.LoginActivity","windowStartMs":1797783589421,"scans":60,"statuses":{"not_matched":60},"groups":["订阅667·开屏广告"],"sampl…
- [12-21 00:20:13]ℹ️ ⚡ 执行动作（QQ音乐 · 开屏广告 · 规则）：clickCenter · 成功 {"kind":"action_performed","message":"⚡ 执行动作（QQ音乐 · 开屏广告 · 规则）：clickCenter · 成功","actionType":"clickCenter","result":true,"durationMs":113,"subsId":667,"subsVer…
- [12-21 00:20:13]⚠️ 🔁 点击后广告疑似仍在（com.tencent.qqmusic · 开屏广告 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E2-2j7m8 ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-21 00:20:24]ℹ️ ⏸ 防护已暂停（暂停期间不执行点击）
- [12-21 00:20:28]ℹ️ ❔ 跳过结果未确认（com.tencent.qqmusic · 开屏广告 · 规则）：观察窗内无后续评估证据（页面可能已切换但无规则活动）· E2-2j7m8 {"eventId":"E2-2j7m8","appId":"com.tencent.qqmusic","activityId":"com.tencent.qqmusic.activity.AppStarterActivity","groupName":"开屏广告","ruleName":"","evidence":"…
- [12-21 00:20:33]ℹ️ ⚡ 执行动作（QQ音乐 · 开屏广告 · 规则）：clickCenter · 成功 {"kind":"action_performed","message":"⚡ 执行动作（QQ音乐 · 开屏广告 · 规则）：clickCenter · 成功","actionType":"clickCenter","result":true,"durationMs":122,"subsId":667,"subsVer…
- [12-21 00:20:34]⚠️ 🔁 点击后广告疑似仍在（com.tencent.qqmusic · 开屏广告 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E3-2jn62 ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-21 00:20:47]ℹ️ ▶ 防护已恢复（App 内一键）
- [12-21 00:20:54]ℹ️ 🧱 规则未参与评估（com.smile.gifmaker）：已停用组[全屏广告-红包弹窗/局部广告-首页左侧红包悬浮控件/功能类-推荐关注 等6组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告-红包弹窗","局部广告-首页左侧红包悬浮控件","功能类-推荐关注","评价提示","全屏广告-直播间广告","分段广告-信息流广告"],"versionFilteredRules":0,"activityFiltered…
- [12-21 00:20:54]ℹ️ ❔ 跳过结果未确认（com.tencent.qqmusic · 开屏广告 · 规则）：观察窗内无后续评估证据（页面可能已切换但无规则活动）· E3-2jn62 {"eventId":"E3-2jn62","appId":"com.tencent.qqmusic","activityId":"com.tencent.qqmusic.activity.AppStarterActivity","groupName":"开屏广告","ruleName":"","evidence":"…
- [12-21 00:21:02]ℹ️ ❓ 规则未命中（com.smile.gifmaker）：14 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×14 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1797783654675,"scans":14,"statuses":{"not_matched":14},"groups":["订阅667·开屏广告-全局","订阅667·更新提示-全局"…
- [12-21 00:21:06]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-21 00:22:06]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-21 00:22:59]ℹ️ ❓ 规则未命中（com.smile.gifmaker）：29 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×20 · MatchTimeout×9 · 样本[规则1] ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1797783662804,"scans":29,"statuses":{"not_matched":20,"MatchTimeout":9},"groups":["订阅667·开屏广告-全局…
- [12-21 00:25:22]ℹ️ 🧱 规则未参与评估（com.lemon.lv）：已停用组[分段广告-导出界面底部广告/局部广告-选择素材界面上方广告/功能类-恢复创作] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-导出界面底部广告","局部广告-选择素材界面上方广告","功能类-恢复创作"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-21 00:25:30]ℹ️ ❓ 规则未命中（com.lemon.lv）：64 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×53 · node_unavailable×10 · query_child_unavailable×1 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.vega.main.MainActivity","windowStartMs":1797783922650,"scans":64,"statuses":{"not_matched":53,"node_unavailable":10,"query_child_unavailable"…
- [12-21 00:25:34]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.lemon.lv）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-21 00:26:37]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.lemon.lv）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-21 00:27:37]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.lemon.lv）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-21 00:28:43]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.lemon.lv）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-21 00:29:30]ℹ️ 🧭 应用暂无规则（com.huawei.intelligent）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-21 00:29:44]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-21 00:29:46]ℹ️ 🧭 应用暂无规则（com.huawei.HwMultiScreenShot）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-21 00:30:01]ℹ️ ❓ 规则未命中（com.lemon.lv）：28 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×19 · MatchTimeout×9 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.vega.gallery.activity.MediaSelectActivity","windowStartMs":1797783930986,"scans":28,"statuses":{"not_matched":19,"MatchTimeout":9},"groups":[…
- [12-21 00:30:17]ℹ️ ❓ 规则未命中（com.lemon.lv）：66 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×54 · node_unavailable×10 · query_child_unavailable×2 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.vega.edit.editpage.activity.EditActivity","windowStartMs":1797784201991,"scans":66,"statuses":{"not_matched":54,"node_unavailable":10,"query_…
- [12-21 00:30:37]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.lemon.lv）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-21 00:31:11]ℹ️ 🧭 应用暂无规则（com.tencent.tmgp.sgame）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-21 00:31:54]ℹ️ ❓ 规则未命中（com.lemon.lv）：94 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · query_child_unavailable×2 · not_matched×87 · node_unavailable×5 · 样本[规则2] ——上传日志可帮我们补规则 {"activityId":"com.vega.edit.editpage.activity.EditActivity","windowStartMs":1797784297661,"scans":94,"statuses":{"query_child_unavailable":2,"not_matched":87,"…
- [12-21 00:31:55]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.lemon.lv）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-21 00:33:01]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.lemon.lv）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-21 00:33:51]ℹ️ ❓ 规则未命中（com.lemon.lv）：10 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×1 · MatchTimeout×9 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.vega.edit.editpage.activity.EditActivity","windowStartMs":1797784314604,"scans":10,"statuses":{"not_matched":1,"MatchTimeout":9},"groups":["订…
- [12-21 00:34:04]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.lemon.lv）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-21 00:34:06]ℹ️ ❓ 规则未命中（com.lemon.lv）：42 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×42 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.vega.edit.editpage.activity.EditActivity","windowStartMs":1797784431825,"scans":42,"statuses":{"not_matched":42},"groups":["订阅667·开屏广告-全局","订…
- [12-21 00:35:06]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.lemon.lv）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-21 00:35:27]ℹ️ 🧱 规则未参与评估（com.lemon.lv）：已停用组[分段广告-导出界面底部广告/局部广告-选择素材界面上方广告/功能类-恢复创作] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-导出界面底部广告","局部广告-选择素材界面上方广告","功能类-恢复创作"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-21 00:35:57]ℹ️ ❓ 规则未命中（com.lemon.lv）：10 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×1 · MatchTimeout×9 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.vega.edit.editpage.activity.EditActivity","windowStartMs":1797784446760,"scans":10,"statuses":{"not_matched":1,"MatchTimeout":9},"groups":["订…
- [12-21 00:36:22]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.lemon.lv）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-21 00:37:43]ℹ️ ❓ 规则未命中（com.lemon.lv）：58 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · query_child_unavailable×2 · not_matched×51 · node_unavailable×5 · 样本[规则2] ——上传日志可帮我们补规则 {"activityId":"com.vega.edit.editpage.activity.EditActivity","windowStartMs":1797784655147,"scans":58,"statuses":{"query_child_unavailable":2,"not_matched":51,"…
- [12-21 00:37:50]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.lemon.lv）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-21 00:37:51]ℹ️ ❓ 规则未命中（com.lemon.lv）：57 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×39 · node_unavailable×10 · MatchTimeout×8 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.vega.edit.editpage.activity.EditActivity","windowStartMs":1797784663808,"scans":57,"statuses":{"not_matched":39,"node_unavailable":10,"MatchT…
- [12-21 00:37:59]ℹ️ ❓ 规则未命中（com.lemon.lv）：144 轮评估未命中 · 组[订阅667·更新提示-全局 / 订阅667·青少年模式-全局 / 订阅667·开屏广告-全局] · not_matched×129 · node_unavailable×15 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.vega.edit.editpage.activity.EditActivity","windowStartMs":1797784671809,"scans":144,"statuses":{"not_matched":129,"node_unavailable":15},"gro…
- [12-21 00:38:07]ℹ️ ❓ 规则未命中（com.lemon.lv）：109 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×99 · MatchTimeout×5 · node_unavailable×5 · 样本[规则1] ——上传日志可帮我们补规则 {"activityId":"com.vega.edit.editpage.activity.EditActivity","windowStartMs":1797784679818,"scans":109,"statuses":{"not_matched":99,"MatchTimeout":5,"node_unava…
- [12-21 00:39:11]ℹ️ ❓ 规则未命中（com.lemon.lv）：3 轮评估未命中 · 组[订阅667·开屏广告-全局] · not_matched×3 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.vega.edit.editpage.activity.EditActivity","windowStartMs":1797784687933,"scans":3,"statuses":{"not_matched":3},"groups":["订阅667·开屏广告-全局"],"sa…
- [12-21 00:39:19]ℹ️ ❓ 规则未命中（com.lemon.lv）：97 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×79 · node_unavailable×18 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.vega.edit.editpage.activity.EditActivity","windowStartMs":1797784751386,"scans":97,"statuses":{"not_matched":79,"node_unavailable":18},"group…
- [12-21 00:39:25]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.lemon.lv）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-21 00:40:25]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.lemon.lv）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-21 00:40:58]ℹ️ 🧭 应用暂无规则（com.huawei.intelligent）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-21 00:42:06]ℹ️ 🧱 规则未参与评估（com.smile.gifmaker）：已停用组[全屏广告-红包弹窗/局部广告-首页左侧红包悬浮控件/功能类-推荐关注 等6组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告-红包弹窗","局部广告-首页左侧红包悬浮控件","功能类-推荐关注","评价提示","全屏广告-直播间广告","分段广告-信息流广告"],"versionFilteredRules":0,"activityFiltered…
- [12-21 00:42:07]ℹ️ ❓ 规则未命中（com.smile.gifmaker）：92 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×87 · node_unavailable×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1797783779291,"scans":92,"statuses":{"not_matched":87,"node_unavailable":5},"groups":["订阅667·开屏广…
- [12-21 00:42:15]ℹ️ ❓ 规则未命中（com.smile.gifmaker）：39 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×37 · query_child_unavailable×2 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1797784927744,"scans":39,"statuses":{"not_matched":37,"query_child_unavailable":2},"groups":["订阅…
- [12-21 00:42:22]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-21 00:43:22]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-21 00:44:22]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-21 00:45:02]ℹ️ ❓ 规则未命中（com.smile.gifmaker）：15 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×7 · MatchTimeout×8 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1797784935950,"scans":15,"statuses":{"not_matched":7,"MatchTimeout":8},"groups":["订阅667·开屏广告-全局"…
- [12-21 00:45:22]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-21 00:46:22]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-21 00:47:25]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-21 00:47:36]ℹ️ ❓ 规则未命中（im.weshine.keyboard）：15 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×15 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"im.weshine.activities.MainActivity","windowStartMs":1797783570143,"scans":15,"statuses":{"not_matched":15},"groups":["订阅667·开屏广告-全局","订阅667·更新提示-…
- [12-21 00:47:36]ℹ️ ❓ 规则未命中（com.tencent.mobileqq）：26 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×25 · node_unavailable×1 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.tencent.open.agent.AgentActivity","windowStartMs":1797783584205,"scans":26,"statuses":{"not_matched":25,"node_unavailable":1},"groups":["订阅66…
- [12-21 00:47:36]ℹ️ ❓ 规则未命中（com.smile.gifmaker）：137 轮评估未命中（节流汇总：2 窗口同款 · 自 1797785102033） · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×120 · node_unavailable×10 · query_child_unavailable×2 · MatchTim {"activityId":"com.yxcorp.gifshow.comment.image.ImageDetailActivity","windowStartMs":1797785102033,"scans":137,"statuses":{"not_matched":120,"node_unavailable":…
- [12-21 00:47:36]ℹ️ ❓ 规则未命中（com.lemon.lv）：92 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×83 · MatchTimeout×9 · 样本[规则1] ——上传日志可帮我们补规则 {"activityId":"com.vega.edit.editpage.activity.EditActivity","windowStartMs":1797784759731,"scans":92,"statuses":{"not_matched":83,"MatchTimeout":9},"groups":["…

## 4. 异常与失败
- [12-21 00:19:37] 🔁 点击后广告疑似仍在（com.tencent.qqmusic · 开屏广告 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E1-2ifwr ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-21 00:20:13] 🔁 点击后广告疑似仍在（com.tencent.qqmusic · 开屏广告 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E2-2j7m8 ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-21 00:20:34] 🔁 点击后广告疑似仍在（com.tencent.qqmusic · 开屏广告 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E3-2jn62 ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- 上次崩溃堆栈: 无

## 5. 统计摘要
- 详细窗口(120 条内): 执行动作 3 · 动作失败 0 · 匹配未命中汇总 23 · 记录共 78 条
- 失败原因链: 规则未参与评估 9 · 点击后广告疑似仍在 3 · 引擎闸门拦截 22
- 跳过结果链: 已确认广告消失 0 · 结果未确认 3（eventId 关联动作行）
- 匹配性能窗口(最近样本): 事件→动作 46/46(n=3) · 动作API耗时 113/113(n=3)（p50/p95, ms）
- 应用触发榜: QQ音乐(com.tencent.qqmusic) 3 次（动作执行口径，非确认跳过）

## 6. 日志说明
- 采集范围: 详细引擎日志表(上限 1200 条,本次取最近 120 条) + 触发记录表(上限 500 条,本次取 30 条) + 崩溃存档(≤20 份,非删除式读取)
- 统计口径: 「进程本次启动」计数为本次进程生命周期累计;「窗口」指本次上传所取日志条数范围;能耗口径与 7.15.14 一致(系数估算,非实测)
- 失败诊断链: 规则未参与评估(停用/不兼容/版本门槛/页面不适用) · 规则未命中(含首个未命中样本) · 动作失败(细分节点不可见/拒绝点击/手势缺失) · 点击后广告疑似仍在(代理信号) · 引擎闸门拦截
- 跳过结果状态机(v8.1.1): 动作成功后 8s 观察窗内——同规则不再命中或页面切换 → splash_dismissed；无后续证据 → result_unknown；同规则再次命中 → action_no_effect 链。同一 eventId 贯穿动作行与结果行
- 性能口径: p50/p95 为最近 64 个样本的分布，事件→动作为「事件到达→动作完成」粗口径（含排队），扫描→命中为单轮扫描内首个命中耗时
- 口径说明(v8.1.8): 「执行动作/触发/累计触发」= 动作执行成功，不等于广告确认消失；只有「已确认广告消失」才是确认口径（动作行与结果行经 eventId 关联）
- 脱敏说明: 手机号/身份证/邮箱/IPv4 在提交前后双层脱敏;屏幕内容不会上传;订阅与规则数据仅含包名/类名/选择器文本
