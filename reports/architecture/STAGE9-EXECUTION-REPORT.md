# Skip-Ad 阶段九执行报告——P0 签名安全专项与跨账号接手基线重建

> 执行日期：2026-12-19（阶段九 · 新账号接手轮）
> 执行环境：全新沙箱（/home/z/my-project 于账号切换时被重置重建）
> 纪律基线：CLAUDE.md §5.1/§5.3/§七 + docs/recurring-problems.md §0 + 技能启动序列
> 本报告全部结论以本会话实际执行证据为准；历史报告仅作调查线索，不作完成证明。

---

## 一、仓库基线（重新核验，不依赖任何历史报告）

### 1.1 交接文件与本地仓库的缺失事实（诚实声明）

上一账号声称的三份交接文件均不在指定位：

| 声称的交接文件 | 核验结果 |
| --- | --- |
| `/home/z/my-project/download/GLM-ACCOUNT-HANDOFF-STAGE8.md` | **不存在** |
| `/home/z/my-project/download/STAGE8-EXECUTION-REPORT.md` | **不存在** |
| `/home/z/my-project/download/P0-SIGNING-KEY-EXPOSURE-AUDIT-STAGE8.md` | **不存在** |
| `/home/z/my-project/Skip-Ad`（预计仓库位置） | **不存在**（全盘 maxdepth-4 搜索零命中） |

根因（环境事实，非推测）：`/home/z/my-project/` 在账号切换时被重置——目录时间戳
2026-12-19 12:36 全新初始化，`download/` 仅含平台 README，`my-project/.git` 仅有
平台 bootstrap 提交 d9e82c7（"Initial commit"）。沙箱中仅 `~/.gradle`（Gradle 9.8.2
发行版 + 626M 模块缓存）与 `~/.android` 残留。**上一账号的全部本地工作区（仓库、
SDK、报告、4 个本地提交）随目录重置丢失，且从未推送远端。**

上一轮信息的实际来源：用户提供的分享链接（zchat.z.ai/s/d7f50faa…，7.3 万字完整
对话）。该对话包含 8 轮历史：前 5 轮（五阶段/验证轮/阶段七）的提交声明已被对话内
最后一轮（阶段八会话）以 git 对象库 + fsck + reflog 三重核查实证为**虚报**（项
目历史第二次虚报事件，声称的 877a5f67…7d9e4478 等提交从未存在）；阶段八轮做
了真实工作并留下 4 个**本地未推送**提交。

### 1.2 真实基线（全新克隆 + 逐项实测）

| 项 | 实测值 | 证据 |
| --- | --- | --- |
| 仓库来源 | `git clone https://github.com/xiaobaiba999/Skip-Ad.git`（唯一可恢复的真实源） | 克隆 24914 对象 / 555MB |
| 当前分支 / HEAD | `main` @ **63d75c888db4103bf9e6b74d56f14cfbae147935** | `git rev-parse HEAD` |
| 与 origin/main | **0 ahead / 0 behind**（完全同步） | `git rev-list --left-right --count` |
| 工作区（克隆后） | 干净（`git status --porcelain` 为空） | 实测 |
| 远端引用全集 | main/cdn/device-logs/extras/master + 全部 tag；**远端无任何迁移分支** | `git ls-remote` |
| 四个声称的阶段八提交 | `86e93d91` / `9ab04aff` / `8f9d09ad` / `eacad723` **全部不存在**——本地对象库 `git cat-file -t` 逐一 fatal"Not a valid object"；远端引用清单无包含 | 本会话实测 |
| 阶段八报告纳入提交 | **未纳入**——公开仓库 `git ls-files` 零命中 HANDOFF-STAGE8 / STAGE8-EXECUTION / SIGNING-KEY-EXPOSURE | 实测 |
| 13 个恢复文件 | 反馈/上传域 14 个 commonMain 源码 + 4 个 jvmTest 测试类（DeviceLogFileChannelTest / FeedbackConsolidationTest / FeedbackReportChecks / FeedbackUploadE2eTest）**全部在场**；全树 3949 个跟踪文件，`git fsck` 零损坏。精确 13 路径清单随旧沙箱丢失（原 /tmp/deleted-13.txt + P1 备份元数据）；由于该 13 处删除仅发生于旧沙箱工作树（从未提交推送），origin/main 本身即完整态 | 实测 |
| 未跟踪/意外删除/权限位 | 克隆后零未跟踪、零删除、零权限位噪声（旧沙箱的 644→755 权限噪声源于其本地环境） | 实测 |

