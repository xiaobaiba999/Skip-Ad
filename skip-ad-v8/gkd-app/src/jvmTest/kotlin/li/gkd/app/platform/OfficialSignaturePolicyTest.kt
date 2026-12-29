package li.gkd.app.platform

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class OfficialSignaturePolicyTest {
    private val official = OfficialSignaturePolicy.OFFICIAL_CERT_SHA256
    private val attacker = "1111111111111111111111111111111111111111111111111111111111111111"

    @Test
    fun officialConstantMatchesReleaseBaseline() {
        assertEquals(
            "05ada6e3f7a4fc6bf77449611c24f51e1ef4caa0a91a5cdd02c4d877738e6f79",
            official,
        )
        assertEquals(64, official.length)
    }

    @Test
    fun releaseOfficialCurrentPasses() {
        assertTrue(OfficialSignaturePolicy.isTrustedSigner(false, setOf(official), emptySet()))
    }

    @Test
    fun releaseLineageHistoryContainingOfficialPasses() {
        // v3.1 分级签名轮换后历史含官方证书：同样放行
        assertTrue(OfficialSignaturePolicy.isTrustedSigner(false, setOf(attacker), setOf(official, attacker)))
    }

    @Test
    fun releaseResignedRepackFails() {
        assertFalse(OfficialSignaturePolicy.isTrustedSigner(false, setOf(attacker), emptySet()))
        assertFalse(OfficialSignaturePolicy.isTrustedSigner(false, setOf(attacker), setOf(attacker)))
    }

    @Test
    fun releaseEmptyCertsFails() {
        assertFalse(OfficialSignaturePolicy.isTrustedSigner(false, emptySet(), emptySet()))
    }

    @Test
    fun debuggableBuildBypassesForLocalDevelopment() {
        assertTrue(OfficialSignaturePolicy.isTrustedSigner(true, setOf(attacker), emptySet()))
        assertTrue(OfficialSignaturePolicy.isTrustedSigner(true, emptySet(), emptySet()))
    }
}
