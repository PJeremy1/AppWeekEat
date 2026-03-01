package com.example.myapp.presentation.viewmodel

import androidx.compose.material3.SnackbarHostState
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.NavController
import com.example.librarynavigation.domain.model.Book
import com.example.librarynavigation.domain.usecase.AddBookUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class AddBookScreenViewModel(val addBookUseCase: AddBookUseCase) : ViewModel() {
    private val _book = MutableStateFlow(
        Book("", 0, "", "")
    )

    val book: StateFlow<Book> = _book

    fun setIsbn(isbn: Long) {
        _book.value = _book.value.copy(isbn = isbn)
    }

    fun setTitle(title: String) {
        _book.value = _book.value.copy(title = title)
    }

    fun setAuthor(author: String) {
        _book.value = _book.value.copy(author = author)
    }

    fun save(navController: NavController, snackbarHostState: SnackbarHostState) {
        viewModelScope.launch {
            if (addBookUseCase(book.value)) {
                navController.popBackStack()
            } else {
                snackbarHostState.showSnackbar("Error al guarar el libro")
            }
        }
    }
}
