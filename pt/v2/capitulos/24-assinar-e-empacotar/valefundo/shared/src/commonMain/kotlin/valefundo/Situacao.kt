package valefundo

fun situacao(status: Status): String =
    when (status) {
        Status.ATIVA -> "aguardando sorteio"
        Status.CONTEMPLADA -> "contemplada"
        Status.CANCELADA -> "cancelada"
        Status.SUSPENSA -> "suspensa: fale com o banco"
    }
