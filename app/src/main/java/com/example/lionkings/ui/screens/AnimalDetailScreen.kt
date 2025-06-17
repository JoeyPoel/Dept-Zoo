package com.example.lionkings.ui.screens

import android.graphics.Color.parseColor
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.graphics.toColorInt
import androidx.navigation.NavBackStackEntry
import com.example.lionkings.R
import com.example.lionkings.data.api.util.Resource
import com.example.lionkings.data.model.Animal
import com.example.lionkings.ui.theme.customComposables.DrawableImageOrPlaceholder
import com.example.lionkings.viewmodel.AnimalViewModel

@Composable
fun AnimalDetailScreen(
    backStackEntry: NavBackStackEntry,
    viewModel: AnimalViewModel,
    innerPadding: PaddingValues
) {
    val animalName = backStackEntry.arguments?.getString("animalName") ?: ""

    LaunchedEffect(animalName) {
        if (animalName.isNotBlank()) {
            viewModel.searchAnimalByName(animalName)
        }
    }

    val state by viewModel.searchedAnimalState
    val scrollState = rememberScrollState()

    when (val currentState = state) {
        is Resource.Loading -> {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        }

        is Resource.Error -> {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text(text = currentState.message ?: "Er is een fout opgetreden.")
            }
        }

        is Resource.Empty -> {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text("Geen dier gevonden.")
            }
        }

        is Resource.Success -> {
            val animal = currentState.data ?: return
            val zoneColorHex = animal.habitat.zone.color ?: "#FFE0C0"
            val backgroundColor = parseHexColor(zoneColorHex, 0.15f)

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(backgroundColor)
                        .verticalScroll(scrollState)
                        .padding(horizontal = 24.dp, vertical = 12.dp)
                ) {
                    Box {
                        AnimalImageHeader(animal)
                        AnimalInfoCard(animal)
                    }
                }
            }
        }
    }
}

@Composable
private fun AnimalImageHeader(animal: Animal) {
    DrawableImageOrPlaceholder(
        imageName = animal.imageUrl,
        contentDescription = "Afbeelding van ${animal.name}",
        modifier = Modifier
            .fillMaxWidth()
            .height(300.dp)
            .clip(RoundedCornerShape(16.dp)),
        contentScale = ContentScale.Crop,
    )
}

@Composable
private fun AnimalInfoCard(animal: Animal) {
    val context = LocalContext.current
    val iconResId = context.resources.getIdentifier(
        animal.habitat.zone.name.lowercase().replace(Regex("[^a-z0-9]"), ""),
        "drawable",
        context.packageName
    ).takeIf { it != 0 } ?: R.drawable.map_normal

    Column(
        modifier = Modifier
            .padding(top = 260.dp, start = 16.dp, end = 16.dp, bottom = 16.dp)
            .shadow(4.dp, shape = RoundedCornerShape(16.dp))
            .clip(RoundedCornerShape(16.dp))
            .background(MaterialTheme.colorScheme.surface)
            .border(
                1.dp,
                color = if (isSystemInDarkTheme()) MaterialTheme.colorScheme.primary.copy(alpha = 0.5f) else Color.Transparent,
                shape = RoundedCornerShape(16.dp)
            )
            .padding(24.dp)
    ) {
        Text(
            text = animal.name,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 0.8.sp,
            lineHeight = 30.sp
        )

        Spacer(modifier = Modifier.height(4.dp))

        Row(
            modifier = Modifier
                .background(
                    color = Color(animal.habitat.zone.color!!.toColorInt()),
                    shape = RoundedCornerShape(8.dp)
                )
                .padding(horizontal = 12.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(id = iconResId),
                contentDescription = "Icoon van de zone: ${animal.habitat.zone.name}",
                colorFilter = ColorFilter.tint(Color(animal.habitat.zone.textColor!!.toColorInt())),
                modifier = Modifier.size(18.dp)
            )

            Spacer(modifier = Modifier.width(12.dp))

            Text(
                text = animal.habitat.zone.name,
                style = MaterialTheme.typography.bodyMedium.copy(
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 14.sp,
                    letterSpacing = 1.2.sp,
                    color = Color(animal.habitat.zone.textColor!!.toColorInt()),
                )
            )
        }

        HorizontalDivider(
            color = MaterialTheme.colorScheme.primary.copy(alpha = 0.5f),
            thickness = 1.dp,
            modifier = Modifier.padding(top = 24.dp, bottom = 16.dp)
        )

        InfoTable(animal)

        Spacer(modifier = Modifier.height(22.dp))

        AnimalDescription(animal.name, animal.description)
    }
}

@Composable
fun InfoTable(animal: Animal) {
    Column(
        modifier = Modifier.fillMaxWidth()
    ) {
        InfoRow("Gemiddelde leeftijd", "${animal.age?.min ?: "?"} - ${animal.age?.max ?: "?"} jaar")
        Divider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.4f), thickness = 1.dp)

        InfoRow("Gewicht man", "${animal.weight?.male?.min ?: "?"} - ${animal.weight?.male?.max ?: "?"} kg")
        Divider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.4f), thickness = 1.dp)

        InfoRow("Gewicht vrouw", "${animal.weight?.female?.min ?: "?"} - ${animal.weight?.female?.max ?: "?"} kg")
        Divider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.4f), thickness = 1.dp)

        InfoRow("Rust per dag", "${animal.dailyRestHours?.min ?: "?"} - ${animal.dailyRestHours?.max ?: "?"} uur")
        Divider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.4f), thickness = 1.dp)
    }
}

@Composable
fun InfoRow(label: String, value: String) {
    val configuration = LocalConfiguration.current
    val fontScale = configuration.fontScale

    if (fontScale > 1.2f) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp),
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.bodyMedium.copy(
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp
                )
            )
            Text(
                text = value,
                style = MaterialTheme.typography.bodyMedium.copy(
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium
                )
            )
        }
    } else {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.bodyMedium.copy(
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp
                )
            )
            Text(
                text = value,
                style = MaterialTheme.typography.bodyMedium.copy(
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Medium
                )
            )
        }
    }
}

@Composable
private fun AnimalDescription(name: String, description: String?) {
    val title = when (name.lowercase()) {
        "tijger" -> "De koning van de jungle"
        "leeuw" -> "De heerser van de savanne"
        "olifant" -> "De reus van de wildernis"
        "giraffe" -> "De toren van de savanne"
        else -> "Informatie over de $name"
    }

    Text(
        text = title,
        style = MaterialTheme.typography.bodyLarge,
        fontWeight = FontWeight.Bold,
        textAlign = TextAlign.Start,
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 6.dp)
    )
    Text(
        text = description ?: "Geen beschrijving beschikbaar.",
        style = MaterialTheme.typography.bodyLarge,
        fontSize = 14.sp,
        textAlign = TextAlign.Start
    )
}

fun parseHexColor(hex: String, alpha: Float = 0.5f): Color {
    return try {
        val baseColor = Color(parseColor(hex))
        baseColor.copy(alpha = alpha)
    } catch (e: Exception) {
        Color(0xFFFFCEA0).copy(alpha = alpha)
    }
}
