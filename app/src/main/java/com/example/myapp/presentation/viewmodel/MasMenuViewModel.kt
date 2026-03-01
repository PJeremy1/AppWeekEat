package com.example.myapp.presentation.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class MasMenuViewModel: ViewModel() {
    private val _textBuscar = MutableStateFlow("")
    val textBuscar: StateFlow<String> = _textBuscar

    fun buscar(textBuscar: String) {
        _textBuscar.value = textBuscar
    }
}