package com.example.lionkings.ui.theme.customComposables

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign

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
    Column(modifier = Modifier.fillMaxWidth()) {
        questions.forEach { (question, answer) ->
            var expanded by remember { mutableStateOf(false) }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp)
            ) {
                TextButton(
                    onClick = { expanded = !expanded },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = question,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.fillMaxWidth(),
                        textAlign = TextAlign.Start
                    )
                }

                if (expanded) {
                    Text(
                        text = answer,
                        fontSize = 14.sp,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp)
                    )
                }
            }
        }
    }
}
