# Skip-Ad 阶段十执行报告——阶段九安全整改独立复核与 APK 分发安全治理

> 执行日期：2026-12-19（阶段十 · 独立复核轮）
> 纪律基线：CLAUDE.md §5.1（含阶段十补丁）/§5.3/§六/§七/§二十一/§三十四 + docs/recurring-problems.md §0/P11
> 技能组合：skip-ad-maintainer（启动序列+工作流）+ 仓库 .agents/skills/skip-ad-project（项目规范）+ testing-setup（测试纪律参考）
> 本报告全部结论以本会话实际执行证据为准；阶段九报告仅作审计对象，不作完成证明。
> 本报告全文不复述任何口令/令牌/密钥值——凭据只以存在性、长度与单向指纹（SHA-256 前 8 位）表述。

---

## 一、当前仓库真实状态（全部本会话实测）

| 项 | 实测值 | 证据 |
| --- | --- | --- |
| 仓库 | /home/z/my-project/Skip-Ad（克隆自 github.com/xiaobaiba999/Skip-Ad，含远端 5 引用 main/cdn/device-logs/extras/master） | git remote -v / git branch -a |
| 分支 / 工作区 | `main`；审计开始时工作树干净（porcelain 0 行） | git status 实测 |
| 阶段九终态 HEAD（审计输入） | `62083b543b675b558bb4e00da3a51dcf532b1b0e`，领先 origin/main 3 提交 / 落后 0 | git rev-parse / rev-list --left-right --count |
| 阶段十终态（本报告轮） | 本地 main 领先 origin/main **5 提交**（阶段九 3 + 阶段十 2 代码提交 + 1 报告提交，见 §十一），**未推送**（推送冻结纪律） | git rev-list --count origin/main..HEAD |
| 克隆完整性 | 完整克隆（无 .git/shallow）；git fsck 零损坏（阶段九实测，本阶段历史全引用扫描无异常佐证） | .git/shallow 检测 / pickaxe 全历史可遍历 |

## 二、阶段九提交审计（重新执行 git 命令核验，不依赖报告自述）

三个提交全部真实存在、父链连续、单主题、内容面与阶段九报告 §十表格一致：

| # | 完整哈希 | 主题 | 文件面（实测 --stat） |
| --- | --- | --- | --- |
| 1 | `ac75871f07e0b512abcb21829d7727691c87c123` | fix(signing) Debug/Release 签名隔离 | CLAUDE.md + skip-ad-v8/gkd-android/build.gradle.kts，2 文件 68+/22- |
| 2 | `09bda0f885afa9aa837e6004f96a5ffc04b89000` | feat(security) secret-scan v3 | 4 文件（secret-scan.sh/secret_scan.py/baseline/test）440+/97- |
| 3 | `62083b543b675b558bb4e00da3a51dcf532b1b0e` | docs(stage9) 阶段九报告 | reports/architecture/STAGE9-EXECUTION-REPORT.md 338 行 |

父链：63d75c88 → ac75871f → 09bda0f8 → 62083b54 ✓（git log --format=%p 逐级核验）。

**阶段九报告其余声明交叉核验**：

| 声明 | 复核结果 |
| --- | --- |
| Debug APK 证书 CN=Android Debug（a787c84a… ≠ 官方 05ada6e3…） | **一致**（本会话重建 Debug APK，apksigner 同指纹） |
| Release 无凭据配置期铁闸失败 | **一致**（本会话复现，见 §三） |
| jvmTest upload 域 15 tests / 0 failures | **一致**（本会话重跑，XML 实测 2+9+4=15 全绿） |
| secret-scan 当前树 exit 0（12 基线 WARN） | **一致**（12 WARN + 0 新增） |
| secret-scan --history 30 exit 1（11 文件） | **一致**（exit 1 / 11 文件） |
| keystore 跟踪 / 口令 7 处 / XOR 4 处 | **一致**（§七逐项复核，7 文件精确吻合） |
| 报告不复述口令 | **属实**（grep 真实口令计数 0） |
| 报告引用自身哈希问题 | **无**（用「见 git log -1」规避，未写无法预知的哈希） |
| BLOCKED 如实标注（Play 调查/真机/PAT 探活） | **属实**（未发现 BLOCKED 写成 COMPLETE） |

