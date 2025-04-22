package com.example.lionkings

import AnimalScreen
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.lionkings.ui.screens.AnimalsOverviewScreen
import com.example.lionkings.ui.screens.MapScreen
import com.example.lionkings.ui.screens.ZooScreens
import com.example.lionkings.ui.screens.testScreens.ActivityScreen
import com.example.lionkings.ui.screens.testScreens.InformationScreen
import com.example.lionkings.ui.screens.testScreens.NewsScreen
import com.example.lionkings.ui.screens.testScreens.ZoneScreen
import com.example.lionkings.ui.theme.LionKingsTheme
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
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    content = { innerPadding ->
                        NavigationHost(
                            navController = navController,
                            innerPadding = innerPadding
                        )
                    }
                )
            }
        }
    }
}

@Composable
fun NavigationHost(
    navController: NavHostController,
    innerPadding: PaddingValues
) {
    NavHost(
        navController = navController,
        startDestination = ZooScreens.TestActivityScreen.route,
    ) {
        composable(ZooScreens.Map.route) {
            MapScreen(
                navController = navController,
                innerPadding = innerPadding
            )
        }
        composable(ZooScreens.Overview.route) {
            AnimalsOverviewScreen(navController = navController)
        }
        composable(ZooScreens.TestAnimalScreen.route) {
            val viewModel = AnimalViewModel()
            AnimalScreen(
                viewModel = viewModel
            )
        }
        composable(ZooScreens.TestZoneScreen.route) {
            val viewModel = ZoneViewModel()
            ZoneScreen(
                viewModel = viewModel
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
                viewModel = viewModel
            )
        }
        composable(ZooScreens.TestActivityScreen.route) {
            val viewModel: ActivityViewModel = viewModel()
            ActivityScreen(
                viewModel = viewModel
            )
        }
    }
}
