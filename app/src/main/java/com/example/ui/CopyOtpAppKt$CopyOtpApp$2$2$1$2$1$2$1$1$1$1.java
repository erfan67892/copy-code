package com.example.ui;

import com.example.system.InboxOtpCandidate;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CopyOtpApp.kt */
@Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
/* loaded from: classes8.dex */
final /* synthetic */ class CopyOtpAppKt$CopyOtpApp$2$2$1$2$1$2$1$1$1$1 extends FunctionReferenceImpl implements Function1<InboxOtpCandidate, Unit> {
    CopyOtpAppKt$CopyOtpApp$2$2$1$2$1$2$1$1$1$1(Object obj) {
        super(1, obj, MainViewModel.class, "copyInboxCandidate", "copyInboxCandidate(Lcom/example/system/InboxOtpCandidate;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(InboxOtpCandidate inboxOtpCandidate) {
        invoke2(inboxOtpCandidate);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(InboxOtpCandidate p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((MainViewModel) this.receiver).copyInboxCandidate(p0);
    }
}
