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
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun CheckoutScreen(
    language: String,
    onOrderPlaced: () -> Unit
) {

    val isHindi = language == "Hindi"

    val address = remember {
        mutableStateOf("")
    }

    val selectedPayment = remember {
        mutableStateOf("Cash")
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {

        Text(
            text = if (isHindi) {
                "💳 चेकआउट"
            } else {
                "💳 Checkout"
            },
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = if (isHindi) {
                "डिलीवरी का पता"
            } else {
                "Delivery Address"
            },
            fontSize = 19.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(10.dp))

        OutlinedTextField(
            value = address.value,
            onValueChange = {
                address.value = it
            },
            modifier = Modifier.fillMaxWidth(),
            label = {
                Text(
                    if (isHindi) {
                        "अपना पता लिखें"
                    } else {
                        "Enter your address"
                    }
                )
            },
            minLines = 3
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = if (isHindi) {
                "भुगतान का तरीका"
            } else {
                "Payment Method"
            },
            fontSize = 19.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(10.dp))

        Card(
            modifier = Modifier.fillMaxWidth()
        ) {

            Column(
                modifier = Modifier.padding(10.dp)
            ) {

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = androidx.compose.ui.Alignment.CenterVertically
                ) {

                    RadioButton(
                        selected = selectedPayment.value == "Cash",
                        onClick = {
                            selectedPayment.value = "Cash"
                        }
                    )

                    Text(
                        text = if (isHindi) {
                            "कैश ऑन डिलीवरी"
                        } else {
                            "Cash on Delivery"
                        },
                        fontSize = 16.sp
                    )
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = androidx.compose.ui.Alignment.CenterVertically
                ) {

                    RadioButton(
                        selected = selectedPayment.value == "Online",
                        onClick = {
                            selectedPayment.value = "Online"
                        }
                    )

                    Text(
                        text = if (isHindi) {
                            "ऑनलाइन भुगतान"
                        } else {
                            "Online Payment"
                        },
                        fontSize = 16.sp
                    )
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
            fontSize = 19.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(10.dp))

        Card(
            modifier = Modifier.fillMaxWidth()
        ) {

            Column(
                modifier = Modifier.padding(16.dp)
            ) {

                SummaryLine(
                    label = if (isHindi) "ताज़ा टमाटर" else "Fresh Tomatoes",
                    value = "₹70"
                )

                Spacer(modifier = Modifier.height(8.dp))

                SummaryLine(
                    label = if (isHindi) "डिलीवरी शुल्क" else "Delivery",
                    value = "₹40"
                )

                Spacer(modifier = Modifier.height(10.dp))

                SummaryLine(
                    label = if (isHindi) "कुल राशि" else "Total",
                    value = "₹110",
                    bold = true
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = {
                if (address.value.isNotBlank()) {
                    onOrderPlaced()
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {

            Text(
                text = if (isHindi) {
                    "✅ ऑर्डर करें"
                } else {
                    "✅ Place Order"
                },
                fontSize = 18.sp
            )
        }
    }
}

@Composable
fun SummaryLine(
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