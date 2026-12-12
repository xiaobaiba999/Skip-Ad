<!-- skip-ad-record:{"schema":2,"type":"engine-log","device":"2fea5cb5","model":"Xiaomi Mi 10","android":"13","sdk":33,"ver":"2.1.32","code":96300,"ch":"72小时自动","at":"2026-12-12T05:37:34Z"} -->

## 0. 批次历史（本设备上传事务日志，最近 1 次）
| 时间 | 版本 | 动作 | 确认消失 | 未命中 | 失败 |
|---|---|---|---|---|---|
| 2026-12-12 13:37 | v2.1.32 | 0 | 0 | 5 | 0 |

## 1. 基本环境
- 应用: 开屏卫士 v2.1.32 (96300) · 通道 gkd
- 设备: Xiaomi Mi 10 (umi), Android 13 (SDK 33)
- 上传设备号: 2fea5cb5（安装内稳定随机标识，用于日志归并关联，非硬件标识）
- 引擎状态: 无障碍服务运行中
- 上传时前台应用: 
- 进程本次启动: 无障碍事件 1717 · 规则扫描 47 · 拦截总数(累计) 0
- 上传通道: 72小时自动
- 能耗估算: 410 µWh（事件 1717×0.22 + 扫描 47×0.72，系数估算非实测）

## 2. 最新触发记录（最多 30 条）
（暂无触发记录：引擎尚未成功执行任何规则——结合第 3 节匹配未命中汇总可定位原因）

