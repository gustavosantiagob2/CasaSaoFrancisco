package com.example.casasaofracisco.sampledata

import androidx.navigation.NavHostController
import com.example.casasaofracisco.models.classes.TransformPayment
import com.example.casasaofracisco.models.navigation.RoutScreen
import compose.icons.FontAwesomeIcons
import compose.icons.fontawesomeicons.Solid
import compose.icons.fontawesomeicons.solid.ArrowRight
import compose.icons.fontawesomeicons.solid.Barcode
import compose.icons.fontawesomeicons.solid.Calculator
import compose.icons.fontawesomeicons.solid.CreditCard
import compose.icons.fontawesomeicons.solid.Qrcode

class PaymentOptionsSample {
    companion object {
        fun createMockList(navHostController: NavHostController, valueCollection: String): List<TransformPayment> = listOf(
            TransformPayment(
                FontAwesomeIcons.Solid.CreditCard,
                "Venda por Aproximação",
                "Aceita cartões via aproximação",
                FontAwesomeIcons.Solid.ArrowRight
            ) {
                navHostController.navigate("${RoutScreen.ApproachScreen.rout}/{$valueCollection}")
            },
            TransformPayment(
                FontAwesomeIcons.Solid.Calculator,
                "Configurar maquininha",
                "Escolher maquininha",
                FontAwesomeIcons.Solid.ArrowRight,
                {}
            ),
            TransformPayment(
                FontAwesomeIcons.Solid.Qrcode,
                "Pix QrCode",
                "Pix de QrCode",
                FontAwesomeIcons.Solid.ArrowRight,
                {}
            ),
            TransformPayment(
                FontAwesomeIcons.Solid.Barcode,
                "Código de barras",
                "Escanear o código de barras",
                FontAwesomeIcons.Solid.ArrowRight,
                {}
            ),
        )
    }
}