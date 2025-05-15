package com.example.lionkings.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.lionkings.data.api.util.Resource
import com.example.lionkings.ui.theme.customComposables.SearchBarComponent
import com.example.lionkings.viewmodel.AnimalViewModel

@Composable
fun AnimalsOverviewScreen(
    navController: NavHostController,
    innerPadding: PaddingValues,
    viewModel: AnimalViewModel
) {
    var searchQuery by remember { mutableStateOf("") }
    val focusRequester = remember { FocusRequester() }

    val animalListState = viewModel.animalListState

    // Load animals when this screen is launched
    LaunchedEffect(Unit) {
        viewModel.loadAnimals()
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
            onSearch = {}, // not needed anymore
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
                        .filter { it.name.contains(searchQuery, ignoreCase = true) }
                        .sortedWith(compareBy(
                            { !it.name.startsWith(searchQuery, ignoreCase = true) },
                            { kotlin.math.abs(it.name.length - searchQuery.length) }
                        ))
                }

                if (filteredList.isEmpty()) {
                    Text("No animals found.")
                } else {
                    LazyColumn {
                        items(filteredList) { animal ->
                            Text("${animal.name} - ${animal.habitat.name} (${animal.habitat.zone.name},${animal.habitat.zone.color} )")
                            Spacer(modifier = Modifier.height(8.dp))
                        }
                    }
                }
            }
            is Resource.Empty -> Text("No animals loaded.")
        }
    }
}
