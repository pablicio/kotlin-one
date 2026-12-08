fun main() {
    val v = KotlinVersion.CURRENT
    println("Kotlin $v")
    check(v.major == 2 && v.minor == 4) {
        "a varzea compila na linha 2.4; achei $v"
    }
}
