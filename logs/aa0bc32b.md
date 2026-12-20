<!-- skip-ad-record:{"schema":2,"type":"engine-log","device":"aa0bc32b","model":"realme RMX8899","android":"16","sdk":36,"ver":"2.1.47","code":97900,"ch":"72小时自动","at":"2026-12-20T08:48:57Z"} -->

## 0. 批次历史（本设备上传事务日志，最近 1 次）
| 时间 | 版本 | 动作 | 确认消失 | 未命中 | 失败 |
|---|---|---|---|---|---|
| 2026-12-20 16:48 | v2.1.47 | 1 | 1 | 6 | 0 |

## 1. 基本环境
- 应用: 开屏卫士 v2.1.47 (97900) · 通道 gkd
- 设备: realme RMX8899 (RE6402L1), Android 16 (SDK 36)
- 上传设备号: aa0bc32b（安装内稳定随机标识，用于日志归并关联，非硬件标识）
- 引擎状态: 无障碍服务运行中
- 上传时前台应用: 
- 进程本次启动: 无障碍事件 1865 · 规则扫描 278 · 拦截总数(累计) 1
- 上传通道: 72小时自动
- 能耗估算: 610 µWh（事件 1865×0.22 + 扫描 278×0.72，系数估算非实测）

## 2. 最新触发记录（最多 30 条）
- [12-20 16:15:41] ⚡ 执行动作（京东云无线宝 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/root/fresh/59ms {"kind":"action_performed","message":"⚡ 执行动作（京东云无线宝 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/root/fresh/59ms","actionType":"clickNode","result":true,"durationMs":18… · ✅已确认广告消失

## 3. 详细执行记录（引擎日志最近 120 条，时间正序；表内保留最近 1200 条）
- [12-20 16:12:20]⚠️ 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := false，与首页「暂停防护」按钮语义一致）
- [12-20 16:12:21]ℹ️ ⏸ 防护已暂停（暂停期间不匹配不点击）
- [12-20 16:12:21]ℹ️ 🧩 内嵌订阅已启用：id667的GKD订阅🚀（id=667 · 1014 款应用）
- [12-20 16:12:21]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-20 16:12:21]ℹ️ 📦 厂商预装应用补充规则已合入本地订阅（批次 v13）：新增 14 款：com.hihonor.cloudmusic、com.hihonor.youku.video、com.hihonor.health、cn.longniu.pages、com.chuange.youjia、com.yxl.medicinemanager、com.zhaopin.social、com.douban.frodo、c
- [12-20 16:12:21]ℹ️ 🛡️ 豆瓣开屏误触治理（#2237）：上游订阅坐标点击组已默认停用，官方安全规则（文本/控件面，无坐标）已合入本地订阅——需要坐标兜底可在订阅页按应用重开
- [12-20 16:12:21]ℹ️ 🛡️ 微信朋友圈误触治理（#2302）：上游订阅朋友圈规则组已默认停用（头像启发式坐标 + 任意页返回键 = 误触源），官方精准版已合入本地订阅（默认关：文字/结构点击 + 隐藏广告标记坐标限 3 次 + 返回键只救广告落地页）——需要朋友圈广告跳过的请在订阅页开启官方组
- [12-20 16:12:21]ℹ️ 🛡️ 拼多多 back 误触治理（#2804）：上游订阅弹窗广告规则组已默认停用（返回键动作挂在首页主框架上——点个人中心被弹回首页的误触源），官方安全版已合入本地订阅（只点结构关闭钮，绝不按返回键）——需要弹窗跳过的请在订阅页开启安全版组
- [12-20 16:12:22]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-20 16:13:29]ℹ️ ⚙️ 后台隐藏 → 开
- [12-20 16:14:33]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-20 16:14:33]ℹ️ ✅ 全局规则组审计：3 组启用、全局规则 5 条——开屏广告-全局链路健康（普通应用由全局组兜底命中）
- [12-20 16:14:33]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-20 16:14:33]ℹ️ ⏸️ 扫描未执行（matching_disabled）——引擎闸门拦截，广告不会被处理
- [12-20 16:14:33]⚠️ 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := true，与首页「暂停防护」按钮语义一致）
- [12-20 16:15:16]ℹ️ ⚙️ 跳过触发提示 → 关
- [12-20 16:15:39]ℹ️ 🧱 规则未参与评估（com.jdcloud.mt.smartrouter）：已停用组[全屏广告-弹窗广告] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告-弹窗广告"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-20 16:15:41]ℹ️ ⚡ 执行动作（京东云无线宝 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/root/fresh/59ms {"kind":"action_performed","message":"⚡ 执行动作（京东云无线宝 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/root/fresh/59ms","actionType":"clickNode","result":true,"durationMs":18…
- [12-20 16:15:52]ℹ️ 🧱 规则未参与评估（com.oray.sunlogin）：已停用组[全屏广告-瓜子会员弹窗/更新提示-版本更新/分段广告-卡片广告 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告-瓜子会员弹窗","更新提示-版本更新","分段广告-卡片广告","功能类-退出app提示","全屏广告-远程控制结束后的广告"],"versionFilteredRules":0,"activityFilteredRule…
- [12-20 16:15:52]ℹ️ ✅ 跳过结果确认（com.jdcloud.mt.smartrouter · 开屏广告-全局 · 规则）：目标消失+页面切换 · 10597ms 内取得证据 · E1-57ah3 {"eventId":"E1-57ah3","appId":"com.jdcloud.mt.smartrouter","activityId":"com.jdcloud.mt.smartrouter.nwelcome.WelcomeActivity","groupName":"开屏广告-全局","ruleName":"…
- [12-20 16:16:01]ℹ️ 🧱 规则未参与评估（com.videogo）：已停用组[分段广告-主页广告/全屏广告-弹窗广告] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-主页广告","全屏广告-弹窗广告"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-20 16:16:09]ℹ️ 🧱 规则未参与评估（com.ss.android.article.news）：已停用组[更新提示/局部广告-浮窗广告/权限提示-通知权限 等11组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["更新提示","局部广告-浮窗广告","权限提示-通知权限","全屏广告-竖屏视频广告","分段广告-信息流广告","局部广告-底部话题推荐弹窗","功能类-自动观看广告视频","局部广告-底部热榜弹窗","功能类-[关联抖音账号]弹…
- [12-20 16:16:17]ℹ️ ❓ 规则未命中（com.ss.android.article.news）：352 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·青少年模式-全局] · not_matched×350 · query_child_unavailable×2 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.article.news.activity.MainActivity","windowStartMs":1797754569140,"scans":352,"statuses":{"not_matched":350,"query_child_unavailab…
- [12-20 16:16:19]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.article.news）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-20 16:17:19]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.article.news）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-20 16:18:20]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.article.news）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-20 16:19:20]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.article.news）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-20 16:20:21]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.article.news）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-20 16:21:21]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.article.news）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-20 16:22:21]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.article.news）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-20 16:23:22]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.article.news）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-20 16:24:22]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.article.news）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-20 16:25:22]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.article.news）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-20 16:26:22]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.article.news）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-20 16:27:22]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.article.news）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-20 16:28:22]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.article.news）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-20 16:29:23]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.article.news）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-20 16:30:23]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.article.news）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-20 16:31:23]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.article.news）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-20 16:32:24]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.article.news）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-20 16:33:24]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.article.news）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-20 16:33:44]ℹ️ 🧱 规则未参与评估（com.ss.android.article.news）：已停用组[更新提示/局部广告-浮窗广告/权限提示-通知权限 等11组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["更新提示","局部广告-浮窗广告","权限提示-通知权限","全屏广告-竖屏视频广告","分段广告-信息流广告","局部广告-底部话题推荐弹窗","功能类-自动观看广告视频","局部广告-底部热榜弹窗","功能类-[关联抖音账号]弹…
- [12-20 16:33:46]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-20 16:33:46]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-20 16:44:22]ℹ️ 🧱 规则未参与评估（com.ss.android.article.news）：已停用组[更新提示/局部广告-浮窗广告/权限提示-通知权限 等11组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["更新提示","局部广告-浮窗广告","权限提示-通知权限","全屏广告-竖屏视频广告","分段广告-信息流广告","局部广告-底部话题推荐弹窗","功能类-自动观看广告视频","局部广告-底部热榜弹窗","功能类-[关联抖音账号]弹…
- [12-20 16:44:22]ℹ️ ❓ 规则未命中（com.ss.android.article.news）：32 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·青少年模式-全局] · not_matched×28 · MatchTimeout×4 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.detail.activity.TikTokActivity","windowStartMs":1797754577589,"scans":32,"statuses":{"not_matched":28,"MatchTimeout":4},"group…
- [12-20 16:44:30]ℹ️ ❓ 规则未命中（com.ss.android.article.news）：216 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·青少年模式-全局] · not_matched×211 · node_unavailable×4 · query_child_unavailable×1 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.article.news.activity.MainActivity","windowStartMs":1797756262776,"scans":216,"statuses":{"not_matched":211,"node_unavailable":4,"…
- [12-20 16:44:33]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.article.news）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-20 16:45:33]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.article.news）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-20 16:46:33]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.article.news）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-20 16:47:33]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.article.news）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-20 16:48:33]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.article.news）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-20 16:48:57]ℹ️ ❓ 规则未命中（com.oray.sunlogin）：176 轮评估未命中 · 组[订阅667·开屏广告 / 订阅667·青少年模式-全局] · not_matched×176 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.oray.sunlogin.application.Main","windowStartMs":1797754552108,"scans":176,"statuses":{"not_matched":176},"groups":["订阅667·开屏广告","订阅667·青少年模式-…
- [12-20 16:48:57]ℹ️ ❓ 规则未命中（com.videogo）：74 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×74 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.videogo.login.LoadingActivity","windowStartMs":1797754561737,"scans":74,"statuses":{"not_matched":74},"groups":["订阅667·开屏广告-全局","订阅667·更新提示-全…
- [12-20 16:48:57]ℹ️ ❓ 规则未命中（com.ss.android.article.news）：36 轮评估未命中（节流汇总：1 窗口同款 · 自 1797756270958） · 组[订阅667·开屏广告-全局 / 订阅667·青少年模式-全局] · not_matched×32 · MatchTimeout×4 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.bytedance.ugc.ugc.thumb.view.ThumbPreviewActivity","windowStartMs":1797756270958,"scans":36,"statuses":{"not_matched":32,"MatchTimeout":4},"g…

