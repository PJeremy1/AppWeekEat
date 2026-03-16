package com.example.myapp.presentation.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LocationCity
import androidx.compose.material.icons.filled.Numbers
import androidx.compose.material.icons.filled.Streetview
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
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
import com.example.myapp.presentation.navigation.Screen
import com.example.myapp.presentation.viewmodel.UpdateAddressViewModel
import org.koin.androidx.compose.koinViewModel

@Composable
fun UpdateAddress(
    id: String,
    updateAddressViewModel: UpdateAddressViewModel = koinViewModel(),
    navController: NavController
) {
    val snackbarHostState = remember { SnackbarHostState() }
    val address by updateAddressViewModel.address.collectAsState()

    // Carga los datos de la dirección al abrir la pantalla
    LaunchedEffect(id) {
        updateAddressViewModel.setId(id)
    }

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) },
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(Color(0xFFFFE2A8))
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Box(modifier = Modifier.fillMaxWidth()) {
                Column(
                    modifier = Modifier
                        .padding(0.dp, 50.dp, 0.dp, 0.dp)
                        .background(Color(0xFFF4F4F4))
                        .fillMaxWidth()
                        .shadow(elevation = 2.dp)
                        .size(75.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.SpaceAround
                ) {
                    Text(
                        text = "Editar dirección",
                        fontSize = 23.sp,
                        color = Color.DarkGray,
                        fontWeight = FontWeight.Bold,
                    )
                }
                Image(
                    painter = painterResource(id = R.drawable.toldopequenio),
                    contentDescription = "Header",
                    modifier = Modifier.fillMaxWidth(),
                    contentScale = ContentScale.FillWidth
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
                OutlinedTextField(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(15.dp),
                    value = address.name,
                    onValueChange = { updateAddressViewModel.setName(it) },
                    placeholder = { Text("Título") },
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = Color(0xFFE6E6E6),
                        unfocusedContainerColor = Color(0xFFE6E6E6),
                        focusedBorderColor = Color(0xFFE6E6E6),
                        unfocusedBorderColor = Color(0xFFE6E6E6)
                    ),
                    leadingIcon = {
                        Icon(imageVector = Icons.Default.Home, contentDescription = "Título")
                    }
                )

                OutlinedTextField(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(15.dp),
                    value = address.street,
                    onValueChange = { updateAddressViewModel.setStreet(it) },
                    placeholder = { Text("Nombre de la calle") },
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = Color(0xFFE6E6E6),
                        unfocusedContainerColor = Color(0xFFE6E6E6),
                        focusedBorderColor = Color(0xFFE6E6E6),
                        unfocusedBorderColor = Color(0xFFE6E6E6)
                    ),
                    leadingIcon = {
                        Icon(imageVector = Icons.Default.Streetview, contentDescription = "Calle")
                    }
                )

                OutlinedTextField(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(15.dp),
                    value = address.number.toString(),
                    onValueChange = {
                        it.toLongOrNull()?.let { number ->
                            updateAddressViewModel.setNumber(number)
                        }
                    },
                    placeholder = { Text("Número") },
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = Color(0xFFE6E6E6),
                        unfocusedContainerColor = Color(0xFFE6E6E6),
                        focusedBorderColor = Color(0xFFE6E6E6),
                        unfocusedBorderColor = Color(0xFFE6E6E6)
                    ),
                    leadingIcon = {
                        Icon(imageVector = Icons.Default.Numbers, contentDescription = "Número")
                    }
                )

                OutlinedTextField(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(15.dp),
                    value = address.city,
                    onValueChange = { updateAddressViewModel.setCity(it) },
                    placeholder = { Text("Ciudad") },
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = Color(0xFFE6E6E6),
                        unfocusedContainerColor = Color(0xFFE6E6E6),
                        focusedBorderColor = Color(0xFFE6E6E6),
                        unfocusedBorderColor = Color(0xFFE6E6E6)
                    ),
                    leadingIcon = {
                        Icon(imageVector = Icons.Default.LocationCity, contentDescription = "Ciudad")
                    }
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center
                ) {
                    Button(
                        onClick = { navController.popBackStack() },
                        shape = RoundedCornerShape(10),
                        colors = ButtonColors(
                            containerColor = Color.DarkGray,
                            contentColor = Color.White,
                            disabledContentColor = Color.Gray,
                            disabledContainerColor = Color.Black
                        ),
                        modifier = Modifier.width(125.dp)
                    ) {
                        Text("Cancelar")
                    }

                    Spacer(Modifier.width(15.dp))

                    Button(
                        onClick = {
                            updateAddressViewModel.update(navController, snackbarHostState)
                        },
                        shape = RoundedCornerShape(10),
                        colors = ButtonColors(
                            containerColor = Color(0xFF4E9D72),
                            contentColor = Color.White,
                            disabledContentColor = Color.Gray,
                            disabledContainerColor = Color.Black
                        ),
                        modifier = Modifier.width(125.dp)
                    ) {
                        Text("Guardar")
                    }
                }
            }

            Spacer(modifier = Modifier.height(40.dp))
        }
    }
}