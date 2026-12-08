package valefundo

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun TelaDoResumo(cotas: List<Cota>) {
    val r = resumir(cotas)
    val cores = CardDefaults.cardColors(
        containerColor = MaterialTheme.colorScheme.surface,
    )
    Column(
        Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Titulo("Resumo", "${cotas.size} cotas na assembleia")
        Destaque(
            "A devolver",
            r.aDevolver.emReais(),
            corDoSaldo(1),
        )
        Row(
            horizontalArrangement =
                Arrangement.spacedBy(12.dp),
        ) {
            Box(Modifier.weight(1f)) {
                Destaque(
                    "Não informado",
                    "${r.semSaldo}",
                    corDoSaldo(null),
                )
            }
            Box(Modifier.weight(1f)) {
                Destaque(
                    "Nada a devolver",
                    "${r.zeradas}",
                    corDoSaldo(0),
                )
            }
        }
        Card(
            shape = RoundedCornerShape(20.dp),
            colors = cores,
        ) {
            Column(
                Modifier.padding(16.dp),
                verticalArrangement =
                    Arrangement.spacedBy(10.dp),
            ) {
                Text(
                    "Por situação",
                    fontWeight = FontWeight.Bold,
                )
                r.porStatus.forEach { (s, n) ->
                    Barra(s, n, cotas.size)
                }
            }
        }
    }
}

@Composable
fun Destaque(rotulo: String, valor: String, cor: Par) {
    Column(
        Modifier
            .fillMaxWidth()
            .background(cor.fundo, RoundedCornerShape(20.dp))
            .padding(16.dp),
    ) {
        Text(
            rotulo,
            color = cor.tinta,
            style = MaterialTheme.typography.labelLarge,
        )
        Text(
            valor,
            color = cor.tinta,
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
        )
    }
}

@Composable
fun Barra(status: Status, n: Int, total: Int) {
    val cor = corDoStatus(status)
    val fracao = if (total == 0) 0f else n / total.toFloat()
    val forma = RoundedCornerShape(5.dp)
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Row {
            Text(rotulo(status), Modifier.weight(1f))
            Text("$n", fontWeight = FontWeight.Bold)
        }
        Box(
            Modifier
                .fillMaxWidth()
                .height(10.dp)
                .background(cor.fundo, forma),
        ) {
            Box(
                Modifier
                    .fillMaxWidth(fracao)
                    .height(10.dp)
                    .background(cor.tinta, forma),
            )
        }
    }
}
