fun main() {
    val saldo = 0
    val frase = if (saldo > 0) "a devolver" else "nada a devolver"
    println(frase)
    val teto = 86400
    val dentro = saldo >= 0 && saldo <= teto
    println(dentro)
    println(!dentro)
    println(saldo < 0 || saldo > teto)
    println(saldo in 0..teto)
}
