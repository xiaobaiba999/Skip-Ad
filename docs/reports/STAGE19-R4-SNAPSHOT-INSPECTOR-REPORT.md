# 阶段十九报告：R4 快照检查器实施 + Debug APK 交付（含阶段十八 Git 终态核验）

> 分支：`maintenance/stage19-r4-snapshot-inspector`（基点 = 阶段十八核实终态 `ba24d786`）
> 日期：2026-12-20（UTC）· 本报告只记录现场实测事实，不继承任何历史报告结论。

---

## 1. 阶段十八 Git 终态核验（P0）

**矛盾陈述**：阶段十八总结称最终提交为 `ba24d786`，但报告 §15 只明确记录 `80798818`。现场核验命令与结果：

| 核验项 | 实测值 |
|---|---|
| `ba24d786` 是否真实 Git 对象 | **是**——完整 SHA `ba24d786a8ad2333006c8848cae5ad9b2a199159`（`git rev-parse ba24d786` 实跑） |
| 父提交 | `807988184eb44dec9039c23c639d700b383cba28`（**正是报告 §15 记录的「推送时分支 HEAD」**） |
| tree hash | `ba24d786` → `b23cb2fd827bc08486a478482863376677a39084`；`80798818` → `047d6ef342cb952aaa6dafa7ca21480649384a95`（差异 = 回填提交修改报告文件本身，1 file/18 insertions——`git show --stat` 实证） |
| 本地阶段十八分支 HEAD | `ba24d786a8ad2333006c8848cae5ad9b2a199159`（工作树干净） |
| `git ls-remote refs/heads/maintenance/stage18-r5-snapshot-sharing` | `ba24d786a8ad2333006c8848cae5ad9b2a199159`——**与本地 HEAD 逐字相等** |
| 报告最终文本是否在远端对应提交 | **是**——`STAGE18-R5-SNAPSHOT-SHARING-REPORT.md` 在 `ba24d786` 树内（blob `52a3a3ca`），含 §15 回填节全文 |
| 代码/报告/路线图是否都在远端 | **是**——`113aaa5f`（R5 代码 feat）与 `80798818`（docs）与 `ba24d786`（回填）三提交全部在远端链上 |
| 远端 main | `63d75c888db4103bf9e6b74d56f14cfbae147935` 恒未动 |
| 父仓库 /home/z/my-project | 零提交零推送 |
| 阶段十七链 | `0413b9ce`（远端 HEAD）→ `6f4627a5` → `90608d95` → `793fcede` 父子关系逐笔核验一致（`git log --format="%h %p"` 实跑） |

**矛盾裁定**：**不是矛盾，是时序结构**——报告 §15 表格记录的 `80798818` 是「推送时分支 HEAD」（表格原文如此标注）；`ba24d786` 是推送后的**回填提交**（把 §15 节追加进报告的那笔提交）。回填提交在写作时无法预知自身 SHA（自引用不可能），§15 末尾已声明「其 SHA 在提交信息与 git 历史中可查——补齐阶段十七同类缺口的教训」。因此报告记录到 `80798818` 是**结构性限制而非记录缺失**；终值以 git 历史为准 = `ba24d786`。

**结论**：阶段十八 **REMOTE_VERIFIED 成立**（本地/远端 HEAD 逐字一致 `ba24d786`；无未推送提交；无远端分叉；无历史重写痕迹）。本节即「通过新增提交补充核验结果」的落档（阶段十九报告随本分支新增提交入远端，不重写阶段十八历史）。

## 2. 上游 GKD 对照依据

- 上游实现：`ui/snapshot/GkSnapshotNodeInspector.kt` 的 `GkSnapshotNodePropertiesDialog`——点任意节点 → **属性全列对话框**，12 分组展示 AttrInfo 全 21 字段（name / id / vid / text / desc / left·top·right·bottom / width·height / clickable·longClickable / visibleToUser / checkable·checked / editable·focusable / childCount·index·depth）；`idQf`/`textQf` 命中时对应行带 quickFind 标记；null 值弱化色显示。
- 本项目既有差距（路线图 §B3-N3 实证）：Compose 树（含上游 Inspector 页）为不可达死代码；H5 等价物只有树浏览（8 字段/节点）与 picks 清单——**属性全列面板无 H5 等价物**。
- R4 落点（路线图 §E2）：`app.js`（检查器面板）+ 快照数据链复用（`snapshotNodesAsync`/`SnapshotTreeRender` 同源 NodeInfo）——**不复制第二条数据链**（§二十八.2 纪律）。

