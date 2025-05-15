package com.example.lionkings.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.lionkings.data.api.util.Resource
import com.example.lionkings.ui.theme.customComposables.AnimalCard
import com.example.lionkings.ui.theme.customComposables.SearchBarComponent
import com.example.lionkings.viewmodel.AnimalViewModel

@Composable
fun AnimalsOverviewScreen(
    navController: NavHostController,
    innerPadding: PaddingValues,
    animalViewModel: AnimalViewModel
) {
    var searchQuery by remember { mutableStateOf("") }
    val focusRequester = remember { FocusRequester() }

    val animalListState = animalViewModel.animalListState

    LaunchedEffect(Unit) {
        animalViewModel.loadAnimals()
        focusRequester.requestFocus()
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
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

        Spacer(modifier = Modifier.height(16.dp))

        when (val result = animalListState.value) {
            is Resource.Loading -> CircularProgressIndicator()
            is Resource.Error -> Text("Error: ${result.message}", color = MaterialTheme.colorScheme.error)
            is Resource.Success -> {
                val filteredList = if (searchQuery.isBlank()) {
                    result.data!!.sortedBy { it.name.lowercase() }
                } else {
                    result.data!!
                        .filter { animal ->
                            animal.name.contains(searchQuery, ignoreCase = true) ||
                                    animal.habitat.zone.name.contains(searchQuery, ignoreCase = true)
                        }
                        .sortedWith(
                            compareBy(
                                // Prioriteer alleen op diernaam
                                { !it.name.startsWith(searchQuery, ignoreCase = true) },
                                { kotlin.math.abs(it.name.length - searchQuery.length) }
                            )
                        )
                }

                if (filteredList.isEmpty()) {
                    Text("No animals found.")
                } else {
                    LazyColumn {
                        items(filteredList) { animal ->
                            AnimalCard(animal = animal, onClick = {
                                // navController.navigate("animalDetail/${animal.id}")
                            })
                        }
                    }
                }
            }
            is Resource.Empty -> Text("No animals loaded.")
        }
    }
}
