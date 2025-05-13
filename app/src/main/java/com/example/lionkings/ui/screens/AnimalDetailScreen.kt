package com.example.lionkings.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.navigation.NavBackStackEntry
import coil.compose.rememberAsyncImagePainter
import com.example.lionkings.data.api.util.Resource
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

    Box(modifier = Modifier.fillMaxSize()) {
        when (val currentState = state) {
            is Resource.Loading -> {
                CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
            }
            is Resource.Success -> {
                val animal = currentState.data
                if (animal == null) {
                    Text(
                        text = "Geen diergegevens beschikbaar.",
                        modifier = Modifier.align(Alignment.Center)
                    )
                } else {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(16.dp),
                        verticalArrangement = Arrangement.Top
                    ) {
                        val imagePainter = rememberAsyncImagePainter(model = animal.imageUrl)
                        Image(
                            painter = imagePainter,
                            contentDescription = animal.name ?: "Afbeelding van dier",
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(200.dp),
                            contentScale = ContentScale.Crop
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        Text(text = "Naam: ${animal.name ?: "Onbekend"}")
                        Text(text = "Beschrijving: ${animal.description ?: "Geen beschrijving"}")
                        Text(text = "Zone: ${animal.habitat?.zone?.name ?: "Onbekend"}")
                        Text(text = "Habitat: ${animal.habitat?.name ?: "Onbekend"}")
                        Text(text = "Gewicht (M): ${animal.weight?.male?.min ?: "?"} - ${animal.weight?.male?.max ?: "?"} kg")
                        Text(text = "Gewicht (V): ${animal.weight?.female?.min ?: "?"} - ${animal.weight?.female?.max ?: "?"} kg")
                        Text(text = "Leeftijd: ${animal.age?.min ?: "?"} - ${animal.age?.max ?: "?"} jaar")
                        Text(text = "Rust per dag: ${animal.dailyRestHours?.min ?: "?"} - ${animal.dailyRestHours?.max ?: "?"} uur")
                    }
                }
            }
            is Resource.Error -> {
                Text(
                    text = currentState.message ?: "Er is een fout opgetreden.",
                    modifier = Modifier.align(Alignment.Center)
                )
            }
            is Resource.Empty -> {
                Text(
                    text = "Geen dier gevonden.",
                    modifier = Modifier.align(Alignment.Center)
                )
            }
        }
    }
}
