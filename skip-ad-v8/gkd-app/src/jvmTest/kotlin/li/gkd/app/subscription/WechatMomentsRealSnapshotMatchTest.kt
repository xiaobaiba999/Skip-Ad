package li.gkd.app.subscription

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.test.assertNull
import kotlin.test.assertTrue
import java.util.IdentityHashMap
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonArray
import kotlinx.serialization.json.JsonNull
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive
import kotlinx.serialization.json.booleanOrNull
import kotlinx.serialization.json.doubleOrNull
import kotlinx.serialization.json.intOrNull
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive
import li.gkd.selector.NodeAdapter
import li.gkd.selector.Selector
import li.gkd.selector.SelectorCompileResult

/**
 * 微信朋友圈 v14 头像判别链 × **真机快照**回归（#3159/#3343 根治的永久防线）。
 *
 * 与合成树测试（VendorSplashRulesWechatMomentsMatchTest——v6 误触治理时代）的
 * 分工：合成树证**语义**（门控/坐标数学/活动白名单），真机快照证**结构**——
 * 「合成树全绿、真机全灭」正是 48 版朋友圈修复失败的老路（旧规则找的标记
 * 在新版微信无障碍树里不存在，合成树无法暴露这一点）。
 *
 * 快照（i.gkd.li 公开，脱敏入库 resources/wechat-snapshots/——转换与脱敏
 * 策略见 scripts/convert_gkd_snapshots.py）与断言面（经 DEBUG 调试轮逐树核实）：
 * · 27969204  WeChat 8.0.69 广告卡——上游 667 变体 b「恰好5层末子」前缀因列表
 *   新增底栏失配（上游 excludeSnapshotUrls 自证），v14 变体 c 命中（修复本体）
 * · 19665911  WeChat 8.0.57 广告卡——上游变体 b 命中（上游 snapshotUrls 自证），
 *   v14 变体 c 同样命中（双代覆盖）
 * · 19717709  WeChat 8.0.54 纯普通动态页——零广告零「赞助主头像」，v14 全触发面零命中
 * · 14783802 / 15531539  WeChat 8.0.48 / 8.0.49——隐藏「广告」标记广告卡，变体 a 覆盖
 * · 15531274  WeChat 8.0.49 关闭菜单——「关闭该广告」可点击文本，②链首变体命中
 * · 14647413  WeChat 8.0.15 图标式标签钮页——①单击结构面命中
 * · 19666176 / 14647839  广告信息面板（非关闭菜单）——负样本对照
 *
 * **GKD 目标语义**：无 @ 前缀的选择器目标 = **最后单元**节点（v14 坐标变体 c
 * 的目标是头像右侧「名称/状态行」LinearLayout——坐标动作落点，与上游变体 b
 * 同构，上游校准坐标 0.9223×width 的参照系即此节点）。
 */
class WechatMomentsRealSnapshotMatchTest {
    /** 合成节点（fixture JSON → 内存树；属性表驱动）。 */
    private class N(
        val name: String,
        val attrs: Map<String, Any?> = emptyMap(),
        val children: List<N> = emptyList(),
    ) {
        var parent: N? = null

        init {
            children.forEach { it.parent = this }
        }

        fun attr(name: String): Any? =
            when (name) {
                "parent" -> parent
                "childCount" -> children.size
                "index" -> parent?.children?.indexOf(this) ?: 0
                else -> attrs[name]
            }
    }

    /** 与引擎真实语义同构的适配器（getChild(n) 属性函数——v14 变体 c 的结构链）。 */
    private class Adapter(root: N) : NodeAdapter<N>() {
        private val parents = IdentityHashMap<N, N>()

        init {
            val stack = ArrayDeque<N>()
            stack.addLast(root)
            while (stack.isNotEmpty()) {
                val node = stack.removeLast()
                node.children.forEach {
                    parents[it] = node
                    stack.addLast(it)
                }
            }
        }

        override fun getAttr(target: Any, name: String): Any? = (target as N).attr(name)

        override fun getInvoke(target: Any, name: String, args: List<Any>): Any? =
            when (name) {
                "getChild" -> (target as N).children.getOrNull(args.first() as Int)
                else -> null
            }

        override fun getName(node: N): String? = node.name

        override fun getChildCount(node: N): Int = node.children.size

        override fun getChild(node: N, index: Int): N? = node.children.getOrNull(index)

        override fun getParent(node: N): N? = parents[node]

        override fun getNodeKey(node: N): Any = node
    }

