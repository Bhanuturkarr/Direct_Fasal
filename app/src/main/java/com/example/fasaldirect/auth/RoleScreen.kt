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
import org.intellij.lang.annotations.Language

@Composable
fun RoleScreen(
    language: String,
    onFarmerSelected: () -> Unit,
    onConsumerSelected: () -> Unit,
    onBulkBuyerSelected: () -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "👋",
            fontSize = 50.sp
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = if (language == "Hindi") {
                "आप कौन हैं?"
            } else {
                "Choose your role"
            },
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = if (language == "Hindi") {
                "अपनी भूमिका चुनें"
            } else {
                "Select your role"
            },
            fontSize = 16.sp
        )

        Spacer(modifier = Modifier.height(32.dp))

        Button(
            onClick = onFarmerSelected,
            modifier = Modifier
                .fillMaxWidth()
                .height(75.dp)
        ) {
            Text(
                text = if (language == "Hindi") {
                    "👨‍🌾  किसान"
                } else {
                    "👨‍🌾  Farmer / FPO"
                },
                fontSize = 20.sp
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = onConsumerSelected,
            modifier = Modifier
                .fillMaxWidth()
                .height(75.dp)
        ) {
            Text(
                text = if (language == "Hindi") {
                    "🛒  ग्राहक"
                } else {
                    "🛒  Consumer"
                },
                fontSize = 20.sp
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = onBulkBuyerSelected,
            modifier = Modifier
                .fillMaxWidth()
                .height(75.dp)
        ) {
            Text(
                text = if (language == "Hindi") {
                    "🏢  थोक खरीदार"
                } else {
                    "🏢  Bulk Buyer"
                },
                fontSize = 20.sp
            )
        }
    }
}