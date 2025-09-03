package com.example.casasaofracisco.model.calculator

sealed class CalculatorOperation(val symbol: String) {
    object Add: CalculatorOperation("+")
}