    /** fixture 反序列化 DTO（与 MatchSimulatedNode 序列化面同构）。 */
    private class Fixture(
        val snapshotId: Int,
        val appVersionName: String,
        val activityId: String,
        val root: N,
    )

    private fun load(id: Int): Fixture {
        val text =
            javaClass.getResourceAsStream("/wechat-snapshots/$id.json")!!.readBytes().decodeToString()
        val obj = Json.parseToJsonElement(text).jsonObject
        fun buildNode(el: JsonObject): N {
            val name = el["name"]!!.jsonPrimitive.content
            val attrs = mutableMapOf<String, Any?>()
            el["attributes"]?.jsonObject?.forEach { (k, v) ->
                attrs[k] =
                    when {
                        v is JsonNull -> null
                        v is JsonPrimitive && v.isString -> v.content
                        else -> v.jsonPrimitive.booleanOrNull ?: v.jsonPrimitive.intOrNull ?: v.jsonPrimitive.doubleOrNull
                    }
            }
            val children =
                (el["children"] as? JsonArray)?.map { buildNode(it.jsonObject) } ?: emptyList()
            return N(name = name, attrs = attrs, children = children)
        }
        return Fixture(
            snapshotId = id,
            appVersionName = obj["appVersionName"]!!.jsonPrimitive.content,
            activityId = obj["activityId"]!!.jsonPrimitive.content,
            root = buildNode(obj["root"]!!.jsonObject),
        )
    }

    private fun compile(selector: String): Selector =
        when (val result = Selector.compile(selector)) {
            is SelectorCompileResult.Success -> result.value
            is SelectorCompileResult.Failure -> error("选择器编译失败: $selector\n${result.error.message}")
        }

    /** 子树搜索语义（引擎同款）：querySelector 遍历后代逐个作为锚点尝试完整选择器。 */
    private fun match(selector: String, root: N): N? = Adapter(root).querySelector(root, compile(selector))

    /** 全树命中目标列表（引擎 querySelectorAll 同款——误触红线的唯一性/零命中断言面）。
     *  目标 = 最后单元节点（GKD 无 @ 语义），distinctBy 节点键。 */
    private fun allMatches(selector: String, root: N): List<N> = Adapter(root).querySelectorAll(root, compile(selector))

    private val v14App: RawSubscription.RawApp =
        VendorSplashRules.parseApp(VendorSplashRules.V14_WECHAT_MOMENTS_JSON5)!!

    private val momentsGroup: RawSubscription.RawAppGroup = v14App.groups.single()

    private val coordinateRule: RawSubscription.RawAppRule = momentsGroup.rules.single { it.key == 1 }

    private val variantA: String = coordinateRule.anyMatches!![0]

    private val variantC: String = coordinateRule.anyMatches!![1]

    private fun ruleSelector(key: Int): String = momentsGroup.rules.single { it.key == key }.matches!!.single()

    private fun closeMenuSelectors(): List<String> = momentsGroup.rules.single { it.key == 25 }.anyMatches!!

    /** 上游 667 变体(b) 原文（8.0.69 失配的「脆前缀」对照——分水岭实证）。 */
    private val upstreamVariantB =
        "[index=parent.childCount.minus(1)] >5 [getChild(0).desc\$=\"的头像\"] >2 " +
            "LinearLayout[childCount=2][getChild(0).getChild(0).text!=null][getChild(1).visibleToUser=false]"

    // ───────────────────────── 命中面（真机广告卡） ─────────────────────────

    /** ① 8.0.69 广告卡（27969204——上游 exclude 实锤的失配侧）：变体 c 命中且唯一，
     *  上游变体 b 不命中——「有人能用有人不能用」的机制本体，双向钉死。 */
    @Test
    fun variantCMatches8069AdCardWhileUpstreamBFails() {
        val f = load(27969204)
        assertEquals("8.0.69", f.appVersionName, "快照微信版本防串档")
        val hits = allMatches(variantC, f.root)
        assertEquals(1, hits.size, "v14 头像判别链在 8.0.69 广告卡命中且全树唯一（#3343 修复本体）")
        val target = hits[0]
        assertTrue(target.name.endsWith("LinearLayout"), "目标 = 最后单元（头像右侧名称/状态行——坐标动作参照系，与上游变体 b 同构）")
        assertEquals(2, target.attr("childCount"), "名称行 childCount=2（文本 + 状态行——变体 c 尾单元断言面）")
        assertTrue(allMatches(upstreamVariantB, f.root).isEmpty(), "上游变体 b 在同树零命中——「恰好5层且末子」前缀因底栏失配（上游 excludeSnapshotUrls 自证的实证复现）")
    }

