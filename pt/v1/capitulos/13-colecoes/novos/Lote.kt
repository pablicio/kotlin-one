enum class Status { ATIVA, CONTEMPLADA, CANCELADA, SUSPENSA }
data class Cota(val numero: String, val saldo: Int?, val status: Status)

val lote = listOf(
    Cota("0457-A", null, Status.CONTEMPLADA),
    Cota("0112-C", 0, Status.ATIVA),
    Cota("0790-B", 86400, Status.CONTEMPLADA),
    Cota("0457-A", 86400, Status.CONTEMPLADA),
)

fun main() {
    val numeros = lote.map { it.numero }
    println(numeros)
    println(numeros.size)
    val unicos = numeros.toSet()
    println(unicos)
    println(unicos.size)
    println("0457-A" in unicos)
    println(lote.first().numero)
    println(lote.last().saldo)
    println(lote.getOrNull(7))
    for ((i, c) in lote.withIndex()) {
        println("${i + 1}. ${c.numero}")
    }
    println(lote[7])
}
