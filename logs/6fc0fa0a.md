<!-- skip-ad-record:{"schema":2,"type":"engine-log","device":"6fc0fa0a","model":"OPPO PLG110","android":"17","sdk":37,"ver":"2.1.17","code":91200,"ch":"72小时自动","at":"2026-12-07T14:12:00Z"} -->

## 0. 批次历史（本设备上传事务日志，最近 1 次）
| 时间 | 版本 | 动作 | 确认消失 | 未命中 | 失败 |
|---|---|---|---|---|---|
| 2026-12-07 22:12 | v2.1.17 | 0 | 0 | 8 | 0 |

## 1. 基本环境
- 应用: 开屏卫士 v2.1.17 (91200) · 通道 gkd
- 设备: OPPO PLG110 (OP5E11L1), Android 17 (SDK 37)
- 上传设备号: 6fc0fa0a（安装内稳定随机标识，用于日志归并关联，非硬件标识）
- 引擎状态: 无障碍服务运行中
- 上传时前台应用: 
- 进程本次启动: 无障碍事件 4284 · 规则扫描 306 · 拦截总数(累计) 0
- 上传通道: 72小时自动
- 能耗估算: 1162 µWh（事件 4284×0.22 + 扫描 306×0.72，系数估算非实测）

## 2. 最新触发记录（最多 30 条）
（暂无触发记录：引擎尚未成功执行任何规则——结合第 3 节匹配未命中汇总可定位原因）