## 3. R4 设计与实现

**数据链（Kotlin）**：新增纯函数渲染器 `SnapshotNodeInspectRender`（commonMain，与 `SnapshotTreeRender` 同目录同纪律）——把整棵快照树序列化为检查器 JSON：每节点附 `p` 属性对象 = **AttrInfo 全 21 字段 + idQf/textQf**（与上游对话框 12 分组同源同序）+ `id`/`pid`/`nm` 行标签。形态闸与树浏览同口径（深度 ≤4 / 每层子 ≤12 超出 `{more:N}` / 总量 ≤200 / 仅可见节点）——大量节点性能控制。

**桥（androidMain）**：`WebUiBridge.snapshotInspectAsync(id, cb)` —— netCb 异步纪律（数据参数在前、回调名殿后），错误路径：快照不存在（删除后）→ 逐字文案；读取异常 → catch-all 错误 JSON。

**H5（app.js）**：快照详情视图新增第三个折叠区「节点检查器（GKD 检查器）」：
- 首开懒加载（同树浏览模式）；
- 树形渲染 = 先序 DFS 平铺（缩进=层级；行=类名+摘要+尺寸+可点标记）；
- **点行主体 = 展开/收起该节点属性面板**（5 分组 21 项：身份/位置/尺寸/交互/结构；null 值显示「—」；quickFind 带 ⚡ 标记与悬浮说明）；
- **点 ▾ 箭头 = 折叠/展开子树**（全量重算可见性：行 hidden = 任一祖先折叠；面板联动自身展开态）；
- 特殊字符全 `esc()` 出字（E2E 毒载荷断言零注入）；面板值超 44 字符截断 + title 全文；
- 只读检查器：建规则仍走截图点选/文字清单/树浏览三条既有路（R4 不动它们）。

## 4. 真实代码调用链

```
H5 app.js openSnapNodes（快照详情视图）
  └─ 折叠区 toggle（首开懒加载一次）
      └─ netCall("snapshotInspectAsync", id) ── AndroidApp JS 桥
          └─ WebUiBridge.snapshotInspectAsync(id, cb)  [androidMain]
              └─ appScope.launch（后台协程——桥线程零阻塞铁律）
                  └─ SnapshotStore.getComplexSnapshot(id)   [真实快照数据：DB+文件]
                  └─ SnapshotNodeInspectRender.appendInspect(sb, snap.nodes)  [commonMain 纯函数]
              └─ netCb(cbName, json) ── window.__netCb ── Promise resolve
      └─ renderInsp（树渲染）→ 行点击 → 属性面板 / 子树折叠
```

无模拟数据路径：E2E 桩桥仅在**非 APK 测试环境**替代 `AndroidApp` 桥（真机走上述真实链）。

## 5. 修改文件清单

| 文件 | 状态 | 内容 |
|---|---|---|
| `skip-ad-v8/gkd-app/src/commonMain/kotlin/li/gkd/app/snapshot/SnapshotNodeInspectRender.kt` | **新增**（148 行） | 检查器树渲染器（21 属性全列 + quickFind + 形态闸） |
| `skip-ad-v8/gkd-app/src/androidMain/kotlin/li/gkd/app/ui/webui/WebUiBridge.kt` | 修改 | 新增 `snapshotInspectAsync` 桥（+36 行；既有方法零改动） |
| `skip-ad-v8/gkd-android/src/main/assets/www/app.js` | 修改 | 检查器折叠区 + 渲染 + 属性面板 + 子树折叠交互（+115 行） |
| `skip-ad-v8/gkd-android/src/main/assets/www/style.css` | 修改 | `.snap-insp-*`/`.pg-*` 样式 + 暗色主题（+50 行） |
| `skip-ad-v8/scripts/e2e-www/stub-bridge.js` | 修改 | 新增 `snapshotInspectAsync` 桩（含毒载荷/null/多层级树 + 行为注入）+ **补既有缺口桩 `snapshotTreeAsync`**（v2.1.40 树浏览 E2E 桩此前从未实现） |
| `skip-ad-v8/gkd-app/src/jvmTest/kotlin/li/gkd/app/snapshot/SnapshotNodeInspectRenderTest.kt` | **新增**（10 用例） | 契约测试（见 §6） |
| `docs/reports/STAGE19-R4-SNAPSHOT-INSPECTOR-REPORT.md` | **新增** | 本报告 |
| `docs/testing/R4-REAL-DEVICE-TEST-CHECKLIST.md` | **新增** | 用户真机测试清单（12 项 + 附加观察） |
| `docs/architecture/GKD-CORE-INTEGRATION-ROADMAP.md` | 修改 | R4 状态回写（见 §15） |
| `reports/e2e-r4-inspect-panel.png` / `-collapse.png` / `-regression.png` | **新增** | E2E 截图证据（1280×577，非空白率 ~0.90） |
| `artifacts/stage19/skip-ad-stage19-r4-inspector-debug.apk` | **本地交付**（不入 Git） | Debug APK（32,166,178 字节；见 §10/§11） |

