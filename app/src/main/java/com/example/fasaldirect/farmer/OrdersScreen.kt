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
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun OrdersScreen(
    language: String,
    onOrderSelected: () -> Unit
) {

    val isHindi = language == "Hindi"

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {

        Text(
            text = if (isHindi) {
                "📦 मेरे ऑर्डर"
            } else {
                "📦 My Orders"
            },
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = if (isHindi) {
                "आपके हाल के ऑर्डर"
            } else {
                "Your recent orders"
            },
            fontSize = 16.sp
        )

        Spacer(modifier = Modifier.height(24.dp))

        OrderCard(
            orderNumber = "#1024",
            crop = if (isHindi) "टमाटर" else "Tomatoes",
            quantity = "50 kg",
            price = "₹1,750",
            customer = if (isHindi) "भोपाल" else "Bhopal",
            status = if (isHindi) "नया ऑर्डर" else "New Order",
            onClick = onOrderSelected
        )

        Spacer(modifier = Modifier.height(14.dp))

        OrderCard(
            orderNumber = "#1023",
            crop = if (isHindi) "आलू" else "Potatoes",
            quantity = "30 kg",
            price = "₹840",
            customer = if (isHindi) "इंदौर" else "Indore",
            status = if (isHindi) "स्वीकार किया गया" else "Accepted",
            onClick = onOrderSelected
        )

        Spacer(modifier = Modifier.height(14.dp))

        OrderCard(
            orderNumber = "#1022",
            crop = if (isHindi) "प्याज" else "Onions",
            quantity = "40 kg",
            price = "₹1,200",
            customer = if (isHindi) "भोपाल" else "Bhopal",
            status = if (isHindi) "डिलीवरी के लिए तैयार" else "Ready for Delivery",
            onClick = onOrderSelected
        )
    }
}

@Composable
fun OrderCard(
    orderNumber: String,
    crop: String,
    quantity: String,
    price: String,
    customer: String,
    status: String,
    onClick: () -> Unit
) {

    Card(
        modifier = Modifier.fillMaxWidth()
    ) {

        Column(
            modifier = Modifier.padding(16.dp)
        ) {

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {

                Text(
                    text = "📦 Order $orderNumber",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = status,
                    fontSize = 13.sp
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = "🌾 $crop",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = "Quantity: $quantity",
                fontSize = 15.sp
            )

            Text(
                text = "📍 $customer",
                fontSize = 15.sp
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = "Total: $price",
                fontSize = 17.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(12.dp))

            Button(
                onClick = onClick,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("View Order →")
            }
        }
    }
}