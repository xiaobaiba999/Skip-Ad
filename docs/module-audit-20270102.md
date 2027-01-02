# 全模块比对与优化记录（2027-01-02）

> 对照对象：参考实现（最新 **v2.6.226**，2027-01-01）与 GKD 上游（最新 **v1.13.2**，与本仓库基线一致）
> 本仓库基线：分支 `test/v2.1.78-iteration`（v2.2.0 新包名 `com.kpws.adshield` + 安装拦截整改 + 上游同步 98d24f6d / 5e133ddc）

## 一、全模块比对矩阵

| # | 模块 | 本仓库现状 | 参考实现 / GKD 对照 | 本轮结论与动作 |
| --- | --- | --- | --- | --- |
| 1 | 规则引擎（选择器/匹配/调度） | GKD 1.13.2 内核；一轮评估只提交一个成功动作（`RuleQuery`）；`A11yQueryContext` LRU child/parent/index 缓存 TTL 1s/2s + 查询内节点固定 `QueryNodePins`；`MatchScheduleMachine`/`MatchTimingPolicy` 事件合并与扫描地板 | GKD 1.13.2 同基线；参考 2.6.204 重构节点读取/缓存（QueryNodePins、API 33+ 子节点预取）、2.6.219 同控件多规则只执行 1 次 | 已同步 pins/单动作；**本轮新增** API 33+ 中小 childCount 子节点预取提示（`PREFETCH_SIBLINGS｜PREFETCH_DESCENDANTS_HYBRID`，childCount 2..12 才启用），减少树遍历 Binder 往返 |
| 2 | 动作执行（点击/长按/滑动/手势） | `ActionPerformer` 特权优先 + 无障碍手势回退；单动作屏幕尺寸快照（API 30+ `currentWindowMetrics` / 低版本 `getRealSize` / resources 三级回退 + 严格边界 + 非有限校验） | 参考 2.6.226 安卓 13+ 新接口兼容智能分辨率、动作共享同次尺寸快照 | 已在 98d24f6d 同步；无新增差异 |
| 3 | 无障碍服务与恢复 | v2.1.77 受控重启竞态/系统回收不误关总闸/限频重绑/MY_PACKAGE_REPLACED；v2.1.78 补 USER_UNLOCKED/QUICKBOOT_POWERON；运行时官方签名校验（非官方改版停用规则引擎） | 参考 2.6.192 偶发掉无障碍/局部关闭恢复；2.6.226 小米 WSS；无双通道或厂商平台特权差异（参考有小米超级岛平台接入） | 本仓库 v2.1.77/78 已覆盖同类问题；平台级超级岛接入需平台审批 APP_ID，不属代码可直接对齐项 |
| 4 | 特权服务（Shizuku / root / ADB） | priv-kit + Shizuku 官方 SDK（`pingBinder/getVersion/checkSelfPermission/bindUserService`）；`PrivilegeContext.grantSelf()` 自动授 DUMP/GET_APP_OPS_STATS/WRITE_SECURE_SETTINGS 等；`PrivilegeRecovery` 断连恢复 | 参考 2.6.226：Shizuku 公开 SDK 读身份、小米 WSS 授权回读、无线 ADB 断开后本地守护进程接管、2.6.219 断连自动恢复 | 已用公开 SDK 无需改；**上一轮**已加 WSS 授权结果回读 + Toast 提示；**本轮新增**恢复重试指数退避（3s→6s→12s→24s→30s 封顶，成功/重置归零），避免特权不可用时每 3 秒反复拉起进程耗电刷日志；参考的本地 ADB 守护进程属另一套架构，不引入第二套特权进程 |
| 5 | 快照学习 / 自定义规则 | `LearningOverlay` 悬浮球 + 冻结截图 + 手动创建规则页；无障碍悬浮层失败回退应用悬浮层；缺少权限时自动打开系统悬浮窗设置页（5e133ddc 追加） | 参考 2.6.204 快照学习兼容 Android 11 以下、导入支持 txt；2.6.226 悬浮窗权限自动申请 | 已同步悬浮层回退 + 权限自动申请；Android 11 以下（截图链路依赖 API 30+）与 txt 规则导入（本仓库无规则文件导入 UI）暂不移植（见下） |
| 6 | 订阅与规则治理 | 内置 2 源（667 主力 + 86 兜底，CLAUDE.md 硬约束上限 2）；`SubscriptionPatches`/`VendorSplashRules` 治理重复组、旧模板 anyMatches 迁移、朋友圈/小程序/开屏专项组 | 参考内置 7 源 + 辅助源失效清理 + 重复合并 | 订阅数量为产品硬约束，不跟；参考「清理失效规则」为订阅数据侧，双方规则库不同源，不适用 |
| 7 | 更新与下载通道 | 6 镜像（Gitee Release 首道 → Gitee raw@cdn → gh-proxy → jsDelivr 三线）+ GitHub 官方兜底；记分卡真实吞吐排序；断点续传/停滞闸/慢速换道；进度通知 + 保存到公共下载目录；v2.2.0 清单包名留空迁移旧客户端 | 参考 2.6.204 多更新源 + 下载进度；2.6.219 增网盘地址 | 进度/多源/容错均已具备；网盘外链与既有通道定序和合规风险冲突，不引入；v2.2.0 更新清单迁移已单独实现 |
| 8 | H5 UI 与原生桥 | WebView H5 + `WebUiBridge`（限时 `runBridge` 3s 超时防桥线程卡死、布尔系统查询 TTL 缓存）；版本记录三方一致性闸；v2.2.0 首页旧版卸载横幅 + 首次弹窗 + 一键系统卸载；H5 更新清单校验兼容新旧包名 | 参考为 Compose 原生 UI + 流体云通知，架构不同 | 无同构缺口；H5 性能已做元素级脏检查/可见性暂停轮询；本轮未改 H5 |
| 9 | 通知 / 快捷磁贴 / 保活 | 5 个 QS 磁贴（打开/快照/学习/HTTP/诊断按钮）；StatusService 常驻通知 `ongoing=true`；`BootReceiver` 开机/覆盖安装/解锁恢复；保活体检与一键恢复 | 参考 2.6.167 三个磁贴（打开/快照/诊断）+ 状态栏通知；2.6.219 修复常驻通知划走后运行异常、通知计数更新 | 磁贴与恢复已覆盖；**本轮优化** `NotificationDispatcher`：统一 `setOnlyAlertOnce(true)`、`setLocalOnly(true)`、常驻通知隐藏时间（`setShowWhen(false)`）并分类为 service/progress，消除常驻计数/下载进度高频刷新时的重复提示与亮屏唤醒 |
| 10 | 反馈与日志上传 | 默认关闭自动上传（v2.1.78）；手动反馈 + 日志双层脱敏 + 15s 频控；本地事件日志 `EngineEventLogWriter` | 参考无自动日志上传、诊断日志分离 | 已对齐低风险画像；无需变更 |
| 11 | 崩溃处理与自恢复 | `CrashRecorder`/`CrashRestartGuard`（60s 3 次上限）/`FileCrashStorage`；进程重启保护 | 参考 2.6.219 修复进程恢复后再崩溃、规则页闪退 | 本仓库已有重启上限与崩溃落盘；无同构规则页崩溃路径，未见同款问题 |
| 12 | 安装/签名/包名 | v2.2.0 换新包名 `com.kpws.adshield`（旧包名被云端误标）；官方签名证书不变；运行时自身签名校验；旧版卸载提示 | 参考自有包名 + 平台 APP_ID（已上架/平台接入） | 新包名迁移 + 旧版卸载引导已完成（93e22ea0/a1b1e615）；申诉与开发者验证属外部流程 |

