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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.LockReset
import androidx.compose.material.icons.filled.Mail
import androidx.compose.material.icons.filled.MailOutline
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.PersonPin
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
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
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.myapp.R
import com.example.myapp.presentation.navigation.Screen
import com.example.myapp.presentation.viewmodel.RegisterScreenViewModel
import org.koin.androidx.compose.koinViewModel


@Preview(showBackground = true)
@Composable
fun RegisterPreview() {
    Register(rememberNavController())
}

@Composable
fun Register(
    navController: NavController, registerScreenViewModel: RegisterScreenViewModel = koinViewModel()
) {
    val buttonEnabled by registerScreenViewModel.buttonEnabled.collectAsState()
    val textNombre by registerScreenViewModel.textNombre.collectAsState()
    val textCorreo by registerScreenViewModel.textCorreo.collectAsState()
    val textCorreoR by registerScreenViewModel.textCorreoR.collectAsState()
    val textContra by registerScreenViewModel.textContra.collectAsState()
    val textContraR by registerScreenViewModel.textContraR.collectAsState()
    Scaffold(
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
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row (
                modifier = Modifier
                    .fillMaxWidth()
                    .size(width = 250.dp, height = 75.dp)
                    .background(Color(0xFF4E9D72)),
                horizontalArrangement = Arrangement.SpaceAround
            ) {
                Image(
                    painter = painterResource(id = R.drawable.logoestirado),
                    contentDescription = "Imagen de ejemplo",
                    modifier = Modifier.size(100.dp)
                )
            }
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .size(width = 250.dp, height = 10.dp)
                    .background(Color.LightGray)
            )
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .size(width = 250.dp, height = 15.dp)
                    .background(Color(0xFF4E9D72))
            )
            Spacer(modifier = Modifier.height(20.dp))
            Column(
                modifier = Modifier.padding(12.dp, 0.dp)
            ) {
                Column (
                    modifier = Modifier
                        .background(Color(0xFFF4F4F4))
                        .shadow(elevation = 2.dp)
                        .padding(0.dp, 10.dp, 0.dp, 10.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.SpaceBetween
                ) {
                    Icon(
                        imageVector = Icons.Default.PersonPin,
                        contentDescription = "Icono Login",
                        modifier = Modifier.size(100.dp)
                    )
                    Text(
                        text = "Registrarse",
                        fontSize = 30.sp,
                        color = Color.DarkGray,
                        fontWeight = FontWeight.Bold
                    )

                    OutlinedTextField(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp, 10.dp),
                        shape = RoundedCornerShape(15.dp),
                        value = textNombre,
                        onValueChange = { registerScreenViewModel.setNombre(it) },
                        placeholder = { Text("Ingresa tu nombre") },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Default.Person,
                                contentDescription = "Icono de usuario"
                            )
                        },
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedContainerColor = Color(0xFFE6E6E6),
                            unfocusedContainerColor = Color(0xFFE6E6E6),
                            focusedBorderColor = Color(0xFFE6E6E6),
                            unfocusedBorderColor = Color(0xFFE6E6E6)
                        ),
                    )
                    Box(
                        modifier = Modifier
                            .size(width = 275.dp, height = 8.dp)
                            .background(Color.Gray)
                    )

                    OutlinedTextField(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp, 10.dp),
                        shape = RoundedCornerShape(15.dp),
                        value = textCorreo,
                        onValueChange = { registerScreenViewModel.setCorreo(it) },
                        placeholder = { Text("Escriba una dirección de correo") },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Default.Mail,
                                contentDescription = "Icono de correo"
                            )
                        },
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedContainerColor = Color(0xFFE6E6E6),
                            unfocusedContainerColor = Color(0xFFE6E6E6),
                            focusedBorderColor = Color(0xFFE6E6E6),
                            unfocusedBorderColor = Color(0xFFE6E6E6)
                        )
                    )
                    Box(
                        modifier = Modifier
                            .size(width = 275.dp, height = 8.dp)
                            .background(Color.Gray)
                    )

                    OutlinedTextField(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp, 10.dp),
                        shape = RoundedCornerShape(15.dp),
                        value = textCorreoR,
                        onValueChange = { registerScreenViewModel.setCorreoR(it) },
                        placeholder = { Text("Repita el correo") },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Default.MailOutline,
                                contentDescription = "Icono de repetir correo"
                            )
                        },
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedContainerColor = Color(0xFFE6E6E6),
                            unfocusedContainerColor = Color(0xFFE6E6E6),
                            focusedBorderColor = Color(0xFFE6E6E6),
                            unfocusedBorderColor = Color(0xFFE6E6E6)
                        )
                    )
                    Box(
                        modifier = Modifier
                            .size(width = 275.dp, height = 8.dp)
                            .background(Color.Gray)
                    )

                    var passwordVisible by remember { mutableStateOf(false) }
                    OutlinedTextField(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp, 10.dp),
                        shape = RoundedCornerShape(15.dp),
                        value = textContra,
                        onValueChange = { registerScreenViewModel.setContrasenia(it) },
                        placeholder = { Text("Escriba una contraseña") },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Default.Lock,
                                contentDescription = "Icono de contraseña"
                            )
                        },
                        visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                        trailingIcon = {
                            val image =
                                if (passwordVisible) Icons.Default.Visibility else Icons.Default.VisibilityOff
                            IconButton(onClick = { passwordVisible = !passwordVisible }) {
                                Icon(imageVector = image, contentDescription = null)
                            }
                        },
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedContainerColor = Color(0xFFE6E6E6),
                            unfocusedContainerColor = Color(0xFFE6E6E6),
                            focusedBorderColor = Color(0xFFE6E6E6),
                            unfocusedBorderColor = Color(0xFFE6E6E6)
                        )
                    )
                    Box(
                        modifier = Modifier
                            .size(width = 275.dp, height = 8.dp)
                            .background(Color.Gray)
                    )

                    var passwordVisibleR by remember { mutableStateOf(false) }
                    OutlinedTextField(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp, 10.dp),
                        shape = RoundedCornerShape(15.dp),
                        value = textContraR,
                        onValueChange = { registerScreenViewModel.setContraseniaR(it) },
                        placeholder = { Text("Repita la contraseña") },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Default.LockReset,
                                contentDescription = "Icono de repetir contraseña"
                            )
                        },
                        visualTransformation = if (passwordVisibleR) VisualTransformation.None else PasswordVisualTransformation(),
                        trailingIcon = {
                            val image =
                                if (passwordVisibleR) Icons.Default.Visibility else Icons.Default.VisibilityOff
                            IconButton(onClick = { passwordVisibleR = !passwordVisibleR }) {
                                Icon(imageVector = image, contentDescription = null)
                            }
                        },
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedContainerColor = Color(0xFFE6E6E6),
                            unfocusedContainerColor = Color(0xFFE6E6E6),
                            focusedBorderColor = Color(0xFFE6E6E6),
                            unfocusedBorderColor = Color(0xFFE6E6E6)
                        )
                    )

                    Row() {
                        Button(
                            onClick = { navController.navigate(Screen.Main.route)},
                            enabled = buttonEnabled,
                            shape = RoundedCornerShape(10),
                            colors = ButtonColors(
                                containerColor = Color.DarkGray,
                                contentColor = Color.White,
                                disabledContentColor = Color(0xFFCCCCCC),
                                disabledContainerColor = Color(0xFF999999)
                            ),
                            modifier = Modifier.width(125.dp)
                        ) {
                            Text("Aceptar")
                        }

                        Spacer(modifier = Modifier.width(25.dp))

                        Button(
                            onClick = {navController.navigate(Screen.Login.route)},
                            shape = RoundedCornerShape(10),
                            colors = ButtonColors(
                                containerColor = Color.DarkGray,
                                contentColor = Color.White,
                                disabledContentColor = Color.Gray,
                                disabledContainerColor = Color.Black
                            ),
                            modifier = Modifier.width(125.dp)
                        ) {
                            Text("Volver")
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    Row() {
                        Button(
                            onClick = { registerScreenViewModel.clear() },
                            shape = RoundedCornerShape(10),
                            colors = ButtonColors(
                                containerColor = Color.DarkGray,
                                contentColor = Color.White,
                                disabledContentColor = Color.Gray,
                                disabledContainerColor = Color.Black
                            )
                        ) {
                            Text("Limpiar")
                        }
                    }
                }
            }
        }
    }
}