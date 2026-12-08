fun main() {
    val doEmail = " 0457-a"
    val daLista = "0457-A"
    println(doEmail == daLista)
    val limpa = doEmail.trim().uppercase()
    println(limpa == daLista)
    println("[$doEmail]")
    println("[$limpa]")
    println(doEmail.equals(daLista, ignoreCase = true))
    println(doEmail.trim().equals(daLista, ignoreCase = true))
}