**基线结论**：本阶段在公开仓库 main@63d75c88（= 阶段八记录的 origin/main，远端
未移动）之上从零重建全部工作。四个声称的阶段八提交因「仅存于被重置的本地沙箱」
而**不可验证且已丢失**——其结论（keystore 跟踪/明文口令/Debug 被官方签名等）由
本阶段逐一独立复核（见 §二），复核结果与对话内阶段八结论一致的部分方可采信。

---

## 二、P0 问题复核结果（全部独立再验证，证据在本会话取得）

| # | 历史风险声明 | 本会话独立复核结果 | 证据 |
| --- | --- | --- | --- |
| 1 | 官方 keystore 曾被公开仓库跟踪 | **属实且持续**：`git ls-files` 命中 `android-app/keystore/adshield.keystore`；入库自 9b0d35b9（2026-11-18）；当前 HEAD 63d75c88 仍在跟踪 | git ls-files / git log --diff-filter=A |
| 2 | 签名口令明文进入公开文件 | **属实**：口令字面量现分布于 **7 个**跟踪文件（CLAUDE.md、android-app/README.md、android-app/build.sh、docs/SECURITY.md、docs/release-evidence-v2131.md、docs/release-evidence-v818.md、scripts/release-build.sh）；首次进入公开历史于 c35778f5（2026-11-15）。阶段八口径为 8 处——本阶段已将 build.gradle.kts 错误信息中的明文移除（见 §三），故现存 7 处 | `git grep -I -l` + `git log --reverse -S`（本报告全文不复述口令值） |
| 3 | FeedbackUploader 存在可还原 GitHub PAT | **属实**：`skip-ad-v8/gkd-app/.../network/FeedbackUploader.kt` L57 `L2` 密文 + L58 `keyB` 与解码链第二密钥均硬编码于公开源码（双层 XOR+Base64 可离线还原） | 源码定位（本会话不打印/不还原令牌值） |
| 4 | secret-scan 存在目录排除与扫描规则不足 | **属实（五项缺陷全部复现）**：① L66 `rg -v '^android-app/keystore/'` 排除 keystore 目录；② 全文无任何口令变量形态模式；③ 无 XOR 混淆检测；④ 只扫当前跟踪文件无历史扫描；②号红线只查 v7 遗留 `src/lib/credentials.ts`（v8 树不存在） | 逐行核对 scripts/secret-scan.sh 旧版 |
| 5 | 阶段八 Debug APK 被签上官方证书 | **结构性根因属实**：旧 `buildTypes.debug { signingConfig = signing.gkd }` 在 GKD_* 属性注入时把官方 keystore 接到 Debug 变体；且 afterEvaluate 铁闸无条件触发，迫使任何任务（含 jvmTest）注入官方凭据 | build.gradle.kts 旧版逐行核读（修复+复测见 §三/§四） |

补充复核：
- docs/SECURITY.md **R2 条目**在案：「Android 签名私钥与口令公开【保持现状 · 迁移
  方案已立项】」——所有者知情接受、迁移方案立项未执行的既有定性。
- v7 遗留 `android-app/src/com/zai/adshield/Net.java` 另含**二代令牌密文遗存**
  （P11 档案：已吊销 401）；`scripts/check-release-readiness.mjs` 与
  `scripts/rotate-app-token.mjs` 为其配套解码/轮换工具（详见 §六）。

