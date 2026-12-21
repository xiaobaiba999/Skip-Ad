package li.gkd.app.snapshot

import li.gkd.app.model.NodeInfo
import kotlin.math.abs
import kotlin.math.max
import kotlin.math.min

/**
 * ═══ v2.1.51 快照模块重写：智慧树式图标钮视觉识别（#3335 用户指令
 * 「快照模块进行重写，模拟智慧树的实现方式实现能识别到那些现在版本快照
 * 识别不到的关闭按钮×等等这样的图标按钮」）═══
 *
 * 病灶（用户实锤链）：广告关闭钮常是自绘符号 ✕——无 text、无
 * contentDescription、无 vid（#3335 小拉出行/云马校园实锤）——无障碍树里
 * 它只是个「三无 View」，v2.1.40 的 iconOnly 候选清单只能把它列为「无字
 * 图标」，用户不知道哪个是关闭钮；点选（shape 模式）能选但靠肉眼对位。
 * 智慧树类脚本（Autovisor 等）的解法 = 定时截图 + OpenCV 模板匹配——
 * 本模块同思想落地：**快照采集时同步截屏已在链上（SnapshotCaptureHost），
 * 对无障碍树的三无叶子节点做截图区域视觉识别，命中即合成 iconHint 标注**
 * ——快照页/候选清单/点选链全链可见「这是关闭钮」，规则直接可选可建。
 *
 * 方法差异说明（智慧树是全屏模板匹配，我们是节点区域几何识别）：按钮在
 * 无障碍树里有 bounds（智慧树没有——它只能全屏扫），已知区域后无需模板
 * 资产（不同 app 的 ✕ 粗细/衬线/圆圈包裹差异大，固定模板泛化差），改用
 * **X 形几何特征**：背景估计（边界环带中值）→ 前景分离（与背景差）→
 * 双对角线暗像素占比（X 的定义性特征）+ 中心区前景占比上下限（排除实心
 * 方块/空节点）。识别成本 ~每节点 64x64 灰度网格 × O(1) 采样，单快照
 * <1ms 级（上限 40 候选），纯函数 jvmTest 直测（合成灰度平面）。
 *
 * 降级安全：截图缺失（FLAG_SECURE/黑屏/A11y 截图失败）→ plane=null →
 * 返回空标注，快照行为与旧版完全一致（视觉识别是纯增益层）。
 */
object IconHintAnnotator {
    /** 识别出的图标语义（当前仅关闭钮——「等等」留扩展位）。 */
    const val HINT_CLOSE = "close"

    /** 候选节点分析上限（小面积优先——按钮级节点；超出的当屏大容器不判）。 */
    private const val MAX_CANDIDATES = 40

    /** 节点区域映射到灰度平面后的最小分析尺寸（px）——更小无法可靠采样。 */
    private const val MIN_PLANE_SIZE = 12

    /** 节点区域映射上限（大节点按比例缩到该尺寸分析——性能上界）。 */
    private const val MAX_PLANE_SIZE = 96

    /** 前景判定：与背景亮度差 ≥ 此值视为图形像素（X 线条/图标主体）。 */
    private const val FG_CONTRAST = 42

    /** 主/副对角线前景占比阈值（X 定义性特征：两线都要浓）。 */
    private const val DIAGONAL_FG_RATIO = 0.58

    /** 中心区前景占比上限（超过 = 实心方块/图片/过密图形，不是 X）。
     * 醒图广告实图扫描实证：星形/花瓣贴纸中心 fg 达 0.50~0.61，与粗体 ✕
     * （笔画宽 16% 时 ≈ 0.58）在同区间——中心占比无法区分两者，区分交给
     * 【锥度闸】（X 笔画等宽、星形射线从中心向两端变细，见 taperUniform）。 */
    private const val CENTER_FG_MAX = 0.62

    /** 中心区前景占比下限（低于 = 区域内几乎无图形——空白/纯背景）。 */
    private const val CENTER_FG_MIN = 0.10

    /** 背景估计环带宽（区域边长的比例）——避开中央图形取边界底色。 */
    private const val BG_BAND_RATIO = 0.14

    // ══ v2.1.52 圆片衬底二段识别（用户实锤「这个还是识别不到」）══
    // 一段环带背景只适配「钮自带静边」形态（✕ 直接画在纯色底上）；
    // 大量广告关闭钮是「圆片衬底」——白圆片+灰✕ / 半透明黑圆+白✕——
    // 圆片外围就是广告图片本体，环带落在照片上 → 中值背景被照片噪声
    // 拉偏 → 对角线前景占比骤降误拒（用户截图实锤链：一段识别零命中）。
    // 二段 = 直方图主色作衬底色再判一次：主色占比 ≥ [DISC_MIN_DOMINANCE]
    // 才入场（衬底主导，照片噪声进不来）；✕ 笔画与衬底反差构成前景，
    // 中心前景占比天然落在细线区间——门与一段同严（对角线双 ≥0.58 +
    // 中心 [0.10, 0.62]），不放松任何阈值。

