package com.copycode.otp.system

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.provider.Telephony
import android.util.Log
import com.copycode.otp.CopyCodeApp
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch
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
                    for ((sender, bodyBuilder) in groupedBySender) {
                        OtpProcessingCoordinator.processMessage(
                            context = appContext,
                            sender = sender,
                            body = bodyBuilder.toString(),
                            source = "SMS",
                            isNotificationSource = false,
                            timestampMillis = now
                        )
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
