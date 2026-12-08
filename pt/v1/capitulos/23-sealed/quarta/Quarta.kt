sealed interface Saldo {
    data class Informado(val reais: Int) : Saldo
    data object NaoInformado : Saldo
    data class EmDisputa(val desde: String) : Saldo
}

fun frase(s: Saldo): String = when (s) {
    is Saldo.Informado -> "a devolver: ${s.reais}"
    Saldo.NaoInformado -> "sem saldo informado"
}

fun main() = println(frase(Saldo.NaoInformado))
