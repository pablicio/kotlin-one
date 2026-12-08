import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.Locale

fun main() {
    val a = """
        CONSÓRCIO VALE FUNDO
          Cota 0457-A
        Fim
    """.trimIndent()
    println(a)
    println("---")
    val b = """
        |CONSÓRCIO VALE FUNDO
        |  Cota 0457-A
        |Fim
    """.trimMargin()
    println(b)
    println("---")
    val c = """C:\varzea\n"""
    println(c)
    println(c.length)
    val d = """custo: ${'$'}saldo"""
    println(d)
    val brasil = Locale.forLanguageTag("pt-BR")
    val f = DateTimeFormatter.ofPattern("d 'de' MMMM 'de' yyyy", brasil)
    println(LocalDate.of(2026, 9, 15).format(f))
    println(LocalDate.of(2026, 2, 17).format(f))
}
