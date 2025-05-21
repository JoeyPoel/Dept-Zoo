package com.example.lionkings.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lionkings.data.api.util.Resource
import com.example.lionkings.viewmodel.ChatbotViewModel

/**
 * Composable screen for interacting with the chatbot.
 *
 * @param viewModel ViewModel providing chatbot logic and state.
 * @param innerPadding Padding from the Scaffold or parent layout.
 *
 * @author Joey van der Poel
 */
@Composable
fun ChatbotScreen(viewModel: ChatbotViewModel, innerPadding: PaddingValues) {
    var userInput by remember { mutableStateOf("") }
    val replyState by viewModel.reply.collectAsState()
    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(innerPadding)
            .padding(16.dp)
    ) {

        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(scrollState)
                .padding(top = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            when (replyState) {
                is Resource.Loading -> {
                    CircularProgressIndicator()
                }

                is Resource.Success -> {
                    val response = (replyState as Resource.Success).data.orEmpty()

                    if (viewModel.lastUserPrompt.isNotBlank()) {
                        // User prompt (left side)
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(end = 48.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .border(1.dp, MaterialTheme.colorScheme.onBackground, RoundedCornerShape(12.dp))
                                .padding(12.dp)
                        ) {
                            Text(
                                text = viewModel.lastUserPrompt,
                                color = MaterialTheme.colorScheme.onBackground
                            )
                        }
                    }

                    // AI response (right side)
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(start = 48.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(MaterialTheme.colorScheme.onBackground)
                            .padding(12.dp)
                    ) {
                        Text(
                            text = response,
                            color = MaterialTheme.colorScheme.background
                        )
                    }
                }

                is Resource.Error -> {
                    Text(
                        text = "Error: ${(replyState as Resource.Error).message ?: "Unknown error"}",
                        color = MaterialTheme.colorScheme.error
                    )
                }

                is Resource.Empty -> {
                    // Show nothing
                }
            }
        }

        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 8.dp)
        ) {
            OutlinedTextField(
                value = userInput,
                onValueChange = { userInput = it },
                label = { Text("Type your question here...") },
                modifier = Modifier.weight(1f)
            )

            Button(
                onClick = {
                    if (userInput.isNotBlank()) {
                        viewModel.sendMessage(userInput)
                        userInput = ""
                    }
                },
                modifier = Modifier.padding(start = 8.dp)
            ) {
                Text("Send")
            }
        }
    }
}
