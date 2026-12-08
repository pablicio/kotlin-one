data class Cota(val numero: String, val saldo: Int?)

fun frase(saldo: Int?): String =
    when {
        saldo == null -> "sem saldo informado"
        saldo == 0 -> "nada a devolver"
        else -> "a devolver: R$ $saldo"
    }

interface Saida {
    val nome: String
    fun linha(c: Cota): String
    fun cabecalho(): String = nome.uppercase()
}

class ParaValdir : Saida {
    override val nome = "carta da assembleia"
    override fun linha(c: Cota): String =
        "Cota ${c.numero}, ${frase(c.saldo)}."
}

class ParaBanco : Saida {
    override val nome = "arquivo do banco"
    override fun linha(c: Cota): String =
        "${c.numero};${c.saldo ?: "SEM_SALDO"}"
    override fun cabecalho(): String = "numero;saldo"
}

fun gerar(saida: Saida, cotas: List<Cota>): String =
    buildString {
        appendLine(saida.cabecalho())
        cotas.forEach { appendLine(saida.linha(it)) }
    }

fun main() {
    val cotas = listOf(
        Cota("0457-A", null),
        Cota("0112-C", 0),
        Cota("0790-B", 86400),
    )
    val saidas: List<Saida> = listOf(ParaValdir(), ParaBanco())
    for (s in saidas) {
        print(gerar(s, cotas))
        println()
    }
    val s: Saida = saidas[1]
    if (s is ParaBanco) println("o banco quer ${s.nome}")
    println(saidas[0] is ParaBanco)
}
