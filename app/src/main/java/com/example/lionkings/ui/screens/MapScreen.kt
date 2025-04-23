package com.example.lionkings.ui.screens

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.navigation.NavHostController
import com.example.lionkings.R
import com.example.lionkings.ui.theme.customComposables.CustomLazyRow
import com.example.lionkings.ui.theme.customComposables.SearchBarComponent
import com.mapbox.geojson.Point
import com.mapbox.maps.CameraBoundsOptions
import com.mapbox.maps.CameraOptions
import com.mapbox.maps.MapView
import com.mapbox.maps.Style
import com.mapbox.maps.extension.style.layers.addLayer
import com.mapbox.maps.extension.style.layers.generated.RasterLayer
import com.mapbox.maps.extension.style.layers.generated.backgroundLayer
import com.mapbox.maps.extension.style.layers.properties.generated.Visibility
import com.mapbox.maps.extension.style.sources.addSource
import com.mapbox.maps.extension.style.sources.generated.ImageSource
import com.mapbox.maps.plugin.annotation.annotations
import com.mapbox.maps.plugin.annotation.generated.PointAnnotationOptions
import com.mapbox.maps.plugin.annotation.generated.createPointAnnotationManager
import com.mapbox.maps.plugin.gestures.gestures
import java.io.File
import java.io.FileOutputStream


@Composable
fun MapScreen(navController: NavHostController, innerPadding: PaddingValues) {
    val context = LocalContext.current

    val mapView = remember { MapView(context) }

    var zoomLevel by remember { mutableStateOf(16.0) }

    // Update map camera zoom
    fun updateZoom(newZoom: Double) {
        zoomLevel = newZoom
        mapView.mapboxMap.setCamera(
            CameraOptions.Builder()
                .zoom(zoomLevel)
                .build()
        )
    }

    Box(modifier = Modifier.fillMaxSize()) {
        AndroidView(
            factory = {
                val imageFileUrl = getImageFileUrlFromAssets(context, "map_official_scaled.png")
                val gesturePlugin = mapView.gestures
                gesturePlugin.rotateEnabled = false

                mapView.apply {
                    mapboxMap.loadStyle(Style.STANDARD_EXPERIMENTAL) { style ->
                        mapboxMap.setCamera(
                            CameraOptions.Builder()
                                .center(Point.fromLngLat(4.915, 52.366))
                                .zoom(zoomLevel)
                                .bearing(30.0)
                                .build()
                        )
                        // Remove all existing layers
                        style.styleLayers.forEach { layer ->
                            style.removeStyleLayer(layer.id)
                        }

// Add a new transparent background layer
                        style.addLayer(
                            backgroundLayer("custom-background") {
                                backgroundColor("#d1ebcb") // transparent
                                visibility(Visibility.VISIBLE)
                            }
                        )
                        mapboxMap.setBounds(
                            CameraBoundsOptions.Builder()
                                .minZoom(15.0)
                                .maxZoom(20.0)
                                .build()
                        )
                        val imageSource = ImageSource.Builder("overlay-image")
                            .coordinates(
                                listOf(
                                    listOf(4.913347, 52.369507), //left top
                                    listOf(4.923274, 52.366115), // right top
                                    listOf(4.919923, 52.363165), //right under
                                    listOf(4.910549, 52.366298) // left under 52.36634980186976, 4.91045365271368
                                )
                            )
                            .url(imageFileUrl)
                            .build()

                        style.addSource(imageSource)

                        val rasterLayer = RasterLayer("image-layer", "overlay-image").apply {
                            rasterOpacity(0.8)
                        }

                        style.addLayer(rasterLayer)



                        val drawable = context.getDrawable(R.drawable.map_marker)
                        val bitmap = drawable?.let {
                            val width = it.intrinsicWidth
                            val height = it.intrinsicHeight
                            it.setBounds(0, 0, width, height)
                            val bmp = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888)
                            val canvas = android.graphics.Canvas(bmp)
                            it.draw(canvas)
                            bmp
                        }

                        val annotationApi = mapView.annotations
                        val pointAnnotationManager = annotationApi.createPointAnnotationManager()

                        if (bitmap != null) {
                            val pointAnnotationOptions = PointAnnotationOptions()
                                .withPoint(Point.fromLngLat(  4.917202, 52.366997)) //52.36635175345521, 4.919032085035042
                                .withIconImage(bitmap)

                            pointAnnotationManager.create(pointAnnotationOptions)
                        } else {
                            Log.e("MapScreen", "Failed to decode marker drawable!")
                        }

                    }
                }
            },
            modifier = Modifier.fillMaxSize()
        )

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 40.dp)
        ) {
            val focusRequester = remember { FocusRequester() }
            var searchQuery by remember { mutableStateOf("") }

            SearchBarComponent(
                query = searchQuery,
                onQueryChange = { searchQuery = it },
                onFocus = { navController.navigate(ZooScreens.Overview.route) },
                onSearch = { /* handle search */ },
                focusRequester = focusRequester
            )

            Spacer(modifier = Modifier.height(16.dp))

            val names = listOf("Dieren", "Themagebieden", "Restaurants", "Toilets", "Winkels", "Speeltuinen")
            CustomLazyRow(names = names)
        }

        Column(
            modifier = Modifier
                .padding(16.dp)
                .align(Alignment.BottomEnd)
        ) {
            ZoomButton(
                onClick = { updateZoom(zoomLevel + 0.5) },
                icon = Icons.Default.Add
            )

            Spacer(modifier = Modifier.height(12.dp))

            ZoomButton(
                onClick = { updateZoom(zoomLevel - 0.5) },
                icon = Icons.Default.Remove
            )
        }
    }
}

@Composable
fun ZoomButton(onClick: () -> Unit, icon: ImageVector) {
    Card(
        shape = RoundedCornerShape(50),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) {
        IconButton(
            onClick = onClick,
            modifier = Modifier
                .background(Color.White)
                .size(56.dp)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = Color.Black
            )
        }
    }
}

fun getImageFileUrlFromAssets(context: Context, assetFileName: String): String {
    val file = File(context.cacheDir, assetFileName)

    // Only copy if it doesn't already exist
    if (!file.exists()) {
        context.assets.open(assetFileName).use { input ->
            FileOutputStream(file).use { output ->
                input.copyTo(output)
            }
        }
    }

    return "file://${file.absolutePath}"
}

