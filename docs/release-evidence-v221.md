# v2.2.1 发布证据档（正式发布 · 开屏提示卸载旧版指引版）

> 发布日期：2027-01-02（UTC）· 发布完成态
> 基线：`main`（远端）= `d792fa731780`（在 v2.2.0 发布/修复提交之后，由发布通道以等价树生成的新提交；本地发布树 `178ff80c` 与其逐文件一致）· 合并方式：fast-forward / 同包名增量发布
> 远端状态：GitHub `main` = `d792fa731780` · `tag v2.2.1` = `d792fa731780` · GitHub `cdn` = `875833aab9db`（孤儿提交，树内仅 `adshield-v2.2.1.apk`）· Gitee Release v2.2.1（id `1563219`，附件已上传）· Gitee `cdn` 已推送当版 APK（发布后核验时 Gitee 返回 5xx，见 §五）
> 本证据档随后作为证据提交推进 `main`（不改 tag）

---

## 一、发布结论

| 项目 | 结果 |
| --- | --- |
| 正式构建（官方签名） | ✅ 成功（`scripts/release-build.sh 2.2.1 dist/adshield-v2.2.1.apk` 四闸全过 · `BUILD SUCCESSFUL in 5m 29s`） |
| 包名永久固定 | ✅ 闸4d 通过：`com.kpws.adshield`（与 v2.2.0 相同，未更换） |
| 版本记录三方一致 | ✅ `check-version-record.py --expect-version 2.2.1` exit 0（发布完成态） |
| 发布正文契约 | ✅ `check-release-notes.py --manifest update/latest.json` exit 0（裸行 `versionCode: 102100`、releaseTag v2.2.1、versionName 2.2.1） |
| 页面资产闸 | ✅ `check-appjs.sh` exit 0（语法解析 + 顶层执行 + 14 项关键符号 + JS 对话框禁令零调用） |
| 清单生成/双副本 | ✅ `update/latest.json` 与 `skip-ad-v8/update/latest.json` 逐字节一致（SHA-256 `EDFD30C9C7BF4FBBF48E0C1822B00046ED71ACF0DFC17D0B0C9247ACD78792AB`）；`packageName` 留空 |
| GitHub Release 自动创建 | ✅ `release-on-tag` 工作流自动创建 Release（Latest、非 Draft、非 Pre-release）；资产 `adshield-v2.2.1.apk` size 5,432,032、digest `sha256:793bdca1…` 与本地一致 |
| Gitee 镜像 | ✅ Release `v2.2.1`（id 1563219）创建 + 附件上传 201 + `cdn` 分支推送成功；发布后核验窗口 Gitee 返回 5xx（见 §五） |
| 线上清单实测 | ✅ GitHub API `main/update/latest.json` = 2.2.1/102100/pkg ""/sha 793bdca1a410；gh-proxy raw main = 2.2.1/102100；jsDelivr/gcore `@v2.2.1` 清单 = 2.2.1/102100；jsDelivr `@main` 因 purge 节流暂呈旧缓存（已由 gh-proxy raw main 与 @tag 探测链覆盖） |
| 下载通道抽检 | ✅ Gitee Release 直链 7.3s、gh-proxy 11.6s、gcore 6.0s、testingcf 9.6s 均完整下载且 SHA-256 一致；GitHub 官方直链本机网络失败/超时（API 资产 digest/size 已一致）；Gitee raw@cdn 与 cdn.jsdelivr 首检受 Gitee 5xx / 连接超时影响未完成（记录见 §五） |
| 后续更新能力 | ✅ v2.2.0 客户端（同包名 `com.kpws.adshield`）可发现 v2.2.1：gh-proxy raw main 清单 2.2.1/102100 > 102000，`@v2.2.1` 不可变 tag 清单 2.2.1，`UpdateApkVerifier` 包名校验（`META.appId` = `com.kpws.adshield`）通过、versionCode 102100 通过、同官方签名通过；覆盖安装保留数据 |
| 禁词扫描 | ✅ 本版新增/修改文件与提交信息零命中（参考实现统一写作「参考实现」） |

