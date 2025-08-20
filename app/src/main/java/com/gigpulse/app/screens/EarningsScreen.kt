package com.gigpulse.app.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun EarningsScreen() {
    var amount by remember { mutableStateOf("") }
    var platform by remember { mutableStateOf("UberEats") }
    var expense by remember { mutableStateOf("") }

    Column(Modifier.padding(16.dp)) {
        Text("Log Earning", style = MaterialTheme.typography.titleLarge)
        Spacer(Modifier.height(8.dp))
        OutlinedTextField(amount, { amount = it }, label = { Text("Amount") })
        Spacer(Modifier.height(8.dp))
        OutlinedTextField(platform, { platform = it }, label = { Text("Platform") })
        Spacer(Modifier.height(16.dp))
        Button(onClick = { /* TODO: Save to Room */ }) { Text("Save earning") }

        Spacer(Modifier.height(32.dp))
        Text("Add Expense", style = MaterialTheme.typography.titleLarge)
        Spacer(Modifier.height(8.dp))
        OutlinedTextField(expense, { expense = it }, label = { Text("Description (e.g., Gas)") })
        Spacer(Modifier.height(8.dp))
        OutlinedTextField(amount, { amount = it }, label = { Text("Cost") })
        Spacer(Modifier.height(16.dp))
        Button(onClick = { /* TODO: Save expense */ }) { Text("Save expense") }
    }
}
