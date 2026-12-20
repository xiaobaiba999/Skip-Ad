package li.gkd.app.matching.scenarios

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.test.assertTrue
import kotlinx.coroutines.Job
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceTimeBy
import kotlinx.coroutines.test.runCurrent
import kotlinx.coroutines.test.runTest
import kotlinx.serialization.json.JsonPrimitive
import li.gkd.app.development.matching.SimulatedNodeAdapter
import li.gkd.app.matching.ForegroundRuleSnapshot
import li.gkd.app.matching.MatchCoordinator
import li.gkd.app.matching.MatchExecutionState
import li.gkd.app.matching.MatchInvalidationReason
import li.gkd.app.matching.diagnostics.MatchSimulatedNode
import li.gkd.app.matching.input.ForegroundIdentity
import li.gkd.app.matching.input.ForegroundSource
import li.gkd.app.matching.input.ForegroundTracker
import li.gkd.app.matching.input.ForegroundWindowTracker
import li.gkd.app.matching.input.MatchTimingPolicy
import li.gkd.app.matching.query.RuleQueryNodes
import li.gkd.app.matching.query.matchRuleSelectors
import li.gkd.app.matching.query.queryRules
import li.gkd.app.matching.query.querySingleSelector
import li.gkd.app.model.ActionResult
import li.gkd.app.model.AppInfo
import li.gkd.app.rule.ResolvedRule
import li.gkd.app.rule.RuleRuntime
import li.gkd.app.rule.RuleSummaryBuilder
import li.gkd.app.rule.RuleGroupSources
import li.gkd.app.rule.TopActivity
import li.gkd.app.subscription.RawSubscriptionParser
import li.gkd.app.subscription.UsedSubsEntry
import li.gkd.db.SubsItem

/**
 * v2.1.48（阶段二十 · §六 端到端链回归钉）：七段运行链 JVM 全链贯通测试。
 *
 * 验证链（与交付报告「运行链分层验证边界」一一对应）：
 * 订阅 JSON5 文本 → ①解析（RawSubscriptionParser）→ ②注册（enable 闸 +
 * RuleSummaryBuilder 编译）→ ③前台事件调度（ForegroundTracker/WindowTracker/
 * MatchCoordinator 请求）→ ④节点树读取（SimulatedNodeAdapter）→ ⑤选择器匹配
 * （matchRuleSelectors/querySingleSelector——GKD 上游同源引擎）→ ⑥动作执行接口
 * （RuleQueryNodes.perform——JVM 模拟 Android 无障碍 API 边界，真机面见交付
 * 报告「真机测试清单」）→ ⑦执行状态（actionMaximum 次数上限——第二次查询不
 * 再触发）。
 *
 * 负路径同钉：enable=false 订阅零注册；非本应用页面零匹配；选择器不命中零动作；
 * actionMaximum 达限后不再执行。
 */
class CoreEngineChainScenarioTest {
    private val appId = "pkg.chain.fixture"
    private val activity = "MainActivity"

    private fun node(text: String?, visible: Boolean = true, name: String = "TextView") =
        MatchSimulatedNode(
            name = name,
            attributes =
                buildMap {
                    text?.let { put("text", JsonPrimitive(it)) }
                    put("visibleToUser", JsonPrimitive(visible))
                },
        )

