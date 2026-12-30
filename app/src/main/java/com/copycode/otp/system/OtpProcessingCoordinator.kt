package com.copycode.otp.system

import android.content.Context
import android.content.Intent
import android.util.Log
import com.copycode.otp.CopyCodeApp
import com.copycode.otp.domain.otp.OtpExtractionResult
import com.copycode.otp.domain.otp.OtpExtractor
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.withContext

/**
 * Shared OTP processing engine used by:
 * - Static SmsOtpReceiver
 * - Dynamic SMS receiver & ContentObserver inside OtpMonitorService
 * - OtpNotificationListenerService
 *
 * Guarantees consistent deduplication, offline diagnostics, Room persistence,
 * optional overlay-assisted background copy, and actionable notifications.
 */
object OtpProcessingCoordinator {
    private const val TAG = "CopyOtp"

    suspend fun processMessage(
        context: Context,
        sender: String,
        body: String,
        source: String,
        isNotificationSource: Boolean = false,
        smsId: Long? = null,
        timestampMillis: Long = System.currentTimeMillis()
    ) {
        val appContext = context.applicationContext
        val app = appContext as CopyCodeApp
        val settings = app.settingsRepository.getSettingsFlow().first()

        val enabled = if (isNotificationSource) {
            settings.autoCopyFromNotificationListener
        } else {
            settings.autoListenSms
        }

        if (!enabled) {
            Log.d(TAG, "Source '$source' disabled by user settings; skipping")
            app.settingsRepository.recordDiagnostics(
                source = source,
                parserStatus = "Ignored",
                parserReason = if (isNotificationSource) {
                    "کلید کپی خودکار از اعلان‌ها در تنظیمات خاموش است"
                } else {
                    "شنود خودکار پیامک خاموش است"
                },
                smsBroadcastMillis = if (!isNotificationSource) timestampMillis else null,
                notificationMillis = if (isNotificationSource) timestampMillis else null,
                lastSmsId = smsId
            )
            return
        }

        Log.d(TAG, "Processing $source from='$sender' length=${body.length} smsId=${smsId ?: "-"}")

        when (
            val result = OtpExtractor.extract(
                rawMessage = body,
                sender = sender,
                ignoredSenders = settings.ignoredSenders,
                ignoredKeywords = settings.ignoredKeywords
            )
        ) {
            is OtpExtractionResult.Success -> {
                val match = result.match.copy(timestampMillis = timestampMillis)
                val codeToCopy = if (settings.keepOriginalDigits) match.originalCode else match.code

                if (app.deduplicator.isDuplicate(match.code, timestampMillis)) {
                    Log.d(TAG, "Duplicate OTP suppressed within 6s window from $source (preserving prior diagnostics)")
                    if (smsId != null) {
                        app.settingsRepository.updateLastSmsId(smsId)
                    }
                    return
                }

                if (settings.historyEnabled) {
                    app.otpRepository.saveMatch(match, source = source)
                }

                app.settingsRepository.recordDiagnostics(
                    source = source,
                    parserStatus = "Success",
                    parserReason = "${match.serviceName} (${match.confidence}%)",
                    smsBroadcastMillis = if (!isNotificationSource) timestampMillis else null,
                    notificationMillis = if (isNotificationSource) timestampMillis else null,
                    lastSmsId = smsId
                )

                // Best-effort direct copy on Main (never show a false-positive background Toast
                // or schedule auto-clear from background).
                withContext(Dispatchers.Main) {
                    ClipboardHelper.copySensitive(appContext, "OTP", codeToCopy)
                }

                // If user granted optional "Display over other apps" (SYSTEM_ALERT_WINDOW),
                // launch translucent ClipboardCopyActivity so it gains real window focus and
                // copies reliably even when the app is completely closed on Android 10-13+ / MIUI.
                val overlayReady = settings.autoCopyOverlayEnabled && PermissionUtils.canDrawOverlays(appContext)
                if (overlayReady) {
                    launchBackgroundCopyActivity(appContext, codeToCopy)
                }

                // Always post the actionable notification as a guaranteed 1-tap fallback.
                OtpNotificationHelper.postOtpNotification(
                    context = appContext,
                    match = match,
                    codeToDisplay = codeToCopy,
                    silent = settings.silentNotification
                )
            }

            is OtpExtractionResult.Ignored -> {
                Log.d(TAG, "$source ignored: ${result.reason}")
                app.settingsRepository.recordDiagnostics(
                    source = source,
                    parserStatus = "Ignored",
                    parserReason = result.reason,
                    smsBroadcastMillis = if (!isNotificationSource) timestampMillis else null,
                    notificationMillis = if (isNotificationSource) timestampMillis else null,
                    lastSmsId = smsId
                )
            }

            is OtpExtractionResult.NotFound -> {
                Log.d(TAG, "No OTP found in $source message")
                app.settingsRepository.recordDiagnostics(
                    source = source,
                    parserStatus = "NotFound",
                    parserReason = result.reason,
                    smsBroadcastMillis = if (!isNotificationSource) timestampMillis else null,
                    notificationMillis = if (isNotificationSource) timestampMillis else null,
                    lastSmsId = smsId
                )
            }
        }
    }

    private fun launchBackgroundCopyActivity(context: Context, codeToCopy: String) {
        try {
            val copyIntent = Intent(context, ClipboardCopyActivity::class.java).apply {
                putExtra(OtpNotificationHelper.EXTRA_OTP_CODE, codeToCopy)
                putExtra(OtpNotificationHelper.EXTRA_NOTIFICATION_ID, -1)
                putExtra(OtpNotificationHelper.EXTRA_DISMISS_AFTER_COPY, false)
                addFlags(
                    Intent.FLAG_ACTIVITY_NEW_TASK or
                        Intent.FLAG_ACTIVITY_EXCLUDE_FROM_RECENTS or
                        Intent.FLAG_ACTIVITY_NO_ANIMATION or
                        Intent.FLAG_ACTIVITY_CLEAR_TOP
                )
            }
            context.startActivity(copyIntent)
            Log.d(TAG, "Launched ClipboardCopyActivity via overlay permission for background copy")
        } catch (e: Exception) {
            Log.w(TAG, "Could not launch ClipboardCopyActivity from background: ${e.message}")
        }
    }
}
