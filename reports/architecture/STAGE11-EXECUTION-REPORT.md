# Skip-Ad 阶段十一执行报告——v2.1.48 发布前安全治理与升级兼容性准备

> 执行日期：2026-12-19（阶段十一）
> 纪律基线：CLAUDE.md §5.1（阶段十一出仓版）/§5.3/§六/§七/§十八/§二十一/§四十三.3/§五十五.5 + docs/recurring-problems.md §0/P3/P11
> 技能组合：skip-ad-maintainer（启动序列 + 工作流）+ 仓库 .agents/skills/skip-ad-project（项目规范）
> 本报告全部结论以本会话实际执行证据为准；阶段九/十报告仅作线索，关键声明已独立复核。
> 本报告全文不复述任何口令/令牌/密钥值——凭据只以存在性、长度与单向指纹（SHA-256 前 16 位）表述。

---

## 一、当前仓库真实状态（全部本会话实测）

| 项 | 实测值 | 证据 |
| --- | --- | --- |
| 仓库 / 分支 | /home/z/my-project/Skip-Ad · `main` | git remote -v / git branch |
| 工作区 / 暂存区 | 干净（porcelain 0 行） | git status 实测 |
| HEAD | 报告写作时点 `e3206939…`（测试资产提交；报告提交落地后实际 HEAD = `f78e30cd…` 本报告） | git rev-parse HEAD |
| 本地 vs 远端 | **领先 origin/main 10 提交 / 落后 0**（阶段九 3 + 阶段十 3 + 阶段十一 4〔含本报告提交〕），未推送；另一远程跟踪分支 origin/master 为 v7 旧线（`origin/master..HEAD`=628，与 main 无关，勿混淆） | git rev-list --count 双向实测 |
| 阶段十"领先 5 vs 6"矛盾 | **已查明，非矛盾**：报告 §一"5"写于报告提交落地前（3+2 代码提交时点），§十一"6"为含报告提交的终态——对 origin/main 实际领先单调递增 | git rev-list / git merge-base 逐项 |
| 阶段九/十提交真实性 | 6 个提交全哈希逐一核验、父链连续（63d75c88→ac75871f→09bda0f8→62083b54→a6faa3d5→74a12406→dbff324a） | git rev-parse / git log --format=%p |
| 阶段十报告声明复验 | 铁闸聚合封堵代码在场（build.gradle.kts L95-114）；secret-scan v3.1 自测复跑 **34/34 ALL-PASS**；keystore 跟踪/口令 7 处当时在场（本阶段已出仓，见 §三） | 源码阅读 + 复跑实测 |
| v2.1.47 基线 | versionName 2.1.47 / versionCode 97900 / APK SHA-256 `f0c54eca…` / apksigner 证书 == 官方基线 `05ada6e3f7a4fc6bf77449611c24f51e1ef4caa0a91a5cdd02c4d877738e6f79`（CN=AdShield）——build.gradle.kts / latest.json / dist 三方一致 | aapt + apksigner + latest.json 实测 |
| 救援 tag | v7.16.0 / v6.0.1 在场且同指 `93035721`（v8.3.0 发布提交） | git rev-parse |
| 工具链 | SDK build-tools/37.0.0（aapt/apksigner）、keytool 在场；**无 emulator/无 system-images/无 /dev/kvm**（真机/模拟器验证结构性不可行） | ls 实测 |
| 凭据库 | ~/.config/skip-ad/：stage10-pat.txt（0600，sha256 前 16 位 `6119c1cd4121eb81`，与阶段十记录一致未动）+ 本阶段新增 adshield.keystore / signing.env（均 0600）；**运维令牌 gh-token 缺失**（推送/发布链 BLOCKED 在案） | ls / sha256sum |

## 二、官方签名材料治理（用户第三节 9 步顺序执行）——**DONE（工作树面）**

