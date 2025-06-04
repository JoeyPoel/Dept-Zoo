package com.example.lionkings.ui.theme.customComposables

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.shrinkVertically
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.role
import com.example.lionkings.R

/**
 * FaqSection is a reusable composable that displays a list of frequently asked questions.
 * Each item in the list consists of a question and its corresponding answer.
 *
 * @param questions A list of pairs where the first value is the question (String)
 * and the second is the answer (String).
 *
 * Usage:
 * Pass a list of questions and answers to render them in a vertically stacked, expandable format.
 * Clicking on a question toggles visibility of its answer.
 */

@Composable
fun FaqSection(questions: List<Pair<String, String>>) {
    val isDarkTheme = isSystemInDarkTheme()

    Column(modifier = Modifier.fillMaxWidth()) {
        Text(
            text = "FAQ",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            color = if (isDarkTheme) Color.White else MaterialTheme.colorScheme.onSurface
        )

        Spacer(modifier = Modifier.height(8.dp))

        questions.forEach { (question, answer) ->
            var expanded by remember { mutableStateOf(false) }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 6.dp)
            ) {
                Surface(
                    shape = if (expanded)
                        RoundedCornerShape(topStart = 8.dp, topEnd = 8.dp, bottomStart = 0.dp, bottomEnd = 0.dp)
                    else
                        RoundedCornerShape(8.dp),
                    tonalElevation = 2.dp,
                    shadowElevation = 4.dp,
                    onClick = { expanded = !expanded },
                    color = if (isDarkTheme) Color.Black else MaterialTheme.colorScheme.surface,
                    border = if (isDarkTheme) BorderStroke(1.dp, Color.White) else null,
                    modifier = Modifier
                        .fillMaxWidth()
                        .semantics { role = Role.Button }
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = question,
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold,
                            color = if (isDarkTheme) Color.White else MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.weight(1f),
                            maxLines = Int.MAX_VALUE
                        )

                        val rotationAngle by animateFloatAsState(targetValue = if (expanded) 90f else 0f, label = "")
                        val arrowIconName = if (isDarkTheme) "ic_arrow_right_white" else "ic_arrow_right"

                        DrawableImageOrPlaceholder(
                            imageName = arrowIconName,
                            modifier = Modifier
                                .size(24.dp)
                                .align(Alignment.CenterVertically)
                                .graphicsLayer { rotationZ = rotationAngle },
                            contentDescription = if (expanded) "Vouw in om antwoord te verbergen" else "Vouw uit om antwoord te lezen",
                        )
                    }
                }

                AnimatedVisibility(
                    visible = expanded,
                    enter = expandVertically(),
                    exit = shrinkVertically()
                ) {
                    Surface(
                        shape = RoundedCornerShape(bottomStart = 8.dp, bottomEnd = 8.dp),
                        tonalElevation = 1.dp,
                        shadowElevation = 4.dp,
                        color = if (isDarkTheme) Color.Black else MaterialTheme.colorScheme.surfaceVariant,
                        border = if (isDarkTheme) BorderStroke(1.dp, Color.White) else null,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = answer,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Medium,
                            color = if (isDarkTheme) Color.White else Color(0xFF272727),
                            modifier = Modifier.padding(16.dp)
                        )
                    }
                }
            }
        }
    }
}
