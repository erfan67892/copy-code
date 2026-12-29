package com.example.ui.screens;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.rounded.DeleteSweepKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HistoryScreen.kt */
@Metadata(k = 3, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
/* loaded from: classes5.dex */
public final class ComposableSingletons$HistoryScreenKt {
    public static final ComposableSingletons$HistoryScreenKt INSTANCE = new ComposableSingletons$HistoryScreenKt();

    /* renamed from: lambda$-1347231157, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f48lambda$1347231157 = ComposableLambdaKt.composableLambdaInstance(-1347231157, false, new Function3() { // from class: com.example.ui.screens.ComposableSingletons$HistoryScreenKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$HistoryScreenKt.lambda__1347231157$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1263497749 = ComposableLambdaKt.composableLambdaInstance(1263497749, false, new Function3() { // from class: com.example.ui.screens.ComposableSingletons$HistoryScreenKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$HistoryScreenKt.lambda_1263497749$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* renamed from: lambda$-23670484, reason: not valid java name */
    private static Function3<LazyItemScope, Composer, Integer, Unit> f51lambda$23670484 = ComposableLambdaKt.composableLambdaInstance(-23670484, false, new Function3() { // from class: com.example.ui.screens.ComposableSingletons$HistoryScreenKt$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$HistoryScreenKt.lambda__23670484$lambda$0((LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* renamed from: lambda$-2089614342, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f50lambda$2089614342 = ComposableLambdaKt.composableLambdaInstance(-2089614342, false, new Function3() { // from class: com.example.ui.screens.ComposableSingletons$HistoryScreenKt$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$HistoryScreenKt.lambda__2089614342$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* renamed from: lambda$-1974351002, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f49lambda$1974351002 = ComposableLambdaKt.composableLambdaInstance(-1974351002, false, new Function2() { // from class: com.example.ui.screens.ComposableSingletons$HistoryScreenKt$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$HistoryScreenKt.lambda__1974351002$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1636385989 = ComposableLambdaKt.composableLambdaInstance(1636385989, false, new Function2() { // from class: com.example.ui.screens.ComposableSingletons$HistoryScreenKt$$ExternalSyntheticLambda5
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$HistoryScreenKt.lambda_1636385989$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    static final Unit lambda_1263497749$lambda$0(RowScope TextButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
        ComposerKt.sourceInformation(composer, "C177@7196L199,182@7416L39,183@7476L15:HistoryScreen.kt#2thlc2");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1263497749, i, -1, "com.example.ui.screens.ComposableSingletons$HistoryScreenKt.lambda$1263497749.<anonymous> (HistoryScreen.kt:177)");
            }
            IconKt.m2599Iconww6aTOc(DeleteSweepKt.getDeleteSweep(Icons.Rounded.INSTANCE), (String) null, SizeKt.m1109size3ABfNKs(Modifier.INSTANCE, Dp.m8144constructorimpl(18)), 0L, composer, 432, 8);
            SpacerKt.Spacer(SizeKt.m1114width3ABfNKs(Modifier.INSTANCE, Dp.m8144constructorimpl(6)), composer, 6);
            TextKt.m3151TextNvy7gAk("حذف همه", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda_1636385989$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C220@8748L80:HistoryScreen.kt#2thlc2");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1636385989, i, -1, "com.example.ui.screens.ComposableSingletons$HistoryScreenKt.lambda$1636385989.<anonymous> (HistoryScreen.kt:220)");
            }
            TextKt.m3151TextNvy7gAk("آیا مطمئن هستید که می\u200cخواهید تمام کدهای ذخیره\u200cشده را از دستگاه حذف کنید؟", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda__1347231157$lambda$0(RowScope Button, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(Button, "$this$Button");
        ComposerKt.sourceInformation(composer, "C110@4723L25:HistoryScreen.kt#2thlc2");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1347231157, i, -1, "com.example.ui.screens.ComposableSingletons$HistoryScreenKt.lambda$-1347231157.<anonymous> (HistoryScreen.kt:110)");
            }
            TextKt.m3151TextNvy7gAk("فعال\u200cسازی تاریخچه", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda__1974351002$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C219@8694L29:HistoryScreen.kt#2thlc2");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1974351002, i, -1, "com.example.ui.screens.ComposableSingletons$HistoryScreenKt.lambda$-1974351002.<anonymous> (HistoryScreen.kt:219)");
            }
            TextKt.m3151TextNvy7gAk("پاک\u200cسازی کامل تاریخچه", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda__2089614342$lambda$0(RowScope Button, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(Button, "$this$Button");
        ComposerKt.sourceInformation(composer, "C233@9341L20:HistoryScreen.kt#2thlc2");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2089614342, i, -1, "com.example.ui.screens.ComposableSingletons$HistoryScreenKt.lambda$-2089614342.<anonymous> (HistoryScreen.kt:233)");
            }
            TextKt.m3151TextNvy7gAk("بله، حذف شود", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda__23670484$lambda$0(LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C209@8333L41:HistoryScreen.kt#2thlc2");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-23670484, i, -1, "com.example.ui.screens.ComposableSingletons$HistoryScreenKt.lambda$-23670484.<anonymous> (HistoryScreen.kt:209)");
            }
            SpacerKt.Spacer(SizeKt.m1095height3ABfNKs(Modifier.INSTANCE, Dp.m8144constructorimpl(12)), composer, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* renamed from: getLambda$-1347231157$app, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8593getLambda$1347231157$app() {
        return f48lambda$1347231157;
    }

    /* renamed from: getLambda$-1974351002$app, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m8594getLambda$1974351002$app() {
        return f49lambda$1974351002;
    }

    /* renamed from: getLambda$-2089614342$app, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8595getLambda$2089614342$app() {
        return f50lambda$2089614342;
    }

    /* renamed from: getLambda$-23670484$app, reason: not valid java name */
    public final Function3<LazyItemScope, Composer, Integer, Unit> m8596getLambda$23670484$app() {
        return f51lambda$23670484;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1263497749$app() {
        return lambda$1263497749;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1636385989$app() {
        return lambda$1636385989;
    }
}
