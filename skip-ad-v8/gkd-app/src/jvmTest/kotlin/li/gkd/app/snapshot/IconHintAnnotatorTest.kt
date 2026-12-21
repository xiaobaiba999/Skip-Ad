package li.gkd.app.snapshot

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

/**
 * v2.1.51 快照视觉识别（IconHintAnnotator——智慧树式图标钮识别）单测。
 *
 * 合成灰度平面（程序绘制 X / 圆圈X / 反例图形）直测纯函数算法：
 * · X 形命中：白底黑 X / 深底浅 X / 圆圈包裹 X（抗锯齿边缘容忍度）；
 * · 反例拒识：实心方块 / 空白区域 / 单横线（进度条）/ L 形（边缘装饰）；
 * · 候选筛选闸：有文字节点不进识别（文字规则可达）、超大容器剪除；
 * · 降级安全：plane=null → 空标注（旧行为）。
 */
class IconHintAnnotatorTest {
    /** 合成灰度平面：1280x2720 屏 → plane 640x1360（scale=0.5）。 */
    private fun planeOf(draw: (x: Int, y: Int) -> Int): IconHintAnnotator.LuminancePlane {
        val w = 640
        val h = 1360
        val data = IntArray(w * h)
        for (y in 0 until h) {
            for (x in 0 until w) {
                data[y * w + x] = draw(x, y)
            }
        }
        return IconHintAnnotator.LuminancePlane(data, w, h, 1280)
    }

    /** 在平面坐标画 X 线条（给定中心与半边长、线宽容差、亮度）。 */
    private fun drawX(
        cx: Int,
        cy: Int,
        half: Int,
        lineW: Double,
        dark: Int,
    ): (Int, Int) -> Int = { x, y ->
        val dx = (x - cx).toDouble()
        val dy = (y - cy).toDouble()
        if (kotlin.math.abs(dx) > half || kotlin.math.abs(dy) > half) 255
        else {
            val d1 = kotlin.math.abs(dx - dy) / 1.4142 // 主对角线距离
            val d2 = kotlin.math.abs(dx + dy) / 1.4142 // 副对角线距离
            if (minOf(d1, d2) <= lineW) dark else 255
        }
    }

    /** 实心方块。 */
    private fun drawBlock(
        cx: Int,
        cy: Int,
        half: Int,
        dark: Int,
    ): (Int, Int) -> Int = { x, y ->
        if (kotlin.math.abs(x - cx) <= half && kotlin.math.abs(y - cy) <= half) dark else 255
    }

    private fun node(
        id: Int,
        l: Int,
        t: Int,
        r: Int,
        b: Int,
        text: String? = null,
        desc: String? = null,
        clickable: Boolean = true,
        children: Int = 0,
    ): li.gkd.app.model.NodeInfo =
        li.gkd.app.model.NodeInfo(
            id = id,
            pid = 0,
            idQf = false,
            textQf = false,
            attr =
                li.gkd.app.model.AttrInfo(
                    id = null,
                    vid = null,
                    name = "android.widget.ImageView",
                    text = text,
                    desc = desc,
                    clickable = clickable,
                    focusable = false,
                    checkable = false,
                    checked = null,
                    editable = false,
                    longClickable = false,
                    visibleToUser = true,
                    left = l,
                    top = t,
                    right = r,
                    bottom = b,
                    width = r - l,
                    height = b - t,
                    childCount = children,
                    index = 0,
                    depth = 0,
                ),
        )

    @Test
    fun `close glyph on light background is recognized`() {
        // 白底黑 X：节点屏幕坐标 (1000,400)-(1100,500) → plane (500,200)-(550,250)
        val plane = planeOf(drawX(cx = 525, cy = 225, half = 22, lineW = 2.6, dark = 40))
        assertTrue(
            IconHintAnnotator.isCloseGlyph(plane, 1000, 400, 1100, 500),
            "白底黑 X（标准关闭钮形态）应识别为 close",
        )
    }

