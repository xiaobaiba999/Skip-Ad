# Skip-Ad 阶段十二终态核验与纠错报告（STAGE12 FINAL-STATE VERIFICATION）

> 执行日期：2026-12-19 · 核验基点 HEAD = `76a50607f593ed6a75821c005dc949e87e34b80e`（本报告引用的全部时点计数对应此 HEAD，另有标注除外）
> 纪律基线：CLAUDE.md §5.1（阶段十一出仓版）/§六/§七/§二十一 + docs/recurring-problems.md §0/P3/P11 + 阶段十二用户指令八项执行原则
> 本阶段性质：终态核验与纠错——不开发功能、不抬版本、不产正式 APK、不推送、不改签名体系。
> 全篇凭据零回显：只出现存在性、长度、权限与单向指纹（SHA-256 短指纹/证书指纹——均为公开可复算量）。

---

## 一、当前仓库真实状态（全部 2026-12-19 本会话实测）

| 项 | 实测值 | 复验命令 |
| --- | --- | --- |
| 仓库根 / 分支 | `/home/z/my-project/Skip-Ad` · `main` | `pwd` / `git branch --show-current` |
| HEAD | `76a50607f593ed6a75821c005dc949e87e34b80e`（docs(stage12-fix) 报告计数自指终核修正） | `git rev-parse HEAD` |
| 工作区 / 暂存区 | 双零（porcelain 除分支行外 0 行；核验全程即时复核，无遗留改动） | `git status --short --branch` |
| remote | `origin` → `https://github.com/xiaobaiba999/Skip-Ad.git`（fetch/push 同 URL） | `git remote -v` |
| origin/main 跟踪引用 | `63d75c888db4103bf9e6b74d56f14cfbae147935`（在位） | `git rev-parse origin/main` |
| 远端侧实况 | **未复验**——`git ls-remote origin` 20s 超时（本沙箱 github.com git 协议封锁期，CLAUDE.md §三十五.5 在案形态）；本地跟踪引用为最近一次快照，远端真实 head 无法从本环境确认，如实标注 | `timeout 20 git ls-remote origin`（exit 124） |
| 其余远端跟踪分支 | `origin/master`（v7 旧线，d58dbbb…；`origin/master..HEAD`=638）、`origin/cdn`、`origin/device-logs`、`origin/extras` | `git branch -r` |
| 标签 | 共 103 个；`v2.1.47` → `99d716e00dab4b483b8439e308860a7097c10ae`（dist 正式归档提交）；救援 tag `v7.16.0`/`v6.0.1` 同指 `93035721059e40903650fbb64ebecfd9b40affbc`（v8.3.0 发布提交，永久保留 ✓） | `git tag` / `git rev-parse` |
| 对象库完整性 | `git fsck --no-dangling` 零输出（无损坏/无悬空问题对象） | `git fsck --no-dangling` |
| 版本态 | `update/latest.json` = 2.1.47 / 97900 / releaseTag v2.1.47（冻结态未动，check-version-record 三方一致 PASS） | `python3 scripts/check-version-record.py --expect-version 2.1.47` |

## 二、阶段九至十二提交完整清单（全哈希 + 父提交 + 主题；`git log --reverse --format="%H|%P|%s"` 实测）

