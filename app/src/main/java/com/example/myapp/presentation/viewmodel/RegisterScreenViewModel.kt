package com.example.myapp.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn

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

    val buttonEnabled: StateFlow<Boolean> = combine(
        textNombre, textCorreo, textCorreoR, textContra, textContraR
    ) { nombre, correo, correoR, contra, contraR ->
        nombre.length >= 3 &&
                correo.length >= 3 &&
                correoR.length >= 3 &&
                contra.length >= 3 &&
                contraR.length >= 3
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(), false)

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