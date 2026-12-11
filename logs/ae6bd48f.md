<!-- skip-ad-record:{"schema":2,"type":"engine-log","device":"ae6bd48f","model":"Redmi M332BF","android":"17","sdk":37,"ver":"2.1.17","code":91200,"ch":"72小时自动","at":"2026-12-11T17:07:05Z"} -->

## 0. 批次历史（本设备上传事务日志，最近 1 次）
| 时间 | 版本 | 动作 | 确认消失 | 未命中 | 失败 |
|---|---|---|---|---|---|
| 2026-12-12 01:07 | v2.1.17 | 5 | 2 | 24 | 0 |

## 1. 基本环境
- 应用: 开屏卫士 v2.1.17 (91200) · 通道 gkd
- 设备: Redmi M332BF (warsaw), Android 17 (SDK 37)
- 上传设备号: ae6bd48f（安装内稳定随机标识，用于日志归并关联，非硬件标识）
- 引擎状态: 无障碍服务运行中
- 上传时前台应用: 
- 进程本次启动: 无障碍事件 5916 · 规则扫描 910 · 拦截总数(累计) 5
- 上传通道: 72小时自动
- 能耗估算: 1956 µWh（事件 5916×0.22 + 扫描 910×0.72，系数估算非实测）

## 2. 最新触发记录（最多 30 条）
- [12-12 01:05:39] ⚡ 执行动作（哔哩哔哩 · 开屏广告 · 规则）：clickCenter · 成功 {"kind":"action_performed","message":"⚡ 执行动作（哔哩哔哩 · 开屏广告 · 规则）：clickCenter · 成功","actionType":"clickCenter","result":true,"durationMs":125,"subsId":667,"subsVer… · 🔁点击后广告疑似仍在
- [12-12 01:01:47] ⚡ 执行动作（迅雷 · 开屏广告 · 规则）：clickNode · 成功 {"kind":"action_performed","message":"⚡ 执行动作（迅雷 · 开屏广告 · 规则）：clickNode · 成功","actionType":"clickNode","result":true,"durationMs":5,"subsId":667,"subsVersion":65… · ❔结果未确认
- [12-12 00:43:48] ⚡ 执行动作（迅雷 · 开屏广告 · 规则）：clickNode · 成功 {"kind":"action_performed","message":"⚡ 执行动作（迅雷 · 开屏广告 · 规则）：clickNode · 成功","actionType":"clickNode","result":true,"durationMs":11,"subsId":667,"subsVersion":6… · ❔结果未确认
- [12-12 00:42:45] ⚡ 执行动作（钱包 · 开屏广告 · 规则）：clickNode · 成功 {"kind":"action_performed","message":"⚡ 执行动作（钱包 · 开屏广告 · 规则）：clickNode · 成功","actionType":"clickNode","result":true,"durationMs":2,"subsId":667,"subsVersion":65… · 🔁点击后广告疑似仍在
- [12-12 00:39:36] ⚡ 执行动作（迅雷 · 开屏广告 · 规则）：clickNode · 成功 {"kind":"action_performed","message":"⚡ 执行动作（迅雷 · 开屏广告 · 规则）：clickNode · 成功","actionType":"clickNode","result":true,"durationMs":77,"subsId":667,"subsVersion":6… · ✅已确认广告消失

## 3. 详细执行记录（引擎日志最近 120 条，时间正序；表内保留最近 1200 条）
- [12-12 00:31:30]ℹ️ 🧩 内嵌订阅已启用：id667的GKD订阅🚀（id=667 · 1014 款应用）
- [12-12 00:31:30]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-12 00:31:30]ℹ️ 📦 厂商预装应用补充规则已合入本地订阅（批次 v3）：新增 7 款：com.hihonor.cloudmusic、com.hihonor.youku.video、com.hihonor.health、cn.longniu.pages、com.chuange.youjia、com.yxl.medicinemanager、com.zhaopin.social——可在订阅页查看或删除
- [12-12 00:31:32]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-12 00:31:41]ℹ️ 🔔 发现新版本 v2.1.32（顶部横幅已提示，下载见「版本」页）
- [12-12 00:35:13]ℹ️ ⚙️ 后台隐藏 → 开
- [12-12 00:35:14]ℹ️ ⚙️ 后台隐藏 → 关
- [12-12 00:37:05]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-12 00:37:05]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-12 00:37:07]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-12 00:37:07]ℹ️ 🧭 应用暂无规则（miui.systemui.plugin）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-12 00:37:07]ℹ️ 🧭 应用暂无规则（com.android.quicksearchbox）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-12 00:37:11]ℹ️ 🧭 应用暂无规则（li.songe.gkd）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-12 00:37:36]ℹ️ 🧭 应用暂无规则（com.miui.personalassistant）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-12 00:38:02]ℹ️ 🧭 应用暂无规则（com.quark.browser）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-12 00:38:02]ℹ️ 🧱 规则未参与评估（com.quark.browser）：已停用组[其他-设置默认浏览器提示/更新提示/全屏广告-弹窗广告 等4组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["其他-设置默认浏览器提示","更新提示","全屏广告-弹窗广告","局部广告"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-12 00:38:05]ℹ️ 🧭 应用暂无规则（com.sohu.inputmethod.sogou.xiaomi）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-12 00:39:13]ℹ️ 🧱 规则未参与评估（li.songe.gkd）：已停用组[功能类-删除快照二次提示] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-删除快照二次提示"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-12 00:39:35]ℹ️ 🧱 规则未参与评估（com.xunlei.downloadprovider）：已停用组[分段广告/全屏广告/更新提示 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告","全屏广告","更新提示","局部广告-卡片广告","权限提示-通知权限"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-12 00:39:36]ℹ️ ⚡ 执行动作（迅雷 · 开屏广告 · 规则）：clickNode · 成功 {"kind":"action_performed","message":"⚡ 执行动作（迅雷 · 开屏广告 · 规则）：clickNode · 成功","actionType":"clickNode","result":true,"durationMs":77,"subsId":667,"subsVersion":6…
- [12-12 00:39:36]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.xunlei.downloadprovider）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 00:40:29]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-12 00:40:31]ℹ️ 🧱 规则未参与评估（tv.danmaku.bili）：已停用组[局部广告-评论区顶部公告横幅/分段广告-动态推荐卡片广告/功能类-自动[展开]视频简介 等33组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["局部广告-评论区顶部公告横幅","分段广告-动态推荐卡片广告","功能类-自动[展开]视频简介","功能类-自动[关闭]弹幕","更新提示","局部广告-视频页广告","局部广告-直播间悬浮窗广告","权限提示-通知权限","分段广…
- [12-12 00:40:31]ℹ️ ✅ 跳过结果确认（com.xunlei.downloadprovider · 开屏广告 · 规则）：目标消失+页面切换 · 54687ms 内取得证据 · E1-9qe5k {"eventId":"E1-9qe5k","appId":"com.xunlei.downloadprovider","activityId":"com.xunlei.downloadprovider.launch.LaunchActivity","groupName":"开屏广告","ruleName":"","e…
- [12-12 00:40:39]ℹ️ ❓ 规则未命中（tv.danmaku.bili）：55 轮评估未命中 · 组[订阅667·开屏广告 / 订阅667·青少年模式-全局] · not_matched×48 · node_unavailable×7 · 样本[规则0] ——上传日志可帮我们补规则 {"windowStartMs":1797007231175,"scans":55,"statuses":{"not_matched":48,"node_unavailable":7},"groups":["订阅667·开屏广告","订阅667·青少年模式-全局"],"sampleRule":"规则0","sample…
- [12-12 00:40:50]ℹ️ ❓ 规则未命中（tv.danmaku.bili）：11 轮评估未命中 · 组[订阅667·青少年模式-全局 / 订阅667·开屏广告] · node_unavailable×6 · MatchTimeout×3 · not_matched×2 · 样本[规则0] ——上传日志可帮我们补规则 {"windowStartMs":1797007239455,"scans":11,"statuses":{"node_unavailable":6,"MatchTimeout":3,"not_matched":2},"groups":["订阅667·青少年模式-全局","订阅667·开屏广告"],"sampleRul…
- [12-12 00:40:58]ℹ️ ❓ 规则未命中（tv.danmaku.bili）：10 轮评估未命中 · 组[订阅667·开屏广告 / 订阅667·青少年模式-全局] · not_matched×5 · MatchTimeout×5 · 样本[规则0] ——上传日志可帮我们补规则 {"windowStartMs":1797007250179,"scans":10,"statuses":{"not_matched":5,"MatchTimeout":5},"groups":["订阅667·开屏广告","订阅667·青少年模式-全局"],"sampleRule":"规则0","sampleSelec…
- [12-12 00:42:38]ℹ️ 🧭 应用暂无规则（com.miui.securitycenter）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-12 00:42:38]ℹ️ 🧱 规则未参与评估（com.miui.securitycenter）：已停用组[功能类-USB安装应用,自动点击[继续安装]/功能类-禁止获取定位/功能类-使用返回退出时直接点击[退出] 等10组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-USB安装应用,自动点击[继续安装]","功能类-禁止获取定位","功能类-使用返回退出时直接点击[退出]","功能类-电量已低于20%","功能类-高敏感权限自动确定","功能类-应用信息页-自启动提示","功能类-自动允…
- [12-12 00:42:44]ℹ️ 🧱 规则未参与评估（com.mipay.wallet）：已停用组[全屏广告-弹窗广告] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告-弹窗广告"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-12 00:42:45]ℹ️ ⚡ 执行动作（钱包 · 开屏广告 · 规则）：clickNode · 成功 {"kind":"action_performed","message":"⚡ 执行动作（钱包 · 开屏广告 · 规则）：clickNode · 成功","actionType":"clickNode","result":true,"durationMs":2,"subsId":667,"subsVersion":65…
- [12-12 00:42:45]⚠️ 🔁 点击后广告疑似仍在（com.mipay.wallet · 开屏广告 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E2-9ufpr ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-12 00:42:50]ℹ️ 🧭 应用暂无规则（com.android.fileexplorer）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-12 00:43:12]ℹ️ 🧱 规则未参与评估（cn.wps.moffice_eng）：已停用组[分段广告-首页文档列表广告/全屏广告/更新提示 等11组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-首页文档列表广告","全屏广告","更新提示","功能类-关闭[开启WPS云服务]弹窗","分段广告-文档末尾广告","局部广告","功能类-自动签到","评价提示","其他-x掉添加至主屏幕","功能类-关闭[登录WPS…
- [12-12 00:43:12]ℹ️ ❔ 跳过结果未确认（com.mipay.wallet · 开屏广告 · 规则）：观察窗内无后续评估证据（页面可能已切换但无规则活动）· E2-9ufpr {"eventId":"E2-9ufpr","appId":"com.mipay.wallet","activityId":"com.xiaomi.jr.app.MiFinanceActivity","groupName":"开屏广告","ruleName":"","evidence":"none","successA…
- [12-12 00:43:27]ℹ️ ❓ 规则未命中（cn.wps.moffice_eng）：125 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·青少年模式-全局] · not_matched×119 · query_child_unavailable×6 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"cn.wps.moffice.documentmanager.PreStartActivity2","windowStartMs":1797007392601,"scans":125,"statuses":{"not_matched":119,"query_child_unavailabl…
- [12-12 00:43:35]ℹ️ ❓ 规则未命中（cn.wps.moffice_eng）：287 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·青少年模式-全局] · not_matched×287 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"cn.wps.moffice.documentmanager.PreStartActivity2","windowStartMs":1797007407469,"scans":287,"statuses":{"not_matched":287},"groups":["订阅667·开屏广告-…
- [12-12 00:43:38]ℹ️ ⏸️ 扫描未执行（rules_not_alive · cn.wps.moffice_eng）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 00:43:48]ℹ️ ⚡ 执行动作（迅雷 · 开屏广告 · 规则）：clickNode · 成功 {"kind":"action_performed","message":"⚡ 执行动作（迅雷 · 开屏广告 · 规则）：clickNode · 成功","actionType":"clickNode","result":true,"durationMs":11,"subsId":667,"subsVersion":6…
- [12-12 00:43:48]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.xunlei.downloadprovider）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 00:44:48]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.xunlei.downloadprovider）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 00:44:56]ℹ️ 🧭 应用暂无规则（com.rosan.installer.x.revived）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-12 00:44:56]ℹ️ 🧱 规则未参与评估（com.rosan.installer.x.revived）：已停用组[其他-⚠️请移步软件包安装程序/功能类-自动[确认]安装] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["其他-⚠️请移步软件包安装程序","功能类-自动[确认]安装"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-12 00:45:13]ℹ️ 🧭 应用暂无规则（hello.litiaotiao.app）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-12 00:46:04]ℹ️ 🧭 应用暂无规则（com.miui.huanji）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-12 00:46:05]ℹ️ 🧱 规则未参与评估（com.miui.huanji）：已停用组[更新提示] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["更新提示"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-12 00:47:08]ℹ️ 🧭 应用暂无规则（miui.systemui.plugin）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-12 00:49:55]ℹ️ 🧭 应用暂无规则（com.miui.personalassistant）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-12 00:49:55]ℹ️ 🧭 应用暂无规则（com.android.quicksearchbox）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-12 00:50:12]ℹ️ ❔ 跳过结果未确认（com.xunlei.downloadprovider · 开屏广告 · 规则）：观察窗内无后续评估证据（页面可能已切换但无规则活动）· E3-9vsc9 {"eventId":"E3-9vsc9","appId":"com.xunlei.downloadprovider","activityId":"com.xunlei.downloadprovider.launch.LaunchActivity","groupName":"开屏广告","ruleName":"","e…
- [12-12 00:50:18]ℹ️ 🧭 应用暂无规则（com.sohu.inputmethod.sogou.xiaomi）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-12 00:52:29]ℹ️ 🧱 规则未参与评估（com.coolapk.market）：已停用组[分段广告-信息流广告/更新提示/权限提示-通知权限 等7组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-信息流广告","更新提示","权限提示-通知权限","局部广告-[大家还下载了]应用推荐","局部广告-信息流广告","功能类-自动保存原图","功能类-消息已读自动[确定]"],"versionFilteredRules…
- [12-12 00:52:38]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-12 00:52:39]ℹ️ 🧭 应用暂无规则（com.miui.securitycenter）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-12 00:52:39]ℹ️ 🧱 规则未参与评估（com.miui.securitycenter）：已停用组[功能类-USB安装应用,自动点击[继续安装]/功能类-禁止获取定位/功能类-使用返回退出时直接点击[退出] 等10组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-USB安装应用,自动点击[继续安装]","功能类-禁止获取定位","功能类-使用返回退出时直接点击[退出]","功能类-电量已低于20%","功能类-高敏感权限自动确定","功能类-应用信息页-自启动提示","功能类-自动允…
- [12-12 00:52:40]ℹ️ 🧭 应用暂无规则（com.omarea.vtools）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-12 00:52:50]ℹ️ ❓ 规则未命中（com.coolapk.market）：40 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×40 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.coolapk.market.view.main.MainActivity","windowStartMs":1797007949748,"scans":40,"statuses":{"not_matched":40},"groups":["订阅667·开屏广告"],"sample…
- [12-12 00:52:57]ℹ️ 🧱 规则未参与评估（com.miui.gallery）：已停用组[功能类-删除时勾选[同时从云端删除]/功能类-流量同步自动点击[继续同步]/其他-图片保存成功弹窗] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-删除时勾选[同时从云端删除]","功能类-流量同步自动点击[继续同步]","其他-图片保存成功弹窗"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-12 00:53:01]ℹ️ ❓ 规则未命中（com.coolapk.market）：96 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×96 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.coolapk.market.view.main.MainActivity","windowStartMs":1797007970146,"scans":96,"statuses":{"not_matched":96},"groups":["订阅667·开屏广告"],"sample…
- [12-12 00:53:09]ℹ️ ❓ 规则未命中（com.coolapk.market）：184 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×184 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.coolapk.market.view.search.SuperSearchActivity","windowStartMs":1797007981250,"scans":184,"statuses":{"not_matched":184},"groups":["订阅667·开屏广…
- [12-12 00:53:11]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.coolapk.market）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 00:54:11]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.coolapk.market）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 00:55:28]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.coolapk.market）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 00:55:31]ℹ️ 🧭 应用暂无规则（com.quark.browser）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-12 00:55:32]ℹ️ 🧱 规则未参与评估（com.quark.browser）：已停用组[其他-设置默认浏览器提示/更新提示/全屏广告-弹窗广告 等4组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["其他-设置默认浏览器提示","更新提示","全屏广告-弹窗广告","局部广告"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-12 00:57:16]ℹ️ 🧭 应用暂无规则（miui.systemui.plugin）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-12 00:57:25]ℹ️ 🧱 规则未参与评估（com.phoenix.read）：已停用组[功能类-[上滑]继续看短剧/权限提示-通知权限] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-[上滑]继续看短剧","权限提示-通知权限"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-12 00:57:33]ℹ️ ❓ 规则未命中（com.phoenix.read）：232 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×231 · query_child_unavailable×1 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.pages.main.MainFragmentActivity","windowStartMs":1797008245810,"scans":232,"statuses":{"not_matched":231,"query_child_unavailable…
- [12-12 00:57:38]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 00:59:55]ℹ️ 🧭 应用暂无规则（com.miui.personalassistant）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-12 00:59:55]ℹ️ 🧭 应用暂无规则（com.android.quicksearchbox）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-12 01:00:53]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.coolapk.market）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 01:01:46]ℹ️ 🧱 规则未参与评估（com.xunlei.downloadprovider）：已停用组[分段广告/全屏广告/更新提示 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告","全屏广告","更新提示","局部广告-卡片广告","权限提示-通知权限"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-12 01:01:47]ℹ️ ⚡ 执行动作（迅雷 · 开屏广告 · 规则）：clickNode · 成功 {"kind":"action_performed","message":"⚡ 执行动作（迅雷 · 开屏广告 · 规则）：clickNode · 成功","actionType":"clickNode","result":true,"durationMs":5,"subsId":667,"subsVersion":65…
- [12-12 01:01:47]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.xunlei.downloadprovider）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 01:01:51]ℹ️ 🧭 应用暂无规则（com.rosan.installer.x.revived）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-12 01:01:51]ℹ️ 🧱 规则未参与评估（com.rosan.installer.x.revived）：已停用组[其他-⚠️请移步软件包安装程序/功能类-自动[确认]安装] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["其他-⚠️请移步软件包安装程序","功能类-自动[确认]安装"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-12 01:01:55]ℹ️ ❔ 跳过结果未确认（com.xunlei.downloadprovider · 开屏广告 · 规则）：观察窗内无后续评估证据（页面可能已切换但无规则活动）· E4-jbz1 {"eventId":"E4-jbz1","appId":"com.xunlei.downloadprovider","activityId":"com.xunlei.downloadprovider.ad.revive.ReviveAdActivity","groupName":"开屏广告","ruleName":"…
- [12-12 01:01:56]ℹ️ 🧭 应用暂无规则（hello.litiaotiao.app）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-12 01:01:56]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-12 01:02:25]ℹ️ 🧭 应用暂无规则（com.sohu.inputmethod.sogou.xiaomi）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-12 01:02:38]ℹ️ ❓ 规则未命中（com.xunlei.downloadprovider）：116 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×110 · query_child_unavailable×3 · node_unavailable×3 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.xunlei.downloadprovider.download.taskdetails.newui.DownloadDetailsActivity","windowStartMs":1797008550253,"scans":116,"statuses":{"not_matche…
- [12-12 01:02:47]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.xunlei.downloadprovider）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 01:03:34]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-12 01:03:35]ℹ️ ❓ 规则未命中（com.xunlei.downloadprovider）：67 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×67 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.xunlei.reactnative.RNActivity$RNActivityNormal","windowStartMs":1797008558289,"scans":67,"statuses":{"not_matched":67},"groups":["订阅667·开屏广告"…
- [12-12 01:03:43]ℹ️ ❓ 规则未命中（com.xunlei.downloadprovider）：225 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×225 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.xunlei.downloadprovider.download.center.DownloadCenterActivity","windowStartMs":1797008615452,"scans":225,"statuses":{"not_matched":225},"gro…
- [12-12 01:03:48]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.xunlei.downloadprovider）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 01:04:35]ℹ️ 🧱 规则未参与评估（tv.danmaku.bili）：已停用组[局部广告-评论区顶部公告横幅/分段广告-动态推荐卡片广告/功能类-自动[展开]视频简介 等33组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["局部广告-评论区顶部公告横幅","分段广告-动态推荐卡片广告","功能类-自动[展开]视频简介","功能类-自动[关闭]弹幕","更新提示","局部广告-视频页广告","局部广告-直播间悬浮窗广告","权限提示-通知权限","分段广…
- [12-12 01:04:43]ℹ️ ❓ 规则未命中（tv.danmaku.bili）：122 轮评估未命中（节流汇总：6 窗口同款 · 自 1797007258355） · 组[订阅667·开屏广告 / 订阅667·青少年模式-全局] · not_matched×97 · MatchTimeout×23 · node_unavailable×2 · 样本[规则0] ——上传日志可帮我们补规则 {"windowStartMs":1797007258355,"scans":122,"statuses":{"not_matched":97,"MatchTimeout":23,"node_unavailable":2},"groups":["订阅667·开屏广告","订阅667·青少年模式-全局"],"sample…
- [12-12 01:05:07]ℹ️ ❓ 规则未命中（com.xunlei.downloadprovider）：46 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×42 · MatchTimeout×4 · 样本[规则2] ——上传日志可帮我们补规则 {"activityId":"com.xunlei.downloadprovider.download.center.DownloadCenterActivity","windowStartMs":1797008623492,"scans":46,"statuses":{"not_matched":42,"MatchT…
- [12-12 01:05:16]ℹ️ ❓ 规则未命中（com.xunlei.downloadprovider）：167 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×167 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.xunlei.reactnative.RNActivity$RNActivityNormal","windowStartMs":1797008707727,"scans":167,"statuses":{"not_matched":167},"groups":["订阅667·开屏广…
- [12-12 01:05:19]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.xunlei.downloadprovider）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 01:05:31]ℹ️ ❓ 规则未命中（com.xunlei.downloadprovider）：24 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×24 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.xunlei.downloadprovider.xpan.share.activity.XPanShareLocationActivity","windowStartMs":1797008716564,"scans":24,"statuses":{"not_matched":24}…
- [12-12 01:05:39]ℹ️ ⚡ 执行动作（哔哩哔哩 · 开屏广告 · 规则）：clickCenter · 成功 {"kind":"action_performed","message":"⚡ 执行动作（哔哩哔哩 · 开屏广告 · 规则）：clickCenter · 成功","actionType":"clickCenter","result":true,"durationMs":125,"subsId":667,"subsVer…
- [12-12 01:05:39]⚠️ 🔁 点击后广告疑似仍在（tv.danmaku.bili · 开屏广告 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E5-ob54 ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-12 01:06:00]ℹ️ 🧱 规则未参与评估（com.coolapk.market）：已停用组[分段广告-信息流广告/更新提示/权限提示-通知权限 等7组] · 当前页面(FeedDetailActivityV8)不适用规则 4 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-信息流广告","更新提示","权限提示-通知权限","局部广告-[大家还下载了]应用推荐","局部广告-信息流广告","功能类-自动保存原图","功能类-消息已读自动[确定]"],"versionFilteredRules…
- [12-12 01:06:39]ℹ️ ❓ 规则未命中（com.xunlei.downloadprovider）：111 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×111 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.xunlei.downloadprovider.frame.MainTabActivity","windowStartMs":1797008731049,"scans":111,"statuses":{"not_matched":111},"groups":["订阅667·开屏广告…
- [12-12 01:06:39]ℹ️ ✅ 跳过结果确认（tv.danmaku.bili · 开屏广告 · 规则）：目标消失(同页规则不再命中) · 59059ms 内取得证据 · E5-ob54 {"eventId":"E5-ob54","appId":"tv.danmaku.bili","groupName":"开屏广告","ruleName":"","evidence":"目标消失(同页规则不再命中)","successAt":1797008739944,"settleAt":1797008799003}
- [12-12 01:06:50]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.xunlei.downloadprovider）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-12 01:07:05]ℹ️ ❓ 规则未命中（cn.wps.moffice_eng）：60 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·青少年模式-全局] · not_matched×57 · MatchTimeout×3 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"cn.wps.moffice.writer.multiactivity.Writer1","windowStartMs":1797007415633,"scans":60,"statuses":{"not_matched":57,"MatchTimeout":3},"groups":["订…
- [12-12 01:07:05]ℹ️ ❓ 规则未命中（com.android.permissioncontroller）：31 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×31 · 样本[规则0] ——上传日志可帮我们补规则 {"windowStartMs":1797007812596,"scans":31,"statuses":{"not_matched":31},"groups":["订阅667·开屏广告-全局","订阅667·更新提示-全局","订阅667·青少年模式-全局"],"sampleRule":"规则0","sampleSe…
- [12-12 01:07:05]ℹ️ ❓ 规则未命中（com.coolapk.market）：84 轮评估未命中（节流汇总：2 窗口同款 · 自 1797007989323） · 组[订阅667·开屏广告] · not_matched×84 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.coolapk.market.view.search.SuperSearchActivity","windowStartMs":1797007989323,"scans":84,"statuses":{"not_matched":84},"groups":["订阅667·开屏广告"…
- [12-12 01:07:05]ℹ️ ❓ 规则未命中（com.miui.screenshot）：88 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×88 · 样本[规则0] ——上传日志可帮我们补规则 {"windowStartMs":1797007966472,"scans":88,"statuses":{"not_matched":88},"groups":["订阅667·开屏广告-全局","订阅667·更新提示-全局","订阅667·青少年模式-全局"],"sampleRule":"规则0","sampleSe…
- [12-12 01:07:05]ℹ️ ❓ 规则未命中（com.phoenix.read）：42 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×31 · MatchTimeout×11 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.pages.main.MainFragmentActivity","windowStartMs":1797008253990,"scans":42,"statuses":{"not_matched":31,"MatchTimeout":11},"groups…
- [12-12 01:07:05]ℹ️ ❓ 规则未命中（hello.litiaotiao.app）：54 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×54 · 样本[规则0] ——上传日志可帮我们补规则 {"windowStartMs":1797008514326,"scans":54,"statuses":{"not_matched":54},"groups":["订阅667·开屏广告-全局","订阅667·更新提示-全局","订阅667·青少年模式-全局"],"sampleRule":"规则0","sampleSe…
- [12-12 01:07:05]ℹ️ ❓ 规则未命中（com.xunlei.downloadprovider）：37 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×37 · 样本[规则2] ——上传日志可帮我们补规则 {"activityId":"com.xunlei.downloadprovider.download.taskdetails.newui.DownloadDetailsActivity","windowStartMs":1797008807008,"scans":37,"statuses":{"not_matched…

## 4. 异常与失败
- [12-12 00:42:45] 🔁 点击后广告疑似仍在（com.mipay.wallet · 开屏广告 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E2-9ufpr ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- [12-12 01:05:39] 🔁 点击后广告疑似仍在（tv.danmaku.bili · 开屏广告 · 规则）：成功点击后 0s 内规则仍持续命中评估 3 轮 · E5-ob54 ——可能点击未生效或广告未关闭，上传日志可帮我们修正规则
- 上次崩溃堆栈: 无

## 5. 统计摘要
- 详细窗口(120 条内): 执行动作 5 · 动作失败 0 · 匹配未命中汇总 24 · 记录共 106 条
- 失败原因链: 规则未参与评估 24 · 点击后广告疑似仍在 2 · 引擎闸门拦截 14
- 跳过结果链: 已确认广告消失 2 · 结果未确认 3（eventId 关联动作行）
- 匹配性能窗口(最近样本): 事件→动作 4/4(n=5) · 动作API耗时 11/77(n=5)（p50/p95, ms）
- 应用触发榜: 迅雷(com.xunlei.downloadprovider) 3 次（动作执行口径，非确认跳过）
- 应用触发榜: 哔哩哔哩(tv.danmaku.bili) 1 次（动作执行口径，非确认跳过）
- 应用触发榜: 钱包(com.mipay.wallet) 1 次（动作执行口径，非确认跳过）

## 6. 日志说明
- 采集范围: 详细引擎日志表(上限 1200 条,本次取最近 120 条) + 触发记录表(上限 500 条,本次取 30 条) + 崩溃存档(≤20 份,非删除式读取)
- 统计口径: 「进程本次启动」计数为本次进程生命周期累计;「窗口」指本次上传所取日志条数范围;能耗口径与 7.15.14 一致(系数估算,非实测)
- 失败诊断链: 规则未参与评估(停用/不兼容/版本门槛/页面不适用) · 规则未命中(含首个未命中样本) · 动作失败(细分节点不可见/拒绝点击/手势缺失) · 点击后广告疑似仍在(代理信号) · 引擎闸门拦截
- 跳过结果状态机(v8.1.1): 动作成功后 8s 观察窗内——同规则不再命中或页面切换 → splash_dismissed；无后续证据 → result_unknown；同规则再次命中 → action_no_effect 链。同一 eventId 贯穿动作行与结果行
- 性能口径: p50/p95 为最近 64 个样本的分布，事件→动作为「事件到达→动作完成」粗口径（含排队），扫描→命中为单轮扫描内首个命中耗时
- 口径说明(v8.1.8): 「执行动作/触发/累计触发」= 动作执行成功，不等于广告确认消失；只有「已确认广告消失」才是确认口径（动作行与结果行经 eventId 关联）
- 脱敏说明: 手机号/身份证/邮箱/IPv4 在提交前后双层脱敏;屏幕内容不会上传;订阅与规则数据仅含包名/类名/选择器文本