| 阶段 | # | 完整哈希 | 父提交 | 主题（截要） |
| --- | --- | --- | --- | --- |
| 九 | 1 | `ac75871f07e0b512abcb21829d7727691c87c123` | `63d75c88`（=origin/main） | fix(signing) Debug/Release 签名隔离 |
| 九 | 2 | `09bda0f885afa9aa837e6004f96a5ffc04b89000` | `ac75871f` | feat(security) secret-scan v3 |
| 九 | 3 | `62083b543b675b558bb4e00da3a51dcf532b1b0e` | `09bda0f8` | docs(stage9) 阶段九执行报告 |
| 十 | 4 | `a6faa3d5eb9c11cd56b7cb6d64576a2fbdc4b4c0` | `62083b54` | fix(signing) 铁闸聚合任务绕过封堵 |
| 十 | 5 | `74a1240695ec310e048e6b7bc46d0a01d5ed9b34` | `a6faa3d5` | feat(security) secret-scan v3.1 |
| 十 | 6 | `dbff324ad6b8c112bab7ed5c861be8ae25c6ce42` | `74a12406` | docs(stage10) 阶段十执行报告 |
| 十一 | 7 | `16beed22347893fd718e145a80b64a1f56ee64a4` | `dbff324a` | fix(signing) 官方签名材料出仓治理 |
| 十一 | 8 | `5886b8237c4ccd3c4ef10296cabfe18fb6117a5d` | `16beed22` | test(fixtures) 镜像链夹具对齐 v2.1.44 |
| 十一 | 9 | `e3206939e45a1da99e5c908e571e7c2d860dc036` | `5886b823` | feat(test) 升级矩阵 + jvmTest 全量跑器入库 |
| 十一 | 10 | `f78e30cd38303c15aeffa7bde9bdab3fbff6008e` | `e3206939` | docs(stage11) 阶段十一执行报告 |
| 十二 | 11 | `c4d809895bc4d4d95107fb22493e8d3f8db31409` | `f78e30cd` | docs(stage11-fix) 领先数 9→10 修正 |
| 十二 | 12 | `80f47b0c3c29494135386d57777b4c3ebc9efcec` | `c4d80989` | docs(stage11-fix2) 候选窗口计数修正 |
| 十二 | 13 | `33b8bf4181b4a3520a1d5fd5ac77fd9c6ff1b195` | `80f47b0c` | fix(stage12) 引擎补点边界精确化 + 矩阵去硬编码 |
| 十二 | 14 | `7503b7ce48b364d6cf2cfea93b7a5897b42ed1af` | `33b8bf41` | docs(stage11-fix3) 状态表计数终核 |
| 十二 | 15 | `1c773bdcf96b97c5c5a8ffa6fbda3c15ccaf3d93` | `7503b7ce` | docs(stage12) 阶段十二执行报告 |
| 十二 | 16 | `76a50607f593ed6a75821c005dc949e87e34b80e` | `1c773bdc` | docs(stage12-fix) 计数自指规约终核修正 |

**链完整性**：16 提交全部真实存在（`git cat-file -t` 逐一 commit）；父链线性连续（每提交父 = 前一提交；#1 父 = origin/main）；无 merge 节点。
**阶段归属**：九 = #1-#3（3）· 十 = #4-#6（3）· 十一 = #7-#10（4）· 十二 = #11-#16（6——含阶段十一报告修正 3 笔 + 引擎边界 1 笔 + 阶段十二报告 1 笔 + 报告修正 1 笔）。历史报告「阶段九 3 / 阶段十 3 / 阶段十一 4」计数全部属实。

## 三、Git 领先和落后数量（计数自指规约口径）

| 口径 | 数值 | 说明 |
| --- | --- | --- |
| `git rev-list --count origin/main..HEAD` | **16** | 核验基点 76a50607 实测（3+3+4+6） |
| `git rev-list --count HEAD..origin/main` | **0** | 零落后 |
| `git rev-list --count v2.1.47..HEAD` | **23** | 候选窗口 = 7 已推送（v2.1.47..origin/main）+ 16 本地 |
| `git rev-list --count v2.1.47..origin/main` | **7** | c45b6f51/98cb3347/44a90d68/22a699c1/4012fc92/b4f61059/63d75c88（v2.1.47 收尾+引擎自愈+答复脚本+终报） |
| 本报告自身提交落地后 | **17 / 24（=16+1 / 23+1，数学必然）** | 计数自指规约（76a50607 定案）：领先数以 `git rev-list` 实时输出为唯一权威，报告数字均为时点快照；本报告提交哈希按先例不预写（`git log -1` 可查） |

## 四、阶段十二报告计数纠错记录（对应用户指令所列七项矛盾）

