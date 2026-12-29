package com.example.ui;

import com.example.ui.theme.AppThemeMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CopyOtpApp.kt */
@Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
/* loaded from: classes8.dex */
final /* synthetic */ class CopyOtpAppKt$CopyOtpApp$2$2$1$2$1$2$1$3$1$1 extends FunctionReferenceImpl implements Function1<AppThemeMode, Unit> {
    CopyOtpAppKt$CopyOtpApp$2$2$1$2$1$2$1$3$1$1(Object obj) {
        super(1, obj, MainViewModel.class, "setThemeMode", "setThemeMode(Lcom/example/ui/theme/AppThemeMode;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(AppThemeMode appThemeMode) {
        invoke2(appThemeMode);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(AppThemeMode p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((MainViewModel) this.receiver).setThemeMode(p0);
    }
}
