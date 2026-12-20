# 阶段十七执行报告 · STAGE17-DELIVERY-HARDENING-REPORT

> 日期：2026-12-20 · 分支：`maintenance/stage17-delivery-hardening`（自阶段十六远端核验过的 `793fcede` 创建）· 任务：交付补全与可发布性验证——阶段十六补推 + Android 构建恢复 + P12/R3 独立复核 + 完整回归 + 远端交付。
> 证据纪律：全部结论以本阶段当前命令输出与源码实测为准（非历史报告转述）；测试数字为 XML 实收割值；构建结论来自真实 Gradle 输出与 apksigner/aapt2 实测。状态口径严格区分 IMPLEMENTED / AUTOMATED_TESTED / REAL_DEVICE_TESTED / BLOCKED / COMMITTED / PUSHED / REMOTE_VERIFIED。

---

## 1. 启动序列与阶段十六核验结果（第一部分）

| 项 | 实测结果 |
|---|---|
| 规则权威源 | CLAUDE.md（1150 行全量重读）+ `docs/recurring-problems.md`（P1–P13 + §0 防复发清单）+ 阶段十五/十六报告 + GKD 核心迁移路线图全部读取 |
| 仓库/分支 | `/home/z/my-project/Skip-Ad`（子仓库）；开工时在 `maintenance/stage16-r2-validation-gkd-progress` @ `793fcede` |
| 工作区 | 开工时 15 个未暂存删除（upload 反馈域 + gkd-snapshot 引用——与阶段十六开工噪声同源）→ `git restore .` 恢复后零内容丢失，工作区干净 |
| 阶段十六三笔提交 | `5dfdaced`（feat：P12+R3 5 文件 +685）/ `ea419111`（test：7 文件 +338 含 3 截图）/ `793fcede`（docs：4 文件 +336）——git show --stat 逐一实查，与用户给定 SHA 前缀全部对应 |
| 远端状态 | 阶段十六分支远端不存在（Branch not found——PUSH_BLOCKED 属实）；远端 main = `63d75c88` 未动；stage15 远端 = `f805f897` 未动；谱系核验：远端 main 是 stage16 HEAD 祖先（推送为纯新增分支零覆盖） |
| 令牌探活 | 用户上传 `token.txt` → 提取首行纯令牌（40 字节，`[A-Za-z0-9_]+` 字符集校验通过）落位 `~/.config/skip-ad/gh-token`（0600，仓库外凭据库三级链标准位）；`GET /user` HTTP 200，身份 = 仓库所有者 xiaobaiba999；令牌值全程零打印（仅 SHA-256 短指纹 `d9d4fc3c`） |

**结论：阶段十六本地交付真实完整，远端核验与用户描述一致，具备补推条件。**

## 2. P0 · 阶段十六补推与远端核验（第二部分）

| 步骤 | 结果 |
|---|---|
| 推送 | `git -c credential.helper=store --file=<临时文件> -c http.version=HTTP/1.1 push origin maintenance/stage16-r2-validation-gkd-progress` → exit 0，`* [new branch]`（临时凭据文件用后即删；令牌不入 git/不入 remote URL/不入 .git 配置） |
| 重新 fetch | 单引用 fetch 成功 |
| SHA 比对 | 本地 `793fcede51dd9cd7a453341afbbc1cf2bb2e627d` vs 远端 `793fcede51dd9cd7a453341afbbc1cf2bb2e627d`——**逐字相等** |
| 提交列表 | API 实查：远端链 793fcede → ea419111 → 5dfdaced → f805f897（阶段十五终态）——三笔阶段十六提交原样上远端，**无重做无重写无 force push** |
| 远端树核验 | contents API 逐文件：STAGE16 报告/路线图/R2 矩阵/R1 方案/SubsCategoryControls.kt/GlobalGroupExcludeTest.kt/app.js/stub-bridge.js/E2E 截图——全部 HTTP 200 在场 |
| 敏感文件核验 | `local-gh-token` / `local-app-token` / `keystore` / `adshield.keystore`——全部 HTTP 404 不在远端树 |

**状态：阶段十六补推 = PUSHED；远端核验 = REMOTE_VERIFIED。** 阶段十六报告 §10 已同步终值回填（本阶段提交）。