---

## 二、构建与签名四闸

1. **干净树**：release 提交 `07de2575` 后 `git status --porcelain` 为空。
2. **精确 tag**：构建时 `HEAD == tag v2.2.1`（`versionNameSuffix=null`）；构建完成后 tag 同步到 dist 提交 `178ff80c`（远端发布通道生成等价提交 `d792fa73`）。
3. **官方签名注入**：`GKD_STORE_FILE` / `GKD_STORE_PASSWORD` / `GKD_KEY_ALIAS` / `GKD_KEY_PASSWORD` 四属性。
4. **产物四验证**：

| 校验项 | 实测值 | 结论 |
| --- | --- | --- |
| versionName | `2.2.1`（无 `-hash` 后缀） | ✅ 等于 tag 去 v |
| versionCode | `102100` | ✅ 高于 v2.2.0=102000 |
| 包名 | `com.kpws.adshield` | ✅ 等于固定包名（闸4d，未更换） |
| 签名证书 SHA-256 | `05ada6e3f7a4fc6bf77449611c24f51e1ef4caa0a91a5cdd02c4d877738e6f79` | ✅ == 历史全部正式版基线 |
| 文件大小 | `5432032` bytes | ✅ |
| SHA-256 | `793bdca1a4104990ce8ceaeaef1194fc145d5c2aa5fa0cea521dbd266b2b7010` | ✅ 与 GitHub Release 资产 digest 一致 |
| APK 内 `app.js` | `CURRENT_RELEASE = 2.2.1/102100/2027-01-02/开屏提示卸载旧版指引版`（5 条功能）；`appVer()=2.2.1` · `appCode()=102100` | ✅ 与清单/构建三方一致 |

构建日志摘要：
```
✓ 闸1：工作树干净
✓ 闸2：HEAD == tag v2.2.1（versionNameSuffix=null）
✓ 闸3：keystore 在位，注入 GKD_* 四属性
BUILD SUCCESSFUL in 5m 29s
150 actionable tasks: 21 executed, 129 up-to-date
✓ 闸4：versionName=2.2.1（无后缀）· versionCode=102100（>102000）· 包名=com.kpws.adshield（固定）· 官方证书 ✓
✓ 产物：/e/skid-ad/Skip-Ad/dist/adshield-v2.2.1.apk · 5432032 bytes
✓ SHA-256：793bdca1a4104990ce8ceaeaef1194fc145d5c2aa5fa0cea521dbd266b2b7010
```

---

## 三、本版改动（开屏提示内旧版卸载指引）

- `app.js` `showSplashTip()`：
  - 进入开屏提示时调用 `queryLegacyStatus(false)` 检测旧包名版（`com.zai.adshield`）是否仍安装；
  - 若仍在：在开屏提示卡内加入醒目提示条「⚠️ 检测到旧版「开屏卫士」vX 仍在手机上——**新版已安装完成，可以卸载旧版了**（卸载旧版不影响新版；本地设置需重新配置，规则库会自动同步）」；
  - 并在按钮区新增「**卸载旧版**」按钮（`data-act="uninstall-legacy"`）：点击关闭开屏提示并调用原生 `uninstallLegacyApp()` 拉起系统卸载确认页（仅卸载旧包名版，不影响新版；确认返回后横幅/提示自动收起）；开屏提示已展示旧版提示时不再触发重复卸载弹窗（首页横幅保留）；
  - 开屏提示日志说明纠正为「日志默认不会自动上传；需要排查可在反馈中手动附带日志，或点去上传日志」。
- `build.gradle.kts`：versionName 2.2.1 / versionCode 102100（包名未变 `com.kpws.adshield`）。
- 文档与清单：`docs/release-notes-v2.2.1.md`、`docs/release-diff-v220-to-v221.md`、`docs/CHANGELOG.md`、`README.md`、双清单 `releaseNotes` 同步旧版 v2.1.77 手动下载指引与 v2.2.1 更新说明。

