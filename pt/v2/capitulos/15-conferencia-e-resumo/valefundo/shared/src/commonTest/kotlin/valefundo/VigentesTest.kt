package valefundo

import kotlin.test.Test
import kotlin.test.assertEquals

class VigentesTest {
    @Test
    fun ficaAVersaoMaisRecente() {
        val c = Status.CONTEMPLADA
        val fevereiro = Cota("0457-A", null, c, "2026-02-17")
        val agosto = Cota("0457-A", 86400, c, "2026-08-30")
        val lista = vigentes(listOf(agosto, fevereiro))
        assertEquals(listOf(agosto), lista)
    }

    @Test
    fun ordenaPeloNumero() {
        val a = Cota("0790-B", 0, Status.ATIVA, "2026-08-30")
        val b = Cota("0112-C", 0, Status.ATIVA, "2026-08-30")
        val numeros = vigentes(listOf(a, b)).map { it.numero }
        assertEquals(listOf("0112-C", "0790-B"), numeros)
    }
}
