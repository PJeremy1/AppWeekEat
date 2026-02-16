package com.example.myapp.presentation.navigation

sealed class Screen (val route: String) {
    data object Login: Screen("login")
    data object Register: Screen("register")

    data object AddItem: Screen("addItem")

    data object Main: Screen("main")

    data object PantallaDesplegable: Screen("pantallaDesplegable")
}