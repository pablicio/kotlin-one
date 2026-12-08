fun frase(saldo: Int?): String {
    if (saldo == null) {
        return "sem saldo informado"
    }
    if (saldo == 0) {
        return "nada a devolver"
    }
    return "a devolver: R$ $saldo"
}

fun main() {
    println(frase(null))
    println(frase(0))
    println(frase(86400))
}
