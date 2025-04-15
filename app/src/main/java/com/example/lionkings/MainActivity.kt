package com.example.lionkings

import AnimalScreen
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.*
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.lionkings.ui.screens.ZoneScreen
import com.example.lionkings.viewmodel.AnimalViewModel
import com.example.lionkings.viewmodel.ZoneViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                val viewModel: AnimalViewModel = viewModel()

                AnimalScreen(
                    viewModel = viewModel
                )
//                val viewModel: ZoneViewModel = viewModel()
//
//                ZoneScreen(
//                    viewModel = viewModel
//                )
            }
        }
    }
}
