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
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.res.painterResource

@Composable
fun InformationCard(info: Information) {
    val imageRes = when {
        info.title.contains("parkeren", ignoreCase = true) -> R.drawable.car
        info.title.contains("openbaar vervoer", ignoreCase = true) || info.title.contains("tram", ignoreCase = true) -> R.drawable.tram
        info.title.contains("elektrische", ignoreCase = true) || info.title.contains("laad", ignoreCase = true) -> R.drawable.charging
        info.title.contains("metro", ignoreCase = true) || info.title.contains("laad", ignoreCase = true) -> R.drawable.tram
        info.title.contains("bus", ignoreCase = true) || info.title.contains("laad", ignoreCase = true) -> R.drawable.bus
        info.title.contains("hond", ignoreCase = true) || info.title.contains("laad", ignoreCase = true) -> R.drawable.dog
        info.title.contains("eten", ignoreCase = true) || info.title.contains("laad", ignoreCase = true) -> R.drawable.food
        info.title.contains("groep", ignoreCase = true) || info.title.contains("laad", ignoreCase = true) -> R.drawable.people
        info.title.contains("ticket", ignoreCase = true) || info.title.contains("laad", ignoreCase = true) -> R.drawable.ticket
        info.title.contains("zorg", ignoreCase = true) || info.title.contains("laad", ignoreCase = true) -> R.drawable.medical
        info.title.contains("toegankelijk", ignoreCase = true) || info.title.contains("laad", ignoreCase = true) -> R.drawable.wheelchair


        else -> R.drawable.info
    }

    val uriHandler = LocalUriHandler.current

    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
            .clickable { uriHandler.openUri(info.link) }
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(id = imageRes),
                contentDescription = null,
                modifier = Modifier
                    .size(65.dp)
                    .padding(end = 16.dp)
            )

            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = info.title,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = info.description,
                    fontSize = 14.sp,
                    color = Color.DarkGray
                )
            }

            Image(
                painter = painterResource(id = R.drawable.ic_arrow_right), // voeg jouw pijl-afbeelding toe als arrow.png/svg in drawable
                contentDescription = "Meer info",
                modifier = Modifier.size(20.dp)
            )
        }
    }

}
