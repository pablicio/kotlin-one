import java.util.Locale

fun main() {
    val status = "ativa"
    println(status.uppercase())
    Locale.setDefault(Locale.forLanguageTag("tr-TR"))
    println(status.uppercase())
    println((status as java.lang.String).toUpperCase())
}
