package com.example.casasaofracisco.models.calculator

data class CalculatorState (
    val number1 : String = "0",
    val number2 : String = "0",
    val operation: CalculatorOperation? = null
)