fun carta(cota: String, saldo: Int): String =
    "Cota $cota, ${frase(saldo)}"

fun resumo(cota: String, saldo: Int): String =
    "$cota | ${frase(saldo)}"

fun main() {
    println(carta("0457-A", 86400))
    println(resumo("0457-A", 86400))
}