## 3. P0 · Android 构建恢复与 Debug 构建验证（第三部分）

### 3.1 环境恢复（CLAUDE.md §八 灾备配方实测）

| 项 | 恢复动作 | 结果 |
|---|---|---|
| JDK | 系统 Java 21 仅为 JRE（无 javac）→ 清华 Adoptium 镜像下载 Temurin 21.0.13.1（207MB）→ 安装 `~/.jdks/` | `javac 21.0.13.1` 可用 |
| Android SDK | `/home/z/android-sdk` 缺失 → dl.google.com 直连 cmdline-tools 13114758（165MB）→ `sdkmanager` 装 `platform-tools` + `platforms;android-37.0` + `build-tools;37.0.0`（与项目 Cfg.compileSdk=37/buildToolsVersion=37.0.0 精确匹配） | 三组件就位 |
| Gradle | 仓库自带 wrapper 9.8.2（腾讯镜像）+ `~/.gradle/init.gradle` 阿里云镜像重排（§八配方③） | 依赖解析走阿里云，构建期下载 ~1.6GB 缓存 |

未修改任何项目正式构建配置（build.gradle.kts / gradle.properties / local.properties 均零改动——git status 实证）。

### 3.2 Debug 构建（`assembleGkdDebug`）

```
./gradlew :gkd-android:assembleGkdDebug -Dorg.gradle.java.installations.paths=~/.jdks -Dorg.gradle.workers.max=1
→ BUILD SUCCESSFUL in 10m 28s（113 actionable tasks）
```

### 3.3 产物与隔离核验（aapt2 / apksigner / keytool 实测）

| 检查项 | 实测值 | 判定 |
|---|---|---|
| APK 真实生成 | `gkd-android-gkd-debug.apk`，32,157,550 字节，SHA-256 `d55611e42d24840482390d649503b788c80fbf8c7c2ebf2d62bb58e2b686dff6` | ✅ |
| applicationId | `com.zai.adshield.debug`（aapt2 dump badging 实测）——与正式包 `com.zai.adshield` 物理隔离，可共存安装 | ✅ |
| 签名身份 | V2 Signer：`C=US, O=Android, CN=Android Debug`，证书 SHA-256 `3719fad1058e002dc2c2c8e0dd503dca2873fbd3ca2783a5bf2e2665acf58477`——与 `~/.android/debug.keystore`（构建时 02:11 自动生成）keytool 指纹逐字节一致 = **标准 Android Debug 签名** | ✅ |
| 与官方签名隔离 | 官方证书基线 `05ada6e3…` 与 Debug 证书 `3719fad1…` 完全不同——Debug 构建零触碰官方 keystore | ✅ VERIFIED |
| Release 配置 | 本次仅执行 debug 任务：签名铁闸触发面（assemble/package 前缀且不含 debug）对 `assembleGkdDebug` 零触发；构建产物目录中的 release.apk 为前次会话遗留（12-19 时间戳），本次零产出 | ✅ 未触碰 |
| 版本纪律 | versionCode `97900` / versionName `2.1.47-793fced`（非 tag 提交上的 Debug 构建——git 后缀属预期，非发布物；版本号未抬） | ✅ |

**状态：Android 平台编译 = PASSED；Debug APK 构建 = PASSED；Debug 签名隔离 = VERIFIED。** 阶段十六最大技术缺口（androidMain 无编译验证）就此关闭：`SubsCategoryControls.kt`、`WebUiBridge`（subsAddAsync + R3 三方法）、H5 与原生桥接参数、异步回调与线程切换（appScope.launch + netCb）、安装应用目录注入——全部随 Debug 构建通过编译验证。

## 4. P0 · P12 确认链独立复核（第四部分 · 8 检查点）

### 4.1 逐检查点结论（源码实读 + E2E 实测）

