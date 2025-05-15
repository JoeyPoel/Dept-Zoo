package com.example.lionkings.ui.theme.customComposables

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.lionkings.data.model.Animal

@Composable
fun AnimalCard(animal: Animal, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
            .clickable { onClick() },
        elevation = CardDefaults.cardElevation(4.dp),
        shape = RoundedCornerShape(12.dp),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp)
        ) {
            // Animal image
            DrawableImageOrPlaceholder(
                imageName = animal.imageUrl,
                modifier = Modifier
                    .size(64.dp)
                    .clip(RoundedCornerShape(8.dp)),
                contentDescription = "${animal.name} image"
            )

            Spacer(modifier = Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                // Zone label
                Text(
                    text = animal.habitat.zone.name,
                    modifier = Modifier
                        .background(
                            color = try {
                                Color(android.graphics.Color.parseColor(animal.habitat.zone.color))
                            } catch (e: Exception) {
                                MaterialTheme.colorScheme.primary
                            }
                        )
                        .padding(horizontal = 8.dp, vertical = 4.dp),
                    style = MaterialTheme.typography.labelSmall,
                    color = Color.White
                )

                Spacer(modifier = Modifier.height(4.dp))

                // Animal name
                Text(
                    text = animal.name,
                    style = MaterialTheme.typography.titleMedium
                )
            }

            // Arrow icon
            DrawableImageOrPlaceholder(
                imageName = "ic_arrow_right",
                modifier = Modifier
                    .size(24.dp)
                    .align(Alignment.CenterVertically),
                contentDescription = "Arrow icon"
            )
        }
    }
}