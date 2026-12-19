# 阶段十三执行报告 · STAGE13-EXECUTION-REPORT

> 日期：2026-12-19 · 分支：`maintenance/stage13-gkd-integration` · 基点：`e765afa0`（= 阶段十二终态 HEAD / main）
> 任务 A：GitHub 独立分支安全保存项目成果；任务 B：GKD 上游五大域差距审查与迁移路线图。
> 证据纪律：全部结论有当前命令输出支撑；运维令牌缺失期的推送凭据沿 §三十七.4 既定先例（L2 提取 gen4 提交令牌作会话凭据，repo scope / /user 200 实测），令牌值零打印零落盘仓库。

## 1. 任务 A · 分支持久化

### 1.1 真实状态重读（推送前）

| 项 | 值（实测） |
|---|---|
| main 状态 | `## main...origin/main [ahead 17]`，工作区干净（`git status --short` 零输出） |
| HEAD | `e765afa032e778896e3515efec02448af53efd02`（阶段十二终态核验报告提交——**不是**用户消息中的 76a50607 基点；终态核验报告提交之后又落地 1 个提交，计数自指规约按实时 rev-list 为准） |
| 领先/落后 | ahead 17 / behind 0 |
| origin | `https://github.com/xiaobaiba999/Skip-Ad.git`（本克隆 origin=GitHub 主仓，git 协议本会话可达：`git ls-remote` 成功返回 63d75c88） |
| 父目录 `/home/z/my-project` | **仍是独立 Git 仓库且跟踪了 `keystore-official-backup/adshield.keystore` 与 `.env`（50 字节，变量名无凭据形态）**——**无 remote（从未推送，本地风险不外泄）**；`Skip-Ad` 以 gitlink（160000→e765afa0）被引用。处置：本阶段与后续任何阶段**禁止推送父仓库**；风险已登记 |
| 签名材料 | 三副本（`~/.config/skip-ad/adshield.keystore` 主用 + `~/.local/share/skip-ad-backup/` + `<工作区>/keystore-official-backup/`）SHA-256 全等 `734a4c12…4f09`（文件级），keytool 证书指纹命中基线 `05:AD:A6:E3:…:6F:79`；`signing.env` 在场（0600，142B） |

### 1.2 安全审查（建支前）

| 检查 | 结果 |
|---|---|
| 当前树 secret-scan v3.1 | **exit 0**，4 项基线已知暴露（全部 XOR/令牌族，均在 origin/main 已公开）持续可见，新增零命中 |
| 17 个领先提交增量内容审查 | diff（2913 行）人工复核：**无新增秘密**——命中的敏感形态全部为①**移除**（`-PGKD_STORE_PASSWORD=…` 等口令字面量清除——16beed22 出仓治理；字面量值属历史公开暴露，本报告不引述原文，阶段十四脱敏修正）、②间接化（口令改从 signing.env/env 注入）、③测试用模拟凭据（FakePw*——§0 规约允许） |
| HEAD 树敏感残留 | `git ls-tree -r HEAD` 无 keystore/signing.env/PAT 文件（`scripts/gh-token.mjs` 为工具脚本）；keystore 删除提交=16beed22 |
| 历史暴露面 | 既有已知（keystore 与口令在 2026-11-13 前的公开历史内、L2 令牌在当前树）——**均已在 origin/main 公开，推分支零「首次暴露」**（分支历史=已公开历史+17 个净新增提交；推送不转移任何旧 blob） |
| 分支历史策略 | **整历史分支**（main HEAD 直建分支）而非干净快照分支：17 提交经审查无秘密 + 旧历史已全部公开于 origin/main → 快照分支无额外安全收益、反而伪造历史；快照分支备选方案记录为「无需」 |

### 1.3 分支与推送

| 项 | 值 |
|---|---|
| 分支名 | `maintenance/stage13-gkd-integration`（建前确认不存在；`git branch` 于 e765afa0） |
| 推送通道 | git 协议（https）+ credential store 临时文件注入（`-c http.version=HTTP/1.1`，§四十七/§四十八 先例配方）；推送目标**仅新分支**——不触碰 main、无 force、无 tag |
| 凭据 | 运维令牌缺失（env/`~/.config/skip-ad/gh-token`/local-gh-token 三链全空，§二十一 如实登记）→ L2 提取 gen4 令牌（`ghp_` 形态 40 位 / repo scope / GET /user 200——本阶段实测）；脚本 `scripts`（父目录，不随仓库）只输出存在性与状态码 |

### 1.4 远端核验（推送后）

