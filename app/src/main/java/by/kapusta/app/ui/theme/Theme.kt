package by.kapusta.app.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Typography
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// OpenCode "man page on bond paper" palette
private val CarbonInk = Color(0xFF201D1D) // headlines, buttons, nav
private val Paper = Color(0xFFFDFCFC) // canvas
private val BodyGraphite = Color(0xFF646262) // paragraphs, command text
private val Hairline = Color(0xFFE0DEDE) // frame, dividers, borders
private val BracketGray = Color(0xFF8D8B8B) // [*] markers, captions
private val MutedGray = Color(0xFF9A9898) // inactive tabs, placeholders
private val InputWash = Color(0xFFF8F7F7) // recessed fields

// Single monospace face for every job, like IBM Plex Mono / Berkeley Mono
private val Mono = FontFamily.Monospace

private val LightColors = lightColorScheme(
    primary = CarbonInk,
    onPrimary = Paper,
    primaryContainer = InputWash,
    onPrimaryContainer = CarbonInk,
    secondary = BodyGraphite,
    onSecondary = Paper,
    secondaryContainer = InputWash,
    onSecondaryContainer = CarbonInk,
    tertiary = BracketGray,
    onTertiary = Paper,
    background = Paper,
    onBackground = CarbonInk,
    surface = Paper,
    onSurface = CarbonInk,
    surfaceVariant = InputWash,
    onSurfaceVariant = BodyGraphite,
    outline = Hairline,
    outlineVariant = Hairline,
    error = CarbonInk,
    onError = Paper
)

private val AppTypography = Typography(
    displayLarge = TextStyle(fontFamily = Mono, fontWeight = FontWeight.Bold, fontSize = 34.sp, lineHeight = 42.sp),
    displayMedium = TextStyle(fontFamily = Mono, fontWeight = FontWeight.Bold, fontSize = 30.sp, lineHeight = 38.sp),
    displaySmall = TextStyle(fontFamily = Mono, fontWeight = FontWeight.Bold, fontSize = 27.sp, lineHeight = 36.sp),
    headlineLarge = TextStyle(fontFamily = Mono, fontWeight = FontWeight.Bold, fontSize = 25.sp, lineHeight = 34.sp),
    headlineMedium = TextStyle(fontFamily = Mono, fontWeight = FontWeight.Bold, fontSize = 21.sp, lineHeight = 30.sp),
    headlineSmall = TextStyle(fontFamily = Mono, fontWeight = FontWeight.Bold, fontSize = 18.sp, lineHeight = 27.sp),
    titleLarge = TextStyle(fontFamily = Mono, fontWeight = FontWeight.Bold, fontSize = 17.sp, lineHeight = 26.sp),
    titleMedium = TextStyle(fontFamily = Mono, fontWeight = FontWeight.Medium, fontSize = 16.sp, lineHeight = 24.sp),
    titleSmall = TextStyle(fontFamily = Mono, fontWeight = FontWeight.Medium, fontSize = 14.sp, lineHeight = 22.sp),
    bodyLarge = TextStyle(fontFamily = Mono, fontWeight = FontWeight.Normal, fontSize = 16.sp, lineHeight = 28.sp),
    bodyMedium = TextStyle(fontFamily = Mono, fontWeight = FontWeight.Normal, fontSize = 15.sp, lineHeight = 26.sp),
    bodySmall = TextStyle(fontFamily = Mono, fontWeight = FontWeight.Normal, fontSize = 13.sp, lineHeight = 22.sp),
    labelLarge = TextStyle(fontFamily = Mono, fontWeight = FontWeight.Medium, fontSize = 15.sp, lineHeight = 24.sp),
    labelMedium = TextStyle(fontFamily = Mono, fontWeight = FontWeight.Medium, fontSize = 13.sp, lineHeight = 21.sp),
    labelSmall = TextStyle(fontFamily = Mono, fontWeight = FontWeight.Normal, fontSize = 12.sp, lineHeight = 19.sp)
)

// 4px corners on buttons, 6px on panels, 0 on tabs
private val AppShapes = Shapes(
    extraSmall = RoundedCornerShape(2.dp),
    small = RoundedCornerShape(4.dp),
    medium = RoundedCornerShape(6.dp),
    large = RoundedCornerShape(6.dp),
    extraLarge = RoundedCornerShape(6.dp)
)

@Composable
fun KapustaTheme(content: @Composable () -> Unit) {
    isSystemInDarkTheme()
    MaterialTheme(
        colorScheme = LightColors,
        typography = AppTypography,
        shapes = AppShapes,
        content = content
    )
}
