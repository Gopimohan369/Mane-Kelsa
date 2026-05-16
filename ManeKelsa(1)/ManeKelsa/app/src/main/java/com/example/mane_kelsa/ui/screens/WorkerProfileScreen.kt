package com.example.mane_kelsa.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun WorkerProfileScreen(onProfileCreated: () -> Unit) {
    var name by remember { mutableStateOf("") }
    var skill by remember { mutableStateOf("") }
    var locality by remember { mutableStateOf("") }
    var wage by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        Text(text = "Create Worker Profile", style = MaterialTheme.typography.headlineSmall)
        Spacer(modifier = Modifier.height(16.dp))
        OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text("Full Name") }, modifier = Modifier.fillMaxWidth())
        Spacer(modifier = Modifier.height(8.dp))
        OutlinedTextField(value = skill, onValueChange = { skill = it }, label = { Text("Skill (e.g. Plumber)") }, modifier = Modifier.fillMaxWidth())
        Spacer(modifier = Modifier.height(8.dp))
        OutlinedTextField(value = locality, onValueChange = { locality = it }, label = { Text("Locality") }, modifier = Modifier.fillMaxWidth())
        Spacer(modifier = Modifier.height(8.dp))
        OutlinedTextField(value = wage, onValueChange = { wage = it }, label = { Text("Daily Wage") }, modifier = Modifier.fillMaxWidth())
        Spacer(modifier = Modifier.height(24.dp))
        Button(onClick = onProfileCreated, modifier = Modifier.fillMaxWidth()) {
            Text(text = "Save Profile")
        }
    }
}
