fun main() {
    val cota = "0457-A"
    println(cota.substring(0, 4))
    println(cota.substringBefore("-"))
    println(cota.substringAfter("-"))
    println(cota.startsWith("04"))
    println(cota.endsWith("A"))
    println(cota.contains("-"))
    println("".isEmpty())
    println("   ".isEmpty())
    println("   ".isBlank())
    println("457".padStart(4, '0'))
    println("[" + "0457-A".padEnd(10) + "|]")
    println("Várzea".length)
    println("\uD83C\uDFE0".length)
}