| # | 用户要求 | 实测结果 | 状态 |
| --- | --- | --- | --- |
| 1 | 确认 keystore 真实位置与完整性 | 在库（跟踪态）android-app/keystore/adshield.keystore · 2668B · keytool：PrivateKeyEntry · alias adshield · 证书 SHA-256 == 官方基线 | DONE |
| 2 | 仓库外安全备份 | 主用 `~/.config/skip-ad/adshield.keystore` + 双独立备份 `~/.local/share/skip-ad-backup/`、`<工作区>/keystore-official-backup/`（三处不同父目录，均 0600） | DONE |
| 3 | ≥2 独立副本可读取 | 三份文件 SHA-256 全等 `734a4c12…4f09`（与原件逐字节一致）+ keytool 逐份证书指纹 == 官方基线 | DONE |
| 4 | 实际签名验证证书身份 | 备份副本 apksigner 实签 debug APK → verify --print-certs == `05ada6e3…`（官方身份可真实签名）；仓库外凭据全链 Gradle release 构建产物同指纹 | DONE |
| 5 | 记录官方证书 SHA-256 | `05ada6e3f7a4fc6bf77449611c24f51e1ef4caa0a91a5cdd02c4d877738e6f79`（证书基线，恒为发布闸）+ keystore 文件指纹 `734a4c12fb894b63e1ab07cefc3f6a5d9825c7425a96da46e8c34eb575f44f09`（铁闸内容锚）双双固化于 CLAUDE.md §5.1/§八 | DONE |
| 6 | 仓库外密钥配置可被正式构建安全读取 | release-build.sh 凭据链：环境变量 GKD_* 四键 > `~/.config/skip-ad/signing.env`（0600）→ **端到端实测通过**（临时本地 tag vstage11-verify，绝不推送）：闸1 干净树 ✓ 闸2 精确 tag ✓ 闸3 凭据链 + keytool 身份预验 ✓ → BUILD SUCCESSFUL → 闸4a 版本名无后缀 ✓ 闸4b 证书 == 基线 ✓ 闸4c 正确拦截同码发布（97900≤97900，抬码属 v2.1.48 发布时点动作）；产物走 /tmp 不入 dist，临时 tag 与产物已清理 | DONE |
| 7 | 明文口令移出源码/文档/脚本 | 7 处全部清除（CLAUDE.md/README/build.sh/SECURITY/v2131/v818/release-build.sh）——脚本化替换（口令值不经过终端/工具调用回显），全树 grep 复核**零残留** | DONE |
| 8 | 仓库外配置/环境变量读取 | release-build.sh（GKD_* 环境变量 > signing.env）+ android-app/build.sh（KS_PASS/KS_FILE 同链）+ 构建前 keytool 预验 | DONE |
| 9 | keystore 移出工作树 | `git rm --cached` + 物理移除 + .gitignore 封 `android-app/keystore/`（提交 16beed22） | DONE |
| 10 | Debug/Release 隔离复验 | 见 §二.2 矩阵 | DONE |

### 2. 签名隔离与铁闸实测矩阵（全部本会话构建实测）

| 场景 | 结果 | 证书实测 |
| --- | --- | --- |
| `./gradlew help`（IDE sync 形态，0 凭据） | BUILD SUCCESSFUL | — |
| `:gkd-android:assembleGkdDebug`（0 凭据） | BUILD SUCCESSFUL | CN=Android Debug `a787c84a…` ≠ 官方基线 ✓ |
| `:gkd-android:assembleGkdRelease`（0 凭据） | **配置期 FAILURE（铁闸）**：debug 回退路径 + 文件指纹不符双拦截，报错含凭据链指引、无口令回显 | — |
| `:gkd-android:assembleGkd`（聚合任务，0 凭据） | **FAILURE（铁闸）**——阶段十封堵在指纹版铁闸下保持有效 | — |
| `assembleGkdRelease` + 仓库外凭据（signing.env） | BUILD SUCCESSFUL（3m26s） | **== 官方基线 05ada6e3…** ✓ |

**铁闸升级（本阶段结构性改动）**：锚点由「storeFile 路径相等」升级为「keystore 文件字节 SHA-256 == 官方文件指纹」——仓库外任意路径可用官方钥；**同路径换钥/内容篡改亦拦截**（路径版做不到）；修复了路径版在出仓后必然误伤正常构建的失效面。

### 3. 红线遵守声明

