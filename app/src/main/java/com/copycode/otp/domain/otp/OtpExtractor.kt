package com.copycode.otp.domain.otp

import kotlin.math.abs
import kotlin.math.max
import kotlin.math.min

/**
 * Pure-Kotlin OTP extraction engine with zero Android dependencies.
 * Designed for Persian/Iranian banking SMS, English 2FA messages, and noisy financial alerts.
 */
object OtpExtractor {

    private val bidiAndTatweel = setOf(
        '\u200E', '\u200F', '\u061C',
        '\u202A', '\u202B', '\u202C', '\u202D', '\u202E',
        '\u2066', '\u2067', '\u2068', '\u2069',
        '\u0640'
    )

    private val strongOtpKeywords = listOf(
        "رمز پویا",
        "رمز دوم پویا",
        "رمز دوم",
        "رمز یکبارمصرف",
        "رمز یکبار مصرف",
        "رمز یک بار مصرف",
        "کد یکبارمصرف",
        "کد یکبار مصرف",
        "کد یک بار مصرف",
        "کد تایید",
        "کد تأیید",
        "کد ورود",
        "کد فعالسازی",
        "کد فعال سازی",
        "کد احراز هویت",
        "کد امنیتی",
        "کد ثبت نام",
        "کد بازیابی",
        "کد دو عاملی",
        "کد دومرحله ای",
        "کد دو مرحله ای",
        "verification code",
        "security code",
        "login code",
        "one-time password",
        "one time password",
        "otp",
        "2fa",
        "two-factor",
        "two factor",
        "passcode"
    )

    private val mediumOtpKeywords = listOf(
        "رمز:",
        "رمز :",
        "کد:",
        "کد :",
        "رمز ورود",
        "رمز موقت",
        "کد موقت",
        "کد تاییدیه",
        "کد شناسایی",
        "code:",
        "code :",
        "code is",
        "your code",
        "auth code",
        "verify",
        "pin"
    )

    private val nonOtpPenaltyKeywords = listOf(
        "مبلغ",
        "برداشت",
        "واریز",
        "مانده",
        "موجودی",
        "کد پیگیری",
        "پیگیری",
        "شماره پیگیری",
        "رهگیری",
        "ارجاع",
        "شماره کارت",
        "کارت",
        "شبا",
        "شماره حساب",
        "برداشت از حساب",
        "واریز به حساب",
        "فاکتور",
        "سفارش",
        "تاریخ",
        "ساعت",
        "ریال",
        "تومان",
        "amount",
        "balance",
        "tracking",
        "ref",
        "order",
        "card",
        "account"
    )

    private val shortBoundaryKeywords = setOf(
        "ref", "auth", "pin", "order", "card", "otp", "2fa", "بلو", "بله", "اپ"
    )

    // Excluded span regexes evaluated on normalized lowercase text
    private val dateRegex = Regex(
        """(?<!\d)(?:1[34]\d{2}|20\d{2})[/\-.](?:0?[1-9]|1[0-2])[/\-.](?:0?[1-9]|[12]\d|3[01])(?!\d)"""
    )
    private val shortDateRegex = Regex(
        """(?<!\d)(?:0?[1-9]|[12]\d|3[01])[/\-](?:0?[1-9]|1[0-2])[/\-](?:1[34]\d{2}|20\d{2}|\d{2})(?!\d)"""
    )
    private val timeRegex = Regex(
        """(?<!\d)(?:[01]?\d|2[0-3]):[0-5]\d(?::[0-5]\d)?(?!\d)"""
    )
    private val maskedCardRegex = Regex(
        """(?<!\d)\d{4,6}[*\-•xX \t]{0,4}[*•xX][*\-•xX \t]{1,13}\d{2,4}(?!\d)"""
    )
    private val fullCardRegex = Regex(
        """(?<!\d)(?:\d{4}[\s\-]){3}\d{4}(?!\d)|(?<!\d)\d{16}(?!\d)"""
    )
    private val phoneRegex = Regex(
        """(?<!\d)(?:\+98|0098|0)?9\d{9}(?!\d)|(?<!\d)0[1-8]\d{9}(?!\d)"""
    )
    // Amounts with English comma, Arabic comma (،), dot (.), or Persian thousands separator (٬ \u066C)
    private val amountWithSeparatorRegex = Regex(
        """(?<!\d)\d{1,3}(?:[,،.\u066C]\d{3})+(?!\d)"""
    )
    private val amountWithCurrencyRegex = Regex(
        """(?<!\d)\d{4,12}\s*(?:ریال|تومان|rial|irr|toman)(?!\p{L})"""
    )

