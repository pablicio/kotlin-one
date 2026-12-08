import java.io.File

fun lerSaldo(texto: String): Int? {
    if (texto.isBlank()) return null
    return texto.toIntOrNull()
        ?: throw IllegalArgumentException(
            "saldo inválido: '$texto'")
}

fun lerAssembleia(caminho: String): List<Cota> =
    File(caminho).readLines().map { Cota.daLinha(it) }
