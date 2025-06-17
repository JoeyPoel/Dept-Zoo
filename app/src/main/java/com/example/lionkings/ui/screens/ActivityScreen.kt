package com.example.lionkings.ui.screens

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.DatePicker
import androidx.compose.material3.TextButton
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.remember
import java.util.Date
import java.text.DateFormat
import java.util.Calendar
import java.time.Instant
import java.time.ZoneId
import java.time.ZonedDateTime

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
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material.icons.filled.Category
import androidx.compose.material.icons.filled.NotificationsNone
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign.Companion.Center
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import android.widget.Toast
import com.example.lionkings.data.api.util.Resource
import com.example.lionkings.data.api.util.formatTimeRange
import com.example.lionkings.data.model.Activity
import com.example.lionkings.ui.theme.customComposables.DateHeader
import com.example.lionkings.ui.theme.customComposables.DrawableImageOrPlaceholder
import com.example.lionkings.viewmodel.ActivityViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ActivityScreen(viewModel: ActivityViewModel, navController: NavController, innerPadding: PaddingValues) {
    val showDatePicker by viewModel.showDatePicker
    val selectedDate = viewModel.selectedDate.value

    LaunchedEffect(selectedDate) {
        viewModel.getActivityItemsByDate(selectedDate)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(innerPadding)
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
                DateHeader(selectedDate)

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
                DateHeader(selectedDate)

                val activities = activityResource.data

                LazyColumn(
                    contentPadding = PaddingValues(vertical = 24.dp),
                    modifier = Modifier.padding(bottom = 24.dp)
                ) {
                    items(activities!!) { activity ->
                        ActivityItem(
                            activity,
                            onActivityClick = {
                                viewModel.selectActivity(it)
                                navController.navigate(ZooScreens.ActivityDetailScreen.route)
                            },
                            onEnableNotification = { id ->
                                viewModel.setNotificationsEnabled(id, true)
                            }
                        )
                    }
                }
            }
        }
    }
    if (showDatePicker) {
        val datePickerState = rememberDatePickerState(initialSelectedDateMillis = selectedDate.time)
        DatePickerDialog(
            onDismissRequest = { viewModel.setShowDatePicker(false) },
            confirmButton = {
                TextButton(onClick = {
                    val selectedMillis = datePickerState.selectedDateMillis
                    if (selectedMillis != null) {
                        val selectedDate = Date(selectedMillis)
                        viewModel.updateSelectedDate(selectedDate)
                    }
                    viewModel.setShowDatePicker(false)
                }) {
                    Text("OK")
                }
            },
            dismissButton = {
                TextButton(onClick = { viewModel.setShowDatePicker(false) }) {
                    Text("Cancel")
                }
            }
        ) {
            DatePicker(state = datePickerState)
        }
    }
}

@Composable
private fun ActivityItem(
    activity: Activity,
    onActivityClick: (Activity) -> Unit,
    onEnableNotification: (String) -> Unit
) {
    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onActivityClick(activity) }
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            DrawableImageOrPlaceholder(
                imageName = activity.image,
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
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.Category,
                        contentDescription = "Categorie",
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = activity.category.name,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.secondary,
                        fontWeight = FontWeight.SemiBold,
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = activity.title,
                    fontSize = 20.sp,
                    letterSpacing = 0.8.sp
                )

                Spacer(modifier = Modifier.height(8.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.AccessTime,
                            contentDescription = "Tijd",
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = formatTimeRange(activity.dateTime, activity.durationInMinutes),
                            style = MaterialTheme.typography.labelMedium
                        )
                    }

                    Icon(
                        imageVector = Icons.Default.NotificationsNone,
                        contentDescription = "Melding",
                        modifier = Modifier
                            .size(24.dp)
                            .clickable {
                                onEnableNotification(activity.id)
                                Toast.makeText(context, "Melding ingeschakeld voor ${activity.title}", Toast.LENGTH_SHORT).show()
                            }
                    )
                }
            }
        }
        HorizontalDivider(
            color = MaterialTheme.colorScheme.primary.copy(alpha = 0.5f),
            thickness = 1.dp,
            modifier = Modifier.padding(vertical = 18.dp)
        )
    }
}