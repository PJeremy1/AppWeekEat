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
import androidx.lifecycle.ViewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.librarynavigation.presentation.ui.components.LibraryActionsMenu
import com.example.myapp.presentation.viewmodel.AddBookScreenViewModel

@Composable
fun AddAddress(
    navController: NavController,
    addAddressViewModel: AddBookScreenViewModel = ViewModel()
) {
    // Paso 1 del SNACKBAR
    val snackbarHostState = remember { SnackbarHostState() }
    val book by addBookScreenViewModel.book.collectAsState()
    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) },
        topBar = { LibraryActionsMenu("Añadir libro", navController) }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
        ) {
            TextField(
                modifier = Modifier.fillMaxWidth(),
                value = book.isbn.toString(),
                onValueChange = {
                    it.toLongOrNull()?.let { isbn ->
                        addBookScreenViewModel.setIsbn(isbn)
                    }
                },
                label = { Text("ISBN") }
            )

            Spacer(Modifier.height(8.dp))

            TextField(
                modifier = Modifier.fillMaxWidth(),

                value = book.title,
                onValueChange = { addBookScreenViewModel.setTitle(it) },
                label = { Text("Título") }
            )

            Spacer(Modifier.height(8.dp))


            TextField(
                modifier = Modifier.fillMaxWidth(),

                value = book.author,
                onValueChange = { addBookScreenViewModel.setAuthor(it) },
                label = { Text("Autor") }
            )
            Spacer(Modifier.height(8.dp))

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
                        addBookScreenViewModel.save(navController, snackbarHostState)
                    }
                ) {
                    Text("Aceptar")
                }
            }
        }
    }
}


@Preview(showBackground = true)
@Composable
fun AddBookScreenPreview() {
    AddBookScreen(rememberNavController())
}