- 未删除唯一有效签名材料（出仓前建立三份已验证副本；git 历史仍含原件可恢复）。
- 未更换官方签名身份（证书 == 官方基线，全部验证通过）。
- 密钥/口令未复制进任何源码/测试/日志/报告（全树 grep 零残留实测）。
- **secret-scan 变绿 ≠ 历史泄露解决**：`--history 30` 仍 exit 1 / 11 文件，`--history all` exit 1 / 13 文件（与阶段十完全一致——历史面未动，重写须所有者单独授权）。
- 工作树移除 ≠ 公开 Git 历史中的泄露消失（历史重写、force push、远端操作均未执行，方案在案待批）。

## 三、PAT 凭据治理（A/B 分立）——**盘点 DONE · 轮换/迁移 BLOCKED（授权/资源）**

| 项 | 结论 | 状态 |
| --- | --- | --- |
| A. 维护人员 PAT | 阶段十交付的 classic PAT 在 `~/.config/skip-ad/stage10-pat.txt`（0600；指纹 `6119c1cd4121eb81`；阶段十只读实测：repo scope、所有者本人、admin/push/pull）。本阶段**零使用、零探活**（无授权需求）；工作树/最近提交 grep 零命中 | DONE（在场性） |
| A. 处置建议 | classic repo scope 权限面过宽（三通道仅需 Issues RW + Contents RW 单仓库）——**建议所有者使用后吊销**并按需换发 fine-grained PAT；**未擅自吊销/轮换**（须所有者操作） | 建议（未执行） |
| B. APK 客户端凭据盘点 | FeedbackUploader.kt L2 四代令牌（双层 XOR+Base64，两把密钥与密文同文件 L58/L111——离线可还原，混淆≠保护）；三通道（createIssue L158 / updateIssue L227 / putDeviceLogFile L324）+ v7 Net.java 遗存 + 两个工具脚本——与阶段十盘点一致，本阶段未触碰 | DONE |
| B. 零凭据迁移 | docs/pat-zero-credential-migration.md（阶段十入库）——**状态如实：方案立项、零实施**（无中转服务资源）；旧版 APK 反馈不断链的过渡期双轨设计在案 | DESIGN-ONLY |
| 临时 PAT 安全处置 | 新 PAT 未写入 APK/Kotlin/Gradle/资源/配置/仓库任何文件；未做任何超授权操作（本阶段零 GitHub API 调用） | DONE |

## 四、v2.1.47 → v2.1.48 升级兼容性专项（十项检查）——**DONE（静态+自动面）· 真机 BLOCKED**

**v2.1.48 候选窗口实况**（v2.1.47 tag → HEAD；阶段十二核验修正：报告写作时点实际 **17 提交**——其中 **7 提交已推送 origin/main**（v2.1.47 收尾 chores c45b6f51/98cb3347/44a90d68/22a699c1 + 引擎自愈 4012fc92 + 答复脚本 b4f61059 + 终报 63d75c88），**10 提交为本地未推送**（阶段九 3 + 阶段十 3 + 阶段十一 4）；原文误写 13 系沿用过时计数）：产品代码差异 = 引擎自愈补点 4012fc92（AndroidMatchHost.kt +27 / EngineActionEffectTracker.kt +32 + 测试 +49）——纯内存有界追踪表（64 条 LRU）+ 既有 verify 通道补点评估（状态/配额/冷却照常校验）；**其余 16 提交均为构建配置/脚本/文档/安全治理，零产品代码**。

