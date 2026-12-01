package com.dd.friction.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

// Monochrome on purpose: color is one of the hooks that makes a phone feel rewarding.
// Light is the same palette inverted, with every Material slot set so no tinted default leaks in.

private val DarkGray = Color(0xFF121212)
private val DarkContainer = Color(0xFF161616)
private val DarkContainerHighest = Color(0xFF1E1E1E)
private val DarkMuted = Color(0xFF8A8A8A)
private val DarkOutline = Color(0xFF3A3A3A)
private val DarkOutlineVariant = Color(0xFF242424)

private val LightGray = Color(0xFFF0F0F0)
private val LightContainer = Color(0xFFEDEDED)
private val LightContainerHighest = Color(0xFFE2E2E2)
private val LightMuted = Color(0xFF6B6B6B)
private val LightOutline = Color(0xFFB8B8B8)
private val LightOutlineVariant = Color(0xFFDCDCDC)

private val FrictionDarkColors = darkColorScheme(
    primary = Color.White,
    onPrimary = Color.Black,
    primaryContainer = DarkContainerHighest,
    onPrimaryContainer = Color.White,
    secondary = Color.White,
    onSecondary = Color.Black,
    secondaryContainer = DarkContainerHighest,
    onSecondaryContainer = Color.White,
    tertiary = Color.White,
    onTertiary = Color.Black,
    background = Color.Black,
    onBackground = Color.White,
    surface = Color.Black,
    onSurface = Color.White,
    surfaceVariant = DarkGray,
    onSurfaceVariant = DarkMuted,
    surfaceTint = Color.Black,
    surfaceDim = Color.Black,
    surfaceBright = DarkContainerHighest,
    surfaceContainerLowest = Color.Black,
    surfaceContainerLow = DarkGray,
    surfaceContainer = DarkGray,
    surfaceContainerHigh = DarkContainer,
    surfaceContainerHighest = DarkContainerHighest,
    inverseSurface = Color.White,
    inverseOnSurface = Color.Black,
    inversePrimary = Color.Black,
    outline = DarkOutline,
    outlineVariant = DarkOutlineVariant,
)

private val FrictionLightColors = lightColorScheme(
    primary = Color.Black,
    onPrimary = Color.White,
    primaryContainer = LightContainerHighest,
    onPrimaryContainer = Color.Black,
    secondary = Color.Black,
    onSecondary = Color.White,
    secondaryContainer = LightContainerHighest,
    onSecondaryContainer = Color.Black,
    tertiary = Color.Black,
    onTertiary = Color.White,
    background = Color.White,
    onBackground = Color.Black,
    surface = Color.White,
    onSurface = Color.Black,
    surfaceVariant = LightGray,
    onSurfaceVariant = LightMuted,
    surfaceTint = Color.White,
    surfaceDim = LightContainerHighest,
    surfaceBright = Color.White,
    surfaceContainerLowest = Color.White,
    surfaceContainerLow = LightGray,
    surfaceContainer = LightGray,
    surfaceContainerHigh = LightContainer,
    surfaceContainerHighest = LightContainerHighest,
    inverseSurface = Color.Black,
    inverseOnSurface = Color.White,
    inversePrimary = Color.White,
    outline = LightOutline,
    outlineVariant = LightOutlineVariant,
)

private val FrictionTypography = Typography(
    displayLarge = TextStyle(fontWeight = FontWeight.Thin, fontSize = 76.sp, letterSpacing = (-2).sp),
    titleLarge = TextStyle(fontWeight = FontWeight.Light, fontSize = 28.sp),
    titleMedium = TextStyle(fontWeight = FontWeight.Normal, fontSize = 20.sp),
    bodyLarge = TextStyle(fontWeight = FontWeight.Normal, fontSize = 17.sp, lineHeight = 24.sp),
    bodyMedium = TextStyle(fontWeight = FontWeight.Normal, fontSize = 14.sp, lineHeight = 19.sp),
    labelLarge = TextStyle(fontWeight = FontWeight.Medium, fontSize = 15.sp, letterSpacing = 0.5.sp),
    labelMedium = TextStyle(fontWeight = FontWeight.Normal, fontSize = 13.sp, letterSpacing = 1.sp),
)

fun frictionColorScheme(darkTheme: Boolean): ColorScheme =
    if (darkTheme) FrictionDarkColors else FrictionLightColors

@Composable
fun FrictionTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    MaterialTheme(
        colorScheme = frictionColorScheme(darkTheme),
        typography = FrictionTypography,
        content = content,
    )
}
