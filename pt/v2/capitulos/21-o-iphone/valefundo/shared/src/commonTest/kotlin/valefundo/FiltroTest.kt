package valefundo

import kotlin.test.Test
import kotlin.test.assertEquals

class FiltroTest {
    private val cotas = listOf(
        Cota("0112-C", 0, Status.ATIVA),
        Cota("0457-A", 86400, Status.CONTEMPLADA),
        Cota("0790-B", 86400, Status.CONTEMPLADA),
    )

    private fun numeros(lista: List<Cota>) =
        lista.map { it.numero }

    @Test
    fun semBuscaNemFiltroVemTudo() {
        assertEquals(cotas, filtrar(cotas, "", null))
    }

    @Test
    fun buscaPorPedacoDoNumero() {
        val achadas = filtrar(cotas, "457", null)
        assertEquals(listOf("0457-A"), numeros(achadas))
    }

    @Test
    fun buscaIgnoraEspacoEMaiuscula() {
        val achadas = filtrar(cotas, " 0457-a ", null)
        assertEquals(listOf("0457-A"), numeros(achadas))
    }

    @Test
    fun filtroPorSituacao() {
        val achadas = filtrar(cotas, "", Status.CONTEMPLADA)
        val esperadas = listOf("0457-A", "0790-B")
        assertEquals(esperadas, numeros(achadas))
    }

    @Test
    fun buscaEFiltroJuntos() {
        val c = Status.CONTEMPLADA
        val achadas = filtrar(cotas, "0112", c)
        assertEquals(emptyList(), achadas)
    }
}
