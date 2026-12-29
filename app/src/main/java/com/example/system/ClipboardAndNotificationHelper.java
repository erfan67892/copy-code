package com.example.system;

import android.app.AlarmManager;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ClipData;
import android.content.ClipDescription;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.PersistableBundle;
import android.widget.Toast;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import androidx.core.content.ContextCompat;
import androidx.core.location.LocationRequestCompat;
import com.example.MainActivity;
import com.example.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ClipboardAndNotificationHelper.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\bJ\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000b\u001a\u00020\fJ \u0010\u0012\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000e\u001a\u00020\u000fJ\u001e\u0010\u0014\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\bJ\u000e\u0010\u0016\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\fJ0\u0010\u0018\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00052\b\u0010\u0019\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u000fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000Ê\u0001\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u001c"}, d2 = {"Lcom/example/system/ClipboardAndNotificationHelper;", "", "<init>", "()V", "CHANNEL_HEADS_UP", "", "CHANNEL_SILENT", "NOTIFICATION_ID_OTP", "", "copyToClipboard", "", "context", "Landroid/content/Context;", "code", "showToast", "", "autoClearDelaySeconds", "readClipboardText", "clearClipboardIfMatches", "expectedCode", "scheduleAutoClear", "delaySeconds", "ensureNotificationChannels", "hasNotificationPermission", "postOtpNotification", "serviceName", "categoryLabel", NotificationCompat.GROUP_KEY_SILENT, "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
/* loaded from: classes6.dex */
public final class ClipboardAndNotificationHelper {
    public static final int $stable = 0;
    public static final String CHANNEL_HEADS_UP = "otp_channel_headsup";
    public static final String CHANNEL_SILENT = "otp_channel_silent";
    public static final ClipboardAndNotificationHelper INSTANCE = new ClipboardAndNotificationHelper();
    public static final int NOTIFICATION_ID_OTP = 1042;

    private ClipboardAndNotificationHelper() {
    }

    public final void clearClipboardIfMatches(Context context, String expectedCode, boolean showToast) {
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("clipboard");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        ClipboardManager clipboardManager = (ClipboardManager) systemService;
        if (expectedCode == null || Intrinsics.areEqual(readClipboardText(context), expectedCode)) {
            if (Build.VERSION.SDK_INT >= 28) {
                clipboardManager.clearPrimaryClip();
            } else {
                clipboardManager.setPrimaryClip(ClipData.newPlainText("", ""));
            }
            if (showToast) {
                Toast.makeText(context, context.getString(R.string.toast_clipboard_cleared), 0).show();
            }
        }
    }

