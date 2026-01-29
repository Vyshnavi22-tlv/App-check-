package com.example.app

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

data class StudyGroup(
    val id: String,
    val title: String,
    val subtitle: String
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StudyGroupFinderScreen(onBack: () -> Unit, onOpenRoom: (String, String) -> Unit) {
    val sampleGroups = listOf(
        StudyGroup("dsa", "DSA Warriors", "LeetCode + contest prep"),
        StudyGroup("dbms", "DBMS Squad", "ER diagrams, SQL, normalization"),
        StudyGroup("os", "OS Ninjas", "Processes, threads, deadlocks"),
        StudyGroup("ml", "ML Beginners", "Basics of ML and Python")
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Study Group Finder") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                }
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(sampleGroups) { group ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth(),
                    onClick = {
                        onOpenRoom(group.id, group.title)
                    }
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(group.title, style = MaterialTheme.typography.titleMedium)
                        Spacer(Modifier.height(4.dp))
                        Text(group.subtitle, style = MaterialTheme.typography.bodyMedium)
                    }
                }
            }

        }
    }
}
