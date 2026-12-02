package com.kisisel.finans.ui.theme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

/*
 * Marka yeşili (#0B6E4F) tabanlı TAM Material 3 paleti (açık + koyu). Önceki tanım yalnızca 4 rolü içeriyordu; kalan roller
 * (container, surfaceVariant, outline …) varsayılan mor tonlardan geliyordu. Tüm metin/zemin çiftleri WCAG AA (≥ 4.5:1),
 * gövde metni AAA (≥ 7:1), kenarlıklar ≥ 3:1 olacak şekilde seçildi ve ThemeContrastTest ile korunur.
 */
internal val LightColors = lightColorScheme(
    primary = Color(0xFF0B6E4F), onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFB7F2D6), onPrimaryContainer = Color(0xFF002114),
    inversePrimary = Color(0xFF6FD3AC),
    secondary = Color(0xFF3D5A80), onSecondary = Color(0xFFFFFFFF),
    secondaryContainer = Color(0xFFD6E3FF), onSecondaryContainer = Color(0xFF001B3E),
    tertiary = Color(0xFF8A5A00), onTertiary = Color(0xFFFFFFFF),
    tertiaryContainer = Color(0xFFFFDDB0), onTertiaryContainer = Color(0xFF2B1700),
    error = Color(0xFFB3261E), onError = Color(0xFFFFFFFF),
    errorContainer = Color(0xFFF9DEDC), onErrorContainer = Color(0xFF410E0B),
    background = Color(0xFFFBFDF9), onBackground = Color(0xFF191C1A),
    surface = Color(0xFFFBFDF9), onSurface = Color(0xFF191C1A),
    surfaceVariant = Color(0xFFDCE5DD), onSurfaceVariant = Color(0xFF404943),
    surfaceTint = Color(0xFF0B6E4F),
    inverseSurface = Color(0xFF2E312F), inverseOnSurface = Color(0xFFF0F1EC),
    outline = Color(0xFF707973), outlineVariant = Color(0xFFBFC9C1),
    scrim = Color(0xFF000000),
    surfaceBright = Color(0xFFFBFDF9), surfaceDim = Color(0xFFD9DBD6),
    surfaceContainerLowest = Color(0xFFFFFFFF), surfaceContainerLow = Color(0xFFF5F7F2),
    surfaceContainer = Color(0xFFEFF1EC), surfaceContainerHigh = Color(0xFFE9ECE6),
    surfaceContainerHighest = Color(0xFFE4E6E1)
)

internal val DarkColors = darkColorScheme(
    primary = Color(0xFF6FD3AC), onPrimary = Color(0xFF003826),
    primaryContainer = Color(0xFF005138), onPrimaryContainer = Color(0xFF8FF0C7),
    inversePrimary = Color(0xFF0B6E4F),
    secondary = Color(0xFFA7C0E8), onSecondary = Color(0xFF0B305B),
    secondaryContainer = Color(0xFF244870), onSecondaryContainer = Color(0xFFD6E3FF),
    tertiary = Color(0xFFE6C06A), onTertiary = Color(0xFF3F2D00),
    tertiaryContainer = Color(0xFF5C4300), onTertiaryContainer = Color(0xFFFFDEA0),
    error = Color(0xFFF2B8B5), onError = Color(0xFF601410),
    errorContainer = Color(0xFF8C1D18), onErrorContainer = Color(0xFFF9DEDC),
    background = Color(0xFF101412), onBackground = Color(0xFFE1E3DE),
    surface = Color(0xFF101412), onSurface = Color(0xFFE1E3DE),
    surfaceVariant = Color(0xFF404943), onSurfaceVariant = Color(0xFFBFC9C1),
    surfaceTint = Color(0xFF6FD3AC),
    inverseSurface = Color(0xFFE1E3DE), inverseOnSurface = Color(0xFF2E312F),
    outline = Color(0xFF8A938C), outlineVariant = Color(0xFF404943),
    scrim = Color(0xFF000000),
    surfaceBright = Color(0xFF363A37), surfaceDim = Color(0xFF101412),
    surfaceContainerLowest = Color(0xFF0B0F0D), surfaceContainerLow = Color(0xFF181C1A),
    surfaceContainer = Color(0xFF1C201E), surfaceContainerHigh = Color(0xFF262B28),
    surfaceContainerHighest = Color(0xFF313633)
)
