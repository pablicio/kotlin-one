package valefundo

data class Cota(
    val numero: String,
    val saldo: Int?,
    val status: Status,
    val informadoEm: String = "",
)
