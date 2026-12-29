package com.example.system;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* compiled from: ClipboardCopyActivity.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0014J\u0010\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0005H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000Ê\u0001\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\u0003\u0010\u0000¨\u0006\r"}, d2 = {"Lcom/example/system/ClipboardCopyActivity;", "Landroid/app/Activity;", "<init>", "()V", "handled", "", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onWindowFocusChanged", "hasFocus", "Companion", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
/* loaded from: classes6.dex */
public final class ClipboardCopyActivity extends Activity {
    public static final String EXTRA_DISMISS_NOTIFICATION = "extra_dismiss_notification";
    private boolean handled;
    public static final int $stable = 8;

    /* compiled from: ClipboardCopyActivity.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.system.ClipboardCopyActivity$onWindowFocusChanged$1", f = "ClipboardCopyActivity.kt", i = {}, l = {39}, m = "invokeSuspend", n = {}, nl = {40}, s = {}, v = 2)
    /* renamed from: com.example.system.ClipboardCopyActivity$onWindowFocusChanged$1, reason: invalid class name */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $code;
        final /* synthetic */ boolean $dismissNotification;
        int label;
        final /* synthetic */ ClipboardCopyActivity this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(String str, ClipboardCopyActivity clipboardCopyActivity, boolean z, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$code = str;
            this.this$0 = clipboardCopyActivity;
            this.$dismissNotification = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$code, this.this$0, this.$dismissNotification, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:19:0x0066 A[Catch: all -> 0x0019, TRY_LEAVE, TryCatch #0 {all -> 0x0019, blocks: (B:6:0x0014, B:16:0x0048, B:17:0x0062, B:19:0x0066, B:11:0x001f, B:13:0x0029), top: B:24:0x0009 }] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r7.label
                java.lang.String r2 = "getApplicationContext(...)"
                r3 = 0
                switch(r1) {
                    case 0: goto L1b;
                    case 1: goto L14;
                    default: goto Lc;
                }
            Lc:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L14:
                kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Throwable -> L19
                r1 = r8
                goto L48
            L19:
                r0 = move-exception
                goto L83
            L1b:
                kotlin.ResultKt.throwOnFailure(r8)
                java.lang.String r1 = r7.$code     // Catch: java.lang.Throwable -> L19
                java.lang.CharSequence r1 = (java.lang.CharSequence) r1     // Catch: java.lang.Throwable -> L19
                boolean r1 = kotlin.text.StringsKt.isBlank(r1)     // Catch: java.lang.Throwable -> L19
                if (r1 != 0) goto L62
                com.example.data.settings.SettingsRepository r1 = new com.example.data.settings.SettingsRepository     // Catch: java.lang.Throwable -> L19
                com.example.system.ClipboardCopyActivity r4 = r7.this$0     // Catch: java.lang.Throwable -> L19
                android.content.Context r4 = r4.getApplicationContext()     // Catch: java.lang.Throwable -> L19
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r2)     // Catch: java.lang.Throwable -> L19
                r1.<init>(r4)     // Catch: java.lang.Throwable -> L19
                kotlinx.coroutines.flow.Flow r1 = r1.getSettingsFlow()     // Catch: java.lang.Throwable -> L19
                r4 = r7
                kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4     // Catch: java.lang.Throwable -> L19
                r5 = 1
                r7.label = r5     // Catch: java.lang.Throwable -> L19
                java.lang.Object r1 = kotlinx.coroutines.flow.FlowKt.first(r1, r4)     // Catch: java.lang.Throwable -> L19
                if (r1 != r0) goto L48
                return r0
            L48:
                com.example.data.settings.AppSettings r1 = (com.example.data.settings.AppSettings) r1     // Catch: java.lang.Throwable -> L19
                com.example.system.ClipboardAndNotificationHelper r0 = com.example.system.ClipboardAndNotificationHelper.INSTANCE     // Catch: java.lang.Throwable -> L19
                com.example.system.ClipboardCopyActivity r4 = r7.this$0     // Catch: java.lang.Throwable -> L19
                android.content.Context r4 = r4.getApplicationContext()     // Catch: java.lang.Throwable -> L19
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r2)     // Catch: java.lang.Throwable -> L19
                java.lang.String r2 = r7.$code     // Catch: java.lang.Throwable -> L19
                boolean r5 = r1.getShowCopyToast()     // Catch: java.lang.Throwable -> L19
                int r6 = r1.getAutoClearDelaySeconds()     // Catch: java.lang.Throwable -> L19
                r0.copyToClipboard(r4, r2, r5, r6)     // Catch: java.lang.Throwable -> L19
            L62:
                boolean r0 = r7.$dismissNotification     // Catch: java.lang.Throwable -> L19
                if (r0 == 0) goto L75
                com.example.system.ClipboardCopyActivity r0 = r7.this$0     // Catch: java.lang.Throwable -> L19
                android.content.Context r0 = r0.getApplicationContext()     // Catch: java.lang.Throwable -> L19
                androidx.core.app.NotificationManagerCompat r0 = androidx.core.app.NotificationManagerCompat.from(r0)     // Catch: java.lang.Throwable -> L19
                r1 = 1042(0x412, float:1.46E-42)
                r0.cancel(r1)     // Catch: java.lang.Throwable -> L19
            L75:
                com.example.system.ClipboardCopyActivity r0 = r7.this$0
                r0.finish()
                com.example.system.ClipboardCopyActivity r0 = r7.this$0
                r0.overridePendingTransition(r3, r3)
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            L83:
                com.example.system.ClipboardCopyActivity r1 = r7.this$0
                r1.finish()
                com.example.system.ClipboardCopyActivity r1 = r7.this$0
                r1.overridePendingTransition(r3, r3)
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.example.system.ClipboardCopyActivity.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Intent intent = getIntent();
        String stringExtra = intent != null ? intent.getStringExtra(OtpActionReceiver.EXTRA_CODE) : null;
        if (stringExtra == null || StringsKt.isBlank(stringExtra)) {
            finish();
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean hasFocus) {
        super.onWindowFocusChanged(hasFocus);
        if (!hasFocus || this.handled) {
            return;
        }
        this.handled = true;
        Intent intent = getIntent();
        String stringExtra = intent != null ? intent.getStringExtra(OtpActionReceiver.EXTRA_CODE) : null;
        if (stringExtra == null) {
            stringExtra = "";
        }
        try {
            if (stringExtra.length() > 0) {
                ClipboardAndNotificationHelper clipboardAndNotificationHelper = ClipboardAndNotificationHelper.INSTANCE;
                Context applicationContext = getApplicationContext();
                if (applicationContext == null) {
                    applicationContext = this;
                }
                clipboardAndNotificationHelper.copyToClipboard(applicationContext, stringExtra, false, 60);
            }
        } catch (Throwable th) {
        }
        Intent intent2 = getIntent();
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain().getImmediate()), null, null, new AnonymousClass1(stringExtra, this, intent2 != null ? intent2.getBooleanExtra(EXTRA_DISMISS_NOTIFICATION, false) : false, null), 3, null);
    }
}
