package com.kisisel.finans.ui.theme

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ThemeModeTest {
    @Test fun systemModeFollowsTheSystem() {
        assertTrue(ThemeMode.SYSTEM.isDark(systemDark = true))
        assertFalse(ThemeMode.SYSTEM.isDark(systemDark = false))
    }

    @Test fun explicitModesIgnoreTheSystem() {
        assertFalse(ThemeMode.LIGHT.isDark(systemDark = true))
        assertTrue(ThemeMode.DARK.isDark(systemDark = false))
    }

    @Test fun unknownOrMissingNameFallsBackToSystem() {
        assertEquals(ThemeMode.SYSTEM, ThemeMode.fromName(null))
        assertEquals(ThemeMode.SYSTEM, ThemeMode.fromName("BOZUK"))
        assertEquals(ThemeMode.SYSTEM, ThemeMode.fromName(""))
    }

    @Test fun savedNamesRoundTrip() {
        ThemeMode.entries.forEach { assertEquals(it, ThemeMode.fromName(it.name)) }
    }

    @Test fun labelsAreUserFacingTurkish() {
        assertEquals(listOf("Sistemi izle", "Açık", "Koyu"), ThemeMode.entries.map { it.label })
    }
}