零触碰：Room schema / 快照 ZIP 格式 / R5 分享链 / 官方签名 / keystore / Release 配置 / 版本号 / main 分支。

## 6. 自动化测试明细

### 6.1 新增 JVM 测试（`SnapshotNodeInspectRenderTest` · 10/10 绿）

| 用例 | 断言 |
|---|---|
| rendersInspectorTreeWithFullPropertyBag | 21+2 字段全在场、nm=类名末段、textQf=true 序列化、kids 嵌套 |
| nullPropertiesSerializeAsJsonNull | null → JSON `null`（非字符串 "null"）、name null → nm null |
| specialCharactersRoundTripLossless | 毒载荷（引号/反斜杠/换行/制表）JSON 转义 + **decode 往返无损**（H5 esc 后即安全） |
| capsChildrenWithMoreMarker | 子 >12 → `{more:3}` 截断标记、第 13+ 子不输出 |
| depthGateStopsKidsBeyondLevel4 | 6 层链第 6 层被深度闸拦、第 5 层 kids 空 |
| invisibleChildrenSkipped | 不可见子节点跳过 |
| totalGateCapsAt200Nodes | 四层宽树总量 ≤200（实测区间 [150,200]） |
| emptyNodeListYieldsEmptyTreeSegment | 空节点列表 → 空树中段（H5 空态文案路径） |
| orphanLeafFallbackRoot | 孤儿叶子回退为根、pid 原样透传 |
| quickFindMarksPropagate | idQf=true 序列化（H5 ⚡ 标记数据源） |

### 6.2 H5 E2E（agent-browser 真资产 · `scripts/e2e-www/server.mjs` 注入桩）——9 组全绿

| 组 | 断言 |
|---|---|
| I0 入口 | 快照详情视图「节点检查器」折叠区在场且默认收起 |
| I1 树渲染 | 首开懒加载恰 1 次调用、请求 id = 当前快照、5 行多层级树渲染、2 箭头在场 |
| I2 展开/折叠 | 点行 → 属性面板展开 → 再点收起；点箭头 → 子树隐藏 → 再点恢复 |
| I3 属性一致性 | **面板 DOM 21 字段值 vs `snapshotInspectAsync` 桩数据逐字段比对——21/21 零 mismatch**；5 分组标题在场；quickFind ⚡ 标记在场 |
| I4 特殊字符安全 | 毒载荷 `"><script>alert('x')</script>&` 原样显示、树内 `<script>` 元素 = 0、未执行；null 值显示「—」 |
| I5 空快照 | 空树 → 「这张快照没有可见节点（可能页面为空或数据损坏）——重新拍一张」 |
| I6 快照删除后 | missing → 错误文案逐字透传 + 兜底提示 |
| I7 R5/树浏览兼容 | 分享按钮在场、`snapshotShareAsync` 恰调 1 次；树浏览渲染 3 行（**补既有桩缺口后**）；三视图共存 |
| I8 返回重进 | 关闭弹窗重开 → 检查器重新懒加载、根节点面板展开、根提示「根节点（无父）」 |

截图证据：`reports/e2e-r4-inspect-{panel,collapse,regression}.png`（非空白率 0.90，检查器区像素密度实测 0.82/文本行 80 行——真实渲染非空白壳）。

### 6.3 用户测试矩阵对照（无法自动化项如实说明）

