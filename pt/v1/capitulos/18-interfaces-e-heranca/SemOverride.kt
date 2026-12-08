interface Saida {
    fun linha(n: String): String
}

class ParaBanco : Saida {
    fun linha(n: String): String = n
}
