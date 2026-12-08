enum class Status { ATIVA, CONTEMPLADA, CANCELADA, SUSPENSA }
data class Cota(val numero: String, val saldo: Int?, val status: Status)

fun contar(cotas: List<Cota>, regra: (Cota) -> Boolean): Int {
    var n = 0
    for (c in cotas) {
        if (regra(c)) n = n + 1
    }
    return n
}

fun acimaDe(limite: Int): (Cota) -> Boolean =
    { it.saldo != null && it.saldo > limite }

fun main() {
    val cotas = listOf(
        Cota("0457-A", null, Status.CONTEMPLADA),
        Cota("0112-C", 0, Status.ATIVA),
        Cota("0790-B", 86400, Status.CONTEMPLADA),
        Cota("0233-D", 30000, Status.ATIVA),
    )
    println(contar(cotas, acimaDe(50000)))
    println(contar(cotas, acimaDe(10000)))
    var chamadas = 0
    val contada: (Cota) -> Boolean = { c ->
        chamadas = chamadas + 1
        val s = c.saldo
        s == null
    }
    println(contar(cotas, contada))
    println(chamadas)
    println(cotas.mapNotNull { it.saldo })
    println(cotas.mapNotNull { it.saldo }.maxOrNull())
    println(listOf<Cota>().mapNotNull { it.saldo }.maxOrNull())
}
