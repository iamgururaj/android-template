package dev.androidstarter.template.feature.home

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.MutableTransitionState
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.scaleIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import dev.androidstarter.template.R
import dev.androidstarter.template.core.designsystem.icons.AppIcons
import dev.androidstarter.template.core.designsystem.theme.CompactTokens
import java.util.Calendar

@Composable
internal fun HomeScreen(onSettings: () -> Unit) {
    Column(modifier = Modifier.fillMaxSize()) {
        // Top Header Bar
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = CompactTokens.space4, vertical = CompactTokens.space2),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onSettings) {
                Icon(AppIcons.Settings, contentDescription = stringResource(R.string.settings))
            }

            Spacer(modifier = Modifier.width(CompactTokens.space3))

            // App title
            Text(
                text = stringResource(R.string.app_name),
                style = MaterialTheme.typography.titleMedium
            )
        }

        // Center Animated Greeting
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(CompactTokens.space5),
            contentAlignment = Alignment.Center
        ) {
            AnimatedGreetingSection()
        }
    }
}

@Composable
private fun getAptGreeting(): String {
    val hour = remember { Calendar.getInstance()[Calendar.HOUR_OF_DAY] }
    val greetingRes = when (hour) {
        in 5..11 -> R.string.greeting_morning
        in 12..16 -> R.string.greeting_afternoon
        in 17..21 -> R.string.greeting_evening
        else -> R.string.greeting_night
    }
    return stringResource(greetingRes)
}

@Composable
private fun AnimatedGreetingSection() {
    val greetingPrefix = getAptGreeting()
    val visibleState = remember { MutableTransitionState(initialState = false) }

    LaunchedEffect(Unit) {
        visibleState.targetState = true
    }

    AnimatedVisibility(
        visibleState = visibleState,
        enter = fadeIn(animationSpec = tween(durationMillis = 800)) +
            slideInVertically(initialOffsetY = { 40 }, animationSpec = tween(durationMillis = 800)) +
            scaleIn(initialScale = 0.9f, animationSpec = tween(durationMillis = 800))
    ) {
        Text(
            text = greetingPrefix,
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.primary,
            textAlign = TextAlign.Center
        )
    }
}
