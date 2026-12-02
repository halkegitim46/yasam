package com.kisisel.finans.ui.theme

import androidx.compose.material3.ColorScheme
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import org.junit.Assert.assertTrue
import org.junit.Test
import kotlin.math.pow

/** Erişilebilirlik: renk paletindeki metin/zemin çiftleri WCAG AA/AAA kontrast oranlarını sağlamalı (palet bozulursa test kırılır). */
class ThemeContrastTest {

    private fun channel(value: Int): Double {
        val c = value / 255.0
        return if (c <= 0.03928) c / 12.92 else ((c + 0.055) / 1.055).pow(2.4)
    }

    private fun luminance(color: Color): Double {
        val argb = color.toArgb()
        return 0.2126 * channel((argb shr 16) and 0xFF) + 0.7152 * channel((argb shr 8) and 0xFF) + 0.0722 * channel(argb and 0xFF)
    }

    private fun ratio(a: Color, b: Color): Double {
        val la = luminance(a)
        val lb = luminance(b)
        return (maxOf(la, lb) + 0.05) / (minOf(la, lb) + 0.05)
    }

    private fun check(name: String, scheme: ColorScheme) {
        val aa = 4.5
        val aaa = 7.0
        val ui = 3.0
        val s = scheme
        val pairs = listOf(
            Triple("onPrimary/primary", s.onPrimary to s.primary, aa),
            Triple("onPrimaryContainer/primaryContainer", s.onPrimaryContainer to s.primaryContainer, aa),
            Triple("onSecondary/secondary", s.onSecondary to s.secondary, aa),
            Triple("onSecondaryContainer/secondaryContainer", s.onSecondaryContainer to s.secondaryContainer, aa),
            Triple("onTertiary/tertiary", s.onTertiary to s.tertiary, aa),
            Triple("onTertiaryContainer/tertiaryContainer", s.onTertiaryContainer to s.tertiaryContainer, aa),
            Triple("onError/error", s.onError to s.error, aa),
            Triple("onErrorContainer/errorContainer", s.onErrorContainer to s.errorContainer, aa),
            Triple("onBackground/background", s.onBackground to s.background, aaa),
            Triple("onSurface/surface", s.onSurface to s.surface, aaa),
            Triple("onSurfaceVariant/surfaceVariant", s.onSurfaceVariant to s.surfaceVariant, aa),
            Triple("inverseOnSurface/inverseSurface", s.inverseOnSurface to s.inverseSurface, aa),
            // Renkler yüzey üzerinde metin olarak da kullanılıyor (tutarlar, uyarılar, başlıklar)
            Triple("primary/surface", s.primary to s.surface, aa),
            Triple("secondary/surface", s.secondary to s.surface, aa),
            Triple("tertiary/surface", s.tertiary to s.surface, aa),
            Triple("error/surface", s.error to s.surface, aa),
            Triple("primary/surfaceVariant", s.primary to s.surfaceVariant, aa),
            Triple("error/surfaceVariant", s.error to s.surfaceVariant, aa),
            Triple("primary/surfaceContainerHigh", s.primary to s.surfaceContainerHigh, aa),
            Triple("error/surfaceContainerHigh", s.error to s.surfaceContainerHigh, aa),
            Triple("onSurface/surfaceContainerHighest", s.onSurface to s.surfaceContainerHighest, aaa),
            Triple("onSurfaceVariant/surfaceContainerHighest", s.onSurfaceVariant to s.surfaceContainerHighest, aa),
            // Bileşen kenarlığı (UI nesnesi)
            Triple("outline/surface", s.outline to s.surface, ui),
            Triple("outline/surfaceContainerHighest", s.outline to s.surfaceContainerHighest, ui)
        )
        val failures = pairs.filter { (_, p, min) -> ratio(p.first, p.second) < min }
            .map { (n, p, min) -> "$name $n = ${"%.2f".format(ratio(p.first, p.second))} (en az $min)" }
        assertTrue("Düşük kontrast: $failures", failures.isEmpty())
    }

    @Test fun lightPaletteMeetsWcag() = check("AÇIK", LightColors)

    @Test fun darkPaletteMeetsWcag() = check("KOYU", DarkColors)

    @Test fun lightAndDarkAreDistinct() {
        assertTrue(luminance(LightColors.background) > 0.8)
        assertTrue(luminance(DarkColors.background) < 0.05)
    }
}