| 要求项 | 状态 | 说明 |
|---|---|---|
| 正常快照/多层级节点/展开折叠/关键属性 | **AUTOMATED**（jvmTest + E2E I1-I3） | 21 属性全列与数据源一致断言 |
| 空节点/缺失属性 | **AUTOMATED**（jvmTest null 序列化 + E2E 空节点 #5 面板渲染「—」） | — |
| 特殊字符 | **AUTOMATED**（jvmTest 往返 + E2E I4 零注入） | — |
| 大量节点性能 | **AUTOMATED（闸断言）**（jvmTest 深度/子数/总量三闸）+ CSS max-height 滚动；**真机帧率 REAL_DEVICE_BLOCKED** | E2E 桩数据不经 Kotlin 闸，桩层性能断言无意义（如实说明） |
| 快照加载失败/被删除 | **AUTOMATED**（E2E I5/I6 + 桥 catch-all） | — |
| 页面返回和重新进入 | **AUTOMATED**（E2E I8） | — |
| 与 R5 分享兼容 | **AUTOMATED**（E2E I7 share 调用计数 + 共存断言） | ROM 分享面板行为归真机 |
| 快照 ZIP 格式/导入导出不受影响 | **AUTOMATED**（零格式改动审查 + 全量 jvmTest 含 SnapshotShareChecks 域全绿） | — |

## 7. 全量 JVM 测试真实结果

| 口径 | 命令 | 结果 |
|---|---|---|
| **标准纪律（§四十三.3 分批串行）** | `bash scripts/test-jvmtest-full.sh`（14 批 + XML 逐批收割） | **类 124 · 测试 770 · 失败 0 · 错误 0 · 跳过 0** |
| 单进程全量（对照口径） | `./gradlew :gkd-app:jvmTest`（单 JVM worker） | 775 tests completed，**2 failed** |

**失败明细与归因（如实记录，不掩盖）**：
1. `SubscriptionAddIntegrationTest.userRemoteSubscriptionAddFlowIsolationAndErrorContract`（`IllegalStateException: Database is closed`）——隔离复跑 **1/1 绿**（3s）。已登记 Db close-instance 跨测试类复用陷阱（阶段十六 §5.2 立案；阶段十八同款再现）。
2. `ApplicationIntegrationTest.applicationImportsProfileEditsDataAndRestoresBackup`（`TimeoutCancellationException`）——隔离复跑 **1/1 绿**（11s）。同 worker 跨类互作时序形态（与 1 同族）。
- 两者与 R4 改动面**零关联**（本阶段 jvmTest 侧新增仅纯函数 `SnapshotNodeInspectRenderTest`，无 DB 面）；标准分批口径下全绿（含上述两类）。
- 阶段十七 flaky `UpdateDownloaderParallelTest.segmentEtagFlipRestartsThenFailsOver`：本轮分批第 5 批（network.*）通过——未再现。
- **计数对账**：124 类 / 770 测试 = 阶段十八 123/760 + 本阶段新增 1 类 / 10 用例，逐项吻合。
- 未删测试、未降断言、未跳过用例。**不得把隔离复跑通过等同于全量通过**——两口径数字均如实并列。

## 8. Android Debug 构建结果

- 命令：`./gradlew :gkd-android:assembleGkdDebug`（skip-ad-v8 工程根，单 worker）。
- **首次执行 BUILD FAILED（2m31s）**：失败点 `:gkd-app:compileAndroidMain` 的 `SettingsPage.kt` `settingsPage$lambda$9`（**Compose 死代码树文件——路线图 §C 已登记 NOT_INTEGRATED 域**）——Kotlin 编译器 Back-end 内部错误 + daemon「out of JVM heap space」警告（867 MiB）。grep 实证错误输出中 R4 改动文件（SnapshotNodeInspectRender/WebUiBridge/snapshotInspect）**零命中**——与 R4 无关。停旧 daemon 复跑 **BUILD SUCCESSFUL in 2m 5s**（110 actionable tasks）——与阶段十八「首次失败→立即复跑成功」同款环境性形态（低内存沙箱）。
- 产物时间戳 2026-12-20 03:42:17 UTC（**非旧 APK 冒充**——旧 APK 为 03:02，新 APK 32,166,178 字节 vs 旧 32,160,878，+5,300 字节 = R4 新代码真实进入）。

