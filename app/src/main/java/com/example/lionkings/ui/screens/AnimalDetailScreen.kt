package com.example.lionkings.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Divider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import com.example.lionkings.ui.theme.customComposables.DrawableImageOrPlaceholder
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavBackStackEntry
import coil.compose.rememberAsyncImagePainter
import com.example.lionkings.data.api.util.Resource
import com.example.lionkings.data.model.Animal
import com.example.lionkings.viewmodel.AnimalViewModel

@Composable
fun AnimalDetailScreen(
    backStackEntry: NavBackStackEntry,
    viewModel: AnimalViewModel
) {
    val animalName = backStackEntry.arguments?.getString("animalName") ?: ""

    LaunchedEffect(animalName) {
        if (animalName.isNotBlank()) {
            viewModel.searchAnimalByName(animalName)
        }
    }

    val state by viewModel.searchedAnimalState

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

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color(0xFFFFE0C0)) // zachte oranje achtergrond
                    .padding(16.dp)
            ) {
                DrawableImageOrPlaceholder(
                    imageName = animal.imageUrl,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(220.dp)
                        .clip(RoundedCornerShape(16.dp)),
                    contentDescription = "${animal.name} afbeelding"
                )


                Spacer(modifier = Modifier.height(16.dp))

                // Naam en zone
                Text(
                    text = animal.name ?: "",
                    style = MaterialTheme.typography.headlineSmall,
                )

                Text(
                    text = animal.habitat?.zone?.name ?: "",
                    style = MaterialTheme.typography.bodyMedium
                )

                Spacer(modifier = Modifier.height(16.dp))

                // Info tabel
                InfoTable(animal)

                Spacer(modifier = Modifier.height(16.dp))


                Spacer(modifier = Modifier.height(16.dp))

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
                    style = MaterialTheme.typography.titleMedium
                )



                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = animal.description ?: "Geen beschrijving beschikbaar.",
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }
    }
}

@Composable
fun InfoTable(animal: Animal) {
    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .verticalScroll(scrollState)
            .padding(16.dp)
    )
    {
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
            style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold)
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodyMedium
        )
    }
}
