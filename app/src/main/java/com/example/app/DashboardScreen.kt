package com.example.app

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun DashboardScreen(onOpenGroupFinder: () -> Unit) {
    Scaffold { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            Text("Dashboard", style = MaterialTheme.typography.headlineMedium)

            Text("Welcome back, Studee 👋")

            Spacer(Modifier.height(16.dp))

            Card(
                onClick = onOpenGroupFinder,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Text("Study Group Finder", style = MaterialTheme.typography.titleMedium)
                    Text("Find or join a study room for your subjects.")
                }
            }

            // later you can add more cards: Schedule, Profile, etc.
        }
    }
}
