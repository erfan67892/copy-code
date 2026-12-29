package com.example.system;

import android.content.Context;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.core.content.ContextCompat;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SmsInboxReader.kt */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J:\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\b\b\u0002\u0010\u0010\u001a\u00020\u0011Ê\u0001\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0012"}, d2 = {"Lcom/example/system/SmsInboxReader;", "", "<init>", "()V", "hasReadSmsPermission", "", "context", "Landroid/content/Context;", "hasReceiveSmsPermission", "readRecentOtpMessages", "", "Lcom/example/system/InboxOtpCandidate;", "ignoredSenders", "", "", "ignoredKeywords", "limit", "", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
/* loaded from: classes6.dex */
public final class SmsInboxReader {
    public static final int $stable = 0;
    public static final SmsInboxReader INSTANCE = new SmsInboxReader();

    private SmsInboxReader() {
    }

    public static /* synthetic */ List readRecentOtpMessages$default(SmsInboxReader smsInboxReader, Context context, Set set, Set set2, int i, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            i = 20;
        }
        return smsInboxReader.readRecentOtpMessages(context, set, set2, i);
    }

    public final boolean hasReadSmsPermission(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return ContextCompat.checkSelfPermission(context, "android.permission.READ_SMS") == 0;
    }

    public final boolean hasReceiveSmsPermission(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return ContextCompat.checkSelfPermission(context, "android.permission.RECEIVE_SMS") == 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0083  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.example.system.InboxOtpCandidate> readRecentOtpMessages(android.content.Context r26, java.util.Set<java.lang.String> r27, java.util.Set<java.lang.String> r28, int r29) {
        /*
            Method dump skipped, instructions count: 304
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.system.SmsInboxReader.readRecentOtpMessages(android.content.Context, java.util.Set, java.util.Set, int):java.util.List");
    }
}
