package valefundo

import kotlin.test.Test
import kotlin.test.assertEquals

class ResumoTest {
    private val cotas = listOf(
        Cota("0112-C", 0, Status.ATIVA),
        Cota("0233-D", null, Status.ATIVA),
        Cota("0457-A", 86400, Status.CONTEMPLADA),
        Cota("0790-B", 86400, Status.CONTEMPLADA),
    )

    @Test
    fun somaSoQuemTemSaldo() {
        assertEquals(172800, resumir(cotas).aDevolver)
    }

    @Test
    fun nuloEZeroContadosSeparados() {
        val r = resumir(cotas)
        assertEquals(1, r.semSaldo)
        assertEquals(1, r.zeradas)
    }

    @Test
    fun todaSituacaoApareceMesmoSemCota() {
        val r = resumir(cotas)
        assertEquals(2, r.porStatus[Status.ATIVA])
        assertEquals(0, r.porStatus[Status.SUSPENSA])
        assertEquals(4, r.porStatus.size)
    }
}
