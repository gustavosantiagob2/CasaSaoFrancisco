package com.example.casasaofracisco.models.calculator

sealed class CalculatorOperation(val symbol: String) {
    object Add: CalculatorOperation("+")
}