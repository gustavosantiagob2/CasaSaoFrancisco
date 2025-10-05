package com.example.casasaofracisco

import com.example.casasaofracisco.utils.toBrazilianCurrency
import org.junit.Test
import java.math.BigDecimal


class TestUtils {

    @Test
    fun `test stringFormat two places for decimal`() {
        var number = BigDecimal("").toBrazilianCurrency()
        println(number)
    }

    @Test
    fun testStringBuilder() {

    }
}