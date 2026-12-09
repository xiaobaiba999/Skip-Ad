<!-- skip-ad-record:{"schema":2,"type":"engine-log","device":"b8c3fa4c","model":"OnePlus PJE110","android":"15","sdk":35,"ver":"2.1.17","code":91200,"ch":"72小时自动","at":"2026-12-09T19:20:22Z"} -->

## 0. 批次历史（本设备上传事务日志，最近 1 次）
| 时间 | 版本 | 动作 | 确认消失 | 未命中 | 失败 |
|---|---|---|---|---|---|
| 2026-12-10 03:20 | v2.1.17 | 0 | 0 | 12 | 0 |

## 1. 基本环境
- 应用: 开屏卫士 v2.1.17 (91200) · 通道 gkd
- 设备: OnePlus PJE110 (OP5CF9L1), Android 15 (SDK 35)
- 上传设备号: b8c3fa4c（安装内稳定随机标识，用于日志归并关联，非硬件标识）
- 引擎状态: 无障碍服务运行中
- 上传时前台应用: 
- 进程本次启动: 无障碍事件 1697 · 规则扫描 347 · 拦截总数(累计) 0
- 上传通道: 72小时自动
- 能耗估算: 622 µWh（事件 1697×0.22 + 扫描 347×0.72，系数估算非实测）

## 2. 最新触发记录（最多 30 条）
（暂无触发记录：引擎尚未成功执行任何规则——结合第 3 节匹配未命中汇总可定位原因）

