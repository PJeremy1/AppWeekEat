package com.example.myapp.presentation.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class LoginScreenViewModel: ViewModel() {
    private val _textNombre = MutableStateFlow("")
    val textNombre: StateFlow<String> = _textNombre

    private val _textContra = MutableStateFlow("")
    val textContra: StateFlow<String> = _textContra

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