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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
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
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.myapp.R
import com.example.myapp.domain.model.Address
import com.example.myapp.presentation.navigation.Screen
import com.example.myapp.presentation.ui.components.ActionBar
import com.example.myapp.presentation.viewmodel.PedirViewModel
import org.koin.androidx.compose.koinViewModel


@Preview(showBackground = true)
@Composable
fun PedirPreview() {
    Pedir(rememberNavController())
}
@Composable
fun Pedir(
    navController: NavController,
    pedirViewModel: PedirViewModel = koinViewModel()
) {
    val addresses by pedirViewModel.address.collectAsState()
    val currentRoute = navController.currentBackStackEntryAsState().value?.destination?.route
    Scaffold(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White),
        bottomBar = {
            ActionBar(navController = navController, currentRoute)
        },
        floatingActionButton = {
            Button(
                onClick = {
                    navController.navigate(Screen.AddAddress.route)
                },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4E9D72))
            ) {
                Text("Añadir dirección")
            }
        }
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
                    Text(
                        text = "¡Pedir a domicilio o pedir y recoger!",
                        fontSize = 23.sp,
                        color = Color.DarkGray,
                        fontWeight = FontWeight.Bold,
                    )
                }
                Image(
                    painter = painterResource(id = R.drawable.toldopequenio),
                    contentDescription = "Imagen de ejemplo",
                    modifier = Modifier
                        .fillMaxWidth(),
                    contentScale = ContentScale.FillWidth

                )
            }
            Row (
                modifier = Modifier.padding(15.dp, 0.dp)
            ) {
                Image(
                    painter = painterResource(id = R.drawable.grupo24),
                    contentDescription = "Imagen de ejemplo",
                    modifier = Modifier.fillMaxWidth()
                        .weight(1f),
                    contentScale = ContentScale.FillWidth
                )
            }

            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
            ) {
                items(addresses, key = { it.id }) { addressCard ->
                    AddressCard(address = addressCard, navController = navController, pedirViewModel)
                    Spacer(modifier = Modifier.height(8.dp))
                }
            }
        }
    }
}

@Composable
fun AddressCard(address: Address, navController: NavController, pedirViewModel: PedirViewModel) {
    var expanded by remember { mutableStateOf(false) }
    var showDeleteDialog by remember { mutableStateOf(false) }

    if (showDeleteDialog) {
        AlertDialog(
            onDismissRequest = { showDeleteDialog = false },
            title = { Text(text = "Eliminar dirección ${address.name}") },
            text = { Text("Estás seguro de que deseas eliminar esta dirección: ${address.street}") },
            confirmButton = {
                Button(
                    onClick = {
                        pedirViewModel.deleteAddress(address.id)
                        showDeleteDialog = false
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4E9D72))
                ) {
                    Text("Aceptar")
                }
            },
            dismissButton = {
                Button(
                    onClick = { showDeleteDialog = false },
                    colors = ButtonDefaults.buttonColors(containerColor = Color.DarkGray)
                ) {
                    Text("Cancelar")
                }
            }
        )
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 15.dp)
            .background(Color(0xFFF4F4F4), shape = RoundedCornerShape(10.dp))
            .shadow(elevation = 2.dp, shape = RoundedCornerShape(10.dp))
            .padding(12.dp)
            .clickable { expanded = !expanded }  // ← aquí
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = if (expanded) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                    contentDescription = if (expanded) "Contraer" else "Expandir",
                    tint = Color(0xFF4E9D72),
                    modifier = Modifier.size(24.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = address.name,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.DarkGray
                )
            }

            Row {
                IconButton(onClick = { showDeleteDialog = true }) {
                    Icon(
                        imageVector = Icons.Default.Delete,
                        contentDescription = "Eliminar",
                        tint = Color.Red
                    )
                }
                IconButton(onClick = {
                    navController.navigate(Screen.UpdateAddress.createRoute(address.id))
                }) {
                    Icon(
                        imageVector = Icons.Default.Edit,
                        contentDescription = "Editar",
                        tint = Color(0xFF4E9D72)
                    )
                }
            }
        }

        if (expanded) {
            Spacer(modifier = Modifier.height(10.dp))
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(1.dp)
                    .background(Color(0xFFDDDDDD))
            )
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = address.street,
                fontSize = 14.sp,
                color = Color.DarkGray
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Nº ${address.number}",
                fontSize = 14.sp,
                color = Color.DarkGray
            )
        }
    }
}