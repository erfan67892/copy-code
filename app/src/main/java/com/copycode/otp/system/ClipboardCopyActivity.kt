package com.copycode.otp.system

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.lifecycle.lifecycleScope
import com.copycode.otp.CopyCodeApp
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

/**
 * Translucent, no-animation trampoline Activity launched directly from notification actions.
 * Copies the OTP to the clipboard strictly ONCE on window focus after reading DataStore settings,
 * schedules auto-clear, optionally dismisses the notification, and finishes immediately.
 */
class ClipboardCopyActivity : ComponentActivity() {

    private var hasHandledCopy = false
    private var otpCode: String = ""
    private var notificationId: Int = -1
    private var dismissAfterCopy: Boolean = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        otpCode = intent?.getStringExtra(OtpNotificationHelper.EXTRA_OTP_CODE).orEmpty()
        notificationId = intent?.getIntExtra(OtpNotificationHelper.EXTRA_NOTIFICATION_ID, -1) ?: -1
        dismissAfterCopy = intent?.getBooleanExtra(OtpNotificationHelper.EXTRA_DISMISS_AFTER_COPY, false) ?: false

        if (otpCode.isBlank()) {
            Log.w(TAG, "ClipboardCopyActivity launched without OTP code")
            finishNoAnim()
        }
    }

    override fun onWindowFocusChanged(hasFocus: Boolean) {
        super.onWindowFocusChanged(hasFocus)
        if (!hasFocus || hasHandledCopy || otpCode.isBlank()) return
        hasHandledCopy = true

        lifecycleScope.launch {
            try {
                val app = applicationContext as CopyCodeApp
                val settings = app.settingsRepository.getSettingsFlow().first()
                val copied = ClipboardHelper.copySensitive(applicationContext, "OTP", otpCode)
                if (copied && settings.autoClearSeconds > 0) {
                    ClipboardHelper.scheduleAutoClear(applicationContext, settings.autoClearSeconds)
                }
                if (copied && settings.showToastOnCopy) {
                    ClipboardHelper.showToast(applicationContext, "کد کپی شد: $otpCode")
                }
                if (dismissAfterCopy && notificationId > 0) {
                    OtpNotificationHelper.cancelNotification(applicationContext, notificationId)
                }
            } catch (e: Exception) {
                Log.e(TAG, "ClipboardCopyActivity copy failed", e)
            } finally {
                finishNoAnim()
            }
        }
    }

    private fun finishNoAnim() {
        finish()
        @Suppress("DEPRECATION")
        overridePendingTransition(0, 0)
    }

    companion object {
        private const val TAG = "CopyOtp"
    }
}
