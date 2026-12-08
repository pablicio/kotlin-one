package valefundo

import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.setMain

@OptIn(ExperimentalCoroutinesApi::class)
class PainelTest {
    @BeforeTest
    fun antes() {
        Dispatchers.setMain(UnconfinedTestDispatcher())
    }

    @AfterTest
    fun depois() {
        Dispatchers.resetMain()
    }

    @Test
    fun carregaAoNascer() {
        val dados = "0112-C;0;ATIVA\n".encodeToByteArray()
        val painel = Painel { dados }
        val carga = painel.carga
        assertIs<Carga.Pronta>(carga)
        assertEquals(1, carga.leituras.size)
    }

    @Test
    fun guardaBuscaEFiltro() {
        val painel = Painel { ByteArray(0) }
        painel.buscar("0457")
        painel.filtrarPor(Status.CONTEMPLADA)
        assertEquals("0457", painel.busca)
        assertEquals(Status.CONTEMPLADA, painel.filtro)
    }

    @Test
    fun abreEFechaACarta() {
        val painel = Painel { ByteArray(0) }
        val cota = Cota("0457-A", 86400, Status.CONTEMPLADA)
        painel.abrir(cota)
        assertEquals(cota, painel.aberta)
        painel.fechar()
        assertEquals(null, painel.aberta)
    }
}
