fun situacao(status: Status): String =
    when (status) {
        Status.ATIVA -> "aguardando sorteio"
        Status.CONTEMPLADA -> "contemplada"
        Status.CANCELADA -> "cancelada"
        Status.SUSPENSA -> "suspensa: fale com o banco"
    }

fun linha(c: Cota): String =
    "Cota ${c.numero}, ${situacao(c.status)}, " +
        frase(c.saldo)
