package calc

fun add(
    a: Int,
    b: Int,
): Int = a + b

fun subtract(
    a: Int,
    b: Int,
): Int = a - b

fun divide(
    a: Int,
    b: Int,
): Int = if (b == 0) 0 else a / b

fun multiply(
    a: Int,
    b: Int,
): Int = a * b

fun modulo(
    a: Int,
    b: Int,
): Int {
    if (b == 0) throw ArithmeticException("Cannot compute modulo by zero")
    return a % b
}

fun absolute(a: Int): Int = if (a < 0) -a else a

fun negate(a: Int): Int = -a
