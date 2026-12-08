package valefundo

import androidx.compose.runtime.Composable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

val LocalEscuro = staticCompositionLocalOf { false }

data class Par(val tinta: Color, val fundo: Color)

data class Pares(val claro: Par, val escuro: Par)

@Composable
fun escolher(pares: Pares): Par =
    if (LocalEscuro.current) pares.escuro else pares.claro

@Composable
fun corDoSaldo(saldo: Int?): Par =
    escolher(paresDoSaldo(saldo))

@Composable
fun corDoStatus(status: Status): Par =
    escolher(paresDoStatus(status))

fun paresDoSaldo(saldo: Int?): Pares =
    when {
        saldo == null -> Pares(
            Par(Color(0xFF9A5B00), Color(0xFFFFF0D4)),
            Par(Color(0xFFFFC870), Color(0xFF3D2A0A)),
        )
        saldo == 0 -> Pares(
            Par(Color(0xFF55606B), Color(0xFFEDEFF2)),
            Par(Color(0xFFC3CAD2), Color(0xFF2C3036)),
        )
        else -> Pares(
            Par(Color(0xFF187548), Color(0xFFE2F4EA)),
            Par(Color(0xFF7FD9A8), Color(0xFF173226)),
        )
    }

fun paresDoStatus(status: Status): Pares =
    when (status) {
        Status.ATIVA -> Pares(
            Par(Color(0xFF2B5FD9), Color(0xFFE5EDFF)),
            Par(Color(0xFF9DB8FF), Color(0xFF1C2A4D)),
        )
        Status.CONTEMPLADA -> Pares(
            Par(Color(0xFF6A3FE0), Color(0xFFEDE7FF)),
            Par(Color(0xFFC5B3FF), Color(0xFF2E2350)),
        )
        Status.CANCELADA -> Pares(
            Par(Color(0xFF5F6368), Color(0xFFEEEEF0)),
            Par(Color(0xFFC4C7CC), Color(0xFF2E2F33)),
        )
        Status.SUSPENSA -> Pares(
            Par(Color(0xFFC62E2E), Color(0xFFFDE7E7)),
            Par(Color(0xFFFF9F9F), Color(0xFF4A1E1E)),
        )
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
