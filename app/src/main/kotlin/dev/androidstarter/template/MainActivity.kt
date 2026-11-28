package dev.androidstarter.template

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import dev.androidstarter.template.core.designsystem.theme.CompactTheme
import dev.androidstarter.template.feature.home.HomeScreen
import dev.androidstarter.template.feature.settings.SettingsScreen
import dev.androidstarter.template.feature.settings.SettingsViewModel
import kotlinx.serialization.Serializable

class MainActivity : ComponentActivity() {
    private val model: SettingsViewModel by viewModels {
        viewModelFactory { initializer { SettingsViewModel((application as StarterApplication).settings) } }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent { StarterScreen(model) }
    }
}

@Serializable
private data object Home : NavKey

@Serializable
private data object Settings : NavKey

@Composable
internal fun StarterScreen(model: SettingsViewModel) {
    val darkThemePref by model.darkTheme.collectAsStateWithLifecycle(initialValue = null)
    val isDarkTheme = darkThemePref ?: isSystemInDarkTheme()
    val backStack = rememberNavBackStack(Home)
    val goBack: () -> Unit = { if (backStack.size > 1) backStack.removeAt(backStack.lastIndex) }

    CompactTheme(isDarkTheme) {
        Scaffold { insets ->
            NavDisplay(
                backStack = backStack,
                modifier = Modifier.padding(insets),
                onBack = goBack,
                entryProvider = { key ->
                    NavEntry(key) {
                        when (key) {
                            Home -> HomeScreen { backStack.add(Settings) }
                            Settings -> SettingsScreen(darkThemePref, model::setDarkTheme, goBack)
                        }
                    }
                }
            )
        }
    }
}
