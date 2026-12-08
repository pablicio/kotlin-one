fun main() {
    val v = KotlinVersion.CURRENT
    println("Kotlin $v")
    println(v.isAtLeast(2, 4))
    check(v.major == 2 && v.minor == 5) {
        "a varzea compila na linha 2.5; achei $v"
    }
}
