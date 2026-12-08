import kotlin.test.assertEquals

fun main() {
    assertEquals(
        "sem saldo informado", frase(null))
    assertEquals(
        "nada a devolver", frase(0))
    assertEquals(
        "a devolver: R$ 86.400", frase(86400))
    println("3 casos ok")
}