    /** ② 8.0.57 广告卡（19665911——上游 snapshotUrls 收录的命中样本）：变体 c 与
     *  上游变体 b 双命中（上游在此代正常 → 正是 11 台「能用」设备的机制；v14 双代覆盖）。 */
    @Test
    fun variantCMatches8057AdCardWhereUpstreamAlsoWorks() {
        val f = load(19665911)
        assertEquals("8.0.57", f.appVersionName, "快照微信版本防串档")
        val hits = allMatches(variantC, f.root)
        assertEquals(1, hits.size, "v14 变体 c 在 8.0.57 广告卡命中且全树唯一（双代覆盖）")
        assertEquals(1, allMatches(upstreamVariantB, f.root).size, "上游变体 b 在 8.0.57 命中（上游作者收录的命中样本——「能用」侧实证）")
    }

    /** ③ 8.0.48 / 8.0.49 隐藏标记卡：变体 a 覆盖不回退（旧版微信双样本）。 */
    @Test
    fun variantAKeepsLegacyHiddenMarkerCoverage() {
        for (id in listOf(14783802, 15531539)) {
            val f = load(id)
            assertEquals(1, allMatches(variantA, f.root).size, "隐藏「广告」标记变体 a 在 WeChat ${f.appVersionName} 命中（旧版覆盖原样）")
        }
    }

    /** ④ 8.0.15 图标式标签钮（14647413）：①单击结构面命中（v6 时代规则原样）。 */
    @Test
    fun rule2BadgeButtonStillMatches8015() {
        val f = load(14647413)
        val rule2 = ruleSelector(2)
        assertEquals(1, allMatches(rule2, f.root).size, "①单击[广告] 在 8.0.15 图标式标签钮页命中（结构面原样保留）")
    }

    /** ⑤ 8.0.49 关闭菜单（15531274）：②点击[关闭] 首变体命中「关闭该广告」
     *  （可点击文本——菜单链的主路径真机回归）。 */
    @Test
    fun closeMenuChainMatchesRealMenu() {
        val f = load(15531274)
        assertEquals("8.0.49", f.appVersionName, "快照微信版本防串档")
        val selectors = closeMenuSelectors()
        assertTrue(selectors.isNotEmpty(), "关闭菜单链 anyMatches 在场")
        val perVariant = selectors.map { allMatches(it, f.root).size }
        assertTrue(perVariant.any { it > 0 }, "②点击[关闭] 至少一变体在 8.0.49 关闭菜单命中（实测首变体 text^=关闭 命中「关闭该广告」可点击钮）")
        assertEquals(1, allMatches(selectors[0], f.root).size, "首变体命中唯一（text^=\"关闭\"+clickable——无重复点击面）")
    }

    // ───────────────────────── 误触红线（真机普通动态页） ─────────────────────────

    /** ⑥ 8.0.54 纯普通动态页（19717709——零广告零赞助头像真机页）：v14 全部
     *  触发面零命中（变体 a/c + 文字面 + 结构面——#2302 红线真机实证，逐锚全扫）。 */
    @Test
    fun pureNormalTimelinePageStaysUntouched() {
        val f = load(19717709)
        assertEquals("8.0.54", f.appVersionName, "快照微信版本防串档")
        assertTrue(allMatches(variantC, f.root).isEmpty(), "变体 c（头像判别链）零命中——好友头像 desc='头像' 无「的头像」后缀")
        assertTrue(allMatches(variantA, f.root).isEmpty(), "变体 a（隐藏标记）零命中——无广告卡即无隐藏「广告」标记")
        assertTrue(allMatches(ruleSelector(0), f.root).isEmpty(), "文字面零命中")
        assertTrue(allMatches(ruleSelector(2), f.root).isEmpty(), "①单击结构面零命中")
        assertTrue(allMatches(upstreamVariantB, f.root).isEmpty(), "上游变体 b 同页也零命中（普通页无右侧结构断言面——新代微信判别面即头像后缀本身）")
    }

