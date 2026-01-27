package com.example.myapp.app.navigation

sealed class Screen (val route: String) {
    data object AppAndroid: Screen("home")
    data object Register: Screen("register")
}