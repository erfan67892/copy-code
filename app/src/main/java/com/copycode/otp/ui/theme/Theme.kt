package com.copycode.otp.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection
import com.copycode.otp.data.settings.ThemeMode

@Immutable
data class CopyCodeColors(
    val isDark: Boolean,
    val background: Color,
    val card: Color,
    val cardElevated: Color,
    val surfaceInner: Color,
    val tabSurface: Color,
    val border: Color,
    val borderStrong: Color,
    val textPrimary: Color,
    val textSecondary: Color,
    val accent: Color,
    val accentBright: Color,
    val success: Color,
    val warning: Color,
    val error: Color
)

private val DarkExtendedColors = CopyCodeColors(
    isDark = true,
    background = DarkBackground,
    card = DarkCard,
    cardElevated = DarkCardElevated,
    surfaceInner = DarkSurfaceInner,
    tabSurface = DarkTabSurface,
    border = DarkBorder,
    borderStrong = DarkBorderStrong,
    textPrimary = DarkTextPrimary,
    textSecondary = DarkTextSecondary,
    accent = ElectricBlue,
    accentBright = ElectricBlueBright,
    success = ActiveGreen,
    warning = WarningAmber,
    error = ErrorRed
)

private val LightExtendedColors = CopyCodeColors(
    isDark = false,
    background = LightBackground,
    card = LightCard,
    cardElevated = LightCardElevated,
    surfaceInner = LightSurfaceInner,
    tabSurface = LightTabSurface,
    border = LightBorder,
    borderStrong = LightBorderStrong,
    textPrimary = LightTextPrimary,
    textSecondary = LightTextSecondary,
    accent = ElectricBlue,
    accentBright = ElectricBlueBright,
    success = ActiveGreen,
    warning = WarningAmber,
    error = ErrorRed
)

val LocalCopyCodeColors = staticCompositionLocalOf { DarkExtendedColors }

private val DarkColorScheme = darkColorScheme(
    primary = ElectricBlueBright,
    onPrimary = Color.White,
    secondary = ActiveGreen,
    onSecondary = Color.White,
    tertiary = WarningAmber,
    background = DarkBackground,
    onBackground = DarkTextPrimary,
    surface = DarkCard,
    onSurface = DarkTextPrimary,
    surfaceVariant = DarkTabSurface,
    onSurfaceVariant = DarkTextSecondary,
    outline = DarkBorderStrong,
    outlineVariant = DarkBorder,
    error = ErrorRed,
    onError = Color.White
)

private val LightColorScheme = lightColorScheme(
    primary = ElectricBlue,
    onPrimary = Color.White,
    secondary = ActiveGreen,
    onSecondary = Color.White,
    tertiary = WarningAmber,
    background = LightBackground,
    onBackground = LightTextPrimary,
    surface = LightCard,
    onSurface = LightTextPrimary,
    surfaceVariant = LightTabSurface,
    onSurfaceVariant = LightTextSecondary,
    outline = LightBorderStrong,
    outlineVariant = LightBorder,
    error = ErrorRed,
    onError = Color.White
)

@Composable
fun CopyCodeTheme(
    themeMode: ThemeMode,
    content: @Composable () -> Unit
) {
    val isDark = when (themeMode) {
        ThemeMode.DARK -> true
        ThemeMode.LIGHT -> false
        ThemeMode.SYSTEM -> isSystemInDarkTheme()
    }
    val extendedColors = if (isDark) DarkExtendedColors else LightExtendedColors
    val colorScheme = if (isDark) DarkColorScheme else LightColorScheme
    val fontFamily = rememberEstedadFontFamily()
    val typography = buildCopyCodeTypography(fontFamily)

    CompositionLocalProvider(
        LocalCopyCodeColors provides extendedColors,
        LocalLayoutDirection provides LayoutDirection.Rtl
    ) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = typography,
            content = content
        )
    }
}

object CopyCodeTheme {
    val colors: CopyCodeColors
        @Composable
        get() = LocalCopyCodeColors.current
}
