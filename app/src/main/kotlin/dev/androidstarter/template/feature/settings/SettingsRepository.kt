package dev.androidstarter.template.feature.settings

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.map

internal val Context.settingsStore by preferencesDataStore(name = "settings")

class SettingsRepository(private val store: DataStore<Preferences>) {
    private val darkThemeKey = booleanPreferencesKey("dark_theme")
    val darkTheme = store.data.map { it[darkThemeKey] }

    suspend fun setDarkTheme(enabled: Boolean?) {
        store.edit { preferences ->
            if (enabled == null) preferences.remove(darkThemeKey) else preferences[darkThemeKey] = enabled
        }
    }
}
