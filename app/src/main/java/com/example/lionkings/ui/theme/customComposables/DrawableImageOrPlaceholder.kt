package com.example.lionkings.ui.theme.customComposables

import android.annotation.SuppressLint
import android.content.Context
import androidx.compose.foundation.Image
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import com.example.lionkings.R

/**
 * This composable compares the image name string with the drawable images and shows an image.
 * If a match was found, it shows the related image. Otherwise it shows a placeholder image.
 * @author Rowen Zaal.
 */
@Composable
fun DrawableImageOrPlaceholder(
    imageName: String?,
    modifier: Modifier = Modifier,
    contentDescription: String? = null,
    contentScale: ContentScale = ContentScale.Crop
) {
    val context = LocalContext.current
    val imageResId = getDrawableResIdByName(context, imageName)

    Image(
        painter = painterResource(id = imageResId),
        contentDescription = contentDescription,
        modifier = modifier,
        contentScale = contentScale
    )
}

/**
 * Used the SuppressLint to disable the warning on the getIdentifier function.
 * This is because the we retrieve a string from firestore, to search for the related drawable image.
 */
@SuppressLint("DiscouragedApi")
private fun getDrawableResIdByName(context: Context, imageName: String?): Int {
    if (imageName.isNullOrBlank()) return R.drawable.placeholder

    val nameWithoutExtension = imageName.substringBeforeLast(".")
    val resId = context.resources.getIdentifier(nameWithoutExtension, "drawable", context.packageName)

    return if (resId != 0) resId else R.drawable.placeholder
}