data class Cota(val numero: String, val saldo: Int?)
fun <T, K : Comparable<K>> maiorPor(
    itens: List<T>,
    chave: (T) -> K,
): T? {
    var melhor: T? = null
    for (i in itens) {
        val m = melhor
        if (m == null || chave(i) > chave(m)) melhor = i
    }
    return melhor
}
fun main() {
    val lote = listOf(Cota("0457-A", null), Cota("0112-C", 0), Cota("0790-B", 86400), Cota("0457-A", 86400))
    println(maiorPor(lote) { it.numero })
    println(maiorPor(listOf<Cota>()) { it.numero })
}
