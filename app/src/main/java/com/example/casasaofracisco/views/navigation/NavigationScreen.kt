package com.example.casasaofracisco.views.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.casasaofracisco.models.navigation.RoutScreen
import com.example.casasaofracisco.sampledata.sampleSections
import com.example.casasaofracisco.views.screens.calculate.CalculatorScreen
import com.example.casasaofracisco.views.screens.calculate.ChooseScreen
import com.example.casasaofracisco.views.screens.calculate.PaymentApproach
import com.example.casasaofracisco.views.screens.calculate.TransformPhone
import com.example.casasaofracisco.views.screens.calculate.TypePayment
import com.example.casasaofracisco.views.screens.itens.ItemsScreen
import com.example.casasaofracisco.views.screens.itens.ProductFormScreen

@Composable
fun AppNavGraph(navHostController: NavHostController) {
    NavHost(
        navHostController,
        RoutScreen.chooseScreen.rout
    ) {
        composable(route = RoutScreen.chooseScreen.rout) {
            ChooseScreen(navHostController)
        }
        composable(route = RoutScreen.paymentScreen.rout) {
            CalculatorScreen(navHostController)
        }
        composable(route = RoutScreen.itemsScreen.rout) {
            ItemsScreen(navHostController, sampleSections)
        }
        composable(route = RoutScreen.AddItemScreen.rout) {
            ProductFormScreen()
        }
        composable(
            route = "${RoutScreen.TypePayment.rout}/{valueBuy}",
            arguments = listOf(
                navArgument("valueBuy") {
                    type = NavType.StringType
                }
            )
        ) { backStackEntry ->
            val value = backStackEntry.arguments?.getString("valueBuy") ?: ""
            TypePayment(
                navHostController,
                value
            )
        }
        composable(
            route = "${RoutScreen.TransformScreen.rout}/{value}/{debitAccount}/{creditAccount}",
            arguments = listOf(
                navArgument("value") {
                    type = NavType.StringType
                },
                navArgument("debitAccount") {
                    type = NavType.BoolType
                },
                navArgument("creditAccount") {
                    type = NavType.BoolType
                }
            )
        ) { backStackEntry ->
            val valueBuy = backStackEntry.arguments?.getString("value") ?: "Sem valor"
            val debt = backStackEntry.arguments?.getBoolean("debitAccount") ?: false
            val credit = backStackEntry.arguments?.getBoolean("creditAccount") ?: false
            TransformPhone(
                valueBuy,
                navHostController,
                debt,
                credit
            )
        }
        composable(route = "${RoutScreen.ApproachScreen.rout}/{valueCollection}") {
            val valueCollection = it.arguments?.getString("valueCollection") ?: "0"
            PaymentApproach(valueCollection)
        }
    }
}
