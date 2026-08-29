package com.example.fasaldirect.consumer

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
fun ConsumerHomeScreen(
    language: String,
    onProductSelected: () -> Unit,
    onCategorySelected: (String) -> Unit,
    onSearch: () -> Unit
) {

    val isHindi = language == "Hindi"

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {

        Text(
            text = "🌱 AgriConnect",
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = if (isHindi) {
                "नमस्ते! 👋"
            } else {
                "Hello! 👋"
            },
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(6.dp))

        Text(
            text = if (isHindi) {
                "सीधे किसानों से ताज़ा फसल खरीदें"
            } else {
                "Buy fresh produce directly from farmers"
            },
            fontSize = 16.sp
        )

        Spacer(modifier = Modifier.height(20.dp))

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .clickable {
                    onSearch()
                }
        ) {
            Text(
                text = if (isHindi) {
                    "🔍  फसल खोजें"
                } else {
                    "🔍  Search for produce"
                },
                fontSize = 17.sp,
                modifier = Modifier.padding(18.dp)
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = if (isHindi) {
                "श्रेणियां"
            } else {
                "Categories"
            },
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(12.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {

            CategoryCard(
                emoji = "🥬",
                name = if (isHindi) "सब्जियां" else "Vegetables",
                modifier = Modifier.weight(1f),
                onClick = {
                    onCategorySelected("vegetables")
                }
            )

            CategoryCard(
                emoji = "🍎",
                name = if (isHindi) "फल" else "Fruits",
                modifier = Modifier.weight(1f),
                onClick = {
                    onCategorySelected("fruits")
                }
            )

            CategoryCard(
                emoji = "🌾",
                name = if (isHindi) "अनाज" else "Grains",
                modifier = Modifier.weight(1f),
                onClick = {
                    onCategorySelected("grains")
                }
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = if (isHindi) {
                "किसानों से ताज़ा फसल"
            } else {
                "Fresh from Farmers"
            },
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(12.dp))

        ProductCard(
            emoji = "🍅",
            product = if (isHindi) "ताज़ा टमाटर" else "Fresh Tomatoes",
            price = "₹35 / kg",
            farmer = if (isHindi) "ग्रीन वैली FPO" else "Green Valley FPO",
            location = if (isHindi) "📍 सीहोर" else "📍 Sehore",
            onClick = onProductSelected
        )

        Spacer(modifier = Modifier.height(12.dp))

        ProductCard(
            emoji = "🥔",
            product = if (isHindi) "आलू" else "Potatoes",
            price = "₹28 / kg",
            farmer = if (isHindi) "किसान समूह" else "Farmer Group",
            location = if (isHindi) "📍 इंदौर" else "📍 Indore",
            onClick = onProductSelected
        )
    }
}

@Composable
fun CategoryCard(
    emoji: String,
    name: String,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {

    Card(
        modifier = modifier
            .height(100.dp)
            .clickable {
                onClick()
            }
    ) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(10.dp),
            verticalArrangement = Arrangement.Center
        ) {

            Text(
                text = emoji,
                fontSize = 28.sp
            )

            Spacer(modifier = Modifier.height(5.dp))

            Text(
                text = name,
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun ProductCard(
    emoji: String,
    product: String,
    price: String,
    farmer: String,
    location: String,
    onClick: () -> Unit
) {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable {
                onClick()
            }
    ) {

        Column(
            modifier = Modifier.padding(16.dp)
        ) {

            Text(
                text = "$emoji  $product",
                fontSize = 19.sp,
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

            Spacer(modifier = Modifier.height(3.dp))

            Text(
                text = location,
                fontSize = 14.sp
            )
        }
    }
}