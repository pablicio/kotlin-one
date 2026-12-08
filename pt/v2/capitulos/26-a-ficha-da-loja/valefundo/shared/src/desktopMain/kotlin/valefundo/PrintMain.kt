package valefundo

import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import androidx.compose.ui.window.rememberWindowState

fun main() = application {
    val largura = System.getenv("LARGURA")?.toIntOrNull()
    val altura = System.getenv("ALTURA")?.toIntOrNull()
    val tamanho = rememberWindowState(
        width = (largura ?: 1200).dp,
        height = (altura ?: 2580).dp,
    )
    Window(
        onCloseRequest = ::exitApplication,
        title = "Vale Fundo",
        undecorated = true,
        state = tamanho,
    ) {
        val fonte = System.getenv("FONTE")?.toFloatOrNull()
        val tres = Density(3f, fonte ?: 1f)
        CompositionLocalProvider(LocalDensity provides tres) {
            App(escuro = System.getenv("ESCURO") == "1")
        }
    }
}
