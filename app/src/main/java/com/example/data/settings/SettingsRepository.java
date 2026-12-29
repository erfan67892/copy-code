package com.example.data.settings;

import android.content.Context;
import androidx.compose.foundation.style.ResolvedStyleKt;
import androidx.compose.ui.spatial.RectListKt;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.core.app.NotificationCompat;
import androidx.datastore.preferences.core.MutablePreferences;
import androidx.datastore.preferences.core.Preferences;
import androidx.datastore.preferences.core.PreferencesKeys;
import com.example.ui.theme.AppThemeMode;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;

/* compiled from: SettingsRepository.kt */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001:\u0001'B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0086@¢\u0006\u0002\u0010\u000fJ\u0016\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0012H\u0086@¢\u0006\u0002\u0010\u0013J\u0016\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0012H\u0086@¢\u0006\u0002\u0010\u0013J\u0016\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0012H\u0086@¢\u0006\u0002\u0010\u0013J\u0016\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u0018H\u0086@¢\u0006\u0002\u0010\u0019J\u0016\u0010\u001a\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u0012H\u0086@¢\u0006\u0002\u0010\u0013J\u0016\u0010\u001c\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\u0012H\u0086@¢\u0006\u0002\u0010\u0013J\u0016\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\u0012H\u0086@¢\u0006\u0002\u0010\u0013J\u0016\u0010\u001f\u001a\u00020\f2\u0006\u0010 \u001a\u00020!H\u0086@¢\u0006\u0002\u0010\"J\u0016\u0010#\u001a\u00020\f2\u0006\u0010 \u001a\u00020!H\u0086@¢\u0006\u0002\u0010\"J\u0016\u0010$\u001a\u00020\f2\u0006\u0010%\u001a\u00020!H\u0086@¢\u0006\u0002\u0010\"J\u0016\u0010&\u001a\u00020\f2\u0006\u0010%\u001a\u00020!H\u0086@¢\u0006\u0002\u0010\"R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nÊ\u0001\f\b)\u0012\b\b*\u0012\u0004\b\u0003\u0010\u0000¨\u0006("}, d2 = {"Lcom/example/data/settings/SettingsRepository;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "settingsFlow", "Lkotlinx/coroutines/flow/Flow;", "Lcom/example/data/settings/AppSettings;", "getSettingsFlow", "()Lkotlinx/coroutines/flow/Flow;", "setThemeMode", "", "mode", "Lcom/example/ui/theme/AppThemeMode;", "(Lcom/example/ui/theme/AppThemeMode;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setAutoListenSms", "enabled", "", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setAutoCopyFromNotificationListener", "setKeepOriginalDigits", "setAutoClearDelaySeconds", "seconds", "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setSilentNotification", NotificationCompat.GROUP_KEY_SILENT, "setShowCopyToast", "show", "setShowHistoryLog", "addIgnoredSender", "sender", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "removeIgnoredSender", "addIgnoredKeyword", "keyword", "removeIgnoredKeyword", "Keys", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
/* loaded from: classes4.dex */
public final class SettingsRepository {
    public static final int $stable = 8;
    private final Context context;
    private final Flow<AppSettings> settingsFlow;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: SettingsRepository.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\"\n\u0002\b\u0004\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\bR\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\n0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\bR\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\bR\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\bR\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\n0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\bR\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\n0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\bR\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\n0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\bR\u001d\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u001a0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\bR\u001d\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u001a0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\b¨\u0006\u001e"}, d2 = {"Lcom/example/data/settings/SettingsRepository$Keys;", "", "<init>", "()V", "THEME_MODE", "Landroidx/datastore/preferences/core/Preferences$Key;", "", "getTHEME_MODE", "()Landroidx/datastore/preferences/core/Preferences$Key;", "AUTO_LISTEN_SMS", "", "getAUTO_LISTEN_SMS", "AUTO_COPY_NOTIF_LISTENER", "getAUTO_COPY_NOTIF_LISTENER", "KEEP_ORIGINAL_DIGITS", "getKEEP_ORIGINAL_DIGITS", "AUTO_CLEAR_DELAY_SECONDS", "", "getAUTO_CLEAR_DELAY_SECONDS", "SILENT_NOTIFICATION", "getSILENT_NOTIFICATION", "SHOW_COPY_TOAST", "getSHOW_COPY_TOAST", "SHOW_HISTORY_LOG", "getSHOW_HISTORY_LOG", "IGNORED_SENDERS", "", "getIGNORED_SENDERS", "IGNORED_KEYWORDS", "getIGNORED_KEYWORDS", "app"}, k = 1, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    static final class Keys {
        public static final Keys INSTANCE = new Keys();
        private static final Preferences.Key<String> THEME_MODE = PreferencesKeys.stringKey("theme_mode");
        private static final Preferences.Key<Boolean> AUTO_LISTEN_SMS = PreferencesKeys.booleanKey("auto_listen_sms");
        private static final Preferences.Key<Boolean> AUTO_COPY_NOTIF_LISTENER = PreferencesKeys.booleanKey("auto_copy_notif_listener");
        private static final Preferences.Key<Boolean> KEEP_ORIGINAL_DIGITS = PreferencesKeys.booleanKey("keep_original_digits");
        private static final Preferences.Key<Integer> AUTO_CLEAR_DELAY_SECONDS = PreferencesKeys.intKey("auto_clear_delay_seconds");
        private static final Preferences.Key<Boolean> SILENT_NOTIFICATION = PreferencesKeys.booleanKey("silent_notification");
        private static final Preferences.Key<Boolean> SHOW_COPY_TOAST = PreferencesKeys.booleanKey("show_copy_toast");
        private static final Preferences.Key<Boolean> SHOW_HISTORY_LOG = PreferencesKeys.booleanKey("show_history_log");
        private static final Preferences.Key<Set<String>> IGNORED_SENDERS = PreferencesKeys.stringSetKey("ignored_senders");
        private static final Preferences.Key<Set<String>> IGNORED_KEYWORDS = PreferencesKeys.stringSetKey("ignored_keywords");

        private Keys() {
        }

        public final Preferences.Key<Integer> getAUTO_CLEAR_DELAY_SECONDS() {
            return AUTO_CLEAR_DELAY_SECONDS;
        }

        public final Preferences.Key<Boolean> getAUTO_COPY_NOTIF_LISTENER() {
            return AUTO_COPY_NOTIF_LISTENER;
        }

        public final Preferences.Key<Boolean> getAUTO_LISTEN_SMS() {
            return AUTO_LISTEN_SMS;
        }

        public final Preferences.Key<Set<String>> getIGNORED_KEYWORDS() {
            return IGNORED_KEYWORDS;
        }

        public final Preferences.Key<Set<String>> getIGNORED_SENDERS() {
            return IGNORED_SENDERS;
        }

        public final Preferences.Key<Boolean> getKEEP_ORIGINAL_DIGITS() {
            return KEEP_ORIGINAL_DIGITS;
        }

        public final Preferences.Key<Boolean> getSHOW_COPY_TOAST() {
            return SHOW_COPY_TOAST;
        }

        public final Preferences.Key<Boolean> getSHOW_HISTORY_LOG() {
            return SHOW_HISTORY_LOG;
        }

        public final Preferences.Key<Boolean> getSILENT_NOTIFICATION() {
            return SILENT_NOTIFICATION;
        }

        public final Preferences.Key<String> getTHEME_MODE() {
            return THEME_MODE;
        }
    }

    /* compiled from: SettingsRepository.kt */
    @Metadata(k = 3, mv = {2, 4, 0}, xi = 560)
    @DebugMetadata(c = "com.example.data.settings.SettingsRepository", f = "SettingsRepository.kt", i = {0, 0}, l = {112}, m = "addIgnoredKeyword", n = {"keyword", "clean"}, nl = {116}, s = {"L$0", "L$1"}, v = 2)
    /* renamed from: com.example.data.settings.SettingsRepository$addIgnoredKeyword$1, reason: invalid class name */
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SettingsRepository.this.addIgnoredKeyword(null, this);
        }
    }

    /* compiled from: SettingsRepository.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "prefs", "Landroidx/datastore/preferences/core/MutablePreferences;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.data.settings.SettingsRepository$addIgnoredKeyword$2", f = "SettingsRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    /* renamed from: com.example.data.settings.SettingsRepository$addIgnoredKeyword$2, reason: invalid class name */
    static final class AnonymousClass2 extends SuspendLambda implements Function2<MutablePreferences, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $clean;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$clean = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$clean, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(MutablePreferences mutablePreferences, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(mutablePreferences, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            MutablePreferences mutablePreferences = (MutablePreferences) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    Set setEmptySet = (Set) mutablePreferences.get(Keys.INSTANCE.getIGNORED_KEYWORDS());
                    if (setEmptySet == null) {
                        setEmptySet = SetsKt.emptySet();
                    }
                    mutablePreferences.set(Keys.INSTANCE.getIGNORED_KEYWORDS(), SetsKt.plus((Set<? extends String>) setEmptySet, this.$clean));
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* compiled from: SettingsRepository.kt */
    @Metadata(k = 3, mv = {2, 4, 0}, xi = 560)
    @DebugMetadata(c = "com.example.data.settings.SettingsRepository", f = "SettingsRepository.kt", i = {0, 0}, l = {ResolvedStyleKt.InheritedFlags}, m = "addIgnoredSender", n = {"sender", "clean"}, nl = {100}, s = {"L$0", "L$1"}, v = 2)
    /* renamed from: com.example.data.settings.SettingsRepository$addIgnoredSender$1, reason: invalid class name and case insensitive filesystem */
    static final class C03921 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C03921(Continuation<? super C03921> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SettingsRepository.this.addIgnoredSender(null, this);
        }
    }

    /* compiled from: SettingsRepository.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "prefs", "Landroidx/datastore/preferences/core/MutablePreferences;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.data.settings.SettingsRepository$addIgnoredSender$2", f = "SettingsRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    /* renamed from: com.example.data.settings.SettingsRepository$addIgnoredSender$2, reason: invalid class name and case insensitive filesystem */
    static final class C03932 extends SuspendLambda implements Function2<MutablePreferences, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $clean;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C03932(String str, Continuation<? super C03932> continuation) {
            super(2, continuation);
            this.$clean = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C03932 c03932 = new C03932(this.$clean, continuation);
            c03932.L$0 = obj;
            return c03932;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(MutablePreferences mutablePreferences, Continuation<? super Unit> continuation) {
            return ((C03932) create(mutablePreferences, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            MutablePreferences mutablePreferences = (MutablePreferences) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    Set setEmptySet = (Set) mutablePreferences.get(Keys.INSTANCE.getIGNORED_SENDERS());
                    if (setEmptySet == null) {
                        setEmptySet = SetsKt.emptySet();
                    }
                    mutablePreferences.set(Keys.INSTANCE.getIGNORED_SENDERS(), SetsKt.plus((Set<? extends String>) setEmptySet, this.$clean));
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* compiled from: SettingsRepository.kt */
    @Metadata(k = 3, mv = {2, 4, 0}, xi = 560)
    @DebugMetadata(c = "com.example.data.settings.SettingsRepository", f = "SettingsRepository.kt", i = {0}, l = {119}, m = "removeIgnoredKeyword", n = {"keyword"}, nl = {123}, s = {"L$0"}, v = 2)
    /* renamed from: com.example.data.settings.SettingsRepository$removeIgnoredKeyword$1, reason: invalid class name and case insensitive filesystem */
    static final class C03941 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C03941(Continuation<? super C03941> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SettingsRepository.this.removeIgnoredKeyword(null, this);
        }
    }

    /* compiled from: SettingsRepository.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "prefs", "Landroidx/datastore/preferences/core/MutablePreferences;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.data.settings.SettingsRepository$removeIgnoredKeyword$2", f = "SettingsRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    /* renamed from: com.example.data.settings.SettingsRepository$removeIgnoredKeyword$2, reason: invalid class name and case insensitive filesystem */
    static final class C03952 extends SuspendLambda implements Function2<MutablePreferences, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $keyword;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C03952(String str, Continuation<? super C03952> continuation) {
            super(2, continuation);
            this.$keyword = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C03952 c03952 = new C03952(this.$keyword, continuation);
            c03952.L$0 = obj;
            return c03952;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(MutablePreferences mutablePreferences, Continuation<? super Unit> continuation) {
            return ((C03952) create(mutablePreferences, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            MutablePreferences mutablePreferences = (MutablePreferences) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    Set setEmptySet = (Set) mutablePreferences.get(Keys.INSTANCE.getIGNORED_KEYWORDS());
                    if (setEmptySet == null) {
                        setEmptySet = SetsKt.emptySet();
                    }
                    mutablePreferences.set(Keys.INSTANCE.getIGNORED_KEYWORDS(), SetsKt.minus((Set<? extends String>) setEmptySet, this.$keyword));
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* compiled from: SettingsRepository.kt */
    @Metadata(k = 3, mv = {2, 4, 0}, xi = 560)
    @DebugMetadata(c = "com.example.data.settings.SettingsRepository", f = "SettingsRepository.kt", i = {0}, l = {103}, m = "removeIgnoredSender", n = {"sender"}, nl = {107}, s = {"L$0"}, v = 2)
    /* renamed from: com.example.data.settings.SettingsRepository$removeIgnoredSender$1, reason: invalid class name and case insensitive filesystem */
    static final class C03961 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C03961(Continuation<? super C03961> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SettingsRepository.this.removeIgnoredSender(null, this);
        }
    }

    /* compiled from: SettingsRepository.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "prefs", "Landroidx/datastore/preferences/core/MutablePreferences;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.data.settings.SettingsRepository$removeIgnoredSender$2", f = "SettingsRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    /* renamed from: com.example.data.settings.SettingsRepository$removeIgnoredSender$2, reason: invalid class name and case insensitive filesystem */
    static final class C03972 extends SuspendLambda implements Function2<MutablePreferences, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $sender;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C03972(String str, Continuation<? super C03972> continuation) {
            super(2, continuation);
            this.$sender = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C03972 c03972 = new C03972(this.$sender, continuation);
            c03972.L$0 = obj;
            return c03972;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(MutablePreferences mutablePreferences, Continuation<? super Unit> continuation) {
            return ((C03972) create(mutablePreferences, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            MutablePreferences mutablePreferences = (MutablePreferences) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    Set setEmptySet = (Set) mutablePreferences.get(Keys.INSTANCE.getIGNORED_SENDERS());
                    if (setEmptySet == null) {
                        setEmptySet = SetsKt.emptySet();
                    }
                    mutablePreferences.set(Keys.INSTANCE.getIGNORED_SENDERS(), SetsKt.minus((Set<? extends String>) setEmptySet, this.$sender));
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* compiled from: SettingsRepository.kt */
    @Metadata(k = 3, mv = {2, 4, 0}, xi = 560)
    @DebugMetadata(c = "com.example.data.settings.SettingsRepository", f = "SettingsRepository.kt", i = {0}, l = {78}, m = "setAutoClearDelaySeconds", n = {"seconds"}, nl = {79}, s = {"I$0"}, v = 2)
    /* renamed from: com.example.data.settings.SettingsRepository$setAutoClearDelaySeconds$1, reason: invalid class name and case insensitive filesystem */
    static final class C03981 extends ContinuationImpl {
        int I$0;
        int label;
        /* synthetic */ Object result;

        C03981(Continuation<? super C03981> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SettingsRepository.this.setAutoClearDelaySeconds(0, this);
        }
    }

    /* compiled from: SettingsRepository.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Landroidx/datastore/preferences/core/MutablePreferences;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.data.settings.SettingsRepository$setAutoClearDelaySeconds$2", f = "SettingsRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    /* renamed from: com.example.data.settings.SettingsRepository$setAutoClearDelaySeconds$2, reason: invalid class name and case insensitive filesystem */
    static final class C03992 extends SuspendLambda implements Function2<MutablePreferences, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $seconds;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C03992(int i, Continuation<? super C03992> continuation) {
            super(2, continuation);
            this.$seconds = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C03992 c03992 = new C03992(this.$seconds, continuation);
            c03992.L$0 = obj;
            return c03992;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(MutablePreferences mutablePreferences, Continuation<? super Unit> continuation) {
            return ((C03992) create(mutablePreferences, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            MutablePreferences mutablePreferences = (MutablePreferences) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    mutablePreferences.set(Keys.INSTANCE.getAUTO_CLEAR_DELAY_SECONDS(), Boxing.boxInt(this.$seconds));
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* compiled from: SettingsRepository.kt */
    @Metadata(k = 3, mv = {2, 4, 0}, xi = 560)
    @DebugMetadata(c = "com.example.data.settings.SettingsRepository", f = "SettingsRepository.kt", i = {0}, l = {70}, m = "setAutoCopyFromNotificationListener", n = {"enabled"}, nl = {71}, s = {"Z$0"}, v = 2)
    /* renamed from: com.example.data.settings.SettingsRepository$setAutoCopyFromNotificationListener$1, reason: invalid class name and case insensitive filesystem */
    static final class C04001 extends ContinuationImpl {
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C04001(Continuation<? super C04001> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SettingsRepository.this.setAutoCopyFromNotificationListener(false, this);
        }
    }

    /* compiled from: SettingsRepository.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Landroidx/datastore/preferences/core/MutablePreferences;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.data.settings.SettingsRepository$setAutoCopyFromNotificationListener$2", f = "SettingsRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    /* renamed from: com.example.data.settings.SettingsRepository$setAutoCopyFromNotificationListener$2, reason: invalid class name and case insensitive filesystem */
    static final class C04012 extends SuspendLambda implements Function2<MutablePreferences, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $enabled;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04012(boolean z, Continuation<? super C04012> continuation) {
            super(2, continuation);
            this.$enabled = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C04012 c04012 = new C04012(this.$enabled, continuation);
            c04012.L$0 = obj;
            return c04012;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(MutablePreferences mutablePreferences, Continuation<? super Unit> continuation) {
            return ((C04012) create(mutablePreferences, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            MutablePreferences mutablePreferences = (MutablePreferences) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    mutablePreferences.set(Keys.INSTANCE.getAUTO_COPY_NOTIF_LISTENER(), Boxing.boxBoolean(this.$enabled));
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* compiled from: SettingsRepository.kt */
    @Metadata(k = 3, mv = {2, 4, 0}, xi = 560)
    @DebugMetadata(c = "com.example.data.settings.SettingsRepository", f = "SettingsRepository.kt", i = {0}, l = {66}, m = "setAutoListenSms", n = {"enabled"}, nl = {67}, s = {"Z$0"}, v = 2)
    /* renamed from: com.example.data.settings.SettingsRepository$setAutoListenSms$1, reason: invalid class name and case insensitive filesystem */
    static final class C04021 extends ContinuationImpl {
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C04021(Continuation<? super C04021> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SettingsRepository.this.setAutoListenSms(false, this);
        }
    }

    /* compiled from: SettingsRepository.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Landroidx/datastore/preferences/core/MutablePreferences;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.data.settings.SettingsRepository$setAutoListenSms$2", f = "SettingsRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    /* renamed from: com.example.data.settings.SettingsRepository$setAutoListenSms$2, reason: invalid class name and case insensitive filesystem */
    static final class C04032 extends SuspendLambda implements Function2<MutablePreferences, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $enabled;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04032(boolean z, Continuation<? super C04032> continuation) {
            super(2, continuation);
            this.$enabled = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C04032 c04032 = new C04032(this.$enabled, continuation);
            c04032.L$0 = obj;
            return c04032;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(MutablePreferences mutablePreferences, Continuation<? super Unit> continuation) {
            return ((C04032) create(mutablePreferences, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            MutablePreferences mutablePreferences = (MutablePreferences) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    mutablePreferences.set(Keys.INSTANCE.getAUTO_LISTEN_SMS(), Boxing.boxBoolean(this.$enabled));
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* compiled from: SettingsRepository.kt */
    @Metadata(k = 3, mv = {2, 4, 0}, xi = 560)
    @DebugMetadata(c = "com.example.data.settings.SettingsRepository", f = "SettingsRepository.kt", i = {0}, l = {74}, m = "setKeepOriginalDigits", n = {"enabled"}, nl = {75}, s = {"Z$0"}, v = 2)
    /* renamed from: com.example.data.settings.SettingsRepository$setKeepOriginalDigits$1, reason: invalid class name and case insensitive filesystem */
    static final class C04041 extends ContinuationImpl {
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C04041(Continuation<? super C04041> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SettingsRepository.this.setKeepOriginalDigits(false, this);
        }
    }

    /* compiled from: SettingsRepository.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Landroidx/datastore/preferences/core/MutablePreferences;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.data.settings.SettingsRepository$setKeepOriginalDigits$2", f = "SettingsRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    /* renamed from: com.example.data.settings.SettingsRepository$setKeepOriginalDigits$2, reason: invalid class name and case insensitive filesystem */
    static final class C04052 extends SuspendLambda implements Function2<MutablePreferences, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $enabled;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04052(boolean z, Continuation<? super C04052> continuation) {
            super(2, continuation);
            this.$enabled = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C04052 c04052 = new C04052(this.$enabled, continuation);
            c04052.L$0 = obj;
            return c04052;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(MutablePreferences mutablePreferences, Continuation<? super Unit> continuation) {
            return ((C04052) create(mutablePreferences, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            MutablePreferences mutablePreferences = (MutablePreferences) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    mutablePreferences.set(Keys.INSTANCE.getKEEP_ORIGINAL_DIGITS(), Boxing.boxBoolean(this.$enabled));
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* compiled from: SettingsRepository.kt */
    @Metadata(k = 3, mv = {2, 4, 0}, xi = 560)
    @DebugMetadata(c = "com.example.data.settings.SettingsRepository", f = "SettingsRepository.kt", i = {0}, l = {86}, m = "setShowCopyToast", n = {"show"}, nl = {87}, s = {"Z$0"}, v = 2)
    /* renamed from: com.example.data.settings.SettingsRepository$setShowCopyToast$1, reason: invalid class name and case insensitive filesystem */
    static final class C04061 extends ContinuationImpl {
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C04061(Continuation<? super C04061> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SettingsRepository.this.setShowCopyToast(false, this);
        }
    }

    /* compiled from: SettingsRepository.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Landroidx/datastore/preferences/core/MutablePreferences;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.data.settings.SettingsRepository$setShowCopyToast$2", f = "SettingsRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    /* renamed from: com.example.data.settings.SettingsRepository$setShowCopyToast$2, reason: invalid class name and case insensitive filesystem */
    static final class C04072 extends SuspendLambda implements Function2<MutablePreferences, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $show;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04072(boolean z, Continuation<? super C04072> continuation) {
            super(2, continuation);
            this.$show = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C04072 c04072 = new C04072(this.$show, continuation);
            c04072.L$0 = obj;
            return c04072;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(MutablePreferences mutablePreferences, Continuation<? super Unit> continuation) {
            return ((C04072) create(mutablePreferences, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            MutablePreferences mutablePreferences = (MutablePreferences) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    mutablePreferences.set(Keys.INSTANCE.getSHOW_COPY_TOAST(), Boxing.boxBoolean(this.$show));
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* compiled from: SettingsRepository.kt */
    @Metadata(k = 3, mv = {2, 4, 0}, xi = 560)
    @DebugMetadata(c = "com.example.data.settings.SettingsRepository", f = "SettingsRepository.kt", i = {0}, l = {90}, m = "setShowHistoryLog", n = {"show"}, nl = {91}, s = {"Z$0"}, v = 2)
    /* renamed from: com.example.data.settings.SettingsRepository$setShowHistoryLog$1, reason: invalid class name and case insensitive filesystem */
    static final class C04081 extends ContinuationImpl {
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C04081(Continuation<? super C04081> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SettingsRepository.this.setShowHistoryLog(false, this);
        }
    }

    /* compiled from: SettingsRepository.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Landroidx/datastore/preferences/core/MutablePreferences;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.data.settings.SettingsRepository$setShowHistoryLog$2", f = "SettingsRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    /* renamed from: com.example.data.settings.SettingsRepository$setShowHistoryLog$2, reason: invalid class name and case insensitive filesystem */
    static final class C04092 extends SuspendLambda implements Function2<MutablePreferences, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $show;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04092(boolean z, Continuation<? super C04092> continuation) {
            super(2, continuation);
            this.$show = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C04092 c04092 = new C04092(this.$show, continuation);
            c04092.L$0 = obj;
            return c04092;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(MutablePreferences mutablePreferences, Continuation<? super Unit> continuation) {
            return ((C04092) create(mutablePreferences, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            MutablePreferences mutablePreferences = (MutablePreferences) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    mutablePreferences.set(Keys.INSTANCE.getSHOW_HISTORY_LOG(), Boxing.boxBoolean(this.$show));
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* compiled from: SettingsRepository.kt */
    @Metadata(k = 3, mv = {2, 4, 0}, xi = 560)
    @DebugMetadata(c = "com.example.data.settings.SettingsRepository", f = "SettingsRepository.kt", i = {0}, l = {82}, m = "setSilentNotification", n = {NotificationCompat.GROUP_KEY_SILENT}, nl = {83}, s = {"Z$0"}, v = 2)
    /* renamed from: com.example.data.settings.SettingsRepository$setSilentNotification$1, reason: invalid class name and case insensitive filesystem */
    static final class C04101 extends ContinuationImpl {
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C04101(Continuation<? super C04101> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SettingsRepository.this.setSilentNotification(false, this);
        }
    }

    /* compiled from: SettingsRepository.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Landroidx/datastore/preferences/core/MutablePreferences;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.data.settings.SettingsRepository$setSilentNotification$2", f = "SettingsRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    /* renamed from: com.example.data.settings.SettingsRepository$setSilentNotification$2, reason: invalid class name and case insensitive filesystem */
    static final class C04112 extends SuspendLambda implements Function2<MutablePreferences, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $silent;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04112(boolean z, Continuation<? super C04112> continuation) {
            super(2, continuation);
            this.$silent = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C04112 c04112 = new C04112(this.$silent, continuation);
            c04112.L$0 = obj;
            return c04112;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(MutablePreferences mutablePreferences, Continuation<? super Unit> continuation) {
            return ((C04112) create(mutablePreferences, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            MutablePreferences mutablePreferences = (MutablePreferences) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    mutablePreferences.set(Keys.INSTANCE.getSILENT_NOTIFICATION(), Boxing.boxBoolean(this.$silent));
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* compiled from: SettingsRepository.kt */
    @Metadata(k = 3, mv = {2, 4, 0}, xi = 560)
    @DebugMetadata(c = "com.example.data.settings.SettingsRepository", f = "SettingsRepository.kt", i = {0}, l = {RectListKt.BitOffsetForGesturable}, m = "setThemeMode", n = {"mode"}, nl = {63}, s = {"L$0"}, v = 2)
    /* renamed from: com.example.data.settings.SettingsRepository$setThemeMode$1, reason: invalid class name and case insensitive filesystem */
    static final class C04121 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C04121(Continuation<? super C04121> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SettingsRepository.this.setThemeMode(null, this);
        }
    }

    /* compiled from: SettingsRepository.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Landroidx/datastore/preferences/core/MutablePreferences;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.data.settings.SettingsRepository$setThemeMode$2", f = "SettingsRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    /* renamed from: com.example.data.settings.SettingsRepository$setThemeMode$2, reason: invalid class name and case insensitive filesystem */
    static final class C04132 extends SuspendLambda implements Function2<MutablePreferences, Continuation<? super Unit>, Object> {
        final /* synthetic */ AppThemeMode $mode;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04132(AppThemeMode appThemeMode, Continuation<? super C04132> continuation) {
            super(2, continuation);
            this.$mode = appThemeMode;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C04132 c04132 = new C04132(this.$mode, continuation);
            c04132.L$0 = obj;
            return c04132;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(MutablePreferences mutablePreferences, Continuation<? super Unit> continuation) {
            return ((C04132) create(mutablePreferences, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            MutablePreferences mutablePreferences = (MutablePreferences) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    mutablePreferences.set(Keys.INSTANCE.getTHEME_MODE(), this.$mode.getValue());
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public SettingsRepository(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.settingsFlow = new SettingsRepository$special$$inlined$map$1(SettingsRepositoryKt.getSettingsDataStore(this.context).getData());
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object addIgnoredKeyword(java.lang.String r9, kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof com.example.data.settings.SettingsRepository.AnonymousClass1
            if (r0 == 0) goto L14
            r0 = r10
            com.example.data.settings.SettingsRepository$addIgnoredKeyword$1 r0 = (com.example.data.settings.SettingsRepository.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r1 = r0.label
            int r1 = r1 - r2
            r0.label = r1
            goto L19
        L14:
            com.example.data.settings.SettingsRepository$addIgnoredKeyword$1 r0 = new com.example.data.settings.SettingsRepository$addIgnoredKeyword$1
            r0.<init>(r10)
        L19:
            java.lang.Object r1 = r0.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r3 = r0.label
            switch(r3) {
                case 0: goto L39;
                case 1: goto L2c;
                default: goto L24;
            }
        L24:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L2c:
            java.lang.Object r2 = r0.L$1
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r3 = r0.L$0
            r9 = r3
            java.lang.String r9 = (java.lang.String) r9
            kotlin.ResultKt.throwOnFailure(r1)
            goto L7d
        L39:
            kotlin.ResultKt.throwOnFailure(r1)
            r3 = r9
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3
            java.lang.CharSequence r3 = kotlin.text.StringsKt.trim(r3)
            java.lang.String r3 = r3.toString()
            r4 = r3
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            int r4 = r4.length()
            r5 = 1
            if (r4 != 0) goto L53
            r4 = r5
            goto L54
        L53:
            r4 = 0
        L54:
            if (r4 == 0) goto L59
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            return r2
        L59:
            android.content.Context r4 = r8.context
            androidx.datastore.core.DataStore r4 = com.example.data.settings.SettingsRepositoryKt.access$getSettingsDataStore(r4)
            com.example.data.settings.SettingsRepository$addIgnoredKeyword$2 r6 = new com.example.data.settings.SettingsRepository$addIgnoredKeyword$2
            r7 = 0
            r6.<init>(r3, r7)
            kotlin.jvm.functions.Function2 r6 = (kotlin.jvm.functions.Function2) r6
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
            r0.L$0 = r7
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r3)
            r0.L$1 = r7
            r0.label = r5
            java.lang.Object r4 = androidx.datastore.preferences.core.PreferencesKt.edit(r4, r6, r0)
            if (r4 != r2) goto L7c
            return r2
        L7c:
            r2 = r3
        L7d:
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.data.settings.SettingsRepository.addIgnoredKeyword(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object addIgnoredSender(java.lang.String r9, kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof com.example.data.settings.SettingsRepository.C03921
            if (r0 == 0) goto L14
            r0 = r10
            com.example.data.settings.SettingsRepository$addIgnoredSender$1 r0 = (com.example.data.settings.SettingsRepository.C03921) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r1 = r0.label
            int r1 = r1 - r2
            r0.label = r1
            goto L19
        L14:
            com.example.data.settings.SettingsRepository$addIgnoredSender$1 r0 = new com.example.data.settings.SettingsRepository$addIgnoredSender$1
            r0.<init>(r10)
        L19:
            java.lang.Object r1 = r0.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r3 = r0.label
            switch(r3) {
                case 0: goto L39;
                case 1: goto L2c;
                default: goto L24;
            }
        L24:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L2c:
            java.lang.Object r2 = r0.L$1
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r3 = r0.L$0
            r9 = r3
            java.lang.String r9 = (java.lang.String) r9
            kotlin.ResultKt.throwOnFailure(r1)
            goto L7d
        L39:
            kotlin.ResultKt.throwOnFailure(r1)
            r3 = r9
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3
            java.lang.CharSequence r3 = kotlin.text.StringsKt.trim(r3)
            java.lang.String r3 = r3.toString()
            r4 = r3
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            int r4 = r4.length()
            r5 = 1
            if (r4 != 0) goto L53
            r4 = r5
            goto L54
        L53:
            r4 = 0
        L54:
            if (r4 == 0) goto L59
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            return r2
        L59:
            android.content.Context r4 = r8.context
            androidx.datastore.core.DataStore r4 = com.example.data.settings.SettingsRepositoryKt.access$getSettingsDataStore(r4)
            com.example.data.settings.SettingsRepository$addIgnoredSender$2 r6 = new com.example.data.settings.SettingsRepository$addIgnoredSender$2
            r7 = 0
            r6.<init>(r3, r7)
            kotlin.jvm.functions.Function2 r6 = (kotlin.jvm.functions.Function2) r6
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
            r0.L$0 = r7
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r3)
            r0.L$1 = r7
            r0.label = r5
            java.lang.Object r4 = androidx.datastore.preferences.core.PreferencesKt.edit(r4, r6, r0)
            if (r4 != r2) goto L7c
            return r2
        L7c:
            r2 = r3
        L7d:
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.data.settings.SettingsRepository.addIgnoredSender(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Flow<AppSettings> getSettingsFlow() {
        return this.settingsFlow;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object removeIgnoredKeyword(java.lang.String r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.example.data.settings.SettingsRepository.C03941
            if (r0 == 0) goto L14
            r0 = r8
            com.example.data.settings.SettingsRepository$removeIgnoredKeyword$1 r0 = (com.example.data.settings.SettingsRepository.C03941) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r1 = r0.label
            int r1 = r1 - r2
            r0.label = r1
            goto L19
        L14:
            com.example.data.settings.SettingsRepository$removeIgnoredKeyword$1 r0 = new com.example.data.settings.SettingsRepository$removeIgnoredKeyword$1
            r0.<init>(r8)
        L19:
            java.lang.Object r1 = r0.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r3 = r0.label
            switch(r3) {
                case 0: goto L35;
                case 1: goto L2c;
                default: goto L24;
            }
        L24:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L2c:
            java.lang.Object r2 = r0.L$0
            r7 = r2
            java.lang.String r7 = (java.lang.String) r7
            kotlin.ResultKt.throwOnFailure(r1)
            goto L56
        L35:
            kotlin.ResultKt.throwOnFailure(r1)
            android.content.Context r3 = r6.context
            androidx.datastore.core.DataStore r3 = com.example.data.settings.SettingsRepositoryKt.access$getSettingsDataStore(r3)
            com.example.data.settings.SettingsRepository$removeIgnoredKeyword$2 r4 = new com.example.data.settings.SettingsRepository$removeIgnoredKeyword$2
            r5 = 0
            r4.<init>(r7, r5)
            kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4
            java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r0.L$0 = r5
            r5 = 1
            r0.label = r5
            java.lang.Object r3 = androidx.datastore.preferences.core.PreferencesKt.edit(r3, r4, r0)
            if (r3 != r2) goto L56
            return r2
        L56:
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.data.settings.SettingsRepository.removeIgnoredKeyword(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object removeIgnoredSender(java.lang.String r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.example.data.settings.SettingsRepository.C03961
            if (r0 == 0) goto L14
            r0 = r8
            com.example.data.settings.SettingsRepository$removeIgnoredSender$1 r0 = (com.example.data.settings.SettingsRepository.C03961) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r1 = r0.label
            int r1 = r1 - r2
            r0.label = r1
            goto L19
        L14:
            com.example.data.settings.SettingsRepository$removeIgnoredSender$1 r0 = new com.example.data.settings.SettingsRepository$removeIgnoredSender$1
            r0.<init>(r8)
        L19:
            java.lang.Object r1 = r0.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r3 = r0.label
            switch(r3) {
                case 0: goto L35;
                case 1: goto L2c;
                default: goto L24;
            }
        L24:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L2c:
            java.lang.Object r2 = r0.L$0
            r7 = r2
            java.lang.String r7 = (java.lang.String) r7
            kotlin.ResultKt.throwOnFailure(r1)
            goto L56
        L35:
            kotlin.ResultKt.throwOnFailure(r1)
            android.content.Context r3 = r6.context
            androidx.datastore.core.DataStore r3 = com.example.data.settings.SettingsRepositoryKt.access$getSettingsDataStore(r3)
            com.example.data.settings.SettingsRepository$removeIgnoredSender$2 r4 = new com.example.data.settings.SettingsRepository$removeIgnoredSender$2
            r5 = 0
            r4.<init>(r7, r5)
            kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4
            java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r0.L$0 = r5
            r5 = 1
            r0.label = r5
            java.lang.Object r3 = androidx.datastore.preferences.core.PreferencesKt.edit(r3, r4, r0)
            if (r3 != r2) goto L56
            return r2
        L56:
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.data.settings.SettingsRepository.removeIgnoredSender(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object setAutoClearDelaySeconds(int r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.example.data.settings.SettingsRepository.C03981
            if (r0 == 0) goto L14
            r0 = r8
            com.example.data.settings.SettingsRepository$setAutoClearDelaySeconds$1 r0 = (com.example.data.settings.SettingsRepository.C03981) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r1 = r0.label
            int r1 = r1 - r2
            r0.label = r1
            goto L19
        L14:
            com.example.data.settings.SettingsRepository$setAutoClearDelaySeconds$1 r0 = new com.example.data.settings.SettingsRepository$setAutoClearDelaySeconds$1
            r0.<init>(r8)
        L19:
            java.lang.Object r1 = r0.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r3 = r0.label
            switch(r3) {
                case 0: goto L32;
                case 1: goto L2c;
                default: goto L24;
            }
        L24:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L2c:
            int r7 = r0.I$0
            kotlin.ResultKt.throwOnFailure(r1)
            goto L4f
        L32:
            kotlin.ResultKt.throwOnFailure(r1)
            android.content.Context r3 = r6.context
            androidx.datastore.core.DataStore r3 = com.example.data.settings.SettingsRepositoryKt.access$getSettingsDataStore(r3)
            com.example.data.settings.SettingsRepository$setAutoClearDelaySeconds$2 r4 = new com.example.data.settings.SettingsRepository$setAutoClearDelaySeconds$2
            r5 = 0
            r4.<init>(r7, r5)
            kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4
            r0.I$0 = r7
            r5 = 1
            r0.label = r5
            java.lang.Object r3 = androidx.datastore.preferences.core.PreferencesKt.edit(r3, r4, r0)
            if (r3 != r2) goto L4f
            return r2
        L4f:
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.data.settings.SettingsRepository.setAutoClearDelaySeconds(int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object setAutoCopyFromNotificationListener(boolean r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.example.data.settings.SettingsRepository.C04001
            if (r0 == 0) goto L14
            r0 = r8
            com.example.data.settings.SettingsRepository$setAutoCopyFromNotificationListener$1 r0 = (com.example.data.settings.SettingsRepository.C04001) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r1 = r0.label
            int r1 = r1 - r2
            r0.label = r1
            goto L19
        L14:
            com.example.data.settings.SettingsRepository$setAutoCopyFromNotificationListener$1 r0 = new com.example.data.settings.SettingsRepository$setAutoCopyFromNotificationListener$1
            r0.<init>(r8)
        L19:
            java.lang.Object r1 = r0.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r3 = r0.label
            switch(r3) {
                case 0: goto L32;
                case 1: goto L2c;
                default: goto L24;
            }
        L24:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L2c:
            boolean r7 = r0.Z$0
            kotlin.ResultKt.throwOnFailure(r1)
            goto L4f
        L32:
            kotlin.ResultKt.throwOnFailure(r1)
            android.content.Context r3 = r6.context
            androidx.datastore.core.DataStore r3 = com.example.data.settings.SettingsRepositoryKt.access$getSettingsDataStore(r3)
            com.example.data.settings.SettingsRepository$setAutoCopyFromNotificationListener$2 r4 = new com.example.data.settings.SettingsRepository$setAutoCopyFromNotificationListener$2
            r5 = 0
            r4.<init>(r7, r5)
            kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4
            r0.Z$0 = r7
            r5 = 1
            r0.label = r5
            java.lang.Object r3 = androidx.datastore.preferences.core.PreferencesKt.edit(r3, r4, r0)
            if (r3 != r2) goto L4f
            return r2
        L4f:
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.data.settings.SettingsRepository.setAutoCopyFromNotificationListener(boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object setAutoListenSms(boolean r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.example.data.settings.SettingsRepository.C04021
            if (r0 == 0) goto L14
            r0 = r8
            com.example.data.settings.SettingsRepository$setAutoListenSms$1 r0 = (com.example.data.settings.SettingsRepository.C04021) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r1 = r0.label
            int r1 = r1 - r2
            r0.label = r1
            goto L19
        L14:
            com.example.data.settings.SettingsRepository$setAutoListenSms$1 r0 = new com.example.data.settings.SettingsRepository$setAutoListenSms$1
            r0.<init>(r8)
        L19:
            java.lang.Object r1 = r0.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r3 = r0.label
            switch(r3) {
                case 0: goto L32;
                case 1: goto L2c;
                default: goto L24;
            }
        L24:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L2c:
            boolean r7 = r0.Z$0
            kotlin.ResultKt.throwOnFailure(r1)
            goto L4f
        L32:
            kotlin.ResultKt.throwOnFailure(r1)
            android.content.Context r3 = r6.context
            androidx.datastore.core.DataStore r3 = com.example.data.settings.SettingsRepositoryKt.access$getSettingsDataStore(r3)
            com.example.data.settings.SettingsRepository$setAutoListenSms$2 r4 = new com.example.data.settings.SettingsRepository$setAutoListenSms$2
            r5 = 0
            r4.<init>(r7, r5)
            kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4
            r0.Z$0 = r7
            r5 = 1
            r0.label = r5
            java.lang.Object r3 = androidx.datastore.preferences.core.PreferencesKt.edit(r3, r4, r0)
            if (r3 != r2) goto L4f
            return r2
        L4f:
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.data.settings.SettingsRepository.setAutoListenSms(boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object setKeepOriginalDigits(boolean r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.example.data.settings.SettingsRepository.C04041
            if (r0 == 0) goto L14
            r0 = r8
            com.example.data.settings.SettingsRepository$setKeepOriginalDigits$1 r0 = (com.example.data.settings.SettingsRepository.C04041) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r1 = r0.label
            int r1 = r1 - r2
            r0.label = r1
            goto L19
        L14:
            com.example.data.settings.SettingsRepository$setKeepOriginalDigits$1 r0 = new com.example.data.settings.SettingsRepository$setKeepOriginalDigits$1
            r0.<init>(r8)
        L19:
            java.lang.Object r1 = r0.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r3 = r0.label
            switch(r3) {
                case 0: goto L32;
                case 1: goto L2c;
                default: goto L24;
            }
        L24:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L2c:
            boolean r7 = r0.Z$0
            kotlin.ResultKt.throwOnFailure(r1)
            goto L4f
        L32:
            kotlin.ResultKt.throwOnFailure(r1)
            android.content.Context r3 = r6.context
            androidx.datastore.core.DataStore r3 = com.example.data.settings.SettingsRepositoryKt.access$getSettingsDataStore(r3)
            com.example.data.settings.SettingsRepository$setKeepOriginalDigits$2 r4 = new com.example.data.settings.SettingsRepository$setKeepOriginalDigits$2
            r5 = 0
            r4.<init>(r7, r5)
            kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4
            r0.Z$0 = r7
            r5 = 1
            r0.label = r5
            java.lang.Object r3 = androidx.datastore.preferences.core.PreferencesKt.edit(r3, r4, r0)
            if (r3 != r2) goto L4f
            return r2
        L4f:
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.data.settings.SettingsRepository.setKeepOriginalDigits(boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object setShowCopyToast(boolean r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.example.data.settings.SettingsRepository.C04061
            if (r0 == 0) goto L14
            r0 = r8
            com.example.data.settings.SettingsRepository$setShowCopyToast$1 r0 = (com.example.data.settings.SettingsRepository.C04061) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r1 = r0.label
            int r1 = r1 - r2
            r0.label = r1
            goto L19
        L14:
            com.example.data.settings.SettingsRepository$setShowCopyToast$1 r0 = new com.example.data.settings.SettingsRepository$setShowCopyToast$1
            r0.<init>(r8)
        L19:
            java.lang.Object r1 = r0.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r3 = r0.label
            switch(r3) {
                case 0: goto L32;
                case 1: goto L2c;
                default: goto L24;
            }
        L24:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L2c:
            boolean r7 = r0.Z$0
            kotlin.ResultKt.throwOnFailure(r1)
            goto L4f
        L32:
            kotlin.ResultKt.throwOnFailure(r1)
            android.content.Context r3 = r6.context
            androidx.datastore.core.DataStore r3 = com.example.data.settings.SettingsRepositoryKt.access$getSettingsDataStore(r3)
            com.example.data.settings.SettingsRepository$setShowCopyToast$2 r4 = new com.example.data.settings.SettingsRepository$setShowCopyToast$2
            r5 = 0
            r4.<init>(r7, r5)
            kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4
            r0.Z$0 = r7
            r5 = 1
            r0.label = r5
            java.lang.Object r3 = androidx.datastore.preferences.core.PreferencesKt.edit(r3, r4, r0)
            if (r3 != r2) goto L4f
            return r2
        L4f:
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.data.settings.SettingsRepository.setShowCopyToast(boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object setShowHistoryLog(boolean r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.example.data.settings.SettingsRepository.C04081
            if (r0 == 0) goto L14
            r0 = r8
            com.example.data.settings.SettingsRepository$setShowHistoryLog$1 r0 = (com.example.data.settings.SettingsRepository.C04081) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r1 = r0.label
            int r1 = r1 - r2
            r0.label = r1
            goto L19
        L14:
            com.example.data.settings.SettingsRepository$setShowHistoryLog$1 r0 = new com.example.data.settings.SettingsRepository$setShowHistoryLog$1
            r0.<init>(r8)
        L19:
            java.lang.Object r1 = r0.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r3 = r0.label
            switch(r3) {
                case 0: goto L32;
                case 1: goto L2c;
                default: goto L24;
            }
        L24:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L2c:
            boolean r7 = r0.Z$0
            kotlin.ResultKt.throwOnFailure(r1)
            goto L4f
        L32:
            kotlin.ResultKt.throwOnFailure(r1)
            android.content.Context r3 = r6.context
            androidx.datastore.core.DataStore r3 = com.example.data.settings.SettingsRepositoryKt.access$getSettingsDataStore(r3)
            com.example.data.settings.SettingsRepository$setShowHistoryLog$2 r4 = new com.example.data.settings.SettingsRepository$setShowHistoryLog$2
            r5 = 0
            r4.<init>(r7, r5)
            kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4
            r0.Z$0 = r7
            r5 = 1
            r0.label = r5
            java.lang.Object r3 = androidx.datastore.preferences.core.PreferencesKt.edit(r3, r4, r0)
            if (r3 != r2) goto L4f
            return r2
        L4f:
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.data.settings.SettingsRepository.setShowHistoryLog(boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object setSilentNotification(boolean r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.example.data.settings.SettingsRepository.C04101
            if (r0 == 0) goto L14
            r0 = r8
            com.example.data.settings.SettingsRepository$setSilentNotification$1 r0 = (com.example.data.settings.SettingsRepository.C04101) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r1 = r0.label
            int r1 = r1 - r2
            r0.label = r1
            goto L19
        L14:
            com.example.data.settings.SettingsRepository$setSilentNotification$1 r0 = new com.example.data.settings.SettingsRepository$setSilentNotification$1
            r0.<init>(r8)
        L19:
            java.lang.Object r1 = r0.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r3 = r0.label
            switch(r3) {
                case 0: goto L32;
                case 1: goto L2c;
                default: goto L24;
            }
        L24:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L2c:
            boolean r7 = r0.Z$0
            kotlin.ResultKt.throwOnFailure(r1)
            goto L4f
        L32:
            kotlin.ResultKt.throwOnFailure(r1)
            android.content.Context r3 = r6.context
            androidx.datastore.core.DataStore r3 = com.example.data.settings.SettingsRepositoryKt.access$getSettingsDataStore(r3)
            com.example.data.settings.SettingsRepository$setSilentNotification$2 r4 = new com.example.data.settings.SettingsRepository$setSilentNotification$2
            r5 = 0
            r4.<init>(r7, r5)
            kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4
            r0.Z$0 = r7
            r5 = 1
            r0.label = r5
            java.lang.Object r3 = androidx.datastore.preferences.core.PreferencesKt.edit(r3, r4, r0)
            if (r3 != r2) goto L4f
            return r2
        L4f:
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.data.settings.SettingsRepository.setSilentNotification(boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object setThemeMode(com.example.ui.theme.AppThemeMode r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.example.data.settings.SettingsRepository.C04121
            if (r0 == 0) goto L14
            r0 = r8
            com.example.data.settings.SettingsRepository$setThemeMode$1 r0 = (com.example.data.settings.SettingsRepository.C04121) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r1 = r0.label
            int r1 = r1 - r2
            r0.label = r1
            goto L19
        L14:
            com.example.data.settings.SettingsRepository$setThemeMode$1 r0 = new com.example.data.settings.SettingsRepository$setThemeMode$1
            r0.<init>(r8)
        L19:
            java.lang.Object r1 = r0.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r3 = r0.label
            switch(r3) {
                case 0: goto L35;
                case 1: goto L2c;
                default: goto L24;
            }
        L24:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L2c:
            java.lang.Object r2 = r0.L$0
            r7 = r2
            com.example.ui.theme.AppThemeMode r7 = (com.example.ui.theme.AppThemeMode) r7
            kotlin.ResultKt.throwOnFailure(r1)
            goto L56
        L35:
            kotlin.ResultKt.throwOnFailure(r1)
            android.content.Context r3 = r6.context
            androidx.datastore.core.DataStore r3 = com.example.data.settings.SettingsRepositoryKt.access$getSettingsDataStore(r3)
            com.example.data.settings.SettingsRepository$setThemeMode$2 r4 = new com.example.data.settings.SettingsRepository$setThemeMode$2
            r5 = 0
            r4.<init>(r7, r5)
            kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4
            java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r0.L$0 = r5
            r5 = 1
            r0.label = r5
            java.lang.Object r3 = androidx.datastore.preferences.core.PreferencesKt.edit(r3, r4, r0)
            if (r3 != r2) goto L56
            return r2
        L56:
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.data.settings.SettingsRepository.setThemeMode(com.example.ui.theme.AppThemeMode, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
