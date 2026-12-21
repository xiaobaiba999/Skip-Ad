package li.gkd.app.model

import kotlinx.serialization.Serializable

@Serializable
data class NodeInfo(
    val id: Int,
    val pid: Int,
    val idQf: Boolean?,
    val textQf: Boolean?,
    val attr: AttrInfo,
    /**
     * v2.1.51 快照视觉识别标注（IconHintAnnotator——智慧树式图标钮识别）：
     * "close" = 截图区域几何识别为关闭 ✕（无障碍树三无节点：无 text/desc/vid
     * 的自绘图标钮）。默认 null = 未识别/旧快照（序列化向后兼容——旧 JSON
     * 反序列化时缺失字段回落默认值）。快照页候选清单/点选链/节点树全链展示。
     */
    val iconHint: String? = null,
)
