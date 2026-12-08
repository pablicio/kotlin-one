import java.io.FileNotFoundException

enum class Status { ATIVA, CONTEMPLADA, CANCELADA, SUSPENSA }

data class Cota(val numero: String, val saldo: Int?, val status: Status)

class ArquivoAusente(caminho: String) :
    Exception("arquivo do banco não encontrado: $caminho")

fun abrir(caminho: String): List<Cota> =
    try {
        lerAssembleia(caminho)
    } catch (e: FileNotFoundException) {
        throw ArquivoAusente(caminho)
    } finally {
        println("conferência de $caminho terminada")
    }

fun main() {
    val cotas = lerAssembleia("assembleia.csv")
    println(cotas.size)
}
