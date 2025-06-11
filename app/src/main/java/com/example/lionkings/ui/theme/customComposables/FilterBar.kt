package com.example.lionkings.ui.theme.customComposables

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.border
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.ui.draw.clip
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme.colorScheme

/**
 * A filter bar that allows only one filter selection at a time.
 * Selecting an active filter will deselect it.
 *
 * @param names List of filter names.
 * @param onSelectionChanged Callback when a filter is selected or deselected. Passes selected name or null.
 *
 * @author Joey van der Poel
 */
@Composable
fun FilterBar(
    names: List<String>,
    selectedFilter: String? = null,
    isDataLoaded: Boolean = false,
    onSelectionChanged: (String?) -> Unit = {}
) {
    var internalSelected by remember { mutableStateOf<String?>(selectedFilter) }
    val isDarkTheme = isSystemInDarkTheme()

    LazyRow(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
    ) {
        itemsIndexed(names) { index, name ->
            val isControlledExternally = selectedFilter != null || isDataLoaded
            val isSelected = if (isControlledExternally) selectedFilter == name else internalSelected == name
            val isZoneDefault = name == "Zones" &&
                    (selectedFilter == null || selectedFilter == name) &&
                    isDataLoaded

            val startPadding = if (index == 0) 16.dp else 8.dp
            val endPadding = if (index == names.lastIndex) 16.dp else 8.dp

            val backgroundColor = when {
                isZoneDefault -> MaterialTheme.colorScheme.primary
                isSelected -> MaterialTheme.colorScheme.primary
                else -> MaterialTheme.colorScheme.surface
            }

            val textColor = when {
                isZoneDefault -> MaterialTheme.colorScheme.onPrimary
                isSelected -> MaterialTheme.colorScheme.onPrimary
                else -> MaterialTheme.colorScheme.onSurface
            }

            Box(
                modifier = Modifier
                    .padding(start = startPadding, end = endPadding)
                    .clickable {
                        val newSelection = if (isSelected) null else name
                        if (!isControlledExternally) internalSelected = newSelection
                        onSelectionChanged(newSelection)
                    }
            ) {
                Card(
                    colors = CardDefaults.cardColors(containerColor = backgroundColor),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
                    modifier = Modifier
                        .then(
                            if (isDarkTheme) Modifier.border(1.dp, Color.Gray, RoundedCornerShape(8.dp)) else Modifier
                        )
                    .clip(RoundedCornerShape(8.dp))

                ) {
                    Text(
                        text = name,
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                        color = textColor
                    )
                }
            }
        }
    }
}
