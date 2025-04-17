package com.example.lionkings.repository

import android.content.Context
import android.net.Uri
import android.speech.tts.TextToSpeech
import android.util.Log
import com.google.mlkit.vision.common.InputImage
import com.google.mlkit.vision.label.ImageLabeling
import com.google.mlkit.vision.label.defaults.ImageLabelerOptions
import java.util.Locale

class AnimalRecognitionRepository {

    fun detectAnimal(imageUri: Uri, context: Context, onResult: (String) -> Unit) {
        try {
            val image = InputImage.fromFilePath(context, imageUri)
            val labeler = ImageLabeling.getClient(ImageLabelerOptions.DEFAULT_OPTIONS)

            labeler.process(image)
                .addOnSuccessListener { labels ->
                    val firstLabel = labels.firstOrNull()
                    val resultText = firstLabel?.text ?: "Ik kon geen dier herkennen."
                    speakText(resultText, context)
                    onResult(resultText)
                }
                .addOnFailureListener {
                    Log.e("AnimalRecognition", "MLKit failed", it)
                    val errorText = "Er ging iets mis bij het analyseren van de foto."
                    speakText(errorText, context)
                    onResult(errorText)
                }

        } catch (e: Exception) {
            Log.e("AnimalRecognition", "Failed to load image or create labeler", e)
            val failText = "De foto kon niet geladen worden."
            speakText(failText, context)
            onResult(failText)
        }
    }


    private fun speakText(text: String, context: Context) {
        Log.d("AnimalRecognition", "Speaking text: $text")

        TextToSpeech(context) { status ->
            if (status == TextToSpeech.SUCCESS) {
                val ttsInner = TextToSpeech(context, null)
                ttsInner.language = Locale("nl", "NL")
                ttsInner.speak(text, TextToSpeech.QUEUE_FLUSH, null, null)
                Log.d("AnimalRecognition", "TextToSpeech initialized and speaking.")
            } else {
                Log.e("AnimalRecognition", "TextToSpeech initialization failed.")
            }
        }
    }
}
