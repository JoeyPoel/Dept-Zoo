package com.example.lionkings.ui.screens

import android.content.Context
import android.graphics.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.compose.ui.zIndex
import androidx.core.content.ContextCompat
import androidx.navigation.NavHostController
import com.example.lionkings.R
import com.example.lionkings.data.api.util.Resource
import com.example.lionkings.data.model.Habitat
import com.example.lionkings.data.model.MarkerType
import com.example.lionkings.data.model.Zone
import com.example.lionkings.ui.theme.customComposables.FilterBar
import com.example.lionkings.ui.theme.customComposables.SearchBarComponent
import com.example.lionkings.viewmodel.HabitatViewModel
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

@Composable
fun MapScreen(navController: NavHostController, innerPadding: PaddingValues, zoneViewModel: ZoneViewModel, habitatViewModel: HabitatViewModel) {
    val context = LocalContext.current
    val mapView = remember { MapView(context) }
    var zoomLevel by remember { mutableStateOf(16.5) }
    val textColor = MaterialTheme.colorScheme.primary.toArgb()
    val backgroundColor = MaterialTheme.colorScheme.surface.toArgb()
    var selectedFilter by remember { mutableStateOf<String?>(null) }

    val allFilterNames = MarkerType.entries.map { it.label }

    // New state for clicked habitat
    var selectedHabitat by remember { mutableStateOf<Habitat?>(null) }

    LaunchedEffect(Unit) {
        zoneViewModel.getAllZones()
    }

    LaunchedEffect(selectedFilter) {
        if (selectedFilter == MarkerType.ANIMALS.label) {
            habitatViewModel.getAllHabitats()
        }
    }
    val zoneState = zoneViewModel.zoneState.value
    val habitatState = habitatViewModel.habitatState.value
    val isLoading = when (selectedFilter) {
        MarkerType.ANIMALS.label -> habitatState is Resource.Loading
        MarkerType.ZONES.label, null -> zoneState is Resource.Loading
        else -> false
    }

    LaunchedEffect(zoneState, habitatState, selectedFilter, zoomLevel) {
        mapView.annotations.cleanup()
        when (selectedFilter) {
            null, MarkerType.ZONES.label -> {
                if (zoneState is Resource.Success) {
                    zoneState.data?.let { addZoneMarkers(mapView, it) }
                }
            }
            MarkerType.ANIMALS.label -> {
                if (habitatState is Resource.Success) {
                    habitatState.data?.let {
                        addHabitatMarkers(mapView, it, zoomLevel, textColor, backgroundColor) { habitat ->
                            selectedHabitat = habitat
                        }
                    }
                }
            }
        }
    }

    fun updateZoom(newZoom: Double) {
        zoomLevel = newZoom
        mapView.mapboxMap.setCamera(CameraOptions.Builder().zoom(zoomLevel).build())
    }

    if (isLoading) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0x88000000))
                .zIndex(1f),
            contentAlignment = Alignment.Center
        ) {
            CircularProgressIndicator(color = Color.White)
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        AndroidView(
            factory = {
                val imageFileUrl = getImageFileUrlFromAssets(context, "map_official_scaled.png")
                val gesturePlugin = mapView.gestures
                gesturePlugin.rotateEnabled = false

                mapView.mapboxMap.subscribeCameraChanged {
                    zoomLevel = mapView.mapboxMap.cameraState.zoom
                }

                mapView.apply {
                    mapboxMap.loadStyle(Style.STANDARD) { style ->
                        mapboxMap.setCamera(
                            CameraOptions.Builder()
                                .center(Point.fromLngLat(4.915, 52.366))
                                .zoom(zoomLevel)
                                .bearing(30.0)
                                .build()
                        )

                        style.styleLayers.forEach { layer -> style.removeStyleLayer(layer.id) }

                        style.addLayer(
                            backgroundLayer("custom-background") {
                                backgroundColor("#d1ebcb")
                                visibility(Visibility.VISIBLE)
                            }
                        )

                        mapboxMap.setBounds(
                            CameraBoundsOptions.Builder().minZoom(15.0).maxZoom(20.0).build()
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
                        val rasterLayer = RasterLayer("image-layer", "overlay-image").apply { rasterOpacity(0.8) }
                        style.addLayer(rasterLayer)
                    }
                }
            },
            modifier = Modifier.fillMaxSize()
        )

        Column(modifier = Modifier.fillMaxWidth().padding(top = 40.dp)) {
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
            FilterBar(
                names = allFilterNames,
                selectedFilter = selectedFilter,
                isDataLoaded = zoneState is Resource.Success && habitatState is Resource.Success,
                onSelectionChanged = {
                    selectedFilter = if (selectedFilter == it) null else it
                }
            )
        }

        Column(
            modifier = Modifier
                .padding(end = 16.dp, bottom = innerPadding.calculateBottomPadding() + 16.dp)
                .align(Alignment.BottomEnd)
        ) {
            ZoomButton(onClick = { updateZoom(zoomLevel + 0.5) }, icon = Icons.Default.Add)
            Spacer(modifier = Modifier.height(12.dp))
            ZoomButton(onClick = { updateZoom(zoomLevel - 0.5) }, icon = Icons.Default.Remove)
        }


        selectedHabitat?.let { habitat ->
            AlertDialog(
                onDismissRequest = { selectedHabitat = null },
                title = { Text("Select an animal") },
                text = {
                    Column {
                        habitat.animals.forEach { animal ->
                            TextButton(onClick = {
                                navController.navigate("animalDetail/${animal.name}")
                                selectedHabitat = null
                            }) {
                                Text(animal.name)
                            }
                        }
                    }
                },
                confirmButton = {},
                dismissButton = {
                    TextButton(onClick = { selectedHabitat = null }) {
                        Text("Cancel")
                    }
                }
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
            modifier = Modifier.background(Color.White).size(56.dp)
        ) {
            Icon(imageVector = icon, contentDescription = "zoom button", tint = Color.Black)
        }
    }
}

fun createZoneMarker(context: Context, text: String, backgroundColor: Int, textColor: Int): Bitmap {
    val textPaint = Paint().apply {
        color = textColor
        textSize = 36f
        typeface = Typeface.DEFAULT_BOLD
        textAlign = Paint.Align.LEFT
        isAntiAlias = true
        setShadowLayer(4f, 2f, 2f, android.graphics.Color.DKGRAY) // Add shadow
    }

    val drawableName = text.lowercase().replace(" ", "").replace("-", "")
    val drawableId = context.resources.getIdentifier(drawableName, "drawable", context.packageName)
    val originalIcon = if (drawableId != 0) BitmapFactory.decodeResource(context.resources, drawableId)
    else BitmapFactory.decodeResource(context.resources, android.R.drawable.ic_menu_help)

    val iconSize = 64
    val scaledIcon = Bitmap.createScaledBitmap(originalIcon, iconSize, iconSize, true)

    val padding = 24f
    val textWidth = textPaint.measureText(text)
    val width = (iconSize + textWidth + padding * 3).toInt()
    val height = 80

    val bitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888)
    val canvas = Canvas(bitmap)

    val backgroundPaint = Paint().apply {
        color = backgroundColor
        isAntiAlias = true
        style = Paint.Style.FILL
        setShadowLayer(8f, 4f, 4f, android.graphics.Color.GRAY) // Add background shadow
    }

    val borderPaint = Paint().apply {
        color = textColor // Use textColor for the border
        isAntiAlias = true
        style = Paint.Style.STROKE
        strokeWidth = 6f
    }

    val rect = RectF(0f, 0f, width.toFloat(), height.toFloat())
    canvas.drawRoundRect(rect, 20f, 20f, backgroundPaint)
    canvas.drawRoundRect(rect, 20f, 20f, borderPaint)

    val iconY = (height - iconSize) / 2
    canvas.drawBitmap(scaledIcon, padding, iconY.toFloat(), null)

    val textX = padding * 2 + iconSize
    val textY = height / 2f - (textPaint.descent() + textPaint.ascent()) / 2
    canvas.drawText(text, textX, textY, textPaint)

    return bitmap
}

