<!-- skip-ad-record:{"schema":2,"type":"engine-log","device":"3be0e1da","model":"vivo V2505A","android":"17","sdk":37,"ver":"2.1.17","code":91200,"ch":"72小时自动","at":"2026-12-20T18:35:34Z"} -->

## 0. 批次历史（本设备上传事务日志，最近 1 次）
| 时间 | 版本 | 动作 | 确认消失 | 未命中 | 失败 |
|---|---|---|---|---|---|
| 2026-12-21 02:35 | v2.1.17 | 2 | 0 | 14 | 0 |

## 1. 基本环境
- 应用: 开屏卫士 v2.1.17 (91200) · 通道 gkd
- 设备: vivo V2505A (PD2505), Android 17 (SDK 37)
- 上传设备号: 3be0e1da（安装内稳定随机标识，用于日志归并关联，非硬件标识）
- 引擎状态: 无障碍服务运行中
- 上传时前台应用: 
- 进程本次启动: 无障碍事件 7832 · 规则扫描 713 · 拦截总数(累计) 2
- 上传通道: 72小时自动
- 能耗估算: 2236 µWh（事件 7832×0.22 + 扫描 713×0.72，系数估算非实测）

## 2. 最新触发记录（最多 30 条）
- [12-21 02:09:05] ⚡ 执行动作（UC浏览器 · 开屏广告-全局 · 规则）：clickNode · 成功 {"kind":"action_performed","message":"⚡ 执行动作（UC浏览器 · 开屏广告-全局 · 规则）：clickNode · 成功","actionType":"clickNode","result":true,"durationMs":16,"subsId":667,"subsVers… · ❔结果未确认
- [12-21 02:09:01] ⚡ 执行动作（UC浏览器 · 开屏广告-全局 · 规则）：clickNode · 成功 {"kind":"action_performed","message":"⚡ 执行动作（UC浏览器 · 开屏广告-全局 · 规则）：clickNode · 成功","actionType":"clickNode","result":true,"durationMs":72,"subsId":667,"subsVers… · ❔结果未确认

## 3. 详细执行记录（引擎日志最近 120 条，时间正序；表内保留最近 1200 条）
- [12-21 02:05:34]ℹ️ 🧩 内嵌订阅已启用：id667的GKD订阅🚀（id=667 · 1014 款应用）
- [12-21 02:05:34]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-21 02:05:34]ℹ️ 📦 厂商预装应用补充规则已合入本地订阅（批次 v3）：新增 7 款：com.hihonor.cloudmusic、com.hihonor.youku.video、com.hihonor.health、cn.longniu.pages、com.chuange.youjia、com.yxl.medicinemanager、com.zhaopin.social——可在订阅页查看或删除
- [12-21 02:05:36]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-21 02:05:46]ℹ️ 🔔 发现新版本 v2.1.47（顶部横幅已提示，下载见「版本」页）
- [12-21 02:07:11]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-21 02:07:11]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-21 02:07:12]ℹ️ 🧭 应用暂无规则（com.vivo.upslide）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-21 02:07:15]ℹ️ 🧭 应用暂无规则（com.vivo.systemuiplugin）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-21 02:07:49]ℹ️ 🧭 应用暂无规则（com.vivo.permissionmanager）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-21 02:07:59]ℹ️ ⚙️ 后台隐藏 → 开
- [12-21 02:08:36]ℹ️ 🧱 规则未参与评估（com.coolapk.market）：已停用组[分段广告-信息流广告/更新提示/权限提示-通知权限 等7组] · 当前页面(FeedDetailActivityV8)不适用规则 4 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-信息流广告","更新提示","权限提示-通知权限","局部广告-[大家还下载了]应用推荐","局部广告-信息流广告","功能类-自动保存原图","功能类-消息已读自动[确定]"],"versionFilteredRules…
- [12-21 02:08:50]ℹ️ ❓ 规则未命中（com.coolapk.market）：232 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×228 · node_unavailable×4 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.coolapk.market.view.main.MainActivity","windowStartMs":1797790121972,"scans":232,"statuses":{"not_matched":228,"node_unavailable":4},"groups"…
- [12-21 02:08:53]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.coolapk.market）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-21 02:08:57]ℹ️ 🧱 规则未参与评估（com.UCMobile）：已停用组[分段广告-信息流广告/权限提示-通知权限/其他-请求添加桌面快捷方式弹窗] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-信息流广告","权限提示-通知权限","其他-请求添加桌面快捷方式弹窗"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-21 02:09:01]ℹ️ ⚡ 执行动作（UC浏览器 · 开屏广告-全局 · 规则）：clickNode · 成功 {"kind":"action_performed","message":"⚡ 执行动作（UC浏览器 · 开屏广告-全局 · 规则）：clickNode · 成功","actionType":"clickNode","result":true,"durationMs":72,"subsId":667,"subsVers…
- [12-21 02:09:05]ℹ️ ⚡ 执行动作（UC浏览器 · 开屏广告-全局 · 规则）：clickNode · 成功 {"kind":"action_performed","message":"⚡ 执行动作（UC浏览器 · 开屏广告-全局 · 规则）：clickNode · 成功","actionType":"clickNode","result":true,"durationMs":16,"subsId":667,"subsVers…
- [12-21 02:09:21]ℹ️ 🧭 应用暂无规则（com.vivo.card）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-21 02:09:22]ℹ️ 🧱 规则未参与评估（com.vivo.upslide）：已停用组[功能类-交互池-微信扫码] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-交互池-微信扫码"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-21 02:09:29]ℹ️ 🧱 规则未参与评估（com.tencent.mm）：已停用组[分段广告-朋友圈广告/功能类-微信设备快捷登录/功能类-自动授权登录 等45组] · 当前页面(LauncherUI)不适用规则 2 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-朋友圈广告","功能类-微信设备快捷登录","功能类-自动授权登录","功能类-微信读书网页版扫码登录自动授权","功能类-自动领取红包","功能类-自动[关闭]已抢完的红包","功能类-自动[选中]发送原图","功能类-…
- [12-21 02:09:46]ℹ️ ⚙️ 触发提示文案 → 揽漫天暮色，赴一场山海
- [12-21 02:09:46]ℹ️ ⚙️ 触发提示小气泡 → 开
- [12-21 02:09:55]ℹ️ ❔ 跳过结果未确认（com.UCMobile · 开屏广告-全局 · 规则）：观察窗内无后续评估证据（页面可能已切换但无规则活动）· E2-6f7l0 {"eventId":"E2-6f7l0","appId":"com.UCMobile","activityId":"com.uc.browser.InnerUCMobile","groupName":"开屏广告-全局","ruleName":"","evidence":"none","successAt":17977…
- [12-21 02:10:03]ℹ️ ❓ 规则未命中（com.UCMobile）：116 轮评估未命中 · 组[订阅667·开屏广告 / 订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×113 · query_child_unavailable×3 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.uc.browser.InnerUCMobile","windowStartMs":1797790195441,"scans":116,"statuses":{"not_matched":113,"query_child_unavailable":3},"groups":["订阅6…
- [12-21 02:10:17]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.UCMobile）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-21 02:11:21]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.UCMobile）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-21 02:12:27]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.UCMobile）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-21 02:13:12]ℹ️ 🧱 规则未参与评估（com.smile.gifmaker）：已停用组[全屏广告-红包弹窗/局部广告-首页左侧红包悬浮控件/功能类-推荐关注 等6组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告-红包弹窗","局部广告-首页左侧红包悬浮控件","功能类-推荐关注","评价提示","全屏广告-直播间广告","分段广告-信息流广告"],"versionFilteredRules":0,"activityFiltered…
- [12-21 02:13:21]ℹ️ ❓ 规则未命中（com.smile.gifmaker）：248 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×238 · node_unavailable×10 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.webview.KwaiYodaWebViewActivity","windowStartMs":1797790392981,"scans":248,"statuses":{"not_matched":238,"node_unavailable":10…
- [12-21 02:13:37]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-21 02:14:39]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-21 02:15:49]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-21 02:17:36]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-21 02:17:40]ℹ️ 🧭 应用暂无规则（com.vivo.upslide）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-21 02:17:47]ℹ️ 🧭 应用暂无规则（com.vivo.systemuiplugin）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-21 02:18:25]ℹ️ ❓ 规则未命中（com.smile.gifmaker）：45 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×26 · node_unavailable×5 · MatchTimeout×14 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1797790401156,"scans":45,"statuses":{"not_matched":26,"node_unavailable":5,"MatchTimeout":14},"g…
- [12-21 02:18:33]ℹ️ ❓ 规则未命中（com.smile.gifmaker）：379 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×371 · query_child_unavailable×8 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1797790705409,"scans":379,"statuses":{"not_matched":371,"query_child_unavailable":8},"groups":["…
- [12-21 02:18:43]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-21 02:19:46]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-21 02:20:50]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-21 02:21:18]ℹ️ 🧭 应用暂无规则（com.quark.browser）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-21 02:21:18]ℹ️ 🧱 规则未参与评估（com.quark.browser）：已停用组[其他-设置默认浏览器提示/更新提示/全屏广告-弹窗广告 等4组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["其他-设置默认浏览器提示","更新提示","全屏广告-弹窗广告","局部广告"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-21 02:21:46]ℹ️ ❓ 规则未命中（com.smile.gifmaker）：127 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×114 · query_child_unavailable×2 · MatchTimeout×11 · 样本[规则1] ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.detail.PhotoDetailActivity","windowStartMs":1797790713415,"scans":127,"statuses":{"not_matched":114,"query_child_unavailable":…
- [12-21 02:21:54]ℹ️ ❓ 规则未命中（com.smile.gifmaker）：585 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×580 · node_unavailable×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1797790906611,"scans":585,"statuses":{"not_matched":580,"node_unavailable":5},"groups":["订阅667·开…
- [12-21 02:22:07]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-21 02:22:30]ℹ️ 🧭 应用暂无规则（com.vivo.card）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-21 02:22:30]ℹ️ 🧱 规则未参与评估（com.vivo.upslide）：已停用组[功能类-交互池-微信扫码] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-交互池-微信扫码"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-21 02:22:31]ℹ️ ❓ 规则未命中（com.smile.gifmaker）：125 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×120 · MatchTimeout×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1797790914630,"scans":125,"statuses":{"not_matched":120,"MatchTimeout":5},"groups":["订阅667·开屏广告-…
- [12-21 02:23:04]ℹ️ 🧱 规则未参与评估（com.alibaba.android.rimet）：已停用组[局部广告-消息列表上方广告/功能类-文件即将过期提示/功能类-自动点击原图 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["局部广告-消息列表上方广告","功能类-文件即将过期提示","功能类-自动点击原图","更新提示","功能类-扫码自动登录桌面版"],"versionFilteredRules":0,"activityFilteredRules":…
- [12-21 02:23:06]ℹ️ ❓ 规则未命中（com.smile.gifmaker）：149 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×144 · node_unavailable×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.detail.PhotoDetailActivity","windowStartMs":1797790951330,"scans":149,"statuses":{"not_matched":144,"node_unavailable":5},"gro…
- [12-21 02:23:19]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-21 02:23:20]ℹ️ 🧱 规则未参与评估（com.smile.gifmaker）：已停用组[全屏广告-红包弹窗/局部广告-首页左侧红包悬浮控件/功能类-推荐关注 等6组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告-红包弹窗","局部广告-首页左侧红包悬浮控件","功能类-推荐关注","评价提示","全屏广告-直播间广告","分段广告-信息流广告"],"versionFilteredRules":0,"activityFiltered…
- [12-21 02:24:18]ℹ️ 🧭 应用暂无规则（com.vivo.smartshot）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-21 02:24:19]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-21 02:24:40]ℹ️ 🧭 应用暂无规则（com.vivo.browser）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-21 02:24:40]ℹ️ 🧱 规则未参与评估（com.vivo.browser）：已停用组[功能类-免流提示/局部广告-天气详情页面] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-免流提示","局部广告-天气详情页面"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-21 02:25:58]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-21 02:28:07]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-21 02:28:08]ℹ️ 🧭 应用暂无规则（com.vivo.upslide）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-21 02:28:43]ℹ️ 🧭 应用暂无规则（com.vivo.systemuiplugin）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-21 02:29:12]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-21 02:30:20]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-21 02:31:22]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-21 02:32:29]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-21 02:33:53]ℹ️ 🧱 规则未参与评估（com.smile.gifmaker）：已停用组[全屏广告-红包弹窗/局部广告-首页左侧红包悬浮控件/功能类-推荐关注 等6组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告-红包弹窗","局部广告-首页左侧红包悬浮控件","功能类-推荐关注","评价提示","全屏广告-直播间广告","分段广告-信息流广告"],"versionFilteredRules":0,"activityFiltered…
- [12-21 02:33:53]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-21 02:35:34]ℹ️ ❓ 规则未命中（com.coolapk.market）：28 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×28 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.coolapk.market.view.main.MainActivity","windowStartMs":1797790130519,"scans":28,"statuses":{"not_matched":28},"groups":["订阅667·开屏广告"],"sample…
- [12-21 02:35:34]ℹ️ ❓ 规则未命中（com.UCMobile）：415 轮评估未命中 · 组[订阅667·开屏广告 / 订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×394 · node_unavailable×11 · query_child_unavailable×3 · MatchTimeout×7 · 样本[规则0] ——上传日志可 {"activityId":"com.uc.browser.InnerUCMobile","windowStartMs":1797790203467,"scans":415,"statuses":{"not_matched":394,"node_unavailable":11,"query_child_unavaila…
- [12-21 02:35:34]ℹ️ ❓ 规则未命中（com.smile.gifmaker）：898 轮评估未命中（节流汇总：4 窗口同款 · 自 1797790986808） · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×867 · query_child_unavailable×8 · MatchTimeout×23 · 样本[规则0] ——上传 {"activityId":"com.yxcorp.gifshow.detail.PhotoDetailActivity","windowStartMs":1797790986808,"scans":898,"statuses":{"not_matched":867,"query_child_unavailable":…
- [12-21 02:35:34]ℹ️ ❓ 规则未命中（com.android.permissioncontroller）：29 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×24 · node_unavailable×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.android.permissioncontroller.permission.ui.GrantPermissionsActivity","windowStartMs":1797790878763,"scans":29,"statuses":{"not_matched":24,"n…
- [12-21 02:35:34]ℹ️ ❓ 规则未命中（com.alibaba.android.rimet）：27 轮评估未命中 · 组[订阅667·开屏广告-全局] · not_matched×27 · 样本[规则0] ——上传日志可帮我们补规则 {"windowStartMs":1797790984311,"scans":27,"statuses":{"not_matched":27},"groups":["订阅667·开屏广告-全局"],"sampleRule":"规则0","sampleSelector":"[text*=\"跳过\"][text.leng…

## 4. 异常与失败
（窗口内无警告/错误级记录）
- 上次崩溃堆栈: 无

## 5. 统计摘要
- 详细窗口(120 条内): 执行动作 2 · 动作失败 0 · 匹配未命中汇总 14 · 记录共 71 条
- 失败原因链: 规则未参与评估 13 · 点击后广告疑似仍在 0 · 引擎闸门拦截 21
- 跳过结果链: 已确认广告消失 0 · 结果未确认 1（eventId 关联动作行）
- 匹配性能窗口(最近样本): 事件→动作 55/55(n=2) · 动作API耗时 16/16(n=2)（p50/p95, ms）
- 应用触发榜: UC浏览器(com.UCMobile) 2 次（动作执行口径，非确认跳过）

## 6. 日志说明
- 采集范围: 详细引擎日志表(上限 1200 条,本次取最近 120 条) + 触发记录表(上限 500 条,本次取 30 条) + 崩溃存档(≤20 份,非删除式读取)
- 统计口径: 「进程本次启动」计数为本次进程生命周期累计;「窗口」指本次上传所取日志条数范围;能耗口径与 7.15.14 一致(系数估算,非实测)
- 失败诊断链: 规则未参与评估(停用/不兼容/版本门槛/页面不适用) · 规则未命中(含首个未命中样本) · 动作失败(细分节点不可见/拒绝点击/手势缺失) · 点击后广告疑似仍在(代理信号) · 引擎闸门拦截
- 跳过结果状态机(v8.1.1): 动作成功后 8s 观察窗内——同规则不再命中或页面切换 → splash_dismissed；无后续证据 → result_unknown；同规则再次命中 → action_no_effect 链。同一 eventId 贯穿动作行与结果行
- 性能口径: p50/p95 为最近 64 个样本的分布，事件→动作为「事件到达→动作完成」粗口径（含排队），扫描→命中为单轮扫描内首个命中耗时
- 口径说明(v8.1.8): 「执行动作/触发/累计触发」= 动作执行成功，不等于广告确认消失；只有「已确认广告消失」才是确认口径（动作行与结果行经 eventId 关联）
- 脱敏说明: 手机号/身份证/邮箱/IPv4 在提交前后双层脱敏;屏幕内容不会上传;订阅与规则数据仅含包名/类名/选择器文本
