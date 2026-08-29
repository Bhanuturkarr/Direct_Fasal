package com.example.fasaldirect.farmer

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
fun CounterOfferScreen(
    language: String,
    onOfferSent: () -> Unit
) {

    val isHindi = language == "Hindi"

    val counterPrice = remember {
        mutableStateOf("")
    }

    val quantity = remember {
        mutableStateOf("1,000")
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {

        Text(
            text = if (isHindi) {
                "💰 कीमत पर बातचीत"
            } else {
                "💰 Negotiate Price"
            },
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = if (isHindi) {
                "खरीदार को अपनी कीमत भेजें"
            } else {
                "Send your price to the buyer"
            },
            fontSize = 15.sp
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

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = if (isHindi) {
                        "🏢 खरीदार: ABC Foods Pvt. Ltd."
                    } else {
                        "🏢 Buyer: ABC Foods Pvt. Ltd."
                    },
                    fontSize = 15.sp
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = if (isHindi) {
                        "📦 मात्रा: 1,000 किलो"
                    } else {
                        "📦 Quantity: 1,000 kg"
                    },
                    fontSize = 15.sp
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = if (isHindi) {
                        "💰 खरीदार की कीमत: ₹32/kg"
                    } else {
                        "💰 Buyer's Offer: ₹32/kg"
                    },
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = if (isHindi) {
                "आपकी कीमत"
            } else {
                "Your Counter Price"
            },
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(10.dp))

        OutlinedTextField(
            value = counterPrice.value,
            onValueChange = {
                counterPrice.value = it
            },
            modifier = Modifier.fillMaxWidth(),
            label = {
                Text(
                    if (isHindi) {
                        "अपनी कीमत (₹/kg)"
                    } else {
                        "Your Price (₹/kg)"
                    }
                )
            },
            singleLine = true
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
                        "मात्रा (kg)"
                    } else {
                        "Quantity (kg)"
                    }
                )
            },
            singleLine = true
        )

        Spacer(modifier = Modifier.height(20.dp))

        Card(
            modifier = Modifier.fillMaxWidth()
        ) {

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {

                Text(
                    text = if (isHindi) {
                        "कुल अनुमानित राशि"
                    } else {
                        "Estimated Total"
                    },
                    fontSize = 15.sp
                )

                Text(
                    text = if (isHindi) {
                        "₹34,000"
                    } else {
                        "₹34,000"
                    },
                    fontSize = 17.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {
                if (counterPrice.value.isNotBlank()) {
                    onOfferSent()
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {

            Text(
                text = if (isHindi) {
                    "📨 काउंटर ऑफर भेजें"
                } else {
                    "📨 Send Counter Offer"
                },
                fontSize = 17.sp
            )
        }
    }
}