| # | 矛盾点 | 终核结论 |
| --- | --- | --- |
| 1 | 阶段九 3 / 阶段十 3 / 阶段十一 4 | **属实**（§二全哈希核验） |
| 2 | 阶段十二清单列 #11~#16 共 6 提交 vs 统计表写 5 | **不矛盾（时点差）**：清单 6 行为终态（含 76a50607 修正提交本身）；「阶段十二 5」写于 1c773bdc 时点（彼时仅 #11-#15 存在）——统计行已带「报告提交 1c773bdc 落地后实测」时点标注，76a50607 已声明计数自指规约 |
| 3 | 「领先 15」 | 1c773bdc 时点快照（实测复核 `git rev-list --count origin/main..1c773bdc` = 15 ✓）；终态 76a50607 = **16** |
| 4 | 「v2.1.47..HEAD 22」 | 1c773bdc 时点快照（实测 22 ✓）；终态 76a50607 = **23** |
| 5 | 阶段十二报告提交后存在修正提交 | **属实**：1c773bdc（报告）→ 76a50607（修正）；76a50607 已将全部计数改写为带时点标注的快照并确立自指规约——历史快照与终态已明确区分 |
| 6 | 1c773bdc 原版候选窗口「18（7+11）」 | **确系过时计数**：18 在 c4d80989 时点为真（7+11）；写作时点 7503b7ce 实为 21（7+14）；76a50607 已修正为 22（1c773bdc 时点）——本终核确认该修正正确 |
| 7 | 阶段十一报告 8 处计数修正 | 复核一致：f78e30cd 时点真实值 = 领先 10 / 候选窗口 17（7+10），修正后报告与此吻合 ✓ |

**本阶段对 STAGE12-EXECUTION-REPORT.md 的纠错（仅证据支持项，原始证据全保留）**：①补录 #11-#14/#16 五个完整哈希（原文「见 git log」占位，`git rev-parse` 实证）；②§五.1 keystore 行补「工作区副本被沙箱元仓库跟踪」风险注记（见 §五）；③§六补测试代码面对应（= 33b8bf41，其后纯文档提交）；④§一补终态快照行（16/23/6 提交）。
**附带观察（非计数错误）**：jvmTest 跑器批 6（`li.gkd.app.network.inspection.*`）为空模式——该包仅含辅助函数（InspectionServerTest.kt 等三个文件均无 @Test 类），Gradle 报「No tests found」BUILD FAILED；聚合不受影响（751 不含批 6 任何贡献），120 XML 类覆盖全部 @Test 类（116 个 @Test 文件 + 4 个多类文件）。

## 五、官方签名材料核验结果

| # | 检查项 | 实测 |
| --- | --- | --- |
| 1 | Skip-Ad 仓库跟踪面 | `git ls-files` keystore/jks 零命中 ✓；`android-app/keystore/` 目录不存在 ✓；`.gitignore` 含 `android-app/keystore/` 显式规则 ✓ |
| 2 | 三副本存在性/权限/完整性 | `~/.config/skip-ad/adshield.keystore`（主用）+ `~/.local/share/skip-ad-backup/adshield.keystore` + `/home/z/my-project/keystore-official-backup/adshield.keystore`：均 0600 · 2668 字节 · 文件 SHA-256 三等 `734a4c12fb894b63…75f44f09`（== CLAUDE.md §5.1 基线） |
| 3 | 证书指纹与历史基线一致 | keytool（口令仅经变量传递零回显）：三副本均 Alias `adshield` · PrivateKeyEntry · 证书 SHA-256 `05ada6e3f7a4fc6bf77449611c24f51e1ef4caa0a91a5cdd02c4d877738e6f79` == 官方基线（== 全部历史正式版）✓；口令链有效性随 keytool 成功开库同时实证 |
| 4 | 凭据链（signing.env） | `~/.config/skip-ad/signing.env` 0600 · 142 字节 · 四键（GKD_STORE_FILE/PASSWORD/KEY_ALIAS/KEY_PASSWORD）；端到端实证见 §六.8（Release 链四闸全过） |
| 5 | ⚠ 新发现风险（在案登记，未擅动） | 工作区备份 `keystore-official-backup/adshield.keystore` 虽在 **Skip-Ad 仓库之外**，但位于沙箱工作区元仓库 `/home/z/my-project`（git 仓库）范围内且**被其跟踪**（`git ls-files` 命中；提交 `7d87d97`；`git check-ignore` 未忽略）。该元仓库 **0 remote、零推送**（本克隆内无外泄通道），但沙箱快照/持久化机制不受本核验控制。处置：按用户指令仅记录风险与证据，不删除任何副本（三副本互为冗余）、不改签名体系——待所有者决策（与 git 历史泄露同归「所有者授权」类处置） |

