fun frase(saldo: Int): String {
    if (saldo > 0) return "a devolver: R$ $saldo"
    if (saldo == 0) return "nada a devolver"
    return "saldo negativo: confira com o banco"
}

fun main() {
    println(frase(86400))
    println(frase(0))
    println(frase(-5))
}
