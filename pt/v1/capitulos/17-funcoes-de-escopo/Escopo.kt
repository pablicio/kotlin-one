val assembleia = listOf(
    Cota("0457-A", null, Status.CONTEMPLADA),
    Cota("0112-C", 0, Status.ATIVA),
    Cota("0790-B", 86400, Status.CONTEMPLADA),
    Cota("0555-E", 1200, Status.CANCELADA),
)

fun main() {
    val texto = 86400.let { "valor: ${it.emReais()}" }
    println(texto)

    for (cota in assembleia) {
        cota.saldo?.let {
            val comTaxa = it + it * 2 / 100
            println("${cota.numero}: ${comTaxa.emReais()}")
        }
    }
    for (cota in assembleia) {
        val linha = cota.saldo
            ?.let { "${cota.numero}: ${it.emReais()}" }
            ?: "${cota.numero}: sem saldo informado"
        println(linha)
    }

    val cotas = assembleia
    val resumo = StringBuilder().apply {
        appendLine("CONSÓRCIO VALE FUNDO")
        appendLine()
        cotas.forEach { appendLine(linha(it)) }
        appendLine()
        append("${cotas.size} cotas na lista")
    }.toString()
    println(resumo)

    val curto = buildString {
        appendLine("CONSÓRCIO VALE FUNDO")
        cotas.forEach { appendLine(linha(it)) }
    }
    print(curto)

    val vigentes = assembleia
        .also { println("na lista: ${it.size} cotas") }
        .filter { it.status != Status.CANCELADA }
        .also { println("vigentes: ${it.size}") }

    for (cota in vigentes) {
        val s = when (val s = cota.saldo) {
            null -> "sem saldo informado"
            0 -> "nada a devolver"
            else -> s.emReais()
        }
        println(s)
    }

    for (saldo in listOf(null, 0)) {
        println(saldo?.let { "valor $it" } ?: "sem")
        println(saldo?.let { if (it == 0) null else "valor $it" }
            ?: "sem")
    }
}
