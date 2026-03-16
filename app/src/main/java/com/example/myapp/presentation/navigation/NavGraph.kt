package com.example.myapp.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.myapp.presentation.ui.screens.AddAddress
import com.example.myapp.presentation.ui.screens.Carrito
import com.example.myapp.presentation.ui.screens.Cupones
import com.example.myapp.presentation.ui.screens.DetalleMenu
import com.example.myapp.presentation.ui.screens.Login
import com.example.myapp.presentation.ui.screens.Main
import com.example.myapp.presentation.ui.screens.MasMenu
import com.example.myapp.presentation.ui.screens.Menu
import com.example.myapp.presentation.ui.screens.Pedir
import com.example.myapp.presentation.ui.screens.Register
import com.example.myapp.presentation.ui.screens.UpdateAddress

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
        composable (Screen.Main.route) {
            Main(navController)
        }
        composable (Screen.Cupones.route) {
            Cupones(navController)
        }
        composable (Screen.Menu.route) {
            Menu(navController)
        }
        composable (Screen.MasMenu.route) {
            MasMenu(navController)
        }
        composable (Screen.Pedir.route) {
            Pedir(navController)
        }
        composable(Screen.AddAddress.route) {
            AddAddress("", navController = navController)
        }
        composable(
            route = Screen.UpdateAddress.route,
            arguments = listOf(navArgument("id") { type = NavType.StringType })
        ) { backStackEntry ->
            backStackEntry.arguments?.getString("id")?.let { id ->
                UpdateAddress(id = id, navController = navController) // ← así
            }
        }
        composable(
            route = Screen.DetalleMenu.route,
            arguments = listOf(navArgument("detalleId") { type = NavType.StringType })
        ) { backStackEntry ->
            backStackEntry.arguments?.getString("detalleId")?.let { detalleId ->
                DetalleMenu(detalleId = detalleId, navController = navController)
            }
        }

        composable(Screen.Carrito.route) {
            Carrito(navController = navController)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun NavGraphPreview() {
    NavGraph()
}