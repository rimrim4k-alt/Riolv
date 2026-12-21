package com.example.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection

val AlMuharrikDarkColorScheme = darkColorScheme(
    primary = ElectricBlue,
    onPrimary = Color.White,
    primaryContainer = ElectricBlueContainerDark,
    onPrimaryContainer = ElectricBlueLight,
    secondary = InfoCyan,
    onSecondary = ObsidianBackground,
    secondaryContainer = SlateSurfaceElevated,
    onSecondaryContainer = DarkTextPrimary,
    tertiary = SuccessGreen,
    onTertiary = ObsidianBackground,
    tertiaryContainer = SuccessGreenContainerDark,
    onTertiaryContainer = SuccessGreen,
    background = ObsidianBackground,
    onBackground = DarkTextPrimary,
    surface = SlateSurface,
    onSurface = DarkTextPrimary,
    surfaceVariant = SlateSurfaceElevated,
    onSurfaceVariant = DarkTextSecondary,
    surfaceContainerLowest = ObsidianBackground,
    surfaceContainerLow = Color(0xFF141821),
    surfaceContainer = SlateSurface,
    surfaceContainerHigh = SlateSurfaceElevated,
    surfaceContainerHighest = Color(0xFF282F40),
    outline = SlateBorder,
    outlineVariant = Color(0xFF202736),
    error = DangerCoral,
    onError = Color.White,
    errorContainer = DangerCoralContainerDark,
    onErrorContainer = DangerCoral,
)

val AlMuharrikLightColorScheme = lightColorScheme(
    primary = ElectricBlue,
    onPrimary = Color.White,
    primaryContainer = ElectricBlueContainerLight,
    onPrimaryContainer = ElectricBlueDark,
    secondary = InfoCyan,
    onSecondary = Color.White,
    secondaryContainer = LightSurfaceVariant,
    onSecondaryContainer = LightTextPrimary,
    tertiary = SuccessGreen,
    onTertiary = Color.White,
    tertiaryContainer = Color(0xFFDCFCE7),
    onTertiaryContainer = Color(0xFF14532D),
    background = LightBackground,
    onBackground = LightTextPrimary,
    surface = LightSurface,
    onSurface = LightTextPrimary,
    surfaceVariant = LightSurfaceVariant,
    onSurfaceVariant = LightTextSecondary,
    surfaceContainerLowest = Color.White,
    surfaceContainerLow = Color(0xFFF8FAFE),
    surfaceContainer = LightSurface,
    surfaceContainerHigh = LightSurfaceVariant,
    surfaceContainerHighest = Color(0xFFE0E8F5),
    outline = LightBorder,
    outlineVariant = Color(0xFFE6ECF5),
    error = DangerCoral,
    onError = Color.White,
    errorContainer = Color(0xFFFEE2E2),
    onErrorContainer = Color(0xFF7F1D1D),
)

@Composable
fun AlMuharrikTheme(
    darkTheme: Boolean = true,
    content: @Composable () -> Unit,
) {
    val colorScheme = if (darkTheme) AlMuharrikDarkColorScheme else AlMuharrikLightColorScheme

    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = AlMuharrikTypography,
            shapes = AlMuharrikShapes,
            content = content,
        )
    }
}
