package com.example.lionkings.repository

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
import android.speech.tts.TextToSpeech
import android.util.Log
import org.tensorflow.lite.Interpreter
import java.io.FileInputStream
import java.nio.ByteBuffer
import java.nio.ByteOrder
import java.nio.MappedByteBuffer
import java.nio.channels.FileChannel
import java.util.Locale

class AnimalRecognitionRepository {

    private val labels = listOf(
        "Giraffe", "Kangaroo", "Leeuw", "Neushoorn", "Olifant",
        "Penguin", "Tijger", "Zebra"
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

            val input = preprocessImage(resizedBitmap)

            val interpreter = Interpreter(loadModelFile(context))
            val output = Array(1) { FloatArray(labels.size) }

            interpreter.run(input, output)

            val prediction = output[0]
            val bestIdx = prediction.indices.maxByOrNull { prediction[it] } ?: -1
            val confidence = if (bestIdx != -1) prediction[bestIdx] else 0f

            val resultText = if (bestIdx != -1 && confidence >= 0.10f) {
                "${labels[bestIdx]} (zekerheid: ${(confidence * 100).toInt()}%)"
            } else {
                "Ik kon geen dier met voldoende zekerheid herkennen."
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

    private fun preprocessImage(bitmap: Bitmap): ByteBuffer {
        val inputImageSize = 224
        val inputChannels = 3
        val bytePerChannel = 4  // FLOAT32 = 4 bytes

        val resizedBitmap = Bitmap.createScaledBitmap(bitmap, inputImageSize, inputImageSize, true)
        val inputBuffer = ByteBuffer.allocateDirect(inputImageSize * inputImageSize * inputChannels * bytePerChannel)
        inputBuffer.order(ByteOrder.nativeOrder())

        val intValues = IntArray(inputImageSize * inputImageSize)
        resizedBitmap.getPixels(intValues, 0, inputImageSize, 0, 0, inputImageSize, inputImageSize)

        for (pixel in intValues) {
            val r = (pixel shr 16 and 0xFF) / 255.0f
            val g = (pixel shr 8 and 0xFF) / 255.0f
            val b = (pixel and 0xFF) / 255.0f

            inputBuffer.putFloat(r)
            inputBuffer.putFloat(g)
            inputBuffer.putFloat(b)
        }

        inputBuffer.rewind()
        return inputBuffer
    }
}
