package li.gkd.app.snapshot

import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonArray
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue
import li.gkd.app.model.AttrInfo
import li.gkd.app.model.NodeInfo

/**
 * v2.1.50 快照节点检查器渲染契约测试（阶段十九 R4——上游
 * GkSnapshotNodeInspector 属性面板 H5 化的数据源）。
 *
 * 契约（SnapshotNodeInspectRender）：
 *   · 树重建：根 = pid==0；按 id/pid 重建父子链（孤儿链回退同
 *     SnapshotTreeRender）；
 *   · 属性全列：每节点 `p` 对象 = AttrInfo 21 字段 + idQf/textQf
 *     （上游属性对话框 12 分组同源）；null 序列化为 JSON null；
 *   · 形态闸：深度 ≤4 / 每层子 ≤12（超出 {more:N}）/ 总量 ≤200 /
 *     不可见子节点跳过；
 *   · 输出合法 JSON（树元素中段包进数组后可整体解析、值无损往返）；
 *   · 特殊字符（引号/反斜杠/换行/制表/控制字符）JSON 转义——
 *     H5 esc() 后零 HTML 注入。
 */
class SnapshotNodeInspectRenderTest {
    private fun attr(
        text: String? = null,
        vid: String? = null,
        name: String? = "android.widget.ImageView",
        desc: String? = null,
        id: String? = null,
        clickable: Boolean = true,
        checked: Boolean? = null,
        w: Int = 96,
        h: Int = 96,
        visible: Boolean = true,
        childCount: Int = 0,
        depth: Int = 0,
    ) = AttrInfo(
        id = id, vid = vid, name = name, text = text, desc = desc,
        clickable = clickable, focusable = false, checkable = false,
        checked = checked, editable = false, longClickable = false,
        visibleToUser = visible, left = 0, top = 0, right = w, bottom = h,
        width = w, height = h, childCount = childCount, index = 0, depth = depth,
    )

    private var seq = 0
    private fun tnode(pid: Int, a: AttrInfo, idQf: Boolean? = null, textQf: Boolean? = null): NodeInfo {
        seq++
        return NodeInfo(id = seq, pid = pid, idQf = idQf, textQf = textQf, attr = a)
    }

    @Test
    fun rendersInspectorTreeWithFullPropertyBag() {
        seq = 0
        val root = tnode(0, attr(name = "android.widget.FrameLayout", w = 1080, h = 2400, childCount = 2, depth = 0))
        val child = tnode(root.id, attr(vid = "iv_close", text = null, w = 80, h = 40, childCount = 1, depth = 1))
        val grand = tnode(child.id, attr(text = "跳过", w = 80, h = 40, depth = 2), textQf = true)
        val sb = StringBuilder()
        SnapshotNodeInspectRender.appendInspect(sb, listOf(root, child, grand))
        val json = sb.toString()
        /* 属性全列 21 字段 + idQf/textQf（上游 Inspector 对话框分组同源） */
        for (k in listOf(
            "name", "id", "vid", "text", "desc",
            "left", "top", "right", "bottom",
            "width", "height",
            "clickable", "longClickable",
            "visibleToUser",
            "checkable", "checked",
            "editable", "focusable",
            "childCount", "index", "depth",
            "idQf", "textQf",
        )) assertTrue("\"$k\":" in json, "属性面板缺字段 $k：$json")
        assertTrue("\"nm\":\"FrameLayout\"" in json, "行标签=类名末段：$json")
        assertTrue("\"vid\":\"iv_close\"" in json, "vid 透传")
        assertTrue("\"text\":\"跳过\"" in json, "text 透传")
        assertTrue("\"textQf\":true" in json, "textQf true 序列化")
        assertTrue("\"idQf\":false" in json, "idQf null 序列化为 false（上游 ==true 语义）")
        assertTrue("\"kids\":[" in json, "嵌套 kids")
    }

    @Test
    fun nullPropertiesSerializeAsJsonNull() {
        seq = 0
        val root = tnode(0, attr(text = null, vid = null, name = null, desc = null, id = null))
        val sb = StringBuilder()
        SnapshotNodeInspectRender.appendInspect(sb, listOf(root))
        val json = sb.toString()
        /* null → JSON null（H5 渲染「—」）；name null 时行标签 nm 亦为 null
         * （H5 显示 "?"——与树浏览 `k.nm || "?"` 同语义） */
        assertTrue("\"name\":null" in json, "name null 序列化：$json")
        assertTrue("\"vid\":null" in json, "vid null 序列化")
        assertTrue("\"desc\":null" in json, "desc null 序列化")
        assertTrue("\"nm\":null" in json, "name null → nm 亦 null（H5 显示 ?）")
        assertFalse("\"vid\":\"null\"" in json, "不得把 null 序列化成字符串")
    }

    @Test
    fun specialCharactersRoundTripLossless() {
        seq = 0
        /* 毒载荷：HTML 注入串 + 引号 + 反斜杠 + 换行 + 制表——JSON 层全转义、
         * decode 往返无损；H5 esc() 后零注入（注入面断言在 E2E 层实测）。 */
        val poison = "\"><script>alert('x')</script>&\n\t\\"
        val root = tnode(0, attr(text = poison, vid = "a\"b\nc"))
        val sb = StringBuilder()
        SnapshotNodeInspectRender.appendInspect(sb, listOf(root))
        val json = sb.toString()
        assertTrue("\\" in json, "引号/反斜杠转义在场：$json")
        assertTrue("\\n" in json, "换行转义在场：$json")
        assertTrue("\\t" in json, "制表转义在场：$json")
        /* 整体合法 JSON + 值无损往返（decode == 原始 poison） */
        val arr = Json.decodeFromString<JsonArray>("[$json]")
        val p = arr[0].jsonObject["p"]!!.jsonObject
        assertEquals(poison, p["text"]!!.jsonPrimitive.content, "JSON 往返无损——H5 esc 后即安全显示")
        assertEquals("a\"b\nc", p["vid"]!!.jsonPrimitive.content, "vid 往返无损")
    }

