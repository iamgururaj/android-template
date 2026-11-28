package dev.androidstarter.template.feature.settings

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import dev.androidstarter.template.BuildConfig
import dev.androidstarter.template.R
import dev.androidstarter.template.core.designsystem.components.SecondaryAppBar
import dev.androidstarter.template.core.designsystem.icons.AppIcons
import dev.androidstarter.template.core.designsystem.theme.CompactTokens

@Composable
internal fun SettingsScreen(darkTheme: Boolean?, onThemeChanged: (Boolean?) -> Unit, onBack: () -> Unit) {
    Column(Modifier.fillMaxSize()) {
        SecondaryAppBar(stringResource(R.string.settings), onBack)
        Column(
            modifier = Modifier.weight(1f).verticalScroll(rememberScrollState()).padding(CompactTokens.space4)
        ) {
            SingleChoiceSegmentedButtonRow(Modifier.fillMaxWidth()) {
                val options = listOf(
                    Triple(false, AppIcons.Sun, R.string.theme_light),
                    Triple(true, AppIcons.Moon, R.string.theme_dark),
                    Triple(null, AppIcons.SystemTheme, R.string.theme_system)
                )
                options.forEachIndexed { index, (value, icon, label) ->
                    SegmentedButton(
                        selected = darkTheme == value,
                        onClick = { onThemeChanged(value) },
                        shape = SegmentedButtonDefaults.itemShape(index, options.size, MaterialTheme.shapes.medium),
                        icon = {}
                    ) {
                        Icon(icon, contentDescription = stringResource(label))
                    }
                }
            }
        }
        Text(
            text = stringResource(R.string.app_version, BuildConfig.VERSION_NAME),
            modifier = Modifier.align(Alignment.CenterHorizontally).padding(CompactTokens.space4),
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            style = MaterialTheme.typography.bodySmall
        )
    }
}
