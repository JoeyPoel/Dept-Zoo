package com.example.lionkings.data.model

import java.util.Date

data class Blog(
    var id: String = "",
    val imageUrl: String = "",
    val title: String = "",
    val date: Date = Date(),
    val text: String = ""
)
