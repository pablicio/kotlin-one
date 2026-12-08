data class Cota(
    val numero: String,
    val saldo: Int?,
    val status: Status,
    val informadoEm: String = "",
) {
    companion object {
        fun daLinha(linha: String): Cota {
            val p = linha.split(";")
            return Cota(
                p[0], lerSaldo(p[1]),
                Status.valueOf(p[2]),
                p.getOrElse(3) { "" })
        }
    }
}
