package com.example.ui;

import android.content.Context;
import android.os.Build;
import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.compose.animation.AnimatedContentScope;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.BoxWithConstraintsScope;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsets_androidKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.rounded.DarkModeKt;
import androidx.compose.material.icons.rounded.LightModeKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.ScaffoldKt;
import androidx.compose.material3.SnackbarData;
import androidx.compose.material3.SnackbarHostKt;
import androidx.compose.material3.SnackbarHostState;
import androidx.compose.material3.SnackbarKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.compose.ui.unit.Dp;
import androidx.navigation.NavBackStackEntry;
import androidx.navigation.NavDestination;
import androidx.navigation.NavGraph;
import androidx.navigation.NavGraphBuilder;
import androidx.navigation.NavHostController;
import androidx.navigation.NavOptionsBuilder;
import androidx.navigation.PopUpToBuilder;
import androidx.navigation.compose.NavGraphBuilderKt;
import com.example.data.local.OtpHistoryEntity;
import com.example.data.settings.AppSettings;
import com.example.domain.otp.OtpExtractionResult;
import com.example.system.InboxOtpCandidate;
import com.example.system.OtpNotificationListenerService;
import com.example.ui.components.PillTabItem;
import com.example.ui.screens.HistoryScreenKt;
import com.example.ui.theme.CopyOtpPalette;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KFunction;

