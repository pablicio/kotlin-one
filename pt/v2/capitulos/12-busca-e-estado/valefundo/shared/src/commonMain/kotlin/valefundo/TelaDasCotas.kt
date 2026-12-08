package valefundo

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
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
    var busca by remember { mutableStateOf("") }
    var filtro by remember { mutableStateOf<Status?>(null) }
    val visiveis = filtrar(cotas, busca, filtro)
    LazyColumn(
        Modifier.fillMaxSize(),
        contentPadding = PaddingValues(20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        item {
            Cabecalho("${cotas.size} cotas · saldos de $data")
        }
        item { CampoDeBusca(busca) { busca = it } }
        item { Filtros(filtro) { filtro = it } }
        items(visiveis, key = { it.numero }) { cota ->
            CartaoDaCota(cota)
        }
        if (visiveis.isEmpty()) {
            item { NadaEncontrado() }
        }
        item { Rodape() }
    }
}

@Composable
fun NadaEncontrado() {
    Text(
        "Nenhuma cota com esse número nessa situação.",
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        modifier = Modifier.padding(8.dp),
    )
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