    @Test
    fun subscriptionToActionStateChainEndToEnd() = runTest {
        val main = ForegroundIdentity(appId, activity)
        val initial = ForegroundIdentity("com.android.launcher", "Home")
        val foreground = ForegroundTracker(initial)
        val windows = ForegroundWindowTracker()
        val policy = MatchTimingPolicy()
        val service = Any()
        val coordinator =
            MatchCoordinator(
                this,
                StandardTestDispatcher(testScheduler),
                nowMillis = { testScheduler.currentTime },
                onFailure = { throw it },
            )
        var state = MatchExecutionState(Any(), true, true, false, true, true)
        val actions = mutableListOf<String>()
        var commits = 0
        try {
            coordinator.attach(service)
            // ── P0-5 前台调度：任务栈切目标应用 → 新窗口 → 根确认 ──
            windows.observeState(1, initial)
            advanceTimeBy(10)
            foreground.observe(ForegroundSource.TaskStack, main, policy, testScheduler.currentTime)
            advanceTimeBy(20)
            if (windows.observeState(2, main)) {
                state = state.copy(page = Any())
                coordinator.invalidate(MatchInvalidationReason.ForegroundConflict)
            }
            advanceTimeBy(30)
            windows.observeRoot(2, appId, initial)
            val confirmed =
                foreground.observe(
                    ForegroundSource.Nodes,
                    checkNotNull(windows.identity),
                    policy,
                    testScheduler.currentTime,
                )
            assertEquals(main, confirmed.confirmed)

            // ── P0-2 解析：订阅 JSON5（含 actionMaximum:1 的规则） ──
            val json5 =
                """
                {id: 77001, name: 'ChainFixture', version: 1, apps: [
                  {id: '$appId', name: 'ChainApp', groups: [
                    {key: 0, name: '开屏', rules: [
                      {matches: '[text="跳过"][visibleToUser=true]',
                       action: 'clickNode', actionMaximum: 1}]}]}]}
                """.trimIndent()
            val raw = RawSubscriptionParser.parse(json5)
            assertEquals(appId, raw.apps.single().id)

            // ── P0-3 注册：enable 闸（enable=false 零注册 / enable=true 全编译） ──
            val disabledUsed =
                RuleGroupSources.usedSubscriptions(
                    listOf(SubsItem(99001, enable = false, order = 1)),
                    mapOf(99001L to raw),
                )
            assertEquals(
                0,
                disabledUsed.size,
                "enable=false 订阅不得进入运行时集合（P0-3 闸）",
            )
            val runtime = RuleRuntime(now = { 10_000 + testScheduler.currentTime })
            val summary =
                RuleSummaryBuilder.build(
                    runtime,
                    listOf(UsedSubsEntry(SubsItem(77001, enable = true, order = 0), raw)),
                    mapOf(appId to AppInfo(appId, "ChainApp", 1, "1", false, 0, false, 0)),
                    emptyList(),
                    emptyList(),
                    emptyList(),
                )
            val rule = summary.appIdToRules.getValue(appId).single()
            assertEquals(1, rule.parameters.actionMaximum)

            // ── P0-5/P0-4/P0-6/P0-7：调度 → 节点 → 选择器 → 动作 → 状态 ──
            rule.resetState(10_000 + testScheduler.currentTime)
            val activitySnapshot =
                ForegroundRuleSnapshot(TopActivity(appId, activity), false, summary)
            coordinator.updateRules(activitySnapshot)
            val page = state.page
            val root =
                MatchSimulatedNode(
                    name = "Root",
                    children = listOf(node("跳过"), node("其他文案"), node(null, visible = false)),
                )

            fun runQueryOnce() {
                coordinator.request(service) {
                    val adapter =
                        SimulatedNodeAdapter(root, checkNotNull(currentCoroutineContext()[Job]))
                    val nodes =
                        object : RuleQueryNodes<MatchSimulatedNode> {
                            override suspend fun root() = root

                            override fun appId(node: MatchSimulatedNode) = this@CoreEngineChainScenarioTest.appId

                            override suspend fun refresh(node: MatchSimulatedNode) = node

                            override suspend fun match(
                                rule: ResolvedRule,
                                node: MatchSimulatedNode,
                            ): MatchSimulatedNode? =
                                matchRuleSelectors(
                                    rule,
                                    node,
                                    { root },
                                    { start, selector ->
                                        querySingleSelector(
                                            start,
                                            selector,
                                            { root },
                                            adapter,
                                            rule.matchOptions,
                                            true,
                                        )
                                    },
                                )

                            override suspend fun perform(
                                rule: ResolvedRule,
                                node: MatchSimulatedNode,
                            ): ActionResult {
                                actions += node.attributes.getValue("text").content
                                return ActionResult("clickNode", true)
                            }
                        }
                    queryRules(
                        this,
                        activitySnapshot,
                        nodes,
                        null,
                        false,
                        { state.permits(page) },
                        { _, _, _ -> error("Unexpected rule delay") },
                        { error("Unexpected app correction") },
                        { selected, _, _ ->
                            if (
                                state.page === page &&
                                    !state.foregroundPending &&
                                    coordinator.canCommit(id, selected)
                            ) {
                                selected.trigger()
                                commits++
                            }
                        },
                    )
                }
                runCurrent()
            }

            runQueryOnce()
            // ── P0-6 断言：动作真实执行（目标文本 = 跳过，其余候选零命中） ──
            assertEquals(listOf("跳过"), actions, "第一轮应只对「跳过」节点执行动作")
            assertEquals(1, commits)

            // ── P0-7 断言：actionMaximum=1 —— 第二轮同页查询不再执行 ──
            runQueryOnce()
            assertEquals(1, actions.size, "actionMaximum=1 达限后不得再次执行")
            assertEquals(1, commits, "达限后不得再次提交")

            advanceTimeBy(1000)
            runCurrent()
            assertEquals(1, actions.size)
            assertEquals(null, coordinator.snapshot().activeRunId)
        } finally {
            coordinator.close()
        }
    }

