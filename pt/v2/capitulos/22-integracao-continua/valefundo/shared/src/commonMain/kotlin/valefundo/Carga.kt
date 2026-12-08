package valefundo

import kotlin.coroutines.cancellation.CancellationException

sealed interface Carga {
    data object Carregando : Carga
    data class Pronta(val leituras: List<Leitura>) : Carga
    data class Falhou(val motivo: String) : Carga
}

suspend fun carregar(ler: suspend () -> ByteArray): Carga =
    try {
        val texto = ler().decodeToString()
        Carga.Pronta(conferir(texto))
    } catch (e: CancellationException) {
        throw e
    } catch (e: Exception) {
        Carga.Falhou(e.message ?: "erro desconhecido")
    }
