data class Cota(val numero: String, val saldo: Int?)

fun main() {
    val fevereiro = Cota("0457-A", null)
    val junho = Cota("0457-A", 86400)
    println(fevereiro == junho)
    println(fevereiro == Cota("0457-A", null))
    println(fevereiro)
    println(junho.copy(saldo = 0))
}
