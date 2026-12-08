class CartaContemplada(
    private val saldos: SaldoCota,
) {
    fun texto(cota: String): String {
        val saldo: Int = saldos.saldo(cota) ?: 0
        return when {
            saldo > 0 -> "Contemplada. Saldo: $saldo"
            else -> "Contemplada. Nada a devolver."
        }
    }
}
