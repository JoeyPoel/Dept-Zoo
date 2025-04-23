package com.example.lionkings.ui.screens.testScreens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.lionkings.data.api.util.Resource
import com.example.lionkings.data.api.util.createDate
import com.example.lionkings.data.model.Activity
import com.example.lionkings.viewmodel.ActivityViewModel

@Composable
fun ActivityScreen(viewModel: ActivityViewModel) {
    LaunchedEffect(Unit) {
        /**
         * Enable to following line of code to insert dummy data into the firestore database.
         */
        //viewModel.addDummyActivitiesToFirestore()

        //viewModel.getAllActivityItems()

        val date = createDate(2026, 3, 3)
        viewModel.getActivityItemsByDate(date)
    }

    val activityResource: Resource<List<Activity>> = viewModel.activityResource.observeAsState(Resource.Empty()).value

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        when (activityResource) {
            is Resource.Loading -> {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 16.dp),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            }

            is Resource.Empty -> {
                Text(
                    text = "Er kunnen geen activiteiten worden gevonden."
                )
            }

            is Resource.Error -> {
                Text(
                    text = activityResource.message
                        ?: "Er is iets misgegaan bij het ophalen van de activiteiten."
                )
            }

            is Resource.Success -> {
                val activities = activityResource.data

                activities!!.forEach { activity ->
                    Text(
                        text = buildString {
                            append("Titel: ${activity.title}\n")
                            append("Beschrijving: ${activity.description}\n")
                            append("Categorie: ${activity.category}\n")
                            append("Begintijd: ${activity.dateTime}\n")
                            append("Dieren: ${activity.animalIds?.joinToString { it } ?: "Geen"}\n")
                            append("Tijdsduur: ${activity.durationInMinutes} minuten\n")
                            append("\n")
                        }
                    )
                }
            }
        }
    }
}