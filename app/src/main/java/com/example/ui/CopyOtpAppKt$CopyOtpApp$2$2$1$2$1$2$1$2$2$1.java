package com.example.ui;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* compiled from: CopyOtpApp.kt */
@Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
/* loaded from: classes8.dex */
final /* synthetic */ class CopyOtpAppKt$CopyOtpApp$2$2$1$2$1$2$1$2$2$1 extends FunctionReferenceImpl implements Function1<Long, Unit> {
    CopyOtpAppKt$CopyOtpApp$2$2$1$2$1$2$1$2$2$1(Object obj) {
        super(1, obj, MainViewModel.class, "deleteHistoryItem", "deleteHistoryItem(J)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Long l) {
        invoke(l.longValue());
        return Unit.INSTANCE;
    }

    public final void invoke(long j) {
        ((MainViewModel) this.receiver).deleteHistoryItem(j);
    }
}
