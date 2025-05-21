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
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lionkings.data.api.util.Resource
import com.example.lionkings.ui.theme.customComposables.ChatBotSearch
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
    var lastUserMessage by remember { mutableStateOf<String?>(null) }
    val conversationState by viewModel.conversation.collectAsState()
    val scrollState = rememberScrollState()
    val focusRequester = remember { FocusRequester() }

    // Automatically scroll to bottom on new message
    LaunchedEffect(conversationState) {
        scrollState.animateScrollTo(scrollState.maxValue)
    }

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
                is Resource.Success, is Resource.Loading -> {
                    val messages: List<Pair<String, String>> = when (conversationState) {
                        is Resource.Success -> conversationState.data ?: emptyList()
                        is Resource.Loading<*> -> {
                            @Suppress("UNCHECKED_CAST")
                            (conversationState.data as? List<Pair<String, String>>) ?: emptyList()
                        }
                        else -> emptyList()
                    }

                    // Reset last user message when AI response received
                    if (conversationState is Resource.Success) {
                        lastUserMessage = null
                    }

                    messages.forEach { (user, ai) ->
                        // User message (right side)
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(start = 48.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(MaterialTheme.colorScheme.onBackground)
                                .padding(12.dp)
                        ) {
                            Text(
                                text = user,
                                color = MaterialTheme.colorScheme.background
                            )
                        }

                        // AI message (left side)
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
                                .background(MaterialTheme.colorScheme.background)
                                .padding(12.dp)
                        ) {
                            Text(
                                text = ai,
                                color = MaterialTheme.colorScheme.onBackground
                            )
                        }
                    }

                    if (conversationState is Resource.Loading) {
                        lastUserMessage?.let { msg ->
                            // Show last user message (right side)
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(start = 48.dp)
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(MaterialTheme.colorScheme.onBackground)
                                    .padding(12.dp)
                            ) {
                                Text(
                                    text = msg,
                                    color = MaterialTheme.colorScheme.background
                                )
                            }
                        }

                        // Typing indicator (left side)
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
                                .background(MaterialTheme.colorScheme.background)
                                .padding(12.dp)
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                CircularProgressIndicator(
                                    modifier = Modifier
                                        .size(16.dp)
                                        .padding(end = 8.dp),
                                    strokeWidth = 2.dp
                                )
                                Text(
                                    text = "Artis-gids is aan het typen...",
                                    color = MaterialTheme.colorScheme.onBackground
                                )
                            }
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

        ChatBotSearch(
            query = userInput,
            onQueryChange = { userInput = it },
            onSearch = {
                if (it.isNotBlank()) {
                    userInput = it
                    lastUserMessage = it
                    viewModel.sendMessage(it)
                    userInput = ""
                }
            },
            onFocus = { focusRequester.requestFocus() },
            focusRequester = focusRequester,
            maxHeight = 150.dp
        )
    }
}
