data class Cota(val numero: String, val saldo: Int?)

fun main() {
    val vigentes = listOf(
        Cota("0790-B", 86400),
        Cota("0112-C", 0),
        Cota("0233-D", null),
        Cota("0457-A", 86400),
        Cota("0601-C", 12000),
    )
    val a = vigentes.sortedWith(
        compareBy(nullsFirst(reverseOrder())) { it.saldo }
    )
    println(a.map { it.numero })
    val b = vigentes.sortedWith(
        compareBy<Cota> { it.saldo != null }
            .thenByDescending { it.saldo }
    )
    println(b.map { it.numero })
    val c = vigentes.sortedWith(
        compareBy<Cota> { it.saldo != null }
            .thenByDescending { it.saldo }
            .thenBy { it.numero }
    )
    println(c.map { it.numero })
    println(vigentes.sortedBy { it.numero }.map { it.numero })
    println(vigentes.sortedByDescending { it.saldo ?: 0 }.map { it.numero })
}
