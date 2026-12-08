data class Cota(val numero: String, val saldo: Int?)
fun main() {
    val cotas: MutableList<Cota> = mutableListOf()
    val qualquer: MutableList<Any> = cotas
}