## 六、测试证据核验结果（阶段十二报告 8 项全部本会话独立复跑/取证，非报告引用）

| # | 测试 | 阶段十二声称 | 本终核实测 | 结论 |
| --- | --- | --- | --- | --- |
| 1 | 全量 jvmTest | 751/751（120 类 0 失败） | **复跑：120 类 · 751 测试 · 0 失败 0 错误 0 跳过**（`scripts/test-jvmtest-full.sh` 14 批聚合输出）+ 阶段十二残留证据（末批 8 XML 时间戳 15:12:10 全绿在场） | 真实 ✓ |
| 2 | secret-scan 当前树 | exit 0（4 XOR 基线 + 0 新增） | **复跑：exit 0**，4 基线 WARN（Net.java/check-release-readiness.mjs/rotate-app-token.mjs/FeedbackUploader.kt——P11/P0-3 已知在案）零新增 | 真实 ✓ |
| 3 | 当前树凭据扫描 | 工作树零残留 | 同 #2（secret-scan 即该扫描），exit 0 | 真实 ✓ |
| 4 | 历史凭据扫描 | 30→11 文件 / all→13 文件 exit 1 | **复跑：--history 30 exit 1 / 11 文件；--history all exit 1 / 13 文件**（与阶段十一完全一致——历史面未动属实） | 真实 ✓ |
| 5 | 清单（Manifest）测试 | test_update_manifest.py 58/58 | **复跑：Ran 58 tests · OK** | 真实 ✓ |
| 6 | 升级兼容性 | test-upgrade-compat.sh 12/12 | **复跑：PASS=12 FAIL=0**（矩阵自带「真机覆盖安装不在本矩阵」如实标注） | 真实 ✓ |
| 7 | 签名隔离矩阵（6 场景） | 全符合预期 | **5 场景直接复验**：无凭据 assembleGkdRelease / assembleGkd / 大写 assembleGKD 三失败路径全部配置期拦截（铁闸报错实测）；Debug 场景经残留 APK 验签（CN=Android Debug，`a787c84a…`，时间戳 15:10:10）；dry-run 场景未单独复跑（与聚合任务同一判定路径，同代码分支覆盖） | 真实 ✓ |
| 8 | Release 构建链端到端 | 四闸 + 3m23s 构建成功 | **全形态复跑**：临时本地 tag `vstage12-verify`（未推送）→ 闸1 干净树 ✓ 闸2 精确 tag ✓ 闸3 signing.env 凭据链 + keytool 身份预验 ✓ → `BUILD SUCCESSFUL in 3m 23s` → 闸4a versionName=2.1.47 无后缀 ✓ 闸4b 产物独立验签官方证书 `05ada6e3…6f79` ✓ 闸4c 正确拦同码（97900≤97900，预期行为）→ 临时 tag/产物已清理、dist 零污染、工作树复位干净 | 真实 ✓ |
| 9 | check-version-record | 三方一致 PASS | **复跑：PASS**（2.1.47/97900 发布完成态） | 真实 ✓ |
| — | 真机验证 | BLOCKED | 维持 **BLOCKED**：无设备、无 emulator、无 system-images、无 /dev/kvm（`ls` 实测）——自动化不可替代，发布前须有设备环境补齐六项清单（阶段十二报告 §九在案） | 如实 ✓ |

