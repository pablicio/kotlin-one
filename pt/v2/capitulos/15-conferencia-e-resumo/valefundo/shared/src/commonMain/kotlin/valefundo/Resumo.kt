package valefundo

data class Resumo(
    val porStatus: Map<Status, Int>,
    val aDevolver: Int,
    val semSaldo: Int,
    val zeradas: Int,
)

fun resumir(cotas: List<Cota>): Resumo =
    Resumo(
        porStatus = Status.entries.associateWith { s ->
            cotas.count { it.status == s }
        },
        aDevolver = cotas.sumOf { it.saldo ?: 0 },
        semSaldo = cotas.count { it.saldo == null },
        zeradas = cotas.count { it.saldo == 0 },
    )
