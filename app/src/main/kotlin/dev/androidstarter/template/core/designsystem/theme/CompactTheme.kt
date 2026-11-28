package dev.androidstarter.template.core.designsystem.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import dev.androidstarter.template.R

private val Geist = FontFamily(
    Font(R.font.geist_regular, FontWeight.Normal),
    Font(R.font.geist_medium, FontWeight.Medium),
    Font(R.font.geist_semibold, FontWeight.SemiBold),
    Font(R.font.geist_bold, FontWeight.Bold)
)

private val LightColors = lightColorScheme(
    primary = androidx.compose.ui.graphics.Color(0xFF3B5CCC),
    onPrimary = androidx.compose.ui.graphics.Color(0xFFFFFFFF),
    primaryContainer = androidx.compose.ui.graphics.Color(0xFFDEE1FF),
    onPrimaryContainer = androidx.compose.ui.graphics.Color(0xFF001452),
    secondary = androidx.compose.ui.graphics.Color(0xFF5B5D72),
    onSecondary = androidx.compose.ui.graphics.Color(0xFFFFFFFF),
    secondaryContainer = androidx.compose.ui.graphics.Color(0xFFE1E1F9),
    onSecondaryContainer = androidx.compose.ui.graphics.Color(0xFF191A2C),
    tertiary = androidx.compose.ui.graphics.Color(0xFF76546F),
    onTertiary = androidx.compose.ui.graphics.Color(0xFFFFFFFF),
    tertiaryContainer = androidx.compose.ui.graphics.Color(0xFFFFD7F3),
    onTertiaryContainer = androidx.compose.ui.graphics.Color(0xFF2D122A),
    error = androidx.compose.ui.graphics.Color(0xFFBA1A1A),
    onError = androidx.compose.ui.graphics.Color(0xFFFFFFFF),
    errorContainer = androidx.compose.ui.graphics.Color(0xFFFFDAD6),
    onErrorContainer = androidx.compose.ui.graphics.Color(0xFF410002),
    background = androidx.compose.ui.graphics.Color(0xFFFAF8FF),
    onBackground = androidx.compose.ui.graphics.Color(0xFF1A1B21),
    surface = androidx.compose.ui.graphics.Color(0xFFFAF8FF),
    onSurface = androidx.compose.ui.graphics.Color(0xFF1A1B21),
    surfaceVariant = androidx.compose.ui.graphics.Color(0xFFE3E2EC),
    onSurfaceVariant = androidx.compose.ui.graphics.Color(0xFF46464F),
    outline = androidx.compose.ui.graphics.Color(0xFF767680),
    outlineVariant = androidx.compose.ui.graphics.Color(0xFFC7C6D0),
    scrim = androidx.compose.ui.graphics.Color(0xFF000000),
    inverseSurface = androidx.compose.ui.graphics.Color(0xFF2F3036),
    inverseOnSurface = androidx.compose.ui.graphics.Color(0xFFF1F0F7),
    inversePrimary = androidx.compose.ui.graphics.Color(0xFFBAC3FF),
    surfaceDim = androidx.compose.ui.graphics.Color(0xFFDAD9E0),
    surfaceBright = androidx.compose.ui.graphics.Color(0xFFFAF8FF),
    surfaceContainerLowest = androidx.compose.ui.graphics.Color(0xFFFFFFFF),
    surfaceContainerLow = androidx.compose.ui.graphics.Color(0xFFF4F2F9),
    surfaceContainer = androidx.compose.ui.graphics.Color(0xFFEEEDF4),
    surfaceContainerHigh = androidx.compose.ui.graphics.Color(0xFFE8E7EF),
    surfaceContainerHighest = androidx.compose.ui.graphics.Color(0xFFE2E1E9)
)

