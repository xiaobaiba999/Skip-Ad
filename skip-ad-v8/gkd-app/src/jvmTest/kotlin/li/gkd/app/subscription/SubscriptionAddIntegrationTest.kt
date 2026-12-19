package li.gkd.app.subscription

import com.sun.net.httpserver.HttpServer
import java.io.File
import java.net.InetSocketAddress
import java.util.concurrent.CountDownLatch
import java.util.concurrent.TimeUnit
import java.util.concurrent.atomic.AtomicReference
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.withTimeout
import li.gkd.app.DesktopRuntime
import li.gkd.app.DesktopStorage
import li.gkd.app.SimulatedDevice
import li.gkd.app.SimulatorSettings
import li.gkd.app.SimulatorStore
import li.gkd.app.model.ExcludeData
import li.gkd.app.storage.appStorage
import li.gkd.db.Db
import li.gkd.db.SubscriptionConfigStore
import li.gkd.db.SubscriptionIds

/**
 * v2.1.48（阶段十五 R2）：用户添加远端订阅——完整业务链集成测试。
 *
 * 被测链：[SubsCategoryControls.addSubscriptionJson]（H5「添加订阅」入口的
 * 唯一原生业务层）→ [SubscriptionRepository.addOrModifyRemote] → 既有
 * 解析/校验/持久化/事务链（零新实现——本测试同时是对「复用既有链」的钉死）。
 *
 * 覆盖（对应阶段十五测试矩阵 jvmTest 面 + 阶段十六 P12 确认链）：
 * ⓪ P12 确认闸：未确认请求入口拒绝（零行写入零联网）；
 * ① 合法 URL 添加成功（行 + 内容文件 + 快照 + H5 可见 + P12 启用链闭环）；
 * ② URL 前后空格 trim 后成功；
 * ③ 协议白名单拒绝（业务层终检——桥层同链）；
 * ④ 重复 URL → DuplicateUrl 专用文案，零重复行；
 * ⑤ 同 id 不同 URL → AlreadyExists（「名称冲突」场景——订阅名/身份来自内容 id）；
 * ⑥ 服务端 5xx / 连接拒绝 → Download 文案（网络超时同族异常路径——ktor
 *    requestTimeout 15s 对慢服务器的拦截由客户端配置承担，非本层新增代码）；
 * ⑦ 空响应 / JSON5 格式错误 / 非订阅结构 → Parse 文案；
 * ⑧ 失败路径零残留（行数不变——「不留下半完成数据」）；
 * ⑨ 内置源隔离：seeds/ids 恒 {667}、多用户订阅无上限触碰（用户行独立）；
 * ⑩ 用户订阅刷新正常（版本推进 + 不降级语义继承）；
 * ⑪ 用户订阅可删（isUserRemovableSubscription 裁决 + removeSubscriptionJson）；
 * ⑫ 并发添加：锁被持有者占用时第二笔立即 Busy（快速重复点击的原生第三闸）；
 * ⑬ 非法选择器组：订阅级接受、组级 valid=false（GKD 语义——编辑链拒收
 *    （SubscriptionInputParser）与订阅装载容错分层，与本实现一致）。
 *
 * 夹具（[UpdateErrorChecks] 同款）：HttpServer 127.0.0.1 mock 订阅端点 +
 * DesktopRuntime 测试会话（jvm 环境 embeddedContents 空——无外部网络依赖；
 * 独立 session 目录，结束清理）。多订阅共用 /sub 端点、以不同 URL 串区分
 * （DuplicateUrl 按 URL 精确匹配——不同 URL 串即不同订阅地址语义）。
 */
