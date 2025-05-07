package com.example.lionkings.ui.screens.testScreens

import android.util.Log
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CornerSize
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.lionkings.data.api.util.InformationData
import com.example.lionkings.data.api.util.Resource
import com.example.lionkings.data.model.Information
import com.example.lionkings.viewmodel.InformationViewModel

@Composable
fun InformationScreen(viewModel: InformationViewModel = viewModel(), innerPadding: PaddingValues) {
    val informationListResource = viewModel.informationList.observeAsState()
    val addInformationStatus = viewModel.addInformationStatus.observeAsState()

    var searchQuery by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(innerPadding)
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Search bar
        OutlinedTextField(
            value = searchQuery,
            onValueChange = { searchQuery = it },
            label = { Text("Search by category") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Buttons row: Get All, Search Category, Add Information
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Button(onClick = {
                Log.d("InformationScreen", "Fetching all information...")
                viewModel.getAllInformation()
            }) {
                Text("Get All")
            }

            Button(onClick = {
                Log.d("InformationScreen", "Searching for category: $searchQuery")
                viewModel.getCategoryInformation(searchQuery.trim())
            }) {
                Text("Search Category")
            }

            Button(
                onClick = {
                    Log.d("InformationScreen", "Adding information...")
                    viewModel.addInformationList(InformationData().artisInformationList)
                },
                enabled = addInformationStatus.value !is Resource.Loading
            ) {
                Text("Add Information")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Display state of information list
        when (val result = informationListResource.value) {
            is Resource.Loading -> {
                Text("Loading information...")
            }
            is Resource.Success -> {
                LazyColumn {
                    items(result.data ?: emptyList()) { info ->
                        InformationCard(info)
                    }
                }
            }
            is Resource.Error -> {
                Text("Error: ${result.message}")
            }
            is Resource.Empty -> {
                Text("No information available.")
            }
            else -> { /* no-op */ }
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Display status of add operation
        when (val addResult = addInformationStatus.value) {
            is Resource.Loading -> Text("Adding information...")
            is Resource.Success -> Text("Information added successfully")
            is Resource.Error -> Text("Error: ${addResult.message}")
            else -> { /* no-op */ }
        }
    }
}


@Composable
fun InformationCard(info: Information) {
    Card(
        modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
        shape = MaterialTheme.shapes.medium.copy(CornerSize(8.dp)),
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = info.title,
                style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold)
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = info.description)
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = info.link,
                style = MaterialTheme.typography.bodyLarge.copy(color = Color.Blue)
            )
        }
    }
}
