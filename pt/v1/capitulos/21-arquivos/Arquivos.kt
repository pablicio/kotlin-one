import java.io.File

fun main() {
    val f = File("assembleia.csv")
    println(f.exists())
    val tudo = f.readText()
    println(tudo.length)
    val partidas = tudo.split("\n")
    println(partidas.size)
    println(partidas[0].length)
    println(partidas.last().isEmpty())
    val linhas = f.readLines()
    println(linhas.size)
    println(linhas[0].length)
    println("0457-A;;CONTEMPLADA".split(";"))
    println("0457-A;;CONTEMPLADA".split(";").size)
    println("0457-A;;".split(";").size)
    println(partidas[0].split(";")[2].length)
    println("[" + partidas[0].split(";")[2] + "]")
    val saida = File("saida")
    saida.mkdirs()
    val carta = File(saida, "0457-A.txt")
    carta.writeText("Cota 0457-A\n")
    carta.appendText("sem saldo informado\n")
    print(carta.readText())
    println(File("nada.csv").exists())
    val n = f.useLines { ls -> ls.count() }
    println(n)
}
