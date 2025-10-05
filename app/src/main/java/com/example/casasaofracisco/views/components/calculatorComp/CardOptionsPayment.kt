package com.example.casasaofracisco.views.components.calculatorComp

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import compose.icons.FontAwesomeIcons
import compose.icons.fontawesomeicons.Solid
import compose.icons.fontawesomeicons.solid.ArrowRight
import compose.icons.fontawesomeicons.solid.CreditCard

@Composable
fun CardOptionsPayment(
    iconStart: ImageVector,
    title: String,
    description: String,
    iconEnd: ImageVector,
    onClick: () -> Unit,
) {
    Column(modifier = Modifier.padding(16.dp)) {
        ElevatedCard(
            elevation = CardDefaults.cardElevation(defaultElevation = 5.dp),
            modifier = Modifier
                .size(width = 800.dp, height = 100.dp)
                .clickable { onClick() },
        ) {
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                Image(
                    modifier = Modifier
                        .size(40.dp),
                    imageVector = iconStart,
                    contentDescription = ""
                )
                Spacer(Modifier.weight(1F))
                Column(Modifier, horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        modifier = Modifier,
                        text = title,
                        fontSize = 15.sp,
                        textAlign = TextAlign.Center,
                        fontWeight = FontWeight(700)
                    )
                    Text(
                        modifier = Modifier,
                        text = description,
                        textAlign = TextAlign.Center,
                        fontSize = 15.sp,
                        maxLines = 1
                    )
                }
                Spacer(Modifier.weight(1F))
                Image(
                    modifier = Modifier
                        .size(30.dp),
                    imageVector = iconEnd,
                    contentDescription = iconEnd.name
                )
            }
        }
    }
}

@Preview(showSystemUi = true)
@Composable
private fun CardOptionsPaymentPreview() {
    CardOptionsPayment(
        FontAwesomeIcons.Solid.CreditCard,
        "Venda por Aproximação",
        "Aceita cartões via aproximação",
        FontAwesomeIcons.Solid.ArrowRight,
    ){}
}