package com.example.lionkings.ui.screens

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowRight
import androidx.compose.material3.Icon
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.sp
import com.example.lionkings.data.model.News
import androidx.compose.ui.platform.LocalContext
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.lionkings.data.api.util.Resource
import com.example.lionkings.viewmodel.NewsViewModel
import java.text.SimpleDateFormat
import java.util.*
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.ui.res.stringResource
import androidx.navigation.NavController
import com.example.lionkings.R
import com.example.lionkings.ui.theme.customComposables.CustomCard


@Composable
fun NewsListScreen(viewModel: NewsViewModel = viewModel(), navController: NavController) {
    val newsState by viewModel.newsResource.observeAsState(Resource.Empty())

    LaunchedEffect(Unit) {
        viewModel.getAllNewsItems()
    }

    when (newsState) {
        is Resource.Loading -> {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        }

        is Resource.Error -> {
            val error = (newsState as Resource.Error).message
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                stringResource(R.string.load_error)
                Text("$error")
            }
        }

        is Resource.Empty -> {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text(stringResource(R.string.no_news))
            }
        }

        is Resource.Success -> {
            val newsList = (newsState as Resource.Success<List<News>>).data
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp)
            ) {
                items(newsList ?: emptyList()) { news ->
                    NewsCard(news, navController)
                }

            }
        }
    }
}



@Composable
fun NewsCard(news: News, navController: NavController) {
    CustomCard(
        title = news.title,
        description = news.description,
        imageUrl = news.image,
        category = news.category.name,
        date = news.date,
        onClick = { navController.navigate("newsdetailscreen") },
        trailingContent = {
            Icon(
                imageVector = Icons.Default.KeyboardArrowRight,
                contentDescription = null,
                modifier = Modifier.size(24.dp)
            )
        }
    )
}