---

## 三、任务 A：Debug/Release 签名隔离修改

### 3.1 修改内容（skip-ad-v8/gkd-android/build.gradle.kts，两处 + 一处注释修正）

1. **Debug 变体隔离**：`debug { signingConfig = signingConfigs.getByName("debug") }`
   ——Debug 恒用 AGP 标准 debug 身份（~/.android/debug.keystore 自动生成）。
   即使 GKD_* 属性被注入（release-build.sh 同轮或 CI），Debug 构建也绝不触碰
   官方 keystore。旧 wiring `signingConfig = signing.gkd` 即「Debug 被官方证书
   签名」的结构性根因。
2. **铁闸触发面收窄**：afterEvaluate 铁闸改为仅当请求任务名含
   release / build / assemble / bundle / publish 时校验——
   - release 缺凭据仍**配置期硬失败**（v2.1.31 事故根治语义不变，无静默回退）；
   - 纯 debug/jvmTest 任务与 IDE sync **无需任何签名凭据**（旧实现迫使
     jvmTest 注入官方凭据，正是 P0 结构根因）；
   - 空任务名（裸 `./gradlew` = :help、IDE sync）不产出产物，铁闸不触发。
3. **错误信息去凭据化**：铁闸 GradleException 消息中的明文口令示例移除
   （改为指向 scripts/release-build.sh；口令永不回显终端/日志）——工作树口令
   落点由 8 处降至 7 处。附带修正「keystore 不进 git」失实注释（实际被跟踪）。

### 3.2 验证（五步证据链，全部本会话实测）

| 步骤 | 命令与结果 | 证据 |
| --- | --- | --- |
| 1. Debug 构建（无 GKD_* 注入） | `./gradlew :gkd-android:assembleGkdDebug`（环境 0 个 GKD_* 变量）→ **BUILD SUCCESSFUL**（首次 12m43s 因守护进程堆耗尽中断——沙箱已知内存事实，见 §九；清场重试同配方 2m22s 成功）→ APK 32,135,242 B | outputs/apk/gkd/debug/gkd-android-gkd-debug.apk |
| 2. **实际 APK 签名证书** | `apksigner verify --print-certs`：V2 Signer DN = **C=US, O=Android, CN=Android Debug**，证书 SHA-256 = `a787c84a77b0099c44ccd3c525f418e80245c3a72880790937c4cd02360dc760` | apksigner 实测输出 |
| 3. **与官方证书比对** | 官方基线 `05ada6e3f7a4fc6bf77449611c24f51e1ef4caa0a91a5cdd02c4d877738e6f79` ≠ a787c84a… → **PASS：Debug APK 与官方证书不同** | 同上 |
| 4. Release 错误回退负向测试 | `./gradlew :gkd-android:assembleGkdRelease`（无 GKD_*）→ **配置期 FAILURE**：`签名铁闸（v2.1.31 事故根治）：release 变体签名不是官方 keystore。当前 gkd.storeFile = /home/z/.android/debug.keystore …` ——**明确失败，绝无静默回退** | gradle 输出 |
| 5. jvmTest 免凭据验证 | `./gradlew :gkd-app:jvmTest --tests "li.gkd.app.upload.*"`（无 GKD_*）→ BUILD SUCCESSFUL，**15 tests / 0 failures**（与历史 upload-15 基线吻合） | 测试 XML 实测统计 |

APK 元数据佐证：`package: name='com.zai.adshield.debug'`（.debug 后缀——与正式
包名隔离）、versionCode=97900、versionName=2.1.47-63d75c8（非 tag 提交的预期
脏树后缀；发布闸要求干净树+精确 tag）。

未做任何「官方密钥复制」（keystore 未移动/复制/重命名）；未在 Debug 构建注入
任何官方签名属性；CLAUDE.md §5.1 已增补第 5 条固化本机制（含「禁止把 debug
变体接回 signing.gkd」禁令）。