## 3. 详细执行记录（引擎日志最近 120 条，时间正序；表内保留最近 1200 条）
- [12-07 18:24:09]ℹ️ 🧩 内嵌订阅已启用：id667的GKD订阅🚀（id=667 · 1014 款应用）
- [12-07 18:24:09]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-07 18:24:09]ℹ️ 📦 厂商预装应用补充规则已合入本地订阅（批次 v3）：新增 7 款：com.hihonor.cloudmusic、com.hihonor.youku.video、com.hihonor.health、cn.longniu.pages、com.chuange.youjia、com.yxl.medicinemanager、com.zhaopin.social——可在订阅页查看或删除
- [12-07 18:24:10]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-07 18:25:34]ℹ️ ⚙️ 后台隐藏 → 开
- [12-07 18:27:11]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-07 18:27:14]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-07 18:27:24]⚠️ ⚠️ 订阅更新失败（id=667）：SubscriptionUpdateUrlRequestFailed
- [12-07 18:27:35]ℹ️ 🧭 应用暂无规则（com.coloros.assistantscreen）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-07 18:27:37]ℹ️ 🧱 规则未参与评估（com.qiyi.video）：已停用组[局部广告-顶部卡片广告/权限提示-通知权限/更新提示 等4组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["局部广告-顶部卡片广告","权限提示-通知权限","更新提示","全屏广告-播放页-插入广告"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-07 18:27:45]ℹ️ ❓ 规则未命中（com.qiyi.video）：91 轮评估未命中 · 组[订阅667·开屏广告 / 订阅667·青少年模式-全局] · not_matched×86 · node_unavailable×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"org.qiyi.android.video.MainActivity","windowStartMs":1796639257616,"scans":91,"statuses":{"not_matched":86,"node_unavailable":5},"groups":["订阅667…
- [12-07 18:27:50]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.qiyi.video）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-07 18:28:01]ℹ️ ❓ 规则未命中（com.qiyi.video）：24 轮评估未命中 · 组[订阅667·青少年模式-全局 / 订阅667·开屏广告] · not_matched×22 · MatchTimeout×2 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"org.qiyi.video.PhoneCloudRecordActivity","windowStartMs":1796639265781,"scans":24,"statuses":{"not_matched":22,"MatchTimeout":2},"groups":["订阅667…
- [12-07 18:28:09]ℹ️ ❓ 规则未命中（com.qiyi.video）：66 轮评估未命中 · 组[订阅667·开屏广告 / 订阅667·青少年模式-全局] · not_matched×66 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"org.iqiyi.video.activity.PlayerActivity","windowStartMs":1796639281081,"scans":66,"statuses":{"not_matched":66},"groups":["订阅667·开屏广告","订阅667·青少年…
- [12-07 18:30:47]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.qiyi.video）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-07 18:32:36]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.qiyi.video）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-07 18:39:02]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.qiyi.video）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-07 18:48:28]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-07 18:48:30]ℹ️ 🧱 规则未参与评估（com.qiyi.video）：已停用组[局部广告-顶部卡片广告/权限提示-通知权限/更新提示 等4组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["局部广告-顶部卡片广告","权限提示-通知权限","更新提示","全屏广告-播放页-插入广告"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-07 18:48:38]ℹ️ ❓ 规则未命中（com.qiyi.video）：73 轮评估未命中（节流汇总：2 窗口同款 · 自 1796639289121） · 组[订阅667·青少年模式-全局 / 订阅667·开屏广告] · not_matched×64 · MatchTimeout×2 · node_unavailable×7 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"org.iqiyi.video.activity.PlayerActivity","windowStartMs":1796639289121,"scans":73,"statuses":{"not_matched":64,"MatchTimeout":2,"node_unavailable…
- [12-07 18:54:08]ℹ️ ❓ 规则未命中（com.qiyi.video）：15 轮评估未命中（节流汇总：1 窗口同款 · 自 1796640518801） · 组[订阅667·开屏广告 / 订阅667·青少年模式-全局] · not_matched×15 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"org.iqiyi.video.activity.PlayerActivity","windowStartMs":1796640518801,"scans":15,"statuses":{"not_matched":15},"groups":["订阅667·开屏广告","订阅667·青少年…
- [12-07 21:48:25]ℹ️ 🧱 规则未参与评估（com.qiyi.video）：已停用组[局部广告-顶部卡片广告/权限提示-通知权限/更新提示 等4组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["局部广告-顶部卡片广告","权限提示-通知权限","更新提示","全屏广告-播放页-插入广告"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-07 21:48:33]ℹ️ ❓ 规则未命中（com.qiyi.video）：67 轮评估未命中（节流汇总：1 窗口同款 · 自 1796651305718） · 组[订阅667·开屏广告 / 订阅667·青少年模式-全局] · not_matched×59 · node_unavailable×8 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"org.iqiyi.video.activity.PlayerActivity","windowStartMs":1796651305718,"scans":67,"statuses":{"not_matched":59,"node_unavailable":8},"groups":["订…
- [12-07 21:48:36]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.qiyi.video）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-07 21:51:27]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.qiyi.video）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-07 22:00:06]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-07 22:00:25]ℹ️ 🧱 规则未参与评估（com.qiyi.video）：已停用组[局部广告-顶部卡片广告/权限提示-通知权限/更新提示 等4组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["局部广告-顶部卡片广告","权限提示-通知权限","更新提示","全屏广告-播放页-插入广告"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-07 22:00:33]ℹ️ ❓ 规则未命中（com.qiyi.video）：143 轮评估未命中（节流汇总：2 窗口同款 · 自 1796651313723） · 组[订阅667·青少年模式-全局 / 订阅667·开屏广告] · not_matched×138 · MatchTimeout×2 · node_unavailable×3 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"org.iqiyi.video.activity.PlayerActivity","windowStartMs":1796651313723,"scans":143,"statuses":{"not_matched":138,"MatchTimeout":2,"node_unavailab…
- [12-07 22:12:00]ℹ️ ❓ 规则未命中（com.qiyi.video）：21 轮评估未命中（节流汇总：1 窗口同款 · 自 1796652033756） · 组[订阅667·青少年模式-全局 / 订阅667·开屏广告] · not_matched×19 · MatchTimeout×2 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"org.iqiyi.video.activity.PlayerActivity","windowStartMs":1796652033756,"scans":21,"statuses":{"not_matched":19,"MatchTimeout":2},"groups":["订阅667…

## 4. 异常与失败
- [12-07 18:27:24] ⚠️ 订阅更新失败（id=667）：SubscriptionUpdateUrlRequestFailed
- 上次崩溃堆栈: 无

## 5. 统计摘要
- 详细窗口(120 条内): 执行动作 0 · 动作失败 0 · 匹配未命中汇总 8 · 记录共 29 条
- 失败原因链: 规则未参与评估 8 · 点击后广告疑似仍在 0 · 引擎闸门拦截 6
- 应用触发榜: 暂无触发

## 6. 日志说明
- 采集范围: 详细引擎日志表(上限 1200 条,本次取最近 120 条) + 触发记录表(上限 500 条,本次取 30 条) + 崩溃存档(≤20 份,非删除式读取)
- 统计口径: 「进程本次启动」计数为本次进程生命周期累计;「窗口」指本次上传所取日志条数范围;能耗口径与 7.15.14 一致(系数估算,非实测)
- 失败诊断链: 规则未参与评估(停用/不兼容/版本门槛/页面不适用) · 规则未命中(含首个未命中样本) · 动作失败(细分节点不可见/拒绝点击/手势缺失) · 点击后广告疑似仍在(代理信号) · 引擎闸门拦截
- 跳过结果状态机(v8.1.1): 动作成功后 8s 观察窗内——同规则不再命中或页面切换 → splash_dismissed；无后续证据 → result_unknown；同规则再次命中 → action_no_effect 链。同一 eventId 贯穿动作行与结果行
- 性能口径: p50/p95 为最近 64 个样本的分布，事件→动作为「事件到达→动作完成」粗口径（含排队），扫描→命中为单轮扫描内首个命中耗时
- 口径说明(v8.1.8): 「执行动作/触发/累计触发」= 动作执行成功，不等于广告确认消失；只有「已确认广告消失」才是确认口径（动作行与结果行经 eventId 关联）
- 脱敏说明: 手机号/身份证/邮箱/IPv4 在提交前后双层脱敏;屏幕内容不会上传;订阅与规则数据仅含包名/类名/选择器文本