    // Candidate OTP patterns
    private val prefixedOtpRegex = Regex(
        """(?<![\p{L}\d])(?:g|fb|otp|کد)-(\d{4,8})(?![\p{L}\d])"""
    )
    private val hyphenatedOtpRegex = Regex(
        """(?<!\d)(\d{3})-(\d{3})(?!\d)"""
    )
    private val plainOtpRegex = Regex(
        """(?<![\p{L}\d])(\d{4,8})(?![\p{L}\d])"""
    )

    private data class ServiceRule(
        val match: ServiceMatch,
        val keywords: List<String>
    )

    private val serviceRules = listOf(
        ServiceRule(
            ServiceMatch("بلوبانک", ServiceCategory.BANK, "bank_blu", 0xFF2563EB),
            listOf("بلوبانک", "بلو بانک", "blubank", "blu bank", "بلو")
        ),
        ServiceRule(
            ServiceMatch("بانک سامان", ServiceCategory.BANK, "bank_saman", 0xFF0EA5E9),
            listOf("بانک سامان", "سامان", "saman", "sep.ir")
        ),
        ServiceRule(
            ServiceMatch("بانک ملت", ServiceCategory.BANK, "bank_mellat", 0xFFEF4444),
            listOf("بانک ملت", "ملت", "mellat", "behpardakht", "به پرداخت")
        ),
        ServiceRule(
            ServiceMatch("بانک ملی", ServiceCategory.BANK, "bank_melli", 0xFF1E40AF),
            listOf("بانک ملی", "ملی ایران", "melli", "sadad", "سداد")
        ),
        ServiceRule(
            ServiceMatch("بانک پاسارگاد", ServiceCategory.BANK, "bank_pasargad", 0xFFF59E0B),
            listOf("بانک پاسارگاد", "پاسارگاد", "pasargad", "bpi", "ویپاد", "wepod")
        ),
        ServiceRule(
            ServiceMatch("بانک تجارت", ServiceCategory.BANK, "bank_tejarat", 0xFF0284C7),
            listOf("بانک تجارت", "تجارت", "tejarat")
        ),
        ServiceRule(
            ServiceMatch("بانک رفاه", ServiceCategory.BANK, "bank_refah", 0xFF2563EB),
            listOf("بانک رفاه", "رفاه کارگران", "رفاه", "refah")
        ),
        ServiceRule(
            ServiceMatch("بانک سپه", ServiceCategory.BANK, "bank_sepah", 0xFFF97316),
            listOf("بانک سپه", "سپه", "sepah")
        ),
        ServiceRule(
            ServiceMatch("بانک رسالت", ServiceCategory.BANK, "bank_resalat", 0xFF10B981),
            listOf("بانک رسالت", "رسالت", "resalat")
        ),
        ServiceRule(
            ServiceMatch("بانک شهر", ServiceCategory.BANK, "bank_shahr", 0xFFDC2626),
            listOf("بانک شهر", "shahr")
        ),
        ServiceRule(
            ServiceMatch("بانک آینده", ServiceCategory.BANK, "bank_ayandeh", 0xFF92400E),
            listOf("بانک آینده", "اینده", "ayandeh")
        ),
        ServiceRule(
            ServiceMatch("بانک کشاورزی", ServiceCategory.BANK, "bank_keshavarzi", 0xFF15803D),
            listOf("بانک کشاورزی", "کشاورزی", "keshavarzi")
        ),
        ServiceRule(
            ServiceMatch("شاپرک", ServiceCategory.BANK, "bank_shaparak", 0xFF1D4ED8),
            listOf("شاپرک", "shaparak")
        ),
        ServiceRule(
            ServiceMatch("آپ", ServiceCategory.BANK, "bank_ap", 0xFFEF4444),
            listOf("اسان پرداخت", "آپ", "اپ", "asanpardakht")
        ),
        ServiceRule(
            ServiceMatch("اسنپ‌فود", ServiceCategory.SHOPPING, "shop_snappfood", 0xFFEC4899),
            listOf("اسنپ فود", "snappfood", "snapp food")
        ),
        ServiceRule(
            ServiceMatch("اسنپ", ServiceCategory.SHOPPING, "shop_snapp", 0xFF10B981),
            listOf("اسنپ", "snapp")
        ),
        ServiceRule(
            ServiceMatch("تپسی", ServiceCategory.SHOPPING, "shop_tapsi", 0xFFF97316),
            listOf("تپسی", "tapsi")
        ),
        ServiceRule(
            ServiceMatch("دیجی‌کالا", ServiceCategory.SHOPPING, "shop_digikala", 0xFFEF4444),
            listOf("دیجی کالا", "دیجیکالا", "digikala")
        ),
        ServiceRule(
            ServiceMatch("دیوار", ServiceCategory.SHOPPING, "shop_divar", 0xFFB91C1C),
            listOf("دیوار", "divar")
        ),
        ServiceRule(
            ServiceMatch("روبیکا", ServiceCategory.MESSENGER, "msg_rubika", 0xFF8B5CF6),
            listOf("روبیکا", "rubika")
        ),
        ServiceRule(
            ServiceMatch("بله", ServiceCategory.MESSENGER, "msg_bale", 0xFF10B981),
            listOf("پیام رسان بله", "بله", "bale")
        ),
        ServiceRule(
            ServiceMatch("ایتا", ServiceCategory.MESSENGER, "msg_eitaa", 0xFFF59E0B),
            listOf("ایتا", "eitaa")
        ),
        ServiceRule(
            ServiceMatch("تلگرام", ServiceCategory.MESSENGER, "msg_telegram", 0xFF0EA5E9),
            listOf("تلگرام", "telegram")
        ),
        ServiceRule(
            ServiceMatch("گوگل", ServiceCategory.ACCOUNT, "acc_google", 0xFF3B82F6),
            listOf("گوگل", "google", "g-")
        )
    )

