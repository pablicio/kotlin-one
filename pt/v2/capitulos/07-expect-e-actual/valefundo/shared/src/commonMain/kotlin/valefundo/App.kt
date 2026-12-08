package valefundo

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

val amostra = listOf(
    Cota("0790-B", 86400, Status.CONTEMPLADA),
    Cota("0112-C", 0, Status.ATIVA),
    Cota("0233-D", null, Status.ATIVA),
)

@Composable
fun App() {
    MaterialTheme {
        Column(
            Modifier.fillMaxSize().padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            Text("Vale Fundo")
            amostra.forEach { cota ->
                val sit = situacao(cota.status)
                Text("Cota ${cota.numero}, $sit")
                Text(frase(cota.saldo))
            }
            Text("Rodando em ${plataforma()}")
        }
    }
}
