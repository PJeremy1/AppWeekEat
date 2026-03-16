package com.example.myapp.presentation.navigation

sealed class Screen (val route: String) {
    data object Login: Screen("login")
    data object Register: Screen("register")
    data object Main: Screen("main")

    data object Cupones: Screen("cupones")

    data object Menu: Screen("menu")

    data object MasMenu: Screen("mas")

    data object Pedir: Screen("pedir")

    data object UpdateAddress: Screen("addresses/{id}") {
        fun createRoute(id: String) = "addresses/$id"
    }
    data object AddAddress: Screen("addAddresses")

    data object DetalleMenu: Screen("detalle/{detalleId}") {
        fun createRoute(detalleId: String) = "detalle/$detalleId"
    }
    data object Carrito: Screen("carrito")
}