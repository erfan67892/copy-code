package com.copycode.otp.system

import android.app.Notification
import android.content.ComponentName
import android.os.Build
import android.os.Bundle
import android.service.notification.NotificationListenerService
import android.service.notification.StatusBarNotification
import android.util.Log
import com.copycode.otp.CopyCodeApp
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.launch

class OtpNotificationListenerService : NotificationListenerService() {

    private val serviceScope = CoroutineScope(SupervisorJob() + Dispatchers.IO)

    override fun onNotificationPosted(sbn: StatusBarNotification?) {
        if (sbn == null) return
        if (sbn.packageName == packageName) return

        val notification = sbn.notification ?: return
        val flags = notification.flags
        if ((flags and Notification.FLAG_GROUP_SUMMARY) != 0) return
        if ((flags and Notification.FLAG_ONGOING_EVENT) != 0) return

        val extras = notification.extras ?: return
        val combined = extractCombinedText(extras)
        if (combined.isBlank()) return

        val senderHint = extras.getCharSequence(Notification.EXTRA_TITLE)?.toString().orEmpty()
        val now = System.currentTimeMillis()
        val app = applicationContext as CopyCodeApp

        serviceScope.launch {
            try {
                OtpProcessingCoordinator.processMessage(
                    context = applicationContext,
                    sender = senderHint,
                    body = combined,
                    source = "Notification",
                    isNotificationSource = true,
                    timestampMillis = now
                )
            } catch (e: Exception) {
                Log.e(TAG, "NotificationListener failed while processing notification", e)
                runCatching {
                    app.settingsRepository.recordDiagnostics(
                        source = "Notification",
                        parserStatus = "Error",
                        errorMessage = e.message ?: e::class.java.simpleName,
                        notificationMillis = now
                    )
                }.onFailure { diagErr ->
                    Log.e(TAG, "Failed saving notification diagnostics", diagErr)
                }
            }
        }
    }

    private fun extractCombinedText(extras: Bundle): String {
        val parts = ArrayList<String>()

        extras.getCharSequence(Notification.EXTRA_TITLE)?.toString()?.trim()?.takeIf { it.isNotEmpty() }?.let {
            parts.add(it)
        }
        extras.getCharSequence(Notification.EXTRA_BIG_TEXT)?.toString()?.trim()?.takeIf { it.isNotEmpty() }?.let {
            parts.add(it)
        }
        extras.getCharSequence(Notification.EXTRA_TEXT)?.toString()?.trim()?.takeIf { it.isNotEmpty() }?.let {
            parts.add(it)
        }
        extras.getCharSequenceArray(Notification.EXTRA_TEXT_LINES)?.forEach { line ->
            line?.toString()?.trim()?.takeIf { it.isNotEmpty() }?.let { parts.add(it) }
        }

        // MessagingStyle EXTRA_MESSAGES: extract only the latest message so older OTPs in the same chat don't re-trigger
        @Suppress("DEPRECATION")
        val rawMessages = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            extras.getParcelableArray(Notification.EXTRA_MESSAGES, Bundle::class.java)
        } else {
            extras.getParcelableArray(Notification.EXTRA_MESSAGES)?.mapNotNull { it as? Bundle }?.toTypedArray()
        }
        rawMessages?.lastOrNull()?.let { bundle ->
            val sender = bundle.getCharSequence("sender")?.toString()?.trim().orEmpty()
            val text = bundle.getCharSequence("text")?.toString()?.trim().orEmpty()
            if (sender.isNotEmpty() || text.isNotEmpty()) {
                parts.add("$sender $text".trim())
            }
        }

        return parts.distinct().joinToString("\n")
    }

    override fun onListenerDisconnected() {
        super.onListenerDisconnected()
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
            try {
                requestRebind(ComponentName(this, OtpNotificationListenerService::class.java))
                Log.w(TAG, "Notification listener disconnected; requested rebind")
            } catch (e: Exception) {
                Log.e(TAG, "Failed to requestRebind on listener disconnect", e)
            }
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        serviceScope.cancel()
        Log.d(TAG, "OtpNotificationListenerService destroyed and scope cancelled")
    }

    companion object {
        private const val TAG = "CopyOtp"
    }
}
