# v2.2.0 换新包名（com.kpws.adshield）与旧用户迁移说明（2027-01-02）

> 永久记录（GitHub 置顶 Issue，永久保留）：<https://github.com/xiaobaiba999/Skip-Ad/issues/4245>

## 一、背景与诊断结论

- 2026-12-25 起，旧包名 `com.zai.adshield` 的新版本 APK 在小米 / Redmi 澎湃OS 4（以及同期华为、荣耀、一加等）安装时被系统拦截：「发现风险：该应用为诈骗应用，已禁止安装」+「开发者未验证」；
- 关安全守护、断网、换下载渠道均无效；v2.1.78 整改版（关朋友圈截屏、关自动上传、移除定位、加官方签名校验）同包名同签名仍被拦；
- **诊断验证（2027-01-02）**：用与正式版相同源码+官方签名、仅更换包名为 `com.kpws.adshield` 的诊断包（`adshield-v2.1.78-pkgdiag.apk`，应用名「开屏卫士诊断」）在小米澎湃OS 4 上**直接安装成功**，与旧版并存互不覆盖。
- **结论**：拦截绑定的是旧包名 `com.zai.adshield` 的云端风险/涉诈标记（叠加 ADV 未验证），不是 APK 文件或功能缺陷。换用全新包名 + 同一官方签名即可恢复正常安装。

## 二、v2.2.0 变更内容

1. **applicationId**：`com.zai.adshield` → **`com.kpws.adshield`**（`skip-ad-v8/gkd-android/build.gradle.kts`）；应用名保持「开屏卫士 / Skip-Ad Guardian」；官方签名证书不变（SHA-256 `05ada6e3…738e6f79`）。
2. **版本**：`versionName 2.2.0` / `versionCode 102000`（`skip-ad-v8/build.gradle.kts`）；H5 fallback 同步 `appVer()=2.2.0` / `appCode()=102000`。
3. **旧版卸载提示（v2.2.0 追加）**：
   - 原生桥新增 `legacyAppStatus()`（检测旧包名 `com.zai.adshield` 是否仍安装及版本号）与 `uninstallLegacyApp()`（拉起系统卸载确认页卸载旧包名版，仅作用于旧包名，不影响新版）；
   - H5 新增首页横幅「新版已安装，可以卸载旧版「开屏卫士」vX 了 + 卸载旧版」；进入新版后自动弹窗「新版已安装完成 / 卸载旧版不影响新版 / 卸载前请先用新版开启无障碍」并提供「卸载旧版 / 稍后再卸」；开屏提示在场时自动让位，关闭开屏提示后补弹；
   - 回前台（含从系统卸载页返回）重新检测：旧版已卸载则横幅与弹窗自动消失；旧版仍存在时横幅常驻可随时点击卸载。
4. **H5 硬编码包名同步**：
   - `index.html` 中 ADB 授权 / 无障碍豁免命令的 `com.zai.adshield` 全部改为 `com.kpws.adshield`（新装用户按帮助执行命令才有效）；
   - `app.js` 更新清单包名校验同时接受 `com.kpws.adshield` 与旧 `com.zai.adshield`（并继续放行空包名，见下）。
5. **更新清单迁移兼容**：
   - `scripts/update_manifest.py` 默认 `--expect-package` 改为 `com.kpws.adshield`（仍严格校验 APK 实际包名）；
   - 产出清单的 `packageName` 字段**留空**：旧包名客户端（v2.1.77）的 `NewVersion.validated()` 与 H5 `fetchLatestBrowser()` 对空包名放行，因此旧版能收到 v2.2.0 更新提示并下载新包名 APK；新包名客户端同样放行；
   - `scripts/verify-update-sources.mjs` 清单契约接受新/旧包名（空包名继续放行）。
6. **运行时自签名校验**（v2.1.78 已加）继续生效：官方证书 `05ada6e3…` 不变，新包名正式版与诊断包均通过校验；非官方签名改版仍被停用规则引擎。
7. **上游对照优化**（同日提交 `98d24f6d`）：屏幕几何快照、查询节点固定、快照悬浮层回退等一并包含在 v2.2.0 中。

## 三、用户影响与迁移步骤

### 新用户
- 直接安装 v2.2.0 APK（包名 `com.kpws.adshield`），手机只出现一个「开屏卫士」，不再触发旧包名拦截。

