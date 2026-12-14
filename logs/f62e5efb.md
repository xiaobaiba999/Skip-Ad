<!-- skip-ad-record:{"schema":2,"type":"engine-log","device":"f62e5efb","model":"Xiaomi 23127PN0CC","android":"17","sdk":37,"ver":"2.1.36","code":96800,"ch":"72小时自动","at":"2026-12-14T05:11:06Z"} -->

## 0. 批次历史（本设备上传事务日志，最近 1 次）
| 时间 | 版本 | 动作 | 确认消失 | 未命中 | 失败 |
|---|---|---|---|---|---|
| 2026-12-14 13:11 | v2.1.36 | 1 | 1 | 12 | 0 |

## 1. 基本环境
- 应用: 开屏卫士 v2.1.36 (96800) · 通道 gkd
- 设备: Xiaomi 23127PN0CC (houji), Android 17 (SDK 37)
- 上传设备号: f62e5efb（安装内稳定随机标识，用于日志归并关联，非硬件标识）
- 引擎状态: 无障碍服务运行中
- 上传时前台应用: 
- 进程本次启动: 无障碍事件 1760 · 规则扫描 225 · 拦截总数(累计) 1
- 上传通道: 72小时自动
- 能耗估算: 549 µWh（事件 1760×0.22 + 扫描 225×0.72，系数估算非实测）

