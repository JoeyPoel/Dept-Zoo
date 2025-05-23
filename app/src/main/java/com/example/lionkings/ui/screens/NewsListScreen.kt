package com.example.lionkings.ui.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.lionkings.R
import com.example.lionkings.data.api.util.Resource
import com.example.lionkings.data.model.News
import com.example.lionkings.ui.theme.customComposables.CustomCard
import com.example.lionkings.viewmodel.NewsViewModel


@Composable
fun NewsListScreen(
    viewModel: NewsViewModel,
    navController: NavController,
    innerPadding: PaddingValues
) {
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
                    .padding(innerPadding)
                    .padding(16.dp)
            ) {
                items(newsList ?: emptyList()) { news ->
                    NewsCard(
                        news,
                        onNewsClick = {
                            viewModel.selectNewsItem(it)
                            navController.navigate(ZooScreens.NewsDetailScreen.route)
                        },
                    )
                }
            }
        }
    }
}



@Composable
fun NewsCard(
    news: News,
    onNewsClick: (News) -> Unit
) {
    CustomCard(
        title = news.title,
        description = news.description,
        imageUrl = news.image,
        category = news.category.name,
        date = news.date,

        //send user to detailScreen
        onClick = { onNewsClick(news) },
        trailingContent = {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                contentDescription = null,
                modifier = Modifier.size(24.dp)
            )
        }
    )
}