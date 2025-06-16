package com.example.lionkings.ui.screens

import android.graphics.Color.parseColor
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
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavBackStackEntry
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
                    AnimalImageHeader(animal)
                    AnimalInfoCard(animal)
                    Spacer(modifier = Modifier.height(16.dp))

                    Text(
                        text = animal.name ?: "",
                        style = MaterialTheme.typography.headlineSmall.copy(
                            fontWeight = FontWeight.Bold,
                        )
                    )

                    Text(
                        text = animal.habitat?.zone?.name ?: "",
                        style = MaterialTheme.typography.bodyMedium.copy(
                            fontWeight = FontWeight.SemiBold,
                            fontSize = 15.sp,
                            letterSpacing = 1.2.sp,
                        )
                    )

                    Spacer(modifier = Modifier.height(20.dp))



                    Spacer(modifier = Modifier.height(20.dp))

                    val title = when (animal.name.lowercase()) {
                        "tijger" -> "De koning van de jungle"
                        "leeuw" -> "De heerser van de savanne"
                        "olifant" -> "De reus van de wildernis"
                        "giraf" -> "De toren van de savanne"
                        "nijlpaard" -> "De krachtpatser van het water"
                        else -> "Informatie over de ${animal.name}"
                    }

                    Text(
                        text = title,
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.Bold,
                            fontSize = 20.sp,
                        )
                    )

                    Spacer(modifier = Modifier.height(15.dp))

                    Text(
                        text = animal.description ?: "Geen beschrijving beschikbaar.",
                        style = MaterialTheme.typography.bodyMedium.copy(
                            fontSize = 18.sp,
                            letterSpacing = 1.5.sp,
                        )
                    )

                    Spacer(modifier = Modifier.height(100.dp))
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

        Text(
            text = animal.habitat.zone.name,
            style = MaterialTheme.typography.bodyMedium.copy(
                fontWeight = FontWeight.SemiBold,
                fontSize = 15.sp,
                letterSpacing = 1.2.sp,
            )
        )

        HorizontalDivider(
            color = MaterialTheme.colorScheme.primary.copy(alpha = 0.5f),
            thickness = 1.dp,
            modifier = Modifier.padding(vertical = 24.dp)
        )

        InfoTable(animal)

        HorizontalDivider(
            color = MaterialTheme.colorScheme.primary.copy(alpha = 0.5f),
            thickness = 1.dp,
            modifier = Modifier.padding(vertical = 24.dp)
        )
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
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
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
                fontSize = 15.sp,
                fontWeight = FontWeight.SemiBold

            )
        )
    }
}

fun parseHexColor(hex: String, alpha: Float = 0.5f): Color {
    return try {
        val baseColor = Color(parseColor(hex))
        baseColor.copy(alpha = alpha)
    } catch (e: Exception) {
        Color(0xFFFFCEA0).copy(alpha = alpha)
    }
}