## 2. 最新触发记录（最多 30 条）
- [12-13 23:40:18] ⚡ 执行动作（邮储银行 · 开屏广告-全局 · 规则）：clickNode · 成功 {"kind":"action_performed","message":"⚡ 执行动作（邮储银行 · 开屏广告-全局 · 规则）：clickNode · 成功","actionType":"clickNode","result":true,"durationMs":22,"subsId":667,"subsVersi… · ✅已确认广告消失

## 3. 详细执行记录（引擎日志最近 120 条，时间正序；表内保留最近 1200 条）
- [12-13 23:31:00]ℹ️ 🧩 内嵌订阅已启用：id667的GKD订阅🚀（id=667 · 1014 款应用）
- [12-13 23:31:00]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-13 23:31:00]ℹ️ ⏸ 防护已暂停（暂停期间不匹配不点击）
- [12-13 23:31:00]ℹ️ 📦 厂商预装应用补充规则已合入本地订阅（批次 v6）：新增 9 款：com.hihonor.cloudmusic、com.hihonor.youku.video、com.hihonor.health、cn.longniu.pages、com.chuange.youjia、com.yxl.medicinemanager、com.zhaopin.social、com.douban.frodo、com
- [12-13 23:31:00]ℹ️ 🛡️ 豆瓣开屏误触治理（#2237）：上游订阅坐标点击组已默认停用，官方安全规则（文本/控件面，无坐标）已合入本地订阅——需要坐标兜底可在订阅页按应用重开
- [12-13 23:31:00]ℹ️ 🛡️ 微信朋友圈误触治理（#2302）：上游订阅朋友圈规则组已默认停用（头像启发式坐标 + 任意页返回键 = 误触源），官方精准版已合入本地订阅（默认关：文字/结构点击 + 隐藏广告标记坐标限 3 次 + 返回键只救广告落地页）——需要朋友圈广告跳过的请在订阅页开启官方组
- [12-13 23:31:00]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-13 23:31:05]ℹ️ 🔔 发现新版本 v2.1.35（顶部横幅已提示，下载见「版本」页）
- [12-13 23:32:14]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-13 23:32:14]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-13 23:32:28]ℹ️ ⚙️ 后台隐藏 → 开
- [12-13 23:34:04]ℹ️ 🧩 规则源就绪：1 个内嵌订阅已启用，规则引擎进入监听
- [12-13 23:34:04]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-13 23:34:24]ℹ️ 🔌 无障碍服务已连接（SelectToSpeakService）· 引擎开始监听 
- [12-13 23:34:24]ℹ️ ✅ 全局规则组审计：3 组启用、全局规则 4 条——开屏广告-全局链路健康（普通应用由全局组兜底命中）
- [12-13 23:34:25]ℹ️ 🧱 规则未参与评估（com.android.settings）：已停用组[功能类-选默认USB连接方式] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-选默认USB连接方式"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-13 23:34:25]ℹ️ ⏸️ 扫描未执行（matching_disabled）——引擎闸门拦截，广告不会被处理
- [12-13 23:34:54]ℹ️ 🧭 应用暂无规则（com.miui.securitycenter）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-13 23:34:54]ℹ️ 🧱 规则未参与评估（com.miui.securitycenter）：已停用组[功能类-USB安装应用,自动点击[继续安装]/功能类-禁止获取定位/功能类-使用返回退出时直接点击[退出] 等10组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-USB安装应用,自动点击[继续安装]","功能类-禁止获取定位","功能类-使用返回退出时直接点击[退出]","功能类-电量已低于20%","功能类-高敏感权限自动确定","功能类-应用信息页-自启动提示","功能类-自动允…
- [12-13 23:35:01]ℹ️ 🧭 应用暂无规则（com.miui.personalassistant）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-13 23:35:18]ℹ️ 🧭 应用暂无规则（com.tencent.wetype）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-13 23:35:29]ℹ️ ⏸️ 扫描未执行（matching_disabled）——引擎闸门拦截，广告不会被处理
- [12-13 23:36:16]ℹ️ ⚙️ 无障碍也让路（局部关闭） → 开
- [12-13 23:37:41]ℹ️ ⏸️ 扫描未执行（matching_disabled）——引擎闸门拦截，广告不会被处理
- [12-13 23:38:20]ℹ️ 🧱 规则未参与评估（com.sankuai.meituan.takeoutnew）：当前页面(MainActivity)不适用规则 2 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":[],"versionFilteredRules":0,"activityFilteredRules":2}
- [12-13 23:38:24]ℹ️ 🧱 规则未参与评估（com.jingdong.app.mall）：已停用组[功能类-京东账号登录授权/功能类-支付订单后点击[完成/回首页]/功能类-支付订单后跳过开通[刷脸支付] 等6组] · 当前页面(MainFrameActivity)不适用规则 5 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-京东账号登录授权","功能类-支付订单后点击[完成/回首页]","功能类-支付订单后跳过开通[刷脸支付]","功能类-展开全部订单信息","功能类-确认收货成功-返回","功能类-自动进入[快速验证]"],"versionF…
- [12-13 23:38:27]ℹ️ 🧱 规则未参与评估（com.taobao.idlefish）：已停用组[分段广告-信息流广告/功能类-自动点击[查看原图]/功能类-关闭小额免密支付 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["分段广告-信息流广告","功能类-自动点击[查看原图]","功能类-关闭小额免密支付","功能类-Web登录自动授权","功能类-自动[勾选]原图"],"versionFilteredRules":0,"activityFilter…
- [12-13 23:38:31]ℹ️ 🧱 规则未参与评估（com.sankuai.meituan）：已停用组[功能类-付款后自动点击完成] · 当前页面(MainActivity)不适用规则 18 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-付款后自动点击完成"],"versionFilteredRules":0,"activityFilteredRules":18}
- [12-13 23:38:38]ℹ️ 🧱 规则未参与评估（com.taobao.taobao）：已停用组[功能类-各级页面添加到首页弹窗/功能类-关闭小额免密支付/功能类-将小组件添加到手机桌面 等7组] · 当前页面(Welcome)不适用规则 15 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-各级页面添加到首页弹窗","功能类-关闭小额免密支付","功能类-将小组件添加到手机桌面","功能类-登录授权","功能类-自动隐藏搜索页[猜你想搜][热榜]","功能类-付款前邀开通先用后付","功能类-删除订单直接确认"…
- [12-13 23:38:41]ℹ️ ⏸️ 扫描未执行（matching_disabled）——引擎闸门拦截，广告不会被处理
- [12-13 23:38:52]ℹ️ ▶ 防护已恢复（匹配+点击全开）
- [12-13 23:40:18]ℹ️ 🧱 规则未参与评估（com.yitong.mbank.psbc）：已停用组[其他-无视网络代理风险[继续]使用] · 当前页面(LauncherActivity)不适用规则 3 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["其他-无视网络代理风险[继续]使用"],"versionFilteredRules":0,"activityFilteredRules":3}
- [12-13 23:40:18]ℹ️ ⚡ 执行动作（邮储银行 · 开屏广告-全局 · 规则）：clickNode · 成功 {"kind":"action_performed","message":"⚡ 执行动作（邮储银行 · 开屏广告-全局 · 规则）：clickNode · 成功","actionType":"clickNode","result":true,"durationMs":22,"subsId":667,"subsVersi…
- [12-13 23:40:24]ℹ️ 🧱 规则未参与评估（com.chinamworld.main）：当前页面(MainActivity)不适用规则 1 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":[],"versionFilteredRules":0,"activityFilteredRules":1}
- [12-13 23:40:26]ℹ️ ✅ 跳过结果确认（com.yitong.mbank.psbc · 开屏广告-全局 · 规则）：目标消失+页面切换 · 8109ms 内取得证据 · E1-mb6x {"eventId":"E1-mb6x","appId":"com.yitong.mbank.psbc","activityId":"com.yitong.mbank.psbc.module.app.view.activity.LauncherActivity","groupName":"开屏广告-全局","ruleN…
- [12-13 23:40:38]ℹ️ 🧱 规则未参与评估（com.chinamworld.bocmbci）：当前页面(SplashActivity)不适用规则 2 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":[],"versionFilteredRules":0,"activityFilteredRules":2}
- [12-13 23:40:50]ℹ️ ❓ 规则未命中（me.ele.coffee）：111 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×92 · node_unavailable×19 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"me.ele.coffee.bu.main.MainActivity","windowStartMs":1797176442684,"scans":111,"statuses":{"not_matched":92,"node_unavailable":19},"groups":["订阅66…
- [12-13 23:42:23]ℹ️ ❓ 规则未命中（me.ele.coffee）：17 轮评估未命中 · 组[订阅667·更新提示-全局 / 订阅667·青少年模式-全局 / 订阅667·开屏广告-全局] · not_matched×10 · node_unavailable×2 · MatchTimeout×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"me.ele.coffee.bu.main.MainActivity","windowStartMs":1797176450704,"scans":17,"statuses":{"not_matched":10,"node_unavailable":2,"MatchTimeout":5},…
- [12-13 23:42:30]ℹ️ 🧱 规则未参与评估（com.alicloud.databox）：已停用组[功能类-自动签到/功能类-[开启相册自动备份功能]弹窗/功能类-扫描二维码登录时自动点击登录] · 当前页面(SplashIcon11Activity)不适用规则 4 条 ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动签到","功能类-[开启相册自动备份功能]弹窗","功能类-扫描二维码登录时自动点击登录"],"versionFilteredRules":0,"activityFilteredRules":4}
- [12-13 23:44:00]ℹ️ ❓ 规则未命中（com.yitong.mbank.psbc）：63 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·青少年模式-全局 / 订阅667·更新提示 / 订阅667·全屏广告-首页弹窗广告 / 订阅667·局部广告-首页-浮窗广告] · not_matched×56 · node_unavailable×7 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.yitong.mbank.psbc.module.home.view.activity.MainActivity","windowStartMs":1797176432010,"scans":63,"statuses":{"not_matched":56,"node_unavail…
- [12-13 23:44:13]ℹ️ ❓ 规则未命中（com.bly.dkplat）：142 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×115 · node_unavailable×25 · query_child_unavailable×2 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.bly.dkplat.widget.splash.Splash","windowStartMs":1797176645152,"scans":142,"statuses":{"not_matched":115,"node_unavailable":25,"query_child_u…
- [12-13 23:44:47]ℹ️ ❓ 规则未命中（me.ele.coffee）：86 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×81 · node_unavailable×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"me.ele.coffee.bu.main.MainActivity","windowStartMs":1797176543217,"scans":86,"statuses":{"not_matched":81,"node_unavailable":5},"groups":["订阅667·…
- [12-13 23:50:05]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-14 02:21:09]ℹ️ 🧱 规则未参与评估（android）：已停用组[功能类-app无响应-关闭/功能类-VIVO-继续使用VPN] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-app无响应-关闭","功能类-VIVO-继续使用VPN"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-14 02:21:20]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-14 02:47:47]ℹ️ 🧱 规则未参与评估（android）：已停用组[功能类-app无响应-关闭/功能类-VIVO-继续使用VPN] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-app无响应-关闭","功能类-VIVO-继续使用VPN"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-14 02:47:48]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-14 12:02:59]ℹ️ 🧱 规则未参与评估（android）：已停用组[功能类-app无响应-关闭/功能类-VIVO-继续使用VPN] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-app无响应-关闭","功能类-VIVO-继续使用VPN"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-14 12:03:13]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-14 12:03:13]ℹ️ 🧭 应用暂无规则（miui.systemui.plugin）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-14 12:33:08]ℹ️ 🧱 规则未参与评估（android）：已停用组[功能类-app无响应-关闭/功能类-VIVO-继续使用VPN] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-app无响应-关闭","功能类-VIVO-继续使用VPN"],"versionFilteredRules":0,"activityFilteredRules":0}
- [12-14 12:33:08]ℹ️ 🧱 规则未参与评估（com.android.systemui）：已停用组[功能类-自动允许网易云音乐共享整个屏幕/功能类-自动允许白描共享整个屏幕/功能类-自动允许QQ音乐共享整个屏幕 等5组] ——该App部分广告场景可能因此未被处理，上传日志可帮我们定位 {"incompatibleGroups":[],"disabledGroups":["功能类-自动允许网易云音乐共享整个屏幕","功能类-自动允许白描共享整个屏幕","功能类-自动允许QQ音乐共享整个屏幕","功能类-自动允许USB调试","功能类-自动允许无线调试(真我📱)"],"versionFilteredR…
- [12-14 13:07:34]ℹ️ 🧭 应用暂无规则（miui.systemui.plugin）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-14 13:11:06]ℹ️ ❓ 规则未命中（com.chinamworld.main）：114 轮评估未命中 · 组[订阅667·开屏广告 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局 / 订阅667·通知提示-VPN风险弹窗] · not_matched×114 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ccb.start.MainActivity","windowStartMs":1797176424083,"scans":114,"statuses":{"not_matched":114},"groups":["订阅667·开屏广告","订阅667·更新提示-全局","订阅66…
- [12-14 13:11:06]ℹ️ ❓ 规则未命中（com.yitong.mbank.psbc）：81 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·青少年模式-全局 / 订阅667·更新提示 / 订阅667·全屏广告-首页弹窗广告 / 订阅667·局部广告-首页-浮窗广告] · not_matched×65 · node_unavailable×16 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.yitong.mbank.psbc.module.home.view.activity.MainActivity","windowStartMs":1797176640372,"scans":81,"statuses":{"not_matched":65,"node_unavail…
- [12-14 13:11:06]ℹ️ ❓ 规则未命中（com.chinamworld.bocmbci）：141 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局 / 订阅667·全屏广告-弹窗广告] · not_matched×135 · node_unavailable×6 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.boc.bocsoft.mobile.bocmobile.buss.system.splash.SplashActivity","windowStartMs":1797176438520,"scans":141,"statuses":{"not_matched":135,"node…
- [12-14 13:11:06]ℹ️ ❓ 规则未命中（me.ele.coffee）：13 轮评估未命中（节流汇总：1 窗口同款 · 自 1797176687802） · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×13 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"me.ele.coffee.bu.main.MainActivity","windowStartMs":1797176687802,"scans":13,"statuses":{"not_matched":13},"groups":["订阅667·开屏广告-全局","订阅667·更新提示-…
- [12-14 13:11:06]ℹ️ ❓ 规则未命中（com.alicloud.databox）：45 轮评估未命中 · 组[订阅667·全屏广告-活动弹窗 / 订阅667·更新提示 / 订阅667·全屏广告-[容量使用超限]提示] · not_matched×42 · node_unavailable×3 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.alicloud.databox.MainActivity","windowStartMs":1797176630058,"scans":45,"statuses":{"not_matched":42,"node_unavailable":3},"groups":["订阅667·全…
- [12-14 13:11:06]ℹ️ ❓ 规则未命中（com.bly.dkplat）：25 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×18 · node_unavailable×2 · MatchTimeout×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.bly.dkplat.widget.MainV2Activity","windowStartMs":1797176653162,"scans":25,"statuses":{"not_matched":18,"node_unavailable":2,"MatchTimeout":5…
- [12-14 13:11:06]ℹ️ ❓ 规则未命中（com.android.incallui）：127 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×125 · query_child_unavailable×2 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.android.incallui.InCallActivity","windowStartMs":1797220989258,"scans":127,"statuses":{"not_matched":125,"query_child_unavailable":2},"groups…

## 4. 异常与失败
（窗口内无警告/错误级记录）
- 上次崩溃堆栈: 无

## 5. 统计摘要
- 详细窗口(120 条内): 执行动作 1 · 动作失败 0 · 匹配未命中汇总 12 · 记录共 60 条
- 失败原因链: 规则未参与评估 23 · 点击后广告疑似仍在 0 · 引擎闸门拦截 4
- 跳过结果链: 已确认广告消失 1 · 结果未确认 0（eventId 关联动作行）
- 匹配性能窗口(最近样本): 事件→动作 213/213(n=1) · 动作API耗时 22/22(n=1)（p50/p95, ms）
- 应用触发榜: 邮储银行(com.yitong.mbank.psbc) 1 次（动作执行口径，非确认跳过）

## 6. 日志说明
- 采集范围: 详细引擎日志表(上限 1200 条,本次取最近 120 条) + 触发记录表(上限 500 条,本次取 30 条) + 崩溃存档(≤20 份,非删除式读取)
- 统计口径: 「进程本次启动」计数为本次进程生命周期累计;「窗口」指本次上传所取日志条数范围;能耗口径与 7.15.14 一致(系数估算,非实测)
- 失败诊断链: 规则未参与评估(停用/不兼容/版本门槛/页面不适用) · 规则未命中(含首个未命中样本) · 动作失败(细分节点不可见/拒绝点击/手势缺失) · 点击后广告疑似仍在(代理信号) · 引擎闸门拦截
- 跳过结果状态机(v8.1.1): 动作成功后 8s 观察窗内——同规则不再命中或页面切换 → splash_dismissed；无后续证据 → result_unknown；同规则再次命中 → action_no_effect 链。同一 eventId 贯穿动作行与结果行
- 性能口径: p50/p95 为最近 64 个样本的分布，事件→动作为「事件到达→动作完成」粗口径（含排队），扫描→命中为单轮扫描内首个命中耗时
- 口径说明(v8.1.8): 「执行动作/触发/累计触发」= 动作执行成功，不等于广告确认消失；只有「已确认广告消失」才是确认口径（动作行与结果行经 eventId 关联）
- 脱敏说明: 手机号/身份证/邮箱/IPv4 在提交前后双层脱敏;屏幕内容不会上传;订阅与规则数据仅含包名/类名/选择器文本