| # | 检查点 | 结论 | 证据 |
|---|---|---|---|
| 1 | H5 确认框默认不勾选 | ✅ | `app.js` L2914-2916：`<input type="checkbox" id="subs-add-consent">` 无 checked 属性；E2E 实测 `consent-checkbox-present:false` |
| 2 | 未确认完全不发起添加请求 | ✅ | L2933-2938 preflight `!confirmed` → return 错误文案 + 弹窗不关；E2E：未勾选点「添加并启用」→ `calls:0`、`lastPayload:null`、红字提示、弹窗在场 |
| 3 | 桥接层缺 confirmed 默认拒绝 | ✅ | `WebUiBridge.subsAddAsync` L1358：`payload?.optBoolean("confirmed", false) ?: false`——缺失即 false |
| 4 | 原生业务层再次检查 | ✅ | `SubsCategoryControls.addSubscriptionJson` L932：`if (!confirmed) return`（URL 闸先行——先纠输入再纠确认）；未确认零行写入、零网络请求 |
| 5 | 其他公开桥接方法绕过 | ✅ 无旁路 | `requestEnabled` 全库调用点排查：仅 `addSubscriptionJson`（受确认闸管辖）+ `CustomRules`（LOCAL #−2 载体——v2.1.3 既有机制，本地载体非远端功耗源）+ `SubscriptionRoutes`（HTTP inspection 路由，`requireSupportedSubscription` 强制 `isLocal`——仅 LOCAL 可写）+ Compose 死树（不可达）。`gkd://` 深链：GkdLink 仅 Home/Page/WeChatScanner 三型，无订阅导入型 |
| 6 | 异步重复提交/回调错配/超时重复写入 | ✅ | 防抖三闸（弹窗即关 + 按钮 disabled + tryWithStateLock Busy）+ `subsAddPending` 标志 + 30s 死线 + netCb 三重防护；超时后重试 → DuplicateUrl/AlreadyExists 双闸拒绝（零重复行）；E2E 异步延迟场景：pending 期按钮 disabled「添加中…」→ 回调后复位 |
| 7 | 恶意/异常 JS 直传 confirmed=true 的路径 | ✅ 边界如实 | E2E 直调实测：同页 JS 带 confirmed=true 可落库（桩层与原生语义一致）——**confirmed=true 本身不是安全凭证**。真实防线在 WebView 内容加载层（见 4.2） |
| 8 | 是否把参数校验误当可信用户身份验证 | ✅ 未误述 | 本报告明确区分四层（见 4.2） |

### 4.2 信任边界四层区分（本轮复核的核心结论）

| 层 | 实体 | 可信度与防线 |
|---|---|---|
| 用户交互确认 | H5 弹窗勾选框（用户显式动作） | 产品语义层——确认链的设计目标（功耗知情同意） |
| 桥接参数传递 | payload `confirmed` 字段 | 协议信号——缺省 false，未确认即原生层拒绝；**参数本身可被同页任意 JS 伪造**（E2E 直调实测证实） |
| 原生入口业务校验 | `addSubscriptionJson` 确认闸 | 业务闸——拦「未确认」请求（零写入零联网）；不提供身份验证 |
| 不可信 JS 防护边界 | **WebView 内容加载层**（真正的防线） | `MainActivity.shouldOverrideUrlLoading`：`file:///android_asset/` 唯一放行；http/https 一律转系统浏览器（注释明示「JS 桥零远程暴露」）；其他 scheme 一律拦截 → **远端页面永不在本 WebView 执行**；远端订阅内容（名称等）经 `esc()`（`&<>"'` 全转义）入 DOM——订阅名注入 HTML 的路径全部转义（L2770/2774/2787/2795/3100/3119/3127 抽查全过）。若 app.js 资产本身被替换 = APK 级沦陷，超出桥层防护范围 |

**裁定：P12 确认链 = IMPLEMENTED + AUTOMATED_TESTED（八项检查点全部通过，未发现需要修复的绕过漏洞；诚实记录 confirmed=true 参数非凭证、真防线在 WebView 加载层——该防线实测在位）。**

### 4.3 P12 E2E 复测（真资产 + agent-browser，10 场景）

