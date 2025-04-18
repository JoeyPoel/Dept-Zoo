package com.example.lionkings.data.model

abstract class Item (
    open val title: String,
    open val description: String,
    open val image: String,
    open val animalIds: List<String>? = null
)