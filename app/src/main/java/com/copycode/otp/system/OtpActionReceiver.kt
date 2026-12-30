package com.copycode.otp.system

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.util.Log
import com.copycode.otp.CopyCodeApp
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch

/**
 * Handles scheduled clipboard auto-clear alarms and the pause action from the
 * persistent background monitor notification.
 */
class OtpActionReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent?) {
        when (intent?.action) {
            ACTION_AUTO_CLEAR_CLIPBOARD -> {
                Log.d(TAG, "Executing scheduled clipboard auto-clear")
                ClipboardHelper.clearClipboardNow(context.applicationContext)
            }

            ACTION_PAUSE_MONITOR -> {
                Log.d(TAG, "Pause monitor requested from persistent notification")
                val appContext = context.applicationContext
                OtpMonitorService.stop(appContext)
                val pendingResult = goAsync()
                CoroutineScope(SupervisorJob() + Dispatchers.IO).launch {
                    try {
                        val app = appContext as CopyCodeApp
                        app.settingsRepository.setBackgroundMonitorEnabled(false)
                    } catch (e: Exception) {
                        Log.e(TAG, "Failed to persist paused monitor state", e)
                    } finally {
                        try {
                            pendingResult.finish()
                        } catch (e: Exception) {
                            Log.w(TAG, "pendingResult.finish() failed: ${e.message}")
                        }
                    }
                }
            }
        }
    }

    companion object {
        private const val TAG = "CopyOtp"
        const val ACTION_AUTO_CLEAR_CLIPBOARD = "com.copycode.otp.action.AUTO_CLEAR_CLIPBOARD"
        const val ACTION_PAUSE_MONITOR = "com.copycode.otp.action.PAUSE_MONITOR"
    }
}
