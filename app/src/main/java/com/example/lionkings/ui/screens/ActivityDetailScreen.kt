package com.example.lionkings.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.lionkings.R
import com.example.lionkings.data.model.Activity
import com.example.lionkings.viewmodel.ActivityViewModel

@Composable
fun ActivityDetailScreen(
    viewModel: ActivityViewModel,
    innerPadding: PaddingValues
) {
    val activity: Activity? = viewModel.selectedActivity.value

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(innerPadding)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        if (activity == null) {
            Text(stringResource(R.string.something_went_wrong), modifier = Modifier.padding(16.dp))
            return
        }

        Text(activity.title)
        Text("${activity.category}")
        Text("${activity.dateTime}")
        Text("${activity.durationInMinutes}")
        Text(activity.image)
        Text(activity.description)
    }
}