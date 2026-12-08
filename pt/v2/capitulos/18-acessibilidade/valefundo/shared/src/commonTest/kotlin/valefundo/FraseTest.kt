package valefundo

import kotlin.test.Test
import kotlin.test.assertEquals

class FraseTest {
    @Test
    fun saldoNaoInformado() {
        assertEquals(
            "O banco não informou o saldo desta cota.",
            frase(null),
        )
    }

    @Test
    fun saldoZero() {
        assertEquals(
            "Esta cota não tem nada a devolver.",
            frase(0),
        )
    }

    @Test
    fun saldoComValor() {
        assertEquals(
            "Esta cota tem a devolver R$ 86.400.",
            frase(86400),
        )
    }
}
