package com.example.myapp.presentation.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.myapp.R
import com.example.myapp.presentation.navigation.Screen
import com.example.myapp.presentation.ui.components.ActionBar
import com.example.myapp.presentation.viewmodel.CarritoViewModel
import org.koin.androidx.compose.koinViewModel


@Preview(showBackground = true)
@Composable
fun MenuPreview() {
    Menu(rememberNavController())
}
@Composable
fun Menu(
    navController: NavController,
    carritoViewModel: CarritoViewModel = koinViewModel()
) {
    val carritoItem by carritoViewModel.items.collectAsState()
    val currentRoute = navController.currentBackStackEntryAsState().value?.destination?.route
    Scaffold(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White),
        bottomBar = {
            ActionBar(navController = navController, currentRoute)
        },
        floatingActionButton = {
            BadgedBox(
                badge = {
                    if (carritoItem.isNotEmpty()) {
                        Badge { Text(carritoItem.sumOf { it.quantity }.toString()) }
                    }
                }
            ) {
                FloatingActionButton(
                    onClick = { navController.navigate(Screen.Carrito.route) },
                    containerColor = Color(0xFF4E9D72)
                ) {
                    Icon(Icons.Default.ShoppingCart, contentDescription = "Carrito", tint = Color.White)
                }
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(
                    Color(0xFFFFE2A8)
                )
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Box(
                modifier = Modifier.fillMaxWidth()
            ) {
                Column (
                    modifier = Modifier
                        .padding(0.dp, 50.dp, 0.dp, 0.dp)
                        .background(Color(0xFFF4F4F4))
                        .fillMaxWidth()
                        .shadow(elevation = 2.dp)
                        .size(75.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.SpaceAround) {
                    Row (
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = "Novedades",
                            fontSize = 17.sp,
                            color = Color.DarkGray,
                            fontWeight = FontWeight.Bold,
                        )
                        Spacer(modifier = Modifier.width(17.dp))
                        Text(
                            text = "Menus",
                            fontSize = 17.sp,
                            color = Color.DarkGray,
                            fontWeight = FontWeight.Bold,
                        )
                        Spacer(modifier = Modifier.width(17.dp))
                        Text(
                            text = "Entrantes",
                            fontSize = 17.sp,
                            color = Color.DarkGray,
                            fontWeight = FontWeight.Bold,
                        )
                        Spacer(modifier = Modifier.width(17.dp))
                        Text(
                            text = "Principales",
                            fontSize = 17.sp,
                            color = Color.DarkGray,
                            fontWeight = FontWeight.Bold,
                        )
                    }
                }
                Image(
                    painter = painterResource(id = R.drawable.toldopequenio),
                    contentDescription = "Imagen de ejemplo",
                    modifier = Modifier
                        .fillMaxWidth(),
                    contentScale = ContentScale.FillWidth

                )
            }
            Spacer(modifier = Modifier.height(15.dp))

            Row (
                modifier = Modifier.padding(15.dp, 0.dp)
            ) {
                Image(
                    painter = painterResource(id = R.drawable.grupo33),
                    contentDescription = "Con Barbacoa",
                    modifier = Modifier.fillMaxWidth()
                        .weight(1f)
                        .clickable { navController.navigate(Screen.DetalleMenu.createRoute("grupo33")) },
                    contentScale = ContentScale.FillWidth
                )
                Image(
                    painter = painterResource(id = R.drawable.grupo34),
                    contentDescription = "Con Guacamole",
                    modifier = Modifier.fillMaxWidth()
                        .weight(1f)
                        .clickable { navController.navigate(Screen.DetalleMenu.createRoute("grupo34")) },
                    contentScale = ContentScale.FillWidth
                )
            }
            Spacer(modifier = Modifier.height(15.dp))

            Row (
                modifier = Modifier.padding(15.dp, 0.dp)
            ) {
                Image(
                    painter = painterResource(id = R.drawable.grupo35),
                    contentDescription = "De Pollo",
                    modifier = Modifier.fillMaxWidth()
                        .weight(1f)
                        .clickable { navController.navigate(Screen.DetalleMenu.createRoute("grupo35")) },
                    contentScale = ContentScale.FillWidth
                )
                Image(
                    painter = painterResource(id = R.drawable.grupo36),
                    contentDescription = "Smash",
                    modifier = Modifier.fillMaxWidth()
                        .weight(1f)
                        .clickable { navController.navigate(Screen.DetalleMenu.createRoute("grupo36")) },
                    contentScale = ContentScale.FillWidth
                )
            }
            Spacer(modifier = Modifier.height(15.dp))

            Row (
                modifier = Modifier.padding(15.dp, 0.dp)
            ) {
                Image(
                    painter = painterResource(id = R.drawable.grupo37),
                    contentDescription = "Pizzas",
                    modifier = Modifier.fillMaxWidth()
                        .weight(1f)
                        .clickable { navController.navigate(Screen.DetalleMenu.createRoute("grupo37")) },
                    contentScale = ContentScale.FillWidth
                )
                Image(
                    painter = painterResource(id = R.drawable.grupo38),
                    contentDescription = "Sushi",
                    modifier = Modifier.fillMaxWidth()
                        .weight(1f)
                        .clickable { navController.navigate(Screen.DetalleMenu.createRoute("grupo38")) },
                    contentScale = ContentScale.FillWidth
                )
            }
            Spacer(modifier = Modifier.height(15.dp))

            Row (
                modifier = Modifier.padding(15.dp, 0.dp)
            ) {
                Image(
                    painter = painterResource(id = R.drawable.grupo39),
                    contentDescription = "Wok",
                    modifier = Modifier.fillMaxWidth()
                        .weight(1f)
                        .clickable { navController.navigate(Screen.DetalleMenu.createRoute("grupo39")) },
                    contentScale = ContentScale.FillWidth
                )
                Image(
                    painter = painterResource(id = R.drawable.grupo40),
                    contentDescription = "Pollo Frito",
                    modifier = Modifier.fillMaxWidth()
                        .weight(1f)
                        .clickable { navController.navigate(Screen.DetalleMenu.createRoute("grupo40")) },
                    contentScale = ContentScale.FillWidth
                )
            }
        }
    }
}