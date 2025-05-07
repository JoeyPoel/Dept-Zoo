package com.example.lionkings.ui.screens.testScreens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.lionkings.data.api.util.Resource
import com.example.lionkings.data.model.Zone
import com.example.lionkings.ui.theme.customComposables.FaqSection
import com.example.lionkings.viewmodel.ZoneViewModel

@Composable
fun ZoneScreen(viewModel: ZoneViewModel = viewModel()) {
    var searchQuery by remember { mutableStateOf("") }

    LaunchedEffect(Unit) {
        viewModel.getAllZones()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text("Zone Finder", style = MaterialTheme.typography.headlineMedium)

        Spacer(modifier = Modifier.height(16.dp))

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

        when (val result = viewModel.zoneState.value) {
            is Resource.Loading -> Box(
                modifier = Modifier.fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }

            is Resource.Error -> Text(
                "Error: ${result.message}",
                color = MaterialTheme.colorScheme.error
            )

            is Resource.Success -> {
                val zones = result.data!!
                LazyColumn {
                    items(zones) { zone ->
                        ZoneItem(zone)
                    }
                }
            }

            is Resource.Empty -> Text("No zones found.")
        }
        FaqSection(
            questions = listOf(
                "Wat zijn de openingstijden van de dierentuin?" to "De dierentuin is dagelijks geopend van 9:00 tot 18:00 uur.",
                "Mag ik mijn hond meenemen?" to "Huisdieren zijn niet toegestaan, met uitzondering van geregistreerde hulphonden.",
                "Waar kan ik tickets kopen?" to "Tickets kunnen online worden gekocht via onze website of aan de kassa bij de ingang.",
                "Zijn er eet- en drinkgelegenheden binnen de dierentuin?" to "Ja, er zijn meerdere cafés en restaurants verspreid over het park.",
                "Is de dierentuin toegankelijk voor mindervaliden?" to "Ja, de dierentuin is rolstoelvriendelijk en er zijn rolstoelen te huur bij de ingang."
            )
        )
    }
}

@Composable
fun ZoneItem(zone: Zone) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        colors = CardDefaults.cardColors(
            containerColor = parseColor(zone.color)
        )
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text("Name: ${zone.name}", style = MaterialTheme.typography.bodyLarge)
            Text("Color: #${zone.color}", style = MaterialTheme.typography.bodyMedium)
            if (zone.habitats.isNotEmpty()) {
                Text("Habitats: ${zone.habitats.joinToString()}", style = MaterialTheme.typography.bodySmall)
            }
        }
    }
}

@Composable
fun parseColor(hex: String?): Color {
    return try {
        Color(android.graphics.Color.parseColor("#$hex"))
    } catch (e: Exception) {
        MaterialTheme.colorScheme.surfaceVariant
    }
}
