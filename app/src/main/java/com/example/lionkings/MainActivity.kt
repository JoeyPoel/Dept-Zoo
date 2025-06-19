package com.example.lionkings
import com.google.firebase.messaging.FirebaseMessaging
import android.util.Log

import AnimalScreen
import android.content.pm.PackageManager
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.NotificationsNone
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.core.app.ActivityCompat
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.lionkings.ui.screens.ActivityScreen
import com.example.lionkings.ui.screens.ActivityDetailScreen
import com.example.lionkings.ui.screens.AnimalDetailScreen
import com.example.lionkings.ui.screens.AnimalsOverviewScreen
import com.example.lionkings.ui.screens.MapScreen
import com.example.lionkings.ui.screens.NewsDetailScreen
import com.example.lionkings.ui.screens.NewsListScreen
import com.example.lionkings.ui.screens.ZooScreens
import com.example.lionkings.ui.screens.AnimalRecognitionScreen
import com.example.lionkings.ui.screens.BlogDetailScreen
import com.example.lionkings.ui.screens.ChatbotScreen
import com.example.lionkings.ui.screens.HomeScreen
import com.example.lionkings.ui.screens.testScreens.NewsScreen
import com.example.lionkings.ui.screens.testScreens.ZoneScreen
import com.example.lionkings.ui.theme.LionKingsTheme
import com.example.lionkings.ui.theme.customComposables.BottomNavBar
import com.example.lionkings.ui.theme.customComposables.TopAppBar
import com.example.lionkings.viewmodel.ActivityViewModel
import com.example.lionkings.viewmodel.AnimalRecognitionViewModel
import com.example.lionkings.viewmodel.AnimalViewModel
import com.example.lionkings.viewmodel.BlogViewModel
import com.example.lionkings.viewmodel.ChatbotViewModel
import com.example.lionkings.viewmodel.InformationViewModel
import com.example.lionkings.viewmodel.NewsViewModel
import com.example.lionkings.viewmodel.ZoneViewModel
import com.example.lionkings.ui.screens.NotificationScreen
import androidx.lifecycle.ViewModelProvider
import com.example.lionkings.ui.screens.InformationScreen
import com.example.lionkings.viewmodel.FacilityViewModel
import com.example.lionkings.viewmodel.HabitatViewModel
import com.example.lionkings.viewmodel.LocationViewModel
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationServices
import android.Manifest


class MainActivity : ComponentActivity() {
    private lateinit var fusedLocationClient: FusedLocationProviderClient

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        fusedLocationClient = LocationServices.getFusedLocationProviderClient(this)

        enableEdgeToEdge()

        //START: Firebase message Token ophalen en loggen
        FirebaseMessaging.getInstance().token.addOnCompleteListener { task ->
            if (task.isSuccessful) {
                val token = task.result
                Log.d("FCM", "FCM-token: $token")
                // saving token in firebase
                val db = com.google.firebase.firestore.FirebaseFirestore.getInstance()
                val tokenData = hashMapOf("token" to token)
                db.collection("UserTokens").document(token).set(tokenData)
            } else {
                Log.w("FCM", "Token ophalen mislukt", task.exception)
            }
        }
        //END: Firebase message Token ophalen en loggen

        val activityViewModel: ActivityViewModel = ViewModelProvider(this)[ActivityViewModel::class.java]

        setContent {
            LionKingsTheme {
                val navController = rememberNavController()
                MainScaffold(navController = navController, activityViewModel = activityViewModel)
            }
        }

