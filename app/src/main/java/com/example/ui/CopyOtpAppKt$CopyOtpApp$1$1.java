package com.example.ui;

import androidx.compose.material3.SnackbarHostState;
import androidx.compose.runtime.State;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: CopyOtpApp.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
@DebugMetadata(c = "com.example.ui.CopyOtpAppKt$CopyOtpApp$1$1", f = "CopyOtpApp.kt", i = {0}, l = {172}, m = "invokeSuspend", n = {"message"}, nl = {173}, s = {"L$0"}, v = 2)
/* loaded from: classes8.dex */
final class CopyOtpAppKt$CopyOtpApp$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ SnackbarHostState $snackbarHostState;
    final /* synthetic */ State<String> $snackbarMessage$delegate;
    final /* synthetic */ MainViewModel $viewModel;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CopyOtpAppKt$CopyOtpApp$1$1(SnackbarHostState snackbarHostState, MainViewModel mainViewModel, State<String> state, Continuation<? super CopyOtpAppKt$CopyOtpApp$1$1> continuation) {
        super(2, continuation);
        this.$snackbarHostState = snackbarHostState;
        this.$viewModel = mainViewModel;
        this.$snackbarMessage$delegate = state;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CopyOtpAppKt$CopyOtpApp$1$1(this.$snackbarHostState, this.$viewModel, this.$snackbarMessage$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CopyOtpAppKt$CopyOtpApp$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                String strCopyOtpApp$lambda$7 = CopyOtpAppKt.CopyOtpApp$lambda$7(this.$snackbarMessage$delegate);
                String str2 = strCopyOtpApp$lambda$7;
                if (!(str2 == null || StringsKt.isBlank(str2))) {
                    this.L$0 = SpillingKt.nullOutSpilledVariable(strCopyOtpApp$lambda$7);
                    this.label = 1;
                    if (SnackbarHostState.showSnackbar$default(this.$snackbarHostState, strCopyOtpApp$lambda$7, null, false, null, this, 14, null) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    str = strCopyOtpApp$lambda$7;
                    this.$viewModel.consumeSnackbarMessage();
                }
                return Unit.INSTANCE;
            case 1:
                str = (String) this.L$0;
                ResultKt.throwOnFailure(obj);
                this.$viewModel.consumeSnackbarMessage();
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
