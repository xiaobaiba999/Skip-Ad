<!-- skip-ad-record:{"schema":2,"type":"engine-log","device":"dc50add6","model":"HONOR BVL-AN00","android":"17","sdk":37,"ver":"2.1.49","code":98100,"ch":"72小时自动","at":"2026-12-22T16:09:52Z"} -->

## 0. 批次历史（本设备上传事务日志，最近 1 次）
| 时间 | 版本 | 动作 | 确认消失 | 未命中 | 失败 |
|---|---|---|---|---|---|
| 2026-12-23 00:09 | v2.1.49 | 0 | 0 | 31 | 0 |

## 1. 基本环境
- 应用: 开屏卫士 v2.1.49 (98100) · 通道 gkd
- 设备: HONOR BVL-AN00 (HNBVL-AN00), Android 17 (SDK 37)
- 上传设备号: dc50add6（安装内稳定随机标识，用于日志归并关联，非硬件标识）
- 引擎状态: 无障碍服务运行中
- 上传时前台应用: 
- 进程本次启动: 无障碍事件 2657 · 规则扫描 1341 · 拦截总数(累计) 0
- 上传通道: 72小时自动
- 能耗估算: 1549 µWh（事件 2657×0.22 + 扫描 1341×0.72，系数估算非实测）

## 2. 最新触发记录（最多 30 条）
（暂无触发记录：引擎尚未成功执行任何规则——结合第 3 节匹配未命中汇总可定位原因）

