<!-- skip-ad-record:{"schema":2,"type":"engine-log","device":"e3cf5cbc","model":"OPPO PJU110","android":"14","sdk":34,"ver":"2.1.20","code":91500,"ch":"72小时自动","at":"2026-12-08T12:49:39Z"} -->

## 0. 批次历史（本设备上传事务日志，最近 1 次）
| 时间 | 版本 | 动作 | 确认消失 | 未命中 | 失败 |
|---|---|---|---|---|---|
| 2026-12-08 20:49 | v2.1.20 | 0 | 0 | 14 | 0 |

## 1. 基本环境
- 应用: 开屏卫士 v2.1.20 (91500) · 通道 gkd
- 设备: OPPO PJU110 (OP5A0D), Android 14 (SDK 34)
- 上传设备号: e3cf5cbc（安装内稳定随机标识，用于日志归并关联，非硬件标识）
- 引擎状态: 无障碍服务运行中
- 上传时前台应用: 
- 进程本次启动: 无障碍事件 3784 · 规则扫描 200 · 拦截总数(累计) 0
- 上传通道: 72小时自动
- 能耗估算: 976 µWh（事件 3784×0.22 + 扫描 200×0.72，系数估算非实测）

## 2. 最新触发记录（最多 30 条）
（暂无触发记录：引擎尚未成功执行任何规则——结合第 3 节匹配未命中汇总可定位原因）