## 9. APK 签名与包信息

| 项 | 实测值 |
|---|---|
| applicationId | `com.zai.adshield.debug`（**Debug 隔离——与正式版 `com.zai.adshield` 并存不覆盖**） |
| versionCode / versionName | `97900` / `2.1.47-ba24d78`（工作树真实版本；git 后缀为 Debug 构建在未打 tag 提交上的正常形态——正式发布才需消后缀，本阶段禁抬版本号） |
| minSdk / targetSdk | 26（Android 8.0）/ 37 |
| 签名 | V2 Signer · `CN=Android Debug` · 证书 SHA-256 `3719fad1058e002dc2c2c8e0dd503dca2873fbd3ca2783a5bf2e2665acf58477`——**≠ 官方证书基线 `05ada6e3…`（CLAUDE.md §5.1）——Debug 与官方签名材料零接触** |
| FileProvider（R5） | `androidx.core.content.FileProvider` · authority `com.zai.adshield.debug.provider`（与 applicationId 匹配 ✓）· `exported=false` · `grantUriPermissions=true` |
| REQUEST_INSTALL_PACKAGES | 在场（§5.6 铁律） |
| **R4 关键类进 dex** | `snapshotInspectAsync` → classes3.dex ✓；`SnapshotNodeInspectRender` → classes17.dex + classes3.dex ✓ |
| **R5 关键方法进 dex** | `snapshotShareAsync` → classes3.dex ✓；`snapshotTreeAsync` → classes3.dex ✓ |
| **H5 资产进 APK** | `assets/www/app.js` 检查器代码 5 处命中 ✓；`assets/www/style.css` `.snap-insp-row` 5 处命中 ✓ |
| APK 结构 | 136 files / 18+ dex（classes.dex 42.9MB 为主） |

## 10. APK SHA256 与构建信息

- **SHA256**：`fefe59beef002957ff06e2cfa9d42c57e9f299c6087114d0f252a2dd23f48f33`
- 文件大小：**32,166,178 字节**（≈30.7 MiB）
- 构建完成时间：**2026-12-20 03:42:17 UTC**
- 构建源码：本阶段工作树（含全部 R4 改动 + 修复后的完整代码，git 可溯源）

## 11. APK 实际交付路径

| 位置 | 路径 | 说明 |
|---|---|---|
| 项目内交付目录 | `/home/z/my-project/Skip-Ad/artifacts/stage19/skip-ad-stage19-r4-inspector-debug.apk` | 用户建议的约定位置；`artifacts/` 不在 .gitignore（但 APK 二进制**不入 Git**——CLAUDE.md §七 diff 禁令；路径在本报告落档可溯源） |
| 构建产物原位 | `skip-ad-v8/gkd-android/build/outputs/apk/gkd/debug/gkd-android-gkd-debug.apk` | Gradle 标准输出位（`build/` 不入库） |
| 用户下载目录 | `/home/z/my-project/download/skip-ad-stage19-r4-inspector-debug.apk` | 沙箱交付通道（用户直接取用） |

三处文件 SHA256 逐字一致（`fefe59be…f33`，实测）。未上传任何不可信位置；APK/签名材料/令牌零外传。

## 12. 尚未解决的问题与风险

1. **REAL_DEVICE_TESTED = BLOCKED**（沙箱无 adb/真机）：R4 检查器真实 ROM 渲染性能、200 节点滚动帧率、真机树=真实画面对应性——见真机清单。
2. R5 真机矩阵（ROM 分享面板 × 接收方读取 × 用户取消）——阶段十八遗留，与本阶段合并待一次真机会话。
3. **Db close-instance 跨类陷阱**：本轮单 JVM 口径 2 失败（隔离绿）——连续三阶段复现，维持既有裁定：生产影响面低，修复须 gkd-db 核心域另案，不顺手改。
4. Compose 死代码树（`SettingsPage.kt` 等）在低内存环境出现 Kotlin back-end 编译内部错误（复跑即过）——R7 处置策略已在路线图（P1），死代码编译脆弱性为其新增论据。
5. E2E 桩 `snapshotImageAsync` 仍为 1×1 像素最小面（图像内容归真机面——阶段十八既有口径）。

## 13. 真机测试清单（用户可直接照做）

