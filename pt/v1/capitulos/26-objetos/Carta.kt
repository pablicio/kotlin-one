fun carta(nome: String, c: Cota): String =
    Papel.cabecalho() + "\n\n" + """
        $nome
        Cota ${c.numero}
        Situação: ${situacao(c.status)}
        Saldo: ${frase(c.saldo)}
    """.trimIndent() + "\n\n" + Papel.rodape()
