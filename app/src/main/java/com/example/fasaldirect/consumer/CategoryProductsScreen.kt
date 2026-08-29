package com.example.fasaldirect.consumer

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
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
fun CategoryProductsScreen(
    language: String,
    category: String,
    onProductSelected: () -> Unit
) {

    val isHindi = language == "Hindi"

    val categoryTitle = when (category) {
        "vegetables" -> {
            if (isHindi) "🥬 सब्जियां" else "🥬 Vegetables"
        }

        "fruits" -> {
            if (isHindi) "🍎 फल" else "🍎 Fruits"
        }

        "grains" -> {
            if (isHindi) "🌾 अनाज" else "🌾 Grains"
        }

        else -> {
            if (isHindi) "उत्पाद" else "Products"
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {

        Text(
            text = "←  $categoryTitle",
            fontSize = 27.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(20.dp))

        when (category) {

            "vegetables" -> {

                CategoryProductCard(
                    emoji = "🍅",
                    name = if (isHindi) "ताज़ा टमाटर" else "Fresh Tomatoes",
                    price = "₹35 / kg",
                    farmer = if (isHindi) {
                        "ग्रीन वैली FPO • सीहोर"
                    } else {
                        "Green Valley FPO • Sehore"
                    },
                    onClick = onProductSelected
                )

                Spacer(modifier = Modifier.height(12.dp))

                CategoryProductCard(
                    emoji = "🥔",
                    name = if (isHindi) "आलू" else "Potatoes",
                    price = "₹28 / kg",
                    farmer = if (isHindi) {
                        "किसान समूह • इंदौर"
                    } else {
                        "Farmer Group • Indore"
                    },
                    onClick = onProductSelected
                )

                Spacer(modifier = Modifier.height(12.dp))

                CategoryProductCard(
                    emoji = "🧅",
                    name = if (isHindi) "प्याज" else "Onions",
                    price = "₹30 / kg",
                    farmer = if (isHindi) {
                        "नर्मदा FPO • देवास"
                    } else {
                        "Narmada FPO • Dewas"
                    },
                    onClick = onProductSelected
                )
            }

            "fruits" -> {

                CategoryProductCard(
                    emoji = "🥭",
                    name = if (isHindi) "आम" else "Mangoes",
                    price = "₹80 / kg",
                    farmer = if (isHindi) {
                        "किसान समूह • खरगोन"
                    } else {
                        "Farmer Group • Khargone"
                    },
                    onClick = onProductSelected
                )

                Spacer(modifier = Modifier.height(12.dp))

                CategoryProductCard(
                    emoji = "🍎",
                    name = if (isHindi) "सेब" else "Apples",
                    price = "₹120 / kg",
                    farmer = if (isHindi) {
                        "हिमालय FPO • शिमला"
                    } else {
                        "Himalaya FPO • Shimla"
                    },
                    onClick = onProductSelected
                )

                Spacer(modifier = Modifier.height(12.dp))

                CategoryProductCard(
                    emoji = "🍌",
                    name = if (isHindi) "केले" else "Bananas",
                    price = "₹45 / kg",
                    farmer = if (isHindi) {
                        "किसान समूह • बुरहानपुर"
                    } else {
                        "Farmer Group • Burhanpur"
                    },
                    onClick = onProductSelected
                )
            }

            "grains" -> {

                CategoryProductCard(
                    emoji = "🌾",
                    name = if (isHindi) "गेहूं" else "Wheat",
                    price = "₹32 / kg",
                    farmer = if (isHindi) {
                        "ग्रीन फार्म FPO • सीहोर"
                    } else {
                        "Green Farm FPO • Sehore"
                    },
                    onClick = onProductSelected
                )

                Spacer(modifier = Modifier.height(12.dp))

                CategoryProductCard(
                    emoji = "🍚",
                    name = if (isHindi) "चावल" else "Rice",
                    price = "₹48 / kg",
                    farmer = if (isHindi) {
                        "किसान समूह • बालाघाट"
                    } else {
                        "Farmer Group • Balaghat"
                    },
                    onClick = onProductSelected
                )

                Spacer(modifier = Modifier.height(12.dp))

                CategoryProductCard(
                    emoji = "🌽",
                    name = if (isHindi) "मक्का" else "Maize",
                    price = "₹25 / kg",
                    farmer = if (isHindi) {
                        "नर्मदा FPO • होशंगाबाद"
                    } else {
                        "Narmada FPO • Hoshangabad"
                    },
                    onClick = onProductSelected
                )
            }
        }
    }
}

@Composable
fun CategoryProductCard(
    emoji: String,
    name: String,
    price: String,
    farmer: String,
    onClick: () -> Unit
) {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .then(
                Modifier
            )
    ) {

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(18.dp)
        ) {

            Text(
                text = "$emoji  $name",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = price,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(5.dp))

            Text(
                text = "👨‍🌾 $farmer",
                fontSize = 14.sp
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = "View Product →",
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .clickable {
                        onClick()
                    }
                    .padding(vertical = 4.dp)
            )
        }
    }
}