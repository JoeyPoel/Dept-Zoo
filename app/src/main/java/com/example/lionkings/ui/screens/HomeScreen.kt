package com.example.lionkings.ui.screens

import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Chat
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material.icons.filled.Category
import androidx.compose.material.icons.filled.NotificationsNone
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.lionkings.R
import com.example.lionkings.data.api.util.Resource
import com.example.lionkings.data.api.util.formatTimeRange
import com.example.lionkings.data.model.Blog
import com.example.lionkings.data.model.News
import com.example.lionkings.ui.theme.customComposables.BlogCard
import com.example.lionkings.ui.theme.customComposables.DrawableImageOrPlaceholder
import com.example.lionkings.ui.theme.customComposables.FaqSection
import com.example.lionkings.viewmodel.BlogViewModel
import com.example.lionkings.viewmodel.NewsViewModel
import com.example.lionkings.viewmodel.ActivityViewModel
import com.example.lionkings.data.model.Activity

@Composable
fun HomeScreen(
    blogViewModel: BlogViewModel,
    newsViewModel: NewsViewModel,
    activityViewModel: ActivityViewModel,
    navController: NavController,
    innerPadding: PaddingValues
) {
    // Laad de nieuwste blog als het scherm wordt opgebouwd
    LaunchedEffect(Unit) {
        blogViewModel.fetchLatestBlog()
        activityViewModel.loadLatestActivity()
    }

    val latestBlog by blogViewModel.latestBlog.collectAsState()
    val scrollState = rememberScrollState()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(innerPadding)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(scrollState)
                .padding(horizontal = 24.dp, vertical = 12.dp)
        ) {
            NewsSection(navController, newsViewModel)
            Spacer(modifier = Modifier.height(32.dp))

            ActivitiesSection(navController, activityViewModel)
            Spacer(modifier = Modifier.height(32.dp))

            BlogSection(latestBlog, navController)
            Spacer(modifier = Modifier.height(32.dp))

            FaqSection(faqList)
        }

        FloatingActionButton(
            onClick = { navController.navigate(ZooScreens.ChatbotScreen.route) },
            shape = RoundedCornerShape(16.dp),
            containerColor = MaterialTheme.colorScheme.surface,
            contentColor = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(16.dp)
                .then(
                    if (isSystemInDarkTheme()) Modifier.border(
                        width = 2.dp,
                        color = MaterialTheme.colorScheme.onSurface,
                        shape = RoundedCornerShape(16.dp)
                    ) else Modifier
                )
        ) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.Chat,
                contentDescription = "Chatbot openen",
                tint = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}

@Composable
private fun NewsSection(navController: NavController, newsViewModel: NewsViewModel) {
    val latestNews by newsViewModel.latestNews.collectAsState()

    Column {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = "Laatste nieuws",
                fontWeight = FontWeight.Bold,
                fontSize = 20.sp
            )

            Spacer(modifier = Modifier.weight(1f))

            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.clickable { navController.navigate(ZooScreens.NewsListScreen.route) }
            ) {
                Text(
                    text = "Lees meer",
                    fontSize = 16.sp,
                )

                Icon(
                    painter = painterResource(id = R.drawable.ic_arrow_right),
                    contentDescription = "Pijl naar rechts",
                    modifier = Modifier
                        .size(15.dp)
                        .padding(start = 4.dp)
                )
            }
        }
    }


    Spacer(modifier = Modifier.height(12.dp))

        when (latestNews) {
            is Resource.Loading -> CircularProgressIndicator()
            is Resource.Success -> {
                val newsList = (latestNews as Resource.Success<List<News>>).data
                if (!newsList.isNullOrEmpty()) {
                    LazyRow {
                        items(newsList) { news ->
                            LatestNewsCard(
                                news = news,
                                onClick = {
                                    newsViewModel.selectNewsItem(news)
                                    navController.navigate(ZooScreens.NewsDetailScreen.route)
                                }
                            )
                        }
                    }
                } else {
                    Text("Geen nieuws beschikbaar.")
                }
            }
            is Resource.Error -> Text("Fout bij laden: ${(latestNews as Resource.Error).message}")
            is Resource.Empty -> Text("Geen nieuws beschikbaar.")
        }
        Spacer(modifier = Modifier.height(14.dp))
    }

@Composable
fun LatestNewsCard(news: News, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .width(280.dp)
            .padding(end = 12.dp)
            .height(340.dp),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainer
        )
    ) {
        Column(modifier = Modifier.padding(16.dp)) {

            DrawableImageOrPlaceholder(
                imageName = news.image,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(160.dp)
                    .clip(RoundedCornerShape(12.dp)),
                contentDescription = "Afbeelding van nieuws"
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = news.title ?: "Geen titel",
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                color = MaterialTheme.colorScheme.onSurface,
                maxLines = 1,
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = news.description ?: "Geen beschrijving",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = onClick,
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = MaterialTheme.colorScheme.onPrimary
                ),
                shape = RoundedCornerShape(50),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Lees meer")
            }
        }
    }
}