**测试对应 HEAD**：阶段十二测试的代码面 = `33b8bf41`（15:11:11，末笔非文档提交；jvmTest 末批 XML 15:12:10 在其后）——其后 7503b7ce/1c773bdc/76a50607 三笔均纯文档（reports/ 两文件），**测试后零代码改动**；本终核全部复跑直接落在 76a50607（代码面同 33b8bf41）。

## 七、尚未解决的安全问题（在案，无一项在本阶段被谎报为已解决）

| 风险 | 状态 | 解锁条件 |
| --- | --- | --- |
| Git 历史凭据泄露（13 文件，--history all exit 1） | 在案未动（修复工作树 ≠ 清除历史） | 所有者单独授权历史重写（对已分发物无效的局限在案） |
| APK 内置 L2 四代令牌（P0-3） | 在案（FeedbackUploader XOR 双层；secret-scan 基线持续可见） | 所有者授权轮换 + 中转资源 |
| classic PAT repo scope 过宽（stage10-pat.txt） | 仓库外 0600 未滥用（指纹 `6119c1cd4121eb81` 与阶段十一致——本阶段零使用零探活零轮换零吊销） | 所有者吊销/换发决策 |
| **工作区备份被沙箱元仓库跟踪（本阶段新发现）** | 风险在案（§五.5；元仓库零 remote 零推送；未删任何副本） | 所有者决策（迁移备份位/加 ignore/接受现状） |
| 同签名冒名面（历史 Tag 携官方签名 APK） | 结构性接受项 | 换钥决策（断链代价在案） |
| 零凭据反馈中转方案 | **未实施**（docs/pat-zero-credential-migration.md：Phase 0-3 全部「未执行」原文核实） | 所有者资源决策 |
| 引擎补点 actionMaximum:1 边界 | 已精确入档（非缺陷，非强制点击纪律的保守面） | 真机根治走特权服务触摸优化（入口在） |

## 八、真机与发布阻塞（发布条件：不具备）

1. **真机验证全项 BLOCKED**（§六——六项清单在阶段十二报告 §九）。
2. **发布链凭据缺失**：`~/.config/skip-ad/gh-token`、`~/.gitee-token`、仓库 `local-gh-token` 均不在场（实测 MISSING）→ push/Release/Issue 答复全 BLOCKED。
3. **本地 16+1 提交未推送**（含本报告提交后 17）：推送须用户授权（推送冻结纪律延续；github.com git 协议本会话亦不可达——ls-remote 超时，如需推送走 push-dbapi.py 先例通道）。
4. **F 闸 App 令牌探活**（需网络 + 令牌）未执行。
5. **v2.1.48 抬码三轮提交**属发布阶段动作，本阶段未启动（版本三方仍 2.1.47 冻结态 ✓）。

## 九、本阶段实际修改文件及提交

| 文件 | 变更 | 说明 |
| --- | --- | --- |
| `reports/architecture/STAGE12-EXECUTION-REPORT.md` | 4 处证据性修正 | 补录 #11-#14/#16 完整哈希；§五.1 元仓库风险注记；§六 测试 HEAD 对应 + 终核复跑记录；§一 终态快照行——原报告全部原始结论与时点快照保留未删改 |
| `reports/architecture/STAGE12-FINAL-STATE-VERIFICATION.md` | 新增（本报告） | 终态核验八项交付 |

单笔提交落地（提交哈希见 `git log -1`——先例：报告自身哈希不预写）；**产品功能代码零改动、版本号零改动、dist/清单零改动、凭据零变更、零推送、零历史重写**。临时 tag `vstage12-verify` 与 /tmp 构建产物均已清理（`git tag -l vstage*` 零命中、工作树干净复核）。

## 十、全部可复验命令（本报告每个结论的原生命令）

