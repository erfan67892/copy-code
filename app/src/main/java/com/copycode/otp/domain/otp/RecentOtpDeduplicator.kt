package com.copycode.otp.domain.otp

/**
 * Thread-safe sliding deduplicator keeping up to 10 recent OTP codes
 * inside a 6-second window to suppress duplicate SMS / Notification bursts.
 */
class RecentOtpDeduplicator(
    private val maxEntries: Int = 10,
    private val windowMillis: Long = 6_000L
) {
    private val entries = LinkedHashMap<String, Long>(maxEntries, 0.75f, true)

    @Synchronized
    fun isDuplicate(code: String, nowMillis: Long = System.currentTimeMillis()): Boolean {
        pruneExpired(nowMillis)
        val normalizedKey = code.trim().uppercase()
        val lastSeen = entries[normalizedKey]
        if (lastSeen != null && (nowMillis - lastSeen) <= windowMillis) {
            return true
        }
        entries[normalizedKey] = nowMillis
        while (entries.size > maxEntries) {
            val eldestKey = entries.entries.firstOrNull()?.key ?: break
            entries.remove(eldestKey)
        }
        return false
    }

    @Synchronized
    fun clear() {
        entries.clear()
    }

    private fun pruneExpired(nowMillis: Long) {
        val iterator = entries.entries.iterator()
        while (iterator.hasNext()) {
            val entry = iterator.next()
            if ((nowMillis - entry.value) > windowMillis) {
                iterator.remove()
            }
        }
    }
}
