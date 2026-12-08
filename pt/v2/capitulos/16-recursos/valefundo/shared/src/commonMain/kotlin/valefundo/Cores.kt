package valefundo

import androidx.compose.ui.graphics.Color

data class Par(val tinta: Color, val fundo: Color)

fun corDoSaldo(saldo: Int?): Par =
    when {
        saldo == null ->
            Par(Color(0xFF9A5B00), Color(0xFFFFF0D4))
        saldo == 0 ->
            Par(Color(0xFF55606B), Color(0xFFEDEFF2))
        else ->
            Par(Color(0xFF1B7F4E), Color(0xFFE2F4EA))
    }

fun corDoStatus(status: Status): Par =
    when (status) {
        Status.ATIVA ->
            Par(Color(0xFF2B5FD9), Color(0xFFE5EDFF))
        Status.CONTEMPLADA ->
            Par(Color(0xFF6A3FE0), Color(0xFFEDE7FF))
        Status.CANCELADA ->
            Par(Color(0xFF5F6368), Color(0xFFEEEEF0))
        Status.SUSPENSA ->
            Par(Color(0xFFC62E2E), Color(0xFFFDE7E7))
    }

fun sinal(saldo: Int?): String =
    when {
        saldo == null -> "?"
        saldo == 0 -> "0"
        else -> "R$"
    }

fun rotulo(status: Status): String =
    when (status) {
        Status.ATIVA -> "ativa"
        Status.CONTEMPLADA -> "contemplada"
        Status.CANCELADA -> "cancelada"
        Status.SUSPENSA -> "suspensa"
    }
