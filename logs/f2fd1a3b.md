<!-- skip-ad-record:{"schema":2,"type":"engine-log","device":"f2fd1a3b","model":"HONOR LYN-AN00","android":"14","sdk":34,"ver":"2.1.20","code":91500,"ch":"72小时自动","at":"2026-12-08T11:31:41Z"} -->

## 0. 批次历史（本设备上传事务日志，最近 1 次）
| 时间 | 版本 | 动作 | 确认消失 | 未命中 | 失败 |
|---|---|---|---|---|---|
| 2026-12-08 19:31 | v2.1.20 | 0 | 0 | 19 | 0 |

## 1. 基本环境
- 应用: 开屏卫士 v2.1.20 (91500) · 通道 gkd
- 设备: HONOR LYN-AN00 (HNLYN-M), Android 14 (SDK 34)
- 上传设备号: f2fd1a3b（安装内稳定随机标识，用于日志归并关联，非硬件标识）
- 引擎状态: 无障碍服务运行中
- 上传时前台应用: 
- 进程本次启动: 无障碍事件 1021 · 规则扫描 276 · 拦截总数(累计) 0
- 上传通道: 72小时自动
- 能耗估算: 422 µWh（事件 1021×0.22 + 扫描 276×0.72，系数估算非实测）

## 2. 最新触发记录（最多 30 条）
（暂无触发记录：引擎尚未成功执行任何规则——结合第 3 节匹配未命中汇总可定位原因）

