package valefundo

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.produceState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import valefundo.recursos.Res

@Composable
fun App() {
    val carga by produceState<Carga>(Carga.Carregando) {
        value = carregar {
            Res.readBytes("files/assembleia.csv")
        }
    }
    MaterialTheme {
        Column(
            Modifier.fillMaxSize().padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Text("Vale Fundo")
            when (val c = carga) {
                Carga.Carregando -> Text("Lendo o arquivo...")
                is Carga.Falhou -> Text("Não deu: ${c.motivo}")
                is Carga.Pronta -> Assembleia(c.leituras)
            }
            Text("Rodando em ${plataforma()}")
        }
    }
}

@Composable
fun Assembleia(leituras: List<Leitura>) {
    val lidas = leituras.filterIsInstance<Leitura.Lida>()
    val recusadas = leituras.size - lidas.size
    Text("${lidas.size} cotas lidas, $recusadas recusadas")
    lidas.forEach { l ->
        Text("${l.cota.numero}: ${frase(l.cota.saldo)}")
    }
}
