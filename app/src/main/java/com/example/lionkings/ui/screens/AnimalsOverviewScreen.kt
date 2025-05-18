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
    var selectedZoneName by remember { mutableStateOf<String?>(null) }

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
        // Search bar
        SearchBarComponent(
            query = searchQuery,
            onQueryChange = { searchQuery = it },
            onFocus = { focusRequester.requestFocus() },
            onSearch = {},
            focusRequester = focusRequester
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Filter bar
        val zones = (zoneListState.value as? Resource.Success)?.data.orEmpty()
        val zoneNames = zones.map { it.name }

        FilterBar(
            names = zoneNames,
            onSelectionChanged = { selected -> selectedZoneName = selected }
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Animal list with loading & results
        when (val animalResult = animalListState.value) {
            is Resource.Loading -> Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }

            is Resource.Error -> Text("Error: ${animalResult.message}", color = MaterialTheme.colorScheme.error)

            is Resource.Success -> {
                val allAnimals = animalResult.data.orEmpty()
                val query = searchQuery.lowercase()

                val filteredList = allAnimals
                    .filter { animal ->
                        val matchesZone = selectedZoneName == null || animal.habitat.zone.name.equals(selectedZoneName, ignoreCase = true)

                        val name = animal.name.lowercase()
                        val zone = animal.habitat.zone.name.lowercase()

                        val matchesQuery = query.isBlank() ||
                                name.contains(query) ||
                                zone.contains(query) ||
                                levenshtein(name, query) <= 3 ||
                                levenshtein(zone, query) <= 3

                        matchesZone && matchesQuery
                    }
                    .let { list ->
                        if (query.isBlank()) list.sortedBy { it.name.lowercase() }
                        else list.sortedWith(
                            compareBy(
                                { !it.name.lowercase().startsWith(query) }, // prefix matches first
                                { levenshtein(it.name.lowercase(), query) } // then fuzzy
                            )
                        )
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
