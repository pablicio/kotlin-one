import java.io.File

fun lerSaldo(texto: String): Int? {
    if (texto.isBlank()) return null
    return texto.toIntOrNull()
        ?: throw IllegalArgumentException(
            "saldo inválido: '$texto'")
}
