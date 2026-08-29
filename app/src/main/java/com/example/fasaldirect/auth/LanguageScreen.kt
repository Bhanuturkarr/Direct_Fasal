package com.example.fasaldirect.auth

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.foundation.clickable
import androidx.compose.ui.graphics.Color
import androidx.compose.material3.CardDefaults

@Composable
fun LanguageScreen(
    onContinue: (String) -> Unit
) {
    val selectedLanguage = remember {
        mutableStateOf("")
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "🌱",
            fontSize = 56.sp
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "भाषा चुनें",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = "Choose your language",
            fontSize = 16.sp
        )

        Spacer(modifier = Modifier.height(32.dp))

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .height(65.dp)
                .clickable {
                    selectedLanguage.value = "Hindi"
                },
            colors = CardDefaults.cardColors(
                containerColor = if (selectedLanguage.value == "Hindi") {
                    Color(0xFFE8F5E9)
                } else {
                    Color.White
                }
            )
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(12.dp),
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = if (selectedLanguage.value == "Hindi") {
                        "✓  🇮🇳  हिन्दी"
                    } else {
                        "🇮🇳  हिन्दी"
                    },
                    fontSize = 20.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .height(65.dp)
                .clickable {
                    selectedLanguage.value = "English"
                },
            colors = CardDefaults.cardColors(
                containerColor = if (selectedLanguage.value == "English") {
                    Color(0xFFE8F5E9)
                } else {
                    Color.White
                }
            )
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(12.dp)
                ,
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = if (selectedLanguage.value == "English") {
                        "✓  🇬🇧  English"
                    } else {
                        "🇬🇧  English"
                    },
                    fontSize = 20.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        Button(
            onClick = {
                if (selectedLanguage.value.isNotEmpty()) {
                    onContinue(selectedLanguage.value)
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = if (selectedLanguage.value == "English") {
                    "Continue  →"
                } else {
                    "आगे बढ़ें  →"
                },
                fontSize = 18.sp
            )
        }
    }
}