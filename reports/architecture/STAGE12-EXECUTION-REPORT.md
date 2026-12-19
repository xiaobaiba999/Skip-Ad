# Skip-Ad 阶段十二执行报告——v2.1.48 候选冻结审计与升级兼容性复核

> 执行日期：2026-12-19（阶段十二）
> 纪律基线：CLAUDE.md §5.1（阶段十一出仓版）/§5.3/§六/§七/§十八/§三十六.3/§四十三.3/§五十五.5 + docs/recurring-problems.md §0/P3/P11
> 技能组合：skip-ad-maintainer（启动序列+工作流）+ 仓库 .agents/skills/skip-ad-project（项目规范）
> 本报告全部结论以本会话实际执行证据为准（含对阶段九/十/十一报告的独立复核——发现并修正 3 处阶段十一报告计数不准确）。
> 本报告全文不复述任何口令/令牌/密钥值——凭据只以存在性、长度与单向指纹（SHA-256 前 16 位）表述。

---

## 一、真实 Git 状态与完整提交列表（全部本会话实测）

| 项 | 实测值 | 证据 |
| --- | --- | --- |
| 仓库 / 分支 | /home/z/my-project/Skip-Ad · `main` | git remote -v / git branch |
| 工作区 | 干净（阶段十二每项工作即时提交，porcelain 0 行） | git status |
| HEAD（报告提交） | `1c773bdc…`（本报告自身提交；写作时点 HEAD 为 7503b7ce） | git rev-parse HEAD |
| 本地 vs 远端 | **领先 origin/main 15 提交 / 落后 0**（报告提交 1c773bdc 落地后实测；阶段九 3 + 阶段十 3 + 阶段十一 4 + 阶段十二 5），未推送；`origin/master` 为 v7 旧线远程跟踪分支（勿混淆） | git rev-list --count 双向 |
| 计数自指规约 | **领先数以 `git rev-list --count origin/main..HEAD` 实时输出为唯一权威；本报告任何计数均为时点快照**（报告提交/修正提交自身使计数+1——阶段十一「5 vs 6」「9 vs 10」两轮疑点均系此时间序问题，本规约为其终局预防） | 实测规约 |
| 终态快照（76a50607 时点） | **领先 16 / 落后 0 · v2.1.47..HEAD = 23（7 已推送 + 16 本地）· 阶段十二含修正提交共 6 提交**——终态核验报告另立（reports/architecture/STAGE12-FINAL-STATE-VERIFICATION.md，含 16 提交全哈希/父提交与全部复验证据） | git rev-list 实测（2026-12-19 阶段十二终核） |
| v2.1.47 基线 | tag 指向 `99d716e0`（dist 正式归档提交） | git rev-parse v2.1.47 |
| v2.1.48 候选窗口 | **v2.1.47..HEAD = 22 提交**（报告提交 1c773bdc 时点：7 已推送 origin/main + 15 本地未推送；候选窗口随任何新提交增长——以 git rev-list --count v2.1.47..HEAD 实时值为准） | git rev-list --count v2.1.47..HEAD |

### 阶段九至十二真实提交清单（全哈希，git log --format=fuller 逐一核验，父链连续）

