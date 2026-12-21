package li.gkd.app.snapshot

import kotlin.test.Test
import kotlin.test.assertNotNull
import kotlin.test.assertTrue
import li.gkd.app.model.AttrInfo
import li.gkd.app.model.ComplexSnapshot
import li.gkd.app.model.DeviceInfo
import li.gkd.app.model.NodeInfo
import li.gkd.selector.NodeAdapter
import li.gkd.selector.Selector
import li.gkd.selector.SelectorCompileResult

/**
 * v2.1.53（快照问题专项）：快照点选生成的选择器【自洽回归】。
 *
 * 病灶形态（用户实测 v2.1.52 主诉「自定义规则老是有问题」）：快照点选 →
 * 一键保存成功 → 同一广告页再次出现时规则不命中。三层链（H5 表单 → 组
 * 解析 → 评估链）已由 QuickSaveChainReproTest 验证通畅——最后可能的断点：
 * SnapshotPickSupport 生成的 shapeSelector 与引擎匹配语义不自洽
 * （vid 祖先锚在 << 组合器方向错误 / 可点祖先锚定后 @ 前缀漂移 / 尺寸
 * ±24px 容差在坐标映射后越界）。
 *
 * 本测试钉死：hitPicks 产出的每个候选选择器，必须能在【同一棵快照树】上
 * 重新命中——保存的规则对同一广告页面必须生效。
 */
class SnapshotSelectorSelfMatchTest {
    private fun attr(
        text: String? = null,
        desc: String? = null,
        vid: String? = null,
        name: String = "android.view.TextView",
        clickable: Boolean = false,
        left: Int = 0,
        top: Int = 0,
        right: Int = 1080,
        bottom: Int = 2400,
        visible: Boolean = true,
    ) = AttrInfo(
        id = null,
        vid = vid,
        name = name,
        text = text,
        desc = desc,
        clickable = clickable,
        focusable = false,
        checkable = false,
        checked = null,
        editable = false,
        longClickable = false,
        visibleToUser = visible,
        left = left,
        top = top,
        right = right,
        bottom = bottom,
        width = right - left,
        height = bottom - top,
        childCount = 0,
        index = 0,
        depth = 3,
    )

    private fun node(id: Int, pid: Int, a: AttrInfo) = NodeInfo(id, pid, null, null, a)

    private fun snap(nodes: List<NodeInfo>) =
        ComplexSnapshot(
            1L,
            "com.demo.adapp",
            null,
            2400,
            1080,
            false,
            null,
            null,
            DeviceInfo("test", "test", "test", "test", 35, "15"),
            nodes,
        )

    /** 测试节点适配器（与引擎同 API——按 nodes 列表 pid 解析父子树）。 */
    private class Adapter(private val all: List<NodeInfo>) : NodeAdapter<NodeInfo>() {
        private val byId = all.associateBy { it.id }
        private val childrenOf: Map<Int, List<NodeInfo>> =
            all.filter { it.pid >= 0 }.groupBy { it.pid }

        override fun getAttr(target: Any, name: String): Any? {
            val n = target as? NodeInfo ?: return null
            return when (name) {
                "name" -> n.attr.name
                "text" -> n.attr.text
                "desc" -> n.attr.desc
                "vid" -> n.attr.vid
                "clickable" -> n.attr.clickable
                "visibleToUser" -> n.attr.visibleToUser
                "left" -> n.attr.left
                "top" -> n.attr.top
                "right" -> n.attr.right
                "bottom" -> n.attr.bottom
                "width" -> n.attr.right - n.attr.left
                "height" -> n.attr.bottom - n.attr.top
                "childCount" -> childrenOf[n.id]?.size ?: 0
                else -> null
            }
        }

        override fun getName(node: NodeInfo): String? = node.attr.name

        override fun getChildCount(node: NodeInfo): Int = childrenOf[node.id]?.size ?: 0

        override fun getChild(node: NodeInfo, index: Int): NodeInfo? =
            childrenOf[node.id]?.get(index)

        override fun getParent(node: NodeInfo): NodeInfo? = byId[node.pid]

        override fun getNodeKey(node: NodeInfo): Any = node.id
    }

    /**
     * 三无 ✕ 图标钮（无 text/desc/vid）+ 带 vid 的广告容器祖先——
     * hitPicks 产 shape 选择器的主场景（v2.1.52 可点祖先锚 + vid 锚）。
     */
    private fun iconAdTree(): List<NodeInfo> {
        val root = node(1, -1, attr(name = "android.widget.FrameLayout", left = 0, top = 0, right = 1080, bottom = 2400))
        val adContainer = node(2, 1, attr(vid = "splash_ad_container", left = 0, top = 2000, right = 1080, bottom = 2400))
        val clickableWrap = node(3, 2, attr(name = "android.widget.FrameLayout", clickable = true, left = 40, top = 2280, right = 88, bottom = 2328))
        val iconBody = node(4, 3, attr(name = "android.widget.ImageView", left = 44, top = 2284, right = 84, bottom = 2324))
        return listOf(root, adContainer, clickableWrap, iconBody)
    }

    @Test
    fun shapeSelectorReMatchesOriginalTree() {
        val tree = iconAdTree()
        val result = SnapshotPickSupport.hitPicks(snap(tree), 0.058, 0.959)
        assertTrue(result.picks.isNotEmpty(), "✕ 图标钮位置应有候选")
        val shape = result.picks.firstOrNull { it.mode == "shape" && !it.shapeSelector.isNullOrEmpty() }
        assertNotNull(shape, "三无 ✕ 应产 shape 选择器（got modes: ${result.picks.map { it.mode }}）")
        val sel = shape!!.shapeSelector!!
        val compiled =
            when (val c = Selector.compile(sel)) {
                is SelectorCompileResult.Success -> c.value
                else -> {
                    assertTrue(false, "shape 选择器编译失败: $sel")
                    return
                }
            }
        val root = tree.first { it.id == 1 }
        val hit = Adapter(tree).querySelector(root, compiled)
        assertNotNull(hit, "生成的 shape 选择器（$sel）必须能在原树上重新命中——否则保存的规则对同一广告页永不生效（用户实测病灶形态）")
    }

    /** 带 vid 的图标钮——vid 模式选择器自洽。 */
    @Test
    fun vidSelectorReMatchesOriginalTree() {
        val tree = iconAdTree()
        val result = SnapshotPickSupport.hitPicks(snap(tree), 0.058, 0.959)
        val vidPick = result.picks.firstOrNull { it.mode == "vid" }
        if (vidPick == null) return // 无 vid 候选时 shape 用例已覆盖
        val sel = "[vid=\"${vidPick.vid}\"][clickable=true][visibleToUser=true]"
        val compiled =
            when (val c = Selector.compile(sel)) {
                is SelectorCompileResult.Success -> c.value
                else -> {
                    assertTrue(false, "vid 选择器编译失败: $sel")
                    return
                }
            }
        val root = tree.first { it.id == 1 }
        assertNotNull(Adapter(tree).querySelector(root, compiled), "vid 选择器（$sel）必须重新命中原树")
    }
}