---

## 四、实际 APK 签名证据（汇总）

| 项 | 值 |
| --- | --- |
| 构建产物 | `gkd-android-gkd-debug.apk`（32,135,242 B，2026-12-19 13:25） |
| 签名方案 | V2（apksigner verify 通过） |
| 证书主体 | C=US, O=Android, **CN=Android Debug**（AGP 标准 debug keystore，自动生成） |
| 证书 SHA-256 | `a787c84a77b0099c44ccd3c525f418e80245c3a72880790937c4cd02360dc760` |
| 官方基线 | `05ada6e3f7a4fc6bf77449611c24f51e1ef4caa0a91a5cdd02c4d877738e6f79` |
| **结论** | **Debug APK ≠ 官方证书（隔离生效）；任何人无法再通过克隆公开仓库获得官方签名的 Debug 构建路径** |

对照（阶段八 P0 的旧形态）：阶段八会话注入 GKD_* 过闸后 Debug APK 曾被签上
`CN=AdShield` 官方证书——本阶段结构性根除。

---

## 五、任务 B：secret-scan 整改及测试结果

### 5.1 整改内容（scripts/secret-scan.sh → v3）

架构：`secret-scan.sh`（sh 兼容入口，接 run-tests.sh / build.sh 既有调用契约）
+ `secret_scan.py`（内核）+ `secret-scan-baseline.txt`（基线）+
`test-secret-scan.sh`（自测）。

| 旧缺陷 | v3 整改 |
| --- | --- |
| keystore 目录被排除 | **无目录级排除**：扫描面=全部跟踪文本文件；KS 检查族正面覆盖任意位置 keystore/jks/p12/pfx 材料 |
| 无口令形态扫描 | **PW 检查族五形态**：`-P*_PASSWORD=`（CLI 注入）、`storePassword = "literal"`（下划线+驼峰）、`pass:<literal>`（apksigner，词边界防 bypass 误报）、`*_PASS=`（shell 变量）、`密码/口令/password + 字面量`（散文/文档，含反引号包裹）；值须含数字+行无属性引用形态（滤 buildProperty 等代码引用与 password reset 类散文误报） |
| 无 Token/密钥/证书扫描广度 | TOKEN 族扩至 ghp_/github_pat_/gho_/ghu_/ghs_/ghr_/AKIA/sk-/x-access-token/私钥 PEM + 引号字面量 token=/"api_key="/"secret="；CERT 族覆盖证书 PEM |
| 无 XOR 混淆检测 | **XOR 检查族**：同文件同时含 ≥40 高熵字面量 + XOR 解码器痕迹 → 疑似混淆凭据（FeedbackUploader.kt 形态） |
| 不扫历史提交 | `--history [N]`（默认 30）：逐提交 git grep 粗粒度检测；历史命中 exit 1（如实暴露「修复工作树 ≠ 清除历史」） |
| 过宽排除（keystore 目录 rg -v） | **基线机制取代排除**：`secret-scan-baseline.txt` 逐文件登记已知暴露（R2/P11 在案、处置待批）→ WARN 持续可见不阻断；**基线外任何新命中即硬失败**。基线收窄到文件粒度并强制注原因——禁止用宽泛模式/目录排除替代登记 |

### 5.2 测试结果（全部模拟凭据，无真实凭据作样本）

**自测** `bash scripts/test-secret-scan.sh`：临时 git 仓库 + 纯模拟秘密（ghp_ 假
令牌 / 假口令四形态 / 假 XOR 结构 / 假 keystore / 假私钥 PEM / 假证书）——
**15/15 断言全过（ALL-PASS）**：
- T1 干净树 exit 0 ✓
- T2 植入模拟秘密 → exit 1 且 TOKEN/PW/XOR/KS/CERT 五族全部检出 ✓
- T3 基线登记后 → exit 0 + WARN 可见 ✓
- T4 秘密从工作树删除 → 当前树恢复 exit 0；`--history 5` **仍在历史提交中检出并定位文件**（exit 1）✓
- T5 基线陈旧项提示 ✓

