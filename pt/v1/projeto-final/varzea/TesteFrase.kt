import kotlin.test.assertEquals

fun main() {
    assertEquals(
        "O banco não informou o saldo desta cota.",
        frase(null))
    assertEquals(
        "Esta cota não tem nada a devolver.",
        frase(0))
    assertEquals(
        "Esta cota tem a devolver R$ 86.400.",
        frase(86400))
    println("3 casos ok")
}
