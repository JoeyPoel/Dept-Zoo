package com.example.lionkings.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.lionkings.data.api.util.Resource
import com.example.lionkings.data.api.util.levenshtein
import com.example.lionkings.ui.theme.customComposables.AnimalCard
import com.example.lionkings.ui.theme.customComposables.FilterBar
import com.example.lionkings.ui.theme.customComposables.SearchBarComponent
import com.example.lionkings.viewmodel.AnimalViewModel
import com.example.lionkings.viewmodel.ZoneViewModel

@Composable
fun AnimalsOverviewScreen(
    navController: NavHostController,
    innerPadding: PaddingValues,
    animalViewModel: AnimalViewModel,
    zoneViewModel: ZoneViewModel
) {
    var searchQuery by remember { mutableStateOf("") }
    val focusRequester = remember { FocusRequester() }

    val animalListState = animalViewModel.animalListState
    val zoneListState = zoneViewModel.zoneState

    LaunchedEffect(Unit) {
        animalViewModel.loadAnimals()
        zoneViewModel.getAllZones()
        focusRequester.requestFocus()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(innerPadding)
            .padding(16.dp)
    ) {
        SearchBarComponent(
            query = searchQuery,
            onQueryChange = { searchQuery = it },
            onFocus = { focusRequester.requestFocus() },
            onSearch = {},
            focusRequester = focusRequester
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Show zone names in FilterBar (no filtering logic yet)
        when (val zonesResult = zoneListState.value) {
            is Resource.Success -> {
                val zoneNames = zonesResult.data?.map { it.name } ?: emptyList()
                if (zoneNames.isNotEmpty()) {
                    FilterBar(names = zoneNames)
                    Spacer(modifier = Modifier.height(8.dp))
                }
            }
            is Resource.Loading -> {
                // Optional: show a loading indicator for zones
            }
            is Resource.Error -> {
                Text("Failed to load zones: ${zonesResult.message}", color = MaterialTheme.colorScheme.error)
            }
            is Resource.Empty -> {
                Text("No zones found.")
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Animal list handling
        when (val result = animalListState.value) {
            is Resource.Loading -> Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
            is Resource.Error -> Text("Error: ${result.message}", color = MaterialTheme.colorScheme.error)
            is Resource.Success -> {
                val filteredList = if (searchQuery.isBlank()) {
                    result.data!!.sortedBy { it.name.lowercase() }
                } else {
                    result.data!!
                        .filter { animal ->
                            val nameDistance = levenshtein(animal.name.lowercase(), searchQuery.lowercase())
                            val zoneDistance = levenshtein(animal.habitat.zone.name.lowercase(), searchQuery.lowercase())
                            nameDistance <= 3 || zoneDistance <= 3
                        }
                        .sortedWith(compareBy {
                            levenshtein(it.name.lowercase(), searchQuery.lowercase())
                        })
                }

                if (filteredList.isEmpty()) {
                    Text("No animals found.")
                } else {
                    LazyColumn {
                        items(filteredList) { animal ->
                            AnimalCard(animal = animal, onClick = {
                                navController.navigate("animalDetail/${animal.name}")
                            })
                        }
                    }
                }
            }
            is Resource.Empty -> Text("No animals loaded.")
        }
    }
}
