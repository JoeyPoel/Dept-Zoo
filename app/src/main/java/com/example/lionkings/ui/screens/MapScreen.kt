package com.example.lionkings.ui.screens

import android.content.Context
import android.graphics.*
import android.location.Location
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.compose.ui.zIndex
import androidx.core.content.ContextCompat
import androidx.navigation.NavHostController
import com.example.lionkings.R
import com.example.lionkings.data.api.util.Resource
import com.example.lionkings.data.model.Facility
import com.example.lionkings.data.model.FacilityType
import com.example.lionkings.data.model.MarkerType
import com.example.lionkings.data.model.Zone
import com.example.lionkings.ui.theme.customComposables.FilterBar
import com.example.lionkings.ui.theme.customComposables.SearchBarComponent
import com.example.lionkings.viewmodel.FacilityViewModel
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
import androidx.core.graphics.createBitmap
import com.example.lionkings.ui.theme.customComposables.DrawableImageOrPlaceholder
import com.example.lionkings.data.model.AnimalByHabitat
import com.example.lionkings.data.model.HabitatLocation
import com.example.lionkings.viewmodel.AnimalViewModel
import com.example.lionkings.viewmodel.LocationViewModel
import com.mapbox.maps.extension.style.layers.properties.generated.IconAnchor

@Composable
fun MapScreen(navController: NavHostController, innerPadding: PaddingValues, zoneViewModel: ZoneViewModel, habitatViewModel: HabitatViewModel, animalViewModel: AnimalViewModel, facilityViewModel: FacilityViewModel, locationViewModel: LocationViewModel) {
    val context = LocalContext.current
    val mapView = remember { MapView(context) }
    var zoomLevel by remember { mutableStateOf(16.5) }
    var selectedFilter by remember { mutableStateOf<String?>("Zones") }
    var hasMovedToMarker = false
    val allFilterNames = MarkerType.entries.map { it.label }
    var selectedHabitat by habitatViewModel.selectedHabitat
    val userLocation by locationViewModel.locationLiveData.observeAsState()
    val isDarkTheme = isSystemInDarkTheme()
    val animalsResource: Resource<List<AnimalByHabitat>> = animalViewModel.animalsByHabitatResource.observeAsState(Resource.Empty()).value

    // Initialize the ViewModels
    LaunchedEffect(Unit) {
        zoneViewModel.getAllZones()
        facilityViewModel.getAllFacilities()
        habitatViewModel.getAllHabitatLocations()
    }

    // Start location updates
    LaunchedEffect(Unit) {
        locationViewModel.startLocationUpdates()
    }
    // Observe the user location
    LaunchedEffect(selectedFilter) {
        if (selectedFilter == MarkerType.ANIMALS.label) {
            habitatViewModel.getAllHabitats()
        }
    }

    // Add user marker when the user location is available
    LaunchedEffect(userLocation) {
        userLocation?.let {
            if (!hasMovedToMarker) {
                addUserMarker(mapView, it)
                hasMovedToMarker = true
            }
        }
    }

    // Observe the zone and habitat states
    val zoneState = zoneViewModel.zoneState.value
    val habitatState =
        habitatViewModel.habitatLocationResource.observeAsState(Resource.Empty()).value
    val isLoading by remember(zoneState, habitatState, selectedFilter) {
        derivedStateOf {
            when (selectedFilter) {
                MarkerType.ANIMALS.label -> habitatState is Resource.Loading
                MarkerType.ZONES.label, null -> zoneState is Resource.Loading
                else -> false
            }
        }
    }

    val facilityResource: Resource<List<Facility>> =
        facilityViewModel.facilityResource.observeAsState(Resource.Empty()).value
    val selectedFacility = facilityViewModel.selectedFacility.value

    // Add markers to the map based on the selected filter and current state
    LaunchedEffect(zoneState, habitatState, selectedFilter, zoomLevel) {

        mapView.annotations.cleanup()
        userLocation?.let { addUserMarker(mapView, it) }
        facilityViewModel.clearSelectedFacility()

        when (selectedFilter) {
            null, MarkerType.ZONES.label -> {
                if (zoneState is Resource.Success) {
                    zoneState.data?.let { addZoneMarkers(mapView, it) }
                }
            }
            MarkerType.ANIMALS.label -> {
                if (habitatState is Resource.Success) {
                    habitatState.data?.let {
                        addHabitatMarkers(mapView, it, zoomLevel, isDarkTheme) { habitat ->
                            habitatViewModel.selectHabitat(habitat)
                            animalViewModel.getAnimalsByHabitatName(habitat.name!!)
                        }
                    }
                }
            }

            MarkerType.TOILETS.label -> {
                if (facilityResource is Resource.Success) {
                    facilityResource.data?.let { facilities ->
                        val toilets = facilities.filter { it.type == FacilityType.TOILET }
                        addFacilityMarkers(mapView, toilets) { clickedFacility, screenPosition ->
                            facilityViewModel.selectFacility(clickedFacility, screenPosition)
                        }
                    }
                }
            }

            MarkerType.RESTAURANTS.label -> {
                if (facilityResource is Resource.Success) {
                    facilityResource.data?.let { facilities ->
                        val restaurants = facilities.filter { it.type == FacilityType.RESTAURANT }
                        addFacilityMarkers(
                            mapView,
                            restaurants
                        ) { clickedFacility, screenPosition ->
                            facilityViewModel.selectFacility(clickedFacility, screenPosition)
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

    // Show a loading indicator when data is being fetched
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

    Box(modifier = Modifier
        .fillMaxSize()
        .padding(bottom = innerPadding.calculateBottomPadding())
    ) {
        AndroidView(
            factory = {
                val imageFileUrl = getImageFileUrlFromAssets(context, "map_image.png")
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
                        val rasterLayer =
                            RasterLayer("image-layer", "overlay-image").apply { rasterOpacity(0.8) }
                        style.addLayer(rasterLayer)
                    }
                }
            },
            modifier = Modifier.fillMaxSize()
        )

        // The following code is used to show a popup when clicking on a facility marker.
        selectedFacility?.let { data ->
            val density = LocalDensity.current
            Box(
                Modifier
                    .fillMaxSize()
            ) {
                with(density) {
                    FacilityPopup(
                        facility = data.facility,
                        onClose = { facilityViewModel.clearSelectedFacility() },
                        modifier = Modifier
                            .absoluteOffset {
                                IntOffset(
                                    x = data.screenPosition.x.toInt() - 150,
                                    y = data.screenPosition.y.toInt() - 300
                                )
                            }
                    )
                }
            }
        }

        // The following code will update the location of the facility popup when scrolling.
        mapView.mapboxMap.subscribeCameraChanged {
            facilityViewModel.selectedFacility.value?.let { data ->
                val updatedScreenPos = mapView.mapboxMap.pixelForCoordinate(
                    Point.fromLngLat(
                        data.facility.location!!.longitude,
                        data.facility.location.latitude
                    )
                )
                facilityViewModel.selectFacility(data.facility, updatedScreenPos)
            }
        }

        // The following code will close the facility popup when clicking outside.
        mapView.gestures.addOnMapClickListener { point ->
            if (selectedFacility != null) {
                facilityViewModel.clearSelectedFacility()
                true
            } else false
        }

        // Adding the filter and searchbar to the screen.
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
                .padding(end = 16.dp, bottom = 16.dp)
                .align(Alignment.BottomEnd)
        ) {
            ZoomButton(onClick = { updateZoom(zoomLevel + 0.5) }, icon = Icons.Default.Add)
            Spacer(modifier = Modifier.height(12.dp))
            ZoomButton(onClick = { updateZoom(zoomLevel - 0.5) }, icon = Icons.Default.Remove)
        }

        // Show a popup for selecting an animal when a habitat is clicked.
        if (selectedHabitat != null && (animalsResource is Resource.Success || animalsResource is Resource.Empty)) {
            val animals: List<AnimalByHabitat>? = animalsResource.data

            AlertDialog(
                onDismissRequest = { habitatViewModel.clearSelectedHabitat() },
                title = { Text("Kies een dier") },
                text = {
                    when (animalsResource) {
                        is Resource.Empty -> Text("Geen dieren gevonden...")
                        is Resource.Success -> {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .heightIn(max = 400.dp)
                                    .verticalScroll(rememberScrollState())
                            ) {
                                Text(
                                    text = "${selectedHabitat?.name}",
                                    modifier = Modifier.padding(bottom = 8.dp),
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.onSurface,
                                    fontWeight = FontWeight.Bold,


                                )


                                animals?.forEach { animal ->
                                    TextButton(
                                        onClick = {
                                            navController.navigate("animalDetail/${animal.name}")
                                            selectedHabitat = null
                                        },
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(vertical = 6.dp)
                                            .background(
                                                color = MaterialTheme.colorScheme.surface,
                                                shape = RoundedCornerShape(12.dp)
                                            )
                                            .border(
                                                width = 1.dp,
                                                color = MaterialTheme.colorScheme.outline,
                                                shape = RoundedCornerShape(12.dp)
                                            ),
                                        contentPadding = PaddingValues(12.dp),
                                        shape = RoundedCornerShape(12.dp)
                                    ) {
                                        Row(
                                            verticalAlignment = Alignment.CenterVertically,
                                            modifier = Modifier.fillMaxWidth()
                                        ) {
                                            DrawableImageOrPlaceholder(
                                                imageName = animal.imageUrl,
                                                modifier = Modifier
                                                    .size(80.dp)
                                                    .clip(RoundedCornerShape(8.dp)),
                                                contentDescription = "${animal.name} afbeelding",
                                                contentScale = ContentScale.Crop
                                            )
                                            Spacer(modifier = Modifier.width(16.dp))
                                            Text(
                                                text = animal.name?: "Onbekend dier",
                                                style = MaterialTheme.typography.bodyLarge,
                                                modifier = Modifier.weight(1f),
                                                textAlign = TextAlign.Start
                                            )
                                        }
                                    }
                                }
                            }
                        } else -> Text("Geen dieren gevonden...")
                    }
                },

                confirmButton = {},
                dismissButton = {
                    TextButton(
                        onClick = { selectedHabitat = null },
                        modifier = Modifier.fillMaxWidth()
                            .background(
                                color = MaterialTheme.colorScheme.onSurface,
                                shape = RoundedCornerShape(12.dp)
                            ),
                        contentPadding = PaddingValues(start = 0.dp)
                    ) {
                        Text("Annuleren", textAlign = TextAlign.Start, color = MaterialTheme.colorScheme.surface)
                    }
                }
            )
        }
    }
}

/**
 * This composable function creates a zoom button with the specified onClick action and icon.
 * @param onClick The action to perform when the button is clicked.
 * @param icon The icon to display on the button.
 * @author Jasper Schilder
 */
@Composable
fun ZoomButton(onClick: () -> Unit, icon: ImageVector) {
    Card(
        shape = RoundedCornerShape(50),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) {
        IconButton(
            onClick = onClick,
            modifier = Modifier.background(MaterialTheme.colorScheme.surface).size(56.dp)
        ) {
            Icon(imageVector = icon, contentDescription = "zoom button", tint = MaterialTheme.colorScheme.onSurface)
        }
    }
}

/**
 * This function creates a zone marker bitmap with the specified text, background color, and text color.
 * @param context The context of the application.
 * @param text The text to display on the marker.
 * @param backgroundColor The background color of the marker.
 * @param textColor The text color of the marker.
 * @return A Bitmap representing the zone marker.
 * @author Jasper Schilder
 */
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
        setShadowLayer(8f, 4f, 4f, android.graphics.Color.GRAY)
    }

    val borderPaint = Paint().apply {
        color = textColor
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

/**
 * This function will add zone markers to the map.
 * @author Jasper Schilder
 */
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

/**
 * This function retrieves the image file from the assets folder and returns its URL.
 * If the file does not exist in the cache directory, it copies it from the assets folder.
 * @param context The context of the application.
 * @param assetFileName The name of the asset file to retrieve.
 * @return The URL of the image file.
 * @author Jasper Schilder
 */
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

/**
 * This function will add habitat markers to the map.
 * @author Jasper Schilder
 */
fun addHabitatMarkers(
    mapView: MapView,
    habitats: List<HabitatLocation>,
    zoomLevel: Double = 16.0,
    isDarkTheme: Boolean,
    onHabitatClick: (HabitatLocation) -> Unit,
) {
    val annotationApi = mapView.annotations
    val pointAnnotationManager = annotationApi.createPointAnnotationManager()
    val context = mapView.context

    habitats.forEach { habitat ->
        habitat.location?.let { location ->
            val point = Point.fromLngLat(location.longitude, location.latitude)

            // Get marker icon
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

            val finalBitmap = if (zoomLevel > 17 && !habitat.name.isNullOrBlank()) {
                val text = habitat.name

                val textPaint = Paint().apply {
                    color = if (!isDarkTheme) Color.Black.toArgb() else Color.White.toArgb()
                    textSize = 42f
                    typeface = Typeface.DEFAULT_BOLD
                    isAntiAlias = true
                    textAlign = Paint.Align.CENTER
                }
                val padding = 24
                val lineHeight = 44
                val textHeight = lineHeight + padding
                val textWidth = textPaint.measureText(text).toInt() + padding * 2
                val combinedWidth = maxOf(markerBitmap.width, textWidth)
                val combinedHeight = markerBitmap.height + textHeight + padding

                val combinedBitmap = Bitmap.createBitmap(combinedWidth, combinedHeight, Bitmap.Config.ARGB_8888)
                val canvas = Canvas(combinedBitmap)

                val backgroundPaint = Paint().apply {
                    color = if (!isDarkTheme) Color.White.toArgb() else Color.Black.toArgb()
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

                val y = padding / 2 + lineHeight - (textPaint.descent() + textPaint.ascent()) / 2
                canvas.drawText(text, (combinedWidth / 2f), y, textPaint)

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

/**
 * This function will display the markers on the map by their corresponding facility type.
 * @author Rowen Zaal.
 */
private fun addFacilityMarkers(
    mapView: MapView,
    facilities: List<Facility>,
    onClick: (Facility, ScreenCoordinate) -> Unit
) {
    val annotationApi = mapView.annotations
    val pointAnnotationManager = annotationApi.createPointAnnotationManager()
    val context = mapView.context

    facilities.forEach { facility ->
        val location = facility.location ?: return@forEach
        val point = Point.fromLngLat(location.longitude, location.latitude)

        // The following code selects the correct marker icon by checking the facility type.
        val drawableRes = when (facility.type) {
            FacilityType.TOILET -> R.drawable.toilet_marker
            FacilityType.RESTAURANT -> R.drawable.restaurant_marker
            null -> R.drawable.empty_marker
        }

        val markerDrawable = ContextCompat.getDrawable(context, drawableRes)
        val bitmap = markerDrawable?.let {
            val width = 115
            val height = 170
            it.setBounds(0, 0, width, height)
            val bmp = createBitmap(width, height)
            val canvas = Canvas(bmp)
            it.draw(canvas)
            bmp
        } ?: return@forEach

        val annotation = pointAnnotationManager.create(
            PointAnnotationOptions()
                .withPoint(point)
                .withIconImage(bitmap)
                .withIconAnchor(IconAnchor.BOTTOM)
        )

        pointAnnotationManager.addClickListener { clickedAnnotation ->
            if (clickedAnnotation == annotation) {
                val screenPos = mapView.mapboxMap.pixelForCoordinate(point)
                onClick(facility, screenPos)
                true
            } else false
        }
    }
}

@Composable
private fun FacilityPopup(facility: Facility, onClose: () -> Unit, modifier: Modifier) {
    Box(
        modifier = modifier
    ) {
        Card(
            shape = RoundedCornerShape(12.dp),
            elevation = CardDefaults.cardElevation(8.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            modifier = Modifier
                .wrapContentSize()
                .padding(8.dp)
        ) {
            Box(modifier = Modifier.padding(12.dp)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(
                        modifier = Modifier.padding(end = 8.dp)
                    ) {
                        Text(
                            text = facility.name,
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = facility.type.toString().lowercase().replaceFirstChar { it.uppercase() },
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    IconButton(
                        onClick = onClose,
                        modifier = Modifier.size(24.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "Sluiten",
                            tint = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }
        }
    }
}

/**
 * This function will add a user marker to the map based on the user's current location.
 * @author Jasper Schilder.
 */
fun addUserMarker(mapView: MapView, location: Location) {

    val annotationApi = mapView.annotations
    val pointAnnotationManager = annotationApi.createPointAnnotationManager()
    val context = mapView.context

    val userDrawable = ContextCompat.getDrawable(context, R.drawable.location)
    val bitmap = userDrawable?.let {
        val width = 100
        val height = 100
        it.setBounds(0, 0, width, height)
        val bmp = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888, )
        val canvas = Canvas(bmp)
        it.draw(canvas)
        bmp
    } ?: return

    val point = Point.fromLngLat(location.longitude, location.latitude)

    pointAnnotationManager.create(
        PointAnnotationOptions()
            .withPoint(point)
            .withIconImage(bitmap)
            .withIconAnchor(IconAnchor.CENTER)
    )
}