**审计定性**：阶段九报告无虚报；其测试与证据全部可复现。但**其修复存在两处真实缺口**（下两节），属设计盲区而非造假——阶段十已实测复现并修复。

## 三、Debug/Release 签名隔离专项审计（含实测 + 缺口发现与修复）

### 3.1 用户七项检查逐项结论

| # | 检查项 | 实测结论 |
| --- | --- | --- |
| 1 | 所有 Build Variant 正确隔离签名 | gkdDebug = 标准 debug 身份（build.gradle.kts debug 块显式 `signingConfigs.getByName("debug")`）；gkdRelease = signing.gkd（官方 keystore，铁闸校验）；play flavor = signing.play（上游遗留，全仓零使用，且铁闸只校验 gkd——play release 在无凭据时同样被铁闸拒绝） |
| 2 | Debug 恒用 Android Debug 签名 | ✓ `./gradlew :gkd-android:assembleGkdDebug`（0 个 GKD_* 变量）BUILD SUCCESSFUL；apksigner：V2、DN=**C=US, O=Android, CN=Android Debug**、SHA-256 `a787c84a77b0099c44ccd3c525f418e80245c3a72880790937c4cd02360dc760` ≠ 官方基线 `05ada6e3…86f79`；包名 `com.zai.adshield.debug`（.debug 后缀隔离）、versionCode 97900 |
| 3 | Release 必须用官方签名配置 | ✓ `assembleGkdRelease`（0 凭据）→ **配置期 FAILURE（签名铁闸）**：`release 变体签名不是官方 keystore … 当前 gkd.storeFile = /home/z/.android/debug.keystore`——明确失败，无静默回退 |
| 4 | Release 缺凭据明确失败 | ✓ 同上；错误信息指向 release-build.sh 正确入口，不含口令回显 |
| 5 | 其他 Gradle 任务绕过签名保护 | **发现并修复 1 处**：`./gradlew :gkd-android:assembleGkd`（flavor 级聚合任务，产出 gkdDebug+gkdRelease 双变体）**绕过铁闸**——BUILD SUCCESSFUL 且产出 `gkd-android-gkd-release.apk`，apksigner 实测 **CN=Android Debug（a787c84a…）**= v2.1.31 事故形态（release 变体静默回退 debug 签名）。根因两重：①任务名不含 release/build/bundle/publish 任一关键词；②任务名带模块路径前缀（`:gkd-android:assembleGkd`）使前缀类判定失效。修复见 3.2 |
| 6 | IDE Sync / jvmTest / 普通 Debug 构建无需官方凭据 | ✓ `./gradlew help`（IDE sync 形态）BUILD SUCCESSFUL；`:gkd-app:jvmTest --tests "li.gkd.app.upload.*"` 无凭据 15/15 通过；assembleGkdDebug 无凭据成功（上行 2） |
| 7 | 错误配置致 Debug 意外用官方密钥 | ✓ 无（Debug 恒 debug 身份；未复制/移动/重命名任何官方密钥材料；Debug 构建零 GKD_* 注入） |

### 3.2 缺口修复（提交 `a6faa3d5`，可逆纯配置收紧）

铁闸判定补两规则：①任务名先剥离模块路径前缀（`it.substringAfterLast(':')`）；②`assemble`/`package` 前缀且不含 `debug` = release-producing（聚合任务产出 release 变体即须过闸）。**修复后全矩阵复验**：

| 任务 | 修复前 | 修复后 |
| --- | --- | --- |
| `:gkd-android:assembleGkd` | **BUILD SUCCESSFUL（绕过，debug 签 release APK）** | **FAILURE 铁闸** ✓ |
| 裸 `assembleGkd`（-p 形态） | 同上 | FAILURE 铁闸 ✓ |
| `:gkd-android:assembleGkdDebug` | SUCCESS | SUCCESS ✓（不受影响） |
| `:gkd-android:assembleGkdRelease` | FAILURE 铁闸 | FAILURE 铁闸 ✓（语义不变） |
| `./gradlew help` | SUCCESS | SUCCESS ✓ |

CLAUDE.md §5.1 第 5 条已同步固化此补丁与禁令（含「任何产出 release 变体的调用（含聚合任务）都必须过闸」）。

