package com.example.system;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.core.app.NotificationManagerCompat;
import com.example.data.settings.AppSettings;
import com.example.data.settings.SettingsRepository;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: OtpActionReceiver.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016Ê\u0001\f\b\f\u0012\b\b\r\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u000b"}, d2 = {"Lcom/example/system/OtpActionReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "onReceive", "", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "Companion", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
/* loaded from: classes6.dex */
public final class OtpActionReceiver extends BroadcastReceiver {
    public static final String ACTION_AUTO_CLEAR_CLIPBOARD = "com.example.action.AUTO_CLEAR_CLIPBOARD";
    public static final String ACTION_COPY_AND_DISMISS = "com.example.action.COPY_AND_DISMISS";
    public static final String ACTION_COPY_CODE = "com.example.action.COPY_CODE";
    public static final String EXTRA_CODE = "extra_otp_code";
    public static final int $stable = 8;

    /* compiled from: OtpActionReceiver.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.system.OtpActionReceiver$onReceive$1", f = "OtpActionReceiver.kt", i = {}, l = {22}, m = "invokeSuspend", n = {}, nl = {23}, s = {}, v = 2)
    /* renamed from: com.example.system.OtpActionReceiver$onReceive$1, reason: invalid class name */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $action;
        final /* synthetic */ String $code;
        final /* synthetic */ Context $context;
        final /* synthetic */ BroadcastReceiver.PendingResult $pendingResult;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Context context, String str, String str2, BroadcastReceiver.PendingResult pendingResult, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$action = str;
            this.$code = str2;
            this.$pendingResult = pendingResult;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$context, this.$action, this.$code, this.$pendingResult, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objFirst;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            boolean z = true;
            try {
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        this.label = 1;
                        objFirst = FlowKt.first(new SettingsRepository(this.$context).getSettingsFlow(), this);
                        if (objFirst == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        break;
                    case 1:
                        ResultKt.throwOnFailure(obj);
                        objFirst = obj;
                        break;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AppSettings appSettings = (AppSettings) objFirst;
                String str = this.$action;
                switch (str.hashCode()) {
                    case -1506774117:
                        if (!str.equals(OtpActionReceiver.ACTION_AUTO_CLEAR_CLIPBOARD)) {
                            break;
                        } else {
                            ClipboardAndNotificationHelper.INSTANCE.clearClipboardIfMatches(this.$context, this.$code, appSettings.getShowCopyToast());
                            break;
                        }
                    case -787805552:
                        if (!str.equals(OtpActionReceiver.ACTION_COPY_CODE)) {
                            break;
                        } else {
                            String str2 = this.$code;
                            if (str2 != null && !StringsKt.isBlank(str2)) {
                                z = false;
                            }
                            if (!z) {
                                ClipboardAndNotificationHelper.INSTANCE.copyToClipboard(this.$context, this.$code, appSettings.getShowCopyToast(), appSettings.getAutoClearDelaySeconds());
                                break;
                            }
                        }
                        break;
                    case 876210655:
                        if (!str.equals(OtpActionReceiver.ACTION_COPY_AND_DISMISS)) {
                            break;
                        } else {
                            String str3 = this.$code;
                            if (str3 != null && !StringsKt.isBlank(str3)) {
                                z = false;
                            }
                            if (!z) {
                                ClipboardAndNotificationHelper.INSTANCE.copyToClipboard(this.$context, this.$code, appSettings.getShowCopyToast(), appSettings.getAutoClearDelaySeconds());
                            }
                            NotificationManagerCompat.from(this.$context).cancel(ClipboardAndNotificationHelper.NOTIFICATION_ID_OTP);
                            break;
                        }
                        break;
                }
                this.$pendingResult.finish();
                return Unit.INSTANCE;
            } catch (Throwable th) {
                this.$pendingResult.finish();
                throw th;
            }
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        String action = intent.getAction();
        if (action == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain().getImmediate()), null, null, new AnonymousClass1(context, action, intent.getStringExtra(EXTRA_CODE), goAsync(), null), 3, null);
    }
}