## 3. 详细执行记录（引擎日志最近 120 条，时间正序；表内保留最近 1200 条）
- [12-08 18:01:01]ℹ️ 🧩 内嵌订阅已启用：id667的GKD订阅🚀（id=667 · 1014 款应用）
- [12-08 18:01:01]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-08 18:01:01]ℹ️ 📦 厂商预装应用补充规则已合入本地订阅（批次 v6）：新增 9 款：com.hihonor.cloudmusic、com.hihonor.youku.video、com.hihonor.health、cn.longniu.pages、com.chuange.youjia、com.yxl.medicinemanager、com.zhaopin.social、com.douban.frodo、com
- [12-08 18:01:01]ℹ️ 🛡️ 豆瓣开屏误触治理（#2237）：上游订阅坐标点击组已默认停用，官方安全规则（文本/控件面，无坐标）已合入本地订阅——需要坐标兜底可在订阅页按应用重开
- [12-08 18:01:01]ℹ️ 🛡️ 微信朋友圈误触治理（#2302）：上游订阅朋友圈规则组已默认停用（头像启发式坐标 + 任意页返回键 = 误触源），官方精准版已合入本地订阅（默认关：文字/结构点击 + 隐藏广告标记坐标限 3 次 + 返回键只救广告落地页）——需要朋友圈广告跳过的请在订阅页开启官方组
- [12-08 18:01:05]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-08 18:01:22]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-08 18:01:23]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-08 18:01:44]ℹ️ 🧱 规则未参与评估（com.hihonor.android.launcher）：已停用组[功能类-[不]添加小部件到桌面] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-[不]添加小部件到桌面"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-08 18:02:42]ℹ️ 🧭 应用暂无规则（com.hihonor.systemmanager）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-08 18:02:42]ℹ️ 🧱 规则未参与评估（com.hihonor.systemmanager）：已停用组[功能类-自动禁止应用跳转] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动禁止应用跳转"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-08 18:03:00]ℹ️ ❓ 规则未命中（com.kylin.read）：107 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×92 · node_unavailable×15 · 样本[规则0] ——上传日志可帮我们补规则 {"windowStartMs":1796724171827,"scans":107,"statuses":{"not_matched":92,"node_unavailable":15},"groups":["订阅667·开屏广告-全局","订阅667·更新提示-全局","订阅667·青少年模式-全局"],"samp…
- [12-08 18:03:00]ℹ️ 🧭 应用暂无规则（com.hihonor.android.totemweather）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-08 18:03:15]ℹ️ ❓ 规则未命中（com.kylin.read）：8 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×6 · node_unavailable×2 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.pages.splash.SplashActivity","windowStartMs":1796724180054,"scans":8,"statuses":{"not_matched":6,"node_unavailable":2},"groups":[…
- [12-08 18:03:23]ℹ️ ❓ 规则未命中（com.kylin.read）：127 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×101 · node_unavailable×26 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.pages.splash.SplashActivity","windowStartMs":1796724195451,"scans":127,"statuses":{"not_matched":101,"node_unavailable":26},"grou…
- [12-08 18:03:35]ℹ️ ❓ 规则未命中（com.kylin.read）：13 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×8 · node_unavailable×5 · 样本[规则2] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.pages.splash.SplashActivity","windowStartMs":1796724203473,"scans":13,"statuses":{"not_matched":8,"node_unavailable":5},"groups":…
- [12-08 18:03:44]ℹ️ ❓ 规则未命中（com.kylin.read）：56 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×49 · node_unavailable×6 · query_child_unavailable×1 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.pages.main.MainFragmentActivity","windowStartMs":1796724215004,"scans":56,"statuses":{"not_matched":49,"node_unavailable":6,"quer…
- [12-08 18:03:52]ℹ️ ❓ 规则未命中（com.kylin.read）：10 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · query_child_unavailable×1 · MatchTimeout×9 ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.pages.main.MainFragmentActivity","windowStartMs":1796724224194,"scans":10,"statuses":{"query_child_unavailable":1,"MatchTimeout":…
- [12-08 18:04:10]ℹ️ ❓ 规则未命中（com.kylin.read）：4 轮评估未命中 · 组[订阅667·开屏广告-全局] · not_matched×4 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.pages.main.MainFragmentActivity","windowStartMs":1796724232265,"scans":4,"statuses":{"not_matched":4},"groups":["订阅667·开屏广告-全局"],…
- [12-08 18:04:18]ℹ️ ❓ 规则未命中（com.kylin.read）：18 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×18 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.pages.main.MainFragmentActivity","windowStartMs":1796724250155,"scans":18,"statuses":{"not_matched":18},"groups":["订阅667·开屏广告-全局"…
- [12-08 18:04:24]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.kylin.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-08 18:04:38]ℹ️ ❓ 规则未命中（com.kylin.read）：19 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×16 · query_child_unavailable×3 · 样本[规则2] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.pages.main.MainFragmentActivity","windowStartMs":1796724258191,"scans":19,"statuses":{"not_matched":16,"query_child_unavailable":…
- [12-08 18:04:47]ℹ️ ❓ 规则未命中（com.kylin.read）：45 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · node_unavailable×13 · query_child_unavailable×5 · not_matched×27 ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.component.shortvideo.impl.ShortSeriesActivity","windowStartMs":1796724278795,"scans":45,"statuses":{"node_unavailable":13,"query_…
- [12-08 18:05:55]ℹ️ 🧱 规则未参与评估（com.autonavi.minimap）：已停用组[更新提示/功能类-截屏分享/局部广告-首页上方消息提醒 等8组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["更新提示","功能类-截屏分享","局部广告-首页上方消息提醒","局部广告-首页签到卡片","局部广告-卡片广告","全屏广告","功能类-一键点亮角落","权限提示-授权蓝牙"],"versionFilteredRules":0…
- [12-08 18:06:04]ℹ️ ❓ 规则未命中（com.autonavi.minimap）：72 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×72 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.autonavi.map.activity.NewMapActivity","windowStartMs":1796724355191,"scans":72,"statuses":{"not_matched":72},"groups":["订阅667·开屏广告"],"sampleR…
- [12-08 18:06:20]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.autonavi.minimap）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-08 18:06:21]ℹ️ 🧭 应用暂无规则（com.sohu.inputmethod.sogou.honor）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-08 18:06:38]ℹ️ ❓ 规则未命中（com.autonavi.minimap）：4 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×4 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.autonavi.map.activity.NewMapActivity","windowStartMs":1796724364108,"scans":4,"statuses":{"not_matched":4},"groups":["订阅667·开屏广告"],"sampleRul…
- [12-08 18:06:43]ℹ️ ❓ 规则未命中（com.android.permissioncontroller）：100 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×83 · node_unavailable×17 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.android.permissioncontroller.permission.ui.GrantPermissionsActivity","windowStartMs":1796724395794,"scans":100,"statuses":{"not_matched":83,"…
- [12-08 18:07:00]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.android.permissioncontroller）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-08 18:07:03]ℹ️ ❓ 规则未命中（com.autonavi.minimap）：13 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×13 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.autonavi.map.activity.NewMapActivity","windowStartMs":1796724398152,"scans":13,"statuses":{"not_matched":13},"groups":["订阅667·开屏广告"],"sampleR…
- [12-08 18:07:47]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.autonavi.minimap）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-08 18:08:43]ℹ️ ❓ 规则未命中（com.kylin.read）：10 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×1 · MatchTimeout×9 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.component.shortvideo.impl.ShortSeriesActivity","windowStartMs":1796724287451,"scans":10,"statuses":{"not_matched":1,"MatchTimeout…
- [12-08 18:08:51]ℹ️ ❓ 规则未命中（com.kylin.read）：61 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×51 · node_unavailable×8 · query_child_unavailable×2 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.pages.main.MainFragmentActivity","windowStartMs":1796724523467,"scans":61,"statuses":{"not_matched":51,"node_unavailable":8,"quer…
- [12-08 18:08:57]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-08 18:08:58]ℹ️ 🧭 应用暂无规则（com.hihonor.aod）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-08 19:10:18]ℹ️ 🧱 规则未参与评估（com.hihonor.android.launcher）：已停用组[功能类-[不]添加小部件到桌面] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-[不]添加小部件到桌面"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-08 19:10:21]ℹ️ 🧱 规则未参与评估（com.tencent.mm）：已停用组[分段广告-朋友圈广告/分段广告-朋友圈广告/功能类-微信设备快捷登录 等46组] · 当前页面(LauncherUI)不适用规则 2 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-朋友圈广告","分段广告-朋友圈广告","功能类-微信设备快捷登录","功能类-自动授权登录","功能类-微信读书网页版扫码登录自动授权","功能类-自动领取红包","功能类-自动[关闭]已抢完的红包","功能类-自动[选…
- [12-08 19:20:15]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-08 19:20:15]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-08 19:20:15]ℹ️ 🧭 应用暂无规则（com.hihonor.aod）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-08 19:30:36]ℹ️ 🧱 规则未参与评估（com.tencent.mm）：已停用组[分段广告-朋友圈广告/分段广告-朋友圈广告/功能类-微信设备快捷登录 等46组] · 当前页面(LauncherUI)不适用规则 2 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-朋友圈广告","分段广告-朋友圈广告","功能类-微信设备快捷登录","功能类-自动授权登录","功能类-微信读书网页版扫码登录自动授权","功能类-自动领取红包","功能类-自动[关闭]已抢完的红包","功能类-自动[选…
- [12-08 19:30:50]ℹ️ 🧱 规则未参与评估（com.hihonor.android.launcher）：已停用组[功能类-[不]添加小部件到桌面] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-[不]添加小部件到桌面"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-08 19:31:07]ℹ️ 🧭 应用暂无规则（com.hihonor.android.totemweather）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-08 19:31:07]ℹ️ 🧱 规则未参与评估（com.hihonor.android.totemweather）：已停用组[局部广告-底部卡片广告/分段广告-卡片广告] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["局部广告-底部卡片广告","分段广告-卡片广告"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-08 19:31:09]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-08 19:31:41]ℹ️ ❓ 规则未命中（com.kylin.read）：22 轮评估未命中 · 组[订阅667·更新提示-全局 / 订阅667·青少年模式-全局 / 订阅667·开屏广告-全局] · not_matched×8 · node_unavailable×5 · query_child_unavailable×2 · MatchTimeout×7 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.pages.main.MainFragmentActivity","windowStartMs":1796724531476,"scans":22,"statuses":{"not_matched":8,"node_unavailable":5,"query…
- [12-08 19:31:41]ℹ️ ❓ 规则未命中（com.autonavi.minimap）：23 轮评估未命中（节流汇总：1 窗口同款 · 自 1796724423098） · 组[订阅667·开屏广告] · not_matched×21 · node_unavailable×2 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.autonavi.map.activity.NewMapActivity","windowStartMs":1796724423098,"scans":23,"statuses":{"not_matched":21,"node_unavailable":2},"groups":["…
- [12-08 19:31:41]ℹ️ ❓ 规则未命中（com.android.permissioncontroller）：74 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×49 · node_unavailable×20 · MatchTimeout×5 · 样本[规则1] ——上传日志可帮我们补规则 {"activityId":"com.android.permissioncontroller.permission.ui.GrantPermissionsActivity","windowStartMs":1796724403797,"scans":74,"statuses":{"not_matched":49,"n…

## 4. 异常与失败
（窗口内无警告/错误级记录）
- 上次崩溃堆栈: 无

## 5. 统计摘要
- 详细窗口(120 条内): 执行动作 0 · 动作失败 0 · 匹配未命中汇总 19 · 记录共 49 条
- 失败原因链: 规则未参与评估 12 · 点击后广告疑似仍在 0 · 引擎闸门拦截 6
- 应用触发榜: 暂无触发

## 6. 日志说明
- 采集范围: 详细引擎日志表(上限 1200 条,本次取最近 120 条) + 触发记录表(上限 500 条,本次取 30 条) + 崩溃存档(≤20 份,非删除式读取)
- 统计口径: 「进程本次启动」计数为本次进程生命周期累计;「窗口」指本次上传所取日志条数范围;能耗口径与 7.15.14 一致(系数估算,非实测)
- 失败诊断链: 规则未参与评估(停用/不兼容/版本门槛/页面不适用) · 规则未命中(含首个未命中样本) · 动作失败(细分节点不可见/拒绝点击/手势缺失) · 点击后广告疑似仍在(代理信号) · 引擎闸门拦截
- 跳过结果状态机(v8.1.1): 动作成功后 8s 观察窗内——同规则不再命中或页面切换 → splash_dismissed；无后续证据 → result_unknown；同规则再次命中 → action_no_effect 链。同一 eventId 贯穿动作行与结果行
- 性能口径: p50/p95 为最近 64 个样本的分布，事件→动作为「事件到达→动作完成」粗口径（含排队），扫描→命中为单轮扫描内首个命中耗时
- 口径说明(v8.1.8): 「执行动作/触发/累计触发」= 动作执行成功，不等于广告确认消失；只有「已确认广告消失」才是确认口径（动作行与结果行经 eventId 关联）
- 脱敏说明: 手机号/身份证/邮箱/IPv4 在提交前后双层脱敏;屏幕内容不会上传;订阅与规则数据仅含包名/类名/选择器文本
