package li.gkd.app.util

import kotlin.coroutines.EmptyCoroutineContext
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.withContext
import kotlinx.coroutines.yield
import li.gkd.app.model.ScreenSize
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertSame
import org.junit.Assert.assertTrue
import org.junit.Test

class ScreenGeometryTest {
    @Test
    fun modernApisUseWindowMetricsWithoutReadingLegacyOrResources() {
        for (api in 30..37) {
            val selection =
                ScreenUtils.selectSize(
                    api,
                    ScreenSize(1272, 2800),
                    { error("modern selection must not read legacy dimensions") },
                    { error("modern selection must not read resources") },
                )
            assertEquals(ScreenSize(1272, 2800), selection.size)
            assertEquals("window_metrics", selection.source)
        }
        assertEquals(
            ScreenSize(720, 1280),
            ScreenUtils.selectSize(
                    37,
                    ScreenSize(720, 1280),
                    { ScreenSize(1440, 3200) },
                    { ScreenSize(1080, 2400) },
                )
                .size,
        )
    }

    @Test
    fun oldApisIgnoreModernDimensionsAndKeepLegacySource() {
        for (api in 24..29) {
            var reads = 0
            val selection =
                ScreenUtils.selectSize(
                    api,
                    ScreenSize(1272, 2800),
                    {
                        reads++
                        ScreenSize(1080, 2378)
                    },
                    { error("valid legacy dimensions need no resources fallback") },
                )
            assertEquals(ScreenSize(1080, 2378), selection.size)
            assertEquals("legacy_display", selection.source)
            assertEquals(1, reads)
        }
    }

    @Test
    fun unavailableOrInvalidModernMetricsFallBackWithoutInventingDimensions() {
        for (current in listOf(null, ScreenSize(0, 2800), ScreenSize(1272, -1))) {
            val selection =
                ScreenUtils.selectSize(
                    37,
                    current,
                    { ScreenSize(1080, 2378) },
                    { error("valid legacy dimensions need no resources fallback") },
                )
            assertEquals(ScreenSize(1080, 2378), selection.size)
            assertEquals("legacy_fallback", selection.source)
        }
        for (api in listOf(24, 30, 37)) {
            val selection = ScreenUtils.selectSize(api, null, { null }, { ScreenSize(720, 1600) })
            assertEquals(ScreenSize(720, 1600), selection.size)
            assertEquals("resources_fallback", selection.source)
        }
        assertEquals(
            "resources_fallback",
            ScreenUtils.selectSize(37, null, { ScreenSize(0, 0) }, { ScreenSize(0, 0) }).source,
        )
        assertFalse(ScreenUtils.contains(0f, 0f, ScreenSize(0, 0)))
    }

    @Test
    fun separateActionsRefreshDimensionsButEachSnapshotIsStable() {
        var current = ScreenSize(1080, 2378)
        fun capture() = ScreenUtils.selectSize(37, current, { null }, { error("not needed") })
        val first = capture()
        current = ScreenSize(1272, 2800)
        val second = capture()
        assertEquals(ScreenSize(1080, 2378), first.size)
        assertEquals(ScreenSize(1272, 2800), second.size)
        assertFalse(ScreenUtils.contains(1159.5f, 958.5f, first.size))
        assertTrue(ScreenUtils.contains(1159.5f, 958.5f, second.size))
    }

    @Test
    fun boundariesRemainStrictForEdgesNegativeAndNonFiniteCoordinates() {
        val size = ScreenSize(1272, 2800)
        assertTrue(ScreenUtils.contains(0f, 0f, size))
        assertTrue(ScreenUtils.contains(1271.5f, 2799.5f, size))
        for (point in
            listOf(
                -1f to 1f,
                1f to -1f,
                1272f to 1f,
                1f to 2800f,
                Float.NaN to 1f,
                1f to Float.NaN,
                Float.POSITIVE_INFINITY to 1f,
                1f to Float.NEGATIVE_INFINITY,
            )) {
            assertFalse(point.toString(), ScreenUtils.contains(point.first, point.second, size))
        }
    }

    @Test
    fun actionSnapshotsAreCoroutineLocalAcrossSuspensionAndNestedFallback() = runBlocking {
        val snapshots =
            listOf(
                ScreenUtils.Snapshot(ScreenSize(1080, 2378), "legacy_display"),
                ScreenUtils.Snapshot(ScreenSize(1272, 2800), "window_metrics"),
            )
        snapshots
            .map { snapshot ->
                async {
                    withContext(snapshot) {
                        yield()
                        assertSame(snapshot, currentCoroutineContext()[ScreenUtils.Snapshot])
                        withContext(EmptyCoroutineContext) {
                            assertSame(snapshot, currentCoroutineContext()[ScreenUtils.Snapshot])
                        }
                    }
                    assertNull(currentCoroutineContext()[ScreenUtils.Snapshot])
                }
            }
            .awaitAll()
        assertNull(currentCoroutineContext()[ScreenUtils.Snapshot])
    }
}
