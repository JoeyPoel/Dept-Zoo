package com.example.lionkings.data.model

abstract class Item (
    open val id: Int,
    open val title: String,
    open val description: String,
    open val image: String,
    open val animals: List<Animal>? = null
)