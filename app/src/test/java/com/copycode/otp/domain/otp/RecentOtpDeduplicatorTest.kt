package com.copycode.otp.domain.otp

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class RecentOtpDeduplicatorTest {

    @Test
    fun suppressesDuplicateAcrossStaticDynamicAndObserverWithinWindow() {
        val dedup = RecentOtpDeduplicator(maxEntries = 10, windowMillis = 6_000L)
        assertFalse("First arrival from static SMS receiver should pass", dedup.isDuplicate("352622", 1_000L))
        assertTrue("Second arrival from dynamic receiver should be suppressed", dedup.isDuplicate("352622", 1_200L))
        assertTrue("Third arrival from ContentObserver should be suppressed", dedup.isDuplicate("352622", 2_500L))
        assertFalse("Same code after 6s window should pass again", dedup.isDuplicate("352622", 7_500L))
    }

    @Test
    fun tracksUpToTenDistinctCodesSimultaneously() {
        val dedup = RecentOtpDeduplicator(maxEntries = 10, windowMillis = 6_000L)
        for (i in 1..10) {
            assertFalse(dedup.isDuplicate(String.format("%06d", 100000 + i), 1_000L))
        }
        assertTrue(dedup.isDuplicate("100001", 2_000L))
        assertTrue(dedup.isDuplicate("100010", 2_000L))
        // 11th distinct code evicts oldest
        assertFalse(dedup.isDuplicate("100011", 2_000L))
    }
}
