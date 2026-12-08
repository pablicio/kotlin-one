package valefundo

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun CartaoDaCota(cota: Cota, aoTocar: () -> Unit) {
    val tipos = MaterialTheme.typography
    val centro = Alignment.CenterVertically
    val cores = CardDefaults.cardColors(
        containerColor = MaterialTheme.colorScheme.surface,
    )
    Card(
        onClick = aoTocar,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = cores,
    ) {
        Row(
            Modifier.padding(16.dp),
            horizontalArrangement =
                Arrangement.spacedBy(14.dp),
            verticalAlignment = centro,
        ) {
            SinalDoSaldo(cota.saldo)
            Column(Modifier.weight(1f)) {
                Row(verticalAlignment = centro) {
                    Text(
                        "Cota ${cota.numero}",
                        style = tipos.titleMedium,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.weight(1f),
                    )
                    Selo(cota.status)
                }
                Text(
                    frase(cota.saldo),
                    style = tipos.bodyMedium,
                    color = corDoSaldo(cota.saldo).tinta,
                )
            }
        }
    }
}
