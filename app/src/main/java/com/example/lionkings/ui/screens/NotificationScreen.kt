package com.example.lionkings.ui.screens

import android.Manifest
import android.os.Build
import android.util.Log
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.focusable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.lionkings.data.api.util.showTestNotification
import com.example.lionkings.data.model.Notification
import com.google.firebase.Timestamp
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query
import kotlinx.coroutines.tasks.await

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NotificationScreen(navController: NavController, innerPadding: PaddingValues) {
    val context = LocalContext.current
    val launcher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        if (isGranted) {
            context.showTestNotification("Toestemming gegeven", "Je zult nu meldingen ontvangen.")
        }
    }

    var notifications by remember { mutableStateOf<List<Notification>>(emptyList()) }

    LaunchedEffect(Unit) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            launcher.launch(Manifest.permission.POST_NOTIFICATIONS)
        }

        val db = FirebaseFirestore.getInstance()
        db.collection("Notifications")
            .orderBy("timestamp", Query.Direction.ASCENDING)
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    Log.w("NotificationScreen", "Listen failed.", error)
                    return@addSnapshotListener
                }
                if (snapshot != null) {
                    notifications = snapshot.toObjects(Notification::class.java)
                    Log.d("NotificationScreen", "Aantal notificaties: ${notifications.size}")
                }
            }
    }

    // Houd bij welke notificaties al getoond zijn
    val shownNotifications = remember { mutableStateListOf<String>() }

    LaunchedEffect(notifications) {
        val now = Timestamp.now()
        notifications.forEach { notification ->
            val notificationTime = notification.timestamp
            val fifteenMinutesBefore = Timestamp(notificationTime.seconds - 15 * 60, notificationTime.nanoseconds)

            if (!notification.read &&
                now >= fifteenMinutesBefore &&
                now < notificationTime &&
                !shownNotifications.contains(notification.id)) {

                Log.d("NotificationDebug", "Toon melding 15 min van tevoren: ${notification.title} - ${notification.message}")
                context.showTestNotification(notification.title, notification.message)
                shownNotifications.add(notification.id)
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(innerPadding)
            .padding(horizontal = 24.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.Start
    ) {
        Button(
            onClick = {
                context.showTestNotification("Testmelding", "Dit is een lokale testnotificatie.")
            },
            modifier = Modifier.padding(bottom = 16.dp)
        ) {
            Text("Toon testmelding")
        }

        if (notifications.isEmpty()) {
            Text("Geen meldingen", modifier = Modifier.padding(16.dp))
        } else {
            notifications.forEach { notification ->
                NotificationCard(notification = notification)
            }
        }
    }
}

@Composable
fun NotificationCard(notification: Notification) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 12.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        shape = MaterialTheme.shapes.medium
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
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
                            text = notification.title,
                            modifier = Modifier.semantics { heading() },
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                        if (!notification.read) {
                            Box(
                                modifier = Modifier
                                    .size(8.dp)
                                    .background(MaterialTheme.colorScheme.primary, shape = CircleShape)
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = notification.message,
                        fontSize = 14.sp,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = notification.timestamp.toDate().toString(),
                        fontSize = 12.sp,
                        color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f)
                    )
                }
            }
        }
    }
}