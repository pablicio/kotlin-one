package valefundo

fun frase(saldo: Int?): String =
    when {
        saldo == null ->
            "O banco não informou o saldo desta cota."
        saldo == 0 ->
            "Esta cota não tem nada a devolver."
        else ->
            "Esta cota tem a devolver " +
                "${saldo.emReais()}."
    }
