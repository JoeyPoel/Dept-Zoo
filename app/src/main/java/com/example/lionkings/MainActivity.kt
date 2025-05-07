package com.example.lionkings

import AnimalScreen
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.lionkings.ui.screens.ActivityScreen
import com.example.lionkings.ui.screens.ActivityDetailScreen
import com.example.lionkings.ui.screens.AnimalsOverviewScreen
import com.example.lionkings.ui.screens.MapScreen
import com.example.lionkings.ui.screens.ZooScreens
import com.example.lionkings.ui.screens.testScreens.InformationScreen
import com.example.lionkings.ui.screens.testScreens.NewsScreen
import com.example.lionkings.ui.screens.testScreens.ZoneScreen
import com.example.lionkings.ui.theme.LionKingsTheme
import com.example.lionkings.ui.theme.customComposables.BaseScreen
import com.example.lionkings.ui.theme.customComposables.BottomNavBar
import com.example.lionkings.viewmodel.ActivityViewModel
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
                NavigationHost(navController = navController)
            }
        }
    }
}

@Composable
fun NavigationHost(
    navController: NavHostController,
) {
    NavHost(
        navController = navController,
        startDestination = ZooScreens.ActivityScreen.route,
    ) {
        composable(ZooScreens.Map.route) {
            BaseScreen(
                bottomBar = { BottomNavBar(navController) }
            ) { padding ->
                MapScreen(
                    navController = navController,
                    innerPadding = padding
                )
            }
        }
        composable(ZooScreens.Overview.route) {
            BaseScreen(
                title = "Dierenoverzicht",
                navController = navController,
                bottomBar = { BottomNavBar(navController) }
            ) { padding ->
                AnimalsOverviewScreen(
                    navController = navController,
                    innerPadding = padding
                )
            }

        }
        composable(ZooScreens.TestAnimalScreen.route) {
            val viewModel = AnimalViewModel()

            BaseScreen(
                title = "Test Zoek Dieren",
                navController = navController,
                bottomBar = { BottomNavBar(navController) }
            ) { padding ->
                AnimalScreen(
                    viewModel = viewModel,
                    innerPadding = padding
                )
            }
        }
        composable(ZooScreens.TestZoneScreen.route) {
            val viewModel = ZoneViewModel()

            BaseScreen(
                title = "Zone Finder",
                navController = navController,
                bottomBar = { BottomNavBar(navController) },
            ) { padding ->
                ZoneScreen(
                    viewModel = viewModel,
                    innerPadding = padding
                )
            }
        }
        composable(ZooScreens.TestNewsScreen.route) {
            val viewModel: NewsViewModel = viewModel()
            NewsScreen(
                viewModel = viewModel
            )
        }
        composable(ZooScreens.TestInformationScreen.route) {
            val viewModel: InformationViewModel = viewModel()

            BaseScreen(
                title = "Test Informatie Scherm",
                navController = navController,
                bottomBar = { BottomNavBar(navController) }
            ) { padding ->
                InformationScreen(
                    viewModel = viewModel,
                    innerPadding = padding
                )
            }

        }
        composable(ZooScreens.ActivityScreen.route) {
            val viewModel: ActivityViewModel = viewModel()

            BaseScreen(
                title = "Activiteiten Vandaag",
                navController = navController,
                bottomBar = { BottomNavBar(navController) },
                actionIcon = Icons.Default.CalendarToday,
            ) { padding ->
                ActivityScreen(
                    viewModel = viewModel,
                    navController = navController,
                    innerPadding = padding
                )
            }
        }
        composable(ZooScreens.ActivityDetailScreen.route) {
            BaseScreen(
                title = "Activiteit Details",
                navController = navController,
                bottomBar = { BottomNavBar(navController) }
            ) {
                padding ->
                ActivityDetailScreen(
                    innerPadding = padding
                )
            }
        }
    }
}