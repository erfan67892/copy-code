package com.example.ui;

import android.app.Application;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.CoroutineLiveDataKt;
import androidx.lifecycle.ViewModelKt;
import com.example.data.local.AppDatabase;
import com.example.data.local.OtpHistoryEntity;
import com.example.data.repository.OtpHistoryRepository;
import com.example.data.settings.AppSettings;
import com.example.data.settings.SettingsRepository;
import com.example.domain.otp.OtpExtractionResult;
import com.example.domain.otp.OtpExtractor;
import com.example.system.ClipboardAndNotificationHelper;
import com.example.system.InboxOtpCandidate;
import com.example.system.OtpNotificationListenerService;
import com.example.system.SmsInboxReader;
import com.example.ui.theme.AppThemeMode;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: MainViewModel.kt */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u001b\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010=\u001a\u00020>J\u000e\u0010?\u001a\u00020>2\u0006\u0010@\u001a\u00020\u0015J\u000e\u0010A\u001a\u00020>2\u0006\u0010B\u001a\u00020\u0015J\u0006\u0010C\u001a\u00020>J\u0006\u0010D\u001a\u00020>J\u0006\u0010E\u001a\u00020>J\u000e\u0010F\u001a\u00020>2\u0006\u0010G\u001a\u000206J\u0006\u0010H\u001a\u00020>J\u000e\u0010I\u001a\u00020>2\u0006\u0010@\u001a\u00020\u0015J0\u0010J\u001a\u00020>2\b\b\u0002\u0010K\u001a\u00020\u00152\n\b\u0002\u0010B\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010L\u001a\u00020*2\b\b\u0002\u0010M\u001a\u00020*J\u000e\u0010N\u001a\u00020>2\u0006\u0010O\u001a\u00020\u0015J\u000e\u0010P\u001a\u00020>2\u0006\u0010Q\u001a\u00020\u0011J\u0006\u0010R\u001a\u00020>J\u0006\u0010S\u001a\u00020>J\u0018\u0010T\u001a\u00020>2\u0006\u0010O\u001a\u00020\u00152\u0006\u0010U\u001a\u00020\fH\u0002J\u0018\u0010V\u001a\u00020>2\u0006\u0010O\u001a\u00020\u00152\u0006\u0010W\u001a\u00020#H\u0002J\u000e\u0010X\u001a\u00020>2\u0006\u0010Y\u001a\u00020ZJ\u0006\u0010[\u001a\u00020>J\u000e\u0010\\\u001a\u00020>2\u0006\u0010]\u001a\u00020^J\u000e\u0010_\u001a\u00020>2\u0006\u0010`\u001a\u00020*J\u000e\u0010a\u001a\u00020>2\u0006\u0010b\u001a\u00020*J\u000e\u0010c\u001a\u00020>2\u0006\u0010b\u001a\u00020*J\u000e\u0010d\u001a\u00020>2\u0006\u0010b\u001a\u00020*J\u000e\u0010e\u001a\u00020>2\u0006\u0010f\u001a\u00020#J\u000e\u0010g\u001a\u00020>2\u0006\u0010h\u001a\u00020*J\u000e\u0010i\u001a\u00020>2\u0006\u0010j\u001a\u00020*J\u000e\u0010k\u001a\u00020>2\u0006\u0010j\u001a\u00020*J\u000e\u0010l\u001a\u00020>2\u0006\u0010B\u001a\u00020\u0015J\u000e\u0010m\u001a\u00020>2\u0006\u0010B\u001a\u00020\u0015J\u000e\u0010n\u001a\u00020>2\u0006\u0010o\u001a\u00020\u0015J\u000e\u0010p\u001a\u00020>2\u0006\u0010o\u001a\u00020\u0015R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001d\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000eR\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00150\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u000eR\u0016\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u000eR\u0016\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010 \u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u000b¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u000eR\u0016\u0010\"\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010#0\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010$\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010#0\u000b¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u000eR\u0016\u0010&\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010'\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u000b¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u000eR\u0014\u0010)\u001a\b\u0012\u0004\u0012\u00020*0\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010+\u001a\b\u0012\u0004\u0012\u00020*0\u000b¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u000eR\u0014\u0010-\u001a\b\u0012\u0004\u0012\u00020*0\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010.\u001a\b\u0012\u0004\u0012\u00020*0\u000b¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\u000eR\u0014\u00100\u001a\b\u0012\u0004\u0012\u00020*0\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u00101\u001a\b\u0012\u0004\u0012\u00020*0\u000b¢\u0006\b\n\u0000\u001a\u0004\b2\u0010\u000eR\u0014\u00103\u001a\b\u0012\u0004\u0012\u00020*0\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u00104\u001a\b\u0012\u0004\u0012\u00020*0\u000b¢\u0006\b\n\u0000\u001a\u0004\b4\u0010\u000eR\u001a\u00105\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002060\u00100\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u00107\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002060\u00100\u000b¢\u0006\b\n\u0000\u001a\u0004\b8\u0010\u000eR\u0014\u00109\u001a\b\u0012\u0004\u0012\u00020*0\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010:\u001a\b\u0012\u0004\u0012\u00020*0\u000b¢\u0006\b\n\u0000\u001a\u0004\b:\u0010\u000eR\u0010\u0010;\u001a\u0004\u0018\u00010<X\u0082\u000e¢\u0006\u0002\n\u0000Ê\u0001\f\br\u0012\b\bs\u0012\u0004\b\u0003\u0010\u0000¨\u0006q"}, d2 = {"Lcom/example/ui/MainViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "application", "Landroid/app/Application;", "<init>", "(Landroid/app/Application;)V", "settingsRepository", "Lcom/example/data/settings/SettingsRepository;", "historyRepository", "Lcom/example/data/repository/OtpHistoryRepository;", CopyOtpAppKt.ROUTE_SETTINGS, "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/example/data/settings/AppSettings;", "getSettings", "()Lkotlinx/coroutines/flow/StateFlow;", CopyOtpAppKt.ROUTE_HISTORY, "", "Lcom/example/data/local/OtpHistoryEntity;", "getHistory", "_inputSmsText", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "inputSmsText", "getInputSmsText", "_inputSender", "inputSender", "getInputSender", "_lastExtraction", "Lcom/example/domain/otp/OtpExtractionResult;", "lastExtraction", "getLastExtraction", "_activeCopiedCode", "activeCopiedCode", "getActiveCopiedCode", "_autoClearRemainingSec", "", "autoClearRemainingSec", "getAutoClearRemainingSec", "_snackbarMessage", "snackbarMessage", "getSnackbarMessage", "_hasNotificationPermission", "", "hasNotificationPermission", "getHasNotificationPermission", "_hasReceiveSmsPermission", "hasReceiveSmsPermission", "getHasReceiveSmsPermission", "_hasReadSmsPermission", "hasReadSmsPermission", "getHasReadSmsPermission", "_isNotificationListenerEnabled", "isNotificationListenerEnabled", "_inboxScanResults", "Lcom/example/system/InboxOtpCandidate;", "inboxScanResults", "getInboxScanResults", "_isScanningInbox", "isScanningInbox", "countdownJob", "Lkotlinx/coroutines/Job;", "refreshPermissions", "", "updateSmsText", "text", "updateSender", "sender", "clearInputs", "consumeSnackbarMessage", "scanRecentSmsInbox", "copyInboxCandidate", "candidate", "extractFromClipboard", "processIncomingExternalText", "processSmsText", "message", "autoCopy", "postNotification", "copyCodeManually", "code", "copyHistoryItem", "item", "postNotificationForCurrentResult", "clearClipboardNow", "copyCodeInternal", "currentSettings", "startAutoClearCountdown", "delaySeconds", "deleteHistoryItem", "id", "", "clearAllHistory", "setThemeMode", "mode", "Lcom/example/ui/theme/AppThemeMode;", "toggleDayNightMode", "currentlyDark", "setAutoListenSms", "enabled", "setAutoCopyFromNotificationListener", "setKeepOriginalDigits", "setAutoClearDelaySeconds", "seconds", "setSilentNotification", NotificationCompat.GROUP_KEY_SILENT, "setShowCopyToast", "show", "setShowHistoryLog", "addIgnoredSender", "removeIgnoredSender", "addIgnoredKeyword", "keyword", "removeIgnoredKeyword", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
/* loaded from: classes8.dex */
public final class MainViewModel extends AndroidViewModel {
    public static final int $stable = 8;
    private final MutableStateFlow<String> _activeCopiedCode;
    private final MutableStateFlow<Integer> _autoClearRemainingSec;
    private final MutableStateFlow<Boolean> _hasNotificationPermission;
    private final MutableStateFlow<Boolean> _hasReadSmsPermission;
    private final MutableStateFlow<Boolean> _hasReceiveSmsPermission;
    private final MutableStateFlow<List<InboxOtpCandidate>> _inboxScanResults;
    private final MutableStateFlow<String> _inputSender;
    private final MutableStateFlow<String> _inputSmsText;
    private final MutableStateFlow<Boolean> _isNotificationListenerEnabled;
    private final MutableStateFlow<Boolean> _isScanningInbox;
    private final MutableStateFlow<OtpExtractionResult> _lastExtraction;
    private final MutableStateFlow<String> _snackbarMessage;
    private final StateFlow<String> activeCopiedCode;
    private final StateFlow<Integer> autoClearRemainingSec;
    private Job countdownJob;
    private final StateFlow<Boolean> hasNotificationPermission;
    private final StateFlow<Boolean> hasReadSmsPermission;
    private final StateFlow<Boolean> hasReceiveSmsPermission;
    private final StateFlow<List<OtpHistoryEntity>> history;
    private final OtpHistoryRepository historyRepository;
    private final StateFlow<List<InboxOtpCandidate>> inboxScanResults;
    private final StateFlow<String> inputSender;
    private final StateFlow<String> inputSmsText;
    private final StateFlow<Boolean> isNotificationListenerEnabled;
    private final StateFlow<Boolean> isScanningInbox;
    private final StateFlow<OtpExtractionResult> lastExtraction;
    private final StateFlow<AppSettings> settings;
    private final SettingsRepository settingsRepository;
    private final StateFlow<String> snackbarMessage;