## 四、secret-scan v3 专项审计（用户九问逐项 + 绕过测试）

测试载体：`scripts/test-secret-scan.sh`（临时 git 仓库 + **纯模拟凭据**——ghp_ 假令牌/四形态假口令/假 XOR 结构/假 keystore/假 PEM，全程无真实凭据作样本）。阶段九版 15 断言；阶段十扩至 **34 断言（ALL-PASS 实测）**。

| # | 用户问题 | v3（阶段九版）实测 | v3.1（阶段十强化后）实测 |
| --- | --- | --- | --- |
| 1 | 基线是否文件粒度豁免 | ✓ key=(检查族,文件路径) 二元组，无目录/模式豁免 | ✓ 保持 + 升级为「文件粒度+值指纹」 |
| 2 | 已登记文件新增第二个秘密 | **盲区实锤**：同文件同族新秘密命中同一 key → WARN 豁免，exit 0（T6d 断言固化此行为） | **检出**：基线第 4 字段=值指纹集合，新值指纹 → 硬失败 exit 1（T6b/c） |
| 3 | 修改已有秘密后能否发现 | **盲区**（同 key 豁免，值变化不可见） | **检出**：指纹变化 → exit 1（T7） |
| 4 | 秘密移动到新文件 | ✓ 新路径=基线外新命中 → exit 1（T8a/b） | ✓ 保持 |
| 5 | 改名/删除/复制绕过 | 改名=新路径检出 ✓；删除=「基线条目已无命中（可清理）」提示 ✓（T5）；复制=新副本检出 ✓（T8c/d） | ✓ 保持 |
| 5b | **二进制后缀伪装**（阶段十新测） | **盲区实锤**：秘密改名为 `.apk` 后缀的纯文本文件 → 被 BINARY_SUFFIXES 跳过 | **封堵**：以内容 `\x00` 判定真二进制（前 8KB 探测、大文件不全读），纯文本照扫 → exit 1（T9） |
| 6 | 扫描器自身排除是否过宽 | ✓ SELF_EXCLUDE=3 个精确路径（扫描器/入口/自测夹具），非模式排除；**实测复核**：.agents/skills/testing-setup/SKILL.md 的口令形态命中（无数字散文误报源）被「值含数字」过滤正确滤除且**不含真实口令**（grep 真值计数 0） | ✓ 保持 |
| 7 | 历史是否覆盖完整 Git 历史 | **缺口实锤**：仅 HEAD 线性最近 N（默认 30）提交，3784 总提交中覆盖 0.8% | **修复**：`--history all` = `git log --all -G` pickaxe 全引用（分支+Tag+已删除文件），实测 **3784 提交 9.1s**（T11：旁支提交秘密在 `--history 10` 不可见、在 `all` 可见） |
| 8 | 分支/Tag/删除文件历史 | 不可达（见 7） | ✓ 全引用覆盖；实测新发现：**已删除文件** `android/app/src/main/java/com/skipad/guard/SensitiveSceneGuard.java` 历史 3 提交命中 + 根 README.md 历史引入点（`--history 30` 的 11 文件之外） |
| 9 | 浅克隆明确提示 | **缺口**：无任何提示 | **修复**：`.git/shallow` 检测 → 显式警告「历史扫描范围仅覆盖浅化边界内可见提交」（T10；本仓库为完整克隆不受影响） |

**纪律遵守声明**：未删除任何真实风险记录——12 条基线 WARN 全部持续可见；历史命中清单如实 exit 1；基线指纹化（`--add-fingerprints`）只补既有条目、**绝不新增豁免**（7 条 PW 条目补充同一口令指纹 `bb81e748`，行为零变化——当前树扫描仍 12 WARN + 0 新增 + exit 0）。

## 五、完整历史扫描范围及限制（阶段十实测）

| 模式 | 范围 | 结果 | 耗时 |
| --- | --- | --- | --- |
| `--history 30` | HEAD 线性最近 30 提交（阶段九口径） | exit 1，11 文件命中 | ~数秒 |
| `--history all` | **全引用 3784 提交**（本地分支+Tag 可达全部 + 已删除文件 + 旁支） | exit 1，**13 文件**命中（新增：根 README.md 历史引入点、已删除的 SensitiveSceneGuard.java） | **9.1s**（pickaxe；逐提交遍历实测 >300s 超时，故弃用） |

