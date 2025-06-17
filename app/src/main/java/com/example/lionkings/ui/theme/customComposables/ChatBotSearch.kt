package com.example.lionkings.ui.theme.customComposables

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lionkings.R
import androidx.compose.material.icons.filled.Send

@Composable
fun ChatBotSearch(
    query: String,
    onQueryChange: (String) -> Unit,
    onSearch: (String) -> Unit,
    onFocus: () -> Unit,
    focusRequester: FocusRequester,
    modifier: Modifier = Modifier,
    maxHeight: Dp = 120.dp
) {
    val focusManager = LocalFocusManager.current
    val isDarkTheme = isSystemInDarkTheme()
    var isFocused by remember { mutableStateOf(false) }
    var triggerNavigation by remember { mutableStateOf(false) }

    LaunchedEffect(triggerNavigation) {
        if (triggerNavigation) {
            onFocus()
            triggerNavigation = false
        }
    }

    val borderModifier = if (isDarkTheme) {
        Modifier.border(
            BorderStroke(1.dp, MaterialTheme.colorScheme.primary),
            shape = RoundedCornerShape(17.dp)
        )
    } else {
        Modifier
    }

    Row(
        modifier = modifier
            .fillMaxWidth()
            .then(borderModifier)
            .background(MaterialTheme.colorScheme.onPrimary)
            .padding(horizontal = 16.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Box(
            modifier = Modifier
                .weight(1f)
                .defaultMinSize(minHeight = 56.dp)
                .background(MaterialTheme.colorScheme.onPrimary)
                .heightIn(min = 56.dp, max = maxHeight)
        ) {
            Surface(
                modifier = Modifier
                    .matchParentSize()
                    .background(MaterialTheme.colorScheme.onPrimary)
                    .focusRequester(focusRequester),
                tonalElevation = if (isDarkTheme) 0.dp else 4.dp,
                shadowElevation = if (isDarkTheme) 0.dp else 8.dp,
                shape = RoundedCornerShape(17.dp),
            ) {}

            TextField(
                value = query,
                onValueChange = { onQueryChange(it) },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(end = 70.dp)
                    .align(Alignment.TopStart)
                    .background(MaterialTheme.colorScheme.onPrimary)
                    .focusRequester(focusRequester)
                    .onFocusChanged { focusState ->
                        if (focusState.isFocused && !isFocused) {
                            isFocused = true
                            triggerNavigation = true
                        } else if (!focusState.isFocused && isFocused) {
                            isFocused = false
                        }
                    },
                placeholder = {
                    Text("Stel uw vraag", fontSize = 16.sp)
                },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Default.Search,
                        contentDescription = "Zoek icoon",
                        tint = MaterialTheme.colorScheme.primary
                    )
                },
                trailingIcon = {
                    if (query.isNotEmpty()) {
                        IconButton(onClick = { onQueryChange("") }) {
                            Icon(
                                imageVector = Icons.Default.Close,
                                contentDescription = "Wissen",
                                tint = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                },
                shape = RoundedCornerShape(17.dp),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = MaterialTheme.colorScheme.onPrimary,
                    unfocusedContainerColor = MaterialTheme.colorScheme.onPrimary,
                    disabledContainerColor = MaterialTheme.colorScheme.onPrimary,
                    focusedIndicatorColor = MaterialTheme.colorScheme.onPrimary,
                    unfocusedIndicatorColor = MaterialTheme.colorScheme.onPrimary,
                    disabledIndicatorColor = MaterialTheme.colorScheme.onPrimary
                ),
                keyboardActions = KeyboardActions(
                    onSend = {
                        focusManager.clearFocus()
                        onSearch(query)
                    }
                ),
                keyboardOptions = KeyboardOptions.Default.copy(
                    imeAction = ImeAction.Send
                ),
                singleLine = false,
                maxLines = 5
            )

            IconButton(
                onClick = {
                    focusManager.clearFocus()
                    onSearch(query)
                },
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .background(MaterialTheme.colorScheme.onPrimary)
                    .padding(6.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Send,
                    contentDescription = "Verzend bericht",
                    tint = MaterialTheme.colorScheme.primary
                )
            }
        }
    }
}
