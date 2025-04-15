package com.example.lionkings.ui.theme.customComposables

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/**
 * A custom lazy row that displays a list of names.
 *
 * @param names The list of names to be displayed in the lazy row.
 */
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

