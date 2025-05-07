package com.example.lionkings

import AnimalScreen
import androidx.compose.material3.*
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.text.font.FontWeight
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.lionkings.ui.screens.ActivityScreen
import androidx.navigation.compose.currentBackStackEntryAsState
import com.example.lionkings.ui.screens.ActivityDetailScreen
import com.example.lionkings.ui.screens.AnimalsOverviewScreen
import com.example.lionkings.ui.screens.MapScreen
import com.example.lionkings.ui.screens.NewsDetailScreen
import com.example.lionkings.ui.screens.NewsListScreen
import com.example.lionkings.ui.screens.ZooScreens
import com.example.lionkings.ui.screens.testScreens.AnimalDetectionScreen
import com.example.lionkings.ui.screens.testScreens.InformationScreen
import com.example.lionkings.ui.screens.testScreens.NewsScreen
import com.example.lionkings.ui.screens.testScreens.ZoneScreen
import com.example.lionkings.ui.theme.LionKingsTheme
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
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    bottomBar = {
                        BottomNavBar(navController = navController)
                    },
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
        startDestination = ZooScreens.AnimalDetectionScreen.route,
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
        composable(ZooScreens.NewsListScreen.route) {
            val viewModel: NewsViewModel = viewModel()
            NewsListScreen(
                viewModel = viewModel,
                navController
            )
        }
//        composable(ZooScreens.NewsDetailScreen.route) {
//            val viewModel: NewsViewModel = viewModel()
//            NewsDetailScreen(
//                viewModel = viewModel
//            )
//        }
        composable(ZooScreens.ActivityScreen.route) {
            val viewModel: ActivityViewModel = viewModel()
            ActivityScreen(
                viewModel = viewModel,
                navController = navController
            )
        }
        composable(ZooScreens.AnimalDetectionScreen.route) {
            val viewModel: AnimalRecognitionViewModel = viewModel()
            AnimalDetectionScreen(
                viewModel = viewModel
            )
        }
        composable(ZooScreens.ActivityDetailScreen.route) {
            ActivityDetailScreen()
        }
    }
}

@Composable
fun BottomNavBar(navController: NavHostController) {
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(72.dp)
            .background(Color.White),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically
    ) {
        val items = listOf(
            ZooScreens.TestZoneScreen,
            ZooScreens.Map,
            ZooScreens.ActivityScreen,
            ZooScreens.Overview
        )

        items.forEach { screen ->
            val selected = currentRoute == screen.route
            val iconName = screen.iconName(selected)
            val background = screen.backgroundColor(selected)
            val contentColor = screen.contentColor(selected)

            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .clickable { navController.navigate(screen.route) },
                contentAlignment = Alignment.Center
            ) {
                Column(
                    modifier = Modifier
                        .width(64.dp)
                        .height(56.dp)
                        .background(background, shape = RoundedCornerShape(12.dp))
                        .padding(top = 8.dp, bottom = 0.dp),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Image(
                        painter = painterResource(id = getDrawableId(iconName)),
                        contentDescription = when (screen.route) {
                            ZooScreens.TestZoneScreen.route -> stringResource(R.string.desc_nav_home)
                            ZooScreens.Map.route -> stringResource(R.string.desc_nav_map)
                            ZooScreens.ActivityScreen.route -> stringResource(R.string.desc_nav_activities)
                            ZooScreens.Overview.route -> stringResource(R.string.desc_nav_overview)
                            else -> stringResource(id = screen.labelResId)
                        },
                        modifier = Modifier.size(24.dp)
                    )
                    Spacer(modifier = Modifier.height(1.dp))
                    Text(
                        text = stringResource(id = screen.labelResId),
                        color = contentColor,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

@Composable
fun getDrawableId(name: String): Int {
    val context = LocalContext.current
    return remember(name) {
        context.resources.getIdentifier(name, "drawable", context.packageName)
    }
}
