package li.gkd.app.snapshot

import li.gkd.app.model.ComplexSnapshot
import li.gkd.app.model.NodeInfo

/**
 * v2.1.41 快照点选（GKD 正统选点路线）——用户实锤「拍屏识别不到按钮」
 * （v2.1.40 快照选择器只有文字清单：图标/无字钮若无 vid、或不满足
 * SnapshotRulePicks 的形态闸（可点+32~256px+子≤4），在清单里永不可见，
 * 用户广告里的按钮（美团左下角无字 ✕ 这类）彻底没法选——清单是「枚举
 * 过滤后的候选」，点选是「所见即所得」）。
 *
 * 路线 = GKD 快照检查器的核心交互 H5 化：H5 展示快照截图本体，用户在
 * **按钮所在位置**点一下 → 本模块用 [SnapshotNodeTree.hit]（与 GKD 同源
 * 的命中算法：包含该点的节点集合 → 剔除纯粹祖先容器 → 面积升序）拿到
 * 候选链，逐个生成「可直接建规则」的属性面（文字/描述/控件 id），三面
 * 全无时生成结构选择器（类名+尺寸±容差，可锚定最近的带 vid 祖先）——
 * **任何在截图上看得见、无障碍树里摸得着的按钮都能选**，不再依赖候选
 * 清单的形态闸放行。
 *
 * 坐标系：H5 传相对坐标（0..1，除以显示尺寸——与传输分辨率/缩放解耦），
 * 本模块乘以快照节点坐标系的满幅尺寸（节点 bounds 的最大右/下边缘）。
 */
object SnapshotPickSupport {
    /** 单次点选返回的候选上限（hit 链面积升序取前 N——最内层最可能
     * 是按钮本体，外层是容器；清单足够用户挑，超出的都是大容器）。 */
    const val MAX_PICKS = 6

    /** 点选落空（点到纯空白）时的近邻搜索容差：屏幕短边的 4%——
     * 手指按 44px 触控目标打到按钮边缘的常见偏差都在射程内。 */
    private const val NEAR_TOLERANCE_RATIO = 0.04

    data class HitPick(
        val text: String?,
        val desc: String?,
        val vid: String?,
        val name: String?,
        val clickable: Boolean,
        val visibleToUser: Boolean,
        val left: Int,
        val top: Int,
        val right: Int,
        val bottom: Int,
        val width: Int,
        val height: Int,
        val childCount: Int,
        val depth: Int,
        /** 建规则的属性面：text / desc / vid / shape（结构选择器——三面全无）。 */
        val mode: String,
        /** 结构面（shape）时生成的完整 GKD 选择器；其余面为 null（H5 表单
         * 既有三档按 mode 预填自动生成）。 */
        val shapeSelector: String?,
        /** shape 面时：最近带 vid 祖先的短名（锚点展示用，null=无锚点）。 */
        val anchorVid: String?,
        /** v2.1.51：视觉识别标注（"close"=截图几何识别为关闭 ✕——
         * IconHintAnnotator 智慧树式图标钮识别；点选候选链展示徽标，
         * 用户点到三无自绘钮时直接看到「这是关闭钮」）。 */
        val iconHint: String? = null,
        /** v2.1.52：目标节点不可点时结构选择器锚到【可点祖先】——true =
         * 选择器匹配的是它外层的可点容器（点击落在同一位置，语义从
         * 「点 ImageView」变「点它外层按钮」，命中后才真的有 onClick）。
         * H5 用此字段提示用户「点的是它外层按钮」。 */
        val clickWrap: Boolean = false,
    )

    data class HitResult(
        /** 候选链（hit 面积升序 / 近邻距离升序）。 */
        val picks: List<HitPick>,
        /** 命中方式：point（点中节点）/ near（落空的近邻兜底）。 */
        val kind: String,
        /** 快照坐标系满幅宽（H5 换算与展示）。 */
        val screenW: Int,
        /** 快照坐标系满幅高。 */
        val screenH: Int,
    )