独立文件：**`docs/testing/R4-REAL-DEVICE-TEST-CHECKLIST.md`**（12 项逐条：安装启动 → 进快照页 → 开检查器 → 展开折叠节点 → 查看属性 → 空节点异常 → 分享快照（R5）→ 其他应用接收打开 → 删除快照后页面表现 → 返回重进 → 原有订阅规则回归；每项含操作步骤/预期结果/实际结果留空列）+ 附加观察项（滚动帧率/暗色配色/清空后空态）。

## 14. 真机测试阻塞项（REAL_DEVICE_TESTED）

**BLOCKED**——无真实设备。状态口径：
- R4：**IMPLEMENTED · AUTOMATED_TESTED · DEBUG_APK_BUILT · REAL_DEVICE_TESTED=BLOCKED（待用户执行清单）**
- R5：维持阶段十八 **IMPLEMENTED · AUTOMATED_TESTED · Android 编译已验 · REAL_DEVICE_TESTED 缺席**
- Debug APK 构建成功 ≠ Release 完成 ≠ 正式发布 ≠ 真机测试通过。

## 15. Git 提交链与远端核验

- 本阶段分支 `maintenance/stage19-r4-snapshot-inspector`，基点 = `ba24d786a8ad2333006c8848cae5ad9b2a199159`（§1 核实的阶段十八终态——非猜测）。
- 提交策略（对齐阶段十五~十八惯例）：`feat(r4)`（代码+测试+桩+证据）→ `docs(stage19)`（报告+路线图+真机清单）→ 推送 → fetch/ls-remote 逐字核验 → `docs` 回填终值（回填提交 SHA 在 git 历史可查——本节即回填锚点）。
- 提交前：secret-scan 新增零命中（基线 4 项持续可见）；`git status`/`git diff` 逐文件审阅；APK 二进制不入树；main 与父仓库零改动。
- **远端终值核验记录（推送后回填，见文末追加节）**。

---

## 16. 远端终值核验记录（推送后回填）

| 项 | 实测值（2026-12-20 推送后现场命令） |
|---|---|
| 本阶段提交 1（代码+测试+桩+证据） | `2d4dc767`（feat(r4): 快照检查器 9 文件 608 行） |
| 本阶段提交 2（报告+路线图+清单） | `b5c226d77dbb29f3b9a0558fa7cfd9bb613c4d60`（docs(stage19)——**推送时分支 HEAD**） |
| `git ls-remote refs/heads/maintenance/stage19-r4-snapshot-inspector` | `b5c226d77dbb29f3b9a0558fa7cfd9bb613c4d60` —— **与本地 HEAD 逐字相等** |
| `git fetch` 后 origin 引用 | `b5c226d77dbb29f3b9a0558fa7cfd9bb613c4d60`（逐字相等） |
| 树哈希（本地 vs 远端） | `e4aa155b0dc44cb1a5b87120d02efdd34079845e` 两侧相等 |
| 远端树内容核验 | `STAGE19-R4-SNAPSHOT-INSPECTOR-REPORT.md` / `R4-REAL-DEVICE-TEST-CHECKLIST.md` / `GKD-CORE-INTEGRATION-ROADMAP.md` / `SnapshotNodeInspectRender.kt` / `SnapshotNodeInspectRenderTest.kt` / `WebUiBridge.kt` / `app.js` / `style.css` / `stub-bridge.js` / `e2e-r4-inspect-*.png` ×3 —— 全部在远端树（ls-tree 实证） |
| 远端敏感扫描 | 树内敏感模式命中仅历史基线（`scripts/gh-token.mjs` 令牌链辅助脚本——阶段十七/十八树同位置同存在；gkd-selector SelectorToken.kt 为词法 Token 类名误命中非凭据）；token/keystore/.env/hprof **零新增**；APK 二进制不入树 |
| 远端 main | `63d75c888db4103bf9e6b74d56f14cfbae147935` —— 恒未动 |
| 父仓库 /home/z/my-project | 零提交零推送（仅子仓库工作 + download/ 本地 APK 交付物） |

**结论：阶段十九两提交已上远端——REMOTE_VERIFIED**（推送令牌 = 仓库外授权维护凭据 `~/.config/skip-ad/gh-token`，值未打印）。本节为回填提交（其 SHA 在 git 历史可查——报告无法自引用自身 SHA，同阶段十八结构性口径）。
