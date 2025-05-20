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
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavBackStackEntry
import com.example.lionkings.data.api.util.Resource
import com.example.lionkings.data.model.Blog
import com.example.lionkings.ui.theme.customComposables.DrawableImageOrPlaceholder
import com.example.lionkings.viewmodel.BlogViewModel
import java.text.SimpleDateFormat
import java.util.*

/**
 * Blog detail screen displaying detailed information about a blog.
 *
 * @param backStackEntry Navigation back stack entry to retrieve blog ID argument.
 * @param viewModel ViewModel to fetch blog data by ID.
 * @param innerPadding PaddingValues to respect system UI such as top app bar and bottom nav.
 *
 * @author Joey van der Poel
 */
@Composable
fun BlogDetailScreen(
    backStackEntry: NavBackStackEntry,
    viewModel: BlogViewModel,
    innerPadding: PaddingValues
) {
    val blogId = backStackEntry.arguments?.getString("blogId") ?: ""
    var blogResource by remember { mutableStateOf<Resource<Blog>>(Resource.Empty()) }

    LaunchedEffect(blogId) {
        if (blogId.isNotBlank()) {
            blogResource = Resource.Loading()
            blogResource = viewModel.getBlogById(blogId)
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(innerPadding) // respect system UI padding incl bottom nav
    ) {
        when (val result = blogResource) {
            is Resource.Loading -> CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
            is Resource.Success -> {
                result.data?.let { blog ->
                    BlogDetailContentOverlap(blog, innerPadding)
                } ?: Text(
                    "No blog found",
                    modifier = Modifier.align(Alignment.Center).padding(16.dp)
                )
            }
            is Resource.Error -> Text(
                "Error: ${result.message}",
                modifier = Modifier.align(Alignment.Center).padding(16.dp)
            )
            is Resource.Empty -> Text(
                "No blog found",
                modifier = Modifier.align(Alignment.Center).padding(16.dp)
            )
        }
    }
}

/**
 * Displays the detailed content of a blog with image and text.
 *
 * The card overlaps the image and always stretches at least to the bottom of the screen.
 *
 * @param blog The blog data to display.
 * @param innerPadding PaddingValues to respect system UI including bottom navigation bar.
 */
@Composable
private fun BlogDetailContentOverlap(blog: Blog, innerPadding: PaddingValues) {
    val dateFormat = remember { SimpleDateFormat("dd MMMM yyyy", Locale("nl", "NL")) }
    val formattedDate = blog.date?.let { dateFormat.format(it) } ?: "Unknown"

    Box(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(
                start = 24.dp,
                end = 24.dp,
                top = 12.dp,
                bottom = innerPadding.calculateBottomPadding() + 8.dp // bottom nav + extra margin
            )
    ) {
        DrawableImageOrPlaceholder(
            imageName = blog.imageUrl,
            contentDescription = "Image of blog: ${blog.title}",
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp)
                .clip(RoundedCornerShape(12.dp)),
            contentScale = ContentScale.Crop
        )

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 180.dp) // padding replaces offset for correct layout
                .shadow(6.dp, RoundedCornerShape(20.dp))
                .clip(RoundedCornerShape(20.dp))
                .background(MaterialTheme.colorScheme.surface)
                .border(
                    1.dp,
                    color = if (isSystemInDarkTheme())
                        MaterialTheme.colorScheme.primary.copy(alpha = 0.5f)
                    else
                        Color.Transparent,
                    shape = RoundedCornerShape(20.dp)
                )
                .padding(24.dp)
        ) {
            Text(
                text = blog.title,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 0.8.sp,
                lineHeight = 32.sp
            )

            Spacer(modifier = Modifier.height(12.dp))

            Row {
                Text(
                    text = formattedDate,
                    style = MaterialTheme.typography.labelLarge,
                    textAlign = TextAlign.Justify
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Divider(
                color = MaterialTheme.colorScheme.primary.copy(alpha = 0.5f),
                thickness = 1.dp
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = blog.text,
                style = MaterialTheme.typography.bodyLarge,
                fontSize = 14.sp,
                textAlign = TextAlign.Justify
            )
        }
    }
}
