package valefundo

import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

enum class Aba(val titulo: String) {
    COTAS("Cotas"),
    CONFERENCIA("Conferência"),
    RESUMO("Resumo"),
}

@Composable
fun BarraDeAbas(atual: Aba, aoEscolher: (Aba) -> Unit) {
    NavigationBar {
        Aba.entries.forEach { a ->
            NavigationBarItem(
                selected = atual == a,
                onClick = { aoEscolher(a) },
                icon = {},
                label = { Text(a.titulo) },
            )
        }
    }
}
