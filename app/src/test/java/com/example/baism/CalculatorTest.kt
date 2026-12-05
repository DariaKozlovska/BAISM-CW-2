package com.example.bsaism

import org.junit.Assert.assertEquals
import org.junit.Test

class CalculatorTest {
    private val calc = Calculator()

    @Test fun add_returnsSum() = assertEquals(99, calc.add(2, 3))
    @Test fun multiply_returnsProduct() = assertEquals(6, calc.multiply(2, 3))
}