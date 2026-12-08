import java.io.File
import kotlin.system.exitProcess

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
    val em = p.getOrElse(3) { "" }
    return Leitura.Lida(Cota(p[0], saldo, status, em))
}

fun conferir(caminho: String): List<Leitura> =
    File(caminho).readLines().mapIndexed { i, t ->
        lerLinha(i + 1, t)
    }

fun arquivoDoDia(
    args: Array<String>,
    programa: String,
): String {
    if (args.size > 1) {
        System.err.println("uso: $programa [arquivo.csv]")
        exitProcess(64)
    }
    val caminho = args.firstOrNull() ?: "assembleia.csv"
    if (!File(caminho).isFile) {
        System.err.println("arquivo não encontrado: $caminho")
        exitProcess(66)
    }
    return caminho
}

fun main(args: Array<String>) {
    val arquivo = arquivoDoDia(args, "ConferenciaKt")
    val leituras = conferir(arquivo)
    val recusadas =
        leituras.filterIsInstance<Leitura.Recusada>()
    val lidas = leituras.size - recusadas.size
    println("$lidas lidas, ${recusadas.size} recusadas")
    if (recusadas.isNotEmpty()) {
        System.err.println("Nenhuma carta foi gerada. Corrija:")
        recusadas.forEach {
            System.err.println(
                "  ${it.n}: ${it.texto}  (${it.motivo})")
        }
        exitProcess(65)
    }
}
