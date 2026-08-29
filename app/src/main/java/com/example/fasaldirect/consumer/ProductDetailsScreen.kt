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
fun ProductDetailsScreen(
    language: String,
    onAddToCart: () -> Unit
) {

    val isHindi = language == "Hindi"

    val quantity = remember {
        mutableStateOf(1)
    }

    val pricePerKg = 35

    val totalPrice = quantity.value * pricePerKg

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {

        Text(
            text = if (isHindi) {
                "←  उत्पाद विवरण"
            } else {
                "←  Product Details"
            },
            fontSize = 26.sp,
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
                    text = "🍅",
                    fontSize = 64.sp
                )

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = if (isHindi) {
                        "ताज़ा टमाटर"
                    } else {
                        "Fresh Tomatoes"
                    },
                    fontSize = 26.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "₹35 / kg",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = if (isHindi) {
                        "👨‍🌾 ग्रीन वैली FPO"
                    } else {
                        "👨‍🌾 Green Valley FPO"
                    },
                    fontSize = 16.sp
                )

                Spacer(modifier = Modifier.height(5.dp))

                Text(
                    text = if (isHindi) {
                        "📍 सीहोर, मध्य प्रदेश"
                    } else {
                        "📍 Sehore, Madhya Pradesh"
                    },
                    fontSize = 16.sp
                )

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = if (isHindi) {
                        "ताज़ी खेत की उपज, सीधे किसान/FPO से।"
                    } else {
                        "Fresh farm produce, directly from the farmer/FPO."
                    },
                    fontSize = 15.sp
                )

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = if (isHindi) {
                        "उपलब्ध: 500 किलो"
                    } else {
                        "Available: 500 kg"
                    },
                    fontSize = 15.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = if (isHindi) {
                "मात्रा"
            } else {
                "Quantity"
            },
            fontSize = 19.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(10.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center
        ) {

            Button(
                onClick = {
                    if (quantity.value > 1) {
                        quantity.value--
                    }
                }
            ) {
                Text(
                    text = "−",
                    fontSize = 22.sp
                )
            }

            Text(
                text = "${quantity.value} kg",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(
                    horizontal = 28.dp,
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
                Text(
                    text = "+",
                    fontSize = 22.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = if (isHindi) {
                "कुल राशि: ₹$totalPrice"
            } else {
                "Total: ₹$totalPrice"
            },
            fontSize = 21.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = onAddToCart,
            modifier = Modifier.fillMaxWidth()
        ) {

            Text(
                text = if (isHindi) {
                    "🛒 कार्ट में जोड़ें"
                } else {
                    "🛒 Add to Cart"
                },
                fontSize = 18.sp
            )
        }
    }
}