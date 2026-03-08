package com.example.myapp.domain.model

import com.google.firebase.firestore.DocumentId

data class Address (
    @DocumentId val id: String = "",
    val name: String,
    val street: String,
    val number: Long,
    val city: String
) {
    constructor(): this(name = "", street = "", number = 0, city = "")
}