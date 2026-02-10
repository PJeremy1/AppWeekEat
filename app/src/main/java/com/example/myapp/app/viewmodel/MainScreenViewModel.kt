package com.example.myapp.app.viewmodel

import androidx.lifecycle.ViewModel
import com.example.myapp.app.ui.model.MainItem
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class MainScreenViewModel : ViewModel() {
    private val _items = MutableStateFlow<List<MainItem>>(
        listOf(
            MainItem(1, "Elemento 1", "Descripción del elemento 1"),
            MainItem(2, "Elemento 2", "Descripción del elemento 2"),
            MainItem(3, "Elemento 3", "Descripción del elemento 3")
        )
    )
    val items: StateFlow<List<MainItem>> = _items

    fun removeItem(id: Int) {
        _items.value = _items.value.filter { it.id != id }
    }
}