    /** ⑦ 8.0.15 普通动态页（14647413——**每张**普通动态的头像 desc 都带「的头像」
     *  后缀的旧代形态，#2302 误触高发代际）：坐标双变体仍零命中——判别链在
     *  「后缀人人都有」的最恶劣形态下不误触（门控 + 右侧结构断言的联合防线）。 */
    @Test
    fun oldNormalFeedWithSuffixedAvatarsStaysUntouched() {
        val f = load(14647413)
        var suffixed = 0
        fun count(n: N) {
            val d = n.attr("desc") as? String
            if (d != null && d.endsWith("的头像")) suffixed++
            n.children.forEach { count(it) }
        }
        count(f.root)
        assertTrue(suffixed >= 3, "本快照 ≥3 个「的头像」后缀头像在场（旧代普通动态的真实形态——判别面后缀在此代不成立）")
        assertTrue(allMatches(variantC, f.root).isEmpty(), "变体 c 零命中（>5 层深 + 右侧结构联合门控——普通动态的可点击卡根到头像仅 1 层，进不了 ≥4 门）")
        assertTrue(allMatches(upstreamVariantB, f.root).isEmpty(), "上游变体 b 同页零命中（末子 + >5 深联合——普通卡片不满足右列结构断言）")
    }

    // ───────────────────────── 结构与门控语义 ─────────────────────────

    /** ⑧ 变体 c 门控面剖析：头像父节点（[getChild(0).desc$=的头像] 匹配面）到
     *  可点击卡根存在 ≥4 层路径（>(n+3) 前向门控——8.0.69 真机卡由外层
     *  FrameLayout 满足；普通动态同构头像仅 1 层进不了这个门）。 */
    @Test
    fun variantCGatesAvatarDepthBelowClickableRoot() {
        val f = load(27969204)
        val avatarParents = allMatches("[getChild(0).desc\$=\"的头像\"]", f.root)
        assertEquals(1, avatarParents.size, "头像父节点唯一（判别锚面）")
        var p = avatarParents[0].parent
        var depth = 0
        var clickableAt4 = false
        while (p != null) {
            depth++
            if (p.attr("clickable") == true && depth >= 4) {
                clickableAt4 = true
                break
            }
            p = p.parent
        }
        assertTrue(clickableAt4, "头像父节点下方第 ≥4 层存在可点击卡根（>(n+3) 门控满足面；近端 RelativeLayout 3 层不满足、外端 FrameLayout 4 层满足——门控放过真卡）")
    }

    /** ⑨ 广告卡判别面唯一性：全树 desc 以「的头像」结尾的节点 = 恰好 1 个
     *  （赞助主头像——脱敏后为「主的头像」），普通动态头像 desc='头像' 不入面。 */
    @Test
    fun sponsoredAvatarIsTheUniqueDiscriminator() {
        val f = load(27969204)
        var sponsored = 0
        var normal = 0
        fun walk(n: N) {
            val d = n.attr("desc") as? String
            if (d != null) {
                when {
                    d.endsWith("的头像") -> sponsored++
                    d == "头像" -> normal++
                }
            }
            n.children.forEach { walk(it) }
        }
        walk(f.root)
        assertEquals(1, sponsored, "真机 8.0.69 广告卡的赞助主头像唯一（判别面唯一性）")
        assertTrue(normal >= 1, "同页普通动态头像 desc='头像' 在场（对照组）")
    }

    /** ⑩ 坐标数学：v14 坐标规则 position(0.9223, 0.5) 落点参照系 = 命中目标
     *  （名称行——上游校准原样），公式与上游字节级一致。 */
    @Test
    fun coordinateMathKeepsUpstreamCalibration() {
        val f = load(27969204)
        val hits = allMatches(variantC, f.root)
        assertTrue(hits.isNotEmpty(), "命中在场才有坐标落点")
        val width = hits[0].attr("width") as? Int ?: 0
        val position = assertNotNull(coordinateRule.position, "坐标规则必带 position")
        assertEquals("width * 0.9223", position.left, "left 上游校准原样")
        assertEquals("height * 0.5", position.top, "top 上游校准原样")
        assertTrue(width > 0, "命中目标宽度在场（$width——坐标公式输入面）")
    }

    /** ⑪ 升级链守护（与真机树联动的契约面）：v6/v13 基准的坐标规则**无**
     *  anyMatches 头像链——升级前的存量规则在 8.0.69 必然全灭（修复必要性的
     *  反向证明），v14 链升级后覆盖。 */
    @Test
    fun preV14RulesCannotMatch8069() {
        val f = load(27969204)
        val v6Coordinate =
            VendorSplashRules.parseApp(VendorSplashRules.V6_WECHAT_MOMENTS_JSON5)!!
                .groups.single().rules.single { it.key == 1 }.matches!!.single()
        assertNull(match(v6Coordinate, f.root), "v6/v13 存量坐标规则（仅隐藏标记）在 8.0.69 零命中——「开了不跳」的机制本体（升级链必要性实证）")
        assertEquals(1, allMatches(variantC, f.root).size, "v14 变体 c 命中（升级后覆盖）")
    }
}
