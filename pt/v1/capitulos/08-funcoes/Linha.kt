fun linha(
    numero: String,
    saldo: Int,
    separador: String = ": ",
): String = "$numero$separador${frase(saldo)}"

fun main() {
    println(linha("0790-B", 86400))
    println(linha("0790-B", 86400, " | "))
    println(linha(saldo = 0, numero = "0112-C"))
}