## 3. 详细执行记录（引擎日志最近 120 条，时间正序；表内保留最近 1200 条）
- [12-08 20:19:40]ℹ️ 🧩 内嵌订阅已启用：id667的GKD订阅🚀（id=667 · 1014 款应用）
- [12-08 20:19:40]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-08 20:19:41]ℹ️ 📦 厂商预装应用补充规则已合入本地订阅（批次 v6）：新增 9 款：com.hihonor.cloudmusic、com.hihonor.youku.video、com.hihonor.health、cn.longniu.pages、com.chuange.youjia、com.yxl.medicinemanager、com.zhaopin.social、com.douban.frodo、com
- [12-08 20:19:41]ℹ️ 🛡️ 豆瓣开屏误触治理（#2237）：上游订阅坐标点击组已默认停用，官方安全规则（文本/控件面，无坐标）已合入本地订阅——需要坐标兜底可在订阅页按应用重开
- [12-08 20:19:41]ℹ️ 🛡️ 微信朋友圈误触治理（#2302）：上游订阅朋友圈规则组已默认停用（头像启发式坐标 + 任意页返回键 = 误触源），官方精准版已合入本地订阅（默认关：文字/结构点击 + 隐藏广告标记坐标限 3 次 + 返回键只救广告落地页）——需要朋友圈广告跳过的请在订阅页开启官方组
- [12-08 20:19:48]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-08 20:19:59]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-08 20:19:59]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-08 20:20:16]ℹ️ 🧭 应用暂无规则（com.oplus.notificationmanager）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-08 20:20:34]ℹ️ 🧭 应用暂无规则（com.oplus.securitypermission）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-08 20:20:54]ℹ️ 🧭 应用暂无规则（com.oplus.battery）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-08 20:21:09]ℹ️ ⚙️ 后台隐藏 → 开
- [12-08 20:21:51]ℹ️ 🧱 规则未参与评估（com.taobao.taobao）：已停用组[全屏广告-弹窗广告/局部广告-横幅广告/局部广告-悬浮广告 等17组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告-弹窗广告","局部广告-横幅广告","局部广告-悬浮广告","权限提示-通知权限","功能类-各级页面添加到首页弹窗","更新提示","功能类-关闭小额免密支付","功能类-将小组件添加到手机桌面","权限提示-悬浮窗权限…
- [12-08 20:21:54]⚠️ ⚠️ 订阅更新失败（id=667）：SubscriptionUpdateUrlRequestFailed
- [12-08 20:21:59]ℹ️ ❓ 规则未命中（com.taobao.taobao）：76 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×76 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.taobao.tao.welcome.Welcome","windowStartMs":1796732511135,"scans":76,"statuses":{"not_matched":76},"groups":["订阅667·开屏广告"],"sampleRule":"规则0"…
- [12-08 20:22:07]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.taobao.taobao）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-08 20:22:23]ℹ️ 🧱 规则未参与评估（com.jingdong.app.mall）：已停用组[局部广告-购物车页面砸金蛋/局部广告-悬浮广告/权限提示-通知权限 等14组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["局部广告-购物车页面砸金蛋","局部广告-悬浮广告","权限提示-通知权限","全屏广告-弹窗广告","局部广告-横幅广告","功能类-京东账号登录授权","局部广告-支付页面产品推荐","全屏广告-购物车页面支付成功弹窗广告","…
- [12-08 20:22:28]ℹ️ 🧱 规则未参与评估（com.tencent.mm）：已停用组[分段广告-朋友圈广告/分段广告-朋友圈广告/功能类-微信设备快捷登录 等46组] · 当前页面(ChattingMainUI)不适用规则 2 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-朋友圈广告","分段广告-朋友圈广告","功能类-微信设备快捷登录","功能类-自动授权登录","功能类-微信读书网页版扫码登录自动授权","功能类-自动领取红包","功能类-自动[关闭]已抢完的红包","功能类-自动[选…
- [12-08 20:24:45]ℹ️ 🧱 规则未参与评估（com.coloros.gallery3d）：已停用组[更新提示/功能类-开启相册同步弹窗] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["更新提示","功能类-开启相册同步弹窗"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-08 20:25:28]ℹ️ 🧱 规则未参与评估（com.smile.gifmaker）：已停用组[全屏广告-红包弹窗/局部广告-首页左侧红包悬浮控件/功能类-推荐关注 等6组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告-红包弹窗","局部广告-首页左侧红包悬浮控件","功能类-推荐关注","评价提示","全屏广告-直播间广告","分段广告-信息流广告"],"versionFilteredRules":0,"activityFiltered…
- [12-08 20:25:37]ℹ️ ❓ 规则未命中（com.smile.gifmaker）：15 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · node_unavailable×12 · not_matched×3 ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1796732729763,"scans":15,"statuses":{"node_unavailable":12,"not_matched":3},"groups":["订阅667·开屏广…
- [12-08 20:25:56]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-08 20:26:51]ℹ️ ❓ 规则未命中（com.smile.gifmaker）：17 轮评估未命中 · 组[订阅667·青少年模式-全局 / 订阅667·开屏广告-全局 / 订阅667·更新提示-全局] · not_matched×6 · MatchTimeout×11 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1796732737775,"scans":17,"statuses":{"not_matched":6,"MatchTimeout":11},"groups":["订阅667·青少年模式-全…
- [12-08 20:27:00]ℹ️ ❓ 规则未命中（com.smile.gifmaker）：15 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×10 · node_unavailable×3 · query_child_unavailable×2 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1796732811555,"scans":15,"statuses":{"not_matched":10,"node_unavailable":3,"query_child_unavaila…
- [12-08 20:27:00]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-08 20:32:08]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-08 20:33:09]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-08 20:35:00]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-08 20:36:13]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-08 20:37:21]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-08 20:38:25]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-08 20:38:56]ℹ️ 🧱 规则未参与评估（com.smile.gifmaker）：已停用组[全屏广告-红包弹窗/局部广告-首页左侧红包悬浮控件/功能类-推荐关注 等6组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["全屏广告-红包弹窗","局部广告-首页左侧红包悬浮控件","功能类-推荐关注","评价提示","全屏广告-直播间广告","分段广告-信息流广告"],"versionFilteredRules":0,"activityFiltered…
- [12-08 20:39:25]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-08 20:40:53]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-08 20:42:37]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-08 20:43:46]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-08 20:44:50]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-08 20:45:45]ℹ️ 🧱 规则未参与评估（com.coloros.gallery3d）：已停用组[更新提示/功能类-开启相册同步弹窗] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["更新提示","功能类-开启相册同步弹窗"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-08 20:46:18]ℹ️ 🧱 规则未参与评估（com.larus.nova）：已停用组[功能类-自动创建新对话/全屏广告] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动创建新对话","全屏广告"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-08 20:46:27]ℹ️ ❓ 规则未命中（com.larus.nova）：80 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×76 · node_unavailable×4 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.larus.home.impl.MainActivity","windowStartMs":1796733979317,"scans":80,"statuses":{"not_matched":76,"node_unavailable":4},"groups":["订阅667·开屏…
- [12-08 20:46:30]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.larus.nova）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-08 20:47:01]ℹ️ ❓ 规则未命中（com.smile.gifmaker）：7 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×2 · MatchTimeout×5 · 样本[规则1] ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1796732820130,"scans":7,"statuses":{"not_matched":2,"MatchTimeout":5},"groups":["订阅667·开屏广告-全局",…
- [12-08 20:47:11]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-08 20:47:11]ℹ️ ❓ 规则未命中（com.smile.gifmaker）：12 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×8 · node_unavailable×4 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1796734021369,"scans":12,"statuses":{"not_matched":8,"node_unavailable":4},"groups":["订阅667·开屏广告…
- [12-08 20:48:14]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.smile.gifmaker）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-08 20:48:32]ℹ️ 🧭 应用暂无规则（org.telegram.messenger）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-08 20:48:33]ℹ️ 🧱 规则未参与评估（org.telegram.messenger）：已停用组[权限提示-通知权限/局部广告-顶部横幅提示/权限提示-通讯录权限 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["权限提示-通知权限","局部广告-顶部横幅提示","权限提示-通讯录权限","功能类-更多-保存到相册","功能类-只保存单个媒体"],"versionFilteredRules":0,"activityFilteredRules"…
- [12-08 20:48:33]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-08 20:48:50]ℹ️ 🧭 应用暂无规则（com.android.permissioncontroller）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-08 20:49:00]ℹ️ ❓ 规则未命中（app.mango.im）：82 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×76 · query_child_unavailable×2 · node_unavailable×4 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"org.telegram.ui.LaunchActivity","windowStartMs":1796734132585,"scans":82,"statuses":{"not_matched":76,"query_child_unavailable":2,"node_unavailab…
- [12-08 20:49:06]ℹ️ ⏸️ 扫描未执行（rules_not_alive · app.mango.im）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-08 20:49:39]ℹ️ ❓ 规则未命中（app.mango.im）：4 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · MatchTimeout×4 ——上传日志可帮我们补规则 {"activityId":"org.telegram.ui.LaunchActivity","windowStartMs":1796734140636,"scans":4,"statuses":{"MatchTimeout":4},"groups":["订阅667·开屏广告-全局","订阅667·更新提示-全局","…
- [12-08 20:49:39]ℹ️ ❓ 规则未命中（com.taobao.taobao）：25 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×25 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.taobao.tao.welcome.Welcome","windowStartMs":1796732519172,"scans":25,"statuses":{"not_matched":25},"groups":["订阅667·开屏广告"],"sampleRule":"规则0"…
- [12-08 20:49:39]ℹ️ ❓ 规则未命中（com.jingdong.app.mall）：15 轮评估未命中 · 组[订阅667·开屏广告] · not_matched×13 · node_unavailable×2 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.jingdong.app.mall.MainFrameActivity","windowStartMs":1796732543536,"scans":15,"statuses":{"not_matched":13,"node_unavailable":2},"groups":["订…
- [12-08 20:49:39]ℹ️ ❓ 规则未命中（com.smile.gifmaker）：4 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · MatchTimeout×4 ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1796734031930,"scans":4,"statuses":{"MatchTimeout":4},"groups":["订阅667·开屏广告-全局","订阅667·更新提示-全局",…
- [12-08 20:49:39]ℹ️ ❓ 规则未命中（com.larus.nova）：12 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · node_unavailable×1 · not_matched×7 · MatchTimeout×4 · 样本[规则1] ——上传日志可帮我们补规则 {"activityId":"com.larus.home.impl.MainActivity","windowStartMs":1796733987483,"scans":12,"statuses":{"node_unavailable":1,"not_matched":7,"MatchTimeout":4},"gr…
- [12-08 20:49:39]ℹ️ ❓ 规则未命中（app.mango.im）：2 轮评估未命中 · 组[订阅667·开屏广告-全局] · not_matched×2 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"org.telegram.ui.LaunchActivity","windowStartMs":1796734179801,"scans":2,"statuses":{"not_matched":2},"groups":["订阅667·开屏广告-全局"],"sampleRule":"规则0…

## 4. 异常与失败
- [12-08 20:21:54] ⚠️ 订阅更新失败（id=667）：SubscriptionUpdateUrlRequestFailed
- 上次崩溃堆栈: 无

## 5. 统计摘要
- 详细窗口(120 条内): 执行动作 0 · 动作失败 0 · 匹配未命中汇总 14 · 记录共 57 条
- 失败原因链: 规则未参与评估 12 · 点击后广告疑似仍在 0 · 引擎闸门拦截 18
- 应用触发榜: 暂无触发

## 6. 日志说明
- 采集范围: 详细引擎日志表(上限 1200 条,本次取最近 120 条) + 触发记录表(上限 500 条,本次取 30 条) + 崩溃存档(≤20 份,非删除式读取)
- 统计口径: 「进程本次启动」计数为本次进程生命周期累计;「窗口」指本次上传所取日志条数范围;能耗口径与 7.15.14 一致(系数估算,非实测)
- 失败诊断链: 规则未参与评估(停用/不兼容/版本门槛/页面不适用) · 规则未命中(含首个未命中样本) · 动作失败(细分节点不可见/拒绝点击/手势缺失) · 点击后广告疑似仍在(代理信号) · 引擎闸门拦截
- 跳过结果状态机(v8.1.1): 动作成功后 8s 观察窗内——同规则不再命中或页面切换 → splash_dismissed；无后续证据 → result_unknown；同规则再次命中 → action_no_effect 链。同一 eventId 贯穿动作行与结果行
- 性能口径: p50/p95 为最近 64 个样本的分布，事件→动作为「事件到达→动作完成」粗口径（含排队），扫描→命中为单轮扫描内首个命中耗时
- 口径说明(v8.1.8): 「执行动作/触发/累计触发」= 动作执行成功，不等于广告确认消失；只有「已确认广告消失」才是确认口径（动作行与结果行经 eventId 关联）
- 脱敏说明: 手机号/身份证/邮箱/IPv4 在提交前后双层脱敏;屏幕内容不会上传;订阅与规则数据仅含包名/类名/选择器文本
