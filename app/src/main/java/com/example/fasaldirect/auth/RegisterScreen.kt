package com.example.fasaldirect.auth

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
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
fun RegisterScreen(
    language: String,
    role: String,
    onRegister: (String, String, String) -> Unit,
    onBackToLogin: () -> Unit
) {

    val isHindi = language == "Hindi"

    var name by remember {
        mutableStateOf("")
    }

    var email by remember {
        mutableStateOf("")
    }

    var password by remember {
        mutableStateOf("")
    }

    var confirmPassword by remember {
        mutableStateOf("")
    }

    var errorMessage by remember {
        mutableStateOf("")
    }

    val roleText = when (role) {

        "farmer" -> {
            if (isHindi) "किसान" else "Farmer"
        }

        "consumer" -> {
            if (isHindi) "ग्राहक" else "Consumer"
        }

        else -> {
            if (isHindi) "थोक खरीदार" else "Bulk Buyer"
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "🌱",
            fontSize = 48.sp
        )

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = if (isHindi) {
                "नया खाता बनाएं"
            } else {
                "Create Account"
            },
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = if (isHindi) {
                "$roleText के रूप में पंजीकरण करें"
            } else {
                "Register as $roleText"
            },
            fontSize = 17.sp
        )

        Spacer(modifier = Modifier.height(24.dp))

        OutlinedTextField(
            value = name,
            onValueChange = {
                name = it
                errorMessage = ""
            },
            modifier = Modifier.fillMaxWidth(),
            label = {
                Text(
                    if (isHindi) "नाम" else "Full Name"
                )
            },
            singleLine = true
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = email,
            onValueChange = {
                email = it
                errorMessage = ""
            },
            modifier = Modifier.fillMaxWidth(),
            label = {
                Text(
                    if (isHindi) "ईमेल" else "Email"
                )
            },
            singleLine = true
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = password,
            onValueChange = {
                password = it
                errorMessage = ""
            },
            modifier = Modifier.fillMaxWidth(),
            label = {
                Text(
                    if (isHindi) "पासवर्ड" else "Password"
                )
            },
            singleLine = true
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = confirmPassword,
            onValueChange = {
                confirmPassword = it
                errorMessage = ""
            },
            modifier = Modifier.fillMaxWidth(),
            label = {
                Text(
                    if (isHindi) {
                        "पासवर्ड की पुष्टि करें"
                    } else {
                        "Confirm Password"
                    }
                )
            },
            singleLine = true
        )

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

                when {

                    name.isBlank() ||
                            email.isBlank() ||
                            password.isBlank() ||
                            confirmPassword.isBlank() -> {

                        errorMessage = if (isHindi) {
                            "कृपया सभी जानकारी भरें"
                        } else {
                            "Please fill in all fields"
                        }
                    }

                    !email.contains("@") -> {

                        errorMessage = if (isHindi) {
                            "कृपया सही ईमेल दर्ज करें"
                        } else {
                            "Please enter a valid email"
                        }
                    }

                    password != confirmPassword -> {

                        errorMessage = if (isHindi) {
                            "पासवर्ड मेल नहीं खाते"
                        } else {
                            "Passwords do not match"
                        }
                    }

                    password.length < 6 -> {

                        errorMessage = if (isHindi) {
                            "पासवर्ड कम से कम 6 अक्षरों का होना चाहिए"
                        } else {
                            "Password must be at least 6 characters"
                        }
                    }

                    else -> {

                        errorMessage = ""

                        onRegister(
                            name.trim(),
                            email.trim(),
                            password
                        )
                    }
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {

            Text(
                text = if (isHindi) {
                    "खाता बनाएं →"
                } else {
                    "Create Account →"
                },
                fontSize = 18.sp
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = onBackToLogin,
            modifier = Modifier.fillMaxWidth()
        ) {

            Text(
                text = if (isHindi) {
                    "लॉगिन पर वापस जाएं"
                } else {
                    "Back to Login"
                },
                fontSize = 16.sp
            )
        }
    }
}