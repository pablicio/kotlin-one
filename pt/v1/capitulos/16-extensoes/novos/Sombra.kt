data class Cota(val numero: String, val saldo: Int?)

fun String.trim(): String = "nunca"

val Cota.temSaldo: Boolean
    get() = saldo != null

fun main() {
    println(" 0457-A ".trim())
    println(Cota("0457-A", null).temSaldo)
}
