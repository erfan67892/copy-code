package com.example.system;

import android.content.Context;
import android.content.Intent;

/* loaded from: classes6.dex */
public final class CopyRunnable implements Runnable {
    private final int autoClearDelaySeconds;
    private final String code;
    private final Context context;
    private final boolean showToast;

    public CopyRunnable(Context context, String str, boolean z, int i) {
        Context applicationContext = context.getApplicationContext();
        this.context = applicationContext != null ? applicationContext : context;
        this.code = str;
        this.showToast = z;
        this.autoClearDelaySeconds = i;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean zEquals = false;
        try {
            ClipboardAndNotificationHelper clipboardAndNotificationHelper = ClipboardAndNotificationHelper.INSTANCE;
            Context context = this.context;
            String str = this.code;
            clipboardAndNotificationHelper.copyToClipboard(context, str, this.showToast, this.autoClearDelaySeconds);
            String clipboardText = clipboardAndNotificationHelper.readClipboardText(context);
            if (clipboardText != null) {
                zEquals = str.equals(clipboardText);
            }
        } catch (Throwable th) {
            zEquals = false;
        }
        if (zEquals) {
            return;
        }
        try {
            Intent intent = new Intent(this.context, (Class<?>) ClipboardCopyActivity.class);
            intent.addFlags(276889600);
            intent.putExtra(OtpActionReceiver.EXTRA_CODE, this.code);
            intent.putExtra(ClipboardCopyActivity.EXTRA_DISMISS_NOTIFICATION, false);
            this.context.startActivity(intent);
        } catch (Throwable th2) {
        }
    }
}
