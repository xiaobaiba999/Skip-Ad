<!-- skip-ad-record:{"schema":2,"type":"engine-log","device":"a16bcac8","model":"Redmi 2312DRAABC","android":"15","sdk":35,"ver":"2.1.20","code":91500,"ch":"72小时自动","at":"2026-12-23T12:12:31Z"} -->

## 0. 批次历史（本设备上传事务日志，最近 1 次）
| 时间 | 版本 | 动作 | 确认消失 | 未命中 | 失败 |
|---|---|---|---|---|---|
| 2026-12-23 20:12 | v2.1.20 | 0 | 0 | 28 | 0 |

## 1. 基本环境
- 应用: 开屏卫士 v2.1.20 (91500) · 通道 gkd
- 设备: Redmi 2312DRAABC (gold), Android 15 (SDK 35)
- 上传设备号: a16bcac8（安装内稳定随机标识，用于日志归并关联，非硬件标识）
- 引擎状态: 无障碍服务运行中
- 上传时前台应用: 
- 进程本次启动: 无障碍事件 3141 · 规则扫描 522 · 拦截总数(累计) 0
- 上传通道: 72小时自动
- 能耗估算: 1066 µWh（事件 3141×0.22 + 扫描 522×0.72，系数估算非实测）

## 2. 最新触发记录（最多 30 条）
（暂无触发记录：引擎尚未成功执行任何规则——结合第 3 节匹配未命中汇总可定位原因）

