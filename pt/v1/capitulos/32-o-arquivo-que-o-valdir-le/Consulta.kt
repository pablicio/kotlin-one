import consorcio.saldo.SaldoCota

fun saldoDaCota(numero: String): Int? =
    SaldoCota().saldo(numero)

fun main() {
    listOf("0457-A", "0112-C", "0790-B").forEach {
        println("$it: ${frase(saldoDaCota(it))}")
    }
}
