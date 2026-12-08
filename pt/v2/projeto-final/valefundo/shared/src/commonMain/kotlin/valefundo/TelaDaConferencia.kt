package valefundo

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import org.jetbrains.compose.resources.pluralStringResource
import valefundo.recursos.Res
import valefundo.recursos.lidas
import valefundo.recursos.recusadas

@Composable
fun TelaDaConferencia(leituras: List<Leitura>) {
    val recusadas =
        leituras.filterIsInstance<Leitura.Recusada>()
    val lidas = leituras.size - recusadas.size
    val n = recusadas.size
    val detalhe = listOf(
        pluralStringResource(Res.plurals.lidas, lidas, lidas),
        pluralStringResource(Res.plurals.recusadas, n, n),
    ).joinToString(", ")
    LazyColumn(
        Modifier.fillMaxSize(),
        contentPadding = PaddingValues(20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        item {
            Titulo("Conferência", detalhe)
        }
        items(recusadas, key = { it.n }) { r ->
            CartaoRecusada(r)
        }
    }
}

@Composable
fun Titulo(texto: String, detalhe: String) {
    Column {
        Text(
            texto,
            modifier = Modifier.semantics { heading() },
            style = MaterialTheme.typography.headlineLarge,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary,
        )
        Text(
            detalhe,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}

@Composable
fun CartaoRecusada(r: Leitura.Recusada) {
    val cor = corDoStatus(Status.SUSPENSA)
    val cores = CardDefaults.cardColors(
        containerColor = MaterialTheme.colorScheme.surface,
    )
    Card(
        shape = RoundedCornerShape(20.dp),
        colors = cores,
        modifier = Modifier.fillMaxWidth(),
    ) {
        Column(
            Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp),
        ) {
            Text(
                "Linha ${r.n}: ${r.motivo}",
                color = cor.tinta,
                fontWeight = FontWeight.Bold,
            )
            Text(
                r.texto,
                fontFamily = FontFamily.Monospace,
                style = MaterialTheme.typography.bodySmall,
            )
        }
    }
}
