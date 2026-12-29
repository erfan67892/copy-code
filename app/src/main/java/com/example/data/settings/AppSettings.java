package com.example.data.settings;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import com.example.ui.theme.AppThemeMode;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SettingsRepository.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b!\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001Bw\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\f\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0005HÆ\u0003J\t\u0010#\u001a\u00020\u0005HÆ\u0003J\t\u0010$\u001a\u00020\u0005HÆ\u0003J\t\u0010%\u001a\u00020\tHÆ\u0003J\t\u0010&\u001a\u00020\u0005HÆ\u0003J\t\u0010'\u001a\u00020\u0005HÆ\u0003J\t\u0010(\u001a\u00020\u0005HÆ\u0003J\u000f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eHÆ\u0003J\u000f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eHÆ\u0003Jy\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u00052\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eHÆ\u0001J\u0014\u0010,\u001a\u00020\u00052\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010.\u001a\u00020\tHÖ\u0081\u0004J\n\u0010/\u001a\u00020\u000fHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0016R\u0011\u0010\f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0016R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001fÊ\u0001\f\b1\u0012\b\b2\u0012\u0004\b\u0003\u0010\u0002¨\u00060"}, d2 = {"Lcom/example/data/settings/AppSettings;", "", "themeMode", "Lcom/example/ui/theme/AppThemeMode;", "autoListenSms", "", "autoCopyFromNotificationListener", "keepOriginalDigits", "autoClearDelaySeconds", "", "silentNotification", "showCopyToast", "showHistoryLog", "ignoredSenders", "", "", "ignoredKeywords", "<init>", "(Lcom/example/ui/theme/AppThemeMode;ZZZIZZZLjava/util/Set;Ljava/util/Set;)V", "getThemeMode", "()Lcom/example/ui/theme/AppThemeMode;", "getAutoListenSms", "()Z", "getAutoCopyFromNotificationListener", "getKeepOriginalDigits", "getAutoClearDelaySeconds", "()I", "getSilentNotification", "getShowCopyToast", "getShowHistoryLog", "getIgnoredSenders", "()Ljava/util/Set;", "getIgnoredKeywords", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "other", "hashCode", "toString", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
/* loaded from: classes4.dex */
public final /* data */ class AppSettings {
    public static final int $stable = 0;
    private final int autoClearDelaySeconds;
    private final boolean autoCopyFromNotificationListener;
    private final boolean autoListenSms;
    private final Set<String> ignoredKeywords;
    private final Set<String> ignoredSenders;
    private final boolean keepOriginalDigits;
    private final boolean showCopyToast;
    private final boolean showHistoryLog;
    private final boolean silentNotification;
    private final AppThemeMode themeMode;

    public AppSettings() {
        this(null, false, false, false, 0, false, false, false, null, null, 1023, null);
    }

    public AppSettings(AppThemeMode themeMode, boolean z, boolean z2, boolean z3, int i, boolean z4, boolean z5, boolean z6, Set<String> ignoredSenders, Set<String> ignoredKeywords) {
        Intrinsics.checkNotNullParameter(themeMode, "themeMode");
        Intrinsics.checkNotNullParameter(ignoredSenders, "ignoredSenders");
        Intrinsics.checkNotNullParameter(ignoredKeywords, "ignoredKeywords");
        this.themeMode = themeMode;
        this.autoListenSms = z;
        this.autoCopyFromNotificationListener = z2;
        this.keepOriginalDigits = z3;
        this.autoClearDelaySeconds = i;
        this.silentNotification = z4;
        this.showCopyToast = z5;
        this.showHistoryLog = z6;
        this.ignoredSenders = ignoredSenders;
        this.ignoredKeywords = ignoredKeywords;
    }

    public /* synthetic */ AppSettings(AppThemeMode appThemeMode, boolean z, boolean z2, boolean z3, int i, boolean z4, boolean z5, boolean z6, Set set, Set set2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? AppThemeMode.DARK : appThemeMode, (i2 & 2) != 0 ? true : z, (i2 & 4) != 0 ? false : z2, (i2 & 8) != 0 ? false : z3, (i2 & 16) != 0 ? 60 : i, (i2 & 32) != 0 ? false : z4, (i2 & 64) != 0 ? true : z5, (i2 & 128) != 0 ? true : z6, (i2 & 256) != 0 ? SetsKt.emptySet() : set, (i2 & 512) != 0 ? SetsKt.emptySet() : set2);
    }

    public static /* synthetic */ AppSettings copy$default(AppSettings appSettings, AppThemeMode appThemeMode, boolean z, boolean z2, boolean z3, int i, boolean z4, boolean z5, boolean z6, Set set, Set set2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            appThemeMode = appSettings.themeMode;
        }
        if ((i2 & 2) != 0) {
            z = appSettings.autoListenSms;
        }
        if ((i2 & 4) != 0) {
            z2 = appSettings.autoCopyFromNotificationListener;
        }
        if ((i2 & 8) != 0) {
            z3 = appSettings.keepOriginalDigits;
        }
        if ((i2 & 16) != 0) {
            i = appSettings.autoClearDelaySeconds;
        }
        if ((i2 & 32) != 0) {
            z4 = appSettings.silentNotification;
        }
        if ((i2 & 64) != 0) {
            z5 = appSettings.showCopyToast;
        }
        if ((i2 & 128) != 0) {
            z6 = appSettings.showHistoryLog;
        }
        if ((i2 & 256) != 0) {
            set = appSettings.ignoredSenders;
        }
        if ((i2 & 512) != 0) {
            set2 = appSettings.ignoredKeywords;
        }
        Set set3 = set;
        Set set4 = set2;
        boolean z7 = z5;
        boolean z8 = z6;
        int i3 = i;
        boolean z9 = z4;
        return appSettings.copy(appThemeMode, z, z2, z3, i3, z9, z7, z8, set3, set4);
    }

    /* renamed from: component1, reason: from getter */
    public final AppThemeMode getThemeMode() {
        return this.themeMode;
    }

    public final Set<String> component10() {
        return this.ignoredKeywords;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getAutoListenSms() {
        return this.autoListenSms;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getAutoCopyFromNotificationListener() {
        return this.autoCopyFromNotificationListener;
    }

    /* renamed from: component4, reason: from getter */
    public final boolean getKeepOriginalDigits() {
        return this.keepOriginalDigits;
    }

    /* renamed from: component5, reason: from getter */
    public final int getAutoClearDelaySeconds() {
        return this.autoClearDelaySeconds;
    }

    /* renamed from: component6, reason: from getter */
    public final boolean getSilentNotification() {
        return this.silentNotification;
    }

    /* renamed from: component7, reason: from getter */
    public final boolean getShowCopyToast() {
        return this.showCopyToast;
    }

    /* renamed from: component8, reason: from getter */
    public final boolean getShowHistoryLog() {
        return this.showHistoryLog;
    }

    public final Set<String> component9() {
        return this.ignoredSenders;
    }

    public final AppSettings copy(AppThemeMode themeMode, boolean autoListenSms, boolean autoCopyFromNotificationListener, boolean keepOriginalDigits, int autoClearDelaySeconds, boolean silentNotification, boolean showCopyToast, boolean showHistoryLog, Set<String> ignoredSenders, Set<String> ignoredKeywords) {
        Intrinsics.checkNotNullParameter(themeMode, "themeMode");
        Intrinsics.checkNotNullParameter(ignoredSenders, "ignoredSenders");
        Intrinsics.checkNotNullParameter(ignoredKeywords, "ignoredKeywords");
        return new AppSettings(themeMode, autoListenSms, autoCopyFromNotificationListener, keepOriginalDigits, autoClearDelaySeconds, silentNotification, showCopyToast, showHistoryLog, ignoredSenders, ignoredKeywords);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AppSettings)) {
            return false;
        }
        AppSettings appSettings = (AppSettings) other;
        return this.themeMode == appSettings.themeMode && this.autoListenSms == appSettings.autoListenSms && this.autoCopyFromNotificationListener == appSettings.autoCopyFromNotificationListener && this.keepOriginalDigits == appSettings.keepOriginalDigits && this.autoClearDelaySeconds == appSettings.autoClearDelaySeconds && this.silentNotification == appSettings.silentNotification && this.showCopyToast == appSettings.showCopyToast && this.showHistoryLog == appSettings.showHistoryLog && Intrinsics.areEqual(this.ignoredSenders, appSettings.ignoredSenders) && Intrinsics.areEqual(this.ignoredKeywords, appSettings.ignoredKeywords);
    }

    public final int getAutoClearDelaySeconds() {
        return this.autoClearDelaySeconds;
    }

    public final boolean getAutoCopyFromNotificationListener() {
        return this.autoCopyFromNotificationListener;
    }

    public final boolean getAutoListenSms() {
        return this.autoListenSms;
    }

    public final Set<String> getIgnoredKeywords() {
        return this.ignoredKeywords;
    }

    public final Set<String> getIgnoredSenders() {
        return this.ignoredSenders;
    }

    public final boolean getKeepOriginalDigits() {
        return this.keepOriginalDigits;
    }

    public final boolean getShowCopyToast() {
        return this.showCopyToast;
    }

    public final boolean getShowHistoryLog() {
        return this.showHistoryLog;
    }

    public final boolean getSilentNotification() {
        return this.silentNotification;
    }

    public final AppThemeMode getThemeMode() {
        return this.themeMode;
    }

    public int hashCode() {
        return (((((((((((((((((this.themeMode.hashCode() * 31) + Boolean.hashCode(this.autoListenSms)) * 31) + Boolean.hashCode(this.autoCopyFromNotificationListener)) * 31) + Boolean.hashCode(this.keepOriginalDigits)) * 31) + Integer.hashCode(this.autoClearDelaySeconds)) * 31) + Boolean.hashCode(this.silentNotification)) * 31) + Boolean.hashCode(this.showCopyToast)) * 31) + Boolean.hashCode(this.showHistoryLog)) * 31) + this.ignoredSenders.hashCode()) * 31) + this.ignoredKeywords.hashCode();
    }

    public String toString() {
        return "AppSettings(themeMode=" + this.themeMode + ", autoListenSms=" + this.autoListenSms + ", autoCopyFromNotificationListener=" + this.autoCopyFromNotificationListener + ", keepOriginalDigits=" + this.keepOriginalDigits + ", autoClearDelaySeconds=" + this.autoClearDelaySeconds + ", silentNotification=" + this.silentNotification + ", showCopyToast=" + this.showCopyToast + ", showHistoryLog=" + this.showHistoryLog + ", ignoredSenders=" + this.ignoredSenders + ", ignoredKeywords=" + this.ignoredKeywords + ")";
    }
}