    public final void copyToClipboard(Context context, String code, boolean showToast, int autoClearDelaySeconds) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(code, "code");
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        Object systemService = context.getSystemService("clipboard");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        ClipboardManager clipboardManager = (ClipboardManager) systemService;
        ClipData clipDataNewPlainText = ClipData.newPlainText("OTP Code", code);
        if (Build.VERSION.SDK_INT >= 33) {
            ClipDescription description = clipDataNewPlainText.getDescription();
            PersistableBundle persistableBundle = new PersistableBundle();
            persistableBundle.putBoolean("android.content.extra.IS_SENSITIVE", true);
            description.setExtras(persistableBundle);
        }
        clipboardManager.setPrimaryClip(clipDataNewPlainText);
        if (showToast) {
            try {
                Toast.makeText(context, context.getString(R.string.toast_code_copied, code), 0).show();
            } catch (Throwable th) {
            }
        }
        try {
            scheduleAutoClear(context, code, autoClearDelaySeconds);
        } catch (Throwable th2) {
        }
    }

    public final void ensureNotificationChannels(Context context) {
        NotificationManager notificationManager;
        Intrinsics.checkNotNullParameter(context, "context");
        if (Build.VERSION.SDK_INT >= 26 && (notificationManager = (NotificationManager) context.getSystemService(NotificationManager.class)) != null) {
            NotificationChannel notificationChannel = new NotificationChannel(CHANNEL_HEADS_UP, context.getString(R.string.notification_channel_otp_name), 4);
            notificationChannel.setDescription(context.getString(R.string.notification_channel_otp_desc));
            notificationChannel.enableVibration(true);
            NotificationChannel notificationChannel2 = new NotificationChannel(CHANNEL_SILENT, "کدهای تایید (بی\u200cصدا)", 2);
            notificationChannel2.setDescription("نمایش بی\u200cصدا در نوار اعلان برای کپی فوری کد");
            notificationChannel2.setSound(null, null);
            notificationChannel2.enableVibration(false);
            notificationManager.createNotificationChannel(notificationChannel);
            notificationManager.createNotificationChannel(notificationChannel2);
        }
    }

    public final boolean hasNotificationPermission(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return Build.VERSION.SDK_INT < 33 || ContextCompat.checkSelfPermission(context, "android.permission.POST_NOTIFICATIONS") == 0;
    }

    public final void postOtpNotification(Context context, String code, String serviceName, String categoryLabel, boolean silent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(categoryLabel, "categoryLabel");
        if (hasNotificationPermission(context)) {
            ensureNotificationChannels(context);
            String str = silent ? CHANNEL_SILENT : CHANNEL_HEADS_UP;
            Intent intent = new Intent(context, (Class<?>) MainActivity.class);
            intent.setFlags(335544320);
            PendingIntent activity = PendingIntent.getActivity(context, 100, intent, 201326592);
            Intent intent2 = new Intent(context, (Class<?>) ClipboardCopyActivity.class);
            intent2.setFlags(268500992);
            intent2.putExtra(OtpActionReceiver.EXTRA_CODE, code);
            intent2.putExtra(ClipboardCopyActivity.EXTRA_DISMISS_NOTIFICATION, false);
            PendingIntent activity2 = PendingIntent.getActivity(context, 101, intent2, 201326592);
            Intent intent3 = new Intent(context, (Class<?>) ClipboardCopyActivity.class);
            intent3.setFlags(268500992);
            intent3.putExtra(OtpActionReceiver.EXTRA_CODE, code);
            intent3.putExtra(ClipboardCopyActivity.EXTRA_DISMISS_NOTIFICATION, true);
            NotificationCompat.Builder builderAddAction = new NotificationCompat.Builder(context, str).setSmallIcon(R.drawable.ic_stat_otp).setContentTitle((serviceName != null ? serviceName + " • " + categoryLabel : categoryLabel) + ": " + code).setContentText("کد در حافظه موقت کپی شد — برای کپی مجدد لمس کنید").setPriority(silent ? -1 : 1).setCategory(NotificationCompat.CATEGORY_MESSAGE).setVisibility(0).setContentIntent(activity).setAutoCancel(true).addAction(0, context.getString(R.string.notification_action_copy), activity2).addAction(0, context.getString(R.string.notification_action_copy_dismiss), PendingIntent.getActivity(context, LocationRequestCompat.QUALITY_BALANCED_POWER_ACCURACY, intent3, 201326592));
            Intrinsics.checkNotNullExpressionValue(builderAddAction, "addAction(...)");
            NotificationManagerCompat.from(context).notify(NOTIFICATION_ID_OTP, builderAddAction.build());
        }
    }

    public final String readClipboardText(Context context) {
        ClipData primaryClip;
        ClipData.Item itemAt;
        CharSequence charSequenceCoerceToText;
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("clipboard");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        ClipboardManager clipboardManager = (ClipboardManager) systemService;
        if (!clipboardManager.hasPrimaryClip() || (primaryClip = clipboardManager.getPrimaryClip()) == null || (itemAt = primaryClip.getItemAt(0)) == null || (charSequenceCoerceToText = itemAt.coerceToText(context)) == null) {
            return null;
        }
        return charSequenceCoerceToText.toString();
    }

    public final void scheduleAutoClear(Context context, String code, int delaySeconds) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(code, "code");
        Object systemService = context.getSystemService(NotificationCompat.CATEGORY_ALARM);
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.AlarmManager");
        AlarmManager alarmManager = (AlarmManager) systemService;
        Intent intent = new Intent(context, (Class<?>) OtpActionReceiver.class);
        intent.setAction(OtpActionReceiver.ACTION_AUTO_CLEAR_CLIPBOARD);
        intent.putExtra(OtpActionReceiver.EXTRA_CODE, code);
        PendingIntent broadcast = PendingIntent.getBroadcast(context, 2001, intent, 201326592);
        alarmManager.cancel(broadcast);
        if (delaySeconds > 0) {
            alarmManager.set(1, System.currentTimeMillis() + (delaySeconds * 1000), broadcast);
        }
    }
}
