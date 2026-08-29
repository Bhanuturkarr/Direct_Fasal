package com.example.fasaldirect.bulkbuyer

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
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun BulkRequestScreen(
    language: String,
    onRequestSent: () -> Unit
) {

    val isHindi = language == "Hindi"

    val quantity = remember {
        mutableStateOf("")
    }

    val targetPrice = remember {
        mutableStateOf("")
    }

    val location = remember {
        mutableStateOf("")
    }

    val requiredDate = remember {
        mutableStateOf("")
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {

        Text(
            text = if (isHindi) {
                "📦 थोक खरीद रिक्वेस्ट"
            } else {
                "📦 Bulk Purchase Request"
            },
            fontSize = 27.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(20.dp))

        Card(
            modifier = Modifier.fillMaxWidth()
        ) {

            Column(
                modifier = Modifier.padding(18.dp)
            ) {

                Text(
                    text = if (isHindi) {
                        "🍅 टमाटर"
                    } else {
                        "🍅 Tomatoes"
                    },
                    fontSize = 21.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = if (isHindi) {
                        "उपलब्ध: 2,000 किलो"
                    } else {
                        "Available: 2,000 kg"
                    },
                    fontSize = 15.sp
                )

                Spacer(modifier = Modifier.height(5.dp))

                Text(
                    text = if (isHindi) {
                        "👨‍🌾 ग्रीन वैली FPO • सीहोर"
                    } else {
                        "👨‍🌾 Green Valley FPO • Sehore"
                    },
                    fontSize = 15.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = if (isHindi) {
                "आपकी आवश्यकता"
            } else {
                "Your Requirement"
            },
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = quantity.value,
            onValueChange = {
                quantity.value = it
            },
            modifier = Modifier.fillMaxWidth(),
            label = {
                Text(
                    if (isHindi) {
                        "आवश्यक मात्रा (kg)"
                    } else {
                        "Required Quantity (kg)"
                    }
                )
            },
            singleLine = true
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = targetPrice.value,
            onValueChange = {
                targetPrice.value = it
            },
            modifier = Modifier.fillMaxWidth(),
            label = {
                Text(
                    if (isHindi) {
                        "लक्षित कीमत (₹/kg)"
                    } else {
                        "Target Price (₹/kg)"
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
                        "डिलीवरी स्थान"
                    } else {
                        "Delivery Location"
                    }
                )
            },
            singleLine = true
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = requiredDate.value,
            onValueChange = {
                requiredDate.value = it
            },
            modifier = Modifier.fillMaxWidth(),
            label = {
                Text(
                    if (isHindi) {
                        "आवश्यक तारीख"
                    } else {
                        "Required Date"
                    }
                )
            },
            singleLine = true
        )

        Spacer(modifier = Modifier.height(20.dp))

        Card(
            modifier = Modifier.fillMaxWidth()
        ) {

            Column(
                modifier = Modifier.padding(16.dp)
            ) {

                Text(
                    text = if (isHindi) {
                        "💡 आप किसान/FPO से कीमत पर बातचीत कर सकते हैं।"
                    } else {
                        "💡 You can negotiate the price with the farmer/FPO."
                    },
                    fontSize = 14.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {
                if (
                    quantity.value.isNotBlank() &&
                    targetPrice.value.isNotBlank() &&
                    location.value.isNotBlank() &&
                    requiredDate.value.isNotBlank()
                ) {
                    onRequestSent()
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {

            Text(
                text = if (isHindi) {
                    "📨 रिक्वेस्ट भेजें"
                } else {
                    "📨 Send Request"
                },
                fontSize = 18.sp
            )
        }
    }
}