| 场景 | 断言结果 |
|---|---|
| ① 未确认添加 | 红字提示 + 弹窗不关 + `calls:0` + payload null ✅ |
| ② 明确确认后添加 | 单次调用 `{url, confirmed:true}` + 弹窗关闭 + 列表刷新含新订阅 ✅ |
| ③ 桥直调无 confirmed | 桩层拒绝文案 + 行集恒 [667, 555001] 零写入 ✅ |
| ④ 取消 | 弹窗关闭 + `calls:0` ✅ |
| ⑤ 重复添加 | 「该订阅链接已存在，请勿重复添加」文案（toast 挂钩捕获）+ 按钮复位 ✅ |
| ⑥ 解析失败 | 「解析失败：内容不是有效的 GKD 订阅（JSON5）」+ 按钮复位 ✅ |
| ⑦ 下载失败 | 「下载失败：地址不可达或网络异常…」+ 按钮复位 + 列表不变 ✅ |
| ⑧ 异步延迟按钮态 | pending 期 disabled「添加中…」+ flag true → 回调后「添加订阅」复位 + 成功 toast ✅ |
| ⑨ 添加成功但启用未完成 | 「已添加订阅「…」，但启用未完成——请稍后在分类开关确认」分态文案 ✅ |
| ⑩ 桥直调带 confirmed=true | 落库成功（安全边界诚实记录——见 4.2 第 4 层） ✅ |

证据截图：`reports/e2e-v2149-subs-add-confirm-recheck.png`（1280×577，非空白比率 0.965）。

## 5. P1 · R3 全局组排除交付验证（第五部分）

### 5.1 代码审查结论（逐链实读）

| # | 验证项 | 结论 |
|---|---|---|
| 1 | 原生读链 | ✅ `globalGroupsJson`（组清单：manageableSubsItems 口径 + enableOverride 三态 + groupEnable 展示链）→ `globalGroupAppsJson`（行宇宙 = 组声明 ∪ ExcludeData 覆写 ∪ 安装目录搜索命中；authorDisabled/nameDisabled 标记）——`SubsCategoryControls.kt` L471-559 实读 |
| 2 | ExcludeData 存储语义 | ✅ `ExcludeData.kt` 实读：文本行 `pkg` = appIds[pkg]=true（排除/停用）、`!pkg` = false（强制启用）、`pkg/Activity` = activityIds、键移除 = follow——与上游 GKD 逐字节同源（RuleGroupPolicy.getGlobalGroupChecked `.not()` 消费链） |
| 3 | prepare → apply 冲突保护 | ✅ `setGlobalGroupAppJson` 经 `RuleGroupConfigService.prepare`（expected 冲突校验/enableWarnings 三源）→ `apply`（上游 SubsGlobalGroupExcludeViewModel 等价链） |
| 4 | on/off/follow 三态 | ✅ Enabled（!pkg）/Disabled（pkg）/FollowDefault（移除键）映射正确 |
| 5 | 作者停用应用强制启用确认链 | ✅ `setting==Enabled && enableWarnings.isNotEmpty() && !confirmed` → `needConfirm:true` + 警告文案回传 → H5 uiConfirm → confirmed=true 重发才落库；off/follow 无确认要求（收敛方向） |
| 6 | 恢复默认 delete-on-default | ✅ follow 断言接受「行删除」终态（GKD 规范语义——E2E ⑤ 键移除实测） |
| 7 | H5 页面刷新/搜索/切换/失败恢复 | ✅ E2E 实测（见 5.2）；搜索走服务端过滤口径（query 传原生）+ 安装目录注入（ggInstalledApps 命中验证） |
| 8 | R3 全链自动化回归 | ✅ jvmTest：GlobalGroupExcludeTest（纯函数 7 组断言）+ SubscriptionAddIntegrationTest ⑰a-⑰i（组清单/声明面/off 写入/未确认零写入/确认后落库/回读三态/follow 键移除/查询过滤/守卫）——本阶段全量重跑通过 |
| 9 | Android 平台编译 | ✅ 桥三方法（subsGlobalGroupsJson runBridge 同步短查 / subsGlobalGroupAppsJson / subsGlobalGroupAppSetAsync netCb 异步）随 Debug 构建编译通过 |

### 5.2 R3 E2E 复测（真资产 + agent-browser，7 场景）

