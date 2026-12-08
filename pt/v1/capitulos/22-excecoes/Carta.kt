import java.io.FileNotFoundException

fun main() {
    try {
        val cotas = lerAssembleia("assembleia.csv")
        cotas.forEach { println(linha(it)) }
    } catch (e: FileNotFoundException) {
        println("ERRO: assembleia.csv não encontrado.")
        println("Nenhuma carta foi gerada.")
    }
}