**限制（如实）**：①pickaxe 语义 = 秘密的引入/移除/变更点（「共 N 个」计变更提交数，非持续存在提交数——与阶段九逐提交口径的数字不可直接比大小，但覆盖面严格更大）；②浅克隆环境仍受浅化边界限制（有显式警告）；③历史泄露处置（git filter-repo 重写）**未执行**——须所有者批准（对已分发 APK/镜像/克隆无效的局限在阶段九报告 §十一.3 已明确）。

## 六、PAT 三个调用通道权限与迁移分析

### 6.1 三通道 API 面与最小权限映射（源码逐行核验）

| 通道 | 源码位置 | API 调用链 | classic PAT 现状 | fine-grained 最小权限 |
| --- | --- | --- | --- | --- |
| createIssue（手动反馈） | FeedbackUploader.kt L158 | POST /repos/xiaobaiba999/Skip-Ad/issues（Bearer token） | repo scope（过宽） | **Issues: RW**（仅本仓库） |
| updateIssue（72h 自动日志归并） | L227 | GET /repos/…/issues/{n}（lookupIssue L440）→ PATCH /repos/…/issues/{n} | 同上 | **Issues: RW** |
| putDeviceLogFile（device-logs 文件库） | L324 | GET /git/ref/heads/device-logs + GET /git/ref/heads/main + POST /git/refs（ensureDeviceLogsBranch L387，首次建分支）→ GET /contents/{path}?ref= + PUT /contents/{path} | 同上 | **Contents: RW**（涵盖文件读写与分支 ref 创建） |

**结论**：三通道合计仅需 **Issues RW + Contents RW**、限 xiaobaiba999/Skip-Ad 单仓库——classic repo scope 的权限面（所有者全部仓库含私有仓读写）远超必需。

### 6.2 硬编码 PAT 位置盘点（全部公开仓库在案）

| # | 位置 | 形态 | 状态 |
| --- | --- | --- | --- |
| 1 | skip-ad-v8/gkd-app/.../network/FeedbackUploader.kt L57/L58/L111 | 四代令牌：L2 双层 XOR+Base64 密文 + keyB + 第二密钥（**两把密钥与密文同文件**——离线可还原，混淆不构成保护） | 现行构建面消费（v2.1.47 客户端三通道） |
| 2 | android-app/src/com/zai/adshield/Net.java | v7 二代令牌密文遗存 | 已吊销（401 死亡）；不参与 v8 构建 |
| 3 | scripts/check-release-readiness.mjs | F 闸探活工具（解码链同族） | 发布预检面 |
| 4 | scripts/rotate-app-token.mjs | 轮换三硬闸工具（encodeL2/decodeL2 互逆） | 轮换面 |
| — | 历史版本 | 四代轮换史（v7.15.0→v7.15.3→v2.1.9→v2.1.10，P11 档案） | 前三代死亡/废弃 |

### 6.3 用户交付新 PAT 的验证（授权范围内：只读，零写操作）

| 项 | 实测 |
| --- | --- |
| 交付形态 | token.txt 上传件（651B，含 41 字符 `ghp_` classic PAT + 说明文字） |
| 安全隔离 | 已复制至 `~/.config/skip-ad/stage10-pat.txt`（**仓库外**，0600）；sha256 前 16 位 `6119c1cd4121eb81`（单向指纹，非凭据）；**仓库工作树与最近 200 提交 grep 该值零命中**（未入库） |
| 有效性 | GET /user → 200，login=xiaobaiba999（所有者本人）；GET /repos/xiaobaiba999/Skip-Ad → 200，perms admin/push/pull 全 true；X-OAuth-Scopes: **repo**；限流余量 4979/5000 |
| 验证边界 | **只读**（GET /user、GET /repos），未 POST/PUT 任何资源、未打印 Token 原文/完整环境变量/Authorization 头 |
| 定性 | classic repo scope = **权限过宽**（三通道仅需 Issues RW+Contents RW 单仓库）；建议 Phase 0 轮换为 fine-grained PAT（须所有者生成并授权——本阶段未轮换） |

### 6.4 客户端零凭据迁移方案

