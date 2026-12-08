package valefundo

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import valefundo.recursos.Res

@Composable
fun App() {
    val painel = viewModel {
        Painel { Res.readBytes("files/assembleia.csv") }
    }
    MaterialTheme {
        Surface(
            Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.surfaceContainer,
        ) {
            val aberta = painel.aberta
            when (val c = painel.carga) {
                Carga.Carregando ->
                    Aviso("Lendo o arquivo...")
                is Carga.Falhou ->
                    Aviso("Não deu: ${c.motivo}")
                is Carga.Pronta -> if (aberta != null) {
                    TelaDaCarta(aberta, painel::fechar)
                } else {
                    TelaDasCotas(
                        leituras = c.leituras,
                        busca = painel.busca,
                        aoBuscar = painel::buscar,
                        filtro = painel.filtro,
                        aoFiltrar = painel::filtrarPor,
                        aoAbrir = painel::abrir,
                    )
                }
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
