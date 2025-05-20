package com.example.lionkings.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lionkings.data.api.util.Resource
import com.example.lionkings.viewmodel.ChatbotViewModel

@Composable
fun ChatbotScreen(viewModel: ChatbotViewModel) {
    var userInput by remember { mutableStateOf("") }
    val replyState by viewModel.reply.collectAsState()
    val scrollState = rememberScrollState()

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Column(
            modifier = Modifier
                .padding(16.dp)
                .verticalScroll(scrollState),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Artis Virtuele Gids",
                style = MaterialTheme.typography.headlineMedium.copy(
                    fontWeight = FontWeight.Bold,
                    fontSize = 24.sp
                )
            )

            OutlinedTextField(
                value = userInput,
                onValueChange = { userInput = it },
                label = { Text("Typ je vraag hier...") },
                modifier = Modifier.fillMaxWidth()
            )

            Button(
                onClick = {
                    if (userInput.isNotBlank()) {
                        viewModel.sendMessage(userInput)
                        userInput = ""
                    }
                },
                modifier = Modifier.align(Alignment.End)
            ) {
                Text("Verstuur")
            }

            when (replyState) {
                is Resource.Loading -> {
                    CircularProgressIndicator()
                }

                is Resource.Success -> {
                    val response = (replyState as Resource.Success).data
                    if (!response.isNullOrBlank()) {
                        Divider()
                        Text(
                            text = "Antwoord:",
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold)
                        )
                        Text(
                            text = response,
                            style = MaterialTheme.typography.bodyLarge
                        )
                    }
                }

                is Resource.Error -> {
                    Divider()
                    Text(
                        text = "Fout:",
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold),
                        color = MaterialTheme.colorScheme.error
                    )
                    Text(
                        text = (replyState as Resource.Error).message ?: "Onbekende fout",
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.error
                    )
                }

                is Resource.Empty -> {
                    // Toon niks of een placeholder
                }
            }
        }
    }
}
