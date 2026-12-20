# 阶段十八执行报告 · STAGE18-R5-SNAPSHOT-SHARING-REPORT

> 任务：先核实阶段十七 Git 终值记录，再完成 R5 快照分享功能（实施 + 测试 + 提交 + 推送）。
> 分支：`maintenance/stage18-r5-snapshot-sharing`（基点 = 阶段十七终态 `0413b9ce`，见 §1）。
> 执行日：2026-12-20（UTC+8）。所有结论以本轮现场命令输出为据，未继承历史报告结论。

---

## 1. P0 · 阶段十七 Git 终值核验（SHA 冲突裁定）

**历史报告的 SHA 冲突**：一处称最终提交 `0413b9ce`；另一处称本地和远端最终提交 `6f4627a5`；链中出现 `90608d95`；且报告提到追加了最终回填提交但未记录其 SHA。

**本轮现场实测**（`git status` / `git branch --show-current` / `git log --oneline --decorate` / `git rev-parse` / `git fetch` / `git ls-remote` 全部实际执行）：

| 项 | 实测值 |
|---|---|
| 工作区 | `maintenance/stage17-delivery-hardening` · `nothing to commit, working tree clean` |
| 本地 HEAD | `0413b9ce76f5d9804bfd25f0e77618daf8849873` |
| 远端 `ls-remote refs/heads/maintenance/stage17-delivery-hardening` | `0413b9ce76f5d9804bfd25f0e77618daf8849873` —— **与本地逐字相等** |
| `git fetch` 后 | 无 stage17 分支新引用（仅 `device-logs` 分支 `d0c33f7e..7ecd76dd` 移动——与本分支无关） |
| HEAD tree hash（本地 vs 远端） | `ff2300e8ea91661379a4c7ca02890470f77a3100` 两侧相等 |
| 远端 main | `63d75c888db4103bf9e6b74d56f14cfbae147935`（未动，与阶段十六/十七记录一致） |

**父子链实测**（`git log --format='%H %P'`）：

```
0413b9ce ← 父 6f4627a5   docs(stage17): 推送终值核验回填（报告内称"追加的最终回填提交"= 本提交）
6f4627a5 ← 父 90608d95   docs(stage17): 交付补全报告 + 路线图回写
90608d95 ← 父 793fcede   test(stage17): P12+R3 E2E 复测证据
793fcede                   = 阶段十六终态（origin 同名分支 HEAD）
```

**五问裁定**：

1. **阶段十七真实最终提交 = `0413b9ce`**（分支尖端，即报告提及但未记录 SHA 的"最终回填提交"本体）。
2. **本地与远端一致**（HEAD 与 tree hash 双重逐字相等）。
3. **SHA 冲突是文档时序差，不是提交遗漏**：`6f4627a5` 是推送时刻的终态（报告 §13 记录的就是那一时刻的核验值）；`0413b9ce` 是推送后为把核验结果写进报告而产生的回填提交，其后自身也被推送。`90608d95` 是链中正常一环（测试证据提交）。三个 SHA 全部真实存在、互为祖孙、无重复无分叉。
4. **无未推送提交、无远端分叉**（`merge-base --is-ancestor 6f4627a5 0413b9ce` = true；远端 = 本地 HEAD）。
5. **阶段十七报告无需新提交修正**：报告行 247 已自我声明「回填产生的追加提交不改变核验结论的语义（核验针对的提交 6f4627a5 已 REMOTE_VERIFIED；回填提交按同分支同规则推送并再 fetch 复验）」——语义自洽；唯一缺口是未显式写出回填提交 SHA。该 SHA（`0413b9ce`）已记录在提交信息本体、git 历史与本节裁定中；**不改写历史报告**，本报告即为裁定记录的落档。

---

## 2. P1 · R5 上游 GKD 源码对照与 Skip-Ad 差距

上游对照源 = 仓库内固定快照（`.agents/skills/skip-ad-project/references/gkd-snapshot/`，SHA256SUMS 本轮复跑 **0 失败**；上游 `main` HEAD 本轮实查仍 = `301e7e0a`，零新提交——基线后 37 天，同日第三次查）。

**上游 GKD 快照分享链（Compose 面，逐文件实读）**：

