enum class Status { ATIVA, CONTEMPLADA, CANCELADA, SUSPENSA }
data class Cota(val numero: String, val saldo: Int?, val status: Status)

val cotas = listOf(
    Cota("0457-A", null, Status.CONTEMPLADA),
    Cota("0112-C", 0, Status.ATIVA),
    Cota("0790-B", 86400, Status.CONTEMPLADA),
    Cota("0233-D", null, Status.ATIVA),
    Cota("0318-B", 30000, Status.SUSPENSA),
    Cota("0601-C", 12000, Status.ATIVA),
)

fun main() {
    val porStatus = cotas.groupBy { it.status }
    for ((status, doStatus) in porStatus) {
        println("$status: ${doStatus.map { it.numero }}")
    }
    println(porStatus[Status.CANCELADA])
    for (s in Status.entries) {
        println("$s ${porStatus[s]?.size ?: 0}")
    }
    println(cotas.groupingBy { it.status }.eachCount())
    val (comSaldo, semSaldo) = cotas.partition { it.saldo != null }
    println(comSaldo.map { it.numero })
    println(semSaldo.map { it.numero })
    println(cotas.any { it.status == Status.SUSPENSA })
    println(cotas.all { it.saldo != null })
    println(cotas.none { it.status == Status.CANCELADA })
    val canceladas = cotas.filter { it.status == Status.CANCELADA }
    println(canceladas.all { it.saldo != null })
    println(cotas.find { it.numero == "0457-A" })
    println(cotas.find { it.numero == "9999-Z" })
    val totais = porStatus.mapValues { (_, cs) ->
        cs.sumOf { it.saldo ?: 0 }
    }
    println(totais)
    println(cotas.first { it.numero == "9999-Z" })
}
