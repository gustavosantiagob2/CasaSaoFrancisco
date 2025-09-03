package com.example.casasaofracisco

import com.example.casasaofracisco.utils.formatValueToReal
import org.junit.Test


class TestUtils {

    @Test
    fun `test stringFormat two places for decimal`() {
        var number = formatValueToReal("1448842")
        println(number)
    }

    @Test
    fun testStringBuilder() {

    }
}