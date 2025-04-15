package com.example.lionkings.ui.screens

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTransformGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.overscroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SearchBar
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.lionkings.R
import com.example.lionkings.ui.theme.customComposables.CustomLazyRow
import com.example.lionkings.ui.theme.customComposables.SearchBarComponent


@Composable
fun MapScreen(
    navController: NavHostController
) {
    val configuration = LocalConfiguration.current
    val density = LocalDensity.current
    val focusRequester = remember { FocusRequester() }

    val screenWidthPx = with(density) { configuration.screenWidthDp.dp.toPx() }
    val screenHeightPx = with(density) { configuration.screenHeightDp.dp.toPx() }

    val mapWidth = 1000f
    val mapHeight = 1000f

    var searchQuery by remember { mutableStateOf("") }
    var scale by remember { mutableStateOf(4f) }
    var offsetX by remember { mutableStateOf(0f) }
    var offsetY by remember { mutableStateOf(0f) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .pointerInput(Unit) {
                detectTransformGestures { _, pan, zoom, _ ->
                    val newScale = (scale * zoom).coerceIn(1f, 8f)

                    val scaledMapWidth = mapWidth * newScale
                    val scaledMapHeight = mapHeight * newScale

                    val maxOffsetX = maxOf((scaledMapWidth - screenWidthPx) / 2, 0f)
                    val maxOffsetY = maxOf((scaledMapHeight - screenHeightPx) / 2, 0f)

                    val newOffsetX = (offsetX + pan.x).coerceIn(-maxOffsetX, maxOffsetX)
                    val newOffsetY = (offsetY + pan.y).coerceIn(-maxOffsetY, maxOffsetY)

                    scale = newScale
                    offsetX = newOffsetX
                    offsetY = newOffsetY
                }
            }
    ) {
        // Map Image
        Image(
            painter = painterResource(id = R.drawable.map_upscaled),
            contentDescription = "Zoo Map",
            modifier = Modifier
                .align(Alignment.Center)
                .graphicsLayer(
                    scaleX = scale,
                    scaleY = scale,
                    translationX = offsetX,
                    translationY = offsetY
                )
        )
        // Search Bar and Categories
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 40.dp, start = 16.dp, end = 16.dp)
        ) {
            SearchBarComponent(
                query = searchQuery,
                onQueryChange = { searchQuery = it },
                onFocus = { navController.navigate(ZooScreens.Overview.route) },
                onSearch = { /* do something */ },
                focusRequester = focusRequester
            )

            Spacer(modifier = Modifier.height(16.dp))

            val names = listOf("Dieren", "Themagebieden", "Restaurants", "Toilets", "Winkels", "Speeltuinen")
            CustomLazyRow(names = names)
        }

        Column(
            modifier = Modifier
                .padding(16.dp)
                .align(Alignment.BottomEnd)
        ) {
            Card(
                shape = RoundedCornerShape(50),
                elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
            ) {
                IconButton(
                    onClick = { scale = (scale * 1.25f).coerceIn(1f, 8f) },
                    modifier = Modifier
                        .background(Color.White)
                        .size(56.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Add,
                        contentDescription = "Zoom In",
                        tint = Color.Black
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Card(
                shape = RoundedCornerShape(50),
                elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
            ) {
                IconButton(
                    onClick = { scale = (scale / 1.25f).coerceIn(1f, 8f) },
                    modifier = Modifier
                        .background(Color.White)
                        .size(56.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Remove,
                        contentDescription = "Zoom Out",
                        tint = Color.Black
                    )
                }
            }
        }
    }
}
