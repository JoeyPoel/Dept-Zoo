package com.example.lionkings.ui.screens.testScreens

import android.util.Log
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
import com.example.lionkings.data.model.News
import com.example.lionkings.viewmodel.NewsViewModel

@Composable
fun NewsScreen(viewModel: NewsViewModel) {
    LaunchedEffect(Unit) {
        /**
         * Enable to following line of code to insert dummy data into the firestore database.
         */
        //viewModel.addDummyNewsToFirestore()

        viewModel.getAllNewsItems()
    }

    val newsResource: Resource<List<News>> = viewModel.newsResource.observeAsState(Resource.Empty()).value

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        when(newsResource) {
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
                    text = "Er kunnen geen niewsberichten worden gevonden."
                )
            }
            is Resource.Error -> {
                Text(
                    text = newsResource.message ?: "Er is iets misgegaan bij het ophalen van de nieuwsberichten."
                )
            }
            is Resource.Success -> {
                val newsList = newsResource.data

                newsList!!.forEach { newsItem ->
                    Text(
                        text = buildString {
                            append("Titel: ${newsItem.title}\n")
                            append("Beschrijving: ${newsItem.description}\n")
                            append("Categorie: ${newsItem.category}\n")
                            append("Datum: ${newsItem.date}\n")
                            append("Dieren: ${newsItem.animals?.joinToString { it.name } ?: "Geen"}\n")
                            append("\n")
                        }
                    )
                }
            }
        }
    }
}