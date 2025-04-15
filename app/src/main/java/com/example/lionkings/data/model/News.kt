package com.example.lionkings.data.model

import java.util.Date

data class News(
    override val id: Int,
    override val title: String,
    override val description: String,
    override val image: String,
    override val animals: List<Animal>? = null,
    val category: NewsCategory,
    val date: Date
): Item(id, title, description, image, animals)
