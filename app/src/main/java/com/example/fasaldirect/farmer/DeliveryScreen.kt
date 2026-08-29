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
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun DeliveryScreen(
    language: String,
    onDeliveryStarted: () -> Unit
) {

    val isHindi = language == "Hindi"

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {

        Text(
            text = if (isHindi) {
                "🚚 स्मार्ट डिलीवरी"
            } else {
                "🚚 Smart Delivery"
            },
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = if (isHindi) {
                "ऑर्डर #1024"
            } else {
                "Order #1024"
            },
            fontSize = 17.sp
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
                        "📍 किसान"
                    } else {
                        "📍 Farmer"
                    },
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = if (isHindi) {
                        "सीहोर, मध्य प्रदेश"
                    } else {
                        "Sehore, Madhya Pradesh"
                    },
                    fontSize = 16.sp
                )

                Spacer(modifier = Modifier.height(20.dp))

                Text(
                    text = "        ↓",
                    fontSize = 30.sp
                )

                Text(
                    text = "        🚚",
                    fontSize = 32.sp
                )

                Text(
                    text = "        ↓",
                    fontSize = 30.sp
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = if (isHindi) {
                        "📍 ग्राहक"
                    } else {
                        "📍 Customer"
                    },
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = if (isHindi) {
                        "भोपाल, मध्य प्रदेश"
                    } else {
                        "Bhopal, Madhya Pradesh"
                    },
                    fontSize = 16.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            DeliveryInfoCard(
                value = "72 km",
                label = if (isHindi) "दूरी" else "Distance",
                modifier = Modifier.weight(1f)
            )

            DeliveryInfoCard(
                value = "2h 15m",
                label = if (isHindi) "अनुमानित समय" else "Estimated Time",
                modifier = Modifier.weight(1f)
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        Card(
            modifier = Modifier.fillMaxWidth()
        ) {

            Column(
                modifier = Modifier.padding(18.dp)
            ) {

                Text(
                    text = if (isHindi) {
                        "🤖 स्मार्ट रूट"
                    } else {
                        "🤖 Smart Route"
                    },
                    fontSize = 19.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = if (isHindi) {
                        "✓ सबसे बेहतर रूट चुना गया"
                    } else {
                        "✓ Optimized route selected"
                    },
                    fontSize = 16.sp
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = if (isHindi) {
                        "अनुमानित डिलीवरी लागत: ₹420"
                    } else {
                        "Estimated delivery cost: ₹420"
                    },
                    fontSize = 15.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = onDeliveryStarted,
            modifier = Modifier.fillMaxWidth()
        ) {

            Text(
                text = if (isHindi) {
                    "🚚 डिलीवरी शुरू करें"
                } else {
                    "🚚 Start Delivery"
                },
                fontSize = 18.sp
            )
        }
    }
}

@Composable
fun DeliveryInfoCard(
    value: String,
    label: String,
    modifier: Modifier = Modifier
) {

    Card(
        modifier = modifier
    ) {

        Column(
            modifier = Modifier.padding(16.dp)
        ) {

            Text(
                text = value,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = label,
                fontSize = 14.sp
            )
        }
    }
}