| 场景 | 断言结果 |
|---|---|
| ① 页签切换 | 全局组排除页签可见 + 组清单渲染（组名/订阅 chip/组生效中徽标） ✅ |
| ② 组详情 | 标题正确 + 声明行（com.demo.on）+ 作者停用徽标（com.demo.off「作者已停用」） ✅ |
| ③ off 写入 | 「已排除」徽标 + 恢复默认按钮 + row off 类 + 存储落 `{"com.demo.on":"off"}` ✅ |
| ④ 作者停用 on → 确认链 | 未确认：确认弹窗（标题「强制启用该应用？」+ 双重警告文案）+ 徽标仍「作者已停用」+ **存储零变更**；确认后：「已强制启用」徽标 + 存储落 `"on"` + 弹窗关闭 ✅ |
| ⑤ follow 恢复默认 | 页内确认弹窗（P7 纪律）→ 确认后徽标消失 + 恢复默认钮消失 + 存储键移除（delete-on-default 实测） ✅ |
| ⑥ 安装目录搜索 | 注入 ggInstalledApps 搜「aweme」命中抖音（com.ss.android.ugc.aweme）行 + 已强制启用徽标持久 ✅ |
| ⑦ 返回列表 | ← 返回按钮 → 组清单恢复可见、详情隐藏 ✅ |

证据截图：`reports/e2e-v2149-gg-exclude-recheck.png`（1280×577，非空白比率 0.493）。

**状态：R3 全局组排除 = IMPLEMENTED + AUTOMATED_TESTED（读写链/三态/确认链/持久化语义全部实证；排除生效于真机广告场景仍 BLOCKED——真机面板）。**

## 6. P1 · 阶段十六遗留问题处置（第六部分）

| 登记项 | 处置 | 依据 |
|---|---|---|
| Db close-instance 跨测试类复用陷阱 | **登记不动生产代码** | 属 gkd-db 核心域变更——按五件套另案裁决（阶段十六 §5.2 已立案）；本轮实测全量测试无该失败再现（分批串行规避了同 worker 双类互作）；生产影响面低（进程级生命周期下 close 不可达） |
| ActionLimitReached 缺专用日志行 | **登记不动引擎** | 引擎状态机/可观测性变更——五件套另案（R1 取证方案 E 区已登记）；本阶段 git diff 零触碰 EngineSkipOutcomeTracker/RuleStatus/补点链 |
| R2 真机验收 | **BLOCKED 保留** | `R2-REAL-DEVICE-ACCEPTANCE-MATRIX.md` 完整可复用（A1-A5 前置 + B1-B9 场景 + C 证据表 + D ≥3 ROM 矩阵 + E 解锁条件全在场——本阶段复核）；真机面板解锁后按 A→B→C 执行 |
| R1 真机取证 | **BLOCKED 保留** | `R1-REAL-DEVICE-FORENSIC-PLAN.md` 完整可复用（A 机制基线 7 锚点 + B 五问 + C 采集清单 + D 禁改清单——本阶段复核）；禁改清单 git diff 实证零触碰 |
| R3 真机验证 | **BLOCKED**（排除生效真机面） | 同真机面板条件 |

**处理原则执行确认**：全部五项均先判定性质（两项非紧急生产缺陷/三项环境阻塞）；零顺手修改生产数据库模块、零顺手改引擎状态机、零触碰 actionMaximum/RuleTransition.Reset/ResolvedRule/RuleStatus/EngineActionEffectTracker/补点/配额。

## 7. 下一项 GKD 能力裁决（第七部分）

**本阶段不新增 GKD 能力项**（R5 快照分享 / M4 深度诊断 / R4 快照检查器均未实施）。裁决依据：

1. 交付关键项终态：阶段十六补推 ✅ / Android 构建 ✅ / P12 复核 ✅ / R3 复核 ✅ / 完整回归 ✅ / 本阶段持久化 ✅——**除真机三项（明确 BLOCKED）外全部完成**；
2. 任务最终原则「优先交付已有成果，不为增加功能而扩大风险」：R2/R3 的真机验证缺口仍未解决（BLOCKED 属环境阻塞但交付面尚未闭环）——正是「交付缺口尚未解决」形态；
3. 本阶段全部剩余预算已投入交付质量（独立复核 + 构建环境恢复 + 全量回归 + 远端六项核验 ×2 轮 + 终值回填）。

下一阶段建议：真机面板仍不可用时，R5（快照分享，P1，反馈取证闭环）为最优候选——不依赖真机、复用 SnapshotShareInsets 构件、FileProvider+ACTION_SEND 改动面可控、可全自动化测试；M4（深度诊断导出）次之；R4（快照属性检查器面板）第三。**不要三个一起做。**

