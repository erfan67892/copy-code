package com.example.ui.screens;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.outlined.DeleteOutlineKt;
import androidx.compose.material.icons.outlined.HistoryKt;
import androidx.compose.material.icons.outlined.VisibilityOffKt;
import androidx.compose.material.icons.rounded.ContentCopyKt;
import androidx.compose.material3.AndroidAlertDialog_androidKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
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
import com.example.domain.otp.OtpExtractor;
import com.example.ui.CopyOtpAppKt;
import com.example.ui.components.FintechComponentsKt;
import com.example.ui.theme.ColorKt;
import com.example.ui.theme.CopyOtpPalette;
import com.example.ui.theme.ThemeKt;
import com.example.ui.theme.TypeKt;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* compiled from: HistoryScreen.kt */
@Metadata(d1 = {"\u0000H\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0007\u001a\u008b\u0001\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\t2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00010\t2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00010\r2\b\b\u0002\u0010\u000f\u001a\u00020\u0010H\u0007b\u0002\b\u0012b\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015¢\u0006\u0002\u0010\u0011\u001aK\u0010\u0016\u001a\u00020\u00012\u0006\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00192\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00010\r2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00010\rH\u0003b\u0002\b\u0012b\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015¢\u0006\u0002\u0010\u001c\u001a\u0010\u0010\u001d\u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u000bH\u0002¨\u0006\u001f²\u0006\n\u0010 \u001a\u00020\u0006X\u008a\u008e\u0002"}, d2 = {"HistoryScreen", "", CopyOtpAppKt.ROUTE_HISTORY, "", "Lcom/example/data/local/OtpHistoryEntity;", "showHistoryLog", "", "keepOriginalDigits", "onCopyItem", "Lkotlin/Function1;", "onDeleteItem", "", "onClearAll", "Lkotlin/Function0;", "onEnableHistoryLog", "modifier", "Landroidx/compose/ui/Modifier;", "(Ljava/util/List;ZZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "HistoryRateRow", "item", "displayCode", "", "onCopy", "onDelete", "(Lcom/example/data/local/OtpHistoryEntity;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "formatTimestamp", "millis", "app", "showConfirmClearDialog"}, k = 2, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
/* loaded from: classes5.dex */
public final class HistoryScreenKt {
    private static final void HistoryRateRow(final OtpHistoryEntity otpHistoryEntity, final String str, final Function0<Unit> function0, final Function0<Unit> function02, Composer composer, final int i) {
        Composer composer2;
        Function0<ComposeUiNode> function03;
        Function0<ComposeUiNode> function04;
        Function0<ComposeUiNode> function05;
        Function0<ComposeUiNode> function06;
        Composer composerStartRestartGroup = composer.startRestartGroup(-2109586257);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(HistoryRateRow)N(item,displayCode,onCopy,onDelete)252@9801L7,254@9814L2602:HistoryScreen.kt#2thlc2");
        int i2 = i;
        if ((i & 6) == 0) {
            i2 |= (i & 8) == 0 ? composerStartRestartGroup.changed(otpHistoryEntity) : composerStartRestartGroup.changedInstance(otpHistoryEntity) ? 4 : 2;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function02) ? 2048 : 1024;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 1171) != 1170, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2109586257, i2, -1, "com.example.ui.screens.HistoryRateRow (HistoryScreen.kt:251)");
            }
            ProvidableCompositionLocal<CopyOtpPalette> localCopyOtpPalette = ThemeKt.getLocalCopyOtpPalette();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localCopyOtpPalette);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final CopyOtpPalette copyOtpPalette = (CopyOtpPalette) objConsume;
            Modifier modifierTestTag = TestTagKt.testTag(PaddingKt.m1043paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m8144constructorimpl(14), Dp.m8144constructorimpl(12)), "history_item_card_" + otpHistoryEntity.getId());
            Arrangement.HorizontalOrVertical spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(spaceBetween, centerVertically, composerStartRestartGroup, ((432 >> 3) & 14) | ((432 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierTestTag);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int i3 = ((((432 << 3) & 112) << 6) & 896) | 6;
            int i4 = i2;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                function03 = constructor;
                composerStartRestartGroup.createNode(function03);
            } else {
                function03 = constructor;
                composerStartRestartGroup.useNode();
            }
            Composer composerM4427constructorimpl = Updater.m4427constructorimpl(composerStartRestartGroup);
            Updater.m4435setimpl(composerM4427constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4435setimpl(composerM4427constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4435setimpl(composerM4427constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4433reconcileimpl(composerM4427constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4435setimpl(composerM4427constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            int i5 = (i3 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i6 = ((432 >> 6) & 112) | 6;
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1958889155, "C262@10117L1073,290@11200L1210:HistoryScreen.kt#2thlc2");
            Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
            composer2 = composerStartRestartGroup;
            Arrangement.HorizontalOrVertical horizontalOrVerticalM734spacedBy0680j_4 = Arrangement.INSTANCE.m734spacedBy0680j_4(Dp.m8144constructorimpl(10));
            Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(horizontalOrVerticalM734spacedBy0680j_4, centerVertically2, composerStartRestartGroup, ((432 >> 3) & 14) | ((432 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierWeight$default);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int i7 = ((((432 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                function04 = constructor2;
                composerStartRestartGroup.createNode(function04);
            } else {
                function04 = constructor2;
                composerStartRestartGroup.useNode();
            }
            Composer composerM4427constructorimpl2 = Updater.m4427constructorimpl(composerStartRestartGroup);
            Updater.m4435setimpl(composerM4427constructorimpl2, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4435setimpl(composerM4427constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4435setimpl(composerM4427constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4433reconcileimpl(composerM4427constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4435setimpl(composerM4427constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            int i8 = (i7 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            int i9 = ((432 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1313268774, "C267@10314L164,272@10491L689:HistoryScreen.kt#2thlc2");
            FintechComponentsKt.m8592ServiceCircularBadge6a0pyJM(otpHistoryEntity.getServiceName(), otpHistoryEntity.getCategoryLabel(), Dp.m8144constructorimpl(38), composerStartRestartGroup, 384, 0);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM734spacedBy0680j_42 = Arrangement.INSTANCE.m734spacedBy0680j_4(Dp.m8144constructorimpl(2));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM734spacedBy0680j_42, Alignment.INSTANCE.getStart(), composerStartRestartGroup, ((48 >> 3) & 14) | ((48 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            int i10 = ((((48 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                function05 = constructor3;
                composerStartRestartGroup.createNode(function05);
            } else {
                function05 = constructor3;
                composerStartRestartGroup.useNode();
            }
            Composer composerM4427constructorimpl3 = Updater.m4427constructorimpl(composerStartRestartGroup);
            Updater.m4435setimpl(composerM4427constructorimpl3, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4435setimpl(composerM4427constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4435setimpl(composerM4427constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4433reconcileimpl(composerM4427constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4435setimpl(composerM4427constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            int i11 = (i10 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i12 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1057290982, "C275@10659L10,273@10566L269,282@10989L10,280@10852L314:HistoryScreen.kt#2thlc2");
            TextKt.m3151TextNvy7gAk(otpHistoryEntity.getServiceName(), null, copyOtpPalette.m8656getTextPrimary0d7_KjU(), null, 0L, null, null, null, 0L, null, null, 0L, TextOverflow.INSTANCE.m8055getEllipsisgIe3tQ8(), false, 1, 0, null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 6).getTitleSmall(), composerStartRestartGroup, 0, 24960, 110586);
            TextKt.m3151TextNvy7gAk(otpHistoryEntity.getCategoryLabel() + " • " + formatTimestamp(otpHistoryEntity.getTimestamp()), null, copyOtpPalette.m8657getTextSecondary0d7_KjU(), null, 0L, null, null, null, 0L, null, null, 0L, TextOverflow.INSTANCE.m8055getEllipsisgIe3tQ8(), false, 1, 0, null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 6).getBodySmall(), composerStartRestartGroup, 0, 24960, 110586);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Alignment.Vertical centerVertically3 = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier.Companion companion2 = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy3 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically3, composerStartRestartGroup, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion2);
            Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
            int i13 = ((((384 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                function06 = constructor4;
                composerStartRestartGroup.createNode(function06);
            } else {
                function06 = constructor4;
                composerStartRestartGroup.useNode();
            }
            Composer composerM4427constructorimpl4 = Updater.m4427constructorimpl(composerStartRestartGroup);
            Updater.m4435setimpl(composerM4427constructorimpl4, measurePolicyRowMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4435setimpl(composerM4427constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4435setimpl(composerM4427constructorimpl4, Integer.valueOf(iHashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4433reconcileimpl(composerM4427constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4435setimpl(composerM4427constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
            int i14 = (i13 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance3 = RowScopeInstance.INSTANCE;
            int i15 = ((384 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 812593541, "C291@11342L188,291@11266L264,302@11682L279,299@11544L417,314@12117L283,311@11975L425:HistoryScreen.kt#2thlc2");
            CompositionLocalKt.CompositionLocalProvider(CompositionLocalsKt.getLocalLayoutDirection().provides(LayoutDirection.Ltr), ComposableLambdaKt.rememberComposableLambda(-15321264, true, new Function2() { // from class: com.example.ui.screens.HistoryScreenKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return HistoryScreenKt.HistoryRateRow$lambda$0$1$0(copyOtpPalette, str, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, ProvidedValue.$stable | 48);
            IconButtonKt.IconButton(function0, TestTagKt.testTag(Modifier.INSTANCE, "history_copy_button_" + otpHistoryEntity.getId()), false, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1464317518, true, new Function2() { // from class: com.example.ui.screens.HistoryScreenKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return HistoryScreenKt.HistoryRateRow$lambda$0$1$1(str, copyOtpPalette, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, ((i4 >> 6) & 14) | 1572864, 60);
            IconButtonKt.IconButton(function02, TestTagKt.testTag(Modifier.INSTANCE, "history_delete_button_" + otpHistoryEntity.getId()), false, null, null, null, ComposableLambdaKt.rememberComposableLambda(1778161755, true, new Function2() { // from class: com.example.ui.screens.HistoryScreenKt$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return HistoryScreenKt.HistoryRateRow$lambda$0$1$2(copyOtpPalette, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, ((i4 >> 9) & 14) | 1572864, 60);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.ui.screens.HistoryScreenKt$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return HistoryScreenKt.HistoryRateRow$lambda$1(otpHistoryEntity, str, function0, function02, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HistoryRateRow$lambda$0$1$0(CopyOtpPalette copyOtpPalette, String str, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C292@11360L156:HistoryScreen.kt#2thlc2");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-15321264, i, -1, "com.example.ui.screens.HistoryRateRow.<anonymous>.<anonymous>.<anonymous> (HistoryScreen.kt:292)");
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
    public static final Unit HistoryRateRow$lambda$0$1$1(String str, CopyOtpPalette copyOtpPalette, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C303@11700L247:HistoryScreen.kt#2thlc2");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1464317518, i, -1, "com.example.ui.screens.HistoryRateRow.<anonymous>.<anonymous>.<anonymous> (HistoryScreen.kt:303)");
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HistoryRateRow$lambda$0$1$2(CopyOtpPalette copyOtpPalette, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C315@12135L251:HistoryScreen.kt#2thlc2");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1778161755, i, -1, "com.example.ui.screens.HistoryRateRow.<anonymous>.<anonymous>.<anonymous> (HistoryScreen.kt:315)");
            }
            IconKt.m2599Iconww6aTOc(DeleteOutlineKt.getDeleteOutline(Icons.Outlined.INSTANCE), "حذف کد از تاریخچه", SizeKt.m1109size3ABfNKs(Modifier.INSTANCE, Dp.m8144constructorimpl(19)), copyOtpPalette.m8657getTextSecondary0d7_KjU(), composer, 432, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit HistoryRateRow$lambda$1(OtpHistoryEntity otpHistoryEntity, String str, Function0 function0, Function0 function02, int i, Composer composer, int i2) {
        HistoryRateRow(otpHistoryEntity, str, function0, function02, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void HistoryScreen(final List<OtpHistoryEntity> history, final boolean z, final boolean z2, final Function1<? super OtpHistoryEntity, Unit> onCopyItem, final Function1<? super Long, Unit> onDeleteItem, final Function0<Unit> onClearAll, final Function0<Unit> onEnableHistoryLog, Modifier modifier, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        final Modifier modifier3;
        final MutableState mutableState;
        Object obj;
        final CopyOtpPalette copyOtpPalette;
        long j;
        final MutableState mutableState2;
        Function0<ComposeUiNode> function0;
        Function0<ComposeUiNode> function02;
        Intrinsics.checkNotNullParameter(history, "history");
        Intrinsics.checkNotNullParameter(onCopyItem, "onCopyItem");
        Intrinsics.checkNotNullParameter(onDeleteItem, "onDeleteItem");
        Intrinsics.checkNotNullParameter(onClearAll, "onClearAll");
        Intrinsics.checkNotNullParameter(onEnableHistoryLog, "onEnableHistoryLog");
        Composer composerStartRestartGroup = composer.startRestartGroup(912936735);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(HistoryScreen)N(history,showHistoryLog,keepOriginalDigits,onCopyItem,onDeleteItem,onClearAll,onEnableHistoryLog,modifier)67@2864L7,68@2906L34,159@6402L1988,155@6205L2185:HistoryScreen.kt#2thlc2");
        int i3 = i;
        if ((i & 6) == 0) {
            i3 |= (i & 8) == 0 ? composerStartRestartGroup.changed(history) : composerStartRestartGroup.changedInstance(history) ? 4 : 2;
        }
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changed(z2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onCopyItem) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onDeleteItem) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onClearAll) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onEnableHistoryLog) ? 1048576 : 524288;
        }
        int i4 = i2 & 128;
        if (i4 != 0) {
            i3 |= 12582912;
            modifier2 = modifier;
        } else if ((i & 12582912) == 0) {
            modifier2 = modifier;
            i3 |= composerStartRestartGroup.changed(modifier2) ? 8388608 : 4194304;
        } else {
            modifier2 = modifier;
        }
        if (composerStartRestartGroup.shouldExecute((i3 & 4793491) != 4793490, i3 & 1)) {
            Modifier.Companion companion = i4 != 0 ? Modifier.INSTANCE : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(912936735, i3, -1, "com.example.ui.screens.HistoryScreen (HistoryScreen.kt:66)");
            }
            ProvidableCompositionLocal<CopyOtpPalette> localCopyOtpPalette = ThemeKt.getLocalCopyOtpPalette();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localCopyOtpPalette);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final CopyOtpPalette copyOtpPalette2 = (CopyOtpPalette) objConsume;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1158886081, "CC(remember):HistoryScreen.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            MutableState mutableState3 = (MutableState) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (!z) {
                composerStartRestartGroup.startReplaceGroup(1565847449);
                ComposerKt.sourceInformation(composerStartRestartGroup, "71@2977L1835");
                Modifier modifierM1042padding3ABfNKs = PaddingKt.m1042padding3ABfNKs(SizeKt.fillMaxSize$default(companion, 0.0f, 1, null), Dp.m8144constructorimpl(20));
                Alignment center = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
                int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1042padding3ABfNKs);
                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                int i5 = ((((48 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    function02 = constructor;
                    composerStartRestartGroup.createNode(function02);
                } else {
                    function02 = constructor;
                    composerStartRestartGroup.useNode();
                }
                Composer composerM4427constructorimpl = Updater.m4427constructorimpl(composerStartRestartGroup);
                Updater.m4435setimpl(composerM4427constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4435setimpl(composerM4427constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4435setimpl(composerM4427constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4433reconcileimpl(composerM4427constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4435setimpl(composerM4427constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                int i6 = (i5 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                int i7 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 531741007, "C77@3162L1640,77@3150L1652:HistoryScreen.kt#2thlc2");
                FintechComponentsKt.m8591FintechCardHsRjFd4(null, 0L, 0L, 0.0f, false, ComposableLambdaKt.rememberComposableLambda(-2134150159, true, new Function3() { // from class: com.example.ui.screens.HistoryScreenKt$$ExternalSyntheticLambda18
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj2, Object obj3, Object obj4) {
                        return HistoryScreenKt.HistoryScreen$lambda$3$0(copyOtpPalette2, onEnableHistoryLog, (ColumnScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 31);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final Modifier modifier4 = companion;
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.ui.screens.HistoryScreenKt$$ExternalSyntheticLambda19
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return HistoryScreenKt.HistoryScreen$lambda$4(history, z, z2, onCopyItem, onDeleteItem, onClearAll, onEnableHistoryLog, modifier4, i, i2, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            int i8 = i3;
            composerStartRestartGroup.startReplaceGroup(1567640675);
            composerStartRestartGroup.endReplaceGroup();
            if (history.isEmpty()) {
                composerStartRestartGroup.startReplaceGroup(1567710890);
                ComposerKt.sourceInformation(composerStartRestartGroup, "119@4872L1306");
                Modifier modifierM1042padding3ABfNKs2 = PaddingKt.m1042padding3ABfNKs(SizeKt.fillMaxSize$default(companion, 0.0f, 1, null), Dp.m8144constructorimpl(20));
                Alignment center2 = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(center2, false);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
                int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1042padding3ABfNKs2);
                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                int i9 = ((((48 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    function0 = constructor2;
                    composerStartRestartGroup.createNode(function0);
                } else {
                    function0 = constructor2;
                    composerStartRestartGroup.useNode();
                }
                Composer composerM4427constructorimpl2 = Updater.m4427constructorimpl(composerStartRestartGroup);
                Updater.m4435setimpl(composerM4427constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4435setimpl(composerM4427constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4435setimpl(composerM4427constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4433reconcileimpl(composerM4427constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4435setimpl(composerM4427constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                int i10 = (i9 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                int i11 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1645576937, "C125@5057L1111,125@5045L1123:HistoryScreen.kt#2thlc2");
                FintechComponentsKt.m8591FintechCardHsRjFd4(null, 0L, 0L, 0.0f, false, ComposableLambdaKt.rememberComposableLambda(1441200808, true, new Function3() { // from class: com.example.ui.screens.HistoryScreenKt$$ExternalSyntheticLambda20
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj2, Object obj3, Object obj4) {
                        return HistoryScreenKt.HistoryScreen$lambda$5$0(copyOtpPalette2, (ColumnScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 31);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup2 != null) {
                    final Modifier modifier5 = companion;
                    scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.example.ui.screens.HistoryScreenKt$$ExternalSyntheticLambda21
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return HistoryScreenKt.HistoryScreen$lambda$6(history, z, z2, onCopyItem, onDeleteItem, onClearAll, onEnableHistoryLog, modifier5, i, i2, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            Modifier modifier6 = companion;
            composerStartRestartGroup.startReplaceGroup(1568995747);
            composerStartRestartGroup.endReplaceGroup();
            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(modifier6, 0.0f, 1, null);
            PaddingValues paddingValuesM1036PaddingValuesYgX7TsA = PaddingKt.m1036PaddingValuesYgX7TsA(Dp.m8144constructorimpl(16), Dp.m8144constructorimpl(10));
            Arrangement.HorizontalOrVertical horizontalOrVerticalM734spacedBy0680j_4 = Arrangement.INSTANCE.m734spacedBy0680j_4(Dp.m8144constructorimpl(12));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1158999907, "CC(remember):HistoryScreen.kt#9igjgp");
            boolean zChanged = ((57344 & i8) == 16384) | ((i8 & 14) == 4 || ((i8 & 8) != 0 && composerStartRestartGroup.changedInstance(history))) | composerStartRestartGroup.changed(copyOtpPalette2) | ((i8 & 896) == 256) | ((i8 & 7168) == 2048);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                mutableState = mutableState3;
                obj = new Function1() { // from class: com.example.ui.screens.HistoryScreenKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return HistoryScreenKt.HistoryScreen$lambda$7$0(history, copyOtpPalette2, mutableState, z2, onCopyItem, onDeleteItem, (LazyListScope) obj2);
                    }
                };
                copyOtpPalette = copyOtpPalette2;
                composerStartRestartGroup.updateRememberedValue(obj);
            } else {
                obj = objRememberedValue2;
                copyOtpPalette = copyOtpPalette2;
                mutableState = mutableState3;
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            MutableState mutableState4 = mutableState;
            LazyDslKt.LazyColumn(modifierFillMaxSize$default, null, paddingValuesM1036PaddingValuesYgX7TsA, false, horizontalOrVerticalM734spacedBy0680j_4, null, null, false, null, (Function1) obj, composerStartRestartGroup, 24960, 490);
            if (HistoryScreen$lambda$1(mutableState4)) {
                composerStartRestartGroup.startReplaceGroup(1571249230);
                ComposerKt.sourceInformation(composerStartRestartGroup, "215@8478L34,221@8860L533,236@9423L174,214@8434L1173");
                long jM8648getCardElevated0d7_KjU = copyOtpPalette.m8648getCardElevated0d7_KjU();
                long jM8656getTextPrimary0d7_KjU = copyOtpPalette.m8656getTextPrimary0d7_KjU();
                long jM8657getTextSecondary0d7_KjU = copyOtpPalette.m8657getTextSecondary0d7_KjU();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1159064385, "CC(remember):HistoryScreen.kt#9igjgp");
                Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    j = jM8657getTextSecondary0d7_KjU;
                    mutableState2 = mutableState4;
                    Function0 function03 = new Function0() { // from class: com.example.ui.screens.HistoryScreenKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return HistoryScreenKt.HistoryScreen$lambda$8$0(mutableState2);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(function03);
                    objRememberedValue3 = function03;
                } else {
                    j = jM8657getTextSecondary0d7_KjU;
                    mutableState2 = mutableState4;
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                AndroidAlertDialog_androidKt.m2144AlertDialogOix01E0((Function0) objRememberedValue3, ComposableLambdaKt.rememberComposableLambda(762570218, true, new Function2() { // from class: com.example.ui.screens.HistoryScreenKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return HistoryScreenKt.HistoryScreen$lambda$9(copyOtpPalette, onClearAll, mutableState2, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerStartRestartGroup, 54), null, ComposableLambdaKt.rememberComposableLambda(-605890392, true, new Function2() { // from class: com.example.ui.screens.HistoryScreenKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return HistoryScreenKt.HistoryScreen$lambda$10(mutableState2, copyOtpPalette, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerStartRestartGroup, 54), null, ComposableSingletons$HistoryScreenKt.INSTANCE.m8594getLambda$1974351002$app(), ComposableSingletons$HistoryScreenKt.INSTANCE.getLambda$1636385989$app(), null, jM8648getCardElevated0d7_KjU, 0L, jM8656getTextPrimary0d7_KjU, j, 0.0f, null, composerStartRestartGroup, 1772598, 0, 12948);
                composerStartRestartGroup = composerStartRestartGroup;
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(1572382435);
                composerStartRestartGroup.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier3 = modifier6;
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            modifier3 = modifier2;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup3 = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup3 != null) {
            scopeUpdateScopeEndRestartGroup3.updateScope(new Function2() { // from class: com.example.ui.screens.HistoryScreenKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return HistoryScreenKt.HistoryScreen$lambda$11(history, z, z2, onCopyItem, onDeleteItem, onClearAll, onEnableHistoryLog, modifier3, i, i2, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    private static final boolean HistoryScreen$lambda$1(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    static final Unit HistoryScreen$lambda$10(final MutableState mutableState, final CopyOtpPalette copyOtpPalette, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C237@9462L34,237@9498L85,237@9441L142:HistoryScreen.kt#2thlc2");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-605890392, i, -1, "com.example.ui.screens.HistoryScreen.<anonymous> (HistoryScreen.kt:237)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, 1854886826, "CC(remember):HistoryScreen.kt#9igjgp");
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                Function0 function0 = new Function0() { // from class: com.example.ui.screens.HistoryScreenKt$$ExternalSyntheticLambda15
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return HistoryScreenKt.HistoryScreen$lambda$10$0$0(mutableState);
                    }
                };
                composer.updateRememberedValue(function0);
                objRememberedValue = function0;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-519919349, true, new Function3() { // from class: com.example.ui.screens.HistoryScreenKt$$ExternalSyntheticLambda16
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return HistoryScreenKt.HistoryScreen$lambda$10$1(copyOtpPalette, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54), composer, 805306374, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HistoryScreen$lambda$10$0$0(MutableState mutableState) {
        HistoryScreen$lambda$2(mutableState, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HistoryScreen$lambda$10$1(CopyOtpPalette copyOtpPalette, RowScope TextButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
        ComposerKt.sourceInformation(composer, "C238@9520L45:HistoryScreen.kt#2thlc2");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-519919349, i, -1, "com.example.ui.screens.HistoryScreen.<anonymous>.<anonymous> (HistoryScreen.kt:238)");
            }
            TextKt.m3151TextNvy7gAk("انصراف", null, copyOtpPalette.m8657getTextSecondary0d7_KjU(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 6, 0, 262138);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit HistoryScreen$lambda$11(List list, boolean z, boolean z2, Function1 function1, Function1 function12, Function0 function0, Function0 function02, Modifier modifier, int i, int i2, Composer composer, int i3) {
        HistoryScreen(list, z, z2, function1, function12, function0, function02, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    private static final void HistoryScreen$lambda$2(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HistoryScreen$lambda$3$0(CopyOtpPalette copyOtpPalette, Function0 function0, ColumnScope FintechCard, Composer composer, int i) {
        Function0<ComposeUiNode> function02;
        Intrinsics.checkNotNullParameter(FintechCard, "$this$FintechCard");
        ComposerKt.sourceInformation(composer, "C78@3180L1608:HistoryScreen.kt#2thlc2");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2134150159, i, -1, "com.example.ui.screens.HistoryScreen.<anonymous>.<anonymous> (HistoryScreen.kt:78)");
            }
            Modifier modifierM1042padding3ABfNKs = PaddingKt.m1042padding3ABfNKs(Modifier.INSTANCE, Dp.m8144constructorimpl(24));
            Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM734spacedBy0680j_4 = Arrangement.INSTANCE.m734spacedBy0680j_4(Dp.m8144constructorimpl(12));
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM734spacedBy0680j_4, centerHorizontally, composer, ((438 >> 3) & 14) | ((438 >> 3) & 112));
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
                function02 = constructor;
                composer.createNode(function02);
            } else {
                function02 = constructor;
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
            int i4 = ((438 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer, 874589672, "C83@3426L256,91@3814L10,89@3703L208,96@4073L10,94@3932L238,101@4301L153,99@4191L579:HistoryScreen.kt#2thlc2");
            IconKt.m2599Iconww6aTOc(VisibilityOffKt.getVisibilityOff(Icons.Outlined.INSTANCE), (String) null, SizeKt.m1109size3ABfNKs(Modifier.INSTANCE, Dp.m8144constructorimpl(40)), copyOtpPalette.m8657getTextSecondary0d7_KjU(), composer, 432, 0);
            TextKt.m3151TextNvy7gAk("تاریخچه کدها غیرفعال است", null, copyOtpPalette.m8656getTextPrimary0d7_KjU(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, 6).getTitleMedium(), composer, 6, 0, 131066);
            TextKt.m3151TextNvy7gAk("برای حفظ حریم خصوصی بیشتر، ذخیره ۲۰ کد اخیر خاموش است.", null, copyOtpPalette.m8657getTextSecondary0d7_KjU(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, 6).getBodySmall(), composer, 6, 0, 131066);
            ButtonKt.Button(function0, TestTagKt.testTag(SizeKt.m1095height3ABfNKs(Modifier.INSTANCE, Dp.m8144constructorimpl(48)), "enable_history_from_empty_button"), false, RoundedCornerShapeKt.m1372RoundedCornerShape0680j_4(Dp.m8144constructorimpl(10)), ButtonDefaults.INSTANCE.m2202buttonColorsro_MJ88(ColorKt.getElectricBlue(), Color.INSTANCE.m5344getWhite0d7_KjU(), 0L, 0L, composer, 24624, 12), null, null, null, null, ComposableSingletons$HistoryScreenKt.INSTANCE.m8593getLambda$1347231157$app(), composer, 805306416, 484);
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

    static final Unit HistoryScreen$lambda$4(List list, boolean z, boolean z2, Function1 function1, Function1 function12, Function0 function0, Function0 function02, Modifier modifier, int i, int i2, Composer composer, int i3) {
        HistoryScreen(list, z, z2, function1, function12, function0, function02, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HistoryScreen$lambda$5$0(CopyOtpPalette copyOtpPalette, ColumnScope FintechCard, Composer composer, int i) {
        Function0<ComposeUiNode> function0;
        Intrinsics.checkNotNullParameter(FintechCard, "$this$FintechCard");
        ComposerKt.sourceInformation(composer, "C126@5075L1079:HistoryScreen.kt#2thlc2");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1441200808, i, -1, "com.example.ui.screens.HistoryScreen.<anonymous>.<anonymous> (HistoryScreen.kt:126)");
            }
            Modifier modifierM1042padding3ABfNKs = PaddingKt.m1042padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m8144constructorimpl(28));
            Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM734spacedBy0680j_4 = Arrangement.INSTANCE.m734spacedBy0680j_4(Dp.m8144constructorimpl(10));
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM734spacedBy0680j_4, centerHorizontally, composer, ((438 >> 3) & 14) | ((438 >> 3) & 112));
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
            Updater.m4435setimpl(composerM4427constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4435setimpl(composerM4427constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4435setimpl(composerM4427constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4433reconcileimpl(composerM4427constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4435setimpl(composerM4427constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            int i3 = (i2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i4 = ((438 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer, 412207715, "C133@5386L247,141@5762L10,139@5654L205,146@6039L10,144@5880L256:HistoryScreen.kt#2thlc2");
            IconKt.m2599Iconww6aTOc(HistoryKt.getHistory(Icons.Outlined.INSTANCE), (String) null, SizeKt.m1109size3ABfNKs(Modifier.INSTANCE, Dp.m8144constructorimpl(42)), copyOtpPalette.m8640getAccentBlue0d7_KjU(), composer, 432, 0);
            TextKt.m3151TextNvy7gAk("هنوز کدی ثبت نشده است", null, copyOtpPalette.m8656getTextPrimary0d7_KjU(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, 6).getTitleMedium(), composer, 6, 0, 131066);
            TextKt.m3151TextNvy7gAk("۲۰ کد استخراج\u200cشده اخیر به\u200cصورت خودکار و آفلاین اینجا نمایش داده می\u200cشوند.", null, copyOtpPalette.m8657getTextSecondary0d7_KjU(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, 6).getBodySmall(), composer, 6, 0, 131066);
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

    static final Unit HistoryScreen$lambda$6(List list, boolean z, boolean z2, Function1 function1, Function1 function12, Function0 function0, Function0 function02, Modifier modifier, int i, int i2, Composer composer, int i3) {
        HistoryScreen(list, z, z2, function1, function12, function0, function02, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HistoryScreen$lambda$7$0(final List list, final CopyOtpPalette copyOtpPalette, final MutableState mutableState, final boolean z, final Function1 function1, final Function1 function12, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(904539636, true, new Function3() { // from class: com.example.ui.screens.HistoryScreenKt$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return HistoryScreenKt.HistoryScreen$lambda$7$0$0(list, copyOtpPalette, mutableState, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 3, null);
        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(-1187251669, true, new Function3() { // from class: com.example.ui.screens.HistoryScreenKt$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return HistoryScreenKt.HistoryScreen$lambda$7$0$1(list, copyOtpPalette, z, function1, function12, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 3, null);
        LazyListScope.item$default(LazyColumn, null, null, ComposableSingletons$HistoryScreenKt.INSTANCE.m8596getLambda$23670484$app(), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HistoryScreen$lambda$7$0$0(List list, CopyOtpPalette copyOtpPalette, final MutableState mutableState, LazyItemScope item, Composer composer, int i) {
        Function0<ComposeUiNode> function0;
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C161@6431L1092:HistoryScreen.kt#2thlc2");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(904539636, i, -1, "com.example.ui.screens.HistoryScreen.<anonymous>.<anonymous>.<anonymous> (HistoryScreen.kt:161)");
            }
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Arrangement.HorizontalOrVertical spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(spaceBetween, centerVertically, composer, ((438 >> 3) & 14) | ((438 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierFillMaxWidth$default);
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
            ComposerKt.sourceInformationMarkerStart(composer, -380849777, "C168@6802L10,166@6649L243,174@7031L46,173@6952L33,172@6910L599:HistoryScreen.kt#2thlc2");
            TextKt.m3151TextNvy7gAk("آخرین کدها (" + OtpExtractor.INSTANCE.toPersianDigits(String.valueOf(list.size())) + " مورد)", null, copyOtpPalette.m8657getTextSecondary0d7_KjU(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, 6).getLabelLarge(), composer, 0, 0, 131066);
            ButtonColors buttonColorsM2213textButtonColorsro_MJ88 = ButtonDefaults.INSTANCE.m2213textButtonColorsro_MJ88(0L, copyOtpPalette.m8650getCoral0d7_KjU(), 0L, 0L, composer, 24576, 13);
            Modifier modifierTestTag = TestTagKt.testTag(Modifier.INSTANCE, "delete_all_history_button");
            ComposerKt.sourceInformationMarkerStart(composer, 819007385, "CC(remember):HistoryScreen.kt#9igjgp");
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.ui.screens.HistoryScreenKt$$ExternalSyntheticLambda17
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return HistoryScreenKt.HistoryScreen$lambda$7$0$0$0$0$0(mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.TextButton((Function0) objRememberedValue, modifierTestTag, false, null, buttonColorsM2213textButtonColorsro_MJ88, null, null, null, null, ComposableSingletons$HistoryScreenKt.INSTANCE.getLambda$1263497749$app(), composer, 805306422, 492);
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
    public static final Unit HistoryScreen$lambda$7$0$0$0$0$0(MutableState mutableState) {
        HistoryScreen$lambda$2(mutableState, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HistoryScreen$lambda$7$0$1(final List list, final CopyOtpPalette copyOtpPalette, final boolean z, final Function1 function1, final Function1 function12, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C189@7574L720,189@7562L732:HistoryScreen.kt#2thlc2");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1187251669, i, -1, "com.example.ui.screens.HistoryScreen.<anonymous>.<anonymous>.<anonymous> (HistoryScreen.kt:189)");
            }
            FintechComponentsKt.m8591FintechCardHsRjFd4(null, 0L, 0L, 0.0f, false, ComposableLambdaKt.rememberComposableLambda(-643775972, true, new Function3() { // from class: com.example.ui.screens.HistoryScreenKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return HistoryScreenKt.HistoryScreen$lambda$7$0$1$0(list, copyOtpPalette, z, function1, function12, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54), composer, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 31);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:38:0x010b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit HistoryScreen$lambda$7$0$1$0(java.util.List r22, com.example.ui.theme.CopyOtpPalette r23, boolean r24, kotlin.jvm.functions.Function1 r25, final kotlin.jvm.functions.Function1 r26, androidx.compose.foundation.layout.ColumnScope r27, androidx.compose.runtime.Composer r28, int r29) {
        /*
            Method dump skipped, instructions count: 322
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.screens.HistoryScreenKt.HistoryScreen$lambda$7$0$1$0(java.util.List, com.example.ui.theme.CopyOtpPalette, boolean, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HistoryScreen$lambda$7$0$1$0$0$0$0(Function1 function1, OtpHistoryEntity otpHistoryEntity) {
        function1.invoke(otpHistoryEntity);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HistoryScreen$lambda$7$0$1$0$0$1$0(Function1 function1, OtpHistoryEntity otpHistoryEntity) {
        function1.invoke(Long.valueOf(otpHistoryEntity.getId()));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HistoryScreen$lambda$8$0(MutableState mutableState) {
        HistoryScreen$lambda$2(mutableState, false);
        return Unit.INSTANCE;
    }

    static final Unit HistoryScreen$lambda$9(CopyOtpPalette copyOtpPalette, final Function0 function0, final MutableState mutableState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C227@9077L142,223@8916L115,222@8878L501:HistoryScreen.kt#2thlc2");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(762570218, i, -1, "com.example.ui.screens.HistoryScreen.<anonymous> (HistoryScreen.kt:222)");
            }
            ButtonColors buttonColorsM2202buttonColorsro_MJ88 = ButtonDefaults.INSTANCE.m2202buttonColorsro_MJ88(copyOtpPalette.m8650getCoral0d7_KjU(), Color.INSTANCE.m5344getWhite0d7_KjU(), 0L, 0L, composer, 24624, 12);
            Modifier modifierTestTag = TestTagKt.testTag(Modifier.INSTANCE, "confirm_clear_history_button");
            ComposerKt.sourceInformationMarkerStart(composer, -1609426211, "CC(remember):HistoryScreen.kt#9igjgp");
            boolean zChanged = composer.changed(function0);
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                Function0 function02 = new Function0() { // from class: com.example.ui.screens.HistoryScreenKt$$ExternalSyntheticLambda14
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return HistoryScreenKt.HistoryScreen$lambda$9$0$0(function0, mutableState);
                    }
                };
                composer.updateRememberedValue(function02);
                objRememberedValue = function02;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.Button((Function0) objRememberedValue, modifierTestTag, false, null, buttonColorsM2202buttonColorsro_MJ88, null, null, null, null, ComposableSingletons$HistoryScreenKt.INSTANCE.m8595getLambda$2089614342$app(), composer, 805306416, 492);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HistoryScreen$lambda$9$0$0(Function0 function0, MutableState mutableState) {
        HistoryScreen$lambda$2(mutableState, false);
        function0.invoke();
        return Unit.INSTANCE;
    }

    private static final String formatTimestamp(long j) {
        long jCoerceAtLeast = RangesKt.coerceAtLeast((System.currentTimeMillis() - j) / 1000, 0L);
        if (jCoerceAtLeast < 60) {
            return "هم\u200cاکنون";
        }
        if (jCoerceAtLeast < 3600) {
            return OtpExtractor.INSTANCE.toPersianDigits(String.valueOf(jCoerceAtLeast / 60)) + " دقیقه پیش";
        }
        String str = new SimpleDateFormat("HH:mm", Locale.US).format(new Date(j));
        OtpExtractor otpExtractor = OtpExtractor.INSTANCE;
        Intrinsics.checkNotNull(str);
        return otpExtractor.toPersianDigits(str);
    }
}