| # | 检查项 | 结论 | 证据 |
| --- | --- | --- | --- |
| 1 | 官方签名证书一致 | **一致**——37 个历史 APK（dist + android-app/dist）apksigner 全部 == `05ada6e3…`；新铁闸内容指纹 + 闸4b 证书验签双保险 | U2a 矩阵 |
| 2 | 旧版本直接覆盖安装 | **可**——包名恒定 `com.zai.adshield`（37/37）+ 同证书 + versionCode 单调（97100→97900）→ Android 覆盖安装条件全部成立；v2.1.48 抬码 98000 后同理 | U2a/U1a |
| 3 | 数据目录 / SharedPreferences | **兼容**——同 applicationId（无 .debug 后缀）数据目录不变；App.kt/WebUiBridge.kt prefs 零改动（存储面 diff = 0 文件） | U1f |
| 4 | Room/SQLite 破坏性迁移 | **无**——AppDbVersion=20 两侧同版（v2.1.47 == HEAD）→ 升级零迁移触发；自动迁移链 1→20 完整连续；全库无 fallbackToDestructiveMigration | U1d/U1e |
| 5 | 订阅/规则/配置保留 | **保留**——gkd-db、storage 两面零改动；VendorSplashRules 升级机制（用户改动不覆盖）原样 | U1f |
| 6 | 规则/订阅更新链兼容 | **兼容**——latest.json schemaVersion 1 延续；6 镜像链与 §一 v2.1.44 权威定序逐项一致（本阶段修复了 v2.1.45 起的测试夹具漂移，58/58 全绿）；订阅更新链（667+本地）零改动 | U1b + 清单测试 |
| 7 | 旧用户升级后功能保留 | **保留**——产品增量仅无效点击自愈补点（新增能力，无功能删除）；record 域 jvmTest 40/40 | git diff + 测试 |
| 8 | 网络/反馈/日志接口兼容 | **兼容**——FeedbackUploader 三通道 API 面、ISSUE-SCHEMA v2、device-logs 文件库零改动；upload 域 jvmTest 15/15 | git diff + 测试 |
| 9 | 权限变化 | **无**——AndroidManifest v2.1.47→HEAD diff = 0 行；v2.1.46↔v2.1.47 APK 权限集逐项一致 | U1c |
| 10 | 版本号/DB/配置结构变化 | **无异常**——versionCode 三方同基线 97900（gradle == latest.json == dist 最大）；DB v20；配置结构零变化；v2.1.48 发布时按百位抬码 98000 | U1g |

**升级测试矩阵**（scripts/test-upgrade-compat.sh，本阶段入库交付）：

| 路径 | 覆盖方式 | 结果 |
| --- | --- | --- |
| v2.1.47 → v2.1.48 | 自动化 12 项不变量（签名/包名/单调码/清单四项一致/DB 同版/权限集/存储冻结） | **12/12 PASS** |
| 更早版本 → v2.1.48 | 37 历史全 APK 证书链 + versionCode 全程单调 + 救援 tag + 重启阶梯（Kotlin 5 处 + JS 2 处）+ minSupported=0 | **12/12 PASS** |
| 全新安装 v2.1.48 | 包名/权限集/清单与历史一致（无升级依赖） | PASS（静态） |
| 真机覆盖安装 | 沙箱无设备/无模拟器（无 emulator/system-images/KVM） | **BLOCKED**（如实标注，不得伪称真机验证） |

## 五、自动化测试结果（全部本会话真实执行）

| # | 测试 | 数量/结果 |
| --- | --- | --- |
| 1 | 全量 jvmTest（§四十三.3 分批串行，14 批逐批收割聚合） | **751/751 全绿**（120 类 · 0 失败 0 错误 0 跳过；含已知环境敏感两类本轮通过；发现并永久记录 Gradle 每批清空重写 test-results 的收割坑） |
| 2 | scripts/test-secret-scan.sh | **34/34 ALL-PASS**（纯模拟凭据） |
| 3 | secret_scan.py 当前树 | exit 0：4 条 XOR 基线 WARN（P0-3/P11 在案）+ 0 新增（7 PW+1 KS 基线随出仓清理） |
| 4 | secret_scan.py --history 30 / --history all | exit 1 / 11 文件；exit 1 / 13 文件（历史面与阶段十一致——未动，如实保留） |
| 5 | scripts/test_update_manifest.py | **58/58 OK**（修复 v2.1.45 起镜像链夹具漂移后；该 3 断言存量红经 v2.1.47 worktree 复证非本阶段引入） |
| 6 | scripts/check-version-record.py --expect-version 2.1.47 | 三方一致性 PASS |
| 7 | scripts/test-upgrade-compat.sh | **12/12 PASS**（37 历史 APK） |
| 8 | 签名隔离矩阵（5 场景实测） | 全部符合预期（见 §二.2） |
| 9 | release-build.sh 端到端（临时本地 tag） | 闸1/2/3+构建+闸4a/4b 全过、闸4c 正确拦截同码（预期行为）；临时 tag/产物已清理 |

