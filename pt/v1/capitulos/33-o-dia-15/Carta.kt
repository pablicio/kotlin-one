fun carta(c: Cota): String {
    val sit = situacao(c.status)
        .replaceFirstChar { it.uppercase() }
    return Papel.cabecalho() + "\n\n" + """
        Cota ${c.numero}
        $sit.
        ${frase(c.saldo)}
    """.trimIndent() + "\n\n" + Papel.rodape()
}
