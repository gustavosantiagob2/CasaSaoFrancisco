package com.example.casasaofracisco.views.screens.calculate

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.ArrowBackIosNew
import androidx.compose.material.icons.rounded.Cancel
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.casasaofracisco.sampledata.PaymentOptionsSample
import com.example.casasaofracisco.views.components.calculatorComp.CardOptionsPayment
import com.example.casasaofracisco.views.components.TopRow

@Composable
fun TransformPhone(
    valueCollection: String,
    navHostController: NavHostController,
    debt: Boolean ,
    credit: Boolean ,
) {
    Column(modifier = Modifier .padding(horizontal = 8.dp))
    {
        ConstraintLayout{
            val (topHeader, textAndValue, options) = createRefs()

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .constrainAs(topHeader) {
                        top.linkTo(parent.top)
                    }
            ) {
                TopRow(
                    modifier = Modifier
                        .fillMaxWidth(),
                    navHostController = navHostController,
                    "Vender Agora",
                    Icons.Rounded.ArrowBackIosNew,
                    Icons.Rounded.Cancel,
                    onClickIconEnd = {}
                )
            }
            Box(
                modifier = Modifier
                    .constrainAs(textAndValue) {
                        top.linkTo(topHeader.bottom, margin = 50.dp)
                    }
                    .fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {
                Column {
                    Text(
                        text = "Valor da cobrança",
                        fontSize = 20.sp,
                        fontWeight = FontWeight(450)
                    )
                    Spacer(modifier = Modifier.height(18.dp))
                    Text(
                        text = "R$ $valueCollection",
                        fontSize = 28.sp,
                        fontWeight = FontWeight(500)
                    )
                }
            }
            Column(
                modifier = Modifier
                    .constrainAs(options) {
                        top.linkTo(textAndValue.bottom, margin = 30.dp)
                    }
                    .fillMaxWidth()
                    .fillMaxHeight(),
            ) {
                LazyColumn {
                    items(PaymentOptionsSample.createMockList(navHostController,valueCollection)) { transformPayment ->
                        CardOptionsPayment(
                            transformPayment.iconStart,
                            transformPayment.title,
                            transformPayment.description,
                            transformPayment.iconEnd,
                            transformPayment.onclick
                        )
                    }
                }
            }
        }
    }
}


@Preview(showSystemUi = true)
@Composable
private fun TransformPhonePreview() {
    TransformPhone(
        "10,00",
        navHostController = rememberNavController(),
        debt = true,
        credit = false
    )
}