完整方案已入库：**docs/pat-zero-credential-migration.md**（新文档，本阶段交付）。要点：APK（零凭据）→ 反馈中转服务（边缘函数：schema 校验/双键限流/二次脱敏/滥用防护/失败降级到既有 fallbackUrl 浏览器预填链）→ GitHub App installation token（1h 短期，服务端持有）→ GitHub 仓库。覆盖用户要求的全部七要素：服务器成本（免费档 100k req/天足够现量）、身份校验（8 位设备号哈希+IP 双键）、请求限流、恶意请求防护、日志脱敏（中转侧二次脱敏——不信任客户端）、故障处理、**旧版本兼容**（过渡期双轨：旧 APK 直连不中断，旧 PAT 吊销须待存量流量衰减 + F 闸探活双前置；401 后走人工兜底，绝不静默失效）。**状态：方案立项未实施——本沙箱无任何中转服务资源，不存在「已完成的伪迁移」**（用户第 13 条红线合规）。

## 七、官方签名密钥风险与保护方案（APK 直发模式定案下）

| # | 项 | 实测结论 |
| --- | --- | --- |
| 1 | keystore 跟踪状态 | `android-app/keystore/adshield.keystore` **被 git 跟踪**（入库 9b0d35b9，2026-11-18；--diff-filter=A 实测）——完整克隆即得官方签名私钥 |
| 2 | 口令暴露位置 | 独立复核与阶段九口径**精确一致：7 个跟踪文件**（CLAUDE.md/android-app README/build.sh/docs/SECURITY.md/v2131.md/v818.md/release-build.sh——git grep 真值全列表实测吻合；.agents/skills/testing-setup/SKILL.md 命中为无数字散文形态且不含真值）。**基线已指纹化**（7 条目→同一指纹 bb81e748），此后任一文件口令被篡改/替换 → 扫描硬失败 |
| 3 | 实际用途与构建配置 | 唯一 release 签名身份（build.gradle.kts 铁闸校验 storeFile == 此 keystore）；release-build.sh 四闸注入；证书 CN=AdShield，SHA-256 == 官方基线 05ada6e3…（keytool 实测） |
| 4 | 保存/隔离/备份/恢复方案（待所有者批） | ①口令出仓：7 处文档面清除 + release-build.sh 改环境变量注入（工作树可先行，历史面须重写批准）；②keystore 出仓：仓库移除 + 离线冷存（3-2-1 备份：本地+外置介质+云加密档；恢复=口令保护的密钥库文件本身可备份，恢复后证书不变——**口令轮换（keytool -storepasswd）不改变证书身份，不影响升级链**，可作为低成本加固项单独评估）；③仓库隔离到 gitee 私仓镜像或发布通道签名脱离 git——均须所有者决策 |
| 5 | 签名兼容性（升级链） | **实测通过**：官方 keystore 证书 == 官方基线 == 历史全部抽查正式 APK（v7.15.14 / v8.0.9 / v2.1.25 / v2.1.45 / v2.1.46 / v2.1.47 六版本 apksigner 逐一 == 05ada6e3…）——**用当前 keystore 构建的新版与全部存量用户签名兼容，可覆盖升级** |
| 6 | 未越权 | 未删除/替换/轮换官方密钥；未重写历史；未移动/复制 keystore（零密钥材料操作） |

## 八、APK 直接分发模式下的升级链安全分析（用户定案合规）

**定案输入**（本阶段用户指令）：只 APK 直发、不用 Play/Play Console、不再安排 Play App Signing/Upload Key 任务、正式 APK 恒用官方签名身份、Debug 恒 Android Debug 签名、不擅换官方密钥、方案须考虑长期升级兼容。→ 阶段九任务 D 的「Play App Signing 状态调查（BLOCKED）」按此定案**正式关闭**，改由本节升级链分析接替。

