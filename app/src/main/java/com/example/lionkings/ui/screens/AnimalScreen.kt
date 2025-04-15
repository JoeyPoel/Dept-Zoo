import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp
import com.example.lionkings.viewmodel.AnimalViewModel

@Composable
fun AnimalScreen(viewModel: AnimalViewModel) {
    var searchQuery by remember { mutableStateOf(TextFieldValue("")) }
    val searchedAnimal = viewModel.searchedAnimal
    val animals = viewModel.animals
    val isLoading = viewModel.isLoading
    val error = viewModel.errorMessage

    Column(modifier = Modifier
        .fillMaxSize()
        .padding(16.dp)) {

        // Search Box
        OutlinedTextField(
            value = searchQuery,
            onValueChange = { searchQuery = it },
            label = { Text("Search Animal by Name") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = { viewModel.searchAnimalByName(searchQuery.text.trim()) },
            enabled = !isLoading
        ) {
            Text("Search")
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Loading or Error
        when {
            isLoading -> CircularProgressIndicator()
            error != null -> Text("Error: $error", color = MaterialTheme.colorScheme.error)
        }

        // Search Result
        searchedAnimal?.let { animal ->
            Spacer(modifier = Modifier.height(16.dp))
            Text("Name: ${animal.name}")
            Text("Habitat: ${animal.habitat.name}")
            Text("Zone: ${animal.habitat.zone.name}")
            Text("Description: ${animal.description ?: "N/A"}")
            Text("Image URL: ${animal.imageUrl ?: "N/A"}")

            // Display weight for male and female
            animal.weight?.let {
                Text("Weight (Female): ${it.female?.min ?: "?"} - ${it.female?.max ?: "?"}")
                Text("Weight (Male): ${it.male?.min ?: "?"} - ${it.male?.max ?: "?"}")
            }

            Text("Age: ${animal.age?.min ?: "?"} - ${animal.age?.max ?: "?"}")
            Text("Daily Rest: ${animal.dailyRestHours?.min ?: "?"} - ${animal.dailyRestHours?.max ?: "?"}")
        }

        Spacer(modifier = Modifier.height(32.dp))

        // Load + Add Buttons
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(
                onClick = { viewModel.loadAnimals() },
                enabled = !isLoading
            ) {
                Text("Load All")
            }

            Button(
                onClick = { viewModel.addAnimalsToFirestore() },
                enabled = !isLoading
            ) {
                Text("Add Animals")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // List of All Animals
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
