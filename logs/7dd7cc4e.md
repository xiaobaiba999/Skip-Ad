<!-- skip-ad-record:{"schema":2,"type":"engine-log","device":"7dd7cc4e","model":"blackshark SHARK PAR-A0","android":"12","sdk":31,"ver":"2.1.49","code":98100,"ch":"72小时自动","at":"2026-12-27T15:04:01Z"} -->

## 0. 批次历史（本设备上传事务日志，最近 3 次）
| 时间 | 版本 | 动作 | 确认消失 | 未命中 | 失败 |
|---|---|---|---|---|---|
| 2026-12-27 23:04 | v2.1.49 | 0 | 0 | 42 | 0 |
| 2026-12-24 22:37 | v2.1.49 | 3 | 2 | 30 | 0 |
| 2026-12-21 22:14 | v2.1.47 | 2 | 2 | 39 | 0 |

## 1. 基本环境
- 应用: 开屏卫士 v2.1.49 (98100) · 通道 gkd
- 设备: blackshark SHARK PAR-A0 (patriot), Android 12 (SDK 31)
- 上传设备号: 7dd7cc4e（安装内稳定随机标识，用于日志归并关联，非硬件标识）
- 引擎状态: 无障碍服务运行中
- 上传时前台应用: 
- 进程本次启动: 无障碍事件 94743 · 规则扫描 43619 · 拦截总数(累计) 8
- 上传通道: 72小时自动
- 能耗估算: 52248 µWh（事件 94743×0.22 + 扫描 43619×0.72，系数估算非实测）

## 2. 最新触发记录（最多 30 条）
- [12-27 01:13:47] 百度网盘(com.baidu.netdisk) · 订阅#667 · 组[开屏广告-全局] · 规则0 · 结果未记录(旧版数据)
- [12-24 20:41:58] 百度网盘(com.baidu.netdisk) · 订阅#667 · 组[开屏广告-全局] · 规则0 · 结果未记录(旧版数据)
- [12-24 20:30:50] 花瓣测速(com.huawei.genexcloud.speedtest) · 订阅#667 · 组[更新提示-全局] · 规则0 · 结果未记录(旧版数据)
- [12-24 20:20:21] 花瓣测速(com.huawei.genexcloud.speedtest) · 订阅#667 · 组[更新提示-全局] · 规则0 · 结果未记录(旧版数据)
- [12-24 17:34:27] 拼多多(com.xunmeng.pinduoduo) · 本地订阅 · 组[开屏广告] · 规则2 · 结果未记录(旧版数据)
- [12-22 14:15:29] 网易爆米花(com.netease.filmlytv) · 订阅#667 · 组[更新提示-全局] · 规则0 · 结果未记录(旧版数据)
- [12-21 21:53:34] 百度网盘(com.baidu.netdisk) · 订阅#667 · 组[开屏广告-全局] · 规则0 · 结果未记录(旧版数据)
- [12-21 21:51:56] 百度网盘(com.baidu.netdisk) · 订阅#667 · 组[开屏广告-全局] · 规则0 · 结果未记录(旧版数据)

