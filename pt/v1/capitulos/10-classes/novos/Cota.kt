class Cota(val numero: String, val saldo: Int?) {
    init {
        require(numero.length == 6 && numero[4] == '-') {
            "número de cota fora do formato: '$numero'"
        }
    }

    val grupo: String
        get() = numero.substringBefore("-")
}

fun main() {
    val lurdes = Cota("0457-A", null)
    println(lurdes)
    println(lurdes.grupo)
    val outra = Cota("457-A", 0)
}
