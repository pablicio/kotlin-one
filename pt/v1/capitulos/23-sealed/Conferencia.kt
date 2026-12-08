data class Cota(
    val numero: String,
    val saldo: Int?,
    val status: Status,
)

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

fun descrever(l: Leitura): String = when (l) {
    is Leitura.Lida -> "ok ${l.cota.numero}"
    is Leitura.Recusada -> "linha ${l.n}: ${l.motivo}"
}

fun main() {
    val linhas = listOf(
        "0457-A;;CONTEMPLADA",
        "0112-C;0;ATIVA",
        "0790-B;86.400;CONTEMPLADA",
        "0233-D;1200",
        "0555-E;100;PENDENTE",
    )
    val leituras = linhas.mapIndexed { i, t ->
        lerLinha(i + 1, t)
    }
    leituras.forEach { println(descrever(it)) }
    val recusadas =
        leituras.filterIsInstance<Leitura.Recusada>()
    val cotas = leituras
        .filterIsInstance<Leitura.Lida>()
        .map { it.cota }

    println("${cotas.size} lidas, ${recusadas.size} recusadas")
    if (recusadas.isNotEmpty()) {
        println("Nenhuma carta foi gerada. Corrija:")
        recusadas.forEach {
            println("  ${it.n}: ${it.texto}  (${it.motivo})")
        }
    }
}