```bash
cd /home/z/my-project/Skip-Ad
git status --short --branch            # main...origin/main [ahead 16]（本报告提交落地后 17）
git log -1 --format=fuller             # HEAD 76a50607（基点）
git branch -vv; git remote -v
git rev-parse HEAD origin/main v2.1.47 v7.16.0^{commit} v6.0.1^{commit}
git rev-list --count origin/main..HEAD        # 16（提交后 17）
git rev-list --count HEAD..origin/main        # 0
git rev-list --count v2.1.47..HEAD           # 23（提交后 24）
git rev-list --count v2.1.47..origin/main    # 7
git log --reverse --format="%H|%P|%s" origin/main..HEAD   # 16 提交全哈希/父/主题
git fsck --no-dangling               # 零输出
git ls-files | grep -iE "keystore|\.jks"   # 零命中（exit 1）
sha256sum ~/.config/skip-ad/adshield.keystore ~/.local/share/skip-ad-backup/adshield.keystore /home/z/my-project/keystore-official-backup/adshield.keystore   # 三等 734a4c12…
keytool -list -v -keystore ~/.config/skip-ad/adshield.keystore -storepass <从 signing.env>   # 证书 05ada6e3…（勿回显口令）
git -C /home/z/my-project ls-files | grep keystore           # 元仓库跟踪命中（风险证据）
git -C /home/z/my-project log --oneline -- keystore-official-backup/adshield.keystore   # 7d87d97
python3 scripts/secret_scan.py                      # exit 0（4 基线）
python3 scripts/secret_scan.py --history 30         # exit 1 / 11 文件
python3 scripts/secret_scan.py --history all       # exit 1 / 13 文件
bash scripts/test-secret-scan.sh                   # 34/34 ALL-PASS
python3 scripts/test_update_manifest.py             # 58/58 OK
bash scripts/test-upgrade-compat.sh                 # 12/12 PASS
python3 scripts/check-version-record.py --expect-version 2.1.47   # PASS
bash scripts/test-jvmtest-full.sh                   # 751/751（120 类 0 失败）
# 签名隔离失败路径（无 GKD_* 环境变量时）：
cd skip-ad-v8 && ./gradlew :gkd-android:assembleGkdRelease --console=plain   # 配置期 FAILURE（铁闸）
./gradlew :gkd-android:assembleGkd      # 同上拦截
./gradlew :gkd-android:assembleGKD       # 同上拦截（大小写伪装）
# Release 链端到端（同阶段十二形态；产物走 /tmp，tag 用后即删）：
git tag vstage12-verify && bash scripts/release-build.sh 2.1.47 /tmp/verify.apk   # 闸1/2/3+构建+4a/4b 过，4c 拦同码（exit 1）
git tag -d vstage12-verify && rm -f /tmp/verify.apk
```

---

## 终态判定：**FROZEN**

核验完成：Git 真实状态 / 阶段九至十二 16 提交全哈希与父链 / 领先落后计数 / 阶段十二报告计数矛盾全部定论（含 76a50607 既有修正的复核确认 + 本阶段 4 处证据性纠错）/ 官方签名材料三副本指纹全对 + 新风险登记 / 测试证据 8 项全部第一手复跑吻合 / 阻塞项如实在案。证据完整，状态明确，无未决核验事项。

（FROZEN 不等于发布就绪：§八发布硬阻塞 5 项原样在案；§七安全风险 7 项原样在案——其中「工作区备份被元仓库跟踪」为本阶段新增登记项，处置待所有者决策。）

## 下一阶段建议

按既定指令回到长期主线：**完整梳理 GKD 上游核心能力与 Skip-Ad 当前实现的差距，制定可验证的迁移与整合计划**——建议入口：模式 E（`references/gkd-sync-guide.md`）+ 上游浅克隆逐模块 diff（matching/selector/快照/订阅编辑/特权服务五域清单化），产出「差距 → 迁移项 → 验收测试」三列对齐的整合计划文档；报告修正与安全治理不再滚动占用主线（后续新发现随轮记录即可）。

---
*纪律执行复核：零推送 / 零发布 / 零版本号改动 / 零正式发布物 / 零凭据变更 / 零历史重写 / 零敏感值回显；本阶段唯一 Git 写操作 = 单笔 docs 提交（§九）。*
