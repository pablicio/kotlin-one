fun main() {
    println("86400".toIntOrNull())
    println("86.400".toIntOrNull())
    println("".toIntOrNull())
    val saldo: Int? = "0".toIntOrNull()
    if (saldo != null && saldo > 0) {
        println("positivo")
    } else {
        println("nulo ou zero")
    }
    println(saldo == 0)
    val nada: Int? = null
    println(nada == 0)
    println(nada)
}
