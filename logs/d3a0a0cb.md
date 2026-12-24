<!-- skip-ad-record:{"schema":2,"type":"engine-log","device":"d3a0a0cb","model":"HUAWEI FIN-AL60","android":"12","sdk":31,"ver":"2.1.47","code":97900,"ch":"72小时自动","at":"2026-12-24T14:29:26Z"} -->

## 0. 批次历史（本设备上传事务日志，最近 2 次）
| 时间 | 版本 | 动作 | 确认消失 | 未命中 | 失败 |
|---|---|---|---|---|---|
| 2026-12-24 22:29 | v2.1.47 | 0 | 0 | 29 | 0 |
| 2026-12-21 21:24 | v2.1.47 | 5 | 4 | 18 | 0 |

## 1. 基本环境
- 应用: 开屏卫士 v2.1.47 (97900) · 通道 gkd
- 设备: HUAWEI FIN-AL60 (HWFOA-Q), Android 12 (SDK 31)
- 上传设备号: d3a0a0cb（安装内稳定随机标识，用于日志归并关联，非硬件标识）
- 引擎状态: 无障碍服务运行中
- 上传时前台应用: 
- 进程本次启动: 无障碍事件 11951 · 规则扫描 6617 · 拦截总数(累计) 6
- 上传通道: 72小时自动
- 能耗估算: 7393 µWh（事件 11951×0.22 + 扫描 6617×0.72，系数估算非实测）

## 2. 最新触发记录（最多 30 条）
- [12-21 22:08:20] 手机电脑互传(com.yuchuang.xycfiletransfer) · 订阅#667 · 组[开屏广告-全局] · 规则2 · 结果未记录(旧版数据)
- [12-21 21:12:04] 中国移动(com.greenpoint.android.mc10086.activity) · 订阅#667 · 组[开屏广告] · 规则0 · 结果未记录(旧版数据)
- [12-21 21:11:53] 中国移动(com.greenpoint.android.mc10086.activity) · 订阅#667 · 组[开屏广告] · 规则0 · 结果未记录(旧版数据)
- [12-21 21:11:38] 中国移动云盘(com.chinamobile.mcloud) · 订阅#667 · 组[开屏广告-全局] · 规则0 · 结果未记录(旧版数据)
- [12-21 20:57:06] 手机电脑互传(com.yuchuang.xycfiletransfer) · 订阅#667 · 组[开屏广告-全局] · 规则2 · 结果未记录(旧版数据)
- [12-21 20:57:00] 手机电脑互传(com.yuchuang.xycfiletransfer) · 订阅#667 · 组[开屏广告-全局] · 规则2 · 结果未记录(旧版数据)

