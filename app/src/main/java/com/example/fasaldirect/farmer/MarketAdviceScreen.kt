package com.example.fasaldirect.farmer

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun MarketAdviceScreen(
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
                "🤖 बाजार की सलाह"
            } else {
                "🤖 Market Advice"
            },
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = if (isHindi) {
                "AI की मदद से बाजार की जानकारी"
            } else {
                "AI-powered market insights"
            },
            fontSize = 16.sp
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
                        "🤖 AI सुझाव"
                    } else {
                        "🤖 AI Recommendation"
                    },
                    fontSize = 19.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = if (isHindi) {
                        "अगले 7 दिनों में टमाटर की मांग बढ़ सकती है।"
                    } else {
                        "Tomato demand may increase over the next 7 days."
                    },
                    fontSize = 17.sp
                )

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = if (isHindi) {
                        "💡 लगभग 700 किलो टमाटर तैयार रखें।"
                    } else {
                        "💡 Keep approximately 700 kg of tomatoes ready."
                    },
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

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

        MarketAdviceCard(
            emoji = "🍅",
            crop = if (isHindi) "टमाटर" else "Tomatoes",
            price = "₹35 / kg",
            trend = if (isHindi) {
                "📈 मांग बढ़ सकती है"
            } else {
                "📈 Demand may increase"
            }
        )

        Spacer(modifier = Modifier.height(10.dp))

        MarketAdviceCard(
            emoji = "🥔",
            crop = if (isHindi) "आलू" else "Potatoes",
            price = "₹28 / kg",
            trend = if (isHindi) {
                "➡️ मांग सामान्य"
            } else {
                "➡️ Demand is normal"
            }
        )

        Spacer(modifier = Modifier.height(10.dp))

        MarketAdviceCard(
            emoji = "🧅",
            crop = if (isHindi) "प्याज" else "Onions",
            price = "₹30 / kg",
            trend = if (isHindi) {
                "📈 मांग बढ़ने की संभावना"
            } else {
                "📈 Demand may increase"
            }
        )

        Spacer(modifier = Modifier.height(20.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors()
        ) {

            Column(
                modifier = Modifier.padding(18.dp)
            ) {

                Text(
                    text = if (isHindi) {
                        "💡 किसान के लिए सलाह"
                    } else {
                        "💡 Advice for Farmer"
                    },
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = if (isHindi) {
                        "बाजार की मांग को देखते हुए टमाटर की बिक्री के लिए यह अच्छा समय हो सकता है।"
                    } else {
                        "Based on market demand, this may be a good time to sell tomatoes."
                    },
                    fontSize = 15.sp
                )
            }
        }
    }
}

@Composable
fun MarketAdviceCard(
    emoji: String,
    crop: String,
    price: String,
    trend: String
) {

    Card(
        modifier = Modifier.fillMaxWidth()
    ) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {

            Column {

                Text(
                    text = "$emoji  $crop",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(5.dp))

                Text(
                    text = price,
                    fontSize = 16.sp
                )
            }

            Text(
                text = trend,
                fontSize = 14.sp
            )
        }
    }
}