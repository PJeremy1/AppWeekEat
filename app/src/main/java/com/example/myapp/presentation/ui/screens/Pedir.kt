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
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHostState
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
import com.example.myapp.presentation.ui.components.ActionBar
import com.example.myapp.presentation.viewmodel.MainScreenViewModel


@Preview(showBackground = true)
@Composable
fun PedirPreview() {
    Pedir(rememberNavController())
}
@Composable
fun Pedir(
    navController: NavController, pedirScreenViewModel: MainScreenViewModel = viewModel()
) {
    val snackbarHostState = remember { SnackbarHostState() }
    val address by pedirScreenViewModel.address.collectAsState()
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

            var expanded by remember { mutableStateOf(false) }
            var showDeleteDialog by remember { mutableStateOf(false) }
            // Mostrar AlertDialog
            if (showDeleteDialog) {
                AlertDialog(
                    onDismissRequest = { showDeleteDialog = false },
                    title = { Text(text = "Eliminar libro ${book.title}") },
                    text = { Text("Se va a eliminar el libro  ${book.isbn}.") },
                    confirmButton = {
                        Button(onClick = {
                            pedirScreenViewModel.deleteBook(book.id)
                            showDeleteDialog = false
                        }) {
                            Text("Aceptar")
                        }
                    },
                    dismissButton = {
                        Button(onClick = { showDeleteDialog = false }) {
                            Text("Cancelar")
                        }
                    }
                )
            }
            Card(
                modifier = Modifier
                    .fillMaxWidth(),
                onClick = {
                    expanded = !expanded
                }
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    if (expanded) {

                        Icon(
                            imageVector = Icons.Default.ExpandLess,
                            contentDescription = "Contraer",
                            modifier = Modifier.align(Alignment.Top)
                        )

                        Column {
                            Text(book.title)
                            Spacer(modifier = Modifier.height(4.dp))
                            Text("ISBN: ${book.isbn}")
                            Spacer(modifier = Modifier.height(4.dp))
                            Text("Autor: ${book.author}")
                        }
                        Spacer(modifier = Modifier.width(8.dp))
                        Column(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalAlignment = Alignment.End,
                            verticalArrangement = Arrangement.SpaceEvenly
                        ) {
                            IconButton(
                                onClick = { showDeleteDialog = true }
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Delete,
                                    contentDescription = "Libro"
                                )
                            }


                            IconButton(
                                onClick = {
                                    navController.navigate(Screen.UpdateBook.createRoute(book.id))
                                }
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Edit,
                                    contentDescription = "Libro"
                                )
                            }

                        }


                    } else {
                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        )
                        {
                            Icon(
                                imageVector = Icons.Default.ExpandMore,
                                contentDescription = "Expandir"
                            )
                            Text(book.title)
                        }
                    }
                }
            }
        }
    }
}