/* compiled from: CopyOtpApp.kt */
@Metadata(d1 = {"\u0000X\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\u001a'\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007b\u0002\b\tb\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f¢\u0006\u0002\u0010\b\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000¨\u0006\r²\u0006\n\u0010\u000e\u001a\u00020\u000fX\u008a\u0084\u0002²\u0006\u0010\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X\u008a\u0084\u0002²\u0006\n\u0010\u0013\u001a\u00020\u0001X\u008a\u0084\u0002²\u0006\n\u0010\u0014\u001a\u00020\u0001X\u008a\u0084\u0002²\u0006\f\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u008a\u0084\u0002²\u0006\f\u0010\u0017\u001a\u0004\u0018\u00010\u0001X\u008a\u0084\u0002²\u0006\f\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u008a\u0084\u0002²\u0006\f\u0010\u001a\u001a\u0004\u0018\u00010\u0001X\u008a\u0084\u0002²\u0006\n\u0010\u001b\u001a\u00020\u001cX\u008a\u0084\u0002²\u0006\n\u0010\u001d\u001a\u00020\u001cX\u008a\u0084\u0002²\u0006\n\u0010\u001e\u001a\u00020\u001cX\u008a\u0084\u0002²\u0006\n\u0010\u001f\u001a\u00020\u001cX\u008a\u0084\u0002²\u0006\u0010\u0010 \u001a\b\u0012\u0004\u0012\u00020!0\u0011X\u008a\u0084\u0002²\u0006\n\u0010\"\u001a\u00020\u001cX\u008a\u0084\u0002²\u0006\f\u0010#\u001a\u0004\u0018\u00010$X\u008a\u0084\u0002"}, d2 = {"ROUTE_HOME", "", "ROUTE_HISTORY", "ROUTE_SETTINGS", "CopyOtpApp", "", "viewModel", "Lcom/example/ui/MainViewModel;", "(Lcom/example/ui/MainViewModel;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "app", CopyOtpAppKt.ROUTE_SETTINGS, "Lcom/example/data/settings/AppSettings;", CopyOtpAppKt.ROUTE_HISTORY, "", "Lcom/example/data/local/OtpHistoryEntity;", "inputSmsText", "inputSender", "lastExtraction", "Lcom/example/domain/otp/OtpExtractionResult;", "activeCopiedCode", "autoClearRemainingSec", "", "snackbarMessage", "hasNotificationPermission", "", "hasReceiveSmsPermission", "hasReadSmsPermission", "isNotificationListenerEnabled", "inboxScanResults", "Lcom/example/system/InboxOtpCandidate;", "isScanningInbox", "navBackStackEntry", "Landroidx/navigation/NavBackStackEntry;"}, k = 2, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
/* loaded from: classes8.dex */
public final class CopyOtpAppKt {
    public static final String ROUTE_HISTORY = "history";
    public static final String ROUTE_HOME = "home";
    public static final String ROUTE_SETTINGS = "settings";

    /* JADX WARN: Removed duplicated region for block: B:102:0x0339  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0345  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0362  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0370  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x03c5  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x03d2  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x04bb  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0310  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void CopyOtpApp(final com.example.ui.MainViewModel r54, androidx.compose.runtime.Composer r55, final int r56) {
        /*
            Method dump skipped, instructions count: 1240
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.CopyOtpAppKt.CopyOtpApp(com.example.ui.MainViewModel, androidx.compose.runtime.Composer, int):void");
    }

    private static final AppSettings CopyOtpApp$lambda$0(State<AppSettings> state) {
        return state.getValue();
    }

    private static final List<OtpHistoryEntity> CopyOtpApp$lambda$1(State<? extends List<OtpHistoryEntity>> state) {
        return state.getValue();
    }

    private static final boolean CopyOtpApp$lambda$10(State<Boolean> state) {
        return state.getValue().booleanValue();
    }

    private static final boolean CopyOtpApp$lambda$11(State<Boolean> state) {
        return state.getValue().booleanValue();
    }

    private static final List<InboxOtpCandidate> CopyOtpApp$lambda$12(State<? extends List<InboxOtpCandidate>> state) {
        return state.getValue();
    }

    private static final boolean CopyOtpApp$lambda$13(State<Boolean> state) {
        return state.getValue().booleanValue();
    }

    private static final NavBackStackEntry CopyOtpApp$lambda$15(State<NavBackStackEntry> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CopyOtpApp$lambda$17$0(MainViewModel mainViewModel, Map map) {
        Intrinsics.checkNotNullParameter(map, "<unused var>");
        mainViewModel.refreshPermissions();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CopyOtpApp$lambda$18$0(MainViewModel mainViewModel, boolean z) {
        mainViewModel.refreshPermissions();
        if (z) {
            mainViewModel.scanRecentSmsInbox();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CopyOtpApp$lambda$19$0(ManagedActivityResultLauncher managedActivityResultLauncher) {
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        listCreateListBuilder.add("android.permission.RECEIVE_SMS");
        listCreateListBuilder.add("android.permission.READ_SMS");
        if (Build.VERSION.SDK_INT >= 33) {
            listCreateListBuilder.add("android.permission.POST_NOTIFICATIONS");
        }
        managedActivityResultLauncher.launch((String[]) CollectionsKt.build(listCreateListBuilder).toArray(new String[0]));
        return Unit.INSTANCE;
    }

    private static final String CopyOtpApp$lambda$2(State<String> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CopyOtpApp$lambda$20$0(MainViewModel mainViewModel, ManagedActivityResultLauncher managedActivityResultLauncher, State state) {
        if (CopyOtpApp$lambda$10(state)) {
            mainViewModel.scanRecentSmsInbox();
        } else {
            managedActivityResultLauncher.launch("android.permission.READ_SMS");
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CopyOtpApp$lambda$21$0(final NavHostController navHostController, String route) {
        Intrinsics.checkNotNullParameter(route, "route");
        navHostController.navigate(route, new Function1() { // from class: com.example.ui.CopyOtpAppKt$$ExternalSyntheticLambda19
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CopyOtpAppKt.CopyOtpApp$lambda$21$0$0(navHostController, (NavOptionsBuilder) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CopyOtpApp$lambda$21$0$0(NavHostController navHostController, NavOptionsBuilder navigate) {
        Intrinsics.checkNotNullParameter(navigate, "$this$navigate");
        navigate.popUpTo(NavGraph.INSTANCE.findStartDestination(navHostController.getGraph()).getId(), new Function1() { // from class: com.example.ui.CopyOtpAppKt$$ExternalSyntheticLambda20
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CopyOtpAppKt.CopyOtpApp$lambda$21$0$0$0((PopUpToBuilder) obj);
            }
        });
        navigate.setLaunchSingleTop(true);
        navigate.setRestoreState(true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CopyOtpApp$lambda$21$0$0$0(PopUpToBuilder popUpTo) {
        Intrinsics.checkNotNullParameter(popUpTo, "$this$popUpTo");
        popUpTo.setSaveState(true);
        return Unit.INSTANCE;
    }

    static final Unit CopyOtpApp$lambda$23(final SnackbarHostState snackbarHostState, final CopyOtpPalette copyOtpPalette, final List list, final NavDestination navDestination, final Function1 function1, final String str, final NavHostController navHostController, final State state, final State state2, final State state3, final State state4, final State state5, final State state6, final State state7, final State state8, final State state9, final State state10, final Function0 function0, final MainViewModel mainViewModel, final State state11, final State state12, final State state13, final Function0 function02, final Context context, final Triple triple, BoxWithConstraintsScope BoxWithConstraints, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
        ComposerKt.sourceInformation(composer, "C189@8308L11,190@8348L381,200@8740L11940,187@8203L12477:CopyOtpApp.kt#naom5h");
        int i2 = i;
        if ((i & 6) == 0) {
            i2 |= composer.changed(BoxWithConstraints) ? 4 : 2;
        }
        if (composer.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1040801916, i2, -1, "com.example.ui.CopyOtpApp.<anonymous> (CopyOtpApp.kt:185)");
            }
            final boolean z = Dp.m8143compareTo0680j_4(BoxWithConstraints.mo760getMaxWidthD9Ej5fM(), Dp.m8144constructorimpl((float) 600)) >= 0;
            ScaffoldKt.m2844ScaffoldTvnljyQ(null, null, null, ComposableLambdaKt.rememberComposableLambda(49343426, true, new Function2() { // from class: com.example.ui.CopyOtpAppKt$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CopyOtpAppKt.CopyOtpApp$lambda$23$0(snackbarHostState, copyOtpPalette, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), null, 0, Color.INSTANCE.m5342getTransparent0d7_KjU(), 0L, WindowInsets_androidKt.getSafeDrawing(WindowInsets.INSTANCE, composer, 6), ComposableLambdaKt.rememberComposableLambda(1914990155, true, new Function3() { // from class: com.example.ui.CopyOtpAppKt$$ExternalSyntheticLambda14
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return CopyOtpAppKt.CopyOtpApp$lambda$23$1(z, copyOtpPalette, list, navDestination, function1, str, navHostController, state, state2, state3, state4, state5, state6, state7, state8, state9, state10, function0, mainViewModel, state11, state12, state13, function02, context, triple, (PaddingValues) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54), composer, 806882304, 183);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CopyOtpApp$lambda$23$0(SnackbarHostState snackbarHostState, final CopyOtpPalette copyOtpPalette, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C191@8410L305,191@8366L349:CopyOtpApp.kt#naom5h");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(49343426, i, -1, "com.example.ui.CopyOtpApp.<anonymous>.<anonymous> (CopyOtpApp.kt:191)");
            }
            SnackbarHostKt.SnackbarHost(snackbarHostState, null, ComposableLambdaKt.rememberComposableLambda(1249767631, true, new Function3() { // from class: com.example.ui.CopyOtpAppKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return CopyOtpAppKt.CopyOtpApp$lambda$23$0$0(copyOtpPalette, (SnackbarData) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54), composer, 390, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CopyOtpApp$lambda$23$0$0(CopyOtpPalette copyOtpPalette, SnackbarData data, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(data, "data");
        ComposerKt.sourceInformation(composer, "CN(data)192@8440L257:CopyOtpApp.kt#naom5h");
        int i2 = i;
        if ((i & 6) == 0) {
            i2 |= composer.changed(data) ? 4 : 2;
        }
        if (composer.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1249767631, i2, -1, "com.example.ui.CopyOtpApp.<anonymous>.<anonymous>.<anonymous> (CopyOtpApp.kt:192)");
            }
            SnackbarKt.m2994SnackbarsDKtq54(data, null, false, RoundedCornerShapeKt.m1372RoundedCornerShape0680j_4(Dp.m8144constructorimpl(12)), copyOtpPalette.m8648getCardElevated0d7_KjU(), copyOtpPalette.m8656getTextPrimary0d7_KjU(), 0L, 0L, 0L, composer, i2 & 14, 454);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0be9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit CopyOtpApp$lambda$23$1(boolean r184, final com.example.ui.theme.CopyOtpPalette r185, final java.util.List r186, final androidx.navigation.NavDestination r187, final kotlin.jvm.functions.Function1 r188, java.lang.String r189, androidx.navigation.NavHostController r190, final androidx.compose.runtime.State r191, final androidx.compose.runtime.State r192, final androidx.compose.runtime.State r193, final androidx.compose.runtime.State r194, final androidx.compose.runtime.State r195, final androidx.compose.runtime.State r196, final androidx.compose.runtime.State r197, final androidx.compose.runtime.State r198, final androidx.compose.runtime.State r199, final androidx.compose.runtime.State r200, final kotlin.jvm.functions.Function0 r201, final com.example.ui.MainViewModel r202, final androidx.compose.runtime.State r203, final androidx.compose.runtime.State r204, final androidx.compose.runtime.State r205, final kotlin.jvm.functions.Function0 r206, final android.content.Context r207, kotlin.Triple r208, androidx.compose.foundation.layout.PaddingValues r209, androidx.compose.runtime.Composer r210, int r211) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 3061
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.CopyOtpAppKt.CopyOtpApp$lambda$23$1(boolean, com.example.ui.theme.CopyOtpPalette, java.util.List, androidx.navigation.NavDestination, kotlin.jvm.functions.Function1, java.lang.String, androidx.navigation.NavHostController, androidx.compose.runtime.State, androidx.compose.runtime.State, androidx.compose.runtime.State, androidx.compose.runtime.State, androidx.compose.runtime.State, androidx.compose.runtime.State, androidx.compose.runtime.State, androidx.compose.runtime.State, androidx.compose.runtime.State, androidx.compose.runtime.State, kotlin.jvm.functions.Function0, com.example.ui.MainViewModel, androidx.compose.runtime.State, androidx.compose.runtime.State, androidx.compose.runtime.State, kotlin.jvm.functions.Function0, android.content.Context, kotlin.Triple, androidx.compose.foundation.layout.PaddingValues, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0085  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit CopyOtpApp$lambda$23$1$0$0(java.util.List r28, androidx.navigation.NavDestination r29, com.example.ui.theme.CopyOtpPalette r30, final kotlin.jvm.functions.Function1 r31, androidx.compose.foundation.layout.ColumnScope r32, androidx.compose.runtime.Composer r33, int r34) {
        /*
            Method dump skipped, instructions count: 345
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.CopyOtpAppKt.CopyOtpApp$lambda$23$1$0$0(java.util.List, androidx.navigation.NavDestination, com.example.ui.theme.CopyOtpPalette, kotlin.jvm.functions.Function1, androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CopyOtpApp$lambda$23$1$0$0$0$1$0(Function1 function1, PillTabItem pillTabItem) {
        function1.invoke(pillTabItem.getRoute());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CopyOtpApp$lambda$23$1$0$0$0$2(PillTabItem pillTabItem, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C218@9607L180:CopyOtpApp.kt#naom5h");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-802852284, i, -1, "com.example.ui.CopyOtpApp.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CopyOtpApp.kt:218)");
            }
            IconKt.m2599Iconww6aTOc(pillTabItem.getIcon(), pillTabItem.getLabel(), (Modifier) null, 0L, composer, 0, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CopyOtpApp$lambda$23$1$0$0$0$3(PillTabItem pillTabItem, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C223@9865L16:CopyOtpApp.kt#naom5h");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-954338719, i, -1, "com.example.ui.CopyOtpApp.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CopyOtpApp.kt:223)");
            }
            TextKt.m3151TextNvy7gAk(pillTabItem.getLabel(), null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CopyOtpApp$lambda$23$1$0$1$0$0$1$0$0(MainViewModel mainViewModel, CopyOtpPalette copyOtpPalette) {
        mainViewModel.toggleDayNightMode(copyOtpPalette.isDark());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CopyOtpApp$lambda$23$1$0$1$0$0$1$1(CopyOtpPalette copyOtpPalette, Composer composer, int i) {
        Function0<ComposeUiNode> function0;
        ComposerKt.sourceInformation(composer, "C289@13414L1393:CopyOtpApp.kt#naom5h");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(635151790, i, -1, "com.example.ui.CopyOtpApp.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CopyOtpApp.kt:289)");
            }
            Modifier modifierM291borderxT4_qwU = BorderKt.m291borderxT4_qwU(BackgroundKt.m280backgroundbw27NRU$default(ClipKt.clip(SizeKt.m1109size3ABfNKs(Modifier.INSTANCE, Dp.m8144constructorimpl(34)), RoundedCornerShapeKt.getCircleShape()), copyOtpPalette.m8648getCardElevated0d7_KjU(), null, 2, null), Dp.m8144constructorimpl(1), copyOtpPalette.m8646getBorderHairline0d7_KjU(), RoundedCornerShapeKt.getCircleShape());
            Alignment center = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierM291borderxT4_qwU);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int i2 = ((((48 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                function0 = constructor;
                composer.createNode(function0);
            } else {
                function0 = constructor;
                composer.useNode();
            }
            Composer composerM4427constructorimpl = Updater.m4427constructorimpl(composer);
            Updater.m4435setimpl(composerM4427constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4435setimpl(composerM4427constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4435setimpl(composerM4427constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4433reconcileimpl(composerM4427constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4435setimpl(composerM4427constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            int i3 = (i2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            int i4 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer, -1569753453, "C297@13929L840:CopyOtpApp.kt#naom5h");
            IconKt.m2599Iconww6aTOc(copyOtpPalette.isDark() ? LightModeKt.getLightMode(Icons.Rounded.INSTANCE) : DarkModeKt.getDarkMode(Icons.Rounded.INSTANCE), copyOtpPalette.isDark() ? "تغییر به حالت روز" : "تغییر به حالت شب", SizeKt.m1109size3ABfNKs(Modifier.INSTANCE, Dp.m8144constructorimpl(17)), copyOtpPalette.m8656getTextPrimary0d7_KjU(), composer, 384, 0);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CopyOtpApp$lambda$23$1$0$1$0$0$1$2$0(Function1 function1) {
        function1.invoke(ROUTE_SETTINGS);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CopyOtpApp$lambda$23$1$0$1$0$1$0(final Function0 function0, final MainViewModel mainViewModel, final State state, final State state2, final State state3, final State state4, final State state5, final State state6, final State state7, final State state8, final State state9, final State state10, final Function0 function02, final Context context, final State state11, final State state12, final State state13, NavGraphBuilder NavHost) {
        Intrinsics.checkNotNullParameter(NavHost, "$this$NavHost");
        NavGraphBuilderKt.composable$default(NavHost, ROUTE_HOME, null, null, null, null, null, null, null, ComposableLambdaKt.composableLambdaInstance(-1942043736, true, new Function4() { // from class: com.example.ui.CopyOtpAppKt$$ExternalSyntheticLambda15
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return CopyOtpAppKt.CopyOtpApp$lambda$23$1$0$1$0$1$0$0(function0, mainViewModel, state, state2, state3, state4, state5, state6, state7, state8, state9, state10, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
            }
        }), 254, null);
        NavGraphBuilderKt.composable$default(NavHost, ROUTE_HISTORY, null, null, null, null, null, null, null, ComposableLambdaKt.composableLambdaInstance(-2055343471, true, new Function4() { // from class: com.example.ui.CopyOtpAppKt$$ExternalSyntheticLambda16
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return CopyOtpAppKt.CopyOtpApp$lambda$23$1$0$1$0$1$0$1(mainViewModel, state4, state7, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
            }
        }), 254, null);
        NavGraphBuilderKt.composable$default(NavHost, ROUTE_SETTINGS, null, null, null, null, null, null, null, ComposableLambdaKt.composableLambdaInstance(585686320, true, new Function4() { // from class: com.example.ui.CopyOtpAppKt$$ExternalSyntheticLambda17
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return CopyOtpAppKt.CopyOtpApp$lambda$23$1$0$1$0$1$0$2(mainViewModel, function02, context, state7, state11, state12, state8, state13, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
            }
        }), 254, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0139 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0176 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01af A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01ed A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x022a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x02b4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit CopyOtpApp$lambda$23$1$0$1$0$1$0$0(kotlin.jvm.functions.Function0 r27, final com.example.ui.MainViewModel r28, androidx.compose.runtime.State r29, androidx.compose.runtime.State r30, androidx.compose.runtime.State r31, androidx.compose.runtime.State r32, androidx.compose.runtime.State r33, androidx.compose.runtime.State r34, androidx.compose.runtime.State r35, androidx.compose.runtime.State r36, androidx.compose.runtime.State r37, androidx.compose.runtime.State r38, androidx.compose.animation.AnimatedContentScope r39, androidx.navigation.NavBackStackEntry r40, androidx.compose.runtime.Composer r41, int r42) {
        /*
            Method dump skipped, instructions count: 698
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.CopyOtpAppKt.CopyOtpApp$lambda$23$1$0$1$0$1$0$0(kotlin.jvm.functions.Function0, com.example.ui.MainViewModel, androidx.compose.runtime.State, androidx.compose.runtime.State, androidx.compose.runtime.State, androidx.compose.runtime.State, androidx.compose.runtime.State, androidx.compose.runtime.State, androidx.compose.runtime.State, androidx.compose.runtime.State, androidx.compose.runtime.State, androidx.compose.runtime.State, androidx.compose.animation.AnimatedContentScope, androidx.navigation.NavBackStackEntry, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CopyOtpApp$lambda$23$1$0$1$0$1$0$0$4$0(MainViewModel mainViewModel) {
        MainViewModel.processSmsText$default(mainViewModel, null, null, false, false, 15, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CopyOtpApp$lambda$23$1$0$1$0$1$0$1(final MainViewModel mainViewModel, State state, State state2, AnimatedContentScope composable, NavBackStackEntry it, Composer composer, int i) {
        List<OtpHistoryEntity> list;
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation(composer, "CN(it)371@18247L26,372@18326L28,373@18405L26,374@18490L37,367@17964L597:CopyOtpApp.kt#naom5h");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-2055343471, i, -1, "com.example.ui.CopyOtpApp.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CopyOtpApp.kt:367)");
        }
        List<OtpHistoryEntity> listCopyOtpApp$lambda$1 = CopyOtpApp$lambda$1(state);
        boolean showHistoryLog = CopyOtpApp$lambda$0(state2).getShowHistoryLog();
        boolean keepOriginalDigits = CopyOtpApp$lambda$0(state2).getKeepOriginalDigits();
        ComposerKt.sourceInformationMarkerStart(composer, 499890699, "CC(remember):CopyOtpApp.kt#9igjgp");
        boolean zChangedInstance = composer.changedInstance(mainViewModel);
        Object objRememberedValue = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            CopyOtpAppKt$CopyOtpApp$2$2$1$2$1$2$1$2$1$1 copyOtpAppKt$CopyOtpApp$2$2$1$2$1$2$1$2$1$1 = new CopyOtpAppKt$CopyOtpApp$2$2$1$2$1$2$1$2$1$1(mainViewModel);
            composer.updateRememberedValue(copyOtpAppKt$CopyOtpApp$2$2$1$2$1$2$1$2$1$1);
            objRememberedValue = copyOtpAppKt$CopyOtpApp$2$2$1$2$1$2$1$2$1$1;
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        Function1 function1 = (Function1) ((KFunction) objRememberedValue);
        ComposerKt.sourceInformationMarkerStart(composer, 499893229, "CC(remember):CopyOtpApp.kt#9igjgp");
        boolean zChangedInstance2 = composer.changedInstance(mainViewModel);
        Object objRememberedValue2 = composer.rememberedValue();
        if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
            list = listCopyOtpApp$lambda$1;
            CopyOtpAppKt$CopyOtpApp$2$2$1$2$1$2$1$2$2$1 copyOtpAppKt$CopyOtpApp$2$2$1$2$1$2$1$2$2$1 = new CopyOtpAppKt$CopyOtpApp$2$2$1$2$1$2$1$2$2$1(mainViewModel);
            composer.updateRememberedValue(copyOtpAppKt$CopyOtpApp$2$2$1$2$1$2$1$2$2$1);
            objRememberedValue2 = copyOtpAppKt$CopyOtpApp$2$2$1$2$1$2$1$2$2$1;
        } else {
            list = listCopyOtpApp$lambda$1;
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        Function1 function12 = (Function1) ((KFunction) objRememberedValue2);
        ComposerKt.sourceInformationMarkerStart(composer, 499895755, "CC(remember):CopyOtpApp.kt#9igjgp");
        boolean zChangedInstance3 = composer.changedInstance(mainViewModel);
        Object objRememberedValue3 = composer.rememberedValue();
        if (zChangedInstance3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
            CopyOtpAppKt$CopyOtpApp$2$2$1$2$1$2$1$2$3$1 copyOtpAppKt$CopyOtpApp$2$2$1$2$1$2$1$2$3$1 = new CopyOtpAppKt$CopyOtpApp$2$2$1$2$1$2$1$2$3$1(mainViewModel);
            composer.updateRememberedValue(copyOtpAppKt$CopyOtpApp$2$2$1$2$1$2$1$2$3$1);
            objRememberedValue3 = copyOtpAppKt$CopyOtpApp$2$2$1$2$1$2$1$2$3$1;
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        Function0 function0 = (Function0) ((KFunction) objRememberedValue3);
        ComposerKt.sourceInformationMarkerStart(composer, 499898486, "CC(remember):CopyOtpApp.kt#9igjgp");
        boolean zChangedInstance4 = composer.changedInstance(mainViewModel);
        Object objRememberedValue4 = composer.rememberedValue();
        if (zChangedInstance4 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
            Function0 function02 = new Function0() { // from class: com.example.ui.CopyOtpAppKt$$ExternalSyntheticLambda21
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return CopyOtpAppKt.CopyOtpApp$lambda$23$1$0$1$0$1$0$1$3$0(mainViewModel);
                }
            };
            composer.updateRememberedValue(function02);
            objRememberedValue4 = function02;
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        HistoryScreenKt.HistoryScreen(list, showHistoryLog, keepOriginalDigits, function1, function12, function0, (Function0) objRememberedValue4, null, composer, 0, 128);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CopyOtpApp$lambda$23$1$0$1$0$1$0$1$3$0(MainViewModel mainViewModel) {
        mainViewModel.setShowHistoryLog(true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:109:0x036b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit CopyOtpApp$lambda$23$1$0$1$0$1$0$2(com.example.ui.MainViewModel r27, kotlin.jvm.functions.Function0 r28, final android.content.Context r29, androidx.compose.runtime.State r30, androidx.compose.runtime.State r31, androidx.compose.runtime.State r32, androidx.compose.runtime.State r33, androidx.compose.runtime.State r34, androidx.compose.animation.AnimatedContentScope r35, androidx.navigation.NavBackStackEntry r36, androidx.compose.runtime.Composer r37, int r38) {
        /*
            Method dump skipped, instructions count: 881
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.CopyOtpAppKt.CopyOtpApp$lambda$23$1$0$1$0$1$0$2(com.example.ui.MainViewModel, kotlin.jvm.functions.Function0, android.content.Context, androidx.compose.runtime.State, androidx.compose.runtime.State, androidx.compose.runtime.State, androidx.compose.runtime.State, androidx.compose.runtime.State, androidx.compose.animation.AnimatedContentScope, androidx.navigation.NavBackStackEntry, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CopyOtpApp$lambda$23$1$0$1$0$1$0$2$1$0(Context context) {
        OtpNotificationListenerService.INSTANCE.openSettings(context);
        return Unit.INSTANCE;
    }

    static final Unit CopyOtpApp$lambda$24(MainViewModel mainViewModel, int i, Composer composer, int i2) {
        CopyOtpApp(mainViewModel, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    private static final String CopyOtpApp$lambda$3(State<String> state) {
        return state.getValue();
    }

    private static final OtpExtractionResult CopyOtpApp$lambda$4(State<? extends OtpExtractionResult> state) {
        return state.getValue();
    }

    private static final String CopyOtpApp$lambda$5(State<String> state) {
        return state.getValue();
    }

    private static final Integer CopyOtpApp$lambda$6(State<Integer> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String CopyOtpApp$lambda$7(State<String> state) {
        return state.getValue();
    }

    private static final boolean CopyOtpApp$lambda$8(State<Boolean> state) {
        return state.getValue().booleanValue();
    }

    private static final boolean CopyOtpApp$lambda$9(State<Boolean> state) {
        return state.getValue().booleanValue();
    }
}
