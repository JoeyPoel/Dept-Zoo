package com.example.lionkings.ui.theme.customComposables

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun CustomLazyRow(names: List<String>) {
    LazyRow(
        modifier = Modifier
            .padding(0.dp)
            .fillMaxWidth()

    ) {
        items(names) { name ->
            CardItem(name)
        }

    }

}

