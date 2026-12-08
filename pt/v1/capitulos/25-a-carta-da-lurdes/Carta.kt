fun carta(nome: String, c: Cota): String = """
    CONSÓRCIO VALE FUNDO
    Assembleia de 15 de setembro de 2026

    $nome
    Cota ${c.numero}
    Situação: ${situacao(c.status)}
    Saldo: ${frase(c.saldo)}
""".trimIndent()

fun main() {
    val lurdes = Cota("0457-A", 86400, Status.CONTEMPLADA)
    println(carta("Lurdes", lurdes))
}
