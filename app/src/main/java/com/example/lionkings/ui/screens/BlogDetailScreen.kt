package com.example.lionkings.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavBackStackEntry
import coil.compose.AsyncImage
import com.example.lionkings.data.api.util.Resource
import com.example.lionkings.data.model.Blog
import com.example.lionkings.viewmodel.BlogViewModel
import kotlinx.coroutines.launch

@Composable
fun BlogDetailScreen(
    backStackEntry: NavBackStackEntry,
    viewModel: BlogViewModel
) {
    val blogId = backStackEntry.arguments?.getString("blogId") ?: ""

    var blogResource by remember { mutableStateOf<Resource<Blog>>(Resource.Empty()) }
    val scope = rememberCoroutineScope()

    LaunchedEffect(blogId) {
        if (blogId.isNotBlank()) {
            blogResource = Resource.Loading()
            val result = viewModel.getBlogById(blogId)
            blogResource = result
        }
    }

    Box(
        modifier = Modifier.fillMaxSize()
    ) {
        when (val result = blogResource) {
            is Resource.Loading -> CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
            is Resource.Success -> {
                val blog = result.data
                if (blog != null) {
                    BlogDetailContent(blog)
                } else {
                    Text("Geen blog gevonden", modifier = Modifier.align(Alignment.Center).padding(16.dp))
                }
            }
            is Resource.Error -> Text(
                text = "Fout: ${result.message}",
                modifier = Modifier.align(Alignment.Center).padding(16.dp)
            )
            is Resource.Empty -> Text("Geen blog gevonden", modifier = Modifier.align(Alignment.Center).padding(16.dp))
        }
    }
}

@Composable
private fun BlogDetailContent(blog: Blog) {
    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .padding(horizontal = 24.dp, vertical = 12.dp)
    ) {
        BlogImageHeader(blog)
        BlogInfoCard(blog)
    }
}

@Composable
private fun BlogImageHeader(blog: Blog) {
    AsyncImage(
        model = blog.imageUrl,
        contentDescription = "Afbeelding van blog: ${blog.title}",
        modifier = Modifier
            .fillMaxWidth()
            .height(300.dp)
            .clip(RoundedCornerShape(16.dp)),
        contentScale = ContentScale.Crop
    )
}

@Composable
private fun BlogInfoCard(blog: Blog) {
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
            text = blog.title,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 0.8.sp,
            lineHeight = 30.sp
        )

        Spacer(modifier = Modifier.height(16.dp))

        blog.date.let {
            BlogMetaRow(label = "Datum", value = it.toString())
            Spacer(modifier = Modifier.height(24.dp))
        }

        Divider(color = MaterialTheme.colorScheme.primary.copy(alpha = 0.5f), thickness = 1.dp)

        Spacer(modifier = Modifier.height(24.dp))

        BlogDescription(blog.text)
    }
}

@Composable
private fun BlogMetaRow(label: String, value: String) {
    Row {
        Text(
            text = "$label: ",
            style = MaterialTheme.typography.labelLarge,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = value,
            style = MaterialTheme.typography.labelLarge
        )
    }
}

@Composable
private fun BlogDescription(description: String) {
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
