package com.example.lionkings.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lionkings.data.api.util.Resource
import com.example.lionkings.viewmodel.InformationViewModel
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import com.example.lionkings.ui.theme.customComposables.InformationCard
import androidx.compose.ui.res.stringResource
import com.example.lionkings.R
import com.example.lionkings.data.model.Information
import com.example.lionkings.ui.theme.customComposables.FaqSection


@Composable
fun InformationScreen(viewModel: InformationViewModel, category: String) {
    val infoState by viewModel.informationList.observeAsState(Resource.Empty())
    val addInformationStatus by viewModel.addInformationStatus.observeAsState()
    var selectedCategory by remember { mutableStateOf(category) }
    val scrollState = rememberScrollState()

    LaunchedEffect(Unit) {
        viewModel.getCategoryInformation(category)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF3C3C3C))
            .verticalScroll(scrollState)
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Informatie",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White
        )

        Spacer(modifier = Modifier.height(12.dp))

        Spacer(modifier = Modifier.height(8.dp))

        val buttonLabels = listOf("Alle info", "Tickets", "Toegankelijkheid", "Zorgkaart", "Openbaar Vervoer", "Eten & drinken")

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState())
                .padding(vertical = 8.dp)
        ) {
            buttonLabels.forEach { label ->
                val isSelected = selectedCategory == label

                Button(
                    onClick = {
                        selectedCategory = label
                        if (label == "Alle info") {
                            viewModel.getAllInformation()
                        } else {
                            viewModel.getCategoryInformation(label)
                        }
                    },
                    modifier = Modifier.padding(end = 8.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (isSelected) Color.Black else Color.White,
                        contentColor = if (isSelected) Color.White else Color.Black
                    )
                ) {
                    Text(text = label)
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        when (val state = infoState) {
            is Resource.Loading -> {
                CircularProgressIndicator(color = Color.White)
            }
            is Resource.Success -> {
                val infoList = state.data
                if (!infoList.isNullOrEmpty()) {
                    infoList.forEach { info ->
                        InformationCard(info = info)
                        Spacer(modifier = Modifier.height(12.dp))
                    }
                } else {
                    Text(stringResource(R.string.no_info), color = Color.White)
                }
            }
            is Resource.Error -> {
                Text("Fout bij laden: ${state.message}", color = Color.Red)
            }
            is Resource.Empty -> {
                Text(stringResource(R.string.no_info), color = Color.White)
            }
        }

        Spacer(modifier = Modifier.height(50.dp))
        val faqList = listOf(
            "Hoe koop ik een ticket?" to "Tickets zijn online beschikbaar via onze website of aan de kassa.",
            "Zijn er laadpalen beschikbaar?" to "Ja, er zijn meerdere laadpalen beschikbaar op het parkeerterrein.",
            "Mag ik mijn eigen eten meenemen?" to "Ja, je mag je eigen eten meenemen, maar glaswerk is niet toegestaan."
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Veelgestelde vragen",
            fontSize = 25.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White,
            modifier = Modifier.align(Alignment.CenterHorizontally)

        )

        Spacer(modifier = Modifier.height(8.dp))

        FaqSection(questions = faqList)

        Spacer(modifier = Modifier.height(100.dp))
    }
}
