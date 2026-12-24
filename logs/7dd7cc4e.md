<!-- skip-ad-record:{"schema":2,"type":"engine-log","device":"7dd7cc4e","model":"blackshark SHARK PAR-A0","android":"12","sdk":31,"ver":"2.1.49","code":98100,"ch":"72小时自动","at":"2026-12-24T14:37:16Z"} -->

## 0. 批次历史（本设备上传事务日志，最近 2 次）
| 时间 | 版本 | 动作 | 确认消失 | 未命中 | 失败 |
|---|---|---|---|---|---|
| 2026-12-24 22:37 | v2.1.49 | 3 | 2 | 30 | 0 |
| 2026-12-21 22:14 | v2.1.47 | 2 | 2 | 39 | 0 |

## 1. 基本环境
- 应用: 开屏卫士 v2.1.49 (98100) · 通道 gkd
- 设备: blackshark SHARK PAR-A0 (patriot), Android 12 (SDK 31)
- 上传设备号: 7dd7cc4e（安装内稳定随机标识，用于日志归并关联，非硬件标识）
- 引擎状态: 无障碍服务运行中
- 上传时前台应用: 
- 进程本次启动: 无障碍事件 1385 · 规则扫描 220 · 拦截总数(累计) 7
- 上传通道: 72小时自动
- 能耗估算: 462 µWh（事件 1385×0.22 + 扫描 220×0.72，系数估算非实测）

