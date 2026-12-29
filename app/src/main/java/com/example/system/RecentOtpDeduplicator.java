package com.example.system;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OtpNotificationListenerService.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005J\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\u0007R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000Ê\u0001\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u000e"}, d2 = {"Lcom/example/system/RecentOtpDeduplicator;", "", "<init>", "()V", "lastCode", "", "lastTimestamp", "", "markProcessed", "", "code", "wasRecentlyProcessed", "", "windowMs", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
/* loaded from: classes6.dex */
public final class RecentOtpDeduplicator {
    public static final int $stable = 0;
    public static final RecentOtpDeduplicator INSTANCE = new RecentOtpDeduplicator();
    private static volatile String lastCode;
    private static volatile long lastTimestamp;

    private RecentOtpDeduplicator() {
    }

    public static /* synthetic */ boolean wasRecentlyProcessed$default(RecentOtpDeduplicator recentOtpDeduplicator, String str, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 6000;
        }
        return recentOtpDeduplicator.wasRecentlyProcessed(str, j);
    }

    public final synchronized void markProcessed(String code) {
        Intrinsics.checkNotNullParameter(code, "code");
        lastCode = code;
        lastTimestamp = System.currentTimeMillis();
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized boolean wasRecentlyProcessed(java.lang.String r5, long r6) {
        /*
            r4 = this;
            monitor-enter(r4)
            java.lang.String r0 = "code"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)     // Catch: java.lang.Throwable -> L1e
            java.lang.String r0 = com.example.system.RecentOtpDeduplicator.lastCode     // Catch: java.lang.Throwable -> L1e
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r5)     // Catch: java.lang.Throwable -> L1e
            if (r0 == 0) goto L1b
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L1e
            long r2 = com.example.system.RecentOtpDeduplicator.lastTimestamp     // Catch: java.lang.Throwable -> L1e
            long r0 = r0 - r2
            int r0 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r0 >= 0) goto L1b
            r0 = 1
            goto L1c
        L1b:
            r0 = 0
        L1c:
            monitor-exit(r4)
            return r0
        L1e:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1e
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.system.RecentOtpDeduplicator.wasRecentlyProcessed(java.lang.String, long):boolean");
    }
}
