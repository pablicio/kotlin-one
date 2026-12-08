import java.util.Locale

val brasil: Locale = Locale.forLanguageTag("pt-BR")

fun Int.emReais(): String =
    "R$ " + "%,d".format(brasil, this)
