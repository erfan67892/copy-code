package com.example.ui.screens;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.outlined.BackspaceKt;
import androidx.compose.material.icons.outlined.MarkEmailReadKt;
import androidx.compose.material.icons.outlined.NotificationsActiveKt;
import androidx.compose.material.icons.outlined.TimerKt;
import androidx.compose.material.icons.rounded.CheckCircleKt;
import androidx.compose.material.icons.rounded.ContentCopyKt;
import androidx.compose.material.icons.rounded.DeleteSweepKt;
import androidx.compose.material.icons.rounded.SearchOffKt;
import androidx.compose.material.icons.rounded.ShieldKt;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.DividerKt;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.OutlinedTextFieldDefaults;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.TextFieldColors;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.composer.linkbuffer.GroupFlagsKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.profileinstaller.ProfileVerifier;
import com.example.data.local.OtpHistoryEntity;
import com.example.data.settings.AppSettings;
import com.example.domain.otp.OtpExtractionResult;
import com.example.domain.otp.OtpExtractor;
import com.example.system.InboxOtpCandidate;
import com.example.ui.CopyOtpAppKt;
import com.example.ui.components.FintechComponentsKt;
import com.example.ui.theme.ColorKt;
import com.example.ui.theme.CopyOtpPalette;
import com.example.ui.theme.ThemeKt;
import com.example.ui.theme.TypeKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HomeScreen.kt */
@Metadata(d1 = {"\u0000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\u001a«\u0002\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u00062\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u00012\u0006\u0010\u0015\u001a\u00020\u00122\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\u00172\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00040\u00192\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00040\u00192\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00040\u00192\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00040\u00172\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00040\u00172\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00040\u00192\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00040\u00172\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00040\u00172\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00040\u00172\b\b\u0002\u0010\"\u001a\u00020#H\u0007b\u0002\b%b\f\b&\u0012\b\b'\u0012\u0004\b\b((¢\u0006\u0002\u0010$\u001a\u007f\u0010)\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\f\u001a\u0004\u0018\u00010\u00062\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00040\u00192\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00040\u00172\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00040\u0017H\u0003b\u0002\b%b\f\b&\u0012\b\b'\u0012\u0004\b\b((¢\u0006\u0002\u0010*\u001a\u0083\u0001\u0010+\u001a\u00020\u00042\u0006\u0010,\u001a\u00020\u00062\u0006\u0010-\u001a\u00020\u00062\u0006\u0010.\u001a\u00020\u00062\u0006\u0010/\u001a\u00020\u00062\u0006\u00100\u001a\u00020\u00122\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u00101\u001a\u00020\u00122\f\u00102\u001a\b\u0012\u0004\u0012\u00020\u00040\u00172\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00040\u00172\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00040\u0017H\u0003b\u0002\b%b\f\b&\u0012\b\b'\u0012\u0004\b\b((¢\u0006\u0002\u00103\u001aI\u00104\u001a\u00020\u00042\f\u00105\u001a\b\u0012\u0004\u0012\u00020\u00140\u00012\u0006\u00106\u001a\u00020\u00122\u0012\u00107\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00040\u0019H\u0003b\u0002\b%b\f\b&\u0012\b\b'\u0012\u0004\b\b((¢\u0006\u0002\u00108\u001as\u00109\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00062\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00040\u00192\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00040\u00192\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00040\u00172\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00040\u0017H\u0003b\u0002\b%b\f\b&\u0012\b\b'\u0012\u0004\b\b((¢\u0006\u0002\u0010:\"\u0014\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006;"}, d2 = {"sampleSmsPresets", "", "Lcom/example/ui/screens/SampleSmsPreset;", "HomeScreen", "", "inputSmsText", "", "inputSender", "lastExtraction", "Lcom/example/domain/otp/OtpExtractionResult;", "latestHistoryItem", "Lcom/example/data/local/OtpHistoryEntity;", "activeCopiedCode", "autoClearRemainingSec", "", CopyOtpAppKt.ROUTE_SETTINGS, "Lcom/example/data/settings/AppSettings;", "hasReadSmsPermission", "", "inboxScanResults", "Lcom/example/system/InboxOtpCandidate;", "isScanningInbox", "onScanInbox", "Lkotlin/Function0;", "onCopyInboxCandidate", "Lkotlin/Function1;", "onSmsTextChange", "onSenderChange", "onExtractFromClipboard", "onExtractFromInput", "onCopyCode", "onPostNotification", "onClearClipboardNow", "onClearInput", "modifier", "Landroidx/compose/ui/Modifier;", "(Ljava/lang/String;Ljava/lang/String;Lcom/example/domain/otp/OtpExtractionResult;Lcom/example/data/local/OtpHistoryEntity;Ljava/lang/String;Ljava/lang/Integer;Lcom/example/data/settings/AppSettings;ZLjava/util/List;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;IIII)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "LatestOtpHeroCard", "(Lcom/example/domain/otp/OtpExtractionResult;Lcom/example/data/local/OtpHistoryEntity;Lcom/example/data/settings/AppSettings;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "OtpHeroSuccessContent", "code", "serviceName", "categoryLabel", "metaText", "isCopiedActive", "showNotificationAction", "onCopy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Integer;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "InboxRateBoardCard", "results", "keepOriginalDigits", "onCopyCandidate", "(Ljava/util/List;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "ManualSmsExtractorCard", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "app"}, k = 2, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
/* loaded from: classes5.dex */
public final class HomeScreenKt {
    private static final List<SampleSmsPreset> sampleSmsPresets = CollectionsKt.listOf((Object[]) new SampleSmsPreset[]{new SampleSmsPreset("بلوبانک", "BluBank", "بلوبانک\nرمز پویا: ۴۸۲۹۱۵\nمبلغ: ۱,۲۵۰,۰۰۰ ریال\nکارت: ۶۲۱۹****۴۴۱۲\nکد پیگیری: ۹۹۸۸۱۲\n۱۴۰۵/۰۹/۲۷ ۱۲:۳۴"), new SampleSmsPreset("بانک ملت", "BankMellat", "بانک ملت\nرمز دوم یکبار مصرف: 739104\nشماره کارت: 6104****8821\nمبلغ: 500000 ریال"), new SampleSmsPreset("دیجی\u200cکالا", "Digikala", "کد تایید ورود به دیجی\u200cکالا: ۵۲۹۰۱\nاین کد تا ۲ دقیقه معتبر است."), new SampleSmsPreset("گوگل 2FA", "Google", "G-648291 is your Google verification code."), new SampleSmsPreset("برداشت بدون کد", "BankSaman", "بانک سامان\nبرداشت از حساب: ۲,۴۰۰,۰۰۰ ریال\nمانده: ۱۸,۵۰۰,۰۰۰ ریال\nکد پیگیری: ۷۴۱۲۰۹\n۱۴۰۵/۰۹/۲۷ ۰۹:۱۵")});

    /* JADX WARN: Removed duplicated region for block: B:184:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x077f  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0791  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x07cf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void HomeScreen(final java.lang.String r77, final java.lang.String r78, final com.example.domain.otp.OtpExtractionResult r79, final com.example.data.local.OtpHistoryEntity r80, final java.lang.String r81, final java.lang.Integer r82, final com.example.data.settings.AppSettings r83, final boolean r84, java.util.List<com.example.system.InboxOtpCandidate> r85, final boolean r86, final kotlin.jvm.functions.Function0<kotlin.Unit> r87, kotlin.jvm.functions.Function1<? super com.example.system.InboxOtpCandidate, kotlin.Unit> r88, final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r89, final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r90, final kotlin.jvm.functions.Function0<kotlin.Unit> r91, final kotlin.jvm.functions.Function0<kotlin.Unit> r92, final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r93, final kotlin.jvm.functions.Function0<kotlin.Unit> r94, final kotlin.jvm.functions.Function0<kotlin.Unit> r95, final kotlin.jvm.functions.Function0<kotlin.Unit> r96, androidx.compose.ui.Modifier r97, androidx.compose.runtime.Composer r98, final int r99, final int r100, final int r101, final int r102) {
        /*
            Method dump skipped, instructions count: 2004
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.screens.HomeScreenKt.HomeScreen(java.lang.String, java.lang.String, com.example.domain.otp.OtpExtractionResult, com.example.data.local.OtpHistoryEntity, java.lang.String, java.lang.Integer, com.example.data.settings.AppSettings, boolean, java.util.List, boolean, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int, int, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HomeScreen$lambda$0$0$0(boolean z, CopyOtpPalette copyOtpPalette, boolean z2, RowScope OutlinedButton, Composer composer, int i) {
        Composer composer2 = composer;
        Intrinsics.checkNotNullParameter(OutlinedButton, "$this$OutlinedButton");
        ComposerKt.sourceInformation(composer2, "C206@8242L39,209@8439L10,207@8298L268:HomeScreen.kt#2thlc2");
        if (composer2.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2018190968, i, -1, "com.example.ui.screens.HomeScreen.<anonymous>.<anonymous>.<anonymous> (HomeScreen.kt:192)");
            }
            if (z) {
                composer2.startReplaceGroup(-1319982302);
                ComposerKt.sourceInformation(composer2, "193@7708L200");
                ProgressIndicatorKt.m2806CircularProgressIndicator4lLiAd8(SizeKt.m1109size3ABfNKs(Modifier.INSTANCE, Dp.m8144constructorimpl(17)), copyOtpPalette.m8640getAccentBlue0d7_KjU(), Dp.m8144constructorimpl(2), 0L, 0, 0.0f, composer, 390, 56);
                composer2 = composer;
                composer2.endReplaceGroup();
            } else {
                composer2.startReplaceGroup(-1319736627);
                ComposerKt.sourceInformation(composer2, "199@7954L253");
                IconKt.m2599Iconww6aTOc(MarkEmailReadKt.getMarkEmailRead(Icons.Outlined.INSTANCE), (String) null, SizeKt.m1109size3ABfNKs(Modifier.INSTANCE, Dp.m8144constructorimpl(18)), copyOtpPalette.m8640getAccentBlue0d7_KjU(), composer2, 432, 0);
                composer2.endReplaceGroup();
            }
            SpacerKt.Spacer(SizeKt.m1114width3ABfNKs(Modifier.INSTANCE, Dp.m8144constructorimpl(6)), composer2, 6);
            TextKt.m3151TextNvy7gAk(z2 ? "اسکن پیامک\u200cها" : "مجوز و اسکن SMS", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, TextOverflow.INSTANCE.m8055getEllipsisgIe3tQ8(), false, 1, 0, null, MaterialTheme.INSTANCE.getTypography(composer2, 6).getLabelLarge(), composer, 0, 24960, 110590);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit HomeScreen$lambda$1(String str, String str2, OtpExtractionResult otpExtractionResult, OtpHistoryEntity otpHistoryEntity, String str3, Integer num, AppSettings appSettings, boolean z, List list, boolean z2, Function0 function0, Function1 function1, Function1 function12, Function1 function13, Function0 function02, Function0 function03, Function1 function14, Function0 function04, Function0 function05, Function0 function06, Modifier modifier, int i, int i2, int i3, int i4, Composer composer, int i5) {
        HomeScreen(str, str2, otpExtractionResult, otpHistoryEntity, str3, num, appSettings, z, list, z2, function0, function1, function12, function13, function02, function03, function14, function04, function05, function06, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2), RecomposeScopeImplKt.updateChangedFlags(i3), i4);
        return Unit.INSTANCE;
    }

    private static final void InboxRateBoardCard(final List<InboxOtpCandidate> list, final boolean z, final Function1<? super InboxOtpCandidate, Unit> function1, Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-7830152);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(InboxRateBoardCard)N(results,keepOriginalDigits,onCopyCandidate)586@24241L7,588@24322L3373,588@24254L3441:HomeScreen.kt#2thlc2");
        int i2 = i;
        if ((i & 6) == 0) {
            i2 |= (i & 8) == 0 ? composerStartRestartGroup.changed(list) : composerStartRestartGroup.changedInstance(list) ? 4 : 2;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function1) ? 256 : 128;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-7830152, i2, -1, "com.example.ui.screens.InboxRateBoardCard (HomeScreen.kt:585)");
            }
            ProvidableCompositionLocal<CopyOtpPalette> localCopyOtpPalette = ThemeKt.getLocalCopyOtpPalette();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localCopyOtpPalette);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final CopyOtpPalette copyOtpPalette = (CopyOtpPalette) objConsume;
            FintechComponentsKt.m8591FintechCardHsRjFd4(TestTagKt.testTag(Modifier.INSTANCE, "inbox_scan_results_card"), 0L, 0L, 0.0f, false, ComposableLambdaKt.rememberComposableLambda(1515935719, true, new Function3() { // from class: com.example.ui.screens.HomeScreenKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return HomeScreenKt.InboxRateBoardCard$lambda$0(copyOtpPalette, list, z, function1, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 196614, 30);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.ui.screens.HomeScreenKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return HomeScreenKt.InboxRateBoardCard$lambda$1(list, z, function1, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit InboxRateBoardCard$lambda$0(final CopyOtpPalette copyOtpPalette, List list, boolean z, final Function1 function1, ColumnScope FintechCard, Composer composer, int i) {
        Function0<ComposeUiNode> function0;
        boolean z2;
        Composer composer2;
        int i2;
        Function0<ComposeUiNode> function02;
        Function0<ComposeUiNode> function03;
        Function0<ComposeUiNode> function04;
        Function0<ComposeUiNode> function05;
        Intrinsics.checkNotNullParameter(FintechCard, "$this$FintechCard");
        ComposerKt.sourceInformation(composer, "C589@24332L3357:HomeScreen.kt#2thlc2");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1515935719, i, -1, "com.example.ui.screens.InboxRateBoardCard.<anonymous> (HomeScreen.kt:589)");
            }
            Modifier modifierM1044paddingVpY3zN4$default = PaddingKt.m1044paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dp.m8144constructorimpl(8), 1, null);
            Composer composer3 = composer;
            boolean z3 = false;
            ComposerKt.sourceInformationMarkerStart(composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical top = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal start = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(top, start, composer3, ((6 >> 3) & 14) | ((6 >> 3) & 112));
            Composer composer4 = composer3;
            ComposerKt.sourceInformationMarkerStart(composer4, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer4, 0));
            CompositionLocalMap currentCompositionLocalMap = composer4.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer4, modifierM1044paddingVpY3zN4$default);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int i3 = ((((6 << 3) & 112) << 6) & 896) | 6;
            String str = "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp";
            ComposerKt.sourceInformationMarkerStart(composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp");
            if (!(composer4.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer4.startReusableNode();
            if (composer4.getInserting()) {
                function0 = constructor;
                composer4.createNode(function0);
            } else {
                function0 = constructor;
                composer4.useNode();
            }
            Composer composerM4427constructorimpl = Updater.m4427constructorimpl(composer4);
            Updater.m4435setimpl(composerM4427constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4435setimpl(composerM4427constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4435setimpl(composerM4427constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4433reconcileimpl(composerM4427constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4435setimpl(composerM4427constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            int i4 = (i3 >> 6) & 14;
            String str2 = "C89@4557L9:Column.kt#2w3rfo";
            ComposerKt.sourceInformationMarkerStart(composer4, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i5 = ((6 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer4, -2140129034, "C592@24492L10,590@24399L257:HomeScreen.kt#2thlc2");
            TextKt.m3151TextNvy7gAk("کدهای اخیر صندوق پیامک", PaddingKt.m1043paddingVpY3zN4(Modifier.INSTANCE, Dp.m8144constructorimpl(16), Dp.m8144constructorimpl(8)), copyOtpPalette.m8657getTextSecondary0d7_KjU(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer4, 6).getLabelLarge(), composer4, 54, 0, 131064);
            Composer composer5 = composer4;
            composer5.startReplaceGroup(1593540431);
            ComposerKt.sourceInformation(composer5, "*605@25126L2539");
            List listTake = CollectionsKt.take(list, 5);
            boolean z4 = false;
            int i6 = 0;
            for (Object obj : listTake) {
                int i7 = i6 + 1;
                if (i6 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                List list2 = listTake;
                final InboxOtpCandidate inboxOtpCandidate = (InboxOtpCandidate) obj;
                if (i6 > 0) {
                    z2 = z4;
                    composer5.startReplaceGroup(-849389132);
                    ComposerKt.sourceInformation(composer5, "598@24766L168");
                    Composer composer6 = composer5;
                    composer2 = composer4;
                    i2 = iHashCode;
                    DividerKt.m2478HorizontalDivider9IZ8Weo(PaddingKt.m1044paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m8144constructorimpl(16), 0.0f, 2, null), 0.0f, copyOtpPalette.m8646getBorderHairline0d7_KjU(), composer6, 6, 2);
                    composer5 = composer6;
                    composer5.endReplaceGroup();
                } else {
                    z2 = z4;
                    composer2 = composer4;
                    i2 = iHashCode;
                    composer5.startReplaceGroup(-849209828);
                    composer5.endReplaceGroup();
                }
                final String strCodeForClipboard = inboxOtpCandidate.getExtraction().codeForClipboard(z);
                String detectedService = inboxOtpCandidate.getExtraction().getDetectedService();
                if (detectedService == null) {
                    detectedService = inboxOtpCandidate.getSender();
                }
                String str3 = detectedService;
                Composer composer7 = composer5;
                Modifier modifierM1043paddingVpY3zN4 = PaddingKt.m1043paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m8144constructorimpl(16), Dp.m8144constructorimpl(10));
                Arrangement.HorizontalOrVertical spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                Composer composer8 = composer3;
                ComposerKt.sourceInformationMarkerStart(composer7, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(spaceBetween, centerVertically, composer7, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composer7, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
                int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer7, 0));
                CompositionLocalMap currentCompositionLocalMap2 = composer7.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer7, modifierM1043paddingVpY3zN4);
                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                int i8 = ((((438 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer7, -553112988, str);
                if (!(composer7.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer7.startReusableNode();
                if (composer7.getInserting()) {
                    function02 = constructor2;
                    composer7.createNode(function02);
                } else {
                    function02 = constructor2;
                    composer7.useNode();
                }
                Composer composerM4427constructorimpl2 = Updater.m4427constructorimpl(composer7);
                boolean z5 = z3;
                Updater.m4435setimpl(composerM4427constructorimpl2, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4435setimpl(composerM4427constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4435setimpl(composerM4427constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4433reconcileimpl(composerM4427constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4435setimpl(composerM4427constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                int i9 = (i8 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer7, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i10 = ((438 >> 6) & 112) | 6;
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer7, 1839603222, "C612@25460L1185,638@26667L980:HomeScreen.kt#2thlc2");
                Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
                Arrangement.HorizontalOrVertical horizontalOrVerticalM734spacedBy0680j_4 = Arrangement.INSTANCE.m734spacedBy0680j_4(Dp.m8144constructorimpl(10));
                Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
                ComposerKt.sourceInformationMarkerStart(composer7, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(horizontalOrVerticalM734spacedBy0680j_4, centerVertically2, composer7, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composer7, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
                int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer7, 0));
                CompositionLocalMap currentCompositionLocalMap3 = composer7.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer7, modifierWeight$default);
                Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                int i11 = ((((432 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer7, -553112988, str);
                if (!(composer7.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer7.startReusableNode();
                if (composer7.getInserting()) {
                    function03 = constructor3;
                    composer7.createNode(function03);
                } else {
                    function03 = constructor3;
                    composer7.useNode();
                }
                Composer composerM4427constructorimpl3 = Updater.m4427constructorimpl(composer7);
                Alignment.Horizontal horizontal = start;
                Updater.m4435setimpl(composerM4427constructorimpl3, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4435setimpl(composerM4427constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4435setimpl(composerM4427constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4433reconcileimpl(composerM4427constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4435setimpl(composerM4427constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                int i12 = (i11 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer7, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                int i13 = ((432 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer7, -1654817317, "C617@25717L214,622@25956L667:HomeScreen.kt#2thlc2");
                FintechComponentsKt.m8592ServiceCircularBadge6a0pyJM(str3, inboxOtpCandidate.getExtraction().getCategoryLabel(), Dp.m8144constructorimpl(36), composer7, 384, 0);
                ComposerKt.sourceInformationMarkerStart(composer7, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Modifier.Companion companion = Modifier.INSTANCE;
                MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer7, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composer7, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
                int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer7, 0));
                CompositionLocalMap currentCompositionLocalMap4 = composer7.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composer7, companion);
                Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                int i14 = ((((0 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer7, -553112988, str);
                if (!(composer7.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer7.startReusableNode();
                if (composer7.getInserting()) {
                    function04 = constructor4;
                    composer7.createNode(function04);
                } else {
                    function04 = constructor4;
                    composer7.useNode();
                }
                Composer composerM4427constructorimpl4 = Updater.m4427constructorimpl(composer7);
                Updater.m4435setimpl(composerM4427constructorimpl4, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4435setimpl(composerM4427constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4435setimpl(composerM4427constructorimpl4, Integer.valueOf(iHashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4433reconcileimpl(composerM4427constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4435setimpl(composerM4427constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                int i15 = (i14 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer7, 2093002350, str2);
                ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                int i16 = ((0 >> 6) & 112) | 6;
                String str4 = str2;
                ComposerKt.sourceInformationMarkerStart(composer7, -806834113, "C625@26101L10,623@25993L332,632@26484L10,630@26354L243:HomeScreen.kt#2thlc2");
                TextKt.m3151TextNvy7gAk(str3, null, copyOtpPalette.m8656getTextPrimary0d7_KjU(), null, 0L, null, null, null, 0L, null, null, 0L, TextOverflow.INSTANCE.m8055getEllipsisgIe3tQ8(), false, 1, 0, null, MaterialTheme.INSTANCE.getTypography(composer7, 6).getTitleSmall(), composer7, 0, 24960, 110586);
                TextKt.m3151TextNvy7gAk(inboxOtpCandidate.getExtraction().getCategoryLabel(), null, copyOtpPalette.m8657getTextSecondary0d7_KjU(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer7, 6).getBodySmall(), composer7, 0, 0, 131066);
                ComposerKt.sourceInformationMarkerEnd(composer7);
                ComposerKt.sourceInformationMarkerEnd(composer7);
                composer7.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer7);
                ComposerKt.sourceInformationMarkerEnd(composer7);
                ComposerKt.sourceInformationMarkerEnd(composer7);
                ComposerKt.sourceInformationMarkerEnd(composer7);
                ComposerKt.sourceInformationMarkerEnd(composer7);
                composer7.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer7);
                ComposerKt.sourceInformationMarkerEnd(composer7);
                ComposerKt.sourceInformationMarkerEnd(composer7);
                Alignment.Vertical centerVertically3 = Alignment.INSTANCE.getCenterVertically();
                Arrangement.HorizontalOrVertical horizontalOrVerticalM734spacedBy0680j_42 = Arrangement.INSTANCE.m734spacedBy0680j_4(Dp.m8144constructorimpl(6));
                ComposerKt.sourceInformationMarkerStart(composer7, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Modifier.Companion companion2 = Modifier.INSTANCE;
                MeasurePolicy measurePolicyRowMeasurePolicy3 = RowKt.rowMeasurePolicy(horizontalOrVerticalM734spacedBy0680j_42, centerVertically3, composer7, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composer7, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
                int iHashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer7, 0));
                CompositionLocalMap currentCompositionLocalMap5 = composer7.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composer7, companion2);
                Function0<ComposeUiNode> constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                int i17 = ((((432 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer7, -553112988, str);
                if (!(composer7.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer7.startReusableNode();
                if (composer7.getInserting()) {
                    function05 = constructor5;
                    composer7.createNode(function05);
                } else {
                    function05 = constructor5;
                    composer7.useNode();
                }
                Composer composerM4427constructorimpl5 = Updater.m4427constructorimpl(composer7);
                String str5 = str;
                Updater.m4435setimpl(composerM4427constructorimpl5, measurePolicyRowMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4435setimpl(composerM4427constructorimpl5, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4435setimpl(composerM4427constructorimpl5, Integer.valueOf(iHashCode5), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4433reconcileimpl(composerM4427constructorimpl5, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4435setimpl(composerM4427constructorimpl5, modifierMaterializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
                int i18 = (i17 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer7, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance3 = RowScopeInstance.INSTANCE;
                int i19 = ((432 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer7, -1768605978, "C642@26943L253,642@26867L329,649@27242L25,649@27269L356,649@27221L404:HomeScreen.kt#2thlc2");
                CompositionLocalKt.CompositionLocalProvider(CompositionLocalsKt.getLocalLayoutDirection().provides(LayoutDirection.Ltr), ComposableLambdaKt.rememberComposableLambda(408322951, true, new Function2() { // from class: com.example.ui.screens.HomeScreenKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return HomeScreenKt.InboxRateBoardCard$lambda$0$0$0$0$1$0(copyOtpPalette, strCodeForClipboard, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composer7, 54), composer7, ProvidedValue.$stable | 48);
                ComposerKt.sourceInformationMarkerStart(composer7, -1303966528, "CC(remember):HomeScreen.kt#9igjgp");
                boolean zChanged = composer7.changed(function1) | composer7.changedInstance(inboxOtpCandidate);
                Object objRememberedValue = composer7.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    Function0 function06 = new Function0() { // from class: com.example.ui.screens.HomeScreenKt$$ExternalSyntheticLambda10
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return HomeScreenKt.InboxRateBoardCard$lambda$0$0$0$0$1$1$0(function1, inboxOtpCandidate);
                        }
                    };
                    composer7.updateRememberedValue(function06);
                    objRememberedValue = function06;
                }
                ComposerKt.sourceInformationMarkerEnd(composer7);
                IconButtonKt.IconButton((Function0) objRememberedValue, null, false, null, null, null, ComposableLambdaKt.rememberComposableLambda(983146089, true, new Function2() { // from class: com.example.ui.screens.HomeScreenKt$$ExternalSyntheticLambda12
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return HomeScreenKt.InboxRateBoardCard$lambda$0$0$0$0$1$2(strCodeForClipboard, copyOtpPalette, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composer7, 54), composer7, 1572864, 62);
                ComposerKt.sourceInformationMarkerEnd(composer7);
                ComposerKt.sourceInformationMarkerEnd(composer7);
                composer7.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer7);
                ComposerKt.sourceInformationMarkerEnd(composer7);
                ComposerKt.sourceInformationMarkerEnd(composer7);
                ComposerKt.sourceInformationMarkerEnd(composer7);
                ComposerKt.sourceInformationMarkerEnd(composer7);
                composer7.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer7);
                ComposerKt.sourceInformationMarkerEnd(composer7);
                ComposerKt.sourceInformationMarkerEnd(composer7);
                i6 = i7;
                listTake = list2;
                z4 = z2;
                composer4 = composer2;
                iHashCode = i2;
                composer3 = composer8;
                composer5 = composer7;
                str = str5;
                z3 = z5;
                start = horizontal;
                str2 = str4;
            }
            Composer composer9 = composer5;
            composer9.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer9);
            ComposerKt.sourceInformationMarkerEnd(composer4);
            composer4.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer4);
            ComposerKt.sourceInformationMarkerEnd(composer4);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InboxRateBoardCard$lambda$0$0$0$0$1$0(CopyOtpPalette copyOtpPalette, String str, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C643@26973L197:HomeScreen.kt#2thlc2");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(408322951, i, -1, "com.example.ui.screens.InboxRateBoardCard.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HomeScreen.kt:643)");
            }
            TextKt.m3151TextNvy7gAk(str, null, copyOtpPalette.m8656getTextPrimary0d7_KjU(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, TypeKt.getOtpCodeRowStyle(), composer, 0, 0, 131066);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InboxRateBoardCard$lambda$0$0$0$0$1$1$0(Function1 function1, InboxOtpCandidate inboxOtpCandidate) {
        function1.invoke(inboxOtpCandidate);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InboxRateBoardCard$lambda$0$0$0$0$1$2(String str, CopyOtpPalette copyOtpPalette, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C650@27299L300:HomeScreen.kt#2thlc2");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(983146089, i, -1, "com.example.ui.screens.InboxRateBoardCard.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HomeScreen.kt:650)");
            }
            IconKt.m2599Iconww6aTOc(ContentCopyKt.getContentCopy(Icons.Rounded.INSTANCE), "کپی کد " + str, SizeKt.m1109size3ABfNKs(Modifier.INSTANCE, Dp.m8144constructorimpl(19)), copyOtpPalette.m8640getAccentBlue0d7_KjU(), composer, 384, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit InboxRateBoardCard$lambda$1(List list, boolean z, Function1 function1, int i, Composer composer, int i2) {
        InboxRateBoardCard(list, z, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    private static final void LatestOtpHeroCard(final OtpExtractionResult otpExtractionResult, final OtpHistoryEntity otpHistoryEntity, final AppSettings appSettings, final String str, final Integer num, final Function1<? super String, Unit> function1, final Function0<Unit> function0, final Function0<Unit> function02, Composer composer, final int i) {
        Integer num2;
        Function0<Unit> function03;
        Function0<Unit> function04;
        Composer composer2;
        Composer composer3;
        Composer composerStartRestartGroup = composer.startRestartGroup(-29206387);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(LatestOtpHeroCard)N(lastExtraction,latestHistoryItem,settings,activeCopiedCode,autoClearRemainingSec,onCopyCode,onPostNotification,onClearClipboardNow)248@9592L7:HomeScreen.kt#2thlc2");
        int i2 = i;
        if ((i & 6) == 0) {
            i2 |= (i & 8) == 0 ? composerStartRestartGroup.changed(otpExtractionResult) : composerStartRestartGroup.changedInstance(otpExtractionResult) ? 4 : 2;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? composerStartRestartGroup.changed(otpHistoryEntity) : composerStartRestartGroup.changedInstance(otpHistoryEntity) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= (i & 512) == 0 ? composerStartRestartGroup.changed(appSettings) : composerStartRestartGroup.changedInstance(appSettings) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changed(str) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            num2 = num;
            i2 |= composerStartRestartGroup.changed(num2) ? 16384 : 8192;
        } else {
            num2 = num;
        }
        if ((196608 & i) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function1) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            function03 = function0;
            i2 |= composerStartRestartGroup.changedInstance(function03) ? 1048576 : 524288;
        } else {
            function03 = function0;
        }
        if ((12582912 & i) == 0) {
            function04 = function02;
            i2 |= composerStartRestartGroup.changedInstance(function04) ? 8388608 : 4194304;
        } else {
            function04 = function02;
        }
        if (composerStartRestartGroup.shouldExecute((4793491 & i2) != 4793490, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-29206387, i2, -1, "com.example.ui.screens.LatestOtpHeroCard (HomeScreen.kt:247)");
            }
            ProvidableCompositionLocal<CopyOtpPalette> localCopyOtpPalette = ThemeKt.getLocalCopyOtpPalette();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localCopyOtpPalette);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final CopyOtpPalette copyOtpPalette = (CopyOtpPalette) objConsume;
            if (otpExtractionResult instanceof OtpExtractionResult.Success) {
                composerStartRestartGroup.startReplaceGroup(1791333923);
                ComposerKt.sourceInformation(composerStartRestartGroup, "262@10352L29,254@9845L666");
                final String strCodeForClipboard = ((OtpExtractionResult.Success) otpExtractionResult).codeForClipboard(appSettings.getKeepOriginalDigits());
                boolean zAreEqual = Intrinsics.areEqual(str, strCodeForClipboard);
                String detectedService = ((OtpExtractionResult.Success) otpExtractionResult).getDetectedService();
                if (detectedService == null) {
                    detectedService = "پیامک ورودی";
                }
                String categoryLabel = ((OtpExtractionResult.Success) otpExtractionResult).getCategoryLabel();
                String str2 = "اطمینان " + OtpExtractor.INSTANCE.toPersianDigits(String.valueOf(((OtpExtractionResult.Success) otpExtractionResult).getConfidence())) + "٪ • همین الان";
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1997468586, "CC(remember):HomeScreen.kt#9igjgp");
                boolean zChanged = ((i2 & 458752) == 131072) | composerStartRestartGroup.changed(strCodeForClipboard);
                Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChanged) {
                    composer3 = composerStartRestartGroup;
                } else {
                    composer3 = composerStartRestartGroup;
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    Composer composer4 = composer3;
                    OtpHeroSuccessContent(strCodeForClipboard, detectedService, categoryLabel, str2, zAreEqual, num2, true, (Function0) objRememberedValue, function03, function04, composer4, ((i2 << 3) & 458752) | 1572864 | ((i2 << 6) & 234881024) | ((i2 << 6) & 1879048192));
                    composer4.endReplaceGroup();
                    composer2 = composer4;
                }
                objRememberedValue = new Function0() { // from class: com.example.ui.screens.HomeScreenKt$$ExternalSyntheticLambda18
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return HomeScreenKt.LatestOtpHeroCard$lambda$0$0(function1, strCodeForClipboard);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                Composer composer42 = composer3;
                OtpHeroSuccessContent(strCodeForClipboard, detectedService, categoryLabel, str2, zAreEqual, num2, true, (Function0) objRememberedValue, function03, function04, composer42, ((i2 << 3) & 458752) | 1572864 | ((i2 << 6) & 234881024) | ((i2 << 6) & 1879048192));
                composer42.endReplaceGroup();
                composer2 = composer42;
            } else if (otpExtractionResult instanceof OtpExtractionResult.Ignored) {
                composerStartRestartGroup.startReplaceGroup(1792259056);
                ComposerKt.sourceInformation(composerStartRestartGroup, "272@10742L1474,269@10579L1637");
                long jM8642getAmber0d7_KjU = copyOtpPalette.m8642getAmber0d7_KjU();
                FintechComponentsKt.m8591FintechCardHsRjFd4(TestTagKt.testTag(Modifier.INSTANCE, "extraction_ignored_card"), 0L, Color.m5305copywmQWz5c(jM8642getAmber0d7_KjU, (14 & 1) != 0 ? Color.m5309getAlphaimpl(jM8642getAmber0d7_KjU) : 0.35f, (14 & 2) != 0 ? Color.m5313getRedimpl(jM8642getAmber0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m5312getGreenimpl(jM8642getAmber0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m5310getBlueimpl(jM8642getAmber0d7_KjU) : 0.0f), 0.0f, false, ComposableLambdaKt.rememberComposableLambda(694643771, true, new Function3() { // from class: com.example.ui.screens.HomeScreenKt$$ExternalSyntheticLambda19
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return HomeScreenKt.LatestOtpHeroCard$lambda$1(copyOtpPalette, otpExtractionResult, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 196614, 26);
                composerStartRestartGroup.endReplaceGroup();
                composer2 = composerStartRestartGroup;
            } else if (Intrinsics.areEqual(otpExtractionResult, OtpExtractionResult.NotFound.INSTANCE)) {
                composerStartRestartGroup.startReplaceGroup(1793935412);
                ComposerKt.sourceInformation(composerStartRestartGroup, "311@12382L1541,309@12282L1641");
                FintechComponentsKt.m8591FintechCardHsRjFd4(TestTagKt.testTag(Modifier.INSTANCE, "extraction_not_found_card"), 0L, 0L, 0.0f, false, ComposableLambdaKt.rememberComposableLambda(-1407809732, true, new Function3() { // from class: com.example.ui.screens.HomeScreenKt$$ExternalSyntheticLambda20
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return HomeScreenKt.LatestOtpHeroCard$lambda$2(copyOtpPalette, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 196614, 30);
                composerStartRestartGroup.endReplaceGroup();
                composer2 = composerStartRestartGroup;
            } else {
                if (otpExtractionResult != null) {
                    composerStartRestartGroup.startReplaceGroup(1997451302);
                    composerStartRestartGroup.endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
                }
                composerStartRestartGroup.startReplaceGroup(1795624540);
                ComposerKt.sourceInformation(composerStartRestartGroup, "");
                if (otpHistoryEntity != null) {
                    composerStartRestartGroup.startReplaceGroup(1795627206);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "363@14754L29,355@14303L622");
                    final String originalCode = appSettings.getKeepOriginalDigits() ? otpHistoryEntity.getOriginalCode() : otpHistoryEntity.getNormalizedCode();
                    boolean zAreEqual2 = Intrinsics.areEqual(str, originalCode);
                    String serviceName = otpHistoryEntity.getServiceName();
                    String categoryLabel2 = otpHistoryEntity.getCategoryLabel();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1997609450, "CC(remember):HomeScreen.kt#9igjgp");
                    boolean zChanged2 = ((i2 & 458752) == 131072) | composerStartRestartGroup.changed(originalCode);
                    Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        Function0 function05 = new Function0() { // from class: com.example.ui.screens.HomeScreenKt$$ExternalSyntheticLambda21
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return HomeScreenKt.LatestOtpHeroCard$lambda$3$0(function1, originalCode);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(function05);
                        objRememberedValue2 = function05;
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    OtpHeroSuccessContent(originalCode, serviceName, categoryLabel2, "آخرین کد ثبت\u200cشده", zAreEqual2, num, false, (Function0) objRememberedValue2, function0, function02, composerStartRestartGroup, ((i2 << 3) & 458752) | 1575936 | ((i2 << 6) & 234881024) | ((i2 << 6) & 1879048192));
                    composerStartRestartGroup.endReplaceGroup();
                    composer2 = composerStartRestartGroup;
                } else {
                    composerStartRestartGroup.startReplaceGroup(1796579464);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "368@15025L1199,368@14963L1261");
                    FintechComponentsKt.m8591FintechCardHsRjFd4(TestTagKt.testTag(Modifier.INSTANCE, "standby_hero_card"), 0L, 0L, 0.0f, false, ComposableLambdaKt.rememberComposableLambda(1671403545, true, new Function3() { // from class: com.example.ui.screens.HomeScreenKt$$ExternalSyntheticLambda22
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return HomeScreenKt.LatestOtpHeroCard$lambda$4(copyOtpPalette, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, 196614, 30);
                    composer2 = composerStartRestartGroup;
                    composer2.endReplaceGroup();
                }
                composer2.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.ui.screens.HomeScreenKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return HomeScreenKt.LatestOtpHeroCard$lambda$5(otpExtractionResult, otpHistoryEntity, appSettings, str, num, function1, function0, function02, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LatestOtpHeroCard$lambda$0$0(Function1 function1, String str) {
        function1.invoke(str);
        return Unit.INSTANCE;
    }

    static final Unit LatestOtpHeroCard$lambda$1(CopyOtpPalette copyOtpPalette, OtpExtractionResult otpExtractionResult, ColumnScope FintechCard, Composer composer, int i) {
        Function0<ComposeUiNode> function0;
        Function0<ComposeUiNode> function02;
        Function0<ComposeUiNode> function03;
        Intrinsics.checkNotNullParameter(FintechCard, "$this$FintechCard");
        ComposerKt.sourceInformation(composer, "C273@10760L1442:HomeScreen.kt#2thlc2");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(694643771, i, -1, "com.example.ui.screens.LatestOtpHeroCard.<anonymous> (HomeScreen.kt:273)");
            }
            Modifier modifierM1042padding3ABfNKs = PaddingKt.m1042padding3ABfNKs(Modifier.INSTANCE, Dp.m8144constructorimpl(16));
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM734spacedBy0680j_4 = Arrangement.INSTANCE.m734spacedBy0680j_4(Dp.m8144constructorimpl(12));
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM734spacedBy0680j_4, centerVertically, composer, ((438 >> 3) & 14) | ((438 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierM1042padding3ABfNKs);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int i2 = ((((438 << 3) & 112) << 6) & 896) | 6;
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
            Updater.m4435setimpl(composerM4427constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4435setimpl(composerM4427constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4435setimpl(composerM4427constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4433reconcileimpl(composerM4427constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4435setimpl(composerM4427constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            int i3 = (i2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            int i4 = ((438 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer, 726646661, "C278@11001L600,292@11622L562:HomeScreen.kt#2thlc2");
            Modifier modifierM280backgroundbw27NRU$default = BackgroundKt.m280backgroundbw27NRU$default(ClipKt.clip(SizeKt.m1109size3ABfNKs(Modifier.INSTANCE, Dp.m8144constructorimpl(40)), RoundedCornerShapeKt.RoundedCornerShape(50)), copyOtpPalette.m8643getAmberSubtle0d7_KjU(), null, 2, null);
            Alignment center = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, modifierM280backgroundbw27NRU$default);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int i5 = ((((48 << 3) & 112) << 6) & 896) | 6;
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
            Updater.m4435setimpl(composerM4427constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4435setimpl(composerM4427constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4435setimpl(composerM4427constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4433reconcileimpl(composerM4427constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4435setimpl(composerM4427constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            int i6 = (i5 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            int i7 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer, 1204818682, "C285@11319L260:HomeScreen.kt#2thlc2");
            IconKt.m2599Iconww6aTOc(ShieldKt.getShield(Icons.Rounded.INSTANCE), (String) null, SizeKt.m1109size3ABfNKs(Modifier.INSTANCE, Dp.m8144constructorimpl(20)), copyOtpPalette.m8642getAmber0d7_KjU(), composer, 432, 0);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM734spacedBy0680j_42 = Arrangement.INSTANCE.m734spacedBy0680j_4(Dp.m8144constructorimpl(2));
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM734spacedBy0680j_42, Alignment.INSTANCE.getStart(), composer, ((48 >> 3) & 14) | ((48 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer, companion);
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
            Updater.m4435setimpl(composerM4427constructorimpl3, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4435setimpl(composerM4427constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4435setimpl(composerM4427constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4433reconcileimpl(composerM4427constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4435setimpl(composerM4427constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            int i9 = (i8 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i10 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer, 111488101, "C295@11814L10,293@11705L213,300@12057L10,298@11943L219:HomeScreen.kt#2thlc2");
            TextKt.m3151TextNvy7gAk("پیامک فیلتر شد", null, copyOtpPalette.m8656getTextPrimary0d7_KjU(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, 6).getTitleSmall(), composer, 6, 0, 131066);
            TextKt.m3151TextNvy7gAk(((OtpExtractionResult.Ignored) otpExtractionResult).getReason(), null, copyOtpPalette.m8657getTextSecondary0d7_KjU(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, 6).getBodySmall(), composer, 0, 0, 131066);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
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

    static final Unit LatestOtpHeroCard$lambda$2(CopyOtpPalette copyOtpPalette, ColumnScope FintechCard, Composer composer, int i) {
        Function0<ComposeUiNode> function0;
        Function0<ComposeUiNode> function02;
        Function0<ComposeUiNode> function03;
        Intrinsics.checkNotNullParameter(FintechCard, "$this$FintechCard");
        ComposerKt.sourceInformation(composer, "C312@12400L1509:HomeScreen.kt#2thlc2");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1407809732, i, -1, "com.example.ui.screens.LatestOtpHeroCard.<anonymous> (HomeScreen.kt:312)");
            }
            Modifier modifierM1042padding3ABfNKs = PaddingKt.m1042padding3ABfNKs(Modifier.INSTANCE, Dp.m8144constructorimpl(16));
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM734spacedBy0680j_4 = Arrangement.INSTANCE.m734spacedBy0680j_4(Dp.m8144constructorimpl(12));
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM734spacedBy0680j_4, centerVertically, composer, ((438 >> 3) & 14) | ((438 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierM1042padding3ABfNKs);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int i2 = ((((438 << 3) & 112) << 6) & 896) | 6;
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
            Updater.m4435setimpl(composerM4427constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4435setimpl(composerM4427constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4435setimpl(composerM4427constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4433reconcileimpl(composerM4427constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4435setimpl(composerM4427constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            int i3 = (i2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            int i4 = ((438 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer, 42418433, "C317@12641L611,331@13273L618:HomeScreen.kt#2thlc2");
            Modifier modifierM280backgroundbw27NRU$default = BackgroundKt.m280backgroundbw27NRU$default(ClipKt.clip(SizeKt.m1109size3ABfNKs(Modifier.INSTANCE, Dp.m8144constructorimpl(40)), RoundedCornerShapeKt.RoundedCornerShape(50)), copyOtpPalette.m8655getPillSurface0d7_KjU(), null, 2, null);
            Alignment center = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, modifierM280backgroundbw27NRU$default);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int i5 = ((((48 << 3) & 112) << 6) & 896) | 6;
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
            Updater.m4435setimpl(composerM4427constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4435setimpl(composerM4427constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4435setimpl(composerM4427constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4433reconcileimpl(composerM4427constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4435setimpl(composerM4427constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            int i6 = (i5 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            int i7 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer, 520588718, "C324@12959L271:HomeScreen.kt#2thlc2");
            IconKt.m2599Iconww6aTOc(SearchOffKt.getSearchOff(Icons.Rounded.INSTANCE), (String) null, SizeKt.m1109size3ABfNKs(Modifier.INSTANCE, Dp.m8144constructorimpl(20)), copyOtpPalette.m8657getTextSecondary0d7_KjU(), composer, 432, 0);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM734spacedBy0680j_42 = Arrangement.INSTANCE.m734spacedBy0680j_4(Dp.m8144constructorimpl(2));
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM734spacedBy0680j_42, Alignment.INSTANCE.getStart(), composer, ((48 >> 3) & 14) | ((48 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer, companion);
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
            Updater.m4435setimpl(composerM4427constructorimpl3, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4435setimpl(composerM4427constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4435setimpl(composerM4427constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4433reconcileimpl(composerM4427constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4435setimpl(composerM4427constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            int i9 = (i8 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i10 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer, -572740468, "C334@13476L10,332@13356L224,339@13764L10,337@13605L264:HomeScreen.kt#2thlc2");
            TextKt.m3151TextNvy7gAk("کد تاییدی در متن یافت نشد", null, copyOtpPalette.m8656getTextPrimary0d7_KjU(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, 6).getTitleSmall(), composer, 6, 0, 131066);
            TextKt.m3151TextNvy7gAk("مبالغ ریالی، شماره کارت\u200cها، تاریخ و کد پیگیری نادیده گرفته شدند.", null, copyOtpPalette.m8657getTextSecondary0d7_KjU(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, 6).getBodySmall(), composer, 6, 0, 131066);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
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
    public static final Unit LatestOtpHeroCard$lambda$3$0(Function1 function1, String str) {
        function1.invoke(str);
        return Unit.INSTANCE;
    }

    static final Unit LatestOtpHeroCard$lambda$4(CopyOtpPalette copyOtpPalette, ColumnScope FintechCard, Composer composer, int i) {
        Function0<ComposeUiNode> function0;
        Function0<ComposeUiNode> function02;
        Intrinsics.checkNotNullParameter(FintechCard, "$this$FintechCard");
        ComposerKt.sourceInformation(composer, "C369@15047L1159:HomeScreen.kt#2thlc2");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1671403545, i, -1, "com.example.ui.screens.LatestOtpHeroCard.<anonymous> (HomeScreen.kt:369)");
            }
            Modifier modifierM1042padding3ABfNKs = PaddingKt.m1042padding3ABfNKs(Modifier.INSTANCE, Dp.m8144constructorimpl(16));
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM734spacedBy0680j_4 = Arrangement.INSTANCE.m734spacedBy0680j_4(Dp.m8144constructorimpl(12));
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM734spacedBy0680j_4, centerVertically, composer, ((438 >> 3) & 14) | ((438 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierM1042padding3ABfNKs);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int i2 = ((((438 << 3) & 112) << 6) & 896) | 6;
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
            Updater.m4435setimpl(composerM4427constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4435setimpl(composerM4427constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4435setimpl(composerM4427constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4433reconcileimpl(composerM4427constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4435setimpl(composerM4427constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            int i3 = (i2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            int i4 = ((438 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer, -306205382, "C374@15308L187,379@15520L664:HomeScreen.kt#2thlc2");
            FintechComponentsKt.m8592ServiceCircularBadge6a0pyJM(null, "رمز", Dp.m8144constructorimpl(42), composer, 438, 0);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM734spacedBy0680j_42 = Arrangement.INSTANCE.m734spacedBy0680j_4(Dp.m8144constructorimpl(3));
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM734spacedBy0680j_42, Alignment.INSTANCE.getStart(), composer, ((48 >> 3) & 14) | ((48 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, companion);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int i5 = ((((48 << 3) & 112) << 6) & 896) | 6;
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
            Updater.m4435setimpl(composerM4427constructorimpl2, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4435setimpl(composerM4427constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4435setimpl(composerM4427constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4433reconcileimpl(composerM4427constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4435setimpl(composerM4427constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            int i6 = (i5 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i7 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer, -497524567, "C382@15734L10,380@15607L240,387@16045L10,385@15876L282:HomeScreen.kt#2thlc2");
            TextKt.m3151TextNvy7gAk("آماده استخراج خودکار رمز", null, copyOtpPalette.m8656getTextPrimary0d7_KjU(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, 6).getTitleMedium(), composer, 6, 0, 131066);
            TextKt.m3151TextNvy7gAk("پیامک\u200cهای بانکی و تایید به\u200cصورت آفلاین دریافت و آماده کپی می\u200cشوند.", null, copyOtpPalette.m8657getTextSecondary0d7_KjU(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, 6).getBodySmall(), composer, 6, 0, 131066);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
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

    static final Unit LatestOtpHeroCard$lambda$5(OtpExtractionResult otpExtractionResult, OtpHistoryEntity otpHistoryEntity, AppSettings appSettings, String str, Integer num, Function1 function1, Function0 function0, Function0 function02, int i, Composer composer, int i2) {
        LatestOtpHeroCard(otpExtractionResult, otpHistoryEntity, appSettings, str, num, function1, function0, function02, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    private static final void ManualSmsExtractorCard(final String str, final String str2, final Function1<? super String, Unit> function1, final Function1<? super String, Unit> function12, final Function0<Unit> function0, final Function0<Unit> function02, Composer composer, final int i) {
        String str3;
        String str4;
        Function1<? super String, Unit> function13;
        Function1<? super String, Unit> function14;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1850156028);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(ManualSmsExtractorCard)N(inputSender,inputSmsText,onSenderChange,onSmsTextChange,onClearInput,onExtractFromInput)673@27982L7,674@28038L579,687@28635L4406,687@28623L4418:HomeScreen.kt#2thlc2");
        int i2 = i;
        if ((i & 6) == 0) {
            str3 = str;
            i2 |= composerStartRestartGroup.changed(str3) ? 4 : 2;
        } else {
            str3 = str;
        }
        if ((i & 48) == 0) {
            str4 = str2;
            i2 |= composerStartRestartGroup.changed(str4) ? 32 : 16;
        } else {
            str4 = str2;
        }
        if ((i & 384) == 0) {
            function13 = function1;
            i2 |= composerStartRestartGroup.changedInstance(function13) ? 256 : 128;
        } else {
            function13 = function1;
        }
        if ((i & 3072) == 0) {
            function14 = function12;
            i2 |= composerStartRestartGroup.changedInstance(function14) ? 2048 : 1024;
        } else {
            function14 = function12;
        }
        if ((i & 24576) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function02) ? 131072 : 65536;
        }
        if (composerStartRestartGroup.shouldExecute((74899 & i2) != 74898, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1850156028, i2, -1, "com.example.ui.screens.ManualSmsExtractorCard (HomeScreen.kt:672)");
            }
            ProvidableCompositionLocal<CopyOtpPalette> localCopyOtpPalette = ThemeKt.getLocalCopyOtpPalette();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localCopyOtpPalette);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final CopyOtpPalette copyOtpPalette = (CopyOtpPalette) objConsume;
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
            final TextFieldColors textFieldColorsM2787colors0hiis_0 = outlinedTextFieldDefaults.m2787colors0hiis_0(jM8656getTextPrimary0d7_KjU, jM8656getTextPrimary0d7_KjU2, 0L, 0L, jM8654getInsetSurface0d7_KjU, jM8654getInsetSurface0d7_KjU2, 0L, 0L, 0L, 0L, null, jM8640getAccentBlue0d7_KjU, jM8646getBorderHairline0d7_KjU, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, jM8640getAccentBlue0d7_KjU2, jM8657getTextSecondary0d7_KjU, 0L, 0L, jM5305copywmQWz5c, Color.m5305copywmQWz5c(jM8657getTextSecondary0d7_KjU3, (14 & 1) != 0 ? Color.m5309getAlphaimpl(jM8657getTextSecondary0d7_KjU3) : 0.6f, (14 & 2) != 0 ? Color.m5313getRedimpl(jM8657getTextSecondary0d7_KjU3) : 0.0f, (14 & 4) != 0 ? Color.m5312getGreenimpl(jM8657getTextSecondary0d7_KjU3) : 0.0f, (14 & 8) != 0 ? Color.m5310getBlueimpl(jM8657getTextSecondary0d7_KjU3) : 0.0f), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerStartRestartGroup, 0, 0, 0, 0, 3072, 1719658444, 4095);
            final String str5 = str3;
            final String str6 = str4;
            final Function1<? super String, Unit> function15 = function13;
            final Function1<? super String, Unit> function16 = function14;
            FintechComponentsKt.m8591FintechCardHsRjFd4(null, 0L, 0L, 0.0f, false, ComposableLambdaKt.rememberComposableLambda(2035170101, true, new Function3() { // from class: com.example.ui.screens.HomeScreenKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return HomeScreenKt.ManualSmsExtractorCard$lambda$0(copyOtpPalette, str5, function15, textFieldColorsM2787colors0hiis_0, str6, function16, function02, function0, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 31);
            composer2 = composerStartRestartGroup;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.ui.screens.HomeScreenKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return HomeScreenKt.ManualSmsExtractorCard$lambda$1(str, str2, function1, function12, function0, function02, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x051a  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0526  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x052c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static final kotlin.Unit ManualSmsExtractorCard$lambda$0(final com.example.ui.theme.CopyOtpPalette r121, java.lang.String r122, final kotlin.jvm.functions.Function1 r123, androidx.compose.material3.TextFieldColors r124, final java.lang.String r125, kotlin.jvm.functions.Function1 r126, kotlin.jvm.functions.Function0 r127, final kotlin.jvm.functions.Function0 r128, androidx.compose.foundation.layout.ColumnScope r129, androidx.compose.runtime.Composer r130, int r131) {
        /*
            Method dump skipped, instructions count: 1750
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.screens.HomeScreenKt.ManualSmsExtractorCard$lambda$0(com.example.ui.theme.CopyOtpPalette, java.lang.String, kotlin.jvm.functions.Function1, androidx.compose.material3.TextFieldColors, java.lang.String, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ManualSmsExtractorCard$lambda$0$0$0(String str, Function0 function0, final CopyOtpPalette copyOtpPalette, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C:HomeScreen.kt#2thlc2");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(313429713, i, -1, "com.example.ui.screens.ManualSmsExtractorCard.<anonymous>.<anonymous>.<anonymous> (HomeScreen.kt:721)");
            }
            if (str.length() > 0) {
                composer.startReplaceGroup(125746836);
                ComposerKt.sourceInformation(composer, "725@30148L293,722@29980L461");
                IconButtonKt.IconButton(function0, TestTagKt.testTag(Modifier.INSTANCE, "clear_input_button"), false, null, null, null, ComposableLambdaKt.rememberComposableLambda(5051082, true, new Function2() { // from class: com.example.ui.screens.HomeScreenKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return HomeScreenKt.ManualSmsExtractorCard$lambda$0$0$0$0(copyOtpPalette, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composer, 54), composer, 1572912, 60);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(126235985);
                composer.endReplaceGroup();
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
    public static final Unit ManualSmsExtractorCard$lambda$0$0$0$0(CopyOtpPalette copyOtpPalette, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C726@30178L237:HomeScreen.kt#2thlc2");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(5051082, i, -1, "com.example.ui.screens.ManualSmsExtractorCard.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HomeScreen.kt:726)");
            }
            IconKt.m2599Iconww6aTOc(BackspaceKt.getBackspace(Icons.Outlined.INSTANCE), "پاک کردن متن", (Modifier) null, copyOtpPalette.m8657getTextSecondary0d7_KjU(), composer, 48, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ManualSmsExtractorCard$lambda$0$0$1$0$0$0(Function1 function1, SampleSmsPreset sampleSmsPreset, Function1 function12) {
        function1.invoke(sampleSmsPreset.getSender());
        function12.invoke(sampleSmsPreset.getBody());
        return Unit.INSTANCE;
    }

    static final Unit ManualSmsExtractorCard$lambda$1(String str, String str2, Function1 function1, Function1 function12, Function0 function0, Function0 function02, int i, Composer composer, int i2) {
        ManualSmsExtractorCard(str, str2, function1, function12, function0, function02, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    private static final void OtpHeroSuccessContent(final String str, final String str2, final String str3, final String str4, final boolean z, final Integer num, final boolean z2, final Function0<Unit> function0, final Function0<Unit> function02, final Function0<Unit> function03, Composer composer, final int i) {
        String str5;
        String str6;
        String str7;
        final boolean z3;
        final Integer num2;
        boolean z4;
        Function0<Unit> function04;
        Function0<Unit> function05;
        Function0<Unit> function06;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-307882663);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(OtpHeroSuccessContent)N(code,serviceName,categoryLabel,metaText,isCopiedActive,autoClearRemainingSec,showNotificationAction,onCopy,onPostNotification,onClearClipboardNow)411@16634L7,416@16767L7264,413@16647L7384:HomeScreen.kt#2thlc2");
        int i2 = i;
        if ((i & 6) == 0) {
            i2 |= composerStartRestartGroup.changed(str) ? 4 : 2;
        }
        if ((i & 48) == 0) {
            str5 = str2;
            i2 |= composerStartRestartGroup.changed(str5) ? 32 : 16;
        } else {
            str5 = str2;
        }
        if ((i & 384) == 0) {
            str6 = str3;
            i2 |= composerStartRestartGroup.changed(str6) ? 256 : 128;
        } else {
            str6 = str3;
        }
        if ((i & 3072) == 0) {
            str7 = str4;
            i2 |= composerStartRestartGroup.changed(str7) ? 2048 : 1024;
        } else {
            str7 = str4;
        }
        if ((i & 24576) == 0) {
            z3 = z;
            i2 |= composerStartRestartGroup.changed(z3) ? 16384 : 8192;
        } else {
            z3 = z;
        }
        if ((196608 & i) == 0) {
            num2 = num;
            i2 |= composerStartRestartGroup.changed(num2) ? 131072 : 65536;
        } else {
            num2 = num;
        }
        if ((1572864 & i) == 0) {
            z4 = z2;
            i2 |= composerStartRestartGroup.changed(z4) ? 1048576 : 524288;
        } else {
            z4 = z2;
        }
        if ((12582912 & i) == 0) {
            function04 = function0;
            i2 |= composerStartRestartGroup.changedInstance(function04) ? 8388608 : 4194304;
        } else {
            function04 = function0;
        }
        if ((100663296 & i) == 0) {
            function05 = function02;
            i2 |= composerStartRestartGroup.changedInstance(function05) ? 67108864 : GroupFlagsKt.HasAuxSlotFlag;
        } else {
            function05 = function02;
        }
        if ((805306368 & i) == 0) {
            function06 = function03;
            i2 |= composerStartRestartGroup.changedInstance(function06) ? GroupFlagsKt.HasMovableContentFlag : GroupFlagsKt.IsMovableContentFlag;
        } else {
            function06 = function03;
        }
        if (composerStartRestartGroup.shouldExecute((306783379 & i2) != 306783378, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-307882663, i2, -1, "com.example.ui.screens.OtpHeroSuccessContent (HomeScreen.kt:410)");
            }
            ProvidableCompositionLocal<CopyOtpPalette> localCopyOtpPalette = ThemeKt.getLocalCopyOtpPalette();
            int i3 = i2;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localCopyOtpPalette);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final CopyOtpPalette copyOtpPalette = (CopyOtpPalette) objConsume;
            final String str8 = str5;
            final String str9 = str6;
            final String str10 = str7;
            final boolean z5 = z4;
            final Function0<Unit> function07 = function04;
            final Function0<Unit> function08 = function05;
            final Function0<Unit> function09 = function06;
            composer2 = composerStartRestartGroup;
            FintechComponentsKt.m8591FintechCardHsRjFd4(TestTagKt.testTag(Modifier.INSTANCE, "extraction_success_card"), 0L, 0L, 0.0f, z, ComposableLambdaKt.rememberComposableLambda(516042504, true, new Function3() { // from class: com.example.ui.screens.HomeScreenKt$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return HomeScreenKt.OtpHeroSuccessContent$lambda$0(copyOtpPalette, num2, z3, str8, str9, str10, str, z5, function08, function07, function09, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composer2, (i3 & 57344) | 196614, 14);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.ui.screens.HomeScreenKt$$ExternalSyntheticLambda14
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return HomeScreenKt.OtpHeroSuccessContent$lambda$1(str, str2, str3, str4, z, num, z2, function0, function02, function03, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit OtpHeroSuccessContent$lambda$0(final CopyOtpPalette copyOtpPalette, Integer num, boolean z, String str, String str2, String str3, final String str4, boolean z2, Function0 function0, Function0 function02, Function0 function03, ColumnScope FintechCard, Composer composer, int i) {
        Function0<ComposeUiNode> function04;
        Function0<ComposeUiNode> function05;
        Function0<ComposeUiNode> function06;
        Function0<ComposeUiNode> function07;
        Function0<ComposeUiNode> function08;
        Function0<ComposeUiNode> function09;
        Function0<ComposeUiNode> function010;
        Function0<ComposeUiNode> function011;
        Function0<ComposeUiNode> function012;
        Intrinsics.checkNotNullParameter(FintechCard, "$this$FintechCard");
        ComposerKt.sourceInformation(composer, "C417@16777L7248:HomeScreen.kt#2thlc2");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(516042504, i, -1, "com.example.ui.screens.OtpHeroSuccessContent.<anonymous> (HomeScreen.kt:417)");
            }
            Modifier modifierM1042padding3ABfNKs = PaddingKt.m1042padding3ABfNKs(Modifier.INSTANCE, Dp.m8144constructorimpl(16));
            Arrangement.HorizontalOrVertical horizontalOrVerticalM734spacedBy0680j_4 = Arrangement.INSTANCE.m734spacedBy0680j_4(Dp.m8144constructorimpl(14));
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
                function04 = constructor;
                composer.createNode(function04);
            } else {
                function04 = constructor;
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
            int i4 = ((54 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer, -165552179, "C421@16919L2465,476@19398L2719:HomeScreen.kt#2thlc2");
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Arrangement.HorizontalOrVertical spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(spaceBetween, centerVertically, composer, ((438 >> 3) & 14) | ((438 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, modifierFillMaxWidth$default);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int i5 = ((((438 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                function05 = constructor2;
                composer.createNode(function05);
            } else {
                function05 = constructor2;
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
            int i7 = ((438 >> 6) & 112) | 6;
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -1063403896, "C426@17137L1131:HomeScreen.kt#2thlc2");
            Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM734spacedBy0680j_42 = Arrangement.INSTANCE.m734spacedBy0680j_4(Dp.m8144constructorimpl(10));
            Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(horizontalOrVerticalM734spacedBy0680j_42, centerVertically2, composer, ((432 >> 3) & 14) | ((432 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer, modifierWeight$default);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            int i8 = ((((432 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                function06 = constructor3;
                composer.createNode(function06);
            } else {
                function06 = constructor3;
                composer.useNode();
            }
            Composer composerM4427constructorimpl3 = Updater.m4427constructorimpl(composer);
            Updater.m4435setimpl(composerM4427constructorimpl3, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4435setimpl(composerM4427constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4435setimpl(composerM4427constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4433reconcileimpl(composerM4427constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4435setimpl(composerM4427constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            int i9 = (i8 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            int i10 = ((432 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer, 338064593, "C431@17374L186,436@17581L669:HomeScreen.kt#2thlc2");
            FintechComponentsKt.m8592ServiceCircularBadge6a0pyJM(str, str2, Dp.m8144constructorimpl(40), composer, 384, 0);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM734spacedBy0680j_43 = Arrangement.INSTANCE.m734spacedBy0680j_4(Dp.m8144constructorimpl(2));
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM734spacedBy0680j_43, Alignment.INSTANCE.getStart(), composer, ((48 >> 3) & 14) | ((48 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap4 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composer, companion);
            Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
            int i11 = ((((48 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                function07 = constructor4;
                composer.createNode(function07);
            } else {
                function07 = constructor4;
                composer.useNode();
            }
            Composer composerM4427constructorimpl4 = Updater.m4427constructorimpl(composer);
            Updater.m4435setimpl(composerM4427constructorimpl4, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4435setimpl(composerM4427constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4435setimpl(composerM4427constructorimpl4, Integer.valueOf(iHashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4433reconcileimpl(composerM4427constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4435setimpl(composerM4427constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
            int i12 = (i11 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            int i13 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer, -1424153389, "C439@17788L10,437@17664L333,446@18123L10,444@18022L206:HomeScreen.kt#2thlc2");
            TextKt.m3151TextNvy7gAk(str + " • " + str2, null, copyOtpPalette.m8656getTextPrimary0d7_KjU(), null, 0L, null, null, null, 0L, null, null, 0L, TextOverflow.INSTANCE.m8055getEllipsisgIe3tQ8(), false, 1, 0, null, MaterialTheme.INSTANCE.getTypography(composer, 6).getTitleMedium(), composer, 0, 24960, 110586);
            TextKt.m3151TextNvy7gAk(str3, null, copyOtpPalette.m8657getTextSecondary0d7_KjU(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, 6).getBodySmall(), composer, 0, 0, 131066);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (z) {
                composer.startReplaceGroup(-1062259904);
                ComposerKt.sourceInformation(composer, "453@18328L1024");
                Modifier modifierM279backgroundbw27NRU = BackgroundKt.m279backgroundbw27NRU(Modifier.INSTANCE, copyOtpPalette.m8653getEmeraldSubtle0d7_KjU(), RoundedCornerShapeKt.RoundedCornerShape(50));
                float fM8144constructorimpl = Dp.m8144constructorimpl(1);
                long jM8652getEmerald0d7_KjU = copyOtpPalette.m8652getEmerald0d7_KjU();
                Modifier modifierM1043paddingVpY3zN4 = PaddingKt.m1043paddingVpY3zN4(BorderKt.m291borderxT4_qwU(modifierM279backgroundbw27NRU, fM8144constructorimpl, Color.m5305copywmQWz5c(jM8652getEmerald0d7_KjU, (14 & 1) != 0 ? Color.m5309getAlphaimpl(jM8652getEmerald0d7_KjU) : 0.35f, (14 & 2) != 0 ? Color.m5313getRedimpl(jM8652getEmerald0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m5312getGreenimpl(jM8652getEmerald0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m5310getBlueimpl(jM8652getEmerald0d7_KjU) : 0.0f), RoundedCornerShapeKt.RoundedCornerShape(50)), Dp.m8144constructorimpl(10), Dp.m8144constructorimpl(5));
                Alignment.Vertical centerVertically3 = Alignment.INSTANCE.getCenterVertically();
                Arrangement.HorizontalOrVertical horizontalOrVerticalM734spacedBy0680j_44 = Arrangement.INSTANCE.m734spacedBy0680j_4(Dp.m8144constructorimpl(5));
                ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy3 = RowKt.rowMeasurePolicy(horizontalOrVerticalM734spacedBy0680j_44, centerVertically3, composer, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
                int iHashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                CompositionLocalMap currentCompositionLocalMap5 = composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composer, modifierM1043paddingVpY3zN4);
                Function0<ComposeUiNode> constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                int i14 = ((((432 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp");
                if (!(composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer.startReusableNode();
                if (composer.getInserting()) {
                    function012 = constructor5;
                    composer.createNode(function012);
                } else {
                    function012 = constructor5;
                    composer.useNode();
                }
                Composer composerM4427constructorimpl5 = Updater.m4427constructorimpl(composer);
                Updater.m4435setimpl(composerM4427constructorimpl5, measurePolicyRowMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4435setimpl(composerM4427constructorimpl5, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4435setimpl(composerM4427constructorimpl5, Integer.valueOf(iHashCode5), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4433reconcileimpl(composerM4427constructorimpl5, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4435setimpl(composerM4427constructorimpl5, modifierMaterializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
                int i15 = (i14 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance3 = RowScopeInstance.INSTANCE;
                int i16 = ((432 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer, -1640044363, "C461@18837L267,469@19230L10,467@19129L201:HomeScreen.kt#2thlc2");
                IconKt.m2599Iconww6aTOc(CheckCircleKt.getCheckCircle(Icons.Rounded.INSTANCE), (String) null, SizeKt.m1109size3ABfNKs(Modifier.INSTANCE, Dp.m8144constructorimpl(14)), copyOtpPalette.m8652getEmerald0d7_KjU(), composer, 432, 0);
                TextKt.m3151TextNvy7gAk("کپی شد", null, copyOtpPalette.m8652getEmerald0d7_KjU(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, 6).getLabelSmall(), composer, 6, 0, 131066);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-1061257984);
                composer.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier modifierM1043paddingVpY3zN42 = PaddingKt.m1043paddingVpY3zN4(BorderKt.m291borderxT4_qwU(BackgroundKt.m279backgroundbw27NRU(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), copyOtpPalette.m8654getInsetSurface0d7_KjU(), RoundedCornerShapeKt.m1372RoundedCornerShape0680j_4(Dp.m8144constructorimpl(12))), Dp.m8144constructorimpl(1), copyOtpPalette.m8646getBorderHairline0d7_KjU(), RoundedCornerShapeKt.m1372RoundedCornerShape0680j_4(Dp.m8144constructorimpl(12))), Dp.m8144constructorimpl(14), Dp.m8144constructorimpl(12));
            Arrangement.HorizontalOrVertical spaceBetween2 = Arrangement.INSTANCE.getSpaceBetween();
            Alignment.Vertical centerVertically4 = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy4 = RowKt.rowMeasurePolicy(spaceBetween2, centerVertically4, composer, ((432 >> 3) & 14) | ((432 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap6 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier6 = ComposedModifierKt.materializeModifier(composer, modifierM1043paddingVpY3zN42);
            Function0<ComposeUiNode> constructor6 = ComposeUiNode.INSTANCE.getConstructor();
            int i17 = ((((432 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                function08 = constructor6;
                composer.createNode(function08);
            } else {
                function08 = constructor6;
                composer.useNode();
            }
            Composer composerM4427constructorimpl6 = Updater.m4427constructorimpl(composer);
            Updater.m4435setimpl(composerM4427constructorimpl6, measurePolicyRowMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4435setimpl(composerM4427constructorimpl6, currentCompositionLocalMap6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4435setimpl(composerM4427constructorimpl6, Integer.valueOf(iHashCode6), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4433reconcileimpl(composerM4427constructorimpl6, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4435setimpl(composerM4427constructorimpl6, modifierMaterializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
            int i18 = (i17 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance4 = RowScopeInstance.INSTANCE;
            int i19 = ((432 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer, 206489521, "C485@19946L289,485@19870L365,494@20253L1850:HomeScreen.kt#2thlc2");
            CompositionLocalKt.CompositionLocalProvider(CompositionLocalsKt.getLocalLayoutDirection().provides(LayoutDirection.Ltr), ComposableLambdaKt.rememberComposableLambda(-1787513191, true, new Function2() { // from class: com.example.ui.screens.HomeScreenKt$$ExternalSyntheticLambda15
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return HomeScreenKt.OtpHeroSuccessContent$lambda$0$0$1$0(copyOtpPalette, str4, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), composer, ProvidedValue.$stable | 48);
            Alignment.Vertical centerVertically5 = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM734spacedBy0680j_45 = Arrangement.INSTANCE.m734spacedBy0680j_4(Dp.m8144constructorimpl(6));
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier.Companion companion2 = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy5 = RowKt.rowMeasurePolicy(horizontalOrVerticalM734spacedBy0680j_45, centerVertically5, composer, ((432 >> 3) & 14) | ((432 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap7 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier7 = ComposedModifierKt.materializeModifier(composer, companion2);
            Function0<ComposeUiNode> constructor7 = ComposeUiNode.INSTANCE.getConstructor();
            int i20 = ((((432 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                function09 = constructor7;
                composer.createNode(function09);
            } else {
                function09 = constructor7;
                composer.useNode();
            }
            Composer composerM4427constructorimpl7 = Updater.m4427constructorimpl(composer);
            Updater.m4435setimpl(composerM4427constructorimpl7, measurePolicyRowMeasurePolicy5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4435setimpl(composerM4427constructorimpl7, currentCompositionLocalMap7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4435setimpl(composerM4427constructorimpl7, Integer.valueOf(iHashCode7), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4433reconcileimpl(composerM4427constructorimpl7, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4435setimpl(composerM4427constructorimpl7, modifierMaterializeModifier7, ComposeUiNode.INSTANCE.getSetModifier());
            int i21 = (i20 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance5 = RowScopeInstance.INSTANCE;
            int i22 = ((432 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer, -1565424522, "C513@21122L153,511@21024L1061:HomeScreen.kt#2thlc2");
            if (z2) {
                composer.startReplaceGroup(-1565431188);
                ComposerKt.sourceInformation(composer, "502@20675L305,499@20491L489");
                IconButtonKt.IconButton(function0, TestTagKt.testTag(Modifier.INSTANCE, "send_otp_notification_button"), false, null, null, null, ComposableLambdaKt.rememberComposableLambda(2075438902, true, new Function2() { // from class: com.example.ui.screens.HomeScreenKt$$ExternalSyntheticLambda16
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return HomeScreenKt.OtpHeroSuccessContent$lambda$0$0$1$1$0(copyOtpPalette, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composer, 54), composer, 1572912, 60);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-1564915131);
                composer.endReplaceGroup();
            }
            ButtonKt.Button(function02, TestTagKt.testTag(SizeKt.m1095height3ABfNKs(Modifier.INSTANCE, Dp.m8144constructorimpl(48)), "copy_extracted_code_button"), false, RoundedCornerShapeKt.m1372RoundedCornerShape0680j_4(Dp.m8144constructorimpl(10)), ButtonDefaults.INSTANCE.m2202buttonColorsro_MJ88(ColorKt.getElectricBlue(), Color.INSTANCE.m5344getWhite0d7_KjU(), 0L, 0L, composer, 24624, 12), null, null, PaddingKt.m1037PaddingValuesYgX7TsA$default(Dp.m8144constructorimpl(14), 0.0f, 2, null), null, ComposableSingletons$HomeScreenKt.INSTANCE.getLambda$1260688173$app(), composer, 817889328, 356);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (num == null || !z) {
                composer.startReplaceGroup(-158732924);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-160492515);
                ComposerKt.sourceInformation(composer, "538@22202L1799");
                Modifier modifierM1043paddingVpY3zN43 = PaddingKt.m1043paddingVpY3zN4(BorderKt.m291borderxT4_qwU(BackgroundKt.m279backgroundbw27NRU(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), copyOtpPalette.m8648getCardElevated0d7_KjU(), RoundedCornerShapeKt.m1372RoundedCornerShape0680j_4(Dp.m8144constructorimpl(10))), Dp.m8144constructorimpl(1), copyOtpPalette.m8646getBorderHairline0d7_KjU(), RoundedCornerShapeKt.m1372RoundedCornerShape0680j_4(Dp.m8144constructorimpl(10))), Dp.m8144constructorimpl(12), Dp.m8144constructorimpl(4));
                Arrangement.HorizontalOrVertical spaceBetween3 = Arrangement.INSTANCE.getSpaceBetween();
                Alignment.Vertical centerVertically6 = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy6 = RowKt.rowMeasurePolicy(spaceBetween3, centerVertically6, composer, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
                int iHashCode8 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                CompositionLocalMap currentCompositionLocalMap8 = composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier8 = ComposedModifierKt.materializeModifier(composer, modifierM1043paddingVpY3zN43);
                Function0<ComposeUiNode> constructor8 = ComposeUiNode.INSTANCE.getConstructor();
                int i23 = ((((432 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp");
                if (!(composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer.startReusableNode();
                if (composer.getInserting()) {
                    function010 = constructor8;
                    composer.createNode(function010);
                } else {
                    function010 = constructor8;
                    composer.useNode();
                }
                Composer composerM4427constructorimpl8 = Updater.m4427constructorimpl(composer);
                Updater.m4435setimpl(composerM4427constructorimpl8, measurePolicyRowMeasurePolicy6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4435setimpl(composerM4427constructorimpl8, currentCompositionLocalMap8, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4435setimpl(composerM4427constructorimpl8, Integer.valueOf(iHashCode8), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4433reconcileimpl(composerM4427constructorimpl8, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4435setimpl(composerM4427constructorimpl8, modifierMaterializeModifier8, ComposeUiNode.INSTANCE.getSetModifier());
                int i24 = (i23 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance6 = RowScopeInstance.INSTANCE;
                int i25 = ((432 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer, 1496403308, "C547@22709L801,567@23703L280,564@23532L451:HomeScreen.kt#2thlc2");
                Alignment.Vertical centerVertically7 = Alignment.INSTANCE.getCenterVertically();
                Arrangement.HorizontalOrVertical horizontalOrVerticalM734spacedBy0680j_46 = Arrangement.INSTANCE.m734spacedBy0680j_4(Dp.m8144constructorimpl(6));
                ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Modifier.Companion companion3 = Modifier.INSTANCE;
                MeasurePolicy measurePolicyRowMeasurePolicy7 = RowKt.rowMeasurePolicy(horizontalOrVerticalM734spacedBy0680j_46, centerVertically7, composer, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
                int iHashCode9 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                CompositionLocalMap currentCompositionLocalMap9 = composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier9 = ComposedModifierKt.materializeModifier(composer, companion3);
                Function0<ComposeUiNode> constructor9 = ComposeUiNode.INSTANCE.getConstructor();
                int i26 = ((((432 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp");
                if (!(composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer.startReusableNode();
                if (composer.getInserting()) {
                    function011 = constructor9;
                    composer.createNode(function011);
                } else {
                    function011 = constructor9;
                    composer.useNode();
                }
                Composer composerM4427constructorimpl9 = Updater.m4427constructorimpl(composer);
                Updater.m4435setimpl(composerM4427constructorimpl9, measurePolicyRowMeasurePolicy7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4435setimpl(composerM4427constructorimpl9, currentCompositionLocalMap9, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4435setimpl(composerM4427constructorimpl9, Integer.valueOf(iHashCode9), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4433reconcileimpl(composerM4427constructorimpl9, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4435setimpl(composerM4427constructorimpl9, modifierMaterializeModifier9, ComposeUiNode.INSTANCE.getSetModifier());
                int i27 = (i26 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance7 = RowScopeInstance.INSTANCE;
                int i28 = ((432 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer, -555999009, "C551@22909L260,559@23383L10,557@23194L294:HomeScreen.kt#2thlc2");
                IconKt.m2599Iconww6aTOc(TimerKt.getTimer(Icons.Outlined.INSTANCE), (String) null, SizeKt.m1109size3ABfNKs(Modifier.INSTANCE, Dp.m8144constructorimpl(16)), copyOtpPalette.m8642getAmber0d7_KjU(), composer, 432, 0);
                TextKt.m3151TextNvy7gAk("پاک\u200cسازی حافظه تا " + OtpExtractor.INSTANCE.toPersianDigits(String.valueOf(num.intValue())) + " ثانیه دیگر", null, copyOtpPalette.m8657getTextSecondary0d7_KjU(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, 6).getBodySmall(), composer, 0, 0, 131066);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                IconButtonKt.IconButton(function03, TestTagKt.testTag(Modifier.INSTANCE, "clear_clipboard_now_button"), false, null, null, null, ComposableLambdaKt.rememberComposableLambda(-173670757, true, new Function2() { // from class: com.example.ui.screens.HomeScreenKt$$ExternalSyntheticLambda17
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return HomeScreenKt.OtpHeroSuccessContent$lambda$0$0$2$1(copyOtpPalette, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composer, 54), composer, 1572912, 60);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endReplaceGroup();
            }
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
    public static final Unit OtpHeroSuccessContent$lambda$0$0$1$0(CopyOtpPalette copyOtpPalette, String str, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C486@19968L249:HomeScreen.kt#2thlc2");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1787513191, i, -1, "com.example.ui.screens.OtpHeroSuccessContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HomeScreen.kt:486)");
            }
            TextKt.m3151TextNvy7gAk(str, TestTagKt.testTag(Modifier.INSTANCE, "extracted_otp_code_text"), copyOtpPalette.m8656getTextPrimary0d7_KjU(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, TypeKt.getOtpCodeDisplayStyle(), composer, 48, 0, 131064);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OtpHeroSuccessContent$lambda$0$0$1$1$0(CopyOtpPalette copyOtpPalette, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C503@20705L249:HomeScreen.kt#2thlc2");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2075438902, i, -1, "com.example.ui.screens.OtpHeroSuccessContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HomeScreen.kt:503)");
            }
            IconKt.m2599Iconww6aTOc(NotificationsActiveKt.getNotificationsActive(Icons.Outlined.INSTANCE), "نمایش در اعلان", (Modifier) null, copyOtpPalette.m8657getTextSecondary0d7_KjU(), composer, 48, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OtpHeroSuccessContent$lambda$0$0$2$1(CopyOtpPalette copyOtpPalette, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C568@23729L232:HomeScreen.kt#2thlc2");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-173670757, i, -1, "com.example.ui.screens.OtpHeroSuccessContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HomeScreen.kt:568)");
            }
            IconKt.m2599Iconww6aTOc(DeleteSweepKt.getDeleteSweep(Icons.Rounded.INSTANCE), "پاک\u200cسازی فوری حافظه موقت", (Modifier) null, copyOtpPalette.m8656getTextPrimary0d7_KjU(), composer, 48, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit OtpHeroSuccessContent$lambda$1(String str, String str2, String str3, String str4, boolean z, Integer num, boolean z2, Function0 function0, Function0 function02, Function0 function03, int i, Composer composer, int i2) {
        OtpHeroSuccessContent(str, str2, str3, str4, z, num, z2, function0, function02, function03, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