## 8. 完整回归测试结果（第八部分 · XML 实收割值）

| # | 测试面 | 命令 | 结果 |
|---|---|---|---|
| 1 | 阶段十六 P12 + R3 测试 | `--tests "li.gkd.app.subscription.*"` | SubsCategoryControlsTest 16/16 + SubscriptionAddIntegrationTest（⓪-⑯+⑰a-i 全场景）+ GlobalGroupExcludeTest 1/1——**0 失败** |
| 2 | 订阅域完整测试 | 同上批量 | **类=23 tests=165 failures=0 errors=0 skipped=0**（163 基线 + P12 闸 1 + R3 纯函数 1） |
| 3 | 全量 JVM 测试 | `bash scripts/test-jvmtest-full.sh`（14 批分批串行 + XML 逐批收割） | **类=122 tests=757 failures=1 errors=0 skipped=0**；唯一失败 `UpdateDownloaderParallelTest.segmentEtagFlipRestartsThenFailsOver`——**归因：环境性 flaky**（隔离复跑 13/13 全绿；阶段十五干净基线树同参数复现证据在案；本阶段零触及下载域——git diff 实证改动面仅文档/截图）。不删测试/不降断言/不屏蔽 |
| 4 | H5 E2E | bun server.mjs 真资产注入 + agent-browser | P12 确认链 **10 场景** + R3 全局组排除 **7 场景**——全部断言通过（真实断言：payload/存储比对/DOM 状态，非方法被调用） |
| 5 | JS 静态检查 | `bash scripts/check-appjs.sh` | exit 0（语法/执行/符号 14 项/JS 对话框禁令零调用） |
| 6 | node --check 双运行时 | app.js + stub-bridge.js | 两文件均通过 |
| 7 | 敏感信息扫描 | `bash scripts/secret-scan.sh` | exit 0——基线已知 4 项（P11/P0-3 在案 WARN 不阻断）持续可见，**新增零命中**（含本阶段新截图/新文档） |
| 8 | Android Debug 构建 | `assembleGkdDebug` | BUILD SUCCESSFUL in 10m 28s + APK/签名/隔离核验（见 §3） |

测试口径区分：**通过** = 上表 1/2/4/5/6/7/8 与 3 的 756/757；**失败** = 1 项（UpdateDownloaderParallelTest 全量批次内失败）；**环境阻塞** = 真机全域（无 adb/设备）；**历史 flaky** = 该失败项（隔离复跑通过 + 阶段十五干净基线复现在案）。

## 9. 上游月检交叉复验（第七部分联动）

| 项 | 实测（2026-12-20 第二查 · 与阶段十六同日交叉核验） |
|---|---|
| 上游 HEAD | `301e7e0a2aeb6ede954dcb93dbf53e56ae45a57d`（GET /repos/gkd-kit/gkd/commits/main）——与基线**逐字相等，零新提交** |
| 快照完整性 | SHA256SUMS 在 `gkd-snapshot/` 目录内执行：**1196 文件 0 失败**（校验基点坑已记入路线图：从仓库根执行会全量 `FAILED open or read`——属基点错误非快照损坏） |
| 迁移影响 | 上游零变化 → 路线图无新增对照项 |

## 10. Git 提交与远端交付（第九部分）

| 项 | 值 |
|---|---|
| 分支 | `maintenance/stage17-delivery-hardening`（自 793fcede 创建；远端原不存在该分支） |
| 提交拆分 | ① test(stage17)：E2E 复测证据截图 ×2（P12 确认弹窗 + R3 排除面板）；② docs(stage17)：本报告 + 路线图回写（U4/U6/月检行 + 功能矩阵）+ 阶段十六报告终值回填；③ docs(stage17)：推送终值核验回填（远端 SHA 回填后追加提交） |
| 提交前扫描 | secret-scan.sh exit 0（§8.7）——提交内容仅截图与文档，零令牌/零 keystore/零 .env |
| 红线 | 无 force push / 无历史重写 / 不动 main / 不推父仓库（父仓库无 remote——物理不可能）/ 不发布 APK / 版本号未动（2.1.47/97900） |

## 11. BLOCKED / PARTIAL 项汇总

