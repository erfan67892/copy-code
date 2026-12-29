package com.copycode.otp.system

import android.app.AlarmManager
import android.app.PendingIntent
import android.content.ClipData
import android.content.ClipDescription
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.os.Build
import android.os.PersistableBundle
import android.util.Log
import android.widget.Toast

object ClipboardHelper {
    private const val TAG = "CopyOtp"
    private const val CLEAR_REQUEST_CODE = 4401

    /**
     * Copies [text] to the system clipboard with IS_SENSITIVE extra on API 33+.
     * NOTE: On Android 10+, reading getPrimaryClip() in the background is blocked by the OS,
     * so this helper NEVER calls getPrimaryClip() to verify copy success from the background.
     */
    fun copySensitive(context: Context, label: String, text: String): Boolean {
        return try {
            val manager = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
            val clip = ClipData.newPlainText(label, text)
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                clip.description.extras = PersistableBundle().apply {
                    putBoolean(ClipDescription.EXTRA_IS_SENSITIVE, true)
                }
            }
            manager.setPrimaryClip(clip)
            true
        } catch (e: Exception) {
            Log.e(TAG, "Failed to write sensitive clip", e)
            false
        }
    }

    fun readClipboardText(context: Context): String? {
        return try {
            val manager = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
            val clip = manager.primaryClip ?: return null
            if (clip.itemCount == 0) return null
            clip.getItemAt(0).coerceToText(context)?.toString()
        } catch (e: Exception) {
            Log.e(TAG, "Failed to read clipboard text", e)
            null
        }
    }

    fun clearClipboardNow(context: Context) {
        try {
            val manager = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
                manager.clearPrimaryClip()
            } else {
                manager.setPrimaryClip(ClipData.newPlainText("", ""))
            }
            cancelScheduledAutoClear(context)
        } catch (e: Exception) {
            Log.e(TAG, "Failed to clear clipboard", e)
        }
    }

    /**
     * Schedules an AlarmManager broadcast to clear the clipboard after [delaySeconds].
     *
     * HONEST ANDROID 10+ LIMITATION:
     * Because Android 10+ blocks reading `getPrimaryClip()` when an app is in the background,
     * the scheduled receiver cannot verify whether the clipboard still holds the same OTP
     * before clearing it. If the user copied something else in the meantime, clearing may
     * wipe the newer clip (or be restricted silently by OEM battery killers on MIUI/HyperOS).
     */
    fun scheduleAutoClear(context: Context, delaySeconds: Int) {
        cancelScheduledAutoClear(context)
        if (delaySeconds <= 0) return

        val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as? AlarmManager ?: return
        val intent = Intent(context, OtpActionReceiver::class.java).apply {
            action = OtpActionReceiver.ACTION_AUTO_CLEAR_CLIPBOARD
        }
        val pendingIntent = PendingIntent.getBroadcast(
            context,
            CLEAR_REQUEST_CODE,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
        val triggerAt = System.currentTimeMillis() + (delaySeconds * 1000L)
        try {
            alarmManager.setAndAllowWhileIdle(
                AlarmManager.RTC_WAKEUP,
                triggerAt,
                pendingIntent
            )
            Log.d(TAG, "Scheduled clipboard auto-clear in ${delaySeconds}s")
        } catch (e: Exception) {
            Log.e(TAG, "Failed to schedule auto-clear alarm", e)
        }
    }

    fun cancelScheduledAutoClear(context: Context) {
        val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as? AlarmManager ?: return
        val intent = Intent(context, OtpActionReceiver::class.java).apply {
            action = OtpActionReceiver.ACTION_AUTO_CLEAR_CLIPBOARD
        }
        val pendingIntent = PendingIntent.getBroadcast(
            context,
            CLEAR_REQUEST_CODE,
            intent,
            PendingIntent.FLAG_NO_CREATE or PendingIntent.FLAG_IMMUTABLE
        ) ?: return
        try {
            alarmManager.cancel(pendingIntent)
            pendingIntent.cancel()
        } catch (e: Exception) {
            Log.e(TAG, "Failed to cancel auto-clear alarm", e)
        }
    }

    fun showToast(context: Context, message: String) {
        try {
            Toast.makeText(context.applicationContext, message, Toast.LENGTH_SHORT).show()
        } catch (e: Exception) {
            Log.w(TAG, "Toast failed: ${e.message}")
        }
    }
}
