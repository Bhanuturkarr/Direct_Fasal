package com.example.fasaldirect.bulkbuyer

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun BulkDeliveryTrackingScreen(
    language: String
) {

    val isHindi = language == "Hindi"

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {

        Text(
            text = if (isHindi) {
                "🚚 डिलीवरी ट्रैक करें"
            } else {
                "🚚 Track Delivery"
            },
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = if (isHindi) {
                "अपने थोक ऑर्डर की स्थिति देखें"
            } else {
                "Track the status of your bulk order"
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

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = if (isHindi) {
                        "ऑर्डर #FD-1001"
                    } else {
                        "Order #FD-1001"
                    },
                    fontSize = 14.sp
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = if (isHindi) {
                        "📦 1,000 किलो"
                    } else {
                        "📦 1,000 kg"
                    },
                    fontSize = 15.sp
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = if (isHindi) {
                        "💰 ₹34 / kg • ₹34,000"
                    } else {
                        "💰 ₹34 / kg • ₹34,000"
                    },
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = if (isHindi) {
                        "📍 भोपाल"
                    } else {
                        "📍 Bhopal"
                    },
                    fontSize = 15.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = if (isHindi) {
                "डिलीवरी स्थिति"
            } else {
                "Delivery Status"
            },
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(12.dp))

        DeliveryStatusCard(
            icon = "✅",
            title = if (isHindi) "ऑर्डर पुष्टि" else "Order Confirmed",
            description = if (isHindi) {
                "किसान ने ऑर्डर स्वीकार कर लिया है"
            } else {
                "Farmer has accepted the order"
            },
            completed = true
        )

        Spacer(modifier = Modifier.height(10.dp))

        DeliveryStatusCard(
            icon = "📦",
            title = if (isHindi) "फसल तैयार" else "Produce Prepared",
            description = if (isHindi) {
                "फसल पैकिंग के लिए तैयार है"
            } else {
                "Produce is ready for packing"
            },
            completed = true
        )

        Spacer(modifier = Modifier.height(10.dp))

        DeliveryStatusCard(
            icon = "🚚",
            title = if (isHindi) "रास्ते में" else "In Transit",
            description = if (isHindi) {
                "ट्रक भोपाल की ओर जा रहा है"
            } else {
                "Truck is on the way to Bhopal"
            },
            completed = true
        )

        Spacer(modifier = Modifier.height(10.dp))

        DeliveryStatusCard(
            icon = "📍",
            title = if (isHindi) "डिलीवरी" else "Delivered",
            description = if (isHindi) {
                "अनुमानित डिलीवरी: आज शाम"
            } else {
                "Estimated delivery: Today evening"
            },
            completed = false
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
                        "📍 वर्तमान स्थान"
                    } else {
                        "📍 Current Location"
                    },
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = if (isHindi) {
                        "सीहोर → भोपाल"
                    } else {
                        "Sehore → Bhopal"
                    },
                    fontSize = 15.sp
                )
            }
        }
    }
}

@Composable
fun DeliveryStatusCard(
    icon: String,
    title: String,
    description: String,
    completed: Boolean
) {

    Card(
        modifier = Modifier.fillMaxWidth()
    ) {

        Column(
            modifier = Modifier.padding(16.dp)
        ) {

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Start
            ) {

                Text(
                    text = icon,
                    fontSize = 24.sp
                )

                Spacer(modifier = Modifier.padding(horizontal = 6.dp))

                Column {

                    Text(
                        text = title,
                        fontSize = 17.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = description,
                        fontSize = 14.sp
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = if (completed) {
                            "✓ Completed"
                        } else {
                            "○ Pending"
                        },
                        fontSize = 13.sp
                    )
                }
            }
        }
    }
}