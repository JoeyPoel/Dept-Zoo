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
    showBackButton: Boolean? = null,
    onBackClick: (() -> Unit)? = null,
    actionIcon: ImageVector? = null,
    actionIconDescription: String? = null,
    onActionClick: (() -> Unit)? = null,
    bottomBar: @Composable () -> Unit = {},
    content: @Composable (PaddingValues) -> Unit
) {
    val shouldShowBackButton = when {
        showBackButton == false -> false
        showBackButton == true -> true
        else -> navController?.previousBackStackEntry != null
    }

    val resolvedOnBackClick: (() -> Unit)? = when {
        shouldShowBackButton && onBackClick != null -> onBackClick
        shouldShowBackButton && navController != null -> { { navController.popBackStack() } }
        else -> null
    }

    Scaffold(
        modifier = modifier,
        topBar = {
            if (title != null) {
                TopAppBar(
                    title = title,
                    showBackButton = shouldShowBackButton,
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