| 阶段 | # | 完整哈希 | 主题 |
| --- | --- | --- | --- |
| 九 | 1 | ac75871f07e0b512abcb21829d7727691c87c123 | fix(signing) Debug/Release 签名隔离 |
| 九 | 2 | 09bda0f885afa9aa837e6004f96a5ffc04b89000 | feat(security) secret-scan v3 |
| 九 | 3 | 62083b543b675b558bb4e00da3a51dcf532b1b0e | docs(stage9) 阶段九报告 |
| 十 | 4 | a6faa3d5eb9c11cd56b7cb6d64576a2fbdc4b4c0 | fix(signing) 铁闸聚合任务封堵 |
| 十 | 5 | 74a1240695ec310e048e6b7bc46d0a01d5ed9b34 | feat(security) secret-scan v3.1 |
| 十 | 6 | dbff324ad6b8c112bab7ed5c861be8ae25c6ce42 | docs(stage10) 阶段十报告 |
| 十一 | 7 | 16beed22347893fd718e145a80b64a1f56ee64a4 | fix(signing) 签名材料出仓治理 |
| 十一 | 8 | 5886b8237c4ccd3c4ef10296cabfe18fb6117a5d | test(fixtures) 镜像链夹具对齐 |
| 十一 | 9 | e3206939e45a1da99e5c908e571e7c2d860dc036 | feat(test) 升级矩阵+全量跑器入库 |
| 十一 | 10 | f78e30cd38303c15aeffa7bde9bdab3fbff6008e | docs(stage11) 阶段十一报告 |
| 阶段十二 | 11 | c4d809895bc4d4d95107fb22493e8d3f8db31409 | docs(stage11-fix) 领先数 9→10 修正 |
| 十二 | 12 | 80f47b0c3c29494135386d57777b4c3ebc9efcec | docs(stage11-fix2) 候选窗口计数修正 |
| 十二 | 13 | 33b8bf4181b4a3520a1d5fd5ac77fd9c6ff1b195 | fix(stage12) 引擎补点边界精确化+矩阵去硬编码 |
| 十二 | 14 | 7503b7ce48b364d6cf2cfea93b7a5897b42ed1af | docs(stage11-fix3) 状态表计数终核 |
| 十二 | 15 | 1c773bdcf96b97c5c5a8ffa6fbda3c15ccaf3d93 | docs(stage12) 阶段十二执行报告（本报告提交） |
| 十二 | 16 | 76a50607f593ed6a75821c005dc949e87e34b80e | docs(stage12-fix) 计数自指规约终核修正 |

（#11–#14/#16 完整哈希由阶段十二终态核验补录并逐个 git rev-parse 实证；16 提交父链连续（每提交父 = 前一提交，#1 父 = origin/main=63d75c88）。）

## 二、阶段十一提交数量疑点的最终结论——**已解决（DONE）**

| 疑点 | 核验结论 |
| --- | --- |
| 声称领先 9 个提交 | **不准确**：阶段十一终态实际领先 **10**（3+3+4——报告 §十 漏计了报告自身提交 f78e30cd）。已修正（c4d80989/7503b7ce：正文 5 处 9→10） |
| 阶段九、十共 6 个提交 | **属实**（全哈希核验，见 §一） |
| 阶段十一 3+1 提交 | **属实**（4 提交全部存在：3 代码/测试 + 1 报告） |
| HEAD 被描述为 e3206939 | **时点正确、终态欠精确**：e3206939 是报告内容写作时点的 HEAD；报告提交落地后实际 HEAD = f78e30cd。已补时点说明 |
| 报告提交哈希未明确列出 | **已补录**：f78e30cd38303c15aeffa7bde9bdab3fbff6008e（git show --stat 实测存在，191 行报告文件） |
| 附带发现 | 阶段十一报告另有 2 处计数不准确：候选窗口写「13 提交」实为 **17**（沿用了 HEAD=dbff324a 时的过时计数）；状态表/剩余任务 3 处「9」。**全部已修正**（c4d80989/80f47b0c/7503b7ce 三提交，共 8 处） |

**定性**：阶段十一的执行工作（出仓治理、测试、升级矩阵）全部真实可复现（本阶段逐项回归全过）；不准确处全部为**报告文字层面的计数时序问题**（报告提交自身使计数+1 的自指难题 + 沿用过时计数），无虚报工程成果。

## 三、v2.1.48 候选内容完整盘点（v2.1.47 → HEAD 全量差异七分类）——**DONE**

| 分类 | 提交 | 文件面 |
| --- | --- | --- |
| **产品功能变更** | **零**（无任何用户可见功能新增/删除/修改——H5 面/Activity 面零改动） | — |
| **引擎行为变更** | 4012fc92 无效点击自愈补点（唯一产品代码改动） | AndroidMatchHost.kt（init 回调注册）+ EngineActionEffectTracker.kt（onRetryNeeded 钩子）+ 测试 |
| **安全修复** | ac75871f（隔离）/ a6faa3d5（铁闸封堵）/ 09bda0f8+74a12406（secret-scan v3/v3.1）/ 16beed22（出仓治理） | build.gradle.kts + 4 扫描脚本 + 基线 + 8 文档 |
| **构建配置变更** | 上述签名面（铁闸指纹化 + 凭据链外置） | build.gradle.kts / release-build.sh / build.sh |
| **测试变更** | 09bda0f8/74a12406（34 断言）/ 5886b823（夹具对齐）/ e3206939（矩阵+跑器）/ 33b8bf41（去硬编码） | 5 脚本 |
| **文档变更** | 62083b54/dbff324a/f78e30cd/22a699c1/63d75c88 + 本阶段 4 修正提交 + SECURITY/CICD/CLAUDE.md | 30+ 文档 |
| **发布脚本变更** | c45b6f51/98cb3347/44a90d68（v2.1.47 收尾 chores，已推送）+ b4f61059（答复脚本） | latest.json/README/脚本 |

