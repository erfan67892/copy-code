package com.example.system;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.provider.Telephony;
import android.telephony.SmsMessage;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.core.view.MotionEventCompat;
import com.example.data.settings.AppSettings;
import com.example.domain.otp.OtpExtractionResult;
import com.example.ui.CopyOtpAppKt;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* compiled from: SmsOtpReceiver.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016Ê\u0001\f\b\u000b\u0012\b\b\f\u0012\u0004\b\u0003\u0010\u0000¨\u0006\n"}, d2 = {"Lcom/example/system/SmsOtpReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "onReceive", "", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
/* loaded from: classes6.dex */
public final class SmsOtpReceiver extends BroadcastReceiver {
    public static final int $stable = 8;

    /* compiled from: SmsOtpReceiver.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.system.SmsOtpReceiver$onReceive$2", f = "SmsOtpReceiver.kt", i = {1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2}, l = {MotionEventCompat.AXIS_GENERIC_12, 66, 78}, m = "invokeSuspend", n = {CopyOtpAppKt.ROUTE_SETTINGS, "historyRepo", "sender", "bodyBuilder", "fullBody", "result", "codeToCopy", CopyOtpAppKt.ROUTE_SETTINGS, "historyRepo", "sender", "bodyBuilder", "fullBody", "result", "codeToCopy"}, nl = {44, 78, 101}, s = {"L$0", "L$1", "L$3", "L$4", "L$5", "L$6", "L$7", "L$0", "L$1", "L$3", "L$4", "L$5", "L$6", "L$7"}, v = 2)
    /* renamed from: com.example.system.SmsOtpReceiver$onReceive$2, reason: invalid class name */
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ LinkedHashMap<String, StringBuilder> $groupedBodies;
        final /* synthetic */ BroadcastReceiver.PendingResult $pendingResult;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        int label;

        /* compiled from: SmsOtpReceiver.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
        @DebugMetadata(c = "com.example.system.SmsOtpReceiver$onReceive$2$1", f = "SmsOtpReceiver.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
        /* renamed from: com.example.system.SmsOtpReceiver$onReceive$2$1, reason: invalid class name */
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ String $codeToCopy;
            final /* synthetic */ Context $context;
            final /* synthetic */ OtpExtractionResult $result;
            final /* synthetic */ String $sender;
            final /* synthetic */ AppSettings $settings;
            private /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(Context context, String str, OtpExtractionResult otpExtractionResult, String str2, AppSettings appSettings, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$context = context;
                this.$codeToCopy = str;
                this.$result = otpExtractionResult;
                this.$sender = str2;
                this.$settings = appSettings;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$context, this.$codeToCopy, this.$result, this.$sender, this.$settings, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        Context context = this.$context;
                        String str = this.$codeToCopy;
                        AppSettings appSettings = this.$settings;
                        try {
                            Result.Companion companion = Result.INSTANCE;
                            new CopyRunnable(context, str, appSettings.getShowCopyToast(), appSettings.getAutoClearDelaySeconds()).run();
                            Result.m8664constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th) {
                            Result.Companion companion2 = Result.INSTANCE;
                            Result.m8664constructorimpl(ResultKt.createFailure(th));
                        }
                        ClipboardAndNotificationHelper clipboardAndNotificationHelper = ClipboardAndNotificationHelper.INSTANCE;
                        Context context2 = this.$context;
                        String str2 = this.$codeToCopy;
                        String detectedService = ((OtpExtractionResult.Success) this.$result).getDetectedService();
                        if (detectedService == null) {
                            detectedService = this.$sender;
                        }
                        clipboardAndNotificationHelper.postOtpNotification(context2, str2, detectedService, ((OtpExtractionResult.Success) this.$result).getCategoryLabel(), this.$settings.getSilentNotification());
                        return Unit.INSTANCE;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Context context, LinkedHashMap<String, StringBuilder> linkedHashMap, BroadcastReceiver.PendingResult pendingResult, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$groupedBodies = linkedHashMap;
            this.$pendingResult = pendingResult;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$context, this.$groupedBodies, this.$pendingResult, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:21:0x0098 A[Catch: all -> 0x006f, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x006f, blocks: (B:7:0x0034, B:10:0x005e, B:11:0x0069, B:21:0x0098), top: B:64:0x0009 }] */
        /* JADX WARN: Removed duplicated region for block: B:24:0x00a0 A[Catch: all -> 0x0224, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0224, blocks: (B:19:0x0090, B:24:0x00a0, B:16:0x0079), top: B:60:0x0079 }] */
        /* JADX WARN: Removed duplicated region for block: B:28:0x00c9 A[Catch: all -> 0x0216, TryCatch #1 {all -> 0x0216, blocks: (B:26:0x00c3, B:28:0x00c9, B:33:0x00ff, B:35:0x0113, B:37:0x0131, B:41:0x014f, B:46:0x01c3), top: B:62:0x00c3 }] */
        /* JADX WARN: Removed duplicated region for block: B:48:0x0208 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:49:0x0209  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:49:0x0209 -> B:50:0x0211). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r28) throws java.lang.Throwable {
            /*
                Method dump skipped, instructions count: 570
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.example.system.SmsOtpReceiver.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Object sb;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (Intrinsics.areEqual(intent.getAction(), "android.provider.Telephony.SMS_RECEIVED")) {
            SmsMessage[] messagesFromIntent = Telephony.Sms.Intents.getMessagesFromIntent(intent);
            boolean z = true;
            if (messagesFromIntent != null) {
                if (!(messagesFromIntent.length == 0)) {
                    z = false;
                }
            }
            if (z) {
                return;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (SmsMessage smsMessage : messagesFromIntent) {
                String displayOriginatingAddress = smsMessage.getDisplayOriginatingAddress();
                if (displayOriginatingAddress == null && (displayOriginatingAddress = smsMessage.getOriginatingAddress()) == null) {
                    displayOriginatingAddress = "SMS";
                }
                String displayMessageBody = smsMessage.getDisplayMessageBody();
                if (displayMessageBody == null && (displayMessageBody = smsMessage.getMessageBody()) == null) {
                    displayMessageBody = "";
                }
                LinkedHashMap linkedHashMap2 = linkedHashMap;
                String str = displayOriginatingAddress;
                Object obj = linkedHashMap2.get(str);
                if (obj == null) {
                    sb = new StringBuilder();
                    linkedHashMap2.put(str, sb);
                } else {
                    sb = obj;
                }
                ((StringBuilder) sb).append(displayMessageBody);
            }
            BroadcastReceiver.PendingResult pendingResultGoAsync = goAsync();
            CoroutineScope CoroutineScope = CoroutineScopeKt.CoroutineScope(Dispatchers.getIO());
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                context = applicationContext;
            }
            BuildersKt__Builders_commonKt.launch$default(CoroutineScope, null, null, new AnonymousClass2(context, linkedHashMap, pendingResultGoAsync, null), 3, null);
        }
    }
}
