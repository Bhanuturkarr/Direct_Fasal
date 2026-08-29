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
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun FarmerDashboard(
    language: String,
    onSellCrop: () -> Unit,
    onOrders: () -> Unit,
    onEarnings: ()-> Unit,
    onMarketAdvice: ()-> Unit,
    onBulkRequests: () -> Unit

) {

    val isHindi = language == "Hindi"

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {

        Text(
            text = if (isHindi) {
                "🌱 FasalDirect"
            } else {
                "🌱 FasalDirect"
            },
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = if (isHindi) {
                "नमस्ते, किसान जी 👋"
            } else {
                "Good Morning, Farmer 👋"
            },
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = if (isHindi) {
                "आज की जानकारी"
            } else {
                "Today's Information"
            },
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(12.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            DashboardCard(
                emoji = "🌾",
                title = if (isHindi) "फसल बेचें" else "Sell Crop",
                modifier = Modifier.weight(1f),
                onClick = onSellCrop
            )

            DashboardCard(
                emoji = "📦",
                title = if (isHindi) "मेरे ऑर्डर" else "My Orders",
                modifier = Modifier.weight(1f),
                onClick = onOrders
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            DashboardCard(
                emoji = "💰",
                title = if (isHindi) "मेरी कमाई" else "My Earnings",
                modifier = Modifier.weight(1f),
                onClick = onEarnings
            )

            DashboardCard(
                emoji = "🤖",
                title = if (isHindi) "बाजार भाव" else "Market Advice",
                modifier = Modifier.weight(1f),
                onClick = onMarketAdvice
            )


        }
        Spacer(modifier = Modifier.height(12.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            DashboardCard(
                emoji = "🏢",
                title = if (isHindi) "थोक खरीदार" else "Bulk Buyers",
                modifier = Modifier.weight(1f),
                onClick = onBulkRequests
            )
        }

        Spacer(modifier = Modifier.height(28.dp))

        Text(
            text = if (isHindi) {
                "आज का बाजार"
            } else {
                "Today's Market"
            },
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(12.dp))

        MarketCard(
            emoji = "🍅",
            crop = if (isHindi) "टमाटर" else "Tomatoes",
            price = "₹35 / kg",
            advice = if (isHindi) {
                "📈 मांग बढ़ने की संभावना"
            } else {
                "📈 Demand may increase"
            }
        )

        Spacer(modifier = Modifier.height(10.dp))

        MarketCard(
            emoji = "🥔",
            crop = if (isHindi) "आलू" else "Potatoes",
            price = "₹28 / kg",
            advice = if (isHindi) {
                "मांग सामान्य है"
            } else {
                "Demand is normal"
            }
        )
    }
}
@Composable
fun DashboardCard(
    emoji: String,
    title: String,
    modifier: Modifier = Modifier,
    onClick: () -> Unit = {}
) {

    Card(
        modifier = modifier
            .height(120.dp)
            .clickable {
                onClick()
            }
    ) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.Center
        ) {

            Text(
                text = emoji,
                fontSize = 32.sp
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = title,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}
@Composable
fun MarketCard(
    emoji: String,
    crop: String,
    price: String,
    advice: String
) {

    Card(
        modifier = Modifier.fillMaxWidth()
    ) {

        Column(
            modifier = Modifier.padding(16.dp)
        ) {

            Text(
                text = "$emoji  $crop",
                fontSize = 19.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = price,
                fontSize = 18.sp
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = advice,
                fontSize = 14.sp
            )
        }
    }
}