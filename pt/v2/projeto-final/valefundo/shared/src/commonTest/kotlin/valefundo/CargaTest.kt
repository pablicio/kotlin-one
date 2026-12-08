package valefundo

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs
import kotlinx.coroutines.test.runTest

class CargaTest {
    @Test
    fun arquivoBom() = runTest {
        val texto = "0112-C;0;ATIVA\n0233-D;;ATIVA\n"
        val c = carregar { texto.encodeToByteArray() }
        assertIs<Carga.Pronta>(c)
        assertEquals(2, c.leituras.size)
    }

    @Test
    fun arquivoQueNaoAbre() = runTest {
        val c = carregar { error("arquivo sumiu") }
        assertIs<Carga.Falhou>(c)
        assertEquals("arquivo sumiu", c.motivo)
    }
}
