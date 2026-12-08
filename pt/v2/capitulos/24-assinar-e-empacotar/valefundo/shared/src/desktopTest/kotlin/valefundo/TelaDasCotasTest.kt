package valefundo

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.assertTextEquals
import androidx.compose.ui.test.isHeading
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import androidx.compose.ui.test.v2.runComposeUiTest
import kotlin.test.Test
import kotlin.test.assertEquals

@OptIn(ExperimentalTestApi::class)
class TelaDasCotasTest {
    private val leituras = conferir(
        """
        0112-C;0;ATIVA;2026-08-30
        0148-B;;SUSPENSA;2026-08-30
        0457-A;86400;CONTEMPLADA;2026-08-30
        """.trimIndent(),
    )

    @Test
    fun buscaDeixaSoACotaProcurada() = runComposeUiTest {
        setContent {
            var busca by remember { mutableStateOf("") }
            TemaValeFundo(escuro = false) {
                TelaDasCotas(
                    leituras = leituras,
                    busca = busca,
                    aoBuscar = { busca = it },
                    filtro = null,
                    aoFiltrar = {},
                    aoAbrir = {},
                )
            }
        }
        onNodeWithText("Cota 0112-C").assertExists()
        onNodeWithText("Número da cota")
            .performTextInput("0457")
        onNodeWithText("Cota 0457-A").assertExists()
        onNodeWithText("Cota 0112-C").assertDoesNotExist()
    }

    @Test
    fun tocarNoCartaoAbreACota() = runComposeUiTest {
        var aberta: Cota? = null
        setContent {
            TemaValeFundo(escuro = false) {
                TelaDasCotas(
                    leituras = leituras,
                    busca = "",
                    aoBuscar = {},
                    filtro = null,
                    aoFiltrar = {},
                    aoAbrir = { aberta = it },
                )
            }
        }
        onNodeWithText("Cota 0148-B").performClick()
        assertEquals("0148-B", aberta?.numero)
    }

    @Test
    fun tituloEhCabecalhoESinalNaoEhLido() = runComposeUiTest {
        setContent {
            TemaValeFundo(escuro = false) {
                TelaDasCotas(leituras, "", {}, null, {}, {})
            }
        }
        onNode(isHeading()).assertTextEquals("Vale Fundo")
        onNodeWithText("?").assertDoesNotExist()
        onNodeWithText("R$").assertDoesNotExist()
    }
}
