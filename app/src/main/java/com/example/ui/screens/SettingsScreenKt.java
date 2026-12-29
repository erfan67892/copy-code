package com.example.ui.screens;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.FlowRowScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.outlined.BlockKt;
import androidx.compose.material.icons.outlined.HistoryKt;
import androidx.compose.material.icons.outlined.NotificationsKt;
import androidx.compose.material.icons.outlined.PaletteKt;
import androidx.compose.material.icons.outlined.PinKt;
import androidx.compose.material.icons.outlined.SecurityKt;
import androidx.compose.material.icons.outlined.SmsKt;
import androidx.compose.material.icons.outlined.TimerKt;
import androidx.compose.material.icons.rounded.AddKt;
import androidx.compose.material.icons.rounded.CloseKt;
import androidx.compose.material3.DividerKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.OutlinedTextFieldDefaults;
import androidx.compose.material3.SwitchDefaults;
import androidx.compose.material3.SwitchKt;
import androidx.compose.material3.TextFieldColors;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.composer.linkbuffer.GroupFlagsKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.compose.ui.unit.Dp;
import androidx.profileinstaller.ProfileVerifier;
import com.example.data.settings.AppSettings;
import com.example.ui.CopyOtpAppKt;
import com.example.ui.components.FintechComponentsKt;
import com.example.ui.theme.AppThemeMode;
import com.example.ui.theme.ColorKt;
import com.example.ui.theme.CopyOtpPalette;
import com.example.ui.theme.ThemeKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: SettingsScreen.kt */
@Metadata(d1 = {"\u0000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\u001aÝ\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00052\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00010\n2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00010\r2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\n2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\n2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\n2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00010\n2\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\n2\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\n2\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\n2\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00010\n2\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00010\n2\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00010\n2\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00010\n2\b\b\u0002\u0010\u001c\u001a\u00020\u001dH\u0007b\u0002\b\u001fb\f\b \u0012\b\b!\u0012\u0004\b\b(\"¢\u0006\u0002\u0010\u001e\u001a5\u0010#\u001a\u00020\u00012\u0006\u0010$\u001a\u00020\u00182\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00010\rH\u0003b\u0002\b\u001fb\f\b \u0012\b\b!\u0012\u0004\b\b(\"¢\u0006\u0002\u0010&\u001aM\u0010'\u001a\u00020\u00012\u0006\u0010(\u001a\u00020\u00182\u0006\u0010)\u001a\u00020*2\u001c\u0010+\u001a\u0018\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020\u00010\n¢\u0006\u0002\b\u001f¢\u0006\u0002\b-H\u0003b\u0002\b\u001fb\f\b/\u0012\b\b0\u0012\u0004\b\b(1¢\u0006\u0002\u0010.\u001a_\u00102\u001a\u00020\u00012\u0006\u0010(\u001a\u00020\u00182\u0006\u00103\u001a\u00020\u00182\u0006\u00104\u001a\u00020\u00052\u0012\u00105\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\n2\u0006\u00106\u001a\u00020\u00182\n\b\u0002\u00107\u001a\u0004\u0018\u00010*H\u0003b\u0002\b\u001fb\f\b \u0012\b\b!\u0012\u0004\b\b(\"¢\u0006\u0002\u00108¨\u00069²\u0006\n\u0010:\u001a\u00020\u0018X\u008a\u008e\u0002²\u0006\n\u0010;\u001a\u00020\u0018X\u008a\u008e\u0002"}, d2 = {"SettingsScreen", "", CopyOtpAppKt.ROUTE_SETTINGS, "Lcom/example/data/settings/AppSettings;", "hasNotificationPermission", "", "hasReceiveSmsPermission", "hasReadSmsPermission", "isNotificationListenerEnabled", "onSelectThemeMode", "Lkotlin/Function1;", "Lcom/example/ui/theme/AppThemeMode;", "onRequestCorePermissions", "Lkotlin/Function0;", "onOpenNotificationListenerSettings", "onToggleAutoListenSms", "onToggleNotificationListener", "onToggleKeepOriginalDigits", "onSelectAutoClearDelay", "", "onToggleSilentNotification", "onToggleShowCopyToast", "onToggleShowHistoryLog", "onAddIgnoredSender", "", "onRemoveIgnoredSender", "onAddIgnoredKeyword", "onRemoveIgnoredKeyword", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/example/data/settings/AppSettings;ZZZZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;III)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "RemovableThemeChip", "text", "onRemove", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "SettingsSectionCard", "title", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "content", "Landroidx/compose/foundation/layout/ColumnScope;", "Lkotlin/ExtensionFunctionType;", "(Ljava/lang/String;Landroidx/compose/ui/graphics/vector/ImageVector;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/ComposableInferredTarget;", "scheme", "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]", "SettingsSwitchRow", "subtitle", "checked", "onCheckedChange", "testTag", "leadingIcon", "(Ljava/lang/String;Ljava/lang/String;ZLkotlin/jvm/functions/Function1;Ljava/lang/String;Landroidx/compose/ui/graphics/vector/ImageVector;Landroidx/compose/runtime/Composer;II)V", "app", "senderInput", "keywordInput"}, k = 2, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
/* loaded from: classes5.dex */
public final class SettingsScreenKt {
    private static final void RemovableThemeChip(String str, final Function0<Unit> function0, Composer composer, final int i) {
        Composer composer2;
        final String str2 = str;
        Composer composerStartRestartGroup = composer.startRestartGroup(25868808);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(RemovableThemeChip)N(text,onRemove)498@21608L7,499@21620L808:SettingsScreen.kt#2thlc2");
        int i2 = i;
        if ((i & 6) == 0) {
            i2 |= composerStartRestartGroup.changed(str2) ? 4 : 2;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 32 : 16;
        }
        int i3 = i2;
        if (composerStartRestartGroup.shouldExecute((i3 & 19) != 18, i3 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(25868808, i3, -1, "com.example.ui.screens.RemovableThemeChip (SettingsScreen.kt:497)");
            }
            ProvidableCompositionLocal<CopyOtpPalette> localCopyOtpPalette = ThemeKt.getLocalCopyOtpPalette();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localCopyOtpPalette);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            CopyOtpPalette copyOtpPalette = (CopyOtpPalette) objConsume;
            Modifier modifierM1043paddingVpY3zN4 = PaddingKt.m1043paddingVpY3zN4(ClickableKt.m315clickableoSLSa3U$default(BorderKt.m291borderxT4_qwU(BackgroundKt.m280backgroundbw27NRU$default(ClipKt.clip(SizeKt.m1097heightInVpY3zN4$default(Modifier.INSTANCE, Dp.m8144constructorimpl(48), 0.0f, 2, null), RoundedCornerShapeKt.RoundedCornerShape(50)), copyOtpPalette.m8655getPillSurface0d7_KjU(), null, 2, null), Dp.m8144constructorimpl(1), copyOtpPalette.m8647getBorderStrong0d7_KjU(), RoundedCornerShapeKt.RoundedCornerShape(50)), false, null, null, null, function0, 15, null), Dp.m8144constructorimpl(12), Dp.m8144constructorimpl(10));
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM734spacedBy0680j_4 = Arrangement.INSTANCE.m734spacedBy0680j_4(Dp.m8144constructorimpl(6));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM734spacedBy0680j_4, centerVertically, composerStartRestartGroup, ((432 >> 3) & 14) | ((432 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1043paddingVpY3zN4);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int i4 = ((((432 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM4427constructorimpl = Updater.m4427constructorimpl(composerStartRestartGroup);
            Updater.m4435setimpl(composerM4427constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4435setimpl(composerM4427constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4435setimpl(composerM4427constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4433reconcileimpl(composerM4427constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4435setimpl(composerM4427constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            int i5 = (i4 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            int i6 = ((432 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 39083370, "C512@22146L10,510@22081L138,515@22228L194:SettingsScreen.kt#2thlc2");
            composer2 = composerStartRestartGroup;
            str2 = str;
            TextKt.m3151TextNvy7gAk(str2, null, copyOtpPalette.m8656getTextPrimary0d7_KjU(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 6).getLabelMedium(), composerStartRestartGroup, i3 & 14, 0, 131066);
            IconKt.m2599Iconww6aTOc(CloseKt.getClose(Icons.Rounded.INSTANCE), "حذف " + str2, SizeKt.m1109size3ABfNKs(Modifier.INSTANCE, Dp.m8144constructorimpl(15)), copyOtpPalette.m8657getTextSecondary0d7_KjU(), composerStartRestartGroup, 384, 0);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.ui.screens.SettingsScreenKt$$ExternalSyntheticLambda17
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SettingsScreenKt.RemovableThemeChip$lambda$1(str2, function0, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit RemovableThemeChip$lambda$1(String str, Function0 function0, int i, Composer composer, int i2) {
        RemovableThemeChip(str, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void SettingsScreen(final AppSettings settings, final boolean z, final boolean z2, final boolean z3, final boolean z4, final Function1<? super AppThemeMode, Unit> onSelectThemeMode, final Function0<Unit> onRequestCorePermissions, final Function0<Unit> onOpenNotificationListenerSettings, final Function1<? super Boolean, Unit> onToggleAutoListenSms, final Function1<? super Boolean, Unit> onToggleNotificationListener, final Function1<? super Boolean, Unit> onToggleKeepOriginalDigits, final Function1<? super Integer, Unit> onSelectAutoClearDelay, final Function1<? super Boolean, Unit> onToggleSilentNotification, final Function1<? super Boolean, Unit> onToggleShowCopyToast, Function1<? super Boolean, Unit> onToggleShowHistoryLog, final Function1<? super String, Unit> onAddIgnoredSender, final Function1<? super String, Unit> onRemoveIgnoredSender, final Function1<? super String, Unit> onAddIgnoredKeyword, final Function1<? super String, Unit> onRemoveIgnoredKeyword, Modifier modifier, Composer composer, final int i, final int i2, final int i3) {
        int i4;
        final Function1<? super Boolean, Unit> function1;
        Composer composer2;
        final Modifier modifier2;
        Function0<ComposeUiNode> function0;
        Intrinsics.checkNotNullParameter(settings, "settings");
        Intrinsics.checkNotNullParameter(onSelectThemeMode, "onSelectThemeMode");
        Intrinsics.checkNotNullParameter(onRequestCorePermissions, "onRequestCorePermissions");
        Intrinsics.checkNotNullParameter(onOpenNotificationListenerSettings, "onOpenNotificationListenerSettings");
        Intrinsics.checkNotNullParameter(onToggleAutoListenSms, "onToggleAutoListenSms");
        Intrinsics.checkNotNullParameter(onToggleNotificationListener, "onToggleNotificationListener");
        Intrinsics.checkNotNullParameter(onToggleKeepOriginalDigits, "onToggleKeepOriginalDigits");
        Intrinsics.checkNotNullParameter(onSelectAutoClearDelay, "onSelectAutoClearDelay");
        Intrinsics.checkNotNullParameter(onToggleSilentNotification, "onToggleSilentNotification");
        Intrinsics.checkNotNullParameter(onToggleShowCopyToast, "onToggleShowCopyToast");
        Intrinsics.checkNotNullParameter(onToggleShowHistoryLog, "onToggleShowHistoryLog");
        Intrinsics.checkNotNullParameter(onAddIgnoredSender, "onAddIgnoredSender");
        Intrinsics.checkNotNullParameter(onRemoveIgnoredSender, "onRemoveIgnoredSender");
        Intrinsics.checkNotNullParameter(onAddIgnoredKeyword, "onAddIgnoredKeyword");
        Intrinsics.checkNotNullParameter(onRemoveIgnoredKeyword, "onRemoveIgnoredKeyword");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1473768097);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(SettingsScreen)N(settings,hasNotificationPermission,hasReceiveSmsPermission,hasReadSmsPermission,isNotificationListenerEnabled,onSelectThemeMode,onRequestCorePermissions,onOpenNotificationListenerSettings,onToggleAutoListenSms,onToggleNotificationListener,onToggleKeepOriginalDigits,onSelectAutoClearDelay,onToggleSilentNotification,onToggleShowCopyToast,onToggleShowHistoryLog,onAddIgnoredSender,onRemoveIgnoredSender,onAddIgnoredKeyword,onRemoveIgnoredKeyword,modifier)93@4217L7,94@4248L31,95@4304L31,97@4385L579,113@5061L21,110@4970L16505:SettingsScreen.kt#2thlc2");
        int i5 = i2;
        if ((i & 6) == 0) {
            i4 = i | ((i & 8) == 0 ? composerStartRestartGroup.changed(settings) : composerStartRestartGroup.changedInstance(settings) ? 4 : 2);
        } else {
            i4 = i;
        }
        if ((i & 48) == 0) {
            i4 |= composerStartRestartGroup.changed(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i4 |= composerStartRestartGroup.changed(z2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i4 |= composerStartRestartGroup.changed(z3) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i4 |= composerStartRestartGroup.changed(z4) ? 16384 : 8192;
        }
        if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(onSelectThemeMode) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(onRequestCorePermissions) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(onOpenNotificationListenerSettings) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(onToggleAutoListenSms) ? 67108864 : GroupFlagsKt.HasAuxSlotFlag;
        }
        if ((i & 805306368) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(onToggleNotificationListener) ? GroupFlagsKt.HasMovableContentFlag : GroupFlagsKt.IsMovableContentFlag;
        }
        int i6 = i4;
        if ((i2 & 6) == 0) {
            i5 |= composerStartRestartGroup.changedInstance(onToggleKeepOriginalDigits) ? 4 : 2;
        }
        if ((i2 & 48) == 0) {
            i5 |= composerStartRestartGroup.changedInstance(onSelectAutoClearDelay) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i5 |= composerStartRestartGroup.changedInstance(onToggleSilentNotification) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i5 |= composerStartRestartGroup.changedInstance(onToggleShowCopyToast) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i5 |= composerStartRestartGroup.changedInstance(onToggleShowHistoryLog) ? 16384 : 8192;
        }
        if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            i5 |= composerStartRestartGroup.changedInstance(onAddIgnoredSender) ? 131072 : 65536;
        }
        if ((1572864 & i2) == 0) {
            i5 |= composerStartRestartGroup.changedInstance(onRemoveIgnoredSender) ? 1048576 : 524288;
        }
        if ((12582912 & i2) == 0) {
            i5 |= composerStartRestartGroup.changedInstance(onAddIgnoredKeyword) ? 8388608 : 4194304;
        }
        if ((100663296 & i2) == 0) {
            i5 |= composerStartRestartGroup.changedInstance(onRemoveIgnoredKeyword) ? 67108864 : GroupFlagsKt.HasAuxSlotFlag;
        }
        int i7 = i3 & 524288;
        if (i7 != 0) {
            i5 |= 805306368;
        } else if ((i2 & 805306368) == 0) {
            i5 |= composerStartRestartGroup.changed(modifier) ? GroupFlagsKt.HasMovableContentFlag : GroupFlagsKt.IsMovableContentFlag;
        }
        int i8 = i5;
        if (composerStartRestartGroup.shouldExecute(((i6 & 306783379) == 306783378 && (306783379 & i8) == 306783378) ? false : true, i6 & 1)) {
            Modifier.Companion companion = i7 != 0 ? Modifier.INSTANCE : modifier;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1473768097, i6, i8, "com.example.ui.screens.SettingsScreen (SettingsScreen.kt:92)");
            }
            ProvidableCompositionLocal<CopyOtpPalette> localCopyOtpPalette = ThemeKt.getLocalCopyOtpPalette();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localCopyOtpPalette);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final CopyOtpPalette copyOtpPalette = (CopyOtpPalette) objConsume;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1048097374, "CC(remember):SettingsScreen.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final MutableState mutableState = (MutableState) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1048099166, "CC(remember):SettingsScreen.kt#9igjgp");
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                composer2 = composerStartRestartGroup;
                MutableState mutableStateMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default);
                objRememberedValue2 = mutableStateMutableStateOf$default;
            } else {
                composer2 = composerStartRestartGroup;
            }
            final MutableState mutableState2 = (MutableState) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composer2);
            OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.INSTANCE;
            long jM8654getInsetSurface0d7_KjU = copyOtpPalette.m8654getInsetSurface0d7_KjU();
            long jM8654getInsetSurface0d7_KjU2 = copyOtpPalette.m8654getInsetSurface0d7_KjU();
            long jM8640getAccentBlue0d7_KjU = copyOtpPalette.m8640getAccentBlue0d7_KjU();
            long jM8646getBorderHairline0d7_KjU = copyOtpPalette.m8646getBorderHairline0d7_KjU();
            long jM8656getTextPrimary0d7_KjU = copyOtpPalette.m8656getTextPrimary0d7_KjU();
            long jM8656getTextPrimary0d7_KjU2 = copyOtpPalette.m8656getTextPrimary0d7_KjU();
            long jM8640getAccentBlue0d7_KjU2 = copyOtpPalette.m8640getAccentBlue0d7_KjU();
            long jM8657getTextSecondary0d7_KjU = copyOtpPalette.m8657getTextSecondary0d7_KjU();
            long jM8657getTextSecondary0d7_KjU2 = copyOtpPalette.m8657getTextSecondary0d7_KjU();
            long jM5305copywmQWz5c = Color.m5305copywmQWz5c(jM8657getTextSecondary0d7_KjU2, (14 & 1) != 0 ? Color.m5309getAlphaimpl(jM8657getTextSecondary0d7_KjU2) : 0.6f, (14 & 2) != 0 ? Color.m5313getRedimpl(jM8657getTextSecondary0d7_KjU2) : 0.0f, (14 & 4) != 0 ? Color.m5312getGreenimpl(jM8657getTextSecondary0d7_KjU2) : 0.0f, (14 & 8) != 0 ? Color.m5310getBlueimpl(jM8657getTextSecondary0d7_KjU2) : 0.0f);
            long jM8657getTextSecondary0d7_KjU3 = copyOtpPalette.m8657getTextSecondary0d7_KjU();
            final TextFieldColors textFieldColorsM2787colors0hiis_0 = outlinedTextFieldDefaults.m2787colors0hiis_0(jM8656getTextPrimary0d7_KjU, jM8656getTextPrimary0d7_KjU2, 0L, 0L, jM8654getInsetSurface0d7_KjU, jM8654getInsetSurface0d7_KjU2, 0L, 0L, 0L, 0L, null, jM8640getAccentBlue0d7_KjU, jM8646getBorderHairline0d7_KjU, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, jM8640getAccentBlue0d7_KjU2, jM8657getTextSecondary0d7_KjU, 0L, 0L, jM5305copywmQWz5c, Color.m5305copywmQWz5c(jM8657getTextSecondary0d7_KjU3, (14 & 1) != 0 ? Color.m5309getAlphaimpl(jM8657getTextSecondary0d7_KjU3) : 0.6f, (14 & 2) != 0 ? Color.m5313getRedimpl(jM8657getTextSecondary0d7_KjU3) : 0.0f, (14 & 4) != 0 ? Color.m5312getGreenimpl(jM8657getTextSecondary0d7_KjU3) : 0.0f, (14 & 8) != 0 ? Color.m5310getBlueimpl(jM8657getTextSecondary0d7_KjU3) : 0.0f), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, 0, 0, 3072, 1719658444, 4095);
            Composer composer3 = composer2;
            Modifier modifier3 = companion;
            Modifier modifierM1043paddingVpY3zN4 = PaddingKt.m1043paddingVpY3zN4(ScrollKt.verticalScroll$default(SizeKt.fillMaxSize$default(companion, 0.0f, 1, null), ScrollKt.rememberScrollState(0, composer3, 0, 1), false, null, false, 14, null), Dp.m8144constructorimpl(16), Dp.m8144constructorimpl(10));
            Arrangement.HorizontalOrVertical horizontalOrVerticalM734spacedBy0680j_4 = Arrangement.INSTANCE.m734spacedBy0680j_4(Dp.m8144constructorimpl(14));
            ComposerKt.sourceInformationMarkerStart(composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM734spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer3, ((48 >> 3) & 14) | ((48 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
            CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, modifierM1043paddingVpY3zN4);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int i9 = ((((48 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp");
            if (!(composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer3.startReusableNode();
            if (composer3.getInserting()) {
                function0 = constructor;
                composer3.createNode(function0);
            } else {
                function0 = constructor;
                composer3.useNode();
            }
            Composer composerM4427constructorimpl = Updater.m4427constructorimpl(composer3);
            Updater.m4435setimpl(composerM4427constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4435setimpl(composerM4427constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4435setimpl(composerM4427constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4433reconcileimpl(composerM4427constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4435setimpl(composerM4427constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            int i10 = (i9 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i11 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer3, -1083028641, "C120@5342L1770,117@5218L1894,162@7243L4248,159@7122L4369,255@11617L3894,252@11501L4010,344@15647L943,341@15521L1069,372@16731L4253,369@16600L4384,481@21110L308,478@20994L424,489@21428L41:SettingsScreen.kt#2thlc2");
            SettingsSectionCard("ظاهر برنامه (حالت شب و روز)", PaletteKt.getPalette(Icons.Outlined.INSTANCE), ComposableLambdaKt.rememberComposableLambda(1653025044, true, new Function3() { // from class: com.example.ui.screens.SettingsScreenKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return SettingsScreenKt.SettingsScreen$lambda$6$0(settings, copyOtpPalette, onSelectThemeMode, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer3, 54), composer3, 390);
            SettingsSectionCard("شنود خودکار پیامک و اعلان\u200cها", SmsKt.getSms(Icons.Outlined.INSTANCE), ComposableLambdaKt.rememberComposableLambda(-420722691, true, new Function3() { // from class: com.example.ui.screens.SettingsScreenKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return SettingsScreenKt.SettingsScreen$lambda$6$1(settings, onToggleAutoListenSms, z2, z3, z, copyOtpPalette, onToggleNotificationListener, onRequestCorePermissions, z4, onOpenNotificationListenerSettings, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer3, 54), composer3, 390);
            SettingsSectionCard("قالب اعداد و حافظه موقت", PinKt.getPin(Icons.Outlined.INSTANCE), ComposableLambdaKt.rememberComposableLambda(1150512092, true, new Function3() { // from class: com.example.ui.screens.SettingsScreenKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return SettingsScreenKt.SettingsScreen$lambda$6$2(settings, onToggleKeepOriginalDigits, copyOtpPalette, onToggleShowCopyToast, onSelectAutoClearDelay, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer3, 54), composer3, 390);
            function1 = onToggleShowHistoryLog;
            SettingsSectionCard("اعلان\u200cها و تاریخچه محلی", NotificationsKt.getNotifications(Icons.Outlined.INSTANCE), ComposableLambdaKt.rememberComposableLambda(-1573220421, true, new Function3() { // from class: com.example.ui.screens.SettingsScreenKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return SettingsScreenKt.SettingsScreen$lambda$6$3(settings, onToggleSilentNotification, copyOtpPalette, function1, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer3, 54), composer3, 390);
            SettingsSectionCard("فهرست نادیده\u200cگرفتن (فیلتر مسدودسازی)", BlockKt.getBlock(Icons.Outlined.INSTANCE), ComposableLambdaKt.rememberComposableLambda(-1985638, true, new Function3() { // from class: com.example.ui.screens.SettingsScreenKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return SettingsScreenKt.SettingsScreen$lambda$6$4(copyOtpPalette, settings, textFieldColorsM2787colors0hiis_0, onAddIgnoredSender, mutableState, onRemoveIgnoredSender, onAddIgnoredKeyword, mutableState2, onRemoveIgnoredKeyword, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer3, 54), composer3, 390);
            SettingsSectionCard("امنیت و حریم خصوصی", SecurityKt.getSecurity(Icons.Outlined.INSTANCE), ComposableLambdaKt.rememberComposableLambda(1569249145, true, new Function3() { // from class: com.example.ui.screens.SettingsScreenKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return SettingsScreenKt.SettingsScreen$lambda$6$5(copyOtpPalette, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer3, 54), composer3, 390);
            SpacerKt.Spacer(SizeKt.m1095height3ABfNKs(Modifier.INSTANCE, Dp.m8144constructorimpl(16)), composer3, 6);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier2 = modifier3;
        } else {
            function1 = onToggleShowHistoryLog;
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
            modifier2 = modifier;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.ui.screens.SettingsScreenKt$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SettingsScreenKt.SettingsScreen$lambda$7(settings, z, z2, z3, z4, onSelectThemeMode, onRequestCorePermissions, onOpenNotificationListenerSettings, onToggleAutoListenSms, onToggleNotificationListener, onToggleKeepOriginalDigits, onSelectAutoClearDelay, onToggleSilentNotification, onToggleShowCopyToast, function1, onAddIgnoredSender, onRemoveIgnoredSender, onAddIgnoredKeyword, onRemoveIgnoredKeyword, modifier2, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final String SettingsScreen$lambda$1(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final String SettingsScreen$lambda$4(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsScreen$lambda$6$0(AppSettings appSettings, CopyOtpPalette copyOtpPalette, Function1 function1, ColumnScope SettingsSectionCard, Composer composer, int i) {
        Function0<ComposeUiNode> function0;
        Function0<ComposeUiNode> function02;
        final Function1 function12 = function1;
        Intrinsics.checkNotNullParameter(SettingsSectionCard, "$this$SettingsSectionCard");
        ComposerKt.sourceInformation(composer, "C121@5356L1746:SettingsScreen.kt#2thlc2");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1653025044, i, -1, "com.example.ui.screens.SettingsScreen.<anonymous>.<anonymous> (SettingsScreen.kt:121)");
            }
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM734spacedBy0680j_4 = Arrangement.INSTANCE.m734spacedBy0680j_4(Dp.m8144constructorimpl(8));
            Composer composer2 = composer;
            ComposerKt.sourceInformationMarkerStart(composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM734spacedBy0680j_4, Alignment.INSTANCE.getTop(), composer2, ((54 >> 3) & 14) | ((54 >> 3) & 112));
            Composer composer3 = composer2;
            ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
            int i2 = 0;
            CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, modifierFillMaxWidth$default);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int i3 = ((((54 << 3) & 112) << 6) & 896) | 6;
            int i4 = 6;
            String str = "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp";
            ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp");
            if (!(composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer3.startReusableNode();
            if (composer3.getInserting()) {
                function0 = constructor;
                composer3.createNode(function0);
            } else {
                function0 = constructor;
                composer3.useNode();
            }
            Composer composerM4427constructorimpl = Updater.m4427constructorimpl(composer3);
            Updater.m4435setimpl(composerM4427constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4435setimpl(composerM4427constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4435setimpl(composerM4427constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4433reconcileimpl(composerM4427constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4435setimpl(composerM4427constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            int i5 = (i3 >> 6) & 14;
            Composer composer4 = composer3;
            boolean z = false;
            ComposerKt.sourceInformationMarkerStart(composer4, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i6 = ((54 >> 6) & 112) | 6;
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer4, -257783005, "C:SettingsScreen.kt#2thlc2");
            List listListOf = CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to(AppThemeMode.DARK, "حالت شب"), TuplesKt.to(AppThemeMode.LIGHT, "حالت روز"), TuplesKt.to(AppThemeMode.SYSTEM, "سیستم")});
            composer4.startReplaceGroup(961522905);
            ComposerKt.sourceInformation(composer4, "*143@6442L27,132@5852L1218");
            List<Pair> list = listListOf;
            for (Pair pair : list) {
                List list2 = listListOf;
                final AppThemeMode appThemeMode = (AppThemeMode) pair.component1();
                String str2 = (String) pair.component2();
                List list3 = list;
                int i7 = appSettings.getThemeMode() == appThemeMode ? 1 : i2;
                boolean z2 = z;
                CompositionLocalMap compositionLocalMap = currentCompositionLocalMap;
                Composer composer5 = composer3;
                Arrangement.HorizontalOrVertical horizontalOrVertical = horizontalOrVerticalM734spacedBy0680j_4;
                Composer composer6 = composer2;
                Modifier modifierM291borderxT4_qwU = BorderKt.m291borderxT4_qwU(BackgroundKt.m280backgroundbw27NRU$default(ClipKt.clip(SizeKt.m1097heightInVpY3zN4$default(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), Dp.m8144constructorimpl(48), 0.0f, 2, null), RoundedCornerShapeKt.m1372RoundedCornerShape0680j_4(Dp.m8144constructorimpl(10))), i7 != 0 ? ColorKt.getElectricBlue() : copyOtpPalette.m8655getPillSurface0d7_KjU(), null, 2, null), Dp.m8144constructorimpl(1), i7 != 0 ? copyOtpPalette.m8640getAccentBlue0d7_KjU() : copyOtpPalette.m8646getBorderHairline0d7_KjU(), RoundedCornerShapeKt.m1372RoundedCornerShape0680j_4(Dp.m8144constructorimpl(10)));
                ComposerKt.sourceInformationMarkerStart(composer4, 1099503564, "CC(remember):SettingsScreen.kt#9igjgp");
                boolean zChanged = composer4.changed(function12) | composer4.changed(appThemeMode.ordinal());
                Composer composer7 = composer4;
                Object objRememberedValue = composer7.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    Function0 function03 = new Function0() { // from class: com.example.ui.screens.SettingsScreenKt$$ExternalSyntheticLambda14
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SettingsScreenKt.SettingsScreen$lambda$6$0$0$0$0$0(function12, appThemeMode);
                        }
                    };
                    composer7.updateRememberedValue(function03);
                    objRememberedValue = function03;
                }
                ComposerKt.sourceInformationMarkerEnd(composer4);
                Modifier modifierM1043paddingVpY3zN4 = PaddingKt.m1043paddingVpY3zN4(TestTagKt.testTag(ClickableKt.m315clickableoSLSa3U$default(modifierM291borderxT4_qwU, false, null, null, null, (Function0) objRememberedValue, 15, null), "theme_mode_" + appThemeMode.getValue()), Dp.m8144constructorimpl(8), Dp.m8144constructorimpl(10));
                Alignment center = Alignment.INSTANCE.getCenter();
                Composer composer8 = composer4;
                ComposerKt.sourceInformationMarkerStart(composer8, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                ComposerKt.sourceInformationMarkerStart(composer8, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
                int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer8, i2));
                CompositionLocalMap currentCompositionLocalMap2 = composer8.getCurrentCompositionLocalMap();
                Composer composer9 = composer4;
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer8, modifierM1043paddingVpY3zN4);
                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                int i8 = ((((48 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer8, -553112988, str);
                if (!(composer8.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer8.startReusableNode();
                if (composer8.getInserting()) {
                    function02 = constructor2;
                    composer8.createNode(function02);
                } else {
                    function02 = constructor2;
                    composer8.useNode();
                }
                Composer composerM4427constructorimpl2 = Updater.m4427constructorimpl(composer8);
                String str3 = str;
                Updater.m4435setimpl(composerM4427constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4435setimpl(composerM4427constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4435setimpl(composerM4427constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4433reconcileimpl(composerM4427constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4435setimpl(composerM4427constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                int i9 = (i8 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer8, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                int i10 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer8, 575233934, "C150@6816L10,148@6718L330:SettingsScreen.kt#2thlc2");
                int i11 = i4;
                TextStyle labelLarge = MaterialTheme.INSTANCE.getTypography(composer8, i11).getLabelLarge();
                FontWeight.Companion companion = FontWeight.INSTANCE;
                TextKt.m3151TextNvy7gAk(str2, null, i7 != 0 ? Color.INSTANCE.m5344getWhite0d7_KjU() : copyOtpPalette.m8657getTextSecondary0d7_KjU(), null, 0L, null, i7 != 0 ? companion.getBold() : companion.getMedium(), null, 0L, null, null, 0L, 0, false, 0, 0, null, labelLarge, composer8, 0, 0, 131002);
                ComposerKt.sourceInformationMarkerEnd(composer8);
                ComposerKt.sourceInformationMarkerEnd(composer8);
                composer8.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer8);
                ComposerKt.sourceInformationMarkerEnd(composer8);
                ComposerKt.sourceInformationMarkerEnd(composer8);
                function12 = function1;
                i4 = i11;
                composer3 = composer5;
                horizontalOrVerticalM734spacedBy0680j_4 = horizontalOrVertical;
                z = z2;
                currentCompositionLocalMap = compositionLocalMap;
                listListOf = list2;
                list = list3;
                composer2 = composer6;
                composer4 = composer9;
                str = str3;
                i2 = 0;
            }
            Composer composer10 = composer4;
            composer10.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer10);
            ComposerKt.sourceInformationMarkerEnd(composer4);
            composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsScreen$lambda$6$0$0$0$0$0(Function1 function1, AppThemeMode appThemeMode) {
        function1.invoke(appThemeMode);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0500  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x050c  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0512  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0581  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0584  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x058a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x058d  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x062e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit SettingsScreen$lambda$6$1(com.example.data.settings.AppSettings r93, kotlin.jvm.functions.Function1 r94, boolean r95, boolean r96, boolean r97, com.example.ui.theme.CopyOtpPalette r98, kotlin.jvm.functions.Function1 r99, kotlin.jvm.functions.Function0 r100, boolean r101, kotlin.jvm.functions.Function0 r102, androidx.compose.foundation.layout.ColumnScope r103, androidx.compose.runtime.Composer r104, int r105) {
        /*
            Method dump skipped, instructions count: 1592
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.screens.SettingsScreenKt.SettingsScreen$lambda$6$1(com.example.data.settings.AppSettings, kotlin.jvm.functions.Function1, boolean, boolean, boolean, com.example.ui.theme.CopyOtpPalette, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, boolean, kotlin.jvm.functions.Function0, androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsScreen$lambda$6$2(AppSettings appSettings, Function1 function1, CopyOtpPalette copyOtpPalette, Function1 function12, Function1 function13, ColumnScope SettingsSectionCard, Composer composer, int i) {
        Function0<ComposeUiNode> function0;
        Function0<ComposeUiNode> function02;
        Function0<ComposeUiNode> function03;
        Function0<ComposeUiNode> function04;
        final Function1 function14 = function13;
        Intrinsics.checkNotNullParameter(SettingsSectionCard, "$this$SettingsSectionCard");
        ComposerKt.sourceInformation(composer, "C256@11631L504,268@12149L49,270@12212L2890,330@15116L49,332@15179L322:SettingsScreen.kt#2thlc2");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1150512092, i, -1, "com.example.ui.screens.SettingsScreen.<anonymous>.<anonymous> (SettingsScreen.kt:256)");
            }
            SettingsSwitchRow("حفظ ارقام فارسی/عربی اصلی", appSettings.getKeepOriginalDigits() ? "ارقام پیامک بدون تغییر کپی می\u200cشوند (۱۲۳۴۵۶)" : "تبدیل خودکار ارقام فارسی و عربی به انگلیسی (123456)", appSettings.getKeepOriginalDigits(), function1, "switch_keep_original_digits", null, composer, 24582, 32);
            DividerKt.m2478HorizontalDivider9IZ8Weo(null, 0.0f, copyOtpPalette.m8646getBorderHairline0d7_KjU(), composer, 0, 3);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM734spacedBy0680j_4 = Arrangement.INSTANCE.m734spacedBy0680j_4(Dp.m8144constructorimpl(8));
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM734spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer, ((48 >> 3) & 14) | ((48 >> 3) & 112));
            Modifier.Companion companion2 = companion;
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, companion2);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int i2 = ((((48 << 3) & 112) << 6) & 896) | 6;
            String str = "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp";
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
            Updater.m4435setimpl(composerM4427constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4435setimpl(composerM4427constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4435setimpl(composerM4427constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4433reconcileimpl(composerM4427constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4435setimpl(composerM4427constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            int i3 = (i2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i4 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer, -633833376, "C271@12287L677,289@13129L10,287@12981L237,292@13235L1853:SettingsScreen.kt#2thlc2");
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM734spacedBy0680j_42 = Arrangement.INSTANCE.m734spacedBy0680j_4(Dp.m8144constructorimpl(8));
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier.Companion companion3 = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM734spacedBy0680j_42, centerVertically, composer, ((432 >> 3) & 14) | ((432 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, companion3);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int i5 = ((((432 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                function02 = constructor2;
                composer.createNode(function02);
            } else {
                function02 = constructor2;
                composer.useNode();
            }
            Composer composerM4427constructorimpl2 = Updater.m4427constructorimpl(composer);
            Updater.m4435setimpl(composerM4427constructorimpl2, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4435setimpl(composerM4427constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4435setimpl(composerM4427constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4433reconcileimpl(composerM4427constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4435setimpl(composerM4427constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            int i6 = (i5 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            int i7 = ((432 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer, 1995635026, "C275@12471L245,283@12850L10,281@12737L209:SettingsScreen.kt#2thlc2");
            IconKt.m2599Iconww6aTOc(TimerKt.getTimer(Icons.Outlined.INSTANCE), (String) null, SizeKt.m1109size3ABfNKs(Modifier.INSTANCE, Dp.m8144constructorimpl(18)), copyOtpPalette.m8640getAccentBlue0d7_KjU(), composer, 432, 0);
            TextKt.m3151TextNvy7gAk("پاک\u200cسازی خودکار حافظه موقت", null, copyOtpPalette.m8656getTextPrimary0d7_KjU(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, 6).getTitleSmall(), composer, 6, 0, 131066);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            TextKt.m3151TextNvy7gAk("کد کپی\u200cشده پس از زمان انتخابی به\u200cصورت خودکار از کلیپ\u200cبورد پاک می\u200cشود.", null, copyOtpPalette.m8657getTextSecondary0d7_KjU(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, 6).getBodySmall(), composer, 6, 0, 131066);
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM734spacedBy0680j_43 = Arrangement.INSTANCE.m734spacedBy0680j_4(Dp.m8144constructorimpl(8));
            Composer composer2 = composer;
            ComposerKt.sourceInformationMarkerStart(composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(horizontalOrVerticalM734spacedBy0680j_43, Alignment.INSTANCE.getTop(), composer2, ((54 >> 3) & 14) | ((54 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap3 = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer2, modifierFillMaxWidth$default);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            int i8 = ((((54 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp");
            if (!(composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer2.startReusableNode();
            if (composer2.getInserting()) {
                function03 = constructor3;
                composer2.createNode(function03);
            } else {
                function03 = constructor3;
                composer2.useNode();
            }
            Composer composerM4427constructorimpl3 = Updater.m4427constructorimpl(composer2);
            MeasurePolicy measurePolicy = measurePolicyRowMeasurePolicy2;
            Updater.m4435setimpl(composerM4427constructorimpl3, measurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4435setimpl(composerM4427constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4435setimpl(composerM4427constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4433reconcileimpl(composerM4427constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4435setimpl(composerM4427constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            int i9 = (i8 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i10 = ((54 >> 6) & 112) | 6;
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            Composer composer3 = composer2;
            ComposerKt.sourceInformationMarkerStart(composer3, 982344343, "C:SettingsScreen.kt#2thlc2");
            List listListOf = CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to(30, "۳۰ ثانیه"), TuplesKt.to(60, "۶۰ ثانیه"), TuplesKt.to(0, "هرگز")});
            composer3.startReplaceGroup(1001525804);
            ComposerKt.sourceInformation(composer3, "*314@14368L35,303@13734L1314");
            List<Pair> list = listListOf;
            for (Pair pair : list) {
                List list2 = listListOf;
                final int iIntValue = ((Number) pair.component1()).intValue();
                String str2 = (String) pair.component2();
                List list3 = list;
                boolean z = appSettings.getAutoClearDelaySeconds() == iIntValue;
                int i11 = i10;
                Modifier modifier = modifierMaterializeModifier3;
                MeasurePolicy measurePolicy2 = measurePolicy;
                Composer composer4 = composer2;
                Modifier.Companion companion4 = companion2;
                Modifier modifierM291borderxT4_qwU = BorderKt.m291borderxT4_qwU(BackgroundKt.m280backgroundbw27NRU$default(ClipKt.clip(SizeKt.m1097heightInVpY3zN4$default(RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null), Dp.m8144constructorimpl(48), 0.0f, 2, null), RoundedCornerShapeKt.m1372RoundedCornerShape0680j_4(Dp.m8144constructorimpl(10))), z ? ColorKt.getElectricBlue() : copyOtpPalette.m8655getPillSurface0d7_KjU(), null, 2, null), Dp.m8144constructorimpl(1), z ? copyOtpPalette.m8640getAccentBlue0d7_KjU() : copyOtpPalette.m8646getBorderHairline0d7_KjU(), RoundedCornerShapeKt.m1372RoundedCornerShape0680j_4(Dp.m8144constructorimpl(10)));
                ComposerKt.sourceInformationMarkerStart(composer3, -2124469559, "CC(remember):SettingsScreen.kt#9igjgp");
                boolean zChanged = composer3.changed(function14) | composer3.changed(iIntValue);
                Composer composer5 = composer3;
                Object objRememberedValue = composer5.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    Function0 function05 = new Function0() { // from class: com.example.ui.screens.SettingsScreenKt$$ExternalSyntheticLambda13
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SettingsScreenKt.SettingsScreen$lambda$6$2$0$1$0$0$0(function14, iIntValue);
                        }
                    };
                    composer5.updateRememberedValue(function05);
                    objRememberedValue = function05;
                }
                ComposerKt.sourceInformationMarkerEnd(composer3);
                Modifier modifierM1043paddingVpY3zN4 = PaddingKt.m1043paddingVpY3zN4(TestTagKt.testTag(ClickableKt.m315clickableoSLSa3U$default(modifierM291borderxT4_qwU, false, null, null, null, (Function0) objRememberedValue, 15, null), "autoclear_chip_" + iIntValue), Dp.m8144constructorimpl(10), Dp.m8144constructorimpl(10));
                Alignment center = Alignment.INSTANCE.getCenter();
                Composer composer6 = composer3;
                ComposerKt.sourceInformationMarkerStart(composer6, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                ComposerKt.sourceInformationMarkerStart(composer6, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
                int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer6, 0));
                CompositionLocalMap currentCompositionLocalMap4 = composer6.getCurrentCompositionLocalMap();
                Composer composer7 = composer3;
                Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composer6, modifierM1043paddingVpY3zN4);
                Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                int i12 = ((((48 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer6, -553112988, str);
                if (!(composer6.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer6.startReusableNode();
                if (composer6.getInserting()) {
                    function04 = constructor4;
                    composer6.createNode(function04);
                } else {
                    function04 = constructor4;
                    composer6.useNode();
                }
                Composer composerM4427constructorimpl4 = Updater.m4427constructorimpl(composer6);
                String str3 = str;
                Updater.m4435setimpl(composerM4427constructorimpl4, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4435setimpl(composerM4427constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4435setimpl(composerM4427constructorimpl4, Integer.valueOf(iHashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4433reconcileimpl(composerM4427constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4435setimpl(composerM4427constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                int i13 = (i12 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer6, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                int i14 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer6, -1956191259, "C321@14778L10,319@14672L350:SettingsScreen.kt#2thlc2");
                TextStyle labelLarge = MaterialTheme.INSTANCE.getTypography(composer6, 6).getLabelLarge();
                FontWeight.Companion companion5 = FontWeight.INSTANCE;
                TextKt.m3151TextNvy7gAk(str2, null, z ? Color.INSTANCE.m5344getWhite0d7_KjU() : copyOtpPalette.m8657getTextSecondary0d7_KjU(), null, 0L, null, z ? companion5.getBold() : companion5.getMedium(), null, 0L, null, null, 0L, 0, false, 0, 0, null, labelLarge, composer6, 0, 0, 131002);
                ComposerKt.sourceInformationMarkerEnd(composer6);
                ComposerKt.sourceInformationMarkerEnd(composer6);
                composer6.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer6);
                ComposerKt.sourceInformationMarkerEnd(composer6);
                ComposerKt.sourceInformationMarkerEnd(composer6);
                function14 = function13;
                measurePolicy = measurePolicy2;
                composer2 = composer4;
                i10 = i11;
                modifierMaterializeModifier3 = modifier;
                listListOf = list2;
                list = list3;
                companion2 = companion4;
                composer3 = composer7;
                str = str3;
            }
            Composer composer8 = composer3;
            composer8.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer8);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            DividerKt.m2478HorizontalDivider9IZ8Weo(null, 0.0f, copyOtpPalette.m8646getBorderHairline0d7_KjU(), composer, 0, 3);
            SettingsSwitchRow("نمایش پیغام تأیید کپی (Toast)", "نمایش پیام کوتاه «کد ... کپی شد» هنگام کپی خودکار", appSettings.getShowCopyToast(), function12, "switch_show_toast", null, composer, 24630, 32);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsScreen$lambda$6$2$0$1$0$0$0(Function1 function1, int i) {
        function1.invoke(Integer.valueOf(i));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsScreen$lambda$6$3(AppSettings appSettings, Function1 function1, CopyOtpPalette copyOtpPalette, Function1 function12, ColumnScope SettingsSectionCard, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(SettingsSectionCard, "$this$SettingsSectionCard");
        ComposerKt.sourceInformation(composer, "C345@15661L464,357@16139L49,359@16202L378:SettingsScreen.kt#2thlc2");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1573220421, i, -1, "com.example.ui.screens.SettingsScreen.<anonymous>.<anonymous> (SettingsScreen.kt:345)");
            }
            SettingsSwitchRow("اعلان بی\u200cصدا", appSettings.getSilentNotification() ? "نمایش اعلان بدون صدا و لرزش" : "نمایش اعلان فوری در بالای صفحه (Heads-up)", appSettings.getSilentNotification(), function1, "switch_silent_notification", null, composer, 24582, 32);
            DividerKt.m2478HorizontalDivider9IZ8Weo(null, 0.0f, copyOtpPalette.m8646getBorderHairline0d7_KjU(), composer, 0, 3);
            SettingsSwitchRow("نمایش و ذخیره تاریخچه کدها", "نگهداری ۲۰ کد استخراج\u200cشده اخیر فقط در حافظه دستگاه", appSettings.getShowHistoryLog(), function12, "switch_show_history", HistoryKt.getHistory(Icons.Outlined.INSTANCE), composer, 24630, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0306  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0367  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x040b  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0417  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x041d  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x04d5  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x04e9  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0556  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0564  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x05d3  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0624  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0637  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit SettingsScreen$lambda$6$4(final com.example.ui.theme.CopyOtpPalette r104, final com.example.data.settings.AppSettings r105, androidx.compose.material3.TextFieldColors r106, final kotlin.jvm.functions.Function1 r107, final androidx.compose.runtime.MutableState r108, final kotlin.jvm.functions.Function1 r109, final kotlin.jvm.functions.Function1 r110, androidx.compose.runtime.MutableState r111, final kotlin.jvm.functions.Function1 r112, androidx.compose.foundation.layout.ColumnScope r113, androidx.compose.runtime.Composer r114, int r115) {
        /*
            Method dump skipped, instructions count: 1603
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.screens.SettingsScreenKt.SettingsScreen$lambda$6$4(com.example.ui.theme.CopyOtpPalette, com.example.data.settings.AppSettings, androidx.compose.material3.TextFieldColors, kotlin.jvm.functions.Function1, androidx.compose.runtime.MutableState, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, androidx.compose.runtime.MutableState, kotlin.jvm.functions.Function1, androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsScreen$lambda$6$4$0$0$0(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsScreen$lambda$6$4$0$1$0(Function1 function1, MutableState mutableState) {
        if (!StringsKt.isBlank(SettingsScreen$lambda$1(mutableState))) {
            function1.invoke(SettingsScreen$lambda$1(mutableState));
            mutableState.setValue("");
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsScreen$lambda$6$4$0$2(CopyOtpPalette copyOtpPalette, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C405@18141L206:SettingsScreen.kt#2thlc2");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2094071196, i, -1, "com.example.ui.screens.SettingsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SettingsScreen.kt:405)");
            }
            IconKt.m2599Iconww6aTOc(AddKt.getAdd(Icons.Rounded.INSTANCE), "افزودن فرستنده مسدودشده", (Modifier) null, copyOtpPalette.m8640getAccentBlue0d7_KjU(), composer, 48, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsScreen$lambda$6$4$1(AppSettings appSettings, final Function1 function1, FlowRowScope FlowRow, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(FlowRow, "$this$FlowRow");
        ComposerKt.sourceInformation(composer, "C*421@18822L33,419@18720L161:SettingsScreen.kt#2thlc2");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1907867110, i, -1, "com.example.ui.screens.SettingsScreen.<anonymous>.<anonymous>.<anonymous> (SettingsScreen.kt:418)");
            }
            for (final String str : CollectionsKt.sorted(appSettings.getIgnoredSenders())) {
                ComposerKt.sourceInformationMarkerStart(composer, -909291189, "CC(remember):SettingsScreen.kt#9igjgp");
                boolean zChanged = composer.changed(function1) | composer.changed(str);
                Object objRememberedValue = composer.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    Object obj = new Function0() { // from class: com.example.ui.screens.SettingsScreenKt$$ExternalSyntheticLambda16
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SettingsScreenKt.SettingsScreen$lambda$6$4$1$0$0$0(function1, str);
                        }
                    };
                    composer.updateRememberedValue(obj);
                    objRememberedValue = obj;
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                RemovableThemeChip(str, (Function0) objRememberedValue, composer, 0);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsScreen$lambda$6$4$1$0$0$0(Function1 function1, String str) {
        function1.invoke(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsScreen$lambda$6$4$2$0$0(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsScreen$lambda$6$4$2$1$0(Function1 function1, MutableState mutableState) {
        if (!StringsKt.isBlank(SettingsScreen$lambda$4(mutableState))) {
            function1.invoke(SettingsScreen$lambda$4(mutableState));
            mutableState.setValue("");
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsScreen$lambda$6$4$2$2(CopyOtpPalette copyOtpPalette, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C455@20173L207:SettingsScreen.kt#2thlc2");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(557118163, i, -1, "com.example.ui.screens.SettingsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SettingsScreen.kt:455)");
            }
            IconKt.m2599Iconww6aTOc(AddKt.getAdd(Icons.Rounded.INSTANCE), "افزودن کلیدواژه مسدودشده", (Modifier) null, copyOtpPalette.m8640getAccentBlue0d7_KjU(), composer, 48, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsScreen$lambda$6$4$3(AppSettings appSettings, final Function1 function1, FlowRowScope FlowRow, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(FlowRow, "$this$FlowRow");
        ComposerKt.sourceInformation(composer, "C*471@20859L35,469@20756L164:SettingsScreen.kt#2thlc2");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1309863983, i, -1, "com.example.ui.screens.SettingsScreen.<anonymous>.<anonymous>.<anonymous> (SettingsScreen.kt:468)");
            }
            for (final String str : CollectionsKt.sorted(appSettings.getIgnoredKeywords())) {
                ComposerKt.sourceInformationMarkerStart(composer, -1465927292, "CC(remember):SettingsScreen.kt#9igjgp");
                boolean zChanged = composer.changed(function1) | composer.changed(str);
                Object objRememberedValue = composer.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    Object obj = new Function0() { // from class: com.example.ui.screens.SettingsScreenKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SettingsScreenKt.SettingsScreen$lambda$6$4$3$0$0$0(function1, str);
                        }
                    };
                    composer.updateRememberedValue(obj);
                    objRememberedValue = obj;
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                RemovableThemeChip(str, (Function0) objRememberedValue, composer, 0);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsScreen$lambda$6$4$3$0$0$0(Function1 function1, String str) {
        function1.invoke(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsScreen$lambda$6$5(CopyOtpPalette copyOtpPalette, ColumnScope SettingsSectionCard, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(SettingsSectionCard, "$this$SettingsSectionCard");
        ComposerKt.sourceInformation(composer, "C484@21327L10,482@21124L284:SettingsScreen.kt#2thlc2");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1569249145, i, -1, "com.example.ui.screens.SettingsScreen.<anonymous>.<anonymous> (SettingsScreen.kt:482)");
            }
            TextKt.m3151TextNvy7gAk("برنامه «کپی کد» ۱۰۰٪ آفلاین است و هیچ مجوز اینترنتی (INTERNET) ندارد. تمامی پیامک\u200cها و اعلان\u200cها صرفاً روی دستگاه شما پردازش می\u200cشوند.", null, copyOtpPalette.m8657getTextSecondary0d7_KjU(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, 6).getBodySmall(), composer, 6, 0, 131066);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit SettingsScreen$lambda$7(AppSettings appSettings, boolean z, boolean z2, boolean z3, boolean z4, Function1 function1, Function0 function0, Function0 function02, Function1 function12, Function1 function13, Function1 function14, Function1 function15, Function1 function16, Function1 function17, Function1 function18, Function1 function19, Function1 function110, Function1 function111, Function1 function112, Modifier modifier, int i, int i2, int i3, Composer composer, int i4) {
        SettingsScreen(appSettings, z, z2, z3, z4, function1, function0, function02, function12, function13, function14, function15, function16, function17, function18, function19, function110, function111, function112, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2), i3);
        return Unit.INSTANCE;
    }

    private static final void SettingsSectionCard(final String str, final ImageVector imageVector, final Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function3, Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(1426972318);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(SettingsSectionCard)N(title,icon,content)530@22609L7,531@22633L1103,531@22621L1115:SettingsScreen.kt#2thlc2");
        int i2 = i;
        if ((i & 6) == 0) {
            i2 |= composerStartRestartGroup.changed(str) ? 4 : 2;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(imageVector) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function3) ? 256 : 128;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1426972318, i2, -1, "com.example.ui.screens.SettingsSectionCard (SettingsScreen.kt:529)");
            }
            ProvidableCompositionLocal<CopyOtpPalette> localCopyOtpPalette = ThemeKt.getLocalCopyOtpPalette();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localCopyOtpPalette);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final CopyOtpPalette copyOtpPalette = (CopyOtpPalette) objConsume;
            FintechComponentsKt.m8591FintechCardHsRjFd4(null, 0L, 0L, 0.0f, false, ComposableLambdaKt.rememberComposableLambda(1485715343, true, new Function3() { // from class: com.example.ui.screens.SettingsScreenKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return SettingsScreenKt.SettingsSectionCard$lambda$0(function3, copyOtpPalette, str, imageVector, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 31);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.ui.screens.SettingsScreenKt$$ExternalSyntheticLambda15
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SettingsScreenKt.SettingsSectionCard$lambda$1(str, imageVector, function3, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit SettingsSectionCard$lambda$0(Function3 function3, CopyOtpPalette copyOtpPalette, String str, ImageVector imageVector, ColumnScope FintechCard, Composer composer, int i) {
        Function0<ComposeUiNode> function0;
        Function0<ComposeUiNode> function02;
        Function0<ComposeUiNode> function03;
        Intrinsics.checkNotNullParameter(FintechCard, "$this$FintechCard");
        ComposerKt.sourceInformation(composer, "C532@22643L1087:SettingsScreen.kt#2thlc2");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1485715343, i, -1, "com.example.ui.screens.SettingsSectionCard.<anonymous> (SettingsScreen.kt:532)");
            }
            Modifier modifierM1042padding3ABfNKs = PaddingKt.m1042padding3ABfNKs(Modifier.INSTANCE, Dp.m8144constructorimpl(16));
            Arrangement.HorizontalOrVertical horizontalOrVerticalM734spacedBy0680j_4 = Arrangement.INSTANCE.m734spacedBy0680j_4(Dp.m8144constructorimpl(12));
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM734spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer, ((54 >> 3) & 14) | ((54 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierM1042padding3ABfNKs);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int i2 = ((((54 << 3) & 112) << 6) & 896) | 6;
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
            Updater.m4435setimpl(composerM4427constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4435setimpl(composerM4427constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4435setimpl(composerM4427constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4433reconcileimpl(composerM4427constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4435setimpl(composerM4427constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            int i3 = (i2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            int i4 = ((54 >> 6) & 112) | 6;
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -2015139581, "C536@22785L913,560@23711L9:SettingsScreen.kt#2thlc2");
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM734spacedBy0680j_42 = Arrangement.INSTANCE.m734spacedBy0680j_4(Dp.m8144constructorimpl(10));
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM734spacedBy0680j_42, centerVertically, composer, ((432 >> 3) & 14) | ((432 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, companion);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int i5 = ((((432 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                function02 = constructor2;
                composer.createNode(function02);
            } else {
                function02 = constructor2;
                composer.useNode();
            }
            Composer composerM4427constructorimpl2 = Updater.m4427constructorimpl(composer);
            Updater.m4435setimpl(composerM4427constructorimpl2, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4435setimpl(composerM4427constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4435setimpl(composerM4427constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4433reconcileimpl(composerM4427constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4435setimpl(composerM4427constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            int i6 = (i5 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            int i7 = ((432 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer, 789950996, "C540@22954L542,556@23595L10,554@23513L171:SettingsScreen.kt#2thlc2");
            Modifier modifierM280backgroundbw27NRU$default = BackgroundKt.m280backgroundbw27NRU$default(ClipKt.clip(SizeKt.m1109size3ABfNKs(Modifier.INSTANCE, Dp.m8144constructorimpl(32)), RoundedCornerShapeKt.RoundedCornerShape(50)), copyOtpPalette.m8641getAccentBlueSubtle0d7_KjU(), null, 2, null);
            Alignment center = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer, modifierM280backgroundbw27NRU$default);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            int i8 = ((((48 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                function03 = constructor3;
                composer.createNode(function03);
            } else {
                function03 = constructor3;
                composer.useNode();
            }
            Composer composerM4427constructorimpl3 = Updater.m4427constructorimpl(composer);
            Updater.m4435setimpl(composerM4427constructorimpl3, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4435setimpl(composerM4427constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4435setimpl(composerM4427constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4433reconcileimpl(composerM4427constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4435setimpl(composerM4427constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            int i9 = (i8 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            int i10 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer, 361901679, "C547@23249L229:SettingsScreen.kt#2thlc2");
            IconKt.m2599Iconww6aTOc(imageVector, (String) null, SizeKt.m1109size3ABfNKs(Modifier.INSTANCE, Dp.m8144constructorimpl(17)), copyOtpPalette.m8640getAccentBlue0d7_KjU(), composer, 432, 0);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            TextKt.m3151TextNvy7gAk(str, null, copyOtpPalette.m8656getTextPrimary0d7_KjU(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, 6).getTitleMedium(), composer, 0, 0, 131066);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            function3.invoke(columnScopeInstance, composer, Integer.valueOf(i4 & 14));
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

    static final Unit SettingsSectionCard$lambda$1(String str, ImageVector imageVector, Function3 function3, int i, Composer composer, int i2) {
        SettingsSectionCard(str, imageVector, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    private static final void SettingsSwitchRow(final String str, final String str2, final boolean z, final Function1<? super Boolean, Unit> function1, final String str3, ImageVector imageVector, Composer composer, final int i, final int i2) {
        String str4;
        ImageVector imageVector2;
        final ImageVector imageVector3;
        Function0<ComposeUiNode> function0;
        Function0<ComposeUiNode> function02;
        ImageVector imageVector4;
        Function0<ComposeUiNode> function03;
        Composer composerStartRestartGroup = composer.startRestartGroup(1131134232);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(SettingsSwitchRow)N(title,subtitle,checked,onCheckedChange,testTag,leadingIcon)574@23986L7,575@23998L1667:SettingsScreen.kt#2thlc2");
        int i3 = i;
        if ((i & 6) == 0) {
            str4 = str;
            i3 |= composerStartRestartGroup.changed(str4) ? 4 : 2;
        } else {
            str4 = str;
        }
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(str2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changed(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function1) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= composerStartRestartGroup.changed(str3) ? 16384 : 8192;
        }
        int i4 = i2 & 32;
        if (i4 != 0) {
            i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            imageVector2 = imageVector;
        } else if ((196608 & i) == 0) {
            imageVector2 = imageVector;
            i3 |= composerStartRestartGroup.changed(imageVector2) ? 131072 : 65536;
        } else {
            imageVector2 = imageVector;
        }
        if (composerStartRestartGroup.shouldExecute((74899 & i3) != 74898, i3 & 1)) {
            ImageVector imageVector5 = i4 != 0 ? null : imageVector2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1131134232, i3, -1, "com.example.ui.screens.SettingsSwitchRow (SettingsScreen.kt:573)");
            }
            ProvidableCompositionLocal<CopyOtpPalette> localCopyOtpPalette = ThemeKt.getLocalCopyOtpPalette();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localCopyOtpPalette);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            CopyOtpPalette copyOtpPalette = (CopyOtpPalette) objConsume;
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Arrangement.HorizontalOrVertical spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(spaceBetween, centerVertically, composerStartRestartGroup, ((438 >> 3) & 14) | ((438 >> 3) & 112));
            int i5 = i3;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxWidth$default);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int i6 = ((((438 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                function0 = constructor;
                composerStartRestartGroup.createNode(function0);
            } else {
                function0 = constructor;
                composerStartRestartGroup.useNode();
            }
            Composer composerM4427constructorimpl = Updater.m4427constructorimpl(composerStartRestartGroup);
            Updater.m4435setimpl(composerM4427constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4435setimpl(composerM4427constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4435setimpl(composerM4427constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4433reconcileimpl(composerM4427constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4435setimpl(composerM4427constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            int i7 = (i6 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i8 = ((438 >> 6) & 112) | 6;
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -238903716, "C580@24176L942,606@25127L40,610@25298L301,607@25176L483:SettingsScreen.kt#2thlc2");
            Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
            Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM734spacedBy0680j_4 = Arrangement.INSTANCE.m734spacedBy0680j_4(Dp.m8144constructorimpl(8));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(horizontalOrVerticalM734spacedBy0680j_4, centerVertically2, composerStartRestartGroup, ((432 >> 3) & 14) | ((432 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierWeight$default);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int i9 = ((((432 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                function02 = constructor2;
                composerStartRestartGroup.createNode(function02);
            } else {
                function02 = constructor2;
                composerStartRestartGroup.useNode();
            }
            Composer composerM4427constructorimpl2 = Updater.m4427constructorimpl(composerStartRestartGroup);
            Updater.m4435setimpl(composerM4427constructorimpl2, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4435setimpl(composerM4427constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4435setimpl(composerM4427constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4433reconcileimpl(composerM4427constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4435setimpl(composerM4427constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            int i10 = (i9 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            int i11 = ((432 >> 6) & 112) | 6;
            Composer composer2 = composerStartRestartGroup;
            ComposerKt.sourceInformationMarkerStart(composer2, -512476541, "C593@24658L450:SettingsScreen.kt#2thlc2");
            if (imageVector5 != null) {
                composer2.startReplaceGroup(-512450006);
                ComposerKt.sourceInformation(composer2, "586@24415L216");
                IconKt.m2599Iconww6aTOc(imageVector5, (String) null, SizeKt.m1109size3ABfNKs(Modifier.INSTANCE, Dp.m8144constructorimpl(18)), copyOtpPalette.m8640getAccentBlue0d7_KjU(), composer2, ((i5 >> 15) & 14) | 432, 0);
                imageVector4 = imageVector5;
                composer2 = composer2;
                composer2.endReplaceGroup();
            } else {
                imageVector4 = imageVector5;
                composer2.startReplaceGroup(-512228542);
                composer2.endReplaceGroup();
            }
            ImageVector imageVector6 = imageVector4;
            Arrangement.HorizontalOrVertical horizontalOrVerticalM734spacedBy0680j_42 = Arrangement.INSTANCE.m734spacedBy0680j_4(Dp.m8144constructorimpl(2));
            Composer composer3 = composer2;
            Composer composer4 = composer2;
            ComposerKt.sourceInformationMarkerStart(composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM734spacedBy0680j_42, Alignment.INSTANCE.getStart(), composer3, ((48 >> 3) & 14) | ((48 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
            CompositionLocalMap currentCompositionLocalMap3 = composer3.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer3, companion);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            int i12 = ((((48 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp");
            if (!(composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer3.startReusableNode();
            if (composer3.getInserting()) {
                function03 = constructor3;
                composer3.createNode(function03);
            } else {
                function03 = constructor3;
                composer3.useNode();
            }
            Composer composerM4427constructorimpl3 = Updater.m4427constructorimpl(composer3);
            Updater.m4435setimpl(composerM4427constructorimpl3, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4435setimpl(composerM4427constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4435setimpl(composerM4427constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4433reconcileimpl(composerM4427constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4435setimpl(composerM4427constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            int i13 = (i12 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i14 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer3, -1641976604, "C596@24815L10,594@24733L170,601@25005L10,599@24920L174:SettingsScreen.kt#2thlc2");
            TextKt.m3151TextNvy7gAk(str4, null, copyOtpPalette.m8656getTextPrimary0d7_KjU(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer3, 6).getTitleSmall(), composer3, i5 & 14, 0, 131066);
            TextKt.m3151TextNvy7gAk(str2, null, copyOtpPalette.m8657getTextSecondary0d7_KjU(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer3, 6).getBodySmall(), composer3, (i5 >> 3) & 14, 0, 131066);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer4);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            SpacerKt.Spacer(SizeKt.m1114width3ABfNKs(Modifier.INSTANCE, Dp.m8144constructorimpl(12)), composerStartRestartGroup, 6);
            SwitchKt.Switch(z, function1, TestTagKt.testTag(Modifier.INSTANCE, str3), null, false, SwitchDefaults.INSTANCE.m3038colorsV1nXRL4(Color.INSTANCE.m5344getWhite0d7_KjU(), ColorKt.getElectricBlue(), 0L, 0L, copyOtpPalette.m8657getTextSecondary0d7_KjU(), copyOtpPalette.m8654getInsetSurface0d7_KjU(), copyOtpPalette.m8647getBorderStrong0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerStartRestartGroup, 6, 1572864, 65420), null, composerStartRestartGroup, ((i5 >> 6) & 14) | ((i5 >> 6) & 112), 88);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            imageVector3 = imageVector6;
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            imageVector3 = imageVector2;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.ui.screens.SettingsScreenKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SettingsScreenKt.SettingsSwitchRow$lambda$1(str, str2, z, function1, str3, imageVector3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit SettingsSwitchRow$lambda$1(String str, String str2, boolean z, Function1 function1, String str3, ImageVector imageVector, int i, int i2, Composer composer, int i3) {
        SettingsSwitchRow(str, str2, z, function1, str3, imageVector, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }
}
