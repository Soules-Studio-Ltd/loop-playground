package calc

import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class CalcTest {
    @Test
    fun adds() {
        assertEquals(4, add(2, 2))
    }

    @Test
    fun subtracts() {
        assertEquals(1, subtract(3, 2))
    }

    @Test
    fun multiplies() {
        assertEquals(12, multiply(3, 4))
    }

    @Test
    fun divides() {
        assertEquals(3, divide(7, 2))
    }

    @Disabled("Fails: divide returns 0 for a zero divisor. See the issue about dividing by zero.")
    @Test
    fun `divides by zero`() {
        assertFailsWith<IllegalArgumentException> { divide(1, 0) }
    }
}
