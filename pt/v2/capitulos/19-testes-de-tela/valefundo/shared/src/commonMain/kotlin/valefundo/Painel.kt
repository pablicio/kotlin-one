package valefundo

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class Painel(
    ler: suspend () -> ByteArray,
) : ViewModel() {
    var carga by mutableStateOf<Carga>(Carga.Carregando)
        private set
    var busca by mutableStateOf("")
        private set
    var filtro by mutableStateOf<Status?>(null)
        private set
    var aberta by mutableStateOf<Cota?>(null)
        private set
    var aba by mutableStateOf(Aba.COTAS)
        private set

    init {
        viewModelScope.launch {
            carga = carregar(ler)
        }
    }

    fun buscar(texto: String) {
        busca = texto
    }

    fun filtrarPor(status: Status?) {
        filtro = status
    }

    fun abrir(cota: Cota) {
        aberta = cota
    }

    fun fechar() {
        aberta = null
    }

    fun escolher(nova: Aba) {
        aba = nova
        aberta = null
    }
}
