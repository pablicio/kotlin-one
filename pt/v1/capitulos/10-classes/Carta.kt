fun frase(saldo: Int?): String {
    if (saldo == null) return "sem saldo informado"
    if (saldo == 0) return "nada a devolver"
    return "a devolver: R$ $saldo"
}

fun carta(cota: Cota): String =
    "Cota ${cota.numero}, ${frase(cota.saldo)}"

fun main() {
    val lurdes = Cota(numero = "0457-A", saldo = null)
    println(carta(lurdes))
}
