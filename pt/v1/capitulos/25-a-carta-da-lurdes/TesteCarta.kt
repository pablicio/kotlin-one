import kotlin.test.assertEquals

fun ultima(texto: String): String =
    texto.lines().last()

fun main() {
    val nulo = Cota("0457-A", null, Status.CONTEMPLADA)
    val zero = Cota("0112-C", 0, Status.ATIVA)
    assertEquals(
        "Saldo: sem saldo informado",
        ultima(carta("Lurdes", nulo)))
    assertEquals(
        "Saldo: nada a devolver",
        ultima(carta("Teste", zero)))
    println("cartas ok")
}
