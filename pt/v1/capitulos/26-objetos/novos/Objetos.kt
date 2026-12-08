data class Cota(val numero: String, val saldo: Int?)

interface Saida {
    val nome: String
    fun linha(c: Cota): String
}

object ParaBanco : Saida {
    override val nome = "arquivo do banco"
    override fun linha(c: Cota): String =
        "${c.numero};${c.saldo ?: "SEM_SALDO"}"
}

object Papel {
    init {
        println("(Papel criado)")
    }
    const val DATA = "15 de setembro de 2026"
    fun rodape(): String = "Válida para a assembleia de $DATA."
}

fun main() {
    println("começo")
    val s: Saida = ParaBanco
    println(s.linha(Cota("0457-A", null)))
    println(ParaBanco === s)
    println(Papel.DATA)
    println("depois da data")
    println(Papel.rodape())
    println(Papel.rodape())
}
