package com.example.lionkings.ui.screens


import android.Manifest
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.focusable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.Alignment
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.platform.LocalContext
import com.example.lionkings.data.api.util.showTestNotification
import com.example.lionkings.data.model.Notification
import com.example.lionkings.repository.NotificationRepository
import java.util.UUID

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NotificationScreen(navController: NavController, innerPadding: PaddingValues) {
    // TODO Temporarily placed here to test notifications. Move to global entry point when notifications backend is live
    val context = LocalContext.current
    val launcher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        if (isGranted) {
            context.showTestNotification("Toestemming gegeven", "Je zult nu meldingen ontvangen.")
        }
    }
    LaunchedEffect(Unit) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            launcher.launch(Manifest.permission.POST_NOTIFICATIONS)
        }
        // Voeg testmelding toe via repo
        val repo = NotificationRepository()
        repo.addNotification(
            Notification(
                id = UUID.randomUUID().toString(),
                title = "Testmelding",
                message = "Test toegevoegd via NotificationScreen",
                timestamp = com.google.firebase.Timestamp.now(),
                isRead = false,
                activityId = null
            )
        )
    }




    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(innerPadding)
            .padding(horizontal = 24.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.Start
    ) {
        //TODO remove this when the backend of the notification feature is done. This is a temporary option to test this feature on the frontend :)
        Button(
            onClick = {
                context.showTestNotification("Testmelding", "Dit is een lokale testnotificatie.")
            },
            modifier = Modifier.padding(bottom = 16.dp)
        ) {
            Text("Toon testmelding")
        }
        val notifications = listOf(
            Triple("Nieuw dier toegevoegd", "Er is een nieuwe leeuw geboren in het park.", "5 min geleden"),
            Triple("Voedertijd update", "De voedertijd van de olifanten is gewijzigd.", "1 uur geleden"),
            Triple("Evenement morgen", "Vergeet het voedermoment met giraffen niet!", "Gelezen")
        )



        notifications.forEachIndexed { index, (title, description, time) ->
            Box(
                modifier = Modifier
                    .padding(bottom = 12.dp)
                    .semantics {
                        contentDescription = "Notificatie: $title. ${if (time != "Gelezen") "Ongelezen bericht" else "Bericht is al gelezen"}. $description. ${if (time != "Gelezen") time else "1 dag geleden"}"
                    }
                    .focusable()
                    .clickable {}
            ) {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .then(
                            if (MaterialTheme.colorScheme.background.luminance() > 0.5f) Modifier
                            else Modifier.shadow(6.dp, shape = MaterialTheme.shapes.medium, ambientColor = Color.White, spotColor = Color.White)
                        ),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surface
                    ),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                    shape = MaterialTheme.shapes.medium
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.Top,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.weight(1f)
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = title,
                                        modifier = Modifier.semantics { heading() },
                                        fontWeight = if (time != "Gelezen") FontWeight.Bold else FontWeight.Normal,
                                        fontSize = 16.sp,
                                        color = MaterialTheme.colorScheme.onBackground
                                    )
                                    if (time != "Gelezen") {
                                        Box(
                                            modifier = Modifier
                                                .size(8.dp)
                                                .background(MaterialTheme.colorScheme.primary, shape = CircleShape)
                                        )
                                    }
                                }
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = description,
                                    fontSize = 14.sp,
                                    color = MaterialTheme.colorScheme.onBackground
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = if (time != "Gelezen") time else "1 dag geleden",
                                    fontSize = 12.sp,
                                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}