        getLastKnownLocation() // ← now called in correct context
    }

    private fun getLastKnownLocation() {
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this, arrayOf(Manifest.permission.ACCESS_FINE_LOCATION), 1001)
            return
        }
    }
}
@Composable
fun MainScaffold(navController: NavHostController, activityViewModel: ActivityViewModel) {
    val currentBackStackEntry = navController.currentBackStackEntryAsState()
    val currentRoute = currentBackStackEntry.value?.destination?.route
    val animalName = currentBackStackEntry.value?.arguments?.getString("animalName")

    val animalViewModel: AnimalViewModel = viewModel()
    val zoneViewModel: ZoneViewModel = viewModel()
    val newsViewModel: NewsViewModel = viewModel()
    val informationViewModel: InformationViewModel = viewModel()
    val animalRecognitionViewModel: AnimalRecognitionViewModel = viewModel()
    val blogViewModel: BlogViewModel = viewModel()
    val habitatViewModel: HabitatViewModel = viewModel()
    val chatBotViewModel: ChatbotViewModel = viewModel()
    val facilityViewModel: FacilityViewModel = viewModel()
    val LocationViewModel: LocationViewModel = viewModel()

    val title = when (currentRoute?.substringBefore("?")) {
        ZooScreens.TestZoneScreen.route -> "Zone Finder"
        ZooScreens.ActivityScreen.route -> "Activiteiten"
        ZooScreens.ActivityDetailScreen.route -> "Activiteit"
        ZooScreens.Overview.route -> "Dierenoverzicht"
        ZooScreens.TestInformationScreen.route -> "Test Informatie Scherm"
        ZooScreens.TestAnimalScreen.route -> "Test Zoek Dieren"
        ZooScreens.NewsListScreen.route -> "Nieuwsberichten"
        ZooScreens.NewsDetailScreen.route -> "Nieuwsbericht"
        ZooScreens.AnimalRecogntionScreen.route -> "Wat is dit dier?"
        ZooScreens.AnimalDetailScreen.route -> animalName ?: "Dier Details"
        ZooScreens.HomeScreen.route -> "Lion Kings"
        ZooScreens.BlogDetailScreen.route -> "Blog"
        ZooScreens.ChatbotScreen.route -> "Uw Virtuele Gids"
        ZooScreens.NotificationScreen.route -> "Meldingen"
        ZooScreens.InformationScreen.route -> "Informatie"
        else -> null
    }

    val actionIcon = when (currentRoute) {
        ZooScreens.ActivityScreen.route -> Icons.Default.Notifications
        ZooScreens.ActivityDetailScreen.route -> Icons.Default.NotificationsNone
        ZooScreens.HomeScreen.route -> Icons.Default.CameraAlt
        ZooScreens.Overview.route -> Icons.Default.CameraAlt
        ZooScreens.ChatbotScreen.route -> Icons.Default.CameraAlt
        else -> null
    }

    val actionIconDescription = when (currentRoute) {
        ZooScreens.ActivityScreen.route -> "Notificaties"
        ZooScreens.ActivityDetailScreen.route -> "Notificatie bel"
        ZooScreens.HomeScreen.route -> "Dier Herkenning AI"
        ZooScreens.Overview.route -> "Dier Herkenning AI"
        ZooScreens.ChatbotScreen.route -> "Dier Herkenning AI"
        else -> null
    }

    // Lambda voor actie bij klikken op actionIcon
    val actionIconClick: (() -> Unit)? = when (currentRoute) {
        ZooScreens.ActivityScreen.route -> {
            {
                navController.navigate(ZooScreens.NotificationScreen.route)
            }
        }
        ZooScreens.ActivityDetailScreen.route -> {
            {
                activityViewModel.selectedActivity.value?.id?.let { id ->
                    activityViewModel.setNotificationsEnabled(id, true)
                }
            }
        }
        ZooScreens.Overview.route -> {
            {
                navController.navigate(ZooScreens.AnimalRecogntionScreen.route)
            }
        }
        ZooScreens.ChatbotScreen.route -> {
            {
                navController.navigate(ZooScreens.AnimalRecogntionScreen.route)
            }
        }
        ZooScreens.HomeScreen.route -> {
            {
                navController.navigate(ZooScreens.AnimalRecogntionScreen.route)
            }
        }
        else -> null
    }

    val showBack = navController.previousBackStackEntry != null

    Scaffold(
        topBar = {
            if (title != null) {
                TopAppBar(
                    title = title,
                    showBackButton = showBack,
                    onBackClick = { navController.popBackStack() },
                    actionIcon = actionIcon,
                    actionIconDescription = actionIconDescription,
                    onActionClick = actionIconClick
                )
            }
        },
        bottomBar = {
            BottomNavBar(navController = navController)
        }
    ) { innerPadding ->
        NavigationHost(
            navController = navController,
            innerPadding = innerPadding,
            animalViewModel = animalViewModel,
            zoneViewModel = zoneViewModel,
            newsViewModel = newsViewModel,
            informationViewModel = informationViewModel,
            activityViewModel = activityViewModel,
            animalRecognitionViewModel = animalRecognitionViewModel,
            blogViewmodel = blogViewModel,
            habitatViewModel = habitatViewModel,
            chatbotViewModel = chatBotViewModel,
            facilityViewModel = facilityViewModel,
            locationViewModel= LocationViewModel
        )
    }
}

