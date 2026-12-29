package com.example.ui.screens;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.outlined.ContentPasteGoKt;
import androidx.compose.material.icons.rounded.ContentCopyKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HomeScreen.kt */
@Metadata(k = 3, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
/* loaded from: classes5.dex */
public final class ComposableSingletons$HomeScreenKt {
    public static final ComposableSingletons$HomeScreenKt INSTANCE = new ComposableSingletons$HomeScreenKt();
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1414120566 = ComposableLambdaKt.composableLambdaInstance(1414120566, false, new Function3() { // from class: com.example.ui.screens.ComposableSingletons$HomeScreenKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$HomeScreenKt.lambda_1414120566$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1260688173 = ComposableLambdaKt.composableLambdaInstance(1260688173, false, new Function3() { // from class: com.example.ui.screens.ComposableSingletons$HomeScreenKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$HomeScreenKt.lambda_1260688173$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1876911781 = ComposableLambdaKt.composableLambdaInstance(1876911781, false, new Function2() { // from class: com.example.ui.screens.ComposableSingletons$HomeScreenKt$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$HomeScreenKt.lambda_1876911781$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$12694950 = ComposableLambdaKt.composableLambdaInstance(12694950, false, new Function2() { // from class: com.example.ui.screens.ComposableSingletons$HomeScreenKt$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$HomeScreenKt.lambda_12694950$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1846466190 = ComposableLambdaKt.composableLambdaInstance(1846466190, false, new Function2() { // from class: com.example.ui.screens.ComposableSingletons$HomeScreenKt$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$HomeScreenKt.lambda_1846466190$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1335454031 = ComposableLambdaKt.composableLambdaInstance(1335454031, false, new Function2() { // from class: com.example.ui.screens.ComposableSingletons$HomeScreenKt$$ExternalSyntheticLambda5
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$HomeScreenKt.lambda_1335454031$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1432700943 = ComposableLambdaKt.composableLambdaInstance(1432700943, false, new Function3() { // from class: com.example.ui.screens.ComposableSingletons$HomeScreenKt$$ExternalSyntheticLambda6
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$HomeScreenKt.lambda_1432700943$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    static final Unit lambda_1260688173$lambda$0(RowScope Button, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(Button, "$this$Button");
        ComposerKt.sourceInformation(composer, "C523@21614L215,528@21854L39,531@22016L10,529@21918L145:HomeScreen.kt#2thlc2");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1260688173, i, -1, "com.example.ui.screens.ComposableSingletons$HomeScreenKt.lambda$1260688173.<anonymous> (HomeScreen.kt:523)");
            }
            IconKt.m2599Iconww6aTOc(ContentCopyKt.getContentCopy(Icons.Rounded.INSTANCE), (String) null, SizeKt.m1109size3ABfNKs(Modifier.INSTANCE, Dp.m8144constructorimpl(17)), 0L, composer, 432, 8);
            SpacerKt.Spacer(SizeKt.m1114width3ABfNKs(Modifier.INSTANCE, Dp.m8144constructorimpl(6)), composer, 6);
            TextKt.m3151TextNvy7gAk("کپی", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, 6).getLabelLarge(), composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda_12694950$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C702@29171L31:HomeScreen.kt#2thlc2");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(12694950, i, -1, "com.example.ui.screens.ComposableSingletons$HomeScreenKt.lambda$12694950.<anonymous> (HomeScreen.kt:702)");
            }
            TextKt.m3151TextNvy7gAk("مثلاً BluBank یا 983000", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda_1335454031$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C715@29665L52:HomeScreen.kt#2thlc2");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1335454031, i, -1, "com.example.ui.screens.ComposableSingletons$HomeScreenKt.lambda$1335454031.<anonymous> (HomeScreen.kt:715)");
            }
            TextKt.m3151TextNvy7gAk("متن پیامک را اینجا وارد یا جای\u200cگذاری کنید...", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda_1414120566$lambda$0(RowScope Button, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(Button, "$this$Button");
        ComposerKt.sourceInformation(composer, "C163@6492L187,168@6696L39,171@6843L10,169@6752L218:HomeScreen.kt#2thlc2");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1414120566, i, -1, "com.example.ui.screens.ComposableSingletons$HomeScreenKt.lambda$1414120566.<anonymous> (HomeScreen.kt:163)");
            }
            IconKt.m2599Iconww6aTOc(ContentPasteGoKt.getContentPasteGo(Icons.Outlined.INSTANCE), (String) null, SizeKt.m1109size3ABfNKs(Modifier.INSTANCE, Dp.m8144constructorimpl(18)), 0L, composer, 432, 8);
            SpacerKt.Spacer(SizeKt.m1114width3ABfNKs(Modifier.INSTANCE, Dp.m8144constructorimpl(6)), composer, 6);
            TextKt.m3151TextNvy7gAk("از کلیپ\u200cبورد", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, TextOverflow.INSTANCE.m8055getEllipsisgIe3tQ8(), false, 1, 0, null, MaterialTheme.INSTANCE.getTypography(composer, 6).getLabelLarge(), composer, 6, 24960, 110590);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda_1432700943$lambda$0(RowScope Button, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(Button, "$this$Button");
        ComposerKt.sourceInformation(composer, "C784@32621L183,789@32821L39,792@32972L10,790@32877L134:HomeScreen.kt#2thlc2");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1432700943, i, -1, "com.example.ui.screens.ComposableSingletons$HomeScreenKt.lambda$1432700943.<anonymous> (HomeScreen.kt:784)");
            }
            IconKt.m2599Iconww6aTOc(ContentCopyKt.getContentCopy(Icons.Rounded.INSTANCE), (String) null, SizeKt.m1109size3ABfNKs(Modifier.INSTANCE, Dp.m8144constructorimpl(18)), 0L, composer, 432, 8);
            SpacerKt.Spacer(SizeKt.m1114width3ABfNKs(Modifier.INSTANCE, Dp.m8144constructorimpl(8)), composer, 6);
            TextKt.m3151TextNvy7gAk("استخراج و کپی کد", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, 6).getLabelLarge(), composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda_1846466190$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C714@29612L17:HomeScreen.kt#2thlc2");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1846466190, i, -1, "com.example.ui.screens.ComposableSingletons$HomeScreenKt.lambda$1846466190.<anonymous> (HomeScreen.kt:714)");
            }
            TextKt.m3151TextNvy7gAk("متن پیامک", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda_1876911781$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C701@29110L25:HomeScreen.kt#2thlc2");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1876911781, i, -1, "com.example.ui.screens.ComposableSingletons$HomeScreenKt.lambda$1876911781.<anonymous> (HomeScreen.kt:701)");
            }
            TextKt.m3151TextNvy7gAk("فرستنده (اختیاری)", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1260688173$app() {
        return lambda$1260688173;
    }

    public final Function2<Composer, Integer, Unit> getLambda$12694950$app() {
        return lambda$12694950;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1335454031$app() {
        return lambda$1335454031;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1414120566$app() {
        return lambda$1414120566;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1432700943$app() {
        return lambda$1432700943;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1846466190$app() {
        return lambda$1846466190;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1876911781$app() {
        return lambda$1876911781;
    }
}
