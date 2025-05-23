package com.example.lionkings.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.isSystemInDarkTheme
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material.icons.filled.Category
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lionkings.R
import com.example.lionkings.data.api.util.formatNewsItemDateTime
import com.example.lionkings.data.model.News
import com.example.lionkings.ui.theme.customComposables.DrawableImageOrPlaceholder
import com.example.lionkings.viewmodel.NewsViewModel

@Composable
fun NewsDetailScreen(
    viewModel: NewsViewModel,
    innerPadding: PaddingValues
) {
    val newsItem: News? = viewModel.selectedNewsItem.value

    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(innerPadding)
    ) {
        if (newsItem == null) {
            Text(stringResource(R.string.something_went_wrong), modifier = Modifier.padding(16.dp))
            return
        }

        val scrollState = rememberScrollState()

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(scrollState)
                .padding(horizontal = 24.dp, vertical = 12.dp)
        ) {
            Box {
                NewsImageHeader(newsItem)
                NewsInfoCard(newsItem)
            }
        }
    }
}

@Composable
private fun NewsImageHeader(newsItem: News) {
    DrawableImageOrPlaceholder(
        imageName = newsItem.image,
        contentDescription = "Afbeelding van ${newsItem.title}",
        modifier = Modifier
            .fillMaxWidth()
            .height(300.dp)
            .clip(RoundedCornerShape(16.dp)),
        contentScale = ContentScale.Crop,
    )
}

@Composable
private fun NewsInfoCard(newsItem: News) {
    Column(
        modifier = Modifier
            .padding(top = 260.dp, start = 16.dp, end = 16.dp, bottom = 16.dp)
            .shadow(4.dp, shape = RoundedCornerShape(16.dp))
            .clip(RoundedCornerShape(16.dp))
            .background(MaterialTheme.colorScheme.surface)
            .border(
                1.dp,
                color = if (isSystemInDarkTheme()) MaterialTheme.colorScheme.primary.copy(alpha = 0.5f) else Color.Transparent,
                shape = RoundedCornerShape(16.dp)
            )
            .padding(24.dp)
    ) {
        Text(
            text = newsItem.title,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 0.8.sp,
            lineHeight = 30.sp
        )

        HorizontalDivider(
            color = MaterialTheme.colorScheme.primary.copy(alpha = 0.5f),
            thickness = 1.dp,
            modifier = Modifier.padding(vertical = 24.dp)
        )

        NewsItemMetaRow(icon = Icons.Filled.Category, "Categorie", text = newsItem.category.name)

        Spacer(modifier = Modifier.height(16.dp))

        NewsItemMetaRow(icon = Icons.Filled.AccessTime, "Tijd", text = formatNewsItemDateTime(newsItem.date))

        HorizontalDivider(
            color = MaterialTheme.colorScheme.primary.copy(alpha = 0.5f),
            thickness = 1.dp,
            modifier = Modifier.padding(vertical = 24.dp)
        )

        NewsDescription(newsItem.description)
    }
}

@Composable
private fun NewsItemMetaRow(icon: ImageVector, iconDescription: String, text: String) {
    Row(
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = iconDescription,
            tint = MaterialTheme.colorScheme.primary,
            modifier = Modifier.size(18.dp)
        )
        Spacer(modifier = Modifier.width(6.dp))
        Text(
            text = text,
            style = MaterialTheme.typography.labelLarge,
            letterSpacing = 0.5.sp
        )
    }
}

@Composable
private fun NewsDescription(description: String) {
    Text(
        text = "Beschrijving:",
        style = MaterialTheme.typography.bodyLarge,
        fontWeight = FontWeight.Bold,
        textAlign = TextAlign.Start,
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 6.dp)
    )
    Text(
        text = description,
        style = MaterialTheme.typography.bodyLarge,
        fontSize = 14.sp,
        textAlign = TextAlign.Start
    )
}