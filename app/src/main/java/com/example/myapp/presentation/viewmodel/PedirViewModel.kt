package com.example.myapp.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.myapp.domain.model.Address
import com.example.myapp.domain.repository.AddressRepository
import com.example.myapp.domain.usecase.DeleteAddressUseCase
import com.example.myapp.domain.usecase.ListAddressUseCase
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class PedirViewModel (
    val listAddressUseCase: ListAddressUseCase,
    val deleteAddressUseCase: DeleteAddressUseCase
) : ViewModel() {
    private val _addresses = listAddressUseCase()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
    val address: StateFlow<List<Address>> = _addresses

    fun deleteAddress(id: String) {
        viewModelScope.launch {
            deleteAddressUseCase(id)
        }
    }
}