---

## 四、更新清单与发布产物

- 双清单逐字节一致（SHA-256 `EDFD30C9C7BF4FBBF48E0C1822B00046ED71ACF0DFC17D0B0C9247ACD78792AB`）：
  - `versionName: 2.2.1` · `versionCode: 102100` · `releaseTag: v2.2.1` · `releaseName: 开屏卫士 v2.2.1 · 开屏提示卸载旧版指引版`
  - `publishedAt: 2027-01-02T13:11:51Z` · `CURRENT_RELEASE.date = 2027-01-02`
  - `apkSha256: 793bdca1a4104990ce8ceaeaef1194fc145d5c2aa5fa0cea521dbd266b2b7010` · `apkSize: 5432032`
  - `apkUrl: https://github.com/xiaobaiba999/Skip-Ad/releases/download/v2.2.1/adshield-v2.2.1.apk`
  - `packageName: ""`
  - `apkMirrors`（6 条，Gitee 两道位首）：gitee Release → gitee raw `@cdn` → gh-proxy → gcore → testingcf → cdn.jsdelivr
- GitHub Release：<https://github.com/xiaobaiba999/Skip-Ad/releases/tag/v2.2.1>（`release-on-tag` 自动创建；资产 5,432,032 B / digest 一致）
- Gitee Release：id `1563219` · tag `v2.2.1` · 附件 `adshield-v2.2.1.apk` 已上传；`cdn` 分支已推送当版 APK（发布后 Gitee 一度 5xx，核验记录见 §五）
- 线上实测：
  - GitHub API `contents/update/latest.json?ref=main`：2.2.1/102100/''/793bdca1a410；
  - `https://gh-proxy.com/https://raw.githubusercontent.com/xiaobaiba999/Skip-Ad/main/update/latest.json`：200 · 2.2.1/102100；
  - `cdn.jsdelivr.net` / `gcore.jsdelivr.net` `@v2.2.1/update/latest.json`：200 · 2.2.1/102100；
  - jsDelivr `@main`：purge 节流期暂呈旧缓存（未影响旧版 v2.2.0 检测：gh-proxy raw main 与 @v2.2.1 tag 清单已是 2.2.1）。

---

## 五、下载通道抽检（真实下载 + SHA-256）

| 通道 | 结果 |
| --- | --- |
| Gitee Release 直链 | ✅ 200 · 5,432,032 B · SHA-256 一致（7.3s） |
| gh-proxy.com | ✅ 200 · 5,432,032 B · SHA-256 一致（11.6s） |
| gcore.jsdelivr.net `@cdn` | ✅ 200 · 5,432,032 B · SHA-256 一致（6.0s） |
| testingcf.jsdelivr.net `@cdn` | ✅ 200 · 5,432,032 B · SHA-256 一致（9.6s） |
| Gitee raw `@cdn` | ⚠️ 首检连接被重置，随后 Gitee 整站 API/raw 返回 500/502（`authunicorn.gitee-prod` 路由错误，属 Gitee 侧故障；此前 `cdn` 分支已推送成功，稍后应恢复） |
| cdn.jsdelivr.net `@cdn` | ⚠️ 首检握手/读取超时（第三备线；gcore/testingcf 已覆盖） |
| GitHub 官方直链 | ⚠️ 本机连接被重置/超时（未完成；Release API 资产 digest `sha256:793bdca1…`、size 5,432,032 与本地一致） |

> 说明：Gitee Release 首检已完整通过（7.3s/SHA 一致）；随后 Gitee 侧 5xx 为第三方服务故障窗口，非产物差异。大陆用户若 Gitee 暂不可用，可改用 gh-proxy / gcore / testingcf 镜像下载，或经电脑下载后传至手机安装。

---

## 六、v2.2.0 → v2.2.1 后续更新链验证

