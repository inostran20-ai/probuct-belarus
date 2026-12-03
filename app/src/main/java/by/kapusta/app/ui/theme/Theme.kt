package by.kapusta.app.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val Green = Color(0xFF2FA84F)
private val GreenDark = Color(0xFF1E7A36)
private val Cream = Color(0xFFF6F8F3)
private val Lime = Color(0xFFB7E4A8)

private val LightColors = lightColorScheme(
    primary = Green,
    onPrimary = Color.White,
    primaryContainer = Lime,
    onPrimaryContainer = Color(0xFF0B3D17),
    secondary = GreenDark,
    onSecondary = Color.White,
    background = Cream,
    onBackground = Color(0xFF1B211B),
    surface = Color.White,
    onSurface = Color(0xFF1B211B),
    surfaceVariant = Color(0xFFEDF3E9),
    onSurfaceVariant = Color(0xFF414941)
)

@Composable
fun KapustaTheme(content: @Composable () -> Unit) {
    isSystemInDarkTheme()
    MaterialTheme(
        colorScheme = LightColors,
        typography = Typography(),
        content = content
    )
}
