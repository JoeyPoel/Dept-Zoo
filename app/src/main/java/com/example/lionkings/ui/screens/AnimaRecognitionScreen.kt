package com.example.lionkings.ui.screens

import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.net.Uri
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.result.launch
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.navigation.NavController
import coil.compose.rememberAsyncImagePainter
import com.example.lionkings.data.api.util.Resource
import com.example.lionkings.ui.theme.customComposables.CustomButton
import com.example.lionkings.ui.theme.customComposables.DrawableImageOrPlaceholder
import com.example.lionkings.viewmodel.AnimalRecognitionViewModel

@Composable
fun AnimalRecognitionScreen(
    viewModel: AnimalRecognitionViewModel,
    innerPadding: PaddingValues,
    navController: NavController
) {
    val context = LocalContext.current
    var imageUri by remember { mutableStateOf<Uri?>(null) }
    var capturedImage by remember { mutableStateOf<Bitmap?>(null) }
    val resultState by viewModel.detectedAnimal.collectAsState()

    var hasCameraPermission by remember {
        mutableStateOf(
            ContextCompat.checkSelfPermission(
                context, android.Manifest.permission.CAMERA
            ) == PackageManager.PERMISSION_GRANTED
        )
    }

    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted -> hasCameraPermission = granted }

    val cameraLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.TakePicturePreview()
    ) { bitmap ->
        if (bitmap != null) {
            capturedImage = bitmap
        }
    }

    // Once a bitmap is captured, start recognition
    LaunchedEffect(capturedImage) {
        capturedImage?.let {
            viewModel.detectAnimal(null, it, context, navController)
        }
    }

    val imagePickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        imageUri = uri
        uri?.let {
            viewModel.detectAnimal(it, null, context, navController)
        }
    }

    // Show toast on success and then reset
    LaunchedEffect(resultState) {
        if (resultState is Resource.Success) {
            val message = "Herkenning: ${(resultState as Resource.Success).data}"
            Toast.makeText(context, message, Toast.LENGTH_LONG).show()
            viewModel.resetDetectedAnimal()
        }
    }

    BoxWithConstraints(
        modifier = Modifier
            .fillMaxSize()
            .padding(innerPadding)
    ) {
        val imageSize = if (maxHeight < 700.dp) 250.dp else 400.dp

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(24.dp),
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Maak een foto of kies een afbeelding van een dier. De AI probeert te herkennen welk dier er op staat.",
                style = MaterialTheme.typography.titleMedium,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(bottom = 24.dp)
            )

            // Dynamisch geschaalde afbeelding
            when {
                capturedImage != null -> Image(
                    bitmap = capturedImage!!.asImageBitmap(),
                    contentDescription = "Foto genomen met camera",
                    modifier = Modifier
                        .size(imageSize)
                        .clip(RoundedCornerShape(12.dp)),
                    contentScale = ContentScale.Crop
                )

                imageUri != null -> Image(
                    painter = rememberAsyncImagePainter(imageUri),
                    contentDescription = "Afbeelding van het gekozen dier",
                    modifier = Modifier
                        .size(imageSize)
                        .clip(RoundedCornerShape(12.dp)),
                    contentScale = ContentScale.Crop
                )

                else -> DrawableImageOrPlaceholder(
                    imageName = "monkeygroupselfie.png",
                    contentDescription = "Afbeelding van een aap die een selfie neemt",
                    modifier = Modifier
                        .size(imageSize)
                        .clip(RoundedCornerShape(12.dp)),
                    contentScale = ContentScale.Crop
                )
            }

            Spacer(modifier = Modifier.height(32.dp))

            CustomButton(
                text = "Selecteer afbeelding",
                onClick = { imagePickerLauncher.launch("image/*") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(16.dp))

            CustomButton(
                text = "Maak een foto",
                onClick = {
                    if (hasCameraPermission) {
                        cameraLauncher.launch()
                    } else {
                        permissionLauncher.launch(android.Manifest.permission.CAMERA)
                    }
                },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(32.dp))

            when (resultState) {
                is Resource.Loading -> CircularProgressIndicator()
                is Resource.Error -> Text(
                    text = "AI kon het dier niet identificeren",
                    color = MaterialTheme.colorScheme.error,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(top = 16.dp)
                )

                else -> {}
            }
        }
    }
}