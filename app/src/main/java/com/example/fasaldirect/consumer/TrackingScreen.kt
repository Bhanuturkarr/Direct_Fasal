package com.example.fasaldirect.consumer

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
fun TrackingScreen(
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
                "🚚 ऑर्डर ट्रैक करें"
            } else {
                "🚚 Track Order"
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

        Spacer(modifier = Modifier.height(20.dp))

        Card(
            modifier = Modifier.fillMaxWidth()
        ) {

            Column(
                modifier = Modifier.padding(20.dp)
            ) {

                Text(
                    text = if (isHindi) {
                        "🍅 ताज़ा टमाटर"
                    } else {
                        "🍅 Fresh Tomatoes"
                    },
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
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
                        "Total: ₹110"
                    },
                    fontSize = 17.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = if (isHindi) {
                "ऑर्डर की स्थिति"
            } else {
                "Order Status"
            },
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(16.dp))

        TrackingStep(
            status = if (isHindi) "ऑर्डर दिया गया" else "Order Placed",
            completed = true,
            isHindi = isHindi
        )

        TrackingStep(
            status = if (isHindi) "किसान ने स्वीकार किया" else "Farmer Accepted",
            completed = true,
            isHindi = isHindi
        )

        TrackingStep(
            status = if (isHindi) "पिकअप के लिए तैयार" else "Ready for Pickup",
            completed = false,
            isHindi = isHindi
        )

        TrackingStep(
            status = if (isHindi) "डिलीवरी के लिए रवाना" else "Out for Delivery",
            completed = false,
            isHindi = isHindi
        )

        TrackingStep(
            status = if (isHindi) "डिलीवर हो गया" else "Delivered",
            completed = false,
            isHindi = isHindi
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
                        "📍 डिलीवरी जानकारी"
                    } else {
                        "📍 Delivery Information"
                    },
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = if (isHindi) {
                        "किसान: सीहोर"
                    } else {
                        "Farmer: Sehore"
                    },
                    fontSize = 15.sp
                )

                Text(
                    text = if (isHindi) {
                        "आपका स्थान: भोपाल"
                    } else {
                        "Your Location: Bhopal"
                    },
                    fontSize = 15.sp
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = if (isHindi) {
                        "अनुमानित डिलीवरी: आज शाम"
                    } else {
                        "Estimated Delivery: Today evening"
                    },
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Composable
fun TrackingStep(
    status: String,
    completed: Boolean,
    isHindi: Boolean
) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 7.dp),
        horizontalArrangement = Arrangement.Start
    ) {

        Text(
            text = if (completed) "●" else "○",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = status,
            fontSize = 16.sp,
            modifier = Modifier.padding(start = 12.dp)
        )
    }
}