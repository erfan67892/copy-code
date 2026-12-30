package com.copycode.otp.system

import android.content.BroadcastReceiver
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.os.Build
import android.service.notification.NotificationListenerService
import android.util.Log
import com.copycode.otp.CopyCodeApp
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import kotlinx.coroutines.withTimeoutOrNull

/**
 * Restarts background OTP monitoring after device reboot, app update, or MIUI quickboot.
 */
class BootCompletedReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent?) {
        val action = intent?.action ?: return
        if (action != Intent.ACTION_BOOT_COMPLETED &&
            action != Intent.ACTION_MY_PACKAGE_REPLACED &&
            action != "android.intent.action.QUICKBOOT_POWERON" &&
            action != "com.htc.intent.action.QUICKBOOT_POWERON"
        ) {
            return
        }

        Log.d(TAG, "BootCompletedReceiver triggered with action=$action")
        val appContext = context.applicationContext
        val pendingResult = goAsync()

        CoroutineScope(SupervisorJob() + Dispatchers.IO).launch {
            try {
                withTimeoutOrNull(5_000L) {
                    val app = appContext as CopyCodeApp
                    val settings = app.settingsRepository.getSettingsFlow().first()

                    if (settings.autoListenSms && settings.backgroundMonitorEnabled) {
                        try {
                            OtpMonitorService.start(appContext)
                        } catch (e: Exception) {
                            Log.e(TAG, "Failed restarting OtpMonitorService after boot", e)
                        }
                    }

                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N &&
                        PermissionUtils.isNotificationListenerEnabled(appContext)
                    ) {
                        try {
                            NotificationListenerService.requestRebind(
                                ComponentName(appContext, OtpNotificationListenerService::class.java)
                            )
                            Log.d(TAG, "Requested NotificationListenerService rebind after boot")
                        } catch (e: Exception) {
                            Log.e(TAG, "Failed rebinding NotificationListenerService after boot", e)
                        }
                    }
                }
            } catch (e: Exception) {
                Log.e(TAG, "Error inside BootCompletedReceiver", e)
            } finally {
                try {
                    pendingResult.finish()
                } catch (e: Exception) {
                    Log.w(TAG, "pendingResult.finish() failed in BootCompletedReceiver: ${e.message}")
                }
            }
        }
    }

    companion object {
        private const val TAG = "CopyOtp"
    }
}