    /** 相对坐标（0..1）点选。relX/relY 越界按边界收敛；无节点返回 kind=point
     * 的空候选（H5 给出「这里没有控件」引导）。 */
    fun hitPicks(
        snapshot: ComplexSnapshot,
        relX: Double,
        relY: Double,
    ): HitResult {
        val nodes = snapshot.nodes
        if (nodes.isEmpty()) {
            return HitResult(emptyList(), "point", 0, 0)
        }
        val screenW = nodes.asSequence().filter { it.attr.hasArea && it.attr.right > 0 }.maxOf { it.attr.right }
        val screenH = nodes.asSequence().filter { it.attr.hasArea && it.attr.bottom > 0 }.maxOf { it.attr.bottom }
        if (screenW <= 0 || screenH <= 0) {
            return HitResult(emptyList(), "point", 0, 0)
        }
        val x = (relX.coerceIn(0.0, 1.0) * screenW).toFloat()
        val y = (relY.coerceIn(0.0, 1.0) * screenH).toFloat()
        val tree = SnapshotNodeTree(snapshot)
        val hitIds = tree.hit(x, y).take(MAX_PICKS)
        // 实用命中 = 候选链里有可点节点或小节点（≤屏幕面积 6.25% = 线性 25%）。
        // 只命中全屏/半屏容器（点到纯空白——真实快照恒有全屏根容器，hit
        // 永不空）时走近邻兜底：把手指附近的小钮/可点钮找出来才对用户有用。
        val usefulHit =
            hitIds.any { id ->
                tree.nodes[id]?.attr?.let { it.clickable || it.width.toLong() * it.height <= screenW.toLong() * screenH / 16 } == true
            }
        val kind: String
        val ordered: List<NodeInfo>
        if (hitIds.isNotEmpty() && usefulHit) {
            kind = "point"
            ordered = hitIds.mapNotNull { tree.nodes[it] }
        } else {
            // 落空兜底：近邻搜索（可见节点，优先可点小钮，按中心距升序）
            kind = "near"
            val tol = (minOf(screenW, screenH) * NEAR_TOLERANCE_RATIO).toInt().coerceAtLeast(24)
            ordered =
                nodes
                    .asSequence()
                    .filter {
                        it.attr.hasArea &&
                            it.attr.visibleToUser &&
                            // 排除巨型容器（≥屏幕面积 1/4——根容器/半屏布局
                            // 对「点偏了」场景无意义，近邻只找按钮级节点）
                            it.attr.width.toLong() * it.attr.height <= screenW.toLong() * screenH / 4
                    }
                    .map { n ->
                        val cx = (n.attr.left + n.attr.right) / 2.0
                        val cy = (n.attr.top + n.attr.bottom) / 2.0
                        val d = kotlin.math.hypot(cx - x, cy - y)
                        // 可点小钮加权：同距离下可点优先、小面积优先
                        val bonus =
                            (if (n.attr.clickable) 0.0 else tol.toDouble()) +
                                (n.attr.width * n.attr.height) / 1e6
                        n to (d + bonus)
                    }
                    .filter { it.second <= tol * 2 }
                    .sortedBy { it.second }
                    .take(MAX_PICKS)
                    .map { it.first }
                    .toList()
        }
        val picks =
            ordered.map { pickOf(tree, it) }
                .let { list ->
                    if (list.size > 1) {
                        // 稳定排序：带锚 shape 候选 > 无锚 shape（其余保持
                        // hit 面积序——重复命中同一位置时，可锚定的结构候选
                        // 信息量更大，排前面让用户第一眼就是最优选择）
                        list.sortedBy { it.mode == "shape" && it.anchorVid == null }
                    } else {
                        list
                    }
                }
        return HitResult(picks, kind, screenW, screenH)
    }

