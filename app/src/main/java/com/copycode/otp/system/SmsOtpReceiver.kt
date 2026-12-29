package com.copycode.otp.system

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.provider.Telephony
import android.util.Log
import com.copycode.otp.CopyCodeApp
import com.copycode.otp.domain.otp.OtpExtractionResult
import com.copycode.otp.domain.otp.OtpExtractor
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import kotlinx.coroutines.withTimeoutOrNull

class SmsOtpReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent?) {
        if (intent?.action != Telephony.Sms.Intents.SMS_RECEIVED_ACTION) return

        val messages = try {
            Telephony.Sms.Intents.getMessagesFromIntent(intent)
        } catch (e: Exception) {
            Log.e(TAG, "Failed to parse SMS PDUs from intent", e)
            return
        }

        if (messages.isNullOrEmpty()) {
            Log.w(TAG, "SMS_RECEIVED intent had zero PDUs")
            return
        }

        // Group multipart SMS PDUs by sender
        val groupedBySender = LinkedHashMap<String, StringBuilder>()
        for (sms in messages) {
            val sender = sms.originatingAddress.orEmpty()
            val body = sms.messageBody.orEmpty()
            groupedBySender.getOrPut(sender) { StringBuilder() }.append(body)
        }

        val pendingResult = goAsync()
        val appContext = context.applicationContext
        val now = System.currentTimeMillis()

        CoroutineScope(SupervisorJob() + Dispatchers.IO).launch {
            try {
                withTimeoutOrNull(8_000L) {
                    val app = appContext as CopyCodeApp
                    val settings = app.settingsRepository.getSettingsFlow().first()

                    if (!settings.autoListenSms) {
                        Log.d(TAG, "autoListenSms is disabled; skipping SMS broadcast")
                        app.settingsRepository.recordDiagnostics(
                            source = "SMS",
                            parserStatus = "Ignored",
                            parserReason = "شنود خودکار پیامک خاموش است",
                            smsBroadcastMillis = now
                        )
                        return@withTimeoutOrNull
                    }

                    for ((sender, bodyBuilder) in groupedBySender) {
                        val fullBody = bodyBuilder.toString()
                        Log.d(TAG, "Processing SMS from='$sender' length=${fullBody.length}")

                        when (
                            val result = OtpExtractor.extract(
                                rawMessage = fullBody,
                                sender = sender,
                                ignoredSenders = settings.ignoredSenders,
                                ignoredKeywords = settings.ignoredKeywords
                            )
                        ) {
                            is OtpExtractionResult.Success -> {
                                val match = result.match.copy(timestampMillis = now)
                                val codeToCopy = if (settings.keepOriginalDigits) match.originalCode else match.code

                                if (app.deduplicator.isDuplicate(match.code, now)) {
                                    Log.d(TAG, "Duplicate OTP suppressed within 6s window (preserving prior diagnostics status)")
                                    continue
                                }

                                if (settings.historyEnabled) {
                                    app.otpRepository.saveMatch(match, source = "SMS")
                                }

                                app.settingsRepository.recordDiagnostics(
                                    source = "SMS",
                                    parserStatus = "Success",
                                    parserReason = "${match.serviceName} (${match.confidence}%)",
                                    smsBroadcastMillis = now
                                )

                                // On Android 10+, background setPrimaryClip may be silently blocked while returning true.
                                // Attempt setPrimaryClip on Main without showing a false-positive Toast or scheduling
                                // auto-clear from the background; always post the actionable notification below.
                                withContext(Dispatchers.Main) {
                                    ClipboardHelper.copySensitive(appContext, "OTP", codeToCopy)
                                }

                                OtpNotificationHelper.postOtpNotification(
                                    context = appContext,
                                    match = match,
                                    codeToDisplay = codeToCopy,
                                    silent = settings.silentNotification
                                )
                            }

                            is OtpExtractionResult.Ignored -> {
                                Log.d(TAG, "SMS ignored: ${result.reason}")
                                app.settingsRepository.recordDiagnostics(
                                    source = "SMS",
                                    parserStatus = "Ignored",
                                    parserReason = result.reason,
                                    smsBroadcastMillis = now
                                )
                            }

                            is OtpExtractionResult.NotFound -> {
                                Log.d(TAG, "No OTP found in SMS")
                                app.settingsRepository.recordDiagnostics(
                                    source = "SMS",
                                    parserStatus = "NotFound",
                                    parserReason = result.reason,
                                    smsBroadcastMillis = now
                                )
                            }
                        }
                    }
                } ?: Log.w(TAG, "SmsOtpReceiver timed out after 8s")
            } catch (e: Exception) {
                Log.e(TAG, "Error handling SMS broadcast", e)
                runCatching {
                    val app = appContext as CopyCodeApp
                    app.settingsRepository.recordDiagnostics(
                        source = "SMS",
                        parserStatus = "Error",
                        errorMessage = e.message ?: e::class.java.simpleName,
                        smsBroadcastMillis = now
                    )
                }.onFailure { diagErr ->
                    Log.e(TAG, "Failed writing error diagnostics", diagErr)
                }
            } finally {
                try {
                    pendingResult.finish()
                } catch (e: Exception) {
                    Log.e(TAG, "pendingResult.finish() failed", e)
                }
            }
        }
    }

    companion object {
        private const val TAG = "CopyOtp"
    }
}
