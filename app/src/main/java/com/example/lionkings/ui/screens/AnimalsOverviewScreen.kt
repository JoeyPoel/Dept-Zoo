package com.example.lionkings.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.lionkings.ui.theme.customComposables.SearchBarComponent

@Composable
fun AnimalsOverviewScreen(
    navController: NavHostController
) {
    var searchQuery by remember { mutableStateOf("") }
    val focusRequester = remember { FocusRequester() }

    Text(text = "Animals Overview")

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 40.dp, start = 16.dp, end = 16.dp)
    ) {
        SearchBarComponent(
            query = searchQuery,
            onQueryChange = { searchQuery = it },
            onFocus = { focusRequester.requestFocus() },
            onSearch = { },
            focusRequester = focusRequester
        )
    }

    //Request focus when the screen is displayed after the composable
    LaunchedEffect(Unit) {
        focusRequester.requestFocus()
    }
}