    private val defaultService = ServiceMatch(
        name = "سرویس نامشخص",
        category = ServiceCategory.UNKNOWN,
        iconKey = "default",
        accentHex = 0xFF3B82F6
    )

    fun normalizePersianText(raw: String): NormalizedText {
        val sb = StringBuilder(raw.length)
        val indexMap = ArrayList<Int>(raw.length)
        var i = 0
        while (i < raw.length) {
            val ch = raw[i]
            if (ch == '\r') {
                sb.append('\n')
                indexMap.add(i)
                if (i + 1 < raw.length && raw[i + 1] == '\n') {
                    i += 2
                } else {
                    i += 1
                }
                continue
            }
            if (ch in bidiAndTatweel) {
                i += 1
                continue
            }
            val mapped = when (ch) {
                in '۰'..'۹' -> ('0' + (ch - '۰'))
                in '٠'..'٩' -> ('0' + (ch - '٠'))
                'ي', 'ى' -> 'ی'
                'ك' -> 'ک'
                'أ', 'إ', 'آ' -> 'ا'
                'ؤ' -> 'و'
                'ة', 'ۀ' -> 'ه'
                '\u200C' -> ' '
                else -> ch.lowercaseChar()
            }
            sb.append(mapped)
            indexMap.add(i)
            i += 1
        }
        return NormalizedText(sb.toString(), indexMap.toIntArray())
    }

