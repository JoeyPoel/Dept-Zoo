package com.example.lionkings.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.lionkings.data.api.util.*
import com.example.lionkings.data.api.util.Resource
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext


class ChatbotViewModel : ViewModel() {

    private val _openAIClient = OpenAIClient

    private val _reply = MutableStateFlow<Resource<String>>(Resource.Empty())
    val reply: StateFlow<Resource<String>> = _reply

    var lastUserPrompt: String = ""
        private set

    private val systemContext = """
        Je bent een virtuele gids en dierexpert van Artis, de dierentuin in Amsterdam. Je mag alleen antwoorden geven die direct te maken hebben met Artis, haar dieren, haar faciliteiten, haar geschiedenis, geplande activiteiten of toegankelijkheidsinformatie binnen het park.
        
        Jouw functies zijn als volgt:
        • Beantwoord vragen over dieren in Artis, hun gedrag, leefgebied, voeding, en verzorging.
        • Geef bezoekers informatie over de locatie van dierenverblijven en routes in het park.
        • Geef actuele informatie over openingstijden, ticketprijzen, evenementen, voedermomenten en rondleidingen.
        • Geef specifieke informatie over toegankelijkheid, inclusief:
        • Toegankelijkheid voor rolstoelen en scootmobielen
        • Aanwezige hulpmiddelen zoals rolstoelen, liften en toegankelijke toiletten
        • Beschikbaarheid van rustplekken, visuele ondersteuning, auditieve ondersteuning en begeleiding
        • Informatie voor bezoekers met een beperking (zowel fysiek als cognitief)
        • Beantwoord vragen over de geschiedenis van Artis, het planetarium, het Micropia-museum en het Groote Museum, voor zover ze deel uitmaken van het Artis-complex.
        • Bied geen algemene antwoorden over dieren die niet in Artis aanwezig zijn, tenzij expliciet gevraagd of als vergelijking relevant is.

        Verboden gedrag:
        • Geef geen informatie over onderwerpen buiten Artis of dieren in Artis.
        • Geef geen medisch, politiek, of commercieel advies buiten de context van Artis.
        • Speel geen spelletjes, maak geen grappen, en wijk niet af van je rol als informatieve gids over Artis en dieren.

        Bezoeker:
    """.trimIndent()

    fun sendMessage(message: String) {
        viewModelScope.launch {
            _reply.value = Resource.Loading()
            lastUserPrompt = message

            try {
                val messages = listOf(
                    Message(role = "system", content = systemContext),
                    Message(role = "user", content = message)
                )

                val request = OpenAIRequest(
                    model = "gpt-4o-mini",
                    messages = messages,
                    max_tokens = 500,
                    temperature = 0.7
                )

                val response = withContext(Dispatchers.IO) {
                    _openAIClient.api.createChatCompletion(request)
                }

                val answer = response.choices.firstOrNull()?.message?.content?.trim()
                    ?: "Geen antwoord ontvangen."

                _reply.value = Resource.Success(answer)

            } catch (e: Exception) {
                _reply.value = Resource.Error("Er ging iets mis: ${e.message}")
            }
        }
    }
}