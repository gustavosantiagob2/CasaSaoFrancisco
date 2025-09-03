package com.example.casasaofracisco.model.mocks

import com.example.casasaofracisco.model.classes.Product
import java.math.BigDecimal

val sampleCandies = listOf(
    Product(
        id = 1,
        typeProduct = 1,
        name = "Chocolate",
        description = "Chocolate do amor",
        price = BigDecimal("14.99"),
        image = "https://images.pexels.com/photos/2878740/pexels-photo-2878740.jpeg?_gl=1*3aj0tx*_ga*NzkwNDIyMjY1LjE3NTQ3MDM3Mjg.*_ga_8JE65Q40S6*czE3NTQ4NDE4OTUkbzMkZzEkdDE3NTQ4NDE5OTUkajU5JGwwJGgw",
    ),
    Product(
        id = 2,
        typeProduct = 1,
        name = "Sorvete",
        description = "Sorvete do amor",
        price = BigDecimal("10"),
        image = "https://images.pexels.com/photos/1352271/pexels-photo-1352271.jpeg?_gl=1*wic6pw*_ga*NzkwNDIyMjY1LjE3NTQ3MDM3Mjg.*_ga_8JE65Q40S6*czE3NTQ4NDE4OTUkbzMkZzEkdDE3NTQ4NDIwNTQkajYwJGwwJGgw"
    ),
    Product(
        id = 3,
        typeProduct = 1,
        name = "Bolo",
        description = "Bolo do amor",
        price = BigDecimal("17.99"),
        image = "https://images.pexels.com/photos/1120970/pexels-photo-1120970.jpeg?_gl=1*6ucwf9*_ga*NzkwNDIyMjY1LjE3NTQ3MDM3Mjg.*_ga_8JE65Q40S6*czE3NTQ4NDE4OTUkbzMkZzEkdDE3NTQ4NDIxMDYkajgkbDAkaDA."
    )
)

val sampleDrinks = listOf(
    Product(
        id = 4,
        typeProduct = 2,
        name = "Cerveja",
        description = "Desce Redondo",
        price = BigDecimal("14.99"),
        image = "https://images.pexels.com/photos/667986/pexels-photo-667986.jpeg?_gl=1*1ug5klp*_ga*NzkwNDIyMjY1LjE3NTQ3MDM3Mjg.*_ga_8JE65Q40S6*czE3NTQ4NDE4OTUkbzMkZzEkdDE3NTQ4NDIxNzEkajMxJGwwJGgw"
    ),
    Product(
        id = 5,
        typeProduct = 2,
        name = "Refrigerante",
        description = "Refrigerante Tubaina",
        price = BigDecimal("10"),
        image = "https://images.pexels.com/photos/1561147/pexels-photo-1561147.jpeg?_gl=1*10wvrzs*_ga*NzkwNDIyMjY1LjE3NTQ3MDM3Mjg.*_ga_8JE65Q40S6*czE3NTQ4NDE4OTUkbzMkZzEkdDE3NTQ4NDIyNTgkajU5JGwwJGgw"
    ),
    Product(
        id = 6,
        typeProduct = 2,
        name = "Suco",
        description = "Suco Natural",
        price = BigDecimal("17.99"),
        image = "https://images.pexels.com/photos/2479242/pexels-photo-2479242.jpeg?_gl=1*sigz42*_ga*NzkwNDIyMjY1LjE3NTQ3MDM3Mjg.*_ga_8JE65Q40S6*czE3NTQ4NDE4OTUkbzMkZzEkdDE3NTQ4NDI0MDUkajI3JGwwJGgw"
    ),
    Product(
        id = 7,
        typeProduct = 2,
        name = "Água",
        description = "Água",
        price = BigDecimal("17.99"),
        image = "https://images.pexels.com/photos/3500006/pexels-photo-3500006.jpeg?_gl=1*172enlv*_ga*NzkwNDIyMjY1LjE3NTQ3MDM3Mjg.*_ga_8JE65Q40S6*czE3NTQ4NDE4OTUkbzMkZzEkdDE3NTQ4NDI1MDkkajQ1JGwwJGgw"
    )
)

val sampleProducts = listOf(
    Product(
        id = 8,
        typeProduct = 3,
        name = "Hamburguer",
        description = "",
        price = BigDecimal("25.00"),
        image = "https://images.pexels.com/photos/28828556/pexels-photo-28828556.jpeg?_gl=1*bvi0vw*_ga*NzkwNDIyMjY1LjE3NTQ3MDM3Mjg.*_ga_8JE65Q40S6*czE3NTQ3NDkzNjgkbzIkZzAkdDE3NTQ3NDkzNjgkajYwJGwwJGgw",
        onSale = true,
        onPromotion = true,
    ),
    Product(
        id = 9,
        typeProduct = 3,
        name ="Pizza",
        description = "",
        BigDecimal("25.00"),
        image  ="https://images.pexels.com/photos/13214426/pexels-photo-13214426.jpeg?_gl=1*1e5ha5h*_ga*NzkwNDIyMjY1LjE3NTQ3MDM3Mjg.*_ga_8JE65Q40S6*czE3NTQ3NDkzNjgkbzIkZzEkdDE3NTQ3NDk1OTgkajQ1JGwwJGgw",
        onSale = true,
        onPromotion = true,
    ),
    Product(
        id = 10,
        typeProduct = 3,
        name ="Batata Frita",
        description = "",
        BigDecimal("50.00"),
        image = "https://images.pexels.com/photos/18467142/pexels-photo-18467142.jpeg?_gl=1*1dzt9pf*_ga*NzkwNDIyMjY1LjE3NTQ3MDM3Mjg.*_ga_8JE65Q40S6*czE3NTQ3NDkzNjgkbzIkZzEkdDE3NTQ3NDk2ODUkajQzJGwwJGgw",
        onSale = true,
        onPromotion = true,
    ),
    *sampleCandies.toTypedArray(),
    *sampleDrinks.toTypedArray(),
)

val sampleSections = mapOf(
    "Todos os produtos" to sampleProducts,
    "Doces" to sampleCandies,
    "Bebidas" to sampleDrinks,
)