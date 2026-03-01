package com.example.myapp.presentation.navigation

sealed class Screen (val route: String) {
    data object Login: Screen("login")
    data object Register: Screen("register")

    data object AddItem: Screen("addItem")

    data object Main: Screen("main")

    data object Cupones: Screen("cupones")

    data object Menu: Screen("menu")

    data object MasMenu: Screen("mas")

    data object Pedir: Screen("pedir")
}