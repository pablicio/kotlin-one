package valefundo

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.FilterChip
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun CampoDeBusca(texto: String, aoMudar: (String) -> Unit) {
    OutlinedTextField(
        value = texto,
        onValueChange = aoMudar,
        label = { Text("Número da cota") },
        singleLine = true,
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier.fillMaxWidth(),
    )
}

@Composable
fun Filtros(filtro: Status?, aoEscolher: (Status?) -> Unit) {
    LazyRow(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        item {
            FilterChip(
                selected = filtro == null,
                onClick = { aoEscolher(null) },
                label = { Text("todas") },
            )
        }
        items(Status.entries) { s ->
            FilterChip(
                selected = filtro == s,
                onClick = { aoEscolher(s) },
                label = { Text(rotulo(s)) },
            )
        }
    }
}

fun filtrar(
    cotas: List<Cota>,
    busca: String,
    filtro: Status?,
): List<Cota> {
    val texto = busca.trim()
    return cotas.filter {
        it.numero.contains(texto, ignoreCase = true) &&
            (filtro == null || it.status == filtro)
    }
}