    fun extract(
        rawMessage: String,
        sender: String = "",
        ignoredSenders: Set<String> = emptySet(),
        ignoredKeywords: Set<String> = emptySet()
    ): OtpExtractionResult {
        if (rawMessage.isBlank()) {
            return OtpExtractionResult.NotFound("متن پیام خالی است.")
        }

        val normalizedSender = normalizePersianText(sender).text.trim()
        val normalizedBody = normalizePersianText(rawMessage)
        val text = normalizedBody.text

        // 1. Check user-defined ignore lists
        for (rule in ignoredSenders) {
            val cleanRule = normalizePersianText(rule).text.trim()
            if (cleanRule.isNotEmpty() && normalizedSender.contains(cleanRule)) {
                return OtpExtractionResult.Ignored("فرستنده در لیست نادیده‌گرفتن قرار دارد: $rule")
            }
        }
        for (rule in ignoredKeywords) {
            val cleanRule = normalizePersianText(rule).text.trim()
            if (cleanRule.isNotEmpty() && text.contains(cleanRule)) {
                return OtpExtractionResult.Ignored("کلمه مسدودشده در پیام یافت شد: $rule")
            }
        }

        // 2. Collect excluded spans
        val excludedSpans = ArrayList<IntRange>()
        fun addSpans(regex: Regex) {
            regex.findAll(text).forEach { excludedSpans.add(it.range) }
        }
        addSpans(dateRegex)
        addSpans(shortDateRegex)
        addSpans(timeRegex)
        addSpans(maskedCardRegex)
        addSpans(fullCardRegex)
        addSpans(phoneRegex)
        addSpans(amountWithSeparatorRegex)
        addSpans(amountWithCurrencyRegex)

        fun isExcluded(range: IntRange): Boolean {
            return excludedSpans.any { ex ->
                range.first <= ex.last && range.last >= ex.first
            }
        }

        // 3. Gather candidate numbers
        data class Candidate(
            val codeDigits: String,
            val fullNormStart: Int,
            val fullNormEnd: Int,
            val digitStart: Int,
            val digitEnd: Int,
            val baseBonus: Int,
            val patternName: String
        )

        val candidates = ArrayList<Candidate>()
        val usedRanges = ArrayList<IntRange>()

        // Prefixed codes (e.g., G-648291, FB-123456, OTP-123456, کد-482915)
        prefixedOtpRegex.findAll(text).forEach { m ->
            val digits = m.groupValues[1]
            val fullRange = m.range
            if (!isExcluded(fullRange)) {
                val matchedLower = m.value.lowercase()
                val keepPrefix = matchedLower.startsWith("g-") || matchedLower.startsWith("fb-")
                val codeValue = if (keepPrefix) {
                    val origPrefix = normalizedBody.originalSlice(rawMessage, fullRange.first, fullRange.last + 1)
                    normalizeDigitsOnly(origPrefix)
                } else {
                    // For "کد-" and "OTP-" prefixes, return only the numeric portion
                    digits
                }
                val bonus = if (m.value.startsWith("g-")) 85 else 75
                candidates.add(
                    Candidate(
                        codeDigits = codeValue,
                        fullNormStart = fullRange.first,
                        fullNormEnd = fullRange.last + 1,
                        digitStart = fullRange.first,
                        digitEnd = fullRange.last + 1,
                        baseBonus = bonus,
                        patternName = "الگوی پیشونددار"
                    )
                )
                usedRanges.add(fullRange)
            }
        }

        // Hyphenated 3-3 codes (e.g., 123-456)
        hyphenatedOtpRegex.findAll(text).forEach { m ->
            val fullRange = m.range
            if (!isExcluded(fullRange) && usedRanges.none { fullRange.first <= it.last && fullRange.last >= it.first }) {
                candidates.add(
                    Candidate(
                        codeDigits = m.groupValues[1] + m.groupValues[2],
                        fullNormStart = fullRange.first,
                        fullNormEnd = fullRange.last + 1,
                        digitStart = fullRange.first,
                        digitEnd = fullRange.last + 1,
                        baseBonus = 50,
                        patternName = "کد خط‌تیره‌دار"
                    )
                )
                usedRanges.add(fullRange)
            }
        }

        // Plain 4-8 digit codes
        plainOtpRegex.findAll(text).forEach { m ->
            val fullRange = m.range
            val digits = m.groupValues[1]
            if (!isExcluded(fullRange) && usedRanges.none { fullRange.first <= it.last && fullRange.last >= it.first }) {
                val lengthBonus = when (digits.length) {
                    6 -> 12
                    5 -> 10
                    4 -> 6
                    7, 8 -> 4
                    else -> 0
                }
                candidates.add(
                    Candidate(
                        codeDigits = digits,
                        fullNormStart = fullRange.first,
                        fullNormEnd = fullRange.last + 1,
                        digitStart = fullRange.first,
                        digitEnd = fullRange.last + 1,
                        baseBonus = lengthBonus,
                        patternName = "کد عددی ${digits.length} رقمی"
                    )
                )
            }
        }

        if (candidates.isEmpty()) {
            return OtpExtractionResult.NotFound(
                "کد تایید معتبری یافت نشد (مبالغ، شماره کارت‌ها، تاریخ، ساعت و کدهای پیگیری نادیده گرفته شدند)."
            )
        }

        // 4. Score candidates using proximity window (pre-number lookback >= 100 chars)
        val hasAnyStrongOtpKeyword = strongOtpKeywords.any { containsKeyword(text, it) }
        val hasAnyMediumOtpKeyword = mediumOtpKeywords.any { containsKeyword(text, it) }

        var bestCandidate: Candidate? = null
        var bestScore = Int.MIN_VALUE
        var bestReason = ""

        for (candidate in candidates) {
            val preWindowStart = max(0, candidate.fullNormStart - 105)
            val postWindowEnd = min(text.length, candidate.fullNormEnd + 55)

            val nearestStrongDist = nearestKeywordDistance(
                text, candidate.fullNormStart, candidate.fullNormEnd, preWindowStart, postWindowEnd, strongOtpKeywords
            )
            val nearestMediumDist = nearestKeywordDistance(
                text, candidate.fullNormStart, candidate.fullNormEnd, preWindowStart, postWindowEnd, mediumOtpKeywords
            )
            val nearestPenaltyDist = nearestKeywordDistance(
                text, candidate.fullNormStart, candidate.fullNormEnd,
                max(0, candidate.fullNormStart - 35),
                min(text.length, candidate.fullNormEnd + 18),
                nonOtpPenaltyKeywords
            )

            var score = candidate.baseBonus
            val reasons = mutableListOf<String>()

            val strongScore = nearestStrongDist?.let { (90 - min(it, 80)).coerceAtLeast(30) } ?: 0
            val mediumScore = nearestMediumDist?.let { (65 - min(it, 55)).coerceAtLeast(20) } ?: 0
            val keywordScore = max(strongScore, mediumScore)
            if (keywordScore > 0) {
                score += keywordScore
                if (strongScore >= mediumScore && strongScore > 0) {
                    reasons.add("همراه با کلیدواژه قوی OTP")
                } else {
                    reasons.add("نزدیک کلیدواژه رمز/کد")
                }
            }

            // Proximity-based penalty (NO false -100 hard-reject when an OTP keyword is closer!)
            if (nearestPenaltyDist != null) {
                val bestOtpDist = min(
                    nearestStrongDist ?: Int.MAX_VALUE,
                    nearestMediumDist ?: Int.MAX_VALUE
                )
                if (bestOtpDist <= nearestPenaltyDist) {
                    // OTP keyword is closer than amount/card/tracking keyword -> tiny or zero penalty
                    score -= 5
                } else {
                    // Penalty keyword is closer -> strong soft penalty
                    score -= 75
                    reasons.add("نزدیک مبلغ/کارت/پیگیری")
                }
            }

            // Slightly penalize plain 4-digit year-like numbers when no OTP keyword exists
            if (candidate.codeDigits.length == 4 && candidate.codeDigits.startsWith("140") && !hasAnyStrongOtpKeyword) {
                score -= 30
            }

            // Guard against pure debit/info SMS with no OTP context at all
            if (candidate.baseBonus < 50 && !hasAnyStrongOtpKeyword && !hasAnyMediumOtpKeyword && nearestPenaltyDist != null) {
                score -= 40
            }

            if (score > bestScore) {
                bestScore = score
                bestCandidate = candidate
                bestReason = if (reasons.isNotEmpty()) {
                    "${candidate.patternName} • ${reasons.joinToString("، ")}"
                } else {
                    candidate.patternName
                }
            }
        }

        val winner = bestCandidate ?: return OtpExtractionResult.NotFound()

        // Require minimum confidence threshold so debit alerts without OTP return NotFound
        if (bestScore < 35) {
            return OtpExtractionResult.NotFound(
                "کد تایید معتبری یافت نشد (مبالغ، شماره کارت‌ها، تاریخ، ساعت و کدهای پیگیری نادیده گرفته شدند)."
            )
        }

        val originalSlice = normalizedBody.originalSlice(rawMessage, winner.fullNormStart, winner.fullNormEnd)
        val cleanOriginal = if (originalSlice.isNotBlank()) originalSlice else winner.codeDigits
        val cleanCode = if (winner.codeDigits.any { it.isLetter() }) {
            winner.codeDigits.uppercase()
        } else {
            winner.codeDigits
        }

        val confidence = bestScore.coerceIn(50, 99)
        val service = detectService(sender, rawMessage, text)

        return OtpExtractionResult.Success(
            OtpMatch(
                code = cleanCode,
                originalCode = cleanOriginal,
                serviceName = service.name,
                category = service.category,
                iconKey = service.iconKey,
                accentHex = service.accentHex,
                confidence = confidence,
                sender = sender.ifBlank { "نامشخص" },
                matchedReason = bestReason
            )
        )
    }

