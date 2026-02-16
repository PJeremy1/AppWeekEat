package com.example.myapp.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.myapp.presentation.practicando.PantallaDesplegable
import com.example.myapp.presentation.ui.screens.AddItem
import com.example.myapp.presentation.ui.screens.Login
import com.example.myapp.presentation.ui.screens.Main
import com.example.myapp.presentation.ui.screens.Register

@Composable
fun NavGraph(startDestination: String = Screen.Login.route) {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = startDestination) {
        composable (Screen.Login.route) {
            Login(navController)
        }
        composable (Screen.Register.route) {
            Register(navController)
        }
        composable (Screen.AddItem.route) {
            AddItem(navController)
        }
        composable (Screen.Main.route) {
            Main(navController)
        }
        composable (Screen.PantallaDesplegable.route) {
            PantallaDesplegable(navController)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun NavGraphPreview() {
    NavGraph()
}