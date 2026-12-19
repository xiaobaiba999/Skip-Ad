<!-- skip-ad-record:{"schema":2,"type":"engine-log","device":"d4af3bf6","model":"nubia NX769J","android":"14","sdk":34,"ver":"2.1.47","code":97900,"ch":"72小时自动","at":"2026-12-19T14:18:00Z"} -->

## 0. 批次历史（本设备上传事务日志，最近 1 次）
| 时间 | 版本 | 动作 | 确认消失 | 未命中 | 失败 |
|---|---|---|---|---|---|
| 2026-12-19 22:18 | v2.1.47 | 1 | 0 | 7 | 0 |

## 1. 基本环境
- 应用: 开屏卫士 v2.1.47 (97900) · 通道 gkd
- 设备: nubia NX769J (NX769J), Android 14 (SDK 34)
- 上传设备号: d4af3bf6（安装内稳定随机标识，用于日志归并关联，非硬件标识）
- 引擎状态: 无障碍服务运行中
- 上传时前台应用: 
- 进程本次启动: 无障碍事件 1254 · 规则扫描 406 · 拦截总数(累计) 1
- 上传通道: 72小时自动
- 能耗估算: 567 µWh（事件 1254×0.22 + 扫描 406×0.72，系数估算非实测）

## 2. 最新触发记录（最多 30 条）
- [12-19 21:49:31] ⚡ 执行动作（网易云音乐 · 开屏广告 · 规则）：clickNode · 成功 · 检出:/verify/fresh/0ms {"kind":"action_performed","message":"⚡ 执行动作（网易云音乐 · 开屏广告 · 规则）：clickNode · 成功 · 检出:/verify/fresh/0ms","actionType":"clickNode","result":true,"durationMs":124,"… · 🔁点击后广告疑似仍在

## 3. 详细执行记录（引擎日志最近 120 条，时间正序；表内保留最近 1200 条）
- [12-19 21:48:00]ℹ️ 🧩 内嵌订阅已启用：id667的GKD订阅🚀（id=667 · 1014 款应用）
- [12-19 21:48:00]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-19 21:48:00]ℹ️ 📦 厂商预装应用补充规则已合入本地订阅（批次 v13）：新增 14 款：com.hihonor.cloudmusic、com.hihonor.youku.video、com.hihonor.health、cn.longniu.pages、com.chuange.youjia、com.yxl.medicinemanager、com.zhaopin.social、com.douban.frodo、c
- [12-19 21:48:00]ℹ️ 🛡️ 豆瓣开屏误触治理（#2237）：上游订阅坐标点击组已默认停用，官方安全规则（文本/控件面，无坐标）已合入本地订阅——需要坐标兜底可在订阅页按应用重开
- [12-19 21:48:00]ℹ️ 🛡️ 微信朋友圈误触治理（#2302）：上游订阅朋友圈规则组已默认停用（头像启发式坐标 + 任意页返回键 = 误触源），官方精准版已合入本地订阅（默认关：文字/结构点击 + 隐藏广告标记坐标限 3 次 + 返回键只救广告落地页）——需要朋友圈广告跳过的请在订阅页开启官方组
- [12-19 21:48:00]ℹ️ 🛡️ 拼多多 back 误触治理（#2804）：上游订阅弹窗广告规则组已默认停用（返回键动作挂在首页主框架上——点个人中心被弹回首页的误触源），官方安全版已合入本地订阅（只点结构关闭钮，绝不按返回键）——需要弹窗跳过的请在订阅页开启安全版组
- [12-19 21:48:01]⚠️ 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := false，与首页「暂停防护」按钮语义一致）
- [12-19 21:48:01]ℹ️ ⏸ 防护已暂停（暂停期间不匹配不点击）
- [12-19 21:48:06]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-19 21:48:29]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-19 21:48:29]ℹ️ ✅ 全局规则组审计：3 组启用、全局规则 4 条——开屏广告-全局链路健康（普通应用由全局组兜底命中）
- [12-19 21:48:29]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-19 21:48:29]ℹ️ ⏸️ 扫描未执行（matching_disabled）——引擎闸门拦截，广告不会被处理
- [12-19 21:48:31]⚠️ 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := true，与首页「暂停防护」按钮语义一致）
- [12-19 21:49:15]ℹ️ ⚙️ 后台隐藏 → 开
- [12-19 21:49:30]ℹ️ 🧱 规则未参与评估（com.netease.cloudmusic）：已停用组[分段广告-卡片广告/局部广告-卡片广告/全屏广告-弹窗广告 等10组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-卡片广告","局部广告-卡片广告","全屏广告-弹窗广告","全屏广告-VIP弹窗","更新提示","功能类-扫码后自动点击[授权登录]","分段广告-搜索页广告","其他-分享时[取消勾选]得现金","功能类-自动领取V…
- [12-19 21:49:31]ℹ️ ⚡ 执行动作（网易云音乐 · 开屏广告 · 规则）：clickNode · 成功 · 检出:/verify/fresh/0ms {"kind":"action_performed","message":"⚡ 执行动作（网易云音乐 · 开屏广告 · 规则）：clickNode · 成功 · 检出:/verify/fresh/0ms","actionType":"clickNode","result":true,"durationMs":124,"…
- [12-19 21:49:32]⚠️ 🔁 点击后广告疑似仍在（com.netease.cloudmusic · 开屏广告 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E1-5n4ou ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-19 21:49:49]ℹ️ ❔ 跳过结果未确认（com.netease.cloudmusic · 开屏广告 · 规则）：观察窗内无后续评估证据（页面可能已切换但无规则活动）· E1-5n4ou {"eventId":"E1-5n4ou","appId":"com.netease.cloudmusic","activityId":"com.netease.cloudmusic.activity.MainActivity","groupName":"开屏广告","ruleName":"","evidence":"…
- [12-19 21:49:56]ℹ️ 🧭 应用暂无规则（com.android.shell）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-19 21:53:10]ℹ️ 🧱 规则未参与评估（com.dragon.read）：已停用组[更新提示/局部广告-首页右侧悬浮广告/全屏广告 等15组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["更新提示","局部广告-首页右侧悬浮广告","全屏广告","全屏广告-阅读页面关注作者弹窗","分段广告-阅读页面广告","评价提示-请求好评弹窗","权限提示-通知权限","功能类-误入直播后自动[退出]","功能类-看广告自动领…
- [12-19 22:00:08]ℹ️ ❓ 规则未命中（com.dragon.read）：9 轮评估未命中 · 组[订阅667·开屏广告 / 订阅667·青少年模式-全局] · not_matched×9 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.reader.ui.ReaderActivity","windowStartMs":1797688390077,"scans":9,"statuses":{"not_matched":9},"groups":["订阅667·开屏广告","订阅667·青少年模…
- [12-19 22:00:16]ℹ️ ❓ 规则未命中（com.dragon.read）：92 轮评估未命中 · 组[订阅667·开屏广告 / 订阅667·青少年模式-全局] · not_matched×92 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.component.audio.impl.ui.page.AudioPlayActivity","windowStartMs":1797688808434,"scans":92,"statuses":{"not_matched":92},"groups":[…
- [12-19 22:00:19]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.dragon.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-19 22:01:00]ℹ️ ❓ 规则未命中（com.dragon.read）：16 轮评估未命中 · 组[订阅667·开屏广告 / 订阅667·青少年模式-全局] · not_matched×14 · MatchTimeout×2 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.component.audio.impl.ui.page.AudioPlayActivity","windowStartMs":1797688816489,"scans":16,"statuses":{"not_matched":14,"MatchTimeo…
- [12-19 22:01:20]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.dragon.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-19 22:02:20]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.dragon.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-19 22:03:21]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.dragon.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-19 22:04:22]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.dragon.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-19 22:05:23]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.dragon.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-19 22:06:23]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.dragon.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-19 22:07:09]ℹ️ 🧱 规则未参与评估（com.dragon.read）：已停用组[更新提示/局部广告-首页右侧悬浮广告/全屏广告 等15组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["更新提示","局部广告-首页右侧悬浮广告","全屏广告","全屏广告-阅读页面关注作者弹窗","分段广告-阅读页面广告","评价提示-请求好评弹窗","权限提示-通知权限","功能类-误入直播后自动[退出]","功能类-看广告自动领…
- [12-19 22:07:42]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.dragon.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-19 22:08:42]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.dragon.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-19 22:09:43]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.dragon.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-19 22:10:48]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.dragon.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-19 22:11:54]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.dragon.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-19 22:13:07]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.dragon.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-19 22:14:08]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.dragon.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-19 22:15:18]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.dragon.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-19 22:16:19]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.dragon.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-19 22:17:26]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.dragon.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-19 22:17:42]ℹ️ ❓ 规则未命中（com.azurpilot.ghio）：125 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×101 · node_unavailable×24 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.azurpilot.ghio.MainActivity","windowStartMs":1797689854340,"scans":125,"statuses":{"not_matched":101,"node_unavailable":24},"groups":["订阅667·…
- [12-19 22:18:00]ℹ️ ❓ 规则未命中（com.topjohnwu.magisk）：109 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×92 · query_child_unavailable×3 · node_unavailable×14 · 样本[规则0] ——上传日志可帮我们补规则 {"windowStartMs":1797688189367,"scans":109,"statuses":{"not_matched":92,"query_child_unavailable":3,"node_unavailable":14},"groups":["订阅667·开屏广告-全局","订阅667·更新提示…
- [12-19 22:18:00]ℹ️ ❓ 规则未命中（com.dragon.read）：477 轮评估未命中（节流汇总：11 窗口同款 · 自 1797688860029） · 组[订阅667·开屏广告 / 订阅667·青少年模式-全局] · not_matched×466 · MatchTimeout×11 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.component.audio.impl.ui.page.AudioPlayActivity","windowStartMs":1797688860029,"scans":477,"statuses":{"not_matched":466,"MatchTim…
- [12-19 22:18:00]ℹ️ ❓ 规则未命中（com.azurpilot.ghio）：50 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×31 · node_unavailable×15 · MatchTimeout×4 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.azurpilot.ghio.MainActivity","windowStartMs":1797689862793,"scans":50,"statuses":{"not_matched":31,"node_unavailable":15,"MatchTimeout":4},"g…

## 4. 异常与失败
- [12-19 21:48:01] 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := false，与首页「暂停防护」按钮语义一致）
- [12-19 21:48:31] 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := true，与首页「暂停防护」按钮语义一致）
- [12-19 21:49:32] 🔁 点击后广告疑似仍在（com.netease.cloudmusic · 开屏广告 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E1-5n4ou ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- 上次崩溃堆栈: 无

## 5. 统计摘要
- 详细窗口(120 条内): 执行动作 1 · 动作失败 0 · 匹配未命中汇总 7 · 记录共 46 条
- 失败原因链: 规则未参与评估 5 · 点击后广告疑似仍在 1 · 引擎闸门拦截 18
- 跳过结果链: 已确认广告消失 0 · 结果未确认 1（eventId 关联动作行）
- 匹配性能窗口(最近样本): 事件→动作 0/0(n=1) · 事件→首扫 801/8205(n=64) · 动作API耗时 124/124(n=1)（p50/p95, ms）
- 检出通道窗口: 命中 n=1〔verify 1〕｜地板补偿派发 569 次
- 应用触发榜: 网易云音乐(com.netease.cloudmusic) 1 次（动作执行口径，非确认跳过）

## 6. 日志说明
- 采集范围: 详细引擎日志表(上限 1200 条,本次取最近 120 条) + 触发记录表(上限 500 条,本次取 30 条) + 崩溃存档(≤20 份,非删除式读取)
- 统计口径: 「进程本次启动」计数为本次进程生命周期累计;「窗口」指本次上传所取日志条数范围;能耗口径与 7.15.14 一致(系数估算,非实测)
- 失败诊断链: 规则未参与评估(停用/不兼容/版本门槛/页面不适用) · 规则未命中(含首个未命中样本) · 动作失败(细分节点不可见/拒绝点击/手势缺失) · 点击后广告疑似仍在(代理信号) · 引擎闸门拦截
- 跳过结果状态机(v8.1.1): 动作成功后 8s 观察窗内——同规则不再命中或页面切换 → splash_dismissed；无后续证据 → result_unknown；同规则再次命中 → action_no_effect 链。同一 eventId 贯穿动作行与结果行
- 性能口径: p50/p95 为最近 64 个样本的分布，事件→动作为「事件到达→动作完成」粗口径（含排队），扫描→命中为单轮扫描内首个命中耗时
- 口径说明(v8.1.8): 「执行动作/触发/累计触发」= 动作执行成功，不等于广告确认消失；只有「已确认广告消失」才是确认口径（动作行与结果行经 eventId 关联）
- 脱敏说明: 手机号/身份证/邮箱/IPv4 在提交前后双层脱敏;屏幕内容不会上传;订阅与规则数据仅含包名/类名/选择器文本