## 2. 最新触发记录（最多 30 条）
- [12-24 20:41:58] ⚡ 执行动作（百度网盘 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/root/fresh/108ms {"kind":"action_performed","message":"⚡ 执行动作（百度网盘 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/root/fresh/108ms","actionType":"clickNode","result":true,"durationMs":42,… · 🔁点击后广告疑似仍在
- [12-24 20:30:50] ⚡ 执行动作（花瓣测速 · 更新提示-全局 · 规则）：clickNode · 成功 · 检出:/event/fresh/14ms {"kind":"action_performed","message":"⚡ 执行动作（花瓣测速 · 更新提示-全局 · 规则）：clickNode · 成功 · 检出:/event/fresh/14ms","actionType":"clickNode","result":true,"durationMs":17,… · ✅已确认广告消失
- [12-24 20:20:21] ⚡ 执行动作（花瓣测速 · 更新提示-全局 · 规则）：clickNode · 成功 · 检出:/root/fresh/14ms {"kind":"action_performed","message":"⚡ 执行动作（花瓣测速 · 更新提示-全局 · 规则）：clickNode · 成功 · 检出:/root/fresh/14ms","actionType":"clickNode","result":true,"durationMs":15,"… · ✅已确认广告消失
- [12-24 17:34:27] 拼多多(com.xunmeng.pinduoduo) · 本地订阅 · 组[开屏广告] · 规则2 · 结果未记录(旧版数据)
- [12-22 14:15:29] 网易爆米花(com.netease.filmlytv) · 订阅#667 · 组[更新提示-全局] · 规则0 · 结果未记录(旧版数据)
- [12-21 21:53:34] 百度网盘(com.baidu.netdisk) · 订阅#667 · 组[开屏广告-全局] · 规则0 · 结果未记录(旧版数据)
- [12-21 21:51:56] 百度网盘(com.baidu.netdisk) · 订阅#667 · 组[开屏广告-全局] · 规则0 · 结果未记录(旧版数据)

## 3. 详细执行记录（引擎日志最近 120 条，时间正序；表内保留最近 1200 条）
- [12-24 20:18:02]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-24 20:18:18]ℹ️ ❓ 规则未命中（com.UCMobile）：43 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局 / 订阅667·开屏广告] · not_matched×36 · MatchTimeout×7 · 样本[规则2] ——上传日志可帮我们补规则 {"activityId":"com.uc.browser.InnerUCMobile","windowStartMs":1798114606444,"scans":43,"statuses":{"not_matched":36,"MatchTimeout":7},"groups":["订阅667·开屏广告-全局","…
- [12-24 20:18:26]ℹ️ ❓ 规则未命中（com.UCMobile）：176 轮评估未命中 · 组[订阅667·开屏广告 / 订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×147 · node_unavailable×29 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.uc.browser.InnerUCMobile","windowStartMs":1798114698014,"scans":176,"statuses":{"not_matched":147,"node_unavailable":29},"groups":["订阅667·开屏广…
- [12-24 20:18:53]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.UCMobile）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 20:19:43]ℹ️ ❓ 规则未命中（com.UCMobile）：36 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局 / 订阅667·开屏广告] · node_unavailable×10 · not_matched×19 · MatchTimeout×7 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.uc.browser.InnerUCMobile","windowStartMs":1798114706206,"scans":36,"statuses":{"node_unavailable":10,"not_matched":19,"MatchTimeout":7},"grou…
- [12-24 20:19:51]ℹ️ ❓ 规则未命中（com.UCMobile）：227 轮评估未命中 · 组[订阅667·开屏广告 / 订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×212 · node_unavailable×15 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.uc.browser.InnerUCMobile","windowStartMs":1798114783408,"scans":227,"statuses":{"not_matched":212,"node_unavailable":15},"groups":["订阅667·开屏广…
- [12-24 20:19:53]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.UCMobile）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 20:20:21]ℹ️ ⚡ 执行动作（花瓣测速 · 更新提示-全局 · 规则）：clickNode · 成功 · 检出:/root/fresh/14ms {"kind":"action_performed","message":"⚡ 执行动作（花瓣测速 · 更新提示-全局 · 规则）：clickNode · 成功 · 检出:/root/fresh/14ms","actionType":"clickNode","result":true,"durationMs":15,"…
- [12-24 20:20:29]ℹ️ ✅ 跳过结果确认（com.huawei.genexcloud.speedtest · 更新提示-全局 · 规则）：页面切换 · 8038ms 内取得证据 · E1-9xv8a {"eventId":"E1-9xv8a","appId":"com.huawei.genexcloud.speedtest","activityId":"com.huawei.genexcloud.speedtest.update.UpdateActivity","groupName":"更新提示-全局","rule…
- [12-24 20:20:31]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.huawei.genexcloud.speedtest）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 20:21:10]ℹ️ ❓ 规则未命中（com.huawei.genexcloud.speedtest）：51 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×51 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.huawei.genexcloud.speedtest.ui.SpeedMainActivity","windowStartMs":1798114862373,"scans":51,"statuses":{"not_matched":51},"groups":["订阅667·开屏广…
- [12-24 20:21:35]ℹ️ 🧱 规则未参与评估（com.UCMobile）：已停用组[分段广告-信息流广告/权限提示-通知权限/其他-请求添加桌面快捷方式弹窗] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-信息流广告","权限提示-通知权限","其他-请求添加桌面快捷方式弹窗"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-24 20:21:37]ℹ️ 🧭 应用暂无规则（com.iflytek.inputmethod.blackshark）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-24 20:21:45]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.UCMobile）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 20:22:46]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.UCMobile）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 20:23:47]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.UCMobile）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 20:24:43]ℹ️ 🧭 应用暂无规则（com.miui.aod）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-24 20:25:22]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-24 20:25:22]ℹ️ 🧭 应用暂无规则（com.blackshark.gamewindowservice）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-24 20:25:32]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-24 20:26:39]ℹ️ ❓ 规则未命中（com.huawei.genexcloud.speedtest）：23 轮评估未命中 · 组[订阅667·更新提示-全局 / 订阅667·青少年模式-全局 / 订阅667·开屏广告-全局] · not_matched×17 · MatchTimeout×6 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.huawei.genexcloud.speedtest.ui.SpeedMainActivity","windowStartMs":1798114870482,"scans":23,"statuses":{"not_matched":17,"MatchTimeout":6},"gr…
- [12-24 20:26:47]ℹ️ ❓ 规则未命中（com.huawei.genexcloud.speedtest）：64 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×64 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.huawei.genexcloud.speedtest.ui.SpeedMainActivity","windowStartMs":1798115199253,"scans":64,"statuses":{"not_matched":64},"groups":["订阅667·开屏广…
- [12-24 20:26:59]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.huawei.genexcloud.speedtest）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 20:27:41]ℹ️ 🧭 应用暂无规则（com.miui.securityinputmethod）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-24 20:28:02]ℹ️ 🧭 应用暂无规则（com.miui.securitycenter）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-24 20:28:03]ℹ️ 🧱 规则未参与评估（com.miui.securitycenter）：已停用组[功能类-USB安装应用,自动点击[继续安装]/功能类-禁止获取定位/功能类-使用返回退出时直接点击[退出] 等10组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-USB安装应用,自动点击[继续安装]","功能类-禁止获取定位","功能类-使用返回退出时直接点击[退出]","功能类-电量已低于20%","功能类-高敏感权限自动确定","功能类-应用信息页-自启动提示","功能类-自动允…
- [12-24 20:28:04]ℹ️ ❓ 规则未命中（com.UCMobile）：4 轮评估未命中 · 组[订阅667·开屏广告 / 订阅667·开屏广告-全局] · not_matched×4 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.uc.browser.InnerUCMobile","windowStartMs":1798115238161,"scans":4,"statuses":{"not_matched":4},"groups":["订阅667·开屏广告","订阅667·开屏广告-全局"],"sampl…
- [12-24 20:28:12]ℹ️ ❓ 规则未命中（com.UCMobile）：161 轮评估未命中 · 组[订阅667·开屏广告 / 订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×144 · node_unavailable×17 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.uc.browser.InnerUCMobile","windowStartMs":1798115284555,"scans":161,"statuses":{"not_matched":144,"node_unavailable":17},"groups":["订阅667·开屏广…
- [12-24 20:28:14]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.UCMobile）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 20:29:14]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.UCMobile）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 20:29:38]ℹ️ ❓ 规则未命中（com.UCMobile）：33 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局 / 订阅667·开屏广告] · not_matched×22 · MatchTimeout×11 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.uc.browser.InnerUCMobile","windowStartMs":1798115292830,"scans":33,"statuses":{"not_matched":22,"MatchTimeout":11},"groups":["订阅667·开屏广告-全局",…
- [12-24 20:29:46]ℹ️ ❓ 规则未命中（com.UCMobile）：180 轮评估未命中 · 组[订阅667·开屏广告 / 订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×166 · node_unavailable×14 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.uc.browser.InnerUCMobile","windowStartMs":1798115378363,"scans":180,"statuses":{"not_matched":166,"node_unavailable":14},"groups":["订阅667·开屏广…
- [12-24 20:30:48]ℹ️ ❓ 规则未命中（com.huawei.genexcloud.speedtest）：41 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×36 · MatchTimeout×5 · 样本[规则2] ——上传日志可帮我们补规则 {"activityId":"com.huawei.genexcloud.speedtest.ui.SpeedMainActivity","windowStartMs":1798115215457,"scans":41,"statuses":{"not_matched":36,"MatchTimeout":5},"gr…
- [12-24 20:30:50]ℹ️ ⚡ 执行动作（花瓣测速 · 更新提示-全局 · 规则）：clickNode · 成功 · 检出:/event/fresh/14ms {"kind":"action_performed","message":"⚡ 执行动作（花瓣测速 · 更新提示-全局 · 规则）：clickNode · 成功 · 检出:/event/fresh/14ms","actionType":"clickNode","result":true,"durationMs":17,…
- [12-24 20:30:58]ℹ️ ✅ 跳过结果确认（com.huawei.genexcloud.speedtest · 更新提示-全局 · 规则）：页面切换 · 8456ms 内取得证据 · E2-bqwg {"eventId":"E2-bqwg","appId":"com.huawei.genexcloud.speedtest","activityId":"com.huawei.genexcloud.speedtest.update.UpdateActivity","groupName":"更新提示-全局","ruleN…
- [12-24 20:30:58]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.huawei.genexcloud.speedtest）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 20:31:42]ℹ️ ❓ 规则未命中（com.tencent.lolm）：23 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×23 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.tencent.lolm.lgame","windowStartMs":1798115476373,"scans":23,"statuses":{"not_matched":23},"groups":["订阅667·开屏广告-全局","订阅667·更新提示-全局","订阅667·青…
- [12-24 20:31:50]ℹ️ ❓ 规则未命中（com.tencent.lolm）：156 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×136 · node_unavailable×20 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.tencent.lolm.lgame","windowStartMs":1798115502691,"scans":156,"statuses":{"not_matched":136,"node_unavailable":20},"groups":["订阅667·开屏广告-全局",…
- [12-24 20:31:53]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.lolm）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 20:32:53]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.lolm）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 20:32:58]ℹ️ 🧱 规则未参与评估（com.UCMobile）：已停用组[分段广告-信息流广告/权限提示-通知权限/其他-请求添加桌面快捷方式弹窗] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-信息流广告","权限提示-通知权限","其他-请求添加桌面快捷方式弹窗"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-24 20:34:09]ℹ️ 🧭 应用暂无规则（com.iflytek.inputmethod.blackshark）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-24 20:34:13]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.UCMobile）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 20:34:33]ℹ️ ❓ 规则未命中（com.UCMobile）：38 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局 / 订阅667·开屏广告] · node_unavailable×12 · not_matched×18 · MatchTimeout×8 ——上传日志可帮我们补规则 {"activityId":"com.uc.browser.InnerUCMobile","windowStartMs":1798115651875,"scans":38,"statuses":{"node_unavailable":12,"not_matched":18,"MatchTimeout":8},"grou…
- [12-24 20:34:41]ℹ️ ❓ 规则未命中（com.UCMobile）：181 轮评估未命中 · 组[订阅667·开屏广告 / 订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×152 · node_unavailable×29 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.uc.browser.InnerUCMobile","windowStartMs":1798115673561,"scans":181,"statuses":{"not_matched":152,"node_unavailable":29},"groups":["订阅667·开屏广…
- [12-24 20:35:14]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.UCMobile）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 20:35:28]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-24 20:36:37]ℹ️ ❓ 规则未命中（com.UCMobile）：37 轮评估未命中 · 组[订阅667·开屏广告 / 订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×25 · node_unavailable×5 · MatchTimeout×7 · 样本[规则1] ——上传日志可帮我们补规则 {"activityId":"com.uc.browser.InnerUCMobile","windowStartMs":1798115681568,"scans":37,"statuses":{"not_matched":25,"node_unavailable":5,"MatchTimeout":7},"group…
- [12-24 20:36:45]ℹ️ ❓ 规则未命中（com.UCMobile）：170 轮评估未命中 · 组[订阅667·开屏广告 / 订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×163 · node_unavailable×7 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.uc.browser.InnerUCMobile","windowStartMs":1798115797139,"scans":170,"statuses":{"not_matched":163,"node_unavailable":7},"groups":["订阅667·开屏广告…
- [12-24 20:36:47]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.UCMobile）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 20:37:45]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-24 20:37:45]ℹ️ 🧭 应用暂无规则（com.miui.securityinputmethod）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-24 20:38:15]ℹ️ 🧭 应用暂无规则（com.miui.aod）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-24 20:38:16]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-24 20:40:47]ℹ️ 🧭 应用暂无规则（com.blackshark.gamewindowservice）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-24 20:40:57]ℹ️ 🔔 发现新版本 v2.1.49（顶部横幅已提示，下载见「版本」页）
- [12-24 20:41:56]ℹ️ 🧱 规则未参与评估（com.baidu.netdisk）：已停用组[全屏广告-弹窗广告/局部广告-卡片广告/更新提示 等7组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告-弹窗广告","局部广告-卡片广告","更新提示","权限提示-通知权限","评价提示","局部广告-悬浮广告","分段广告-暂不开启自动备份"],"versionFilteredRules":0,"activityFilt…
- [12-24 20:41:58]ℹ️ ⚡ 执行动作（百度网盘 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/root/fresh/108ms {"kind":"action_performed","message":"⚡ 执行动作（百度网盘 · 开屏广告-全局 · 规则）：clickNode · 成功 · 检出:/root/fresh/108ms","actionType":"clickNode","result":true,"durationMs":42,…
- [12-24 20:41:58]⚠️ 🔁 点击后广告疑似仍在（com.baidu.netdisk · 开屏广告-全局 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E3-q2c5 ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-24 20:42:30]ℹ️ 🧭 应用暂无规则（com.miui.securitycenter）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-24 20:42:30]ℹ️ 🧱 规则未参与评估（com.miui.securitycenter）：已停用组[功能类-USB安装应用,自动点击[继续安装]/功能类-禁止获取定位/功能类-使用返回退出时直接点击[退出] 等10组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-USB安装应用,自动点击[继续安装]","功能类-禁止获取定位","功能类-使用返回退出时直接点击[退出]","功能类-电量已低于20%","功能类-高敏感权限自动确定","功能类-应用信息页-自启动提示","功能类-自动允…
- [12-24 20:43:00]ℹ️ 🧭 应用暂无规则（com.blackshark.packageinstaller）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-24 20:43:18]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-24 20:43:19]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-24 20:43:21]ℹ️ ✅ 全局规则组审计：3 组启用、全局规则 5 条——开屏广告-全局链路健康（普通应用由全局组兜底命中）
- [12-24 20:43:21]ℹ️ 🧭 应用暂无规则（com.miui.aod）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-24 20:43:31]ℹ️ 🧭 应用暂无规则（com.blackshark.gamewindowservice）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-24 20:43:32]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-24 20:44:04]⚠️ ⚠️ 订阅更新失败（id=667）：SubscriptionUpdateUrlRequestFailed · 源：https://gcore.jsdelivr.net/gh/Lin-arm/GKD_subscription@main/dist/gkd.json5
- [12-24 20:44:04]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-24 21:35:29]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-24 21:35:32]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-24 21:36:00]ℹ️ ✅ 全局规则组审计：3 组启用、全局规则 5 条——开屏广告-全局链路健康（普通应用由全局组兜底命中）
- [12-24 21:36:09]ℹ️ ❓ 规则未命中（com.tencent.lolm）：120 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×95 · node_unavailable×25 · 样本[规则0] ——上传日志可帮我们补规则 {"windowStartMs":1798119360846,"scans":120,"statuses":{"not_matched":95,"node_unavailable":25},"groups":["订阅667·开屏广告-全局","订阅667·更新提示-全局","订阅667·青少年模式-全局"],"samp…
- [12-24 21:36:13]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.lolm）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 21:37:13]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.lolm）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 21:38:14]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.lolm）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 21:39:14]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.lolm）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 21:40:15]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.lolm）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 21:41:15]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.lolm）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 21:42:16]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.lolm）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 21:43:17]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.lolm）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 21:44:17]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.lolm）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 21:45:18]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.lolm）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 21:46:18]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.lolm）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 21:47:19]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.lolm）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 21:48:19]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.tencent.lolm）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 21:49:33]ℹ️ 🧭 应用暂无规则（com.miui.aod）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-24 21:49:34]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-24 22:22:54]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-24 22:22:55]ℹ️ 🧭 应用暂无规则（com.blackshark.gamewindowservice）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-24 22:23:55]ℹ️ 🧭 应用暂无规则（com.miui.aod）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-24 22:23:55]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-24 22:25:09]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-24 22:25:09]ℹ️ ⏸️ 扫描未执行（screen_not_interactive）——引擎闸门拦截，广告不会被处理
- [12-24 22:27:24]ℹ️ 🧱 规则未参与评估（com.phoenix.read）：已停用组[功能类-[上滑]继续看短剧/权限提示-通知权限] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-[上滑]继续看短剧","权限提示-通知权限"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-24 22:27:26]ℹ️ 🧭 应用暂无规则（com.adguard.android）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-24 22:28:07]ℹ️ 🧭 应用暂无规则（miui.systemui.plugin）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-24 22:28:08]ℹ️ ❓ 规则未命中（com.phoenix.read）：72 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×66 · node_unavailable×6 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.pages.main.MainFragmentActivity","windowStartMs":1798122479671,"scans":72,"statuses":{"not_matched":66,"node_unavailable":6},"gro…
- [12-24 22:28:08]ℹ️ 🧭 应用暂无规则（com.miui.misound）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-24 22:28:09]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 22:28:26]ℹ️ ❓ 规则未命中（com.phoenix.read）：15 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · node_unavailable×5 · not_matched×1 · MatchTimeout×9 ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.component.shortvideo.impl.ShortSeriesActivity","windowStartMs":1798122488166,"scans":15,"statuses":{"node_unavailable":5,"not_mat…
- [12-24 22:28:34]ℹ️ ❓ 规则未命中（com.phoenix.read）：88 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×88 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.component.shortvideo.impl.ShortSeriesActivity","windowStartMs":1798122506048,"scans":88,"statuses":{"not_matched":88},"groups":["…
- [12-24 22:29:02]ℹ️ ❓ 规则未命中（com.phoenix.read）：20 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×9 · query_child_unavailable×2 · MatchTimeout×9 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.component.shortvideo.impl.ShortSeriesActivity","windowStartMs":1798122514103,"scans":20,"statuses":{"not_matched":9,"query_child_…
- [12-24 22:29:10]ℹ️ ❓ 规则未命中（com.phoenix.read）：91 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×91 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.component.shortvideo.impl.ShortSeriesActivity","windowStartMs":1798122542701,"scans":91,"statuses":{"not_matched":91},"groups":["…
- [12-24 22:29:12]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 22:30:12]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 22:30:17]ℹ️ ❓ 规则未命中（com.phoenix.read）：19 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×10 · MatchTimeout×9 · 样本[规则1] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.component.shortvideo.impl.ShortSeriesActivity","windowStartMs":1798122550741,"scans":19,"statuses":{"not_matched":10,"MatchTimeou…
- [12-24 22:30:25]ℹ️ ❓ 规则未命中（com.phoenix.read）：130 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×130 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.component.shortvideo.impl.ShortSeriesActivity","windowStartMs":1798122617232,"scans":130,"statuses":{"not_matched":130},"groups":…
- [12-24 22:31:00]ℹ️ ❓ 规则未命中（com.phoenix.read）：30 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×15 · node_unavailable×6 · MatchTimeout×9 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.component.shortvideo.impl.ShortSeriesActivity","windowStartMs":1798122625731,"scans":30,"statuses":{"not_matched":15,"node_unavai…
- [12-24 22:31:08]ℹ️ ❓ 规则未命中（com.phoenix.read）：105 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×105 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.component.shortvideo.impl.ShortSeriesActivity","windowStartMs":1798122660534,"scans":105,"statuses":{"not_matched":105},"groups":…
- [12-24 22:31:13]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 22:32:13]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 22:33:13]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 22:34:14]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 22:35:14]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 22:36:15]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 22:37:15]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-24 22:37:15]ℹ️ ❓ 规则未命中（com.tencent.lolm）：30 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×20 · node_unavailable×5 · MatchTimeout×5 · 样本[规则0] ——上传日志可帮我们补规则 {"windowStartMs":1798119369013,"scans":30,"statuses":{"not_matched":20,"node_unavailable":5,"MatchTimeout":5},"groups":["订阅667·开屏广告-全局","订阅667·更新提示-全局","订阅667·青…
- [12-24 22:37:15]ℹ️ ❓ 规则未命中（com.phoenix.read）：26 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×17 · MatchTimeout×9 · 样本[规则2] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.component.shortvideo.impl.ShortSeriesActivity","windowStartMs":1798123028544,"scans":26,"statuses":{"not_matched":17,"MatchTimeou…

## 4. 异常与失败
- [12-24 20:41:58] 🔁 点击后广告疑似仍在（com.baidu.netdisk · 开屏广告-全局 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E3-q2c5 ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-24 20:44:04] ⚠️ 订阅更新失败（id=667）：SubscriptionUpdateUrlRequestFailed · 源：https://gcore.jsdelivr.net/gh/Lin-arm/GKD_subscription@main/dist/gkd.json5
- 上次崩溃堆栈: 无

## 5. 统计摘要
- 详细窗口(120 条内): 执行动作 3 · 动作失败 0 · 匹配未命中汇总 30 · 记录共 120 条
- 失败原因链: 规则未参与评估 12 · 点击后广告疑似仍在 1 · 引擎闸门拦截 45
- 跳过结果链: 已确认广告消失 2 · 结果未确认 0（eventId 关联动作行）
- 检出通道窗口: 地板补偿派发 781 次
- 应用触发榜: 百度网盘(com.baidu.netdisk) 3 次（动作执行口径，非确认跳过）
- 应用触发榜: 花瓣测速(com.huawei.genexcloud.speedtest) 2 次（动作执行口径，非确认跳过）
- 应用触发榜: 拼多多(com.xunmeng.pinduoduo) 1 次（动作执行口径，非确认跳过）
- 应用触发榜: 网易爆米花(com.netease.filmlytv) 1 次（动作执行口径，非确认跳过）

## 6. 日志说明
- 采集范围: 详细引擎日志表(上限 1200 条,本次取最近 120 条) + 触发记录表(上限 500 条,本次取 30 条) + 崩溃存档(≤20 份,非删除式读取)
- 统计口径: 「进程本次启动」计数为本次进程生命周期累计;「窗口」指本次上传所取日志条数范围;能耗口径与 7.15.14 一致