@Composable
fun NavigationHost(
    navController: NavHostController,
    innerPadding: PaddingValues,
    animalViewModel: AnimalViewModel,
    zoneViewModel: ZoneViewModel,
    habitatViewModel: HabitatViewModel,
    newsViewModel: NewsViewModel,
    informationViewModel: InformationViewModel,
    activityViewModel: ActivityViewModel,
    animalRecognitionViewModel: AnimalRecognitionViewModel,
    blogViewmodel: BlogViewModel,
    chatbotViewModel: ChatbotViewModel,
    facilityViewModel: FacilityViewModel,
    locationViewModel: LocationViewModel
) {
    NavHost(
        navController = navController,
        startDestination = ZooScreens.HomeScreen.route,
    ) {
        composable(ZooScreens.Map.route) {
            MapScreen(
                navController = navController,
                innerPadding = innerPadding,
                zoneViewModel = zoneViewModel,
                habitatViewModel = habitatViewModel,
                animalViewModel = animalViewModel,
                facilityViewModel = facilityViewModel,
                locationViewModel = locationViewModel
            )
        }
        composable(ZooScreens.Overview.route) {
            AnimalsOverviewScreen(
                navController = navController,
                innerPadding = innerPadding,
                animalViewModel = animalViewModel,
                zoneViewModel = zoneViewModel
            )
        }
        composable(ZooScreens.TestAnimalScreen.route) {
            AnimalScreen(
                viewModel = animalViewModel,
                innerPadding = innerPadding
            )
        }
        composable(ZooScreens.TestZoneScreen.route) {
            ZoneScreen(
                viewModel = zoneViewModel,
                innerPadding = innerPadding
            )
        }
        composable(ZooScreens.TestNewsScreen.route) {
            NewsScreen(
                viewModel = newsViewModel
            )
        }
        composable(ZooScreens.NewsListScreen.route) {
            NewsListScreen(
                viewModel = newsViewModel,
                navController = navController,
                innerPadding = innerPadding
            )
        }
        composable(ZooScreens.NewsDetailScreen.route) {
            NewsDetailScreen(
                viewModel = newsViewModel,
                innerPadding = innerPadding
            )
        }
        composable(ZooScreens.ActivityScreen.route) {
            ActivityScreen(
                viewModel = activityViewModel,
                navController = navController,
                innerPadding = innerPadding
            )
        }
        composable(ZooScreens.ActivityDetailScreen.route) {
            ActivityDetailScreen(
                viewModel = activityViewModel,
                innerPadding = innerPadding
            )
        }
        composable(ZooScreens.AnimalRecogntionScreen.route) {
            AnimalRecognitionScreen(
                viewModel = animalRecognitionViewModel,
                innerPadding = innerPadding,
                navController = navController
            )
        }
        composable(ZooScreens.ChatbotScreen.route) {
            ChatbotScreen(
                viewModel = chatbotViewModel,
                innerPadding = innerPadding
                )
        }
        composable(ZooScreens.HomeScreen.route) {
            HomeScreen(
                blogViewModel = blogViewmodel,
                newsViewModel = newsViewModel,
                activityViewModel = activityViewModel,
                navController = navController,
                innerPadding = innerPadding
            )
        }
        composable(ZooScreens.InformationScreen.route) {
            InformationScreen(
                viewModel = informationViewModel,
                category = String.toString(),
                innerPadding = innerPadding
            )
        }
        composable(
            route = ZooScreens.BlogDetailScreen.route,
            arguments = listOf(navArgument("blogId") { type = NavType.StringType })
        ) { backStackEntry ->
            BlogDetailScreen(
                viewModel = blogViewmodel,
                backStackEntry = backStackEntry,
                innerPadding = innerPadding
            )
        }
        composable(
            route = ZooScreens.AnimalDetailScreen.route,
            arguments = listOf(navArgument("animalName") { type = NavType.StringType })
        ) { backStackEntry ->
            val animalName = backStackEntry.arguments?.getString("animalName") ?: ""
            animalViewModel.searchAnimalByName(animalName)
            AnimalDetailScreen(
                viewModel = animalViewModel,
                backStackEntry = backStackEntry,
                innerPadding = innerPadding
            )
        }
        composable(ZooScreens.NotificationScreen.route) {
            NotificationScreen(
                navController = navController,
                innerPadding = innerPadding
            )
        }
    }
}