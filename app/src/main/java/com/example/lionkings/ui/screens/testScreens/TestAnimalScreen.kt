import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp
import com.example.lionkings.data.api.util.Resource
import com.example.lionkings.viewmodel.AnimalViewModel

@Composable
fun AnimalScreen(viewModel: AnimalViewModel, innerPadding: PaddingValues) {
    var searchQuery by remember { mutableStateOf(TextFieldValue("")) }

    Column(modifier = Modifier
        .fillMaxSize()
        .padding(innerPadding)
        .padding(16.dp)) {

        OutlinedTextField(
            value = searchQuery,
            onValueChange = { searchQuery = it },
            label = { Text("Search Animal by Name") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        Button(onClick = {
            viewModel.searchAnimalByName(searchQuery.text.trim())
        }) {
            Text("Search")
        }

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

        Spacer(modifier = Modifier.height(32.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(onClick = { viewModel.loadAnimals() }) {
                Text("Load All")
            }
            Button(onClick = { viewModel.addAnimalsToFirestore() }) {
                Text("Add Animals")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        when (val result = viewModel.animalListState.value) {
            is Resource.Loading -> CircularProgressIndicator()
            is Resource.Error -> Text("Error: ${result.message}", color = MaterialTheme.colorScheme.error)
            is Resource.Success -> {
                LazyColumn {
                    items(result.data!!) { animal ->
                        Text("${animal.name} - ${animal.habitat.name} (${animal.habitat.zone.name})")
                        Spacer(modifier = Modifier.height(8.dp))
                    }
                }
            }
            is Resource.Empty -> Text("No animals loaded.")
        }
    }
}
