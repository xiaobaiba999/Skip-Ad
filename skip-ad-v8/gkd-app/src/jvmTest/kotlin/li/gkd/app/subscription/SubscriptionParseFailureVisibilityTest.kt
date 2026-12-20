package li.gkd.app.subscription

import java.io.File
import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertNotNull
import kotlin.test.assertTrue
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.withTimeout
import li.gkd.app.DesktopRuntime
import li.gkd.app.DesktopStorage
import li.gkd.app.SimulatedDevice
import li.gkd.app.SimulatorSettings
import li.gkd.app.SimulatorStore
import li.gkd.app.record.EngineEventLogWriter
import li.gkd.app.rule.RuleGroupSources
import li.gkd.app.storage.appStorage
import li.gkd.db.Db
import li.gkd.db.SubsItem

/**
 * v2.1.48（阶段二十 · P0-2 FIX-1a 回归钉）：单订阅解析失败不得静默。
 *
 * 病灶形态（本阶段七段链审计定位）：主订阅单独解析失败（其余源正常）时
 * —— loadErrors 只进 snapshot 内部状态；H5 subState error 恒空；
 * 引擎日志零输出；仅当【全部】订阅归零时 RuleStateSelfHeal 才可见化。
 * 用户侧表象 = 「订阅已加载、广告没跳过」。
 *
 * 断言链（对应七段链 P0-2 → P0-3 边界）：
 * ① 文件损坏 → refresh → snapshotFlow.loadErrors 含该 id；
 * ② FIX-1a：引擎事件日志出现 subscription_parse_failed 行（drain 屏障后落库，
 *    消息带 id 与指引）；
 * ③ 注册段边界：usedSubscriptions（item.enable && hasRule 的入口过滤器）
 *    对解析失败订阅零放行——规则静默缺席只发生在解析层，不再发生在可见性层；
 * ④ 文件修复 → 再 refresh → loadErrors 清除 + subscription_parse 恢复播报行。
 */
class SubscriptionParseFailureVisibilityTest {
    @Test
    fun singleSubscriptionParseFailureIsLoggedAndExcludedFromRuntime() = runBlocking {
        System.setProperty(
            "gkd.projectRoot",
            System.getProperty("gkd.projectRoot", File("..").canonicalPath),
        )
        DesktopStorage.initialize(test = true)
        val session = DesktopStorage.sessionDirectory
        try {
            // v2.1.48：jvmTest 默认单 JVM 复用（reuseForks=true）——同 JVM 内任何
            // 先行测试 close 过 DesktopRuntime 都会把 Db 单例留在「已关闭」态，
            // 本测试的 Db 访问将 IllegalStateException("Database is closed")
            // （与 SubscriptionAddIntegrationTest 同 JVM 互踩实测）。反射清空
            // 单例实例位，让 getter 走 createDatabase 以本会话新路径重建——
            // 仅测试自愈，不改生产语义（生产 Db 生命周期由 Application 管理）。
            runCatching {
                val field = Db::class.java.getDeclaredField("instance")
                field.isAccessible = true
                field.set(Db, null)
            }
            DesktopRuntime(
                    SimulatorStore(
                        SimulatorSettings(
                            device = SimulatedDevice(wifi = false),
                        ),
                    ),
                )
                .use { runtime ->
                    withTimeout(20_000) { runtime.subscriptionInitialization.join() }

                    val badId = 556001L
                    // ① 造一行启用中的远程订阅 + 损坏内容文件
                    Db.subsItemDao.insertOrIgnore(
                        SubsItem(id = badId, enable = true, order = 99, updateUrl = null),
                    )
                    val file = appStorage().subscription.resolve("$badId.json")
                    file.parentFile?.mkdirs()
                    file.writeText("corrupted-not-json5{")

                    // ② refresh（wifi=false → 网络闸早退，但 refreshRawSubscriptions 已执行）
                    SubscriptionRepository.refresh()

                    val snapshot1 = SubscriptionRepository.snapshotFlow.value.value
                    assertNotNull(snapshot1, "快照应就绪")
                    assertTrue(
                        snapshot1.loadErrors.containsKey(badId),
                        "损坏订阅应出现在 loadErrors（实际 ${snapshot1.loadErrors.keys}）",
                    )

                    // ③ FIX-1a：引擎日志行落库（drain 屏障）
                    EngineEventLogWriter.drain()
                    val logs = Db.engineEventLogDao.queryLatest(200)
                    assertTrue(
                        logs.any { it.kind == "subscription_parse_failed" && it.message.contains("id=$badId") },
                        "应出现 subscription_parse_failed 引擎日志行（实际 kinds=${logs.take(5).map { it.kind }}）",
                    )

                    // ④ 注册段边界：解析失败的订阅不得进入运行时集合
                    val items = Db.subsItemDao.queryAll()
                    val used = RuleGroupSources.usedSubscriptions(items, snapshot1.subscriptions)
                    assertFalse(
                        used.any { it.subsItem.id == badId },
                        "解析失败订阅不得进入 usedSubscriptions（P0-3 注册闸）",
                    )

                    // ⑤ 文件修复 → 再 refresh → 恢复播报 + loadErrors 清除
                    // 注意：文件装载走 RawSubscriptionParser.parse(json5=false)——夹具必须是严格 JSON
                    file.writeText(
                        """
                        {"id":$badId,"name":"Repaired","version":1,
                         "apps":[{"id":"pkg.fixture","name":"Fixture",
                                  "groups":[{"key":0,"name":"G","rules":[{"matches":"[text=\"跳过\"]"}]}]}]}
                        """.trimIndent(),
                    )
                    SubscriptionRepository.refresh()
                    val snapshot2 = SubscriptionRepository.snapshotFlow.value.value
                    assertNotNull(snapshot2)
                    assertFalse(
                        snapshot2.loadErrors.containsKey(badId),
                        "修复后 loadErrors 应清除（实际 ${snapshot2.loadErrors.keys}）",
                    )
                    EngineEventLogWriter.drain()
                    val logs2 = Db.engineEventLogDao.queryLatest(200)
                    assertTrue(
                        logs2.any { it.kind == "subscription_parse" && it.message.contains("解析恢复") && it.message.contains("#$badId") },
                        "应出现 subscription_parse 恢复播报行",
                    )
                    // 修复后的订阅应进入运行时集合
                    val used2 = RuleGroupSources.usedSubscriptions(
                        Db.subsItemDao.queryAll(),
                        snapshot2.subscriptions,
                    )
                    assertTrue(
                        used2.any { it.subsItem.id == badId },
                        "修复后订阅应进入 usedSubscriptions（enable=true && hasRule）",
                    )
                }
        } finally {
            session.deleteRecursively()
        }
    }
}
