# v2.2.0 → v2.2.1 版本差异（2027-01-02）

> 主题：新版开屏提示内直接显示旧版卸载指引 + 一键卸载旧版按钮；更新清单/Release 下载指引补强；同包名 `com.kpws.adshield` 更新链验证。

## 变更

- `skip-ad-v8/gkd-android/src/main/assets/www/app.js`
  - `showSplashTip()`：检测旧包名版（`com.zai.adshield`）是否仍安装；若仍在，在开屏提示中展示醒目的「检测到旧版开屏卫士 vX 仍在手机上——新版已安装完成，可以卸载旧版了」提示条，并追加「卸载旧版」按钮（点击后关闭开屏提示并调用原生 `uninstallLegacyApp()` 拉起系统卸载确认页，仅卸载旧包名版）；开屏提示已展示旧版提示时不再触发重复卸载弹窗（首页横幅保留）。
  - 开屏提示日志说明文案由「每 72 小时自动提交」纠正为「日志默认不会自动上传，可在反馈中手动提交或点去上传日志」。
  - `CURRENT_RELEASE` 更新为 2.2.1/102100/2027-01-02（标题「开屏提示卸载旧版指引版」）；`appVer()/appCode()` 回落值同步 2.2.1/102100。
- `skip-ad-v8/build.gradle.kts`：versionName 2.2.1 / versionCode 102100（包名仍为 `com.kpws.adshield`，官方签名不变）。
- 文档：`docs/release-notes-v2.2.1.md`、本差异档、`docs/CHANGELOG.md`、`README.md`、更新清单与 Release 正文同步旧版手动下载指引。

## 兼容性

- v2.2.0 客户端可直接应用内检测并覆盖安装 v2.2.1（同包名同签名、versionCode 102100 > 102000）。
- v2.1.77 旧版客户端因内置跨包名校验仍不能应用内升级，需手动下载 Gitee Releases 的 v2.2.1 安装包；安装后开屏提示/横幅/弹窗均会提示卸载旧版。
- 后续版本保持 `com.kpws.adshield` 不变（`CLAUDE.md §零` + `scripts/release-build.sh` 闸4d）。
