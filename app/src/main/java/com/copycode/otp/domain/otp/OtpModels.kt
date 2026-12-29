package com.copycode.otp.domain.otp

enum class ServiceCategory(val labelFa: String) {
    BANK("بانک و پرداخت"),
    SHOPPING("خرید و خدمات"),
    MESSENGER("پیام‌رسان و شبکه اجتماعی"),
    ACCOUNT("حساب کاربری و امنیت"),
    UNKNOWN("سایر سرویس‌ها")
}

data class ServiceMatch(
    val name: String,
    val category: ServiceCategory,
    val iconKey: String,
    val accentHex: Long
)

data class OtpMatch(
    val code: String,
    val originalCode: String,
    val serviceName: String,
    val category: ServiceCategory,
    val iconKey: String,
    val accentHex: Long,
    val confidence: Int,
    val sender: String,
    val matchedReason: String,
    val timestampMillis: Long = System.currentTimeMillis()
)

sealed class OtpExtractionResult {
    data class Success(val match: OtpMatch) : OtpExtractionResult()
    data class Ignored(val reason: String) : OtpExtractionResult()
    data class NotFound(val reason: String = "کد تایید معتبری در متن یافت نشد.") : OtpExtractionResult()
}

data class NormalizedText(
    val text: String,
    val originalIndexMap: IntArray
) {
    fun originalSlice(rawText: String, normStart: Int, normEndExclusive: Int): String {
        if (normStart >= normEndExclusive || originalIndexMap.isEmpty()) return ""
        val safeStart = normStart.coerceIn(0, originalIndexMap.lastIndex)
        val safeEndIdx = (normEndExclusive - 1).coerceIn(safeStart, originalIndexMap.lastIndex)
        val rawStart = originalIndexMap[safeStart]
        val rawEnd = (originalIndexMap[safeEndIdx] + 1).coerceIn(rawStart, rawText.length)
        return rawText.substring(rawStart, rawEnd)
            .replace(Regex("[\\u200E\\u200F\\u061C\\u202A-\\u202E\\u2066-\\u2069\\u0640]"), "")
            .trim()
    }
}
