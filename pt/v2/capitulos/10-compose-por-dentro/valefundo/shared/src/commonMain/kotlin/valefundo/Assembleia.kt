package valefundo

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun Assembleia(leituras: List<Leitura>) {
    val cotas = leituras
        .filterIsInstance<Leitura.Lida>()
        .map { it.cota }
    val data = dataDoBanco(cotas)
    Cabecalho("${cotas.size} cotas · saldos de $data")
    cotas.forEach { LinhaDaCota(it) }
}

@Composable
fun LinhaDaCota(cota: Cota) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        SinalDoSaldo(cota.saldo)
        Column(Modifier.weight(1f)) {
            Text(cota.numero, fontWeight = FontWeight.Bold)
            Text(
                frase(cota.saldo),
                style = MaterialTheme.typography.bodySmall,
                color = corDoSaldo(cota.saldo).tinta,
            )
        }
        Selo(cota.status)
    }
}

fun dataDoBanco(cotas: List<Cota>): String =
    cotas.maxOfOrNull { it.informadoEm }
        ?.split("-")
        ?.reversed()
        ?.joinToString("/")
        ?: "data desconhecida"
