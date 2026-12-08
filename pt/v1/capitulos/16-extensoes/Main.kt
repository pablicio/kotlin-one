fun main() {
    val valor = 86400
    println(valor.emReais())
    println(1200.emReais())
    println(valor)
    listOf(null, 0, 86400).forEach { println(frase(it)) }
}