## 四、引擎自愈功能审查结果——**DONE（源码级深审查 + 1 项边界发现）**

按用户要求的 8 个审查面逐项源码核验（非仅凭阶段十一报告）：

| 审查面 | 结论（源码锚点） |
| --- | --- |
| AndroidMatchHost | ✓ init 块注册回调（L499-530）：每宿主构造覆盖（新 host 接管，旧回调不残留）；四重闸——Ready 预检 / 点击系动作白名单（click/clickNode/clickCenter）/ appId 一致 / runCatching 吞异常 |
| EngineActionEffectTracker | ✓ 纯内存 object；onActionSuccess 锚点（result.result==true 时才记）+ onObserved（matched/ActionLimitReached/Cooldown 三态观察，L1349-1355） |
| 追踪表容量与清理 | ✓ LinkedHashMap 上限 64 条 LRU 淘汰（`size>=64 → remove(keys.first())`）；onObserved 窗口外（8s）或 Activity 变化自动清除；零 IO 零持久化 |
| 并发安全 | ✓ 全操作 synchronized(this)；回调在锁内调用但本身轻量（scheduleFollowUp 仅入队调度非阻塞）；runCatching 防回调异常污染锁内路径；回调无反向调用 tracker（无死锁面） |
| 状态/配额/冷却校验 | ✓ 双层：回调侧 Ready 预检 + queryAction→queryRules 执行闸（RuleQuery.kt L69 `status != Ready → skip`）；补点走完整正常评估链（byChannel="verify" 仅日志归因，无行为旁路——L1178-1186 实证） |
| 重复点击与误触风险 | ✓ 每窗口至多一次（retryScheduled 门 + 新成功锚点才重开窗口）；自然封顶 = actionMaximum（补点自身烧配额）；功能类（滑动/长按）排除；无放宽匹配（同一规则同一选择器同目标） |
| 不同规则场景兼容 | ✓ 仅点击系触发；appId 漂移即弃；规则/页面切换自动失效（activityId 键） |
| 失败后回退行为 | ✓ scheduleFollowUp 的 owner.isActive 守卫（MatchCoordinator.kt L298——宿主断连静默 no-op）；runCatching 双层；补点失败无副作用（下轮自然事件继续） |

**⚠ 阶段十二新发现（重要边界，已入档）**：`actionMaximum:1` 规则（大麦开屏组形态）无效点击后 `count(1) ≥ maximum(1)` → 状态**立即** ActionLimitReached（RuleStatus.kt L37 状态机实证）→ 补点回调**第一道 Ready 闸即返回——同一开屏内补点不会触发**。即：

- 补点**实际覆盖** = 无效点击后配额未烧尽的规则（actionMaximum≥2 或未设限）——#3119（微信小程序，日志实证规则可二次执行）/ #3120（oopz，两次执行动作成功）形态 ✓ 有效；
- 对 #3084 大麦 actionMaximum:1 形态，同开屏内补点**设计上无法生效**（非强制点击纪律的必然代价）——真机根治路径 = 特权服务触摸优化（v2.1.42 入口已在，答复已引导）；
- 4012fc92 提交信息「#3084 大麦…根治」的引擎层覆盖面表述**偏宽**；内部报告（RULE-FAILURE-REMEDIATION-REPORT.md）原表述基本准确（已补精确化边界注记，33b8bf41）；用户答复脚本口径诚实（「配额和冷却限制照常生效」未夸大）。

**审查测试**：EngineActionEffectTrackerTest 3 新用例（每窗口一次/功能类跳过/节流解耦）真实覆盖三契约；record 域 40/40 本轮复跑全绿（含于全量 751）。

## 五、安全治理回归结果——**DONE（8/8 全过）**

