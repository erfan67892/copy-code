package com.example.ui.theme;

import androidx.compose.foundation.DarkThemeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.ColorSchemeKt;
import androidx.compose.material3.MaterialThemeKt;
import androidx.compose.material3.Shapes;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Theme.kt */
@Metadata(d1 = {"\u0000J\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0007b\u0002\b\u0013¢\u0006\u0002\u0010\u0012\u001a<\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u00112\u0011\u0010\u0017\u001a\r\u0012\u0004\u0012\u00020\u00150\u0018¢\u0006\u0002\b\u0013H\u0007b\u0002\b\u0013b\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c¢\u0006\u0002\u0010\u0019\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\t\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000\"\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u001d"}, d2 = {"DarkPalette", "Lcom/example/ui/theme/CopyOtpPalette;", "LightPalette", "LocalCopyOtpPalette", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "getLocalCopyOtpPalette", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "DarkFintechColorScheme", "Landroidx/compose/material3/ColorScheme;", "LightFintechColorScheme", "AppShapes", "Landroidx/compose/material3/Shapes;", "getAppShapes", "()Landroidx/compose/material3/Shapes;", "isThemeDark", "", "mode", "Lcom/example/ui/theme/AppThemeMode;", "(Lcom/example/ui/theme/AppThemeMode;Landroidx/compose/runtime/Composer;I)Z", "Landroidx/compose/runtime/Composable;", "CopyOtpTheme", "", "themeMode", "content", "Lkotlin/Function0;", "(Lcom/example/ui/theme/AppThemeMode;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/ComposableInferredTarget;", "scheme", "[0[0]]", "app"}, k = 2, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
/* loaded from: classes3.dex */
public final class ThemeKt {
    private static final Shapes AppShapes;
    private static final ColorScheme DarkFintechColorScheme;
    private static final ColorScheme LightFintechColorScheme;
    private static final CopyOtpPalette DarkPalette = new CopyOtpPalette(true, ColorKt.getDarkBackdropGlow(), ColorKt.getDarkBackground(), ColorKt.getDarkSurface(), ColorKt.getDarkSurfaceElevated(), ColorKt.getDarkSurfaceInset(), ColorKt.getDarkSurfacePill(), ColorKt.getDarkBorderHairline(), ColorKt.getDarkBorderStrong(), ColorKt.getDarkTextPrimary(), ColorKt.getDarkTextSecondary(), ColorKt.getElectricBlueBright(), ColorKt.getElectricBlueSubtle(), ColorKt.getEmeraldActiveDark(), ColorKt.getEmeraldSubtle(), ColorKt.getAmberWarningDark(), ColorKt.getAmberSubtle(), ColorKt.getCoralErrorDark(), ColorKt.getCoralSubtle(), null);
    private static final CopyOtpPalette LightPalette = new CopyOtpPalette(false, ColorKt.getLightBackdropGlow(), ColorKt.getLightBackground(), ColorKt.getLightSurface(), ColorKt.getLightSurfaceElevated(), ColorKt.getLightSurfaceInset(), ColorKt.getLightSurfacePill(), ColorKt.getLightBorderHairline(), ColorKt.getLightBorderStrong(), ColorKt.getLightTextPrimary(), ColorKt.getLightTextSecondary(), ColorKt.getElectricBlueLightMode(), ColorKt.getElectricBlueSubtle(), ColorKt.getEmeraldActiveLight(), ColorKt.getEmeraldSubtle(), ColorKt.getAmberWarningLight(), ColorKt.getAmberSubtle(), ColorKt.getCoralErrorLight(), ColorKt.getCoralSubtle(), null);
    private static final ProvidableCompositionLocal<CopyOtpPalette> LocalCopyOtpPalette = CompositionLocalKt.staticCompositionLocalOf(new Function0() { // from class: com.example.ui.theme.ThemeKt$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ThemeKt.DarkPalette;
        }
    });

    /* compiled from: Theme.kt */
    @Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AppThemeMode.values().length];
            try {
                iArr[AppThemeMode.DARK.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[AppThemeMode.LIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[AppThemeMode.SYSTEM.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    static {
        long electricBlue = ColorKt.getElectricBlue();
        long darkTextPrimary = ColorKt.getDarkTextPrimary();
        long electricBlueSubtle = ColorKt.getElectricBlueSubtle();
        long electricBlueBright = ColorKt.getElectricBlueBright();
        long darkSurfacePill = ColorKt.getDarkSurfacePill();
        long darkTextPrimary2 = ColorKt.getDarkTextPrimary();
        long darkSurfaceElevated = ColorKt.getDarkSurfaceElevated();
        long darkTextPrimary3 = ColorKt.getDarkTextPrimary();
        long emeraldActiveDark = ColorKt.getEmeraldActiveDark();
        long darkBackground = ColorKt.getDarkBackground();
        long emeraldSubtle = ColorKt.getEmeraldSubtle();
        long emeraldActiveDark2 = ColorKt.getEmeraldActiveDark();
        long coralErrorDark = ColorKt.getCoralErrorDark();
        long darkTextPrimary4 = ColorKt.getDarkTextPrimary();
        long coralSubtle = ColorKt.getCoralSubtle();
        long coralErrorDark2 = ColorKt.getCoralErrorDark();
        DarkFintechColorScheme = ColorSchemeKt.m2347darkColorScheme_VG5OTI$default(electricBlue, darkTextPrimary, electricBlueSubtle, electricBlueBright, 0L, darkSurfacePill, darkTextPrimary2, darkSurfaceElevated, darkTextPrimary3, emeraldActiveDark, darkBackground, emeraldSubtle, emeraldActiveDark2, ColorKt.getDarkBackground(), ColorKt.getDarkTextPrimary(), ColorKt.getDarkBackground(), ColorKt.getDarkTextPrimary(), ColorKt.getDarkSurfaceElevated(), ColorKt.getDarkTextSecondary(), 0L, 0L, 0L, coralErrorDark, darkTextPrimary4, coralSubtle, coralErrorDark2, ColorKt.getDarkBorderStrong(), ColorKt.getDarkBorderHairline(), 0L, 0L, ColorKt.getDarkSurfaceElevated(), ColorKt.getDarkSurfacePill(), ColorKt.getDarkBorderStrong(), ColorKt.getDarkSurface(), ColorKt.getDarkSurfaceInset(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 808976400, 65528, null);
        long electricBlue2 = ColorKt.getElectricBlue();
        long jM5344getWhite0d7_KjU = Color.INSTANCE.m5344getWhite0d7_KjU();
        long electricBlueSubtle2 = ColorKt.getElectricBlueSubtle();
        long electricBlueLightMode = ColorKt.getElectricBlueLightMode();
        long lightSurfacePill = ColorKt.getLightSurfacePill();
        long lightTextPrimary = ColorKt.getLightTextPrimary();
        long lightSurfaceElevated = ColorKt.getLightSurfaceElevated();
        long lightTextPrimary2 = ColorKt.getLightTextPrimary();
        long emeraldActiveLight = ColorKt.getEmeraldActiveLight();
        long jM5344getWhite0d7_KjU2 = Color.INSTANCE.m5344getWhite0d7_KjU();
        long emeraldSubtle2 = ColorKt.getEmeraldSubtle();
        long emeraldActiveLight2 = ColorKt.getEmeraldActiveLight();
        long coralErrorLight = ColorKt.getCoralErrorLight();
        long jM5344getWhite0d7_KjU3 = Color.INSTANCE.m5344getWhite0d7_KjU();
        long coralSubtle2 = ColorKt.getCoralSubtle();
        long coralErrorLight2 = ColorKt.getCoralErrorLight();
        LightFintechColorScheme = ColorSchemeKt.m2353lightColorScheme_VG5OTI$default(electricBlue2, jM5344getWhite0d7_KjU, electricBlueSubtle2, electricBlueLightMode, 0L, lightSurfacePill, lightTextPrimary, lightSurfaceElevated, lightTextPrimary2, emeraldActiveLight, jM5344getWhite0d7_KjU2, emeraldSubtle2, emeraldActiveLight2, ColorKt.getLightBackground(), ColorKt.getLightTextPrimary(), ColorKt.getLightBackground(), ColorKt.getLightTextPrimary(), ColorKt.getLightSurfaceElevated(), ColorKt.getLightTextSecondary(), 0L, 0L, 0L, coralErrorLight, jM5344getWhite0d7_KjU3, coralSubtle2, coralErrorLight2, ColorKt.getLightBorderStrong(), ColorKt.getLightBorderHairline(), 0L, 0L, ColorKt.getLightSurfaceInset(), ColorKt.getLightSurfacePill(), ColorKt.getLightBorderStrong(), ColorKt.getLightSurfaceElevated(), ColorKt.getLightSurface(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 808976400, 65528, null);
        AppShapes = new Shapes(null, RoundedCornerShapeKt.m1372RoundedCornerShape0680j_4(Dp.m8144constructorimpl(10)), RoundedCornerShapeKt.m1372RoundedCornerShape0680j_4(Dp.m8144constructorimpl(12)), RoundedCornerShapeKt.m1372RoundedCornerShape0680j_4(Dp.m8144constructorimpl(16)), RoundedCornerShapeKt.m1372RoundedCornerShape0680j_4(Dp.m8144constructorimpl(18)), 1, null);
    }

    public static final void CopyOtpTheme(final AppThemeMode appThemeMode, final Function2<? super Composer, ? super Integer, Unit> content, Composer composer, final int i, final int i2) {
        Intrinsics.checkNotNullParameter(content, "content");
        Composer composerStartRestartGroup = composer.startRestartGroup(183452484);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(CopyOtpTheme)N(themeMode,content)184@5945L22,192@6306L178,188@6115L369:Theme.kt#75kw8w");
        int i3 = i;
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 |= 6;
        } else if ((i & 6) == 0) {
            i3 |= composerStartRestartGroup.changed(appThemeMode == null ? -1 : appThemeMode.ordinal()) ? 4 : 2;
        }
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(content) ? 32 : 16;
        }
        if (composerStartRestartGroup.shouldExecute((i3 & 19) != 18, i3 & 1)) {
            if (i4 != 0) {
                appThemeMode = AppThemeMode.DARK;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(183452484, i3, -1, "com.example.ui.theme.CopyOtpTheme (Theme.kt:183)");
            }
            boolean zIsThemeDark = isThemeDark(appThemeMode, composerStartRestartGroup, i3 & 14);
            final ColorScheme colorScheme = zIsThemeDark ? DarkFintechColorScheme : LightFintechColorScheme;
            CompositionLocalKt.CompositionLocalProvider((ProvidedValue<?>[]) new ProvidedValue[]{CompositionLocalsKt.getLocalLayoutDirection().provides(LayoutDirection.Rtl), LocalCopyOtpPalette.provides(zIsThemeDark ? DarkPalette : LightPalette), TextKt.getLocalTextStyle().provides(TypeKt.getTypography().getBodyMedium())}, ComposableLambdaKt.rememberComposableLambda(-627386364, true, new Function2() { // from class: com.example.ui.theme.ThemeKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ThemeKt.CopyOtpTheme$lambda$0(colorScheme, content, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 48);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.ui.theme.ThemeKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ThemeKt.CopyOtpTheme$lambda$1(appThemeMode, content, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit CopyOtpTheme$lambda$0(ColorScheme colorScheme, Function2 function2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C193@6316L162:Theme.kt#75kw8w");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-627386364, i, -1, "com.example.ui.theme.CopyOtpTheme.<anonymous> (Theme.kt:193)");
            }
            MaterialThemeKt.MaterialTheme(colorScheme, AppShapes, TypeKt.getTypography(), function2, composer, 48, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit CopyOtpTheme$lambda$1(AppThemeMode appThemeMode, Function2 function2, int i, int i2, Composer composer, int i3) {
        CopyOtpTheme(appThemeMode, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final Shapes getAppShapes() {
        return AppShapes;
    }

    public static final ProvidableCompositionLocal<CopyOtpPalette> getLocalCopyOtpPalette() {
        return LocalCopyOtpPalette;
    }

    public static final boolean isThemeDark(AppThemeMode mode, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        ComposerKt.sourceInformationMarkerStart(composer, 584977493, "C(isThemeDark)N(mode):Theme.kt#75kw8w");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(584977493, i, -1, "com.example.ui.theme.isThemeDark (Theme.kt:171)");
        }
        boolean zIsSystemInDarkTheme = false;
        switch (WhenMappings.$EnumSwitchMapping$0[mode.ordinal()]) {
            case 1:
                composer.startReplaceGroup(-1912691658);
                composer.endReplaceGroup();
                zIsSystemInDarkTheme = true;
                break;
            case 2:
                composer.startReplaceGroup(-1912656901);
                composer.endReplaceGroup();
                break;
            case 3:
                composer.startReplaceGroup(-477339446);
                ComposerKt.sourceInformation(composer, "175@5780L21");
                zIsSystemInDarkTheme = DarkThemeKt.isSystemInDarkTheme(composer, 0);
                composer.endReplaceGroup();
                break;
            default:
                composer.startReplaceGroup(-477343005);
                composer.endReplaceGroup();
                throw new NoWhenBranchMatchedException();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        return zIsSystemInDarkTheme;
    }
}
