package com.kisisel.finans.ui.theme

/** Görünüm kipi: sistemi izle, her zaman açık veya her zaman koyu. */
enum class ThemeMode(val label: String) {
    SYSTEM("Sistemi izle"),
    LIGHT("Açık"),
    DARK("Koyu");

    fun isDark(systemDark: Boolean): Boolean = when (this) {
        SYSTEM -> systemDark
        LIGHT -> false
        DARK -> true
    }

    companion object {
        /** Kayıtlı ad bilinmiyorsa/bozuksa sistemi izler. */
        fun fromName(name: String?): ThemeMode = entries.firstOrNull { it.name == name } ?: SYSTEM
    }
}
