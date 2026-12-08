interface Saida {
    val nome: String
    fun linha(n: String): String
}

class ParaBanco : Saida {
    override val nome = "arquivo do banco"
}
