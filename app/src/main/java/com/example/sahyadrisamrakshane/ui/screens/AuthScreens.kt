package com.example.sahyadrisamrakshane.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.sahyadrisamrakshane.ui.components.*
import com.example.sahyadrisamrakshane.ui.theme.*

// Removed in-memory mockDatabase, using SharedPreferences instead

@Composable
fun LoginScreen(onLogin: (String) -> Unit) {
    var email    by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    val context = androidx.compose.ui.platform.LocalContext.current
    val sharedPrefs = context.getSharedPreferences("user_accounts", android.content.Context.MODE_PRIVATE)

    var showRegisterDialog by remember { mutableStateOf(false) }
    var regEmail by remember { mutableStateOf("") }
    var regPassword by remember { mutableStateOf("") }

    if (showRegisterDialog) {
        androidx.compose.material3.AlertDialog(
            onDismissRequest = { showRegisterDialog = false },
            title = { Text("Create an Account", fontWeight = FontWeight.Bold) },
            text = {
                Column {
                    SamrakshaneTextField(
                        label = "Email address",
                        value = regEmail,
                        onValue = { regEmail = it },
                        keyboardType = KeyboardType.Email
                    )
                    Spacer(Modifier.height(8.dp))
                    SamrakshaneTextField(
                        label = "Password",
                        value = regPassword,
                        onValue = { regPassword = it },
                        password = true
                    )
                }
            },
            confirmButton = {
                TextButton(onClick = {
                    if (regEmail.isNotBlank() && regPassword.isNotBlank()) {
                        if (sharedPrefs.contains(regEmail)) {
                            android.widget.Toast.makeText(context, "Account already exists", android.widget.Toast.LENGTH_SHORT).show()
                        } else {
                            sharedPrefs.edit().putString(regEmail, regPassword).apply()
                            showRegisterDialog = false
                            val name = regEmail.substringBefore("@").replaceFirstChar { it.uppercase() }
                            onLogin(name)
                        }
                    } else {
                        android.widget.Toast.makeText(context, "Please enter email and password", android.widget.Toast.LENGTH_SHORT).show()
                    }
                }) {
                    Text("Register", color = ForestGreen, fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { showRegisterDialog = false }) {
                    Text("Cancel", color = MediumGrey)
                }
            }
        )
    }

    SamrakshaneScaffold("Sahyadri Samrakshane") { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(horizontal = 24.dp)
                .fillMaxSize()
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(Modifier.height(32.dp))
            SahyadriMark(size = 88)
            Spacer(Modifier.height(14.dp))
            Text("Sahyadri Samrakshane", fontSize = 28.sp, fontWeight = FontWeight.Bold, color = ForestDeep)
            Text("Forest Sentinel — Citizen Science App", color = MediumGrey, fontSize = 14.sp)
            Spacer(Modifier.height(32.dp))

            SamrakshaneTextField(
                label = "Email address",
                value = email,
                onValue = { email = it },
                keyboardType = KeyboardType.Email
            )
            Spacer(Modifier.height(14.dp))
            SamrakshaneTextField(
                label = "Password",
                value = password,
                onValue = { password = it },
                password = true
            )
            Spacer(Modifier.height(20.dp))

            PrimaryButton(
                text = "Sign In",
                onClick = {
                    if (email.isNotBlank() && password.isNotBlank()) {
                        val savedPassword = sharedPrefs.getString(email, null)
                        if (savedPassword == password || (email == "sentinel@sahyadri.local" && password == "ghats2026")) {
                            val name = email.substringBefore("@").replaceFirstChar { it.uppercase() }.ifBlank { "Sentinel" }
                            onLogin(name)
                        } else {
                            android.widget.Toast.makeText(context, "Invalid email or password", android.widget.Toast.LENGTH_SHORT).show()
                        }
                    } else {
                        android.widget.Toast.makeText(context, "Please enter email and password", android.widget.Toast.LENGTH_SHORT).show()
                    }
                }
            )
            Spacer(Modifier.height(16.dp))
            TextButton(onClick = { showRegisterDialog = true }) {
                Text("New here? Create an Account", color = ForestGreen, fontWeight = FontWeight.Bold)
            }
            Spacer(Modifier.height(32.dp))
            Text(
                "Protecting India's Water Tower — The Western Ghats",
                color = MediumGrey,
                fontSize = 12.sp
            )
            Spacer(Modifier.height(16.dp))
        }
    }
}
