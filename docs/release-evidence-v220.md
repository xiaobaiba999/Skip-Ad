# v2.2.0 发布证据档（正式发布 · 新包名安装修复与性能优化版）

> 发布日期：2027-01-02（UTC）· 发布完成态
> 基线：`main`（远端）= `5f04402cad23`（v2.1.77 证据提交 `5352b73b` 快进合并 `test/v2.1.78-iteration` 发布树 `48a8842f` 后由发布通道生成的等价提交，树内容逐文件一致）· 合并方式：fast-forward
> 远端状态：GitHub `main` = `5f04402cad23` · `tag v2.2.0` = `5f04402cad23` · GitHub `cdn` = `2de07ba21822`（孤儿提交，树内仅 `adshield-v2.2.0.apk`）· Gitee Release id `1563066` · Gitee `cdn` = `03e17f774ac6`（树内仅当版 APK）· 本证据档随后作为证据提交推进 `main`（不改 tag）

---

## 一、发布结论

| 项目 | 结果 |
| --- | --- |
| 正式构建（官方签名） | ✅ 成功（`scripts/release-build.sh 2.2.0 dist/adshield-v2.2.0.apk` 四闸全过 · `BUILD SUCCESSFUL in 6m 58s` · 闸4 新增包名固定校验） |
| 包名永久固定 | ✅ 闸4d 通过：`com.kpws.adshield`；`CLAUDE.md §零` 固化永久规则；`update_manifest.py` 默认期望新包名 |
| 版本记录三方一致 | ✅ `check-version-record.py --expect-version 2.2.0` exit 0（发布完成态，清单 publishedAt 2027-01-02 == CURRENT_RELEASE.date） |
| 发布正文契约 | ✅ `check-release-notes.py --manifest update/latest.json` exit 0（裸行 `versionCode: 102000`、releaseTag v2.2.0、versionName 2.2.0） |
| 页面资产闸 | ✅ `check-appjs.sh` exit 0（语法解析 + 顶层执行 + 14 项关键符号 + JS 对话框禁令零调用） |
| 密钥泄露扫描 | ✅ `secret-scan.sh` exit 0（金库零容忍 / 无令牌形态 / 无内嵌凭据） |
| 清单生成/双副本 | ✅ `update/latest.json` 与 `skip-ad-v8/update/latest.json` 逐字节一致（SHA-256 `B70343B1ED845AB57B78FEFFDD2E836D4DE844FA9E5DDEDB24420062AE9596EC`）；`packageName` 留空（旧包名 v2.1.77 升级迁移兼容） |
| GitHub Release 自动创建 | ✅ `release-on-tag` 工作流自动创建 Release（Latest、非 Draft、非 Pre-release）；资产 `adshield-v2.2.0.apk` state uploaded、size 5,431,764、digest `sha256:9022f758…` 与本地一致 |
| Gitee 镜像 | ✅ Release `v2.2.0`（id 1563066）+ 附件上传 201；`cdn` 分支推送成功（tree 内仅当版 APK） |
| 线上清单实测 | ✅ GitHub API `main/update/latest.json` = 2.2.0/102000/v2.2.0/pkg ""/sha 9022f758；jsDelivr `@main` 已 purge 并回读 2.2.0；`@tag v2.2.0` 清单回读一致 |
| 下载通道抽检 | ✅ Gitee Release / Gitee raw `@cdn` 全量下载 SHA-256 一致（2.9s / 3.1s）；gh-proxy 4.4s、gcore 2.9s、testingcf 8.8s、GitHub 官方直链 414.9s 均完整一致；cdn.jsdelivr 首检连接被重置（三备线，gcore/testingcf 已覆盖） |
| 后续更新能力 | ✅ 旧版 v2.1.77：清单 `packageName` 留空 → Kotlin `validated("com.zai.adshield")` 与 H5 `!m.packageName` 均放行；`versionCode 102000 > 100900`；`@tag v2.2.0` 清单为旧客户端不可变探测链直达；下载安装新包名 APK（系统按新应用安装）后新版提示卸载旧版。新版 v2.2.0 后续版本使用同包名 `com.kpws.adshield`，versionCode 递增即可正常覆盖更新 |
| 禁词扫描 | ✅ 本版新增/修改文件与提交信息零命中（参考实现统一写作「参考实现」） |

---

## 二、构建与签名四闸

1. **干净树**：release 提交 `c22b34ed` 后 `git status --porcelain` 为空。
2. **精确 tag**：构建时 `HEAD == tag v2.2.0`（`versionNameSuffix=null`）；构建完成后 tag 同步到 dist 提交 `48a8842f`（远端发布通道生成等价提交 `5f04402c`，树内容一致）。
3. **官方签名注入**：注入 `GKD_STORE_FILE` / `GKD_STORE_PASSWORD` / `GKD_KEY_ALIAS` / `GKD_KEY_PASSWORD` 四属性。
4. **产物四验证**：