## 3. 详细执行记录（引擎日志最近 120 条，时间正序；表内保留最近 1200 条）
- [12-24 21:02:23]ℹ️ 🧱 规则未参与评估（com.taobao.idlefish）：已停用组[权限提示-通知权限/权限提示-手机信息权限/更新提示 等11组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["权限提示-通知权限","权限提示-手机信息权限","更新提示","全屏广告","分段广告-信息流广告","功能类-自动点击[查看原图]","功能类-关闭小额免密支付","功能类-Web登录自动授权","局部广告","局部广告-悬浮广…
- [12-24 21:02:33]ℹ️ 🧱 规则未参与评估（com.taobao.taobao）：已停用组[全屏广告-弹窗广告/局部广告-横幅广告/局部广告-悬浮广告 等17组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告-弹窗广告","局部广告-横幅广告","局部广告-悬浮广告","权限提示-通知权限","功能类-各级页面添加到首页弹窗","更新提示","功能类-关闭小额免密支付","功能类-将小组件添加到手机桌面","权限提示-悬浮窗权限…
- [12-24 21:02:41]ℹ️ ❓ 规则未命中（com.taobao.taobao）：99 轮评估未命中（节流汇总：5 窗口同款 · 自 1798116082302） · 组[订阅667·开屏广告] · not_matched×93 · node_unavailable×6 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.taobao.search.sf.MainSearchResultActivity","windowStartMs":1798116082302,"scans":99,"statuses":{"not_matched":93,"node_unavailable":6},"group…
- [12-24 21:02:46]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.taobao.taobao）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 21:03:51]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.taobao.taobao）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 21:04:47]ℹ️ 🧭 应用暂无规则（com.huawei.ohos.inputmethod）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-24 21:04:52]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.taobao.taobao）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 21:05:52]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.taobao.taobao）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 21:06:53]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.taobao.taobao）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 21:07:06]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-24 21:07:53]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.taobao.taobao）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 21:08:42]ℹ️ 🧱 规则未参与评估（com.ximalaya.ting.lite）：已停用组[全屏广告-弹窗广告/全屏广告-小说推荐弹窗/全屏广告-支付宝提现弹窗广告 等4组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告-弹窗广告","全屏广告-小说推荐弹窗","全屏广告-支付宝提现弹窗广告","权限提示-通知权限"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-24 21:09:03]ℹ️ 🧱 规则未参与评估（com.ximalaya.ting.android）：已停用组[局部广告-播放页广告/分段广告-信息流广告/青少年模式 等7组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["局部广告-播放页广告","分段广告-信息流广告","青少年模式","全屏广告-弹窗广告","权限提示-通知权限","全屏广告-免流提示","全屏广告-签到弹窗"],"versionFilteredRules":0,"activity…
- [12-24 21:09:11]ℹ️ ❓ 规则未命中（com.ximalaya.ting.android）：86 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 本地·开屏广告] · not_matched×10 · node_unavailable×76 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ximalaya.ting.android.host.activity.MainActivity","windowStartMs":1798117743092,"scans":86,"statuses":{"not_matched":10,"node_unavailable":76…
- [12-24 21:09:13]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ximalaya.ting.android）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 21:09:35]ℹ️ ❓ 规则未命中（com.ximalaya.ting.android）：21 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 本地·开屏广告] · node_unavailable×16 · MatchTimeout×5 ——上传日志可帮我们补规则 {"activityId":"com.ximalaya.ting.android.host.activity.MainActivity","windowStartMs":1798117751120,"scans":21,"statuses":{"node_unavailable":16,"MatchTimeout":5…
- [12-24 21:09:43]ℹ️ ❓ 规则未命中（com.ximalaya.ting.android）：48 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 本地·开屏广告] · query_child_unavailable×22 · not_matched×25 · node_unavailable×1 · 样本[规则2] ——上传日志可帮我们补规则 {"activityId":"com.ximalaya.ting.android.host.activity.MainActivity","windowStartMs":1798117775108,"scans":48,"statuses":{"query_child_unavailable":22,"not_matc…
- [12-24 21:10:08]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.taobao.taobao）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 21:11:10]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.taobao.taobao）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 21:12:10]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.taobao.taobao）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 21:13:10]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.taobao.taobao）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 21:13:14]ℹ️ 🧱 规则未参与评估（com.taobao.taobao）：已停用组[全屏广告-弹窗广告/局部广告-横幅广告/局部广告-悬浮广告 等17组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告-弹窗广告","局部广告-横幅广告","局部广告-悬浮广告","权限提示-通知权限","功能类-各级页面添加到首页弹窗","更新提示","功能类-关闭小额免密支付","功能类-将小组件添加到手机桌面","权限提示-悬浮窗权限…
- [12-24 21:14:00]ℹ️ ❓ 规则未命中（com.taobao.taobao）：599 轮评估未命中（节流汇总：13 窗口同款 · 自 1798117361779） · 组[订阅667·开屏广告] · not_matched×596 · node_unavailable×3 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.taobao.themis.container.app.TMSActivity","windowStartMs":1798117361779,"scans":599,"statuses":{"not_matched":596,"node_unavailable":3},"group…
- [12-24 21:14:12]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.taobao.taobao）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 21:15:20]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.taobao.taobao）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 21:16:20]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.taobao.taobao）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 21:17:21]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.taobao.taobao）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 21:18:22]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.taobao.taobao）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 21:19:22]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.taobao.taobao）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 21:20:23]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.taobao.taobao）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 21:21:26]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.taobao.taobao）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 21:22:26]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.taobao.taobao）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 21:23:37]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.taobao.taobao）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 21:23:38]ℹ️ 🧱 规则未参与评估（com.taobao.taobao）：已停用组[全屏广告-弹窗广告/局部广告-横幅广告/局部广告-悬浮广告 等17组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告-弹窗广告","局部广告-横幅广告","局部广告-悬浮广告","权限提示-通知权限","功能类-各级页面添加到首页弹窗","更新提示","功能类-关闭小额免密支付","功能类-将小组件添加到手机桌面","权限提示-悬浮窗权限…
- [12-24 21:24:37]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.taobao.taobao）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 21:25:00]ℹ️ ❓ 规则未命中（com.taobao.taobao）：492 轮评估未命中（节流汇总：13 窗口同款 · 自 1798118040032） · 组[订阅667·开屏广告] · not_matched×484 · node_unavailable×8 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.taobao.android.detail.wrapper.activity.DetailActivity","windowStartMs":1798118040032,"scans":492,"statuses":{"not_matched":484,"node_unavaila…
- [12-24 21:25:37]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.taobao.taobao）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 21:26:38]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.taobao.taobao）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 21:29:08]ℹ️ 🧭 应用暂无规则（com.huawei.aod）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-24 21:29:42]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.taobao.taobao）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 21:30:09]ℹ️ 🧭 应用暂无规则（com.huawei.ohos.inputmethod）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-24 21:30:42]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.taobao.taobao）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 21:31:20]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-24 21:31:43]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.taobao.taobao）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 21:32:45]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.taobao.taobao）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 21:33:46]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.taobao.taobao）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 21:34:08]ℹ️ ❓ 规则未命中（com.taobao.taobao）：581 轮评估未命中（节流汇总：19 窗口同款 · 自 1798118700040） · 组[订阅667·开屏广告] · not_matched×568 · node_unavailable×13 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.taobao.search.sf.MainSearchResultActivity","windowStartMs":1798118700040,"scans":581,"statuses":{"not_matched":568,"node_unavailable":13},"gr…
- [12-24 21:34:46]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.taobao.taobao）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 21:35:03]ℹ️ 🧱 规则未参与评估（com.taobao.taobao）：已停用组[全屏广告-弹窗广告/局部广告-横幅广告/局部广告-悬浮广告 等17组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告-弹窗广告","局部广告-横幅广告","局部广告-悬浮广告","权限提示-通知权限","功能类-各级页面添加到首页弹窗","更新提示","功能类-关闭小额免密支付","功能类-将小组件添加到手机桌面","权限提示-悬浮窗权限…
- [12-24 21:35:46]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.taobao.taobao）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 21:37:00]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.taobao.taobao）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 21:38:00]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.taobao.taobao）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 21:39:10]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.taobao.taobao）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 21:40:19]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.taobao.taobao）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 21:41:28]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.taobao.taobao）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 21:42:30]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.taobao.taobao）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 21:43:30]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.taobao.taobao）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 21:44:14]ℹ️ 🧭 应用暂无规则（com.huawei.ohos.inputmethod）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-24 21:44:31]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.taobao.taobao）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 21:45:30]ℹ️ 🧱 规则未参与评估（com.taobao.taobao）：已停用组[全屏广告-弹窗广告/局部广告-横幅广告/局部广告-悬浮广告 等17组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告-弹窗广告","局部广告-横幅广告","局部广告-悬浮广告","权限提示-通知权限","功能类-各级页面添加到首页弹窗","更新提示","功能类-关闭小额免密支付","功能类-将小组件添加到手机桌面","权限提示-悬浮窗权限…
- [12-24 21:45:38]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.taobao.taobao）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 21:46:38]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.taobao.taobao）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 21:47:38]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.taobao.taobao）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 21:48:39]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.taobao.taobao）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 21:49:25]ℹ️ ❓ 规则未命中（com.taobao.taobao）：456 轮评估未命中（节流汇总：18 窗口同款 · 自 1798119248519） · 组[订阅667·开屏广告] · not_matched×442 · node_unavailable×14 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.taobao.android.detail.wrapper.activity.DetailActivity","windowStartMs":1798119248519,"scans":456,"statuses":{"not_matched":442,"node_unavaila…
- [12-24 21:49:25]ℹ️ 🧭 应用暂无规则（com.huawei.aod）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-24 22:04:09]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-24 22:04:09]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-24 22:04:11]ℹ️ 🧭 应用暂无规则（com.huawei.intelligent）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-24 22:04:15]ℹ️ 🧭 应用暂无规则（com.huawei.systemmanager）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-24 22:04:19]ℹ️ 🧱 规则未参与评估（com.tencent.mm）：已停用组[分段广告-朋友圈广告/功能类-微信设备快捷登录/功能类-自动授权登录 等45组] · 当前页面(LauncherUI)不适用规则 17 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-朋友圈广告","功能类-微信设备快捷登录","功能类-自动授权登录","功能类-微信读书网页版扫码登录自动授权","功能类-自动领取红包","功能类-自动[关闭]已抢完的红包","功能类-自动[选中]发送原图","功能类-…
- [12-24 22:07:12]ℹ️ 🧱 规则未参与评估（com.taobao.taobao）：已停用组[全屏广告-弹窗广告/局部广告-横幅广告/局部广告-悬浮广告 等17组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告-弹窗广告","局部广告-横幅广告","局部广告-悬浮广告","权限提示-通知权限","功能类-各级页面添加到首页弹窗","更新提示","功能类-关闭小额免密支付","功能类-将小组件添加到手机桌面","权限提示-悬浮窗权限…
- [12-24 22:07:20]ℹ️ ❓ 规则未命中（com.taobao.taobao）：57 轮评估未命中（节流汇总：2 窗口同款 · 自 1798120165628） · 组[订阅667·开屏广告] · not_matched×57 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.taobao.search.sf.MainSearchResultActivity","windowStartMs":1798120165628,"scans":57,"statuses":{"not_matched":57},"groups":["订阅667·开屏广告"],"sa…
- [12-24 22:07:22]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.taobao.taobao）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 22:08:23]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.taobao.taobao）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 22:09:24]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.taobao.taobao）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 22:10:24]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.taobao.taobao）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 22:11:29]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.taobao.taobao）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 22:12:30]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.taobao.taobao）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 22:14:00]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.taobao.taobao）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 22:15:10]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.taobao.taobao）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 22:16:10]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.taobao.taobao）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 22:17:17]ℹ️ 🧱 规则未参与评估（com.taobao.taobao）：已停用组[全屏广告-弹窗广告/局部广告-横幅广告/局部广告-悬浮广告 等17组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告-弹窗广告","局部广告-横幅广告","局部广告-悬浮广告","权限提示-通知权限","功能类-各级页面添加到首页弹窗","更新提示","功能类-关闭小额免密支付","功能类-将小组件添加到手机桌面","权限提示-悬浮窗权限…
- [12-24 22:17:17]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.taobao.taobao）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 22:18:21]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.taobao.taobao）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 22:19:23]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.taobao.taobao）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 22:20:02]ℹ️ ❓ 规则未命中（com.taobao.taobao）：689 轮评估未命中（节流汇总：18 窗口同款 · 自 1798121240832） · 组[订阅667·开屏广告] · not_matched×675 · node_unavailable×14 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.taobao.tao.welcome.Welcome","windowStartMs":1798121240832,"scans":689,"statuses":{"not_matched":675,"node_unavailable":14},"groups":["订阅667·开…
- [12-24 22:20:05]ℹ️ 🧭 应用暂无规则（com.huawei.intelligent）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-24 22:20:10]ℹ️ 🧱 规则未参与评估（com.taobao.idlefish）：已停用组[权限提示-通知权限/权限提示-手机信息权限/更新提示 等11组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["权限提示-通知权限","权限提示-手机信息权限","更新提示","全屏广告","分段广告-信息流广告","功能类-自动点击[查看原图]","功能类-关闭小额免密支付","功能类-Web登录自动授权","局部广告","局部广告-悬浮广…
- [12-24 22:20:11]ℹ️ ❓ 规则未命中（com.taobao.idlefish）：49 轮评估未命中 · 组[订阅667·开屏广告-全局] · not_matched×40 · node_unavailable×9 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.taobao.idlefish.maincontainer.activity.MainActivity","windowStartMs":1798117344337,"scans":49,"statuses":{"not_matched":40,"node_unavailable"…
- [12-24 22:20:19]ℹ️ ❓ 规则未命中（com.taobao.idlefish）：69 轮评估未命中 · 组[订阅667·开屏广告-全局] · not_matched×56 · node_unavailable×11 · query_child_unavailable×2 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.taobao.idlefish.maincontainer.activity.MainActivity","windowStartMs":1798122011076,"scans":69,"statuses":{"not_matched":56,"node_unavailable"…
- [12-24 22:20:23]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.taobao.idlefish）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 22:21:32]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.taobao.idlefish）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 22:22:32]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.taobao.idlefish）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 22:22:34]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-24 22:22:41]ℹ️ 🧱 规则未参与评估（com.luna.music）：已停用组[更新提示/全屏广告-VIP弹窗/功能类-全自动看广告领VIP 等10组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["更新提示","全屏广告-VIP弹窗","功能类-全自动看广告领VIP","功能类-看广告自动[静音]","评价提示-评分弹窗","局部广告-悬浮窗广告","其他-关闭[更多直播]推荐","功能类-全自动看广告领VIP_单日","局部…
- [12-24 22:22:50]ℹ️ ❓ 规则未命中（com.luna.music）：40 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×37 · node_unavailable×2 · query_child_unavailable×1 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.luna.biz.main.main.MainActivity","windowStartMs":1798122161973,"scans":40,"statuses":{"not_matched":37,"node_unavailable":2,"query_child_unav…
- [12-24 22:22:53]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.luna.music）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 22:24:05]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.luna.music）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 22:25:06]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.luna.music）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 22:26:06]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.luna.music）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 22:27:07]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.luna.music）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 22:27:45]ℹ️ ❓ 规则未命中（com.luna.music）：8 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×8 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.luna.biz.main.main.MainActivity","windowStartMs":1798122170028,"scans":8,"statuses":{"not_matched":8},"groups":["订阅667·开屏广告"],"sampleRule":"规…
- [12-24 22:27:53]ℹ️ ❓ 规则未命中（com.luna.music）：80 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×75 · query_child_unavailable×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.luna.biz.main.main.MainActivity","windowStartMs":1798122465523,"scans":80,"statuses":{"not_matched":75,"query_child_unavailable":5},"groups":…
- [12-24 22:28:07]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.luna.music）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 22:29:08]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.luna.music）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 22:29:26]ℹ️ ❓ 规则未命中（com.waruan123.app）：5 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · query_child_unavailable×2 · not_matched×3 · 样本[规则2] ——上传日志可帮我们补规则 {"activityId":"com.waruan123.app.bbs_details","windowStartMs":1798112885210,"scans":5,"statuses":{"query_child_unavailable":2,"not_matched":3},"groups":["订阅667·…
- [12-24 22:29:26]ℹ️ ❓ 规则未命中（com.android.permissioncontroller）：140 轮评估未命中（节流汇总：1 窗口同款 · 自 1798113050059） · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×105 · node_unavailable×35 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.huawei.permissioncontroller.hwcust.appjump.AppJumpActivity","windowStartMs":1798113050059,"scans":140,"statuses":{"not_matched":105,"node_una…
- [12-24 22:29:26]ℹ️ ❓ 规则未命中（alook.browser）：30 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×22 · MatchTimeout×8 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"alook.browser.BrowserActivity","windowStartMs":1798109752203,"scans":30,"statuses":{"not_matched":22,"MatchTimeout":8},"groups":["订阅667·开屏广告-全局",…
- [12-24 22:29:26]ℹ️ ❓ 规则未命中（com.taobao.taobao）：33 轮评估未命中（节流汇总：1 窗口同款 · 自 1798122002133） · 组[订阅667·开屏广告] · not_matched×32 · node_unavailable×1 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.taobao.tao.welcome.Welcome","windowStartMs":1798122002133,"scans":33,"statuses":{"not_matched":32,"node_unavailable":1},"groups":["订阅667·开屏广告…
- [12-24 22:29:26]ℹ️ ❓ 规则未命中（com.android.packageinstaller）：113 轮评估未命中（节流汇总：1 窗口同款 · 自 1798112914562） · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×93 · node_unavailable×20 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.android.packageinstaller.InstallStaging","windowStartMs":1798112914562,"scans":113,"statuses":{"not_matched":93,"node_unavailable":20},"group…
- [12-24 22:29:26]ℹ️ ❓ 规则未命中（com.huawei.appmarket）：91 轮评估未命中（节流汇总：4 窗口同款 · 自 1798111448044） · 组[订阅667·开屏广告] · not_matched×85 · node_unavailable×6 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.huawei.appgallery.systeminstalldistservice.riskcheck.ui.activity.InstallDistActivity","windowStartMs":1798111448044,"scans":91,"statuses":{"n…
- [12-24 22:29:26]ℹ️ ❓ 规则未命中（com.huawei.coauthservice）：53 轮评估未命中（节流汇总：1 窗口同款 · 自 1798112923674） · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×48 · node_unavailable×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.huawei.unifiedauthwidget.dialog.UnifiedAuthenticationDialogActivity","windowStartMs":1798112923674,"scans":53,"statuses":{"not_matched":48,"n…
- [12-24 22:29:26]ℹ️ ❓ 规则未命中（com.dsharnessmobile.shell）：30 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×20 · node_unavailable×5 · MatchTimeout×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.dsharnessmobile.shell.MainActivity","windowStartMs":1798111320061,"scans":30,"statuses":{"not_matched":20,"node_unavailable":5,"MatchTimeout"…
- [12-24 22:29:26]ℹ️ ❓ 规则未命中（com.xodo.pdf.reader）：280 轮评估未命中（节流汇总：3 窗口同款 · 自 1798112168496） · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×226 · node_unavailable×44 · MatchTimeout×10 · 样本[规则0] ——上传日志可帮我 {"activityId":"viewer.CompleteReaderMainActivity","windowStartMs":1798112168496,"scans":280,"statuses":{"not_matched":226,"node_unavailable":44,"MatchTimeout":1…
- [12-24 22:29:26]ℹ️ ❓ 规则未命中（com.huawei.browser）：98 轮评估未命中（节流汇总：5 窗口同款 · 自 1798111587237） · 组[订阅667·开屏广告] · not_matched×97 · node_unavailable×1 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.huawei.browser.customtab.BrowserCustomTabActivity","windowStartMs":1798111587237,"scans":98,"statuses":{"not_matched":97,"node_unavailable":1…
- [12-24 22:29:26]ℹ️ ❓ 规则未命中（com.taobao.idlefish）：9 轮评估未命中 · 组[订阅667·开屏广告-全局] · not_matched×4 · MatchTimeout×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.taobao.idlefish.maincontainer.activity.MainActivity","windowStartMs":1798122019226,"scans":9,"statuses":{"not_matched":4,"MatchTimeout":5},"g…
- [12-24 22:29:26]ℹ️ ❓ 规则未命中（com.ximalaya.ting.lite）：30 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · node_unavailable×30 ——上传日志可帮我们补规则 {"activityId":"com.ximalaya.ting.android.host.activity.MainActivity","windowStartMs":1798117724914,"scans":30,"statuses":{"node_unavailable":30},"groups":["订阅66…
- [12-24 22:29:26]ℹ️ ❓ 规则未命中（com.ximalaya.ting.android）：10 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 本地·开屏广告] · query_child_unavailable×1 · MatchTimeout×9 ——上传日志可帮我们补规则 {"activityId":"com.ximalaya.ting.android.host.activity.MainActivity","windowStartMs":1798117783277,"scans":10,"statuses":{"query_child_unavailable":1,"MatchTime…
- [12-24 22:29:26]ℹ️ ❓ 规则未命中（com.luna.music）：136 轮评估未命中（节流汇总：3 窗口同款 · 自 1798122473911） · 组[订阅667·开屏广告] · not_matched×135 · MatchTimeout×1 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.excitingvideo.ExcitingVideoActivity","windowStartMs":1798122473911,"scans":136,"statuses":{"not_matched":135,"MatchTimeout":1},"gr…

## 4. 异常与失败
（窗口内无警告/错误级记录）
- 上次崩溃堆栈: 无

## 5. 统计摘要
- 详细窗口(120 条内): 执行动作 0 · 动作失败 0 · 匹配未命中汇总 29 · 记录共 120 条
- 失败原因链: 规则未参与评估 17 · 点击后广告疑似仍在 0 · 引擎闸门拦截 66
- 检出通道窗口: 地板补偿派发 6117 次
- 应用触发榜: 手机电脑互传(com.yuchuang.xycfiletransfer) 3 次（动作执行口径，非确认跳过）
- 应用触发榜: 中国移动(com.greenpoint.android.mc10086.activity) 2 次（动作执行口径，非确认跳过）
- 应用触发榜: 中国移动云盘(com.chinamobile.mcloud) 1 次（动作执行口径，非确认跳过）

## 6. 日志说明
- 采集范围: 详细引擎日志表(上限 1200 条,本次取最近 120 条) + 触发记录表(上限 500 条,本次取 30 条) + 崩溃存档(≤20 份,非删除式读取)
- 统计口径: 「进程本次启动」计数为本次进程生命周期累计;「窗口」指本次上传所取日志条数范围;能耗口径与 7.15.14 一致(系数估算,非实测)
- 失败诊断链: 规则未参与评估(停用/不兼容/版本门槛/页面不适用) · 规则未命中(含首个未命中样本) · 动作失败(细分节点不可见/拒绝点击/手势缺失) · 点击后广告疑似仍在(代理信号) · 引擎闸门拦截
- 跳过结果状态机(v8.1.1): 动作成功后 8s 观察窗内——同规则不再命中或页面切换 → splash_dismissed；无后续证据 → result_unknown；同规则再次命中 → action_no_effect 链。同一 eventId 贯穿动作行与结果行
- 性能口径: p50/p95 为最近 64 个样本的分布，事件→动作为「事件到达→动作完成」粗口径（含排队），扫描→命中为单轮扫描内首个命中耗时
- 口径说明(v8.1.8): 「