## 3. 详细执行记录（引擎日志最近 120 条，时间正序；表内保留最近 1200 条）
- [12-23 19:42:00]ℹ️ 🧩 内嵌订阅已启用：id667的GKD订阅🚀（id=667 · 1014 款应用）
- [12-23 19:42:00]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-23 19:42:01]ℹ️ 📦 厂商预装应用补充规则已合入本地订阅（批次 v6）：新增 9 款：com.hihonor.cloudmusic、com.hihonor.youku.video、com.hihonor.health、cn.longniu.pages、com.chuange.youjia、com.yxl.medicinemanager、com.zhaopin.social、com.douban.frodo、com
- [12-23 19:42:01]ℹ️ 🛡️ 豆瓣开屏误触治理（#2237）：上游订阅坐标点击组已默认停用，官方安全规则（文本/控件面，无坐标）已合入本地订阅——需要坐标兜底可在订阅页按应用重开
- [12-23 19:42:01]ℹ️ 🛡️ 微信朋友圈误触治理（#2302）：上游订阅朋友圈规则组已默认停用（头像启发式坐标 + 任意页返回键 = 误触源），官方精准版已合入本地订阅（默认关：文字/结构点击 + 隐藏广告标记坐标限 3 次 + 返回键只救广告落地页）——需要朋友圈广告跳过的请在订阅页开启官方组
- [12-23 19:42:04]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-23 19:42:06]ℹ️ 🔔 发现新版本 v2.1.49（顶部横幅已提示，下载见「版本」页）
- [12-23 19:42:31]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-23 19:42:32]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-23 19:42:51]ℹ️ 🧭 应用暂无规则（com.miui.personalassistant）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-23 19:43:03]ℹ️ ❓ 规则未命中（com.nuyeg.pqza）：32 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×32 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.zgalaxy.sdk.advert.AdvertActivity","windowStartMs":1798026175391,"scans":32,"statuses":{"not_matched":32},"groups":["订阅667·开屏广告-全局","订阅667·更新…
- [12-23 19:43:09]ℹ️ 🧱 规则未参与评估（com.xunlei.downloadprovider）：已停用组[分段广告/全屏广告/更新提示 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告","全屏广告","更新提示","局部广告-卡片广告","权限提示-通知权限"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-23 19:43:14]ℹ️ ❓ 规则未命中（com.nuyeg.pqza）：117 轮评估未命中 · 组[订阅667·更新提示-全局 / 订阅667·青少年模式-全局 / 订阅667·开屏广告-全局] · not_matched×117 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.zgalaxy.sdk.advert.AdvertActivity","windowStartMs":1798026183420,"scans":117,"statuses":{"not_matched":117},"groups":["订阅667·更新提示-全局","订阅667·…
- [12-23 19:43:24]ℹ️ ❓ 规则未命中（com.nuyeg.pqza）：81 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×81 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.zgalaxy.sdk.advert.AdvertActivity","windowStartMs":1798026194429,"scans":81,"statuses":{"not_matched":81},"groups":["订阅667·开屏广告-全局","订阅667·更新…
- [12-23 19:43:24]ℹ️ 🧭 应用暂无规则（com.miui.securitycenter）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-23 19:43:42]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-23 19:43:44]ℹ️ ❓ 规则未命中（org.supass.ai_su_pass）：107 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×92 · node_unavailable×15 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"org.supass.ai_su_pass.MainActivity","windowStartMs":1798026216510,"scans":107,"statuses":{"not_matched":92,"node_unavailable":15},"groups":["订阅66…
- [12-23 19:43:47]ℹ️ ❓ 规则未命中（com.lbe.security.miui）：100 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×100 · 样本[规则0] ——上传日志可帮我们补规则 {"windowStartMs":1798026176316,"scans":100,"statuses":{"not_matched":100},"groups":["订阅667·开屏广告-全局","订阅667·更新提示-全局","订阅667·青少年模式-全局"],"sampleRule":"规则0","sample…
- [12-23 19:43:52]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-23 19:43:59]ℹ️ 🧭 应用暂无规则（com.sohu.inputmethod.sogou.xiaomi）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-23 19:44:17]ℹ️ ❓ 规则未命中（org.supass.ai_su_pass）：58 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×49 · node_unavailable×5 · query_child_unavailable×4 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"org.supass.ai_su_pass.MainActivity","windowStartMs":1798026224940,"scans":58,"statuses":{"not_matched":49,"node_unavailable":5,"query_child_unava…
- [12-23 19:44:48]ℹ️ 🧭 应用暂无规则（miui.systemui.plugin）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-23 19:44:50]ℹ️ ❓ 规则未命中（org.supass.ai_su_pass）：75 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×74 · node_unavailable×1 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"org.supass.ai_su_pass.MainActivity","windowStartMs":1798026257021,"scans":75,"statuses":{"not_matched":74,"node_unavailable":1},"groups":["订阅667·…
- [12-23 19:46:29]ℹ️ ⏸️ 扫描未执行（rules_not_alive · org.supass.ai_su_pass）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 19:47:15]ℹ️ ❓ 规则未命中（org.supass.ai_su_pass）：35 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · node_unavailable×10 · not_matched×20 · MatchTimeout×5 ——上传日志可帮我们补规则 {"activityId":"org.supass.ai_su_pass.MainActivity","windowStartMs":1798026385972,"scans":35,"statuses":{"node_unavailable":10,"not_matched":20,"MatchTimeout":5}…
- [12-23 19:47:23]ℹ️ ❓ 规则未命中（org.supass.ai_su_pass）：140 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×115 · node_unavailable×25 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"org.supass.ai_su_pass.MainActivity","windowStartMs":1798026435015,"scans":140,"statuses":{"not_matched":115,"node_unavailable":25},"groups":["订阅6…
- [12-23 19:47:30]ℹ️ ⏸️ 扫描未执行（rules_not_alive · org.supass.ai_su_pass）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 19:47:44]ℹ️ 🧭 应用暂无规则（com.miui.voiceassist）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-23 19:47:48]ℹ️ ❓ 规则未命中（org.supass.ai_su_pass）：33 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · node_unavailable×10 · not_matched×18 · MatchTimeout×5 ——上传日志可帮我们补规则 {"activityId":"org.supass.ai_su_pass.MainActivity","windowStartMs":1798026443373,"scans":33,"statuses":{"node_unavailable":10,"not_matched":18,"MatchTimeout":5}…
- [12-23 19:48:00]ℹ️ ❓ 规则未命中（org.supass.ai_su_pass）：77 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×72 · node_unavailable×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"org.supass.ai_su_pass.MainActivity","windowStartMs":1798026468902,"scans":77,"statuses":{"not_matched":72,"node_unavailable":5},"groups":["订阅667·…
- [12-23 19:48:48]ℹ️ ❓ 规则未命中（org.supass.ai_su_pass）：19 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×19 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"org.supass.ai_su_pass.MainActivity","windowStartMs":1798026480465,"scans":19,"statuses":{"not_matched":19},"groups":["订阅667·开屏广告-全局","订阅667·更新提示-…
- [12-23 19:48:53]ℹ️ 🧭 应用暂无规则（com.android.browser）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-23 19:48:57]ℹ️ 🧱 规则未参与评估（com.android.browser）：已停用组[局部广告-关闭[个性推荐开启提示]/分段广告-主页信息流广告/局部广告-搜索结果页底部必应推荐卡片 等4组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["局部广告-关闭[个性推荐开启提示]","分段广告-主页信息流广告","局部广告-搜索结果页底部必应推荐卡片","分段广告-小说阅读页面广告"],"versionFilteredRules":0,"activityFilteredRu…
- [12-23 19:49:01]ℹ️ ❓ 规则未命中（org.supass.ai_su_pass）：130 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×108 · node_unavailable×22 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"org.supass.ai_su_pass.MainActivity","windowStartMs":1798026528955,"scans":130,"statuses":{"not_matched":108,"node_unavailable":22},"groups":["订阅6…
- [12-23 19:49:55]ℹ️ 🧱 规则未参与评估（com.smile.gifmaker）：已停用组[全屏广告-红包弹窗/局部广告-首页左侧红包悬浮控件/功能类-推荐关注 等6组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告-红包弹窗","局部广告-首页左侧红包悬浮控件","功能类-推荐关注","评价提示","全屏广告-直播间广告","分段广告-信息流广告"],"versionFilteredRules":0,"activityFiltered…
- [12-23 19:50:05]ℹ️ ❓ 规则未命中（com.smile.gifmaker）：13 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×3 · node_unavailable×10 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1798026595972,"scans":13,"statuses":{"not_matched":3,"node_unavailable":10},"groups":["订阅667·开屏广…
- [12-23 19:50:07]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 19:51:07]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 19:52:11]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 19:53:11]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 19:54:11]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 19:54:38]ℹ️ 🧭 应用暂无规则（com.miui.securitycenter）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-23 19:54:38]ℹ️ 🧭 应用暂无规则（com.sohu.inputmethod.sogou.xiaomi）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-23 19:55:11]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 19:56:12]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 19:57:12]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 19:58:13]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 19:58:34]ℹ️ 🧭 应用暂无规则（com.miui.voiceassist）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-23 19:58:37]ℹ️ ❓ 规则未命中（com.smile.gifmaker）：5 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · MatchTimeout×5 ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1798026605984,"scans":5,"statuses":{"MatchTimeout":5},"groups":["订阅667·开屏广告-全局","订阅667·更新提示-全局",…
- [12-23 19:58:45]ℹ️ ❓ 规则未命中（com.smile.gifmaker）：36 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · query_child_unavailable×4 · not_matched×23 · node_unavailable×9 · 样本[规则2] ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1798027117004,"scans":36,"statuses":{"query_child_unavailable":4,"not_matched":23,"node_unavaila…
- [12-23 19:59:20]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 20:00:08]ℹ️ 🧭 应用暂无规则（miui.systemui.plugin）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-23 20:00:09]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-23 20:00:09]ℹ️ 🧱 规则未参与评估（com.smile.gifmaker）：已停用组[全屏广告-红包弹窗/局部广告-首页左侧红包悬浮控件/功能类-推荐关注 等6组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告-红包弹窗","局部广告-首页左侧红包悬浮控件","功能类-推荐关注","评价提示","全屏广告-直播间广告","分段广告-信息流广告"],"versionFilteredRules":0,"activityFiltered…
- [12-23 20:00:10]ℹ️ ❓ 规则未命中（com.smile.gifmaker）：40 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×25 · node_unavailable×10 · MatchTimeout×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1798027125280,"scans":40,"statuses":{"not_matched":25,"node_unavailable":10,"MatchTimeout":5},"g…
- [12-23 20:00:19]ℹ️ ❓ 规则未命中（com.smile.gifmaker）：86 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · query_child_unavailable×1 · not_matched×75 · node_unavailable×10 · 样本[规则1] ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1798027210808,"scans":86,"statuses":{"query_child_unavailable":1,"not_matched":75,"node_unavaila…
- [12-23 20:00:27]ℹ️ ❓ 规则未命中（com.smile.gifmaker）：84 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×78 · query_child_unavailable×1 · node_unavailable×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1798027219047,"scans":84,"statuses":{"not_matched":78,"query_child_unavailable":1,"node_unavaila…
- [12-23 20:00:35]ℹ️ ❓ 规则未命中（com.smile.gifmaker）：55 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×53 · query_child_unavailable×2 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1798027227122,"scans":55,"statuses":{"not_matched":53,"query_child_unavailable":2},"groups":["订阅…
- [12-23 20:00:40]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 20:00:56]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-23 20:00:59]ℹ️ ❓ 规则未命中（com.smile.gifmaker）：53 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×46 · query_child_unavailable×2 · MatchTimeout×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1798027235127,"scans":53,"statuses":{"not_matched":46,"query_child_unavailable":2,"MatchTimeout"…
- [12-23 20:01:07]ℹ️ ❓ 规则未命中（com.smile.gifmaker）：84 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · query_child_unavailable×2 · not_matched×64 · node_unavailable×18 · 样本[规则2] ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1798027259252,"scans":84,"statuses":{"query_child_unavailable":2,"not_matched":64,"node_unavaila…
- [12-23 20:01:44]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 20:02:45]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 20:03:45]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 20:04:45]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 20:05:46]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 20:06:46]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 20:07:05]ℹ️ 🧭 应用暂无规则（com.miui.securitycenter）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-23 20:07:09]ℹ️ ❓ 规则未命中（com.smile.gifmaker）：2 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局] · not_matched×2 · 样本[规则2] ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.profile.activity.UserProfileActivity","windowStartMs":1798027267374,"scans":2,"statuses":{"not_matched":2},"groups":["订阅667·开屏…
- [12-23 20:07:46]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 20:08:46]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 20:09:47]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 20:10:47]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 20:11:51]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-23 20:12:31]ℹ️ ❓ 规则未命中（com.nuyeg.pqza）：334 轮评估未命中（节流汇总：4 窗口同款 · 自 1798026204211） · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×264 · node_unavailable×70 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.zgalaxy.sdk.advert.AdvertActivity","windowStartMs":1798026204211,"scans":334,"statuses":{"not_matched":264,"node_unavailable":70},"groups":["…
- [12-23 20:12:31]ℹ️ ❓ 规则未命中（com.lbe.security.miui）：20 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×20 · 样本[规则0] ——上传日志可帮我们补规则 {"windowStartMs":1798026227528,"scans":20,"statuses":{"not_matched":20},"groups":["订阅667·开屏广告-全局","订阅667·更新提示-全局","订阅667·青少年模式-全局"],"sampleRule":"规则0","sampleSe…
- [12-23 20:12:31]ℹ️ ❓ 规则未命中（com.xunlei.downloadprovider）：57 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×53 · node_unavailable×3 · query_child_unavailable×1 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.xunlei.downloadprovider.frame.MainTabActivity","windowStartMs":1798026189924,"scans":57,"statuses":{"not_matched":53,"node_unavailable":3,"qu…
- [12-23 20:12:31]ℹ️ ❓ 规则未命中（org.supass.ai_su_pass）：8 轮评估未命中（节流汇总：1 窗口同款 · 自 1798026541319） · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×8 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"org.supass.ai_su_pass.MainActivity","windowStartMs":1798026541319,"scans":8,"statuses":{"not_matched":8},"groups":["订阅667·开屏广告-全局","订阅667·更新提示-全局…
- [12-23 20:12:31]ℹ️ ❓ 规则未命中（com.smile.gifmaker）：95 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×62 · node_unavailable×28 · MatchTimeout×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1798027629292,"scans":95,"statuses":{"not_matched":62,"node_unavailable":28,"MatchTimeout":5},"g…

## 4. 异常与失败
（窗口内无警告/错误级记录）
- 上次崩溃堆栈: 无

## 5. 统计摘要
- 详细窗口(120 条内): 执行动作 0 · 动作失败 0 · 匹配未命中汇总 28 · 记录共 80 条
- 失败原因链: 规则未参与评估 9 · 点击后广告疑似仍在 0 · 引擎闸门拦截 24
- 应用触发榜: 暂无触发

## 6. 日志说明
- 采集范围: 详细引擎日志表(上限 1200 条,本次取最近 120 条) + 触发记录表(上限 500 条,本次取 30 条) + 崩溃存档(≤20 份,非删除式读取)
- 统计口径: 「进程本次启动」计数为本次进程生命周期累计;「窗口」指本次上传所取日志条数范围;能耗口径与 7.15.14 一致(系数估算,非实测)
- 失败诊断链: 规则未参与评估(停用/不兼容/版本门槛/页面不适用) · 规则未命中(含首个未命中样本) · 动作失败(细分节点不可见/拒绝点击/手势缺失) · 点击后广告疑似仍在(代理信号) · 引擎闸门拦截
- 跳过结果状态机(v8.1.1): 动作成功后 8s 观察窗内——同规则不再命中或页面切换 → splash_dismissed；无后续证据 → result_unknown；同规则再次命中 → action_no_effect 链。同一 eventId 贯穿动作行与结果行
- 性能口径: p50/p95 为最近 64 个样本的分布，事件→动作为「事件到达→动作完成」粗口径（含排队），扫描→命中为单轮扫描内首个命中耗时
- 口径说明(v8.1.8): 「执行动作/触发/累计触发」= 动作执行成功，不等于广告确认消失；只有「已确认广告消失」才是确认口径（动作行与结果行经 eventId 关联）
- 脱敏说明: 手机号/身份证/邮箱/IPv4 在提交前后双层脱敏;屏幕内容不会上传;订阅与规则数据仅含包名/类名/选择器文本
