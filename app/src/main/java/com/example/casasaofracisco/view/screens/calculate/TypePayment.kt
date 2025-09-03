package com.example.casasaofracisco.view.screens.calculate

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.ArrowBackIosNew
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.casasaofracisco.model.navigation.RoutScreen
import com.example.casasaofracisco.view.components.TopRow
import com.example.casasaofracisco.view.components.button.ButtonDefault

@Composable
fun TypePayment(
    navHostController: NavHostController,
    valuePayment: String,
) {

    var value by remember { mutableStateOf(valuePayment) }
    var debitAccount by remember { mutableStateOf(true) }
    var creditAccount by remember { mutableStateOf(true) }

    ConstraintLayout(
        modifier = Modifier
            .fillMaxSize()
            .padding(start = 15.dp, end = 15.dp)
    ) {
        val (topTitle, type, debt, tax, limit) = createRefs()
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .constrainAs(ref = topTitle) {
                    top.linkTo(parent.top)
                    start.linkTo(parent.start)
                    end.linkTo(parent.end)
                }
        ) {
            TopRow(
                Modifier,
                navHostController,
                "Tipo de pagamento",
                Icons.Rounded.ArrowBackIosNew,
                null,
                onClickIconEnd = {}
            )
        }
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .constrainAs(ref = type) {
                    top.linkTo(topTitle.bottom, margin = 50.dp)
                }
                .padding(start = 50.dp, end = 50.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            ButtonDefault(
                modifier = Modifier,
                "Crédito",
                null,
                oncClick = {
                    debitAccount = false
                    navHostController.navigate(
                        "${RoutScreen.TransformScreen.rout}/${value}/${debitAccount}/${creditAccount}"
                    )
                }
            )
            Spacer(Modifier.height(30.dp))
            ButtonDefault(
                modifier = Modifier,
                "Débito",
                null,
                oncClick = {
                    creditAccount = false
                    navHostController.navigate(
                        "${RoutScreen.TransformScreen.rout}/${value}/${debitAccount}/${creditAccount}"
                    )
                }
            )
        }
        Row(
            modifier = Modifier
                .constrainAs(debt) {
                    top.linkTo(type.bottom, margin = 80.dp)
                },
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = "Valor da cobrança:"
            )
            Spacer(modifier = Modifier .weight(1f))
            OutlinedTextField(
                modifier = Modifier
                    .width(200.dp),
                value = "R$ $value",
                onValueChange = {
                    value = it
                },
            )
        }
        Row(
            modifier = Modifier
                .constrainAs(tax) {
                    top.linkTo(debt.bottom, margin = 30.dp)
                },
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(text = "Parcelas ️")
            Spacer(modifier = Modifier .weight(1f))
            Text(text = "Valor da cobrança")
        }
        Row(
            modifier = Modifier
                .constrainAs(limit) {
                    top.linkTo(tax.bottom, margin = 30.dp)
                },
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(text = "Prazo de recebimento ️")
            Spacer(modifier = Modifier .weight(1f))
            Text(text = "1 dia útil")
            Spacer(modifier = Modifier .width(8.dp))
            Icon(
                imageVector = Icons.Rounded.Info,
                contentDescription = "icon info"
            )
        }
    }
}

@Preview(showSystemUi = true)
@Composable
fun TypePaymentPreview() {
    TypePayment(
        navHostController = rememberNavController(),
        valuePayment = "Dinheiro"
    )
}