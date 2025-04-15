package com.example.lionkings.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.lionkings.viewmodel.ZoneViewModel

@Composable
fun ZoneScreen(viewModel: ZoneViewModel = viewModel()) {
    var searchQuery by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text("Zone Finder", style = MaterialTheme.typography.headlineMedium)

        Spacer(modifier = Modifier.height(16.dp))

        // Search Section
        OutlinedTextField(
            value = searchQuery,
            onValueChange = { searchQuery = it },
            label = { Text("Search Zone by Name") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Button(onClick = { viewModel.getZoneByName(searchQuery) }) {
                Text("Search")
            }

            Button(onClick = { viewModel.getAllZones() }) {
                Text("Load All")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Loading Spinner
        if (viewModel.isLoading.value) {
            Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        }

        // Error Message
        viewModel.error.value?.let { error ->
            Text(error, color = MaterialTheme.colorScheme.error)
        }

        // Zone List
        LazyColumn {
            items(viewModel.zones.value) { zone ->
                ZoneItem(zone.name, zone.color)
            }
        }
    }
}

@Composable
fun ZoneItem(name: String, color: String?) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Name: $name", style = MaterialTheme.typography.titleMedium)
            Text("Color: $color", style = MaterialTheme.typography.bodyMedium)
        }
    }
}
