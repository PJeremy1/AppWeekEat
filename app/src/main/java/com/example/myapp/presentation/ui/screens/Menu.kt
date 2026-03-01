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
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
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
import com.example.myapp.presentation.ui.components.ActionBar
import com.example.myapp.presentation.viewmodel.MainScreenViewModel


@Preview(showBackground = true)
@Composable
fun MenuPreview() {
    Menu(rememberNavController())
}
@Composable
fun Menu(
    navController: NavController, mainScreenViewModel: MainScreenViewModel = viewModel()
) {
    val currentRoute = navController.currentBackStackEntryAsState().value?.destination?.route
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
                    contentDescription = "Imagen de ejemplo",
                    modifier = Modifier.fillMaxWidth()
                        .weight(1f),
                    contentScale = ContentScale.FillWidth
                )
                Image(
                    painter = painterResource(id = R.drawable.grupo34),
                    contentDescription = "Imagen de ejemplo",
                    modifier = Modifier.fillMaxWidth()
                        .weight(1f),
                    contentScale = ContentScale.FillWidth
                )
            }
            Spacer(modifier = Modifier.height(15.dp))

            Row (
                modifier = Modifier.padding(15.dp, 0.dp)
            ) {
                Image(
                    painter = painterResource(id = R.drawable.grupo35),
                    contentDescription = "Imagen de ejemplo",
                    modifier = Modifier.fillMaxWidth()
                        .weight(1f),
                    contentScale = ContentScale.FillWidth
                )
                Image(
                    painter = painterResource(id = R.drawable.grupo36),
                    contentDescription = "Imagen de ejemplo",
                    modifier = Modifier.fillMaxWidth()
                        .weight(1f),
                    contentScale = ContentScale.FillWidth
                )
            }
            Spacer(modifier = Modifier.height(15.dp))

            Row (
                modifier = Modifier.padding(15.dp, 0.dp)
            ) {
                Image(
                    painter = painterResource(id = R.drawable.grupo37),
                    contentDescription = "Imagen de ejemplo",
                    modifier = Modifier.fillMaxWidth()
                        .weight(1f),
                    contentScale = ContentScale.FillWidth
                )
                Image(
                    painter = painterResource(id = R.drawable.grupo38),
                    contentDescription = "Imagen de ejemplo",
                    modifier = Modifier.fillMaxWidth()
                        .weight(1f),
                    contentScale = ContentScale.FillWidth
                )
            }
            Spacer(modifier = Modifier.height(15.dp))

            Row (
                modifier = Modifier.padding(15.dp, 0.dp)
            ) {
                Image(
                    painter = painterResource(id = R.drawable.grupo39),
                    contentDescription = "Imagen de ejemplo",
                    modifier = Modifier.fillMaxWidth()
                        .weight(1f),
                    contentScale = ContentScale.FillWidth
                )
                Image(
                    painter = painterResource(id = R.drawable.grupo40),
                    contentDescription = "Imagen de ejemplo",
                    modifier = Modifier.fillMaxWidth()
                        .weight(1f),
                    contentScale = ContentScale.FillWidth
                )
            }
        }
    }
}