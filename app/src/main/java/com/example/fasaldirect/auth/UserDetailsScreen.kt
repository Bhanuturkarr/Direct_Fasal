package com.example.fasaldirect.auth

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun UserDetailsScreen(
    language: String,
    role: String,
    onContinue: (
        String, // fullName
        String, // mobileNumber
        String, // city
        String, // district
        String, // state
        String, // address
        String, // pinCode
        String, // organizationName
        String, // farmSize
        String  // businessType
    ) -> Unit
) {

    val isHindi = language == "Hindi"
    val normalizedRole = role.trim().lowercase()

    var fullName by remember { mutableStateOf("") }
    var mobileNumber by remember { mutableStateOf("") }
    var city by remember { mutableStateOf("") }
    var district by remember { mutableStateOf("") }
    var state by remember { mutableStateOf("") }
    var address by remember { mutableStateOf("") }
    var pinCode by remember { mutableStateOf("") }
    var organizationName by remember { mutableStateOf("") }
    var farmSize by remember { mutableStateOf("") }
    var businessType by remember { mutableStateOf("") }

    var errorMessage by remember { mutableStateOf("") }

    val roleText = when (normalizedRole) {
        "farmer" -> if (isHindi) "किसान" else "Farmer"
        "consumer" -> if (isHindi) "ग्राहक" else "Consumer"
        "bulk" -> if (isHindi) "थोक खरीदार" else "Bulk Buyer"
        else -> if (isHindi) "उपयोगकर्ता" else "User"
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top
    ) {

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "🌱",
            fontSize = 48.sp
        )

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = if (isHindi) {
                "अपनी जानकारी भरें"
            } else {
                "Complete Your Profile"
            },
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = if (isHindi) {
                "$roleText की जानकारी"
            } else {
                "$roleText Details"
            },
            fontSize = 17.sp
        )

        Spacer(modifier = Modifier.height(24.dp))

        // =========================
        // FARMER
        // =========================

        if (normalizedRole == "farmer") {

            OutlinedTextField(
                value = fullName,
                onValueChange = {
                    fullName = it
                    errorMessage = ""
                },
                modifier = Modifier.fillMaxWidth(),
                label = {
                    Text(if (isHindi) "पूरा नाम" else "Full Name")
                },
                singleLine = true
            )

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedTextField(
                value = mobileNumber,
                onValueChange = {
                    mobileNumber = it
                    errorMessage = ""
                },
                modifier = Modifier.fillMaxWidth(),
                label = {
                    Text(if (isHindi) "मोबाइल नंबर" else "Mobile Number")
                },
                singleLine = true
            )

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedTextField(
                value = organizationName,
                onValueChange = {
                    organizationName = it
                    errorMessage = ""
                },
                modifier = Modifier.fillMaxWidth(),
                label = {
                    Text(
                        if (isHindi) "फार्म / FPO का नाम"
                        else "Farm / FPO Name"
                    )
                },
                singleLine = true
            )

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedTextField(
                value = farmSize,
                onValueChange = {
                    farmSize = it
                    errorMessage = ""
                },
                modifier = Modifier.fillMaxWidth(),
                label = {
                    Text(
                        if (isHindi) "खेत का आकार (एकड़)"
                        else "Farm Size (Acres)"
                    )
                },
                singleLine = true
            )

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedTextField(
                value = city,
                onValueChange = {
                    city = it
                    errorMessage = ""
                },
                modifier = Modifier.fillMaxWidth(),
                label = {
                    Text(if (isHindi) "गांव / शहर" else "Village / City")
                },
                singleLine = true
            )

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedTextField(
                value = district,
                onValueChange = {
                    district = it
                    errorMessage = ""
                },
                modifier = Modifier.fillMaxWidth(),
                label = {
                    Text(if (isHindi) "जिला" else "District")
                },
                singleLine = true
            )

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedTextField(
                value = state,
                onValueChange = {
                    state = it
                    errorMessage = ""
                },
                modifier = Modifier.fillMaxWidth(),
                label = {
                    Text(if (isHindi) "राज्य" else "State")
                },
                singleLine = true
            )
        }

        // =========================
        // CONSUMER
        // =========================

        if (normalizedRole == "consumer") {

            OutlinedTextField(
                value = fullName,
                onValueChange = {
                    fullName = it
                    errorMessage = ""
                },
                modifier = Modifier.fillMaxWidth(),
                label = {
                    Text(if (isHindi) "पूरा नाम" else "Full Name")
                },
                singleLine = true
            )

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedTextField(
                value = mobileNumber,
                onValueChange = {
                    mobileNumber = it
                    errorMessage = ""
                },
                modifier = Modifier.fillMaxWidth(),
                label = {
                    Text(if (isHindi) "मोबाइल नंबर" else "Mobile Number")
                },
                singleLine = true
            )

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedTextField(
                value = address,
                onValueChange = {
                    address = it
                    errorMessage = ""
                },
                modifier = Modifier.fillMaxWidth(),
                label = {
                    Text(if (isHindi) "डिलीवरी पता" else "Delivery Address")
                }
            )

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedTextField(
                value = city,
                onValueChange = {
                    city = it
                    errorMessage = ""
                },
                modifier = Modifier.fillMaxWidth(),
                label = {
                    Text(if (isHindi) "शहर" else "City")
                },
                singleLine = true
            )

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedTextField(
                value = district,
                onValueChange = {
                    district = it
                    errorMessage = ""
                },
                modifier = Modifier.fillMaxWidth(),
                label = {
                    Text(if (isHindi) "जिला" else "District")
                },
                singleLine = true
            )

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedTextField(
                value = state,
                onValueChange = {
                    state = it
                    errorMessage = ""
                },
                modifier = Modifier.fillMaxWidth(),
                label = {
                    Text(if (isHindi) "राज्य" else "State")
                },
                singleLine = true
            )

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedTextField(
                value = pinCode,
                onValueChange = {
                    pinCode = it
                    errorMessage = ""
                },
                modifier = Modifier.fillMaxWidth(),
                label = {
                    Text(if (isHindi) "पिन कोड" else "PIN Code")
                },
                singleLine = true
            )
        }

        // =========================
        // BULK BUYER
        // =========================

        if (normalizedRole == "bulk") {

            OutlinedTextField(
                value = organizationName,
                onValueChange = {
                    organizationName = it
                    errorMessage = ""
                },
                modifier = Modifier.fillMaxWidth(),
                label = {
                    Text(
                        if (isHindi) "व्यवसाय / संगठन का नाम"
                        else "Business / Organization Name"
                    )
                },
                singleLine = true
            )

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedTextField(
                value = fullName,
                onValueChange = {
                    fullName = it
                    errorMessage = ""
                },
                modifier = Modifier.fillMaxWidth(),
                label = {
                    Text(
                        if (isHindi) "संपर्क व्यक्ति का नाम"
                        else "Contact Person Name"
                    )
                },
                singleLine = true
            )

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedTextField(
                value = mobileNumber,
                onValueChange = {
                    mobileNumber = it
                    errorMessage = ""
                },
                modifier = Modifier.fillMaxWidth(),
                label = {
                    Text(if (isHindi) "मोबाइल नंबर" else "Mobile Number")
                },
                singleLine = true
            )

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedTextField(
                value = businessType,
                onValueChange = {
                    businessType = it
                    errorMessage = ""
                },
                modifier = Modifier.fillMaxWidth(),
                label = {
                    Text(
                        if (isHindi) "व्यवसाय का प्रकार"
                        else "Business Type"
                    )
                },
                singleLine = true
            )

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedTextField(
                value = address,
                onValueChange = {
                    address = it
                    errorMessage = ""
                },
                modifier = Modifier.fillMaxWidth(),
                label = {
                    Text(
                        if (isHindi) "व्यवसाय का पता"
                        else "Business Address"
                    )
                }
            )

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedTextField(
                value = city,
                onValueChange = {
                    city = it
                    errorMessage = ""
                },
                modifier = Modifier.fillMaxWidth(),
                label = {
                    Text(if (isHindi) "शहर" else "City")
                },
                singleLine = true
            )

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedTextField(
                value = district,
                onValueChange = {
                    district = it
                    errorMessage = ""
                },
                modifier = Modifier.fillMaxWidth(),
                label = {
                    Text(if (isHindi) "जिला" else "District")
                },
                singleLine = true
            )

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedTextField(
                value = state,
                onValueChange = {
                    state = it
                    errorMessage = ""
                },
                modifier = Modifier.fillMaxWidth(),
                label = {
                    Text(if (isHindi) "राज्य" else "State")
                },
                singleLine = true
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        if (errorMessage.isNotEmpty()) {

            Text(
                text = errorMessage,
                fontSize = 14.sp
            )

            Spacer(modifier = Modifier.height(8.dp))
        }

        Button(
            onClick = {

                val valid = when (normalizedRole) {

                    "farmer" ->
                        fullName.isNotBlank() &&
                                mobileNumber.isNotBlank() &&
                                organizationName.isNotBlank() &&
                                farmSize.isNotBlank() &&
                                city.isNotBlank() &&
                                district.isNotBlank() &&
                                state.isNotBlank()

                    "consumer" ->
                        fullName.isNotBlank() &&
                                mobileNumber.isNotBlank() &&
                                address.isNotBlank() &&
                                city.isNotBlank() &&
                                district.isNotBlank() &&
                                state.isNotBlank() &&
                                pinCode.isNotBlank()

                    "bulk" ->
                        organizationName.isNotBlank() &&
                                fullName.isNotBlank() &&
                                mobileNumber.isNotBlank() &&
                                businessType.isNotBlank() &&
                                address.isNotBlank() &&
                                city.isNotBlank() &&
                                district.isNotBlank() &&
                                state.isNotBlank()

                    else -> false
                }

                if (valid) {

                    errorMessage = ""

                    onContinue(
                        fullName.trim(),
                        mobileNumber.trim(),
                        city.trim(),
                        district.trim(),
                        state.trim(),
                        address.trim(),
                        pinCode.trim(),
                        organizationName.trim(),
                        farmSize.trim(),
                        businessType.trim()
                    )

                } else {

                    errorMessage = if (isHindi) {
                        "कृपया सभी जानकारी भरें"
                    } else {
                        "Please fill in all details"
                    }
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {

            Text(
                text = if (isHindi) {
                    "आगे बढ़ें →"
                } else {
                    "Continue →"
                },
                fontSize = 18.sp
            )
        }

        Spacer(modifier = Modifier.height(24.dp))
    }
}