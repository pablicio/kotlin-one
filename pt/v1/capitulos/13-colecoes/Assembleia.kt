val assembleia = listOf(
    Cota("0457-A", null, Status.CONTEMPLADA),
    Cota("0112-C", 0, Status.ATIVA),
    Cota("0790-B", 86400, Status.CONTEMPLADA),
)

fun main() {
    for (cota in assembleia) {
        println(linha(cota))
    }
    val errado = assembleia.filter { (it.saldo ?: 0) > 0 }
    val aReceber = assembleia.filter {
        it.saldo != null && it.saldo > 0
    }
    val semSaldo = assembleia.filter { it.saldo == null }
    println("errado ${errado.size}, a receber ${aReceber.size}, " +
        "sem saldo ${semSaldo.size}")

    val porNumero: Map<String, Cota> =
        assembleia.associateBy { it.numero }
    val cota = porNumero["0457-A"]
    if (cota == null) println("cota não encontrada")
    else println(linha(cota))
    println(porNumero["9999-Z"])

    val lidas = mutableListOf<Cota>()
    lidas.add(Cota("0457-A", null, Status.CONTEMPLADA))
    lidas.add(Cota("0112-C", 0, Status.ATIVA))
    println(lidas.size)
}
