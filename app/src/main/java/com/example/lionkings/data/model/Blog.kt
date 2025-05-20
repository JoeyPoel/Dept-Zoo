package com.example.lionkings.data.model

import java.util.Date

data class Blog(
    val imageUrl: String = "",
    val title: String = "",
    val date: Date = Date(),
    val text: String = ""
)