| 层 | 文件 | 行为 |
|---|---|---|
| UI 触发 | `SnapshotPage.kt`（多选分享）/ `SnapshotPreviewPage.kt:487`（单张分享） | `vm.shareSnapshots(listOf(snapshot), host.snapshotPlatformActions())` |
| 业务编排 | `SnapshotViewModel.shareSnapshots` | 逐张 `SnapshotStore.createArchive(id, appId, activityId)` → 进度发布 + 取消闸（v2.1.15 终局）→ `platform.share(archives)`；取消/失败 → `deleteArchive` 清理；移交成功后文件留给接收方延迟读取（cache 过期收尾） |
| 归档 | `SnapshotStore.createArchive` | ZIP = `<id>.json`（节点树）+ 截图（webp/png），落 `appStorage().sharedCache/snapshot-<id>-<uuid>/<应用名>_<activity>-<时间戳>.zip`；文件不完整抛 `StorageException.FilesIncomplete` 且自清半成品 |
| 平台动作 | `SnapshotActions.android.kt` `share()` | FileProvider URI（authority `$packageName.provider`）→ `ACTION_SEND`（单）/`ACTION_SEND_MULTIPLE`（多）+ `EXTRA_STREAM` + `type "application/zip"` + `ClipData` 全 URI + `FLAG_GRANT_READ_URI_PERMISSION` + `Intent.createChooser` + `startActivity` |
| 清理 | `SnapshotStore.deleteArchive` | 守卫（父目录 == sharedCache 且目录名以 `snapshot-` 开头）才删——**原始快照零接触** |
| 过期收尾 | `StorageMaintenance.clearExpired`（AndroidMainState 启动时执行） | sharedCache/tempCache 内 >1h 项递归删除 |

`SnapshotShareInsets.kt` / `GkSnapshotShareProgress.kt` 实读结论：**纯 Compose UI 件**（分享进度条的圆角 padding / 进度条卡片），非分享逻辑本体；Skip-Ad 单张直发无多选进度面，无需移植。

**Skip-Ad 实测差距（跟踪真实调用链，非类名推断）**：

- 归档/清理/过期链：`SnapshotStore.createArchive` / `deleteArchive` / `StorageMaintenance.clearExpired` 全部在场且被编译进 App（commonMain）——**可直接复用**；
- Compose 分享面板（SnapshotPage/PreviewPage）在 Skip-Ad 是死代码（§C 死代码树——`GkAppNavigation` 不可达）；
- **桥方法清单实测：H5 无任何分享入口**（`WebUiBridge` 快照方法 = capture 开关 ×3 / list / nodes / tree / image / hit / delete / clear——无 share）——与路线图 N4「MISSING」判定吻合；
- FileProvider 声明在场：manifest `androidx.core.content.FileProvider` + authority `${applicationId}.provider` + `exported=false` + `grantUriPermissions=true` + `@xml/file_paths`（仅 cache-path——恰好覆盖 sharedCache 落点，**最小暴露面**）；
- Debug/Release applicationId 差异实测：Release `com.zai.adshield`、Debug 追加 `.debug` 后缀 → authority 运行时分别为 `com.zai.adshield.provider` / `com.zai.adshield.debug.provider`（合并清单与 APK aapt2 双实测，见 §6）；
- 敏感面实测：`<id>.json` = ComplexSnapshot 结构数据（id/appId/activityId/屏幕尺寸/节点树）——无 token、无本地绝对路径；截图为用户屏幕内容（分享即用户显式意愿，与上游语义一致）。

**差异裁定**：数据层与平台件全部复用（A 类继承原物）；缺的只有「H5 入口 + 桥方法」两件。GitHub 资产链接面（上游 showLinks）维持 B 类删除决策——不复活。最小完整迁移 = 桥 `snapshotShareAsync` + H5 详情页分享按钮，零格式变动、零 DB 变动、零 provider 新增。

---

## 3. 本阶段修改文件清单