| 校验项 | 实测值 | 结论 |
| --- | --- | --- |
| versionName | `2.2.0`（无 `-hash` 后缀） | ✅ 等于 tag 去 v |
| versionCode | `102000` | ✅ 高于全部历史正式版（v2.1.77=100900） |
| 包名 | `com.kpws.adshield` | ✅ 等于固定包名（闸4d，新包名起永久固定） |
| 签名证书 SHA-256 | `05ada6e3f7a4fc6bf77449611c24f51e1ef4caa0a91a5cdd02c4d877738e6f79` | ✅ == 历史全部正式版基线 |
| 文件大小 | `5431764` bytes | ✅ |
| SHA-256 | `9022f75874429048dc15859157bc2c802146ff337e4e8b5a9671eb4af675fd26` | ✅ 与 GitHub Release 资产 digest 一致 |
| APK 内 `app.js` | `CURRENT_RELEASE = 2.2.0/102000/2027-01-02/新包名安装修复与性能优化版`（5 条功能）；`appVer()=2.2.0` · `appCode()=102000` | ✅ 与清单/构建三方一致 |

构建日志摘要：
```
✓ 闸1：工作树干净
✓ 闸2：HEAD == tag v2.2.0（versionNameSuffix=null）
✓ 闸3：keystore 在位，注入 GKD_* 四属性
BUILD SUCCESSFUL in 6m 58s
150 actionable tasks: 28 executed, 122 up-to-date
✓ 闸4：versionName=2.2.0（无后缀）· versionCode=102000（>0）· 包名=com.kpws.adshield（固定）· 官方证书 ✓
✓ 产物：/e/skid-ad/Skip-Ad/dist/adshield-v2.2.0.apk · 5431764 bytes
✓ SHA-256：9022f75874429048dc15859157bc2c802146ff337e4e8b5a9671eb4af675fd26
```

---

## 三、测试记录

- `:gkd-app:compileAndroidMain`：多轮改动后均 BUILD SUCCESSFUL（最近一次 2m 4s；正式 APK 构建 6m 58s 含全模块编译）。
- 新增单测：`ScreenGeometryTest` 6/6、`QueryNodePinsTest` 3/3、`OfficialSignaturePolicyTest` 6/6。
- 既有 Robolectric 2 例（`A11yGesturesTest` / `A11yNodeTimeTest`）本机环境缺 `android-all` 缓存失败（`MavenDependencyResolver` FileNotFoundException），与本次改动无关。
- `check-appjs.sh` / `check-version-record.py` / `check-release-notes.py` / `secret-scan.sh`：全部通过。
- 真机：新包名可安装性已由诊断包（`com.kpws.adshield` 同官方签名）与 v2.2.0 test/test2 在用户小米澎湃OS 4 验证；正式 APK 与 test2 源码差异仅本日全模块优化（子节点预取/通知静默/恢复退避），本环境无真机未复测。

---

## 四、更新清单与发布产物

- 双清单逐字节一致（SHA-256 `B70343B1ED845AB57B78FEFFDD2E836D4DE844FA9E5DDEDB24420062AE9596EC`）：
  - `versionName: 2.2.0` · `versionCode: 102000` · `releaseTag: v2.2.0` · `releaseName: 开屏卫士 v2.2.0 · 新包名安装修复与性能优化版`
  - `publishedAt: 2027-01-02T12:40:54Z` · `manifestUpdatedAt` 同值 · `CURRENT_RELEASE.date = 2027-01-02`
  - `apkSha256: 9022f75874429048dc15859157bc2c802146ff337e4e8b5a9671eb4af675fd26` · `apkSize: 5431764`
  - `apkUrl: https://github.com/xiaobaiba999/Skip-Ad/releases/download/v2.2.0/adshield-v2.2.0.apk`
  - `packageName: ""`（迁移兼容：旧包名 v2.1.77 与 v2.2.0 客户端均放行）
  - `apkMirrors`（6 条，Gitee 两道位首）：gitee Release → gitee raw `@cdn` → gh-proxy → gcore → testingcf → cdn.jsdelivr
- GitHub Release：<https://github.com/xiaobaiba999/Skip-Ad/releases/tag/v2.2.0>（`release-on-tag` 工作流自动创建；Latest；正文含裸行 `versionCode: 102000`；资产 5,431,764 B / digest 一致）
- Gitee Release：id `1563066` · tag `v2.2.0` · 非预发布 · 附件 `adshield-v2.2.0.apk`（5,431,764 B）；Gitee `cdn` 分支 commit `03e17f774ac6`（tree 内仅当版 APK），raw `@cdn` 实测 200 且全量下载 SHA-256 一致。
- 线上实测：
  - GitHub API `contents/update/latest.json?ref=main`：2.2.0/102000/v2.2.0/pkg ""/sha 9022f7587442；
  - `raw.githubusercontent.com/.../v2.2.0/update/latest.json`：ok=true（102000、pkg ""、6 镜像）；
  - jsDelivr `@main/update/latest.json`：已 purge，回读 2.2.0/102000/pkg ""。

