/* E2E stub-bridge：复刻 WebUiBridge 的最小面（服务端注入——测试真实 www 资产）。
 * v2.1.1 固化（此前各轮会话 ad-hoc 重写——本文件入库后 E2E 一致复用）。
 * - KV 以 localStorage 持久化（复刻 SharedPreferences 跨 reload 语义）
 * - netGetUpdateAsync 经 __netCb 异步回清单（可注入版本/延迟/失败）
 * - Date.now 垫片：window.__timeOffsetMs 可推进时钟（30 分钟回前台再检查测试）
 * - window.__e2e 计数器：netGetUpdateAsync 调用次数等断言用
 */
"use strict";
(function () {
  // —— 时钟垫片（必须在 app.js 之前装好）——
  const RealDate = Date;
  const shimNow = () => RealDate.now() + (window.__timeOffsetMs || 0);
  function ShimDate(arg) {
    if (!(this instanceof ShimDate)) return new ShimDate(arg).toString();
    if (arg === undefined) arg = shimNow();
    return new RealDate(arg);
  }
  ShimDate.prototype = RealDate.prototype;
  ShimDate.now = shimNow;
  Object.setPrototypeOf(ShimDate, RealDate);
  window.Date = ShimDate;
  window.__timeOffsetMs = 0;

  const kv = {
    get(k) {
      const v = localStorage.getItem("stubkv_" + k);
      return v === null ? "" : v;
    },
    set(k, v) {
      localStorage.setItem("stubkv_" + k, String(v));
    },
  };

  // E2E 控制与断证面
  window.__e2e = {
    updateCalls: 0,          // netGetUpdateAsync 次数
    manifest: null,          // 当前应答清单（null = 沿默认）
    failUpdate: false,       // true = 全部源失败
    respondDelayMs: 0,       // 应答延迟
    progressOverride: null,  // v2.1.2：updateProgress 应答覆写（null = 默认 idle；localStorage 持久化跨 reload——在途接续测试用）
    cancelCalls: 0,          // v2.1.2：cancelUpdateDownload 调用计数
    startDownloadCalls: 0,   // v2.1.2：startUpdateDownload 调用计数
  };
  // v2.1.2：progressOverride 跨 reload 持久化（模拟原生单例的进程内状态）
  try {
    const persisted = localStorage.getItem("stubkv_progressOverride");
    if (persisted) window.__e2e.progressOverride = JSON.parse(persisted);
  } catch (e) {}
  window.__e2e.setProgress = (obj) => {
    window.__e2e.progressOverride = obj;
    try {
      if (obj) localStorage.setItem("stubkv_progressOverride", JSON.stringify(obj));
      else localStorage.removeItem("stubkv_progressOverride");
    } catch (e) {}
  };

  const DEFAULT_MANIFEST = {
    ok: true, hasRelease: true,
    tag: "v9.9.9", versionName: "9.9.9", versionCode: 99999,
    publishedAt: "2026-12-03T00:00:00Z",
    url: "https://github.com/xiaobaiba999/Skip-Ad/releases/tag/v9.9.9",
    notes: "# 开屏卫士 v9.9.9 · E2E 测试版\n## 更新内容\n- E2E 首见横幅测试\n- 回前台再检查测试",
    apkUrl: "https://github.com/xiaobaiba999/Skip-Ad/releases/download/v9.9.9/adshield-v9.9.9.apk",
    apkMirrors: ["https://ghfast.top/https://github.com/xiaobaiba999/Skip-Ad/releases/download/v9.9.9/adshield-v9.9.9.apk"],
    apkFileName: "adshield-v9.9.9.apk", apkMB: 3.5, apkSize: 3622599,
    apkDigest: "sha256:e2e0000000000000000000000000000000000000000000000000000000000000",
  };

  function respondAsync(cbName) {
    const delay = window.__e2e.respondDelayMs || 0;
    setTimeout(() => {
      const payload = window.__e2e.failUpdate
        ? { ok: false, error: "全部源失败（E2E 注入）" }
        : (window.__e2e.manifest || DEFAULT_MANIFEST);
      try { window.__netCb(cbName, payload); } catch (e) { /* 页面已翻篇 */ }
    }, delay);
  }

  window.AndroidApp = {
    // —— 基础身份 ——
    versionName: () => "2.1.7",
    versionCode: () => "90200",
    bootOk: () => { window.__e2e.bootOkCount = (window.__e2e.bootOkCount || 0) + 1; },

    // —— KV（localStorage 持久化）——
    kvGet: (k) => kv.get(k),
    kvSet: (k, v) => kv.set(k, v),

    // —— 服务/开关状态 ——
    isServiceRunning: () => true,
    a11yEnabledInSettings: () => true,
    isMasterOn: () => true,
    setMasterOn: () => true,
    setStateBool: (k, v) => {
      (window.__e2e.stateBoolCalls ||= []).push([k, v]);
      return true;
    },
    subState: () => window.__e2e.subStateOverride || '{"ok":true}',
    isBatteryWhitelisted: () => true,
    requestBatteryWhitelist: () => ({ ok: true }),
    notifPermGranted: () => true,
    postNotify: () => ({ ok: true }),
    openNotifSettings: () => ({ ok: true }),
    openUrl: () => ({ ok: true }),
    openKeepAliveTarget: () => ({ ok: true }),
    openInstallPerm: () => ({ ok: true }),
    installUpdate: () => ({ ok: true, reason: "" }),
    tryAutoRevive: () => ({ ok: true }),
    tryAutoReviveDeep: () => ({ ok: true }),
    autoRestoreHandled: () => true,

    // —— 数据面 ——
    whitelistJson: () => "[]",
    // v2.1.26 字体面 E2E mock（17 款目录——七分类折叠列表/芯片/示例预览/
    // 穹顶开关验证用；__e2e.fontListOverride 可覆写）：
    fontListJson: () => {
      if (window.__e2e && window.__e2e.fontListOverride) {
        return JSON.stringify(window.__e2e.fontListOverride);
      }
      const mk = (id, name, cat, file, size, license, state) =>
        ({ id, name, desc: "E2E·" + name, category: cat, file, size, license, state, imported: false });
      const items = [
        mk("shs", "思源黑体", "黑体", "SourceHanSans-CN.ttf", 8097964, "OFL 1.1", "ready"),
        mk("lxxh", "霞鹜新晰黑", "黑体", "LXGWNeoXiHei.ttf", 2041164, "OFL 1.1", "ready"),
        mk("jyyt", "975 圆体", "圆体", "LXGW975YuanSC-400W.ttf", 14525950, "OFL 1.1", "none"),
        mk("shsong", "思源宋体", "宋体", "SourceHanSerifCN-Bold.ttf", 14647332, "OFL 1.1", "ready"),
        mk("hwmc", "汇文明朝体·修正版", "宋体", "HuiwenMingchao-Improved.ttf", 24866404, "CC0 1.0", "none"),
        mk("zqfs", "朱雀仿宋", "宋体", "ZhuqueFangsong-Regular.ttf", 8824084, "OFL 1.1", "none"),
        mk("zkxw", "站酷小薇体", "宋体", "ZCOOLXiaoWei-Regular.ttf", 6313808, "OFL 1.1", "none"),
        mk("lxwk", "霞鹜文楷 Lite", "楷体", "LXGWWenKaiLite-Regular.ttf", 13949472, "OFL 1.1", "ready"),
        mk("msz", "马善政楷书", "楷体", "MaShanZheng-Regular.ttf", 5857936, "OFL 1.1", "none"),
        mk("lct", "龙藏体", "手写", "LongCang-Regular.ttf", 5162508, "OFL 1.1", "none"),
        mk("zmx", "志莽行书", "手写", "ZhiMangXing-Regular.ttf", 4063532, "OFL 1.1", "none"),
        mk("ljmc", "柳建毛草", "手写", "LiuJianMaoCao-Regular.ttf", 4951804, "OFL 1.1", "none"),
        mk("dyh", "得意黑", "标题", "SmileySans-Oblique.ttf", 2629764, "OFL 1.1", "ready"),
        mk("shshy", "思源黑体·特重", "标题", "SourceHanSansCN-Heavy.otf", 8785564, "OFL 1.1", "ready"),
        mk("zkqk", "站酷庆科黄油体", "标题", "ZCOOLQingKeHuangYou-Regular.ttf", 8328684, "OFL 1.1", "none"),
        mk("zkl", "站酷快乐体", "特色", "ZCOOLKuaiLe-Regular.ttf", 1514968, "OFL 1.1", "none"),
        mk("fhxz", "缝合像素", "特色", "FusionPixel-12px.ttf", 7316996, "OFL 1.1", "none"),
      ];
      return JSON.stringify({ ok: true, items: items });
    },
    fontProgressJson: () => JSON.stringify(window.__e2e.fontProgressOverride || { active: false }),
    fontDownloadAsync: (payload, cbName) => {
      window.__e2e.fontDownloadCalls = (window.__e2e.fontDownloadCalls || 0) + 1;
      try { window.__e2e.lastFontDownload = JSON.parse(payload); } catch (e) {}
      setTimeout(() => window.__netCb(cbName, { ok: true, queued: true }), 0);
    },
    fontDelete: () => JSON.stringify({ ok: true }),
    whitelistAdd: () => ({ ok: true }),
    whitelistRemove: () => ({ ok: true }),
    energyStats: () => '{"events":0,"scans":0}',
    deviceInfo: () => JSON.stringify({ brand: "E2E", model: "E2E-Device", os: "Android 17", sdk: 37, version: "v2.1.26", versionCode: 93000 }),
    appIconDataUrls: () => "{}",
    keepAliveItems: () => "[]",
    engineLogDetailJson: () => "null",
    buildLogReport: () => '{"ok":true,"sections":{}}',
    crashDump: () => "",
    updateProgress: () => JSON.stringify(
      window.__e2e.progressOverride || { state: "idle" },
    ),
    startUpdateDownload: () => {
      window.__e2e.startDownloadCalls++;
      return JSON.stringify({ ok: true });
    },
    // v2.1.2：取消通道（断言面：cancelCalls 计数；取消后自动落到 failed(已取消) 态）
    cancelUpdateDownload: () => {
      window.__e2e.cancelCalls++;
      window.__e2e.setProgress({
        state: "failed",
        err: "已取消下载（断点已保留，再点「重新下载」从断点继续）",
      });
      return JSON.stringify({ ok: true });
    },

    // —— 异步网面（netCb 协议）——
    netGetUpdateAsync: (cbName) => {
      window.__e2e.updateCalls++;
      respondAsync(cbName);
    },
    feedbackContextAsync: (cbName) => {
      setTimeout(() => window.__netCb(cbName, { ok: true, apps: [], recent: [] }), 0);
    },
    submitFeedbackAsync: (payload, cbName) => {
      try { window.__e2e.lastFeedback = JSON.parse(payload); } catch (e) {}
      setTimeout(() => window.__netCb(cbName, { ok: true, number: 9999, url: "https://example.com/9999" }), 0);
    },
    netPostIssueAsync: (payload, cbName) => {
      setTimeout(() => window.__netCb(cbName, { ok: true, number: 9998 }), 0);
    },

    // —— v2.1.4/v2.1.5 自定义规则（localStorage 持久化——复刻本地订阅跨 reload 语义）——
    // E2E 断言面：__e2e.customRuleCalls（upsert/remove/toggle 计数）+ customRulesJson 快照 + lastUpsert 原始 payload
    customRulesJson: () => {
      let rules = [];
      try { rules = JSON.parse(localStorage.getItem("stubkv_customRules") || "[]"); } catch (e) {}
      return JSON.stringify({ ok: true, localEnabled: true, rules: rules });
    },
    customRuleUpsertAsync: (payload, cbName) => {
      window.__e2e.customRuleCalls = (window.__e2e.customRuleCalls || 0) + 1;
      let p = null;
      try { p = JSON.parse(payload); } catch (e) {}
      window.__e2e.lastUpsert = p;
      if (!p || !p.json5) {
        setTimeout(() => window.__netCb(cbName, { ok: false, error: "参数解析失败" }), 0);
        return;
      }
      let group = null;
      try { group = JSON.parse(p.json5); } catch (e) {}
      if (!group || !group.name || !Array.isArray(group.rules) || !group.rules.length) {
        setTimeout(() => window.__netCb(cbName, { ok: false, error: "规则校验失败（组名/规则缺失）" }), 0);
        return;
      }
      const scope = p.scope === "global" ? "global" : "app";
      const appId = scope === "app" ? (p.appId || "") : "";
      let rules = [];
      try { rules = JSON.parse(localStorage.getItem("stubkv_customRules") || "[]"); } catch (e) {}
      let entry = (p.groupKey >= 0)
        ? rules.find(r => r.scope === scope && r.appId === appId && r.groupKey === p.groupKey)
        : null;
      if (entry) {
        entry.groupName = "自定义·" + group.name;
        entry.actionCd = group.actionCd || 2000;
        entry.actionMaximum = group.actionMaximum || 6;
        entry.rules = group.rules.map((r, i) => ({ key: r.key != null ? r.key : i, name: r.name || "", action: r.action || "click", preKeys: r.preKeys || null, matches: r.matches || [], swipeArg: r.swipeArg || null }));
      } else {
        const key = rules.reduce((m, r) => Math.max(m, r.groupKey), 0) + 1;
        entry = {
          scope: scope,
          appId: appId,
          appLabel: appId ? "应用" + appId : "",
          groupKey: key,
          groupName: "自定义·" + group.name,
          remark: group.name,
          enabled: true,
          invalid: false,
          actionCd: group.actionCd || 2000,
          actionMaximum: group.actionMaximum || 6,
          rules: group.rules.map((r, i) => ({ key: r.key != null ? r.key : i, name: r.name || "", action: r.action || "click", preKeys: r.preKeys || null, matches: r.matches || [], swipeArg: r.swipeArg || null })),
        };
        if (scope === "global") entry.matchAnyApp = group.matchAnyApp === true;
        rules.push(entry);
      }
      localStorage.setItem("stubkv_customRules", JSON.stringify(rules));
      setTimeout(() => window.__netCb(cbName, { ok: true, name: "自定义·" + group.name }), 0);
    },
    customRuleRemoveAsync: (target, cbName) => {
      window.__e2e.customRuleCalls = (window.__e2e.customRuleCalls || 0) + 1;
      let t = null;
      try { t = JSON.parse(target); } catch (e) {}
      let rules = [];
      try { rules = JSON.parse(localStorage.getItem("stubkv_customRules") || "[]"); } catch (e) {}
      const next = rules.filter((r) => !(r.scope === t.scope && r.appId === (t.appId || "") && r.groupKey === t.groupKey));
      localStorage.setItem("stubkv_customRules", JSON.stringify(next));
      setTimeout(() => window.__netCb(cbName, { ok: true, removed: rules.length - next.length }), 0);
    },
    customRuleToggleAsync: (target, cbName) => {
      window.__e2e.customRuleCalls = (window.__e2e.customRuleCalls || 0) + 1;
      let t = null;
      try { t = JSON.parse(target); } catch (e) {}
      let rules = [];
      try { rules = JSON.parse(localStorage.getItem("stubkv_customRules") || "[]"); } catch (e) {}
      rules.forEach((r) => {
        if (r.scope === t.scope && r.appId === (t.appId || "") && r.groupKey === t.groupKey) {
          r.enabled = !!t.enable;
        }
      });
      localStorage.setItem("stubkv_customRules", JSON.stringify(rules));
      setTimeout(() => window.__netCb(cbName, { ok: true }), 0);
    },

    // —— v2.1.5 快照选点（GKD 快照建规则路线）——
    // E2E 断言面：__e2e.snapToggleCalls / lastSnapshotNodesReq / snapClearCalls
    // v2.1.19：快照面 localStorage 化（stubkv_snapshots）——列表/单删/清空三 API
    // 同源一致（单删/清空后列表实时反映，与原生 DB+文件同语义）。
    snapshotCaptureEnabled: () => localStorage.getItem("stubkv_snapCap") === "1",
    setSnapshotCaptureEnabled: (on) => {
      window.__e2e.snapToggleCalls = (window.__e2e.snapToggleCalls || 0) + 1;
      localStorage.setItem("stubkv_snapCap", on ? "1" : "0");
    },
    snapshotListAsync: (cbName) => {
      const now = Date.now();
      let items = [];
      try { items = JSON.parse(localStorage.getItem("stubkv_snapshots")); } catch (e) {}
      if (!items || !items.length) {
        items = [
          { id: now - 300000, appId: "com.demo.adapp", appLabel: "演示广告应用", activity: ".SplashAd" },
          { id: now - 900000, appId: "com.other.app", appLabel: "其他应用", activity: ".Main" },
        ];
        localStorage.setItem("stubkv_snapshots", JSON.stringify(items));
      }
      setTimeout(() => window.__netCb(cbName, { ok: true, items }), 0);
    },
    snapshotNodesAsync: (id, cbName) => {
      window.__e2e.lastSnapshotNodesReq = id;
      const nodes = [
        { text: "跳过 3", desc: false, clickable: true, w: 120, h: 48 },
        { text: "跳过", desc: false, clickable: true, w: 80, h: 40 },
        { text: "立即下载", desc: false, clickable: true, w: 220, h: 64 },
        { text: "广告", desc: true, clickable: false, w: 300, h: 90 },
      ];
      setTimeout(() => window.__netCb(cbName, { ok: true, appId: "com.demo.adapp", appLabel: "演示广告应用", captureAt: id, nodes }), 0);
    },
    // R5（阶段十八）：详情视图的截图直显最小面（1×1 PNG data URL——真实
    // 形态走 snapshotImageAsync 返回的 data:image/jpeg;base64 链路；此处只为
    // 让 openSnapNodes 的分享入口/截图区在 E2E 中真实渲染，不做图像内容断言）。
    snapshotImageAsync: (id, cbName) => {
      setTimeout(() => window.__netCb(cbName, {
        ok: true,
        img: "data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAAAAEAAAABCAYAAAAfFcSJAAAADUlEQVR42mNkYPhfDwAChwGA60e6kgAAAABJRU5ErkJggg==",
        w: 1, h: 1,
      }), 0);
    },
    // v2.1.19 单删与一键清空（与列表同源 stubkv_snapshots）
    snapshotDeleteAsync: (id, cbName) => {
      let items = [];
      try { items = JSON.parse(localStorage.getItem("stubkv_snapshots") || "[]"); } catch (e) {}
      const next = items.filter(x => x.id !== id);
      localStorage.setItem("stubkv_snapshots", JSON.stringify(next));
      setTimeout(() => window.__netCb(cbName, { ok: true }), 0);
    },
    snapshotClearAsync: (cbName) => {
      window.__e2e.snapClearCalls = (window.__e2e.snapClearCalls || 0) + 1;
      let count = 0;
      try { count = (JSON.parse(localStorage.getItem("stubkv_snapshots") || "[]") || []).length; } catch (e) {}
      localStorage.setItem("stubkv_snapshots", "[]");
      setTimeout(() => window.__netCb(cbName, { ok: true, count }), 0);
    },
    // —— R5（阶段十八）快照分享——
    // 断言面：__e2e.snapShareCalls / __e2e.lastSnapShareReq；
    // 行为注入 __e2e.snapShareBehavior：'ok'（默认）| 'missing'（快照不存在）
    // | 'oversize'（超体量闸）| 'nolaunch'（无接收应用/拉起失败）——
    // 错误文案与 WebUiBridge.snapshotShareAsync 逐字对齐（E2E 断言用）。
    snapshotShareAsync: (id, cbName) => {
      window.__e2e.snapShareCalls = (window.__e2e.snapShareCalls || 0) + 1;
      window.__e2e.lastSnapShareReq = id;
      const behavior = window.__e2e.snapShareBehavior || "ok";
      let resp;
      if (behavior === "missing") resp = { ok: false, error: "快照不存在或已被删除" };
      else if (behavior === "oversize") {
        resp = { ok: false, error: "快照包 61MB 超过分享上限 50MB——截图可能异常，请删除这张快照后重新拍一张" };
      } else if (behavior === "nolaunch") {
        resp = { ok: false, error: "无法调起分享面板——设备上没有能接收 zip 的应用" };
      } else resp = { ok: true };
      setTimeout(() => window.__netCb(cbName, resp), 0);
    },

    // v2.1.40 树浏览（阶段十九补桩——既有 E2E 桩缺口：此前仅
    // snapshotNodesAsync/ImageAsync/ShareAsync 在桩面，树浏览折叠区
    // E2E 从未覆盖；R4 兼容回归需要）。输出格式对齐
    // SnapshotTreeRender：nm/vid/text/desc/clk/w/h/kids/{more:N}。
    snapshotTreeAsync: (id, cbName) => {
      setTimeout(() => window.__netCb(cbName, {
        ok: true, appId: "com.demo.adapp", appLabel: "演示广告应用",
        tree: [
          {
            nm: "FrameLayout", vid: null, text: null, desc: null, clk: false, w: 1080, h: 2400,
            kids: [
              { nm: "ImageView", vid: "iv_close", text: null, desc: null, clk: true, w: 80, h: 40, kids: [] },
              { nm: "TextView", vid: null, text: "跳过", desc: null, clk: true, w: 80, h: 40, kids: [] },
            ],
          },
        ],
      }), 0);
    },
    // —— R4（阶段十九）快照节点检查器——
    // 断言面：__e2e.snapInspectCalls / __e2e.lastSnapInspectReq / window.__snapInspect；
    // 行为注入 __e2e.snapInspectBehavior：'ok'（默认）| 'missing'（快照不存在）
    // | 'empty'（空树）——错误文案与 WebUiBridge.snapshotInspectAsync 逐字对齐。
    // 'ok' 树数据 = 上游 Inspector 形态最小面：多层级 + 特殊字符毒载荷 +
    // null 属性节点（断言「属性全列与数据一致」+「特殊字符零注入」）。
    snapshotInspectAsync: (id, cbName) => {
      window.__e2e.snapInspectCalls = (window.__e2e.snapInspectCalls || 0) + 1;
      window.__e2e.lastSnapInspectReq = id;
      const behavior = window.__e2e.snapInspectBehavior || "ok";
      let resp;
      if (behavior === "missing") resp = { ok: false, error: "快照不存在或已清理——去广告页按音量下键重新拍一张" };
      else if (behavior === "empty") resp = { ok: true, appId: "com.demo.adapp", appLabel: "演示广告应用", tree: [] };
      else {
        const p = extra => Object.assign({
          name: "android.widget.ImageView", id: null, vid: null, text: null, desc: null,
          left: 0, top: 0, right: 96, bottom: 96, width: 96, height: 96,
          clickable: true, longClickable: false, visibleToUser: true,
          checkable: false, checked: null, editable: false, focusable: false,
          childCount: 0, index: 0, depth: 0, idQf: false, textQf: false,
        }, extra);
        resp = {
          ok: true, appId: "com.demo.adapp", appLabel: "演示广告应用", captureAt: id,
          tree: [
            {
              id: 1, pid: 0, nm: "FrameLayout", p: p({ name: "android.widget.FrameLayout", width: 1080, height: 2400, right: 1080, bottom: 2400, clickable: false, childCount: 3, depth: 0 }),
              kids: [
                {
                  id: 2, pid: 1, nm: "ImageView", p: p({ vid: "iv_close", width: 80, height: 40, right: 80, bottom: 40, childCount: 1, depth: 1, idQf: true }),
                  kids: [
                    { id: 4, pid: 2, nm: "TextView", p: p({ name: "android.widget.TextView", text: "\"><script>alert('x')</script>&", vid: null, width: 60, height: 20, clickable: false, childCount: 0, depth: 2, textQf: true }), kids: [] },
                  ],
                },
                { id: 3, pid: 1, nm: "TextView", p: p({ name: "android.widget.TextView", text: "跳过", width: 80, height: 40, right: 80, bottom: 40, childCount: 0, depth: 1 }), kids: [] },
                { id: 5, pid: 1, nm: "", p: p({ name: null, text: null, vid: null, desc: null, id: null, width: 0, height: 0, clickable: false }), kids: [] },
              ],
            },
          ],
        };
      }
      setTimeout(() => window.__netCb(cbName, resp), 0);
    },

    // —— v2.1.48（阶段十五 R2）订阅管理面（复刻原生语义最小面）——
    // 数据源：localStorage stubkv_subs（与自定义规则同持久化口径）；默认给一条
    // 667 种子行（removable=false——保护规则渲染依据）。
    // __e2e.subsAddBehavior 可注入：'ok'（默认）| 'duplicate' | 'parse' | 'download' | 'busy'。
    // v2.1.49（阶段十六 P12 确认链）：桩层同步复刻确认闸——confirmed 缺省/为
    // false 时入口拒绝（零列表变更、零行写入）；'unconfirmed' 行为注入可显式模拟。
    subsCategoriesJson: () => {
      let subs = [];
      try { subs = JSON.parse(localStorage.getItem("stubkv_subs")); } catch (e) {}
      if (!subs || !subs.length) {
        subs = [{ id: 667, name: "id667的GKD订阅🚀", version: 654, removable: false,
          categories: [
            { key: 0, name: "开屏广告", authorDefault: true, override: null, effective: true, groups: 3, apps: 40 },
            { key: 8, name: "分段广告", authorDefault: false, override: null, effective: false, groups: 2, apps: 12 },
          ] }];
        try { localStorage.setItem("stubkv_subs", JSON.stringify(subs)); } catch (e) {}
      }
      return JSON.stringify({ ok: true, subscriptions: subs });
    },
    subsCategorySetAsync: (payload, cbName) => {
      setTimeout(() => window.__netCb(cbName, { ok: true, override: true, action: "on" }), 0);
    },
    subsRemoveAsync: (payload, cbName) => {
      let p = null;
      try { p = JSON.parse(payload); } catch (e) {}
      let subs = [];
      try { subs = JSON.parse(localStorage.getItem("stubkv_subs") || "[]"); } catch (e) {}
      const next = subs.filter(s => s.id !== (p && p.subsId));
      try { localStorage.setItem("stubkv_subs", JSON.stringify(next)); } catch (e) {}
      setTimeout(() => window.__netCb(cbName, { ok: true }), 0);
    },
    subsAddAsync: (payload, cbName) => {
      window.__e2e.subsAddCalls = (window.__e2e.subsAddCalls || 0) + 1;
      const delay = window.__e2e.subsAddDelayMs || 0;
      let p = null;
      try { p = JSON.parse(payload); } catch (e) {}
      window.__e2e.lastSubsAdd = p;
      const url = p && p.url ? String(p.url) : "";
      const behavior = window.__e2e.subsAddBehavior || "ok";
      // 桩层确认闸（复刻原生 P12 确认链——confirmed 缺省 false 视为未确认）
      if (!(p && p.confirmed === true)) {
        setTimeout(() => window.__netCb(cbName, { ok: false, error: "请先在弹窗中勾选确认（含功耗影响）后再添加" }), delay);
        return;
      }
      // 桩层协议闸（复刻原生 validateSubscriptionUrl 语义——非 http/https 拒绝）
      if (behavior === "ok" && !/^https?:\/\//i.test(url.trim() || "")) {
        setTimeout(() => window.__netCb(cbName, { ok: false, error: "链接无效：仅支持 http/https 订阅地址" }), delay);
        return;
      }
      if (behavior !== "ok") {
        const errors = {
          duplicate: "该订阅链接已存在，请勿重复添加",
          parse: "解析失败：内容不是有效的 GKD 订阅（JSON5）",
          download: "下载失败：地址不可达或网络异常，请检查链接后重试",
          busy: "订阅同步正在进行中，请稍候再试",
        };
        setTimeout(() => window.__netCb(cbName, { ok: false, error: errors[behavior] || "操作异常" }), delay);
        return;
      }
      const id = 555000 + (window.__e2e.subsAddCalls || 1);
      let subs = [];
      try { subs = JSON.parse(localStorage.getItem("stubkv_subs") || "[]"); } catch (e) {}
      subs.push({ id: id, name: "E2E 订阅 " + id, version: 1, removable: true,
        globalGroups: [
          { key: 0, name: "开屏广告-全局", matchAnyApp: true,
            apps: [{ id: "com.demo.on", enable: true }, { id: "com.demo.off", enable: false }] },
        ],
        categories: [
          { key: 0, name: "开屏广告", authorDefault: true, override: null, effective: true, groups: 1, apps: 1 },
          { key: 8, name: "分段广告", authorDefault: false, override: null, effective: false, groups: 1, apps: 1 },
        ] });
      try { localStorage.setItem("stubkv_subs", JSON.stringify(subs)); } catch (e) {}
      setTimeout(() => window.__netCb(cbName, { ok: true, id: id, name: "E2E 订阅 " + id, enabled: true }), delay);
    },

    // —— v2.1.49（阶段十六 R3）全局组排除（复刻原生三方法最小面）——
    // 数据源：localStorage stubkv_gg（subsId → { groupKey → { appId → "on"|"off" } }）；
    // 应用宇宙 = 555000 订阅全局组声明 apps（com.demo.on / com.demo.off）+ 搜索注入。
    subsGlobalGroupsJson: () => {
      let subs = [];
      try { subs = JSON.parse(localStorage.getItem("stubkv_subs") || "[]"); } catch (e) {}
      const groups = [];
      subs.forEach(s => {
        (s.globalGroups || []).forEach(g => {
          groups.push({ subsId: s.id, subsName: s.name, groupKey: g.key, groupName: g.name,
            enableOverride: null, groupEnable: true });
        });
      });
      return JSON.stringify({ ok: true, groups: groups });
    },
    subsGlobalGroupAppsJson: (payload) => {
      let p = null;
      try { p = JSON.parse(payload); } catch (e) {}
      const subsId = p && p.subsId, groupKey = p && p.groupKey, q = (p && p.query || "").trim();
      let subs = [];
      try { subs = JSON.parse(localStorage.getItem("stubkv_subs") || "[]"); } catch (e) {}
      const sub = subs.find(s => s.id === subsId);
      const group = sub && (sub.globalGroups || []).find(g => g.key === groupKey);
      if (!group) return JSON.stringify({ ok: false, error: "全局组不存在（组键不匹配）" });
      let overrides = {};
      try {
        overrides = JSON.parse(localStorage.getItem("stubkv_gg") || "{}")[subsId + ":" + groupKey] || {};
      } catch (e) {}
      const declared = (group.apps || []).map(a => ({
        appId: a.id, appName: a.id, authorDisabled: a.enable === false, nameDisabled: false,
        declared: true, override: overrides[a.id] || null,
      }));
      const searchApps = window.__e2e.ggInstalledApps || [];
      const hits = q ? searchApps.filter(x =>
        x.id.toLowerCase().indexOf(q.toLowerCase()) >= 0 ||
        (x.name || "").toLowerCase().indexOf(q.toLowerCase()) >= 0
      ).map(x => ({
        appId: x.id, appName: x.name || x.id, authorDisabled: false, nameDisabled: false,
        declared: false, override: overrides[x.id] || null,
      })) : [];
      const merged = declared.concat(hits.filter(h => !declared.some(d => d.appId === h.appId)));
      return JSON.stringify({ ok: true, apps: merged, total: merged.length, truncated: false });
    },
    subsGlobalGroupAppSetAsync: (payload, cbName) => {
      window.__e2e.ggSetCalls = (window.__e2e.ggSetCalls || 0) + 1;
      let p = null;
      try { p = JSON.parse(payload); } catch (e) {}
      window.__e2e.lastGgSet = p;
      const subsId = p && p.subsId, groupKey = p && p.groupKey, appId = p && p.appId;
      const action = p && p.action, confirmed = !!(p && p.confirmed);
      let subs = [];
      try { subs = JSON.parse(localStorage.getItem("stubkv_subs") || "[]"); } catch (e) {}
      const sub = subs.find(s => s.id === subsId);
      const group = sub && (sub.globalGroups || []).find(g => g.key === groupKey);
      if (!group) {
        setTimeout(() => window.__netCb(cbName, { ok: false, error: "全局组不存在（组键不匹配）" }), 0);
        return;
      }
      const authorDisabled = (group.apps || []).some(a => a.id === appId && a.enable === false);
      // 复刻原生确认闸：作者停用应用的 on 未确认 → needConfirm
      if (action === "on" && authorDisabled && !confirmed) {
        setTimeout(() => window.__netCb(cbName, {
          ok: false, needConfirm: true,
          error: "该应用已被订阅作者停用，强制启用将覆盖作者设定（可能引发误触）——请在弹窗中确认后重试",
          warnings: "「" + group.name + "」组：订阅作者已在该组中停用此应用",
        }), 0);
        return;
      }
      let all = {};
      try { all = JSON.parse(localStorage.getItem("stubkv_gg") || "{}"); } catch (e) {}
      const key = subsId + ":" + groupKey;
      const overrides = all[key] || {};
      if (action === "on") overrides[appId] = "on";
      else if (action === "off") overrides[appId] = "off";
      else delete overrides[appId];
      all[key] = overrides;
      try { localStorage.setItem("stubkv_gg", JSON.stringify(all)); } catch (e) {}
      setTimeout(() => window.__netCb(cbName, {
        ok: true, action: action, override: overrides[appId] || null,
        changed: 1, unchanged: 0, invalid: 0, restricted: 0,
      }), 0);
    },
  };
})();
