package com.example.casasaofracisco.models.classes

import java.math.BigDecimal

data class Billing (
    val billingId : Int,
    val productId : Int,
    val productQuantity : Int,
    val typePayment : String,
    val datePayment : String,
    val totalPrice : BigDecimal,
)