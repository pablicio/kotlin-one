fun main() {
    val parcela = 1440
    var total = 0
    for (n in 1..60) {
        total = total + parcela
    }
    println(total)

    for (n in 12..60 step 12) {
        println("parcela $n: R$ ${parcela * n}")
    }

    var pagas = 0
    var pago = 0
    while (pago < 86400 / 2) {
        pagas = pagas + 1
        pago = pago + parcela
    }
    println("$pagas parcelas para chegar a R$ $pago")
}