| 文件 | 类型 | 变更 |
|---|---|---|
| `skip-ad-v8/gkd-app/src/commonMain/kotlin/li/gkd/app/snapshot/SnapshotShareLimits.kt` | 新增 | 50MB 体量闸纯函数（放行/拒绝文案）——jvmTest 可测 |
| `skip-ad-v8/gkd-app/src/androidMain/kotlin/li/gkd/app/ui/webui/WebUiBridge.kt` | 修改 | `snapshotShareAsync(id, cb)` 主签名 + 契约字面重载 `(cb, id)`；新增 `android.content.ClipData` 导入；其余零改动 |
| `skip-ad-v8/gkd-android/src/main/assets/www/app.js` | 修改 | `openSnapNodes` 详情视图顶部新增「分享这张快照」按钮行 + 点击处理（忙闸防双击 + 三路反馈）；模块变量 `snapShareBusy` |
| `skip-ad-v8/scripts/e2e-www/stub-bridge.js` | 修改 | E2E 桩新增 `snapshotShareAsync`（行为注入 ok/missing/oversize/nolaunch）+ `snapshotImageAsync` 最小面（详情视图完整渲染） |
| `skip-ad-v8/gkd-app/src/jvmTest/kotlin/li/gkd/app/snapshot/SnapshotShareLimitsTest.kt` | 新增 | 体量闸单测 3 用例 |
| `reports/e2e-r5-share-detail.png` / `-toast.png` / `-regression.png` | 新增 | E2E 截图证据（1280×577，非空白率 ~0.90） |
| `docs/architecture/GKD-CORE-INTEGRATION-ROADMAP.md` | 修改 | §A 追加阶段十八月检行；§B3-N4 / §C / 十问 #4/#7 状态回写；E2 节进度注记 |
| `docs/reports/STAGE18-R5-SNAPSHOT-SHARING-REPORT.md` | 新增 | 本报告 |

**明确未动**：Room schema / 快照格式（json+截图原样复用 `createArchive`）/ 快照导入-导出-更新-管理链 / 官方签名与 keystore / Release 构建 / 版本号 / 订阅解析 / 规则状态机 / 匹配引擎 / 升级链。M4、R4 未实施（本阶段只做 R5）。

---

## 4. 功能实现与完整调用链

**用户路径**：自定义规则页 →「从屏幕快照选按钮」弹窗 → 点任意一张快照 → 详情视图（截图点选页）→ **「分享这张快照」** 按钮 → 系统分享面板（微信/QQ/文件管理器/邮件…任意接收方）。

**调用链**（与上游 GKD 同构，H5 入口替代 Compose 入口）：

```
app.js #snap-share-btn click
  └（忙闸 snapShareBusy 防双击）
  └ netCall("snapshotShareAsync", id)
      └ WebUiBridge.snapshotShareAsync(id, cb)  [appScope.launch]
          └ withContext(IO)
              ├ Db.snapshotDao.queryAll().find { it.id == id }     → 缺失：错误 JSON「快照不存在或已被删除」
              ├ SnapshotStore.createArchive(id, appId, activityId) → 归档 ZIP（sharedCache/snapshot-<id>-<uuid>/；
              │                                                     文件不完整 → StorageException → catch 错误 JSON，
              │                                                     半成品目录由 createArchive 内部自清）
              ├ SnapshotShareLimits.oversizeError(len)            → 超限：错误 JSON（50MB 兜底）
              ├ FileProvider.getUriForFile(app, "${app.packageName}.provider", zip)
              ├ Intent(ACTION_SEND){ type=application/zip; EXTRA_STREAM=uri;
              │                    clipData=ClipData.newRawUri; FLAG_GRANT_READ_URI_PERMISSION }
              ├ Intent.createChooser(intent, "分享快照文件")
              └ startActivitySafe(chooser)                        → 失败（无接收应用）：错误 JSON + 归档当场 deleteArchive
                                                                → 成功：{"ok":true}；归档留给接收方延迟读取
          └ 未移交（任何失败路径）→ SnapshotStore.deleteArchive(archive)   [只删 cache 里的 snapshot-* 目录]
          └ netCb(cbName, json) → H5 toast（成功文案 / error 逐字透传）
```

**H5 侧用户取消语义**：用户在系统分享面板按返回取消 = chooser 正常返回——归档不追加清理（接收方可能仍在读），由 cache 过期（下次启动清 >1h 项）收尾——与上游「handoff 后 cache expiry 托管」同一语义。

---

## 5. 文件格式与兼容性说明