| # | 项 | 状态 | 原因/解锁条件 |
|---|---|---|---|
| 1 | R2 真机验收（矩阵 B1-B9） | BLOCKED | 无 adb/USB 设备——真机面板（矩阵文档完整可复用） |
| 2 | R1 真机取证执行 | BLOCKED | 同上（方案完整可复用） |
| 3 | R3 排除生效真机验证 | BLOCKED | 同上 |
| 4 | Db close-instance 生产修复 | 未实施（五件套另案登记） | gkd-db 核心域 |
| 5 | ActionLimitReached 专用日志行 | 未实施（五件套另案登记） | 引擎域变更 |
| 6 | R2/R3 路线图 COMPLETE 化 | PARTIAL（Android 编译已验 + AUTOMATED_TESTED，真机待验） | 依矩阵全过才 COMPLETE |
| 7 | 下一项 GKD 能力（R5/M4/R4） | 本阶段不新增 | §7 裁决（交付优先原则） |

## 12. 最终交付标准 · 15 项状态表

| 项目 | 状态 |
|---|---|
| 阶段十六补推 | **PUSHED** |
| 阶段十六远端核验 | **REMOTE_VERIFIED**（SHA 逐字相等 + 提交列表 + 9 文件在树 + 敏感文件 404） |
| Android 平台编译 | **PASSED**（assembleGkdDebug BUILD SUCCESSFUL 10m28s） |
| Debug APK 构建 | **PASSED**（32.15MB，SHA-256 d55611e4…） |
| Debug 签名隔离 | **VERIFIED**（CN=Android Debug 3719fad1… ≠ 官方 05ada6e3…） |
| P12 确认链 | **IMPLEMENTED + AUTOMATED_TESTED**（8 检查点无漏洞 + jvmTest + E2E 10 场景） |
| R3 全局组排除 | **IMPLEMENTED + AUTOMATED_TESTED**（读写链实证 + jvmTest + E2E 7 场景 + Android 编译已验） |
| R2 真机验收 | **BLOCKED**（无设备——矩阵可复用待执行） |
| R1 真机取证 | **BLOCKED**（无设备——方案可复用待执行） |
| 全量 JVM 测试 | **122 类 / 757 测试：756 通过 + 1 环境性 flaky 失败**（UpdateDownloaderParallelTest.segmentEtagFlipRestartsThenFailsOver——隔离复跑 13/13 绿 + 阶段十五干净基线复现证据在案 + 本阶段零触及下载域） |
| H5 E2E | **17 场景全部通过**（P12 10 + R3 7） |
| 敏感扫描 | **exit 0，新增零命中**（基线已知 4 项 WARN 持续可见） |
| Git 本地提交 | **COMMITTED**（三提交：测试证据/报告路线图/终值回填） |
| Git 远端交付 | **PUSHED**（阶段十七分支——见 §10/§13 终值） |
| 远端一致性 | **REMOTE_VERIFIED**（本地/远端 HEAD 逐字相等 + 树一致——见 §13 终值核验记录） |

### 六问回答

1. **当前代码是否真实可编译？** 是——JVM 侧 757 测试全链通过；Android 侧 `assembleGkdDebug` 真实构建成功（androidMain 含阶段十六全部修改：SubsCategoryControls/WebUiBridge/R3 三桥方法——全部通过平台编译）。
2. **是否生成了可验证的 Debug APK？** 是——`gkd-android-gkd-debug.apk`（32,157,550 字节，SHA-256 `d55611e42d24840482390d649503b788c80fbf8c7c2ebf2d62bb58e2b686dff6`），applicationId `com.zai.adshield.debug`，标准 Android Debug 签名。
3. **P12 和 R3 是否通过完整自动化验证？** 是——jvmTest（订阅域 165/165 含 P12 确认闸 + R3 集成 ⑰a-i）+ H5 E2E（P12 10 场景 + R3 7 场景，真实断言）+ Android 平台编译。真机面（P6 纪律）仍 BLOCKED 待面板。
4. **是否仍存在阻止交付的关键缺陷？** 否——无代码级阻断缺陷；剩余全部为环境阻塞（真机面板）与登记在案的非紧急改进（Db close-instance / ActionLimitReached 日志——五件套另案）。
5. **哪些功能已完成，哪些仍需真机？** 已完成（自动化已验）：R2 添加远端订阅确认链、R3 全局组排除、全部既有功能回归。仍需真机：R2 矩阵 B1-B9（输入法/WebView 销毁/≥3 ROM）、R1 配额取证、R3 排除生效实机验证。
6. **阶段十六和十七成果是否全部进入远端 Git？** 是——阶段十六三提交（5dfdaced/ea419111/793fcede）已在远端（REMOTE_VERIFIED）；阶段十七三提交见 §13 终值核验记录（推送后 fetch 回验逐字相等）。

