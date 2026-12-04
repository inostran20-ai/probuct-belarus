package by.kapusta.app.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Typography
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val Terracotta = Color(0xFFE85A2A)
private val TerracottaDeep = Color(0xFFC24318)
private val Teal = Color(0xFF128C7E)
private val Amber = Color(0xFFF08A24)
private val WarmCream = Color(0xFFFBF4EC)
private val ApricotSoft = Color(0xFFFFDCC8)

private val LightColors = lightColorScheme(
    primary = Terracotta,
    onPrimary = Color.White,
    primaryContainer = ApricotSoft,
    onPrimaryContainer = Color(0xFF4A1D08),
    secondary = Teal,
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFCDEDE7),
    onSecondaryContainer = Color(0xFF06352F),
    tertiary = Amber,
    onTertiary = Color.White,
    background = WarmCream,
    onBackground = Color(0xFF2A211C),
    surface = Color(0xFFFFFDF9),
    onSurface = Color(0xFF2A211C),
    surfaceVariant = Color(0xFFF6E9DC),
    onSurfaceVariant = Color(0xFF5A4A3F),
    error = Color(0xFFC62828)
)

private val AppShapes = Shapes(
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(18.dp),
    large = RoundedCornerShape(26.dp)
)

@Composable
fun KapustaTheme(content: @Composable () -> Unit) {
    isSystemInDarkTheme()
    MaterialTheme(
        colorScheme = LightColors,
        typography = Typography(),
        shapes = AppShapes,
        content = content
    )
}
