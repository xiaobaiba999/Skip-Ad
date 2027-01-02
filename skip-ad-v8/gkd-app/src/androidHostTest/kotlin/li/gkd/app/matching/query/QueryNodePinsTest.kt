package li.gkd.app.matching.query

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertSame
import org.junit.Assert.assertTrue
import org.junit.Test

class QueryNodePinsTest {
    @Test
    fun freshPinsReadNodesAndSkipsExpiryWithinActiveQuery() {
        val pins = QueryNodePins()
        val node = Any()
        assertFalse(pins.contains(node))
        assertNull(pins.fresh(node) { null })
        assertFalse(pins.contains(node))

        pins.enter(null)
        var reads = 0
        assertSame(
            node,
            pins.fresh(node) {
                reads++
                node
            },
        )
        assertEquals(1, reads)
        assertTrue(pins.contains(node))
        // 查询内已固定的节点直接复用，不再走到期判断/回源读取。
        assertSame(node, pins.fresh(node) { error("pinned node must not re-read") })
        assertNull(pins.fresh(null) { null })

        pins.exit()
        assertFalse(pins.contains(node))
        assertNull(pins.fresh(node) { null })
    }

    @Test
    fun nestedQueriesSharePinsUntilOutermostExit() {
        val pins = QueryNodePins()
        val root = Any()
        val child = Any()
        pins.enter(root)
        assertTrue(pins.contains(root))
        pins.enter(null)
        pins.pin(child)
        pins.exit()
        assertTrue(pins.contains(root))
        assertTrue(pins.contains(child))
        pins.exit()
        assertFalse(pins.contains(root))
        assertFalse(pins.contains(child))
    }

    @Test(expected = IllegalStateException::class)
    fun exitWithoutEnterFails() {
        QueryNodePins().exit()
    }
}