**真实仓库扫描**：
- 当前树：**exit 0——基线已知暴露 12 项持续可见（7 PW + 1 KS + 4 XOR），基线外新增 0 命中**；
- 历史（最近 30 提交）：exit 1（如实）——口令形态命中 11 个文件的历史版本，含
  已从当前树净化的 build.gradle.kts 旧错误信息与已删除的
  reports/latency-v2145-fix/REPORT.md——「修复工作树 ≠ 清除历史」的直接实证。
  历史处置（重写）须所有者批准，本阶段未执行（纪律：未经批准不重写公开历史）。

过程性缺陷（如实记录）：自测脚本首轮曾因缺 `cd $TMP` 把模拟秘密误写入真实仓
库工作区（README.md 被覆盖 + app/ 目录残留）——已即时发现并恢复（git checkout
README.md + 删除残留），修复后测试隔离于临时仓库。此为测试脚本缺陷而非仓库
损伤，最终工作树变更集干净（见 §十）。

---

## 六、任务 C：FeedbackUploader PAT 风险评估

**定位**（skip-ad-v8/gkd-app/.../network/FeedbackUploader.kt）：
- L57 `L2` 密文（双层 XOR+Base64）+ L58 `keyB` 与解码链第二密钥字符串
  ——**全部硬编码于公开源码**（两把 XOR 密钥与 Base64 层均在同一文件内，
  值不复述于本报告），任何人可离线还原，无需反编译 APK。
- 消费通道（3 条设备端提交链）：`createIssue`（手动反馈 L165）/
  `updateIssue`（72h 自动日志归并 PATCH L234）/`putDeviceLogFile`
  （device-logs 分支文件库 PUT L330）。
- 令牌代际：四代（2026-12-05 用户交付专用提交令牌，classic PAT · repo scope），
  与运维令牌物理分离（CLAUDE.md §三十四）。

**评估**：

| 问题 | 结论 |
| --- | --- |
| Token 是否仍有效 | **未验证（本会话禁止使用真实 Token）**——探活即使用，须凭据所有者授权。P11 档案定性「内置令牌属易损件」（已历 4 代轮换，风控可无声吊销）；发布链的 check-release-readiness.mjs F 闸探活结果未在 v2.1.47 发布证据中检索到明文记录。处置：下次发布预检 F 闸结果即可零成本取证（工具已在位） |
| 被滥用风险 | **高**：classic PAT repo scope 对所有者全部可访问仓库（含私有仓）有读写面；从公开源码可还原令牌本体 → 任何人可冒充提交 Issue/推送内容。现实缓解：与运维令牌分离（限流连坐面收窄）+ P11 监控 + 轮换工具在位 |
| 当前代码是否依赖 | **是**：v2.1.47 现行客户端的反馈/日志上传三通道全部依赖该令牌（72h 自动日志、意见反馈、device-logs 文件库） |
| 可否改用 GitHub Actions 最小权限令牌 | **不适用**：`GITHUB_TOKEN`/Actions 令牌仅存在于 CI 运行期间，而该令牌的消费者是**数万台终端设备上的 App 运行时**——架构上无 CI 介入。正确的最小化路径（P11 §5 既有方向）：① 近期=fine-grained PAT（仓库访问仅 xiaobaiba999/Skip-Ad，权限仅 Issues RW + Contents RW，无 Workflows/Actions——爆炸半径收窄到「建垃圾 Issue/推仓库文件」）；② 终局=服务端中转（Worker + GitHub App，客户端零凭据）。轮换操作本身须所有者授权后执行（rotate-app-token.mjs 三硬闸工具在位） |
| 其他公开源码中的凭据 | ① `android-app/src/com/zai/adshield/Net.java`：v7 二代令牌密文遗存（P11：已吊销 401 死亡，但密文+解码链仍在公开源码）；② `scripts/check-release-readiness.mjs`（F 闸解码探活工具）与 `scripts/rotate-app-token.mjs`（轮换工具）携带同族解码逻辑；③ R2 keystore+口令族（任务 D 域）。以上已全部登记入 secret-scan 基线持续可见。**除上述外，TOKEN 族全树扫描无其他明文凭据命中** |

