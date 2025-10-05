package com.example.casasaofracisco.models.navigation

sealed class  RoutScreen(
    val rout : String
){
    object chooseScreen    : RoutScreen("chooseScreen")
    object splashScreen    : RoutScreen("splashScreen")
    object homeScreen      : RoutScreen("homeScreen")
    object paymentScreen   : RoutScreen("paymentScreen")
    object itemsScreen     : RoutScreen("itemsScreen")
    object TypePayment     : RoutScreen("typePayment")
    object TransformScreen     : RoutScreen("TransformScreen")
    object ApproachScreen     : RoutScreen("ApproachScreen")
    object AddItemScreen     : RoutScreen("AddItemScreen")
}