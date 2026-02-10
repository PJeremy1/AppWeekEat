package com.example.myapp.ui.simulacro

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Preview( showBackground = true)
@Composable
fun LoginScreenPreview() {
    LoginScreen()
}

@Composable
fun LoginScreen() {
    var textNumVuelo by remember { mutableStateOf("") }
    var textOrigen by remember { mutableStateOf("") }
    var textDestino by remember { mutableStateOf("") }
    var textContrasenia by remember { mutableStateOf(0) }
    val radioVuelos = listOf("Regular", "Charter")
    var radioVuelo by remember { mutableStateOf(radioVuelos[0]) }
    var textDescripcion by remember { mutableStateOf("") }
    val buttonEnabled by remember { derivedStateOf {
        textNumVuelo.isNotBlank() && textOrigen.isNotBlank() && textDestino.isNotBlank()
    } }
    Scaffold(
        modifier = Modifier
            .fillMaxSize()
            .padding(15.dp)
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
        ) {
            OutlinedTextField(
                modifier = Modifier.fillMaxWidth(),
                label = { Text ("Número de vuelo") },
                value = textNumVuelo,
                onValueChange = { newText -> textNumVuelo = newText }
            )
            Spacer(modifier = Modifier.height(8.dp))
            Row(
                modifier = Modifier.fillMaxWidth()
            ) {
                OutlinedTextField(
                    modifier = Modifier.weight(1f),
                    label = { Text ("Origen") },
                    value = textOrigen,
                    onValueChange = { newText -> textOrigen = newText}
                )
                Spacer(modifier = Modifier.width(10.dp))
                OutlinedTextField(
                    modifier = Modifier.weight(1f),
                    label = { Text ("Destino") },
                    value = textDestino,
                    onValueChange = { newText -> textDestino = newText}
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(
                modifier = Modifier.fillMaxWidth(),
                label = { Text ("Precio") },
                value = textContrasenia.toString(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                onValueChange = { newText ->
                    textContrasenia = if (newText.isBlank()) 0 else newText.toIntOrNull() ?: textContrasenia
                    //number = if (newText.isBlank()) 0 else newText.toIntOrNull() ?: number
                }
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Tipo de vuelo"
            )
            radioVuelos.forEach { option ->
                Row(verticalAlignment = Alignment.CenterVertically) {
                    RadioButton(
                        selected = (option == radioVuelo),
                        onClick = { radioVuelo = option }
                    )
                    Text(
                        text = option,
                        modifier = Modifier.clickable { radioVuelo = option }
                    )
                }
            }
            Spacer(Modifier.height(8.dp))
            OutlinedTextField(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1F),
                value = textDescripcion,
                onValueChange = { textDescripcion = it },
                label = { Text("Descripción") }
            )
            Spacer(Modifier.height(8.dp))
            Button(
                onClick = {},
                enabled = buttonEnabled,
                modifier = Modifier.align(Alignment.CenterHorizontally)
            ) {
                Text("Aceptar")
            }
        }
    }
}