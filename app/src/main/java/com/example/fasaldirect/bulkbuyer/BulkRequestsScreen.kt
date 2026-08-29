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
fun BulkRequestsScreen(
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
                "📋 मेरी थोक रिक्वेस्ट"
            } else {
                "📋 My Bulk Requests"
            },
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = if (isHindi) {
                "आपकी भेजी गई खरीद रिक्वेस्ट"
            } else {
                "Your submitted purchase requests"
            },
            fontSize = 15.sp
        )

        Spacer(modifier = Modifier.height(20.dp))

        BulkRequestCard(
            emoji = "🍅",
            product = if (isHindi) "टमाटर" else "Tomatoes",
            quantity = if (isHindi) "1,000 किलो" else "1,000 kg",
            offeredPrice = "₹32 / kg",
            farmer = if (isHindi) {
                "ग्रीन वैली FPO • सीहोर"
            } else {
                "Green Valley FPO • Sehore"
            },
            status = if (isHindi) "🟡 लंबित" else "🟡 Pending"
        )

        Spacer(modifier = Modifier.height(12.dp))

        BulkRequestCard(
            emoji = "🥔",
            product = if (isHindi) "आलू" else "Potatoes",
            quantity = if (isHindi) "2,000 किलो" else "2,000 kg",
            offeredPrice = "₹26 / kg",
            farmer = if (isHindi) {
                "किसान समूह • इंदौर"
            } else {
                "Farmer Group • Indore"
            },
            status = if (isHindi) "🟢 स्वीकार किया गया" else "🟢 Accepted"
        )

        Spacer(modifier = Modifier.height(12.dp))

        BulkRequestCard(
            emoji = "🧅",
            product = if (isHindi) "प्याज" else "Onions",
            quantity = if (isHindi) "1,500 किलो" else "1,500 kg",
            offeredPrice = "₹27 / kg",
            farmer = if (isHindi) {
                "नर्मदा FPO • देवास"
            } else {
                "Narmada FPO • Dewas"
            },
            status = if (isHindi) "🔴 अस्वीकार किया गया" else "🔴 Rejected"
        )
    }
}

@Composable
fun BulkRequestCard(
    emoji: String,
    product: String,
    quantity: String,
    offeredPrice: String,
    farmer: String,
    status: String
) {

    Card(
        modifier = Modifier.fillMaxWidth()
    ) {

        Column(
            modifier = Modifier.padding(18.dp)
        ) {

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {

                Text(
                    text = "$emoji  $product",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = status,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = "📦 $quantity",
                fontSize = 15.sp
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = "💰 $offeredPrice",
                fontSize = 15.sp
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = "👨‍🌾 $farmer",
                fontSize = 14.sp
            )
        }
    }
}