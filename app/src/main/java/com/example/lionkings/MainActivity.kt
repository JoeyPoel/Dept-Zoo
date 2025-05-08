package com.example.lionkings

import AnimalScreen
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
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
import com.example.lionkings.ui.screens.testScreens.InformationScreen
import com.example.lionkings.ui.screens.testScreens.NewsScreen
import com.example.lionkings.ui.screens.testScreens.ZoneScreen
import com.example.lionkings.ui.theme.LionKingsTheme
import com.example.lionkings.ui.theme.customComposables.BottomNavBar
import com.example.lionkings.ui.theme.customComposables.TopAppBar
import com.example.lionkings.viewmodel.ActivityViewModel
import com.example.lionkings.viewmodel.AnimalRecognitionViewModel
import com.example.lionkings.viewmodel.AnimalViewModel
import com.example.lionkings.viewmodel.InformationViewModel
import com.example.lionkings.viewmodel.NewsViewModel
import com.example.lionkings.viewmodel.ZoneViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LionKingsTheme {
                val navController = rememberNavController()
                MainScaffold(navController = navController)
            }
        }
    }
}

@Composable
fun MainScaffold(navController: NavHostController) {
    val currentBackStackEntry = navController.currentBackStackEntryAsState()
    val currentRoute = currentBackStackEntry.value?.destination?.route
    val animalName = currentBackStackEntry.value?.arguments?.getString("animalName")

    val title = when (currentRoute?.substringBefore("?")) {
        ZooScreens.TestZoneScreen.route -> "Zone Finder"
        ZooScreens.ActivityScreen.route -> "Activiteiten Vandaag"
        ZooScreens.ActivityDetailScreen.route -> "Activiteit Details"
        ZooScreens.Overview.route -> "Dierenoverzicht"
        ZooScreens.TestInformationScreen.route -> "Test Informatie Scherm"
        ZooScreens.TestAnimalScreen.route -> "Test Zoek Dieren"
        ZooScreens.NewsListScreen.route -> "Nieuwsberichten"
        ZooScreens.NewsDetailScreen.route -> "Nieuws Details"
        ZooScreens.AnimalRecogntionScreen.route -> "Dier Herkenning AI"
        ZooScreens.AnimalDetailScreen.route -> animalName ?: "Dier Details"
        else -> null
    }

    val actionIcon = when (currentRoute) {
        ZooScreens.ActivityScreen.route -> Icons.Default.CalendarToday
        else -> null
    }

    val actionIconDescription = when (currentRoute) {
        ZooScreens.ActivityScreen.route -> "Kalender"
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
                    actionIconDescription = actionIconDescription
                )
            }
        },
        bottomBar = {
            BottomNavBar(navController = navController)
        }
    ) { innerPadding ->
        NavigationHost(
            navController = navController,
            innerPadding = innerPadding
        )
    }
}

@Composable
fun NavigationHost(
    navController: NavHostController,
    innerPadding: PaddingValues
) {
    NavHost(
        navController = navController,
        startDestination = ZooScreens.AnimalRecogntionScreen.route,
    ) {
        composable(ZooScreens.Map.route) {
            MapScreen(
                navController = navController,
                innerPadding = innerPadding
            )
        }
        composable(ZooScreens.Overview.route) {
            AnimalsOverviewScreen(
                navController = navController,
                innerPadding = innerPadding
            )
        }
        composable(ZooScreens.TestAnimalScreen.route) {
            val viewModel = AnimalViewModel()

            AnimalScreen(
                viewModel = viewModel,
                innerPadding = innerPadding
            )
        }
        composable(ZooScreens.TestZoneScreen.route) {
            val viewModel = ZoneViewModel()

            ZoneScreen(
                viewModel = viewModel,
                innerPadding = innerPadding
            )
        }
        composable(ZooScreens.TestNewsScreen.route) {
            val viewModel: NewsViewModel = viewModel()
            NewsScreen(
                viewModel = viewModel
            )
        }
        composable(ZooScreens.TestInformationScreen.route) {
            val viewModel: InformationViewModel = viewModel()

            InformationScreen(
                viewModel = viewModel,
                innerPadding = innerPadding
            )
        }
        composable(ZooScreens.NewsListScreen.route) {
            val viewModel: NewsViewModel = viewModel()

            NewsListScreen(
                viewModel = viewModel,
                navController = navController,
                innerPadding = innerPadding
            )
        }
        composable(ZooScreens.NewsDetailScreen.route) {
            NewsDetailScreen(
                innerPadding = innerPadding
            )
        }
        composable(ZooScreens.ActivityScreen.route) {
            val viewModel: ActivityViewModel = viewModel()

            ActivityScreen(
                viewModel = viewModel,
                navController = navController,
                innerPadding = innerPadding
            )
        }
        composable(ZooScreens.ActivityDetailScreen.route) {
            ActivityDetailScreen(
                innerPadding = innerPadding
            )
        }
        composable(ZooScreens.AnimalRecogntionScreen.route) {
            val viewModel: AnimalRecognitionViewModel = viewModel()

            AnimalRecognitionScreen(
                viewModel = viewModel,
                innerPadding = innerPadding,
                navController = navController
            )
        }
        composable(
            route = ZooScreens.AnimalDetailScreen.route,
            arguments = listOf(navArgument("animalName") { type = NavType.StringType })
        ) { backStackEntry ->
            val animalName = backStackEntry.arguments?.getString("animalName") ?: ""
            val viewModel: AnimalViewModel = viewModel()
            viewModel.searchAnimalByName(animalName)
            AnimalDetailScreen(
                viewModel = viewModel,
                backStackEntry = backStackEntry
                )
        }
    }
}