## 3. 详细执行记录（引擎日志最近 120 条，时间正序；表内保留最近 1200 条）
- [12-12 08:00:27]ℹ️ 🧩 内嵌订阅已启用：id667的GKD订阅🚀（id=667 · 1014 款应用）
- [12-12 08:00:27]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-12 08:00:27]ℹ️ 📦 厂商预装应用补充规则已合入本地订阅（批次 v6）：新增 9 款：com.hihonor.cloudmusic、com.hihonor.youku.video、com.hihonor.health、cn.longniu.pages、com.chuange.youjia、com.yxl.medicinemanager、com.zhaopin.social、com.douban.frodo、com
- [12-12 08:00:27]ℹ️ 🛡️ 豆瓣开屏误触治理（#2237）：上游订阅坐标点击组已默认停用，官方安全规则（文本/控件面，无坐标）已合入本地订阅——需要坐标兜底可在订阅页按应用重开
- [12-12 08:00:27]ℹ️ 🛡️ 微信朋友圈误触治理（#2302）：上游订阅朋友圈规则组已默认停用（头像启发式坐标 + 任意页返回键 = 误触源），官方精准版已合入本地订阅（默认关：文字/结构点击 + 隐藏广告标记坐标限 3 次 + 返回键只救广告落地页）——需要朋友圈广告跳过的请在订阅页开启官方组
- [12-12 08:00:29]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-12 08:01:59]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-12 08:01:59]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-12 08:02:51]ℹ️ ⚙️ 后台隐藏 → 开
- [12-12 08:02:54]ℹ️ 🧭 应用暂无规则（com.miui.personalassistant）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-12 08:02:58]ℹ️ 🧭 应用暂无规则（com.miui.securitycenter）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-12 08:02:58]ℹ️ 🧱 规则未参与评估（com.miui.securitycenter）：已停用组[功能类-USB安装应用,自动点击[继续安装]/功能类-禁止获取定位/功能类-使用返回退出时直接点击[退出] 等10组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-USB安装应用,自动点击[继续安装]","功能类-禁止获取定位","功能类-使用返回退出时直接点击[退出]","功能类-电量已低于20%","功能类-高敏感权限自动确定","功能类-应用信息页-自启动提示","功能类-自动允…
- [12-12 08:03:15]ℹ️ ❓ 规则未命中（com.kylin.read）：66 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · query_child_unavailable×2 · not_matched×59 · node_unavailable×5 · 样本[规则2] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.ad.openingscreenad.OpeningScreenADActivity","windowStartMs":1797033787035,"scans":66,"statuses":{"query_child_unavailable":2,"not…
- [12-12 08:16:00]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.kylin.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 08:18:00]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.kylin.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 08:19:00]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.kylin.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 08:20:15]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-12 13:36:52]ℹ️ ❓ 规则未命中（com.kylin.read）：22 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×13 · MatchTimeout×9 · 样本[规则1] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.component.shortvideo.impl.ShortSeriesActivity","windowStartMs":1797033795043,"scans":22,"statuses":{"not_matched":13,"MatchTimeou…
- [12-12 13:37:04]ℹ️ ❓ 规则未命中（com.rcsHqLxGDvackDYw.DVZNxpFTYbUzCSOU）：92 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×70 · node_unavailable×22 · 样本[规则0] ——上传日志可帮我们补规则 {"windowStartMs":1797053815843,"scans":92,"statuses":{"not_matched":70,"node_unavailable":22},"groups":["订阅667·开屏广告-全局","订阅667·更新提示-全局","订阅667·青少年模式-全局"],"sampl…
- [12-12 13:37:09]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.rcsHqLxGDvackDYw.DVZNxpFTYbUzCSOU）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 13:37:34]ℹ️ ❓ 规则未命中（com.kylin.read）：15 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×15 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.component.shortvideo.impl.ShortSeriesActivity","windowStartMs":1797053812010,"scans":15,"statuses":{"not_matched":15},"groups":["…
- [12-12 13:37:34]ℹ️ ❓ 规则未命中（com.rcsHqLxGDvackDYw.DVZNxpFTYbUzCSOU）：25 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · node_unavailable×8 · not_matched×11 · MatchTimeout×6 ——上传日志可帮我们补规则 {"activityId":"com.rcsHqLxGDvackDYw.DVZNxpFTYbUzCSOU.MainActivity","windowStartMs":1797053824231,"scans":25,"statuses":{"node_unavailable":8,"not_matched":11,"M…

## 4. 异常与失败
（窗口内无警告/错误级记录）
- 上次崩溃堆栈: 无

## 5. 统计摘要
- 详细窗口(120 条内): 执行动作 0 · 动作失败 0 · 匹配未命中汇总 5 · 记录共 22 条
- 失败原因链: 规则未参与评估 4 · 点击后广告疑似仍在 0 · 引擎闸门拦截 4
- 应用触发榜: 暂无触发

## 6. 日志说明
- 采集范围: 详细引擎日志表(上限 1200 条,本次取最近 120 条) + 触发记录表(上限 500 条,本次取 30 条) + 崩溃存档(≤20 份,非删除式读取)
- 统计口径: 「进程本次启动」计数为本次进程生命周期累计;「窗口」指本次上传所取日志条数范围;能耗口径与 7.15.14 一致(系数估算,非实测)
- 失败诊断链: 规则未参与评估(停用/不兼容/版本门槛/页面不适用) · 规则未命中(含首个未命中样本) · 动作失败(细分节点不可见/拒绝点击/手势缺失) · 点击后广告疑似仍在(代理信号) · 引擎闸门拦截
- 跳过结果状态机(v8.1.1): 动作成功后 8s 观察窗内——同规则不再命中或页面切换 → splash_dismissed；无后续证据 → result_unknown；同规则再次命中 → action_no_effect 链。同一 eventId 贯穿动作行与结果行
- 性能口径: p50/p95 为最近 64 个样本的分布，事件→动作为「事件到达→动作完成」粗口径（含排队），扫描→命中为单轮扫描内首个命中耗时
- 口径说明(v8.1.8): 「执行动作/触发/累计触发」= 动作执行成功，不等于广告确认消失；只有「已确认广告消失」才是确认口径（动作行与结果行经 eventId 关联）
- 脱敏说明: 手机号/身份证/邮箱/IPv4 在提交前后双层脱敏;屏幕内容不会上传;订阅与规则数据仅含包名/类名/选择器文本