## 六、真机验证结果

**全部 BLOCKED**：沙箱无 Android 设备、无 emulator、无系统镜像、无 /dev/kvm（结构性不可行）。已执行的均为静态/自动化面验证（如上）。APK 安装、启动、核心功能、覆盖升级的真机验证须在发布前由有设备环境执行并如实记录——**本报告不以此冒充**。

## 七、尚未解决的安全风险

| 风险 | 状态 | 阻塞 |
| --- | --- | --- |
| git 历史中的 keystore/口令/L2 令牌密文（完整克隆可得） | 在案（历史扫描 13 文件 exit 1） | **须所有者单独授权历史重写**（对已分发 APK/镜像/既有克隆无效的局限在案）；方案已备（filter-repo 清单在阶段十报告 §五） |
| APK 内置 L2 四代令牌（P0-3：双层 XOR 可离线还原） | 在案（基线 WARN 持续可见） | 轮换须所有者授权（rotate-app-token.mjs 三硬闸就绪）；零凭据迁移须中转服务资源（方案在案零实施） |
| 阶段十 classic PAT（repo scope 过宽） | 在案（仓库外 0600，零滥用） | 所有者使用后吊销/换 fine-grained（本阶段未获授权操作） |
| 历史 Tag/Release 中的旧 APK 已带官方签名 | 不可撤销（发布红线不 force push） | 结构性接受项（同签名冒名面的根治=换钥，断链代价在案待所有者决策） |

## 八、尚未解决的兼容性风险

| 风险 | 评估 |
| --- | --- |
| v2.1.48 候选窗口后续追加修复 | 本阶段分析的兼容面以当前 HEAD 为准；**冻结日前任何新增产品改动必须重跑 §四矩阵**（test-upgrade-compat.sh 已入库，5 分钟可复验） |
| 真机覆盖升级/新装 | BLOCKED（无设备）——发布前必做项，无法在本环境替代 |
| 无障碍服务跨版本授权延续 | Android 对同签名同包名覆盖安装保留无障碍授权（历史 47 版零失授权记录佐证）；真机复验留待发布前 |

## 九、本地提交列表（完整哈希）

| # | 提交 | 主题 |
| --- | --- | --- |
| 1 | `16beed22347893fd718e145a80b64a1f56ee64a4` | fix(signing) 官方签名材料出仓治理（keystore 出仓+口令 7 处清零+凭据链仓库外化+铁闸内容指纹化） |
| 2 | `5886b8237c4ccd3c4ef10296cabfe18fb6117a5d` | test(fixtures) 镜像链结构断言对齐 v2.1.44 权威定序（存量夹具漂移修复，58/58） |
| 3 | `e3206939e45a1da99e5c908e571e7c2d860dc036` | feat(test) 升级链矩阵 + jvmTest 全量跑器入库 |
| 4 | `f78e30cd38303c15aeffa7bde9bdab3fbff6008e` | docs(stage11) 阶段十一执行报告（本提交；阶段十二核验补录完整哈希） |

（完整哈希已由阶段十二核验补录：2=5886b8237c4c…，3=e3206939e45a…，4=本报告提交 f78e30cd3830…——报告自身哈希在提交前无法预知，阶段十二补录属正常时序。）

## 十、领先远端状态

**领先 origin/main 10 提交 / 落后 0，未推送**（阶段九 3 + 阶段十 3 + 阶段十一 4〔含本报告提交〕；推送冻结纪律延续——建议随 v2.1.48 发布周期一并评估）。远端推送 = 0 次；正式 APK 发布 = 0 次；force push = 0 次；密钥轮换 = 0 次；PAT 吊销 = 0 次。

## 十一、状态汇总（DONE / PARTIAL / BLOCKED / NOT STARTED）

