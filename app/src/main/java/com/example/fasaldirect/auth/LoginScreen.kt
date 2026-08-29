package com.example.fasaldirect.auth

import androidx.compose.foundation.clickable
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
import com.google.firebase.auth.FirebaseAuth

@Composable
fun LoginScreen(
    language: String,
    role: String,
    onLogin: () -> Unit,
    onRegister: () -> Unit
) {

    val isHindi = language == "Hindi"

    var email by remember {
        mutableStateOf("")
    }

    var password by remember {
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
            fontSize = 56.sp
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = if (isHindi) {
                "स्वागत है"
            } else {
                "Welcome"
            },
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = if (isHindi) {
                "$roleText के रूप में लॉगिन करें"
            } else {
                "Login as $roleText"
            },
            fontSize = 18.sp
        )

        Spacer(modifier = Modifier.height(32.dp))

        OutlinedTextField(
            value = email,
            onValueChange = {
                email = it
                errorMessage = ""
            },
            modifier = Modifier.fillMaxWidth(),
            label = {
                Text(
                    if (isHindi) {
                        "ईमेल"
                    } else {
                        "Email"
                    }
                )
            },
            singleLine = true
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = password,
            onValueChange = {
                password = it
                errorMessage = ""
            },
            modifier = Modifier.fillMaxWidth(),
            label = {
                Text(
                    if (isHindi) {
                        "पासवर्ड"
                    } else {
                        "Password"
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

                if (email.isBlank() || password.isBlank()) {

                    errorMessage = if (isHindi) {
                        "कृपया ईमेल और पासवर्ड दर्ज करें"
                    } else {
                        "Please enter email and password"
                    }

                } else {

                    FirebaseAuth
                        .getInstance()
                        .signInWithEmailAndPassword(
                            email.trim(),
                            password
                        )
                        .addOnCompleteListener { task ->

                            if (task.isSuccessful) {

                                errorMessage = ""

                                onLogin()

                            } else {

                                errorMessage = if (isHindi) {
                                    "लॉगिन विफल। ईमेल या पासवर्ड जांचें।"
                                } else {
                                    "Login failed. Check your email or password."
                                }
                            }
                        }
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {

            Text(
                text = if (isHindi) {
                    "लॉगिन करें →"
                } else {
                    "Login →"
                },
                fontSize = 18.sp
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = if (isHindi) {
                "नया खाता बनाएं"
            } else {
                "Create a new account"
            },
            fontSize = 15.sp,
            modifier = Modifier.clickable {
                onRegister()
            }
        )
    }
}