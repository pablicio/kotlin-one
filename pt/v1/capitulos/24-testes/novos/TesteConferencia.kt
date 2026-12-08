import kotlin.test.assertEquals
import kotlin.test.assertIs
import kotlin.test.assertTrue

fun main() {
    val ok = lerLinha(1, "0457-A;;CONTEMPLADA")
    val lida = assertIs<Leitura.Lida>(ok)
    assertEquals(null, lida.cota.saldo)

    val ruim = lerLinha(3, "0790-B;86.400;CONTEMPLADA")
    val recusa = assertIs<Leitura.Recusada>(ruim)
    assertEquals("saldo não é número", recusa.motivo)
    assertEquals(3, recusa.n)

    val vazio = listOf<String>().mapIndexed { i, t ->
        lerLinha(i + 1, t)
    }
    println(vazio.all { it is Leitura.Lida })
    assertTrue(vazio.isNotEmpty(), "o arquivo veio vazio")
    println("conferência ok")
}
