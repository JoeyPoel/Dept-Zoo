package com.example.lionkings.ui.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.lionkings.R
import com.example.lionkings.data.api.util.Resource
import com.example.lionkings.data.api.util.createDate
import com.example.lionkings.data.model.Activity
import com.example.lionkings.viewmodel.ActivityViewModel
import java.text.SimpleDateFormat
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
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

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Activiteiten van vandaag") },
                navigationIcon = {
                    IconButton(onClick = {
                        // TODO: Navigeer terug of sluit scherm
                    }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Terug")
                    }
                },
                actions = {
                    IconButton(onClick = {
                        // TODO: Open agenda selectie of filter
                    }) {
                        Icon(Icons.Default.CalendarToday, contentDescription = "Agenda")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(24.dp)
        ) {
            val activityResource: Resource<List<Activity>> = viewModel.activityResource.observeAsState(Resource.Empty()).value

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

                    LazyColumn {
                        items(activities!!) { activity ->
                            ActivityItem(activity)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ActivityItem(activity: Activity) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
    ) {
        AsyncImage(
            model = R.drawable.placeholder,
            contentDescription = "Afbeelding van ${activity.title}",
            modifier = Modifier
                .size(80.dp)
                .clip(RoundedCornerShape(12.dp)),
            contentScale = ContentScale.Crop
        )

        Spacer(modifier = Modifier.width(12.dp))

        Column(
            modifier = Modifier.weight(1f)
        ) {
            Text(
                text = activity.category.name,
                style = MaterialTheme.typography.labelSmall,
                color = Color.Gray
            )
            Text(
                text = activity.title,
                fontSize = 22.sp,
            )
            Text(
                text = activity.description,
                style = MaterialTheme.typography.bodySmall,
                maxLines = 2
            )
            Text(
                text = "Begintijd: ${SimpleDateFormat("HH:mm", Locale.getDefault()).format(activity.dateTime.toDate())}",
                style = MaterialTheme.typography.labelSmall
            )
        }
    }
}