import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

fun main() {
    assertEquals(null, lerSaldo(""))
    assertEquals(0, lerSaldo("0"))
    assertEquals(86400, lerSaldo("86400"))
    assertFailsWith<IllegalArgumentException> {
        lerSaldo("86.400")
    }
    println("4 casos ok")
}
