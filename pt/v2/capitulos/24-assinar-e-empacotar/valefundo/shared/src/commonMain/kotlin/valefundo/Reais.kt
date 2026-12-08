package valefundo

import kotlin.math.absoluteValue

fun Int.emReais(): String {
    val grupos = toLong().absoluteValue.toString()
        .reversed()
        .chunked(3)
        .joinToString(".")
        .reversed()
    val sinal = if (this < 0) "-" else ""
    return "R$ $sinal$grupos"
}
