package com.example.fasaldirect.bulkbuyer

import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.FilterChip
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
import androidx.compose.material3.ExperimentalMaterial3Api

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BulkBuyerHomeScreen(
    language: String,
    onProductSelected: () -> Unit,
    onRequests: () -> Unit
) {

    val isHindi = language == "Hindi"

    var searchText by remember {
        mutableStateOf("")
    }

    var selectedCategory by remember {
        mutableStateOf("All")
    }

    val tomatoesName = if (isHindi) "टमाटर" else "Tomatoes"
    val potatoesName = if (isHindi) "आलू" else "Potatoes"

    val showTomatoes =
        (selectedCategory == "All" || selectedCategory == "Vegetables") &&
                (
                        searchText.isBlank() ||
                                tomatoesName.contains(searchText, ignoreCase = true) ||
                                "tomatoes".contains(searchText, ignoreCase = true) ||
                                "tomato".contains(searchText, ignoreCase = true) ||
                                "टमाटर".contains(searchText, ignoreCase = true)
                        )

    val showPotatoes =
        (selectedCategory == "All" || selectedCategory == "Vegetables") &&
                (
                        searchText.isBlank() ||
                                potatoesName.contains(searchText, ignoreCase = true) ||
                                "potatoes".contains(searchText, ignoreCase = true) ||
                                "potato".contains(searchText, ignoreCase = true) ||
                                "आलू".contains(searchText, ignoreCase = true)
                        )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp)
    ) {

        Text(
            text = "🏢 DirectFasal",
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = if (isHindi) {
                "थोक खरीदार डैशबोर्ड"
            } else {
                "Bulk Buyer Dashboard"
            },
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(6.dp))

        Text(
            text = if (isHindi) {
                "किसानों और FPOs से सीधे बड़ी मात्रा में खरीदें"
            } else {
                "Buy directly from farmers and FPOs in bulk"
            },
            fontSize = 15.sp
        )

        Spacer(modifier = Modifier.height(20.dp))

        OutlinedTextField(
            value = searchText,
            onValueChange = {
                searchText = it
            },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            label = {
                Text(
                    text = if (isHindi) {
                        "फसल खोजें"
                    } else {
                        "Search produce"
                    }
                )
            },
            placeholder = {
                Text(
                    text = if (isHindi) {
                        "जैसे टमाटर, आलू..."
                    } else {
                        "e.g. tomatoes, potatoes..."
                    }
                )
            },
            leadingIcon = {
                Text("🔍")
            }
        )

        Spacer(modifier = Modifier.height(12.dp))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {

            FilterChip(
                selected = selectedCategory == "All",
                onClick = {
                    selectedCategory = "All"
                },
                label = {
                    Text(
                        if (isHindi) "सभी" else "All"
                    )
                }
            )

            FilterChip(
                selected = selectedCategory == "Vegetables",
                onClick = {
                    selectedCategory = "Vegetables"
                },
                label = {
                    Text(
                        if (isHindi) "सब्जियां" else "Vegetables"
                    )
                }
            )

            FilterChip(
                selected = selectedCategory == "Fruits",
                onClick = {
                    selectedCategory = "Fruits"
                },
                label = {
                    Text(
                        if (isHindi) "फल" else "Fruits"
                    )
                }
            )

            FilterChip(
                selected = selectedCategory == "Grains",
                onClick = {
                    selectedCategory = "Grains"
                },
                label = {
                    Text(
                        if (isHindi) "अनाज" else "Grains"
                    )
                }
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = if (isHindi) {
                "उपलब्ध फसल"
            } else {
                "Available Produce"
            },
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(12.dp))

        if (showTomatoes) {

            BulkProductCard(
                emoji = "🍅",
                product = tomatoesName,
                price = "₹30–35 / kg",
                quantity = if (isHindi) {
                    "उपलब्ध: 2,000 kg"
                } else {
                    "Available: 2,000 kg"
                },
                farmer = if (isHindi) {
                    "ग्रीन वैली FPO • सीहोर"
                } else {
                    "Green Valley FPO • Sehore"
                },
                onClick = onProductSelected
            )

            Spacer(modifier = Modifier.height(12.dp))
        }

        if (showPotatoes) {

            BulkProductCard(
                emoji = "🥔",
                product = potatoesName,
                price = "₹25–28 / kg",
                quantity = if (isHindi) {
                    "उपलब्ध: 3,500 kg"
                } else {
                    "Available: 3,500 kg"
                },
                farmer = if (isHindi) {
                    "किसान समूह • इंदौर"
                } else {
                    "Farmer Group • Indore"
                },
                onClick = onProductSelected
            )

            Spacer(modifier = Modifier.height(20.dp))
        }

        if (!showTomatoes && !showPotatoes) {

            Text(
                text = if (isHindi) {
                    "😕 कोई फसल नहीं मिली"
                } else {
                    "😕 No produce found"
                },
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(20.dp))
        }

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .clickable {
                    onRequests()
                }
        ) {

            Text(
                text = if (isHindi) {
                    "📋 मेरी थोक रिक्वेस्ट"
                } else {
                    "📋 My Bulk Requests"
                },
                fontSize = 17.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(18.dp)
            )
        }
    }
}

@Composable
fun BulkProductCard(
    emoji: String,
    product: String,
    price: String,
    quantity: String,
    farmer: String,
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
                text = quantity,
                fontSize = 14.sp
            )

            Spacer(modifier = Modifier.height(5.dp))

            Text(
                text = "👨‍🌾 $farmer",
                fontSize = 14.sp
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = if (product == "टमाटर") {
                    "थोक कोटेशन का अनुरोध करें →"
                } else {
                    "Request Bulk Quote →"
                },
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}