package com.example.lionkings.ui.screens.testScreens

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import com.example.lionkings.viewmodel.NewsViewModel

@Composable
fun NewsScreen(viewModel: NewsViewModel) {
    LaunchedEffect(Unit) {
        viewModel.addDummyNewsToFirestore()
    }
}