    /** 节点 → 建规则候选（属性面优先级：文字 > 描述 > 控件 id > 结构）。 */
    private fun pickOf(tree: SnapshotNodeTree, node: NodeInfo): HitPick {
        val attr = node.attr
        val text = attr.text?.trim()?.takeIf { it.isNotEmpty() }
        val desc = attr.desc?.trim()?.takeIf { it.isNotEmpty() }
        val vid = attr.vid?.trim()?.takeIf { it.isNotEmpty() }
        val mode: String
        var shapeSelector: String? = null
        var anchorVid: String? = null
        var clickWrap = false
        if (text != null) {
            mode = "text"
        } else if (desc != null) {
            mode = "desc"
        } else if (vid != null) {
            mode = "vid"
        } else {
            // 三面全无（自绘/纯图形钮——用户实锤的「识别不到」终态）。
            //
            // ══ v2.1.52「规则开启后不生效」自定义规则暗病修复 ══
            // 病灶：旧结构选择器不携带 clickable 约束，且三无钮本体（如
            // FrameLayout 里的 ImageView 图形本体）通常【不可点】——
            // 可点的是它外层容器。旧选择器按「点名+尺寸」匹配到的是
            // 不可点本体 → 引擎命中后 ACTION_CLICK 在不可点节点上必败
            // → 「规则在、开着、就是不跳」（用户实锤主诉）。
            // 修复：目标不可点时向上找最近【可点祖先】（≤4 跳、面积
            // ≤6×本体——再大的是容器不是按钮），结构选择器改锚它并带
            // [clickable=true]；本体可点则直接带 [clickable=true]。
            // 找不到可点祖先（纯展示图形）：保留本体选择器不带
            // clickable（click 动作会回退中心手势点击，保底可用）。
            val target = clickableTarget(tree, node)
            val tAttr = target.attr
            clickWrap = target.id != node.id
            val name = tAttr.name ?: "View"
            val wLo = (tAttr.width - 24).coerceAtLeast(1)
            val wHi = tAttr.width + 24
            val hLo = (tAttr.height - 24).coerceAtLeast(1)
            val hHi = tAttr.height + 24
            anchorVid = nearestVidAncestor(tree, target.pid)
            mode = "shape"
            val base =
                "@[name=\"$name\"][width>=$wLo && width<=$wHi]" +
                    "[height>=$hLo && height<=$hHi]" +
                    (if (clickWrap || attr.clickable) "[clickable=true]" else "") +
                    "[visibleToUser=true]"
            shapeSelector =
                if (anchorVid != null) {
                    "$base << [vid=\"$anchorVid\"]"
                } else {
                    base
                }
        }
        return HitPick(
            text = text,
            desc = desc,
            vid = vid,
            name = attr.name,
            clickable = attr.clickable,
            visibleToUser = attr.visibleToUser,
            left = attr.left,
            top = attr.top,
            right = attr.right,
            bottom = attr.bottom,
            width = attr.width,
            height = attr.height,
            childCount = attr.childCount,
            depth = attr.depth,
            mode = mode,
            shapeSelector = shapeSelector,
            anchorVid = anchorVid,
            iconHint = node.iconHint,
            clickWrap = clickWrap,
        )
    }

    /**
     * v2.1.52：结构规则的点击目标。本体可点 → 本体；不可点 → 最近【可点
     * 祖先】（≤4 跳，且面积 ≤ 6× 本体——更大的祖先是大容器：点它中心
     * 有误点广告本体的风险，宁可不锚）；都没有 → 返回本体（选择器不带
     * clickable，引擎 click 动作回退中心手势点击保底）。
     */
    private fun clickableTarget(tree: SnapshotNodeTree, node: NodeInfo): NodeInfo {
        if (node.attr.clickable) return node
        val area = node.attr.width.toLong() * node.attr.height
        var current = tree.nodes[node.pid]
        var hops = 0
        while (current != null && hops < 4) {
            val a = current.attr
            if (a.clickable && a.hasArea) {
                return if (a.width.toLong() * a.height <= area * 6) current else node
            }
            current = tree.nodes[current.pid]
            hops++
        }
        return node
    }

    /** 最近带 vid 的祖先短名（结构面锚点）。 */
    private fun nearestVidAncestor(tree: SnapshotNodeTree, pid: Int): String? {
        var current = tree.nodes[pid]
        var hops = 0
        while (current != null && hops < 24) {
            current.attr.vid?.trim()?.takeIf { it.isNotEmpty() }?.let { return it }
            current = tree.nodes[current.pid]
            hops++
        }
        return null
    }
}
