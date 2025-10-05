package com.example.casasaofracisco.models.classes

import java.math.BigDecimal

data class Product(
    val id: Int,
    val typeProduct: Int,
    val name: String,
    val description: String,
    val price: BigDecimal,
    val image: String? = null,
    val onSale: Boolean = false,
    val onPromotion: Boolean = false
)
