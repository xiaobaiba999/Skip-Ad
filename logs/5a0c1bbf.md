<!-- skip-ad-record:{"schema":2,"type":"engine-log","device":"5a0c1bbf","model":"OnePlus PLC110","android":"17","sdk":37,"ver":"2.1.20","code":91500,"ch":"72小时自动","at":"2026-12-19T03:43:27Z"} -->

## 0. 批次历史（本设备上传事务日志，最近 1 次）
| 时间 | 版本 | 动作 | 确认消失 | 未命中 | 失败 |
|---|---|---|---|---|---|
| 2026-12-19 11:43 | v2.1.20 | 1 | 1 | 7 | 0 |

## 1. 基本环境
- 应用: 开屏卫士 v2.1.20 (91500) · 通道 gkd
- 设备: OnePlus PLC110 (OP60EDL1), Android 17 (SDK 37)
- 上传设备号: 5a0c1bbf（安装内稳定随机标识，用于日志归并关联，非硬件标识）
- 引擎状态: 无障碍服务运行中
- 上传时前台应用: 
- 进程本次启动: 无障碍事件 2504 · 规则扫描 295 · 拦截总数(累计) 1
- 上传通道: 72小时自动
- 能耗估算: 762 µWh（事件 2504×0.22 + 扫描 295×0.72，系数估算非实测）

