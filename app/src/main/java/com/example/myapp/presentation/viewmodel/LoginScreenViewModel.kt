package com.example.myapp.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn

class LoginScreenViewModel: ViewModel() {
    private val _textNombre = MutableStateFlow("")
    val textNombre: StateFlow<String> = _textNombre

    private val _textContra = MutableStateFlow("")
    val textContra: StateFlow<String> = _textContra

    val buttonEnabled: StateFlow<Boolean> = combine(textNombre, textContra) { nombre, contra ->
        nombre.length >= 3 && contra.length >= 3
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(), false)

    fun setNombre(textNombre: String) {
        _textNombre.value = textNombre
    }

    fun setContrasenia(textContra: String) {
        _textContra.value = textContra
    }

    fun clear() {
        _textContra.value = ""
        _textNombre.value = ""
    }
}