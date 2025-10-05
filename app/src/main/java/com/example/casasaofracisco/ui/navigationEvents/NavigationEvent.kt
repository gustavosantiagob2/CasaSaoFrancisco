package com.example.casasaofracisco.ui.navigationEvents

sealed class NavigationEvent{

    data class NavigationTo(
        val rout: String,
        val popUpToRoute: String? = null,
        val inclusive: Boolean = false
    ): NavigationEvent()

    data class NavigateWithArg(
        val route: String,
        val arg: String
    ) : NavigationEvent()

    object NavigateBack : NavigationEvent()
}