1. **升级链唯一锚点 = 05ada6e3 证书**：Android 覆盖安装判定 = 同包名同证书；六版本历史 APK 实测同指纹（§七.5）——链路完整性当前成立。
2. **威胁模型（公开密钥的结构性风险）**：官方 keystore+口令自 2026-11-18 起随公开仓库分发——任何人可构建「官方签名、同包名」的 APK（冒名发布面）。缓解（非根治）：客户端更新链 SHA-256 完整性闸（毒清单同代缓存锁定局限已有 §5.5 事故档案）、下载通道信誉、v2.1.43b 清单声明优先；**根治 = 换钥（断链代价：全体用户卸载重装）→ 所有者决策，本阶段未动**。备份导出能力（App 内 ZIP 备份链）+ 迁移指引面板为换钥前置件（阶段九 §7.3 方案在案，继续待批）。
3. **内部构建事故防线（本阶段补全闭环）**：错签（v8.1.8/v2.1.31 两代事故）防线 = 唯一发布入口四闸 + 构建期铁闸；阶段十修复聚合任务绕过后，「任何产出 release 变体的调用必过闸」成立——**内部事故面（错签/Debug 被官方签）与外部冒名面（密钥公开）分层治理**。
4. **长期版本升级兼容**：versionCode 单调递增永不重启（97700→97900 实测延续）+ 救援 tag 永久保留 + 六通道分发一致性纪律（§5.5）+ 同名禁止替换字节——全部继续有效，未做任何破坏性变更。

## 九、实际修改文件清单（全部本地提交，零推送）

| 文件 | 变更 | 提交 |
| --- | --- | --- |
| skip-ad-v8/gkd-android/build.gradle.kts | 铁闸聚合任务封堵（判定两规则 + 注释） | a6faa3d5 |
| CLAUDE.md | §5.1 第 5 条固化阶段十补丁与禁令 | a6faa3d5 |
| scripts/secret_scan.py | v3.1：值指纹机制/二进制后缀封堵/--history all pickaxe/浅克隆警告/--add-fingerprints | 74a12406 |
| scripts/secret-scan.sh | 入口注释 v3.1 能力与用法 | 74a12406 |
| scripts/test-secret-scan.sh | 15→34 断言（T6-T11 六组绕过测试） | 74a12406 |
| scripts/secret-scan-baseline.txt | 7 条 PW 基线指纹化（bb81e748，值不回显） | 74a12406 |
| docs/pat-zero-credential-migration.md | 新增：PAT 零凭据迁移方案（Phase 0-3 + 七要素） | 本报告轮 |
| reports/architecture/STAGE10-EXECUTION-REPORT.md | 本报告 | 本报告轮 |

零 Kotlin 生产代码改动；零 APK 发布；零远端操作；零密钥材料操作；新 PAT 未写入任何仓库文件。

## 十、测试命令与真实结果（本会话全录）

| # | 命令 | 结果 |
| --- | --- | --- |
| 1 | `./gradlew :gkd-android:assembleGkdDebug`（0 GKD_*） | BUILD SUCCESSFUL；APK 32,135,246 B；apksigner V2 CN=Android Debug a787c84a… |
| 2 | `./gradlew :gkd-android:assembleGkdRelease`（0 GKD_*） | **配置期 FAILURE（签名铁闸）**——明确失败无静默回退 |
| 3 | `./gradlew :gkd-android:assembleGkd`（0 GKD_*，修复前） | BUILD SUCCESSFUL + release APK = **CN=Android Debug（绕过实锤）** |
| 4 | 同上（修复后 a6faa3d5） | **FAILURE（铁闸封堵生效）**；裸 `assembleGkd` 同；`assembleGkdDebug` 仍 SUCCESS；`help` SUCCESS |
| 5 | `./gradlew :gkd-app:jvmTest --tests "li.gkd.app.upload.*"`（0 凭据） | BUILD SUCCESSFUL；**XML 实测 15 tests/0 failures/0 errors/0 skipped**（2+9+4） |
| 6 | `bash scripts/test-secret-scan.sh` | **34/34 断言 ALL-PASS**（15 原有 + 19 新增；纯模拟凭据） |
| 7 | `python3 scripts/secret_scan.py`（当前树） | exit 0：12 基线 WARN（7 PW 指纹吻合）+ 0 新增 |
| 8 | `python3 scripts/secret_scan.py --history 30` | exit 1：11 文件历史命中（与阶段九一致） |
| 9 | `python3 scripts/secret_scan.py --history all` | exit 1：**13 文件**全引用命中（含已删除文件与根 README 历史引入点），9.1s/3784 提交 |
| 10 | `python3 scripts/secret_scan.py --add-fingerprints` | 7 条既有条目补指纹（值零回显） |
| 11 | keytool -list -keystore（口令经变量注入不回显） | CN=AdShield；SHA-256 == 官方基线 05ada6e3… |
| 12 | apksigner verify ×6 历史 APK | v7.15.14/v8.0.9/v2.1.25/v2.1.45/46/47 全部 == 05ada6e3…（升级链兼容） |
| 13 | PAT 只读验证（curl，Token 经变量注入不回显） | 200 / repo scope / admin+push / 4979 限流余量 |

