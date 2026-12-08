package valefundo

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import kotlin.math.roundToInt
import kotlin.test.Test
import kotlin.test.assertTrue

fun contraste(a: Color, b: Color): Double {
    val claro = maxOf(a.luminance(), b.luminance())
    val escuro = minOf(a.luminance(), b.luminance())
    return (claro + 0.05) / (escuro + 0.05)
}

class ContrasteTest {
    private fun confere(nome: String, pares: Pares) {
        confereUm("$nome no modo claro", pares.claro)
        confereUm("$nome no modo escuro", pares.escuro)
    }

    private fun confereUm(nome: String, par: Par) {
        val c = contraste(par.tinta, par.fundo)
        val arredondado = (c * 100).roundToInt() / 100.0
        assertTrue(c >= 4.5, "$nome: $arredondado")
    }

    @Test
    fun coresDoSaldo() {
        confere("nulo", paresDoSaldo(null))
        confere("zero", paresDoSaldo(0))
        confere("valor", paresDoSaldo(86400))
    }

    @Test
    fun coresDasSituacoes() {
        Status.entries.forEach { s ->
            confere(rotulo(s), paresDoStatus(s))
        }
    }
}
