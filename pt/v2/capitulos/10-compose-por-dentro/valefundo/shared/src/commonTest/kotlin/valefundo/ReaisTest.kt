package valefundo

import kotlin.test.Test
import kotlin.test.assertEquals

class ReaisTest {
    @Test
    fun semMilhar() {
        assertEquals("R$ 0", 0.emReais())
        assertEquals("R$ 950", 950.emReais())
    }

    @Test
    fun comMilhar() {
        assertEquals("R$ 1.000", 1000.emReais())
        assertEquals("R$ 86.400", 86400.emReais())
        assertEquals("R$ 1.234.567", 1234567.emReais())
    }

    @Test
    fun negativo() {
        assertEquals("R$ -150.000", (-150000).emReais())
    }
}