### 旧版 v2.1.77 用户（包名 `com.zai.adshield`）
1. 旧版 v2.1.77 继续可正常使用；当更新清单更新到 v2.2.0 后，旧版检查更新会提示 2.2.0（清单包名留空，旧版校验放行）；
2. **⚠️ 重要：v2.1.77 应用内下载无法完成跨包名升级**——旧版本内置 `UpdateApkVerifier` 校验安装包包名必须等于当前运行包名 `com.zai.adshield`，而 v2.2.0 是新包名 `com.kpws.adshield`，因此旧版下载完成后会提示「安装包身份不符（不是开屏卫士的安装包）」并自动删除安装包，重试无效（旧版客户端已冻结，无法远程修改其校验代码）。**请直接用浏览器从 Gitee Releases 手动下载安装 v2.2.0**：
   - 下载页：<https://gitee.com/zhao-zhao-lu123/skid-ad/releases/tag/v2.2.0>
   - 直链：<https://gitee.com/zhao-zhao-lu123/skid-ad/releases/download/v2.2.0/adshield-v2.2.0.apk>
   - （GitHub Releases 同为官方源：<https://github.com/xiaobaiba999/Skip-Ad/releases/tag/v2.2.0>）
3. 下载后点击安装 → 因包名不同，系统**按新应用安装**，不会覆盖旧版（桌面暂时出现两个「开屏卫士」）；
4. 打开新版 → 按引导重新开启无障碍服务（新包名需重新授权，属正常）；新版检测到旧版仍安装会弹窗提示「新版已安装完成，可以卸载旧版了」（首页同时有常驻横幅），点「卸载旧版」直接拉起系统卸载确认页；
5. 确认新版正常后卸载旧版「开屏卫士」，只保留新版；旧版卸载后横幅与弹窗自动消失；
6. 需要重新设置的本地数据：白名单、自定义规则、跳过统计、部分开关（新包名是全新应用沙箱，无法读取旧版私有数据）；订阅规则由内置订阅 + 每日同步自动恢复，无需手动配置。
7. 安装 v2.2.0 之后：后续版本继续使用同一包名 `com.kpws.adshield` + 同一官方签名，应用内检查更新、下载校验（包名与当前一致）与覆盖安装恢复正常。

### 旧包名 `com.zai.adshield` 后续处理
- 不再作为主分发通道；旧包名的反诈/厂商申诉材料（`e:\skid-ad\申诉材料-开屏卫士`）可继续用于申诉解封，避免旧版用户下载到被拦截的版本；
- 旧版 v2.1.77 仍可从历史 Release 获取，但新用户一律引导安装 v2.2.0 新包名版。

## 四、正式发布 v2.2.0 检查清单（待执行）

1. 提交发布树（版本号、发布说明 `docs/release-notes-v2.2.0.md` 含裸行 `versionCode: 102000`、README、差异档）→ 打 tag `v2.2.0`；
2. `scripts/release-build.sh 2.2.0` 四闸构建（官方签名证书、versionName 无后缀、versionCode 102000 > 历史最大 100900）；
3. GitHub Release 上传 APK + 发布说明；Gitee 同步 Release 与 `cdn` 分支镜像；
4. `scripts/update_manifest.py --version-code 102000` 生成清单（默认期望包名 `com.kpws.adshield`、清单 `packageName` 留空）→ 同步写入 `update/latest.json` 与 `skip-ad-v8/update/latest.json`；
5. 核验更新清单可达、Gitee/GitHub 通道、旧版 v2.1.77 能读到 2.2.0 提示；
6. 发布后通知旧用户：安装新版后卸载旧版；新用户直接装 v2.2.0。

## 五、验证记录

- `check-appjs.sh`：通过（语法解析 + 顶层执行 + 关键符号 14 项在场 + JS 对话框禁令零调用）。
- `scripts/check-version-record.py`：通过（构建 v2.2.0/102000 ↔ 页面记录 v2.2.0/102000/2027-01-02 同名同码；清单 v2.1.77 落后属发布中状态，仅告警）。
- `scripts/test_update_manifest.py`：**0 failures**；33 errors 均为 Windows 环境 ISO 时间戳作文件名含冒号（`OSError: [Errno 22]`，v2.1.76 发布证据档已记录的同款环境限制），其中版本记录闸 `TestVersionRecordGate` 相关用例已随 `CURRENT_RELEASE` 同步后转绿（同名同码/日期非未来等断言通过）。
- `node --check app.js` / `node --check scripts/verify-update-sources.mjs` / `py_compile` 清单脚本：通过。
- `:gkd-app:compileAndroidMain`（旧版卸载提示桥接改动后）：**BUILD SUCCESSFUL**（2m 8s，41 tasks）。
- 本日上游优化测试：见 `docs/upstream-optimization-20270102.md`（6/6 + 3/3 通过）。
- 新包名测试构建（v2.2.0 / 102000 / 官方签名）与真机安装验证：见提交记录/最终交付消息。
