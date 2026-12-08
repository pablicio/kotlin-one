open class Aviso(val texto: String) {
    open fun prefixo(): String = "Aviso"
    fun mostrar(): String = "${prefixo()}: $texto"
}

class AvisoUrgente(texto: String) : Aviso(texto) {
    override fun prefixo(): String =
        super.prefixo().uppercase() + " URGENTE"
}

class CotaSimples(val numero: String, val saldo: Int?) {
    override fun toString(): String =
        "Cota $numero, saldo ${saldo ?: "não informado"}"
}

fun main() {
    val avisos: List<Aviso> = listOf(
        Aviso("a assembleia é dia 15"),
        AvisoUrgente("cota 0318-B suspensa"),
    )
    avisos.forEach { println(it.mostrar()) }
    println(CotaSimples("0457-A", null))
}