| # | 检查项 | 实测 |
| --- | --- | --- |
| 1 | keystore 只在仓库外 | ✓ git ls-files 零命中 + android-app/keystore/ 目录不存在 + 三副本（~/.config/skip-ad/ 主用 + ~/.local/share/skip-ad-backup/ + 工作区 keystore-official-backup/，均 0600）文件 SHA-256 三等 `734a4c12…`【终态核验补充 2026-12-19：三副本 keytool 证书指纹均 == 官方基线 05ada6e3…6f79；⚠风险在案：工作区备份位于沙箱元仓库 /home/z/my-project（git）范围内且被其跟踪（commit 7d87d97，该元仓库无 remote 零推送）——Skip-Ad 仓库本身零跟踪属实，但「只在仓库外」的表述对工作区副本不完整，详见终态核验报告 §5】 |
| 2 | 构建脚本外部凭据读取 | ✓ release-build.sh 闸3（环境变量 > signing.env）+ build.sh KS_PASS/KS_FILE 同链 |
| 3 | Debug 恒 Debug 签名 | ✓ assembleGkdDebug 无凭据 SUCCESS；apksigner CN=Android Debug `a787c84a…` |
| 4 | Release 必须官方签名 | ✓ 无凭据 assembleGkdRelease 配置期 FAILURE（铁闸） |
| 5 | 内容指纹铁闸有效 | ✓ 铁闸报错实测带双指纹（debug 回退文件 ce491dd5 ≠ 官方 734a4c12 拦截） |
| 6 | 聚合任务新绕过路径 | ✓ assembleGkd 全拦 + **新增 2 向量实测**：--dry-run 形态（配置期闸仍拦）/ 大写伪装 assembleGKD（lowercase 判定仍拦）；词法覆盖面（release/build/assemble/bundle/publish/package 前缀）复核无新洞 |
| 7 | 明文口令/密钥回流 | ✓ 工作树 + download 目录 grep 真值 **0 命中**（口令从 signing.env 读取比对，不回显） |
| 8 | secret-scan 新问题 | ✓ 当前树 exit 0（4 XOR 基线持续可见 + 0 新增）；34 断言自测 ALL-PASS |

**PAT 复核**：维护 PAT（stage10-pat.txt 0600，指纹 `6119c1cd4121eb81` 与阶段十一致未动，本阶段零使用零探活）/ APK 客户端凭据（L2 四代在 FeedbackUploader，基线 WARN 持续可见）分立未混同；**零新 PAT 写入 APK**（本阶段无产品代码改动）；未撤销未轮换；零凭据中转方案**仍未实施**（docs/pat-zero-credential-migration.md「Phase 1/2 未执行」原文核实，无伪完成）。

**Git 历史旧泄露**：`--history 30` exit 1/11 文件、`--history all` exit 1/13 文件（与阶段十一完全一致——历史面未动，重写须所有者单独授权，继续单独登记）。

## 六、全量测试结果（全部本会话真实执行，零旧 XML 复读）

| # | 测试 | 结果 |
| --- | --- | --- |
| 1 | 全量 jvmTest（14 批分批串行，逐批收割聚合） | **751/751 全绿**（120 类 · 0 失败 0 错误 0 跳过） |
| 2 | secret-scan 当前树 | exit 0（4 XOR 基线 + 0 新增） |
| 3 | secret-scan 历史扫描（30 / all） | exit 1 / 11 文件；exit 1 / 13 文件（历史面如实） |
| 4 | test-secret-scan.sh 自测 | **34/34 ALL-PASS** |
| 5 | test_update_manifest.py | **58/58 OK** |
| 6 | test-upgrade-compat.sh（去硬编码版复跑） | **12/12 PASS** |
| 7 | 签名隔离矩阵（6 场景） | 全符合预期（help ✓ / Debug ✓ a787c84a / Release 铁闸拦 / assembleGkd 拦 / dry-run 拦 / 大写伪装拦） |
| 8 | check-version-record.py --expect-version 2.1.47 | 三方一致性 PASS |
| 9 | Release 构建链端到端（临时本地 tag vstage12-verify） | 闸1 干净树 ✓ 闸2 精确 tag ✓ 闸3 凭据链+keytool 预验 ✓ BUILD SUCCESSFUL（3m23s）闸4a/4b ✓（官方证书 05ada6e3 + 版本名无后缀）闸4c 正确拦同码（97900≤97900 预期行为）；临时 tag/产物已清理，dist 零污染 |

