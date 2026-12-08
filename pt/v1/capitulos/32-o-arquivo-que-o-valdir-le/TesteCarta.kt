import kotlin.test.assertEquals

fun linhaDoSaldo(texto: String): String =
    texto.lines().last { it.startsWith("Esta cota") ||
        it.startsWith("O banco") }

fun main() {
    val nulo = Cota("0457-A", null, Status.CONTEMPLADA)
    val zero = Cota("0112-C", 0, Status.ATIVA)
    assertEquals(
        "O banco não informou o saldo desta cota.",
        linhaDoSaldo(carta(nulo)))
    assertEquals(
        "Esta cota não tem nada a devolver.",
        linhaDoSaldo(carta(zero)))
    println("cartas ok")
}
