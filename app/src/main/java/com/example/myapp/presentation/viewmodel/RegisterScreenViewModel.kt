package com.example.myapp.presentation.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class RegisterScreenViewModel : ViewModel() {

    private val _textNombre = MutableStateFlow("")
    val textNombre: StateFlow<String> = _textNombre

    private val _textContra = MutableStateFlow("")
    val textContra: StateFlow<String> = _textContra

    private val _textContraR = MutableStateFlow("")
    val textContraR: StateFlow<String> = _textContraR

    private val _textCorreo = MutableStateFlow("")
    val textCorreo: StateFlow<String> = _textCorreo

    private val _textCorreoR = MutableStateFlow("")
    val textCorreoR: StateFlow<String> = _textCorreoR


    fun setNombre(textNombre: String) {
        _textNombre.value = textNombre
    }

    fun setContrasenia(textContra: String) {
        _textContra.value = textContra
    }

    fun setContraseniaR(textContraR: String) {
        _textContraR.value = textContraR
    }

    fun setCorreo(textCorreo: String) {
        _textCorreo.value = textCorreo
    }

    fun setCorreoR(textCorreoR: String) {
        _textCorreoR.value = textCorreoR
    }

    fun clear() {
        _textContra.value = ""
        _textNombre.value = ""
        _textContraR.value = ""
        _textCorreo.value = ""
        _textCorreoR.value = ""
    }
}