## 4. 异常与失败
- [12-20 16:12:20] 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := false，与首页「暂停防护」按钮语义一致）
- [12-20 16:14:33] 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := true，与首页「暂停防护」按钮语义一致）
- 上次崩溃堆栈: 无

## 5. 统计摘要
- 详细窗口(120 条内): 执行动作 1 · 动作失败 0 · 匹配未命中汇总 6 · 记录共 55 条
- 失败原因链: 规则未参与评估 9 · 点击后广告疑似仍在 0 · 引擎闸门拦截 25
- 跳过结果链: 已确认广告消失 1 · 结果未确认 0（eventId 关联动作行）
- 匹配性能窗口(最近样本): 事件→动作 59/59(n=1) · 事件→首扫 22/609(n=64) · 动作API耗时 18/18(n=1)（p50/p95, ms）
- 检出通道窗口: 命中 n=1〔root 1〕｜地板补偿派发 1380 次
- 应用触发榜: 京东云无线宝(com.jdcloud.mt.smartrouter) 1 次（动作执行口径，非确认跳过）

## 6. 日志说明
- 采集范围: 详细引擎日志表(上限 1200 条,本次取最近 120 条) + 触发记录表(上限 500 条,本次取 30 条) + 崩溃存档(≤20 份,非删除式读取)
- 统计口径: 「进程本次启动」计数为本次进程生命周期累计;「窗口」指本次上传所取日志条数范围;能耗口径与 7.15.14 一致(系数估算,非实测)
- 失败诊断链: 规则未参与评估(停用/不兼容/版本门槛/页面不适用) · 规则未命中(含首个未命中样本) · 动作失败(细分节点不可见/拒绝点击/手势缺失) · 点击后广告疑似仍在(代理信号) · 引擎闸门拦截
- 跳过结果状态机(v8.1.1): 动作成功后 8s 观察窗内——同规则不再命中或页面切换 → splash_dismissed；无后续证据 → result_unknown；同规则再次命中 → action_no_effect 链。同一 eventId 贯穿动作行与结果行
- 性能口径: p50/p95 为最近 64 个样本的分布，事件→动作为「事件到达→动作完成」粗口径（含排队），扫描→命中为单轮扫描内首个命中耗时
- 口径说明(v8.1.8): 「执行动作/触发/累计触发」= 动作执行成功，不等于广告确认消失；只有「已确认广告消失」才是确认口径（动作行与结果行经 eventId 关联）
- 脱敏说明: 手机号/身份证/邮箱/IPv4 在提交前后双层脱敏;屏幕内容不会上传;订阅与规则数据仅含包名/类名/选择器文本
