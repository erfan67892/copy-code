package com.example.ui;

import android.app.Application;
import com.example.data.settings.AppSettings;
import com.example.system.InboxOtpCandidate;
import com.example.system.SmsInboxReader;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: MainViewModel.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/example/system/InboxOtpCandidate;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
@DebugMetadata(c = "com.example.ui.MainViewModel$scanRecentSmsInbox$1$found$1", f = "MainViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
/* loaded from: classes8.dex */
final class MainViewModel$scanRecentSmsInbox$1$found$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends InboxOtpCandidate>>, Object> {
    final /* synthetic */ Application $context;
    final /* synthetic */ AppSettings $currentSettings;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MainViewModel$scanRecentSmsInbox$1$found$1(Application application, AppSettings appSettings, Continuation<? super MainViewModel$scanRecentSmsInbox$1$found$1> continuation) {
        super(2, continuation);
        this.$context = application;
        this.$currentSettings = appSettings;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MainViewModel$scanRecentSmsInbox$1$found$1(this.$context, this.$currentSettings, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends InboxOtpCandidate>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super List<InboxOtpCandidate>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<InboxOtpCandidate>> continuation) {
        return ((MainViewModel$scanRecentSmsInbox$1$found$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                return SmsInboxReader.INSTANCE.readRecentOtpMessages(this.$context, this.$currentSettings.getIgnoredSenders(), this.$currentSettings.getIgnoredKeywords(), 20);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