    /** 二段门：主色（圆片衬底色）占区域像素比 ≥ 此值才入场。 */
    private const val DISC_MIN_DOMINANCE = 0.55

    /** 锥度闸：1/4 与 3/4 段点垂直游程 / 中心交叉游程 ≥ 此值才过（X 等宽
     * 笔画 ≈1.0；四角星射线锥形收窄 ≈0.2~0.45 → 拒）。 */
    private const val TAPER_MIN_UNIFORM = 0.5

    /**
     * 灰度平面：截图降采样灰度（android 侧一次构建；scale = width/screenW）。
     * 纯函数算法在此平面上采样——与 Bitmap API 解耦，jvmTest 可合成。
     */
    class LuminancePlane(
        val data: IntArray,
        val width: Int,
        val height: Int,
        /** 节点坐标系满幅宽（截图原始坐标系宽——节点 bounds 与它同系）。 */
        val screenW: Int,
    ) {
        val scale: Double
            get() = if (screenW > 0) width.toDouble() / screenW else 1.0
    }

    /** 候选筛选：无障碍树里「三无」小叶子（疑似自绘图标钮）。 */
    private fun isIconCandidate(n: NodeInfo): Boolean {
        val a = n.attr
        if (!a.visibleToUser || !a.hasArea) return false
        val text = a.text?.trim().orEmpty()
        val desc = a.desc?.trim().orEmpty()
        if (text.isNotEmpty() || desc.isNotEmpty()) return false // 有文字面 → 文字规则可达，无需视觉
        val w = a.width
        val h = a.height
        if (w < 16 || h < 16) return false // 装饰点
        if (w > 320 || h > 320) return false // 容器/卡片（点它=打开广告）
        val ratio = w.toDouble() / h
        if (ratio < 0.35 || ratio > 2.9) return false // 细长条（分隔线/进度条）
        if (a.childCount > 2) return false // 复合节点（列表项/嵌套容器）
        return true
    }

    /**
     * 主入口：nodes + 灰度平面 → nodeId → iconHint 标注（空 map = 无命中）。
     * plane 为 null（截图缺失）时直接返回空 map（降级 = 旧行为）。
     * topOffset：截图顶部被裁掉的高度（状态栏裁剪——节点坐标 y 需先减它；
     * 0 = 未裁剪）。
     */
    fun annotate(
        nodes: List<NodeInfo>,
        plane: LuminancePlane?,
        topOffset: Int = 0,
    ): Map<Int, String> {
        if (plane == null || nodes.isEmpty()) return emptyMap()
        val candidates =
            nodes.filter(::isIconCandidate)
                .sortedBy { it.attr.width.toLong() * it.attr.height } // 小钮优先（关闭钮几乎总是小节点）
                .take(MAX_CANDIDATES)
        val result = HashMap<Int, String>()
        for (n in candidates) {
            if (isCloseGlyph(plane, n.attr.left, n.attr.top - topOffset, n.attr.right, n.attr.bottom - topOffset)) {
                result[n.id] = HINT_CLOSE
            }
        }
        return result
    }

