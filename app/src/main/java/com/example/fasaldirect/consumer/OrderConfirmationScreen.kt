package com.example.fasaldirect.consumer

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
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun OrderConfirmationScreen(
    language: String,
    onTrackOrder: () -> Unit
) {

    val isHindi = language == "Hindi"

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = androidx.compose.ui.Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "✅",
            fontSize = 70.sp
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = if (isHindi) {
                "ऑर्डर सफल हुआ!"
            } else {
                "Order Placed Successfully!"
            },
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = if (isHindi) {
                "आपका ऑर्डर किसान को भेज दिया गया है।"
            } else {
                "Your order has been sent to the farmer."
            },
            fontSize = 16.sp,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(24.dp))

        Card(
            modifier = Modifier.fillMaxWidth()
        ) {

            Column(
                modifier = Modifier.padding(20.dp)
            ) {

                Text(
                    text = if (isHindi) {
                        "ऑर्डर #1024"
                    } else {
                        "Order #1024"
                    },
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(14.dp))

                Text(
                    text = if (isHindi) {
                        "🍅 ताज़ा टमाटर"
                    } else {
                        "🍅 Fresh Tomatoes"
                    },
                    fontSize = 17.sp
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = if (isHindi) {
                        "मात्रा: 2 किलो"
                    } else {
                        "Quantity: 2 kg"
                    },
                    fontSize = 15.sp
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = if (isHindi) {
                        "कुल राशि: ₹110"
                    } else {
                        "Total Amount: ₹110"
                    },
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = if (isHindi) {
                        "📍 डिलीवरी: भोपाल"
                    } else {
                        "📍 Delivery: Bhopal"
                    },
                    fontSize = 15.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = onTrackOrder,
            modifier = Modifier.fillMaxWidth()
        ) {

            Text(
                text = if (isHindi) {
                    "🚚 ऑर्डर ट्रैक करें"
                } else {
                    "🚚 Track Order"
                },
                fontSize = 18.sp
            )
        }
    }
}