（引擎自愈专项 = record 域 40/40 含于全量 751；所有 XML 为本轮新建非历史复读。）

【终态核验补充（2026-12-19）】：①上述测试对应的代码面 = 33b8bf41（15:11:11 提交，末笔非文档提交）——jvmTest 末批 XML 时间戳 15:12:10 在其后，其后的 7503b7ce/1c773bdc/76a50607 三笔均为纯文档提交，代码面零变动；②终态核验会话对全部测试项独立复跑：751/751（120 类 0 失败）、secret-scan 当前树 exit 0（4 XOR 基线零新增）、--history 30→11 文件 / all→13 文件（exit 1 如实）、自测 34/34、清单 58/58、升级矩阵 12/12、隔离铁闸三失败路径（assembleGkdRelease / assembleGkd / 大写 assembleGKD 无凭据）全部拦截、Release 链端到端全形态复现（临时 tag vstage12-verify → 闸 1/2/3 过 → BUILD SUCCESSFUL 3m23s → 闸 4a/4b 过 → 闸 4c 正确拦同码；产物独立验签官方证书 05ada6e3、versionName 2.1.47 无后缀；临时 tag/产物已清理）；③跑器已知形态：批 6（li.gkd.app.network.inspection.*）为空模式——该包仅含辅助函数无 @Test 类，Gradle 报「No tests found」BUILD FAILED，聚合不受影响（751 计数不含任何批 6 贡献）。

## 七、升级兼容性结果——**DONE（12/12 复跑全过）**

升级矩阵 12 项不变量全部复跑通过（37 历史 APK 证书链连续 `05ada6e3` / 包名恒定 / versionCode 单调 97900 顶 / latest.json 四项一致 / 救援 tag 同指 93035721 / 重启阶梯在场 / minSupported=0 / 权限集不变 / DB v20 同版零迁移 / 无破坏性回退 / 存储面冻结 / 三方同基线）。**真机覆盖安装三路径仍 BLOCKED**（无设备/模拟器——见 §九）。

**测试脚本硬编码假设检查（用户专项要求）**：发现并修复 test-upgrade-compat.sh 两处硬编码（最新 APK 路径钉死 v2.1.47 / 权限对比对钉死 2.1.46↔2.1.47）——已改 latest.json versionName 动态派生 + dist 次高码动态选取，**v2.1.48+ 发布后免改脚本即可复用**（33b8bf41）；其余脚本（jvmtest 跑器=包名通配、secret-scan 自测=纯模拟、清单测试=历史夹具测生成器行为）均为版本无关设计 ✓。

## 八、发布链准备情况（只核验零改动——版本号仍 2.1.47、零正式发布物生成）

| 环节 | 就绪状态 |
| --- | --- |
| 版本抬码规则 | ✓ 明确：gkdVersionName 2.1.48 / gkdVersionCode **98000**（百位递增惯例）；三处同步点定位（build.gradle.kts L390/392 + app.js CURRENT_RELEASE L982 + latest.json）——**全部保持 2.1.47 未预改** |
| APK 构建四闸 | ✓ release-build.sh 端到端实测全过（本阶段 §六.9） |
| latest.json / 正文模板 | ✓ 当前态 = v2.1.47 发布完成态（check-version-record PASS）；v2.1.48 发布时按 §5.3 本地预检 + versionCode: 98000 行首元数据行 |
| GitHub Release / Gitee 镜像 / CDN / extras | **BLOCKED**——发布链脚本全部在场（push-cdn-branch.sh / push-extras-branch.sh / push-gitee-mirror.sh / publish 系列），但运维凭据缺失（~/.config/skip-ad/gh-token 与 ~/.gitee-token 均不在场） |
| 更新链抽检 | 发布时动作（六通道 SHA 抽检）——依赖发布物落地后执行 |
| 反馈 Issue 回复 | 答复脚本就绪（reply-issues-rule-fix.mjs #3119/#3120 + 既有 v2146 系列）；执行 **BLOCKED**（无令牌；不谎称已答复） |

## 九、真机验证缺口——**BLOCKED（结构性）**

