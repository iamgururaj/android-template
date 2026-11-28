package dev.androidstarter.template.feature.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

internal class SettingsViewModel(private val settings: SettingsRepository) : ViewModel() {
    val darkTheme = settings.darkTheme

    fun setDarkTheme(enabled: Boolean?) {
        viewModelScope.launch { settings.setDarkTheme(enabled) }
    }
}