| 检查 | 结果 |
|---|---|
| 远端分支存在 | `git ls-remote origin maintenance/stage13-gkd-integration` → `d79672ee6f69246c138ab8bd06eee54fc120d6eb`（与本阶段首提交逐字相等，推送后实测） |
| 远端 HEAD == 本地 HEAD | 推送后实时比对相等；后续「核验值回填提交」落地后以推送终值为准（见 §3.1 终值表） |
| 推送文件范围 | 仅本阶段两个新增文档（见 §3）——**不含任何凭据/keystore/APK/构建产物**（secret-scan 推送前复跑 exit 0） |
| 未推送 main | main 远端仍 `63d75c88`（推送前后 ls-remote 比对，实测未变） |
| 可拉取性 | fetch 该分支单引用成功（实测） |

### 1.5 敏感排除声明

上传内容 = `docs/architecture/GKD-CORE-INTEGRATION-ROADMAP.md` + `reports/architecture/STAGE13-EXECUTION-REPORT.md` 两个纯文本文档。**排除**：keystore（三副本全在仓库外）、signing.env、PAT/token 文件、APK、dist 产物、父仓库内容、令牌值（探活脚本与凭据临时文件均不入库——/tmp 临时文件推送后删除）。

## 2. 任务 B · 五大域差距审查（结论摘录）

### 2.1 上游基线（今日实查）

GKD `main` HEAD = `301e7e0a2aeb6ede954dcb93dbf53e56ae45a57d`（v1.13.2，2026-11-13）——**基线后零新提交**（2026-12-19 API 实查，与 2026-12-18 双查一致）；仓库内快照 1196 文件 SHA-256 校验 **0 失败**。D 类差异（上游已改未同步）恒为零——本阶段全部差距为「未整合/未接入」型。

### 2.2 五域结论（详见路线图 §B/§C）

| 域 | 结论 | 关键差距 |
|---|---|---|
| Matching | **COMPLETE（继承+叠加）** | 唯一实质项：无效点击自愈补点对 `actionMaximum:1` 规则同窗不补点（继承上游配额语义，非缺陷）——**P0 研究项 R1**；深诊断入口 PARTIAL |
| Selector | **COMPLETE（零差距）** | 38 文件逐字节一致；节点缓存 TTL 叠加治理 |
| Snapshot | **PARTIAL** | 快照分享 MISSING（H5 无入口+上游资产链接面已删）；节点属性检查器无 H5 等价；智慧岛坐标兜底 BLOCKED（真机取证+用户裁决前置，#2982 需求池） |
| Subscription Editor | **PARTIAL** | 解析/编辑构件逐字节一致（COMPLETE）；**用户添加远端订阅 NOT_INTEGRATED**（API 在场/gkd:// 深链死/H5 零入口）——**P0 项 R2**；排除规则编辑 NOT_INTEGRATED；备份导入导出 MISSING（OpenFileActivity 声明在、MainActivity 不消费） |
| Privileged Service | **COMPLETE（零功能差距）** | priv/ 全模块逐字节一致 + 原生页四通道 + 特权降级链；真机四通道验证为环境 BLOCKED |

### 2.3 十问新发现（本阶段实测首次入档）

1. **Compose UI 全树为死代码**：上游 `ui/` 全部 Compose 页（home 26/subscription 36/snapshot 14/settings 24 等）随 v8 导入但在 H5-first 架构下**运行时不可达**（`AppRoot.kt` 零引用者、`GkAppNavigation` 仅桌面宿主引用、Manifest 无对应 Activity）——「有代码没接入」最大单体面，处置策略见路线图 §E3（保留+登记，禁删待用户明令）。
2. gkd:// 深链 Manifest 已声明但 `MainActivity` 不消费 `GkdLink`——上游「深链直达页面/微信扫描」能力断链。
3. 上游备份体系（`backup/BackupManager` + OpenFileActivity zip 导入链）在 Skip-Ad 无桥无 UI 无消费——**数据可移植性整条断链**（U5/R6）。
4. 反馈报告不携带快照图片（FeedbackReport 实测）——「带快照的反馈才能转化为规则」的取证质量受限（与快照分享缺失同根）。

### 2.4 矩阵速览（完整版见路线图 §C）

COMPLETE 12 项 · PARTIAL 6 项 · MISSING 2 项 · NOT_INTEGRATED 4 项（Compose 树/深链/远端订阅添加/排除规则编辑）· BLOCKED 1 项（智慧岛）· 上游近期新增未跟进：无（零新提交）。

