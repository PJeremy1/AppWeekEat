package com.example.myapp.presentation.viewmodel

import androidx.lifecycle.ViewModel
import com.example.myapp.domain.model.CartItem
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class CarritoViewModel : ViewModel() {
    private val _items = MutableStateFlow<List<CartItem>>(emptyList())
    val items: StateFlow<List<CartItem>> = _items

    val total: Double get() = _items.value.sumOf { it.price * it.quantity }

    fun addItem(item: CartItem) {
        val current = _items.value.toMutableList()
        val existingIndex = current.indexOfFirst { it.id == item.id }
        if (existingIndex != -1) {
            current[existingIndex] = current[existingIndex].copy(quantity = current[existingIndex].quantity + 1)
            _items.value = current.toList()
        } else {
            _items.value = current + item
        }
    }

    fun removeItem(id: String) {
        _items.value = _items.value.filter { it.id != id }
    }

    fun increaseQuantity(id: String) {
        _items.value = _items.value.map {
            if (it.id == id) it.copy(quantity = it.quantity + 1) else it
        }
    }

    fun decreaseQuantity(id: String) {
        _items.value = _items.value.mapNotNull {
            when {
                it.id != id -> it
                it.quantity <= 1 -> null
                else -> it.copy(quantity = it.quantity - 1)
            }
        }
    }

    fun clear() {
        _items.value = emptyList()
    }
}