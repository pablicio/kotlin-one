fun lista(cotas: List<Cota>): String =
    Papel.cabecalho() + "\n\n" +
        cotas.joinToString("\n") { linha(it) } +
        "\n\n" + Papel.rodape()

fun main() {
    val cotas = lerAssembleia("assembleia.csv")
    println(lista(cotas))
    println()
    val lurdes = Cota.daLinha("0457-A;;CONTEMPLADA")
    println(carta("Lurdes", lurdes))
}