- **分享体 = 上游原格式**：ZIP 内 `<id>.json`（ComplexSnapshot 节点树）+ 截图文件（webp 优先/png 兜底——`SnapshotFileLayout.screenshotFile` 原逻辑），文件名 = 上游 `ExportFileNames` 规则（应用名 20 字 + activity 尾段 40 字 + 快照时间戳，非法字符过滤）。**未新增 manifest/hash 元信息**——上游 ZIP 即无此物，接收方可直接解出 json+截图复用（与 GKD 用户互发快照互认）。
- **零 DB 变动**：`createArchive` 只读 committed 文件、只写 cache 临时目录；`deleteArchive` 有目录守卫（父目录 == sharedCache 且名前缀 `snapshot-`）——**原始快照文件/DB 行零接触**。
- **升级链/签名零接触**：未动 versionCode/versionName/签名配置/Release 变体；Debug 构建与官方签名隔离（§6）。
- **既有快照流程回归**：E2E S5/S6（单删/清空链）+ jvmTest snapshot 域全绿（§7）。

---

## 6. FileProvider、URI、权限与安全设计

| 设计项 | 实现与实测证据 |
|---|---|
| content URI 生成 | `FileProvider.getUriForFile(app, "${app.packageName}.provider", zip)`——authority 用**运行时包名**拼接，与 manifest `${applicationId}.provider` 占位符同源；Debug（`com.zai.adshield.debug.provider`）与 Release（`com.zai.adshield.provider`）**自动各自匹配**（APK aapt2 dump 实测 Debug 侧 + 合并清单实测双态） |
| 无 file:// / 无绝对路径 | Intent 只携 content URI；桥 JSON 只携 ok/error 文案；E2E 断言 DOM 与 localStorage 零 `file://`、零本地路径（S7 组） |
| 临时读权限 | `FLAG_GRANT_READ_URI_PERMISSION` + `ClipData.newRawUri`（chooser 传播一致性——上游同构）；provider `exported=false` + `grantUriPermissions=true`（APK 实测） |
| FileProvider 暴露面 | `file_paths.xml` 仅 `cache-path`——只有 cacheDir 可被映射；归档落 `cacheDir/shared/` 子目录内 |
| 不泄漏敏感数据 | ZIP 内容 = 节点树 json（结构数据）+ 截图（用户显式分享的屏幕内容）；无 token/凭据/绝对路径；secret-scan 全仓 0 新命中 |
| 长期可访问 URI | 不存在——归档 >1h 由启动清理删除（`StorageMaintenance.clearExpired` 在 AndroidMainState init 实测在场）；失败路径当场 `deleteArchive` |
| 不破坏原始快照 | deleteArchive 目录守卫 + jvmTest 归档清理断言（既有 SnapshotShareChecks 覆盖「取消/失败/销毁三路全清、cache 复原」） |
| 体量兜底 | `SnapshotShareLimits` 50MB（远大于真实快照量级、低于接收应用舒适区——病态数据兜底而非常规限制） |

---

## 7. 自动化测试结果

### 7.1 jvmTest（新增 + 既有回归）

| 批 | 命令 | 结果（XML 实收割） |
|---|---|---|
| 新增体量闸 | `--tests li.gkd.app.snapshot.SnapshotShareLimitsTest` | **3/3 绿**（正常放行含边界 50MB 恰放行 / 超限三档拒绝文案含 MB 数与上限 / 常量口径） |
| 既有分享链回归 | `--tests li.gkd.app.ApplicationIntegrationTest`（含 `assertSnapshotSharing`） | **1/1 绿**（多归档可读且内容=原快照、失败/取消/销毁清理、重复请求守卫——v2.1.15 确定性夹具） |
| 快照域批 | `li.gkd.app.snapshot.*`（分批全量第 11 批） | **全绿**（12 类含 SnapshotStore/SnapshotFileLayout/SnapshotShareChecks 等域全量） |

### 7.2 H5 E2E（agent-browser 真资产驱动 · `scripts/e2e-www/server.mjs` 注入桩）

**17/17 断言全绿**（驱动脚本逻辑已入档报告本节；截图证据 3 张见修改清单）：

| 组 | 断言 |
|---|---|
| S0 入口 | 自定义规则页快照按钮在场；快照列表渲染 |
| S1 可发现性 | 详情视图 `#snap-share-btn` 在场；文案「分享这张快照」 |
| S2 happy path | `snapshotShareAsync` 恰调 1 次；请求 id = 当前快照；成功 toast「已调起分享面板」 |
| S3 忙闸 | 同步双击只发 1 次调用；回落后再点可再发（闸复位） |
| S4 失败×3 | missing/oversize/nolaunch → 错误 toast 逐字命中 |
| S5 兼容回归 | 重开弹窗列表在；单删确认后列表 2→1 |
| S6 兼容回归 | 清空链仍工作（snapClearCalls 0→1） |
| S7 安全面 | DOM/localStorage 零 `file://`、零本地绝对路径 |

