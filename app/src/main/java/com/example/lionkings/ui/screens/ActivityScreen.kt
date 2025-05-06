package com.example.lionkings.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.NotificationsNone
import androidx.compose.material.icons.filled.Today
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign.Companion.Center
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.lionkings.R
import com.example.lionkings.data.api.util.Resource
import com.example.lionkings.data.api.util.formatDutchDate
import com.example.lionkings.data.api.util.formatTimeRange
import com.example.lionkings.data.model.Activity
import com.example.lionkings.viewmodel.ActivityViewModel
import java.util.Date

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ActivityScreen(viewModel: ActivityViewModel, navController: NavController) {
    val date = Date()

    LaunchedEffect(Unit) {
        /**
         * Enable to following line of code to insert dummy data into the firestore database.
         */
        //viewModel.addDummyActivitiesToFirestore()

        //viewModel.getAllActivityItems()

        viewModel.getActivityItemsByDate(date)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Activiteiten vandaag") },
                navigationIcon = {
                    IconButton(onClick = {
                        // TODO: Navigeer terug of sluit scherm
                    }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Terug")
                    }
                },
                actions = {
                    IconButton(onClick = {
                        // TODO: Open kalender selectie of filter
                    }) {
                        Icon(Icons.Default.CalendarToday, contentDescription = "Kalender")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 24.dp, vertical = 8.dp)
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
                    DateHeader(date)

                    Text(
                        text = "Geen activiteiten gevonden vandaag, probeer een andere datum.",
                        modifier = Modifier.padding(16.dp),
                        textAlign = Center
                    )
                }

                is Resource.Error -> {
                    Text(
                        text = activityResource.message
                            ?: "Er is iets misgegaan bij het ophalen van de activiteiten."
                    )
                }

                is Resource.Success -> {
                    DateHeader(date)

                    val activities = activityResource.data

                    LazyColumn(
                        contentPadding = PaddingValues(vertical = 24.dp)
                    ) {
                        items(activities!!) { activity ->
                            ActivityItem(activity, onClick = {
                                navController.navigate(ZooScreens.ActivityDetailScreen.route) }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun DateHeader(date: Date) {
    Surface(
        shape = RoundedCornerShape(12.dp),
        color = Color.Transparent,
        border = BorderStroke(1.dp, Color.Black),
        modifier = Modifier.padding(start = 16.dp, end = 16.dp, bottom = 8.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(horizontal = 16.dp, vertical = 12.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = Icons.Default.Today,
                contentDescription = "Vandaag",
            )
            Spacer(modifier = Modifier.width(12.dp))
            Text(
                text = formatDutchDate(date),
                fontSize = 19.sp
            )
        }
    }
}


@Composable
fun ActivityItem(
    activity: Activity,
    onClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
    ) {
        Row(
         modifier = Modifier
             .fillMaxWidth()
             .padding(vertical = 8.dp),
         verticalAlignment = Alignment.CenterVertically
        ) {
             AsyncImage(
                 model = R.drawable.placeholder,
                 contentDescription = "Afbeelding van ${activity.title}",
                 modifier = Modifier
                     .size(80.dp)
                     .clip(RoundedCornerShape(12.dp)),
                 contentScale = ContentScale.Crop
             )

             Spacer(modifier = Modifier.width(24.dp))

             Column(
                modifier = Modifier.weight(1f),
             ) {
                 Text(
                     text = activity.category.name,
                     style = MaterialTheme.typography.labelSmall,
                     color = Color.Gray,
                     fontWeight = FontWeight.SemiBold,
                 )

                 Spacer(modifier = Modifier.height(4.dp))

                 Text(
                     text = activity.title,
                     fontSize = 20.sp,
                     letterSpacing = 0.8.sp
                 )

                 Spacer(modifier = Modifier.height(16.dp))

                 Row(
                     modifier = Modifier.fillMaxWidth(),
                     horizontalArrangement = Arrangement.SpaceBetween,
                     verticalAlignment = Alignment.CenterVertically
                 ) {
                     Text(
                         text = formatTimeRange(activity.dateTime, activity.durationInMinutes),
                         style = MaterialTheme.typography.labelMedium
                     )
                     Icon(
                         imageVector = Icons.Default.NotificationsNone,
                         contentDescription = "Melding",
                         modifier = Modifier.size(28.dp)
                     )
                 }
            }
        }
         HorizontalDivider(
             color = Color.Gray.copy(alpha = 0.3f),
             thickness = 1.dp,
             modifier = Modifier.padding(vertical = 18.dp)
         )
    }
}