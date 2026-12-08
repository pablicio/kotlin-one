package valefundo

sealed interface Leitura {
    data class Lida(val cota: Cota) : Leitura
    data class Recusada(
        val n: Int,
        val texto: String,
        val motivo: String,
    ) : Leitura
}

fun lerLinha(n: Int, texto: String): Leitura {
    fun recusa(motivo: String) =
        Leitura.Recusada(n, texto, motivo)

    val p = texto.split(";")
    if (p.size < 3) return recusa("faltam campos")
    val bruto = p[1].trim()
    val saldo: Int? = if (bruto.isEmpty()) null
        else bruto.toIntOrNull()
            ?: return recusa("saldo não é número")
    if (saldo != null && saldo < 0)
        return recusa("saldo negativo")
    val status = Status.entries.find { it.name == p[2] }
        ?: return recusa("status desconhecido")
    val em = p.getOrElse(3) { "" }
    return Leitura.Lida(Cota(p[0], saldo, status, em))
}

fun conferir(texto: String): List<Leitura> =
    texto.lines()
        .filter { it.isNotBlank() }
        .mapIndexed { i, t -> lerLinha(i + 1, t) }