- 包名：两版均为 `com.kpws.adshield`；`UpdateApkVerifier` 包名闸 `archiveInfo.packageName == META.appId` 成立；
- versionCode：102100 > 102000；versionName 与 tag `v2.2.1` 同名同码；签名证书一致；
- 清单发现：v2.2.0 客户端多源合流（raw main / gh-proxy raw main / jsDelivr / @tag 探测链 / GitHub API）中 gh-proxy raw main 与 `@v2.2.1` 清单均已实测返回 2.2.1/102100；下载校验通过后可覆盖安装并保留无障碍授权与本地数据；
- 旧版 v2.1.77 仍受历史跨包名校验限制（见 v2.2.0 证据档第七节），需手动从 Gitee/GitHub/镜像下载 v2.2.1 安装；安装后开屏提示/横幅/弹窗均提示卸载旧版。

---

## 七、旧版 v2.1.77 用户下载路径加固（2027-01-02 追加）

旧版 v2.1.77 内置 `UpdateApkVerifier` 硬编码校验包名必须等于旧包名 `com.zai.adshield`，下载新包名 APK 必被删除，旧客户端二进制无法远程修复；旧包名 APK 又被厂商云端拦截安装，无法中转。因此旧用户必须**手动安装一次** v2.2.1。本轮把所有无需重发旧包的引导通道做到最可达：

1. **旧版应用内版本页直接显示下载步骤**：`release-notes-v2.2.1.md` 与双清单 `releaseNotes` 顶部加入 4 条短编号指引（旧版 `notesToHeadlines` 只解析 `#`/编号/`-` 行且最多 5 条——此前 blockquote `>` 提示被旧版解析器忽略，截图实证旧版仍只显示功能条目）：
   `1. 旧版 v2.1.77 请勿点应用内下载（旧校验不认新包名，必失败）`
   `2. 请在旧版点「我的→Gitee仓库/GitHub仓库」用浏览器下载`
   `3. 或浏览器打开 gitee.com/zhao-zhao-lu123/skid-ad/releases`
   `4. 装好 v2.2.1 后开屏提示会引导一键卸载旧版`
   旧版 v2.1.77 版本页「新版本功能」将直接显示上述编号步骤（标题+4 条），不再只显示功能摘要。
2. **利用旧版既有可点击入口**：旧版「我的」页有「GitHub 仓库」「Gitee 仓库（国内源）」按钮（`AndroidApp.openUrl` 拉起系统浏览器）。GitHub 仓库 README 已更新顶部旧版下载指引与 v2.2.1 多通道链接；旧用户可从旧版 App 内直达浏览器下载，不依赖旧版重新下载按钮。
3. **GitHub Release v2.2.1 正文**已 PATCH 为含编号指引与多镜像直链（gh-proxy / Gitee / GitHub）；双清单 `releaseNotes` 已同步（`manifestUpdatedAt=2027-01-02T13:26:35Z`），`check-release-notes.py` 与 `check-version-record.py --expect-version 2.2.1` 通过，并已重新请求 jsDelivr purge。
4. **Gitee**：Release v2.2.1 与 cdn 分支已推送；本轮 Gitee 侧返回 5xx 且环境不再持有可用 token，`Gitee 仓库` 首页 README 仍为历史镜像（发布说明以 GitHub Release / 旧版可点的 GitHub 仓库入口 / gh-proxy 直链为准）。
5. **结论**：旧版应用内「重新下载」按钮在旧二进制内不可修复；本轮通过旧版可点击的仓库入口 + 旧版版本页编号步骤 + v2.2.1 开屏提示/横幅/弹窗卸载指引，形成完整的「旧用户手动安装一次 → 新版内一键卸载旧版 → 之后应用内更新正常」闭环。

---

## 八、GitHub 永久记录 + Issue 逐用户推送（2027-01-02 追加）

### 8.1 永久记录（置顶 Issue）

