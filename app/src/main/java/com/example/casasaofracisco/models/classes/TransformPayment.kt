package com.example.casasaofracisco.models.classes

import androidx.compose.ui.graphics.vector.ImageVector

data class TransformPayment(
    val iconStart: ImageVector,
    val title: String,
    val description: String,
    val iconEnd: ImageVector,
    val onclick: () -> Unit
)