    fun detectService(sender: String, rawMessage: String, normalizedBody: String? = null): ServiceMatch {
        val normSender = normalizePersianText(sender).text.trim()
        val normBody = normalizedBody ?: normalizePersianText(rawMessage).text
        val headerLine = normBody.lineSequence().firstOrNull { it.isNotBlank() }?.trim().orEmpty()

        // Priority 1: Sender name/address
        if (normSender.isNotEmpty()) {
            for (rule in serviceRules) {
                if (rule.keywords.any { containsKeyword(normSender, it) }) {
                    return rule.match
                }
            }
        }

        // Priority 2: First non-empty line (message header, e.g. "بلوبانک" or "بانک سامان")
        if (headerLine.isNotEmpty()) {
            for (rule in serviceRules) {
                if (rule.keywords.any { containsKeyword(headerLine, it) }) {
                    return rule.match
                }
            }
        }

        // Priority 3: Rest of message body
        for (rule in serviceRules) {
            if (rule.keywords.any { containsKeyword(normBody, it) }) {
                return rule.match
            }
        }

        return defaultService
    }

    private fun normalizeDigitsOnly(input: String): String {
        val sb = StringBuilder(input.length)
        for (ch in input) {
            when (ch) {
                in '۰'..'۹' -> sb.append('0' + (ch - '۰'))
                in '٠'..'٩' -> sb.append('0' + (ch - '٠'))
                else -> sb.append(ch)
            }
        }
        return sb.toString().uppercase()
    }

