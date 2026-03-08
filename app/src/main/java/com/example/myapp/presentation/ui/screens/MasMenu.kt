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
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.myapp.R
import com.example.myapp.presentation.navigation.Screen
import com.example.myapp.presentation.ui.components.ActionBar
import com.example.myapp.presentation.viewmodel.MainScreenViewModel
import com.example.myapp.presentation.viewmodel.MasMenuViewModel
import org.koin.androidx.compose.koinViewModel


@Preview(showBackground = true)
@Composable
fun MasMenuPreview() {
    MasMenu(rememberNavController())
}
@Composable
fun MasMenu(
    navController: NavController, masMenuViewModel: MasMenuViewModel = koinViewModel()
) {
    val currentRoute = navController.currentBackStackEntryAsState().value?.destination?.route
    val textBuscar by masMenuViewModel.textBuscar.collectAsState()
    Scaffold(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White),
        bottomBar = {
            ActionBar(navController = navController, currentRoute)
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
                        .size(130.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.SpaceAround) {
                    Text(
                        text = "Más",
                        fontSize = 32.sp,
                        color = Color.DarkGray,
                        fontWeight = FontWeight.Bold,
                    )
                    OutlinedTextField(
                        modifier = Modifier.fillMaxWidth()
                            .padding(10.dp, 0.dp),
                        shape = RoundedCornerShape(15.dp),
                        value = textBuscar,
                        onValueChange = { masMenuViewModel.buscar(it) },
                        placeholder = { Text("¿Qué busca?") },
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedContainerColor = Color(0xFFE6E6E6),
                            unfocusedContainerColor = Color(0xFFE6E6E6),
                            focusedBorderColor = Color(0xFFE6E6E6),
                            unfocusedBorderColor = Color(0xFFE6E6E6)
                        )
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
            Spacer(modifier = Modifier.height(15.dp))

            Column(
                modifier = Modifier.padding(12.dp, 0.dp)
            ) {
                Column (
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color(0xFFF4F4F4))
                        .shadow(elevation = 2.dp)
                        .padding(15.dp),
                    horizontalAlignment = Alignment.Start,
                    verticalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "Configuración",
                        fontSize = 15.sp,
                        color = Color.DarkGray,
                    )
                    Spacer(modifier = Modifier.height(20.dp))
                    Text(
                        text = "Mi perfil",
                        fontSize = 15.sp,
                        color = Color.DarkGray,
                    )
                    Spacer(modifier = Modifier.height(20.dp))
                    Text(
                        text = "Cerrar sesión",
                        fontSize = 15.sp,
                        color = Color.Red,
                        modifier = Modifier.clickable(
                            onClick =  { navController.navigate(Screen.Login.route) }
                        )
                    )
                }
            }
        }
    }
}