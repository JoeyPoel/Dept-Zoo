package com.example.lionkings.ui.screens

import android.content.Context
import android.graphics.Bitmap
import android.graphics.Canvas
import android.util.Log
import android.view.View
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Place
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.example.lionkings.R
import com.example.lionkings.data.api.util.Resource
import com.example.lionkings.data.model.Zone
import com.example.lionkings.ui.theme.customComposables.CustomLazyRow
import com.example.lionkings.ui.theme.customComposables.SearchBarComponent
import com.example.lionkings.viewmodel.ZoneViewModel
import com.mapbox.geojson.Point
import com.mapbox.maps.*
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

@OptIn(MapboxExperimental::class)
@Composable
fun MapScreen(navController: NavHostController, innerPadding: PaddingValues) {
    val zoneViewModel: ZoneViewModel = viewModel()

    val context = LocalContext.current
    val mapView = remember { MapView(context) }
    var zoomLevel by remember { mutableDoubleStateOf(16.0) }

    LaunchedEffect(Unit) {
        zoneViewModel.getAllZones()
    }

    val zoneState = zoneViewModel.zoneState.value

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

    // Reactively add markers when zones are successfully loaded
    LaunchedEffect(zoneState) {
        if (zoneState is Resource.Success && bitmap != null) {
            zoneState.data?.let { addZoneMarkers(mapView, it, bitmap) }
        }
    }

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

                        style.styleLayers.forEach { layer ->
                            style.removeStyleLayer(layer.id)
                        }

                        style.addLayer(
                            backgroundLayer("custom-background") {
                                backgroundColor("#d1ebcb")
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
                                    listOf(4.913347, 52.369507),
                                    listOf(4.923274, 52.366115),
                                    listOf(4.919923, 52.363165),
                                    listOf(4.910549, 52.366298)
                                )
                            )
                            .url(imageFileUrl)
                            .build()

                        style.addSource(imageSource)

                        val rasterLayer = RasterLayer("image-layer", "overlay-image").apply {
                            rasterOpacity(0.8)
                        }

                        style.addLayer(rasterLayer)

                        Log.d("MapScreen", "Map style loaded")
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
                onSearch = { },
                focusRequester = focusRequester
            )

            Spacer(modifier = Modifier.height(16.dp))

            val names = listOf("Dieren", "Themagebieden", "Restaurants", "Toilets", "Winkels", "Speeltuinen")
            CustomLazyRow(names = names)
        }

        Column(
            modifier = Modifier
                .padding(end = 16.dp, bottom = innerPadding.calculateBottomPadding() + 16.dp)
                .align(Alignment.BottomEnd)
        ){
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
                contentDescription = "zoom button",
                tint = Color.Black
            )
        }
    }
}

@Composable
fun ZoneMarkerView(text: String, color: Color, icon: ImageVector): Bitmap {
    val context = LocalContext.current
    val density = LocalDensity.current

    val view = ComposeView(context).apply {
        setContent {
            Box(
                modifier = Modifier
                    .size(80.dp)
                    .background(color, shape = RoundedCornerShape(12.dp))
                    .border(2.dp, Color.Black, RoundedCornerShape(12.dp)),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(icon, contentDescription = null, tint = Color.White)
                    Text(text, color = Color.White, style = MaterialTheme.typography.labelMedium)
                }
            }
        }
    }

    return view.toBitmap()
}
fun View.toBitmap(): Bitmap {
    measure(
        View.MeasureSpec.makeMeasureSpec(0, View.MeasureSpec.UNSPECIFIED),
        View.MeasureSpec.makeMeasureSpec(0, View.MeasureSpec.UNSPECIFIED)
    )
    layout(0, 0, measuredWidth, measuredHeight)
    val bitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888)
    val canvas = Canvas(bitmap)
    draw(canvas)
    return bitmap
}



fun getImageFileUrlFromAssets(context: Context, assetFileName: String): String {
    val file = File(context.cacheDir, assetFileName)
    if (!file.exists()) {
        context.assets.open(assetFileName).use { input ->
            FileOutputStream(file).use { output ->
                input.copyTo(output)
            }
        }
    }
    return "file://${file.absolutePath}"
}

@Composable
fun addZoneMarkers(mapView: MapView, zones: List<Zone>) {
    val annotationApi = mapView.annotations
    val pointAnnotationManager = annotationApi.createPointAnnotationManager()
    val context = mapView.context

    zones.forEach { zone ->
        zone.location?.let { location ->
            val point = Point.fromLngLat(location.longitude, location.latitude)

            // Parse color string to Color object
            val color = Color(android.graphics.Color.parseColor(zone.color ?: "#FF0000"))

            // Choose a default vector icon
            val icon = Icons.Default.Place

            // Compose marker view to bitmap
            val bitmap = ZoneMarkerView(zone.name, color, icon)

            val pointAnnotationOptions = PointAnnotationOptions()
                .withPoint(point)
                .withIconImage(bitmap)

            pointAnnotationManager.create(pointAnnotationOptions)
        }
    }
}