    @Test
    fun `close glyph on dark background with light stroke is recognized`() {
        // 深底浅 X（深色主题广告页）：255-40=215 对比度足够
        val plane = planeOf(drawX(cx = 525, cy = 225, half = 22, lineW = 3.0, dark = 200))
        // 背景暗（40），X 亮（200）
        val inverted = planeOf { x, y ->
            val f = drawX(cx = 525, cy = 225, half = 22, lineW = 3.0, dark = 200)(x, y)
            if (f == 255) 40 else f
        }
        assertTrue(
            IconHintAnnotator.isCloseGlyph(inverted, 1000, 400, 1100, 500),
            "深底浅 X 应识别为 close",
        )
    }

    @Test
    fun `solid block is rejected`() {
        // 实心方块（图片缩略/色块）：对角线占比高但中心前景过满 → 拒
        val plane = planeOf(drawBlock(cx = 525, cy = 225, half = 22, dark = 40))
        assertFalse(
            IconHintAnnotator.isCloseGlyph(plane, 1000, 400, 1100, 500),
            "实心方块不是 X 形",
        )
    }

    @Test
    fun `blank area is rejected`() {
        val plane = planeOf { _, _ -> 255 }
        assertFalse(
            IconHintAnnotator.isCloseGlyph(plane, 1000, 400, 1100, 500),
            "空白区域无图形应拒",
        )
    }

    @Test
    fun `horizontal bar is rejected`() {
        // 单横线（分隔线/进度条）：副对角线占比低 → 拒
        val plane =
            planeOf { x, y ->
                if (x in 503..547 && kotlin.math.abs(y - 225) <= 3) 40 else 255
            }
        assertFalse(
            IconHintAnnotator.isCloseGlyph(plane, 1000, 400, 1100, 500),
            "横线不是 X 形",
        )
    }

    @Test
    fun `annotate marks only three-less small leaves`() {
        // 同屏：识别 X 节点 + 有文字节点（不进识别）+ 容器节点（形态闸拒）
        val plane = planeOf(drawX(cx = 525, cy = 225, half = 22, lineW = 2.6, dark = 40))
        val nodes =
            listOf(
                node(1, 1000, 400, 1100, 500), // ✕ 钮
                node(2, 100, 400, 300, 460, text = "跳过"), // 文字钮——不该进识别
                node(3, 0, 0, 1280, 2400, children = 8), // 大容器——不该进识别
                node(4, 600, 700, 700, 800), // 无图形区域——进识别但不命中
            )
        val hints = IconHintAnnotator.annotate(nodes, plane)
        assertEquals(mapOf(1 to IconHintAnnotator.HINT_CLOSE), hints, "只有 ✕ 钮被标注")
        val applied = IconHintAnnotator.applyHints(nodes, hints)
        assertEquals(IconHintAnnotator.HINT_CLOSE, applied[0].iconHint)
        assertEquals(null, applied[1].iconHint)
        assertEquals(null, applied[2].iconHint)
        assertEquals(null, applied[3].iconHint)
    }

    @Test
    fun `null plane degrades to no hints`() {
        val nodes = listOf(node(1, 1000, 400, 1100, 500))
        assertTrue(IconHintAnnotator.annotate(nodes, null).isEmpty(), "截图缺失=降级空标注")
    }

    @Test
    fun `crop top offset shifts recognition region`() {
        // 节点屏幕 y 减 topOffset 后映射 plane：offset 正确时命中、错位时落空
        val plane = planeOf(drawX(cx = 525, cy = 225, half = 22, lineW = 2.6, dark = 40))
        val nodes = listOf(node(1, 1000, 400, 1100, 500))
        // X 画在 plane (500..550, 200..250) = 屏幕 y 400..500 减 offset 200 → 200..300？
        // 直接构造：节点 top=800（屏幕），offset=400 → 有效 y=400..500 与 X 区域重合
        val nodes2 = listOf(node(1, 1000, 800, 1100, 900))
        val hints = IconHintAnnotator.annotate(nodes2, plane, topOffset = 400)
        assertEquals(mapOf(1 to IconHintAnnotator.HINT_CLOSE), hints, "topOffset 修正后应命中")
        // 错位（不传 offset）则 X 不在区域 → 不命中
        assertTrue(IconHintAnnotator.annotate(nodes2, plane).isEmpty(), "未修正 offset 时不应命中别处图形")
    }

