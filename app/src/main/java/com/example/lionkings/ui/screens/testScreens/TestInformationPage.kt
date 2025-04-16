package com.example.lionkings.ui.screen

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CornerSize
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.livedata.observeAsState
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
fun InformationScreen(viewModel: InformationViewModel = viewModel()) {
    val informationListResource = viewModel.informationList.observeAsState()
    val addInformationStatus = viewModel.addInformationStatus.observeAsState()


    // Log the state of the information retrieval
    Log.d("InformationScreen", "Information list state: ${informationListResource.value}")

    // Display loading state or buttons
    Column(modifier = Modifier.fillMaxSize(), horizontalAlignment = Alignment.CenterHorizontally) {
        // Get and Add buttons
        Row(modifier = Modifier.padding(16.dp), horizontalArrangement = Arrangement.Center) {
            Button(onClick = {
                Log.d("InformationScreen", "Fetching information...")
                viewModel.getAllInformation()
            }) {
                Text("Get Information")
            }
            Spacer(modifier = Modifier.width(16.dp))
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

        // Display the list of information or loading/error message
        when (val result = informationListResource.value) {
            is Resource.Loading -> {
                Text("Loading information...")
            }
            is Resource.Success -> {
                Log.d("InformationScreen", "Successfully fetched information.")
                LazyColumn(modifier = Modifier.padding(16.dp)) {
                    items(result.data ?: emptyList()) { info ->
                        InformationCard(info)
                    }
                }
            }
            is Resource.Error -> {
                Log.e("InformationScreen", "Error fetching information: ${result.message}")
                Text("Error: ${result.message}")
            }
            is Resource.Empty -> {
                Log.d("InformationScreen", "No information available.")
                Text("No information available.")
            }
            else -> {}
        }

        // Display the status of the add operation
        when (val addResult = addInformationStatus.value) {
            is Resource.Loading -> {
                Log.d("InformationScreen", "Adding information in progress...")
                Text("Adding information...")
            }
            is Resource.Success -> {
                Log.d("InformationScreen", "Successfully added information.")
                Text("Information added successfully")
            }
            is Resource.Error -> {
                Log.e("InformationScreen", "Error adding information: ${addResult.message}")
                Text("Error: ${addResult.message}")
            }
            else -> {}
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
                text = "Link: ${info.link}",
                style = MaterialTheme.typography.bodyLarge.copy(color = Color.Blue)
            )
        }
    }
}
