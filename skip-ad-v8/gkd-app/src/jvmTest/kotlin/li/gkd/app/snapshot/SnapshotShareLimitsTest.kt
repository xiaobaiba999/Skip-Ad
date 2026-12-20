package li.gkd.app.snapshot

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * R5（阶段十八）快照分享体量闸——[SnapshotShareLimits] 纯函数单测。
 *
 * 覆盖：
 * · 正常体量（0 / 1KB / 10MB / 50MB 恰在上限）→ null（放行）；
 * · 超限（50MB+1 / 61MB / 1GB）→ 非 null 拒绝文案（含 MB 整数截断展示与
 *   上限数值，H5 toast 直接展示——E2E 桩层文案与本闸同源对齐）；
 * · MAX_SHARE_BYTES 常量与 50MB 兜底口径一致（防未来手滑改错量纲）。
 */
class SnapshotShareLimitsTest {
    private val mb = 1024L * 1024L

    @Test
    fun normalSizesPass() {
        listOf(0L, 1024L, 10L * mb, SnapshotShareLimits.MAX_SHARE_BYTES).forEach { bytes ->
            assertNull("bytes=$bytes should pass", SnapshotShareLimits.oversizeError(bytes))
        }
    }

    @Test
    fun oversizeIsRejectedWithUserFacingMessage() {
        listOf(SnapshotShareLimits.MAX_SHARE_BYTES + 1, 61L * mb, 1024L * mb).forEach { bytes ->
            val error = SnapshotShareLimits.oversizeError(bytes)
            assertTrue("bytes=$bytes must be rejected", error != null)
            assertTrue(
                "message must carry integer MB (got: $error)",
                error!!.contains("${bytes / mb}MB"),
            )
            assertTrue("message must state the 50MB cap (got: $error)", error.contains("50MB"))
            assertTrue(
                "message must guide re-capture (got: $error)",
                error.contains("重新拍"),
            )
        }
    }

    @Test
    fun constantIsFiftyMegabytes() {
        assertEquals(50L * 1024 * 1024, SnapshotShareLimits.MAX_SHARE_BYTES)
    }
}