### 7.3 用户 P3 测试矩阵对照（无法自动化项如实说明）

| 组 | 要求项 | 状态 | 说明与剩余风险 |
|---|---|---|---|
| A 文件准备与完整性 | 正常快照 | **AUTOMATED**（jvmTest：ZIP 内容=原快照逐字节断言） | — |
| A | 空文件/损坏/缺失 | **AUTOMATED（store 层）**（`hasCompleteFiles` 闸 + 不完整批次中止 + cache 复原断言；H5 侧 E2E missing 文案） | H5 收到的错误文案透传实测 |
| A | 超大文件 | **AUTOMATED**（SnapshotShareLimitsTest + E2E oversize 文案） | — |
| A | 分享内容与原始一致 | **AUTOMATED**（SnapshotShareChecks：zip 逐 entry 与源文件内容断言） | — |
| B URI 与权限 | URI 正确生成 / authority Debug/Release 正确 | **构建时 AUTOMATED**（合并清单 + APK aapt2 dump 实测 Debug authority；`${app.packageName}.provider` 运行时拼接代码审查）；**运行时生成验证 REAL_DEVICE_BLOCKED** | 剩余风险：真机 ROM 上 FileProvider 解析行为 |
| B | 不暴露 file:// / 绝对路径 | **AUTOMATED（代码面 + E2E）**；运行时 Intent 内容静态审查（只含 content URI） | — |
| B | 临时读权限授予 / 接收方能读取 | **代码审查 + 上游同构**；**REAL_DEVICE_BLOCKED**（沙箱无设备——无法实测接收方读取） | 剩余风险：接收方实际可读性与权限传播 |
| C Intent 与 UI | ACTION_SEND/MIME/chooser/文件名 | **代码与上游逐项同构**（静态核对）；**运行时 REAL_DEVICE_BLOCKED** | — |
| C | 用户取消分享 | 设计上 chooser 返回不清理（cache 过期收尾）——**REAL_DEVICE_BLOCKED**（用户手势无法自动化） | — |
| C | 无接收应用/异常 | **AUTOMATED（E2E nolaunch）** + 桥 catch-all → 错误 JSON + 当场清理 | — |
| D 兼容性 | 不影响导入/导出/管理/格式/更新链 | **AUTOMATED**（E2E S5/S6 + 全量 jvmTest + 零格式改动审查） | — |
| E 安全性 | token/路径/隐私/长期 URI/覆盖原始 | **AUTOMATED**（secret-scan 0 新命中 + E2E S7 + jvmTest 清理断言 + deleteArchive 守卫审查） | — |

---

## 8. Android Debug 构建结果

- 命令：`./gradlew :gkd-android:assembleGkdDebug`（skip-ad-v8 工程根）。
- **首次执行 BUILD FAILED（9m13s）**：现场证据 = 工程根残留 `java_pid18007.hprof`（JVM 堆转储）——Gradle daemon 内存耗尽性失败，环境性；该转储为构建产物**未提交并已删除**。**立即复跑 BUILD SUCCESSFUL**（后续增量构建 `BUILD SUCCESSFUL in 1s`，110 actionable tasks）。
- 产物：`gkd-android/build/outputs/apk/gkd/debug/gkd-android-gkd-debug.apk`（32,160,878 字节，2026-12-20 03:02）。
- **dex 实证**：解包 `classes3.dex` grep `snapshotShareAsync` = **11 命中**（方法 + lambda 内部类）——新桥方法真实进入 APK。
- **manifest 实证**（aapt2 dump xmltree）：`androidx.core.content.FileProvider` · authority `com.zai.adshield.debug.provider` · `exported=false` · `grantUriPermissions=true` · `FILE_PROVIDER_PATHS=@xml/file_paths`。
- **Debug 签名隔离实证**（apksigner verify --print-certs）：V2 签名，证书 `CN=Android Debug`（SHA-256 `3719fad1…`）——**≠ 官方证书基线 `05ada6e3…`**（CLAUDE.md §5.1）；Debug 与官方签名材料零接触。
- **applicationId 隔离实证**：Debug 包名 `com.zai.adshield.debug`（上同 authority/manifest）；Release `com.zai.adshield` 未构建未触碰。
- **升级链零影响**：未生成 Release、未抬版本号、未动签名配置——Debug APK 与正式发布链完全隔离（CLAUDE.md §五/§六）。

