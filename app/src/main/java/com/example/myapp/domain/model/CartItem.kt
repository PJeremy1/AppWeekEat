package com.example.myapp.domain.model

import com.google.firebase.firestore.DocumentId

data class CartItem(
    @DocumentId val id: String = "",
    val name: String,
    val price: Double,
    val quantity: Int,
)