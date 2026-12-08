import java.io.File

fun gerarPaginas(cotas: List<Cota>, pasta: File) {
    pasta.mkdirs()
    cotas.forEach { c ->
        File(pasta, "${c.numero}.txt")
            .writeText(carta(c))
    }
}

fun vigentes(cotas: List<Cota>): List<Cota> =
    cotas
        .groupBy { it.numero }
        .map { (_, d) -> d.maxBy { it.informadoEm } }
        .sortedBy { it.numero }

fun main(args: Array<String>) {
    val arquivo = arquivoDoDia(args, "PaginasKt")
    val lista = vigentes(lerAssembleia(arquivo))
    gerarPaginas(lista, File("paginas"))
    println("${lista.size} páginas geradas")
}
