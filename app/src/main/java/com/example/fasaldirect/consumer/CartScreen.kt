package com.example.fasaldirect.consumer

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
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun CartScreen(
    language: String,
    onCheckout: () -> Unit
) {

    val isHindi = language == "Hindi"

    val quantity = remember {
        mutableStateOf(1)
    }

    val pricePerKg = 35

    val subtotal = quantity.value * pricePerKg

    val deliveryCharge = 40

    val total = subtotal + deliveryCharge

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {

        Text(
            text = if (isHindi) {
                "🛒 मेरी कार्ट"
            } else {
                "🛒 My Cart"
            },
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold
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
                        "🍅 ताज़ा टमाटर"
                    } else {
                        "🍅 Fresh Tomatoes"
                    },
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = "₹35 / kg",
                    fontSize = 16.sp
                )

                Spacer(modifier = Modifier.height(14.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {

                    Text(
                        text = if (isHindi) {
                            "मात्रा"
                        } else {
                            "Quantity"
                        },
                        fontSize = 16.sp
                    )

                    Row {

                        Button(
                            onClick = {
                                if (quantity.value > 1) {
                                    quantity.value--
                                }
                            }
                        ) {
                            Text("−")
                        }

                        Text(
                            text = "${quantity.value} kg",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(
                                horizontal = 16.dp,
                                vertical = 10.dp
                            )
                        )

                        Button(
                            onClick = {
                                if (quantity.value < 500) {
                                    quantity.value++
                                }
                            }
                        ) {
                            Text("+")
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = if (isHindi) {
                "ऑर्डर सारांश"
            } else {
                "Order Summary"
            },
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(12.dp))

        SummaryRow(
            label = if (isHindi) "फसल की कीमत" else "Produce",
            value = "₹$subtotal"
        )

        Spacer(modifier = Modifier.height(8.dp))

        SummaryRow(
            label = if (isHindi) "डिलीवरी शुल्क" else "Delivery",
            value = "₹$deliveryCharge"
        )

        Spacer(modifier = Modifier.height(12.dp))

        SummaryRow(
            label = if (isHindi) "कुल राशि" else "Total",
            value = "₹$total",
            bold = true
        )

        Spacer(modifier = Modifier.height(24.dp))

        Card(
            modifier = Modifier.fillMaxWidth()
        ) {

            Column(
                modifier = Modifier.padding(16.dp)
            ) {

                Text(
                    text = if (isHindi) {
                        "👨‍🌾 सीधे किसान/FPO से खरीदारी"
                    } else {
                        "👨‍🌾 Buying directly from farmer/FPO"
                    },
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(5.dp))

                Text(
                    text = if (isHindi) {
                        "📍 सीहोर, मध्य प्रदेश"
                    } else {
                        "📍 Sehore, Madhya Pradesh"
                    },
                    fontSize = 14.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = onCheckout,
            modifier = Modifier.fillMaxWidth()
        ) {

            Text(
                text = if (isHindi) {
                    "💳 चेकआउट करें"
                } else {
                    "💳 Proceed to Checkout"
                },
                fontSize = 18.sp
            )
        }
    }
}

@Composable
fun SummaryRow(
    label: String,
    value: String,
    bold: Boolean = false
) {

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {

        Text(
            text = label,
            fontSize = if (bold) 18.sp else 16.sp,
            fontWeight = if (bold) {
                FontWeight.Bold
            } else {
                FontWeight.Normal
            }
        )

        Text(
            text = value,
            fontSize = if (bold) 18.sp else 16.sp,
            fontWeight = if (bold) {
                FontWeight.Bold
            } else {
                FontWeight.Normal
            }
        )
    }
}