import java.io.File
import java.time.LocalDate

fun main() {
    val f = File("assembleia.csv")
    println(f.name)
    println(f.isFile)
    println(f.length())
    println(Integer.parseInt("86400"))
    println(Math.max(86400, 1200))
    val dia = LocalDate.of(2026, 9, 15)
    println(dia.dayOfWeek)
    println(dia.year)
}
