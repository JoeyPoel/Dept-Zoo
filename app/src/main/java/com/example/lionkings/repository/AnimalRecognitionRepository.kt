package com.example.lionkings.repository

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
import android.speech.tts.TextToSpeech
import android.util.Log
import com.example.lionkings.data.api.util.ImageUtils
import com.example.lionkings.utils.ImageUtils
import org.tensorflow.lite.Interpreter
import java.io.FileInputStream
import java.nio.MappedByteBuffer
import java.nio.channels.FileChannel
import java.util.Locale

class AnimalRecognitionRepository {

    private val labels = listOf(
        "Capybara", "Giraffe", "Kangaroo", "Leeuw", "Neushoorn", "Olifant",
        "Penguin", "Schildpad", "Tijger", "Zebra"
    )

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

    fun detectAnimal(imageUri: Uri, context: Context, onResult: (String) -> Unit) {
        try {
            val bitmap = BitmapFactory.decodeStream(context.contentResolver.openInputStream(imageUri))
            val resizedBitmap = Bitmap.createScaledBitmap(bitmap, 224, 224, true)

            val input = ImageUtils.bitmapToFloatArray(resizedBitmap)

            val interpreter = Interpreter(loadModelFile(context))
            val output = Array(1) { FloatArray(labels.size) }

            interpreter.run(input, output)

            val prediction = output[0]
            val bestIdx = prediction.indices.maxByOrNull { prediction[it] } ?: -1
            val resultText = if (bestIdx != -1) {
                labels[bestIdx]
            } else {
                "Ik kon geen dier herkennen."
            }

            speakText(resultText, context)
            onResult(resultText)

        } catch (e: Exception) {
            Log.e("AnimalRecognition", "Failed to process image", e)
            val errorText = "Er ging iets mis bij het analyseren van de foto."
            speakText(errorText, context)
            onResult(errorText)
        }
    }

    private fun speakText(text: String, context: Context) {
        TextToSpeech(context) { status ->
            if (status == TextToSpeech.SUCCESS) {
                val ttsInner = TextToSpeech(context, null)
                ttsInner.language = Locale("nl", "NL")
                ttsInner.speak(text, TextToSpeech.QUEUE_FLUSH, null, null)
            } else {
                Log.e("AnimalRecognition", "TextToSpeech initialization failed.")
            }
        }
    }
}
