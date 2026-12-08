package valefundo

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import valefundo.recursos.Res

@Composable
fun App(escuro: Boolean = isSystemInDarkTheme()) {
    val painel = viewModel {
        Painel { Res.readBytes("files/assembleia.csv") }
    }
    TemaValeFundo(escuro) {
        Surface(
            Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.surfaceContainer,
        ) {
            when (val c = painel.carga) {
                Carga.Carregando ->
                    Aviso("Lendo o arquivo...")
                is Carga.Falhou -> Falha(c.motivo)
                is Carga.Pronta -> Telas(painel, c.leituras)
            }
        }
    }
}

@Composable
fun Telas(painel: Painel, leituras: List<Leitura>) {
    val aberta = painel.aberta
    val fundo = MaterialTheme.colorScheme.surfaceContainer
    Scaffold(
        containerColor = fundo,
        bottomBar = {
            BarraDeAbas(painel.aba, painel::escolher)
        },
    ) { margens ->
        Box(Modifier.padding(margens)) {
            when {
                aberta != null ->
                    TelaDaCarta(aberta, painel::fechar)
                painel.aba == Aba.COTAS -> TelaDasCotas(
                    leituras = leituras,
                    busca = painel.busca,
                    aoBuscar = painel::buscar,
                    filtro = painel.filtro,
                    aoFiltrar = painel::filtrarPor,
                    aoAbrir = painel::abrir,
                )
                painel.aba == Aba.CONFERENCIA ->
                    TelaDaConferencia(leituras)
                painel.aba == Aba.RESUMO ->
                    TelaDoResumo(cotasVigentes(leituras))
            }
        }
    }
}

@Composable
fun Aviso(texto: String) {
    Column(
        Modifier.safeDrawingPadding().padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Cabecalho(texto)
        Rodape()
    }
}

@Composable
fun Falha(motivo: String) {
    Column(
        Modifier.safeDrawingPadding().padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Cabecalho("Não deu para abrir as cotas.")
        Text(
            "O arquivo da assembleia não pôde ser lido. " +
                "Ligue para o consórcio e leia para quem " +
                "atender a mensagem abaixo.",
        )
        Text(
            motivo,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        Rodape()
    }
}

@Composable
fun Cabecalho(detalhe: String) {
    Column {
        Text(
            "Vale Fundo",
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
fun Rodape() {
    Text(
        "Rodando em ${plataforma()}",
        style = MaterialTheme.typography.labelSmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
    )
}