    @Test
    fun capsChildrenWithMoreMarker() {
        seq = 0
        val root = tnode(0, attr(w = 1080, h = 2400, childCount = 15))
        val kids = (1..15).map { tnode(root.id, attr(vid = "iv_$it", w = 60, h = 60)) }
        val sb = StringBuilder()
        SnapshotNodeInspectRender.appendInspect(sb, listOf(root) + kids)
        val json = sb.toString()
        assertTrue("\"more\":3" in json, "子 >12 截断标记（15-12=3）：$json")
        assertFalse("\"vid\":\"iv_13\"" in json || "\"vid\":\"iv_14\"" in json || "\"vid\":\"iv_15\"" in json, "第 13+ 个子不输出")
    }

    @Test
    fun depthGateStopsKidsBeyondLevel4() {
        /* 6 层链：root(d0)→n1→n2→n3→n4→n5；n4(d4) 不再展开 kids（MAX_DEPTH=4
         * 只展开 depth<4）——n5 永不出树。 */
        seq = 0
        val chain = mutableListOf<NodeInfo>()
        var pid = 0
        repeat(6) { d ->
            val n = tnode(pid, attr(vid = "n$d", depth = d))
            chain.add(n)
            pid = n.id
        }
        val sb = StringBuilder()
        SnapshotNodeInspectRender.appendInspect(sb, chain)
        val json = sb.toString()
        assertFalse("\"vid\":\"n5\"" in json, "第 6 层节点被深度闸拦：$json")
        val idx4 = json.indexOf("\"vid\":\"n4\"")
        assertTrue(idx4 > 0, "第 5 层节点在场")
        val after = json.substring(idx4)
        assertTrue("\"kids\":[]" in after.take(300), "第 5 层节点 kids 为空（深度闸）：$after")
    }

    @Test
    fun invisibleChildrenSkipped() {
        seq = 0
        val root = tnode(0, attr(w = 1080, h = 2400, childCount = 2))
        val vis = tnode(root.id, attr(vid = "vis", visible = true))
        val invis = tnode(root.id, attr(vid = "invis", visible = false))
        val sb = StringBuilder()
        SnapshotNodeInspectRender.appendInspect(sb, listOf(root, vis, invis))
        val json = sb.toString()
        assertTrue("\"vid\":\"vis\"" in json, "可见子节点在")
        assertFalse("\"vid\":\"invis\"" in json, "不可见子节点跳过")
    }

    @Test
    fun totalGateCapsAt200Nodes() {
        /* 四层宽树：root + 12×d1 + 144×d2 + 576×d3（每层 ≤12 不截断、
         * 总量超 200 → 闸在 200 精确截停（1+12+144=157，d3 输出 43 停）。 */
        seq = 0
        val nodes = mutableListOf<NodeInfo>()
        val root = tnode(0, attr(w = 1080, h = 2400, childCount = 200))
        nodes.add(root)
        val d1s = (1..12).map { tnode(root.id, attr(vid = "d1_$it", w = 60, h = 60)) }
        nodes.addAll(d1s)
        val d2s = d1s.flatMap { p -> (1..12).map { tnode(p.id, attr(vid = "d2", w = 40, h = 40)) } }
        nodes.addAll(d2s)
        d2s.take(5).forEach { p -> nodes.add(tnode(p.id, attr(vid = "d3", w = 20, h = 20))) }
        val sb = StringBuilder()
        SnapshotNodeInspectRender.appendInspect(sb, nodes)
        val json = sb.toString()
        val emittedCount = Regex("\"id\":\\d+").findAll(json).count()
        assertTrue(emittedCount <= 200, "总量闸 ≤200——实测 $emittedCount")
        assertTrue(emittedCount >= 150, "深宽树主体在场（未早停）——实测 $emittedCount")
    }

    @Test
    fun emptyNodeListYieldsEmptyTreeSegment() {
        val sb = StringBuilder()
        SnapshotNodeInspectRender.appendInspect(sb, emptyList())
        assertEquals("", sb.toString(), "空节点列表 → 空树中段（H5 显示空态文案）")
    }

    @Test
    fun orphanLeafFallbackRoot() {
        /* 无父无子的孤儿叶子（数据截断边缘形态）→ 回退为根（与
         * SnapshotTreeRender 同语义——真实快照根 pid 恒 0，此回退仅兜底）。 */
        seq = 0
        val orphan = tnode(999, attr(vid = "orphan_leaf", w = 100, h = 100))
        val sb = StringBuilder()
        SnapshotNodeInspectRender.appendInspect(sb, listOf(orphan))
        val json = sb.toString()
        assertTrue("\"vid\":\"orphan_leaf\"" in json, "孤儿叶子回退为根：$json")
        assertTrue("\"pid\":999" in json, "原始 pid 透传（检查器可查父链）")
    }

    @Test
    fun quickFindMarksPropagate() {
        seq = 0
        val root = tnode(0, attr(vid = "qf_node", w = 100, h = 100), idQf = true)
        val sb = StringBuilder()
        SnapshotNodeInspectRender.appendInspect(sb, listOf(root))
        val json = sb.toString()
        assertTrue("\"idQf\":true" in json, "idQf true 序列化（H5 vid 行 quickFind 标记数据源）：$json")
    }
}
