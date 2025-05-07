package com.example.lionkings.ui.theme.customComposables

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopAppBar(
    title: String? = null,
    showBackButton: Boolean = true,
    onBackClick: (() -> Unit)? = null,
    actionIcon: ImageVector? = null,
    actionIconDescription: String? = null,
    onActionClick: (() -> Unit)? = null
) {
    CenterAlignedTopAppBar(
        title = {
            title?.let {
                Text(text = it)
            }
        },
        navigationIcon = {
            if (showBackButton && onBackClick != null) {
                IconButton(onClick = onBackClick) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Terug"
                    )
                }
            }
        },
        actions = {
            if (actionIcon != null) {
                IconButton(
                    onClick = onActionClick ?: {}
                ) {
                    Icon(
                        imageVector = actionIcon,
                        contentDescription = actionIconDescription ?: "Actie"
                    )
                }
            }
        }
    )
}