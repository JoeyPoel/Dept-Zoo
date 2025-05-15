package com.example.lionkings.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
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
            onSearch = {
                viewModel.searchAnimalByName(searchQuery.trim())
            },
            focusRequester = focusRequester
        )

        Spacer(modifier = Modifier.height(16.dp))

        when (val result = viewModel.searchedAnimalState.value) {
            is Resource.Loading -> CircularProgressIndicator()
            is Resource.Error -> Text("Error: ${result.message}", color = MaterialTheme.colorScheme.error)
            is Resource.Success -> {
                val animal = result.data!!
                Text("Name: ${animal.name}")
                Text("Habitat: ${animal.habitat.name}")
                Text("Zone: ${animal.habitat.zone.name}")
                Text("Description: ${animal.description ?: "N/A"}")
                Text("Image URL: ${animal.imageUrl ?: "N/A"}")
                animal.weight?.let {
                    Text("Weight (Female): ${it.female?.min ?: "?"} - ${it.female?.max ?: "?"}")
                    Text("Weight (Male): ${it.male?.min ?: "?"} - ${it.male?.max ?: "?"}")
                }
                Text("Age: ${animal.age?.min ?: "?"} - ${animal.age?.max ?: "?"}")
                Text("Daily Rest: ${animal.dailyRestHours?.min ?: "?"} - ${animal.dailyRestHours?.max ?: "?"}")
            }
            is Resource.Empty -> Text("No animal found.")
        }
    }

    LaunchedEffect(Unit) {
        focusRequester.requestFocus()
    }
}