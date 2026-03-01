package com.example.myapp.domain.model

data class Address(
    @DocumentId val id: String = "",
    val direccion: String,
    val usuario: String,
) {
    constructor() : this(direccion = "", usuario = "")
}