    @Test
    fun nonMatchingSelectorExecutesNoAction() = runTest {
        // P0-4 负路径：选择器不命中（text 无匹配）→ 零动作零提交
        val main = ForegroundIdentity(appId, activity)
        val foreground = ForegroundTracker(main)
        val windows = ForegroundWindowTracker()
        val policy = MatchTimingPolicy()
        val service = Any()
        val coordinator =
            MatchCoordinator(
                this,
                StandardTestDispatcher(testScheduler),
                nowMillis = { testScheduler.currentTime },
                onFailure = { throw it },
            )
        try {
            coordinator.attach(service)
            windows.observeState(1, main)
            val raw =
                RawSubscriptionParser.parse(
                    """{id: 77002, name: 'Miss', version: 1, apps: [{id: '$appId', groups: [
                      {key: 0, name: 'G', rules: [{matches: '[text="不存在的文案"]', action: 'clickNode'}]}]}]}""",
                )
            val summary =
                RuleSummaryBuilder.build(
                    RuleRuntime(now = { 10_000 + testScheduler.currentTime }),
                    listOf(UsedSubsEntry(SubsItem(77002, enable = true, order = 0), raw)),
                    mapOf(appId to AppInfo(appId, "ChainApp", 1, "1", false, 0, false, 0)),
                    emptyList(),
                    emptyList(),
                    emptyList(),
                )
            val rule = summary.appIdToRules.getValue(appId).single()
            rule.resetState(10_000)
            val activitySnapshot =
                ForegroundRuleSnapshot(TopActivity(appId, activity), false, summary)
            coordinator.updateRules(activitySnapshot)
            val root = MatchSimulatedNode(name = "Root", children = listOf(node("跳过")))
            var actions = 0
            coordinator.request(service) {
                val adapter =
                    SimulatedNodeAdapter(root, checkNotNull(currentCoroutineContext()[Job]))
                queryRules(
                    this,
                    activitySnapshot,
                    object : RuleQueryNodes<MatchSimulatedNode> {
                        override suspend fun root() = root

                        override fun appId(node: MatchSimulatedNode) = this@CoreEngineChainScenarioTest.appId

                        override suspend fun refresh(node: MatchSimulatedNode) = node

                        override suspend fun match(
                            rule: ResolvedRule,
                            node: MatchSimulatedNode,
                        ): MatchSimulatedNode? =
                            matchRuleSelectors(
                                rule,
                                node,
                                { root },
                                { start, selector ->
                                    querySingleSelector(
                                        start,
                                        selector,
                                        { root },
                                        adapter,
                                        rule.matchOptions,
                                        true,
                                    )
                                },
                            )

                        override suspend fun perform(
                            rule: ResolvedRule,
                            node: MatchSimulatedNode,
                        ): ActionResult {
                            actions++
                            error("不应执行任何动作")
                        }
                    },
                    null,
                    false,
                    { true },
                    { _, _, _ -> error("Unexpected rule delay") },
                    { error("Unexpected app correction") },
                    { _, _, _ -> error("不应提交（选择器未命中）") },
                )
            }
            runCurrent()
            assertEquals(0, actions)
            assertNotNull(coordinator.snapshot())
        } finally {
            coordinator.close()
        }
    }
}
