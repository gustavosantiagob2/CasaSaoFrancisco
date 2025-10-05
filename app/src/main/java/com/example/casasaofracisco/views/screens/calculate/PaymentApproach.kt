package com.example.casasaofracisco.views.screens.calculate

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Cancel
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.compose.rememberNavController
import com.example.casasaofracisco.models.nfc.NfcBroadcastReceiver
import com.example.casasaofracisco.views.components.TopRow
import compose.icons.FontAwesomeIcons
import compose.icons.fontawesomeicons.Solid
import compose.icons.fontawesomeicons.solid.CreditCard

@Composable
fun PaymentApproach(totallyAccount: String) {
    val navController = rememberNavController()
    Column(
        modifier = Modifier
            //.background(Brush.horizontalGradient(listOf(brownLogoLight, brownLogoLight)))
            .fillMaxHeight()
    ) {
        TopRow(
            modifier = Modifier
                .align(Alignment.Start),
            navHostController = navController,
            "Pagamento",
            null,
            Icons.Rounded.Cancel,
            onClickIconEnd = { navController.popBackStack() }
        )
        Spacer(modifier = Modifier.height(100.dp))
        Column(
            modifier = Modifier
                .fillMaxWidth()
        ) {
            Icon(
                modifier = Modifier
                    .height(300.dp)
                    .width(300.dp)
                    .align(Alignment.CenterHorizontally),
                imageVector = FontAwesomeIcons.Solid.CreditCard,
                contentDescription = null,
                tint = Color.Black
            )
            Spacer(modifier = Modifier.height(30.dp))
            Greeting()
            Spacer(modifier = Modifier.height(60.dp))
            Text(
                modifier = Modifier
                    .fillMaxWidth(),
                text = "Aproxime o cartão para realizar o pagamento",
                fontSize = 20.sp,
                fontWeight = FontWeight(500),
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(60.dp))
            Text(
                modifier = Modifier
                    .fillMaxWidth(),
                text = "R$ $totallyAccount",
                fontSize = 28.sp,
                fontWeight = FontWeight(500),
                textAlign = TextAlign.Center

            )
        }
    }
}

@OptIn(ExperimentalStdlibApi::class)
@Composable
fun Greeting(modifier: Modifier = Modifier) {

    var nfcCardId by remember {
        mutableStateOf("")
    }

    Text(text = "Read Card : $nfcCardId", modifier = modifier)

    NfcBroadcastReceiver { tag ->
        nfcCardId = tag.id.toString()
    }
}

@Preview(showSystemUi = true)
@Composable
private fun PaymentApproachPreview() {
    PaymentApproach(
        totallyAccount = "1000.00"
    )
}
