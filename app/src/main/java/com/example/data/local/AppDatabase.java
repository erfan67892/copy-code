package com.example.data.local;

import android.content.Context;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AppDatabase.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b'\u0018\u0000 \u00062\u00020\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H&Ê\u0001$\b\b\u0012\f\b\t\u0012\b\b\fJ\u0004\b\t0\n\u0012\b\b\u000b\u0012\u0004\b\u0003\u0010\u0002\u0012\b\b\f\u0012\u0004\b\u0007\u0010\u0000Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u0007"}, d2 = {"Lcom/example/data/local/AppDatabase;", "Landroidx/room/RoomDatabase;", "<init>", "()V", "otpHistoryDao", "Lcom/example/data/local/OtpHistoryDao;", "Companion", "app", "Landroidx/room/Database;", "entities", "Lcom/example/data/local/OtpHistoryEntity;", "version", "exportSchema", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
/* loaded from: classes7.dex */
public abstract class AppDatabase extends RoomDatabase {
    private static volatile AppDatabase INSTANCE;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: AppDatabase.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bR\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/example/data/local/AppDatabase$Companion;", "", "<init>", "()V", "INSTANCE", "Lcom/example/data/local/AppDatabase;", "getInstance", "context", "Landroid/content/Context;", "app"}, k = 1, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final AppDatabase getInstance(Context context) {
            AppDatabase appDatabase;
            Intrinsics.checkNotNullParameter(context, "context");
            AppDatabase appDatabase2 = AppDatabase.INSTANCE;
            if (appDatabase2 != null) {
                return appDatabase2;
            }
            synchronized (this) {
                appDatabase = AppDatabase.INSTANCE;
                if (appDatabase == null) {
                    Context applicationContext = context.getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                    RoomDatabase roomDatabaseBuild = Room.databaseBuilder(applicationContext, AppDatabase.class, "copy_otp_local.db").build();
                    Companion companion = AppDatabase.INSTANCE;
                    AppDatabase.INSTANCE = (AppDatabase) roomDatabaseBuild;
                    appDatabase = (AppDatabase) roomDatabaseBuild;
                }
            }
            return appDatabase;
        }
    }

    public abstract OtpHistoryDao otpHistoryDao();
}