@Composable
private fun ActivitiesSection(navController: NavController, activityViewModel: ActivityViewModel = androidx.lifecycle.viewmodel.compose.viewModel()) {
    val latestActivities by activityViewModel.latestActivity.collectAsState()

    Column {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = "Activiteiten vandaag",
                fontWeight = FontWeight.Bold,
                fontSize = 20.sp
            )

            Spacer(modifier = Modifier.weight(1f))

            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.clickable { navController.navigate(ZooScreens.ActivityScreen.route) }
            ) {
                Text(
                    text = "Bekijk meer",
                    fontSize = 16.sp,
                )

                Icon(
                    painter = painterResource(id = R.drawable.ic_arrow_right),
                    contentDescription = "Pijl naar rechts",
                    modifier = Modifier
                        .size(15.dp)
                        .padding(start = 4.dp)
                )
            }
        }
        Spacer(modifier = Modifier.height(12.dp))

        when (latestActivities) {
            is Resource.Loading<*> -> CircularProgressIndicator()
            is Resource.Success<*> -> {
                val activities = (latestActivities as Resource.Success<List<Activity>>).data
                if (activities  != null) {
                    if (activities.isNotEmpty()) {
                        Column {
                            activities.take(3).forEach { activity ->
                                ActivityItem(activity = activity) {
                                    activityViewModel.selectActivity(activity)
                                    navController.navigate(ZooScreens.ActivityDetailScreen.route)
                                }
                            }
                        }

                    } else {
                        Text("Geen activiteiten voor vandaag.")
                    }
                }
            }
            is Resource.Error<*> -> Text("Fout bij laden: ${(latestActivities as Resource.Error<*>).message}")
            is Resource.Empty<*> -> Text("Geen activiteiten beschikbaar.")
        }
    }
}

@Composable
private fun ActivityItem(
    activity: Activity,
    onActivityClick: (Activity) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onActivityClick(activity) }
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            DrawableImageOrPlaceholder(
                imageName = activity.image,
                contentDescription = "Afbeelding van ${activity.title}",
                modifier = Modifier
                    .size(80.dp)
                    .clip(RoundedCornerShape(12.dp)),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.width(24.dp))

            Column(
                modifier = Modifier.weight(1f),
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.Category,
                        contentDescription = "Categorie",
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = activity.category.name,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.secondary,
                        fontWeight = FontWeight.SemiBold,
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = activity.title,
                    fontSize = 20.sp,
                    letterSpacing = 0.8.sp
                )

                Spacer(modifier = Modifier.height(8.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.AccessTime,
                            contentDescription = "Tijd",
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = formatTimeRange(activity.dateTime, activity.durationInMinutes),
                            style = MaterialTheme.typography.labelMedium
                        )
                    }

                    Icon(
                        imageVector = Icons.Default.NotificationsNone,
                        contentDescription = "Melding",
                        modifier = Modifier.size(24.dp)
                    )
                }
            }
        }
        HorizontalDivider(
            color = MaterialTheme.colorScheme.primary.copy(alpha = 0.5f),
            thickness = 1.dp,
            modifier = Modifier.padding(vertical = 18.dp)
        )
    }
}

@Composable
private fun BlogSection(latestBlog: Resource<Blog>, navController: NavController) {
    Text(
        text = "Uitgelicht",
        style = MaterialTheme.typography.titleLarge,
        fontWeight = FontWeight.Bold
    )

    Spacer(modifier = Modifier.height(14.dp))

    when (latestBlog) {
        is Resource.Success -> {
            val blog = latestBlog.data
            if (blog != null) {
                BlogCard(
                    blog = blog,
                    navController = navController
                )
            } else {
                Text("Geen blog gevonden.")
            }
        }
        is Resource.Error -> Text("Fout: ${latestBlog.message}")
        is Resource.Empty -> Text("Geen blog beschikbaar.")
        is Resource.Loading -> {
            // Reserveert ruimte zodat layout stabiel blijft
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(380.dp),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        }
    }
}

private val faqList = listOf(
    "Wat zijn de openingstijden van de dierentuin?" to "De dierentuin is dagelijks geopend van 9:00 tot 18:00 uur.",
    "Mag ik mijn hond meenemen?" to "Huisdieren zijn niet toegestaan, met uitzondering van geregistreerde hulphonden.",
    "Waar kan ik tickets kopen?" to "Tickets kunnen online worden gekocht via onze website of aan de kassa bij de ingang.",
    "Zijn er eet- en drinkgelegenheden binnen de dierentuin?" to "Ja, er zijn meerdere cafés en restaurants verspreid over het park.",
    "Is de dierentuin toegankelijk voor mindervaliden?" to "Ja, de dierentuin is rolstoelvriendelijk en er zijn rolstoelen te huur bij de ingang."
)