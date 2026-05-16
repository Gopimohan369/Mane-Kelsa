package com.example.mane_kelsa.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.mane_kelsa.data.model.Worker

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen() {
    val dummyWorkers = listOf(
        Worker(id = "1", name = "Ramesh", skillCategory = "Plumber", locality = "Hebbal", dailyWage = 500.0, rating = 4.5f),
        Worker(id = "2", name = "Suresh", skillCategory = "Electrician", locality = "Jayanagar", dailyWage = 600.0, rating = 4.8f),
        Worker(id = "3", name = "Mahesh", skillCategory = "Carpenter", locality = "Indiranagar", dailyWage = 700.0, rating = 4.2f)
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Mane-Kelsa") },
                actions = {
                    IconButton(onClick = { /* Search */ }) {
                        Icon(Icons.Default.Search, contentDescription = "Search")
                    }
                }
            )
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding)) {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(dummyWorkers) { worker ->
                    WorkerCard(worker = worker)
                }
            }
        }
    }
}

@Composable
fun WorkerCard(worker: Worker) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text(text = worker.name, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                Text(text = worker.skillCategory, style = MaterialTheme.typography.bodyMedium)
                Text(text = "${worker.locality} • ₹${worker.dailyWage}/day", style = MaterialTheme.typography.bodySmall)
                Spacer(modifier = Modifier.height(4.dp))
                AvailabilityBadge(isAvailable = worker.isAvailable)
            }
            IconButton(onClick = { /* Call */ }) {
                Icon(Icons.Default.Call, contentDescription = "Call", tint = MaterialTheme.colorScheme.primary)
            }
        }
    }
}

@Composable
fun AvailabilityBadge(isAvailable: Boolean) {
    Surface(
        color = if (isAvailable) Color(0xFF4CAF50) else Color.Gray,
        shape = MaterialTheme.shapes.small
    ) {
        Text(
            text = if (isAvailable) "Available" else "Busy",
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
            style = MaterialTheme.typography.labelSmall,
            color = Color.White
        )
    }
}
