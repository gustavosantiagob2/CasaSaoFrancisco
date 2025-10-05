package com.example.casasaofracisco.views.screens.calculate

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.ArrowBackIosNew
import androidx.compose.material.icons.rounded.ShoppingCart
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.casasaofracisco.viewModels.calculator.CalculatorViewModel
import com.example.casasaofracisco.views.calculator.Calculator
import com.example.casasaofracisco.views.components.TopRow

@Composable
fun CalculatorScreen(navHostController: NavHostController) {
    val viewModel = viewModel<CalculatorViewModel>()
    val state = viewModel.state
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(top = 10.dp, start = 8.dp, end = 8.dp),
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
        ) {
            TopRow(
                modifier = Modifier,
                navHostController = navHostController,
                title = "Vender Agora",
                Icons.Rounded.ArrowBackIosNew,
                Icons.Rounded.ShoppingCart,
                onClickIconEnd = {}
            )
            Calculator(
                state = state,
                modifier = Modifier,
                onAction = viewModel::onAction,
                navController = navHostController
            )
        }
    }
}

@Preview(apiLevel = 34,showSystemUi = true)
@Composable
private fun PaymentScreenPreview() {
    val navController = rememberNavController()
    CalculatorScreen(navController)
}