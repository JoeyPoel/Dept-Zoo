package com.example.lionkings.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.lionkings.viewmodel.AnimalViewModel

@Composable
fun AnimalScreen(viewModel: AnimalViewModel) {
    val animals = viewModel.animals
    val isLoading = viewModel.isLoading
    val error = viewModel.errorMessage

    Column(modifier = Modifier
        .fillMaxSize()
        .padding(16.dp)) {

        Button(
            onClick = { viewModel.loadAnimals() },
            enabled = !isLoading
        ) {
            Text(if (isLoading) "Loading..." else "Load Animals")
        }

        Button(
            onClick = { viewModel.addAnimalsToFirestore() },
            enabled = !isLoading
        ) {
            Text(if (isLoading) "Loading..." else "Add Animals")
        }

        Spacer(modifier = Modifier.height(16.dp))

        when {
            isLoading -> {
                CircularProgressIndicator()
            }
            error != null -> {
                Text("Error: $error", color = MaterialTheme.colorScheme.error)
            }
            animals.isEmpty() -> {
                Text("No animals found.")
            }
            else -> {
                LazyColumn {
                    items(animals) { animal ->
                        Text(
                            text = "${animal.name} - ${animal.habitat.name} (${animal.habitat.zone.name})",
                            style = MaterialTheme.typography.bodyLarge
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                    }
                }
            }
        }
    }
}