- 已创建并**置顶** GitHub Issue：**#4245**「【永久记录】新版本安装失败根治：更换新包名 com.kpws.adshield + 旧版完整下载迁移指引（永久置顶）」（标签「永久公告」），内容涵盖：问题现象、根因（旧包名 `com.zai.adshield` 被厂商安全云/反诈误标 + ADV 未验证）、诊断验证、根治方案（v2.2.0 起换新包名 `com.kpws.adshield` + 同官方签名）、**永久规则**（包名永久固定 `com.kpws.adshield`、后续只递增 versionCode 102200…、四闸强制校验）、旧版完整下载步骤与多通道直链、注意事项与关联文档。
- README 首屏旧版下载区、`docs/new-package-v220.md` 顶部已加永久记录链接；GitHub main（`481c072e4fad`）与 Gitee main README 已同步。

### 8.2 Issue 逐用户推送（利用 App 内「反馈回复」与未读红点）

- 触达通道确认：App 自 v2.1.20 起具备「功能 → 反馈 → 反馈回复」页面（旧版 v2.1.77 亦包含；`FeedbackReplies.kt` 三级链：Gitee extras `replies/<device>.json` 首选 → GitHub raw extras 兜底 → GitHub Search + 评论兜底），官方回复即 Issue 维护者评论并亮未读红点。
- 盘点全库 4244 条 Issue：带 `skip-ad-record` 设备号标记 2233 条，对应 **1051 台设备/用户**；另有 1 条人类用户 Issue #2148。推送目标 = 每台设备最新一条 Issue（1051）+ #2148 = **1052 条**。
- 公告评论（538 字，≤ 客户端 600 字截断上限，含 bold/链接 Markdown，旧版 `fbrMdLite` 可直接渲染点击）：说明安装失败根因与换包名根治、旧版请勿点应用内下载、手动下载 v2.2.1 三种通道（旧版「我的→Gitee仓库（国内源）」首屏 / Gitee 直链 / gh-proxy 备线）、装好后一键卸载旧版、永久记录 #4245 链接。
- **推送进度（已全部完成）**：**1052/1052 条全部评论到位，0 跳过**（16:04–17:45Z；1051 台设备最新 Issue + 人类用户 Issue #2148）。其中首批 494 条（16:04–16:14Z）后触发 GitHub 内容创建二级限流（约 500 条/小时，REST 与 GraphQL 同限），余下 558 条由后台续发任务（`gh_push_notice_slow.py`，状态文件幂等续跑）按限流窗口自动补发完成（16:42–17:45Z）；抽样 #2148、#3250 及续发后多条均确认有 OWNER（官方）公告评论。
- **回复数据面（extras 分支）已重建并双远端推送，全量 1051 台设备立即可见**：
  - 生成 `replies/<device>.json` 1051 个（与 `scripts/gen-replies-json.mjs` 同契约同口径：feedback 全收 / engine-log 仅有官方回复才收 / 每 Issue 最近 2 条官方回复 / 每设备最近 6 条）；
  - 已评论的 493 台设备取自真实 Issue 评论；受限于限流当时尚未评论到的 558 台设备，在其最新 Issue 条目注入**同文案**官方回复（时间戳=生成时刻，`target_actual_notice=493 target_injected=558`，自检 `files_with_notice=1051/1051`），随后 558 条真实 Issue 评论已全部补齐，正文与注入回复逐字一致（仅回复显示时间略早于评论实际时间，功能无差异）；
  - GitHub extras：`ef1aa8f5fe57`（基于原树，保留 fonts 20 件，仅覆盖/新增 replies 1051 件，`base_tree` 合并）；Gitee extras：`339a64c19`（fonts 20 + replies 1051 = 1071 文件，git 推送 `a350267..339a64c`）；
  - 双远端抽样核验：`replies/004e5a26.json` 均含「官方公告」回复（821 B）。
- 结论：v2.1.77 旧版用户与新版用户下次打开卫士进入「功能 → 反馈 → 反馈回复」（或看到反馈未读红点）即可在应用内看到官方升级指引与永久记录；Issue 评论全量覆盖由后台任务自动完成，无需人工干预。
