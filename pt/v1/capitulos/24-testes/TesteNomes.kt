import kotlin.test.assertEquals

fun `saldo nulo diz que não foi informado`() =
    assertEquals("sem saldo informado", frase(null))

fun `saldo zero diz que não há o que devolver`() =
    assertEquals("nada a devolver", frase(0))

fun main() {
    `saldo nulo diz que não foi informado`()
    `saldo zero diz que não há o que devolver`()
    println("2 casos ok")
}
