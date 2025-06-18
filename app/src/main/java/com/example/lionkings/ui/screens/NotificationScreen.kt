package com.example.lionkings.ui.screens

import android.Manifest
import android.os.Build
import android.util.Log
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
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
import androidx.compose.ui.text.style.TextOverflow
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

    // shows which notifications already shown
    val shownNotifications = remember { mutableStateListOf<String>() }

    LaunchedEffect(notifications) {
        val now = Timestamp.now()
        val fifteenMinutesAfter = Timestamp(now.seconds + 15 * 60, now.nanoseconds)

        Log.d("NotificationDebug", "Alle notificaties: ${notifications.map { it.title to it.timestamp }}")

        notifications.forEach { notification ->
            Log.d("NotificationDebug", "Check melding: ${notification.title} op ${notification.timestamp.toDate()}")

            if (!notification.read &&
                notification.timestamp >= now &&
                notification.timestamp <= fifteenMinutesAfter &&
                !shownNotifications.contains(notification.id)) {

                Log.d("NotificationDebug", "Toon melding binnen tijdsvenster: ${notification.title} - ${notification.message}")
                context.showTestNotification(notification.title, notification.message)
                shownNotifications.add(notification.id)
            }
        }
    }

    // only showing notifications that are coming up in the next 15 min
    val now = Timestamp.now()
    val fifteenMinutesAfter = Timestamp(now.seconds + 15 * 60, now.nanoseconds)
    val seenActivityIds = mutableSetOf<String>()
    val filteredNotifications = notifications.filter {
        val isInWindow = it.timestamp >= now && it.timestamp <= fifteenMinutesAfter
        val isUnique = !seenActivityIds.contains(it.activityId)
        if (isUnique) seenActivityIds.add(it.activityId)
        Log.d("NotificationDebug", "Filter check: ${it.title} isInWindow=$isInWindow isUnique=$isUnique")
        isInWindow && isUnique
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(innerPadding)
            .padding(horizontal = 24.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.Start
    ) {
        if (filteredNotifications.isEmpty()) {
            Text("Geen meldingen", modifier = Modifier.padding(16.dp))
        } else {
            filteredNotifications.forEach { notification ->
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
                        color = MaterialTheme.colorScheme.onBackground,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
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