data class Cota(val numero: String, val saldo: Int?)

fun frase(saldo: Int?): String =
    when {
        saldo == null -> "sem saldo informado"
        saldo == 0 -> "nada a devolver"
        else -> "a devolver: R$ $saldo"
    }

fun main() {
    val cota = Cota("0790-B", 86400)
    val a = with(cota) { "$numero: ${frase(saldo)}" }
    println(a)
    val b = cota.run { "$numero: ${frase(saldo)}" }
    println(b)
    println(86400.takeIf { it > 0 })
    println(0.takeIf { it > 0 })
    println(0.takeUnless { it > 0 })
    val positivo: Int? = cota.saldo?.takeIf { it > 0 }
    println(positivo)
}
