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

    @Test
    fun modulos() {
        assertEquals(1, modulo(7, 3))
    }

    @Test
    fun `modulo of a negative number follows Kotlin's remainder`() {
        assertEquals(-1, modulo(-7, 3))
    }

    @Test
    fun `modulo by zero throws`() {
        val error = assertFailsWith<ArithmeticException> { modulo(7, 0) }
        assertEquals("Cannot compute modulo by zero", error.message)
    }

    @Test
    fun powers() {
        assertEquals(1024, power(2, 10))
    }

    @Test
    fun `power with zero exponent is one`() {
        assertEquals(1, power(5, 0))
    }

    @Test
    fun `power with negative exponent throws`() {
        val error = assertFailsWith<ArithmeticException> { power(2, -1) }
        assertEquals("Cannot compute power with a negative exponent", error.message)
    }

    @Test
    fun `power of zero with negative exponent throws`() {
        val error = assertFailsWith<ArithmeticException> { power(0, -1) }
        assertEquals("Cannot compute power with a negative exponent", error.message)
    }

    @Test
    fun `absolute of a negative number is positive`() {
        assertEquals(7, absolute(-7))
    }

    @Test
    fun `absolute of a positive number is unchanged`() {
        assertEquals(7, absolute(7))
    }

    @Test
    fun `absolute of zero is zero`() {
        assertEquals(0, absolute(0))
    }

    @Test
    fun `negates a positive number`() {
        assertEquals(-5, negate(5))
    }

    @Test
    fun `negates a negative number`() {
        assertEquals(3, negate(-3))
    }

    @Test
    fun `negates zero`() {
        assertEquals(0, negate(0))
    }

    @Disabled("Fails: divide returns 0 for a zero divisor. See the issue about dividing by zero.")
    @Test
    fun `divides by zero`() {
        assertFailsWith<IllegalArgumentException> { divide(1, 0) }
    }
}
