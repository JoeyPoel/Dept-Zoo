package com.example.lionkings.ui.theme.customComposables

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.example.lionkings.R
import com.example.lionkings.ui.screens.ZooScreens

@Composable
fun BottomNavBar(navController: NavHostController) {
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(90.dp)
            .background(Color.White),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically
    ) {
        val items = listOf(
            ZooScreens.HomeScreen,
            ZooScreens.Map,
            ZooScreens.ActivityScreen,
            ZooScreens.InformationScreen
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
                        .width(if (selected) 90.dp else 64.dp)
                        .height(70.dp)
                        .background(background, shape = RoundedCornerShape(12.dp))
                        .padding(top = 8.dp, bottom = 0.dp),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Image(
                        painter = painterResource(id = getDrawableId(iconName)),
                        contentDescription = when (screen.route) {
                            ZooScreens.HomeScreen.route -> stringResource(R.string.desc_nav_home)
                            ZooScreens.Map.route -> stringResource(R.string.desc_nav_map)
                            ZooScreens.ActivityScreen.route -> stringResource(R.string.desc_nav_activities)
                            ZooScreens.InformationScreen.route -> stringResource(R.string.desc_nav_information)
                            else -> stringResource(id = screen.labelResId)
                        },
                        modifier = Modifier.size(28.dp)
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    val configuration = LocalConfiguration.current
                    val fontScale = configuration.fontScale

                    if (fontScale <= 1.3f) {
                        Text(
                            text = stringResource(id = screen.labelResId),
                            color = contentColor,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold,
                            maxLines = 1
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun getDrawableId(name: String): Int {
    val context = LocalContext.current
    return remember(name) {
        context.resources.getIdentifier(name, "drawable", context.packageName)
    }
}