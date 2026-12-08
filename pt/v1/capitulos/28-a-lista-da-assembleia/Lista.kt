fun main() {
    val cotas = lerAssembleia("assembleia.csv")
    val lista = cotas
        .groupBy { it.numero }
        .map { (_, d) -> d.maxBy { it.informadoEm } }
        .sortedBy { it.numero }
    println(Papel.cabecalho())
    lista.forEach { println(linha(it)) }

    println()
    val porSaldo = lista.sortedWith(
        compareBy<Cota> { it.saldo != null }
            .thenByDescending { it.saldo }
    )
    porSaldo.forEach { println("${it.numero} ${it.saldo}") }
}