class SubscriptionAddIntegrationTest {
    @Test
    fun userRemoteSubscriptionAddFlowIsolationAndErrorContract() = runBlocking {
        System.setProperty(
            "gkd.projectRoot",
            System.getProperty("gkd.projectRoot", File("..").canonicalPath),
        )
        DesktopStorage.initialize(test = true)
        val session = DesktopStorage.sessionDirectory
        try {
            DesktopRuntime(
                    SimulatorStore(
                        SimulatorSettings(
                            device = SimulatedDevice(wifi = true),
                        ),
                    ),
                )
                .use { runtime ->
                    withTimeout(20_000) { runtime.subscriptionInitialization.join() }

                    /* ── mock 订阅服务（body 可变——同一端点服务多 id 场景） ── */
                    val body = AtomicReference("""{"id":555001}""")
                    val gate = AtomicReference<Pair<CompletableDeferred<Unit>, CountDownLatch>?>(null)
                    val server = HttpServer.create(InetSocketAddress("127.0.0.1", 0), 0)
                    val base = "http://127.0.0.1:${server.address.port}"
                    server.createContext("/sub") { exchange ->
                        gate.get()?.let { (entered, release) ->
                            entered.complete(Unit)
                            check(release.await(10, TimeUnit.SECONDS))
                        }
                        val bytes = body.get().toByteArray()
                        exchange.sendResponseHeaders(200, bytes.size.toLong())
                        exchange.responseBody.use { it.write(bytes) }
                        exchange.close()
                    }
                    server.createContext("/err500") { exchange ->
                        exchange.sendResponseHeaders(500, 0)
                        exchange.close()
                    }
                    server.createContext("/empty") { exchange ->
                        exchange.sendResponseHeaders(200, 0)
                        exchange.close()
                    }
                    server.createContext("/bad-json") { exchange ->
                        val bytes = "invalid-json".toByteArray()
                        exchange.sendResponseHeaders(200, bytes.size.toLong())
                        exchange.responseBody.use { it.write(bytes) }
                        exchange.close()
                    }
                    server.createContext("/not-sub") { exchange ->
                        val bytes = """{"foo":"bar"}""".toByteArray()
                        exchange.sendResponseHeaders(200, bytes.size.toLong())
                        exchange.responseBody.use { it.write(bytes) }
                        exchange.close()
                    }
                    /* v2.1.49（阶段十六 R3）：全局组排除链夹具——含作者声明停用应用的
                     * 全局组（apps enable:false → GlobalAppEnableWarning 确认链路径）。 */
                    val ggBody =
                        """
                        {id: 555010, name: 'Global Exclude Sub', version: 1,
                         globalGroups: [
                           {key: 0, name: '全局排除测试组', matchAnyApp: true,
                            apps: [{id: 'com.demo.on', enable: true}, {id: 'com.demo.off', enable: false}],
                            rules: [{key: 0, name: '跳过', matches: '[text*="跳过"]'}]}
                         ]}
                        """.trimIndent()
                    server.createContext("/gg") { exchange ->
                        val bytes = ggBody.toByteArray()
                        exchange.sendResponseHeaders(200, bytes.size.toLong())
                        exchange.responseBody.use { it.write(bytes) }
                        exchange.close()
                    }
                    server.start()
                    try {
                        val userUrl = "$base/sub"
                        val fixture =
                            """
                            {
                              id: 555001, name: 'User Test Sub', version: 1,
                              categories: [{key: 0, name: '开屏广告', enable: true}],
                              apps: [
                                {
                                  id: 'com.demo.app', name: '演示应用',
                                  groups: [
                                    {key: 0, name: '开屏广告-演示', rules: [{matches: '[text*="跳过"]'}]}
                                  ]
                                }
                              ]
                            }
                            """.trimIndent()

                        val rowsBefore = Db.subsItemDao.queryAll().size

                        /* ── ⓪ P12 确认闸（阶段十六）：未确认请求入口拒绝——零行写入、
                         *    零联网（合法 URL 也被拒——闸比网络层更前置，不制造
                         *    enable=false 死态行） ── */
                        val unconfirmed = SubsCategoryControls.addSubscriptionJson(userUrl, confirmed = false)
                        assertTrue(
                            unconfirmed.contains("\"ok\":false") && unconfirmed.contains("勾选确认"),
                            "未确认请求必须入口拒绝：$unconfirmed",
                        )
                        assertEquals(
                            rowsBefore,
                            Db.subsItemDao.queryAll().size,
                            "未确认拒绝零行写入（不制造 enable=false 死态行）",
                        )

                        /* ── ① 非法 URL：协议白名单终检（业务层——桥层同链） ── */
                        for (bad in listOf("ftp://x/gkd.json5", "javascript:alert(1)", "gkd://sub", "")) {
                            val r = SubsCategoryControls.addSubscriptionJson(bad, confirmed = true)
                            assertTrue(r.contains("\"ok\":false"), "非法 URL 必须拒绝：$bad → $r")
                            assertTrue(r.contains("http/https") || r.contains("请输入"), "文案必须可读：$r")
                        }
                        assertEquals(
                            rowsBefore,
                            Db.subsItemDao.queryAll().size,
                            "非法 URL 拒绝后行数不变（零写入）",
                        )

                        /* ── ② 服务端 5xx → Download ── */
                        val err500 = SubsCategoryControls.addSubscriptionJson("$base/err500", confirmed = true)
                        assertTrue(
                            err500.contains("\"ok\":false") && err500.contains("下载失败"),
                            "5xx → Download 文案：$err500",
                        )

                        /* ── ③ 连接拒绝（网络不可达族）→ Download ── */
                        val refused = SubsCategoryControls.addSubscriptionJson("http://127.0.0.1:1/refused", confirmed = true)
                        assertTrue(
                            refused.contains("\"ok\":false") && refused.contains("下载失败"),
                            "连接拒绝 → Download 文案：$refused",
                        )

                        /* ── ④ 空响应 → Parse ── */
                        val empty = SubsCategoryControls.addSubscriptionJson("$base/empty", confirmed = true)
                        assertTrue(empty.contains("\"ok\":false") && empty.contains("解析失败"), "空响应 → Parse：$empty")

                        /* ── ⑤ JSON5 格式错误 → Parse ── */
                        val badJson = SubsCategoryControls.addSubscriptionJson("$base/bad-json", confirmed = true)
                        assertTrue(badJson.contains("\"ok\":false") && badJson.contains("解析失败"), "非 JSON5 → Parse：$badJson")

                        /* ── ⑥ 合法 JSON5 但非订阅结构 → Parse ── */
                        val notSub = SubsCategoryControls.addSubscriptionJson("$base/not-sub", confirmed = true)
                        assertTrue(notSub.contains("\"ok\":false") && notSub.contains("解析失败"), "非订阅结构 → Parse：$notSub")

                        /* ── ⑦ 全部失败路径零残留（「不留下半完成数据」） ── */
                        assertEquals(
                            rowsBefore,
                            Db.subsItemDao.queryAll().size,
                            "全部失败路径后行数不变（零部分写入）",
                        )

                        /* ── ⑧ 合法添加成功（trim + 行 + 文件 + 快照 + 启用链） ── */
                        body.set(fixture)
                        val okJson = SubsCategoryControls.addSubscriptionJson("  $userUrl  ", confirmed = true)
                        assertTrue(okJson.contains("\"ok\":true"), "前后空格 trim 后添加成功：$okJson")
                        assertTrue(okJson.contains("\"id\":555001"), "回传内容 id：$okJson")
                        assertTrue(okJson.contains("\"name\":\"User Test Sub\""), "回传订阅名：$okJson")
                        assertTrue(okJson.contains("\"enabled\":true"), "P12 启用链——添加即启用：$okJson")
                        val added = Db.subsItemDao.queryAll().single { it.id == 555001L }
                        assertTrue(added.enable, "DB 行 enable=true（listJson 可见 + 引擎评估的前提）")
                        assertEquals(userUrl, added.updateUrl, "行 URL 为 trim 后规范值")
                        assertTrue(appStorage().subscription.resolve("555001.json").isFile, "内容文件落盘")
                        assertEquals(
                            "User Test Sub",
                            SubscriptionRepository.awaitSnapshot().subscriptions.getValue(555001L).name,
                            "快照含新订阅（saveLocked 即时发布）",
                        )
                        // H5 可见性（P12 五步链的「用户入口」步——listJson 只收 enable 行）
                        val list = SubsCategoryControls.listJson()
                        assertTrue(list.contains("User Test Sub"), "H5 列表可见新订阅：$list")
                        assertTrue(list.contains("\"removable\":true"), "用户订阅可删标记：$list")

                        /* ── ⑨ 重复 URL → DuplicateUrl 专用文案 ── */
                        val dup = SubsCategoryControls.addSubscriptionJson(userUrl, confirmed = true)
                        assertTrue(
                            dup.contains("\"ok\":false") && dup.contains("已存在"),
                            "重复 URL → DuplicateUrl 文案：$dup",
                        )
                        assertEquals(1, Db.subsItemDao.queryAll().count { it.id == 555001L }, "零重复行")

                        /* ── ⑩ 同 id 不同 URL（名称冲突场景）→ AlreadyExists ── */
                        body.set(fixture)
                        val sameId = SubsCategoryControls.addSubscriptionJson("$base/sub?variant=other", confirmed = true)
                        assertTrue(
                            sameId.contains("\"ok\":false") && sameId.contains("订阅已存在"),
                            "同 id 不同 URL → AlreadyExists：$sameId",
                        )
                        assertEquals(
                            userUrl,
                            Db.subsItemDao.queryAll().single { it.id == 555001L }.updateUrl,
                            "既有行 URL 不被覆盖（不静默覆盖）",
                        )

                        /* ── ⑪ 第二个用户订阅（隔离面：多用户订阅无上限触碰） ── */
                        val fixture2 =
                            """
                            {id: 555002, name: 'User Test Sub 2', version: 1,
                             globalGroups: [{key: 0, name: '开屏广告-全局', rules: [{matches: '[text*="跳过"]'}]}]}
                            """.trimIndent()
                        body.set(fixture2)
                        val second = SubsCategoryControls.addSubscriptionJson("$base/sub?v2", confirmed = true)
                        assertTrue(
                            second.contains("\"ok\":true") && second.contains("\"id\":555002"),
                            "第二用户订阅可添加：$second",
                        )
                        // 内置源隔离：seeds/ids 恒 {667}（编译期纪律未被任何运行时路径触碰）
                        assertEquals(setOf(667L), EmbeddedSubscriptions.ids, "内置源 id 集恒 {667}")
                        assertEquals(1, EmbeddedSubscriptions.seeds.size, "内置源上限纪律：seeds 仅 1（现行）")
                        assertEquals(
                            2,
                            Db.subsItemDao.queryAll().count { SubscriptionIds.isRemote(it.id) && it.id != 667L },
                            "两个用户订阅行与种子零关联（隔离的运行时锚定）",
                        )

                        /* ── ⑫ 非法选择器组：订阅级接受、组级 valid=false（GKD 容错分层） ── */
                        val fixtureBadSel =
                            """
                            {id: 555003, name: 'Bad Selector Sub', version: 1,
                             globalGroups: [{key: 0, name: '开屏广告-坏选择器',
                               rules: [{matches: '[text'}]}]}
                            """.trimIndent()
                        body.set(fixtureBadSel)
                        val badSel = SubsCategoryControls.addSubscriptionJson("$base/sub?v3", confirmed = true)
                        assertTrue(
                            badSel.contains("\"ok\":true") || badSel.contains("解析失败"),
                            "订阅级容错或拒收——两态之一如实返回：$badSel",
                        )
                        if (badSel.contains("\"ok\":true")) {
                            val sub = SubscriptionRepository.awaitSnapshot().subscriptions.getValue(555003L)
                            assertFalse(
                                sub.globalGroups.first().valid,
                                "坏选择器组必须标记 invalid（不执行——编译失败不等于拒收整份订阅）",
                            )
                        }

                        /* ── ⑬ 用户订阅刷新正常（版本推进）── */
                        body.set(
                            """
                            {id: 555001, name: 'User Test Sub', version: 2,
                             categories: [{key: 0, name: '开屏广告', enable: true}],
                             apps: [
                               {id: 'com.demo.app', name: '演示应用',
                                groups: [{key: 0, name: '开屏广告-演示', rules: [{matches: '[text*="跳过"]'}]}]}
                             ]}
                            """.trimIndent(),
                        )
                        assertTrue(
                            SubscriptionRepository.refresh() is SubscriptionResult.Success,
                            "用户订阅参与刷新（无种子特判——fetchUpdate 统一路径）",
                        )
                        assertEquals(
                            2,
                            SubscriptionRepository.awaitSnapshot().subscriptions.getValue(555001L).version,
                            "刷新后版本推进（不降级闸语义继承）",
                        )
                        assertTrue(
                            Db.subsItemDao.queryAll().any { it.id == 555001L && it.enable },
                            "刷新后行仍在且启用（持久化/重启装载同链锚定）",
                        )

                        /* ── ⑭ 并发添加：锁占用时第二笔立即 Busy ── */
                        coroutineScope {
                            val entered = CompletableDeferred<Unit>()
                            val release = CountDownLatch(1)
                            gate.set(entered to release)
                            val active = async { SubsCategoryControls.addSubscriptionJson("$base/sub?gated", confirmed = true) }
                            try {
                                withTimeout(10_000) { entered.await() }
                                val busy = SubsCategoryControls.addSubscriptionJson("$base/sub?fourth", confirmed = true)
                                assertTrue(
                                    busy.contains("\"ok\":false") && busy.contains("正在进行中"),
                                    "锁占用时第二笔 → Busy：$busy",
                                )
                            } finally {
                                gate.set(null)
                                release.countDown()
                            }
                            active.await()
                        }

                        /* ── ⑮ 用户订阅删除正常（isUserRemovableSubscription 裁决） ── */
                        val del = SubsCategoryControls.removeSubscriptionJson(555002L)
                        assertTrue(del.contains("\"ok\":true"), "用户订阅可删：$del")
                        assertFalse(Db.subsItemDao.queryAll().any { it.id == 555002L }, "删除后行消失")

                        /* ── ⑰（阶段十六 R3）全局组按应用排除——完整链 + 确认闸 ──
                         * 被测链：globalGroupsJson / globalGroupAppsJson /
                         * setGlobalGroupAppJson → RuleGroupConfigService prepare→apply
                         * （GKD 原生链零新面）→ SubsGlobalGroupConfig.exclude
                         * （ExcludeData 通道——引擎 getGlobalGroupChecked `.not()` 消费）。 */
                        val ggAdd = SubsCategoryControls.addSubscriptionJson("$base/gg", confirmed = true)
                        assertTrue(ggAdd.contains("\"ok\":true") && ggAdd.contains("\"id\":555010"), "R3 订阅添加（前置）：$ggAdd")
                        // ⑰a 组清单含新订阅全局组
                        val groups = SubsCategoryControls.globalGroupsJson()
                        assertTrue(groups.contains("\"groupName\":\"全局排除测试组\""), "R3 组清单：$groups")
                        assertTrue(groups.contains("\"subsId\":555010"), "组行带 subsId：$groups")
                        // ⑰b 空查询面 = 声明应用（作者停用标记）
                        val apps0 = SubsCategoryControls.globalGroupAppsJson(555010L, 0, "", emptyList())
                        assertTrue(apps0.contains("\"appId\":\"com.demo.on\"") && apps0.contains("\"authorDisabled\":false"), "on 应用在册：$apps0")
                        assertTrue(apps0.contains("\"appId\":\"com.demo.off\"") && apps0.contains("\"authorDisabled\":true"), "off 应用作者已停用：$apps0")
                        assertTrue(apps0.contains("\"override\":null"), "初始无覆写：$apps0")
                        // ⑰c off 写入 = exclude「pkg」（排除该应用）
                        val rOff = SubsCategoryControls.setGlobalGroupAppJson(555010L, 0, "com.demo.on", "off", confirmed = false)
                        assertTrue(rOff.contains("\"ok\":true") && rOff.contains("\"override\":\"off\""), "R3 off 写入：$rOff")
                        val cfgAfterOff = SubscriptionConfigStore.capture()
                            .globalGroupConfigs.first { it.subsId == 555010L && it.groupKey == 0 }
                        assertEquals(
                            true,
                            ExcludeData.parse(cfgAfterOff.exclude).appIds["com.demo.on"],
                            "off 动作 exclude 字段值 true（字符串「pkg」= 排除）：${cfgAfterOff.exclude}",
                        )
                        // ⑰d 作者停用应用的 on：未确认 → needConfirm + 零写入
                        val excludeBeforeWarn = SubscriptionConfigStore.capture()
                            .globalGroupConfigs.firstOrNull { it.subsId == 555010L && it.groupKey == 0 }?.exclude ?: ""
                        val rWarn = SubsCategoryControls.setGlobalGroupAppJson(555010L, 0, "com.demo.off", "on", confirmed = false)
                        assertTrue(
                            rWarn.contains("\"needConfirm\":true") && rWarn.contains("已在该组中停用"),
                            "作者停用应用的 on 未确认 → needConfirm：$rWarn",
                        )
                        val excludeAfterWarn = SubscriptionConfigStore.capture()
                            .globalGroupConfigs.firstOrNull { it.subsId == 555010L && it.groupKey == 0 }?.exclude ?: ""
                        assertEquals(excludeBeforeWarn, excludeAfterWarn, "未确认零写入（exclude 不变）")
                        // ⑰e 确认后 → 落库（!pkg 强制启用）
                        val rConfirm = SubsCategoryControls.setGlobalGroupAppJson(555010L, 0, "com.demo.off", "on", confirmed = true)
                        assertTrue(rConfirm.contains("\"ok\":true") && rConfirm.contains("\"override\":\"on\""), "确认后落库：$rConfirm")
                        val cfgAfterConfirm = SubscriptionConfigStore.capture()
                            .globalGroupConfigs.first { it.subsId == 555010L && it.groupKey == 0 }
                        assertEquals(
                            false,
                            ExcludeData.parse(cfgAfterConfirm.exclude).appIds["com.demo.off"],
                            "on 动作 exclude 字段值 false（字符串「!pkg」= 强制启用）：${cfgAfterConfirm.exclude}",
                        )
                        // ⑰f 回读面：覆写三态
                        val appsConfirm = SubsCategoryControls.globalGroupAppsJson(555010L, 0, "", emptyList())
                        assertTrue(appsConfirm.contains("\"appId\":\"com.demo.off\"") && appsConfirm.contains("\"override\":\"on\""), "确认后回读 override=on：$appsConfirm")
                        assertTrue(appsConfirm.contains("\"appId\":\"com.demo.on\"") && appsConfirm.contains("\"override\":\"off\""), "off 回读 override=off：$appsConfirm")
                        // ⑰g follow = 键移除（或行删除——updateGlobalGroupConfig 的
                        // delete-on-default 是 GKD 规范语义，两种终态都合法）
                        val rFollow = SubsCategoryControls.setGlobalGroupAppJson(555010L, 0, "com.demo.on", "follow", confirmed = false)
                        assertTrue(rFollow.contains("\"ok\":true") && rFollow.contains("\"override\":null"), "R3 follow：$rFollow")
                        val cfgAfterFollow = SubscriptionConfigStore.capture()
                            .globalGroupConfigs.firstOrNull { it.subsId == 555010L && it.groupKey == 0 }
                        assertTrue(
                            cfgAfterFollow == null ||
                                !ExcludeData.parse(cfgAfterFollow.exclude).appIds.containsKey("com.demo.on"),
                            "follow 后键移除（或行删除——上游 delete-on-default 语义）：${cfgAfterFollow?.exclude}",
                        )
                        // ⑰h 查询过滤 + 安装目录命中（宇宙并集）
                        val installed = listOf<Pair<String, String?>>(
                            "com.demo.search" to "搜索演示",
                            "com.other" to "其他",
                        )
                        val appsQ = SubsCategoryControls.globalGroupAppsJson(555010L, 0, "demo", installed)
                        assertTrue(appsQ.contains("\"appId\":\"com.demo.search\""), "安装目录命中行进入面：$appsQ")
                        assertFalse(appsQ.contains("\"appId\":\"com.other\""), "未命中不进入：$appsQ")
                        // ⑰i 无警告应用直接 on + 守卫（坏组键/未知动作）
                        val rPlainOn = SubsCategoryControls.setGlobalGroupAppJson(555010L, 0, "com.demo.on", "on", confirmed = false)
                        assertTrue(rPlainOn.contains("\"ok\":true") && !rPlainOn.contains("needConfirm"), "普通应用 on 无警告链：$rPlainOn")
                        val rBadGroup = SubsCategoryControls.setGlobalGroupAppJson(555010L, 99, "com.demo.on", "on", confirmed = true)
                        assertTrue(rBadGroup.contains("\"ok\":false") && rBadGroup.contains("全局组不存在"), "坏组键拒绝：$rBadGroup")
                        val rBadAction = SubsCategoryControls.setGlobalGroupAppJson(555010L, 0, "com.demo.on", "toggle", confirmed = true)
                        assertTrue(rBadAction.contains("\"ok\":false") && rBadAction.contains("未知操作"), "未知动作拒绝：$rBadAction")

                        /* ── ⑯ 清场（本测试自造的行全部移除——含 R3 的 555010） ── */
                        val own =
                            longArrayOf(555001L, 555003L, 555010L).filter { id ->
                                Db.subsItemDao.queryAll().any { it.id == id }
                            }
                        if (own.isNotEmpty()) SubscriptionRepository.delete(*own.toLongArray())
                        assertFalse(
                            Db.subsItemDao.queryAll().any { it.id in listOf(555001L, 555002L, 555003L, 555010L) },
                            "清场完成",
                        )
                    } finally {
                        server.stop(0)
                    }
                }
        } finally {
            session.deleteRecursively()
            DesktopStorage.initialize(test = false)
        }
    }
}
