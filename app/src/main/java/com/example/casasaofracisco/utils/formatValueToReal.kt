package com.example.casasaofracisco.utils

fun formatValueToReal(value: String): String {
    // Filtra apenas os dígitos
    val digits = value.filter { it.isDigit() }
    if (digits.isEmpty()) return "0,00"

    // Converte os dígitos para um valor numérico
    val number = digits.toLong()

    // Trata os dois últimos dígitos como centavos
    val integerPart = number / 100
    val centsPart = number % 100

    // (Opcional) Formata a parte inteira com separadores de milhar
    val formattedInteger = integerPart.toString()
        .reversed()
        .chunked(3)
        .joinToString(".")
        .reversed()

    // Garante que os centavos terão sempre dois dígitos
    val formattedCents = if (centsPart < 10) "0$centsPart" else centsPart.toString()

    return "$formattedInteger,$formattedCents"
}