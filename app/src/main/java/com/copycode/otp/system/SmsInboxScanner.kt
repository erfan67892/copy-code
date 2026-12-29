package com.copycode.otp.system

import android.content.Context
import android.net.Uri
import android.provider.Telephony
import android.util.Log
import com.copycode.otp.domain.otp.OtpExtractionResult
import com.copycode.otp.domain.otp.OtpExtractor
import com.copycode.otp.domain.otp.OtpMatch

object SmsInboxScanner {
    private const val TAG = "CopyOtp"

    fun scanRecentOtp(
        context: Context,
        ignoredSenders: Set<String>,
        ignoredKeywords: Set<String>,
        scanLimit: Int = 20,
        maxResults: Int = 5
    ): List<OtpMatch> {
        val results = ArrayList<OtpMatch>(maxResults)
        val uri: Uri = Telephony.Sms.Inbox.CONTENT_URI
        val projection = arrayOf(
            Telephony.Sms.ADDRESS,
            Telephony.Sms.BODY,
            Telephony.Sms.DATE
        )
        val sortOrder = "${Telephony.Sms.DATE} DESC"

        try {
            context.contentResolver.query(uri, projection, null, null, sortOrder)?.use { cursor ->
                val addressIdx = cursor.getColumnIndex(Telephony.Sms.ADDRESS)
                val bodyIdx = cursor.getColumnIndex(Telephony.Sms.BODY)
                val dateIdx = cursor.getColumnIndex(Telephony.Sms.DATE)
                var scanned = 0

                while (cursor.moveToNext() && scanned < scanLimit && results.size < maxResults) {
                    scanned++
                    val sender = if (addressIdx >= 0) cursor.getString(addressIdx).orEmpty() else ""
                    val body = if (bodyIdx >= 0) cursor.getString(bodyIdx).orEmpty() else ""
                    val date = if (dateIdx >= 0) cursor.getLong(dateIdx) else System.currentTimeMillis()

                    when (
                        val extraction = OtpExtractor.extract(
                            rawMessage = body,
                            sender = sender,
                            ignoredSenders = ignoredSenders,
                            ignoredKeywords = ignoredKeywords
                        )
                    ) {
                        is OtpExtractionResult.Success -> {
                            results.add(extraction.match.copy(timestampMillis = date))
                        }
                        is OtpExtractionResult.Ignored,
                        is OtpExtractionResult.NotFound -> Unit
                    }
                }
            }
        } catch (e: SecurityException) {
            Log.e(TAG, "READ_SMS permission missing during inbox scan", e)
        } catch (e: Exception) {
            Log.e(TAG, "Inbox scan failed", e)
        }
        return results
    }
}
