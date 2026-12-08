package valefundo

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.graphics.Color

private val CoresClaras = lightColorScheme(
    primary = Color(0xFF7F52FF),
    onPrimary = Color.White,
    primaryContainer = Color(0xFFEDE7FF),
    onPrimaryContainer = Color(0xFF2A1070),
    secondaryContainer = Color(0xFFE9E1FF),
    onSecondaryContainer = Color(0xFF2A1070),
    background = Color(0xFFF6F4FB),
    onBackground = Color(0xFF1C1B20),
    surface = Color.White,
    onSurface = Color(0xFF1C1B20),
    surfaceVariant = Color(0xFFECE9F3),
    onSurfaceVariant = Color(0xFF5B5868),
    surfaceContainer = Color(0xFFF1EEF8),
    outline = Color(0xFF7A7585),
)

private val CoresEscuras = darkColorScheme(
    primary = Color(0xFFB9A3FF),
    onPrimary = Color(0xFF2A1070),
    primaryContainer = Color(0xFF4A2DB0),
    onPrimaryContainer = Color(0xFFEDE7FF),
    secondaryContainer = Color(0xFF3D2E73),
    onSecondaryContainer = Color(0xFFE9E1FF),
    background = Color(0xFF141218),
    onBackground = Color(0xFFE6E1EA),
    surface = Color(0xFF221F29),
    onSurface = Color(0xFFE6E1EA),
    surfaceVariant = Color(0xFF2B2833),
    onSurfaceVariant = Color(0xFFC9C4D4),
    surfaceContainer = Color(0xFF18161D),
    outline = Color(0xFF938F9C),
)

@Composable
fun TemaValeFundo(
    escuro: Boolean,
    conteudo: @Composable () -> Unit,
) {
    val cores = if (escuro) CoresEscuras else CoresClaras
    CompositionLocalProvider(LocalEscuro provides escuro) {
        MaterialTheme(colorScheme = cores, content = conteudo)
    }
}
