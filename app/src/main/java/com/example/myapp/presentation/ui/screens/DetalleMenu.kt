package com.example.myapp.presentation.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.myapp.R
import com.example.myapp.domain.model.CartItem
import com.example.myapp.presentation.viewmodel.CarritoViewModel
import org.koin.androidx.compose.koinViewModel

data class MenuPlatos(
    val id: String,
    val name: String,
    val description: String,
    val price: Double,
    val imageRes: Int
)

val menus = listOf(
    MenuPlatos("grupo33", "¡Con Barbacoa!", "Jugosa hamburguesa con salsa barbacoa casera y bacon crujiente", 9.95, R.drawable.grupo33),
    MenuPlatos("grupo34", "¡Con Guacamole!", "Hamburguesa con guacamole fresco, jalapeños y queso fundido", 10.50, R.drawable.grupo34),
    MenuPlatos("grupo35", "¡De Pollo!", "Crujiente hamburguesa de pollo con lechuga fresca y tomate", 8.95, R.drawable.grupo35),
    MenuPlatos("grupo36", "¡Smash!", "Doble smash burger con queso americano y salsa especial", 11.95, R.drawable.grupo36),
    MenuPlatos("grupo37", "Pizzas", "Pizza artesanal con masa fina y ingredientes frescos", 10.95, R.drawable.grupo37),
    MenuPlatos("grupo38", "Sushi", "Selección de piezas de sushi fresco elaborado al momento", 13.95, R.drawable.grupo38),
    MenuPlatos("grupo39", "Wok", "Salteado al wok con verduras frescas y salsa de la casa", 9.50, R.drawable.grupo39),
    MenuPlatos("grupo40", "Pollo Frito", "Crujiente pollo frito al estilo tradicional con especias", 8.50, R.drawable.grupo40),
)

@Composable
fun DetalleMenu(
    detalleId: String,
    navController: NavController,
    carritoViewModel: CarritoViewModel = koinViewModel()
) {
    val menu = menus.find { it.id == detalleId } ?: return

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

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(60.dp)
                    .background(Color(0xFF4E9D72)),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = { navController.popBackStack() }) {
                    Icon(
                        imageVector = Icons.Default.ArrowBack,
                        contentDescription = "Volver",
                        tint = Color.White
                    )
                }
                Text(
                    text = menu.name,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            Column(
                modifier = Modifier
                    .padding(20.dp, 0.dp)
                    .background(Color(0xFFF4F4F4))
                    .shadow(elevation = 2.dp)
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Image(
                    painter = painterResource(id = menu.imageRes),
                    contentDescription = menu.name,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(200.dp),
                    contentScale = ContentScale.Crop
                )

                Text(
                    text = menu.name,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.DarkGray
                )

                Text(
                    text = menu.description,
                    fontSize = 15.sp,
                    color = Color.DarkGray
                )

                Text(
                    text = "${"%.2f".format(menu.price)}€",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF4E9D72)
                )

                Button(
                    onClick = {
                        carritoViewModel.addItem(
                            CartItem(id = menu.id, name = menu.name, price = menu.price, quantity = 1)
                        )
                        navController.popBackStack()
                    },
                    shape = RoundedCornerShape(10),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4E9D72)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Añadir al carrito", color = Color.White, fontSize = 16.sp)
                }
            }
        }
    }
}