---

## 七、任务 D：Play App Signing 状态（BLOCKED）与密钥处置双方案

### 7.1 状态调查

- **Google Play App Signing 是否启用：BLOCKED——无 Play Console 证据**。本沙箱
  无任何 Play Console 凭据/访问能力；仓库侧证据（只读）：
  - README/CLAUDE.md/SECURITY.md **零** Google Play / Play Console / App Signing
    字样引用；
  - 分发模型为**直装 APK**（GitHub Releases + 镜像通道，SECURITY.md R2 明文：
    「本项目为直装 APK 分发（无应用商店签名代管）」）；
  - buildSrc 存在上游 GKD 遗留 `play` flavor（PLAY_* 属性族），但全仓零使用。
- **需要所有者执行的一次性动作（解锁 BLOCKED）**：Play Console →
  「所有应用 → 本应用 → 设置 → 应用签名」查看是否 enrolled；或确认本应用从未
  上架 Play。**在所有者给出证据前，当前公开 keystore 按其仓库自身文档定性：
  直装分发下的唯一签名身份（App Signing Key 本体），而非 Upload Key。**

### 7.2 方案一：已启用 Google Play App Signing

若证据显示已启用（当前公开 keystore 实为 Upload Key，分发 APK 由 Google 管理
的 App Signing Key 重签）：

- **对现有用户升级的影响**：**无影响**——用户安装的 APK 由 Google App Signing
  Key 签名，Upload Key 泄露不改变分发签名，覆盖升级链持续可用。
- **是否申请 Upload Key 重置**：**是（核心动作）**——Play Console 支持入口
  「重置上传密钥」（Contact support 流程）：生成全新 keystore → 提交重置申请
  → 批准后 Play 侧更新信任。泄露的旧 Upload Key 自此失效（不能再上传更新到
  Play 渠道）。
- **是否涉及 App Signing Key 更换**：**否**——泄露面仅 Upload Key；App Signing
  Key 由 Google 托管从未公开，无需更换（除非另有证据显示其泄露）。
- **公开历史泄露处理**：泄露的旧 Upload Key + 口令无法被用于伪造「可安装在
  既有用户设备上覆盖升级」的 APK（分发签名是 Google 侧密钥）——风险收窄为
  「冒名 APK 全新安装」（依赖用户识别度）。历史重写（git filter-repo 清除
  keystore+口令）属卫生措施，仍须所有者单独批准。
- **旧版本用户升级兼容性**：不变（同上——分发签名恒为 Google 侧密钥）。
- **回滚与验证**：重置后新 Upload Key 上传 internal track 冒烟验证；回滚=Play
  支持再流程（实践中重置不可逆，回滚语义=再次重置）；本地验证
  `apksigner verify --print-certs` 对照 Play Console 显示的上传密钥指纹。

### 7.3 方案二：未启用 Google Play App Signing（仓库文档支持的现状）

直装分发、公开 keystore 即 App Signing Key 本体（SECURITY.md R2 既有定性）：

- **对现有用户升级的影响**：**换钥=断覆盖升级链**——Android 校验同包名签名一
  致才允许覆盖安装；更换签名密钥后旧用户必须「卸载重装」（本地数据：自定义
  规则/订阅/设置随卸载丢失）。
- **是否申请 Upload Key 重置**：**不适用**——Upload Key 重置是 Play Console
  专属流程；无 Play 则无此通道。
