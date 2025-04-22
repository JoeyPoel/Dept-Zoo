package com.example.lionkings.ui.screens.testScreens

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import com.example.lionkings.viewmodel.ActivityViewModel

@Composable
fun ActivityScreen(viewModel: ActivityViewModel) {
    LaunchedEffect(Unit) {
        /**
         * Enable to following line of code to insert dummy data into the firestore database.
         */
        //viewModel.addDummyActivitiesToFirestore()

        viewModel.getAllNewsItems()
    }
}