private val DarkColors = darkColorScheme(
    primary = androidx.compose.ui.graphics.Color(0xFFBAC3FF),
    onPrimary = androidx.compose.ui.graphics.Color(0xFF102779),
    primaryContainer = androidx.compose.ui.graphics.Color(0xFF29409E),
    onPrimaryContainer = androidx.compose.ui.graphics.Color(0xFFDEE1FF),
    secondary = androidx.compose.ui.graphics.Color(0xFFC5C5DD),
    onSecondary = androidx.compose.ui.graphics.Color(0xFF2E3042),
    secondaryContainer = androidx.compose.ui.graphics.Color(0xFF444559),
    onSecondaryContainer = androidx.compose.ui.graphics.Color(0xFFE1E1F9),
    tertiary = androidx.compose.ui.graphics.Color(0xFFE5B9D9),
    onTertiary = androidx.compose.ui.graphics.Color(0xFF44263F),
    tertiaryContainer = androidx.compose.ui.graphics.Color(0xFF5D3C57),
    onTertiaryContainer = androidx.compose.ui.graphics.Color(0xFFFFD7F3),
    error = androidx.compose.ui.graphics.Color(0xFFFFB4AB),
    onError = androidx.compose.ui.graphics.Color(0xFF690005),
    errorContainer = androidx.compose.ui.graphics.Color(0xFF93000A),
    onErrorContainer = androidx.compose.ui.graphics.Color(0xFFFFDAD6),
    background = androidx.compose.ui.graphics.Color(0xFF121318),
    onBackground = androidx.compose.ui.graphics.Color(0xFFE3E2E9),
    surface = androidx.compose.ui.graphics.Color(0xFF121318),
    onSurface = androidx.compose.ui.graphics.Color(0xFFE3E2E9),
    surfaceVariant = androidx.compose.ui.graphics.Color(0xFF46464F),
    onSurfaceVariant = androidx.compose.ui.graphics.Color(0xFFC7C6D0),
    outline = androidx.compose.ui.graphics.Color(0xFF90909A),
    outlineVariant = androidx.compose.ui.graphics.Color(0xFF46464F),
    scrim = androidx.compose.ui.graphics.Color(0xFF000000),
    inverseSurface = androidx.compose.ui.graphics.Color(0xFFE3E2E9),
    inverseOnSurface = androidx.compose.ui.graphics.Color(0xFF2F3036),
    inversePrimary = androidx.compose.ui.graphics.Color(0xFF4359B7),
    surfaceDim = androidx.compose.ui.graphics.Color(0xFF121318),
    surfaceBright = androidx.compose.ui.graphics.Color(0xFF383940),
    surfaceContainerLowest = androidx.compose.ui.graphics.Color(0xFF0D0E13),
    surfaceContainerLow = androidx.compose.ui.graphics.Color(0xFF1A1B21),
    surfaceContainer = androidx.compose.ui.graphics.Color(0xFF1E1F25),
    surfaceContainerHigh = androidx.compose.ui.graphics.Color(0xFF282930),
    surfaceContainerHighest = androidx.compose.ui.graphics.Color(0xFF33343A)
)

object CompactTokens {
    val space1 = 4.dp
    val space2 = 8.dp
    val space3 = 12.dp
    val space4 = 16.dp
    val space5 = 24.dp
    val controlMedium = 40.dp
    val controlLarge = 40.dp
    val iconMedium = 16.dp
    val cornerSmall = RoundedCornerShape(4.dp)
    val cornerMedium = RoundedCornerShape(8.dp)
    val cornerLarge = RoundedCornerShape(12.dp)
}

private val CompactTypography = Typography(
    displayLarge = TextStyle(fontFamily = Geist, fontSize = 48.sp, lineHeight = 56.sp, fontWeight = FontWeight.Normal),
    displayMedium = TextStyle(fontFamily = Geist, fontSize = 40.sp, lineHeight = 48.sp, fontWeight = FontWeight.Normal),
    displaySmall = TextStyle(fontFamily = Geist, fontSize = 32.sp, lineHeight = 40.sp, fontWeight = FontWeight.Normal),
    headlineLarge = TextStyle(fontFamily = Geist, fontSize = 28.sp, lineHeight = 36.sp, fontWeight = FontWeight.SemiBold),
    headlineMedium = TextStyle(fontFamily = Geist, fontSize = 24.sp, lineHeight = 32.sp, fontWeight = FontWeight.SemiBold),
    headlineSmall = TextStyle(fontFamily = Geist, fontSize = 20.sp, lineHeight = 28.sp, fontWeight = FontWeight.SemiBold),
    titleLarge = TextStyle(fontFamily = Geist, fontSize = 22.sp, lineHeight = 28.sp, fontWeight = FontWeight.SemiBold),
    titleMedium = TextStyle(fontFamily = Geist, fontSize = 16.sp, lineHeight = 24.sp, fontWeight = FontWeight.Medium),
    titleSmall = TextStyle(fontFamily = Geist, fontSize = 14.sp, lineHeight = 20.sp, fontWeight = FontWeight.Medium),
    bodyLarge = TextStyle(fontFamily = Geist, fontSize = 14.sp, lineHeight = 20.sp),
    bodyMedium = TextStyle(fontFamily = Geist, fontSize = 13.sp, lineHeight = 18.sp),
    bodySmall = TextStyle(fontFamily = Geist, fontSize = 12.sp, lineHeight = 16.sp),
    labelLarge = TextStyle(fontFamily = Geist, fontSize = 13.sp, lineHeight = 18.sp, fontWeight = FontWeight.Medium),
    labelMedium = TextStyle(fontFamily = Geist, fontSize = 12.sp, lineHeight = 16.sp, fontWeight = FontWeight.Medium),
    labelSmall = TextStyle(fontFamily = Geist, fontSize = 11.sp, lineHeight = 16.sp, fontWeight = FontWeight.Medium)
)

@Composable
fun CompactTheme(darkTheme: Boolean, content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColors else LightColors,
        typography = CompactTypography,
        shapes = androidx.compose.material3.Shapes(
            extraSmall = CompactTokens.cornerSmall,
            small = CompactTokens.cornerSmall,
            medium = CompactTokens.cornerMedium,
            large = CompactTokens.cornerLarge,
            extraLarge = CompactTokens.cornerLarge
        ),
        content = content
    )
}

@Composable
fun CompactButton(label: String, enabled: Boolean = true, onClick: () -> Unit) {
    FilledTonalButton(
        onClick = onClick,
        enabled = enabled,
        shape = CompactTokens.cornerMedium
    ) { Text(label) }
}
