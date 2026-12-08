package valefundo

import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.v2.runComposeUiTest
import kotlin.test.Test
import kotlin.test.assertTrue

@OptIn(ExperimentalTestApi::class)
class CartaTest {
    @Test
    fun cartaDoNuloNaoFalaEmZero() = runComposeUiTest {
        val cota = Cota("0148-B", null, Status.SUSPENSA)
        setContent {
            TemaValeFundo(escuro = false) {
                TelaDaCarta(cota, voltar = {})
            }
        }
        val nulo = "O banco não informou o saldo desta cota."
        onNodeWithText(nulo).assertExists()
        onNodeWithText("Suspensa: fale com o banco.")
            .assertExists()
        onNodeWithText("nada a devolver", substring = true)
            .assertDoesNotExist()
    }

    @Test
    fun botaoDeVoltarChamaVoltar() = runComposeUiTest {
        var voltou = false
        setContent {
            TemaValeFundo(escuro = false) {
                TelaDaCarta(
                    Cota("0457-A", 86400, Status.CONTEMPLADA),
                    voltar = { voltou = true },
                )
            }
        }
        onNodeWithText("‹ Todas as cotas").performClick()
        assertTrue(voltou)
    }
}