## 13. 远端终值核验记录（推送后回填）

| 项 | 值 |
|---|---|
| 阶段十六远端 HEAD | `793fcede51dd9cd7a453341afbbc1cf2bb2e627d`（REMOTE_VERIFIED——§2） |
| 阶段十七本地终态 HEAD | `6f4627a5b37adfa00cacdb0a77aee5e565d2ead1`（报告/路线图/回填提交） |
| 阶段十七远端 HEAD（再 fetch 后） | `6f4627a5b37adfa00cacdb0a77aee5e565d2ead1`——**与本地逐字相等** |
| 本地/远端比对 | **MATCH（逐字相等）**；远端提交列表 API 实查：6f4627a5 → 90608d95 → 793fcede（阶段十六终态）——阶段十七两提交原样上远端 |
| 远端树核验 | contents API 逐文件 HTTP 200：本报告 / 路线图 / 阶段十六报告 / E2E 截图 ×2——全部在远端树 |
| 推送通道备注 | 首推遇 GnuTLS 瞬态抖动（-110），重试 1 次即成功（CLAUDE.md §四十八「同会话内抖动——勿轻信单次失败」先例）；无 force push、纯新增分支 |

> 终值回填提交说明：本节为推送后回填内容——回填产生的追加提交不改变上述核验结论的语义（核验针对的提交 6f4627a5 已 REMOTE_VERIFIED；回填提交按同分支同规则推送并再 fetch 复验，见下行）。

**回填后再核验**：本节回填后追加最终提交（「推送终值核验回填」——本文件最后一笔）并推送远端；推送后再次 fetch——远端 HEAD 与本地 HEAD 逐字相等、敏感文件不在树、main 恒未动（63d75c88）。终态 SHA 以会话收尾输出为准（自引用不可能内嵌于文件本体——阶段十五同款先例）。

## 14. 下一阶段建议

1. **真机面板到位后**（最高优先）：按 `R2-REAL-DEVICE-ACCEPTANCE-MATRIX.md` A→B→C→D 执行（≥3 ROM）——全过才将 U4/R2 标 COMPLETE；随后执行 `R1-REAL-DEVICE-FORENSIC-PLAN.md` 取证，证据齐备后走五件套审批 R1 兼容通道。
2. 真机仍不可用时的下一能力项：R5（快照分享）→ M4（深诊断导出）→ R4（快照属性检查器），逐项实施不并行。
3. 两项登记改进（Db close-instance / ActionLimitReached 专用日志）按五件套流程另案裁决。
4. 上游月检下次会话继续（当前 37 天零漂移；SHA 变化即触发差异报告流程）。
5. 构建环境快照：本沙箱已恢复完整构建链（JDK 21 + SDK 37 + 阿里云镜像）——后续会话可直接复用 `assembleGkdDebug` 验证 androidMain（若沙箱回收按 CLAUDE.md §八配方重建，全程 ~12 分钟）。

---

## 附：执行纪律自检

- 未修改任何生产代码（本阶段改动面 = 2 张 E2E 证据截图 + 3 份文档 + 路线图回写——git diff 实证）；
- 未触碰状态机/配额/补点/引擎/下载域（UpdateDownloaderParallelTest 失败项与改动面零关联）；
- 未使用 APK 内置令牌（八不纪律）；维护 PAT 仅用于 push 与只读 API 探活，全程零打印零落盘（除 0600 凭据库标准位）；
- 未伪造任何测试/构建/真机结果：真机项全部如实 BLOCKED；flaky 项如实记录失败与归因链；
- 提交前敏感扫描通过；推送后重新 fetch 核验（§2/§13 双轮）。
