fun main() {
    listOf(
        "0457-A;;CONTEMPLADA", "0112-C;0;ATIVA",
        "0790-B; ;ATIVA", "0233-D;86.400;ATIVA",
        "0555-E;100;PENDENTE",
    ).forEach {
        val r = runCatching { lerCota(it) }
        println(r.getOrNull() ?: r.exceptionOrNull())
    }
}