## 2. 最新触发记录（最多 30 条）
- [12-19 11:15:50] ⚡ 执行动作（百度网盘 · 开屏广告-全局 · 规则）：clickNode · 成功 {"kind":"action_performed","message":"⚡ 执行动作（百度网盘 · 开屏广告-全局 · 规则）：clickNode · 成功","actionType":"clickNode","result":true,"durationMs":14,"subsId":667,"subsVersi… · ✅已确认广告消失

## 3. 详细执行记录（引擎日志最近 120 条，时间正序；表内保留最近 1200 条）
- [12-19 11:13:27]ℹ️ 🧩 内嵌订阅已启用：id667的GKD订阅🚀（id=667 · 1014 款应用）
- [12-19 11:13:27]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-19 11:13:27]ℹ️ 📦 厂商预装应用补充规则已合入本地订阅（批次 v6）：新增 9 款：com.hihonor.cloudmusic、com.hihonor.youku.video、com.hihonor.health、cn.longniu.pages、com.chuange.youjia、com.yxl.medicinemanager、com.zhaopin.social、com.douban.frodo、com
- [12-19 11:13:27]ℹ️ 🛡️ 豆瓣开屏误触治理（#2237）：上游订阅坐标点击组已默认停用，官方安全规则（文本/控件面，无坐标）已合入本地订阅——需要坐标兜底可在订阅页按应用重开
- [12-19 11:13:27]ℹ️ 🛡️ 微信朋友圈误触治理（#2302）：上游订阅朋友圈规则组已默认停用（头像启发式坐标 + 任意页返回键 = 误触源），官方精准版已合入本地订阅（默认关：文字/结构点击 + 隐藏广告标记坐标限 3 次 + 返回键只救广告落地页）——需要朋友圈广告跳过的请在订阅页开启官方组
- [12-19 11:13:31]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-19 11:13:33]ℹ️ 🔔 发现新版本 v2.1.47（顶部横幅已提示，下载见「版本」页）
- [12-19 11:14:55]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-19 11:14:55]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-19 11:15:04]ℹ️ ⚙️ 后台隐藏 → 开
- [12-19 11:15:38]ℹ️ 🧱 规则未参与评估（com.UCMobile）：已停用组[分段广告-信息流广告/权限提示-通知权限/其他-请求添加桌面快捷方式弹窗] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-信息流广告","权限提示-通知权限","其他-请求添加桌面快捷方式弹窗"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-19 11:15:42]ℹ️ 🧭 应用暂无规则（com.coloros.assistantscreen）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-19 11:15:49]ℹ️ 🧱 规则未参与评估（com.baidu.netdisk）：已停用组[全屏广告-弹窗广告/局部广告-卡片广告/更新提示 等7组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告-弹窗广告","局部广告-卡片广告","更新提示","权限提示-通知权限","评价提示","局部广告-悬浮广告","分段广告-暂不开启自动备份"],"versionFilteredRules":0,"activityFilt…
- [12-19 11:15:50]ℹ️ ⚡ 执行动作（百度网盘 · 开屏广告-全局 · 规则）：clickNode · 成功 {"kind":"action_performed","message":"⚡ 执行动作（百度网盘 · 开屏广告-全局 · 规则）：clickNode · 成功","actionType":"clickNode","result":true,"durationMs":14,"subsId":667,"subsVersi…
- [12-19 11:16:05]ℹ️ 🧭 应用暂无规则（com.android.intentresolver）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-19 11:16:08]ℹ️ 🧱 规则未参与评估（com.tencent.mobileqq）：已停用组[局部广告/分段广告/功能类-设备登录授权 等21组] · 当前页面(JumpActivity)不适用规则 1 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["局部广告","分段广告","功能类-设备登录授权","功能类-自动[勾选]同意协议","功能类-自动[勾选]原图","功能类-自动点击查看原图","更新提示","更新提示-消息页面-顶部","局部广告-聊天页面广告","局部广告-可…
- [12-19 11:16:08]ℹ️ ✅ 跳过结果确认（com.baidu.netdisk · 开屏广告-全局 · 规则）：目标消失+页面切换 · 17480ms 内取得证据 · E1-2zeck {"eventId":"E1-2zeck","appId":"com.baidu.netdisk","activityId":"com.baidu.netdisk.advertise.ui.SplashAdActivity","groupName":"开屏广告-全局","ruleName":"","evidence":…
- [12-19 11:16:11]ℹ️ 🧭 应用暂无规则（com.baidu.input_oppo）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-19 11:16:16]ℹ️ ❓ 规则未命中（com.tencent.mobileqq）：88 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×88 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.tencent.mobileqq.activity.JumpActivity","windowStartMs":1797650168236,"scans":88,"statuses":{"not_matched":88},"groups":["订阅667·开屏广告"],"sampl…
- [12-19 11:16:22]ℹ️ 🧱 规则未参与评估（com.kuaishou.nebula）：已停用组[全屏广告-朋友推荐弹窗/全屏广告/全屏广告-个人主页弹窗 等10组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告-朋友推荐弹窗","全屏广告","全屏广告-个人主页弹窗","分段广告-悬浮广告","评价提示","功能类-刷到推广视频时[上滑]","局部广告-用户资料页广告","功能类-刷到直播时[上滑]","权限提示-通讯录权限","…
- [12-19 11:16:31]ℹ️ ❓ 规则未命中（com.kuaishou.nebula）：104 轮评估未命中 · 组[订阅667·开屏广告 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×92 · node_unavailable×12 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.detail.PhotoDetailActivity","windowStartMs":1797650182790,"scans":104,"statuses":{"not_matched":92,"node_unavailable":12},"gro…
- [12-19 11:16:53]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.kuaishou.nebula）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-19 11:19:43]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.kuaishou.nebula）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-19 11:19:48]ℹ️ 🧭 应用暂无规则（me.weishu.kernelsu）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-19 11:21:02]ℹ️ ❓ 规则未命中（com.kuaishou.nebula）：23 轮评估未命中 · 组[订阅667·开屏广告 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×20 · MatchTimeout×3 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1797650191054,"scans":23,"statuses":{"not_matched":20,"MatchTimeout":3},"groups":["订阅667·开屏广告","…
- [12-19 11:21:10]ℹ️ ❓ 规则未命中（com.kuaishou.nebula）：190 轮评估未命中 · 组[订阅667·开屏广告 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×190 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1797650462377,"scans":190,"statuses":{"not_matched":190},"groups":["订阅667·开屏广告","订阅667·更新提示-全局",…
- [12-19 11:21:39]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.kuaishou.nebula）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-19 11:22:39]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.kuaishou.nebula）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-19 11:23:45]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.kuaishou.nebula）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-19 11:25:29]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.kuaishou.nebula）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-19 11:28:19]ℹ️ 🧱 规则未参与评估（com.kuaishou.nebula）：已停用组[全屏广告-朋友推荐弹窗/全屏广告/全屏广告-个人主页弹窗 等10组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告-朋友推荐弹窗","全屏广告","全屏广告-个人主页弹窗","分段广告-悬浮广告","评价提示","功能类-刷到推广视频时[上滑]","局部广告-用户资料页广告","功能类-刷到直播时[上滑]","权限提示-通讯录权限","…
- [12-19 11:28:19]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.kuaishou.nebula）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-19 11:37:36]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.kuaishou.nebula）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-19 11:38:54]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.kuaishou.nebula）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-19 11:40:00]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.kuaishou.nebula）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-19 11:41:54]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.kuaishou.nebula）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-19 11:42:54]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.kuaishou.nebula）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-19 11:43:27]ℹ️ ❓ 规则未命中（com.UCMobile）：107 轮评估未命中 · 组[订阅667·开屏广告 / 订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×94 · query_child_unavailable×1 · node_unavailable×12 · 样本[规则0] ——上传日志可帮我们补规则 {"windowStartMs":1797650138493,"scans":107,"statuses":{"not_matched":94,"query_child_unavailable":1,"node_unavailable":12},"groups":["订阅667·开屏广告","订阅667·开屏广告-全局…
- [12-19 11:43:27]ℹ️ ❓ 规则未命中（com.tencent.mobileqq）：3 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×3 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.tencent.mobileqq.activity.SplashActivity","windowStartMs":1797650176666,"scans":3,"statuses":{"not_matched":3},"groups":["订阅667·开屏广告"],"sampl…
- [12-19 11:43:27]ℹ️ ❓ 规则未命中（com.kuaishou.nebula）：26 轮评估未命中（节流汇总：1 窗口同款 · 自 1797650470473） · 组[订阅667·开屏广告 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×23 · MatchTimeout×3 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1797650470473,"scans":26,"statuses":{"not_matched":23,"MatchTimeout":3},"groups":["订阅667·开屏广告","…

## 4. 异常与失败
（窗口内无警告/错误级记录）
- 上次崩溃堆栈: 无

## 5. 统计摘要
- 详细窗口(120 条内): 执行动作 1 · 动作失败 0 · 匹配未命中汇总 7 · 记录共 40 条
- 失败原因链: 规则未参与评估 7 · 点击后广告疑似仍在 0 · 引擎闸门拦截 12
- 跳过结果链: 已确认广告消失 1 · 结果未确认 0（eventId 关联动作行）
- 匹配性能窗口(最近样本): 事件→动作 52/52(n=1) · 动作API耗时 14/14(n=1)（p50/p95, ms）
- 应用触发榜: 百度网盘(com.baidu.netdisk) 1 次（动作执行口径，非确认跳过）

## 6. 日志说明
- 采集范围: 详细引擎日志表(上限 1200 条,本次取最近 120 条) + 触发记录表(上限 500 条,本次取 30 条) + 崩溃存档(≤20 份,非删除式读取)
- 统计口径: 「进程本次启动」计数为本次进程生命周期累计;「窗口」指本次上传所取日志条数范围;能耗口径与 7.15.14 一致(系数估算,非实测)
- 失败诊断链: 规则未参与评估(停用/不兼容/版本门槛/页面不适用) · 规则未命中(含首个未命中样本) · 动作失败(细分节点不可见/拒绝点击/手势缺失) · 点击后广告疑似仍在(代理信号) · 引擎闸门拦截
- 跳过结果状态机(v8.1.1): 动作成功后 8s 观察窗内——同规则不再命中或页面切换 → splash_dismissed；无后续证据 → result_unknown；同规则再次命中 → action_no_effect 链。同一 eventId 贯穿动作行与结果行
- 性能口径: p50/p95 为最近 64 个样本的分布，事件→动作为「事件到达→动作完成」粗口径（含排队），扫描→命中为单轮扫描内首个命中耗时
- 口径说明(v8.1.8): 「执行动作/触发/累计触发」= 动作执行成功，不等于广告确认消失；只有「已确认广告消失」才是确认口径（动作行与结果行经 eventId 关联）
- 脱敏说明: 手机号/身份证/邮箱/IPv4 在提交前后双层脱敏;屏幕内容不会上传;订阅与规则数据仅含包名/类名/选择器文本
