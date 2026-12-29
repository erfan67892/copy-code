package com.example.ui;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* compiled from: CopyOtpApp.kt */
@Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
/* loaded from: classes8.dex */
final /* synthetic */ class CopyOtpAppKt$CopyOtpApp$2$2$1$2$1$2$1$3$4$1 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    CopyOtpAppKt$CopyOtpApp$2$2$1$2$1$2$1$3$4$1(Object obj) {
        super(1, obj, MainViewModel.class, "setAutoCopyFromNotificationListener", "setAutoCopyFromNotificationListener(Z)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z) {
        ((MainViewModel) this.receiver).setAutoCopyFromNotificationListener(z);
    }
}
