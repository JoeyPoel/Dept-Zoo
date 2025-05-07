package com.example.lionkings.ui.theme.customComposables

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavController

@Composable
fun BaseScreen(
    modifier: Modifier = Modifier,
    navController: NavController? = null,
    title: String? = null,
    showBackButton: Boolean = false,
    onBackClick: (() -> Unit)? = null,
    actionIcon: ImageVector? = null,
    actionIconDescription: String? = null,
    onActionClick: (() -> Unit)? = null,
    bottomBar: @Composable () -> Unit = {},
    content: @Composable (PaddingValues) -> Unit
) {
    val resolvedOnBackClick: (() -> Unit)? = when {
        showBackButton && onBackClick != null -> onBackClick
        showBackButton && navController != null -> { { navController.popBackStack() } }
        else -> null
    }

    Scaffold(
        modifier = modifier,
        topBar = {
            if (title != null) {
                TopAppBar(
                    title = title,
                    showBackButton = showBackButton,
                    onBackClick = resolvedOnBackClick,
                    actionIcon = actionIcon,
                    actionIconDescription = actionIconDescription,
                    onActionClick = onActionClick
                )
            }
        },
        bottomBar = bottomBar,
        content = content
    )
}