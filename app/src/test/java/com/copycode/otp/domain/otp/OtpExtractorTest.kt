package com.copycode.otp.domain.otp

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class OtpExtractorTest {

    // 1. SnappFood/dynamic password (73914) in \n, \r\n/\r, and single-line space-separated formats
    @Test
    fun test01_snappFoodDynamicPasswordAllLineEndings() {
        val variants = listOf(
            "اسنپ‌فود\nرمز پویا: 73914\nمبلغ: 245,000 تومان",
            "اسنپ‌فود\r\nرمز پویا: 73914\rمبلغ: 245,000 تومان",
            "اسنپ‌فود رمز پویا: 73914 مبلغ: 245,000 تومان"
        )
        variants.forEachIndexed { idx, msg ->
            val result = OtpExtractor.extract(msg, sender = "SnappFood")
            assertTrue("Variant $idx should succeed, got $result", result is OtpExtractionResult.Success)
            val match = (result as OtpExtractionResult.Success).match
            assertEquals("Variant $idx code mismatch", "73914", match.code)
        }
    }

    // 2. Blu/DigiPay (352622, reject 4,381,668 and 02:40, service «بلوبانک») in \n, \r\n/\r, and single-line
    @Test
    fun test02_bluBankDigiPayAllLineEndings() {
        val variants = listOf(
            "بلوبانک\nبفرمایید رمز پویا برای خرید از دیجی‌پی\nمبلغ: 4,381,668 ریال\nرمز: 352622\nساعت: 02:40",
            "بلوبانک\r\nبفرمایید رمز پویا برای خرید از دیجی‌پی\rمبلغ: 4,381,668 ریال\r\nرمز: 352622\r\nساعت: 02:40",
            "بلوبانک بفرمایید رمز پویا برای خرید از دیجی‌پی مبلغ: 4,381,668 ریال رمز: 352622 ساعت: 02:40"
        )
        variants.forEachIndexed { idx, msg ->
            val result = OtpExtractor.extract(msg, sender = "BluBank")
            assertTrue("Variant $idx should succeed, got $result", result is OtpExtractionResult.Success)
            val match = (result as OtpExtractionResult.Success).match
            assertEquals("Variant $idx code mismatch", "352622", match.code)
            assertEquals("Variant $idx service mismatch", "بلوبانک", match.serviceName)
        }
    }

    // 3. کد تایید ورود به حساب کاربری: ۱۲۳۴۵۶ (both converted 123456 and preserved ۱۲۳۴۵۶)
    @Test
    fun test03_persianDigitsConvertedAndPreserved() {
        val result = OtpExtractor.extract("کد تایید ورود به حساب کاربری: ۱۲۳۴۵۶")
        assertTrue("Expected Success, got $result", result is OtpExtractionResult.Success)
        val match = (result as OtpExtractionResult.Success).match
        assertEquals("123456", match.code)
        assertEquals("۱۲۳۴۵۶", match.originalCode)
    }

    // 4. Bank debit SMS without OTP must be NotFound
    @Test
    fun test04_bankDebitSmsWithoutOtpIsNotFound() {
        val msg = "بانک سامان\nبرداشت از حساب: ۲,۴۰۰,۰۰۰ ریال\nمانده: ۱۸,۵۰۰,۰۰۰ ریال\nکد پیگیری: ۷۴۱۲۰۹"
        val result = OtpExtractor.extract(msg, sender = "BankSaman")
        assertTrue("Expected NotFound for debit SMS, got $result", result is OtpExtractionResult.NotFound)
    }

    // 5. G-648291 is your Google verification code.
    @Test
    fun test05_googlePrefixedCode() {
        val result = OtpExtractor.extract("G-648291 is your Google verification code.", sender = "Google")
        assertTrue("Expected Success, got $result", result is OtpExtractionResult.Success)
        val match = (result as OtpExtractionResult.Success).match
        assertEquals("G-648291", match.code)
        assertEquals("گوگل", match.serviceName)
    }

    // 6. FB-123456 is your code.
    @Test
    fun test06_letterPrefixedCode() {
        val result = OtpExtractor.extract("FB-123456 is your code.")
        assertTrue("Expected Success, got $result", result is OtpExtractionResult.Success)
        val match = (result as OtpExtractionResult.Success).match
        assertEquals("FB-123456", match.code)
    }

    // 7. Persian thousands separator: مبلغ 845٬000 رمز پویا 73914
    @Test
    fun test07_persianThousandsSeparatorRejected() {
        val result = OtpExtractor.extract("مبلغ 845\u066C000 رمز پویا 73914")
        assertTrue("Expected Success, got $result", result is OtpExtractionResult.Success)
        val match = (result as OtpExtractionResult.Success).match
        assertEquals("73914", match.code)
    }

    // 8. Decoy words: refresh, تابلو, آپارتمان must not trigger false service or keyword matches
    @Test
    fun test08_decoyWordsRespectWordBoundaries() {
        val result = OtpExtractor.extract(
            "Please refresh your page. فروش تابلو و آپارتمان قیمت 150000",
            sender = "Info"
        )
        assertTrue("Expected NotFound for decoy text, got $result", result is OtpExtractionResult.NotFound)

        val service = OtpExtractor.detectService("", "خرید تابلو و آپارتمان با قابلیت refresh")
        assertEquals("سرویس نامشخص", service.name)
    }

    // 9. Invisible Bidi chars (\u200E and \u200F)
    @Test
    fun test09_invisibleBidiCharactersStripped() {
        val msg = "کد\u200E تایید\u200F شما: \u200E482915\u200F"
        val result = OtpExtractor.extract(msg)
        assertTrue("Expected Success, got $result", result is OtpExtractionResult.Success)
        val match = (result as OtpExtractionResult.Success).match
        assertEquals("482915", match.code)
    }

    // 10. ignoredSenders and ignoredKeywords filters
    @Test
    fun test10_ignoreSendersAndKeywordsFilters() {
        val ignoredSender = OtpExtractor.extract(
            rawMessage = "کد تایید: 112233",
            sender = "9830001122",
            ignoredSenders = setOf("30001122")
        )
        assertTrue("Expected Ignored by sender, got $ignoredSender", ignoredSender is OtpExtractionResult.Ignored)

        val ignoredKeyword = OtpExtractor.extract(
            rawMessage = "کد تبلیغاتی ویژه تخفیف: 445566",
            sender = "Shop",
            ignoredKeywords = setOf("تبلیغاتی")
        )
        assertTrue("Expected Ignored by keyword, got $ignoredKeyword", ignoredKeyword is OtpExtractionResult.Ignored)
    }
}
