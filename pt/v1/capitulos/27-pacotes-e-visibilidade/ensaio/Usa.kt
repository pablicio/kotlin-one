import valefundo.carta.frase
import consorcio.saldo.SaldoCota as SaldoDoJar

class Cota(val numero: String, private val saldo: Int?) {
    fun linha(): String = "Cota $numero, ${frase(saldo)}"
}

fun main() {
    println(frase(null))
    println(Cota("0457-A", null).linha())
    println(SaldoDoJar().saldo("0112-C"))
}
