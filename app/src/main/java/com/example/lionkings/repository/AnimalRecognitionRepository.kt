package com.example.lionkings.repository

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
import android.util.Log
import androidx.navigation.NavController
import com.example.lionkings.data.api.util.Resource
import com.example.lionkings.ui.screens.ZooScreens
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.tensorflow.lite.Interpreter
import java.io.FileInputStream
import java.nio.ByteBuffer
import java.nio.ByteOrder
import java.nio.MappedByteBuffer
import java.nio.channels.FileChannel

class AnimalRecognitionRepository {

    private val labels = listOf(
        "Giraffe", "Kangaroe", "Leeuw", "Neushoorn", "Olifant",
        "Pinguïn", "Tijger", "Zebra"
    )

    /**
     * Loads the TFLite model file from the app's assets folder.
     * This function opens the model file and returns it as a mapped byte buffer.
     * @param context The application context used to access the assets.
     * @return A MappedByteBuffer containing the TFLite model.
     * @throws IOException If there is an error loading the model file.
     */
    private fun loadModelFile(context: Context): MappedByteBuffer {
        val fileDescriptor = context.assets.openFd("final_model.tflite")
        val inputStream = FileInputStream(fileDescriptor.fileDescriptor)
        val fileChannel = inputStream.channel
        return fileChannel.map(
            FileChannel.MapMode.READ_ONLY,
            fileDescriptor.startOffset,
            fileDescriptor.declaredLength
        )
    }

    /**
     * Detects the animal in the provided image and returns the prediction result.
     * It preprocesses the image, runs the model, and returns the result through a callback.
     * @param imageUri The URI of the image to analyze, if available.
     * @param bitmap The Bitmap image to analyze, if available.
     * @param context The application context used to access the image.
     * @param onResult A callback function to return the result (either success or error).
     * @throws Exception If there is an error during the image analysis or model inference.
     */
    suspend fun detectAnimal(
        imageUri: Uri?,
        bitmap: Bitmap?,
        context: Context,
        navController: NavController,
        onResult: (Resource<String>) -> Unit
    ) {
        try {
            val actualBitmap: Bitmap? = when {
                bitmap != null -> bitmap
                imageUri != null -> BitmapFactory.decodeStream(context.contentResolver.openInputStream(imageUri))
                else -> null
            }

            if (actualBitmap == null) {
                onResult(Resource.Error("Geen geldige afbeelding gevonden."))
                return
            }

            val resizedBitmap = Bitmap.createScaledBitmap(actualBitmap, 224, 224, true)
            val input = preprocessImage(resizedBitmap)

            val interpreter = Interpreter(loadModelFile(context))
            val output = Array(1) { FloatArray(labels.size) }

            interpreter.run(input, output)

            val prediction = output[0]
            val bestIdx = prediction.indices.maxByOrNull { prediction[it] } ?: -1
            val confidence = if (bestIdx != -1) prediction[bestIdx] else 0f

            val resultText: String

            if (bestIdx != -1 && confidence >= 0.60f) {
                val label = labels[bestIdx]
                resultText = "Het model heeft met ${(confidence * 100).toInt()}% zekerheid een $label geidentificeerd. " +
                        "U wordt naar de detailpagina van $label genavigeerd.)"

                // Navigeer op de main thread
                withContext(Dispatchers.Main) {
                    navController.navigate("animalDetail/$label")
                    onResult(Resource.Success(resultText))
                }
            } else {
                resultText = "Ik kon geen dier met voldoende zekerheid herkennen."
                withContext(Dispatchers.Main) {
                    onResult(Resource.Success(resultText))
                }
            }


            onResult(Resource.Success(resultText))

        } catch (e: Exception) {
            Log.e("AnimalRecognition", "Failed to process image", e)
            onResult(Resource.Error("Er ging iets mis bij het analyseren van de foto."))
        }
    }



    /**
     * Preprocesses the image to match the model's expected input format.
     * This function resizes the image and converts pixel values to a byte buffer format.
     * @param bitmap The Bitmap image to preprocess.
     * @return A ByteBuffer containing the processed image data.
     */
    private fun preprocessImage(bitmap: Bitmap): ByteBuffer {
        val inputImageSize  = 224
        val inputChannels   = 3
        val bytesPerChannel = 4

        // 1) Zorg voor directe allocatie
        val inputBuffer = ByteBuffer
            .allocateDirect(inputImageSize * inputImageSize * inputChannels * bytesPerChannel)
            .order(ByteOrder.nativeOrder())

        // 2) Haal alle pixels op als ints
        val intValues = IntArray(inputImageSize * inputImageSize)
        bitmap.getPixels(
            intValues, 0,
            inputImageSize, 0, 0,
            inputImageSize, inputImageSize
        )

        // 3) GEEN deling door 255: gebruik pixel-waarden 0–255 direct
        for (pixel in intValues) {
            val r = (pixel shr 16 and 0xFF).toFloat()
            val g = (pixel shr 8  and 0xFF).toFloat()
            val b = (pixel         and 0xFF).toFloat()

            inputBuffer.putFloat(r)
            inputBuffer.putFloat(g)
            inputBuffer.putFloat(b)
        }

        inputBuffer.rewind()
        return inputBuffer
    }
}
