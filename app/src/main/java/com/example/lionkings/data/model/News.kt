package com.example.lionkings.data.model

import java.util.Date

data class News(
    override val title: String = "",
    override val description: String = "",
    override val image: String = "",
    override val animalIds: List<String>? = null,
    val category: NewsCategory = NewsCategory.Algemeen,
    val date: Date = Date()
): Item(title, description, image, animalIds)
