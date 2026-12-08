enum class Status {
    ATIVA,
    CONTEMPLADA,
    CANCELADA,
    SUSPENSA,
}

fun ano(parcela: Int): String =
    when (parcela) {
        in 1..12 -> "primeiro ano"
        in 13..60 -> "anos seguintes"
        else -> "fora do plano"
    }

fun podeSerSorteada(status: Status): Boolean =
    when (status) {
        Status.ATIVA -> true
        Status.CONTEMPLADA, Status.CANCELADA,
        Status.SUSPENSA -> false
    }

fun main() {
    for (s in Status.entries) {
        println("${s.ordinal} ${s.name}")
    }
    println(Status.valueOf("SUSPENSA"))
    println(ano(7))
    println(ano(47))
    println(ano(61))
    println(podeSerSorteada(Status.SUSPENSA))
    println(Status.valueOf("suspensa"))
}
