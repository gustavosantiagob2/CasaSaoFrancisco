package com.example.casasaofracisco.model.calculator


sealed class CalculatorActions{
    data class Number(val number: Int): CalculatorActions()
    object Back: CalculatorActions()
    data class Operation(val operation: CalculatorOperation): CalculatorActions()
}