    /**
     * X 形判定核心（屏幕坐标区域 → 灰度平面采样）：
     * 1. 区域映射到平面（等比双线性网格采样，≤[MAX_PLANE_SIZE]）；
     * 2. 背景亮度 = 边界环带中值（避开中央图形）；
     * 3. 前景 = |lum - bg| ≥ [FG_CONTRAST]；
     * 4. X 判定：双对角线前景占比均 ≥ [DIAGONAL_FG_RATIO] 且中心区前景占比
     *    在 [CENTER_FG_MIN, CENTER_FG_MAX]（浓而不过满——细线特征）。
     */
    internal fun isCloseGlyph(
        plane: LuminancePlane,
        left: Int,
        top: Int,
        right: Int,
        bottom: Int,
    ): Boolean {
        if (left >= right || top >= bottom) return false
        val scale = plane.scale
        val pl = (left * scale).toInt()
        val pt = (top * scale).toInt()
        val pr = (right * scale).toInt()
        val pb = (bottom * scale).toInt()
        if (pr <= pl || pb <= pt) return false
        // 区域越界裁剪（部分滚出屏幕的节点取可见部分）
        val cl = max(pl, 0)
        val ct = max(pt, 0)
        val cr = min(pr, plane.width - 1)
        val cb = min(pb, plane.height - 1)
        if (cr - cl < MIN_PLANE_SIZE || cb - ct < MIN_PLANE_SIZE) return false
        val w = cr - cl + 1
        val h = cb - ct + 1
        // 网格降采样到 [MIN_PLANE_SIZE, MAX_PLANE_SIZE] 方形分析面
        val size = min(max(min(w, h), MIN_PLANE_SIZE), MAX_PLANE_SIZE)
        val grid = IntArray(size * size)
        val sx = w.toDouble() / size
        val sy = h.toDouble() / size
        for (gy in 0 until size) {
            val y = ct + ((gy + 0.5) * sy).toInt().coerceAtMost(h - 1)
            for (gx in 0 until size) {
                val x = cl + ((gx + 0.5) * sx).toInt().coerceAtMost(w - 1)
                grid[gy * size + gx] = plane.data[y * plane.width + x]
            }
        }
        // 背景候选：①边界环带中值（钮自带静边形态）；②直方图主色（v2.1.52
        // 圆片衬底形态——主色占比达 [DISC_MIN_DOMINANCE] 才入场）
        val band = max(1, (size * BG_BAND_RATIO).toInt())
        val ring = ArrayList<Int>(size * 4)
        for (g in 0 until size) {
            ring.add(grid[band * size + g]) // 上环带
            ring.add(grid[(size - 1 - band) * size + g]) // 下环带
            ring.add(grid[g * size + band]) // 左环带
            ring.add(grid[g * size + (size - 1 - band)]) // 右环带
        }
        ring.sort()
        val bgRing = ring[ring.size / 2]
        // 直方图主色（256 桶——灰度平面全值域；同色聚拢的衬底必然是峰）
        val hist = IntArray(256)
        for (v in grid) hist[v.coerceIn(0, 255)]++
        var peakIdx = 0
        for (i in 1 until 256) {
            if (hist[i] > hist[peakIdx]) peakIdx = i
        }
        val peakRatio = hist[peakIdx].toDouble() / grid.size
        val bgDisc =
            if (peakRatio >= DISC_MIN_DOMINANCE) peakIdx else null
        // 任一背景候选过 X 判定即命中（互斥形态，双严门不变）
        if (xSignaturePass(grid, size, bgRing)) return true
        if (bgDisc != null && bgDisc != bgRing && xSignaturePass(grid, size, bgDisc)) return true
        return false
    }

    /** 指定背景亮度下的 X 判定（对角线双 ≥ [DIAGONAL_FG_RATIO] + 中心区
     * 前景占比 ∈ [CENTER_FG_MIN, CENTER_FG_MAX]——v2.1.52 抽函数复用，
     * 阈值零变化）。 */
    private fun xSignaturePass(grid: IntArray, size: Int, bg: Int): Boolean {
        fun isFg(lum: Int): Boolean = abs(lum - bg) >= FG_CONTRAST
        // 双对角线前景占比（中心 72% 线段，各采 size*2 点）
        val seg = 0.72
        val samples = size * 2
        var d1 = 0
        var d2 = 0
        for (i in 0 until samples) {
            val t = seg * (i.toDouble() / (samples - 1)) + (1 - seg) / 2
            val o = (1 - t) * (size - 1)
            val v = t * (size - 1)
            // 主对角线（左上→右下）
            val gx1 = o.toInt().coerceIn(0, size - 1)
            val gy1 = o.toInt().coerceIn(0, size - 1)
            val gx2 = v.toInt().coerceIn(0, size - 1)
            val gy2 = v.toInt().coerceIn(0, size - 1)
            // 副对角线（右上→左下）
            val gx3 = (size - 1 - o).toInt().coerceIn(0, size - 1)
            val gy3 = o.toInt().coerceIn(0, size - 1)
            val gx4 = (size - 1 - v).toInt().coerceIn(0, size - 1)
            val gy4 = v.toInt().coerceIn(0, size - 1)
            if (isFg(grid[gy1 * size + gx1])) d1++
            if (isFg(grid[gy2 * size + gx2])) d1++
            if (isFg(grid[gy3 * size + gx3])) d2++
            if (isFg(grid[gy4 * size + gx4])) d2++
        }
        val r1 = d1.toDouble() / (samples * 2)
        val r2 = d2.toDouble() / (samples * 2)
        if (r1 < DIAGONAL_FG_RATIO || r2 < DIAGONAL_FG_RATIO) return false
        // v2.1.52 锥度闸：X 笔画全程等宽，四角星射线从中心向角端锥形收窄
        //（醒图广告实图扫描实证：星形贴纸对角线双占比与中心占比均落在 ✕
        // 同区间，占比类指标无法区分——几何上稳定差异是笔画宽度随位置的
        // 变化率）。沿主对角线取笔画延伸范围，近端 10% 与 40% 处的垂直游程
        // 比：< 0.5 = 锥形（星形/花瓣）拒。
        if (!taperUniform(grid, size, ::isFg)) return false
        // 中心区前景占比上下限
        val core = (size * 0.14).toInt().coerceAtLeast(1)
        var fg = 0
        var total = 0
        for (gy in core until size - core) {
            for (gx in core until size - core) {
                total++
                if (isFg(grid[gy * size + gx])) fg++
            }
        }
        if (total == 0) return false
        val fgRatio = fg.toDouble() / total
        return fgRatio in CENTER_FG_MIN..CENTER_FG_MAX
    }

