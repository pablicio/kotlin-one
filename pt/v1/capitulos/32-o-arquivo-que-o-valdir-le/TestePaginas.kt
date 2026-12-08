import java.io.File
import kotlin.test.assertEquals
import kotlin.test.assertTrue

fun main() {
    val pasta = File("paginas")
    val folhas = pasta.listFiles()!!.toList()
    val nomes = folhas.map { it.name }
    assertEquals(nomes.size, nomes.toSet().size)
    folhas.forEach { f ->
        val t = f.readText()
        assertEquals(1, Regex("Cota ").findAll(t).count())
        assertTrue(t.contains("devolver") ||
            t.contains("não informou"))
    }
    println("${folhas.size} folhas ok")
}
