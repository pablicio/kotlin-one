package valefundo

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs

class LeituraTest {
    @Test
    fun saldoVazioViraNulo() {
        val l = lerLinha(1, "0233-D;;ATIVA;2026-08-30")
        assertIs<Leitura.Lida>(l)
        assertEquals(null, l.cota.saldo)
    }

    @Test
    fun saldoZeroContinuaZero() {
        val l = lerLinha(1, "0112-C;0;ATIVA;2026-08-30")
        assertIs<Leitura.Lida>(l)
        assertEquals(0, l.cota.saldo)
    }

    @Test
    fun pontoNoSaldoERecusado() {
        val l = lerLinha(7, "0811-C;86.400;ATIVA")
        assertIs<Leitura.Recusada>(l)
        assertEquals("saldo não é número", l.motivo)
    }

    @Test
    fun saldoNegativoERecusado() {
        val l = lerLinha(9, "0644-B;-1500;ATIVA")
        assertIs<Leitura.Recusada>(l)
        assertEquals("saldo negativo", l.motivo)
    }

    @Test
    fun linhasEmBrancoNaoContam() {
        val texto = "0112-C;0;ATIVA\n\n0790-B;86400;ATIVA\n"
        assertEquals(2, conferir(texto).size)
    }
}
