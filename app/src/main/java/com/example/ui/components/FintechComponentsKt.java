package com.example.ui.components;

import androidx.compose.animation.SingleValueAnimationKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.foundation.ClickableKt;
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
import androidx.compose.material.icons.rounded.AccountBalanceKt;
import androidx.compose.material.icons.rounded.KeyKt;
import androidx.compose.material.icons.rounded.MarkChatUnreadKt;
import androidx.compose.material.icons.rounded.ShoppingBagKt;
import androidx.compose.material.icons.rounded.VerifiedUserKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.InteractiveComponentSizeKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.compose.ui.unit.Dp;
import com.example.ui.theme.ColorKt;
import com.example.ui.theme.CopyOtpPalette;
import com.example.ui.theme.ThemeKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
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

/* compiled from: FintechComponents.kt */
@Metadata(d1 = {"\u0000t\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\u001aq\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\u001c\u0010\u000b\u001a\u0018\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00010\f¢\u0006\u0002\b\u000e¢\u0006\u0002\b\u000fH\u0007b\u0002\b\u000eb\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014¢\u0006\u0004\b\u0010\u0010\u0011\u001aA\u0010\u0015\u001a\u00020\u00012\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\b\u0002\u0010\u0019\u001a\u00020\bH\u0007b\u0002\b\u000eb\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b(\u001e¢\u0006\u0004\b\u001a\u0010\u001b\u001a(\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020!0 2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0002\u001aK\u0010\"\u001a\u00020\u00012\u0006\u0010#\u001a\u00020\u00172\u0006\u0010$\u001a\u00020%2\u0010\b\u0002\u0010&\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010'2\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u0007b\u0002\b\u000eb\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b(\u001e¢\u0006\u0002\u0010(\u001aU\u0010)\u001a\u00020\u00012\f\u0010*\u001a\b\u0012\u0004\u0012\u00020,0+2\b\u0010-\u001a\u0004\u0018\u00010\u00172\u0012\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00010\f2\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u0007b\u0002\b\u000eb\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b(\u001e¢\u0006\u0002\u0010/¨\u00060²\u0006\n\u00101\u001a\u00020\u0005X\u008a\u0084\u0002²\u0006\n\u00102\u001a\u00020\u0005X\u008a\u0084\u0002"}, d2 = {"FintechCard", "", "modifier", "Landroidx/compose/ui/Modifier;", "containerColor", "Landroidx/compose/ui/graphics/Color;", "borderColor", "cornerRadius", "Landroidx/compose/ui/unit/Dp;", "glowEmerald", "", "content", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/ColumnScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "FintechCard-HsRjFd4", "(Landroidx/compose/ui/Modifier;JJFZLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/ComposableInferredTarget;", "scheme", "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]", "ServiceCircularBadge", "serviceName", "", "categoryLabel", "size", "ServiceCircularBadge-6a0pyJM", "(Ljava/lang/String;Ljava/lang/String;FLandroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "resolveServiceStyle", "Lkotlin/Pair;", "Landroidx/compose/ui/graphics/vector/ImageVector;", "StatusDotPill", "label", "level", "Lcom/example/ui/components/HeaderStatusLevel;", "onClick", "Lkotlin/Function0;", "(Ljava/lang/String;Lcom/example/ui/components/HeaderStatusLevel;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "SegmentedPillTabs", "items", "", "Lcom/example/ui/components/PillTabItem;", "selectedRoute", "onSelect", "(Ljava/util/List;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "app", "bgColor", "contentColor"}, k = 2, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
/* loaded from: classes8.dex */
public final class FintechComponentsKt {

    /* compiled from: FintechComponents.kt */
    @Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[HeaderStatusLevel.values().length];
            try {
                iArr[HeaderStatusLevel.ACTIVE.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[HeaderStatusLevel.WARNING.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[HeaderStatusLevel.ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* renamed from: FintechCard-HsRjFd4, reason: not valid java name */
    public static final void m8591FintechCardHsRjFd4(Modifier modifier, long j, long j2, float f, boolean z, final Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> content, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        long jM8649getCardSurface0d7_KjU;
        long jM8646getBorderHairline0d7_KjU;
        float fM8144constructorimpl;
        boolean z2;
        Composer composer2;
        final Modifier modifier3;
        final long j3;
        final long j4;
        final float f2;
        final boolean z3;
        Modifier modifier4;
        int i3;
        int i4;
        float f3;
        final boolean z4;
        long j5;
        long j6;
        long jM5305copywmQWz5c;
        Intrinsics.checkNotNullParameter(content, "content");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1438583820);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(FintechCard)N(modifier,containerColor:c#ui.graphics.Color,borderColor:c#ui.graphics.Color,cornerRadius:c#ui.unit.Dp,glowEmerald,content)64@2829L7,73@3192L481,66@2936L737:FintechComponents.kt#qonjpd");
        int i5 = i;
        int i6 = i2 & 1;
        if (i6 != 0) {
            i5 |= 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i5 |= composerStartRestartGroup.changed(modifier2) ? 4 : 2;
        } else {
            modifier2 = modifier;
        }
        if ((i & 48) == 0) {
            if ((i2 & 2) == 0) {
                jM8649getCardSurface0d7_KjU = j;
                int i7 = composerStartRestartGroup.changed(jM8649getCardSurface0d7_KjU) ? 32 : 16;
                i5 |= i7;
            } else {
                jM8649getCardSurface0d7_KjU = j;
            }
            i5 |= i7;
        } else {
            jM8649getCardSurface0d7_KjU = j;
        }
        if ((i & 384) == 0) {
            if ((i2 & 4) == 0) {
                jM8646getBorderHairline0d7_KjU = j2;
                int i8 = composerStartRestartGroup.changed(jM8646getBorderHairline0d7_KjU) ? 256 : 128;
                i5 |= i8;
            } else {
                jM8646getBorderHairline0d7_KjU = j2;
            }
            i5 |= i8;
        } else {
            jM8646getBorderHairline0d7_KjU = j2;
        }
        int i9 = i2 & 8;
        if (i9 != 0) {
            i5 |= 3072;
            fM8144constructorimpl = f;
        } else if ((i & 3072) == 0) {
            fM8144constructorimpl = f;
            i5 |= composerStartRestartGroup.changed(fM8144constructorimpl) ? 2048 : 1024;
        } else {
            fM8144constructorimpl = f;
        }
        int i10 = i2 & 16;
        if (i10 != 0) {
            i5 |= 24576;
            z2 = z;
        } else if ((i & 24576) == 0) {
            z2 = z;
            i5 |= composerStartRestartGroup.changed(z2) ? 16384 : 8192;
        } else {
            z2 = z;
        }
        if ((196608 & i) == 0) {
            i5 |= composerStartRestartGroup.changedInstance(content) ? 131072 : 65536;
        }
        int i11 = i5;
        if (composerStartRestartGroup.shouldExecute((74899 & i5) != 74898, i11 & 1)) {
            composerStartRestartGroup.startDefaults();
            ComposerKt.sourceInformation(composerStartRestartGroup, "58@2585L7,59@2651L7");
            if ((i & 1) == 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                Modifier.Companion companion = i6 != 0 ? Modifier.INSTANCE : modifier2;
                if ((i2 & 2) != 0) {
                    ProvidableCompositionLocal<CopyOtpPalette> localCopyOtpPalette = ThemeKt.getLocalCopyOtpPalette();
                    modifier4 = companion;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume = composerStartRestartGroup.consume(localCopyOtpPalette);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    i3 = i11 & (-113);
                    jM8649getCardSurface0d7_KjU = ((CopyOtpPalette) objConsume).m8649getCardSurface0d7_KjU();
                } else {
                    modifier4 = companion;
                    i3 = i11;
                }
                if ((i2 & 4) != 0) {
                    ProvidableCompositionLocal<CopyOtpPalette> localCopyOtpPalette2 = ThemeKt.getLocalCopyOtpPalette();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume2 = composerStartRestartGroup.consume(localCopyOtpPalette2);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    i3 &= -897;
                    jM8646getBorderHairline0d7_KjU = ((CopyOtpPalette) objConsume2).m8646getBorderHairline0d7_KjU();
                }
                if (i9 != 0) {
                    fM8144constructorimpl = Dp.m8144constructorimpl(14);
                }
                if (i10 != 0) {
                    z4 = false;
                    i4 = i3;
                    f3 = fM8144constructorimpl;
                    modifier2 = modifier4;
                    j5 = jM8649getCardSurface0d7_KjU;
                    j6 = jM8646getBorderHairline0d7_KjU;
                } else {
                    i4 = i3;
                    f3 = fM8144constructorimpl;
                    z4 = z2;
                    modifier2 = modifier4;
                    j5 = jM8649getCardSurface0d7_KjU;
                    j6 = jM8646getBorderHairline0d7_KjU;
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                int i12 = (i2 & 2) != 0 ? i11 & (-113) : i11;
                if ((i2 & 4) != 0) {
                    i12 &= -897;
                }
                i4 = i12;
                f3 = fM8144constructorimpl;
                z4 = z2;
                j5 = jM8649getCardSurface0d7_KjU;
                j6 = jM8646getBorderHairline0d7_KjU;
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1438583820, i4, -1, "com.example.ui.components.FintechCard (FintechComponents.kt:63)");
            }
            ProvidableCompositionLocal<CopyOtpPalette> localCopyOtpPalette3 = ThemeKt.getLocalCopyOtpPalette();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume3 = composerStartRestartGroup.consume(localCopyOtpPalette3);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final CopyOtpPalette copyOtpPalette = (CopyOtpPalette) objConsume3;
            if (z4) {
                long jM8652getEmerald0d7_KjU = copyOtpPalette.m8652getEmerald0d7_KjU();
                jM5305copywmQWz5c = Color.m5305copywmQWz5c(jM8652getEmerald0d7_KjU, (14 & 1) != 0 ? Color.m5309getAlphaimpl(jM8652getEmerald0d7_KjU) : 0.55f, (14 & 2) != 0 ? Color.m5313getRedimpl(jM8652getEmerald0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m5312getGreenimpl(jM8652getEmerald0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m5310getBlueimpl(jM8652getEmerald0d7_KjU) : 0.0f);
            } else {
                jM5305copywmQWz5c = j6;
            }
            float f4 = f3;
            Modifier modifier5 = modifier2;
            boolean z5 = z4;
            composer2 = composerStartRestartGroup;
            SurfaceKt.m3008SurfaceT9BRK9s(SizeKt.fillMaxWidth$default(modifier2, 0.0f, 1, null), RoundedCornerShapeKt.m1372RoundedCornerShape0680j_4(f4), j5, 0L, Dp.m8144constructorimpl(0), Dp.m8144constructorimpl(0), BorderStrokeKt.m306BorderStrokecXLIe8U(Dp.m8144constructorimpl(1), jM5305copywmQWz5c), ComposableLambdaKt.rememberComposableLambda(-443452807, true, new Function2() { // from class: com.example.ui.components.FintechComponentsKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FintechComponentsKt.FintechCard_HsRjFd4$lambda$0(z4, copyOtpPalette, content, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), composer2, ((i4 << 3) & 896) | 12804096, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            j4 = j6;
            j3 = j5;
            modifier3 = modifier5;
            f2 = f4;
            z3 = z5;
        } else {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
            modifier3 = modifier2;
            j3 = jM8649getCardSurface0d7_KjU;
            j4 = jM8646getBorderHairline0d7_KjU;
            f2 = fM8144constructorimpl;
            z3 = z2;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.ui.components.FintechComponentsKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FintechComponentsKt.FintechCard_HsRjFd4$lambda$1(modifier3, j3, j4, f2, z3, content, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit FintechCard_HsRjFd4$lambda$0(boolean z, CopyOtpPalette copyOtpPalette, Function3 function3, Composer composer, int i) {
        Modifier.Companion companionBackground$default;
        Function0<ComposeUiNode> function0;
        Function0<ComposeUiNode> function02;
        ComposerKt.sourceInformation(composer, "C74@3202L465:FintechComponents.kt#qonjpd");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-443452807, i, -1, "com.example.ui.components.FintechCard.<anonymous> (FintechComponents.kt:74)");
            }
            if (z) {
                Modifier.Companion companion = Modifier.INSTANCE;
                Brush.Companion companion2 = Brush.INSTANCE;
                long jM8652getEmerald0d7_KjU = copyOtpPalette.m8652getEmerald0d7_KjU();
                companionBackground$default = BackgroundKt.background$default(companion, Brush.Companion.m5262verticalGradient8A3gB4$default(companion2, CollectionsKt.listOf((Object[]) new Color[]{Color.m5297boximpl(Color.m5305copywmQWz5c(jM8652getEmerald0d7_KjU, (14 & 1) != 0 ? Color.m5309getAlphaimpl(jM8652getEmerald0d7_KjU) : 0.08f, (14 & 2) != 0 ? Color.m5313getRedimpl(jM8652getEmerald0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m5312getGreenimpl(jM8652getEmerald0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m5310getBlueimpl(jM8652getEmerald0d7_KjU) : 0.0f)), Color.m5297boximpl(Color.INSTANCE.m5342getTransparent0d7_KjU())}), 0.0f, 0.0f, 0, 14, (Object) null), null, 0.0f, 6, null);
            } else {
                companionBackground$default = Modifier.INSTANCE;
            }
            ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, companionBackground$default);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int i2 = ((((0 << 3) & 112) << 6) & 896) | 6;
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
            int i4 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer, 248193387, "C88@3632L25:FintechComponents.kt#qonjpd");
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier.Companion companion3 = Modifier.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, companion3);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int i5 = ((((0 << 3) & 112) << 6) & 896) | 6;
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
            function3.invoke(ColumnScopeInstance.INSTANCE, composer, Integer.valueOf(((0 >> 6) & 112) | 6));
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

    static final Unit FintechCard_HsRjFd4$lambda$1(Modifier modifier, long j, long j2, float f, boolean z, Function3 function3, int i, int i2, Composer composer, int i3) {
        m8591FintechCardHsRjFd4(modifier, j, j2, f, z, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void SegmentedPillTabs(final List<PillTabItem> items, final String str, final Function1<? super String, Unit> function1, Modifier modifier, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        final Modifier modifier3;
        Function0<ComposeUiNode> function0;
        Function0<ComposeUiNode> function02;
        Function0<ComposeUiNode> function03;
        String str2 = str;
        final Function1<? super String, Unit> onSelect = function1;
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(onSelect, "onSelect");
        Composer composerStartRestartGroup = composer.startRestartGroup(-109375494);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(SegmentedPillTabs)N(items,selectedRoute,onSelect,modifier)212@7798L7,213@7810L2140:FintechComponents.kt#qonjpd");
        int i3 = i;
        if ((i & 6) == 0) {
            i3 |= (i & 8) == 0 ? composerStartRestartGroup.changed(items) : composerStartRestartGroup.changedInstance(items) ? 4 : 2;
        }
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(str2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onSelect) ? 256 : 128;
        }
        int i4 = i2 & 8;
        if (i4 != 0) {
            i3 |= 3072;
            modifier2 = modifier;
        } else if ((i & 3072) == 0) {
            modifier2 = modifier;
            i3 |= composerStartRestartGroup.changed(modifier2) ? 2048 : 1024;
        } else {
            modifier2 = modifier;
        }
        int i5 = i3;
        if (composerStartRestartGroup.shouldExecute((i5 & 1171) != 1170, i5 & 1)) {
            if (i4 != 0) {
                modifier2 = Modifier.INSTANCE;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-109375494, i5, -1, "com.example.ui.components.SegmentedPillTabs (FintechComponents.kt:211)");
            }
            ProvidableCompositionLocal<CopyOtpPalette> localCopyOtpPalette = ThemeKt.getLocalCopyOtpPalette();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localCopyOtpPalette);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            CopyOtpPalette copyOtpPalette = (CopyOtpPalette) objConsume;
            Modifier modifierM1042padding3ABfNKs = PaddingKt.m1042padding3ABfNKs(BorderKt.m291borderxT4_qwU(BackgroundKt.m279backgroundbw27NRU(SizeKt.fillMaxWidth$default(modifier2, 0.0f, 1, null), copyOtpPalette.m8654getInsetSurface0d7_KjU(), RoundedCornerShapeKt.m1372RoundedCornerShape0680j_4(Dp.m8144constructorimpl(14))), Dp.m8144constructorimpl(1), copyOtpPalette.m8646getBorderHairline0d7_KjU(), RoundedCornerShapeKt.m1372RoundedCornerShape0680j_4(Dp.m8144constructorimpl(14))), Dp.m8144constructorimpl(4));
            Arrangement.HorizontalOrVertical horizontalOrVerticalM734spacedBy0680j_4 = Arrangement.INSTANCE.m734spacedBy0680j_4(Dp.m8144constructorimpl(4));
            boolean z = 48;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM734spacedBy0680j_4, Alignment.INSTANCE.getTop(), composerStartRestartGroup, ((48 >> 3) & 14) | ((48 >> 3) & 112));
            String str3 = "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh";
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1042padding3ABfNKs);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int i6 = ((((48 << 3) & 112) << 6) & 896) | 6;
            int i7 = 6;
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
            Modifier modifier4 = modifier2;
            MeasurePolicy measurePolicy = measurePolicyRowMeasurePolicy;
            Updater.m4435setimpl(composerM4427constructorimpl, measurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4435setimpl(composerM4427constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4435setimpl(composerM4427constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4433reconcileimpl(composerM4427constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4435setimpl(composerM4427constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            int i8 = (i6 >> 6) & 14;
            boolean z2 = false;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i9 = ((48 >> 6) & 112) | 6;
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            Composer composer2 = composerStartRestartGroup;
            ComposerKt.sourceInformationMarkerStart(composer2, -1439624695, "C:FintechComponents.kt#qonjpd");
            composer2.startReplaceGroup(369202676);
            ComposerKt.sourceInformation(composer2, "*223@8230L153,227@8416L156,238@8827L24,232@8586L1348");
            List<PillTabItem> list = items;
            boolean z3 = false;
            for (final PillTabItem pillTabItem : list) {
                List<PillTabItem> list2 = list;
                boolean z4 = z3;
                boolean zAreEqual = Intrinsics.areEqual(str2, pillTabItem.getRoute());
                Composer composer3 = composer2;
                State<Color> stateM150animateColorAsStateeuL9pac = SingleValueAnimationKt.m150animateColorAsStateeuL9pac(zAreEqual ? ColorKt.getElectricBlue() : Color.INSTANCE.m5342getTransparent0d7_KjU(), null, "pill_tab_bg", null, composer3, 384, 10);
                State<Color> stateM150animateColorAsStateeuL9pac2 = SingleValueAnimationKt.m150animateColorAsStateeuL9pac(zAreEqual ? Color.INSTANCE.m5344getWhite0d7_KjU() : copyOtpPalette.m8657getTextSecondary0d7_KjU(), null, "pill_tab_fg", null, composer3, 384, 10);
                boolean z5 = z2;
                MeasurePolicy measurePolicy2 = measurePolicy;
                boolean z6 = z;
                Modifier modifierM280backgroundbw27NRU$default = BackgroundKt.m280backgroundbw27NRU$default(ClipKt.clip(SizeKt.m1097heightInVpY3zN4$default(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), Dp.m8144constructorimpl(48), 0.0f, 2, null), RoundedCornerShapeKt.m1372RoundedCornerShape0680j_4(Dp.m8144constructorimpl(10))), SegmentedPillTabs$lambda$0$0$0(stateM150animateColorAsStateeuL9pac), null, 2, null);
                ComposerKt.sourceInformationMarkerStart(composer3, 651116046, "CC(remember):FintechComponents.kt#9igjgp");
                boolean zChanged = ((i5 & 896) == 256) | composerStartRestartGroup.changed(pillTabItem);
                Object objRememberedValue = composer3.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    Function0 function04 = new Function0() { // from class: com.example.ui.components.FintechComponentsKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FintechComponentsKt.SegmentedPillTabs$lambda$0$0$2$0(onSelect, pillTabItem);
                        }
                    };
                    composer3.updateRememberedValue(function04);
                    objRememberedValue = function04;
                }
                ComposerKt.sourceInformationMarkerEnd(composer3);
                Modifier modifierM1043paddingVpY3zN4 = PaddingKt.m1043paddingVpY3zN4(TestTagKt.testTag(ClickableKt.m315clickableoSLSa3U$default(modifierM280backgroundbw27NRU$default, false, null, null, null, (Function0) objRememberedValue, 15, null), pillTabItem.getTestTag()), Dp.m8144constructorimpl(8), Dp.m8144constructorimpl(10));
                Alignment center = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, str3);
                int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                CompositionLocalMap currentCompositionLocalMap2 = composer3.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer3, modifierM1043paddingVpY3zN4);
                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                int i10 = ((((48 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp");
                if (!(composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer3.startReusableNode();
                if (composer3.getInserting()) {
                    function02 = constructor2;
                    composer3.createNode(function02);
                } else {
                    function02 = constructor2;
                    composer3.useNode();
                }
                Composer composerM4427constructorimpl2 = Updater.m4427constructorimpl(composer3);
                Updater.m4435setimpl(composerM4427constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4435setimpl(composerM4427constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4435setimpl(composerM4427constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4433reconcileimpl(composerM4427constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4435setimpl(composerM4427constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                int i11 = (i10 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                int i12 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer3, 646263613, "C243@9046L874:FintechComponents.kt#qonjpd");
                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                Arrangement.HorizontalOrVertical center2 = Arrangement.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Modifier.Companion companion = Modifier.INSTANCE;
                MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(center2, centerVertically, composer3, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, str3);
                int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                CompositionLocalMap currentCompositionLocalMap3 = composer3.getCurrentCompositionLocalMap();
                String str4 = str3;
                Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer3, companion);
                Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                int i13 = ((((432 << 3) & 112) << 6) & 896) | 6;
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
                Updater.m4435setimpl(composerM4427constructorimpl3, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4435setimpl(composerM4427constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4435setimpl(composerM4427constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4433reconcileimpl(composerM4427constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4435setimpl(composerM4427constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                int i14 = (i13 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                int i15 = ((432 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer3, -1067348901, "C247@9222L228,253@9471L39,256@9626L10,254@9531L371:FintechComponents.kt#qonjpd");
                IconKt.m2599Iconww6aTOc(pillTabItem.getIcon(), (String) null, SizeKt.m1109size3ABfNKs(Modifier.INSTANCE, Dp.m8144constructorimpl(16)), SegmentedPillTabs$lambda$0$0$1(stateM150animateColorAsStateeuL9pac2), composer3, 432, 0);
                int i16 = i7;
                SpacerKt.Spacer(SizeKt.m1114width3ABfNKs(Modifier.INSTANCE, Dp.m8144constructorimpl(6)), composer3, i16);
                String label = pillTabItem.getLabel();
                TextStyle labelLarge = MaterialTheme.INSTANCE.getTypography(composer3, i16).getLabelLarge();
                FontWeight.Companion companion2 = FontWeight.INSTANCE;
                TextKt.m3151TextNvy7gAk(label, null, SegmentedPillTabs$lambda$0$0$1(stateM150animateColorAsStateeuL9pac2), null, 0L, null, zAreEqual ? companion2.getBold() : companion2.getMedium(), null, 0L, null, null, 0L, TextOverflow.INSTANCE.m8055getEllipsisgIe3tQ8(), false, 1, 0, null, labelLarge, composer3, 0, 24960, 110522);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                onSelect = function1;
                z = z6;
                i7 = i16;
                measurePolicy = measurePolicy2;
                z2 = z5;
                composer2 = composer3;
                list = list2;
                z3 = z4;
                str3 = str4;
                str2 = str;
            }
            Composer composer4 = composer2;
            composer4.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer4);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier3 = modifier4;
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            modifier3 = modifier2;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.ui.components.FintechComponentsKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FintechComponentsKt.SegmentedPillTabs$lambda$1(items, str, function1, modifier3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final long SegmentedPillTabs$lambda$0$0$0(State<Color> state) {
        return state.getValue().m5317unboximpl();
    }

    private static final long SegmentedPillTabs$lambda$0$0$1(State<Color> state) {
        return state.getValue().m5317unboximpl();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SegmentedPillTabs$lambda$0$0$2$0(Function1 function1, PillTabItem pillTabItem) {
        function1.invoke(pillTabItem.getRoute());
        return Unit.INSTANCE;
    }

    static final Unit SegmentedPillTabs$lambda$1(List list, String str, Function1 function1, Modifier modifier, int i, int i2, Composer composer, int i3) {
        SegmentedPillTabs(list, str, function1, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* renamed from: ServiceCircularBadge-6a0pyJM, reason: not valid java name */
    public static final void m8592ServiceCircularBadge6a0pyJM(final String str, String str2, float f, Composer composer, final int i, final int i2) {
        String str3;
        float f2;
        final String str4;
        final float fM8144constructorimpl;
        Function0<ComposeUiNode> function0;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1557844441);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(ServiceCircularBadge)N(serviceName,categoryLabel,size:c#ui.unit.Dp)100@3883L452:FintechComponents.kt#qonjpd");
        int i3 = i;
        if ((i & 6) == 0) {
            i3 |= composerStartRestartGroup.changed(str) ? 4 : 2;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
            str3 = str2;
        } else if ((i & 48) == 0) {
            str3 = str2;
            i3 |= composerStartRestartGroup.changed(str3) ? 32 : 16;
        } else {
            str3 = str2;
        }
        int i5 = i2 & 4;
        if (i5 != 0) {
            i3 |= 384;
            f2 = f;
        } else if ((i & 384) == 0) {
            f2 = f;
            i3 |= composerStartRestartGroup.changed(f2) ? 256 : 128;
        } else {
            f2 = f;
        }
        int i6 = i3;
        if (composerStartRestartGroup.shouldExecute((i6 & 147) != 146, i6 & 1)) {
            String str5 = i4 != 0 ? null : str3;
            fM8144constructorimpl = i5 != 0 ? Dp.m8144constructorimpl(40) : f2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1557844441, i6, -1, "com.example.ui.components.ServiceCircularBadge (FintechComponents.kt:98)");
            }
            Pair<Color, ImageVector> pairResolveServiceStyle = resolveServiceStyle(str, str5);
            long jM5317unboximpl = pairResolveServiceStyle.component1().m5317unboximpl();
            ImageVector imageVectorComponent2 = pairResolveServiceStyle.component2();
            Modifier modifierM291borderxT4_qwU = BorderKt.m291borderxT4_qwU(BackgroundKt.m280backgroundbw27NRU$default(ClipKt.clip(SizeKt.m1109size3ABfNKs(Modifier.INSTANCE, fM8144constructorimpl), RoundedCornerShapeKt.getCircleShape()), Color.m5305copywmQWz5c(jM5317unboximpl, (14 & 1) != 0 ? Color.m5309getAlphaimpl(jM5317unboximpl) : 0.14f, (14 & 2) != 0 ? Color.m5313getRedimpl(jM5317unboximpl) : 0.0f, (14 & 4) != 0 ? Color.m5312getGreenimpl(jM5317unboximpl) : 0.0f, (14 & 8) != 0 ? Color.m5310getBlueimpl(jM5317unboximpl) : 0.0f), null, 2, null), Dp.m8144constructorimpl(1), Color.m5305copywmQWz5c(jM5317unboximpl, (14 & 1) != 0 ? Color.m5309getAlphaimpl(jM5317unboximpl) : 0.28f, (14 & 2) != 0 ? Color.m5313getRedimpl(jM5317unboximpl) : 0.0f, (14 & 4) != 0 ? Color.m5312getGreenimpl(jM5317unboximpl) : 0.0f, (14 & 8) != 0 ? Color.m5310getBlueimpl(jM5317unboximpl) : 0.0f), RoundedCornerShapeKt.getCircleShape());
            Alignment center = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM291borderxT4_qwU);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int i7 = ((((48 << 3) & 112) << 6) & 896) | 6;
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
            Updater.m4435setimpl(composerM4427constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4435setimpl(composerM4427constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            String str6 = str5;
            Updater.m4435setimpl(composerM4427constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4433reconcileimpl(composerM4427constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4435setimpl(composerM4427constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            int i8 = (i7 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            int i9 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1888110438, "C108@4161L168:FintechComponents.kt#qonjpd");
            IconKt.m2599Iconww6aTOc(imageVectorComponent2, (String) null, SizeKt.m1109size3ABfNKs(Modifier.INSTANCE, Dp.m8144constructorimpl(fM8144constructorimpl * 0.5f)), jM5317unboximpl, composerStartRestartGroup, 48, 0);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            str4 = str6;
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            str4 = str3;
            fM8144constructorimpl = f2;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.ui.components.FintechComponentsKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FintechComponentsKt.ServiceCircularBadge_6a0pyJM$lambda$1(str, str4, fM8144constructorimpl, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit ServiceCircularBadge_6a0pyJM$lambda$1(String str, String str2, float f, int i, int i2, Composer composer, int i3) {
        m8592ServiceCircularBadge6a0pyJM(str, str2, f, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void StatusDotPill(final String label, final HeaderStatusLevel level, Function0<Unit> function0, Modifier modifier, Composer composer, final int i, final int i2) {
        Function0<Unit> function02;
        Modifier modifier2;
        Composer composer2;
        final Function0<Unit> function03;
        final Modifier modifier3;
        long jM8652getEmerald0d7_KjU;
        long jM8646getBorderHairline0d7_KjU;
        Function0<Unit> function04;
        Modifier modifierM315clickableoSLSa3U$default;
        Function0<ComposeUiNode> function05;
        Function0<ComposeUiNode> function06;
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(level, "level");
        Composer composerStartRestartGroup = composer.startRestartGroup(1684691575);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(StatusDotPill)N(label,level,onClick,modifier)149@5919L7,170@6597L872:FintechComponents.kt#qonjpd");
        int i3 = i;
        if ((i & 6) == 0) {
            i3 |= composerStartRestartGroup.changed(label) ? 4 : 2;
        }
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(level.ordinal()) ? 32 : 16;
        }
        int i4 = i2 & 4;
        if (i4 != 0) {
            i3 |= 384;
            function02 = function0;
        } else if ((i & 384) == 0) {
            function02 = function0;
            i3 |= composerStartRestartGroup.changedInstance(function02) ? 256 : 128;
        } else {
            function02 = function0;
        }
        int i5 = i2 & 8;
        if (i5 != 0) {
            i3 |= 3072;
            modifier2 = modifier;
        } else if ((i & 3072) == 0) {
            modifier2 = modifier;
            i3 |= composerStartRestartGroup.changed(modifier2) ? 2048 : 1024;
        } else {
            modifier2 = modifier;
        }
        if (composerStartRestartGroup.shouldExecute((i3 & 1171) != 1170, i3 & 1)) {
            Function0<Unit> function07 = i4 != 0 ? null : function02;
            Modifier modifier4 = i5 != 0 ? Modifier.INSTANCE : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1684691575, i3, -1, "com.example.ui.components.StatusDotPill (FintechComponents.kt:148)");
            }
            ProvidableCompositionLocal<CopyOtpPalette> localCopyOtpPalette = ThemeKt.getLocalCopyOtpPalette();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localCopyOtpPalette);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            CopyOtpPalette copyOtpPalette = (CopyOtpPalette) objConsume;
            switch (WhenMappings.$EnumSwitchMapping$0[level.ordinal()]) {
                case 1:
                    jM8652getEmerald0d7_KjU = copyOtpPalette.m8652getEmerald0d7_KjU();
                    break;
                case 2:
                    jM8652getEmerald0d7_KjU = copyOtpPalette.m8642getAmber0d7_KjU();
                    break;
                case 3:
                    jM8652getEmerald0d7_KjU = copyOtpPalette.m8650getCoral0d7_KjU();
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            switch (WhenMappings.$EnumSwitchMapping$0[level.ordinal()]) {
                case 1:
                    jM8646getBorderHairline0d7_KjU = copyOtpPalette.m8646getBorderHairline0d7_KjU();
                    break;
                case 2:
                    long jM8642getAmber0d7_KjU = copyOtpPalette.m8642getAmber0d7_KjU();
                    jM8646getBorderHairline0d7_KjU = Color.m5305copywmQWz5c(jM8642getAmber0d7_KjU, (14 & 1) != 0 ? Color.m5309getAlphaimpl(jM8642getAmber0d7_KjU) : 0.35f, (14 & 2) != 0 ? Color.m5313getRedimpl(jM8642getAmber0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m5312getGreenimpl(jM8642getAmber0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m5310getBlueimpl(jM8642getAmber0d7_KjU) : 0.0f);
                    break;
                case 3:
                    long jM8650getCoral0d7_KjU = copyOtpPalette.m8650getCoral0d7_KjU();
                    jM8646getBorderHairline0d7_KjU = Color.m5305copywmQWz5c(jM8650getCoral0d7_KjU, (14 & 1) != 0 ? Color.m5309getAlphaimpl(jM8650getCoral0d7_KjU) : 0.35f, (14 & 2) != 0 ? Color.m5313getRedimpl(jM8650getCoral0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m5312getGreenimpl(jM8650getCoral0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m5310getBlueimpl(jM8650getCoral0d7_KjU) : 0.0f);
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            if (function07 != null) {
                modifierM315clickableoSLSa3U$default = ClickableKt.m315clickableoSLSa3U$default(ClipKt.clip(InteractiveComponentSizeKt.minimumInteractiveComponentSize(modifier4), RoundedCornerShapeKt.RoundedCornerShape(50)), false, null, null, null, function07, 15, null);
                function04 = function07;
            } else {
                function04 = function07;
                modifierM315clickableoSLSa3U$default = modifier4;
            }
            Modifier modifierM1043paddingVpY3zN4 = PaddingKt.m1043paddingVpY3zN4(BorderKt.m291borderxT4_qwU(BackgroundKt.m279backgroundbw27NRU(modifierM315clickableoSLSa3U$default, copyOtpPalette.m8648getCardElevated0d7_KjU(), RoundedCornerShapeKt.RoundedCornerShape(50)), Dp.m8144constructorimpl(1), jM8646getBorderHairline0d7_KjU, RoundedCornerShapeKt.RoundedCornerShape(50)), Dp.m8144constructorimpl(12), Dp.m8144constructorimpl(7));
            Alignment center = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1043paddingVpY3zN4);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int i6 = ((((48 << 3) & 112) << 6) & 896) | 6;
            int i7 = i3;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                function05 = constructor;
                composerStartRestartGroup.createNode(function05);
            } else {
                function05 = constructor;
                composerStartRestartGroup.useNode();
            }
            Composer composerM4427constructorimpl = Updater.m4427constructorimpl(composerStartRestartGroup);
            Updater.m4435setimpl(composerM4427constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4435setimpl(composerM4427constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4435setimpl(composerM4427constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4433reconcileimpl(composerM4427constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4435setimpl(composerM4427constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            int i8 = (i6 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            int i9 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1476975825, "C177@6886L577:FintechComponents.kt#qonjpd");
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM734spacedBy0680j_4 = Arrangement.INSTANCE.m734spacedBy0680j_4(Dp.m8144constructorimpl(7));
            long j = jM8652getEmerald0d7_KjU;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM734spacedBy0680j_4, centerVertically, composerStartRestartGroup, ((432 >> 3) & 14) | ((432 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int i10 = ((((432 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                function06 = constructor2;
                composerStartRestartGroup.createNode(function06);
            } else {
                function06 = constructor2;
                composerStartRestartGroup.useNode();
            }
            Composer composerM4427constructorimpl2 = Updater.m4427constructorimpl(composerStartRestartGroup);
            Updater.m4435setimpl(composerM4427constructorimpl2, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4435setimpl(composerM4427constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4435setimpl(composerM4427constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4433reconcileimpl(composerM4427constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4435setimpl(composerM4427constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            int i11 = (i10 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            int i12 = ((432 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -267259881, "C181@7038L167,189@7292L10,187@7218L235:FintechComponents.kt#qonjpd");
            BoxKt.Box(BackgroundKt.m280backgroundbw27NRU$default(ClipKt.clip(SizeKt.m1109size3ABfNKs(Modifier.INSTANCE, Dp.m8144constructorimpl(8)), RoundedCornerShapeKt.getCircleShape()), j, null, 2, null), composerStartRestartGroup, 0);
            composer2 = composerStartRestartGroup;
            TextKt.m3151TextNvy7gAk(label, null, copyOtpPalette.m8656getTextPrimary0d7_KjU(), null, 0L, null, null, null, 0L, null, null, 0L, TextOverflow.INSTANCE.m8055getEllipsisgIe3tQ8(), false, 1, 0, null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 6).getLabelMedium(), composerStartRestartGroup, i7 & 14, 24960, 110586);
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
            modifier3 = modifier4;
            function03 = function04;
        } else {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
            function03 = function02;
            modifier3 = modifier2;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.ui.components.FintechComponentsKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FintechComponentsKt.StatusDotPill$lambda$1(label, level, function03, modifier3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit StatusDotPill$lambda$1(String str, HeaderStatusLevel headerStatusLevel, Function0 function0, Modifier modifier, int i, int i2, Composer composer, int i3) {
        StatusDotPill(str, headerStatusLevel, function0, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    private static final Pair<Color, ImageVector> resolveServiceStyle(String str, String str2) {
        String str3 = str == null ? "" : str;
        String str4 = str2 != null ? str2 : "";
        return (StringsKt.contains$default((CharSequence) str3, (CharSequence) "بلو", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) str3, (CharSequence) "سامان", false, 2, (Object) null)) ? TuplesKt.to(Color.m5297boximpl(ColorKt.getBadgeCyan()), AccountBalanceKt.getAccountBalance(Icons.Rounded.INSTANCE)) : (StringsKt.contains$default((CharSequence) str3, (CharSequence) "ملت", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) str3, (CharSequence) "پاسارگاد", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) str3, (CharSequence) "رفاه", false, 2, (Object) null)) ? TuplesKt.to(Color.m5297boximpl(ColorKt.getAmberWarningDark()), AccountBalanceKt.getAccountBalance(Icons.Rounded.INSTANCE)) : (StringsKt.contains$default((CharSequence) str3, (CharSequence) "ملی", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) str3, (CharSequence) "تجارت", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) str3, (CharSequence) "سپه", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) str3, (CharSequence) "کشاورزی", false, 2, (Object) null)) ? TuplesKt.to(Color.m5297boximpl(ColorKt.getEmeraldActiveDark()), AccountBalanceKt.getAccountBalance(Icons.Rounded.INSTANCE)) : (StringsKt.contains$default((CharSequence) str3, (CharSequence) "شاپرک", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) str3, (CharSequence) "رسالت", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) str3, (CharSequence) "شهر", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) str3, (CharSequence) "آینده", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) str3, (CharSequence) "آپ", false, 2, (Object) null)) ? TuplesKt.to(Color.m5297boximpl(ColorKt.getBadgeTeal()), AccountBalanceKt.getAccountBalance(Icons.Rounded.INSTANCE)) : (StringsKt.contains$default((CharSequence) str3, (CharSequence) "دیجی", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) str3, (CharSequence) "اسنپ", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) str3, (CharSequence) "تپسی", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) str3, (CharSequence) "دیوار", false, 2, (Object) null)) ? TuplesKt.to(Color.m5297boximpl(ColorKt.getBadgeRose()), ShoppingBagKt.getShoppingBag(Icons.Rounded.INSTANCE)) : (StringsKt.contains$default((CharSequence) str3, (CharSequence) "روبیکا", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) str3, (CharSequence) "بله", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) str3, (CharSequence) "ایتا", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) str3, (CharSequence) "تلگرام", false, 2, (Object) null)) ? TuplesKt.to(Color.m5297boximpl(ColorKt.getBadgeIndigo()), MarkChatUnreadKt.getMarkChatUnread(Icons.Rounded.INSTANCE)) : (StringsKt.contains$default((CharSequence) str3, (CharSequence) "گوگل", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) str4, (CharSequence) "دوعاملی", false, 2, (Object) null)) ? TuplesKt.to(Color.m5297boximpl(ColorKt.getElectricBlueBright()), VerifiedUserKt.getVerifiedUser(Icons.Rounded.INSTANCE)) : StringsKt.contains$default((CharSequence) str4, (CharSequence) "رمز", false, 2, (Object) null) ? TuplesKt.to(Color.m5297boximpl(ColorKt.getBadgePurple()), KeyKt.getKey(Icons.Rounded.INSTANCE)) : TuplesKt.to(Color.m5297boximpl(ColorKt.getElectricBlueBright()), KeyKt.getKey(Icons.Rounded.INSTANCE));
    }
}
