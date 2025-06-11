package com.example.lionkings.ui.theme.customComposables

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lionkings.R
import com.example.lionkings.data.model.Information
import androidx.compose.foundation.Image
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.Divider
import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.res.painterResource

@Composable
fun InformationCard(info: Information) {
    val imageRes = when {
        info.title.contains("parkeren", ignoreCase = true) ||
                info.title.contains("parkeertarieven", ignoreCase = true)-> R.drawable.car
        info.title.contains("openbaar", ignoreCase = true) ||
                info.title.contains("tram", ignoreCase = true) ||
                info.title.contains("metro", ignoreCase = true)-> R.drawable.tram
        info.title.contains("elektrische", ignoreCase = true) -> R.drawable.charging
        info.title.contains("bus", ignoreCase = true) -> R.drawable.bus
        info.title.contains("hond", ignoreCase = true) -> R.drawable.dog
        info.title.contains("eten", ignoreCase = true) ||
                info.title.contains("eten", ignoreCase = true) -> R.drawable.food
        info.title.contains("groep", ignoreCase = true) ||
                info.title.contains("voor", ignoreCase = true) -> R.drawable.people
        info.title.contains("tickets", ignoreCase = true) ||
                info.title.contains("groote", ignoreCase = true) ||
                info.title.contains("micropia", ignoreCase = true) ||
                info.title.contains("artis", ignoreCase = true)-> R.drawable.ticket
        info.title.contains("zorg", ignoreCase = true) -> R.drawable.medical
        info.title.contains("toegankelijk", ignoreCase = true) ||
                info.title.contains("rolstoel", ignoreCase = true) -> R.drawable.wheelchair

        else -> R.drawable.info
    }

    val uriHandler = LocalUriHandler.current
    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.elevatedCardElevation(defaultElevation = 4.dp),
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
            .clickable { uriHandler.openUri(info.link) }
    ) {
        Box(modifier = Modifier.fillMaxWidth()) {
            Row(
                modifier = Modifier
                    .padding(16.dp)
                    .fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                if (!isSystemInDarkTheme()) {
                    Image(
                        painter = painterResource(id = imageRes),
                        contentDescription = null,
                        modifier = Modifier
                            .size(65.dp)
                            .padding(end = 16.dp)
                    )
                }

                Column(
                    modifier = Modifier.weight(1f)
                ) {
                    Text(
                        text = info.title,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = info.description,
                        fontSize = 14.sp,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }

                val arrowIconName = if (isSystemInDarkTheme()) "ic_arrow_right_white" else "ic_arrow_right"
                DrawableImageOrPlaceholder(
                    imageName = arrowIconName,
                    modifier = Modifier
                        .size(24.dp)
                        .align(Alignment.CenterVertically)
                )
            }

            if (isSystemInDarkTheme()) {
                Divider(
                    color = MaterialTheme.colorScheme.outline,
                    thickness = 1.dp,
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .fillMaxWidth()
                )
            }
        }
    }
}
