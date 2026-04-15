package com.example.localcart

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun AuthScreen(onLoginSuccess: (String) -> Unit) {
    var phoneNumber by remember { mutableStateOf("") }
    var otp by remember { mutableStateOf("") }
    var isOtpSent by remember { mutableStateOf(false) }
    var phoneError by remember { mutableStateOf<String?>(null) }
    var otpError by remember { mutableStateOf<String?>(null) }

    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // Restored Title & Subtitle
        Text("LocalCart", fontSize = 42.sp, fontWeight = FontWeight.Bold, color = Color(0xFFF8CB46))
        Text("Mumbai's 10-Minute Delivery", fontSize = 14.sp, color = Color.Gray)

        Spacer(modifier = Modifier.height(40.dp))

        if (!isOtpSent) {
            OutlinedTextField(
                value = phoneNumber,
                onValueChange = {
                    if (it.length <= 10) {
                        phoneNumber = it
                        phoneError = null
                    }
                },
                label = { Text("Phone Number") },
                prefix = { Text("+91 ") }, // Added prefix back
                isError = phoneError != null,
                supportingText = { if (phoneError != null) Text(phoneError!!, color = Color.Red) },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                modifier = Modifier.fillMaxWidth()
            )
            Button(
                onClick = {
                    if (phoneNumber.length == 10) {
                        isOtpSent = true
                    } else {
                        phoneError = "Enter a valid phone number"
                    }
                },
                modifier = Modifier.fillMaxWidth().padding(top = 16.dp)
            ) {
                Text("Continue")
            }
        } else {
            OutlinedTextField(
                value = otp,
                onValueChange = {
                    if (it.length <= 6) {
                        otp = it
                        otpError = null
                    }
                },
                label = { Text("Enter OTP") },
                isError = otpError != null,
                supportingText = { if (otpError != null) Text(otpError!!, color = Color.Red) },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth()
            )
            Button(
                onClick = {
                    if (otp.length == 6) {
                        onLoginSuccess(phoneNumber)
                    } else {
                        otpError = "Invalid OTP"
                    }
                },
                modifier = Modifier.fillMaxWidth().padding(top = 16.dp)
            ) {
                Text("Verify")
            }
            TextButton(onClick = { isOtpSent = false }) {
                Text("Change Number", color = Color.Gray)
            }
        }
    }
}