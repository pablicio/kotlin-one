private fun ultima(texto: String): String = texto.lines().last()

fun main() {
    println(ultima("Cota 0457-A\nsem saldo informado"))
}
