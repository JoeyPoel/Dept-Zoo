package com.example.lionkings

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
import com.example.lionkings.ui.screens.testScreens.InformationScreen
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
import com.example.lionkings.viewmodel.FacilityViewModel
import com.example.lionkings.viewmodel.HabitatViewModel
import com.example.lionkings.viewmodel.LocationViewModel
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationServices
import android.Manifest
import android.location.Location
import android.util.Log

class MainActivity : ComponentActivity() {
    private lateinit var fusedLocationClient: FusedLocationProviderClient

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        fusedLocationClient = LocationServices.getFusedLocationProviderClient(this)

        enableEdgeToEdge()
        setContent {
            LionKingsTheme {
                val navController = rememberNavController()
                MainScaffold(navController = navController)
            }
        }

        getLastKnownLocation() // ← now called in correct context
    }

    private fun getLastKnownLocation() {
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this, arrayOf(Manifest.permission.ACCESS_FINE_LOCATION), 1001)
            return
        }

        fusedLocationClient.lastLocation
            .addOnSuccessListener { location: Location? ->
                location?.let {
                    Log.d("LOCATION", "Lat: ${it.latitude}, Lon: ${it.longitude}")
                }
            }
    }
}
@Composable
fun MainScaffold(navController: NavHostController) {
    val currentBackStackEntry = navController.currentBackStackEntryAsState()
    val currentRoute = currentBackStackEntry.value?.destination?.route
    val animalName = currentBackStackEntry.value?.arguments?.getString("animalName")

    val animalViewModel: AnimalViewModel = viewModel()
    val zoneViewModel: ZoneViewModel = viewModel()
    val newsViewModel: NewsViewModel = viewModel()
    val informationViewModel: InformationViewModel = viewModel()
    val activityViewModel: ActivityViewModel = viewModel()
    val animalRecognitionViewModel: AnimalRecognitionViewModel = viewModel()
    val blogViewModel: BlogViewModel = viewModel()
    val habitatViewModel: HabitatViewModel = viewModel()
    val chatBotViewModel: ChatbotViewModel = viewModel()
    val facilityViewModel: FacilityViewModel = viewModel()
    val LocationViewModel: LocationViewModel = viewModel()

    val title = when (currentRoute?.substringBefore("?")) {
        ZooScreens.TestZoneScreen.route -> "Zone Finder"
        ZooScreens.ActivityScreen.route -> "Activiteiten Vandaag"
        ZooScreens.ActivityDetailScreen.route -> "Activiteit"
        ZooScreens.Overview.route -> "Dierenoverzicht"
        ZooScreens.TestInformationScreen.route -> "Test Informatie Scherm"
        ZooScreens.TestAnimalScreen.route -> "Test Zoek Dieren"
        ZooScreens.NewsListScreen.route -> "Nieuwsberichten"
        ZooScreens.NewsDetailScreen.route -> "Nieuwsbericht"
        ZooScreens.AnimalRecogntionScreen.route -> "Dier Herkenning AI"
        ZooScreens.AnimalDetailScreen.route -> animalName ?: "Dier Details"
        ZooScreens.HomeScreen.route -> "Lion Kings"
        ZooScreens.BlogDetailScreen.route -> "Blog"
        ZooScreens.ChatbotScreen.route -> "Uw Virtuele Gids"
        ZooScreens.NotificationScreen.route -> "Meldingen"
        else -> null
    }

    val actionIcon = when (currentRoute) {
        ZooScreens.ActivityScreen.route -> Icons.Default.CalendarToday
        ZooScreens.ActivityDetailScreen.route -> Icons.Default.NotificationsNone
        ZooScreens.HomeScreen.route -> Icons.Default.CameraAlt
        ZooScreens.Overview.route -> Icons.Default.CameraAlt
        ZooScreens.ChatbotScreen.route -> Icons.Default.CameraAlt
        else -> null
    }

    val actionIconDescription = when (currentRoute) {
        ZooScreens.ActivityScreen.route -> "Kalender"
        ZooScreens.ActivityDetailScreen.route -> "Notificatie bel"
        ZooScreens.HomeScreen.route -> "Dier Herkenning AI"
        ZooScreens.Overview.route -> "Dier Herkenning AI"
        ZooScreens.ChatbotScreen.route -> "Dier Herkenning AI"
        else -> null
    }

    // Lambda voor actie bij klikken op actionIcon
    val actionIconClick: (() -> Unit)? = when (currentRoute) {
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
        composable(ZooScreens.NotificationScreen.route) {
            NotificationScreen(
                navController = navController,
                innerPadding = innerPadding
            )
        }
        composable(ZooScreens.Map.route) {
            MapScreen(
                navController = navController,
                innerPadding = innerPadding,
                zoneViewModel = zoneViewModel,
                habitatViewModel = habitatViewModel,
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
        composable(ZooScreens.TestInformationScreen.route) {
            InformationScreen(
                viewModel = informationViewModel,
                innerPadding = innerPadding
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
                navController = navController,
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
                backStackEntry = backStackEntry
                )
        }
    }
}