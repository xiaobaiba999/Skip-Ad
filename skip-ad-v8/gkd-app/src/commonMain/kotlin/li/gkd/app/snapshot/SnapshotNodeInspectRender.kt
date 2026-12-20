package li.gkd.app.snapshot

import li.gkd.app.model.NodeInfo

/**
 * v2.1.50 快照节点检查器渲染（阶段十九 R4 · GKD 上游 GkSnapshotNodeInspector
 * 属性面板能力的 H5 化——路线图 §B3-N3 / §E2-R4）。
 *
 * 上游能力（GkSnapshotNodeInspector.GkSnapshotNodePropertiesDialog）：点任意
 * 节点 → 属性全列对话框，按组展示 name / id / vid / text / desc / left·top·
 * right·bottom / width·height / clickable·longClickable / visibleToUser /
 * checkable·checked / editable·focusable / childCount·index·depth（AttrInfo 全
 * 21 字段），idQf/textQf 命中时对应行带 quickFind 标记。
 *
 * 本项目 H5 化：快照详情页「节点检查器」折叠区数据源——本渲染器把整棵树
 * （树重建与形态闸同 [SnapshotTreeRender] 口径：深度 ≤4 / 每层子 ≤12 / 总量
 * ≤200 / 仅可见节点）序列化为 JSON，每节点附 `p` 属性对象（21 字段全列 +
 * idQf/textQf）——H5 点节点行即展开属性面板（分组渲染、null 值显示「—」）。
 *
 * 树重建：NodeInfo.id/pid 父子链（根节点 pid 恒 0；孤儿链回退同
 * SnapshotTreeRender）。纯函数无 IO：jvmTest 可测（与 SnapshotTreeRender /
 * SnapshotRulePicks 同纪律）。
 */
object SnapshotNodeInspectRender {
    private const val MAX_DEPTH = 4
    private const val MAX_CHILDREN = 12
    private const val MAX_TOTAL = 200

    /** nodes（快照全量）→ 检查器树形 JSON 附加进 sb（"tree":[...] 的中段）。 */
    fun appendInspect(sb: StringBuilder, nodes: List<NodeInfo>) {
        val byPid = nodes.groupBy { it.pid }
        val roots = nodes.filter { it.pid == 0 }
        val effective = if (roots.isNotEmpty()) roots else nodes.filter { n -> byPid.keys.none { it == n.id } && nodes.none { it.id == n.pid } }
        val emitted = Counter()
        var first = true
        for (r in effective) {
            if (!emitNode(sb, r, byPid, 0, first, emitted)) break
            first = false
        }
    }

    /** 单节点递归输出；返回 false = 总量闸触发（停止追加）。 */
    private fun emitNode(
        sb: StringBuilder,
        n: NodeInfo,
        byPid: Map<Int, List<NodeInfo>>,
        depth: Int,
        first: Boolean,
        emitted: Counter,
    ): Boolean {
        if (emitted.n >= MAX_TOTAL) return false
        emitted.n++
        if (!first) sb.append(',')
        val a = n.attr
        sb.append("{\"id\":").append(n.id)
        sb.append(",\"pid\":").append(n.pid)
        sb.append(",\"nm\":").append(jsonStr(a.name?.substringAfterLast('.')))
        /* 属性全列（上游 GkSnapshotNodePropertiesDialog 同组同序）。
         * null 字段输出 JSON null——H5 属性面板渲染「—」（上游 null 弱化色
         * 对应物）；idQf/textQf 仅 true 时置 true（null 序列化为 false，
         * 与上游 `== true` 判定语义一致）。 */
        sb.append(",\"p\":{\"name\":").append(jsonStr(a.name))
        sb.append(",\"id\":").append(jsonStr(a.id))
        sb.append(",\"vid\":").append(jsonStr(a.vid))
        sb.append(",\"text\":").append(jsonStr(a.text))
        sb.append(",\"desc\":").append(jsonStr(a.desc))
        sb.append(",\"left\":").append(a.left)
        sb.append(",\"top\":").append(a.top)
        sb.append(",\"right\":").append(a.right)
        sb.append(",\"bottom\":").append(a.bottom)
        sb.append(",\"width\":").append(a.width)
        sb.append(",\"height\":").append(a.height)
        sb.append(",\"clickable\":").append(a.clickable)
        sb.append(",\"longClickable\":").append(a.longClickable)
        sb.append(",\"visibleToUser\":").append(a.visibleToUser)
        sb.append(",\"checkable\":").append(a.checkable)
        sb.append(",\"checked\":").append(a.checked ?: "null")
        sb.append(",\"editable\":").append(a.editable)
        sb.append(",\"focusable\":").append(a.focusable)
        sb.append(",\"childCount\":").append(a.childCount)
        sb.append(",\"index\":").append(a.index)
        sb.append(",\"depth\":").append(a.depth)
        sb.append(",\"idQf\":").append(n.idQf == true)
        sb.append(",\"textQf\":").append(n.textQf == true)
        sb.append('}')
        sb.append(",\"kids\":[")
        if (depth < MAX_DEPTH) {
            val kids = (byPid[n.id] ?: emptyList()).filter { it.attr.visibleToUser }
            val shown = kids.take(MAX_CHILDREN)
            var kFirst = true
            for (k in shown) {
                if (!emitNode(sb, k, byPid, depth + 1, kFirst, emitted)) {
                    kFirst = false
                    break
                }
                kFirst = false
            }
            if (kids.size > MAX_CHILDREN) {
                if (!kFirst) sb.append(',')
                sb.append("{\"more\":").append(kids.size - MAX_CHILDREN).append('}')
            }
        }
        sb.append("]}")
        return emitted.n < MAX_TOTAL
    }

    /** JSON 字符串转义（自含——与 SnapshotTreeRender.jsonStr 逐字节同语义）。 */
    private fun jsonStr(s: String?): String {
        if (s == null) return "null"
        val b = StringBuilder(s.length + 8)
        b.append('"')
        for (c in s) {
            when {
                c == '"' -> b.append("\\\"")
                c == '\\' -> b.append("\\\\")
                c == '\n' -> b.append("\\n")
                c == '\r' -> b.append("\\r")
                c == '\t' -> b.append("\\t")
                c.code < ' '.code -> b.append(String.format("\\u%04x", c.code))
                else -> b.append(c)
            }
        }
        b.append('"')
        return b.toString()
    }

    /** 深度遍历计数器（KMP commonMain 无 intArrayOf——用轻量类跨平台）。 */
    private class Counter(var n: Int = 0)
}
