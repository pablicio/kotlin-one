data class Cota(val numero: String, val saldo: Int?)

fun main() {
    val cota = Cota("0790-B", 86400)
    val (numero, saldo) = cota
    println("$numero -> $saldo")

    val lista = listOf(cota, Cota("0457-A", null))
    for ((n, s) in lista) println("$n: ${s ?: "?"}")
}
