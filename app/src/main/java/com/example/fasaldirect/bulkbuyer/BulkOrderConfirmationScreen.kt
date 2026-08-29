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
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun BulkOrderConfirmationScreen(
    language: String,
    onTrackDelivery: () -> Unit
) {

    val isHindi = language == "Hindi"

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {

        Text(
            text = if (isHindi) {
                "✅ ऑर्डर की पुष्टि"
            } else {
                "✅ Order Confirmed"
            },
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = if (isHindi) {
                "आपका थोक ऑर्डर सफलतापूर्वक बनाया गया है"
            } else {
                "Your bulk order has been successfully placed"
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
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = if (isHindi) {
                        "👨‍🌾 किसान/FPO: ग्रीन वैली FPO"
                    } else {
                        "👨‍🌾 Farmer/FPO: Green Valley FPO"
                    },
                    fontSize = 15.sp
                )

                Spacer(modifier = Modifier.height(7.dp))

                Text(
                    text = if (isHindi) {
                        "📦 मात्रा: 1,000 किलो"
                    } else {
                        "📦 Quantity: 1,000 kg"
                    },
                    fontSize = 15.sp
                )

                Spacer(modifier = Modifier.height(7.dp))

                Text(
                    text = if (isHindi) {
                        "💰 कीमत: ₹34 / kg"
                    } else {
                        "💰 Price: ₹34 / kg"
                    },
                    fontSize = 15.sp
                )

                Spacer(modifier = Modifier.height(7.dp))

                Text(
                    text = if (isHindi) {
                        "💵 कुल राशि: ₹34,000"
                    } else {
                        "💵 Total Amount: ₹34,000"
                    },
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(7.dp))

                Text(
                    text = if (isHindi) {
                        "📍 डिलीवरी: भोपाल"
                    } else {
                        "📍 Delivery: Bhopal"
                    },
                    fontSize = 15.sp
                )

                Spacer(modifier = Modifier.height(7.dp))

                Text(
                    text = if (isHindi) {
                        "📅 डिलीवरी तारीख: 30 अगस्त"
                    } else {
                        "📅 Delivery Date: 30 Aug"
                    },
                    fontSize = 15.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Card(
            modifier = Modifier.fillMaxWidth()
        ) {

            Column(
                modifier = Modifier.padding(16.dp)
            ) {

                Text(
                    text = if (isHindi) {
                        "🟢 ऑर्डर स्थिति: पुष्टि की गई"
                    } else {
                        "🟢 Order Status: Confirmed"
                    },
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = if (isHindi) {
                        "किसान ने आपकी कीमत स्वीकार कर ली है।"
                    } else {
                        "The farmer has accepted your negotiated price."
                    },
                    fontSize = 14.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = onTrackDelivery,
            modifier = Modifier.fillMaxWidth()
        ) {

            Text(
                text = if (isHindi) {
                    "🚚 डिलीवरी ट्रैक करें"
                } else {
                    "🚚 Track Delivery"
                },
                fontSize = 17.sp
            )
        }
    }
}