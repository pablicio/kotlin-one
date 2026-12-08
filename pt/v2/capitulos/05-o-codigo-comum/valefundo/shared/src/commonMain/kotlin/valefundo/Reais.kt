package valefundo

fun Int.emReais(): String {
    val grupos = toString()
        .reversed()
        .chunked(3)
        .joinToString(".")
        .reversed()
    return "R$ $grupos"
}
