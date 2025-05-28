package com.example.lionkings.ui.screens

import androidx.compose.foundation.border
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Chat
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.lionkings.data.api.util.Resource
import com.example.lionkings.data.model.Blog
import com.example.lionkings.ui.theme.customComposables.BlogCard
import com.example.lionkings.ui.theme.customComposables.FaqSection
import com.example.lionkings.viewmodel.BlogViewModel
import com.example.lionkings.viewmodel.NewsViewModel

@Composable
fun HomeScreen(
    blogViewModel: BlogViewModel,
    newsViewModel: NewsViewModel,
    navController: NavController,
    innerPadding: PaddingValues
) {
    // Laad de nieuwste blog als het scherm wordt opgebouwd
    LaunchedEffect(Unit) {
        blogViewModel.fetchLatestBlog()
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
            NewsSection(navController)
            Spacer(modifier = Modifier.height(32.dp))

            ActivitiesSection(navController)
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
private fun NewsSection(navController: NavController) {
    // TODO: Code hieronder later weghalen en vervangen met de recente nieuwsberichten composable.
    Text(text = "Nieuws", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
    Text("Nog geen nieuwsberichten gevonden...")
    Button(
        shape = RoundedCornerShape(50),
        onClick = { navController.navigate(ZooScreens.NewsListScreen.route) },
        colors = ButtonDefaults.buttonColors(
            containerColor = MaterialTheme.colorScheme.primary,
            contentColor = MaterialTheme.colorScheme.onPrimary
        ),
    ) {
        Text("Alle nieuwsberichten bekijken")
    }

    Spacer(modifier = Modifier.height(14.dp))
}

@Composable
private fun ActivitiesSection(navController: NavController) {
    Text(text = "Activiteiten vandaag", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)

    // TODO: Code hieronder later weghalen en vervangen met de recente activiteiten composable.
    Text("Nog geen activiteiten gevonden...")
    Button(
        shape = RoundedCornerShape(50),
        onClick = { navController.navigate(ZooScreens.ActivityScreen.route) },
        colors = ButtonDefaults.buttonColors(
            containerColor = MaterialTheme.colorScheme.primary,
            contentColor = MaterialTheme.colorScheme.onPrimary
        ),
    ) {
        Text("Alle activiteiten vandaag")
    }

    Spacer(modifier = Modifier.height(14.dp))
}

@Composable
private fun BlogSection(latestBlog: Resource<Blog>, navController: NavController) {
    /**
     * TODO: Haal de meest recente nieuwsberichten op uit de newsViewModel.
     */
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