## 二、本轮（全模块比对后）落地代码

1. **查询性能**：`A11yQueryContext.getA11Child` 在 Android 13+ 且 `childCount` 2..12 时使用 `FLAG_PREFETCH_SIBLINGS | FLAG_PREFETCH_DESCENDANTS_HYBRID`（对照参考 2.6.204 子节点预取），降低规则查询遍历的 Binder 往返；超大列表/单子节点退回普通 `getChild`，避免副作用。
2. **通知唤醒优化**：`NotificationDispatcher.build` 增加 `setOnlyAlertOnce(true)`、`setLocalOnly(true)`、常驻通知 `setShowWhen(false)` 与 `CATEGORY_SERVICE/CATEGORY_PROGRESS` 分类——常驻状态计数与下载进度原地更新不再反复提醒/亮屏。
3. **特权恢复退避**：`PrivilegeRecovery` 固定 3s 冷却改为 3s→6s→12s→24s→30s 指数退避，连接成功或 `clearPrivilegeRecoveryCooldown()` 时归零，避免特权服务不可用时的重试风暴。

## 三、已在前期同步/实现的项（索引）

- `98d24f6d`：屏幕几何快照（`ScreenUtils`/`ActionPerformer`）、查询节点固定（`QueryNodePins`）、快照悬浮层回退、安装拦截归因分析。
- `5e133ddc`：悬浮窗权限自动申请、WSS 授权结果回读提示。
- `93e22ea0`：v2.2.0 新包名 + 更新清单迁移 + H5 包名同步。
- `a1b1e615`：新版检测旧包名 + 首页横幅/首次弹窗 + 一键系统卸载旧版。

## 四、明确暂不移植（含原因）

- **快照学习 Android 11 以下**：本仓库冻结截图/选点链路依赖 API 30+；做成无截图节点学习需重做交互与规则生成流程，非安全小改。
- **自定义规则 txt 导入**：本仓库规则入口为快照学习/手动创建，无规则文件导入/导出 UI；需先定义 txt 契约。
- **网盘更新源、专属 App 规则数据**：与现有通道策略/规则治理策略冲突。
- **本地 ADB 特权守护进程**：参考实现自研架构；本仓库 priv-kit 已覆盖 Shizuku/root 场景，新增第二套特权通道收益低、风险高。

## 五、验证

- `:gkd-app:compileAndroidMain`：**BUILD SUCCESSFUL**（2m 4s，41 tasks；本轮 3 项代码改动编译通过）。
- 既有 H5/脚本无改动；`check-appjs.sh`、`check-version-record.py` 保持上一轮通过状态。
- 注：本机 Robolectric 环境缺 `android-all` 缓存（见 `docs/upstream-optimization-20270102.md`），涉及 Robolectric 的既有 2 个用例仍按环境限制记录，不归因本轮改动。
