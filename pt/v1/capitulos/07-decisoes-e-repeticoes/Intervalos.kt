fun main() {
    for (n in 1..3) print("$n ")
    println()
    for (n in 1 until 3) print("$n ")
    println()
    for (n in 3 downTo 1) print("$n ")
    println()
    for (n in 0..60 step 20) print("$n ")
    println()
    var total = 0
    for (n in 1 until 60) total += 1440
    println(total)
}
