<!-- skip-ad-record:{"schema":2,"type":"engine-log","device":"c671cdfe","model":"OPPO PKB110","android":"17","sdk":37,"ver":"2.1.21","code":91600,"ch":"72小时自动","at":"2026-12-08T13:04:50Z"} -->

## 0. 批次历史（本设备上传事务日志，最近 1 次）
| 时间 | 版本 | 动作 | 确认消失 | 未命中 | 失败 |
|---|---|---|---|---|---|
| 2026-12-08 21:04 | v2.1.21 | 1 | 0 | 24 | 0 |

## 1. 基本环境
- 应用: 开屏卫士 v2.1.21 (91600) · 通道 gkd
- 设备: OPPO PKB110 (OP5A3DL1), Android 17 (SDK 37)
- 上传设备号: c671cdfe（安装内稳定随机标识，用于日志归并关联，非硬件标识）
- 引擎状态: 无障碍服务运行中
- 上传时前台应用: 
- 进程本次启动: 无障碍事件 1715 · 规则扫描 365 · 拦截总数(累计) 1
- 上传通道: 72小时自动
- 能耗估算: 639 µWh（事件 1715×0.22 + 扫描 365×0.72，系数估算非实测）

## 2. 最新触发记录（最多 30 条）
- [12-08 20:57:50] ⚡ 执行动作（支付宝 · 功能类-支付后自动点击完成 · 规则）：clickNode · 成功 {"kind":"action_performed","message":"⚡ 执行动作（支付宝 · 功能类-支付后自动点击完成 · 规则）：clickNode · 成功","actionType":"clickNode","result":true,"durationMs":77,"subsId":667,"subs… · ❔结果未确认

## 3. 详细执行记录（引擎日志最近 120 条，时间正序；表内保留最近 1200 条）
- [12-08 20:31:06]ℹ️ 🧩 内嵌订阅已启用：id667的GKD订阅🚀（id=667 · 1013 款应用）
- [12-08 20:31:06]ℹ️ 🧩 内嵌订阅已启用：奥怪的GKD订阅（id=86 · 72 款应用）
- [12-08 20:31:06]ℹ️ 🧩 内嵌订阅已启用：甘霖的GKD订阅（id=233 · 610 款应用）
- [12-08 20:31:06]ℹ️ 🧩 规则源就绪：3 个内嵌订阅已启用，规则引擎进入监听
- [12-08 20:31:10]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-08 20:31:31]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-08 20:31:31]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-08 20:31:32]ℹ️ 🧱 规则未参与评估（com.android.launcher）：已停用组[其他-番茄免费小说-添加至桌面] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["其他-番茄免费小说-添加至桌面"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-08 20:31:35]ℹ️ 🧭 应用暂无规则（com.oplus.notificationmanager）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-08 20:31:39]ℹ️ 🧭 应用暂无规则（com.oplus.battery）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-08 20:32:05]ℹ️ 🧭 应用暂无规则（com.coloros.assistantscreen）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-08 20:32:16]ℹ️ ❓ 规则未命中（com.qksyih.fuo）：303 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅86·开屏广告 / 订阅233·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅233·青少年模式-全局 / 订阅667·青少年模式-全局 / 订阅233·更新提示-全局] · query_child_unavailable×7 · not_matched×262 · Matc {"windowStartMs":1796733128317,"scans":303,"statuses":{"query_child_unavailable":7,"not_matched":262,"MatchDelay":6,"node_unavailable":28},"groups":["订阅667·开屏广告…
- [12-08 20:32:45]ℹ️ ❓ 规则未命中（com.qksyih.fuo）：115 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅86·开屏广告 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局 / 订阅233·开屏广告-全局 / 订阅233·青少年模式-全局 / 订阅233·更新提示-全局] · not_matched×70 · node_unavailable×13 · MatchTimeou {"windowStartMs":1796733136333,"scans":115,"statuses":{"not_matched":70,"node_unavailable":13,"MatchTimeout":32},"groups":["订阅667·开屏广告-全局","订阅86·开屏广告","订阅667·更新…
- [12-08 20:32:53]ℹ️ ❓ 规则未命中（com.qksyih.fuo）：108 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅86·开屏广告 / 订阅233·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅233·青少年模式-全局 / 订阅667·青少年模式-全局 / 订阅233·更新提示-全局] · not_matched×97 · query_root_unavailable×3 · MatchD {"windowStartMs":1796733165170,"scans":108,"statuses":{"not_matched":97,"query_root_unavailable":3,"MatchDelay":8},"groups":["订阅667·开屏广告-全局","订阅86·开屏广告","订阅233·…
- [12-08 20:33:01]ℹ️ ❓ 规则未命中（com.qksyih.fuo）：252 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅86·开屏广告 / 订阅233·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅233·青少年模式-全局 / 订阅667·青少年模式-全局 / 订阅233·更新提示-全局] · not_matched×219 · MatchDelay×14 · node_unavailable {"windowStartMs":1796733173605,"scans":252,"statuses":{"not_matched":219,"MatchDelay":14,"node_unavailable":18,"query_child_unavailable":1},"groups":["订阅667·开屏广…
- [12-08 20:33:19]ℹ️ 🧭 应用暂无规则（com.oplus.appdetail）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-08 20:33:19]ℹ️ 🧱 规则未参与评估（com.oplus.appdetail）：已停用组[功能类-自动安装应用/功能类-安装中高风险应用/功能类-自动安装应用] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动安装应用","功能类-安装中高风险应用","功能类-自动安装应用"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-08 20:33:27]ℹ️ 🧭 应用暂无规则（com.oplus.securitykeyboard）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-08 20:33:33]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-08 20:33:33]ℹ️ 🧩 本地订阅已自动启用（官方补充规则与自定义规则的载体——修复 v2.1.1 起默认关闭从未生效的缺陷）
- [12-08 20:33:33]ℹ️ 🧹 已自动移除内嵌订阅 #233（订阅择优收敛：该源约两个月未更新且日志实证评估负载最高、跳过产出最低，v8.1.8 起卫士最多保留两个订阅源。如仍需要可在订阅页手动重新添加）
- [12-08 20:33:33]ℹ️ 🧹 已自动移除内嵌订阅 #86（订阅择优收敛：该源约两个月未更新且日志实证评估负载最高、跳过产出最低，v8.1.8 起卫士最多保留两个订阅源。如仍需要可在订阅页手动重新添加）
- [12-08 20:33:33]ℹ️ 🧭 内嵌订阅更新通道迁移（id=667）：历史通道在大陆部分运营商网络不可达（订阅更新失败多设备实测），已切换至大陆可达通道——下次订阅更新生效
- [12-08 20:33:33]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-08 20:33:33]ℹ️ 📦 厂商预装应用补充规则已合入本地订阅（批次 v6）：新增 9 款：com.hihonor.cloudmusic、com.hihonor.youku.video、com.hihonor.health、cn.longniu.pages、com.chuange.youjia、com.yxl.medicinemanager、com.zhaopin.social、com.douban.frodo、com
- [12-08 20:33:33]ℹ️ 🛡️ 豆瓣开屏误触治理（#2237）：上游订阅坐标点击组已默认停用，官方安全规则（文本/控件面，无坐标）已合入本地订阅——需要坐标兜底可在订阅页按应用重开
- [12-08 20:33:33]ℹ️ 🛡️ 微信朋友圈误触治理（#2302）：上游订阅朋友圈规则组已默认停用（头像启发式坐标 + 任意页返回键 = 误触源），官方精准版已合入本地订阅（默认关：文字/结构点击 + 隐藏广告标记坐标限 3 次 + 返回键只救广告落地页）——需要朋友圈广告跳过的请在订阅页开启官方组
- [12-08 20:34:05]ℹ️ 🧭 应用暂无规则（com.oplus.safecenter）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-08 20:34:28]ℹ️ ⚙️ 跳过触发提示 → 关
- [12-08 20:34:35]ℹ️ 🧭 应用暂无规则（com.oplus.battery）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-08 20:34:38]ℹ️ 🧭 应用暂无规则（com.coloros.assistantscreen）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-08 20:34:40]ℹ️ 🧭 应用暂无规则（com.tencent.wetype）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-08 20:35:39]ℹ️ 🧱 规则未参与评估（com.tencent.mm）：已停用组[分段广告-朋友圈广告/分段广告-朋友圈广告] · 当前页面(LauncherUI)不适用规则 54 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-朋友圈广告","分段广告-朋友圈广告"],"versionFilteredRules":0,"activityFilteredRules":54}
- [12-08 20:35:51]ℹ️ 🧱 规则未参与评估（com.smile.gifmaker）：当前页面(HomeActivity)不适用规则 2 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":[],"versionFilteredRules":0,"activityFilteredRules":2}
- [12-08 20:35:59]ℹ️ ❓ 规则未命中（com.smile.gifmaker）：107 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局 / 订阅667·全屏广告-红包弹窗 / 订阅667·局部广告-首页左侧红包悬浮控件 / 订阅667·功能类-推荐关注 / 订阅667·评价提示 / 订阅667·分段广告-信息流广告] · query_child_unav {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1796733351189,"scans":107,"statuses":{"query_child_unavailable":6,"not_matched":81,"Prerequisite…
- [12-08 20:36:08]ℹ️ ❓ 规则未命中（com.smile.gifmaker）：154 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局 / 订阅667·全屏广告-红包弹窗 / 订阅667·局部广告-首页左侧红包悬浮控件 / 订阅667·功能类-推荐关注 / 订阅667·评价提示 / 订阅667·分段广告-信息流广告] · not_matched×71 · {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1796733359434,"scans":154,"statuses":{"not_matched":71,"PrerequisitePending":12,"MatchTimeout":6…
- [12-08 20:36:55]ℹ️ ⚙️ 后台隐藏 → 开
- [12-08 20:36:57]ℹ️ ❓ 规则未命中（com.kencao.volumebooster.app）：104 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×92 · query_child_unavailable×2 · node_unavailable×10 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.volume.booster.ui.SplashActivity","windowStartMs":1796733400674,"scans":104,"statuses":{"not_matched":92,"query_child_unavailable":2,"node_un…
- [12-08 20:36:58]ℹ️ ❓ 规则未命中（com.smile.gifmaker）：92 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局 / 订阅667·全屏广告-红包弹窗 / 订阅667·局部广告-首页左侧红包悬浮控件 / 订阅667·功能类-推荐关注 / 订阅667·评价提示 / 订阅667·分段广告-信息流广告] · MatchTimeout×49 · {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1796733368897,"scans":92,"statuses":{"MatchTimeout":49,"not_matched":33,"PrerequisitePending":6,…
- [12-08 20:40:20]ℹ️ ❓ 规则未命中（com.smile.gifmaker）：56 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局 / 订阅667·全屏广告-红包弹窗 / 订阅667·局部广告-首页左侧红包悬浮控件 / 订阅667·功能类-推荐关注 / 订阅667·评价提示 / 订阅667·分段广告-信息流广告] · not_matched×52 ·  {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1796733418969,"scans":56,"statuses":{"not_matched":52,"PrerequisitePending":4},"groups":["订阅667·…
- [12-08 20:40:28]ℹ️ ❓ 规则未命中（com.smile.gifmaker）：169 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×164 · node_unavailable×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.detail.PhotoDetailActivity","windowStartMs":1796733620175,"scans":169,"statuses":{"not_matched":164,"node_unavailable":5},"gro…
- [12-08 20:40:42]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-08 20:41:42]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-08 20:41:43]ℹ️ ❓ 规则未命中（com.smile.gifmaker）：80 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×54 · node_unavailable×15 · query_child_unavailable×6 · MatchTimeout×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.detail.PhotoDetailActivity","windowStartMs":1796733628181,"scans":80,"statuses":{"not_matched":54,"node_unavailable":15,"query…
- [12-08 20:41:52]ℹ️ ❓ 规则未命中（com.smile.gifmaker）：28 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局 / 订阅667·全屏广告-红包弹窗 / 订阅667·局部广告-首页左侧红包悬浮控件 / 订阅667·功能类-推荐关注 / 订阅667·评价提示 / 订阅667·分段广告-信息流广告] · MatchTimeout×14 · {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1796733703151,"scans":28,"statuses":{"MatchTimeout":14,"query_child_unavailable":4,"not_matched"…
- [12-08 20:42:00]ℹ️ ❓ 规则未命中（com.smile.gifmaker）：28 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局 / 订阅667·全屏广告-红包弹窗 / 订阅667·局部广告-首页左侧红包悬浮控件 / 订阅667·功能类-推荐关注 / 订阅667·评价提示 / 订阅667·分段广告-信息流广告] · MatchTimeout×14 · {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1796733712014,"scans":28,"statuses":{"MatchTimeout":14,"query_child_unavailable":4,"not_matched"…
- [12-08 20:42:25]ℹ️ ❓ 规则未命中（com.smile.gifmaker）：28 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局 / 订阅667·全屏广告-红包弹窗 / 订阅667·局部广告-首页左侧红包悬浮控件 / 订阅667·功能类-推荐关注 / 订阅667·评价提示 / 订阅667·分段广告-信息流广告] · MatchTimeout×14 · {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1796733720618,"scans":28,"statuses":{"MatchTimeout":14,"query_child_unavailable":4,"not_matched"…
- [12-08 20:57:17]ℹ️ 🧱 规则未参与评估（com.smile.gifmaker）：当前页面(HomeActivity)不适用规则 2 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":[],"versionFilteredRules":0,"activityFilteredRules":2}
- [12-08 20:57:23]ℹ️ ❓ 规则未命中（com.smile.gifmaker）：35 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局 / 订阅667·全屏广告-红包弹窗 / 订阅667·局部广告-首页左侧红包悬浮控件 / 订阅667·功能类-推荐关注 / 订阅667·评价提示 / 订阅667·分段广告-信息流广告] · MatchTimeout×21 · {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1796733745065,"scans":35,"statuses":{"MatchTimeout":21,"not_matched":10,"PrerequisitePending":2,…
- [12-08 20:57:31]ℹ️ ❓ 规则未命中（com.smile.gifmaker）：263 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局 / 订阅667·全屏广告-红包弹窗 / 订阅667·局部广告-首页左侧红包悬浮控件 / 订阅667·功能类-推荐关注 / 订阅667·评价提示 / 订阅667·分段广告-信息流广告] · not_matched×210  {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1796734643135,"scans":263,"statuses":{"not_matched":210,"PrerequisitePending":23,"node_unavailab…
- [12-08 20:57:39]ℹ️ ❓ 规则未命中（com.smile.gifmaker）：70 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局 / 订阅667·全屏广告-红包弹窗 / 订阅667·局部广告-首页左侧红包悬浮控件 / 订阅667·功能类-推荐关注 / 订阅667·评价提示 / 订阅667·分段广告-信息流广告] · MatchTimeout×35 · {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1796734651698,"scans":70,"statuses":{"MatchTimeout":35,"not_matched":30,"PrerequisitePending":5}…
- [12-08 20:57:48]ℹ️ 🧱 规则未参与评估（com.eg.android.AlipayGphone）：当前页面(SchemeLauncherActivity)不适用规则 52 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":[],"versionFilteredRules":0,"activityFilteredRules":52}
- [12-08 20:57:50]ℹ️ ⚡ 执行动作（支付宝 · 功能类-支付后自动点击完成 · 规则）：clickNode · 成功 {"kind":"action_performed","message":"⚡ 执行动作（支付宝 · 功能类-支付后自动点击完成 · 规则）：clickNode · 成功","actionType":"clickNode","result":true,"durationMs":77,"subsId":667,"subs…
- [12-08 20:57:58]ℹ️ ❔ 跳过结果未确认（com.eg.android.AlipayGphone · 功能类-支付后自动点击完成 · 规则）：观察窗内无后续评估证据（页面可能已切换但无规则活动）· E1-7b5dl {"eventId":"E1-7b5dl","appId":"com.eg.android.AlipayGphone","activityId":"com.alipay.android.phone.businesscommon.ucdp.nfc.activity.NResPageActivity","groupName…
- [12-08 20:58:40]ℹ️ ❓ 规则未命中（com.smile.gifmaker）：146 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局 / 订阅667·全屏广告-红包弹窗 / 订阅667·局部广告-首页左侧红包悬浮控件 / 订阅667·功能类-推荐关注 / 订阅667·评价提示 / 订阅667·分段广告-信息流广告] · node_unavailable {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1796734711835,"scans":146,"statuses":{"node_unavailable":14,"PrerequisitePending":3,"query_child…
- [12-08 20:58:42]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-08 20:58:54]ℹ️ ❓ 规则未命中（com.smile.gifmaker）：13 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · query_child_unavailable×2 · not_matched×2 · MatchTimeout×9 · 样本[规则2] ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.detail.PhotoDetailActivity","windowStartMs":1796734720561,"scans":13,"statuses":{"query_child_unavailable":2,"not_matched":2,"…
- [12-08 21:03:56]ℹ️ ❓ 规则未命中（com.smile.gifmaker）：28 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局 / 订阅667·全屏广告-红包弹窗 / 订阅667·局部广告-首页左侧红包悬浮控件 / 订阅667·功能类-推荐关注 / 订阅667·评价提示 / 订阅667·分段广告-信息流广告] · MatchTimeout×21 · {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1796734734295,"scans":28,"statuses":{"MatchTimeout":21,"query_child_unavailable":2,"not_matched"…
- [12-08 21:04:05]ℹ️ ❓ 规则未命中（com.smile.gifmaker）：140 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×118 · node_unavailable×20 · query_child_unavailable×2 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.detail.PhotoDetailActivity","windowStartMs":1796735036676,"scans":140,"statuses":{"not_matched":118,"node_unavailable":20,"que…
- [12-08 21:04:06]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-08 21:04:50]ℹ️ ❓ 规则未命中（com.tencent.mm）：151 轮评估未命中 · 组[订阅667·功能类-微信设备快捷登录 / 订阅667·功能类-自动授权登录 / 订阅667·功能类-自动领取红包 / 订阅667·功能类-自动查看原图 / 订阅667·功能类-网页版文件传输助手扫码自动授权 / 订阅667·青少年模式 / 订阅667·功能类-订阅号-展开更早的消息 / 订阅667·功能类-自动语音转文字 {"activityId":"com.tencent.mm.ui.LauncherUI","windowStartMs":1796733339446,"scans":151,"statuses":{"not_matched":151},"groups":["订阅667·功能类-微信设备快捷登录","订阅667·功能类-…
- [12-08 21:04:50]ℹ️ ❓ 规则未命中（com.smile.gifmaker）：30 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×15 · node_unavailable×10 · MatchTimeout×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.detail.PhotoDetailActivity","windowStartMs":1796735045105,"scans":30,"statuses":{"not_matched":15,"node_unavailable":10,"Match…
- [12-08 21:04:50]ℹ️ ❓ 规则未命中（com.kencao.volumebooster.app）：35 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×35 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.volume.booster.ui.MainActivity","windowStartMs":1796733417392,"scans":35,"statuses":{"not_matched":35},"groups":["订阅667·开屏广告-全局","订阅667·更新提示-…

## 4. 异常与失败
（窗口内无警告/错误级记录）
- 上次崩溃堆栈: 无

## 5. 统计摘要
- 详细窗口(120 条内): 执行动作 1 · 动作失败 0 · 匹配未命中汇总 24 · 记录共 63 条
- 失败原因链: 规则未参与评估 8 · 点击后广告疑似仍在 0 · 引擎闸门拦截 4
- 跳过结果链: 已确认广告消失 0 · 结果未确认 1（eventId 关联动作行）
- 匹配性能窗口(最近样本): 事件→动作 97/97(n=1) · 动作API耗时 77/77(n=1)（p50/p95, ms）
- 应用触发榜: 支付宝(com.eg.android.AlipayGphone) 1 次（动作执行口径，非确认跳过）

## 6. 日志说明
- 采集范围: 详细引擎日志表(上限 1200 条,本次取最近 120 条) + 触发记录表(上限 500 条,本次取 30 条) + 崩溃存档(≤20 份,非删除式读取)
- 统计口径: 「进程本次启动」计数为本次进程生命周期累计;「窗口」指本次上传所取日志条数范围;能耗口径与 7.15.14 一致(系数估算,非实测)
- 失败诊断链: 规则未参与评估(停用/不兼容/版本门槛/页面不适用) · 规则未命中(含首个未命中样本) · 动作失败(细分节点不可见/拒绝点击/手势缺失) · 点击后广告疑似仍在(代理信号) · 引擎闸门拦截
- 跳过结果状态机(v8.1.1): 动作成功后 8s 观察窗内——同规则不再命中或页面切换 → splash_dismissed；无后续证据 → result_unknown；同规则再次命中 → action_no_effect 链。同一 eventId 贯穿动作行与结果行
- 性能口径: p50/p95 为最近 64 个样本的分布，事件→动作为「事件到达→动作完成」粗口径（含排队），扫描→命中为单轮扫描内首个命中耗时
- 口径说明(v8.1.8): 「执行动作/触发/累计触发」= 动作执行成功，不等于广告确认消失；只有「已确认广告消失」才是确认口径（动作行与结果行经 eventId 关联）
- 脱敏说明: 手机号/身份证/邮箱/IPv4 在提交前后双层脱敏;屏幕内容不会上传;订阅与规则数据仅含包名/类名/选择器文本
