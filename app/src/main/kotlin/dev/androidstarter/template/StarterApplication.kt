package dev.androidstarter.template

import android.app.Application
import dev.androidstarter.template.feature.settings.SettingsRepository
import dev.androidstarter.template.feature.settings.settingsStore

class StarterApplication : Application() {
    val settings by lazy { SettingsRepository(settingsStore) }
}
