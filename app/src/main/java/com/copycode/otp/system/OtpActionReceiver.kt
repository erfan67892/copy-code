package com.copycode.otp.system

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.util.Log

/**
 * Handles scheduled clipboard auto-clear alarms.
 * Because Android 10+ restricts reading getPrimaryClip() in the background,
 * this clears the clipboard directly without inspecting its current contents.
 */
class OtpActionReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent?) {
        if (intent?.action != ACTION_AUTO_CLEAR_CLIPBOARD) return
        Log.d(TAG, "Executing scheduled clipboard auto-clear")
        ClipboardHelper.clearClipboardNow(context.applicationContext)
    }

    companion object {
        private const val TAG = "CopyOtp"
        const val ACTION_AUTO_CLEAR_CLIPBOARD = "com.copycode.otp.action.AUTO_CLEAR_CLIPBOARD"
    }
}
