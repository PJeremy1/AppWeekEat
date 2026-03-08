package com.example.myapp.presentation.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.myapp.presentation.navigation.Screen
import com.example.myapp.presentation.viewmodel.AddAddressViewModel


@Composable
fun AddAddress(
    id: String,
    addAddressViewModel: AddAddressViewModel = viewModel(factory = AddAddressViewModel.factory()),
    navController: NavController
) {
    val snackbarHostState = remember { SnackbarHostState() }
    val address by addAddressViewModel.address.collectAsState()
    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
        ) {
            TextField(
                modifier = Modifier.fillMaxWidth(),
                value = address.name,
                onValueChange = { addAddressViewModel.setName(it) },
                label = { Text("Título") }
            )

            Spacer(Modifier.height(8.dp))

            TextField(
                modifier = Modifier.fillMaxWidth(),
                value = address.street,
                onValueChange = { addAddressViewModel.setStreet(it) },
                label = { Text("Nombre de la calle") }
            )

            Spacer(Modifier.height(8.dp))

            TextField(
                modifier = Modifier.fillMaxWidth(),
                value = address.number.toString(),
                onValueChange = {
                    it.toLongOrNull()?.let { number ->
                        addAddressViewModel.setNumber(number)
                    }
                },
                label = { Text("Número") }
            )

            Spacer(Modifier.height(8.dp))

            TextField(
                modifier = Modifier.fillMaxWidth(),
                value = address.city,
                onValueChange = { addAddressViewModel.setCity(it) },
                label = { Text("Ciudad") }
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center
            ) {
                Button(
                    onClick = {
                        navController.popBackStack()
                    }
                ) {
                    Text("Cancelar")
                }
                Spacer(Modifier.width(8.dp))

                Button(
                    onClick = {
                        addAddressViewModel.save(navController, snackbarHostState)
                        navController.navigate(Screen.Pedir.route)
                    }
                ) {
                    Text("Aceptar")
                }
            }
        }
    }
}