| 交付项 | 状态 |
| --- | --- |
| 1 仓库真实状态核验 | **DONE** |
| 2 代码与安全整改 | **DONE**（签名材料出仓 + 铁闸指纹化 + 夹具修复 + 测试资产入库） |
| 3 官方签名材料治理 | **DONE（工作树面）/ BLOCKED（历史面——授权待批）** |
| 4 PAT 治理 | **DONE（盘点+建议）/ BLOCKED（轮换/迁移——授权与资源）** |
| 5 v2.1.47→2.1.48 兼容分析 | **DONE（静态+自动 12/12）** |
| 6 自动化测试 | **DONE（751+34+58+12+15+40+5 场景构建实测）** |
| 7 真机验证 | **BLOCKED（无设备/无模拟器）** |
| 8 未解决安全风险 | **在案登记（4 项，全部有明确阻塞原因）** |
| 9 未解决兼容风险 | **在案登记（3 项）** |
| 10 提交列表 | **DONE（3+1 提交）** |
| 11 领先远端 | **DONE（领先 10 / 落后 0 / 零推送；阶段十二核验修正）** |
| 12 发布前剩余任务 | **见 §十二** |

## 十二、后续 v2.1.48 发布前剩余任务（按序）

1. **内容冻结决策**：v2.1.48 候选窗口是否追加后续修复（冻结日定，追加必须重跑升级矩阵）。
2. **10 个本地提交的推送授权**（阶段九/十/十一全部成果；推送后 GitHub 侧 CI 全绿核验）。
3. **版本抬码流程**（§六三轮提交）：gkdVersionName 2.1.48 / gkdVersionCode 98000 + app.js CURRENT_RELEASE + latest.json + Release 正文 versionCode 行 → release-build.sh 四闸全过（本阶段已验证链路就绪）。
4. **发布前预检全量**：check-release-readiness.mjs F 闸（App 令牌探活——需网络与授权）+ 本地预检 + secret-scan + 全量 jvmTest。
5. **真机验证**（BLOCKED 项）：v2.1.47 覆盖升 2.1.48 / 更早版本升 2.1.48 / 全新安装三路径实测 + 核心功能（规则匹配/自动操作/订阅更新/数据保留）。
6. **发布链**：GitHub Release + Gitee 镜像 + cdn 孤儿分支 + extras + 六通道抽检（全部依赖运维令牌注入——当前缺失）。
7. **反馈答复**：本轮随版发布项（无效点击自愈补点 #3084/#3119 等）的 Issue 答复（凭据恢复后）。
8. **所有者决策包**（一次批齐）：git 历史重写 / classic PAT 吊销 / L2 令牌 fine-grained 轮换 / 中转服务立项。

---

## 十三、最终结论：是否具备以 v2.1.48 正式发布的条件？

**目前还不具备。** 安全治理与兼容性准备已就绪（签名材料出仓且四重验证、升级链 12/12、测试全绿、构建链端到端验证），但以下事项为发布硬阻塞：

1. **版本发布流程未开始**（本阶段性质=发布前准备）：2.1.48 抬码、三轮提交、tag、Release 链全部 NOT STARTED——属下一阶段任务而非缺陷。
2. **10 个本地提交未推送**：v2.1.48 的内容必须先合并推送，否则发布物无法包含阶段九至十一成果（推送须授权/运维令牌，当前凭据库缺失）。
3. **真机验证全项未做**（无设备——用户第六节质量要求中"APK 安装、启动及核心功能真机验证/旧版本覆盖升级验证"无法在本环境完成，不得以静态验证冒充）。
4. **发布链凭据缺失**：GitHub Release / Gitee / cdn / extras 推送全部 BLOCKED（~/.config/skip-ad/gh-token 不在场）。
5. **F 闸 App 令牌探活未做**（需网络与令牌授权——发布前实测三通道的 P11 铁律）。

解除路径：授权推送 10 提交 → 冻结候选窗口 → 走 §六三轮提交抬码 98000 → release-build.sh 四闸（链路已验证）→ 真机三路径验证 → 凭据注入后走完整发布链。

---
*报告完毕。纪律执行：零推送/零发布/零密钥变更/零 PAT 吊销/零历史重写；每项结论附实测证据；真机 BLOCKED 如实标注；全篇无凭据原文回显。*