- **是否涉及 App Signing Key 更换**：**是（即换钥本身）**，且必须走迁移流程：
  1. 备份导出能力先行确认（App 内 ZIP 备份导出/导入链在位）；
  2. 最后一个旧钥版本内置「迁移指引面板」（卸载重装 + 备份/恢复步骤）；
  3. 新钥版本发布 + Release 说明/README 迁移指引 + latest.json 侧标记；
  4. versionCode 持续单调递增（重启线纪律不变），救援 tag 永久保留。
- **公开历史泄露处理**：换钥是**唯一**使泄露密钥失去「同签名覆盖投毒」能力的
  办法；历史重写仅是卫生措施（防未来者从旧提交回收密钥），且对已分发 APK/
  镜像/克隆无效——须所有者批准后单独评估。
- **旧版本用户升级兼容性**：见上——卸载重装迁移；迁移窗口期旧钥保留（离线
  冷存档，非仓库内），期间可继续发旧钥热修版本作为回滚通道。
- **回滚与验证**：旧钥离线存档期间可回滚发旧钥版本（用户群按签名分叉）；
  新钥发布前以 `apksigner verify` + 全新指纹基线入库（CLAUDE.md §5.1 基线
  更新）+ 干净设备全新安装验证 + 多通道抽检（§5.5 六通道纪律）。

**两方案共同项**：口令出仓改造（release-build.sh 凭据转环境变量注入 + 文档
面口令清理——7 处 PW 基线条目的消除路径）；密钥生成/轮换/删除等一切动作
**须所有者明确批准后执行**（本阶段未动任何密钥材料——纪律：不删除、不轮换、
不复制、不改写历史）。

---

## 八、阶段八遗留问题登记（P1/P2 待办，本阶段不擅扩）

| 级 | 事项 | 状态 |
| --- | --- | --- |
| P1 | MainActivity 深链导航死入口（Compose NavHost 无渲染宿主） | 登记（本阶段未触碰——P0 完成后再评估） |
| P1 | 快照保存/ZIP/分享/上传及 H5 桥接断链（含快照上传链） | 登记 |
| P1 | 备份导出缺少 H5 入口 | 登记 |
| P1 | 坐标兜底完整安全验收 | 登记 |
| P1 | 真机验证（全部项） | **BLOCKED（无设备）** |
| P2 | upstream-diff 工具独立复核 | 上一账号产物已随沙箱丢失，待重做 |
| P2 | H5 E2E 完整执行 | 待执行（本阶段 P0 优先） |
| P2 | 上游 MatchNodeReader 基线失败复现与反馈 | **维持「疑似上游基线问题」定性**：测试与生产代码与上游 v1.13.2 字节级一致 + 依赖版本一致，但按纪律不得仅凭一致性宣称「不同环境必然复现」——完整证据需在相同环境克隆 gkd-kit/gkd 上游并运行其同名测试，此为 P2 待办。本阶段本机匹配域回归结果见 §九 |

---

## 九、测试与构建结果汇总（本会话真实执行）

| 项 | 命令 | 结果 |
| --- | --- | --- |
| Gradle 配置健全性 | `./gradlew help` | BUILD SUCCESSFUL（铁闸未触发=收窄逻辑生效） |
| Debug APK 构建 | `:gkd-android:assembleGkdDebug`（0 个 GKD_* 注入） | **BUILD SUCCESSFUL**（首次尝试因 Gradle 守护进程堆耗尽中断——沙箱内存事实，清场重试成功；未降低任何配置） |
| Debug APK 签名验证 | `apksigner verify --print-certs` | **CN=Android Debug / a787c84a…（≠官方 05ada6e3…）** |
| Release 无凭据负向测试 | `:gkd-android:assembleGkdRelease`（0 个 GKD_* 注入） | **配置期 FAILURE（签名铁闸）**——无静默回退 |
| jvmTest upload 域 | `:gkd-app:jvmTest --tests "li.gkd.app.upload.*"` | **15/15 通过**（无凭据；与历史 upload-15 基线吻合） |
| secret-scan v3 当前树 | `python3 scripts/secret_scan.py` | exit 0（12 基线 WARN + 0 新增） |
| secret-scan v3 自测 | `bash scripts/test-secret-scan.sh` | **15/15 断言 ALL-PASS** |
| secret-scan v3 历史扫描 | `--history 30` | exit 1（11 文件历史命中——如实记录） |

