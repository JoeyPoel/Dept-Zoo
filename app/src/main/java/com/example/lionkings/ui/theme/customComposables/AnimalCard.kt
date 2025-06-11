package com.example.lionkings.ui.theme.customComposables

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.lionkings.data.model.Animal

/**
 * This composable can be used to show an animal,
 * it shows image, zone with its color and name of the animal.
 *
 * @author Joey van der Poel
 */
@Composable
fun AnimalCard(animal: Animal, onClick: () -> Unit) {
    val isDarkTheme = isSystemInDarkTheme()

    Box {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 4.dp)
                .clickable { onClick() },
            elevation = CardDefaults.cardElevation(4.dp),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surface,
            )
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(12.dp)
            ) {
                DrawableImageOrPlaceholder(
                    imageName = animal.imageUrl,
                    modifier = Modifier
                        .size(64.dp)
                        .clip(RoundedCornerShape(8.dp)),
                    contentDescription = "${animal.name} image"
                )

                Spacer(modifier = Modifier.width(12.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = animal.habitat.zone.name,
                        modifier = Modifier
                            .clip(RoundedCornerShape(6.dp))
                            .background(
                                try {
                                    Color(android.graphics.Color.parseColor(animal.habitat.zone.color))
                                } catch (e: Exception) {
                                    MaterialTheme.colorScheme.primary
                                }
                            )
                            .padding(horizontal = 8.dp, vertical = 4.dp),
                        style = MaterialTheme.typography.labelSmall,
                        color = try {
                            Color(android.graphics.Color.parseColor(animal.habitat.zone.textColor))
                        } catch (e: Exception) {
                            MaterialTheme.colorScheme.onPrimary
                        }
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = animal.name,
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }

                val arrowIconName = if (isDarkTheme) "ic_arrow_right_white" else "ic_arrow_right"

                DrawableImageOrPlaceholder(
                    imageName = arrowIconName,
                    modifier = Modifier
                        .size(24.dp)
                        .align(Alignment.CenterVertically),
                    contentDescription = "Arrow icon"
                )
            }
        }

        if (isDarkTheme) {
            Divider(
                color = MaterialTheme.colorScheme.outline,
                thickness = 1.dp,
                modifier = Modifier.align(Alignment.BottomCenter)
            )
        }
    }
}