## 9. JVM 全量测试真实结果

| 口径 | 命令 | 结果 |
|---|---|---|
| **标准纪律（§四十三.3 分批串行）** | `bash scripts/test-jvmtest-full.sh`（14 批 + XML 逐批收割） | **类 123 · 测试 760 · 失败 0 · 错误 0 · 跳过 0**（跨收割目录去重复核：distinct 123、零重复类） |
| 单进程全量（对照口径） | `./gradlew :gkd-app:jvmTest`（单 JVM worker） | 765 tests completed，**1 failed** = `SubscriptionAddIntegrationTest.userRemoteSubscriptionAddFlowIsolationAndErrorContract`（`IllegalStateException: Database is closed`） |

**失败归因（如实记录，不掩盖）**：
- `SubscriptionAddIntegrationTest` 单跑隔离复跑 = **1/1 绿**（1.3s）。失败形态 = 已登记的 **Db close-instance 跨测试类复用陷阱**（阶段十六 §5.2 立案、阶段十七登记「分批串行规避同 worker 双类互作」）——单 JVM 全量把全部类塞进同一 worker，跨类共享 Db 单例被先验类 close，后验类撞「Database is closed」。与 R5 改动面**零关联**（本阶段 jvmTest 侧新增仅纯函数 `SnapshotShareLimitsTest`，无 DB 面）。
- 阶段十七全量唯一 flaky `UpdateDownloaderParallelTest.segmentEtagFlipRestartsThenFailsOver`：**本轮分批全量第 5 批（network.*）通过**——未再现。
- 分批口径批 6（`li.gkd.app.network.inspection.*`）Gradle 级 `No tests found` = 既有跑器脚本历史形态（该包三文件均为无 `@Test` 的 checks 辅助类——**非本阶段引入**），无 XML 产出、不影响聚合正确性。
- **计数对账**：123 类 / 760 测试 = 阶段十七 122 类 / 757 测试 + 本阶段新增 1 类 / 3 用例，逐项吻合。
- 未删测试、未降断言、未跳过用例。

## 10. 静态检查与敏感扫描

| 项 | 结果 |
|---|---|
| `scripts/check-appjs.sh`（语义闸：语法解析 + 顶层执行 + 14 关键符号 + JS 对话框禁令零调用） | **✓ 通过**（新 JS 无 window.confirm/alert/prompt） |
| `node --check` app.js / stub-bridge.js | **✓ 语法通过** |
| `scripts/secret-scan.sh` | **✓ 通过**（基线已知暴露 4 项持续可见 · **新增零命中**——本阶段 5 个新/改文件无任何 token/keystore/凭据） |

## 11. 真机验证状态

**BLOCKED**（沙箱无 adb 设备/无真机）：R5 真机分享链（ROM 分享面板行为、接收应用实际读取 content URI、用户取消面板手势、Debug 侧真实调起）未验证。路线图 R5 状态如实记为 **IMPLEMENTED · AUTOMATED_TESTED · Android 编译已验 · REAL_DEVICE_TESTED 缺席**——真机面板解锁后过真机分享矩阵才可 COMPLETE。Debug 构建成功 ≠ Release 完成 ≠ 正式发布。

## 12. 尚存问题、风险与后续任务

1. **真机矩阵**（P3 B/C 组运行时项）：分享链真机验证（见 §11）——下阶段真机面板解锁后执行。
2. **Db close-instance 跨类陷阱**：本轮单 JVM 全量再现（隔离绿）——维持阶段十七裁定：生产影响面低（进程级生命周期下 close 不可达），修复须 gkd-db 核心域五件套另案，**不顺手改生产模块**。
3. `ActionLimitReached` 专用日志：阶段十七登记项，本阶段未触及（无关联改动），维持另案。
4. E2E 桩 `snapshotImageAsync` 为 1×1 像素最小面——只验证结构与链路，不做图像内容断言（图像内容归真机面）。
5. R4（检查器面板）/ M4（深诊断）未实施——按「不同时铺开」纪律留给后续阶段。

