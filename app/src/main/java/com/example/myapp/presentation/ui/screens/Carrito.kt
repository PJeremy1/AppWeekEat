package com.example.myapp.presentation.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.myapp.presentation.viewmodel.CarritoViewModel
import org.koin.androidx.compose.koinViewModel

@Composable
fun Carrito(
    navController: NavController,
    carritoViewModel: CarritoViewModel = koinViewModel()
) {
    val items by carritoViewModel.items.collectAsState()

    Scaffold(
        modifier = Modifier.fillMaxSize().background(Color.White)
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(Color(0xFFFFE2A8)),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Header
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(60.dp)
                    .background(Color(0xFF4E9D72)),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = { navController.popBackStack() }) {
                    Icon(Icons.Default.ArrowBack, contentDescription = "Volver", tint = Color.White)
                }
                Text(
                    text = "Tu carrito",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            }

            Spacer(modifier = Modifier.height(15.dp))

            if (items.isEmpty()) {
                Text(
                    text = "Tu carrito está vacío",
                    fontSize = 16.sp,
                    color = Color.DarkGray,
                    modifier = Modifier.padding(top = 40.dp)
                )
            } else {
                LazyColumn(
                    modifier = Modifier
                        .weight(1f)
                        .padding(horizontal = 15.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(items, key = { it.id }) { item ->
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(Color(0xFFF4F4F4), RoundedCornerShape(10.dp))
                                .shadow(elevation = 2.dp, shape = RoundedCornerShape(10.dp))
                                .padding(12.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = item.name,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 15.sp,
                                    color = Color.DarkGray,
                                    modifier = Modifier.weight(1f)
                                )
                                Text(
                                    text = "${"%.2f".format(item.price * item.quantity)}€",
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFF4E9D72),
                                    fontSize = 15.sp
                                )
                            }
                            Row(
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                IconButton(onClick = { carritoViewModel.decreaseQuantity(item.id) }) {
                                    Icon(Icons.Default.Remove, contentDescription = "Quitar uno", tint = Color.DarkGray)
                                }
                                Text(
                                    text = item.quantity.toString(),
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.DarkGray
                                )
                                IconButton(onClick = { carritoViewModel.increaseQuantity(item.id) }) {
                                    Icon(Icons.Default.Add, contentDescription = "Añadir uno", tint = Color.DarkGray)
                                }
                                Spacer(modifier = Modifier.weight(1f))
                                IconButton(onClick = { carritoViewModel.removeItem(item.id) }) {
                                    Icon(Icons.Default.Delete, contentDescription = "Eliminar", tint = Color.Red)
                                }
                            }
                        }
                    }
                }

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(15.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text("Total", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Color.DarkGray)
                        Text(
                            "${"%.2f".format(carritoViewModel.total)}€",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF4E9D72)
                        )
                    }
                    Spacer(modifier = Modifier.height(10.dp))
                    Button(
                        onClick = { carritoViewModel.clear() },
                        shape = RoundedCornerShape(10),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4E9D72)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Confirmar pedido", color = Color.White, fontSize = 16.sp)
                    }
                }
            }
        }
    }
}