    /**
     * 锥度闸（v2.1.52 星形贴纸拒识）。
     *
     * 主对角线上前景笔画的【延伸范围】= 首尾 fg 位置（t1..t2，栅格步进）。
     * 在范围 10% 与 40% 处分别测垂直于主对角线的连续前景游程（笔画宽）：
     * · ✕（等宽笔画，含圆头/衬线变体与圆片衬底内缩形态）：两处游程都 ≈
     *   笔宽 → 比值 ≈ 1.0 ≥ [TAPER_MIN_UNIFORM]；
     * · 四角星（锥形射线）：近角端游程 ≈ 0.2~0.45 × 根部宽 → 比值 < 0.5 拒。
     * 采样避开 t=0.5（中心交叉——垂直扫描线会沿另一笔画延伸把游程撑爆）。
     * 精度：栅格步进取整误差 ±1px，等宽笔画比值≥0.5 有足量余量。
     */
    private fun taperUniform(
        grid: IntArray,
        size: Int,
        isFg: (Int) -> Boolean,
    ): Boolean {
        fun fg(x: Int, y: Int): Boolean = x in 0 until size && y in 0 until size && isFg(grid[y * size + x])
        fun at(t: Int): Boolean = fg(t, t)

        // 延伸范围只在【中间 50%】找：排除边缘照片角（圆片衬底形态下对
        // 衬底色是前景，污染范围首尾——t1 落噪声像素把近端采样点带离笔画）；
        // 对角线双占比门（≥0.58 × 中心 72% 段）已保证笔画必然跨入中段，
        // 收窄搜索区不会丢笔画。采样点相对【找到的】范围取位，不受收窄影响。
        val lo = size / 4
        val hi = size - 1 - size / 4
        var t1 = -1
        var t2 = -1
        for (t in lo..hi) {
            if (at(t)) {
                if (t1 < 0) t1 = t
                t2 = t
            }
        }
        if (t1 < 0 || t2 - t1 < size * 35 / 100) return false // 无笔画/延伸过短
        val extent = t2 - t1
        val nearT = t1 + (extent * 0.10).toInt().coerceAtLeast(1)
        val midT = t1 + (extent * 0.40).toInt().coerceAtLeast(1)
        if (nearT == midT) return true // 栅格太小（12~20px）无法判锥度——放行交给其余闸
        val near = perpendicularRun(grid, size, ::fg, nearT)
        val mid = perpendicularRun(grid, size, ::fg, midT)
        if (near <= 0 || mid <= 0) return false
        return near.toDouble() / mid >= TAPER_MIN_UNIFORM
    }

    /** 主对角线栅格点 (t,t) 处、沿副对角线方向 (±1,∓1) 的连续前景游程。 */
    private fun perpendicularRun(
        grid: IntArray,
        size: Int,
        fg: (Int, Int) -> Boolean,
        t: Int,
    ): Int {
        if (!fg(t, t)) return 0
        val maxOff = (size * 0.2).toInt().coerceAtLeast(2)
        var run = 1
        var off = 1
        while (off <= maxOff && fg(t + off, t - off)) {
            run++
            off++
        }
        off = 1
        while (off <= maxOff && fg(t - off, t + off)) {
            run++
            off++
        }
        return run
    }

    /** 应用标注：nodes 列表 → 带 iconHint 的新列表（无标注节点原样保留）。 */
    fun applyHints(
        nodes: List<NodeInfo>,
        hints: Map<Int, String>,
    ): List<NodeInfo> {
        if (hints.isEmpty()) return nodes
        return nodes.map { n -> hints[n.id]?.let { n.copy(iconHint = it) } ?: n }
    }
}
