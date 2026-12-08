fun main() {
    val cota = "0790-B"
    val saldo = 86400
    val taxa = 1200
    println("Cota $cota: R$ $saldo")
    println("Total: R$ ${saldo + taxa}")
    println("Cota ${cota.substringBefore("-")}")
    println("Custo: \$saldo")
    println("Linha um\nLinha dois")
    println("Ele disse \"nada a devolver\"")
    println("cota\tsaldo")
    println("C:\\varzea")
    println("${cota}s")
}
