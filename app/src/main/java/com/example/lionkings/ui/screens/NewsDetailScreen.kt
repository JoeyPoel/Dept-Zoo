package com.example.lionkings.ui.screens

import android.os.Bundle
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowRight
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.lionkings.R
import com.example.lionkings.models.NewsItem
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.sp

@Composable
fun NewsDetailScreen() {
    val dummyNews = listOf(
        NewsItem("Dieren", "Bombardiro krokodil is bevallen", "Lorem ipsum...", "Vandaag 10:50", R.drawable.dummy_img),
        NewsItem("Dieren", "Nieuwe kikkersoort ontdekt", "Lorem ipsum...", "28-03-2025", R.drawable.dummy_img),
        NewsItem("Dieren", "Tijger Simba is 8 jaar", "Lorem ipsum...", "26-03-2025", R.drawable.dummy_img)
    )

    LazyColumn(
    modifier = Modifier
    .fillMaxSize()
    .padding(16.dp)
    ) {
        items(dummyNews) { news ->
            NewsCard(news)
        }
    }
}

private fun getDummyNews(): List<NewsItem> {
    return listOf(
        NewsItem("Dieren", "Bombardiro krokodil is bevallen", "Lorem ipsum...", "Vandaag 10:50", R.drawable.dummy_img),
        NewsItem("Dieren", "Nieuwe kikkersoort ontdekt", "Lorem ipsum...", "28-03-2025", R.drawable.dummy_img),
        NewsItem("Dieren", "Tijger Simba is 8 jaar", "Lorem ipsum...", "26-03-2025", R.drawable.dummy_img),
    )
}

@Composable
fun NewsCard(news: NewsItem) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        elevation = CardDefaults.cardElevation(6.dp),
        shape = RoundedCornerShape(16.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(12.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier.size(100.dp)
            ) {
                Image(
                    painter = painterResource(id = news.imageResId),
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxSize()
                        .clip(RoundedCornerShape(12.dp))
                )

                Text(
                    text = news.category,
                    fontSize = 12.sp,
                    color = Color.White,
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .background(Color.Red, RoundedCornerShape(8.dp))
                        .padding(horizontal = 8.dp, vertical = 4.dp)
                        .padding(6.dp)
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = news.title,
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = news.description,
                    fontSize = 12.sp,
                    color = Color.Gray,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = news.date,
                    fontSize = 11.sp,
                    color = Color.DarkGray
                )
            }

            Icon(
                imageVector = Icons.Default.KeyboardArrowRight,
                contentDescription = "Bekijk meer",
                modifier = Modifier.size(24.dp)
            )
        }
    }
}