## 3. 详细执行记录（引擎日志最近 120 条，时间正序；表内保留最近 1200 条）
- [12-27 21:48:15]ℹ️ ❓ 规则未命中（com.phoenix.read）：30 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×17 · node_unavailable×4 · MatchTimeout×9 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.component.shortvideo.impl.ShortSeriesActivity","windowStartMs":1798379246588,"scans":30,"statuses":{"not_matched":17,"node_unavai…
- [12-27 21:49:12]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 21:50:13]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 21:51:14]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 21:52:14]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 21:53:15]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 21:53:56]ℹ️ ❓ 规则未命中（com.phoenix.read）：33 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×21 · MatchTimeout×12 · 样本[规则2] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.component.shortvideo.impl.ShortSeriesActivity","windowStartMs":1798379614239,"scans":33,"statuses":{"not_matched":21,"MatchTimeou…
- [12-27 21:54:04]ℹ️ ❓ 规则未命中（com.phoenix.read）：107 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×107 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.component.shortvideo.impl.ShortSeriesActivity","windowStartMs":1798379636420,"scans":107,"statuses":{"not_matched":107},"groups":…
- [12-27 21:54:15]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 21:55:16]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 21:56:17]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 21:57:17]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 21:58:00]ℹ️ ❓ 规则未命中（com.phoenix.read）：18 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×13 · MatchTimeout×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.component.shortvideo.impl.ShortSeriesActivity","windowStartMs":1798379644568,"scans":18,"statuses":{"not_matched":13,"MatchTimeou…
- [12-27 21:58:08]ℹ️ ❓ 规则未命中（com.phoenix.read）：141 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×141 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.component.shortvideo.impl.ShortSeriesActivity","windowStartMs":1798379880475,"scans":141,"statuses":{"not_matched":141},"groups":…
- [12-27 21:58:18]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 21:59:18]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 22:00:19]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 22:01:20]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 22:02:20]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 22:03:21]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 22:04:21]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 22:05:22]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 22:06:23]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 22:07:23]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 22:08:24]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 22:09:24]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 22:10:04]ℹ️ ❓ 规则未命中（com.phoenix.read）：928 轮评估未命中（节流汇总：14 窗口同款 · 自 1798379888706） · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×858 · node_unavailable×15 · MatchTimeout×53 · query_child_unavail {"activityId":"com.dragon.read.component.shortvideo.impl.ShortSeriesActivity","windowStartMs":1798379888706,"scans":928,"statuses":{"not_matched":858,"node_unav…
- [12-27 22:10:25]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 22:10:30]ℹ️ 🧭 应用暂无规则（miui.systemui.plugin）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-27 22:10:30]ℹ️ 🧭 应用暂无规则（com.miui.misound）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-27 22:10:31]ℹ️ ❓ 规则未命中（com.phoenix.read）：18 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×13 · MatchTimeout×5 · 样本[规则2] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.component.shortvideo.impl.ShortSeriesActivity","windowStartMs":1798380604718,"scans":18,"statuses":{"not_matched":13,"MatchTimeou…
- [12-27 22:10:39]ℹ️ ❓ 规则未命中（com.phoenix.read）：100 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×100 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.component.shortvideo.impl.ShortSeriesActivity","windowStartMs":1798380631076,"scans":100,"statuses":{"not_matched":100},"groups":…
- [12-27 22:11:19]ℹ️ ❓ 规则未命中（com.phoenix.read）：17 轮评估未命中 · 组[订阅667·更新提示-全局 / 订阅667·青少年模式-全局 / 订阅667·开屏广告-全局] · not_matched×8 · MatchTimeout×9 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.component.shortvideo.impl.ShortSeriesActivity","windowStartMs":1798380639099,"scans":17,"statuses":{"not_matched":8,"MatchTimeout…
- [12-27 22:11:28]ℹ️ ❓ 规则未命中（com.phoenix.read）：110 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×110 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.component.shortvideo.impl.ShortSeriesActivity","windowStartMs":1798380679632,"scans":110,"statuses":{"not_matched":110},"groups":…
- [12-27 22:11:29]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 22:12:04]ℹ️ ❓ 规则未命中（com.phoenix.read）：29 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×20 · MatchTimeout×9 · 样本[规则1] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.component.shortvideo.impl.ShortSeriesActivity","windowStartMs":1798380709197,"scans":29,"statuses":{"not_matched":20,"MatchTimeou…
- [12-27 22:12:12]ℹ️ ❓ 规则未命中（com.phoenix.read）：110 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×106 · node_unavailable×4 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.component.shortvideo.impl.ShortSeriesActivity","windowStartMs":1798380724114,"scans":110,"statuses":{"not_matched":106,"node_unav…
- [12-27 22:12:30]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 22:13:30]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 22:14:00]ℹ️ ❓ 规则未命中（com.phoenix.read）：30 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×17 · node_unavailable×4 · MatchTimeout×9 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.component.shortvideo.impl.ShortSeriesActivity","windowStartMs":1798380732586,"scans":30,"statuses":{"not_matched":17,"node_unavai…
- [12-27 22:14:08]ℹ️ ❓ 规则未命中（com.phoenix.read）：88 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×88 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.component.shortvideo.impl.ShortSeriesActivity","windowStartMs":1798380840602,"scans":88,"statuses":{"not_matched":88},"groups":["…
- [12-27 22:14:31]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 22:15:00]ℹ️ ❓ 规则未命中（com.phoenix.read）：24 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×18 · MatchTimeout×6 · 样本[规则1] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.component.shortvideo.impl.ShortSeriesActivity","windowStartMs":1798380848623,"scans":24,"statuses":{"not_matched":18,"MatchTimeou…
- [12-27 22:15:08]ℹ️ ❓ 规则未命中（com.phoenix.read）：98 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×94 · node_unavailable×4 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.component.shortvideo.impl.ShortSeriesActivity","windowStartMs":1798380900544,"scans":98,"statuses":{"not_matched":94,"node_unavai…
- [12-27 22:15:32]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 22:16:32]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 22:17:31]ℹ️ ❓ 规则未命中（com.phoenix.read）：21 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×12 · MatchTimeout×9 · 样本[规则2] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.component.shortvideo.impl.ShortSeriesActivity","windowStartMs":1798380908568,"scans":21,"statuses":{"not_matched":12,"MatchTimeou…
- [12-27 22:17:39]ℹ️ ❓ 规则未命中（com.phoenix.read）：121 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×115 · node_unavailable×6 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.component.shortvideo.impl.ShortSeriesActivity","windowStartMs":1798381051255,"scans":121,"statuses":{"not_matched":115,"node_unav…
- [12-27 22:17:40]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 22:18:40]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 22:19:00]ℹ️ ❓ 规则未命中（com.phoenix.read）：25 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×15 · node_unavailable×5 · MatchTimeout×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.component.shortvideo.impl.ShortSeriesActivity","windowStartMs":1798381059785,"scans":25,"statuses":{"not_matched":15,"node_unavai…
- [12-27 22:19:08]ℹ️ ❓ 规则未命中（com.phoenix.read）：83 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×83 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.component.shortvideo.impl.ShortSeriesActivity","windowStartMs":1798381140767,"scans":83,"statuses":{"not_matched":83},"groups":["…
- [12-27 22:19:41]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 22:20:41]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 22:21:47]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 22:22:48]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 22:23:48]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 22:24:49]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 22:25:23]ℹ️ ❓ 规则未命中（com.phoenix.read）：28 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×19 · MatchTimeout×9 · 样本[规则2] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.component.shortvideo.impl.ShortSeriesActivity","windowStartMs":1798381444641,"scans":28,"statuses":{"not_matched":19,"MatchTimeou…
- [12-27 22:25:31]ℹ️ ❓ 规则未命中（com.phoenix.read）：106 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×98 · node_unavailable×8 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.component.shortvideo.impl.ShortSeriesActivity","windowStartMs":1798381523064,"scans":106,"statuses":{"not_matched":98,"node_unava…
- [12-27 22:25:49]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 22:25:56]ℹ️ ❓ 规则未命中（com.phoenix.read）：20 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×15 · MatchTimeout×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.component.shortvideo.impl.ShortSeriesActivity","windowStartMs":1798381531112,"scans":20,"statuses":{"not_matched":15,"MatchTimeou…
- [12-27 22:26:04]ℹ️ ❓ 规则未命中（com.phoenix.read）：109 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×109 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.component.shortvideo.impl.ShortSeriesActivity","windowStartMs":1798381556449,"scans":109,"statuses":{"not_matched":109},"groups":…
- [12-27 22:26:24]ℹ️ ❓ 规则未命中（com.phoenix.read）：29 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×20 · MatchTimeout×9 · 样本[规则1] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.component.shortvideo.impl.ShortSeriesActivity","windowStartMs":1798381564462,"scans":29,"statuses":{"not_matched":20,"MatchTimeou…
- [12-27 22:26:32]ℹ️ ❓ 规则未命中（com.phoenix.read）：103 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×103 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.component.shortvideo.impl.ShortSeriesActivity","windowStartMs":1798381584393,"scans":103,"statuses":{"not_matched":103},"groups":…
- [12-27 22:26:50]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 22:27:51]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 22:28:51]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 22:29:00]ℹ️ ❓ 规则未命中（com.phoenix.read）：31 轮评估未命中 · 组[订阅667·青少年模式-全局 / 订阅667·开屏广告-全局 / 订阅667·更新提示-全局] · not_matched×22 · node_unavailable×4 · MatchTimeout×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.component.shortvideo.impl.ShortSeriesActivity","windowStartMs":1798381592393,"scans":31,"statuses":{"not_matched":22,"node_unavai…
- [12-27 22:29:08]ℹ️ ❓ 规则未命中（com.phoenix.read）：106 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×104 · query_child_unavailable×2 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.component.shortvideo.impl.ShortSeriesActivity","windowStartMs":1798381740720,"scans":106,"statuses":{"not_matched":104,"query_chi…
- [12-27 22:29:52]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 22:30:53]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 22:31:53]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 22:32:53]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 22:33:54]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 22:34:55]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 22:35:55]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 22:36:56]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 22:37:57]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 22:38:58]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 22:39:32]ℹ️ ❓ 规则未命中（com.phoenix.read）：666 轮评估未命中（节流汇总：10 窗口同款 · 自 1798381748897） · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×625 · MatchTimeout×33 · node_unavailable×8 · 样本[规则0] ——上传日志可帮我们补规 {"activityId":"com.dragon.read.component.shortvideo.impl.ShortSeriesActivity","windowStartMs":1798381748897,"scans":666,"statuses":{"not_matched":625,"MatchTime…
- [12-27 22:39:58]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 22:40:58]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 22:41:59]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 22:42:59]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 22:44:00]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 22:45:01]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 22:46:01]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 22:47:00]ℹ️ ❓ 规则未命中（com.phoenix.read）：28 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×20 · MatchTimeout×8 · 样本[规则2] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.component.shortvideo.impl.ShortSeriesActivity","windowStartMs":1798382770168,"scans":28,"statuses":{"not_matched":20,"MatchTimeou…
- [12-27 22:47:08]ℹ️ ❓ 规则未命中（com.phoenix.read）：108 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×108 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.component.shortvideo.impl.ShortSeriesActivity","windowStartMs":1798382820461,"scans":108,"statuses":{"not_matched":108},"groups":…
- [12-27 22:47:11]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 22:47:28]ℹ️ ❓ 规则未命中（com.phoenix.read）：30 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×20 · MatchTimeout×10 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.component.shortvideo.impl.ShortSeriesActivity","windowStartMs":1798382828605,"scans":30,"statuses":{"not_matched":20,"MatchTimeou…
- [12-27 22:47:37]ℹ️ ❓ 规则未命中（com.phoenix.read）：78 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×78 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.component.shortvideo.impl.ShortSeriesActivity","windowStartMs":1798382848676,"scans":78,"statuses":{"not_matched":78},"groups":["…
- [12-27 22:48:11]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 22:49:12]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 22:50:13]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 22:51:13]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 22:52:16]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 22:53:21]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 22:54:22]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 22:55:23]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 22:56:00]ℹ️ 🧭 应用暂无规则（miui.systemui.plugin）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-27 22:56:00]ℹ️ 🧭 应用暂无规则（com.miui.misound）：引擎不对其执行扫描（若遇广告未跳过，请上传日志帮助补规则）
- [12-27 22:56:23]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 22:57:23]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 22:57:34]ℹ️ ❓ 规则未命中（com.phoenix.read）：29 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×24 · MatchTimeout×5 · 样本[规则1] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.component.shortvideo.impl.ShortSeriesActivity","windowStartMs":1798383369068,"scans":29,"statuses":{"not_matched":24,"MatchTimeou…
- [12-27 22:57:42]ℹ️ ❓ 规则未命中（com.phoenix.read）：106 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×106 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.component.shortvideo.impl.ShortSeriesActivity","windowStartMs":1798383454128,"scans":106,"statuses":{"not_matched":106},"groups":…
- [12-27 22:58:24]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 22:59:25]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 23:00:19]ℹ️ ❓ 规则未命中（com.phoenix.read）：20 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×15 · MatchTimeout×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.component.shortvideo.impl.ShortSeriesActivity","windowStartMs":1798383462666,"scans":20,"statuses":{"not_matched":15,"MatchTimeou…
- [12-27 23:00:27]ℹ️ ❓ 规则未命中（com.phoenix.read）：114 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×108 · node_unavailable×6 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.component.shortvideo.impl.ShortSeriesActivity","windowStartMs":1798383619635,"scans":114,"statuses":{"not_matched":108,"node_unav…
- [12-27 23:00:29]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 23:01:29]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 23:02:30]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 23:03:30]ℹ️ ⏸️ 扫描未执行（rules_not_alive · com.phoenix.read）——全部规则已超时/限次，广告不会被处理（页面切换后自动恢复）
- [12-27 23:04:01]ℹ️ ❓ 规则未命中（com.phoenix.read）：297 轮评估未命中（节流汇总：6 窗口同款 · 自 1798383627852） · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×269 · MatchTimeout×19 · node_unavailable×9 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.dragon.read.component.shortvideo.impl.ShortSeriesActivity","windowStartMs":1798383627852,"scans":297,"statuses":{"not_matched":269,"MatchTime…
- [12-27 23:04:01]ℹ️ ❓ 规则未命中（com.tencent.lolm）：35 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·更新提示-全局 / 订阅667·青少年模式-全局] · not_matched×20 · node_unavailable×10 · MatchTimeout×5 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.tencent.lolm.lgame","windowStartMs":1798288737614,"scans":35,"statuses":{"not_matched":20,"node_unavailable":10,"MatchTimeout":5},"groups":["…
- [12-27 23:04:01]ℹ️ ❓ 规则未命中（com.kuaishou.nebula）：8 轮评估未命中 · 组[订阅667·青少年模式-全局 / 订阅667·开屏广告 / 订阅667·更新提示-全局] · not_matched×7 · node_unavailable×1 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.yxcorp.gifshow.HomeActivity","windowStartMs":1798290781515,"scans":8,"statuses":{"not_matched":7,"node_unavailable":1},"groups":["订阅667·青少年模式…
- [12-27 23:04:01]ℹ️ ❓ 规则未命中（com.baidu.netdisk）：985 轮评估未命中（节流汇总：14 窗口同款 · 自 1798329842903） · 组[订阅667·开屏广告-全局] · not_matched×939 · query_child_unavailable×1 · MatchTimeout×30 · node_unavailable×15 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.baidu.netdisk.video.VideoPlayerActivity","windowStartMs":1798329842903,"scans":985,"statuses":{"not_matched":939,"query_child_unavailable":1,…
- [12-27 23:04:01]ℹ️ ❓ 规则未命中（com.ss.android.ugc.aweme.lite）：84 轮评估未命中 · 组[订阅667·开屏广告-全局 / 订阅667·青少年模式-全局] · not_matched×65 · node_unavailable×15 · MatchTimeout×4 · 样本[规则0] ——上传日志可帮我们补规则 {"activityId":"com.ss.android.ugc.aweme.detail.ui.DetailActivity","windowStartMs":1798350153562,"scans":84,"statuses":{"not_matched":65,"node_unavailable":15,"M…

## 4. 异常与失败
（窗口内无警告/错误级记录）
- 上次崩溃堆栈: 无

## 5. 统计摘要
- 详细窗口(120 条内): 执行动作 0 · 动作失败 0 · 匹配未命中汇总 42 · 记录共 120 条
- 失败原因链: 规则未参与评估 0 · 点击后广告疑似仍在 0 · 引擎闸门拦截 74
- 匹配性能窗口(最近样本): 事件→动作 41/41(n=1) · 事件→首扫 192/990(n=64) · 动作API耗时 48/48(n=1)（p50/p95, ms）
- 检出通道窗口: 命中 n=1〔event 1〕｜地板补偿派发 66631 次
- 应用触发榜: 百度网盘(com.baidu.netdisk) 4 次（动作执行口径，非确认跳过）
- 应用触发榜: 花瓣测速(com.huawei.genexcloud.speedtest) 2 次（动作执行口径，非确认跳过）
- 应用触发榜: 拼多多(com.xunmeng.pinduoduo) 1 次（动作执行口径，非确认跳过）
- 应用触发榜: 网易爆米花(com.netease.filmlytv) 1 次（动作执行口径，非确认跳过）

## 6. 日志说明
- 采集范围: 详细引擎日志表(上限 1200 条,本次取最近 120 条) + 触发记录表(上限 500 条,本次取 30 条) + 崩溃存档(≤20 份,非删除式读取)
- 统计口径: 「进程本次启动」计数为本次进程生命周期累计;「窗口」指本次上传所取日志条数范围;能耗口径与 7.15.14 一致(系数估算,非实测)
- 失败诊断链: 规则未参与评估(停用/不兼容/版本门槛/页面不适用) · 规则未命中(含首个未命中样本) · 动作失败(细分节点不可见/拒绝点击/手势缺失) · 点击后广告疑似仍在(代理信号) · 引擎闸门拦截
- 跳过结果状态机(v8.1.1): 动作成功后 8s 观察窗内——同规则不再命中或页面切换 → splash_dismissed；无后续证据 → result_unknown；同规则再次命中 → action_no_effect 链。同一 eventId 贯穿动作行与结果行
- 性能口径: p50/p9