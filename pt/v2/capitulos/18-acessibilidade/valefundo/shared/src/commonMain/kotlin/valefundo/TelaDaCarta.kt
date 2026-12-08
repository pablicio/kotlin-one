package valefundo

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigationevent.NavigationEventInfo
import androidx.navigationevent.compose.*

@Composable
fun TelaDaCarta(cota: Cota, voltar: () -> Unit) {
    val navegacao = rememberNavigationEventState(
        NavigationEventInfo.None,
    )
    NavigationBackHandler(navegacao, onBackCompleted = voltar)
    Column(
        Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        TextButton(onClick = voltar) {
            Text("‹ Todas as cotas")
        }
        Carta(cota)
    }
}

@Composable
fun Carta(cota: Cota) {
    val tipos = MaterialTheme.typography
    val apagada = MaterialTheme.colorScheme.onSurfaceVariant
    val centro = Alignment.CenterVertically
    val cores = CardDefaults.cardColors(
        containerColor = MaterialTheme.colorScheme.surface,
    )
    Card(
        shape = RoundedCornerShape(20.dp),
        colors = cores,
        modifier = Modifier.fillMaxWidth(),
    ) {
        Column(
            Modifier.padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            Text(
                Papel.CONSORCIO,
                style = tipos.titleMedium,
                fontFamily = FontFamily.Serif,
                fontWeight = FontWeight.Bold,
            )
            val data = "Assembleia de ${Papel.DATA}"
            Text(data, color = apagada)
            HorizontalDivider()
            Row(verticalAlignment = centro) {
                Text(
                    "Cota ${cota.numero}",
                    style = tipos.headlineSmall,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.weight(1f),
                )
                Selo(cota.status)
            }
            Text(situacaoNaCarta(cota.status))
            FraseEmDestaque(cota.saldo)
            HorizontalDivider()
            Text(
                Papel.rodape(),
                style = tipos.bodySmall,
                fontFamily = FontFamily.Serif,
                color = apagada,
            )
        }
    }
}

@Composable
fun FraseEmDestaque(saldo: Int?) {
    val cor = corDoSaldo(saldo)
    Text(
        frase(saldo),
        color = cor.tinta,
        style = MaterialTheme.typography.titleMedium,
        fontWeight = FontWeight.SemiBold,
        modifier = Modifier
            .fillMaxWidth()
            .background(cor.fundo, RoundedCornerShape(12.dp))
            .padding(14.dp),
    )
}

fun situacaoNaCarta(status: Status): String =
    situacao(status).replaceFirstChar { it.uppercase() } + "."
