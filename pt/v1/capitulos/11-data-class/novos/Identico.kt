data class Cota(val numero: String, val saldo: Int?) {
    init {
        require(numero.length == 6) { "cota '$numero'" }
    }
}

fun main() {
    val a = Cota("0457-A", 86400)
    val b = Cota("0457-A", 86400)
    val c = a
    println(a == b)
    println(a === b)
    println(a === c)
    println(a.hashCode() == b.hashCode())
    val d = a.copy(numero = "457-A")
}
