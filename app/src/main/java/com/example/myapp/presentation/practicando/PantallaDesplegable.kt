package com.example.myapp.presentation.practicando

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.Card
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.myapp.presentation.navigation.Screen
import com.example.myapp.presentation.viewmodel.MainScreenViewModel


@Composable
fun PantallaDesplegable(
    navController: NavController
) {
    Scaffold(
        topBar = {
            MenuDeAcciones(navController)
        },
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(
                    Color(0xFFFFE2A8)
                ),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            var expanded by remember { mutableStateOf(false) }
            val itemsList = List(5) { "Item #$it" }
            LazyColumn() {
                items(itemsList) { item ->
                    Card(
                        modifier = Modifier
                            .padding(5.dp)
                            .fillMaxWidth(),
                        onClick = {
                            expanded = !expanded
                        }
                    ) {
                        if(expanded) {
                            Column() {
                                Text("texto aleatorio")
                                Text("texto aleatorio")
                                Text("texto aleatorio")
                                Text("texto aleatorio")
                                Text("texto aleatorio")
                                Text("texto aleatorio")
                            }
                        } else {
                            Column() {
                                Text("aleatorio texto")
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
@OptIn(ExperimentalMaterial3Api::class)
fun MenuDeAcciones(navController: NavController) {
    // Estado para controlar la visibilidad del menú
    var expanded2 by remember { mutableStateOf(false) }

    // Barra de herramientas (TopAppBar)
    TopAppBar(
        title = { Text("Menú de acciones") },
        actions = {
            // Botón de menú
            IconButton(onClick = { expanded2 = true }) {
                Icon(
                    imageVector = Icons.Default.Menu,
                    contentDescription = "Menú"
                )
            }

            // Menú desplegable
            DropdownMenu(
                expanded = expanded2,
                onDismissRequest = { expanded2 = false }
            ) {
                DropdownMenuItem(
                    text = { Text("Home") },
                    onClick = {
                        // Acción 1
                        expanded2 = false
                        navController.navigate(Screen.Main.route)
                    }
                )
                DropdownMenuItem(
                    text = {
                        Text("Back")
                    },
                    onClick = {
                        // Acción 2
                        expanded2 = false
                        navController.popBackStack()
                    }
                )
                // Línea divisoria entre elementos
                HorizontalDivider()
                DropdownMenuItem(
                    text = {
                        Text("Other action")
                    },
                    onClick = {
                        // Simplemente cierra el menú desplegable
                        expanded2 = false
                    }
                )
            }
        }
    )
}






































