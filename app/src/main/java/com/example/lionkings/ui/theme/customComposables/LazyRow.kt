package com.example.lionkings.ui.theme.customComposables

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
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
        itemsIndexed(names) { index, name ->
            val startPadding = if (index == 0) 16.dp else 8.dp
            val endPadding = if (index == names.lastIndex) 16.dp else 8.dp
            Box(
                modifier = Modifier.padding(start = startPadding, end = endPadding)
            ) {
                CardItem(name)
            }
        }
    }
}

