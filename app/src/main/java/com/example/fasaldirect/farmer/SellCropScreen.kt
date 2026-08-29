package com.example.fasaldirect.farmer

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun SellCropScreen(
    language: String,
    onCropListed: () -> Unit
) {

    val isHindi = language == "Hindi"

    val selectedCrop = remember {
        mutableStateOf("")
    }

    val quantity = remember {
        mutableStateOf("")
    }

    val price = remember {
        mutableStateOf("")
    }

    val location = remember {
        mutableStateOf("")
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {

        Text(
            text = if (isHindi) {
                "🌾 फसल बेचें"
            } else {
                "🌾 Sell Your Crop"
            },
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = if (isHindi) {
                "अपनी फसल की जानकारी दें"
            } else {
                "Enter your crop details"
            },
            fontSize = 16.sp
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = if (isHindi) {
                "आप क्या बेचना चाहते हैं?"
            } else {
                "What do you want to sell?"
            },
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(12.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {

            CropCard(
                emoji = "🍅",
                name = if (isHindi) "टमाटर" else "Tomato",
                selected = selectedCrop.value == "Tomato",
                onClick = {
                    selectedCrop.value = "Tomato"
                },
                modifier = Modifier.weight(1f)
            )

            CropCard(
                emoji = "🥔",
                name = if (isHindi) "आलू" else "Potato",
                selected = selectedCrop.value == "Potato",
                onClick = {
                    selectedCrop.value = "Potato"
                },
                modifier = Modifier.weight(1f)
            )
        }

        Spacer(modifier = Modifier.height(10.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {

            CropCard(
                emoji = "🧅",
                name = if (isHindi) "प्याज" else "Onion",
                selected = selectedCrop.value == "Onion",
                onClick = {
                    selectedCrop.value = "Onion"
                },
                modifier = Modifier.weight(1f)
            )

            CropCard(
                emoji = "🌾",
                name = if (isHindi) "गेहूं" else "Wheat",
                selected = selectedCrop.value == "Wheat",
                onClick = {
                    selectedCrop.value = "Wheat"
                },
                modifier = Modifier.weight(1f)
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        OutlinedTextField(
            value = quantity.value,
            onValueChange = {
                quantity.value = it
            },
            modifier = Modifier.fillMaxWidth(),
            label = {
                Text(
                    if (isHindi) {
                        "मात्रा (किलो)"
                    } else {
                        "Quantity (kg)"
                    }
                )
            },
            singleLine = true
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = price.value,
            onValueChange = {
                price.value = it
            },
            modifier = Modifier.fillMaxWidth(),
            label = {
                Text(
                    if (isHindi) {
                        "कीमत (₹ प्रति किलो)"
                    } else {
                        "Price (₹ per kg)"
                    }
                )
            },
            singleLine = true
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = location.value,
            onValueChange = {
                location.value = it
            },
            modifier = Modifier.fillMaxWidth(),
            label = {
                Text(
                    if (isHindi) {
                        "आपका स्थान"
                    } else {
                        "Your Location"
                    }
                )
            },
            singleLine = true
        )

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {
                if (
                    selectedCrop.value.isNotEmpty() &&
                    quantity.value.isNotEmpty() &&
                    price.value.isNotEmpty() &&
                    location.value.isNotEmpty()
                ) {
                    onCropListed()
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = if (isHindi) {
                    "फसल बेचें ✓"
                } else {
                    "List Crop ✓"
                },
                fontSize = 18.sp
            )
        }
    }
}

@Composable
fun CropCard(
    emoji: String,
    name: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {

    Card(
        modifier = modifier
            .height(90.dp)
            .clickable {
                onClick()
            },
        colors = CardDefaults.cardColors(
            containerColor = if (selected) {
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
                text = if (selected) {
                    "✓ $emoji"
                } else {
                    emoji
                },
                fontSize = 28.sp
            )

            Text(
                text = name,
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}