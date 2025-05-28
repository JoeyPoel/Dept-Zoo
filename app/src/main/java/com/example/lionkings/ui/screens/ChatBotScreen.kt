package com.example.lionkings.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.unit.dp
import com.example.lionkings.data.api.util.Resource
import com.example.lionkings.ui.theme.customComposables.ChatBotSearch
import com.example.lionkings.viewmodel.ChatbotViewModel
import com.example.lionkings.ui.theme.customComposables.DrawableImageOrPlaceholder

@Composable
fun ChatbotScreen(viewModel: ChatbotViewModel, innerPadding: PaddingValues) {
    var userInput by remember { mutableStateOf("") }
    var lastUserMessage by remember { mutableStateOf<String?>(null) }
    val conversationState by viewModel.conversation.collectAsState()
    val listState = rememberLazyListState()
    val focusRequester = remember { FocusRequester() }

    val messages = remember { mutableStateListOf<Pair<String, String>>() }

    if (conversationState is Resource.Success) {
        conversationState.data?.let { data ->
            messages.clear()
            messages.addAll(data)
            if (lastUserMessage != null && messages.any { it.first == lastUserMessage }) {
                lastUserMessage = null
            }
        }
    }

    LaunchedEffect(conversationState, lastUserMessage) {
        val indexToScroll = when (conversationState) {
            is Resource.Loading -> messages.indexOfFirst { it.first == lastUserMessage }
                .takeIf { it >= 0 } ?: messages.size
            else -> messages.size - 1
        }
        if (indexToScroll >= 0) {
            listState.animateScrollToItem(indexToScroll)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(innerPadding)
            .padding(16.dp)
    ) {
        LazyColumn(
            state = listState,
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(messages.size) { i ->
                val (userMsg, aiMsg) = messages[i]

                // User message (right)
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 48.dp)
                        .clip(RoundedCornerShape(topStart = 12.dp, topEnd = 12.dp, bottomStart = 12.dp, bottomEnd = 0.dp))
                        .background(MaterialTheme.colorScheme.onBackground)
                        .padding(12.dp)
                ) {
                    Text(
                        text = userMsg,
                        color = MaterialTheme.colorScheme.background
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                // AI message (left) with profile pic and text around it
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(end = 48.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .padding(start = 40.dp)
                            .clip(RoundedCornerShape(topStart = 12.dp, topEnd = 12.dp, bottomEnd = 12.dp, bottomStart = 0.dp))
                            .border(
                                1.dp,
                                MaterialTheme.colorScheme.onBackground,
                                RoundedCornerShape(topStart = 12.dp, topEnd = 12.dp, bottomEnd = 12.dp, bottomStart = 0.dp)
                            )
                            .background(MaterialTheme.colorScheme.background)
                            .padding(12.dp)
                    ) {
                        Text(
                            text = aiMsg,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                    }

                    DrawableImageOrPlaceholder(
                        imageName = "the_all_mighty_wise_lion",
                        modifier = Modifier
                            .size(32.dp)
                            .align(Alignment.TopStart)
                            .clip(RoundedCornerShape(50)),
                        contentDescription = "AI Profiel"
                    )
                }
            }

            if (conversationState is Resource.Loading) {
                lastUserMessage?.let { msg ->
                    item {
                        Spacer(modifier = Modifier.height(12.dp))
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(start = 48.dp)
                                .clip(RoundedCornerShape(topStart = 12.dp, topEnd = 12.dp, bottomStart = 12.dp, bottomEnd = 0.dp))
                                .background(MaterialTheme.colorScheme.onBackground)
                                .padding(12.dp)
                        ) {
                            Text(
                                text = msg,
                                color = MaterialTheme.colorScheme.background
                            )
                        }
                    }
                }

                item {
                    Spacer(modifier = Modifier.height(12.dp))
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(end = 48.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .padding(start = 40.dp)
                                .clip(RoundedCornerShape(topStart = 12.dp, topEnd = 12.dp, bottomEnd = 12.dp, bottomStart = 0.dp))
                                .border(
                                    1.dp,
                                    MaterialTheme.colorScheme.onBackground,
                                    RoundedCornerShape(topStart = 12.dp, topEnd = 12.dp, bottomEnd = 12.dp, bottomStart = 0.dp)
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

                        DrawableImageOrPlaceholder(
                            imageName = "the_all_mighty_wise_lion",
                            modifier = Modifier
                                .size(32.dp)
                                .align(Alignment.TopStart)
                                .clip(RoundedCornerShape(50)),
                            contentDescription = "AI Profiel"
                        )
                    }
                }
            }

            if (conversationState is Resource.Error) {
                item {
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = "Fout: ${(conversationState as Resource.Error).message}",
                        color = MaterialTheme.colorScheme.error
                    )
                }
            }

            if (conversationState is Resource.Empty) {
                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(end = 48.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .padding(start = 40.dp)
                                .clip(RoundedCornerShape(topStart = 12.dp, topEnd = 12.dp, bottomEnd = 12.dp, bottomStart = 0.dp))
                                .border(
                                    1.dp,
                                    MaterialTheme.colorScheme.onBackground,
                                    RoundedCornerShape(topStart = 12.dp, topEnd = 12.dp, bottomEnd = 12.dp, bottomStart = 0.dp)
                                )
                                .background(MaterialTheme.colorScheme.background)
                                .padding(12.dp)
                        ) {
                            Text(
                                text = "Waar kan ik je mee helpen?",
                                color = MaterialTheme.colorScheme.onBackground
                            )
                        }
                        DrawableImageOrPlaceholder(
                            imageName = "the_all_mighty_wise_lion",
                            modifier = Modifier
                                .size(32.dp)
                                .align(Alignment.TopStart)
                                .clip(RoundedCornerShape(50)),
                            contentDescription = "AI Profiel"
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        ChatBotSearch(
            query = userInput,
            onQueryChange = { userInput = it },
            onSearch = {
                if (it.isNotBlank()) {
                    val formatted = it.trim().replaceFirstChar {
                        if (it.isLowerCase()) it.titlecase() else it.toString()
                    }
                    userInput = ""
                    lastUserMessage = formatted
                    viewModel.sendMessage(formatted)
                }
            },
            onFocus = { focusRequester.requestFocus() },
            focusRequester = focusRequester,
            maxHeight = 150.dp
        )
    }
}
