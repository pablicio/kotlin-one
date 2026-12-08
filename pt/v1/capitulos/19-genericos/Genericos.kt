data class Cota(val numero: String, val saldo: Int?)

fun <T> repetidos(itens: List<T>): Set<T> {
    val vistos = mutableSetOf<T>()
    val repetidos = mutableSetOf<T>()
    for (i in itens) {
        if (i in vistos) repetidos.add(i) else vistos.add(i)
    }
    return repetidos
}

fun <T, K> repetidosPor(itens: List<T>, chave: (T) -> K): Set<K> =
    repetidos(itens.map(chave))

class Conferido<T>(val valor: T, val origem: String) {
    override fun toString(): String = "$valor (de $origem)"
}

fun <T : Comparable<T>> maior(a: T, b: T): T =
    if (a >= b) a else b

fun <T> primeiro(itens: List<T>): T? = itens.firstOrNull()

fun main() {
    val lote = listOf(
        Cota("0457-A", null),
        Cota("0112-C", 0),
        Cota("0790-B", 86400),
        Cota("0457-A", 86400),
    )
    println(repetidos(listOf("0457-A", "0112-C", "0457-A")))
    println(repetidos(lote))
    println(repetidosPor(lote) { it.numero })
    val s = Conferido<Int?>(null, "e-mail de 30/08")
    val t = Conferido(86400, "arquivo de setembro")
    println(s)
    println(t)
    println(maior(86400, 1200))
    println(maior("0457-A", "0790-B"))
    println(primeiro(listOf<Int?>()))
    println(primeiro(listOf<Int?>(null, 0)))
    val mistura: List<Any> = listOf(Cota("0457-A", null), "texto", 86400)
    println(mistura.filterIsInstance<Cota>())
    val cotas: List<Cota> = lote
    val qualquer: List<Any> = cotas
    println(qualquer.size)
}
