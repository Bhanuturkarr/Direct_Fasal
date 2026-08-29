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
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun FarmerBulkRequestsScreen(
    language: String,
    onCounterOffer: () -> Unit
) {

    val isHindi = language == "Hindi"

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {

        Text(
            text = if (isHindi) {
                "📦 थोक खरीद रिक्वेस्ट"
            } else {
                "📦 Bulk Buyer Requests"
            },
            fontSize = 27.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = if (isHindi) {
                "खरीदारों की बड़ी मात्रा की रिक्वेस्ट देखें"
            } else {
                "View bulk purchase requests from buyers"
            },
            fontSize = 15.sp
        )

        Spacer(modifier = Modifier.height(20.dp))

        BulkBuyerRequestCard(
            product = if (isHindi) "🍅 टमाटर" else "🍅 Tomatoes",
            buyer = if (isHindi) "ABC Foods Pvt. Ltd." else "ABC Foods Pvt. Ltd.",
            quantity = if (isHindi) "1,000 किलो" else "1,000 kg",
            offeredPrice = "₹32 / kg",
            delivery = if (isHindi) "भोपाल" else "Bhopal",
            requiredDate = "30 Aug",
            onAccept = {
                // Will connect to backend later
            },
            onReject = {
                // Will connect to backend later
            },
            onCounterOffer = onCounterOffer
        )

        Spacer(modifier = Modifier.height(14.dp))

        BulkBuyerRequestCard(
            product = if (isHindi) "🥔 आलू" else "🥔 Potatoes",
            buyer = if (isHindi) "FreshMart Retail" else "FreshMart Retail",
            quantity = if (isHindi) "2,000 किलो" else "2,000 kg",
            offeredPrice = "₹26 / kg",
            delivery = if (isHindi) "इंदौर" else "Indore",
            requiredDate = "2 Sep",
            onAccept = {
                // Will connect to backend later
            },
            onReject = {
                // Will connect to backend later
            },
            onCounterOffer = onCounterOffer
        )
    }
}

@Composable
fun BulkBuyerRequestCard(
    product: String,
    buyer: String,
    quantity: String,
    offeredPrice: String,
    delivery: String,
    requiredDate: String,
    onAccept: () -> Unit,
    onReject: () -> Unit,
    onCounterOffer: () -> Unit
) {

    Card(
        modifier = Modifier.fillMaxWidth()
    ) {

        Column(
            modifier = Modifier.padding(18.dp)
        ) {

            Text(
                text = product,
                fontSize = 21.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "🏢 Buyer: $buyer",
                fontSize = 15.sp
            )

            Spacer(modifier = Modifier.height(5.dp))

            Text(
                text = "📦 Quantity: $quantity",
                fontSize = 15.sp
            )

            Spacer(modifier = Modifier.height(5.dp))

            Text(
                text = "💰 Offered Price: $offeredPrice",
                fontSize = 15.sp
            )

            Spacer(modifier = Modifier.height(5.dp))

            Text(
                text = "📍 Delivery: $delivery",
                fontSize = 15.sp
            )

            Spacer(modifier = Modifier.height(5.dp))

            Text(
                text = "📅 Required: $requiredDate",
                fontSize = 15.sp
            )

            Spacer(modifier = Modifier.height(16.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {

                OutlinedButton(
                    onClick = onReject,
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Reject")
                }

                Button(
                    onClick = onAccept,
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Accept")
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            OutlinedButton(
                onClick = onCounterOffer,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("💰 Counter Offer")
            }
        }
    }
}