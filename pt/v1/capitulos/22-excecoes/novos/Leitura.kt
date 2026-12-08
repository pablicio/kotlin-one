import java.io.File

fun lerCota(linha: String): Cota {
    val partes = linha.split(";")
    val numero = partes[0]
    val saldo = lerSaldo(partes[1])
    val status = Status.valueOf(partes[2])
    return Cota(numero, saldo, status)
}

fun lerAssembleia(caminho: String): List<Cota> =
    File(caminho).readLines().map { lerCota(it) }

fun lerSaldo(texto: String): Int? {
    if (texto.isBlank()) return null
    return texto.toIntOrNull()
        ?: throw IllegalArgumentException(
            "saldo inválido: '$texto'")
}
