package valefundo

import kotlin.test.Test
import kotlin.test.assertEquals

class DataTest {
    @Test
    fun dataMaisRecente() {
        val cotas = listOf(
            Cota("0457-A", null, Status.ATIVA, "2026-02-17"),
            Cota("0457-A", 86400, Status.ATIVA, "2026-08-30"),
        )
        assertEquals("30/08/2026", dataDoBanco(cotas))
    }

    @Test
    fun semCotas() {
        val vazia = dataDoBanco(emptyList())
        assertEquals("data desconhecida", vazia)
    }
}
