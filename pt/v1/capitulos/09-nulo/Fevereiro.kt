fun frase(saldo: Int): String =
    if (saldo == 0) "nada a devolver"
    else "a devolver: R$ $saldo"

fun carta(saldo: Int?): String {
    val s = saldo ?: 0
    return frase(s)
}

fun main() {
    println(carta(null))
    println(carta(0))
    println(carta(86400))
}