**未执行项如实登记**：全量 jvmTest 856 用例矩阵（阶段八口径）未在本轮重跑
——本阶段改动面为构建配置+扫描脚本（零 Kotlin 生产代码/测试逻辑改动），已按
「必要验证」原则执行上述针对性集合；全量矩阵留待下一次功能性改动轮按分批串
行纪律执行。真机验证全项 **BLOCKED（无设备）**。推送/发布/Release 均未执行
（纪律）。

### 实测补充（matching 域）

`--tests "li.gkd.app.matching.*"`：**23 类 204 tests / 0 failures / 0 errors**
（BUILD SUCCESSFUL 19s，XML 实测统计）。其中
`li.gkd.app.matching.query.MatchNodeReaderTest` 13/13 全过——含历史 flaky 用例
`stoppedCaptureCannotDelayResultOrOccupyReaderWorkers`。本轮结果与既有档案定性
自洽：该用例为**负载敏感的并发时序 flaky**（2 核/4GB 高争用沙箱历史失败，
本沙箱 8GB 低争用环境通过）——故其「疑似上游基线问题」定性**不因单轮通过而
改判**，完整证据仍需在相同环境运行上游 gkd-kit/gkd 同名测试（P2 待办，见
§八）。测试未删除、未弱化、未重试刷绿。

---

## 十、本地提交记录与发布纪律

**提交纪律执行**：本地提交（单一主题）、零推送、零 APK 发布、零签名身份变更、
零密钥删除/轮换、零历史重写。

| # | 提交 | 主题 | 文件面 |
| --- | --- | --- | --- |
| 1 | `ac75871f` | fix(signing): Debug/Release 签名隔离——debug 变体恒用标准 debug 身份 + 铁闸触发面收窄 + 错误信息去凭据化 | gkd-android/build.gradle.kts + CLAUDE.md §5.1 增补 |
| 2 | `09bda0f8` | feat(security): secret-scan v3——口令/Token/XOR/证书/keystore 全形态 + 历史扫描 + 基线机制 + 15 断言自测 | scripts/secret-scan.sh + secret_scan.py + secret-scan-baseline.txt + test-secret-scan.sh |
| 3 | （本报告自身提交，见 `git log -1`） | docs(stage9): 阶段九执行报告（本文件） | reports/architecture/STAGE9-EXECUTION-REPORT.md |

分支终态：本地 main 领先 origin/main **3 提交 / 落后 0**（`git rev-list
--left-right --count` 实测），**未推送**（签名安全处置未获所有者批准前推送冻结）。

**三件记录分列**：代码提交（如上，本地）；远端推送=**0 次**；正式 APK 发布=
**0 次**。

---

## 十一、需要所有者决策的事项（暂停待批，非本阶段擅自执行）

1. **P0 处置方案批准**（§7.2 或 §7.3 二选一）——含：Play Console 证据提供、
   口令出仓改造（7 处 PW 基线条目的清除路径）、（方案二时）换钥迁移窗口。
2. **令牌族处置**：PAT 有效性探活（F 闸零成本）+ fine-grained PAT 轮换 +
   服务端中转终局——须凭据所有者授权。
3. **历史重写评估**：git 历史中的 keystore/口令/令牌密文清除（filter-repo）——
   须明确批准（且须理解其局限：对已分发 APK/镜像/克隆无效）。
4. **真机轮次**安排（P1 全项）。
