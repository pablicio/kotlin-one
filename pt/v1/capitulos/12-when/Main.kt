fun main() {
    val cotas = listOf(
        Cota("0457-A", null, Status.CONTEMPLADA),
        Cota("0112-C", 0, Status.ATIVA),
        Cota("0790-B", 86400, Status.CONTEMPLADA),
        Cota("0233-D", 1200, Status.SUSPENSA),
    )
    for (c in cotas) println(linha(c))
}