fun addZoneMarkers(mapView: MapView, zones: List<Zone>) {
    val annotationApi = mapView.annotations
    val pointAnnotationManager = annotationApi.createPointAnnotationManager()
    val context = mapView.context

    zones.forEach { zone ->
        zone.location?.let { location ->
            val point = Point.fromLngLat(location.longitude, location.latitude)
            val color = try {
                android.graphics.Color.parseColor(zone.color ?: "#000000")
            } catch (e: Exception) {
                android.graphics.Color.BLACK
            }
            val textColor = try {
                android.graphics.Color.parseColor(zone.textColor ?: "#FFFFFF")
            } catch (e: Exception) {
                android.graphics.Color.WHITE
            }
            val bitmap = createZoneMarker(context, zone.name, color, textColor)
            val pointAnnotationOptions = PointAnnotationOptions().withPoint(point).withIconImage(bitmap)
            pointAnnotationManager.create(pointAnnotationOptions)
        }
    }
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

fun addHabitatMarkers(
    mapView: MapView,
    habitats: List<Habitat>,
    zoomLevel: Double = 16.0,
    textColor: Int,
    backgroundColor: Int,
    onHabitatClick: (Habitat) -> Unit
) {
    val annotationApi = mapView.annotations
    val pointAnnotationManager = annotationApi.createPointAnnotationManager()
    val context = mapView.context

    habitats.forEach { habitat ->
        habitat.location?.let { location ->
            val point = Point.fromLngLat(location.longitude, location.latitude)

            val markerDrawable = ContextCompat.getDrawable(context, R.drawable.animal_marker)
            val markerBitmap = markerDrawable?.let {
                val width = 130
                val height = 130
                it.setBounds(0, 0, width, height)
                val bmp = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888)
                val canvas = Canvas(bmp)
                it.draw(canvas)
                bmp
            } ?: return@let

            val finalBitmap = if (zoomLevel > 17) {
                val animalNames = habitat.animals.map { it.name }
                val maxVisible = 3
                val visibleAnimals = animalNames.take(maxVisible)
                val remainingCount = animalNames.size - maxVisible

                val lines = if (remainingCount > 0) {
                    visibleAnimals + "+$remainingCount more"
                } else {
                    visibleAnimals
                }

                val textPaint = Paint().apply {
                    color = textColor
                    textSize = 42f
                    typeface = Typeface.DEFAULT_BOLD
                    isAntiAlias = true
                    textAlign = Paint.Align.CENTER
                }

                val padding = 24
                val lineHeight = 44
                val textHeight = lineHeight * lines.size + padding
                val combinedWidth = maxOf(markerBitmap.width, lines.maxOf { textPaint.measureText(it).toInt() } + padding * 2)
                val combinedHeight = markerBitmap.height + textHeight + padding

                val combinedBitmap = Bitmap.createBitmap(combinedWidth, combinedHeight, Bitmap.Config.ARGB_8888)
                val canvas = Canvas(combinedBitmap)

                val backgroundPaint = Paint().apply {
                    color = backgroundColor
                    style = Paint.Style.FILL
                    isAntiAlias = true
                    setShadowLayer(6f, 0f, 3f, Color.Gray.toArgb())
                }

                val rect = RectF(
                    0f,
                    0f,
                    combinedWidth.toFloat(),
                    textHeight.toFloat() + padding
                )
                canvas.drawRoundRect(rect, 20f, 20f, backgroundPaint)

                lines.forEachIndexed { index, line ->
                    val y = padding / 2 + (index + 1) * lineHeight - (textPaint.descent() + textPaint.ascent()) / 2
                    canvas.drawText(line, (combinedWidth / 2f), y, textPaint)
                }

                canvas.drawBitmap(
                    markerBitmap,
                    ((combinedWidth - markerBitmap.width) / 2f),
                    textHeight.toFloat(),
                    null
                )

                combinedBitmap
            } else {
                markerBitmap
            }

            val pointAnnotationOptions = PointAnnotationOptions()
                .withPoint(point)
                .withIconImage(finalBitmap)

            val annotation = pointAnnotationManager.create(pointAnnotationOptions)

            pointAnnotationManager.addClickListener { clicked ->
                if (clicked.id == annotation.id) {
                    onHabitatClick(habitat)
                    true
                } else false
            }
        }
    }
}






