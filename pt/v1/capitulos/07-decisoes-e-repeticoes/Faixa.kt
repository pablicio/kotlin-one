fun main() {
    val saldo = 86400
    if (saldo > 0) {
        println("a devolver: R$ $saldo")
    } else if (saldo == 0) {
        println("nada a devolver")
    } else {
        println("saldo negativo: confira com o banco")
    }
}
