package valefundo

object Papel {
    const val CONSORCIO = "CONSÓRCIO VALE FUNDO"
    const val DATA = "15 de setembro de 2026"

    fun cabecalho(): String =
        "$CONSORCIO\nAssembleia de $DATA"

    fun rodape(): String =
        "Válida para a assembleia de $DATA."
}
