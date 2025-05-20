package com.example.lionkings.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.rememberImagePainter
import com.example.lionkings.data.api.util.Resource
import com.example.lionkings.data.model.Blog
import com.example.lionkings.viewmodel.BlogViewModel
import java.text.SimpleDateFormat
import java.util.*
import com.example.lionkings.data.api.util.DummyBlogData

@Composable
fun BlogDetailScreen(viewModel: BlogViewModel) {
    val latestBlog by viewModel.latestBlog.collectAsState()
    val addResult by viewModel.addBlogResult.collectAsState()

    val dummyData = remember { DummyBlogData() }

    // Haal de nieuwste blog op wanneer dit scherm voor het eerst wordt geopend
    LaunchedEffect(Unit) {
        viewModel.fetchLatestBlog()
    }

    Column(modifier = Modifier
        .fillMaxSize()
        .padding(16.dp)) {

        Text(text = "Latest Blog", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(16.dp))

        when (latestBlog) {
            is Resource.Loading -> CircularProgressIndicator()
            is Resource.Success -> {
                val blog = (latestBlog as Resource.Success<Blog>).data
                if (blog != null) {
                    BlogCard(blog)
                } else {
                    Text("No blog found")
                }
            }
            is Resource.Error -> Text("Error: ${(latestBlog as Resource.Error).message}")
            is Resource.Empty -> Text("No blog found")
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(onClick = {
            viewModel.addBlogs(dummyData.sampleBlogs)
        }) {
            Text("Add All Dummy Blogs")
        }

        Spacer(modifier = Modifier.height(16.dp))

        when (addResult) {
            is Resource.Loading -> Text("Adding blogs...")
            is Resource.Success -> Text("Blogs added successfully!")
            is Resource.Error -> Text("Failed to add blogs: ${(addResult as Resource.Error).message}")
            else -> {}
        }
    }
}


@Composable
fun BlogCard(blog: Blog) {
    val formatter = remember { SimpleDateFormat("dd MMM yyyy", Locale.getDefault()) }

    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = blog.title, style = MaterialTheme.typography.titleLarge)
            Text(text = formatter.format(blog.date), style = MaterialTheme.typography.bodySmall)
            Spacer(modifier = Modifier.height(8.dp))
            Image(
                painter = rememberImagePainter(blog.imageUrl),
                contentDescription = null,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp)
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = blog.text,
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}
