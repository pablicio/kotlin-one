fun contar(
    cotas: List<Cota>,
    regra: (Cota) -> Boolean,
): Int {
    var n = 0
    for (c in cotas) {
        if (regra(c)) n = n + 1
    }
    return n
}

val semSaldo: (Cota) -> Boolean = { c -> c.saldo == null }

fun main() {
    val cotas = listOf(
        Cota("0457-A", null, Status.CONTEMPLADA),
        Cota("0112-C", 0, Status.ATIVA),
        Cota("0790-B", 86400, Status.CONTEMPLADA),
        Cota("0233-D", null, Status.ATIVA),
    )
    val lurdes = cotas[0]
    println(semSaldo(lurdes))

    val sem = contar(cotas) { it.saldo == null }
    val zero = contar(cotas) { it.saldo == 0 }
    val altas = contar(cotas) {
        it.saldo != null && it.saldo > 50000
    }
    println("sem saldo $sem, zeradas $zero, altas $altas")

    val saldos = listOf(null, 0, 86400)
    val frases = saldos.map(::frase)
    frases.forEach(::println)

    println(cotas.sumOf { it.saldo ?: 0 })
    println(cotas.mapNotNull { it.saldo }.maxOrNull())
}
