package com.kisisel.finans.ui.theme

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

private val Context.uiPrefsDataStore: DataStore<Preferences> by preferencesDataStore(name = "ui_prefs")

/** Görünüm tercihi (DataStore). Veritabanında değil: yedeğe girmez, cihaza özgüdür. */
@Singleton
class ThemePreferences @Inject constructor(@ApplicationContext private val context: Context) {
    private val key = stringPreferencesKey("theme_mode")

    val mode: Flow<ThemeMode> = context.uiPrefsDataStore.data.map { ThemeMode.fromName(it[key]) }

    suspend fun setMode(mode: ThemeMode) {
        context.uiPrefsDataStore.edit { it[key] = mode.name }
    }
}
