package valefundo

import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.StringResource
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource
import valefundo.recursos.Res
import valefundo.recursos.aba_conferencia
import valefundo.recursos.aba_cotas
import valefundo.recursos.aba_resumo
import valefundo.recursos.icone_conferencia
import valefundo.recursos.icone_cotas
import valefundo.recursos.icone_resumo

enum class Aba(
    val titulo: StringResource,
    val icone: DrawableResource,
) {
    COTAS(Res.string.aba_cotas, Res.drawable.icone_cotas),
    CONFERENCIA(
        Res.string.aba_conferencia,
        Res.drawable.icone_conferencia,
    ),
    RESUMO(Res.string.aba_resumo, Res.drawable.icone_resumo),
}

@Composable
fun BarraDeAbas(atual: Aba, aoEscolher: (Aba) -> Unit) {
    NavigationBar {
        Aba.entries.forEach { a ->
            NavigationBarItem(
                selected = atual == a,
                onClick = { aoEscolher(a) },
                icon = {
                    Icon(
                        painterResource(a.icone),
                        contentDescription = null,
                    )
                },
                label = { Text(stringResource(a.titulo)) },
            )
        }
    }
}
