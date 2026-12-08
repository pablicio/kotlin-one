data class Cota(val numero: String, val saldo: Int?)
fun <T : Comparable<T>> maior(a: T, b: T): T = if (a >= b) a else b
fun main() {
    println(maior(Cota("0457-A", null), Cota("0790-B", 0)))
}
