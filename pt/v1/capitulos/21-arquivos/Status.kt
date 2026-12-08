import java.io.File

enum class Status { ATIVA, CONTEMPLADA, CANCELADA, SUSPENSA }

fun main() {
    val linha = File("assembleia.csv").readText().split("\n")[0]
    val p = linha.split(";")
    println(Status.valueOf(p[2]))
}
