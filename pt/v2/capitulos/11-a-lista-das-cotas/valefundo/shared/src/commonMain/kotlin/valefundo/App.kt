package valefundo

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.produceState
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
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
        Surface(
            Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.surfaceContainer,
        ) {
            when (val c = carga) {
                Carga.Carregando ->
                    Aviso("Lendo o arquivo...")
                is Carga.Falhou ->
                    Aviso("Não deu: ${c.motivo}")
                is Carga.Pronta ->
                    TelaDasCotas(c.leituras)
            }
        }
    }
}

@Composable
fun Aviso(texto: String) {
    Column(
        Modifier.padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Cabecalho(texto)
        Rodape()
    }
}

@Composable
fun Cabecalho(detalhe: String) {
    Column {
        Text(
            "Vale Fundo",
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
fun Rodape() {
    Text(
        "Rodando em ${plataforma()}",
        style = MaterialTheme.typography.labelSmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
    )
}