## 3. 详细执行记录（引擎日志最近 120 条，时间正序；表内保留最近 1200 条）
- [12-22 23:39:07]⚠️ 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := false，与首页「暂停防护」按钮语义一致）
- [12-22 23:39:07]ℹ️ 🧩 内嵌订阅已启用：id667的GKD订阅🚀（id=667 · 1014 款应用）
- [12-22 23:39:07]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-22 23:39:07]ℹ️ 📦 厂商预装应用补充规则已合入本地订阅（批次 v13）：新增 14 款：com.hihonor.cloudmusic、com.hihonor.youku.video、com.hihonor.health、cn.longniu.pages、com.chuange.youjia、com.yxl.medicinemanager、com.zhaopin.social、com.douban.frodo、c
- [12-22 23:39:07]ℹ️ 🛡️ 豆瓣开屏误触治理（#2237）：上游订阅坐标点击组已默认停用，官方安全规则（文本/控件面，无坐标）已合入本地订阅——需要坐标兜底可在订阅页按应用重开
- [12-22 23:39:07]ℹ️ 🛡️ 微信朋友圈误触治理（#2302）：上游订阅朋友圈规则组已默认停用（头像启发式坐标 + 任意页返回键 = 误触源），官方精准版已合入本地订阅（默认关：文字/结构点击 + 隐藏广告标记坐标限 3 次 + 返回键只救广告落地页）——需要朋友圈广告跳过的请在订阅页开启官方组
- [12-22 23:39:07]ℹ️ 🛡️ 拼多多 back 误触治理（#2804）：上游订阅弹窗广告规则组已默认停用（返回键动作挂在首页主框架上——点个人中心被弹回首页的误触源），官方安全版已合入本地订阅（只点结构关闭钮，绝不按返回键）——需要弹窗跳过的请在订阅页开启安全版组
- [12-22 23:39:10]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-22 23:39:14]ℹ️ 🔔 发现新版本 v2.1.49（顶部横幅已提示，下载见「版本」页）
- [12-22 23:39:53]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-22 23:39:54]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-22 23:42:56]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-22 23:42:56]ℹ️ ✅ 全局规则组审计：3 组启用、全局规则 4 条——开屏广告-全局链路健康（普通应用由全局组兜底命中）
- [12-22 23:42:56]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-22 23:42:56]ℹ️ ⏸️ 扫描未执行（matching_disabled）——引擎闸门拦截，广告不会被处理
- [12-22 23:42:57]ℹ️ 🧱 规则未参与评估（com.hihonor.android.launcher）：已停用组[功能类-[不]添加小部件到桌面] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-[不]添加小部件到桌面"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-22 23:42:59]⚠️ 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := true，与首页「暂停防护」按钮语义一致）
- [12-22 23:43:07]ℹ️ ⏸ 防护已暂停（暂停期间不匹配不点击）
- [12-22 23:43:08]ℹ️ ▶ 防护已恢复（匹配+点击全开）
- [12-22 23:43:27]ℹ️ 🧭 应用暂无规则（com.hihonor.systemmanager）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-22 23:43:27]ℹ️ 🧱 规则未参与评估（com.hihonor.systemmanager）：已停用组[功能类-自动禁止应用跳转] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动禁止应用跳转"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-22 23:43:41]ℹ️ 🧭 应用暂无规则（com.hihonor.hiboard）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-22 23:44:02]ℹ️ 🧱 规则未参与评估（com.larus.nova）：已停用组[功能类-自动创建新对话/全屏广告] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动创建新对话","全屏广告"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-22 23:44:10]ℹ️ ❓ 规则未命中（com.larus.nova）：200 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×200 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.larus.home.impl.MainActivity","windowStartMs":1797954242546,"scans":200,"statuses":{"not_matched":200},"groups":["订阅667·开屏广告-全局","订阅667·更新提示-…
- [12-22 23:44:13]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.larus.nova）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 23:44:57]ℹ️ ❓ 规则未命中（com.larus.nova）：40 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×31 · MatchTimeout×9 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.larus.home.impl.MainActivity","windowStartMs":1797954250697,"scans":40,"statuses":{"not_matched":31,"MatchTimeout":9},"groups":["订阅667·开屏广告-全…
- [12-22 23:45:11]ℹ️ 🧱 规则未参与评估（com.wuba.zhuanzhuan）：已停用组[更新提示/全屏广告-弹窗广告/评价提示] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["更新提示","全屏广告-弹窗广告","评价提示"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-22 23:45:13]ℹ️ 🧭 应用暂无规则（com.baidu.input_hihonor）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-22 23:45:20]ℹ️ ❓ 规则未命中（com.wuba.zhuanzhuan）：93 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·青少年模式-全局] · not_matched×85 · node_unavailable×8 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.zhuanzhuan.search.v3.SearchActivity","windowStartMs":1797954312252,"scans":93,"statuses":{"not_matched":85,"node_unavailable":8},"groups":["订…
- [12-22 23:45:22]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.wuba.zhuanzhuan）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 23:45:29]ℹ️ ❓ 规则未命中（com.wuba.zhuanzhuan）：40 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·青少年模式-全局] · not_matched×32 · node_unavailable×4 · MatchTimeout×4 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.zhuanzhuan.searchresult.NativeSearchResultActivityV5","windowStartMs":1797954320970,"scans":40,"statuses":{"not_matched":32,"node_unavailable…
- [12-22 23:45:37]ℹ️ ❓ 规则未命中（com.wuba.zhuanzhuan）：108 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·青少年模式-全局] · node_unavailable×24 · not_matched×84 ——上传日志可帮我们补规则 {"windowStartMs":1797954329196,"scans":108,"statuses":{"node_unavailable":24,"not_matched":84},"groups":["订阅667·开屏广告-全局","订阅667·青少年模式-全局"]}
- [12-22 23:45:51]ℹ️ ❓ 规则未命中（com.wuba.zhuanzhuan）：8 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·青少年模式-全局] · not_matched×4 · MatchTimeout×4 · 样本[规则0] ——上传日志可帮我们补规则 {"windowStartMs":1797954337651,"scans":8,"statuses":{"not_matched":4,"MatchTimeout":4},"groups":["订阅667·开屏广告-全局","订阅667·青少年模式-全局"],"sampleRule":"规则0","sampleSel…
- [12-22 23:46:00]ℹ️ ❓ 规则未命中（com.wuba.zhuanzhuan）：118 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·青少年模式-全局] · not_matched×102 · node_unavailable×16 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.zhuanzhuan.searchresult.NativeSearchResultActivityV5","windowStartMs":1797954351685,"scans":118,"statuses":{"not_matched":102,"node_unavailab…
- [12-22 23:46:08]ℹ️ ❓ 规则未命中（com.wuba.zhuanzhuan）：76 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·青少年模式-全局] · not_matched×64 · MatchTimeout×4 · node_unavailable×8 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.zhuanzhuan.searchresult.NativeSearchResultActivityV5","windowStartMs":1797954360065,"scans":76,"statuses":{"not_matched":64,"MatchTimeout":4,…
- [12-22 23:46:16]ℹ️ ❓ 规则未命中（com.wuba.zhuanzhuan）：60 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·青少年模式-全局] · node_unavailable×11 · not_matched×49 ——上传日志可帮我们补规则 {"activityId":"com.zhuanzhuan.searchresult.NativeSearchResultActivityV5","windowStartMs":1797954368172,"scans":60,"statuses":{"node_unavailable":11,"not_matched…
- [12-22 23:46:24]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.wuba.zhuanzhuan）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 23:46:42]ℹ️ ❓ 规则未命中（com.larus.nova）：135 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×120 · node_unavailable×15 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.larus.home.impl.MainActivity","windowStartMs":1797954297595,"scans":135,"statuses":{"not_matched":120,"node_unavailable":15},"groups":["订阅667…
- [12-22 23:46:52]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.larus.nova）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 23:47:11]ℹ️ ❓ 规则未命中（com.huluxia.gametools）：134 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×125 · node_unavailable×6 · query_child_unavailable×3 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.huluxia.ui.bbs.TopicDetailActivity","windowStartMs":1797954423634,"scans":134,"statuses":{"not_matched":125,"node_unavailable":6,"query_child…
- [12-22 23:47:16]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.huluxia.gametools）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 23:48:07]ℹ️ ❓ 规则未命中（com.huluxia.gametools）：40 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×25 · node_unavailable×9 · MatchTimeout×6 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.huluxia.ui.bbs.SoftwareCategoryActivity","windowStartMs":1797954431660,"scans":40,"statuses":{"not_matched":25,"node_unavailable":9,"MatchTim…
- [12-22 23:48:15]ℹ️ ❓ 规则未命中（com.huluxia.gametools）：112 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×112 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.huluxia.ui.bbs.SoftwareCategoryActivity","windowStartMs":1797954487287,"scans":112,"statuses":{"not_matched":112},"groups":["订阅667·开屏广告-全局","…
- [12-22 23:48:17]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.huluxia.gametools）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 23:49:01]ℹ️ ❓ 规则未命中（com.huluxia.gametools）：33 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×24 · query_child_unavailable×1 · MatchTimeout×8 · 样本[规则2] ——上传日志可帮我们补规则 {"activityId":"com.huluxia.ui.bbs.SoftwareCategoryActivity","windowStartMs":1797954495297,"scans":33,"statuses":{"not_matched":24,"query_child_unavailable":1,"M…
- [12-22 23:49:09]ℹ️ ❓ 规则未命中（com.huluxia.gametools）：103 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×88 · node_unavailable×15 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.huluxia.ui.bbs.SoftwareCategoryActivity","windowStartMs":1797954541383,"scans":103,"statuses":{"not_matched":88,"node_unavailable":15},"group…
- [12-22 23:49:19]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.huluxia.gametools）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 23:50:19]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.huluxia.gametools）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 23:50:44]ℹ️ ❓ 规则未命中（com.huluxia.gametools）：25 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×13 · query_child_unavailable×3 · MatchTimeout×9 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.huluxia.ui.bbs.SoftwareCategoryActivity","windowStartMs":1797954549707,"scans":25,"statuses":{"not_matched":13,"query_child_unavailable":3,"M…
- [12-22 23:50:52]ℹ️ ❓ 规则未命中（com.huluxia.gametools）：105 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×93 · node_unavailable×12 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.huluxia.ui.home.ToolHomeActivity","windowStartMs":1797954644043,"scans":105,"statuses":{"not_matched":93,"node_unavailable":12},"groups":["订阅…
- [12-22 23:51:19]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.huluxia.gametools）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 23:52:23]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.huluxia.gametools）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 23:53:23]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.huluxia.gametools）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 23:54:25]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.huluxia.gametools）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 23:55:25]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.huluxia.gametools）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 23:56:04]ℹ️ 🧭 应用暂无规则（com.quark.browser）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-22 23:56:04]ℹ️ 🧱 规则未参与评估（com.quark.browser）：已停用组[其他-设置默认浏览器提示/更新提示/全屏广告-弹窗广告 等4组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["其他-设置默认浏览器提示","更新提示","全屏广告-弹窗广告","局部广告"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-22 23:56:14]ℹ️ ❓ 规则未命中（com.hihonor.hndockbar）：52 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×52 · 样本[规则0] ——上传日志可帮我们补规则 {"windowStartMs":1797954642459,"scans":52,"statuses":{"not_matched":52},"groups":["订阅667·开屏广告-全局","订阅667·更新提示-全局","订阅667·青少年模式-全局"],"sampleRule":"规则0","sampleSe…
- [12-22 23:56:16]ℹ️ 🧭 应用暂无规则（com.hihonor.hiboard）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-22 23:56:16]ℹ️ 🧱 规则未参与评估（com.hihonor.android.launcher）：已停用组[功能类-[不]添加小部件到桌面] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-[不]添加小部件到桌面"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-22 23:56:17]ℹ️ 🧱 规则未参与评估（com.hihonor.hiboard）：已停用组[分段广告-卡片广告] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-卡片广告"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-22 23:56:18]ℹ️ 🧭 应用暂无规则（com.hihonor.android.totemweather）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-22 23:56:25]ℹ️ 🧱 规则未参与评估（com.larus.nova）：已停用组[功能类-自动创建新对话/全屏广告] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动创建新对话","全屏广告"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-22 23:56:33]ℹ️ ❓ 规则未命中（com.larus.nova）：343 轮评估未命中（节流汇总：3 窗口同款 · 自 1797954402602） · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×303 · node_unavailable×33 · query_child_unavailable×7 · 样本[规则0] ——上传 {"activityId":"com.larus.home.impl.MainActivity","windowStartMs":1797954402602,"scans":343,"statuses":{"not_matched":303,"node_unavailable":33,"query_child_unav…
- [12-22 23:56:36]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.larus.nova）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 23:57:03]ℹ️ 🧱 规则未参与评估（com.wuba.zhuanzhuan）：已停用组[更新提示/全屏广告-弹窗广告/评价提示] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["更新提示","全屏广告-弹窗广告","评价提示"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-22 23:57:05]ℹ️ 🧭 应用暂无规则（com.baidu.input_hihonor）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-22 23:57:05]ℹ️ ❓ 规则未命中（com.wuba.zhuanzhuan）：75 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·青少年模式-全局] · not_matched×59 · node_unavailable×12 · MatchTimeout×4 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.zhuanzhuan.searchresult.NativeSearchResultActivityV5","windowStartMs":1797954376477,"scans":75,"statuses":{"not_matched":59,"node_unavailable…
- [12-22 23:57:13]ℹ️ ❓ 规则未命中（com.wuba.zhuanzhuan）：103 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·青少年模式-全局] · not_matched×91 · node_unavailable×12 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.zhuanzhuan.search.v3.SearchActivity","windowStartMs":1797955025499,"scans":103,"statuses":{"not_matched":91,"node_unavailable":12},"groups":[…
- [12-22 23:57:15]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.wuba.zhuanzhuan）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 23:57:24]ℹ️ 🧱 规则未参与评估（com.ss.android.ugc.aweme）：已停用组[局部广告/更新提示-关闭更新弹窗/功能类-自动[查看原图] 等30组] · 当前页面(SearchResultActivity)不适用规则 1 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["局部广告","更新提示-关闭更新弹窗","功能类-自动[查看原图]","权限提示-通知权限","功能类-自动勾选原图","其他-休息提醒","全屏广告-小组件弹窗","全屏广告","权限提示-录音权限","权限提示-通讯录权限","…
- [12-22 23:57:51]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 23:58:51]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-22 23:59:56]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 00:00:37]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme）：7 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×7 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.bytedance.ies.ugc.aweme.photos.detail.flow.page.FlowPageActivity","windowStartMs":1797955067870,"scans":7,"statuses":{"not_matched":7},"group…
- [12-23 00:00:45]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme）：61 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×61 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.detail.ultra.ui.UltraDetailActivity","windowStartMs":1797955237429,"scans":61,"statuses":{"not_matched":61},"groups":["订…
- [12-23 00:00:56]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 00:01:25]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme）：6 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×6 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.detail.ultra.ui.UltraDetailActivity","windowStartMs":1797955245732,"scans":6,"statuses":{"not_matched":6},"groups":["订阅6…
- [12-23 00:01:59]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 00:03:08]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 00:04:08]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 00:05:10]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 00:06:10]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 00:07:11]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 00:08:22]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.ss.android.ugc.aweme）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 00:08:41]ℹ️ 🧱 规则未参与评估（com.hihonor.android.launcher）：已停用组[功能类-[不]添加小部件到桌面] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-[不]添加小部件到桌面"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-23 00:08:42]ℹ️ 🧭 应用暂无规则（com.hihonor.hiboard）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-23 00:08:45]ℹ️ 🧱 规则未参与评估（com.wuba.zhuanzhuan）：已停用组[更新提示/全屏广告-弹窗广告/评价提示] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["更新提示","全屏广告-弹窗广告","评价提示"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-23 00:08:45]ℹ️ ❓ 规则未命中（com.wuba.zhuanzhuan）：4 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·青少年模式-全局] · MatchTimeout×4 ——上传日志可帮我们补规则 {"activityId":"com.zhuanzhuan.searchresult.NativeSearchResultActivityV5","windowStartMs":1797955033830,"scans":4,"statuses":{"MatchTimeout":4},"groups":["订阅667·…
- [12-23 00:08:53]ℹ️ ❓ 规则未命中（com.wuba.zhuanzhuan）：96 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·青少年模式-全局] · not_matched×86 · node_unavailable×10 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.zhuanzhuan.searchresult.NativeSearchResultActivityV5","windowStartMs":1797955725215,"scans":96,"statuses":{"not_matched":86,"node_unavailable…
- [12-23 00:08:55]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.wuba.zhuanzhuan）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 00:09:52]ℹ️ ❓ 规则未命中（com.larus.nova）：30 轮评估未命中（节流汇总：1 窗口同款 · 自 1797954993224） · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×20 · node_unavailable×5 · MatchTimeout×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.larus.home.impl.MainActivity","windowStartMs":1797954993224,"scans":30,"statuses":{"not_matched":20,"node_unavailable":5,"MatchTimeout":5},"g…
- [12-23 00:09:52]ℹ️ ❓ 规则未命中（com.wuba.zhuanzhuan）：30 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·青少年模式-全局] · not_matched×21 · node_unavailable×2 · MatchTimeout×7 · 样本[规则2] ——上传日志可帮我们补规则 {"activityId":"com.zhuanzhuan.module.webview.page.WebContainerActivity","windowStartMs":1797955733225,"scans":30,"statuses":{"not_matched":21,"node_unavailable"…
- [12-23 00:09:52]ℹ️ ❓ 规则未命中（com.huluxia.gametools）：28 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×23 · MatchTimeout×5 · 样本[规则2] ——上传日志可帮我们补规则 {"activityId":"com.huluxia.ui.bbs.SoftwareCategoryActivity","windowStartMs":1797954822410,"scans":28,"statuses":{"not_matched":23,"MatchTimeout":5},"groups":["订…
- [12-23 00:09:52]ℹ️ ❓ 规则未命中（com.hihonor.hndockbar）：19 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×18 · query_child_unavailable×1 · 样本[规则0] ——上传日志可帮我们补规则 {"windowStartMs":1797954974896,"scans":19,"statuses":{"not_matched":18,"query_child_unavailable":1},"groups":["订阅667·开屏广告-全局","订阅667·更新提示-全局","订阅667·青少年模式-全局"],…
- [12-23 00:09:52]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme）：682 轮评估未命中（节流汇总：26 窗口同款 · 自 1797955285391） · 组[订阅667·开屏广告] · not_matched×680 · node_unavailable×2 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.detail.ultra.ui.UltraDetailActivity","windowStartMs":1797955285391,"scans":682,"statuses":{"not_matched":680,"node_unava…

## 4. 异常与失败
- [12-22 23:39:07] 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := false，与首页「暂停防护」按钮语义一致）
- [12-22 23:42:59] 🔧 设置归一：匹配开关与总闸错位态已自动拉齐（enableMatch := true，与首页「暂停防护」按钮语义一致）
- 上次崩溃堆栈: 无

## 5. 统计摘要
- 详细窗口(120 条内): 执行动作 0 · 动作失败 0 · 匹配未命中汇总 31 · 记录共 96 条
- 失败原因链: 规则未参与评估 15 · 点击后广告疑似仍在 0 · 引擎闸门拦截 28
- 检出通道窗口: 地板补偿派发 920 次
- 应用触发榜: 暂无触发

## 6. 日志说明
- 采集范围: 详细引擎日志表(上限 1200 条,本次取最近 120 条) + 触发记录表(上限 500 条,本次取 30 条) + 崩溃存档(≤20 份,非删除式读取)
- 统计口径: 「进程本次启动」计数为本次进程生命周期累计;「窗口」指本次上传所取日志条数范围;能耗口径与 7.15.14 一致(系数估算,非实测)
- 失败诊断链: 规则未参与评估(停用/不兼容/版本门槛/页面不适用) · 规则未命中(含首个未命中样本) · 动作失败(细分节点不可见/拒绝点击/手势缺失) · 点击后广告疑似仍在(代理信号) · 引擎闸门拦截
- 跳过结果状态机(v8.1.1): 动作成功后 8s 观察窗内——同规则不再命中或页面切换 → splash_dismissed；无后续证据 → result_unknown；同规则再次命中 → action_no_effect 链。同一 eventId 贯穿动作行与结果行
- 性能口径: p50/p95 为最近 64 个样本的分布，事件→动作为「事件到达→动作完成」粗口径（含排队），扫描→命中为单轮扫描内首个命中耗时
- 口径说明(v8.1.8): 「执行动作/触发/累计触发」= 动作执行成功，不等于广告确认消失；只有「已确认广告消失」才是确认口径（动作行与结果行经 eventId 关联）
- 脱敏说明: 手机号/身份证/邮箱/IPv4 在提交前后双层脱敏;屏幕内容不会上传;订阅与规则数据仅含包名/类名/选择器文本
