enum class Status { ATIVA, CONTEMPLADA, CANCELADA, SUSPENSA }

data class Cota(val numero: String, val saldo: Int?, val status: Status)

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
    val status = Status.entries.find { it.name == p[2] }
        ?: return recusa("status desconhecido")
    return Leitura.Lida(Cota(p[0], saldo, status))
}
