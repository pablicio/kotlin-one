package valefundo.carta

fun frase(saldo: Int?): String =
    when {
        saldo == null -> "sem saldo informado"
        saldo == 0 -> "nada a devolver"
        else -> "a devolver: R$ $saldo"
    }
