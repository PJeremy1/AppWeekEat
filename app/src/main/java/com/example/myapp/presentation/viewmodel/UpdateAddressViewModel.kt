package com.example.myapp.presentation.viewmodel

import androidx.compose.material3.SnackbarHostState
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider

import androidx.lifecycle.viewModelScope
import androidx.navigation.NavController
import com.example.myapp.domain.model.Address
import com.example.myapp.domain.repository.AddressRepository
import com.example.myapp.domain.usecase.AddAddressUseCase
import com.example.myapp.domain.usecase.GetAddressUseCase
import com.example.myapp.domain.usecase.UpdateAddressUseCase
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class UpdateAddressViewModel(
    val getAddressUseCase: GetAddressUseCase,
    val addAddressUseCase: AddAddressUseCase
) : ViewModel() {
    companion object {
        fun factory(): ViewModelProvider.Factory {
            return object : ViewModelProvider.Factory {
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    val firestore = FirebaseFirestore.getInstance()
                    val repository = AddressRepository(firestore)
                    @Suppress("UNCHECKED_CAST")
                    return UpdateAddressViewModel(
                        GetAddressUseCase(repository),
                        AddAddressUseCase(repository)
                    ) as T
                }
            }
        }
    }
    private val _address = MutableStateFlow(
        Address("", "", "", 0, "")
    )

    val address: StateFlow<Address> = _address

    fun setId(id: String) {
        viewModelScope.launch {
            getAddressUseCase(id)?.let { address ->
                _address.value = address
            }
        }
    }

    fun setName(name: String) {
        _address.value = _address.value.copy(name = name)
    }

    fun setStreet(street: String) {
        _address.value = _address.value.copy(street = street)
    }

    fun setCity(city: String) {
        _address.value = _address.value.copy(city = city)
    }

    fun setNumber(number: Long) {
        _address.value = _address.value.copy(number = number)
    }

    fun update(navController: NavController, snackbarHostState: SnackbarHostState) {
        viewModelScope.launch {
            if (addAddressUseCase(address.value)) {
                navController.popBackStack()
            } else {
                snackbarHostState.showSnackbar("No ha podido modificar el libro")
            }
        }
    }
}