## 3. 详细执行记录（引擎日志最近 120 条，时间正序；表内保留最近 1200 条）
- [12-10 02:41:37]ℹ️ 🧩 内嵌订阅已启用：id667的GKD订阅🚀（id=667 · 1014 款应用）
- [12-10 02:41:37]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-10 02:41:37]ℹ️ 📦 厂商预装应用补充规则已合入本地订阅（批次 v3）：新增 7 款：com.hihonor.cloudmusic、com.hihonor.youku.video、com.hihonor.health、cn.longniu.pages、com.chuange.youjia、com.yxl.medicinemanager、com.zhaopin.social——可在订阅页查看或删除
- [12-10 02:41:37]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-10 02:41:42]ℹ️ 🔔 发现新版本 v2.1.28（顶部横幅已提示，下载见「版本」页）
- [12-10 02:45:13]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-10 02:45:15]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-10 02:45:43]ℹ️ 🧭 应用暂无规则（com.oplus.notificationmanager）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-10 02:46:32]ℹ️ 🧱 规则未参与评估（com.dragon.read）：已停用组[更新提示/局部广告-首页右侧悬浮广告/全屏广告 等15组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["更新提示","局部广告-首页右侧悬浮广告","全屏广告","全屏广告-阅读页面关注作者弹窗","分段广告-阅读页面广告","评价提示-请求好评弹窗","权限提示-通知权限","功能类-误入直播后自动[退出]","功能类-看广告自动领…
- [12-10 02:46:40]ℹ️ ❓ 规则未命中（com.dragon.read）：86 轮评估未命中 · 组[订阅667·开屏广告 / 订阅667·青少年模式-全局] · not_matched×79 · node_unavailable×7 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.reader.ui.ReaderActivity","windowStartMs":1796841992237,"scans":86,"statuses":{"not_matched":79,"node_unavailable":7},"groups":["…
- [12-10 02:46:48]ℹ️ ❓ 规则未命中（com.dragon.read）：42 轮评估未命中 · 组[订阅667·青少年模式-全局 / 订阅667·开屏广告] · not_matched×39 · node_unavailable×3 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.pages.main.MainFragmentActivity","windowStartMs":1796842000416,"scans":42,"statuses":{"not_matched":39,"node_unavailable":3},"gro…
- [12-10 02:47:15]ℹ️ 🧭 应用暂无规则（com.quark.browser）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-10 02:47:15]ℹ️ 🧱 规则未参与评估（com.quark.browser）：已停用组[其他-设置默认浏览器提示/更新提示/全屏广告-弹窗广告 等4组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["其他-设置默认浏览器提示","更新提示","全屏广告-弹窗广告","局部广告"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-10 02:47:32]ℹ️ ❓ 规则未命中（com.huati）：41 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×34 · node_unavailable×5 · query_child_unavailable×2 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.huluxia.ui.bbs.SoftwareCategoryActivity","windowStartMs":1796842030362,"scans":41,"statuses":{"not_matched":34,"node_unavailable":5,"query_ch…
- [12-10 02:47:40]ℹ️ ❓ 规则未命中（com.huati）：151 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×126 · node_unavailable×25 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.huluxia.ui.bbs.SoftwareCategoryActivity","windowStartMs":1796842052010,"scans":151,"statuses":{"not_matched":126,"node_unavailable":25},"grou…
- [12-10 02:47:44]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.huati）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-10 02:48:30]ℹ️ 🧭 应用暂无规则（com.oplus.appdetail）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-10 02:48:30]ℹ️ 🧱 规则未参与评估（com.oplus.appdetail）：已停用组[功能类-自动安装应用/功能类-安装中高风险应用] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动安装应用","功能类-安装中高风险应用"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-10 02:50:03]ℹ️ ❓ 规则未命中（com.huati）：40 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×30 · node_unavailable×5 · MatchTimeout×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.huluxia.ui.bbs.TopicAndUserSearchActivity","windowStartMs":1796842060086,"scans":40,"statuses":{"not_matched":30,"node_unavailable":5,"MatchT…
- [12-10 02:50:22]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.huati）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-10 02:51:37]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.huati）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-10 02:52:37]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.huati）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-10 02:52:53]ℹ️ ❓ 规则未命中（com.yunget.app）：128 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×108 · node_unavailable×20 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.yunget.app.MainActivity","windowStartMs":1796842019365,"scans":128,"statuses":{"not_matched":108,"node_unavailable":20},"groups":["订阅667·开屏广告…
- [12-10 02:53:01]ℹ️ ❓ 规则未命中（com.yunget.app）：175 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×167 · query_child_unavailable×8 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.yunget.app.MainActivity","windowStartMs":1796842373989,"scans":175,"statuses":{"not_matched":167,"query_child_unavailable":8},"groups":["订阅66…
- [12-10 02:53:46]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.huati）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-10 02:54:46]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.huati）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-10 02:55:48]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.huati）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-10 02:56:06]ℹ️ 🧱 规则未参与评估（com.luna.music）：已停用组[更新提示/全屏广告-VIP弹窗/功能类-全自动看广告领VIP 等10组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["更新提示","全屏广告-VIP弹窗","功能类-全自动看广告领VIP","功能类-看广告自动[静音]","评价提示-评分弹窗","局部广告-悬浮窗广告","其他-关闭[更多直播]推荐","功能类-全自动看广告领VIP_单日","局部…
- [12-10 02:56:14]ℹ️ ❓ 规则未命中（com.luna.music）：36 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×34 · node_unavailable×2 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.luna.biz.main.main.MainActivity","windowStartMs":1796842566039,"scans":36,"statuses":{"not_matched":34,"node_unavailable":2},"groups":["订阅667…
- [12-10 02:56:23]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-10 02:56:23]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-10 03:20:22]ℹ️ ❓ 规则未命中（com.dragon.read）：74 轮评估未命中 · 组[订阅667·青少年模式-全局 / 订阅667·开屏广告] · not_matched×74 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.pages.main.MainFragmentActivity","windowStartMs":1796842008422,"scans":74,"statuses":{"not_matched":74},"groups":["订阅667·青少年模式-全局…
- [12-10 03:20:22]ℹ️ ❓ 规则未命中（com.yunget.app）：45 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×34 · query_child_unavailable×6 · MatchTimeout×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.yunget.app.MainActivity","windowStartMs":1796842381991,"scans":45,"statuses":{"not_matched":34,"query_child_unavailable":6,"MatchTimeout":5},…
- [12-10 03:20:22]ℹ️ ❓ 规则未命中（com.huati）：268 轮评估未命中（节流汇总：4 窗口同款 · 自 1796842203726） · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×221 · query_child_unavailable×5 · node_unavailable×26 · MatchTimeout×16 · {"activityId":"com.huluxia.ui.bbs.SoftwareCategoryActivity","windowStartMs":1796842203726,"scans":268,"statuses":{"not_matched":221,"query_child_unavailable":5,…
- [12-10 03:20:22]ℹ️ ❓ 规则未命中（com.luna.music）：27 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×25 · MatchTimeout×2 · 样本[规则1] ——上传日志可帮我们补规则 {"activityId":"com.luna.biz.main.main.MainActivity","windowStartMs":1796842574246,"scans":27,"statuses":{"not_matched":25,"MatchTimeout":2},"groups":["订阅667·开屏广…

## 4. 异常与失败
（窗口内无警告/错误级记录）
- 上次崩溃堆栈: 无

## 5. 统计摘要
- 详细窗口(120 条内): 执行动作 0 · 动作失败 0 · 匹配未命中汇总 12 · 记录共 35 条
- 失败原因链: 规则未参与评估 7 · 点击后广告疑似仍在 0 · 引擎闸门拦截 8
- 应用触发榜: 暂无触发

## 6. 日志说明
- 采集范围: 详细引擎日志表(上限 1200 条,本次取最近 120 条) + 触发记录表(上限 500 条,本次取 30 条) + 崩溃存档(≤20 份,非删除式读取)
- 统计口径: 「进程本次启动」计数为本次进程生命周期累计;「窗口」指本次上传所取日志条数范围;能耗口径与 7.15.14 一致(系数估算,非实测)
- 失败诊断链: 规则未参与评估(停用/不兼容/版本门槛/页面不适用) · 规则未命中(含首个未命中样本) · 动作失败(细分节点不可见/拒绝点击/手势缺失) · 点击后广告疑似仍在(代理信号) · 引擎闸门拦截
- 跳过结果状态机(v8.1.1): 动作成功后 8s 观察窗内——同规则不再命中或页面切换 → splash_dismissed；无后续证据 → result_unknown；同规则再次命中 → action_no_effect 链。同一 eventId 贯穿动作行与结果行
- 性能口径: p50/p95 为最近 64 个样本的分布，事件→动作为「事件到达→动作完成」粗口径（含排队），扫描→命中为单轮扫描内首个命中耗时
- 口径说明(v8.1.8): 「执行动作/触发/累计触发」= 动作执行成功，不等于广告确认消失；只有「已确认广告消失」才是确认口径（动作行与结果行经 eventId 关联）
- 脱敏说明: 手机号/身份证/邮箱/IPv4 在提交前后双层脱敏;屏幕内容不会上传;订阅与规则数据仅含包名/类名/选择器文本