    /* compiled from: MainViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.ui.MainViewModel$addIgnoredKeyword$1", f = "MainViewModel.kt", i = {}, l = {374}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
    /* renamed from: com.example.ui.MainViewModel$addIgnoredKeyword$1, reason: invalid class name */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $keyword;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$keyword = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MainViewModel.this.new AnonymousClass1(this.$keyword, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    if (MainViewModel.this.settingsRepository.addIgnoredKeyword(this.$keyword, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure(obj);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: MainViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.ui.MainViewModel$addIgnoredSender$1", f = "MainViewModel.kt", i = {}, l = {366}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
    /* renamed from: com.example.ui.MainViewModel$addIgnoredSender$1, reason: invalid class name and case insensitive filesystem */
    static final class C04141 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $sender;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04141(String str, Continuation<? super C04141> continuation) {
            super(2, continuation);
            this.$sender = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MainViewModel.this.new C04141(this.$sender, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C04141) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    if (MainViewModel.this.settingsRepository.addIgnoredSender(this.$sender, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure(obj);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: MainViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.ui.MainViewModel$clearAllHistory$1", f = "MainViewModel.kt", i = {}, l = {323}, m = "invokeSuspend", n = {}, nl = {324}, s = {}, v = 2)
    /* renamed from: com.example.ui.MainViewModel$clearAllHistory$1, reason: invalid class name and case insensitive filesystem */
    static final class C04151 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C04151(Continuation<? super C04151> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MainViewModel.this.new C04151(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C04151) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    if (MainViewModel.this.historyRepository.clearAll(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure(obj);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            MainViewModel.this._snackbarMessage.setValue("تمام تاریخچه کدها پاک شد");
            return Unit.INSTANCE;
        }
    }

    /* compiled from: MainViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.ui.MainViewModel$deleteHistoryItem$1", f = "MainViewModel.kt", i = {}, l = {317}, m = "invokeSuspend", n = {}, nl = {318}, s = {}, v = 2)
    /* renamed from: com.example.ui.MainViewModel$deleteHistoryItem$1, reason: invalid class name and case insensitive filesystem */
    static final class C04161 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ long $id;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04161(long j, Continuation<? super C04161> continuation) {
            super(2, continuation);
            this.$id = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MainViewModel.this.new C04161(this.$id, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C04161) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    if (MainViewModel.this.historyRepository.deleteById(this.$id, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure(obj);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: MainViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.ui.MainViewModel$processSmsText$2", f = "MainViewModel.kt", i = {}, l = {219}, m = "invokeSuspend", n = {}, nl = {229}, s = {}, v = 2)
    /* renamed from: com.example.ui.MainViewModel$processSmsText$2, reason: invalid class name */
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $message;
        final /* synthetic */ OtpExtractionResult $result;
        final /* synthetic */ String $sender;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(OtpExtractionResult otpExtractionResult, String str, String str2, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$result = otpExtractionResult;
            this.$sender = str;
            this.$message = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MainViewModel.this.new AnonymousClass2(this.$result, this.$sender, this.$message, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    OtpHistoryRepository otpHistoryRepository = MainViewModel.this.historyRepository;
                    String normalizedCode = ((OtpExtractionResult.Success) this.$result).getNormalizedCode();
                    String originalCode = ((OtpExtractionResult.Success) this.$result).getOriginalCode();
                    String detectedService = ((OtpExtractionResult.Success) this.$result).getDetectedService();
                    if (detectedService == null && (detectedService = this.$sender) == null) {
                        detectedService = "پیامک";
                    }
                    this.label = 1;
                    if (otpHistoryRepository.saveOtp(new OtpHistoryEntity(0L, normalizedCode, originalCode, detectedService, ((OtpExtractionResult.Success) this.$result).getCategoryLabel(), ((OtpExtractionResult.Success) this.$result).getConfidence(), StringsKt.take(StringsKt.replace$default(StringsKt.trim((CharSequence) this.$message).toString(), '\n', ' ', false, 4, (Object) null), 120), 0L, 129, null), this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure(obj);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: MainViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.ui.MainViewModel$removeIgnoredKeyword$1", f = "MainViewModel.kt", i = {}, l = {378}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
    /* renamed from: com.example.ui.MainViewModel$removeIgnoredKeyword$1, reason: invalid class name and case insensitive filesystem */
    static final class C04171 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $keyword;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04171(String str, Continuation<? super C04171> continuation) {
            super(2, continuation);
            this.$keyword = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MainViewModel.this.new C04171(this.$keyword, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C04171) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    if (MainViewModel.this.settingsRepository.removeIgnoredKeyword(this.$keyword, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure(obj);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: MainViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.ui.MainViewModel$removeIgnoredSender$1", f = "MainViewModel.kt", i = {}, l = {370}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
    /* renamed from: com.example.ui.MainViewModel$removeIgnoredSender$1, reason: invalid class name and case insensitive filesystem */
    static final class C04181 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $sender;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04181(String str, Continuation<? super C04181> continuation) {
            super(2, continuation);
            this.$sender = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MainViewModel.this.new C04181(this.$sender, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C04181) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    if (MainViewModel.this.settingsRepository.removeIgnoredSender(this.$sender, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure(obj);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: MainViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.ui.MainViewModel$scanRecentSmsInbox$1", f = "MainViewModel.kt", i = {0}, l = {133}, m = "invokeSuspend", n = {"currentSettings"}, nl = {141}, s = {"L$0"}, v = 2)
    /* renamed from: com.example.ui.MainViewModel$scanRecentSmsInbox$1, reason: invalid class name and case insensitive filesystem */
    static final class C04191 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Application $context;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04191(Application application, Continuation<? super C04191> continuation) {
            super(2, continuation);
            this.$context = application;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MainViewModel.this.new C04191(this.$context, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C04191) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objWithContext;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    MainViewModel.this._isScanningInbox.setValue(Boxing.boxBoolean(true));
                    AppSettings value = MainViewModel.this.getSettings().getValue();
                    this.L$0 = SpillingKt.nullOutSpilledVariable(value);
                    this.label = 1;
                    objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new MainViewModel$scanRecentSmsInbox$1$found$1(this.$context, value, null), this);
                    if (objWithContext != coroutine_suspended) {
                        break;
                    } else {
                        return coroutine_suspended;
                    }
                case 1:
                    ResultKt.throwOnFailure(obj);
                    objWithContext = obj;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            List list = (List) objWithContext;
            MainViewModel.this._inboxScanResults.setValue(list);
            MainViewModel.this._isScanningInbox.setValue(Boxing.boxBoolean(false));
            boolean zIsEmpty = list.isEmpty();
            MainViewModel mainViewModel = MainViewModel.this;
            if (zIsEmpty) {
                mainViewModel._snackbarMessage.setValue("در ۲۰ پیامک اخیر صندوق ورودی کد تاییدی یافت نشد");
            } else {
                mainViewModel._snackbarMessage.setValue(OtpExtractor.INSTANCE.toPersianDigits(String.valueOf(list.size())) + " پیامک حاوی کد تایید پیدا شد");
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: MainViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.ui.MainViewModel$setAutoClearDelaySeconds$1", f = "MainViewModel.kt", i = {}, l = {350}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
    /* renamed from: com.example.ui.MainViewModel$setAutoClearDelaySeconds$1, reason: invalid class name and case insensitive filesystem */
    static final class C04201 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $seconds;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04201(int i, Continuation<? super C04201> continuation) {
            super(2, continuation);
            this.$seconds = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MainViewModel.this.new C04201(this.$seconds, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C04201) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    if (MainViewModel.this.settingsRepository.setAutoClearDelaySeconds(this.$seconds, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure(obj);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: MainViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.ui.MainViewModel$setAutoCopyFromNotificationListener$1", f = "MainViewModel.kt", i = {}, l = {342}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
    /* renamed from: com.example.ui.MainViewModel$setAutoCopyFromNotificationListener$1, reason: invalid class name and case insensitive filesystem */
    static final class C04211 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $enabled;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04211(boolean z, Continuation<? super C04211> continuation) {
            super(2, continuation);
            this.$enabled = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MainViewModel.this.new C04211(this.$enabled, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C04211) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    if (MainViewModel.this.settingsRepository.setAutoCopyFromNotificationListener(this.$enabled, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure(obj);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: MainViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.ui.MainViewModel$setAutoListenSms$1", f = "MainViewModel.kt", i = {}, l = {338}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
    /* renamed from: com.example.ui.MainViewModel$setAutoListenSms$1, reason: invalid class name and case insensitive filesystem */
    static final class C04221 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $enabled;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04221(boolean z, Continuation<? super C04221> continuation) {
            super(2, continuation);
            this.$enabled = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MainViewModel.this.new C04221(this.$enabled, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C04221) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    if (MainViewModel.this.settingsRepository.setAutoListenSms(this.$enabled, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure(obj);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: MainViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.ui.MainViewModel$setKeepOriginalDigits$1", f = "MainViewModel.kt", i = {}, l = {346}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
    /* renamed from: com.example.ui.MainViewModel$setKeepOriginalDigits$1, reason: invalid class name and case insensitive filesystem */
    static final class C04231 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $enabled;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04231(boolean z, Continuation<? super C04231> continuation) {
            super(2, continuation);
            this.$enabled = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MainViewModel.this.new C04231(this.$enabled, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C04231) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    if (MainViewModel.this.settingsRepository.setKeepOriginalDigits(this.$enabled, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure(obj);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: MainViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.ui.MainViewModel$setShowCopyToast$1", f = "MainViewModel.kt", i = {}, l = {358}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
    /* renamed from: com.example.ui.MainViewModel$setShowCopyToast$1, reason: invalid class name and case insensitive filesystem */
    static final class C04241 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $show;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04241(boolean z, Continuation<? super C04241> continuation) {
            super(2, continuation);
            this.$show = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MainViewModel.this.new C04241(this.$show, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C04241) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    if (MainViewModel.this.settingsRepository.setShowCopyToast(this.$show, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure(obj);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: MainViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.ui.MainViewModel$setShowHistoryLog$1", f = "MainViewModel.kt", i = {}, l = {362}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
    /* renamed from: com.example.ui.MainViewModel$setShowHistoryLog$1, reason: invalid class name and case insensitive filesystem */
    static final class C04251 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $show;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04251(boolean z, Continuation<? super C04251> continuation) {
            super(2, continuation);
            this.$show = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MainViewModel.this.new C04251(this.$show, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C04251) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    if (MainViewModel.this.settingsRepository.setShowHistoryLog(this.$show, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure(obj);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: MainViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.ui.MainViewModel$setSilentNotification$1", f = "MainViewModel.kt", i = {}, l = {354}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
    /* renamed from: com.example.ui.MainViewModel$setSilentNotification$1, reason: invalid class name and case insensitive filesystem */
    static final class C04261 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $silent;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04261(boolean z, Continuation<? super C04261> continuation) {
            super(2, continuation);
            this.$silent = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MainViewModel.this.new C04261(this.$silent, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C04261) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    if (MainViewModel.this.settingsRepository.setSilentNotification(this.$silent, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure(obj);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: MainViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.ui.MainViewModel$setThemeMode$1", f = "MainViewModel.kt", i = {}, l = {329}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
    /* renamed from: com.example.ui.MainViewModel$setThemeMode$1, reason: invalid class name and case insensitive filesystem */
    static final class C04271 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ AppThemeMode $mode;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04271(AppThemeMode appThemeMode, Continuation<? super C04271> continuation) {
            super(2, continuation);
            this.$mode = appThemeMode;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MainViewModel.this.new C04271(this.$mode, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C04271) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    if (MainViewModel.this.settingsRepository.setThemeMode(this.$mode, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure(obj);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: MainViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.ui.MainViewModel$startAutoClearCountdown$1", f = "MainViewModel.kt", i = {0}, l = {306}, m = "invokeSuspend", n = {"remaining"}, nl = {304}, s = {"I$0"}, v = 2)
    /* renamed from: com.example.ui.MainViewModel$startAutoClearCountdown$1, reason: invalid class name and case insensitive filesystem */
    static final class C04281 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $code;
        final /* synthetic */ int $delaySeconds;
        int I$0;
        int label;
        final /* synthetic */ MainViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04281(int i, MainViewModel mainViewModel, String str, Continuation<? super C04281> continuation) {
            super(2, continuation);
            this.$delaySeconds = i;
            this.this$0 = mainViewModel;
            this.$code = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C04281(this.$delaySeconds, this.this$0, this.$code, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C04281) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:13:0x0041  */
        /* JADX WARN: Removed duplicated region for block: B:9:0x0020  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x003b -> B:12:0x003e). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r6.label
                switch(r1) {
                    case 0: goto L18;
                    case 1: goto L11;
                    default: goto L9;
                }
            L9:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L11:
                int r1 = r6.I$0
                kotlin.ResultKt.throwOnFailure(r7)
                r2 = r6
                goto L3e
            L18:
                kotlin.ResultKt.throwOnFailure(r7)
                int r1 = r6.$delaySeconds
                r2 = r6
            L1e:
                if (r1 <= 0) goto L41
                com.example.ui.MainViewModel r3 = r2.this$0
                kotlinx.coroutines.flow.MutableStateFlow r3 = com.example.ui.MainViewModel.access$get_autoClearRemainingSec$p(r3)
                java.lang.Integer r4 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r1)
                r3.setValue(r4)
                r3 = r2
                kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
                r2.I$0 = r1
                r4 = 1
                r2.label = r4
                r4 = 1000(0x3e8, double:4.94E-321)
                java.lang.Object r3 = kotlinx.coroutines.DelayKt.delay(r4, r3)
                if (r3 != r0) goto L3e
                return r0
            L3e:
                int r1 = r1 + (-1)
                goto L1e
            L41:
                com.example.ui.MainViewModel r0 = r2.this$0
                kotlinx.coroutines.flow.MutableStateFlow r0 = com.example.ui.MainViewModel.access$get_autoClearRemainingSec$p(r0)
                r1 = 0
                r0.setValue(r1)
                com.example.ui.MainViewModel r0 = r2.this$0
                kotlinx.coroutines.flow.MutableStateFlow r0 = com.example.ui.MainViewModel.access$get_activeCopiedCode$p(r0)
                java.lang.Object r0 = r0.getValue()
                java.lang.String r3 = r2.$code
                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r3)
                if (r0 == 0) goto L66
                com.example.ui.MainViewModel r0 = r2.this$0
                kotlinx.coroutines.flow.MutableStateFlow r0 = com.example.ui.MainViewModel.access$get_activeCopiedCode$p(r0)
                r0.setValue(r1)
            L66:
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.example.ui.MainViewModel.C04281.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.settingsRepository = new SettingsRepository(application);
        this.historyRepository = new OtpHistoryRepository(AppDatabase.INSTANCE.getInstance(application).otpHistoryDao());
        this.settings = FlowKt.stateIn(this.settingsRepository.getSettingsFlow(), ViewModelKt.getViewModelScope(this), SharingStarted.Companion.WhileSubscribed$default(SharingStarted.INSTANCE, CoroutineLiveDataKt.DEFAULT_TIMEOUT, 0L, 2, null), new AppSettings(null, false, false, false, 0, false, false, false, null, null, 1023, null));
        this.history = FlowKt.stateIn(this.historyRepository.getRecentHistory(), ViewModelKt.getViewModelScope(this), SharingStarted.Companion.WhileSubscribed$default(SharingStarted.INSTANCE, CoroutineLiveDataKt.DEFAULT_TIMEOUT, 0L, 2, null), CollectionsKt.emptyList());
        this._inputSmsText = StateFlowKt.MutableStateFlow("");
        this.inputSmsText = FlowKt.asStateFlow(this._inputSmsText);
        this._inputSender = StateFlowKt.MutableStateFlow("");
        this.inputSender = FlowKt.asStateFlow(this._inputSender);
        this._lastExtraction = StateFlowKt.MutableStateFlow(null);
        this.lastExtraction = FlowKt.asStateFlow(this._lastExtraction);
        this._activeCopiedCode = StateFlowKt.MutableStateFlow(null);
        this.activeCopiedCode = FlowKt.asStateFlow(this._activeCopiedCode);
        this._autoClearRemainingSec = StateFlowKt.MutableStateFlow(null);
        this.autoClearRemainingSec = FlowKt.asStateFlow(this._autoClearRemainingSec);
        this._snackbarMessage = StateFlowKt.MutableStateFlow(null);
        this.snackbarMessage = FlowKt.asStateFlow(this._snackbarMessage);
        this._hasNotificationPermission = StateFlowKt.MutableStateFlow(Boolean.valueOf(ClipboardAndNotificationHelper.INSTANCE.hasNotificationPermission(application)));
        this.hasNotificationPermission = FlowKt.asStateFlow(this._hasNotificationPermission);
        this._hasReceiveSmsPermission = StateFlowKt.MutableStateFlow(Boolean.valueOf(SmsInboxReader.INSTANCE.hasReceiveSmsPermission(application)));
        this.hasReceiveSmsPermission = FlowKt.asStateFlow(this._hasReceiveSmsPermission);
        this._hasReadSmsPermission = StateFlowKt.MutableStateFlow(Boolean.valueOf(SmsInboxReader.INSTANCE.hasReadSmsPermission(application)));
        this.hasReadSmsPermission = FlowKt.asStateFlow(this._hasReadSmsPermission);
        this._isNotificationListenerEnabled = StateFlowKt.MutableStateFlow(Boolean.valueOf(OtpNotificationListenerService.INSTANCE.isEnabled(application)));
        this.isNotificationListenerEnabled = FlowKt.asStateFlow(this._isNotificationListenerEnabled);
        this._inboxScanResults = StateFlowKt.MutableStateFlow(CollectionsKt.emptyList());
        this.inboxScanResults = FlowKt.asStateFlow(this._inboxScanResults);
        this._isScanningInbox = StateFlowKt.MutableStateFlow(false);
        this.isScanningInbox = FlowKt.asStateFlow(this._isScanningInbox);
    }

    private final void copyCodeInternal(String code, AppSettings currentSettings) {
        ClipboardAndNotificationHelper.INSTANCE.copyToClipboard(getApplication(), code, currentSettings.getShowCopyToast(), currentSettings.getAutoClearDelaySeconds());
        this._activeCopiedCode.setValue(code);
        this._snackbarMessage.setValue("کد " + code + " در حافظه موقت کپی شد");
        startAutoClearCountdown(code, currentSettings.getAutoClearDelaySeconds());
    }

    public static /* synthetic */ void processSmsText$default(MainViewModel mainViewModel, String str, String str2, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = mainViewModel._inputSmsText.getValue();
        }
        if ((i & 2) != 0) {
            String value = mainViewModel._inputSender.getValue();
            if (StringsKt.isBlank(value)) {
                value = null;
            }
            str2 = value;
        }
        if ((i & 4) != 0) {
            z = true;
        }
        if ((i & 8) != 0) {
            z2 = true;
        }
        mainViewModel.processSmsText(str, str2, z, z2);
    }

    private final void startAutoClearCountdown(String code, int delaySeconds) {
        Job job = this.countdownJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        if (delaySeconds <= 0) {
            this._autoClearRemainingSec.setValue(null);
        } else {
            this.countdownJob = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C04281(delaySeconds, this, code, null), 3, null);
        }
    }

    public final void addIgnoredKeyword(String keyword) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AnonymousClass1(keyword, null), 3, null);
    }

    public final void addIgnoredSender(String sender) {
        Intrinsics.checkNotNullParameter(sender, "sender");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C04141(sender, null), 3, null);
    }

    public final void clearAllHistory() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C04151(null), 3, null);
    }

    public final void clearClipboardNow() {
        Job job = this.countdownJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this._autoClearRemainingSec.setValue(null);
        ClipboardAndNotificationHelper.INSTANCE.clearClipboardIfMatches(getApplication(), null, this.settings.getValue().getShowCopyToast());
        this._activeCopiedCode.setValue(null);
        this._snackbarMessage.setValue("حافظه موقت پاک\u200cسازی شد");
    }

    public final void clearInputs() {
        this._inputSmsText.setValue("");
        this._inputSender.setValue("");
        this._lastExtraction.setValue(null);
    }

    public final void consumeSnackbarMessage() {
        this._snackbarMessage.setValue(null);
    }

    public final void copyCodeManually(String code) {
        Intrinsics.checkNotNullParameter(code, "code");
        copyCodeInternal(code, this.settings.getValue());
    }

    public final void copyHistoryItem(OtpHistoryEntity item) {
        Intrinsics.checkNotNullParameter(item, "item");
        AppSettings value = this.settings.getValue();
        copyCodeInternal(value.getKeepOriginalDigits() ? item.getOriginalCode() : item.getNormalizedCode(), value);
    }

    public final void copyInboxCandidate(InboxOtpCandidate candidate) {
        Intrinsics.checkNotNullParameter(candidate, "candidate");
        AppSettings value = this.settings.getValue();
        String strCodeForClipboard = candidate.getExtraction().codeForClipboard(value.getKeepOriginalDigits());
        this._inputSender.setValue(candidate.getSender());
        this._inputSmsText.setValue(candidate.getBody());
        this._lastExtraction.setValue(candidate.getExtraction());
        copyCodeInternal(strCodeForClipboard, value);
    }

    public final void deleteHistoryItem(long id) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C04161(id, null), 3, null);
    }

    public final void extractFromClipboard() {
        String clipboardText = ClipboardAndNotificationHelper.INSTANCE.readClipboardText(getApplication());
        String str = clipboardText;
        if (str == null || StringsKt.isBlank(str)) {
            this._snackbarMessage.setValue("حافظه موقت خالی است یا متنی در آن وجود ندارد");
            return;
        }
        this._inputSmsText.setValue(clipboardText);
        String value = this._inputSender.getValue();
        if (StringsKt.isBlank(value)) {
            value = null;
        }
        processSmsText(clipboardText, value, true, true);
    }

    public final StateFlow<String> getActiveCopiedCode() {
        return this.activeCopiedCode;
    }

    public final StateFlow<Integer> getAutoClearRemainingSec() {
        return this.autoClearRemainingSec;
    }

    public final StateFlow<Boolean> getHasNotificationPermission() {
        return this.hasNotificationPermission;
    }

    public final StateFlow<Boolean> getHasReadSmsPermission() {
        return this.hasReadSmsPermission;
    }

    public final StateFlow<Boolean> getHasReceiveSmsPermission() {
        return this.hasReceiveSmsPermission;
    }

    public final StateFlow<List<OtpHistoryEntity>> getHistory() {
        return this.history;
    }

    public final StateFlow<List<InboxOtpCandidate>> getInboxScanResults() {
        return this.inboxScanResults;
    }

    public final StateFlow<String> getInputSender() {
        return this.inputSender;
    }

    public final StateFlow<String> getInputSmsText() {
        return this.inputSmsText;
    }

    public final StateFlow<OtpExtractionResult> getLastExtraction() {
        return this.lastExtraction;
    }

    public final StateFlow<AppSettings> getSettings() {
        return this.settings;
    }

    public final StateFlow<String> getSnackbarMessage() {
        return this.snackbarMessage;
    }

    public final StateFlow<Boolean> isNotificationListenerEnabled() {
        return this.isNotificationListenerEnabled;
    }

    public final StateFlow<Boolean> isScanningInbox() {
        return this.isScanningInbox;
    }

    public final void postNotificationForCurrentResult() {
        OtpExtractionResult value = this._lastExtraction.getValue();
        OtpExtractionResult.Success success = value instanceof OtpExtractionResult.Success ? (OtpExtractionResult.Success) value : null;
        if (success == null) {
            return;
        }
        AppSettings value2 = this.settings.getValue();
        String strCodeForClipboard = success.codeForClipboard(value2.getKeepOriginalDigits());
        if (!ClipboardAndNotificationHelper.INSTANCE.hasNotificationPermission(getApplication())) {
            this._snackbarMessage.setValue("برای نمایش اعلان ابتدا مجوز اعلان را فعال کنید");
        } else {
            ClipboardAndNotificationHelper.INSTANCE.postOtpNotification(getApplication(), strCodeForClipboard, success.getDetectedService(), success.getCategoryLabel(), value2.getSilentNotification());
            this._snackbarMessage.setValue("اعلان کد ارسال شد");
        }
    }

    public final void processIncomingExternalText(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        if (StringsKt.isBlank(text)) {
            return;
        }
        this._inputSmsText.setValue(text);
        processSmsText(text, null, true, true);
    }

    public final void processSmsText(String message, String sender, boolean autoCopy, boolean postNotification) {
        Intrinsics.checkNotNullParameter(message, "message");
        AppSettings value = this.settings.getValue();
        OtpExtractionResult otpExtractionResultExtract = OtpExtractor.INSTANCE.extract(message, sender, value.getIgnoredSenders(), value.getIgnoredKeywords());
        this._lastExtraction.setValue(otpExtractionResultExtract);
        if (otpExtractionResultExtract instanceof OtpExtractionResult.Success) {
            String strCodeForClipboard = ((OtpExtractionResult.Success) otpExtractionResultExtract).codeForClipboard(value.getKeepOriginalDigits());
            if (autoCopy) {
                copyCodeInternal(strCodeForClipboard, value);
            }
            if (postNotification) {
                ClipboardAndNotificationHelper.INSTANCE.postOtpNotification(getApplication(), strCodeForClipboard, ((OtpExtractionResult.Success) otpExtractionResultExtract).getDetectedService(), ((OtpExtractionResult.Success) otpExtractionResultExtract).getCategoryLabel(), value.getSilentNotification());
            }
            if (value.getShowHistoryLog()) {
                BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AnonymousClass2(otpExtractionResultExtract, sender, message, null), 3, null);
                return;
            }
            return;
        }
        if (otpExtractionResultExtract instanceof OtpExtractionResult.Ignored) {
            this._snackbarMessage.setValue("پیامک نادیده گرفته شد (" + ((OtpExtractionResult.Ignored) otpExtractionResultExtract).getReason() + ")");
        } else {
            if (!Intrinsics.areEqual(otpExtractionResultExtract, OtpExtractionResult.NotFound.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            this._snackbarMessage.setValue("کد تایید معتبری در متن پیدا نشد");
        }
    }

    public final void refreshPermissions() {
        Application application = getApplication();
        this._hasNotificationPermission.setValue(Boolean.valueOf(ClipboardAndNotificationHelper.INSTANCE.hasNotificationPermission(application)));
        this._hasReceiveSmsPermission.setValue(Boolean.valueOf(SmsInboxReader.INSTANCE.hasReceiveSmsPermission(application)));
        this._hasReadSmsPermission.setValue(Boolean.valueOf(SmsInboxReader.INSTANCE.hasReadSmsPermission(application)));
        this._isNotificationListenerEnabled.setValue(Boolean.valueOf(OtpNotificationListenerService.INSTANCE.isEnabled(application)));
    }

    public final void removeIgnoredKeyword(String keyword) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C04171(keyword, null), 3, null);
    }

    public final void removeIgnoredSender(String sender) {
        Intrinsics.checkNotNullParameter(sender, "sender");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C04181(sender, null), 3, null);
    }

    public final void scanRecentSmsInbox() {
        Application application = getApplication();
        if (SmsInboxReader.INSTANCE.hasReadSmsPermission(application)) {
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C04191(application, null), 3, null);
        } else {
            this._snackbarMessage.setValue("برای اسکن پیامک\u200cها مجوز خواندن پیامک را تأیید کنید");
        }
    }

    public final void setAutoClearDelaySeconds(int seconds) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C04201(seconds, null), 3, null);
    }

    public final void setAutoCopyFromNotificationListener(boolean enabled) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C04211(enabled, null), 3, null);
    }

    public final void setAutoListenSms(boolean enabled) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C04221(enabled, null), 3, null);
    }

    public final void setKeepOriginalDigits(boolean enabled) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C04231(enabled, null), 3, null);
    }

    public final void setShowCopyToast(boolean show) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C04241(show, null), 3, null);
    }

    public final void setShowHistoryLog(boolean show) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C04251(show, null), 3, null);
    }

    public final void setSilentNotification(boolean silent) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C04261(silent, null), 3, null);
    }

    public final void setThemeMode(AppThemeMode mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C04271(mode, null), 3, null);
    }

    public final void toggleDayNightMode(boolean currentlyDark) {
        setThemeMode(currentlyDark ? AppThemeMode.LIGHT : AppThemeMode.DARK);
    }

    public final void updateSender(String sender) {
        Intrinsics.checkNotNullParameter(sender, "sender");
        this._inputSender.setValue(sender);
    }

    public final void updateSmsText(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this._inputSmsText.setValue(text);
    }
}
