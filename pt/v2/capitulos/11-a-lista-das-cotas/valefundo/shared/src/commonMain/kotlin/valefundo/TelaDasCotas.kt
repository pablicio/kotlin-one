package valefundo

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun TelaDasCotas(leituras: List<Leitura>) {
    val cotas = vigentes(
        leituras
            .filterIsInstance<Leitura.Lida>()
            .map { it.cota },
    )
    val data = dataDoBanco(cotas)
    LazyColumn(
        Modifier.fillMaxSize(),
        contentPadding = PaddingValues(20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        item {
            Cabecalho("${cotas.size} cotas · saldos de $data")
        }
        items(cotas, key = { it.numero }) { cota ->
            CartaoDaCota(cota)
        }
        item { Rodape() }
    }
}

fun vigentes(cotas: List<Cota>): List<Cota> =
    cotas
        .groupBy { it.numero }
        .map { (_, versoes) ->
            versoes.maxBy { it.informadoEm }
        }
        .sortedBy { it.numero }

fun dataDoBanco(cotas: List<Cota>): String =
    cotas.maxOfOrNull { it.informadoEm }
        ?.split("-")
        ?.reversed()
        ?.joinToString("/")
        ?: "data desconhecida"