## 13. Git 提交与远端核验

- 本阶段分支 `maintenance/stage18-r5-snapshot-sharing`，基点 = `0413b9ce`（§1 核实的阶段十七终态）。
- 提交策略（对齐阶段十五~十七惯例）：`feat`（代码+测试+E2E 桩+证据）→ `docs`（报告+路线图）→ 推送 → fetch/ls-remote 逐字核验 → `docs` 回填终值。
- 提交前：`git status`/`git diff` 逐文件审阅；secret-scan 通过；敏感文件（hprof 已删、无 token/keystore/.env）不在树；main 与父仓库零改动。
- 推送与远端核验终值：**见文末「§15 远端终值核验记录（推送后回填）」**——推送后以追加提交落档（与阶段十七同款流程；该回填提交即为本报告引用的「追加提交」，其 SHA 将在回填节显式记录，补齐阶段十七同类缺口的教训）。

## 14. 下一阶段建议

1. R5 真机矩阵执行（ROM 分享面板 × 接收方读取 × 用户取消）——与其他真机待验项（R2 B1-B9、R3 排除生效、R1 取证）合并一次真机会话。
2. R4 快照检查器面板（E2 仅剩项）——消费 `snapshotNodesAsync` 既有数据，无新数据链。
3. Db close-instance 五件套裁决（连续两阶段被全量单 JVM 口径复现，虽非本域问题，建议提上议程）。
4. 上游月检维持（本轮已查：零新提交）。

---

## 附：执行纪律自检

- 未虚报：全量测试两种口径的真实数字与失败用例均如实记录（§9）；首次构建失败如实记录（§8）；真机 BLOCKED 如实标记（§11）。
- 未使用 APK 内置 token；维护凭据仅用 `~/.config/skip-ad/gh-token`（存在性实测，值未打印）。
- 未 force push、未重写历史、未改远端配置；阶段十七现场证据保全并先行裁定（§1），未做任何 reset/覆盖。
- 未触碰官方签名/keystore/Release/版本号；未推父仓库；未动 main。
- 所有阶段产物（代码/测试/报告/路线图/证据截图）进入本阶段分支。

---

## 15. 远端终值核验记录（推送后回填）

| 项 | 实测值（2026-12-20 推送后现场命令） |
|---|---|
| 本阶段提交 1（代码+测试+桩+证据） | `113aaa5f`（feat(r5): 快照分享） |
| 本阶段提交 2（报告+路线图） | `807988184eb44dec9039c23c639d700b383cba28`（docs(stage18)——**推送时分支 HEAD**） |
| `git ls-remote refs/heads/maintenance/stage18-r5-snapshot-sharing` | `807988184eb44dec9039c23c639d700b383cba28` —— **与本地 HEAD 逐字相等** |
| `git fetch` 后 origin 引用 | `807988184eb44dec9039c23c639d700b383cba28`（逐字相等） |
| 树哈希（本地 vs 远端） | `047d6ef342cb952aaa6dafa7ca21480649384a95` 两侧相等 |
| 远端树内容核验 | `STAGE18-R5-SNAPSHOT-SHARING-REPORT.md` / `GKD-CORE-INTEGRATION-ROADMAP.md` / `SnapshotShareLimits.kt` / `SnapshotShareLimitsTest.kt` / `WebUiBridge.kt` / `app.js` / `stub-bridge.js` / `e2e-r5-share-*.png` ×3 —— 全部在远端树 |
| 远端敏感扫描 | 树内敏感模式命中仅 `scripts/gh-token.mjs`（令牌链辅助脚本，**阶段十七树同位置同存在——历史基线**，非凭据本体）；token/keystore/.env/hprof 零新增 |
| 远端 main | `63d75c888db4103bf9e6b74d56f14cfbae147935` —— 恒未动 |
| 父仓库 /home/z/my-project | 零推送（仅子仓库工作，父仓库未 push） |

**结论：阶段十八两提交已上远端——REMOTE_VERIFIED**（推送令牌 = 仓库外授权维护凭据 `~/.config/skip-ad/gh-token`，值未打印）。本节为回填提交（其 SHA 在提交信息与 git 历史中可查——补齐阶段十七「回填未记 SHA」的同类缺口）。
