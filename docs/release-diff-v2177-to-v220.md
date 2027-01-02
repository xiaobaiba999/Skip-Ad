# v2.1.77 → v2.2.0 版本差异（2027-01-02）

> 范围：`main` 在 v2.1.77 发布证据提交 `5352b73b` 之后 → v2.2.0 发布提交（8 个功能/文档提交，合并自 `test/v2.1.78-iteration`）
> 主题：换新包名解决安装拦截 + 安装拦截整改 + 旧版卸载提示 + 上游对照优化 + 全模块比对优化

## 提交清单

| 提交 | 内容 |
| --- | --- |
| `c6ea3fc1` | fix(install)：降低安装拦截风险画像（默认关朋友圈截屏/自动上传、移除定位权限）+ 更新包落公共下载目录 + 分品牌自救指引 |
| `4686ab3b` | fix(signature)：运行时自身签名校验——非官方签名改版停用规则引擎（对照参考实现防改版冒充） |
| `52a5850c` | test(v2.1.78)：测试构建版本号 2.1.78 / 101000（后被 v2.2.0 正式化替代） |
| `98d24f6d` | perf(engine)：屏幕几何快照 / 查询节点固定 / 快照悬浮层回退（对照上游 2.6.204–2.6.226）+ 安装拦截归因分析 |
| `93e22ea0` | feat(v2.2.0)：正式版换新包名 `com.kpws.adshield` + 更新清单迁移兼容（清单 `packageName` 留空）+ 版本记录同步 2.2.0/102000 |
| `a1b1e615` | feat(v2.2.0)：新版检测旧包名 + 首页横幅/首次弹窗 + 一键系统卸载旧版 |
| `5e133ddc` | fix(engine)：补同步上游最新版修复——悬浮层权限自动申请与 WSS 授权回读提示 |
| `6ca1db58` | perf(modules)：全模块比对优化——子节点预取 / 通知静默刷新 / 特权恢复退避 + 比对矩阵 |

## 关键文件变化

- 包名与版本：`skip-ad-v8/gkd-android/build.gradle.kts`（applicationId → `com.kpws.adshield`）、`skip-ad-v8/build.gradle.kts`（2.2.0 / 102000）
- H5：`app.js`（版本记录 2.2.0/102000、旧版卸载提示横幅/弹窗/桥接调用、安装拦截自救弹窗、清单包名校验兼容）、`index.html`（ADB 命令包名同步 `com.kpws.adshield`、旧版卸载横幅、朋友圈实验开关）
- 引擎/性能：`ScreenUtils.kt` / `ActionPerformer.kt`（动作级屏幕尺寸快照 + 严格边界）、`A11yQueryContext.kt`（`QueryNodePins` + API 33+ 子节点预取）、`LearningOverlay.kt`（悬浮层回退 + 自动打开悬浮窗权限页）、`NotificationDispatcher.kt`（静默刷新）、`PrivilegeContext.kt` / `PrivilegeRecovery.kt`（WSS 回读 + 恢复退避）
- 安全：`OfficialSignaturePolicy.kt` / `OfficialSignature.kt`（运行时官方签名校验）、`A11yService.kt` / `AutomationService.kt` 入口拦截
- 桥接/状态：`WebUiBridge.kt`（`saveUpdateApkToDownloads`、`legacyAppStatus`、`uninstallLegacyApp`）、`WebUiState.kt`、`SettingsStore.kt`（默认关自动上传/朋友圈截屏）
- 清单/脚本：`scripts/update_manifest.py`（默认期望新包名、清单 `packageName` 留空迁移）、`scripts/verify-update-sources.mjs`、`scripts/release-build.sh`（新增闸4d 包名永久固定）、`scripts/test_update_manifest.py`、`CLAUDE.md`（§零 包名永久固定）
- 文档：`docs/install-block-mitigation-v2178.md`、`docs/install-block-analysis-20270102.md`、`docs/upstream-optimization-20270102.md`、`docs/new-package-v220.md`、`docs/module-audit-20270102.md`、`docs/release-notes-v2.2.0.md`

## 测试与验证

- `:gkd-app:compileAndroidMain`：BUILD SUCCESSFUL（多轮改动后均通过）
- 新增单测：`ScreenGeometryTest` 6/6、`QueryNodePinsTest` 3/3、`OfficialSignaturePolicyTest` 6/6；既有 Robolectric 2 例因本机缺 `android-all` 缓存失败（环境限制，与改动无关）
- `check-appjs.sh`、`check-version-record.py`、`py_compile`、`node --check`：通过
- 正式构建：`scripts/release-build.sh 2.2.0` 四闸（含新增包名闸 4d）+ 产物体积/哈希见发布证据档
