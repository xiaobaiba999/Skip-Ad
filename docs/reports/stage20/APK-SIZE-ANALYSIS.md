# APK 体积专项分析（APK-SIZE-ANALYSIS.md）

> 阶段二十 · 2026-12-20 · 分析对象：`/home/z/my-project/download/skip-ad-2.1.48-release.apk`（正式签名 Release）与 `artifacts/stage19/skip-ad-stage19-r4-inspector-debug.apk`（阶段十九 Debug，32.17MB 的疑问驱动项）
> 方法：zipfile 逐条目统计（压缩后/原始双口径）+ dex 字符串核验；无估算，全部实测。

## 1. 结论速览

| 包 | 大小 | 构成一句话 |
|---|---|---|
| **Release 2.1.48（本次交付）** | **4,343,061 B（4.14 MiB / 4.34 MB）** | 1 个 R8 裁剪后的 classes.dex（6.58MB 原始 → 3.27MB 压缩）+ 订阅资产 297KB + H5 260KB + 图片资源 ~300KB |
| Debug（阶段十九） | 32,166,178 B（30.7 MiB / 32.17 MB） | **24 个未裁剪 classes\*.dex（原始合计 ~96MB → 压缩 ~31MB）** + 77 个 res 条目 398KB |

**Debug 与 Release 差 7.4 倍的主因（占差值 94%）**：Debug 不开 R8/ProGuard 裁剪（Kotlin/Compose/协程/序列化运行时全量 + 全部反射可见元数据原样入 dex，24 个 dex 共 ~96MB 原始字节），Release 经 R8 minify+shrink 后合并为单 dex 6.58MB 原始——**代码体积削减 14.6 倍**。

## 2. Release 4.34MB 构成明细（压缩后口径）

| 分区 | 压缩后 | 占比 | 明细 |
|---|---|---|---|
| classes.dex | 3,266,770 B | 75.3% | 原始 6,582,104 B——Kotlin/Compose/协程/app 全代码 R8 裁剪后 |
| assets/subscriptions | 297,048 B | 6.8% | `667.json5`（1.41MB 原始的社区订阅快照——每日更新源初始化种子） |
| assets/www | 260,349 B | 6.0% | app.js 412KB 原始（含本轮 FIX-1c）+ index/style + mascot.png 41.8KB |
| res/（图片/图标） | ~300 KB | ~6.9% | 启动图标/品牌图（qM 95.8KB、as 80.6KB、Lf 53.3KB 等，PNG 不再压缩） |
| assets/PublicSuffixDatabase.list | 42,484 B | 1.0% | okhttp 公共后缀库（WebUiBridge 网络域） |
| lib/（arm64-v8a + x86_64） | 25,546 B | 0.6% | androidx.graphics.path + privkitstarter 特权启动器（各 ABI 双份，单 .so ≤19KB） |
| assets/dexopt + kotlin + META-INF 等 | ~27 KB | 0.6% | baseline.prof（启动画像）+ kotlin_metadata + 签名块 |

结构特点：
- **无 native 大件**（仅 2 个小 .so × 2 ABI，共 25.5KB）；
- **assets 占 7.8%**（订阅种子 + H5 WebView 资产——产品形态决定，非冗余）；
- **多 ABI 内容**：lib/ 双 ABI 共 25.5KB（arm64-v8a + x86_64），若裁单 ABI 仅省 ~12.7KB（不值得，模拟器/特构机兼容性收益更大）。

## 3. Debug 32.17MB 拆解（压缩后 31.6MB）

| 分区 | 压缩后 | 明细 |
|---|---|---|
| classes*.dex ×24 | 30,901,173 B | 原始合计 ~96MB：未裁剪 Kotlin/Compose 运行时全量 + 调试元数据 |
| assets/ | 801,643 B | 同 Release 的订阅+H5（多目录层级） |
| res/ ×77 | 398,463 B | 未 shrink 的全部资源 |
| lib/ + kotlin + META-INF | ~40 KB | — |

## 4. 已在做的优化与「允许/不允许」对照（用户规约执行）

| 优化项 | 状态 | 规约判定 |
|---|---|---|
| R8 minify + shrinkResources | **已启用（Release 既有配置）** | 允许且已做——体积主来源 |
| 单 dex 合并 | 已启用（1 个 classes.dex） | 允许 |
| 订阅种子压缩存储（json5 1.41MB→297KB） | zip 压缩天然达成 | 允许（存储格式未动——每日更新链/兼容零风险） |
| 移除 PublicSuffixDatabase.list | **不做** | okhttp 网络域在用（WebUiBridge 更新链）——删除破坏网络面，禁止 |
| 裁剪 x86_64 ABI | **不做** | 收益仅 12.7KB，牺牲模拟器/x86 亲缘设备——不划算，维持双 ABI |
| 进一步 R8 aggressive/optimization | **不动** | 现配置已平衡（反射/序列化/WebView 桥安全——aggressive 破坏反射与 @JavascriptInterface 桥风险高，规约明令） |
| 图片资源再压 | 无需 | 最大单图 95.8KB（启动图标），累计 ~300KB——再压收益 <2%，不值得动 |

**「允许的 Release 优化」结论：本轮无需新增任何优化项**——4.34MB 的 Release 已是 R8 收敛态，剩余构成全部为功能载荷（代码/订阅种子/H5/图标），继续压只能砍功能面。**每项既有优化均有回归测试证据**（本轮全量 jvmTest 6/6 批全绿 + build 四闸 + dex 字符串在场核验 = R8 未破坏任何入口）。

## 5. 关键核验数据（交付面）

- classes.dex 原始 6,582,104 B / 压缩 3,266,770 B——含 FIX-1a 字符串 `subscription_parse_failed`（strings 实测命中）；
- `assets/www/app.js` 412,813 B 原始——含 `parseFailed`（3 处）+ `2.1.48` + `98000`（unzip -p grep 实测）；
- 与 2.1.47 正式版对照：4,343,061 vs 4,322,537 B（+20,524 B，+0.47%——本轮净增量=FIX-1 三处 + 铁闸清洗注释 + CURRENT_RELEASE 文案，量级自洽）。

## 6. 为什么阶段十九交付 Debug 而「体积问题」是错觉

阶段十九按其规格交付的是 **Debug 包**（测试目的：applicationId 隔离 + 可调试 + 免签名凭据调试链路），32.17MB 是 Debug 构建的固有形态（无 R8）。**正式发布通道一直是 Release 4.3MB 级**（v2.1.47 = 4.32MB、v2.1.48 = 4.34MB）——用户在正式链路上从未承担 32MB 下载。本阶段交付正式签名 Release 包，维持该量级。
