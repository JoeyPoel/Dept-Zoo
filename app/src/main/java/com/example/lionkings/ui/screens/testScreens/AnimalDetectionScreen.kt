package com.example.lionkings.ui.screens.testScreens

import android.net.Uri
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.result.launch
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import coil.compose.rememberAsyncImagePainter
import com.example.lionkings.data.api.util.Resource
import com.example.lionkings.viewmodel.AnimalRecognitionViewModel

@Composable
fun AnimalDetectionScreen(viewModel: AnimalRecognitionViewModel, innerPadding: PaddingValues) {
    val context = LocalContext.current
    var imageUri by remember { mutableStateOf<Uri?>(null) }
    val resultState by viewModel.detectedAnimal.collectAsState()

    // Camera launcher
    val cameraLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.TakePicturePreview()
    ) { bitmap ->
        bitmap?.let {
            viewModel.detectAnimal(it, context) // <-- uses Bitmap overload
        }
    }

    // Request CAMERA permission launcher
    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { isGranted: Boolean ->
        if (isGranted) {
            cameraLauncher.launch(null)
        } else {
            Toast.makeText(context, "Camera-toestemming geweigerd", Toast.LENGTH_SHORT).show()
        }
    }

    // Gallery picker
    val imagePickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        imageUri = uri
        uri?.let {
            viewModel.detectAnimal(it, context) // <-- uses Uri overload
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(innerPadding)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        imageUri?.let {
            Image(
                painter = rememberAsyncImagePainter(it),
                contentDescription = "Gekozen afbeelding",
                modifier = Modifier
                    .size(250.dp)
                    .padding(bottom = 16.dp)
            )
        }

        when (resultState) {
            is Resource.Loading -> {
                CircularProgressIndicator(modifier = Modifier.padding(16.dp))
            }
            is Resource.Success -> {
                Text(
                    text = "Herkenning: ${(resultState as Resource.Success).data}",
                    modifier = Modifier.padding(16.dp)
                )
            }
            is Resource.Error -> {
                Text(
                    text = "Fout: ${(resultState as Resource.Error).message}",
                    modifier = Modifier.padding(16.dp),
                    color = MaterialTheme.colorScheme.error
                )
            }
            else -> {}
        }

        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            Button(onClick = { permissionLauncher.launch(android.Manifest.permission.CAMERA) }) {
                Text(text = "Maak een foto")
            }

            Button(onClick = { imagePickerLauncher.launch("image/*") }) {
                Text(text = "Kies een afbeelding")
            }
        }
    }
}
