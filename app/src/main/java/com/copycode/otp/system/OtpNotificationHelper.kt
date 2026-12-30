package com.copycode.otp.system

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.os.Build
import android.util.Log
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import com.copycode.otp.MainActivity
import com.copycode.otp.R
import com.copycode.otp.domain.otp.OtpMatch

object OtpNotificationHelper {
    private const val TAG = "CopyOtp"
    const val CHANNEL_HIGH = "otp_alerts_high"
    const val CHANNEL_SILENT = "otp_alerts_silent"
    const val CHANNEL_MONITOR = "otp_monitor_persistent"
    const val MONITOR_NOTIFICATION_ID = 1001
    const val EXTRA_OTP_CODE = "extra_otp_code"
    const val EXTRA_NOTIFICATION_ID = "extra_notification_id"
    const val EXTRA_DISMISS_AFTER_COPY = "extra_dismiss_after_copy"

    fun ensureChannels(context: Context) {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.O) return
        val manager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

        val highChannel = NotificationChannel(
            CHANNEL_HIGH,
            context.getString(R.string.notification_channel_otp_high),
            NotificationManager.IMPORTANCE_HIGH
        ).apply {
            description = context.getString(R.string.notification_channel_otp_high_desc)
            enableVibration(true)
            setShowBadge(true)
        }

        val silentChannel = NotificationChannel(
            CHANNEL_SILENT,
            context.getString(R.string.notification_channel_otp_silent),
            NotificationManager.IMPORTANCE_LOW
        ).apply {
            description = context.getString(R.string.notification_channel_otp_silent_desc)
            setSound(null, null)
            enableVibration(false)
            setShowBadge(false)
        }

        val monitorChannel = NotificationChannel(
            CHANNEL_MONITOR,
            context.getString(R.string.notification_channel_monitor),
            NotificationManager.IMPORTANCE_MIN
        ).apply {
            description = context.getString(R.string.notification_channel_monitor_desc)
            setSound(null, null)
            enableVibration(false)
            setShowBadge(false)
        }

        manager.createNotificationChannel(highChannel)
        manager.createNotificationChannel(silentChannel)
        manager.createNotificationChannel(monitorChannel)
    }

    fun buildMonitorNotification(context: Context): Notification {
        ensureChannels(context)

        val openAppIntent = Intent(context, MainActivity::class.java).apply {
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_SINGLE_TOP)
        }
        val openAppPendingIntent = PendingIntent.getActivity(
            context,
            MONITOR_NOTIFICATION_ID * 10 + 1,
            openAppIntent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val pauseIntent = Intent(context, OtpActionReceiver::class.java).apply {
            action = OtpActionReceiver.ACTION_PAUSE_MONITOR
        }
        val pausePendingIntent = PendingIntent.getBroadcast(
            context,
            MONITOR_NOTIFICATION_ID * 10 + 2,
            pauseIntent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        return NotificationCompat.Builder(context, CHANNEL_MONITOR)
            .setSmallIcon(R.drawable.ic_notification_otp)
            .setContentTitle(context.getString(R.string.monitor_notification_title))
            .setContentText(context.getString(R.string.monitor_notification_text))
            .setPriority(NotificationCompat.PRIORITY_MIN)
            .setCategory(NotificationCompat.CATEGORY_SERVICE)
            .setOngoing(true)
            .setSilent(true)
            .setContentIntent(openAppPendingIntent)
            .addAction(
                R.drawable.ic_notification_otp,
                context.getString(R.string.action_open_app),
                openAppPendingIntent
            )
            .addAction(
                R.drawable.ic_notification_otp,
                context.getString(R.string.action_pause_monitor),
                pausePendingIntent
            )
            .build()
    }

    fun postOtpNotification(
        context: Context,
        match: OtpMatch,
        codeToDisplay: String,
        silent: Boolean
    ) {
        ensureChannels(context)
        val notificationId = (match.code.hashCode() and 0x7FFFFFFF) % 100000 + 2000

        // Direct Activity PendingIntents for ClipboardCopyActivity (avoids BroadcastReceiver BAL restrictions)
        val copyIntent = Intent(context, ClipboardCopyActivity::class.java).apply {
            putExtra(EXTRA_OTP_CODE, codeToDisplay)
            putExtra(EXTRA_NOTIFICATION_ID, notificationId)
            putExtra(EXTRA_DISMISS_AFTER_COPY, false)
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP)
        }
        val copyPendingIntent = PendingIntent.getActivity(
            context,
            notificationId * 10 + 1,
            copyIntent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val copyAndDismissIntent = Intent(context, ClipboardCopyActivity::class.java).apply {
            putExtra(EXTRA_OTP_CODE, codeToDisplay)
            putExtra(EXTRA_NOTIFICATION_ID, notificationId)
            putExtra(EXTRA_DISMISS_AFTER_COPY, true)
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP)
        }
        val copyAndDismissPendingIntent = PendingIntent.getActivity(
            context,
            notificationId * 10 + 2,
            copyAndDismissIntent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val openAppIntent = Intent(context, MainActivity::class.java).apply {
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_SINGLE_TOP)
        }
        val openAppPendingIntent = PendingIntent.getActivity(
            context,
            notificationId * 10 + 3,
            openAppIntent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val channelId = if (silent) CHANNEL_SILENT else CHANNEL_HIGH
        val title = "کد تایید ${match.serviceName}: \u2066$codeToDisplay\u2069"
        val body = "برای کپی فوری در کلیپ‌بورد روی دکمه زیر بزنید."

        val notification = NotificationCompat.Builder(context, channelId)
            .setSmallIcon(R.drawable.ic_notification_otp)
            .setContentTitle(title)
            .setContentText(body)
            .setPriority(if (silent) NotificationCompat.PRIORITY_LOW else NotificationCompat.PRIORITY_HIGH)
            .setCategory(NotificationCompat.CATEGORY_MESSAGE)
            .setAutoCancel(true)
            .setContentIntent(openAppPendingIntent)
            .addAction(
                R.drawable.ic_notification_otp,
                context.getString(R.string.action_copy_code),
                copyPendingIntent
            )
            .addAction(
                R.drawable.ic_notification_otp,
                context.getString(R.string.action_copy_and_dismiss),
                copyAndDismissPendingIntent
            )
            .build()

        try {
            NotificationManagerCompat.from(context).notify(notificationId, notification)
            Log.d(TAG, "Posted OTP notification id=$notificationId service=${match.serviceName}")
        } catch (e: SecurityException) {
            Log.e(TAG, "POST_NOTIFICATIONS permission denied when posting notification", e)
        } catch (e: Exception) {
            Log.e(TAG, "Failed to post OTP notification", e)
        }
    }

    fun cancelNotification(context: Context, notificationId: Int) {
        if (notificationId <= 0) return
        try {
            NotificationManagerCompat.from(context).cancel(notificationId)
        } catch (e: Exception) {
            Log.w(TAG, "Failed to cancel notification $notificationId: ${e.message}")
        }
    }
}
