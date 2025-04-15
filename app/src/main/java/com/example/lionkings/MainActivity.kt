package com.example.lionkings

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.lionkings.ui.screens.AnimalsOverviewScreen
import com.example.lionkings.ui.screens.MapScreen
import com.example.lionkings.ui.screens.ZooScreens
import com.example.lionkings.ui.theme.LionKingsTheme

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
        startDestination = ZooScreens.Map.route,
    ) {
        composable(ZooScreens.Map.route) {
            MapScreen(navController = navController)
        }
        composable(ZooScreens.Overview.route) {
            AnimalsOverviewScreen(navController = navController)
        }


}
}