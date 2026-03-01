package com.example.myapp.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.librarynavigation.domain.model.Book
import com.example.librarynavigation.domain.usecase.DeleteBookUseCase
import com.example.librarynavigation.domain.usecase.ListBooksUseCase
import com.example.myapp.domain.model.Address
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class PedirViewModel : ViewModel() {
    val listBooksUseCase: ListBooksUseCase
    val deleteBooksUseCase: DeleteBookUseCase
    private val _address = listBooksUseCase()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val address: StateFlow<List<Address>> = _address

    fun deleteBook(id: String) {
        viewModelScope.launch {
            deleteBooksUseCase(id)
        }
    }
}