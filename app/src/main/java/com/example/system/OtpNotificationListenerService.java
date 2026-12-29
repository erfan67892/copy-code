package com.example.system;

import android.app.Notification;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.provider.Settings;
import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;
import androidx.compose.runtime.composer.linkbuffer.GroupFlagsKt;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.core.app.NotificationCompat;
import androidx.core.view.MotionEventCompat;
import com.example.data.settings.AppSettings;
import com.example.domain.otp.OtpExtractionResult;
import com.example.ui.CopyOtpAppKt;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* compiled from: OtpNotificationListenerService.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016J\b\u0010\n\u001a\u00020\u0007H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0000¨\u0006\f"}, d2 = {"Lcom/example/system/OtpNotificationListenerService;", "Landroid/service/notification/NotificationListenerService;", "<init>", "()V", "serviceScope", "Lkotlinx/coroutines/CoroutineScope;", "onNotificationPosted", "", "sbn", "Landroid/service/notification/StatusBarNotification;", "onDestroy", "Companion", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
/* loaded from: classes6.dex */
public final class OtpNotificationListenerService extends NotificationListenerService {
    private final CoroutineScope serviceScope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getIO()));

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: OtpNotificationListenerService.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\n"}, d2 = {"Lcom/example/system/OtpNotificationListenerService$Companion;", "", "<init>", "()V", "isEnabled", "", "context", "Landroid/content/Context;", "openSettings", "", "app"}, k = 1, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean isEnabled(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            String string = Settings.Secure.getString(context.getContentResolver(), "enabled_notification_listeners");
            if (string == null) {
                return false;
            }
            ComponentName componentName = new ComponentName(context, (Class<?>) OtpNotificationListenerService.class);
            List listSplit$default = StringsKt.split$default((CharSequence) string, new char[]{':'}, false, 0, 6, (Object) null);
            if ((listSplit$default instanceof Collection) && listSplit$default.isEmpty()) {
                return false;
            }
            Iterator it = listSplit$default.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(ComponentName.unflattenFromString((String) it.next()), componentName)) {
                    return true;
                }
            }
            return false;
        }

        public final void openSettings(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent("android.settings.ACTION_NOTIFICATION_LISTENER_SETTINGS");
            intent.addFlags(GroupFlagsKt.IsMovableContentFlag);
            context.startActivity(intent);
        }
    }

    /* compiled from: OtpNotificationListenerService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.system.OtpNotificationListenerService$onNotificationPosted$1", f = "OtpNotificationListenerService.kt", i = {1, 1, 1, 2, 2, 2}, l = {MotionEventCompat.AXIS_GENERIC_16, 68, 80}, m = "invokeSuspend", n = {CopyOtpAppKt.ROUTE_SETTINGS, "result", "codeToCopy", CopyOtpAppKt.ROUTE_SETTINGS, "result", "codeToCopy"}, nl = {AndroidUiModes.UI_MODE_NIGHT_MASK, 80, 98}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2"}, v = 2)
    /* renamed from: com.example.system.OtpNotificationListenerService$onNotificationPosted$1, reason: invalid class name */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $combinedBody;
        final /* synthetic */ StatusBarNotification $sbn;
        final /* synthetic */ String $title;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* compiled from: OtpNotificationListenerService.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
        @DebugMetadata(c = "com.example.system.OtpNotificationListenerService$onNotificationPosted$1$2", f = "OtpNotificationListenerService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
        /* renamed from: com.example.system.OtpNotificationListenerService$onNotificationPosted$1$2, reason: invalid class name */
        static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ String $codeToCopy;
            final /* synthetic */ OtpExtractionResult $result;
            final /* synthetic */ AppSettings $settings;
            final /* synthetic */ String $title;
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ OtpNotificationListenerService this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass2(OtpNotificationListenerService otpNotificationListenerService, String str, OtpExtractionResult otpExtractionResult, String str2, AppSettings appSettings, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.this$0 = otpNotificationListenerService;
                this.$codeToCopy = str;
                this.$result = otpExtractionResult;
                this.$title = str2;
                this.$settings = appSettings;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, this.$codeToCopy, this.$result, this.$title, this.$settings, continuation);
                anonymousClass2.L$0 = obj;
                return anonymousClass2;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        OtpNotificationListenerService otpNotificationListenerService = this.this$0;
                        String str = this.$codeToCopy;
                        AppSettings appSettings = this.$settings;
                        try {
                            Result.Companion companion = Result.INSTANCE;
                            ClipboardAndNotificationHelper clipboardAndNotificationHelper = ClipboardAndNotificationHelper.INSTANCE;
                            Context applicationContext = otpNotificationListenerService.getApplicationContext();
                            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                            clipboardAndNotificationHelper.copyToClipboard(applicationContext, str, appSettings.getShowCopyToast(), appSettings.getAutoClearDelaySeconds());
                            Result.m8664constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th) {
                            Result.Companion companion2 = Result.INSTANCE;
                            Result.m8664constructorimpl(ResultKt.createFailure(th));
                        }
                        ClipboardAndNotificationHelper clipboardAndNotificationHelper2 = ClipboardAndNotificationHelper.INSTANCE;
                        Context applicationContext2 = this.this$0.getApplicationContext();
                        Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
                        String str2 = this.$codeToCopy;
                        String detectedService = ((OtpExtractionResult.Success) this.$result).getDetectedService();
                        if (detectedService == null) {
                            String str3 = this.$title;
                            if (StringsKt.isBlank(str3)) {
                                str3 = null;
                            }
                            detectedService = str3;
                        }
                        clipboardAndNotificationHelper2.postOtpNotification(applicationContext2, str2, detectedService, ((OtpExtractionResult.Success) this.$result).getCategoryLabel(), this.$settings.getSilentNotification());
                        return Unit.INSTANCE;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(String str, String str2, StatusBarNotification statusBarNotification, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$combinedBody = str;
            this.$title = str2;
            this.$sbn = statusBarNotification;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OtpNotificationListenerService.this.new AnonymousClass1(this.$combinedBody, this.$title, this.$sbn, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x0068  */
        /* JADX WARN: Removed duplicated region for block: B:16:0x006b  */
        /* JADX WARN: Removed duplicated region for block: B:41:0x0188 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:42:0x0189  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r22) {
            /*
                Method dump skipped, instructions count: 412
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.example.system.OtpNotificationListenerService.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Override // android.service.notification.NotificationListenerService, android.app.Service
    public void onDestroy() {
        super.onDestroy();
        CoroutineScopeKt.cancel$default(this.serviceScope, null, 1, null);
    }

    @Override // android.service.notification.NotificationListenerService
    public void onNotificationPosted(StatusBarNotification sbn) {
        Notification notification;
        Bundle bundle;
        if (sbn == null || Intrinsics.areEqual(sbn.getPackageName(), getPackageName()) || (notification = sbn.getNotification()) == null || (bundle = notification.extras) == null) {
            return;
        }
        CharSequence charSequence = bundle.getCharSequence(NotificationCompat.EXTRA_TITLE);
        Object obj = null;
        String string = charSequence != null ? charSequence.toString() : null;
        if (string == null) {
            string = "";
        }
        String str = string;
        CharSequence charSequence2 = bundle.getCharSequence(NotificationCompat.EXTRA_TEXT);
        String string2 = charSequence2 != null ? charSequence2.toString() : null;
        if (string2 == null) {
            string2 = "";
        }
        CharSequence charSequence3 = bundle.getCharSequence(NotificationCompat.EXTRA_BIG_TEXT);
        String string3 = charSequence3 != null ? charSequence3.toString() : null;
        if (string3 == null) {
            string3 = "";
        }
        Iterator it = CollectionsKt.listOf((Object[]) new String[]{string3, string2}).iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (!StringsKt.isBlank((String) next)) {
                obj = next;
                break;
            }
        }
        String str2 = (String) obj;
        String str3 = str2 == null ? "" : str2;
        if (StringsKt.isBlank(str3)) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(this.serviceScope, null, null, new AnonymousClass1(str3, str, sbn, null), 3, null);
    }
}