沙箱无 Android 设备、无 emulator、无 system-images、无 /dev/kvm（ls 实测）。缺口清单（发布前必须由有设备环境补齐并如实记录）：①v2.1.47→v2.1.48 覆盖安装（含数据保留核验）②更早版本→v2.1.48 覆盖安装 ③全新安装 ④核心功能（规则匹配/自动操作/订阅更新）⑤**引擎补点实际效果**（action_no_effect→90s 内同 eventId 二次 action_performed 代理指标，RULE-FAILURE-REMEDIATION-REPORT.md 验收方案在案）⑥无障碍授权延续。静态/自动化验证不得冒充真机验证。

## 十、尚未解决的安全与兼容性风险

| 风险 | 状态 | 阻塞 |
| --- | --- | --- |
| git 历史中的 keystore/口令/L2 令牌密文（历史扫描 13 文件 exit 1） | 在案未动 | 所有者授权历史重写（对已分发物无效的局限在案） |
| APK 内置 L2 四代令牌（P0-3） | 在案 | 所有者授权轮换 + 中转服务资源（方案未实施） |
| classic PAT（repo scope 过宽） | 仓库外 0600 未滥用 | 所有者吊销/换发决策 |
| 同签名冒名面（历史 Tag 带官方签名 APK） | 结构性接受项 | 换钥决策（断链代价在案） |
| 引擎补点对 actionMaximum:1 形态同开屏内不生效 | **已精确入档**（非缺陷——非强制点击纪律的保守面） | 真机根治路径 = 特权服务触摸优化（入口在） |
| 补点真机效果未验证 | BLOCKED | 无设备（§九） |
| v2.1.48 冻结日后追加内容 | 流程约束 | 追加必须重跑升级矩阵 + 全量回归（test-upgrade-compat.sh 已免改可用） |

## 十一、本地提交和远端差异

**领先 origin/main 15 提交 / 落后 0 / 零推送**（报告提交 1c773bdc 时点实测：已推送侧 7（origin/main=63d75c88 含引擎自愈 4012fc92）+ 本地 15（阶段九 3 + 阶段十 3 + 阶段十一 4 + 阶段十二 5）；后续任何本地提交使领先数+1——以 git rev-list 实时输出为唯一权威）。远端推送 0 次 / force push 0 次 / 历史重写 0 次 / APK 发布 0 次 / 凭据变更 0 次。

## 十二、v2.1.48 是否达到候选冻结条件——**已达候选冻结条件（本地可核验面全绿）；发布本身仍未具备（外部依赖未解锁）**

**候选冻结判定（内容集层面）——具备**（发布硬阻塞 5 项中「推送授权」涉及本地 15 提交）：

1. 候选窗口封闭清晰：v2.1.47..HEAD 22 提交（1c773bdc 时点），唯一产品代码改动 = 引擎自愈补点（边界已如实入档），其余全部为安全治理/构建配置/测试/文档/收尾——**改动面与风险面完全可审计**；
2. 全部本地可核验面全绿：751/34/58/12/6 场景隔离矩阵 + Release 链端到端（§六全录）；
3. 升级兼容 12 项不变量复跑全过（v2.1.47→2.1.48 / 更早→2.1.48 / 全新安装三路径静态+自动面）；
4. 无 v2.1.47 用户可感知的破坏面：零功能删除、零权限变化、零 DB 迁移、零存储结构变化、签名证书/包名/versionCode 单调延续；
5. 阶段十一报告计数疑点全部查清修正，历史报告与 Git 对象已一致。

**发布硬阻塞（外部条件，冻结不解决）**：①15 本地提交推送待授权（发布物须包含全部治理成果）②真机验证全项（§九清单）③发布链凭据缺失（gh-token/gitee-token）④F 闸 App 令牌探活（需网络+令牌）⑤v2.1.48 抬码三轮提交本身（属发布阶段动作，本阶段按指令未启动）。

**状态汇总**：仓库核验 DONE · 疑点解决 DONE · 候选盘点 DONE · 引擎审查 DONE（含边界发现入档）· 安全回归 DONE · PAT 复核 DONE · 升级复核 DONE · 全量测试 DONE · 发布准备 DONE（就绪核验）· 真机 BLOCKED · 报告 DONE。

---
*报告完毕。纪律执行：零推送/零发布/零版本号预改/零正式发布物/零凭据变更/零历史重写；每项结论附实测证据；真机与发布链 BLOCKED 如实标注；全篇无凭据原文回显。*
