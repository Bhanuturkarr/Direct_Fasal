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
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun EarningsScreen(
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
                "💰 मेरी कमाई"
            } else {
                "💰 My Earnings"
            },
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold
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
                        "इस महीने की कमाई"
                    } else {
                        "This Month"
                    },
                    fontSize = 16.sp
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "₹18,450",
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = if (isHindi) {
                        "↑ 12% पिछले महीने से अधिक"
                    } else {
                        "↑ 12% higher than last month"
                    },
                    fontSize = 14.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            EarningsInfoCard(
                title = if (isHindi) {
                    "आज की कमाई"
                } else {
                    "Today's Earnings"
                },
                value = "₹2,350",
                modifier = Modifier.weight(1f)
            )

            EarningsInfoCard(
                title = if (isHindi) {
                    "कुल बिक्री"
                } else {
                    "Total Sales"
                },
                value = "₹24,800",
                modifier = Modifier.weight(1f)
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        EarningsInfoCard(
            title = if (isHindi) {
                "बेचे गए उत्पाद"
            } else {
                "Products Sold"
            },
            value = "420 kg",
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = if (isHindi) {
                "हाल की बिक्री"
            } else {
                "Recent Sales"
            },
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(12.dp))

        SaleCard(
            crop = if (isHindi) "🍅 टमाटर" else "🍅 Tomatoes",
            amount = "₹1,750",
            quantity = "50 kg"
        )

        Spacer(modifier = Modifier.height(10.dp))

        SaleCard(
            crop = if (isHindi) "🥔 आलू" else "🥔 Potatoes",
            amount = "₹840",
            quantity = "30 kg"
        )

        Spacer(modifier = Modifier.height(10.dp))

        SaleCard(
            crop = if (isHindi) "🧅 प्याज" else "🧅 Onions",
            amount = "₹1,200",
            quantity = "40 kg"
        )
    }
}

@Composable
fun EarningsInfoCard(
    title: String,
    value: String,
    modifier: Modifier = Modifier
) {

    Card(
        modifier = modifier
    ) {

        Column(
            modifier = Modifier.padding(16.dp)
        ) {

            Text(
                text = title,
                fontSize = 14.sp
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = value,
                fontSize = 21.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun SaleCard(
    crop: String,
    amount: String,
    quantity: String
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
                    text = crop,
                    fontSize = 17.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = quantity,
                    fontSize = 14.sp
                )
            }

            Text(
                text = amount,
                fontSize = 17.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}