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
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun SearchScreen(
    language: String,
    onProductSelected: () -> Unit
) {

    val isHindi = language == "Hindi"

    var searchText by remember {
        mutableStateOf("")
    }

    val products = listOf(
        Triple("🍅", if (isHindi) "ताज़ा टमाटर" else "Fresh Tomatoes", "₹35 / kg"),
        Triple("🥔", if (isHindi) "आलू" else "Potatoes", "₹28 / kg"),
        Triple("🧅", if (isHindi) "प्याज" else "Onions", "₹30 / kg"),
        Triple("🥭", if (isHindi) "आम" else "Mangoes", "₹80 / kg"),
        Triple("🍎", if (isHindi) "सेब" else "Apples", "₹120 / kg"),
        Triple("🍌", if (isHindi) "केले" else "Bananas", "₹45 / kg"),
        Triple("🌾", if (isHindi) "गेहूं" else "Wheat", "₹32 / kg"),
        Triple("🍚", if (isHindi) "चावल" else "Rice", "₹48 / kg"),
        Triple("🌽", if (isHindi) "मक्का" else "Maize", "₹25 / kg")
    )

    val filteredProducts = products.filter {
        it.second.contains(searchText, ignoreCase = true)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {

        Text(
            text = if (isHindi) {
                "🔍 फसल खोजें"
            } else {
                "🔍 Search Produce"
            },
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = searchText,
            onValueChange = {
                searchText = it
            },
            modifier = Modifier.fillMaxWidth(),
            label = {
                Text(
                    if (isHindi) {
                        "फसल का नाम लिखें"
                    } else {
                        "Search for produce"
                    }
                )
            },
            singleLine = true
        )

        Spacer(modifier = Modifier.height(20.dp))

        if (filteredProducts.isEmpty()) {

            Text(
                text = if (isHindi) {
                    "कोई फसल नहीं मिली"
                } else {
                    "No produce found"
                },
                fontSize = 17.sp
            )

        } else {

            filteredProducts.forEach { product ->

                SearchProductCard(
                    emoji = product.first,
                    name = product.second,
                    price = product.third,
                    onClick = onProductSelected
                )

                Spacer(modifier = Modifier.height(10.dp))
            }
        }
    }
}

@Composable
fun SearchProductCard(
    emoji: String,
    name: String,
    price: String,
    onClick: () -> Unit
) {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable {
                onClick()
            }
    ) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {

            Text(
                text = "$emoji  $name",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = price,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}