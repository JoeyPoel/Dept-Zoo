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
import com.example.lionkings.ui.theme.customComposables.SearchBarComponent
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
    val focusRequester = remember { FocusRequester() }

    // Automatisch scrollen naar onder bij nieuw bericht
    LaunchedEffect(conversationState) {
        scrollState.animateScrollTo(scrollState.maxValue)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(innerPadding)
            .padding(16.dp)
    ) {
        // Laad-indicator bovenaan, gecentreerd
        if (conversationState is Resource.Loading) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 8.dp),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        }

        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(scrollState),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            when (conversationState) {
                is Resource.Success -> {
                    val messages = (conversationState as Resource.Success).data.orEmpty()
                    messages.forEach { (user, ai) ->
                        // User message (right side, black background, white text)
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(start = 48.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(MaterialTheme.colorScheme.onBackground) // black background
                                .padding(12.dp)
                        ) {
                            Text(
                                text = user,
                                color = MaterialTheme.colorScheme.background // white text
                            )
                        }
                        // AI message (left side, white background, black text, with border)
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(end = 48.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .border(
                                    1.dp,
                                    MaterialTheme.colorScheme.onBackground, // black border
                                    RoundedCornerShape(12.dp)
                                )
                                .background(MaterialTheme.colorScheme.background) // white background
                                .padding(12.dp)
                        ) {
                            Text(
                                text = ai,
                                color = MaterialTheme.colorScheme.onBackground // black text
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

                else -> {}
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        ChatBotSearch(
            query = userInput,
            onQueryChange = { userInput = it },
            onSearch = {
                if (it.isNotBlank()) {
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