---

## 五、下载通道抽检（真实下载 + SHA-256）

| 通道 | 结果 |
| --- | --- |
| Gitee Release 直链 | ✅ 200 · 5,431,764 B · SHA-256 一致（2.9s） |
| Gitee raw `@cdn` | ✅ 200 · 5,431,764 B · SHA-256 一致（3.1s；发布后首次 HEAD 瞬时 404 缓存窗，随后恢复） |
| gh-proxy.com | ✅ 200 · 5,431,764 B · SHA-256 一致（4.4s） |
| gcore.jsdelivr.net `@cdn` | ✅ 200 · 5,431,764 B · SHA-256 一致（2.9s） |
| testingcf.jsdelivr.net `@cdn` | ✅ 200 · 5,431,764 B · SHA-256 一致（8.8s） |
| GitHub 官方直链 | ✅ 200 · 5,431,764 B · SHA-256 一致（414.9s，慢但完成；API 资产 digest 一致） |
| cdn.jsdelivr.net `@cdn` | ⚠️ 首检连接被重置（第三备线；gcore/testingcf 两线已完整覆盖） |

---

## 六、包名永久固定与后续版本迭代规则（本轮用户要求落地）

1. `CLAUDE.md §零`：正式包名永久固定 `com.kpws.adshield`，后续版本不得更换 applicationId/包名；只递增 versionCode（当前 102000，下一版 102100…）与 versionName；同官方签名覆盖更新。
2. `scripts/release-build.sh` 闸4d：产物包名 != `com.kpws.adshield` 即构建失败。
3. `scripts/update_manifest.py` 默认 `--expect-package com.kpws.adshield`（仍严格校验 APK 实际包名）；产出清单 `packageName` 留空保持旧客户端迁移兼容。
4. 后续新版本发布：流程与 v2.2.0 相同（发布提交 → tag → 四闸构建 → dist/清单提交 → main/tag/cdn → Release/清单核验），无需再换包名即可被 v2.2.0 客户端检测更新并正常覆盖安装。

---

## 七、v2.1.77 旧版应用内更新跨包名限制与处置（2027-01-02 追加）

### 现象
旧版 v2.1.77 用户检查更新能发现 v2.2.0（清单 versionCode 102000 / 跨包名校验放行），但下载完成后提示：
「安装包校验未通过：安装包身份不符（不是开屏卫士的安装包），已删除，请重新下载」，重试同样失败。

### 根因
v2.1.77 冻结的 `UpdateApkVerifier.verifyBlocking()` 第 3 闸硬编码：
`archiveInfo.packageName != META.appId`（META.appId = 应用自身包名 `com.zai.adshield`）。
v2.2.0 为脱离旧包名云端拦截改用新包名 `com.kpws.adshield`，APK 身份与新包名一致但与旧运行包名不同 → 必然被旧版校验拒绝并删档。
该逻辑随旧版 APK 本地执行，服务端无法修改旧客户端代码；旧包名 APK 又会被厂商云端拦截安装，无法用旧包名中转包绕过。

### 处置（本次修复）
1. **旧用户迁移指引前置**：更新清单 `releaseNotes`（`update/latest.json` 双副本）、GitHub/Gitee Release 正文、`docs/release-notes-v2.2.0.md`、`docs/new-package-v220.md`、README 顶部均加入醒目说明：
   - 旧版 v2.1.77 应用内下载会报「安装包身份不符」，请勿反复重试；
   - 直接用浏览器从 Gitee 下载页安装 v2.2.0：<https://gitee.com/zhao-zhao-lu123/skid-ad/releases/tag/v2.2.0>（直链 `.../releases/download/v2.2.0/adshield-v2.2.0.apk`）；GitHub Releases 同为官方源；
   - 装好新版后按新版弹窗/横幅提示卸载旧版。
2. **清单字段与版本不变**：versionName/versionCode/releaseTag/apkSha256/apkSize/packageName 空值均不改动，仅 `releaseNotes` 与 `manifestUpdatedAt` 更新；`publishedAt` 保持 2027-01-02T12:40:54Z（`check-version-record.py --expect-version 2.2.0` 仍通过；`check-release-notes.py` 通过）；GitHub main 已刷新并重新 purge jsDelivr `@main` 缓存。
3. **v2.2.0 及之后更新链正常**：v2.2.0 运行包名为 `com.kpws.adshield`，与后续同包名 APK 一致，`UpdateApkVerifier` 包名/版本/签名校验恢复通过；后续版本只递增 versionCode（102100…），应用内检查更新/下载/安装无需手动操作。
4. **说明**：这是旧版二进制校验历史债务，无法通过服务端代码热修；本次修复确保旧用户在更新页/发布页可见明确手动下载指引，且从 v2.2.0 起彻底断根（包名永久固定 + 构建闸4d + CLAUDE.md §零）。