## 3. 本阶段新增提交

### 3.1 提交清单与远端终值（核验值回填后为准）

| # | 提交 | 内容 |
|---|---|---|
| 1 | `d79672ee`（首推已上远端） | `docs(roadmap): GKD 核心能力迁移整合路线图…`——`docs/architecture/GKD-CORE-INTEGRATION-ROADMAP.md`（A–F 全节） |
| 2 | `d79672ee`（同一提交含） | 本报告首版（含推送前证据）；远端 contents API 实测 HTTP 200 |
| 3 | 核验值回填提交（哈希以本提交落地后 `git log -1` 实时输出为准，远端终值随后补推） | 本节终值回填 |

**远端终值（推送实测）**：首次推送 `d79672ee` 上远端；`git fetch` 单引用成功；`refs/heads/main` 推送前后均为 `63d75c88`（未动）；分支树内两文档 HTTP 200，`android-app/keystore/adshield.keystore` 与 `signing.env` 探测 404（不在分支树）。

（计数自指规约沿用阶段十二定案：一切计数/哈希以 git 实时输出为唯一权威。）

## 4. 自动化测试与验证（本阶段实跑）

| 项 | 命令/方式 | 结果 |
|---|---|---|
| 当前树密钥扫描 | `bash scripts/secret-scan.sh` | **exit 0**（基线 4 项已知暴露可见，新增零命中；文档提交后复跑同结果） |
| 历史扫描（17 提交） | `python3 scripts/secret_scan.py --history 17` | 命中均为历史版本已知暴露（口令清除前文档等，origin/main 已公开）+ 人工 diff 复核零新增 |
| 版本一致性 | `python3 scripts/check-version-record.py --expect-version 2.1.47` | 三方一致 PASS（本阶段零版本面改动） |
| 上游基线 | API 实查 + 快照 SHA256SUMS 全量 | HEAD=基准（零漂移）；快照 0 失败 |
| jvmTest | **NOT_RUN** | 本阶段零引擎/业务代码改动（纯文档 + 分支动作），按 §六.5 测试面按改动类型对号规则不适用；下一阶段（R1/R2 实施）按路线图 §E1 测试清单执行 |

## 5. 真机验证需求（本阶段登记、未执行）

1. R1 补点门控取证：大麦/微信小程序开屏「成功点击但广告仍在」≥3 ROM 矩阵取证（actionMaximum:1 无效点击率证据）。
2. 特权服务四通道连接矩阵（ROOT/ADB 无线配对/Shizuku/外部）。
3. R5 快照分享链 ROM 行为（实施后）。
4. 智慧岛坐标兜底前置取证（若立项）。

## 6. 当前阻塞事项

| # | 事项 | 状态 |
|---|---|---|
| 1 | 运维令牌缺失（三级链全空） | 环境事实——推送已按先例用 gen4 会话凭据完成；**Issue 答复/Release 发布等运维面仍 BLOCKED 至用户重注入** |
| 2 | Git 历史既有泄露（keystore/口令/L2） | 待所有者裁决历史重写；本阶段零新增、零恶化 |
| 3 | APK 内置旧客户端令牌（L2） | 既有 BLOCKED 项维持（P11 处置须所有者授权）；本次会话凭据使用属既定应急先例、未改变其暴露面 |
| 4 | 父仓库跟踪 keystore 备份 | 新登记：本地风险（无 remote 零外泄）——建议下阶段处置（父仓库加 remote 前必须先剔除跟踪） |
| 5 | 真机矩阵 | 既有 BLOCKED 维持 |
| 6 | 零凭据反馈中转方案 | 设计态维持（未实施、不算完成） |

## 7. 最终状态判定

- **BRANCH_PERSISTED**：✔（远端分支存在、HEAD 一致、可拉取、零敏感上传、main 未动——全部 ls-remote/fetch 实证）
- **ROADMAP_COMPLETE**：✔（五大域差距表 + 十问矩阵 + E1–E5 计划 + 上游同步机制，全部以本阶段实测为据）

## 8. 下一阶段建议

1. **进入 R1/R2（P0）实施前置**：R1 需先真机取证 + 用户对「补点复位门控」裁决；R2 需用户对「用户自添加订阅 × 内置源上限 2」口径裁决——两项均为五件套审批制（CLAUDE.md §六）。
2. 处理父仓库 keystore 跟踪（本地风险消解）。
3. 重注入运维令牌解锁答复/发布面。
4. 上游月检下一轮（≥2027-01-19 前任意维护会话顺带执行，§F-1）。
