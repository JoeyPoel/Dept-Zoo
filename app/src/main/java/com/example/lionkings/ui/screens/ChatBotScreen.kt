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
    val conversationState by viewModel.conversation.collectAsState()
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
                .verticalScroll(scrollState),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            when (conversationState) {
                is Resource.Loading -> {
                    CircularProgressIndicator()
                }


                is Resource.Success -> {
                    val messages = (conversationState as Resource.Success).data.orEmpty()
                    messages.forEach { (user, ai) ->
                        // User message (left)
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(end = 48.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .border(
                                    1.dp,
                                    MaterialTheme.colorScheme.onBackground,
                                    RoundedCornerShape(12.dp)
                                )
                                .padding(12.dp)
                        ) {
                            Text(
                                text = user,
                                color = MaterialTheme.colorScheme.onBackground
                            )
                        }


                        // AI response (right)
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(start = 48.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(MaterialTheme.colorScheme.onBackground)
                                .padding(12.dp)
                        ) {
                            Text(
                                text = ai,
                                color = MaterialTheme.colorScheme.background
                            )
                        }
                    }
                }


                is Resource.Error -> {
                    Text(
                        text = "Fout: ${(conversationState as Resource.Error).message}",
                        color = MaterialTheme.colorScheme.error
                    )
                }


                is Resource.Empty -> {
                    Text(
                        text = "Stel een vraag aan de Artis-gids om te beginnen.",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Medium
                    )
                }
            }
        }


        Spacer(modifier = Modifier.height(8.dp))


        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            OutlinedTextField(
                value = userInput,
                onValueChange = { userInput = it },
                label = { Text("Typ hier je vraag...") },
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
                Text("Verstuur")
            }
        }


        Spacer(modifier = Modifier.height(8.dp))


        Button(
            onClick = { viewModel.clearChat() },
            modifier = Modifier.align(Alignment.CenterHorizontally)
        ) {
            Text("Reset chat")
        }
    }
}