**未执行项如实登记**：全量 jvmTest 856 用例矩阵未跑（本阶段改动面=构建配置+扫描脚本+文档，零 Kotlin 生产代码，按「必要验证」原则执行上述针对性集合——与阶段九同口径）；真机验证全项 BLOCKED（无设备）；推送/发布未执行（冻结纪律）；PAT 三通道写探针未执行（用户授权范围=验证权限，只读已足够回答权限面）。

## 十一、本地提交记录

| # | 提交 | 主题 |
| --- | --- | --- |
| 1 | `a6faa3d5` | fix(signing): 铁闸聚合任务绕过封堵（assembleGkd 实测绕过→修复→全矩阵复验） |
| 2 | `74a12406` | feat(security): secret-scan v3.1（值指纹/后缀封堵/全引用历史/浅克隆警告/34 断言自测） |
| 3 | （本报告轮提交，哈希见 `git log -1`） | docs(stage10): 阶段十报告 + PAT 零凭据迁移方案文档 |

分支终态：本地 main 领先 origin/main 6 提交（3+2+1）/ 落后 0，**未推送**（P0 处置未获批前推送冻结）；远端推送 = 0 次；正式 APK 发布 = 0 次。

## 十二、尚未解决的问题及阻塞原因

| 事项 | 状态 | 阻塞原因 |
| --- | --- | --- |
| 口令出仓（7 处工作树 + 历史面） | 未执行 | 须所有者批准（涉及历史重写与文档口径变更） |
| keystore 出仓/离线冷存/仓库移除 | 未执行 | 须所有者批准（影响「克隆即得密钥」现状与公开构建能力） |
| git 历史重写（filter-repo 清 keystore/口令/令牌密文） | 未执行 | 须所有者明确批准；对已分发 APK/镜像/克隆无效的局限已在案 |
| 旧内置 PAT（L2 四代）有效性探活与轮换 | 未执行 | 须凭据所有者授权（探活即使用）；发布预检 F 闸下次发布自然取证 |
| classic PAT → fine-grained PAT（Phase 0） | 未执行 | 须所有者生成新令牌并授权 rotate-app-token.mjs 轮换 |
| 反馈中转服务（Phase 1-3） | 未执行 | 无服务端资源（方案已在案：docs/pat-zero-credential-migration.md） |
| 真机验证（P1 全项） | BLOCKED | 沙箱无设备 |
| 全量 jvmTest 856 用例矩阵 | 留待 | 本阶段零 Kotlin 生产改动，按必要验证原则留待功能性改动轮 |
| P1/P2 遗留（深链死入口/快照链/备份 H5 入口/坐标兜底/上游基线复现） | 登记 | 阶段九 §八口径延续，本阶段 P0 复核优先未触碰 |

## 十三、下一阶段建议

1. **所有者决策包（一次批齐）**：口令出仓 + keystore 处置 + 历史重写三项的批准/驳回（阶段九 §十一.1-3 + 本报告 §七.4 的方案已可执行）。
2. Phase 0 PAT 轮换（fine-grained，Issues RW + Contents RW 单仓库）——所有者生成令牌后走 rotate-app-token.mjs 三硬闸；同时将本阶段上传的 classic PAT 在使用后吊销（repo scope 权限面过大，不宜长期存续）。
3. 本地 6 提交的推送时机：建议随下一版发布周期一并评估（P0 处置决策后推送可避免中间态公开）。
4. 中转服务若立项，按迁移方案文档 Phase 1 验收单（三通道探活+限流/黑名单/脱敏用例）执行。
5. 把 `secret-scan.sh --history all` 纳入发布前预检（run-tests.sh 聚合面），历史面零新增后再谈重写。

---
*报告完毕。纪律执行：零推送/零发布/零密钥变更/零凭据回显；每个结论附实测证据锚点；BLOCKED 与未执行项如实分列。*