    private fun containsKeyword(text: String, keyword: String): Boolean {
        return findAllKeywordPositions(text, keyword, 0, text.length).isNotEmpty()
    }

    private fun nearestKeywordDistance(
        text: String,
        targetStart: Int,
        targetEnd: Int,
        windowStart: Int,
        windowEnd: Int,
        keywords: List<String>
    ): Int? {
        var bestDist: Int? = null
        for (kw in keywords) {
            val positions = findAllKeywordPositions(text, kw, windowStart, windowEnd)
            for (pos in positions) {
                val kwStart = pos.first
                val kwEnd = pos.last + 1
                val dist = when {
                    kwEnd <= targetStart -> targetStart - kwEnd
                    kwStart >= targetEnd -> (kwStart - targetEnd) + 6 // prefer keywords before number
                    else -> 0
                }
                if (bestDist == null || dist < bestDist) {
                    bestDist = dist
                }
            }
        }
        return bestDist
    }

    private fun findAllKeywordPositions(
        text: String,
        keyword: String,
        startOffset: Int,
        endOffset: Int
    ): List<IntRange> {
        if (keyword.isEmpty() || startOffset >= endOffset) return emptyList()
        val result = ArrayList<IntRange>()
        val requiresBoundary = keyword in shortBoundaryKeywords ||
            (keyword.length <= 3 && keyword.all { it.isLetterOrDigit() })
        var from = startOffset
        while (from < endOffset) {
            val idx = text.indexOf(keyword, from)
            if (idx == -1 || idx + keyword.length > endOffset) break
            val end = idx + keyword.length
            if (!requiresBoundary || isWordBoundary(text, idx, end)) {
                result.add(idx until end)
            }
            from = idx + max(1, keyword.length)
        }
        return result
    }

    private fun isWordBoundary(text: String, start: Int, endExclusive: Int): Boolean {
        val beforeOk = start == 0 || !isWordChar(text[start - 1])
        val afterOk = endExclusive >= text.length || !isWordChar(text[endExclusive])
        return beforeOk && afterOk
    }

    private fun isWordChar(ch: Char): Boolean {
        return ch.isLetterOrDigit() || ch == '_'
    }
}