    // ══ v2.1.52 圆片衬底二段识别 + 锥度闸 ══

    /** 四角星形贴纸（射线沿两对角线、根部宽 [rootW]、线性锥形收窄）。 */
    private fun drawStar(
        cx: Int,
        cy: Int,
        half: Double,
        rootW: Double,
        dark: Int,
    ): (Int, Int) -> Int = { x, y ->
        val dx = (x - cx).toDouble()
        val dy = (y - cy).toDouble()
        // 沿主对角线方向的轴向距离 dm / 副对角线方向 da；垂距 pm / pa
        val dm = (dx + dy) / 1.4142
        val da = (dx - dy) / 1.4142
        val pm = kotlin.math.abs(dx - dy) / 1.4142
        val pa = kotlin.math.abs(dx + dy) / 1.4142
        val onMain = kotlin.math.abs(dm) <= half && pm <= rootW * (1 - kotlin.math.abs(dm) / half) / 2
        val onAnti = kotlin.math.abs(da) <= half && pa <= rootW * (1 - kotlin.math.abs(da) / half) / 2
        if (onMain || onAnti) dark else 255
    }

    @Test
    fun `disc mounted close glyph on noisy photo background is recognized`() {
        // 醒图类互动广告实锤形态：圆片衬底（白圆）+ 灰 ✕，衬底外围是照片
        // 噪声（环带中值背景被拉偏 → 一段必拒；二段主色衬底应命中）。
        val xFn = drawX(cx = 525, cy = 225, half = 17, lineW = 2.6, dark = 40)
        val plane = planeOf { x, y ->
            val inDisc = kotlin.math.hypot((x - 525).toDouble(), (y - 225).toDouble()) <= 23.0
            when {
                !inDisc -> 80 + ((x * 13 + y * 7) % 60) // 照片噪声 80~140
                xFn(x, y) == 40 -> 40 // ✕ 笔画
                else -> 235 // 圆片衬底
            }
        }
        assertTrue(
            IconHintAnnotator.isCloseGlyph(plane, 1000, 400, 1100, 500),
            "圆片衬底 ✕（照片噪声环绕）应经二段主色背景识别为 close",
        )
    }

    @Test
    fun `four pointed star sticker is rejected by taper gate`() {
        // 醒图广告装饰星实锤形态：四角星射线双对角线浓 + 中心占比与 ✕ 同
        // 区间（占比类指标无法区分）——锥度闸（笔画等宽 vs 射线锥形）拒。
        val plane = planeOf(drawStar(cx = 525, cy = 225, half = 22.0, rootW = 16.0, dark = 40))
        assertFalse(
            IconHintAnnotator.isCloseGlyph(plane, 1000, 400, 1100, 500),
            "四角星贴纸不得被误标为关闭钮（误标 = 用户一键建错规则点到广告）",
        )
    }

    @Test
    fun `bold close glyph keeps recognized after taper gate`() {
        // 粗体 ✕（笔画宽 ≈ 16% 尺寸，游戏/电商广告常见粗关）不被锥度闸误杀
        val plane = planeOf(drawX(cx = 525, cy = 225, half = 22, lineW = 4.2, dark = 40))
        assertTrue(
            IconHintAnnotator.isCloseGlyph(plane, 1000, 400, 1100, 500),
            "粗体 ✕（等宽笔画）应保持识别——锥度闸只拒锥形射线",
        )
    }
}
